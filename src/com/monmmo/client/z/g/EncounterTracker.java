package com.monmmo.client.z.g;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.client.ab.ao;
import com.monmmo.client.z.b.x;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import java.lang.reflect.Field;
import java.text.NumberFormat;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.ranges.RangesKt;

/**
 * Dark Glass Wild Encounter Tracker (Summary + History + Pinned HUD strip).
 */
public final class EncounterTracker {
    private static final String PREF_NAME = "monmmo-darkglass-encounters";
    private static final int[] SHINY_RATES = new int[]{8192, 4096, 27000, 30000};
    private static final int MAX_HISTORY = 100;
    private static final DateTimeFormatter TIME_FMT = DateTimeFormatter.ofPattern("HH:mm");

    private static final Color PANEL_FILL = new Color(0.082f, 0.098f, 0.180f, 0.94f);
    private static final Color PANEL_BORDER = new Color(0.475f, 0.498f, 0.627f, 0.88f);
    private static final Color PANEL_BORDER_ACTIVE = new Color(0.741f, 0.604f, 1.000f, 0.96f);
    private static final Color CARD_FILL = new Color(0.055f, 0.068f, 0.135f, 0.78f);
    private static final Color CARD_BORDER = new Color(0.340f, 0.375f, 0.520f, 0.55f);
    private static final Color ROW_ALT = new Color(0.098f, 0.118f, 0.215f, 0.68f);
    private static final Color ACCENT_FILL = new Color(0.365f, 0.208f, 0.745f, 0.96f);
    private static final Color ACCENT_BORDER = new Color(0.741f, 0.604f, 1.000f, 1.0f);
    private static final Color TEXT_BRIGHT = new Color(0.945f, 0.960f, 1.000f, 1.0f);
    private static final Color TEXT_MUTED = new Color(0.640f, 0.690f, 0.805f, 1.0f);
    private static final Color GOLD = new Color(1.0f, 0.855f, 0.408f, 1.0f);
    private static final Color SHINY_COL = new Color(0.960f, 0.580f, 0.920f, 1.0f);
    private static final Color TOTAL_FILL = new Color(0.30f, 0.25f, 0.13f, 0.90f);
    private static final Color SHINY_FILL = new Color(0.32f, 0.16f, 0.29f, 0.90f);
    private static final Color DANGER_FILL = new Color(0.42f, 0.14f, 0.20f, 0.90f);
    private static final Color DANGER_BORDER = new Color(0.95f, 0.44f, 0.52f, 0.95f);

    private static final class SpeciesStat {
        final int speciesId;
        String name;
        int count;

        SpeciesStat(int speciesId, String name, int count) {
            this.speciesId = speciesId;
            this.name = name;
            this.count = count;
        }
    }

    private static final class HistoryEntry {
        final int speciesId;
        final String name;
        final int level;
        final boolean shiny;
        final String mapName;
        final String timeStr;

        HistoryEntry(int speciesId, String name, int level, boolean shiny, String mapName, String timeStr) {
            this.speciesId = speciesId;
            this.name = name;
            this.level = level;
            this.shiny = shiny;
            this.mapName = mapName;
            this.timeStr = timeStr;
        }
    }

    private static final class HitAction {
        final com.monmmo.client.z.l.a rect;
        final int action;
        final int arg;

        HitAction(com.monmmo.client.z.l.a rect, int action, int arg) {
            this.rect = rect;
            this.action = action;
            this.arg = arg;
        }
    }

    private static final int ACT_CLOSE = 1;
    private static final int ACT_TAB_SUMMARY = 2;
    private static final int ACT_TAB_HISTORY = 3;
    private static final int ACT_TOGGLE_PIN_TOTAL = 4;
    private static final int ACT_TOGGLE_STAT_MODE = 5;
    private static final int ACT_CYCLE_RATE = 6;
    private static final int ACT_SORT_NAME = 7;
    private static final int ACT_SORT_COUNT = 8;
    private static final int ACT_PIN_SPECIES = 9;
    private static final int ACT_RESET = 10;
    private static final int ACT_HISTORY_FILTER = 11;
    private static final int ACT_TEXT_CLOSE = 12;
    private static final int ACT_TEXT_DIALOGUE = 13;
    private static final int ACT_TEXT_BATTLE = 14;
    private static final int ACT_TEXT_ALL = 15;
    private static final int ACT_TEXT_AUTOTALK = 16;

    private static boolean loaded;
    private static Preferences prefs;
    private static boolean windowOpen;
    private static int activeTab; // 0 = Summary, 1 = History
    private static boolean statModePhase; // false = Last Shiny, true = Phase
    private static boolean historyShiniesOnly;
    private static int sortMode = 1; // 0 = name asc, 1 = count desc, 2 = count asc, 3 = name desc
    private static int summaryScroll;
    private static int historyScroll;
    private static int maxScroll;
    private static long resetConfirmUntilMs;

    private static int totalEncounters;
    private static int phaseEncounters;
    private static int shinyRate = 8192;
    private static boolean pinTotal = true;
    private static int lastShinySpeciesId;
    private static String lastShinyName = "";
    private static int lastShinyAtTotal;
    private static String lastShinyTime = "";
    private static String currentMapLabel = "";

    private static final Map<Integer, SpeciesStat> speciesMap = new LinkedHashMap<Integer, SpeciesStat>();
    private static final Set<Integer> pinnedSpecies = new LinkedHashSet<Integer>();
    private static final List<HistoryEntry> history = new ArrayList<HistoryEntry>();
    private static final Map<Texture, TextureRegion> iconRegions = new HashMap<Texture, TextureRegion>();
    private static final List<HitAction> hitActions = new ArrayList<HitAction>();

    private static volatile com.monmmo.client.z.l.a windowBounds;
    private static volatile com.monmmo.client.z.l.a pinStripBounds;
    private static volatile com.monmmo.client.z.l.a textMenuBounds;
    private static volatile boolean textMenuOpen;
    private static volatile com.monmmo.client.z.l.a battleToggleBounds;
    private static volatile boolean battleHudExpanded;
    private static volatile boolean wasBattleActive;

    private static volatile boolean aaHfLookedUp;
    private static volatile Field aaHfField;
    private static volatile Field coLField;
    private static volatile Class<?> coPageClass;
    private static volatile java.lang.reflect.Method coPageEMethod;
    private static volatile java.lang.reflect.Method coPageGMethod;
    private static volatile java.lang.reflect.Method coPageHMethod;
    private static volatile java.lang.reflect.Method coPageAMethod;
    private static volatile java.lang.reflect.Method coPageBMethod;
    private static volatile java.lang.reflect.Method coPageDMethod;
    private static volatile java.lang.reflect.Method coPageSetWMethod;
    private static volatile java.lang.reflect.Method coPageSetCMethod;
    private static volatile java.lang.reflect.Method coPageSetYMethod;
    private static volatile java.lang.reflect.Method coDLenMethod;
    private static volatile java.lang.reflect.Method coAdvanceMethod;
    private static volatile boolean aaBsLookedUp;
    private static volatile Field aaBsField;
    private static ao lastBattleAo;
    private static final Set<Long> seenBattleUnits = new HashSet<Long>();

    private EncounterTracker() {
    }

    public static boolean isWindowOpen() {
        return windowOpen;
    }

    public static void toggleWindow() {
        ensureLoaded();
        windowOpen = !windowOpen;
        if (!windowOpen) {
            HudLayout.hide("tracker");
            windowBounds = null;
            hitActions.clear();
        }
    }

    public static boolean isTextMenuOpen() {
        return textMenuOpen;
    }

    public static void toggleTextMenu() {
        textMenuOpen = !textMenuOpen;
        if (!textMenuOpen) {
            HudLayout.hide("text-menu");
            textMenuBounds = null;
        }
    }

    public static void setWindowOpen(boolean open) {
        ensureLoaded();
        windowOpen = open;
        if (!open) {
            HudLayout.hide("tracker");
            windowBounds = null;
            hitActions.clear();
        }
    }

    public static void setCurrentMapLabel(String mapLabel) {
        if (mapLabel != null && !mapLabel.isEmpty()) {
            currentMapLabel = mapLabel;
        }
    }

    public static boolean isBattleActive() {
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return false;
            }
            if (!aaBsLookedUp) {
                aaBsLookedUp = true;
                try {
                    Field f = com.monmmo.client.aa.class.getDeclaredField("bs");
                    f.setAccessible(true);
                    aaBsField = f;
                } catch (Throwable ignored) {
                }
            }
            if (aaBsField == null) {
                return false;
            }
            Object bsObj = aaBsField.get(app);
            boolean active = bsObj instanceof x && ((x)bsObj).a() != null;
            if (active != wasBattleActive) {
                wasBattleActive = active;
                battleHudExpanded = false;
                if (!active) {
                    battleToggleBounds = null;
                }
            }
            return active;
        } catch (Throwable ignored) {
            return false;
        }
    }

    public static boolean shouldHideHudForBattle() {
        return isBattleActive() && !battleHudExpanded;
    }

    public static void renderBattleToggleBar(l l2, float fontScale, float viewportW, float viewportH, float pointerX, float pointerY) {
        HudLayout.ensureInputInstalled();
        float vScale = HudLayout.viewportScale(viewportW, viewportH);
        float tScale = RangesKt.coerceIn(fontScale * 0.84f * vScale, 0.58f, 1.10f);
        String label = battleHudExpanded ? "Hide HUD v" : "Show HUD ^";
        float w = Math.max(92.0f * vScale, l2.a(label, tScale) + 22.0f * vScale);
        float h = Math.max(22.0f * vScale, l2.a(tScale) + 10.0f * vScale);
        float x = (viewportW - w) * 0.5f;
        float y = 12.0f * vScale;
        com.monmmo.client.z.l.a rect = new com.monmmo.client.z.l.a(x, y, w, h);
        battleToggleBounds = rect;
        boolean hover = pointerX >= 0.0f && rect.a(pointerX, pointerY);
        Color fill = (battleHudExpanded || hover) ? ACCENT_FILL : PANEL_FILL;
        Color border = (battleHudExpanded || hover) ? ACCENT_BORDER : PANEL_BORDER;
        l2.a(fill, border, x, y, w, h, 8.0f, 1.15f);
        l2.c((battleHudExpanded || hover) ? TEXT_BRIGHT : TEXT_MUTED, label, x + w * 0.5f, dj.a.a(l2, rect, tScale), tScale);
    }

    /** Polls active wild battle state once per frame; deduplicates per battle & enemy unit ID. */
    public static void pollActiveBattle() {
        pollInstantStrings();
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return;
            }
            if (!aaBsLookedUp) {
                aaBsLookedUp = true;
                try {
                    Field f = com.monmmo.client.aa.class.getDeclaredField("bs");
                    f.setAccessible(true);
                    aaBsField = f;
                } catch (Throwable ignored) {
                }
            }
            if (aaBsField == null) {
                return;
            }
            Object bsObj = aaBsField.get(app);
            if (!(bsObj instanceof x)) {
                lastBattleAo = null;
                seenBattleUnits.clear();
                return;
            }
            ao battle = ((x)bsObj).a();
            if (battle == null) {
                lastBattleAo = null;
                seenBattleUnits.clear();
                return;
            }
            if (!battle.p()) {
                return;
            }
            if (battle != lastBattleAo) {
                lastBattleAo = battle;
                seenBattleUnits.clear();
            }
            ao.e enemySide = battle.v();
            if (enemySide == null) {
                return;
            }
            List roster = enemySide.g();
            if (roster == null || roster.isEmpty()) {
                return;
            }
            m tables = MinimapWidget.getAssetTables();
            boolean changed = false;
            for (Object obj : roster) {
                if (!(obj instanceof ao.d)) {
                    continue;
                }
                ao.d unit = (ao.d)obj;
                long uid = unit.a();
                if (!seenBattleUnits.add(uid)) {
                    continue;
                }
                int spId = unit.b();
                if (spId <= 0) {
                    continue;
                }
                String spName = tables != null ? tables.b(spId) : null;
                if (spName == null || spName.isEmpty()) {
                    spName = unit.d() != null && !unit.d().isEmpty() ? unit.d() : ("Pokemon #" + spId);
                }
                recordEncounterInternal(spId, spName, unit.c(), unit.n(), currentMapLabel);
                changed = true;
            }
            if (changed) {
                save();
            }
        } catch (Throwable ignored) {
        }
    }

    private static void pollInstantStrings() {
        boolean autoTalk = HudLayout.isAutoTalk();
        boolean instantDlg = HudLayout.isInstantDialogue() || autoTalk;
        if (!instantDlg) {
            return;
        }
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return;
            }
            if (!aaHfLookedUp) {
                aaHfLookedUp = true;
                try {
                    Field f = com.monmmo.client.aa.class.getDeclaredField("hF");
                    f.setAccessible(true);
                    aaHfField = f;
                    Field lf = com.monmmo.client.z.co.class.getDeclaredField("l");
                    lf.setAccessible(true);
                    coLField = lf;
                    coAdvanceMethod = com.monmmo.client.z.co.class.getMethod("a", com.monmmo.d.a.class);
                } catch (Throwable ignored) {
                }
            }
            if (aaHfField == null || coLField == null || coAdvanceMethod == null) {
                return;
            }
            Object dlg = aaHfField.get(app);
            if (dlg == null) {
                return;
            }
            for (int step = 0; step < 16; step++) {
                Object page = coLField.get(dlg);
                if (page == null) {
                    return;
                }
                Class<?> pCls = page.getClass();
                if (coPageClass != pCls) {
                    coPageClass = pCls;
                    coPageEMethod = pCls.getMethod("E"); coPageEMethod.setAccessible(true);
                    coPageHMethod = pCls.getMethod("h"); coPageHMethod.setAccessible(true);
                    coPageAMethod = pCls.getMethod("A"); coPageAMethod.setAccessible(true);
                    coPageBMethod = pCls.getMethod("b"); coPageBMethod.setAccessible(true);
                    coPageDMethod = pCls.getMethod("D"); coPageDMethod.setAccessible(true);
                    coPageSetWMethod = pCls.getMethod("a", float.class); coPageSetWMethod.setAccessible(true);
                    coPageSetCMethod = pCls.getMethod("b", float.class); coPageSetCMethod.setAccessible(true);
                    coPageSetYMethod = pCls.getMethod("b", int.class); coPageSetYMethod.setAccessible(true);
                }
                boolean finished = Boolean.TRUE.equals(coPageEMethod.invoke(page));
                if (!finished) {
                    Object dObj = coPageDMethod.invoke(page);
                    if (dObj != null) {
                        if (coDLenMethod == null) {
                            coDLenMethod = dObj.getClass().getMethod("c");
                            coDLenMethod.setAccessible(true);
                        }
                        int len = ((Number)coDLenMethod.invoke(dObj)).intValue();
                        coPageSetWMethod.invoke(page, (float)len);
                        finished = Boolean.TRUE.equals(coPageEMethod.invoke(page));
                    }
                }
                Object kindObj = coPageBMethod.invoke(page);
                int kindOrd = kindObj instanceof Enum ? ((Enum<?>)kindObj).ordinal() : -1;
                boolean isPlainText = kindOrd == 0; // TEXT
                boolean isYesNo = kindOrd == 1;     // YES_NO
                boolean answered = Boolean.TRUE.equals(coPageAMethod.invoke(page));
                if (!finished || answered) {
                    return;
                }
                if (isPlainText) {
                    coPageSetCMethod.invoke(page, 1.0f);
                    coAdvanceMethod.invoke(dlg, com.monmmo.d.a.e);
                    continue;
                }
                if (autoTalk && isYesNo) {
                    coPageSetYMethod.invoke(page, 0);
                    coPageSetCMethod.invoke(page, 1.0f);
                    coAdvanceMethod.invoke(dlg, com.monmmo.d.a.e);
                    continue;
                }
                return;
            }
        } catch (Throwable ignored) {
        }
    }

    /** Records a wild encounter (also callable from tests). */
    public static void recordEncounter(int speciesId, String speciesName, int level, boolean shiny, String mapName) {
        ensureLoaded();
        recordEncounterInternal(speciesId, speciesName, level, shiny, mapName);
        save();
    }

    private static void recordEncounterInternal(int speciesId, String speciesName, int level, boolean shiny, String mapName) {
        ensureLoaded();
        totalEncounters++;
        phaseEncounters++;
        String cleanName = (speciesName == null || speciesName.isEmpty()) ? ("Pokemon #" + speciesId) : speciesName;
        SpeciesStat stat = speciesMap.get(speciesId);
        if (stat == null) {
            stat = new SpeciesStat(speciesId, cleanName, 1);
            speciesMap.put(speciesId, stat);
        } else {
            stat.name = cleanName;
            stat.count++;
        }
        String nowStr = LocalTime.now().format(TIME_FMT);
        if (shiny) {
            phaseEncounters = 0;
            lastShinySpeciesId = speciesId;
            lastShinyName = cleanName;
            lastShinyAtTotal = totalEncounters;
            lastShinyTime = nowStr;
        }
        String cleanMap = (mapName == null || mapName.isEmpty()) ? "Overworld" : mapName;
        history.add(0, new HistoryEntry(speciesId, cleanName, Math.max(1, level), shiny, cleanMap, nowStr));
        while (history.size() > MAX_HISTORY) {
            history.remove(history.size() - 1);
        }
    }

    public static void clearHudBounds() {
        HudLayout.hide("tracker");
        HudLayout.hide("tracker-pin");
        HudLayout.hide("text-menu");
        windowBounds = null;
        pinStripBounds = null;
        textMenuBounds = null;
        hitActions.clear();
    }

    public static int getTotalEncounters() {
        ensureLoaded();
        return totalEncounters;
    }

    public static int getSpeciesCount(int speciesId) {
        ensureLoaded();
        SpeciesStat s = speciesMap.get(speciesId);
        return s != null ? s.count : 0;
    }

    public static boolean isSpeciesPinned(int speciesId) {
        ensureLoaded();
        return pinnedSpecies.contains(speciesId);
    }

    public static void togglePinSpecies(int speciesId) {
        ensureLoaded();
        if (!pinnedSpecies.remove(speciesId)) {
            pinnedSpecies.add(speciesId);
        }
        save();
    }

    public static void resetAll() {
        ensureLoaded();
        totalEncounters = 0;
        phaseEncounters = 0;
        lastShinySpeciesId = 0;
        lastShinyName = "";
        lastShinyAtTotal = 0;
        lastShinyTime = "";
        speciesMap.clear();
        history.clear();
        summaryScroll = 0;
        historyScroll = 0;
        resetConfirmUntilMs = 0L;
        save();
    }

    public static void render(l l2, float fontScale, float viewportW, float viewportH, float pointerX, float pointerY) {
        ensureLoaded();
        pollActiveBattle();
        hitActions.clear();

        if (windowOpen) {
            renderTrackerWindow(l2, fontScale, viewportW, viewportH, pointerX, pointerY);
        } else {
            windowBounds = null;
            HudLayout.hide("tracker");
        }

        if (pinTotal || !pinnedSpecies.isEmpty()) {
            renderPinnedStrip(l2, fontScale, viewportW, viewportH);
        } else {
            pinStripBounds = null;
            HudLayout.hide("tracker-pin");
        }

        if (textMenuOpen) {
            renderTextMenu(l2, fontScale, viewportW, viewportH, pointerX, pointerY);
        } else {
            textMenuBounds = null;
            HudLayout.hide("text-menu");
        }
    }

    private static void renderTextMenu(l l2, float fontScale, float viewportW, float viewportH, float pointerX, float pointerY) {
        float tScale = HudLayout.getScale("text-menu");
        float baseScale = RangesKt.coerceIn(fontScale * 0.88f * tScale, 0.58f, 1.45f);
        float smallScale = baseScale * 0.86f;
        float pad = 13.0f * tScale;
        float rowH = 26.0f * tScale;
        float hdrH = 22.0f * tScale;
        float gap = 5.0f * tScale;

        float winW = RangesKt.coerceIn(272.0f * tScale, 210.0f, Math.max(220.0f, viewportW - 28.0f));
        float winH = pad * 2.0f + hdrH + gap + rowH * 4.0f + gap * 3.0f + 4.0f * tScale;
        float defX = Math.max(14.0f, viewportW - winW - 14.0f);
        float defY = Math.max(72.0f, viewportH * 0.5f - winH * 0.5f);
        com.monmmo.client.z.l.a rect = HudLayout.placeScalable("text-menu", new com.monmmo.client.z.l.a(defX, defY, winW, winH), viewportW, viewportH);
        textMenuBounds = rect;

        boolean hovered = pointerX >= 0.0f && rect.a(pointerX, pointerY);
        l2.a(PANEL_FILL, hovered ? PANEL_BORDER_ACTIVE : PANEL_BORDER, rect.a(), rect.b(), rect.c(), rect.d(), 11.0f, 1.25f);

        float ix = rect.a() + pad;
        float iw = rect.c() - pad * 2.0f;
        float curTop = rect.e() - pad;

        com.monmmo.client.z.l.a hdrR = new com.monmmo.client.z.l.a(ix, curTop - hdrH, iw, hdrH);
        l2.a(TEXT_BRIGHT, "INSTANT STRINGS", ix + 2.0f, dj.a.a(l2, hdrR, baseScale), baseScale);
        float closeS = 18.0f * tScale;
        drawPill(l2, new com.monmmo.client.z.l.a(ix + iw - closeS, curTop - hdrH + (hdrH - closeS) * 0.5f, closeS, closeS), "X", smallScale, pointerX, pointerY, false, false, ACT_TEXT_CLOSE, 0);
        curTop -= hdrH + gap;

        boolean dlgOn = HudLayout.isInstantDialogue();
        boolean batOn = HudLayout.isInstantBattleText();
        boolean autoOn = HudLayout.isAutoTalk();
        boolean allOn = dlgOn && batOn && autoOn;

        drawTextMenuRow(l2, ix, curTop - rowH, iw, rowH, "NPC Dialogue (Skip)", dlgOn, smallScale, pointerX, pointerY, ACT_TEXT_DIALOGUE);
        curTop -= rowH + gap;
        drawTextMenuRow(l2, ix, curTop - rowH, iw, rowH, "Battle (No Animations)", batOn, smallScale, pointerX, pointerY, ACT_TEXT_BATTLE);
        curTop -= rowH + gap;
        drawTextMenuRow(l2, ix, curTop - rowH, iw, rowH, "Auto Talk (Auto-Yes)", autoOn, smallScale, pointerX, pointerY, ACT_TEXT_AUTOTALK);
        curTop -= rowH + gap;
        drawPill(l2, new com.monmmo.client.z.l.a(ix, curTop - rowH, iw, rowH), allOn ? "Disable All" : "Enable All", smallScale, pointerX, pointerY, allOn, false, ACT_TEXT_ALL, 0);

        HudLayout.drawControls(l2, "text-menu");
    }

    private static void drawTextMenuRow(l l2, float x, float y, float w, float h, String label, boolean on, float textScale, float px, float py, int action) {
        com.monmmo.client.z.l.a r = new com.monmmo.client.z.l.a(x, y, w, h);
        l2.a(CARD_FILL, CARD_BORDER, x, y, w, h, 7.0f, 0.9f);
        l2.a(TEXT_BRIGHT, label, x + 8.0f, dj.a.a(l2, r, textScale), textScale);
        float btnW = Math.max(40.0f, l2.a("OFF", textScale) + 18.0f);
        com.monmmo.client.z.l.a btnR = new com.monmmo.client.z.l.a(x + w - btnW - 4.0f, y + 3.0f, btnW, h - 6.0f);
        drawPill(l2, btnR, on ? "ON" : "OFF", textScale, px, py, on, false, action, 0);
    }

    private static void renderTrackerWindow(l l2, float fontScale, float viewportW, float viewportH, float pointerX, float pointerY) {
        float tScale = HudLayout.getScale("tracker");
        float baseScale = RangesKt.coerceIn(fontScale * 0.90f * tScale, 0.58f, 1.55f);
        float smallScale = baseScale * 0.84f;
        float lineH = l2.a(baseScale);
        float pad = 10.0f * tScale;

        float winW = RangesKt.coerceIn(390.0f * tScale, 300.0f, Math.max(320.0f, viewportW - 28.0f));
        float winH = RangesKt.coerceIn(326.0f * tScale, 240.0f, Math.max(260.0f, viewportH - 48.0f));
        float defX = Math.max(14.0f, (viewportW - winW) * 0.5f);
        float defY = Math.max(60.0f, (viewportH - winH) * 0.5f);
        com.monmmo.client.z.l.a rect = HudLayout.placeScalable("tracker", new com.monmmo.client.z.l.a(defX, defY, winW, winH), viewportW, viewportH);
        windowBounds = rect;

        float x = rect.a();
        float y = rect.b();
        float w = rect.c();
        float h = rect.d();
        float top = rect.e();
        boolean hovered = pointerX >= 0.0f && rect.a(pointerX, pointerY);

        l2.a(PANEL_FILL, hovered ? PANEL_BORDER_ACTIVE : PANEL_BORDER, x, y, w, h, 12.0f, 1.3f);

        float innerX = x + pad;
        float innerW = w - pad * 2.0f;

        // Title bar
        float hdrH = Math.max(22.0f * tScale, lineH + 8.0f * tScale);
        float hdrY = top - pad - hdrH;
        com.monmmo.client.z.l.a hdrRect = new com.monmmo.client.z.l.a(innerX, hdrY, innerW, hdrH);
        l2.a(TEXT_BRIGHT, "Encounter Tracker", innerX + 2.0f, dj.a.a(l2, hdrRect, baseScale), baseScale);
        l2.a(CARD_BORDER, x + 1.0f, hdrY - 5.0f * tScale, w - 2.0f, 1.0f);

        float closeSize = 18.0f * tScale;
        com.monmmo.client.z.l.a closeRect = new com.monmmo.client.z.l.a(innerX + innerW - closeSize, hdrY + (hdrH - closeSize) * 0.5f, closeSize, closeSize);
        drawPill(l2, closeRect, "X", smallScale, pointerX, pointerY, false, false, ACT_CLOSE, 0);

        boolean confirmingReset = System.currentTimeMillis() < resetConfirmUntilMs;
        String resetLbl = confirmingReset ? "Confirm?" : "Reset";
        float resetW = l2.a(resetLbl, smallScale) + 12.0f * tScale;
        com.monmmo.client.z.l.a resetRect = new com.monmmo.client.z.l.a(closeRect.a() - 6.0f * tScale - resetW, closeRect.b(), resetW, closeSize);
        drawPill(l2, resetRect, resetLbl, smallScale, pointerX, pointerY, false, true, ACT_RESET, 0);

        // Tabs row: Summary | History
        float tabH = Math.max(20.0f * tScale, lineH + 6.0f * tScale);
        float tabY = hdrY - 14.0f * tScale - tabH;
        float sumW = l2.a("Summary", smallScale) + 18.0f * tScale;
        float histW = l2.a("History", smallScale) + 18.0f * tScale;
        com.monmmo.client.z.l.a sumRect = new com.monmmo.client.z.l.a(innerX, tabY, sumW, tabH);
        com.monmmo.client.z.l.a histRect = new com.monmmo.client.z.l.a(sumRect.f() + 5.0f * tScale, tabY, histW, tabH);
        drawPill(l2, sumRect, "Summary", smallScale, pointerX, pointerY, activeTab == 0, false, ACT_TAB_SUMMARY, 0);
        drawPill(l2, histRect, "History", smallScale, pointerX, pointerY, activeTab == 1, false, ACT_TAB_HISTORY, 0);

        float bodyTop = tabY - 6.0f * tScale;
        if (activeTab == 0) {
            renderSummaryBody(l2, innerX, y + pad, innerW, Math.max(40.0f, bodyTop - (y + pad)), tScale, baseScale, smallScale, pointerX, pointerY);
        } else {
            renderHistoryBody(l2, innerX, y + pad, innerW, Math.max(40.0f, bodyTop - (y + pad)), tScale, baseScale, smallScale, pointerX, pointerY);
        }

        HudLayout.drawControls(l2, "tracker");
    }

    private static void renderSummaryBody(l l2, float x, float y, float w, float h, float tScale, float baseScale, float smallScale, float pointerX, float pointerY) {
        // 2-row Stats Summary card
        float statsH = 52.0f * tScale;
        float statsY = y + h - statsH;
        l2.a(CARD_FILL, CARD_BORDER, x, statsY, w, statsH, 8.0f, 1.0f);

        float rowH = 22.0f * tScale;
        float r1Y = statsY + statsH - 4.0f * tScale - rowH;
        float r2Y = statsY + 4.0f * tScale;
        float lx = x + 8.0f * tScale;

        // Row 1: Encounters: [val]   [✓] Total   [Last Shiny / Phase]
        com.monmmo.client.z.l.a encLblR = new com.monmmo.client.z.l.a(lx, r1Y, 80.0f * tScale, rowH);
        l2.a(TEXT_MUTED, "Encounters:", lx, dj.a.a(l2, encLblR, smallScale), smallScale);
        String encNum = formatNum(totalEncounters);
        float encBoxW = Math.max(54.0f * tScale, l2.a(encNum, smallScale) + 12.0f * tScale);
        float encBoxX = lx + l2.a("Encounters:", smallScale) + 6.0f * tScale;
        com.monmmo.client.z.l.a encBox = new com.monmmo.client.z.l.a(encBoxX, r1Y + 2.0f * tScale, encBoxW, rowH - 4.0f * tScale);
        l2.a(TOTAL_FILL, GOLD, encBox.a(), encBox.b(), encBox.c(), encBox.d(), 5.0f, 0.9f);
        l2.c(GOLD, encNum, encBox.a() + encBox.c() * 0.5f, dj.a.a(l2, encBox, smallScale), smallScale);

        String totText = (pinTotal ? "[v] " : "[ ] ") + "Total";
        float totW = l2.a(totText, smallScale) + 10.0f * tScale;
        com.monmmo.client.z.l.a totRect = new com.monmmo.client.z.l.a(encBox.f() + 8.0f * tScale, r1Y + 2.0f * tScale, totW, rowH - 4.0f * tScale);
        drawPill(l2, totRect, totText, smallScale, pointerX, pointerY, pinTotal, false, ACT_TOGGLE_PIN_TOTAL, 0);

        String modeText = statModePhase ? "Phase Stats v" : "Last Shiny v";
        float modeW = Math.max(88.0f * tScale, l2.a(modeText, smallScale) + 14.0f * tScale);
        com.monmmo.client.z.l.a modeRect = new com.monmmo.client.z.l.a(x + w - 8.0f * tScale - modeW, r1Y + 2.0f * tScale, modeW, rowH - 4.0f * tScale);
        drawPill(l2, modeRect, modeText, smallScale, pointerX, pointerY, false, false, ACT_TOGGLE_STAT_MODE, 0);

        // Row 2: Wild Shiny Rate: [1 / 8192]   [Last Shiny / Phase readout]
        com.monmmo.client.z.l.a rateLblR = new com.monmmo.client.z.l.a(lx, r2Y, 96.0f * tScale, rowH);
        l2.a(TEXT_MUTED, "Wild Shiny Rate:", lx, dj.a.a(l2, rateLblR, smallScale), smallScale);
        String rateStr = "1 / " + shinyRate;
        float rateW = Math.max(66.0f * tScale, l2.a(rateStr, smallScale) + 12.0f * tScale);
        float rateX = lx + l2.a("Wild Shiny Rate:", smallScale) + 6.0f * tScale;
        com.monmmo.client.z.l.a rateRect = new com.monmmo.client.z.l.a(rateX, r2Y + 2.0f * tScale, rateW, rowH - 4.0f * tScale);
        drawPill(l2, rateRect, rateStr, smallScale, pointerX, pointerY, false, false, ACT_CYCLE_RATE, 0);

        float infoX = rateRect.f() + 8.0f * tScale;
        float infoW = Math.max(40.0f, x + w - 8.0f * tScale - infoX);
        com.monmmo.client.z.l.a infoBox = new com.monmmo.client.z.l.a(infoX, r2Y + 2.0f * tScale, infoW, rowH - 4.0f * tScale);
        l2.a(lastShinySpeciesId > 0 && !statModePhase ? SHINY_FILL : PANEL_FILL, lastShinySpeciesId > 0 && !statModePhase ? SHINY_COL : CARD_BORDER, infoBox.a(), infoBox.b(), infoBox.c(), infoBox.d(), 5.0f, 0.9f);
        String infoText;
        Color infoCol = TEXT_MUTED;
        if (statModePhase) {
            double pct = (1.0 - Math.pow(1.0 - 1.0 / (double)shinyRate, (double)phaseEncounters)) * 100.0;
            infoText = String.format(Locale.US, "Phase: %s (%.1f%%)", formatNum(phaseEncounters), pct);
            infoCol = TEXT_BRIGHT;
        } else if (lastShinySpeciesId > 0) {
            infoText = lastShinyName + " @" + formatNum(lastShinyAtTotal);
            infoCol = SHINY_COL;
        } else {
            infoText = "No shiny yet";
        }
        String clippedInfo = l2.a(infoText, infoW - 8.0f * tScale, smallScale * 0.92f);
        l2.c(infoCol, clippedInfo, infoBox.a() + infoBox.c() * 0.5f, dj.a.a(l2, infoBox, smallScale * 0.92f), smallScale * 0.92f);

        // Table Header
        float tblTop = statsY - 6.0f * tScale;
        float tblHdrH = 22.0f * tScale;
        float tblHdrY = tblTop - tblHdrH;
        float pinColW = 54.0f * tScale;
        float countColW = 104.0f * tScale;
        float nameColW = Math.max(80.0f, w - pinColW - countColW - 8.0f * tScale);

        String nameHdr = "Pokemon" + (sortMode == 0 ? " ^" : (sortMode == 3 ? " v" : ""));
        String cntHdr = "Encounters" + (sortMode == 1 ? " v" : (sortMode == 2 ? " ^" : ""));
        drawPill(l2, new com.monmmo.client.z.l.a(x, tblHdrY, nameColW, tblHdrH), nameHdr, smallScale, pointerX, pointerY, sortMode == 0 || sortMode == 3, false, ACT_SORT_NAME, 0);
        drawPill(l2, new com.monmmo.client.z.l.a(x + nameColW + 4.0f * tScale, tblHdrY, countColW, tblHdrH), cntHdr, smallScale, pointerX, pointerY, sortMode == 1 || sortMode == 2, false, ACT_SORT_COUNT, 0);
        com.monmmo.client.z.l.a pinHdrR = new com.monmmo.client.z.l.a(x + w - pinColW, tblHdrY, pinColW, tblHdrH);
        l2.a(CARD_FILL, CARD_BORDER, pinHdrR.a(), pinHdrR.b(), pinHdrR.c(), pinHdrR.d(), 6.0f, 1.0f);
        l2.c(TEXT_BRIGHT, "Pin", pinHdrR.a() + pinHdrR.c() * 0.5f, dj.a.a(l2, pinHdrR, smallScale), smallScale);

        // Table Rows
        float listTop = tblHdrY - 4.0f * tScale;
        float listH = Math.max(24.0f, listTop - y);
        float rowItemH = 25.0f * tScale;
        float rowGap = 3.0f * tScale;
        int visRows = Math.max(1, (int)((listH + rowGap) / (rowItemH + rowGap)));

        List<SpeciesStat> sorted = sortedSpecies();
        if (sorted.isEmpty()) {
            maxScroll = 0;
            summaryScroll = 0;
            com.monmmo.client.z.l.a emptyR = new com.monmmo.client.z.l.a(x, y, w, listH);
            l2.a(CARD_FILL, CARD_BORDER, emptyR.a(), emptyR.b(), emptyR.c(), emptyR.d(), 8.0f, 0.9f);
            l2.c(TEXT_MUTED, "No wild encounters recorded yet", x + w * 0.5f, dj.a.a(l2, emptyR, smallScale), smallScale);
            return;
        }

        maxScroll = Math.max(0, sorted.size() - visRows);
        summaryScroll = RangesKt.coerceIn(summaryScroll, 0, maxScroll);
        m tables = MinimapWidget.getAssetTables();

        for (int i = 0; i < visRows; i++) {
            int idx = summaryScroll + i;
            if (idx >= sorted.size()) {
                break;
            }
            SpeciesStat st = sorted.get(idx);
            float ry = listTop - (float)(i + 1) * rowItemH - (float)i * rowGap;
            com.monmmo.client.z.l.a rowR = new com.monmmo.client.z.l.a(x, ry, w, rowItemH);
            l2.a((i % 2 == 0) ? CARD_FILL : ROW_ALT, CARD_BORDER, rowR.a(), rowR.b(), rowR.c(), rowR.d(), 6.0f, 0.85f);

            float iconS = 20.0f * tScale;
            drawPokemonIcon(l2, tables, st.speciesId, false, x + 6.0f * tScale, ry + (rowItemH - iconS) * 0.5f, iconS);
            float nX = x + 6.0f * tScale + iconS + 6.0f * tScale;
            float nMaxW = Math.max(30.0f, nameColW - iconS - 16.0f * tScale);
            l2.a(TEXT_BRIGHT, l2.a(st.name, nMaxW, baseScale * 0.92f), nX, dj.a.a(l2, rowR, baseScale * 0.92f), baseScale * 0.92f);

            com.monmmo.client.z.l.a cntBox = new com.monmmo.client.z.l.a(x + nameColW + 4.0f * tScale, ry, countColW, rowItemH);
            l2.c(GOLD, formatNum(st.count), cntBox.a() + cntBox.c() * 0.5f, dj.a.a(l2, cntBox, baseScale * 0.92f), baseScale * 0.92f);

            boolean pinned = pinnedSpecies.contains(st.speciesId);
            com.monmmo.client.z.l.a pinBtnR = new com.monmmo.client.z.l.a(x + w - pinColW + 2.0f * tScale, ry + 2.5f * tScale, pinColW - 4.0f * tScale, rowItemH - 5.0f * tScale);
            drawPill(l2, pinBtnR, pinned ? "Unpin" : "Pin", smallScale * 0.94f, pointerX, pointerY, pinned, false, ACT_PIN_SPECIES, st.speciesId);
        }
    }

    private static void renderHistoryBody(l l2, float x, float y, float w, float h, float tScale, float baseScale, float smallScale, float pointerX, float pointerY) {
        float topBarH = 22.0f * tScale;
        float topBarY = y + h - topBarH;
        String filterText = historyShiniesOnly ? "Filter: Shinies Only" : "Filter: All Wild";
        float filterW = l2.a(filterText, smallScale) + 16.0f * tScale;
        drawPill(l2, new com.monmmo.client.z.l.a(x, topBarY, filterW, topBarH), filterText, smallScale, pointerX, pointerY, historyShiniesOnly, false, ACT_HISTORY_FILTER, 0);

        List<HistoryEntry> filtered = new ArrayList<HistoryEntry>(history.size());
        for (HistoryEntry e : history) {
            if (!historyShiniesOnly || e.shiny) {
                filtered.add(e);
            }
        }
        com.monmmo.client.z.l.a countR = new com.monmmo.client.z.l.a(x, topBarY, w, topBarH);
        l2.b(TEXT_MUTED, filtered.size() + " logged", x + w - 2.0f * tScale, dj.a.a(l2, countR, smallScale), smallScale);

        float listTop = topBarY - 6.0f * tScale;
        float listH = Math.max(24.0f, listTop - y);
        float rowH = 24.0f * tScale;
        float gap = 3.0f * tScale;
        int visRows = Math.max(1, (int)((listH + gap) / (rowH + gap)));

        if (filtered.isEmpty()) {
            maxScroll = 0;
            historyScroll = 0;
            com.monmmo.client.z.l.a emptyR = new com.monmmo.client.z.l.a(x, y, w, listH);
            l2.a(CARD_FILL, CARD_BORDER, emptyR.a(), emptyR.b(), emptyR.c(), emptyR.d(), 8.0f, 0.9f);
            l2.c(TEXT_MUTED, historyShiniesOnly ? "No shinies in history yet" : "No wild encounters logged yet", x + w * 0.5f, dj.a.a(l2, emptyR, smallScale), smallScale);
            return;
        }

        maxScroll = Math.max(0, filtered.size() - visRows);
        historyScroll = RangesKt.coerceIn(historyScroll, 0, maxScroll);
        m tables = MinimapWidget.getAssetTables();

        for (int i = 0; i < visRows; i++) {
            int idx = historyScroll + i;
            if (idx >= filtered.size()) {
                break;
            }
            HistoryEntry e = filtered.get(idx);
            float ry = listTop - (float)(i + 1) * rowH - (float)i * gap;
            com.monmmo.client.z.l.a rowR = new com.monmmo.client.z.l.a(x, ry, w, rowH);
            l2.a((i % 2 == 0) ? CARD_FILL : ROW_ALT, e.shiny ? ACCENT_BORDER : CARD_BORDER, rowR.a(), rowR.b(), rowR.c(), rowR.d(), 6.0f, e.shiny ? 1.1f : 0.85f);

            float iconS = 19.0f * tScale;
            drawPokemonIcon(l2, tables, e.speciesId, e.shiny, x + 6.0f * tScale, ry + (rowH - iconS) * 0.5f, iconS);

            float txtY = dj.a.a(l2, rowR, smallScale);
            String label = (e.shiny ? "* " : "") + e.name + " Lv." + e.level;
            float rightTimeW = l2.a(e.timeStr, smallScale) + 10.0f * tScale;
            float leftX = x + 6.0f * tScale + iconS + 6.0f * tScale;
            float midMaxW = Math.max(40.0f, x + w - rightTimeW - leftX - 8.0f * tScale);
            l2.a(e.shiny ? SHINY_COL : TEXT_BRIGHT, l2.a(label, midMaxW * 0.56f, smallScale), leftX, txtY, smallScale);
            float mapX = leftX + midMaxW * 0.58f;
            l2.a(TEXT_MUTED, l2.a(e.mapName, midMaxW * 0.42f, smallScale), mapX, txtY, smallScale);
            l2.b(TEXT_MUTED, e.timeStr, x + w - 6.0f * tScale, txtY, smallScale);
        }
    }

    private static void renderPinnedStrip(l l2, float fontScale, float viewportW, float viewportH) {
        float pScale = HudLayout.getScale("tracker-pin");
        float txtScale = RangesKt.coerceIn(fontScale * 0.82f * pScale, 0.56f, 1.35f);
        float rowH = 22.0f * pScale;
        float pad = 7.0f * pScale;
        float gap = 3.0f * pScale;

        int rowCount = (pinTotal ? 1 : 0) + pinnedSpecies.size();
        if (rowCount <= 0) {
            return;
        }
        float maxRowW = 112.0f * pScale;
        if (pinTotal) {
            maxRowW = Math.max(maxRowW, l2.a("Total: " + formatNum(totalEncounters), txtScale) + 16.0f * pScale);
        }
        m tables = MinimapWidget.getAssetTables();
        for (Integer spId : pinnedSpecies) {
            SpeciesStat st = speciesMap.get(spId);
            String nm = st != null ? st.name : (tables != null ? tables.b(spId) : ("#" + spId));
            if (nm == null || nm.isEmpty()) {
                nm = "#" + spId;
            }
            int cnt = st != null ? st.count : 0;
            maxRowW = Math.max(maxRowW, 24.0f * pScale + l2.a(nm + ": " + formatNum(cnt), txtScale) + 16.0f * pScale);
        }
        float stripW = Math.min(240.0f * pScale, maxRowW + pad * 2.0f);
        float stripH = pad * 2.0f + (float)rowCount * rowH + (float)Math.max(0, rowCount - 1) * gap;
        com.monmmo.client.z.l.a rect = HudLayout.placeScalable("tracker-pin", new com.monmmo.client.z.l.a(14.0f, Math.max(120.0f, viewportH - 180.0f - stripH), stripW, stripH), viewportW, viewportH);
        pinStripBounds = rect;

        l2.a(PANEL_FILL, PANEL_BORDER, rect.a(), rect.b(), rect.c(), rect.d(), 10.0f, 1.1f);
        float curTop = rect.e() - pad;
        if (pinTotal) {
            float ry = curTop - rowH;
            com.monmmo.client.z.l.a r = new com.monmmo.client.z.l.a(rect.a() + pad, ry, rect.c() - pad * 2.0f, rowH);
            float ty = dj.a.a(l2, r, txtScale);
            l2.a(TEXT_MUTED, "Total:", r.a() + 2.0f * pScale, ty, txtScale);
            l2.b(GOLD, formatNum(totalEncounters), r.f() - 2.0f * pScale, ty, txtScale);
            curTop = ry - gap;
        }
        float iconS = 17.0f * pScale;
        for (Integer spId : pinnedSpecies) {
            SpeciesStat st = speciesMap.get(spId);
            String nm = st != null ? st.name : (tables != null ? tables.b(spId) : ("#" + spId));
            if (nm == null || nm.isEmpty()) {
                nm = "#" + spId;
            }
            int cnt = st != null ? st.count : 0;
            float ry = curTop - rowH;
            com.monmmo.client.z.l.a r = new com.monmmo.client.z.l.a(rect.a() + pad, ry, rect.c() - pad * 2.0f, rowH);
            drawPokemonIcon(l2, tables, spId, false, r.a(), ry + (rowH - iconS) * 0.5f, iconS);
            float ty = dj.a.a(l2, r, txtScale);
            String cntStr = formatNum(cnt);
            float cntW = l2.a(cntStr, txtScale) + 6.0f * pScale;
            float nmMaxW = Math.max(24.0f, r.c() - iconS - cntW - 6.0f * pScale);
            l2.a(TEXT_BRIGHT, l2.a(nm, nmMaxW, txtScale), r.a() + iconS + 5.0f * pScale, ty, txtScale);
            l2.b(GOLD, cntStr, r.f() - 2.0f * pScale, ty, txtScale);
            curTop = ry - gap;
        }
        HudLayout.drawControls(l2, "tracker-pin");
    }

    private static void drawPill(l l2, com.monmmo.client.z.l.a r, String text, float textScale, float pointerX, float pointerY, boolean active, boolean danger, int action, int arg) {
        boolean hover = pointerX >= 0.0f && r.a(pointerX, pointerY);
        Color fill = danger ? DANGER_FILL : (active || hover ? ACCENT_FILL : CARD_FILL);
        Color border = danger ? DANGER_BORDER : (active || hover ? ACCENT_BORDER : CARD_BORDER);
        l2.a(fill, border, r.a(), r.b(), r.c(), r.d(), 6.0f, 1.0f);
        l2.c(active || hover || danger ? TEXT_BRIGHT : TEXT_MUTED, text, r.a() + r.c() * 0.5f, dj.a.a(l2, r, textScale), textScale);
        hitActions.add(new HitAction(r, action, arg));
    }

    private static void drawPokemonIcon(l l2, m tables, int speciesId, boolean shiny, float x, float y, float size) {
        Texture tex = tables != null ? tables.a(speciesId, shiny) : null;
        if (tex != null) {
            TextureRegion reg = iconRegions.get(tex);
            if (reg == null) {
                reg = new TextureRegion(tex);
                iconRegions.put(tex, reg);
            }
            l2.a(reg, x, y, size, size);
        } else {
            l2.c(CARD_BORDER, x + size * 0.5f, y + size * 0.5f, Math.max(3.0f, size * 0.25f));
        }
    }

    public static boolean handleTouchDown(float uiX, float uiY, int button) {
        com.monmmo.client.z.l.a bt = battleToggleBounds;
        if (bt != null && isBattleActive() && bt.a(uiX, uiY)) {
            if (button == 0) {
                battleHudExpanded = !battleHudExpanded;
            }
            return true;
        }
        com.monmmo.client.z.l.a tm = textMenuBounds;
        if (tm != null && tm.a(uiX, uiY)) {
            if (button != 0) {
                return true;
            }
            for (int i = hitActions.size() - 1; i >= 0; i--) {
                HitAction h = hitActions.get(i);
                if (h.rect.a(uiX, uiY)) {
                    executeAction(h.action, h.arg);
                    return true;
                }
            }
            return true;
        }
        com.monmmo.client.z.l.a win = windowBounds;
        if (win != null && win.a(uiX, uiY)) {
            if (button != 0) {
                return true;
            }
            for (int i = hitActions.size() - 1; i >= 0; i--) {
                HitAction h = hitActions.get(i);
                if (h.rect.a(uiX, uiY)) {
                    executeAction(h.action, h.arg);
                    return true;
                }
            }
            return true;
        }
        com.monmmo.client.z.l.a strip = pinStripBounds;
        if (strip != null && strip.a(uiX, uiY)) {
            if (button == 0) {
                toggleWindow();
            }
            return true;
        }
        return false;
    }

    public static boolean handleScrolled(float uiX, float uiY, float amountY) {
        com.monmmo.client.z.l.a win = windowBounds;
        if (win == null || !win.a(uiX, uiY)) {
            return false;
        }
        int step = amountY > 0.0f ? 1 : (amountY < 0.0f ? -1 : 0);
        if (step != 0) {
            if (activeTab == 0) {
                summaryScroll = RangesKt.coerceIn(summaryScroll + step, 0, maxScroll);
            } else {
                historyScroll = RangesKt.coerceIn(historyScroll + step, 0, maxScroll);
            }
        }
        return true;
    }

    private static void executeAction(int action, int arg) {
        switch (action) {
            case ACT_CLOSE:
                setWindowOpen(false);
                break;
            case ACT_TAB_SUMMARY:
                activeTab = 0;
                break;
            case ACT_TAB_HISTORY:
                activeTab = 1;
                break;
            case ACT_TOGGLE_PIN_TOTAL:
                pinTotal = !pinTotal;
                save();
                break;
            case ACT_TOGGLE_STAT_MODE:
                statModePhase = !statModePhase;
                save();
                break;
            case ACT_CYCLE_RATE:
                int nextIdx = 0;
                for (int i = 0; i < SHINY_RATES.length; i++) {
                    if (SHINY_RATES[i] == shinyRate) {
                        nextIdx = (i + 1) % SHINY_RATES.length;
                        break;
                    }
                }
                shinyRate = SHINY_RATES[nextIdx];
                save();
                break;
            case ACT_SORT_NAME:
                sortMode = (sortMode == 0) ? 3 : 0;
                summaryScroll = 0;
                break;
            case ACT_SORT_COUNT:
                sortMode = (sortMode == 1) ? 2 : 1;
                summaryScroll = 0;
                break;
            case ACT_PIN_SPECIES:
                togglePinSpecies(arg);
                break;
            case ACT_RESET:
                long now = System.currentTimeMillis();
                if (now < resetConfirmUntilMs) {
                    resetAll();
                } else {
                    resetConfirmUntilMs = now + 3500L;
                }
                break;
            case ACT_HISTORY_FILTER:
                historyShiniesOnly = !historyShiniesOnly;
                historyScroll = 0;
                break;
            case ACT_TEXT_CLOSE:
                textMenuOpen = false;
                HudLayout.hide("text-menu");
                textMenuBounds = null;
                break;
            case ACT_TEXT_DIALOGUE:
                HudLayout.setInstantDialogue(!HudLayout.isInstantDialogue());
                break;
            case ACT_TEXT_BATTLE:
                HudLayout.setInstantBattleText(!HudLayout.isInstantBattleText());
                break;
            case ACT_TEXT_AUTOTALK:
                HudLayout.setAutoTalk(!HudLayout.isAutoTalk());
                break;
            case ACT_TEXT_ALL:
                boolean targetState = !(HudLayout.isInstantDialogue() && HudLayout.isInstantBattleText() && HudLayout.isAutoTalk());
                HudLayout.setInstantStrings(targetState);
                HudLayout.setAutoTalk(targetState);
                break;
            default:
                break;
        }
    }

    private static List<SpeciesStat> sortedSpecies() {
        List<SpeciesStat> list = new ArrayList<SpeciesStat>(speciesMap.values());
        Collections.sort(list, new Comparator<SpeciesStat>() {
            @Override
            public int compare(SpeciesStat a, SpeciesStat b) {
                switch (sortMode) {
                    case 0:
                        return a.name.compareToIgnoreCase(b.name);
                    case 3:
                        return b.name.compareToIgnoreCase(a.name);
                    case 2:
                        return Integer.compare(a.count, b.count);
                    case 1:
                    default:
                        return Integer.compare(b.count, a.count);
                }
            }
        });
        return list;
    }

    private static String formatNum(int n) {
        return NumberFormat.getIntegerInstance(Locale.US).format(n);
    }

    private static void ensureLoaded() {
        if (loaded) {
            return;
        }
        loaded = true;
        if (Gdx.app == null) {
            return;
        }
        try {
            prefs = Gdx.app.getPreferences(PREF_NAME);
            totalEncounters = Math.max(0, prefs.getInteger("total", 0));
            phaseEncounters = Math.max(0, prefs.getInteger("phase", 0));
            shinyRate = prefs.getInteger("rate", 8192);
            if (shinyRate <= 0) {
                shinyRate = 8192;
            }
            pinTotal = prefs.getBoolean("pinTotal", true);
            statModePhase = prefs.getBoolean("statPhase", false);
            lastShinySpeciesId = prefs.getInteger("lastShinyId", 0);
            lastShinyName = prefs.getString("lastShinyName", "");
            lastShinyAtTotal = prefs.getInteger("lastShinyAt", 0);
            lastShinyTime = prefs.getString("lastShinyTime", "");

            String pinsRaw = prefs.getString("pins", "");
            if (!pinsRaw.isEmpty()) {
                for (String p : pinsRaw.split(",")) {
                    try {
                        int id = Integer.parseInt(p.trim());
                        if (id > 0) {
                            pinnedSpecies.add(id);
                        }
                    } catch (Throwable ignored) {
                    }
                }
            }

            m tables = MinimapWidget.getAssetTables();
            String spRaw = prefs.getString("species", "");
            if (!spRaw.isEmpty()) {
                for (String entry : spRaw.split(",")) {
                    String[] kv = entry.split(":", 2);
                    if (kv.length != 2) {
                        continue;
                    }
                    try {
                        int id = Integer.parseInt(kv[0].trim());
                        int cnt = Integer.parseInt(kv[1].trim());
                        if (id > 0 && cnt > 0) {
                            String nm = tables != null ? tables.b(id) : null;
                            if (nm == null || nm.isEmpty()) {
                                nm = "Pokemon #" + id;
                            }
                            speciesMap.put(id, new SpeciesStat(id, nm, cnt));
                        }
                    } catch (Throwable ignored) {
                    }
                }
            }

            String histRaw = prefs.getString("history", "");
            if (!histRaw.isEmpty()) {
                for (String row : histRaw.split("\n")) {
                    String[] parts = row.split("\\|", -1);
                    if (parts.length < 5) {
                        continue;
                    }
                    try {
                        int id = Integer.parseInt(parts[0].trim());
                        int lv = Integer.parseInt(parts[1].trim());
                        boolean sh = "1".equals(parts[2].trim());
                        String mp = parts[3];
                        String tm = parts[4];
                        String nm = tables != null ? tables.b(id) : null;
                        if (nm == null || nm.isEmpty()) {
                            nm = "Pokemon #" + id;
                        }
                        history.add(new HistoryEntry(id, nm, lv, sh, mp, tm));
                    } catch (Throwable ignored) {
                    }
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static void save() {
        if (prefs == null) {
            if (Gdx.app == null) {
                return;
            }
            try {
                prefs = Gdx.app.getPreferences(PREF_NAME);
            } catch (Throwable ignored) {
                return;
            }
        }
        try {
            prefs.putInteger("total", totalEncounters);
            prefs.putInteger("phase", phaseEncounters);
            prefs.putInteger("rate", shinyRate);
            prefs.putBoolean("pinTotal", pinTotal);
            prefs.putBoolean("statPhase", statModePhase);
            prefs.putInteger("lastShinyId", lastShinySpeciesId);
            prefs.putString("lastShinyName", lastShinyName);
            prefs.putInteger("lastShinyAt", lastShinyAtTotal);
            prefs.putString("lastShinyTime", lastShinyTime);

            StringBuilder pinsSb = new StringBuilder();
            for (Integer id : pinnedSpecies) {
                if (pinsSb.length() > 0) pinsSb.append(',');
                pinsSb.append(id);
            }
            prefs.putString("pins", pinsSb.toString());

            StringBuilder spSb = new StringBuilder();
            for (SpeciesStat st : speciesMap.values()) {
                if (spSb.length() > 0) spSb.append(',');
                spSb.append(st.speciesId).append(':').append(st.count);
            }
            prefs.putString("species", spSb.toString());

            StringBuilder histSb = new StringBuilder();
            int limit = Math.min(MAX_HISTORY, history.size());
            for (int i = 0; i < limit; i++) {
                HistoryEntry e = history.get(i);
                if (histSb.length() > 0) histSb.append('\n');
                histSb.append(e.speciesId).append('|')
                      .append(e.level).append('|')
                      .append(e.shiny ? '1' : '0').append('|')
                      .append(e.mapName.replace('|', ' ').replace('\n', ' ')).append('|')
                      .append(e.timeStr);
            }
            prefs.putString("history", histSb.toString());
            prefs.flush();
        } catch (Throwable ignored) {
        }
    }
}
