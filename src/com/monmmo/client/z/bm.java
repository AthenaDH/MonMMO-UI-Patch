/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.InputAdapter
 *  com.badlogic.gdx.InputProcessor
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.Pixmap
 *  com.badlogic.gdx.graphics.Pixmap$Format
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IndexedValue
 *  kotlin.collections.IntIterator
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.IntRange
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.monmmo.client.ab.jc;
import com.monmmo.client.ab.jd;
import com.monmmo.client.z.b.as;
import com.monmmo.client.z.b.at;
import com.monmmo.client.z.b.t;
import com.monmmo.client.z.bl;
import com.monmmo.client.z.cy;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.bz;
import com.monmmo.client.z.g.cc;
import com.monmmo.client.z.g.cd;
import com.monmmo.client.z.g.cm;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dv;
import com.monmmo.client.z.g.fm;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.z;
import com.monmmo.client.z.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class bm {
    private static final a a = new a(null);
    private final bl b;
    private final jc party;
    private final m d;
    private final Function0 e;
    private final Function0 f;
    private final Function0 g;
    private final Function1 h;
    private final Function0 i;
    private final Function0 j;
    private com.monmmo.client.z.l.a k;
    private com.monmmo.client.z.l.a l;
    private final Function0 m;
    private com.monmmo.client.z.l.a n;
    private boolean o;
    private b p;
    private final aw q;
    private List r;
    private float s;
    private int t;
    private boolean u;
    private boolean v;
    private boolean summaryWasOpen;
    private float w;
    private float x;
    private float y;
    private Texture z;
    private l A;
    private final dv B;
    private final Color C;
    private final InputProcessor D;
    private static final Color E = a.a(0xF2F2F2);
    private static final Color F = a.a(0x2A2A2A);
    private static final Color G = new Color(0.98f, 0.8f, 0.35f, 1.0f);
    private static final Color H = new Color(0.1f, 0.11f, 0.14f, 0.92f);
    private static final Color I = new Color(0.08f, 0.09f, 0.12f, 0.92f);

    public bm(bl bl2, jc jc2, m m2, Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function0 function04, Function0 function05) {
        Intrinsics.checkNotNullParameter((Object)bl2, (String)"");
        Intrinsics.checkNotNullParameter((Object)jc2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        Intrinsics.checkNotNullParameter((Object)function02, (String)"");
        Intrinsics.checkNotNullParameter((Object)function03, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        Intrinsics.checkNotNullParameter((Object)function04, (String)"");
        Intrinsics.checkNotNullParameter((Object)function05, (String)"");
        this.b = bl2;
        this.party = jc2;
        this.d = m2;
        this.e = function0;
        this.f = function02;
        this.g = function03;
        this.h = function1;
        this.i = function04;
        this.j = function05;
        this.m = () -> bm.p(this);
        this.q = new aw();
        this.r = CollectionsKt.emptyList();
        this.B = new dv("party-menu");
        this.C = new Color();
        this.D = (InputProcessor)new InputAdapter(){

            public boolean touchDown(int n2, int n3, int n4, int n5) {
                if (!b.a()) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = n;
                if (a2 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = a2;
                com.monmmo.client.z.l.a a4 = k;
                if (a4 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a5 = a4;
                com.monmmo.client.z.l.a a6 = bm.this.a();
                if (a6 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a7 = a6;
                float f2 = n2;
                float f3 = a3.d() - (float)n3;
                if (n5 == 1) {
                    if (!a7.a(f2, f3)) {
                        boolean bl2;
                        block20: {
                            Iterable iterable = r;
                            boolean bl3 = false;
                            if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                                bl2 = true;
                            } else {
                                for (Object t2 : iterable) {
                                    com.monmmo.client.z.l.a a8 = (com.monmmo.client.z.l.a)t2;
                                    boolean bl4 = false;
                                    if (!a8.a(f2, f3)) continue;
                                    bl2 = false;
                                    break block20;
                                }
                                bl2 = true;
                            }
                        }
                        if (bl2) {
                            if (b.y() || ((Boolean)i.invoke()).booleanValue()) {
                                b.g();
                            }
                            return false;
                        }
                    }
                    b.m();
                    return true;
                }
                if (n5 != 0) {
                    return a7.a(f2, f3);
                }
                com.monmmo.client.z.l.a a9 = bm.this.c();
                boolean bl5 = a9 != null ? a9.a(f2, f3) : false;
                if (bl5) {
                    u = false;
                    v = false;
                    b.g();
                    return true;
                }
                if (!a7.a(f2, f3)) {
                    boolean bl6;
                    block21: {
                        Iterable iterable = r;
                        boolean bl7 = false;
                        if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                            bl6 = true;
                        } else {
                            for (Object t3 : iterable) {
                                com.monmmo.client.z.l.a a10 = (com.monmmo.client.z.l.a)t3;
                                boolean bl8 = false;
                                if (!a10.a(f2, f3)) continue;
                                bl6 = false;
                                break block21;
                            }
                            bl6 = true;
                        }
                    }
                    if (bl6) {
                        if (b.y() || ((Boolean)i.invoke()).booleanValue()) {
                            b.g();
                        }
                        return false;
                    }
                }
                if (!cy.a.b()) {
                    this.a(f2, f3, a5);
                    return true;
                }
                u = true;
                v = false;
                w = f2;
                x = f3;
                y = f3;
                return true;
            }

            public boolean touchDragged(int n2, int n3, int n4) {
                if (!b.a() || !u) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = n;
                if (a2 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = a2;
                float f2 = n2;
                float f3 = a3.d() - (float)n3;
                if (!v) {
                    float f4;
                    float f5 = f2 - w;
                    if (f5 * f5 + (f4 = f3 - x) * f4 <= 100.0f) {
                        return true;
                    }
                    v = true;
                }
                if (s > 0.0f && !((Collection)b.k()).isEmpty()) {
                    boolean bl2;
                    block11: {
                        Iterable iterable = r;
                        bm bm2 = bm.this;
                        boolean bl3 = false;
                        if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                            bl2 = false;
                        } else {
                            for (Object t2 : iterable) {
                                com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)t2;
                                boolean bl4 = false;
                                if (!a4.a(bm2.w, bm2.x)) continue;
                                bl2 = true;
                                break block11;
                            }
                            bl2 = false;
                        }
                    }
                    if (bl2) {
                        while (f3 - y >= s) {
                            b.a(0, 1);
                            y = y + s;
                        }
                        while (y - f3 >= s) {
                            b.a(0, -1);
                            y = y - s;
                        }
                    }
                }
                return true;
            }

            public boolean touchUp(int n2, int n3, int n4, int n5) {
                boolean bl2;
                if (!b.a()) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = n;
                if (a2 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = a2;
                com.monmmo.client.z.l.a a4 = bm.this.a();
                bl2 = a4 != null ? a4.a(n2, a3.d() - (float)n3) : false;
                if (!u) {
                    return bl2;
                }
                u = false;
                if (v) {
                    v = false;
                    return true;
                }
                com.monmmo.client.z.l.a a5 = k;
                if (a5 == null) {
                    return true;
                }
                com.monmmo.client.z.l.a a6 = a5;
                this.a(w, x, a6);
                return true;
            }

            public boolean touchCancelled(int n2, int n3, int n4, int n5) {
                if (!u) {
                    return false;
                }
                u = false;
                v = false;
                return true;
            }

            private final void a(float f2, float f3, com.monmmo.client.z.l.a a2) {
                Object v0;
                Iterable iterable;
                block5: {
                    iterable = CollectionsKt.withIndex((Iterable)r);
                    boolean bl2 = false;
                    for (Object t2 : iterable) {
                        IndexedValue indexedValue = (IndexedValue)t2;
                        boolean bl3 = false;
                        if (!((com.monmmo.client.z.l.a)indexedValue.getValue()).a(f2, f3)) continue;
                        v0 = t2;
                        break block5;
                    }
                    v0 = null;
                }
                Object object = v0;
                if (object != null) {
                    IndexedValue indexedValue2 = (IndexedValue)object;
                    int n2 = indexedValue2.component1();
                    bm.this.b.c(bm.this.t + n2);
                    return;
                }
                if (bm.this.a(a2).a(f2, f3)) {
                    b.m();
                    return;
                }
                if (!o && p == null && (object = com.monmmo.client.z.b.t.a.a(a2, (com.monmmo.client.z.b.t.a)com.monmmo.client.z.b.t.a.class.getEnumConstants()[0], true, false)) != null && ((com.monmmo.client.z.l.a)object).a(f2, f3)) {
                    b.l();
                    return;
                }
                for (int i2 = 0; i2 < 6; ++i2) {
                    if (!bm.this.c(a2, i2).a(f2, f3) || party.a(i2) == null) continue;
                    b.b(i2);
                    return;
                }
            }

            public boolean scrolled(float f2, float f3) {
                if (!b.a() || b.k().isEmpty()) {
                    return false;
                }
                b.a(0, f3 > 0.0f ? 1 : -1);
                return true;
            }

            public boolean keyDown(int n2) {
                if (!b.a()) {
                    return false;
                }
                switch (n2) {
                    case 19: 
                    case 51: {
                        b.a(0, -1);
                        break;
                    }
                    case 20: 
                    case 47: {
                        b.a(0, 1);
                        break;
                    }
                    case 21: 
                    case 29: {
                        b.a(-1, 0);
                        break;
                    }
                    case 22: 
                    case 32: {
                        b.a(1, 0);
                        break;
                    }
                    case 54: 
                    case 62: 
                    case 66: {
                        b.l();
                        break;
                    }
                    case 52: 
                    case 67: 
                    case 111: {
                        b.m();
                        break;
                    }
                    default: {
                        return false;
                    }
                }
                return true;
            }
        };
    }

    public /* synthetic */ bm(bl bl2, jc jc2, m m2, Function0 function0, Function0 function02, Function0 function03, Function1 function1, Function0 function04, Function0 function05, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 0x20) != 0) {
            function03 = bm::j;
        }
        if ((n2 & 0x40) != 0) {
            function1 = aArg -> bm.b((com.monmmo.client.z.l.a)aArg);
        }
        if ((n2 & 0x80) != 0) {
            function04 = bm::k;
        }
        if ((n2 & 0x100) != 0) {
            function05 = bm::l;
        }
        this(bl2, jc2, m2, function0, function02, function03, function1, function04, function05);
    }

    public final com.monmmo.client.z.l.a a() {
        return this.l;
    }

    public final Function0 b() {
        return this.m;
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera, boolean bl2) {
        boolean bl3;
        l l2;
        l l3;
        as as2;
        as as3;
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        if (!this.b.a()) {
            this.summaryWasOpen = false;
            this.k = null;
            this.l = null;
            this.r = CollectionsKt.emptyList();
            return;
        }
        com.monmmo.client.z.l.a a2 = new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight);
        db db2 = (db)this.g.invoke();
        List list = this.b.k();
        if (this.b.y() && this.b.b() != bl.f.d) {
            if (bl2) {
                this.summaryWasOpen = true;
                this.p = null;
                this.n = a2;
                this.k = null;
                this.r = CollectionsKt.emptyList();
                float sumW = 506.0f * 1.25f;
                float sumH = 316.0f * 1.25f;
                float ax = (a2.c() + sumW) / 2.0f + db2.e();
                float ay = (a2.d() + sumH) / 2.0f;
                this.l = new com.monmmo.client.z.l.a(ax, ay - 10.0f, 1.0f, 10.0f);
                return;
            }
            if (this.summaryWasOpen) {
                this.summaryWasOpen = false;
                this.k = null;
                this.l = null;
                this.r = CollectionsKt.emptyList();
                this.b.g();
                return;
            }
            this.aDirectPopup(shapeRenderer, spriteBatch, bitmapFont, orthographicCamera, a2, list, db2);
            return;
        }
        this.summaryWasOpen = false;
        com.monmmo.client.z.l.a a3 = this.a(a2, bl2, db2);
        com.monmmo.client.z.l.a a4 = this.l;
        if (a4 == null) {
            a4 = this.a(a3, db2);
        }
        com.monmmo.client.z.l.a a5 = a4;
        int n2;
        switch (com.monmmo.client.z.bm$c.a[this.b.b().ordinal()]) {
            case 1:
            case 2:
            case 3:
                n2 = this.b.c();
                break;
            default:
                n2 = this.b.d();
                break;
        }
        b b2 = this.p;
        if (b2 != null) {
            this.o = false;
            l l4 = this.A;
            if (l4 == null) {
                l l5;
                l l6 = l5 = new l(bitmapFont);
                boolean bl4 = false;
                this.A = l6;
                l4 = l5;
            }
            l l7 = l4;
            this.r = this.a(b2, list.size());
            this.s = 22.0f * b2.b();
            this.a(l7, b2, this.b.c(), list, db2);
            if (this.c() != null) {
                this.C.set(db2.i(), db2.j(), db2.k(), 0.2f);
                fm.a.b(l7, this.a(b2), this.C, E, db2.G() * b2.c());
            }
            l7.a(shapeRenderer, spriteBatch, orthographicCamera);
            return;
        }
        List list2 = this.g();
        as as4 = (as)this.e.invoke();
        if (as4 != null) {
            as as5 = as3 = as4;
            boolean bl5 = false;
            as2 = as5.c() ? as3 : null;
        } else {
            as2 = null;
        }
        as as6 = as2;
        com.monmmo.client.z.m.c c2 = (com.monmmo.client.z.m.c)this.f.invoke();
        this.o = as6 != null && c2 != null;
        Texture whiteTex = this.h();
        spriteBatch.setProjectionMatrix(orthographicCamera.combined);
        boolean bl6 = this.B.a(spriteBatch, orthographicCamera, 0, new cm(a5.a(), a5.b(), a5.c(), a5.d()), db2.b(a5.c(), a5.d()));
        if (!bl6) {
            spriteBatch.begin();
            this.a(spriteBatch, whiteTex, H, a5.a(), a5.b(), a5.c(), a5.d());
            spriteBatch.end();
        }
        if (as6 != null && c2 != null) {
            // Dark Glass field party: undocked, prompt in the header, selected member in the footer.
            at.a.fieldParty(spriteBatch, whiteTex, c2, a3, list2, n2, this.b.j());
            this.r = this.a(a3, list.size());
            this.s = 18.0f * new at.b(a3).a();
            spriteBatch.begin();
            if (!((Collection)list).isEmpty()) {
                this.a(spriteBatch, whiteTex, c2, a3, list, db2);
            }
            spriteBatch.end();
        } else {
            l l8 = this.A;
            if (l8 == null) {
                l2 = l3 = new l(bitmapFont);
                bl3 = false;
                this.A = l2;
                l8 = l3;
            }
            l l9 = l8;
            com.monmmo.client.z.b.t.a.a(l9, a3, list2, n2, this.b.j(), "", "Select", true, false, false, !cy.a.b());
            this.r = this.b(a3, list.size());
            this.s = 40.0f * com.monmmo.client.z.b.t.a.a(a3);
            this.a(l9, list, db2);
            l9.a(shapeRenderer, spriteBatch, orthographicCamera);
        }
        if (this.c() != null) {
            l l10 = this.A;
            if (l10 == null) {
                l2 = l3 = new l(bitmapFont);
                bl3 = false;
                this.A = l2;
                l10 = l3;
            }
            l l11 = l10;
            this.C.set(db2.i(), db2.j(), db2.k(), 0.2f);
            fm.a.a(l11, a5, this.C, E, db2.G());
            l11.a(shapeRenderer, spriteBatch, orthographicCamera);
        }
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, boolean bl2, db db2) {
        com.monmmo.client.z.l.a a3;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        this.n = a2;
        if (((Boolean)this.j.invoke()).booleanValue()) {
            b b2;
            this.p = b2 = this.b(a2, bl2, db2);
            this.k = b2.a();
            this.l = b2.a();
            return b2.a();
        }
        this.p = null;
        this.k = a3 = this.c(a2, bl2, db2);
        this.l = this.a(a3, db2);
        return a3;
    }

    public final com.monmmo.client.z.l.a c() {
        if (this.b.y()) {
            return null;
        }
        com.monmmo.client.z.l.a a2;
        if (this.b.y()) {
            return null;
        }
        if (!this.b.a()) {
            return null;
        }
        List list = this.b.k();
        b b2 = this.p;
        if (b2 != null && !cy.a.b()) {
            return this.a(b2);
        }
        com.monmmo.client.z.l.a a3 = this.l;
        if (a3 != null) {
            com.monmmo.client.z.l.a a4 = a3;
            boolean bl2 = false;
            a2 = fm.a.a(a4, cy.a.b());
        } else {
            a2 = null;
        }
        return a2;
    }

    private final com.monmmo.client.z.l.a a(b b2) {
        float f2 = 3.0f * b2.b();
        float f3 = RangesKt.coerceAtLeast((float)(b2.d().d() - 2.0f * f2), (float)1.0f);
        return new com.monmmo.client.z.l.a(b2.d().f() - f2 - f3, b2.d().b() + (b2.d().d() - f3) / 2.0f, f3, f3);
    }

    public final void d() {
        this.b.g();
        this.k = null;
        this.l = null;
        this.r = CollectionsKt.emptyList();
        this.u = false;
        this.v = false;
    }

    private final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, boolean bl2, db db2) {
        float f2;
        boolean bl3;
        float f3 = db2.d();
        com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)this.h.invoke((Object)a2);
        boolean bl4 = bl3 = a3.c() < a2.c() - 0.5f || a3.d() < a2.d() - 0.5f;
        if (bl3) {
            com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a() + f3, a3.b() + f3, RangesKt.coerceAtLeast((float)(a3.c() - 2.0f * f3), (float)1.0f), RangesKt.coerceAtLeast((float)(a3.d() - 2.0f * f3), (float)1.0f));
            float f4 = bl2 ? RangesKt.coerceAtLeast((float)(a4.c() / 2.0f - 8.0f - f3), (float)1.0f) : a4.c();
            float f5 = Math.min(a4.d(), 576.0f);
            float f6 = f5 * 256.0f / 192.0f;
            if (f6 > f4) {
                f6 = f4;
                f5 = f6 * 192.0f / 256.0f;
            }
            float f7 = bl2 ? a4.a() : a4.a() + (a4.c() - f6) / 2.0f;
            return new com.monmmo.client.z.l.a(f7, a4.b() + (a4.d() - f5) / 2.0f, f6, f5);
        }
        float f8 = Math.min(a2.d() * 0.8f - 2.0f * f3, 576.0f);
        float f9 = f8 * 256.0f / 192.0f;
        if (f9 > (f2 = a2.c() - 32.0f - 2.0f * f3)) {
            f9 = f2;
            f8 = f9 * 192.0f / 256.0f;
        }
        float f10 = bl2 ? Math.max(16.0f + f3, a2.c() / 2.0f - f9 - 8.0f - f3) : (a2.c() - f9) / 2.0f;
        return new com.monmmo.client.z.l.a(f10, (a2.d() - f8) / 2.0f, f9, f8);
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, db db2) {
        return new com.monmmo.client.z.l.a(a2.a() - db2.d(), a2.b() - db2.d(), a2.c() + 2.0f * db2.d(), a2.d() + 2.0f * db2.d());
    }

    private final List g() {
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)6);
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            t.b b2;
            int n2;
            int n3 = n2 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl4 = false;
            jd jd2 = this.party.a(n3);
            if (jd2 == null) {
                b2 = null;
            } else {
                String string;
                m.d d2 = (m.d)this.d.a().get(jd2.d());
                int n4 = jd2.a(d2 != null ? d2.e() : null);
                Integer n5 = jd2.j();
                int n6 = ((Number)n5).intValue();
                boolean bl5 = false;
                Integer n7 = n6 != 0 ? n5 : null;
                if (n7 != null) {
                    n6 = ((Number)n7).intValue();
                    bl5 = false;
                    string = this.d.f(n6);
                } else {
                    string = null;
                }
                String string2 = string;
                Integer n8 = this.d.f(jd2);
                b2 = new t.b(this.d.a(jd2), jd2.g(), jd2.h(), n8 != null ? n8 : 0, jd2.i(), jd2.h() <= 0 && !jd2.q(), false, com.monmmo.client.z.m.a(this.d, jd2.d(), false, 2, null), n4, string2, false, 1024, null);
            }
            collection2.add(b2);
        }
        return (List)collection;
    }

    private final int a(int n2) {
        return Math.min(n2, 8);
    }

    private final IntRange b(int n2) {
        int n3 = this.a(n2);
        int n4 = RangesKt.coerceIn((int)this.b.e(), (int)0, (int)RangesKt.coerceAtLeast((int)(n2 - 1), (int)0));
        if (n4 < this.t) {
            this.t = n4;
        }
        if (n4 >= this.t + n3) {
            this.t = n4 - n3 + 1;
        }
        this.t = RangesKt.coerceIn((int)this.t, (int)0, (int)RangesKt.coerceAtLeast((int)(n2 - n3), (int)0));
        return RangesKt.until((int)this.t, (int)(this.t + n3));
    }

    private final List a(com.monmmo.client.z.l.a a2, int n2) {
        if (n2 == 0) {
            return CollectionsKt.emptyList();
        }
        at.b b2 = new at.b(a2);
        int n3 = this.a(n2);
        float f2 = 150.0f - (float)n3 * 18.0f;
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n3);
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n4;
            int n5 = n4 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl4 = false;
            collection2.add(b2.a(144.0f, f2 + (float)n5 * 18.0f, 108.0f, 16.0f));
        }
        return (List)collection;
    }

    private final List b(com.monmmo.client.z.l.a a2, int n2) {
        if (n2 == 0) {
            return CollectionsKt.emptyList();
        }
        float f2 = com.monmmo.client.z.b.t.a.a(a2);
        int n3 = this.a(n2);
        float f3 = 40.0f * f2;
        float f4 = 230.0f * f2;
        float f5 = com.monmmo.client.z.b.t.a.c(a2).e() + 8.0f * f2;
        float f6 = a2.f() - 16.0f * f2 - f4;
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n3);
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n4;
            int n5 = n4 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl4 = false;
            collection2.add(new com.monmmo.client.z.l.a(f6, f5 + (float)(n3 - 1 - n5) * f3, f4, f3 - 4.0f * f2));
        }
        return (List)collection;
    }

    private final void a(SpriteBatch spriteBatch, Texture texture, com.monmmo.client.z.m.c c2, com.monmmo.client.z.l.a a2, db db2) {
        com.monmmo.client.z.l.a a3 = at.a.a(a2);
        float f2 = new at.b(a2).a();
        this.a(spriteBatch, texture, this.a(db2, db2.m()), a3.a(), a3.b(), a3.c(), a3.d());
        this.a(spriteBatch, texture, this.a(db2, db2.l()), a3.a(), a3.e() - f2, a3.c(), f2);
        String string = this.a(c2, this.b.j(), a3.c() - 8.0f * f2, f2);
        com.monmmo.client.z.m.c.a(c2, spriteBatch, string, a3.a() + 4.0f * f2, a3.e() - 5.0f * f2, f2, E, F, false, null, null, 0.0f, 1920, null);
    }

    private final void a(SpriteBatch spriteBatch, Texture texture, com.monmmo.client.z.m.c c2, com.monmmo.client.z.l.a a2, List list, db db2) {
        float f2 = new at.b(a2).a();
        IntRange intRange = this.b(list.size());
        if (!((Collection)this.r).isEmpty()) {
            com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)CollectionsKt.first((List)this.r);
            com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)CollectionsKt.last((List)this.r);
            com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a3.a() - 3.0f * f2, a4.b() - 3.0f * f2, a3.c() + 6.0f * f2, a3.e() - a4.b() + 6.0f * f2);
            this.a(spriteBatch, texture, I, a5.a(), a5.b(), a5.c(), a5.d());
            Color color = this.a(db2, db2.l() * 2.0f);
            this.a(spriteBatch, texture, color, a5.a(), a5.b(), a5.c(), f2);
            this.a(spriteBatch, texture, color, a5.a(), a5.e() - f2, a5.c(), f2);
            this.a(spriteBatch, texture, color, a5.a(), a5.b(), f2, a5.d());
            this.a(spriteBatch, texture, color, a5.f() - f2, a5.b(), f2, a5.d());
        }
        int n2 = intRange.getFirst();
        int n3 = intRange.getLast();
        int n4 = 0;
        if (n2 <= n3) {
            for (int n5 = n2; n5 <= n3; ++n5) {
                int n6 = n4++;
                com.monmmo.client.z.l.a a6 = (com.monmmo.client.z.l.a)CollectionsKt.getOrNull((List)this.r, (int)n6);
                if (a6 == null) continue;
                boolean bl2 = n5 == this.b.e();
                if (bl2) {
                    this.a(spriteBatch, texture, this.a(db2, db2.o()), a6.a(), a6.b(), a6.c(), a6.d());
                    this.a(spriteBatch, texture, G, a6.a(), a6.b(), 2.0f * f2, a6.d());
                }
                if (n6 > 0) {
                    this.a(spriteBatch, texture, this.a(db2, db2.l()), a6.a(), a6.e(), a6.c(), f2);
                }
                String string = this.a(c2, (String)list.get(n5), a6.c() - 10.0f * f2, f2);
                com.monmmo.client.z.m.c.a(c2, spriteBatch, string, a6.a() + 6.0f * f2, a6.e() - 3.0f * f2, f2, bl2 ? G : E, F, false, null, null, 0.0f, 1920, null);
            }
        }
        if (list.size() > this.r.size()) {
            com.monmmo.client.z.l.a a7 = (com.monmmo.client.z.l.a)CollectionsKt.first((List)this.r);
            com.monmmo.client.z.l.a a8 = (com.monmmo.client.z.l.a)CollectionsKt.last((List)this.r);
            float f3 = a7.e() - a8.b();
            float f4 = (float)this.r.size() / (float)list.size();
            float f5 = f3 * f4;
            float f6 = a7.e() - f3 * ((float)this.t / (float)list.size()) - f5;
            this.a(spriteBatch, texture, this.a(db2, db2.q()), a7.a() - 3.0f * f2, f6, 2.0f * f2, f5);
        }
    }

    private final void a(l l2, List list, db db2) {
        IntRange intRange = this.b(list.size());
        if (!((Collection)this.r).isEmpty()) {
            com.monmmo.client.z.l.a a2 = (com.monmmo.client.z.l.a)CollectionsKt.first((List)this.r);
            com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)CollectionsKt.last((List)this.r);
            l2.b(new Color(I), a2.a() - 3.0f, a3.b() - 3.0f, a2.c() + 6.0f, a2.e() - a3.b() + 6.0f);
        }
        int n2 = intRange.getFirst();
        int n3 = intRange.getLast();
        int n4 = 0;
        if (n2 <= n3) {
            for (int n5 = n2; n5 <= n3; ++n5) {
                int n6 = n4++;
                com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)CollectionsKt.getOrNull((List)this.r, (int)n6);
                if (a4 == null) continue;
                boolean bl2 = n5 == this.b.e();
                if (bl2) {
                    l2.b(new Color(db2.i(), db2.j(), db2.k(), db2.o()), a4.a(), a4.b(), a4.c(), a4.d());
                }
                if (n6 > 0) {
                    l2.b(new Color(db2.i(), db2.j(), db2.k(), db2.l()), a4.a(), a4.e(), a4.c(), 1.0f);
                }
                if (bl2) {
                    l2.b(new Color(G), a4.a(), a4.b(), 2.0f, a4.d());
                }
                Float f2 = Float.valueOf(l2.b(1.0f));
                float f3 = ((Number)f2).floatValue();
                float f4 = a4.d() * 0.45f;
                boolean bl5 = f3 > 0.0f;
                Float f5 = bl5 ? f2 : null;
                float f6 = f4 / (f5 != null ? f5.floatValue() : 10.0f);
                String string = l2.a((String)list.get(n5), a4.c() - 20.0f, f6);
                Color txtCol = bl2 ? new Color(G) : Color.WHITE;
                l2.a(txtCol, string, a4.a() + 10.0f, a4.e() - (a4.d() - l2.b(f6)) / 2.0f, f6);
            }
        }
    }

    private final String a(com.monmmo.client.z.m.c c2, String string, float f2, float f3) {
        if (com.monmmo.client.z.m.c.a(c2, string, f3, false, null, null, 0.0f, 60, null) <= f2) {
            return string;
        }
        String string2 = string;
        while (((CharSequence)string2).length() > 0 && com.monmmo.client.z.m.c.a(c2, string2 + ".", f3, false, null, null, 0.0f, 60, null) > f2) {
            string2 = StringsKt.dropLast((String)string2, (int)1);
        }
        return string2 + ".";
    }

    private final Color a(db db2, float f2) {
        Color color = this.C.set(db2.i(), db2.j(), db2.k(), f2);
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        return color;
    }

    private final void a(SpriteBatch spriteBatch, Texture texture, Color color, float f2, float f3, float f4, float f5) {
        spriteBatch.setColor(color);
        spriteBatch.draw(texture, f2, f3, f4, f5);
        spriteBatch.setColor(Color.WHITE);
    }

    private final Texture h() {
        Texture texture = this.z;
        if (texture == null) {
            Texture texture2;
            bm bm2 = this;
            boolean bl2 = false;
            Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            pixmap.setColor(Color.WHITE);
            pixmap.fill();
            Texture texture3 = texture2 = new Texture(pixmap);
            boolean bl3 = false;
            pixmap.dispose();
            bm2.z = texture3;
            texture = texture2;
        }
        return texture;
    }

    public final void e() {
        Texture texture = this.z;
        if (texture != null) {
            texture.dispose();
        }
        this.z = null;
        l l2 = this.A;
        if (l2 != null) {
            l2.a();
        }
        this.A = null;
        this.B.dispose();
    }

    public final InputProcessor f() {
        return this.D;
    }

    public final b b(com.monmmo.client.z.l.a a2, boolean bl2, db db2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)this.h.invoke((Object)a2);
        boolean bl3 = a3.c() < a2.c() - 0.5f || a3.d() < a2.d() - 0.5f;
        com.monmmo.client.z.l.a a4 = bl3 ? a3 : a2;
        float f2 = 1.25f * (db.a.a().G() > 0.0f ? db2.G() / db.a.a().G() : 1.0f);
        float f3 = bl3 ? 8.0f : 16.0f;
        float f4 = RangesKt.coerceAtLeast((float)(bl2 ? a4.c() / 2.0f - f3 - 8.0f : a4.c() - 2.0f * f3), (float)1.0f);
        float f5 = RangesKt.coerceAtLeast((float)(a4.d() - 2.0f * f3), (float)1.0f);
        float f6 = RangesKt.coerceAtLeast((float)Math.min(f2, Math.min(f4 / 420.0f, f5 / 271.0f)), (float)0.2f);
        float f7 = 420.0f * f6;
        float f8 = 271.0f * f6;
        float f9 = !bl2 ? a4.a() + (a4.c() - f7) / 2.0f : (bl3 ? a4.a() + f3 : Math.max(a4.a() + f3, a4.a() + a4.c() / 2.0f - f7 - 8.0f));
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(f9, a4.b() + (a4.d() - f8) / 2.0f, f7, f8);
        com.monmmo.client.z.l.a a6 = bm.a(a5, f6, 1.0f, 1.0f, 418.0f, 24.0f);
        Collection collection = new ArrayList(6);
        for (int n3 = 0; n3 < 6; ++n3) {
            int n4 = n3 % 2;
            int n5 = n3 / 2;
            collection.add(bm.a(a5, f6, 8.0f + (float)n4 * 205.0f, 33.0f + (float)n5 * 68.0f, 199.0f, 62.0f));
        }
        List list = (List)collection;
        com.monmmo.client.z.l.a footerRect = bm.a(a5, f6, 8.0f, 239.0f, 404.0f, 24.0f);
        com.monmmo.client.z.l.a a7 = new com.monmmo.client.z.l.a(footerRect.f() - 72.0f * f6, footerRect.b(), 72.0f * f6, footerRect.d());
        return new b(a5, f6, f6 / f2, a6, list, footerRect, a7);
    }

    private final List a(b b2, int n2) {
        if (n2 == 0) {
            return CollectionsKt.emptyList();
        }
        int n3 = this.a(n2);
        float f2 = b2.b();
        float f3 = 132.0f * f2;
        float f4 = 22.0f * f2;
        int n4 = RangesKt.coerceIn((int)this.b.d(), (int)0, (int)5);
        com.monmmo.client.z.l.a a2 = (com.monmmo.client.z.l.a)b2.e().get(n4);
        float f5 = n4 % 2 == 0 ? a2.f() - 24.0f * f2 : a2.a() + 24.0f * f2 - f3;
        float f6 = (float)n3 * f4;
        float f7 = b2.f().e() + 4.0f * f2;
        float f8 = b2.d().b() - 4.0f * f2;
        float f9 = RangesKt.coerceIn((float)a2.e(), (float)(f7 + f6), (float)RangesKt.coerceAtLeast((float)f8, (float)(f7 + f6)));
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n3);
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n5;
            int n6 = n5 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl4 = false;
            collection2.add(new com.monmmo.client.z.l.a(f5, f9 - (float)(n6 + 1) * f4, f3, f4));
        }
        return (List)collection;
    }

    private final void a(l l2, b b2, int n2, List list, db db2) {
        int n3;
        Object object;
        com.monmmo.client.z.l.a a2;
        Pair pair;
        aw aw2 = this.q;
        Pair pair2 = pair = this.i();
        Pair pair3 = pair;
        aw2.a(pair2 != null ? ((Number)pair2.getFirst()).floatValue() : Float.NaN, pair3 != null ? ((Number)pair3.getSecond()).floatValue() : Float.NaN);
        float f2 = b2.b();
        float f3 = db2.G() * b2.c();
        float f4 = db2.H() * b2.c();
        cd.a.a(l2, aw2, b2.a(), b2.d().d() + 1.0f);
        cd.a.a(l2, cd.a.i(), "Party", b2.d().a() + 10.0f * f2, b2.d().b() + (b2.d().d() + l2.b(f3)) / 2.0f + 1.0f, f3);
        boolean bl2 = this.b.b() != bl.f.a && this.b.b() != bl.f.c && this.b.b() != bl.f.f;
        boolean bl3 = this.b.b() == bl.f.c || this.b.b() == bl.f.f;
        Iterator object2 = ((Iterable)b2.e()).iterator();
        int n4 = 0;
        while (object2.hasNext()) {
            boolean bl4;
            int n5 = n4++;
            a2 = (com.monmmo.client.z.l.a)object2.next();
            object = this.party.a(n5);
            if (object == null) {
                l2.b(aw2.a(0.0f, 0.0f, 0.0f, 0.25f), a2.a(), a2.b(), a2.c(), a2.d());
                cd.a(cd.a, l2, a2, 0.0f, aw2.a(1.0f, 1.0f, 1.0f, 0.06f), 0.0f, 16, null);
                continue;
            }
            boolean bl5 = bl4 = this.r.isEmpty() && aw2.a(a2);
            n3 = bl2 ? (n5 == this.b.d() ? 1 : 0) : (n5 == n2 ? 1 : 0);
            bz.a.a(l2, aw2, a2, bl4, n3 != 0, !((jd)object).q() && ((jd)object).h() <= 0, bl3 && n5 == this.b.d());
            this.a(l2, aw2, a2, (jd)object, f2, f3, f4);
        }
        String footerMsg = l2.a(this.b.j(), RangesKt.coerceAtLeast((float)(b2.g().a() - b2.f().a() - 8.0f * f2), (float)0.0f), f4);
        cd.a.a(l2, cd.a.i(), footerMsg, b2.f().a() + 2.0f * f2, b2.f().b() + (b2.f().d() + l2.b(f4)) / 2.0f, f4);
        cd.a(cd.a, l2, aw2, b2.g(), aw2.a(b2.g()), false, false, 32, null);
        String string = "Back";
        cd.a.a(l2, cd.a.i(), string, b2.g().a() + (b2.g().c() - l2.a(string, f4)) / 2.0f, b2.g().b() + (b2.g().d() + l2.b(f4)) / 2.0f, f4);
        if (!((Collection)list).isEmpty() && !((Collection)this.r).isEmpty()) {
            IntRange intRange = this.b(list.size());
            a2 = (com.monmmo.client.z.l.a)CollectionsKt.first((List)this.r);
            object = (com.monmmo.client.z.l.a)CollectionsKt.last((List)this.r);
            com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() - 3.0f * f2, ((com.monmmo.client.z.l.a)object).b() - 3.0f * f2, a2.c() + 6.0f * f2, a2.e() - ((com.monmmo.client.z.l.a)object).b() + 6.0f * f2);
            l2.b(aw2.a(0.0f, 0.0f, 0.0f, 0.35f), a3.a() + 3.0f * f2, a3.b() - 3.0f * f2, a3.c(), a3.d());
            l2.b(cd.a.a(), a3.a(), a3.b(), a3.c(), a3.d());
            l2.b(cd.a.b(), a3.a() + 1.0f, a3.b() + 1.0f, a3.c() - 2.0f, a3.d() - 2.0f);
            n3 = intRange.getFirst();
            int n6 = intRange.getLast();
            int n7 = 0;
            if (n3 <= n6) {
                for (int n8 = n3; n8 <= n6; ++n8) {
                    int n9 = n7++;
                    com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)CollectionsKt.getOrNull((List)this.r, (int)n9);
                    if (a4 == null) continue;
                    com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a4.a(), a4.b() + f2, a4.c(), a4.d() - 2.0f * f2);
                    boolean bl6 = n8 == this.b.e();
                    cd.a(cd.a, l2, aw2, a5, aw2.a(a4), bl6, false, 32, null);
                    String string2 = l2.a(this.a((String)list.get(n8)), a5.c() - 12.0f * f2, f4);
                    cd.a.a(l2, cd.a.i(), string2, a5.a() + 6.0f * f2, a5.b() + (a5.d() + l2.b(f4)) / 2.0f, f4);
                }
            }
            if (list.size() > this.r.size()) {
                float f5 = a2.e() - ((com.monmmo.client.z.l.a)object).b();
                float f6 = f5 * (float)this.r.size() / (float)list.size();
                float f7 = a2.e() - f5 * ((float)this.t / (float)list.size()) - f6;
                l2.b(cd.a.g(), a3.a() + 1.0f, f7, 2.0f * f2, f6);
            }
        }
    }

    private final void aDirectPopup(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera, com.monmmo.client.z.l.a a2, List list, db db2) {
        l l2 = this.A;
        if (l2 == null) {
            l2 = new l(bitmapFont);
            this.A = l2;
        }
        this.o = false;
        this.p = null;
        this.n = a2;
        aw aw2 = this.q;
        Pair pair = this.i();
        aw2.a(pair != null ? ((Number)pair.getFirst()).floatValue() : Float.NaN, pair != null ? ((Number)pair.getSecond()).floatValue() : Float.NaN);

        float baseG = db.a.a().G() > 0.0f ? db.a.a().G() : 1.0f;
        float s = RangesKt.coerceIn((float)(db2.G() / baseG), (float)0.95f, (float)1.25f);
        float hdrScale = 1.04f * s;
        float txtScale = 0.98f * s;
        float hdrH = 32.0f * s;
        float rowH = 30.0f * s;
        float pad = 6.0f * s;

        jd mon = this.b.i();
        String hdrTitle;
        if (mon != null && this.b.b() == bl.f.b) {
            hdrTitle = mon.q() ? "Pokemon Egg" : (this.d.a(mon) + "  Lv." + mon.g());
        } else {
            hdrTitle = this.b.j();
        }
        boolean isWarn = hdrTitle.contains("Can't") || hdrTitle.contains("Not enough") || hdrTitle.contains("nowhere");

        float maxW = Math.max(194.0f * s, l2.a(hdrTitle, hdrScale) + 28.0f * s);
        for (Object itemObj : list) {
            String itemStr = this.a(String.valueOf(itemObj));
            maxW = Math.max(maxW, l2.a(itemStr, txtScale) + 34.0f * s);
        }
        float popupW = Math.min(maxW, Math.max(200.0f * s, a2.c() * 0.42f));

        IntRange intRange = this.b(list.size());
        int visCount = list.isEmpty() ? 0 : Math.max(1, intRange.getLast() - intRange.getFirst() + 1);
        float popupH = hdrH + (float)visCount * rowH + pad * 2.0f;

        float ax = cc.popupAnchorX;
        float ay = cc.popupAnchorY;
        float px = !Float.isNaN(ax) ? ax - 10.0f * s - popupW : a2.f() - popupW - 220.0f * s;
        px = RangesKt.coerceIn((float)px, (float)10.0f, (float)Math.max(10.0f, a2.c() - popupW - 10.0f));
        float py = !Float.isNaN(ay) ? ay - popupH : a2.b() + (a2.d() - popupH) / 2.0f;
        py = RangesKt.coerceIn((float)py, (float)10.0f, (float)Math.max(10.0f, a2.d() - popupH - 10.0f));

        com.monmmo.client.z.l.a popupRect = new com.monmmo.client.z.l.a(px, py, popupW, popupH);
        this.k = popupRect;
        this.l = popupRect;
        this.s = rowH;

        ArrayList<com.monmmo.client.z.l.a> rects = new ArrayList<com.monmmo.client.z.l.a>(visCount);
        float topY = popupRect.e() - hdrH - pad;
        for (int i2 = 0; i2 < visCount; ++i2) {
            rects.add(new com.monmmo.client.z.l.a(px + pad, topY - (float)(i2 + 1) * rowH + 1.5f * s, popupW - pad * 2.0f, rowH - 3.0f * s));
        }
        this.r = rects;

        // Outer Dark Glass panel
        l2.a(new Color(0.071f, 0.086f, 0.165f, 0.96f), new Color(0.475f, 0.498f, 0.627f, 0.90f), popupRect.a(), popupRect.b(), popupRect.c(), popupRect.d(), 10.0f, 1.35f);
        // Header strip
        l2.a(new Color(0.118f, 0.133f, 0.251f, 0.96f), new Color(0.475f, 0.498f, 0.627f, 0.25f), px + 2.0f, popupRect.e() - hdrH, popupW - 4.0f, hdrH - 2.0f, 8.0f, 0.8f);
        l2.b(new Color(0.475f, 0.498f, 0.627f, 0.30f), px + 6.0f, popupRect.e() - hdrH, popupW - 12.0f, 1.0f);

        String clippedHdr = l2.a(hdrTitle, popupW - 20.0f * s, hdrScale);
        Color hdrColor = isWarn ? new Color(0.988f, 0.647f, 0.647f, 1.0f) : new Color(0.890f, 0.855f, 1.000f, 1.0f);
        l2.a(hdrColor, clippedHdr, px + 11.0f * s, popupRect.e() - (hdrH - l2.b(hdrScale)) / 2.0f, hdrScale);

        if (!list.isEmpty()) {
            int firstIdx = intRange.getFirst();
            int lastIdx = intRange.getLast();
            int rowIdx = 0;
            for (int n8 = firstIdx; n8 <= lastIdx; ++n8) {
                com.monmmo.client.z.l.a rowRect = (com.monmmo.client.z.l.a)CollectionsKt.getOrNull((List)rects, (int)rowIdx);
                if (rowRect != null) {
                    boolean hovered = aw2.a(rowRect);
                    boolean selected = n8 == this.b.e();
                    boolean active = hovered || selected;
                    String rawLabel = String.valueOf(list.get(n8));
                    boolean isCancel = "CANCEL".equalsIgnoreCase(rawLabel);
                    if (active) {
                        l2.a(new Color(0.243f, 0.192f, 0.408f, 0.92f), new Color(0.741f, 0.604f, 1.000f, 0.95f), rowRect.a(), rowRect.b(), rowRect.c(), rowRect.d(), 7.0f, 1.15f);
                        l2.b(new Color(0.741f, 0.604f, 1.000f, 1.0f), rowRect.a() + 2.0f, rowRect.b() + 4.0f * s, 2.5f * s, rowRect.d() - 8.0f * s);
                    } else if (rowIdx > 0) {
                        l2.b(new Color(0.475f, 0.498f, 0.627f, 0.16f), rowRect.a() + 4.0f, rowRect.e() + 1.0f, rowRect.c() - 8.0f, 1.0f);
                    }
                    String niceLabel = l2.a(this.a(rawLabel), rowRect.c() - 22.0f * s, txtScale);
                    Color txtColor = active ? new Color(0.980f, 0.960f, 1.000f, 1.0f) : (isCancel ? new Color(0.580f, 0.639f, 0.722f, 1.0f) : new Color(0.886f, 0.910f, 0.941f, 1.0f));
                    l2.a(txtColor, niceLabel, rowRect.a() + 11.0f * s, rowRect.b() + (rowRect.d() + l2.b(txtScale)) / 2.0f, txtScale);
                }
                ++rowIdx;
            }
            if (list.size() > rects.size()) {
                float trackH = (float)visCount * rowH - 8.0f * s;
                float thumbH = Math.max(12.0f * s, trackH * (float)rects.size() / (float)list.size());
                float thumbY = topY - 4.0f * s - trackH * ((float)this.t / (float)list.size()) - thumbH;
                l2.b(new Color(0.741f, 0.604f, 1.000f, 0.75f), popupRect.f() - 4.0f * s, thumbY, 2.5f * s, thumbH);
            }
        }
        l2.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    private final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, jd jd2, float f2, float f3, float f4) {
        float f5;
        String string;
        Texture texture = com.monmmo.client.z.m.a(this.d, jd2.d(), false, 2, null);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + 2.0f * f2, a2.b() + 2.0f * f2, 58.0f * f2, a2.d() - 4.0f * f2);
        float f6 = Math.min(a3.c(), a3.d());
        float f7 = f6 >= 32.0f ? (float)Math.floor(f6 / 32.0f) * 32.0f : f6;
        l2.a(texture, a3.a() + (a3.c() - f7) / 2.0f, a3.b() + (a3.d() - f7) / 2.0f + 2.0f * f2, f7, f7);
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.f() + 4.0f * f2, a2.b() + 5.0f * f2, a2.f() - a3.f() - 10.0f * f2, a2.d() - 10.0f * f2);
        float f8 = a4.d() / 3.0f;
        float f9 = a4.e() - (f8 - l2.b(f3)) / 2.0f;
        String string2 = jd2.q() ? "" : "Lv. " + jd2.g();
        float f10 = ((CharSequence)string2).length() == 0 ? 0.0f : l2.a(string2, f4);
        if (((CharSequence)string2).length() > 0) {
            cd.a.a(l2, cd.a.i(), string2, a4.f() - f10, a4.e() - (f8 - l2.b(f4)) / 2.0f, f4);
        }
        int n2 = jd2.q() ? -1 : this.d.c(jd2);
        String string3 = n2 == 0 ? "M" : (n2 == 1 ? "F" : "");
        float f11 = ((CharSequence)string3).length() == 0 ? 0.0f : l2.a(string3, f4) + 4.0f * f2;
        float f12 = a4.a();
        if (jd2.o()) {
            cd.a.a(l2, cd.a.l(), "*", f12, f9, f3);
            f12 += l2.a("* ", f3);
        }
        String string4 = l2.a(this.d.a(jd2), RangesKt.coerceAtLeast((float)(a4.f() - f10 - 6.0f * f2 - f11 - f12), (float)0.0f), f3);
        cd.a.a(l2, cd.a.i(), string4, f12, f9, f3);
        if (((CharSequence)string3).length() > 0) {
            cd.a.a(l2, n2 == 0 ? cd.a.m() : cd.a.n(), string3, f12 + l2.a(string4, f3) + 4.0f * f2, a4.e() - (f8 - l2.b(f4)) / 2.0f, f4);
        }
        if (jd2.q()) {
            return;
        }
        Integer n3 = this.d.f(jd2);
        int n4 = jd2.h();
        Object object = n3;
        if (object == null) {
            object = "?";
        }
        String string5 = n4 + "/" + object;
        float f13 = l2.a("999/999", f4);
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a4.a(), a4.b() + f8, a4.c(), f8);
        float f14 = 7.0f * f2;
        com.monmmo.client.z.l.a a6 = new com.monmmo.client.z.l.a(a5.a(), a5.b() + (a5.d() - f14) / 2.0f, RangesKt.coerceAtLeast((float)(a5.c() - f13 - 6.0f * f2), (float)0.0f), f14);
        bz.a.a(l2, aw2, a6, n3 != null && n3 > 0 ? Float.valueOf((float)jd2.h() / (float)n3.intValue()) : null, f2);
        cd.a.a(l2, cd.a.i(), string5, a4.f() - l2.a(string5, f4), a5.b() + (a5.d() + l2.b(f4)) / 2.0f, f4);
        com.monmmo.client.z.l.a a7 = new com.monmmo.client.z.l.a(a4.a(), a4.b(), a4.c(), f8);
        float f15 = a7.a();
        String string6 = com.monmmo.client.z.l.z.a.a(jd2.i());
        if (string6 == null) {
            string6 = jd2.h() <= 0 ? "FNT" : null;
        }
        if ((string = string6) != null) {
            f5 = f4 * 0.85f;
            float f16 = l2.b(f5) + 6.0f * f2;
            f15 += bz.a.a(l2, aw2, string, f15, a7.b() + (a7.d() + f16) / 2.0f, f5, f2) + 5.0f * f2;
        }
        if (jd2.j() != 0) {
            Texture texture2;
            f5 = RangesKt.coerceAtMost((float)(a7.d() + 2.0f * f2), (float)(16.0f * f2));
            Texture texture3 = this.d.l(jd2.j());
            if (texture3 == null) {
                texture3 = this.d.d().b("party/marker-item");
            }
            if ((texture2 = texture3) != null) {
                l2.a(texture2, f15, a7.b() + (a7.d() - f5) / 2.0f, f5, f5);
            }
            String string7 = l2.a(this.d.f(jd2.j()), RangesKt.coerceAtLeast((float)(a7.f() - (f15 += f5 + 3.0f * f2)), (float)0.0f), f4);
            cd.a.a(l2, cd.a.j(), string7, f15, a7.b() + (a7.d() + l2.b(f4)) / 2.0f, f4);
        }
    }

    private final String a(String string) {
        String string2;
        String string3 = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
        if (!Intrinsics.areEqual((Object)string, (Object)string3)) {
            string2 = string;
        } else {
            String string4 = string.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"");
            char[] cArray = new char[]{' '};
            string2 = CollectionsKt.joinToString$default((Iterable)StringsKt.split$default((CharSequence)string4, (char[])cArray, (boolean)false, (int)0, (int)6, null), (CharSequence)" ", null, null, (int)0, null, sArg -> bm.b((String)sArg), (int)30, null);
        }
        return string2;
    }

    private final Pair i() {
        if (Gdx.input == null) {
            return null;
        }
        if (Gdx.graphics == null) {
            return null;
        }
        return TuplesKt.to((Object)Float.valueOf(cy.a.f()), (Object)Float.valueOf(cy.a.d() - (float)cy.a.g()));
    }

    private final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2, int n2) {
        b bObj = this.p;
        if (bObj != null && bObj.e() != null) {
            return (com.monmmo.client.z.l.a)bObj.e().get(n2);
        }
        return this.o ? at.a.fieldCard(a2, n2) : com.monmmo.client.z.b.t.a.a(a2, n2);
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        b bObj = this.p;
        if (bObj != null && bObj.g() != null) {
            return bObj.g();
        }
        if (this.o) {
            return at.a.fieldBack(a2);
        }
        com.monmmo.client.z.l.a a3 = com.monmmo.client.z.b.t.a.a(a2, (com.monmmo.client.z.b.t.a)com.monmmo.client.z.b.t.a.class.getEnumConstants()[2], true, false);
        Intrinsics.checkNotNull((Object)a3);
        return a3;
    }

    private static final db j() {
        return db.a.a();
    }

    private static final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return a2;
    }

    private static final boolean k() {
        return true;
    }

    private static final boolean l() {
        return true;
    }

    private static final com.monmmo.client.z.l.a p(bm bm2) {
        return bm2.l;
    }

    private static final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, float f2, float f3, float f4, float f5, float f6) {
        return new com.monmmo.client.z.l.a(a2.a() + f3 * f2, a2.e() - (f4 + f6) * f2, f5 * f2, f6 * f2);
    }

    private static final CharSequence b(String string) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        String string3 = string;
        if (((CharSequence)string3).length() > 0) {
            char c2 = string3.charAt(0);
            StringBuilder stringBuilder = new StringBuilder();
            int n2 = 0;
            String string4 = String.valueOf(c2);
            Intrinsics.checkNotNull((Object)string4);
            String string5 = string4.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"");
            StringBuilder stringBuilder2 = stringBuilder.append((Object)string5);
            String string6 = string3;
            n2 = 1;
            String string7 = string6.substring(n2);
            Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"");
            string2 = stringBuilder2.append(string7).toString();
        } else {
            string2 = string3;
        }
        return string2;
    }

    private static final class a {
        private a() {
        }

        public final Color a(int n2) {
            return new Color((float)(n2 >> 16 & 0xFF) / 255.0f, (float)(n2 >> 8 & 0xFF) / 255.0f, (float)(n2 & 0xFF) / 255.0f, 1.0f);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class b {
        private final com.monmmo.client.z.l.a a;
        private final float b;
        private final float c;
        private final com.monmmo.client.z.l.a d;
        private final List e;
        private final com.monmmo.client.z.l.a f;
        private final com.monmmo.client.z.l.a g;

        public b(com.monmmo.client.z.l.a a2, float f2, float f3, com.monmmo.client.z.l.a a3, List list, com.monmmo.client.z.l.a a4, com.monmmo.client.z.l.a a5) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            Intrinsics.checkNotNullParameter((Object)a3, (String)"");
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            Intrinsics.checkNotNullParameter((Object)a4, (String)"");
            Intrinsics.checkNotNullParameter((Object)a5, (String)"");
            this.a = a2;
            this.b = f2;
            this.c = f3;
            this.d = a3;
            this.e = list;
            this.f = a4;
            this.g = a5;
        }

        public final com.monmmo.client.z.l.a a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final float c() {
            return this.c;
        }

        public final com.monmmo.client.z.l.a d() {
            return this.d;
        }

        public final List e() {
            return this.e;
        }

        public final com.monmmo.client.z.l.a f() {
            return this.f;
        }

        public final com.monmmo.client.z.l.a g() {
            return this.g;
        }

        public String toString() {
            return "PokeLayout(window=" + this.a + ", u=" + this.b + ", text=" + this.c + ", bar=" + this.d + ", plates=" + this.e + ", footer=" + this.f + ", back=" + this.g + ")";
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = n2 * 31 + Float.hashCode(this.b);
            n2 = n2 * 31 + Float.hashCode(this.c);
            n2 = n2 * 31 + this.d.hashCode();
            n2 = n2 * 31 + ((Object)this.e).hashCode();
            n2 = n2 * 31 + this.f.hashCode();
            n2 = n2 * 31 + this.g.hashCode();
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
            if (Float.compare(this.b, b2.b) != 0) {
                return false;
            }
            if (Float.compare(this.c, b2.c) != 0) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.d, (Object)b2.d)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.e, (Object)b2.e)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.f, (Object)b2.f)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.g, (Object)b2.g);
        }
    }

    public static final class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[bl.f.values().length];
            try {
                nArray[bl.f.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[bl.f.c.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[bl.f.f.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}

