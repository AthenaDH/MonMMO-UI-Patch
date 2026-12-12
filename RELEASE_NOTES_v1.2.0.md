# Dark Glass UI Patch v1.2.0

For **MonMMO 0.2.222** on Windows. The installer contains the patch JAR and can back up or restore the original UI configuration.

## Included

- The Dark Glass HUD, trainer and badge bar, movable and pinnable panels, hotbar, separate minimap and encounters drawer, encounter tracker, battle HUD toggle, and Instant Strings / Auto Talk menu developed since the original Gemini work.
- Wonder Trade crash and transparency fixes, encounter EV yields, and shiny party card corrections and effects.
- Smoother minimap camera and player movement, with clearer player and Pokéball icons.
- Active trainers appear with sightlines; trainers fought while this patch observes them disappear until the game makes them available for a rematch. This history is saved per character and map.
- Talk-only NPC markers are hidden in named cities, towns, villages, and their interiors. Cut bushes appear as green markers on all maps. Sign, Rock Smash rock, and Snorlax entity markers are hidden.

## Install

Download `MonMMO-DarkGlass-Patcher.exe` and run it, or use `MonMMO-DarkGlass-Patch.jar` with an existing patched classpath. Restart MonMMO after installing. The patch targets the **0.2.222** client.

## Known limits

- Signs painted into the minimap terrain image remain visible; only the additional live sign markers are hidden.
- Trainers already defeated before this patch first observes them as active may still appear as ordinary NPC markers on route maps.

## Verification

The shadow compile and patch package complete, and `MinimapMarkerSmoke` passes with Java bytecode verification enabled. The smoke test covers players, item balls, Cut bushes, signs, Snorlax, trainer defeat and rematch behavior, and saved trainer history.
