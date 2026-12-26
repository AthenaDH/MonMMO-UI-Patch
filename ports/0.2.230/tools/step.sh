# step.sh : full merge. 1) dump conflicts (no resolutions) 2) diff3 3) merge using resolved/*.R and clean .M
. ./run_merge.sh; NJ="C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app/client-0.2.230.jar"; mkdir -p resolved
if [ "$1" = all ]; then
(python remapjar.py $S/res/v181arch/MonMMO-DarkGlass-Patch.jar $S/w/P.jar > $S/w/P.log) & (python remapjar.py $S/game226/client-0.2.226.jar $S/w/S.jar > $S/w/S.log) & wait
fi
$J/javac -nowarn -cp "$CP" -d $S/w/cls Merge3.java || exit 1
if [ "$1" = all ]; then $J/java -cp "$CP" Merge3 $S/w/S.jar "$NJ" $S/w/P.jar $S/w/M0.jar $S/w/report0.txt || exit 1; python mergetext.py $S/w/conflicts > $S/w/mt.txt; rm -rf $S/w/res; mkdir $S/w/res; cp $S/w/conflicts/*.M $S/w/res/; fi
cp resolved/*.R $S/w/res/ 2>/dev/null; mkdir -p $S/w/f; $J/java -cp "$CP" Merge3 $S/w/S.jar "$NJ" $S/w/P.jar $S/w/M.jar $S/w/f/report.txt none $S/w/res; grep -c RESOLVED $S/w/f/report.txt
