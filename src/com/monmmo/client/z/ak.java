/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.monmmo.client.m.e;
import com.monmmo.client.m.f;
import com.monmmo.client.m.h;
import com.monmmo.client.m.i;
import com.monmmo.client.m.j;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.HudLayout;
import com.monmmo.client.z.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class ak {
    public static final a a = new a(null);
    private j b;
    private final bs _c;
    private Function1 d;
    private Function1 e;
    private Function1 f;
    private com.monmmo.client.m.c g;
    private boolean h;
    private List i;
    private f j;
    private i k;
    private boolean l;
    private List m;
    private List n;
    private boolean o;
    private Function1 p;
    private int q;
    private int r;
    private boolean s;
    private float t;
    private int u;
    private boolean v;
    private int w;
    private float x;
    private l y;
    private final Color z;
    private final Color A;
    private final ArrayList B;
    private float C;
    private com.monmmo.client.z.l.a D;
    private com.monmmo.client.z.l.a E;
    private com.monmmo.client.z.l.a F;
    private float G;
    private b H;
    private float I;
    private float J;
    private float K;
    private int L;
    private boolean M;
    private com.monmmo.client.z.l.a N;
    private final ArrayList O;
    private static final Color P = new Color(0.05f, 0.05f, 0.07f, 0.6f);
    private static final Color Q = new Color(0.04f, 0.04f, 0.07f, 0.95f);
    private static final List R;
    private static final Color S;
    private static final Color T;
    private static final Color U;
    private static final Color V;
    private static final Color W;
    private static final Color X;

    public ak(j j2, bs bs2) {
        Intrinsics.checkNotNullParameter((Object)j2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        this.b = j2;
        this._c = bs2;
        this.d = x -> ak.b(((Number)x).intValue());
        this.e = x -> ak.c(((Number)x).intValue());
        this.f = x -> ak.d(((Number)x).intValue());
        this.g = com.monmmo.client.m.c.b;
        this.i = CollectionsKt.emptyList();
        this.j = com.monmmo.client.m.f.b;
        this.m = CollectionsKt.emptyList();
        this.n = CollectionsKt.emptyList();
        this.p = x -> ak.b((i)x);
        this.r = 9;
        this.t = Float.NaN;
        this.w = -1;
        this.z = new Color(0.35f, 0.36f, 0.4f, 1.0f);
        this.A = new Color(0.0f, 0.0f, 0.0f, 0.55f);
        this.B = new ArrayList(9);
        this.C = Float.NaN;
        this.I = Float.NaN;
        this.J = Float.NaN;
        this.L = -1;
        this.O = new ArrayList(9);
    }

    public /* synthetic */ ak(j j2, bs bs2, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            bs2 = new bs();
        }
        this(j2, bs2);
    }

    public final void a(j j2) {
        Intrinsics.checkNotNullParameter((Object)j2, (String)"");
        this.b = j2;
    }

    public final void a(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.d = function1;
    }

    public final void b(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.e = function1;
    }

    public final void c(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.f = function1;
    }

    public final void a(com.monmmo.client.m.c c2) {
        Intrinsics.checkNotNullParameter((Object)((Object)c2), (String)"");
        this.g = c2;
    }

    public final com.monmmo.client.m.c a() {
        return this.s && this.g == com.monmmo.client.m.c.d ? com.monmmo.client.m.c.b : (this.h ? com.monmmo.client.m.c.b : this.g);
    }

    public final void a(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.i = list;
    }

    private final boolean k() {
        return this.a() == com.monmmo.client.m.c.c;
    }

    public final void a(f f2) {
        Intrinsics.checkNotNullParameter((Object)((Object)f2), (String)"");
        this.j = f2;
    }

    public final void a(i i2) {
        this.k = i2;
    }

    public final void a(boolean bl2) {
        this.l = bl2;
    }

    public final void b(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.m = list;
    }

    public final void c(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.n = list;
    }

    public final void b(boolean bl2) {
        this.o = bl2;
    }

    public final void d(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.p = function1;
    }

    public final boolean b() {
        return this.s;
    }

    public final void c(boolean bl2) {
        this.s = bl2;
        this.r = bl2 ? 5 : 9;
        this.q = RangesKt.coerceIn((int)this.q, (int)0, (int)this.c());
    }

    public final int c() {
        return 9 - this.r;
    }

    public final void a(int n2) {
        this.w = n2;
        this.x = 0.18f;
    }

    public final void a(float f2) {
        if (this.x > 0.0f) {
            this.x -= f2;
        }
        this.G += f2;
    }

    public final float b(float f2) {
        return RangesKt.coerceIn((float)(f2 / (this.s ? 280.0f : 560.0f)), (float)1.0f, (float)1.5f);
    }

    public final void c(float f2) {
        this.t = f2;
        this.u = this.q;
        this.v = false;
    }

    public final boolean a(float f2, float f3) {
        if (Float.isNaN(this.t) || !this.s) {
            return false;
        }
        float f4 = f2 - this.t;
        if (!this.v && Math.abs(f4) < f3 * 0.35f) {
            return false;
        }
        this.v = true;
        this.q = RangesKt.coerceIn((int)(this.u - (int)(f4 / f3)), (int)0, (int)this.c());
        return true;
    }

    public final boolean d() {
        boolean bl2 = this.v;
        this.t = Float.NaN;
        this.v = false;
        return bl2;
    }

    public final f e() {
        return this.l ? com.monmmo.client.m.f.b : this.j;
    }

    public final float a(com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        this.f(a2, f2);
        return this.g(a2, f2);
    }

    public static /* synthetic */ float a(ak ak2, com.monmmo.client.z.l.a a2, float f2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            f2 = 0.0f;
        }
        return ak2.a(a2, f2);
    }

    private final void f(com.monmmo.client.z.l.a a2, float f2) {
        this.h = false;
        this.C = Float.NaN;
        if (!this.l || this.a() == com.monmmo.client.m.c.b) {
            return;
        }
        float f3 = this.s ? 0.25f : 0.2f;
        float f4 = this.g(a2, f2);
        while (this.a(a2, f4, f2) == null) {
            if (f4 - f3 < 1.0f) {
                this.h = true;
                return;
            }
            f4 -= f3;
        }
        this.C = f4;
    }

    private final float g(com.monmmo.client.z.l.a a2, float f2) {
        if (!Float.isNaN(this.C)) {
            return this.C;
        }
        float f3 = this.b(a2.d()) * com.monmmo.client.z.g.HudLayout.getScale("hotbar");
        if (this.a() == com.monmmo.client.m.c.b) {
            return f3;
        }
        float f4 = this.s ? 0.25f : 0.2f;
        float f5 = this.a(a2) - this.h(a2, f2);
        float f6 = f3;
        while (f6 - f4 >= 0.72f && ((Number)this.d(f6).getSecond()).floatValue() + 12.0f * f6 > f5) {
            f6 -= f4;
        }
        return f6;
    }

    private final int l() {
        return RangesKt.coerceIn((int)this.r, (int)1, (int)9);
    }

    public final Pair d(float f2) {
        int n2 = this.l();
        com.monmmo.client.m.c c2 = this.a();
        if (c2 == com.monmmo.client.m.c.b) {
            return TuplesKt.to((Object)Float.valueOf(10.0f * f2 + (float)n2 * 30.0f * f2 + (float)(n2 - 1) * 2.0f * f2), (Object)Float.valueOf(30.0f * f2));
        }
        int n3 = Math.min(c2.c(), n2);
        int n4 = (n2 + n3 - 1) / n3;
        return TuplesKt.to((Object)Float.valueOf((float)n3 * 30.0f * f2 + (float)(n3 - 1) * 2.0f * f2), (Object)Float.valueOf(10.0f * f2 + (float)n4 * 30.0f * f2 + (float)(n4 - 1) * 2.0f * f2));
    }

    private final float h(com.monmmo.client.z.l.a a2, float f2) {
        return this.l && this.i.isEmpty() ? a2.b() + a2.d() * 0.4f : (this.s ? a2.b() + Math.max(f2, 0.42f * Math.min(a2.c(), a2.d())) : a2.b() + f2);
    }

    private final float a(com.monmmo.client.z.l.a a2) {
        return a2.e();
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, float f3) {
        Pair pair = this.d(f2);
        float f4 = ((Number)pair.component1()).floatValue();
        float f5 = ((Number)pair.component2()).floatValue();
        List list = this.l ? CollectionsKt.plus((Collection)CollectionsKt.plus((Collection)this.m, (Iterable)this.n), (Iterable)this.i) : CollectionsKt.plus((Collection)this.m, (Iterable)this.n);
        return com.monmmo.client.m.e.a.a(a2, f4, f5, 6.0f * f2, list, this.h(a2, f3), this.a(a2));
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f2) {
        float f3;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        this.f(a2, f2);
        float f4 = this.g(a2, f2);
        Pair pair = this.d(f4);
        float f5 = ((Number)pair.component1()).floatValue();
        float f6 = ((Number)pair.component2()).floatValue();
        float f7 = f3 = this.s ? Math.max(f2, 0.15f * Math.min(a2.c(), a2.d())) : f2;
        i i2 = null;
        if (!this.l) {
            b b2 = this.H;
            i2 = b2 != null ? new i(b2.a(), b2.b()) : this.k;
        }
        if (i2 != null) {
            com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a(), a2.b() + f3, a2.c(), a2.d() - f3);
            float f8 = a2.a() + i2.a() * a2.c();
            float f9 = a2.b() + i2.b() * a2.d();
            return HudLayout.placeScalable("hotbar", com.monmmo.client.m.e.a(com.monmmo.client.m.e.a, a3, f5, f6, 6.0f * f4, this.j, new i((f8 - a3.a()) / a3.c(), (f9 - a3.b()) / a3.d()), null, 0.0f, 192, null), a2.c(), a2.d());
        }
        if (this.a() == com.monmmo.client.m.c.b) {
            return HudLayout.placeScalable("hotbar", com.monmmo.client.m.e.a.a(a2, f5, f6, 6.0f * f4, this.e(), null, this.m, a2.b() + f3), a2.c(), a2.d());
        }
        float f10 = this.h(a2, f2);
        com.monmmo.client.z.l.a a4 = this.a(a2, f4, f2);
        if (a4 == null) {
            a4 = com.monmmo.client.m.e.a(com.monmmo.client.m.e.a, new com.monmmo.client.z.l.a(a2.a(), f10, a2.c(), a2.e() - f10), f5, f6, 6.0f * f4, this.j, new i(1.0f, 0.5f), null, 0.0f, 192, null);
        }
        return HudLayout.placeScalable("hotbar", a4, a2.c(), a2.d());
    }

    public static /* synthetic */ com.monmmo.client.z.l.a b(ak ak2, com.monmmo.client.z.l.a a2, float f2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            f2 = 0.0f;
        }
        return ak2.b(a2, f2);
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n2, float f2) {
        float f3 = 30.0f * f2;
        float f4 = 2.0f * f2;
        com.monmmo.client.m.c c2 = this.a();
        if (c2 == com.monmmo.client.m.c.b) {
            return new com.monmmo.client.z.l.a(a2.a() + 10.0f * f2 + (float)n2 * (f3 + f4), a2.b(), f3, f3);
        }
        int n3 = n2 % c2.c();
        int n4 = n2 / c2.c();
        return new com.monmmo.client.z.l.a(a2.a() + (float)n3 * (f3 + f4), a2.e() - 10.0f * f2 - (float)(n4 + 1) * f3 - (float)n4 * f4, f3, f3);
    }

    public final List c(com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        com.monmmo.client.z.l.a a3 = this.b(a2, f2);
        float f3 = this.g(a2, f2);
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)this.l());
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n2;
            int n3 = n2 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl4 = false;
            int n4 = RangesKt.coerceIn((int)(this.q + n3), (int)0, (int)8);
            collection2.add(TuplesKt.to((Object)n4, (Object)this.a(a3, n3, f3)));
        }
        return (List)collection;
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.a() == com.monmmo.client.m.c.b ? new com.monmmo.client.z.l.a(a2.a(), a2.b(), 8.0f * f2, a2.d()) : new com.monmmo.client.z.l.a(a2.a(), a2.e() - 8.0f * f2, a2.c(), 8.0f * f2);
    }

    public final int b(float f2, float f3) {
        Object v0;
        block1: {
            Iterable iterable = this.B;
            boolean bl2 = false;
            for (Object t2 : iterable) {
                Pair pair = (Pair)t2;
                boolean bl3 = false;
                com.monmmo.client.z.l.a a2 = (com.monmmo.client.z.l.a)pair.component2();
                if (!(f2 >= a2.a() && f2 < a2.a() + a2.c() && f3 >= a2.b() && f3 < a2.b() + a2.d())) continue;
                v0 = t2;
                break block1;
            }
            v0 = null;
        }
        Pair pair = (Pair)v0;
        return pair != null ? ((Number)pair.getFirst()).intValue() : -1;
    }

    public final List e(com.monmmo.client.z.l.a a2, float f2) {
        com.monmmo.client.z.l.a a3;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        this.B.clear();
        this.B.addAll(this.c(a2, f2));
        this.D = a2;
        this.E = a3 = this.b(a2, f2);
        this.F = this.d(a3, this.a(a2, f2));
        return this.B;
    }

    public static /* synthetic */ List c(ak ak2, com.monmmo.client.z.l.a a2, float f2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            f2 = 0.0f;
        }
        return ak2.e(a2, f2);
    }

    public final void f() {
        this.B.clear();
        this.E = null;
        this.F = null;
        HudLayout.hide("hotbar");
        this.j();
    }

    public final com.monmmo.client.z.l.a g() {
        return this.E;
    }

    private final float i(float f2, float f3) {
        return this.k() ? -f3 : f2;
    }

    public final boolean h() {
        return this.H != null;
    }

    public final boolean i() {
        return this.H == null && this.o && !Float.isNaN(this.I) && !this.v && this.G - this.K >= 0.45f;
    }

    public final boolean c(float f2, float f3) {
        com.monmmo.client.z.l.a a2 = this.E;
        return a2 != null ? a2.a(f2, f3) : false;
    }

    public final boolean d(float f2, float f3) {
        com.monmmo.client.z.l.a a2 = this.F;
        return a2 != null ? a2.a(f2, f3) : false;
    }

    public final boolean e(float f2, float f3) {
        if (!this.c(f2, f3)) {
            return false;
        }
        int slot = this.b(f2, f3);
        // Moving the tray uses its MOVE control. Slot presses stay in the game's input path.
        if (slot < 0) return false;
        this.I = f2;
        this.J = f3;
        this.K = this.G;
        this.L = slot;
        this.M = false;
        this.c(this.i(f2, f3));
        return true;
    }

    public final void f(float f2, float f3) {
        if (Float.isNaN(this.I) || this.D == null) return;
        float scale = ak.a(this, this.D, 0.0f, 2, null);
        this.a(this.i(f2, f3), 32.0f * scale);
    }

    public final c g(float f2, float f3) {
        if (Float.isNaN(this.I)) {
            return c.b.a;
        }
        com.monmmo.client.z.l.a a2 = this.D;
        b b2 = this.H;
        int n2 = this.L;
        boolean bl2 = this.M;
        boolean bl3 = this.d();
        if (b2 != null && a2 != null) {
            i i2;
            com.monmmo.client.z.l.a a3 = ak.b(this, a2, 0.0f, 2, null);
            this.j();
            this.k = i2 = com.monmmo.client.m.i.a.a(a3, a2);
            ak.c(this, a2, 0.0f, 2, null);
            this.p.invoke((Object)i2);
            return c.a.a;
        }
        this.j();
        if (bl3) {
            return c.a.a;
        }
        if (bl2 || n2 < 0) {
            return c.b.a;
        }
        return this.b(f2, f3) == n2 ? (c)new c.c_(n2) : (c)c.b.a;
    }

    public final void j() {
        this.I = Float.NaN;
        this.J = Float.NaN;
        this.L = -1;
        this.M = false;
        this.H = null;
        this.t = Float.NaN;
        this.v = false;
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera, float f2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        if (!bl2 && !this.b.g()) {
            this.f();
            return;
        }
        l l2 = this.y;
        if (l2 == null) {
            l l3;
            l l4 = l3 = new l(bitmapFont);
            boolean bl3 = false;
            this.y = l4;
            l2 = l3;
        }
        l l5 = l2;
        this.a(l5, new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight), f2);
        l5.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    public static /* synthetic */ void a(ak ak2, ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera, float f2, boolean bl2, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            f2 = 0.0f;
        }
        if ((n2 & 0x20) != 0) {
            bl2 = false;
        }
        ak2.a(shapeRenderer, spriteBatch, bitmapFont, orthographicCamera, f2, bl2);
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f3 = this.a(a2, f2);
        this.e(a2, f2);
        float f4 = 2.0f * f3;
        float f5 = 1.0f * f3 * 0.75f;
        boolean bl2 = this.h() || this.i();
        com.monmmo.client.z.l.a tray = this.E;
        if (tray != null) {
            float trayPad = 3.0f * f3;
            l2.a(new Color(0.082f, 0.098f, 0.180f, 0.78f), bl2 ? new Color(0.741f, 0.604f, 1.000f, 0.90f) : new Color(0.475f, 0.498f, 0.627f, 0.48f), tray.a() - trayPad, tray.b() - trayPad, tray.c() + trayPad * 2.0f, tray.d() + trayPad * 2.0f, 10.0f * f3, 1.1f * f3);
        }
        Iterator object2 = this.B.iterator();
        Intrinsics.checkNotNullExpressionValue(object2, (String)"");
        while (object2.hasNext()) {
            boolean bl4;
            Object e2 = object2.next();
            Intrinsics.checkNotNullExpressionValue(e2, (String)"");
            Pair object = (Pair)e2;
            int n2 = ((Number)object.component1()).intValue();
            com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)object.component2();
            int n3 = this.b.b()[n2];
            boolean bl5 = this.b.d(n2);
            boolean bl6 = bl4 = n2 == this.w && this.x > 0.0f;
            if (n3 == 0) {
                this.a(l2, bl2 ? this._c.i() : new Color(0.475f, 0.498f, 0.627f, 0.40f), a5.a() + f4, a5.b() + f4, a5.c() - (float)2 * f4, a5.d() - (float)2 * f4, f4);
                l2.c(U, String.valueOf(n2 + 1), a5.a() + a5.c() / 2.0f, a5.b() + a5.d() - f4 - f3, f5);
                continue;
            }
            Color slotFill = bl4 ? new Color(0.243f, 0.192f, 0.408f, 0.94f) : new Color(0.110f, 0.129f, 0.235f, 0.90f);
            Color slotBorder = (bl4 || bl2) ? new Color(0.741f, 0.604f, 1.000f, 1.0f) : new Color(0.475f, 0.498f, 0.627f, 0.65f);
            float sx = a5.a() + f4;
            float sy = a5.b() + f4;
            float sw = a5.c() - (float)2 * f4;
            float sh = a5.d() - (float)2 * f4;
            l2.a(slotFill, slotBorder, sx, sy, sw, sh, 8.0f * f3, 1.2f * f3);
            this.a(l2, n3, a5, f3, bl5 ? this.z : null);
            if (bl5) {
                l2.a(P, sx, sy, sw, sh, 8.0f * f3);
            }
            if (n3 > 0 && !com.monmmo.client.m.b.a.b(n3)) {
                int n4 = ((Number)this.b.c().invoke((Object)n3)).intValue();
                String string = n4 > 99 ? "99+" : String.valueOf(n4);
                float f6 = a5.a() + a5.c() - f4 - f3 * 2.0f;
                float f7 = a5.b() + f4 + l2.a(f5) + f3;
                for (Object item_ : R) {
                    Pair pair = (Pair)item_;
                    float f8 = ((Number)pair.component1()).floatValue();
                    float f9 = ((Number)pair.component2()).floatValue();
                    l2.b(Q, string, f6 + f8 * f3, f7 + f9 * f3, f5);
                }
                l2.b(bl5 ? this._c.j() : this._c.g(), string, f6, f7, f5);
            }
            l2.c(bl4 ? this._c.i() : this._c.h(), String.valueOf(n2 + 1), a5.a() + a5.c() / 2.0f, a5.b() + a5.d() - f4 - f3, f5);
        }
        if (this.s && !((Collection)this.B).isEmpty()) {
            com.monmmo.client.z.l.a firstSlot = (com.monmmo.client.z.l.a)((Pair)CollectionsKt.first((List)this.B)).getSecond();
            com.monmmo.client.z.l.a lastSlot = (com.monmmo.client.z.l.a)((Pair)CollectionsKt.last((List)this.B)).getSecond();
            if (this.k()) {
                float f10 = firstSlot.a() - 6.0f * f3;
                if (this.q > 0) {
                    this.a(l2, f10, firstSlot.e() - 2.0f * f3, 1.0f, f3);
                }
                if (this.q < this.c()) {
                    this.a(l2, f10, lastSlot.b() + 2.0f * f3, -1.0f, f3);
                }
            } else {
                float f11 = firstSlot.b() + firstSlot.d() / 2.0f;
                if (this.q > 0) {
                    com.monmmo.client.z.l.a a6 = this.F;
                    this.b(l2, (a6 != null ? a6.a() : firstSlot.a()) - 6.0f * f3, f11, -1.0f, f3);
                }
                if (this.q < this.c()) {
                    this.b(l2, lastSlot.f() + 8.0f * f3, f11, 1.0f, f3);
                }
            }
        }
        HudLayout.drawControls(l2, "hotbar");
    }

    private final void a(l l2, int n2, com.monmmo.client.z.l.a a2, float f2, Color color) {
        Texture texture;
        float f3 = 24.0f * f2;
        float f4 = 1.0f * f2 * 0.75f;
        if (n2 < 0) {
            Texture texture2 = (Texture)this.f.invoke((Object)(-n2));
            if (texture2 != null) {
                l2.b(texture2, a2.a() + (a2.c() - f3) / 2.0f, a2.b() + (a2.d() - f3) / 2.0f + f2, f3, f3);
            }
            String string = (String)this.e.invoke((Object)n2);
            Color color2 = color;
            if (color2 == null) {
                color2 = this._c.g();
            }
            this.a(l2, string, a2, f2, color2, texture2 != null);
            return;
        }
        Texture texture3 = texture = (Texture)this.d.invoke((Object)n2);
        if (texture3 != null) {
            l2.b(texture3, a2.a() + (a2.c() - f3) / 2.0f, a2.b() + (a2.d() - f3) / 2.0f, f3, f3);
        } else {
            Color color3 = color;
            if (color3 == null) {
                color3 = this._c.g();
            }
            l2.c(color3, a.a((String)this.e.invoke((Object)n2), n2), a2.a() + a2.c() / 2.0f, a2.b() + a2.d() / 2.0f + l2.a(f4) / 2.0f, f4);
        }
    }

    private final void a(l l2, String string, com.monmmo.client.z.l.a a2, float f2, Color color, boolean bl2) {
        float f3;
        if (StringsKt.isBlank((CharSequence)string)) {
            return;
        }
        float f4 = a2.c() - 6.0f * f2;
        Pair pair = a.a(string, f4, f2, (arg_0, arg_1) -> ak.a(l2, (String)arg_0, ((Number)arg_1).floatValue()));
        float f5 = ((Number)pair.component1()).floatValue();
        List list = (List)pair.component2();
        float f6 = l2.b(f5) + f2;
        float f7 = f6 * (float)list.size();
        float f8 = f3 = bl2 ? a2.b() + 3.0f * f2 : a2.b() + (a2.d() - f7) / 2.0f;
        if (bl2) {
            l2.b(X, a2.a() + 2.0f * f2, f3 - f2, a2.c() - 4.0f * f2, f7 + f2);
        }
        Iterable iterable = list;
        boolean bl3 = false;
        int n2 = 0;
        for (Object t2 : iterable) {
            int n3;
            if ((n3 = n2++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String string2 = (String)t2;
            int n4 = n3;
            boolean bl4 = false;
            float f9 = f3 + f7 - (float)n4 * f6;
            l2.c(this.A, string2, a2.a() + a2.c() / 2.0f + f2 * 0.5f, f9 - f2 * 0.5f, f5);
            l2.c(color, string2, a2.a() + a2.c() / 2.0f, f9, f5);
        }
    }

    private final void a(l l2, Color color, float f2, float f3, float f4, float f5, float f6) {
        l2.a(new Color(0.082f, 0.098f, 0.180f, 0.55f), color, f2, f3, f4, f5, 8.0f, Math.max(1.0f, f6 * 0.55f));
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, float f2, boolean bl2) {
        Color dotColor = bl2 ? new Color(0.741f, 0.604f, 1.000f, 0.95f) : new Color(0.475f, 0.498f, 0.627f, 0.55f);
        float dot = Math.max(2.0f, 2.2f * f2);
        float step = Math.max(4.5f, 5.0f * f2);
        float cx = a2.a() + a2.c() / 2.0f - dot / 2.0f;
        float cy = a2.b() + a2.d() / 2.0f - dot / 2.0f;
        for (int idx = -1; idx <= 1; ++idx) {
            if (this.a() == com.monmmo.client.m.c.b) {
                l2.a(dotColor, cx, cy + (float)idx * step, dot, dot, dot / 2.0f);
            } else {
                l2.a(dotColor, cx + (float)idx * step, cy, dot, dot, dot / 2.0f);
            }
        }
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, h h2) {
        boolean bl2;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)h2, (String)"");
        j j2 = h2.a();
        if (j2 == null) {
            return;
        }
        j j3 = j2;
        com.monmmo.client.m.c c2 = this.a();
        float f2 = this.s ? 0.5f : 1.0f;
        float f3 = this.b(a2.d());
        while (f3 - f2 >= 1.0f && ((Number)this.a(l2, c2, f3, h2.b()).getSecond()).floatValue() > a2.d() - 8.0f * f3) {
            f3 -= f2;
        }
        float f4 = 2.0f * f3;
        float f5 = 1.0f * f3 * 0.75f;
        float f6 = l2.a(f5);
        Pair pair = this.a(l2, c2, f3, h2.b());
        float f7 = ((Number)pair.component1()).floatValue();
        float f8 = ((Number)pair.component2()).floatValue();
        float f9 = a2.a() + (a2.c() - f7) / 2.0f;
        float f10 = a2.b() + (a2.d() - f8) / 2.0f;
        this.N = new com.monmmo.client.z.l.a(f9, f10, f7, f8);
        this.O.clear();
        l2.a(new Color(0.082f, 0.098f, 0.180f, 0.94f), new Color(0.475f, 0.498f, 0.627f, 0.88f), f9, f10, f7, f8, 12.0f * f3, 1.3f * f3);
        l2.c(this._c.g(), h2.b(), f9 + f7 / 2.0f, f10 + f8 - 4.0f * f3, f5);
        List list = a.a(c2, f3);
        Iterable iterable = list;
        float f11 = f7;
        float f12 = f9;
        Iterator itMax = iterable.iterator();
        if (!itMax.hasNext()) {
            throw new NoSuchElementException();
        }
        com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)itMax.next();
        float f13 = a3.f();
        while (itMax.hasNext()) {
            com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)itMax.next();
            float f14 = a4.f();
            f13 = Math.max(f13, f14);
        }
        float f15 = f13;
        float f16 = f12 + (f11 - f15) / 2.0f;
        f12 = f10 + f6 + 8.0f * f3;
        Iterator iterator = list.iterator();
        if (!iterator.hasNext()) {
            throw new NoSuchElementException();
        }
        com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)iterator.next();
        float f17 = a5.b();
        while (iterator.hasNext()) {
            com.monmmo.client.z.l.a a6 = (com.monmmo.client.z.l.a)iterator.next();
            float f18 = a6.b();
            f17 = Math.min(f17, f18);
        }
        f11 = f17;
        float f19 = f12 - f11;
        for (int i2 = 0; i2 < 9; ++i2) {
            com.monmmo.client.z.l.a slotR = (com.monmmo.client.z.l.a)list.get(i2);
            f17 = f16 + slotR.a();
            float f20 = f19 + slotR.b();
            float f21 = slotR.c();
            boolean bl5 = i2 == h2.c();
            this.O.add(new com.monmmo.client.z.l.a(f17, f20, f21, f21));
            l2.a(bl5 ? new Color(0.243f, 0.192f, 0.408f, 0.94f) : new Color(0.110f, 0.129f, 0.235f, 0.90f), bl5 ? new Color(0.741f, 0.604f, 1.000f, 1.0f) : new Color(0.475f, 0.498f, 0.627f, 0.70f), f17, f20, f21, f21, 8.0f * f3, 1.2f * f3);
            int n2 = j3.b()[i2];
            if (n2 != 0) {
                this.a(l2, n2, new com.monmmo.client.z.l.a(f17, f20, f21, f21), f3, null);
            }
            l2.a(bl5 ? this._c.i() : this._c.h(), String.valueOf(i2 + 1), f17 + f4 + f3, f20 + f21 - f4, f5);
        }
        l2.c(this._c.h(), "1-9 / ARROWS: SLOT   ENTER: OK   ESC: CANCEL", f9 + f7 / 2.0f, f10 + f6 + 2.0f * f3, f5);
    }

    private final Pair a(l l2, com.monmmo.client.m.c c2, float f2, String string) {
        boolean bl2;
        float f3 = 1.0f * f2 * 0.75f;
        List list = a.a(c2, f2);
        Iterator iterator = ((Iterable)list).iterator();
        if (!iterator.hasNext()) {
            throw new NoSuchElementException();
        }
        com.monmmo.client.z.l.a a2 = (com.monmmo.client.z.l.a)iterator.next();
        boolean bl3 = false;
        float f4 = a2.f();
        while (iterator.hasNext()) {
            com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)iterator.next();
            bl2 = false;
            float f5 = a3.f();
            f4 = Math.max(f4, f5);
        }
        float f6 = f4;
        float f7 = l2.a(string, f3);
        f4 = l2.a("1-9 / ARROWS: SLOT   ENTER: OK   ESC: CANCEL", f3);
        float f8 = Math.max(f6, Math.max(f7, f4)) + 12.0f * f2;
        Iterable iterable = list;
        Float f9 = Float.valueOf(f8);
        Iterator iterator2 = iterable.iterator();
        if (!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)iterator2.next();
        bl3 = false;
        float f10 = a4.b();
        while (iterator2.hasNext()) {
            com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)iterator2.next();
            bl2 = false;
            float f11 = a5.b();
            f10 = Math.min(f10, f11);
        }
        float f12 = f10;
        return TuplesKt.to((Object)f9, (Object)Float.valueOf(-f12 + (float)2 * l2.a(f3) + 18.0f * f2));
    }

    public final int h(float f2, float f3) {
        int n2;
        com.monmmo.client.z.l.a a2;
        block4: {
            int n3;
            com.monmmo.client.z.l.a a3 = this.N;
            if (a3 == null) {
                return -2;
            }
            a2 = a3;
            List list = this.O;
            boolean bl2 = false;
            int n4 = 0;
            for (Object e2 : list) {
                com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)e2;
                boolean bl3 = false;
                if (f2 >= a4.a() && f2 < a4.a() + a4.c() && f3 >= a4.b() && f3 < a4.b() + a4.d()) {
                    n2 = n4;
                    break block4;
                }
                ++n4;
            }
            n2 = -1;
        }
        if (n2 >= 0) {
            return n2;
        }
        boolean bl4 = f2 >= a2.a() && f2 < a2.a() + a2.c() && f3 >= a2.b() && f3 < a2.b() + a2.d();
        return bl4 ? -1 : -2;
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera, h h2) {
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        Intrinsics.checkNotNullParameter((Object)h2, (String)"");
        if (!h2.d()) {
            return;
        }
        l l2 = this.y;
        if (l2 == null) {
            l l3;
            l l4 = l3 = new l(bitmapFont);
            boolean bl2 = false;
            this.y = l4;
            l2 = l3;
        }
        l l5 = l2;
        this.a(l5, new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight), h2);
        l5.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    private final void a(l l2, float f2, float f3, float f4, float f5) {
        float f6 = 2.0f * f5;
        for (int i2 = 0; i2 < 3; ++i2) {
            float f7 = (float)(2 * i2 + 1) * f6;
            float f8 = f4 > 0.0f ? f3 - (float)(i2 + 1) * f6 : f3 + (float)i2 * f6;
            l2.a(this._c.i(), f2 - f7 / 2.0f, f8, f7, f6);
        }
    }

    private final void b(l l2, float f2, float f3, float f4, float f5) {
        float f6 = 2.0f * f5;
        for (int i2 = 0; i2 < 3; ++i2) {
            float f7 = (float)(2 * i2 + 1) * f6;
            float f8 = f4 > 0.0f ? f2 - (float)(i2 + 1) * f6 : f2 + (float)i2 * f6;
            l2.a(this._c.i(), f8, f3 - f7 / 2.0f, f6, f7);
        }
    }

    private static final Texture b(int n2) {
        return null;
    }

    private static final String c(int n2) {
        return "";
    }

    private static final Texture d(int n2) {
        return null;
    }

    private static final Unit b(i i2) {
        Intrinsics.checkNotNullParameter((Object)i2, (String)"");
        return Unit.INSTANCE;
    }

    private static final float a(l l2, String string, float f2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return l2.a(string, f2);
    }

    static {
        Object[] objectArray = new Pair[]{TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(1.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(1.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(1.0f))};
        R = CollectionsKt.listOf((Object[])objectArray);
        S = new Color(0.1f, 0.11f, 0.14f, 0.28f);
        T = new Color(0.8f, 0.82f, 0.88f, 0.3f);
        U = new Color(0.92f, 0.93f, 0.96f, 0.55f);
        V = new Color(0.1f, 0.11f, 0.14f, 0.45f);
        W = new Color(0.1f, 0.11f, 0.14f, 0.8f);
        X = new Color(0.0f, 0.0f, 0.0f, 0.45f);
    }

    public static final class a {
        private a() {
        }

        public final Pair a(String string, float f2, float f3, Function2 function2) {
            boolean bl2;
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)function2, (String)"");
            float f4 = 1.0f * f3 * 0.75f;
            Iterable iterable = (Iterable)new IntRange(0, 6);
            ArrayList floatList = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, (int)10));
            Iterator iterator = iterable.iterator();
            while (iterator.hasNext()) {
                int n3 = ((IntIterator)iterator).nextInt();
                floatList.add(Float.valueOf(f4 * (1.0f - (float)n3 / 12.0f)));
            }
            List list = (List)floatList;
            Iterator itFloats = list.iterator();
            while (itFloats.hasNext()) {
                float f5 = ((Number)itFloats.next()).floatValue();
                if (!(((Number)function2.invoke((Object)string, (Object)Float.valueOf(f5))).floatValue() <= f2)) continue;
                return TuplesKt.to((Object)Float.valueOf(f5), (Object)CollectionsKt.listOf((Object)string));
            }
            List splitWords = StringsKt.split$default((CharSequence)string, (char[])new char[]{' '}, (boolean)false, (int)0, (int)6, null);
            ArrayList filteredWords = new ArrayList();
            for (Object t2 : splitWords) {
                if (!StringsKt.isBlank((CharSequence)((String)t2))) {
                    filteredWords.add(t2);
                }
            }
            List words = (List)filteredWords;
            if (words.size() >= 2) {
                int n5;
                Iterable iterable2 = (Iterable)RangesKt.until((int)1, (int)words.size());
                Iterator itSplits = iterable2.iterator();
                if (!itSplits.hasNext()) {
                    throw new NoSuchElementException();
                }
                int n4 = ((IntIterator)itSplits).nextInt();
                if (!itSplits.hasNext()) {
                    n5 = n4;
                } else {
                    int n6 = n4;
                    float f6 = Math.max(((Number)function2.invoke((Object)CollectionsKt.joinToString$default((Iterable)CollectionsKt.take((Iterable)words, (int)n6), (CharSequence)" ", null, null, (int)0, null, null, (int)62, null), (Object)Float.valueOf(f4))).floatValue(), ((Number)function2.invoke((Object)CollectionsKt.joinToString$default((Iterable)CollectionsKt.drop((Iterable)words, (int)n6), (CharSequence)" ", null, null, (int)0, null, null, (int)62, null), (Object)Float.valueOf(f4))).floatValue());
                    do {
                        int n7 = n6 = ((IntIterator)itSplits).nextInt();
                        float f7 = Math.max(((Number)function2.invoke((Object)CollectionsKt.joinToString$default((Iterable)CollectionsKt.take((Iterable)words, (int)n7), (CharSequence)" ", null, null, (int)0, null, null, (int)62, null), (Object)Float.valueOf(f4))).floatValue(), ((Number)function2.invoke((Object)CollectionsKt.joinToString$default((Iterable)CollectionsKt.drop((Iterable)words, (int)n7), (CharSequence)" ", null, null, (int)0, null, null, (int)62, null), (Object)Float.valueOf(f4))).floatValue());
                        if (Float.compare(f6, f7) <= 0) continue;
                        n4 = n6;
                        f6 = f7;
                    } while (itSplits.hasNext());
                    n5 = n4;
                }
                int n8 = n5;
                String[] object5 = new String[]{CollectionsKt.joinToString$default((Iterable)CollectionsKt.take((Iterable)words, (int)n8), (CharSequence)" ", null, null, (int)0, null, null, (int)62, null), CollectionsKt.joinToString$default((Iterable)CollectionsKt.drop((Iterable)words, (int)n8), (CharSequence)" ", null, null, (int)0, null, null, (int)62, null)};
                iterable2 = CollectionsKt.listOf((Object[])object5);
                Iterator itCand = list.iterator();
                while (itCand.hasNext()) {
                    boolean bl10;
                    float f8 = ((Number)itCand.next()).floatValue();
                    if (iterable2 instanceof Collection && ((Collection)iterable2).isEmpty()) {
                        bl10 = true;
                    } else {
                        bl10 = true;
                        for (Object t3 : iterable2) {
                            if (!(((Number)function2.invoke((Object)((String)t3), (Object)Float.valueOf(f8))).floatValue() <= f2)) {
                                bl10 = false;
                                break;
                            }
                        }
                    }
                    if (!bl10) continue;
                    return TuplesKt.to((Object)Float.valueOf(f8), (Object)iterable2);
                }
                final float f9 = ((Number)CollectionsKt.last((List)list)).floatValue();
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, (int)10));
                for (Object t4 : iterable2) {
                    collection.add(a.a((String)t4, f2, arg_0 -> a.a(function2, f9, (String)arg_0)));
                }
                return TuplesKt.to((Object)Float.valueOf(f9), (Object)((List)collection));
            }
            final float f10 = ((Number)CollectionsKt.last((List)list)).floatValue();
            return TuplesKt.to((Object)Float.valueOf(f10), (Object)CollectionsKt.listOf((Object)this.a(string, f2, arg_0 -> a.b(function2, f10, (String)arg_0))));
        }

        private final String a(String string, float f2, Function1 function1) {
            String string2 = string;
            while (string2.length() > 1 && ((Number)function1.invoke((Object)string2)).floatValue() > f2) {
                string2 = StringsKt.dropLast((String)string2, (int)1);
            }
            return string2;
        }

        public final List a(com.monmmo.client.m.c c2, float f2) {
            Intrinsics.checkNotNullParameter((Object)((Object)c2), (String)"");
            float f3 = 30.0f * f2;
            float f4 = 2.0f * f2;
            Iterable iterable = (Iterable)RangesKt.until((int)0, (int)9);
            boolean bl2 = false;
            Iterable iterable2 = iterable;
            Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
            boolean bl3 = false;
            Iterator iterator = iterable2.iterator();
            while (iterator.hasNext()) {
                int n2;
                int n3 = n2 = ((IntIterator)iterator).nextInt();
                Collection collection2 = collection;
                boolean bl4 = false;
                int n4 = n3 % c2.c();
                int n5 = n3 / c2.c();
                collection2.add(new com.monmmo.client.z.l.a((float)n4 * (f3 + f4), (float)(-(n5 + 1)) * f3 - (float)n5 * f4, f3, f3));
            }
            return (List)collection;
        }

        public final String a(String string, int n2) {
            String object;
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            List splitRes = StringsKt.split$default((CharSequence)string, (char[])new char[]{' ', '-'}, (boolean)false, (int)0, (int)6, null);
            Collection collection = new ArrayList();
            for (Object t2 : splitRes) {
                String string2 = (String)t2;
                if (!StringsKt.isBlank((CharSequence)string2)) {
                    collection.add(t2);
                }
            }
            List list = (List)collection;
            if (list.size() >= 2) {
                String string3 = ("" + ((String)list.get(0)).charAt(0) + ((String)list.get(1)).charAt(0)).toUpperCase(Locale.ROOT);
                object = string3;
                Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
            } else if (list.size() == 1) {
                String string4 = StringsKt.take((String)((String)list.get(0)), (int)2).toUpperCase(Locale.ROOT);
                object = string4;
                Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"");
            } else {
                object = "#" + Math.abs(n2) % 100;
            }
            return object;
        }

        private static final float a(Function2 function2, float f2, String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            return ((Number)function2.invoke((Object)string, (Object)Float.valueOf(f2))).floatValue();
        }

        private static final float b(Function2 function2, float f2, String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            return ((Number)function2.invoke((Object)string, (Object)Float.valueOf(f2))).floatValue();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final class b {
        private float a;
        private float b;
        private final float c;
        private final float d;

        public b(float f2, float f3, float f4, float f5) {
            this.a = f2;
            this.b = f3;
            this.c = f4;
            this.d = f5;
        }

        public final float a() {
            return this.a;
        }

        public final void a(float f2) {
            this.a = f2;
        }

        public final float b() {
            return this.b;
        }

        public final void b(float f2) {
            this.b = f2;
        }

        public final float c() {
            return this.c;
        }

        public final float d() {
            return this.d;
        }
    }

    public static interface c {

        public static final class a
        implements c {
            public static final a a = new a();

            private a() {
            }

            public String toString() {
                return "Moved";
            }

            public int hashCode() {
                return -1871657082;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof a)) {
                    return false;
                }
                a cfr_ignored_0 = (a)object;
                return true;
            }
        }

        public static final class b
        implements c {
            public static final b a = new b();

            private b() {
            }

            public String toString() {
                return "None";
            }

            public int hashCode() {
                return 78200837;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof b)) {
                    return false;
                }
                b cfr_ignored_0 = (b)object;
                return true;
            }
        }

        public static final class c_
        implements c {
            private final int a;

            public c_(int n2) {
                this.a = n2;
            }

            public final int a() {
                return this.a;
            }

            public String toString() {
                return "Press(slot=" + this.a + ")";
            }

            public int hashCode() {
                return Integer.hashCode(this.a);
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof c_)) {
                    return false;
                }
                c_ c2 = (c_)object;
                return this.a == c2.a;
            }
        }
    }
}

