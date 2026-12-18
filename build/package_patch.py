"""Package all modified Dark Glass UI classes into dist/MonMMO-DarkGlass-Patch.jar."""

import json
import os
import struct
import zipfile
from pathlib import Path

from shadow_compile import NESTED_FROM_CLIENT

WS = Path(os.environ.get("MONMMO_WS", r"c:\Users\Harun\Desktop\MonMMO 0.2.222 UI Source"))
SHADOW_OUT = WS / "build" / "shadow-out"
CLIENT_JAR = Path(os.environ.get("MONMMO_CLIENT_JAR", r"C:\Users\Harun\AppData\Local\MonMMO\game\MonMMO\app\client-0.2.222.jar"))
MINIMAP_DATA_DIR = WS / "minimap data" / "monmap-data"
DIST_JAR = WS / "dist" / "MonMMO-DarkGlass-Patch.jar"

# Rewritten outer classes whose nested classes are only re-declared so javac can compile the
# outer one: ship the outer class and keep the client's own nested classes (enum names etc.).
KEEP_CLIENT_INNER_CLASSES = (
    "com/monmmo/client/z/b/ar$",
    "com/monmmo/client/z/b/at$",
)

ENUM_RENAME_MAP = {
    b"b": b"LIQUID_GLASS",
    b"c": b"DARK",
    b"d": b"CLASSIC",
    b"e": b"DPPT",
}


def parse_constant_pool(data: bytes):
    """Parse constant pool entries starting at byte 8 and return (cp_entries, body_offset)."""
    pos = 8
    cp_count = struct.unpack(">H", data[pos : pos + 2])[0]
    pos += 2
    entries = [None]  # 1-indexed
    i = 1
    while i < cp_count:
        tag = data[pos]
        if tag == 1:
            ln = struct.unpack(">H", data[pos + 1 : pos + 3])[0]
            raw_utf = data[pos + 3 : pos + 3 + ln]
            entries.append((tag, raw_utf))
            pos += 3 + ln
        elif tag in (3, 4):
            entries.append((tag, data[pos + 1 : pos + 5]))
            pos += 5
        elif tag in (5, 6):
            entries.append((tag, data[pos + 1 : pos + 9]))
            pos += 9
            entries.append(None)
            i += 1
        elif tag in (7, 8, 16, 19, 20):
            entries.append((tag, struct.unpack(">H", data[pos + 1 : pos + 3])[0]))
            pos += 3
        elif tag in (9, 10, 11, 12, 17, 18):
            entries.append((tag, struct.unpack(">HH", data[pos + 1 : pos + 5])))
            pos += 5
        elif tag == 15:
            entries.append((tag, data[pos + 1 : pos + 4]))
            pos += 4
        else:
            raise ValueError(f"Unsupported CP tag {tag} at offset {pos}")
        i += 1
    return entries, pos


def serialize_class(header: bytes, entries: list, tail: bytes) -> bytes:
    """Serialize header + rebuilt constant pool + classfile body tail."""
    out = bytearray(header[:8])
    out.extend(struct.pack(">H", len(entries)))
    i = 1
    while i < len(entries):
        entry = entries[i]
        tag, val = entry
        out.append(tag)
        if tag == 1:
            out.extend(struct.pack(">H", len(val)))
            out.extend(val)
        elif tag in (3, 4, 5, 6, 15):
            out.extend(val)
            if tag in (5, 6):
                i += 1
        elif tag in (7, 8, 16, 19, 20):
            out.extend(struct.pack(">H", val))
        elif tag in (9, 10, 11, 12, 17, 18):
            out.extend(struct.pack(">HH", val[0], val[1]))
        i += 1
    out.extend(tail)
    return bytes(out)


def unshadow_classfile(data: bytes, rename_n_enum: bool = False) -> bytes:
    """Strip _p/ shadowing and restore colliding inner class names in constant pool."""
    entries, body_off = parse_constant_pool(data)
    new_entries = [None] * len(entries)
    for idx in range(1, len(entries)):
        item = entries[idx]
        if item is None:
            continue
        tag, val = item
        if tag == 1:
            if b"com/monmmo/client_p" in val:
                val = val.replace(b"_p/", b"/").replace(b"client_p", b"client")
            if b"ak$c$c_" in val:
                val = val.replace(b"ak$c$c_", b"ak$c$c")
            if b"l$b$b_" in val:
                val = val.replace(b"l$b$b_", b"l$b$b")
            if (b"bh$a$a_" in val):
                val = val.replace(b"bh$a$a_", b"bh$a$a")
            if (b"aq$b$b_" in val):
                val = val.replace(b"aq$b$b_", b"aq$b$b")
            if (b"bl$b$b_" in val):
                val = val.replace(b"bl$b$b_", b"bl$b$b")
        new_entries[idx] = (tag, val)

    if rename_n_enum:
        seen = {}
        for idx in range(1, len(new_entries)):
            item = new_entries[idx]
            if item and item[0] == 8:  # CONSTANT_String
                str_utf = new_entries[item[1]][1]
                if str_utf in ENUM_RENAME_MAP:
                    if str_utf in seen:
                        raise RuntimeError(f"Multiple CONSTANT_String entries for {str_utf!r} in n.class")
                    seen[str_utf] = idx
        if set(seen.keys()) != set(ENUM_RENAME_MAP.keys()):
            raise RuntimeError(f"Expected enum string literals {set(ENUM_RENAME_MAP)}, found {set(seen)}")
        for short_name, full_name in ENUM_RENAME_MAP.items():
            utf_idx = len(new_entries)
            new_entries.append((1, full_name))
            str_cp_idx = seen[short_name]
            new_entries[str_cp_idx] = (8, utf_idx)

    return serialize_class(data, new_entries, data[body_off:])


def patch_enum_default_clinit(raw_bytes: bytes, cls_internal: bytes, old_field: bytes, new_field: bytes, target_field: bytes) -> bytes:
    """Patch `getstatic <old_field>; putstatic <target_field>` in original enum <clinit>."""
    entries, _ = parse_constant_pool(raw_bytes)

    def utf(idx):
        return entries[idx][1] if entries[idx] and entries[idx][0] == 1 else b""

    def find_fieldref(field_name: bytes) -> int:
        for idx in range(1, len(entries)):
            item = entries[idx]
            if item and item[0] == 9:  # Fieldref
                cls_i, nat_i = item[1]
                cls_nm = utf(entries[cls_i][1])
                fn_nm = utf(entries[nat_i][1][0])
                if cls_nm == cls_internal and fn_nm == field_name:
                    return idx
        raise RuntimeError(f"Fieldref {cls_internal.decode()}.{field_name.decode()} not found")

    old_idx = find_fieldref(old_field)
    new_idx = find_fieldref(new_field)
    tgt_idx = find_fieldref(target_field)

    pat = b"\xb2" + struct.pack(">H", old_idx) + b"\xb3" + struct.pack(">H", tgt_idx)
    rep = b"\xb2" + struct.pack(">H", new_idx) + b"\xb3" + struct.pack(">H", tgt_idx)
    count = raw_bytes.count(pat)
    if count != 1:
        raise RuntimeError(f"Expected 1 occurrence of default assignment in {cls_internal.decode()}, found {count}")
    return raw_bytes.replace(pat, rep)


def main():
    DIST_JAR.parent.mkdir(parents=True, exist_ok=True)
    written = []
    with zipfile.ZipFile(DIST_JAR, "w", compression=zipfile.ZIP_DEFLATED) as zout:
        for root, _, files in sorted(os.walk(SHADOW_OUT)):
            for fname in sorted(files):
                if not fname.endswith(".class"):
                    continue
                fpath = Path(root) / fname
                rel = fpath.relative_to(SHADOW_OUT).as_posix()
                unsh_rel = rel.replace("_p/", "/").replace("ak$c$c_", "ak$c$c").replace("l$b$b_", "l$b$b").replace("bh$a$a_", "bh$a$a").replace("aq$b$b_", "aq$b$b").replace("bl$b$b_", "bl$b$b")
                if unsh_rel in NESTED_FROM_CLIENT or any(unsh_rel.startswith(p) for p in KEEP_CLIENT_INNER_CLASSES):
                    continue
                is_n = unsh_rel == "com/monmmo/client/z/h/n.class"
                patched = unshadow_classfile(fpath.read_bytes(), rename_n_enum=is_n)
                zout.writestr(unsh_rel, patched)
                written.append(unsh_rel)

        with zipfile.ZipFile(CLIENT_JAR, "r") as zin:
            ew_bytes = patch_enum_default_clinit(
                zin.read("com/monmmo/client/z/g/ew.class"),
                b"com/monmmo/client/z/g/ew",
                b"c",
                b"b",
                b"g",
            )
            ev_bytes = patch_enum_default_clinit(
                zin.read("com/monmmo/client/z/g/ev.class"),
                b"com/monmmo/client/z/g/ev",
                b"b",
                b"c",
                b"g",
            )
            zout.writestr("com/monmmo/client/z/g/ew.class", ew_bytes)
            zout.writestr("com/monmmo/client/z/g/ev.class", ev_bytes)
            written.extend(["com/monmmo/client/z/g/ew.class", "com/monmmo/client/z/g/ev.class"])

        asset_count = bundle_minimap_assets(zout)
        badge_count = bundle_badge_assets(zout)
        with zipfile.ZipFile(CLIENT_JAR, "r") as zin:
            skin_count = bundle_battle_skin(zout, zin)
            marks_count = bundle_mon_marks(zout, zin)

    print(f"Built {DIST_JAR} ({DIST_JAR.stat().st_size:,} bytes, {len(written)} classes, {asset_count} minimap assets, {badge_count} badge icons, {skin_count} battle skin files, {marks_count} shiny/alpha mark files)")


BATTLE_SKIN_DIR = Path(__file__).resolve().parent.parent / "assets" / "battle-skin"
BATTLE_SKIN_PREFIX = "skins/testmmo/"


def bundle_battle_skin(zout: zipfile.ZipFile, client_jar: zipfile.ZipFile) -> int:
    """Ship the Dark Glass battle skin over the client's built-in TestMMO skin.

    The client reads skins/testmmo/* through the class loader, and the patch jar is first on
    the classpath, so our files win. skin.properties is the client's own file with
    darkglass.properties appended (later keys win), so untouched keys follow game updates.
    """
    overrides = BATTLE_SKIN_DIR / "darkglass.properties"
    if not overrides.is_file():
        return 0
    base = client_jar.read(BATTLE_SKIN_PREFIX + "skin.properties").decode("utf-8")
    merged = base.rstrip("\n") + "\n\n" + overrides.read_text(encoding="utf-8")
    zout.writestr(BATTLE_SKIN_PREFIX + "skin.properties", merged.encode("utf-8"))
    count = 1
    for png in sorted(BATTLE_SKIN_DIR.glob("*.png")):
        zout.write(png, BATTLE_SKIN_PREFIX + png.name, compress_type=zipfile.ZIP_STORED)
        count += 1
    return count


UI_MARKS_DIR = Path(__file__).resolve().parent.parent / "assets" / "ui-marks"


def bundle_mon_marks(zout: zipfile.ZipFile, client_jar: zipfile.ZipFile) -> int:
    """Shiny / alpha marks for the PC slots and the Summary (see patch_mon_marks.py and MonMarks.java).

    ag and bu are taken from the client jar with one call each redirected to MonMarks, which
    must be in the jar too (compile com/monmmo/client/z/g/MonMarks.java with the other classes).
    bu also calls SummarySprite (com/monmmo/client/z/g/SummarySprite.java) for the animated sprite.
    """
    if not UI_MARKS_DIR.is_dir():
        return 0
    import patch_mon_marks as pm
    names = set(zout.namelist())
    count = 0
    for name, fn in (("ag", pm.patch_ag), ("bu", pm.patch_bu)):
        rel = pm.PKG + name + ".class"
        if rel in names:
            raise SystemExit(f"{rel} is already in the patch jar; patch_mon_marks needs the client's copy")
        zout.writestr(rel, fn(client_jar.read(rel)))
        count += 1
    for src, dst in (("shiny-mark.png", "ui/darkglass/shiny-mark.png"),
                     ("alpha-mark.png", "ui/darkglass/alpha-mark.png"),
                     ("summary-alpha-mark.png", "ui/alpha-mark.png")):
        zout.write(UI_MARKS_DIR / src, dst, compress_type=zipfile.ZIP_STORED)
        count += 1
    return count


def bundle_minimap_assets(zout: zipfile.ZipFile) -> int:
    maps_path = MINIMAP_DATA_DIR / "maps.json"
    static_path = MINIMAP_DATA_DIR / "monmap-static-data.json"
    minimaps_dir = MINIMAP_DATA_DIR / "minimaps"
    if not maps_path.is_file() or not minimaps_dir.is_dir():
        return 0

    maps_data = json.loads(maps_path.read_text(encoding="utf-8")).get("maps", {})
    map_lines = []
    for key, info in maps_data.items():
        rel_png = info.get("minimap") or ""
        if not rel_png or not (MINIMAP_DATA_DIR / rel_png).is_file():
            continue
        name = str(info.get("name", "")).replace("\t", " ").replace("\n", " ")
        region = str(info.get("region", "")).replace("\t", " ").replace("\n", " ")
        w = info.get("widthTiles", 0)
        h = info.get("heightTiles", 0)
        methods = set(info.get("encounterMethods") or [])
        if "grass" in methods and "surf" in methods:
            enc_tag = "Wild · Surf"
        elif "grass" in methods:
            enc_tag = "Wild"
        elif "surf" in methods:
            enc_tag = "Surf"
        else:
            enc_tag = ""
        map_lines.append(f"{key}\t{name}\t{region}\t{w}\t{h}\t{rel_png}\t{enc_tag}")
    zout.writestr("darkglass/minimap/maps.tsv", "\n".join(map_lines) + "\n")
    count = 1

    fac_lines = []
    enc_lines = []
    if static_path.is_file():
        st = json.loads(static_path.read_text(encoding="utf-8-sig"))
        for layer in st.get("data", {}).get("/markers.json", {}).get("sets", []):
            lid = layer.get("id")
            if lid == "facilities":
                for marker in layer.get("markers", []):
                    mk = marker.get("map", "")
                    if mk not in maps_data:
                        continue
                    label = str(marker.get("label", "")).replace("\t", " ")
                    icon = str(marker.get("icon", "")).replace("\t", " ")
                    mx = marker.get("x", 0)
                    my = marker.get("y", 0)
                    fac_lines.append(f"{mk}\t{label}\t{icon}\t{mx}\t{my}")
            elif lid in ("encounters", "encounters-surf"):
                method = "surf" if lid == "encounters-surf" else "grass"
                for area in layer.get("areas", []):
                    mk = area.get("map", "")
                    if mk not in maps_data:
                        continue
                    for entry in area.get("entries", []):
                        ekey = str(entry.get("key", ""))
                        if not ekey.startswith("species:"):
                            continue
                        sp_id = ekey.split(":", 1)[1]
                        sp_name = str(entry.get("label", "")).replace("\t", " ").replace("\n", " ")
                        detail = str(entry.get("detail", "") or "").replace("\t", " ").replace("\n", " ")
                        weight = entry.get("weight", 0)
                        enc_lines.append(f"{mk}\t{method}\t{sp_id}\t{sp_name}\t{detail}\t{weight}")
    zout.writestr("darkglass/minimap/facilities.tsv", "\n".join(fac_lines) + ("\n" if fac_lines else ""))
    zout.writestr("darkglass/minimap/encounters.tsv", "\n".join(enc_lines) + ("\n" if enc_lines else ""))
    count += 2

    for png in sorted(minimaps_dir.glob("*.png")):
        zout.write(png, f"darkglass/minimaps/{png.name}", compress_type=zipfile.ZIP_STORED)
        count += 1
    return count


BADGES_DIR = Path(__file__).resolve().parent.parent / "pokemon_pixel_badges_transparent"
BADGE_REGIONS = (
    (0, "Kanto", ("Boulder", "Cascade", "Thunder", "Rainbow", "Soul", "Marsh", "Volcano", "Earth")),
    (1, "Hoenn", ("Stone", "Knuckle", "Dynamo", "Heat", "Balance", "Feather", "Mind", "Rain")),
    (2, "Unova", ("Trio", "Basic", "Insect", "Bolt", "Quake", "Jet", "Freeze", "Legend")),
    (3, "Sinnoh", ("Coal", "Forest", "Cobble", "Fen", "Relic", "Mine", "Icicle", "Beacon")),
    (4, "Johto", ("Zephyr", "Hive", "Plain", "Fog", "Storm", "Mineral", "Glacier", "Rising")),
)


def bundle_badge_assets(zout: zipfile.ZipFile) -> int:
    if not BADGES_DIR.is_dir():
        return 0
    count = 0
    for region_idx, prefix, names in BADGE_REGIONS:
        for slot_idx, badge_name in enumerate(names):
            src = BADGES_DIR / f"{prefix}_{slot_idx + 1:02d}_{badge_name}_Badge.png"
            if src.is_file():
                zout.write(src, f"darkglass/badges/{region_idx}-{slot_idx}.png", compress_type=zipfile.ZIP_STORED)
                count += 1
    return count


if __name__ == "__main__":
    main()
