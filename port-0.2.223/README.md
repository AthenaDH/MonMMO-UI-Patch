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
7. The Dark Glass battle drawer (`src/installed/com/monmmo/client/z/b/dd.java`, `de.java`, `DarkGlassBattle.java`; they used to sit in `src/battle-wip`) is compiled in, and `merge_skin.py` lays the Dark Glass `skins/testmmo/skin.properties` over 0.2.223's: our value wins for every key we set, 0.2.223-only keys (such as `moveInfo.*`) stay, and lines are copied raw so escaped trailing spaces survive.
8. `w.java` (in-battle Summary) is a new Dark Glass drawer with 0.2.223's entry points. `DarkGlassDex.java` draws the Pokédex entry; `patch_dex.py` replaces the body of 0.2.223's `az.a(l, Area, az$a, Texture, String)` with a call to it.
9. The title-screen art (`ui/title-art/`) is no longer shipped.
10. `tools/wrap/WrapHud.java` (ASM 9) runs last, on the finished jar: `java -cp asm.jar:tools/wrap WrapHud in.jar out.jar`. It puts the trainer bar's per-frame draw (`z/g/dc.a(ShapeRenderer, SpriteBatch, BitmapFont, OrthographicCamera)`, which also draws the minimap, encounters drawer and tracker) and the HUD input processor (`z/g/HudLayout$1`) inside try/catch. An error there now skips that frame's HUD instead of closing the game. `src/installed/com/monmmo/darkglass/DarkGlassSafety.java` (compiled with `--release 11`) does the reporting: it keeps the last 800 lines the game prints and, on a HUD error or a real crash, writes them with the stack trace to `%LOCALAPPDATA%\MonMMO\darkglass-logs\darkglass-<hud|crash>-<time>.log`. Nothing is written while all is well.
11. Changing a HUD class that comes from the 0.2.222 source (`src/.../HudLayout`, `cc`, `MinimapWidget`, `s`, `aq`, ...) without redoing steps 1-10: build it with `build/incremental_build.py` against the 0.2.222 client and the old 0.2.222 patch jar, compile any changed hand port (`dc`) with `compile223.py <current jar> <stage jar>`, then `tools/assemble.py <stage jar> <new 0.2.222 jar> <out jar> z/g/HudLayout,z/g/cc,...` remaps those tops into 0.2.223 names, swaps them in, re-runs `fixmini.py` + `patchmini_origin.py` when MinimapWidget is among them and re-applies WrapHud. Always include `z/g/HudLayout` (its input processor must be wrapped exactly once). With no ASM jar around, assemble builds WrapHud against JDK 11's internal copy of ASM.
12. `tools/bh/BattleShot.java` and `UiShot.java` render the battle menus, Summary and Pokédex entry offscreen with the game's Java, for checking without a battle.

Skip list used for v1.5.0 and v1.5.2: z/ak, z/bc, z/cv, z/g/ag, z/g/bu, z/g/de, z/bl$a, z/bl$c, z/bl$c$a, z/l, z/g/da, z/b/cw, z/b/cx.

## Checks before installing
- `audit.py`: every reference resolves in 0.2.223.
- `access_audit.py`: no private or package access across classes.
- `vt/Verify223`: loads and initialises every class under the game's own `runtime\bin\java.exe` with `-Xverify:all`.
- An in-game run with `ingame.sh <jar> <tag>`. It always uses `--server game.monmmo.com:2106` and signs in as the saved character, so never run it while someone is playing on that account.

## Not shipped yet
The Dark Glass battle menu port (`z/b/dd`, `z/b/de`, `DarkGlassBattle`) is installed since v1.5.2; it was checked with offscreen renders of the command menu, move list, move details and HP/EXP boxes. 0.2.223 also has its own glass hotbar, which is used instead of ours.

The scripts expect the decompiled 0.2.222/0.2.223 clients and stubs from the original work folder, and some paths inside them are absolute.
