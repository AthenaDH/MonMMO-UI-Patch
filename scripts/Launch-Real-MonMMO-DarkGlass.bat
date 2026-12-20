@echo off
setlocal
set "GAME_DIR=C:\Users\Harun\AppData\Local\MonMMO\game\MonMMO"
if exist "%GAME_DIR%\trust.pem" (
    cd /d "%GAME_DIR%"
) else if exist "C:\Users\Harun\Desktop\MONMMO\trust.pem" (
    cd /d "C:\Users\Harun\Desktop\MONMMO"
) else (
    echo Launch via MonMMO Launcher so server and trust.pem are supplied.
    exit /b 1
)
set "MONMMO_SERVER=game.monmmo.com:2106"
"%GAME_DIR%\runtime\bin\java.exe" -Djpackage.app-version=1.0 -Dmonmmo.home="%GAME_DIR%" -cp "%GAME_DIR%\app\MonMMO-DarkGlass-Patch.jar;%GAME_DIR%\app\*" com.monmmo.client.DesktopLauncherKt --server game.monmmo.com:2106 %*
endlocal
