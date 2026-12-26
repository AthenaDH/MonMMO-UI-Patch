# W=<own work dir> RES=<own dir of .R files> bash one.sh   -> $W/M.jar, $W/report.txt, audits + strict load check. Uses shared $S/w inputs read-only.
. ./run_merge.sh; NJ="C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app/client-0.2.230.jar"
W=${W:-$S/w/main}; RES=${RES:-resolved}; mkdir -p "$W/f" "$W/res" "$RES"; rm -f "$W"/res/*; cp $S/w/conflicts/*.M "$W/res/"; cp "$RES"/*.R "$W/res/" 2>/dev/null
$J/java -cp "$CP" Merge3 $S/w/S.jar "$NJ" $S/w/P.jar "$W/M.jar" "$W/f/report.txt" none "$W/res" || exit 1
A="C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app"; LIB=$(ls $A/*.jar | grep -v -i darkglass | tr '\n' ';')
(python audit.py "$W/M.jar" > "$W/audit.txt") & (python access_audit.py "$W/M.jar" > "$W/acc.txt") & ("$A/../runtime/bin/java.exe" -Xverify:all -cp "$W/M.jar;$LIB$S/w/cls" Verify230 "$W/M.jar" > "$W/load.txt" 2>&1) & wait
grep -v '^UNUSED' "$W/audit.txt" | sed 's#com/monmmo/client/##g'; tail -3 "$W/acc.txt"; cut -c1-600 "$W/load.txt" | grep -E '^(BAD|ERR|INIT|ok|Error)'
