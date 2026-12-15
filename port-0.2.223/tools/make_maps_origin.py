"""Adds each map's surface origin (columns 8-9) to the patch jar's darkglass/minimap/maps.tsv.

0.2.223 reports tile positions in surface coordinates; MinimapOrigin uses these columns to
convert them back to map-local tiles. Usage: make_maps_origin.py <patch.jar> <maps.json> <out.tsv>
"""
import json, sys, zipfile

jar, maps_json, out = sys.argv[1:4]
maps = json.load(open(maps_json, encoding="utf8"))["maps"]
lines = []
for line in zipfile.ZipFile(jar).read("darkglass/minimap/maps.tsv").decode("utf8").split("\n"):
    if not line:
        continue
    parts = line.split("\t")
    origin = (maps.get(parts[0]) or {}).get("surfaceOriginTiles") or [0, 0]
    lines.append("\t".join(parts[:7] + [str(origin[0]), str(origin[1])]))
open(out, "w", encoding="utf8", newline="\n").write("\n".join(lines) + "\n")
print(len(lines), "maps")
