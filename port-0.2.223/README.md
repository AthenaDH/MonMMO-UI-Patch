# Dark Glass port to client 0.2.223

MonMMO 0.2.223 reshuffled the obfuscated class and member names, and the 0.2.222 patch jar stopped the game from starting. This folder holds the port that ships in patcher v1.5.0.

## How the jar is built
1. `buildjar.py <out.jar> <skip list>` takes the 0.2.222 Dark Glass jar and remaps every class into 0.2.223 names. It uses `classmap.json` (classes), `members.pkl` (fields and methods) and the reflection string map in `remap.py`. Classes in the skip list are left to the game or replaced by hand ports.
2. `compile223.py <in.jar> <out.jar>` compiles the hand ports in `src/installed` against stubbed 0.2.223 jars and adds them. Those ports are `z/l` (draw helpers), `z/g/dc` (trainer bar / minimap host) and `z/g/MinimapOrigin`.
3. `fixmini.py` repoints the minimap's reflection names (aa fields bk→bx, af→ai, bd→bp, ai→al, at→aE; entity x→y, a(II)→b).
4. `patchmini_origin.py` makes three changes to the minimap:
   - 0.2.223 reports positions in surface (world) tiles. The player position and live markers go through `MinimapOrigin`, which takes the map's origin from `maps.tsv`.
   - Other players now spawn with sprite sheet/id -1. The player check accepts that as well as 0.
5. `make_maps_origin.py` writes `maps.tsv` with the origin columns.
   `johto_encounters.py` then adds Johto's grass and surf tables to `encounters.tsv` and fills in the Wild/Surf tag in `maps.tsv`. It reads a DSPRE extraction of Pokémon SoulSilver: MonMMO's Johto map keys are `4/<HGSS header id>/<n>`, and a header's first byte names its encounter file.
6. The PC/Summary mark hooks are added from `marks223.py` output (`z/g/ag`, `z/g/bu`).
7. Every `skins/testmmo/` file that 0.2.223 also ships (skin.properties and the 16 shared PNGs) is dropped from the jar. The 0.2.222 battle skin was made for the Dark Glass battle classes; with 0.2.223's own battle screen it overlapped the command titles, cut off type tags and broke the EXP bar. Dark Glass-only art (`cmd-*`, `glass-plate`, `panel-glass`, status icons and so on) stays for `DarkGlassArt`.

Skip list used for v1.5.0: z/ak, z/bc, z/cv, z/g/ag, z/g/bu, z/g/de, z/bl$a, z/bl$c, z/bl$c$a, z/l, z/g/da, z/b/cw, z/b/cx.

## Checks before installing
- `audit.py`: every reference resolves in 0.2.223.
- `access_audit.py`: no private or package access across classes.
- `vt/Verify223`: loads and initialises every class under the game's own `runtime\bin\java.exe` with `-Xverify:all`.
- An in-game run with `ingame.sh <jar> <tag>`. It always uses `--server game.monmmo.com:2106` and signs in as the saved character, so never run it while someone is playing on that account.

## Not shipped yet
`src/battle-wip` holds the Dark Glass battle move menu and Mega button port (`z/b/dd`, `z/b/de`, `DarkGlassBattle`). It compiles and loads but has not been tested in a battle, so v1.5.0 uses 0.2.223's own battle menu. 0.2.223 also has its own glass hotbar, which is used instead of ours.

The scripts expect the decompiled 0.2.222/0.2.223 clients and stubs from the original work folder, and some paths inside them are absolute.
