@echo off
cd /d "%~dp0"
copy /b MonMMO-DarkGlass-android-v2.apk.part00+MonMMO-DarkGlass-android-v2.apk.part01 MonMMO-DarkGlass-android-v2.apk
certutil -hashfile MonMMO-DarkGlass-android-v2.apk SHA256
type apk-v2.sha256
