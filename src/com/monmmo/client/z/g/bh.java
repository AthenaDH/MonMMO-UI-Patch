/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.g;

import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.t;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class bh {
    public static final bh a = new bh();

    private bh() {
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return new com.monmmo.client.z.l.a(a2.a() + (a2.c() - db2.r()) / 2.0f, a2.b() + db2.w(), db2.r(), db2.r());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, db db2, t t2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)t2, (String)"");
        float f2 = RangesKt.coerceIn((float)f, (float)0.0f, (float)1.0f);
        com.monmmo.client.z.l.a a3 = this.a(a2, db2);
        float f3 = this.a(db2, t2);
        float f4 = RangesKt.coerceAtLeast((float)(db2.r() + (f3 - db2.r()) * f2), (float)db2.r());
        float maxW = RangesKt.coerceAtLeast((float)(a2.c() - db2.w() * 2.0f), (float)db2.r());
        float w = Math.min(f4, maxW);
        float f5 = RangesKt.coerceAtLeast((float)(a2.a() + (a2.c() - w) / 2.0f), (float)(a2.a() + db2.w()));
        float f6 = db2.t() * (1.0f + (float)(t2.a() - 1) * f2);
        return HudLayout.placeScalable("dock", new com.monmmo.client.z.l.a(f5, a3.b(), w, f6), a2.c(), a2.d());
    }

    public final int a(db db2) {
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return RangesKt.coerceAtLeast((int)db2.u(), (int)1);
    }

    public final float b(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return this.a(a2, db2).b() + db2.t() * (float)this.a(db2);
    }

    public final float a(com.monmmo.client.z.l.a a2, db db2, t t2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)t2, (String)"");
        return this.a(a2, db2, t2, 1.0f).a();
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n, int n2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        int n3 = RangesKt.coerceAtLeast((int)n, (int)1);
        float f = a2.d() / (float)n3;
        int n4 = RangesKt.coerceIn((int)n2, (int)0, (int)(n3 - 1));
        return new com.monmmo.client.z.l.a(a2.a(), a2.e() - (float)(n4 + 1) * f, a2.c(), f);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, db db2, int n, int n2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return this.a(a2, this.a(a2, n, n2).e(), db2, 12.0f);
    }

    public final int a(com.monmmo.client.z.l.a a2, db db2, List list, List list2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        if (list.isEmpty()) {
            return 0;
        }
        float f = RangesKt.coerceAtLeast((float)(a2.c() - db2.w() * 2.0f - db2.r() - db2.x()), (float)0.0f);
        for (int i = list.size(); 0 < i; --i) {
            if (!(this.a(db2, list.subList(0, i), list2).c() <= f)) continue;
            return i;
        }
        return 0;
    }

    public final t a(db db2, List list, List list2) {
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        return list2 == null ? t.a.a(list, this.a(db2), db2.y()) : t.a.a(list, t.a.a(list2, list.size()), db2.y());
    }

    public final float a(db db2, t t2) {
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)t2, (String)"");
        return db2.x() + t2.c() + db2.r();
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, db db2, int n, t t2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)t2, (String)"");
        float f = a2.f() - db2.r();
        if (t2.b() == 0) {
            return new com.monmmo.client.z.l.a(f, a2.b(), 0.0f, a2.d() / (float)t2.a());
        }
        com.monmmo.client.z.l.a a3 = this.a(a2, t2.a(), t2.a(n));
        return new com.monmmo.client.z.l.a(f - t2.b(n), a3.b(), t2.c(n), a3.d());
    }

    public final boolean b(com.monmmo.client.z.l.a a2, db db2, int n, t t2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)t2, (String)"");
        return this.a(a2, db2, n, t2).a() >= a2.a() + 8.0f;
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, db db2, int n, t t2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)t2, (String)"");
        com.monmmo.client.z.l.a a3 = this.a(a2, db2, n, t2);
        return this.b(a3, a3.a(), db2, this.a(db2, a3.d()));
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, db db2, int n, t t2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)t2, (String)"");
        return this.a(this.a(a2, db2, n, t2));
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        return new com.monmmo.client.z.l.a(a2.a() + 6.0f, a2.b() + 8.0f, RangesKt.coerceAtLeast((float)(a2.c() - 12.0f), (float)0.0f), RangesKt.coerceAtLeast((float)(a2.d() - 16.0f), (float)0.0f));
    }

    public final a a(com.monmmo.client.z.l.a a2, db db2, float f, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        a a3 = this.c(a2, db2);
        float f3 = db.a.a().G() > 0.0f ? db2.G() / db.a.a().G() : 1.0f;
        float f4 = RangesKt.coerceAtMost((float)(f * f3), (float)RangesKt.coerceAtLeast((float)(a2.c() - db2.w() * 2.0f), (float)1.0f));
        float f5 = RangesKt.coerceAtMost((float)(f2 * f3), (float)RangesKt.coerceAtLeast((float)(a2.d() - db2.w() * 2.0f), (float)1.0f));
        return new a(a3.a() + a3.c() - f4, a3.b(), f4, f5);
    }

    public final a c(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        float f = RangesKt.coerceIn((float)(a2.c() * 0.46f), (float)db2.z(), (float)db2.B());
        float f2 = RangesKt.coerceIn((float)(a2.d() * 0.52f), (float)db2.A(), (float)db2.C());
        return new a(a2.f() - db2.w() - f, this.b(a2, db2) + db2.e(), f, f2);
    }

    public final a a(a a2, com.monmmo.client.z.l.a a3, db db2, float f, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        float f3 = this.b(a3, db2) + db2.e();
        float f4 = RangesKt.coerceAtLeast((float)(a3.c() - f2 * 2.0f), (float)1.0f);
        float f5 = RangesKt.coerceIn((float)a2.c(), (float)Math.min(db2.z(), f4), (float)Math.min(db2.B(), f4));
        float f6 = a3.a() + f2;
        float f7 = RangesKt.coerceAtLeast((float)(a3.f() - f2 - f5), (float)f6);
        float f8 = RangesKt.coerceIn((float)a2.a(), (float)f6, (float)f7);
        boolean bl = f8 + f5 <= f - db2.e();
        float f9 = bl ? a3.b() + f2 : f3;
        float f10 = RangesKt.coerceAtLeast((float)(a3.e() - f9 - f2), (float)1.0f);
        float f11 = RangesKt.coerceIn((float)a2.d(), (float)Math.min(db2.A(), f10), (float)Math.min(db2.C(), f10));
        float f12 = RangesKt.coerceAtLeast((float)(a3.e() - f2 - f11), (float)f9);
        return new a(f8, RangesKt.coerceIn((float)a2.b(), (float)f9, (float)f12), f5, f11);
    }

    public static /* synthetic */ a a(bh bh2, a a2, com.monmmo.client.z.l.a a3, db db2, float f, float f2, int n, Object object) {
        if ((n & 8) != 0) {
            f = a3.a();
        }
        if ((n & 0x10) != 0) {
            f2 = db2.w();
        }
        return bh2.a(a2, a3, db2, f, f2);
    }

    public final com.monmmo.client.z.l.a b(a a2, com.monmmo.client.z.l.a a3, db db2, float f, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        a a4 = this.a(a2, a3, db2, f, f2);
        boolean bl = false;
        return new com.monmmo.client.z.l.a(a4.a(), a4.b(), a4.c(), a4.d());
    }

    public final a a(a a2, com.monmmo.client.z.l.a a3, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        float f = RangesKt.coerceIn((float)a2.c(), (float)0.0f, (float)RangesKt.coerceAtLeast((float)(a3.c() - db2.w() * 2.0f), (float)0.0f));
        float f2 = RangesKt.coerceIn((float)a2.d(), (float)0.0f, (float)RangesKt.coerceAtLeast((float)(a3.d() - db2.w() * 2.0f), (float)0.0f));
        float f3 = a3.a() + db2.w();
        float f4 = a3.b() + db2.w();
        return new a(RangesKt.coerceIn((float)a2.a(), (float)f3, (float)RangesKt.coerceAtLeast((float)(a3.f() - db2.w() - f), (float)f3)), RangesKt.coerceIn((float)a2.b(), (float)f4, (float)RangesKt.coerceAtLeast((float)(a3.e() - db2.w() - f2), (float)f4)), f, f2);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return this.b(a2, db2.d());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new com.monmmo.client.z.l.a(a2.a() + f, a2.b(), RangesKt.coerceAtLeast((float)(a2.c() - f * 2.0f), (float)0.0f), a2.d());
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return new com.monmmo.client.z.l.a(a2.a() + f, a2.b() + f, RangesKt.coerceAtLeast((float)(a2.c() - f * 2.0f), (float)0.0f), RangesKt.coerceAtLeast((float)(a2.d() - f * 2.0f), (float)0.0f));
    }

    public final Pair c(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = RangesKt.coerceIn((float)f, (float)0.0f, (float)RangesKt.coerceAtLeast((float)a2.d(), (float)0.0f));
        return TuplesKt.to((Object)new com.monmmo.client.z.l.a(a2.a(), a2.e() - f2, a2.c(), f2), (Object)new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), a2.d() - f2));
    }

    public final Pair d(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = RangesKt.coerceIn((float)f, (float)0.0f, (float)RangesKt.coerceAtLeast((float)a2.d(), (float)0.0f));
        return TuplesKt.to((Object)new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), f2), (Object)new com.monmmo.client.z.l.a(a2.a(), a2.b() + f2, a2.c(), a2.d() - f2));
    }

    public final Pair e(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = RangesKt.coerceIn((float)f, (float)0.0f, (float)RangesKt.coerceAtLeast((float)a2.c(), (float)0.0f));
        return TuplesKt.to((Object)new com.monmmo.client.z.l.a(a2.a(), a2.b(), f2, a2.d()), (Object)new com.monmmo.client.z.l.a(a2.a() + f2, a2.b(), a2.c() - f2, a2.d()));
    }

    public final Pair f(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = RangesKt.coerceIn((float)f, (float)0.0f, (float)RangesKt.coerceAtLeast((float)a2.c(), (float)0.0f));
        return TuplesKt.to((Object)new com.monmmo.client.z.l.a(a2.f() - f2, a2.b(), f2, a2.d()), (Object)new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c() - f2, a2.d()));
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f, db db2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        float f3 = RangesKt.coerceAtMost((float)f2, (float)(a2.c() / 2.0f));
        float f4 = RangesKt.coerceAtLeast((float)db2.g(), (float)0.0f);
        return new com.monmmo.client.z.l.a(a2.a() + f3, f - f4 / 2.0f, RangesKt.coerceAtLeast((float)(a2.c() - f3 * 2.0f), (float)0.0f), f4);
    }

    public static /* synthetic */ com.monmmo.client.z.l.a a(bh bh2, com.monmmo.client.z.l.a a2, float f, db db2, float f2, int n, Object object) {
        if ((n & 8) != 0) {
            f2 = db2.h();
        }
        return bh2.a(a2, f, db2, f2);
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2, float f, db db2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        float f3 = RangesKt.coerceAtMost((float)f2, (float)(a2.d() / 2.0f));
        float f4 = RangesKt.coerceAtLeast((float)db2.g(), (float)0.0f);
        return new com.monmmo.client.z.l.a(f, a2.b() + f3, f4, RangesKt.coerceAtLeast((float)(a2.d() - f3 * 2.0f), (float)0.0f));
    }

    public static /* synthetic */ com.monmmo.client.z.l.a b(bh bh2, com.monmmo.client.z.l.a a2, float f, db db2, float f2, int n, Object object) {
        if ((n & 8) != 0) {
            f2 = db2.h();
        }
        return bh2.b(a2, f, db2, f2);
    }

    public final float a(db db2, float f) {
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return db2.f() <= 0.0f ? 0.0f : f * db2.h() / db2.f();
    }

    public final List a(com.monmmo.client.z.l.a a2, int n) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (n <= 0 || a2.d() <= 0.0f) {
            return CollectionsKt.emptyList();
        }
        float f = a2.d() / (float)n;
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n);
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl2 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n2;
            int n3 = n2 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl3 = false;
            collection2.add(new com.monmmo.client.z.l.a(a2.a(), a2.e() - (float)(n3 + 1) * f, a2.c(), f));
        }
        return (List)collection;
    }

    public final List b(com.monmmo.client.z.l.a a2, int n) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (n <= 0 || a2.c() <= 0.0f) {
            return CollectionsKt.emptyList();
        }
        float f = a2.c() / (float)n;
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n);
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl2 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n2;
            int n3 = n2 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl3 = false;
            collection2.add(new com.monmmo.client.z.l.a(a2.a() + (float)n3 * f, a2.b(), f, a2.d()));
        }
        return (List)collection;
    }

    public final List a(com.monmmo.client.z.l.a a2, db db2, int n) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return this.a(a2, db2.f(), n);
    }

    public final List a(com.monmmo.client.z.l.a a2, float f, int n) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (n <= 0 || f <= 0.0f) {
            return CollectionsKt.emptyList();
        }
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n);
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl2 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n2;
            int n3 = n2 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl3 = false;
            collection2.add(new com.monmmo.client.z.l.a(a2.a(), a2.e() - (float)(n3 + 1) * f, a2.c(), f));
        }
        return (List)collection;
    }

    public final List a(List list, db db2) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        if (list.size() <= 1) {
            return CollectionsKt.emptyList();
        }
        Iterable iterable = (Iterable)RangesKt.until((int)1, (int)list.size());
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl2 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n;
            int n2 = n = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl3 = false;
            collection2.add(bh.a(a, (com.monmmo.client.z.l.a)list.get(n2), ((com.monmmo.client.z.l.a)list.get(n2)).e(), db2, 0.0f, 8, null));
        }
        return (List)collection;
    }

    public final com.monmmo.client.z.l.a e(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return new com.monmmo.client.z.l.a(a2.f() - db2.p(), a2.b(), RangesKt.coerceAtMost((float)db2.p(), (float)a2.c()), a2.d());
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, int n, int n2, int n3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (n <= 0 || n2 <= 0 || n <= n2) {
            return a2;
        }
        float f = RangesKt.coerceIn((float)((float)n2 / (float)n), (float)0.0f, (float)1.0f);
        float f2 = RangesKt.coerceAtMost((float)RangesKt.coerceAtLeast((float)(a2.d() * f), (float)18.0f), (float)a2.d());
        float f3 = n - n2;
        float f4 = RangesKt.coerceIn((float)((float)RangesKt.coerceIn((int)n3, (int)0, (int)(n - n2)) / f3), (float)0.0f, (float)1.0f);
        return new com.monmmo.client.z.l.a(a2.a(), a2.e() - f2 - (a2.d() - f2) * f4, a2.c(), f2);
    }

    public final int g(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return f <= 0.0f ? 0 : RangesKt.coerceAtLeast((int)((int)(a2.d() / f)), (int)0);
    }

    public static final class a {
        public static final a_ a = new a_(null);
        private final float b;
        private final float c;
        private final float d;
        private final float e;

        public a(float f, float f2, float f3, float f4) {
            this.b = f;
            this.c = f2;
            this.d = f3;
            this.e = f4;
        }

        public final float a() {
            return this.b;
        }

        public final float b() {
            return this.c;
        }

        public final float c() {
            return this.d;
        }

        public final float d() {
            return this.e;
        }

        public final String e() {
            String string = "%.1f,%.1f,%.1f,%.1f";
            Locale locale = Locale.ROOT;
            Object[] objectArray = new Object[]{Float.valueOf(this.b), Float.valueOf(this.c), Float.valueOf(this.d), Float.valueOf(this.e)};
            String string2 = String.format(locale, string, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"");
            return string2;
        }

        public final a a(float f, float f2, float f3, float f4) {
            return new a(f, f2, f3, f4);
        }

        public static /* synthetic */ a a(a a2, float f, float f2, float f3, float f4, int n, Object object) {
            if ((n & 1) != 0) {
                f = a2.b;
            }
            if ((n & 2) != 0) {
                f2 = a2.c;
            }
            if ((n & 4) != 0) {
                f3 = a2.d;
            }
            if ((n & 8) != 0) {
                f4 = a2.e;
            }
            return a2.a(f, f2, f3, f4);
        }

        public String toString() {
            return "Geometry(x=" + this.b + ", y=" + this.c + ", w=" + this.d + ", h=" + this.e + ")";
        }

        public int hashCode() {
            int n = Float.hashCode(this.b);
            n = n * 31 + Float.hashCode(this.c);
            n = n * 31 + Float.hashCode(this.d);
            n = n * 31 + Float.hashCode(this.e);
            return n;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            if (Float.compare(this.b, a2.b) != 0) {
                return false;
            }
            if (Float.compare(this.c, a2.c) != 0) {
                return false;
            }
            if (Float.compare(this.d, a2.d) != 0) {
                return false;
            }
            return Float.compare(this.e, a2.e) == 0;
        }

        public static final class a_ {
            private a_() {
            }

            public final a a(String string) {
                boolean bl;
                List list;
                block8: {
                    char[] cArray;
                    String object = string;
                    if (object == null) {
                        return null;
                    }
                    String trimmed = ((Object)StringsKt.trim((CharSequence)((CharSequence)object))).toString();
                    if (trimmed == null) {
                        return null;
                    }
                    List object2 = StringsKt.split$default((CharSequence)((CharSequence)trimmed), (char[])(cArray = new char[]{','}), (boolean)false, (int)0, (int)6, null);
                    if (object2 == null || object2.size() != 4) {
                        return null;
                    }
                    Iterable iterable = (Iterable)object2;
                    Collection collection3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                    Iterator iterator = iterable.iterator();
                    while (iterator.hasNext()) {
                        String string2 = (String)iterator.next();
                        Float f = StringsKt.toFloatOrNull((String)((Object)StringsKt.trim((CharSequence)string2)).toString());
                        if (f == null) {
                            return null;
                        }
                        collection3.add(Float.valueOf(f.floatValue()));
                    }
                    list = (List)collection3;
                    if (((Collection)list).isEmpty()) {
                        bl = false;
                    } else {
                        for (Object valObj : list) {
                            float f = ((Number)valObj).floatValue();
                            if (!(!(Math.abs(f) <= Float.MAX_VALUE))) continue;
                            bl = true;
                            break block8;
                        }
                        bl = false;
                    }
                }
                if (bl) {
                    return null;
                }
                return new a(((Number)list.get(0)).floatValue(), ((Number)list.get(1)).floatValue(), ((Number)list.get(2)).floatValue(), ((Number)list.get(3)).floatValue());
            }

            public /* synthetic */ a_(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }
}
