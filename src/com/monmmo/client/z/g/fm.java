/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class fm {
    public static final fm a = new fm();

    private fm() {
    }

    public final a a(a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = Math.min(48.0f, Math.min(a2.c(), a2.d()));
        return new a(a2.f() - f2, a2.e() - f2, f2, f2);
    }

    public final a b(a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        a a3 = this.a(a2);
        float f2 = RangesKt.coerceAtLeast((float)Math.min(30.0f, Math.min(a3.c() - 7.0f, a3.d() - 7.0f)), (float)1.0f);
        return new a(a3.f() - 7.0f - f2, a3.e() - 7.0f - f2, f2, f2);
    }

    public final a a(a a2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return bl2 ? this.a(a2) : this.b(a2);
    }

    public final float a(float f2, boolean bl2) {
        return RangesKt.coerceAtLeast((float)((bl2 ? 48.0f : 37.0f) - f2), (float)0.0f);
    }

    public final void a(l l2, a a2, Color color, Color color2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        this.b(l2, this.b(a2), color, color2, f2);
    }

    public final void b(l l2, a a2, Color color, Color color2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        l2.a(new Color(0.165f, 0.188f, 0.290f, 0.88f), new Color(0.475f, 0.498f, 0.627f, 0.75f), a2.a(), a2.b(), a2.c(), a2.d(), 8.0f, 1.1f);
        l2.c(color2, "X", a2.a() + a2.c() / 2.0f, dj.a.a(l2, a2, f2), f2);
    }
}

