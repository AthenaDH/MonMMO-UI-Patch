/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.cq;
import com.monmmo.client.z.g.au;
import com.monmmo.client.z.g.av;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class en {
    public static final en a = new en();
    private static final Color b;
    private static final Color c;
    private static final Color d;
    private static final Color e;
    private static final Color f;
    private static final Lazy g;
    private static final Color h;
    private static final Color i;
    private static final Color j;
    private static final Color k;
    private static final Color l;
    private static final Color m;

    private en() {
    }

    private final bs b() {
        Lazy lazy = g;
        return (bs)lazy.getValue();
    }

    public final bs a() {
        bs bs2;
        bs bs3 = bs2 = new bs();
        boolean bl2 = false;
        bs3.a().set(b);
        bs3.b().set(d);
        bs3.c().set(c);
        bs3.d().set(e);
        bs3.e().set(Color.valueOf((String)"22294b"));
        bs3.f().set(Color.valueOf((String)"374375"));
        bs3.g().set(Color.valueOf((String)"f3f6fc"));
        bs3.h().set(Color.valueOf((String)"9aa6c4"));
        bs3.i().set(h);
        bs3.j().set(Color.valueOf((String)"f98093"));
        bs3.k().set(Color.valueOf((String)"181e38"));
        bs3.l().set(Color.valueOf((String)"181e38"));
        bs3.m().set(f);
        bs3.p().set(Color.valueOf((String)"286e58"));
        bs3.u().set(e);
        bs3.v().set(bs3.b());
        bs3.w().set(Color.valueOf((String)"283159"));
        bs3.x().set(Color.valueOf((String)"727eb0"));
        return bs2;
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, bs bs2, Color color) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        float rad = Math.min(7.0f, Math.min(a2.c(), a2.d()) * 0.35f);
        l2.a(color, bs2.b(), a2.a(), a2.b(), a2.c(), a2.d(), rad, 1.15f);
    }

    public final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, String string, bs bs2, db db2, boolean bl2, boolean bl3, Function0 function0) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        Color color = !bl3 ? bs2.l() : (bl2 ? new Color(0.390f, 0.280f, 0.680f, 0.96f) : (aw2.a(a2) ? bs2.f() : bs2.w()));
        Color border = !bl3 ? bs2.b() : (bl2 ? new Color(0.860f, 0.760f, 1.000f, 1.0f) : (aw2.a(a2) ? bs2.i() : bs2.x()));
        float rad = Math.min(7.0f, Math.min(a2.c(), a2.d()) * 0.35f);
        l2.a(color, border, a2.a(), a2.b(), a2.c(), a2.d(), rad, bl2 ? 1.4f : 1.15f);
        Color color2 = !bl3 ? bs2.h() : (bl2 ? Color.WHITE : bs2.g());
        float f2 = a2.c() - db2.d();
        float f3 = l2.a(string, db2.G()) <= f2 ? db2.G() : db2.H();
        l2.c(color2, l2.a(string, f2, f3), a2.a() + a2.c() / 2.0f, dj.a.a(l2, a2, f3), f3);
        if (bl2 && a2.c() > 30.0f) {
            l2.a(h, a2.a() + 4.0f, a2.b() + a2.d() - 2.2f, Math.max(1.0f, a2.c() - 8.0f), 2.0f, 1.0f);
        }
        if (bl3) {
            aw2.a(a2, (arg_0, arg_1) -> en.a(function0, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
        }
    }

    public static /* synthetic */ void a(en en2, l l2, aw aw2, com.monmmo.client.z.l.a a2, String string, bs bs2, db db2, boolean bl2, boolean bl3, Function0 function0, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x80) != 0) {
            bl3 = true;
        }
        en2.a(l2, aw2, a2, string, bs2, db2, bl2, bl3, function0);
    }

    public final boolean a(l l2, String string, float f2, db db2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        return l2.a(string, db2.H()) <= f2 - db2.d();
    }

    public final a a(int n2) {
        a[] vals = a.class.getEnumConstants();
        return n2 >= 31 ? vals[0] : (n2 >= 25 ? vals[1] : (n2 <= 0 ? vals[2] : vals[3]));
    }

    public final Color a(a a2) {
        Intrinsics.checkNotNullParameter((Object)((Object)a2), (String)"");
        switch (a2.ordinal()) {
            case 0:
                return h;
            case 1:
                return i;
            case 2:
                return j;
            case 3:
                return k;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final Color b(a a2) {
        Intrinsics.checkNotNullParameter((Object)((Object)a2), (String)"");
        return a2.ordinal() == 0 ? l : m;
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, String string, Color color, db db2, float f2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        float f3 = RangesKt.coerceAtLeast((float)(a2.c() - db2.d()), (float)1.0f);
        float f4 = l2.a(f2);
        int n2 = RangesKt.coerceAtLeast((int)((int)(a2.d() / f4)), (int)1);
        List list = dj.a.a(l2, string, f3, n2, f2);
        float f5 = a2.b() + (a2.d() + f4 * (float)list.size()) / 2.0f;
        Iterator iterator = ((Iterable)list).iterator();
        int n3 = 0;
        while (iterator.hasNext()) {
            int n4 = n3++;
            String string2 = (String)iterator.next();
            com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a(), f5 - (float)(n4 + 1) * f4, a2.c(), f4);
            l2.c(color, string2, a2.a() + a2.c() / 2.0f, dj.a.a(l2, a3, f2), f2);
        }
    }

    public static /* synthetic */ void a(en en2, l l2, com.monmmo.client.z.l.a a2, String string, Color color, db db2, float f2, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            f2 = db2.G();
        }
        en2.a(l2, a2, string, color, db2, f2);
    }

    public final Pair a(l l2, String string, float f2, int n2, db db2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        List<String> tokens = StringsKt.split$default((CharSequence)string, (char[])new char[]{' '}, (boolean)false, (int)0, (int)6, null);
        List<String> nonBlank = new ArrayList<>();
        for (String t2 : tokens) {
            if (((CharSequence)t2).length() > 0) {
                nonBlank.add(t2);
            }
        }
        float f3 = db2.H() * 0.85f;
        float[] scales = new float[]{db2.H(), f3};
        for (float f4 : scales) {
            List<String> wrapped = dj.a.a(l2, string, f2, n2, f4);
            List<String> wrappedTokens = new ArrayList<>();
            for (String line : wrapped) {
                CollectionsKt.addAll(wrappedTokens, StringsKt.split$default((CharSequence)line, (char[])new char[]{' '}, (boolean)false, (int)0, (int)6, null));
            }
            int wrappedNonBlank = 0;
            for (String wt : wrappedTokens) {
                if (((CharSequence)wt).length() > 0) {
                    wrappedNonBlank++;
                }
            }
            if (wrappedNonBlank < nonBlank.size()) continue;
            boolean fits = true;
            for (String line : wrapped) {
                if (l2.a(line, f4) > f2) {
                    fits = false;
                    break;
                }
            }
            if (fits) {
                return TuplesKt.to((Object)wrapped, (Object)Float.valueOf(f4));
            }
        }
        List<String> dropped = CollectionsKt.dropLast((List)dj.a.a(l2, string, f2, n2, f3), (int)1);
        List<String> droppedTokens = new ArrayList<>();
        for (String line : dropped) {
            CollectionsKt.addAll(droppedTokens, StringsKt.split$default((CharSequence)line, (char[])new char[]{' '}, (boolean)false, (int)0, (int)6, null));
        }
        int count = 0;
        for (String dt : droppedTokens) {
            if (((CharSequence)dt).length() > 0) {
                count++;
            }
        }
        String rest = CollectionsKt.joinToString$default((Iterable)CollectionsKt.drop((Iterable)nonBlank, (int)count), (CharSequence)" ", null, null, (int)0, null, null, (int)62, null);
        return TuplesKt.to((Object)CollectionsKt.plus((Collection)dropped, (Object)l2.a(rest, f2, f3)), (Object)Float.valueOf(f3));
    }

    public final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, db db2, boolean bl2, bs bs2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        if (bl2 || aw2.a(a2)) {
            Color rowFill = bl2 ? bs2.f() : bs2.e();
            Color rowBorder = bl2 ? bs2.i() : bs2.b();
            l2.a(rowFill, rowBorder, a2.a(), a2.b(), a2.c(), a2.d(), 7.0f, bl2 ? 1.25f : 1.0f);
        }
        if (bl2 && a2.d() > 8.0f) {
            l2.a(bs2.i(), a2.a() + 2.0f, a2.b() + 4.0f, 3.0f, a2.d() - 8.0f, 1.5f);
        }
    }

    public static /* synthetic */ void a(en en2, l l2, aw aw2, com.monmmo.client.z.l.a a2, db db2, boolean bl2, bs bs2, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            bs2 = en2.b();
        }
        en2.a(l2, aw2, a2, db2, bl2, bs2);
    }

    public final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, cq cq2, av av2, bs bs2, db db2, String string) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cq2, (String)"");
        Intrinsics.checkNotNullParameter((Object)av2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.a(l2, a2, bs2, av2.a(cq2) ? bs2.f() : bs2.l());
        au.a(au.a, l2, aw2, a2, cq2, av2, bs2, db2, string, true, null, null, 1536, null);
    }

    public static /* synthetic */ void a(en en2, l l2, aw aw2, com.monmmo.client.z.l.a a2, cq cq2, av av2, bs bs2, db db2, String string, int n2, Object object) {
        if ((n2 & 0x80) != 0) {
            string = "";
        }
        en2.a(l2, aw2, a2, cq2, av2, bs2, db2, string);
    }

    private static final bs c() {
        return a.a();
    }

    private static final boolean a(Function0 function0, float f2, float f3) {
        function0.invoke();
        return true;
    }

    static {
        Color color = Color.valueOf((String)"101428");
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        b = color;
        Color color2 = Color.valueOf((String)"181e38");
        Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
        c = color2;
        Color color3 = Color.valueOf((String)"5d6488");
        Intrinsics.checkNotNullExpressionValue((Object)color3, (String)"");
        d = color3;
        Color color4 = Color.valueOf((String)"bd9aff");
        Intrinsics.checkNotNullExpressionValue((Object)color4, (String)"");
        e = color4;
        Color color5 = Color.valueOf((String)"6ceeaa");
        Intrinsics.checkNotNullExpressionValue((Object)color5, (String)"");
        f = color5;
        g = LazyKt.lazy(en::c);
        Color colorGold = Color.valueOf((String)"efc462");
        Intrinsics.checkNotNullExpressionValue((Object)colorGold, (String)"");
        h = colorGold;
        Color color6 = Color.valueOf((String)"235e4a");
        Intrinsics.checkNotNullExpressionValue((Object)color6, (String)"");
        i = color6;
        Color color7 = Color.valueOf((String)"6b2338");
        Intrinsics.checkNotNullExpressionValue((Object)color7, (String)"");
        j = color7;
        Color color8 = Color.valueOf((String)"13182e");
        Intrinsics.checkNotNullExpressionValue((Object)color8, (String)"");
        k = color8;
        Color color9 = Color.valueOf((String)"0d1122");
        Intrinsics.checkNotNullExpressionValue((Object)color9, (String)"");
        l = color9;
        Color color10 = Color.valueOf((String)"f3f6fc");
        Intrinsics.checkNotNullExpressionValue((Object)color10, (String)"");
        m = color10;
    }

    public static enum a {
        a,
        b,
        c,
        d;
    }

    public static final class b {
        public static final /* synthetic */ int[] a;

        static {
            a[] vals = a.class.getEnumConstants();
            int[] nArray = new int[vals.length];
            for (int idx = 0; idx < vals.length; ++idx) {
                nArray[vals[idx].ordinal()] = idx + 1;
            }
            a = nArray;
        }
    }
}
