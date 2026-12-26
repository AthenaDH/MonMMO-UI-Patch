# MonMMO Dark Glass v1.9.0 (client 0.2.230)

**Coming from v1.8.1? Download and run `MonMMO-Patcher.exe` once.** The game's own update removed the Dark Glass files, and the old updater does not notice that. From v1.9.0 on the updater does, so later versions are offered automatically.

## New
- Works with MonMMO 0.2.230 and launcher 0.8.89, including the game's new full-screen Pokedex and PC, PC sorting, the quick party menu, rewards calendar, item trading and the interface size setting.
- PC search: the match counter, Enter to jump to the next match, and searching for "shiny" or "alpha" now work.
- Summary: the GTL listing view with its Buy button, and the Summary opened from battle.

## Fixed
- **Auto Talk** answered *No* to Yes/No questions. It now answers *Yes*.
- **Skip NPC dialogue**: the text box now disappears as soon as it has been answered, instead of staying until the server closes it.
- Keyboard and gamepad buttons were shifted by one in the Pokedex, trainer window, shop and window manager (Up acted as Down, Confirm as Cancel).
- Opening the Rewards window no longer crashes the game.
- Clicks and scrolling over HUD widgets line up at interface sizes above 100%.
- The "hide link party" setting is respected again.

## Changed
- Auto-follow is part of the patch. Eggs and fainted Pokemon are no longer sent out as follower.
- **Auto Hatcher has been removed.** The Instant Strings menu keeps Skip NPC dialogue, Faster Battles and Auto Talk.
- "Battle (No Animations)" is now called **Faster Battles**. It skips the intro, the attack animations and the text waits; the server still takes about a second to start each battle.
- The battle menu (Fight, Bag, Pokémon, Run) sits at the left again. It left an empty gap when the battle "Scene" setting was on.
- The trainer window counts all badges: Kanto badges earned in the Johto game were left out (it showed 13 instead of 16).
