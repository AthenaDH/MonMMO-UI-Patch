package com.monmmo.client.z.g;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.client.ab.dp;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.ranges.RangesKt;

/**
 * Renders a resizable Dark Glass top-right minimap and live map-encounter drawer
 * backed by the exported MonMap dataset (maps.tsv, facilities.tsv, encounters.tsv, minimaps/*.png).
 */
public final class MinimapWidget {
    private static final int MAX_CACHED_TEXTURES = 16;
    private static final float MAX_WHOLE_MAP_TILES = 96.0f;
    private static final float CROP_WINDOW_TILES_W = 52.0f;
    private static final float CROP_WINDOW_TILES_H = 34.0f;
    private static final float EDGE_HIT = 8.0f;
    private static final float CORNER_HIT = 16.0f;

    private static final Color CARD_FILL = new Color(0.082f, 0.098f, 0.180f, 0.90f);
    private static final Color CARD_BORDER = new Color(0.475f, 0.498f, 0.627f, 0.85f);
    private static final Color CARD_BORDER_ACTIVE = new Color(0.741f, 0.604f, 1.000f, 1.0f);
    private static final Color VIEW_FILL = new Color(0.047f, 0.063f, 0.133f, 0.96f);
    private static final Color VIEW_BORDER = new Color(0.320f, 0.355f, 0.510f, 0.70f);
    private static final Color CHIP_FILL = new Color(0.118f, 0.141f, 0.255f, 0.88f);
    private static final Color CHIP_BORDER = new Color(0.360f, 0.400f, 0.560f, 0.65f);
    private static final Color BADGE_FILL = new Color(0.165f, 0.195f, 0.345f, 0.94f);
    private static final Color BADGE_BORDER = new Color(0.620f, 0.560f, 0.880f, 0.88f);
    private static final Color ACCENT_TEXT = new Color(0.741f, 0.604f, 1.000f, 1.0f);
    private static final Color TITLE_TEXT = new Color(0.950f, 0.960f, 1.000f, 1.0f);
    private static final Color MUTED_TEXT = new Color(0.680f, 0.720f, 0.840f, 1.0f);
    private static final Color GRASS_BADGE_TEXT = new Color(0.424f, 0.933f, 0.655f, 1.0f);
    private static final Color SURF_BADGE_TEXT = new Color(0.478f, 0.659f, 1.000f, 1.0f);
    private static final Color PLAYER_DARK = new Color(0.050f, 0.060f, 0.120f, 0.95f);
    private static final Color PLAYER_RING = Color.WHITE;
    private static final Color PLAYER_CORE = new Color(0.424f, 0.933f, 0.667f, 1.0f);
    private static final Color OTHER_PLAYER = new Color(0.960f, 0.220f, 0.260f, 0.98f);
    private static final Color POKEBALL_RED = new Color(0.920f, 0.220f, 0.240f, 1.0f);
    private static final Color PLAYER_HEAD_SKIN = new Color(0.960f, 0.800f, 0.640f, 1.0f);
    private static final Color PLAYER_HEAD_CAP = new Color(0.320f, 0.680f, 1.000f, 1.0f);
    private static final Color TRAINER_PIN = new Color(1.000f, 0.680f, 0.160f, 0.98f);
    private static final Color TRAINER_CORE = new Color(1.000f, 0.930f, 0.620f, 1.0f);
    private static final Color TRAINER_SIGHT = new Color(1.000f, 0.680f, 0.180f, 0.34f);
    private static final Color CUT_TREE_PIN = new Color(0.235f, 0.720f, 0.345f, 1.0f);
    private static final Color CUT_TREE_LIGHT = new Color(0.570f, 0.900f, 0.425f, 1.0f);
    private static final Color ABILITY_TEXT = new Color(0.980f, 0.855f, 0.440f, 1.0f);
    private static final Color PIN_CENTER = new Color(0.973f, 0.318f, 0.286f, 0.95f);
    private static final Color PIN_MART = new Color(0.345f, 0.651f, 1.000f, 0.95f);
    private static final Color PIN_GYM = new Color(0.937f, 0.769f, 0.384f, 0.95f);
    private static final Color GRIP_IDLE = new Color(0.580f, 0.620f, 0.780f, 0.65f);
    private static final Color GRIP_ACTIVE = new Color(0.840f, 0.740f, 1.000f, 1.0f);

    private static volatile boolean minimapHidden = false;
    private static volatile com.monmmo.client.z.l.a activeBounds;
    private static volatile com.monmmo.client.z.l.a minimapCardBounds;
    private static volatile com.monmmo.client.z.l.a togglePillBounds;
    private static volatile com.monmmo.client.z.l.a trackerPillBounds;
    private static volatile com.monmmo.client.z.l.a textPillBounds;
    private static volatile com.monmmo.client.z.l.a encountersCardBounds;
    private static volatile float lastViewportW = 1280.0f;
    private static volatile float lastViewportH = 720.0f;
    private static volatile float lastChromeH = 70.0f;

    // Persistent interactive resize & drawer state
    private static volatile float customCardW = -1.0f;
    private static volatile float customCanvasH = -1.0f;
    private static volatile float encCustomW = -1.0f;
    private static volatile float encCustomH = -1.0f;
    private static volatile boolean sizesLoaded = false;
    private static volatile boolean encountersExpanded = true;
    private static volatile int encounterScrollRow = 0;
    private static volatile int encounterMaxScroll = 0;
    private static volatile String lastEncounterMapKey = "";
    private static volatile int dragMask = 0; // bit 1: left edge, bit 2: bottom edge, bit 4: right edge
    private static volatile float dragStartX = 0.0f;
    private static volatile float dragStartY = 0.0f;
    private static volatile float dragStartW = 0.0f;
    private static volatile float dragStartH = 0.0f;
    private static volatile float dragStartRight = 0.0f;
    private static volatile float dragStartTop = 0.0f;
    private static volatile int hoverMask = 0;
    private static volatile int encDragMask = 0;
    private static volatile float encDragStartX = 0.0f;
    private static volatile float encDragStartY = 0.0f;
    private static volatile float encDragStartW = 0.0f;
    private static volatile float encDragStartH = 0.0f;
    private static volatile float encDragStartRight = 0.0f;
    private static volatile float encDragStartTop = 0.0f;
    private static volatile int encHoverMask = 0;

    private static volatile m assetTables;
    private static volatile boolean aaFieldLookedUp;
    private static volatile Field aaBkField;
    private static volatile boolean liveFieldsLookedUp;
    private static volatile Field aaLocalIdField;
    private static volatile Field aaBankField;
    private static volatile Field aaMapField;
    private static volatile java.lang.reflect.Method aaBankMethod;
    private static volatile java.lang.reflect.Method aaMapMethod;
    private static volatile Field aaEntitiesField;
    private static volatile Field aaTrainersField;
    private static volatile Class<?> entityMethodsClass;
    private static volatile java.lang.reflect.Method entMatchMapMethod;
    private static volatile java.lang.reflect.Method entPosXMethod;
    private static volatile java.lang.reflect.Method entPosYMethod;
    private static volatile java.lang.reflect.Method entFacingMethod;
    private static volatile java.lang.reflect.Method entNameMethod;
    private static volatile java.lang.reflect.Method entSpriteSheetMethod;
    private static volatile java.lang.reflect.Method entSpriteIdMethod;
    private static volatile java.lang.reflect.Method entObjectIdMethod;
    private static volatile java.lang.reflect.Method entSignMethod;
    private static volatile Class<?> trainerMethodsClass;
    private static volatile java.lang.reflect.Method trainerRangeMethod;
    private static volatile Preferences trainerMarkerPreferences;
    private static final Set<String> knownTrainerKeys = new HashSet<String>();

    private boolean catalogLoaded;
    private final Map<String, MapMeta> maps = new HashMap<String, MapMeta>();
    private final Map<String, List<FacilityPin>> facilities = new HashMap<String, List<FacilityPin>>();
    private final Map<String, List<EncounterEntry>> encounters = new HashMap<String, List<EncounterEntry>>();
    private final Map<String, Texture> textureCache = new LinkedHashMap<String, Texture>(16, 0.75f, true);
    private final Map<String, Boolean> missingAssets = new HashMap<String, Boolean>();
    private final List<LiveMarker> liveTrainers = new ArrayList<LiveMarker>(16);
    private final List<LiveMarker> livePlayers = new ArrayList<LiveMarker>(32);
    private final List<LiveMarker> liveNpcs = new ArrayList<LiveMarker>(32);
    private final List<LiveMarker> liveCutTrees = new ArrayList<LiveMarker>(16);
    private final List<LiveMarker> livePokeballs = new ArrayList<LiveMarker>(16);
    private final TextureRegion drawRegion = new TextureRegion();
    private final Color pulseColor = new Color(0.424f, 0.933f, 0.667f, 0.32f);
    private String smoothMapKey = "";
    private float smoothTileX;
    private float smoothTileY;
    private boolean hasSmoothPos;
    private static final Color EV_YIELD_TEXT = new Color(0.55f, 0.90f, 0.72f, 0.96f);
    private static volatile com.monmmo.client.z.e.c pokedexCatalog;
    private static volatile boolean pokedexCatalogInit;
    private static final Map<Integer, String> evYieldCache = new HashMap<Integer, String>();

    private static final class MapMeta {
        final String displayName;
        final String region;
        final float widthTiles;
        final float heightTiles;
        final String minimapPath;
        final String encountersTag;
        final float originX;
        final float originY;

        MapMeta(String displayName, String region, float widthTiles, float heightTiles, String minimapPath, String encountersTag, float originX, float originY) {
            this.displayName = displayName;
            this.region = region;
            this.widthTiles = widthTiles;
            this.heightTiles = heightTiles;
            this.minimapPath = minimapPath;
            this.encountersTag = encountersTag;
            this.originX = originX;
            this.originY = originY;
        }
    }

    private static final class FacilityPin {
        final String icon;
        final float x;
        final float y;

        FacilityPin(String icon, float x, float y) {
            this.icon = icon;
            this.x = x;
            this.y = y;
        }
    }

    private static final class EncounterEntry {
        final int speciesId;
        final String name;
        final String detail;
        final String weightText;
        final boolean isSurf;

        EncounterEntry(int speciesId, String name, String detail, String weightText, boolean isSurf) {
            this.speciesId = speciesId;
            this.name = name;
            this.detail = detail;
            this.weightText = weightText;
            this.isSurf = isSurf;
        }
    }

    public static void setAssetTables(m tables) {
        if (tables != null) {
            assetTables = tables;
        }
    }

    public static m getAssetTables() {
        return resolveAssetTables();
    }

    /** G hotkey entry used by HudLayout's input processor; same flag as {@link #handleKeyDown}. */
    public static void toggleHidden() {
        minimapHidden = !minimapHidden;
        if (minimapHidden) {
            clearActiveBounds();
        }
    }

    public static boolean handleKeyDown(int keycode) {
        if (keycode == com.badlogic.gdx.Input.Keys.G) {
            minimapHidden = !minimapHidden;
            if (minimapHidden) {
                clearActiveBounds();
            }
            return true;
        }
        return false;
    }

    public static com.monmmo.client.z.l.a activeBounds() {
        return activeBounds;
    }

    static com.monmmo.client.z.l.a encounterBounds() { return encountersCardBounds; }

    public static void clearActiveBounds() {
        HudLayout.hide("minimap");
        HudLayout.hide("encounters");
        activeBounds = null;
        minimapCardBounds = null;
        togglePillBounds = null;
        trackerPillBounds = null;
        textPillBounds = null;
        encountersCardBounds = null;
        dragMask = 0;
        hoverMask = 0;
        encDragMask = 0;
        encHoverMask = 0;
    }

    private static void ensureSizesLoaded() {
        if (sizesLoaded || Gdx.app == null) {
            return;
        }
        sizesLoaded = true;
        float mw = HudLayout.getWidth("minimap");
        float mh = HudLayout.getHeight("minimap");
        if (mw > 0.0f) {
            customCardW = mw;
        }
        if (mh > 0.0f) {
            customCanvasH = mh;
        }
        float ew = HudLayout.getWidth("encounters");
        float eh = HudLayout.getHeight("encounters");
        if (ew > 0.0f) {
            encCustomW = ew;
        }
        if (eh > 0.0f) {
            encCustomH = eh;
        }
    }

    /** Handles pointer press in UI coordinates (origin bottom-left). */
    public static boolean handleTouchDown(float uiX, float uiY, int button) {
        return handleTouchDown(uiX, uiY, 0, button);
    }

    public static boolean handleTouchDown(float uiX, float uiY, int pointer, int button) {
        com.monmmo.client.z.l.a card = minimapCardBounds;
        if (card != null && card.a(uiX, uiY)) {
            if (button != 0) {
                return true;
            }
            com.monmmo.client.z.l.a pill = togglePillBounds;
            if (pill != null && pill.a(uiX, uiY)) {
                encountersExpanded = !encountersExpanded;
                encounterScrollRow = 0;
                return true;
            }
            com.monmmo.client.z.l.a tPill = trackerPillBounds;
            if (tPill != null && tPill.a(uiX, uiY)) {
                EncounterTracker.toggleWindow();
                return true;
            }
            com.monmmo.client.z.l.a txPill = textPillBounds;
            if (txPill != null && txPill.a(uiX, uiY)) {
                EncounterTracker.toggleTextMenu();
                return true;
            }
            if (!HudLayout.isPinned("minimap")) {
                int mask = computeResizeMask(card, uiX, uiY);
                if (mask != 0) {
                    dragMask = mask;
                    dragStartX = uiX;
                    dragStartY = uiY;
                    dragStartW = card.c();
                    dragStartH = Math.max(44.0f, card.d() - lastChromeH);
                    dragStartRight = card.f();
                    dragStartTop = card.e();
                    return true;
                }
                if (HudLayout.beginMove("minimap", uiX, uiY, pointer, button)) {
                    return true;
                }
            }
            return true;
        }
        if (card != null && !HudLayout.isPinned("minimap") && button == 0) {
            int mask = computeResizeMask(card, uiX, uiY);
            if (mask != 0) {
                dragMask = mask;
                dragStartX = uiX;
                dragStartY = uiY;
                dragStartW = card.c();
                dragStartH = Math.max(44.0f, card.d() - lastChromeH);
                dragStartRight = card.f();
                dragStartTop = card.e();
                return true;
            }
        }

        com.monmmo.client.z.l.a enc = encountersCardBounds;
        if (enc != null) {
            boolean inEncEdge = !HudLayout.isPinned("encounters") && button == 0 && computeResizeMask(enc, uiX, uiY) != 0;
            if (enc.a(uiX, uiY) || inEncEdge) {
                if (button != 0) {
                    return true;
                }
                if (!HudLayout.isPinned("encounters")) {
                    int mask = computeResizeMask(enc, uiX, uiY);
                    if (mask != 0) {
                        encDragMask = mask;
                        encDragStartX = uiX;
                        encDragStartY = uiY;
                        encDragStartW = enc.c();
                        encDragStartH = enc.d();
                        encDragStartRight = enc.f();
                        encDragStartTop = enc.e();
                        return true;
                    }
                    if (HudLayout.beginMove("encounters", uiX, uiY, pointer, button)) {
                        return true;
                    }
                }
                return true;
            }
        }
        return false;
    }

    /** Handles pointer drag for edge/corner resizing on minimap and encounters. */
    public static boolean handleTouchDragged(float uiX, float uiY) {
        if (dragMask != 0 && !HudLayout.isPinned("minimap")) {
            int mask = dragMask;
            float maxW = Math.max(220.0f, lastViewportW * 0.50f);
            if ((mask & 1) != 0) {
                float newW = RangesKt.coerceIn(dragStartW + (dragStartX - uiX), 188.0f, maxW);
                customCardW = newW;
                HudLayout.setPosition("minimap", dragStartRight - newW, dragStartTop);
            } else if ((mask & 4) != 0) {
                float newW = RangesKt.coerceIn(dragStartW + (uiX - dragStartX), 188.0f, maxW);
                customCardW = newW;
                HudLayout.setPosition("minimap", dragStartRight - dragStartW, dragStartTop);
            }
            if ((mask & 2) != 0) {
                float dy = dragStartY - uiY;
                float maxH = Math.max(120.0f, lastViewportH * 0.45f);
                customCanvasH = RangesKt.coerceIn(dragStartH + dy, 44.0f, maxH);
            }
            return true;
        }
        if (encDragMask != 0 && !HudLayout.isPinned("encounters")) {
            int mask = encDragMask;
            float maxW = Math.max(220.0f, lastViewportW * 0.55f);
            if ((mask & 1) != 0) {
                float newW = RangesKt.coerceIn(encDragStartW + (encDragStartX - uiX), 188.0f, maxW);
                encCustomW = newW;
                HudLayout.setPosition("encounters", encDragStartRight - newW, encDragStartTop);
            } else if ((mask & 4) != 0) {
                float newW = RangesKt.coerceIn(encDragStartW + (uiX - encDragStartX), 188.0f, maxW);
                encCustomW = newW;
                HudLayout.setPosition("encounters", encDragStartRight - encDragStartW, encDragStartTop);
            }
            if ((mask & 2) != 0) {
                float maxH = Math.max(120.0f, lastViewportH * 0.65f);
                encCustomH = RangesKt.coerceIn(encDragStartH + (encDragStartY - uiY), 80.0f, maxH);
                HudLayout.setPosition("encounters", encDragStartRight - (encCustomW > 0f ? encCustomW : encDragStartW), encDragStartTop);
            }
            return true;
        }
        return false;
    }

    public static boolean handleTouchUp(int button) {
        if (button != 0) {
            return false;
        }
        if (dragMask != 0) {
            dragMask = 0;
            HudLayout.setSize("minimap", customCardW, customCanvasH);
            return true;
        }
        if (encDragMask != 0) {
            encDragMask = 0;
            HudLayout.setSize("encounters", encCustomW, encCustomH);
            return true;
        }
        return false;
    }

    public static boolean handleMouseMoved(float uiX, float uiY) {
        com.monmmo.client.z.l.a card = minimapCardBounds;
        hoverMask = (card != null && !HudLayout.isPinned("minimap")) ? computeResizeMask(card, uiX, uiY) : 0;
        com.monmmo.client.z.l.a enc = encountersCardBounds;
        encHoverMask = (enc != null && !HudLayout.isPinned("encounters")) ? computeResizeMask(enc, uiX, uiY) : 0;
        return hoverMask != 0 || encHoverMask != 0;
    }

    public static boolean handleScrolled(float uiX, float uiY, float amountY) {
        com.monmmo.client.z.l.a enc = encountersCardBounds;
        if (enc == null || !enc.a(uiX, uiY) || encounterMaxScroll <= 0) {
            return false;
        }
        int step = amountY > 0.0f ? 1 : (amountY < 0.0f ? -1 : 0);
        if (step != 0) {
            encounterScrollRow = RangesKt.coerceIn(encounterScrollRow + step, 0, encounterMaxScroll);
        }
        return true;
    }

    private static int computeResizeMask(com.monmmo.client.z.l.a card, float uiX, float uiY) {
        boolean inVert = uiY >= card.b() - EDGE_HIT && uiY <= card.e() + 2.0f;
        boolean inHoriz = uiX >= card.a() - EDGE_HIT && uiX <= card.f() + 2.0f;
        boolean onLeft = inVert && uiX >= card.a() - EDGE_HIT && uiX <= card.a() + EDGE_HIT;
        boolean onRight = inVert && uiX >= card.f() - EDGE_HIT && uiX <= card.f() + EDGE_HIT;
        boolean onBottom = inHoriz && uiY >= card.b() - EDGE_HIT && uiY <= card.b() + EDGE_HIT;
        boolean inBLCorner = uiX >= card.a() - EDGE_HIT && uiX <= card.a() + CORNER_HIT
            && uiY >= card.b() - EDGE_HIT && uiY <= card.b() + CORNER_HIT;
        boolean inBRCorner = uiX >= card.f() - CORNER_HIT && uiX <= card.f() + EDGE_HIT
            && uiY >= card.b() - EDGE_HIT && uiY <= card.b() + CORNER_HIT;
        if (inBLCorner) {
            return 1 | 2;
        }
        if (inBRCorner) {
            return 4 | 2;
        }
        return (onLeft ? 1 : 0) | (onRight ? 4 : 0) | (onBottom ? 2 : 0);
    }

    /** Queues minimap, location header, active field ability footer, and separate encounter drawer. */
    public void render(l l2, da.b readout, db style, float viewportWidth, float viewportHeight, com.monmmo.client.z.l.a avoidRect) {
        render(l2, readout, style, viewportWidth, viewportHeight, avoidRect, null, null);
    }

    public void render(l l2, da.b readout, db style, float viewportWidth, float viewportHeight, com.monmmo.client.z.l.a avoidRect, LocalTime localTime, LocalDate localDate) {
        if (minimapHidden || readout == null || readout.c() < 0 || readout.d() < 0 || readout.e() < 0) {
            clearActiveBounds();
            return;
        }
        ensureCatalogLoaded();
        ensureSizesLoaded();
        lastViewportW = viewportWidth;
        lastViewportH = viewportHeight;

        String key = readout.c() + "/" + readout.d() + "/" + readout.e();
        if (!key.equals(lastEncounterMapKey)) {
            lastEncounterMapKey = key;
            encounterScrollRow = 0;
        }
        MapMeta meta = this.maps.get(key);
        if (meta == null || meta.minimapPath.isEmpty() || meta.widthTiles <= 0.0f || meta.heightTiles <= 0.0f) {
            clearActiveBounds();
            return;
        }
        Texture tex = loadTexture(meta.minimapPath);
        if (tex == null || tex.getWidth() <= 0 || tex.getHeight() <= 0) {
            clearActiveBounds();
            return;
        }

        float vScale = HudLayout.viewportScale(viewportWidth, viewportHeight);
        float maxCardW = Math.max(180.0f, viewportWidth * 0.44f);
        float defaultCardW = RangesKt.coerceIn(viewportWidth * 0.22f, 248.0f * vScale, 304.0f * vScale);
        float activeW = dragMask == 0 && HudLayout.getWidth("minimap") > 0.0f ? HudLayout.getWidth("minimap") : customCardW;
        float cardW = activeW > 0.0f ? RangesKt.coerceIn(activeW, 168.0f * vScale, maxCardW) : defaultCardW;
        float pad = 7.0f * vScale;
        float innerW = cardW - pad * 2.0f;
        float fontScale = RangesKt.coerceIn(style.H(), 0.72f, 0.94f) * vScale;
        float subScale = fontScale * 0.80f;
        float textLineH = l2.a(fontScale);
        float subLineH = l2.a(subScale);

        // Header metadata: route/map name + coords (row 1), region + time + season (row 2)
        LocalTime resolvedTime = localTime != null ? localTime : (readout.j() != null ? readout.j() : LocalTime.now());
        LocalDate resolvedDate = localDate != null ? localDate : (readout.k() != null ? readout.k() : LocalDate.now());
        String routeTitle = !meta.displayName.isEmpty() ? meta.displayName : stripRegionSuffix(da.a.a(readout.c(), readout.d(), readout.e(), readout.m()));
        String coordsStr = readout.h() ? ("(" + readout.f() + "," + readout.g() + ")") : "";
        String regionStr = !meta.region.isEmpty() ? formatRegionTitle(meta.region) : com.monmmo.client.ab.aa.a.a(readout.c());
        String seasonStr = da.seasonName(readout.l(), resolvedDate);
        String metaLineStr = regionStr + "  \u00b7  " + da.a.a(resolvedTime) + " " + da.a.b(resolvedTime) + "  \u00b7  " + seasonStr;

        float hdrRow1H = Math.max(15.0f, textLineH + 2.0f);
        float hdrRow2H = Math.max(13.0f, subLineH + 1.0f);
        float headerH = hdrRow1H + hdrRow2H + 2.0f;

        // Footer metadata: active field ability + effect (+ optional repel/safari status) + encounter pill
        String abTitle = "";
        String abEffect = "";
        Color abTitleColor = ABILITY_TEXT;
        Color abEffectColor = MUTED_TEXT;
        if (readout.p() != null && !readout.p().isEmpty()) {
            Object first = readout.p().get(0);
            if (first instanceof dp.a) {
                dp.a fa = (dp.a)first;
                abTitle = fa.a() != null ? fa.a() : "";
                abEffect = fa.b() != null ? fa.b() : "";
                switch (da.WhenMappings.a[fa.c().ordinal()]) {
                    case 1: abEffectColor = style.equals(db.a.a()) ? GRASS_BADGE_TEXT : new Color(0.980f, 0.450f, 0.480f, 1.0f); break;
                    case 2: abEffectColor = ABILITY_TEXT; break;
                    case 3: abEffectColor = GRASS_BADGE_TEXT; break;
                    default: abEffectColor = MUTED_TEXT; break;
                }
            }
        }
        String statusLine = "";
        if (readout.n() != null && !readout.n().isEmpty()) {
            statusLine = readout.n();
        }
        if (readout.o() != null && !readout.o().isEmpty()) {
            statusLine = statusLine.isEmpty() ? readout.o() : (statusLine + "  \u00b7  " + readout.o());
        }
        if (abTitle.isEmpty() && !statusLine.isEmpty()) {
            abTitle = statusLine;
            statusLine = "";
            abTitleColor = ABILITY_TEXT;
        }
        boolean hasEffect = !abEffect.isEmpty();
        boolean hasExtraStatus = !statusLine.isEmpty();
        float ftrRow1H = Math.max(17.0f, subLineH + 5.0f);
        float ftrRow2H = hasEffect ? Math.max(13.0f, subLineH + 1.0f) : 0.0f;
        float ftrRow3H = hasExtraStatus ? Math.max(13.0f, subLineH + 1.0f) : 0.0f;
        float footerH = ftrRow1H + ftrRow2H + ftrRow3H;
        lastChromeH = pad + headerH + 5.0f + 6.0f + footerH + pad;

        float mapAspect = meta.widthTiles / Math.max(1.0f, meta.heightTiles);
        float targetAutoAspect = RangesKt.coerceIn(mapAspect, 1.35f, 1.65f);
        float maxAutoH = Math.min(184.0f * vScale, Math.max(88.0f, viewportHeight * 0.24f));
        float minAutoH = Math.min(124.0f * vScale, maxAutoH);
        float autoCanvasH = RangesKt.coerceIn(innerW / targetAutoAspect, minAutoH, maxAutoH);
        float maxCustomH = Math.max(100.0f, viewportHeight * 0.38f);
        float activeH = dragMask == 0 && HudLayout.getHeight("minimap") > 0.0f ? HudLayout.getHeight("minimap") : customCanvasH;
        float canvasH = activeH > 0.0f ? RangesKt.coerceIn(activeH, 72.0f * vScale, maxCustomH) : autoCanvasH;
        float cardH = pad + headerH + 5.0f + canvasH + 6.0f + footerH + pad;

        float innerPad = 2.0f;
        float availW = Math.max(8.0f, innerW - innerPad * 2.0f);
        float availH = Math.max(8.0f, canvasH - innerPad * 2.0f);
        float boxAspect = availW / availH;

        float viewW = meta.widthTiles;
        float viewH = meta.heightTiles;
        float viewLeft = 0.0f;
        float viewTop = 0.0f;
        boolean giantMap = meta.widthTiles > MAX_WHOLE_MAP_TILES || meta.heightTiles > MAX_WHOLE_MAP_TILES;
        boolean elongated = mapAspect > boxAspect * 1.32f || mapAspect < boxAspect * 0.76f;
        boolean cropped = giantMap || elongated;
        if (giantMap) {
            viewW = Math.min(meta.widthTiles, CROP_WINDOW_TILES_W);
            viewH = Math.min(meta.heightTiles, viewW / boxAspect);
            if (viewH > CROP_WINDOW_TILES_H) {
                viewH = CROP_WINDOW_TILES_H;
                viewW = Math.min(meta.widthTiles, viewH * boxAspect);
            }
        } else if (elongated) {
            if (mapAspect > boxAspect) {
                viewH = Math.min(meta.heightTiles, Math.max(18.0f, meta.heightTiles));
                viewW = Math.min(meta.widthTiles, Math.max(Math.min(meta.widthTiles, 24.0f), viewH * boxAspect));
            } else {
                viewW = Math.min(meta.widthTiles, Math.max(18.0f, meta.widthTiles));
                viewH = Math.min(meta.heightTiles, Math.max(Math.min(meta.heightTiles, 18.0f), viewW / boxAspect));
            }
        }
        if (readout.h()) {
            float targetX = (float)readout.f() - meta.originX;
            float targetY = (float)readout.g() - meta.originY - 1.0f;
            if (!this.hasSmoothPos || !key.equals(this.smoothMapKey)
                    || Math.abs(targetX - this.smoothTileX) > 4.0f
                    || Math.abs(targetY - this.smoothTileY) > 4.0f) {
                this.smoothTileX = targetX;
                this.smoothTileY = targetY;
                this.smoothMapKey = key;
                this.hasSmoothPos = true;
            } else {
                float dt = (Gdx.graphics != null && Gdx.graphics.getDeltaTime() > 0.0f)
                    ? Math.min(0.1f, Gdx.graphics.getDeltaTime()) : (1.0f / 60.0f);
                float alpha = 1.0f - (float)Math.exp(-dt * 14.0f);
                this.smoothTileX += (targetX - this.smoothTileX) * alpha;
                this.smoothTileY += (targetY - this.smoothTileY) * alpha;
            }
        } else {
            this.hasSmoothPos = false;
        }

        if (cropped && (viewW < meta.widthTiles - 0.01f || viewH < meta.heightTiles - 0.01f)) {
            float focusX = readout.h() ? (this.smoothTileX + 0.5f) : (meta.widthTiles * 0.5f);
            float focusY = readout.h() ? (this.smoothTileY + 0.5f) : (meta.heightTiles * 0.5f);
            viewLeft = RangesKt.coerceIn(focusX - viewW * 0.5f, 0.0f, Math.max(0.0f, meta.widthTiles - viewW));
            viewTop = RangesKt.coerceIn(focusY - viewH * 0.5f, 0.0f, Math.max(0.0f, meta.heightTiles - viewH));
        } else {
            cropped = false;
            viewW = meta.widthTiles;
            viewH = meta.heightTiles;
        }

        com.monmmo.client.z.l.a trainer = da.trainerBounds();
        float cardX = viewportWidth - cardW - 14.0f;
        float cardTop = viewportHeight - 30.0f;
        com.monmmo.client.z.l.a cardRect = HudLayout.place("minimap",
            new com.monmmo.client.z.l.a(cardX, cardTop - cardH, cardW, cardH), viewportWidth, viewportHeight);
        cardX = cardRect.a();
        float cardY = cardRect.b();
        minimapCardBounds = cardRect;

        boolean resizeHighlight = dragMask != 0 || hoverMask != 0;
        Color borderCol = resizeHighlight ? CARD_BORDER_ACTIVE : CARD_BORDER;
        l2.a(CARD_FILL, borderCol, cardX, cardY, cardW, cardH, 12.0f, resizeHighlight ? 1.6f : 1.3f);

        float viewX = cardX + pad;
        float headerTop = cardY + cardH - pad;
        float row1Y = headerTop - hdrRow1H;
        float row2Y = row1Y - hdrRow2H;

        float coordsW = !coordsStr.isEmpty() ? l2.a(coordsStr, subScale) + 6.0f : 0.0f;
        String clippedTitle = l2.a(routeTitle, Math.max(40.0f, innerW - coordsW), fontScale);
        EncounterTracker.setCurrentMapLabel(routeTitle);
        float row1Base = dj.a.a(l2, new com.monmmo.client.z.l.a(viewX, row1Y, innerW, hdrRow1H), fontScale);
        l2.a(TITLE_TEXT, clippedTitle, viewX + 1.0f, row1Base, fontScale);
        if (!coordsStr.isEmpty()) {
            float coordsBase = dj.a.a(l2, new com.monmmo.client.z.l.a(viewX, row1Y, innerW, hdrRow1H), subScale);
            l2.b(ACCENT_TEXT, coordsStr, viewX + innerW - 1.0f, coordsBase, subScale);
        }
        String clippedMeta = l2.a(metaLineStr, innerW - 2.0f, subScale);
        float row2Base = dj.a.a(l2, new com.monmmo.client.z.l.a(viewX, row2Y, innerW, hdrRow2H), subScale);
        l2.a(MUTED_TEXT, clippedMeta, viewX + 1.0f, row2Base, subScale);

        float viewY = cardY + pad + footerH + 6.0f;
        l2.a(VIEW_FILL, VIEW_BORDER, viewX, viewY, innerW, canvasH, 8.0f, 1.0f);

        // Aspect-fit map image cleanly inside inner frame
        float fitScale = Math.min(availW / viewW, availH / viewH);
        float imgW = viewW * fitScale;
        float imgH = viewH * fitScale;
        float imgX = viewX + (innerW - imgW) * 0.5f;
        float imgY = viewY + (canvasH - imgH) * 0.5f;

        if (cropped) {
            float u1 = RangesKt.coerceIn(viewLeft / meta.widthTiles, 0.0f, 1.0f);
            float v1 = RangesKt.coerceIn(viewTop / meta.heightTiles, 0.0f, 1.0f);
            float u2 = RangesKt.coerceIn((viewLeft + viewW) / meta.widthTiles, 0.0f, 1.0f);
            float v2 = RangesKt.coerceIn((viewTop + viewH) / meta.heightTiles, 0.0f, 1.0f);
            this.drawRegion.setTexture(tex);
            this.drawRegion.setRegion(u1, v1, u2, v2);
        } else {
            this.drawRegion.setTexture(tex);
            this.drawRegion.setRegion(0, 0, tex.getWidth(), tex.getHeight());
        }
        l2.a(this.drawRegion, imgX, imgY, imgW, imgH);

        // Real facility pins
        List<FacilityPin> pins = this.facilities.get(key);
        if (pins != null) {
            for (FacilityPin pin : pins) {
                float u = (pin.x - viewLeft) / viewW;
                float vTop = (pin.y - viewTop) / viewH;
                if (u < 0.0f || u > 1.0f || vTop < 0.0f || vTop > 1.0f) {
                    continue;
                }
                float px = imgX + u * imgW;
                float py = imgY + (1.0f - vTop) * imgH;
                Color pinColor = "cross".equals(pin.icon) ? PIN_CENTER : ("star".equals(pin.icon) ? PIN_GYM : PIN_MART);
                l2.c(PLAYER_DARK, px, py, 3.5f);
                l2.c(pinColor, px, py, 2.4f);
            }
        }

        // Keep city and town maps clear of talk-only NPC markers.
        this.liveTrainers.clear();
        this.livePlayers.clear();
        this.liveNpcs.clear();
        this.liveCutTrees.clear();
        this.livePokeballs.clear();
        collectLiveEntities(readout.a(), readout.d(), readout.e(), !isSettlementMap(routeTitle),
            this.liveTrainers, this.livePlayers, this.liveNpcs, this.liveCutTrees, this.livePokeballs);

        for (int i = 0; i < this.liveTrainers.size(); i++) {
            LiveMarker tr = this.liveTrainers.get(i);
            float tx = (float)tr.x - meta.originX + 0.5f;
            float ty = (float)tr.y - meta.originY - 0.5f;
            if (tr.range > 0) {
                int dx = tr.facing == 2 ? -1 : (tr.facing == 3 ? 1 : 0);
                int dy = tr.facing == 0 ? 1 : (tr.facing == 1 ? -1 : 0);
                if (dx != 0 && ty >= viewTop && ty <= viewTop + viewH) {
                    float segMinX = Math.max(viewLeft, Math.min(tx, tx + (float)(dx * tr.range)));
                    float segMaxX = Math.min(viewLeft + viewW, Math.max(tx, tx + (float)(dx * tr.range)));
                    if (segMaxX > segMinX) {
                        float scrY = imgY + (1.0f - (ty - viewTop) / viewH) * imgH;
                        float thick = RangesKt.coerceIn((imgH / viewH) * 0.44f, 1.8f, 4.0f);
                        float scrX = imgX + ((segMinX - viewLeft) / viewW) * imgW;
                        float scrW = ((segMaxX - segMinX) / viewW) * imgW;
                        l2.a(TRAINER_SIGHT, scrX, scrY - thick * 0.5f, scrW, thick);
                    }
                } else if (dy != 0 && tx >= viewLeft && tx <= viewLeft + viewW) {
                    float segMinY = Math.max(viewTop, Math.min(ty, ty + (float)(dy * tr.range)));
                    float segMaxY = Math.min(viewTop + viewH, Math.max(ty, ty + (float)(dy * tr.range)));
                    if (segMaxY > segMinY) {
                        float scrX = imgX + ((tx - viewLeft) / viewW) * imgW;
                        float thick = RangesKt.coerceIn((imgW / viewW) * 0.44f, 1.8f, 4.0f);
                        float scrBottom = imgY + (1.0f - (segMaxY - viewTop) / viewH) * imgH;
                        float scrH = ((segMaxY - segMinY) / viewH) * imgH;
                        l2.a(TRAINER_SIGHT, scrX - thick * 0.5f, scrBottom, thick, scrH);
                    }
                }
            }
            if (tx >= viewLeft && tx <= viewLeft + viewW && ty >= viewTop && ty <= viewTop + viewH) {
                float trX = imgX + ((tx - viewLeft) / viewW) * imgW;
                float trY = imgY + (1.0f - (ty - viewTop) / viewH) * imgH;
                l2.c(PLAYER_DARK, trX, trY, 3.6f);
                l2.c(TRAINER_PIN, trX, trY, 2.5f);
                l2.c(TRAINER_CORE, trX, trY, 1.15f);
            }
        }

        for (int i = 0; i < this.liveNpcs.size(); i++) {
            LiveMarker npc = this.liveNpcs.get(i);
            float nTileX = (float)npc.x - meta.originX + 0.5f;
            float nTileY = (float)npc.y - meta.originY - 0.5f;
            if (nTileX >= viewLeft && nTileX <= viewLeft + viewW && nTileY >= viewTop && nTileY <= viewTop + viewH) {
                float nX = imgX + ((nTileX - viewLeft) / viewW) * imgW;
                float nY = imgY + (1.0f - (nTileY - viewTop) / viewH) * imgH;
                l2.c(PLAYER_DARK, nX, nY, 4.7f);
                l2.c(OTHER_PLAYER, nX, nY, 3.45f);
                l2.c(Color.WHITE, nX, nY, 1.15f);
            }
        }

        for (int i = 0; i < this.liveCutTrees.size(); i++) {
            LiveMarker tree = this.liveCutTrees.get(i);
            float tileX = (float)tree.x - meta.originX + 0.5f;
            float tileY = (float)tree.y - meta.originY - 0.5f;
            if (tileX >= viewLeft && tileX <= viewLeft + viewW && tileY >= viewTop && tileY <= viewTop + viewH) {
                float x = imgX + ((tileX - viewLeft) / viewW) * imgW;
                float y = imgY + (1.0f - (tileY - viewTop) / viewH) * imgH;
                l2.c(PLAYER_DARK, x, y, 4.8f);
                l2.c(CUT_TREE_PIN, x, y, 3.5f);
                l2.c(CUT_TREE_LIGHT, x - 1.2f, y + 1.0f, 1.3f);
            }
        }

        for (int i = 0; i < this.livePokeballs.size(); i++) {
            LiveMarker pb = this.livePokeballs.get(i);
            float pbTileX = (float)pb.x - meta.originX + 0.5f;
            float pbTileY = (float)pb.y - meta.originY - 0.5f;
            if (pbTileX >= viewLeft && pbTileX <= viewLeft + viewW && pbTileY >= viewTop && pbTileY <= viewTop + viewH) {
                float pbX = imgX + ((pbTileX - viewLeft) / viewW) * imgW;
                float pbY = imgY + (1.0f - (pbTileY - viewTop) / viewH) * imgH;
                l2.c(PLAYER_DARK, pbX, pbY, 5.2f);
                l2.c(Color.WHITE, pbX, pbY, 4.05f);
                l2.b(POKEBALL_RED, pbX - 3.75f, pbY, 7.5f, 3.55f);
                l2.b(PLAYER_DARK, pbX - 4.0f, pbY - 0.65f, 8.0f, 1.3f);
                l2.c(PLAYER_DARK, pbX, pbY, 1.9f);
                l2.c(Color.WHITE, pbX, pbY, 1.15f);
            }
        }

        for (int i = 0; i < this.livePlayers.size(); i++) {
            LiveMarker pl = this.livePlayers.get(i);
            float plTileX = (float)pl.x - meta.originX + 0.5f;
            float plTileY = (float)pl.y - meta.originY - 0.5f;
            if (plTileX >= viewLeft && plTileX <= viewLeft + viewW && plTileY >= viewTop && plTileY <= viewTop + viewH) {
                float plX = imgX + ((plTileX - viewLeft) / viewW) * imgW;
                float plY = imgY + (1.0f - (plTileY - viewTop) / viewH) * imgH;
                l2.c(PLAYER_DARK, plX, plY, 5.2f);
                l2.c(PLAYER_HEAD_SKIN, plX, plY - 0.75f, 3.65f);
                l2.b(PLAYER_HEAD_CAP, plX - 3.9f, plY + 0.6f, 7.8f, 3.0f);
                l2.b(Color.WHITE, plX - 1.5f, plY + 1.45f, 3.0f, 1.0f);
            }
        }

        // Live player position marker
        if (readout.h()) {
            float u = RangesKt.coerceIn((this.smoothTileX + 0.5f - viewLeft) / viewW, 0.0f, 1.0f);
            float vTop = RangesKt.coerceIn((this.smoothTileY + 0.5f - viewTop) / viewH, 0.0f, 1.0f);
            float playerX = imgX + u * imgW;
            float playerY = imgY + (1.0f - vTop) * imgH;
            double phase = 0.5 + 0.5 * Math.sin((double)(System.currentTimeMillis() % 6283L) * 0.005);
            float haloR = 6.2f + (float)phase * 2.2f;
            this.pulseColor.a = 0.24f + (float)phase * 0.22f;
            l2.c(this.pulseColor, playerX, playerY, haloR);
            l2.c(PLAYER_DARK, playerX, playerY, 5.4f);
            l2.c(PLAYER_HEAD_SKIN, playerX, playerY - 0.75f, 3.85f);
            l2.b(PLAYER_RING, playerX - 4.0f, playerY + 0.6f, 8.0f, 3.1f);
            l2.b(Color.WHITE, playerX - 1.6f, playerY + 1.5f, 3.2f, 1.05f);
        }

        // Top-right compass badge ("N")
        float badgeS = 16.0f;
        float badgeX = viewX + innerW - badgeS - 4.0f;
        float badgeY = viewY + canvasH - badgeS - 4.0f;
        l2.a(BADGE_FILL, BADGE_BORDER, badgeX, badgeY, badgeS, badgeS, 5.0f, 1.0f);
        l2.c(ACCENT_TEXT, "N", badgeX + badgeS * 0.5f, dj.a.a(l2, new com.monmmo.client.z.l.a(badgeX, badgeY, badgeS, badgeS), fontScale * 0.88f), fontScale * 0.88f);

        // Top-left live radar badge for players / challenging trainers on current map
        int playerCount = this.livePlayers.size();
        int trainerCount = this.liveTrainers.size();
        if (playerCount > 0 || trainerCount > 0) {
            float radarScale = fontScale * 0.80f;
            String playerStr = playerCount > 0 ? (playerCount + "P") : "";
            String trainerStr = trainerCount > 0 ? (trainerCount + "!") : "";
            float gapStr = (playerCount > 0 && trainerCount > 0) ? 5.0f : 0.0f;
            float pW = playerCount > 0 ? l2.a(playerStr, radarScale) : 0.0f;
            float tW = trainerCount > 0 ? l2.a(trainerStr, radarScale) : 0.0f;
            float radarW = pW + gapStr + tW + 10.0f;
            float radarX = viewX + 4.0f;
            if (radarX + radarW < badgeX - 4.0f) {
                com.monmmo.client.z.l.a radarRect = new com.monmmo.client.z.l.a(radarX, badgeY, radarW, badgeS);
                l2.a(BADGE_FILL, BADGE_BORDER, radarX, badgeY, radarW, badgeS, 5.0f, 1.0f);
                float baseLine = dj.a.a(l2, radarRect, radarScale);
                float curX = radarX + 5.0f;
                if (playerCount > 0) {
                    l2.a(OTHER_PLAYER, playerStr, curX, baseLine, radarScale);
                    curX += pW + gapStr;
                }
                if (trainerCount > 0) {
                    l2.a(TRAINER_PIN, trainerStr, curX, baseLine, radarScale);
                }
            }
        }

        // Resize corner grip indicators when unpinned
        if (!HudLayout.isPinned("minimap")) {
            Color gripColor = resizeHighlight ? GRIP_ACTIVE : GRIP_IDLE;
            l2.c(gripColor, cardX + 5.5f, cardY + 5.5f, 1.3f);
            l2.c(gripColor, cardX + 9.0f, cardY + 5.5f, 1.1f);
            l2.c(gripColor, cardX + 5.5f, cardY + 9.0f, 1.1f);
            l2.c(gripColor, cardX + cardW - 5.5f, cardY + 5.5f, 1.3f);
            l2.c(gripColor, cardX + cardW - 9.0f, cardY + 5.5f, 1.1f);
            l2.c(gripColor, cardX + cardW - 5.5f, cardY + 9.0f, 1.1f);
        }

        // Footer below map: active Pokemon ability + effect (no duplicate map name) + encounter drawer button
        float footerX = cardX + 11.0f;
        float footerRight = cardX + cardW - 8.0f;
        float footerAvailW = Math.max(24.0f, footerRight - footerX);
        float ftrTop = cardY + pad + footerH;
        float ftrRow1Y = ftrTop - ftrRow1H;

        List<EncounterEntry> mapEnc = this.encounters.get(key);
        boolean hasEncounters = mapEnc != null && !mapEnc.isEmpty();
        float tagReserve = 0.0f;
        float pillScale = fontScale * 0.84f;
        float pillH = Math.min(ftrRow1H, subLineH + 4.0f);
        float pillY = ftrRow1Y + (ftrRow1H - pillH) * 0.5f;
        float rightCursor = footerRight;

        // Instant Strings menu toggle pill
        String txText = "Text";
        float txW = l2.a(txText, pillScale) + 10.0f;
        float txX = rightCursor - txW;
        com.monmmo.client.z.l.a txRect = new com.monmmo.client.z.l.a(txX, pillY, txW, pillH);
        textPillBounds = txRect;
        boolean txActive = EncounterTracker.isTextMenuOpen() || HudLayout.isInstantStrings();
        l2.a(txActive ? BADGE_FILL : CHIP_FILL, txActive ? BADGE_BORDER : VIEW_BORDER, txX, pillY, txW, pillH, 5.0f, 1.0f);
        l2.c(txActive ? ACCENT_TEXT : MUTED_TEXT, txText, txX + txW * 0.5f, dj.a.a(l2, txRect, pillScale), pillScale);
        rightCursor = txX - 4.0f;
        tagReserve += txW + 6.0f;

        // Encounter Tracker toggle pill
        String trText = "Tracker";
        float trW = l2.a(trText, pillScale) + 12.0f;
        float trX = rightCursor - trW;
        com.monmmo.client.z.l.a trRect = new com.monmmo.client.z.l.a(trX, pillY, trW, pillH);
        trackerPillBounds = trRect;
        boolean trOpen = EncounterTracker.isWindowOpen();
        l2.a(trOpen ? BADGE_FILL : CHIP_FILL, trOpen ? BADGE_BORDER : VIEW_BORDER, trX, pillY, trW, pillH, 5.0f, 1.0f);
        l2.c(trOpen ? ACCENT_TEXT : MUTED_TEXT, trText, trX + trW * 0.5f, dj.a.a(l2, trRect, pillScale), pillScale);
        rightCursor = trX - 4.0f;
        tagReserve += trW + 6.0f;

        String baseTag = meta.encountersTag;
        if (baseTag.isEmpty() && hasEncounters) {
            baseTag = "Wild";
        }
        if (!baseTag.isEmpty()) {
            String pillText = hasEncounters ? (baseTag + (encountersExpanded ? " v" : " >")) : baseTag;
            float tagW = l2.a(pillText, pillScale) + 12.0f;
            float tagX = rightCursor - tagW;
            com.monmmo.client.z.l.a pillRect = new com.monmmo.client.z.l.a(tagX, pillY, tagW, pillH);
            togglePillBounds = hasEncounters ? pillRect : null;
            Color tagTextColor = baseTag.contains("Surf") && !baseTag.contains("Wild") ? SURF_BADGE_TEXT : GRASS_BADGE_TEXT;
            l2.a(encountersExpanded && hasEncounters ? BADGE_FILL : CHIP_FILL, hasEncounters ? BADGE_BORDER : VIEW_BORDER, tagX, pillY, tagW, pillH, 5.0f, 1.0f);
            l2.c(tagTextColor, pillText, tagX + tagW * 0.5f, dj.a.a(l2, pillRect, pillScale), pillScale);
            tagReserve += tagW + 6.0f;
        } else {
            togglePillBounds = null;
        }

        float abTitleScale = fontScale * 0.84f;
        float ftrRow1Base = dj.a.a(l2, new com.monmmo.client.z.l.a(footerX, ftrRow1Y, footerAvailW, ftrRow1H), abTitleScale);
        if (!abTitle.isEmpty()) {
            String clippedAb = l2.a(abTitle, Math.max(24.0f, footerAvailW - tagReserve), abTitleScale);
            l2.a(abTitleColor, clippedAb, footerX, ftrRow1Base, abTitleScale);
        } else {
            String noneLabel = l2.a("No active field ability", Math.max(24.0f, footerAvailW - tagReserve), subScale);
            l2.a(MUTED_TEXT, noneLabel, footerX, dj.a.a(l2, new com.monmmo.client.z.l.a(footerX, ftrRow1Y, footerAvailW, ftrRow1H), subScale), subScale);
        }
        float curFooterBottom = ftrRow1Y;
        if (hasEffect) {
            float effY = curFooterBottom - ftrRow2H;
            String clippedEff = l2.a(abEffect, footerAvailW, subScale);
            l2.a(abEffectColor, clippedEff, footerX, dj.a.a(l2, new com.monmmo.client.z.l.a(footerX, effY, footerAvailW, ftrRow2H), subScale), subScale);
            curFooterBottom = effY;
        }
        if (hasExtraStatus) {
            float stY = curFooterBottom - ftrRow3H;
            String clippedSt = l2.a(statusLine, footerAvailW, subScale);
            l2.a(ABILITY_TEXT, clippedSt, footerX, dj.a.a(l2, new com.monmmo.client.z.l.a(footerX, stY, footerAvailW, ftrRow3H), subScale), subScale);
        }

        // Encounters start below the trainer, independently of the minimap position and size.
        if (hasEncounters && encountersExpanded) {
            float encounterX = trainer != null ? trainer.a() : 14.0f;
            float encounterTop = trainer != null ? trainer.b() - 26.0f * vScale : viewportHeight - 102.0f * vScale;
            float activeEw = encDragMask == 0 && HudLayout.getWidth("encounters") > 0.0f ? HudLayout.getWidth("encounters") : encCustomW;
            float drawW = activeEw > 0.0f ? RangesKt.coerceIn(activeEw, 160.0f * vScale, Math.max(200.0f, viewportWidth * 0.50f)) : defaultCardW;
            encountersCardBounds = drawEncountersDrawer(l2, mapEnc, encounterX, encounterTop,
                drawW, viewportHeight, fontScale, textLineH);
        } else {
            encountersCardBounds = null;
            HudLayout.hide("encounters");
            encounterMaxScroll = 0;
        }
        HudLayout.drawControls(l2, "minimap");
        activeBounds = cardRect;
    }

    private com.monmmo.client.z.l.a drawEncountersDrawer(l l2, List<EncounterEntry> list, float x, float topY, float w, float viewportH, float fontScale, float lineH) {
        if (list == null || list.isEmpty()) {
            encounterMaxScroll = 0;
            return null;
        }
        float vScale = HudLayout.viewportScale(lastViewportW, viewportH);
        float pad = 7.0f * vScale;
        float gap = 4.0f * vScale;
        float smallScale = fontScale * 0.80f;
        float nameScale = fontScale * 0.85f;
        float smallLineH = l2.a(smallScale);
        float headerH = Math.max(14.0f * vScale, smallLineH + 3.0f * vScale);
        float chromeH = pad * 2.0f + headerH + 4.0f * vScale;
        float normalRowH = Math.max(25.0f * vScale, lineH * 1.85f + 7.0f * vScale);
        float compactRowH = Math.max(19.0f * vScale, lineH * 1.05f + 6.0f * vScale);
        int cols = w >= 310.0f * vScale ? 3 : (w >= 195.0f * vScale ? 2 : 1);

        float autoMaxH = Math.max(78.0f, topY - Math.max(150.0f, viewportH * 0.30f));
        float activeEh = encDragMask == 0 && HudLayout.getHeight("encounters") > 0.0f ? HudLayout.getHeight("encounters") : encCustomH;
        float maxDrawerH = activeEh > 0.0f ? RangesKt.coerceIn(activeEh, 68.0f, Math.max(110.0f, viewportH * 0.62f)) : autoMaxH;
        maxDrawerH = Math.min(maxDrawerH, Math.max(68.0f, viewportH - 38.0f));

        // Long tables (up to 17 species) must not silently fall off the bottom: when the full
        // layout does not fit, drop the EV line for a compact row, then add a column if there is room.
        float rowH = normalRowH;
        boolean compact = false;
        int totalRows = (list.size() + cols - 1) / cols;
        if (rowsThatFit(maxDrawerH, chromeH, normalRowH, gap) < totalRows) {
            compact = true;
            rowH = compactRowH;
            if (rowsThatFit(maxDrawerH, chromeH, rowH, gap) < totalRows && cols < 3 && w >= (float)(cols + 1) * 96.0f * vScale) {
                cols++;
                totalRows = (list.size() + cols - 1) / cols;
            }
        }
        int visRows = Math.min(totalRows, rowsThatFit(maxDrawerH, chromeH, rowH, gap));

        float drawerH = activeEh > 0.0f
            ? Math.max(68.0f, maxDrawerH)
            : (chromeH + (float)visRows * rowH + (float)Math.max(0, visRows - 1) * gap);
        com.monmmo.client.z.l.a placed = HudLayout.place("encounters",
            new com.monmmo.client.z.l.a(x, topY - drawerH, w, drawerH), lastViewportW, viewportH);
        x = placed.a();
        float drawerY = placed.b();
        topY = placed.e();
        w = placed.c();
        drawerH = placed.d();
        // The placed card can be shorter than asked (small window): count rows against what is really drawn.
        visRows = Math.min(totalRows, rowsThatFit(drawerH, chromeH, rowH, gap));
        encounterMaxScroll = Math.max(0, totalRows - visRows);
        encounterScrollRow = RangesKt.coerceIn(encounterScrollRow, 0, encounterMaxScroll);
        boolean encResizing = encDragMask != 0 || encHoverMask != 0;
        l2.a(CARD_FILL, encResizing ? CARD_BORDER_ACTIVE : CARD_BORDER, x, drawerY, w, drawerH, 12.0f, encResizing ? 1.5f : 1.2f);
        if (!HudLayout.isPinned("encounters")) {
            Color eg = encResizing ? GRIP_ACTIVE : GRIP_IDLE;
            l2.c(eg, x + 5.5f, drawerY + 5.5f, 1.25f);
            l2.c(eg, x + 9.0f, drawerY + 5.5f, 1.0f);
            l2.c(eg, x + 5.5f, drawerY + 9.0f, 1.0f);
            l2.c(eg, x + w - 5.5f, drawerY + 5.5f, 1.25f);
            l2.c(eg, x + w - 9.0f, drawerY + 5.5f, 1.0f);
            l2.c(eg, x + w - 5.5f, drawerY + 9.0f, 1.0f);
        }
        float innerX = x + pad;
        float innerW = w - pad * 2.0f;
        float headerY = topY - pad - headerH;
        float hdrBaseline = dj.a.a(l2, new com.monmmo.client.z.l.a(innerX, headerY, innerW, headerH), smallScale);
        l2.a(ACCENT_TEXT, "ENCOUNTERS", innerX + 2.0f, hdrBaseline, smallScale);

        String countStr = list.size() + " species";
        if (encounterMaxScroll > 0) {
            int shown = Math.min(list.size(), (encounterScrollRow + visRows) * cols) - encounterScrollRow * cols;
            countStr += "  \u00b7  " + (list.size() - shown) + " more, scroll";
        }
        l2.b(MUTED_TEXT, countStr, innerX + innerW - 2.0f, hdrBaseline, smallScale);

        m tables = resolveAssetTables();
        float barW = encounterMaxScroll > 0 ? 3.0f * vScale : 0.0f;
        float listW = innerW - (barW > 0.0f ? barW + gap : 0.0f);
        float chipW = (listW - (float)(cols - 1) * gap) / (float)cols;
        float listTop = headerY - 4.0f * vScale;
        float curTop = listTop;
        for (int r = 0; r < visRows; r++) {
            int dataRow = encounterScrollRow + r;
            float rowY = curTop - rowH;
            for (int c = 0; c < cols; c++) {
                int idx = dataRow * cols + c;
                if (idx >= list.size()) {
                    break;
                }
                EncounterEntry e = list.get(idx);
                float chipX = innerX + (float)c * (chipW + gap);
                l2.a(CHIP_FILL, CHIP_BORDER, chipX, rowY, chipW, rowH, 6.0f, 0.9f);

                float textLeft = chipX + 4.0f;
                Texture icon = tables != null ? tables.a(e.speciesId, false) : null;
                if (icon != null) {
                    float iconSz = Math.min(20.0f * vScale, rowH - 4.0f);
                    l2.b(icon, chipX + 3.0f, rowY + (rowH - iconSz) * 0.5f, iconSz, iconSz);
                    textLeft = chipX + iconSz + 5.0f;
                }

                String sub = formatSub(e);
                String evText = formatEvYield(e.speciesId);
                boolean hasEv = !compact && !evText.isEmpty();
                float topBandH = hasEv ? rowH * 0.56f : rowH;
                float topBandY = hasEv ? (rowY + rowH - topBandH) : rowY;
                float subW = sub.isEmpty() ? 0.0f : l2.a(sub, smallScale) + 4.0f;
                float nameMaxW = Math.max(18.0f, (chipX + chipW - 4.0f) - textLeft - subW);
                String spLabel = l2.a((e.isSurf ? "~ " : "") + e.name, nameMaxW, nameScale);
                float nameY = dj.a.a(l2, new com.monmmo.client.z.l.a(textLeft, topBandY, nameMaxW, topBandH), nameScale);
                l2.a(e.isSurf ? SURF_BADGE_TEXT : TITLE_TEXT, spLabel, textLeft, nameY, nameScale);
                if (!sub.isEmpty()) {
                    float subY = dj.a.a(l2, new com.monmmo.client.z.l.a(chipX, topBandY, chipW - 4.0f, topBandH), smallScale);
                    l2.b(MUTED_TEXT, sub, chipX + chipW - 4.0f, subY, smallScale);
                }
                if (hasEv) {
                    float evScale = smallScale * 0.90f;
                    float evBandH = rowH - topBandH + 2.0f * vScale;
                    float evMaxW = Math.max(18.0f, (chipX + chipW - 4.0f) - textLeft);
                    String clippedEv = l2.a(evText, evMaxW, evScale);
                    float evY = dj.a.a(l2, new com.monmmo.client.z.l.a(textLeft, rowY + 1.0f, evMaxW, evBandH), evScale);
                    l2.a(EV_YIELD_TEXT, clippedEv, textLeft, evY, evScale);
                }
            }
            curTop = rowY - gap;
        }
        if (encounterMaxScroll > 0) {
            float trackX = innerX + innerW - barW;
            float trackBottom = curTop + gap;
            float trackH = Math.max(4.0f, listTop - trackBottom);
            l2.a(CHIP_BORDER, trackX, trackBottom, barW, trackH, barW * 0.5f);
            float thumbH = Math.max(8.0f * vScale, trackH * (float)visRows / (float)totalRows);
            float thumbTop = listTop - (trackH - thumbH) * (float)encounterScrollRow / (float)encounterMaxScroll;
            l2.a(ACCENT_TEXT, trackX, thumbTop - thumbH, barW, thumbH, barW * 0.5f);
        }
        HudLayout.drawControls(l2, "encounters");
        return new com.monmmo.client.z.l.a(x, drawerY, w, drawerH);
    }

    private static int rowsThatFit(float drawerH, float chromeH, float rowH, float gap) {
        return Math.max(1, (int)((drawerH - chromeH + gap) / (rowH + gap)));
    }

    private static String formatSub(EncounterEntry e) {
        String lv = e.detail != null ? e.detail.replace("Lv ", "").trim() : "";
        String wt = e.weightText != null && !e.weightText.isEmpty() ? e.weightText + "%" : "";
        if (!lv.isEmpty() && !wt.isEmpty()) {
            return lv + "·" + wt;
        }
        return !lv.isEmpty() ? lv : wt;
    }

    /** Formats EV yield from the bundled Pokédex catalog (e.g. "+1 Spe", "+1 SpA +1 SpD"). */
    public static String formatEvYield(int speciesId) {
        if (speciesId <= 0) {
            return "";
        }
        synchronized (evYieldCache) {
            String cached = evYieldCache.get(speciesId);
            if (cached != null) {
                return cached;
            }
        }
        String result = "";
        try {
            if (!pokedexCatalogInit) {
                synchronized (MinimapWidget.class) {
                    if (!pokedexCatalogInit) {
                        pokedexCatalogInit = true;
                        pokedexCatalog = com.monmmo.client.z.e.c.a.a(com.monmmo.client.z.e.c.a, new java.io.File("."), null, null, 6, null);
                    }
                }
            }
            com.monmmo.client.z.e.c cat = pokedexCatalog;
            com.monmmo.client.z.e.c.f sp = cat != null ? cat.a(speciesId) : null;
            Map<?, ?> evMap = sp != null ? sp.i() : null;
            if (evMap != null && !evMap.isEmpty()) {
                String[] keys = new String[]{"hp", "atk", "def", "spa", "spd", "spe"};
                String[] labels = new String[]{"HP", "Atk", "Def", "SpA", "SpD", "Spe"};
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < keys.length; i++) {
                    Object valObj = evMap.get(keys[i]);
                    if (valObj instanceof Number) {
                        int amt = ((Number)valObj).intValue();
                        if (amt > 0) {
                            if (sb.length() > 0) {
                                sb.append(' ');
                            }
                            sb.append('+').append(amt).append(' ').append(labels[i]);
                        }
                    }
                }
                result = sb.toString();
            }
        } catch (Throwable ignored) {
        }
        synchronized (evYieldCache) {
            evYieldCache.put(speciesId, result);
        }
        return result;
    }

    private static m resolveAssetTables() {
        m tables = assetTables;
        if (tables != null) {
            return tables;
        }
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (app instanceof com.monmmo.client.aa) {
                if (!aaFieldLookedUp) {
                    aaFieldLookedUp = true;
                    try {
                        Field f = com.monmmo.client.aa.class.getDeclaredField("bk");
                        f.setAccessible(true);
                        aaBkField = f;
                    } catch (Throwable ignored) {
                    }
                }
                if (aaBkField != null) {
                    Object val = aaBkField.get(app);
                    if (val instanceof m) {
                        assetTables = (m)val;
                        return (m)val;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return null;
    }

    private static void collectLiveEntities(String character, int bank, int map, boolean showOrdinaryNpcs,
            List<LiveMarker> trainersOut, List<LiveMarker> playersOut,
            List<LiveMarker> npcsOut, List<LiveMarker> cutTreesOut, List<LiveMarker> pokeballsOut) {
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return;
            }
            if (!liveFieldsLookedUp) {
                liveFieldsLookedUp = true;
                try {
                    Class<?> aaCls = com.monmmo.client.aa.class;
                    Field fId = aaCls.getDeclaredField("af");
                    Field fBank = aaCls.getDeclaredField("bd");
                    Field fMap = aaCls.getDeclaredField("G");
                    Field fEntities = aaCls.getDeclaredField("ai");
                    Field fTrainers = aaCls.getDeclaredField("at");
                    fId.setAccessible(true);
                    fBank.setAccessible(true);
                    fMap.setAccessible(true);
                    fEntities.setAccessible(true);
                    fTrainers.setAccessible(true);
                    aaLocalIdField = fId;
                    aaBankField = fBank;
                    aaMapField = fMap;
                    aaEntitiesField = fEntities;
                    aaTrainersField = fTrainers;
                    try {
                        java.lang.reflect.Method mBank = aaCls.getDeclaredMethod("A");
                        java.lang.reflect.Method mMap = aaCls.getDeclaredMethod("B");
                        if (mBank.getReturnType() == Integer.TYPE && mMap.getReturnType() == Integer.TYPE) {
                            mBank.setAccessible(true);
                            mMap.setAccessible(true);
                            aaBankMethod = mBank;
                            aaMapMethod = mMap;
                        }
                    } catch (Throwable ignored) {
                    }
                } catch (Throwable ignored) {
                }
            }
            if (aaEntitiesField == null || aaBankField == null || aaMapField == null) {
                return;
            }
            int liveBank = aaBankField.getInt(app);
            int liveMap = aaMapField.getInt(app);
            Object entitiesObj = aaEntitiesField.get(app);
            if (!(entitiesObj instanceof Map)) {
                return;
            }
            Map<?, ?> entities = (Map<?, ?>)entitiesObj;
            Map<?, ?> trainers = null;
            if (aaTrainersField != null) {
                Object trainersObj = aaTrainersField.get(app);
                if (trainersObj instanceof Map) {
                    trainers = (Map<?, ?>)trainersObj;
                }
            }
            long localId = aaLocalIdField != null ? aaLocalIdField.getLong(app) : -1L;

            if (trainers != null && !trainers.isEmpty()) {
                for (Map.Entry<?, ?> entry : trainers.entrySet()) {
                    Object key = entry.getKey();
                    Object trInfo = entry.getValue();
                    if (key == null || trInfo == null) {
                        continue;
                    }
                    Object ent = entities.get(key);
                    if (ent == null || !ensureEntityMethods(ent) || !ensureTrainerMethods(trInfo)) {
                        continue;
                    }
                    if (!((Boolean)entMatchMapMethod.invoke(ent, liveBank, liveMap)).booleanValue()) {
                        continue;
                    }
                    if (key instanceof Number) {
                        rememberTrainer(character, bank, map, ((Number)key).longValue());
                    }
                    int tx = ((Integer)entPosXMethod.invoke(ent)).intValue();
                    int ty = ((Integer)entPosYMethod.invoke(ent)).intValue();
                    int facing = ((Integer)entFacingMethod.invoke(ent)).intValue();
                    int range = ((Integer)trainerRangeMethod.invoke(trInfo)).intValue();
                    trainersOut.add(new LiveMarker(tx, ty, facing, range));
                }
            }

            for (Map.Entry<?, ?> entry : entities.entrySet()) {
                Object key = entry.getKey();
                Object ent = entry.getValue();
                if (!(key instanceof Long) || ent == null) {
                    continue;
                }
                if (((Long)key).longValue() == localId) {
                    continue;
                }
                if (trainers != null && trainers.containsKey(key)) {
                    continue;
                }
                if (!ensureEntityMethods(ent)) {
                    continue;
                }
                if (!((Boolean)entMatchMapMethod.invoke(ent, bank, map)).booleanValue()) {
                    continue;
                }
                if (entSignMethod != null && entSignMethod.getReturnType() == Boolean.TYPE && ((Boolean)entSignMethod.invoke(ent)).booleanValue()) {
                    continue;
                }
                int px = ((Integer)entPosXMethod.invoke(ent)).intValue();
                int py = ((Integer)entPosYMethod.invoke(ent)).intValue();
                int sheet = entSpriteSheetMethod != null ? ((Integer)entSpriteSheetMethod.invoke(ent)).intValue() : -1;
                int sprId = entSpriteIdMethod != null ? ((Integer)entSpriteIdMethod.invoke(ent)).intValue() : -1;
                if ((sheet == 0 && sprId == 92) || (sheet == 1 && sprId == 59)) {
                    if (pokeballsOut != null) {
                        pokeballsOut.add(new LiveMarker(px, py, 0, 0));
                    }
                    continue;
                }
                if ((sheet == 0 && sprId == 95) || (sheet == 1 && sprId == 82)) {
                    if (cutTreesOut != null) {
                        cutTreesOut.add(new LiveMarker(px, py, 0, 0));
                    }
                    continue;
                }
                if (isSceneryObject(sheet, sprId)) {
                    continue;
                }
                String name = entNameMethod != null ? (String)entNameMethod.invoke(ent) : null;
                long objectId = entObjectIdMethod != null ? ((Long)entObjectIdMethod.invoke(ent)).longValue() : -1L;
                // Other players are spawned with a name and no NPC graphics/object ID.
                // Named local actors still have real overworld graphics and remain NPCs.
                if (objectId == 0L && sheet == 0 && sprId == 0 && name != null && !name.isEmpty()) {
                    playersOut.add(new LiveMarker(px, py, 0, 0));
                    continue;
                }
                if (wasTrainer(character, bank, map, ((Long)key).longValue())) {
                    // A won battle removes this NPC from the active trainer map.
                    // A rematch packet adds it again, so the active branch shows it.
                    continue;
                }
                if (showOrdinaryNpcs && npcsOut != null) {
                    npcsOut.add(new LiveMarker(px, py, 0, 0));
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static boolean isSceneryObject(int sheet, int spriteId) {
        // IDs from baked/sprites: Rock Smash rocks, signs and Snorlax.
        return (sheet == 0 && (spriteId == 96 || spriteId == 102 || spriteId == 103 || spriteId == 109))
            || (sheet == 1 && spriteId == 86);
    }

    private static String trainerKey(String character, int bank, int map, long entityId) {
        return "minimap.trainer." + character + '.' + bank + '.' + map + '.' + entityId;
    }

    private static Preferences trainerPreferences() {
        try {
            if (trainerMarkerPreferences == null && Gdx.app != null) {
                trainerMarkerPreferences = Gdx.app.getPreferences("monmmo-darkglass-hud");
            }
        } catch (RuntimeException ignored) {
            return null;
        }
        return trainerMarkerPreferences;
    }

    private static void rememberTrainer(String character, int bank, int map, long entityId) {
        if (character == null || character.isEmpty()) return;
        String key = trainerKey(character, bank, map, entityId);
        if (!knownTrainerKeys.add(key)) return;
        Preferences prefs = trainerPreferences();
        try {
            if (prefs != null && !prefs.getBoolean(key, false)) {
                prefs.putBoolean(key, true);
                prefs.flush();
            }
        } catch (RuntimeException ignored) {
            // The session cache still keeps defeated trainers hidden.
        }
    }

    private static boolean wasTrainer(String character, int bank, int map, long entityId) {
        if (character == null || character.isEmpty()) return false;
        String key = trainerKey(character, bank, map, entityId);
        if (knownTrainerKeys.contains(key)) return true;
        Preferences prefs = trainerPreferences();
        try {
            if (prefs == null || !prefs.getBoolean(key, false)) return false;
        } catch (RuntimeException ignored) {
            return false;
        }
        knownTrainerKeys.add(key);
        return true;
    }

    private static boolean ensureEntityMethods(Object ent) {
        Class<?> cls = ent.getClass();
        if (entityMethodsClass == cls && entMatchMapMethod != null) {
            return true;
        }
        try {
            try {
                entMatchMapMethod = cls.getMethod("b", Integer.TYPE, Integer.TYPE);
            } catch (Throwable ignored) {
                entMatchMapMethod = cls.getMethod("a", Integer.TYPE, Integer.TYPE);
            }
            entPosXMethod = cls.getMethod("b");
            entPosYMethod = cls.getMethod("c");
            entFacingMethod = cls.getMethod("d");
            entNameMethod = cls.getMethod("a");
            entSpriteSheetMethod = cls.getMethod("o");
            entSpriteIdMethod = cls.getMethod("p");
            entObjectIdMethod = cls.getMethod("n");
            entSignMethod = cls.getMethod("x");
            entityMethodsClass = cls;
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static boolean ensureTrainerMethods(Object trInfo) {
        Class<?> cls = trInfo.getClass();
        if (trainerMethodsClass == cls && trainerRangeMethod != null) {
            return true;
        }
        try {
            trainerRangeMethod = cls.getMethod("b");
            trainerMethodsClass = cls;
            return true;
        } catch (Throwable ignored) {
            return false;
        }
    }

    private static final class LiveMarker {
        final int x;
        final int y;
        final int facing;
        final int range;

        LiveMarker(int x, int y, int facing, int range) {
            this.x = x;
            this.y = y;
            this.facing = facing;
            this.range = range;
        }
    }

    public void dispose() {
        clearActiveBounds();
        for (Texture tex : this.textureCache.values()) {
            if (tex != null) {
                try {
                    tex.dispose();
                } catch (Throwable ignored) {
                }
            }
        }
        this.textureCache.clear();
    }

    private void ensureCatalogLoaded() {
        if (this.catalogLoaded) {
            return;
        }
        this.catalogLoaded = true;
        readMapsTsv();
        readFacilitiesTsv();
        readEncountersTsv();
    }

    private void readMapsTsv() {
        try (InputStream in = MinimapWidget.class.getResourceAsStream("/darkglass/minimap/maps.tsv")) {
            if (in == null) {
                return;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\t", -1);
                if (parts.length < 7) {
                    continue;
                }
                String key = parts[0];
                String displayName = formatMapTitle(parts[1]);
                String region = parts[2];
                float w = parseFloatSafe(parts[3]);
                float h = parseFloatSafe(parts[4]);
                String path = parts[5];
                String enc = parts[6];
                float ox = parts.length >= 9 ? parseFloatSafe(parts[7]) : 0.0f;
                float oy = parts.length >= 9 ? parseFloatSafe(parts[8]) : 0.0f;
                this.maps.put(key, new MapMeta(displayName, region, w, h, path, enc, ox, oy));
            }
        } catch (Throwable ignored) {
        }
    }

    private void readFacilitiesTsv() {
        try (InputStream in = MinimapWidget.class.getResourceAsStream("/darkglass/minimap/facilities.tsv")) {
            if (in == null) {
                return;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\t", -1);
                if (parts.length < 5) {
                    continue;
                }
                String mapKey = parts[0];
                String icon = parts[2];
                float x = parseFloatSafe(parts[3]);
                float y = parseFloatSafe(parts[4]);
                List<FacilityPin> list = this.facilities.get(mapKey);
                if (list == null) {
                    list = new ArrayList<FacilityPin>(4);
                    this.facilities.put(mapKey, list);
                }
                list.add(new FacilityPin(icon, x, y));
            }
        } catch (Throwable ignored) {
        }
    }

    private void readEncountersTsv() {
        try (InputStream in = MinimapWidget.class.getResourceAsStream("/darkglass/minimap/encounters.tsv")) {
            if (in == null) {
                return;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\t", -1);
                if (parts.length < 6) {
                    continue;
                }
                String mapKey = parts[0];
                boolean isSurf = "surf".equals(parts[1]);
                int speciesId = parseIntSafe(parts[2]);
                String name = parts[3];
                String detail = parts[4];
                String weight = formatWeight(parts[5]);
                List<EncounterEntry> list = this.encounters.get(mapKey);
                if (list == null) {
                    list = new ArrayList<EncounterEntry>(8);
                    this.encounters.put(mapKey, list);
                }
                list.add(new EncounterEntry(speciesId, name, detail, weight, isSurf));
            }
        } catch (Throwable ignored) {
        }
    }

    private Texture loadTexture(String relPath) {
        Texture cached = this.textureCache.get(relPath);
        if (cached != null) {
            return cached;
        }
        if (Boolean.TRUE.equals(this.missingAssets.get(relPath))) {
            return null;
        }
        try (InputStream in = MinimapWidget.class.getResourceAsStream("/darkglass/" + relPath)) {
            if (in == null) {
                this.missingAssets.put(relPath, Boolean.TRUE);
                return null;
            }
            byte[] bytes = readAllBytes(in);
            Pixmap pm = new Pixmap(bytes, 0, bytes.length);
            Texture tex = new Texture(pm);
            pm.dispose();
            Texture.TextureFilter filter = (tex.getWidth() <= 512 && tex.getHeight() <= 512)
                ? Texture.TextureFilter.Nearest
                : Texture.TextureFilter.Linear;
            tex.setFilter(filter, filter);
            while (this.textureCache.size() >= MAX_CACHED_TEXTURES) {
                Iterator<Map.Entry<String, Texture>> it = this.textureCache.entrySet().iterator();
                if (!it.hasNext()) {
                    break;
                }
                Texture evicted = it.next().getValue();
                it.remove();
                if (evicted != null) {
                    try {
                        evicted.dispose();
                    } catch (Throwable ignored) {
                    }
                }
            }
            this.textureCache.put(relPath, tex);
            return tex;
        } catch (Throwable t) {
            this.missingAssets.put(relPath, Boolean.TRUE);
            return null;
        }
    }

    private static byte[] readAllBytes(InputStream in) throws java.io.IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream(8192);
        byte[] buf = new byte[4096];
        int n;
        while ((n = in.read(buf)) != -1) {
            out.write(buf, 0, n);
        }
        return out.toByteArray();
    }

    private static float parseFloatSafe(String s) {
        try {
            return Float.parseFloat(s);
        } catch (Throwable ignored) {
            return 0.0f;
        }
    }

    private static int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s);
        } catch (Throwable ignored) {
            return 0;
        }
    }

    private static String formatWeight(String raw) {
        try {
            float v = Float.parseFloat(raw);
            if (v <= 0.0f) {
                return "";
            }
            int rounded = Math.round(v);
            if (Math.abs(v - (float)rounded) < 0.05f) {
                return String.valueOf(rounded);
            }
            return String.format(java.util.Locale.ROOT, "%.1f", v);
        } catch (Throwable ignored) {
            return "";
        }
    }

    private static boolean isSettlementMap(String title) {
        if (title == null || title.isEmpty()) {
            return false;
        }
        String words = " " + title.toLowerCase(java.util.Locale.ROOT) + " ";
        return words.contains(" city ") || words.contains(" town ") || words.contains(" village ");
    }

    private static String formatMapTitle(String raw) {
        if (raw == null || raw.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(raw.length() + 6);
        char prev = 0;
        for (int i = 0; i < raw.length(); i++) {
            char c = raw.charAt(i);
            if (c == '_') {
                if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ' ') {
                    sb.append(' ');
                }
                prev = c;
                continue;
            }
            if (i > 0 && Character.isUpperCase(c) && (Character.isLowerCase(prev) || (Character.isDigit(prev) && c != 'F'))) {
                if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ' ') {
                    sb.append(' ');
                }
            } else if (i > 0 && Character.isDigit(c) && Character.isLowerCase(prev)) {
                if (sb.length() > 0 && sb.charAt(sb.length() - 1) != ' ') {
                    sb.append(' ');
                }
            }
            sb.append(c);
            prev = c;
        }
        return sb.toString().trim();
    }

    private static String formatRegionTitle(String raw) {
        if (raw == null || raw.isEmpty()) {
            return "";
        }
        return Character.toUpperCase(raw.charAt(0)) + raw.substring(1).toLowerCase(java.util.Locale.ROOT);
    }

    private static String stripRegionSuffix(String raw) {
        if (raw == null || raw.isEmpty()) {
            return "";
        }
        int comma = raw.indexOf(',');
        return comma > 0 ? raw.substring(0, comma).trim() : raw;
    }
}
