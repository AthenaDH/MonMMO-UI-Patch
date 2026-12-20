package com.monmmo.client.z.l;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.monmmo.client.ab.kc;
import com.monmmo.client.ab.ky;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/**
 * Dark Glass Pokémon summary (in battle and in the sprite-pack party menu). Same entry points and data as
 * 0.2.223's own panel; only the drawing is new: a glass card, stat bars, move plates and smooth HP/EXP bars.
 */
public final class w {
    public static final w a = new w();

    private static final Color CARD = c(0x0D1124F5), CARD_EDGE = c(0x5D6488FF), WELL = c(0x0B0E1EFF), PLATE = c(0x161C3AFF),
            PLATE_EDGE = c(0x2E3560FF), INK = c(0xF2F4FFFF), DIM = c(0xB8BEDAFF), MUTED = c(0x7F86A8FF), ACCENT = c(0xBD9AFFFF),
            GOLD = c(0xE9C46AFF), DIVIDER = c(0x5D648880), TRACK = c(0x0B0E1EFF), HP_G = c(0x3EE06AFF), HP_Y = c(0xF2B33DFF),
            HP_R = c(0xF0503CFF), EXP = c(0x3FC7F5FF), MALE = c(0x6FA8FFFF), FEMALE = c(0xFF6F9AFF), PICK = c(0xBD9AFF55),
            CURSOR = c(0xE9C46A40), STAT = c(0x8E7BE0FF);

    private w() {
    }

    private static Color c(int rgba) {
        return new Color(rgba);
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, kc kc2, m m2, w.b b2) {
        Intrinsics.checkNotNullParameter(l2, "");
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(kc2, "");
        Intrinsics.checkNotNullParameter(m2, "");
        float lh = l2.a(1.0f);
        float pad = 8.0f;
        float x0 = a2.a() + 4.0f, y0 = a2.b() + 4.0f, cw = a2.c() - 8.0f, ch = a2.d() - 8.0f;
        float top = y0 + ch, right = x0 + cw;
        l2.a(CARD, CARD_EDGE, x0, y0, cw, ch, 8.0f, 1.0f);

        // Header: sprite well, name, species line, types, status/item.
        float well = 52.0f;
        float wx = x0 + pad, wy = top - pad - well;
        l2.a(WELL, PLATE_EDGE, wx, wy, well, well, 6.0f, 1.0f);
        Texture sprite = m.a(m2, kc2.d(), false, 2, null);
        if (sprite != null) {
            l2.a(sprite, wx + 2.0f, wy + 2.0f, well - 4.0f, well - 4.0f);
        }
        float hx = wx + well + 10.0f;
        float hy = top - pad;
        String nick = m2.a(kc2);
        l2.a(INK, nick, hx, hy, 1.5f);
        m.d info = (m.d) m2.a().get(kc2.d());
        int gender = kc2.a(info != null ? info.e() : null);
        if (gender == 0 || gender == 1) {
            l2.a(gender == 0 ? MALE : FEMALE, gender == 0 ? "M" : "F", hx + l2.a(nick + " ", 1.5f), hy, 1.5f);
        }
        l2.b(GOLD, "Lv. " + kc2.g(), right - pad, hy, 1.5f);
        hy -= l2.a(1.5f) + 2.0f;
        String speciesLine = m2.b(kc2.d()) + "  \u00b7  No. " + pad3(kc2.d());
        l2.a(DIM, speciesLine, hx, hy, 1.0f);
        float tx = hx + l2.a(speciesLine + "   ", 1.0f);
        hy += 2.0f;
        List<?> types = info != null && info.c() != null ? (List<?>) info.c() : new ArrayList<Object>();
        for (Object t : types) {
            String type = String.valueOf(t);
            Texture pill = m2.b(type);
            if (pill != null) {
                l2.a(pill, tx, hy - 12.0f, 28.0f, 14.0f);
                tx += 32.0f;
            } else {
                String u = type.toUpperCase(Locale.ROOT);
                float tw = l2.a(u, 0.8f) + 8.0f;
                l2.a(PLATE, PLATE_EDGE, tx, hy - 12.0f, tw, 14.0f, 4.0f, 1.0f);
                l2.a(INK, u, tx + 4.0f, hy - 1.0f, 0.8f);
                tx += tw + 4.0f;
            }
        }
        String status = z.a.a(kc2.i());
        String item = kc2.j() != 0 ? m2.g(kc2.j()) : null;
        float sx = right - pad;
        if (status != null) {
            float tw = l2.a(status, 0.8f) + 10.0f;
            l2.a(c(0x8E44C8FF), sx - tw, hy - 12.0f, tw, 14.0f, 4.0f);
            l2.b(INK, status, sx - 5.0f, hy - 1.0f, 0.8f);
            sx -= tw + 6.0f;
        }
        if (item != null) {
            l2.b(DIM, "Item  " + item, sx, hy - 1.0f, 0.9f);
        }

        float divY = wy - 6.0f;
        l2.b(DIVIDER, x0 + pad, divY, cw - pad * 2.0f, 1.0f);

        // Columns.
        float colGap = 10.0f;
        float leftW = (cw - pad * 2.0f - colGap) * 0.46f;
        float lx = x0 + pad, rx = lx + leftW + colGap, rw = right - pad - rx;
        float footH = lh * 2.0f + 14.0f;
        float colTop = divY - 6.0f;

        // Left: profile, stats with bars, IV/EV.
        float y = colTop;
        String ot = kc2.f();
        if (ot == null || ot.length() == 0) {
            ot = "?";
        }
        l2.a(DIM, m2.i(kc2) + " nature  \u00b7  OT " + ot, lx, y, 0.9f);
        y -= lh + 3.0f;
        l2.a(ACCENT, "STATS", lx, y, 0.85f);
        y -= lh;
        Integer maxHp = m2.f(kc2);
        int[] st = m2.h(kc2);
        String[] names = {"HP", "Attack", "Defense", "Sp. Atk", "Sp. Def", "Speed"};
        float labelW = l2.a("Defense  ", 0.9f);
        float valW = l2.a("999/999", 0.9f);
        float barX = lx + labelW + valW + 6.0f, barW = Math.max(lx + leftW - barX, 10.0f);
        for (int i = 0; i < 6; ++i) {
            String val;
            int v;
            if (i == 0) {
                val = maxHp != null ? kc2.h() + "/" + maxHp : kc2.h() + "/?";
                v = maxHp != null ? maxHp : kc2.h();
            } else if (st != null && st.length >= i) {
                v = st[i - 1];
                val = String.valueOf(v);
            } else {
                v = 0;
                val = "?";
            }
            l2.a(DIM, names[i], lx, y, 0.9f);
            l2.b(INK, val, lx + labelW + valW, y, 0.9f);
            float by = y - lh * 0.5f - 2.0f;
            l2.a(TRACK, barX, by, barW, 4.0f, 2.0f);
            float f = Math.min(v / 160.0f, 1.0f);
            if (f > 0.0f) {
                l2.a(i == 0 ? HP_G : STAT, barX, by, Math.max(barW * f, 3.0f), 4.0f, 2.0f);
            }
            y -= lh + 1.0f;
        }
        y -= 2.0f;
        l2.a(MUTED, "IV " + join(kc2.n()) + "   EV " + join(kc2.m()), lx, y, 0.8f);
        l2.b(MUTED, "X back", right - pad, y, 0.8f);

        // Right: moves as plates.
        boolean switching = b2 != null && b2.b() >= 0;
        List<?> raw = b2 != null && b2.a() != null ? b2.a() : kc2.l();
        List<kc.b> moves = new ArrayList<kc.b>();
        for (Object o : raw) {
            kc.b mv = (kc.b) o;
            if (mv.a() != 0) {
                moves.add(mv);
            }
        }
        float my = colTop;
        l2.a(switching ? GOLD : ACCENT, switching ? "MOVES  \u00b7  SWITCH" : "MOVES", rx, my, 0.85f);
        if (b2 != null && !switching && moves.size() >= 2) {
            l2.b(MUTED, "A reorder", right - pad, my, 0.8f);
        }
        my -= lh + 2.0f;
        float plateH = lh * 2.0f + 6.0f;
        float avail = my - (y0 + footH);
        if (moves.size() > 0 && plateH * moves.size() + 4.0f * (moves.size() - 1) > avail) {
            plateH = Math.max(lh + 6.0f, (avail - 4.0f * (moves.size() - 1)) / moves.size());
        }
        boolean twoLine = plateH >= lh * 2.0f + 4.0f;
        for (int i = 0; i < moves.size(); ++i) {
            kc.b mv = moves.get(i);
            m.c mc = (m.c) m2.b().get(mv.a());
            float py = my - plateH;
            Color fill = PLATE;
            Color edge = PLATE_EDGE;
            if (switching && (i == b2.b() || i == b2.c())) {
                edge = i == b2.c() ? GOLD : ACCENT;
            }
            l2.a(fill, edge, rx, py, rw, plateH, 5.0f, 1.0f);
            if (switching && i == b2.c()) {
                l2.a(CURSOR, rx + 1.0f, py + 1.0f, rw - 2.0f, plateH - 2.0f, 4.0f);
            } else if (switching && i == b2.b()) {
                l2.a(PICK, rx + 1.0f, py + 1.0f, rw - 2.0f, plateH - 2.0f, 4.0f);
            }
            String pp = String.valueOf(mv.b());
            if (mc != null && mc.d() != null) {
                pp = mv.b() + "/" + ky.a.a(kc2.a(), mv.a(), mc.d().intValue());
            }
            String mname = m2.d(mv.a());
            float ty = py + plateH - 3.0f;
            l2.a(INK, mname, rx + 6.0f, ty, 1.0f);
            String mtype = mc != null ? mc.c() : null;
            if (twoLine) {
                if (mtype != null) {
                    Texture pill = m2.b(mtype);
                    if (pill != null) {
                        l2.a(pill, rx + 6.0f, py + 3.0f, 24.0f, 12.0f);
                    } else {
                        l2.a(MUTED, mtype.toUpperCase(Locale.ROOT), rx + 6.0f, py + 3.0f + lh * 0.8f, 0.8f);
                    }
                }
                l2.b(DIM, "PP " + pp, rx + rw - 6.0f, py + 3.0f + lh * 0.9f, 0.9f);
            } else {
                l2.b(DIM, "PP " + pp, rx + rw - 6.0f, ty, 0.9f);
            }
            my = py - 4.0f;
        }

        // Footer: HP and EXP bars across the card.
        float fy = y0 + pad + lh;
        float barL = lx + l2.a("EXP  ", 0.9f);
        float barR = right - pad - l2.a("9999 to next", 0.85f) - 8.0f;
        int hp = kc2.h();
        int mhp = maxHp != null ? maxHp : 0;
        float hpF = mhp > 0 ? Math.max(0.0f, Math.min(1.0f, hp / (float) mhp)) : 0.0f;
        Color hpC = hpF > 0.5f ? HP_G : (hpF > 0.2f ? HP_Y : HP_R);
        float rowHp = fy + lh + 2.0f;
        l2.a(DIM, "HP", lx, rowHp, 0.9f);
        bar(l2, barL, rowHp - lh * 0.5f - 3.0f, barR - barL, 6.0f, hpF, hpC);
        l2.a(INK, hp + " / " + (mhp > 0 ? String.valueOf(mhp) : "?"), barR + 8.0f, rowHp, 0.85f);
        int[] ex = m2.e().a(kc2.d(), kc2.g(), kc2.k());
        float exF = 0.0f;
        String next;
        if (ex != null && ex[1] > 0) {
            exF = Math.max(0.0f, Math.min(1.0f, ex[0] / (float) ex[1]));
            next = (ex[1] - ex[0]) + " to next";
        } else {
            next = kc2.g() >= 100 ? "Lv. 100" : "Exp " + kc2.k();
            exF = kc2.g() >= 100 ? 1.0f : 0.0f;
        }
        l2.a(DIM, "EXP", lx, fy, 0.9f);
        bar(l2, barL, fy - lh * 0.5f - 3.0f, barR - barL, 6.0f, exF, EXP);
        l2.a(MUTED, next, barR + 8.0f, fy, 0.85f);
    }

    private static void bar(l l2, float x, float y, float w2, float h, float f, Color fill) {
        l2.a(TRACK, CARD_EDGE, x, y, w2, h, h / 2.0f, 1.0f);
        if (f > 0.0f) {
            l2.a(fill, x + 1.0f, y + 1.0f, Math.max((w2 - 2.0f) * f, h - 2.0f), h - 2.0f, (h - 2.0f) / 2.0f);
        }
    }

    private static String pad3(int n) {
        String s = String.valueOf(n);
        while (s.length() < 3) {
            s = "0" + s;
        }
        return s;
    }

    private static String join(int[] v) {
        StringBuilder sb = new StringBuilder();
        if (v != null) {
            for (int i = 0; i < v.length; ++i) {
                if (i > 0) {
                    sb.append('/');
                }
                sb.append(v[i]);
            }
        }
        return sb.toString();
    }

    public static /* synthetic */ void a(w w2, l l2, com.monmmo.client.z.l.a a2, kc kc2, m m2, w.b b2, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            b2 = null;
        }
        w2.a(l2, a2, kc2, m2, b2);
    }

    public static final class b {
        private final List a;
        private final int b;
        private final int c;

        public b(List list, int n2, int n3) {
            Intrinsics.checkNotNullParameter(list, "");
            this.a = list;
            this.b = n2;
            this.c = n3;
        }

        public final List a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }
    }
}
