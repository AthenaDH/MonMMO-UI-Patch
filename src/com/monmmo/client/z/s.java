/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Application
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.InputAdapter
 *  com.badlogic.gdx.InputProcessor
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  com.badlogic.gdx.utils.Clipboard
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.ArrayDeque
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.Clipboard;
import com.monmmo.client.ab.bm;
import com.monmmo.client.ab.bn;
import com.monmmo.client.ab.bo;
import com.monmmo.client.ab.nq;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.cd;
import com.monmmo.client.z.cm;
import com.monmmo.client.z.cy;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.HudLayout;
import com.monmmo.client.z.g.ed;
import com.monmmo.client.z.h.j;
import com.monmmo.client.z.h.n;
import com.monmmo.client.z.h.o;
import com.monmmo.client.z.l;
import com.monmmo.client.z.r;
import com.monmmo.client.z.w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

public final class s {
    public static final b a = new b(null);
    private final w b;
    private final bm c;
    private final a d;
    private boolean e;
    private boolean f;
    private final StringBuilder g;
    private final bs h;
    private n i;
    private o j;
    private j k;
    private final Lazy l;
    private boolean m;
    private l n;
    private final Color o;
    private final Color p;
    private final Color q;
    private Long r;
    private ed.b s;
    private com.monmmo.client.z.l.a t;
    private com.monmmo.client.z.l.a u;
    private com.monmmo.client.z.l.a v;
    private List w;
    private com.monmmo.client.z.l.a x;
    private com.monmmo.client.z.l.a y;
    private com.monmmo.client.z.l.a z;
    private com.monmmo.client.z.l.a A;
    private final ArrayList B;
    private final ArrayList C;
    private cd.c.a D;
    private cd.c.a E;
    private float F;
    private float G;
    private float H;
    private com.monmmo.client.z.l.a I;
    private com.monmmo.client.z.l.a J;
    private int K;
    private DragMode L;
    private float M;
    private float N;
    private long O;
    private DragMode P;
    private boolean Q;
    private float R;
    private boolean S;
    private final InputProcessor T;
    private static final Set U;
    private static final Set V;
    private static final Color W;
    private static final Color X;
    private static final Color Y;
    private static final Color Z;
    private float chatResizeBottom = -1.0f;
    private boolean chatSizeLoaded = false;
    private static final Color aa;
    private static final Color ab;
    private static final Set ac;
    private static final Set ad;
    private static final Set ae;
    private static final Map af;
    private static final Regex ag;
    private static final Map ah;
    private static final Color ai;
    private static final Color aj;

    public s(w w2, bm bm2, a a2) {
        Intrinsics.checkNotNullParameter((Object)w2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bm2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        this.b = w2;
        this.c = bm2;
        this.d = a2;
        com.monmmo.client.z.g.HudLayout.registerChat(this);
        this.g = new StringBuilder();
        this.h = new bs();
        this.i = com.monmmo.client.z.h.n.a.a();
        this.j = this.i.a(this.b);
        this.l = LazyKt.lazy(() -> com.monmmo.client.z.s.E(this));
        this.o = new Color();
        this.p = new Color();
        this.q = new Color();
        this.w = com.monmmo.client.ab.bs.a.a(false);
        this.B = new ArrayList();
        this.C = new ArrayList();
        this.K = 5;
        this.L = DragMode.a;
        this.P = DragMode.a;
        this.T = (InputProcessor)new InputAdapter(){

            public boolean keyDown(int n2) {
                s.this.S = false;
                switch (n2) {
                    case 92: {
                        s.this.a(-s.this.s());
                        s.this.u();
                        return true;
                    }
                    case 93: {
                        s.this.a(s.this.s());
                        s.this.u();
                        return true;
                    }
                    case 3: {
                        s.this.e();
                        s.this.u();
                        return true;
                    }
                    case 123: {
                        s.this.d();
                        s.this.u();
                        return true;
                    }
                }
                if (!s.this.a()) {
                    if (!a.a(n2, s.this.d.b(), s.this.d.a())) {
                        return false;
                    }
                    s.this.a(n2 == 76 ? "/" : "");
                    s.this.S = true;
                    return true;
                }
                switch (n2) {
                    case 66: 
                    case 160: {
                        s.this.q();
                        s.this.S = true;
                        break;
                    }
                    case 111: {
                        s.this.i();
                        break;
                    }
                    case 67: {
                        if (((CharSequence)s.this.g).length() > 0) {
                            s.this.g.setLength(s.this.g.length() - 1);
                        }
                        s.this.S = true;
                        break;
                    }
                    case 61: {
                        s.this.p();
                        s.this.S = true;
                        break;
                    }
                }
                return true;
            }

            public boolean keyTyped(char c2) {
                if (s.this.S) {
                    s.this.S = false;
                    return true;
                }
                if (!s.this.a()) {
                    if (c2 != '/' || !s.this.d.b()) {
                        return false;
                    }
                    s.this.a("/");
                    return true;
                }
                if (Intrinsics.compare((int)c2, (int)32) < 0 || c2 == '\u007f') {
                    return true;
                }
                if (s.this.g.length() >= 255) {
                    return true;
                }
                s.this.g.append(c2);
                return true;
            }

            public boolean keyUp(int n2) {
                return s.this.a();
            }

            public boolean scrolled(float f2, float f3) {
                float f4;
                if (com.monmmo.client.z.g.WindowOcclusion.coversPointer()) {
                    return false;
                }
                com.monmmo.client.z.l.a a2 = s.this.u;
                if (a2 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = a2;
                Pair pair = s.this.t();
                if (pair == null) {
                    return false;
                }
                Pair pair2 = pair;
                float f5 = ((Number)pair2.component1()).floatValue();
                if (!a3.a(f5, f4 = ((Number)pair2.component2()).floatValue())) {
                    return false;
                }
                s.this.a(Math.round(f3) * 1);
                return true;
            }

            public boolean touchDown(int n2, int n3, int n4, int n5) {
                Object object;
                Object object2;
                com.monmmo.client.z.l.a a2;
                if (com.monmmo.client.z.g.WindowOcclusion.covers(n2, n3)) {
                    return false;
                }
                com.monmmo.client.z.l.a a3 = s.this.u;
                if (a3 == null) {
                    return false;
                }
                com.monmmo.client.z.l.a a4 = a3;
                float f2 = n2;
                float f3 = cy.a.d() - (float)n3;
                if (!a4.a(f2, f3)) {
                    return false;
                }
                com.monmmo.client.z.l.a a5 = s.this.J;
                if (a5 != null) {
                    a2 = a5;
                    object2 = s.this;
                    object = a2;
                    if (((com.monmmo.client.z.l.a)object).a(f2, f3)) {
                        return ((s)object2).a(DragMode.d, a4, f2, f3);
                    }
                }
                com.monmmo.client.z.l.a a6 = s.this.I;
                if (a6 != null) {
                    a2 = a6;
                    object2 = s.this;
                    object = a2;
                    if (((com.monmmo.client.z.l.a)object).a(f2, f3)) {
                        if (!HudLayout.isPinned("chat")) {
                            HudLayout.beginMove("chat", f2, f3, n4, n5);
                        }
                        return true;
                    }
                }
                if (a5 != null && a5.a(f2, f3) && !HudLayout.isPinned("chat")) {
                    s.this.chatResizeBottom = a4.b();
                }
                com.monmmo.client.z.l.a a7 = s.this.z;
                if (a7 != null) {
                    a2 = a7;
                    object2 = s.this;
                    object = a2;
                    if (((com.monmmo.client.z.l.a)object).a(f2, f3)) {
                        ((s)object2).L = DragMode.b;
                        com.monmmo.client.z.l.a a8 = ((s)object2).A;
                        ((s)object2).R = a8 != null && a8.a(f2, f3) ? f3 - (a8.b() + a8.d() / 2.0f) : 0.0f;
                        ((s)object2).b(cd.c.a.a((com.monmmo.client.z.l.a)object, f3 - ((s)object2).R, ((s)object2).c.l().size(), ((s)object2).K));
                        return true;
                    }
                }
                com.monmmo.client.z.l.a a9 = s.this.v;
                if (a9 != null) {
                    a2 = a9;
                    object2 = s.this;
                    object = a2;
                    if (((com.monmmo.client.z.l.a)object).a(f2, f3)) {
                        List list = ((s)object2).w;
                        int n6 = RangesKt.coerceIn((int)cd.c.a.a((com.monmmo.client.z.l.a)object, list.size(), f2), (int)0, (int)(list.size() - 1));
                        ((s)object2).a((com.monmmo.client.ab.bs)((Object)list.get(n6)), "clicked the tab strip");
                        return true;
                    }
                }
                com.monmmo.client.z.l.a a10 = s.this.x;
                if (a10 != null) {
                    a2 = a10;
                    object2 = s.this;
                    object = a2;
                    if (((com.monmmo.client.z.l.a)object).a(f2, f3)) {
                        ((s)object2).p();
                        return true;
                    }
                }
                com.monmmo.client.z.l.a a11 = s.this.y;
                if (a11 != null) {
                    a2 = a11;
                    object2 = s.this;
                    object = a2;
                    if (((com.monmmo.client.z.l.a)object).a(f2, f3)) {
                        ((s)object2).d();
                        ((s)object2).u();
                        return true;
                    }
                }
                Iterator iterator = s.this.B.iterator();
                Intrinsics.checkNotNullExpressionValue(iterator, (String)"");
                while (iterator.hasNext()) {
                    Pair p1 = (Pair)iterator.next();
                    com.monmmo.client.z.l.a r1 = (com.monmmo.client.z.l.a)p1.component1();
                    String str1 = (String)p1.component2();
                    if (!r1.a(f2, f3)) continue;
                    if (!s.this.d.b()) {
                        System.out.println((Object)("chat: whisper to \"" + str1 + "\" refused -- the world is busy"));
                        return true;
                    }
                    s.this.a("/w " + str1 + " ");
                    return true;
                }
                Iterator iterator3 = s.this.C.iterator();
                Intrinsics.checkNotNullExpressionValue(iterator3, (String)"");
                while (iterator3.hasNext()) {
                    Pair p2 = (Pair)iterator3.next();
                    com.monmmo.client.z.l.a r2 = (com.monmmo.client.z.l.a)p2.component1();
                    String str2 = (String)p2.component2();
                    if (!r2.a(f2, f3)) continue;
                    s.this.e(str2);
                    return true;
                }
                if (n5 == 0 && !s.this.a() && s.this.d.b()) {
                    com.monmmo.client.z.s.a(s.this, null, 1, null);
                }
                return true;
            }

            public boolean touchDragged(int n2, int n3, int n4) {
                if (s.this.L == DragMode.a) {
                    return false;
                }
                float f2 = n2;
                float f3 = cy.a.d() - (float)n3;
                switch (DragWhenMappings.a[s.this.L.ordinal()]) {
                    case 1: {
                        com.monmmo.client.z.l.a a2 = s.this.z;
                        if (a2 == null) {
                            return false;
                        }
                        com.monmmo.client.z.l.a a3 = a2;
                        s.this.b(cd.c.a.a(a3, f3 - s.this.R, s.this.c.l().size(), s.this.K));
                        break;
                    }
                    case 2: {
                        s.this.Q = true;
                        s.this.D = cd.c.a.a(s.this.r(), f2 - s.this.M, f3 - s.this.N, s.this.F, s.this.G, s.this.H);
                        break;
                    }
                    case 3: {
                        if (HudLayout.isPinned("chat")) {
                            return true;
                        }
                        s.this.Q = true;
                        s.this.D = cd.c.a.a(s.this.r(), f2 - s.this.M, f3 - s.this.N, s.this.F, s.this.G, s.this.H, s.this.a());
                        if (HudLayout.hasPosition("chat") && s.this.chatResizeBottom >= 0.0f) {
                            com.monmmo.client.z.l.a preview = cd.c.a.a(s.this.D, s.this.H, s.this.e);
                            HudLayout.setPosition("chat", HudLayout.bounds("chat") != null ? HudLayout.bounds("chat").a() : preview.a(), s.this.chatResizeBottom + preview.d());
                        }
                        break;
                    }
                    case 4: {
                        return false;
                    }
                    default: {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                return true;
            }

            public boolean touchUp(int n2, int n3, int n4, int n5) {
                if (s.this.L == DragMode.a) {
                    return false;
                }
                if (s.this.L != DragMode.b) {
                    cd.c.a a2 = s.this.D;
                    if (a2 != null) {
                        cd.c.a a3 = a2;
                        s s2 = s.this;
                        cd.c.a a4 = a3;
                        s2.d.a(a4);
                        HudLayout.setSize("chat", a4.c(), (float)a4.d());
                        String string = "chat: window " + (s2.L == DragMode.c ? "moved" : "resized") + " to " + a4.e() + " (x,y,w,rows)";
                        System.out.println((Object)string);
                    }
                }
                s.this.chatResizeBottom = -1.0f;
                s.this.L = DragMode.a;
                s.this.R = 0.0f;
                s.this.M = 0.0f;
                s.this.N = 0.0f;
                return true;
            }
        };
    }

    private static final class DragWhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[DragMode.values().length];
            try { nArray[DragMode.b.ordinal()] = 1; } catch (NoSuchFieldError ignored) {}
            try { nArray[DragMode.c.ordinal()] = 2; } catch (NoSuchFieldError ignored) {}
            try { nArray[DragMode.d.ordinal()] = 3; } catch (NoSuchFieldError ignored) {}
            try { nArray[DragMode.a.ordinal()] = 4; } catch (NoSuchFieldError ignored) {}
            a = nArray;
        }
    }

    public final boolean a() {
        return this.e;
    }

    public final boolean b() {
        return com.monmmo.client.z.h.o.a.a(this.h.a()) > 0.5;
    }

    public final n a(n n2) {
        Intrinsics.checkNotNullParameter((Object)((Object)n2), (String)"");
        if (n2 == this.i && this.n != null) {
            return this.i;
        }
        this.i = n2;
        this.j = n2.a(this.b);
        this.m = false;
        this.h.a(this.j.a());
        l l2 = this.n;
        if (l2 != null) {
            l l3 = l2;
            boolean bl2 = false;
            this.a(l3, this.j);
        }
        if (this.j.f() == null) {
            j j2 = this.k;
            if (j2 != null) {
                j2.d();
            }
        } else {
            j j3 = this.k;
            if (j3 != null) {
                j3.c();
            }
        }
        System.out.println((Object)("chat: theme -> " + this.j.h()));
        return this.i;
    }

    private final void a(l l2, o o2) {
        l2.a(a.a(o2.e()) ? null : o2.e());
        l2.a(o2.g());
    }

    private final o o() {
        Lazy lazy = this.l;
        return (o)lazy.getValue();
    }

    public final boolean c() {
        return this.r != null;
    }

    public final void a(ed.b b2) {
        this.s = b2;
    }

    public final void a(com.monmmo.client.z.l.a a2) {
        this.t = a2;
    }

    private final d a(List list, int n2, int n3, float f2, l l2) {
        if (list.isEmpty() || n3 <= 0) {
            return new d(CollectionsKt.emptyList(), 0);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        int n4 = 0;
        for (int i2 = RangesKt.coerceAtMost((int)n2, (int)(list.size() - 1)); i2 >= 0 && arrayDeque.size() < n3; --i2) {
            bm.b b2 = (bm.b)list.get(i2);
            String string = this.b(b2);
            String string2 = string + b2.m();
            nq nq2 = this.c.a(b2);
            float f3 = com.monmmo.client.z.r.a.b(l2, nq2, 1.0f, l2.a(1.0f));
            float f4 = cd.c.a.a(b2, arg_0 -> com.monmmo.client.z.s.a(l2, (String)arg_0));
            List list2 = cd.a.b(string2, f2 - f3 - f4, arg_0 -> com.monmmo.client.z.s.b(l2, (String)arg_0));
            boolean bl2 = false;
            for (int i3 = list2.size() - 1; i3 >= 0 && arrayDeque.size() < n3; --i3) {
                arrayDeque.addFirst((Object)new e(b2, (String)list2.get(i3), string, string2, nq2, i3 == 0 ? f3 : f3 + f4, i3 == 0));
                bl2 = true;
            }
            if (!bl2) continue;
            ++n4;
        }
        return new d(CollectionsKt.toList((Iterable)((Iterable)arrayDeque)), n4);
    }

    private final String b(bm.b b2) {
        String string = b2.a() == -1 ? "> " : "";
        return string + b2.a((Function1)(obj -> ((bo)obj).c()));
    }

    private final int a(List list) {
        int n2;
        block2: {
            Long l2 = this.r;
            if (l2 == null) {
                return list.size() - 1;
            }
            long l3 = l2;
            List list2 = list;
            boolean bl2 = false;
            ListIterator listIterator = list2.listIterator(list2.size());
            while (listIterator.hasPrevious()) {
                bm.b b2 = (bm.b)listIterator.previous();
                boolean bl3 = false;
                if (!(b2.e() <= l3)) continue;
                n2 = listIterator.nextIndex();
                break block2;
            }
            n2 = -1;
        }
        int n3 = n2;
        return n3 < 0 ? RangesKt.coerceAtMost((int)(this.K - 1), (int)(list.size() - 1)) : n3;
    }

    private final int b(List list) {
        return RangesKt.coerceAtLeast((int)RangesKt.coerceAtMost((int)(this.K - 1), (int)(list.size() - 1)), (int)0);
    }

    public final void a(int n2) {
        this.f = true;
        List list = this.c.l();
        if (list.isEmpty()) {
            return;
        }
        int n3 = this.b(list);
        int n4 = RangesKt.coerceIn((int)(this.a(list) + n2), (int)n3, (int)(list.size() - 1));
        this.r = n4 >= list.size() - 1 ? null : Long.valueOf(((bm.b)list.get(n4)).e());
    }

    public final void d() {
        this.f = true;
        this.r = null;
    }

    public final void e() {
        this.f = true;
        List list = this.c.l();
        if (list.isEmpty()) {
            return;
        }
        this.r = ((bm.b)list.get(this.b(list))).e();
    }

    private final void b(int n2) {
        List list = this.c.l();
        if (list.isEmpty()) {
            return;
        }
        int n3 = RangesKt.coerceIn((int)n2, (int)this.b(list), (int)(list.size() - 1));
        this.r = n3 >= list.size() - 1 ? null : Long.valueOf(((bm.b)list.get(n3)).e());
    }

    public final void f() {
        this.D = null;
        this.E = null;
        System.out.println((Object)"chat: window reset to the default anchor and size");
        if (this.F > 0.0f) {
            this.d.a(cd.c.a.b(this.F, this.G));
        }
    }

    public final void a(cd.c.a a2) {
        this.D = a2;
        if (a2 != null) {
            System.out.println((Object)("chat: window restored to " + a2.e() + " (x,y,w,rows)"));
        }
    }

    public final void g() {
        this.u = null;
        this.v = null;
        this.x = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.I = null;
        this.J = null;
        this.B.clear();
        this.C.clear();
        this.L = DragMode.a;
        this.R = 0.0f;
        this.M = 0.0f;
        this.N = 0.0f;
        this.P = DragMode.a;
        this.O = 0L;
    }

    public final boolean h() {
        return this.d.b();
    }

    public final void a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        if (this.e) {
            return;
        }
        this.e = true;
        this.f = true;
        this.g.setLength(0);
        this.g.append(string);
        String string2 = "chat: input line OPEN on " + this.c.f().b() + (String)(((CharSequence)string).length() == 0 ? "" : " (\"" + string + "\")");
        System.out.println((Object)string2);
    }

    public static /* synthetic */ void a(s s2, String string, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = "";
        }
        s2.a(string);
    }

    public final void i() {
        if (!this.e) {
            return;
        }
        this.e = false;
        this.g.setLength(0);
        System.out.println((Object)"chat: input line closed");
    }

    private final void p() {
        bo bo2 = this.c.h();
        String string = this.c.m();
        String string2 = "chat: send channel -> " + bo2.b() + " (mode " + bo2.d() + ")" + (String)(bo2.e() ? (string == null ? " -- \u26a0 no reply target yet; use /w <name> <text> to name one" : " -- to \"" + string + "\" unless /w names somebody else") : "");
        System.out.println((Object)string2);
    }

    public final void a(com.monmmo.client.ab.bs bs2, String string) {
        Intrinsics.checkNotNullParameter((Object)((Object)bs2), (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.f = true;
        this.c.a(bs2);
        this.d.a(bs2);
        String string2 = "chat: overlay view -> " + bs2.a() + " (" + string + "; " + this.c.l().size() + " of " + this.c.c().size() + " line(s) shown; a hidden line is still in the log)";
        System.out.println((Object)string2);
    }

    private final void q() {
        String string = this.g.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"");
        String string2 = ((Object)StringsKt.trim((CharSequence)string)).toString();
        this.e = false;
        this.g.setLength(0);
        if (((CharSequence)string2).length() == 0) {
            System.out.println((Object)"chat: nothing typed -- closed, nothing sent");
            return;
        }
        if (a.a(string2)) {
            this.c.d(string2);
        }
        if (this.c(string2) && this.d.e()) {
            System.out.println((Object)("chat: \"" + string2 + "\" -- REFUSED, a battle owns the screen; nothing sent"));
            this.c.d("not during a battle -- type it again once the fight is over");
            return;
        }
        if (this.b(string2)) {
            return;
        }
        if (Intrinsics.areEqual((Object)a.b(string2), (Object)"/admin eventstudio") && this.d.d()) {
            return;
        }
        if (this.d(string2)) {
            return;
        }
        if (this.c.c(string2)) {
            return;
        }
        String string3 = StringsKt.substringBefore$default((String)string2, (char)' ', null, (int)2, null).toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
        String string4 = string3;
        String string5 = ((Object)StringsKt.trim((CharSequence)StringsKt.substringAfter((String)string2, (char)' ', (String)""))).toString();
        if (ac.contains(string4)) {
            String string6 = StringsKt.substringBefore$default((String)string5, (char)' ', null, (int)2, null);
            String string7 = ((Object)StringsKt.trim((CharSequence)StringsKt.substringAfter((String)string5, (char)' ', (String)""))).toString();
            if (((CharSequence)string6).length() == 0 || ((CharSequence)string7).length() == 0) {
                System.out.println((Object)("chat: \"" + string2 + "\" -- NOT SENT (usage: /w <name> <text>)"));
                this.c.d("usage: /w <name> <text>");
                return;
            }
            this.a(bo.i, string7, string6);
        } else if (ad.contains(string4)) {
            String string8 = this.c.m();
            if (string8 == null) {
                System.out.println((Object)("chat: \"" + string2 + "\" -- NOT SENT (nobody has whispered you this session)"));
                this.c.d("no one to reply to -- use /w <name> <text>");
                return;
            }
            if (((CharSequence)string5).length() == 0) {
                System.out.println((Object)("chat: \"" + string2 + "\" -- NOT SENT (usage: /r <text>)"));
                this.c.d("usage: /r <text>");
                return;
            }
            this.a(bo.i, string5, string8);
        } else if (this.c.f().e()) {
            String string9 = this.c.m();
            if (string9 == null) {
                System.out.println((Object)("chat: \"" + string2 + "\" -- NOT SENT (Whisper channel with no target)"));
                this.c.d("whisper to whom? use /w <name> <text>");
                return;
            }
            this.a(bo.i, string2, string9);
        } else {
            this.a(this.c.f(), string2, null);
        }
    }

    private final boolean b(String string) {
        if (!ae.contains(a.b(string))) {
            return false;
        }
        if (!this.d.c()) {
            System.out.println((Object)("chat: \"" + string + "\" -- the staff console is not unlocked for this session; sending it so the SERVER's own refusal is what the player reads"));
            return false;
        }
        System.out.println((Object)("chat: \"" + string + "\" -- STAFF CONSOLE opened locally, NOTHING sent (the legacy patcher's own trick: AdminPanelPatch.kt:202-241)"));
        this.c.d("staff console opened");
        return true;
    }

    private final boolean c(String string) {
        String string2 = a.b(string);
        return ae.contains(string2) || Intrinsics.areEqual((Object)string2, (Object)"/admin eventstudio") || Intrinsics.areEqual((Object)string2, (Object)"/rank") || af.containsKey(string2);
    }

    private final boolean d(String string) {
        Object object;
        Object object2;
        String string2 = a.b(string);
        if (Intrinsics.areEqual((Object)string2, (Object)"/rank")) {
            com.monmmo.client.ab.l recObj = this.c.q().b();
            object2 = recObj == null || recObj.a() == null ? "player" : recObj.a();
        } else {
            object2 = (String)af.get(string2);
            if (object2 == null) {
                return false;
            }
        }
        if (!this.d.a((String)(object = object2))) {
            System.out.println((Object)("chat: \"" + string + "\" -- the role panel could not open here; sending it so the SERVER's own answer is what the player reads"));
            return false;
        }
        System.out.println((Object)("chat: \"" + string + "\" -- ROLE PANEL for " + (String)object + " opened locally; the ONLY thing sent is the correlated rolepanel query the panel itself fires"));
        return true;
    }

    private final void a(bo bo2, String string, String string2) {
        Object object;
        String string3;
        boolean bl2;
        block6: {
            block5: {
                bl2 = this.d.a(bo2, string, string2);
                if (bl2 && string2 != null) {
                    this.c.b(string2);
                }
                string3 = bo2.b();
                object = string2;
                if (object == null) break block5;
                String string4 = (String)object;
                String string5 = string3;
                boolean bl3 = false;
                String string6 = " -> " + string4;
                string3 = string5;
                object = string6;
                if (string6 != null) break block6;
            }
            object = "";
        }
        String string7 = "chat: SEND [" + string3 + (String)object + "] \"" + string + "\" -> " + (String)(bl2 ? "C2S 0x08 mode=" + bo2.d() : "NOT SENT (no game channel)");
        System.out.println((Object)string7);
        if (!bl2) {
            this.c.d("not connected -- \"" + string + "\" was not sent");
        }
    }

    public final InputProcessor j() {
        return this.T;
    }

    private final cd.c.a r() {
        cd.c.a a2 = this.E;
        if (a2 == null && (a2 = this.D) == null) {
            a2 = cd.c.a.b(this.F, this.G);
        }
        return a2;
    }

    private final boolean a(DragMode c2, com.monmmo.client.z.l.a a2, float f2, float f3) {
        if (HudLayout.isPinned("chat")) {
            return true;
        }
        if (this.s != null || this.t != null) {
            return true;
        }
        long l2 = System.currentTimeMillis();
        if (c2 == this.P && !this.Q && l2 - this.O <= 400L) {
            this.O = 0L;
            this.P = DragMode.a;
            this.L = DragMode.a;
            this.f();
            return true;
        }
        this.O = l2;
        this.P = c2;
        this.Q = false;
        this.L = c2;
        if (c2 == DragMode.c) {
            this.M = f2 - a2.a();
            this.N = f3 - a2.b();
        } else {
            this.M = f2 - a2.f();
            this.N = f3 - a2.e();
        }
        return true;
    }

    private final int s() {
        return RangesKt.coerceAtLeast((int)(this.K - 1), (int)1);
    }

    private final Pair t() {
        if (Gdx.input == null) {
            return null;
        }
        return TuplesKt.to((Object)Float.valueOf(cy.a.f()), (Object)Float.valueOf(cy.a.d() - (float)cy.a.g()));
    }

    private final void e(String string) {
        Clipboard clipboard;
        Application application = Gdx.app;
        Object object = clipboard = application != null ? application.getClipboard() : null;
        if (clipboard == null) {
            System.out.println((Object)("chat: no clipboard on this backend -- \"" + string + "\" not copied"));
            return;
        }
        clipboard.setContents(string);
        System.out.println((Object)("chat: copied \"" + string + "\""));
        this.c.d("copied that line");
    }

    private final void u() {
        List list = this.c.l();
        int n2 = this.a(list);
        String string = "chat: scrollback -> line " + (n2 + 1) + " of " + list.size() + " shown (" + this.c.c().size() + " kept" + (this.c() ? "; End returns to the newest)" : "; following the newest)");
        System.out.println((Object)string);
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera) {
        String string;
        Object object;
        String string2;
        boolean bl2;
        Object object2;
        boolean bl3;
        Object object32;
        Object object4;
        Object object5;
        boolean bl4;
        Object object6;
        Object object7;
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        if (!this.f) {
            this.u = null;
            return;
        }
        List list = this.c.l();
        int n2 = this.a(list);
        l l2 = this.n;
        if (l2 == null) {
            object6 = object7 = new l(bitmapFont);
            boolean bl5 = false;
            this.n = (l)object6;
            this.a((l)object6, this.m ? this.o() : this.j);
            l2 = (l)object7;
        }
        l l3 = l2;
        l3.a(bitmapFont);
        float f2 = l3.a(1.0f);
        this.F = orthographicCamera.viewportWidth;
        this.G = orthographicCamera.viewportHeight;
        this.H = f2;
        cd.c.a a2 = this.D;
        if (a2 == null) {
            a2 = cd.c.a.b(this.F, this.G);
            if (!this.chatSizeLoaded) {
                this.chatSizeLoaded = true;
                float sw = HudLayout.getWidth("chat");
                float sh = HudLayout.getHeight("chat");
                if (sw > 40.0f && sh >= 1.0f) {
                    a2 = a2.a(a2.a(), a2.b(), sw, Math.round(sh));
                    this.D = a2;
                }
            }
        }
        object7 = cd.c.a.a(a2, this.F, this.G, f2);
        if (this.D == null && this.s != null && this.t == null) {
            com.monmmo.client.z.l.a dockBox = this.s.a(new com.monmmo.client.z.l.a(0.0f, 0.0f, this.F, this.G));
            float availLeft = dockBox.a() - ((cd.c.a)object7).a() - 8.0f;
            if (availLeft >= 200.0f && ((cd.c.a)object7).c() > availLeft) {
                object7 = new cd.c.a(((cd.c.a)object7).a(), ((cd.c.a)object7).b(), availLeft, ((cd.c.a)object7).d());
            } else if (availLeft < 200.0f && dockBox.c() > 0.0f && ((cd.c.a)object7).a() < 52.0f) {
                float narrowW = Math.min(((cd.c.a)object7).c(), Math.max(220.0f, this.F - 62.0f));
                object7 = new cd.c.a(52.0f, ((cd.c.a)object7).b(), narrowW, Math.min(((cd.c.a)object7).d(), 4));
            }
        }
        object6 = cd.c.a.a((cd.c.a)object7, f2, true);
        com.monmmo.client.z.l.a a3 = this.t;
        if (a3 != null) {
            com.monmmo.client.z.l.a a4 = a3;
            bl4 = false;
            object5 = new com.monmmo.client.z.l.a(a4.a(), a4.b(), Math.min(((com.monmmo.client.z.l.a)object6).c(), a4.c()), Math.min(((com.monmmo.client.z.l.a)object6).d(), a4.d()));
        } else {
            object5 = ed.a(ed.a, (com.monmmo.client.z.l.a)object6, this.s, new com.monmmo.client.z.l.a(0.0f, 0.0f, this.F, this.G), db.a.a(), true, null, 32, null);
            if (object5 == null) {
                object5 = object6;
            }
        }
        com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)object5;
        Object object8 = object4 = this.s == null && this.t == null ? object7 : ((cd.c.a)object7).a(a5.a(), a5.b(), a5.c(), RangesKt.coerceAtLeast((int)Math.min(((cd.c.a)object7).d(), (int)((a5.d() - 16.0f) / f2) - cd.c.a.a(true)), (int)0));
        if (!(this.s == null && this.t == null || this.L != DragMode.c && this.L != DragMode.d)) {
            this.L = DragMode.a;
        }
        cd.c.a chatLayout = (cd.c.a)object4;
        com.monmmo.client.z.l.a chatDefault = cd.c.a.a(chatLayout, f2, this.e);
        float vScale = HudLayout.viewportScale(this.F, this.G);
        if (vScale < 0.99f && this.L == DragMode.a) {
            float cw = Math.min(chatDefault.c() * vScale, Math.max(180.0f, this.F * 0.46f));
            float ch = Math.min(chatDefault.d() * vScale, Math.max(96.0f, this.G * 0.34f));
            chatDefault = new com.monmmo.client.z.l.a(chatDefault.a(), chatDefault.b(), cw, ch);
        }
        com.monmmo.client.z.l.a a6 = HudLayout.place("chat", chatDefault, this.F, this.G);
        object4 = chatLayout.a(a6.a(), a6.b(), a6.c(), chatLayout.d());
        this.E = (cd.c.a)object4;
        o o2 = this.j;
        com.monmmo.client.z.h.g g2 = o2.f();
        if (g2 != null) {
            object32 = g2;
            bl3 = false;
            j j2 = this.k;
            if (j2 == null) {
                j j3 = new j("chat box");
                this.k = j3;
                j2 = j3;
            }
            j j4 = j2;
            bl2 = j4.a(spriteBatch, orthographicCamera, a6.a(), a6.b(), a6.c(), a6.d(), (com.monmmo.client.z.h.g)object32);
        } else {
            bl2 = false;
        }
        boolean bl7 = bl2;
        boolean bl8 = bl4 = o2.f() != null && !bl7;
        if (bl4 != this.m) {
            this.m = bl4;
            this.h.a((bl4 ? this.o() : o2).a());
            this.a(l3, bl4 ? this.o() : o2);
        }
        o o3 = bl4 ? this.o() : o2;
        Color chatFill = new Color(0.082f, 0.098f, 0.180f, 0.90f);
        Color chatBorder = new Color(0.475f, 0.498f, 0.627f, 0.85f);
        l3.a(chatFill, chatBorder, a6.a(), a6.b(), a6.c(), a6.d(), 12.0f, 1.3f);
        Color color = this.h.g();
        object32 = this.h.h();
        bl3 = this.b();
        float f3 = cd.c.a.c(a6);
        this.v = (com.monmmo.client.z.l.a)(object2 = cd.c.a.a(a6, f2));
        this.a(l3, (com.monmmo.client.z.l.a)object2, bl3, color, (Color)object32);
        l3.a(new Color(0.475f, 0.498f, 0.627f, 0.25f), a6.a() + 6.0f, ((com.monmmo.client.z.l.a)object2).b(), RangesKt.coerceAtLeast((float)(a6.c() - 12.0f), (float)0.0f), 1.0f);
        this.a(l3, a6, color, (Color)object32, bl3);
        d d2 = this.a(list, n2, ((cd.c.a)object4).d(), f3, l3);
        this.K = RangesKt.coerceAtLeast((int)d2.b(), (int)1);
        this.B.clear();
        this.C.clear();
        int n3 = 1;
        for (Object item_ : d2.a()) {
            e e2 = (e)item_;
            float f4 = a6.e() - 8.0f - (float)n3 * f2;
            float f5 = a6.a() + 8.0f + e2.f();
            boolean bl9 = this.a(e2.a());
            string2 = this.a(l3, e2.b(), f3 - e2.f());
            object = this.a(e2.a(), bl3, color, bl9);
            if (bl9) {
                cm.a.a(l3, (Color)object, string2, f5, f4, 1.0f);
            } else {
                l3.a((Color)object, string2, f5, f4, 1.0f);
            }
            this.C.add(TuplesKt.to((Object)new com.monmmo.client.z.l.a(a6.a() + 8.0f, f4 - f2, f3, f2), (Object)e2.d()));
            if (e2.g()) {
                Pair linkPair;
                if (e2.e() != null) {
                    this.a(l3, e2.e(), a6.a() + 8.0f, f4, f2);
                }
                linkPair = this.a(l3, e2.a(), e2.c(), f5, f4, f2, f3 - e2.f());
                if (linkPair != null) {
                    this.B.add(linkPair);
                }
            }
            ++n3;
        }
        int n4 = RangesKt.coerceAtLeast((int)(n2 + 1 - d2.b()), (int)0);
        int n5 = RangesKt.coerceAtLeast((int)(list.size() - 1 - n2), (int)0);
        com.monmmo.client.z.l.a a7 = cd.c.a.a(a6, f2, ((cd.c.a)object4).d());
        if (n4 + n5 > 0) {
            l3.a(bl3 ? aa : new Color(0.165f, 0.188f, 0.290f, 0.65f), a7.a(), a7.b(), a7.c(), a7.d(), a7.c() / 2.0f);
            com.monmmo.client.z.l.a a8 = cd.c.a.a(a7, n4, this.K, n5);
            l3.a(new Color(0.741f, 0.604f, 1.000f, 0.85f), a8.a(), a8.b(), a8.c(), a8.d(), a8.c() / 2.0f);
            this.z = a7;
            this.A = a8;
        } else {
            this.z = null;
            this.A = null;
        }
        n3 = 1 + ((cd.c.a)object4).d();
        float f6 = a6.e() - 8.0f - (float)n3 * f2;
        com.monmmo.client.z.l.a a9 = cd.c.a.b(a6, f2, ((cd.c.a)object4).d());
        string2 = this.v();
        object = this.a(n4, n5);
        string = this.a(string2, this.c(this.c.c().size() - list.size()), (String)object);
        String string4 = this.a(l3, string, f3);
        this.a(l3, a9, string, string4, string2, (String)object);
        l3.a(this.a(this.c.f(), bl3, color), string4, a6.a() + 8.0f, f6, 1.0f);
        ++n3;
        if (this.e) {
            float f7 = a6.e() - 8.0f - (float)n3 * f2;
            float pillH = f2 + 6.0f;
            float pillY = f7 - f2 - 3.0f;
            l3.a(new Color(0.055f, 0.067f, 0.133f, 0.92f), new Color(0.741f, 0.604f, 1.000f, 0.90f), a6.a() + 6.0f, pillY, RangesKt.coerceAtLeast((float)(a6.c() - 12.0f), (float)20.0f), pillH, 8.0f, 1.2f);
            String string5 = this.c.b((Function1)(obj -> ((bo)obj).c())) + "> " + this.g;
            l3.a(color, this.b(l3, string5, f3 - 8.0f) + "_", a6.a() + 12.0f, f7, 1.0f);
        }
        this.u = a6;
        HudLayout.drawControls(l3, "chat");
        l3.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, Color color, Color color2, boolean bl2) {
        int n2;
        com.monmmo.client.z.l.a a3 = cd.c.a.b(a2);
        com.monmmo.client.z.l.a a4 = cd.c.a.a(a2);
        this.I = a3;
        this.J = a4;
        Pair pair = this.t();
        Color color3 = this.a(this.c.j(), bl2, color);
        boolean bl3 = pair != null && this.L != DragMode.d && a3.a(((Number)pair.getFirst()).floatValue(), ((Number)pair.getSecond()).floatValue());
        com.monmmo.client.z.s.a(color2, l2, this, color3, this.o, a3, bl3 || this.L == DragMode.c);
        for (n2 = 0; n2 < 2; ++n2) {
            for (int i2 = 0; i2 < 3; ++i2) {
                l2.b(this.o, a3.a() + 2.0f + (float)n2 * 3.0f, a3.b() + 2.0f + (float)i2 * 3.0f, 2.0f, 2.0f);
            }
        }
        n2 = pair != null && this.L != DragMode.c && a4.a(((Number)pair.getFirst()).floatValue(), ((Number)pair.getSecond()).floatValue()) ? 1 : 0;
        com.monmmo.client.z.s.a(color2, l2, this, color3, this.p, a4, n2 != 0 || this.L == DragMode.d);
        float f2 = 8.0f;
        l2.b(this.p, a4.a() + 2.0f, a4.e() - 2.0f - 2.0f, f2, 2.0f);
        l2.b(this.p, a4.f() - 2.0f - 2.0f, a4.b() + 2.0f, 2.0f, f2);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, boolean bl2, Color color, Color color2) {
        List list;
        this.w = list = this.c.i();
        Iterator iterator = ((Iterable)list).iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            int n3 = n2++;
            com.monmmo.client.ab.bs bs2 = (com.monmmo.client.ab.bs)((Object)iterator.next());
            com.monmmo.client.z.l.a a3 = cd.c.a.a(a2, list.size(), n3);
            boolean bl3 = bs2 == this.c.j();
            if (bl3) {
                l2.a(new Color(0.243f, 0.192f, 0.408f, 0.90f), new Color(0.741f, 0.604f, 1.000f, 0.85f), a3.a() + 2.0f, a3.b() + 2.0f, RangesKt.coerceAtLeast((float)(a3.c() - 4.0f), (float)8.0f), RangesKt.coerceAtLeast((float)(a3.d() - 4.0f), (float)8.0f), 7.0f, 1.1f);
            }
            cd.d d2 = cd.a.a(bs2.b(), a3.c() - 8.0f, 1.0f, 0.55f, (arg_0, arg_1) -> com.monmmo.client.z.s.c(l2, (String)arg_0, ((Number)arg_1).floatValue()));
            l2.c(bl3 ? color : color2, d2.a(), a3.a() + a3.c() / 2.0f, a3.e() - 2.0f, d2.b());
            if (!bl3) continue;
            l2.a(new Color(0.741f, 0.604f, 1.000f, 1.0f), a3.a() + 6.0f, a3.b() + 1.0f, RangesKt.coerceAtLeast((float)(a3.c() - 12.0f), (float)4.0f), 2.0f, 1.0f);
        }
    }

    private final void a(l l2, nq nq2, float f2, float f3, float f4) {
        com.monmmo.client.z.r.a(com.monmmo.client.z.r.a, l2, nq2, f2, f3, f4, 1.0f, null, 64, null);
    }

    private final Pair a(l l2, bm.b b2, String string, float f2, float f3, float f4, float f5) {
        float f6;
        String string2 = b2.b();
        CharSequence charSequence = string2;
        if (charSequence == null || charSequence.length() == 0 || b2.a() == -1) {
            return null;
        }
        if (StringsKt.equals((String)string2, (String)this.c.e(), (boolean)true)) {
            return null;
        }
        float f7 = f2 + l2.a(string, 1.0f);
        if (f7 + (f6 = l2.a(string2, 1.0f)) > f2 + f5) {
            return null;
        }
        return TuplesKt.to((Object)new com.monmmo.client.z.l.a(f7, f3 - f4, f6, f4), (Object)string2);
    }

    private final String a(String string, String string2, String string3) {
        return string + "   " + string2 + (String)(((CharSequence)string3).length() == 0 ? "" : "  " + string3);
    }

    private final String v() {
        Object object;
        String string;
        block8: {
            block7: {
                String string2;
                bo bo2 = this.c.f();
                if (bo2.e()) {
                    string2 = this.c.m();
                    if (string2 == null) {
                        string2 = "?";
                    }
                } else {
                    string2 = null;
                }
                String string3 = string2;
                string = this.c.b((Function1)(obj -> ((bo)obj).b()));
                object = string3;
                if (object == null) break block7;
                String string4 = (String)object;
                String string5 = string;
                boolean bl2 = false;
                String string6 = " -> " + string4;
                string = string5;
                object = string6;
                if (string6 != null) break block8;
            }
            object = "";
        }
        return "Tab: " + string + (String)object;
    }

    private final String c(int n2) {
        return "View: " + this.c.j().a() + (String)(n2 > 0 ? " (" + n2 + " hidden)" : "");
    }

    private final String a(int n2, int n3) {
        return n3 > 0 ? "^" + n2 + " v" + n3 + "  End: newest" : (n2 > 0 ? "^" + n2 + " older" : "");
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, String string, String string2, String string3, String string4) {
        com.monmmo.client.z.l.a a3;
        float f2 = l2.a(string2, 1.0f);
        this.x = cd.c.a.a(a2, 0.0f, l2.a(string3, 1.0f), f2);
        if (!StringsKt.endsWith$default((String)string4, (String)"End: newest", (boolean)false, (int)2, null)) {
            a3 = null;
        } else {
            int n2 = string.length() - 11;
            a3 = cd.c.a.a(a2, l2.a(StringsKt.take((String)string, (int)n2), 1.0f), l2.a(string, 1.0f), f2);
        }
        this.y = a3;
    }

    private final Color a(com.monmmo.client.ab.bs bs2, boolean bl2, Color color) {
        bo bo2 = bs2.c();
        if (bo2 != null) {
            Color color2 = this.a(bo2, bl2, color);
            if (color2 != null) {
                return color2;
            }
        }
        return bl2 ? W : X;
    }

    public final Color a(bm.b b2, boolean bl2, Color color, boolean bl3) {
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        return bl3 ? cm.a.a(bl2) : (b2.a() == -1 ? (bl2 ? Y : Z) : (b2.h() ? (bl2 ? ai : aj) : this.a(b2.i(), bl2, color)));
    }

    public final boolean a(bm.b b2) {
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        return b2.k() != null;
    }

    private final Color a(bo bo2, boolean bl2, Color color) {
        if (bo2 != null) {
            Pair pair = (Pair)ah.get((Object)bo2);
            if (pair != null) {
                return bl2 ? (Color)pair.getFirst() : (Color)pair.getSecond();
            }
        }
        return color;
    }

    private final String a(l l2, String string, float f2) {
        return l2.a(string, f2, 1.0f);
    }

    private final String b(l l2, String string, float f2) {
        int n2;
        if (l2.a(string, 1.0f) <= f2) {
            return string;
        }
        String string2 = "..";
        for (n2 = 0; n2 < string.length() - 1 && l2.a(string2 + StringsKt.drop((String)string, (int)n2), 1.0f) > f2; ++n2) {
        }
        return string2 + StringsKt.drop((String)string, (int)n2);
    }

    public final void k() {
        l l2 = this.n;
        if (l2 != null) {
            l2.a();
        }
        this.n = null;
        j j2 = this.k;
        if (j2 != null) {
            j2.f();
        }
        this.k = null;
    }

    private static final o E(s s2) {
        return com.monmmo.client.z.h.n.c.a(s2.b);
    }

    private static final float a(l l2, String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return l2.a(string, 1.0f);
    }

    private static final float b(l l2, String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return l2.a(string, 1.0f);
    }

    private static final Color a(Color color, l l2, s s2, Color color2, Color color3, com.monmmo.client.z.l.a a2, boolean bl2) {
        if (!bl2) {
            Color color4 = color3.set(color.r, color.g, color.b, 0.55f);
            Intrinsics.checkNotNullExpressionValue((Object)color4, (String)"");
            return color4;
        }
        Color color5 = s2.q.set(color2.r, color2.g, color2.b, 0.3f);
        Intrinsics.checkNotNullExpressionValue((Object)color5, (String)"");
        l2.b(color5, a2.a(), a2.b(), a2.c(), a2.d());
        Color color6 = color3.set(color2.r, color2.g, color2.b, 1.0f);
        Intrinsics.checkNotNullExpressionValue((Object)color6, (String)"");
        return color6;
    }

    private static final float c(l l2, String string, float f2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return l2.a(string, f2);
    }

    static {
        Object[] objectArray = new Integer[]{48, 76, 66, 160};
        U = SetsKt.setOf((Object[])objectArray);
        objectArray = new Integer[]{66, 160};
        V = SetsKt.setOf((Object[])objectArray);
        W = new Color(0.58f, 0.42f, 0.03f, 1.0f);
        X = new Color(0.98f, 0.84f, 0.42f, 1.0f);
        Y = new Color(0.42f, 0.45f, 0.5f, 1.0f);
        Z = new Color(0.62f, 0.66f, 0.72f, 1.0f);
        aa = new Color(0.16f, 0.2f, 0.28f, 0.22f);
        ab = new Color(0.88f, 0.9f, 0.94f, 0.2f);
        objectArray = new String[]{"/w", "/whisper", "/msg", "/tell"};
        ac = SetsKt.setOf((Object[])objectArray);
        objectArray = new String[]{"/r", "/reply"};
        ad = SetsKt.setOf((Object[])objectArray);
        objectArray = new String[]{"/admin gui", "/admin panel", "/admin menu", "/admin console"};
        ae = SetsKt.setOf((Object[])objectArray);
        objectArray = new Pair[]{TuplesKt.to((Object)"/player", (Object)"player"), TuplesKt.to((Object)"/beta", (Object)"beta"), TuplesKt.to((Object)"/artist", (Object)"artist"), TuplesKt.to((Object)"/cm", (Object)"cm"), TuplesKt.to((Object)"/global", (Object)"global"), TuplesKt.to((Object)"/gm", (Object)"gm"), TuplesKt.to((Object)"/admin", (Object)"admin")};
        af = MapsKt.linkedMapOf((Pair[])objectArray);
        ag = new Regex("\\s+");
        objectArray = new Pair[]{TuplesKt.to((Object)((Object)bo.b), (Object)TuplesKt.to((Object)new Color(0.16f, 0.2f, 0.28f, 1.0f), (Object)new Color(0.88f, 0.9f, 0.94f, 1.0f))), TuplesKt.to((Object)((Object)bo.c), (Object)TuplesKt.to((Object)new Color(0.6f, 0.3f, 0.02f, 1.0f), (Object)new Color(1.0f, 0.72f, 0.36f, 1.0f))), TuplesKt.to((Object)((Object)bo.d), (Object)TuplesKt.to((Object)new Color(0.08f, 0.42f, 0.18f, 1.0f), (Object)new Color(0.5f, 0.9f, 0.56f, 1.0f))), TuplesKt.to((Object)((Object)bo.e), (Object)TuplesKt.to((Object)new Color(0.1f, 0.24f, 0.58f, 1.0f), (Object)new Color(0.56f, 0.72f, 1.0f, 1.0f))), TuplesKt.to((Object)((Object)bo.f), (Object)TuplesKt.to((Object)new Color(0.05f, 0.38f, 0.44f, 1.0f), (Object)new Color(0.46f, 0.86f, 0.92f, 1.0f))), TuplesKt.to((Object)((Object)bo.g), (Object)TuplesKt.to((Object)new Color(0.34f, 0.4f, 0.02f, 1.0f), (Object)new Color(0.84f, 0.92f, 0.4f, 1.0f))), TuplesKt.to((Object)((Object)bo.h), (Object)TuplesKt.to((Object)new Color(0.62f, 0.12f, 0.36f, 1.0f), (Object)new Color(1.0f, 0.6f, 0.78f, 1.0f))), TuplesKt.to((Object)((Object)bo.i), (Object)TuplesKt.to((Object)new Color(0.46f, 0.16f, 0.54f, 1.0f), (Object)new Color(0.86f, 0.62f, 0.96f, 1.0f)))};
        ah = MapsKt.mapOf((Pair[])objectArray);
        ai = new Color(0.52f, 0.16f, 0.16f, 1.0f);
        aj = new Color(0.98f, 0.62f, 0.56f, 1.0f);
    }

    public static interface a {
        public boolean a(bo var1, String var2, String var3);

        public boolean b();

        default public boolean a() {
            return false;
        }

        public boolean c();

        default public boolean d() {
            return false;
        }

        default public boolean a(String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            return false;
        }

        default public boolean e() {
            return false;
        }

        default public void a(com.monmmo.client.ab.bs bs2) {
            Intrinsics.checkNotNullParameter((Object)((Object)bs2), (String)"");
        }

        default public void a(cd.c.a a2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        }
    }

    public static final class b {
        private b() {
        }

        public final Set a() {
            return U;
        }

        public final Set b() {
            return V;
        }

        public final boolean a(int n2, boolean bl2, boolean bl3) {
            if (!this.a().contains(n2)) {
                return false;
            }
            if (!bl2) {
                return false;
            }
            return !bl3 || !this.b().contains(n2);
        }

        public final boolean a(Color color) {
            Intrinsics.checkNotNullParameter((Object)color, (String)"");
            return color.r >= 1.0f && color.g >= 1.0f && color.b >= 1.0f && color.a >= 1.0f;
        }

        public final Color a(Integer n2) {
            return com.monmmo.client.z.r.a.a(n2);
        }

        public final Color a(bn bn2) {
            return com.monmmo.client.z.r.a.b(bn2);
        }

        public final boolean a(String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            return StringsKt.startsWith$default((String)string, (String)"/", (boolean)false, (int)2, null) && !StringsKt.startsWith((String)string, (String)"/w ", (boolean)true) && !StringsKt.startsWith((String)string, (String)"/r ", (boolean)true);
        }

        public final String b(String string) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            String string2 = ((Object)StringsKt.trim((CharSequence)string)).toString().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"");
            CharSequence charSequence = string2;
            Regex regex = ag;
            String string3 = " ";
            return regex.replace(charSequence, string3);
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static enum DragMode {
        a,
        b,
        c,
        d;

        private static final /* synthetic */ EnumEntries f = EnumEntriesKt.enumEntries((Enum[])values());
    }

    private static final class d {
        private final List a;
        private final int b;

        public d(List list, int n2) {
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            this.a = list;
            this.b = n2;
        }

        public final List a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    private static final class e {
        private final bm.b a;
        private final String b;
        private final String c;
        private final String d;
        private final nq e;
        private final float f;
        private final boolean g;

        public e(bm.b b2, String string, String string2, String string3, nq nq2, float f2, boolean bl2) {
            Intrinsics.checkNotNullParameter((Object)b2, (String)"");
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"");
            Intrinsics.checkNotNullParameter((Object)string3, (String)"");
            this.a = b2;
            this.b = string;
            this.c = string2;
            this.d = string3;
            this.e = nq2;
            this.f = f2;
            this.g = bl2;
        }

        public final bm.b a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final String c() {
            return this.c;
        }

        public final String d() {
            return this.d;
        }

        public final nq e() {
            return this.e;
        }

        public final float f() {
            return this.f;
        }

        public final boolean g() {
            return this.g;
        }
    }
}

