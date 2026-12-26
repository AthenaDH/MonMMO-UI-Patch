@echo off
rem Joins the parts into MonMMO-DarkGlass-Patch-0.2.230-hpbarfix.jar (test jar, not installed).
cd /d "%~dp0"
copy /b MonMMO-DarkGlass-Patch-0.2.230-hpbarfix.jar.part00+MonMMO-DarkGlass-Patch-0.2.230-hpbarfix.jar.part01+MonMMO-DarkGlass-Patch-0.2.230-hpbarfix.jar.part02 MonMMO-DarkGlass-Patch-0.2.230-hpbarfix.jar
certutil -hashfile MonMMO-DarkGlass-Patch-0.2.230-hpbarfix.jar SHA256
type SHA256.txt
