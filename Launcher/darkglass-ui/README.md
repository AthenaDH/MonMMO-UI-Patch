# Dark Glass launcher screen files

The Dark Glass versions of the launcher's index.html and js/src-tauri/ui/main.js (v1.6.2, with the Mods page). styles.css is the official one with the Dark Glass styles and backgrounds plus mods.css appended; it is too big to keep here, dump it from monmmo-launcher-darkglass.exe with tools/dump.py.

Build: `python tools/build_dg_files.py <official monmmo-launcher.exe> <folder with index.html, styles.css, js/src-tauri/ui/main.js> <out.exe>`

The Mods page talks to the Dark Glass Updater on http://127.0.0.1:47613 (build/DarkGlassUpdater.cs), which switches mods with the patcher kept in MonMMO Launcher\darkglass.
