import os
import re
import shutil
import struct
import zipfile
import subprocess
from pathlib import Path

APP_DIR = Path(os.environ.get("MONMMO_APP_DIR", r"C:\Users\Harun\Desktop\MONMMO\app"))
WS = Path(os.environ.get("MONMMO_WS", r"c:\Users\Harun\Desktop\MonMMO 0.2.222 UI Source"))
STUB_DIR = WS / "build" / "stub-app"
SHADOW_SRC = WS / "build" / "src-shadow"
SHADOW_OUT = WS / "build" / "shadow-out"

HI_JARS = [
    "baker-0.2.222.jar",
    "baker-png-0.2.222.jar",
    "bytecodec.jar",
    "client-0.2.222.jar",
    "common.jar",
    "desktop-0.2.222.jar",
    "kotlin-stdlib-2.3.21.jar",
    "network.jar",
    "pilot-0.2.222.jar",
    "protocols.game.jar",
    "protocols.login.jar",
]

MODIFIED_REL = [
    "com/monmmo/client/z/bs.java",
    "com/monmmo/client/z/g/n.java",
    "com/monmmo/client/z/bx.java",
    "com/monmmo/client/z/g/dx.java",
    "com/monmmo/client/z/g/db.java",
    "com/monmmo/client/z/l.java",
    "com/monmmo/client/z/g/da.java",
    "com/monmmo/client/z/g/MinimapWidget.java",
    "com/monmmo/client/z/g/HudLayout.java",
    "com/monmmo/client/z/g/WindowOcclusion.java",
    "com/monmmo/client/z/g/bz.java",
    "com/monmmo/client/z/bl.java",
    "com/monmmo/client/z/bm.java",
    "com/monmmo/client/z/g/cc.java",
    "com/monmmo/client/z/s.java",
    "com/monmmo/client/z/ak.java",
    "com/monmmo/client/z/g/fm.java",
    "com/monmmo/client/z/g/dr.java",
    "com/monmmo/client/z/g/ey.java",
    "com/monmmo/client/z/g/de.java",
    "com/monmmo/client/z/g/cd.java",
    "com/monmmo/client/z/g/bh.java",
    "com/monmmo/client/z/g/aq.java",
    "com/monmmo/client/z/h/n.java",
    "com/monmmo/client/z/g/dt.java",
    "com/monmmo/client/z/g/au.java",
    "com/monmmo/client/z/cq.java",
    "com/monmmo/client/z/g/ab.java",
    "com/monmmo/client/z/g/en.java",
    "com/monmmo/client/z/g/o.java",
    "com/monmmo/client/z/c.java",
    "com/monmmo/client/z/g/dl.java",
    "com/monmmo/client/z/cv.java",
    "com/monmmo/client/z/dd.java",
    "com/monmmo/client/z/bc.java",
    "com/monmmo/client/z/g/dk.java",
    "com/monmmo/client/z/h/m.java",
    "com/monmmo/client/z/g/bi.java",
    "com/monmmo/client/z/g/EncounterTracker.java",
    "com/monmmo/client/z/b/al.java",
    "com/monmmo/client/z/g/bo.java",
    "com/monmmo/client/z/b/cw.java",
    "com/monmmo/client/z/b/cx.java",
    "com/monmmo/client/z/b/ar.java",
    "com/monmmo/client/z/b/at.java",
    "com/monmmo/client/z/b/DarkGlassArt.java",
    "com/monmmo/client/z/b/DarkGlassBattle.java",
    "com/monmmo/client/z/g/MonMarks.java",
    "com/monmmo/client/z/g/SummarySprite.java",
]

# Outer class is rewritten, but these nested classes must come from the client jar (their
# decompiled source is only a compile-time stand-in), so package_patch.py leaves them out.
NESTED_FROM_CLIENT = {
    "com/monmmo/client/z/g/bo$a.class",
    "com/monmmo/client/z/g/bo$b.class",
    "com/monmmo/client/z/g/bo$c.class",
    "com/monmmo/client/z/g/bo$d.class",
}


def remap_internal_path(path: str) -> str:
    prefix = "com/monmmo/client/"
    if not path.startswith(prefix):
        return path
    rest = path[len(prefix):]
    parts = rest.split("/")
    if len(parts) == 1:
        return "com/monmmo/client_p/" + parts[0]
    pkgs = [p + "_p" for p in parts[:-1]]
    return "com/monmmo/client_p/" + "/".join(pkgs) + "/" + parts[-1]


CLIENT_TYPE_RE = re.compile(r"com/monmmo/client/[A-Za-z0-9_/$]+")


def remap_descriptor_or_name(text: str) -> str:
    if "com/monmmo/client/" not in text:
        return text
    return CLIENT_TYPE_RE.sub(lambda m: remap_internal_path(m.group(0)), text)


def patch_classfile(raw: bytes, cap_major: int = 55) -> bytes:
    if len(raw) < 10 or raw[:4] != b"\xCA\xFE\xBA\xBE":
        return raw
    minor, major, cp_count = struct.unpack_from(">HHH", raw, 4)
    pos = 10
    entries = [None]
    class_utf8_refs = set()
    string_utf8_refs = set()

    i = 1
    while i < cp_count:
        tag = raw[pos]
        pos += 1
        if tag == 1:
            length = struct.unpack_from(">H", raw, pos)[0]
            data_start = pos + 2
            entries.append((tag, raw[data_start:data_start + length]))
            pos = data_start + length
        elif tag in (3, 4):
            entries.append((tag, raw[pos:pos + 4]))
            pos += 4
        elif tag in (5, 6):
            entries.append((tag, raw[pos:pos + 8]))
            pos += 8
            entries.append(None)
            i += 1
        elif tag in (7, 8, 16, 19, 20):
            idx = struct.unpack_from(">H", raw, pos)[0]
            entries.append((tag, idx))
            if tag == 7:
                class_utf8_refs.add(idx)
            elif tag == 8:
                string_utf8_refs.add(idx)
            pos += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            entries.append((tag, raw[pos:pos + 4]))
            pos += 4
        elif tag == 15:
            entries.append((tag, raw[pos:pos + 3]))
            pos += 3
        else:
            raise ValueError(f"Unknown CP tag {tag} at {pos - 1}")
        i += 1

    rest_of_class = raw[pos:]
    # Also clear ACC_SYNTHETIC (0x1000) on class, inner-classes/fields/methods in compile-only stubs
    # so Kotlin `$default` trampolines and synthetic bridge helpers are visible to `javac`.
    rpos = 0
    access_flags, this_cls, super_cls, iface_cnt = struct.unpack_from(">HHHH", rest_of_class, rpos)
    access_flags &= ~0x1000
    rpos += 8 + 2 * iface_cnt
    # Read & rewrite access_flags on fields and methods, skipping attribute payloads cleanly
    mutable_rest = bytearray(rest_of_class)
    struct.pack_into(">H", mutable_rest, 0, access_flags)

    def strip_members(buf: bytearray, offset: int) -> int:
        cnt = struct.unpack_from(">H", buf, offset)[0]
        p = offset + 2
        for _ in range(cnt):
            m_flags = struct.unpack_from(">H", buf, p)[0]
            struct.pack_into(">H", buf, p, m_flags & ~0x1000)
            p += 6  # flags, name_idx, desc_idx
            attr_cnt = struct.unpack_from(">H", buf, p)[0]
            p += 2
            for _ in range(attr_cnt):
                attr_len = struct.unpack_from(">I", buf, p + 2)[0]
                p += 6 + attr_len
        return p

    after_fields = strip_members(mutable_rest, rpos)
    _ = strip_members(mutable_rest, after_fields)
    rest_of_class = bytes(mutable_rest)

    new_major = min(major, cap_major) if cap_major > 0 else major
    out = bytearray()
    out.extend(b"\xCA\xFE\xBA\xBE")
    out.extend(struct.pack(">HHH", minor, new_major, cp_count))

    for idx in range(1, cp_count):
        item = entries[idx]
        if item is None:
            continue
        tag, payload = item
        out.append(tag)
        if tag == 1:
            if b"com/monmmo/client/" not in payload or (
                idx in string_utf8_refs and idx not in class_utf8_refs and not payload.startswith(b"(") and not payload.startswith(b"L")
            ):
                bval = payload
            else:
                val_str = payload.decode("utf-8", errors="surrogatepass")
                bval = remap_descriptor_or_name(val_str).encode("utf-8", errors="surrogatepass")
            out.extend(struct.pack(">H", len(bval)))
            out.extend(bval)
        elif tag in (7, 8, 16, 19, 20):
            out.extend(struct.pack(">H", payload))
        else:
            out.extend(payload)

    out.extend(rest_of_class)
    return bytes(out)


def collect_classes_and_pkgs():
    known_classes = set()
    known_pkgs = set()
    for jn in ["client-0.2.222.jar", "desktop-0.2.222.jar"]:
        with zipfile.ZipFile(APP_DIR / jn, "r") as z:
            for name in z.namelist():
                if name.endswith(".class"):
                    internal = name[:-6]
                    known_classes.add(internal)
                    parts = internal.split("/")
                    for k in range(1, len(parts)):
                        known_pkgs.add("/".join(parts[:k]))
    return known_classes, known_pkgs


def build_shadow_stubs():
    if STUB_DIR.exists() and (STUB_DIR / "client-0.2.222.jar").exists():
        # Rebuild fresh each run only if missing or quick rewrite; fast enough to rebuild cleanly:
        pass
    STUB_DIR.mkdir(parents=True, exist_ok=True)
    for jn in HI_JARS:
        src_jar = APP_DIR / jn
        dst_jar = STUB_DIR / jn
        with zipfile.ZipFile(src_jar, "r") as zin, zipfile.ZipFile(dst_jar, "w", compression=zipfile.ZIP_STORED) as zout:
            for item in zin.infolist():
                if item.is_dir():
                    continue
                data = zin.read(item.filename)
                name = item.filename
                if name.endswith(".class"):
                    data = patch_classfile(data, cap_major=55)
                    if name.startswith("com/monmmo/client/"):
                        name = remap_internal_path(name[:-6]) + ".class"
                zout.writestr(name, data)


def fix_synthetic_constructors(text: str) -> str:
    # Strictly match consecutive `if (...) { var = expr; }` blocks directly inside ONE synthetic constructor body.
    if_block = r"(?:\s*if\s*\([^\n]*\([^)]+\)[^\n]*\)\s*\{\s*[A-Za-z0-9_]+\s*=\s*[^;\n]+;\s*\})+"
    pattern = re.compile(
        rf"(public\s+/\*\s*synthetic\s*\*/\s+[A-Za-z0-9_]+\([^)]*DefaultConstructorMarker[^)]*\)\s*\{{)({if_block})\s*\n\s+this\(([^;]+)\);\s*\n\s*\}}"
    )

    def repl(m):
        header, body, this_args = m.groups()
        cond_pattern = re.compile(r"if\s*\(([^\n]*\([^)]+\)[^\n]*)\)\s*\{\s*([A-Za-z0-9_]+)\s*=\s*([^;\n]+);\s*\}")
        var_exprs = {}
        for cm in cond_pattern.finditer(body):
            cond, var, expr = cm.group(1).strip(), cm.group(2).strip(), cm.group(3).strip()
            prev = var_exprs.get(var, var)
            var_exprs[var] = f"(({cond}) ? ({expr}) : ({prev}))"
        if not var_exprs:
            return m.group(0)
        args = [a.strip() for a in this_args.split(",")]
        new_args = [var_exprs.get(a, a) for a in args]
        return f"{header}\n        this(" + ", ".join(new_args) + ");\n    }"

    return pattern.sub(repl, text)


def remap_java_source(text: str, known_classes: set, known_pkgs: set) -> str:
    # Fix package declaration: com.monmmo.<seg2>.<seg3>... -> com.monmmo.<seg2>_p.<seg3>_p...
    def repl_pkg(m):
        parts = m.group(1).split(".")
        remapped = parts[:2] + [p + "_p" for p in parts[2:]]
        return f"package {'.'.join(remapped)};"

    text = re.sub(r"^package\s+(com\.monmmo\.client(?:\.[A-Za-z0-9_]+)*);", repl_pkg, text, flags=re.M)

    # Resolve `$` inner class chains cleanly: `pkg.Outer$Inner$Sub` -> `pkg_p.Outer.Inner.Sub`
    def resolve_dollar(m):
        prefix = m.group(1)
        inner = m.group(2).replace("$", ".")
        parts = prefix.split(".")
        pkg_segs = parts[:2] + [p + "_p" for p in parts[2:-1]]
        return ".".join(pkg_segs + [parts[-1]]) + "." + inner

    text = re.sub(r"\b(com\.monmmo\.client(?:\.[A-Za-z0-9_]+)+)\$([A-Za-z0-9_$]+)", resolve_dollar, text)

    # Resolve package prefix vs class boundary deterministically using deepest matching known package+class!
    def resolve_dotted(m):
        full = m.group(0)
        parts = full.split(".")
        # Skip already-remapped `com.monmmo.client_p` tokens
        if len(parts) >= 3 and parts[2] == "client_p":
            return full
        # `com.monmmo.client.z.{m,b,c}.a(...)` call static/singleton `a` on `z.{m,b,c}`, not subpackage `z.{m,b,c}.a`.
        if len(parts) >= 6 and parts[:6] in (["com", "monmmo", "client", "z", "m", "a"], ["com", "monmmo", "client", "z", "b", "a"], ["com", "monmmo", "client", "z", "c", "a"]):
            return f"com.monmmo.client_p.z_p.{parts[4]}.a" + ("." + ".".join(parts[6:]) if len(parts) > 6 else "")
        best_class_idx = -1
        # Check longest matching package path + class name from deepest to shallowest
        for i in range(len(parts) - 1, 2, -1):
            pkg_path = "/".join(parts[:i])
            cls_path = pkg_path + "/" + parts[i]
            if cls_path in known_classes and pkg_path in known_pkgs:
                # Special rule: check if parent is an existing class AND nested cls$next is actually an inner class when deeper isn't needed
                best_class_idx = i
                break

        if best_class_idx == -1:
            best_class_idx = len(parts) - 1

        pkg_segs = parts[:2] + [p + "_p" for p in parts[2:best_class_idx]]
        tail_segs = parts[best_class_idx:]
        return ".".join(pkg_segs + tail_segs)

    text = re.sub(r"\bcom\.monmmo\.client(?:\.[A-Za-z0-9_]+)+", resolve_dotted, text)
    text = fix_synthetic_constructors(text)
    return text


def main():
    known_classes, known_pkgs = collect_classes_and_pkgs()
    # New patch classes are absent from the installed client archive.
    for rel in MODIFIED_REL:
        known_classes.add(rel[:-5])
        known_pkgs.add(rel.rsplit("/", 1)[0])
    print(f"Loaded {len(known_classes)} classes across {len(known_pkgs)} packages")
    build_shadow_stubs()

    if SHADOW_SRC.exists():
        shutil.rmtree(SHADOW_SRC)
    if SHADOW_OUT.exists():
        shutil.rmtree(SHADOW_OUT)
    SHADOW_OUT.mkdir(parents=True, exist_ok=True)

    shadow_files = []
    for rel in MODIFIED_REL:
        src_file = WS / "src" / rel
        code = src_file.read_text(encoding="utf-8")
        new_code = remap_java_source(code, known_classes, known_pkgs)
        rel_shadow = remap_internal_path(rel[:-5]) + ".java"
        dst_file = SHADOW_SRC / rel_shadow
        dst_file.parent.mkdir(parents=True, exist_ok=True)
        dst_file.write_text(new_code, encoding="utf-8")
        shadow_files.append(str(dst_file).replace("\\", "/"))

    cp_jars = [str(p).replace("\\", "/") for p in STUB_DIR.glob("*.jar")]
    for p in APP_DIR.glob("*.jar"):
        if p.name not in HI_JARS and "natives" not in p.name:
            cp_jars.append(str(p).replace("\\", "/"))

    args_file = WS / "build" / "shadow-args.txt"
    lines = [
        "-Xmaxerrs", "500",
        "-encoding", "UTF-8",
        "-cp", '"' + os.pathsep.join(cp_jars) + '"',
        "-d", '"' + str(SHADOW_OUT).replace("\\", "/") + '"',
    ] + ['"' + f + '"' for f in shadow_files]
    args_file.write_text("\n".join(lines), encoding="utf-8")

    proc = subprocess.run(["javac", "@" + str(args_file)], capture_output=True, text=True)
    err_path = WS / "build" / "shadow-errs.txt"
    err_path.write_text(proc.stderr + "\n" + proc.stdout, encoding="utf-8")
    print(f"Shadow javac exit code: {proc.returncode}")
    err_lines = [l for l in proc.stderr.splitlines() if ": error:" in l]
    print(f"Total error lines: {len(err_lines)}")
    by_file = {}
    for l in err_lines:
        fn = l.split(": error:")[0].split("src-shadow")[-1].rsplit(":", 1)[0]
        by_file[fn] = by_file.get(fn, 0) + 1
    for k, v in sorted(by_file.items(), key=lambda x: -x[1]):
        print(f"  {v:3d}  {k}")
    raise SystemExit(proc.returncode)


if __name__ == "__main__":
    main()
