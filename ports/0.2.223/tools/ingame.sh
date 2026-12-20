# usage: ingame.sh <jar> <tag>   -- starts game, enters world, maximizes, screenshots; leaves it running, prints pid
S="C:/Users/Harun/AppData/Local/Temp/claude/s/024528897187/scratchpad"; G="C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO"
JAR="$1"; TAG="$2"; W="C:\\Users\\Harun\\AppData\\Local\\Temp\\claude\\s\\024528897187\\scratchpad"
cd "$G/app"; CP=$(grep '^app.classpath=' MonMMO.cfg | grep -v DarkGlass | sed 's/^app.classpath=\$APPDIR\\//' | tr -d '\r' | paste -sd';')
( "$G/runtime/bin/java.exe" -Djpackage.app-version=1.0 "-Dmonmmo.home=C:\\Users\\Harun\\AppData\\Local\\MonMMO\\game\\MonMMO" -cp "$JAR;$CP" com.monmmo.client.DesktopLauncherKt --server game.monmmo.com:2106 > "$S/log-$TAG.txt" 2>&1 & )
for i in $(seq 1 40); do grep -q "net: authenticated" "$S/log-$TAG.txt" 2>/dev/null && break; sleep 2; done; sleep 4
P=$(powershell -NoProfile -Command "(Get-CimInstance Win32_Process -Filter \"Name='java.exe'\" | Where-Object {\$_.CommandLine -match 'DesktopLauncherKt' -and \$_.CommandLine -match [regex]::Escape('$(basename $JAR)')}).ProcessId" | tr -d '\r' | head -1)
echo pid=$P
powershell -NoProfile -ExecutionPolicy Bypass -File "$S/key.ps1" $P 13; sleep 5
powershell -NoProfile -ExecutionPolicy Bypass -File "$S/key.ps1" $P 13; sleep 3
powershell -NoProfile -ExecutionPolicy Bypass -File "$S/maxwin.ps1" $P; sleep 15
powershell -NoProfile -ExecutionPolicy Bypass -File "$S/shot.ps1" $P "$W\\shot-$TAG.png"
echo errors=$(grep -v WARNING "$S/log-$TAG.txt" | grep -c -E "Exception|Error")
