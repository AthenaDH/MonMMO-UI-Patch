/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z;

import com.monmmo.client.ab.dn;
import com.monmmo.client.ab.jc;
import com.monmmo.client.ab.jd;
import com.monmmo.client.ab.nk;
import com.monmmo.client.z.af;
import com.monmmo.client.z.b.t;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class bl {
    public static final c a = new c(null);
    private final jc party;
    private final Function1 c;
    private final Function1 nameFn;
    private final h e;
    private final Set fieldMovesSet;
    private final Function0 g;
    private final Function0 h;
    private final Function1 hpFn;
    private g j;
    private Long k;
    private e l;
    private boolean m;
    private f n;
    private int o;
    private int p;
    private int q;
    private int r;
    private String s;
    private boolean t;
    private boolean directPopup;
    private static final Set u;
    private static final List v;
    private static final List w;
    private static final List x;
    private static final Set y;
    private static final Set z;
    private static final Map A;
    private static final Set B;
    private static final Set C;
    private static final Set D;

    public bl(jc jc2, Function1 function1, Function1 function12, h h2, Set set, Function0 function0, Function0 function02, Function1 function13) {
        Intrinsics.checkNotNullParameter((Object)jc2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        Intrinsics.checkNotNullParameter((Object)function12, (String)"");
        Intrinsics.checkNotNullParameter((Object)h2, (String)"");
        Intrinsics.checkNotNullParameter((Object)set, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        Intrinsics.checkNotNullParameter((Object)function02, (String)"");
        Intrinsics.checkNotNullParameter((Object)function13, (String)"");
        this.party = jc2;
        this.c = function1;
        this.nameFn = function12;
        this.e = h2;
        this.fieldMovesSet = set;
        this.g = function0;
        this.h = function02;
        this.hpFn = function13;
        this.n = com.monmmo.client.z.bl$f.a;
        this.p = -1;
        this.s = "";
    }

    public /* synthetic */ bl(jc jc2, Function1 function1, Function1 function12, h h2, Set set, Function0 function0, Function0 function02, Function1 function13, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 0x10) != 0) {
            set = z;
        }
        if ((n2 & 0x20) != 0) {
            function0 = bl::t;
        }
        if ((n2 & 0x40) != 0) {
            function02 = bl::u;
        }
        if ((n2 & 0x80) != 0) {
            function13 = jdArg -> bl.e((jd)jdArg);
        }
        this(jc2, function1, function12, h2, set, function0, function02, function13);
    }

    public final boolean a() {
        return this.m;
    }

    public final f b() {
        return this.n;
    }

    public final int c() {
        return this.o;
    }

    public final int d() {
        return this.p;
    }

    public final int e() {
        return this.r;
    }

    public final void f() {
        this.directPopup = false;
        this.m = true;
        this.n = com.monmmo.client.z.bl$f.a;
        this.o = RangesKt.coerceIn((int)this.o, (int)0, (int)RangesKt.coerceAtLeast((int)(this.party.b().size() - 1), (int)0));
        this.p = -1;
        this.r = 0;
        this.s = "";
    }

    public final void g() {
        this.directPopup = false;
        if (!this.m) {
            return;
        }
        this.m = false;
        this.n = com.monmmo.client.z.bl$f.a;
        this.p = -1;
        this.s = "";
        this.e.a();
    }

    public final void h() {
        if (this.m) {
            this.g();
        } else {
            this.f();
        }
    }

    public final jd i() {
        return this.party.a(this.p);
    }

    public final String j() {
        Object object;
        this.r();
        this.q();
        if (((CharSequence)this.s).length() > 0) {
            return this.s;
        }
        switch (com.monmmo.client.z.bl$i.a[this.n.ordinal()]) {
            case 1: {
                object = "Choose a Pok\u00e9mon.";
                break;
            }
            case 2: {
                object = this.i();
                if (object != null) {
                    Object object2 = object;
                    boolean bl2 = false;
                    String string = "Do what with " + this.nameFn.invoke(object2) + "?";
                    object = string;
                    if (string != null) break;
                }
                object = "Choose a Pok\u00e9mon.";
                break;
            }
            case 3: {
                object = "Move to where?";
                break;
            }
            case 4: {
                object = "Use on which POK\u00e9MON?";
                break;
            }
            case 5: {
                object = "Where do you want to fly?";
                break;
            }
            case 6: {
                object = "Put which move on the hotbar?";
                break;
            }
            case 7: {
                object = "Do what with an item?";
                break;
            }
            case 8: {
                object = "Do what with the MAIL?";
                break;
            }
            case 9: {
                object = "Give which item?";
                break;
            }
            case 10: {
                object = this.i();
                if (object != null) {
                    Object object3 = object;
                    boolean bl3 = false;
                    String string = this.nameFn.invoke(object3) + " is already holding one " + this.e.c(((jd)object3).j()) + ". Would you like to switch the two items?";
                    object = string;
                    if (string != null) break;
                }
                object = "Choose a Pok\u00e9mon.";
                break;
            }
            case 11: {
                object = "If the MAIL is removed, the message will be lost. Okay?";
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return (String)object;
    }

    private final void q() {
        Long l2 = this.k;
        if (l2 == null) {
            return;
        }
        long l3 = l2;
        jd jd2 = this.party.a(l3);
        if (jd2 == null) {
            this.k = null;
            return;
        }
        if (this.e.c(jd2)) {
            this.s = this.nameFn.invoke((Object)jd2) + " will walk with you.";
            this.k = null;
        }
    }

    private final void r() {
        g g2 = this.j;
        if (g2 == null) {
            return;
        }
        g g3 = g2;
        jd jd2 = this.party.a(g3.a());
        if (jd2 == null) {
            this.j = null;
            return;
        }
        if (jd2.j() == g3.b()) {
            this.s = g3.c();
            this.j = null;
        }
    }

    public final List a(jd jd2) {
        List list;
        Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
        List list2 = list = CollectionsKt.createListBuilder();
        boolean bl2 = false;
        list2.add(b.g.a);
        if (!jd2.q()) {
            Set set = (Set)this.h.invoke();
            for (Object btObj : jd2.l()) {
                jd.b b2 = (jd.b)btObj;
                boolean bl3;
                block9: {
                    if ((!this.fieldMovesSet.contains(b2.a()) || !this.e(b2.a())) && !set.contains(b2.a())) continue;
                    Iterable iterable = list2;
                    boolean bl4 = false;
                    if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                        bl3 = true;
                    } else {
                        for (Object t2 : iterable) {
                            b b3 = (b)t2;
                            boolean bl5 = false;
                            if (!(b3 instanceof b.e && ((b.e)b3).b() == b2.a())) continue;
                            bl3 = false;
                            break block9;
                        }
                        bl3 = true;
                    }
                }
                if (!bl3) continue;
                int n2 = b2.a();
                String string = ((String)this.c.invoke((Object)b2.a())).toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"");
                list2.add(new b.e(n2, string));
            }
        }
        if (!jd2.q() && !((Collection)this.b(jd2)).isEmpty()) {
            list2.add(b.f.a);
        }
        if (this.party.b().size() > 1) {
            list2.add(b.h.a);
        }
        if (!jd2.q() && this.e.e() != null) {
            list2.add(jd2.j() > 0 && this.e.d(jd2.j()) ? (b)b.d.a : (b)b.c.a);
        }
        if (!jd2.q() && jd2.h() > 0 && this.e.f() && !this.e.c(jd2)) {
            list2.add(b.b_.a);
        }
        list2.add(b.a.a);
        return CollectionsKt.build((List)list);
    }

    public final List b(jd jd2) {
        boolean bl2;
        Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
        Set set = this.e.d();
        Iterable iterable = jd2.l();
        boolean bl3 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl4 = false;
        for (Object t2 : iterable2) {
            jd.b b2 = (jd.b)t2;
            Collection collection2 = collection;
            bl2 = false;
            collection2.add(b2.a());
        }
        iterable = (List)collection;
        bl3 = false;
        iterable2 = iterable;
        collection = new ArrayList();
        bl4 = false;
        for (Object t2 : iterable2) {
            int n2 = ((Number)t2).intValue();
            bl2 = false;
            if (!set.contains(n2)) continue;
            collection.add(t2);
        }
        return CollectionsKt.distinct((Iterable)((List)collection));
    }

    public final boolean a(int n2) {
        jd jd2 = this.party.a(n2);
        if (jd2 == null) {
            return false;
        }
        jd jd3 = jd2;
        if (this.e.c().isEmpty()) {
            return false;
        }
        this.f();
        this.o = n2;
        this.p = n2;
        this.t = false;
        this.a(jd3, 19);
        return this.t || this.m;
    }

    private final boolean e(int n2) {
        boolean bl2;
        Integer n3 = (Integer)A.get(n2);
        if (n3 != null) {
            int n4 = ((Number)n3).intValue();
            boolean bl3 = false;
            Integer n5 = (Integer)this.g.invoke();
            bl2 = n5 != null && n4 == n5;
        } else {
            bl2 = true;
        }
        return bl2;
    }

    public final boolean y() {
        return this.directPopup;
    }

    public final List k() {
        List list = CollectionsKt.emptyList();
        switch (com.monmmo.client.z.bl$i.a[this.n.ordinal()]) {
            case 2: {
                List list2;
                jd jd2 = this.i();
                if (jd2 != null) {
                    jd jd3 = jd2;
                    boolean bl2 = false;
                    Iterable iterable = this.a(jd3);
                    boolean bl3 = false;
                    Iterable iterable2 = iterable;
                    Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                    boolean bl4 = false;
                    for (Object t2 : iterable2) {
                        b b2 = (b)t2;
                        Collection collection2 = collection;
                        boolean bl5 = false;
                        collection2.add(b2.a());
                    }
                    list = (List)collection;
                    list2 = list;
                } else {
                    list2 = list = null;
                }
                if (list2 != null) break;
                list = CollectionsKt.emptyList();
                break;
            }
            case 5: {
                Iterable iterable = this.e.c();
                boolean bl6 = false;
                Iterable iterable3 = iterable;
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                boolean bl7 = false;
                for (Object t3 : iterable3) {
                    af.a a2 = (af.a)t3;
                    Collection collection3 = collection;
                    boolean bl8 = false;
                    collection3.add(a2.b());
                }
                list = CollectionsKt.plus((Collection)((List)collection), (Object)"CANCEL");
                break;
            }
            case 6: {
                List list3;
                List list4;
                jd jd4 = this.i();
                if (jd4 != null) {
                    jd jd5 = jd4;
                    boolean bl9 = false;
                    Iterable iterable = this.b(jd5);
                    boolean bl10 = false;
                    Iterable iterable4 = iterable;
                    Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                    boolean bl11 = false;
                    for (Object t4 : iterable4) {
                        int n2 = ((Number)t4).intValue();
                        Collection collection4 = collection;
                        boolean bl12 = false;
                        String string = ((String)this.c.invoke((Object)n2)).toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"");
                        collection4.add(string);
                    }
                    list3 = (List)collection;
                    list4 = list3;
                } else {
                    list4 = list3 = null;
                }
                if (list4 == null) {
                    list3 = CollectionsKt.emptyList();
                }
                list = CollectionsKt.plus((Collection)list3, (Object)"CANCEL");
                break;
            }
            case 7: {
                list = v;
                break;
            }
            case 8: {
                list = w;
                break;
            }
            case 9: {
                Iterable iterable = this.s();
                boolean bl13 = false;
                Iterable iterable5 = iterable;
                Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
                boolean bl14 = false;
                for (Object t5 : iterable5) {
                    e e2 = (e)t5;
                    Collection collection5 = collection;
                    boolean bl15 = false;
                    collection5.add(e2.b() + " x" + e2.c());
                }
                list = CollectionsKt.plus((Collection)((List)collection), (Object)"CANCEL");
                break;
            }
            case 10: 
            case 11: {
                list = x;
                break;
            }
            case 3:
            case 4: {
                if (this.directPopup) {
                    List partyList = this.party.b();
                    ArrayList slots = new ArrayList(partyList.size() + 1);
                    for (int idx = 0; idx < partyList.size(); ++idx) {
                        jd mon = (jd)partyList.get(idx);
                        String nm = String.valueOf(this.nameFn.invoke(mon));
                        String tag = mon.q() ? "Egg" : ("Lv." + mon.g());
                        slots.add((idx + 1) + ". " + nm + " " + tag);
                    }
                    slots.add("CANCEL");
                    list = slots;
                } else {
                    list = CollectionsKt.emptyList();
                }
                break;
            }
            default: {
                list = CollectionsKt.emptyList();
            }
        }
        return list;
    }

    private final List s() {
        List list = this.e.e();
        if (list == null) {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    public final void a(int n2, int n3) {
        if (!this.m) {
            return;
        }
        this.s = "";
        switch (com.monmmo.client.z.bl$i.a[this.n.ordinal()]) {
            case 1: {
                Set set = CollectionsKt.toSet((Iterable)((Iterable)CollectionsKt.getIndices((Collection)this.party.b())));
                this.o = com.monmmo.client.z.b.t.a.a(this.o, set, n2, n3);
                break;
            }
            case 3: 
            case 4: {
                if (this.directPopup) {
                    int n4 = this.k().size();
                    if (n4 > 0 && n3 != 0) {
                        this.r = (this.r + n3 + n4) % n4;
                    }
                } else {
                    Set set = CollectionsKt.toSet((Iterable)((Iterable)CollectionsKt.getIndices((Collection)this.party.b())));
                    this.o = com.monmmo.client.z.b.t.a.a(this.o, set, n2, n3);
                }
                break;
            }
            default: {
                int n4 = this.k().size();
                if (n4 <= 0 || n3 == 0) break;
                this.r = (this.r + n3 + n4) % n4;
            }
        }
    }

    public final void l() {
        if (!this.m) {
            return;
        }
        switch (com.monmmo.client.z.bl$i.a[this.n.ordinal()]) {
            case 1: 
            case 3: 
            case 4: {
                this.b(this.o);
                break;
            }
            default: {
                this.c(this.r);
            }
        }
    }

    public final void m() {
        if (!this.m) {
            return;
        }
        this.s = "";
        switch (com.monmmo.client.z.bl$i.a[this.n.ordinal()]) {
            case 1: {
                this.g();
                break;
            }
            case 2: {
                this.e.a();
                if (this.directPopup) {
                    this.g();
                } else {
                    this.n = com.monmmo.client.z.bl$f.a;
                    this.p = -1;
                }
                break;
            }
            case 3: {
                if (this.directPopup) {
                    this.n = com.monmmo.client.z.bl$f.b;
                    this.o = RangesKt.coerceAtLeast((int)this.p, (int)0);
                    this.r = 0;
                } else {
                    this.n = com.monmmo.client.z.bl$f.a;
                    this.o = RangesKt.coerceAtLeast((int)this.p, (int)0);
                    this.p = -1;
                }
                break;
            }
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                this.n = com.monmmo.client.z.bl$f.b;
                this.r = 0;
                break;
            }
            case 4: {
                this.n = com.monmmo.client.z.bl$f.b;
                this.o = RangesKt.coerceAtLeast((int)this.p, (int)0);
                this.r = 0;
                break;
            }
            case 9: 
            case 10: {
                this.l = null;
                this.n = com.monmmo.client.z.bl$f.g;
                this.r = 0;
                break;
            }
            case 11: {
                this.n = com.monmmo.client.z.bl$f.h;
                this.r = 0;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void b(int n2) {
        if (!this.m) {
            return;
        }
        this.s = "";
        jd jd2 = this.party.a(n2);
        if (jd2 == null) {
            return;
        }
        jd jd3 = jd2;
        switch (com.monmmo.client.z.bl$i.a[this.n.ordinal()]) {
            case 1: 
            case 2: 
            case 5: 
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                this.l = null;
                this.o = n2;
                this.p = n2;
                this.r = 0;
                this.n = com.monmmo.client.z.bl$f.b;
                break;
            }
            case 4: {
                jd jd4 = this.party.a(this.p);
                Integer n3 = (Integer)this.hpFn.invoke((Object)jd3);
                if (jd4 == null || n2 == this.p || jd3.q() || jd3.h() <= 0 || n3 != null && jd3.h() >= n3) {
                    this.s = "This can't be used on that POK\u00e9MON.";
                    return;
                }
                boolean bl2 = this.e.a(jd4, this.q, jd3);
                this.o = n2;
                if (bl2) {
                    this.n = com.monmmo.client.z.bl$f.a;
                    this.p = -1;
                    break;
                }
                this.s = "Can't use that right now.";
                break;
            }
            case 3: {
                int n4 = this.p;
                this.n = com.monmmo.client.z.bl$f.a;
                this.p = -1;
                this.o = n2;
                if (n4 >= 0 && n4 != n2 && this.party.a(n4) != null) {
                    if (this.e.a(n4, n2)) break;
                    this.s = "Can't switch right now.";
                    break;
                }
                if (n4 == n2) break;
                this.s = "Can't switch " + this.nameFn.invoke((Object)jd3) + ".";
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final void c(int n2) {
        if (!this.m) {
            return;
        }
        this.s = "";
        block0 : switch (com.monmmo.client.z.bl$i.a[this.n.ordinal()]) {
            case 2: {
                jd jd2 = this.i();
                if (jd2 == null) {
                    this.m();
                    return;
                }
                jd jd3 = jd2;
                b b2 = (b)CollectionsKt.getOrNull((List)this.a(jd3), (int)n2);
                if (b2 == null) {
                    return;
                }
                b b3 = b2;
                this.r = n2;
                b b4 = b3;
                if (Intrinsics.areEqual((Object)b4, (Object)b.g.a)) {
                    this.e.a(jd3);
                    break;
                }
                if (Intrinsics.areEqual((Object)b4, (Object)b.h.a)) {
                    this.e.a();
                    this.n = com.monmmo.client.z.bl$f.c;
                    this.o = this.p;
                    break;
                }
                if (Intrinsics.areEqual((Object)b4, (Object)b.f.a)) {
                    this.n = com.monmmo.client.z.bl$f.e;
                    this.r = 0;
                    break;
                }
                if (Intrinsics.areEqual((Object)b4, (Object)b.c.a)) {
                    this.e.a();
                    this.n = com.monmmo.client.z.bl$f.g;
                    this.r = 0;
                    break;
                }
                if (Intrinsics.areEqual((Object)b4, (Object)b.d.a)) {
                    this.e.a();
                    this.n = com.monmmo.client.z.bl$f.h;
                    this.r = 0;
                    break;
                }
                if (Intrinsics.areEqual((Object)b4, (Object)b.b_.a)) {
                    this.d(jd3);
                    break;
                }
                if (Intrinsics.areEqual((Object)b4, (Object)b.a.a)) {
                    this.m();
                    break;
                }
                if (b4 instanceof b.e) {
                    this.a(jd3, ((b.e)b3).b());
                    break;
                }
                throw new NoWhenBranchMatchedException();
            }
            case 3:
            case 4: {
                if (!this.directPopup) break;
                int partyCnt = this.party.b().size();
                if (n2 < 0 || n2 >= partyCnt) {
                    this.m();
                } else {
                    this.b(n2);
                    if (this.n == com.monmmo.client.z.bl$f.a && ((CharSequence)this.s).length() == 0) {
                        this.g();
                    }
                }
                break;
            }
            case 7: {
                jd jd4 = this.i();
                if (jd4 == null) {
                    this.m();
                    return;
                }
                jd jd5 = jd4;
                this.r = n2;
                switch (n2) {
                    case 0: {
                        this.n = com.monmmo.client.z.bl$f.i;
                        this.r = 0;
                        break block0;
                    }
                    case 1: {
                        this.c(jd5);
                        break block0;
                    }
                }
                this.m();
                break;
            }
            case 8: {
                if (this.i() == null) {
                    this.m();
                    return;
                }
                this.r = n2;
                if (n2 == 0) {
                    this.n = com.monmmo.client.z.bl$f.k;
                    this.r = 0;
                    break;
                }
                this.m();
                break;
            }
            case 9: {
                jd jd6 = this.i();
                if (jd6 == null) {
                    this.m();
                    return;
                }
                jd jd7 = jd6;
                List list = this.s();
                if (n2 >= list.size()) {
                    this.m();
                    return;
                }
                this.a(jd7, (e)list.get(n2));
                break;
            }
            case 10: {
                jd jd8 = this.i();
                if (jd8 == null) {
                    this.m();
                    return;
                }
                jd jd9 = jd8;
                e e2 = this.l;
                if (e2 == null) {
                    this.m();
                    return;
                }
                e e3 = e2;
                if (n2 != 0) {
                    this.m();
                    return;
                }
                this.l = null;
                int n3 = jd9.j();
                this.a(jd9, this.e.c(jd9, e3.a()), e3.a(), "The " + this.e.c(n3) + " was taken and replaced with the " + e3.b() + ".");
                break;
            }
            case 11: {
                jd jd10 = this.i();
                if (jd10 == null) {
                    this.m();
                    return;
                }
                jd jd11 = jd10;
                if (n2 != 0) {
                    this.m();
                    return;
                }
                this.a(jd11, this.e.b(jd11), 0, "MAIL was taken from the POK\u00e9MON.");
                break;
            }
            case 6: {
                List list;
                List list2;
                List list3;
                jd jd12 = this.i();
                if (jd12 != null) {
                    jd jd13 = jd12;
                    boolean bl2 = false;
                    list2 = this.b(jd13);
                    list3 = list2;
                } else {
                    list3 = list2 = null;
                }
                if (list3 == null) {
                    list2 = CollectionsKt.emptyList();
                }
                if (n2 >= (list = list2).size()) {
                    this.m();
                    return;
                }
                this.r = n2;
                this.s = this.e.b(((Number)list.get(n2)).intValue());
                break;
            }
            case 5: {
                List list = this.e.c();
                if (n2 >= list.size()) {
                    this.m();
                    return;
                }
                this.r = n2;
                if (this.e.a(((af.a)list.get(n2)).a())) {
                    this.g();
                    break;
                }
                this.s = "Can't fly right now.";
                break;
            }
        }
    }

    private final void a(jd jd2, e e2) {
        int n2 = jd2.j();
        if (n2 > 0 && this.e.d(n2)) {
            this.s = "MAIL must be removed before holding an item.";
            this.n = com.monmmo.client.z.bl$f.g;
            this.r = 0;
        } else if (n2 > 0 && this.e.d(e2.a())) {
            this.s = "This POK\u00e9MON is holding an item. It cannot hold MAIL.";
            this.n = com.monmmo.client.z.bl$f.g;
            this.r = 0;
        } else if (n2 > 0) {
            this.l = e2;
            this.n = com.monmmo.client.z.bl$f.j;
            this.r = 0;
        } else {
            this.a(jd2, this.e.c(jd2, e2.a()), e2.a(), this.nameFn.invoke((Object)jd2) + " was given the " + e2.b() + " to hold.");
        }
    }

    private final void c(jd jd2) {
        if (jd2.j() <= 0) {
            this.s = this.nameFn.invoke((Object)jd2) + " isn't holding anything.";
            return;
        }
        this.a(jd2, this.e.b(jd2), 0, "Received the " + this.e.c(jd2.j()) + " from " + this.nameFn.invoke((Object)jd2) + ".");
    }

    private final void d(jd jd2) {
        this.e.a();
        this.n = com.monmmo.client.z.bl$f.a;
        this.p = -1;
        this.r = 0;
        if (!this.e.d(jd2)) {
            this.k = null;
            this.s = "Can't do that right now.";
            return;
        }
        this.k = jd2.a();
    }

    public final boolean d(int n2) {
        if (this.party.a(n2) == null) {
            return false;
        }
        if (this.m) {
            this.e.a();
        }
        this.f();
        this.directPopup = true;
        this.o = n2;
        this.p = n2;
        this.r = 0;
        this.n = com.monmmo.client.z.bl$f.b;
        return true;
    }

    private final void a(jd jd2, boolean bl2, int n2, String string) {
        this.n = com.monmmo.client.z.bl$f.a;
        this.r = 0;
        if (!bl2) {
            this.j = null;
            this.s = "Can't do that right now.";
            return;
        }
        this.j = new g(jd2.a(), n2, string);
    }

    private final void a(String string) {
        if (!this.directPopup || this.n != com.monmmo.client.z.bl$f.b) {
            this.m();
        }
        this.r = 0;
        this.s = string;
    }

    private final void a(jd jd2, int n2) {
        if (n2 == 19) {
            if (this.e.c().isEmpty()) {
                this.a("There's nowhere you've been to fly to.");
                return;
            }
            d d2 = this.e.b();
            if (Intrinsics.areEqual((Object)d2, (Object)d.a.a)) {
                this.t = true;
                this.g();
                return;
            }
            if (d2 instanceof d.b) {
                this.a(((d.b)d2).a());
                return;
            }
            if (!Intrinsics.areEqual((Object)d2, (Object)d.c.a)) {
                throw new NoWhenBranchMatchedException();
            }
            this.e.a();
            this.n = com.monmmo.client.z.bl$f.d;
            this.r = 0;
            return;
        }
        if (u.contains(n2)) {
            Integer n3 = (Integer)this.hpFn.invoke((Object)jd2);
            if (n3 != null && jd2.h() <= n3 / 5) {
                this.a("Not enough HP...");
                return;
            }
            String string = this.e.b(jd2, n2);
            if (string != null) {
                String string2 = string;
                boolean bl2 = false;
                this.a(string2);
                return;
            }
            this.q = n2;
            this.n = com.monmmo.client.z.bl$f.f;
            this.o = RangesKt.coerceAtLeast((int)this.p, (int)0);
            return;
        }
        String string = this.e.b(jd2, n2);
        if (string != null) {
            String string3 = string;
            boolean bl3 = false;
            this.a(string3);
            return;
        }
        if (this.e.a(jd2, n2)) {
            this.g();
        } else {
            this.a("Can't use that right now.");
        }
    }

    private static final Integer t() {
        return null;
    }

    private static final Set u() {
        return SetsKt.emptySet();
    }

    private static final Integer e(jd jd2) {
        Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
        return null;
    }

    static {
        Object[] objectArray = new Integer[]{135, 208};
        u = SetsKt.setOf((Object[])objectArray);
        objectArray = new String[]{"GIVE", "TAKE", "CANCEL"};
        v = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new String[]{"TAKE", "CANCEL"};
        w = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new String[]{"YES", "NO"};
        x = CollectionsKt.listOf((Object[])objectArray);
        objectArray = new Integer[]{15, 57, 70, 127, 249, 431, 291, 290};
        y = SetsKt.setOf((Object[])objectArray);
        objectArray = new Integer[]{19, 91, 100, 148, 29, 230};
        z = SetsKt.plus((Set)SetsKt.plus((Set)SetsKt.setOf((Object[])objectArray), (Iterable)y), (Iterable)u);
        objectArray = new Pair[]{TuplesKt.to((Object)29, (Object)4), TuplesKt.to((Object)291, (Object)1), TuplesKt.to((Object)290, (Object)1)};
        A = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new Integer[]{15, 19, 57, 70, 91, 100, 127, 148, 230, 249, 291, 431, 432};
        B = SetsKt.setOf((Object[])objectArray);
        objectArray = new Integer[]{17, 18, 20};
        C = SetsKt.setOf((Object[])objectArray);
        objectArray = new Integer[]{144, 146, 148, 154, 150, 156, 152};
        D = SetsKt.setOf((Object[])objectArray);
    }

    public static final class a {
        private final boolean a;
        private final Integer b;
        private final boolean c;
        private final boolean d;
        private final String e;

        public a(boolean bl2, Integer n2, boolean bl3, boolean bl4, String string) {
            this.a = bl2;
            this.b = n2;
            this.c = bl3;
            this.d = bl4;
            this.e = string;
        }

        public final boolean a() {
            return this.a;
        }

        public final Integer b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }

        public final String e() {
            return this.e;
        }

        public String toString() {
            return "Ahead(objectAhead=" + this.a + ", rideAhead=" + this.b + ", surfWater=" + this.c + ", surfQualified=" + this.d + ", surfBadgeLine=" + this.e + ")";
        }

        public int hashCode() {
            int n2 = Boolean.hashCode(this.a);
            n2 = n2 * 31 + (this.b == null ? 0 : ((Object)this.b).hashCode());
            n2 = n2 * 31 + Boolean.hashCode(this.c);
            n2 = n2 * 31 + Boolean.hashCode(this.d);
            n2 = n2 * 31 + (this.e == null ? 0 : this.e.hashCode());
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
            if (!Intrinsics.areEqual((Object)this.b, (Object)a2.b)) {
                return false;
            }
            if (this.c != a2.c) {
                return false;
            }
            if (this.d != a2.d) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.e, (Object)a2.e);
        }
    }

    public static interface b {
        public String a();

        public static final class a
        implements com.monmmo.client.z.bl$b {
            public static final a a = new a();
            private static final String b = "CANCEL";

            private a() {
            }

            @Override
            public String a() {
                return b;
            }

            public String toString() {
                return "Cancel";
            }

            public int hashCode() {
                return -1238600849;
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
        implements com.monmmo.client.z.bl$b {
            public static final b_ a = new b_();
            private static final String b = "MAKE FOLLOWER";

            private b_() {
            }

            @Override
            public String a() {
                return b;
            }

            public String toString() {
                return "Follower";
            }

            public int hashCode() {
                return -164496429;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof b_)) {
                    return false;
                }
                b_ cfr_ignored_0 = (b_)object;
                return true;
            }
        }

        public static final class c
        implements com.monmmo.client.z.bl$b {
            public static final c a = new c();
            private static final String b = "ITEM";

            private c() {
            }

            @Override
            public String a() {
                return b;
            }

            public String toString() {
                return "Item";
            }

            public int hashCode() {
                return -1574274744;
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
        implements com.monmmo.client.z.bl$b {
            public static final d a = new d();
            private static final String b = "MAIL";

            private d() {
            }

            @Override
            public String a() {
                return b;
            }

            public String toString() {
                return "Mail";
            }

            public int hashCode() {
                return -1574173716;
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

        public static final class e
        implements com.monmmo.client.z.bl$b {
            private final int a;
            private final String b;

            public e(int n2, String string) {
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                this.a = n2;
                this.b = string;
            }

            public final int b() {
                return this.a;
            }

            @Override
            public String a() {
                return this.b;
            }

            public String toString() {
                return "Move(moveId=" + this.a + ", label=" + this.b + ")";
            }

            public int hashCode() {
                int n2 = Integer.hashCode(this.a);
                n2 = n2 * 31 + this.b.hashCode();
                return n2;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof e)) {
                    return false;
                }
                e e2 = (e)object;
                if (this.a != e2.a) {
                    return false;
                }
                return Intrinsics.areEqual((Object)this.b, (Object)e2.b);
            }
        }

        public static final class f
        implements com.monmmo.client.z.bl$b {
            public static final f a = new f();
            private static final String b = "REGISTER";

            private f() {
            }

            @Override
            public String a() {
                return b;
            }

            public String toString() {
                return "Register";
            }

            public int hashCode() {
                return -1156511144;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof f)) {
                    return false;
                }
                f cfr_ignored_0 = (f)object;
                return true;
            }
        }

        public static final class g
        implements com.monmmo.client.z.bl$b {
            public static final g a = new g();
            private static final String b = "SUMMARY";

            private g() {
            }

            @Override
            public String a() {
                return b;
            }

            public String toString() {
                return "Summary";
            }

            public int hashCode() {
                return 2145190225;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof g)) {
                    return false;
                }
                g cfr_ignored_0 = (g)object;
                return true;
            }
        }

        public static final class h
        implements com.monmmo.client.z.bl$b {
            public static final h a = new h();
            private static final String b = "SWITCH";

            private h() {
            }

            @Override
            public String a() {
                return b;
            }

            public String toString() {
                return "Switch";
            }

            public int hashCode() {
                return -760349655;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof h)) {
                    return false;
                }
                h cfr_ignored_0 = (h)object;
                return true;
            }
        }
    }

    public static final class c {
        private c() {
        }

        public final Set a() {
            return y;
        }

        public final String a(int n2, com.monmmo.client.z.bl$a a2) {
            String string;
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            switch (n2) {
                case 57: {
                    if (!a2.c()) {
                        string = "Can't use that here.";
                        break;
                    }
                    if (a2.d()) {
                        string = null;
                        break;
                    }
                    string = a2.e();
                    if (string != null) break;
                    string = "Can't use that here.";
                    break;
                }
                case 15: 
                case 70: 
                case 249: {
                    if (a2.a()) {
                        string = null;
                        break;
                    }
                    string = "Can't use that here.";
                    break;
                }
                case 127: {
                    Integer n3 = a2.b();
                    int n4 = 127;
                    if (n3 != null && n3 == n4) {
                        string = null;
                        break;
                    }
                    string = "Can't use that here.";
                    break;
                }
                case 431: {
                    Integer n5 = a2.b();
                    int n6 = 431;
                    if (n5 != null && n5 == n6) {
                        string = null;
                        break;
                    }
                    string = "Can't use that here.";
                    break;
                }
                default: {
                    string = null;
                }
            }
            return string;
        }

        public final Set b() {
            return C;
        }

        public final Set c() {
            return D;
        }

        public final String a(int n2, int n3, dn dn2, int n4, int n5, Function2 function2, boolean bl2, Function2 function22, Function2 function23) {
            Intrinsics.checkNotNullParameter((Object)((Object)dn2), (String)"");
            Intrinsics.checkNotNullParameter((Object)function2, (String)"");
            Intrinsics.checkNotNullParameter((Object)function22, (String)"");
            Intrinsics.checkNotNullParameter((Object)function23, (String)"");
            if (n2 != 291 && n2 != 290) {
                return null;
            }
            int n6 = n4 + (dn2 == dn.c ? -1 : (dn2 == dn.d ? 1 : 0));
            int n7 = n5 + (dn2 == dn.b ? -1 : (dn2 == dn.a ? 1 : 0));
            int n8 = 1;
            return n3 != n8 ? "Can't use that here." : (n2 == 291 && ((Number)function23.invoke((Object)nk.a.a(n8), (Object)2157)).intValue() == 0 ? "This can't be used until a new BADGE is obtained." : (n2 == 291 ? (bl2 && this.b().contains(function2.invoke((Object)n6, (Object)n7)) && ((Boolean)function22.invoke((Object)n6, (Object)n7)).booleanValue() ? null : "Can't use that here.") : (dn2 == dn.b && this.c().contains(function2.invoke((Object)n6, (Object)n7)) && (Boolean)function22.invoke((Object)n6, (Object)n7) != false ? null : "Can't use that here.")));
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static final class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] nArray = new int[dn.values().length];
                try {
                    nArray[dn.c.ordinal()] = 1;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                try {
                    nArray[dn.d.ordinal()] = 2;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                try {
                    nArray[dn.b.ordinal()] = 3;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                try {
                    nArray[dn.a.ordinal()] = 4;
                }
                catch (NoSuchFieldError noSuchFieldError) {
                    // empty catch block
                }
                a = nArray;
            }
        }
    }

    public static interface d {

        public static final class a
        implements d {
            public static final a a = new a();

            private a() {
            }

            public String toString() {
                return "Opened";
            }

            public int hashCode() {
                return -1430013156;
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
        implements d {
            private final String a;

            public b(String string) {
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                this.a = string;
            }

            public final String a() {
                return this.a;
            }

            public String toString() {
                return "Refused(line=" + this.a + ")";
            }

            public int hashCode() {
                return this.a.hashCode();
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof b)) {
                    return false;
                }
                b b2 = (b)object;
                return Intrinsics.areEqual((Object)this.a, (Object)b2.a);
            }
        }

        public static final class c
        implements d {
            public static final c a = new c();

            private c() {
            }

            public String toString() {
                return "Unavailable";
            }

            public int hashCode() {
                return -1628398211;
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
    }

    public static final class e {
        private final int a;
        private final String b;
        private final int c;

        public e(int n2, String string, int n3) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            this.a = n2;
            this.b = string;
            this.c = n3;
        }

        public final int a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public String toString() {
            return "Holdable(itemId=" + this.a + ", name=" + this.b + ", quantity=" + this.c + ")";
        }

        public int hashCode() {
            int n2 = Integer.hashCode(this.a);
            n2 = n2 * 31 + this.b.hashCode();
            n2 = n2 * 31 + Integer.hashCode(this.c);
            return n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof e)) {
                return false;
            }
            e e2 = (e)object;
            if (this.a != e2.a) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.b, (Object)e2.b)) {
                return false;
            }
            return this.c == e2.c;
        }
    }

    public static enum f {
        a,
        b,
        c,
        d,
        e,
        f,
        g,
        h,
        i,
        j,
        k;
        private static final /* synthetic */ EnumEntries m;

        static {
            m = EnumEntriesKt.enumEntries((Enum[])f.values());
        }
    }

    private static final class g {
        private final long a;
        private final int b;
        private final String c;

        public g(long l2, int n2, String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            this.a = l2;
            this.b = n2;
            this.c = string;
        }

        public final long a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public String toString() {
            return "PendingHeld(monId=" + this.a + ", expectHeld=" + this.b + ", line=" + this.c + ")";
        }

        public int hashCode() {
            int n2 = Long.hashCode(this.a);
            n2 = n2 * 31 + Integer.hashCode(this.b);
            n2 = n2 * 31 + this.c.hashCode();
            return n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof g)) {
                return false;
            }
            g g2 = (g)object;
            if (this.a != g2.a) {
                return false;
            }
            if (this.b != g2.b) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.c, (Object)g2.c);
        }
    }

    public static interface h {
        public void a(jd var1);

        public void a();

        public boolean a(jd var1, int var2);

        default public String b(jd jd2, int n2) {
            Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
            return null;
        }

        default public boolean a(jd jd2, int n2, jd jd3) {
            Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
            Intrinsics.checkNotNullParameter((Object)jd3, (String)"");
            return false;
        }

        public boolean a(int var1, int var2);

        public boolean a(int var1);

        default public d b() {
            return d.c.a;
        }

        public List c();

        default public Set d() {
            return SetsKt.emptySet();
        }

        default public String b(int n2) {
            return "Can't register that right now.";
        }

        default public List e() {
            return null;
        }

        default public boolean c(jd jd2, int n2) {
            Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
            return false;
        }

        default public boolean b(jd jd2) {
            Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
            return false;
        }

        default public String c(int n2) {
            return "item " + n2;
        }

        default public boolean d(int n2) {
            return false;
        }

        default public boolean f() {
            return false;
        }

        default public boolean c(jd jd2) {
            Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
            return false;
        }

        default public boolean d(jd jd2) {
            Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
            return false;
        }
    }

    public static final class i {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[com.monmmo.client.z.bl$f.values().length];
            try {
                nArray[com.monmmo.client.z.bl$f.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.b.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.f.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.d.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.e.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.g.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.h.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.i.ordinal()] = 9;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.j.ordinal()] = 10;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.client.z.bl$f.k.ordinal()] = 11;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}

