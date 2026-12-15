# Launcher update check

`DarkGlassUpdater.cs` builds `DarkGlass-Updater.exe`. The desktop shortcut runs it: it reads
https://darkglass.nl/latest.json, offers a newer patcher (size + SHA-256 checked), then opens the launcher.

`patcher-integration.patch` applies to `build/DarkGlassPatcher.cs` from branch
claude/project-thread-udej15 (a589b38, v1.5.2). Apply it, then bump `PatchVersion` for every release.

Build (PowerShell, from the repo root):

    C:\Windows\Microsoft.NET\Framework64\v4.0.30319\csc.exe /target:winexe /out:DarkGlass-Updater.exe /r:System.Web.Extensions.dll /r:System.Windows.Forms.dll /r:System.Drawing.dll build\updater\DarkGlassUpdater.cs

then embed it in the patcher with `/resource:DarkGlass-Updater.exe,DarkGlass-Updater.exe`
(MovingBattlers.cs must be compiled in too).
