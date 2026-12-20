# MonMMO Dark Glass UI/UX Patch

A non-destructive UI/UX overhaul and quality-of-life patch for **MonMMO (client 0.2.223)** featuring a **Dark Glass** theme, HD floor/route minimap, separate Encounters drawer, unified Link Party Trainer Bar, PokeMMO-style Encounter Tracker, Battle HUD auto-hide toggle, Instant Strings / Auto Talk menu, and responsive drag/pin/scale HUD layout.

> **Quick Install:** Download `MonMMO-Patcher.exe` from the [Latest Release](https://github.com/AthenaDH/MonMMO-UI-Patch/releases/latest), close MonMMO and the launcher, run it and choose *Install / Update*.

Current release: **v1.6.3** for client **0.2.223**. v1.6.2 adds a *Mods* page to the Dark Glass launcher to switch mods on and off (`Launcher/darkglass-ui`). From v1.6.1 the *MonMMO Dark Glass* desktop shortcut checks darkglass.nl for a newer patch and installs it in one click (`build/DarkGlassUpdater.cs`). v1.6.1 also adds the Dark Glass hotbar and the *Battles (Instant)* option. The release notes are on the [Releases page](https://github.com/AthenaDH/MonMMO-UI-Patch/releases).

### Client 0.2.223
0.2.223 renamed the client's obfuscated classes, so the 0.2.222 patch stopped the game from starting. v1.5.0 and v1.5.2 are rebuilt for 0.2.223 (see [`port-0.2.223/`](port-0.2.223/README.md)):
- Everything below works on 0.2.223. The minimap was updated because 0.2.223 reports positions in world tiles and tags other players differently.
- The hotbar uses 0.2.223's own new glass hotbar.
- v1.5.2 brings the Dark Glass battle screens back (command menu, move list, move details, HP and EXP boxes, on a skin merged onto 0.2.223's), plus a Dark Glass in-battle Summary and a new Pokédex entry screen after a catch. The extra title-screen backgrounds are no longer included.
- The Dark Glass launcher is built on the official launcher 0.8.85.

---

## What We Built

### 1. Dark Glass Theme & Overworld UI Overhaul
- **Dark Glass Surface & Palette** (`db.java`, `dx.java`, `z/h/n.java`, `z/h/m.java`, `z/l.java`, `z/cd.java`): Deep translucent navy-slate panels (`#15192E` / 90–94% alpha), subtle borders, lavender-purple active accents (`#BD9AFF`), gold highlights (`#FFDA68`), and crisp rounded-rect rendering.
- **Core Menu & Contrast Fixes** (`o.java`, `dl.java`, `dt.java`, `au.java`, `en.java`, `ab.java`, `dd.java`, `bc.java`, `cv.java`, `cq.java`, `de.java`, `cd.java`, `fm.java`, `dr.java`, `ey.java`, `z/c.java`, `z/bl.java`, `z/bm.java`, `z/bs.java`):
  - Fixed dark/unreadable button text, purple-on-purple selected states, centered bottom dock, and Pokédex (`o.java`) touch `ClassCastException`.

### 2. Top-Left Trainer Bar & Integrated Link Party Bar (`da.java`, `bi.java`)
- **Trainer Bar**: Displays your real character avatar, trainer name, 8 region gym badge slots (earned badges in color, missing badges as dark silhouettes with hover tooltips; click to open Trainer Card), and Pokédollar balance.
- **Unified Link Party Extension**: Suppresses the overlapping legacy floating Link Party overlay (`bi.java`) and extends the same Dark Glass Trainer Bar downwards when players join your Link Party — showing each member's **avatar**, **name**, leader star, and **6-slot Pokémon team** (no badges, no duplicate self row), plus a quick Link Party settings gear (`⚙`) button and member click actions (Whisper / Make leader / Remove).

### 3. HD Top-Right Minimap & Separate Encounters Drawer (`MinimapWidget.java`)
- **High-Resolution Floor/Route Minimap**: Quantized PNG-8 16px/tile minimap assets (`minimap data/monmap-data/`), a pulsing self marker, other players (blue-capped heads), ordinary NPCs outside cities and towns (red dots), Cut bushes (green markers), item balls (Pokéball icons), battle-ready trainers (amber-gold markers + sightlines), facility pins, and live radar counts (`P` / `!`). Talk-only NPCs are hidden in cities, towns, villages, and their named interiors; sign, Rock Smash rock, and Snorlax entity markers are hidden. Trainers already fought are hidden until the game marks them ready for a rematch.
- **Header & Footer**: Shows route/map name, coordinates, region, in-game time, and season above the map; active field ability + effect, `Wild`/`Surf` drawer toggle pill, `Tracker` toggle pill, and `Text` (Instant Strings) toggle pill below the map.
- **Separate Encounters Drawer**: Independently resizable/movable drawer below the HUD displaying all wild/surf species for the current route/building with sprites, levels, and encounter percentages. Kanto and Hoenn come from the MonMap snapshot; Johto (99 maps) is read from the SoulSilver encounter tables via DSPRE (`port-0.2.223/tools/johto_encounters.py`), with time-of-day tags (*Morn*, *Day*, *Noon*, *Night*).

### 4. PokeMMO-Style Encounter Tracker (`EncounterTracker.java`)
- **Live Wild Battle Hook** (`EncounterTracker.pollActiveBattle()`, hooked via `z/l.java` and `da.java`): Reads active wild battles (`aa.bs` → `x.a()` → `ao`) deduplicated per battle and combatant ID (supports singles, doubles, and hordes; ignores trainer/duel battles).
- **Summary Tab**: Total encounters counter, `[v] Total` HUD pin toggle, `Last Shiny` / `Phase Stats` toggle, clickable `Wild Shiny Rate` (`1 / 8192`, `1 / 4096`, `1 / 27000`, `1 / 30000`), sortable species table, and per-species `Pin` / `Unpin` buttons.
- **History Tab**: Scrollable chronological feed (last 100 wild encounters) with `All Wild` / `Shinies Only` filter.
- **Pinned Mini-HUD (`"tracker-pin"`)**: Compact draggable overlay on the overworld HUD for pinned totals/species, persisted in LibGDX `Preferences` (`monmmo-darkglass-encounters`).

### 5. Drag, Scale, Pin & Responsive Window Scaling (`HudLayout.java`, `ak.java`, `bh.java`, `cc.java`, `s.java`, `aq.java`)
- **Pushpin Lock (`PIN`) & Direct Manipulation**: Every HUD panel (`trainer`, `minimap`, `encounters`, `party`, `chat`, `hotbar`, `dock`, `tracker`, `tracker-pin`) can be dragged, corner-resized/scaled, and locked with a single `PIN` toggle, hooked directly into `aa.hQ` index `0`.
- **Responsive Viewport Scaling**: `HudLayout.viewportScale(...)` and edge-aware `refW`/`refH` layout persistence scale panels smoothly when the game window is resized smaller without losing your fullscreen positions.

### 6. Battle HUD Auto-Hide & Collapsible Toggle (`da.java`, `EncounterTracker.java`)
- **Clean Battle View**: Automatically hides overworld HUD widgets during active battles (`aa.bs` / `x.a()`).
- **Collapsible Toggle Bar**: Displays a compact centered `Show HUD ^` / `Hide HUD v` button below the battle frame so you can peek at your overworld HUD anytime without leaving battle.

### 7. Instant Strings & Auto Talk Menu (`EncounterTracker.java`, `HudLayout.java`, `al.java`)
- **Instant Strings Menu (`Text` pill on Minimap footer)**:
  - **NPC Dialogue (Skip)**: Instantly reveals and advances server NPC `TEXT` dialogue pages (`co.a(com.monmmo.d.a.e)`, equivalent to pressing `Z` / A).
  - **Battle Text (Instant)**: Reveals battle text immediately with zero typewriter/wait delay (`al.java`).
  - **Auto Talk (Auto-Yes)**: Automatically advances multi-page NPC dialogue and selects **Yes** on `YES/NO` prompts.
  - Includes quick **Enable All** / **Disable All** toggles, persisted in `Preferences`.

### 8. PC Boxes & Summary
- **Shiny and alpha icons**: PC box slots and the Summary screen show a shiny sparkle (top-right) and an alpha flame (top-left).
- **Animated Summary**: the Pokémon in the Summary screen plays its battle animation instead of standing still.

### 9. The MonMMO Patcher (`build/DarkGlassPatcher.cs`, `build/MovingBattlers.cs`)
- A step-by-step wizard in the Dark Glass style: **Welcome** (choose *Launcher & Client Patch* or *Install Mods*) → **Options** (Install/Update or Restore, with a checkbox per part and its current status) → **Progress** (log, then *Launch* / *Close*).
- **Client patch**: one jar, `MonMMO-DarkGlass-Patch.jar`, holds the HUD, battle UI and minimap. It goes first on the `app\MonMMO.cfg` classpath, and the old split jars (`TitleArt`, `Minimap1/2`) are removed. The original cfg is kept as `MonMMO.cfg.bak`; Restore removes only the Dark Glass lines and jars.
- **Dark Glass Launcher**: installs `monmmo-launcher-darkglass.exe` beside the untouched original in `%LOCALAPPDATA%\MonMMO Launcher` (optional desktop shortcut).
- **Built-in mods**: **HD items DW** by Verdep, **Better Shiny Mod + aura** by zDaarkraai, and **Moving Battlers** (Black/White-style animated battlers, downloaded from the PokeAPI sprite collection at install time and converted on your PC).
- **Other mods**: installs converted packages (`*-manifest.json` + `*.zip` from `build/mods`) found in `mods\` next to the exe, `MODS\converted`, or a folder picked in the wizard. No mod art is bundled. Every replaced game file is backed up to the package's `backupDir`; Uninstall puts them back. The old one-off HD Items backup (`item.before-hd`) is taken over automatically.
- CLI: `--install` / `--restore`, `--mod-install <folder>` / `--mod-uninstall <folder>`, `--launcher-install` / `--launcher-remove`, each with optional `--dir <game folder>`.

---

## Tech & Tools Used
- **Client Runtime**: Java 25, LibGDX `1.14.2` (LWJGL3), Kotlin stdlib `2.3.21`
- **Decompilation & Bytecode Inspection**: CFR `0.152`, `javap`
- **0.2.223 Port**: `port-0.2.223/tools` remaps the 0.2.222 jar to 0.2.223 names (class, member and reflection maps), compiles the hand ports, and checks the result with `audit.py`, `access_audit.py` and `vt/Verify223` under the game's own Java
- **Shadow Compiler & Patch Packager** (0.2.222 sources): Python 3 (`build/shadow_compile.py`, `build/package_patch.py`) + JDK 11 (`javac 11.0.32.1`) — compiles modified classes against `client-0.2.222.jar` in a shadow package, remaps constant pools back to `com/monmmo/client/...`, patches enum defaults (`ew`, `ev`), and bundles minimap assets
- **Verification**: `java -Xverify:all` bytecode verification, cross-class ABI audit (`0` missing references), and headless LibGDX smoke tests
- **Windows Patcher**: C# `.NET Framework 4` (`csc.exe`, WinForms + CLI) via `build/build_patcher.py`

---

## Developer Integration & Build Guide

### Prerequisites
- Installed MonMMO client (`C:\Users\<User>\AppData\Local\MonMMO\game\MonMMO\app\`). The sources in `src/` target `client-0.2.222.jar`; the 0.2.223 jar is built from them with the port tools, see [`port-0.2.223/README.md`](port-0.2.223/README.md).
- JDK 11 (`javac` on `PATH` for `shadow_compile.py`) + Python 3
- Windows `.NET Framework 4` (`C:\Windows\Microsoft.NET\Framework64\v4.0.30319\csc.exe`) for building the `.exe` patcher

### Build from Source
1. **Compile modified & new Java classes** (see `MODIFIED_REL` in `build/shadow_compile.py`):
   ```bash
   python build/shadow_compile.py
   ```
2. **Package `dist/MonMMO-DarkGlass-Patch.jar`** (unshadows classfiles + bundles `minimap data/`):
   ```bash
   python build/package_patch.py
   ```
3. **Build the patcher `dist/MonMMO-Patcher/`** (csc on Windows, mcs elsewhere):
   ```bash
   python build/build_patcher.py --jar <installed MonMMO-DarkGlass-Patch.jar> --payload <folder with minimap jars + launcher>
   ```
   The HUD and title art jars are embedded; minimap jars and the launcher go to `payload\` next to the exe (or pass `--embed-all`).

### Integrating Directly into Upstream Source
- The `37` modified/new Java files under `src/com/monmmo/client/` (listed in `MODIFIED_REL` inside `build/shadow_compile.py`) can be merged directly into the client source tree.
- New standalone classes (`HudLayout.java`, `MinimapWidget.java`, `EncounterTracker.java`) live in `package com.monmmo.client.z.g` and have no external dependencies beyond LibGDX, Kotlin stdlib, and existing `com.monmmo.client.*` types.
- `minimap data/monmap-data/` provides the pre-quantized minimap PNGs, `maps.json`, and `monmap-static-data.json` packaged into `/darkglass/minimap/*.tsv` and `/darkglass/minimap/minimaps/*.png`.
