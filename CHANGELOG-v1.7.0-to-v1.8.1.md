# Dark Glass UI Patch: changelog v1.7.0 to v1.8.1

All releases from v1.7.0 (client 0.2.225) up to v1.8.1 (client 0.2.226), newest first.
Each release includes everything from the ones before it.

| Version | Client | Headline |
|---|---|---|
| [v1.8.1](#v181-client-02226) | 0.2.226 | Fixes "requires elevation" in the launcher's Mods tab and update checker |
| [v1.8.0](#v180-client-02226) | 0.2.226 | Port to 0.2.226, Auto Hatcher, PC IV colours, mods from the web, new launcher and updater |
| [v1.7.11](#v1711-client-02225) | 0.2.225 | Fix patcher crash when the update checker is running |
| [v1.7.10](#v1710-client-02225) | 0.2.225 | Instant Battle applies from the start of a battle |
| [v1.7.9](#v179-client-02225) | 0.2.225 | "Battle (No Animations)" |
| [v1.7.8](#v178-client-02225) | 0.2.225 | PC search field placement fix |
| [v1.7.7](#v177-client-02225) | 0.2.225 | PC search field overlap fix |
| [v1.7.6](#v176-client-02225) | 0.2.225 | Optional Gen. 8 Style Icons Revised mod |
| [v1.7.5](#v175-client-02225) | 0.2.225 | PC search bar, in-battle Summary UI, launcher auto-update prompt |
| [v1.7.4](#v174-client-02225) | 0.2.225 | "Check for patch update" buttons in the launcher |
| [v1.7.3](#v173-client-02225) | 0.2.225 | Transparent pixel badges, trade UI crash fix |
| [v1.7.2](#v172-client-02225) | 0.2.225 | Better Shiny index merge |
| [v1.7.1](#v171-client-02225) | 0.2.225 | Minimap fixes, Johto/Sinnoh encounters, Global chat default |
| [v1.7.0](#v170-client-02225) | 0.2.225 | Port to client 0.2.225 |

## How to update
- **On v1.6.1 or newer:** open the *MonMMO Dark Glass* desktop shortcut and press **Update**.
- **Otherwise:** close MonMMO and the launcher, run **MonMMO-Patcher.exe** and choose *Install / Update*.

---

## v1.8.1 (client 0.2.226)
Fixes v1.8.0: the launcher's Mods tab and the update checker failed with "The requested operation requires elevation". The patcher and the update checker no longer demand administrator rights when the launcher starts them. Opened by hand, the patcher still asks for administrator rights.

## v1.8.0 (client 0.2.226)
Note: v1.8.0 was a test build; v1.8.1 is the release that carries it.

### Client 0.2.226
- The patch is ported to client 0.2.226 (the patcher now requires `client-0.2.226.jar`).

### Fixes
- **Instant Battle** applies from the very start of an encounter, so the "A wild ..." intro no longer waits for the normal animation when the toggle is on.
- **Trade window and shared Pokemon links in chat**: the Dark Glass HUD no longer takes clicks that belong to the trade window, the chat or open windows. A second fix changed the summary window class used for clicked chat links.
- **Crash reporter** is part of the 0.2.226 patch again. It asks what you were doing and sends the message plus the log, also when the game closes itself after a crash. The 4 newest game logs are kept in `<game folder>\darkglass\logs`.

### New
- **Auto Hatcher**: Instant Strings menu row "Auto Hatcher (10 Tiles)" below "Battle (No Animations)". On: the character walks 10 tiles up and 10 down, repeating, so eggs hatch by steps. It uses the client's normal key presses, pauses in battles, trades and open windows, and switches itself off if a dialogue holds the character for about 20 seconds. Off at every game start.
- **PC (box) hover panel**: the "IVs:" row colours each IV like the Pokemon Summary does (31 green, 0 red, others normal).

### Launcher and update checker
- New launcher with a working **Check for patch update** button and a **Patch news** tab.
- New update checker (`DarkGlass-Updater.exe`) with a local helper that starts at sign-in, so the launcher's Mods and update buttons work however the launcher is opened. The patcher replaces a running update checker safely.
- **Mods tab** reads its list from darkglass.nl and downloads mods on demand. The update checker no longer trusts a patcher copy that has no version file; it downloads the published patcher instead.

### Installer
- The patcher asks for administrator rights when it starts (needed when the game folder was first installed elevated), starts the launcher helper right after installing, and refreshes the patcher copy the launcher's Mods tab runs (`darkglass\MonMMO-Patcher.exe`), so an old copy can no longer reject Better Shiny.
- The mods (Better Shiny + aura, Gen. 8 Style Icons Revised, HD Items, HD Battle Sprites) are no longer built into the patcher; the launcher's Mods tab downloads them. The patcher exe is about 74 MB instead of 233 MB and has no "Install Mods" page, but still runs mod install/uninstall for the launcher.

## v1.7.11 (client 0.2.225)
Fixes the updater crash (patcher stopped with code -532462766) when the update checker itself was running. The patcher now replaces a running `DarkGlass-Updater.exe` safely, and if it still cannot, skips it and continues instead of crashing.

## v1.7.10 (client 0.2.225)
Instant Battle now applies from the start of a battle. The wild encounter intro reads the saved toggle before choosing its opening presentation, so the "A wild ..." message and intro no longer wait for the normal animation sequence. The button still controls battle text, animation timing and fixed pauses; turning it off restores normal timing. Server and other-player waits are unchanged.

## v1.7.9 (client 0.2.225)
The Instant Battle button now controls the client's animation skip mode as well as battle text. With it on, move effects, HP transitions and fixed battle presentation pauses resolve immediately. Off restores normal timing. The button is labelled **Battle (No Animations)** in the Instant Strings menu. Client presentation only; turns still wait for server responses and other players.

## v1.7.8 (client 0.2.225)
Corrected the PC Deposit Box search field placement. The v1.7.7 adjustment moved it farther into the box selector because the game's vertical coordinates increase upward. The field now stays above the header divider and no longer covers the BOX title.

## v1.7.7 (client 0.2.225)
Fixed the PC Deposit Box search field so it stays within the title row and no longer overlaps the divider and BOX controls. Search behaviour is unchanged.

## v1.7.6 (client 0.2.225)
- Optional **Gen. 8 Style Icons Revised** mod (based on Lynet's mod), installed from the patcher's Install Mods screen. It replaces 711 regular and 709 shiny species icons and backs up the originals. The client's icon lookup does not select gender or form, so neutral art is used when available.
- **Better Shiny + aura takes priority.** When both mods are selected it installs last, and installing or removing another mod preserves every file Better Shiny owns. The two packages currently share no files.

## v1.7.5 (client 0.2.225)
- **PC Storage search bar** (`darkglass.PcSearch`, hooked into `com.monmmo.client.z.g.ag`): live search in the Deposit Box header. Search by Pokemon name, species, nature, `shiny` or `alpha` to highlight matches and dim the rest, with match counts (`box/total`), `Enter` to jump to the first matching box, `x` / `Esc` to clear, and click-to-focus.
- **In-battle Pokemon Summary UI**: restyled `com.monmmo.client.z.l.w` in Dark Glass (translucent glass panels, sprite pedestal, header and meta strips, stats/IV/EV card, move pill rows, smooth HP/EXP bars).
- **Launcher auto-update prompt**: automatic startup and manual patch update checking in `monmmo-launcher-darkglass.exe` with an in-launcher banner (*Update now* / *Later*), plus `version.txt` and `DarkGlass-Updater.exe` shortcut wiring in `DarkGlassPatcher.cs`.

## v1.7.4 (client 0.2.225)
- **Check for patch update** buttons in the Dark Glass launcher (Home sidebar "Game files" card and Settings). They query `dg.localhost:47613/patch/check` when available and open https://darkglass.nl/ otherwise.

## v1.7.3 (client 0.2.225)
- **Transparent pixel badges**: 40 transparent pixel gym badges for Kanto, Hoenn, Unova, Sinnoh and Johto (`darkglass/badges/*.png`), rendered in the HUD trainer bar and Link Party member rows.
- **Trade UI crash fix (0.2.225)**: fixed the 10-argument constructor of `com.monmmo.client.z.cz` in `MergeStock.java` so trading no longer throws `ClassCastException: kotlin.Unit cannot be cast to java.lang.String`.

## v1.7.2 (client 0.2.225)
- **Better Shiny + aura index merge**: instead of failing when a user's `baked/ui/battle/species/index.json` has a different SHA-256 (after a client update or a different ROM bake), the patcher backs up the current `index.json` and merges `shinyAuraMod`, `shinyAnim`, `backShinyAnim` and `backAnim` into it.

## v1.7.1 (client 0.2.225)
- **Minimap matrix origins and alignment**: `surfaceOriginTiles` offsets in `maps.tsv` (2,449 maps) so Johto, Sinnoh and Unova minimaps place the player, NPCs, trainers and other players correctly (shifted 1 tile up to match character feet).
- **Live entity markers on 0.2.225**: fixed `com.monmmo.client.ab` entity/trainer field lookups, `ab$l.b(int, int)` map matching and `entSignMethod`, so NPCs, trainers and other players render.
- **Johto and Sinnoh wild encounters**: SoulSilver (211 maps) and Platinum (33 maps) grass and surf encounters (1,322 rows) so the Encounters tab works there.
- **Player head marker and `G` toggle**: the local player marker shows the trainer head + cap icon, and `G` opens/closes the minimap.
- **Default Global chat**: chat defaults to Global instead of Local on startup.
- **Instant Battle animation skip**: with Instant Battle on, `com.monmmo.client.z.b.am.a(float)` fast-forwards battle animations, move FX, HP tweens and delays in a single frame.

## v1.7.0 (client 0.2.225)
- **Ported to MonMMO client 0.2.225** (launcher 0.8.86): all 188 patched classes remapped against `client-0.2.225.jar`, with stock 0.2.225 public methods merged so new client features (player filters, new battle controls, Johto/Kanto story updates, Unova 3D scenes) work alongside Dark Glass.
- **All Dark Glass features carried forward**: wild HP display, PvP waiting state, Dark Glass menu styling, link party gym badges and relay, resizable party panel with EXP-to-next and held-item slot, HD minimap, encounter tracker, instant strings / Auto Talk, crash guard and crash reporter.
- **Built-in mods**: `better-shiny`, `hd-items` and the optional `gen8-icons` package, embedded in `MonMMO-Patcher.exe` (moved to the launcher's Mods tab in v1.8.0).
