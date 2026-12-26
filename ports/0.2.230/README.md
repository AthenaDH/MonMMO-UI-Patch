# Port to client 0.2.230 (v1.9.0)

Three-way merge per method: stock 0.2.226 -> stock 0.2.230 and stock 0.2.226 -> our v1.8.1 jar.

1. `buildmap.py`, `membermap.py`, `vote.py`, `membermap.py`, `align.py`: name map 0.2.226 -> 0.2.230 (`classmap.json`, `members.pkl`).
2. `bash step.sh all`: renames the stock and patch jars, merges, writes `w/conflicts`, runs diff3 (`mergetext.py`).
3. `bash full.sh`: the whole jar in about 40 s, output `w/fin/test.jar`:
   - `patchp/` (method overrides and AutoFollow), `overrides.txt`, `resolved/*.R` (methods merged by hand), `override/` and `helper/` (PC window),
   - `finish.sh`: `StrFix` (reflection names from `strrules.txt`, Auto Hatcher removal, Auto Talk fix), `EnumFix` (pad buttons were one constant too far in our old sources), `skinmerge.py`, `MenuBadge` (`darkglass/FastText` for NPC text; battle menu at the left when no prompt is drawn; Kanto badges of the Johto game counted in the trainer window; `[badges]` line in the game log; "Dark Glass Patch" in the Tab player list through `darkglass/PatchUsers`, service in `build/update-server/patch-users`, client test `test-src/darkglass/PatchUsersTest.java`),
   - checks: `audit.py`, `access_audit.py`, `Verify230` (loads every class with -Xverify:all in the game's Java), `FeatureTest` (Skip NPC dialogue, Battle, Auto Talk), `Unset` (fields stock sets but we do not).
4. `Orphans stock.jar final.jar`: stock functions the patch no longer reaches. Run it on the old pair too; only the difference is new.

The unused `af/b/aw`, `af/b/ay` and `af/h/bv` fields that `Unset` lists are only read by leftover stock code that nothing calls.
`ab/kk` (`ah/lm`): `o()` = shiny, `r()` = alpha, `s()` = shadow. Before release: `TEST-BEFORE-RELEASE.md`.
