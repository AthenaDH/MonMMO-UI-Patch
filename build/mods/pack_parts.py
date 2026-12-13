#!/usr/bin/env python3
"""Turn a converter output folder into an installable package: numbered zips
under a size cap, the manifest, installer/install.ps1 + uninstall.ps1 and two
double-click .bat files.
usage: pack_parts.py SRC_DIR OUT_DIR PREFIX "Display Name" [--mb 23]"""
import argparse, shutil, zipfile
from pathlib import Path

ap = argparse.ArgumentParser()
ap.add_argument("src"); ap.add_argument("out"); ap.add_argument("prefix"); ap.add_argument("name")
ap.add_argument("--mb", type=float, default=23)
a = ap.parse_args()
src, out = Path(a.src), Path(a.out)
out.mkdir(parents=True, exist_ok=True)
cap = int(a.mb * 1024 * 1024)
# the manifest and the index patch sit beside the zips, where the patcher reads them
SIDECARS = ("-manifest.json", "-index-patch.json")
files = sorted(p for p in src.rglob("*") if p.is_file() and not (p.parent == src and p.name.endswith(SIDECARS)))
part, size, z = 0, 0, None
for p in files:
    sz = p.stat().st_size
    if z is None or size + sz > cap:
        if z: z.close()
        part += 1; size = 0
        z = zipfile.ZipFile(out / f"{a.prefix}-{part:02d}.zip", "w", zipfile.ZIP_STORED)
    z.write(p, p.relative_to(src).as_posix()); size += sz
if z: z.close()
for m in src.iterdir():
    if m.is_file() and m.name.endswith(SIDECARS):
        shutil.copy(m, out / m.name)
here = Path(__file__).resolve().parent / "installer"
for ps in ("install.ps1", "uninstall.ps1"):
    shutil.copy(here / ps, out / ps)
tag = a.name.replace(" ", "-")
(out / f"Install-{tag}.bat").write_bytes((
    "@echo off\r\npowershell -NoProfile -ExecutionPolicy Bypass -File \"%~dp0install.ps1\"\r\n"
    "if errorlevel 1 (echo Install failed, nothing was changed past the error. & pause & exit /b 1)\r\n"
    f"echo {a.name} installed. Restart MonMMO to see it.\r\npause\r\n").encode())
(out / f"Uninstall-{tag}.bat").write_bytes((
    "@echo off\r\npowershell -NoProfile -ExecutionPolicy Bypass -File \"%~dp0uninstall.ps1\"\r\n"
    f"echo Restart MonMMO.\r\npause\r\n").encode())
print(f"{len(files)} files in {part} parts -> {out}")
