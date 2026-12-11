/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.a.d;
import com.monmmo.client.a.h;
import com.monmmo.client.a.i;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class c {
    public static final c a = new c();

    private c() {
    }

    public final Color a(bs bs2, i i2) {
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)((Object)i2), (String)"");
        if (i2 == i.b) return bs2.h();
        if (i2 == i.c) return bs2.m();
        if (i2 == i.d) return bs2.s();
        if (i2 == i.e) return bs2.t();
        if (i2 == i.f) return bs2.i();
        if (i2 == i.g) return bs2.o();
        throw new NoWhenBranchMatchedException();
    }

    public final List a(com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f3 = a2.c() / (float)b.b().size();
        Iterable iterable = (Iterable)b.b();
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
            b b2 = (b)((Object)t2);
            int n4 = n3;
            Collection collection2 = collection;
            boolean bl4 = false;
            collection2.add(TuplesKt.to((Object)((Object)b2), (Object)new com.monmmo.client.z.l.a(a2.a() + (float)n4 * f3, a2.e() - f2, f3, f2)));
        }
        return (List)collection;
    }

    public final a a(com.monmmo.client.z.l.a a2, float f2, int n2) {
        int n3;
        com.monmmo.client.z.l.a a3;
        int n4;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        List list = this.a(a2, f2);
        float f3 = a2.e() - f2 * 2.0f - 2.0f;
        float f4 = a2.c() / 2.0f;
        List listArg = CollectionsKt.listOf((Object[])new h[]{h.b, h.c});
        boolean bl2 = false;
        Iterable object2 = listArg;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)listArg, (int)10));
        boolean bl3 = false;
        int n5 = 0;
        Iterator iterator = object2.iterator();
        while (iterator.hasNext()) {
            int n6;
            Object t2 = iterator.next();
            if ((n6 = n5++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            h h2 = (h)((Object)t2);
            int n7 = n6;
            Collection collection2 = collection;
            n4 = 0;
            collection2.add(TuplesKt.to((Object)((Object)h2), (Object)new com.monmmo.client.z.l.a(a2.a() + (float)n7 * f4, f3, f4, f2)));
        }
        List list2 = (List)collection;
        com.monmmo.client.z.l.a object = new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), Math.max(24.0f, f2));
        float f5 = f3 - 2.0f;
        float f6 = RangesKt.coerceAtLeast((float)(f5 - object.e() - 2.0f), (float)0.0f);
        float f7 = Math.min(f2 + 34.0f, f6);
        float f8 = Math.min(a2.d() >= 240.0f ? 88.0f : 60.0f, RangesKt.coerceAtLeast((float)(f6 - f7 - 6.0f), (float)0.0f));
        com.monmmo.client.z.l.a a4 = a3 = f8 >= 24.0f ? new com.monmmo.client.z.l.a(a2.a() + 2.0f, object.e() + 2.0f, a2.c() - 4.0f, f8) : null;
        float f9 = f6 - (a4 != null ? a4.d() + 4.0f : 0.0f);
        float f10 = a2.c() / (float)4;
        float f11 = RangesKt.coerceAtLeast((float)((float)Math.floor(f10 / 16.0f) * 16.0f), (float)16.0f);
        int n8 = Math.max(1, (int)(f9 / f7));
        ArrayList arrayList = new ArrayList();
        for (n4 = 0; n4 < n2 && (n3 = n4 / 4) < n8; ++n4) {
            float f12 = a2.a() + (float)(n4 % 4) * f10 + (f10 - f11) / 2.0f;
            float f13 = f5 - (float)(n3 + 1) * f7 + 2.0f;
            ((Collection)arrayList).add(new com.monmmo.client.z.l.a(f12, f13, f11, f7 - 2.0f));
        }
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a2.a() + 2.0f, ((com.monmmo.client.z.l.a)object).e() + 2.0f, a2.c() - 4.0f, f6);
        float f14 = Math.min(28.0f, ((com.monmmo.client.z.l.a)object).d());
        return new a(list, list2, arrayList, (com.monmmo.client.z.l.a)object, a5, 0, a3, null, null, new com.monmmo.client.z.l.a(((com.monmmo.client.z.l.a)object).a() + 2.0f, ((com.monmmo.client.z.l.a)object).b(), f14, ((com.monmmo.client.z.l.a)object).d()), new com.monmmo.client.z.l.a(((com.monmmo.client.z.l.a)object).f() - f14 - 2.0f, ((com.monmmo.client.z.l.a)object).b(), f14, ((com.monmmo.client.z.l.a)object).d()), n8 * 4, 416, null);
    }

    public final int a(com.monmmo.client.a.b b2, int n2) {
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        if (n2 <= 0) {
            return 0;
        }
        return b2.b() / n2 * n2;
    }

    public final void a(l l2, bs bs2, List list, b b2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        Intrinsics.checkNotNullParameter((Object)((Object)b2), (String)"");
        for (Object p : list) {
            Pair pair = (Pair)p;
            b b3 = (b)((Object)pair.component1());
            com.monmmo.client.z.l.a a2 = (com.monmmo.client.z.l.a)pair.component2();
            boolean bl2 = b3 == b2;
            l2.a(bl2 ? bs2.f() : bs2.e(), bl2 ? bs2.i() : bs2.b(), a2.a() + 2.0f, a2.b() + 1.0f, Math.max(a2.c() - 4.0f, 1.0f), Math.max(a2.d() - 2.0f, 1.0f), 7.0f, bl2 ? 1.25f : 1.0f);
            String string = b3 == b.b ? "JOURNAL" : b3.a();
            float f3 = Math.min(f2, (a2.c() - 6.0f) / RangesKt.coerceAtLeast((float)l2.a(string, 1.0f), (float)1.0f));
            l2.c(bl2 ? bs2.g() : bs2.h(), string, a2.a() + a2.c() / 2.0f, a2.e() - 2.0f, f3);
        }
    }

    public final a a(l l2, com.monmmo.client.z.l.a a2, com.monmmo.client.a.b b2, bs bs2, float f2, m m2) {
        Object object;
        Object object2;
        Object object3;
        float f3;
        String string;
        float f4;
        a a3;
        int n2;
        List list;
        com.monmmo.client.z.l.a a4;
                Intrinsics.checkNotNullParameter((Object)l2, (String)"");
                Intrinsics.checkNotNullParameter((Object)a2, (String)"");
                Intrinsics.checkNotNullParameter((Object)b2, (String)"");
                Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
                float f5 = l2.a(f2) + 4.0f;
                list = b2.g();
                a a5 = this.a(a2, f5, list.size());
                n2 = this.a(b2, a5.l());
                List list2 = CollectionsKt.drop((Iterable)list, (int)n2);
                a3 = this.a(a2, f5, list2.size());
                this.a(l2, bs2, a3.a(), b.b, f2);
                for (Object p : a3.b()) {
                    Pair pair = (Pair)p;
                    h h2 = (h)((Object)pair.component1());
                    a4 = (com.monmmo.client.z.l.a)pair.component2();
                    boolean bl2 = h2 == b2.a();
                    l2.a(bl2 ? bs2.f() : bs2.e(), bl2 ? bs2.i() : bs2.b(), a4.a() + 2.0f, a4.b() + 1.0f, Math.max(a4.c() - 4.0f, 1.0f), Math.max(a4.d() - 2.0f, 1.0f), 6.0f, bl2 ? 1.2f : 1.0f);
                    l2.c(bl2 ? bs2.g() : bs2.h(), h2.b(), a4.a() + a4.c() / 2.0f, a4.e() - 2.0f, f2);
                }
                Iterator it5 = ((Iterable)a3.c()).iterator();
                int n3 = 0;
                while (it5.hasNext()) {
                    int n4 = n3++;
                    a4 = (com.monmmo.client.z.l.a)it5.next();
                    d d2 = (d)list2.get(n4);
                    this.a(l2, bs2, a4, d2, n2 + n4 == b2.b(), f2, m2);
                }
                Object object5 = b2.e();
                if (list.isEmpty()) {
                    Object object6 = object5;
                    if (object6 == null) {
                        object6 = b2.h() ? "Loading..." : "No achievements yet.";
                    }
                    Object object7 = object6;
                    l2.c(object5 != null ? bs2.j() : bs2.h(), (String)object7, a2.a() + a2.c() / 2.0f, a2.b() + a2.d() / 2.0f, f2);
                }
                f4 = f2 * 0.75f;
                string = b2.c() ? "B back  Left/Right art" : "A read";
                f3 = a3.d().b() + (a3.d().d() + l2.b(f4)) / 2.0f;
                String banner = (object5 != null && !((Collection)list).isEmpty()) ? (String)object5 : b2.o();
                if (b2.c()) {
                    float f6 = l2.a(string, f4) + 8.0f;
                    l2.a(bs2.h(), l2.a(banner, a2.c() - f6 - 4.0f, f4), a3.d().a() + 2.0f, f3, f4);
                    l2.b(bs2.h(), string, a3.d().f() - 2.0f, f3, f4);
                } else {
                    int n5 = (list.size() + a3.l() - 1) / a3.l();
                    int n6 = list.isEmpty() ? 0 : n2 / a3.l() + 1;
                    object2 = n6 + " / " + n5;
                    com.monmmo.client.z.l.a a6 = a3.j();
                    if (a6 == null) {
                        String string2 = "Required value was null.";
                        throw new IllegalStateException(string2.toString());
                    }
                    com.monmmo.client.z.l.a a7 = a6;
                    com.monmmo.client.z.l.a a8 = a3.k();
                    if (a8 == null) {
                        String string3 = "Required value was null.";
                        throw new IllegalStateException(string3.toString());
                    }
                    com.monmmo.client.z.l.a a9 = a8;
                    com.monmmo.client.z.b.a.a(l2, bs2, a7, "<", f2, n2 > 0);
                    com.monmmo.client.z.b.a.a(l2, bs2, a9, ">", f2, n2 + a3.l() < list.size());
                    l2.c(bs2.g(), (String)object2, a2.a() + a2.c() / 2.0f, f3, f4);
                    float f7 = a7.f() + 5.0f;
                    float f8 = a9.a() - 5.0f;
                    float f9 = RangesKt.coerceAtLeast((float)((f8 - f7 - l2.a((String)object2, f4)) / 2.0f - 6.0f), (float)0.0f);
                    l2.a(bs2.h(), l2.a(banner, f9, f4), f7, f3, f4);
                    l2.b(bs2.h(), l2.a(string, f9, f4), f8, f3, f4);
                }
        d d3 = b2.n();
        Object object8 = object3 = b2.c() ? a3.e() : a3.g();
        if (d3 != null && object3 != null) {
            this.a(l2, bs2, (com.monmmo.client.z.l.a)object3, d3, Math.min(f2, ((com.monmmo.client.z.l.a)object3).d() / 70.0f), m2, b2.d(), b2.c());
        }
        Pair object2Pair = b2.c() && d3 != null && com.monmmo.client.z.b.a.a(d3.l()) > 1 && object3 != null ? com.monmmo.client.z.b.a.a((com.monmmo.client.z.l.a)object3, l2.a(Math.min(f2, ((com.monmmo.client.z.l.a)object3).d() / 70.0f)), b2.c()) : null;
        return new a(
            a3.a(), a3.b(), a3.c(), a3.d(),
            b2.c() ? a3.e() : null,
            n2,
            a3.g(),
            object2Pair != null ? (com.monmmo.client.z.l.a)object2Pair.getFirst() : null,
            object2Pair != null ? (com.monmmo.client.z.l.a)object2Pair.getSecond() : null,
            b2.c() ? null : a3.j(),
            b2.c() ? null : a3.k(),
            a3.l()
        );
    }

    public final boolean a(a a2, com.monmmo.client.a.b b2, float f2, float f3, Function1 function1) {
        int n2;
        block16: {
            int n3;
            Object v9;
            Pair pair;
            boolean bl2;
            Iterable iterable;
            block15: {
                Object v0;
                boolean bl3;
                Object object;
                block14: {
                    Intrinsics.checkNotNullParameter((Object)a2, (String)"");
                    Intrinsics.checkNotNullParameter((Object)b2, (String)"");
                    Intrinsics.checkNotNullParameter((Object)function1, (String)"");
                    iterable = a2.a();
                    bl2 = false;
                    for (Object object2 : iterable) {
                        Pair p = (Pair)object2;
                        bl3 = false;
                        if (!((com.monmmo.client.z.l.a)p.getSecond()).a(f2, f3)) continue;
                        v0 = object2;
                        break block14;
                    }
                    v0 = null;
                }
                pair = (Pair)v0;
                if (pair != null) {
                    Pair pair2 = pair;
                    boolean bl4 = false;
                    function1.invoke(pair2.getFirst());
                    return true;
                }
                com.monmmo.client.z.l.a a3 = a2.j();
                boolean bl5 = a3 != null ? a3.a(f2, f3) : false;
                if (bl5) {
                    b2.b(-1, a2.l());
                    return true;
                }
                com.monmmo.client.z.l.a a4 = a2.k();
                boolean bl6 = a4 != null ? a4.a(f2, f3) : false;
                if (bl6) {
                    b2.b(1, a2.l());
                    return true;
                }
                com.monmmo.client.z.l.a a5 = a2.h();
                boolean bl7 = a5 != null ? a5.a(f2, f3) : false;
                if (bl7) {
                    return b2.b(-1);
                }
                com.monmmo.client.z.l.a a6 = a2.i();
                boolean bl8 = a6 != null ? a6.a(f2, f3) : false;
                if (bl8) {
                    return b2.b(1);
                }
                iterable = a2.b();
                bl2 = false;
                for (Object object2 : iterable) {
                    Pair p = (Pair)object2;
                    bl3 = false;
                    if (!((com.monmmo.client.z.l.a)p.getSecond()).a(f2, f3)) continue;
                    v9 = object2;
                    break block15;
                }
                v9 = null;
            }
            pair = (Pair)v9;
            if (pair != null) {
                Pair pair3 = pair;
                boolean bl9 = false;
                b2.a((h)((Object)pair3.getFirst()));
                return true;
            }
            if (a2.e() != null) {
                b2.s();
                return true;
            }
            iterable = a2.c();
            bl2 = false;
            int n4 = 0;
            n2 = -1;
            for (Object object : iterable) {
                com.monmmo.client.z.l.a a7 = (com.monmmo.client.z.l.a)object;
                boolean bl10 = false;
                if (a7.a(f2, f3)) {
                    n2 = n4;
                    break block16;
                }
                ++n4;
            }
        }
        if (n2 >= 0) {
            int n5 = a2.f() + n2;
            if (n5 == b2.b()) {
                b2.r();
            } else {
                b2.a(n5);
            }
            return true;
        }
        return false;
    }

    private final void a(l l2, bs bs2, com.monmmo.client.z.l.a a2, d d2, boolean bl2, float f2, m m2) {
        l2.a(bl2 ? bs2.f() : bs2.e(), bl2 ? bs2.i() : bs2.b(), a2.a() + 2.0f, a2.b() + 1.0f, Math.max(a2.c() - 4.0f, 1.0f), Math.max(a2.d() - 2.0f, 1.0f), 8.0f, bl2 ? 1.3f : 1.0f);
        float f3 = f2 * 0.75f;
        float f4 = l2.a(f3);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + 6.0f, a2.b() + f4 + 4.0f, a2.c() - 12.0f, RangesKt.coerceAtLeast((float)(a2.d() - f4 - 8.0f), (float)1.0f));
        com.monmmo.client.z.b.a(com.monmmo.client.z.b.a, l2, bs2, a3, d2.f(), d2.l(), m2, 0, 64, null);
        l2.c(d2.g() ? bs2.g() : bs2.h(), l2.a(d2.b(), a2.c() - 8.0f, f3), a2.a() + a2.c() / 2.0f, a2.b() + f4 + 1.0f, f3);
        l2.a(d2.g() ? this.a(bs2, d2.e()) : bs2.v(), a2.a() + 5.0f, a2.e() - 8.0f, 5.0f, 5.0f, 2.5f);
        Integer n2 = d2.k();
        if (!d2.g() && n2 != null && n2 > 0) {
            Long l3 = d2.j();
            float f5 = RangesKt.coerceIn((float)((float)(l3 != null ? l3 : 0L) / (float)n2.intValue()), (float)0.0f, (float)1.0f);
            float barW = (a2.c() - 10.0f) * f5;
            if (barW > 0.5f) {
                l2.a(this.a(bs2, d2.e()), a2.a() + 5.0f, a2.b() + 3.0f, barW, 2.5f, 1.25f);
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void a(l var1_1, bs var2_2, com.monmmo.client.z.l.a var3_3, d var4_4, float var5_5, m var6_6, int var7_7, boolean var8_8) {
        String var9_18;
        if (var4_4.g()) {
            Object rawDate = var4_4.h();
            String dateStr = rawDate != null ? StringsKt.take((String)rawDate.toString(), (int)10) : "";
            String byRaw = var4_4.i();
            String byStr = (byRaw != null && byRaw.length() > 0) ? (" by " + byRaw) : "";
            var9_18 = "Unlocked " + dateStr + byStr;
        } else {
            String prog = com.monmmo.client.a.b.a.a(var4_4);
            var9_18 = prog != null ? ("Progress " + prog) : "Locked";
        }
        Float v7 = null;
        Integer v5 = var4_4.k();
        if (v5 != null && v5.intValue() > 0) {
            Long v6 = var4_4.j();
            v7 = Float.valueOf((float)(v6 != null ? v6.longValue() : 0L) / (float)v5.intValue());
        }
        com.monmmo.client.z.b.a.a(var1_1, var2_2, var3_3, var4_4.b(), var4_4.c(), var4_4.e(), var4_4.d(), var9_18, var4_4.f(), var4_4.l(), var6_6, var7_7, var5_5, var8_8, v7);
    }

    public static final class a {
        private final List a;
        private final List b;
        private final List c;
        private final com.monmmo.client.z.l.a d;
        private final com.monmmo.client.z.l.a e;
        private final int f;
        private final com.monmmo.client.z.l.a g;
        private final com.monmmo.client.z.l.a h;
        private final com.monmmo.client.z.l.a i;
        private final com.monmmo.client.z.l.a j;
        private final com.monmmo.client.z.l.a k;
        private final int l;

        public a(List list, List list2, List list3, com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, int n2, com.monmmo.client.z.l.a a4, com.monmmo.client.z.l.a a5, com.monmmo.client.z.l.a a6, com.monmmo.client.z.l.a a7, com.monmmo.client.z.l.a a8, int n3) {
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            Intrinsics.checkNotNullParameter((Object)list2, (String)"");
            Intrinsics.checkNotNullParameter((Object)list3, (String)"");
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            this.a = list;
            this.b = list2;
            this.c = list3;
            this.d = a2;
            this.e = a3;
            this.f = n2;
            this.g = a4;
            this.h = a5;
            this.i = a6;
            this.j = a7;
            this.k = a8;
            this.l = n3;
        }

        public /* synthetic */ a(List list, List list2, List list3, com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, int n2, com.monmmo.client.z.l.a a4, com.monmmo.client.z.l.a a5, com.monmmo.client.z.l.a a6, com.monmmo.client.z.l.a a7, com.monmmo.client.z.l.a a8, int n3, int n4, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n4 & 0x20) != 0) {
                n2 = 0;
            }
            if ((n4 & 0x40) != 0) {
                a4 = null;
            }
            if ((n4 & 0x80) != 0) {
                a5 = null;
            }
            if ((n4 & 0x100) != 0) {
                a6 = null;
            }
            if ((n4 & 0x200) != 0) {
                a7 = null;
            }
            if ((n4 & 0x400) != 0) {
                a8 = null;
            }
            if ((n4 & 0x800) != 0) {
                n3 = 0;
            }
            this(list, list2, list3, a2, a3, n2, a4, a5, a6, a7, a8, n3);
        }

        public final List a() {
            return this.a;
        }

        public final List b() {
            return this.b;
        }

        public final List c() {
            return this.c;
        }

        public final com.monmmo.client.z.l.a d() {
            return this.d;
        }

        public final com.monmmo.client.z.l.a e() {
            return this.e;
        }

        public final int f() {
            return this.f;
        }

        public final com.monmmo.client.z.l.a g() {
            return this.g;
        }

        public final com.monmmo.client.z.l.a h() {
            return this.h;
        }

        public final com.monmmo.client.z.l.a i() {
            return this.i;
        }

        public final com.monmmo.client.z.l.a j() {
            return this.j;
        }

        public final com.monmmo.client.z.l.a k() {
            return this.k;
        }

        public final int l() {
            return this.l;
        }

        public final a a(List list, List list2, List list3, com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, int n2, com.monmmo.client.z.l.a a4, com.monmmo.client.z.l.a a5, com.monmmo.client.z.l.a a6, com.monmmo.client.z.l.a a7, com.monmmo.client.z.l.a a8, int n3) {
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            Intrinsics.checkNotNullParameter((Object)list2, (String)"");
            Intrinsics.checkNotNullParameter((Object)list3, (String)"");
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            return new a(list, list2, list3, a2, a3, n2, a4, a5, a6, a7, a8, n3);
        }

        public static /* synthetic */ a a(a a2, List list, List list2, List list3, com.monmmo.client.z.l.a a3, com.monmmo.client.z.l.a a4, int n2, com.monmmo.client.z.l.a a5, com.monmmo.client.z.l.a a6, com.monmmo.client.z.l.a a7, com.monmmo.client.z.l.a a8, com.monmmo.client.z.l.a a9, int n3, int n4, Object object) {
            if ((n4 & 1) != 0) {
                list = a2.a;
            }
            if ((n4 & 2) != 0) {
                list2 = a2.b;
            }
            if ((n4 & 4) != 0) {
                list3 = a2.c;
            }
            if ((n4 & 8) != 0) {
                a3 = a2.d;
            }
            if ((n4 & 0x10) != 0) {
                a4 = a2.e;
            }
            if ((n4 & 0x20) != 0) {
                n2 = a2.f;
            }
            if ((n4 & 0x40) != 0) {
                a5 = a2.g;
            }
            if ((n4 & 0x80) != 0) {
                a6 = a2.h;
            }
            if ((n4 & 0x100) != 0) {
                a7 = a2.i;
            }
            if ((n4 & 0x200) != 0) {
                a8 = a2.j;
            }
            if ((n4 & 0x400) != 0) {
                a9 = a2.k;
            }
            if ((n4 & 0x800) != 0) {
                n3 = a2.l;
            }
            return a2.a(list, list2, list3, a3, a4, n2, a5, a6, a7, a8, a9, n3);
        }

        public String toString() {
            return "Layout(pageTabs=" + this.a + ", scopeTabs=" + this.b + ", cells=" + this.c + ", footer=" + this.d + ", detail=" + this.e + ", first=" + this.f + ", preview=" + this.g + ", previousArt=" + this.h + ", nextArt=" + this.i + ", previousPage=" + this.j + ", nextPage=" + this.k + ", pageSize=" + this.l + ")";
        }

        public int hashCode() {
            int n2 = ((Object)this.a).hashCode();
            n2 = n2 * 31 + ((Object)this.b).hashCode();
            n2 = n2 * 31 + ((Object)this.c).hashCode();
            n2 = n2 * 31 + this.d.hashCode();
            n2 = n2 * 31 + (this.e == null ? 0 : this.e.hashCode());
            n2 = n2 * 31 + Integer.hashCode(this.f);
            n2 = n2 * 31 + (this.g == null ? 0 : this.g.hashCode());
            n2 = n2 * 31 + (this.h == null ? 0 : this.h.hashCode());
            n2 = n2 * 31 + (this.i == null ? 0 : this.i.hashCode());
            n2 = n2 * 31 + (this.j == null ? 0 : this.j.hashCode());
            n2 = n2 * 31 + (this.k == null ? 0 : this.k.hashCode());
            n2 = n2 * 31 + Integer.hashCode(this.l);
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
            if (!Intrinsics.areEqual((Object)this.a, (Object)a2.a)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.b, (Object)a2.b)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.c, (Object)a2.c)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.d, (Object)a2.d)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.e, (Object)a2.e)) {
                return false;
            }
            if (this.f != a2.f) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.g, (Object)a2.g)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.h, (Object)a2.h)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.i, (Object)a2.i)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.j, (Object)a2.j)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.k, (Object)a2.k)) {
                return false;
            }
            return this.l == a2.l;
        }
    }

    public static enum b {
        a("CARD"),
        b("ACHIEVEMENTS");
        private final String c;
        private static final EnumEntries e = EnumEntriesKt.enumEntries((Enum[])values());

        private b(String c) {
            this.c = c;
        }

        public final String a() {
            return this.c;
        }

        public static EnumEntries b() {
            return e;
        }
    }
}

