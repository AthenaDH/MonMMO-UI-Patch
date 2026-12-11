# MonMMO minimap and encounter data

This pack joins static [MonMap](https://map.monmmo.com/) data with the baked map art already installed on this computer. The site snapshot contains map geometry, encounters, and facility pins. The PNG files use the installed art.

## Look up the current route

Use the full map ID in the form `region/bank/map`. Kanto Route 11 is `0/3/29`. Use the ID as a key in both files so routes with the same name in different regions stay separate.

| File | Lookup |
|---|---|
| [maps.json](maps.json) | `maps[mapId]` gives the map name, tile dimensions, surface origin, chunk coordinates, and relative minimap PNG path. |
| [encounters.json](encounters.json) | `byMap[mapId]` gives the published `grass` and `surf` tables. Each table includes species, level ranges, weights, area polygons, and the encounter rate when provided. |
| [facilities.json](facilities.json) | `byMap[mapId]` gives facility pins and their tile coordinates. |
| [monmap-static-data.json](monmap-static-data.json) | Original static data, including the region overview layout and display settings. |

Load the PNG referenced by `minimap`. Position a marker at the center of the current tile using `(x + 0.5) / widthTiles` and `(y + 0.5) / heightTiles`. Use map-relative coordinates with the origin at top left. If your position is expressed in surface coordinates, subtract `surfaceOriginTiles` first.

If a map has no encounter entry, show **No encounter data**. The source lists grass and surf tables. Other encounter methods are unknown in this snapshot. Treat species weights as the values supplied by the site.

A null minimap path means the site supplied geometry but the relevant local art was unavailable. Check `localChunksMissing` to identify partial images.

## Regenerate

Run `python client-ui/export_monmap.py SNAPSHOT client-ui/monmap-data` from the project root. Replace `SNAPSHOT` with the path to the downloaded static export. The script reads installed map PNGs and writes the index, encounter tables, facility pins, and minimaps.
