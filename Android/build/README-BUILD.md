# Dark Glass Android - skin-swap test build (stage 1)

build-darkglass-apk.sh  <stock.apk> <darkglass-patch.jar> <outdir> [keystore] [versionCode] [versionName]
Pipeline: apktool d -s (keeps original dex) -> merge Dark Glass skins/testmmo into the stock skin (merge_skin.py; stock keys DG does not set stay) -> versionCode 99001 -> apktool b -> zipalign + v2/v3 sign (uber-apk-signer).
Package stays com.monmmo.android. Dex, libs and trust.pem are byte-identical to the stock APK; only the skin files, manifest version and resource table differ.
The APK here is signed with a THROWAWAY test key (CN=DarkGlass test). A release key is not created yet.
To install on an emulator/phone: run Join-APK.bat (joins the 2 parts, sha256 in apk.sha256), then adb install -r MonMMO-DarkGlass-skin-test.apk. Uninstall the official app first (different signature).
Not yet run on a device or emulator.

## v2 (versionCode 99002) - skin fix after the first device test
v1 (full Dark Glass skin) broke the stock Android battle drawer: Dark Glass shrinks action.button.height 52->30 and relies on its own drawer to place the subtitle, so the stock drawer printed title and description on top of each other; move.typePill.width 50->30 cut type tags ("nor..."). v2 keeps stock geometry and stock art and takes only Dark Glass colours (SKINMODE=colors, merge_skin_android.py). SKINMODE=full is only valid after the Dark Glass drawer code (z/b/dd,de -> ndb,odb) is ported.
Install over v1 with adb install -r (same key, higher version code). Join-APK-v2.bat joins the parts.

## v3 (versionCode 99003) - first CODE port: Dark Glass battle drawer
What changed: the Dark Glass battle drawer (desktop z/b/dd, de, dd$a, de$a + DarkGlassBattle, DarkGlassArt) is remapped onto Android's obfuscated classes (ndb, odb, ndb$a, ou$a) and shipped as a new FIRST dex (classes.dex; the original dex files shifted to classes2..5). Full Dark Glass skin + art (SKINMODE=full). Package, signing key and data unchanged; install over v2 with adb install -r.
How it is made (port\ folder): closure.py (which game classes the patch touches) -> mkmap.py (class/method/field table desktop 0.2.223 -> Android) -> RemapTool.java (ASM rename; new classes go to the default package like the game's own) -> verify.py (every reference resolves in the Android code: 349 checked, 0 real problems) -> reverse.py + Graft.java (every method unchanged Android code calls on the replaced classes exists; 1 R8 wrapper grafted from the original) -> d8 (R8 8.13.19, min-api 26) -> build-darkglass-apk.sh with DGDEX.
Known limits: static checks only; not run on a device. If a battle crashes, v2 (colours only) is the fallback. Touch input on the new menus is not adapted yet.

## v4 (versionCode 99004) - whole Dark Glass patch ported (all slices at once)
Instead of one slice per screen, the entire installed Dark Glass patch (167 classes) is remapped: 123 classes replace their Android twins, 41 are new, 3 are private copies, 8 are shadow copies of small desktop helper classes that R8 merged away on Android. Includes the battle drawer, battle bag and party, field party screen, Mart, trainer bar / minimap host and minimap widget, Summary/PC mark hooks, Pokedex entry, plus the minimap tables/tiles and mark icons (DGRES=1, +46 MB, APK ~77 MB).
Checks (port\run_all.sh): forward 7,240 references into Android code all resolve; reverse: all members unchanged Android code calls on the 123 replaced classes exist (148 R8 helper methods grafted from the originals); d8 builds cleanly. NOT run on a device.
Class map v3 (class-map-v3.csv) adds the other game jars (pilot, protocols, baker), string pieces from indy string concat, and member-type inference. New pieces in the pipeline: build_port.py (whole-patch orchestrator), nest-member fix for d8.
Fallbacks: v3 (battle only) and v2 (colours only).
