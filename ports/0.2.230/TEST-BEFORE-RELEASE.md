# v1.9.0 (client 0.2.230): test before release

Tick every line in the real game before `latest.json` is switched. Switching it updates every player.
"Auto" = also covered by `tools/feature.sh <jar>`, which runs the client's own classes without logging in.

## Instant Strings menu
- [ ] Menu shows exactly: Faster NPC Text, Faster Battles, Auto Talk (Auto-Yes), Enable All. **No Auto Hatcher row**, no gap or cut-off at the bottom.
- [ ] **Faster NPC Text** (auto, v1.9.1): text types at 160 characters/s, each page stays 0.5 s, then continues by itself. The box stays until the server lets you go (1 to 2 s). Yes/No, shops and menus still wait for you. Try a normal NPC, a sign and a Nurse.
- [ ] Faster NPC Text off: text prints normally and waits for a key.
- [ ] **Faster Battles** (auto): wild battle, trainer battle, and one with a catch and a level-up. No waits, HP and EXP end on the right values, the battle always continues.
- Known limit: the menu opens about 1.1 s after the battle starts. The server ignores an earlier "ready" (tested 2026-12-26, 4 of 4 battles).
- [ ] Faster Battles off: animations are back, also in a battle that starts right after switching.
- [ ] **Auto Talk** (auto): answers Yes. v1.8.1 pressed B and answered **No**; v1.9.0 presses A. Try the Nurse (heals).
- [ ] Auto Talk does not pick anything in shops, move-learning or other menus. Check what it does when an NPC asks to buy or give something: it says Yes there too.
- [ ] All three choices are remembered after restarting the game.

## Launcher (v1.9.1)
- [ ] After the patcher, "MonMMO Launcher" on the desktop, in the Start menu and on the taskbar opens Dark Glass (auto in a test folder). "Restore originals" puts them back.

## Player list (v1.9.2)
- [ ] Hold Tab: your own name has "Dark Glass Patch" beside it (tag drawing and the service are tested, the live list is not). With a second v1.9.2 player online, both see each other's tag.

## Windows and HUD
- [ ] Battle menu: Fight/Bag/Pokémon/Run start at the left edge, in line with the moves. With Settings > Display > Scene off, "What will ... do?" stands left of them.
- [ ] Badge count (auto): the trainer window shows 16/16 with all Johto and Kanto badges, the same as the main bar.
- [ ] Summary: all tabs, animated sprite, shiny and alpha marks, Take item, Release (cancel it), Link in chat, a GTL listing with Buy (do not confirm), opened from battle.
- [ ] Trade: request popup, Bag and Party tab, narrow and wide window. Cancel, then complete one trade with a second account.
- [ ] Achievements: claim button, reward line, pack picker, an entry with several pictures.
- [ ] Chat: Global is the default, channel colours are readable, /w, /r and Tab.
- [ ] PC: search, sorting, full-screen mode, coloured IVs, marks in boxes.
- [ ] Party panel: resize, move, held-item slot, followers gear, quick menu, slot 1 follower.
- [ ] Pokedex (also full-screen), trainer card, account window with rewards calendar.
- [ ] Minimap (live players and trainers), encounter tracker, EXP to next level, dock.
- [ ] Hide link party in the settings: the rows disappear from the HUD, and come back when switched on again.
- [ ] Rewards window opens without a crash.
- [ ] A window over the HUD: clicks do not go through it.
- [ ] Interface size above 100%: clicks and scrolling land where the mouse is.

## Install and update
- [ ] Patcher installs over a clean 0.2.230 and the game starts.
- [ ] Launcher and helper start; "check for updates" reports nothing newer.
- [ ] Remove patch restores the normal game.
