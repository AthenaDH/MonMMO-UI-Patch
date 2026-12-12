/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.Color;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.ay;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.cq;
import com.monmmo.client.z.g.cw;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.ds;
import com.monmmo.client.z.g.dt;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class dr {
    public static final dr a = new dr();

    private dr() {
    }

    // ---- Dark Glass: draggable scrollbars -------------------------------------------
    // The client's Fluidity lists/grids only scroll with the wheel or keys; their scrollbar was
    // drawn but could not be grabbed. Poll the pointer each frame: a press on (or near) the track
    // starts a drag owned by that list's scroll state, and the thumb follows the pointer until
    // the button is released. A press on the track away from the thumb jumps there.
    private static cq dragOwner;
    private static float dragGrab;

    static boolean dragScroll(cq cq2, a track, ds ds2) {
        if (Gdx.input == null || Gdx.graphics == null || track.d() <= 0.0f || ds2.e() <= 0) {
            return false;
        }
        boolean down = Gdx.input.isButtonPressed(Input.Buttons.LEFT) || Gdx.input.isTouched();
        if (!down) {
            if (dragOwner == cq2) {
                dragOwner = null;
            }
            return false;
        }
        float px = com.monmmo.client.z.cy.a.f();
        float py = com.monmmo.client.z.cy.a.d() - (float)com.monmmo.client.z.cy.a.g();
        a thumb = bh.a.a(track, ds2.c(), ds2.b(), ds2.a());
        if (Gdx.input.justTouched()) {
            float slop = Math.max(8.0f, 14.0f - track.c()) ;
            boolean hit = px >= track.a() - slop && px <= track.f() + slop && py >= track.b() - 2.0f && py <= track.e() + 2.0f;
            if (!hit) {
                return false;
            }
            dragOwner = cq2;
            // grab offset inside the thumb; outside it, centre the thumb on the pointer
            dragGrab = (py >= thumb.b() && py <= thumb.e()) ? thumb.e() - py : thumb.d() / 2.0f;
        }
        if (dragOwner != cq2) {
            return false;
        }
        float travel = track.d() - thumb.d();
        if (travel <= 0.0f) {
            return false;
        }
        float topOfThumb = py + dragGrab;
        float frac = RangesKt.coerceIn((float)((track.e() - topOfThumb) / travel), (float)0.0f, (float)1.0f);
        int target = Math.round(frac * (float)ds2.e());
        return cq2.a(target - ds2.a());
    }

    public final ds a(l l2, dt dt2, aw aw2, a a2, cq cq2, int n2, db db2, float f2, Function1 function1, Function1 function12, Function2 function2) {
        Function1 function13;
        int n3;
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cq2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function2, (String)"");
        float f3 = RangesKt.coerceIn((float)f2, (float)1.0f, (float)RangesKt.coerceAtLeast((float)a2.d(), (float)1.0f));
        ds ds2 = cq2.a(a2, n2, f3);
        if (ds2.f() && dr.dragScroll(cq2, bh.a.e(a2, db2), ds2)) {
            ds2 = cq2.a(a2, n2, f3);
        }
        if (n2 <= 0 || ds2.d() <= 0) {
            return ds2;
        }
        a a3 = ds2.f() ? bh.a.e(a2, db2) : null;
        a a4 = a3 == null ? a2 : new a(a2.a(), a2.b(), RangesKt.coerceAtLeast((float)(a2.c() - db2.p() - db2.e() / 2.0f), (float)0.0f), a2.d());
        List list = bh.a.a(a4, f3, ds2.d());
        dt dt3 = dt2;
        l l3 = l2;
        List list2 = list;
        Function1 function14 = function12;
        if (function14 != null) {
            Function1 function15 = function14;
            List list3 = list2;
            l l4 = l3;
            dt dt4 = dt3;
            n3 = 0;
            final ds ds2Final = ds2;
            Function1 function16 = arg_0 -> dr.a(function15, ds2Final, ((Number)arg_0).intValue());
            dt3 = dt4;
            l3 = l4;
            list2 = list3;
            function13 = function16;
        } else {
            function13 = null;
        }
        dt3.a(l3, list2, function13);
        Iterator iterator = ((Iterable)list).iterator();
        int n4 = 0;
        while (iterator.hasNext()) {
            n3 = n4++;
            a a5 = (a)iterator.next();
            int n5 = ds2.a() + n3;
            if (function1 != null) {
                aw2.a(a5, (arg_0, arg_1) -> dr.a(function1, n5, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
            }
            function2.invoke((Object)n5, (Object)a5);
        }
        if (a3 != null) {
            this.a(l2, aw2, a3, ds2, db2);
        }
        return ds2;
    }

    public static /* synthetic */ ds a(dr dr2, l l2, dt dt2, aw aw2, a a2, cq cq2, int n2, db db2, float f2, Function1 function1, Function1 function12, Function2 function2, int n3, Object object) {
        if ((n3 & 0x40) != 0) {
            db2 = dt2.a();
        }
        if ((n3 & 0x80) != 0) {
            f2 = db2.f();
        }
        if ((n3 & 0x100) != 0) {
            function1 = null;
        }
        if ((n3 & 0x200) != 0) {
            function12 = null;
        }
        return dr2.a(l2, dt2, aw2, a2, cq2, n2, db2, f2, function1, function12, function2);
    }

    public final ay a(l l2, dt dt2, aw aw2, a a2, cq cq2, int n2, float f2, float f3, db db2, Function1 function1, Function2 function2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cq2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function2, (String)"");
        if (n2 <= 0 || f3 <= 0.0f || a2.c() <= 0.0f || a2.d() <= 0.0f) {
            return new ay(ds.a.a(), 1, 0);
        }
        float f4 = RangesKt.coerceAtMost((float)f3, (float)a2.d());
        a a3 = a2;
        int n3 = dr.a(db2, f2, n2, a2.c());
        if (dr.a(n2, n3) > RangesKt.coerceAtLeast((int)bh.a.g(a2, f4), (int)1)) {
            a3 = new a(a2.a(), a2.b(), RangesKt.coerceAtLeast((float)(a2.c() - db2.p() - db2.e() / 2.0f), (float)1.0f), a2.d());
            n3 = dr.a(db2, f2, n2, a3.c());
        }
        int n4 = dr.a(n2, n3);
        ds ds2 = cq2.a(a3, n4, f4);
        if (ds2.f() && dr.dragScroll(cq2, bh.a.e(a2, db2), ds2)) {
            ds2 = cq2.a(a3, n4, f4);
        }
        float f5 = RangesKt.coerceAtLeast((float)((a3.c() - db2.e() * (float)(n3 - 1)) / (float)n3), (float)1.0f);
        int n5 = ds2.d();
        for (int i2 = 0; i2 < n5; ++i2) {
            int n6;
            float f6 = a3.e() - (float)i2 * f4;
            int n7 = n3;
            for (int i3 = 0; i3 < n7 && (n6 = (ds2.a() + i2) * n3 + i3) < n2; ++i3) {
                a a4 = new a(a3.a() + (float)i3 * (f5 + db2.e()), f6 - f4, f5, f4);
                if (function1 != null) {
                    final int n6Final = n6;
                    aw2.a(a4, (arg_0, arg_1) -> dr.b(function1, n6Final, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
                }
                function2.invoke((Object)n6, (Object)a4);
            }
        }
        if (ds2.f()) {
            this.a(l2, aw2, bh.a.e(a2, db2), ds2, db2);
        }
        return new ay(ds2, n3, n2);
    }

    public final void a(l l2, aw aw2, a a2, ds ds2, db db2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)ds2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        if (!ds2.f()) {
            return;
        }
        l2.a(aw2.a(0.165f, 0.188f, 0.290f, 0.65f), a2.a(), a2.b(), a2.c(), a2.d(), a2.c() / 2.0f);
        a a3 = bh.a.a(a2, ds2.c(), ds2.b(), ds2.a());
        l2.a(aw2.a(0.741f, 0.604f, 1.000f, 0.85f), a3.a(), a3.b(), a3.c(), a3.d(), a3.c() / 2.0f);
    }

    public final void a(l l2, aw aw2, a a2, String string, bs bs2, db db2, boolean bl2, boolean bl3, Function0 function0) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        this.a(l2, aw2, a2, db2, bl2, bl3);
        Color color = !bl3 ? bs2.h() : (bl2 ? Color.WHITE : bs2.g());
        l2.c(color, l2.a(string, a2.c() - db2.d(), db2.G()), a2.a() + a2.c() / 2.0f, dj.a.a(l2, a2, db2.G()), db2.G());
        if (bl3) {
            aw2.a(a2, (arg_0, arg_1) -> dr.a(function0, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
        }
    }

    public static /* synthetic */ void a(dr dr2, l l2, aw aw2, a a2, String string, bs bs2, db db2, boolean bl2, boolean bl3, Function0 function0, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x80) != 0) {
            bl3 = true;
        }
        dr2.a(l2, aw2, a2, string, bs2, db2, bl2, bl3, function0);
    }

    public final void a(l l2, aw aw2, a a2, String string, boolean bl2, bs bs2, db db2, float f2, Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        this.a(l2, aw2, a2, db2, false, true);
        float f3 = dj.a.a(l2, a2, f2);
        String string2 = bl2 ? "ON" : "OFF";
        float f4 = l2.a(string2, db2.H());
        l2.a(bs2.g(), l2.a(string, a2.c() - f4 - 12.0f - db2.d() * 3.0f, f2), a2.a() + 12.0f, f3, f2);
        l2.b(bl2 ? bs2.i() : bs2.h(), string2, a2.f() - 12.0f, f3, db2.H());
        a a3 = new a(a2.f() - 12.0f - f4 - db2.e() - 26.0f, a2.b() + (a2.d() - 14.0f) / 2.0f, 26.0f, 14.0f);
        l2.a(bl2 ? aw2.a(0.243f, 0.192f, 0.408f, 0.95f) : aw2.a(0.165f, 0.188f, 0.290f, 0.90f), bl2 ? bs2.i() : aw2.a(0.475f, 0.498f, 0.627f, 0.75f), a3.a(), a3.b(), a3.c(), a3.d(), 7.0f, 1.1f);
        float knobR = 5.0f;
        float knobX = bl2 ? a3.f() - knobR - 2.0f : a3.a() + knobR + 2.0f;
        l2.c(bl2 ? bs2.i() : bs2.h(), knobX, a3.b() + a3.d() / 2.0f, knobR);
        aw2.a(a2, (arg_0, arg_1) -> dr.a(function1, bl2, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
    }

    public static /* synthetic */ void a(dr dr2, l l2, aw aw2, a a2, String string, boolean bl2, bs bs2, db db2, float f2, Function1 function1, int n2, Object object) {
        if ((n2 & 0x80) != 0) {
            f2 = db2.G();
        }
        dr2.a(l2, aw2, a2, string, bl2, bs2, db2, f2, function1);
    }

    public final void a(l l2, aw aw2, a a2, String string, cw cw2, String string2, bs bs2, db db2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)cw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        float f2 = dj.a.a(l2, a2, db2.G());
        float f3 = l2.a(string2, db2.H());
        float f4 = RangesKt.coerceAtLeast((float)(a2.c() * 0.34f), (float)0.0f);
        l2.a(bl2 ? bs2.g() : bs2.h(), l2.a(string, f4, db2.H()), a2.a() + 12.0f, f2, db2.H());
        l2.b(bs2.h(), string2, a2.f() - 12.0f, f2, db2.H());
        float f5 = a2.a() + 12.0f + f4 + db2.e();
        float f6 = RangesKt.coerceAtLeast((float)(a2.f() - 12.0f - f3 - db2.e() - f5), (float)1.0f);
        a a3 = new a(f5, a2.b() + (a2.d() - 6.0f) / 2.0f, f6, 6.0f);
        cw2.a(new a(a3.a(), a2.b() + (a2.d() - 14.0f) / 2.0f, a3.c(), 14.0f));
        l2.a(aw2.a(0.165f, 0.188f, 0.290f, 0.92f), a3.a(), a3.b(), a3.c(), a3.d(), 3.0f);
        a a4 = cw2.c();
        float progW = RangesKt.coerceIn((float)(a4.a() + a4.c() / 2.0f - a3.a()), (float)0.0f, (float)a3.c());
        if (progW > 0.0f) {
            l2.a(aw2.a(0.741f, 0.604f, 1.000f, bl2 ? 0.95f : 0.45f), a3.a(), a3.b(), progW, a3.d(), 3.0f);
        }
        l2.c(!bl2 ? bs2.h() : (cw2.b() ? bs2.i() : bs2.g()), a4.a() + a4.c() / 2.0f, a3.b() + a3.d() / 2.0f, 6.0f);
        if (bl2) {
            aw2.a(a2, (arg_0, arg_1) -> dr.a(cw2, ((Number)arg_0).floatValue(), ((Number)arg_1).floatValue()));
        }
    }

    public static /* synthetic */ void a(dr dr2, l l2, aw aw2, a a2, String string, cw cw2, String string2, bs bs2, db db2, boolean bl2, int n2, Object object) {
        if ((n2 & 0x100) != 0) {
            bl2 = true;
        }
        dr2.a(l2, aw2, a2, string, cw2, string2, bs2, db2, bl2);
    }

    public final void a(l l2, aw aw2, a a2, db db2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        if (bl2) {
            l2.a(aw2.a(0.390f, 0.280f, 0.680f, 0.96f), aw2.a(0.840f, 0.740f, 1.000f, 1.0f), a2.a(), a2.b(), a2.c(), a2.d(), 9.0f, 1.2f);
        } else if (aw2.a(a2)) {
            l2.a(aw2.a(0.240f, 0.280f, 0.480f, 0.94f), aw2.a(0.680f, 0.720f, 0.940f, 0.92f), a2.a(), a2.b(), a2.c(), a2.d(), 9.0f, 1.0f);
        }
    }

    public final void a(l l2, aw aw2, a a2, db db2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)aw2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        this.a(l2, aw2, a2, db2, false, true);
    }

    private final void a(l l2, aw aw2, a a2, db db2, boolean bl2, boolean bl3) {
        boolean hovered = bl3 && aw2.a(a2);
        Color fill = !bl3 ? aw2.a(0.120f, 0.145f, 0.260f, 0.72f)
            : (bl2 ? aw2.a(0.390f, 0.280f, 0.680f, 0.96f)
            : (hovered ? aw2.a(0.270f, 0.310f, 0.520f, 0.96f)
            : aw2.a(0.200f, 0.230f, 0.400f, 0.94f)));
        Color border = !bl3 ? aw2.a(0.475f, 0.498f, 0.627f, 0.48f)
            : (bl2 ? aw2.a(0.840f, 0.740f, 1.000f, 1.0f)
            : (hovered ? aw2.a(0.741f, 0.604f, 1.000f, 0.95f)
            : aw2.a(0.550f, 0.600f, 0.780f, 0.90f)));
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), 9.0f, 1.2f);
    }

    private static final boolean a(Function1 function1, ds ds2, int n2) {
        return (Boolean)function1.invoke((Object)(ds2.a() + n2));
    }

    private static final boolean a(Function1 function1, int n2, float f2, float f3) {
        function1.invoke((Object)n2);
        return true;
    }

    private static final int a(db db2, float f2, int n2, float f3) {
        return RangesKt.coerceIn((int)((int)((f3 + db2.e()) / (f2 + db2.e()))), (int)1, (int)n2);
    }

    private static final int a(int n2, int n3) {
        return (n2 + n3 - 1) / n3;
    }

    private static final boolean b(Function1 function1, int n2, float f2, float f3) {
        function1.invoke((Object)n2);
        return true;
    }

    private static final boolean a(Function0 function0, float f2, float f3) {
        function0.invoke();
        return true;
    }

    private static final boolean a(Function1 function1, boolean bl2, float f2, float f3) {
        function1.invoke((Object)(!bl2));
        return true;
    }

    private static final boolean a(cw cw2, float f2, float f3) {
        return cw2.b(f2, f3);
    }
}

