/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.monmmo.client.z.g.EncounterTracker
 *  com.monmmo.client.z.g.HudLayout
 *  com.monmmo.client.z.g.MinimapWidget
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.monmmo.client.aa;
import com.monmmo.client.ab.ab;
import com.monmmo.client.ab.bn;
import com.monmmo.client.ab.ce;
import com.monmmo.client.ab.dz;
import com.monmmo.client.ab.ei;
import com.monmmo.client.ab.kp;
import com.monmmo.client.ab.ks;
import com.monmmo.client.ab.sf;
import com.monmmo.client.v.e;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.EncounterTracker;
import com.monmmo.client.z.g.HudLayout;
import com.monmmo.client.z.g.MinimapWidget;
import com.monmmo.client.z.g.bi;
import com.monmmo.client.z.g.cs;
import com.monmmo.client.z.g.dd;
import com.monmmo.client.z.g.de;
import com.monmmo.client.z.g.dm;
import com.monmmo.client.z.g.dw;
import com.monmmo.client.z.g.dy;
import com.monmmo.client.z.g.eg;
import com.monmmo.client.z.h.t;
import com.monmmo.client.z.k;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.an;
import com.monmmo.client.z.m;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class dc {
    public static final a a = new a(null);
    private dd b;
    private de c;
    private final bs d;
    private boolean e;
    private boolean f;
    private b g;
    private final dy h;
    private l i;
    private final Color j;
    private final Color k;
    private final MinimapWidget minimap = new MinimapWidget();
    private float l;
    private float m;
    private float n;
    private float o;
    private com.monmmo.client.z.l.a p;
    private com.monmmo.client.z.l.a q;
    private static final Lazy r = LazyKt.lazy(dc::l);
    private static final List s;
    private static final String[][] TRAINER_BADGE_NAMES;
    private static volatile com.monmmo.client.z.l.a profileBarBounds;
    private static final com.monmmo.client.z.l.a[] badgeSlotBounds;
    private static volatile float lastHudVpW;
    private static volatile float lastHudVpH;
    private static volatile float lastPointerX;
    private static volatile float lastPointerY;
    private static volatile int hoveredBadgeIdx;
    private static volatile boolean barHovered;
    private static volatile boolean hudBkLookedUp;
    private static volatile Field hudBkField;
    private static volatile boolean hudCrLookedUp;
    private static volatile Method hudCrMethod;
    private static volatile bi linkPartyHost;
    private static volatile com.monmmo.client.z.l.a row0Bounds;
    private static volatile com.monmmo.client.z.l.a partyCogBounds;
    private static final List<PartyHitRow> partyHitRows;
    private final HashMap<Texture, TextureRegion> pokeIconRegions = new HashMap();

    public dc(bs bs2, dd dd2) {
        Intrinsics.checkNotNullParameter(bs2, "");
        Intrinsics.checkNotNullParameter(dd2, "");
        this.b = dd2;
        this.d = bs2;
        this.f = true;
        this.g = new b(null, null, 0, 0, 0, 0, 0, false, null, null, null, null, null, null, null, null, null, 131071, null);
        this.h = new dy("status-rail");
        this.j = new Color();
        this.k = new Color(0.0f, 0.0f, 0.0f, 0.7f);
        this.o = Float.MAX_VALUE;
    }

    public dc(bs bs2, dd dd2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        this(bs2, (n & 2) != 0 ? dd.a.a() : dd2);
    }

    public final void a(de de2) {
        this.c = de2;
    }

    private final bs i() {
        Object object = this.c;
        if (object == null || (object = ((de)object).a((de.b)de.b.b.a, this.d)) == null) {
            object = this.d;
        }
        return (bs)object;
    }

    private final dd j() {
        Object object = this.c;
        if (object == null || (object = ((de)object).a(de.b.b.a)) == null) {
            object = this.b;
        }
        return (dd)object;
    }

    public final void a(boolean bl) {
        this.e = bl;
        if (!bl) {
            this.p = null;
        }
    }

    public final boolean a() {
        return this.f;
    }

    public final void a(b b2) {
        Intrinsics.checkNotNullParameter(b2, "");
        this.g = b2;
    }

    public final int b() {
        return 2 + (this.g.n() != null ? 1 : 0) + (this.g.o() != null ? 1 : 0) + (this.g.q() != null ? 1 : 0) + this.g.p().size() + this.k().size() + (this.f && this.g.i().length() > 0 ? 1 : 0);
    }

    private final List k() {
        ArrayList<List<ei.a>> arrayList = new ArrayList<List<ei.a>>();
        for (Object o : this.g.p()) {
            ei.a a2 = (ei.a)o;
            List last = arrayList.isEmpty() ? null : (List)arrayList.get(arrayList.size() - 1);
            ei.a a3 = last != null ? (ei.a)last.get(last.size() - 1) : null;
            if (a3 != null && Intrinsics.areEqual(a3.b(), a2.b()) && a3.c() == a2.c()) {
                last.add(a2);
                continue;
            }
            ArrayList<ei.a> grp = new ArrayList<ei.a>();
            grp.add(a2);
            arrayList.add(grp);
        }
        return arrayList;
    }

    public final float c() {
        return this.j().f() * 0.62f;
    }

    public final List a(LocalTime localTime, LocalDate localDate) {
        String string;
        Object object;
        Object object2;
        String string2;
        String string3;
        ArrayList<c> arrayList;
        Object object3;
        boolean bl;
        String string4;
        String string5;
        int n;
        Object object4;
        Object object5;
        Object object6;
        ArrayList<c> arrayList2;
        b b2;
        block20: {
            block19: {
                ArrayList<c> arrayList3;
                String string6;
                block18: {
                    block17: {
                        Intrinsics.checkNotNullParameter(localTime, "");
                        Intrinsics.checkNotNullParameter(localDate, "");
                        b2 = this.g;
                        arrayList2 = new ArrayList<c>(5);
                        object6 = arrayList2;
                        object5 = b2.a();
                        if (object5 == null) {
                            object5 = "--";
                        }
                        if ((object4 = b2.b()) == null) break block17;
                        int n2 = ((Number)object4).intValue();
                        string6 = (String)object5;
                        arrayList3 = (ArrayList<c>)object6;
                        n = 0;
                        string5 = com.monmmo.client.z.m.b.a(com.monmmo.client.z.m.b.a, n2, false, 2, null);
                        object6 = arrayList3;
                        object5 = string6;
                        String string7 = string5;
                        object4 = string7;
                        if (string7 != null) break block18;
                    }
                    object4 = "--";
                }
                string4 = null;
                int n3 = 32;
                bl = false;
                float f = this.j().G();
                Color color = b2.b() != null ? new Color(1.0f, 0.855f, 0.408f, 1.0f) : this.i().h();
                object3 = b2.a() != null ? this.i().g() : this.i().h();
                Object object7 = object4;
                String string8 = (String)object5;
                ((ArrayList)object6).add(new c(string8, (String)object7, (Color)object3, color, f, bl, n3, (DefaultConstructorMarker)((Object)string4)));
                arrayList2.add(new c(this.d(), (String)(b2.h() ? "(" + b2.f() + "," + b2.g() + ")" : ""), b2.c() >= 0 ? this.i().g() : this.i().h(), this.i().h(), this.j().G(), false, 32, null));
                arrayList = arrayList2;
                string3 = a.a(localTime);
                string2 = a.a(localTime, b2.l());
                object2 = b2.l();
                if (object2 == null) break block19;
                object = object2;
                List list = s;
                n = ((Number)object).intValue();
                string5 = string2;
                string6 = string3;
                arrayList3 = arrayList;
                boolean bl2 = false;
                String string9 = (String)CollectionsKt.getOrNull(list, n);
                arrayList = arrayList3;
                string3 = string6;
                string2 = string5;
                String string10 = string9;
                object2 = string10;
                if (string10 != null) break block20;
            }
            object2 = a.a(localDate);
        }
        string5 = null;
        n = 32;
        boolean bl3 = false;
        float f = this.j().H();
        object4 = this.i().h();
        object5 = this.i().h();
        object6 = "";
        string4 = string3 + "  \u00b7  " + string2 + "  \u00b7  " + (String)object2;
        arrayList.add(new c(string4, (String)object6, (Color)object5, (Color)object4, f, bl3, n, (DefaultConstructorMarker)((Object)string5)));
        String string11 = b2.n();
        if (string11 != null) {
            object = string11;
            bl = false;
            arrayList2.add(new c((String)object, "", this.i().i(), this.i().h(), this.j().H(), false, 32, null));
        }
        if ((string = b2.q()) != null) {
            arrayList2.add(new c(string, "", this.i().i(), this.i().h(), this.j().H(), false, 32, null));
        }
        String safari = b2.o();
        if (safari != null) {
            arrayList2.add(new c(safari, "", this.i().i(), this.i().h(), this.j().H(), false, 32, null));
        }
        for (Object grpObj : this.k()) {
            List list = (List)grpObj;
            for (Object ao : list) {
                arrayList2.add(new c(((ei.a)ao).a(), "", this.i().h(), this.i().h(), this.j().H(), false, 32, null));
            }
            ei.a first = (ei.a)list.get(0);
            Color color4;
            switch (WhenMappings.a[first.c().ordinal()]) {
                case 1: { color4 = this.i().m(); break; }
                case 2: { color4 = this.i().i(); break; }
                case 3: { color4 = this.i().g(); break; }
                case 4: { color4 = this.i().h(); break; }
                default: throw new NoWhenBranchMatchedException();
            }
            arrayList2.add(new c("  " + first.b(), "", color4, this.i().h(), this.j().H(), false, 32, null));
        }
        if (this.f && b2.i().length() > 0) {
            arrayList2.add(new c(b2.i(), "", this.i().h(), this.i().h(), this.j().H(), true));
        }
        return arrayList2;
    }

    public final String d() {
        b b2 = this.g;
        boolean bl = false;
        String string = a.a(b2.c(), b2.d(), b2.e(), b2.m());
        if (string == null) {
            string = "--";
        }
        return string;
    }

    public final void a(Function2 function2, LocalTime localTime, LocalDate localDate) {
        Intrinsics.checkNotNullParameter(function2, "");
        Intrinsics.checkNotNullParameter(localTime, "");
        Intrinsics.checkNotNullParameter(localDate, "");
        List list = this.a(localTime, localDate);
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 46.0f;
        for (int i = 0; i < list.size(); ++i) {
            c c2 = (c)list.get(i);
            float f5 = ((Number)function2.invoke(c2.a(), Float.valueOf(c2.e()))).floatValue();
            if (c2.f()) {
                f5 = RangesKt.coerceAtMost(f5, 520.0f);
            }
            if (i == 0) {
                f5 += f4;
            }
            if (c2.b().length() == 0) {
                f3 = Math.max(f3, f5);
                continue;
            }
            f = Math.max(f, f5);
            f2 = Math.max(f2, ((Number)function2.invoke(c2.b(), Float.valueOf(c2.e()))).floatValue());
        }
        float f6 = RangesKt.coerceAtLeast(this.o - 4.0f, 0.0f);
        if (f + 18.0f + f2 > f6) {
            f = RangesKt.coerceAtLeast(f6 - 18.0f - f2, 0.0f);
        }
        this.l = f;
        this.m = f2;
        this.n = Math.min(f3, f6);
    }

    public final void a(float f) {
        this.o = f;
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        float f;
        Intrinsics.checkNotNullParameter(a2, "");
        float f2 = HudLayout.getScale((String)"trainer");
        float f3 = this.c() * f2;
        float f4 = Math.max(46.0f * f2, f3 + 18.0f * f2);
        List list = dc.resolveJoinedPartyMembers();
        boolean bl = !list.isEmpty();
        float f5 = bl ? 22.0f * f2 : 0.0f;
        float f6 = bl && linkPartyHost != null && linkPartyHost.isSelfLeader() ? 14.0f * f2 : 0.0f;
        float f7 = 28.0f * f2;
        float f8 = bl ? ((float)list.size() * (MEMBER_CARD_H + MEMBER_CARD_GAP)) * f2 : 0.0f;
        float f9 = f4 + f8;
        float f10 = RangesKt.coerceIn(f4 - 22.0f * f2, 16.0f * f2, 20.0f * f2);
        int nb = dc.badgeSlotCount();
        float f11 = (float)nb * f10 + (float)(nb - 1) * (3.0f * f2);
        float f12 = f4 - 12.0f * f2;
        float f13 = 41.0f * f2 + f12 + Math.max(this.l * f2, 52.0f * f2) + f6 + f11 + (this.m > 0.0f ? 14.0f * f2 + this.m * f2 : 0.0f) + f5;
        if (bl) {
            f = 274.0f * f2;
            f13 = Math.max(f13, f);
        }
        f = Math.max(300.0f, a2.c() * 0.72f);
        float f14 = Math.min(f, Math.max(296.0f * f2, f13));
        return HudLayout.placeScalable((String)"trainer", (com.monmmo.client.z.l.a)new com.monmmo.client.z.l.a(14.0f, a2.e() - 30.0f - f9, f14, f9), (float)a2.c(), (float)a2.d());
    }

    public final com.monmmo.client.z.l.a e() {
        return this.p;
    }

    public final com.monmmo.client.z.l.a f() {
        return this.q;
    }

    public final void b(com.monmmo.client.z.l.a a2) {
        this.q = a2;
    }

    public final void g() {
        this.h.dispose();
        this.minimap.dispose();
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera) {
        Color color;
        Object object;
        Color color2;
        float f2;
        Object object2;
        boolean bl;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        com.monmmo.client.z.l.a a2;
        LocalDate localDate;
        Intrinsics.checkNotNullParameter(shapeRenderer, "");
        Intrinsics.checkNotNullParameter(spriteBatch, "");
        Intrinsics.checkNotNullParameter(bitmapFont, "");
        Intrinsics.checkNotNullParameter(orthographicCamera, "");
        if (!this.e) {
            this.p = null;
            dc.clearHudBounds();
            MinimapWidget.clearActiveBounds();
            return;
        }
        l l2 = this.i;
        if (l2 == null) {
            this.i = l2 = new l(bitmapFont);
        }
        lastHudVpW = orthographicCamera.viewportWidth;
        lastHudVpH = orthographicCamera.viewportHeight;
        if (Gdx.input != null && Gdx.graphics != null && Gdx.graphics.getWidth() > 0 && Gdx.graphics.getHeight() > 0) {
            lastPointerX = (float)Gdx.input.getX() * (orthographicCamera.viewportWidth / (float)Gdx.graphics.getWidth());
            lastPointerY = ((float)Gdx.graphics.getHeight() - (float)Gdx.input.getY()) * (orthographicCamera.viewportHeight / (float)Gdx.graphics.getHeight());
        }
        if (EncounterTracker.shouldHideHudForBattle()) {
            this.p = null;
            dc.clearHudBounds();
            MinimapWidget.clearActiveBounds();
            EncounterTracker.renderBattleToggleBar((l)l2, (float)this.j().H(), (float)orthographicCamera.viewportWidth, (float)orthographicCamera.viewportHeight, (float)lastPointerX, (float)lastPointerY);
            l2.a(shapeRenderer, spriteBatch, orthographicCamera);
            return;
        }
        LocalTime localTime = this.g.j();
        if (localTime == null) {
            localTime = LocalTime.now();
        }
        if ((localDate = this.g.k()) == null) {
            localDate = LocalDate.now();
        }
        Intrinsics.checkNotNull(localTime);
        Intrinsics.checkNotNull(localDate);
        float f12 = HudLayout.getScale((String)"trainer");
        float f13 = this.j().G() * f12;
        String string = this.g.a() != null ? this.g.a() : "--";
        String string2 = this.g.b() != null ? com.monmmo.client.z.m.b.a(com.monmmo.client.z.m.b.a, this.g.b(), false, 2, null) : "";
        this.l = Math.min(130.0f, l2.a(string, this.j().G()));
        this.m = !string2.isEmpty() ? l2.a(string2, this.j().G()) : 0.0f;
        this.n = 0.0f;
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight);
        com.monmmo.client.z.l.a a4 = this.a(a3);
        if (!HudLayout.hasPosition((String)"trainer") && !a.a(a4, this.q)) {
            this.p = null;
            dc.clearHudBounds();
            this.minimap.render(l2, this.g, this.j(), orthographicCamera.viewportWidth, orthographicCamera.viewportHeight, this.q, localTime, localDate);
            l2.a(shapeRenderer, spriteBatch, orthographicCamera);
            return;
        }
        this.p = a4;
        profileBarBounds = a4;
        barHovered = lastPointerX >= 0.0f && a4.a(lastPointerX, lastPointerY);
        List list = dc.resolveJoinedPartyMembers();
        bi bi2 = linkPartyHost;
        boolean bl2 = bi2 != null && !list.isEmpty();
        float f14 = this.c() * f12;
        float f15 = Math.min(a4.d(), Math.max(46.0f * f12, f14 + 18.0f * f12));
        row0Bounds = a2 = new com.monmmo.client.z.l.a(a4.a(), a4.e() - f15, a4.c(), f15);
        Color color3 = new Color(0.082f, 0.098f, 0.18f, 0.9f);
        Color color4 = barHovered ? new Color(0.741f, 0.604f, 1.0f, 0.95f) : new Color(0.475f, 0.498f, 0.627f, 0.85f);
        Color color5 = new Color(0.243f, 0.192f, 0.408f, 0.94f);
        Color color6 = new Color(0.741f, 0.604f, 1.0f, 1.0f);
        Color color7 = this.g.a() != null ? this.i().g() : this.i().h();
        Color color8 = this.g.b() != null ? new Color(1.0f, 0.855f, 0.408f, 1.0f) : this.i().h();
        com.monmmo.client.z.l.a barBg = bl2 ? a2 : a4;
        l2.a(color3, color4, barBg.a(), barBg.b(), barBg.c(), barBg.d(), 12.0f, 1.3f);
        float f16 = a2.d() - 12.0f * f12;
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a2.a() + 8.0f * f12, a2.b() + 6.0f * f12, f16, f16);
        l2.a(color5, color6, a5.a(), a5.b(), a5.c(), a5.d(), 8.0f, 1.2f);
        TextureRegion textureRegion = this.playerPortrait();
        if (textureRegion != null && textureRegion.getRegionWidth() > 0 && textureRegion.getRegionHeight() > 0) {
            f11 = Math.max(4.0f, f16 - 4.0f * f12);
            f10 = textureRegion.getRegionWidth();
            f9 = textureRegion.getRegionHeight();
            f8 = Math.min(f11 / f10, f11 / f9);
            float f17 = f10 * f8;
            f7 = f9 * f8;
            l2.a(textureRegion, a5.a() + (a5.c() - f17) / 2.0f, a5.b() + (a5.d() - f7) / 2.0f, f17, f7);
        } else {
            String string3 = string.length() > 0 ? String.valueOf(Character.toUpperCase(string.charAt(0))) : "T";
            l2.c(this.i().g(), string3, a5.a() + a5.c() / 2.0f, dm.a.a(l2, a5, f13), f13);
        }
        f11 = RangesKt.coerceIn(a2.d() - 22.0f * f12, 16.0f * f12, 20.0f * f12);
        f10 = 3.0f * f12;
        int nb = dc.badgeSlotCount();
        f9 = (float)nb * f11 + (float)(nb - 1) * f10;
        f8 = bl2 ? 22.0f * f12 : 0.0f;
        boolean bl3 = bl2 && bi2.isSelfLeader();
        f7 = bl3 ? 14.0f * f12 : 0.0f;
        float f18 = a2.f() - 12.0f * f12 - f8;
        float f19 = !string2.isEmpty() ? this.m * f12 + 14.0f * f12 : 0.0f;
        float f20 = a5.f() + 9.0f * f12;
        float f21 = RangesKt.coerceAtLeast(f18 - f19 - f9 - 12.0f * f12 - f7 - f20, 28.0f);
        String string4 = l2.a(string, f21, f13);
        float f22 = Math.min(f21, l2.a(string4, f13));
        float f23 = dm.a.a(l2, a2, f13);
        l2.a(color7, string4, f20, f23, f13);
        float f24 = f20 + f22;
        if (bl3) {
            f6 = 12.0f * f12;
            f5 = f24 + 4.0f * f12;
            f4 = a2.b() + (a2.d() - f6) * 0.5f;
            dc.drawLeaderStar(l2, f5, f4, f6, color8, f13);
            f24 = f5 + f6;
        }
        if ((f6 = f24 + (bl3 ? 8.0f : 12.0f) * f12) + f9 > (f5 = f18 - f19)) {
            f6 = Math.max(f24 + 6.0f * f12, f5 - f9);
        }
        f4 = a2.b() + (a2.d() - f11) * 0.5f;
        an an2 = dc.resolveHudTrainer();
        int n = an2 != null && an2.c() >= 0 ? an2.c() : 0;
        List list2 = an2 != null ? an2.h(n) : null;
        m m2 = dc.resolveHudTables();
        Color color9 = new Color(0.03f, 0.04f, 0.09f, 0.52f);
        Color color10 = new Color(0.055f, 0.068f, 0.135f, 0.58f);
        Color color11 = new Color(0.34f, 0.375f, 0.52f, 0.4f);
        Color color12 = new Color(0.243f, 0.192f, 0.408f, 0.72f);
        Color color13 = new Color(0.741f, 0.604f, 1.0f, 0.92f);
        int n2 = -1;
        for (int i2 = 0; i2 < nb; ++i2) {
            boolean bl4;
            com.monmmo.client.z.l.a a6;
            f3 = f6 + (float)i2 * (f11 + f10);
            dc.badgeSlotBounds[i2] = a6 = new com.monmmo.client.z.l.a(f3 - 1.5f, f4 - 1.5f, f11 + 3.0f, f11 + 3.0f);
            boolean bl5 = bl4 = lastPointerX >= 0.0f && a6.a(lastPointerX, lastPointerY);
            if (bl4) {
                n2 = i2;
            }
            boolean bl6 = bl = list2 != null && i2 < list2.size() && Boolean.TRUE.equals(list2.get(i2));
            if (bl4) {
                l2.a(color12, color13, a6.a(), a6.b(), a6.c(), a6.d(), 5.0f, 1.0f);
            } else if (!bl) {
                l2.a(color10, color11, f3 - 1.0f, f4 - 1.0f, f11 + 2.0f, f11 + 2.0f, 5.0f, 0.8f);
            }
            Object object3 = object2 = m2 != null ? m2.b(n, i2) : null;
            if (object2 != null) {
                if (bl) {
                    l2.b((Texture)object2, f3, f4, f11, f11);
                    continue;
                }
                l2.a(new TextureRegion((Texture)object2), f3, f4, f11, f11, color9);
                continue;
            }
            f2 = f13 * 0.72f;
            l2.c(bl ? color8 : this.i().h(), String.valueOf(i2 + 1), f3 + f11 * 0.5f, dm.a.a(l2, a6, f2), f2);
        }
        hoveredBadgeIdx = n2;
        if (!string2.isEmpty()) {
            l2.b(color8, string2, f18, f23, f13);
        }
        if (bl2) {
            com.monmmo.client.z.l.a a7;
            float f25 = 18.0f * f12;
            f3 = a2.f() - 9.0f * f12 - f25;
            float f26 = a2.b() + (a2.d() - f25) * 0.5f;
            partyCogBounds = a7 = new com.monmmo.client.z.l.a(f3, f26, f25, f25);
            boolean bl7 = bl = lastPointerX >= 0.0f && a7.a(lastPointerX, lastPointerY);
            if (bl) {
                l2.a(color12, color13, a7.a(), a7.b(), a7.c(), a7.d(), 5.0f, 1.0f);
            }
            object2 = eg.a.a();
            f2 = 14.0f * f12;
            if (object2 != null) {
                color2 = bl ? color8 : new Color(0.84f, 0.87f, 0.96f, 0.9f);
                l2.a((TextureRegion)object2, f3 + (f25 - f2) * 0.5f, f26 + (f25 - f2) * 0.5f, f2, f2, color2);
            } else {
                float f27 = f13 * 0.85f;
                l2.c(bl ? color8 : color7, "*", f3 + f25 * 0.5f, dm.a.a(l2, a7, f27), f27);
            }
        } else {
            partyCogBounds = null;
        }
        partyHitRows.clear();
        if (bl2) {
            dc.publishOwnBadges(bi2);
            // Each Link Party member gets a little window of their own under the trainer bar:
            // avatar, name, leader star / offline on top, and every Pokemon in its own slot below.
            float cardH = MEMBER_CARD_H * f12;
            float cardGap = MEMBER_CARD_GAP * f12;
            float tile = 22.0f * f12;
            float tileGap = 3.0f * f12;
            float av = 18.0f * f12;
            f2 = RangesKt.coerceIn(this.j().H() * 0.94f * f12, 0.62f, 1.35f);
            color2 = new Color(0.145f, 0.165f, 0.285f, 0.92f);
            object = new Color(0.475f, 0.498f, 0.627f, 0.72f);
            color = new Color(0.243f, 0.192f, 0.408f, 0.42f);
            Color color14 = new Color(0.741f, 0.604f, 1.0f, 0.68f);
            Color color15 = this.i().h();
            Color tileFill = new Color(0.055f, 0.068f, 0.135f, 0.72f);
            Color tileEdge = new Color(0.34f, 0.375f, 0.52f, 0.55f);
            for (int i3 = 0; i3 < list.size(); ++i3) {
                bi.c c2 = (bi.c)list.get(i3);
                float cy0 = a2.b() - cardGap - (float)(i3 + 1) * cardH - (float)i3 * cardGap;
                com.monmmo.client.z.l.a card = new com.monmmo.client.z.l.a(a4.a(), cy0, a4.c(), cardH);
                partyHitRows.add(new PartyHitRow(c2.a(), card));
                boolean hot = lastPointerX >= 0.0f && card.a(lastPointerX, lastPointerY);
                l2.a(hot ? new Color(0.133f, 0.153f, 0.267f, 0.92f) : color3, hot ? color14 : new Color(0.475f, 0.498f, 0.627f, 0.85f), card.a(), card.b(), card.c(), card.d(), 10.0f, 1.2f);
                boolean online = c2.d();
                float hx = card.a() + 9.0f * f12;
                float hy = card.e() - 6.0f * f12 - av;
                com.monmmo.client.z.l.a a9 = new com.monmmo.client.z.l.a(hx, hy, av, av);
                l2.a(color2, (Color)(c2.c() ? color8 : object), a9.a(), a9.b(), a9.c(), a9.d(), 5.0f, 1.0f);
                TextureRegion textureRegion2 = bi2.a(c2);
                String string5 = c2.b() != null ? c2.b() : "--";
                if (textureRegion2 != null && textureRegion2.getRegionWidth() > 0 && textureRegion2.getRegionHeight() > 0) {
                    float box = Math.max(4.0f, av - 3.0f * f12);
                    float k0 = Math.min(box / textureRegion2.getRegionWidth(), box / textureRegion2.getRegionHeight());
                    float tw = textureRegion2.getRegionWidth() * k0;
                    float th = textureRegion2.getRegionHeight() * k0;
                    l2.a(textureRegion2, hx + (av - tw) * 0.5f, hy + (av - th) * 0.5f, tw, th, online ? Color.WHITE : new Color(0.62f, 0.62f, 0.66f, 0.7f));
                } else {
                    String string7 = string5.length() > 0 ? String.valueOf(Character.toUpperCase(string5.charAt(0))) : "?";
                    l2.c(online ? color7 : color15, string7, hx + av * 0.5f, dm.a.a(l2, a9, f2 * 0.9f), f2 * 0.9f);
                }
                float nameX = a9.f() + 7.0f * f12;
                float offW = online ? 0.0f : l2.a("offline", f2 * 0.92f) + 8.0f * f12;
                float starW = c2.c() ? 15.0f * f12 : 0.0f;
                float nameRoom = RangesKt.coerceAtLeast(card.f() - 10.0f * f12 - offW - starW - nameX, 32.0f);
                String string8 = l2.a(string5, nameRoom, f2);
                float nameY = dm.a.a(l2, a9, f2);
                l2.a(online ? color7 : color15, string8, nameX, nameY, f2);
                if (c2.c()) {
                    float f43 = 11.0f * f12;
                    dc.drawLeaderStar(l2, nameX + Math.min(nameRoom, l2.a(string8, f2)) + 4.0f * f12, hy + (av - f43) * 0.5f, f43, color8, f2);
                }
                if (!online) {
                    l2.b(color15, "offline", card.f() - 10.0f * f12, nameY, f2 * 0.92f);
                }
                List team = c2.e();
                int count = team != null ? Math.min(6, team.size()) : 0;
                float ty = card.b() + 5.0f * f12;
                for (int i4 = 0; i4 < 6; ++i4) {
                    float tx = card.a() + 9.0f * f12 + (float)i4 * (tile + tileGap);
                    if (tx + tile > card.f() - 6.0f * f12) break;
                    l2.a(tileFill, tileEdge, tx, ty, tile, tile, 5.0f, 0.8f);
                    if (i4 >= count || !online) continue;
                    e.c c3 = (e.c)team.get(i4);
                    Texture texture = bi2.resolvePokemonTexture(c3);
                    boolean bl11 = bi2.isPokemonFainted(c3);
                    float ic = tile - 3.0f * f12;
                    float ix = tx + (tile - ic) * 0.5f;
                    float iy = ty + (tile - ic) * 0.5f;
                    if (texture != null) {
                        TextureRegion textureRegion3 = this.pokeIconRegions.get(texture);
                        if (textureRegion3 == null) {
                            textureRegion3 = new TextureRegion(texture);
                            this.pokeIconRegions.put(texture, textureRegion3);
                        }
                        l2.a(textureRegion3, ix, iy, ic, ic, bl11 ? new Color(0.58f, 0.58f, 0.64f, 0.56f) : Color.WHITE);
                    } else {
                        float f46 = Math.max(4.0f, ic * 0.34f);
                        l2.b(color10, ix + (ic - f46) * 0.5f, iy + (ic - f46) * 0.5f, f46, f46);
                    }
                    if (!bi2.isPokemonShiny(c3)) continue;
                    float f47 = Math.max(5.0f, 6.5f * f12);
                    TextureRegion star = eg.a.b();
                    if (star == null) continue;
                    l2.a(star, tx + 1.0f, ty + tile - f47 - 1.0f, f47, f47, bl11 ? new Color(1.0f, 0.85f, 0.41f, 0.55f) : color8);
                }
                dc.drawMemberBadges(l2, m2, com.monmmo.darkglass.BadgeRelay.get(c2.a()), card.a() + 9.0f * f12 + 6.0f * (tile + tileGap) + 6.0f * f12, card.f() - 9.0f * f12, ty, tile, f12, color9, color10, color11);
            }
        }
        HudLayout.drawControls((l)l2, (String)"trainer");
        if (n2 >= 0 && n2 < nb && badgeSlotBounds[n2] != null) {
            com.monmmo.client.z.l.a a10 = badgeSlotBounds[n2];
            boolean bl12 = list2 != null && n2 < list2.size() && Boolean.TRUE.equals(list2.get(n2));
            String string9 = dc.badgeName(n, n2);
            float f48 = RangesKt.coerceIn(this.j().H() * 0.9f, 0.68f, 0.86f);
            float f49 = l2.a(string9, f48) + 14.0f;
            float f50 = l2.a(f48) + 8.0f;
            f2 = RangesKt.coerceIn(a10.a() + a10.c() * 0.5f - f49 * 0.5f, 10.0f, Math.max(10.0f, orthographicCamera.viewportWidth - f49 - 10.0f));
            float f51 = a10.b() - f50 - 5.0f;
            object = new com.monmmo.client.z.l.a(f2, f51, f49, f50);
            l2.a(new Color(0.075f, 0.09f, 0.17f, 0.96f), color13, f2, f51, f49, f50, 6.0f, 1.1f);
            color = bl12 ? color8 : new Color(0.86f, 0.885f, 0.96f, 1.0f);
            l2.c(color, string9, f2 + f49 * 0.5f, dm.a.a(l2, (com.monmmo.client.z.l.a)object, f48), f48);
        }
        this.minimap.render(l2, this.g, this.j(), orthographicCamera.viewportWidth, orthographicCamera.viewportHeight, this.q, localTime, localDate);
        EncounterTracker.render((l)l2, (float)this.j().H(), (float)orthographicCamera.viewportWidth, (float)orthographicCamera.viewportHeight, (float)lastPointerX, (float)lastPointerY);
        if (EncounterTracker.isBattleActive()) {
            EncounterTracker.renderBattleToggleBar((l)l2, (float)this.j().H(), (float)orthographicCamera.viewportWidth, (float)orthographicCamera.viewportHeight, (float)lastPointerX, (float)lastPointerY);
        }
        l2.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    private static long lastBadgePublish;

    /** Shares this player's badges (one bitmask per region) with Dark Glass party members through darkglass.nl. */
    private static void publishOwnBadges(bi bi2) {
        long now = System.currentTimeMillis();
        if (now - lastBadgePublish < 5000L) {
            return;
        }
        lastBadgePublish = now;
        try {
            long self = -1L;
            for (Object o : bi2.c()) {
                if (o instanceof bi.c && ((bi.c)o).f()) {
                    self = ((bi.c)o).a();
                    break;
                }
            }
            an an2 = dc.resolveHudTrainer();
            if (self <= 0L || an2 == null) {
                return;
            }
            int[] masks = new int[com.monmmo.darkglass.BadgeRelay.REGIONS];
            for (int r = 0; r < masks.length; ++r) {
                List list = an2.h(r);
                if (list == null) continue;
                for (int i = 0; i < list.size() && i < 31; ++i) {
                    if (Boolean.TRUE.equals(list.get(i))) {
                        masks[r] |= 1 << i;
                    }
                }
            }
            com.monmmo.darkglass.BadgeRelay.publish(self, an2.c(), masks);
        }
        catch (Throwable throwable) {
        }
    }

    /**
     * A party member's badges, right of their team: their current region's 8 (Johto: its 8 over Kanto's 8).
     * Empty slots when the member has no Dark Glass data (the game server does not send other players' badges).
     */
    private static void drawMemberBadges(l l2, m m2, int[] data, float x0, float x1, float y, float h, float f12, Color dim, Color slotFill, Color slotEdge) {
        // No relay data (member not on Dark Glass v1.6.6+, or not fetched yet): empty slots for the viewer's region.
        int region;
        if (data != null) {
            region = data[0];
        } else {
            an an2 = dc.resolveHudTrainer();
            region = an2 != null ? an2.c() : 0;
        }
        if (region < 0 || region >= com.monmmo.darkglass.BadgeRelay.REGIONS) {
            region = 0;
        }
        // Same look as the trainer bar's own badge row: one row of framed slots, dimmed badge when not earned.
        int nb = region == 4 ? 16 : 8;
        float gap = 3.0f * f12;
        float size = Math.min(h, 18.0f * f12);
        int rows = 1;
        if ((float)nb * size + (float)(nb - 1) * gap > x1 - x0) {
            size = (x1 - x0 - (float)(nb - 1) * gap) / (float)nb;
            if (size < 11.0f * f12 && nb > 8) {
                // too narrow for one row of 16: Johto over Kanto
                rows = 2;
                gap = 2.0f * f12;
                size = Math.min((h - gap) / 2.0f, (x1 - x0 - 7.0f * gap) / 8.0f);
            }
        }
        if (size < 6.0f) {
            return;
        }
        int perRow = nb / rows;
        float rowsH = (float)rows * size + (float)(rows - 1) * gap;
        for (int idx = 0; idx < nb; ++idx) {
            int row = idx / perRow;
            int col = idx % perRow;
            float bx = x1 - (float)perRow * size - (float)(perRow - 1) * gap + (float)col * (size + gap);
            float by = y + (h - rowsH) * 0.5f + (float)(rows - 1 - row) * (size + gap);
            boolean got = data != null && com.monmmo.darkglass.BadgeRelay.earned(data, region, idx);
            if (!got) {
                l2.a(slotFill, slotEdge, bx - 1.0f, by - 1.0f, size + 2.0f, size + 2.0f, 5.0f, 0.8f);
            }
            if (data == null) {
                continue;
            }
            Texture texture = null;
            try {
                texture = m2 != null ? m2.b(region, idx) : null;
            }
            catch (Throwable throwable) {
            }
            if (texture == null) {
                continue;
            }
            if (got) {
                l2.b(texture, bx, by, size, size);
            } else {
                l2.a(new TextureRegion(texture), bx, by, size, size, dim);
            }
        }
    }

    private static final float MEMBER_CARD_H = 52.0f;
    private static final float MEMBER_CARD_GAP = 6.0f;

    /** Badge slots for the trainer's current region: 8, or 16 for Johto (its 8 + Kanto's 8, as in HGSS). */
    private static int badgeSlotCount() {
        try {
            an an2 = dc.resolveHudTrainer();
            if (an2 == null) {
                return 8;
            }
            List list = an2.h(an2.c() >= 0 ? an2.c() : 0);
            return list != null ? RangesKt.coerceIn(list.size(), 8, 16) : 8;
        }
        catch (Throwable throwable) {
            return 8;
        }
    }

    private static String badgeName(int region, int idx) {
        if (region == 4 && idx >= 8 && idx - 8 < TRAINER_BADGE_NAMES[0].length) {
            return TRAINER_BADGE_NAMES[0][idx - 8] + " Badge";
        }
        if (region >= 0 && region < TRAINER_BADGE_NAMES.length && idx < TRAINER_BADGE_NAMES[region].length) {
            return TRAINER_BADGE_NAMES[region][idx] + " Badge";
        }
        return "Badge " + (idx + 1);
    }

    public static com.monmmo.client.z.l.a trainerBounds() {
        return profileBarBounds;
    }

    public static void registerLinkPartyHost(bi bi2) {
        if (bi2 != null) {
            linkPartyHost = bi2;
        }
    }

    private static List resolveJoinedPartyMembers() {
        bi bi2 = linkPartyHost;
        if (bi2 == null || dc.isLinkPartyHiddenSetting()) {
            return Collections.emptyList();
        }
        try {
            List list = bi2.getJoinedPartyMembers();
            return list != null ? list : Collections.emptyList();
        }
        catch (Throwable throwable) {
            return Collections.emptyList();
        }
    }

    private static boolean isLinkPartyHiddenSetting() {
        try {
            Object object;
            ApplicationListener applicationListener;
            ApplicationListener applicationListener2 = applicationListener = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(applicationListener instanceof aa)) {
                return false;
            }
            if (!hudCrLookedUp) {
                hudCrLookedUp = true;
                try {
                    object = aa.class.getDeclaredMethod("ai", aa.class);
                    ((Method)object).setAccessible(true);
                    hudCrMethod = (Method)object;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            }
            if (hudCrMethod != null && (object = hudCrMethod.invoke(null, applicationListener)) instanceof cs) {
                return ((cs)object).r();
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return false;
    }

    private static void drawLeaderStar(l l2, float f2, float f3, float f4, Color color, float f5) {
        TextureRegion textureRegion = eg.a.b();
        if (textureRegion != null) {
            l2.a(textureRegion, f2, f3, f4, f4, color);
        } else {
            com.monmmo.client.z.l.a a2 = new com.monmmo.client.z.l.a(f2, f3, f4, f4);
            l2.c(color, "*", f2 + f4 * 0.5f, dm.a.a(l2, a2, f5 * 0.85f), f5 * 0.85f);
        }
    }

    public static void clearHudBounds() {
        HudLayout.hide((String)"trainer");
        EncounterTracker.clearHudBounds();
        profileBarBounds = null;
        row0Bounds = null;
        partyCogBounds = null;
        partyHitRows.clear();
        hoveredBadgeIdx = -1;
        barHovered = false;
        for (int i2 = 0; i2 < badgeSlotBounds.length; ++i2) {
            dc.badgeSlotBounds[i2] = null;
        }
    }

    public static boolean handleHudTouchDown(float f2, float f3, int n) {
        com.monmmo.client.z.l.a a2 = profileBarBounds;
        if (a2 == null || !a2.a(f2, f3)) {
            return false;
        }
        bi bi2 = linkPartyHost;
        if (bi2 != null && partyCogBounds != null && partyCogBounds.a(f2, f3)) {
            if (n == 0) {
                bi2.openPartySettings();
            }
            return true;
        }
        if (bi2 != null) {
            for (int i2 = 0; i2 < partyHitRows.size(); ++i2) {
                PartyHitRow partyHitRow = partyHitRows.get(i2);
                if (partyHitRow.rect == null || !partyHitRow.rect.a(f2, f3)) continue;
                if (n == 0 || n == 1) {
                    bi2.openMemberActions(partyHitRow.memberId, partyHitRow.rect);
                }
                return true;
            }
        }
        if (n != 0) {
            return true;
        }
        com.monmmo.client.z.l.a a3 = row0Bounds;
        if (a3 == null || a3.a(f2, f3)) {
            dc.openTrainerCard();
        }
        return true;
    }

    public static boolean handleHudMouseMoved(float f2, float f3) {
        lastPointerX = f2;
        lastPointerY = f3;
        com.monmmo.client.z.l.a a2 = profileBarBounds;
        return a2 != null && a2.a(f2, f3);
    }

    public static String seasonName(Integer n, LocalDate localDate) {
        String string;
        if (n != null && (string = (String)CollectionsKt.getOrNull(s, n)) != null) {
            return string;
        }
        return a.a(localDate != null ? localDate : LocalDate.now());
    }

    private static void openTrainerCard() {
        try {
            ApplicationListener applicationListener;
            ApplicationListener applicationListener2 = applicationListener = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(applicationListener instanceof aa)) {
                return;
            }
            aa aa2 = (aa)applicationListener;
            dw dw2 = aa.x(aa2);
            if (dw2 != null) {
                dw2.c("trainer", new com.monmmo.client.z.l.a(0.0f, 0.0f, lastHudVpW, lastHudVpH));
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static an resolveHudTrainer() {
        try {
            ApplicationListener applicationListener;
            ApplicationListener applicationListener2 = applicationListener = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(applicationListener instanceof aa)) {
                return null;
            }
            k k2 = aa.aa((aa)applicationListener);
            if (k2 == null) {
                return null;
            }
            return k2.d();
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static m resolveHudTables() {
        block6: {
            try {
                Object object;
                ApplicationListener applicationListener;
                ApplicationListener applicationListener2 = applicationListener = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
                if (!(applicationListener instanceof aa)) break block6;
                if (!hudBkLookedUp) {
                    hudBkLookedUp = true;
                    try {
                        object = aa.class.getDeclaredField("bx");
                        ((Field)object).setAccessible(true);
                        hudBkField = (Field)object;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                }
                if (hudBkField != null && (object = hudBkField.get(applicationListener)) instanceof m) {
                    return (m)object;
                }
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
        return MinimapWidget.getAssetTables();
    }

    private final TextureRegion playerPortrait() {
        try {
            ApplicationListener applicationListener;
            ApplicationListener applicationListener2 = applicationListener = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(applicationListener instanceof aa)) {
                return null;
            }
            aa aa2 = (aa)applicationListener;
            bn bn2 = aa.bS(aa2);
            if (bn2 == null) {
                bn2 = aa.cd(aa2);
            }
            if (bn2 == null) {
                ks ks2 = aa.O(aa2);
                ce ce2 = aa.R(aa2);
                if (ks2 != null && ce2 != null) {
                    bn2 = ks2.a(kp.a, ce2);
                }
            }
            if (bn2 == null) {
                return null;
            }
            return bn.a(bn2, dz.a, 0.0f, false, 0, 0, 24, null);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private final void a(l l2, String string, float f2, float f3, float f4) {
        if (string.length() == 0) {
            return;
        }
        l2.a(this.k, string, f2 + 1.0f, f3 - 1.0f, f4);
    }

    private static final Map l() {
        List list = t.a.a();
        boolean bl2 = false;
        int n2 = RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16);
        List list2 = list;
        LinkedHashMap linkedHashMap = new LinkedHashMap(n2);
        boolean bl3 = false;
        for (Object t2 : list2) {
            t.a a2 = (t.a)t2;
            LinkedHashMap linkedHashMap2 = linkedHashMap;
            boolean bl4 = false;
            linkedHashMap2.put(a2.a(), t2);
        }
        return linkedHashMap;
    }

    static {
        TRAINER_BADGE_NAMES = new String[][]{{"Boulder", "Cascade", "Thunder", "Rainbow", "Soul", "Marsh", "Volcano", "Earth"}, {"Stone", "Knuckle", "Dynamo", "Heat", "Balance", "Feather", "Mind", "Rain"}, {"Trio", "Basic", "Insect", "Bolt", "Quake", "Jet", "Freeze", "Legend"}, {"Coal", "Forest", "Cobble", "Fen", "Relic", "Mine", "Icicle", "Beacon"}, {"Zephyr", "Hive", "Plain", "Fog", "Storm", "Mineral", "Glacier", "Rising"}};
        badgeSlotBounds = new com.monmmo.client.z.l.a[16];
        lastHudVpW = 1280.0f;
        lastHudVpH = 720.0f;
        lastPointerX = -1.0f;
        lastPointerY = -1.0f;
        hoveredBadgeIdx = -1;
        barHovered = false;
        partyHitRows = new ArrayList<PartyHitRow>();
        String[] stringArray = new String[]{"Spring", "Summer", "Autumn", "Winter"};
        s = CollectionsKt.listOf(stringArray);
    }

    public static final class b {
        private final String a;
        private final Integer b;
        private final int c;
        private final int d;
        private final int e;
        private final int f;
        private final int g;
        private final boolean h;
        private final String i;
        private final LocalTime j;
        private final LocalDate k;
        private final Integer l;
        private final String m;
        private final String n;
        private final String o;
        private final List p;
        private final String q;

        public b(String string, Integer n, int n2, int n3, int n4, int n5, int n6, boolean bl, String string2, LocalTime localTime, LocalDate localDate, Integer n7, String string3, String string4, String string5, List list, String string6) {
            Intrinsics.checkNotNullParameter(string2, "");
            Intrinsics.checkNotNullParameter(list, "");
            this.a = string;
            this.b = n;
            this.c = n2;
            this.d = n3;
            this.e = n4;
            this.f = n5;
            this.g = n6;
            this.h = bl;
            this.i = string2;
            this.j = localTime;
            this.k = localDate;
            this.l = n7;
            this.m = string3;
            this.n = string4;
            this.o = string5;
            this.p = list;
            this.q = string6;
        }

        public /* synthetic */ b(String string, Integer n, int n2, int n3, int n4, int n5, int n6, boolean bl, String string2, LocalTime localTime, LocalDate localDate, Integer n7, String string3, String string4, String string5, List list, String string6, int n8, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n8 & 1) != 0) {
                string = null;
            }
            if ((n8 & 2) != 0) {
                n = null;
            }
            if ((n8 & 4) != 0) {
                n2 = -1;
            }
            if ((n8 & 8) != 0) {
                n3 = -1;
            }
            if ((n8 & 0x10) != 0) {
                n4 = -1;
            }
            if ((n8 & 0x20) != 0) {
                n5 = 0;
            }
            if ((n8 & 0x40) != 0) {
                n6 = 0;
            }
            if ((n8 & 0x80) != 0) {
                bl = false;
            }
            if ((n8 & 0x100) != 0) {
                string2 = "";
            }
            if ((n8 & 0x200) != 0) {
                localTime = null;
            }
            if ((n8 & 0x400) != 0) {
                localDate = null;
            }
            if ((n8 & 0x800) != 0) {
                n7 = null;
            }
            if ((n8 & 0x1000) != 0) {
                string3 = null;
            }
            if ((n8 & 0x2000) != 0) {
                string4 = null;
            }
            if ((n8 & 0x4000) != 0) {
                string5 = null;
            }
            if ((n8 & 0x8000) != 0) {
                list = CollectionsKt.emptyList();
            }
            if ((n8 & 0x10000) != 0) {
                string6 = null;
            }
            this(string, n, n2, n3, n4, n5, n6, bl, string2, localTime, localDate, n7, string3, string4, string5, list, string6);
        }

        public final String a() {
            return this.a;
        }

        public final Integer b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final int d() {
            return this.d;
        }

        public final int e() {
            return this.e;
        }

        public final int f() {
            return this.f;
        }

        public final int g() {
            return this.g;
        }

        public final boolean h() {
            return this.h;
        }

        public final String i() {
            return this.i;
        }

        public final LocalTime j() {
            return this.j;
        }

        public final LocalDate k() {
            return this.k;
        }

        public final Integer l() {
            return this.l;
        }

        public final String m() {
            return this.m;
        }

        public final String n() {
            return this.n;
        }

        public final String o() {
            return this.o;
        }

        public final List p() {
            return this.p;
        }

        public final String q() {
            return this.q;
        }

        public String toString() {
            return "Readout(name=" + this.a + ", money=" + this.b + ", region=" + this.c + ", bank=" + this.d + ", map=" + this.e + ", x=" + this.f + ", y=" + this.g + ", placed=" + this.h + ", debug=" + this.i + ", now=" + this.j + ", today=" + this.k + ", season=" + this.l + ", bakedPlace=" + this.m + ", repel=" + this.n + ", safari=" + this.o + ", fieldAbilities=" + this.p + ", lure=" + this.q + ")";
        }

        public int hashCode() {
            int n = this.a == null ? 0 : this.a.hashCode();
            n = n * 31 + (this.b == null ? 0 : ((Object)this.b).hashCode());
            n = n * 31 + Integer.hashCode(this.c);
            n = n * 31 + Integer.hashCode(this.d);
            n = n * 31 + Integer.hashCode(this.e);
            n = n * 31 + Integer.hashCode(this.f);
            n = n * 31 + Integer.hashCode(this.g);
            n = n * 31 + Boolean.hashCode(this.h);
            n = n * 31 + this.i.hashCode();
            n = n * 31 + (this.j == null ? 0 : this.j.hashCode());
            n = n * 31 + (this.k == null ? 0 : this.k.hashCode());
            n = n * 31 + (this.l == null ? 0 : ((Object)this.l).hashCode());
            n = n * 31 + (this.m == null ? 0 : this.m.hashCode());
            n = n * 31 + (this.n == null ? 0 : this.n.hashCode());
            n = n * 31 + (this.o == null ? 0 : this.o.hashCode());
            n = n * 31 + ((Object)this.p).hashCode();
            n = n * 31 + (this.q == null ? 0 : this.q.hashCode());
            return n;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof b)) {
                return false;
            }
            b b2 = (b)object;
            if (!Intrinsics.areEqual(this.a, b2.a)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.b, b2.b)) {
                return false;
            }
            if (this.c != b2.c) {
                return false;
            }
            if (this.d != b2.d) {
                return false;
            }
            if (this.e != b2.e) {
                return false;
            }
            if (this.f != b2.f) {
                return false;
            }
            if (this.g != b2.g) {
                return false;
            }
            if (this.h != b2.h) {
                return false;
            }
            if (!Intrinsics.areEqual(this.i, b2.i)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.j, b2.j)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.k, b2.k)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.l, b2.l)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.m, b2.m)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.n, b2.n)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.o, b2.o)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.p, b2.p)) {
                return false;
            }
            return Intrinsics.areEqual(this.q, b2.q);
        }

        public b() {
            this(null, null, 0, 0, 0, 0, 0, false, null, null, null, null, null, null, null, null, null, 131071, null);
        }
    }

    public static final class c {
        private final String a;
        private final String b;
        private final Color c;
        private final Color d;
        private final float e;
        private final boolean f;

        public c(String string, String string2, Color color, Color color2, float f, boolean bl) {
            Intrinsics.checkNotNullParameter(string, "");
            Intrinsics.checkNotNullParameter(string2, "");
            Intrinsics.checkNotNullParameter(color, "");
            Intrinsics.checkNotNullParameter(color2, "");
            this.a = string;
            this.b = string2;
            this.c = color;
            this.d = color2;
            this.e = f;
            this.f = bl;
        }

        public c(String string, String string2, Color color, Color color2, float f, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
            this(string, string2, color, color2, f, (n & 0x20) != 0 ? false : bl);
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final Color c() {
            return this.c;
        }

        public final Color d() {
            return this.d;
        }

        public final float e() {
            return this.e;
        }

        public final boolean f() {
            return this.f;
        }

        public String toString() {
            return "Row(left=" + this.a + ", right=" + this.b + ", leftTone=" + String.valueOf(this.c) + ", rightTone=" + String.valueOf(this.d) + ", scale=" + this.e + ", isDebug=" + this.f + ")";
        }

        public int hashCode() {
            int n = this.a.hashCode();
            n = n * 31 + this.b.hashCode();
            n = n * 31 + this.c.hashCode();
            n = n * 31 + this.d.hashCode();
            n = n * 31 + Float.hashCode(this.e);
            n = n * 31 + Boolean.hashCode(this.f);
            return n;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof c)) {
                return false;
            }
            c c2 = (c)object;
            if (!Intrinsics.areEqual(this.a, c2.a)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.b, c2.b)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.c, c2.c)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.d, c2.d)) {
                return false;
            }
            if (Float.compare(this.e, c2.e) != 0) {
                return false;
            }
            return this.f == c2.f;
        }
    }

    public static final class a {
        private a() {
        }

        public final boolean a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3) {
            Intrinsics.checkNotNullParameter(a2, "");
            return a3 == null || a2.f() <= a3.a() || a3.f() <= a2.a() || a2.e() <= a3.b() || a3.e() <= a2.b();
        }

        private final Map a() {
            Lazy lazy = r;
            return (Map)lazy.getValue();
        }

        public final t.a a(int n, int n2, int n3) {
            return n < 0 || n2 < 0 || n3 < 0 ? null : (t.a)this.a().get("r" + n + "-b" + n2 + "-m" + n3);
        }

        public final String a(int n, int n2, int n3, String string) {
            String string2;
            String string3;
            String string4;
            Object object;
            if (n < 0) {
                return null;
            }
            if (com.monmmo.client.e.k.a.b(n, n2, n3)) {
                return "Mirage Rift";
            }
            String string5 = string;
            if (string5 != null) {
                object = string5;
                string4 = (String)object;
                boolean bl = false;
                string3 = !StringsKt.isBlank(string4) ? (String)object : null;
            } else {
                string3 = null;
            }
            string4 = string2 = (String)string3;
            if (string4 != null) {
                return string4 + ", " + ab.a.a(n);
            }
            object = this.a(n, n2, n3);
            Object object2 = object;
            if (object2 != null) {
                return ((t.a)object2).b() + ", " + ((t.a)object).d();
            }
            return ab.a.a(n);
        }

        public final LocalTime a(sf sf2) {
            Intrinsics.checkNotNullParameter(sf2, "");
            LocalTime localTime = LocalTime.of(sf2.g(), sf2.h());
            Intrinsics.checkNotNullExpressionValue(localTime, "");
            return localTime;
        }

        public final String a(LocalTime localTime) {
            Intrinsics.checkNotNullParameter(localTime, "");
            String string = "%02d:%02d";
            Locale locale = Locale.ROOT;
            Object[] objectArray = new Object[]{localTime.getHour(), localTime.getMinute()};
            String string2 = String.format(locale, string, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue(string2, "");
            return string2;
        }

        public final String b(LocalTime localTime) {
            boolean bl;
            Intrinsics.checkNotNullParameter(localTime, "");
            int n = localTime.getHour();
            bl = 5 <= n && n < 10;
            String string = bl ? "Morning" : (10 <= n && n < 18 ? "Day" : (18 <= n && n < 21 ? "Evening" : "Night"));
            return string;
        }

        public final String a(LocalTime localTime, Integer n) {
            Intrinsics.checkNotNullParameter(localTime, "");
            int[] nArray2 = com.monmmo.client.ab.rf.a.a(n);
            if (nArray2 == null) {
                return this.b(localTime);
            }
            return localTime.getHour() >= nArray2[3] ? "Night" : (localTime.getHour() >= nArray2[2] ? "Evening" : (localTime.getHour() >= nArray2[1] ? "Day" : (localTime.getHour() >= nArray2[0] ? "Morning" : "Night")));
        }

        public final String a(LocalDate localDate) {
            boolean bl;
            Intrinsics.checkNotNullParameter(localDate, "");
            int n = localDate.getMonthValue();
            bl = 3 <= n && n < 6;
            String string = bl ? "Spring" : (6 <= n && n < 9 ? "Summer" : (9 <= n && n < 12 ? "Autumn" : "Winter"));
            return string;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class WhenMappings {
        public static final int[] a;

        static {
            int[] nArray = new int[ei.b.values().length];
            try {
                nArray[ei.b.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ei.b.b.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ei.b.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ei.b.d.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }

    private static final class PartyHitRow {
        final long memberId;
        final com.monmmo.client.z.l.a rect;

        PartyHitRow(long l2, com.monmmo.client.z.l.a a2) {
            this.memberId = l2;
            this.rect = a2;
        }
    }
}

