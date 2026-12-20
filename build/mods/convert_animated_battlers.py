#!/usr/bin/env python3
"""Give every battler a full idle animation from Black/White-style animated GIFs.

Input: a folder laid out like PokeAPI/sprites'
`sprites/pokemon/versions/generation-v/black-white/animated/` (``<dex>.gif``,
``shiny/``, ``back/``, ``back/shiny/``, ``female/`` ... ), fetched by the user.
The art belongs to its owners and carries no licence: the output is for the
user's own game only. Nothing of the art is stored in this repository.

What it writes (under OUT_DIR, mirroring baked/):
  * dex 1-649 (index.json `sprites` + `femaleSprites`): `anim` / `backAnim`
    strips from the normal GIFs, `shinyAnim` / `backShinyAnim` from the shiny
    GIFs. A shiny strip that is already there from another mod (Better Shiny's
    aura, src `pokemmo-mod`) is kept. Records whose strips come from the HD
    3D pack (src `hd3d`) are left alone, so that pack keeps priority.
  * an index patch (animated-battlers-index-patch.json, manifest
    indexPatchMode "fields") with all four strips per record, for patchers
    that merge fields into the game's current index; they keep any field whose
    current src is in the manifest's keepFieldsFrom (Better Shiny, HD pack).
  * dex 650-1025 (no index record; the client "derives" them from
    `<dex>-front.png`): `<dex>-front-anim.json` + `.png` + `-shiny.png`. The
    client reads only a FRONT strip for these (z/b/d.e(int)) and takes the
    shiny one from the same file name + `-shiny` with the same cell layout, so
    both are cut from one shared box. Their backs stay still.

Sizing (client z/b/cz.a(opaqueH, cellH, src, front)): `platinum` fronts are
scaled by opaqueH / cellH, the DS 80 px canvas being the reference, so their
cells are padded to 80 px tall (as Better Shiny's are, so normal and shiny
match); `bw` fronts, all `bw` backs and derived fronts use a tight crop, like
the bake's own strips.

usage: convert_animated_battlers.py GIF_DIR BAKED_DIR OUT_DIR [--only 1,25,...]
  BAKED_DIR needs ui/battle/species/index.json (read only; the patched copy
  goes to OUT_DIR). Convert against the index the game has right now (with
  Better Shiny installed, if it is), since the installer replaces that file.
"""
import argparse
import hashlib
import io
import json
import math
from concurrent.futures import ProcessPoolExecutor
from pathlib import Path

from PIL import Image, ImageSequence

TAG = "pkbw"
SRC = "pokeapi-bw"
MAX_TEX = 4096
KEEP_SHINY = {"pokemmo-mod"}   # shiny strips from other mods that win over ours
HANDS_OFF = {"hd3d"}           # records owned by the HD pack
DERIVED_MAX = 1025
GIF_ALIASES = {716: "716-active"}  # Xerneas has no plain 716.gif


def frames_of(path: Path):
    im = Image.open(path)
    out = []
    for fr in ImageSequence.Iterator(im):
        dur = fr.info.get("duration", im.info.get("duration", 100)) or 100
        out.append((fr.convert("RGBA"), dur))
    return out


def union_box(*seqs):
    box = None
    for frames in seqs:
        for f, _ in frames:
            b = f.getbbox()
            if b:
                box = b if box is None else (min(box[0], b[0]), min(box[1], b[1]),
                                             max(box[2], b[2]), max(box[3], b[3]))
    return box


def fit(img, box, pad80):
    c = img.crop(box)
    if pad80 and c.height < 80:
        p = Image.new("RGBA", (c.width, 80), (0, 0, 0, 0))
        p.paste(c, (0, 80 - c.height))
        c = p
    return c


def save_png(im, path: Path):
    """Lossless indexed PNG when the sheet has <= 256 RGBA colours (GIF-born
    sheets always do), RGBA otherwise."""
    im = im.convert("RGBA")
    colors = im.getcolors(256)
    path.parent.mkdir(parents=True, exist_ok=True)
    if not colors:
        im.save(path, optimize=True)
        return
    pal = [c for _, c in colors]
    lut = {c: i for i, c in enumerate(pal)}
    data = im.get_flattened_data() if hasattr(im, "get_flattened_data") else im.getdata()
    p = Image.new("P", im.size)
    p.putdata([lut[c] for c in data])
    p.putpalette([v for r, g, b, _ in pal for v in (r, g, b)])
    p.save(path, optimize=True, transparency=bytes(c[3] for c in pal))


def sheets(seqs, box, pad80):
    """One or more frame sequences of equal length -> shared cell layout.
    A cell is new when any sequence's frame differs, so every sheet can be
    played with the same steps."""
    n = min(len(s) for s in seqs)
    cells = [[] for _ in seqs]
    keys, steps = {}, []
    for i in range(n):
        cs = [fit(s[i][0], box, pad80) for s in seqs]
        k = hashlib.blake2b(b"".join(c.tobytes() for c in cs), digest_size=16).digest()
        if k not in keys:
            keys[k] = len(cells[0])
            for lst, c in zip(cells, cs):
                lst.append(c)
        idx = keys[k]
        ticks = max(1, round(seqs[0][i][1] * 60 / 1000))
        if steps and steps[-1][0] == idx:
            steps[-1][1] += ticks
        else:
            steps.append([idx, ticks, 0])
    w, h = cells[0][0].size
    cnt = len(cells[0])
    per_row = max(1, min(cnt, math.ceil(math.sqrt(cnt * h / w))))
    while per_row * w > MAX_TEX:
        per_row -= 1
    rows = math.ceil(cnt / per_row)
    if rows * h > MAX_TEX:
        raise ValueError(f"{cnt} cells of {w}x{h} don't fit {MAX_TEX}px")
    out = []
    for lst in cells:
        sheet = Image.new("RGBA", (per_row * w, rows * h), (0, 0, 0, 0))
        for i, c in enumerate(lst):
            sheet.paste(c, ((i % per_row) * w, (i // per_row) * h))
        out.append(sheet)
    meta = {"cells": cnt, "w": w, "h": h, "perRow": per_row, "src": SRC, "start": 0, "steps": steps}
    return out, meta


def job_strip(args):
    gif, out_png, pad80 = args
    frames = frames_of(Path(gif))
    box = union_box(frames)
    if box is None:
        return None
    (sheet,), meta = sheets([frames], box, pad80)
    save_png(sheet, Path(out_png))
    return dict(file=Path(out_png).name, **meta)


def job_derived(args):
    normal, shiny, out_dir, dex = args
    a, b = frames_of(Path(normal)), frames_of(Path(shiny)) if shiny else None
    if b and len(b) != len(a):
        # a few shiny GIFs have a different frame count: map by position so
        # the shiny sheet can still share the normal one's cell layout
        b = [b[min(len(b) - 1, i * len(b) // len(a))] for i in range(len(a))]
    seqs = [a, b] if b else [a]
    box = union_box(*seqs)
    if box is None:
        return None
    imgs, meta = sheets(seqs, box, False)
    out = Path(out_dir)
    save_png(imgs[0], out / f"{dex}-front-anim.png")
    if len(imgs) > 1:
        save_png(imgs[1], out / f"{dex}-front-anim-shiny.png")
    meta = dict(file=f"{dex}-front-anim.png", **meta)
    (out / f"{dex}-front-anim.json").write_text(json.dumps(meta), encoding="utf-8")
    return len(imgs) > 1


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("gifs")
    ap.add_argument("baked")
    ap.add_argument("out")
    ap.add_argument("--only", help="comma-separated dex numbers (for tests)")
    ap.add_argument("--jobs", type=int, default=None)
    a = ap.parse_args()

    gifs, baked, out = Path(a.gifs), Path(a.baked), Path(a.out)
    species_in = baked / "ui/battle/species"
    idx_bytes = (species_in / "index.json").read_bytes()
    index = json.loads(idx_bytes)
    only = {int(x) for x in a.only.split(",")} if a.only else None
    species_out = out / "ui/battle/species"

    def gif(sub, dex):
        name = GIF_ALIASES.get(dex, str(dex))
        p = gifs / sub / f"{name}.gif"
        return p if p.is_file() else None

    jobs, plan, gaps = [], [], {"noGif": [], "hd": 0, "keptShiny": 0}
    for table, fem in (("sprites", ""), ("femaleSprites", "female/")):
        for key, rec in index.get(table, {}).items():
            if not key.isdigit() or int(key) > 649 or (only and int(key) not in only):
                continue
            dex = int(key)
            stem = rec.get("stem") or f"{dex}-front"
            back_stem = rec.get("backStem") or f"{dex}-back"
            for side, idle, shiny_key, pad80, s in (
                    ("", "anim", "shinyAnim", rec.get("src") != "bw", stem),
                    ("back/", "backAnim", "backShinyAnim", False, back_stem)):
                if (rec.get(idle) or {}).get("src") in HANDS_OFF:
                    gaps["hd"] += 1
                    continue
                g = gif(side + fem, dex)
                if not g:
                    gaps["noGif"].append(f"{table}/{dex}/{side or 'front/'}")
                    continue
                png = species_out / f"{s}-anim-{TAG}.png"
                jobs.append((str(g), str(png), pad80))
                plan.append((table, key, idle, str(png), False))
                # the shiny strip is always made: the index patch carries it for
                # games where no other mod gave one (the patcher keeps theirs)
                kept = (rec.get(shiny_key) or {}).get("src") in KEEP_SHINY
                gaps["keptShiny"] += kept
                gs = gif(side + "shiny/" + fem, dex)
                if gs:
                    spng = species_out / f"{s}-anim-{TAG}-shiny.png"
                    jobs.append((str(gs), str(spng), pad80))
                    plan.append((table, key, shiny_key, str(spng), kept))

    derived = []
    missing = set(index.get("missing", []))
    for dex in range(650, DERIVED_MAX + 1):
        if (only and dex not in only) or str(dex) in index.get("sprites", {}):
            continue
        if dex not in missing and not (species_in / f"{dex}-front.png").is_file():
            continue
        if (species_in / f"{dex}-front-anim.json").is_file():
            continue   # someone else's strip: leave it
        g = gif("", dex)
        if not g:
            gaps["noGif"].append(f"derived/{dex}")
            continue
        gs = gif("shiny/", dex)
        derived.append((str(g), str(gs) if gs else None, str(species_out), dex))

    species_out.mkdir(parents=True, exist_ok=True)
    with ProcessPoolExecutor(a.jobs) as ex:
        res = list(ex.map(job_strip, jobs, chunksize=4))
        dres = list(ex.map(job_derived, derived, chunksize=4))
    by_png = {j[1]: r for j, r in zip(jobs, res)}
    counts = {"anim": 0, "shinyAnim": 0, "backAnim": 0, "backShinyAnim": 0}
    patch = {"sprites": {}, "femaleSprites": {}}
    for table, key, field, png, kept in plan:
        strip = by_png.get(png)
        if strip:
            patch[table].setdefault(key, {})[field] = strip
            if not kept:
                index[table][key][field] = strip
                counts[field] += 1
    d_ok = sum(1 for r in dres if r is not None)
    d_shiny = sum(1 for r in dres if r)

    index["animatedBattlers"] = {
        "comment": "anim/backAnim (+ shiny strips where no other mod gave one) and derived "
                   "<dex>-front-anim.json added by MonMMO-UI-Patch build/mods/convert_animated_battlers.py "
                   "from the user's own copy of Black/White-style animated GIFs (PokeAPI/sprites layout).",
        "baseSha256": hashlib.sha256(idx_bytes).hexdigest(),
    }
    (species_out / "index.json").write_text(json.dumps(index, indent=1, ensure_ascii=False), encoding="utf-8")
    # for patchers that merge fields into whatever index the game has (any bake,
    # with or without Better Shiny): a field another mod owns is kept there
    patch["animatedBattlers"] = index["animatedBattlers"]
    (out / "animated-battlers-index-patch.json").write_text(json.dumps(patch), encoding="utf-8")
    files = sorted(str(p.relative_to(out)).replace("\\", "/") for p in species_out.iterdir() if p.is_file())
    (out / "animated-battlers-manifest.json").write_text(json.dumps({
        "mod": "Moving Battlers (BW-style GIFs)", "backupDir": "baked.before-animated",
        "indexBaseSha256": hashlib.sha256(idx_bytes).hexdigest(),
        "indexPatch": "animated-battlers-index-patch.json", "indexPatchMode": "fields",
        "keepFieldsFrom": sorted(KEEP_SHINY | HANDS_OFF),
        "strips": counts, "derivedFronts": d_ok, "derivedShiny": d_shiny,
        "keptOtherModShiny": gaps["keptShiny"], "leftToHd": gaps["hd"], "noGif": gaps["noGif"],
        "files": files}, indent=1), encoding="utf-8")
    print(f"strips {counts}; derived fronts {d_ok} ({d_shiny} with shiny); kept other mod's shiny "
          f"{gaps['keptShiny']}; left to HD {gaps['hd']}; no GIF {len(gaps['noGif'])}: {gaps['noGif'][:20]}")


if __name__ == "__main__":
    main()
