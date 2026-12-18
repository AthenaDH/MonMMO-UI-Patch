/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.TextureRegion
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.client.ab.gv;
import com.monmmo.client.v.d;
import com.monmmo.client.v.e;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.ak;
import com.monmmo.client.z.g.bc;
import com.monmmo.client.z.g.cd;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.ec;
import com.monmmo.client.z.g.ed;
import com.monmmo.client.z.g.eu;
import com.monmmo.client.z.l;
import com.monmmo.client.z.m;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class bi {
    public static final a a = new a(null);
    private final gv b;
    private final d c;
    private final m d;
    private final b e;
    private boolean f;
    private com.monmmo.client.z.l.a g;
    private float h;
    private bs i;
    private db j;
    private ed.b k;
    private List l;
    private com.monmmo.client.z.l.a m;
    private com.monmmo.client.z.l.a n;
    private eu.a o;
    private boolean p;
    private eu.d q;
    private List r;
    private com.monmmo.client.z.l.a s;
    private final bc t;
    private final HashMap u;
    private static final List v;
    private static final float[] w;
    private static final float[] x;
    private static final float[] y;
    private static final List z;

    public bi(gv gv2, d d2, m m2, b b2) {
        Intrinsics.checkNotNullParameter((Object)gv2, (String)"");
        Intrinsics.checkNotNullParameter((Object)d2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        this.b = gv2;
        this.c = d2;
        this.d = m2;
        this.e = b2;
        this.i = new bs();
        this.j = db.a.a();
        this.l = CollectionsKt.emptyList();
        this.r = CollectionsKt.emptyList();
        this.t = new bc();
        this.u = new HashMap();
        da.registerLinkPartyHost(this);
    }

    public final boolean isSelfLeader() {
        return this.b.c() && this.b.d() == this.e.a();
    }

    public final List getJoinedPartyMembers() {
        List all = this.c();
        if (all.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList others = new ArrayList(all.size());
        for (Object item : all) {
            c row = (c)item;
            if (!row.f()) {
                others.add(row);
            }
        }
        return others;
    }

    public final Texture resolvePokemonTexture(e.c slot) {
        if (slot == null) {
            return null;
        }
        if (slot.d()) {
            return this.d.a(0, false);
        }
        return slot.a() <= 0 ? null : this.d.a(slot.a(), slot.b());
    }

    public final boolean isPokemonFainted(e.c slot) {
        return slot != null && slot.c();
    }

    public final boolean isPokemonShiny(e.c slot) {
        return slot != null && a.a(slot);
    }

    public final int getMemberRegion(long memberId) {
        gv.c member = this.b.a(memberId);
        return member != null ? member.d() : -1;
    }

    public final void openPartySettings() {
        this.e.d();
    }

    public final void openMemberActions(long memberId, com.monmmo.client.z.l.a rowRect) {
        if (rowRect != null) {
            this.e.a(memberId, rowRect);
        }
    }

    public final void a(boolean bl2) {
        this.f = bl2;
        if (!bl2) {
            this.d();
        }
    }

    public final com.monmmo.client.z.l.a a() {
        return this.g;
    }

    public final void a(com.monmmo.client.z.l.a a2) {
        this.g = a2;
    }

    public final void a(float f2) {
        this.h = f2;
    }

    public final void a(bs bs2) {
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        this.i = bs2;
    }

    public final void a(ed.b b2) {
        this.k = b2;
    }

    public final void a(List list) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.l = list;
    }

    public final com.monmmo.client.z.l.a b() {
        return this.n;
    }

    public final List c() {
        boolean bl2;
        gv.c c2;
        Object t2;
        Object object;
        boolean bl3;
        long l2;
        block11: {
            if (!this.b.c()) {
                return CollectionsKt.emptyList();
            }
            l2 = this.e.a();
            Iterable iterable = this.b.e();
            boolean bl4 = false;
            if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                bl3 = true;
            } else {
                for (Object t3 : iterable) {
                    object = (gv.c)t3;
                    boolean bl5 = false;
                    if (!(((gv.c)object).a() != l2)) continue;
                    bl3 = false;
                    break block11;
                }
                bl3 = true;
            }
        }
        if (bl3) {
            return CollectionsKt.emptyList();
        }
        long l3 = this.b.d();
        List object2 = this.b.e();
        Collection collection = new ArrayList();
        Iterator iterator = object2.iterator();
        while (iterator.hasNext()) {
            t2 = iterator.next();
            c2 = (gv.c)t2;
            if (!(c2.a() == l3)) continue;
            collection.add(t2);
        }
        List object22 = this.b.e();
        Collection collection2 = (List)collection;
        collection = new ArrayList();
        iterator = object22.iterator();
        while (iterator.hasNext()) {
            t2 = iterator.next();
            c2 = (gv.c)t2;
            if (!(c2.a() != l3)) continue;
            collection.add(t2);
        }
        List combined = CollectionsKt.plus((Collection)collection2, (Iterable)((List)collection));
        collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)combined, (int)10));
        iterator = combined.iterator();
        while (iterator.hasNext()) {
            List list;
            t2 = iterator.next();
            c2 = (gv.c)t2;
            collection2 = collection;
            boolean bl8 = c2.a() == l2;
            long l4 = c2.a();
            String string = c2.b();
            boolean bl9 = c2.a() == l3;
            boolean bl10 = bl8 || c2.c();
            if (!bl8 && c2.c()) {
                e.b b2 = this.c.a(c2.a());
                list = b2 != null ? b2.e() : null;
                if (list == null) {
                    list = CollectionsKt.emptyList();
                }
            } else {
                list = CollectionsKt.emptyList();
            }
            collection2.add(new c(l4, string, bl9, bl10, list, bl8));
        }
        return (List)collection;
    }

    public final TextureRegion a(c c2) {
        TextureRegion textureRegion;
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        if (c2.f()) {
            textureRegion = this.e.b();
        } else {
            e.b b2 = this.c.a(c2.a());
            if (b2 != null) {
                e.b b3 = b2;
                b b4 = this.e;
                e.b b5 = b3;
                boolean bl2 = false;
                textureRegion = b4.a(b5);
            } else {
                textureRegion = null;
            }
        }
        return textureRegion;
    }

    public final eu.d a(com.monmmo.client.z.l.a a2, boolean bl2, Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        da.registerLinkPartyHost(this);
        if (da.trainerBounds() != null) {
            this.d();
            return null;
        }
        if (!this.f) {
            this.d();
            return null;
        }
        this.p = bl2;
        List list = this.c();
        if (list.isEmpty()) {
            this.d();
            return null;
        }
        float f2 = eu.a.a(a2, this.g);
        List object3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)list, (int)10));
        for (Object item : list) {
            c row = (c)item;
            object3.add(new eu.b(((Number)function1.invoke((Object)row.b())).floatValue(), row.e().size(), row.d() ? 0.0f : ((Number)function1.invoke((Object)"offline")).floatValue(), row.f()));
        }
        eu.d dResult = this.e.c() ? null : eu.a.a(a2, f2, this.h, object3, bl2, true);
        if (dResult == null) {
            return this.a(a2, f2, bl2, list);
        }
        this.n = eu.a.a(a2, dResult, bl2);
        if (ed.a.a(ed.a.a(dResult.a(), dResult.a().d(), this.k, a2), this.l) == null) {
            this.h();
            return null;
        }
        this.o = null;
        this.q = dResult;
        this.m = dResult.a();
        this.s = eu.a.a(dResult, bl2);
        List slots = dResult.b();
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)slots, (int)10));
        for (Object sObj : slots) {
            eu.e e2 = (eu.e)sObj;
            collection.add((c)list.get(e2.l()));
        }
        this.r = (List)collection;
        return dResult;
    }

    private final eu.d a(com.monmmo.client.z.l.a a2, float f2, boolean bl2, List list) {
        eu.a a3 = eu.a.a(a2, f2, this.h, bl2);
        if (a3 == null) {
            bi bi2 = this;
            boolean bl3 = false;
            bi2.d();
            return null;
        }
        eu.a a4 = a3;
        this.n = eu.a.a(a4);
        if (ed.a.a(ed.a.a(a4.b(), a4.b().d(), this.k, a2), this.l) == null) {
            bi bi3 = this;
            boolean bl4 = false;
            bi3.h();
            return null;
        }
        this.h();
        this.o = a4;
        this.m = a4.b();
        Iterable iterable = list;
        bi bi4 = this;
        boolean bl5 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList();
        boolean bl6 = false;
        for (Object t2 : iterable2) {
            c c2 = (c)t2;
            boolean bl7 = false;
            if (!c2.f()) continue;
            collection.add(t2);
        }
        bi4.r = (List)collection;
        return null;
    }

    public final void d() {
        this.n = null;
        this.h();
    }

    private final void h() {
        this.m = null;
        this.o = null;
        this.q = null;
        this.s = null;
        this.r = CollectionsKt.emptyList();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean a(float f2, float f3) {
        if (!this.f) return false;
        com.monmmo.client.z.l.a a2 = this.m;
        if (a2 == null) return false;
        if (!a2.a(f2, f3)) return false;
        return true;
    }

    public final boolean b(float f2, float f3) {
        Object object;
        block18: {
            block17: {
                boolean bl2;
                block14: {
                    Object object2;
                    block16: {
                        block15: {
                            Object v1;
                            block13: {
                                if (!this.f) {
                                    return false;
                                }
                                object2 = this.q;
                                if (object2 == null || (object2 = ((eu.d)object2).b()) == null) break block15;
                                Iterable iterable2 = (Iterable)object2;
                                boolean bl3 = false;
                                for (Object t2 : iterable2) {
                                    eu.e e2 = (eu.e)t2;
                                    boolean bl4 = false;
                                    if (!e2.m()) continue;
                                    v1 = t2;
                                    break block13;
                                }
                                v1 = null;
                            }
                            if ((object2 = (eu.e)v1) != null) break block16;
                        }
                        return false;
                    }
                    object = object2;
                    if (!this.b.c()) break block17;
                    Iterable iterable = this.c();
                    boolean bl5 = false;
                    if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                        bl2 = true;
                    } else {
                        for (Object rowObj : iterable) {
                            c c2 = (c)rowObj;
                            boolean bl6 = false;
                            if (!c2.f()) continue;
                            bl2 = false;
                            break block14;
                        }
                        bl2 = true;
                    }
                }
                if (!bl2) break block18;
            }
            return false;
        }
        return eu.a.a((eu.e)object, this.p).a(f2, f3);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean c(float f2, float f3) {
        if (!this.f) return false;
        eu.a a2 = this.o;
        Object object = a2;
        if (a2 == null) return false;
        com.monmmo.client.z.l.a a3 = ((eu.a)object).b();
        object = a3;
        if (a3 == null) return false;
        if (!((com.monmmo.client.z.l.a)object).a(f2, f3)) return false;
        return true;
    }

    public final void e() {
        this.e.a(true);
        this.h();
    }

    public final void f() {
        this.e.a(false);
        this.h();
    }

    public final boolean d(float f2, float f3) {
        boolean bl2;
        long l2;
        int n2;
        eu.d d2;
        block17: {
            int n3;
            Object object;
            Object object2;
            Object object3;
            List list;
            block16: {
                block19: {
                    block18: {
                        if (!this.f) {
                            return false;
                        }
                        eu.d d3 = this.q;
                        if (d3 == null) {
                            return false;
                        }
                        d2 = d3;
                        if (!d2.a().a(f2, f3)) {
                            return false;
                        }
                        list = this.c();
                        if (list.isEmpty()) {
                            this.d();
                            return false;
                        }
                        if (d2.c().a(f2, f3)) break block18;
                        com.monmmo.client.z.l.a a2 = this.s;
                        boolean bl3 = a2 != null ? a2.a(f2, f3) : false;
                        if (!bl3) break block19;
                    }
                    this.e.d();
                    return true;
                }
                List eSlots = d2.b();
                int n4 = 0;
                Iterator eIt = eSlots.iterator();
                while (eIt.hasNext()) {
                    eu.e eSlot = (eu.e)eIt.next();
                    if (eSlot.b().a(f2, f3)) {
                        n3 = n4;
                        break block16;
                    }
                    ++n4;
                }
                n3 = -1;
            }
            n2 = n3;
            c c2 = (c)CollectionsKt.getOrNull((List)this.r, (int)n2);
            if (c2 == null) {
                return false;
            }
            if (c2.f()) {
                return true;
            }
            l2 = c2.a();
            if (list instanceof Collection && ((Collection)list).isEmpty()) {
                bl2 = true;
            } else {
                Iterator lIt = list.iterator();
                while (lIt.hasNext()) {
                    c c3 = (c)lIt.next();
                    if (!(c3.a() == l2)) continue;
                    bl2 = false;
                    break block17;
                }
                bl2 = true;
            }
        }
        if (bl2) {
            return false;
        }
        this.e.a(l2, ((eu.e)d2.b().get(n2)).b());
        return true;
    }

    public final void a(l l2, com.monmmo.client.z.l.a a2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        da.registerLinkPartyHost(this);
        if (da.trainerBounds() != null) {
            this.d();
            return;
        }
        eu.d d2 = this.a(a2, bl2, new Function1<String, Float>() {
            @Override
            public Float invoke(String s) {
                return bi.a(l2, bi.this, s);
            }
        });
        this.t.a();
        if (d2 == null) {
            eu.a a3 = this.o;
            if (a3 == null) {
                return;
            }
            eu.a a4 = a3;
            c c2 = (c)CollectionsKt.firstOrNull((List)this.r);
            if (c2 == null) {
                return;
            }
            c c3 = c2;
            this.a(l2, a4.a(), c3);
            return;
        }
        eu.c c4 = eu.a.a(bl2);
        Iterator iterator = ((Iterable)d2.b()).iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            int n3 = n2++;
            eu.e e2 = (eu.e)iterator.next();
            this.a(l2, e2, (c)this.r.get(n3), c4);
        }
        com.monmmo.client.z.l.a a5 = eu.a.a(d2, bl2);
        if (a5 != null) {
            com.monmmo.client.z.l.a a6 = a5;
            boolean bl3 = false;
            String string = "+" + ((eu.e)CollectionsKt.last((List)d2.b())).j();
            float f2 = this.j.H();
            this.a(l2, l2.a(string, a6.c(), f2), a6.a(), dj.a.a(l2, a6, f2), f2, this.i.g());
        }
        this.a(l2, d2.c());
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2) {
        float f2 = this.c(Math.min(a2.c(), Math.min(a2.d(), 28.0f)) - 2.0f);
        float f3 = this.c(a2.a() + (a2.c() - f2) / 2.0f);
        float f4 = this.c(a2.b() + (a2.d() - f2) / 2.0f);
        Color color = this.t.a(0.0f, 0.0f, 0.0f, 0.75f);
        for (Object pObj : z) {
            Pair pair = (Pair)pObj;
            float f5 = ((Number)pair.component1()).floatValue();
            float f6 = ((Number)pair.component2()).floatValue();
            ak.a.a(l2, new com.monmmo.client.z.l.a(f3 + f5, f4 + f6, f2, f2), color, color);
        }
        ak.a.a(l2, new com.monmmo.client.z.l.a(f3, f4, f2, f2), this.a(this.i.g(), 1.0f), color);
    }

    private final void a(l l2, Color color, float f2, float f3, float f4, float f5, float f6) {
        l2.b(color, f2 + f6, f3, f4 - 2.0f * f6, f5);
        l2.b(color, f2, f3 + f6, f6, f5 - 2.0f * f6);
        l2.b(color, f2 + f4 - f6, f3 + f6, f6, f5 - 2.0f * f6);
    }

    private final float b(float f2) {
        return this.c(f2);
    }

    private final void a(l l2, float f2, float f3, float f4) {
        Color color = this.t.a(0.0f, 0.0f, 0.0f, 0.75f);
        Color color2 = this.a(this.i.i(), 1.0f);
        float f5 = this.c(f2);
        float f6 = this.c(f3);
        TextureRegion textureRegion = ec.a.b();
        if (textureRegion == null) {
            float f7 = f4 * 0.7f;
            l2.b(color, f5 + (f4 - f7) / 2.0f - 1.0f, f6 + (f4 - f7) / 2.0f - 1.0f, f7 + 2.0f, f7 + 2.0f);
            l2.b(color2, f5 + (f4 - f7) / 2.0f, f6 + (f4 - f7) / 2.0f, f7, f7);
            return;
        }
        for (Object pObj : z) {
            Pair pair = (Pair)pObj;
            float f8 = ((Number)pair.component1()).floatValue();
            float f9 = ((Number)pair.component2()).floatValue();
            l2.a(textureRegion, f5 + f8, f6 + f9, f4, f4, color);
        }
        l2.a(textureRegion, f5, f6, f4, f4, color2);
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, c c2) {
        float f2 = this.j.H();
        TextureRegion textureRegion = this.a(c2);
        if (textureRegion != null) {
            Color color = c2.d() ? this.t.a(1.0f, 1.0f, 1.0f, 1.0f) : this.t.a(w[0], w[1], w[2], w[3]);
            l2.a(textureRegion, this.c(a2.a()), this.c(a2.b()), a2.c(), a2.d(), color);
            return;
        }
        float f3 = a2.c() * 0.15f;
        this.a(l2, this.t.a(0.0f, 0.0f, 0.0f, 0.75f), a2.a(), a2.b(), a2.c(), a2.d(), f3);
        float f4 = c2.d() ? 1.0f : w[3];
        this.a(l2, this.t.a(y[0], y[1], y[2], y[3] * f4), a2.a() + 1.0f, a2.b() + 1.0f, a2.c() - 2.0f, a2.d() - 2.0f, Math.max(f3 - 1.0f, 1.0f));
        String string = StringsKt.take((String)((Object)StringsKt.trim((CharSequence)c2.b())).toString(), (int)1).toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"");
        String string2 = string;
        if (((CharSequence)string2).length() > 0) {
            this.a(l2, string2, a2.a() + (a2.c() - l2.a(string2, f2)) / 2.0f, dj.a.a(l2, a2, f2), f2, c2.d() ? this.i.g() : this.i.h());
        }
    }

    private final void a(l l2, eu.e e2, c c2, eu.c c3) {
        float f2;
        float f3 = this.j.H();
        float f4 = dj.a.a(l2, e2.b(), f3);
        Color color = c2.d() ? this.i.g() : this.i.h();
        this.a(l2, e2.c(), c2);
        String string = l2.a(c2.b(), e2.e(), f3);
        this.a(l2, string, e2.d(), f4, f3, color);
        if (c2.c()) {
            float f5 = this.b(e2.f().c());
            f2 = Math.min(e2.d() + l2.a(string, f3) + c3.h() / 2.0f + 1.0f, e2.f().f() - f5 - 1.0f);
            this.a(l2, f2, e2.b().b() + (e2.b().d() - f5) / 2.0f, f5);
        }
        com.monmmo.client.z.l.a a2 = e2.g();
        if (a2 == null) {
            return;
        }
        com.monmmo.client.z.l.a a3 = a2;
        if (!c2.d()) {
            this.a(l2, l2.a("offline", a3.c(), f3), a3.a(), f4, f3, this.i.h());
            return;
        }
        f2 = e2.i();
        float f6 = this.c(e2.b().b() + (e2.b().d() - f2) / 2.0f + f2 * 0.12f);
        Iterator iterator = ((Iterable)CollectionsKt.take((Iterable)c2.e(), (int)e2.k())).iterator();
        int n2 = 0;
        while (iterator.hasNext()) {
            int n3 = n2++;
            e.c c4 = (e.c)iterator.next();
            float f7 = a3.a() + ((float)n3 + 0.5f) * e2.h();
            Texture texture = a.a(c4, new Function2<Integer, Boolean, Texture>() {
                @Override
                public Texture invoke(Integer n2, Boolean bl2) {
                    return bi.this.d.a(n2.intValue(), bl2.booleanValue());
                }
            });
            if (texture == null) {
                float f8 = this.c(f2 * 0.28f);
                Color colH = this.i.h();
                l2.b(this.t.a(0.0f, 0.0f, 0.0f, 0.75f), this.c(f7 - f8 / 2.0f) - 1.0f, this.c(e2.b().b() + (e2.b().d() - f8) / 2.0f) - 1.0f, f8 + 2.0f, f8 + 2.0f);
                l2.b(this.t.a(colH.r, colH.g, colH.b, 1.0f), this.c(f7 - f8 / 2.0f), this.c(e2.b().b() + (e2.b().d() - f8) / 2.0f), f8, f8);
            } else {
                Object object;
                Color color2 = c4.c() ? this.t.a(x[0], x[1], x[2], x[3]) : this.t.a(1.0f, 1.0f, 1.0f, 1.0f);
                l l3 = l2;
                HashMap cacheMap = this.u;
                Texture texture2 = texture;
                Object v2 = cacheMap.get(texture2);
                if (v2 == null) {
                    TextureRegion textureRegion = new TextureRegion(texture);
                    cacheMap.put(texture2, textureRegion);
                    object = textureRegion;
                } else {
                    object = v2;
                }
                l3.a((TextureRegion)object, this.c(f7 - f2 / 2.0f), f6, f2, f2, color2);
            }
            if (!a.a(c4)) continue;
            this.a(l2, a.a(f7, e2.h(), e2.b()), a.b(c4));
        }
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, float f2) {
        float f3 = this.j.H();
        float f4 = f3 * a2.d() / RangesKt.coerceAtLeast((float)l2.b(f3), (float)1.0f);
        Color color = cd.a.l();
        Color color2 = cd.a.k();
        cd.a.a(l2, this.c(a2.a() + 1.0f), this.c(a2.e()), f4, this.t.a(color.r, color.g, color.b, color.a * f2), this.t.a(color2.r, color2.g, color2.b, color2.a * f2));
    }

    private final void a(l l2, String string, float f2, float f3, float f4, Color color) {
        if (((CharSequence)string).length() == 0) {
            return;
        }
        l2.a(this.t.a(0.0f, 0.0f, 0.0f, 0.7f), string, f2 + 1.0f, f3 - 1.0f, f4);
        l2.a(this.a(color, 1.0f), string, f2, f3, f4);
    }

    private final Color a(Color color, float f2) {
        return this.t.a(color.r, color.g, color.b, color.a * f2);
    }

    private final float c(float f2) {
        return (float)Math.floor(f2 + 0.5f);
    }

    private static final float a(l l2, bi bi2, String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return l2.a(string, bi2.j.H());
    }

    static {
        Object[] objectArray = new String[]{"offline", "+"};
        v = CollectionsKt.listOf((Object[])objectArray);
        w = new float[]{0.62f, 0.62f, 0.66f, 0.7f};
        x = new float[]{0.62f, 0.62f, 0.68f, 0.6f};
        y = new float[]{0.34f, 0.4f, 0.52f, 0.95f};
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(0.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(1.0f)), TuplesKt.to((Object)Float.valueOf(0.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(1.0f)), TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(1.0f), (Object)Float.valueOf(-1.0f)), TuplesKt.to((Object)Float.valueOf(-1.0f), (Object)Float.valueOf(1.0f))};
        z = CollectionsKt.listOf((Object[])pairArray);
    }

    public static final class a {
        private a() {
        }

        public final Texture a(e.c c2, Function2 function2) {
            Intrinsics.checkNotNullParameter((Object)c2, (String)"");
            Intrinsics.checkNotNullParameter((Object)function2, (String)"");
            return c2.d() ? (Texture)function2.invoke((Object)0, (Object)false) : (c2.a() <= 0 ? null : (Texture)function2.invoke((Object)c2.a(), (Object)c2.b()));
        }

        public final boolean a(e.c c2) {
            Intrinsics.checkNotNullParameter((Object)c2, (String)"");
            return c2.b() && !c2.d();
        }

        public final float b(e.c c2) {
            Intrinsics.checkNotNullParameter((Object)c2, (String)"");
            return c2.c() ? this.a()[3] : 1.0f;
        }

        public final com.monmmo.client.z.l.a a(float f2, float f3, com.monmmo.client.z.l.a a2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            float f4 = a2.d() * 0.45f;
            return new com.monmmo.client.z.l.a(f2 - f3 / 2.0f, a2.e() - f4, f3 * 0.45f, f4);
        }

        public final float[] a() {
            return x;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static interface b {
        public long a();

        public TextureRegion a(e.b var1);

        public TextureRegion b();

        public boolean c();

        public void a(boolean var1);

        public void d();

        public void a(long var1, com.monmmo.client.z.l.a var3);
    }

    public static final class c {
        private final long a;
        private final String b;
        private final boolean c;
        private final boolean d;
        private final List e;
        private final boolean f;

        public c(long l2, String string, boolean bl2, boolean bl3, List list, boolean bl4) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            this.a = l2;
            this.b = string;
            this.c = bl2;
            this.d = bl3;
            this.e = list;
            this.f = bl4;
        }

        public final long a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }

        public final List e() {
            return this.e;
        }

        public final boolean f() {
            return this.f;
        }

        public String toString() {
            return "RowModel(id=" + this.a + ", name=" + this.b + ", leader=" + this.c + ", online=" + this.d + ", team=" + this.e + ", self=" + this.f + ")";
        }

        public int hashCode() {
            int n2 = Long.hashCode(this.a);
            n2 = n2 * 31 + this.b.hashCode();
            n2 = n2 * 31 + Boolean.hashCode(this.c);
            n2 = n2 * 31 + Boolean.hashCode(this.d);
            n2 = n2 * 31 + ((Object)this.e).hashCode();
            n2 = n2 * 31 + Boolean.hashCode(this.f);
            return n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof c)) {
                return false;
            }
            c c2 = (c)object;
            if (this.a != c2.a) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.b, (Object)c2.b)) {
                return false;
            }
            if (this.c != c2.c) {
                return false;
            }
            if (this.d != c2.d) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.e, (Object)c2.e)) {
                return false;
            }
            return this.f == c2.f;
        }
    }
}
