/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.TextureRegion
 *  com.monmmo.d.a
 *  com.monmmo.d.n
 *  com.monmmo.d.n$a
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.client.a.h;
import com.monmmo.client.ab.aa;
import com.monmmo.client.ab.cl;
import com.monmmo.client.z.ba;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.c;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.cp;
import com.monmmo.client.z.g.cq;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dr;
import com.monmmo.client.z.g.ds;
import com.monmmo.client.z.g.dt;
import com.monmmo.client.z.g.fh;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.an;
import com.monmmo.client.z.m;
import com.monmmo.d.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class dl
implements cp {
    private static final b a = new b(null);
    private final an b;
    private final cl c;
    private final m d;
    private final bs e;
    private final com.monmmo.client.a.b f;
    private com.monmmo.client.z.c$b g;
    private com.monmmo.client.z.c$a h;
    private List i;
    private final String j;
    private final String k;
    private final boolean l;
    private final aw m;
    private final cq n;

    public dl(an an2, cl cl2, m m2, bs bs2, com.monmmo.client.a.b b2) {
        Intrinsics.checkNotNullParameter((Object)an2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cl2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        this.b = an2;
        this.c = cl2;
        this.d = m2;
        this.e = bs2;
        this.f = b2;
        this.g = com.monmmo.client.z.c$b.a;
        this.i = CollectionsKt.emptyList();
        this.j = fh.c("trainer");
        this.k = "Trainer";
        this.l = true;
        this.m = new aw();
        this.n = new cq();
    }

    public final void a(com.monmmo.client.z.c$b b2) {
        Intrinsics.checkNotNullParameter((Object)((Object)b2), (String)"");
        com.monmmo.client.a.b b3 = this.f;
        if (b3 == null) {
            return;
        }
        com.monmmo.client.a.b b4 = b3;
        if (b2 == this.g) {
            return;
        }
        this.g = b2;
        if (b2 == com.monmmo.client.z.c$b.b) {
            b4.p();
        }
    }

    public final void a(int n2) {
        com.monmmo.client.a.b b2 = this.f;
        if (b2 == null) {
            return;
        }
        com.monmmo.client.a.b b3 = b2;
        Object[] objectArray = new Pair[]{TuplesKt.to((Object)((Object)com.monmmo.client.z.c$b.a), null), TuplesKt.to((Object)((Object)com.monmmo.client.z.c$b.b), (Object)((Object)com.monmmo.client.a.h.b)), TuplesKt.to((Object)((Object)com.monmmo.client.z.c$b.b), (Object)((Object)com.monmmo.client.a.h.c))};
        List list = CollectionsKt.listOf((Object[])objectArray);
        int n3 = this.g == com.monmmo.client.z.c$b.a ? 0 : (b3.a() == com.monmmo.client.a.h.b ? 1 : 2);
        int n4 = n3 + n2;
        int n5 = list.size();
        int n6 = n4 % n5;
        Pair pair = (Pair)list.get(n6 + (n5 & ((n6 ^ n5) & (n6 | -n6)) >> 31));
        com.monmmo.client.z.c$b b4 = (com.monmmo.client.z.c$b)((Object)pair.component1());
        h h2 = (h)((Object)pair.component2());
        if (h2 != null) {
            b3.a(h2);
        }
        this.a(b4);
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

    public final List c() {
        c c2;
        CharSequence charSequence;
        Object[] objectArray;
        int n2;
        Object[] objectArray2;
        boolean bl2;
        int n3;
        List list = this.b.h(this.b.c());
        Iterable iterable = list;
        boolean bl3 = false;
        if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
            n3 = 0;
        } else {
            int n4 = 0;
            for (Object t2 : iterable) {
                bl2 = (Boolean)t2;
                boolean bl4 = false;
                if (!bl2 || ++n4 >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n3 = n4;
        }
        int n5 = n3;
        boolean bl5 = this.b.b() >= 0L;
        bl3 = this.b.d() == 1;
        Object[] objectArray3 = objectArray2 = new c[7];
        int n6 = 0;
        CharSequence charSequence2 = this.b.a();
        if (charSequence2.length() == 0) {
            n2 = n6;
            objectArray = objectArray3;
            boolean bl6 = false;
            String string = "?";
            objectArray3 = objectArray;
            n6 = n2;
            charSequence = string;
        } else {
            charSequence = charSequence2;
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        int n7 = 16;
        boolean bl7 = false;
        boolean bl8 = true;
        d[] dVals = d.class.getEnumConstants();
        d d2 = !bl5 ? dVals[1] : (bl3 ? dVals[3] : dVals[2]);
        String string = !bl5 ? "?" : (bl3 ? "Female" : "Male");
        String string2 = (String)charSequence;
        objectArray3[n6] = new c(string2, string, d2, bl8, bl7, n7, defaultConstructorMarker);
        objectArray2[1] = new c("ID", this.p() + "   " + this.q(), bl5 ? dVals[0] : dVals[1], false, false, 24, null);
        objectArray2[2] = new c("Money", com.monmmo.client.z.m.b.a(com.monmmo.client.z.m.b.a, this.b.e(), false, 2, null), null, false, false, 28, null);
        Integer n8 = this.b.g();
        n2 = 3;
        objectArray = objectArray2;
        bl2 = false;
        objectArray[n2] = c2 = n8 == null ? new c("Mon Points", "?", dVals[1], false, false, 24, null) : new c("Mon Points", ba.a.a(n8), null, false, true, 12, null);
        objectArray2[4] = new c("Pokedex", this.c.d() + " seen    " + this.c.e() + " caught", null, false, false, 28, null);
        objectArray2[5] = new c("Badges", n5 + "/" + list.size() + (this.b.p() == 0 ? "   (no flag banks)" : ""), this.b.p() == 0 ? dVals[1] : dVals[0], false, false, 24, null);
        objectArray2[6] = new c("Level cap", this.b.n(), this.b.l() ? dVals[0] : dVals[1], false, false, 24, null);
        return CollectionsKt.listOf((Object[])objectArray2);
    }

    private final String p() {
        String string;
        if (this.b.b() >= 0L) {
            String string2 = "%05d";
            Locale locale = Locale.ROOT;
            Object[] objectArray = new Object[]{this.b.b() & 0xFFFFL};
            String string3 = String.format(locale, string2, Arrays.copyOf(objectArray, objectArray.length));
            string = string3;
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
        } else {
            string = "?";
        }
        return string;
    }

    private final String q() {
        return this.b.c() >= 0 ? aa.a.a(this.b.c()) : "?";
    }

    public final String n() {
        return "Time " + an.a.a(this.b.j());
    }

    public final List o() {
        Iterable iterable = this.b.h(this.b.c());
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        int n2 = 0;
        for (Object t2 : iterable2) {
            int n3;
            if ((n3 = n2++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            boolean bl4 = (Boolean)t2;
            int n4 = n3;
            Collection collection2 = collection;
            boolean bl5 = false;
            collection2.add(new a(this.b.c(), n4, bl4));
        }
        return (List)collection;
    }

    @Override
    public void a(l l2, com.monmmo.client.z.l.a a2, dt dt2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        this.m.a(dt2);
        db db2 = dt2.a();
        com.monmmo.client.z.l.a a3 = dj.a.a(l2, a2, this.b(), this.e, db2);
        com.monmmo.client.a.b b2 = this.f;
        if (b2 == null) {
            this.a(l2, a3, dt2, db2);
            return;
        }
        Pair pair = bh.a.c(a3, l2.a(db2.H()) + 4.0f);
        com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)pair.component1();
        com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)pair.component2();
        if (this.g == com.monmmo.client.z.c$b.b) {
            com.monmmo.client.z.c$a a6;
            this.h = a6 = com.monmmo.client.z.c.a.a(l2, new com.monmmo.client.z.l.a(a5.a(), a5.b(), a5.c(), a5.d() + a4.d()), b2, this.e, db2.H(), this.d);
            this.i = a6.a();
            return;
        }
        this.h = null;
        this.i = com.monmmo.client.z.c.a.a(a4, a4.d());
        com.monmmo.client.z.c.a.a(l2, this.e, this.i, this.g, db2.H());
        this.a(l2, a5, dt2, db2);
    }

    @Override
    public boolean a(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Object v1;
        block4: {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            com.monmmo.client.a.b b2 = this.f;
            if (b2 == null) {
                return false;
            }
            com.monmmo.client.a.b b3 = b2;
            com.monmmo.client.z.c$a a3 = this.h;
            if (this.g == com.monmmo.client.z.c$b.b && a3 != null) {
                return com.monmmo.client.z.c.a.a(a3, b3, f2, f3, (arg_0) -> {
                    this.a((com.monmmo.client.z.c$b)((Object)arg_0));
                    return Unit.INSTANCE;
                });
            }
            Iterable iterable = this.i;
            boolean bl2 = false;
            for (Object t2 : iterable) {
                Pair pair = (Pair)t2;
                boolean bl3 = false;
                if (!((com.monmmo.client.z.l.a)pair.getSecond()).a(f2, f3)) continue;
                v1 = t2;
                break block4;
            }
            v1 = null;
        }
        Pair pair = (Pair)v1;
        if (pair != null) {
            Pair pair2 = pair;
            boolean bl4 = false;
            this.a((com.monmmo.client.z.c$b)((Object)pair2.getFirst()));
            return true;
        }
        return false;
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, dt dt2, db db2) {
        Pair pair = bh.a.d(a2, l2.a(db2.H()) + db2.e());
        com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)pair.component1();
        com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)pair.component2();
        Pair pair2 = bh.a.d(a4, db2.f() * (float)this.r());
        com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)pair2.component1();
        com.monmmo.client.z.l.a a6 = (com.monmmo.client.z.l.a)pair2.component2();
        List list = this.c();
        ds ds2 = dr.a(dr.a, l2, dt2, this.m, a6, this.n, list.size(), db2, 0.0f, null, null, (arg_0, arg_1) -> dl.a(this, l2, list, db2, ((Number)arg_0).intValue(), (com.monmmo.client.z.l.a)arg_1), 896, null);
        Object[] objectArray = new com.monmmo.client.z.l.a[]{a6, a5};
        dt.a(dt2, l2, CollectionsKt.listOf((Object[])objectArray), null, 4, null);
        this.a(l2, a5, db2);
        float f2 = dj.a.a(l2, a3, db2.H());
        String string = ds2.f() ? ds2.a() + 1 + "-" + (ds2.a() + ds2.d()) + " of " + ds2.c() : "";
        float f3 = a3.c() - (((CharSequence)string).length() == 0 ? 0.0f : l2.a(string, db2.H()) + db2.e());
        l2.a(this.e.h(), l2.a(this.n(), f3, db2.H()), a3.a(), f2, db2.H());
        if (((CharSequence)string).length() > 0) {
            l2.b(this.e.h(), string, a3.f(), f2, db2.H());
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, c c2, db db2) {
        com.monmmo.client.z.l.a a3 = bh.a.a(a2, 12.0f);
        Color color = c2.d() ? this.e.g() : this.e.h();
        l2.a(color, l2.a(c2.a(), a3.c() * 0.66f, db2.G()), a3.a(), dj.a.a(l2, a3, db2.G()), db2.G());
        ba.a.a(l2, c2.e() ? this.d.h() : null, c2.c().a(this.e), c2.b(), a3.f(), dj.a.a(l2, a3, db2.H()), db2.H());
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, db db2) {
        com.monmmo.client.z.l.a a3;
        List list = this.o();
        if (list.isEmpty()) {
            return;
        }
        com.monmmo.client.z.l.a a4 = bh.a.a(a2, 12.0f);
        int n2 = this.r();
        float f2 = a4.d() / (float)n2;
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n2);
        List<Object> collected = new ArrayList<Object>();
        IntIterator intIt = (IntIterator)iterable.iterator();
        while (intIt.hasNext()) {
            int n5 = intIt.nextInt();
            a3 = new com.monmmo.client.z.l.a(a4.a(), a4.b() + (float)(n2 - 1 - n5) * f2, a4.c(), f2);
            CollectionsKt.addAll(collected, bh.a.b(a3, 8));
        }
        List list2 = collected;
        Iterator slotIt = ((Iterable)CollectionsKt.take((Iterable)list2, (int)list.size())).iterator();
        int n3 = 0;
        while (slotIt.hasNext()) {
            int n6 = n3++;
            com.monmmo.client.z.l.a slotRect = (com.monmmo.client.z.l.a)slotIt.next();
            a a5 = (a)list.get(n6);
            Texture texture = this.d.b(a5.a(), a5.b());
            float f3 = RangesKt.coerceAtLeast((float)(Math.min(slotRect.c(), slotRect.d()) - db2.e()), (float)1.0f);
            float f4 = slotRect.a() + (slotRect.c() - f3) / 2.0f;
            float f5 = slotRect.b() + (slotRect.d() - f3) / 2.0f;
            if (a5.c() && texture != null) {
                l2.b(texture, f4, f5, f3, f3);
                continue;
            }
            Texture ballTex = a5.c() ? this.d.d().b("party/member-ball") : null;
            if (ballTex != null) {
                l2.a(ballTex, f4, f5, f3, f3);
                continue;
            }
            l2.a(
                this.m.a(0.082f, 0.098f, 0.188f, a5.c() ? 0.85f : 0.65f),
                this.m.a(a5.c() ? 0.741f : 0.475f, a5.c() ? 0.604f : 0.498f, a5.c() ? 1.0f : 0.627f, a5.c() ? 0.80f : 0.42f),
                f4, f5, f3, f3, 7.0f, a5.c() ? 1.3f : 1.0f
            );
            if (texture != null) {
                this.a(l2, texture, f4, f5, f3);
                continue;
            }
            l2.c(a5.c() ? this.e.i() : this.e.h(), String.valueOf(n6 + 1), f4 + f3 / 2.0f, dj.a.a(l2, new com.monmmo.client.z.l.a(f4, f5, f3, f3), db2.H()), db2.H());
        }
    }

    private final void a(l l2, Texture texture, float f2, float f3, float f4) {
        float f5 = f4 * 0.8f;
        float f6 = Math.min(f5 / (float)texture.getWidth(), f5 / (float)texture.getHeight());
        float f7 = (float)texture.getWidth() * f6;
        float f8 = (float)texture.getHeight() * f6;
        l2.a(new TextureRegion(texture), f2 + (f4 - f7) / 2.0f, f3 + (f4 - f8) / 2.0f, f7, f8, this.m.a(0.05f, 0.05f, 0.05f, 0.6f));
    }

    private final int r() {
        return RangesKt.coerceAtLeast((int)((this.b.h(this.b.c()).size() + 8 - 1) / 8), (int)1);
    }

    @Override
    public boolean a(int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.n.a(n2);
    }

    @Override
    public boolean a(n n2) {
        int n3;
        Intrinsics.checkNotNullParameter((Object)n2, (String)"");
        if (n2.b() == com.monmmo.d.n.a.c) {
            return false;
        }
        com.monmmo.client.a.b b2 = this.f;
        if (b2 != null) {
            switch (mapAction(n2.a())) {
                case 1: {
                    this.a(-1);
                    return true;
                }
                case 2: {
                    this.a(1);
                    return true;
                }
            }
            if (this.g == com.monmmo.client.z.c$b.b) {
                switch (mapAction(n2.a())) {
                    case 3:
                        b2.a(-1, 0);
                        return true;
                    case 4:
                        b2.a(1, 0);
                        return true;
                    case 5:
                        b2.a(0, -1);
                        return true;
                    case 6:
                        b2.a(0, 1);
                        return true;
                    case 7:
                        return b2.r();
                    case 8:
                        return b2.s();
                    default:
                        return false;
                }
            }
        }
        int n4 = RangesKt.coerceAtLeast((int)this.n.a().b(), (int)1);
        switch (mapAction(n2.a())) {
            case 5: {
                n3 = -1;
                break;
            }
            case 6: {
                n3 = 1;
                break;
            }
            case 1: {
                n3 = -n4;
                break;
            }
            case 2: {
                n3 = n4;
                break;
            }
            default: {
                return false;
            }
        }
        int n5 = n3;
        this.n.a(n5);
        return true;
    }

    @Override
    public void m() {
        block1: {
            this.n.b();
            if (this.g != com.monmmo.client.z.c$b.b) break block1;
            com.monmmo.client.a.b b2 = this.f;
            if (b2 != null) {
                b2.p();
            }
        }
    }

    @Override
    public void e() {
        this.m.a();
    }

    private static final Unit a(dl dl2, l l2, List list, db db2, int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        dl2.a(l2, a2, (c)list.get(n2), db2);
        return Unit.INSTANCE;
    }

    public static final class a {
        private final int a;
        private final int b;
        private final boolean c;

        public a(int n2, int n3, boolean bl2) {
            this.a = n2;
            this.b = n3;
            this.c = bl2;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public String toString() {
            return "BadgeCell(region=" + this.a + ", index=" + this.b + ", earned=" + this.c + ")";
        }

        public int hashCode() {
            int n2 = Integer.hashCode(this.a);
            n2 = n2 * 31 + Integer.hashCode(this.b);
            n2 = n2 * 31 + Boolean.hashCode(this.c);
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
            if (this.a != a2.a) {
                return false;
            }
            if (this.b != a2.b) {
                return false;
            }
            return this.c == a2.c;
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class c {
        private final String a;
        private final String b;
        private final d c;
        private final boolean d;
        private final boolean e;

        public c(String string, String string2, d d2, boolean bl2, boolean bl3) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"");
            Intrinsics.checkNotNullParameter((Object)((Object)d2), (String)"");
            this.a = string;
            this.b = string2;
            this.c = d2;
            this.d = bl2;
            this.e = bl3;
        }

        public /* synthetic */ c(String string, String string2, d d2, boolean bl2, boolean bl3, int n2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n2 & 4) != 0) {
                d2 = d.class.getEnumConstants()[0];
            }
            if ((n2 & 8) != 0) {
                bl2 = false;
            }
            if ((n2 & 0x10) != 0) {
                bl3 = false;
            }
            this(string, string2, d2, bl2, bl3);
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final d c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            return this.e;
        }

        public String toString() {
            return "Line(label=" + this.a + ", value=" + this.b + ", tone=" + this.c + ", strong=" + this.d + ", monPoints=" + this.e + ")";
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = n2 * 31 + this.b.hashCode();
            n2 = n2 * 31 + this.c.hashCode();
            n2 = n2 * 31 + Boolean.hashCode(this.d);
            n2 = n2 * 31 + Boolean.hashCode(this.e);
            return n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof c)) {
                return false;
            }
            c c2 = (c)object;
            if (!Intrinsics.areEqual((Object)this.a, (Object)c2.a)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.b, (Object)c2.b)) {
                return false;
            }
            if (this.c != c2.c) {
                return false;
            }
            if (this.d != c2.d) {
                return false;
            }
            return this.e == c2.e;
        }
    }

    public static enum d {
        a,
        b,
        c,
        d;

        public final Color a(bs bs2) {
            Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
            switch (this.ordinal()) {
                case 0:
                    return bs2.g();
                case 1:
                    return bs2.h();
                case 2:
                    return bs2.s();
                case 3:
                    return bs2.t();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    private static final int mapAction(com.monmmo.d.a act) {
        if (act == com.monmmo.d.a.h) return 1;
        if (act == com.monmmo.d.a.i) return 2;
        if (act == com.monmmo.d.a.c) return 3;
        if (act == com.monmmo.d.a.d) return 4;
        if (act == com.monmmo.d.a.a) return 5;
        if (act == com.monmmo.d.a.b) return 6;
        if (act == com.monmmo.d.a.e) return 7;
        if (act == com.monmmo.d.a.f) return 8;
        return 0;
    }

    public static final class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[com.monmmo.d.a.values().length];
            try {
                nArray[com.monmmo.d.a.h.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.i.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.d.ordinal()] = 4;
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
            try {
                nArray[com.monmmo.d.a.f.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}

