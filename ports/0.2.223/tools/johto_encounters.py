"""Adds Johto wild grass and surf tables from a DSPRE SoulSilver extraction to the minimap data.

MonMMO's Johto map keys are 4/<HGSS header id>/<n>. A header's first byte is its wild encounter
file (0xFF = none). Only maps whose header matrix matches the minimap surface are used.
Usage: johto_encounters.py <DSPRE folder> <maps.json> <maps.tsv in> <encounters.tsv in> <out dir>
"""
import collections, json, os, struct, sys

dspre, maps_json, maps_in, enc_in, out = sys.argv[1:6]
arm9 = open(os.path.join(dspre, "arm9", "arm9.bin"), "rb").read()
TABLE, SIZE = 0xF6BE0, 24
assert struct.unpack_from("<H", arm9, TABLE + 61 * SIZE + 4)[0] == 100, "header table not found"
names = [m["en_US"] for m in json.load(open(os.path.join(dspre, "expanded", "textArchives", "0237.json"), encoding="utf8"))["messages"]]
maps = json.load(open(maps_json, encoding="utf8"))["maps"]
enc_lines = [l for l in open(enc_in, encoding="utf8").read().split("\n") if l]
known = {}
for l in enc_lines:
    p = l.split("\t")
    known[int(p[2])] = p[3]

FIXED = {83: "Farfetch'd"}

def name(sp):
    if sp in FIXED:
        return FIXED[sp]
    if sp in known:
        return known[sp]
    n = names[sp] if sp < len(names) else str(sp)
    return " ".join(w[:1] + w[1:].lower() for w in n.split(" "))

GRASS = [20, 20, 10, 10, 10, 10, 5, 5, 4, 4, 1, 1]
SURF = [60, 30, 5, 4, 1]
# HGSS times: morning 4-10, day 10-20, night 20-4. Short tags keep the drawer's columns readable.
SHORT = {(0, 1): "Day", (2,): "Night", (0,): "Morn", (1,): "Noon", (0, 2): "Morn+Ngt", (1, 2): "Noon+Ngt"}

def fmt(x):
    return ("%.1f" % x).rstrip("0").rstrip(".")

def grass(b):
    lv = list(b[8:20])
    per = collections.defaultdict(lambda: [0.0, 99, 0, set()])
    for t in range(3):
        sp = struct.unpack_from("<12H", b, 20 + 24 * t)
        for i, s in enumerate(sp):
            if not s:
                continue
            e = per[s]
            e[0] += GRASS[i] / 3.0
            e[1] = min(e[1], lv[i]); e[2] = max(e[2], lv[i]); e[3].add(t)
    rows = []
    for s, (w, lo, hi, ts) in per.items():
        det = "Lv %d" % lo if lo == hi else "Lv %d-%d" % (lo, hi)
        if len(ts) < 3:
            det += " " + SHORT[tuple(sorted(ts))]
        rows.append((s, det, w))
    return rows

def surf(b):
    per = collections.defaultdict(lambda: [0.0, 99, 0])
    for i in range(5):
        lo, hi, s = struct.unpack_from("<BBH", b, 100 + 4 * i)
        if not s:
            continue
        e = per[s]; e[0] += SURF[i]; e[1] = min(e[1], lo); e[2] = max(e[2], hi)
    return [(s, "Lv %d" % lo if lo == hi else "Lv %d-%d" % (lo, hi), w) for s, (w, lo, hi) in per.items()]

new_enc, tags, used = [], {}, 0
for key, m in maps.items():
    r, h, _ = key.split("/")
    if r != "4" or not m.get("surface", "").startswith("johto/map_matrix_"):
        continue
    h = int(h)
    if h >= 540:
        continue
    hdr = arm9[TABLE + h * SIZE: TABLE + h * SIZE + SIZE]
    if struct.unpack_from("<H", hdr, 4)[0] != int(m["surface"].rsplit("_", 1)[1]) or hdr[0] == 0xFF:
        continue
    b = open(os.path.join(dspre, "unpacked", "encounters", "%04d" % hdr[0]), "rb").read()
    methods = []
    for method, rate_byte, rows in (("grass", 0, grass(b) if b[0] else []), ("surf", 1, surf(b) if b[1] else [])):
        if not rows:
            continue
        methods.append(method)
        for s, det, w in sorted(rows, key=lambda x: -x[2]):
            new_enc.append("\t".join([key, method, str(s), name(s), det, fmt(w)]))
    if methods:
        used += 1
        tags[key] = "Wild · Surf" if len(methods) == 2 else ("Wild" if methods == ["grass"] else "Surf")

old_keys = {l.split("\t")[0] for l in enc_lines}
assert not old_keys & set(tags), "Johto keys already have data"
map_lines = []
for l in open(maps_in, encoding="utf8").read().split("\n"):
    if not l:
        continue
    p = l.split("\t")
    if p[0] in tags and not p[6]:
        p[6] = tags[p[0]]
    map_lines.append("\t".join(p))
os.makedirs(out, exist_ok=True)
open(os.path.join(out, "encounters.tsv"), "w", encoding="utf8", newline="\n").write("\n".join(enc_lines + new_enc) + "\n")
open(os.path.join(out, "maps.tsv"), "w", encoding="utf8", newline="\n").write("\n".join(map_lines) + "\n")
print("johto maps with encounters", used, "rows", len(new_enc))
