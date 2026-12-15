#!/usr/bin/env bash
# Reproducible Dark Glass Android build (skin-swap stage).
# usage: build-darkglass-apk.sh <stock.apk> <darkglass-patch.jar> <outdir> [keystore] [versionCode] [versionName]
# Needs: java, python3, apktool.jar and uber-apk-signer.jar (env APKTOOL, UBER). Keystore defaults to a throwaway debug key (test builds only).
set -euo pipefail
APK=$1; DGJAR=$2; OUT=$3; KS=${4:-}; VCODE=${5:-99002}; VNAME=${6:-0.2.223-android4-darkglass2}
APKTOOL=${APKTOOL:-$HOME/tools/apktool.jar}; UBER=${UBER:-$HOME/tools/uber.jar}
HERE=$(cd "$(dirname "$0")" && pwd)
rm -rf "$OUT"; mkdir -p "$OUT/work" "$OUT/dg"
java -jar "$APKTOOL" d -s -f -o "$OUT/work/app" "$APK" >/dev/null
# Dark Glass skin from the desktop patch jar (png + merged skin.properties; stock keys that DG does not set stay)
unzip -q -o "$DGJAR" 'skins/testmmo/*' -d "$OUT/dg"
S="$OUT/work/app/unknown/skins/testmmo"
# SKINMODE=colors (default): stock geometry + stock art, Dark Glass colours only (works with the stock Android drawer).
# SKINMODE=full: whole Dark Glass skin (only valid once the Dark Glass drawer code dd/de is ported).
if [ "${SKINMODE:-colors}" = full ]; then
  python3 -I "$HERE/merge_skin.py" "$S/skin.properties" "$OUT/dg/skins/testmmo/skin.properties" "$OUT/work/skin.merged"
  for f in "$OUT"/dg/skins/testmmo/*.png; do cp "$f" "$S/"; done
else
  python3 -I "$HERE/merge_skin_android.py" "$S/skin.properties" "$OUT/dg/skins/testmmo/skin.properties" "$OUT/work/skin.merged"
fi
cp "$OUT/work/skin.merged" "$S/skin.properties"
# Optional data: minimap tables/tiles and mark icons that the Dark Glass classes load from the class path (DGRES=1)
if [ -n "${DGRES:-}" ]; then
  unzip -q -o "$DGJAR" 'darkglass/*' 'ui/*' -d "$OUT/work/app/unknown"
fi
# Optional code stage: DGDEX=<dir with classes.dex> puts the Dark Glass classes FIRST (ART uses the first definition of a class)
if [ -n "${DGDEX:-}" ]; then
  W="$OUT/work/app"; n=$(ls "$W"/classes*.dex | wc -l)
  for i in $(seq "$n" -1 2); do mv "$W/classes$i.dex" "$W/classes$((i+1)).dex"; done
  mv "$W/classes.dex" "$W/classes2.dex"; cp "$DGDEX/classes.dex" "$W/classes.dex"
fi
# version: high code so the stock update feed never offers an "update"
sed -i "s/versionCode: .*/versionCode: '$VCODE'/; s/versionName: .*/versionName: $VNAME/" "$OUT/work/app/apktool.yml"
java -jar "$APKTOOL" b -f -o "$OUT/work/unsigned.apk" "$OUT/work/app" >/dev/null
if [ -z "$KS" ]; then
  KS="$OUT/work/test-debug.jks"
  keytool -genkeypair -keystore "$KS" -storepass android -keypass android -alias dgtest -keyalg RSA -keysize 2048 -validity 10000 -dname "CN=DarkGlass test" >/dev/null 2>&1
  PASS=android; ALIAS=dgtest
else PASS=${KSPASS:?set KSPASS}; ALIAS=${KSALIAS:?set KSALIAS}; fi
java -jar "$UBER" -a "$OUT/work/unsigned.apk" --ks "$KS" --ksPass "$PASS" --ksAlias "$ALIAS" --ksKeyPass "$PASS" --out "$OUT/signed" --allowResign >/dev/null
ls -la "$OUT/signed"
