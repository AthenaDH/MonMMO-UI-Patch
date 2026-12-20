@echo off
setlocal
set "APP_DIR=C:\Users\Harun\AppData\Local\MonMMO\game\MonMMO\app"
if exist "%APP_DIR%\MonMMO.cfg.bak" (
    copy /Y "%APP_DIR%\MonMMO.cfg.bak" "%APP_DIR%\MonMMO.cfg" >nul
    echo Restored %APP_DIR%\MonMMO.cfg from MonMMO.cfg.bak
) else (
    echo Backup %APP_DIR%\MonMMO.cfg.bak not found!
)
if exist "%APP_DIR%\MonMMO-DarkGlass-Patch.jar" (
    del "%APP_DIR%\MonMMO-DarkGlass-Patch.jar"
    echo Removed %APP_DIR%\MonMMO-DarkGlass-Patch.jar
)
endlocal
