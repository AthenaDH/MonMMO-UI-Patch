/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Texture
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.CharsKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.monmmo.client.z.bb;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

public final class bc {
    public static final bc a = new bc();
    private static final Map b;
    private static final Color c;
    private static final Color d;
    private static final Color e;
    private static final Color f;
    private static final Color g;
    private static final Color h;
    private static final Color i;
    private static final Color j;
    private static final Color k;
    private static final Color l;
    private static final Color m;
    private static final Color n;
    private static final Color o;
    private static final Color p;
    private static final Color q;
    private static final Color r;
    private static final Color s;
    private static final Color t;
    private static final Color u;
    private static final Color v;
    private static final Color w;
    private static final Color x;
    private static final Color y;
    private static final Color z;
    private static final Color A;
    private static final Color B;
    private static final Color C;
    private static final Color D;
    private static final Color E;
    private static final Color F;
    private static final Color G;
    private static final Color H;
    private static final Color I;
    private static final Color J;
    private static final Color K;
    private static final Color L;
    private static final Color M;
    private static final Color N;

    private bc() {
    }

    public final float a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return RangesKt.coerceAtLeast((float)Math.min(a2.c() / 800.0f, a2.d() / 480.0f), (float)0.55f);
    }

    public final a b(com.monmmo.client.z.l.a a2) {
        com.monmmo.client.z.l.a a3;
        float f2;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f3 = this.a(a2);
        float f4 = 10.0f * f3;
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a2.a() + f4, a2.b() + f4, a2.c() - 2.0f * f4, a2.d() - 2.0f * f4);
        float f5 = Math.max(62.0f * f3, 42.0f);
        float f6 = Math.max(46.0f * f3, 32.0f);
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a4.a(), a4.e() - f5, a4.c(), f5);
        com.monmmo.client.z.l.a a6 = new com.monmmo.client.z.l.a(a4.a(), a4.b(), a4.c(), f6);
        float f7 = 12.0f * f3;
        float f8 = 8.0f * f3;
        com.monmmo.client.z.l.a a7 = new com.monmmo.client.z.l.a(a4.a() + f7, a6.e() + f8, a4.c() - 2.0f * f7, a5.b() - f8 - a6.e() - f8);
        boolean bl2 = a7.c() >= a7.d() * 1.15f;
        com.monmmo.client.z.l.a a8 = null;
        com.monmmo.client.z.l.a a9 = null;
        if (bl2) {
            f2 = a7.c() * 0.52f;
            a8 = new com.monmmo.client.z.l.a(a7.a(), a7.b(), f2, a7.d());
            a9 = new com.monmmo.client.z.l.a(a7.a() + f2 + 2.0f * f8, a7.b(), a7.c() - f2 - 2.0f * f8, a7.d());
        } else {
            f2 = a7.d() * 0.36f;
            a9 = new com.monmmo.client.z.l.a(a7.a(), a7.b(), a7.c(), f2);
            a8 = new com.monmmo.client.z.l.a(a7.a(), a7.b() + f2 + f8, a7.c(), a7.d() - f2 - f8);
        }
        f2 = Math.max(16.0f * f3, 13.0f);
        float f9 = 5.0f * f3;
        float f10 = Math.max(5.0f * f3, 4.0f);
        float f11 = RangesKt.coerceAtLeast((float)((a8.d() - 2.0f * (f2 + f10) - 7.0f * f9) / 5.8f), (float)8.0f);
        float f12 = 0.0f;
        f12 = a8.e();
        com.monmmo.client.z.l.a a10 = new com.monmmo.client.z.l.a(a8.a(), f12 - f2, a8.c(), f2);
        com.monmmo.client.z.l.a a11 = new com.monmmo.client.z.l.a(a8.a(), (f12 -= f2 + f10) - f11, a8.c(), f11);
        com.monmmo.client.z.l.a a12 = new com.monmmo.client.z.l.a(a8.a(), (f12 -= f11 + f9 * 2.0f) - f2, a8.c(), f2);
        f12 -= f2 + f10;
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)4);
        boolean bl3 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl4 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n2;
            int n3 = n2 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl5 = false;
            com.monmmo.client.z.l.a a13 = a3 = new com.monmmo.client.z.l.a(a8.a(), f12 - f11, a8.c(), f11);
            boolean bl6 = false;
            f12 -= f11 + f9;
            collection2.add(a3);
        }
        List list = (List)collection;
        float f13 = f11 * 0.8f;
        com.monmmo.client.z.l.a a14 = new com.monmmo.client.z.l.a(a8.a(), (f12 -= f9) - f13, a8.c(), f13);
        float f14 = RangesKt.coerceAtMost((float)Math.max(150.0f * f3, 84.0f), (float)(a6.c() * 0.3f));
        float f15 = a6.d() - 14.0f * f3;
        com.monmmo.client.z.l.a a15 = new com.monmmo.client.z.l.a(a6.f() - f7 - f14, a6.b() + 7.0f * f3, f14, f15);
        float f16 = RangesKt.coerceAtMost((float)(f14 * 1.45f), (float)(a6.c() * 0.42f));
        com.monmmo.client.z.l.a a16 = new com.monmmo.client.z.l.a(a15.a() - f8 - f16, a15.b(), f16, f15);
        float f17 = RangesKt.coerceAtMost((float)(a4.c() * 0.82f), (float)(560.0f * f3));
        float f18 = RangesKt.coerceAtMost((float)Math.max(140.0f * f3, 112.0f), (float)(a4.d() * 0.6f));
        a3 = new com.monmmo.client.z.l.a(a4.a() + (a4.c() - f17) / 2.0f, a4.b() + (a4.d() - f18) / 2.0f, f17, f18);
        float f19 = (a3.c() - 3.0f * f7) / 2.0f;
        float f20 = RangesKt.coerceAtMost((float)(a3.d() * 0.3f), (float)(44.0f * f3));
        com.monmmo.client.z.l.a a17 = new com.monmmo.client.z.l.a(a3.a() + f7, a3.b() + f7, f19, f20);
        com.monmmo.client.z.l.a a18 = new com.monmmo.client.z.l.a(a17.f() + f7, a3.b() + f7, f19, f20);
        return new a(f3, a4, a5, a6, a10, a11, a12, list, a14, a9, a16, a15, a3, a17, a18, bl2);
    }

    public final bb.f a(com.monmmo.client.z.l.a a2, int n2, bb.e e2, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)((Object)e2), (String)"");
        a a3 = this.b(a2);
        if (e2 != bb.e.a) {
            return bc.a(a3.n(), f2, f3) ? (bb.f)bb.f.e.a : (bc.a(a3.o(), f2, f3) ? (bb.f)bb.f.c.a : null);
        }
        if (bc.a(a3.f(), f2, f3)) {
            return new bb.f.d(0);
        }
        int n3 = RangesKt.coerceAtMost((int)n2, (int)4);
        for (int i2 = 0; i2 < n3; ++i2) {
            if (!bc.a((com.monmmo.client.z.l.a)a3.h().get(i2), f2, f3)) continue;
            return new bb.f.d(i2 + 1);
        }
        if (bc.a(a3.i(), f2, f3)) {
            return new bb.f.d(RangesKt.coerceAtMost((int)n2, (int)4) + 1);
        }
        if (bc.a(a3.k(), f2, f3)) {
            return bb.f.a.a;
        }
        if (bc.a(a3.l(), f2, f3)) {
            return bb.f.b.a;
        }
        return null;
    }

    public final String a(b b2) {
        String string;
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        if (b2.h() == 0) {
            string = "Make room";
        } else if (b2.h() == b2.n()) {
            string = "Don't learn";
        } else {
            c c2 = b2.o();
            boolean bl2 = c2 != null ? c2.k() : false;
            if (bl2) {
                string = "Can't forget";
            } else {
                Object object = b2.o();
                if (object == null || (object = ((c)object).a()) == null) {
                    object = "";
                }
                string = ((Object)StringsKt.trim((CharSequence)("Forget " + (String)object))).toString();
            }
        }
        return string;
    }

    /*
     * Unable to fully structure code
     */
    public final void a(l l2, com.monmmo.client.z.l.a a2, b b2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        a lay = this.b(a2);
        float scale = lay.a();
        float rawLh = l2.b(1.0f);
        final float lineH = rawLh > 0.0f ? rawLh : 10.0f;
        if (bl2) {
            l2.b(bc.c, a2.a(), a2.b(), a2.c(), a2.d());
        }
        this.a(l2, bc.o, new com.monmmo.client.z.l.a(lay.b().a() - 2.0f * scale, lay.b().b() - 2.0f * scale, lay.b().c() + 4.0f * scale, lay.b().d() + 4.0f * scale), 10.0f * scale);
        this.a(l2, bc.d, lay.b(), 9.0f * scale);
        com.monmmo.client.z.l.a hdr = lay.c();
        l2.b(bc.e, hdr.a() + 4.0f * scale, hdr.b(), hdr.c() - 8.0f * scale, hdr.d() - 4.0f * scale);
        l2.b(bc.f, hdr.a() + 4.0f * scale, hdr.b(), hdr.c() - 8.0f * scale, 2.0f * scale);
        float iconSz = hdr.d() - 16.0f * scale;
        float iconX = hdr.a() + 14.0f * scale;
        float iconY = hdr.b() + (hdr.d() - iconSz) / 2.0f;
        this.a(l2, bc.C, new com.monmmo.client.z.l.a(iconX, iconY, iconSz, iconSz), 6.0f * scale);
        l2.b(b2.c(), iconX, iconY, iconSz, iconSz);
        float textX = iconX + iconSz + 12.0f * scale;
        float textW = hdr.f() - 16.0f * scale - textX;
        float titleFs = bc.c(lineH, Math.max(17.0f * scale, 11.5f));
        float subFs = bc.c(lineH, 12.0f * scale);
        Integer lvInt = b2.b();
        String lvStr = lvInt != null ? "  Lv." + lvInt.intValue() : "";
        String headline = l2.a(b2.a() + lvStr + " wants to learn " + b2.d().a() + "!", textW, titleFs);
        float titleY = hdr.e() - 12.0f * scale;
        Color whiteCol = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue((Object)whiteCol, (String)"");
        this.a(l2, whiteCol, headline, textX, titleY, titleFs, scale);
        String subTxt = b2.l();
        if (subTxt == null) {
            subTxt = b2.f() ? "This Pok\u00e9mon's moves can't be read right now." : (b2.g() == bb.e.a && b2.h() == 0 ? "It already knows four moves. Make room for it?" : "Pick a move to forget, or don't learn it.");
        }
        this.a(l2, b2.l() != null || b2.f() ? bc.g : bc.h, l2.a(subTxt, textW, subFs), textX, titleY - bc.d(lineH, titleFs) - 9.0f * scale, subFs, scale);
        float secFs = bc.c(lineH, 10.5f * scale);
        bc.a(l2, scale, secFs, lineH, lay.e(), "NEW MOVE");
        Function1 fnC = new Function1(){

            public final Float a(float f2) {
                return Float.valueOf(bc.c(lineH, f2));
            }

            public /* synthetic */ Object invoke(Object object) {
                return this.a(((Number)object).floatValue());
            }
        };
        Function1 fnD = new Function1(){

            public final Float a(float f2) {
                return Float.valueOf(bc.d(lineH, f2));
            }

            public /* synthetic */ Object invoke(Object object) {
                return this.a(((Number)object).floatValue());
            }
        };
        this.a(l2, lay.f(), b2.d(), b2.g() == bb.e.a && b2.h() == 0, true, scale, fnC, fnD);
        bc.a(l2, scale, secFs, lineH, lay.g(), b2.f() ? "KNOWN MOVES (unavailable)" : "KNOWN MOVES");
        for (int i2 = 0; i2 < 4; ++i2) {
            c known = (c)CollectionsKt.getOrNull((List)b2.e(), (int)i2);
            if (known == null) {
                this.a(l2, bc.m, (com.monmmo.client.z.l.a)lay.h().get(i2), 6.0f * scale);
                continue;
            }
            this.a(l2, (com.monmmo.client.z.l.a)lay.h().get(i2), known, b2.g() == bb.e.a && b2.h() == i2 + 1, false, scale, fnC, fnD);
        }
        this.a(l2, lay.i(), "Don't learn " + b2.d().a(), b2.g() == bb.e.a && b2.h() == b2.n(), scale, fnC, fnD);
        this.a(l2, lay.j(), b2, scale, fnC, fnD);
        com.monmmo.client.z.l.a ftr = lay.d();
        l2.b(bc.e, ftr.a() + 4.0f * scale, ftr.b() + 4.0f * scale, ftr.c() - 8.0f * scale, ftr.d() - 4.0f * scale);
        l2.b(bc.f, ftr.a() + 4.0f * scale, ftr.e() - 2.0f * scale, ftr.c() - 8.0f * scale, 2.0f * scale);
        float hintFs = bc.c(lineH, 11.5f * scale);
        String hintTxt = b2.m() ? "Arrows: choose" : "Tap a move";
        float hintW = lay.k().a() - ftr.a() - 30.0f * scale;
        if (hintW > 30.0f * scale) {
            this.a(l2, bc.h, l2.a(hintTxt, hintW, hintFs), ftr.a() + 18.0f * scale, ftr.b() + (ftr.d() + bc.d(lineH, hintFs)) / 2.0f + 1.0f * scale, hintFs, scale);
        }
        boolean inSelect = b2.g() == bb.e.a;
        String actUpper = this.a(b2).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)actUpper, (String)"");
        String actTxt = actUpper + (b2.m() ? " (Z)" : "");
        boolean actReady = inSelect && (b2.o() == null || !b2.o().k());
        this.a(l2, lay.k(), actTxt, actReady ? bc.M : bc.K, scale, fnC, fnD, inSelect && !b2.j() ? b2.k() : 1.0f);
        bc.a(this, l2, lay.l(), b2.m() ? "STOP (X)" : "STOP", bc.K, scale, fnC, fnD, 0.0f, 128, null);
        if (!inSelect) {
            l2.b(bc.H, lay.b().a(), lay.b().b(), lay.b().c(), lay.b().d());
            com.monmmo.client.z.l.a dlg = lay.m();
            this.a(l2, bc.n, new com.monmmo.client.z.l.a(dlg.a() - 3.0f * scale, dlg.b() - 3.0f * scale, dlg.c() + 6.0f * scale, dlg.d() + 6.0f * scale), 10.0f * scale);
            this.a(l2, bc.o, dlg, 9.0f * scale);
            this.a(l2, bc.I, new com.monmmo.client.z.l.a(dlg.a() + 2.0f * scale, dlg.b() + 2.0f * scale, dlg.c() - 4.0f * scale, dlg.d() - 4.0f * scale), 8.0f * scale);
            boolean confirmForget = b2.g() == bb.e.b;
            String selName = b2.o() != null && b2.o().a() != null ? b2.o().a() : "it";
            String dlgTitle = confirmForget ? "Forget " + selName + " and learn " + b2.d().a() + "?" : "Stop learning " + b2.d().a() + "?";
            String dlgBody = confirmForget ? selName + " will be gone. " + b2.a() + " learns " + b2.d().a() + " in its place." : b2.a() + " keeps its moves and won't learn " + b2.d().a() + ".";
            float dlgMaxW = dlg.c() - 28.0f * scale;
            float dlgTitleFs = bc.c(lineH, 17.0f * scale);
            if (l2.a(dlgTitle, dlgTitleFs) > dlgMaxW) {
                dlgTitleFs *= dlgMaxW / l2.a(dlgTitle, dlgTitleFs);
            }
            float dlgTitleY = dlg.e() - 16.0f * scale;
            Color dlgWhite = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue((Object)dlgWhite, (String)"");
            this.a(l2, dlgWhite, dlgTitle, dlg.a() + (dlg.c() - l2.a(dlgTitle, dlgTitleFs)) / 2.0f, dlgTitleY, dlgTitleFs, scale);
            float dlgBodyFs = bc.c(lineH, 11.5f * scale);
            List dlgLines = dj.a.a(l2, dlgBody, dlgMaxW, 2, dlgBodyFs);
            float dlgLineY = dlgTitleY - bc.d(lineH, dlgTitleFs) - 10.0f * scale;
            for (Object lineObj : dlgLines) {
                String lineStr = (String)lineObj;
                this.a(l2, bc.h, lineStr, dlg.a() + (dlg.c() - l2.a(lineStr, dlgBodyFs)) / 2.0f, dlgLineY, dlgBodyFs, scale);
                dlgLineY -= l2.a(dlgBodyFs);
            }
            String yesTxt = confirmForget ? "YES, FORGET" : "YES, STOP";
            String noTxt = confirmForget ? "NO, KEEP IT" : "NO, GO BACK";
            if (b2.i() == 0) {
                this.a(l2, bc.n, this.a(lay.n(), 3.0f * scale), 7.0f * scale);
            } else {
                this.a(l2, bc.n, this.a(lay.o(), 3.0f * scale), 7.0f * scale);
            }
            this.a(l2, lay.n(), yesTxt, b2.i() == 0 ? bc.M : bc.K, scale, fnC, fnD, !b2.j() ? b2.k() : 1.0f);
            bc.a(this, l2, lay.o(), noTxt, b2.i() == 1 ? bc.L : bc.K, scale, fnC, fnD, 0.0f, 128, null);
        }
    }

    public static /* synthetic */ void a(bc bc2, l l2, com.monmmo.client.z.l.a a2, b b2, boolean bl2, int n2, Object object) {
        if ((n2 & 8) != 0) {
            bl2 = true;
        }
        bc2.a(l2, a2, b2, bl2);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, c c2, boolean bl2, boolean bl3, float f2, Function1 function1, Function1 function12) {
        float f3 = 6.0f * f2;
        if (bl2) {
            this.a(l2, n, this.a(a2, 3.0f * f2), f3 + 2.0f * f2);
        }
        this.a(l2, o, a2, f3);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + 2.0f * f2, a2.b() + 2.0f * f2, a2.c() - 4.0f * f2, a2.d() - 4.0f * f2);
        Color color = bl3 ? (bl2 ? u : t) : (c2.k() ? (bl2 ? w : v) : (bl2 ? s : r));
        this.a(l2, color, a3, f3 - 1.0f * f2);
        l2.a(B, a3.a() + f3, a3.b() + a3.d() * 0.55f, a3.c() - 2.0f * f3, a3.d() * 0.45f - 2.0f * f2, Math.max(f3 - 2.0f * f2, 2.0f));
        float f4 = 10.0f * f2;
        float f5 = RangesKt.coerceIn((float)(a3.d() * 0.5f), (float)12.0f, (float)(26.0f * RangesKt.coerceAtLeast((float)f2, (float)0.6f)));
        float f6 = f5 * 2.6f;
        float f7 = a3.a() + f4;
        float f8 = a3.b() + (a3.d() - f5) / 2.0f;
        this.a(l2, new com.monmmo.client.z.l.a(f7, f8, f6, f5), c2, f2, function1, function12);
        float f9 = f7 + f6 + 10.0f * f2;
        float f10 = ((Number)function1.invoke((Object)Float.valueOf(RangesKt.coerceAtMost((float)(a3.d() * 0.24f), (float)(13.0f * f2))))).floatValue();
        String string = "PP " + c2.n();
        float f11 = l2.a(string, f10);
        float f12 = a3.f() - f4;
        float f13 = ((Number)function1.invoke((Object)Float.valueOf(Math.max(RangesKt.coerceAtMost((float)(a3.d() * 0.32f), (float)(17.0f * f2)), 10.5f)))).floatValue();
        String string2 = "";
        if (bl3) {
            string2 = "NEW";
        }
        if (c2.k()) {
            string2 = "HM";
        }
        float f14 = ((Number)function1.invoke((Object)Float.valueOf(RangesKt.coerceAtMost((float)(a3.d() * 0.2f), (float)(10.0f * f2))))).floatValue();
        float f15 = ((CharSequence)string2).length() == 0 ? 0.0f : l2.a(string2, f14) + 12.0f * f2;
        float f16 = f12 - f11 - 12.0f * f2 - f15 - f9;
        String string3 = l2.a(c2.a(), RangesKt.coerceAtLeast((float)f16, (float)10.0f), f13);
        Color color2 = c2.k() ? D : Color.WHITE;
        float f17 = a3.b() + a3.d() / 2.0f;
        Intrinsics.checkNotNull((Object)color2);
        this.a(l2, color2, string3, f9, f17 + ((Number)function12.invoke((Object)Float.valueOf(f13))).floatValue() / 2.0f, f13, f2);
        f9 += l2.a(string3, f13) + 8.0f * f2;
        if (((CharSequence)string2).length() > 0) {
            float f18 = ((Number)function12.invoke((Object)Float.valueOf(f14))).floatValue() + 7.0f * f2;
            this.a(l2, c2.k() ? y : x, new com.monmmo.client.z.l.a(f9, f17 - f18 / 2.0f, f15 - 4.0f * f2, f18), 3.0f * f2);
            Color color3 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue((Object)color3, (String)"");
            l2.a(color3, string2, f9 + 4.0f * f2, f17 + ((Number)function12.invoke((Object)Float.valueOf(f14))).floatValue() / 2.0f, f14);
        }
        this.a(l2, color2, string, f12 - f11, f17 + ((Number)function12.invoke((Object)Float.valueOf(f10))).floatValue() / 2.0f, f10, f2);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, c c2, float f2, Function1 function1, Function1 function12) {
        Texture texture = c2.c();
        if (texture != null) {
            l2.b(texture, a2.a(), a2.b(), a2.c(), a2.d());
            return;
        }
        this.a(l2, this.a(c2.b()), a2, 3.0f * f2);
        String string = c2.b();
        if (string == null) {
            string = "???";
        }
        String string2 = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"");
        String string3 = string2;
        float f3 = ((Number)function1.invoke((Object)Float.valueOf(a2.d() * 0.5f))).floatValue();
        if (l2.a(string3, f3) > a2.c() - 6.0f * f2) {
            f3 *= (a2.c() - 6.0f * f2) / l2.a(string3, f3);
        }
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        l2.a(color, string3, a2.a() + (a2.c() - l2.a(string3, f3)) / 2.0f, a2.b() + (a2.d() + ((Number)function12.invoke((Object)Float.valueOf(f3))).floatValue()) / 2.0f, f3);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, String string, boolean bl2, float f2, Function1 function1, Function1 function12) {
        float f3 = 6.0f * f2;
        if (bl2) {
            this.a(l2, n, this.a(a2, 3.0f * f2), f3 + 2.0f * f2);
        }
        this.a(l2, o, a2, f3);
        this.a(l2, bl2 ? A : z, new com.monmmo.client.z.l.a(a2.a() + 2.0f * f2, a2.b() + 2.0f * f2, a2.c() - 4.0f * f2, a2.d() - 4.0f * f2), f3 - 1.0f * f2);
        float f4 = ((Number)function1.invoke((Object)Float.valueOf(RangesKt.coerceAtMost((float)(a2.d() * 0.36f), (float)(15.0f * f2))))).floatValue();
        float f5 = a2.c() - 20.0f * f2;
        String string2 = l2.a(string, f5, f4);
        Color color = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        this.a(l2, color, string2, a2.a() + (a2.c() - l2.a(string2, f4)) / 2.0f, a2.b() + (a2.d() + ((Number)function12.invoke((Object)Float.valueOf(f4))).floatValue()) / 2.0f, f4, f2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void a(l l2, com.monmmo.client.z.l.a a2, b b2, float f2, Function1 fnC, Function1 fnD) {
        this.a(l2, bc.o, a2, 8.0f * f2);
        this.a(l2, bc.p, new com.monmmo.client.z.l.a(a2.a() + 2.0f * f2, a2.b() + 2.0f * f2, a2.c() - 4.0f * f2, a2.d() - 4.0f * f2), 7.0f * f2);
        float pad = Math.max(14.0f * f2, 8.0f);
        com.monmmo.client.z.l.a inner = new com.monmmo.client.z.l.a(a2.a() + pad, a2.b() + pad * 0.8f, a2.c() - 2.0f * pad, a2.d() - 1.6f * pad);
        c selMove = b2.o();
        c move = selMove != null ? selMove : b2.d();
        boolean dontLearn = b2.h() == b2.n();
        float curY = inner.e();
        float nameFs = ((Number)fnC.invoke((Object)Float.valueOf(Math.max(17.0f * f2, 11.0f)))).floatValue();
        float pillH = ((Number)fnD.invoke((Object)Float.valueOf(nameFs))).floatValue() + 9.0f * f2;
        float pillW = pillH * 2.6f;
        String title = dontLearn ? "Don't learn " + b2.d().a() : move.a();
        Color whiteCol = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue((Object)whiteCol, (String)"");
        this.a(l2, whiteCol, l2.a(title, inner.c() - (dontLearn ? 0.0f : pillW + 10.0f * f2), nameFs), inner.a(), curY, nameFs, f2);
        if (!dontLearn) {
            this.a(l2, new com.monmmo.client.z.l.a(inner.f() - pillW, curY - ((Number)fnD.invoke((Object)Float.valueOf(nameFs))).floatValue() / 2.0f - pillH / 2.0f, pillW, pillH), move, f2, fnC, fnD);
        }
        curY -= ((Number)fnD.invoke((Object)Float.valueOf(nameFs))).floatValue() + 12.0f * f2;
        float bodyFs = ((Number)fnC.invoke((Object)Float.valueOf(13.0f * f2))).floatValue();
        float bodyLh = l2.a(bodyFs);
        if (dontLearn) {
            String msg = b2.a() + " keeps the four moves it knows and doesn't learn " + b2.d().a() + ". You'll be asked to confirm.";
            for (Object lineObj : dj.a.a(l2, msg, inner.c(), RangesKt.coerceAtLeast((int)((int)((curY - inner.b()) / bodyLh)), (int)1), bodyFs)) {
                this.a(l2, bc.h, (String)lineObj, inner.a(), curY, bodyFs, f2);
                curY -= bodyLh;
            }
            return;
        }
        Pair[] pairs = new Pair[5];
        String cat = move.d();
        pairs[0] = TuplesKt.to((Object)"Category", (Object)(cat != null ? cat : "---"));
        pairs[1] = TuplesKt.to((Object)"PP", (Object)move.n());
        pairs[2] = TuplesKt.to((Object)"Power", (Object)move.l());
        pairs[3] = TuplesKt.to((Object)"Accuracy", (Object)move.m());
        String prio = move.i();
        pairs[4] = (prio != null && !Intrinsics.areEqual((Object)prio, (Object)"Normal")) ? TuplesKt.to((Object)"Priority", (Object)prio) : null;
        List statPairs = CollectionsKt.listOfNotNull((Object[])pairs);
        int cols = inner.c() >= 260.0f ? 2 : 1;
        float colW = inner.c() / (float)cols;
        float labelW = l2.a("Accuracy  ", bodyFs);
        int idx = 0;
        for (Object pairObj : statPairs) {
            int n = idx++;
            Pair p = (Pair)pairObj;
            String kStr = (String)p.component1();
            String vStr = (String)p.component2();
            float colX = inner.a() + (float)(n % cols) * colW;
            l2.a(bc.i, kStr, colX, curY, bodyFs);
            Color w2 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue((Object)w2, (String)"");
            bc.a.a(l2, w2, vStr, colX + labelW, curY, bodyFs, f2);
            if (n % cols != cols - 1 && n != CollectionsKt.getLastIndex((List)statPairs)) continue;
            curY -= bodyLh;
        }
        l2.b(bc.q, inner.a(), curY -= 4.0f * f2, inner.c(), Math.max(1.5f * f2, 1.0f));
        curY -= 8.0f * f2;
        float boxH = ((Number)fnD.invoke((Object)Float.valueOf(bodyFs))).floatValue() * 2.0f + Math.max(20.0f * f2, 12.0f);
        float cmpH = selMove != null ? ((Number)fnD.invoke((Object)Float.valueOf(bodyFs))).floatValue() + bodyLh * 2.0f + boxH + 12.0f * f2 : 0.0f;
        float descMinY = inner.b() + cmpH;
        float descFs = ((Number)fnC.invoke((Object)Float.valueOf(12.5f * f2))).floatValue();
        float descLh = l2.a(descFs);
        List notes = new ArrayList();
        if (move.j() != null) {
            notes.add(move.j());
        }
        if (move.k()) {
            notes.add("An HM move: it can't be forgotten here.");
        }
        int noteIdx = 0;
        for (Object noteObj : notes) {
            int nIdx = noteIdx++;
            String noteStr = (String)noteObj;
            int maxLines = (int)((curY - descMinY) / descLh);
            if (maxLines <= 0) break;
            for (Object lineObj : dj.a.a(l2, noteStr, inner.c(), maxLines, descFs)) {
                l2.a(move.k() && nIdx == CollectionsKt.getLastIndex((List)notes) ? bc.g : bc.k, (String)lineObj, inner.a(), curY, descFs);
                curY -= descLh;
            }
            curY -= descLh * 0.4f;
        }
        if (selMove == null) {
            if (b2.h() == 0 && !b2.f()) {
                String promptTxt = b2.m() ? "Z: choose a move to forget" : "Tap Make room to choose a move to forget";
                l2.a(bc.i, l2.a(promptTxt, inner.c(), descFs), inner.a(), inner.b() + ((Number)fnD.invoke((Object)Float.valueOf(descFs))).floatValue() + 2.0f * f2, descFs);
            }
            return;
        }
        float cmpY = inner.b() + cmpH;
        l2.b(bc.q, inner.a(), cmpY + 2.0f * f2, inner.c(), Math.max(1.5f * f2, 1.0f));
        this.a(l2, bc.f, l2.a(b2.d().a() + " vs " + selMove.a(), inner.c(), bodyFs), inner.a(), cmpY -= 8.0f * f2, bodyFs, f2);
        l2.a(bc.h, l2.a(bc.a(b2.d()) + "  vs  " + bc.a(selMove), inner.c(), bodyFs), inner.a(), cmpY -= bodyLh, bodyFs);
        cmpY -= bodyLh + 4.0f * f2;
        Integer powNew = b2.d().e();
        Integer powOld = selMove.e();
        Integer accNew = b2.d().f();
        Integer accOld = selMove.f();
        Pair[] cmpArr = new Pair[3];
        cmpArr[0] = TuplesKt.to((Object)"Power", (Object)this.a(powNew != null && powNew.intValue() > 1 ? powNew : null, powOld != null && powOld.intValue() > 1 ? powOld : null));
        cmpArr[1] = TuplesKt.to((Object)"Accuracy", (Object)this.a(accNew != null && accNew.intValue() > 0 ? accNew : null, accOld != null && accOld.intValue() > 0 ? accOld : null));
        cmpArr[2] = TuplesKt.to((Object)"PP", (Object)this.a(b2.d().h(), selMove.h()));
        List cmpList = CollectionsKt.listOf((Object[])cmpArr);
        float gap = 6.0f * f2;
        float boxW = (inner.c() - 2.0f * gap) / 3.0f;
        float boxFs = Math.min(bodyFs, ((Number)fnC.invoke((Object)Float.valueOf(boxW / 6.0f))).floatValue());
        int cIdx = 0;
        for (Object cmpObj : cmpList) {
            int ci = cIdx++;
            Pair p = (Pair)cmpObj;
            String lbl = (String)p.component1();
            Integer diff = (Integer)p.component2();
            float bx = inner.a() + (float)ci * (boxW + gap);
            Color pillCol = diff == null ? bc.E : (diff.intValue() > 0 ? bc.F : (diff.intValue() < 0 ? bc.G : bc.E));
            this.a(l2, pillCol, new com.monmmo.client.z.l.a(bx, cmpY - boxH, boxW, boxH), 4.0f * f2);
            float lblY = cmpY - Math.max(6.0f * f2, 4.0f);
            String shortLbl = l2.a(lbl, boxFs) > boxW - 12.0f * f2 && Intrinsics.areEqual((Object)lbl, (Object)"Accuracy") ? "Acc." : lbl;
            l2.a(bc.j, l2.a(shortLbl, boxW - 10.0f * f2, boxFs), bx + 6.0f * f2, lblY, boxFs);
            String diffTxt = diff == null ? "---" : (diff.intValue() > 0 ? "+" + diff : String.valueOf(diff));
            Color w3 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue((Object)w3, (String)"");
            this.a(l2, w3, diffTxt, bx + 6.0f * f2, lblY - ((Number)fnD.invoke((Object)Float.valueOf(boxFs))).floatValue() - Math.max(7.0f * f2, 4.0f), boxFs, f2);
        }
    }

    private final Integer a(Integer n2, Integer n3) {
        return n2 == null || n3 == null ? null : Integer.valueOf(n2 - n3);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, String string, Color color, float f2, Function1 function1, Function1 function12, float f3) {
        this.a(l2, J, a2, 5.0f * f2);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + 2.0f * f2, a2.b() + 2.0f * f2, a2.c() - 4.0f * f2, a2.d() - 4.0f * f2);
        if (f3 >= 1.0f) {
            this.a(l2, color, a3, 4.0f * f2);
        } else {
            this.a(l2, N, a3, 4.0f * f2);
            if (a3.c() * f3 > 0.5f) {
                l2.a(color, a3.a(), a3.b(), a3.c() * f3, a3.d(), Math.min(4.0f * f2, a3.c() * f3 * 0.5f));
            }
        }
        float f4 = ((Number)function1.invoke((Object)Float.valueOf(RangesKt.coerceAtMost((float)(a2.d() * 0.34f), (float)(14.0f * f2))))).floatValue();
        float f5 = a2.c() - 12.0f * f2;
        if (l2.a(string, f4) > f5) {
            f4 *= f5 / l2.a(string, f4);
        }
        Color color2 = Color.WHITE;
        Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
        this.a(l2, color2, string, a2.a() + (a2.c() - l2.a(string, f4)) / 2.0f, a2.b() + (a2.d() + ((Number)function12.invoke((Object)Float.valueOf(f4))).floatValue()) / 2.0f, f4, f2);
    }

    static /* synthetic */ void a(bc bc2, l l2, com.monmmo.client.z.l.a a2, String string, Color color, float f2, Function1 function1, Function1 function12, float f3, int n2, Object object) {
        if ((n2 & 0x80) != 0) {
            f3 = 1.0f;
        }
        bc2.a(l2, a2, string, color, f2, function1, function12, f3);
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2) {
        return new com.monmmo.client.z.l.a(a2.a() - f2, a2.b() - f2, a2.c() + 2.0f * f2, a2.d() + 2.0f * f2);
    }

    private final void a(l l2, Color color, com.monmmo.client.z.l.a a2, float f2) {
        float f3 = RangesKt.coerceAtLeast((float)RangesKt.coerceAtMost((float)f2, (float)(Math.min(a2.c(), a2.d()) / 2.0f)), (float)0.0f);
        l2.a(color, a2.a(), a2.b(), a2.c(), a2.d(), f3);
    }

    private final void a(l l2, Color color, String string, float f2, float f3, float f4, float f5) {
        float f6 = RangesKt.coerceAtLeast((float)(1.5f * f5), (float)1.0f);
        l2.a(l, string, f2 + f6, f3 - f6, f4);
        l2.a(color, string, f2, f3, f4);
    }

    public final Color a(String string) {
        Color color;
        String string2;
        String string3 = string;
        if (string3 != null) {
            String string4 = string3.toLowerCase(Locale.ROOT);
            string2 = string4;
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"");
        } else {
            string2 = null;
        }
        if ((color = (Color)b.get(string2)) == null) {
            color = new Color(0.45f, 0.45f, 0.5f, 1.0f);
        }
        return color;
    }

    private static final boolean a(com.monmmo.client.z.l.a a2, float f2, float f3) {
        return f2 >= a2.a() && f2 <= a2.f() && f3 >= a2.b() && f3 <= a2.e();
    }

    private static final float c(float f2, float f3) {
        return Math.max(f3, 9.0f) / f2;
    }

    private static final float d(float f2, float f3) {
        return f2 * f3;
    }

    private static final void a(l l2, float f2, float f3, float f4, com.monmmo.client.z.l.a a2, String string) {
        l2.a(i, string, a2.a() + 2.0f * f2, a2.b() + (a2.d() + bc.d(f4, f3)) / 2.0f, f3);
    }

    private static final String a(c c2) {
        String string;
        Object[] objectArray;
        Object[] objectArray2 = objectArray = new String[2];
        int n2 = 0;
        String string2 = c2.b();
        if (string2 != null) {
            String string3 = string2;
            if (((CharSequence)string3).length() > 0) {
                char c3 = string3.charAt(0);
                StringBuilder stringBuilder = new StringBuilder();
                int n3 = n2;
                Object[] objectArray3 = objectArray2;
                int n4 = 0;
                CharSequence charSequence = CharsKt.titlecase((char)c3);
                objectArray2 = objectArray3;
                n2 = n3;
                StringBuilder stringBuilder2 = stringBuilder.append((Object)charSequence);
                String string4 = string3;
                n4 = 1;
                String string5 = string4.substring(n4);
                Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"");
                string = stringBuilder2.append(string5).toString();
            } else {
                string = string3;
            }
        } else {
            string = null;
        }
        objectArray2[n2] = string;
        objectArray[1] = c2.d();
        return CollectionsKt.joinToString$default((Iterable)CollectionsKt.listOfNotNull((Object[])objectArray), (CharSequence)" / ", null, null, (int)0, null, null, (int)62, null);
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"normal", (Object)new Color(0.62f, 0.62f, 0.52f, 1.0f)), TuplesKt.to((Object)"fire", (Object)new Color(0.9f, 0.45f, 0.2f, 1.0f)), TuplesKt.to((Object)"water", (Object)new Color(0.3f, 0.52f, 0.9f, 1.0f)), TuplesKt.to((Object)"grass", (Object)new Color(0.36f, 0.72f, 0.32f, 1.0f)), TuplesKt.to((Object)"electric", (Object)new Color(0.92f, 0.76f, 0.18f, 1.0f)), TuplesKt.to((Object)"ice", (Object)new Color(0.45f, 0.78f, 0.82f, 1.0f)), TuplesKt.to((Object)"fighting", (Object)new Color(0.72f, 0.24f, 0.2f, 1.0f)), TuplesKt.to((Object)"poison", (Object)new Color(0.6f, 0.3f, 0.62f, 1.0f)), TuplesKt.to((Object)"ground", (Object)new Color(0.8f, 0.66f, 0.36f, 1.0f)), TuplesKt.to((Object)"flying", (Object)new Color(0.58f, 0.55f, 0.88f, 1.0f)), TuplesKt.to((Object)"psychic", (Object)new Color(0.92f, 0.36f, 0.52f, 1.0f)), TuplesKt.to((Object)"bug", (Object)new Color(0.62f, 0.7f, 0.18f, 1.0f)), TuplesKt.to((Object)"rock", (Object)new Color(0.7f, 0.62f, 0.3f, 1.0f)), TuplesKt.to((Object)"ghost", (Object)new Color(0.42f, 0.36f, 0.6f, 1.0f)), TuplesKt.to((Object)"dragon", (Object)new Color(0.42f, 0.28f, 0.9f, 1.0f)), TuplesKt.to((Object)"dark", (Object)new Color(0.42f, 0.34f, 0.28f, 1.0f)), TuplesKt.to((Object)"steel", (Object)new Color(0.66f, 0.66f, 0.74f, 1.0f)), TuplesKt.to((Object)"fairy", (Object)new Color(0.86f, 0.52f, 0.7f, 1.0f))};
        b = MapsKt.mapOf((Pair[])pairArray);
        c = new Color(0.0f, 0.0f, 0.0f, 0.45f);
        d = new Color(0.082f, 0.098f, 0.180f, 0.95f);
        e = new Color(0.055f, 0.067f, 0.133f, 0.94f);
        f = new Color(0.741f, 0.604f, 1.0f, 1.0f);
        g = new Color(0.95f, 0.92f, 1.0f, 1.0f);
        h = new Color(0.84f, 0.87f, 0.94f, 1.0f);
        i = new Color(0.60f, 0.66f, 0.78f, 1.0f);
        j = new Color(0.92f, 0.95f, 0.99f, 1.0f);
        k = new Color(0.94f, 0.96f, 0.99f, 1.0f);
        l = new Color(0.0f, 0.0f, 0.0f, 0.75f);
        m = new Color(1.0f, 1.0f, 1.0f, 0.05f);
        n = new Color(0.741f, 0.604f, 1.0f, 1.0f);
        o = new Color(0.051f, 0.063f, 0.125f, 1.0f);
        p = new Color(0.15f, 0.17f, 0.30f, 1.0f);
        q = new Color(1.0f, 1.0f, 1.0f, 0.12f);
        r = new Color(0.16f, 0.19f, 0.35f, 1.0f);
        s = new Color(0.24f, 0.27f, 0.48f, 1.0f);
        t = new Color(0.14f, 0.45f, 0.36f, 1.0f);
        u = new Color(0.22f, 0.60f, 0.48f, 1.0f);
        v = new Color(0.22f, 0.24f, 0.36f, 1.0f);
        w = new Color(0.32f, 0.35f, 0.50f, 1.0f);
        x = new Color(0.741f, 0.604f, 1.0f, 1.0f);
        y = new Color(0.45f, 0.22f, 0.32f, 1.0f);
        z = new Color(0.34f, 0.16f, 0.24f, 1.0f);
        A = new Color(0.52f, 0.25f, 0.36f, 1.0f);
        B = new Color(1.0f, 1.0f, 1.0f, 0.07f);
        C = new Color(0.0f, 0.0f, 0.0f, 0.25f);
        D = new Color(0.84f, 0.87f, 0.94f, 1.0f);
        E = new Color(0.18f, 0.21f, 0.34f, 1.0f);
        F = new Color(0.16f, 0.44f, 0.34f, 1.0f);
        G = new Color(0.48f, 0.20f, 0.28f, 1.0f);
        H = new Color(0.0f, 0.0f, 0.0f, 0.55f);
        I = new Color(0.11f, 0.14f, 0.26f, 1.0f);
        J = new Color(0.04f, 0.05f, 0.11f, 1.0f);
        K = new Color(0.24f, 0.22f, 0.42f, 1.0f);
        L = new Color(0.34f, 0.31f, 0.58f, 1.0f);
        M = new Color(0.62f, 0.48f, 0.92f, 1.0f);
        N = new Color(0.20f, 0.19f, 0.34f, 1.0f);
    }

    public static final class a {
        private final float a;
        private final com.monmmo.client.z.l.a b;
        private final com.monmmo.client.z.l.a c;
        private final com.monmmo.client.z.l.a d;
        private final com.monmmo.client.z.l.a e;
        private final com.monmmo.client.z.l.a f;
        private final com.monmmo.client.z.l.a g;
        private final List h;
        private final com.monmmo.client.z.l.a i;
        private final com.monmmo.client.z.l.a j;
        private final com.monmmo.client.z.l.a k;
        private final com.monmmo.client.z.l.a l;
        private final com.monmmo.client.z.l.a m;
        private final com.monmmo.client.z.l.a n;
        private final com.monmmo.client.z.l.a o;
        private final boolean p;

        public a(float f2, com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, com.monmmo.client.z.l.a a4, com.monmmo.client.z.l.a a5, com.monmmo.client.z.l.a a6, com.monmmo.client.z.l.a a7, List list, com.monmmo.client.z.l.a a8, com.monmmo.client.z.l.a a9, com.monmmo.client.z.l.a a10, com.monmmo.client.z.l.a a11, com.monmmo.client.z.l.a a12, com.monmmo.client.z.l.a a13, com.monmmo.client.z.l.a a14, boolean bl2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            Intrinsics.checkNotNullParameter((Object)a3, (String)"");
            Intrinsics.checkNotNullParameter((Object)a4, (String)"");
            Intrinsics.checkNotNullParameter((Object)a5, (String)"");
            Intrinsics.checkNotNullParameter((Object)a6, (String)"");
            Intrinsics.checkNotNullParameter((Object)a7, (String)"");
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            Intrinsics.checkNotNullParameter((Object)a8, (String)"");
            Intrinsics.checkNotNullParameter((Object)a9, (String)"");
            Intrinsics.checkNotNullParameter((Object)a10, (String)"");
            Intrinsics.checkNotNullParameter((Object)a11, (String)"");
            Intrinsics.checkNotNullParameter((Object)a12, (String)"");
            Intrinsics.checkNotNullParameter((Object)a13, (String)"");
            Intrinsics.checkNotNullParameter((Object)a14, (String)"");
            this.a = f2;
            this.b = a2;
            this.c = a3;
            this.d = a4;
            this.e = a5;
            this.f = a6;
            this.g = a7;
            this.h = list;
            this.i = a8;
            this.j = a9;
            this.k = a10;
            this.l = a11;
            this.m = a12;
            this.n = a13;
            this.o = a14;
            this.p = bl2;
        }

        public final float a() {
            return this.a;
        }

        public final com.monmmo.client.z.l.a b() {
            return this.b;
        }

        public final com.monmmo.client.z.l.a c() {
            return this.c;
        }

        public final com.monmmo.client.z.l.a d() {
            return this.d;
        }

        public final com.monmmo.client.z.l.a e() {
            return this.e;
        }

        public final com.monmmo.client.z.l.a f() {
            return this.f;
        }

        public final com.monmmo.client.z.l.a g() {
            return this.g;
        }

        public final List h() {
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

        public final com.monmmo.client.z.l.a l() {
            return this.l;
        }

        public final com.monmmo.client.z.l.a m() {
            return this.m;
        }

        public final com.monmmo.client.z.l.a n() {
            return this.n;
        }

        public final com.monmmo.client.z.l.a o() {
            return this.o;
        }
    }

    public static final class b {
        private final String a;
        private final Integer b;
        private final Texture c;
        private final c d;
        private final List e;
        private final boolean f;
        private final bb.e g;
        private final int h;
        private final int i;
        private final boolean j;
        private final float k;
        private final String l;
        private final boolean m;

        public b(String string, Integer n2, Texture texture, c c2, List list, boolean bl2, bb.e e2, int n3, int n4, boolean bl3, float f2, String string2, boolean bl4) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)c2, (String)"");
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            Intrinsics.checkNotNullParameter((Object)((Object)e2), (String)"");
            this.a = string;
            this.b = n2;
            this.c = texture;
            this.d = c2;
            this.e = list;
            this.f = bl2;
            this.g = e2;
            this.h = n3;
            this.i = n4;
            this.j = bl3;
            this.k = f2;
            this.l = string2;
            this.m = bl4;
        }

        public final String a() {
            return this.a;
        }

        public final Integer b() {
            return this.b;
        }

        public final Texture c() {
            return this.c;
        }

        public final c d() {
            return this.d;
        }

        public final List e() {
            return this.e;
        }

        public final boolean f() {
            return this.f;
        }

        public final bb.e g() {
            return this.g;
        }

        public final int h() {
            return this.h;
        }

        public final int i() {
            return this.i;
        }

        public final boolean j() {
            return this.j;
        }

        public final float k() {
            return this.k;
        }

        public final String l() {
            return this.l;
        }

        public final boolean m() {
            return this.m;
        }

        public final int n() {
            return this.e.size() + 1;
        }

        public final c o() {
            return (c)CollectionsKt.getOrNull((List)this.e, (int)(this.h - 1));
        }
    }

    public static final class c {
        private final String a;
        private final String b;
        private final Texture c;
        private final String d;
        private final Integer e;
        private final Integer f;
        private final Integer g;
        private final Integer h;
        private final String i;
        private final String j;
        private final boolean k;

        public c(String string, String string2, Texture texture, String string3, Integer n2, Integer n3, Integer n4, Integer n5, String string4, String string5, boolean bl2) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            this.a = string;
            this.b = string2;
            this.c = texture;
            this.d = string3;
            this.e = n2;
            this.f = n3;
            this.g = n4;
            this.h = n5;
            this.i = string4;
            this.j = string5;
            this.k = bl2;
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final Texture c() {
            return this.c;
        }

        public final String d() {
            return this.d;
        }

        public final Integer e() {
            return this.e;
        }

        public final Integer f() {
            return this.f;
        }

        public final Integer g() {
            return this.g;
        }

        public final Integer h() {
            return this.h;
        }

        public final String i() {
            return this.i;
        }

        public final String j() {
            return this.j;
        }

        public final boolean k() {
            return this.k;
        }

        public final String l() {
            Integer n2 = this.e;
            if (n2 != null && n2.intValue() > 1) {
                return String.valueOf(n2);
            }
            return "---";
        }

        public final String m() {
            Integer n2 = this.f;
            if (n2 != null && n2.intValue() > 0) {
                return String.valueOf(n2);
            }
            return "---";
        }

        public final String n() {
            return this.g != null && this.h != null ? this.g + "/" + this.h : (this.h != null ? String.valueOf(this.h) : (this.g != null ? String.valueOf(this.g) : "---"));
        }
    }
}

