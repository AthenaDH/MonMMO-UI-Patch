package com.monmmo.client.z.g;

import com.badlogic.gdx.Gdx;
import java.lang.reflect.Field;
import java.util.List;

/**
 * Tells the HUD whether a point is covered by an open Fluidity window (Bag, PC, Summary, ...).
 *
 * The HUD panels (dock, party rail, minimap, chat, tracker, trainer bar) take their input before the
 * window manager does, so without this check a press on a window that sits over a HUD panel went to the
 * panel underneath: its tabs and buttons fired and a drag moved the panel instead of the window.
 * Every HUD input handler asks {@link #covers(int, int)} first and lets the press fall through to the
 * window manager when a window is on top.
 */
public final class WindowOcclusion {
    private static Field windowsField;
    private static boolean lookedUp;

    private WindowOcclusion() {
    }

    /** The game's window manager, or null before the client has made it. */
    public static dt windows() {
        try {
            if (Gdx.app == null) {
                return null;
            }
            Object app = Gdx.app.getApplicationListener();
            if (!(app instanceof com.monmmo.client.aa)) {
                return null;
            }
            if (!lookedUp) {
                lookedUp = true;
                try {
                    Field f = com.monmmo.client.aa.class.getDeclaredField("gt");
                    f.setAccessible(true);
                    windowsField = f;
                } catch (Throwable ignored) {
                }
            }
            Object v = windowsField != null ? windowsField.get(app) : null;
            return v instanceof dt ? (dt) v : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    /** True when an open window covers this raw screen point (InputProcessor coordinates, y down). */
    public static boolean covers(int screenX, int screenY) {
        dt w = windows();
        if (w == null) {
            return false;
        }
        com.monmmo.client.z.l.a screen = w.J();
        if (screen == null) {
            return false;
        }
        return covers(w, screenX, screen.d() - screenY, screen);
    }

    /** True while any game window (Bag, PC, Market, a dialog with a text field, ...) is open. */
    public static boolean anyWindowOpen() {
        try {
            dt w = windows();
            return w != null && w.t();
        } catch (Throwable ignored) {
            return false;
        }
    }

    /** True when the pointer (raw screen position) is over an open window; for wheel events. */
    public static boolean coversPointer() {
        if (Gdx.input == null) {
            return false;
        }
        return covers(Gdx.input.getX(), Gdx.input.getY());
    }

    /** Same test in the window manager's own space (x right, y up from the bottom of {@code screen}). */
    public static boolean covers(dt w, float x, float y, com.monmmo.client.z.l.a screen) {
        try {
            if (w == null || screen == null || !w.t()) {
                return false;
            }
            com.monmmo.client.z.l.a pop = w.E();
            if (pop != null && pop.a(x, y)) {
                return true;
            }
            List rects = w.a(screen);
            for (int i = rects.size() - 1; i >= 0; i--) {
                Object r = rects.get(i);
                if (r instanceof com.monmmo.client.z.l.a && ((com.monmmo.client.z.l.a) r).a(x, y)) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }
}
