@echo off
rem Joins the jar parts, installs the Dark Glass patch into the 0.2.226 game and adds it to MonMMO.cfg.
rem Close the game first. A backup of MonMMO.cfg is kept as MonMMO.cfg.before-darkglass-226.
setlocal
set "HERE=%~dp0"
set "APP=%LOCALAPPDATA%\MonMMO\game\MonMMO\app"
if not exist "%APP%\client-0.2.226.jar" ( echo Game app folder with client-0.2.226.jar not found: %APP% & pause & exit /b 1 )
copy /b "%HERE%MonMMO-DarkGlass-Patch-0.2.226.jar.part00"+"%HERE%MonMMO-DarkGlass-Patch-0.2.226.jar.part01" "%HERE%MonMMO-DarkGlass-Patch.jar" >nul || ( echo join failed & pause & exit /b 1 )
powershell -NoProfile -Command "$h=(Get-FileHash '%HERE%MonMMO-DarkGlass-Patch.jar' -Algorithm SHA256).Hash.ToLower(); $e=(Get-Content '%HERE%MonMMO-DarkGlass-Patch-0.2.226.sha256').Split(' ')[0]; if($h -ne $e){Write-Host 'CHECKSUM MISMATCH';exit 1}"
if errorlevel 1 ( pause & exit /b 1 )
if exist "%APP%\MonMMO-DarkGlass-Patch.jar" copy /y "%APP%\MonMMO-DarkGlass-Patch.jar" "%APP%\MonMMO-DarkGlass-Patch.before-226.jar" >nul
copy /y "%HERE%MonMMO-DarkGlass-Patch.jar" "%APP%\MonMMO-DarkGlass-Patch.jar" >nul
if not exist "%APP%\MonMMO.cfg.before-darkglass-226" copy "%APP%\MonMMO.cfg" "%APP%\MonMMO.cfg.before-darkglass-226" >nul
powershell -NoProfile -Command "$p='%APP%\MonMMO.cfg'; $l=[IO.File]::ReadAllLines($p); $l=$l | Where-Object { $_ -notmatch 'MonMMO-DarkGlass-' }; $o=New-Object System.Collections.Generic.List[string]; foreach($x in $l){ $o.Add($x); if($x -eq '[Application]'){ $o.Add('app.classpath=$APPDIR\MonMMO-DarkGlass-Patch.jar') } }; [IO.File]::WriteAllLines($p,$o)"
echo Done. Start the game through the launcher.
pause
