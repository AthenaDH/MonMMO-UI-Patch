/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.InputAdapter
 *  com.badlogic.gdx.InputProcessor
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.monmmo.client.ab.ej;
import com.monmmo.client.ab.jc;
import com.monmmo.client.ab.jd;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.bt;
import com.monmmo.client.z.cy;
import com.monmmo.client.z.g.ak;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.bc;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.bz;
import com.monmmo.client.z.g.cd;
import com.monmmo.client.z.g.cm;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.de;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dv;
import com.monmmo.client.z.g.ed;
import com.monmmo.client.z.g.ev;
import com.monmmo.client.z.g.ew;
import com.monmmo.client.z.g.ex;
import com.monmmo.client.z.g.fd;
import com.monmmo.client.z.g.fi;
import com.monmmo.client.z.g.k;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.z;
import com.monmmo.client.z.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class cc {
    public static final b a = new b(null);
    public static volatile float popupAnchorX = Float.NaN;
    public static volatile float popupAnchorY = Float.NaN;
    private final jc b;
    private final m c;
    private final bs d;
    private final bt.a e;
    private final ej f;
    private db g;
    private ex h;
    private db i;
    private boolean j;
    private final Map k;
    private ew l;
    private Function2 m;
    private Function0 n;
    private com.monmmo.client.z.l.a o;
    private final fd p;
    private Function1 q;
    private Function1 r;
    private Function3 s;
    private final dv t;
    private l u;
    private final bc v;
    private com.monmmo.client.z.l.a w;
    private com.monmmo.client.z.l.a x;
    private boolean y;
    private boolean z;
    private ev A;
    private Function3 B;
    private Function1 C;
    private Function1 D;
    private List E;
    private float F;
    private float G;
    private boolean H;
    private int I;
    private float J;
    private float K;
    private float L;
    private List M;
    private List N;
    private ed.b O;
    private List P;
    private final aw Q;
    private final Color R;
    private final InputProcessor S;
    private boolean partyBottomResize;
    private float partyStartY;
    private float partyStartH;
    private float partyStartTop;
    private float partyCustomH = -1.0f;
    private boolean partySizeLoaded;
    private com.monmmo.client.z.l.a footerRect;

    public cc(jc jc2, m m2, bs bs2, bt.a a2, ej ej2, db db2) {
        Intrinsics.checkNotNullParameter((Object)jc2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)ej2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        this.b = jc2;
        this.c = m2;
        MinimapWidget.setAssetTables(m2);
        this.d = bs2;
        this.e = a2;
        this.f = ej2;
        this.g = db2;
        this.h = ex.a.a();
        this.i = this.h.a(db2);
        Iterable iterable = (Iterable)ew.d();
        Map map = new LinkedHashMap();
        cc cc2 = this;
        boolean bl = false;
        for (Object t : iterable) {
            ew ew2 = (ew)((Object)t);
            Object t2 = t;
            Map map2 = map;
            boolean bl2 = false;
            bh.a a3 = new bh.a(2000.0f, 440.0f, 296.0f, 0.0f);
            map2.put(t2, a3);
        }
        this.k = map;
        this.l = ew.a.a();
        this.p = new fd(0.0f, 1, null);
        this.t = new dv("party-rail");
        this.v = new bc();
        this.A = ev.a.a();
        this.C = arg_0 -> cc.a(this, (jd)arg_0);
        this.D = arg_0 -> cc.b(this, (jd)arg_0);
        this.E = CollectionsKt.emptyList();
        this.M = CollectionsKt.emptyList();
        this.N = CollectionsKt.emptyList();
        this.P = CollectionsKt.emptyList();
        this.Q = new aw();
        this.R = cd.a.a(0x202020);
        this.S = (InputProcessor)new InputAdapter(){

            public boolean touchDown(int n, int n2, int n3, int n4) {
                int n5;
                List list;
                if (WindowOcclusion.covers(n, n2)) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = cc.this.x;
                float gw = Gdx.graphics != null && Gdx.graphics.getWidth() > 0 ? com.monmmo.client.z.cy.a.e() : (a2 != null ? a2.c() : 1280.0f);
                float gh = Gdx.graphics != null && Gdx.graphics.getHeight() > 0 ? com.monmmo.client.z.cy.a.d() : (a2 != null ? a2.d() : 720.0f);
                float vpW = a2 != null ? a2.c() : gw;
                float vpH = a2 != null ? a2.d() : gh;
                float uiX = (float)n * (vpW / gw);
                float uiY = (gh - (float)n2) * (vpH / gh);
                if (da.handleHudTouchDown(uiX, uiY, n4)) {
                    return true;
                }
                if (MinimapWidget.handleTouchDown(uiX, uiY, n3, n4)) {
                    return true;
                }
                if (!cc.this.b()) {
                    return false;
                }
                if (a2 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = a2;
                if (cc.this.m()) {
                    return cc.this.a(n, a3.d() - (float)n2, n4);
                }
                com.monmmo.client.z.l.a a4 = cc.this.l();
                if (a4 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a5 = a4;
                float f = n;
                float f2 = a3.d() - (float)n2;
                // The footer's gear (Party & followers settings) sits inside the bottom resize strip:
                // test it first, or the click starts a resize and the settings never open.
                com.monmmo.client.z.l.a gear = cc.this.o;
                com.monmmo.client.z.l.a foot = cc.this.footerRect;
                float edge = cc.this.i.D();
                boolean onFooter = foot != null && f >= foot.a() && f <= foot.f() && f2 <= foot.e() && f2 >= foot.b() + edge;
                if (cc.this.f() != null && n4 == 0 && ((gear != null && gear.a(f, f2)) || onFooter)) {
                    cc.this.p.g();
                    cc.this.f().invoke();
                    return true;
                }
                float f3 = cc.this.i.D();
                if (f2 >= a5.b() - f3 && f2 <= a5.e() + f3) {
                    boolean bl;
                    boolean bl2 = f >= a5.a() - f3 && f <= a5.a() + f3;
                    boolean bl3 = bl = f >= a5.f() - f3 && f <= a5.f() + f3;
                    // The bottom strip (padding + the grabber bar drawn in it) resizes the height, not just the 1-2 px edge.
                    // With the followers footer shown, only the panel's bottom edge resizes (the footer row is a button).
                    float bottomZone = cc.this.f() != null ? f3 : Math.max(f3, cc.this.i.d() + cc.this.z());
                    boolean onBottom = f >= a5.a() - f3 && f <= a5.f() + f3 && f2 >= a5.b() - f3 && f2 <= a5.b() + bottomZone;
                    if ((bl2 || bl || onBottom) && !HudLayout.isPinned("party")) {
                        if (onBottom && !HudLayout.hasPosition("party")) {
                            // keep the top edge where it is so dragging down makes the panel longer
                            HudLayout.setPosition("party", a5.a(), a5.e());
                        }
                        cc.this.I = bl2 ? -1 : (bl ? 1 : 0);
                        cc.this.partyBottomResize = onBottom;
                        cc.this.H = false;
                        cc.this.J = f;
                        cc.this.K = a5.c();
                        cc.this.L = a5.a();
                        cc.this.partyStartY = f2;
                        cc.this.partyStartH = a5.d();
                        cc.this.partyStartTop = a5.e();
                        return true;
                    }
                }
                if (!a5.a(f, f2)) {
                    cc.this.p.g();
                    return false;
                }
                com.monmmo.client.z.l.a a6 = cc.this.o;
                if (a6 != null) {
                    com.monmmo.client.z.l.a a7 = a6;
                    cc cc2 = cc.this;
                    com.monmmo.client.z.l.a a8 = a7;
                    boolean bl = false;
                    if (a8.a(f, f2)) {
                        cc2.p.g();
                        Function0 function0 = cc2.f();
                        if (function0 != null) {
                            function0.invoke();
                        }
                        return true;
                    }
                }
                if (!((Collection)(list = cc.this.b.b())).isEmpty() && (n5 = cc.this.a(a5, f, f2)) >= 0) {
                    switch (n4) {
                        case 1: return cc.this.b(n5);
                        case 0: {
                            cc.this.p.a(n5, ((jd)list.get(n5)).a(), f, f2);
                            return true;
                        }
                        default: return true;
                    }
                }
                if (HudLayout.isPinned("party")) return true;
                HudLayout.beginMove("party", uiX, uiY, n3, n4);
                return true;
            }

            public boolean touchDragged(int n, int n2, int n3) {
                com.monmmo.client.z.l.a vpRect = cc.this.x;
                float gw = Gdx.graphics != null && Gdx.graphics.getWidth() > 0 ? com.monmmo.client.z.cy.a.e() : (vpRect != null ? vpRect.c() : 1280.0f);
                float gh = Gdx.graphics != null && Gdx.graphics.getHeight() > 0 ? com.monmmo.client.z.cy.a.d() : (vpRect != null ? vpRect.d() : 720.0f);
                float vpW = vpRect != null ? vpRect.c() : gw;
                float vpH = vpRect != null ? vpRect.d() : gh;
                if (MinimapWidget.handleTouchDragged((float)n * (vpW / gw), (gh - (float)n2) * (vpH / gh))) {
                    return true;
                }
                if (!cc.this.b()) {
                    return false;
                }
                if (cc.this.p.f()) {
                    com.monmmo.client.z.l.a a2 = cc.this.x;
                    if (a2 == null) {
                        return true;
                    }
                    com.monmmo.client.z.l.a a3 = a2;
                    cc.this.p.a((float)n, a3.d() - (float)n2);
                    return true;
                }
                if (cc.this.m()) {
                    return false;
                }
                if (cc.this.I != 0 || cc.this.partyBottomResize) {
                    bh.a cur = cc.this.d();
                    if (cc.this.I != 0) {
                        float f = (float)n - cc.this.J;
                        float minW = cc.this.a(180.0f);
                        if (cc.this.I > 0) {
                            cc.this.a(cur.a(cur.a(), cur.b(), RangesKt.coerceAtLeast((float)(cc.this.K + f), (float)minW) / cc.this.h.c(), cur.d()));
                        } else {
                            float f3 = RangesKt.coerceAtLeast((float)(cc.this.K - f), (float)minW);
                            float newX = cc.this.L + (cc.this.K - f3);
                            cc.this.a(cur.a(newX, cur.b(), f3 / cc.this.h.c(), cur.d()));
                            if (HudLayout.hasPosition("party")) {
                                HudLayout.setPosition("party", newX, cc.this.partyStartTop);
                            }
                        }
                    }
                    if (cc.this.partyBottomResize) {
                        com.monmmo.client.z.l.a a4 = cc.this.x;
                        float gh2 = Gdx.graphics != null && Gdx.graphics.getHeight() > 0 ? com.monmmo.client.z.cy.a.d() : (a4 != null ? a4.d() : 720.0f);
                        float fy = a4 != null ? a4.d() - (float)n2 : gh2 - (float)n2;
                        float maxH = a4 != null ? Math.max(220.0f, a4.d() * 0.85f) : 620.0f;
                        cc.this.partyCustomH = RangesKt.coerceIn(cc.this.partyStartH + (cc.this.partyStartY - fy), cc.this.a(150.0f), maxH);
                    }
                    return true;
                }
                if (!cc.this.H) {
                    return false;
                }
                com.monmmo.client.z.l.a a4 = cc.this.x;
                if (a4 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a5 = a4;
                bh.a cur = cc.this.d();
                cc.this.a(cur.a((float)n - cc.this.F, a5.d() - (float)n2 - cc.this.G, cur.c(), cur.d()));
                return true;
            }

            public boolean touchUp(int n, int n2, int n3, int n4) {
                if (MinimapWidget.handleTouchUp(n4)) {
                    return true;
                }
                block19: {
                    if (!cc.this.b()) {
                        return false;
                    }
                    if (cc.this.p.f()) {
                        fd.b b2;
                        boolean bl;
                        if (n4 != 0) {
                            return true;
                        }
                        com.monmmo.client.z.l.a a2 = cc.this.x;
                        int n5 = a2 != null ? cc.this.b(n, a2.d() - (float)n2) : -1;
                        int n6 = cc.this.p.a();
                        jd jd2 = (jd)CollectionsKt.getOrNull((List)cc.this.b.b(), (int)n6);
                        long l2 = jd2 != null ? jd2.a() : -1L;
                        boolean bl2 = bl = cc.this.m() && cc.this.p.c() && n5 == n6 && l2 == cc.this.p.b();
                        if (a2 != null && !cc.this.m() && cc.this.p.c() && n5 < 0 && l2 == cc.this.p.b()) {
                            Function3 function3 = cc.this.h();
                            boolean bl3 = function3 != null ? ((Boolean)function3.invoke((Object)Float.valueOf(n), (Object)Float.valueOf(a2.d() - (float)n2), (Object)l2)).booleanValue() : false;
                            if (bl3) {
                                cc.this.p.g();
                                return true;
                            }
                        }
                        if ((b2 = cc.this.p.a(n5, l2)) instanceof fd.b.b) {
                            int slotIdx = ((fd.b.b)b2).a();
                            if (cc.this.r != null) {
                                cc.this.b(slotIdx);
                            } else {
                                Function1 function1 = cc.this.g();
                                if (function1 != null) {
                                    function1.invoke((Object)slotIdx);
                                }
                            }
                        } else if (b2 instanceof fd.b.d) {
                            cc.this.a(((fd.b.d)b2).a(), ((fd.b.d)b2).b());
                        } else if (Intrinsics.areEqual((Object)b2, (Object)fd.b.a.a)) {
                            if (bl) {
                                if (cc.this.r != null) {
                                    cc.this.b(n6);
                                } else {
                                    Function1 function1 = cc.this.g();
                                    if (function1 != null) {
                                        function1.invoke((Object)n6);
                                    }
                                }
                            }
                        } else if (!Intrinsics.areEqual((Object)b2, (Object)fd.b.c.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return true;
                    }
                    if (cc.this.m()) {
                        return false;
                    }
                    if (cc.this.I != 0 || cc.this.partyBottomResize) {
                        cc.this.I = 0;
                        cc.this.partyBottomResize = false;
                        HudLayout.setSize("party", cc.this.d().c(), cc.this.partyCustomH);
                        Function2 function2 = cc.this.e();
                        if (function2 != null) {
                            function2.invoke((Object)cc.this.c(), (Object)cc.this.d());
                        }
                        return true;
                    }
                    if (!cc.this.H) {
                        return false;
                    }
                    cc.this.H = false;
                    Function2 function2 = cc.this.e();
                    if (function2 == null) break block19;
                    function2.invoke((Object)cc.this.c(), (Object)cc.this.d());
                }
                return true;
            }

            public boolean mouseMoved(int n, int n2) {
                com.monmmo.client.z.l.a vpRect = cc.this.x;
                float gw = Gdx.graphics != null && Gdx.graphics.getWidth() > 0 ? com.monmmo.client.z.cy.a.e() : (vpRect != null ? vpRect.c() : 1280.0f);
                float gh = Gdx.graphics != null && Gdx.graphics.getHeight() > 0 ? com.monmmo.client.z.cy.a.d() : (vpRect != null ? vpRect.d() : 720.0f);
                float vpW = vpRect != null ? vpRect.c() : gw;
                float vpH = vpRect != null ? vpRect.d() : gh;
                float uiX = (float)n * (vpW / gw);
                float uiY = (gh - (float)n2) * (vpH / gh);
                da.handleHudMouseMoved(uiX, uiY);
                MinimapWidget.handleMouseMoved(uiX, uiY);
                return false;
            }

            public boolean scrolled(float f, float f2) {
                com.monmmo.client.z.l.a vpRect = cc.this.x;
                float gw = Gdx.graphics != null && Gdx.graphics.getWidth() > 0 ? (float)Gdx.graphics.getWidth() : (vpRect != null ? vpRect.c() : 1280.0f);
                float gh = Gdx.graphics != null && Gdx.graphics.getHeight() > 0 ? (float)Gdx.graphics.getHeight() : (vpRect != null ? vpRect.d() : 720.0f);
                float vpW = vpRect != null ? vpRect.c() : gw;
                float vpH = vpRect != null ? vpRect.d() : gh;
                if (Gdx.input != null && !WindowOcclusion.coversPointer()) {
                    float uiX = (float)Gdx.input.getX() * (vpW / gw);
                    float uiY = (gh - (float)Gdx.input.getY()) * (vpH / gh);
                    if (MinimapWidget.handleScrolled(uiX, uiY, f2)) {
                        return true;
                    }
                }
                return false;
            }
        };
    }

    public /* synthetic */ cc(jc jc2, m m2, bs bs2, bt.a a2, ej ej2, db db2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x20) != 0) {
            db2 = db.a.a();
        }
        this(jc2, m2, bs2, a2, ej2, db2);
    }

    public final ex a() {
        return this.h;
    }

    public final void a(ex ex2) {
        Intrinsics.checkNotNullParameter((Object)((Object)ex2), (String)"");
        this.h = ex2;
        this.v();
    }

    private final void v() {
        this.i = this.h.a(this.g);
    }

    public final boolean b() {
        return this.j;
    }

    public final void a(boolean bl) {
        this.j = bl;
    }

    public final ew c() {
        return this.l;
    }

    public final void a(ew ew2) {
        Intrinsics.checkNotNullParameter((Object)((Object)ew2), (String)"");
        this.l = ew2;
    }

    public final bh.a d() {
        return (bh.a)MapsKt.getValue((Map)this.k, (Object)((Object)this.l));
    }

    private final void a(bh.a a2) {
        this.k.put(this.l, a2);
    }

    public final Function2 e() {
        return this.m;
    }

    public final void a(Function2 function2) {
        this.m = function2;
    }

    public final Function0 f() {
        return this.n;
    }

    public final void a(Function0 function0) {
        this.n = function0;
    }

    public final Function1 g() {
        return this.q;
    }

    public final void a(Function1 function1) {
        this.q = function1;
    }

    public final void b(Function1 function1) {
        this.r = function1;
    }

    private final boolean b(int n) {
        if (this.y) {
            for (Object eObj : this.E) {
                a oa = (a)eObj;
                if (oa.a() == n) {
                    com.monmmo.client.z.l.a orRect = oa.e();
                    popupAnchorX = orRect.a();
                    popupAnchorY = orRect.e();
                    break;
                }
            }
        } else if (this.w != null) {
            com.monmmo.client.z.l.a cRect = (com.monmmo.client.z.l.a)CollectionsKt.getOrNull((List)this.f(this.w), (int)n);
            if (cRect != null) {
                popupAnchorX = cRect.a();
                popupAnchorY = cRect.e();
            }
        }
        Function1 function1 = this.r;
        if (function1 == null) {
            return this.a(n);
        }
        Function1 function12 = function1;
        this.t();
        if (this.e.b() || !this.e.a()) {
            System.out.println((Object)"party rail: party menu refused -- the field is busy");
            return true;
        }
        function12.invoke((Object)n);
        return true;
    }

    public final Function3 h() {
        return this.s;
    }

    public final void a(Function3 function3) {
        this.s = function3;
    }

    public final com.monmmo.client.z.l.a i() {
        return this.w;
    }

    public final int j() {
        if (!this.p.c()) {
            return -1;
        }
        return this.b(this.p.d(), this.p.e());
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final int b(float f2, float f3) {
        int n;
        if (this.y) {
            a a2 = this.a(f2, f3);
            Object object = a2;
            if (a2 == null) return -1;
            Integer n2 = ((a)object).a();
            int n3 = ((Number)n2).intValue();
            boolean bl = false;
            if (n3 < 0) return -1;
            boolean bl2 = true;
            if (!bl2) return -1;
            Integer n4 = n2;
            object = n4;
            if (n4 == null) return -1;
            n = (Integer)object;
            return n;
        } else {
            com.monmmo.client.z.l.a a3 = this.w;
            if (a3 == null) return -1;
            com.monmmo.client.z.l.a a4 = a3;
            boolean bl = false;
            n = this.a(a4, f2, f3);
        }
        return n;
    }

    public final int k() {
        return this.p.c() ? this.p.a() : -1;
    }

    public final com.monmmo.client.z.l.a l() {
        return this.w;
    }

    public final boolean m() {
        return this.y;
    }

    public final void b(boolean bl) {
        if (this.y != bl) {
            this.y = bl;
            this.q();
        }
    }

    public final boolean n() {
        return this.z;
    }

    public final void c(boolean bl) {
        this.z = bl;
        this.w();
    }

    public final ev o() {
        return this.A;
    }

    public final void a(ev ev2) {
        Intrinsics.checkNotNullParameter((Object)((Object)ev2), (String)"");
        this.A = ev2;
        this.w();
    }

    private final void w() {
        this.b(this.z || this.A == ev.d);
    }

    public final void b(Function3 function3) {
        this.B = function3;
    }

    public final List a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        int n = this.b.b().size() + (this.n != null ? 1 : 0);
        if (n <= 0) {
            return CollectionsKt.emptyList();
        }
        float f2 = 8.0f;
        float f3 = this.a(40.0f);
        float f4 = a2.f() - f2;
        Function3 function3 = this.B;
        float f5 = RangesKt.coerceAtMost((float)(function3 != null ? ((Number)function3.invoke((Object)a2, (Object)Float.valueOf(f4 - f3), (Object)Float.valueOf(f4))).floatValue() : a2.e()), (float)a2.e()) - f2;
        float f6 = a2.b() + a2.d() * 0.4f;
        float f7 = RangesKt.coerceAtLeast((float)(f5 - f6), (float)0.0f);
        float f8 = f7 / ((float)n + (float)(n - 1) * 0.15f);
        float f9 = RangesKt.coerceAtLeast((float)Math.min(f3, f8), (float)18.0f);
        float f10 = f9 * 1.15f;
        float f11 = f4 - f9 / 2.0f;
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
            int n4 = n3 < this.b.b().size() ? n3 : -1;
            collection2.add(new a(n4, f11, f5 - f9 / 2.0f - (float)n3 * f10, f9));
        }
        return (List)collection;
    }

    public final float b(com.monmmo.client.z.l.a a2) {
        Float f2;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.y) {
            return 0.0f;
        }
        Iterator iterator = ((Iterable)this.a(a2)).iterator();
        if (!iterator.hasNext()) {
            f2 = null;
        } else {
            a a3 = (a)iterator.next();
            boolean bl = false;
            float f3 = a3.e().a();
            while (iterator.hasNext()) {
                a a4 = (a)iterator.next();
                boolean bl2 = false;
                float f4 = a4.e().a();
                f3 = Math.min(f3, f4);
            }
            f2 = Float.valueOf(f3);
        }
        if (f2 == null) {
            return 0.0f;
        }
        float f5 = f2.floatValue();
        return RangesKt.coerceAtLeast((float)(a2.f() - f5 + 8.0f), (float)0.0f);
    }

    private final com.monmmo.client.z.l.a d(List list) {
        a a2 = (a)CollectionsKt.firstOrNull((List)list);
        if (a2 == null) {
            return null;
        }
        a a3 = a2;
        a a4 = (a)CollectionsKt.last((List)list);
        return new com.monmmo.client.z.l.a(a3.b() - a3.d() / 2.0f, a4.c() - a4.d() / 2.0f, a3.d(), a3.c() + a3.d() / 2.0f - (a4.c() - a4.d() / 2.0f));
    }

    public final a a(float f2, float f3) {
        Object v0;
        block1: {
            Iterable iterable = this.E;
            boolean bl = false;
            for (Object t : iterable) {
                a a2 = (a)t;
                boolean bl2 = false;
                if (!a2.a(f2, f3, a2.d() * 0.15f / 2.0f)) continue;
                v0 = t;
                break block1;
            }
            v0 = null;
        }
        return (a)v0;
    }

    private final void a(l l2, ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, OrthographicCamera orthographicCamera, com.monmmo.client.z.l.a a2) {
        Object v0;
        com.monmmo.client.z.l.a object;
        a object2;
        Iterator object3;
        int n;
        cc cc2;
        List object4;
        List list;
        block5: {
            this.E = list = this.a(a2);
            this.w = this.d(list);
            object4 = list;
            cc2 = this;
            n = 0;
            object3 = object4.iterator();
            while (object3.hasNext()) {
                Object cand = object3.next();
                object2 = (a)cand;
                if (object2.a() != -1) continue;
                v0 = cand;
                break block5;
            }
            v0 = null;
        }
        a a3 = (a)v0;
        cc2.o = a3 != null ? a3.e() : null;
        if (list.isEmpty()) {
            return;
        }
        db db2 = db.a(this.i, com.monmmo.client.z.g.k.d, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, -2, 31, null);
        Iterator it = ((Iterable)list).iterator();
        n = 0;
        while (it.hasNext()) {
            int n2 = n++;
            object2 = (a)it.next();
            object = object2.e();
            this.t.a(spriteBatch, orthographicCamera, 1 + n2, new cm(((com.monmmo.client.z.l.a)object).a(), ((com.monmmo.client.z.l.a)object).b(), ((com.monmmo.client.z.l.a)object).c(), ((com.monmmo.client.z.l.a)object).d()), db2.b(((com.monmmo.client.z.l.a)object).c(), ((com.monmmo.client.z.l.a)object).d()));
            if (((a)object2).a() == -1) {
                float f2 = ((a)object2).d() * 0.5f;
                this.a(l2, new com.monmmo.client.z.l.a(((a)object2).b() - f2 / 2.0f, ((a)object2).c() - f2 / 2.0f, f2, f2));
                continue;
            }
            this.a(l2, (a)object2);
        }
        jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)this.k());
        if (jd2 != null) {
            float f3 = ((a)CollectionsKt.first((List)list)).d() * 0.66f;
            l2.a((Texture)this.C.invoke((Object)jd2), this.p.d() - f3 / 2.0f, this.p.e() - f3 / 2.0f, f3, f3);
        }
        l2.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    private final void a(l l2, a a2) {
        Float f2;
        jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)a2.a());
        if (jd2 == null) {
            return;
        }
        jd jd3 = jd2;
        float f3 = a2.d() * 0.66f;
        l2.a((Texture)this.C.invoke((Object)jd3), a2.b() - f3 / 2.0f, a2.c() - f3 / 2.0f, f3, f3);
        float f4 = RangesKt.coerceAtLeast((float)(a2.d() * 0.07f), (float)1.5f);
        if (this.k() == a2.a() || this.j() == a2.a()) {
            this.a(l2, a2, a2.d() / 2.0f + f4, f4, 1.0f, this.d.i(), null);
        }
        if (jd3.q()) {
            return;
        }
        Float f5 = f2 = (Float)this.D.invoke((Object)jd3);
        float f6 = f5 != null ? f5.floatValue() : 0.0f;
        Color color = f6 <= 0.2f ? this.d.o() : (f6 <= 0.5f ? this.d.n() : this.d.m());
        boolean bl = f2 != null && jd3.h() <= 0;
        Color color2 = bl ? this.d.r() : this.v.a(0.4f, 0.4f, 0.44f, 1.0f);
        this.a(l2, a2, a2.d() / 2.0f - f4, f4, f6, color, color2);
    }

    private final void a(l l2, a a2, float f2, float f3, float f4, Color color, Color color2) {
        int n = RangesKt.coerceIn((int)((int)(Math.PI * 2 * (double)f2 / (double)(f3 * 0.8f))), (int)12, (int)160);
        int n2 = Math.round(f4 * (float)n);
        for (int j = 0; j < n; ++j) {
            Color color3;
            if (j < n2) {
                color3 = color;
            } else {
                color3 = color2;
                if (color3 == null) continue;
            }
            Color color4 = color3;
            double d2 = 1.5707963267948966 - Math.PI * 2 * (double)j / (double)n;
            float f5 = a2.b() + (float)((double)f2 * Math.cos(d2));
            float f6 = a2.c() + (float)((double)f2 * Math.sin(d2));
            l2.b(color4, f5 - f3 / 2.0f, f6 - f3 / 2.0f, f3, f3);
        }
    }

    private final int c(int n) {
        int n2 = this.d(n);
        return RangesKt.coerceAtLeast((int)((n + n2 - 1) / n2), (int)1);
    }

    private final int d(int n) {
        return RangesKt.coerceAtMost((int)this.l.c(), (int)RangesKt.coerceAtLeast((int)n, (int)1));
    }

    public final List a(com.monmmo.client.z.l.a a2, int n) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (n <= 0) {
            return CollectionsKt.emptyList();
        }
        int n2 = this.d(n);
        List list = bh.a.a(a2, this.c(n));
        if (list.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n);
        boolean bl = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl2 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            int n3;
            int n4 = n3 = ((IntIterator)iterator).nextInt();
            Collection collection2 = collection;
            boolean bl3 = false;
            com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)list.get(n4 / n2);
            float f2 = a3.c() / (float)n2;
            collection2.add(new com.monmmo.client.z.l.a(a3.a() + (float)(n4 % n2) * f2, a3.b(), f2, a3.d()));
        }
        return (List)collection;
    }

    public final String b(ew ew2) {
        Intrinsics.checkNotNullParameter((Object)((Object)ew2), (String)"");
        int n = this.b.b().size();
        if (n <= 0) {
            return "empty";
        }
        int n2 = RangesKt.coerceAtMost((int)ew2.c(), (int)n);
        return n2 + " x " + (n + n2 - 1) / n2;
    }

    private final int x() {
        return this.c(this.b.b().size());
    }

    private final float y() {
        return this.i.f() * 2.55f;
    }

    private final float z() {
        if (this.n != null) {
            return this.i.f() * 0.62f;
        }
        return !HudLayout.isPinned("party") ? 12.0f : 0.0f;
    }

    private final float e(int n) {
        return this.i.d() * 2.0f + (float)n * this.y() + this.z();
    }

    private final float a(float f2) {
        return f2 * this.h.c();
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.partySizeLoaded && Gdx.app != null) {
            this.partySizeLoaded = true;
            float sw = HudLayout.getWidth("party");
            float sh = HudLayout.getHeight("party");
            if (sw > 40.0f) {
                bh.a cur0 = this.d();
                this.a(cur0.a(cur0.a(), cur0.b(), sw, cur0.d()));
            }
            if (sh > 80.0f) {
                this.partyCustomH = sh;
            }
        }
        bh.a cur = this.d();
        float vScale = HudLayout.viewportScale(a2.c(), a2.d());
        float activeH = this.partyBottomResize || this.partyCustomH <= 0.0f ? this.partyCustomH : (HudLayout.getHeight("party") > 0.0f ? HudLayout.getHeight("party") : this.partyCustomH * vScale);
        float targetH = activeH > 0.0f ? Math.max(this.e(this.x()) * vScale * 0.65f, activeH) : this.e(this.x()) * vScale;
        bh.a a3 = bh.a.a(cur.a(cur.a(), cur.b(), this.A() * vScale, targetH), a2, this.i);
        return this.a(new com.monmmo.client.z.l.a(a3.a(), a3.b(), a3.c(), a3.d()), a2);
    }

    public final void a(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.M = list;
    }

    public final void b(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.N = list;
    }

    public final void a(ed.b b2) {
        this.O = b2;
    }

    public final float p() {
        return this.e(this.x());
    }

    public final void c(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.P = list;
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return ed.a.a(ed.a.a(this.c(a2), this.p(), this.O, a2), this.P);
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3) {
        List list;
        boolean bl4;
        block24: {
            Collection filtered = new ArrayList();
            for (Object item : this.M) {
                com.monmmo.client.z.l.a r = (com.monmmo.client.z.l.a)item;
                if (r.c() > 0.0f && r.d() > 0.0f) {
                    filtered.add(item);
                }
            }
            com.monmmo.client.z.l.a miniBounds = MinimapWidget.activeBounds();
            if (miniBounds != null && miniBounds.c() > 0.0f && miniBounds.d() > 0.0f) {
                filtered.add(miniBounds);
            }
            com.monmmo.client.z.l.a encounters = MinimapWidget.encounterBounds();
            if (encounters != null) filtered.add(encounters);
            list = (List)filtered;
            if (list.isEmpty()) {
                bl4 = true;
            } else {
                for (Object item : list) {
                    com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)item;
                    if (!this.b(a2, a4)) continue;
                    bl4 = false;
                    break block24;
                }
                bl4 = true;
            }
        }
        if (bl4) {
            return a2;
        }
        float f2 = this.i.w();
        float f3 = this.i.e();
        float f4 = a3.a() + f2;
        float f5 = RangesKt.coerceAtLeast((float)(a3.f() - f2 - a2.c()), (float)f4);
        float f6 = a3.b() + f2;
        float f7 = RangesKt.coerceAtLeast((float)(a3.e() - f2 - a2.d()), (float)f6);
        Collection baseY = CollectionsKt.listOf((Object)Float.valueOf(a2.b()));
        Collection flatY = new ArrayList();
        for (Object item : list) {
            com.monmmo.client.z.l.a r = (com.monmmo.client.z.l.a)item;
            CollectionsKt.addAll(flatY, (Iterable)CollectionsKt.listOf((Object[])new Float[]{Float.valueOf(r.e() + f3), Float.valueOf(r.b() - f3 - a2.d())}));
        }
        List candY = new ArrayList();
        for (Object item : CollectionsKt.plus(baseY, (Iterable)flatY)) {
            float f8 = ((Number)item).floatValue();
            if (f8 >= f6 && f8 <= f7) {
                candY.add(item);
            }
        }
        float f9 = a2.a() + a2.c() / 2.0f < a3.a() + a3.c() / 2.0f ? f5 : f4;
        List list2 = CollectionsKt.listOf((Object[])new Float[]{Float.valueOf(a2.a()), Float.valueOf(f9)});
        for (Object item : list2) {
            float f10 = ((Number)item).floatValue();
            com.monmmo.client.z.l.a a5 = cc.a(candY, a2, list, this, f10);
            if (a5 != null) {
                return a5;
            }
        }
        Collection flatX = new ArrayList();
        for (Object item : list) {
            com.monmmo.client.z.l.a r = (com.monmmo.client.z.l.a)item;
            CollectionsKt.addAll(flatX, (Iterable)CollectionsKt.listOf((Object[])new Float[]{Float.valueOf(r.f() + f3), Float.valueOf(r.a() - f3 - a2.c())}));
        }
        List candX = new ArrayList();
        for (Object item : flatX) {
            float f11 = ((Number)item).floatValue();
            if (f11 >= f4 && f11 <= f5) {
                candX.add(item);
            }
        }
        Collection allRects = new ArrayList();
        for (Object itemX : candX) {
            float f12 = ((Number)itemX).floatValue();
            Collection row = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)candY, (int)10));
            for (Object itemY : candY) {
                float f13 = ((Number)itemY).floatValue();
                row.add(new com.monmmo.client.z.l.a(f12, f13, a2.c(), a2.d()));
            }
            CollectionsKt.addAll(allRects, (Iterable)row);
        }
        Collection validRects = new ArrayList();
        for (Object item : allRects) {
            com.monmmo.client.z.l.a a6 = (com.monmmo.client.z.l.a)item;
            if (cc.a(list, this, a6)) {
                validRects.add(item);
            }
        }
        com.monmmo.client.z.l.a bestNear = null;
        float bestDist = Float.MAX_VALUE;
        for (Object item : validRects) {
            com.monmmo.client.z.l.a a7 = (com.monmmo.client.z.l.a)item;
            float dist = Math.abs(a7.a() - a2.a()) + Math.abs(a7.b() - a2.b());
            if (bestNear == null || Float.compare(dist, bestDist) < 0) {
                bestNear = a7;
                bestDist = dist;
            }
        }
        if (bestNear != null) {
            return bestNear;
        }
        com.monmmo.client.z.l.a bestGapRect = null;
        for (Object item : list2) {
            float f16 = ((Number)item).floatValue();
            Pair gap = this.a(f16, a2.c(), list, f3, f6, a3.e() - f2);
            if (gap == null) continue;
            float gapTop = ((Number)gap.getSecond()).floatValue();
            float gapBot = ((Number)gap.getFirst()).floatValue();
            if (bestGapRect != null && !(gapTop - gapBot > bestGapRect.d())) continue;
            bestGapRect = new com.monmmo.client.z.l.a(f16, gapBot, a2.c(), gapTop - gapBot);
        }
        if (bestGapRect != null && bestGapRect.d() > 0.0f) {
            return bestGapRect;
        }
        com.monmmo.client.z.l.a firstRect = (com.monmmo.client.z.l.a)CollectionsKt.first((List)list);
        Collection baseCol = CollectionsKt.listOf((Object)firstRect);
        Collection extraCols = new ArrayList();
        for (Object t3 : this.N) {
            com.monmmo.client.z.l.a r = (com.monmmo.client.z.l.a)t3;
            if (r.c() > 0.0f && r.d() > 0.0f && r.a() < a2.a() + a2.c() && a2.a() < r.f()) {
                extraCols.add(t3);
            }
        }
        Iterator iterator3 = CollectionsKt.plus(baseCol, (Iterable)extraCols).iterator();
        if (!iterator3.hasNext()) {
            throw new NoSuchElementException();
        }
        float f17 = ((com.monmmo.client.z.l.a)iterator3.next()).b();
        while (iterator3.hasNext()) {
            float f18 = ((com.monmmo.client.z.l.a)iterator3.next()).b();
            f17 = Math.min(f17, f18);
        }
        float f19 = f17;
        return new com.monmmo.client.z.l.a(a2.a(), f6, a2.c(), RangesKt.coerceAtLeast((float)(f19 - f3 - f6), (float)0.0f));
    }

    private final Pair a(float f2, float f3, List list, float f4, float f5, float f6) {
        Collection blocked = new ArrayList();
        for (Object item : list) {
            com.monmmo.client.z.l.a a2 = (com.monmmo.client.z.l.a)item;
            if (a2.a() < f2 + f3 && f2 < a2.f()) {
                blocked.add(TuplesKt.to((Object)Float.valueOf(a2.b() - f4), (Object)Float.valueOf(a2.e() + f4)));
            }
        }
        List list2 = CollectionsKt.sortedWith((Iterable)blocked, (Comparator)new Comparator(){

            public final int compare(Object object, Object object2) {
                Pair pair = (Pair)object;
                Comparable comparable = (Float)pair.getFirst();
                Pair pair2 = (Pair)object2;
                return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)((Float)pair2.getFirst()));
            }
        });
        Pair best = null;
        float f7 = f5;
        for (Object item : CollectionsKt.plus((Collection)list2, (Object)TuplesKt.to((Object)Float.valueOf(f6), (Object)Float.valueOf(f6)))) {
            Pair seg = (Pair)item;
            float f8 = ((Number)seg.getFirst()).floatValue();
            float f9 = ((Number)seg.getSecond()).floatValue();
            float f10 = Math.min(f8, f6);
            if (f10 > f7 && (best == null || f10 - f7 > ((Number)best.getSecond()).floatValue() - ((Number)best.getFirst()).floatValue())) {
                best = TuplesKt.to((Object)Float.valueOf(f7), (Object)Float.valueOf(f10));
            }
            f7 = Math.max(f7, f9);
        }
        return best;
    }

    private final boolean b(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3) {
        return a2.a() < a3.f() && a3.a() < a2.f() && a2.b() < a3.e() && a3.b() < a2.e();
    }

    public final com.monmmo.client.z.l.a e(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        com.monmmo.client.z.l.a a3 = this.d(a2);
        if (a3 == null) {
            cc cc2 = this;
            boolean bl = false;
            cc2.q();
            HudLayout.hide("party");
            return null;
        }
        com.monmmo.client.z.l.a a4 = a3;
        if (this.partyCustomH > 0.0f && !this.b.b().isEmpty()) {
            // A height the player dragged out wins over the automatic gap-fitting (which avoids the minimap,
            // encounters and tracker widgets): keep the fitted top edge and let the panel run down to that height.
            float wantH = Math.min(this.c(a2).d(), a2.d() - 30.0f);
            if (a4.d() < wantH) {
                float top = Math.min(a2.d() - 22.0f, Math.max(a4.e(), wantH + 8.0f));
                a4 = new com.monmmo.client.z.l.a(a4.a(), top - wantH, a4.c(), wantH);
            }
        }
        this.x = a2;
        a4 = HudLayout.place("party", a4, a2.c(), a2.d());
        this.w = a4;
        return a4;
    }

    private final float A() {
        return this.d().c() * this.h.c();
    }

    public final List f(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.a(this.g(bh.a.d(a2, this.i)), this.b.b().size());
    }

    private final com.monmmo.client.z.l.a g(com.monmmo.client.z.l.a a2) {
        return this.z() > 0.0f ? (com.monmmo.client.z.l.a)bh.a.d(a2, this.z()).getSecond() : a2;
    }

    public final int a(com.monmmo.client.z.l.a a2, float f2, float f3) {
        int n;
        block2: {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            List list = this.f(a2);
            boolean bl = false;
            int n2 = 0;
            for (Object e2 : list) {
                com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)e2;
                boolean bl2 = false;
                if (a3.a(f2, f3)) {
                    n = n2;
                    break block2;
                }
                ++n2;
            }
            n = -1;
        }
        return n;
    }

    public final void a(ew ew2, bh.a a2) {
        Intrinsics.checkNotNullParameter((Object)((Object)ew2), (String)"");
        if (a2 != null) {
            this.k.put(ew2, a2.a(a2.a(), a2.b(), a2.c(), 0.0f));
        }
    }

    public final void q() {
        this.w = null;
        this.x = null;
        this.o = null;
        this.footerRect = null;
        this.E = CollectionsKt.emptyList();
        this.H = false;
        this.p.g();
        this.I = 0;
    }

    public final void r() {
        this.t.dispose();
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera) {
        Object object;
        Object object2;
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        if (!this.j) {
            HudLayout.hide("party");
            return;
        }
        l l2 = this.u;
        if (l2 == null) {
            l2 = new l(bitmapFont);
            this.u = l2;
        }
        l l3 = l2;
        this.footerRect = null;
        com.monmmo.client.z.l.a a2 = new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight);
        if (this.y) {
            this.x = a2;
            this.v.a();
            this.a(l3, shapeRenderer, spriteBatch, orthographicCamera, a2);
            return;
        }
        com.monmmo.client.z.l.a a3 = this.e(a2);
        if (a3 == null) {
            return;
        }
        object2 = a3;
        this.v.a();
        if (this.A == ev.b) {
            this.a(l3, (com.monmmo.client.z.l.a)object2, a2);
            HudLayout.drawControls(l3, "party");
            l3.a(shapeRenderer, spriteBatch, orthographicCamera);
            return;
        }
        object = bh.a.d((com.monmmo.client.z.l.a)object2, this.i);
        com.monmmo.client.z.l.a a4 = this.z() > 0.0f ? (com.monmmo.client.z.l.a)bh.a.d((com.monmmo.client.z.l.a)object, this.z()).getFirst() : null;
        com.monmmo.client.z.l.a a5 = this.g((com.monmmo.client.z.l.a)object);
        List list = this.b.b();
        if (list.isEmpty()) {
            l3.a(new Color(0.082f, 0.098f, 0.180f, 0.90f), new Color(0.475f, 0.498f, 0.627f, 0.85f), ((com.monmmo.client.z.l.a)object2).a(), ((com.monmmo.client.z.l.a)object2).b(), ((com.monmmo.client.z.l.a)object2).c(), ((com.monmmo.client.z.l.a)object2).d(), 12.0f, 1.3f);
            l3.c(this.d.h(), "No Pok\u00e9mon", a5.a() + a5.c() / 2.0f, dj.a.a(l3, a5, this.i.H()), this.i.H());
        } else {
            int n;
            Iterator iterator = ((Iterable)this.f((com.monmmo.client.z.l.a)object2)).iterator();
            int n2 = 0;
            while (iterator.hasNext()) {
                n = n2++;
                com.monmmo.client.z.l.a a8 = (com.monmmo.client.z.l.a)iterator.next();
                float gap = this.a(3.5f);
                com.monmmo.client.z.l.a cardRect = new com.monmmo.client.z.l.a(a8.a(), a8.b() + gap, a8.c(), RangesKt.coerceAtLeast((float)(a8.d() - gap * 2.0f), (float)20.0f));
                this.a(l3, cardRect, n);
            }
        }
        if (a4 != null && this.n != null) {
            this.b(l3, (com.monmmo.client.z.l.a)object, a4);
        } else if (a4 != null && !HudLayout.isPinned("party")) {
            float gx = a4.a() + a4.c() * 0.5f - 14.0f;
            float gy = a4.b() + a4.d() * 0.5f - 1.5f;
            l3.a(new Color(0.58f, 0.62f, 0.78f, 0.60f), gx, gy, 28.0f, 3.0f, 1.5f);
        }
        if (!HudLayout.isPinned("party")) {
            Color pg = (this.I != 0 || this.partyBottomResize) ? new Color(0.741f, 0.604f, 1.000f, 1.0f) : new Color(0.58f, 0.62f, 0.78f, 0.65f);
            float bx = ((com.monmmo.client.z.l.a)object2).a();
            float by = ((com.monmmo.client.z.l.a)object2).b();
            float bw = ((com.monmmo.client.z.l.a)object2).c();
            l3.c(pg, bx + 5.5f, by + 5.5f, 1.25f);
            l3.c(pg, bx + 9.0f, by + 5.5f, 1.0f);
            l3.c(pg, bx + 5.5f, by + 9.0f, 1.0f);
            l3.c(pg, bx + bw - 5.5f, by + 5.5f, 1.25f);
            l3.c(pg, bx + bw - 9.0f, by + 5.5f, 1.0f);
            l3.c(pg, bx + bw - 5.5f, by + 9.0f, 1.0f);
        }
        this.a(l3);
        HudLayout.drawControls(l3, "party");
        l3.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3) {
        com.monmmo.client.z.l.a a4;
        int n;
        Pair pair;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        Pair pair2 = pair = this.B();
        Pair pair3 = pair;
        this.Q.a(pair2 != null ? ((Number)pair2.getFirst()).floatValue() : Float.NaN, pair3 != null ? ((Number)pair3.getSecond()).floatValue() : Float.NaN);
        aw aw2 = this.Q;
        float f2 = this.h.c();
        com.monmmo.client.z.l.a a5 = bz.a.a(l2, aw2, a2, RangesKt.coerceAtLeast((float)(this.i.d() - 2.0f * f2), (float)4.0f));
        float f3 = this.i.H() * 0.75f;
        if (l2.b(f3) <= a5.d() - 2.0f) {
            cd.a.a(l2, cd.a.i(), "Party", a5.a() + 6.0f * f2, a5.b() + (a5.d() + l2.b(f3)) / 2.0f, f3);
        }
        com.monmmo.client.z.l.a a6 = bh.a.d(a2, this.i);
        com.monmmo.client.z.l.a a7 = this.z() > 0.0f ? (com.monmmo.client.z.l.a)bh.a.d(a6, this.z()).getFirst() : null;
        List list = this.b.b();
        Pair pair4 = null;
        if (list.isEmpty()) {
            com.monmmo.client.z.l.a a8 = this.g(a6);
            float f4 = this.i.H();
            cd.a.a(l2, cd.a.j(), "No Pok\u00e9mon", a8.a() + (a8.c() - l2.a("No Pok\u00e9mon", f4)) / 2.0f, dj.a.a(l2, a8, f4), f4);
        } else {
            float f5 = this.i.e() / 4.0f;
            Iterator iterator = ((Iterable)this.f(a2)).iterator();
            int n2 = 0;
            while (iterator.hasNext()) {
                n = n2++;
                a4 = (com.monmmo.client.z.l.a)iterator.next();
                com.monmmo.client.z.l.a a9 = new com.monmmo.client.z.l.a(a4.a() + f5, a4.b() + f5, a4.c() - f5 * 2.0f, a4.d() - f5 * 2.0f);
                if (!this.a(l2, aw2, a9, n)) continue;
                pair4 = TuplesKt.to((Object)a9, (Object)n);
            }
        }
        if (a7 != null) {
            this.a(l2, aw2, a7, f2);
        }
        Pair pair5 = pair4;
        if (pair5 != null) {
            Pair pair6 = pair5;
            n = 0;
            a4 = (com.monmmo.client.z.l.a)pair6.component1();
            int n3 = ((Number)pair6.component2()).intValue();
            this.a(l2, aw2, a4, n3, a3, f2);
        }
        this.a(l2);
    }

    private final boolean a(l l2, aw aw2, com.monmmo.client.z.l.a a2, int n) {
        float f2;
        Object object;
        String string;
        float f3;
        float f4;
        Object object2;
        float f5;
        String string2;
        jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)n);
        if (jd2 == null) {
            return false;
        }
        jd jd3 = jd2;
        float f6 = this.h.c();
        boolean bl = this.k() >= 0;
        boolean bl2 = !bl && aw2.a(a2);
        boolean bl3 = !jd3.q() && jd3.h() <= 0;
        bz.a.a(l2, aw2, a2, bl2, bl && n == this.k(), bl3, bl && this.j() == n && n != this.k());
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + 3.0f * f6, a2.b() + 3.0f * f6, a2.c() - 6.0f * f6, a2.d() - 6.0f * f6);
        float f7 = this.i.H();
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a(), a3.b() + f6, a3.c(), this.a(7.0f));
        float f8 = jd3.q() ? 0.0f : l2.b(f7) + 5.0f * f6;
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a3.a(), a4.e() + 2.0f * f6, a3.c(), f8);
        com.monmmo.client.z.l.a a6 = new com.monmmo.client.z.l.a(a3.a(), a5.e(), a3.c(), RangesKt.coerceAtLeast((float)(a3.e() - a5.e()), (float)0.0f));
        float f9 = RangesKt.coerceAtLeast((float)(Math.min(a6.c(), a6.d() + 6.0f * f6) + 6.0f * f6), (float)1.0f);
        float f10 = a6.a() + (a6.c() - f9) / 2.0f;
        float f11 = RangesKt.coerceAtLeast((float)(a6.b() + (a6.d() - f9) / 2.0f + 3.0f * f6), (float)(a5.e() - 4.0f * f6));
        l2.a(com.monmmo.client.z.m.a(this.c, jd3.d(), false, 2, null), f10, f11, f9, f9);
        if (jd3.s()) {
            fi.a.a(l2, com.monmmo.client.z.m.a(this.c, jd3.d(), false, 2, null), f10, f11, f9, f9);
        }
        if ((string2 = com.monmmo.client.z.l.z.a.a(jd3.i())) == null) {
            string2 = bl3 ? "FNT" : null;
        }
        String string3 = string2;
        float f12 = f7 * 0.8f;
        float f13 = a2.e() - 2.0f * f6;
        if (string3 != null && !jd3.q()) {
            bz.a.a(l2, aw2, string3, a2.a() + 2.0f * f6, f13, f12, f6);
            f13 -= l2.b(f12) + 8.0f * f6;
        }
        if (jd3.o()) {
            cd.a(cd.a, l2, a2.a() + 4.0f * f6, f13 - l2.b(f7) * 0.2f, f7, null, null, 48, null);
        }
        if (jd3.j() != 0 && !jd3.q()) {
            f5 = this.a(20.0f);
            Texture texture = this.c.l(jd3.j());
            if (texture == null) {
                texture = this.c.d().b("party/marker-item");
            }
            object2 = texture;
            float f14 = a2.f() - f5 - 2.0f * f6;
            float f15 = a2.e() - f5 - 2.0f * f6;
            if (object2 != null) {
                l2.a((Texture)object2, f14, f15, f5, f5);
            } else {
                l2.b(cd.a.g(), f14 + f5 / 4.0f, f15 + f5 / 4.0f, f5 / 2.0f, f5 / 2.0f);
            }
        }
        if (jd3.q()) {
            return bl2;
        }
        f5 = a5.b() + 2.0f * f6 + l2.b(f7);
        object2 = "Lv " + jd3.g();
        cd.a.a(l2, cd.a.i(), (String)object2, a5.a(), f5, f7);
        int n2 = this.c.c(jd3);
        String string4 = this.g(n2);
        float f16 = a5.f();
        if (((CharSequence)string4).length() > 0) {
            f4 = l2.a(string4, f7);
            cd.a.a(l2, n2 == 0 ? cd.a.m() : cd.a.n(), string4, f16 - f4, f5, f7);
            f16 -= f4 + 3.0f * f6;
        }
        if ((f3 = f16 - (f4 = a5.a() + l2.a((String)object2, f7) + 5.0f * f6)) > 0.0f && l2.a(string = l2.a((String)(object = this.c.a(jd3)), f3, f2 = RangesKt.coerceIn((float)(f7 * f3 / l2.a((String)object, f7)), (float)(f7 * 0.8f), (float)f7)), f2) <= f3 + 0.5f) {
            cd.a.a(l2, cd.a.j(), string, f4, f5, f2);
        }
        bz.a.a(l2, aw2, a4, (object = this.c.f(jd3)) != null && (Integer)object > 0 ? Float.valueOf((float)jd3.h() / (float)((Integer)object).intValue()) : null, f6);
        return bl2;
    }

    private final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, int n, com.monmmo.client.z.l.a a3, float f2) {
        jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)n);
        if (jd2 == null) {
            return;
        }
        jd jd3 = jd2;
        float f3 = this.i.H();
        Color color = de.a.g();
        ArrayList arrayList = new ArrayList();
        ((Collection)arrayList).add(TuplesKt.to((Object)this.c.a(jd3), (Object)this.R));
        if (jd3.q()) {
            ((Collection)arrayList).add(TuplesKt.to((Object)"Egg", (Object)color));
        } else {
            String string;
            switch (this.c.c(jd3)) {
                case 0: string = "  Male"; break;
                case 1: string = "  Female"; break;
                default: string = ""; break;
            }
            ((Collection)arrayList).add(TuplesKt.to((Object)("Lv. " + jd3.g() + string), (Object)color));
            Collection collection = arrayList;
            int n2 = jd3.h();
            Object object = this.c.f(jd3);
            if (object == null) {
                object = "?";
            }
            collection.add(TuplesKt.to((Object)("HP " + n2 + "/" + object), (Object)color));
            if (jd3.j() != 0) {
                ((Collection)arrayList).add(TuplesKt.to((Object)("Item: " + this.c.f(jd3.j())), (Object)color));
            }
        }
        float f4 = l2.a(f3);
        Iterator iterator = ((Iterable)arrayList).iterator();
        if (!iterator.hasNext()) {
            throw new NoSuchElementException();
        }
        Pair pair = (Pair)iterator.next();
        boolean bl = false;
        float f5 = l2.a((String)pair.getFirst(), f3);
        while (iterator.hasNext()) {
            Pair pair2 = (Pair)iterator.next();
            boolean bl2 = false;
            float f6 = l2.a((String)pair2.getFirst(), f3);
            f5 = Math.max(f5, f6);
        }
        float f7 = f5 + 14.0f * f2;
        float f8 = (float)arrayList.size() * f4 + 8.0f * f2;
        float f9 = 6.0f * f2;
        f5 = a2.f() + f9 + f7 <= a3.f() ? a2.f() + f9 : RangesKt.coerceAtLeast((float)(a2.a() - f9 - f7), (float)a3.a());
        float f10 = RangesKt.coerceIn((float)(a2.e() - f8), (float)a3.b(), (float)RangesKt.coerceAtLeast((float)(a3.e() - f8), (float)a3.b()));
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(f5, f10, f7, f8);
        de.a.a(l2, aw2, a4);
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a4.a() + 7.0f * f2, a4.e() - 4.0f * f2 - f4, a4.c() - 14.0f * f2, f4);
        Iterator iterator2 = arrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator2, (String)"");
        Iterator iterator3 = iterator2;
        while (iterator3.hasNext()) {
            Object e2 = iterator3.next();
            Intrinsics.checkNotNullExpressionValue(e2, (String)"");
            Pair pair3 = (Pair)e2;
            String string = (String)pair3.component1();
            Color color2 = (Color)pair3.component2();
            l2.a(color2, string, a5.a(), dj.a.a(l2, a5, f3), f3);
            a5 = new com.monmmo.client.z.l.a(a5.a(), a5.b() - f4, a5.c(), f4);
        }
    }

    private final void a(l l2, aw aw2, com.monmmo.client.z.l.a a2, float f2) {
        com.monmmo.client.z.l.a a3;
        this.footerRect = a2;
        l2.b(aw2.a(0.0f, 0.0f, 0.0f, 0.45f), a2.a(), a2.e() - 1.0f, a2.c(), 1.0f);
        float f3 = this.a(2.0f);
        float f4 = RangesKt.coerceAtLeast((float)(a2.d() - f3 * 2.0f), (float)0.0f);
        if (f4 <= 0.0f) {
            this.o = null;
            return;
        }
        this.o = a3 = new com.monmmo.client.z.l.a(a2.f() - f4 - f3, a2.b() + f3, f4, f4);
        cd.a(cd.a, l2, aw2, a3, aw2.a(a3), false, false, 32, null);
        this.a(l2, a3);
        float f5 = a3.a() - a2.a() - this.i.e();
        if (f5 > 0.0f) {
            float f6 = this.i.H();
            cd.a.a(l2, cd.a.i(), l2.a(this.s(), f5, f6), a2.a() + 2.0f * f2, dj.a.a(l2, a2, f6), f6);
        }
    }

    private final void b(l l2, com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3) {
        boolean bl;
        com.monmmo.client.z.l.a a4;
        this.footerRect = a3;
        com.monmmo.client.z.l.a a5 = bh.a(bh.a, a2, a3.e(), this.i, 0.0f, 8, null);
        l2.b(this.v.a(this.i, this.i.l()), a5.a(), a5.b(), a5.c(), a5.d());
        float f2 = this.a(2.0f);
        float f3 = RangesKt.coerceAtLeast((float)(a3.d() - f2 * 2.0f), (float)0.0f);
        if (f3 <= 0.0f) {
            this.o = null;
            return;
        }
        this.o = a4 = new com.monmmo.client.z.l.a(a3.f() - f3 - f2, a3.b() + f2, f3, f3);
        Pair pair = this.B();
        if (pair != null) {
            Pair pair2 = pair;
            boolean bl2 = false;
            bl = a4.a(((Number)pair2.getFirst()).floatValue(), ((Number)pair2.getSecond()).floatValue());
        } else {
            bl = false;
        }
        boolean bl3 = bl;
        l2.b(this.v.a(this.i, bl3 ? this.i.n() : this.i.m()), a4.a(), a4.b(), a4.c(), a4.d());
        this.a(l2, a4);
        float f4 = a4.a() - a3.a() - this.i.e();
        if (f4 > 0.0f) {
            String string = this.s();
            l2.a(this.d.h(), l2.a(string, f4, this.i.H()), a3.a() + this.a(12.0f), dj.a.a(l2, a3, this.i.H()), this.i.H());
        }
    }

    public final String s() {
        return this.f.c(this.b.b().size());
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2) {
        Color color = this.v.a(this.d.g().r, this.d.g().g, this.d.g().b, this.d.g().a);
        ak.a.a(l2, a2, color, this.v.a(this.i, 1.0f));
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, int n) {
        boolean bl;
        jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)n);
        if (jd2 == null) {
            return;
        }
        jd jd3 = jd2;
        boolean bl2 = this.k() >= 0;
        boolean bl3 = bl = bl2 && this.j() == n && n != this.k();
        boolean isLead = n == 0 && !bl2;
        boolean isSelected = bl2 && n == this.k();
        boolean isFainted = !jd3.q() && jd3.h() <= 0;
        boolean isShiny = jd3.o() && !jd3.q();
        float shinyPulse = isShiny ? (0.5f + 0.5f * (float)Math.sin((System.currentTimeMillis() % 60000L) * 0.0045 + n * 1.1)) : 0.0f;
        Pair mousePair = this.B();
        boolean isHovered = !bl2 && mousePair != null && a2.a(((Number)mousePair.getFirst()).floatValue(), ((Number)mousePair.getSecond()).floatValue());
        Color cardFill = (isLead || isSelected || bl)
            ? this.v.a(0.243f, 0.192f, 0.408f, 0.92f)
            : (isFainted ? this.v.a(0.180f, 0.110f, 0.165f, 0.90f)
            : (isShiny ? this.v.a(0.155f + 0.040f * shinyPulse, 0.140f + 0.030f * shinyPulse, 0.185f, 0.93f)
            : (isHovered ? this.v.a(0.133f, 0.153f, 0.267f, 0.92f)
            : this.v.a(0.082f, 0.098f, 0.180f, 0.90f))));
        Color cardBorder = isShiny && !isFainted
            ? ((isLead || isSelected || bl)
                ? this.v.a(0.95f, 0.78f + 0.14f * shinyPulse, 0.55f + 0.25f * shinyPulse, 1.00f)
                : this.v.a(1.00f, 0.84f + 0.10f * shinyPulse, 0.34f + 0.18f * shinyPulse, 0.90f + 0.10f * shinyPulse))
            : ((isLead || isSelected || bl)
                ? this.v.a(0.741f, 0.604f, 1.000f, 1.00f)
                : (isFainted ? this.v.a(0.976f, 0.502f, 0.576f, 0.90f)
                : (isHovered ? this.v.a(0.620f, 0.640f, 0.800f, 0.95f)
                : this.v.a(0.475f, 0.498f, 0.627f, 0.85f))));
        float radius = RangesKt.coerceAtMost((float)12.0f, (float)(Math.min(a2.c(), a2.d()) * 0.25f));
        if (isShiny) {
            float glowPad = this.a(2.0f);
            l2.a(this.v.a(1.00f, 0.84f, 0.34f, 0.08f + 0.10f * shinyPulse), this.v.a(1.00f, 0.85f, 0.36f, 0.28f + 0.28f * shinyPulse), a2.a() - glowPad, a2.b() - glowPad, a2.c() + glowPad * 2.0f, a2.d() + glowPad * 2.0f, radius + glowPad, 1.4f);
        }
        l2.a(cardFill, cardBorder, a2.a(), a2.b(), a2.c(), a2.d(), radius, isShiny ? 1.55f : 1.3f);

        float padX = this.a(9.0f);
        float padY = this.a(6.0f);
        float iconSize = RangesKt.coerceAtLeast((float)Math.min(this.a(44.0f), a2.d() - padY * 2.0f), (float)16.0f);
        float f3 = a2.a() + padX;
        float f4 = a2.b() + (a2.d() - iconSize) / 2.0f;
        Texture monTex = this.c.a(jd3.d(), jd3.o());
        if (isShiny) {
            float cx = f3 + iconSize * 0.5f;
            float cy = f4 + iconSize * 0.5f;
            l2.a(this.v.a(1.00f, 0.86f, 0.36f, 0.16f + 0.14f * shinyPulse), this.v.a(1.00f, 0.88f, 0.42f, 0.35f + 0.25f * shinyPulse), f3 - this.a(2.0f), f4 - this.a(2.0f), iconSize + this.a(4.0f), iconSize + this.a(4.0f), (iconSize + this.a(4.0f)) * 0.5f, 1.0f);
            double t = (System.currentTimeMillis() % 60000L) * 0.0055 + n * 1.7;
            for (int si = 0; si < 3; si++) {
                double ang = t + si * 2.094;
                float spAlpha = 0.40f + 0.60f * (0.5f + 0.5f * (float)Math.sin(t * 2.1 + si * 2.3));
                float sx = cx + (float)Math.cos(ang) * (iconSize * 0.46f);
                float sy = cy + (float)Math.sin(ang) * (iconSize * 0.44f);
                float arm = this.a(2.2f + 1.1f * spAlpha);
                float th = this.a(1.2f);
                Color spCol = this.v.a(1.00f, 0.94f, 0.52f, spAlpha);
                l2.b(spCol, sx - arm, sy - th * 0.5f, arm * 2.0f, th);
                l2.b(spCol, sx - th * 0.5f, sy - arm, th, arm * 2.0f);
            }
        }
        l2.a(monTex, f3, f4, iconSize, iconSize);
        if (jd3.s()) {
            fi.a.a(l2, monTex, f3, f4, iconSize, iconSize);
        }

        float contentX = f3 + iconSize + this.a(10.0f);
        float contentRight = a2.f() - this.a(11.0f);
        float contentW = RangesKt.coerceAtLeast((float)(contentRight - contentX), (float)20.0f);
        float topScale = this.i.G();
        float subScale = this.i.H();
        float topCap = l2.b(topScale);
        float subCap = l2.b(subScale);
        float topY = a2.e() - padY - this.a(1.0f);
        if (jd3.q()) {
            String eggName = l2.a(this.c.a(jd3), contentW, topScale);
            l2.a(this.d.g(), eggName, contentX, a2.b() + (a2.d() + topCap) / 2.0f, topScale);
            return;
        }
        // Rows, top to bottom: name + Lv, (tall plates only) badge + held item + EXP to next level,
        // HP bar with the HP text beside it, then a thin EXP bar. Short plates put the pill and the
        // held item on the name row, so no two rows can overlap however small the plate is.
        float expH = this.a(3.0f);
        float expY = a2.b() + padY;
        float barH = this.a(6.5f);
        float barY = expY + expH + this.a(2.0f);
        float pillScale = subScale * 0.85f;
        float pillH = l2.b(pillScale) + this.a(6.0f);
        float rowGap = this.a(3.0f);
        boolean tall = topY - topCap - rowGap >= barY + barH + rowGap + pillH;
        int itemId = jd3.j();
        float slotSz = tall ? pillH + this.a(4.0f) : RangesKt.coerceAtLeast((float)(topCap + this.a(4.0f)), (float)8.0f);
        float slotW = itemId != 0 ? slotSz + this.a(5.0f) : 0.0f;
        int[] expInfo = this.expToNext(jd3);
        String lvStr = "Lv." + jd3.g();
        float lvW = l2.a(lvStr, subScale) + this.a(6.0f);
        int n2 = this.c.c(jd3);
        Texture texture = this.c.d().b("party/gender/" + this.f(n2) + "-glyph");
        String string = texture == null ? this.g(n2) : "";
        float f6 = RangesKt.coerceAtLeast((float)(topCap), (float)1.0f);
        float f7 = texture != null ? f6 * 0.4375f : (((CharSequence)string).length() > 0 ? l2.a(string, topScale) : 0.0f);
        float genderW = f7 > 0.0f ? f7 + this.a(4.0f) : 0.0f;
        String statusStr = com.monmmo.client.z.l.z.a.a(jd3.i());
        if (statusStr == null && isFainted) {
            statusStr = "FNT";
        }
        String pillStr = statusStr != null ? statusStr : (isLead ? "Following" : null);
        float pillW = pillStr != null ? l2.a(pillStr, pillScale) + this.a(10.0f) : 0.0f;
        float nameRoom = RangesKt.coerceAtLeast((float)(contentW - lvW - genderW - (tall ? 0.0f : slotW)), (float)20.0f);
        String fullName = this.c.a(jd3);
        boolean pillOnNameRow = false;
        if (pillStr != null && !tall) {
            float fullW = l2.a(fullName, topScale);
            float withPill = nameRoom - pillW - this.a(5.0f);
            if (withPill >= Math.min(fullW, nameRoom * 0.45f)) {
                pillOnNameRow = true;
                nameRoom = withPill;
            }
        }
        String nameStr = l2.a(fullName, nameRoom, topScale);
        l2.a(this.d.g(), nameStr, contentX, topY, topScale);
        float genderX = contentX + l2.a(nameStr, topScale) + this.a(4.0f);
        if (texture != null) {
            l2.a(texture, genderX, topY - f6, f7, f6);
        } else if (((CharSequence)string).length() > 0) {
            l2.a(this.h(n2), string, genderX, topY, topScale);
        }
        l2.b(this.d.h(), lvStr, contentRight, topY - (topCap - subCap) * 0.5f, subScale);

        float rowY = barY + barH + rowGap;
        float afterPill = tall ? contentX : genderX + genderW - this.a(4.0f) + this.a(5.0f);
        if (pillStr != null && (tall || pillOnNameRow)) {
            float px = pillOnNameRow ? afterPill : contentX;
            float py = pillOnNameRow ? topY - topCap * 0.5f - pillH * 0.5f : rowY;
            boolean status = statusStr != null;
            Color pf = status ? this.v.a(0.976f, 0.502f, 0.576f, 0.25f) : this.v.a(0.180f, 0.140f, 0.320f, 0.85f);
            Color pb = status ? this.v.a(0.976f, 0.502f, 0.576f, 0.85f) : this.v.a(0.741f, 0.604f, 1.000f, 0.75f);
            l2.a(pf, pb, px, py, pillW, pillH, pillH / 2.0f, 1.0f);
            l2.a(status ? this.d.g() : this.d.i(), pillStr, px + this.a(5.0f), py + (pillH + l2.b(pillScale)) * 0.5f, pillScale);
            afterPill = px + pillW + this.a(5.0f);
        }
        // Held item: its own framed slot, never over the sprite.
        float rowLeftEnd = tall ? (pillStr != null ? afterPill : contentX) : 0.0f;
        if (itemId != 0) {
            float sx;
            float sy;
            if (tall) {
                sx = rowLeftEnd;
                sy = rowY + (pillH - slotSz) * 0.5f;
                rowLeftEnd = sx + slotW;
            } else {
                sx = contentRight - lvW - slotSz - this.a(2.0f);
                sy = topY - topCap * 0.5f - slotSz * 0.5f;
            }
            this.drawItemSlot(l2, itemId, sx, sy, slotSz);
        }
        Integer maxHpObj = this.c.f(jd3);
        String hpText = maxHpObj != null && maxHpObj > 0 ? jd3.h() + " / " + maxHpObj : jd3.h() + " / ?";
        float hpTextW = l2.a(hpText, subScale);
        l2.b(this.d.h(), hpText, contentRight, barY + barH * 0.5f + subCap * 0.5f, subScale);
        float barW = RangesKt.coerceAtLeast((float)(contentRight - contentX - hpTextW - this.a(8.0f)), (float)36.0f);
        com.monmmo.client.z.l.a barRect = new com.monmmo.client.z.l.a(contentX, barY, barW, barH);
        this.a(l2, barRect, jd3.h(), maxHpObj);
        // EXP bar under the HP bar, and (tall plates) how much EXP the next level still needs.
        float expF = expInfo != null ? expInfo[1] / 1000.0f : 0.0f;
        l2.a(this.v.a(0.165f, 0.188f, 0.290f, 0.92f), contentX, expY, barW, expH, expH / 2.0f);
        if (expF > 0.0f) {
            l2.a(this.v.a(0.247f, 0.780f, 0.961f, 1.0f), contentX, expY, Math.max(expH, barW * Math.min(1.0f, expF)), expH, expH / 2.0f);
        }
        if (tall && expInfo != null) {
            String expStr = expInfo[0] < 0 ? "Max level" : this.fmtInt(expInfo[0]) + " EXP to Lv." + (jd3.g() + 1);
            float expScale = pillScale;
            float room = contentRight - rowLeftEnd - this.a(4.0f);
            if (l2.a(expStr, expScale) > room && expInfo[0] >= 0) {
                expStr = this.fmtInt(expInfo[0]) + " to Lv." + (jd3.g() + 1);
            }
            if (l2.a(expStr, expScale) > room && expInfo[0] >= 0) {
                expStr = this.fmtInt(expInfo[0]);
            }
            if (l2.a(expStr, expScale) <= room) {
                l2.b(this.v.a(0.560f, 0.840f, 0.980f, 0.95f), expStr, contentRight, rowY + (pillH + l2.b(expScale)) * 0.5f, expScale);
            }
        }
    }

    /** {EXP still needed for the next level (-1 at the level cap), progress through this level in 1/1000}, or null if unknown. */
    private final int[] expToNext(jd jd2) {
        int level = jd2.g();
        if (level >= 100) {
            return new int[]{-1, 1000};
        }
        try {
            com.monmmo.client.ab.fc table = this.c.e();
            if (table == null) {
                return null;
            }
            int exp = jd2.k();
            // the growth table may be indexed from level 0 or 1: take the pair that brackets our exp
            int[] offs = new int[]{1, 0, 2};
            for (int off : offs) {
                Integer lo = table.a(jd2.d(), level + off - 1);
                Integer hi = table.a(jd2.d(), level + off);
                if (lo != null && hi != null && hi > lo && exp >= lo && exp < hi) {
                    return new int[]{hi - exp, (int)(1000L * (long)(exp - lo) / (long)(hi - lo))};
                }
            }
        }
        catch (Throwable t) {
            // unknown species/growth: just leave the EXP row out
        }
        return null;
    }

    private final String fmtInt(int n) {
        return String.format(java.util.Locale.ROOT, "%,d", n);
    }

    private final void drawItemSlot(l l2, int itemId, float x, float y, float sz) {
        float r = RangesKt.coerceAtMost((float)this.a(4.0f), (float)(sz * 0.3f));
        l2.a(this.v.a(0.110f, 0.125f, 0.220f, 0.92f), this.v.a(0.620f, 0.560f, 0.860f, 0.80f), x, y, sz, sz, r, 1.0f);
        Texture tex = this.c.l(itemId);
        if (tex == null) {
            tex = this.c.d().b("party/marker-item");
        }
        float pad = RangesKt.coerceAtLeast((float)(sz * 0.08f), (float)1.0f);
        if (tex != null) {
            l2.a(tex, x + pad, y + pad, sz - pad * 2.0f, sz - pad * 2.0f);
        } else {
            float f = sz * 0.4f;
            l2.b(this.v.a(this.d.i().r, this.d.i().g, this.d.i().b, this.d.i().a), x + (sz - f) / 2.0f, y + (sz - f) / 2.0f, f, f);
        }
    }

    private final void a(l l2, int n, float f2, float f3, float f4) {
        Texture texture;
        float f5 = RangesKt.coerceAtMost((float)this.a(24.0f), (float)f4);
        float f6 = f2 + f4 - f5;
        float f7 = f3 + f4 - f5;
        l2.b(this.v.a(this.i, this.i.o()), f6, f7, f5, f5);
        Texture texture2 = this.c.l(n);
        if (texture2 == null) {
            texture2 = this.c.d().b("party/marker-item");
        }
        if ((texture = texture2) != null) {
            l2.a(texture, f6, f7, f5, f5);
        } else {
            float f8 = f5 * 0.5f;
            l2.b(this.v.a(this.d.i().r, this.d.i().g, this.d.i().b, this.d.i().a), f6 + (f5 - f8) / 2.0f, f7 + (f5 - f8) / 2.0f, f8, f8);
        }
    }

    private final void a(l l2) {
        int n = this.k();
        if (n < 0) {
            return;
        }
        jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)n);
        if (jd2 == null) {
            return;
        }
        jd jd3 = jd2;
        float f2 = this.a(48.0f);
        l2.a(this.c.a(jd3.d(), jd3.o()), this.p.d() - f2 / 2.0f, this.p.e() - f2 / 2.0f, f2, f2);
    }

    private final String f(int n) {
        switch (n) {
            case 0: return "m";
            case 1: return "f";
            default: return "none";
        }
    }

    private final String g(int n) {
        switch (n) {
            case 0: return "M";
            case 1: return "F";
            default: return "";
        }
    }

    private final Color h(int n) {
        switch (n) {
            case 0: return this.d.s();
            case 1: return this.d.t();
            default: return this.d.h();
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, int n, Integer n2) {
        float f2 = RangesKt.coerceAtMost((float)this.a(7.0f), (float)a2.d());
        float f3 = a2.b() + (a2.d() - f2) / 2.0f;
        float radius = f2 / 2.0f;
        l2.a(this.v.a(0.165f, 0.188f, 0.290f, 0.92f), a2.a(), f3, a2.c(), f2, radius);
        if (n2 == null || n2 <= 0) {
            return;
        }
        float f4 = RangesKt.coerceIn((float)((float)n / (float)n2.intValue()), (float)0.0f, (float)1.0f);
        Color color = f4 <= 0.2f ? this.d.o() : (f4 <= 0.5f ? this.d.n() : this.d.m());
        if (f4 > 0.0f) {
            float fillW = Math.min(a2.c(), Math.max(f2, a2.c() * f4));
            l2.a(color, a2.a(), f3, fillW, f2, radius);
        }
    }

    public final boolean a(int n, int n2) {
        block5: {
            block4: {
                boolean bl = 0 <= n ? n < ((Collection)this.b.b()).size() : false;
                if (!bl) break block4;
                if ((0 <= n2 ? n2 < ((Collection)this.b.b()).size() : false) && n != n2) break block5;
            }
            return false;
        }
        if (this.e.b() || !this.e.a()) {
            System.out.println((Object)"party rail: REORDER refused -- the field is busy");
            return false;
        }
        boolean bl = this.e.a(n, n2);
        String string = "party rail: REORDER slot " + (n + 1) + " <-> " + (n2 + 1) + " -- C2S 0x09 " + (bl ? "sent; the cells move when the server's 0x16 deltas land" : "NOT sent (no game channel)");
        System.out.println((Object)string);
        return bl;
    }

    public final boolean a(int n) {
        Object object;
        block7: {
            block6: {
                if (!(0 <= n ? n < ((Collection)this.b.b()).size() : false)) {
                    return false;
                }
                if (this.e.b() || !this.e.a()) {
                    this.t();
                    System.out.println((Object)"party rail: SET FOLLOWER refused -- the field is busy");
                    return true;
                }
                this.t();
                if (n == 0) {
                    System.out.println((Object)"party rail: SET FOLLOWER -- slot 1 already leads, nothing sent");
                    return true;
                }
                jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)n);
                if (jd2 == null) break block6;
                String string = this.c.a(jd2);
                object = string;
                if (string != null) break block7;
            }
            object = "slot " + (n + 1);
        }
        Object object2 = object;
        boolean bl = this.e.a(n, 0);
        String string = "party rail: SET FOLLOWER " + (String)object2 + " (slot " + (n + 1) + " -> 1) -- C2S 0x09 " + (bl ? "sent; the lead changes when the server's 0x16 deltas and 0x2B land" : "NOT sent (no game channel)");
        System.out.println((Object)string);
        return true;
    }

    public final void t() {
        this.p.g();
    }

    private final Pair B() {
        if (Gdx.input == null) {
            return null;
        }
        if (Gdx.graphics == null) {
            return null;
        }
        return TuplesKt.to((Object)Float.valueOf(cy.a.f()), (Object)Float.valueOf(cy.a.d() - (float)cy.a.g()));
    }

    public final InputProcessor u() {
        return this.S;
    }

    private final boolean a(float f2, float f3, int n) {
        a a2 = this.a(f2, f3);
        if (a2 == null) {
            this.p.g();
            return false;
        }
        if (a2.a() == -1) {
            this.p.g();
            Function0 function0 = this.n;
            if (function0 != null) {
                function0.invoke();
            }
            return true;
        }
        jd jd2 = (jd)CollectionsKt.getOrNull((List)this.b.b(), (int)a2.a());
        if (jd2 == null) {
            return true;
        }
        jd jd3 = jd2;
        switch (n) {
            case 1: {
                this.b(a2.a());
                break;
            }
            case 0: {
                this.p.a(a2.a(), jd3.a(), f2, f3);
            }
        }
        return true;
    }

    private static final Texture a(cc cc2, jd jd2) {
        Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
        return com.monmmo.client.z.m.a(cc2.c, jd2.d(), false, 2, null);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static final Float b(cc cc2, jd jd2) {
        Intrinsics.checkNotNullParameter((Object)jd2, (String)"");
        Integer n = cc2.c.f(jd2);
        Integer n2 = n;
        if (n == null) return null;
        Integer n3 = n2;
        int n4 = ((Number)n3).intValue();
        boolean bl = false;
        if (n4 <= 0) return null;
        boolean bl2 = true;
        if (!bl2) return null;
        Integer n5 = n3;
        n2 = n5;
        if (n5 == null) return null;
        n4 = ((Number)n2).intValue();
        bl = false;
        Float f2 = Float.valueOf(RangesKt.coerceIn((float)((float)jd2.h() / (float)n4), (float)0.0f, (float)1.0f));
        return f2;
    }

    private static final boolean a(List list, cc cc2, com.monmmo.client.z.l.a a2) {
        boolean bl;
        block3: {
            Iterable iterable = list;
            boolean bl2 = false;
            if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                bl = true;
            } else {
                for (Object t2 : iterable) {
                    com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)t2;
                    boolean bl3 = false;
                    if (!cc2.b(a2, a3)) continue;
                    bl = false;
                    break block3;
                }
                bl = true;
            }
        }
        return bl;
    }

    private static final com.monmmo.client.z.l.a a(List list, com.monmmo.client.z.l.a a2, List list2, cc cc2, float f2) {
        Collection collection2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)list, (int)10));
        for (Object t2 : list) {
            float f3 = ((Number)t2).floatValue();
            collection2.add(new com.monmmo.client.z.l.a(f2, f3, a2.c(), a2.d()));
        }
        Collection filtered = new ArrayList();
        for (Object t2 : collection2) {
            com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)t2;
            if (cc.a(list2, cc2, a3)) {
                filtered.add(t2);
            }
        }
        Iterator iterator = filtered.iterator();
        if (!iterator.hasNext()) {
            return null;
        }
        com.monmmo.client.z.l.a best = (com.monmmo.client.z.l.a)iterator.next();
        float f4 = Math.abs(best.b() - a2.b());
        while (iterator.hasNext()) {
            com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)iterator.next();
            float f5 = Math.abs(a5.b() - a2.b());
            if (Float.compare(f4, f5) > 0) {
                best = a5;
                f4 = f5;
            }
        }
        return best;
    }

    public static final class a {
        private final int a;
        private final float b;
        private final float c;
        private final float d;

        public a(int n, float f, float f2, float f3) {
            this.a = n;
            this.b = f;
            this.c = f2;
            this.d = f3;
        }

        public final int a() {
            return this.a;
        }

        public final float b() {
            return this.b;
        }

        public final float c() {
            return this.c;
        }

        public final float d() {
            return this.d;
        }

        public final com.monmmo.client.z.l.a e() {
            return new com.monmmo.client.z.l.a(this.b - this.d / 2.0f, this.c - this.d / 2.0f, this.d, this.d);
        }

        public final boolean a(float f, float f2, float f3) {
            float f4 = f - this.b;
            float f5 = f2 - this.c;
            float f6 = this.d / 2.0f + f3;
            return f4 * f4 + f5 * f5 <= f6 * f6;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
