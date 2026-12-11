/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Pair
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.g;

import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.cp;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dt;
import com.monmmo.client.z.g.fh;
import com.monmmo.client.z.l;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class dk
implements cp {
    public static final a a = new a(null);
    private final bs b;
    private final Function0 c;
    private final Function0 d;
    private final Function0 e;
    private final String f;
    private final String g;
    private final boolean h;
    private static final String i = fh.c("town-map");

    public dk(bs bs2, Function0 function0, Function0 function02, Function0 function03) {
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        Intrinsics.checkNotNullParameter((Object)function02, (String)"");
        Intrinsics.checkNotNullParameter((Object)function03, (String)"");
        this.b = bs2;
        this.c = function0;
        this.d = function02;
        this.e = function03;
        this.f = i;
        this.g = "Town Map";
        this.h = false;
    }

    @Override
    public String a() {
        return this.f;
    }

    @Override
    public String b() {
        return this.g;
    }

    @Override
    public boolean i() {
        return this.h;
    }

    @Override
    public void a(l l2, com.monmmo.client.z.l.a a2, dt dt2) {
        int n2;
        int n3;
        int n4;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        db db2 = dt2.a();
        com.monmmo.client.z.l.a a3 = dj.a.a(l2, a2, this.b(), this.b, db2);
        List list = a.a(((Number)this.c.invoke()).intValue());
        if (list.isEmpty()) {
            dj.a.b(l2, a3, (String)this.e.invoke(), this.b, db2);
            return;
        }
        float f2 = l2.a(db2.H()) + db2.e();
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a(), a3.e() - f2, a3.c(), f2);
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a3.a(), a3.b(), a3.c(), RangesKt.coerceAtLeast((float)(a3.d() - f2), (float)1.0f));
        String string = (String)this.d.invoke();
        l2.a(this.b.h(), (String)this.e.invoke(), a4.a(), dj.a.a(l2, a4, db2.H()), db2.H());
        Iterator iterator = ((Iterable)list).iterator();
        if (!iterator.hasNext()) {
            throw new NoSuchElementException();
        }
        b b2 = (b)iterator.next();
        int n5 = 0;
        int n6 = b2.b();
        while (iterator.hasNext()) {
            b b3 = (b)iterator.next();
            n4 = 0;
            n5 = b3.b();
            if (n6 <= n5) continue;
            n6 = n5;
        }
        int n7 = n6;
        Iterator iterator2 = ((Iterable)list).iterator();
        if (!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        b b4 = (b)iterator2.next();
        n4 = 0;
        int n8 = b4.b();
        while (iterator2.hasNext()) {
            b b5 = (b)iterator2.next();
            n3 = 0;
            n4 = b5.b();
            if (n8 >= n4) continue;
            n8 = n4;
        }
        int n9 = n8;
        Iterator iterator3 = ((Iterable)list).iterator();
        if (!iterator3.hasNext()) {
            throw new NoSuchElementException();
        }
        b b6 = (b)iterator3.next();
        n3 = 0;
        int n10 = b6.c();
        while (iterator3.hasNext()) {
            b b7 = (b)iterator3.next();
            n2 = 0;
            n3 = b7.c();
            if (n10 <= n3) continue;
            n10 = n3;
        }
        int n11 = n10;
        Iterator<Object> iterator4 = ((Iterable)list).iterator();
        if (!iterator4.hasNext()) {
            throw new NoSuchElementException();
        }
        b b8 = (b)iterator4.next();
        n2 = 0;
        int n12 = b8.c();
        while (iterator4.hasNext()) {
            b b9 = (b)iterator4.next();
            boolean bl = false;
            n2 = b9.c();
            if (n12 >= n2) continue;
            n12 = n2;
        }
        int n13 = n12;
        float f3 = 20.0f;
        List zipped = CollectionsKt.zipWithNext((Iterable)list);
        n12 = 0;
        Iterator iterator5 = zipped.iterator();
        while (iterator5.hasNext()) {
            Object t = iterator5.next();
            Pair pair = (Pair)t;
            boolean bl = false;
            b b10 = (b)pair.component1();
            b b11 = (b)pair.component2();
            float f4 = dk.a(a5, f3, n7, n9, b10.b());
            float f5 = dk.b(a5, f3, n11, n13, b10.c());
            float f6 = dk.a(a5, f3, n7, n9, b11.b());
            float f7 = dk.b(a5, f3, n11, n13, b11.c());
            if (b10.b() == b11.b()) {
                l2.a(this.b.h(), f4 - 1.0f, Math.min(f5, f7), 2.0f, Math.abs(f7 - f5), 1.0f);
            }
            if (b10.c() != b11.c()) continue;
            l2.a(this.b.h(), Math.min(f4, f6), f5 - 1.0f, Math.abs(f6 - f4), 2.0f, 1.0f);
        }
        for (Object b12Obj : list) {
            b b12 = (b)b12Obj;
            boolean bl = !StringsKt.isBlank((CharSequence)string) && (StringsKt.contains((CharSequence)string, (CharSequence)b12.a(), (boolean)true) || StringsKt.contains((CharSequence)b12.a(), (CharSequence)string, (boolean)true));
            float f8 = dk.a(a5, f3, n7, n9, b12.b());
            float f9 = dk.b(a5, f3, n11, n13, b12.c());
            if (bl) {
                l2.a(this.b.f(), f8 - 7.0f, f9 - 7.0f, 14.0f, 14.0f, 7.0f);
            }
            l2.a(bl ? this.b.i() : this.b.g(), f8 - 4.0f, f9 - 4.0f, 8.0f, 8.0f, 4.0f);
            l2.a(bl ? this.b.i() : this.b.g(), b12.a(), f8 + 7.0f, f9 + l2.a(db2.H()) / 2.0f, db2.H());
        }
    }

    private static final float a(com.monmmo.client.z.l.a a2, float f2, int n2, int n3, int n4) {
        return a2.a() + f2 + (float)(n4 - n2) / (float)RangesKt.coerceAtLeast((int)(n3 - n2), (int)1) * (a2.c() - f2 * 2.0f);
    }

    private static final float b(com.monmmo.client.z.l.a a2, float f2, int n2, int n3, int n4) {
        return a2.b() + f2 + (float)(n4 - n2) / (float)RangesKt.coerceAtLeast((int)(n3 - n2), (int)1) * (a2.d() - f2 * 2.0f);
    }

    public static final class a {
        private a() {
        }

        public final String a() {
            return i;
        }

        public final List a(int n2) {
            List list;
            if (n2 == 2) {
                Object[] objectArray = new b[]{new b("Nuvema Town", 2, 0), new b("Route 1", 2, 1), new b("Accumula Town", 2, 2), new b("Route 2", 2, 3), new b("Striaton City", 3, 3), new b("Dreamyard", 4, 3), new b("Route 3", 3, 4), new b("Nacrene City", 2, 4), new b("Pinwheel Forest", 1, 4), new b("Skyarrow Bridge", 1, 5), new b("Castelia City", 2, 5), new b("Route 4", 2, 6), new b("Nimbasa City", 3, 6)};
                list = CollectionsKt.listOf((Object[])objectArray);
            } else {
                list = CollectionsKt.emptyList();
            }
            return list;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b {
        private final String a;
        private final int b;
        private final int c;

        public b(String string, int n2, int n3) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            this.a = string;
            this.b = n2;
            this.c = n3;
        }

        public final String a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public String toString() {
            return "Location(name=" + this.a + ", x=" + this.b + ", y=" + this.c + ")";
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = n2 * 31 + Integer.hashCode(this.b);
            n2 = n2 * 31 + Integer.hashCode(this.c);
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
            if (this.b != b2.b) {
                return false;
            }
            return this.c == b2.c;
        }
    }
}
