"""Incremental Dark Glass build: compile a few classes against client+installed patch, merge into the installed patch jar.

usage: python3 -I mart_build.py <repo> <installed_patch_jar> <out_jar> <rel.java>... [--exclude glob,...]
"""
import fnmatch
import os
import shutil
import subprocess
import sys
import zipfile
from pathlib import Path

repo = Path(sys.argv[1])
installed = Path(sys.argv[2])
out_jar = Path(sys.argv[3])
args = sys.argv[4:]
excludes = []
if "--exclude" in args:
    i = args.index("--exclude")
    excludes = args[i + 1].split(",")
    args = args[:i] + args[i + 2:]
rels = args

sys.path.insert(0, str(repo / "build"))
import shadow_compile as sc  # noqa: E402
import package_patch as pp  # noqa: E402

UP = Path(os.environ.get("MONMMO_APP_DIR", "/mnt/user-data/uploads/MonMMO/app"))
MB = Path(os.environ.get("MONMMO_BUILD_DIR", "/tmp/mb"))
APP = MB / "app"
WS = MB / "ws"

# 0. the build's app folder: every game jar except the client (overlaid below) and the patch itself
APP.mkdir(parents=True, exist_ok=True)
for jar in UP.glob("*.jar"):
    if jar.name in ("client-0.2.222.jar", installed.name) or "natives" in jar.name:
        continue
    dst = APP / jar.name
    if not dst.exists() or dst.stat().st_mtime < jar.stat().st_mtime:
        shutil.copy2(jar, dst)

# 1. overlay client jar = client + installed patch classes (so we compile against what actually runs)
overlay = APP / "client-0.2.222.jar"
if not overlay.exists() or overlay.stat().st_mtime < installed.stat().st_mtime:
    with zipfile.ZipFile(installed) as zp:
        pnames = {n for n in zp.namelist() if n.endswith(".class") and n.startswith("com/monmmo/client/")}
        with zipfile.ZipFile(UP / "client-0.2.222.jar") as zc, zipfile.ZipFile(overlay, "w", zipfile.ZIP_STORED) as zo:
            for it in zc.infolist():
                if it.is_dir() or it.filename in pnames:
                    continue
                zo.writestr(it.filename, zc.read(it.filename))
            for n in sorted(pnames):
                zo.writestr(n, zp.read(n))

sc.APP_DIR = APP
sc.WS = WS
sc.STUB_DIR = MB / "stub-app"
sc.SHADOW_SRC = MB / "src-shadow"
sc.SHADOW_OUT = MB / "shadow-out"
sc.MODIFIED_REL = rels

known_classes, known_pkgs = sc.collect_classes_and_pkgs()
for rel in rels:
    known_classes.add(rel[:-5])
    known_pkgs.add(rel.rsplit("/", 1)[0])
if not (sc.STUB_DIR / "client-0.2.222.jar").exists() or (sc.STUB_DIR / "client-0.2.222.jar").stat().st_mtime < overlay.stat().st_mtime:
    sc.build_shadow_stubs()
for d in (sc.SHADOW_SRC, sc.SHADOW_OUT):
    if d.exists():
        shutil.rmtree(d)
sc.SHADOW_OUT.mkdir(parents=True)
files = []
for rel in rels:
    code = (repo / "src" / rel).read_text(encoding="utf-8")
    dst = sc.SHADOW_SRC / (sc.remap_internal_path(rel[:-5]) + ".java")
    dst.parent.mkdir(parents=True, exist_ok=True)
    dst.write_text(sc.remap_java_source(code, known_classes, known_pkgs), encoding="utf-8")
    files.append(str(dst))
cp = [str(p) for p in sc.STUB_DIR.glob("*.jar")]
cp += [str(p) for p in APP.glob("*.jar") if p.name not in sc.HI_JARS]
# MONMMO_JAVAC / MONMMO_JAVAC_RELEASE: e.g. a JDK 11 javac and "" (the stubs are capped at class version 55)
javac = os.environ.get("MONMMO_JAVAC", "/usr/lib/jvm/java-25-openjdk-amd64/bin/javac")
release = os.environ.get("MONMMO_JAVAC_RELEASE", "25")
rel_args = ["--release", release] if release else []
proc = subprocess.run([javac, "-nowarn", "-Xmaxerrs", "200", "-encoding", "UTF-8"] + rel_args + ["-cp", os.pathsep.join(cp), "-d", str(sc.SHADOW_OUT)] + files, capture_output=True, text=True)
sys.stdout.write(proc.stderr[-20000:])
if proc.returncode:
    sys.exit("javac failed")

# 2. merge
fix = lambda s: s.replace("_p/", "/").replace("ak$c$c_", "ak$c$c").replace("l$b$b_", "l$b$b").replace("bh$a$a_", "bh$a$a").replace("aq$b$b_", "aq$b$b").replace("bl$b$b_", "bl$b$b")
new = {}
for root, _, fs in os.walk(sc.SHADOW_OUT):
    for f in fs:
        p = Path(root) / f
        rel = fix(p.relative_to(sc.SHADOW_OUT).as_posix())
        if any(fnmatch.fnmatchcase(rel, e) for e in excludes):
            print("excluded", rel)
            continue
        new[rel] = pp.unshadow_classfile(p.read_bytes())
outer = {r.split("$")[0].removesuffix(".class") for r in new}
with zipfile.ZipFile(installed) as zi, zipfile.ZipFile(out_jar, "w", zipfile.ZIP_DEFLATED) as zo:
    for it in zi.infolist():
        n = it.filename
        stem = n.removesuffix(".class").split("$")[0]
        if n.endswith(".class") and stem in outer:
            continue  # replaced by fresh build (outer + its nested/anon classes)
        zo.writestr(it, zi.read(n))
    for rel, data in sorted(new.items()):
        zo.writestr(rel, data)
print("wrote", out_jar, len(new), "classes:", ", ".join(sorted(new)))
