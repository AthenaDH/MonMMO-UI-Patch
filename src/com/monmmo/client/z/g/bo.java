/*
 * Poké Mart / Prize Desk panel (Fluidity window "mart"), Dark Glass edition.
 *
 * Shop logic is kept from the decompiled client class (CFR 0.152); the drawing code is new.
 * Only the outer class is shipped in the patch jar: the nested classes a/b/c/d below are
 * compile-time stand-ins and the client's own bo$a..bo$d are used at runtime
 * (see build/shadow_compile.py NESTED_FROM_CLIENT).
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.client.ab.gl;
import com.monmmo.client.ab.he;
import com.monmmo.client.ab.u;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.bn;
import com.monmmo.client.z.g.cp;
import com.monmmo.client.z.g.cq;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dr;
import com.monmmo.client.z.g.ds;
import com.monmmo.client.z.g.dt;
import com.monmmo.client.z.g.fh;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.an;
import com.monmmo.client.z.m;
import com.monmmo.d.n;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class bo
implements cp {
    public static final b a = new b(null);
    private final he shop;
    private final gl bag;
    private final an player;
    private final m items;
    private final bs skin;
    private final com.monmmo.client.z.j.d.a sink;
    private final Function0 clock;
    private final String id;
    private final String title;
    private final aw hits;
    private final cq scroll;
    private c tab;
    private Long selected;
    private int qty;
    private a asking;
    private boolean confirmFocus;
    private String msg;
    private String staleMsg;
    private boolean touch;
    private bn.b detail;
    private bn.d frame;
    private bn.a confirm;
    private final HashMap rows;
    private Long pendingAt;
    private int repeatDir;
    private long repeatStart;
    private long repeatNext;
    private com.monmmo.client.z.l.a repeatRect;
    private dt host;
    private final IdentityHashMap tinted = new IdentityHashMap();
    private final IdentityHashMap crisp = new IdentityHashMap();
    private static final String MART_ID = fh.c("mart");
    private static final List STRINGS;

    public bo(he he2, gl gl2, an an2, m m2, bs bs2, com.monmmo.client.z.j.d.a a2, Function0 function0) {
        Intrinsics.checkNotNullParameter((Object)he2, (String)"");
        Intrinsics.checkNotNullParameter((Object)gl2, (String)"");
        Intrinsics.checkNotNullParameter((Object)an2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function0, (String)"");
        this.shop = he2;
        this.bag = gl2;
        this.player = an2;
        this.items = m2;
        this.skin = bs2;
        this.sink = a2;
        this.clock = function0;
        this.id = MART_ID;
        this.title = "Poké Mart";
        this.hits = new aw();
        this.scroll = new cq();
        this.tab = c.a;
        this.qty = 1;
        this.rows = new HashMap();
    }

    public /* synthetic */ bo(he he2, gl gl2, an an2, m m2, bs bs2, com.monmmo.client.z.j.d.a a2, Function0 function0, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        this(he2, gl2, an2, m2, bs2, a2, (n2 & 0x40) != 0 ? (Function0)(() -> Long.valueOf(bo.K())) : function0);
    }

    @Override
    public String a() {
        return this.id;
    }

    @Override
    public String b() {
        return this.title;
    }

    /* ------------------------------------------------------------------ shop logic (unchanged) */

    public final List c() {
        return this.shop.g();
    }

    public final List n() {
        ArrayList out = new ArrayList();
        for (Object o2 : this.shop.a(this.bag)) {
            he.d d2 = (he.d)o2;
            if (!d2.e() && !this.items.i(d2.b())) {
                out.add(o2);
            }
        }
        return out;
    }

    public final int o() {
        return this.tab == c.a ? this.c().size() : this.n().size();
    }

    private final Long f(int n2) {
        if (this.tab == c.a) {
            he.c c2 = (he.c)CollectionsKt.getOrNull((List)this.c(), (int)n2);
            return c2 != null ? Long.valueOf(c2.a()) : null;
        }
        he.d d2 = (he.d)CollectionsKt.getOrNull((List)this.n(), (int)n2);
        return d2 != null ? Long.valueOf(d2.a()) : null;
    }

    public final int p() {
        Long sel = this.selected;
        if (sel == null) {
            return -1;
        }
        long l3 = sel;
        int i2 = 0;
        if (this.tab == c.a) {
            for (Object o2 : this.c()) {
                if ((long)((he.c)o2).a() == l3) {
                    return i2;
                }
                ++i2;
            }
        } else {
            for (Object o2 : this.n()) {
                if (((he.d)o2).a() == l3) {
                    return i2;
                }
                ++i2;
            }
        }
        return -1;
    }

    public final he.c q() {
        if (this.tab != c.a || this.selected == null) {
            return null;
        }
        long l3 = this.selected;
        for (Object o2 : this.c()) {
            if ((long)((he.c)o2).a() == l3) {
                return (he.c)o2;
            }
        }
        return null;
    }

    public final he.d r() {
        if (this.tab != c.b || this.selected == null) {
            return null;
        }
        long l3 = this.selected;
        for (Object o2 : this.n()) {
            if (((he.d)o2).a() == l3) {
                return (he.d)o2;
            }
        }
        return null;
    }

    private final Integer F() {
        he.c c2 = this.q();
        if (c2 != null) {
            return c2.a();
        }
        he.d d2 = this.r();
        return d2 != null ? Integer.valueOf(d2.b()) : null;
    }

    public final int a(int n2) {
        int total = 0;
        for (Object o2 : this.bag.b()) {
            u u2 = (u)o2;
            if (u2.b() == n2) {
                total += u2.c();
            }
        }
        return total;
    }

    private final int money() {
        return this.shop.a(this.player.e());
    }

    public final int s() {
        he.c c2 = this.q();
        if (c2 != null) {
            int afford = Math.max(he.a.b(this.money(), c2.b()), 1);
            return Math.max(Math.min(99, Math.min(c2.e(), afford)), 1);
        }
        he.d d2 = this.r();
        if (d2 != null) {
            return Math.max(Math.min(99, d2.c()), 1);
        }
        return 1;
    }

    public final int t() {
        return Math.max(1, Math.min(this.qty, this.s()));
    }

    public final void b(int n2) {
        if (this.selected == null || this.asking != null) {
            return;
        }
        this.qty = he.a.b(this.t(), n2, this.s());
    }

    public final Integer u() {
        he.c c2 = this.q();
        if (c2 != null) {
            return he.a.a(c2.b(), this.t());
        }
        he.d d2 = this.r();
        if (d2 != null && d2.d() != null) {
            return he.a.a(d2.d().intValue(), this.t());
        }
        return null;
    }

    private final String G() {
        return this.shop.d() != null ? "You don't have enough coupons." : "You don't have enough money.";
    }

    public final boolean v() {
        he.c c2 = this.q();
        if (c2 != null) {
            return !c2.f() && he.a.a(this.money(), c2.b(), this.t());
        }
        he.d d2 = this.r();
        if (d2 != null) {
            return !d2.e();
        }
        return false;
    }

    public final void a(c c2) {
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        if (c2 == this.tab || this.asking != null) {
            return;
        }
        this.tab = c2;
        this.H();
        this.msg = null;
        this.staleMsg = null;
        this.scroll.b();
    }

    public final void w() {
        this.a(c.b);
    }

    public final void d(int n2) {
        if (this.asking != null) {
            return;
        }
        Long id2 = this.f(n2);
        if (id2 == null) {
            return;
        }
        if (this.selected != null && id2.longValue() == this.selected.longValue()) {
            this.x();
        } else {
            this.e(n2);
        }
    }

    public final void e(int n2) {
        Long id2 = this.f(n2);
        if (id2 == null) {
            return;
        }
        if (this.selected == null || id2.longValue() != this.selected.longValue()) {
            this.staleMsg = this.J();
            this.msg = null;
            this.qty = 1;
        }
        this.selected = id2;
        this.scroll.b(n2);
    }

    private final void H() {
        this.selected = null;
        this.qty = 1;
        this.I();
    }

    private final void g(int n2) {
        int count = this.o();
        if (count == 0) {
            return;
        }
        int cur = this.p();
        this.e(cur < 0 ? 0 : Math.max(0, Math.min(cur + n2, count - 1)));
    }

    public final void x() {
        if (this.asking != null || this.z()) {
            return;
        }
        if (this.tab == c.a) {
            he.c c2 = this.q();
            if (c2 == null) {
                this.msg = "Select an item first.";
                return;
            }
            String name = this.items.f(c2.a());
            if (c2.f()) {
                this.b(com.monmmo.client.z.j.d.a.d(name));
            } else if (!he.a.a(this.money(), c2.b(), this.t())) {
                this.msg = this.G();
            } else {
                this.a(new a(c.a, c2, null, this.t()));
            }
        } else {
            he.d d2 = this.r();
            if (d2 == null) {
                this.msg = "Select an item first.";
                return;
            }
            if (d2.e()) {
                this.msg = com.monmmo.client.z.j.d.a.c(this.items.f(d2.b()));
            } else {
                this.a(new a(c.b, null, d2, Math.min(this.t(), d2.c())));
            }
        }
    }

    private final void a(a a2) {
        this.I();
        this.asking = a2;
        this.confirmFocus = false;
        this.msg = null;
    }

    private final void b(String string) {
        this.shop.a((String)null);
        this.msg = string;
        this.sink.a(string);
    }

    public final void y() {
        a ask = this.asking;
        if (ask == null) {
            return;
        }
        this.asking = null;
        this.confirmFocus = false;
        String name = this.items.f(ask.e());
        com.monmmo.client.z.j.b.a result;
        if (ask.a() == c.a) {
            he.c c2 = ask.b();
            if (c2 == null) {
                return;
            }
            result = com.monmmo.client.z.j.b.a.a(this.shop, this.money(), this.sink, c2, ask.d(), name);
        } else {
            he.d d2 = ask.c();
            if (d2 == null) {
                return;
            }
            result = com.monmmo.client.z.j.b.a.a(this.shop, this.bag, this.sink, d2, ask.d(), name);
        }
        int r2 = result.ordinal();
        this.pendingAt = r2 == 0 ? (Long)this.clock.invoke() : null;
        switch (r2) {
            case 0: this.msg = null; break;
            case 1: this.msg = com.monmmo.client.z.j.d.a.d(name); break;
            case 2: this.msg = this.G(); break;
            case 3: this.msg = "not connected -- nothing was sent"; break;
            default: this.msg = "That item is no longer in your bag -- nothing was sent."; break;
        }
        this.staleMsg = null;
        if (r2 == 0) {
            this.qty = 1;
        }
    }

    public final boolean z() {
        Long at = this.pendingAt;
        if (at == null) {
            return false;
        }
        if (this.shop.b() == null || ((Number)this.clock.invoke()).longValue() - at >= 4000L) {
            this.pendingAt = null;
            return false;
        }
        return true;
    }

    public final void A() {
        this.asking = null;
        this.confirmFocus = false;
    }

    public final void a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.pendingAt = null;
        this.shop.a((String)null);
        this.msg = com.monmmo.client.z.l.d.a(string);
        this.staleMsg = null;
    }

    public final boolean B() {
        return this.repeatDir != 0;
    }

    public final void b(int n2, com.monmmo.client.z.l.a a2) {
        this.b(n2);
        long now = ((Number)this.clock.invoke()).longValue();
        this.repeatDir = n2;
        this.repeatStart = now;
        this.repeatNext = now + 400L - 70L;
        this.repeatRect = a2;
    }

    private final void I() {
        this.repeatDir = 0;
        this.repeatRect = null;
    }

    public final void C() {
        if (this.repeatDir == 0) {
            return;
        }
        long now = ((Number)this.clock.invoke()).longValue();
        int steps = 0;
        while (now - this.repeatNext >= 70L && steps < 4) {
            this.repeatNext += 70L;
            ++steps;
        }
        if (now - this.repeatNext >= 70L) {
            this.repeatNext = now;
        }
        for (int i2 = 0; i2 < steps; ++i2) {
            this.b(now - this.repeatStart >= 1500L ? this.repeatDir * 10 : this.repeatDir);
        }
    }

    private final String J() {
        String s2 = this.shop.c();
        return s2 != null ? s2 : this.msg;
    }

    public final String D() {
        if (!this.shop.a()) {
            return "The shop is closed.";
        }
        if (this.asking != null) {
            return this.asking.a() == c.a ? "Nothing is spent until you press Buy." : "Nothing is sold until you press Sell.";
        }
        if (this.z()) {
            return "Waiting for the clerk to answer your last trade...";
        }
        String live = this.J();
        if (live != null && !Intrinsics.areEqual((Object)live, (Object)this.staleMsg)) {
            return live;
        }
        if (this.o() == 0) {
            return this.E();
        }
        he.c c2 = this.q();
        if (c2 != null && this.t() == this.s() && this.s() < Math.min(99, c2.e())) {
            return com.monmmo.client.z.j.d.a.b(this.s(), c2.e());
        }
        return this.selected == null ? (this.tab == c.a ? "Select an item, then Buy." : "Select an item from your bag, then Sell.") : (this.tab == c.a ? "Set how many, then Buy. Selecting it again buys it too." : "Set how many, then Sell. Selecting it again sells it too.");
    }

    /** Footer line: only real news (errors, clerk replies, limits), not the old how-to hints. */
    private final String footerNews() {
        if (!this.shop.a() || this.asking != null) {
            return null;
        }
        if (this.z()) {
            return "Waiting for the clerk to answer your last trade...";
        }
        String live = this.J();
        if (live != null && !Intrinsics.areEqual((Object)live, (Object)this.staleMsg)) {
            return live;
        }
        he.c c2 = this.q();
        if (c2 != null && this.t() == this.s() && this.s() < Math.min(99, c2.e())) {
            return com.monmmo.client.z.j.d.a.b(this.s(), c2.e());
        }
        return null;
    }

    public final String E() {
        return this.tab == c.a ? "This clerk is selling nothing right now." : (this.bag.b().isEmpty() ? "Your bag is empty -- there is nothing to sell." : "Nothing in your bag can be sold here.");
    }

    /* ------------------------------------------------------------------ Dark Glass drawing */

    private static final float PAD = 12.0f;
    private static final float FOOTER_H = 46.0f;

    private Color rgba(float r, float g, float b, float a) {
        return this.hits.a(r, g, b, a);
    }

    private Color gold() { return rgba(0.937f, 0.769f, 0.384f, 1.0f); }
    private Color violet() { return rgba(0.741f, 0.604f, 1.0f, 1.0f); }
    private Color text() { return rgba(0.95f, 0.96f, 0.99f, 1.0f); }
    private Color dim() { return rgba(0.66f, 0.71f, 0.82f, 1.0f); }
    private Color faint() { return rgba(0.47f, 0.50f, 0.62f, 1.0f); }
    private Color red() { return rgba(1.0f, 0.50f, 0.50f, 1.0f); }
    private Color slate(float a) { return rgba(0.475f, 0.498f, 0.627f, a); }

    private static com.monmmo.client.z.l.a R(float x, float y, float w, float h) {
        return new com.monmmo.client.z.l.a(x, y, Math.max(w, 0.0f), Math.max(h, 0.0f));
    }

    private static com.monmmo.client.z.l.a inset(com.monmmo.client.z.l.a r, float dx, float dy) {
        return R(r.a() + dx, r.b() + dy, r.c() - dx * 2.0f, r.d() - dy * 2.0f);
    }

    private static float mid(l l2, com.monmmo.client.z.l.a r, float scale) {
        return dj.a.a(l2, r, scale);
    }

    private void click(com.monmmo.client.z.l.a r, Runnable action) {
        Function2 f2 = (x, y) -> {
            action.run();
            return Boolean.TRUE;
        };
        this.hits.a(r, f2);
    }

    /** Bevelled glass panel: obsidian fill, slate rim, faint top highlight. */
    private void panel(l l2, com.monmmo.client.z.l.a r, float radius, float alpha) {
        if (r.c() <= 2.0f || r.d() <= 2.0f) {
            return;
        }
        l2.a(rgba(0.071f, 0.086f, 0.169f, alpha), slate(0.55f), r.a(), r.b(), r.c(), r.d(), radius, 1.2f);
        l2.a(rgba(1.0f, 1.0f, 1.0f, 0.06f), r.a() + radius, r.e() - 2.5f, r.c() - radius * 2.0f, 1.0f);
        l2.a(rgba(0.0f, 0.0f, 0.0f, 0.18f), r.a() + radius, r.b() + 1.5f, r.c() - radius * 2.0f, 1.0f);
    }

    private void hairline(l l2, float x, float y, float w) {
        l2.a(slate(0.28f), x, y, w, 1.0f);
    }

    /** Rounded glass button. style 0 = normal, 1 = primary (violet + gold rim). */
    private void button(l l2, com.monmmo.client.z.l.a r, String label, float scale, int style, boolean enabled, boolean focused, Runnable action) {
        boolean hover = enabled && this.hits.a(r);
        Color fill;
        Color rim;
        Color ink;
        if (!enabled) {
            fill = rgba(0.100f, 0.118f, 0.215f, 0.98f);
            rim = slate(0.40f);
            ink = faint();
        } else if (style == 1) {
            fill = hover ? rgba(0.455f, 0.335f, 0.780f, 0.98f) : rgba(0.390f, 0.280f, 0.680f, 0.96f);
            rim = focused || hover ? gold() : rgba(0.840f, 0.740f, 1.0f, 0.95f);
            ink = Color.WHITE;
        } else {
            fill = hover ? rgba(0.270f, 0.310f, 0.520f, 0.96f) : rgba(0.180f, 0.210f, 0.370f, 0.94f);
            rim = focused ? gold() : (hover ? violet() : rgba(0.550f, 0.600f, 0.780f, 0.85f));
            ink = text();
        }
        float radius = Math.min(r.d() / 2.0f, 11.0f);
        l2.a(fill, rim, r.a(), r.b(), r.c(), r.d(), radius, focused ? 1.8f : 1.2f);
        if (enabled) {
            l2.a(rgba(1.0f, 1.0f, 1.0f, style == 1 ? 0.14f : 0.08f), r.a() + radius, r.e() - 3.0f, r.c() - radius * 2.0f, 1.0f);
        }
        l2.c(ink, l2.a(label, r.c() - 10.0f, scale), r.a() + r.c() / 2.0f, mid(l2, r, scale), scale);
        if (enabled && action != null) {
            this.click(r, action);
        }
    }

    /** Round -/+ button; returns its hit rect. */
    private void roundButton(l l2, com.monmmo.client.z.l.a r, String label, db db2, boolean enabled, Runnable action) {
        boolean hover = enabled && this.hits.a(r);
        float cx = r.a() + r.c() / 2.0f;
        float cy = r.b() + r.d() / 2.0f;
        float rad = Math.min(r.c(), r.d()) / 2.0f;
        l2.c(!enabled ? slate(0.40f) : (hover ? gold() : rgba(0.840f, 0.740f, 1.0f, 0.90f)), cx, cy, rad);
        l2.c(!enabled ? rgba(0.110f, 0.130f, 0.235f, 1.0f) : (hover ? rgba(0.455f, 0.335f, 0.780f, 1.0f) : rgba(0.300f, 0.230f, 0.560f, 1.0f)), cx, cy, rad - 1.6f);
        float bar = rad * 0.85f;
        float th = Math.max(2.0f, rad * 0.16f);
        Color ink = enabled ? Color.WHITE : faint();
        l2.a(ink, cx - bar / 2.0f, cy - th / 2.0f, bar, th);
        if ("+".equals(label)) {
            l2.a(ink, cx - th / 2.0f, cy - bar / 2.0f, th, bar);
        }
        if (enabled && action != null) {
            this.click(r, action);
        }
    }

    private TextureRegion region(Texture t) {
        TextureRegion r = (TextureRegion)this.tinted.get(t);
        if (r == null) {
            r = new TextureRegion(t);
            this.tinted.put(t, r);
        }
        return r;
    }

    /** Pixel-art item icon: nearest filtering + whole-number scale where it is close, centred and pixel-snapped. */
    private void icon(l l2, Texture t, float x, float y, float size, boolean dimmed) {
        if (t == null || size <= 1.0f) {
            return;
        }
        int tw = t.getWidth();
        int th = t.getHeight();
        if (tw <= 0 || th <= 0) {
            return;
        }
        if (tw <= 64 && th <= 64 && this.crisp.put(t, Boolean.TRUE) == null) {
            try {
                t.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
            } catch (RuntimeException ignored) {
            }
        }
        float k = Math.min(size / (float)tw, size / (float)th);
        float kr = (float)Math.floor(k);
        if (kr >= 1.0f && kr >= k * 0.8f) {
            k = kr;
        } else if (k > 1.0f && Math.round(k) * Math.max(tw, th) <= size * 1.12f) {
            k = Math.round(k);
        }
        float w = tw * k;
        float h = th * k;
        float dx = Math.round(x + (size - w) / 2.0f);
        float dy = Math.round(y + (size - h) / 2.0f);
        if (dimmed) {
            l2.a(this.region(t), dx, dy, w, h, rgba(1.0f, 1.0f, 1.0f, 0.42f));
        } else {
            l2.a(t, dx, dy, w, h);
        }
    }

    private void iconTile(l l2, com.monmmo.client.z.l.a r, Texture t, boolean dimmed, boolean glow) {
        if (glow) {
            l2.a(rgba(0.741f, 0.604f, 1.0f, 0.12f), r.a() - 4.0f, r.b() - 4.0f, r.c() + 8.0f, r.d() + 8.0f, 14.0f);
        }
        l2.a(rgba(0.043f, 0.051f, 0.118f, 0.99f), glow ? rgba(0.741f, 0.604f, 1.0f, 0.55f) : slate(0.35f), r.a(), r.b(), r.c(), r.d(), Math.min(10.0f, r.c() / 4.0f), 1.0f);
        float pad = Math.max(3.0f, r.c() * 0.1f);
        this.icon(l2, t, r.a() + pad, r.b() + pad, r.c() - pad * 2.0f, dimmed);
    }

    private void pill(l l2, float x, float y, String label, float scale, Color ink, Color rim) {
        float w = l2.a(label, scale) + 16.0f;
        float h = l2.a(scale) + 4.0f;
        com.monmmo.client.z.l.a r = R(x, y, w, h);
        l2.a(rgba(0.110f, 0.130f, 0.240f, 0.99f), rim, r.a(), r.b(), r.c(), r.d(), h / 2.0f, 1.0f);
        l2.c(ink, label, r.a() + r.c() / 2.0f, mid(l2, r, scale), scale);
    }

    @Override
    public float a(l l2, db db2) {
        return bn.a.a(bn.c.a.a(l2, db2), db2, this.touch);
    }

    @Override
    public bh.a a(com.monmmo.client.z.l.a a2, db db2) {
        return bh.a.a(a2, db2, 820.0f, 580.0f);
    }

    @Override
    public void a(l l2, com.monmmo.client.z.l.a a2, dt dt2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        this.host = dt2;
        this.hits.a(dt2);
        this.rows.clear();
        this.detail = null;
        this.confirm = null;
        this.C();
        this.touch = dt2.i();
        db db2 = dt2.a();
        bn.c lines = bn.c.a.a(l2, db2);

        float tabW = 0.0f;
        for (c c2 : c.values()) {
            tabW = Math.max(tabW, l2.a(c2.a(), db2.G()));
        }
        tabW = Math.max(tabW + 34.0f, 84.0f);
        String cash = this.shop.b(this.money());
        String heading = this.shop.d() != null ? "Prize Desk" : "Poké Mart";
        bn.e sizes = new bn.e(l2.a(heading, db2.F()), tabW, l2.a(cash, db2.G()) + 30.0f);
        // The window's X is hidden for the Mart (see dt.b), so the header can use the full width.
        bn.d raw = bn.a.a(a2, db2, lines, sizes, this.touch, 0.0f);

        // Taller footer for the Close button: lift the body by the difference.
        float lift = Math.max(0.0f, FOOTER_H - raw.h().d());
        com.monmmo.client.z.l.a body = R(raw.d().a(), raw.d().b() + lift, raw.d().c(), raw.d().d() - lift);
        com.monmmo.client.z.l.a list = raw.e() == null ? null : R(raw.e().a(), Math.max(raw.e().b(), body.b()), raw.e().c(), raw.e().e() - Math.max(raw.e().b(), body.b()));
        com.monmmo.client.z.l.a side = raw.f() == null ? null : R(raw.f().a(), Math.max(raw.f().b(), body.b()), raw.f().c(), raw.f().e() - Math.max(raw.f().b(), body.b()));
        com.monmmo.client.z.l.a footer = R(raw.h().a(), raw.h().b(), raw.h().c(), raw.h().d() + lift);
        bn.d d2 = new bn.d(R(a2.a(), raw.c().b(), a2.c(), raw.c().d()), raw.a(), raw.b(), raw.c(), body, list, side, raw.g(), footer, raw.i());
        this.frame = d2;

        // Header: title, glass tabs, money pill.
        com.monmmo.client.z.l.a titleRect = d2.a();
        if (titleRect != null) {
            l2.a(text(), heading, titleRect.a(), dj.a.a(l2, titleRect, db2.F()), db2.F());
        }
        List tabs = d2.b();
        int ti = 0;
        for (c c2 : c.values()) {
            com.monmmo.client.z.l.a r = (com.monmmo.client.z.l.a)tabs.get(ti++);
            this.drawTab(l2, r, c2, db2);
        }
        com.monmmo.client.z.l.a cashRect = d2.c();
        if (cashRect.c() > 0.0f) {
            float ph = Math.min(cashRect.d() - 6.0f, l2.a(db2.G()) + 10.0f);
            com.monmmo.client.z.l.a pillR = R(cashRect.a(), cashRect.b() + (cashRect.d() - ph) / 2.0f, cashRect.c(), ph);
            l2.a(rgba(0.150f, 0.125f, 0.080f, 0.98f), rgba(0.937f, 0.769f, 0.384f, 0.70f), pillR.a(), pillR.b(), pillR.c(), pillR.d(), ph / 2.0f, 1.1f);
            l2.c(gold(), l2.a(cash, pillR.c() - 8.0f, db2.G()), pillR.a() + pillR.c() / 2.0f, mid(l2, pillR, db2.G()), db2.G());
        }
        float headBottom = Math.min(cashRect.b(), titleRect != null ? titleRect.b() : cashRect.b());
        this.hairline(l2, a2.a(), Math.min(headBottom, body.e() + 4.0f), a2.c());

        ds page = ds.a.a();
        a ask = this.asking;
        if (!this.shop.a()) {
            this.panel(l2, body, 12.0f, 0.97f);
            l2.c(dim(), "The shop is closed.", body.a() + body.c() / 2.0f, mid(l2, body, db2.G()), db2.G());
        } else if (ask != null) {
            this.drawConfirm(l2, body, ask, db2, lines);
        } else {
            if (list != null) {
                page = this.drawList(l2, dt2, list, db2);
            }
            if (side != null) {
                this.drawDetail(l2, side, db2, lines, d2.g());
            }
        }
        this.drawFooter(l2, footer, db2, page);
    }

    private void drawTab(l l2, com.monmmo.client.z.l.a r, c c2, db db2) {
        boolean active = c2 == this.tab;
        boolean enabled = this.asking == null || active;
        boolean hover = enabled && !active && this.hits.a(r);
        com.monmmo.client.z.l.a t = inset(r, 0.0f, Math.max(2.0f, (r.d() - Math.max(30.0f, l2.a(db2.G()) + 12.0f)) / 2.0f));
        float rad = Math.min(10.0f, t.d() / 2.0f);
        if (active) {
            l2.a(rgba(0.300f, 0.225f, 0.560f, 0.99f), rgba(0.840f, 0.740f, 1.0f, 0.90f), t.a(), t.b(), t.c(), t.d(), rad, 1.2f);
            l2.a(rgba(1.0f, 1.0f, 1.0f, 0.12f), t.a() + rad, t.e() - 3.0f, t.c() - rad * 2.0f, 1.0f);
            l2.a(gold(), t.a() + t.c() * 0.25f, t.b() + 2.0f, t.c() * 0.5f, 2.5f, 1.2f);
        } else {
            l2.a(hover ? rgba(0.180f, 0.210f, 0.370f, 0.98f) : rgba(0.090f, 0.106f, 0.200f, 0.98f), hover ? violet() : slate(0.45f), t.a(), t.b(), t.c(), t.d(), rad, 1.0f);
        }
        Color ink = active ? Color.WHITE : (enabled ? (hover ? text() : dim()) : faint());
        l2.c(ink, c2.a(), t.a() + t.c() / 2.0f, mid(l2, t, db2.G()), db2.G());
        if (enabled && !active) {
            this.click(r, () -> this.a(c2));
        }
    }

    private float rowHeight(com.monmmo.client.z.l.a area, db db2) {
        float base = Math.max(this.touch ? 56.0f : 50.0f, db2.f() * 1.3f);
        int n2 = (int)(area.d() / base);
        if (n2 <= 0) {
            return base;
        }
        return (float)Math.floor(area.d() / (float)n2 * 100.0f) / 100.0f;
    }

    private ds drawList(l l2, dt dt2, com.monmmo.client.z.l.a area, db db2) {
        this.panel(l2, area, 12.0f, 0.97f);
        com.monmmo.client.z.l.a inner = inset(area, 6.0f, 6.0f);
        int count = this.o();
        if (count == 0) {
            l2.c(dim(), l2.a(this.E(), inner.c() - 16.0f, db2.G()), inner.a() + inner.c() / 2.0f, mid(l2, inner, db2.G()), db2.G());
            return ds.a.a();
        }
        float rowH = this.rowHeight(inner, db2);
        Function1 onPick = o2 -> {
            this.d(((Number)o2).intValue());
            return Unit.INSTANCE;
        };
        if (this.tab == c.a) {
            List entries = this.c();
            Function2 paint = (i2, r) -> {
                int idx = ((Number)i2).intValue();
                ((Map)this.rows).put(idx, r);
                this.drawBuyRow(l2, (com.monmmo.client.z.l.a)r, (he.c)entries.get(idx), db2, idx == entries.size() - 1);
                return Unit.INSTANCE;
            };
            return dr.a.a(l2, dt2, this.hits, inner, this.scroll, entries.size(), db2, rowH, onPick, null, paint);
        }
        List entries = this.n();
        Function2 paint = (i2, r) -> {
            int idx = ((Number)i2).intValue();
            ((Map)this.rows).put(idx, r);
            this.drawSellRow(l2, (com.monmmo.client.z.l.a)r, (he.d)entries.get(idx), db2, idx == entries.size() - 1);
            return Unit.INSTANCE;
        };
        return dr.a.a(l2, dt2, this.hits, inner, this.scroll, entries.size(), db2, rowH, onPick, null, paint);
    }

    private void drawBuyRow(l l2, com.monmmo.client.z.l.a a2, he.c c2, db db2, boolean last) {
        boolean sel = this.selected != null && (long)c2.a() == this.selected.longValue();
        boolean soldOut = c2.f();
        boolean poor = !soldOut && this.money() < c2.b();
        String price = soldOut ? "Sold out" : this.shop.b(c2.b());
        String note = he.a.a(c2);
        Color priceInk = soldOut ? faint() : (poor ? rgba(0.86f, 0.52f, 0.52f, 1.0f) : gold());
        this.drawRow(l2, a2, c2.a(), note, price, priceInk, soldOut || poor, sel, db2, last);
    }

    private void drawSellRow(l l2, com.monmmo.client.z.l.a a2, he.d d2, db db2, boolean last) {
        boolean sel = this.selected != null && d2.a() == this.selected.longValue();
        Integer each = d2.d();
        String price = each == null ? "?" : a.a(each);
        this.drawRow(l2, a2, d2.b(), "x" + d2.c() + " in bag", price, each == null ? faint() : gold(), d2.e(), sel, db2, last);
    }

    private void drawRow(l l2, com.monmmo.client.z.l.a a2, int itemId, String sub, String price, Color priceInk, boolean dimmed, boolean sel, db db2, boolean last) {
        com.monmmo.client.z.l.a r = inset(a2, 2.0f, 2.0f);
        boolean hover = !sel && this.hits.a(a2);
        if (sel) {
            l2.a(rgba(0.250f, 0.196f, 0.440f, 0.99f), gold(), r.a(), r.b(), r.c(), r.d(), 9.0f, 1.4f);
            l2.a(rgba(1.0f, 1.0f, 1.0f, 0.10f), r.a() + 9.0f, r.e() - 3.0f, r.c() - 18.0f, 1.0f);
        } else if (hover) {
            l2.a(rgba(0.150f, 0.175f, 0.320f, 0.98f), rgba(0.741f, 0.604f, 1.0f, 0.55f), r.a(), r.b(), r.c(), r.d(), 9.0f, 1.0f);
        } else if (!last) {
            this.hairline(l2, r.a() + 10.0f, a2.b(), r.c() - 20.0f);
        }
        float tile = Math.max(0.0f, Math.min(r.d() - 8.0f, 42.0f));
        com.monmmo.client.z.l.a tileR = R(r.a() + 8.0f, r.b() + (r.d() - tile) / 2.0f, tile, tile);
        this.iconTile(l2, tileR, this.items.l(itemId), dimmed, false);
        float x = tileR.f() + 10.0f;
        float priceW = l2.a(price, db2.G());
        float nameW = Math.max(0.0f, r.f() - 12.0f - priceW - 12.0f - x);
        String name = l2.a(this.items.f(itemId), nameW, db2.G());
        Color nameInk = dimmed ? faint() : (sel ? Color.WHITE : text());
        boolean twoLines = sub != null && !sub.isEmpty() && r.d() >= l2.a(db2.G()) + l2.a(db2.H()) + 4.0f;
        if (twoLines) {
            float block = l2.a(db2.G()) * 0.78f + l2.a(db2.H()) * 0.78f + 4.0f;
            float top = r.b() + (r.d() + block) / 2.0f;
            float nameBase = top;
            float subBase = top - l2.a(db2.G()) * 0.78f - 4.0f;
            l2.a(nameInk, name, x, nameBase, db2.G());
            l2.a(dimmed ? faint() : dim(), l2.a(sub, nameW, db2.H()), x, subBase, db2.H());
        } else {
            l2.a(nameInk, name, x, mid(l2, r, db2.G()), db2.G());
        }
        l2.b(priceInk, price, r.f() - 12.0f, mid(l2, r, db2.G()), db2.G());
    }

    private void drawDetail(l l2, com.monmmo.client.z.l.a area, db db2, bn.c lines, boolean narrow) {
        this.panel(l2, area, 12.0f, 0.97f);
        Integer itemId = this.F();
        if (itemId == null) {
            if (this.o() > 0) {
                com.monmmo.client.z.l.a hint = inset(area, PAD, PAD);
                List wrapped = dj.a.a(l2, "Select an item to see what it does and how many to trade.", hint.c(), 3, db2.H());
                float y = hint.b() + (hint.d() + wrapped.size() * lines.c()) / 2.0f;
                for (Object s2 : wrapped) {
                    l2.c(dim(), (String)s2, hint.a() + hint.c() / 2.0f, y, db2.H());
                    y -= lines.c();
                }
            }
            return;
        }
        if (narrow) {
            this.drawDetailCompact(l2, area, itemId, db2, lines);
            return;
        }
        com.monmmo.client.z.l.a in = inset(area, PAD + 2.0f, PAD + 2.0f);
        float x0 = in.a();
        float w = in.c();
        he.c buy = this.q();
        he.d sell = this.r();
        boolean buying = buy != null;
        int owned = this.a(itemId);

        // Top block: big icon tile, name, In bag pill, note.
        float tile = Math.max(56.0f, Math.min(84.0f, Math.min(in.d() * 0.24f, w * 0.34f)));
        com.monmmo.client.z.l.a tileR = R(x0, in.e() - tile, tile, tile);
        boolean dimmed = buying ? (buy.f() || this.money() < buy.b()) : sell.e();
        this.iconTile(l2, tileR, this.items.l(itemId), false, true);
        float tx = tileR.f() + PAD;
        float tw = Math.max(0.0f, in.f() - tx);
        float y = tileR.e() - 2.0f;
        String name = this.items.f(itemId);
        List nameLines = dj.a.a(l2, name, tw, 2, db2.F());
        if (nameLines.isEmpty()) {
            nameLines = CollectionsKt.listOf(l2.a(name, tw, db2.F()));
        }
        float titleLine = l2.a(db2.F());
        y -= l2.b(db2.F());
        for (Object s2 : nameLines) {
            l2.a(Color.WHITE, l2.a((String)s2, tw, db2.F()), tx, y + l2.b(db2.F()), db2.F());
            y -= titleLine * 0.95f;
        }
        float pillH = l2.a(db2.H()) + 4.0f;
        float pillY = Math.max(tileR.b(), y - pillH + titleLine * 0.55f);
        String inBag = "In bag: " + owned;
        this.pill(l2, tx, pillY, inBag, db2.H(), text(), rgba(0.741f, 0.604f, 1.0f, 0.55f));
        String note = buying ? he.a.a(buy) : null;
        if (note != null && !note.isEmpty()) {
            float px = tx + l2.a(inBag, db2.H()) + 16.0f + 8.0f;
            float room = in.f() - px;
            if (room > 40.0f) {
                l2.a(dim(), l2.a(note, room, db2.H()), px, mid(l2, R(px, pillY, room, pillH), db2.H()), db2.H());
            }
        }
        com.monmmo.client.z.l.a nameRect = R(tx, pillY + pillH, tw, tileR.e() - pillY - pillH);
        com.monmmo.client.z.l.a ownedRect = R(tx, pillY, tw, pillH);

        // Bottom-up controls.
        float btnH = Math.max(this.touch ? 48.0f : 42.0f, lines.b() + 18.0f);
        com.monmmo.client.z.l.a act = R(x0, in.b(), w, btnH);
        float lineH = Math.max(lines.b(), lines.c()) + 4.0f;
        com.monmmo.client.z.l.a afterRow = R(x0, act.e() + 10.0f, w, lineH);
        com.monmmo.client.z.l.a totalRow = R(x0, afterRow.e(), w, lineH);
        float qh = this.touch ? 46.0f : 40.0f;
        com.monmmo.client.z.l.a qtyRow = R(x0, totalRow.e() + 10.0f, w, qh);
        com.monmmo.client.z.l.a eachRow = R(x0, qtyRow.e() + 10.0f, w, lineH);
        this.hairline(l2, x0, eachRow.e() + 6.0f, w);

        // Description between the top block and the controls.
        float descTop = tileR.b() - PAD;
        float descBottom = eachRow.e() + 14.0f;
        com.monmmo.client.z.l.a descRect = null;
        String desc = this.items.k(itemId);
        if (desc != null && !desc.isEmpty() && descTop - descBottom >= lines.c()) {
            descRect = R(x0, descBottom, w, descTop - descBottom);
            int maxLines = (int)(descRect.d() / lines.c());
            List wrapped = dj.a.a(l2, desc, w, maxLines + 1, db2.H());
            float dy = descTop - lines.c() * 0.25f;
            int shown = 0;
            for (Object s2 : wrapped) {
                if (shown >= maxLines) {
                    break;
                }
                String line = (String)s2;
                if (shown == maxLines - 1 && wrapped.size() > maxLines) {
                    line = l2.a(line + " " + wrapped.get(maxLines), w, db2.H());
                }
                l2.a(dim(), line, x0, dy, db2.H());
                dy -= lines.c();
                ++shown;
            }
        }

        // Price each.
        Integer eachPrice = buying ? Integer.valueOf(buy.b()) : sell.d();
        l2.a(dim(), buying ? "Price each" : "Clerk pays each", x0, mid(l2, eachRow, db2.H()), db2.H());
        l2.b(eachPrice == null ? faint() : gold(), eachPrice == null ? "?" : (buying ? this.shop.b(eachPrice) : a.a(eachPrice)), eachRow.f(), mid(l2, eachRow, db2.G()), db2.G());

        // Quantity: (-) [ qty ] (+)   [+10] [Max]
        int max = this.s();
        float d = qh;
        com.monmmo.client.z.l.a minus = R(x0, qtyRow.b(), d, d);
        com.monmmo.client.z.l.a qtyBox = R(minus.f() + 8.0f, qtyRow.b() + 2.0f, Math.max(56.0f, l2.a("99", db2.F()) + 28.0f), d - 4.0f);
        com.monmmo.client.z.l.a plus = R(qtyBox.f() + 8.0f, qtyRow.b(), d, d);
        float smallW = Math.max(50.0f, l2.a("Max", db2.H()) + 24.0f);
        com.monmmo.client.z.l.a maxBtn = R(qtyRow.f() - smallW, qtyRow.b() + 4.0f, smallW, d - 8.0f);
        com.monmmo.client.z.l.a tenBtn = R(maxBtn.a() - 8.0f - smallW, qtyRow.b() + 4.0f, smallW, d - 8.0f);
        boolean roomForExtras = tenBtn.a() > plus.f() + 6.0f;
        this.roundButton(l2, minus, "-", db2, this.t() > 1, () -> this.b(-1, minus));
        l2.a(rgba(0.043f, 0.051f, 0.118f, 0.99f), slate(0.55f), qtyBox.a(), qtyBox.b(), qtyBox.c(), qtyBox.d(), Math.min(10.0f, qtyBox.d() / 2.0f), 1.0f);
        l2.c(Color.WHITE, String.valueOf(this.t()), qtyBox.a() + qtyBox.c() / 2.0f, mid(l2, qtyBox, db2.F()), db2.F());
        this.roundButton(l2, plus, "+", db2, this.t() < max, () -> this.b(1, plus));
        if (roomForExtras) {
            this.button(l2, tenBtn, "+10", db2.H(), 0, this.t() < max, false, () -> this.b(10));
            this.button(l2, maxBtn, "Max", db2.H(), 0, this.t() < max, false, () -> this.b(this.s()));
        }

        // Total and money afterwards.
        Integer total = this.u();
        int cash = this.money();
        l2.a(dim(), "Total", x0, mid(l2, totalRow, db2.G()), db2.G());
        if (total == null) {
            l2.b(faint(), "Priced when sold", totalRow.f(), mid(l2, totalRow, db2.G()), db2.G());
        } else {
            l2.b(this.v() ? gold() : red(), this.shop.b(total), totalRow.f(), mid(l2, totalRow, db2.G()), db2.G());
        }
        String afterLabel = buying ? (this.shop.d() != null ? "Coupons after purchase" : "Money after purchase") : "Money after sale";
        l2.a(faint(), afterLabel, x0, mid(l2, afterRow, db2.H()), db2.H());
        if (total != null) {
            int after = buying ? cash - total : cash + total;
            if (after < 0) {
                l2.b(red(), "Short by " + this.shop.b(-after), afterRow.f(), mid(l2, afterRow, db2.H()), db2.H());
            } else {
                l2.b(text(), this.shop.b(after), afterRow.f(), mid(l2, afterRow, db2.H()), db2.H());
            }
        } else {
            l2.b(faint(), "--", afterRow.f(), mid(l2, afterRow, db2.H()), db2.H());
        }

        boolean canAct = this.v() && !this.z();
        this.button(l2, act, this.tab.b(), db2.F(), 1, canAct, false, () -> this.x());
        this.detail = new bn.b(tileR, nameRect, ownedRect, descRect, minus, qtyBox, plus, totalRow, act);
    }

    /** Short detail strip used when the window is narrow (list underneath). */
    private void drawDetailCompact(l l2, com.monmmo.client.z.l.a area, int itemId, db db2, bn.c lines) {
        com.monmmo.client.z.l.a in = inset(area, 8.0f, 6.0f);
        float tile = Math.min(in.d(), 52.0f);
        com.monmmo.client.z.l.a tileR = R(in.a(), in.b() + (in.d() - tile) / 2.0f, tile, tile);
        this.iconTile(l2, tileR, this.items.l(itemId), false, true);
        float btnW = Math.max(84.0f, l2.a(this.tab.b(), db2.G()) + 36.0f);
        float d = Math.min(in.d() - 8.0f, 36.0f);
        com.monmmo.client.z.l.a act = R(in.f() - btnW, in.b() + (in.d() - d) / 2.0f, btnW, d);
        com.monmmo.client.z.l.a plus = R(act.a() - 12.0f - d, act.b(), d, d);
        com.monmmo.client.z.l.a qtyBox = R(plus.a() - 6.0f - 44.0f, act.b(), 44.0f, d);
        com.monmmo.client.z.l.a minus = R(qtyBox.a() - 6.0f - d, act.b(), d, d);
        float tx = tileR.f() + 10.0f;
        float tw = Math.max(0.0f, minus.a() - 10.0f - tx);
        Integer total = this.u();
        l2.a(Color.WHITE, l2.a(this.items.f(itemId), tw, db2.G()), tx, in.b() + in.d() / 2.0f + lines.b() * 0.45f, db2.G());
        String sub = "In bag: " + this.a(itemId) + (total == null ? "" : "   Total " + this.shop.b(total));
        l2.a(total != null && !this.v() ? red() : dim(), l2.a(sub, tw, db2.H()), tx, in.b() + in.d() / 2.0f - lines.c() * 0.35f, db2.H());
        int max = this.s();
        this.roundButton(l2, minus, "-", db2, this.t() > 1, () -> this.b(-1, minus));
        l2.a(rgba(0.043f, 0.051f, 0.118f, 0.99f), slate(0.55f), qtyBox.a(), qtyBox.b(), qtyBox.c(), qtyBox.d(), 8.0f, 1.0f);
        l2.c(Color.WHITE, String.valueOf(this.t()), qtyBox.a() + qtyBox.c() / 2.0f, mid(l2, qtyBox, db2.G()), db2.G());
        this.roundButton(l2, plus, "+", db2, this.t() < max, () -> this.b(1, plus));
        this.button(l2, act, this.tab.b(), db2.G(), 1, this.v() && !this.z(), false, () -> this.x());
        this.detail = new bn.b(tileR, R(tx, in.b(), tw, in.d()), R(tx, in.b(), tw, in.d() / 2.0f), null, minus, qtyBox, plus, R(tx, in.b(), tw, in.d() / 2.0f), act);
    }

    private void drawConfirm(l l2, com.monmmo.client.z.l.a body, a ask, db db2, bn.c lines) {
        float cw = Math.min(body.c() - 40.0f, 480.0f);
        float ch = Math.min(body.d() - 20.0f, 300.0f);
        com.monmmo.client.z.l.a card = R(body.a() + (body.c() - cw) / 2.0f, body.b() + (body.d() - ch) / 2.0f, cw, ch);
        this.panel(l2, card, 14.0f, 0.99f);
        com.monmmo.client.z.l.a in = inset(card, 18.0f, 16.0f);
        float btnH = Math.max(this.touch ? 48.0f : 42.0f, lines.b() + 18.0f);
        float bw = (in.c() - 12.0f) / 2.0f;
        com.monmmo.client.z.l.a yes = R(in.a(), in.b(), bw, btnH);
        com.monmmo.client.z.l.a no = R(yes.f() + 12.0f, in.b(), bw, btnH);
        String name = this.items.f(ask.e());
        String question = ask.a().b() + " " + name + " x" + ask.d() + "?";
        String priceLine;
        String sub = null;
        if (ask.a() == c.a) {
            he.c c2 = ask.b();
            priceLine = "Total " + this.shop.b(he.a.a(c2 != null ? c2.b() : 0, ask.d()));
            sub = "You have " + this.shop.b(this.money());
        } else {
            he.d d2 = ask.c();
            priceLine = d2 != null && d2.d() != null ? "The clerk pays " + a.a(he.a.a(d2.d().intValue(), ask.d())) + "." : "The price is set when you sell. Would that be okay?";
        }
        float space = yes.e() + 12.0f;
        float top = in.e();
        float tile = Math.max(0.0f, Math.min(72.0f, top - space - lines.a() - lines.b() * 2.0f - 24.0f));
        float cx = in.a() + in.c() / 2.0f;
        float blockH = tile + (tile > 0.0f ? 12.0f : 0.0f) + lines.a() + lines.b() + (sub != null ? lines.c() : 0.0f);
        float y = space + (top - space + blockH) / 2.0f;
        com.monmmo.client.z.l.a qRect = R(in.a(), space, in.c(), top - space);
        if (tile > 0.0f) {
            this.iconTile(l2, R(cx - tile / 2.0f, y - tile, tile, tile), this.items.l(ask.e()), false, true);
            y -= tile + 12.0f;
        }
        y -= lines.a() * 0.22f;
        l2.c(Color.WHITE, l2.a(question, in.c(), db2.F()), cx, y, db2.F());
        y -= lines.a() * 0.95f;
        l2.c(gold(), l2.a(priceLine, in.c(), db2.G()), cx, y, db2.G());
        if (sub != null) {
            y -= lines.b();
            l2.c(dim(), l2.a(sub, in.c(), db2.H()), cx, y, db2.H());
        }
        this.button(l2, yes, ask.a().b(), db2.G(), 1, true, this.confirmFocus, () -> this.y());
        this.button(l2, no, "Cancel", db2.G(), 0, true, !this.confirmFocus, () -> this.A());
        this.confirm = new bn.a(qRect, yes, no);
    }

    private void drawFooter(l l2, com.monmmo.client.z.l.a footer, db db2, ds page) {
        float bh2 = Math.min(footer.d() - 8.0f, this.touch ? 40.0f : 34.0f);
        float bw = Math.max(112.0f, l2.a("Close", db2.G()) + 48.0f);
        com.monmmo.client.z.l.a close = R(footer.a() + (footer.c() - bw) / 2.0f, footer.b() + (footer.d() - bh2) / 2.0f, bw, bh2);
        this.button(l2, close, "Close", db2.G(), 0, true, false, () -> this.closeWindow());
        String pages = page.f() ? (page.a() + 1) + "-" + (page.a() + page.d()) + " of " + page.c() : "";
        if (!pages.isEmpty()) {
            l2.b(faint(), pages, footer.f(), mid(l2, footer, db2.H()), db2.H());
        }
        String news = this.footerNews();
        if (news != null) {
            float room = close.a() - footer.a() - 12.0f;
            Color ink = Intrinsics.areEqual((Object)news, (Object)this.shop.c()) ? gold() : (Intrinsics.areEqual((Object)news, (Object)this.msg) ? red() : dim());
            if (room > 60.0f) {
                l2.a(ink, l2.a(news, room, db2.H()), footer.a(), mid(l2, footer, db2.H()), db2.H());
            } else {
                l2.c(ink, l2.a(news, footer.c(), db2.H()), footer.a() + footer.c() / 2.0f, close.e() + l2.a(db2.H()) * 0.8f, db2.H());
            }
        }
    }

    private void closeWindow() {
        dt h2 = this.host;
        if (h2 != null) {
            h2.h(this.id);
        }
    }

    /* ------------------------------------------------------------------ input (unchanged) */

    @Override
    public boolean a(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.hits.b(f2, f3);
    }

    @Override
    public boolean a(int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.asking == null && this.scroll.a(n2);
    }

    @Override
    public boolean d(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        bn.b b3 = this.detail;
        if (b3 == null) {
            return false;
        }
        return this.asking == null && (b3.e().a(f2, f3) || b3.g().a(f2, f3));
    }

    @Override
    public boolean c(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        if (!this.B()) {
            return false;
        }
        com.monmmo.client.z.l.a held = this.repeatRect;
        if (held != null && !held.a(f2, f3)) {
            this.I();
        }
        return true;
    }

    @Override
    public void f() {
        this.I();
    }

    @Override
    public void g() {
        this.I();
    }

    @Override
    public boolean l() {
        return this.asking != null;
    }

    @Override
    public boolean d() {
        return this.asking != null;
    }

    @Override
    public boolean j() {
        return false;
    }

    @Override
    public boolean a(n n2) {
        Intrinsics.checkNotNullParameter((Object)n2, (String)"");
        if (n2.b() == n.a.c) {
            return false;
        }
        boolean down = n2.b() == n.a.a;
        if (!this.shop.a()) {
            return false;
        }
        com.monmmo.d.a key = n2.a();
        if (this.asking != null) {
            if (key == com.monmmo.d.a.c) {
                this.confirmFocus = true;
                return true;
            }
            if (key == com.monmmo.d.a.d) {
                this.confirmFocus = false;
                return true;
            }
            if (key == com.monmmo.d.a.a || key == com.monmmo.d.a.b) {
                return true;
            }
            if (key == com.monmmo.d.a.e) {
                if (down) {
                    if (this.confirmFocus) {
                        this.y();
                    } else {
                        this.A();
                    }
                }
                return down;
            }
            if (key == com.monmmo.d.a.f) {
                if (down) {
                    this.A();
                }
                return down;
            }
            return false;
        }
        if (key == com.monmmo.d.a.a) {
            this.g(-1);
            return true;
        }
        if (key == com.monmmo.d.a.b) {
            this.g(1);
            return true;
        }
        if (key == com.monmmo.d.a.c) {
            this.b(-1);
            return true;
        }
        if (key == com.monmmo.d.a.d) {
            this.b(1);
            return true;
        }
        if (key == com.monmmo.d.a.h || key == com.monmmo.d.a.i) {
            if (down) {
                this.a(key == com.monmmo.d.a.h ? c.a : c.b);
            }
            return down;
        }
        if (key == com.monmmo.d.a.e) {
            if (down) {
                if (this.selected == null) {
                    this.g(0);
                } else {
                    this.x();
                }
            }
            return down;
        }
        if (key == com.monmmo.d.a.f) {
            if (!down || this.selected == null) {
                return false;
            }
            this.H();
            return true;
        }
        return false;
    }

    @Override
    public boolean c(int n2) {
        if (this.asking != null) {
            if (n2 == 111) {
                this.A();
                return true;
            }
            return false;
        }
        if (n2 == 45) {
            this.a(c.a);
            return true;
        }
        if (n2 == 33) {
            this.a(c.b);
            return true;
        }
        return false;
    }

    @Override
    public void m() {
        this.tab = c.a;
        this.H();
        this.asking = null;
        this.confirmFocus = false;
        this.msg = null;
        this.staleMsg = null;
        this.scroll.b();
        // The shop asks for an item's display name by id (Integer -> String) when it builds
        // its trade messages, e.g. after a purchase. Not a String callback.
        Function1 itemName = o2 -> this.items.f(((Number)o2).intValue());
        this.shop.a(itemName);
        System.out.println((Object)("mart panel (fluidity): OPEN -- " + this.shop.h()));
    }

    @Override
    public void e() {
        this.asking = null;
        this.confirmFocus = false;
        this.I();
        this.hits.a();
        System.out.println((Object)"mart panel (fluidity): closed locally -- the server's session ends on the next step");
    }

    private static final long K() {
        return System.nanoTime() / 1000000L;
    }

    static {
        STRINGS = CollectionsKt.listOf((Object[])new String[]{"Poké Mart", "The shop is closed.", "In bag: ", "Total", "Sold out", "Close", "Price each", "Money after purchase", "Money after sale"});
    }

    /* ------------------------------------------------------------------ compile-time stand-ins (client's own classes ship) */

    public static final class a {
        private final c a;
        private final he.c b;
        private final he.d c;
        private final int d;

        public a(c c2, he.c c3, he.d d2, int n2) {
            this.a = c2;
            this.b = c3;
            this.c = d2;
            this.d = n2;
        }

        public final c a() {
            return this.a;
        }

        public final he.c b() {
            return this.b;
        }

        public final he.d c() {
            return this.c;
        }

        public final int d() {
            return this.d;
        }

        public final int e() {
            if (this.b != null) {
                return this.b.a();
            }
            return this.c != null ? this.c.b() : 0;
        }
    }

    public static final class b {
        public b(DefaultConstructorMarker marker) {
        }

        public final String a(int n2) {
            return String.valueOf(n2);
        }
    }

    public static enum c {
        a,
        b;

        public final String a() {
            return null;
        }

        public final String b() {
            return null;
        }
    }
}
