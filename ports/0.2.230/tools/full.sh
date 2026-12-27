# full.sh : overrides + merge of everything in resolved/ + finishing + checks -> $S/w/fin/test.jar
. ./run_merge.sh; W=$S/w/full; NJ="C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app/client-0.2.230.jar"; mkdir -p $W; rm -rf $W/res; mkdir $W/res
$J/java -cp "$CP" PatchP $S/w/S.jar "$NJ" $S/w/P.jar $W/P1.jar patchp/O patchp/extra > $W/patchp.txt || { cat $W/patchp.txt; exit 1; }
$J/java -cp "$CP" Override $W/P1.jar $S/w/S.jar "$NJ" $W/P2.jar $W/S2.jar overrides.txt || exit 1
cp $S/w/conflicts/*.M $W/res/; cp resolved/*.R $W/res/
$J/java -cp "$CP" Merge3 $W/S2.jar "$NJ" $W/P2.jar $W/M.jar $W/report.txt none $W/res || exit 1
grep -E '^(CONFLICT|BADMERGE)' $W/report.txt | sed 's#com/monmmo/client/##g' | cut -c1-170
AJ=com/monmmo/client/af/h/aj; l='Lcom/monmmo/client/af/l;'; r='Lcom/monmmo/client/af/m/a;'; d='Lcom/monmmo/client/af/h/ds;'
OLDINIT=$(grep -E '^M-GONE com/monmmo/client/af/h/aj <init>' $W/report.txt | awk '{print $3}')
$J/java -cp "$CP" PostOverride $W/M.jar $W/S2.jar "$NJ" $W/P2.jar $W/M2.jar $AJ "i()Z=override/i_Z.R" "a(C)Z=override/a_C_Z.R" \
 "a($l$r$r${d}FLcom/badlogic/gdx/graphics/Color;)V=override/a_Laf_l_Laf_m_a_Laf_m_a_Laf_h_ds_FLColor_V.R" "a($l$r${d}F$r)V=override/a_Laf_l_Laf_m_a_Laf_h_ds_FLaf_m_a_V.R" \
 "-$OLDINIT" "-dgOld_d($l$r${d}F)V" "-a($l$r$r${d}F)V" \
 "+darkglass/PcSearch.class=helper/darkglass/PcSearch.class" "+darkglass/PcSearch\$State.class=helper/darkglass/PcSearch\$State.class" "+com/monmmo/darkglass/PcIvColors.class=helper/com/monmmo/darkglass/PcIvColors.class" || exit 1
set -o pipefail; rm -f $S/w/fin/test.jar
bash finish.sh $W/M2.jar $S/w/fin/test.jar | grep -v ' -> ' || { echo 'finish.sh FAILED'; exit 1; }
bash feature.sh $S/w/fin/test.jar | grep -E 'FAIL|ALL PASSED|Exception'
