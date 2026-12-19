# Dark Glass Updater

`DarkGlass-Updater.exe` is what the "MonMMO Dark Glass" desktop shortcut runs (and what `Launch-DarkGlass-Launcher.bat` starts with `--serve`).

* `DarkGlassUpdater.cs`  entry point, update window, what is installed / offered (`latest.json`), download with resume + SHA-256.
* `PatchFlow.cs`         the update itself (`Installer`, shared by the window and the launcher button) and `/patch/*`.
* `Bridge.cs`            the loopback server on `127.0.0.1` / `::1` port 47613 that the launcher's page talks to.
* `ModStore.cs`          the Mods page: `mods/mods.json` from darkglass.nl, download to `darkglass\mods-cache`, patcher install/uninstall.

Build (PowerShell, repo root): `powershell -File build\updater\build.ps1 -Out DarkGlass-Updater.exe`.
The patcher embeds this exe (`--payload` folder of `build_patcher.py`) and installs it next to the launcher, so a new updater only
reaches players with the next patcher release; for your own PC copy it over `%LOCALAPPDATA%\MonMMO Launcher\DarkGlass-Updater.exe`.

Bridge routes (only the launcher's page, Origin `http(s)://tauri.localhost`, may POST; `null` / no Origin may only GET):

| Route | What |
|---|---|
| `GET /ping`, `GET /status` | alive; update + mod job progress, `gameRunning` |
| `GET /patch/check` | `{installed, latest, available, notes_url, notes, ...}` from `latest.json` |
| `POST /patch/update` | download, verify, back up, install; progress in `/status` `patch` |
| `GET /patch/news` | latest release notes (cached copy offline) |
| `GET /mods[?refresh=1]`, `POST /mods/set?id=&state=on\|off` | the mod list / switch |

Test switches: `--serve` (bridge only), `--no-watch` (do not quit when the launcher closes), `--port N`, `--data <dir>` (stands in for
`%LOCALAPPDATA%\MonMMO Launcher`), `--app <game app dir>`, `--feed <url/>`, `--mods-dir <dir>`, `--allow-origin <origin>`, `--no-launcher-update`.

`patcher-integration.patch` is the old v1.5.2 patcher hook, kept for history.
