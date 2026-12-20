"""Merge the verified native 0.2.225 row overlays into the ported patch."""

from pathlib import Path
from zipfile import ZipFile, ZIP_DEFLATED

ROOT = Path(__file__).resolve().parents[3]
SOURCE = ROOT / "ports" / "0.2.225" / "tools" / "DarkGlass-225.jar"
OUTPUT = ROOT / "dist" / "MonMMO-DarkGlass-Patch-0.2.225.jar"
OVERLAY = ROOT / "build" / "verify" / "port225-menus" / "overlay"
ROWS = (
    "com/monmmo/client/z/g/b.class",
    "com/monmmo/client/z/bz.class",
)

replacements = {name: (OVERLAY / name).read_bytes() for name in ROWS}
OUTPUT.parent.mkdir(parents=True, exist_ok=True)
with ZipFile(SOURCE) as src, ZipFile(OUTPUT, "w", ZIP_DEFLATED) as dst:
    names = set()
    for item in src.infolist():
        if item.is_dir():
            continue
        name = item.filename
        dst.writestr(item, replacements.get(name, src.read(name)))
        names.add(name)
    for name in ROWS:
        if name not in names:
            dst.writestr(name, replacements[name])
print(f"Wrote {OUTPUT} ({OUTPUT.stat().st_size} bytes; {len(ROWS)} row overlays)")
