/*
 * Decompiled with CFR 0.152.
 */
package com.monmmo.client.z.b;

import com.monmmo.client.z.b.df;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class de {
    public static final de a = new de();

    private de() {
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, df df2, float f2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f3 = df2.a("panel.height", 115.0f) * f * RangesKt.coerceIn(f2, 0.0f, 1.0f);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), f3);
    }

    public static com.monmmo.client.z.l.a a(de de2, com.monmmo.client.z.l.a a2, float f, df df2, float f2, int n, Object object) {
        if ((n & 8) != 0) {
            f2 = 1.0f;
        }
        return de2.a(a2, f, df2, f2);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("message.insetLeft", 17.0f) * f;
        float f3 = df2.a("message.insetTop", 17.0f) * f;
        float f4 = df2.a("message.insetRight", 7.0f) * f;
        float f5 = df2.a("message.insetBottom", 7.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a() + f2, a2.b() + f5, RangesKt.coerceAtLeast(a2.c() - f2 - f4, 1.0f), RangesKt.coerceAtLeast(a2.d() - f3 - f5, 1.0f));
    }

    public final float a(float f, df df2) {
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = RangesKt.coerceAtLeast(df2.a("action.columns", 3.0f), 1.0f);
        float f3 = df2.a("action.button.width", 209.0f) * f;
        float f4 = df2.a("action.gap", 5.0f) * f;
        return f2 * f3 + (f2 + 1.0f) * f4;
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = this.a(f, df2);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b(), f2, a2.d());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        int n2 = RangesKt.coerceAtLeast(df2.a("action.columns", 3), 1);
        float f2 = df2.a("action.button.width", 209.0f) * f;
        float f3 = df2.a("action.button.height", 52.0f) * f;
        float f4 = df2.a("action.gap", 5.0f) * f;
        int n3 = n % n2;
        int n4 = n / n2;
        if (de.dg(df2)) {
            float f5 = a2.a() + (df2.a("darkglass.panel.inset", 6.0f) + df2.a("action.promptWidth", 150.0f) + 14.0f) * f;
            float f6 = a2.e() - df2.a("action.marginTop", 14.0f) * f;
            return new com.monmmo.client.z.l.a(f5 + (float)n3 * (f2 + f4), f6 - (float)(n4 + 1) * f3 - (float)n4 * f4, f2, f3);
        }
        return new com.monmmo.client.z.l.a(a2.a() + f4 + (float)n3 * (f2 + f4), a2.e() - f4 - (float)(n4 + 1) * f3 - (float)n4 * f4, f2, f3);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, int n, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("move.minWidth", 210.0f) * f;
        float f3 = df2.a("move.minHeight", 44.0f) * f;
        float f4 = df2.a("move.gapX", 10.0f) * f;
        float f5 = df2.a("move.gapY", 6.0f) * f;
        float f6 = df2.a("move.marginLeft", 10.0f) * f;
        float f7 = df2.a("move.marginTop", 9.0f) * f;
        int n2 = n % 2;
        int n3 = n / 2;
        return new com.monmmo.client.z.l.a(a2.a() + f6 + (float)n2 * (f2 + f4), a2.e() - f7 - (float)(n3 + 1) * f3 - (float)n3 * f5, f2, f3);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("back.width", 96.0f) * f;
        float f3 = df2.a("back.height", 26.0f) * f;
        float f4 = df2.a("back.marginRight", 8.0f) * f;
        float f5 = df2.a("back.marginBottom", 9.0f) * f;
        return new com.monmmo.client.z.l.a(a2.f() - f4 - f2, a2.b() + f5, f2, f3);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a3 = this.c(a2, f, df2);
        if (de.dg(df2)) {
            return this.dgMega(a2, f, df2);
        }
        float f2 = df2.a("mega.width", 96.0f) * f;
        float f3 = df2.a("mega.gap", 6.0f) * f;
        return new com.monmmo.client.z.l.a(a3.a() - f3 - f2, a3.b(), f2, a3.d());
    }

    final com.monmmo.client.z.l.a dgMega(com.monmmo.client.z.l.a a2, float f, df df2) {
        com.monmmo.client.z.l.a a3 = this.c(a2, f, df2);
        float f2 = this.b(a2, 0, f, df2).e();
        float f3 = this.b(a2, 2, f, df2).b();
        float f4 = RangesKt.coerceAtLeast(f2 - f3, 1.0f);
        float f5 = f4 * df2.a("mega.aspect", 1.118f);
        float f6 = df2.a("mega.gap", 6.0f) * f;
        return new com.monmmo.client.z.l.a(a3.a() - f6 - f5, f3, f5, f4);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        if (de.dg(df2)) {
            com.monmmo.client.z.l.a a3 = this.c(a2, f, df2);
            return new com.monmmo.client.z.l.a(a3.a(), a3.e() + df2.a("mega.gap", 6.0f) * f, a3.c(), a3.d());
        }
        com.monmmo.client.z.l.a a4 = this.d(a2, f, df2);
        if (!bl) {
            return a4;
        }
        float f2 = df2.a("mega.gap", 6.0f) * f;
        return new com.monmmo.client.z.l.a(a4.a() - f2 - a4.c(), a4.b(), a4.c(), a4.d());
    }

    public final com.monmmo.client.z.l.a e(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = a2.a() + (df2.a("move.marginLeft", 10.0f) + 2.0f * df2.a("move.minWidth", 210.0f) + df2.a("move.gapX", 10.0f)) * f;
        com.monmmo.client.z.l.a a3 = this.c(a2, f, df2);
        float f3 = f2 + df2.a("moveInfo.gapLeft", 10.0f) * f;
        float f4 = a3.e() + df2.a("moveInfo.gapBottom", 5.0f) * f;
        float f5 = a2.e() - df2.a("move.marginTop", 9.0f) * f;
        float f6 = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(a3.f() - f3, df2.a("moveInfo.maxWidth", 360.0f) * f), 1.0f);
        return new com.monmmo.client.z.l.a(a3.f() - f6, f4, f6, RangesKt.coerceAtLeast(f5 - f4, 0.0f));
    }

    public final com.monmmo.client.z.l.a f(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("moveInfo.pill.width", 56.0f) * f;
        float f3 = df2.a("moveInfo.pill.height", 14.0f) * f;
        float f4 = df2.a("moveInfo.padX", 6.0f) * f;
        float f5 = df2.a("moveInfo.padY", 4.0f) * f;
        float f6 = df2.a("moveInfo.headHeight", 16.0f) * f;
        return new com.monmmo.client.z.l.a(a2.f() - f4 - f2, a2.e() - f5 - (f6 + f3) / 2.0f, f2, f3);
    }

    public final com.monmmo.client.z.l.a g(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a3 = this.f(a2, f, df2);
        float f2 = df2.a("moveInfo.pill.gap", 4.0f) * f;
        return new com.monmmo.client.z.l.a(a3.a() - f2 - a3.c(), a3.b(), a3.c(), a3.d());
    }

    public final com.monmmo.client.z.l.a h(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("back.glyph.size", 12.0f) * f;
        float f3 = df2.a("back.glyph.left", 4.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a() + f3, a2.b() + (a2.d() - f2) / 2.0f, f2, f2);
    }

    public final int a(com.monmmo.client.z.l.a a2, float f, df df2, float f2, float f3, int n) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        for (int j = 0; j < n; ++j) {
            com.monmmo.client.z.l.a a3 = this.b(a2, j, f, df2);
            if (!(f2 >= a3.a() && f2 <= a3.f() && f3 >= a3.b() && f3 <= a3.e())) continue;
            return j;
        }
        return -1;
    }

    public static int a(de de2, com.monmmo.client.z.l.a a2, float f, df df2, float f2, float f3, int n, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            n = 4;
        }
        return de2.a(a2, f, df2, f2, f3, n);
    }

    public final com.monmmo.client.z.l.a i(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("move.typePill.width", 50.0f) * f;
        float f3 = df2.a("move.typePill.height", 14.0f) * f;
        float f4 = df2.a("move.typePill.right", 5.0f) * f;
        float f5 = df2.a("move.typePill.top", 6.0f) * f;
        return new com.monmmo.client.z.l.a(a2.f() - f4 - f2, a2.e() - f5 - f3, f2, f3);
    }

    public final com.monmmo.client.z.l.a j(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("eff.width", 104.0f) * f;
        float f3 = df2.a("eff.height", 18.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a() + df2.a("eff.left", 10.0f) * f, a2.b() + df2.a("eff.bottom", 5.0f) * f, f2, f3);
    }

    public final com.monmmo.client.z.l.a k(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = RangesKt.coerceAtMost(df2.a("box.housing", 10.0f) * f, a2.d());
        return new com.monmmo.client.z.l.a(a2.a(), a2.e() - f2, a2.c(), f2);
    }

    public final com.monmmo.client.z.l.a l(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a3 = this.k(a2, f, df2);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), RangesKt.coerceAtLeast(a3.b() - a2.b(), 0.0f));
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f, df df2, float f2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f3 = df2.a("bar.hp.height", 6.0f) * f;
        float f4 = df2.a("box.railTop", 2.0f) * f;
        float f5 = df2.a("box.endSlant", 8.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a() + f2, a2.e() - f4 - f3, RangesKt.coerceAtLeast(a2.c() - f2 - f5, 1.0f), f3);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, float f, df df2, float f2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f3 = df2.a("box.labelGap", 1.0f) * f;
        float f4 = df2.a("box.labelBand", 14.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a() + f2, a2.e() + f3, RangesKt.coerceAtLeast(a2.c() - f2, 1.0f), f4);
    }

    public final a a(com.monmmo.client.z.l.a a2, float f, float f2, float f3) {
        Intrinsics.checkNotNullParameter(a2, "");
        float f4 = RangesKt.coerceAtLeast(a2.c() - f2 - f3, 0.0f);
        float f5 = Math.min(f, f4);
        float f6 = Math.max(a2.a(), a2.a() + (a2.c() - (f5 + f2 + f3)) / 2.0f);
        return new a(f6, f6 + f5, f6 + f5 + f2, f4);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, df df2, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a3 = this.c(a2, f, df2, f2);
        float f5 = RangesKt.coerceAtMost(f3 + f4, a3.d());
        float f6 = RangesKt.coerceAtMost(f3, a3.d());
        float f7 = a3.b() + (a3.d() - f5) / 2.0f;
        return new com.monmmo.client.z.l.a(a3.a(), f7 + (f5 - f6), a3.c(), f6);
    }

    public static com.monmmo.client.z.l.a a(de de2, com.monmmo.client.z.l.a a2, float f, df df2, float f2, float f3, float f4, int n, Object object) {
        if ((n & 0x20) != 0) {
            f4 = 0.0f;
        }
        return de2.a(a2, f, df2, f2, f3, f4);
    }

    public final float a(float f, df df2, boolean bl) {
        Intrinsics.checkNotNullParameter(df2, "");
        return df2.a(bl ? "box.self.inset" : "box.enemy.inset", bl ? 18.0f : 23.0f) * f;
    }

    public final com.monmmo.client.z.l.a m(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("bar.xp.height", 8.0f) * f;
        float f3 = df2.a("box.labelGap", 1.0f) * f;
        float f4 = df2.a("bar.xp.fillX", 0.7f);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b() - f3 - f2, a2.c() * RangesKt.coerceIn(f4, 0.1f, 1.0f), f2);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        float f2;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f3 = df2.a("box.enemy.width", 306.0f) * f;
        float f4 = df2.a("box.enemy.height", 20.0f) * f;
        float f5 = (df2.a("box.labelBand", 14.0f) + df2.a("box.labelGap", 1.0f)) * f;
        float f6 = f2 = bl ? this.n(a2, f, df2) - df2.a("header.clear", 6.0f) * f : a2.e() - 10.0f * f;
        if (de.dg(df2)) {
            float f7 = df2.a("darkglass.plate.padX", 9.0f) * f;
            float f8 = df2.a("darkglass.plate.padY", 5.0f) * f;
            return new com.monmmo.client.z.l.a(a2.a() + df2.a("box.enemy.left", 0.0f) * f + f7, f2 - f8 - f5 - f4, f3, f4);
        }
        return new com.monmmo.client.z.l.a(a2.a() + df2.a("box.enemy.left", 0.0f) * f, f2 - f5 - f4, f3, f4);
    }

    public final float n(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a3 = this.o(a2, f, df2);
        return Math.min(a3.b(), this.g(a3, f, df2, false).b());
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        String string = bl ? "box.selfSlim" : "box.self";
        float f2 = df2.a(string + ".width", 298.0f) * f;
        float f3 = df2.a(string + ".height", bl ? 20.0f : 33.0f) * f;
        float f4 = df2.a("panel.height", 115.0f) * f;
        if (de.dg(df2)) {
            float f5 = df2.a("darkglass.plate.padX", 9.0f) * f;
            float f6 = df2.a("darkglass.plate.padY", 5.0f) * f;
            float f7 = bl ? 0.0f : (df2.a("bar.xp.height", 5.0f) + df2.a("box.labelGap", 2.0f) + 2.0f) * f;
            return new com.monmmo.client.z.l.a(a2.f() - f2 - f5 - 10.0f * f, a2.b() + f4 + f7 + f6 + 8.0f * f, f2, f3);
        }
        return new com.monmmo.client.z.l.a(a2.f() - f2, a2.b() + f4 + 10.0f * f, f2, f3);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n, float f, df df2, boolean bl) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        if (n <= 0) {
            return a2;
        }
        float f2 = (df2.a("box.labelBand", 14.0f) + df2.a("box.labelGap", 1.0f)) * f;
        float f3 = bl ? (df2.a("bar.xp.height", 8.0f) + df2.a("box.labelGap", 1.0f)) * f : 0.0f;
        float f4 = bl ? df2.a("box.doublesGap", 2.0f) * f : 10.0f * f;
        float f5 = (a2.d() + f2 + f3 + f4) * (float)n;
        return new com.monmmo.client.z.l.a(a2.a(), bl ? a2.b() + f5 : a2.b() - f5, a2.c(), a2.d());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, df df2, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.f() - f5 - 12.0f * f, f2 + 8.0f * f, f5, f6);
        if (Float.isNaN(f3)) {
            return a3;
        }
        float f7 = Math.max(f2 + 8.0f * f, f3 + 6.0f * f);
        if (f7 + f6 <= this.o(a2, f, df2).b() - 4.0f * f) {
            return new com.monmmo.client.z.l.a(a3.a(), f7, f5, f6);
        }
        float f8 = (df2.a("box.status.width", 26.0f) + 3.0f) * f;
        return new com.monmmo.client.z.l.a(Math.max(a2.a(), f4 - f8 - f5 - 8.0f * f), f2 + 8.0f * f, f5, f6);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        float f2;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f3 = df2.a("party.ball", 11.0f) * f;
        float f4 = df2.a("party.gap", 2.0f) * f;
        float f5 = 6.0f * f3 + 5.0f * f4;
        float f6 = f2 = bl ? a2.b() - f4 - f3 : a2.e() + f4;
        if (de.dg(df2)) {
            float f7 = df2.a("darkglass.plate.padX", 9.0f) * f;
            float f8 = df2.a("darkglass.plate.padY", 5.0f) * f;
            float f9 = (df2.a("box.labelGap", 2.0f) + df2.a("box.labelBand", 15.0f)) * f + f8 + 3.0f * f;
            float f10 = bl ? 0.0f : 0.0f;
            return bl ? new com.monmmo.client.z.l.a(a2.a() - f7, a2.b() - f8 - 3.0f * f - f3 - f10, f5, f3) : new com.monmmo.client.z.l.a(a2.f() + f7 - f5, a2.e() + f9, f5, f3);
        }
        return new com.monmmo.client.z.l.a(a2.a(), f2, f5, f3);
    }

    public final float a(float f) {
        return Math.max(1.0f, (float)Math.rint(f));
    }

    public final com.monmmo.client.z.l.a e(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        float f2;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f3 = 16.0f * f;
        float f4 = df2.a("party.gap", 2.0f) * f;
        float f5 = 6.0f * f3;
        float f6 = f2 = bl ? a2.b() - f4 - f3 : a2.e() + f4;
        if (de.dg(df2)) {
            float f7 = f3 / 16.0f;
            float f8 = df2.a("darkglass.plate.padX", 9.0f) * f7;
            float f9 = df2.a("darkglass.plate.padY", 5.0f) * f7;
            float f10 = (df2.a("box.labelGap", 2.0f) + df2.a("box.labelBand", 15.0f)) * f7 + f9 + 2.0f * f7;
            return bl ? new com.monmmo.client.z.l.a(a2.a() - f8, a2.b() - f9 - 2.0f * f7 - f3, f5, f3) : new com.monmmo.client.z.l.a(a2.f() + f8 - f5, a2.e() + f10, f5, f3);
        }
        return new com.monmmo.client.z.l.a(a2.a(), f2, f5, f3);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n, float f) {
        Intrinsics.checkNotNullParameter(a2, "");
        return new com.monmmo.client.z.l.a(a2.a() + (float)n * 16.0f * f, a2.b(), 16.0f * f, 16.0f * f);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, int n, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("party.ball", 11.0f) * f;
        float f3 = df2.a("party.gap", 2.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a() + (float)n * (f2 + f3), a2.b(), f2, f2);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n, float f, df df2, boolean bl, float f2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f3 = df2.a("chip.size", 18.0f) * f;
        float f4 = df2.a("chip.width", 18.0f) * f;
        float f5 = 3.0f * f;
        int n2 = n % 2;
        int n3 = n / 2;
        float f6 = bl ? a2.a() - f2 - (float)(n2 + 1) * (f4 + f5) : a2.f() + f2 + f5 + (float)n2 * (f4 + f5);
        float f7 = bl ? a2.b() + (float)n3 * (f3 + f5) : a2.e() - f3 - (float)n3 * (f3 + f5);
        return new com.monmmo.client.z.l.a(f6, f7, f4, f3);
    }

    public final float a(com.monmmo.client.z.l.a a2, float f) {
        com.monmmo.client.z.l.a a3 = a2;
        return a3 == null ? 0.0f : a3.c() + 3.0f * f;
    }

    public final com.monmmo.client.z.l.a f(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("box.status.width", 26.0f) * f;
        float f3 = df2.a("box.status.height", 11.0f) * f;
        return new com.monmmo.client.z.l.a(bl ? a2.a() - f2 - 3.0f * f : a2.f() + 3.0f * f, a2.e() - f3 - 2.0f * f, f2, f3);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter(a2, "");
        float f2 = 11.0f * f;
        return new com.monmmo.client.z.l.a(a2.f() + 3.0f * f, a2.e() - f2 - 2.0f * f, f2, f2);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl, boolean bl2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("banner.width", 272.0f) * f;
        float f3 = df2.a("banner.height", 18.0f) * f;
        float f4 = df2.a("panel.height", 115.0f) * f;
        float f5 = this.b(a2, f, df2, false).e() - this.b(a2, f, df2, bl2).e();
        return bl ? new com.monmmo.client.z.l.a(a2.f() - 10.0f * f - f2, a2.b() + f4 + 64.0f * f, f2, f3) : new com.monmmo.client.z.l.a(a2.a() + 10.0f * f, a2.e() - 64.0f * f - f3 - f5, f2, f3);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl, boolean bl2, int n) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a3 = this.a(a2, f, df2, bl, bl2);
        float f2 = df2.a("popup.width", 236.0f) * f;
        float f3 = df2.a("popup.height", 42.0f) * f;
        com.monmmo.client.z.l.a a4 = bl ? this.c(a2, f, df2, false) : this.b(a2, f, df2, bl2);
        float f4 = this.a(a4, n - 1, f, df2, bl).b() - a4.b();
        return bl ? new com.monmmo.client.z.l.a(a2.f() - f2, a3.b() + f4, f2, f3) : new com.monmmo.client.z.l.a(a2.a(), a3.e() - f3 + f4, f2, f3);
    }

    public final com.monmmo.client.z.l.a o(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("header.height", 40.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a(), a2.e() - f2, a2.c(), f2);
    }

    public final com.monmmo.client.z.l.a g(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("header.sprite", 48.0f) * f;
        float f3 = Math.min(a2.b() + (a2.d() - f2) / 2.0f, a2.e() - f2);
        return bl ? new com.monmmo.client.z.l.a(a2.f() - 12.0f * f - f2, f3, f2, f2) : new com.monmmo.client.z.l.a(a2.a() + 12.0f * f, f3, f2, f2);
    }

    public final com.monmmo.client.z.l.a p(com.monmmo.client.z.l.a a2, float f, df df2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        float f2 = df2.a("header.vsSlot", 48.0f) * f;
        return new com.monmmo.client.z.l.a(a2.a() + (a2.c() - f2) / 2.0f, a2.b(), f2, a2.d());
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl, boolean bl2) {
        com.monmmo.client.z.l.a a3;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(df2, "");
        com.monmmo.client.z.l.a a4 = this.p(a2, f, df2);
        if (bl) {
            float f2 = bl2 ? this.g(a2, f, df2, true).a() - 6.0f * f : a2.f() - 12.0f * f;
            a3 = new com.monmmo.client.z.l.a(a4.f(), a2.b(), RangesKt.coerceAtLeast(f2 - a4.f(), 0.0f), a2.d());
        } else {
            float f3 = bl2 ? this.g(a2, f, df2, false).f() + 6.0f * f : a2.a() + 12.0f * f;
            a3 = new com.monmmo.client.z.l.a(f3, a2.b(), RangesKt.coerceAtLeast(a4.a() - f3, 0.0f), a2.d());
        }
        return a3;
    }

    public final int a(int n, int n2, int n3, int n4, int n5, int n6) {
        int n7 = RangesKt.coerceAtLeast(n4, 1);
        int n8 = RangesKt.coerceAtLeast((n5 + n7 - 1) / n7, 1);
        int n9 = 0;
        n9 = n % n7;
        int n10 = 0;
        n10 = n / n7;
        int n11 = n7 * n8;
        int n12 = 0;
        while (n12 < n11) {
            int n13 = n12++;
            boolean bl = false;
            n9 = Math.floorMod(n9 + n2, n7);
            int n14 = (n10 = Math.floorMod(n10 + n3, n8)) * n7 + n9;
            if (n14 >= n6) continue;
            return n14;
        }
        return n;
    }

    static boolean dg(df df2) {
        return df2.a("darkglass.enabled", 0.0f) > 0.0f;
    }

    public final com.monmmo.client.z.l.a dgDock(com.monmmo.client.z.l.a a2, float f, df df2) {
        return this.dgDock(a2, f, df2, false);
    }

    public final com.monmmo.client.z.l.a dgDock(com.monmmo.client.z.l.a a2, float f, df df2, boolean bl) {
        com.monmmo.client.z.l.a a3 = this.b(a2, 1, f, df2);
        com.monmmo.client.z.l.a a4 = this.b(a2, 3, f, df2);
        float f2 = a3.f() + df2.a("tooltip.dock.gap", 10.0f) * f;
        float f3 = bl ? this.dgMega(a2, f, df2).a() - df2.a("mega.dock.gap", 8.0f) * f : a2.f() - df2.a("tooltip.dock.right", 84.0f) * f;
        return new com.monmmo.client.z.l.a(f2, a4.b(), RangesKt.coerceAtLeast(f3 - f2, 0.0f), a3.e() - a4.b());
    }

    public static final class a {
        private final float a;
        private final float b;
        private final float c;
        private final float d;

        public a(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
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

        public String toString() {
            return "NameLine(nameX=" + this.a + ", markX=" + this.b + ", levelX=" + this.c + ", nameRoom=" + this.d + ")";
        }

        public int hashCode() {
            int n = Float.hashCode(this.a);
            n = n * 31 + Float.hashCode(this.b);
            n = n * 31 + Float.hashCode(this.c);
            n = n * 31 + Float.hashCode(this.d);
            return n;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            if (Float.compare(this.a, a2.a) != 0) {
                return false;
            }
            if (Float.compare(this.b, a2.b) != 0) {
                return false;
            }
            if (Float.compare(this.c, a2.c) != 0) {
                return false;
            }
            return Float.compare(this.d, a2.d) == 0;
        }
    }
}

