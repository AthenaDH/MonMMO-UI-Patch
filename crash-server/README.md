# Dark Glass crash reports

When MonMMO crashes with the Dark Glass patch installed, a window asks the player what they were doing.
Pressing **Send report** posts their message, the error and the last ~400 KB of the game log to
`https://darkglass.nl/api/crash`. You read them at `https://darkglass.nl/crash-admin/` (password protected).

## Game side (`crash-reporter/`)
- `com.monmmo.darkglass.CrashBoot` is the game's entry point while the HUD is installed: the patcher sets
  `app.mainclass` to it in MonMMO.cfg and passes the real one as `-Ddarkglass.main=...`. Restore puts the
  original back. The patcher only does this when the HUD jar contains CrashBoot.
- It copies everything the game prints to `<game>\darkglass\logs\latest.log` (last run: `previous.log`).
- When the game's main thread dies with an exception the window opens right away. JVM crashes
  (`-XX:ErrorFile` points into `<game>\darkglass\crashes`) are offered on the next start.
- If darkglass.nl cannot be reached, the report is kept and sent quietly on the next start.
- Passwords/tokens (`--pass`, `password=`, `token=`, `Authorization:` ...) and the Windows user name are
  removed before anything leaves the PC. "See what gets sent" shows the exact text.
- Build: `python build/add_crash_reporter.py <MonMMO-DarkGlass-Patch.jar>` adds the classes to a patch jar.
- Testing hooks: `-Ddarkglass.crash.url=<url>` (another receiver), `-Ddarkglass.crash.off=true`.

## Server side (`crash-server/`)
- `crash_receiver.py`: Python 3 standard library only, listens on 127.0.0.1:8787 behind nginx.
  Stores `/var/lib/darkglass-crash/<yyyy-mm>/<id>/report.json` + `log.txt.gz`, deletes the oldest past 2 GB,
  12 reports per IP per hour (nginx also limits to 10/min).
- `install.sh` (as root on the web server) installs the systemd service, asks once for the admin password,
  adds `include snippets/darkglass-crash.conf;` to the darkglass.nl nginx site (backup kept, rolled back if
  `nginx -t` fails) and reloads nginx.
- From the Windows PC: `powershell -ExecutionPolicy Bypass -File crash-server\Deploy-CrashServer.ps1`.
- Optional Discord ping per report: put `DG_CRASH_WEBHOOK=https://discord.com/api/webhooks/...` in
  `/etc/darkglass-crash.env` and `systemctl restart darkglass-crash`.
- The front proxy must allow 1 MB request bodies on `/api/crash` (nginx's default is exactly 1 MB; the game
  keeps uploads under 900 KB).

## Where it runs now (Dec 15 2026)
darkglass.nl's front proxy (192.168.1.129) forwards every path to 192.168.1.208, so the receiver runs on .208.
It was installed with `DG_SITE_FILE=/etc/nginx/sites-available/monmmo-updates` (backup
`monmmo-updates.before-crash-20261215-031220`). The admin login is in `crash-server\crash-admin-login.txt`
on the release PC, which is never committed.
