/*
 * Battle bag picker, rewritten for the MonMMO Dark Glass UI patch (was CFR output of the
 * 0.2.222 client). The public API -- the hit rectangles x.java asks for and the draw call --
 * is unchanged; everything is laid out in the original 256x192 design space (at.b maps it).
 */
package com.monmmo.client.z.b;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.monmmo.client.z.b.as;
import com.monmmo.client.z.b.at;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class ar {
    public static final ar a = new ar();
    // Dark Glass layout, in the 256x192 design space (y grows downward, as at.b expects).
    private static final int[][] POCKETS = new int[][]{{78, 36}, {166, 36}, {78, 84}, {166, 84}};
    private static final int PW = 84;
    private static final int PH = 42;
    private static final int[] LAST = new int[]{78, 132, 172, 20};   // last used item
    private static final int[] PREV = new int[]{78, 132, 30, 20};    // previous page
    private static final int[] NEXT = new int[]{220, 132, 30, 20};   // next page
    private static final int[] PAGE = new int[]{112, 132, 104, 20};  // page counter
    private static final int[] USE = new int[]{78, 136, 172, 20};   // USE
    private static final int[] BACK = new int[]{192, 164, 58, 20};   // Back
    private static final int[] DETAIL = new int[]{78, 36, 172, 94};    // item detail
    private static final String[] POCKET_HINTS = new String[]{"Restore HP or PP during battle.", "Cure a Pokémon's status problems.", "Throw a ball to catch a wild Pokémon.", "Items that boost a Pokémon in battle."};

    private ar() {
    }

    public final int a(int n2, List list, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        boolean ok = n2 == 4 ? bl2 : (n2 >= 0 && n2 < list.size() ? (Boolean)list.get(n2) : false);
        return ok ? n2 : RangesKt.coerceAtLeast((int)list.indexOf(true), (int)0);
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int[] r) {
        return new at.b(a2).a(r[0], r[1], r[2], r[3]);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new at.b(a2).a(POCKETS[n2][0], POCKETS[n2][1], PW, PH);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.a(a2, LAST);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.a(a2, PREV);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.a(a2, NEXT);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.a(a2, USE);
    }

    public final com.monmmo.client.z.l.a e(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.a(a2, BACK);
    }

    // ---- drawing helpers (design-space rectangles) -------------------------------------

    private static void plate(SpriteBatch sb, Texture white, at.b m, String art, float x, float y, float w, float hh) {
        com.monmmo.client.z.l.a r = m.a(x, y, w, hh);
        DarkGlassArt.plate(sb, white, art, r.a(), r.b(), r.c(), r.d(), m.a() * 0.5f);
    }

    private static void slab(SpriteBatch sb, Texture white, at.b m, float x, float y, float w, float hh, boolean selected, boolean enabled) {
        plate(sb, white, m, !enabled ? "button-disabled" : (selected ? "button-selected-0" : "button"), x, y, w, hh);
        if (selected && enabled) {
            DarkGlassArt.cursor(sb, white, m.b(x - 2.0f), m.a(y + hh / 2.0f), 7.0f * m.a());
        }
    }

    private static void rule(SpriteBatch sb, Texture white, at.b m, float x0, float x1, float y) {
        float px = Math.max(1.0f, Math.round(m.a() * 0.5f));
        DarkGlassArt.fill(sb, white, DarkGlassArt.EDGE, 0.55f, m.b(x0), Math.round(m.a(y)), (x1 - x0) * m.a(), px);
    }

    private static void vrule(SpriteBatch sb, Texture white, at.b m, float x, float y0, float y1) {
        float px = Math.max(1.0f, Math.round(m.a() * 0.5f));
        DarkGlassArt.fill(sb, white, DarkGlassArt.EDGE, 0.55f, Math.round(m.b(x)), m.a(y1), px, (y1 - y0) * m.a());
    }

    private static void icon(SpriteBatch sb, at.b m, Texture tex, float x, float y, float size, float alpha) {
        if (tex == null) {
            return;
        }
        com.monmmo.client.z.l.a r = m.a(x, y, size, size);
        DarkGlassArt.icon(sb, tex, r.a(), r.b(), r.c(), r.d(), alpha);
    }

    /** Text with its top at design y; `size` is the cap height in design px (the font's own is 10). */
    private static void text(SpriteBatch sb, c font, at.b m, String s, float x, float y, float size, Color ink) {
        float k = m.a() * size / 10.0f;
        font.a(sb, s, m.b(x), m.a(y) + (3.0f - 3.0f * size / 10.0f) * m.a(), k, ink, DarkGlassArt.SHADOW);
    }

    private static float width(c font, at.b m, String s, float size) {
        return font.a(s, m.a() * size / 10.0f) / m.a();
    }

    private static void textRight(SpriteBatch sb, c font, at.b m, String s, float right, float y, float size, Color ink) {
        text(sb, font, m, s, right - width(font, m, s, size), y, size, ink);
    }

    private static void textCentre(SpriteBatch sb, c font, at.b m, String s, float cx, float y, float size, Color ink) {
        text(sb, font, m, s, cx - width(font, m, s, size) / 2.0f, y, size, ink);
    }

    private String fit(c font, at.b m, String s, float maxW, float size) {
        if (width(font, m, s, size) <= maxW) {
            return s;
        }
        String dots = font.a("…") ? "…" : ".";
        String t = s;
        while (t.length() > 0 && width(font, m, t + dots, size) > maxW) {
            t = t.substring(0, t.length() - 1);
        }
        return t + dots;
    }

    // ---- the picker ------------------------------------------------------------------

    public final void a(SpriteBatch spriteBatch, Texture texture, as as2, c c2, com.monmmo.client.z.l.a a2, d d2) {
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)texture, (String)"");
        Intrinsics.checkNotNullParameter((Object)as2, (String)"");
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)d2, (String)"");
        at.b m = new at.b(a2);
        SpriteBatch sb = spriteBatch;
        Texture white = texture;
        sb.begin();
        DarkGlassArt.fill(sb, white, DarkGlassArt.SHADOW, 0.45f, a2.a(), a2.b(), a2.c(), a2.d());
        plate(sb, white, m, "panel-glass", 3.0f, 3.0f, 250.0f, 186.0f);
        // header: [bag] Bag | prompt
        plate(sb, white, m, "glass-plate", 7.0f, 7.0f, 60.0f, 20.0f);
        icon(sb, m, DarkGlassArt.texture("cmd-bag"), 11.0f, 9.0f, 16.0f, 1.0f);
        text(sb, c2, m, "Bag", 31.0f, 12.0f, 8.5f, DarkGlassArt.INK);
        vrule(sb, white, m, 73.0f, 10.0f, 24.0f);
        text(sb, c2, m, this.fit(c2, m, d2.b(), 170.0f, 7.5f), 80.0f, 13.0f, 7.5f, DarkGlassArt.INK);
        rule(sb, white, m, 7.0f, 249.0f, 30.0f);
        // left: big bag
        icon(sb, m, DarkGlassArt.texture("cmd-bag"), 14.0f, 58.0f, 48.0f, 1.0f);
        vrule(sb, white, m, 70.0f, 38.0f, 150.0f);
        String hint = "";
        String x = c2.a("×") ? "×" : "x";
        f mode = d2.a();
        if (mode == f.a) {
            for (int n = 0; n < 4; ++n) {
                boolean enabled = n < d2.e().size() ? (Boolean)d2.e().get(n) : false;
                boolean sel = d2.l() == n;
                float px = POCKETS[n][0];
                float py = POCKETS[n][1];
                slab(sb, white, m, px, py, PW, PH, sel, enabled);
                icon(sb, m, (Texture)CollectionsKt.getOrNull((List)d2.d(), (int)n), px + 6.0f, py + 11.0f, 20.0f, enabled ? 1.0f : 0.45f);
                vrule(sb, white, m, px + 31.0f, py + 10.0f, py + PH - 10.0f);
                Pair label = n < d2.c().size() ? (Pair)d2.c().get(n) : new Pair((Object)"", (Object)"");
                Color ink = enabled ? DarkGlassArt.INK : DarkGlassArt.FAINT;
                String l1 = StringsKt.replace$default((String)((String)label.getFirst()), (String)"HP/PP", (String)"HP / PP", (boolean)false, (int)4, null);
                text(sb, c2, m, this.fit(c2, m, l1, PW - 40.0f, 7.5f), px + 36.0f, py + 11.0f, 7.5f, ink);
                text(sb, c2, m, this.fit(c2, m, (String)label.getSecond(), PW - 40.0f, 7.5f), px + 36.0f, py + 23.0f, 7.5f, ink);
                if (sel) {
                    hint = POCKET_HINTS[n];
                }
            }
            b last = d2.f();
            slab(sb, white, m, LAST[0], LAST[1], LAST[2], LAST[3], d2.l() == 4, last != null);
            if (last != null) {
                icon(sb, m, last.c(), LAST[0] + 6.0f, LAST[1] + 2.0f, 16.0f, 1.0f);
                text(sb, c2, m, "Last used", LAST[0] + 26.0f, LAST[1] + 6.5f, 6.5f, DarkGlassArt.DIM);
                text(sb, c2, m, this.fit(c2, m, last.a(), 80.0f, 7.5f), LAST[0] + 66.0f, LAST[1] + 6.0f, 7.5f, DarkGlassArt.INK);
                textRight(sb, c2, m, x + last.b(), LAST[0] + LAST[2] - 8.0f, LAST[1] + 6.0f, 7.5f, DarkGlassArt.INK);
                if (d2.l() == 4) {
                    hint = "Use " + last.a() + " again.";
                }
            } else {
                text(sb, c2, m, "No item used yet", LAST[0] + 26.0f, LAST[1] + 6.5f, 6.5f, DarkGlassArt.FAINT);
            }
        } else if (mode == f.b) {
            List items = CollectionsKt.take((Iterable)d2.g(), (int)4);
            for (int n = 0; n < items.size(); ++n) {
                b it = (b)items.get(n);
                boolean sel = d2.l() == n;
                float px = POCKETS[n][0];
                float py = POCKETS[n][1];
                slab(sb, white, m, px, py, PW, PH, sel, true);
                icon(sb, m, it.c(), px + 6.0f, py + 11.0f, 20.0f, 1.0f);
                vrule(sb, white, m, px + 31.0f, py + 10.0f, py + PH - 10.0f);
                text(sb, c2, m, this.fit(c2, m, it.a(), PW - 39.0f, 6.8f), px + 36.0f, py + 11.0f, 6.8f, DarkGlassArt.INK);
                text(sb, c2, m, x + it.b(), px + 36.0f, py + 24.0f, 6.8f, DarkGlassArt.DIM);
                if (sel) {
                    hint = it.a();
                }
            }
            if (items.isEmpty()) {
                textCentre(sb, c2, m, "There are no items here.", 164.0f, 76.0f, 8.0f, DarkGlassArt.DIM);
            }
            boolean paged = d2.i() > 1;
            slab(sb, white, m, PREV[0], PREV[1], PREV[2], PREV[3], false, paged);
            slab(sb, white, m, NEXT[0], NEXT[1], NEXT[2], NEXT[3], false, paged);
            Color arrow = paged ? DarkGlassArt.INK : DarkGlassArt.FAINT;
            DarkGlassArt.arrow(sb, white, arrow, m.b(PREV[0] + PREV[2] / 2.0f), m.a(PREV[1] + PREV[3] / 2.0f), 7.0f * m.a(), -1);
            DarkGlassArt.arrow(sb, white, arrow, m.b(NEXT[0] + NEXT[2] / 2.0f), m.a(NEXT[1] + NEXT[3] / 2.0f), 7.0f * m.a(), 1);
            String page = "Page " + (d2.h() + 1) + " / " + RangesKt.coerceAtLeast((int)d2.i(), (int)1);
            textCentre(sb, c2, m, page, PAGE[0] + PAGE[2] / 2.0f, PAGE[1] + 6.0f, 7.5f, DarkGlassArt.DIM);
        } else {
            b it = d2.j();
            plate(sb, white, m, "glass-plate", DETAIL[0], DETAIL[1], DETAIL[2], DETAIL[3]);
            if (it != null) {
                icon(sb, m, it.c(), DETAIL[0] + 8.0f, DETAIL[1] + 8.0f, 28.0f, 1.0f);
                text(sb, c2, m, this.fit(c2, m, it.a(), DETAIL[2] - 90.0f, 8.5f), DETAIL[0] + 42.0f, DETAIL[1] + 10.0f, 8.5f, DarkGlassArt.INK);
                textRight(sb, c2, m, x + it.b(), DETAIL[0] + DETAIL[2] - 9.0f, DETAIL[1] + 10.0f, 8.0f, DarkGlassArt.DIM);
                hint = it.a();
            }
            rule(sb, white, m, DETAIL[0] + 8.0f, DETAIL[0] + DETAIL[2] - 8.0f, DETAIL[1] + 40.0f);
            float ly = DETAIL[1] + 46.0f;
            for (Object o : CollectionsKt.take((Iterable)this.a(c2, d2.k(), (DETAIL[2] - 18.0f) * m.a() * 0.72f, m.a() * 0.72f), (int)5)) {
                text(sb, c2, m, (String)o, DETAIL[0] + 9.0f, ly, 7.2f, DarkGlassArt.DIM);
                ly += 11.0f;
            }
            slab(sb, white, m, USE[0], USE[1], USE[2], USE[3], true, true);
            textCentre(sb, c2, m, "Use", USE[0] + USE[2] / 2.0f, USE[1] + 6.0f, 8.0f, DarkGlassArt.INK);
        }
        // footer: hint + Back
        rule(sb, white, m, 7.0f, 249.0f, 158.0f);
        text(sb, c2, m, this.fit(c2, m, hint, 176.0f, 7.5f), 12.0f, 170.0f, 7.5f, DarkGlassArt.INK);
        plate(sb, white, m, "button", BACK[0], BACK[1], BACK[2], BACK[3]);
        com.monmmo.client.z.l.a disc = m.a(BACK[0] + 6.0f, BACK[1] + 4.0f, 12.0f, 12.0f);
        DarkGlassArt.icon(sb, DarkGlassArt.texture("back-glyph"), disc.a(), disc.b(), disc.c(), disc.d(), 1.0f);
        textCentre(sb, c2, m, "B", BACK[0] + 12.0f, BACK[1] + 7.0f, 6.0f, DarkGlassArt.SHADOW);
        text(sb, c2, m, "Back", BACK[0] + 23.0f, BACK[1] + 6.0f, 8.0f, DarkGlassArt.INK);
        sb.end();
    }

    /** Word wrap for the description box (kept public: same signature as the client's). */
    public final List a(c c2, String string, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        ArrayList out = new ArrayList();
        for (String para : string.replace("\r", "").split("\n")) {
            String line = "";
            for (String word : para.split(" ")) {
                if (word.isEmpty()) continue;
                String cand = line.isEmpty() ? word : line + " " + word;
                if (line.isEmpty() || c2.a(cand, f3) <= f2) {
                    line = cand;
                    continue;
                }
                out.add(line);
                line = word;
            }
            if (!line.isEmpty()) {
                out.add(line);
            }
        }
        return out;
    }

    public static final class a
    implements c {
        private final BitmapFont a;

        public a(BitmapFont bitmapFont) {
            Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
            this.a = bitmapFont;
        }

        private final float a(float f2) {
            return f2 * 10.0f / RangesKt.coerceAtLeast((float)this.a.getData().capHeight, (float)1.0f);
        }

        @Override
        public float a(String string, float f2) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            float f3 = this.a.getScaleX();
            this.a.getData().setScale(f3 * this.a(f2));
            float f4 = new GlyphLayout((BitmapFont)this.a, (CharSequence)((CharSequence)string)).width;
            this.a.getData().setScale(f3);
            return f4;
        }

        @Override
        public void a(SpriteBatch spriteBatch, String string, float f2, float f3, float f4, Color color, Color color2) {
            Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)color, (String)"");
            Intrinsics.checkNotNullParameter((Object)color2, (String)"");
            float f5 = this.a.getScaleX();
            float f6 = this.a.getScaleY();
            float f7 = this.a(f4);
            this.a.getData().setScale(f5 * f7, f6 * f7);
            float f8 = f3 - 3.0f * f4;
            this.a.setColor(color2);
            this.a.draw((Batch)spriteBatch, (CharSequence)string, f2 + f4, f8 - f4);
            this.a.setColor(color);
            this.a.draw((Batch)spriteBatch, (CharSequence)string, f2, f8);
            this.a.getData().setScale(f5, f6);
            this.a.setColor(Color.WHITE);
        }

        @Override
        public boolean a(String string) {
            boolean bl2;
            block1: {
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                CharSequence charSequence = string;
                boolean bl3 = false;
                for (int i2 = 0; i2 < charSequence.length(); ++i2) {
                    char c2;
                    char c3 = c2 = charSequence.charAt(i2);
                    boolean bl4 = false;
                    if (this.a.getData().hasGlyph(c3) || c3 == ' ') continue;
                    bl2 = false;
                    break block1;
                }
                bl2 = true;
            }
            return bl2;
        }
    }

    public static final class b {
        private final String a;
        private final int b;
        private final Texture c;

        public b(String string, int n2, Texture texture) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            this.a = string;
            this.b = n2;
            this.c = texture;
        }

        public final String a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final Texture c() {
            return this.c;
        }
    }

    public static interface c {
        public float a(String var1, float var2);

        public void a(SpriteBatch var1, String var2, float var3, float var4, float var5, Color var6, Color var7);

        public boolean a(String var1);
    }

    public static final class d {
        private final f a;
        private final String b;
        private final List c;
        private final List d;
        private final List e;
        private final b f;
        private final List g;
        private final int h;
        private final int i;
        private final b j;
        private final String k;
        private final int l;

        public d(f f2, String string, List list, List list2, List list3, b b2, List list4, int n2, int n3, b b3, String string2, int n4) {
            Intrinsics.checkNotNullParameter((Object)((Object)f2), (String)"");
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            Intrinsics.checkNotNullParameter((Object)list2, (String)"");
            Intrinsics.checkNotNullParameter((Object)list3, (String)"");
            Intrinsics.checkNotNullParameter((Object)list4, (String)"");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"");
            this.a = f2;
            this.b = string;
            this.c = list;
            this.d = list2;
            this.e = list3;
            this.f = b2;
            this.g = list4;
            this.h = n2;
            this.i = n3;
            this.j = b3;
            this.k = string2;
            this.l = n4;
        }

        public /* synthetic */ d(f f2, String string, List list, List list2, List list3, b b2, List list4, int n2, int n3, b b3, String string2, int n4, int n5, DefaultConstructorMarker defaultConstructorMarker) {
            this(f2, string, (n5 & 4) != 0 ? CollectionsKt.emptyList() : list, (n5 & 8) != 0 ? CollectionsKt.emptyList() : list2, (n5 & 0x10) != 0 ? CollectionsKt.emptyList() : list3, (n5 & 0x20) != 0 ? null : b2, (n5 & 0x40) != 0 ? CollectionsKt.emptyList() : list4, (n5 & 0x80) != 0 ? 0 : n2, (n5 & 0x100) != 0 ? 1 : n3, (n5 & 0x200) != 0 ? null : b3, (n5 & 0x400) != 0 ? "" : string2, (n5 & 0x800) != 0 ? 0 : n4);
        }

        public final f a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final List c() {
            return this.c;
        }

        public final List d() {
            return this.d;
        }

        public final List e() {
            return this.e;
        }

        public final b f() {
            return this.f;
        }

        public final List g() {
            return this.g;
        }

        public final int h() {
            return this.h;
        }

        public final int i() {
            return this.i;
        }

        public final b j() {
            return this.j;
        }

        public final String k() {
            return this.k;
        }

        public final int l() {
            return this.l;
        }
    }

    public static final class e
    implements c {
        private final com.monmmo.client.z.m.c a;

        public e(com.monmmo.client.z.m.c c2) {
            Intrinsics.checkNotNullParameter((Object)c2, (String)"");
            this.a = c2;
        }

        @Override
        public float a(String string, float f2) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            return com.monmmo.client.z.m.c.a(this.a, string, f2, false, null, null, 0.0f, 60, null);
        }

        @Override
        public void a(SpriteBatch spriteBatch, String string, float f2, float f3, float f4, Color color, Color color2) {
            Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)color, (String)"");
            Intrinsics.checkNotNullParameter((Object)color2, (String)"");
            com.monmmo.client.z.m.c.a(this.a, spriteBatch, string, f2, f3, f4, color, color2, false, null, null, 0.0f, 1920, null);
        }

        @Override
        public boolean a(String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            return this.a.a(string);
        }
    }

    public static enum f {
        a,
        b,
        c;
        private static final EnumEntries e = EnumEntriesKt.enumEntries((Enum[])values());
    }

    public static final class g {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[f.values().length];
            try {
                nArray[f.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[f.b.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[f.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}
