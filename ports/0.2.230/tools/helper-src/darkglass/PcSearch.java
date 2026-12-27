package darkglass;

import com.badlogic.gdx.graphics.Color;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Collection;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

public final class PcSearch {
    private static final WeakHashMap<Object, State> STATES = new WeakHashMap<Object, State>();
    private static final Color FILL_BG = new Color(0.055f, 0.068f, 0.125f, 0.92f);
    private static final Color BORDER_IDLE = new Color(0.360f, 0.300f, 0.640f, 0.72f);
    private static final Color BORDER_FOCUS = new Color(0.298f, 0.788f, 0.941f, 0.95f);
    private static final Color TEXT_HI = new Color(0.950f, 0.960f, 1.000f, 1.0f);
    private static final Color TEXT_MUTED = new Color(0.620f, 0.650f, 0.780f, 0.90f);
    private static final Color MATCH_FILL = new Color(0.298f, 0.788f, 0.941f, 0.18f);
    private static final Color DIM_OVERLAY = new Color(0.030f, 0.040f, 0.080f, 0.68f);

    private static final class State {
        final StringBuilder query = new StringBuilder();
        boolean focused;
        float sx, sy, sw, sh;
        float cx, cy, cw, ch;
        boolean hasSearch, hasClear;
        String countKey, countText;
        long countAt;
        boolean countHere;
    }

    private PcSearch() {}

    private static synchronized State state(Object ag) {
        State s = STATES.get(ag);
        if (s == null) {
            s = new State();
            STATES.put(ag, s);
        }
        return s;
    }

    private static Object getField(Object obj, String name) {
        try {
            Field f = obj.getClass().getDeclaredField(name);
            f.setAccessible(true);
            return f.get(obj);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static boolean getBool(Object obj, String name) {
        Object v = getField(obj, name);
        return v instanceof Boolean && (Boolean) v;
    }

    private static float callFloat(Object obj, String method) {
        try {
            Object v = obj.getClass().getMethod(method).invoke(obj);
            return v instanceof Number ? ((Number) v).floatValue() : 0f;
        } catch (Throwable ignored) {
            return 0f;
        }
    }

    private static float measureW(Object l2, String text, float scale) {
        try {
            Object v = l2.getClass().getMethod("a", String.class, float.class).invoke(l2, text, scale);
            return v instanceof Number ? ((Number) v).floatValue() : text.length() * 6f * scale;
        } catch (Throwable ignored) {
            return text.length() * 6f * scale;
        }
    }

    private static float lineH(Object l2, float scale) {
        try {
            Object v = l2.getClass().getMethod("b", float.class).invoke(l2, scale);
            return v instanceof Number ? ((Number) v).floatValue() : 10f * scale;
        } catch (Throwable ignored) {
            return 10f * scale;
        }
    }

    private static void drawRect(Object l2, Color fill, Color border, float x, float y, float w, float h, float r, float stroke) {
        try {
            l2.getClass().getMethod("a", Color.class, Color.class, float.class, float.class, float.class, float.class, float.class, float.class)
                .invoke(l2, fill, border, x, y, w, h, r, stroke);
        } catch (Throwable ignored) {}
    }

    private static void fillRect(Object l2, Color fill, float x, float y, float w, float h, float r) {
        try {
            l2.getClass().getMethod("a", Color.class, float.class, float.class, float.class, float.class, float.class)
                .invoke(l2, fill, x, y, w, h, r);
        } catch (Throwable ignored) {}
    }

    private static void drawText(Object l2, Color col, String text, float x, float y, float scale) {
        try {
            l2.getClass().getMethod("a", Color.class, String.class, float.class, float.class, float.class)
                .invoke(l2, col, text, x, y, scale);
        } catch (Throwable ignored) {}
    }

    private static boolean matches(Object tables, Object mon, String qLower) {
        if (mon == null || qLower.isEmpty()) return true;
        try {
            if (tables != null) {
                Object name = tables.getClass().getMethod("a", mon.getClass()).invoke(tables, mon);
                if (name != null && name.toString().toLowerCase(Locale.ROOT).contains(qLower)) return true;
                int spId = ((Number) mon.getClass().getMethod("d").invoke(mon)).intValue();
                Object sp = tables.getClass().getMethod("b", int.class).invoke(tables, spId);
                if (sp != null && sp.toString().toLowerCase(Locale.ROOT).contains(qLower)) return true;
                Object nat = tables.getClass().getMethod("i", mon.getClass()).invoke(tables, mon);
                if (nat != null && nat.toString().toLowerCase(Locale.ROOT).contains(qLower)) return true;
            }
            if ((Boolean) mon.getClass().getMethod("o").invoke(mon) && "shiny".contains(qLower)) return true;
            if ((Boolean) mon.getClass().getMethod("r").invoke(mon) && "alpha".contains(qLower)) return true;
            if ((Boolean) mon.getClass().getMethod("s").invoke(mon) && "shadow".contains(qLower)) return true;
        } catch (Throwable ignored) {}
        return false;
    }

    private static Collection<?> getBoxList(Object jgObj, int boxIdx) {
        try {
            Object res = jgObj.getClass().getMethod("c", int.class).invoke(jgObj, boxIdx);
            if (res instanceof Map) return ((Map<?, ?>) res).values();
            return res instanceof Collection ? (Collection<?>) res : null;
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static void jumpToFirstMatch(Object ag, State st) {
        String q = st.query.toString().trim().toLowerCase(Locale.ROOT);
        if (q.isEmpty() || getBool(ag, "E")) return;
        Object tables = getField(ag, "d");
        Object jgObj = getField(ag, "c");
        if (jgObj == null) return;
        int curBox = (int) callFloat(ag, "A");
        Collection<?> cur = getBoxList(jgObj, curBox);
        if (cur != null) {
            for (Object mon : cur) {
                if (matches(tables, mon, q)) return;
            }
        }
        for (int b = 0, boxes = (int) callFloat(jgObj, "b"); b < boxes; b++) {
            Collection<?> list = getBoxList(jgObj, b);
            if (list == null) continue;
            for (Object mon : list) {
                if (matches(tables, mon, q)) {
                    try {
                        Method dMeth = ag.getClass().getDeclaredMethod("f", int.class);
                        dMeth.setAccessible(true);
                        dMeth.invoke(ag, b);
                    } catch (Throwable ignored) {}
                    return;
                }
            }
        }
    }

    public static void drawBar(Object ag, Object l2, Object bounds, Object dwObj) {
        if (ag == null || l2 == null || bounds == null) return;
        State st = state(ag);
        float bx = callFloat(bounds, "a");
        float bw = callFloat(bounds, "c");
        float btop = callFloat(bounds, "e");
        float bright = callFloat(bounds, "f");
        float scale = Math.max(0.7f, Math.min(1.8f, bw / 900.0f));

        float hdrH = Math.max(24.0f, Math.min(34.0f, 30.0f * scale));
        // Game coordinates grow upward; increasing Y moves the field toward the
        // title row and away from the box selector below the header divider.
        float hdrY = btop - hdrH + 6.0f;
        float barX = bx + Math.max(175.0f * scale, measureW(l2, "PC Deposit Box", 1.0f) + 34.0f * scale);
        float maxRight = bright - 165.0f * scale;
        float barW = Math.min(240.0f * scale, Math.max(110.0f * scale, maxRight - barX));
        if (barW < 80.0f) {
            st.hasSearch = false;
            st.hasClear = false;
            return;
        }
        float barH = hdrH - 4.0f;
        float barY = hdrY + 2.0f;
        st.sx = barX; st.sy = barY; st.sw = barW; st.sh = barH;
        st.hasSearch = true;

        drawRect(l2, FILL_BG, st.focused ? BORDER_FOCUS : BORDER_IDLE, barX, barY, barW, barH, 6.0f, st.focused ? 1.4f : 1.0f);
        String q = st.query.toString();
        float textScale = Math.max(0.75f, 0.92f * scale);
        float textY = barY + (barH + lineH(l2, textScale)) * 0.5f;
        String cursor = st.focused && ((System.currentTimeMillis() / 500L) % 2L == 0L) ? "|" : "";
        if (q.isEmpty() && !st.focused) {
            drawText(l2, TEXT_MUTED, "Search Pokemon...", barX + 8.0f, textY, textScale);
        } else {
            String shown = q + cursor;
            float maxTextW = barW - (q.isEmpty() ? 14.0f : 28.0f);
            while (shown.length() > 1 && measureW(l2, shown, textScale) > maxTextW) {
                shown = shown.substring(1);
            }
            drawText(l2, TEXT_HI, shown, barX + 8.0f, textY, textScale);
        }

        if (!q.trim().isEmpty()) {
            float clrSize = barH - 4.0f;
            st.cx = barX + barW - clrSize - 2.0f; st.cy = barY + 2.0f; st.cw = clrSize; st.ch = clrSize;
            st.hasClear = true;
            drawText(l2, TEXT_MUTED, "x", st.cx + clrSize * 0.32f, textY, textScale);

            String qLower = q.trim().toLowerCase(Locale.ROOT);
            Object tables = getField(ag, "d");
            Object jgObj = getField(ag, "c");
            int curBox = (int) callFloat(ag, "A");
            // Scanning every box is too slow for each frame: once a second, or when the query or box changes.
            String key = curBox + ":" + qLower;
            long now = System.currentTimeMillis();
            if (!key.equals(st.countKey) || now - st.countAt > 1000L) {
                int boxHits = 0;
                int totalHits = 0;
                if (jgObj != null && !getBool(ag, "E")) {
                    for (int b = 0, boxes = (int) callFloat(jgObj, "b"); b < boxes; b++) {
                        Collection<?> list = getBoxList(jgObj, b);
                        if (list == null) continue;
                        for (Object mon : list) {
                            if (matches(tables, mon, qLower)) {
                                totalHits++;
                                if (b == curBox) boxHits++;
                            }
                        }
                    }
                }
                st.countKey = key; st.countAt = now;
                st.countText = boxHits + "/" + totalHits; st.countHere = boxHits > 0;
            }
            drawText(l2, st.countHere ? BORDER_FOCUS : TEXT_MUTED, st.countText, barX + barW + 8.0f, textY, textScale);
        } else {
            st.hasClear = false;
        }
    }

    public static void onSlot(Object ag, Object l2, Object slotRect, Object monObj) {
        if (ag == null || l2 == null || slotRect == null || monObj == null) return;
        State st = state(ag);
        String qLower = st.query.toString().trim().toLowerCase(Locale.ROOT);
        if (qLower.isEmpty()) return;
        float x = callFloat(slotRect, "a");
        float y = callFloat(slotRect, "b");
        float w = callFloat(slotRect, "c");
        float h = callFloat(slotRect, "d");
        Object tables = getField(ag, "d");
        if (matches(tables, monObj, qLower)) {
            drawRect(l2, MATCH_FILL, BORDER_FOCUS, x, y, w, h, 4.0f, 1.5f);
        } else {
            fillRect(l2, DIM_OVERLAY, x, y, w, h, 4.0f);
        }
    }

    public static boolean onClick(Object ag, float x, float y) {
        if (ag == null) return false;
        State st = state(ag);
        if (st.hasClear && x >= st.cx && x <= st.cx + st.cw && y >= st.cy && y <= st.cy + st.ch && st.query.length() > 0) {
            st.query.setLength(0);
            st.focused = true;
            return true;
        }
        if (st.hasSearch && x >= st.sx && x <= st.sx + st.sw && y >= st.sy && y <= st.sy + st.sh) {
            st.focused = true;
            return true;
        }
        st.focused = false;
        return false;
    }

    public static boolean isFocused(Object ag) {
        return ag != null && state(ag).focused;
    }

    public static boolean onChar(Object ag, char c) {
        if (ag == null) return false;
        State st = state(ag);
        if (!st.focused) return false;
        if (c == '\b') {
            if (st.query.length() > 0) st.query.setLength(st.query.length() - 1);
            return true;
        }
        if (c >= 32 && c != 127 && st.query.length() < 32) {
            st.query.append(c);
        }
        return true;
    }

    public static boolean onKey(Object ag, int keycode) {
        if (ag == null) return false;
        State st = state(ag);
        if (!st.focused) return false;
        if (keycode == 67) {
            if (st.query.length() > 0) st.query.setLength(st.query.length() - 1);
            return true;
        }
        if (keycode == 66 || keycode == 160) {
            jumpToFirstMatch(ag, st);
            st.focused = false;
            return true;
        }
        if (keycode == 111) {
            st.query.setLength(0);
            st.focused = false;
            return true;
        }
        return true;
    }
}
