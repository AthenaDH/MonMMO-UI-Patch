"""Build standalone self-contained dist/MonMMO-DarkGlass-Patcher.exe."""

import subprocess
from pathlib import Path

WS = Path(r"c:\Users\Harun\Desktop\MonMMO 0.2.222 UI Source")
CSC = Path(r"C:\Windows\Microsoft.NET\Framework64\v4.0.30319\csc.exe")
SRC = WS / "build" / "DarkGlassPatcher.cs"
PATCH_JAR = WS / "dist" / "MonMMO-DarkGlass-Patch.jar"
OUT_EXE = WS / "dist" / "MonMMO-DarkGlass-Patcher.exe"


def main():
    if not CSC.is_file():
        raise FileNotFoundError(f"csc.exe not found at {CSC}")
    if not PATCH_JAR.is_file():
        raise FileNotFoundError(f"Patch JAR missing: {PATCH_JAR}")

    OUT_EXE.parent.mkdir(parents=True, exist_ok=True)
    cmd = [
        str(CSC),
        "/nologo",
        "/optimize+",
        "/target:winexe",
        f"/out:{OUT_EXE}",
        "/r:System.dll",
        "/r:System.Drawing.dll",
        "/r:System.Windows.Forms.dll",
        f"/resource:{PATCH_JAR},MonMMO-DarkGlass-Patch.jar",
        str(SRC),
    ]
    res = subprocess.run(cmd, capture_output=True, text=True)
    if res.stdout:
        print(res.stdout.strip())
    if res.stderr:
        print(res.stderr.strip())
    if res.returncode != 0:
        raise RuntimeError(f"csc exited with {res.returncode}")
    print(f"Built {OUT_EXE} ({OUT_EXE.stat().st_size:,} bytes)")


if __name__ == "__main__":
    main()
