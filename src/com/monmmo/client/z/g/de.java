/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.cd;
import com.monmmo.client.z.g.fl;
import com.monmmo.client.z.g.i;
import com.monmmo.client.z.l;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class de {
    public static final de a = new de();
    private static final Color b = new Color(0.055f, 0.067f, 0.125f, 1.0f);
    private static final Color c = cd.a.a(0x797FA0);
    private static final Color d = cd.a.a(0x12152A);
    private static final Color e = cd.a.a(0x1E2342);
    private static final Color f = cd.a.a(0x14182D);
    private static final Color g = cd.a.a(0x797FA0);
    private static final Color h = cd.a.a(0x13172C);
    private static final Color i = cd.a.a(0x0E1224);
    private static final Color j = cd.a.a(0x2B3152);
    private static final Color k = cd.a.a(0x262146);
    private static final Color l = cd.a.a(0x1D2140);
    private static final Color m = cd.a.a(0x171B34);
    private static final Color n = cd.a.a(0xF5F2FF);
    private static final Color o = cd.a.a(0x747C9E);
    private static final Color p = cd.a.a(0x080A14);
    private static final Color q = cd.a.a(0xF5F2FF);
    private static final Color r = cd.a.a(0x6CEEAA);
    private static final Color s = cd.a.a(0xF98093);
    private static final Color t = cd.a.a(0xBD9AFF);
    private static final Color u = cd.a.a(0xC9CBEB);
    private static final Map v;
    private static final List w;
    private static final Color x;
    private static final Color y;
    private static final Color z;
    private static final Color A;
    private static final Color B;
    private static final List C;

    private de() {
    }

    public final Color a() {
        return n;
    }

    public final Color b() {
        return o;
    }

    public final Color c() {
        return q;
    }

    public final Color d() {
        return r;
    }

    public final Color e() {
        return s;
    }

    public final Color f() {
        return t;
    }

    public final Color g() {
        return u;
    }

    public final Color a(String string) {
        String string2;
        Color outColor;
        block3: {
            block2: {
                string2 = string;
                if (string2 == null) break block2;
                String string3 = string2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
                string2 = string3;
                if (string3 == null) break block2;
                String string4 = string2;
                boolean bl2 = false;
                Color color = (Color)v.get(string4);
                outColor = color;
                if (color != null) break block3;
            }
            Color color = Color.WHITE;
            outColor = color;
            Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        }
        return outColor;
    }

    private final Color a(Color color, Color color2, float f2, aw aw2, float f3) {
        return aw2.a(color.r + (color2.r - color.r) * f2, color.g + (color2.g - color.g) * f2, color.b + (color2.b - color.b) * f2, f3);
    }

    public final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, Color color, Color color2, int n2, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        if (a2.c() <= 0.0f || a2.d() <= 0.0f) {
            return;
        }
        int n3 = RangesKt.coerceAtLeast((int)n2, (int)1);
        float f4 = a2.d() / (float)n3;
        for (int i2 = 0; i2 < n3; ++i2) {
            float f5 = n3 == 1 ? 0.0f : (float)i2 / ((float)n3 - 1.0f);
            l2.b(this.a(color, color2, f5, aw2, f2 + (f3 - f2) * f5), a2.a(), a2.e() - (float)(i2 + 1) * f4, a2.c(), f4 + 0.5f);
        }
    }

    public static /* synthetic */ void a(de de2, l l2, aw aw2, com.monmmo.client.z.l.a a2, Color color, Color color2, int n2, float f2, float f3, int n3, Object object) {
        if ((n3 & 0x40) != 0) {
            f2 = 1.0f;
        }
        if ((n3 & 0x80) != 0) {
            f3 = f2;
        }
        de2.a(l2, aw2, a2, color, color2, n2, f2, f3);
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, Color color, float f2, com.monmmo.client.z.l.a a3) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (a2.c() <= 0.0f || a2.d() <= 0.0f) {
            return;
        }
        float f3 = a2.c() / 2.0f;
        float f4 = a2.d() / 2.0f;
        float f5 = a2.a() + f3;
        for (float f6 = a2.b(); f6 < a2.e(); f6 += f2) {
            float f7 = f6 + f2 / 2.0f - (a2.b() + f4);
            float f8 = 1.0f - f7 / f4 * (f7 / f4);
            if (!(f8 > 0.0f)) continue;
            float f9 = f3 * (float)Math.sqrt(f8);
            float f10 = f5 - f9;
            float f11 = f5 + f9;
            float f12 = f6;
            float f13 = Math.min(f6 + f2, a2.e());
            if (a3 != null) {
                f10 = Math.max(f10, a3.a());
                f11 = Math.min(f11, a3.f());
                f12 = Math.max(f12, a3.b());
                f13 = Math.min(f13, a3.e());
            }
            if (!(f11 > f10) || !(f13 > f12)) continue;
            l2.b(color, f10, f12, f11 - f10, f13 - f12);
        }
    }

    public static /* synthetic */ void a(de de2, l l2, com.monmmo.client.z.l.a a2, Color color, float f2, com.monmmo.client.z.l.a a3, int n2, Object object) {
        if ((n2 & 8) != 0) {
            f2 = 1.5f;
        }
        if ((n2 & 0x10) != 0) {
            a3 = null;
        }
        de2.a(l2, a2, color, f2, a3);
    }

    public final void a(l l2, aw aw2, a a2) {
        com.monmmo.client.z.l.a a3;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = a2.b();
        l2.a(aw2.a(0.075f, 0.090f, 0.172f, 0.95f), aw2.a(0.475f, 0.498f, 0.627f, 0.88f), a2.a().a(), a2.a().b(), a2.a().c(), a2.a().d(), 12.0f * f2, 1.4f * f2);
        com.monmmo.client.z.l.a a7 = a2.a(4.0f, 4.0f, 498.0f, 28.0f);
        de.a(this, l2, aw2, a7, e, f, 8, 0.94f, 0.94f, 0, null);
        com.monmmo.client.z.l.a hdrLine = a2.a(4.0f, 32.0f, 498.0f, 1.0f);
        l2.b(aw2.a(0.475f, 0.498f, 0.627f, 0.42f), hdrLine.a(), hdrLine.b(), hdrLine.c(), hdrLine.d());
        a3 = a2.a(5.0f, 34.0f, 266.0f, 276.0f);
        l2.a(aw2.a(0.062f, 0.075f, 0.149f, 0.92f), aw2.a(0.28f, 0.31f, 0.46f, 0.65f), a3.a(), a3.b(), a3.c(), a3.d(), 8.0f * f2, 1.0f * f2);
        com.monmmo.client.z.l.a a9 = a2.a(274.0f, 34.0f, 226.0f, 22.0f);
        de.a(this, l2, aw2, a9, k, m, 6, 0.95f, 0.95f, 0, null);
        com.monmmo.client.z.l.a a10 = a2.a(274.0f, 55.0f, 226.0f, 1.0f);
        l2.b(aw2.a(0.741f, 0.604f, 1.000f, 0.38f), a10.a(), a10.b(), a10.c(), a10.d());
        com.monmmo.client.z.l.a a11 = a2.a(274.0f, 264.0f, 226.0f, 46.0f);
        l2.a(aw2.a(0.082f, 0.098f, 0.180f, 0.94f), aw2.a(0.32f, 0.35f, 0.52f, 0.65f), a11.a(), a11.b(), a11.c(), a11.d(), 8.0f * f2, 1.0f * f2);
        this.a(l2, aw2, a2.a(460.0f, 269.0f, 36.0f, 36.0f), f2);
    }

    private final void c(l l2, aw aw2, com.monmmo.client.z.l.a a2, float f2) {
        Color color = aw2.a(0.25f, 0.28f, 0.45f, 0.35f);
        l2.b(color, a2.a(), a2.b(), f2, a2.d());
    }

    public final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.a(aw2.a(0.110f, 0.129f, 0.235f, 0.92f), aw2.a(0.475f, 0.498f, 0.627f, 0.72f), a2.a(), a2.b(), a2.c(), a2.d(), 7.0f * f2, 1.1f * f2);
    }

    public final void a(l l2, aw aw2, a a2, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        float f2 = a2.b();
        com.monmmo.client.z.l.a a3 = a2.a(273.0f, 56.0f, 228.0f, 207.0f);
        Color color2 = new Color(color.r * 0.44f, color.g * 0.44f, color.b * 0.44f, 1.0f);
        Color color3 = new Color(color.r * 0.27f, color.g * 0.27f, color.b * 0.27f, 1.0f);
        Color color4 = new Color(color.r * 0.18f, color.g * 0.18f, color.b * 0.18f, 1.0f);
        float f3 = a3.e() - a3.d() * 0.55f;
        de.a(this, l2, aw2, new com.monmmo.client.z.l.a(a3.a(), f3, a3.c(), a3.e() - f3), color2, color3, 14, 0.0f, 0.0f, 192, null);
        de.a(this, l2, aw2, new com.monmmo.client.z.l.a(a3.a(), a3.b(), a3.c(), f3 - a3.b()), color3, color4, 10, 0.0f, 0.0f, 192, null);
        for (Object item_ : w) {
            float[] fArray = (float[])item_;
            float f4 = a3.a() + fArray[0] * a3.c();
            float f5 = a3.e() - fArray[1] * a3.d();
            float f6 = fArray[2] * a3.c();
            for (int i2 = 0; i2 < 6; ++i2) {
                float f7 = 1.0f - (float)i2 * 0.125f;
                Color color5 = aw2.a(color.r, color.g, color.b, fArray[3] * 0.07f);
                this.a(l2, new com.monmmo.client.z.l.a(f4 - f6 * f7, f5 - f6 * f7 * 0.62f, f6 * f7 * 2.0f, f6 * f7 * 1.24f), color5, 2.0f * f2, a3);
            }
        }
        com.monmmo.client.z.l.a a4 = a2.a(307.0f, 176.0f, 164.0f, 64.0f);
        de.a(this, l2, a4, aw2.a(0.0f, 0.0f, 0.0f, 0.16f), f2, null, 16, null);
        de.a(this, l2, new com.monmmo.client.z.l.a(a4.a() + 3.0f * f2, a4.b() + 3.0f * f2, a4.c() - 6.0f * f2, a4.d() - 6.0f * f2), aw2.a(0.0f, 0.0f, 0.0f, 0.1f), f2, null, 16, null);
        cd.a.a(l2, a3, 0.0f, aw2.a(0.0f, 0.0f, 0.0f, 0.35f), f2);
    }

    public final void a(l l2, aw aw2, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        float f5 = 7.0f * f4;
        de.a(this, l2, new com.monmmo.client.z.l.a(f2 - f5 / 2.0f, f3 - f5 / 2.0f, f5, f5), aw2.a(1.0f, 1.0f, 1.0f, 1.0f), f4 * 0.5f, null, 16, null);
        float f6 = 4.0f * f4;
        de.a(this, l2, new com.monmmo.client.z.l.a(f2 - f6 / 2.0f, f3 - f6 / 2.0f, f6, f6), aw2.a(0.263f, 0.263f, 0.267f, 1.0f), f4 * 0.5f, null, 16, null);
    }

    public final void b(l l2, aw aw2, com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (a2.c() <= 0.0f || a2.d() <= 0.0f) {
            return;
        }
        l2.a(aw2.a(0.094f, 0.114f, 0.212f, 0.75f), aw2.a(0.35f, 0.39f, 0.56f, 0.55f), a2.a(), a2.b(), a2.c(), a2.d(), 7.0f * f2, 1.0f * f2);
    }

    public final Pair a(l l2, aw aw2, a a2, float f2, float f3, boolean bl2, boolean bl3) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f7 = a2.b();
        com.monmmo.client.z.l.a rightPill = a2.a(f2 + 111.0f, f3 + 4.0f, 42.0f, 31.0f);
        l2.a(aw2.a(0.141f, 0.165f, 0.286f, 0.90f), aw2.a(0.475f, 0.498f, 0.627f, 0.65f), rightPill.a(), rightPill.b(), rightPill.c(), rightPill.d(), 6.0f * f7, 1.0f * f7);
        com.monmmo.client.z.l.a leftPill = a2.a(f2 + 2.0f, f3 + 2.0f, 112.0f, 36.0f);
        Color leftFill = bl2 ? aw2.a(0.19f, 0.38f, 0.31f, 0.90f) : aw2.a(0.114f, 0.133f, 0.243f, 0.90f);
        Color leftBorder = bl3 ? aw2.a(0.741f, 0.604f, 1.000f, 0.95f) : (bl2 ? aw2.a(0.424f, 0.933f, 0.655f, 0.75f) : aw2.a(0.475f, 0.498f, 0.627f, 0.60f));
        l2.a(leftFill, leftBorder, leftPill.a(), leftPill.b(), leftPill.c(), leftPill.d(), 7.0f * f7, (bl3 ? 1.4f : 1.0f) * f7);
        return TuplesKt.to((Object)a2.a(f2 + 3.0f, f3 + 3.0f, 106.0f, 35.0f), (Object)a2.a(f2 + 112.0f, f3 + 5.0f, 40.0f, 29.0f));
    }

    public final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, Float f2, Color color, float f3) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (a2.c() <= 0.0f || a2.d() <= 0.0f) {
            return;
        }
        float radius = a2.d() / 2.0f;
        l2.a(aw2.a(0.110f, 0.129f, 0.235f, 0.92f), aw2.a(0.37f, 0.40f, 0.56f, 0.72f), a2.a(), a2.b(), a2.c(), a2.d(), radius, f3);
        if (f2 == null || f2.floatValue() <= 0.0f) {
            return;
        }
        float ratio = RangesKt.coerceIn((float)f2.floatValue(), (float)0.0f, (float)1.0f);
        float innerW = Math.max(a2.d() - 2.0f * f3, (a2.c() - 2.0f * f3) * ratio);
        innerW = Math.min(a2.c() - 2.0f * f3, innerW);
        l2.a(color, a2.a() + f3, a2.b() + f3, innerW, a2.d() - 2.0f * f3, Math.max(1.5f, radius - f3));
    }

    public final Color h() {
        return x;
    }

    public final Color i() {
        return y;
    }

    public final Color j() {
        return z;
    }

    public final Color k() {
        return A;
    }

    public final Color l() {
        return B;
    }

    public final void a(l l2, aw aw2, a a2, float f2, float f3, fl fl2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)((Object)fl2), (String)"");
        Color color = bl2 ? new Color(1.0f, 1.0f, 1.0f, 1.0f) : new Color(0.92f, 0.94f, 0.98f, 0.92f);
        Color tabFill = bl2 ? aw2.a(0.243f, 0.192f, 0.408f, 0.94f) : aw2.a(0.110f, 0.129f, 0.235f, 0.72f);
        Color tabBorder = bl2 ? aw2.a(0.741f, 0.604f, 1.000f, 0.95f) : aw2.a(0.475f, 0.498f, 0.627f, 0.55f);
        Color color2 = aw2.a(tabFill.r, tabFill.g, tabFill.b, 1.0f);
        com.monmmo.client.z.l.a tabBox = a2.a(f2 - 1.0f, 5.5f, 20.0f, 23.0f);
        l2.a(tabFill, tabBorder, tabBox.a(), tabBox.b(), tabBox.c(), tabBox.d(), 6.0f * a2.b(), 1.1f * a2.b());
        switch (WhenMappings.a[fl2.ordinal()]) {
            case 1: 
            case 2: {
                de.a(color, a2, f2, f3, l2, 4.0f, 2.0f, 12.0f, 10.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 6.0f, 4.0f, 8.0f, 6.0f, color2);
                de.a(color, a2, f2, f3, l2, 7.0f, 5.0f, 6.0f, 1.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 7.0f, 7.0f, 4.0f, 1.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 9.0f, 12.0f, 2.0f, 2.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 3.0f, 14.0f, 14.0f, 3.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 4.0f, 15.0f, 12.0f, 1.0f, color2);
                break;
            }
            case 3: {
                de.a(color, a2, f2, f3, l2, 3.0f, 13.0f, 3.0f, 4.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 7.0f, 10.0f, 3.0f, 7.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 11.0f, 6.0f, 3.0f, 11.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 15.0f, 2.0f, 3.0f, 15.0f, null, 512, null);
                break;
            }
            case 4: {
                de.a(color, a2, f2, f3, l2, 2.0f, 6.0f, 3.0f, 8.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 15.0f, 6.0f, 3.0f, 8.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 5.0f, 7.0f, 1.0f, 6.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 14.0f, 7.0f, 1.0f, 6.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 6.0f, 9.0f, 8.0f, 2.0f, null, 512, null);
                break;
            }
            case 5: {
                de.a(color, a2, f2, f3, l2, 5.0f, 2.0f, 2.0f, 16.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 13.0f, 2.0f, 2.0f, 16.0f, null, 512, null);
                for (int i2 = 0; i2 < 5; ++i2) {
                    de.a(color, a2, f2, f3, l2, 7.0f, 3.0f + (float)i2 * 3.0f, 6.0f, 1.0f, null, 512, null);
                }
                break;
            }
            case 6: {
                de.a(color, a2, f2, f3, l2, 4.0f, 7.0f, 12.0f, 6.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 3.0f, 8.0f, 1.0f, 4.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 16.0f, 8.0f, 1.0f, 4.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 10.0f, 8.0f, 5.0f, 4.0f, color2);
                break;
            }
            case 7: {
                de.a(color, a2, f2, f3, l2, 4.0f, 2.0f, 12.0f, 16.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 5.0f, 3.0f, 10.0f, 14.0f, color2);
                for (int i3 = 0; i3 < 4; ++i3) {
                    de.a(color, a2, f2, f3, l2, 7.0f, 6.0f + (float)i3 * 3.0f, 6.0f, 1.0f, null, 512, null);
                }
                break;
            }
            case 8: {
                de.a(color, a2, f2, f3, l2, 6.0f, 2.0f, 8.0f, 8.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 5.0f, 3.0f, 10.0f, 6.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 8.0f, 4.0f, 4.0f, 4.0f, color2);
                de.a(color, a2, f2, f3, l2, 6.0f, 10.0f, 3.0f, 8.0f, null, 512, null);
                de.a(color, a2, f2, f3, l2, 11.0f, 10.0f, 3.0f, 8.0f, null, 512, null);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void a(l l2, a a2, float f2, float f3, boolean bl2, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        for (int i2 = 0; i2 < 6; ++i2) {
            float f4 = bl2 ? 6.0f - (float)i2 : 2.0f + (float)i2;
            com.monmmo.client.z.l.a a3 = a2.a(f2 + f4, f3 + (float)i2, 2.0f, 1.0f);
            l2.b(color, a3.a(), a3.b(), a3.c(), a3.d());
            com.monmmo.client.z.l.a a4 = a2.a(f2 + f4, f3 + 11.0f - (float)i2, 2.0f, 1.0f);
            l2.b(color, a4.a(), a4.b(), a4.c(), a4.d());
        }
    }

    public final void a(l l2, a a2, float f2, float f3, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        for (int i2 = 0; i2 < 10; ++i2) {
            com.monmmo.client.z.l.a a3 = a2.a(f2 + (float)i2, f3 + (float)i2, 1.6f, 1.0f);
            l2.b(color, a3.a(), a3.b(), a3.c(), a3.d());
            com.monmmo.client.z.l.a a4 = a2.a(f2 + 8.4f - (float)i2, f3 + (float)i2, 1.6f, 1.0f);
            l2.b(color, a4.a(), a4.b(), a4.c(), a4.d());
        }
    }

    public final void b(l l2, a a2, float f2, float f3, boolean bl2, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        for (int i2 = 0; i2 < 5; ++i2) {
            float f4 = bl2 ? 2.0f + (float)i2 * 1.5f : 8.0f - (float)i2 * 1.5f;
            com.monmmo.client.z.l.a a3 = a2.a(f2 + (8.0f - f4) / 2.0f, f3 + (float)i2, f4, 1.0f);
            l2.b(color, a3.a(), a3.b(), a3.c(), a3.d());
        }
    }

    public final void a(l l2, a a2, float f2, float f3, float f4, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        com.monmmo.client.z.g.i.a.a(l2, a2.a(f2), a2.b(f3 + f4), f4 * a2.b(), color, a2.b(), com.monmmo.client.z.g.i.a.a(f4));
    }

    public final void a(l l2, String string, float f2, float f3, float f4, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        for (Object item_ : C) {
            Pair pair = (Pair)item_;
            float f5 = ((Number)pair.component1()).floatValue();
            float f6 = ((Number)pair.component2()).floatValue();
            l2.a(p, string, f2 + f5, f3 + f6, f4);
        }
        l2.a(color, string, f2, f3, f4);
    }

    public static /* synthetic */ void a(de de2, l l2, String string, float f2, float f3, float f4, Color color, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            color = q;
        }
        de2.a(l2, string, f2, f3, f4, color);
    }

    public final void a(l l2, Color color, String string, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        l2.a(color, string, f2, f3, f4);
        l2.a(color, string, f2 + 0.8f, f3, f4);
    }

    public final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.a(aw2.a(0.082f, 0.098f, 0.180f, 0.94f), aw2.a(0.475f, 0.498f, 0.627f, 0.88f), a2.a(), a2.b(), a2.c(), a2.d(), 10.0f, 1.2f);
    }

    private static final void a(Color color, a a2, float f2, float f3, l l2, float f4, float f5, float f6, float f7, Color color2) {
        com.monmmo.client.z.l.a a3 = a2.a(f2 + f4, f3 + f5, f6, f7);
        l2.b(color2, a3.a(), a3.b(), a3.c(), a3.d());
    }

    static /* synthetic */ void a(Color color, a a2, float f2, float f3, l l2, float f4, float f5, float f6, float f7, Color color2, int n2, Object object) {
        if ((n2 & 0x200) != 0) {
            color2 = color;
        }
        de.a(color, a2, f2, f3, l2, f4, f5, f6, f7, color2);
    }

    static {
        Object[] objectArray = new Pair[]{TuplesKt.to((Object)"normal", (Object)cd.a.a(15257476)), TuplesKt.to((Object)"fighting", (Object)cd.a.a(16222304)), TuplesKt.to((Object)"poison", (Object)cd.a.a(13797843)), TuplesKt.to((Object)"ground", (Object)cd.a.a(15379075)), TuplesKt.to((Object)"rock", (Object)cd.a.a(12892805)), TuplesKt.to((Object)"bug", (Object)cd.a.a(11260797)), TuplesKt.to((Object)"ghost", (Object)cd.a.a(11118047)), TuplesKt.to((Object)"fire", (Object)cd.a.a(0xFF7E7E)), TuplesKt.to((Object)"water", (Object)cd.a.a(52479)), TuplesKt.to((Object)"grass", (Object)cd.a.a(8322966)), TuplesKt.to((Object)"electric", (Object)cd.a.a(16774270)), TuplesKt.to((Object)"psychic", (Object)cd.a.a(0xA58AA8)), TuplesKt.to((Object)"ice", (Object)cd.a.a(11583172)), TuplesKt.to((Object)"dragon", (Object)cd.a.a(6517948)), TuplesKt.to((Object)"dark", (Object)cd.a.a(0x434366))};
        v = MapsKt.mapOf((Pair[])objectArray);
        float[][] fMatrix = new float[9][];
        float[] fArray = new float[]{0.12f, 0.04f, 0.2f, 0.55f};
        fMatrix[0] = fArray;
        fArray = new float[]{0.38f, 0.02f, 0.24f, 0.6f};
        fMatrix[1] = fArray;
        fArray = new float[]{0.66f, 0.05f, 0.22f, 0.5f};
        fMatrix[2] = fArray;
        fArray = new float[]{0.92f, 0.1f, 0.18f, 0.4f};
        fMatrix[3] = fArray;
        fArray = new float[]{0.25f, 0.2f, 0.2f, 0.3f};
        fMatrix[4] = fArray;
        fArray = new float[]{0.58f, 0.24f, 0.24f, 0.26f};
        fMatrix[5] = fArray;
        fArray = new float[]{0.88f, 0.34f, 0.18f, 0.18f};
        fMatrix[6] = fArray;
        fArray = new float[]{0.08f, 0.4f, 0.16f, 0.14f};
        fMatrix[7] = fArray;
        fArray = new float[]{0.42f, 0.5f, 0.22f, 0.1f};
        fMatrix[8] = fArray;
        w = CollectionsKt.listOf((Object[])fMatrix);
        x = cd.a.a(3837670);
        y = cd.a.a(5820504);
        z = cd.a.a(15771696);
        A = cd.a.a(15224888);
        B = cd.a.a(11563232);
        objectArray = new Pair[]{TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(1.0f)), TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(1.0f)), TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(1.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(-1.0f))};
        C = CollectionsKt.listOf((Object[])objectArray);
    }

    public static final class a {
        private final com.monmmo.client.z.l.a a;
        private final float b;

        public a(com.monmmo.client.z.l.a a2, float f2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            this.a = a2;
            this.b = f2;
        }

        public final com.monmmo.client.z.l.a a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final float a(float f2) {
            return this.a.a() + f2 * this.b;
        }

        public final float b(float f2) {
            return this.a.e() - f2 * this.b;
        }

        public final com.monmmo.client.z.l.a a(float f2, float f3, float f4, float f5) {
            return new com.monmmo.client.z.l.a(this.a.a() + f2 * this.b, this.a.e() - (f3 + f5) * this.b, f4 * this.b, f5 * this.b);
        }
    }

    public static final class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[fl.values().length];
            try {
                nArray[fl.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[fl.h.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[fl.b.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[fl.c.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[fl.d.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[fl.e.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[fl.f.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[fl.g.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}

