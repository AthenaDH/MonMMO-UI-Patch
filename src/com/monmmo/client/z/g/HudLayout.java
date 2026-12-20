package com.monmmo.client.z.g;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputMultiplexer;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.Preferences;
import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.a;
import java.lang.reflect.Field;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Shared HUD positioning, sizing, and lock ("PIN") controls.
 * Unpinned panels can be dragged directly and resized at their edges/corners;
 * pinned panels lock position and size cleanly until unpinned.
 */
public final class HudLayout {
    private static final Map<String, Panel> panels = new LinkedHashMap<>();
    private static final Color FILL = new Color(0.082f, 0.098f, 0.180f, 0.94f);
    private static final Color FILL_PINNED = new Color(0.243f, 0.192f, 0.408f, 0.95f);
    private static final Color EDGE = new Color(0.475f, 0.498f, 0.627f, 0.88f);
    private static final Color ACTIVE = new Color(0.741f, 0.604f, 1.000f, 1.0f);
    private static final Color GOLD = new Color(1.000f, 0.855f, 0.408f, 1.0f);
    private static final Color TEXT = new Color(0.850f, 0.875f, 0.960f, 1.0f);
    private static final Color GRIP_IDLE = new Color(0.580f, 0.620f, 0.780f, 0.65f);
    private static final Color TIP_FILL = new Color(0.075f, 0.090f, 0.170f, 0.96f);

    private static final float PIN_W = 22.0f;
    private static final float PIN_H = 18.0f;
    private static final float GRIP_HIT = 14.0f;
    private static final float TAP_THRESHOLD = 5.0f;

    private static Preferences preferences;
    private static Panel dragging;
    private static Panel pendingTap;
    private static Panel resizingScale;
    private static int activePointer = -1;
    private static int pinPointer = -1;
    private static int pendingButton = 0;
    private static int downRawX, downRawY;
    private static float startX, startY, panelX, panelTop;
    private static float startScale = 1.0f;
    private static boolean moved;
    private static boolean nativeCapture;
    private static boolean replayingTap;
    private static InputMultiplexer installedOn;
    private static boolean installedInHq;
    private static volatile boolean hqLookedUp;
    private static volatile Field hqField;
    private static float hoverUiX = -1.0f;
    private static float hoverUiY = -1.0f;
    private static volatile float currentViewportW = 1280.0f;
    private static volatile float currentViewportH = 720.0f;
    private static boolean instantStringsLoaded = false;
    private static boolean instantDialogueEnabled = false;
    private static boolean instantBattleTextEnabled = false;
    private static boolean autoTalkEnabled = false;

    private HudLayout() {}

    private static volatile com.monmmo.client.z.s chat;

    /** The chat box registers itself so the G hotkey can tell when the player is typing. */
    public static void registerChat(com.monmmo.client.z.s s) {
        chat = s;
    }

    private static boolean typingOrWindowOpen() {
        try {
            com.monmmo.client.z.s c = chat;
            if (c != null && c.a()) {
                return true;
            }
        } catch (Throwable ignored) {
        }
        return WindowOcclusion.anyWindowOpen();
    }

    private static final class Panel {
        final String id;
        boolean loaded, custom, pinned, directDragScale;
        float x, top, viewportW, viewportH;
        float refW = 1280.0f;
        float refH = 720.0f;
        float lastW = 0.0f;
        float lastH = 0.0f;
        float scale = 1.0f;
        float w = -1.0f;
        float h = -1.0f;
        // size of the panel when x/top were saved, so a resized window can keep it at the same edge distance
        float pw = -1.0f;
        float ph = -1.0f;
        a bounds;
        long renderedAt;

        Panel(String id) {
            this.id = id;
        }

        String preferenceKey() {
            return id.equals("minimap") || id.equals("encounters") ? id + ".split" : id;
        }
    }

    private static Panel panel(String id) {
        Panel p = panels.get(id);
        if (p == null) {
            p = new Panel(id);
            panels.put(id, p);
        }
        if (!p.loaded && Gdx.app != null) {
            if (preferences == null) {
                preferences = Gdx.app.getPreferences("monmmo-darkglass-hud");
            }
            if (preferences != null) {
                String k = p.preferenceKey();
                p.custom = preferences.getBoolean(k + ".custom", false);
                p.pinned = preferences.getBoolean(k + ".pinned", false);
                p.x = preferences.getFloat(k + ".x", 14f);
                p.top = preferences.getFloat(k + ".top", 660f);
                p.refW = preferences.getFloat(k + ".refW", 1280f);
                p.refH = preferences.getFloat(k + ".refH", 720f);
                p.scale = clamp(preferences.getFloat(k + ".scale", 1.0f), 0.72f, 1.75f);
                p.w = preferences.getFloat(k + ".w", -1.0f);
                p.h = preferences.getFloat(k + ".h", -1.0f);
                p.pw = preferences.getFloat(k + ".pw", -1.0f);
                p.ph = preferences.getFloat(k + ".ph", -1.0f);
                p.loaded = true;
            }
        }
        return p;
    }

    public static boolean isPinned(String id) { return panel(id).pinned; }

    public static boolean hasPosition(String id) { return panel(id).custom; }

    public static a bounds(String id) { return panel(id).bounds; }

    private static void ensureInstantStringsLoaded() {
        if (!instantStringsLoaded && Gdx.app != null) {
            instantStringsLoaded = true;
            if (preferences == null) {
                preferences = Gdx.app.getPreferences("monmmo-darkglass-hud");
            }
            if (preferences != null) {
                boolean legacy = preferences.getBoolean("instant.strings", false);
                instantDialogueEnabled = preferences.getBoolean("instant.dialogue", legacy);
                instantBattleTextEnabled = preferences.getBoolean("instant.battle", legacy);
                autoTalkEnabled = preferences.getBoolean("instant.autotalk", false);
            }
        }
    }

    public static boolean isInstantDialogue() {
        ensureInstantStringsLoaded();
        return instantDialogueEnabled;
    }

    public static boolean isInstantBattleText() {
        ensureInstantStringsLoaded();
        com.monmmo.client.z.b.an.a.a(instantBattleTextEnabled);
        return instantBattleTextEnabled;
    }

    public static boolean isAutoTalk() {
        ensureInstantStringsLoaded();
        return autoTalkEnabled;
    }

    public static boolean isInstantStrings() {
        return isInstantDialogue() || isInstantBattleText() || isAutoTalk();
    }

    public static void setInstantDialogue(boolean enabled) {
        ensureInstantStringsLoaded();
        instantDialogueEnabled = enabled;
        saveInstantStrings();
    }

    public static void setInstantBattleText(boolean enabled) {
        ensureInstantStringsLoaded();
        instantBattleTextEnabled = enabled;
        saveInstantStrings();
    }

    public static void setAutoTalk(boolean enabled) {
        ensureInstantStringsLoaded();
        autoTalkEnabled = enabled;
        if (enabled) {
            instantDialogueEnabled = true;
            instantBattleTextEnabled = true;
        }
        saveInstantStrings();
    }

    public static void setInstantStrings(boolean enabled) {
        ensureInstantStringsLoaded();
        instantDialogueEnabled = enabled;
        instantBattleTextEnabled = enabled;
        if (!enabled) {
            autoTalkEnabled = false;
        }
        saveInstantStrings();
    }

    private static void saveInstantStrings() {
        com.monmmo.client.z.b.an.a.a(instantBattleTextEnabled);
        if (preferences == null && Gdx.app != null) {
            preferences = Gdx.app.getPreferences("monmmo-darkglass-hud");
        }
        if (preferences != null) {
            preferences.putBoolean("instant.dialogue", instantDialogueEnabled);
            preferences.putBoolean("instant.battle", instantBattleTextEnabled);
            preferences.putBoolean("instant.autotalk", autoTalkEnabled);
            preferences.flush();
        }
    }

    public static float viewportScale() {
        return viewportScale(currentViewportW, currentViewportH);
    }

    public static float viewportScale(float vw, float vh) {
        if (vw <= 0.0f || vh <= 0.0f) {
            return 1.0f;
        }
        return clamp(Math.min(vw / 1280.0f, vh / 720.0f), 0.58f, 1.0f);
    }

    public static float getScale(String id) {
        return panel(id).scale * viewportScale();
    }

    /**
     * Saved sizes follow the UI scale, which is what the text inside a panel follows. Scaling them with the raw
     * window size made a panel sized in a big window come back half as wide in a small one, with the same font,
     * so its contents got squashed (encounters drawer, party rail). Each panel clamps the result to the window.
     */
    private static float sizeFactor(Panel p) {
        if (p.refW <= 0.0f || p.refH <= 0.0f || currentViewportW <= 0.0f || currentViewportH <= 0.0f) {
            return 1.0f;
        }
        float before = viewportScale(p.refW, p.refH);
        return before > 0.0f ? viewportScale(currentViewportW, currentViewportH) / before : 1.0f;
    }

    public static float getWidth(String id) {
        Panel p = panel(id);
        if (p.w <= 0.0f) {
            return p.w;
        }
        return Math.min(p.w * sizeFactor(p), Math.max(40.0f, currentViewportW - 16.0f));
    }

    public static float getHeight(String id) {
        Panel p = panel(id);
        if (p.h <= 0.0f) {
            return p.h;
        }
        return Math.min(p.h * sizeFactor(p), Math.max(40.0f, currentViewportH - 38.0f));
    }

    public static void setScale(String id, float scale) {
        Panel p = panel(id);
        p.scale = clamp(scale, 0.72f, 1.75f);
        save(p);
    }

    public static void setSize(String id, float w, float h) {
        Panel p = panel(id);
        p.w = w;
        p.h = h;
        if (p.custom && p.bounds != null && p.viewportW > 0.0f && Math.abs(p.viewportW - p.refW) + Math.abs(p.viewportH - p.refH) > 1.0f) {
            // the saved position belongs to the old window size: re-base it on where the panel is now
            p.x = p.bounds.a();
            p.top = p.bounds.e();
        }
        if (p.viewportW > 0.0f && p.viewportH > 0.0f) {
            p.refW = p.viewportW;
            p.refH = p.viewportH;
        }
        save(p);
    }

    public static void setPosition(String id, float x, float top) {
        Panel p = panel(id);
        p.custom = true;
        if (p.viewportW > 0f && p.bounds != null) {
            p.x = clamp(x, 8f, p.viewportW - p.bounds.c() - 8f);
            p.top = clamp(top, p.bounds.d() + 8f, p.viewportH - 22f);
            p.refW = p.viewportW;
            p.refH = p.viewportH;
        } else {
            p.x = x;
            p.top = top;
        }
        save(p);
    }

    public static void hide(String id) {
        Panel p = panel(id);
        p.bounds = null;
        p.renderedAt = 0;
        if (dragging == p || pendingTap == p || resizingScale == p) {
            save(p);
            dragging = null;
            pendingTap = null;
            resizingScale = null;
            activePointer = -1;
            nativeCapture = false;
        }
    }

    public static a place(String id, a defaults, float viewportW, float viewportH) {
        return placeInternal(id, defaults, viewportW, viewportH, false);
    }

    public static a placeScalable(String id, a defaults, float viewportW, float viewportH) {
        return placeInternal(id, defaults, viewportW, viewportH, true);
    }

    private static a placeInternal(String id, a defaults, float viewportW, float viewportH, boolean directDragScale) {
        Panel p = panel(id);
        p.directDragScale = directDragScale;
        currentViewportW = viewportW;
        currentViewportH = viewportH;
        p.viewportW = viewportW;
        p.viewportH = viewportH;
        float w = Math.min(defaults.c(), Math.max(1f, viewportW - 16f));
        float h = Math.min(defaults.d(), Math.max(1f, viewportH - 38f));
        float rawX = defaults.a();
        float rawTop = defaults.e();
        if (p.custom) {
            float k = 1.0f;
            if (p.refW > 0.0f && p.refH > 0.0f) {
                float before = viewportScale(p.refW, p.refH);
                k = before > 0.0f ? viewportScale(viewportW, viewportH) / before : 1.0f;
            }
            float savedW = p.pw > 0.0f ? p.pw : (p.lastW > 0.0f ? p.lastW : w);
            float savedH = p.ph > 0.0f ? p.ph : (p.lastH > 0.0f ? p.lastH : h);
            if (p.refW > 0.0f && Math.abs(viewportW - p.refW) > 1.0f) {
                float cx = (p.x + savedW * 0.5f) / p.refW;
                if (cx < 0.36f) {
                    rawX = Math.max(8.0f, p.x) * k;
                } else if (cx > 0.64f) {
                    float rightMargin = Math.max(8.0f, p.refW - (p.x + savedW)) * k;
                    rawX = viewportW - w - rightMargin;
                } else {
                    rawX = cx * viewportW - w * 0.5f;
                }
            } else {
                rawX = p.x;
            }
            if (p.refH > 0.0f && Math.abs(viewportH - p.refH) > 1.0f) {
                float cy = (p.top - savedH * 0.5f) / p.refH;
                if (cy > 0.64f) {
                    float topMargin = Math.max(22.0f, p.refH - p.top) * k;
                    rawTop = viewportH - topMargin;
                } else if (cy < 0.36f) {
                    float bottomMargin = Math.max(8.0f, p.top - savedH) * k;
                    rawTop = bottomMargin + h;
                } else {
                    rawTop = cy * viewportH + h * 0.5f;
                }
            } else {
                rawTop = p.top;
            }
        }
        float x = clamp(rawX, 8f, viewportW - w - 8f);
        float top = clamp(rawTop, h + 8f, viewportH - 22f);
        p.lastW = w;
        p.lastH = h;
        p.bounds = new a(x, top - h, w, h);
        p.renderedAt = System.nanoTime();
        installInput();
        return p.bounds;
    }

    private static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(value, Math.max(min, max)));
    }

    private static a pinBounds(Panel p) {
        float px = clamp(p.bounds.f() - PIN_W, 4f, Math.max(4f, p.viewportW - PIN_W - 4f));
        float py = clamp(p.bounds.e() + 2f, 4f, Math.max(4f, p.viewportH - PIN_H - 4f));
        return new a(px, py, PIN_W, PIN_H);
    }

    private static a scaleGripBounds(Panel p) {
        float gx = Math.max(p.bounds.a(), p.bounds.f() - GRIP_HIT);
        float gy = p.bounds.b();
        return new a(gx, gy, Math.min(GRIP_HIT, p.bounds.c()), Math.min(GRIP_HIT, p.bounds.d()));
    }

    public static void drawControls(l renderer, String id) {
        Panel p = panel(id);
        if (p.bounds == null) {
            return;
        }
        // Bottom-right resize grip indicator for unpinned scalable bars
        if (!p.pinned && p.directDragScale) {
            a grip = scaleGripBounds(p);
            boolean gripHot = resizingScale == p || (hoverUiX >= 0f && grip.a(hoverUiX, hoverUiY));
            Color gripCol = gripHot ? ACTIVE : GRIP_IDLE;
            float rx = p.bounds.f() - 5.0f;
            float by = p.bounds.b() + 5.0f;
            renderer.c(gripCol, rx, by, 1.35f);
            renderer.c(gripCol, rx - 3.6f, by, 1.1f);
            renderer.c(gripCol, rx, by + 3.6f, 1.1f);
        }

        a pin = pinBounds(p);
        boolean pinHot = hoverUiX >= 0f && pin.a(hoverUiX, hoverUiY);
        Color bg = p.pinned ? FILL_PINNED : FILL;
        Color border = (p.pinned || pinHot) ? ACTIVE : EDGE;
        renderer.a(bg, border, pin.a(), pin.b(), pin.c(), pin.d(), 5f, p.pinned || pinHot ? 1.1f : 0.85f);

        // Draw crisp vector pushpin icon inside chip
        float cx = pin.a() + pin.c() * 0.5f;
        float cy = pin.b() + pin.d() * 0.5f;
        Color iconCol = p.pinned ? GOLD : (pinHot ? ACTIVE : TEXT);
        if (p.pinned) {
            renderer.c(iconCol, cx, cy + 2.6f, 2.7f);
            renderer.a(iconCol, cx - 3.2f, cy - 0.6f, 6.4f, 1.5f);
            renderer.a(iconCol, cx - 0.65f, cy - 4.8f, 1.3f, 4.4f);
        } else {
            renderer.c(iconCol, cx + 1.5f, cy + 2.2f, 2.3f);
            renderer.a(iconCol, cx - 2.6f, cy - 1.2f, 5.2f, 1.2f);
            renderer.c(iconCol, cx - 2.2f, cy - 3.8f, 1.0f);
        }

        if (pinHot && dragging == null && resizingScale == null) {
            String tip = p.pinned ? "Pinned" : "Pin";
            float tipScale = 0.68f;
            float tw = renderer.a(tip, tipScale) + 10f;
            float th = renderer.a(tipScale) + 6f;
            float tx = clamp(pin.a() + pin.c() * 0.5f - tw * 0.5f, 4f, p.viewportW - tw - 4f);
            float ty = pin.b() - th - 4f;
            if (ty < 4f) ty = pin.e() + 4f;
            a tipRect = new a(tx, ty, tw, th);
            renderer.a(TIP_FILL, border, tx, ty, tw, th, 5f, 0.9f);
            renderer.c(p.pinned ? GOLD : TEXT, tip, tx + tw * 0.5f, dj.a.a(renderer, tipRect, tipScale), tipScale);
        }
    }

    public static boolean touchDown(float x, float y, int pointer, int button) {
        if (replayingTap || button != 0 || activePointer != -1 || pinPointer != -1) {
            return false;
        }
        long now = System.nanoTime();
        Panel[] order = panels.values().toArray(new Panel[0]);
        for (int i = order.length - 1; i >= 0; i--) {
            Panel p = order[i];
            if (p.bounds == null || now - p.renderedAt > 500000000L) {
                continue;
            }
            if (pinBounds(p).a(x, y)) {
                p.pinned = !p.pinned;
                p.custom = true;
                p.x = p.bounds.a();
                p.top = p.bounds.e();
                p.refW = p.viewportW;
                p.refH = p.viewportH;
                save(p);
                pinPointer = pointer;
                return true;
            }
        }
        for (int i = order.length - 1; i >= 0; i--) {
            Panel p = order[i];
            if (p.bounds == null || !p.directDragScale || p.pinned || now - p.renderedAt > 500000000L) {
                continue;
            }
            if (!p.bounds.a(x, y)) {
                continue;
            }
            if (scaleGripBounds(p).a(x, y)) {
                resizingScale = p;
                startScale = p.scale;
                startX = x;
                startY = y;
                panelX = p.bounds.a();
                panelTop = p.bounds.e();
                activePointer = pointer;
                nativeCapture = false;
                return true;
            }
            pendingTap = p;
            moved = false;
            startX = x;
            startY = y;
            panelX = p.bounds.a();
            panelTop = p.bounds.e();
            activePointer = pointer;
            pendingButton = button;
            nativeCapture = false;
            return true;
        }
        return false;
    }

    public static boolean beginMove(String id, float x, float y, int pointer) {
        return beginMove(id, x, y, pointer, 0);
    }

    public static boolean beginMove(String id, float x, float y, int pointer, int button) {
        if (button != 0) {
            return false;
        }
        Panel p = panel(id);
        if (p.bounds == null || p.pinned || activePointer != -1) {
            return false;
        }
        dragging = p;
        pendingTap = null;
        resizingScale = null;
        moved = true;
        nativeCapture = true;
        activePointer = pointer;
        startX = x;
        startY = y;
        panelX = p.bounds.a();
        panelTop = p.bounds.e();
        return true;
    }

    public static boolean touchDragged(float x, float y, int pointer) {
        if (pointer == pinPointer && pinPointer != -1) {
            return true;
        }
        if (pointer != activePointer || activePointer == -1) {
            return false;
        }
        if (resizingScale != null && !resizingScale.pinned) {
            float dx = x - startX;
            float dy = startY - y;
            float delta = (dx + dy) * 0.5f;
            resizingScale.custom = true;
            resizingScale.x = clamp(panelX, 8f, Math.max(8f, resizingScale.viewportW - 32f));
            resizingScale.top = clamp(panelTop, 32f, Math.max(32f, resizingScale.viewportH - 22f));
            resizingScale.refW = resizingScale.viewportW;
            resizingScale.refH = resizingScale.viewportH;
            resizingScale.scale = clamp(startScale + delta / 110.0f, 0.72f, 1.75f);
            return true;
        }
        if (pendingTap != null && !pendingTap.pinned) {
            if (Math.abs(x - startX) + Math.abs(y - startY) > TAP_THRESHOLD) {
                moved = true;
                dragging = pendingTap;
                pendingTap = null;
            }
        }
        if (dragging != null && !dragging.pinned) {
            moved = true;
            dragging.custom = true;
            dragging.x = clamp(panelX + x - startX, 8f, dragging.viewportW - dragging.bounds.c() - 8f);
            dragging.top = clamp(panelTop + y - startY, dragging.bounds.d() + 8f, dragging.viewportH - 22f);
            dragging.refW = dragging.viewportW;
            dragging.refH = dragging.viewportH;
        }
        return true;
    }

    public static boolean touchUp(int screenX, int screenY, int pointer, int button) {
        if (button != 0) {
            return false;
        }
        if (pointer == pinPointer && pinPointer != -1) {
            pinPointer = -1;
            return true;
        }
        if (pointer != activePointer || activePointer == -1) {
            return false;
        }
        if (resizingScale != null) {
            save(resizingScale);
            resizingScale = null;
            activePointer = -1;
            nativeCapture = false;
            return true;
        }
        if (pendingTap != null) {
            Panel tapPanel = pendingTap;
            boolean wasMoved = moved;
            int rx = downRawX;
            int ry = downRawY;
            int btn = pendingButton;
            pendingTap = null;
            dragging = null;
            moved = false;
            activePointer = -1;
            nativeCapture = false;
            if (!wasMoved && tapPanel != null) {
                InputProcessor target = installedOn != null ? installedOn : (Gdx.input != null ? Gdx.input.getInputProcessor() : null);
                if (target != null) {
                    replayingTap = true;
                    try {
                        target.touchDown(rx, ry, pointer, btn);
                        target.touchUp(screenX, screenY, pointer, btn);
                    } finally {
                        replayingTap = false;
                    }
                }
            }
            return true;
        }
        if (dragging != null) {
            save(dragging);
        }
        dragging = null;
        moved = false;
        activePointer = -1;
        nativeCapture = false;
        return true;
    }

    public static boolean touchUp(int pointer, int button) {
        return touchUp(downRawX, downRawY, pointer, button);
    }

    private static void save(Panel p) {
        if (preferences == null) {
            return;
        }
        String k = p.preferenceKey();
        preferences.putBoolean(k + ".custom", p.custom);
        preferences.putBoolean(k + ".pinned", p.pinned);
        preferences.putFloat(k + ".x", p.x);
        preferences.putFloat(k + ".top", p.top);
        preferences.putFloat(k + ".refW", p.refW);
        preferences.putFloat(k + ".refH", p.refH);
        preferences.putFloat(k + ".scale", p.scale);
        preferences.putFloat(k + ".w", p.w);
        preferences.putFloat(k + ".h", p.h);
        if (p.bounds != null) {
            p.pw = p.bounds.c();
            p.ph = p.bounds.d();
        }
        preferences.putFloat(k + ".pw", p.pw);
        preferences.putFloat(k + ".ph", p.ph);
        preferences.flush();
    }

    private static final InputAdapter input = new InputAdapter() {
        private float x(int screenX) {
            float gw = installedInHq
                ? com.monmmo.client.z.cy.a.e()
                : (Gdx.graphics != null && Gdx.graphics.getWidth() > 0 ? (float) Gdx.graphics.getWidth() : 1280f);
            return screenX * inputViewport(true) / Math.max(1f, gw);
        }

        private float y(int screenY) {
            float gh = installedInHq
                ? com.monmmo.client.z.cy.a.d()
                : (Gdx.graphics != null && Gdx.graphics.getHeight() > 0 ? (float) Gdx.graphics.getHeight() : 720f);
            return (gh - screenY) * inputViewport(false) / Math.max(1f, gh);
        }

        public boolean touchDown(int x, int y, int pointer, int button) {
            if (replayingTap) {
                return EncounterTracker.handleTouchDown(x(x), y(y), button);
            }
            if (Gdx.app != null && Gdx.app.getApplicationListener() instanceof com.monmmo.client.aa) {
                com.monmmo.client.aa client = (com.monmmo.client.aa) Gdx.app.getApplicationListener();
                com.monmmo.client.m.h picker = com.monmmo.client.aa.bQ(client);
                if (picker != null && picker.d()) {
                    return false;
                }
            }
            if (WindowOcclusion.covers(x, y)) {
                return false;
            }
            downRawX = x;
            downRawY = y;
            float ux = x(x);
            float uy = y(y);
            if (HudLayout.touchDown(ux, uy, pointer, button)) {
                return true;
            }
            return EncounterTracker.handleTouchDown(ux, uy, button);
        }

        public boolean touchDragged(int x, int y, int pointer) {
            return HudLayout.touchDragged(x(x), y(y), pointer);
        }

        public boolean touchUp(int x, int y, int pointer, int button) {
            if (replayingTap) {
                return false;
            }
            boolean forward = nativeCapture;
            return HudLayout.touchUp(x, y, pointer, button) && !forward;
        }

        public boolean touchCancelled(int x, int y, int pointer, int button) {
            if (replayingTap) {
                return false;
            }
            boolean forward = nativeCapture;
            return HudLayout.touchUp(x, y, pointer, button) && !forward;
        }

        public boolean mouseMoved(int x, int y) {
            hoverUiX = x(x);
            hoverUiY = y(y);
            return false;
        }

        public boolean keyDown(int keycode) {
            // G opens and closes the minimap (not while typing in chat or while a window is open)
            if (keycode == com.badlogic.gdx.Input.Keys.G && !typingOrWindowOpen()) {
                MinimapWidget.toggleHidden();
                return true;
            }
            return false;
        }

        public boolean scrolled(float amountX, float amountY) {
            if (WindowOcclusion.coversPointer()) {
                return false;
            }
            return EncounterTracker.handleScrolled(hoverUiX, hoverUiY, amountY);
        }
    };

    private static float inputViewport(boolean width) {
        if (dragging != null) return width ? dragging.viewportW : dragging.viewportH;
        if (resizingScale != null) return width ? resizingScale.viewportW : resizingScale.viewportH;
        if (pendingTap != null) return width ? pendingTap.viewportW : pendingTap.viewportH;
        Panel newest = null;
        for (Panel p : panels.values()) {
            if (p.bounds != null && (newest == null || p.renderedAt > newest.renderedAt)) {
                newest = p;
            }
        }
        return newest != null ? (width ? newest.viewportW : newest.viewportH) : 1f;
    }

    public static void ensureInputInstalled() {
        installInput();
    }

    private static void installInput() {
        try {
            if (Gdx.app != null && Gdx.app.getApplicationListener() instanceof com.monmmo.client.aa) {
                if (!hqLookedUp) {
                    hqLookedUp = true;
                    try {
                        Field f = com.monmmo.client.aa.class.getDeclaredField("hQ");
                        f.setAccessible(true);
                        hqField = f;
                    } catch (Throwable ignored) {
                    }
                }
                if (hqField != null) {
                    Object val = hqField.get(Gdx.app.getApplicationListener());
                    if (val instanceof InputMultiplexer) {
                        InputMultiplexer hq = (InputMultiplexer) val;
                        installedInHq = true;
                        if (hq != installedOn) {
                            if (installedOn != null) {
                                installedOn.removeProcessor(input);
                            }
                            installedOn = hq;
                            hq.removeProcessor(input);
                            hq.addProcessor(0, input);
                        } else if (!hq.getProcessors().contains(input, true)) {
                            hq.addProcessor(0, input);
                        }
                        return;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        installedInHq = false;
        if (Gdx.input == null) {
            return;
        }
        InputProcessor current = Gdx.input.getInputProcessor();
        if (current == null || current == installedOn) {
            return;
        }
        if (installedOn != null) {
            installedOn.removeProcessor(input);
        }
        if (current instanceof InputMultiplexer) {
            installedOn = (InputMultiplexer) current;
            installedOn.removeProcessor(input);
            installedOn.addProcessor(0, input);
        } else {
            installedOn = new InputMultiplexer(input, current);
            Gdx.input.setInputProcessor(installedOn);
        }
    }
}
