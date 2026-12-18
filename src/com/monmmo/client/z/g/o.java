/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.TextureRegion
 *  com.monmmo.baker.k
 *  com.monmmo.d.a
 *  com.monmmo.d.j
 *  com.monmmo.d.n
 *  com.monmmo.d.n$a
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.functions.Function4
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$FloatRef
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.baker.k;
import com.monmmo.client.ab.aa;
import com.monmmo.client.ab.cl;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.cq;
import com.monmmo.client.z.cy;
import com.monmmo.client.z.e.b;
import com.monmmo.client.z.e.c;
import com.monmmo.client.z.e.d;
import com.monmmo.client.z.e.e;
import com.monmmo.client.z.g.au;
import com.monmmo.client.z.g.av;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.ay;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.cp;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dr;
import com.monmmo.client.z.g.dt;
import com.monmmo.client.z.g.ff;
import com.monmmo.client.z.g.fh;
import com.monmmo.client.z.g.p;
import com.monmmo.client.z.g.r;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import com.monmmo.d.j;
import com.monmmo.d.n;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class o
implements cp {
    public static final a a = new a(null);
    private final cl b;
    private final m c;
    private final bs d;
    private final com.monmmo.client.z.e.d e;
    private final Function3 f;
    private final Function1 g;
    private final boolean h;
    private final Function4 i;
    private final String j;
    private final String k;
    private final boolean l;
    private com.monmmo.client.z.e.d$b m;
    private com.monmmo.client.z.e.c n;
    private com.monmmo.client.z.e.b o;
    private com.monmmo.client.z.g.m p;
    private final aw q;
    private final com.monmmo.client.z.g.cq r;
    private final com.monmmo.client.z.g.cq s;
    private final av t;
    private final cq u;
    private int v;
    private boolean w;
    private com.monmmo.client.z.g.n x;
    private com.monmmo.client.z.l.a y;
    private boolean z;
    private int A;
    private int B;
    private boolean C;
    private p D;
    private boolean E;
    private boolean F;
    private Integer G;
    private c_ H;
    private com.monmmo.client.z.l.a I;
    private com.monmmo.client.z.l.a J;
    private final com.monmmo.client.z.l.a[] K;
    private float L;
    private Texture M;
    private TextureRegion N;
    private int O;
    private List P;
    private int Q;
    private List R;
    private boolean S;
    private static final com.monmmo.client.z.e.c T = new com.monmmo.client.z.e.c(null, null, null, 7, null);
    private static final Color U = new Color(0.424f, 0.933f, 0.667f, 1.0f);
    private static final Color V = new Color(0.424f, 0.933f, 0.667f, 0.28f);
    private static final Color W = new Color(1.0f, 1.0f, 1.0f, 0.45f);
    private static final Color DG_ACCENT = new Color(0.365f, 0.208f, 0.745f, 1.0f);
    private static final Color DG_ACCENT_FILL = new Color(0.365f, 0.208f, 0.745f, 0.96f);
    private static final Color DG_ACCENT_BRIGHT = new Color(0.741f, 0.604f, 1.0f, 1.0f);
    private static final Color DG_ACCENT_DIM = new Color(0.741f, 0.604f, 1.0f, 0.32f);
    private static final Color DG_ACCENT_SOFT = new Color(0.365f, 0.208f, 0.745f, 0.24f);
    private static final Color DG_PANEL = new Color(0.055f, 0.075f, 0.14f, 0.95f);
    private static final Color DG_CARD = new Color(0.085f, 0.11f, 0.2f, 0.9f);
    private static final Color DG_CARD_DEEP = new Color(0.055f, 0.075f, 0.145f, 0.94f);
    private static final Color DG_BORDER = new Color(0.26f, 0.31f, 0.48f, 0.85f);
    private static final Color DG_TEXT = new Color(0.95f, 0.96f, 1.0f, 1.0f);
    private static final Color DG_MUTED = new Color(0.57f, 0.64f, 0.78f, 1.0f);
    private static final Color DG_TRACK = new Color(0.15f, 0.19f, 0.31f, 0.9f);

    public o(cl cl2, m m2, bs bs2, com.monmmo.client.z.e.d d2, Function3 function3, Function1 function1, boolean bl2, Function4 function4) {
        Intrinsics.checkNotNullParameter((Object)cl2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)d2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function3, (String)"");
        this.b = cl2;
        this.c = m2;
        this.d = bs2;
        this.e = d2;
        this.f = function3;
        this.g = function1;
        this.h = bl2;
        this.i = function4;
        this.j = fh.c("dex");
        this.k = "Pokédex";
        this.l = true;
        this.m = this.e.a();
        this.n = com.monmmo.client.z.g.o.a.a(this.m);
        this.o = new com.monmmo.client.z.e.b(this.b, this.c, this.n);
        this.p = new com.monmmo.client.z.g.m(this.c, this.n, this.o, com.monmmo.client.z.g.o.a.b(this.m), this.h);
        this.q = new aw();
        this.r = new com.monmmo.client.z.g.cq();
        this.s = new com.monmmo.client.z.g.cq();
        this.t = new av();
        this.u = new cq("", 60);
        this.v = 1;
        this.w = true;
        this.A = -1;
        this.D = com.monmmo.client.z.g.p.a;
        this.K = new com.monmmo.client.z.l.a[6];
        this.P = CollectionsKt.emptyList();
        this.Q = -1;
        this.R = CollectionsKt.emptyList();
    }

    public /* synthetic */ o(cl cl2, m m2, bs bs2, com.monmmo.client.z.e.d d2, Function3 function3, Function1 function1, boolean bl2, Function4 function4, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        this(
            cl2,
            m2,
            bs2,
            (n2 & 8) != 0 ? com.monmmo.client.z.e.d.a.a(new com.monmmo.client.z.e.c(null, null, null, 7, null)) : d2,
            (n2 & 0x10) != 0 ? (Function3)(arg_0, arg_1, arg_2) -> com.monmmo.client.z.g.o.a(((Number)arg_0).intValue(), (Boolean)arg_1, (Boolean)arg_2) : function3,
            (n2 & 0x20) != 0 ? null : function1,
            (n2 & 0x40) != 0 ? false : bl2,
            (n2 & 0x80) != 0 ? null : function4
        );
    }

    @Override
    public String a() {
        return this.j;
    }

    @Override
    public String b() {
        return this.k;
    }

    @Override
    public boolean k() {
        return this.l;
    }

    public final com.monmmo.client.z.e.b c() {
        this.A();
        return this.o;
    }

    private final com.monmmo.client.z.g.m z() {
        this.A();
        return this.p;
    }

    private final void A() {
        com.monmmo.client.z.e.b b2;
        com.monmmo.client.z.e.d$b b3 = this.e.a();
        if (b3 == this.m) {
            return;
        }
        this.m = b3;
        this.n = com.monmmo.client.z.g.o.a.a(b3);
        com.monmmo.client.z.e.b b4 = b2 = new com.monmmo.client.z.e.b(this.b, this.c, this.n);
        o o2 = this;
        boolean bl2 = false;
        b4.a(this.o);
        o2.o = b2;
        this.p = new com.monmmo.client.z.g.m(this.c, this.n, this.o, com.monmmo.client.z.g.o.a.b(b3), this.h);
        this.s.b();
        this.B = 0;
        this.w = true;
    }

    public final String n() {
        String string;
        String string2;
        this.A();
        if (!this.h) {
            return null;
        }
        String string3 = string2 = StringsKt.take((String)this.n.b(), (int)8);
        boolean bl2 = false;
        String string4 = ((CharSequence)string3).length() > 0 ? string2 : null;
        if (string4 != null) {
            string3 = string4;
            bl2 = false;
            string = "Guide " + string3;
        } else {
            string = null;
        }
        return string;
    }

    public final void a(Integer n2) {
        Integer n3;
        Integer n4 = n2;
        if (n4 != null) {
            Integer n5 = n4;
            int n6 = ((Number)n5).intValue();
            boolean bl2 = false;
            Integer v1 = (0 <= n6 ? n6 < 5 : false) ? n5 : null;
            n3 = v1;
        } else {
            n3 = null;
        }
        if (!Intrinsics.areEqual((Object)this.G, n3)) {
            this.G = n3;
            this.s.b();
            this.B = 0;
        }
    }

    public final int o() {
        return this.c().f();
    }

    @Override
    public bh.a a(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return bh.a.a(a2, db2, 1040.0f, 680.0f);
    }

    @Override
    public float a(l l2, db db2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return db2.e() + this.b(l2, db2);
    }

    public final List p() {
        return this.c().i();
    }

    public final void a(int n2) {
        int n3 = this.o();
        if (!this.c().c(n2)) {
            return;
        }
        if (n3 != this.o()) {
            this.s.b();
            this.E = false;
            this.F = false;
            this.B = 0;
        }
        this.w = true;
        this.D();
    }

    public final void q() {
        this.C = true;
        this.t.l();
        this.A = -1;
    }

    public final boolean r() {
        if (this.H != null) {
            this.H = null;
            return true;
        }
        if (this.t.m()) {
            this.t.l();
            return true;
        }
        if (this.C) {
            this.C = false;
            return true;
        }
        if (this.A >= 0) {
            this.A = -1;
            return true;
        }
        return false;
    }

    public final void s() {
        this.t.b(this.u);
    }

    public final void a(p p2) {
        Intrinsics.checkNotNullParameter((Object)((Object)p2), (String)"");
        if (this.D != p2) {
            this.D = p2;
            this.s.b();
            this.B = 0;
        }
        this.t.l();
    }

    public final void t() {
        this.E = !this.E;
    }

    public final void u() {
        this.F = !this.F;
    }

    public final void v() {
        block1: {
            if (!this.c().a(this.o())) break block1;
            Function1 function1 = this.g;
            if (function1 != null) {
                function1.invoke((Object)this.o());
            }
        }
    }

    public final boolean w() {
        Function4 function4 = this.i;
        if (function4 == null) {
            return false;
        }
        Function4 function42 = function4;
        if (!this.c().a(this.o())) {
            return false;
        }
        Integer n2 = this.o();
        String string = this.c.c(this.o());
        c.f f2 = this.n.a(this.o());
        List list = f2 != null ? f2.n() : null;
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        return (Boolean)function42.invoke((Object)n2, (Object)string, (Object)this.G, (Object)list);
    }

    public final void x() {
        this.c().k();
        this.u.a("");
        this.B();
    }

    private final void B() {
        this.r.b();
        this.s.b();
        this.w = true;
        this.D();
    }

    private final void C() {
        if (!Intrinsics.areEqual((Object)this.c().a(), (Object)this.u.b())) {
            this.c().a(this.u.b());
            this.B();
        }
    }

    private final void D() {
        block0: {
            Integer n2 = this.p().indexOf(this.o());
            int n3 = ((Number)n2).intValue();
            boolean bl2 = false;
            Integer n4 = n3 >= 0 ? n2 : null;
            if (n4 == null) break block0;
            n3 = ((Number)n4).intValue();
            bl2 = false;
            this.r.b(n3 / RangesKt.coerceAtLeast((int)this.v, (int)1));
        }
    }

    @Override
    public void a(l l2, com.monmmo.client.z.l.a a2, dt dt2) {
        boolean bl2;
        com.monmmo.client.z.l.a a3;
        com.monmmo.client.z.g.n n2;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        this.q.a(dt2);
        this.y = null;
        ArraysKt.fill$default((Object[])this.K, null, (int)0, (int)0, (int)6, null);
        db db2 = dt2.a();
        l2.a(this.q.a(0.045f, 0.065f, 0.125f, 0.97f), this.q.a(0.31f, 0.34f, 0.52f, 0.88f), a2.a(), a2.b(), a2.c(), a2.d(), 14.0f, 1.15f);
        com.monmmo.client.z.l.a a4 = bh.a.b(a2, Math.min(db2.e(), Math.min(a2.c() / 4.0f, a2.d() / 4.0f)));
        this.x = n2 = com.monmmo.client.z.g.n.a.a(a4, db2, this.C);
        com.monmmo.client.z.l.a a5 = n2.c();
        this.z = a5 != null ? a5.a(dt2.r(), dt2.s()) : false;
        this.L = dt2.n() > 0.0f ? 56.0f * this.c(db2) : 0.0f;
        com.monmmo.client.z.l.a a6 = n2.b();
        if (a6 != null) {
            a3 = a6;
            bl2 = false;
            this.a(l2, a3, dt2, db2);
        }
        com.monmmo.client.z.l.a a7 = n2.c();
        if (a7 != null) {
            a3 = a7;
            bl2 = false;
            this.a(l2, a3, dt2, db2, n2.a());
        }
        this.a(l2, db2, a4);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, dt dt2, db db2) {
        block19: {
            Object object;
            String string;
            com.monmmo.client.z.l.a a3;
            l l3;
            o o2;
            com.monmmo.client.z.l.a a4;
            com.monmmo.client.z.l.a a5;
            Object object2;
            com.monmmo.client.z.l.a a6;
            com.monmmo.client.z.e.b$d d2;
            float f2;
            Ref.ObjectRef objectRef;
            block18: {
                block17: {
                    String string2;
                    char c2;
                    o o3;
                    l l4;
                    com.monmmo.client.z.l.a a7;
                    com.monmmo.client.z.l.a a8;
                    com.monmmo.client.z.l.a a9;
                    Pair pair;
                    com.monmmo.client.z.l.a a10;
                    block14: {
                        Object object3;
                        com.monmmo.client.z.l.a a11;
                        l l5;
                        o o4;
                        block16: {
                            block15: {
                                objectRef = new Ref.ObjectRef();
                                objectRef.element = a2;
                                f2 = this.b(l2, db2);
                                d2 = this.c().j();
                                if (!(a2.d() >= f2 * 7.0f)) break block14;
                                a10 = com.monmmo.client.z.g.o.a(f2, objectRef, 0.0f, 4, null);
                                com.monmmo.client.z.g.n n2 = this.x;
                                float f3 = (n2 != null ? n2.a() : false) ? 0.0f : this.L;
                                float dgTitleScale = db2.H() * 1.80f;
                                String dgTitle = "POK\u00c9DEX";
                                float dgIcon = Math.min(a10.d() * 0.72f, l2.a(dgTitleScale) * 0.86f);
                                float f4 = Math.min(l2.a(dgTitle, dgTitleScale) + db2.e() * 2.5f + dgIcon, a10.c() * 0.62f);
                                pair = bh.a.e(a10, f4);
                                a9 = (com.monmmo.client.z.l.a)pair.component1();
                                a8 = (com.monmmo.client.z.l.a)pair.component2();
                                float dgTitleX = a9.a() + db2.e();
                                this.dgPokeball(l2, dgTitleX + dgIcon * 0.5f, a9.e() - a9.d() * 0.5f, dgIcon, DG_ACCENT_BRIGHT);
                                l2.a(DG_TEXT, dgTitle, dgTitleX + dgIcon + db2.e() * 0.55f, dj.a.a(l2, a9, dgTitleScale), dgTitleScale);
                                l2.a(DG_ACCENT_BRIGHT, dgTitleX, a9.b() + 1.0f * this.c(db2), Math.min(a9.c() - db2.e() * 2.0f, l2.a(dgTitle, dgTitleScale) + dgIcon), 2.0f * this.c(db2), 1.0f * this.c(db2));
                                float f5 = Math.min(170.0f * this.c(db2), RangesKt.coerceAtLeast((float)(a8.c() - f3), (float)0.0f));
                                if (!(f5 > 40.0f)) break block14;
                                a6 = new com.monmmo.client.z.l.a(a8.f() - f3 - f5, a8.b() + 2.0f, f5, RangesKt.coerceAtLeast((float)(a8.d() - 4.0f), (float)0.0f));
                                o4 = this;
                                l5 = l2;
                                a11 = a6;
                                object3 = this.c().d();
                                if (object3 == null) break block15;
                                object2 = object3;
                                aa.a a12 = aa.a;
                                int n3 = ((Number)object2).intValue();
                                a7 = a11;
                                l4 = l5;
                                o3 = o4;
                                c2 = '\u0000';
                                String string3 = a12.a(n3);
                                o4 = o3;
                                l5 = l4;
                                a11 = a7;
                                String string4 = string3;
                                object3 = string4;
                                if (string4 != null) break block16;
                            }
                            object3 = "National Dex";
                        }
                        com.monmmo.client.z.g.o.a(o4, l5, a11, (String)object3, db2, this.H == c_.a, null, arg_0 -> com.monmmo.client.z.g.o.a(this, (com.monmmo.client.z.l.a)arg_0), 32, null);
                        this.K[4] = a6;
                    }
                    if ((a10 = com.monmmo.client.z.g.o.a(f2, objectRef, 0.0f, 4, null)).d() >= l2.a(db2.G())) {
                        this.y = a10;
                        au.a(au.a, l2, this.q, a10, this.u, this.t, this.d, db2, "Search by name or #number...", false, null, null, 1792, null);
                        this.K[0] = a10;
                    }
                    com.monmmo.client.z.l.a a13 = com.monmmo.client.z.g.o.a(f2, objectRef, 0.0f, 4, null);
                    Object object4 = new String[]{"All", "Seen", "Caught", "Missing"};
                    this.a(l2, a13, CollectionsKt.listOf((Object[])object4), db2, this.c().c().ordinal(), arg_0 -> com.monmmo.client.z.g.o.a(this, ((Number)arg_0).intValue()));
                    this.K[1] = a13;
                    object4 = com.monmmo.client.z.g.o.a(f2, objectRef, 0.0f, 4, null);
                    List dgSortCells = bh.a.b((com.monmmo.client.z.l.a)object4, 3);
                    a9 = (com.monmmo.client.z.l.a)dgSortCells.get(0);
                    a6 = (com.monmmo.client.z.l.a)dgSortCells.get(1);
                    a5 = (com.monmmo.client.z.l.a)dgSortCells.get(2);
                    a8 = a6;
                    a4 = bh.a.a(a9, Math.min(2.0f, a9.c() / 8.0f));
                    o2 = this;
                    l3 = l2;
                    a3 = a4;
                    string = this.c().b();
                    if (string == null) break block17;
                    String string5 = string;
                    if (((CharSequence)string5).length() > 0) {
                        c2 = string5.charAt(0);
                        a7 = a3;
                        l4 = l3;
                        o3 = o2;
                        boolean bl2 = false;
                        char c3 = Character.toUpperCase(c2);
                        o2 = o3;
                        l3 = l4;
                        a3 = a7;
                        c2 = c3;
                        object = string5;
                        int n4 = 1;
                        String string6 = ((String)object).substring(n4);
                        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"");
                        object = string6;
                        string2 = c2 + (String)object;
                    } else {
                        string2 = string = string5;
                    }
                    if (string2 != null) break block18;
                }
                string = "All types";
            }
            o2.a(l3, a3, string, db2, this.H == c_.b, this.c().b(), arg_0 -> com.monmmo.client.z.g.o.b(this, (com.monmmo.client.z.l.a)arg_0));
            object2 = bh.a.a(a6, Math.min(2.0f, a6.c() / 8.0f));
            com.monmmo.client.z.g.o.a(this, l2, (com.monmmo.client.z.l.a)object2, this.c().e() == com.monmmo.client.z.e.b$e.a ? "Sort" : this.c().e().a(), db2, this.H == c_.c, null, arg_0 -> com.monmmo.client.z.g.o.c(this, (com.monmmo.client.z.l.a)arg_0), 32, null);
            this.a(l2, a5, CollectionsKt.listOf((Object)"Reset"), db2, -1, arg_0 -> com.monmmo.client.z.g.o.b(this, ((Number)arg_0).intValue()));
            this.K[2] = a4;
            this.K[3] = (com.monmmo.client.z.l.a)object2;
            this.K[5] = a5;
            float f6 = ((com.monmmo.client.z.l.a)objectRef.element).d() > f2 * 4.0f ? f2 * 1.5f : 0.0f;
            Pair pair = bh.a.d((com.monmmo.client.z.l.a)objectRef.element, f6);
            com.monmmo.client.z.l.a a14 = (com.monmmo.client.z.l.a)pair.getFirst();
            object = (com.monmmo.client.z.l.a)bh.a.c((com.monmmo.client.z.l.a)pair.getSecond(), db2.e() / 2.0f).getSecond();
            List list = this.p();
            if (list.isEmpty()) {
                com.monmmo.client.z.g.o.a(this, l2, (com.monmmo.client.z.l.a)object, "No matches. Reset filters to browse.", db2, true, false, 32, null);
            } else if (((com.monmmo.client.z.l.a)object).d() >= l2.a(db2.H())) {
                ay ay2 = dr.a.a(l2, dt2, this.q, (com.monmmo.client.z.l.a)object, this.r, list.size(), com.monmmo.client.z.g.r.a.a(db2) * 1.34f, com.monmmo.client.z.g.r.a.b(db2) * 1.22f, db2, arg_0 -> com.monmmo.client.z.g.o.a(this, list, ((Number)arg_0).intValue()), (arg_0, arg_1) -> com.monmmo.client.z.g.o.a(this, l2, list, db2, ((Number)arg_0).intValue(), (com.monmmo.client.z.l.a)arg_1));
                boolean bl3 = this.v != ay2.a();
                this.v = ay2.a();
                if (this.w || bl3) {
                    this.D();
                    this.w = false;
                }
            }
            if (a14.d() > 0.0f) {
                this.a(l2, a14, d2, db2);
            }
            com.monmmo.client.z.l.a a15 = (com.monmmo.client.z.l.a)ArraysKt.getOrNull((Object[])this.K, (int)this.A);
            if (a15 == null) break block19;
            com.monmmo.client.z.l.a a16 = a15;
            boolean bl4 = false;
            this.a(l2, a16, this.d.i(), 2.0f * this.c(db2));
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, int n2, db db2) {
        float f2;
        com.monmmo.client.z.l.a a3 = bh.a.b(a2, Math.min(2.0f, a2.d() / 8.0f));
        boolean bl2 = this.c().a(n2);
        boolean bl3 = this.b.c(com.monmmo.baker.k.a.c(n2));
        boolean bl4 = n2 == this.o();
        dr.a.a(l2, this.q, a3, db2, bl4);
        float dgScale = this.c(db2);
        if (bl4) {
            l2.a(DG_ACCENT_SOFT, a3.a() + 1.0f, a3.b() + 1.0f, Math.max(a3.c() - 2.0f, 1.0f), Math.max(a3.d() - 2.0f, 1.0f), 7.0f * dgScale);
            this.a(l2, a3, DG_ACCENT_BRIGHT, 2.2f * dgScale);
            dgCornerBrackets(l2, a3.a() + 4.0f * dgScale, a3.b() + 4.0f * dgScale, a3.c() - 8.0f * dgScale, a3.d() - 8.0f * dgScale, 10.0f * dgScale, 1.6f * dgScale, DG_ACCENT_BRIGHT);
        } else if (bl3) {
            this.a(l2, a3, DG_ACCENT_DIM, 1.0f * dgScale);
        } else {
            this.a(l2, a3, DG_BORDER, 0.9f * dgScale);
        }
        float f3 = l2.a(db2.H());
        float f4 = a3.d() >= f3 * 2.2f ? f3 : 0.0f;
        float f5 = RangesKt.coerceAtLeast((float)(Math.min(a3.c(), a3.d() - f4) - 8.0f * this.c(db2)), (float)0.0f);
        if (f5 > 0.0f) {
            f2 = a3.a() + (a3.c() - f5) / 2.0f;
            float f6 = a3.b() + f4 + (a3.d() - f4 - f5) / 2.0f;
            if (bl2) {
                l2.a(com.monmmo.client.z.m.a(this.c, n2, false, 2, null), f2, f6, f5, f5);
            } else {
                TextureRegion textureRegion = this.F();
                if (textureRegion != null) {
                    TextureRegion textureRegion2 = textureRegion;
                    boolean bl5 = false;
                    l2.a(textureRegion2, f2, f6, f5, f5, W);
                }
            }
        }
        if (f4 > 0.0f) {
            com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a(), a3.b(), a3.c(), f4);
            l2.c(bl4 ? Color.WHITE : (bl2 ? DG_TEXT : DG_MUTED), "#" + StringsKt.padStart((String)String.valueOf(com.monmmo.baker.k.a.c(n2)), (int)3, (char)'0'), a3.a() + a3.c() / 2.0f, dj.a.a(l2, a4, db2.H()), db2.H());
        }
        if (bl3) {
            Texture texture;
            f2 = Math.min(10.0f * this.c(db2), a3.c() / 4.0f);
            Texture texture2 = texture = this.c.d().b("party/member-ball");
            if (texture2 != null) {
                l2.a(texture2, a3.f() - f2 - 3.0f, a3.e() - f2 - 3.0f, f2, f2);
            } else {
                l2.a(U, a3.f() - f2 - 3.0f, a3.e() - f2 - 3.0f, f2, f2, f2 * 0.5f);
            }
        } else if (bl2) {
            f2 = Math.min(11.0f * dgScale, a3.c() / 4.0f);
            dgEye(l2, a3.f() - f2 * 0.55f - 3.0f, a3.e() - f2 * 0.55f - 3.0f, f2 * 1.35f, DG_ACCENT_BRIGHT);
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, com.monmmo.client.z.e.b$d d2, db db2) {
        List list = bh.a.b(a2, 2);
        if (list.size() < 2) {
            return;
        }
        this.a(l2, bh.a.a((com.monmmo.client.z.l.a)list.get(0), 3.0f), "Seen:", d2.b(), d2.a(), DG_ACCENT, db2);
        this.a(l2, bh.a.a((com.monmmo.client.z.l.a)list.get(1), 3.0f), "Caught:", d2.c(), d2.a(), DG_ACCENT_BRIGHT, db2);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, String string, int n2, int n3, Color color, db db2) {
        float f2 = l2.a(db2.H());
        if (a2.d() < f2) {
            return;
        }
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a(), a2.e() - f2, a2.c(), f2);
        float f3 = dj.a.a(l2, a3, db2.H());
        l2.a(DG_MUTED, string, a3.a(), f3, db2.H());
        l2.b(DG_TEXT, n2 + " / " + n3, a3.f(), f3, db2.H());
        float f4 = Math.min(5.0f * this.c(db2), (a2.d() - f2) * 0.5f);
        float f5 = a3.b() - f4 - 2.0f;
        if (f4 <= 0.0f || f5 < a2.b()) {
            return;
        }
        l2.a(DG_TRACK, a2.a(), f5, a2.c(), f4, f4 * 0.5f);
        float f6 = n3 > 0 ? RangesKt.coerceIn((float)((float)n2 / (float)n3), (float)0.0f, (float)1.0f) : 0.0f;
        l2.a(color, a2.a(), f5, a2.c() * f6, f4, f4 * 0.5f);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, dt dt2, db db2, boolean bl2) {
        com.monmmo.client.z.l.a a3;
        com.monmmo.client.z.l.a a4;
        com.monmmo.client.z.l.a a5;
        Object object;
        Object object2;
        Object[] objectArray;
        boolean bl3;
        float f2;
        Ref.ObjectRef objectRef;
        block21: {
            Object object3;
            com.monmmo.client.z.l.a a6;
            l l3;
            o o2;
            float f3;
            boolean bl4;
            block23: {
                block22: {
                    float f4;
                    objectRef = new Ref.ObjectRef();
                    objectRef.element = a2;
                    f2 = this.b(l2, db2);
                    com.monmmo.client.z.l.a a7 = com.monmmo.client.z.g.o.b(f2, objectRef, 0.0f, 4, null);
                    Pair pair = bh.a.e(a7, Math.min(100.0f * this.c(db2), a7.c() * 0.35f));
                    com.monmmo.client.z.l.a a8 = (com.monmmo.client.z.l.a)pair.component1();
                    com.monmmo.client.z.l.a a9 = (com.monmmo.client.z.l.a)pair.component2();
                    this.a(l2, a8, CollectionsKt.listOf((Object)(bl2 ? "< Index" : "< Back")), db2, -1, arg_0 -> com.monmmo.client.z.g.o.c(this, ((Number)arg_0).intValue()));
                    com.monmmo.client.z.l.a a10 = new com.monmmo.client.z.l.a(a9.a(), a9.b(), RangesKt.coerceAtLeast((float)(a9.c() - this.L), (float)0.0f), a9.d());
                    com.monmmo.client.z.l.a a11 = (com.monmmo.client.z.l.a)bh.a.f(a10, Math.min(174.0f * this.c(db2), a10.c())).component1();
                    Object[] objectArray2 = new String[]{"<", ">", "Cry"};
                    this.a(l2, a11, CollectionsKt.listOf((Object[])objectArray2), db2, -1, arg_0 -> com.monmmo.client.z.g.o.d(this, ((Number)arg_0).intValue()));
                    bl3 = this.c().a(this.o());
                    if (a2.d() >= f2 * 7.0f) {
                        float f5 = l2.a(db2.H());
                        float f6 = db2.e() * 2.0f + Math.min(db2.f(), f5 * 1.45f) + l2.a(db2.G() * 1.35f) + db2.e();
                        f4 = RangesKt.coerceAtMost((float)RangesKt.coerceAtLeast((float)(((com.monmmo.client.z.l.a)objectRef.element).d() * 0.3f), (float)Math.min(f6, ((com.monmmo.client.z.l.a)objectRef.element).d() * 0.5f)), (float)Math.max(168.0f * this.c(db2), f6));
                    } else {
                        f4 = 0.0f;
                    }
                    float f7 = f4;
                    com.monmmo.client.z.l.a a12 = com.monmmo.client.z.g.o.b(f2, objectRef, f7);
                    this.a(l2, a12, db2, bl3);
                    int n2 = a2.c() < 430.0f * this.c(db2) ? 2 : 1;
                    com.monmmo.client.z.l.a a13 = com.monmmo.client.z.g.o.b(f2, objectRef, f2 * (float)n2);
                    this.a(l2, a13, db2, n2);
                    if (this.D != com.monmmo.client.z.g.p.b && this.D != com.monmmo.client.z.g.p.d) break block21;
                    com.monmmo.client.z.l.a areaRect = com.monmmo.client.z.g.o.b(f2, objectRef, 0.0f, 4, null);
                    bl4 = this.D == com.monmmo.client.z.g.p.d && this.i != null && bl3;
                    Pair object2Pair = a.a(areaRect.c(), this.c(db2), bl4);
                    float f8 = ((Number)object2Pair.component1()).floatValue();
                    f3 = ((Number)object2Pair.component2()).floatValue();
                    Pair objectPair = bh.a.e(areaRect, f8);
                    a5 = (com.monmmo.client.z.l.a)objectPair.component1();
                    a4 = (com.monmmo.client.z.l.a)objectPair.component2();
                    o2 = this;
                    l3 = l2;
                    a6 = bh.a.b(a5, 2.0f);
                    object3 = this.G;
                    if (object3 == null) break block22;
                    Integer n3 = (Integer)object3;
                    aa.a a14 = aa.a;
                    int n4 = ((Number)n3).intValue();
                    com.monmmo.client.z.l.a a15 = a6;
                    l l4 = l3;
                    o o3 = o2;
                    boolean bl5 = false;
                    String string = a14.a(n4);
                    o2 = o3;
                    l3 = l4;
                    a6 = a15;
                    String string2 = string;
                    object3 = string2;
                    if (string2 != null) break block23;
                }
                object3 = "All regions";
            }
            com.monmmo.client.z.g.o.a(o2, l3, a6, (String)object3, db2, this.H == c_.d, null, arg_0 -> com.monmmo.client.z.g.o.d(this, (com.monmmo.client.z.l.a)arg_0), 32, null);
            if (bl4) {
                a3 = (com.monmmo.client.z.l.a)bh.a.e(a4, f3).getFirst();
                this.a(l2, a3, CollectionsKt.listOf((Object)"Area map"), db2, -1, arg_0 -> com.monmmo.client.z.g.o.e(this, ((Number)arg_0).intValue()));
            }
        }
        if (this.D == com.monmmo.client.z.g.p.e && bl3 && this.c().b(this.o())) {
            objectArray = new String[]{this.F ? "Back" : "Front", this.E ? "Shiny" : "Normal"};
            this.a(l2, com.monmmo.client.z.g.o.b(f2, objectRef, 0.0f, 4, null), CollectionsKt.listOf((Object[])objectArray), db2, -1, arg_0 -> com.monmmo.client.z.g.o.f(this, ((Number)arg_0).intValue()));
        }
        Pair splitArr = bh.a.d((com.monmmo.client.z.l.a)objectRef.element, Math.min(db2.f(), ((com.monmmo.client.z.l.a)objectRef.element).d() * 0.12f));
        Integer n5 = (Integer)CollectionsKt.getOrNull((List)this.K(), (int)this.B);
        object2 = (com.monmmo.client.z.l.a)bh.a.c((com.monmmo.client.z.l.a)splitArr.getSecond(), db2.e() / 2.0f).getSecond();
        boolean dgMaskedOverview = this.D == com.monmmo.client.z.g.p.a && !this.c().b(this.o());
        if (dgMaskedOverview) {
            this.dgOverviewBody(l2, (com.monmmo.client.z.l.a)object2, db2);
        } else {
            this.z().a(l2, dt2, this.q, (com.monmmo.client.z.l.a)object2, this.s, this.z().a(this.o(), this.D, this.G), this.d, db2, n5, arg_0 -> com.monmmo.client.z.g.o.g(this, ((Number)arg_0).intValue()));
        }
        boolean bl6 = cy.a.b();
        String string;
        switch (mapP(this.D)) {
            case 1:
                string = bl6 ? "Tap a Pokemon to follow it  /  B: index" : "Up/Down: select  /  A: follow  /  B: index";
                break;
            case 2:
                string = bl6 ? "Front / Back and Normal / Shiny above  /  B: index" : "A: cycle preview  /  L/R: tabs  /  B: index";
                break;
            case 3:
                if (this.i == null) {
                    string = bl6 ? "Region above  /  drag to scroll  /  B: index" : "A: region  /  L/R: tabs  /  B: index";
                } else {
                    string = bl6 ? "Region / Area map above  /  B: index" : "A: area map  /  L/R: tabs  /  B: index";
                }
                break;
            case 4:
                string = bl6 ? "Region above  /  drag to scroll  /  B: index" : "A: region  /  L/R: tabs  /  B: index";
                break;
            default:
                string = bl6 ? "Tabs above  /  drag to scroll  /  B: index" : "L/R: tabs  /  Up/Down: scroll  /  B: index";
                break;
        }
        object = this.n();
        if (object != null && ((com.monmmo.client.z.l.a)splitArr.getFirst()).c() > 500.0f * this.c(db2)) {
            Pair splitPair = bh.a.f((com.monmmo.client.z.l.a)splitArr.getFirst(), 128.0f * this.c(db2));
            a4 = (com.monmmo.client.z.l.a)splitPair.component1();
            a3 = (com.monmmo.client.z.l.a)splitPair.component2();
            com.monmmo.client.z.g.o.a(this, l2, a3, string, db2, true, false, 32, null);
            com.monmmo.client.z.g.o.a(this, l2, a4, (String)object, db2, true, false, 32, null);
        } else {
            com.monmmo.client.z.g.o.a(this, l2, (com.monmmo.client.z.l.a)splitArr.getFirst(), string, db2, true, false, 32, null);
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, db db2, boolean bl2) {
        String string;
        Object object;
        int n2;
        List list;
        float f2 = l2.a(db2.H());
        if (a2.d() < f2) {
            return;
        }
        if (bl2 && this.c().b(this.o())) {
            com.monmmo.client.z.m$d d2 = (com.monmmo.client.z.m$d)this.c.a().get(this.o());
            list = d2 != null ? d2.c() : null;
            if (list == null) {
                list = CollectionsKt.emptyList();
            }
        } else {
            list = CollectionsKt.emptyList();
        }
        List list2 = list;
        float f3 = Math.min(a2.d(), a2.c() * 0.38f);
        Pair pair = bh.a.e(a2, f3);
        com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)pair.component1();
        com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)pair.component2();
        float dgScale = this.c(db2);
        l2.a(DG_CARD, DG_BORDER, a2.a(), a2.b(), a2.c(), a2.d(), 12.0f * dgScale, 1.05f);
        com.monmmo.client.z.l.a a5 = bh.a.b(a3, 4.0f);
        l2.a(new Color(0.070f, 0.095f, 0.185f, 0.95f), a5.a(), a5.b(), a5.c(), a5.d(), 10.0f * dgScale);
        if (!((Collection)list2).isEmpty()) {
            ff ff2 = com.monmmo.client.z.e.e.a.a((String)CollectionsKt.first((List)list2));
            l2.a(new Color(DG_ACCENT.r, DG_ACCENT.g, DG_ACCENT.b, 0.25f), a5.a() + 2.0f, a5.b() + 2.0f, Math.max(a5.c() - 4.0f, 1.0f), a5.d() * 0.42f, 8.0f * dgScale);
            l2.a(new Color(DG_ACCENT.r, DG_ACCENT.g, DG_ACCENT.b, 0.10f), a5.a() + 2.0f, a5.b() + a5.d() * 0.42f, Math.max(a5.c() - 4.0f, 1.0f), a5.d() * 0.22f, 4.0f * dgScale);
        }
        this.a(l2, a5, DG_ACCENT_BRIGHT, 1.35f * dgScale);
        l2.a(new Color(DG_ACCENT.r, DG_ACCENT.g, DG_ACCENT.b, 0.20f), a3.a() + a3.c() * 0.16f, a3.b() + a3.d() * 0.06f, a3.c() * 0.68f, a3.d() * 0.24f, a3.d() * 0.12f);
        dgCornerBrackets(l2, a5.a() + 5.0f * dgScale, a5.b() + 5.0f * dgScale, a5.c() - 10.0f * dgScale, a5.d() - 10.0f * dgScale, 16.0f * dgScale, 1.8f * dgScale, DG_ACCENT_BRIGHT);
        boolean bl3 = this.c().b(this.o());
        Texture texture = bl2 ? (Texture)this.f.invoke((Object)this.o(), (Object)(this.E && bl3), (Object)(this.F && bl3)) : null;
        Texture texture2 = bl2 ? com.monmmo.client.z.m.a(this.c, this.o(), false, 2, null) : null;
        Texture texture3 = texture;
        if (texture3 == null) {
            texture3 = texture2;
        }
        Texture texture4 = texture3;
        float f4 = 6.0f;
        if (texture4 != null) {
            float f5 = RangesKt.coerceAtLeast((float)(a3.c() - f4 * 2.0f), (float)0.0f);
            float var18_21 = RangesKt.coerceAtLeast((float)(a3.d() - f4 * 2.0f), (float)0.0f);
            float f6 = Math.min(f5 / (float)texture4.getWidth(), var18_21 / (float)texture4.getHeight());
            l2.a(texture4, a3.a() + (a3.c() - (float)texture4.getWidth() * f6) / 2.0f, a3.b() + (a3.d() - (float)texture4.getHeight() * f6) / 2.0f, (float)texture4.getWidth() * f6, (float)texture4.getHeight() * f6);
        } else if (!bl2) {
            TextureRegion textureRegion = this.F();
            float var18_21 = RangesKt.coerceAtLeast((float)(Math.min(a3.c(), a3.d()) - f4 * 2.0f), (float)0.0f);
            TextureRegion textureRegion2 = textureRegion;
            if (textureRegion2 != null) {
                l2.a(textureRegion2, a3.a() + (a3.c() - var18_21) / 2.0f, a3.b() + (a3.d() - var18_21) / 2.0f, var18_21, var18_21, W);
            } else {
                com.monmmo.client.z.g.o.a(this, l2, a3, "???", db2, false, true, 16, null);
            }
        } else {
            com.monmmo.client.z.g.o.a(this, l2, a3, "#" + com.monmmo.baker.k.a.c(this.o()), db2, false, true, 16, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = bh.a.b(a4, Math.min(db2.e(), a4.d() / 8.0f));
        Integer n3 = this.c().d();
        if (n3 != null) {
            int n4 = ((Number)n3).intValue();
            boolean bl4 = false;
            Object object2 = this.n.a(com.monmmo.baker.k.a.c(this.o()));
            if (object2 != null && (object2 = ((com.monmmo.client.z.e.c$f)object2).k()) != null && (object2 = (Integer)((Map)object2).get(n4)) != null) {
                n2 = ((Number)object2).intValue();
                boolean bl5 = false;
                object = "  \u00b7  " + aa.a.a(n4) + " #" + StringsKt.padStart((String)String.valueOf(n2), (int)3, (char)'0');
            } else {
                object = null;
            }
        } else {
            object = null;
        }
        String string2 = object != null ? (String)object : "";
        String string3 = "#" + StringsKt.padStart((String)String.valueOf(com.monmmo.baker.k.a.c(this.o())), (int)3, (char)'0') + " National" + string2;
        float f7 = Math.min(db2.f(), f2 * 1.45f);
        float f8 = f2 * 1.7f;
        float f9 = db2.G() * (a2.c() >= 480.0f * this.c(db2) ? 1.65f : 1.35f);
        int n5 = n2 = ((com.monmmo.client.z.l.a)objectRef.element).d() < f7 + l2.a(f9) + db2.e() + f8 ? 1 : 0;
        if (n2 != 0) {
            f9 = db2.G() * 1.35f;
        }
        Pair pair2 = bh.a.c((com.monmmo.client.z.l.a)objectRef.element, f7);
        objectRef.element = pair2.getSecond();
        if (n2 != 0) {
            float f10 = RangesKt.coerceAtMost((float)(l2.a(string3, db2.H()) + db2.e()), (float)((com.monmmo.client.z.l.a)pair2.getFirst()).c());
            this.a(l2, new com.monmmo.client.z.l.a(((com.monmmo.client.z.l.a)pair2.getFirst()).a(), ((com.monmmo.client.z.l.a)pair2.getFirst()).b(), f10, ((com.monmmo.client.z.l.a)pair2.getFirst()).d()), string3, db2, true, true);
            this.a(l2, new com.monmmo.client.z.l.a(((com.monmmo.client.z.l.a)pair2.getFirst()).a() + f10, ((com.monmmo.client.z.l.a)pair2.getFirst()).b(), RangesKt.coerceAtLeast((float)(((com.monmmo.client.z.l.a)pair2.getFirst()).c() - f10), (float)0.0f), ((com.monmmo.client.z.l.a)pair2.getFirst()).d()), bl2, list2, db2);
        } else {
            this.a(l2, (com.monmmo.client.z.l.a)pair2.getFirst(), string3, db2, true, true);
        }
        Pair pair3 = bh.a.c((com.monmmo.client.z.l.a)objectRef.element, l2.a(f9) + db2.e());
        objectRef.element = pair3.getSecond();
        if (((com.monmmo.client.z.l.a)pair3.getFirst()).d() >= l2.a(f9)) {
            l2.a(DG_TEXT, l2.a(bl2 ? this.c.c(this.o()) : "Unknown Pok\u00e9mon", ((com.monmmo.client.z.l.a)pair3.getFirst()).c(), f9), ((com.monmmo.client.z.l.a)pair3.getFirst()).a(), dj.a.a(l2, (com.monmmo.client.z.l.a)pair3.getFirst(), f9), f9);
        }
        if (n2 == 0) {
            Pair pair4 = bh.a.c((com.monmmo.client.z.l.a)objectRef.element, f8);
            objectRef.element = pair4.getSecond();
            this.a(l2, (com.monmmo.client.z.l.a)pair4.getFirst(), bl2, list2, db2);
        }
        if (this.D == com.monmmo.client.z.g.p.e && bl2 && texture == null) {
            com.monmmo.client.z.g.o.a(objectRef, db2, f2, this, l2, "Preview unavailable", false, 64, null);
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, boolean bl2, List list, db db2) {
        float f2 = db2.H();
        this.O = 0;
        this.P = CollectionsKt.emptyList();
        if (a2.d() < l2.a(f2) || a2.c() < db2.e() * 4.0f) {
            return;
        }
        boolean caught = this.b.c(this.o());
        String string = caught ? "CAUGHT" : (bl2 ? "SEEN" : "UNKNOWN");
        float s = this.c(db2);
        float padX = 8.0f * s;
        float eyeSize = l2.a(f2) * 0.92f;
        boolean withEye = !caught && bl2;
        float f5 = Math.min(l2.a(string, f2) + padX * 2.0f + (withEye ? eyeSize + 5.0f * s : 0.0f), a2.c());
        float h = Math.min(a2.d() - 4.0f, l2.a(f2) + db2.e() * 0.55f);
        float y = a2.e() - 2.0f - h;
        l2.a(caught ? DG_ACCENT_FILL : DG_ACCENT_SOFT, DG_ACCENT_BRIGHT, a2.a(), y, f5, h, h * 0.34f, 1.1f * s);
        float tx = a2.a() + padX;
        float baseline = dj.a.a(l2, new com.monmmo.client.z.l.a(a2.a(), y, f5, h), f2);
        if (withEye) {
            dgEye(l2, tx + eyeSize * 0.5f, y + h * 0.5f, eyeSize, DG_ACCENT_BRIGHT);
            tx += eyeSize + 5.0f * s;
        }
        l2.a(caught ? Color.WHITE : DG_ACCENT_BRIGHT, string, tx, baseline, f2);
        this.O = 1;
        this.P = CollectionsKt.listOf((Object)string);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, db db2, int n2) {
        int n3 = n2 == 1 ? com.monmmo.client.z.g.p.b().size() : 3;
        for (int i2 = 0; i2 < n2; ++i2) {
            com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a(), a2.e() - (float)(i2 + 1) * a2.d() / (float)n2, a2.c(), a2.d() / (float)n2);
            List list = CollectionsKt.take((Iterable)CollectionsKt.drop((Iterable)((Iterable)com.monmmo.client.z.g.p.b()), (int)(i2 * n3)), (int)n3);
            Iterator iterator = ((Iterable)bh.a.b(a3, list.size())).iterator();
            int n4 = 0;
            while (iterator.hasNext()) {
                int n5 = n4++;
                com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)iterator.next();
                p p2 = (p)((Object)list.get(n5));
                if (a4.d() < l2.a(db2.H())) continue;
                boolean selected = p2 == this.D;
                float tabFont = db2.H() * 1.15f;
                l2.c(selected ? DG_ACCENT_BRIGHT : DG_MUTED, p2.a(), a4.a() + a4.c() * 0.5f, dj.a.a(l2, a4, tabFont), tabFont);
                if (selected) {
                    float barH = Math.min(3.0f * this.c(db2), Math.max(1.0f, a4.d() * 0.18f));
                    l2.a(DG_ACCENT_BRIGHT, a4.a() + a4.c() * 0.10f, a4.b() + 0.5f, Math.max(a4.c() * 0.80f, 1.0f), barH, barH * 0.5f);
                }
                this.q.a(a4, (arg_0, arg_1) -> com.monmmo.client.z.g.o.a(this, p2, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
            }
        }
        l2.a(DG_BORDER, a2.a() + 6.0f, a2.b(), Math.max(a2.c() - 12.0f, 1.0f), 1.0f, 0.5f);
    }

    private final void a(c_ c2, com.monmmo.client.z.l.a a2) {
        if (this.H == c2) {
            this.H = null;
            return;
        }
        this.H = c2;
        this.I = a2;
    }

    private final List E() {
        int n2 = this.c().g();
        if (n2 != this.Q) {
            Map<?, ?> object2Map = this.c.a();
            com.monmmo.client.z.e.b b2 = this.c();
            o o2 = this;
            boolean bl2 = false;
            Object object3 = new LinkedHashMap();
            for (Map.Entry<?, ?> object4 : object2Map.entrySet()) {
                int e2 = ((Number)object4.getKey()).intValue();
                boolean object6 = false;
                if (!b2.b(e2)) continue;
                ((HashMap)object3).put(object4.getKey(), object4.getValue());
            }
            Iterable object5 = ((Map)object3).values();
            boolean bl4 = false;
            object3 = new ArrayList();
            boolean bl5 = false;
            Iterator iterator = object5.iterator();
            while (iterator.hasNext()) {
                Object t2 = iterator.next();
                Object object = (com.monmmo.client.z.m$d)t2;
                boolean bl3 = false;
                object = ((com.monmmo.client.z.m$d)object).c();
                CollectionsKt.addAll((Collection)object3, (Iterable)object);
            }
            o2.R = CollectionsKt.sorted((Iterable)CollectionsKt.distinct((Iterable)((List)object3)));
            this.Q = n2;
        }
        return this.R;
    }

    /*
     * Unable to fully structure code
     */
    private final List a(c_ var1_1) {
        switch (var1_1.ordinal() + 1) {
            case 1: {
                List<Integer> items = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)null), (Iterable)this.c().h());
                List<b > res = new ArrayList<b >(items.size());
                for (Integer id : items) {
                    String label = id != null ? aa.a.a(id.intValue()) : null;
                    if (label == null) label = "National";
                    final Integer cap = id;
                    res.add(new b(label, null, Intrinsics.areEqual((Object)this.c().d(), (Object)id), () -> com.monmmo.client.z.g.o.a(this, cap)));
                }
                return res;
            }
            case 2: {
                List<String> items = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)null), (Iterable)this.E());
                List<b > res = new ArrayList<b >(items.size());
                for (String t : items) {
                    String label;
                    if (t != null && t.length() > 0) {
                        label = Character.toUpperCase(t.charAt(0)) + t.substring(1);
                    } else if (t != null) {
                        label = t;
                    } else {
                        label = "All types";
                    }
                    final String cap = t;
                    res.add(new b(label, t, Intrinsics.areEqual((Object)this.c().b(), (Object)t), () -> com.monmmo.client.z.g.o.a(this, cap)));
                }
                return res;
            }
            case 3: {
                List<b > res = new ArrayList<b >();
                for (Object obj : (Iterable)com.monmmo.client.z.e.b$e.b()) {
                    final com.monmmo.client.z.e.b$e entry = (com.monmmo.client.z.e.b$e)obj;
                    res.add(new b(entry.a(), null, this.c().e() == entry, () -> com.monmmo.client.z.g.o.a(this, entry)));
                }
                return res;
            }
            case 4: {
                List items = CollectionsKt.listOf((Object[])new Integer[]{null, 0, 4, 1, 3, 2});
                List<b > res = new ArrayList<b >(items.size());
                for (Object obj : items) {
                    Integer id = (Integer)obj;
                    String label = id != null ? aa.a.a(id.intValue()) : null;
                    if (label == null) label = "All regions";
                    final Integer cap = id;
                    res.add(new b(label, null, Intrinsics.areEqual((Object)this.G, (Object)id), () -> com.monmmo.client.z.g.o.b(this, cap)));
                }
                return res;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, String string, db db2, boolean bl2, String string2, Function1 function1) {
        float f2;
        Texture texture;
        float f3 = db2.H();
        if (a2.d() < l2.a(f3) || a2.c() < 20.0f) {
            return;
        }
        dr.a.a(l2, this.q, a2, db2);
        if (bl2) {
            dr.a.a(l2, this.q, a2, db2, true);
        }
        float f4 = dj.a.a(l2, a2, f3);
        float f5 = a2.a() + 6.0f;
        String string3 = string2;
        texture = null;
        if (string3 != null) {
            String string4 = string3;
            boolean bl3 = false;
            String string5 = string4;
            Locale locale = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"");
            String string6 = string5.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"");
            texture = this.c.a(string6);
        }
        if (texture != null) {
            f2 = Math.min(a2.d() * 0.6f, a2.c() * 0.2f);
            l2.a(texture, f5, a2.b() + (a2.d() - f2) / 2.0f, f2 * 2.0f, f2);
            f5 += f2 * 2.0f + 4.0f;
        }
        f2 = 16.0f;
        l2.a(bl2 ? Color.WHITE : this.d.g(), l2.a(string, RangesKt.coerceAtLeast((float)(a2.f() - f2 - f5), (float)0.0f), f3), f5, f4, f3);
        this.a(l2, bl2 ? Color.WHITE : this.d.h(), a2.f() - 9.0f, a2.b() + a2.d() / 2.0f);
        this.q.a(a2, (arg_0, arg_1) -> com.monmmo.client.z.g.o.a(this, function1, a2, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
    }

    static /* synthetic */ void a(o o2, l l2, com.monmmo.client.z.l.a a2, String string, db db2, boolean bl2, String string2, Function1 function1, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            string2 = null;
        }
        o2.a(l2, a2, string, db2, bl2, string2, function1);
    }

    private final void a(l l2, Color color, float f2, float f3) {
        for (int i2 = 0; i2 < 4; ++i2) {
            float f4 = 7.0f - 2.0f * (float)i2;
            l2.b(color, f2 - f4 / 2.0f, f3 + 1.5f - (float)i2, f4, 1.0f);
        }
    }

    private final void a(l l2, db db2, com.monmmo.client.z.l.a a2) {
        com.monmmo.client.z.l.a a3;
        c_ c2 = this.H;
        if (c2 == null) {
            o o2 = this;
            boolean bl2 = false;
            o2.J = null;
            return;
        }
        c_ c3 = c2;
        com.monmmo.client.z.l.a a4 = this.I;
        if (a4 == null) {
            o o3 = this;
            boolean bl3 = false;
            o3.H = null;
            o3.J = null;
            return;
        }
        com.monmmo.client.z.l.a a5 = a4;
        List list = this.a(c3);
        float f2 = db2.H();
        float f3 = this.b(l2, db2);
        int n2 = RangesKt.coerceAtLeast((int)((int)((a2.d() - 4.0f) / f3)), (int)1);
        int n3 = RangesKt.coerceAtLeast((int)((int)Math.ceil((float)list.size() / (float)n2)), (int)(list.size() > 8 ? 2 : 1));
        int n4 = RangesKt.coerceAtLeast((int)((int)(a2.c() / (110.0f * this.c(db2)))), (int)1);
        int n5 = RangesKt.coerceAtMost((int)n3, (int)n4);
        int n6 = RangesKt.coerceAtLeast((int)((int)Math.ceil((float)list.size() / (float)n5)), (int)1);
        float f4 = RangesKt.coerceAtMost((float)Math.max(a5.c(), 150.0f * this.c(db2)), (float)(a2.c() / (float)n5));
        float f5 = f4 * (float)n5;
        float f6 = RangesKt.coerceAtMost((float)((float)n6 * f3 + 4.0f), (float)a2.d());
        float f7 = RangesKt.coerceIn((float)a5.a(), (float)a2.a(), (float)RangesKt.coerceAtLeast((float)(a2.f() - f5), (float)a2.a()));
        float f8 = a5.b() - f6;
        if (f8 < a2.b()) {
            f8 = a5.e();
        }
        f8 = RangesKt.coerceIn((float)f8, (float)a2.b(), (float)RangesKt.coerceAtLeast((float)(a2.e() - f6), (float)a2.b()));
        this.J = a3 = new com.monmmo.client.z.l.a(f7, f8, f5, f6);
        l2.a(this.q.a(0.068f, 0.084f, 0.172f, 0.96f), a3.a(), a3.b(), a3.c(), a3.d(), 8.0f);
        this.a(l2, a3, this.q.a(db2, db2.l() * 2.0f), 1.0f);
        this.q.a(a3, (arg_0, arg_1) -> com.monmmo.client.z.g.o.a(((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
        Iterator iterator = ((Iterable)list).iterator();
        int n7 = 0;
        while (iterator.hasNext()) {
            int n8 = n7++;
            b b2 = (b)iterator.next();
            int n9 = n8 / n6;
            int n10 = n8 % n6;
            com.monmmo.client.z.l.a a6 = new com.monmmo.client.z.l.a(a3.a() + (float)n9 * f4, a3.e() - 2.0f - (float)(n10 + 1) * f3, f4, f3);
            if (a6.b() < a3.b() - 0.5f) continue;
            dr.a.a(l2, this.q, a6, db2, b2.c());
            com.monmmo.client.z.l.a a7 = bh.a.a(a6, 6.0f);
            float f9 = 0.0f;
            f9 = a7.a();
            String string = b2.b();
            if (string != null) {
                String string2 = string;
                boolean bl4 = false;
                String string3 = string2;
                Locale locale = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"");
                String string4 = string3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"");
                Texture texture = this.c.a(string4);
                if (texture != null) {
                    float f10 = a6.d() * 0.6f;
                    l2.a(texture, f9, a6.b() + (a6.d() - f10) / 2.0f, f10 * 2.0f, f10);
                    f9 += f10 * 2.0f + 4.0f;
                }
            }
            l2.a(b2.c() ? Color.WHITE : this.d.g(), l2.a(b2.a(), RangesKt.coerceAtLeast((float)(a7.f() - f9), (float)0.0f), f2), f9, dj.a.a(l2, a6, f2), f2);
            this.q.a(a6, (arg_0, arg_1) -> com.monmmo.client.z.g.o.a(b2, this, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, List list, db db2, int n2, Function1 function1) {
        if (a2.d() < l2.a(db2.H())) {
            return;
        }
        Iterator iterator = ((Iterable)bh.a.b(a2, list.size())).iterator();
        int n3 = 0;
        while (iterator.hasNext()) {
            int n4 = n3++;
            com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)iterator.next();
            com.monmmo.client.z.l.a a4 = bh.a.a(a3, Math.min(2.0f, a3.c() / 8.0f));
            String dgLabel = (String)list.get(n4);
            boolean dgSelected = n4 == n2;
            float dgScale = this.c(db2);
            float dgFont = db2.H() * 1.08f;
            if (dgSelected) {
                l2.a(DG_ACCENT_FILL, DG_ACCENT_BRIGHT, a4.a(), a4.b(), a4.c(), a4.d(), 7.0f * dgScale, 1.15f * dgScale);
            } else {
                l2.a(DG_CARD, DG_BORDER, a4.a(), a4.b(), a4.c(), a4.d(), 7.0f * dgScale, 0.9f * dgScale);
            }
            float dgIcon = Math.min(a4.d() * 0.52f, 15.0f * dgScale);
            boolean hasIcon = dgLabel.equals("All") || dgLabel.equals("Seen") || dgLabel.equals("Caught") || dgLabel.equals("Missing");
            float dgTextW = l2.a(dgLabel, dgFont);
            float dgGroupW = dgTextW + (hasIcon ? dgIcon + 5.0f * dgScale : 0.0f);
            float dgGx = a4.a() + Math.max(2.0f, (a4.c() - dgGroupW) * 0.5f);
            float dgCy = a4.b() + a4.d() * 0.5f;
            if (hasIcon) {
                Color dgIconColor = dgSelected ? DG_ACCENT_BRIGHT : DG_MUTED;
                if (dgLabel.equals("Seen")) {
                    dgEye(l2, dgGx + dgIcon * 0.5f, dgCy, dgIcon, dgIconColor);
                } else if (dgLabel.equals("Caught")) {
                    this.dgPokeball(l2, dgGx + dgIcon * 0.5f, dgCy, dgIcon, dgIconColor);
                } else if (dgLabel.equals("Missing")) {
                    dgWarning(l2, dgGx + dgIcon * 0.5f, dgCy, dgIcon, dgIconColor);
                } else {
                    float dgDot = dgIcon * 0.28f;
                    float dgGap = dgIcon * 0.16f;
                    float dgLeft = dgGx + dgIcon * 0.5f - dgDot - dgGap * 0.5f;
                    float dgTop = dgCy + dgGap * 0.5f;
                    for (int dgIy = 0; dgIy < 2; dgIy++) {
                        for (int dgIx = 0; dgIx < 2; dgIx++) {
                            l2.a(dgIconColor, dgLeft + dgIx * (dgDot + dgGap), dgTop - (dgIy + 1) * dgDot - dgIy * dgGap, dgDot, dgDot, dgDot * 0.28f);
                        }
                    }
                }
                dgGx += dgIcon + 5.0f * dgScale;
            }
            l2.a(dgSelected ? Color.WHITE : (hasIcon ? DG_TEXT : DG_MUTED), dgLabel, dgGx, dj.a.a(l2, a4, dgFont), dgFont);
            this.q.a(a4, (arg_0, arg_1) -> com.monmmo.client.z.g.o.a(this, function1, n4, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, String string, db db2, boolean bl2, boolean bl3) {
        float f2;
        float f3 = f2 = bl2 ? db2.H() : db2.G();
        if (a2.d() < l2.a(f2) || a2.c() <= 2.0f) {
            return;
        }
        l2.a(bl3 ? this.d.i() : this.d.g(), l2.a(string, RangesKt.coerceAtLeast((float)(a2.c() - 6.0f), (float)0.0f), f2), a2.a() + 3.0f, dj.a.a(l2, a2, f2), f2);
    }

    static /* synthetic */ void a(o o2, l l2, com.monmmo.client.z.l.a a2, String string, db db2, boolean bl2, boolean bl3, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x20) != 0) {
            bl3 = false;
        }
        o2.a(l2, a2, string, db2, bl2, bl3);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, Color color, float f2) {
        float f3 = Math.min(f2, Math.min(a2.c() / 2.0f, a2.d() / 2.0f));
        if (f3 <= 0.0f) {
            return;
        }
        l2.a(this.q.a(0.0f, 0.0f, 0.0f, 0.0f), color, a2.a(), a2.b(), a2.c(), a2.d(), 8.0f, f3);
    }

    private final TextureRegion F() {
        Texture texture = this.c.d().b("dex/unseen");
        if (texture == null) {
            return null;
        }
        Texture texture2 = texture;
        if (this.M != texture2) {
            this.M = texture2;
            this.N = new TextureRegion(texture2);
        }
        return this.N;
    }

    private final float c(db db2) {
        return db2.G() / db.a.a().G();
    }

    private final float b(l l2, db db2) {
        return Math.min(db2.f(), l2.a(db2.H()) + 16.0f * this.c(db2));
    }

    private final void G() {
        List list = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)null), (Iterable)this.E());
        int n2 = list.indexOf(this.c().b()) + 1;
        int n3 = list.size();
        int n4 = n2 % n3;
        this.c().b((String)list.get(n4 + (n3 & ((n4 ^ n3) & (n4 | -n4)) >> 31)));
        this.B();
    }

    private final void H() {
        EnumEntries enumEntries = com.monmmo.client.z.e.b$e.b();
        int n2 = this.c().e().ordinal() + 1;
        int n3 = enumEntries.size();
        int n4 = n2 % n3;
        this.c().a((com.monmmo.client.z.e.b$e)((Object)enumEntries.get(n4 + (n3 & ((n4 ^ n3) & (n4 | -n4)) >> 31))));
        this.B();
    }

    private final void I() {
        List list = CollectionsKt.plus((Collection)CollectionsKt.listOf((Object)null), (Iterable)this.c().h());
        int n2 = list.indexOf(this.c().d()) + 1;
        int n3 = list.size();
        int n4 = n2 % n3;
        this.c().a((Integer)list.get(n4 + (n3 & ((n4 ^ n3) & (n4 | -n4)) >> 31)));
        this.B();
    }

    private final void J() {
        Object[] objectArray = new Integer[]{null, 0, 4, 1, 3, 2};
        List list = CollectionsKt.listOf((Object[])objectArray);
        int n2 = list.indexOf(this.G) + 1;
        int n3 = list.size();
        int n4 = n2 % n3;
        this.a((Integer)list.get(n4 + (n3 & ((n4 ^ n3) & (n4 | -n4)) >> 31)));
    }

    private final void b(int n2) {
        List list = this.p();
        if (list.isEmpty()) {
            return;
        }
        int n3 = list.indexOf(this.o());
        this.a(((Number)list.get(n3 < 0 ? 0 : RangesKt.coerceIn((int)(n3 + n2), (int)0, (int)CollectionsKt.getLastIndex((List)list)))).intValue());
    }

    private final void d(int n2) {
        int n3 = this.D.ordinal() + n2;
        int n4 = com.monmmo.client.z.g.p.b().size();
        int n5 = n3 % n4;
        this.a((p)((Object)com.monmmo.client.z.g.p.b().get(n5 + (n4 & ((n5 ^ n4) & (n5 | -n5)) >> 31))));
    }

    private final List K() {
        List list;
        if (this.D == com.monmmo.client.z.g.p.c) {
            Iterable iterable = this.z().a(this.o(), this.D, this.G);
            boolean bl2 = false;
            Iterable iterable2 = iterable;
            Collection collection = new ArrayList();
            boolean bl3 = false;
            Iterable iterable3 = iterable2;
            boolean bl4 = false;
            Iterator iterator = iterable3.iterator();
            while (iterator.hasNext()) {
                com.monmmo.client.z.g.m$d d2 = (com.monmmo.client.z.g.m$d)iterator.next();
                Integer n2 = d2.d();
                if (n2 == null) continue;
                collection.add(n2);
            }
            list = CollectionsKt.distinct((Iterable)((List)collection));
        } else {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    private final void e(int n2) {
        List list = this.K();
        if (list.isEmpty()) {
            this.s.a(n2);
            return;
        }
        this.B = RangesKt.coerceIn((int)(this.B + n2), (int)0, (int)CollectionsKt.getLastIndex((List)list));
        this.z().a(this.s, ((Number)list.get(this.B)).intValue());
    }

    @Override
    public boolean h() {
        return this.t.m();
    }

    @Override
    public boolean a(char c2) {
        boolean bl2;
        if (this.S) {
            this.S = false;
            return true;
        }
        boolean bl3 = bl2 = au.a.a(c2, this.t);
        boolean bl4 = false;
        if (bl3) {
            this.C();
        }
        return bl2;
    }

    @Override
    public boolean c(int n2) {
        this.S = false;
        if (this.H != null && n2 == 111) {
            this.H = null;
            return true;
        }
        if (au.a.a(n2, this.t)) {
            this.C();
            return true;
        }
        if (this.t.m() && (n2 == 66 || n2 == 160)) {
            this.t.l();
            return true;
        }
        return n2 == 111 && this.r();
    }

    @Override
    public boolean a(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (this.H != null) {
            com.monmmo.client.z.l.a a3 = this.J;
            if (!(a3 != null ? a3.a(f2, f3) : false)) {
                this.H = null;
                return true;
            }
        }
        com.monmmo.client.z.l.a a4 = this.y;
        if (!(a4 != null ? a4.a(f2, f3) : false)) {
            this.t.l();
        }
        if (this.H == null) {
            com.monmmo.client.z.g.n searchBox = this.x;
            com.monmmo.client.z.l.a searchRect = searchBox != null ? searchBox.b() : null;
            boolean bl2 = searchRect != null && searchRect.a(f2, f3);
            if (bl2) {
                this.C = false;
            }
        }
        this.A = -1;
        return this.q.b(f2, f3);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public boolean a(int n2, com.monmmo.client.z.l.a a2) {
        boolean bl2;
        block4: {
            block3: {
                Intrinsics.checkNotNullParameter((Object)a2, (String)"");
                if (this.z) break block3;
                if (!this.C) break block4;
                com.monmmo.client.z.g.n n3 = this.x;
                if (n3 != null ? n3.a() : false) break block4;
            }
            bl2 = this.s.a(n2);
            return bl2;
        }
        bl2 = this.r.a(n2);
        return bl2;
    }

    @Override
    public boolean a(com.monmmo.d.n n2) {
        boolean bl2;
        Intrinsics.checkNotNullParameter((Object)n2, (String)"");
        if (n2.b() == com.monmmo.d.n.a.c) {
            return false;
        }
        boolean bl3 = bl2 = n2.b() == com.monmmo.d.n.a.a;
        if (this.H != null) {
            Object[] objectArray;
            if (bl2 && CollectionsKt.listOf((Object[])(objectArray = new com.monmmo.d.a[]{com.monmmo.d.a.f, com.monmmo.d.a.g})).contains(n2.a())) {
                this.H = null;
                return true;
            }
            return false;
        }
        if (this.t.m()) {
            boolean bl4;
            Object[] objectArray;
            if (bl2 && CollectionsKt.listOf((Object[])(objectArray = new com.monmmo.d.a[]{com.monmmo.d.a.f, com.monmmo.d.a.g})).contains(n2.a())) {
                this.t.l();
                bl4 = true;
            } else {
                bl4 = false;
            }
            return bl4;
        }
        if (n2.a() == com.monmmo.d.a.f || n2.a() == com.monmmo.d.a.g) {
            return bl2 && this.r();
        }
        if (this.C) {
            switch (mapDAct(n2.a())) {
                case 1:
                case 2:
                    if (bl2) {
                        this.d(-1);
                        return true;
                    }
                    return false;
                case 3:
                case 4:
                    if (bl2) {
                        this.d(1);
                        return true;
                    }
                    return false;
                case 5:
                    this.e(-1);
                    return true;
                case 6:
                    this.e(1);
                    return true;
                case 7:
                    if (bl2) {
                        switch (mapP(this.D)) {
                            case 1: {
                                Integer v3 = (Integer)CollectionsKt.getOrNull((List)this.K(), (int)this.B);
                                if (v3 != null) {
                                    this.a(v3.intValue());
                                }
                                break;
                            }
                            case 2:
                                this.u();
                                if (!this.F) {
                                    this.t();
                                }
                                break;
                            case 5:
                                this.v();
                                break;
                            case 4:
                                this.J();
                                break;
                            case 3:
                                if (this.i != null) {
                                    this.w();
                                } else {
                                    this.J();
                                }
                                break;
                            default:
                                throw new NoWhenBranchMatchedException();
                        }
                        return true;
                    }
                    return false;
                default:
                    return false;
            }
        }
        if (this.A >= 0) {
            switch (mapDAct(n2.a())) {
                case 1:
                    this.A = RangesKt.coerceAtLeast((int)(this.A - 1), (int)0);
                    return true;
                case 3:
                    this.A = RangesKt.coerceAtMost((int)(this.A + 1), (int)5);
                    return true;
                case 6:
                    this.A = -1;
                    return true;
                case 7:
                    if (bl2) {
                        switch (this.A) {
                            case 0:
                                this.s();
                                this.S = n2.c() != com.monmmo.d.j.b;
                                break;
                            case 1: {
                                int var4_7 = this.c().c().ordinal() + 1;
                                int var5_8 = 4;
                                int var6_9 = var4_7 % var5_8;
                                this.c().a((com.monmmo.client.z.e.b$a)((Object)com.monmmo.client.z.e.b$a.a().get(var6_9 + (var5_8 & ((var6_9 ^ var5_8) & (var6_9 | -var6_9)) >> 31))));
                                this.B();
                                break;
                            }
                            case 2:
                                this.G();
                                break;
                            case 3:
                                this.H();
                                break;
                            case 4:
                                this.I();
                                break;
                            default:
                                this.x();
                                break;
                        }
                        return true;
                    }
                    return false;
                default:
                    return false;
            }
        }
        switch (mapDAct(n2.a())) {
            case 1:
                this.b(-1);
                return true;
            case 3:
                this.b(1);
                return true;
            case 5:
                if (this.p().indexOf(this.o()) < this.v) {
                    this.A = 0;
                } else {
                    this.b(-this.v);
                }
                return true;
            case 6:
                this.b(this.v);
                return true;
            case 2:
                this.b(-this.v * RangesKt.coerceAtLeast((int)this.r.a().b(), (int)1));
                return true;
            case 4:
                this.b(this.v * RangesKt.coerceAtLeast((int)this.r.a().b(), (int)1));
                return true;
            case 7:
                if (bl2) {
                    this.q();
                    return true;
                }
                return false;
            default:
                return false;
        }
    }

    @Override
    public void m() {
        this.w = true;
        this.D();
    }

    @Override
    public void e() {
        this.t.l();
        this.q.a();
        this.A = -1;
        this.H = null;
        this.J = null;
    }

    private static final Texture a(int n2, boolean bl2, boolean bl3) {
        return null;
    }

    private static final com.monmmo.client.z.l.a a(float f2, Ref.ObjectRef objectRef, float f3) {
        Pair pair = bh.a.c((com.monmmo.client.z.l.a)objectRef.element, f3);
        objectRef.element = pair.getSecond();
        return (com.monmmo.client.z.l.a)pair.getFirst();
    }

    static /* synthetic */ com.monmmo.client.z.l.a a(float f2, Ref.ObjectRef objectRef, float f3, int n2, Object object) {
        if ((n2 & 4) != 0) {
            f3 = f2;
        }
        return com.monmmo.client.z.g.o.a(f2, objectRef, f3);
    }

    private static final Unit a(o o2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        o2.a(c_.a, a2);
        return Unit.INSTANCE;
    }

    private static final Unit a(o o2, int n2) {
        o2.c().a((com.monmmo.client.z.e.b$a)((Object)com.monmmo.client.z.e.b$a.a().get(n2)));
        o2.B();
        return Unit.INSTANCE;
    }

    private static final Unit b(o o2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        o2.a(c_.b, a2);
        return Unit.INSTANCE;
    }

    private static final Unit c(o o2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        o2.a(c_.c, a2);
        return Unit.INSTANCE;
    }

    private static final Unit b(o o2, int n2) {
        o2.x();
        return Unit.INSTANCE;
    }

    private static final Unit a(o o2, List list, int n2) {
        o2.a(((Number)list.get(n2)).intValue());
        o2.q();
        return Unit.INSTANCE;
    }

    private static final Unit a(o o2, l l2, List list, db db2, int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        o2.a(l2, a2, ((Number)list.get(n2)).intValue(), db2);
        return Unit.INSTANCE;
    }

    private static final com.monmmo.client.z.l.a b(float f2, Ref.ObjectRef objectRef, float f3) {
        Pair pair = bh.a.c((com.monmmo.client.z.l.a)objectRef.element, f3);
        objectRef.element = pair.getSecond();
        return (com.monmmo.client.z.l.a)pair.getFirst();
    }

    static /* synthetic */ com.monmmo.client.z.l.a b(float f2, Ref.ObjectRef objectRef, float f3, int n2, Object object) {
        if ((n2 & 4) != 0) {
            f3 = f2;
        }
        return com.monmmo.client.z.g.o.b(f2, objectRef, f3);
    }

    private static final Unit c(o o2, int n2) {
        o2.r();
        return Unit.INSTANCE;
    }

    private static final Unit d(o o2, int n2) {
        switch (n2) {
            case 0: {
                o2.b(-1);
                break;
            }
            case 1: {
                o2.b(1);
                break;
            }
            case 2: {
                o2.v();
            }
        }
        return Unit.INSTANCE;
    }

    private static final Unit d(o o2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        o2.a(c_.d, a2);
        return Unit.INSTANCE;
    }

    private static final Unit e(o o2, int n2) {
        o2.w();
        return Unit.INSTANCE;
    }

    private static final Unit f(o o2, int n2) {
        if (n2 == 0) {
            o2.u();
        } else {
            o2.t();
        }
        return Unit.INSTANCE;
    }

    private static final Unit g(o o2, int n2) {
        o2.a(n2);
        o2.q();
        return Unit.INSTANCE;
    }

    private static final void a(Ref.ObjectRef objectRef, db db2, float f2, o o2, l l2, String string, boolean bl2) {
        Pair pair = bh.a.c((com.monmmo.client.z.l.a)objectRef.element, Math.min(db2.f(), f2 * 1.45f));
        objectRef.element = pair.getSecond();
        o2.a(l2, (com.monmmo.client.z.l.a)pair.getFirst(), string, db2, true, bl2);
    }

    static /* synthetic */ void a(Ref.ObjectRef objectRef, db db2, float f2, o o2, l l2, String string, boolean bl2, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            bl2 = false;
        }
        com.monmmo.client.z.g.o.a(objectRef, db2, f2, o2, l2, string, bl2);
    }

    private static final float a(com.monmmo.client.z.l.a a2, Ref.FloatRef floatRef) {
        return RangesKt.coerceAtLeast((float)(a2.f() - floatRef.element), (float)0.0f);
    }

    private static final boolean a(o o2, p p2, float f2, float f3) {
        o2.a(p2);
        o2.C = true;
        return true;
    }

    private static final Unit a(o o2, Integer n2) {
        o2.c().a(n2);
        o2.B();
        return Unit.INSTANCE;
    }

    private static final Unit a(o o2, String string) {
        o2.c().b(string);
        o2.B();
        return Unit.INSTANCE;
    }

    private static final Unit a(o o2, com.monmmo.client.z.e.b$e e2) {
        o2.c().a(e2);
        o2.B();
        return Unit.INSTANCE;
    }

    private static final Unit b(o o2, Integer n2) {
        o2.a(n2);
        return Unit.INSTANCE;
    }

    private static final boolean a(o o2, Function1 function1, com.monmmo.client.z.l.a a2, float f2, float f3) {
        o2.t.l();
        function1.invoke((Object)a2);
        return true;
    }

    private static final boolean a(float f2, float f3) {
        return true;
    }

    private static final boolean a(b b2, o o2, float f2, float f3) {
        b2.d().invoke();
        o2.H = null;
        return true;
    }

    private static final boolean a(o o2, Function1 function1, int n2, float f2, float f3) {
        o2.t.l();
        function1.invoke((Object)n2);
        return true;
    }

    private static final int mapP(com.monmmo.client.z.g.p v) {
        if (v == com.monmmo.client.z.g.p.c) return 1;
        if (v == com.monmmo.client.z.g.p.e) return 2;
        if (v == com.monmmo.client.z.g.p.d) return 3;
        if (v == com.monmmo.client.z.g.p.b) return 4;
        if (v == com.monmmo.client.z.g.p.a) return 5;
        return 0;
    }

    private static final int mapDAct(com.monmmo.d.a v) {
        if (v == com.monmmo.d.a.c) return 1;
        if (v == com.monmmo.d.a.h) return 2;
        if (v == com.monmmo.d.a.d) return 3;
        if (v == com.monmmo.d.a.i) return 4;
        if (v == com.monmmo.d.a.a) return 5;
        if (v == com.monmmo.d.a.b) return 6;
        if (v == com.monmmo.d.a.e) return 7;
        return 0;
    }

    private final void dgPokeball(l l2, float cx, float cy, float d, Color accent) {
        float r = d * 0.5f;
        l2.a(accent, cx - r, cy - r, d, d, r);
        float inner = d * 0.76f;
        l2.a(DG_PANEL, cx - inner * 0.5f, cy - inner * 0.5f, inner, inner, inner * 0.5f);
        float bandH = Math.max(1.0f, d * 0.085f);
        l2.a(accent, cx - inner * 0.5f, cy - bandH * 0.5f, inner, bandH);
        float dot = d * 0.29f;
        l2.a(accent, cx - dot * 0.5f, cy - dot * 0.5f, dot, dot, dot * 0.5f);
        l2.a(DG_PANEL, cx - dot * 0.17f, cy - dot * 0.17f, dot * 0.34f, dot * 0.34f, dot * 0.17f);
    }

    private static void dgCornerBrackets(l l2, float x, float y, float w, float h, float len, float thick, Color color) {
        float top = y + h;
        float right = x + w;
        l2.a(color, x, top - thick, len, thick);
        l2.a(color, x, top - len, thick, len);
        l2.a(color, right - len, top - thick, len, thick);
        l2.a(color, right - thick, top - len, thick, len);
        l2.a(color, x, y, len, thick);
        l2.a(color, x, y, thick, len);
        l2.a(color, right - len, y, len, thick);
        l2.a(color, right - thick, y, thick, len);
    }

    private static void dgEye(l l2, float cx, float cy, float size, Color color) {
        float w = size;
        float h = size * 0.58f;
        l2.a(color, cx - w * 0.5f, cy - h * 0.5f, w, h, h * 0.5f);
        l2.a(DG_PANEL, cx - w * 0.31f, cy - h * 0.27f, w * 0.62f, h * 0.54f, h * 0.27f);
        float dot = w * 0.25f;
        l2.a(color, cx - dot * 0.5f, cy - dot * 0.5f, dot, dot, dot * 0.5f);
    }

    private static void dgWarning(l l2, float cx, float cy, float size, Color color) {
        l2.a(DG_ACCENT_DIM, cx - size * 0.5f, cy - size * 0.45f, size, size * 0.9f, size * 0.22f);
        float markW = Math.max(1.5f, size * 0.16f);
        l2.a(color, cx - markW * 0.5f, cy - size * 0.10f, markW, size * 0.42f, markW * 0.5f);
        float dot = Math.max(1.5f, size * 0.18f);
        l2.a(color, cx - dot * 0.5f, cy - size * 0.34f, dot, dot, dot * 0.5f);
    }

    private static void dgLock(l l2, float cx, float cy, float size, Color color) {
        float w = size;
        float bodyH = w * 0.68f;
        float bodyY = cy - bodyH * 0.58f;
        l2.a(color, cx - w * 0.5f, bodyY, w, bodyH, bodyH * 0.22f);
        float hole = w * 0.20f;
        l2.a(DG_CARD_DEEP, cx - hole * 0.5f, bodyY + bodyH * 0.34f, hole, hole, hole * 0.5f);
        l2.a(DG_CARD_DEEP, cx - hole * 0.22f, bodyY + bodyH * 0.10f, hole * 0.44f, bodyH * 0.30f, hole * 0.18f);
        float sw = w * 0.64f;
        float sh = w * 0.46f;
        float topY = bodyY + bodyH - w * 0.05f;
        float bar = Math.max(1.4f, w * 0.13f);
        l2.a(color, cx - sw * 0.5f, topY - sh * 0.22f, bar, sh * 0.55f, bar * 0.5f);
        l2.a(color, cx + sw * 0.5f - bar, topY - sh * 0.22f, bar, sh * 0.55f, bar * 0.5f);
        l2.a(color, cx - sw * 0.5f, topY + sh * 0.30f, sw, bar, bar * 0.5f);
    }

    private static void dgRowIcon(l l2, int kind, float cx, float cy, float size, Color color) {
        if (kind == 0) {
            float r = size * 0.46f;
            l2.a(color, cx - r, cy - r, r * 2.0f, r * 2.0f, r);
            l2.a(DG_CARD_DEEP, cx - r * 0.62f, cy - r * 0.62f, r * 1.24f, r * 1.24f, r * 0.62f);
            l2.a(color, cx - r * 0.26f, cy - r * 0.26f, r * 0.52f, r * 0.52f, r * 0.26f);
        } else if (kind == 1) {
            float h = size * 0.82f;
            l2.a(color, cx - size * 0.10f, cy - h * 0.5f, size * 0.20f, h, size * 0.08f);
            for (int i = 0; i < 4; i++) {
                float yy = cy - h * 0.5f + h * (float)i / 3.0f;
                l2.a(color, cx, yy - size * 0.05f, size * (i % 2 == 0 ? 0.42f : 0.26f), size * 0.10f, size * 0.04f);
            }
        } else {
            float w = size * 0.76f;
            float h = size * 0.60f;
            l2.a(color, cx - w * 0.5f, cy - h * 0.58f, w, h, h * 0.25f);
            l2.a(color, cx - w * 0.20f, cy + h * 0.13f, w * 0.40f, h * 0.42f, w * 0.18f);
            l2.a(DG_CARD_DEEP, cx - w * 0.34f, cy - h * 0.40f, w * 0.68f, h * 0.22f, h * 0.10f);
        }
    }

    private final void dgOverviewBody(l l2, com.monmmo.client.z.l.a area, db db2) {
        if (area.d() < db2.H() * 4.0f) {
            return;
        }
        float s = this.c(db2);
        float font = db2.H();
        float pad = 14.0f * s;
        l2.a(DG_CARD, DG_BORDER, area.a(), area.b(), area.c(), area.d(), 12.0f, 1.0f);
        float x = area.a() + pad;
        float w = Math.max(1.0f, area.c() - pad * 2.0f);
        float top = area.e() - pad;
        float bottom = area.b() + pad;
        boolean caught = this.c().b(this.o());
        boolean seen = this.b.b(this.o()) || caught;
        float titleFont = font * 1.92f;
        float titleH = l2.a(titleFont);
        float lockSize = Math.min(titleH * 0.92f, w * 0.055f);
        this.dgLock(l2, x + lockSize * 0.5f, top - titleH * 0.5f, lockSize, DG_ACCENT_BRIGHT);
        l2.a(DG_TEXT, "???? ????", x + lockSize + 8.0f * s, dj.a.a(l2, new com.monmmo.client.z.l.a(x, top - titleH, w, titleH), titleFont), titleFont);
        top -= titleH + 3.0f * s;
        String desc = seen ? "Catch this Pok\u00e9mon to complete its entry." : "Encounter this Pok\u00e9mon to reveal its entry.";
        float descFont = font * 1.16f;
        float descH = l2.a(descFont);
        l2.a(DG_MUTED, desc, x, dj.a.a(l2, new com.monmmo.client.z.l.a(x, top - descH, w, descH), descFont), descFont);
        top -= descH + 9.0f * s;
        l2.a(DG_BORDER, x, top, w, Math.max(1.0f, 1.0f * s), 0.5f);
        top -= 9.0f * s;
        float bodyH = top - bottom;
        if (bodyH < 36.0f * s) {
            return;
        }
        float gap = 12.0f * s;
        float statsW = w * 0.49f;
        float rowGap = 7.0f * s;
        float rowFont = font * 1.14f;
        float rowH = Math.min(36.0f * s, (bodyH - rowGap * 2.0f) / 3.0f);
        rowH = Math.max(rowH, l2.a(rowFont) + 4.0f * s);
        String[] labels = {"Type:", "Height:", "Weight:"};
        String[] values = {"??? / ???", "???", "???"};
        for (int i = 0; i < 3; i++) {
            float ry = top - (float)(i + 1) * rowH - (float)i * rowGap;
            com.monmmo.client.z.l.a rr = new com.monmmo.client.z.l.a(x, ry, statsW, rowH);
            l2.a(DG_CARD_DEEP, DG_BORDER, rr.a(), rr.b(), rr.c(), rr.d(), 7.0f * s, 0.9f);
            float iconS = Math.min(rowH * 0.46f, 17.0f * s);
            dgRowIcon(l2, i, x + 12.0f * s + iconS * 0.5f, ry + rowH * 0.5f, iconS, DG_ACCENT_BRIGHT);
            float tx = x + 12.0f * s + iconS + 9.0f * s;
            float baseline = dj.a.a(l2, rr, rowFont);
            l2.a(DG_MUTED, labels[i], tx, baseline, rowFont);
            l2.b(DG_TEXT, values[i], rr.f() - 12.0f * s, baseline, rowFont);
        }
        float lx = x + statsW + gap;
        float lw = w - statsW - gap;
        if (lw <= 32.0f * s) {
            return;
        }
        com.monmmo.client.z.l.a lr = new com.monmmo.client.z.l.a(lx, bottom, lw, bodyH);
        l2.a(DG_CARD_DEEP, DG_BORDER, lr.a(), lr.b(), lr.c(), lr.d(), 10.0f * s, 1.0f);
        Color grid = new Color(0.35f, 0.43f, 0.65f, 0.14f);
        for (int i = 1; i < 6; i++) {
            l2.a(grid, lr.a() + lr.c() * (float)i / 6.0f, lr.b() + 6.0f * s, 1.0f, lr.d() - 12.0f * s);
        }
        for (int i = 1; i < 5; i++) {
            l2.a(grid, lr.a() + 6.0f * s, lr.b() + lr.d() * (float)i / 5.0f, lr.c() - 12.0f * s, 1.0f);
        }
        dgCornerBrackets(l2, lr.a() + 8.0f * s, lr.b() + 8.0f * s, lr.c() - 16.0f * s, lr.d() - 16.0f * s, 16.0f * s, 1.6f * s, DG_ACCENT_BRIGHT);
        float centerX = lr.a() + lr.c() * 0.5f;
        float centerY = lr.b() + lr.d() * 0.56f;
        if (seen) {
            try {
                Texture silhouette = com.monmmo.client.z.m.a(this.c, this.o(), false, 2, null);
                if (silhouette != null) {
                    float maxW = lr.c() * 1.00f;
                    float maxH = lr.d() * 0.86f;
                    float fit = Math.min(maxW / (float)silhouette.getWidth(), maxH / (float)silhouette.getHeight());
                    float tw = (float)silhouette.getWidth() * fit;
                    float th = (float)silhouette.getHeight() * fit;
                    l2.a(new com.badlogic.gdx.graphics.g2d.TextureRegion(silhouette), centerX - tw * 0.5f, centerY - th * 0.5f + 2.0f * s, tw, th, new Color(0.52f, 0.47f, 0.84f, 0.56f));
                }
            } catch (Throwable ignored) {
            }
        }
        float overlay = Math.min(lr.c(), lr.d()) * 0.54f;
        l2.a(new Color(0.045f, 0.065f, 0.125f, 0.16f), DG_ACCENT_BRIGHT, centerX - overlay * 0.5f, centerY - overlay * 0.5f, overlay, overlay, overlay * 0.5f, 1.7f * s);
        float bodyLock = Math.min(24.0f * s, lr.d() * 0.17f);
        this.dgLock(l2, centerX, centerY, bodyLock, DG_ACCENT_BRIGHT);
        float dataFont = font * 0.90f;
        l2.c(DG_ACCENT_BRIGHT, "DATA LOCKED", centerX, centerY - bodyLock * 1.25f - l2.a(dataFont) * 0.45f, dataFont);
    }

    public static final class a {
        private a() {
        }

        public final Pair a(float f2, float f3, boolean bl2) {
            if (!bl2) {
                return TuplesKt.to((Object)Float.valueOf(Math.min(230.0f * f3, f2)), (Object)Float.valueOf(0.0f));
            }
            if (f2 >= 380.0f * f3) {
                return TuplesKt.to((Object)Float.valueOf(230.0f * f3), (Object)Float.valueOf(150.0f * f3));
            }
            return TuplesKt.to((Object)Float.valueOf(f2 * 0.6f), (Object)Float.valueOf(f2 * 0.4f));
        }

        private final com.monmmo.client.z.e.c a(com.monmmo.client.z.e.d$b b2) {
            Object object = b2 instanceof com.monmmo.client.z.e.d$b$b ? (com.monmmo.client.z.e.d$b$b)b2 : null;
            if (object == null || (object = ((com.monmmo.client.z.e.d$b$b)object).a()) == null) {
                object = T;
            }
            return (com.monmmo.client.z.e.c)object;
        }

        private final com.monmmo.client.z.g.m$b b(com.monmmo.client.z.e.d$b b2) {
            com.monmmo.client.z.g.m$b b3;
            com.monmmo.client.z.e.d$b b4 = b2;
            if (b4 instanceof com.monmmo.client.z.e.d$b$b) {
                b3 = com.monmmo.client.z.g.m$b.b;
            } else if (Intrinsics.areEqual((Object)b4, (Object)com.monmmo.client.z.e.d$b$a.a)) {
                b3 = com.monmmo.client.z.g.m$b.a;
            } else if (Intrinsics.areEqual((Object)b4, (Object)com.monmmo.client.z.e.d$b$c.a)) {
                b3 = com.monmmo.client.z.g.m$b.c;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            return b3;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static final class b {
        private final String a;
        private final String b;
        private final boolean c;
        private final Function0 d;

        public b(String string, String string2, boolean bl2, Function0 function0) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)function0, (String)"");
            this.a = string;
            this.b = string2;
            this.c = bl2;
            this.d = function0;
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final Function0 d() {
            return this.d;
        }

        public String toString() {
            return "Item(label=" + this.a + ", type=" + this.b + ", active=" + this.c + ", pick=" + this.d + ")";
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = n2 * 31 + (this.b == null ? 0 : this.b.hashCode());
            n2 = n2 * 31 + Boolean.hashCode(this.c);
            n2 = n2 * 31 + this.d.hashCode();
            return n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof b)) {
                return false;
            }
            b b2 = (b)object;
            if (!Intrinsics.areEqual((Object)this.a, (Object)b2.a)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.b, (Object)b2.b)) {
                return false;
            }
            if (this.c != b2.c) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.d, (Object)b2.d);
        }
    }

    private static enum c_ {
        a,
        b,
        c,
        d;
    }

    public static final class d {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] nArray = new int[com.monmmo.client.z.g.p.values().length];
            try {
                nArray[com.monmmo.client.z.g.p.c.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.g.p.e.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.g.p.d.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.g.p.b.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.g.p.a.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
            nArray = new int[c_.values().length];
            try {
                nArray[c_.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[c_.b.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[c_.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[c_.d.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            b = nArray;
            nArray = new int[com.monmmo.d.a.values().length];
            try {
                nArray[com.monmmo.d.a.c.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.h.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.d.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.i.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.a.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.b.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.e.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            c = nArray;
        }
    }
}
