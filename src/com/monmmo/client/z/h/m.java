/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.files.FileHandle
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.Pixmap
 *  com.badlogic.gdx.graphics.Pixmap$Blending
 *  com.badlogic.gdx.graphics.Pixmap$Format
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.Texture$TextureFilter
 *  com.badlogic.gdx.graphics.Texture$TextureWrap
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.g2d.TextureRegion
 *  com.badlogic.gdx.graphics.glutils.ShaderProgram
 *  com.monmmo.net.game.packets.aeq
 *  com.monmmo.net.game.packets.fy
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.h;

import com.badlogic.gdx.files.FileHandle;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShaderProgram;
import com.monmmo.client.f.a;
import com.monmmo.client.f.aa;
import com.monmmo.client.f.ab;
import com.monmmo.client.f.ad;
import com.monmmo.client.f.f;
import com.monmmo.client.f.g;
import com.monmmo.client.f.i;
import com.monmmo.client.f.n;
import com.monmmo.client.f.o;
import com.monmmo.client.f.t;
import com.monmmo.client.f.u;
import com.monmmo.client.f.w;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.h.d;
import com.monmmo.client.z.l;
import com.monmmo.net.game.packets.aeq;
import com.monmmo.net.game.packets.fy;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class m
implements com.monmmo.client.z.h.e {
    public static final b a = new b(null);
    private final a b;
    private final com.monmmo.client.z.h.d$d c;
    private com.monmmo.client.f.d d;
    private ab e;
    private g f;
    private Map g;
    private boolean h;
    private Texture i;
    private Texture j;
    private File k;
    private aeq l;
    private Set m;
    private t n;
    private String o;
    private com.monmmo.client.z.l.a p;
    private com.monmmo.client.z.l.a q;
    private final ConcurrentHashMap r;
    private final com.monmmo.client.f.w s;
    private final String t;

    public m(a a2, com.monmmo.client.f.d d2, com.monmmo.client.z.h.d$d d3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)d2, (String)"");
        Intrinsics.checkNotNullParameter((Object)d3, (String)"");
        this.b = a2;
        this.c = d3;
        this.d = d2;
        this.m = SetsKt.emptySet();
        this.r = new ConcurrentHashMap();
        this.s = new com.monmmo.client.f.w(6, new c(), null, 4, null);
        this.t = "Pack Opening";
    }

    public /* synthetic */ m(a a2, com.monmmo.client.f.d d2, com.monmmo.client.z.h.d$d d3, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        this(a2, d2, (n2 & 4) != 0 ? com.monmmo.client.z.h.d$d.a.a() : d3);
    }

    public final void a(com.monmmo.client.f.d d2) {
        Intrinsics.checkNotNullParameter((Object)d2, (String)"");
        this.d = d2;
    }

    public final void a(aeq aeq2) {
        int n2;
        Intrinsics.checkNotNullParameter((Object)aeq2, (String)"");
        this.p();
        this.e = new ab(aeq2);
        this.o();
        this.b(aeq2);
        if (this.l != aeq2) {
            this.m = this.d.a(aeq2.c());
            this.l = aeq2;
        }
        int n3 = aeq2.a();
        String string = this.b.a(aeq2.a());
        if (string == null) {
            string = "unknown set";
        }
        Collection object = aeq2.c();
        int n4 = aeq2.c().size();
        String string2 = string;
        int n5 = n3;
        boolean bl2 = false;
        if (object instanceof Collection && ((Collection)object).isEmpty()) {
            n2 = 0;
        } else {
            int n6 = 0;
            Iterator iterator = object.iterator();
            while (iterator.hasNext()) {
                Object t2 = iterator.next();
                fy fy2 = (fy)t2;
                boolean bl3 = false;
                if (!fy2.e() || ++n6 >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n2 = n6;
        }
        int n7 = n2;
        String packMsg = "rip: pack " + n5 + " (" + string2 + ") -- " + n4 + " pulls, " + n7 + " new to the character, " + this.m.size() + " new to this client's mirror" + (aeq2.b() ? ", GOD PACK" : "");
        System.out.println((Object)packMsg);
    }

    private final void o() {
        Map map;
        g g2;
        m m2;
        if (this.h) {
            return;
        }
        this.h = true;
        m m3 = this;
        try {
            m2 = m3;
            g2 = com.monmmo.client.f.g.a.b();
        }
        catch (Throwable throwable) {
            m2 = m3;
            System.out.println((Object)("rip: the card library did not load: " + throwable.getMessage()));
            g2 = null;
        }
        m2.f = g2;
        m m4 = this;
        g g3 = this.f;
        if (g3 != null) {
            Collection<File> collection;
            g g4 = g3;
            m m5 = m4;
            boolean bl2 = false;
            Iterable iterable = com.monmmo.client.f.f.b(com.monmmo.client.f.f.a, null, 1, null);
            File file = g4.a();
            aa aa2 = aa.a;
            boolean bl3 = false;
            Iterable iterable2 = iterable;
            Collection collection2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
            boolean bl4 = false;
            for (Object t2 : iterable2) {
                f.a a2 = (f.a)t2;
                collection = collection2;
                boolean bl5 = false;
                collection.add(a2.b());
            }
            collection = (List)collection2;
            map = aa2.a(file, (List)collection);
            m4 = m5;
        } else {
            map = null;
        }
        m4.g = map;
    }

    private final void b(aeq aeq2) {
        File file;
        Map map = this.g;
        if (map == null) {
            return;
        }
        Map map2 = map;
        String string = this.b.a(aeq2.a());
        if (string == null) {
            return;
        }
        String string2 = string;
        aa.c c2 = aa.a.a(map2, string2);
        if (c2 == null) {
            return;
        }
        aa.c c3 = c2;
        fy fy2 = (fy)CollectionsKt.firstOrNull((List)aeq2.c());
        String string3 = fy2 != null ? fy2.a() : null;
        File file2 = c3.a(aeq2.a() * 31 + (string3 != null ? string3.hashCode() : 0));
        if (file2 == null) {
            return;
        }
        this.k = file = file2;
        try {
            Pixmap pixmap = new Pixmap(new FileHandle(file));
            int[] nArray = aa.a.a().a(pixmap.getWidth(), pixmap.getHeight());
            int n2 = 0;
            d d2 = new d(nArray[0], nArray[1], nArray[2], nArray[3]);
            int n3 = d2.a();
            int n4 = d2.b();
            n2 = d2.c();
            int n5 = d2.d();
            int n6 = RangesKt.coerceAtLeast((int)((int)((float)n5 * 0.09f)), (int)1);
            this.j = this.a(pixmap, n3, n4, n2, n6);
            this.i = this.a(pixmap, n3, n4 + n6, n2, n5 - n6);
            pixmap.dispose();
            System.out.println((Object)("rip: wrap " + file.getName() + " -> body " + n2 + "x" + (n5 - n6) + ", crimp " + n2 + "x" + n6));
        }
        catch (Throwable throwable) {
            System.out.println((Object)("rip: could not decode the wrap " + file.getName() + ": " + throwable.getMessage()));
            this.p();
        }
    }

    private final Texture a(Pixmap pixmap, int n2, int n3, int n4, int n5) {
        Texture texture;
        Pixmap pixmap2 = new Pixmap(n4, n5, Pixmap.Format.RGBA8888);
        pixmap2.setBlending(Pixmap.Blending.None);
        pixmap2.drawPixmap(pixmap, 0, 0, n2, n3, n4, n5);
        Texture texture2 = texture = new Texture(pixmap2);
        boolean bl2 = false;
        texture2.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        pixmap2.dispose();
        return texture;
    }

    private final void p() {
        Texture texture = this.i;
        if (texture != null) {
            texture.dispose();
        }
        Texture texture2 = this.j;
        if (texture2 != null) {
            texture2.dispose();
        }
        this.i = null;
        this.j = null;
        this.k = null;
    }

    public final void c() {
        this.p();
        this.s.b();
        this.r.clear();
        this.f = null;
        this.h = false;
        this.g = null;
        this.e = null;
    }

    @Override
    public String a() {
        return this.t;
    }

    @Override
    public String f() {
        ab ab2 = this.e;
        if (ab2 == null) {
            return "";
        }
        ab ab3 = ab2;
        String string = this.b.a(ab3.a().a());
        if (string == null) {
            string = "Booster Pack";
        }
        String string2 = string;
        return ab3.a().b() ? string2 + "  ***  GOD PACK  ***" : string2;
    }

    @Override
    public String b() {
        ab ab2 = this.e;
        ab.b b2 = ab2 != null ? ab2.b() : null;
        switch (b2 == null ? -1 : b2.ordinal() + 1) {
            case -1:
                return "Nothing to open.";
            case 1:
                return "Z / click: RIP IT OPEN.  Esc: close";
            case 2:
                return "Z / click: tear it open now.  Esc: close";
            case 3:
                return "Z / click: next card.  S: skip to the spread.  Esc: close";
            case 4:
                return "Click anywhere, Z, or Esc, to close.  The cards are in your binder.";
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override
    public String i() {
        ab ab2 = this.e;
        if (ab2 == null) {
            return "";
        }
        ab ab3 = ab2;
        switch (ab3.b().ordinal() + 1) {
            case 1:
                return "sealed";
            case 2:
                return "tearing";
            case 3:
                return "card " + (ab3.c() + 1) + "/" + ab3.a().c().size();
            case 4: {
                int v2;
                Iterable var2_2 = ab3.a().c();
                int var9_3 = ab3.a().c().size();
                if (var2_2 instanceof Collection && ((Collection)var2_2).isEmpty()) {
                    v2 = 0;
                } else {
                    int var4_5 = 0;
                    for (Object var6_7 : var2_2) {
                        fy var7_8 = (fy)var6_7;
                        if (!var7_8.e() || ++var4_5 >= 0) continue;
                        CollectionsKt.throwCountOverflow();
                    }
                    v2 = var4_5;
                }
                return var9_3 + " cards, " + v2 + " new";
            }
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override
    public void j() {
        this.o();
    }

    @Override
    public void d() {
        this.p();
        this.s.a();
        this.e = null;
    }

    @Override
    public boolean a(int n2) {
        ab ab2 = this.e;
        if (ab2 == null) {
            return false;
        }
        ab ab3 = ab2;
        switch (n2) {
            case 54:
            case 62:
            case 66: {
                if (ab3.b() != ab.b.d) {
                    ab3.l();
                } else if (ab3.k()) {
                    this.b.a();
                }
                return true;
            }
            case 47: {
                ab3.m();
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @Override
    public boolean a(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        ab ab2 = this.e;
        if (ab2 == null) {
            return true;
        }
        ab ab3 = ab2;
        if (ab3.b() == ab.b.d) {
            this.b.a();
            return true;
        }
        ab3.l();
        return true;
    }

    @Override
    public void a(l l2, com.monmmo.client.z.w w2, bs bs2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)w2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        this.p = a2;
        com.monmmo.client.f.w.a(this.s, 0, 1, null);
        ab ab2 = this.e;
        if (ab2 == null) {
            l2.a(bs2.h(), "No pack is open.", a2.a(), a2.e() - 30.0f, 1.2f);
            return;
        }
        ab2.a(this.c.b());
        switch (ab2.b().ordinal() + 1) {
            case 1: {
                this.a(l2, bs2, a2, ab2);
                break;
            }
            case 2: {
                this.a(l2, bs2, a2, ab2);
                break;
            }
            case 3: {
                this.c(l2, bs2, a2, ab2);
                break;
            }
            case 4: {
                this.d(l2, bs2, a2, ab2);
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    private final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        float f2 = a2.d() * 0.86f;
        float f3 = f2 * 0.5431607f;
        return new com.monmmo.client.z.l.a(a2.a() + (a2.c() - f3) / 2.0f, a2.b() + (a2.d() - f2) / 2.0f, f3, f2);
    }

    private final void a(l l2, bs bs2, com.monmmo.client.z.l.a a2, ab ab2) {
        String string;
        Texture texture;
        float f2;
        float f3;
        com.monmmo.client.z.l.a a3 = this.a(a2);
        float f4 = ab2.g();
        float f5 = a3.d() * 0.09f;
        float f6 = a3.d() - f5;
        float f7 = f4 * f5 * 0.55f;
        if (f4 > 0.05f) {
            float f8 = f5 * 0.85f;
            for (int i2 = 2; -1 < i2; --i2) {
                f3 = (float)i2 * 5.0f;
                f2 = a3.b() + f6 - f8 + f7 - (float)i2 * 3.0f;
                l2.a(bs2.l(), a3.a() + f3, f2, a3.c() - f3 * 2.0f, f8, 8.0f);
                l2.a(bs2.b(), a3.a() + f3 + 6.0f, f2 + f8 - 1.0f, Math.max(a3.c() - f3 * 2.0f - 12.0f, 1.0f), 1.0f, 0.5f);
            }
        }
        if ((texture = this.i) != null) {
            l2.a(texture, a3.a(), a3.b(), a3.c(), f6);
        } else {
            this.b(l2, bs2, new com.monmmo.client.z.l.a(a3.a(), a3.b(), a3.c(), f6), ab2);
        }
        Texture texture2 = this.j;
        f3 = (float)Math.sin(f4 * 2.2f) * a3.c() * 0.1f;
        f2 = 1.0f - f4 * 0.25f;
        float f9 = a3.b() + f6;
        float f10 = f5 * RangesKt.coerceIn((float)(1.0f - f4 / 0.65f), (float)0.0f, (float)1.0f);
        if (f10 > 0.0f) {
            if (texture2 != null) {
                int n2 = (int)((f5 - f10) / f5 * (float)texture2.getHeight());
                l2.a(new TextureRegion(texture2, 0, n2, texture2.getWidth(), texture2.getHeight() - n2), a3.a() + f3, f9, a3.c() * f2, f10);
            } else if (f4 < 1.0f) {
                l2.a(bs2.b(), a3.a() + f3, f9, a3.c() * f2, f10, 6.0f);
            }
        }
        if ((string = this.b.a(ab2.a().a())) == null) {
            string = "Booster Pack";
        }
        String string2 = string;
        l2.c(bs2.i(), string2, a2.a() + a2.c() / 2.0f, a3.b() - 26.0f, 1.5f);
        if (this.i == null) {
            l2.c(bs2.h(), "no pack art found -- the wrapper is drawn plain", a2.a() + a2.c() / 2.0f, a3.b() - 46.0f, 1.0f);
        }
    }

    private final void b(l l2, bs bs2, com.monmmo.client.z.l.a a2, ab ab2) {
        l2.a(bs2.f(), bs2.i(), a2.a(), a2.b(), a2.c(), a2.d(), 10.0f, 1.3f);
        l2.a(bs2.k(), bs2.b(), a2.a() + 6.0f, a2.b() + 6.0f, a2.c() - 12.0f, a2.d() - 12.0f, 8.0f, 1.0f);
        l2.c(bs2.g(), "BOOSTER", a2.a() + a2.c() / 2.0f, a2.b() + a2.d() * 0.62f, 1.2f);
        l2.c(bs2.h(), ab2.a().c().size() + " CARDS", a2.a() + a2.c() / 2.0f, a2.b() + a2.d() * 0.5f, 1.0f);
    }

    private final void c(l l2, bs bs2, com.monmmo.client.z.l.a a2, ab ab2) {
        block7: {
            com.monmmo.client.z.l.a a3;
            g g2;
            fy fy2 = ab2.j();
            if (fy2 == null) {
                return;
            }
            fy fy3 = fy2;
            g g3 = g2 = this.f;
            i i2 = g3 != null ? g3.b(fy3.a()) : null;
            float f2 = a2.d() * 0.92f * (0.6f + 0.4f * ab2.h());
            float f3 = RangesKt.coerceAtMost((float)(f2 * 0.80078125f), (float)(a2.c() * 0.55f));
            this.q = a3 = new com.monmmo.client.z.l.a(a2.a() + (a2.c() - f3) / 2.0f, a2.e() - f2 - 10.0f, f3, f2);
            Color color = ad.b(fy3.b()) ? bs2.i() : bs2.k();
            l2.a(color, a3.a() - 5.0f, a3.b() - 5.0f, a3.c() + 10.0f, a3.d() + 10.0f, 9.0f);
            if (i2 != null) {
                this.a(g2, i2, fy3, ab2.d());
                if (this.s.a(g2.c(i2)) == null) {
                    l2.a(bs2.l(), a3.a(), a3.b(), a3.c(), a3.d(), 7.0f);
                    l2.c(bs2.h(), "...", a3.a() + a3.c() / 2.0f, a3.b() + a3.d() / 2.0f, 1.2f);
                }
            } else {
                l2.a(bs2.l(), a3.a(), a3.b(), a3.c(), a3.d(), 7.0f);
                l2.c(bs2.h(), "no art", a3.a() + a3.c() / 2.0f, a3.b() + a3.d() * 0.55f, 1.2f);
                l2.c(bs2.h(), ad.a(fy3), a3.a() + a3.c() / 2.0f, a3.b() + a3.d() * 0.45f, 1.0f);
            }
            com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.f() + 16.0f, a2.b(), RangesKt.coerceAtLeast((float)(a2.f() - a3.f() - 16.0f), (float)0.0f), a2.d());
            float f4 = 0.0f;
            f4 = a4.e() - 26.0f;
            com.monmmo.client.z.l.d.a(l2, bs2.i(), ad.a(fy3), a4.a(), f4, a4.c(), 1.5f);
            com.monmmo.client.z.l.d.a(l2, ad.b(fy3.b()) ? bs2.i() : bs2.g(), ad.a(fy3.b()), a4.a(), f4 -= 30.0f, a4.c(), 1.2f);
            f4 -= 22.0f;
            if (fy3.e()) {
                l2.a(bs2.i(), a4.a(), f4 - 15.0f, 54.0f, 16.0f, 6.0f);
                l2.a(bs2.k(), "NEW", a4.a() + 6.0f, f4 - 2.0f, 1.0f);
                f4 -= 26.0f;
            } else {
                com.monmmo.client.z.l.d.a(l2, bs2.h(), "you own " + fy3.d(), a4.a(), f4, a4.c(), 1.0f);
                f4 -= 20.0f;
            }
            if (fy3.c()) {
                com.monmmo.client.z.l.d.a(l2, bs2.i(), "FOIL", a4.a(), f4, a4.c(), 1.0f);
                f4 -= 20.0f;
            }
            com.monmmo.client.z.l.d.a(l2, bs2.h(), "card " + (ab2.c() + 1) + " of " + ab2.a().c().size(), a4.a(), f4, a4.c(), 1.0f);
            String string = this.o;
            if (string == null) break block7;
            String string2 = string;
            boolean bl2 = false;
            com.monmmo.client.z.l.d.a(l2, bs2.j(), "holo shader: " + string2, a4.a(), f4 -= 20.0f, a4.c(), 1.0f);
        }
    }

    private final void d(l l2, bs bs2, com.monmmo.client.z.l.a a2, ab ab2) {
        g g2 = this.f;
        List list = ab2.a().c();
        if (list.isEmpty()) {
            l2.c(bs2.h(), "The pack was empty.", a2.a() + a2.c() / 2.0f, a2.b() + a2.d() / 2.0f, 1.2f);
            return;
        }
        float f2 = ab2.a().b() ? 26.0f : 0.0f;
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + 2.0f, a2.b() + 2.0f + f2, RangesKt.coerceAtLeast((float)(a2.c() - 4.0f), (float)0.0f), RangesKt.coerceAtLeast((float)(a2.d() - 4.0f - f2), (float)0.0f));
        com.monmmo.client.f.a$b b2 = com.monmmo.client.f.a.a.a(a3, list.size());
        int n2 = ab2.n();
        ArrayList arrayList = new ArrayList(list.size());
        Iterable iterable = list;
        boolean bl2 = false;
        int n3 = 0;
        for (Object t2 : iterable) {
            Texture texture;
            Texture texture2;
            i i2;
            int n4;
            if ((n4 = n3++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            fy fy2 = (fy)t2;
            int n5 = n4;
            boolean bl3 = false;
            g g3 = g2;
            i i3 = i2 = g3 != null ? g3.b(fy2.a()) : null;
            if (i2 != null) {
                ((Collection)arrayList).add(g2.c(i2));
            }
            if (n5 >= n2) continue;
            com.monmmo.client.z.l.a a4 = com.monmmo.client.f.a.a.a(b2, n5);
            com.monmmo.client.z.l.a a5 = com.monmmo.client.f.a.a.a(b2, a4);
            l2.a(fy2.e() ? bs2.f() : bs2.e(), fy2.e() ? bs2.i() : bs2.b(), a4.a() - 2.0f, a4.b() - 2.0f, a4.c() + 4.0f, a4.d() + 4.0f, 7.0f, fy2.e() ? 1.3f : 1.0f);
            if (i2 != null) {
                texture2 = (Texture)this.s.a(g2.c(i2));
            } else {
                texture2 = null;
            }
            Texture texture3 = texture = texture2;
            if (texture3 != null) {
                l2.a(texture3, a5.a(), a5.b(), a5.c(), a5.d());
            } else {
                l2.a(bs2.l(), a5.a(), a5.b(), a5.c(), a5.d(), 6.0f);
                l2.c(bs2.h(), "...", a5.a() + a5.c() / 2.0f, a5.b() + a5.d() / 2.0f, 1.0f);
            }
            if (fy2.c()) {
                l2.a(bs2.i(), a5.f() - 7.0f, a5.e() - 7.0f, 5.0f, 5.0f, 2.5f);
            }
            if (!(b2.f() > 0.0f)) continue;
            Object object = fy2.e() ? "NEW " + ad.a(fy2) : ad.a(fy2);
            com.monmmo.client.z.l.d.a(l2, fy2.e() ? bs2.i() : bs2.h(), (String)object, a4.a() + 2.0f, a4.b() + b2.f() - 1.0f, a4.c() - 4.0f, 1.0f);
        }
        this.s.a(arrayList);
        if (ab2.a().b()) {
            l2.c(bs2.i(), "GOD PACK", a2.a() + a2.c() / 2.0f, a2.b() + 4.0f, 1.5f);
        }
    }

    private final void a(g g2, i i2, fy fy2, fy fy3) {
        boolean bl2;
        Object object;
        boolean bl3;
        n n22;
        n n3 = fy2.c() ? g2.b(i2) : null;
        List list = new ArrayList();
        list.add(g2.c(i2));
        n n4 = n3;
        if (n4 != null) {
            n22 = n4;
            list.add(g2.c(n22.b()));
            File file = n22.e();
            if (file != null) {
                list.add(file);
            }
        }
        fy fy4 = fy3;
        if (fy4 != null) {
            i i3 = g2.b(fy4.a());
            if (i3 != null) {
                list.add(g2.c(i3));
            }
        }
        this.s.a(list);
        for (Object fileObj : list) {
            File file = (File)fileObj;
            this.s.a(file);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void a(SpriteBatch spriteBatch, OrthographicCamera orthographicCamera) {
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        ShaderProgram shaderProgram = spriteBatch.getShader();
        try {
            this.b(spriteBatch, orthographicCamera);
            this.c(spriteBatch, orthographicCamera);
        }
        catch (Throwable throwable) {
            System.out.println((Object)("rip: the holo draw FAILED (" + Reflection.getOrCreateKotlinClass(throwable.getClass()).getSimpleName() + ": " + throwable.getMessage() + ") -- the card draws plain"));
            String msg = throwable.getMessage();
            String found = null;
            if (msg != null) {
                Iterator iterator = StringsKt.lineSequence((CharSequence)msg).iterator();
                while (iterator.hasNext()) {
                    String lineStr = (String)iterator.next();
                    if (!StringsKt.isBlank((CharSequence)lineStr)) {
                        found = lineStr;
                        break;
                    }
                }
            }
            this.o = found != null ? found : (Reflection.getOrCreateKotlinClass(throwable.getClass()).getSimpleName() + " in the holo draw");
        }
        finally {
            if (spriteBatch.isDrawing()) {
                spriteBatch.end();
            }
            spriteBatch.setShader(shaderProgram);
        }
    }

    private final void b(SpriteBatch spriteBatch, OrthographicCamera orthographicCamera) {
        Float f2;
        Pair pair;
        Texture texture;
        Texture texture2;
        Object object;
        File file;
        n n2;
        n n3;
        ab ab2 = this.e;
        if (ab2 == null) {
            return;
        }
        ab ab3 = ab2;
        if (ab3.b() != ab.b.c) {
            return;
        }
        fy fy2 = ab3.j();
        if (fy2 == null) {
            return;
        }
        fy fy3 = fy2;
        g g2 = this.f;
        if (g2 == null) {
            return;
        }
        g g3 = g2;
        i i2 = g3.b(fy3.a());
        if (i2 == null) {
            return;
        }
        i i3 = i2;
        com.monmmo.client.z.l.a a2 = this.q;
        if (a2 == null) {
            return;
        }
        com.monmmo.client.z.l.a a3 = a2;
        Texture texture3 = (Texture)this.s.a(g3.c(i3));
        if (texture3 == null) {
            return;
        }
        Texture texture4 = texture3;
        spriteBatch.setProjectionMatrix(orthographicCamera.combined);
        n n4 = n3 = fy3.c() ? g3.b(i3) : null;
        if (n4 != null) {
            n2 = n4;
            boolean bl2 = false;
            file = g3.c(n2.b());
        } else {
            file = null;
        }
        File file2 = file;
        n n5 = n3;
        File file3 = n5 != null ? n5.e() : null;
        object = file2;
        Texture tex2 = file2 != null ? (Texture)this.s.a(file2) : null;
        Texture texMask = file3 != null ? (Texture)this.s.a(file3) : null;
        if (tex2 == null || texMask == null) {
            spriteBatch.begin();
            spriteBatch.setColor(Color.WHITE);
            spriteBatch.draw(texture4, a3.a(), a3.b(), a3.c(), a3.d(), 0.0f, 1.0f, 1.0f, 0.0f);
            spriteBatch.end();
            return;
        }
        t t2 = this.q();
        if (t2 == null) {
            spriteBatch.begin();
            spriteBatch.setColor(Color.WHITE);
            spriteBatch.draw(texture4, a3.a(), a3.b(), a3.c(), a3.d(), 0.0f, 1.0f, 1.0f, 0.0f);
            spriteBatch.end();
            return;
        }
        object = t2;
        Pair pair2 = pair = this.c.a();
        Float f3 = pair2 != null ? Float.valueOf(((Number)pair2.getFirst()).intValue()) : null;
        Pair pair3 = pair;
        if (pair3 != null) {
            Pair pair4 = pair3;
            boolean bl6 = false;
            f2 = Float.valueOf(orthographicCamera.viewportHeight - (float)((Number)pair4.getSecond()).intValue());
        } else {
            f2 = null;
        }
        Float f4 = f2;
        boolean bl7 = f3 != null && f4 != null && a3.a(f3.floatValue(), f4.floatValue());
        com.monmmo.client.f.o$a holoArea = null;
        try {
            holoArea = (com.monmmo.client.f.o$a)com.monmmo.client.f.o.class.getClassLoader().loadClass(com.monmmo.client.f.o.class.getName() + "$a").getMethod("e").invoke(null);
        } catch (Throwable ignored) {}
        float f5 = holoArea != null ? u.a.a(holoArea) : 1.0f;
        float f6 = bl7 ? (holoArea != null ? u.a.a(f3, a3, holoArea) : u.a.a(u.a, f3, a3, null, 4, null)) : a.a(ab3.f()) * f5;
        spriteBatch.setShader(((t)object).a());
        spriteBatch.begin();
        spriteBatch.setColor(Color.WHITE);
        Boolean bl8 = (Boolean)this.r.get(file2);
        ((t)object).a(spriteBatch, texture4, tex2, texMask, new com.monmmo.client.f.o$c(f6, n3.c().b(), ab3.f(), holoArea), bl8 != null ? bl8 : true, a3.a(), a3.b(), a3.c(), a3.d());
        spriteBatch.end();
    }

    private final void c(SpriteBatch spriteBatch, OrthographicCamera orthographicCamera) {
        ab ab2 = this.e;
        if (ab2 == null) {
            return;
        }
        if (ab2.b() != ab.b.c) {
            return;
        }
        fy fy2 = ab2.d();
        if (fy2 == null) {
            return;
        }
        g g2 = this.f;
        if (g2 == null) {
            return;
        }
        com.monmmo.client.z.l.a a2 = this.q;
        if (a2 == null) {
            return;
        }
        i i2 = g2.b(fy2.a());
        if (i2 == null) {
            return;
        }
        Texture texture = (Texture)this.s.a(g2.c(i2));
        if (texture == null) {
            return;
        }
        Texture i4 = texture;
        float f2 = ab2.e();
        if (f2 >= 1.0f) {
            return;
        }
        float f3 = a2.a() + f2 * (orthographicCamera.viewportWidth - a2.a());
        float f4 = a2.b() + f2 * a2.d() * 0.08f;
        spriteBatch.setProjectionMatrix(orthographicCamera.combined);
        spriteBatch.begin();
        spriteBatch.setColor(Color.WHITE);
        spriteBatch.draw(i4, f3, f4, a2.c(), a2.d(), 0.0f, 1.0f, 1.0f, 0.0f);
        spriteBatch.end();
    }

    private final t q() {
        t t2 = this.n;
        if (t2 != null) {
            t t3 = t2;
            boolean bl2 = false;
            return t3;
        }
        if (this.o != null) {
            return null;
        }
        try {
            t t4 = t2 = com.monmmo.client.f.t.a.a();
            boolean bl3 = false;
            this.n = t4;
            System.out.println((Object)"rip: holo.frag compiled for the reveal");
        }
        catch (Throwable throwable) {
            String msg = throwable.getMessage();
            String found = null;
            if (msg != null) {
                Iterator iterator = StringsKt.lineSequence((CharSequence)msg).iterator();
                while (iterator.hasNext()) {
                    String lineStr = (String)iterator.next();
                    if (!StringsKt.isBlank((CharSequence)lineStr)) {
                        found = lineStr;
                        break;
                    }
                }
            }
            this.o = found != null ? found : "compile failed";
            System.out.println((Object)("rip: holo shader failed -- cards draw plain. " + throwable.getMessage()));
            t2 = null;
        }
        return t2;
    }

    public final void n() {
        this.p();
        this.s.a();
        t t2 = this.n;
        if (t2 != null) {
            t2.dispose();
        }
        this.n = null;
    }

    public static interface a {
        public String a(int var1);

        public void a();
    }

    public static final class b {
        private b() {
        }

        public final float a(float f2) {
            float f3 = 1.4f;
            float f4 = f2 % f3 / f3;
            return 2.0f * Math.abs(2.0f * f4 - 1.0f) - 1.0f;
        }

        private final boolean a(Pixmap pixmap) {
            int n2 = 255;
            int n3 = 0;
            for (int i2 = 0; i2 < pixmap.getHeight(); ++i2) {
                for (int i3 = 0; i3 < pixmap.getWidth(); ++i3) {
                    int n4 = pixmap.getPixel(i3, i2) & 0xFF;
                    if (n4 < n2) {
                        n2 = n4;
                    }
                    if (n4 > n3) {
                        n3 = n4;
                    }
                    if (n3 <= n2) continue;
                    return true;
                }
            }
            return false;
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private final class c
    implements w.d {
        public Pixmap b(File file) {
            Intrinsics.checkNotNullParameter((Object)file, (String)"");
            if (!file.isFile()) {
                return null;
            }
            Pixmap pixmap = new Pixmap(new FileHandle(file));
            String string = file.getName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"");
            if (StringsKt.endsWith$default((String)string, (String)"_Mask.png", (boolean)false, (int)2, null)) {
                ((Map)m.this.r).put(file, a.a(pixmap));
            }
            return pixmap;
        }

        public Texture a(Pixmap pixmap) {
            Texture texture;
            Intrinsics.checkNotNullParameter((Object)pixmap, (String)"");
            Texture texture2 = texture = new Texture(pixmap);
            boolean bl2 = false;
            texture2.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            texture2.setWrap(Texture.TextureWrap.ClampToEdge, Texture.TextureWrap.ClampToEdge);
            pixmap.dispose();
            return texture;
        }

        public void a(Texture texture) {
            Intrinsics.checkNotNullParameter((Object)texture, (String)"");
            texture.dispose();
        }

        public void b(Pixmap pixmap) {
            Intrinsics.checkNotNullParameter((Object)pixmap, (String)"");
            pixmap.dispose();
        }

        @Override
        public /* synthetic */ Object a(File file) {
            return this.b(file);
        }

        @Override
        public /* synthetic */ Object a(Object file) {
            return this.b((File)file);
        }

        @Override
        public /* synthetic */ void b(Object object) {
            this.a((Texture)object);
        }

        @Override
        public /* synthetic */ void c(Object object) {
            this.b((Pixmap)object);
        }
    }

    private static final class d {
        private final int a;
        private final int b;
        private final int c;
        private final int d;

        public d(int n2, int n3, int n4, int n5) {
            this.a = n2;
            this.b = n3;
            this.c = n4;
            this.d = n5;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final int d() {
            return this.d;
        }

        public String toString() {
            return "Quad(x=" + this.a + ", y=" + this.b + ", w=" + this.c + ", h=" + this.d + ")";
        }

        public int hashCode() {
            int n2 = Integer.hashCode(this.a);
            n2 = n2 * 31 + Integer.hashCode(this.b);
            n2 = n2 * 31 + Integer.hashCode(this.c);
            n2 = n2 * 31 + Integer.hashCode(this.d);
            return n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof d)) {
                return false;
            }
            d d2 = (d)object;
            if (this.a != d2.a) {
                return false;
            }
            if (this.b != d2.b) {
                return false;
            }
            if (this.c != d2.c) {
                return false;
            }
            return this.d == d2.d;
        }
    }

    public static final class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[ab.b.values().length];
            try {
                nArray[ab.b.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ab.b.b.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ab.b.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ab.b.d.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}

