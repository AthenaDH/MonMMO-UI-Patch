@echo off
cd /d "%~dp0"
copy /b MonMMO-DarkGlass-skin-test.apk.part00+MonMMO-DarkGlass-skin-test.apk.part01 MonMMO-DarkGlass-skin-test.apk
certutil -hashfile MonMMO-DarkGlass-skin-test.apk SHA256
