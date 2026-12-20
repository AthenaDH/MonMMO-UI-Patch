"""Compile the Dark Glass crash reporter (crash-reporter/client/src) and add it to a patch jar.

    python build/add_crash_reporter.py <MonMMO-DarkGlass-Patch.jar> [--out <jar>]

The classes only use the JDK (java.base + java.desktop), so they compile without the game's jars.
--release 21 keeps them loadable by the game's Java 25 and by older JDKs used in tests.
The patcher then points MonMMO.cfg's app.mainclass at com.monmmo.darkglass.CrashBoot.
"""
import argparse
import shutil
import subprocess
import sys
import tempfile
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "crash-reporter" / "client" / "src"
PREFIX = "com/monmmo/darkglass/"


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("jar", type=Path)
    ap.add_argument("--out", type=Path)
    a = ap.parse_args()
    out = a.out or a.jar
    with tempfile.TemporaryDirectory() as tmp:
        classes = Path(tmp) / "classes"
        sources = [str(p) for p in SRC.rglob("*.java")]
        javac = shutil.which("javac") or sys.exit("javac not found")
        subprocess.run([javac, "--release", "21", "-encoding", "UTF-8", "-d", str(classes)] + sources, check=True)
        built = sorted(p for p in classes.rglob("*.class"))
        tmpjar = Path(tmp) / "out.jar"
        # Only replace our own classes (and their nested ones): other Dark Glass classes share the package.
        ours = {p.stem for p in SRC.rglob("*.java")}

        def is_ours(name):
            if not name.startswith(PREFIX) or not name.endswith(".class"):
                return False
            return name[len(PREFIX):-len(".class")].split("$")[0] in ours

        with zipfile.ZipFile(a.jar) as zin, zipfile.ZipFile(tmpjar, "w", zipfile.ZIP_DEFLATED) as zout:
            for item in zin.infolist():
                if is_ours(item.filename):
                    continue  # replaced below
                zout.writestr(item, zin.read(item.filename))
            for p in built:
                zout.write(p, p.relative_to(classes).as_posix())
        shutil.copyfile(tmpjar, out)
    print(f"added {len(built)} crash reporter classes to {out}")


if __name__ == "__main__":
    main()
