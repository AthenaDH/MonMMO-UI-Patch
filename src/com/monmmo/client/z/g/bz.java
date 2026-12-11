/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.cd;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.a;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class bz {
    public static final bz a = new bz();
    private static final Color b = cd.a.a(7138983);
    private static final Color c = cd.a.a(5428612);
    private static final Color d = cd.a.a(15975779);
    private static final Color e = cd.a.a(12751670);
    private static final Color f = cd.a.a(16351379);
    private static final Color g = cd.a.a(13192290);
    private static final Color h = cd.a.a(16351379);
    private static final Map i;

    private bz() {
    }

    public final Color a(float f) {
        return f > 0.5f ? b : (f > 0.2f ? d : bz.f);
    }

    private final Color a(Color color) {
        Color color2 = color;
        return Intrinsics.areEqual((Object)color2, (Object)b) ? c : (Intrinsics.areEqual((Object)color2, (Object)d) ? e : g);
    }

    public final void a(l l2, aw aw2, a a2, Float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (a2.c() <= 2.0f || a2.d() <= 2.0f) {
            return;
        }
        float radius = a2.d() / 2.0f;
        l2.a(aw2.a(0.165f, 0.188f, 0.290f, 0.92f), a2.a(), a2.b(), a2.c(), a2.d(), radius);
        if (f2 == null) {
            return;
        }
        float f4 = RangesKt.coerceIn((float)f2.floatValue(), (float)0.0f, (float)1.0f);
        if (f4 <= 0.0f) {
            return;
        }
        float fillW = Math.max(a2.d(), a2.c() * f4);
        Color color = this.a(f4);
        l2.a(color, a2.a(), a2.b(), Math.min(a2.c(), fillW), a2.d(), radius);
    }

    public final void a(l l2, aw aw2, a a2, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float radius = Math.min(12.0f, Math.min(a2.c(), a2.d()) * 0.25f);
        Color fill = bl4 ? aw2.a(0.243f, 0.192f, 0.408f, 0.92f)
            : (bl3 ? aw2.a(0.180f, 0.110f, 0.165f, 0.90f)
            : (bl2 ? aw2.a(0.243f, 0.192f, 0.408f, 0.92f)
            : (bl ? aw2.a(0.133f, 0.153f, 0.267f, 0.92f)
            : aw2.a(0.082f, 0.098f, 0.180f, 0.90f))));
        Color border = (bl2 || bl4) ? aw2.a(0.741f, 0.604f, 1.000f, 1.0f)
            : (bl3 ? aw2.a(0.976f, 0.502f, 0.576f, 0.90f)
            : (bl ? aw2.a(0.620f, 0.640f, 0.800f, 0.95f)
            : aw2.a(0.475f, 0.498f, 0.627f, 0.85f)));
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), radius, 1.3f);
    }

    public final float a(l l2, aw aw2, String string, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Color color = (Color)i.get(string);
        if (color == null) {
            color = cd.a.j();
        }
        Color color2 = color;
        float f6 = l2.a(string, f4) + 8.0f * f5;
        float f7 = l2.b(f4) + 6.0f * f5;
        l2.a(color2, aw2.a(1.0f, 1.0f, 1.0f, 0.25f), f2, f3 - f7, f6, f7, f7 / 2.0f, 1.0f);
        l2.a(cd.a.i(), string, f2 + 4.0f * f5, f3 - f7 + 3.0f * f5 + l2.b(f4), f4);
        return f6;
    }

    public final a a(l l2, aw aw2, a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Color fill = aw2.a(0.082f, 0.098f, 0.180f, 0.90f);
        Color border = aw2.a(0.475f, 0.498f, 0.627f, 0.85f);
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), 12.0f, 1.3f);
        a a4 = new a(a2.a() + 1.0f, a2.e() - f2 - 1.0f, a2.c() - 2.0f, f2);
        l2.a(aw2.a(0.475f, 0.498f, 0.627f, 0.25f), a4.a() + 8.0f, a4.b(), Math.max(0.0f, a4.c() - 16.0f), 1.0f);
        return a4;
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"PSN", (Object)cd.a.a(0xA040A0)), TuplesKt.to((Object)"TOX", (Object)cd.a.a(0x8A2A8A)), TuplesKt.to((Object)"PAR", (Object)cd.a.a(13148160)), TuplesKt.to((Object)"BRN", (Object)cd.a.a(14706736)), TuplesKt.to((Object)"FRZ", (Object)cd.a.a(5810376)), TuplesKt.to((Object)"SLP", (Object)cd.a.a(0x808080)), TuplesKt.to((Object)"FNT", (Object)cd.a.a(9929167))};
        i = MapsKt.mapOf((Pair[])pairArray);
    }
}
