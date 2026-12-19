#!/usr/bin/env python3
"""Builds the /mods tree for the update server from Mods\\Converted, plus hd-battlesprites when --hd-battle is given
(its folder is the git-ignored "PRIVATE - do not publish\\HD-Battle-Server": hd-battlesprites.json + the ready package zip).

  python build/update-server/build_mods_server.py [--src Mods/Converted] [--out _cloud-handoff/mods-server] [--hd-battle <folder>]

Writes <out>/mods/mods.json (schema 1) and <out>/mods/<id>-<version>.zip. Each zip holds one converted package:
the *-manifest.json plus its *.zip parts (stored, they are already compressed). The launcher's updater downloads
it to darkglass\\mods-cache\\<id>\\ and runs `MonMMO-Patcher.exe --mod-install <that folder>`.
mods.json has one extra field the spec did not ask for: backupDir, so "Turn off" and the On/Off state work
without downloading anything.
"""
import argparse, hashlib, json, sys, tempfile, zipfile
from pathlib import Path

ALLOW = {  # id -> (folder, display name, summary, version)
    "better-shiny": ("better-shiny", "Better Shiny + aura", "Animated shiny aura on battle sprites and followers, shiny fronts and backs (Better Shiny Mod by zDaarkraai).", "1.5.1"),
    "hd-items": ("hd-items", "HD Items", "High resolution item icons for the bag and shops (HD items DW by Verdep).", "1.0"),
    "gen8-icons": ("gen8-icons", "Gen. 8 Style Icons", "Gen 8 style Pokemon box icons, normal and shiny (Gen. 8 Style Icons Revised by Lynet).", "1.0"),
}

def sha(p):
    h = hashlib.sha256()
    with open(p, "rb") as f:
        for b in iter(lambda: f.read(1 << 20), b""):
            h.update(b)
    return h.hexdigest()

def package_hd_items(folder):
    """Mods\\Converted\\hd-items has only the old script's hd-items.zip (icons/item/*.png). The patcher's package
    format needs paths under baked\\ (ui/icons/item/*.png) and a manifest, so re-root the same PNGs."""
    tmp = Path(tempfile.mkdtemp(prefix="hd-items-build-"))
    src = zipfile.ZipFile(Path(folder) / "hd-items.zip")
    out = tmp / "hd-items-01.zip"
    files = []
    with zipfile.ZipFile(out, "w", zipfile.ZIP_STORED) as z:
        for e in sorted(src.infolist(), key=lambda i: i.filename):
            if e.is_dir() or not e.filename.startswith("icons/item/") or not e.filename.endswith(".png"):
                continue
            name = "ui/" + e.filename
            z.writestr(name, src.read(e))
            files.append(name)
    man = tmp / "hd-items-manifest.json"
    man.write_text(json.dumps({"mod": "HD items DW (Verdep)", "backupDir": "baked.before-hd-items", "files": files}), encoding="utf-8")
    return [man, out]

def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--src", default="Mods/Converted")
    ap.add_argument("--out", default="_cloud-handoff/mods-server")
    ap.add_argument("--hd-battle", default=None, help="folder with hd-battlesprites.json + hd-battlesprites-<ver>.zip (private art, never committed)")
    a = ap.parse_args()
    src, out = Path(a.src), Path(a.out) / "mods"
    out.mkdir(parents=True, exist_ok=True)
    entries = []
    for mid, (folder, name, summary, ver) in ALLOW.items():
        d = src / folder
        if "battlesprites" in folder:
            sys.exit("hd-battlesprites is private")
        if mid == "hd-items" and not list(d.glob("*-manifest.json")):
            parts = package_hd_items(d)
        else:
            parts = sorted(d.glob("*-manifest.json")) + sorted(d.glob("*.zip"))
        man = next(p for p in parts if p.name.endswith("-manifest.json"))
        meta = json.loads(man.read_text(encoding="utf-8"))
        fname = f"{mid}-{ver}.zip"
        with zipfile.ZipFile(out / fname, "w", zipfile.ZIP_STORED) as z:
            for p in parts:
                z.write(p, p.name)
        n = len(meta.get("files", []))
        entries.append({"id": mid, "name": name, "summary": f"{summary} {n} files.", "version": ver, "file": fname,
                        "size": (out / fname).stat().st_size, "sha256": sha(out / fname), "backupDir": meta["backupDir"]})
        print(f"{fname}: {entries[-1]['size']/1048576:.1f} MB, {n} files")
    if a.hd_battle:
        d = Path(a.hd_battle)
        meta = json.loads((d / "hd-battlesprites.json").read_text(encoding="utf-8"))
        zsrc = d / meta["file"]
        assert zsrc.stat().st_size == meta["size"], "size differs from hd-battlesprites.json"
        if sha(zsrc) != meta["sha256"]:
            sys.exit("hd-battlesprites zip sha256 differs from hd-battlesprites.json")
        inner = zipfile.ZipFile(zsrc)
        im = json.loads(inner.read("hd-battlesprites-manifest.json").decode("utf-8"))
        dst = out / meta["file"]
        if not dst.exists() or dst.stat().st_size != meta["size"]:
            import shutil
            shutil.copyfile(zsrc, dst)
        entries.append({"id": "hd-battlesprites", "name": meta["name"], "summary": f"{meta['credit']}. {len(im['files'])} files.",
                        "version": meta["version"], "file": meta["file"], "size": meta["size"], "sha256": meta["sha256"], "backupDir": im["backupDir"]})
        print(f"{meta['file']}: {meta['size']/1048576:.0f} MB, {len(im['files'])} files")
    (out / "mods.json").write_text(json.dumps({"schema": 1, "mods": entries}, indent=2), encoding="utf-8")
    print("wrote", out / "mods.json")

main()
