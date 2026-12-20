package com.monmmo.client.z.b;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.monmmo.client.z.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/** Dark Glass Pok\u00e9dex entry shown after a catch. 0.2.223's az.a(l, Area, az.a, Texture, String) is patched to call draw(). */
public final class DarkGlassDex {
    private DarkGlassDex() {
    }

    private static final Color DG_CARD = new Color(0x0D1124F5), DG_EDGE = new Color(0x5D6488FF), DG_WELL = new Color(0x0B0E1EFF),
            DG_WELL_EDGE = new Color(0x2E3560FF), DG_INK = new Color(0xF2F4FFFF), DG_DIM = new Color(0xB8BEDAFF),
            DG_MUTED = new Color(0x7F86A8FF), DG_ACCENT = new Color(0xBD9AFFFF), DG_GOLD = new Color(0xE9C46AFF),
            DG_DIVIDER = new Color(0x5D648880), DG_SHADE = new Color(0x00000099), DG_CHIP = new Color(0x161C3AFF),
            DG_GLOW = new Color(0xBD9AFF22);

    /** Dark Glass Pok\u00e9dex entry: glass card, framed sprite, number/name header, height and weight chips, wrapped entry text. */
    public static void draw(l l2, com.monmmo.client.z.l.a a2, az.a a3, Texture texture, String string) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        l2.b(DG_SHADE, a2.a(), a2.b(), a2.c(), a2.d());
        float cw = Math.min(a2.c() * 0.84f, a2.d() * 2.2f);
        float ch = Math.min(a2.d() * 0.78f, cw * 0.56f);
        float cx = a2.a() + (a2.c() - cw) / 2.0f;
        float cy = a2.b() + (a2.d() - ch) / 2.0f;
        float top = cy + ch;
        float right = cx + cw;
        float lh1 = Math.max(l2.a(1.0f), 1.0f);
        float sName = Math.max(1.2f, Math.min(3.2f, ch * 0.085f / lh1));
        float sHead = Math.max(1.0f, Math.min(2.2f, ch * 0.052f / lh1));
        float sBody = Math.max(1.0f, Math.min(2.0f, ch * 0.047f / lh1));
        float pad = ch * 0.07f;
        float radius = Math.max(6.0f, ch * 0.03f);
        l2.a(DG_CARD, DG_EDGE, cx, cy, cw, ch, radius, Math.max(1.0f, ch * 0.004f));

        // Header strip.
        float hy = top - pad;
        String num = az.a.a(a3.b());
        l2.a(DG_ACCENT, "POK\u00c9DEX  \u00b7  REGISTERED", cx + pad, hy, sHead * 0.8f);
        l2.b(DG_GOLD, num, right - pad, hy, sHead);
        hy -= l2.a(sHead) + ch * 0.02f;
        l2.a(DG_INK, a3.c(), cx + pad, hy, sName);
        hy -= l2.a(sName) + ch * 0.025f;
        l2.b(DG_DIVIDER, cx + pad, hy, cw - pad * 2.0f, Math.max(1.0f, ch * 0.003f));
        float bodyTop = hy - ch * 0.04f;

        // Sprite well on the left.
        float footH = l2.a(sBody) + ch * 0.07f;
        float well = Math.min(bodyTop - (cy + footH) , cw * 0.34f);
        float wx = cx + pad;
        float wy = bodyTop - well;
        l2.a(DG_WELL, DG_WELL_EDGE, wx, wy, well, well, radius, Math.max(1.0f, ch * 0.003f));
        l2.a(DG_GLOW, wx + well * 0.08f, wy + well * 0.08f, well * 0.84f, well * 0.84f, radius);
        if (texture != null) {
            float sp = well * 0.86f;
            int tw = Math.max(texture.getWidth(), 1);
            int th = Math.max(texture.getHeight(), 1);
            float k = Math.min(sp / tw, sp / th);
            float iw = tw * k, ih = th * k;
            l2.b(texture, wx + (well - iw) / 2.0f, wy + (well - ih) / 2.0f, iw, ih);
        }

        // Right column: category, height/weight chips, entry text.
        float rx = wx + well + pad * 0.9f;
        float rw = right - pad - rx;
        float y = bodyTop;
        String cat = a3.d();
        if (cat != null) {
            l2.a(DG_ACCENT, cat, rx, y, sHead);
            y -= l2.a(sHead) + ch * 0.03f;
        }
        float chipH = l2.a(sBody) + ch * 0.03f;
        float chx = rx;
        String[][] chips = new String[][]{{"HT", a3.e()}, {"WT", a3.f()}};
        for (String[] c2 : chips) {
            if (c2[1] == null) continue;
            float lw = l2.a(c2[0] + "  ", sBody);
            float vw = l2.a(c2[1], sBody);
            float wdt = lw + vw + ch * 0.05f;
            l2.a(DG_CHIP, DG_WELL_EDGE, chx, y - chipH, wdt, chipH, chipH / 2.0f, Math.max(1.0f, ch * 0.003f));
            float ty = y - (chipH - l2.a(sBody)) / 2.0f;
            l2.a(DG_MUTED, c2[0], chx + ch * 0.025f, ty, sBody);
            l2.a(DG_INK, c2[1], chx + ch * 0.025f + lw, ty, sBody);
            chx += wdt + ch * 0.025f;
        }
        if (a3.e() != null || a3.f() != null) {
            y -= chipH + ch * 0.05f;
        }
        String text = a3.g();
        if (text != null) {
            float lh = l2.a(sBody) * 1.25f;
            for (Object o : wrap(l2, text, rw, sBody)) {
                if (y - l2.a(sBody) < cy + footH) break;
                l2.a(DG_DIM, (String)o, rx, y, sBody);
                y -= lh;
            }
        }

        // Footer hint chip.
        float hs = sBody * 0.9f;
        float hw = l2.a(string, hs) + ch * 0.06f;
        float hh = l2.a(hs) + ch * 0.025f;
        float hx = right - pad - hw;
        float hyb = cy + ch * 0.035f;
        l2.a(DG_CHIP, DG_EDGE, hx, hyb, hw, hh, hh / 2.0f, Math.max(1.0f, ch * 0.003f));
        l2.a(DG_INK, string, hx + ch * 0.03f, hyb + hh - (hh - l2.a(hs)) / 2.0f, hs);
    }

    private static List<String> wrap(l l2, String text, float width, float scale) {
        List<String> out = new ArrayList<String>();
        StringBuilder line = new StringBuilder();
        for (String word : text.trim().split("\\s+")) {
            String next = line.length() == 0 ? word : line + " " + word;
            if (line.length() > 0 && l2.a(next, scale) > width) {
                out.add(line.toString());
                line = new StringBuilder(word);
            } else {
                line = new StringBuilder(next);
            }
        }
        if (line.length() > 0) {
            out.add(line.toString());
        }
        return out;
    }
}
