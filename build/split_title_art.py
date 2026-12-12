"""Split the title backgrounds out of a Dark Glass patch jar into their own jar.

The patcher installs each part as its own jar so it can be turned on or off on its own:
  MonMMO-DarkGlass-Patch.jar     HUD, battle UI, Mart, skins (everything else)
  MonMMO-DarkGlass-TitleArt.jar  ui/title-art/* plus the re-weighted picker class z/n/a

Usage: python build/split_title_art.py <patch jar with title art> <out dir>
"""

import sys
import zipfile
from pathlib import Path

TITLE_PREFIXES = ("ui/title-art/", "com/monmmo/client/z/n/")


def is_title(name: str) -> bool:
    return name.startswith(TITLE_PREFIXES)


def main():
    src = Path(sys.argv[1])
    out = Path(sys.argv[2])
    out.mkdir(parents=True, exist_ok=True)
    hud = out / "MonMMO-DarkGlass-Patch.jar"
    art = out / "MonMMO-DarkGlass-TitleArt.jar"
    counts = {hud: 0, art: 0}
    with zipfile.ZipFile(src) as zin, \
            zipfile.ZipFile(hud, "w", zipfile.ZIP_DEFLATED) as zh, \
            zipfile.ZipFile(art, "w", zipfile.ZIP_DEFLATED) as za:
        for info in zin.infolist():
            data = zin.read(info)
            if info.filename.startswith("META-INF/"):
                zh.writestr(info, data)
                za.writestr(info, data)
                continue
            target = za if is_title(info.filename) else zh
            target.writestr(info, data)
            counts[art if target is za else hud] += 1
    for jar, n in counts.items():
        print(f"{jar.name}: {n} entries, {jar.stat().st_size:,} bytes")


if __name__ == "__main__":
    main()
