/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.a;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class cd {
    public static final cd a = new cd();
    private static final Color b = new Color(0.055f, 0.067f, 0.125f, 1.0f);
    private static final Color c = a.a(0x12152A);
    private static final Color d = a.a(0x484F78);
    private static final Color e = a.a(0x797FA0);
    private static final Color f = a.a(0x232948);
    private static final Color g = a.a(0x161B33);
    private static final Color h = a.a(0x101427);
    private static final Color i = a.a(0x474E74);
    private static final Color j = a.a(0x202646);
    private static final Color k = a.a(0x161B34);
    private static final Color l = a.a(0x5D648A);
    private static final Color m = a.a(0x3D4366);
    private static final Color n = a.a(0x282E4C);
    private static final Color o = a.a(0xBD9AFF);
    private static final Color p = new Color(0.110f, 0.129f, 0.235f, 0.86f);
    private static final Color q = a.a(0x343A59);
    private static final Color r = a.a(0xBD9AFF);
    private static final Color s = a.a(0x9BA3CA);
    private static final Color t = a.a(0xF5F2FF);
    private static final Color u = a.a(0x888EAE);
    private static final Color v = a.a(0x282828);
    private static final Color w = new Color(0.0f, 0.0f, 0.0f, 0.5f);
    private static final Color x = a.a(16306224);
    private static final Color y = a.a(6990079);
    private static final Color z = a.a(16743050);
    private static final List A;
    private static final float[] B;

    private cd() {
    }

    public final Color a() {
        return b;
    }

    public final Color b() {
        return c;
    }

    public final Color c() {
        return e;
    }

    public final Color d() {
        return f;
    }

    public final Color e() {
        return g;
    }

    public final Color f() {
        return h;
    }

    public final Color g() {
        return o;
    }

    public final Color h() {
        return s;
    }

    public final Color i() {
        return t;
    }

    public final Color j() {
        return u;
    }

    public final Color k() {
        return w;
    }

    public final Color l() {
        return x;
    }

    public final Color m() {
        return y;
    }

    public final Color n() {
        return z;
    }

    public final Color a(int n2) {
        return new Color((float)(n2 >> 16 & 0xFF) / 255.0f, (float)(n2 >> 8 & 0xFF) / 255.0f, (float)(n2 & 0xFF) / 255.0f, 1.0f);
    }

    public final void a(l l2, a a2, float f2, Color color, float f3) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        float f4 = a2.a() + f2;
        float f5 = a2.b() + f2;
        float f6 = a2.c() - f2 * 2.0f;
        float f7 = a2.d() - f2 * 2.0f;
        if (f6 <= 0.0f || f7 <= 0.0f) {
            return;
        }
        l2.b(color, f4, f5 + f7 - f3, f6, f3);
        l2.b(color, f4, f5, f6, f3);
        l2.b(color, f4, f5 + f3, f3, f7 - 2.0f * f3);
        l2.b(color, f4 + f6 - f3, f5 + f3, f3, f7 - 2.0f * f3);
    }

    public static /* synthetic */ void a(cd cd2, l l2, a a2, float f2, Color color, float f3, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            f3 = 1.0f;
        }
        cd2.a(l2, a2, f2, color, f3);
    }

    public final void a(l l2, aw aw2, a a2, Color color, Color color2, int n2, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        if (a2.d() <= 0.0f || a2.c() <= 0.0f) {
            return;
        }
        int n3 = RangesKt.coerceAtLeast((int)n2, (int)1);
        float f4 = a2.d() / (float)n3;
        for (int i2 = 0; i2 < n3; ++i2) {
            float f5;
            float f6 = n3 == 1 ? 0.0f : (float)i2 / ((float)n3 - 1.0f);
            Color color3 = aw2.a(color.r + (color2.r - color.r) * f6, color.g + (color2.g - color.g) * f6, color.b + (color2.b - color.b) * f6, f2 + (f3 - f2) * f6);
            float f7 = (float)Math.rint(a2.e() - (float)i2 * f4);
            float f8 = f5 = i2 == n3 - 1 ? a2.b() : (float)Math.rint(a2.e() - (float)(i2 + 1) * f4);
            if (!(f7 > f5)) continue;
            l2.b(color3, a2.a(), f5, a2.c(), f7 - f5);
        }
    }

    public static /* synthetic */ void a(cd cd2, l l2, aw aw2, a a2, Color color, Color color2, int n2, float f2, float f3, int n3, Object object) {
        if ((n3 & 0x20) != 0) {
            n2 = 8;
        }
        if ((n3 & 0x40) != 0) {
            f2 = color.a;
        }
        if ((n3 & 0x80) != 0) {
            f3 = color2.a;
        }
        cd2.a(l2, aw2, a2, color, color2, n2, f2, f3);
    }

    public final a a(l l2, aw aw2, a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.b(b, a2.a(), a2.b(), a2.c(), a2.d());
        a a3 = new a(a2.a() + 1.0f, a2.b() + 1.0f, a2.c() - 2.0f, a2.d() - 2.0f);
        l2.b(c, a3.a(), a3.b(), a3.c(), a3.d());
        l2.b(d, a3.a(), a3.b(), 2.0f, a3.d() - f2);
        a a4 = new a(a3.a(), a3.e() - f2, a3.c(), f2);
        l2.b(e, a4.a(), a4.e() - 1.0f, a4.c(), 1.0f);
        cd.a(this, l2, aw2, new a(a4.a(), a4.b() + 3.0f, a4.c(), a4.d() - 4.0f), f, g, 12, 0.0f, 0.0f, 192, null);
        l2.b(h, a4.a(), a4.b() + 1.0f, a4.c(), 2.0f);
        l2.b(b, a4.a(), a4.b(), a4.c(), 1.0f);
        return a4;
    }

    public final void a(l l2, Color color, String string, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        l2.a(w, string, f2 + 1.0f, f3 - 1.0f, f4);
        l2.a(color, string, f2, f3, f4);
    }

    public final void a(l l2, float f2, float f3, float f4, Color color, Color color2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        l2.a(color2, "*", f2 + 1.0f, f3 - 1.0f, f4);
        l2.a(color, "*", f2, f3, f4);
    }

    public static /* synthetic */ void a(cd cd2, l l2, float f2, float f3, float f4, Color color, Color color2, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            color = x;
        }
        if ((n2 & 0x20) != 0) {
            color2 = w;
        }
        cd2.a(l2, f2, f3, f4, color, color2);
    }

    public final void a(l l2, String string, float f2, float f3, float f4, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        float f5 = f2 - l2.a(string, f4) / 2.0f;
        l2.a(w, string, f5 + 2.0f, f3 - 2.0f, f4);
        for (Object pairObj : A) {
            Pair pair = (Pair)pairObj;
            float f6 = ((Number)pair.component1()).floatValue();
            float f7 = ((Number)pair.component2()).floatValue();
            l2.a(v, string, f5 + f6, f3 + f7, f4);
        }
        l2.a(color, string, f5, f3, f4);
    }

    public static /* synthetic */ void a(cd cd2, l l2, String string, float f2, float f3, float f4, Color color, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            color = t;
        }
        cd2.a(l2, string, f2, f3, f4, color);
    }

    public final void a(l l2, aw aw2, a a2, boolean bl2, boolean bl3, boolean bl4) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Color fill = bl3 ? aw2.a(0.243f, 0.192f, 0.408f, 0.94f) : (bl2 ? aw2.a(0.165f, 0.188f, 0.310f, 0.92f) : aw2.a(0.110f, 0.129f, 0.235f, 0.88f));
        Color border = (bl3 || bl2) ? aw2.a(0.741f, 0.604f, 1.000f, 0.95f) : aw2.a(0.475f, 0.498f, 0.627f, 0.70f);
        if (!bl4) {
            fill = aw2.a(0.082f, 0.098f, 0.180f, 0.65f);
            border = aw2.a(0.35f, 0.37f, 0.48f, 0.45f);
        }
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), 7.0f, (bl3 ? 1.3f : 1.0f));
    }

    public static /* synthetic */ void a(cd cd2, l l2, aw aw2, a a2, boolean bl2, boolean bl3, boolean bl4, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            bl4 = true;
        }
        cd2.a(l2, aw2, a2, bl2, bl3, bl4);
    }

    public final void a(l l2, aw aw2, a a2, String string, float f2, boolean bl2, boolean bl3, Function0 function0) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        this.a(l2, aw2, a2, aw2.a(a2), bl2, bl3);
        String string2 = l2.a(string, a2.c() - 6.0f, f2);
        float f3 = a2.b() + (a2.d() + l2.b(f2)) / 2.0f;
        this.a(l2, bl3 ? t : u, string2, a2.a() + (a2.c() - l2.a(string2, f2)) / 2.0f, f3, f2);
        if (bl3) {
            aw2.a(a2, (arg_0, arg_1) -> Boolean.valueOf(cd.a(function0, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue())));
        }
    }

    public static /* synthetic */ void a(cd cd2, l l2, aw aw2, a a2, String string, float f2, boolean bl2, boolean bl3, Function0 function0, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x40) != 0) {
            bl3 = true;
        }
        cd2.a(l2, aw2, a2, string, f2, bl2, bl3, function0);
    }

    public final void b(l l2, aw aw2, a a2, boolean bl2, boolean bl3, boolean bl4) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.b(p, a2.a() + 1.0f, a2.b() + 1.0f, a2.c() - 2.0f, a2.d() - 2.0f);
        Color color = bl2 ? r : b;
        float[] fArray = B;
        int n2 = fArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = i2;
            float f2 = fArray[i2];
            cd.a(this, l2, a2, 2.0f + (float)n3, aw2.a(color.r, color.g, color.b, f2), 0.0f, 16, null);
        }
        if (bl3) {
            l2.b(aw2.a(1.0f, 1.0f, 1.0f, 0.07f), a2.a() + 2.0f, a2.b() + 2.0f, a2.c() - 4.0f, a2.d() - 4.0f);
        }
        if (bl2) {
            cd.a(this, l2, a2, 0.0f, aw2.a(cd.r.r, cd.r.g, cd.r.b, 0.59f), 0.0f, 16, null);
            cd.a(this, l2, a2, 1.0f, r, 0.0f, 16, null);
        } else if (bl4) {
            cd.a(this, l2, a2, 1.0f, s, 0.0f, 16, null);
        } else {
            cd.a(this, l2, a2, 1.0f, q, 0.0f, 16, null);
        }
    }

    public final void a(l l2, aw aw2, a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.b(aw2.a(1.0f, 1.0f, 1.0f, 0.05f), a2.a(), a2.b(), a2.c(), a2.d());
        float[] fArray = new float[]{0.28f, 0.24f, 0.17f, 0.12f, 0.08f, 0.05f};
        float[] fArray2 = fArray;
        int n2 = fArray2.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = i2;
            float f2 = fArray2[i2];
            float f3 = 0.12f + (float)n3 * 0.12f;
            cd.a(this, l2, a2, n3, aw2.a(f3, f3, f3, f2), 0.0f, 16, null);
        }
        Color color = aw2.a(1.0f, 1.0f, 1.0f, 0.05f);
        float f4 = a2.e() - 8.0f;
        while (f4 - 5.0f > a2.b() + 6.0f) {
            float f5 = a2.a() + 8.0f;
            while (f5 + 5.0f < a2.f() - 6.0f) {
                l2.b(color, f5 + 2.0f, f4 - 5.0f, 1.0f, 5.0f);
                l2.b(color, f5 + 5.0f, f4 - 8.0f, 5.0f, 1.0f);
                f5 += 10.0f;
            }
            f4 -= 10.0f;
        }
    }

    public final void b(l l2, aw aw2, a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.b(aw2.a(0.58f, 0.58f, 0.58f, 0.16f), a2.a(), a2.b(), a2.c(), a2.d());
        cd.a(this, l2, a2, 0.0f, aw2.a(0.0f, 0.0f, 0.0f, 0.55f), 0.0f, 16, null);
    }

    public final void a(l l2, aw aw2, a a2, String string, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        l2.b(aw2.a(0.1f, 0.12f, 0.14f, 0.85f), a2.a(), a2.b(), a2.c(), a2.d());
        l2.b(aw2.a(1.0f, 1.0f, 1.0f, 0.1f), a2.a(), a2.e() - 1.0f, a2.c(), 1.0f);
        float f3 = a2.b() + (a2.d() + l2.b(f2)) / 2.0f;
        this.a(l2, t, string, a2.a() + (a2.c() - l2.a(string, f2)) / 2.0f, f3, f2);
    }

    private static final boolean a(Function0 function0, float f2, float f3) {
        function0.invoke();
        return true;
    }

    static {
        Object[] objectArray = new Pair[]{TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(1.0f))};
        A = CollectionsKt.listOf((Object[])objectArray);
        float[] fArr = new float[4];
        fArr[0] = 0.29f;
        fArr[1] = 0.19f;
        fArr[2] = 0.1f;
        fArr[3] = 0.05f;
        B = fArr;
    }
}

