/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.b;

import com.monmmo.client.z.b.ah;
import com.monmmo.client.z.b.ai;
import com.monmmo.client.z.b.ak;
import com.monmmo.client.z.b.an;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class al
extends ah {
    private final String a;
    private final ak c;
    private final Function0 d;
    private final float e;
    private final float f;
    private final Function1 g;
    private final float h;
    private boolean i;
    private float j;
    private float k;
    private boolean l;

    public al(String string, ak ak2, Function0 function0, float f2, float f3, Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)((Object)ak2), (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.a = string;
        this.c = ak2;
        this.d = function0;
        this.e = f2;
        this.f = f3;
        this.g = function1;
        this.h = com.monmmo.client.z.g.HudLayout.isInstantBattleText() || this.c == ak.c ? 0.0f : an.a.a(this.a.length(), this.e) + (an.a.a() ? 0.0f : this.f);
        this.j = this.b();
    }

    @Override
    public ai a() {
        return ai.a;
    }

    @Override
    public boolean a_() {
        return this.c == ak.b;
    }

    @Override
    public float b() {
        return this.h;
    }

    @Override
    public void c() {
        this.j = this.b();
        this.k = 0.0f;
        if (!this.l) {
            this.l = true;
            this.d.invoke();
        }
        this.g.invoke((Object)Float.valueOf(com.monmmo.client.z.g.HudLayout.isInstantBattleText() ? 0.0f : (this.b() <= 0.0f ? (float)this.a.length() : 0.0f)));
    }

    @Override
    public Float d() {
        return Float.valueOf(this.j);
    }

    @Override
    public boolean e() {
        return this.j <= 0.0f;
    }

    @Override
    public void a(float f2) {
        if (com.monmmo.client.z.g.HudLayout.isInstantBattleText()) {
            this.j = 0.0f;
            this.g.invoke((Object)Float.valueOf(0.0f));
            return;
        }
        if (this.j <= 0.0f) {
            return;
        }
        this.j = RangesKt.coerceAtLeast((float)(this.j - f2), (float)0.0f);
        this.k += f2;
        this.g.invoke((Object)Float.valueOf(this.i ? (float)this.a.length() : an.a.a(this.a.length(), this.j, this.b())));
    }

    public final void i() {
        if (!this.l) {
            this.l = true;
            this.d.invoke();
        }
        boolean bl2 = this.i || an.a.a(this.a.length(), this.j, this.b()) >= (float)this.a.length();
        this.i = true;
        this.g.invoke((Object)Float.valueOf(this.a.length()));
        float f2 = !bl2 && this.f > 0.0f && !an.a.a() ? this.f : 0.0f;
        this.j = Math.min(this.j, Math.max(RangesKt.coerceAtLeast((float)(this.e - this.k), (float)0.0f), f2));
    }

    public final boolean k() {
        return this.i && this.j > 0.0f && this.f > 0.0f;
    }

    @Override
    public void f() {
        if (!this.l) {
            this.l = true;
            this.d.invoke();
        }
        this.j = 0.0f;
        this.g.invoke((Object)Float.valueOf(this.a.length()));
    }

    public String toString() {
        return "text(" + this.a.length() + " chars, " + this.c + ")";
    }
}

