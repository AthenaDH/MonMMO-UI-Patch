# ⚠️ This Project is Discontinued

**This will be the final update for the patch.**

I originally started working on this just for myself because I wasn't a fan of the default, so it's been awesome seeing so many of you use it. Unfortunately, every new game update breaks it, and it takes a lot of time and effort to get everything working again.

If anyone wants to pick it up, tweak the code, or use it for their own projects, feel free—it's all yours.

Huge thanks to Team MonMMO for letting me experiment with the client and for all the support. Maybe one day they'll integrate it into the game officially :P

---

# MonMMO Dark Glass UI/UX Patch

A non-destructive UI and quality-of-life patch for **MonMMO**, built around a **Dark Glass** theme: HD minimap with an Encounters drawer, Link Party trainer bar, Encounter Tracker, Dark Glass battle screens, PC search, instant-text options and a patcher, launcher and updater that install and update it in a few clicks.

**Current release: v1.8.1, for client 0.2.226.** The full history from v1.7.0 on is in [`docs/CHANGELOG-v1.7.0-to-v1.8.1.md`](docs/CHANGELOG-v1.7.0-to-v1.8.1.md); release notes for each version are on the [Releases page](https://github.com/AthenaDH/MonMMO-UI-Patch/releases).

> **Quick install:** download `MonMMO-Patcher.exe` from the [latest release](https://github.com/AthenaDH/MonMMO-UI-Patch/releases/latest), close MonMMO and the launcher, run it and choose *Install / Update*. The patcher needs the game updated to client 0.2.226 first (it checks for `client-0.2.226.jar`).
>
> **Updating later:** open the *MonMMO Dark Glass* desktop shortcut. It checks darkglass.nl for a newer patch, and you press **Update** (or *Later* / *Skip*). Restoring the original game is one click in the patcher; the original `MonMMO.cfg` is kept as `MonMMO.cfg.bak`.

---

## Features

### Look and feel
- **Dark Glass theme**: translucent navy panels, lavender accents, gold highlights, readable menus and a centred dock. Covers the Poké Mart, Pokédex, Journal, menus and dialogs.
- **Dark Glass battle UI**: command menu, move list and details, HP and EXP boxes, bag, party and an in-battle Pokémon Summary, with status badges.
- **Hotbar** and **mega button** in the Dark Glass style.

### HUD (every panel can be dragged, resized and pinned)
- **Trainer bar**: your avatar, name, gym badge slots per region (pixel badges, earned ones glow; Johto has 16), Pokédollars.
- **Link Party**: members extend the trainer bar with avatar, name, leader star, their six Pokémon and their gym badges (shared through the darkglass.nl badge relay). Click a member for whisper, make leader or remove.
- **Party panel**: resizable, with a working followers gear, EXP to next level and a held-item slot.
- **Responsive layout**: panels keep their place when the window is resized. The HUD hides during battles, with a small *Show HUD* toggle.
- Clicks and scrolls no longer pass through open windows (Bag, PC, trade, chat links) to the HUD.

### Minimap and Encounters
- **HD minimap** (top right) with route name, coordinates, region, time and season; your marker, other players, NPCs, cut bushes, item balls, battle-ready trainers and facility pins. Press **G** to show or hide it.
- **Encounters drawer**: wild and surf species of the current map with levels and percentages, for Kanto, Hoenn, Johto (SoulSilver tables, with time-of-day tags) and Sinnoh. Resizable and movable.
- **Encounter Tracker**: live wild-battle counter, per-species table, shiny rate, last shiny and phase stats, history feed and pinned mini-HUD.

### Quality of life
- **Instant Strings menu** (the `Text` pill under the minimap): skip NPC dialogue, **Battle (No Animations)**, **Auto Talk** (advances pages and answers *Yes*) and **Auto Hatcher (10 Tiles)** that walks 10 tiles up and down so eggs hatch.
- **Auto Follow**: moving a Pokémon to party slot 1 also makes it your follower.
- **PC boxes**: search bar (name, species, nature, `shiny`, `alpha`), shiny and alpha marks, coloured IVs in the hover panel; the Summary screen shows the animated Pokémon.
- **Global chat** is the default channel.
- **Crash reporter**: when the game crashes it asks what you were doing and sends that with the log to darkglass.nl. The newest game logs are kept in `<game folder>\darkglass\logs`.

### Mods
Mods are no longer bundled with the patcher. The launcher's **Mods** tab lists them from darkglass.nl and downloads them on demand: Better Shiny + aura, Gen. 8 Style Icons Revised, HD Items, HD Battle Sprites and animated battlers. Every replaced file is backed up and uninstalling puts it back. Converters live in `build/mods`.

---

## The patcher, launcher and updater
- **MonMMO Patcher** (`build/DarkGlassPatcher.cs`): a Dark Glass wizard (Welcome, Options, Progress). One jar, `MonMMO-DarkGlass-Patch.jar`, carries the HUD, battle UI, minimap and crash reporter and goes first on the `app\MonMMO.cfg` classpath. It also installs the launcher and the update checker. CLI: `--install`, `--restore`, `--launcher-install`, `--launcher-remove`, `--mod-install <folder>`, `--mod-uninstall <folder>`, each with optional `--dir <game folder>`.
- **Dark Glass Launcher** (`Launcher/`): `monmmo-launcher-darkglass.exe` sits beside the untouched original launcher in `%LOCALAPPDATA%\MonMMO Launcher`. It has a *Check for patch update* button, a *Patch news* tab and the *Mods* tab.
- **Update checker** (`build/DarkGlassUpdater.cs`, server side in `build/update-server`): started by the desktop shortcut; a local helper starts at sign-in so the launcher's buttons work however it was opened.
- **Crash server** (`crash-reporter/server/`): the receiver and nginx setup for crash reports.

## Repository layout

| Path | What it holds |
|---|---|
| `src/` | Modified and new decompiled client classes (the list is `MODIFIED_REL` in `build/shadow_compile.py`). New tracked files need `git add -f`. |
| `ports/0.2.223/`, `ports/0.2.225/`, `ports/0.2.226/` | Port tooling and sources that carry the patch to each client version (class/member remap, compile, audit). Start with [`ports/0.2.223/README.md`](ports/0.2.223/README.md). |
| `build/` | Shadow compiler, jar packager, patcher, updater, mod converters, auto-follow, update server and incremental build scripts. |
| `crash-reporter/` | Client crash reporter and the server that receives reports. |
| `Launcher/`, `build/launcher-frontend/` | Dark Glass launcher front end (Mods page). |
| `minimap data/`, `pokemon_pixel_badges_transparent/`, `assets/` | Minimap tiles and tables, pixel badges, UI marks. |
| `tests/`, `docs/`, `scripts/` | Smoke tests; changelog, todo and folder-layout notes; install/revert .bat helpers. |

## Building from source
Prerequisites: the installed MonMMO client (`%LOCALAPPDATA%\MonMMO\game\MonMMO\app\`), Java (JDK 11 for the 0.2.222 sources; the ports compile against the game's own Java 25), Python 3, and .NET Framework 4 `csc.exe` (or `mcs`) for the patcher.

1. **Compile the patched classes**: `python build/shadow_compile.py`
2. **Package the jar** (bundles `minimap data/`): `python build/package_patch.py` produces `dist/MonMMO-DarkGlass-Patch.jar`
3. **Build the patcher**: `python build/build_patcher.py --jar <patch jar> --payload <folder with launcher and minimap jars>`

For the current client (0.2.226), sources and remaps are driven from `ports/0.2.226/tools` (see `ports/0.2.223/README.md` for the recipe). To change a few classes without rebuilding everything, use `build/incremental_build.py`, which merges your compiled classes into a copy of the installed jar. Paths default to a Windows setup; `shadow_compile.py` and `package_patch.py` accept the environment overrides `MONMMO_APP_DIR`, `MONMMO_WS` and `MONMMO_CLIENT_JAR`.

## Tech
Java 25 client with LibGDX 1.14.2 (LWJGL3) and Kotlin stdlib; CFR for decompiling; Python 3 for build and port tooling; C# .NET Framework 4 (WinForms and CLI) for the patcher and updater; a Tauri-based launcher; nginx and Python for the update and crash servers. Results are checked with `java -Xverify:all`, cross-class ABI audits and headless LibGDX smoke tests.

## Credits
**HD items DW** by Verdep, **Better Shiny Mod + aura** by zDaarkraai and **Gen. 8 Style Icons Revised** by Lynet are PokeMMO mods converted for MonMMO. Animated battlers come from the PokeAPI sprite collection and are downloaded at install time. No mod art is stored in this repository.
