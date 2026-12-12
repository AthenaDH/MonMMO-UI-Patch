"""Build dist/MonMMO-Patcher/ : the wizard exe plus its payload folder.

    python build/build_patcher.py [--jar <patch jar with title art>] [--payload <dir>] [--out <dir>] [--embed-all]

Inputs (all optional, a missing one just greys out that option in the wizard):
  --jar      Dark Glass patch jar that still holds the title art (e.g. the installed
             app\\MonMMO-DarkGlass-Patch.jar). It is split into MonMMO-DarkGlass-Patch.jar (HUD)
             and MonMMO-DarkGlass-TitleArt.jar by split_title_art.py.
  --payload  Folder with MonMMO-DarkGlass-Minimap1.jar, MonMMO-DarkGlass-Minimap2.jar and
             monmmo-launcher-darkglass.exe (or its .part0/.part1). Copied to <out>\\payload.
  --embed-all  Also embed the minimap jars and launcher in the exe (about 75 MB) instead of
             shipping them in the payload folder.

The HUD jar, title art jar and wizard-bg.jpg are always embedded. Mod art is never bundled:
the wizard installs mods from the user's own converted folders.

Compiler: csc.exe from .NET Framework 4 on Windows, mcs (mono) elsewhere.
"""

import argparse
import shutil
import subprocess
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent
SRC = HERE / "DarkGlassPatcher.cs"
ASSETS = HERE / "patcher-assets"
CSC = Path(r"C:\Windows\Microsoft.NET\Framework64\v4.0.30319\csc.exe")
REFS = ["System.dll", "System.Core.dll", "System.Drawing.dll", "System.Windows.Forms.dll",
        "System.IO.Compression.dll", "System.IO.Compression.FileSystem.dll", "System.Web.Extensions.dll"]
SIDE_PAYLOAD = ["MonMMO-DarkGlass-Minimap1.jar", "MonMMO-DarkGlass-Minimap2.jar", "monmmo-launcher-darkglass.exe",
                "monmmo-launcher-darkglass.part0", "monmmo-launcher-darkglass.part1"]


def compiler():
    if CSC.is_file():
        return [str(CSC), "/nologo"]
    mcs = shutil.which("mcs")
    if mcs:
        return [mcs, "-nologo"]
    sys.exit("Neither csc.exe (.NET Framework 4) nor mcs (mono) was found.")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--jar", type=Path, help="patch jar that holds the title art")
    ap.add_argument("--payload", type=Path, help="folder with minimap jars and the Dark Glass launcher")
    ap.add_argument("--out", type=Path, default=ROOT / "dist" / "MonMMO-Patcher")
    ap.add_argument("--embed-all", action="store_true")
    a = ap.parse_args()

    out = a.out
    work = out / ".work"
    payload_out = out / "payload"
    work.mkdir(parents=True, exist_ok=True)

    resources = []
    if a.jar:
        subprocess.run([sys.executable, str(HERE / "split_title_art.py"), str(a.jar), str(work)], check=True)
        resources += [work / "MonMMO-DarkGlass-Patch.jar", work / "MonMMO-DarkGlass-TitleArt.jar"]
    bg = ASSETS / "wizard-bg.jpg"
    if bg.is_file():
        resources.append(bg)

    if a.payload:
        for name in SIDE_PAYLOAD:
            f = a.payload / name
            if not f.is_file():
                continue
            if a.embed_all and not name.endswith((".part0", ".part1")):
                resources.append(f)
            else:
                payload_out.mkdir(parents=True, exist_ok=True)
                shutil.copy2(f, payload_out / name)
                print(f"payload/{name}")

    exe = out / "MonMMO-Patcher.exe"
    cmd = compiler() + ["/optimize+", "/target:winexe", f"/out:{exe}"]
    cmd += [f"/r:{r}" for r in REFS]
    for r in resources:
        cmd.append(f"/resource:{r},{r.name}")
    cmd.append(str(SRC))
    res = subprocess.run(cmd, capture_output=True, text=True)
    print((res.stdout + res.stderr).strip())
    if res.returncode != 0:
        sys.exit(f"compiler exited with {res.returncode}")
    shutil.rmtree(work, ignore_errors=True)
    print(f"Built {exe} ({exe.stat().st_size:,} bytes), embedded: {', '.join(r.name for r in resources) or 'nothing'}")


if __name__ == "__main__":
    main()
