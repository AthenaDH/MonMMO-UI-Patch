"""Build dist/MonMMO-Patcher/ : the wizard exe plus its payload folder.

    python build/build_patcher.py [--jar <patch jar with title art>] [--payload <dir>] [--out <dir>] [--embed-all]

Inputs (all optional, a missing one just greys out that option in the wizard):
  --jar      The Dark Glass patch jar (HUD, battle UI, Mart, title art), e.g. the installed
             app\\MonMMO-DarkGlass-Patch.jar.
  --payload  Folder with MonMMO-DarkGlass-Minimap1.jar / Minimap2.jar (merged into the patch
             jar, so the game loads ONE Dark Glass jar) and monmmo-launcher-darkglass.exe (or
             its .part0/.part1, copied to <out>\\payload unless --embed-all).
  --embed-all  Also embed the minimap jars and launcher in the exe instead of shipping them in
             the payload folder (launcher .part0/.part1 are joined first).
  --mods     Folder whose subfolders are converted mod packages (*-manifest.json + *.zip, from
             build/mods). Embedded as resources mods/<subfolder>/<file>. Mod art lives only in
             the built exe, never in this repo.

The HUD jar, title art jar and wizard-bg.jpg are always embedded.

Compiler: csc.exe from .NET Framework 4 on Windows, else mcs (mono) against the .NET Framework 4.8
reference assemblies (downloaded from nuget.org once, or NETFX_REFS=<dir>), so the exe only uses
APIs that exist on Windows.
"""

import argparse
import shutil
import subprocess
import sys
from pathlib import Path

HERE = Path(__file__).resolve().parent
ROOT = HERE.parent
SRC = HERE / "DarkGlassPatcher.cs"
SOURCES = [SRC, HERE / "MovingBattlers.cs"]  # Moving Battlers downloads its art at install time
ASSETS = HERE / "patcher-assets"
CSC = Path(r"C:\Windows\Microsoft.NET\Framework64\v4.0.30319\csc.exe")
REFS = ["System.dll", "System.Core.dll", "System.Drawing.dll", "System.Windows.Forms.dll",
        "System.IO.Compression.dll", "System.IO.Compression.FileSystem.dll", "System.Web.Extensions.dll"]
MERGE_INTO_PATCH = ["MonMMO-DarkGlass-TitleArt.jar", "MonMMO-DarkGlass-Minimap1.jar", "MonMMO-DarkGlass-Minimap2.jar"]
SIDE_PAYLOAD = ["monmmo-launcher-darkglass.exe", "DarkGlass-Updater.exe",
                "monmmo-launcher-darkglass.part0", "monmmo-launcher-darkglass.part1"]


REFS_NUPKG = ("https://api.nuget.org/v3-flatcontainer/microsoft.netframework.referenceassemblies.net48/1.0.3/"
              "microsoft.netframework.referenceassemblies.net48.1.0.3.nupkg")


def netfx_refs() -> Path:
    import os
    import urllib.request
    import zipfile
    if os.environ.get("NETFX_REFS"):
        return Path(os.environ["NETFX_REFS"])
    cache = Path.home() / ".cache" / "netfx48-refs"
    refs = cache / "build" / ".NETFramework" / "v4.8"
    if not (refs / "mscorlib.dll").is_file():
        cache.mkdir(parents=True, exist_ok=True)
        pkg = cache / "refs.nupkg"
        urllib.request.urlretrieve(REFS_NUPKG, pkg)
        zipfile.ZipFile(pkg).extractall(cache)
    return refs


def compiler():
    """Returns (command prefix, reference args)."""
    if CSC.is_file():
        return [str(CSC), "/nologo"], [f"/r:{r}" for r in REFS]
    mcs = shutil.which("mcs")
    if mcs:
        refs = netfx_refs()
        return [mcs, "-nologo", "-nostdlib", f"-r:{refs / 'mscorlib.dll'}"], [f"-r:{refs / r}" for r in REFS]
    sys.exit("Neither csc.exe (.NET Framework 4) nor mcs (mono) was found.")


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--jar", type=Path, help="patch jar that holds the title art")
    ap.add_argument("--payload", type=Path, help="folder with minimap jars and the Dark Glass launcher")
    ap.add_argument("--out", type=Path, default=ROOT / "dist" / "MonMMO-Patcher")
    ap.add_argument("--embed-all", action="store_true")
    ap.add_argument("--mods", type=Path, help="folder of converted mod packages to build in")
    a = ap.parse_args()

    out = a.out
    work = out / ".work"
    payload_out = out / "payload"
    work.mkdir(parents=True, exist_ok=True)

    resources = []  # (file, resource name)
    if a.jar:
        import zipfile
        merged = work / "MonMMO-DarkGlass-Patch.jar"
        sources = [a.jar] + ([a.payload / n for n in MERGE_INTO_PATCH if (a.payload / n).is_file()] if a.payload else [])
        seen = set()
        with zipfile.ZipFile(merged, "w", zipfile.ZIP_DEFLATED) as zout:
            for src in sources:
                with zipfile.ZipFile(src) as zin:
                    for info in zin.infolist():
                        if info.filename in seen:
                            continue  # first jar wins (the patch jar)
                        seen.add(info.filename)
                        zout.writestr(info, zin.read(info))
        print(f"MonMMO-DarkGlass-Patch.jar: {len(seen)} entries from {', '.join(s.name for s in sources)}, {merged.stat().st_size:,} bytes")
        resources.append((merged, merged.name))
    bg = ASSETS / "wizard-bg.jpg"
    if bg.is_file():
        resources.append((bg, bg.name))

    if a.payload:
        parts = sorted(a.payload.glob("monmmo-launcher-darkglass.part*"))
        if a.embed_all and parts and not (a.payload / "monmmo-launcher-darkglass.exe").is_file():
            joined = work / "monmmo-launcher-darkglass.exe"
            with open(joined, "wb") as out_f:
                for part in parts:
                    out_f.write(part.read_bytes())
            resources.append((joined, joined.name))
        for name in SIDE_PAYLOAD:
            f = a.payload / name
            if not f.is_file():
                continue
            if a.embed_all:
                if not name.endswith((".part0", ".part1")):
                    resources.append((f, name))
            else:
                payload_out.mkdir(parents=True, exist_ok=True)
                shutil.copy2(f, payload_out / name)
                print(f"payload/{name}")

    if a.mods:
        for manifest in sorted(a.mods.glob("*/*-manifest.json")):
            pkg = manifest.parent
            for f in [manifest] + sorted(pkg.glob("*-index-patch.json")) + sorted(pkg.glob("*.zip")):
                resources.append((f, f"mods/{pkg.name}/{f.name}"))
            print(f"mod built in: {pkg.name}")

    exe = out / "MonMMO-Patcher.exe"
    prefix, refs = compiler()
    cmd = prefix + ["/optimize+", "/target:winexe", f"/out:{exe}"] + refs
    for f, name in resources:
        cmd.append(f"/resource:{f},{name}")
    cmd += [str(f) for f in SOURCES]
    res = subprocess.run(cmd, capture_output=True, text=True)
    print((res.stdout + res.stderr).strip())
    if res.returncode != 0:
        sys.exit(f"compiler exited with {res.returncode}")
    shutil.rmtree(work, ignore_errors=True)
    print(f"Built {exe} ({exe.stat().st_size:,} bytes), embedded: {', '.join(n for _, n in resources) or 'nothing'}")


if __name__ == "__main__":
    main()
