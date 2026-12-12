/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.InputAdapter
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  com.badlogic.gdx.math.Vector3
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.InputAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.math.Vector3;
import com.monmmo.client.aa.b;
import com.monmmo.client.aa.c;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class dd {
    public static final a a = new a(null);
    private final bs b;
    private final c c;
    private final m d;
    private final Function1 e;
    private final Function0 f;
    private boolean g;
    private l h;
    private OrthographicCamera i;
    private final ArrayList j;
    private Object k;
    private final InputAdapter l;
    private static final Object m = new Object();

    public dd(bs bs2, c c2, m m2, Function1 function1, Function0 function0) {
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        this.b = bs2;
        this.c = c2;
        this.d = m2;
        this.e = function1;
        this.f = function0;
        this.j = new ArrayList();
        this.l = new InputAdapter(){

            public boolean keyDown(int n2) {
                if (!dd.this.b()) {
                    return false;
                }
                switch (n2) {
                    case 52: 
                    case 67: 
                    case 111: {
                        if (dd.this.a().p()) break;
                        dd.this.d();
                        break;
                    }
                    case 19: 
                    case 51: {
                        dd.this.a().a(-1);
                        break;
                    }
                    case 20: 
                    case 47: {
                        dd.this.a().a(1);
                        break;
                    }
                    case 21: 
                    case 22: 
                    case 29: 
                    case 32: 
                    case 61: {
                        dd.this.g();
                        break;
                    }
                    case 54: 
                    case 62: 
                    case 66: {
                        if (dd.this.a().e() != com.monmmo.client.aa.c$a.a) break;
                        String string = com.monmmo.client.aa.c.c(dd.this.a(), null, 1, null);
                        if (string != null) {
                            dd.this.e.invoke((Object)string);
                        }
                        break;
                    }
                }
                return true;
            }

            public boolean keyUp(int n2) {
                return dd.this.b();
            }

            public boolean keyTyped(char c2) {
                return dd.this.b();
            }

            public boolean touchDown(int n2, int n3, int n4, int n5) {
                if (!dd.this.b()) {
                    return false;
                }
                Pair pair = dd.this.a(n2, n3);
                if (pair != null) {
                    float f2 = ((Number)pair.component1()).floatValue();
                    float f3 = ((Number)pair.component2()).floatValue();
                    dd.this.k = dd.this.b(f2, f3);
                } else {
                    dd.this.k = null;
                }
                return true;
            }

            public boolean touchUp(int n2, int n3, int n4, int n5) {
                if (!dd.this.b()) {
                    return false;
                }
                Pair pair = dd.this.a(n2, n3);
                if (pair == null) {
                    return true;
                }
                if (dd.this.k != null && Intrinsics.areEqual((Object)dd.this.b(((Number)pair.getFirst()).floatValue(), ((Number)pair.getSecond()).floatValue()), (Object)dd.this.k)) {
                    dd.this.a(((Number)pair.getFirst()).floatValue(), ((Number)pair.getSecond()).floatValue());
                }
                dd.this.k = null;
                return true;
            }

            public boolean touchDragged(int n2, int n3, int n4) {
                return dd.this.b();
            }

            public boolean scrolled(float f2, float f3) {
                return dd.this.b();
            }
        };
    }

    public /* synthetic */ dd(bs bs2, c c2, m m2, Function1 function1, Function0 function0, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        this(bs2, c2, m2, function1, (n2 & 0x10) != 0 ? (Function0)() -> Long.valueOf(System.currentTimeMillis()) : function0);
    }

    public final c a() {
        return this.c;
    }

    public final boolean b() {
        return this.g;
    }

    public final void c() {
        this.g = true;
        this.c.a(com.monmmo.client.aa.c$a.a);
        this.e.invoke((Object)com.monmmo.client.aa.c.a(this.c, null, 1, null));
    }

    public final void d() {
        this.g = false;
        this.c.p();
    }

    public final InputAdapter e() {
        return this.l;
    }

    private final Pair a(int n2, int n3) {
        OrthographicCamera orthographicCamera = this.i;
        if (orthographicCamera == null) {
            return null;
        }
        OrthographicCamera orthographicCamera2 = orthographicCamera;
        Vector3 vector3 = orthographicCamera2.unproject(new Vector3((float)n2, (float)n3, 0.0f));
        return TuplesKt.to((Object)Float.valueOf(vector3.x), (Object)Float.valueOf(vector3.y));
    }

    private final Object b(float f2, float f3) {
        Object object;
        Object v0;
        block3: {
            if (this.j.isEmpty()) {
                return null;
            }
            List list = this.j;
            boolean bl2 = false;
            ListIterator listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                Object e2 = listIterator.previous();
                Pair pair = (Pair)e2;
                boolean bl3 = false;
                if (!((com.monmmo.client.z.l.a)pair.getFirst()).a(f2, f3)) continue;
                v0 = e2;
                break block3;
            }
            v0 = null;
        }
        Pair pairMatch = (Pair)v0;
        if (pairMatch == null || (object = pairMatch.getSecond()) == null) {
            object = m;
        }
        return object;
    }

    public final boolean a(float f2, float f3) {
        block4: {
            Object object;
            block7: {
                block6: {
                    block5: {
                        block3: {
                            if (!this.g) {
                                return false;
                            }
                            object = this.b(f2, f3);
                            if (object == null) {
                                return false;
                            }
                            if (!Intrinsics.areEqual((Object)object, (Object)m) && object != b_.d) break block3;
                            this.d();
                            break block4;
                        }
                        if (object != b_.a) break block5;
                        if (this.c.e() == com.monmmo.client.aa.c$a.a) break block4;
                        this.g();
                        break block4;
                    }
                    if (object != b_.b) break block6;
                    if (this.c.e() == com.monmmo.client.aa.c$a.b) break block4;
                    this.g();
                    break block4;
                }
                if (object != b_.c) break block7;
                if (this.c.e() != com.monmmo.client.aa.c$a.a) break block4;
                String string = com.monmmo.client.aa.c.c(this.c, null, 1, null);
                if (string != null) {
                    String string2 = string;
                    boolean bl2 = false;
                    ((Boolean)this.e.invoke((Object)string2)).booleanValue();
                }
                break block4;
            }
            if (!(object instanceof Integer) || Intrinsics.areEqual((Object)object, (Object)this.c.f())) break block4;
            this.c.a(((Number)object).intValue() - this.c.f());
        }
        return true;
    }

    private final void g() {
        this.c.p();
        this.c.a(this.c.e() == com.monmmo.client.aa.c$a.a ? com.monmmo.client.aa.c$a.b : com.monmmo.client.aa.c$a.a);
        if (this.c.e() == com.monmmo.client.aa.c$a.b) {
            this.e.invoke((Object)com.monmmo.client.aa.c.b(this.c, null, 1, null));
        }
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera) {
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        if (!this.g) {
            return;
        }
        l l2 = this.h;
        if (l2 == null) {
            l l3;
            l l4 = l3 = new l(bitmapFont);
            boolean bl2 = false;
            this.h = l4;
            l2 = l3;
        }
        l l5 = l2;
        this.i = orthographicCamera;
        this.a(l5, new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight));
        l5.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    public final void a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = RangesKt.coerceAtLeast((float)Math.min(420.0f, a2.c() - 16.0f), (float)1.0f);
        float f3 = RangesKt.coerceAtLeast((float)Math.min(330.0f, a2.d() - 16.0f), (float)1.0f);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a((int)(a2.a() + (a2.c() - f2) / 2.0f), (int)(a2.b() + (a2.d() - f3) / 2.0f), f2, f3);
        this.j.clear();
        ((Collection)this.j).add(TuplesKt.to((Object)new com.monmmo.client.z.l.a(a3.a() - 2.0f, a3.b() - 2.0f, a3.c() + 4.0f, a3.d() + 4.0f), (Object)((Object)b_.e)));
        float f4 = a3.e() - 52.0f;
        ((Collection)this.j).add(TuplesKt.to((Object)new com.monmmo.client.z.l.a(a3.a() + 10.0f, f4, 90.0f, 18.0f), (Object)((Object)b_.a)));
        ((Collection)this.j).add(TuplesKt.to((Object)new com.monmmo.client.z.l.a(a3.a() + 104.0f, f4, 90.0f, 18.0f), (Object)((Object)b_.b)));
        ((Collection)this.j).add(TuplesKt.to((Object)new com.monmmo.client.z.l.a(a3.f() - 28.0f, f4, 18.0f, 18.0f), (Object)((Object)b_.d)));
        if (this.c.e() != com.monmmo.client.aa.c$a.a) {
            return;
        }
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a() + 10.0f, a3.b() + 40.0f, a3.c() - 20.0f, f4 - 6.0f - (a3.b() + 40.0f));
        float f5 = (int)(a4.c() * 0.58f);
        Iterable iterable = (Iterable)CollectionsKt.getIndices((Collection)this.c.c());
        boolean bl2 = false;
        Iterator iterator = iterable.iterator();
        while (iterator.hasNext()) {
            int n2;
            int n3 = n2 = ((IntIterator)iterator).nextInt();
            boolean bl3 = false;
            ((Collection)this.j).add(TuplesKt.to((Object)new com.monmmo.client.z.l.a(a4.a(), a4.e() - (float)(n3 + 1) * 33.0f, f5, 30.0f), (Object)n3));
        }
        ((Collection)this.j).add(TuplesKt.to((Object)new com.monmmo.client.z.l.a(a4.a() + f5 + 10.0f, a4.e() - 54.0f, a4.c() - f5 - 10.0f, 50.0f), (Object)((Object)b_.c)));
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f2 = RangesKt.coerceAtLeast((float)Math.min(420.0f, a2.c() - 16.0f), (float)1.0f);
        float f3 = RangesKt.coerceAtLeast((float)Math.min(330.0f, a2.d() - 16.0f), (float)1.0f);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a((int)(a2.a() + (a2.c() - f2) / 2.0f), (int)(a2.b() + (a2.d() - f3) / 2.0f), f2, f3);
        this.a(a2);
        l2.b(new Color(0.035f, 0.043f, 0.086f, 0.52f), a2.a(), a2.b(), a2.c(), a2.d());
        Color panelFill = new Color(0.075f, 0.090f, 0.165f, 0.96f);
        Color panelBorder = new Color(0.475f, 0.498f, 0.627f, 0.92f);
        l2.a(panelFill, panelBorder, a3.a(), a3.b(), a3.c(), a3.d(), 12.0f, 1.3f);
        l2.a(this.b.i(), a3.a() + 8.0f, a3.e() - 3.5f, Math.max(a3.c() - 16.0f, 2.0f), 2.5f, 1.25f);
        l2.a(this.b.i(), "WONDER TRADE", a3.a() + 10.0f, a3.e() - 10.0f, 1.5f);
        String string = this.c.l() ? "Pool " + this.c.b() : "...";
        l2.a(this.b.h(), string, a3.f() - 10.0f - l2.a(string, 1.0f), a3.e() - 14.0f, 1.0f);
        float f4 = a3.e() - 52.0f;
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a() + 10.0f, f4, 90.0f, 18.0f);
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a3.a() + 104.0f, f4, 90.0f, 18.0f);
        this.a(l2, a4, "TRADE", this.c.e() == com.monmmo.client.aa.c$a.a);
        this.a(l2, a5, "HISTORY", this.c.e() == com.monmmo.client.aa.c$a.b);
        this.a(l2, new com.monmmo.client.z.l.a(a3.f() - 28.0f, f4, 18.0f, 18.0f), "X", false);
        com.monmmo.client.z.l.a a6 = new com.monmmo.client.z.l.a(a3.a() + 10.0f, a3.b() + 40.0f, a3.c() - 20.0f, f4 - 6.0f - (a3.b() + 40.0f));
        if (this.c.e() == com.monmmo.client.aa.c$a.a) {
            this.b(l2, a6);
        } else {
            this.d(l2, a6);
        }
        String string2 = this.c.h();
        if (string2 != null) {
            String string3 = string2;
            boolean bl2 = false;
            l2.a(this.c.i() ? this.b.j() : this.b.g(), l2.a(string3, a3.c() - 20.0f, 1.0f), a3.a() + 10.0f, a3.b() + 34.0f, 1.0f);
        }
        l2.a(this.b.h(), "Z/tap trade   <> tabs   X close", a3.a() + 10.0f, a3.b() + 14.0f, 1.0f);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, String string, boolean bl2) {
        Color fill = bl2 ? new Color(0.243f, 0.192f, 0.408f, 0.97f) : new Color(0.115f, 0.135f, 0.240f, 0.95f);
        Color border = bl2 ? this.b.i() : new Color(0.475f, 0.498f, 0.627f, 0.88f);
        l2.a(fill, border, a2.a(), a2.b(), a2.c(), a2.d(), 6.0f, bl2 ? 1.2f : 1.0f);
        if (bl2) {
            l2.a(this.b.i(), a2.a() + 4.0f, a2.b() + 1.0f, Math.max(a2.c() - 8.0f, 1.0f), 2.0f, 1.0f);
        }
        l2.a(bl2 ? this.b.g() : this.b.h(), string, a2.a() + (a2.c() - l2.a(string, 1.0f)) / 2.0f, a2.e() - 4.0f, 1.0f);
    }

    /*
     * Unable to fully structure code
     */
    private final void b(l l2, com.monmmo.client.z.l.a a2) {
        float rowW = (int)(a2.c() * 0.58f);
        float rowH = 30.0f;
        if (!this.c.l()) {
            l2.a(this.b.h(), "Asking the trade centre...", a2.a(), a2.e() - 6.0f, 1.0f);
        }
        List entries = this.c.c();
        int idx = 0;
        for (Object itemObj : entries) {
            if (idx < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            com.monmmo.client.aa.b$d entry = (com.monmmo.client.aa.b$d)itemObj;
            int n = idx++;
            com.monmmo.client.z.l.a rowRect = new com.monmmo.client.z.l.a(a2.a(), a2.e() - (float)(n + 1) * (rowH + 3.0f), rowW, rowH);
            boolean selected = n == this.c.f();
            boolean onCd = entry.f() != null;
            l2.a(selected ? new Color(0.243f, 0.192f, 0.408f, 0.95f) : new Color(0.105f, 0.125f, 0.220f, 0.94f), rowRect.a(), rowRect.b(), rowRect.c(), rowRect.d(), 7.0f);
            if (selected) {
                l2.a(this.b.i(), rowRect.a() + 2.0f, rowRect.b() + 4.0f, 3.0f, Math.max(rowRect.d() - 8.0f, 4.0f), 1.5f);
            }
            m mRef = this.d;
            l2.b((com.badlogic.gdx.graphics.Texture)(mRef != null ? mRef.a(entry.b(), entry.d()) : null), rowRect.a() + 5.0f, rowRect.b() + 1.0f, 28.0f, 28.0f);
            Color nameCol = onCd ? this.b.h() : this.b.g();
            l2.a(nameCol, l2.a(this.c.a(entry), rowRect.c() - 90.0f, 1.0f), rowRect.a() + 38.0f, rowRect.e() - 8.0f, 1.0f);
            if (entry.d()) {
                l2.a(this.b.i(), "*", rowRect.a() + 30.0f, rowRect.e() - 4.0f, 1.0f);
            }
            String reqStr = entry.f();
            if (reqStr == null) continue;
            String badge = com.monmmo.client.aa.b.a.g(reqStr);
            float badgeW = l2.a(badge, 1.0f) + 8.0f;
            l2.a(this.b.c(), rowRect.f() - badgeW - 4.0f, rowRect.b() + 7.0f, badgeW, 16.0f, 5.0f);
            l2.a(this.b.j(), badge, rowRect.f() - badgeW, rowRect.e() - 9.0f, 1.0f);
        }
        float rightX = a2.a() + rowW + 10.0f;
        float rightW = a2.c() - rowW - 10.0f;
        long cd = this.c.n();
        boolean tradeReady = this.c.a() && cd == 0L && !this.c.m()
            && (this.c.o() == null || this.c.o().f() == null)
            && !((Collection)this.c.c()).isEmpty();
        com.monmmo.client.z.l.a btnRect = new com.monmmo.client.z.l.a(rightX, a2.e() - 54.0f, rightW, 50.0f);
        l2.a(tradeReady ? (this.c.g() ? this.b.j() : this.b.i()) : new Color(0.115f, 0.135f, 0.240f, 0.95f), new Color(0.475f, 0.498f, 0.627f, 0.90f), btnRect.a(), btnRect.b(), btnRect.c(), btnRect.d(), 8.0f, 1.25f);
        String btnTxt = !this.c.a() ? "CLOSED" : (this.c.m() ? "..." : (cd > 0L ? dd.a.a(cd) : (this.c.g() ? "SURE?" : "TRADE!")));
        l2.a(tradeReady ? new Color(0.06f, 0.07f, 0.14f, 1.0f) : this.b.h(), btnTxt, btnRect.a() + (btnRect.c() - l2.a(btnTxt, 1.5f)) / 2.0f, btnRect.e() - 16.0f, 1.5f);
        String subTxt = cd > 0L ? "Next trade in" : "Random Pokemon back";
        l2.a(this.b.h(), l2.a(subTxt, rightW, 1.0f), rightX, btnRect.b() - 8.0f, 1.0f);
        this.c(l2, new com.monmmo.client.z.l.a(rightX, a2.b(), rightW, btnRect.b() - 24.0f - a2.b()));
    }

    private final void c(l l2, com.monmmo.client.z.l.a a2) {
        com.monmmo.client.aa.b$e e2 = this.c.j();
        if (e2 == null) {
            dd dd2 = this;
            boolean bl2 = false;
            dd2.a(l2, a2.a() + a2.c() / 2.0f, a2.b() + a2.d() / 2.0f + 6.0f, 0.0f, true);
            return;
        }
        com.monmmo.client.aa.b$e e3 = e2;
        float f2 = (float)(((Number)this.f.invoke()).longValue() - this.c.k()) / 1000.0f;
        float f3 = a2.a() + a2.c() / 2.0f;
        float f4 = a2.b() + a2.d() / 2.0f + 6.0f;
        if (f2 < 1.6f) {
            float f5 = f2 < 0.9f ? (float)Math.sin(f2 * 22.0f) * 3.0f : 0.0f;
            this.a(l2, f3 + f5, f4, f2 >= 0.9f ? (f2 - 0.9f) / 0.70000005f * 10.0f : 0.0f, f2 < 0.9f);
        } else {
            Object object;
            String string;
            m m2 = this.d;
            l2.b((com.badlogic.gdx.graphics.Texture)(m2 != null ? m2.a(e3.a(), e3.c()) : null), f3 - 28.0f, f4 - 24.0f, 56.0f, 56.0f);
            if (e3.c()) {
                l2.a(this.b.i(), "SHINY!", f3 - l2.a("SHINY!", 1.0f) / 2.0f, f4 + 40.0f, 1.0f);
            }
            if ((string = e3.d()) == null) {
                string = (String)this.c.r().invoke((Object)e3.a());
            }
            String string2 = string + " Lv" + e3.b();
            l2.a(this.b.g(), l2.a(string2, a2.c(), 1.0f), f3 - Math.min(l2.a(string2, 1.0f), a2.c()) / 2.0f, f4 - 28.0f, 1.0f);
            if (e3.f()) {
                String string3 = e3.g();
                if (string3 == null) {
                    string3 = "a trainer";
                }
                object = "from " + string3;
            } else {
                object = "from the Wonder pool";
            }
            String string4 = (String)object;
            l2.a(this.b.h(), l2.a(string4, a2.c(), 1.0f), f3 - Math.min(l2.a(string4, 1.0f), a2.c()) / 2.0f, f4 - 42.0f, 1.0f);
        }
    }

    private final void a(l l2, float f2, float f3, float f4, boolean bl2) {
        float f5 = 7.0f;
        String[] pattern = new String[]{"..####..", ".#RRRR#.", "#RRRRRR#", "##BWWB##", "#WWWWWW#", "#WWWWWW#", ".#WWWW#.", "..####.."};
        Color color = new Color(0.86f, 0.22f, 0.22f, 1.0f);
        Color color3 = new Color(0.05f, 0.05f, 0.07f, 1.0f);
        int n2 = 0;
        for (String color5 : pattern) {
            int n3 = n2++;
            int n4 = n3;
            boolean bl4 = false;
            float f6 = n4 < 4 ? f4 : -f4;
            CharSequence charSequence = (CharSequence)color5;
            boolean bl5 = false;
            int n5 = 0;
            for (int i2 = 0; i2 < charSequence.length(); ++i2) {
                char c2 = charSequence.charAt(i2);
                int n6 = n5++;
                char c3 = c2;
                int n7 = n6;
                boolean bl6 = false;
                Color color7 = null;
                switch (c3) {
                    case '#':
                    case 'B':
                        color7 = color3;
                        break;
                    case 'R':
                        color7 = color;
                        break;
                    case 'W':
                        color7 = Color.WHITE;
                        break;
                    default:
                        color7 = null;
                        break;
                }
                if (color7 == null) continue;
                Color color8 = color7;
                l2.b(color8, f2 - (float)4 * f5 + (float)n7 * f5, f3 + (float)4 * f5 - (float)(n4 + 1) * f5 + f6, f5, f5);
            }
        }
        if (bl2) {
            l2.a(this.b.i(), "?", f2 - l2.a("?", 1.5f) / 2.0f, f3 + (float)4 * f5 + 24.0f, 1.5f);
        }
    }

    private final void d(l l2, com.monmmo.client.z.l.a a2) {
        if (this.c.d().isEmpty()) {
            l2.a(this.b.h(), this.c.m() ? "Loading..." : "No Wonder Trades yet.", a2.a(), a2.e() - 6.0f, 1.0f);
            return;
        }
        float f2 = 18.0f;
        int n2 = RangesKt.coerceAtLeast((int)((int)(a2.d() / (f2 + 2.0f))), (int)1);
        Iterable iterable = CollectionsKt.take((Iterable)this.c.d(), (int)n2);
        boolean bl2 = false;
        int n3 = 0;
        for (Object t2 : iterable) {
            int n4;
            if ((n4 = n3++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            com.monmmo.client.aa.b$b b2 = (com.monmmo.client.aa.b$b)t2;
            int n5 = n4;
            boolean bl3 = false;
            com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a(), a2.e() - (float)(n5 + 1) * (f2 + 2.0f), a2.c(), f2);
            l2.a(n5 % 2 == 0 ? new Color(0.105f, 0.125f, 0.220f, 0.94f) : new Color(0.085f, 0.102f, 0.185f, 0.94f), a3.a(), a3.b(), a3.c(), a3.d(), 6.0f);
            String string = this.c.r().invoke((Object)b2.b()) + (b2.c() ? "*" : "");
            String string2 = this.c.r().invoke((Object)b2.d()) + (b2.e() ? "*" : "");
            String string3 = b2.f() ? "trainer" : "pool";
            l2.a(this.b.h(), a.b(b2.a()), a3.a() + 4.0f, a3.e() - 3.0f, 1.0f);
            l2.a(this.b.g(), l2.a(string + " -> " + string2, a3.c() - 150.0f, 1.0f), a3.a() + 70.0f, a3.e() - 3.0f, 1.0f);
            l2.a(b2.e() ? this.b.i() : this.b.h(), string3, a3.f() - 4.0f - l2.a(string3, 1.0f), a3.e() - 3.0f, 1.0f);
        }
    }

    public final void f() {
        l l2 = this.h;
        if (l2 != null) {
            l2.a();
        }
        this.h = null;
    }

    public static final class a {
        private a() {
        }

        public final String a(long l2) {
            long l3 = l2 / (long)60;
            long l4 = l2 % (long)60;
            return l3 >= 60L ? l3 / (long)60 + "h" + StringsKt.padStart((String)String.valueOf(l3 % (long)60), (int)2, (char)'0') : l3 + ":" + StringsKt.padStart((String)String.valueOf(l4), (int)2, (char)'0');
        }

        public final String b(long l2) {
            ZonedDateTime zonedDateTime = Instant.ofEpochMilli(l2).atZone(ZoneId.systemDefault());
            return zonedDateTime.getMonthValue() + "/" + zonedDateTime.getDayOfMonth();
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static enum b_ {
        a,
        b,
        c,
        d,
        e;
    }
}

