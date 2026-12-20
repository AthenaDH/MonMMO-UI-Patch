@echo off
rem Installs the 0.2.226 Dark Glass patch with the click fixes (HUD widgets no longer steal clicks from the trade window,
rem the chat or open windows). Close the game first. The previous patch jar is kept as MonMMO-DarkGlass-Patch.before-tcfix.jar.
setlocal
set "HERE=%~dp0"
set "APP=%LOCALAPPDATA%\MonMMO\game\MonMMO\app"
if not exist "%APP%\client-0.2.226.jar" ( echo Game app folder with client-0.2.226.jar not found: %APP% & pause & exit /b 1 )
copy /b "%HERE%MonMMO-DarkGlass-Patch-0.2.226-tcfix.jar.part00"+"%HERE%MonMMO-DarkGlass-Patch-0.2.226-tcfix.jar.part01"+"%HERE%MonMMO-DarkGlass-Patch-0.2.226-tcfix.jar.part02" "%HERE%MonMMO-DarkGlass-Patch-tcfix.jar" >nul || ( echo join failed & pause & exit /b 1 )
powershell -NoProfile -Command "$h=(Get-FileHash '%HERE%MonMMO-DarkGlass-Patch-tcfix.jar' -Algorithm SHA256).Hash.ToLower(); $e=(Get-Content '%HERE%MonMMO-DarkGlass-Patch-0.2.226-tcfix.sha256').Split(' ')[0]; if($h -ne $e){Write-Host 'CHECKSUM MISMATCH';exit 1}"
if errorlevel 1 ( pause & exit /b 1 )
if exist "%APP%\MonMMO-DarkGlass-Patch.jar" copy /y "%APP%\MonMMO-DarkGlass-Patch.jar" "%APP%\MonMMO-DarkGlass-Patch.before-tcfix.jar" >nul
copy /y "%HERE%MonMMO-DarkGlass-Patch-tcfix.jar" "%APP%\MonMMO-DarkGlass-Patch.jar" >nul
echo Done. Start the game through the launcher. To undo, copy MonMMO-DarkGlass-Patch.before-tcfix.jar over MonMMO-DarkGlass-Patch.jar.
pause
