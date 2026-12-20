# Folder layout (MonMMO 0.2.222 UI Source)

Organized on 2026-12-12. Nothing was deleted: old and leftover files are in `Archive\`.
Every move is listed in `Archive\organize-moves.csv` (From, To), so any of it can be put back.

## What is where

| Folder | What it holds |
|---|---|
| `Patcher\` | **The current patcher.** `MonMMO-Patcher.exe` = v1.3.3 build (v1.3.2 plus the Better Shiny install fix and animated shiny backs; HD Items + Better Shiny inside, no HD battle sprites). Safe to publish. `SHA256SUMS.txt` and `RELEASE_NOTES_v1.3.3.md` beside it. v1.3.2 is in `Archive\Release v1.3.2\`, the v1.3.0 Mart-fix build in `Archive\Release v1.3.0 (Mart fix)\`. |
| `PRIVATE - do not publish\` | Everything for the HD 3D Battle Sprites pack. The pack's developer asked that it not be shared publicly. Never upload this folder, never commit it. |
| `PRIVATE - do not publish\HD-Battle-Server\` | `hd-battlesprites-1.0.zip` + `hd-battlesprites.json`, the files for your own download server. |
| `PRIVATE - do not publish\Patcher with HD sprites download\` | The patcher build that has the "Get HD sprites..." button (built before the Mart fix). For your own use only. |
| `PRIVATE - do not publish\HD_BATTLESPRITES (original pack)\` | The original GIF pack, moved from `MODS\`. |
| `PRIVATE - do not publish\HD sprites transfer zips\` | The ~3 GB of zips used to send the pack to the cloud for conversion. Can be deleted by you once you no longer need them. |
| `Mods\Original .mod files\` | The PokeMMO `.mod` files (Better Shiny + aura, HD items DW). |
| `Mods\Converted\better-shiny\`, `Mods\Converted\hd-items\` | The converted MonMMO packages with their Install/Uninstall .bat files. They only use their own folder, so they still work here. |
| `Backgrounds\Title screen\` | The title-screen background images (was `Background\`). |
| `Backgrounds\Login screen\` | The launcher login background images (was `login background\`). |
| `Launcher\` | `Launch-DarkGlass-Launcher.bat` opens the Dark Glass launcher. A new launcher build (`monmmo-launcher-darkglass.part0` / `.part1`) now goes in `Launcher\parts\`. |
| `Reference\` | `example\` and `Monmmo decompiled\`, reference material. |
| `Archive\` | Old and leftover things, see below. |

## Left at the top level (the git repository)

`src\`, `build\`, `tests\`, `minimap data\`, `README.md`, `RELEASE_NOTES_v1.2.0.md`, `todo.md`, `.gitignore`,
`Launch-Real-MonMMO-DarkGlass.bat`, `Revert-Real-MonMMO-UI.bat`, plus `.git\` and `.rcs\`.
These belong to the MonMMO-UI-Patch repository and its build scripts, so they did not move.
The new folders above were added to `.gitignore` (local change, not committed) so they never end up in git.

## Archive

- `_removed-2026-12-12\`: the earlier clean-up (old patcher build + its parts, an early v1.3.0 jar set).
- `Release v1.3.0 (first build, parts, replaced by Mart fix)\`: the first v1.3.0 release patcher, still in 9 parts, with its checksum (its release notes moved to `Patcher\`).
- `v1.2.0 build + old dev launcher\`: the old `dist\` folder (v1.2.0 patch jar and patcher) and `Launch-DarkGlass-UI.bat`, which still works from there.
- `Used part-joiners (do not run)\`: the Make-*.bat files that joined downloaded parts. Their parts are already joined, and running one next to an exe would delete that exe first.
- `Old scripts\`: the launcher .bat from before the move (it pointed at the old `launcher-build\` folder).
- `recovered-gemini\`: an old saved AI chat (database + transcript).
- `organize-moves.csv`: the list of every move made.
