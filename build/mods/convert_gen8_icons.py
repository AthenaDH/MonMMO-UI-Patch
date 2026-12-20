#!/usr/bin/env python3
"""Convert the supplied Gen 8 icon folder into an optional MonMMO mod.

MonMMO loads baked/ui/icons/mon/<species>.png and, when available,
<species>-shiny.png. Its icon lookup does not accept a gender or form suffix,
so prefer the mod's neutral art and fall back to its male art.

Usage: convert_gen8_icons.py MOD_DIR BAKED_DIR OUT_DIR
"""

import argparse
import json
import shutil
from pathlib import Path


def pick(source: Path, species: int, shiny: bool) -> Path | None:
    tail = "-s" if shiny else ""
    for gender in ("", "-m", "-f"):
        candidate = source / f"{species}-0{gender}{tail}.png"
        if candidate.is_file():
            return candidate
    return None


def convert(mod_dir: Path, baked_dir: Path, out_dir: Path) -> dict:
    source = mod_dir / "sprites" / "monstericons"
    target_icons = baked_dir / "ui" / "icons" / "mon"
    if not source.is_dir() or not target_icons.is_dir():
        raise FileNotFoundError("Expected mod sprites/monstericons and baked/ui/icons/mon")

    ids = sorted(int(path.stem) for path in target_icons.glob("*.png") if path.stem.isdigit())
    files = []
    normal = shiny = 0
    for species in ids:
        for is_shiny in (False, True):
            art = pick(source, species, is_shiny)
            if art is None:
                continue
            filename = f"{species}{'-shiny' if is_shiny else ''}.png"
            relative = Path("ui") / "icons" / "mon" / filename
            destination = out_dir / relative
            destination.parent.mkdir(parents=True, exist_ok=True)
            shutil.copyfile(art, destination)
            files.append(relative.as_posix())
            if is_shiny:
                shiny += 1
            else:
                normal += 1

    manifest = {
        "mod": "Gen. 8 Style Icons Revised",
        "author": "Lynet",
        "backupDir": "baked.before-gen8-icons",
        "normalIcons": normal,
        "shinyIcons": shiny,
        "files": files,
    }
    (out_dir / "gen8-icons-manifest.json").write_text(
        json.dumps(manifest, indent=2), encoding="utf-8"
    )
    return manifest


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("mod_dir", type=Path)
    parser.add_argument("baked_dir", type=Path)
    parser.add_argument("out_dir", type=Path)
    args = parser.parse_args()
    result = convert(args.mod_dir, args.baked_dir, args.out_dir)
    print(f"Converted {result['normalIcons']} normal and {result['shinyIcons']} shiny icons")


if __name__ == "__main__":
    main()
