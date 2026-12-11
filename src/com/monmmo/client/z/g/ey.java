/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Texture
 *  com.monmmo.d.a
 *  com.monmmo.d.n
 *  com.monmmo.d.n$a
 *  kotlin.Pair
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.monmmo.client.ab.jc;
import com.monmmo.client.ab.jd;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.an;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.bu;
import com.monmmo.client.z.g.cp;
import com.monmmo.client.z.g.cq;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.df;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dr;
import com.monmmo.client.z.g.dt;
import com.monmmo.client.z.g.fh;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.z;
import com.monmmo.client.z.m;
import com.monmmo.d.n;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class ey
implements cp {
    private static final a a = new a(null);
    private final jc b;
    private final m c;
    private final bs d;
    private final df e;
    private final Function1 f;
    private final String g;
    private final String h;
    private final boolean i;
    private final an j;
    private final aw k;
    private final cq l;
    private com.monmmo.client.z.l.a m;
    private final Function0 n;

    public ey(jc jc2, m m2, bs bs2, df df2, Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)jc2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.b = jc2;
        this.c = m2;
        this.d = bs2;
        this.e = df2;
        this.f = function1;
        this.g = fh.c("party");
        this.h = "Party";
        this.i = true;
        this.j = new an();
        this.k = new aw();
        this.l = new cq();
        this.n = () -> ey.a(this);
    }

    @Override
    public String a() {
        return this.g;
    }

    @Override
    public String b() {
        return this.h;
    }

    @Override
    public boolean k() {
        return this.i;
    }

    public final void a(int n2) {
        block1: {
            jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)n2);
            if (jd2 == null) {
                return;
            }
            jd jd3 = jd2;
            df df2 = this.e;
            if (df2 == null) break block1;
            df2.b(jd3.a(), this.n);
        }
    }

    private final int c() {
        int n2;
        block3: {
            Object object = this.e;
            if (object == null || (object = ((df)object).b(this.n)) == null || (object = ((bu)object).d()) == null) {
                return -1;
            }
            long l2 = (Long)object;
            List list = this.b.b();
            boolean bl2 = false;
            int n3 = 0;
            for (Object e2 : list) {
                jd jd2 = (jd)e2;
                boolean bl3 = false;
                if (jd2.a() == l2) {
                    n2 = n3;
                    break block3;
                }
                ++n3;
            }
            n2 = -1;
        }
        return n2;
    }

    @Override
    public void a(l l2, com.monmmo.client.z.l.a a2, dt dt2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        this.k.a(dt2);
        db db2 = dt2.a();
        List list = this.b.b();
        this.m = new com.monmmo.client.z.l.a(a2.a() - db2.d(), a2.b() - db2.d(), a2.c() + db2.d() * 2.0f, a2.d() + db2.d() * 2.0f);
        com.monmmo.client.z.l.a a3 = dj.a.a(l2, a2, this.b(), this.d, db2);
        if (list.isEmpty()) {
            dj.a.b(l2, a3, "No Pokemon in the party", this.d, db2);
            return;
        }
        int n2 = this.c();
        dr.a(dr.a, l2, dt2, this.k, a3, this.l, list.size(), db2, this.b(l2, db2), arg_0 -> ey.a(this, ((Number)arg_0).intValue()), null, (arg_0, arg_1) -> ey.a(this, l2, list, db2, n2, ((Number)arg_0).intValue(), (com.monmmo.client.z.l.a)arg_1), 512, null);
    }

    private final float b(l l2, db db2) {
        return l2.a(db2.G()) + l2.a(db2.H()) + 6.0f + db2.e() * 2.0f;
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, jd jd2, db db2, boolean bl2) {
        block9: {
            Object object;
            Object object2;
            String string;
            Integer n2;
            int n3;
            String string2;
            String string3;
            dr.a.a(l2, this.k, a2, db2, bl2);
            com.monmmo.client.z.l.a a3 = bh.a.a(a2, 12.0f);
            Pair pair = bh.a.e(a3, a2.d());
            com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)pair.component1();
            com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)pair.component2();
            float f2 = RangesKt.coerceAtLeast((float)(Math.min(a4.d(), a4.c()) - db2.e()), (float)1.0f);
            l2.a(com.monmmo.client.z.m.a(this.c, jd2.d(), false, 2, null), a4.a() + (a4.c() - f2) / 2.0f, a4.b() + (a4.d() - f2) / 2.0f, f2, f2);
            Pair pair2 = bh.a.c(a5, a5.d() / 2.0f);
            com.monmmo.client.z.l.a a6 = (com.monmmo.client.z.l.a)pair2.component1();
            com.monmmo.client.z.l.a a7 = (com.monmmo.client.z.l.a)pair2.component2();
            String string4 = z.a.a(jd2.i());
            if (string4 == null) {
                string4 = jd2.h() <= 0 ? "FNT" : null;
            }
            String string5 = string3 = string4;
            float f3 = string5 == null ? 0.0f : l2.a(string5, db2.H()) + db2.e();
            Pair pair3 = bh.a.f(a6, f3);
            com.monmmo.client.z.l.a a8 = (com.monmmo.client.z.l.a)pair3.component1();
            com.monmmo.client.z.l.a a9 = (com.monmmo.client.z.l.a)pair3.component2();
            Pair pair4 = bh.a.f(a9, l2.a("Lv 100", db2.G()) + db2.e());
            com.monmmo.client.z.l.a a10 = (com.monmmo.client.z.l.a)pair4.component1();
            com.monmmo.client.z.l.a a11 = (com.monmmo.client.z.l.a)pair4.component2();
            float f4 = dj.a.a(l2, a11, db2.G());
            float f5 = a11.a();
            if (jd2.o()) {
                l2.a(this.d.i(), "*", f5, f4, db2.G());
                f5 += l2.a("* ", db2.G());
            }
            float f6 = ((CharSequence)(string2 = this.b(n3 = this.c.c(jd2)))).length() == 0 ? 0.0f : l2.a(string2, db2.G()) + db2.e() / 2.0f;
            float f7 = RangesKt.coerceAtLeast((float)(a11.f() - f5 - f6), (float)0.0f);
            String string6 = l2.a(this.c.a(jd2), f7, db2.G());
            l2.a(this.d.g(), string6, f5, f4, db2.G());
            if (((CharSequence)string2).length() > 0) {
                l2.a(this.d(n3), string2, f5 + l2.a(string6, db2.G()) + db2.e() / 2.0f, f4, db2.G());
            }
            l2.b(this.d.h(), "Lv " + jd2.g(), a10.f(), f4, db2.G());
            if (string3 != null) {
                l2.b(this.d.j(), string3, a8.f(), dj.a.a(l2, a8, db2.H()), db2.H());
            }
            String string7 = (n2 = this.c.f(jd2)) != null ? jd2.h() + "/" + n2 : jd2.h() + "/?";
            Pair pair5 = bh.a.e(a7, 96.0f + db2.e() + l2.a("999/999", db2.H()));
            com.monmmo.client.z.l.a a12 = (com.monmmo.client.z.l.a)pair5.component1();
            com.monmmo.client.z.l.a a13 = (com.monmmo.client.z.l.a)pair5.component2();
            Pair pair6 = bh.a.e(a12, 96.0f);
            com.monmmo.client.z.l.a a14 = (com.monmmo.client.z.l.a)pair6.component1();
            com.monmmo.client.z.l.a a15 = (com.monmmo.client.z.l.a)pair6.component2();
            this.a(l2, a14, jd2.h(), n2, db2);
            l2.a(this.a(jd2.h(), n2), string7, a15.a() + db2.e(), dj.a.a(l2, a15, db2.H()), db2.H());
            int n4 = jd2.j();
            Object object3 = null;
            if (n4 != 0) {
                string = this.c.f(n4);
                float f8 = RangesKt.coerceAtMost((float)a13.d(), (float)24.0f);
                float f9 = f8 + db2.e() / 2.0f + l2.a(string, db2.H());
                Pair pair7 = bh.a.f(a13, RangesKt.coerceAtMost((float)f9, (float)RangesKt.coerceAtLeast((float)(a13.c() - db2.e()), (float)0.0f)));
                object2 = (com.monmmo.client.z.l.a)pair7.component1();
                object3 = object = (com.monmmo.client.z.l.a)pair7.component2();
                Texture texture = this.c.l(n4);
                if (texture == null) {
                    texture = this.c.d().b("party/marker-item");
                }
                l2.a(texture, ((com.monmmo.client.z.l.a)object2).a(), ((com.monmmo.client.z.l.a)object2).b() + (((com.monmmo.client.z.l.a)object2).d() - f8) / 2.0f, f8, f8);
                float f10 = ((com.monmmo.client.z.l.a)object2).a() + f8 + db2.e() / 2.0f;
                l2.a(this.d.h(), l2.a(string, RangesKt.coerceAtLeast((float)(((com.monmmo.client.z.l.a)object2).f() - f10), (float)0.0f), db2.H()), f10, dj.a.a(l2, (com.monmmo.client.z.l.a)object2, db2.H()), db2.H());
            } else {
                object3 = a13;
            }
            string = (String)this.f.invoke((Object)jd2.a());
            if (string != null) {
                l2.a(this.d.i(), l2.a(string, RangesKt.coerceAtLeast((float)(((com.monmmo.client.z.l.a)object3).c() - db2.e()), (float)0.0f), db2.H()), ((com.monmmo.client.z.l.a)object3).a() + db2.e(), dj.a.a(l2, (com.monmmo.client.z.l.a)object3, db2.H()), db2.H());
                return;
            }
            Object object4 = (m.d)this.c.a().get(jd2.d());
            if (object4 == null || (object4 = ((m.d)object4).c()) == null) break block9;
            object = object2 = object4;
            boolean bl3 = false;
            object4 = !((Collection)object).isEmpty() ? object2 : null;
            if (object4 != null) {
                object = object4;
                bl3 = false;
                float f11 = RangesKt.coerceAtLeast((float)(((com.monmmo.client.z.l.a)object3).c() - db2.e()), (float)0.0f);
                l2.a(this.d.h(), l2.a(CollectionsKt.joinToString$default((Iterable)((Iterable)object), (CharSequence)"/", null, null, (int)0, null, arg_0 -> ey.a((String)arg_0), (int)30, null), f11, db2.H()), ((com.monmmo.client.z.l.a)object3).a() + db2.e(), dj.a.a(l2, (com.monmmo.client.z.l.a)object3, db2.H()), db2.H());
            }
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, int n2, Integer n3, db db2) {
        float f2 = a2.b() + (a2.d() - 7.0f) / 2.0f;
        l2.a(this.k.a(0.165f, 0.188f, 0.290f, 0.92f), a2.a(), f2, a2.c(), 7.0f, 3.5f);
        if (n3 == null || n3 <= 0) {
            return;
        }
        float f3 = RangesKt.coerceIn((float)((float)n2 / (float)n3.intValue()), (float)0.0f, (float)1.0f);
        if (f3 > 0.0f) {
            float fillW = Math.min(a2.c(), Math.max(7.0f, a2.c() * f3));
            l2.a(this.a(n2, n3), a2.a(), f2, fillW, 7.0f, 3.5f);
        }
    }

    private final Color a(int n2, Integer n3) {
        return n3 == null || n3 <= 0 ? this.d.h() : ((float)n2 / (float)n3.intValue() <= 0.2f ? this.d.o() : ((float)n2 / (float)n3.intValue() <= 0.5f ? this.d.n() : this.d.m()));
    }

    private final String b(int n2) {
        switch (n2) {
            case 0: return "M";
            case 1: return "F";
            default: return "";
        }
    }

    private final Color d(int n2) {
        switch (n2) {
            case 0: return this.d.s();
            case 1: return this.d.t();
            default: return this.d.h();
        }
    }

    @Override
    public boolean a(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.k.b(f2, f3);
    }

    @Override
    public boolean a(int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.l.a(n2);
    }

    @Override
    public boolean a(n n2) {
        Intrinsics.checkNotNullParameter((Object)n2, (String)"");
        int n3 = this.b.b().size();
        if (this.j.a(n2, n3, this.l)) {
            return true;
        }
        if (n2.b() != com.monmmo.d.n.a.a) {
            return false;
        }
        switch (WhenMappings.a[n2.a().ordinal()]) {
            case 1: {
                Integer v0 = this.j.a(n3, this.l);
                if (v0 != null) {
                    int var3_3 = ((Number)v0).intValue();
                    boolean var4_4 = false;
                    this.a(var3_3);
                }
                if (n3 > 0) {
                    return true;
                }
                return false;
            }
            case 2: {
                if (this.c() >= 0) {
                    Object v2 = this.e;
                    if (v2 != null && (v2 = ((df)v2).b(this.n)) != null) {
                        ((bu)v2).o();
                    }
                    return true;
                }
                return false;
            }
            default: return false;
        }
    }

    @Override
    public void m() {
        this.j.c();
        this.l.b();
    }

    @Override
    public void e() {
        df df2 = this.e;
        if (df2 != null) {
            df2.d(this.n);
        }
        this.m = null;
        this.j.c();
        this.k.a();
    }

    private static final com.monmmo.client.z.l.a a(ey ey2) {
        return ey2.m;
    }

    private static final Unit a(ey ey2, int n2) {
        ey2.a(n2);
        return Unit.INSTANCE;
    }

    private static final Unit a(ey ey2, l l2, List list, db db2, int n2, int n3, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        ey2.a(l2, a2, (jd)list.get(n3), db2, n3 == n2 || ey2.j.a(n3));
        return Unit.INSTANCE;
    }

    private static final CharSequence a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        String string2 = string;
        Locale locale = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"");
        String string3 = string2.toUpperCase(locale);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
        return string3;
    }

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[com.monmmo.d.a.values().length];
            try {
                nArray[com.monmmo.d.a.e.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.f.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}

