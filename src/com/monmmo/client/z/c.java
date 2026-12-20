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
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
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
    private static final Color DG_ACCENT = new Color(0.365f, 0.208f, 0.745f, 1.0f);
    private static final Color DG_ACCENT_FILL = new Color(0.365f, 0.208f, 0.745f, 0.96f);
    private static final Color DG_ACCENT_BRIGHT = new Color(0.741f, 0.604f, 1.0f, 1.0f);
    private static final Color DG_ACCENT_SOFT = new Color(0.365f, 0.208f, 0.745f, 0.24f);
    private static final Color DG_ACCENT_TAB = new Color(0.365f, 0.208f, 0.745f, 0.42f);
    private static final Color DG_ACCENT_DIM = new Color(0.741f, 0.604f, 1.0f, 0.32f);
    private static final Color DG_CARD = new Color(0.085f, 0.11f, 0.2f, 0.9f);
    private static final Color DG_CARD_LOCKED = new Color(0.055f, 0.07f, 0.13f, 0.86f);
    private static final Color DG_BORDER = new Color(0.26f, 0.31f, 0.48f, 0.85f);
    private static final Color DG_LOCKED_BORDER = new Color(0.20f, 0.25f, 0.39f, 0.72f);
    private static final Color DG_TEXT = new Color(0.95f, 0.96f, 1.0f, 1.0f);
    private static final Color DG_MUTED = new Color(0.57f, 0.64f, 0.78f, 1.0f);
    private static final Color DG_LOCKED_TEXT = new Color(0.50f, 0.56f, 0.70f, 1.0f);
    private static final Color DG_TRACK = new Color(0.15f, 0.19f, 0.31f, 0.9f);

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
        float f7 = Math.min(f2 + 48.0f, f6);
        float f8 = Math.min(a2.d() >= 240.0f ? 112.0f : 78.0f, RangesKt.coerceAtLeast((float)(f6 - f7 - 6.0f), (float)0.0f));
        com.monmmo.client.z.l.a a4 = a3 = f8 >= 24.0f ? new com.monmmo.client.z.l.a(a2.a() + 2.0f, object.e() + 2.0f, a2.c() - 4.0f, f8) : null;
        float f9 = f6 - (a4 != null ? a4.d() + 4.0f : 0.0f);
        float f10 = a2.c() / (float)4;
        float f11 = Math.max(16.0f, f10 - 10.0f);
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
            l2.a(bl2 ? DG_ACCENT_TAB : DG_CARD, bl2 ? DG_ACCENT_BRIGHT : DG_BORDER, a2.a() + 1.0f, a2.b() + 1.0f, Math.max(a2.c() - 2.0f, 1.0f), Math.max(a2.d() - 2.0f, 1.0f), 5.0f, bl2 ? 1.3f : 0.9f);
            String string = b3 == b.b ? "JOURNAL" : b3.a();
            float f3 = Math.min(f2, (a2.c() - 6.0f) / RangesKt.coerceAtLeast((float)l2.a(string, 1.0f), (float)1.0f));
            l2.c(bl2 ? DG_ACCENT_BRIGHT : DG_MUTED, string, a2.a() + a2.c() / 2.0f, dj.a.a(l2, a2, f3), f3);
            if (bl2) {
                float uw = Math.max(40.0f, l2.a(string, f3) * 0.60f);
                l2.a(DG_ACCENT_BRIGHT, a2.a() + (a2.c() - uw) * 0.5f, a2.b() + 1.5f, uw, 2.0f, 1.0f);
            }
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
                    l2.a(bl2 ? DG_ACCENT_TAB : DG_CARD, bl2 ? DG_ACCENT_BRIGHT : DG_BORDER, a4.a() + 1.0f, a4.b() + 1.0f, Math.max(a4.c() - 2.0f, 1.0f), Math.max(a4.d() - 2.0f, 1.0f), 5.0f, bl2 ? 1.3f : 0.9f);
                    String dgLabel = h2.b().toUpperCase(Locale.ROOT);
                    float dgFont = Math.min(f2, (a4.c() - 8.0f) / RangesKt.coerceAtLeast(l2.a(dgLabel, 1.0f), 1.0f));
                    l2.c(bl2 ? DG_ACCENT_BRIGHT : DG_MUTED, dgLabel, a4.a() + a4.c() / 2.0f, dj.a.a(l2, a4, dgFont), dgFont);
                    if (bl2) {
                        float uw = Math.max(36.0f, l2.a(dgLabel, dgFont) * 0.62f);
                        l2.a(DG_ACCENT_BRIGHT, a4.a() + (a4.c() - uw) * 0.5f, a4.b() + 1.5f, uw, 2.0f, 1.0f);
                    }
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
        boolean unlocked = d2.g();
        com.monmmo.client.z.l.a card = new com.monmmo.client.z.l.a(a2.a() + 2.0f, a2.b() + 1.0f, Math.max(a2.c() - 4.0f, 1.0f), Math.max(a2.d() - 3.0f, 1.0f));
        float titleFont = f2 * 0.90f;
        float titleH = l2.a(titleFont);
        if (unlocked && bl2) {
            l2.a(DG_ACCENT_SOFT, card.a() - 3.0f, card.b() - 3.0f, card.c() + 6.0f, card.d() + 6.0f, 10.0f);
        }
        l2.a(unlocked ? (bl2 ? new com.badlogic.gdx.graphics.Color(0.115f, 0.125f, 0.255f, 0.98f) : DG_CARD) : DG_CARD_LOCKED,
                unlocked ? (bl2 ? DG_ACCENT_BRIGHT : DG_BORDER) : DG_LOCKED_BORDER,
                card.a(), card.b(), card.c(), card.d(), 7.0f, unlocked && bl2 ? 1.8f : 0.9f);
        float badge = 9.0f;
        com.monmmo.client.z.l.a iconArea = new com.monmmo.client.z.l.a(card.a() + 8.0f, card.b() + titleH + 7.0f, Math.max(card.c() - 16.0f, 1.0f), RangesKt.coerceAtLeast(card.d() - titleH - 14.0f, 1.0f));
        if (unlocked) {
            com.monmmo.client.z.b.a(com.monmmo.client.z.b.a, l2, bs2, iconArea, d2.f(), d2.l(), m2, 0, 64, null);
            dgStar(l2, card.a() + 10.0f, card.e() - 10.0f, 9.0f, DG_ACCENT_BRIGHT);
        } else {
            dgLock(l2, iconArea.a() + iconArea.c() * 0.5f, iconArea.b() + iconArea.d() * 0.54f, Math.min(26.0f, iconArea.d() * 0.46f), DG_LOCKED_TEXT);
            dgLock(l2, card.a() + 8.5f, card.e() - 9.0f, 8.0f, DG_LOCKED_TEXT);
        }
        l2.c(unlocked ? (bl2 ? Color.WHITE : DG_TEXT) : DG_LOCKED_TEXT, l2.a(d2.b(), card.c() - 8.0f, titleFont), card.a() + card.c() * 0.5f, card.b() + titleH + 1.0f, titleFont);
        Integer goal = d2.k();
        if (goal != null && goal > 0) {
            Long current = d2.j();
            float ratio = RangesKt.coerceIn((float)(current != null ? current.longValue() : 0L) / (float)goal.intValue(), 0.0f, 1.0f);
            float barX = card.a() + 6.0f;
            float barY = card.b() + 2.0f;
            float barW = card.c() - 12.0f;
            l2.a(DG_TRACK, barX, barY, barW, 3.0f, 1.5f);
            if (ratio > 0.001f) {
                l2.a(unlocked ? DG_ACCENT_BRIGHT : DG_ACCENT_DIM, barX, barY, barW * ratio, 3.0f, 1.5f);
            }
            if (!(unlocked && bl2)) {
                String pct = Math.round(ratio * 100.0f) + "%";
                float pf = f2 * 0.50f;
                l2.b(unlocked ? DG_ACCENT_BRIGHT : DG_MUTED, pct, card.f() - 8.0f, card.e() - l2.a(pf) * 0.5f - 4.0f, pf);
            }
        }
        if (unlocked && bl2) {
            String sel = "SELECTED";
            float sf = f2 * 0.54f;
            float sw = l2.a(sel, sf) + 10.0f;
            float sh = l2.a(sf) + 3.0f;
            com.monmmo.client.z.l.a sr = new com.monmmo.client.z.l.a(card.f() - sw - 4.0f, card.e() - sh - 3.0f, sw, sh);
            l2.a(DG_ACCENT_FILL, DG_ACCENT_BRIGHT, sr.a(), sr.b(), sr.c(), sr.d(), sr.d() * 0.35f, 1.0f);
            l2.c(Color.WHITE, sel, sr.a() + sr.c() * 0.5f, dj.a.a(l2, sr, sf), sf);
        }
    }

    private final void a(l var1_1, bs var2_2, com.monmmo.client.z.l.a var3_3, d var4_4, float var5_5, m var6_6, int var7_7, boolean var8_8) {
        boolean unlocked = var4_4.g();
        float pad = 12.0f * var5_5;
        if (unlocked) {
            var1_1.a(DG_ACCENT_SOFT, var3_3.a() - 3.0f, var3_3.b() - 3.0f, var3_3.c() + 6.0f, var3_3.d() + 6.0f, 11.0f);
        }
        var1_1.a(unlocked ? new Color(0.08f, 0.10f, 0.21f, 0.96f) : new Color(0.055f, 0.07f, 0.13f, 0.94f),
                unlocked ? DG_ACCENT_BRIGHT : DG_LOCKED_BORDER,
                var3_3.a(), var3_3.b(), var3_3.c(), var3_3.d(), 9.0f, unlocked ? 1.4f : 0.95f);
        float artH = Math.min(var3_3.d() - pad * 2.0f, 78.0f * var5_5);
        com.monmmo.client.z.l.a art = new com.monmmo.client.z.l.a(var3_3.a() + pad, var3_3.b() + (var3_3.d() - artH) * 0.5f, artH, artH);
        var1_1.a(unlocked ? new Color(0.18f, 0.13f, 0.30f, 0.94f) : DG_CARD_LOCKED, unlocked ? DG_ACCENT_BRIGHT : DG_LOCKED_BORDER, art.a(), art.b(), art.c(), art.d(), 8.0f, unlocked ? 1.35f : 0.9f);
        if (unlocked) {
            com.monmmo.client.z.l.a inner = new com.monmmo.client.z.l.a(art.a() + 3.0f, art.b() + 3.0f, Math.max(art.c() - 6.0f, 1.0f), Math.max(art.d() - 6.0f, 1.0f));
            com.monmmo.client.z.b.a(com.monmmo.client.z.b.a, var1_1, var2_2, inner, var4_4.f(), var4_4.l(), var6_6, 0, 64, null);
        } else {
            dgLock(var1_1, art.a() + art.c() * 0.5f, art.b() + art.d() * 0.5f, art.c() * 0.32f, DG_LOCKED_TEXT);
        }
        float textX = art.f() + 15.0f * var5_5;
        float top = var3_3.e() - 6.0f * var5_5;
        float rightW = Math.min(210.0f * var5_5, var3_3.c() * 0.30f);
        float textW = Math.max(60.0f, var3_3.f() - textX - rightW - 18.0f * var5_5);
        String tier = var4_4.e().a().toUpperCase(Locale.ROOT);
        String category = var4_4.d() == null ? "" : var4_4.d().toUpperCase(Locale.ROOT);
        float smallFont = Math.max(0.62f, var5_5 * 0.70f);
        String small = tier + (category.length() == 0 ? "" : "  /  " + category);
        float smallH = var1_1.a(smallFont);
        com.monmmo.client.z.l.a smallRect = new com.monmmo.client.z.l.a(textX, top - smallH, textW, smallH);
        var1_1.a(unlocked ? DG_ACCENT_BRIGHT : DG_MUTED, var1_1.a(small, textW, smallFont), textX, dj.a.a(var1_1, smallRect, smallFont), smallFont);
        top -= smallH + 1.0f * var5_5;
        float titleFont = Math.max(1.00f, var5_5 * 1.62f);
        float titleH = var1_1.a(titleFont);
        com.monmmo.client.z.l.a titleRect = new com.monmmo.client.z.l.a(textX, top - titleH, textW, titleH);
        var1_1.a(unlocked ? DG_TEXT : DG_LOCKED_TEXT, var1_1.a(var4_4.b(), textW, titleFont), textX, dj.a.a(var1_1, titleRect, titleFont), titleFont);
        top -= titleH + 1.0f * var5_5;
        String progress = com.monmmo.client.a.b.a.a(var4_4);
        String sub;
        if (unlocked) {
            Object rawDate = var4_4.h();
            String dateStr = rawDate != null ? StringsKt.take(rawDate.toString(), 10) : "";
            String by = var4_4.i();
            sub = "Unlocked " + dateStr + (by != null && by.length() > 0 ? " by " + by : "");
        } else {
            sub = progress != null ? "Progress " + progress : "Locked";
        }
        float subFont = Math.max(0.62f, var5_5 * 0.86f);
        float subH = var1_1.a(subFont);
        com.monmmo.client.z.l.a subRect = new com.monmmo.client.z.l.a(textX, top - subH, textW, subH);
        var1_1.a(unlocked ? DG_ACCENT_BRIGHT : DG_MUTED, var1_1.a(sub, textW, subFont), textX, dj.a.a(var1_1, subRect, subFont), subFont);
        top -= subH + 1.0f * var5_5;
        float bodyFont = Math.max(0.60f, var5_5 * 0.86f);
        float descH = var1_1.a(bodyFont);
        if (var4_4.c() != null && top - descH >= var3_3.b() + 2.0f) {
            var1_1.a(unlocked ? DG_MUTED : DG_LOCKED_TEXT, var1_1.a(var4_4.c(), textW, bodyFont), textX, top - descH + 2.0f, bodyFont);
        }
        float statusFont = Math.max(0.62f, var5_5 * 0.82f);
        String status = unlocked ? "UNLOCKED  /  100%" : (progress != null ? progress.toUpperCase(Locale.ROOT) : "LOCKED");
        float statusW = Math.min(rightW - 4.0f, var1_1.a(status, statusFont) + 18.0f * var5_5);
        float statusH = var1_1.a(statusFont) + 7.0f * var5_5;
        com.monmmo.client.z.l.a statusRect = new com.monmmo.client.z.l.a(var3_3.f() - statusW - 12.0f * var5_5, var3_3.b() + var3_3.d() * 0.5f - statusH * 0.2f, statusW, statusH);
        var1_1.a(unlocked ? DG_ACCENT_SOFT : DG_CARD_LOCKED, unlocked ? DG_ACCENT_BRIGHT : DG_LOCKED_BORDER, statusRect.a(), statusRect.b(), statusRect.c(), statusRect.d(), 5.0f, unlocked ? 1.2f : 0.8f);
        var1_1.c(unlocked ? DG_ACCENT_BRIGHT : DG_MUTED, status, statusRect.a() + statusRect.c() * 0.5f, dj.a.a(var1_1, statusRect, statusFont), statusFont);
        Integer goal = var4_4.k();
        if (goal != null && goal > 0) {
            Long current = var4_4.j();
            float ratio = RangesKt.coerceIn((float)(current != null ? current.longValue() : 0L) / (float)goal.intValue(), 0.0f, 1.0f);
            float barW = statusRect.c();
            float barY = statusRect.b() - 6.0f * var5_5;
            var1_1.a(DG_TRACK, statusRect.a(), barY, barW, 3.0f, 1.5f);
            if (ratio > 0.001f) {
                var1_1.a(unlocked ? DG_ACCENT_BRIGHT : DG_ACCENT_DIM, statusRect.a(), barY, barW * ratio, 3.0f, 1.5f);
            }
        }
    }

    private static void dgLock(l l2, float cx, float cy, float size, Color color) {
        float w = size;
        float bodyH = w * 0.68f;
        float bodyY = cy - bodyH * 0.58f;
        l2.a(color, cx - w * 0.5f, bodyY, w, bodyH, bodyH * 0.22f);
        float hole = w * 0.20f;
        l2.a(DG_CARD_LOCKED, cx - hole * 0.5f, bodyY + bodyH * 0.34f, hole, hole, hole * 0.5f);
        l2.a(DG_CARD_LOCKED, cx - hole * 0.22f, bodyY + bodyH * 0.10f, hole * 0.44f, bodyH * 0.30f, hole * 0.18f);
        float sw = w * 0.64f;
        float sh = w * 0.46f;
        float topY = bodyY + bodyH - w * 0.05f;
        float bar = Math.max(1.4f, w * 0.13f);
        l2.a(color, cx - sw * 0.5f, topY - sh * 0.22f, bar, sh * 0.55f, bar * 0.5f);
        l2.a(color, cx + sw * 0.5f - bar, topY - sh * 0.22f, bar, sh * 0.55f, bar * 0.5f);
        l2.a(color, cx - sw * 0.5f, topY + sh * 0.30f, sw, bar, bar * 0.5f);
    }

    private static void dgStar(l l2, float cx, float cy, float size, Color color) {
        float t = Math.max(1.3f, size * 0.24f);
        l2.a(color, cx - size * 0.5f, cy - t * 0.5f, size, t, t * 0.5f);
        l2.a(color, cx - t * 0.5f, cy - size * 0.5f, t, size, t * 0.5f);
        float d = size * 0.28f;
        l2.a(color, cx - d * 0.5f, cy - d * 0.5f, d, d, d * 0.5f);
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
