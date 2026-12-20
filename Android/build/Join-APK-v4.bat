@echo off
cd /d "%~dp0"
copy /b MonMMO-DarkGlass-android-v4.apk.part00+MonMMO-DarkGlass-android-v4.apk.part01+MonMMO-DarkGlass-android-v4.apk.part02+MonMMO-DarkGlass-android-v4.apk.part03 MonMMO-DarkGlass-android-v4.apk
certutil -hashfile MonMMO-DarkGlass-android-v4.apk SHA256
type apk-v4.sha256
