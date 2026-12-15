/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.b;

import com.monmmo.client.z.b.cy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class cx {
    public static final cx a = new cx();

    private cx() {
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f4 = cy2.a("panel.height", 115.0f) * f2 * RangesKt.coerceIn((float)f3, (float)0.0f, (float)1.0f);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), f4);
    }

    public static /* synthetic */ com.monmmo.client.z.l.a a(cx cx2, com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3, int n2, Object object) {
        if ((n2 & 8) != 0) {
            f3 = 1.0f;
        }
        return cx2.a(a2, f2, cy2, f3);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("message.insetLeft", 17.0f) * f2;
        float f4 = cy2.a("message.insetTop", 17.0f) * f2;
        float f5 = cy2.a("message.insetRight", 7.0f) * f2;
        float f6 = cy2.a("message.insetBottom", 7.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a() + f3, a2.b() + f6, RangesKt.coerceAtLeast((float)(a2.c() - f3 - f5), (float)1.0f), RangesKt.coerceAtLeast((float)(a2.d() - f4 - f6), (float)1.0f));
    }

    public final float a(float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = RangesKt.coerceAtLeast((float)cy2.a("action.columns", 3.0f), (float)1.0f);
        float f4 = cy2.a("action.button.width", 209.0f) * f2;
        float f5 = cy2.a("action.gap", 5.0f) * f2;
        return f3 * f4 + (f3 + 1.0f) * f5;
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = this.a(f2, cy2);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b(), f3, a2.d());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        int n3 = RangesKt.coerceAtLeast((int)cy2.a("action.columns", 3), (int)1);
        float f3 = cy2.a("action.button.width", 209.0f) * f2;
        float f4 = cy2.a("action.button.height", 52.0f) * f2;
        float f5 = cy2.a("action.gap", 5.0f) * f2;
        int n4 = n2 % n3;
        int n5 = n2 / n3;
        if (cx.dg(cy2)) {
            // Dark Glass: the prompt owns a left column, the grid starts after its divider.
            float x0 = a2.a() + (cy2.a("darkglass.panel.inset", 6.0f) + cy2.a("action.promptWidth", 150.0f) + 14.0f) * f2;
            float top = a2.e() - cy2.a("action.marginTop", 14.0f) * f2;
            return new com.monmmo.client.z.l.a(x0 + (float)n4 * (f3 + f5), top - (float)(n5 + 1) * f4 - (float)n5 * f5, f3, f4);
        }
        return new com.monmmo.client.z.l.a(a2.a() + f5 + (float)n4 * (f3 + f5), a2.e() - f5 - (float)(n5 + 1) * f4 - (float)n5 * f5, f3, f4);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, int n2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("move.minWidth", 210.0f) * f2;
        float f4 = cy2.a("move.minHeight", 44.0f) * f2;
        float f5 = cy2.a("move.gapX", 10.0f) * f2;
        float f6 = cy2.a("move.gapY", 6.0f) * f2;
        float f7 = cy2.a("move.marginLeft", 10.0f) * f2;
        float f8 = cy2.a("move.marginTop", 9.0f) * f2;
        int n3 = n2 % 2;
        int n4 = n2 / 2;
        return new com.monmmo.client.z.l.a(a2.a() + f7 + (float)n3 * (f3 + f5), a2.e() - f8 - (float)(n4 + 1) * f4 - (float)n4 * f6, f3, f4);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("back.width", 96.0f) * f2;
        float f4 = cy2.a("back.height", 26.0f) * f2;
        float f5 = cy2.a("back.marginRight", 8.0f) * f2;
        float f6 = cy2.a("back.marginBottom", 9.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.f() - f5 - f3, a2.b() + f6, f3, f4);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        com.monmmo.client.z.l.a a3 = this.c(a2, f2, cy2);
        if (cx.dg(cy2)) {
            return this.dgMega(a2, f2, cy2);
        }
        float f3 = cy2.a("mega.width", 96.0f) * f2;
        float f4 = cy2.a("mega.gap", 6.0f) * f2;
        return new com.monmmo.client.z.l.a(a3.a() - f4 - f3, a3.b(), f3, a3.d());
    }

    /** Dark Glass: the round animated Mega button, as tall as the move grid, just left of Back. */
    final com.monmmo.client.z.l.a dgMega(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        com.monmmo.client.z.l.a back = this.c(a2, f2, cy2);
        float top = this.b(a2, 0, f2, cy2).e();
        float bottom = this.b(a2, 2, f2, cy2).b();
        float h = RangesKt.coerceAtLeast((float)(top - bottom), (float)1.0f);
        float w = h * cy2.a("mega.aspect", 1.118f);
        float gap = cy2.a("mega.gap", 6.0f) * f2;
        return new com.monmmo.client.z.l.a(back.a() - gap - w, bottom, w, h);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        if (cx.dg(cy2)) {
            // Dark Glass: the Mega button is round, so Call sits on top of Back instead.
            com.monmmo.client.z.l.a back = this.c(a2, f2, cy2);
            return new com.monmmo.client.z.l.a(back.a(), back.e() + cy2.a("mega.gap", 6.0f) * f2, back.c(), back.d());
        }
        com.monmmo.client.z.l.a a3 = this.d(a2, f2, cy2);
        if (!bl2) {
            return a3;
        }
        float f3 = cy2.a("mega.gap", 6.0f) * f2;
        return new com.monmmo.client.z.l.a(a3.a() - f3 - a3.c(), a3.b(), a3.c(), a3.d());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f2, cy cy2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f5 = cy2.a("tooltip.tailHeight", 5.0f) * f2;
        float f6 = cy2.a("tooltip.edge", 4.0f) * f2;
        float f7 = RangesKt.coerceAtMost((float)f3, (float)RangesKt.coerceAtLeast((float)(a3.c() - 2.0f * f6), (float)1.0f));
        float f8 = RangesKt.coerceAtMost((float)f4, (float)RangesKt.coerceAtLeast((float)(a3.d() - 2.0f * f6), (float)1.0f));
        float f9 = RangesKt.coerceIn((float)(a2.a() + a2.c() / 2.0f - f7 / 2.0f), (float)(a3.a() + f6), (float)RangesKt.coerceAtLeast((float)(a3.f() - f6 - f7), (float)(a3.a() + f6)));
        float f10 = RangesKt.coerceAtMost((float)(a2.e() + f5), (float)RangesKt.coerceAtLeast((float)(a3.e() - f6 - f8), (float)(a3.b() + f6)));
        return new com.monmmo.client.z.l.a(f9, f10, f7, f8);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, int n2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        com.monmmo.client.z.l.a a3 = this.b(a2, n2, f2, cy2);
        if (n2 < 2) {
            return a3;
        }
        com.monmmo.client.z.l.a a4 = this.b(a2, n2 % 2, f2, cy2);
        return new com.monmmo.client.z.l.a(a3.a(), a3.b(), a3.c(), a4.e() - a3.b());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("tooltip.tailWidth", 7.0f) * f2;
        float f4 = cy2.a("tooltip.tailHeight", 5.0f) * f2;
        float f5 = RangesKt.coerceIn((float)(a3.a() + a3.c() / 2.0f), (float)(a2.a() + f3), (float)RangesKt.coerceAtLeast((float)(a2.f() - f3), (float)(a2.a() + f3)));
        return new com.monmmo.client.z.l.a(f5 - f3 / 2.0f, a2.b() - f4, f3, f4);
    }

    public final com.monmmo.client.z.l.a e(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("tooltip.typePill.width", 100.0f) * f2;
        float f4 = cy2.a("tooltip.typePill.height", 22.0f) * f2;
        float f5 = cy2.a("tooltip.padX", 8.0f) * f2;
        float f6 = cy2.a("tooltip.padY", 8.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.f() - f5 - f3, a2.e() - f6 - f4, f3, f4);
    }

    public final com.monmmo.client.z.l.a f(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("back.glyph.size", 12.0f) * f2;
        float f4 = cy2.a("back.glyph.left", 4.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a() + f4, a2.b() + (a2.d() - f3) / 2.0f, f3, f3);
    }

    public final int a(com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3, float f4, int n2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        for (int i2 = 0; i2 < n2; ++i2) {
            com.monmmo.client.z.l.a a3 = this.b(a2, i2, f2, cy2);
            if (!(f3 >= a3.a()) || !(f3 <= a3.f()) || !(f4 >= a3.b()) || !(f4 <= a3.e())) continue;
            return i2;
        }
        return -1;
    }

    public static /* synthetic */ int a(cx cx2, com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3, float f4, int n2, int n3, Object object) {
        if ((n3 & 0x20) != 0) {
            n2 = 4;
        }
        return cx2.a(a2, f2, cy2, f3, f4, n2);
    }

    public final com.monmmo.client.z.l.a g(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("move.typePill.width", 50.0f) * f2;
        float f4 = cy2.a("move.typePill.height", 14.0f) * f2;
        float f5 = cy2.a("move.typePill.right", 5.0f) * f2;
        float f6 = cy2.a("move.typePill.top", 6.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.f() - f5 - f3, a2.e() - f6 - f4, f3, f4);
    }

    public final com.monmmo.client.z.l.a h(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("eff.width", 104.0f) * f2;
        float f4 = cy2.a("eff.height", 18.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a() + cy2.a("eff.left", 10.0f) * f2, a2.b() + cy2.a("eff.bottom", 5.0f) * f2, f3, f4);
    }

    public final com.monmmo.client.z.l.a i(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = RangesKt.coerceAtMost((float)(cy2.a("box.housing", 10.0f) * f2), (float)a2.d());
        return new com.monmmo.client.z.l.a(a2.a(), a2.e() - f3, a2.c(), f3);
    }

    public final com.monmmo.client.z.l.a j(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        com.monmmo.client.z.l.a a3 = this.i(a2, f2, cy2);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), RangesKt.coerceAtLeast((float)(a3.b() - a2.b()), (float)0.0f));
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f4 = cy2.a("bar.hp.height", 6.0f) * f2;
        float f5 = cy2.a("box.railTop", 2.0f) * f2;
        float f6 = cy2.a("box.endSlant", 8.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a() + f3, a2.e() - f5 - f4, RangesKt.coerceAtLeast((float)(a2.c() - f3 - f6), (float)1.0f), f4);
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f4 = cy2.a("box.labelGap", 1.0f) * f2;
        float f5 = cy2.a("box.labelBand", 14.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a() + f3, a2.e() + f4, RangesKt.coerceAtLeast((float)(a2.c() - f3), (float)1.0f), f5);
    }

    public final a a(com.monmmo.client.z.l.a a2, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f5 = RangesKt.coerceAtLeast((float)(a2.c() - f3 - f4), (float)0.0f);
        float f6 = Math.min(f2, f5);
        float f7 = Math.max(a2.a(), a2.a() + (a2.c() - (f6 + f3 + f4)) / 2.0f);
        return new a(f7, f7 + f6, f7 + f6 + f3, f5);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        com.monmmo.client.z.l.a a3 = this.c(a2, f2, cy2, f3);
        float f6 = RangesKt.coerceAtMost((float)(f4 + f5), (float)a3.d());
        float f7 = RangesKt.coerceAtMost((float)f4, (float)a3.d());
        float f8 = a3.b() + (a3.d() - f6) / 2.0f;
        return new com.monmmo.client.z.l.a(a3.a(), f8 + (f6 - f7), a3.c(), f7);
    }

    public static /* synthetic */ com.monmmo.client.z.l.a a(cx cx2, com.monmmo.client.z.l.a a2, float f2, cy cy2, float f3, float f4, float f5, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            f5 = 0.0f;
        }
        return cx2.a(a2, f2, cy2, f3, f4, f5);
    }

    public final float a(float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        return cy2.a(bl2 ? "box.self.inset" : "box.enemy.inset", bl2 ? 18.0f : 23.0f) * f2;
    }

    public final com.monmmo.client.z.l.a k(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("bar.xp.height", 8.0f) * f2;
        float f4 = cy2.a("box.labelGap", 1.0f) * f2;
        float f5 = cy2.a("bar.xp.fillX", 0.7f);
        return new com.monmmo.client.z.l.a(a2.a(), a2.b() - f4 - f3, a2.c() * RangesKt.coerceIn((float)f5, (float)0.1f, (float)1.0f), f3);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("box.enemy.width", 306.0f) * f2;
        float f4 = cy2.a("box.enemy.height", 20.0f) * f2;
        float f5 = (cy2.a("box.labelBand", 14.0f) + cy2.a("box.labelGap", 1.0f)) * f2;
        float f6 = bl2 ? this.l(a2, f2, cy2) - cy2.a("header.clear", 6.0f) * f2 : a2.e() - 10.0f * f2;
        if (cx.dg(cy2)) {
            float padX = cy2.a("darkglass.plate.padX", 9.0f) * f2;
            float padY = cy2.a("darkglass.plate.padY", 5.0f) * f2;
            return new com.monmmo.client.z.l.a(a2.a() + cy2.a("box.enemy.left", 0.0f) * f2 + padX, f6 - padY - f5 - f4, f3, f4);
        }
        return new com.monmmo.client.z.l.a(a2.a() + cy2.a("box.enemy.left", 0.0f) * f2, f6 - f5 - f4, f3, f4);
    }

    public final float l(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        com.monmmo.client.z.l.a a3 = this.m(a2, f2, cy2);
        return Math.min(a3.b(), this.g(a3, f2, cy2, false).b());
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        String string = bl2 ? "box.selfSlim" : "box.self";
        float f3 = cy2.a(string + ".width", 298.0f) * f2;
        float f4 = cy2.a(string + ".height", bl2 ? 20.0f : 33.0f) * f2;
        float f5 = cy2.a("panel.height", 115.0f) * f2;
        if (cx.dg(cy2)) {
            float padX = cy2.a("darkglass.plate.padX", 9.0f) * f2;
            float padY = cy2.a("darkglass.plate.padY", 5.0f) * f2;
            float xpH = bl2 ? 0.0f : (cy2.a("bar.xp.height", 5.0f) + cy2.a("box.labelGap", 2.0f) + 2.0f) * f2;
            return new com.monmmo.client.z.l.a(a2.f() - f3 - padX - 10.0f * f2, a2.b() + f5 + xpH + padY + 8.0f * f2, f3, f4);
        }
        return new com.monmmo.client.z.l.a(a2.f() - f3, a2.b() + f5 + 10.0f * f2, f3, f4);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        if (n2 <= 0) {
            return a2;
        }
        float f3 = (cy2.a("box.labelBand", 14.0f) + cy2.a("box.labelGap", 1.0f)) * f2;
        float f4 = bl2 ? (cy2.a("bar.xp.height", 8.0f) + cy2.a("box.labelGap", 1.0f)) * f2 : 0.0f;
        float f5 = bl2 ? cy2.a("box.doublesGap", 2.0f) * f2 : 10.0f * f2;
        float f6 = (a2.d() + f3 + f4 + f5) * (float)n2;
        return new com.monmmo.client.z.l.a(a2.a(), bl2 ? a2.b() + f6 : a2.b() - f6, a2.c(), a2.d());
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("party.ball", 11.0f) * f2;
        float f4 = cy2.a("party.gap", 2.0f) * f2;
        float f5 = 6.0f * f3 + 5.0f * f4;
        float f6 = bl2 ? a2.b() - f4 - f3 : a2.e() + f4;
        if (cx.dg(cy2)) {
            float padX = cy2.a("darkglass.plate.padX", 9.0f) * f2;
            float padY = cy2.a("darkglass.plate.padY", 5.0f) * f2;
            float above = (cy2.a("box.labelGap", 2.0f) + cy2.a("box.labelBand", 15.0f)) * f2 + padY + 3.0f * f2;
            float below = bl2 ? 0.0f : 0.0f;
            return bl2 ? new com.monmmo.client.z.l.a(a2.a() - padX, a2.b() - padY - 3.0f * f2 - f3 - below, f5, f3) : new com.monmmo.client.z.l.a(a2.f() + padX - f5, a2.e() + above, f5, f3);
        }
        return new com.monmmo.client.z.l.a(a2.a(), f6, f5, f3);
    }

    public final float a(float f2) {
        return Math.max(1.0f, (float)Math.rint(f2));
    }

    public final com.monmmo.client.z.l.a e(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = 16.0f * f2;
        float f4 = cy2.a("party.gap", 2.0f) * f2;
        float f5 = 6.0f * f3;
        float f6 = bl2 ? a2.b() - f4 - f3 : a2.e() + f4;
        if (cx.dg(cy2)) {
            float s2 = f3 / 16.0f;
            float padX = cy2.a("darkglass.plate.padX", 9.0f) * s2;
            float padY = cy2.a("darkglass.plate.padY", 5.0f) * s2;
            float above = (cy2.a("box.labelGap", 2.0f) + cy2.a("box.labelBand", 15.0f)) * s2 + padY + 2.0f * s2;
            return bl2 ? new com.monmmo.client.z.l.a(a2.a() - padX, a2.b() - padY - 2.0f * s2 - f3, f5, f3) : new com.monmmo.client.z.l.a(a2.f() + padX - f5, a2.e() + above, f5, f3);
        }
        return new com.monmmo.client.z.l.a(a2.a(), f6, f5, f3);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new com.monmmo.client.z.l.a(a2.a() + (float)n2 * 16.0f * f2, a2.b(), 16.0f * f2, 16.0f * f2);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, int n2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("party.ball", 11.0f) * f2;
        float f4 = cy2.a("party.gap", 2.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a() + (float)n2 * (f3 + f4), a2.b(), f3, f3);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n2, float f2, cy cy2, boolean bl2, float f3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f4 = cy2.a("chip.size", 18.0f) * f2;
        float f5 = cy2.a("chip.width", 18.0f) * f2;
        float f6 = 3.0f * f2;
        int n3 = n2 % 2;
        int n4 = n2 / 2;
        float f7 = bl2 ? a2.a() - f3 - (float)(n3 + 1) * (f5 + f6) : a2.f() + f3 + f6 + (float)n3 * (f5 + f6);
        float f8 = bl2 ? a2.b() + (float)n4 * (f4 + f6) : a2.e() - f4 - (float)n4 * (f4 + f6);
        return new com.monmmo.client.z.l.a(f7, f8, f5, f4);
    }

    public final float a(com.monmmo.client.z.l.a a2, float f2) {
        com.monmmo.client.z.l.a a3 = a2;
        return a3 == null ? 0.0f : a3.c() + 3.0f * f2;
    }

    public final com.monmmo.client.z.l.a f(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("box.status.width", 26.0f) * f2;
        float f4 = cy2.a("box.status.height", 11.0f) * f2;
        return new com.monmmo.client.z.l.a(bl2 ? a2.a() - f3 - 3.0f * f2 : a2.f() + 3.0f * f2, a2.e() - f4 - 2.0f * f2, f3, f4);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f3 = 11.0f * f2;
        return new com.monmmo.client.z.l.a(a2.f() + 3.0f * f2, a2.e() - f3 - 2.0f * f2, f3, f3);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2, boolean bl3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("banner.width", 272.0f) * f2;
        float f4 = cy2.a("banner.height", 18.0f) * f2;
        float f5 = cy2.a("panel.height", 115.0f) * f2;
        float f6 = this.b(a2, f2, cy2, false).e() - this.b(a2, f2, cy2, bl3).e();
        return bl2 ? new com.monmmo.client.z.l.a(a2.f() - 10.0f * f2 - f3, a2.b() + f5 + 64.0f * f2, f3, f4) : new com.monmmo.client.z.l.a(a2.a() + 10.0f * f2, a2.e() - 64.0f * f2 - f4 - f6, f3, f4);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2, boolean bl3, int n2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        com.monmmo.client.z.l.a a3 = this.a(a2, f2, cy2, bl2, bl3);
        float f3 = cy2.a("popup.width", 236.0f) * f2;
        float f4 = cy2.a("popup.height", 42.0f) * f2;
        com.monmmo.client.z.l.a a4 = bl2 ? this.c(a2, f2, cy2, false) : this.b(a2, f2, cy2, bl3);
        float f5 = this.a(a4, n2 - 1, f2, cy2, bl2).b() - a4.b();
        return bl2 ? new com.monmmo.client.z.l.a(a2.f() - f3, a3.b() + f5, f3, f4) : new com.monmmo.client.z.l.a(a2.a(), a3.e() - f4 + f5, f3, f4);
    }

    public final com.monmmo.client.z.l.a m(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("header.height", 40.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a(), a2.e() - f3, a2.c(), f3);
    }

    public final com.monmmo.client.z.l.a g(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("header.sprite", 48.0f) * f2;
        float f4 = Math.min(a2.b() + (a2.d() - f3) / 2.0f, a2.e() - f3);
        return bl2 ? new com.monmmo.client.z.l.a(a2.f() - 12.0f * f2 - f3, f4, f3, f3) : new com.monmmo.client.z.l.a(a2.a() + 12.0f * f2, f4, f3, f3);
    }

    public final com.monmmo.client.z.l.a n(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        float f3 = cy2.a("header.vsSlot", 48.0f) * f2;
        return new com.monmmo.client.z.l.a(a2.a() + (a2.c() - f3) / 2.0f, a2.b(), f3, a2.d());
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean bl2, boolean bl3) {
        com.monmmo.client.z.l.a a3;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        com.monmmo.client.z.l.a a4 = this.n(a2, f2, cy2);
        if (bl2) {
            float f3 = bl3 ? this.g(a2, f2, cy2, true).a() - 6.0f * f2 : a2.f() - 12.0f * f2;
            a3 = new com.monmmo.client.z.l.a(a4.f(), a2.b(), RangesKt.coerceAtLeast((float)(f3 - a4.f()), (float)0.0f), a2.d());
        } else {
            float f4 = bl3 ? this.g(a2, f2, cy2, false).f() + 6.0f * f2 : a2.a() + 12.0f * f2;
            a3 = new com.monmmo.client.z.l.a(f4, a2.b(), RangesKt.coerceAtLeast((float)(a4.a() - f4), (float)0.0f), a2.d());
        }
        return a3;
    }

    public final int a(int n2, int n3, int n4, int n5, int n6, int n7) {
        int n8 = RangesKt.coerceAtLeast((int)n5, (int)1);
        int n9 = RangesKt.coerceAtLeast((int)((n6 + n8 - 1) / n8), (int)1);
        int n10 = 0;
        n10 = n2 % n8;
        int n11 = 0;
        n11 = n2 / n8;
        int n12 = n8 * n9;
        int n13 = 0;
        while (n13 < n12) {
            int n14 = n13++;
            boolean bl2 = false;
            n10 = Math.floorMod(n10 + n3, n8);
            int n15 = (n11 = Math.floorMod(n11 + n4, n9)) * n8 + n10;
            if (n15 >= n7) continue;
            return n15;
        }
        return n2;
    }

    static boolean dg(cy cy2) {
        return cy2.a("darkglass.enabled", 0.0f) > 0.0f;
    }

    /** Dark Glass: the move info panel, right of the 2x2 move grid and level with it. */
    public final com.monmmo.client.z.l.a o(com.monmmo.client.z.l.a a2, float f2, cy cy2) {
        return this.o(a2, f2, cy2, false);
    }

    /** As above; with mega set it stops short of the Mega button instead of the Back column. */
    public final com.monmmo.client.z.l.a o(com.monmmo.client.z.l.a a2, float f2, cy cy2, boolean mega) {
        com.monmmo.client.z.l.a top = this.b(a2, 1, f2, cy2);
        com.monmmo.client.z.l.a bottom = this.b(a2, 3, f2, cy2);
        float x0 = top.f() + cy2.a("tooltip.dock.gap", 10.0f) * f2;
        float x1 = mega
                ? this.dgMega(a2, f2, cy2).a() - cy2.a("mega.dock.gap", 8.0f) * f2
                : a2.f() - cy2.a("tooltip.dock.right", 84.0f) * f2;
        return new com.monmmo.client.z.l.a(x0, bottom.b(), RangesKt.coerceAtLeast((float)(x1 - x0), (float)0.0f), top.e() - bottom.b());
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

        public String toString() {
            return "NameLine(nameX=" + this.a + ", markX=" + this.b + ", levelX=" + this.c + ", nameRoom=" + this.d + ")";
        }

        public int hashCode() {
            int n2 = Float.hashCode(this.a);
            n2 = n2 * 31 + Float.hashCode(this.b);
            n2 = n2 * 31 + Float.hashCode(this.c);
            n2 = n2 * 31 + Float.hashCode(this.d);
            return n2;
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

