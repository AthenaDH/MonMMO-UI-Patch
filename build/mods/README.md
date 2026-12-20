# PokeMMO mods for MonMMO

Converters that turn community PokeMMO `.mod` files (plain zips of images) into
files the MonMMO 0.2.222 bake already understands. No Java changes, and no
converted art is kept in this repository: run them on your own `.mod` files.

| Script | Mod | What it writes (under `baked/`) |
|---|---|---|
| `convert_hd_items.py` | HD items DW (Verdep) | `ui/icons/item/<wireId>.png` for the 586 items MonMMO has (PokeMMO and MonMMO share item wire ids). 48x48; every screen fits icons into a fixed box. |
| `convert_better_shiny.py` | Better Shiny Mod + aura (zDaarkraai) | `ui/battle/species/<stem>-anim-shinyaura.png` + `shinyAnim` / `backShinyAnim` entries in `species/index.json` (animated aura on shiny fronts and backs), shiny front/back stills, Gen 1-4 `sprites/4/shiny/<sheet>.png` and Gen 5 `sprites/followers-mod/<10000+dex>.png` followers. |
| `convert_gen8_icons.py` | Gen. 8 Style Icons Revised (Lynet) | `ui/icons/mon/<species>.png` and `-shiny.png` for species present in the supplied mod. Neutral art is used when available; the current client icon lookup does not select gender or form. |

```
python3 build/mods/convert_hd_items.py  "<mod>" <game>/baked/ui/items.json out/hd
python3 build/mods/convert_better_shiny.py "<mod>" <game>/baked out/shiny     # ~3 min, pngquant optional
python3 build/mods/pack_parts.py out/shiny dist/better-shiny better-shiny "Better Shiny"
python3 build/mods/convert_gen8_icons.py "Mods/Original .mod files/gen8-style-icons-revised" <game>/baked out/gen8-icons
python3 build/mods/pack_parts.py out/gen8-icons Mods/converted/gen8-icons gen8-icons "Gen. 8 Style Icons Revised"
```

`pack_parts.py` makes a folder with `Install-*.bat` / `Uninstall-*.bat`
(`installer/install.ps1`): it backs up every file it replaces to
`<game>/baked.before-*`, records added files, and refuses to run if the bake's
`species/index.json` changed since conversion (re-convert after a re-bake).

Client facts the converters rely on (decompiled `z/b/d`, `z/b/x`, `z/b/cz`, `ab/ef`):
* a shiny battler plays `shinyAnim` only if the record also has an idle `anim`,
  and `backShinyAnim` only with a normal `backAnim` (`z/b/d.a(e, shiny, back)`). No baked
  species has a `backAnim` and 32 have no front `anim`, so the converter adds a one-cell
  strip of the normal still there: normal battlers draw exactly as before, shiny ones animate.
* placement uses each image's own opaque bounds; size is `opaqueH / cellH` for
  `platinum` fronts (so those cells are padded to 80 px, the DS canvas) and
  `opaqueH / 80` for `bw` backs.
* follower sheets are 2 cols x 4 rows of 32 px, rows facing down, up, left, right.

`tests/ShinyAuraSmoke.java` loads a bake through the client's own `z/b/d` and
draws normal vs shiny battlers with the battle screen's sizing (needs JDK 25 + xvfb).
