# Dark Glass UI Patch v1.6.8 (client 0.2.223)

Download **MonMMO-Patcher.exe**, close MonMMO and the launcher, run it and choose *Install / Update*. If you already have v1.6.1 or newer, just open the *MonMMO Dark Glass* desktop shortcut and press **Update**.

## Changed in v1.6.8
- **Link party badges** now look like your own badge row: one row of framed slots (16 in Johto), full-size badges, and dimmed badges for the ones not earned yet. On a narrow window they fall back to two rows.

## From v1.6.6 and v1.6.7
- **Gym badges of your link party**: the game server doesn't send other players' badges, so Dark Glass uses a small relay server on darkglass.nl. Your game shares your own badges there and fetches the badges of the people in your party. Badges only show for party members who also play with Dark Glass v1.6.6 or newer; for others the slots stay empty. Only your character ID and badges are shared. To turn it off, add `-Ddarkglass.badgeRelay=false` to the game's Java options.
- **Party panel**: the followers gear works again, every card shows the EXP to the next level, and the held item gets its own slot.

Everything else is the same as v1.6.5 (Headbutt / Sweet Scent crash fix, resizable party panel, 16 badge slots, link party windows, G for the minimap, open dock, minimap fix, crash guard and crash reporter).

## Files
- `MonMMO-Patcher.exe`: the full patcher (Windows, .NET Framework 4.8).
- `SHA256SUMS.txt`: checksums.
