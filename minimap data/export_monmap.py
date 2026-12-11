"""Build a local minimap and encounter pack from a paired MonMap export."""

import argparse
from collections import defaultdict
from functools import lru_cache
import json
import os
from pathlib import Path
import re

from PIL import Image


MAP_ID = re.compile(r"\d+/\d+/\d+")
LEVEL = re.compile(r"Lv\s+(\d+)(?:-(\d+))?")
RATE = re.compile(r"(\d+)/(\d+) per step")
REGIONS = ("kanto", "hoenn", "unova", "sinnoh", "johto", "orre")
TILES_PER_CHUNK = 32
SOURCE_PIXELS_PER_TILE = 16
MAX_MINIMAP_SIDE = 1152


def write_json(path, value):
    with path.open("w", encoding="utf-8", newline="\n") as stream:
        json.dump(value, stream, ensure_ascii=False, separators=(",", ":"))
        stream.write("\n")


def index_encounters(layers, valid_maps):
    encounters = defaultdict(dict)
    facilities = defaultdict(list)
    for layer in layers:
        if layer["id"] == "facilities":
            for pin in layer["markers"]:
                if pin["map"] in valid_maps:
                    facilities[pin["map"]].append(pin)
            continue
        method = {"encounters": "grass", "encounters-surf": "surf"}.get(layer["id"])
        if method is None:
            continue
        for area in layer["areas"]:
            map_id = area["map"]
            if map_id not in valid_maps:
                raise ValueError(f"Encounter refers to an unknown map ID: {map_id}")
            if method in encounters[map_id]:
                raise ValueError(f"Duplicate {method} encounter for {map_id}")
            species = []
            metadata = []
            rate = None
            for entry in area["entries"]:
                kind, _, key = entry["key"].partition(":")
                if kind != "species":
                    metadata.append(entry)
                    if key == "rate" and (match := RATE.fullmatch(entry.get("detail", ""))):
                        rate = {"numerator": int(match[1]), "denominator": int(match[2])}
                    continue
                level = LEVEL.fullmatch(entry.get("detail", ""))
                species.append({
                    "id": int(key),
                    "name": entry["label"],
                    "weight": entry["weight"],
                    "minLevel": int(level[1]) if level else None,
                    "maxLevel": int(level[2] or level[1]) if level else None,
                    "detail": entry.get("detail"),
                })
            encounters[map_id][method] = {
                "species": species,
                "ratePerStep": rate,
                "metadata": metadata,
                "parts": area["parts"],
            }
    return dict(encounters), dict(facilities)


@lru_cache(maxsize=128)
def read_chunk(path):
    if not path.is_file():
        return None
    with Image.open(path) as source:
        return source.convert("RGBA")


def local_surface_aliases(baked_root):
    """Match Hoenn's extra maps to their verified local asset paths."""
    manifest = baked_root / "hoenn/gmisland/manifest.json"
    if not manifest.is_file():
        return {}
    data = json.loads(manifest.read_bytes())
    return {
        "1/" + bank_map.replace(":", "/"): "hoenn/" + matrix
        for bank_map, matrix in data["bankMapToMatrix"].items()
    }


def render_minimap(zone, baked_root, asset_surface):
    region = REGIONS[zone["region"]]
    surface = (baked_root / asset_surface).resolve()
    if not surface.is_relative_to(baked_root / region):
        raise ValueError(f"Unexpected surface path for {zone['key']}")
    origin_x, origin_y = zone["x"], zone["y"]
    width, height = zone["w"], zone["h"]
    if width <= 0 or height <= 0:
        return None, 0, len(zone["chunks"])
    scale = min(SOURCE_PIXELS_PER_TILE, MAX_MINIMAP_SIDE / max(width, height))
    result = Image.new("RGBA", (max(1, round(width * scale)), max(1, round(height * scale))))
    used = missing = 0
    for column, row in zone["chunks"]:
        chunk = read_chunk(surface / f"{column}_{row}.png")
        if chunk is None:
            missing += 1
            continue
        left, top = column * TILES_PER_CHUNK, row * TILES_PER_CHUNK
        right = left + chunk.width / SOURCE_PIXELS_PER_TILE
        bottom = top + chunk.height / SOURCE_PIXELS_PER_TILE
        overlap = (max(left, origin_x), max(top, origin_y),
                   min(right, origin_x + width), min(bottom, origin_y + height))
        if overlap[2] <= overlap[0] or overlap[3] <= overlap[1]:
            continue
        crop = tuple(round((position - offset) * SOURCE_PIXELS_PER_TILE)
                     for position, offset in zip(overlap, (left, top, left, top)))
        x0, y0, x1, y1 = (round((position - offset) * scale)
                          for position, offset in zip(overlap, (origin_x, origin_y, origin_x, origin_y)))
        if x1 <= x0 or y1 <= y0:
            continue
        src_crop = chunk.crop(crop)
        tw, th = x1 - x0, y1 - y0
        pixels = src_crop if src_crop.size == (tw, th) else src_crop.resize((tw, th), Image.Resampling.LANCZOS)
        result.alpha_composite(pixels, dest=(x0, y0))
        used += 1
    return (result if used else None), used, missing


def export(source, output, baked_root):
    snapshot = json.loads(source.read_text(encoding="utf-8-sig"))
    if snapshot.get("source") != "https://map.monmmo.com/":
        raise ValueError("Expected the MonMap static export.")
    data = snapshot["data"]
    catalog = data["/map_catalog.json"]
    zones = {zone["key"]: zone for zone in data["/ds_index.json"]["zones"]}
    if set(catalog) != set(zones) or not all(MAP_ID.fullmatch(key) for key in zones):
        raise ValueError("Map catalog and geometry index do not match.")

    encounters, facilities = index_encounters(data["/markers.json"]["sets"], catalog)
    world = {entry["key"]: entry for entry in data["/world.json"]["maps"]}
    aliases = local_surface_aliases(baked_root)
    maps = {}
    for map_id, zone in sorted(zones.items(), key=lambda item: tuple(map(int, item[0].split("/")))):
        asset_surface = zone["surface"]
        if not (baked_root / asset_surface).is_dir():
            asset_surface = aliases.get(map_id, asset_surface)
        minimap, used, missing = render_minimap(zone, baked_root, asset_surface)
        image_path = None
        if minimap is not None:
            image_path = "minimaps/" + map_id.replace("/", "-") + ".png"
            target = output / image_path
            target.parent.mkdir(parents=True, exist_ok=True)
            pal = minimap.quantize(colors=256, method=Image.Quantize.FASTOCTREE, dither=Image.Dither.NONE)
            pal.save(target, optimize=True)
        maps[map_id] = {
            "name": catalog[map_id]["name"] or zone["name"],
            "region": REGIONS[zone["region"]],
            "widthTiles": zone["w"],
            "heightTiles": zone["h"],
            "surface": zone["surface"],
            "assetSurface": asset_surface,
            "surfaceOriginTiles": [zone["x"], zone["y"]],
            "chunks": zone["chunks"],
            "worldPosition": world.get(map_id),
            "minimap": image_path,
            "localChunksUsed": used,
            "localChunksMissing": missing,
            "encounterMethods": sorted(encounters.get(map_id, {})),
        }

    output.mkdir(parents=True, exist_ok=True)
    write_json(output / "maps.json", {"schemaVersion": 1, "maps": maps})
    write_json(output / "encounters.json", {"schemaVersion": 1, "byMap": encounters})
    write_json(output / "facilities.json", {"schemaVersion": 1, "byMap": facilities})
    write_json(output / "monmap-static-data.json", snapshot)
    return len(maps), sum(bool(m["minimap"]) for m in maps.values()), len(encounters)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("snapshot", type=Path)
    parser.add_argument("output", type=Path)
    parser.add_argument("--baked-root", type=Path)
    args = parser.parse_args()
    baked = args.baked_root or Path(os.environ["LOCALAPPDATA"]) / "MonMMO/game/MonMMO/baked"
    maps, images, encounters = export(args.snapshot, args.output, baked.resolve(strict=True))
    print(f"Exported {maps:,} maps, {images:,} minimap images, and encounters for {encounters:,} maps.")


if __name__ == "__main__":
    main()
