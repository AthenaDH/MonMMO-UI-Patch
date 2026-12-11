/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.jvm.internal.Intrinsics
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.cd;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.a;
import kotlin.jvm.internal.Intrinsics;

public final class ab {
    public static final ab a = new ab();
    private static final Color b = new Color(0.95f, 0.96f, 0.99f, 1.0f);
    private static final Color c = new Color(0.66f, 0.71f, 0.82f, 1.0f);

    private ab() {
    }

    public final Color a() {
        return b;
    }

    public final Color b() {
        return c;
    }

    private final Color a(aw aw2, float f2) {
        return aw2.a(0.475f, 0.498f, 0.627f, f2);
    }

    public final a a(l l2, aw aw2, a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        a a3 = new a(a2.a(), a2.e() - f2, a2.c(), f2);
        l2.a(aw2.a(0.065f, 0.082f, 0.165f, 0.72f), a3.a(), a3.b(), a3.c(), a3.d(), 8.0f);
        l2.b(aw2.a(0.475f, 0.498f, 0.627f, 0.42f), a3.a() + 4.0f, a3.b(), Math.max(a3.c() - 8.0f, 0.0f), 1.0f);
        return a3;
    }

    public final void a(l l2, aw aw2, a a2, boolean bl2, boolean bl3, float f2, Color color, float f3, float f4) {
        float f5;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        float f6 = f5 = bl2 ? a2.d() : a2.d() * f3 / f4;
        float padX = Math.min(2.0f, a2.c() * 0.06f);
        float px = a2.a() + padX;
        float pw = Math.max(a2.c() - padX * 2.0f, 1.0f);
        float py = a2.b() + 1.0f;
        float ph = Math.max(f5 - 2.0f, 1.0f);
        Color fill = bl2 ? aw2.a(0.235f, 0.188f, 0.408f, 0.90f) : (bl3 ? aw2.a(0.155f, 0.185f, 0.340f, 0.78f) : aw2.a(0.082f, 0.098f, 0.188f, 0.58f));
        Color border = bl2 ? aw2.a(color.r, color.g, color.b, 0.80f) : (bl3 ? aw2.a(0.741f, 0.604f, 1.0f, 0.50f) : aw2.a(0.475f, 0.498f, 0.627f, 0.32f));
        l2.a(fill, border, px, py, pw, ph, 6.0f, bl2 ? 1.25f : 1.0f);
        if (bl2 && pw > 8.0f) {
            float barW = Math.max(pw - 8.0f, 2.0f);
            float barH = Math.max(2.0f * f2, 2.0f);
            l2.a(color, px + 4.0f, py + ph - barH, barW, barH, barH * 0.5f);
        }
    }

    public final void a(l l2, aw aw2, a a2, boolean bl2, boolean bl3, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Color fill = bl2 ? aw2.a(0.220f, 0.180f, 0.388f, 0.88f) : (bl3 ? aw2.a(0.155f, 0.185f, 0.340f, 0.78f) : aw2.a(0.082f, 0.098f, 0.188f, 0.72f));
        Color border = bl2 ? aw2.a(color.r, color.g, color.b, 0.95f) : (bl3 ? aw2.a(0.741f, 0.604f, 1.0f, 0.68f) : aw2.a(0.475f, 0.498f, 0.627f, 0.42f));
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), 7.0f, bl2 ? 1.5f : 1.0f);
    }

    public final void b(l l2, aw aw2, a a2, boolean bl2, boolean bl3, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Color fill = aw2.a(0.055f, 0.071f, 0.137f, bl3 && !bl2 ? 0.94f : 0.88f);
        Color border = bl2 ? color : (bl3 ? aw2.a(0.741f, 0.604f, 1.0f, 0.78f) : aw2.a(0.475f, 0.498f, 0.627f, 0.55f));
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), 7.0f, bl2 ? 1.5f : 1.0f);
    }

    public final void c(l l2, aw aw2, a a2, boolean bl2, boolean bl3, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Color fill = bl2 ? aw2.a(0.235f, 0.188f, 0.408f, 0.88f) : (bl3 ? aw2.a(0.155f, 0.185f, 0.340f, 0.76f) : aw2.a(0.082f, 0.098f, 0.188f, 0.58f));
        Color border = bl2 ? aw2.a(color.r, color.g, color.b, 0.88f) : (bl3 ? aw2.a(0.741f, 0.604f, 1.0f, 0.55f) : aw2.a(0.475f, 0.498f, 0.627f, 0.38f));
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), 6.0f, bl2 ? 1.25f : 1.0f);
        if (bl2 && a2.c() > 8.0f) {
            l2.a(color, a2.a() + 4.0f, a2.b() + 1.0f, Math.max(a2.c() - 8.0f, 2.0f), 2.0f, 1.0f);
        }
    }

    public final void a(l l2, aw aw2, a a2, String string, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        float f3 = a2.b() + (a2.d() + l2.b(f2)) / 2.0f;
        cd.a.a(l2, aw2.a(0.84f, 0.82f, 0.96f, 0.95f), string, a2.a() + 2.0f, f3, f2);
        float f4 = a2.a() + 2.0f + l2.a(string, f2) + 8.0f;
        if (a2.f() - f4 > 2.0f) {
            l2.a(aw2.a(0.56f, 0.48f, 0.88f, 0.38f), f4, a2.b() + a2.d() / 2.0f, a2.f() - f4, 1.0f, 0.5f);
        }
    }

    public final void a(l l2, aw aw2, a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.a(aw2.a(0.086f, 0.104f, 0.196f, 0.72f), aw2.a(0.475f, 0.498f, 0.627f, 0.34f), a2.a(), a2.b(), a2.c(), a2.d(), 7.0f, 1.0f);
    }

    public final void b(l l2, aw aw2, a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        l2.a(aw2.a(0.0f, 0.0f, 0.0f, 0.36f), a2.a() + 2.0f, a2.b() - 2.0f, a2.c(), a2.d(), 8.0f);
        l2.a(aw2.a(0.078f, 0.094f, 0.176f, 0.94f), aw2.a(0.475f, 0.498f, 0.627f, 0.75f), a2.a(), a2.b(), a2.c(), a2.d(), 8.0f, 1.15f);
        if (a2.c() > 14.0f) {
            l2.a(aw2.a(0.741f, 0.604f, 1.0f, 0.28f), a2.a() + 7.0f, a2.e() - 2.0f, a2.c() - 14.0f, 1.0f, 0.5f);
        }
    }

    public final void a(l l2, aw aw2, a a2, boolean bl2, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (!bl2) {
            return;
        }
        l2.a(aw2.a(0.240f, 0.188f, 0.415f, 0.84f), aw2.a(color.r, color.g, color.b, 0.85f), a2.a(), a2.b(), a2.c(), a2.d(), 7.0f, 1.25f);
        if (a2.d() > 8.0f) {
            l2.a(color, a2.a() + 2.0f, a2.b() + 4.0f, 3.0f, Math.max(a2.d() - 8.0f, 2.0f), 1.5f);
        }
    }

    public final void c(l l2, aw aw2, a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        this.b(l2, aw2, a2);
    }
}

