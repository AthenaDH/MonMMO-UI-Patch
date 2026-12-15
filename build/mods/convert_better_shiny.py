#!/usr/bin/env python3
"""Convert the PokeMMO "Better Shiny Mod + aura" .mod into MonMMO bake files.

What MonMMO already supports (client 0.2.222, z/b/d + ab/ef):
  * baked/ui/battle/species/index.json: each `sprites[dex]` (and
    `femaleSprites[dex]`) record may carry `shinyAnim` / `backShinyAnim`:
    {file, cells, w, h, perRow, src, start, steps:[[cell, ticks@60fps, xShift]]}.
    The client plays it whenever the mon is shiny (and the record has the
    matching normal `anim` / `backAnim`) and measures the art's own opaque
    bounds to place it, so cells may be any size.
  * Gen 1-4 shiny followers: baked/sprites/4/shiny/<sheetId>.png, sheet id from
    sprites/4/followers.json (base, +1 female, +form). 2 cols x 4 rows of 32px,
    rows in "wire" order: south, north, west, east.
  * Gen 5 shiny followers: baked/sprites/followers-mod/<10000+dex>.png, same layout.

The mod's battle GIFs (96x96, ~50 ms frames, aura drawn in) become de-duplicated,
cropped frame grids; its 4x4 follower atlases (rows down,left,right,up; walk = cols 0,2)
are re-cut to MonMMO's 2x4 wire layout.

Only reads the user's own .mod; writes to OUT_DIR mirroring baked/. Nothing of
the art is stored in this repository.

usage: convert_better_shiny.py MOD_FILE BAKED_DIR OUT_DIR [--only 1,25,...]
  BAKED_DIR needs ui/battle/species/index.json and sprites/4/followers.json
  (read only; the patched index.json goes to OUT_DIR).
"""
import argparse
import hashlib
import io
import json
import math
import re
import shutil
import subprocess
import zipfile
from concurrent.futures import ProcessPoolExecutor
from pathlib import Path

from PIL import Image, ImageSequence

SUFFIX = "shinyaura"
MAX_TEX = 4096


def gif_frames(data: bytes):
    im = Image.open(io.BytesIO(data))
    frames = []
    for fr in ImageSequence.Iterator(im):
        dur = fr.info.get("duration", im.info.get("duration", 100)) or 100
        frames.append((fr.convert("RGBA"), dur))
    return frames


def _bbox(frames):
    box = None
    for f, _ in frames:
        b = f.getbbox()
        if b:
            box = b if box is None else (min(box[0], b[0]), min(box[1], b[1]), max(box[2], b[2]), max(box[3], b[3]))
    return box


def _fit(img: Image.Image, box, pad80: bool) -> Image.Image:
    """Crop to the shared bbox. The client sizes a 'platinum' front sprite by
    (opaque height / cell height), the DS 80px canvas being the reference, so
    those cells are padded (on top) to at least 80 px tall; 'bw' fronts and all
    backs are sized from the opaque height alone, so a tight crop is right."""
    c = img.crop(box)
    if pad80 and c.height < 80:
        p = Image.new("RGBA", (c.width, 80), (0, 0, 0, 0))
        p.paste(c, (0, 80 - c.height))
        c = p
    return c


def build_still(data: bytes, out_png: Path, pad80: bool) -> bool:
    frames = gif_frames(data)
    box = _bbox(frames)
    if box is None:
        return False
    out_png.parent.mkdir(parents=True, exist_ok=True)
    save_png(_fit(frames[0][0], box, pad80), out_png)
    return True


def build_strip(data: bytes, out_png: Path, pad80: bool = True):
    frames = gif_frames(data)
    box = _bbox(frames)
    if box is None:
        return None
    cells, keys, steps = [], {}, []
    for f, dur in frames:
        c = _fit(f, box, pad80)
        k = hashlib.blake2b(c.tobytes(), digest_size=16).digest()
        if k not in keys:
            keys[k] = len(cells)
            cells.append(c)
        idx = keys[k]
        ticks = max(1, round(dur * 60 / 1000))
        if steps and steps[-1][0] == idx:
            steps[-1][1] += ticks
        else:
            steps.append([idx, ticks, 0])
    w, h = cells[0].size
    n = len(cells)
    per_row = max(1, min(n, math.ceil(math.sqrt(n * h / w))))
    while per_row * w > MAX_TEX:
        per_row -= 1
    rows = math.ceil(n / per_row)
    if rows * h > MAX_TEX:
        raise ValueError(f"{out_png.name}: {n} cells of {w}x{h} don't fit {MAX_TEX}px")
    sheet = Image.new("RGBA", (per_row * w, rows * h), (0, 0, 0, 0))
    for i, c in enumerate(cells):
        sheet.paste(c, ((i % per_row) * w, (i // per_row) * h))
    out_png.parent.mkdir(parents=True, exist_ok=True)
    save_png(sheet, out_png)
    return {"file": out_png.name, "cells": n, "w": w, "h": h, "perRow": per_row,
            "src": "pokemmo-mod", "start": 0, "steps": steps}


def save_png(im: Image.Image, path: Path) -> None:
    """Lossless: indexed PNG (with per-entry alpha) when the art has <= 256
    RGBA colours, which most of these GIF-born sheets do; RGBA otherwise."""
    im = im.convert("RGBA")
    colors = im.getcolors(256)
    if colors:
        pal = [c for _, c in colors]
        lut = {c: i for i, c in enumerate(pal)}
        p = Image.new("P", im.size)
        p.putdata([lut[c] for c in im.get_flattened_data()] if hasattr(im, "get_flattened_data") else [lut[c] for c in im.getdata()])
        flat = []
        for r, g, b, _ in pal:
            flat += [r, g, b]
        p.putpalette(flat)
        p.info["transparency"] = bytes(c[3] for c in pal)
        p.save(path, optimize=True, transparency=bytes(c[3] for c in pal))
    else:
        im.save(path, optimize=True)
        # the aura's soft glow has hundreds of alpha levels; pngquant keeps it
        # visually identical at about a third of the size (optional tool)
        pq = shutil.which("pngquant")
        if pq:
            subprocess.run([pq, "--quality=85-100", "--speed", "3", "--nofs", "--strip",
                            "--skip-if-larger", "-f", "--ext", ".png", str(path)], check=False)
        else:
            # no pngquant: Pillow's octree palette (keeps alpha; mean error < 1/255
            # on these sheets, max ~30/255 on a few glow pixels), same 1/3 size
            q = im.quantize(256, method=Image.Quantize.FASTOCTREE, dither=Image.Dither.NONE)
            tmp = path.with_suffix(".q.png")
            q.save(tmp, optimize=True)
            if tmp.stat().st_size < path.stat().st_size:
                tmp.replace(path)
            else:
                tmp.unlink()


def recut_follower(data: bytes) -> Image.Image:
    """mod 4x4 atlas -> MonMMO 2x4 "wire" sheet (rows: facing down, up, left, right).
    The mod's rows, despite atlasdata.txt's labels, hold: facing down, left,
    right, up (checked against the art); walk frames are cols 0 and 2."""
    src = Image.open(io.BytesIO(data)).convert("RGBA")
    fw, fh = src.width // 4, src.height // 4
    out = Image.new("RGBA", (fw * 2, fh * 4), (0, 0, 0, 0))
    for wire_row, mod_row in enumerate((0, 3, 1, 2)):
        for col, mod_col in enumerate((0, 2)):
            cell = src.crop((mod_col * fw, mod_row * fh, (mod_col + 1) * fw, (mod_row + 1) * fh))
            out.paste(cell, (col * fw, wire_row * fh))
    return out


def _battle_job(args):
    mod, kind, name, out_png, pad80 = args
    with zipfile.ZipFile(mod) as z:
        data = z.read(name)
    if kind == "anim":
        return build_strip(data, Path(out_png), pad80)
    return build_still(data, Path(out_png), pad80)


def main() -> None:
    ap = argparse.ArgumentParser()
    ap.add_argument("mod")
    ap.add_argument("baked")
    ap.add_argument("out")
    ap.add_argument("--only", help="comma-separated dex numbers (for tests)")
    ap.add_argument("--jobs", type=int, default=None)
    a = ap.parse_args()

    baked, out = Path(a.baked), Path(a.out)
    idx_path = baked / "ui/battle/species/index.json"
    idx_bytes = idx_path.read_bytes()
    index = json.loads(idx_bytes)
    followers = json.loads((baked / "sprites/4/followers.json").read_text(encoding="utf-8"))["species"]
    only = {int(x) for x in a.only.split(",")} if a.only else None
    species_out = out / "ui/battle/species"

    with zipfile.ZipFile(a.mod) as z:
        names = set(z.namelist())

    # ---- battle sprites -------------------------------------------------
    # The client (z/b/d.a(e, shiny, back)) plays a shiny strip only when the
    # record also has the matching normal strip: `shinyAnim` needs `anim`,
    # `backShinyAnim` needs `backAnim`. No baked species has a `backAnim` and
    # 32 have no front `anim`, so where one is missing a one-cell strip of the
    # normal still is added: normal mons draw exactly as before (same file, same
    # cell size, same opaque bounds), and shiny ones now play the aura GIF.
    # The shiny stills are still written (used when battle animations are off).
    jobs, plan = [], []
    for table, gender in (("sprites", ("", "-m")), ("femaleSprites", ("-f", ""))):
        for dex, rec in index.get(table, {}).items():
            if not dex.isdigit() or (only and int(dex) not in only) or not rec.get("shiny"):
                continue
            stem = rec.get("stem") or f"{dex}-front"
            back_stem = rec.get("backStem") or f"{dex}-back"
            pad80 = rec.get("src") != "bw"
            for side in ("front", "back"):
                gif = next((c for c in (f"sprites/battlesprites/{int(dex):03d}-{side}-s{g}.gif" for g in gender)
                            if c in names), None)
                if not gif:
                    continue
                if side == "front":
                    if not rec.get("front"):
                        continue
                    jobs.append((a.mod, "still", gif, str(species_out / f"{stem}-shiny.png"), pad80))
                    png = species_out / f"{stem}-anim-{SUFFIX}.png"
                    plan.append((table, dex, "anim", "shinyAnim", f"{stem}.png", rec["front"], rec.get("src"), str(png)))
                    jobs.append((a.mod, "anim", gif, str(png), pad80))
                elif rec.get("back"):
                    jobs.append((a.mod, "still", gif, str(species_out / f"{back_stem}-shiny.png"), False))
                    png = species_out / f"{back_stem}-anim-{SUFFIX}.png"
                    plan.append((table, dex, "backAnim", "backShinyAnim", f"{back_stem}.png", rec["back"],
                                 rec.get("backSrc") or rec.get("src"), str(png)))
                    jobs.append((a.mod, "anim", gif, str(png), False))

    results = {}
    with ProcessPoolExecutor(a.jobs) as ex:
        for rec, job in zip(ex.map(_battle_job, jobs, chunksize=4), jobs):
            results[job[3]] = rec
    added = back_added = idle_added = 0
    for table, dex, idle_key, shiny_key, still, size, src, png in plan:
        strip = results.get(png)
        if not strip:
            continue
        rec = index[table][dex]
        if not rec.get(idle_key):
            rec[idle_key] = {"file": still, "cells": 1, "w": int(size[0]), "h": int(size[1]), "perRow": 1,
                             "src": src or "?", "start": 0, "steps": [[0, 60, 0]]}
            idle_added += 1
        rec[shiny_key] = strip
        if shiny_key == "backShinyAnim":
            back_added += 1
        else:
            added += 1
    index["shinyAuraMod"] = {
        "comment": "shinyAnim/backShinyAnim added by MonMMO-UI-Patch build/mods/convert_better_shiny.py "
                   "from the user's own 'Better Shiny Mod + aura' (zDaarkraai).",
        "baseSha256": hashlib.sha256(idx_bytes).hexdigest(),
    }
    # The patcher merges these per-species fields into whatever index.json the game has
    # (a re-bake or another mod changes the file's bytes but not the species), instead of
    # replacing it. Shiny strips are always set; the one-cell idle strips only where the
    # game's record has no idle strip of its own (another mod's animation wins).
    base = json.loads(idx_bytes)
    index_patch = {"comment": "Per-species fields from Better Shiny Mod + aura (zDaarkraai). The installer merges "
                              "them into the game's current ui/battle/species/index.json.",
                   "format": 2, "ifMissing": ["anim", "backAnim"],
                   "shinyAuraMod": index["shinyAuraMod"]}
    for table in ("sprites", "femaleSprites"):
        index_patch[table] = {}
        for d, r in index.get(table, {}).items():
            old = base.get(table, {}).get(d, {})
            fields = {k: r[k] for k in ("anim", "backAnim", "shinyAnim", "backShinyAnim") if k in r and r[k] != old.get(k)}
            if fields:
                index_patch[table][d] = fields
    (out / "better-shiny-index-patch.json").write_text(json.dumps(index_patch, indent=1), encoding="utf-8")
    species_out.mkdir(parents=True, exist_ok=True)
    (species_out / "index.json").write_text(json.dumps(index, indent=1, ensure_ascii=False), encoding="utf-8")

    # ---- followers ------------------------------------------------------
    fol_files = []
    with zipfile.ZipFile(a.mod) as z:
        def mod_sheet(dex, g, form):
            sfx = "" if not form else f"-{form}"
            for gg in (g, "b", "m") if g else ("b", "m"):
                for f in ([sfx] if not form else [f"-{form}", f"-{form:02d}"]):
                    n = f"sprites/followsprites/{dex:03d}-{gg}-s{f}.png"
                    if n in names:
                        return n
            return None

        for dex in range(1, 650):
            if only and dex not in only:
                continue
            if dex <= 493:
                fr = followers.get(str(dex))
                if not fr:
                    continue
                targets = [(fr["base"], mod_sheet(dex, None, 0))]
                if fr.get("female"):
                    targets.append((fr["base"] + 1, mod_sheet(dex, "f", 0) or mod_sheet(dex, None, 0)))
                for form in range(1, (fr.get("forms") or 0) + 1):
                    targets.append((fr["base"] + form, mod_sheet(dex, None, form)))
                for sheet_id, n in targets:
                    if n:
                        p = out / f"sprites/4/shiny/{sheet_id}.png"
                        p.parent.mkdir(parents=True, exist_ok=True)
                        save_png(recut_follower(z.read(n)), p)
                        fol_files.append(p)
            else:
                n = mod_sheet(dex, None, 0)
                if n:
                    p = out / f"sprites/followers-mod/{10000 + dex}.png"
                    p.parent.mkdir(parents=True, exist_ok=True)
                    save_png(recut_follower(z.read(n)), p)
                    fol_files.append(p)

    files = sorted(str(p.relative_to(out)).replace("\\", "/") for p in out.rglob("*.png"))
    files.append("ui/battle/species/index.json")
    (out / "better-shiny-manifest.json").write_text(json.dumps({
        "mod": Path(a.mod).name, "backupDir": "baked.before-shiny", "indexBaseSha256": hashlib.sha256(idx_bytes).hexdigest(),
        "indexPatch": "better-shiny-index-patch.json",
        "battleAnims": added, "backAnims": back_added, "followerSheets": len(fol_files), "files": files}, indent=1),
        encoding="utf-8")
    print(f"battle anims: {added} front + {back_added} back ({idle_added} one-cell idle strips added), "
          f"follower sheets: {len(fol_files)}, files: {len(files)}")


if __name__ == "__main__":
    main()
