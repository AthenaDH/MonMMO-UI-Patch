# MonMMO Sleek Dark Glass UI/UX — Full Audit & TODO

> Note on shared chrome vs internal layouts:
> The shared Fluidity chrome (`bs`, `db`, `dx`, `dt`, `dr`, `fm`, and defaults `ew=ONE_COLUMN`, `ev=PLATES`, `n=DARK`) already gives every popup/panel the dark frosted glass outer window frame and rounded header bar.
> Items marked **[ ]** still use vanilla/original internal widgets, flat colors, or legacy table/grid layouts inside the window (or use non-Fluidity renderers like Dialog, Battle, Trade, or Login).

---

## 1. Done (Sleek Dark Glass)

- [x] **Shared Theme, Blur & Glass Chrome Engine** — [`bs.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/bs.java), [`l.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/l.java), [`db.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/db.java), [`dx.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dx.java), [`dr.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dr.java), [`fm.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/fm.java), [`n.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/h/n.java)
  - Obsidian-violet backdrop, lavender-slate glass borders, `2px` anti-aliased rounded rects, Dark Glass default presets (`n=DARK`, `ew=ONE_COLUMN`, `ev=PLATES`).
- [x] **Top-Left HUD Card (Player Name, Yen, Portrait, Location, Time/Season, Lead Ability)** — [`da.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/da.java)
  - Live dressed player sprite portrait (`playerPortrait()`), pill badges, auto-sized ability row so text never overflows.
- [x] **Right-Side Party HUD Rail & Status Badges** — [`cc.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cc.java), [`bz.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bz.java), [`ey.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ey.java)
  - Compact vertical Dark Glass plates, rounded HP bars, drag-to-reorder, `Following` badge, direct press popup trigger.
- [x] **Right-Side Pokémon Quick Action Popup (replaces full 6-card Party Window)** — [`bl.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/bl.java), [`bm.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/bm.java)
  - Clicking/right-clicking any Pokémon on the right opens floating Sleek Dark Glass actions (`Summary`, Field Moves, `Register`, `Switch`, `Item`, `Make Follower`, `Cancel`) anchored next to the card.
- [x] **Bottom Navigation Dock & Tooltips** — [`bh.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bh.java), [`aq.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/aq.java), [`dt.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dt.java)
  - Centered enlarged dock (~1.54x tall, wider pill buttons), full untruncated `"Community"` label, aligned Pokeball toggle, hover submenu drawer chrome.
- [x] **Hotbar (`1–9` / Bike & Moves Tray)** — [`ak.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/ak.java)
  - Compact slot scale, unified Dark Glass tray backdrop, 3-dot drag grip (no oversized capsule).
- [x] **Floating Chat Box** — [`s.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/s.java)
  - Rounded obsidian glass chat window, purple active channel tab pill, sleek input bar. *(Note: Nova/Fluidity chat widget `z/g/aj.java` uses separate layout if enabled.)*
- [x] **Pokémon Summary Screen** — [`de.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/de.java), [`cd.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cd.java) (`bu.java`)
  - Restyled panels, pill fields, XP bar, sprite spotlight, white tab icons (`Stats`, `IVs`, `EVs`, `Moves`, etc.), white header/nav arrows, rounded `"Link in chat"` buttons.

- [x] **Shared Inputs, Dividers & Title Rules** — [`z/g/dt.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dt.java), [`z/g/au.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/au.java), [`z/cq.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/cq.java)
  - Inset rounded header accent rules, subtle hairline dividers, `#BD9AFF` purple focus border on active inputs, `#0E1224` input capsules across Menus, Market, Settings, Community, PC & Mart.
- [x] **Bag (`bag` widget kit, pocket pills, tiles & tooltip cards)** — [`z/g/ab.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ab.java) *(uses shared `au`, `dt`)*
  - Frosted pocket pills with top accent bar, `7px` rounded item tiles, recessed search capsule, `6px` bottom sort tabs, rounded item rows & left-bar selection indicator, shadowed tooltip cards.
- [x] **Pokédex (`dex` main browser)** — [`z/g/o.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/o.java)
  - Frosted header band, emerald-mint `#6CEEAA` Caught badges & progress bars, `8px` frosted sprite showcase card, rounded type/caught/dropdown pills, rounded active mode tab bars. *(Species detail [`z/g/m.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/m.java) inherits shared chrome.)*
- [x] **Trainer Card & Achievements (`trainer`)** — [`z/c.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/c.java), [`z/g/dl.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dl.java)
  - Rounded mode/region tabs, `8px` Dark Glass achievement cards with rounded progress tracks, `7px` rounded badge showcase slots.
- [x] **Market / Global Trade Link (`gtl`) & Item Auction (`item-auction`)** — [`z/g/en.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/en.java), [`z/cq.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/cq.java)
  - Full Dark Glass palette replacement (`#101428` / `#181E38` / `#5D6488` / `#BD9AFF` / `#6CEEAA`, preserving `#EFC462` gold strictly for 31-IVs), `7px` rounded listing & auction rows.
- [x] **TCG Booster Pack Opening** — [`z/h/m.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/h/m.java)
  - Rounded `8–10px` pack wrapper, `9px` card frame, `6px` `NEW` pill badge, `7px` spread cards, circular foil indicators. *(Deck/Binder [`z/h/d.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/h/d.java) inherits shared chrome.)*
- [x] **Player Trade & Wonder Trade** — [`z/cv.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/cv.java), [`z/dd.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/dd.java)
  - Dark Glass `12px` modal frames, rounded status & money pills, rounded buttons/tabs, `7px` left-accented queue rows, `5px` cooldown pill & `8px` `TRADE!` button, `6px` history rows.
- [x] **Town Map (`town-map`)** — [`z/g/dk.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dk.java)
  - Rounded route connector segments, circular `4px` city nodes & `7px` active selection halo ring. *(Fly teleport [`z/g/di.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/di.java) inherits shared chrome.)*
- [x] **Move Learning & Comparison (`move-learn`)** — [`z/bc.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/bc.java)
  - Full Dark Glass palette, rounded move cards, `6px` rounded sheen/badges, rounded fill bars, rounded `10/9/8px` confirmation dialog.

---

## 2. Core Overworld Menus & Bars (Remaining Custom Panels)

> Note: These Fluidity windows (`Community`, `PvP`, `Menu & Settings`, `PC Storage`, `Poké Mart`, `Mailbox`, `Fly`) already inherit updated shared Dark Glass window frames, buttons, dividers & focus-ring inputs (`dt`, `au`, `dr`, `bs`, `dx`, `db`). Items below track any panel-specific custom layout upgrades not yet individually customized.

### Dock Primary Menus
- [ ] **Bag Internals (`bag`)** — [`z/g/b.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/b.java) *(if deeper grid/layout tweaks beyond `ab.java` widget kit are desired)*
- [ ] **Pokédex Species Detail (`m.java`)** — [`z/g/m.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/m.java) *(evolution tree / base stat bars)*
- [ ] **Trainer Card Avatar Canvas (`ao.java`)** — [`z/l/ao.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/l/ao.java)
- [ ] **Community / Social Hub (`social`, `team`, `link-party`, chat channels)**
  - Social / Friends / Wonder Trade launcher — [`z/g/cx.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cx.java)
  - Guild / Team window — [`z/g/dh.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dh.java)
  - Link Party / Co-op window — [`z/g/bk.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bk.java)
  - Players Online list — [`z/bx.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/bx.java)
  - Friend Request / Party Invite / Team Invite popups — [`z/g/ax.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ax.java), [`z/g/cb.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cb.java), [`z/g/dg.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dg.java)
  - Chat Languages filter & Fluidity Chat panel — [`z/g/h.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/h.java), [`z/g/aj.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/aj.java)
- [ ] **PvP Hub & Battle Challenge Modals (`pvp`, `battle-request`)**
  - PvP window — [`z/g/ck.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ck.java)
  - Duel Request setup & incoming challenge popup — [`z/g/ae.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ae.java), [`z/g/ai.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ai.java), [`z/p.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/p.java)
- [ ] **Cards / TCG Binder & Deck Editor** — [`z/g/ah.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ah.java), [`z/h/d.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/h/d.java)
- [ ] **System Menu & All Sub-Panels (`menu`, `settings`, `more`, `display`, `keys`, `style`)**
  - Main Menu drawer & "More" grid — [`z/g/bp.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bp.java), [`z/g/ao.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ao.java)
  - Settings / Options window — [`z/g/cs.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cs.java), [`z/g/bv.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bv.java)
  - Display settings & Dock Layout settings — [`z/g/ap.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ap.java), [`z/g/bd.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bd.java), [`z/g/bg.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bg.java)
  - Keybindings & Command Keys — [`z/g/bf.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bf.java), [`z/g/al.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/al.java)
  - Followers / Party Rail preferences — [`z/g/ca.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ca.java)
  - Appearance, Wardrobe & Mon Points / Gift Shop — [`z/g/z.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/z.java), [`z/g/dq.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dq.java), [`z/g/cu.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cu.java), [`z/g/bt.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bt.java)

### Frequent In-World Bars & Windows
- [ ] **Full Party Window (if opened via Dock `Party` button / hotkey)** — [`z/bm.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/bm.java), [`z/b/t.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/t.java), [`z/b/at.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/at.java)
  - Right-rail clicks now skip it completely, but pressing the dock `Party` button still shows the legacy `420x271` green-bordered cards if not restyled.
- [ ] **PC Box Storage (`pc`)** — [`z/g/ag.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ag.java)
- [ ] **NPC Dialogue & Choice Boxes** — [`z/co.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/co.java) *(uses authentic GBA NinePatch `ca` frames; fallback is dark obsidian)*
- [x] **Poké Mart / Shop (`mart`)** — [`z/g/bo.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bo.java) *(and [`z/j/d.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/j/d.java))*
  - Dark Glass Mart: glass Buy/Sell tabs, gold money pill, centred Close button (window X hidden for `mart` in `dt.b`), 50px rows with crisp item icons, gold prices and dimmed rows you cannot afford, detail card with big icon, In bag pill, round -/+ with +10/Max, Total and money-after line, restyled confirm card.
- [ ] **Mailbox (`mail`)** — [`z/g/bm.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bm.java) *(and [`z/h/l.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/h/l.java))*
- [ ] **Evolution Scene (`evolution`)** — [`z/b/bc.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/bc.java), [`z/g/at.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/at.java)
- [ ] **Notice / Wall / Confirmation Dialogs** — [`z/g/dm.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dm.java), [`z/g/dn.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dn.java), [`z/g/bq.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bq.java), [`z/dg.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/dg.java)

---

## 3. Battle UI, HUD Bars & TCG Battle (To Do)

> **[~]** = Dark Glass version written and compiled (testmmo battle skin via `cw`/`cx` + `assets/battle-skin`), verified only in the offscreen render harness (`build/battle_smoke.sh`), not yet in a live battle.

- [~] **Main Battle Scene & Command Bar (`Fight / Bag / Pokémon / Run`, Move Cards)** — [`z/b/x.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/x.java), [`z/b/ca.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/ca.java), [`z/cd.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/cd.java), [`z/g/af.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/af.java)
- [~] **Battle HP / Level / EXP / Status Plates (Self & Enemy)** — [`z/b/cw.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/cw.java), [`z/b/cx.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/cx.java), [`z/b/ae.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/b/ae.java)
- [~] **Battle Bag & Party (Switch) Screens** — `z/b/ar.java`, `z/b/at.java` (DS-art path; `z/b/t.java` fallback still vanilla). Needs in-game check.
- [ ] **Battle Quick Bar / Co-op Overlay** — [`z/k.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/k.java), [`z/g/am.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/am.java)
- [ ] **TCG Card Battle Board** — [`z/h/s.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/h/s.java)

---

## 4. Login, Title & Character Select (To Do)

- [ ] **Login / Server Select / Character Creation & Select Screen** — [`z/ag.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/ag.java)
- [ ] **Rank / Account Badges & Daily Login** — [`z/g/cl.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cl.java), [`z/g/bt.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bt.java)

---

## 5. Minigames, Regional Features & Admin/Dev Panels (Optional / Low Priority)

- [ ] **Secret Base & Secret Base PC (`secret-base`, `base-pc`)** — [`z/g/ad.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ad.java), [`z/g/ac.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ac.java)
- [ ] **Sinnoh Underground Map & Shop (`underground-map`, `underground-shop`)** — [`z/g/do.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/do.java), [`z/g/dp.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dp.java)
- [ ] **Contests (`hcontest`, Contest Stage)** — [`z/g/bb.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bb.java), [`z/c/b.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/c/b.java), [`z/c/e.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/c/e.java)
- [ ] **Pokétch (`poketch`), Orre PDA (`orre-pda`), Poffin (`poffin`), Pokéblock (`pokeblock`), Alph Puzzle (`alph-puzzle`)** — [`z/g/cj.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cj.java), [`z/g/ce.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ce.java), [`z/g/ch.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ch.java), [`z/g/ci.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ci.java), [`z/g/y.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/y.java)
- [ ] **Nova Shader / Style Tweak Panels (`z/g/c.java`, `z/g/du.java`, `z/g/dd.java`, `z/l/*`)** — [`z/g/du.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/du.java), [`z/g/c.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/c.java), [`z/g/dd.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/dd.java)
- [ ] **Admin / Staff / Event Tools (`staff-console`, `staff`, `mon-editor`, `admin-catalog`, `illumize`)** — [`z/g/cy.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cy.java), [`z/g/cz.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/cz.java), [`z/g/bs.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/bs.java), [`z/g/x.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/x.java), [`z/g/eg.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/eg.java), [`z/g/ei.java`](file:///c:/Users/Harun/Desktop/MonMMO%200.2.222%20UI%20Source/src/com/monmmo/client/z/g/ei.java)
