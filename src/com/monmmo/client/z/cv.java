/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.InputAdapter
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.Pixmap
 *  com.badlogic.gdx.graphics.Pixmap$Blending
 *  com.badlogic.gdx.graphics.Pixmap$Format
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.Texture$TextureFilter
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.g2d.TextureRegion
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  kotlin.Triple
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.monmmo.client.ab.jc;
import com.monmmo.client.ab.jd;
import com.monmmo.client.ab.jx;
import com.monmmo.client.z.cu;
import com.monmmo.client.z.cy;
import com.monmmo.client.z.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class cv {
    public static final b a = new b(null);
    private final jx b;
    private final jc c;
    private final Function0 d;
    private final Function1 e;
    private final Function1 f;
    private final Function1 g;
    private final Function1 h;
    private final Function1 i;
    private final Function0 j;
    private final List k;
    private boolean l;
    private TextureRegion m;
    private int n;
    private boolean o;
    private boolean p;
    private String q;
    private l r;
    private BitmapFont s;
    private boolean t;
    private String u;
    private String v;
    private final InputAdapter w;
    private static final Color x = new Color(0.0f, 0.0f, 0.0f, 0.65f);
    private static final Color y = Color.valueOf((String)"0e1224");
    private static final Color z = Color.valueOf((String)"181d38");
    private static final Color A = Color.valueOf((String)"22284a");
    private static final Color B = Color.valueOf((String)"13172d");
    private static final Color C = Color.valueOf((String)"161b34");
    private static final Color D = Color.valueOf((String)"616991");
    private static final Color E = Color.valueOf((String)"f3f6fc");
    private static final Color F = Color.valueOf((String)"9aa6c4");
    private static final Color G = Color.valueOf((String)"bd9aff");
    private static final Color H = Color.valueOf((String)"fde68a");
    private static final Color I = Color.valueOf((String)"47366f");
    private static final Color J = Color.valueOf((String)"461e31");
    private static final Color K = Color.valueOf((String)"f98093");
    private static final Color L = Color.valueOf((String)"2d2552");
    private static final Color M = Color.valueOf((String)"1f4f42");

    public cv(jx jx2, jc jc2, Function0 function0, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, Function0 function02) {
        Intrinsics.checkNotNullParameter((Object)jx2, (String)"");
        Intrinsics.checkNotNullParameter((Object)jc2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        Intrinsics.checkNotNullParameter((Object)function12, (String)"");
        Intrinsics.checkNotNullParameter((Object)function13, (String)"");
        Intrinsics.checkNotNullParameter((Object)function15, (String)"");
        Intrinsics.checkNotNullParameter((Object)function02, (String)"");
        this.b = jx2;
        this.c = jc2;
        this.d = function0;
        this.e = function1;
        this.f = function12;
        this.g = function13;
        this.h = function14;
        this.i = function15;
        this.j = function02;
        this.k = new ArrayList();
        this.q = "0";
        this.v = "";
        this.w = new InputAdapter(){

            public boolean keyDown(int n2) {
                if (!b.k()) {
                    return false;
                }
                switch (n2) {
                    case 111: {
                        b.r();
                        break;
                    }
                    case 61: {
                        o = false;
                        p = true;
                        if (!(!((Collection)k).isEmpty())) break;
                        n = (n + 1) % k.size();
                        break;
                    }
                    case 19: 
                    case 21: {
                        o = false;
                        p = true;
                        if (!(!((Collection)k).isEmpty())) break;
                        n = (n - 1 + k.size()) % k.size();
                        break;
                    }
                    case 20: 
                    case 22: {
                        o = false;
                        p = true;
                        if (!(!((Collection)k).isEmpty())) break;
                        n = (n + 1) % k.size();
                        break;
                    }
                    case 54: {
                        if (o || !p) break;
                        a a2 = (a)CollectionsKt.getOrNull((List)k, (int)n);
                        if (a2 != null && a2.b()) {
                            Function0 cb = a2.c();
                            if (cb != null) cb.invoke();
                        }
                        break;
                    }
                    case 52: {
                        b.r();
                        break;
                    }
                    case 66: 
                    case 160: {
                        if (o) {
                            cv.this.c();
                            break;
                        }
                        a a5 = (a)CollectionsKt.getOrNull((List)k, (int)n);
                        if (a5 != null && a5.b()) {
                            Function0 cb = a5.c();
                            if (cb != null) cb.invoke();
                        }
                        break;
                    }
                    case 67: {
                        if (!o || !b.l()) break;
                        q = StringsKt.dropLast((String)q, (int)1);
                    }
                }
                return true;
            }

            public boolean keyTyped(char c2) {
                if (!b.k()) {
                    return false;
                }
                if (o && b.l()) {
                    boolean bl2 = '0' <= c2 ? c2 < ':' : false;
                    if (bl2 && q.length() < 10) {
                        String trimmed = StringsKt.trimStart((String)(q + c2), (char[])new char[]{'0'});
                        cv.this.q = trimmed.length() == 0 ? "0" : trimmed;
                    }
                }
                return true;
            }

            public boolean keyUp(int n2) {
                return b.k();
            }

            public boolean touchDown(int n2, int n3, int n4, int n5) {
                block6: {
                    int n6 = -1;
                    block5: {
                        int n7;
                        if (!b.k()) {
                            return false;
                        }
                        if (n5 != 0) break block6;
                        List list = k;
                        boolean bl2 = false;
                        int n8 = 0;
                        for (Object e2 : list) {
                            a a2 = (a)e2;
                            boolean bl3 = false;
                            if (a2.a().a(n2, cy.a.d() - (float)n3)) {
                                n6 = n7 = n8;
                                break block5;
                            }
                            ++n8;
                        }
                        n7 = n6 = -1;
                    }
                    if (n6 >= 0) {
                        n = n6;
                        p = true;
                        Object e3 = k.get(n6);
                        a a3 = (a)e3;
                        if (a3.b()) {
                            Function0 cb = a3.c();
                            if (cb != null) cb.invoke();
                        }
                    }
                }
                return true;
            }

            public boolean touchUp(int n2, int n3, int n4, int n5) {
                return b.k();
            }

            public boolean touchDragged(int n2, int n3, int n4) {
                return b.k();
            }

            public boolean scrolled(float f2, float f3) {
                return b.k();
            }
        };
    }

    public final InputAdapter a() {
        return this.w;
    }

    private final boolean c() {
        Integer n2 = StringsKt.toIntOrNull((String)this.q);
        if (n2 == null || !this.b.a((int)n2, ((Number)this.d.invoke()).intValue())) {
            this.v = "Enter an amount from 0 to " + this.d.invoke() + ".";
            return false;
        }
        this.o = false;
        this.v = "";
        return true;
    }

    private final void a(int n2) {
        this.q = String.valueOf(n2);
        this.o = false;
        this.c();
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, OrthographicCamera orthographicCamera) {
        CharSequence charSequence;
        String string;
        int n2;
        CharSequence charSequence2;
        Object object;
        Color color;
        boolean bl2;
        TextureRegion textureRegion;
        l l2;
        BitmapFont bitmapFont;
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        if (!this.b.k()) {
            this.t = false;
            this.k.clear();
            return;
        }
        if (!this.t || !Intrinsics.areEqual((Object)this.u, (Object)this.b.b())) {
            this.n = 0;
            this.p = false;
            this.o = false;
            this.q = String.valueOf(this.b.g());
            this.v = "";
            this.l = false;
            this.u = this.b.b();
        }
        this.t = true;
        l2 = this.r;
        if (l2 == null) {
            BitmapFont bf = cu.a.a();
            this.s = bf;
            l newL = new l(bf);
            this.r = newL;
            l2 = newL;
        }
        if ((textureRegion = this.m) == null) {
            TextureRegion tr = this.d();
            this.m = tr;
            textureRegion = tr;
        }
        final l fl2 = l2;
        final TextureRegion textureRegion2 = textureRegion;
        this.k.clear();
        float f2 = orthographicCamera.viewportWidth;
        float f3 = orthographicCamera.viewportHeight;
        l2.b(x, 0.0f, 0.0f, f2, f3);
        jx.b b2 = this.b.a();
        if (b2 != null) {
            float f4 = RangesKt.coerceAtMost((float)(f2 - 32.0f), (float)520.0f);
            float f5 = 220.0f;
            float f6 = (f2 - f4) / 2.0f;
            float f7 = (f3 - f5) / 2.0f;
            Color color2 = D;
            Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
            Color color3 = y;
            Intrinsics.checkNotNullExpressionValue((Object)color3, (String)"");
            l2.a(color3, color2, f6, f7, f4, f5, 12.0f, 1.3f);
            Color color4 = z;
            Intrinsics.checkNotNullExpressionValue((Object)color4, (String)"");
            l2.a(color4, f6 + 2.0f, f7 + f5 - 60.0f, f4 - 4.0f, 58.0f, 10.0f);
            Color color5 = G;
            Intrinsics.checkNotNullExpressionValue((Object)color5, (String)"");
            l2.a(color5, f6 + 10.0f, f7 + f5 - 60.0f - 2.0f, f4 - 20.0f, 2.0f, 1.0f);
            cv.a(l2, "Trade", f6 + (float)20, cv.a(l2, f7 + f5 - 60.0f, 60.0f, 0.6875f), f4 - (float)40, null, 0.6875f, 32, null);
            cv.a(this, l2, "Decline", f6 + (float)20, f7 + (float)16, 130.0f, 0.0f, false, null, 0.0f, () -> cv.h(this), 960, null);
            cv.a(this, l2, "Accept", f6 + f4 - (float)150, f7 + (float)16, 130.0f, 0.0f, false, (c)c.class.getEnumConstants()[1], 0.0f, () -> cv.i(this), 704, null);
            cv.b(l2, b2.b() + " wants to trade with you", f6 + f4 / (float)2, f7 + f5 - 60.0f - (float)34, f4 - (float)40, null, 0.0f, 96, null);
            float f8 = f6 + f4 / (float)2;
            float f9 = f7 + f5 - 60.0f - (float)66;
            float f10 = f4 - (float)40;
            Color color6 = F;
            Intrinsics.checkNotNullExpressionValue((Object)color6, (String)"");
            cv.b(l2, "Review Pok\u00e9mon and money before confirming.", f8, f9, f10, color6, 0.4375f);
            String string2 = (int)RangesKt.coerceAtLeast((float)(15.0f - b2.c()), (float)0.0f) + " seconds remaining";
            float f11 = f6 + f4 / (float)2;
            float f12 = f7 + (float)70;
            float f13 = f4 - (float)40;
            Color color7 = F;
            Intrinsics.checkNotNullExpressionValue((Object)color7, (String)"");
            cv.b(l2, string2, f11, f12, f13, color7, 0.4375f);
            l2.a(shapeRenderer, spriteBatch, orthographicCamera);
            return;
        }
        float f14 = RangesKt.coerceAtMost((float)(f2 - 32.0f), (float)1120.0f);
        float f15 = 24.0f;
        float f16 = f14 * 0.31f;
        float f17 = 20.0f;
        float f18 = 18.0f;
        float f19 = 264.0f;
        float f20 = (float)2 * f17 + 10.0f;
        float f21 = Math.min(96.0f, Math.min((f16 - (float)2 * f18) / (float)3, (f3 - 24.0f - f19 - f20) / (float)2));
        float f22 = f19 + (float)2 * f21 + f20;
        float f23 = (f2 - f14) / 2.0f;
        float f24 = (f3 - f22) / 2.0f;
        Color color8 = D;
        Intrinsics.checkNotNullExpressionValue((Object)color8, (String)"");
        Color color9 = y;
        Intrinsics.checkNotNullExpressionValue((Object)color9, (String)"");
        l2.a(color9, color8, f23, f24, f14, f22, 12.0f, 1.3f);
        Color color10 = z;
        Intrinsics.checkNotNullExpressionValue((Object)color10, (String)"");
        l2.a(color10, f23 + 2.0f, f24 + f22 - 60.0f, f14 - 4.0f, 58.0f, 10.0f);
        Color color11 = G;
        Intrinsics.checkNotNullExpressionValue((Object)color11, (String)"");
        l2.a(color11, f23 + 10.0f, f24 + f22 - 60.0f - 2.0f, f14 - 20.0f, 2.0f, 1.0f);
        float f25 = f23 + f15;
        float f26 = f23 + f14 - f15 - f16;
        float f27 = f25 + f16 / (float)2;
        float f28 = f26 + f16 / (float)2;
        float f29 = f25 + f16 + (float)20;
        float f30 = f26 - (float)20;
        float f31 = (f29 + f30) / (float)2;
        float f32 = f30 - f29;
        int n3 = 1 - this.b.c();
        Iterable iterable = this.c.b(2).values();
        boolean bl5 = false;
        List list = CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator(){

            public final int compare(Object object, Object object2) {
                jd jd2 = (jd)object;
                boolean bl2 = false;
                Comparable comparable = Integer.valueOf(jd2.c());
                jd2 = (jd)object2;
                Comparable comparable2 = comparable;
                bl2 = false;
                return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)Integer.valueOf(jd2.c()));
            }
        });
        Collection collection = this.b.f().values();
        Intrinsics.checkNotNullExpressionValue(collection, (String)"");
        Iterable iterable2 = collection;
        boolean bl6 = false;
        iterable = CollectionsKt.sortedWith((Iterable)iterable2, (Comparator)new Comparator(){

            public final int compare(Object object, Object object2) {
                jd jd2 = (jd)object;
                boolean bl2 = false;
                Comparable comparable = Integer.valueOf(jd2.c());
                jd2 = (jd)object2;
                Comparable comparable2 = comparable;
                bl2 = false;
                return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)Integer.valueOf(jd2.c()));
            }
        });
        iterable2 = this.c.b();
        float f33 = f24 + f22 - 60.0f;
        float f34 = f33 - (float)22;
        float f35 = f34 - (float)16 - 36.0f;
        float f36 = f35 - (float)24;
        float f37 = f36 - (float)26;
        float f38 = f24 + (float)20;
        float f39 = Math.min(f21 * 0.8f, (f32 - 28.0f) / (float)3);
        float f40 = (float)Gdx.input.getX() * f2 / (float)Gdx.graphics.getWidth();
        float f41 = (float)(Gdx.graphics.getHeight() - Gdx.input.getY()) * f3 / (float)Gdx.graphics.getHeight();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        float f42 = cv.a(l2, f33, 60.0f, 0.6875f);
        cv.a(this, l2, "X", f23 + f14 - f15 - (float)40, f33 + 10.0f, 40.0f, 40.0f, false, (c)c.class.getEnumConstants()[2], 0.6875f, () -> cv.j(this), 128, null);
        float f43 = f16 - (float)100;
        float f44 = Math.min(l2.a((String)this.j.invoke(), 0.6875f), f43);
        boolean bl7 = bl2 = f27 - f44 / (float)2 > f23 + f15 + l2.a("Trade", 0.6875f) + (float)16;
        if (bl2) {
            cv.a(l2, "Trade", f23 + f15, f42, 120.0f, null, 0.6875f, 32, null);
        }
        cv.b(l2, (String)this.j.invoke(), f27, f42, f43, null, 0.6875f, 32, null);
        String string3 = this.b.b();
        if (string3 == null) {
            string3 = "";
        }
        cv.b(l2, string3, f28, f42, f43, null, 0.6875f, 32, null);
        cv.b(l2, this.l ? "How trading works:" : "Your party:", f31, f36, f32, null, 0.0f, 96, null);
        if (this.l) {
            Object object3 = new String[]{"Tap a party Pok\u00e9mon to offer it.", "Set money with - and +, or tap", "the amount and type it.", "Lock your list when you're done.", "Once both sides lock, confirm.", "X or Esc cancels at any time."};
            List list2 = CollectionsKt.listOf((Object[])object3);
            object3 = list2;
            boolean bl8 = false;
            int n4 = 0;
            java.util.Iterator it = ((Iterable)object3).iterator();
            while (it.hasNext()) {
                int n5;
                object = it.next();
                if ((n5 = n4++) < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                charSequence2 = (String)object;
                n2 = n5;
                boolean bl9 = false;
                float f45 = f37 - (float)6 - (float)n2 * 26.0f;
                Color color12 = F;
                Intrinsics.checkNotNullExpressionValue((Object)color12, (String)"");
                cv.b(l2, (String)charSequence2, f31, f45, f32, color12, 0.4375f);
            }
        } else {
            final List pOfferList = (List)iterable2;
            cv.a(f37, f17, f31, f39, 14.0f, (arg_0, arg_1, arg_2) -> cv.a(pOfferList, this, f39, list, f40, f41, objectRef, fl2, textureRegion2, ((Number)arg_0).intValue(), ((Number)arg_1).floatValue(), ((Number)arg_2).floatValue()));
        }
        cv.b(l2, "Money:", f27, f34, f16, null, 0.0f, 96, null);
        Integer n6 = StringsKt.toIntOrNull((String)this.q);
        int n7 = n6 != null ? n6.intValue() : this.b.g();
        float f46 = f16 - 84.0f;
        cv.a(this, l2, "-", f25, f35, 36.0f, 36.0f, this.b.l() && n7 > 0, null, 0.6875f, () -> cv.a(n7, this), 256, null);
        cv.a(this, l2, (String)(this.o ? this.q + "|" : this.b(n7)), f25 + 36.0f + (float)6, f35, f46, 36.0f, this.b.l(), null, 0.0f, () -> cv.k(this), 768, null);
        cv.a(this, l2, "+", f25 + f16 - 36.0f, f35, 36.0f, 36.0f, this.b.l() && n7 < ((Number)this.d.invoke()).intValue(), null, 0.6875f, () -> cv.b(n7, this), 256, null);
        cv.b(l2, "Pok\u00e9mon:", f27, f36, f16, null, 0.0f, 96, null);
        cv.a(f37, f17, f27, f21, f18, (arg_0, arg_1, arg_2) -> cv.a(list, f21, f40, f41, objectRef, this, fl2, textureRegion2, ((Number)arg_0).intValue(), ((Number)arg_1).floatValue(), ((Number)arg_2).floatValue()));
        if (this.b.j()) {
            cv.a(this, l2, "Canceling...", f25, f38, f16, 36.0f, false, null, 0.0f, cv::e, 768, null);
        } else if (this.b.e()[this.b.c()]) {
            cv.a(this, l2, "Confirmed", f25, f38, f16, 36.0f, false, null, 0.0f, cv::f, 768, null);
        } else if (this.b.n()) {
            cv.a(this, l2, "Confirm Trade", f25, f38, f16, 36.0f, false, (c)c.class.getEnumConstants()[1], 0.0f, () -> cv.l(this), 640, null);
        } else if (this.b.d()[this.b.c()]) {
            cv.a(this, l2, "Locked", f25, f38, f16, 36.0f, false, null, 0.0f, cv::g, 768, null);
        } else {
            cv.a(this, l2, "Lock List", f25, f38, f16, 36.0f, this.b.m(), null, 0.0f, () -> cv.m(this), 768, null);
        }
        cv.a(this, l2, "?", f31 - (float)20, f33 + 10.0f, 40.0f, 40.0f, false, (c)c.class.getEnumConstants()[2], 0.6875f, () -> cv.n(this), 128, null);
        cv.b(l2, "Balance:", f31, f34, f32, null, 0.0f, 96, null);
        String string4 = this.b(((Number)this.d.invoke()).intValue());
        float f47 = cv.a(l2, f35, 36.0f, 0.5f);
        Color color13 = F;
        Intrinsics.checkNotNullExpressionValue((Object)color13, (String)"");
        cv.b(l2, string4, f31, f47, f32, color13, 0.0f, 64, null);
        cv.b(l2, "Money:", f28, f34, f16, null, 0.0f, 96, null);
        Color color14 = D;
        Intrinsics.checkNotNullExpressionValue((Object)color14, (String)"");
        Color color15 = B;
        Intrinsics.checkNotNullExpressionValue((Object)color15, (String)"");
        l2.a(color15, color14, f26, f35, f16, 36.0f, 8.0f, 1.1f);
        cv.b(l2, this.b(this.b.h()), f28, cv.a(l2, f35, 36.0f, 0.5f), f16 - (float)12, null, 0.0f, 96, null);
        cv.b(l2, "Pok\u00e9mon:", f28, f36, f16, null, 0.0f, 96, null);
        final List oOfferList = (List)iterable;
        cv.a(f37, f17, f28, f21, f18, (arg_0, arg_1, arg_2) -> cv.b(oOfferList, f21, f40, f41, objectRef, this, fl2, textureRegion2, ((Number)arg_0).intValue(), ((Number)arg_1).floatValue(), ((Number)arg_2).floatValue()));
        Triple triple = this.b.e()[n3] ? new Triple((Object)"Confirmed", (Object)M, (Object)G) : (this.b.d()[n3] ? new Triple((Object)"Locked", (Object)L, (Object)E) : new Triple((Object)"Unlocked", (Object)J, (Object)K));
        String string5 = (String)triple.component1();
        color = (Color)triple.component2();
        object = (Color)triple.component3();
        Color color16 = D;
        Intrinsics.checkNotNullExpressionValue((Object)color16, (String)"");
        Intrinsics.checkNotNull((Object)color);
        l2.a(color, color16, f26, f38, f16, 36.0f, 8.0f, 1.1f);
        float f48 = cv.a(l2, f38, 36.0f, 0.5f);
        float f49 = f16 - (float)12;
        Intrinsics.checkNotNull(object);
        cv.b(l2, string5, f28, f48, f49, (Color)object, 0.0f, 64, null);
        jd jd2 = (jd)objectRef.element;
        if (jd2 != null) {
            jd jd3 = jd2;
            boolean bl10 = false;
            string = this.e.invoke((Object)jd3.d()) + " \u00b7 Lv. " + jd3.g() + (jd3.o() ? " \u00b7 Shiny" : "") + (String)(jd3.j() != 0 ? " \u00b7 " + this.f.invoke((Object)jd3.j()) : "");
        } else {
            string = null;
        }
        if (string != null) {
            float f50 = f38 + 36.0f + (float)22;
            Color color17 = E;
            Intrinsics.checkNotNullExpressionValue((Object)color17, (String)"");
            cv.b(l2, string, f31, f50, f32, color17, 0.4375f);
        }
        l l4 = l2;
        charSequence2 = this.v;
        if (charSequence2.length() == 0) {
            l l5 = l4;
            n2 = 0;
            charSequence = this.b.j() ? "Canceling..." : (this.b.e()[this.b.c()] ? "Confirmed. Waiting for " + this.b.b() + "." : (this.b.n() ? "Both locked. Review, then confirm." : (this.b.i() ? "Waiting for server..." : (this.b.d()[this.b.c()] ? "Locked. Waiting for " + this.b.b() + "." : (this.b.l() && !((Collection)iterable2).isEmpty() ? "Tap a party Pok\u00e9mon to offer it." : "Lock your list when ready.")))));
            l4 = l5;
        } else {
            charSequence = charSequence2;
        }
        String string6 = (String)charSequence;
        float f51 = cv.a(l2, f38, 36.0f, 0.4375f);
        Color statColor = ((CharSequence)this.v).length() == 0 ? F : H;
        Intrinsics.checkNotNull((Object)statColor);
        cv.b(l4, string6, f31, f51, f32, statColor, 0.4375f);
        l2.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    public final void b() {
        TextureRegion textureRegion;
        l l2 = this.r;
        if (l2 != null) {
            l2.a();
        }
        BitmapFont bitmapFont = this.s;
        if (bitmapFont != null) {
            bitmapFont.dispose();
        }
        Texture tex;
        if ((textureRegion = this.m) != null && (tex = textureRegion.getTexture()) != null) {
            tex.dispose();
        }
        this.r = null;
        this.s = null;
        this.m = null;
    }

    private final String b(int n2) {
        return com.monmmo.client.z.m.b.a(com.monmmo.client.z.m.b.a, n2, false, 2, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private final TextureRegion d() {
        Texture texture;
        int n2 = 128;
        Pixmap pixmap = new Pixmap(n2, n2, Pixmap.Format.RGBA8888);
        pixmap.setBlending(Pixmap.Blending.None);
        float f2 = (float)n2 / 2.0f - 1.0f;
        for (int i2 = 0; i2 < n2; ++i2) {
            for (int i3 = 0; i3 < n2; ++i3) {
                float f3 = (float)i3 + 0.5f - (float)n2 / 2.0f;
                float f4 = (float)i2 + 0.5f - (float)n2 / 2.0f;
                float f5 = RangesKt.coerceIn((float)(f2 - (float)Math.sqrt(f3 * f3 + f4 * f4) + 0.5f), (float)0.0f, (float)1.0f);
                pixmap.drawPixel(i3, i2, Color.rgba8888((float)1.0f, (float)1.0f, (float)1.0f, (float)f5));
            }
        }
        try {
            texture = new Texture(pixmap);
        }
        finally {
            pixmap.dispose();
        }
        Texture texture2 = texture;
        texture2.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        return new TextureRegion(texture2);
    }

    private static final Unit a(cv cv2, jd jd2, List list) {
        cv2.o = false;
        cv2.b.a(jd2, list.size());
        return Unit.INSTANCE;
    }

    private static final void a(l l2, String string, float f2, float f3, float f4, Color color, float f5) {
        l2.a(color, l2.a(string, f4, f5), f2, f3, f5);
    }

    static /* synthetic */ void a(l l2, String string, float f2, float f3, float f4, Color color, float f5, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            Color color2 = E;
            Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
            color = color2;
        }
        if ((n2 & 0x40) != 0) {
            f5 = 0.5f;
        }
        cv.a(l2, string, f2, f3, f4, color, f5);
    }

    private static final void b(l l2, String string, float f2, float f3, float f4, Color color, float f5) {
        l2.c(color, l2.a(string, f4, f5), f2, f3, f5);
    }

    static /* synthetic */ void b(l l2, String string, float f2, float f3, float f4, Color color, float f5, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            Color color2 = E;
            Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
            color = color2;
        }
        if ((n2 & 0x40) != 0) {
            f5 = 0.5f;
        }
        cv.b(l2, string, f2, f3, f4, color, f5);
    }

    private static final float a(l l2, float f2, float f3, float f4) {
        return f2 + (f3 + l2.b(f4)) / (float)2;
    }

    private static final void a(l l2, TextureRegion textureRegion, Color color, float f2, float f3, float f4) {
        l2.a(textureRegion, f2 - f4 / (float)2, f3 - f4 / (float)2, f4, f4, color);
    }

    private static final void a(cv cv2, l l2, String string, float f2, float f3, float f4, float f5, boolean bl2, c c2, float f6, Function0 function0) {
        Color color;
        float f7;
        boolean bl3 = bl2 && cv2.k.size() == cv2.n;
        ((Collection)cv2.k).add(new a(new com.monmmo.client.z.l.a(f2, f3, f4, f5), bl2, function0));
        float f8 = f7 = bl3 ? 2.0f : 1.0f;
        if (c2 != c.class.getEnumConstants()[2] || bl3) {
            Color borderC = bl3 ? G : D;
            Intrinsics.checkNotNull((Object)borderC);
            Color fillC = c2 == c.class.getEnumConstants()[2] ? z : (!bl2 ? C : (c2 == c.class.getEnumConstants()[1] ? G : A));
            Intrinsics.checkNotNull((Object)fillC);
            l2.a(fillC, borderC, f2, f3, f4, f5, 7.0f, f7);
        }
        color = !bl2 ? F : (c2 == c.class.getEnumConstants()[1] ? y : E);
        Intrinsics.checkNotNull((Object)color);
        l2.c(color, l2.a(string, f4 - (float)12, f6), f2 + f4 / (float)2, cv.a(l2, f3, f5, f6), f6);
    }

    static /* synthetic */ void a(cv cv2, l l2, String string, float f2, float f3, float f4, float f5, boolean bl2, c c2, float f6, Function0 function0, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            f5 = 36.0f;
        }
        if ((n2 & 0x80) != 0) {
            bl2 = true;
        }
        if ((n2 & 0x100) != 0) {
            c2 = (c)c.class.getEnumConstants()[0];
        }
        if ((n2 & 0x200) != 0) {
            f6 = 0.5f;
        }
        cv.a(cv2, l2, string, f2, f3, f4, f5, bl2, c2, f6, function0);
    }

    private static final Unit h(cv cv2) {
        cv2.b.r();
        return Unit.INSTANCE;
    }

    private static final Unit i(cv cv2) {
        cv2.b.a(true);
        return Unit.INSTANCE;
    }

    private static final void a(float f2, float f3, Ref.ObjectRef objectRef, cv cv2, l l2, TextureRegion textureRegion, jd jd2, float f4, float f5, float f6, boolean bl2) {
        float f7;
        float f8;
        float f9;
        TextureRegion textureRegion2;
        TextureRegion textureRegion3;
        boolean bl3;
        if (bl2) {
            Color color = G;
            Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
            cv.a(l2, textureRegion, color, f4, f5, f6 + (float)6);
        }
        if (jd2 == null) {
            Color color = B;
            Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
            cv.a(l2, textureRegion, color, f4, f5, f6);
            return;
        }
        boolean bl4 = bl3 = (f2 - f4) * (f2 - f4) + (f3 - f5) * (f3 - f5) <= f6 * f6 / (float)4;
        if (bl3 || bl2) {
            objectRef.element = jd2;
        }
        if (bl3 && !bl2) {
            Color color = D;
            Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
            cv.a(l2, textureRegion, color, f4, f5, f6 + (float)4);
        }
        Color color = jd2.o() ? I : A;
        Intrinsics.checkNotNull((Object)color);
        cv.a(l2, textureRegion, color, f4, f5, f6);
        int n2 = ((Number)cv2.i.invoke((Object)jd2)).intValue();
        TextureRegion textureRegion4 = null;
        if (jd2.o()) {
            Function1 function1 = cv2.h;
            textureRegion4 = function1 != null ? (TextureRegion)function1.invoke((Object)n2) : null;
        }
        if (textureRegion4 == null) {
            textureRegion4 = (TextureRegion)cv2.g.invoke((Object)n2);
        }
        float f10 = f6 * 0.8f;
        if (textureRegion4 != null) {
            f9 = f10 / (float)Math.max(textureRegion4.getRegionWidth(), textureRegion4.getRegionHeight());
            f8 = (float)textureRegion4.getRegionWidth() * f9;
            f7 = (float)textureRegion4.getRegionHeight() * f9;
            l2.a(textureRegion4, f4 - f8 / (float)2, f5 - f7 / (float)2, f8, f7);
        } else {
            String string = "#" + jd2.d();
            float f11 = f5 + l2.b(0.4375f) / (float)2;
            Color color2 = F;
            Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
            cv.b(l2, string, f4, f11, f6, color2, 0.4375f);
        }
        if (jd2.o()) {
            f9 = Math.max(16.0f, f6 * 0.26f);
            f8 = f4 + f6 * 0.34f;
            f7 = f5 + f6 * 0.34f;
            Color color3 = H;
            Intrinsics.checkNotNullExpressionValue((Object)color3, (String)"");
            cv.a(l2, textureRegion, color3, f8, f7, f9);
            BitmapFont bitmapFont = cv2.s;
            BitmapFont.BitmapFontData bfData;
            boolean bl5 = bitmapFont != null && (bfData = bitmapFont.getData()) != null ? bfData.hasGlyph('\u2605') : false;
            if (bl5) {
                Color color4 = y;
                Intrinsics.checkNotNullExpressionValue((Object)color4, (String)"");
                l2.c(color4, "\u2605", f8, f7 + l2.b(0.4375f) / (float)2, 0.4375f);
            }
        }
        if (jd2.j() != 0) {
            Color color5 = H;
            Intrinsics.checkNotNullExpressionValue((Object)color5, (String)"");
            cv.a(l2, textureRegion, color5, f4 - f6 * 0.36f, f5 - f6 * 0.36f, Math.max(8.0f, f6 * 0.1f));
        }
        String string = "Lv. " + jd2.g();
        float f12 = f5 - f6 / (float)2 - (float)5;
        float f13 = f6 + (float)16;
        Color color6 = F;
        Intrinsics.checkNotNullExpressionValue((Object)color6, (String)"");
        cv.b(l2, string, f4, f12, f13, color6, 0.4375f);
    }

    private static final void a(float f2, float f3, float f4, float f5, float f6, Function3 function3) {
        int n2 = 6;
        int n3 = 0;
        while (n3 < n2) {
            int n4 = n3++;
            boolean bl2 = false;
            function3.invoke((Object)n4, (Object)Float.valueOf(f4 + (float)(n4 % 3 - 1) * (f5 + f6)), (Object)Float.valueOf(f2 - f5 / (float)2 - (float)(n4 / 3) * (f5 + f3 + (float)10)));
        }
    }

    private static final Unit j(cv cv2) {
        cv2.b.r();
        return Unit.INSTANCE;
    }

    private static final Unit a(List list, cv cv2, float f2, List list2, float f3, float f4, Ref.ObjectRef objectRef, l l2, TextureRegion textureRegion, int n2, float f5, float f6) {
        boolean bl2;
        jd jd2 = (jd)CollectionsKt.getOrNull((List)list, (int)n2);
        boolean bl3 = jd2 != null && cv2.b.l() && !cv2.b.i();
        boolean bl4 = bl2 = bl3 && cv2.k.size() == cv2.n;
        if (jd2 != null) {
            ((Collection)cv2.k).add(new a(new com.monmmo.client.z.l.a(f5 - f2 / (float)2, f6 - f2 / (float)2, f2, f2), bl3, () -> cv.a(cv2, jd2, list2)));
        }
        cv.a(f3, f4, objectRef, cv2, l2, textureRegion, jd2, f5, f6, f2, bl2);
        return Unit.INSTANCE;
    }

    private static final Unit a(int n2, cv cv2) {
        int n3 = a.a(RangesKt.coerceAtLeast((int)(n2 - 1), (int)0));
        cv2.a(RangesKt.coerceAtLeast((int)(n2 - 1), (int)0) / n3 * n3);
        return Unit.INSTANCE;
    }

    private static final Unit k(cv cv2) {
        cv2.o = true;
        return Unit.INSTANCE;
    }

    private static final Unit b(int n2, cv cv2) {
        int n3 = a.a(n2);
        cv2.a((int)RangesKt.coerceAtMost((long)(((long)n2 / (long)n3 + 1L) * (long)n3), (long)((Number)cv2.d.invoke()).intValue()));
        return Unit.INSTANCE;
    }

    private static final Unit a(List list, float f2, float f3, float f4, Ref.ObjectRef objectRef, cv cv2, l l2, TextureRegion textureRegion, int n2, float f5, float f6) {
        cv.a(f3, f4, objectRef, cv2, l2, textureRegion, (jd)CollectionsKt.getOrNull((List)list, (int)n2), f5, f6, f2, false);
        return Unit.INSTANCE;
    }

    private static final Unit e() {
        return Unit.INSTANCE;
    }

    private static final Unit f() {
        return Unit.INSTANCE;
    }

    private static final Unit l(cv cv2) {
        cv2.b.q();
        return Unit.INSTANCE;
    }

    private static final Unit g() {
        return Unit.INSTANCE;
    }

    private static final Unit m(cv cv2) {
        if (cv2.c()) {
            cv2.b.p();
        }
        return Unit.INSTANCE;
    }

    private static final Unit n(cv cv2) {
        cv2.l = !cv2.l;
        return Unit.INSTANCE;
    }

    private static final Unit b(List list, float f2, float f3, float f4, Ref.ObjectRef objectRef, cv cv2, l l2, TextureRegion textureRegion, int n2, float f5, float f6) {
        cv.a(f3, f4, objectRef, cv2, l2, textureRegion, (jd)CollectionsKt.getOrNull((List)list, (int)n2), f5, f6, f2, false);
        return Unit.INSTANCE;
    }

    private static final class a {
        private final com.monmmo.client.z.l.a a;
        private final boolean b;
        private final Function0 c;

        public a(com.monmmo.client.z.l.a a2, boolean bl2, Function0 function0) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            Intrinsics.checkNotNullParameter((Object)function0, (String)"");
            this.a = a2;
            this.b = bl2;
            this.c = function0;
        }

        public final com.monmmo.client.z.l.a a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }

        public final Function0 c() {
            return this.c;
        }

        public String toString() {
            return "Button(area=" + this.a + ", enabled=" + this.b + ", run=" + this.c + ")";
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = n2 * 31 + Boolean.hashCode(this.b);
            n2 = n2 * 31 + this.c.hashCode();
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
            if (this.b != a2.b) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.c, (Object)a2.c);
        }
    }

    public static final class b {
        private b() {
        }

        public final int a(int n2) {
            int n3 = 100;
            while ((long)n3 * (long)10 <= (long)n2) {
                n3 *= 10;
            }
            return n3;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static enum c {
        a,
        b,
        c;
    }
}

