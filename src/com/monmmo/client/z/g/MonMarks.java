package com.monmmo.client.z.g;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.monmmo.client.ab.jd;
import com.monmmo.client.z.l;
import java.lang.reflect.Method;

/**
 * Shiny / alpha marks for the PC storage slots and the Summary screen.
 *
 * ag (PC) and bu (Summary) cannot be recompiled from their decompiled source, so
 * build/patch_mon_marks.py swaps one call in each class for a call to the static hooks here.
 * Icons: ui/darkglass/{shiny,alpha}-mark.png from the patch jar (assets/ui-marks); the patch jar
 * also ships a smaller ui/alpha-mark.png, which bu itself loads for the Summary alpha tag.
 */
public final class MonMarks {
    private static Texture shiny;
    private static Texture alpha;
    private static boolean loaded;
    private static Method agSlotOverlay;
    private static boolean agLookupFailed;

    private MonMarks() {
    }

    private static Texture load(String path) {
        try {
            if (!Gdx.files.classpath(path).exists()) {
                return null;
            }
            Texture t = new Texture(Gdx.files.classpath(path), true);
            t.setFilter(Texture.TextureFilter.MipMapLinearLinear, Texture.TextureFilter.Linear);
            return t;
        } catch (Throwable e) {
            return null;
        }
    }

    private static void ensureLoaded() {
        if (!loaded) {
            loaded = true;
            shiny = load("ui/darkglass/shiny-mark.png");
            alpha = load("ui/darkglass/alpha-mark.png");
        }
    }

    /** Replaces ag's per-slot overlay call: runs it, then draws the marks in the slot's top corners. */
    public static void pcSlot(ag pc, l batch, com.monmmo.client.z.l.a slot, jd mon, db theme) {
        callSlotOverlay(pc, batch, slot, mon, theme);
        if (mon == null || mon.q()) {
            return;
        }
        boolean isShiny = mon.o();
        boolean isAlpha = mon.r();
        if (!isShiny && !isAlpha) {
            return;
        }
        ensureLoaded();
        float size = Math.max(8.0f, Math.min(16.0f, Math.min(slot.c(), slot.d()) * 0.28f));
        float pad = Math.max(1.5f, size * 0.12f);
        float top = slot.e() - size - pad;
        if (isShiny && shiny != null) {
            batch.b(shiny, slot.a() + slot.c() - size - pad, top, size, size);
        }
        if (isAlpha && alpha != null) {
            batch.b(alpha, slot.a() + pad, top, size, size);
        }
    }

    private static void callSlotOverlay(ag pc, l batch, com.monmmo.client.z.l.a slot, jd mon, db theme) {
        if (agSlotOverlay == null && !agLookupFailed) {
            try {
                Method m = ag.class.getDeclaredMethod("a", l.class, com.monmmo.client.z.l.a.class, jd.class, db.class);
                m.setAccessible(true);
                agSlotOverlay = m;
            } catch (Throwable e) {
                agLookupFailed = true;
            }
        }
        if (agSlotOverlay == null) {
            return;
        }
        try {
            agSlotOverlay.invoke(pc, batch, slot, mon, theme);
        } catch (java.lang.reflect.InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof RuntimeException) {
                throw (RuntimeException) cause;
            }
            if (cause instanceof Error) {
                throw (Error) cause;
            }
            throw new RuntimeException(cause);
        } catch (IllegalAccessException e) {
            agLookupFailed = true;
            agSlotOverlay = null;
        }
    }

    /** Replaces the Summary's shiny star: draws the shiny icon in the same 20x20 tag cell as the alpha icon. */
    public static void summaryShiny(de painter, l batch, de.a frame, float x, float y, float size, Color color) {
        ensureLoaded();
        if (shiny == null) {
            painter.a(batch, frame, x, y, size, color);
            return;
        }
        com.monmmo.client.z.l.a cell = frame.a(x - 2.0f, y - 2.0f, size + 4.0f, size + 4.0f);
        batch.b(shiny, cell.a(), cell.b(), cell.c(), cell.d());
    }
}
