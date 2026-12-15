package com.monmmo.client.z;

import com.badlogic.gdx.graphics.Color;

/**
 * Dark Glass look for 0.2.223's hotbar (z/ak). patch_body.py points ak's slot-background and
 * grip-handle methods here; the slot contents, numbers, counts and the frosted blur stay the game's.
 */
public final class DarkGlassHotbar {
    private DarkGlassHotbar() {
    }

    private static final Color FILL = new Color(0x0D1124E0), FILL_EMPTY = new Color(0x0D1124C0), EDGE = new Color(0x5D6488E6),
            EDGE_EMPTY = new Color(0x5D6488A0), SHEEN = new Color(0xFFFFFF0A), ACCENT = new Color(0xBD9AFFFF),
            GLOW = new Color(0xBD9AFF30), DOT = new Color(0xB8BEDAB0);

    private static float radius(com.monmmo.client.z.l.a a) {
        return Math.min(a.c(), a.d()) * 0.22f;
    }

    /** ak.a(l, Area, boolean empty, boolean highlighted): one slot's plate. */
    public static void slot(l l2, com.monmmo.client.z.l.a a, boolean empty, boolean highlighted) {
        float r = radius(a);
        float stroke = Math.max(1.0f, Math.min(a.c(), a.d()) * 0.035f);
        if (highlighted) {
            float g = stroke * 1.4f;
            l2.a(GLOW, a.a() - g, a.b() - g, a.c() + 2.0f * g, a.d() + 2.0f * g, r + g);
        }
        l2.a(empty ? FILL_EMPTY : FILL, highlighted ? ACCENT : (empty ? EDGE_EMPTY : EDGE), a.a(), a.b(), a.c(), a.d(), r, highlighted ? stroke * 1.5f : stroke);
        float inset = stroke * 1.5f;
        l2.a(SHEEN, a.a() + inset, a.b() + a.d() * 0.62f, a.c() - 2.0f * inset, a.d() * 0.38f - inset, Math.max(0.0f, r - inset));
    }

    /** ak.a(l, Area, float scale, boolean active, boolean noPlate): the drag handle beside the slots. */
    public static void grip(l l2, com.monmmo.client.z.l.a a, float s, boolean active, boolean noPlate) {
        float stroke = Math.max(1.0f, s);
        if (!noPlate) {
            l2.a(FILL, active ? ACCENT : EDGE, a.a(), a.b(), a.c(), a.d(), Math.min(a.c(), a.d()) * 0.5f, stroke);
        }
        Color c = active ? ACCENT : DOT;
        float d = 2.0f * s;
        if (a.c() > a.d()) {
            float y = a.b() + (a.d() - d) / 2.0f;
            for (float x = a.a() + 5.0f * s; x + d <= a.f() - 4.0f * s; x += 4.0f * s) {
                l2.a(c, x, y, d, d, d * 0.5f);
            }
            return;
        }
        float x = a.a() + (a.c() - d) / 2.0f;
        for (float y = a.b() + 5.0f * s; y + d <= a.e() - 4.0f * s; y += 4.0f * s) {
            l2.a(c, x, y, d, d, d * 0.5f);
        }
    }
}
