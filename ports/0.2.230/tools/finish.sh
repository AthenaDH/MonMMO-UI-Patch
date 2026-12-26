# finish.sh <merged.jar> <out.jar> : reflection names, Auto Hatcher removal, skin merge, audits, strict load
. ./run_merge.sh; T=$S/w/fin; mkdir -p $T
$J/java -cp "$CP" StrFix "$1" $T/a.jar classes.tsv strrules.txt > $T/strfix.txt || { cat $T/strfix.txt; exit 1; }
$J/java -cp "$CP" EnumFix $T/a.jar "C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app/client-0.2.230.jar" $T/b.jar || exit 1
A="C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app"; python skinmerge.py $T/b.jar $T/c.jar $S/game226/client-0.2.226.jar $A/client-0.2.230.jar $S/res/v181arch/MonMMO-DarkGlass-Patch.jar || exit 1
$J/java -cp "$CP" MenuBadge $T/c.jar "$2" helper || exit 1
$J/javac -nowarn -cp "$CP" -d $S/w/cls FixBox.java 2>/dev/null || { echo "FixBox does not compile"; exit 1; }; $J/java -cp "$CP" FixBox "$2" $T/fixbox.jar || exit 1; mv -f $T/fixbox.jar "$2"
LIB=$(ls $A/*.jar | grep -v -i darkglass | tr '\n' ';')
(python audit.py "$2" > $T/audit.txt) & (python access_audit.py "$2" > $T/acc.txt) & ("$A/../runtime/bin/java.exe" -Xverify:all -cp "$2;$LIB$S/w/cls" Verify230 "$2" > $T/load.txt 2>&1) & wait
cat $T/strfix.txt; $J/java -cp "$CP" Unset $A/client-0.2.230.jar "$2" | grep LOST; grep -v ^UNUSED $T/audit.txt; tail -3 $T/acc.txt; cut -c1-400 $T/load.txt | grep -E '^(BAD|ERR|INIT|ok|Error)'
