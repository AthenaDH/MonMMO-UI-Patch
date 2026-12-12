#!/usr/bin/env python3
"""Convert the PokeMMO "HD items" .mod into MonMMO item icons.

MonMMO uses PokeMMO's wire item ids, and its bake keeps one icon per item at
baked/ui/icons/item/<wireId>.png (named by items.json's "icon" field). Every
screen that draws an item icon fits it into a fixed box, so the icon's pixel
size doesn't matter; we still bring every icon to one size (48x48) with
integer nearest-neighbour scaling so pixel art stays crisp.

Only reads the user's own .mod file; writes the converted icons to OUT_DIR,
laid out like baked/ (OUT_DIR/ui/icons/item/...), plus hd-items-manifest.json
for build/mods/pack_parts.py and installer/install.ps1.
No art is stored in this repository.

usage: convert_hd_items.py MOD_FILE ITEMS_JSON OUT_DIR [--preview PNG]
"""
import argparse
import io
import json
import re
import zipfile
from pathlib import Path

from PIL import Image

TARGET = 48


def to_target(im: Image.Image) -> Image.Image:
    im = im.convert("RGBA")
    w, h = im.size
    scale = max(1, TARGET // max(w, h))
    if scale > 1:
        im = im.resize((w * scale, h * scale), Image.NEAREST)
        w, h = im.size
    if (w, h) == (TARGET, TARGET):
        return im
    if max(w, h) > TARGET:  # odd sizes: shrink to fit, keep aspect
        f = TARGET / max(w, h)
        im = im.resize((max(1, round(w * f)), max(1, round(h * f))), Image.LANCZOS)
        w, h = im.size
    canvas = Image.new("RGBA", (TARGET, TARGET), (0, 0, 0, 0))
    canvas.paste(im, ((TARGET - w) // 2, (TARGET - h) // 2))
    return canvas


def main() -> None:
    ap = argparse.ArgumentParser()
    ap.add_argument("mod")
    ap.add_argument("items_json")
    ap.add_argument("out")
    ap.add_argument("--preview", help="write a before/after sheet (needs --baked-ui)")
    ap.add_argument("--baked-ui", help="baked/ui folder, for the preview's 'before' icons")
    a = ap.parse_args()

    items = {x["wireId"]: x for x in json.loads(Path(a.items_json).read_text(encoding="utf-8"))}
    out = Path(a.out)
    done, skipped = [], []
    with zipfile.ZipFile(a.mod) as z:
        for name in sorted(z.namelist()):
            m = re.fullmatch(r"sprites/itemicons/(\d+)\.png", name)
            if not m:
                continue
            wid = int(m.group(1))
            icon = (items.get(wid) or {}).get("icon")
            if not icon:
                skipped.append(wid)
                continue
            im = to_target(Image.open(io.BytesIO(z.read(name))))
            dest = out / "ui" / icon
            dest.parent.mkdir(parents=True, exist_ok=True)
            im.save(dest, optimize=True)
            done.append((wid, icon))

    (out / "hd-items-manifest.json").write_text(
        json.dumps({"mod": Path(a.mod).name, "backupDir": "baked.before-hd-items",
                    "files": ["ui/" + i for _, i in done], "skippedIds": skipped}, indent=1),
        encoding="utf-8")
    print(f"converted {len(done)} icons, skipped {len(skipped)} ids MonMMO doesn't have")

    if a.preview and a.baked_ui:
        cols, cell = 24, 52
        rows = (len(done) + cols - 1) // cols
        sheet = Image.new("RGBA", (cols * cell * 2 + 8, rows * cell), (24, 26, 38, 255))
        for n, (wid, icon) in enumerate(done):
            x, y = (n % cols) * cell, (n // cols) * cell
            before = Path(a.baked_ui) / icon
            if before.is_file():
                b = Image.open(before).convert("RGBA")
                sheet.alpha_composite(to_target(b), (x + 2, y + 2))
            sheet.alpha_composite(Image.open(out / "ui" / icon), (cols * cell + 8 + x + 2, y + 2))
        sheet.save(a.preview)
        print("preview:", a.preview)


if __name__ == "__main__":
    main()
