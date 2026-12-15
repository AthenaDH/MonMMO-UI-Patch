/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.InputAdapter
 *  com.badlogic.gdx.InputProcessor
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  com.monmmo.d.a
 *  com.monmmo.d.e
 *  com.monmmo.d.h
 *  com.monmmo.d.n
 *  com.monmmo.d.n$a
 *  com.monmmo.d.p
 *  com.monmmo.d.z
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.monmmo.client.z.ba;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.bv;
import com.monmmo.client.z.g.aq;
import com.monmmo.client.z.g.ar;
import com.monmmo.client.z.g.as;
import com.monmmo.client.z.g.au;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.by;
import com.monmmo.client.z.g.cm;
import com.monmmo.client.z.g.cp;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dc;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dv;
import com.monmmo.client.z.g.fe;
import com.monmmo.client.z.g.fh;
import com.monmmo.client.z.g.fm;
import com.monmmo.client.z.g.s;
import com.monmmo.client.z.g.t;
import com.monmmo.client.z.g.u;
import com.monmmo.client.z.l;
import com.monmmo.d.e;
import com.monmmo.d.h;
import com.monmmo.d.n;
import com.monmmo.d.p;
import com.monmmo.d.z;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;

public final class dt {
    public static final a a = new a(null);
    private db b;
    private dc c;
    private aq d;
    private final HashMap e;
    private final ArrayList f;
    private String g;
    private final LinkedHashMap h;
    private final dv i;
    private final Color j;
    private final Color k;
    private final Color l;
    private com.monmmo.client.z.l.a m;
    private float n;
    private float o;
    private float p;
    private float q;
    private int r;
    private db s;
    private float t;
    private db u;
    private Function0 v;
    private Function1 w;
    private float x;
    private float y;
    private boolean z;
    private boolean A;
    private float B;
    private boolean C;
    private float D;
    private float E;
    private int F;
    private String G;
    private boolean H;
    private Function1 I;
    private Function1 J;
    private String K;
    private final ArrayList L;
    private int M;
    private final HashSet N;
    private final HashMap O;
    private String P;
    private int Q;
    private com.monmmo.client.z.l.a R;
    private List S;
    private List T;
    private Function1 U;
    private Function1 V;
    private ar.b W;
    private long X;
    private Function1 Y;
    private final Set Z;
    private Function1 aa;
    private Function2 ab;
    private l ac;
    private Texture ad;
    private final Color ae;
    private final Color af;
    private final Color ag;
    private final Color ah;
    private final InputProcessor ai;
    private static final Set aj;

    public dt(final aq aq2, db db2) {
        Intrinsics.checkNotNullParameter((Object)aq2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        this.b = db2;
        this.c = new dc();
        this.d = aq2;
        this.e = new HashMap();
        this.f = new ArrayList();
        this.h = new LinkedHashMap();
        this.i = new dv("fluidity");
        this.j = new Color();
        this.k = new Color();
        this.l = new Color();
        this.n = Float.NaN;
        this.p = 1.0f;
        this.q = Float.NaN;
        this.r = -1;
        this.u = db.a.a();
        this.v = dt::X;
        this.w = arg -> Boolean.valueOf(com.monmmo.client.z.p.c.a.c(((Number)arg).intValue()));
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.F = -1;
        this.L = new ArrayList();
        this.M = -1;
        this.N = new HashSet();
        this.O = new HashMap();
        this.Q = -1;
        this.S = CollectionsKt.emptyList();
        this.T = CollectionsKt.emptyList();
        this.U = arg -> dt.l((String)arg);
        this.V = arg -> dt.j((com.monmmo.client.z.l.a)arg);
        this.W = new ar.b(null, arg -> dt.m((String)arg), 1, null);
        this.X = -1L;
        this.Y = arg -> dt.c(((Number)arg).intValue());
        this.Z = new HashSet();
        this.ae = new Color();
        this.af = new Color();
        this.ag = new Color();
        this.ah = new Color();
        this.ai = (InputProcessor)new InputAdapter(){
            private boolean c;

            private final Boolean a(com.monmmo.client.z.l.a var1_1, float var2_2, float var3_3, int var4_4, int var5_5) {
                Iterator var6_6 = CollectionsKt.asReversedMutable((List)dt.this.f).iterator();
                while (var6_6.hasNext()) {
                    String var7_7 = ((fh)var6_6.next()).a();
                    by var8_8 = (by)dt.this.e.get(fh.d(var7_7));
                    if (var8_8 == null) continue;
                    com.monmmo.client.z.l.a v0 = dt.this.b(var7_7, var1_1);
                    boolean v1 = v0 != null ? v0.a(var2_2, var3_3) : false;
                    if (v1) {
                        dt.this.h(var7_7);
                        return true;
                    }
                    fe var9_9 = var8_8.a(var2_2, var3_3, var1_1, dt.this.a(), dt.this.g(var1_1), dt.this.m());
                    if (var9_9.e()) {
                        dt.this.c(var7_7);
                        dt.this.G = var7_7;
                        dt.this.F = var4_4;
                        return by.a(var8_8, var2_2, var3_3, var1_1, dt.this.a(), false, dt.this.g(var1_1), dt.this.m(), 16, null);
                    }
                    com.monmmo.client.z.l.a var10_10 = var8_8.a(var1_1, dt.this.a(), dt.this.g(var1_1));
                    if (!var10_10.a(var2_2, var3_3)) continue;
                    dt.this.c(var7_7);
                    dt.this.G = var7_7;
                    dt.this.F = var4_4;
                    com.monmmo.client.z.l.a var11_11 = bh.a.d(var10_10, dt.this.a());
                    if (var5_5 == 1) {
                        cp v2 = (cp)dt.this.h.get(fh.d(var7_7));
                        boolean v3 = v2 != null ? v2.b(var2_2, var3_3, var11_11) : false;
                        if (v3) {
                            dt.this.z = true;
                            return true;
                        }
                    }
                    Float v4 = null;
                    l var15_12 = dt.this.ac;
                    if (var15_12 != null) {
                        cp v5 = (cp)dt.this.h.get(fh.d(var7_7));
                        v4 = v5 != null ? Float.valueOf(v5.a(var15_12, dt.this.a())) : null;
                    }
                    float var12_16 = v4 != null ? v4.floatValue() : dt.this.a().f();
                    boolean var13_17 = dt.this.i() && var3_3 < var11_11.e() - var12_16;
                    if (var13_17) {
                        dt.this.A = true;
                        dt.this.B = var3_3;
                        cp var14_18 = (cp)dt.this.h.get(fh.d(var7_7));
                        if (var14_18 != null && !var14_18.d(var2_2, var3_3, var11_11)) {
                            dt.this.C = true;
                            dt.this.D = var2_2;
                            dt.this.E = var3_3;
                            return true;
                        }
                    }
                    cp v9 = (cp)dt.this.h.get(fh.d(var7_7));
                    boolean v10 = v9 != null ? v9.a(var2_2, var3_3, var11_11) : false;
                    if (v10) {
                        dt.this.z = true;
                        return true;
                    }
                    if (var13_17) {
                        return true;
                    }
                    return by.a(var8_8, var2_2, var3_3, var1_1, dt.this.a(), false, dt.this.g(var1_1), 0.0f, 80, null);
                }
                return null;
            }

            private final boolean b(com.monmmo.client.z.l.a a2, float f2, float f3, int n2, int n3) {
                Object object = this.a(a2, f2, f3, n2, n3);
                if (object != null) {
                    return true;
                }
                String string = dt.this.v();
                if (string == null) {
                    return true;
                }
                if (((Boolean)dt.this.o().invoke()).booleanValue() && dt.this.f(string)) {
                    dt.this.h(string);
                } else {
                    dt.this.c(string);
                }
                return true;
            }

            public boolean touchDown(int n2, int n3, int n4, int n5) {
                if (!dt.this.t()) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = dt.this.m;
                if (a2 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = a2;
                if (dt.this.G != null && n4 != dt.this.F) {
                    float f2 = n2;
                    float f3 = a3.d() - (float)n3;
                    Iterator iterator = CollectionsKt.asReversedMutable((List)dt.this.f).iterator();
                    while (iterator.hasNext()) {
                        String string = ((fh)iterator.next()).a();
                        com.monmmo.client.z.l.a a4 = dt.this.b(string, a3);
                        boolean bl2 = a4 != null ? a4.a(f2, f3) : false;
                        if (bl2) {
                            dt.this.R();
                            dt.this.h(string);
                            break;
                        }
                        by byObj = (by)dt.this.e.get(fh.d(string));
                        com.monmmo.client.z.l.a winRect = byObj != null ? byObj.a(a3, dt.this.a(), dt.this.g(a3)) : null;
                        boolean bl3 = winRect != null ? winRect.a(f2, f3) : false;
                        if (!bl3) continue;
                    }
                    return true;
                }
                float f4 = n2;
                float f5 = a3.d() - (float)n3;
                dt.this.x = f4;
                dt.this.y = f5;
                dt.this.z = false;
                dt.this.A = false;
                dt.this.C = false;
                String string = dt.this.A();
                if (dt.this.v() != null) {
                    return this.b(a3, f4, f5, n4, n5);
                }
                if (string != null) {
                    com.monmmo.client.z.l.a popRect = dt.this.R;
                    if (popRect != null && popRect.a(f4, f5)) {
                        Iterator iterator = ((Iterable)dt.this.T).iterator();
                        int n6 = 0;
                        while (iterator.hasNext()) {
                            int n7 = n6++;
                            com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)iterator.next();
                            if (!a5.a(f4, f5)) continue;
                            u u2 = (u)CollectionsKt.getOrNull((List)dt.this.S, (int)n7);
                            if (u2 == null) break;
                            dt.a(dt.this, u2, a3, false, 4, null);
                            break;
                        }
                        return true;
                    }
                    dt.this.D();
                }
                // A press inside an open window belongs to that window, not to the dock tabs drawn under it.
                Object object = WindowOcclusion.covers(dt.this, f4, f5, a3) ? (Object)aq.b.c.a : dt.this.d.a(f4, f5, dt.this.b(a3), dt.this.j());
                Object object3 = dt.this.i() && !dt.this.d.d() && object instanceof aq.b.d ? (aq.b)aq.b.c.a : object;
                if (object3 instanceof aq.b.d) {
                    dt.this.x();
                    return true;
                }
                if (object3 instanceof aq.b.b_) {
                    String string2 = ((aq.b.b_)object3).a();
                    if (string != null && fh.a(string2, string)) {
                        return true;
                    }
                    dt.this.e(string2, a3);
                    return true;
                }
                if (object3 instanceof aq.b.a) {
                    return true;
                }
                if (!(object3 instanceof aq.b.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                Boolean hitRes = this.a(a3, f4, f5, n4, n5);
                if (hitRes != null) {
                    return hitRes.booleanValue();
                }
                if (((Boolean)dt.this.o().invoke()).booleanValue()) {
                    dt.a(dt.this, null, 1, null);
                }
                dt.this.g();
                return false;
            }

            public boolean touchDragged(int n2, int n3, int n4) {
                if (!dt.this.t()) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = dt.this.m;
                if (a2 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = a2;
                if (dt.this.G != null && n4 != dt.this.F) {
                    return true;
                }
                float f2 = n2;
                float f3 = a3.d() - (float)n3;
                dt.this.x = f2;
                dt.this.y = f3;
                String string2 = dt.this.G;
                if (string2 == null) {
                    return false;
                }
                if (dt.this.A) {
                    float f4;
                    by byObj = (by)dt.this.e.get(fh.d(string2));
                    com.monmmo.client.z.l.a winRect = byObj != null ? byObj.a(a3, dt.this.a(), dt.this.g(a3)) : null;
                    if (winRect == null) {
                        return false;
                    }
                    com.monmmo.client.z.l.a a4 = bh.a.d(winRect, dt.this.a());
                    if (dt.this.z) {
                        cp cp2 = (cp)dt.this.h.get(fh.d(string2));
                        boolean bl2 = cp2 != null ? cp2.c(f2, f3, a4) : false;
                        if (bl2) {
                            dt.this.B = f3;
                            return true;
                        }
                    }
                    if (dt.this.C) {
                        float f5;
                        f4 = f2 - dt.this.D;
                        if (f4 * f4 + (f5 = f3 - dt.this.E) * f5 <= 100.0f) {
                            return true;
                        }
                        dt.this.C = false;
                    }
                    f4 = dt.this.a().f();
                    while (f3 - dt.this.B >= f4) {
                        cp cp3 = (cp)dt.this.h.get(fh.d(string2));
                        if (cp3 != null) {
                            cp3.a(1, a4);
                        }
                        dt.this.B = dt.this.B + f4;
                    }
                    while (dt.this.B - f3 >= f4) {
                        cp cp4 = (cp)dt.this.h.get(fh.d(string2));
                        if (cp4 != null) {
                            cp4.a(-1, a4);
                        }
                        dt.this.B = dt.this.B - f4;
                    }
                    return true;
                }
                if (dt.this.z) {
                    by byObj = (by)dt.this.e.get(fh.d(string2));
                    com.monmmo.client.z.l.a winRect = byObj != null ? byObj.a(a3, dt.this.a(), dt.this.g(a3)) : null;
                    if (winRect == null) {
                        return false;
                    }
                    cp cp5 = (cp)dt.this.h.get(fh.d(string2));
                    return cp5 != null ? cp5.c(f2, f3, bh.a.d(winRect, dt.this.a())) : false;
                }
                by by2 = (by)dt.this.e.get(fh.d(string2));
                if (by2 == null || !by2.b()) {
                    return false;
                }
                by2.a(f2, f3, a3, dt.this.a());
                return true;
            }

            public boolean touchUp(int n2, int n3, int n4, int n5) {
                block14: {
                    if (dt.this.i()) {
                        dt.this.x = Float.NaN;
                        dt.this.y = Float.NaN;
                    }
                    if (!dt.this.t()) {
                        dt.this.C = false;
                        dt.this.G = null;
                        dt.this.F = -1;
                        dt.this.z = false;
                        dt.this.A = false;
                        return false;
                    }
                    String string2 = dt.this.G;
                    if (string2 == null) {
                        return false;
                    }
                    if (n4 != dt.this.F) {
                        return true;
                    }
                    dt.this.G = null;
                    boolean bl2 = dt.this.A;
                    dt.this.A = false;
                    if (dt.this.C) {
                        dt.this.C = false;
                        com.monmmo.client.z.l.a a2 = dt.this.m;
                        if (a2 == null) {
                            return true;
                        }
                        by byObj = (by)dt.this.e.get(fh.d(string2));
                        com.monmmo.client.z.l.a winRect = byObj != null ? byObj.a(a2, dt.this.a(), dt.this.g(a2)) : null;
                        if (winRect == null) {
                            return true;
                        }
                        cp cp2 = (cp)dt.this.h.get(fh.d(string2));
                        if (cp2 == null) {
                            return true;
                        }
                        if (cp2.a(dt.this.D, dt.this.E, bh.a.d(winRect, dt.this.a()))) {
                            cp2.f();
                        }
                        return true;
                    }
                    if (dt.this.z) {
                        dt.this.z = false;
                        cp cp4 = (cp)dt.this.h.get(fh.d(string2));
                        if (cp4 != null) {
                            cp4.f();
                        }
                        return true;
                    }
                    if (bl2) {
                        return true;
                    }
                    by by2 = (by)dt.this.e.get(fh.d(string2));
                    if (by2 == null || !by2.b()) {
                        return false;
                    }
                    by2.c();
                    Function2 function2 = dt.this.L();
                    if (function2 == null) break block14;
                    function2.invoke((Object)fh.d(string2), (Object)by2.a());
                }
                return true;
            }

            public boolean touchCancelled(int n2, int n3, int n4, int n5) {
                if (dt.this.i()) {
                    dt.this.x = Float.NaN;
                    dt.this.y = Float.NaN;
                }
                if (!dt.this.t()) {
                    return false;
                }
                if (dt.this.G == null) {
                    return false;
                }
                if (n4 != dt.this.F) {
                    return true;
                }
                dt.this.R();
                return true;
            }

            public boolean keyDown(int n2) {
                if (!dt.this.t()) {
                    return false;
                }
                this.c = false;
                String string = dt.this.v();
                if (string != null) {
                    String string3 = dt.this.f();
                    if (!(string3 != null && fh.a(string3, string)) && dt.this.f.contains(fh.d(string))) {
                        dt.this.c(string);
                    }
                }
                boolean bl3 = (Boolean)dt.this.p().invoke((Object)n2);
                if ((n2 == 111 || bl3) && dt.this.A() != null) {
                    dt.this.D();
                    return true;
                }
                if (bl3) {
                    String string4 = dt.this.U();
                    if (string4 != null) {
                        String string5 = dt.this.f();
                        if (!(string5 != null && fh.a(string5, string4))) {
                            dt.this.c(string4);
                        }
                    }
                }
                boolean bl5 = dt.this.G();
                boolean bl6 = dt.this.a(n2);
                if (!bl6 && bl3 && dt.this.V()) {
                    return true;
                }
                if (!bl6 && n2 == 111 && dt.this.T() != null) {
                    return true;
                }
                if (!bl6 && n2 == 111 && dt.this.v() == null) {
                    dt.this.x();
                    return true;
                }
                if (dt.this.G() && dt.a.a().contains(n2)) {
                    this.c = true;
                }
                if (bl6 && !bl5 && dt.this.G() && !com.monmmo.client.z.p.c.a.b(n2)) {
                    this.c = true;
                }
                return bl6 || dt.this.G() && au.a.a(n2);
            }

            public boolean keyTyped(char c2) {
                if (!dt.this.t()) {
                    return false;
                }
                if (this.c) {
                    this.c = false;
                    return true;
                }
                if (!dt.this.G()) {
                    return false;
                }
                String string2 = dt.this.e();
                if (string2 == null) {
                    return false;
                }
                cp cp2 = (cp)dt.this.h.get(fh.d(string2));
                return cp2 != null ? cp2.a(c2) : false;
            }

            public boolean mouseMoved(int n2, int n3) {
                if (!dt.this.t()) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = dt.this.m;
                if (a2 == null) {
                    return false;
                }
                dt.this.x = n2;
                dt.this.y = a2.d() - (float)n3;
                return false;
            }

            public boolean scrolled(float f2, float f3) {
                int n2;
                if (!dt.this.t()) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = dt.this.m;
                if (a2 == null) {
                    return false;
                }
                String string2 = dt.this.e();
                if (string2 == null) {
                    return false;
                }
                by byObj = (by)dt.this.e.get(fh.d(string2));
                com.monmmo.client.z.l.a object2 = byObj != null ? byObj.a(a2, dt.this.a(), dt.this.g(a2)) : null;
                if (object2 == null) {
                    return false;
                }
                if (!object2.a(dt.this.r(), dt.this.s())) {
                    return false;
                }
                if (f3 > 0.0f) {
                    n2 = Math.max(1, Math.round(f3));
                } else if (f3 < 0.0f) {
                    n2 = Math.min(-1, Math.round(f3));
                } else {
                    return false;
                }
                int n3 = n2;
                cp cp2 = (cp)dt.this.h.get(fh.d(string2));
                return cp2 != null ? cp2.a(n3, bh.a.d(object2, dt.this.a())) : false;
            }
        };
    }

    public /* synthetic */ dt(aq aq2, db db2, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            db2 = db.a.a();
        }
        this(aq2, db2);
    }

    public final db a() {
        return this.b;
    }

    public final void a(db db2) {
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        this.b = db2;
    }

    public final dc b() {
        return this.c;
    }

    public final void a(dc dc2) {
        Intrinsics.checkNotNullParameter((Object)dc2, (String)"");
        this.c = dc2;
    }

    public final db a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return this.c.a(new dc.b.c(string, string, null));
    }

    public final aq c() {
        return this.d;
    }

    public final List d() {
        return this.f;
    }

    public final boolean b(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return this.f.contains(fh.d(string)) || this.L.contains(fh.d(string));
    }

    public final List a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.H) {
            return CollectionsKt.emptyList();
        }
        float f2 = this.g(a2);
        Iterable iterable = this.f;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl3 = false;
        Iterable iterable3 = iterable2;
        boolean bl4 = false;
        Iterator iterator = iterable3.iterator();
        while (iterator.hasNext()) {
            String string = ((fh)iterator.next()).a();
            by by2 = (by)this.e.get(fh.d(string));
            com.monmmo.client.z.l.a a3 = by2 != null ? by2.a(a2, this.b, f2) : null;
            if (a3 == null) continue;
            collection.add(a3);
        }
        return (List)collection;
    }

    public final String e() {
        fh fh2 = (fh)CollectionsKt.lastOrNull((List)this.f);
        return fh2 != null ? fh2.a() : null;
    }

    public final String f() {
        return this.g;
    }

    public final void c(String string) {
        if (string == null || !this.f.contains(fh.d(string))) {
            this.g = null;
            return;
        }
        this.f.remove(fh.d(string));
        this.f.add(fh.d(string));
        this.g = string;
        this.d.a(string);
    }

    public final void g() {
        this.g = null;
        this.d.a((String)null);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean d(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        if (!this.H) return false;
        cp cp2 = this.W();
        if (cp2 == null) return false;
        String string2 = cp2.a();
        if (string2 == null) {
            return false;
        }
        boolean bl2 = fh.a(string2, string);
        if (!bl2) return false;
        return true;
    }

    public final void a(cp cp2) {
        Intrinsics.checkNotNullParameter((Object)cp2, (String)"");
        ((Map)this.h).put(fh.d(cp2.a()), cp2);
    }

    public final cp e(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return (cp)this.h.get(fh.d(string));
    }

    public final void a(float f2) {
        float f3 = Math.abs(f2) <= Float.MAX_VALUE && f2 > 0.0f ? f2 : 0.0f;
        if (!(f3 == this.o)) {
            this.o = f3;
            this.n = Float.NaN;
            this.p = 1.0f;
        }
    }

    public final float h() {
        return this.o <= 0.0f ? 0.0f : RangesKt.coerceAtLeast((float)(this.o * this.p), (float)1.0f);
    }

    public final boolean i() {
        return this.o > 0.0f;
    }

    public final db j() {
        float f2 = this.h();
        if (f2 <= 0.0f) {
            float cap = 1.54f;
            if (this.m != null && this.m.c() > 0.0f) {
                cap = Math.min(1.54f, Math.max(1.0f, this.m.c() * 0.88f / 1100.0f));
            }
            f2 = cap;
        }
        f2 = f2 * HudLayout.getScale("dock");
        db db2 = this.b;
        if (this.s != db2 || !(this.t == f2)) {
            float txtScale = this.i() ? f2 : Math.min(f2, 1.38f);
            this.u = db.a(db2, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, db2.r() * f2, db2.s() * f2, db2.t() * f2, 0, db2.v() * txtScale, this.i() ? db2.w() * f2 : db2.w(), db2.x() * f2, db2.y() * f2, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, db2.F() * txtScale, 0.0f, db2.H() * txtScale, null, -129499137, 21, null);
            this.s = db2;
            this.t = f2;
        }
        return this.u;
    }

    public final Float k() {
        com.monmmo.client.z.l.a a2 = this.m;
        if (a2 == null) {
            return null;
        }
        com.monmmo.client.z.l.a a3 = a2;
        if (this.i()) {
            return null;
        }
        com.monmmo.client.z.l.a a4 = this.d.d(this.b(a3), this.j());
        Float f2 = Float.valueOf(a4.e());
        float f3 = ((Number)f2).floatValue();
        boolean bl2 = false;
        return a4.b() < a3.b() + a3.d() / 2.0f ? f2 : null;
    }

    public final Float l() {
        com.monmmo.client.z.l.a a2 = this.m;
        if (a2 == null) {
            return null;
        }
        com.monmmo.client.z.l.a a3 = a2;
        if (this.i()) {
            return null;
        }
        com.monmmo.client.z.l.a a4 = this.d.d(this.b(a3), this.j());
        Float f2 = Float.valueOf(a4.f());
        float f3 = ((Number)f2).floatValue();
        boolean bl2 = false;
        return a4.b() < a3.b() + a3.d() / 2.0f ? f2 : null;
    }

    public final com.monmmo.client.z.l.a b(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.i()) {
            return a2;
        }
        db db2 = this.j();
        t t2 = this.d.c(a2, db2);
        float f2 = bh.a.a(db2, t2);
        float f3 = db2.t() * (float)RangesKt.coerceAtLeast((int)t2.a(), (int)1);
        float f4 = db2.w();
        float f5 = a2.a() + (a2.c() - f2) / 2.0f;
        return new com.monmmo.client.z.l.a(f5 + f2 + f4 - a2.c(), a2.e() - 2.0f * f4 - f3, a2.c(), a2.d());
    }

    public final float m() {
        return this.i() ? 40.0f : this.b.D();
    }

    public final com.monmmo.client.z.l.a c(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.i()) {
            return a2;
        }
        db db2 = this.j();
        float f2 = Math.min(a2.c(), a2.d());
        float f3 = a2.b() + f2 * 0.15f;
        float f4 = db2.t() * (float)RangesKt.coerceAtLeast((int)this.d.c(a2, db2).a(), (int)1);
        float f5 = RangesKt.coerceAtLeast((float)(a2.e() - db2.w() - f4 - this.b.e()), (float)(f3 + this.b.A()));
        Float f6 = Float.valueOf(f2 * 0.42f);
        float f7 = ((Number)f6).floatValue();
        boolean bl2 = false;
        Float f8 = a2.c() - f7 * 2.0f >= this.b.z() * 2.0f ? f6 : null;
        float f9 = f8 != null ? f8.floatValue() : this.b.w();
        return new com.monmmo.client.z.l.a(a2.a() + f9, f3, a2.c() - f9 * 2.0f, f5 - f3);
    }

    public final bh.a a(String string, com.monmmo.client.z.l.a a2) {
        bh.a a3;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        cp cp2 = (cp)this.h.get(fh.d(string));
        bh.a a4 = a3 = cp2 != null ? cp2.a(a2, this.b) : null;
        if (!this.i()) {
            float f2;
            bh.a a5 = a3 != null ? a3 : bh.a.c(a2, this.b);
            if ((f2 = ((Number)this.V.invoke((Object)a2)).floatValue()) <= 0.0f) {
                return a5;
            }
            float f3 = a2.f() - f2 - this.b.w() - a5.c();
            return a5.a() > f3 ? a5.a(Math.max(a2.a() + this.b.w(), f3), a5.b(), a5.c(), a5.d()) : a5;
        }
        com.monmmo.client.z.l.a a7 = this.c(a2);
        bh.a a8 = a3;
        float f4 = RangesKt.coerceIn((float)(a8 != null ? a8.c() : a2.c() * 0.56f), (float)Math.min(this.b.z(), a7.c()), (float)a7.c());
        bh.a a9 = a3;
        float f5 = RangesKt.coerceIn((float)(a9 != null ? a9.d() : a7.d()), (float)Math.min(this.b.A(), a7.d()), (float)a7.d());
        return new bh.a(a7.a() + (a7.c() - f4) / 2.0f, a7.e() - f5, f4, f5);
    }

    public final com.monmmo.client.z.l.a d(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.i() || this.Q()) {
            return null;
        }
        db db2 = this.j();
        return bh.a.a(this.b(a2), db2, this.d.c(a2, db2), 1.0f);
    }

    public final float a(com.monmmo.client.z.l.a a2, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        com.monmmo.client.z.l.a a3 = this.d(a2);
        if (a3 == null) {
            return a2.e();
        }
        com.monmmo.client.z.l.a a4 = a3;
        return a4.f() < f2 || a4.a() > f3 ? a2.e() : a4.b();
    }

    public final com.monmmo.client.z.l.a b(String string, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.H || !this.f.contains(fh.d(string))) {
            return null;
        }
        if (fh.a(string, fh.c("mart"))) {
            // Dark Glass Mart draws its own centred Close button in the footer.
            return null;
        }
        Object object = (by)this.e.get(fh.d(string));
        if (object == null || (object = ((by)object).a(a2, this.b, this.g(a2))) == null) {
            return null;
        }
        Object object2 = object;
        return fm.a.a((com.monmmo.client.z.l.a)object2, this.i());
    }

    public final float n() {
        return fm.a.a(this.b.d(), this.i()) + this.b.e() / 2.0f;
    }

    public final Function0 o() {
        return this.v;
    }

    public final void a(Function0 function0) {
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        this.v = function0;
    }

    public final boolean f(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        cp cp2 = (cp)this.h.get(fh.d(string));
        if (cp2 == null) {
            return false;
        }
        cp cp3 = cp2;
        return cp3.k() && !cp3.l();
    }

    public final List g(String string) {
        Iterable iterable = this.f;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection2 = new ArrayList();
        boolean bl3 = false;
        Iterator iterator = iterable2.iterator();
        while (iterator.hasNext()) {
            Object t2 = iterator.next();
            String string2 = ((fh)t2).a();
            boolean bl4 = false;
            String string3 = string;
            if (!(!(string3 == null ? false : fh.a(string2, string3)) && this.f(string2))) continue;
            collection2.add(t2);
        }
        List list = (List)collection2;
        for (Object item : list) {
            String string4 = ((fh)item).a();
            this.h(string4);
        }
        return list;
    }

    public static /* synthetic */ List a(dt dt2, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = null;
        }
        return dt2.g(string);
    }

    public final Function1 p() {
        return this.w;
    }

    public final boolean q() {
        return this.H && (!((Collection)this.f).isEmpty() || this.d.d() || this.P != null);
    }

    public final List e(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.d.b(a2, this.j());
    }

    private final boolean Q() {
        return this.i() && !this.d.d() && this.d.g() <= 0.0f;
    }

    public final void a(aq aq2) {
        boolean bl2;
        Iterable iterable;
        Intrinsics.checkNotNullParameter((Object)aq2, (String)"");
        s s2 = (s)CollectionsKt.getOrNull((List)this.d.a(), (int)this.M);
        String string = s2 != null ? s2.a() : null;
        aq2.a(this.d);
        aq2.c();
        this.d = aq2;
        if (string != null) {
            int n2;
            dt dt2 = this;
            block8: {
                iterable = aq2.a();
                int n3 = 0;
                for (Object object : iterable) {
                    s s3 = (s)object;
                    String string2 = s3.a();
                    String string3 = string;
                    if (string3 == null ? false : fh.a(string2, string3)) {
                        n2 = n3;
                        break block8;
                    }
                    ++n3;
                }
                n2 = -1;
            }
            int n4 = n2;
            dt2.M = RangesKt.coerceAtLeast((int)n4, (int)0);
        }
        this.n = Float.NaN;
        if (this.P != null) {
            boolean bl4;
            block9: {
                iterable = aq2.a();
                bl2 = false;
                if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                    bl4 = true;
                } else {
                    for (Object itemObj : iterable) {
                        s sItem = (s)itemObj;
                        String string4 = sItem.a();
                        String string5 = this.P;
                        if (!(string5 == null ? false : fh.a(string4, string5))) continue;
                        bl4 = false;
                        break block9;
                    }
                    bl4 = true;
                }
            }
            if (bl4) {
                this.D();
            }
        }
    }

    public final float r() {
        return this.x;
    }

    public final float s() {
        return this.y;
    }

    public final boolean t() {
        return this.H;
    }

    public final void a(boolean bl2) {
        this.H = bl2;
    }

    public final void b(float f2) {
        this.d.a(f2, this.b);
    }

    private final void R() {
        block11: {
            Object object;
            String string;
            block10: {
                block9: {
                    string = this.G;
                    this.G = null;
                    this.F = -1;
                    this.C = false;
                    this.A = false;
                    if (this.z) {
                        this.z = false;
                        if (string != null) {
                            cp cp2 = (cp)this.h.get(fh.d(string));
                            if (cp2 != null) {
                                cp2.g();
                                cp2.f();
                            }
                        }
                        return;
                    }
                    if (string == null) break block9;
                    by by2 = (by)this.e.get(fh.d(string));
                    object = by2;
                    if (by2 != null) break block10;
                }
                return;
            }
            Object object4 = object;
            if (!((by)object4).b()) break block11;
            ((by)object4).c();
            Function2 function2 = this.ab;
            if (function2 != null) {
                function2.invoke((Object)fh.d(string), (Object)((by)object4).a());
            }
        }
    }

    public final void u() {
        this.m = null;
        this.x = Float.NaN;
        this.y = Float.NaN;
        this.z = false;
        this.C = false;
        this.G = null;
        this.g = null;
        this.d.a((String)null);
        this.D();
        Iterator iterator = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator, (String)"");
        Iterator iterator2 = iterator;
        while (iterator2.hasNext()) {
            cp cp2;
            Object e2 = iterator2.next();
            Intrinsics.checkNotNullExpressionValue(e2, (String)"");
            String string = ((fh)e2).a();
            by by2 = (by)this.e.get(fh.d(string));
            if (by2 != null) {
                by2.c();
            }
            cp2 = (cp)this.h.get(fh.d(string));
            if (cp2 == null) continue;
            cp2.g();
            cp2.f();
        }
    }

    public final void a(Function1 function1) {
        this.I = function1;
    }

    public final void b(Function1 function1) {
        this.J = function1;
    }

    public final void c(String string, com.monmmo.client.z.l.a a2) {
        block20: {
            bh.a a3;
            bh.a a4;
            float f2;
            cp cp2;
            Object object;
            boolean bl2;
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            if (this.K != null) {
                String string2 = this.K;
                if (!(string2 == null ? false : fh.a(string, string2))) {
                    if (!this.L.contains(fh.d(string))) {
                        Map map = this.e;
                        fh fh2 = fh.d(string);
                        boolean bl3 = false;
                        Object v2 = map.get(fh2);
                        if (v2 == null) {
                            boolean bl4 = false;
                            by by2 = new by(this.a(string, a2), false, null, 6, null);
                            map.put(fh2, by2);
                        }
                        ((Collection)this.L).add(fh.d(string));
                        cp cp3 = (cp)this.h.get(fh.d(string));
                        if (cp3 != null) {
                            cp3.m();
                        }
                    }
                    return;
                }
            }
            Function1 function1 = this.I;
            boolean bl5 = function1 != null ? ((Boolean)function1.invoke((Object)fh.d(string))).booleanValue() : false;
            if (bl5) {
                this.D();
                return;
            }
            this.D();
            if (this.f.contains(fh.d(string))) {
                this.c(string);
                return;
            }
            cp cp4 = (cp)this.h.get(fh.d(string));
            boolean bl6 = cp4 != null ? cp4.k() : false;
            if (bl6) {
                this.g(string);
                Function1 function12 = this.J;
                if (function12 != null) {
                    function12.invoke((Object)fh.d(string));
                }
            }
            HashMap mapRef = this.e;
            fh key = fh.d(string);
            Object v3 = mapRef.get(key);
            if (v3 == null) {
                by by3 = new by(this.a(string, a2), false, null, 6, null);
                mapRef.put(key, by3);
                object = by3;
            } else {
                object = v3;
            }
            by by4 = (by)object;
            if (this.i()) {
                bh.a bha1 = this.a(string, a2);
                bh.a bha2 = by4.a();
                com.monmmo.client.z.l.a a5 = this.c(a2);
                boolean bl8 = bha2.c() < bha1.c() * 0.5f || bha2.d() < bha1.d() * 0.5f;
                boolean bl9 = bl2 = bha2.a() < a5.a() - 0.5f || bha2.a() + bha2.c() > a5.f() + 0.5f || bha2.b() < a5.b() - 0.5f || bha2.b() + bha2.d() > a5.e() + 0.5f;
                if (bl8 || bl2) {
                    by4.a(bha1);
                }
            }
            if ((cp2 = (cp)this.h.get(fh.d(string))) != null) {
                Pair cp5 = cp2.a(this.b);
                if (cp5 != null) {
                    float f3 = ((Number)cp5.component1()).floatValue();
                    f2 = ((Number)cp5.component2()).floatValue();
                    a4 = this.a(string, a2);
                    a3 = by4.a();
                    if (a3.c() < Math.min(f3, a4.c()) - 0.5f || a3.d() < Math.min(f2, a4.d()) - 0.5f) {
                        by4.a(a4);
                    }
                }
            }
            if (!this.Z.contains(string)) {
                cp cp6 = (cp)this.h.get(fh.d(string));
                Pair cp7 = cp6 != null ? cp6.b(this.b) : null;
                if (cp7 != null) {
                    float f4 = ((Number)cp7.component1()).floatValue();
                    f2 = ((Number)cp7.component2()).floatValue();
                    ((Collection)this.Z).add(string);
                    Function1 function13 = this.aa;
                    if (function13 != null) {
                        function13.invoke((Object)fh.d(string));
                    }
                    a4 = this.a(string, a2);
                    a3 = by4.a();
                    if (a3.c() < Math.min(f4, a4.c()) - 0.5f || a3.d() < Math.min(f2, a4.d()) - 0.5f) {
                        by4.a(a4);
                        Function2 function2 = this.ab;
                        if (function2 != null) {
                            function2.invoke((Object)fh.d(string), (Object)by4.a());
                        }
                    }
                }
            }
            this.f.add(fh.d(string));
            this.d.a(CollectionsKt.toSet((Iterable)this.f));
            this.c(string);
            cp cp8 = (cp)this.h.get(fh.d(string));
            if (cp8 == null) break block20;
            cp8.m();
        }
    }

    public final void h(String string) {
        block10: {
            String string2;
            block9: {
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                if (!this.f.remove(fh.d(string))) {
                    if (this.L.remove(fh.d(string))) {
                        this.N.remove(fh.d(string));
                        this.O.remove(fh.d(string));
                        cp cp2 = (cp)this.h.get(fh.d(string));
                        if (cp2 != null) {
                            cp cp3 = cp2;
                            boolean bl2 = false;
                            cp3.g();
                            cp3.f();
                            cp3.e();
                        }
                    }
                    return;
                }
                this.N.remove(fh.d(string));
                this.O.remove(fh.d(string));
                this.k(string);
                this.d.a(CollectionsKt.toSet((Iterable)this.f));
                String string3 = this.g;
                if (string3 == null ? false : fh.a(string3, string)) break block9;
                String string4 = this.g;
                if (CollectionsKt.contains((Iterable)this.f, (Object)(string4 != null ? fh.d(string4) : null))) break block10;
            }
            fh fh2 = (fh)CollectionsKt.lastOrNull((List)this.f);
            this.g = string2 = fh2 != null ? fh2.a() : null;
            this.d.a(string2);
        }
        String string5 = this.K;
        if (string5 == null ? false : fh.a(string, string5)) {
            this.K = null;
            this.S();
            this.g = null;
            this.d.a((String)null);
        }
    }

    public final String v() {
        return this.K;
    }

    public final boolean d(String string, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.H || this.h.get(fh.d(string)) == null) {
            return false;
        }
        String string2 = this.K;
        if (string2 == null ? false : fh.a(string2, string)) {
            this.c(string);
            return true;
        }
        if (this.K != null) {
            this.b(false);
        }
        this.D();
        this.M = -1;
        this.m = a2;
        Iterable iterable = this.f;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl3 = false;
        for (Object t2 : iterable2) {
            String string3 = ((fh)t2).a();
            boolean bl4 = false;
            if (!(!fh.a(string3, string))) continue;
            collection.add(t2);
        }
        List list = (List)collection;
        this.f.removeAll(CollectionsKt.toSet((Iterable)list));
        this.L.clear();
        this.L.addAll(list);
        this.d.a(CollectionsKt.toSet((Iterable)this.f));
        this.K = string;
        this.c(string, a2);
        return true;
    }

    public final void b(boolean bl2) {
        String string = this.K;
        if (string == null) {
            return;
        }
        String string2 = string;
        if (!bl2 || !this.f.contains(fh.d(string2))) {
            this.h(string2);
            return;
        }
        this.K = null;
        this.S();
        this.c(string2);
        cp cp2 = (cp)this.h.get(fh.d(string2));
        boolean bl3 = cp2 != null ? cp2.k() : false;
        if (bl3) {
            this.g(string2);
        }
    }

    private final void S() {
        Iterable iterable = this.L;
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl3 = false;
        for (Object t2 : iterable2) {
            String string = ((fh)t2).a();
            boolean bl4 = false;
            if (!(!this.f.contains(fh.d(string)))) continue;
            collection.add(t2);
        }
        List list = (List)collection;
        this.L.clear();
        this.f.addAll(0, list);
        this.d.a(CollectionsKt.toSet((Iterable)this.f));
    }

    public final void w() {
        while (!((Collection)this.f).isEmpty()) {
            this.h(((fh)CollectionsKt.last((List)this.f)).a());
        }
    }

    public final void x() {
        this.d.i();
        if (!this.d.d()) {
            this.D();
        }
        if (!this.d.d()) {
            this.g();
        }
        if (!this.d.d()) {
            this.M = -1;
        }
    }

    public final int y() {
        return this.M;
    }

    public final boolean z() {
        return this.d.d();
    }

    public final boolean a(int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.H) {
            return false;
        }
        List list = this.e(a2);
        if (list.isEmpty()) {
            return false;
        }
        if (!this.d.d()) {
            this.d.i();
            this.M = 0;
            return true;
        }
        this.M = this.M < 0 ? 0 : RangesKt.coerceIn((int)(this.M + n2), (int)0, (int)(list.size() - 1));
        return true;
    }

    public final boolean f(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.H || !this.d.d()) {
            return false;
        }
        List list = this.e(a2);
        s s2 = (s)CollectionsKt.getOrNull((List)list, (int)this.M);
        if (s2 == null) {
            return false;
        }
        s s3 = s2;
        if (s3.g()) {
            String string = this.P;
            String string2 = s3.a();
            String string3 = string;
            if (string3 == null ? false : fh.a(string3, string2)) {
                this.D();
            } else {
                this.a(s3.a(), true);
            }
            return true;
        }
        this.e(s3.a(), a2);
        String string = this.g;
        String string4 = s3.a();
        String string5 = string;
        if (string5 == null ? false : fh.a(string5, string4)) {
            this.M = -1;
            this.N.add(fh.d(s3.a()));
        }
        return true;
    }

    public final void e(String string, com.monmmo.client.z.l.a a2) {
        Object v0;
        block8: {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            Iterable iterable = this.d.a();
            boolean bl2 = false;
            for (Object t2 : iterable) {
                s s2 = (s)t2;
                boolean bl3 = false;
                if (!fh.a(s2.a(), string)) continue;
                v0 = t2;
                break block8;
            }
            v0 = null;
        }
        s s3 = (s)v0;
        boolean bl4 = s3 != null ? s3.g() : false;
        if (bl4) {
            String string2 = this.P;
            if (string2 == null ? false : fh.a(string2, string)) {
                this.D();
            } else {
                dt.a(this, string, false, 2, null);
            }
            return;
        }
        String string3 = this.g;
        if (string3 == null ? false : fh.a(string3, string)) {
            this.h(string);
        } else if (this.b(string)) {
            this.c(string);
        } else {
            this.c(string, a2);
        }
    }

    public final String A() {
        return this.P;
    }

    public final s B() {
        s s2;
        String string = this.P;
        if (string != null) {
            Object v1;
            block3: {
                String string2 = string;
                boolean bl2 = false;
                Iterable iterable = this.d.a();
                boolean bl3 = false;
                for (Object t2 : iterable) {
                    s s3 = (s)t2;
                    boolean bl4 = false;
                    if (!fh.a(s3.a(), string2)) continue;
                    v1 = t2;
                    break block3;
                }
                v1 = null;
            }
            s2 = (s)v1;
        } else {
            s2 = null;
        }
        return s2;
    }

    public final List C() {
        List list;
        List list2;
        Object object = this.B();
        if (object != null && (object = ((s)object).f()) != null) {
            Iterable iterable = (Iterable)object;
            boolean bl2 = false;
            Iterable iterable2 = iterable;
            Collection collection = new ArrayList();
            boolean bl3 = false;
            for (Object t2 : iterable2) {
                u u2 = (u)t2;
                boolean bl4 = false;
                if (!((Boolean)u2.f().invoke()).booleanValue()) continue;
                collection.add(t2);
            }
            list = list2 = (List)collection;
        } else {
            list2 = list = null;
        }
        if (list2 == null) {
            list = CollectionsKt.emptyList();
        }
        return list;
    }

    public final void a(String string, boolean bl2) {
        int n2;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.P = string;
        this.R = null;
        this.S = CollectionsKt.emptyList();
        this.T = CollectionsKt.emptyList();
        dt dt2 = this;
        if (bl2) {
            int n3;
            dt dt3;
            block4: {
                List list = this.C();
                dt3 = dt2;
                boolean bl3 = false;
                int n4 = 0;
                for (Object e2 : list) {
                    u u2 = (u)e2;
                    boolean bl4 = false;
                    if (u2.j()) {
                        n3 = n4;
                        break block4;
                    }
                    ++n4;
                }
                n3 = -1;
            }
            int n5 = n3;
            dt2 = dt3;
            n2 = n5;
        } else {
            n2 = -1;
        }
        dt2.Q = n2;
    }

    public static /* synthetic */ void a(dt dt2, String string, boolean bl2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            bl2 = false;
        }
        dt2.a(string, bl2);
    }

    public final void D() {
        this.P = null;
        this.Q = -1;
        this.R = null;
        this.S = CollectionsKt.emptyList();
        this.T = CollectionsKt.emptyList();
    }

    public final boolean a(u u2, com.monmmo.client.z.l.a a2, boolean bl2) {
        Object object;
        String string;
        block11: {
            block10: {
                Intrinsics.checkNotNullParameter((Object)u2, (String)"");
                Intrinsics.checkNotNullParameter((Object)a2, (String)"");
                if (!u2.j()) {
                    return false;
                }
                String string2 = this.g;
                String string3 = this.P;
                this.D();
                String string4 = u2.c();
                if (string4 != null) {
                    String string5 = string4;
                    boolean bl3 = false;
                    this.c(string5, a2);
                }
                Function0 function0 = u2.d();
                if (function0 != null) {
                    function0.invoke();
                }
                String string6 = this.g;
                if (bl2 && string6 != null) {
                    String string7 = string2;
                    if (!(string7 == null ? false : fh.a(string6, string7))) {
                        this.M = -1;
                        this.N.add(fh.d(string6));
                        if (string3 != null) {
                            ((Map)this.O).put(fh.d(string6), fh.d(string3));
                        }
                    }
                }
                string = u2.a();
                object = u2.c();
                if (object == null) break block10;
                String string8 = (String)object;
                String string9 = string;
                boolean bl4 = false;
                String string10 = " -> " + string8;
                string = string9;
                object = string10;
                if (string10 != null) break block11;
            }
            object = "";
        }
        System.out.println((Object)("fluidity: dock pop-up row \"" + string + "\"" + (String)object));
        return true;
    }

    public static /* synthetic */ boolean a(dt dt2, u u2, com.monmmo.client.z.l.a a2, boolean bl2, int n2, Object object) {
        if ((n2 & 4) != 0) {
            bl2 = false;
        }
        return dt2.a(u2, a2, bl2);
    }

    private final void b(int n2) {
        Collection collection;
        Collection collection2 = this.S;
        if (collection2.isEmpty()) {
            boolean bl2 = false;
            collection = this.C();
        } else {
            collection = collection2;
        }
        List list = (List)collection;
        Iterable iterable = (Iterable)CollectionsKt.getIndices((Collection)list);
        boolean bl3 = false;
        Iterable iterable2 = iterable;
        Collection collection3 = new ArrayList();
        boolean bl4 = false;
        for (Object t2 : iterable2) {
            int n3 = ((Number)t2).intValue();
            boolean bl5 = false;
            if (!((u)list.get(n3)).j()) continue;
            collection3.add(t2);
        }
        List activeList = (List)collection3;
        if (activeList.isEmpty()) {
            return;
        }
        int n4 = activeList.indexOf(this.Q);
        this.Q = n4 < 0 ? ((Number)CollectionsKt.first(activeList)).intValue() : ((Number)activeList.get(RangesKt.coerceIn((int)(n4 + n2), (int)0, (int)(activeList.size() - 1)))).intValue();
    }

    public final com.monmmo.client.z.l.a E() {
        return this.H ? this.R : null;
    }

    public final void c(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.U = function1;
        this.W = new ar.b(null, function1, 1, null);
    }

    public final void d(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.V = function1;
    }

    private final Texture a(s s2) {
        Texture texture;
        String string = (String)s2.e().invoke();
        if (string != null) {
            String string2 = string;
            boolean bl2 = false;
            texture = this.j(string2);
        } else {
            texture = null;
        }
        return texture;
    }

    private final Texture j(String string) {
        return (Texture)this.W.a(string);
    }

    public final boolean F() {
        s s2 = (s)CollectionsKt.getOrNull((List)this.d.a(), (int)this.M);
        String string = s2 != null ? s2.a() : null;
        boolean bl2 = this.d.c();
        if (bl2) {
            boolean bl3;
            Iterable iterable;
            if (string != null) {
                int n2;
                dt dt2 = this;
                block9: {
                    iterable = this.d.a();
                    int n3 = 0;
                    for (Object object : iterable) {
                        s s3 = (s)object;
                        String string2 = s3.a();
                        String string3 = string;
                        if (string3 == null ? false : fh.a(string2, string3)) {
                            n2 = n3;
                            break block9;
                        }
                        ++n3;
                    }
                    n2 = -1;
                }
                int n4 = n2;
                dt2.M = RangesKt.coerceAtLeast((int)n4, (int)0);
            }
            if (this.P != null) {
                boolean bl5;
                block10: {
                    iterable = this.d.a();
                    bl3 = false;
                    if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                        bl5 = true;
                    } else {
                        for (Object itemObj : iterable) {
                            s sItem = (s)itemObj;
                            String string4 = sItem.a();
                            String string5 = this.P;
                            if (!(string5 == null ? false : fh.a(string4, string5))) continue;
                            bl5 = false;
                            break block10;
                        }
                        bl5 = true;
                    }
                }
                if (bl5) {
                    this.D();
                }
            }
        }
        return bl2;
    }

    public final float g(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.i() ? a2.f() + this.b.e() : bh.a.a(a2, this.b, this.d.c(a2, this.b));
    }

    private final void k(String string) {
        block0: {
            this.z = false;
            this.C = false;
            this.G = null;
            cp cp2 = (cp)this.h.get(fh.d(string));
            if (cp2 == null) break block0;
            cp cp3 = cp2;
            boolean bl2 = false;
            cp3.g();
            cp3.f();
            cp3.e();
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final boolean a(int var1_1) {
        cp cp2 = this.W();
        if (cp2 == null) {
            return false;
        }
        if (cp2.h()) {
            return cp2.c(var1_1);
        }
        List var3_3 = (List)this.Y.invoke((Object)var1_1);
        for (Object var5_6 : var3_3) {
            if (cp2.a((com.monmmo.d.n)var5_6)) {
                return true;
            }
        }
        boolean v1 = false;
        if (!cp2.i()) {
            for (Object item : var3_3) {
                if (((com.monmmo.d.n)item).a().b()) {
                    v1 = true;
                    break;
                }
            }
        }
        int var4_5;
        if (v1) {
            var4_5 = var1_1;
        } else {
            List filtered = new ArrayList();
            for (Object item : var3_3) {
                com.monmmo.d.a act = ((com.monmmo.d.n)item).a();
                if (cp2.i() || !act.b()) {
                    filtered.add(act);
                }
            }
            var4_5 = bv.a.a(var1_1, filtered);
        }
        if (cp2.c(var4_5)) {
            return true;
        }
        if (!cp2.i()) {
            return false;
        }
        List acts = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)var3_3, (int)10));
        for (Object item : var3_3) {
            acts.add(((com.monmmo.d.n)item).a());
        }
        int var5_7 = bv.a(bv.a, var4_5, acts, null, 4, null);
        return var5_7 != var4_5 && cp2.c(var5_7);
    }

    public final void e(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.Y = function1;
    }

    public final boolean a(com.monmmo.d.n n2, com.monmmo.client.z.l.a a2) {
        boolean bl2;
        Intrinsics.checkNotNullParameter((Object)n2, (String)"");
        if (!this.H) {
            return false;
        }
        cp cp2 = this.W();
        if (cp2 == null) {
            return false;
        }
        cp cp3 = cp2;
        boolean bl3 = bl2 = n2.a() == com.monmmo.d.a.g && n2.b() == com.monmmo.d.n.a.a;
        if (cp3.h()) {
            if (!bl2) {
                return false;
            }
            return cp3.c(111) || this.h(a2);
        }
        if (cp3.a(n2)) {
            return true;
        }
        Iterator iterator = this.a(n2, cp3).iterator();
        while (iterator.hasNext()) {
            int n3 = ((Number)iterator.next()).intValue();
            if (!cp3.c(n3)) continue;
            return true;
        }
        return bl2 && this.h(a2);
    }

    public static /* synthetic */ boolean a(dt dt2, com.monmmo.d.n n2, com.monmmo.client.z.l.a a2, int n3, Object object) {
        if ((n3 & 2) != 0) {
            a2 = dt2.m;
        }
        return dt2.a(n2, a2);
    }

    private final List a(com.monmmo.d.n n2, cp cp2) {
        com.monmmo.d.a a2 = n2.a();
        if (a2.a() != com.monmmo.d.z.a) {
            return CollectionsKt.emptyList();
        }
        if (n2.b() == com.monmmo.d.n.a.c) {
            return CollectionsKt.emptyList();
        }
        if (n2.b() == com.monmmo.d.n.a.b && !a2.c()) {
            return CollectionsKt.emptyList();
        }
        if (a2.b() && !cp2.i()) {
            return CollectionsKt.emptyList();
        }
        if (!(n2.b() != com.monmmo.d.n.a.b || cp2.j() || a2 != com.monmmo.d.a.h && a2 != com.monmmo.d.a.i)) {
            return CollectionsKt.emptyList();
        }
        Integer n3 = bv.a.a(a2);
        if (n3 == null) {
            return CollectionsKt.emptyList();
        }
        int n4 = n3;
        return CollectionsKt.listOf((Object)n4);
    }

    private final String T() {
        String string = this.g;
        if (string == null) {
            return null;
        }
        String string2 = string;
        this.h(string2);
        return string2;
    }

    private final String U() {
        String string;
        String string2 = this.e();
        if (string2 != null) {
            fh fh2 = fh.d(string2);
            String string3 = fh2.a();
            boolean bl2 = false;
            cp cp2 = (cp)this.h.get(fh.d(string3));
            fh fh3 = !(cp2 != null ? !cp2.i() : false) ? fh2 : null;
            string = fh3 != null ? fh3.a() : null;
        } else {
            string = null;
        }
        return string;
    }

    private final boolean V() {
        String string = this.U();
        if (string != null) {
            String string2 = this.g;
            if (!(string2 == null ? false : fh.a(string2, string))) {
                this.c(string);
            }
            com.monmmo.d.n escEvt = new com.monmmo.d.n(com.monmmo.d.a.g, com.monmmo.d.n.a.a, null, 0, 12, null);
            return dt.a(this, escEvt, null, 2, null) || this.T() != null;
        }
        if (this.e() == null && this.d.d()) {
            this.x();
            return true;
        }
        return false;
    }

    private final boolean h(com.monmmo.client.z.l.a a2) {
        String string;
        boolean bl2;
        String string2 = this.g;
        if (string2 != null) {
            String string3 = string2;
            boolean bl3 = false;
            bl2 = this.N.contains(fh.d(string3));
        } else {
            bl2 = false;
        }
        boolean bl4 = bl2;
        String string4 = this.g;
        if (string4 != null) {
            String string5 = string4;
            boolean bl5 = false;
            fh fh2 = (fh)this.O.get(fh.d(string5));
            String string6 = fh2 != null ? fh2.a() : null;
            fh fh3 = string6 != null ? fh.d(string6) : null;
            string = fh3 != null ? fh3.a() : null;
        } else {
            string = null;
        }
        String string7 = string;
        String string8 = this.T();
        if (string8 == null) {
            return false;
        }
        String string9 = string8;
        if (bl4 && this.g == null) {
            String string10 = string7;
            if (string10 == null) {
                string10 = string9;
            }
            this.f(string10, a2);
        }
        return true;
    }

    private final void f(String var1_1, com.monmmo.client.z.l.a var2_2) {
        if (!this.H || !this.d.d() || var2_2 == null) {
            return;
        }
        List var3_3 = this.e(var2_2);
        if (var3_3.isEmpty()) {
            return;
        }
        int idx = 0;
        int matched = -1;
        for (Object obj : var3_3) {
            s var9_10 = (s)obj;
            boolean found = fh.a(var9_10.a(), var1_1);
            if (!found) {
                for (Object subObj : var9_10.f()) {
                    u sub = (u)subObj;
                    String key = sub.c();
                    if (key != null && fh.a(key, var1_1)) {
                        found = true;
                        break;
                    }
                }
            }
            if (found) {
                matched = idx;
                break;
            }
            ++idx;
        }
        this.M = RangesKt.coerceAtLeast((int)matched, (int)0);
    }

    public final boolean a(com.monmmo.d.n n2, h h2, com.monmmo.client.z.l.a a2) {
        boolean bl2;
        boolean bl3;
        Intrinsics.checkNotNullParameter((Object)n2, (String)"");
        Intrinsics.checkNotNullParameter((Object)h2, (String)"");
        if (!this.H || this.K != null) {
            return false;
        }
        com.monmmo.client.z.l.a a3 = a2;
        if (a3 == null) {
            return false;
        }
        com.monmmo.client.z.l.a a4 = a3;
        if (h2.a().contains(com.monmmo.d.z.c)) {
            return false;
        }
        boolean bl4 = n2.b() == com.monmmo.d.n.a.a;
        boolean bl5 = bl3 = bl4 || n2.b() == com.monmmo.d.n.a.b;
        if (this.P != null && (this.Q >= 0 || this.M >= 0)) {
            switch (WhenMappings.a[n2.a().ordinal()]) {
                case 1: 
                case 2: {
                    if (bl3) {
                        this.b(n2.a() == com.monmmo.d.a.a ? -1 : 1);
                    }
                    return bl3;
                }
                case 3: 
                case 4: {
                    Collection collection;
                    if (!bl4) {
                        return false;
                    }
                    if (this.Q < 0) {
                        this.b(0);
                        return true;
                    }
                    Collection collection2 = this.S;
                    if (collection2.isEmpty()) {
                        boolean bl6 = false;
                        collection = this.C();
                    } else {
                        collection = collection2;
                    }
                    List list = (List)collection;
                    u u2 = (u)CollectionsKt.getOrNull((List)list, (int)this.Q);
                    if (u2 != null) {
                        u u3 = u2;
                        boolean bl7 = false;
                        this.a(u3, a4, true);
                    }
                    return true;
                }
                case 5: 
                case 6: {
                    if (!bl4) {
                        return false;
                    }
                    this.D();
                    return true;
                }
                case 7: 
                case 8: {
                    this.D();
                    break;
                }
                case 9: {
                    if (!bl4) break;
                    this.D();
                    break;
                }
            }
        }
        switch (WhenMappings.a[n2.a().ordinal()]) {
            case 9: {
                if (!bl4) {
                    return false;
                }
                if (this.d.d() && this.M < 0) {
                    this.a(0, a4);
                } else {
                    this.x();
                    if (this.d.d()) {
                        this.a(0, a4);
                    }
                }
                bl2 = true;
                break;
            }
            case 7: {
                if (bl3 && this.M >= 0 && this.a(-1, a4)) {
                    bl2 = true;
                    break;
                }
                bl2 = false;
                break;
            }
            case 8: {
                if (bl3 && this.M >= 0 && this.a(1, a4)) {
                    bl2 = true;
                    break;
                }
                bl2 = false;
                break;
            }
            case 3: 
            case 4: {
                if (bl4 && this.M >= 0 && this.f(a4)) {
                    bl2 = true;
                    break;
                }
                bl2 = false;
                break;
            }
            case 5: {
                if (bl4 && this.M >= 0) {
                    this.x();
                    bl2 = true;
                    break;
                }
                bl2 = false;
                break;
            }
            default: {
                bl2 = false;
            }
        }
        return bl2;
    }

    public static /* synthetic */ boolean a(dt dt2, n n2, h h2, com.monmmo.client.z.l.a a2, int n3, Object object) {
        if ((n3 & 4) != 0) {
            a2 = dt2.m;
        }
        return dt2.a(n2, h2, a2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final cp W() {
        String string = this.g;
        String string2 = string;
        if (string == null) return null;
        fh fh2 = fh.d(string2);
        String string3 = fh2.a();
        boolean bl2 = false;
        String string4 = this.e();
        if (string4 == null) {
            return null;
        }
        boolean bl3 = fh.a(string3, string4);
        if (!bl3) return null;
        fh fh3 = fh2;
        if (fh3 == null) return null;
        String string5 = fh3.a();
        string2 = string5;
        if (string5 == null) return null;
        string3 = string2;
        bl2 = false;
        cp cp2 = (cp)this.h.get(fh.d(string3));
        return cp2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean G() {
        if (!this.H) return false;
        cp cp2 = this.W();
        if (cp2 == null) return false;
        if (!cp2.h()) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean H() {
        if (!this.H) return false;
        cp cp2 = this.W();
        if (cp2 == null) return false;
        cp cp3 = cp2;
        boolean bl2 = false;
        if (cp3.h()) return true;
        if (!cp3.d()) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean I() {
        if (!this.H) return false;
        cp cp2 = this.W();
        if (cp2 == null) return false;
        if (!cp2.i()) return false;
        return true;
    }

    public final by i(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return (by)this.e.get(fh.d(string));
    }

    public final com.monmmo.client.z.l.a J() {
        return this.m;
    }

    public final Set K() {
        return this.Z;
    }

    public final void f(Function1 function1) {
        this.aa = function1;
    }

    public final void a(String string, bh.a a2) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        if (a2 == null) {
            return;
        }
        Map map = this.e;
        fh fh2 = fh.d(string);
        boolean bl2 = false;
        Object v2 = map.get(fh2);
        if (v2 == null) {
            boolean bl3 = false;
            by by2 = new by(a2, false, null, 6, null);
            map.put(fh2, by2);
            object = by2;
        } else {
            object = v2;
        }
        ((by)object).a(a2);
    }

    public final Function2 L() {
        return this.ab;
    }

    public final void a(Function2 function2) {
        this.ab = function2;
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera, bs bs2) {
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        if (!this.H) {
            return;
        }
        l l2 = this.ac;
        if (l2 == null) {
            l l3;
            l l4 = l3 = new l(bitmapFont);
            boolean bl2 = false;
            this.ac = l4;
            l2 = l3;
        }
        l l5 = l2;
        dt.a(this, l5, spriteBatch, shapeRenderer, orthographicCamera, bs2, null, 32, null);
    }

    public final void a(l l2, SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, OrthographicCamera orthographicCamera, bs bs2, Function3 function3) {
        int n2;
        com.monmmo.client.z.l.a a2;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function3, (String)"");
        this.m = a2 = new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight);
        boolean bl2 = this.F();
        List list = this.d.a();
        long l3 = 0L;
        int n3 = ((Collection)list).size();
        for (n2 = 0; n2 < n3; ++n2) {
            if (n2 >= 64 || this.a((s)list.get(n2)) == null) continue;
            l3 |= 1L << n2;
        }
        int n4 = this.i() && (bl2 || Float.isNaN(this.n) || l3 != this.X || !(this.q == a2.c()) || this.r != list.size()) ? 1 : (n2 = 0);
        if (n2 != 0) {
            this.p = 1.0f;
        }
        if (n2 != 0 || bl2 || !(this.n == this.j().v()) || l3 != this.X) {
            this.a(l2);
            this.X = l3;
            if (n2 != 0) {
                this.a(l2, a2);
            }
        }
        ArrayList arrayList = new ArrayList(this.f.size());
        Iterator iterator = this.f.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator, (String)"");
        Iterator<Object> iterator2 = iterator;
        while (iterator2.hasNext()) {
            Object e2 = iterator2.next();
            Intrinsics.checkNotNullExpressionValue(e2, (String)"");
            String string = ((fh)e2).a();
            Object object = (by)this.e.get(fh.d(string));
            if (object == null || (object = ((by)object).a(a2, this.b, this.g(a2))) == null) continue;
            Object object2 = object;
            ((Collection)arrayList).add(TuplesKt.to((Object)fh.d(string), (Object)object2));
        }
        iterator2 = ((Iterable)arrayList).iterator();
        int n5 = 0;
        while (iterator2.hasNext()) {
            cp cp2;
            int n6 = n5++;
            Pair pair = (Pair)iterator2.next();
            String string = ((fh)pair.component1()).a();
            com.monmmo.client.z.l.a a3 = (com.monmmo.client.z.l.a)pair.component2();
            db db2 = this.a(string);
            if (!this.i.a(spriteBatch, orthographicCamera, 0 + n6, this.i(a3), db2.b(a3.c(), a3.d()))) {
                l2.a(new Color(0.082f, 0.098f, 0.180f, 0.92f), new Color(0.475f, 0.498f, 0.627f, 0.85f), a3.a(), a3.b(), a3.c(), a3.d(), 12.0f, 1.3f);
            }
            com.monmmo.client.z.l.a a4 = bh.a.d(a3, this.b);
            cp cp3 = cp2 = (cp)this.h.get(fh.d(string));
            if (cp3 != null) {
                cp3.a(l2, a4, this);
            } else {
                function3.invoke((Object)fh.d(string), (Object)a4, (Object)l2);
            }
            this.a(l2, bs2, string, a4);
            if (this.b(string, a2) != null) {
                this.l.set(this.b.i(), this.b.j(), this.b.k(), 0.2f);
                fm.a.a(l2, a3, this.l, bs2.g(), this.b.G());
            }
            cp cp4 = cp2;
            if (cp4 != null) {
                cp4.b(l2, a4, this);
            }
            l2.a(shapeRenderer, spriteBatch, orthographicCamera);
            if (cp2 == null) continue;
            try {
                cp2.a(spriteBatch, orthographicCamera);
            }
            catch (Exception exception) {
                String string2 = "fluidity: " + string + ".drawGl FAILED (" + Reflection.getOrCreateKotlinClass(exception.getClass()).getSimpleName() + ": " + exception.getMessage() + ") -- the window keeps its chrome";
                System.out.println((Object)string2);
                exception.printStackTrace();
                if (!spriteBatch.isDrawing()) continue;
                spriteBatch.end();
            }
        }
        if (this.K == null) {
            dt.a(this, l2, spriteBatch, shapeRenderer, orthographicCamera, bs2, a2, false, 64, null);
        }
    }

    public static /* synthetic */ void a(dt dt2, l l2, SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, OrthographicCamera orthographicCamera, bs bs2, Function3 function3, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            function3 = (a1, a2, a3) -> Unit.INSTANCE;
        }
        dt2.a(l2, spriteBatch, shapeRenderer, orthographicCamera, bs2, function3);
    }

    private final void a(l l2) {
        db db2 = this.j();
        this.d.a(db2, arg_0 -> dt.a(this, (s)arg_0), (arg_0, arg_1) -> dt.a(l2, (String)arg_0, ((Number)arg_1).floatValue()));
        this.n = db2.v();
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2) {
        this.q = a2.c();
        this.r = this.d.a().size();
        int n2 = 3;
        int n3 = 0;
        while (n3 < n2) {
            int n4 = n3++;
            boolean bl2 = false;
            db db2 = this.j();
            if (this.d.b(a2, db2).size() >= this.d.a().size() || this.h() <= 1.0f) {
                return;
            }
            float f2 = bh.a.a(db2, this.d.k(), this.d.b()).c() + db2.w() * 2.0f + db2.r() + db2.x();
            if (f2 <= 0.0f) {
                return;
            }
            this.p = RangesKt.coerceAtLeast((float)(this.p * a2.c() / f2 * 0.99f), (float)(1.0f / this.o));
            this.a(l2);
        }
    }

    private final void a(l l2, SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, OrthographicCamera orthographicCamera, bs bs2, com.monmmo.client.z.l.a a2, boolean bl2) {
        if (this.Q() || this.i() && bl2) {
            if (this.P != null && !this.d.d()) {
                this.D();
            }
            return;
        }
        com.monmmo.client.z.l.a a3 = this.b(a2);
        db db2 = this.j();
        com.monmmo.client.z.l.a a4 = bl2 ? this.d.a(a3, db2) : this.d.d(a3, db2);
        if (!this.i.a(spriteBatch, orthographicCamera, bl2 ? 1000 : 1, this.i(a4), this.c.a(dc.b.a.a).b(a4.c(), a4.d()))) {
            float dockRad = Math.min(18.0f, Math.max(12.0f, a4.d() * 0.23f));
            l2.a(new Color(0.082f, 0.098f, 0.180f, 0.90f), new Color(0.475f, 0.498f, 0.627f, 0.85f), a4.a(), a4.b(), a4.c(), a4.d(), dockRad, 1.4f);
        }
        bs bs3 = this.c.a((dc.b)dc.b.a.a, bs2);
        this.a(l2, bs3, a2, bl2);
        HudLayout.drawControls(l2, "dock");
        l2.a(shapeRenderer, spriteBatch, orthographicCamera);
        if (bl2) {
            return;
        }
        this.a(l2, spriteBatch, shapeRenderer, orthographicCamera, bs3, a2);
        this.b(l2, spriteBatch, shapeRenderer, orthographicCamera, bs3, a2);
    }

    static /* synthetic */ void a(dt dt2, l l2, SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, OrthographicCamera orthographicCamera, bs bs2, com.monmmo.client.z.l.a a2, boolean bl2, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            bl2 = false;
        }
        dt2.a(l2, spriteBatch, shapeRenderer, orthographicCamera, bs2, a2, bl2);
    }

    private final void a(l l2, SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, OrthographicCamera orthographicCamera, bs bs2, com.monmmo.client.z.l.a a2) {
        Float f2;
        String string;
        boolean bl2;
        int n2;
        as.a layoutRes;
        boolean bl3;
        float f3;
        com.monmmo.client.z.l.a a3;
        com.monmmo.client.z.l.a a4;
        List object2;
        s s2;
        block27: {
            int n3;
            t colT;
            db db2;
            com.monmmo.client.z.l.a a5;
            block26: {
                int n4;
                s2 = this.B();
                if (s2 == null || !this.d.d()) {
                    if (this.P != null) {
                        this.D();
                    }
                    return;
                }
                a5 = this.b(a2);
                db2 = this.j();
                List list = this.d.b(a5, db2);
                int n5 = 0;
                for (Object e2 : list) {
                    s s3 = (s)e2;
                    if (fh.a(s3.a(), s2.a())) {
                        n3 = n5;
                        break block26;
                    }
                    ++n5;
                }
                n3 = -1;
            }
            if (n3 < 0) {
                this.D();
                return;
            }
            colT = this.d.c(a5, db2);
            a4 = this.d.d(a5, db2);
            a3 = bh.a.a(a4, db2, n3, colT);
            object2 = this.C();
            f3 = l2.a(this.b.H()) + this.b.e();
            if (((Collection)object2).isEmpty()) {
                bl3 = false;
            } else {
                bl3 = false;
                for (Object itemObj : object2) {
                    u uItem = (u)itemObj;
                    String iconStr = (String)uItem.e().invoke();
                    Texture texture = iconStr != null ? this.j(iconStr) : null;
                    if (texture != null) {
                        bl3 = true;
                        break block27;
                    }
                }
            }
        }
        float f4 = bl3 ? 32.0f + this.b.e() : 0.0f;
        Iterator rowIt = ((Iterable)object2).iterator();
        if (!rowIt.hasNext()) {
            f2 = null;
        } else {
            u u1 = (u)rowIt.next();
            String string2 = this.a(u1);
            float f5 = string2 != null ? ba.a.a(l2, this.b(u1), string2, this.b.H()) + this.b.e() : 0.0f;
            float f7 = f4 + l2.a(u1.b(), this.b.G()) + f5;
            while (rowIt.hasNext()) {
                u u2 = (u)rowIt.next();
                String string3 = this.a(u2);
                float f8 = string3 != null ? ba.a.a(l2, this.b(u2), string3, this.b.H()) + this.b.e() : 0.0f;
                float f10 = f4 + l2.a(u2.b(), this.b.G()) + f8;
                f7 = Math.max(f7, f10);
            }
            f2 = Float.valueOf(f7);
        }
        float f11 = f2 != null ? f2.floatValue() : 0.0f;
        float f12 = Math.max(f11 + 24.0f, l2.a(s2.b(), this.b.H()));
        com.monmmo.client.z.l.a a6 = as.a.a(a2, a4, a3, this.b, object2.size(), f12, f3, this.i());
        layoutRes = as.a.a(a6, this.b, f3, object2.size());
        this.R = a6;
        this.S = object2;
        this.T = layoutRes.b();
        if (!this.i.a(spriteBatch, orthographicCamera, 1001, this.i(a6), this.c.a(dc.b.a.a).b(a6.c(), a6.d()))) {
            l2.a(new Color(0.082f, 0.098f, 0.180f, 0.94f), new Color(0.475f, 0.498f, 0.627f, 0.88f), a6.a(), a6.b(), a6.c(), a6.d(), 12.0f, 1.3f);
        }
        l2.a(bs2.h(), l2.a(s2.b(), layoutRes.a().c(), this.b.H()), layoutRes.a().a(), dj.a.a(l2, layoutRes.a(), this.b.H()), this.b.H());
        Iterator rectIt = ((Iterable)layoutRes.b()).iterator();
        n2 = 0;
        while (rectIt.hasNext()) {
            float f13;
            boolean bl9;
            int n6 = n2++;
            com.monmmo.client.z.l.a a7 = (com.monmmo.client.z.l.a)rectIt.next();
            u u3 = (u)object2.get(n6);
            boolean bl10 = bl9 = u3.j() && !Float.isNaN(this.x) && a7.a(this.x, this.y);
            if (n6 == this.Q) {
                this.ag.set(0.243f, 0.192f, 0.408f, 0.92f);
                l2.a(this.ag, new Color(0.741f, 0.604f, 1.000f, 1.0f), a7.a(), a7.b(), a7.c(), a7.d(), 8.0f, 1.2f);
            } else if (bl9) {
                this.ah.set(0.133f, 0.153f, 0.267f, 0.85f);
                l2.a(this.ah, new Color(0.475f, 0.498f, 0.627f, 0.70f), a7.a(), a7.b(), a7.c(), a7.d(), 8.0f, 1.0f);
            }
            com.monmmo.client.z.l.a a8 = bh.a.a(a7, 12.0f);
            String string4 = (String)u3.e().invoke();
            if (string4 != null) {
                Texture iconTex = this.j(string4);
                if (iconTex != null) {
                    float f14 = Math.min(32.0f, a7.d());
                    l2.a(iconTex, a8.a() + (32.0f - f14) / 2.0f, a7.b() + (a7.d() - f14) / 2.0f, f14, f14);
                }
            }
            String string6 = this.a(u3);
            Texture texture = this.b(u3);
            if (string6 != null) {
                f13 = ba.a.a(l2, texture, string6, this.b.H()) + this.b.e();
            } else {
                f13 = 0.0f;
            }
            float f15 = f13;
            float f16 = a8.a() + f4;
            l2.a(u3.j() ? bs2.g() : bs2.h(), l2.a(u3.b(), RangesKt.coerceAtLeast((float)(a8.f() - f16 - f15), (float)0.0f), this.b.G()), f16, dj.a.a(l2, a8, this.b.G()), this.b.G());
            if (string6 == null) continue;
            ba.a.a(l2, texture, ((Number)u3.g().invoke()).intValue() > 0 ? bs2.i() : bs2.h(), string6, a8.f(), dj.a.a(l2, a8, this.b.H()), this.b.H());
        }
        this.j.set(this.b.i(), this.b.j(), this.b.k(), this.b.l());
        for (Object rectObj : CollectionsKt.plus((Collection)bh.a.a(layoutRes.b(), this.b), (Object)bh.a(bh.a, layoutRes.a(), layoutRes.a().b(), this.b, 0.0f, 8, null))) {
            com.monmmo.client.z.l.a a9 = (com.monmmo.client.z.l.a)rectObj;
            l2.b(this.j, a9.a(), a9.b(), a9.c(), a9.d());
        }
        l2.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    private final String a(u u2) {
        int n2 = ((Number)u2.g().invoke()).intValue();
        return n2 > 0 ? String.valueOf(n2) : (String)u2.h().invoke();
    }

    private final Texture b(u u2) {
        Texture texture;
        if (((Number)u2.g().invoke()).intValue() > 0) {
            texture = null;
        } else {
            String string = (String)u2.i().invoke();
            if (string != null) {
                String string2 = string;
                boolean bl2 = false;
                texture = this.j(string2);
            } else {
                texture = null;
            }
        }
        return texture;
    }

    private final void b(l l2, SpriteBatch spriteBatch, ShapeRenderer shapeRenderer, OrthographicCamera orthographicCamera, bs bs2, com.monmmo.client.z.l.a a2) {
        if (!this.d.d() || !this.d.h() || this.P != null) {
            return;
        }
        db db2 = this.j();
        com.monmmo.client.z.l.a a3 = this.b(a2);
        List list = this.d.b(a3, db2);
        t t2 = this.d.c(a3, db2);
        com.monmmo.client.z.l.a a4 = this.d.d(a3, db2);
        int n2 = -1;
        int n3 = ((Collection)list).size();
        int n4 = this.M;
        boolean bl2 = 0 <= n4 ? n4 < n3 : false;
        if (bl2) {
            n2 = this.M;
        } else if (!Float.isNaN(this.x)) {
            n4 = ((Collection)list).size();
            for (n3 = 0; n3 < n4; ++n3) {
                if (!bh.a.d(a4, db2, n3, t2).a(this.x, this.y)) continue;
                n2 = n3;
                break;
            }
        }
        s s2 = (s)CollectionsKt.getOrNull((List)list, (int)n2);
        if (s2 == null) {
            return;
        }
        s s3 = s2;
        if (this.a(s3) == null) {
            return;
        }
        com.monmmo.client.z.l.a a5 = bh.a.a(a4, db2, n2, t2);
        com.monmmo.client.z.l.a a6 = as.a.a(a2, a4, a5, db2, l2.a(s3.b(), db2.H()), l2.a(db2.H()), this.i());
        if (!this.i.a(spriteBatch, orthographicCamera, 1002, this.i(a6), this.c.a(dc.b.a.a).b(a6.c(), a6.d()))) {
            l2.a(new Color(0.082f, 0.098f, 0.180f, 0.94f), new Color(0.475f, 0.498f, 0.627f, 0.88f), a6.a(), a6.b(), a6.c(), a6.d(), 10.0f, 1.2f);
        }
        l2.c(bs2.g(), s3.b(), a6.a() + a6.c() / 2.0f, dj.a.a(l2, a6, db2.H()), db2.H());
        l2.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    public final void b(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera, bs bs2) {
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        if (!this.H) {
            return;
        }
        l l2 = this.ac;
        if (l2 == null) {
            l l3;
            l l4 = l3 = new l(bitmapFont);
            boolean bl2 = false;
            this.ac = l4;
            l2 = l3;
        }
        l l5 = l2;
        this.a(l5, spriteBatch, shapeRenderer, orthographicCamera, bs2, new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight), true);
    }

    private final void a(l l2, bs bs2, com.monmmo.client.z.l.a a2, boolean bl2) {
        db db2 = this.j();
        com.monmmo.client.z.l.a a3 = this.b(a2);
        com.monmmo.client.z.l.a a4 = this.d.a(a3, db2);
        Texture texture = this.ad;
        if (texture != null) {
            float f2 = a4.c() * 0.56f;
            l2.a(texture, a4.a() + (a4.c() - f2) / 2.0f, a4.b() + (a4.d() - f2) / 2.0f, f2, f2);
        } else {
            l2.c(bs2.g(), this.d.d() ? "x" : "=", a4.a() + a4.c() / 2.0f, dj.a.a(l2, a4, db2.F()), db2.F());
        }
        if (bl2 || !this.d.d()) {
            return;
        }
        com.monmmo.client.z.l.a a5 = this.d.d(a3, db2);
        List list = this.d.b(a3, db2);
        t t2 = this.d.c(a3, db2);
        this.j.set(db2.i(), db2.j(), db2.k(), db2.l());
        int n2 = t2.a();
        for (int i2 = 1; i2 < n2; ++i2) {
            com.monmmo.client.z.l.a a6 = bh.a.a(a5, db2, t2.a(), i2);
            l2.b(this.j, a6.a(), a6.b(), a6.c(), a6.d());
        }
        Iterator iterator = ((Iterable)list).iterator();
        n2 = 0;
        while (iterator.hasNext()) {
            float f3;
            boolean bl3;
            int n3;
            String string;
            Object object2;
            com.monmmo.client.z.l.a a7;
            s s2;
            int n4;
            boolean bl5 = false;
            block19: {
                boolean bl4;
                com.monmmo.client.z.l.a a8;
                block18: {
                    boolean bl6;
                    block17: {
                        n4 = n2++;
                        s2 = (s)iterator.next();
                        if (!bh.a.b(a5, db2, n4, t2)) continue;
                        a7 = bh.a.a(a5, db2, n4, t2);
                        String string2 = this.d.e();
                        String string3 = s2.a();
                        String string4 = this.P;
                        bl5 = (string4 == null ? false : fh.a(string3, string4)) || string2 != null && ar.a.a(this.d.a(), s2, string2);
                        Iterable iterable = this.d.f();
                        if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                            bl6 = false;
                        } else {
                            bl6 = false;
                            for (Object subObj : iterable) {
                                String subKey = ((fh)subObj).a();
                                if (!ar.a.a(this.d.a(), s2, subKey)) continue;
                                bl6 = true;
                                break block17;
                            }
                        }
                    }
                    boolean bl8 = bl6;
                    boolean bl9 = bl3 = this.M == n4;
                    if (!t2.d(n4)) {
                        com.monmmo.client.z.l.a a9 = bh.a.c(a5, db2, n4, t2);
                        l2.b(this.j, a9.a(), a9.b(), a9.c(), a9.d());
                    }
                    a8 = bh.a.d(a5, db2, n4, t2);
                    boolean bl10 = bl4 = !Float.isNaN(this.x) && a8.a(this.x, this.y);
                    if (bl5 || bl8) break block18;
                    if (!bl4) break block19;
                }
                float f4 = bl5 ? db2.o() : (bl4 ? db2.n() : db2.m());
                if (bl5) {
                    this.ae.set(0.243f, 0.192f, 0.408f, 0.92f);
                    l2.a(this.ae, new Color(0.741f, 0.604f, 1.000f, 1.0f), a8.a(), a8.b(), a8.c(), a8.d(), 10.0f, 1.3f);
                } else {
                    this.ae.set(0.133f, 0.153f, 0.267f, Math.max(0.55f, f4));
                    l2.a(this.ae, new Color(0.475f, 0.498f, 0.627f, 0.70f), a8.a(), a8.b(), a8.c(), a8.d(), 10.0f, 1.1f);
                }
            }
            Color textColor = bs2.g();
            Texture iconTex = this.a(s2);
            if (iconTex != null) {
                com.monmmo.client.z.l.a a10 = bh.a.d(a5, db2, n4, t2);
                f3 = this.i() ? this.h() : RangesKt.coerceAtLeast((float)(db2.t() / 48.0f), (float)1.0f);
                boolean showLabel = a7.d() >= 38.0f;
                float lblScale = db2.H() * 0.80f;
                float lblH = l2.a(lblScale);
                float iconAreaH = showLabel ? Math.max(18.0f, a10.d() - lblH - 6.0f) : a10.d();
                float f5 = Math.min((float)iconTex.getWidth() * f3, Math.min(a10.c() - 6.0f, iconAreaH));
                float f6 = Math.min((float)iconTex.getHeight() * f3, iconAreaH);
                float iconY = showLabel ? a7.b() + lblH + 5.0f + (iconAreaH - f6) / 2.0f : a7.b() + (a7.d() - f6) / 2.0f;
                l2.a(iconTex, a7.a() + (a7.c() - f5) / 2.0f, iconY, f5, f6);
                if (showLabel) {
                    l2.c(bl5 ? bs2.g() : bs2.h(), l2.a(s2.b(), a7.c() + 4.0f, lblScale), a7.a() + a7.c() / 2.0f, a7.b() + lblH + 3.0f, lblScale);
                }
            } else {
                l2.c(textColor, l2.a(s2.b(), a7.c() - db2.e(), db2.v()), a7.a() + a7.c() / 2.0f, dj.a.a(l2, a7, db2.v()), db2.v());
            }
            if (s2.g()) {
                this.af.set(db2.i(), db2.j(), db2.k(), 0.45f);
                l2.b(this.af, a7.a() + a7.c() / 2.0f - 9.0f, a7.b() + 4.0f, 18.0f, 2.5f);
            }
            if ((n3 = ((Number)s2.c().invoke()).intValue()) > 0) {
                l2.b(bs2.i(), String.valueOf(n3), a7.f() - 6.0f, a7.e() - 6.0f, db2.H());
            }
            if (!bl3) continue;
            this.k.set(0.741f, 0.604f, 1.000f, 0.95f);
            l2.a(new Color(0.243f, 0.192f, 0.408f, 0.35f), this.k, a7.a(), a7.b(), a7.c(), a7.d(), 10.0f, 1.6f);
        }
    }

    public final Texture M() {
        return this.ad;
    }

    public final void a(Texture texture) {
        this.ad = texture;
    }

    public final void a(l l2, List list, Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        if (list.size() <= 1) {
            return;
        }
        this.j.set(this.b.i(), this.b.j(), this.b.k(), RangesKt.coerceAtMost(this.b.l(), 0.40f));
        Iterator iterator = ((Iterable)bh.a.a(list, this.b)).iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            int n3 = n2++;
            com.monmmo.client.z.l.a a2 = (com.monmmo.client.z.l.a)iterator.next();
            Function1 function12 = function1;
            if (function12 != null ? ((Boolean)function12.invoke((Object)(n3 + 1))).booleanValue() : false) continue;
            float padX = a2.c() > a2.d() * 2.0f ? RangesKt.coerceAtMost(8.0f, a2.c() * 0.05f) : 0.0f;
            float padY = a2.d() > a2.c() * 2.0f ? RangesKt.coerceAtMost(8.0f, a2.d() * 0.05f) : 0.0f;
            l2.a(this.j, a2.a() + padX, a2.b() + padY, RangesKt.coerceAtLeast(a2.c() - padX * 2.0f, 1.0f), RangesKt.coerceAtLeast(a2.d() - padY * 2.0f, 1.0f), 1.0f);
        }
    }

    public static /* synthetic */ void a(dt dt2, l l2, List list, Function1 function1, int n2, Object object) {
        if ((n2 & 4) != 0) {
            function1 = null;
        }
        dt2.a(l2, list, function1);
    }

    private final void a(l l2, bs bs2, String string, com.monmmo.client.z.l.a a2) {
        String string2 = this.g;
        if (!(string2 == null ? false : fh.a(string, string2))) {
            return;
        }
        if (a2.c() <= 0.0f) {
            return;
        }
        float f2 = RangesKt.coerceAtLeast((float)(this.b.g() * 2.0f), (float)1.0f);
        cp cp2 = (cp)this.h.get(fh.d(string));
        float f3 = cp2 != null ? cp2.a(l2, this.b) : l2.a(this.b.F()) + this.b.e();
        float f4 = a2.e() - f3;
        float f5 = f4 + (this.b.e() - f2) / 2.0f;
        float inset = RangesKt.coerceAtMost(8.0f, a2.c() * 0.08f);
        float lineW = RangesKt.coerceAtLeast(a2.c() - inset * 2.0f, 0.0f);
        l2.a(new Color(0.56f, 0.48f, 0.88f, 0.50f), a2.a() + inset, f5, lineW, f2, f2 * 0.5f);
    }

    public final InputProcessor N() {
        return this.ai;
    }

    public final void O() {
        this.i.dispose();
    }

    private final cm i(com.monmmo.client.z.l.a a2) {
        return new cm(a2.a(), a2.b(), a2.c(), a2.d());
    }

    private static final boolean X() {
        return true;
    }

    private static final Texture l(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return null;
    }

    private static final float j(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return 0.0f;
    }

    private static final Texture m(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return null;
    }

    private static final List c(int n2) {
        Iterable iterable = com.monmmo.d.p.a.a().a(new e(n2, SetsKt.emptySet()));
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        for (Object t2 : iterable2) {
            com.monmmo.d.a a2 = (com.monmmo.d.a)t2;
            Collection collection2 = collection;
            boolean bl4 = false;
            collection2.add(new com.monmmo.d.n(a2, com.monmmo.d.n.a.a, null, 0, 12, null));
        }
        return (List)collection;
    }

    private static final boolean a(dt dt2, s s2) {
        Intrinsics.checkNotNullParameter((Object)s2, (String)"");
        return dt2.a(s2) != null;
    }

    private static final float a(l l2, String string, float f2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return l2.a(string, f2);
    }

    public static final /* synthetic */ l d(dt dt2) {
        return dt2.ac;
    }

    public static final /* synthetic */ void b(dt dt2, float f2) {
        dt2.D = f2;
    }

    public static final /* synthetic */ void c(dt dt2, float f2) {
        dt2.E = f2;
    }

    static {
        Object[] objectArray = new Integer[]{66, 160, 67, 61};
        aj = SetsKt.setOf((Object[])objectArray);
    }

    public static final class a {
        private a() {
        }

        public final Set a() {
            return aj;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[com.monmmo.d.a.values().length];
            try {
                nArray[com.monmmo.d.a.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.b.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.e.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.l.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.f.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.g.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.c.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.d.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.u.ordinal()] = 9;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}

