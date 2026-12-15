/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.ed;
import com.monmmo.client.z.g.fh;
import com.monmmo.client.z.g.s;
import com.monmmo.client.z.g.t;
import com.monmmo.client.z.g.v;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class aq {
    public static final a a = new a(null);
    private final List groups;
    private final List c;
    private final boolean[] d;
    private List e;
    private List f;
    private final boolean g;
    private boolean h;
    private float i;
    private String j;
    private Set k;
    private float l;
    private float m;
    private boolean n;
    private List o;

    public aq(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.groups = list;
        Collection collection = new ArrayList();
        for (Object t2 : this.groups) {
            List list2 = ((v)t2).b();
            CollectionsKt.addAll((Collection)collection, (Iterable)list2);
        }
        this.c = (List)collection;
        int n2 = this.c.size();
        boolean[] boolArr = new boolean[n2];
        for (int n3 = 0; n3 < n2; ++n3) {
            boolArr[n3] = true;
        }
        this.d = boolArr;
        this.e = this.c;
        // the bottom dock starts open
        this.h = true;
        this.i = 1.0f;
        this.g = this.groups.size() == 1 && ((v)this.groups.get(0)).a().size() == 1;
        this.l();
        this.k = SetsKt.emptySet();
        this.o = CollectionsKt.emptyList();
    }

    public final List a() {
        return this.e;
    }

    public final List b() {
        return this.f;
    }

    public final boolean c() {
        boolean bl2 = false;
        int n2 = ((Collection)this.c).size();
        for (int i2 = 0; i2 < n2; ++i2) {
            boolean bl3 = (Boolean)((s)this.c.get(i2)).d().invoke();
            if (bl3 == this.d[i2]) continue;
            this.d[i2] = bl3;
            bl2 = true;
        }
        if (bl2) {
            this.l();
        }
        return bl2;
    }

    private final void l() {
        List list;
        int n2 = 0;
        ArrayList arrayList2 = new ArrayList(this.groups.size());
        for (Object vObj : this.groups) {
            v v2 = (v)vObj;
            ArrayList arrayList = new ArrayList(v2.a().size());
            for (Object list2Obj : v2.a()) {
                List list2 = (List)list2Obj;
                ArrayList subList = new ArrayList(list2.size());
                for (Object itemObj : list2) {
                    if (this.d[n2]) {
                        subList.add(itemObj);
                    }
                    ++n2;
                }
                if (!subList.isEmpty()) {
                    arrayList.add(subList);
                }
            }
            if (!arrayList.isEmpty()) {
                arrayList2.add(new v(arrayList));
            }
        }
        ArrayList flatList = new ArrayList();
        for (Object object4 : arrayList2) {
            v object2 = (v)object4;
            CollectionsKt.addAll((Collection)flatList, (Iterable)object2.b());
        }
        this.e = (List)flatList;
        if (this.g) {
            list = null;
        } else {
            ArrayList groupCounts = new ArrayList(arrayList2.size());
            for (Object object4 : arrayList2) {
                v object2 = (v)object4;
                Iterable iterable2 = object2.a();
                ArrayList collection = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable2, 10));
                for (Object t2 : iterable2) {
                    List list3 = (List)t2;
                    collection.add(list3.size());
                }
                groupCounts.add((List)collection);
            }
            list = (List)groupCounts;
        }
        this.f = list;
    }

    public final boolean d() {
        return this.h;
    }

    public final void a(aq aq2) {
        Intrinsics.checkNotNullParameter((Object)aq2, (String)"");
        this.h = aq2.h;
        this.i = aq2.i;
        this.j = aq2.j;
        this.k = aq2.k;
    }

    public final String e() {
        return this.j;
    }

    public final void a(String string) {
        this.j = string;
    }

    public final Set f() {
        return this.k;
    }

    public final void a(Set set) {
        Intrinsics.checkNotNullParameter((Object)set, (String)"");
        this.k = set;
    }

    public final float g() {
        return a.a(this.i);
    }

    public final boolean h() {
        return this.i <= 0.0f || this.i >= 1.0f;
    }

    public final void a(float f2, db db2) {
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        if (db2.E() <= 0.0f) {
            this.i = this.h ? 1.0f : 0.0f;
            return;
        }
        float f3 = RangesKt.coerceIn((float)f2, (float)0.0f, (float)(db2.E() * 0.5f));
        float f4 = f3 / db2.E();
        this.i = RangesKt.coerceIn((float)(this.i + (this.h ? f4 : -f4)), (float)0.0f, (float)1.0f);
    }

    public final void i() {
        this.h = !this.h;
    }

    public final void j() {
        this.h = true;
        this.i = 1.0f;
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        com.monmmo.client.z.l.a dock = this.d(a2, db2);
        return new com.monmmo.client.z.l.a(dock.f() - db2.r(), dock.b(), db2.r(), db2.r());
    }

    public final boolean a(ed.b b2, com.monmmo.client.z.l.a a2, List list, com.monmmo.client.z.l.a a3, db db2) {
        // A creator-chosen HUD position takes precedence over automatic dock avoidance.
        if (HudLayout.hasPosition("dock")) {
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = false;
            return true;
        }
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        if (b2 == null) {
            this.l = 0.0f;
            this.m = 0.0f;
            this.n = false;
            return false;
        }
        ed.a a4 = ed.a.a(b2, a2, list, a3, db2);
        this.l = a4.a();
        this.m = a4.b();
        this.n = !a4.c();
        return a4.c();
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        return ed.a.a(a2, this.l, this.m);
    }

    public final List k() {
        return this.o;
    }

    public final void a(db db2, Function1 function1, Function2 function2) {
        Float f2;
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        Intrinsics.checkNotNullParameter((Object)function2, (String)"");
        Iterable iterable = this.e;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        for (Object t2 : iterable2) {
            collection.add(function1.invoke(t2));
        }
        List list = (List)collection;
        iterable2 = (Iterable)CollectionsKt.getIndices((Collection)this.e);
        boolean bl4 = false;
        Iterable iterable3 = iterable2;
        Collection collection2 = new ArrayList();
        int n2 = 0;
        for (Object t3 : iterable3) {
            int n3 = ((Number)t3).intValue();
            boolean bl5 = false;
            if (((Boolean)list.get(n3)).booleanValue()) continue;
            collection2.add(t3);
        }
        Iterator iterator = ((Iterable)((List)collection2)).iterator();
        if (!iterator.hasNext()) {
            f2 = null;
        } else {
            int n4 = ((Number)iterator.next()).intValue();
            boolean bl6 = false;
            float f3 = RangesKt.coerceAtLeast((float)(((Number)function2.invoke((Object)((s)this.e.get(n4)).b(), (Object)Float.valueOf(db2.v()))).floatValue() + db2.x() * 2.0f), (float)db2.r());
            while (iterator.hasNext()) {
                int n5 = ((Number)iterator.next()).intValue();
                n2 = 0;
                float f4 = RangesKt.coerceAtLeast((float)(((Number)function2.invoke((Object)((s)this.e.get(n5)).b(), (Object)Float.valueOf(db2.v()))).floatValue() + db2.x() * 2.0f), (float)db2.r());
                f3 = Math.max(f3, f4);
            }
            f2 = Float.valueOf(f3);
        }
        float f5 = f2 != null ? f2.floatValue() : db2.r();
        float f6 = a.a(db2);
        int n6 = this.e.size();
        aq aq2 = this;
        ArrayList widths = new ArrayList(n6);
        float minTabW = Math.max(f6, db2.t() * 1.48f);
        for (int i2 = 0; i2 < n6; ++i2) {
            if (((Boolean)list.get(i2)).booleanValue()) {
                float lblW = ((Number)function2.invoke((Object)((s)this.e.get(i2)).b(), (Object)Float.valueOf(db2.H() * 0.80f))).floatValue() + 26.0f;
                widths.add(Float.valueOf(Math.max(minTabW, lblW)));
            } else {
                widths.add(Float.valueOf(f5));
            }
        }
        aq2.o = (List)widths;
    }

    private final List a(int n2) {
        List list;
        if (this.o.size() >= n2) {
            list = CollectionsKt.take((Iterable)this.o, (int)n2);
        } else {
            int n3 = n2 - this.o.size();
            Collection collection = this.o;
            ArrayList<Float> arrayList = new ArrayList<Float>(n3);
            int n4 = 0;
            while (n4 < n3) {
                int n5;
                int n6 = n5 = n4++;
                ArrayList<Float> arrayList2 = arrayList;
                boolean bl2 = false;
                arrayList2.add(Float.valueOf(108.0f));
            }
            list = CollectionsKt.plus((Collection)collection, (Iterable)arrayList);
        }
        return list;
    }

    public final List b(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return CollectionsKt.take((Iterable)this.e, (int)this.e(a2, db2));
    }

    private final int e(com.monmmo.client.z.l.a a2, db db2) {
        return bh.a.a(a2, db2, this.a(this.e.size()), this.f);
    }

    public final t c(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return bh.a.a(db2, this.a(this.e(a2, db2)), this.f);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return bh.a.a(this.a(a2), db2, this.c(a2, db2), this.g());
    }

    public final b a(float f2, float f3, com.monmmo.client.z.l.a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        if (this.n) {
            return b.c.a;
        }
        if (this.a(a2, db2).a(f2, f3)) {
            return b.d.a;
        }
        if (!this.h || !this.h()) {
            return b.c.a;
        }
        com.monmmo.client.z.l.a a3 = this.d(a2, db2);
        if (!a3.a(f2, f3)) {
            return b.c.a;
        }
        List list = this.b(a2, db2);
        t t2 = this.c(a2, db2);
        int n2 = ((Collection)list).size();
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!bh.a.b(a3, db2, i2, t2) || !bh.a.a(a3, db2, i2, t2).a(f2, f3)) continue;
            return new b.b_(((s)list.get(i2)).a(), null);
        }
        return b.a.a;
    }

    public static final class a {
        private a() {
        }

        public final float a(db db2) {
            Intrinsics.checkNotNullParameter((Object)db2, (String)"");
            return RangesKt.coerceAtLeast((float)db2.t(), (float)db2.r());
        }

        public final float a(float f2) {
            float f3 = RangesKt.coerceIn((float)f2, (float)0.0f, (float)1.0f);
            float f4 = 1.0f - f3;
            return 1.0f - f4 * f4 * f4;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static interface b {

        public static final class a
        implements b {
            public static final a a = new a();

            private a() {
            }

            public String toString() {
                return "Body";
            }

            public int hashCode() {
                return 311208726;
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

        public static final class b_
        implements b {
            private final String a;

            private b_(String string) {
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                this.a = string;
            }

            public final String a() {
                return this.a;
            }

            public String toString() {
                return "Item(id=" + fh.a(this.a) + ")";
            }

            public int hashCode() {
                return fh.b(this.a);
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof b_)) {
                    return false;
                }
                b_ b2 = (b_)object;
                return fh.a(this.a, b2.a);
            }

            public /* synthetic */ b_(String string, DefaultConstructorMarker defaultConstructorMarker) {
                this(string);
            }
        }

        public static final class c
        implements b {
            public static final c a = new c();

            private c() {
            }

            public String toString() {
                return "Miss";
            }

            public int hashCode() {
                return 311531120;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof c)) {
                    return false;
                }
                c cfr_ignored_0 = (c)object;
                return true;
            }
        }

        public static final class d
        implements b {
            public static final d a = new d();

            private d() {
            }

            public String toString() {
                return "Toggle";
            }

            public int hashCode() {
                return -1060724792;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof d)) {
                    return false;
                }
                d cfr_ignored_0 = (d)object;
                return true;
            }
        }
    }
}

