/*
 * Battle party screen ("switch Pokémon"), rewritten for the MonMMO Dark Glass UI patch (was CFR
 * output of the 0.2.222 client). The public API -- the hit rectangles x.java asks for, the label
 * helpers and both draw calls -- is unchanged; everything is laid out in the original 256x192
 * design space through the mapper at.b. Text goes through ar.e, the client's own adapter that
 * wraps the battle font in the ar.c interface, so the bag and party screens share helpers.
 */
package com.monmmo.client.z.b;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.monmmo.client.z.b.ar;
import com.monmmo.client.z.b.as;
import com.monmmo.client.z.b.t;
import com.monmmo.client.z.bk;
import com.monmmo.client.z.m.c;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class at {
    public static final at a = new at();
    // Dark Glass layout, in the 256x192 design space (y grows downward, as at.b expects).
    private static final int[][] CARDS = new int[][]{{8, 34}, {130, 34}, {8, 74}, {130, 74}, {8, 114}, {130, 114}};
    private static final float CW = 118.0f;
    private static final float CH = 37.0f;
    private static final int[] RETURN = new int[]{194, 164, 56, 20};   // Back
    private static final int[] PROMPT = new int[]{10, 161, 178, 26};   // footer text
    private static final int[] MENU = new int[]{140, 92, 112, 96};     // action box
    private static final float ROW_X = 146.0f;
    private static final float ROW_Y = 114.0f;
    private static final float ROW_W = 100.0f;
    private static final float ROW_H = 22.0f;

    private at() {
    }

    /**
     * DS-style "bottom screen": the bag and party open in the free space under the battle window
     * (a2 is the battle rectangle) when there is room for it, else over the battle as before.
     * Every hit rectangle goes through here too, so taps land where the art is.
     */
    public static com.monmmo.client.z.l.a dock(com.monmmo.client.z.l.a a2) {
        // Hangs from just above the battle's bottom strip (unused while a menu is open) down into
        // the space below the window, keeping clear of the HUD toggle at the screen's foot.
        float floor = 46.0f;
        if (a2.b() < 120.0f) {
            return a2;
        }
        float h = a2.b() + a2.d() * 0.18f - floor;
        return new com.monmmo.client.z.l.a(a2.a(), floor, a2.c(), h);
    }

    static boolean docked(com.monmmo.client.z.l.a a2) {
        return at.dock(a2) != a2;
    }

    // ---- overworld (field) party: the same screen, centred in the menu window, never docked ----
    // bm opens this screen from the dock's Pokémon button with its own 4:3 window rectangle.
    // Docking that rectangle like a battle window pushed the panel over the bottom dock (covering
    // the Party button) and left an empty dark frame above it, so the field variants skip it.

    public final com.monmmo.client.z.l.a fieldCard(com.monmmo.client.z.l.a a2, int n2) {
        int[] xy = CARDS[n2];
        return new b(a2).a(xy[0], xy[1], CW, CH);
    }

    public final com.monmmo.client.z.l.a fieldBack(com.monmmo.client.z.l.a a2) {
        return new b(a2).a(RETURN[0], RETURN[1], RETURN[2], RETURN[3]);
    }

    public final void fieldParty(SpriteBatch sb, Texture white, c c2, com.monmmo.client.z.l.a a2, List list, int cursor, String prompt) {
        this.dgPartyAt(sb, white, new ar.e(c2), a2, false, list, cursor, prompt, true, false, true);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new b(at.dock(a2)).a(PROMPT[0], PROMPT[1], PROMPT[2], PROMPT[3]);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        int[] xy = CARDS[n2];
        return new b(at.dock(a2)).a(xy[0], xy[1], CW, CH);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new b(at.dock(a2)).a(RETURN[0], RETURN[1], RETURN[2], RETURN[3]);
    }

    public final String a(t.b b2) {
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        return b2.f() ? "FNT" : com.monmmo.client.z.b.t.a.a(b2.e());
    }

    public final String b(t.b b2) {
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        return "Lv." + b2.b();
    }

    public final String c(t.b b2) {
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        return b2.d() > 0 ? RangesKt.coerceIn((int)b2.c(), (int)0, (int)b2.d()) + "/" + b2.d() : b2.c() + "/--";
    }

    public final a a(float f2, float f3, float f4) {
        float f5 = 8.0f + f2;
        float f6 = 112.0f - f3;
        float f7 = f4 + 4.0f;
        return new a((f5 + f6 - f7) / 2.0f, 32.0f, f7, 14.0f);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, int n2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new b(at.dock(a2)).a(ROW_X, ROW_Y + (float)n2 * 24.0f, ROW_W, ROW_H);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new b(at.dock(a2)).a(MENU[0], MENU[1], MENU[2], MENU[3]);
    }

    // ---- drawing helpers (design-space rectangles) -------------------------------------

    private static void plate(SpriteBatch sb, Texture white, b m, String art, float x, float y, float w, float hh) {
        com.monmmo.client.z.l.a r = m.a(x, y, w, hh);
        DarkGlassArt.plate(sb, white, art, r.a(), r.b(), r.c(), r.d(), m.a() * 0.5f);
    }

    private static void rule(SpriteBatch sb, Texture white, b m, float x0, float x1, float y) {
        float px = Math.max(1.0f, Math.round(m.a() * 0.5f));
        DarkGlassArt.fill(sb, white, DarkGlassArt.EDGE, 0.55f, m.b(x0), Math.round(m.a(y)), (x1 - x0) * m.a(), px);
    }

    private static void vrule(SpriteBatch sb, Texture white, b m, float x, float y0, float y1) {
        float px = Math.max(1.0f, Math.round(m.a() * 0.5f));
        DarkGlassArt.fill(sb, white, DarkGlassArt.EDGE, 0.55f, Math.round(m.b(x)), m.a(y1), px, (y1 - y0) * m.a());
    }

    private static void fill(SpriteBatch sb, Texture white, b m, Color c, float alpha, float x, float y, float w, float hh) {
        com.monmmo.client.z.l.a r = m.a(x, y, w, hh);
        DarkGlassArt.fill(sb, white, c, alpha, r.a(), r.b(), r.c(), r.d());
    }

    private static void icon(SpriteBatch sb, b m, Texture tex, float x, float y, float size, float alpha) {
        if (tex == null) {
            return;
        }
        com.monmmo.client.z.l.a r = m.a(x, y, size, size);
        DarkGlassArt.icon(sb, tex, r.a(), r.b(), r.c(), r.d(), alpha);
    }

    /** Text with its top at design y; `size` is the cap height in design px (the font's own is 10). */
    private static void text(SpriteBatch sb, ar.c font, b m, String s, float x, float y, float size, Color ink) {
        float k = m.a() * size / 10.0f;
        font.a(sb, s, m.b(x), m.a(y) + (3.0f - 3.0f * size / 10.0f) * m.a(), k, ink, DarkGlassArt.SHADOW);
    }

    private static float width(ar.c font, b m, String s, float size) {
        return font.a(s, m.a() * size / 10.0f) / m.a();
    }

    private static void textRight(SpriteBatch sb, ar.c font, b m, String s, float right, float y, float size, Color ink) {
        text(sb, font, m, s, right - width(font, m, s, size), y, size, ink);
    }

    private static void textCentre(SpriteBatch sb, ar.c font, b m, String s, float cx, float y, float size, Color ink) {
        text(sb, font, m, s, cx - width(font, m, s, size) / 2.0f, y, size, ink);
    }

    private static String fit(ar.c font, b m, String s, float maxW, float size) {
        if (s == null) {
            return "";
        }
        if (width(font, m, s, size) <= maxW) {
            return s;
        }
        String dots = font.a("\u2026") ? "\u2026" : ".";
        String t = s;
        while (t.length() > 0 && width(font, m, t + dots, size) > maxW) {
            t = t.substring(0, t.length() - 1);
        }
        return t + dots;
    }

    private static void backButton(SpriteBatch sb, Texture white, ar.c font, b m) {
        plate(sb, white, m, "button", RETURN[0], RETURN[1], RETURN[2], RETURN[3]);
        textCentre(sb, font, m, "Back", RETURN[0] + RETURN[2] / 2.0f, RETURN[1] + 6.0f, 8.0f, DarkGlassArt.INK);
    }

    // ---- the party grid --------------------------------------------------------------

    public final void a(SpriteBatch spriteBatch, Texture texture, as as2, c c2, com.monmmo.client.z.l.a a2, List list, int n2, String string, boolean bl2, boolean bl3, boolean bl4) {
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)texture, (String)"");
        Intrinsics.checkNotNullParameter((Object)as2, (String)"");
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.dgParty(spriteBatch, texture, new ar.e(c2), a2, list, n2, string, bl2, bl3, bl4);
    }

    public static /* synthetic */ void a(at at2, SpriteBatch spriteBatch, Texture texture, as as2, c c2, com.monmmo.client.z.l.a a2, List list, int n2, String string, boolean bl2, boolean bl3, boolean bl4, int n3, Object object) {
        if ((n3 & 0x200) != 0) {
            bl3 = true;
        }
        if ((n3 & 0x400) != 0) {
            bl4 = true;
        }
        at2.a(spriteBatch, texture, as2, c2, a2, list, n2, string, bl2, bl3, bl4);
    }

    /** Party grid with any ar.c font (public so the offscreen smoke test can drive it). */
    public final void dgParty(SpriteBatch sb, Texture white, ar.c font, com.monmmo.client.z.l.a a2, List list, int cursor, String prompt, boolean showReturn, boolean backdrop, boolean showPrompt) {
        this.dgPartyAt(sb, white, font, a2, true, list, cursor, prompt, showReturn, backdrop, showPrompt);
    }

    public final void dgPartyAt(SpriteBatch sb, Texture white, ar.c font, com.monmmo.client.z.l.a a2, boolean allowDock, List list, int cursor, String prompt, boolean showReturn, boolean backdrop, boolean showPrompt) {
        b m = new b(allowDock ? at.dock(a2) : a2);
        sb.begin();
        if (allowDock && !at.docked(a2)) {
            DarkGlassArt.fill(sb, white, DarkGlassArt.SHADOW, backdrop ? 0.45f : 0.25f, a2.a(), a2.b(), a2.c(), a2.d());
        }
        plate(sb, white, m, "panel-glass", 3.0f, 3.0f, 250.0f, 186.0f);
        // header: [ball] Pokémon | prompt
        plate(sb, white, m, "glass-plate", 7.0f, 7.0f, 74.0f, 20.0f);
        icon(sb, m, DarkGlassArt.texture("hd-pokemon"), 11.0f, 9.0f, 16.0f, 1.0f);
        text(sb, font, m, font.a("Pok\u00e9mon") ? "Pok\u00e9mon" : "Pokemon", 31.0f, 12.0f, 8.5f, DarkGlassArt.INK);
        vrule(sb, white, m, 87.0f, 10.0f, 24.0f);
        if (showPrompt) {
            text(sb, font, m, fit(font, m, prompt, 156.0f, 7.5f), 94.0f, 13.0f, 7.5f, DarkGlassArt.INK);
        }
        rule(sb, white, m, 7.0f, 249.0f, 30.0f);
        for (int i2 = 0; i2 < 6; ++i2) {
            t.b mon = (t.b)CollectionsKt.getOrNull((List)list, (int)i2);
            this.card(sb, white, font, m, CARDS[i2][0], CARDS[i2][1], mon, i2 == cursor);
        }
        // footer: selected member + Back
        rule(sb, white, m, 7.0f, 249.0f, 156.0f);
        t.b sel = (t.b)CollectionsKt.getOrNull((List)list, (int)cursor);
        if (sel != null) {
            String dot = font.a("\u00b7") ? "  \u00b7  " : "  -  ";
            String line = sel.f() ? sel.a() + " has fainted." : sel.a() + dot + "Lv. " + sel.b() + dot + "HP " + this.c(sel).replace("/", " / ");
            text(sb, font, m, fit(font, m, line, PROMPT[2] - 4.0f, 7.5f), 12.0f, 170.0f, 7.5f, sel.f() ? DarkGlassArt.DIM : DarkGlassArt.INK);
        }
        if (showReturn) {
            backButton(sb, white, font, m);
        }
        sb.end();
    }

    private void card(final SpriteBatch sb, final Texture white, ar.c font, final b m, final float x, final float y, t.b mon, boolean selected) {
        if (mon == null) {
            plate(sb, white, m, "button-disabled", x, y, CW, CH);
            textCentre(sb, font, m, "Empty", x + CW / 2.0f, y + 15.0f, 6.5f, DarkGlassArt.FAINT);
            return;
        }
        boolean fainted = mon.f();
        plate(sb, white, m, selected ? "button-selected-0" : (fainted ? "button-disabled" : "button"), x, y, CW, CH);
        if (selected) {
            DarkGlassArt.cursor(sb, white, m.b(x - 1.0f), m.a(y + CH / 2.0f), 7.0f * m.a());
        }
        float alpha = fainted ? 0.5f : 1.0f;
        Texture sprite = mon.h();
        final float sx = x + 3.0f;
        final float sy = y + 2.5f;
        icon(sb, m, sprite, sx, sy, 32.0f, alpha);
        if (mon.k()) {
            Function5<Color, Float, Float, Float, Float, Unit> px = (col, px0, py0, pw, ph) -> {
                com.monmmo.client.z.l.a r = m.a(sx + px0, sy + py0, pw, ph);
                sb.setColor(col);
                sb.draw(white, r.a(), r.b(), r.c(), r.d());
                sb.setColor(Color.WHITE);
                return Unit.INSTANCE;
            };
            bk.a.a(px, 0.0f, 0.0f, 32.0f, 32.0f, 1.0f);
        }
        Color ink = fainted ? DarkGlassArt.FAINT : DarkGlassArt.INK;
        float left = x + 38.0f;
        float right = x + CW - 6.0f;
        String lv = "Lv. " + mon.b();
        String status = this.a(mon);
        Texture glyph = status == null ? null : DarkGlassArt.texture("status-" + status.toLowerCase(java.util.Locale.ROOT));
        float gw = glyph != null ? 7.0f : 0.0f;
        float pw = status == null ? 0.0f : width(font, m, status, 5.5f) + 6.0f + gw;
        String name = fit(font, m, mon.a(), right - left - 9.0f - (pw > 0.0f ? pw + 3.0f : 0.0f), 7.5f);
        text(sb, font, m, name, left, y + 6.0f, 7.5f, ink);
        String sym = mon.i() == 0 ? "\u2642" : (mon.i() == 1 ? "\u2640" : null);
        if (sym != null && font.a(sym)) {
            text(sb, font, m, sym, left + width(font, m, name, 7.5f) + 2.5f, y + 6.0f, 7.0f, mon.i() == 0 ? DarkGlassArt.MALE : DarkGlassArt.FEMALE);
        }
        float frac = mon.d() > 0 ? RangesKt.coerceIn((float)((float)mon.c() / (float)mon.d()), (float)0.0f, (float)1.0f) : 0.0f;
        com.monmmo.client.z.l.a bar = m.a(left, y + 18.0f, right - left, 4.0f);
        DarkGlassArt.bar(sb, white, bar.a(), bar.b(), bar.c(), bar.d(), frac, DarkGlassArt.hpColor(frac), Math.max(1.0f, Math.round(m.a() * 0.5f)));
        text(sb, font, m, lv, left, y + 26.0f, 6.5f, fainted ? DarkGlassArt.FAINT : DarkGlassArt.GOLD);
        if (status != null) {
            float px0 = right - pw;
            fill(sb, white, m, DarkGlassArt.statusColor(status), 0.95f * alpha + 0.05f, px0, y + 5.0f, pw, 8.0f);
            icon(sb, m, glyph, px0 + 1.5f, y + 5.5f, 7.0f, 1.0f);
            text(sb, font, m, status, px0 + 3.0f + gw, y + 6.5f, 5.5f, DarkGlassArt.INK);
        }
        textRight(sb, font, m, this.c(mon).replace("/", " / "), right, y + 26.0f, 6.5f, ink);
    }

    // ---- the action menu (Switch / Summary / Back) -----------------------------------

    public final void a(SpriteBatch spriteBatch, Texture texture, c c2, com.monmmo.client.z.l.a a2, String string, List list, int n2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)texture, (String)"");
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.dgMenu(spriteBatch, texture, new ar.e(c2), a2, string, list, n2, bl2);
    }

    /** Action menu with any ar.c font (public so the offscreen smoke test can drive it). */
    public final void dgMenu(SpriteBatch sb, Texture white, ar.c font, com.monmmo.client.z.l.a a2, String title, List list, int cursor, boolean firstEnabled) {
        b m = new b(at.dock(a2));
        sb.begin();
        com.monmmo.client.z.l.a dim = m.a(3.0f, 3.0f, 250.0f, 186.0f);
        DarkGlassArt.fill(sb, white, DarkGlassArt.SHADOW, 0.35f, dim.a(), dim.b(), dim.c(), dim.d());
        plate(sb, white, m, "panel-glass", MENU[0], MENU[1], MENU[2], MENU[3]);
        text(sb, font, m, fit(font, m, title, MENU[2] - 12.0f, 7.0f), MENU[0] + 6.0f, MENU[1] + 7.5f, 7.0f, DarkGlassArt.INK);
        rule(sb, white, m, MENU[0] + 5.0f, MENU[0] + MENU[2] - 5.0f, ROW_Y - 4.0f);
        for (int i2 = 0; i2 < list.size(); ++i2) {
            String label = String.valueOf(list.get(i2));
            float ry = ROW_Y + (float)i2 * 24.0f;
            boolean sel = i2 == cursor;
            boolean enabled = i2 != 0 || firstEnabled;
            plate(sb, white, m, !enabled ? "button-disabled" : (sel ? "button-selected-0" : "button"), ROW_X, ry, ROW_W, ROW_H);
            if (sel) {
                DarkGlassArt.cursor(sb, white, m.b(ROW_X - 1.0f), m.a(ry + ROW_H / 2.0f), 7.0f * m.a());
            }
            textCentre(sb, font, m, label, ROW_X + ROW_W / 2.0f, ry + 7.0f, 8.0f, enabled ? DarkGlassArt.INK : DarkGlassArt.FAINT);
        }
        sb.end();
    }

    public static final class a {
        private final float a;
        private final float b;
        private final float c;
        private final float d;

        public a(float f2, float f3, float f4, float f5) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.d = f5;
        }

        public final float a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final float c() {
            return this.c;
        }

        public final float d() {
            return this.d;
        }
    }

    public static final class b {
        private final com.monmmo.client.z.l.a a;
        private final float b;
        private final float c;
        private final float d;

        public b(com.monmmo.client.z.l.a a2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            this.a = a2;
            this.b = Math.min(this.a.c() / 256.0f, this.a.d() / 192.0f);
            this.c = this.a.a() + (this.a.c() - 256.0f * this.b) / 2.0f;
            this.d = this.a.b() + (this.a.d() - 192.0f * this.b) / 2.0f;
        }

        public final float a() {
            return this.b;
        }

        public final com.monmmo.client.z.l.a a(float f2, float f3, float f4, float f5) {
            return new com.monmmo.client.z.l.a(this.c + f2 * this.b, this.d + (192.0f - f3 - f5) * this.b, f4 * this.b, f5 * this.b);
        }

        public final float a(float f2) {
            return this.d + (192.0f - f2) * this.b;
        }

        public final float b(float f2) {
            return this.c + f2 * this.b;
        }
    }
}

