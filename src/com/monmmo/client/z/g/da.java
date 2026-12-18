/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.monmmo.client.ab.aa;
import com.monmmo.client.ab.dp;
import com.monmmo.client.ab.qt;
import com.monmmo.client.e.k;
import com.monmmo.client.v.e;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.g.bh;
import com.monmmo.client.z.g.db;
import com.monmmo.client.z.g.dc;
import com.monmmo.client.z.g.dj;
import com.monmmo.client.z.g.dv;
import com.monmmo.client.z.h.t;
import com.monmmo.client.z.l;
import com.monmmo.client.z.l.an;
import com.monmmo.client.z.m;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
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

public final class da {
    public static final a a = new a(null);
    private db b;
    private dc c;
    private final bs d;
    private boolean e;
    private boolean f;
    private b g;
    private final dv h;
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
    private static final Lazy r = LazyKt.lazy(da::j);
    private static final List s;

    // Region and badge slot order match the live Trainer Card (dl.o()).
    private static final String[][] TRAINER_BADGE_NAMES = new String[][]{
        {"Boulder", "Cascade", "Thunder", "Rainbow", "Soul", "Marsh", "Volcano", "Earth"},
        {"Stone", "Knuckle", "Dynamo", "Heat", "Balance", "Feather", "Mind", "Rain"},
        {"Trio", "Basic", "Insect", "Bolt", "Quake", "Jet", "Freeze", "Legend"},
        {"Coal", "Forest", "Cobble", "Fen", "Relic", "Mine", "Icicle", "Beacon"},
        {"Zephyr", "Hive", "Plain", "Fog", "Storm", "Mineral", "Glacier", "Rising"}
    };
    private static volatile com.monmmo.client.z.l.a profileBarBounds;
    private static final com.monmmo.client.z.l.a[] badgeSlotBounds = new com.monmmo.client.z.l.a[16];
    private static volatile float lastHudVpW = 1280.0f;
    private static volatile float lastHudVpH = 720.0f;
    private static volatile float lastPointerX = -1.0f;
    private static volatile float lastPointerY = -1.0f;
    private static volatile int hoveredBadgeIdx = -1;
    private static volatile boolean barHovered = false;
    private static volatile boolean hudBkLookedUp;
    private static volatile Field hudBkField;
    private static volatile boolean hudCrLookedUp;
    private static volatile Method hudCrMethod;
    private static volatile bi linkPartyHost;
    private static volatile com.monmmo.client.z.l.a row0Bounds;
    private static volatile com.monmmo.client.z.l.a partyCogBounds;
    private static final List<PartyHitRow> partyHitRows = new ArrayList<PartyHitRow>();
    private static final HashMap<String, Texture> pixelBadgeCache = new HashMap<String, Texture>();
    private final HashMap<Texture, TextureRegion> pokeIconRegions = new HashMap<Texture, TextureRegion>();

    private static final class PartyHitRow {
        final long memberId;
        final com.monmmo.client.z.l.a rect;
        PartyHitRow(long memberId, com.monmmo.client.z.l.a rect) {
            this.memberId = memberId;
            this.rect = rect;
        }
    }

    public da(bs bs2, db db2) {
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        Intrinsics.checkNotNullParameter((Object)db2, (String)"");
        this.b = db2;
        this.d = bs2;
        this.f = true;
        this.g = new b(null, null, 0, 0, 0, 0, 0, false, null, null, null, null, null, null, null, null, 65535, null);
        this.h = new dv("status-rail");
        this.j = new Color();
        this.k = new Color(0.0f, 0.0f, 0.0f, 0.7f);
        this.o = Float.MAX_VALUE;
    }

    public /* synthetic */ da(bs bs2, db db2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            db2 = db.a.a();
        }
        this(bs2, db2);
    }

    public final void a(dc dc2) {
        this.c = dc2;
    }

    private final bs h() {
        Object object = this.c;
        if (object == null || (object = ((dc)object).a((dc.b)dc.b.b.a, this.d)) == null) {
            object = this.d;
        }
        return (bs)object;
    }

    private final db i() {
        Object object = this.c;
        if (object == null || (object = ((dc)object).a(dc.b.b.a)) == null) {
            object = this.b;
        }
        return (db)object;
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
        Intrinsics.checkNotNullParameter((Object)b2, (String)"");
        this.g = b2;
    }

    public final int b() {
        return 2 + (this.g.n() != null ? 1 : 0) + (this.g.o() != null ? 1 : 0) + this.g.p().size() + (this.f && ((CharSequence)this.g.i()).length() > 0 ? 1 : 0);
    }

    public final float c() {
        return this.i().f() * 0.62f;
    }

    public final List a(LocalTime localTime, LocalDate localDate) {
        Object object;
        Object object2;
        String string;
        String string2;
        ArrayList<c> arrayList;
        ArrayList<c> arrayList2;
        b b2;
        block22: {
            block21: {
                String string3;
                int n;
                ArrayList<c> arrayList3;
                String string4;
                Object object3;
                String string5;
                ArrayList<c> arrayList4;
                block20: {
                    block19: {
                        Intrinsics.checkNotNullParameter((Object)localTime, (String)"");
                        Intrinsics.checkNotNullParameter((Object)localDate, (String)"");
                        b2 = this.g;
                        arrayList4 = arrayList2 = new ArrayList<c>(5);
                        string5 = b2.a();
                        if (string5 == null) {
                            string5 = "--";
                        }
                        if ((object3 = b2.b()) == null) break block19;
                        int n2 = ((Number)object3).intValue();
                        string4 = string5;
                        arrayList3 = arrayList4;
                        n = 0;
                        string3 = com.monmmo.client.z.m.b.a(com.monmmo.client.z.m.b.a, n2, false, 2, null);
                        arrayList4 = arrayList3;
                        string5 = string4;
                        String string6 = string3;
                        object3 = string6;
                        if (string6 != null) break block20;
                    }
                    object3 = "--";
                }
                DefaultConstructorMarker defaultConstructorMarker = null;
                int n3 = 32;
                boolean bl = false;
                float f2 = this.i().G();
                Color color = b2.b() != null ? new Color(1.0f, 0.855f, 0.408f, 1.0f) : this.h().h();
                Color color2 = b2.a() != null ? this.h().g() : this.h().h();
                Object object4 = object3;
                String string7 = string5;
                arrayList4.add(new c(string7, (String)object4, color2, color, f2, bl, n3, defaultConstructorMarker));
                arrayList2.add(new c(this.d(), (String)(b2.h() ? "(" + b2.f() + "," + b2.g() + ")" : ""), b2.c() >= 0 ? this.h().g() : this.h().h(), this.h().h(), this.i().G(), false, 32, null));
                arrayList = arrayList2;
                string2 = a.a(localTime);
                string = a.b(localTime);
                object2 = b2.l();
                if (object2 == null) break block21;
                object = object2;
                List list = s;
                n = ((Number)object).intValue();
                string3 = string;
                string4 = string2;
                arrayList3 = arrayList;
                boolean bl2 = false;
                String string8 = (String)CollectionsKt.getOrNull((List)list, (int)n);
                arrayList = arrayList3;
                string2 = string4;
                string = string3;
                String string9 = string8;
                object2 = string9;
                if (string9 != null) break block22;
            }
            object2 = a.a(localDate);
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        int n = 32;
        boolean bl = false;
        float f3 = this.i().H();
        Color color = this.h().h();
        Color color3 = this.h().h();
        String string10 = "";
        String string11 = string2 + "  \u00b7  " + string + "  \u00b7  " + (String)object2;
        arrayList.add(new c(string11, string10, color3, color, f3, bl, n, defaultConstructorMarker));
        String string12 = b2.n();
        if (string12 != null) {
            object = string12;
            boolean bl3 = false;
            arrayList2.add(new c((String)object, "", this.h().i(), this.h().h(), this.i().H(), false, 32, null));
        }
        String string13 = b2.o();
        if (string13 != null) {
            object = string13;
            boolean bl4 = false;
            arrayList2.add(new c((String)object, "", this.h().i(), this.h().h(), this.i().H(), false, 32, null));
        }
        for (Object item_ : b2.p()) {
            dp.a a2 = (dp.a)item_;
            switch (WhenMappings.a[a2.c().ordinal()]) {
                case 1: object = this.h().m(); break;
                case 2: object = this.h().i(); break;
                case 3: object = this.h().g(); break;
                case 4: object = this.h().h(); break;
                default: throw new NoWhenBranchMatchedException();
            }
            arrayList2.add(new c(a2.a(), a2.b(), this.h().h(), (Color)object, this.i().H(), false, 32, null));
        }
        if (this.f && ((CharSequence)b2.i()).length() > 0) {
            arrayList2.add(new c(b2.i(), "", this.h().h(), this.h().h(), this.i().H(), true));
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
        Intrinsics.checkNotNullParameter((Object)function2, (String)"");
        Intrinsics.checkNotNullParameter((Object)localTime, (String)"");
        Intrinsics.checkNotNullParameter((Object)localDate, (String)"");
        List list = this.a(localTime, localDate);
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        float row0Extra = 46.0f;
        for (int idx = 0; idx < list.size(); ++idx) {
            c c2 = (c)list.get(idx);
            float f5 = ((Number)function2.invoke((Object)c2.a(), (Object)Float.valueOf(c2.e()))).floatValue();
            if (c2.f()) {
                f5 = RangesKt.coerceAtMost((float)f5, (float)520.0f);
            }
            if (idx == 0) {
                f5 += row0Extra;
            }
            if (((CharSequence)c2.b()).length() == 0) {
                f4 = Math.max(f4, f5);
                continue;
            }
            f2 = Math.max(f2, f5);
            f3 = Math.max(f3, ((Number)function2.invoke((Object)c2.b(), (Object)Float.valueOf(c2.e()))).floatValue());
        }
        float f6 = RangesKt.coerceAtLeast((float)(this.o - 4.0f), (float)0.0f);
        if (f2 + 18.0f + f3 > f6) {
            f2 = RangesKt.coerceAtLeast((float)(f6 - 18.0f - f3), (float)0.0f);
        }
        this.l = f2;
        this.m = f3;
        this.n = Math.min(f4, f6);
    }

    public final void a(float f2) {
        this.o = f2;
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float tScale = HudLayout.getScale("trainer");
        float rowH = this.c() * tScale;
        float headerH = Math.max(46.0f * tScale, rowH + 18.0f * tScale);
        List joined = resolveJoinedPartyMembers();
        boolean inParty = !joined.isEmpty();
        float cogReserve = inParty ? 22.0f * tScale : 0.0f;
        float selfStarReserve = inParty && linkPartyHost != null && linkPartyHost.isSelfLeader() ? 14.0f * tScale : 0.0f;
        float memberRowH = 28.0f * tScale;
        float partyExtH = inParty
            ? (4.0f + (float)joined.size() * 28.0f + (float)Math.max(0, joined.size() - 1) * 3.0f + 5.0f) * tScale
            : 0.0f;
        float profileH = headerH + partyExtH;
        float badgeSize = RangesKt.coerceIn((float)(headerH - 22.0f * tScale), (float)(16.0f * tScale), (float)(24.0f * tScale));
        int badgeCount = 8;
        an widthTrainer = resolveHudTrainer();
        if (widthTrainer != null) {
            List widthFlags = widthTrainer.h(widthTrainer.c() >= 0 ? widthTrainer.c() : 0);
            if (widthFlags != null && !widthFlags.isEmpty()) badgeCount = widthFlags.size();
        }
        float badgesW = (float)badgeCount * badgeSize + (float)Math.max(0, badgeCount - 1) * (3.0f * tScale);
        float avatarSize = headerH - 12.0f * tScale;
        float contentW = (8.0f + 9.0f + 12.0f + 12.0f) * tScale + avatarSize + Math.max(this.l * tScale, 52.0f * tScale) + selfStarReserve + badgesW + (this.m > 0.0f ? 14.0f * tScale + this.m * tScale : 0.0f) + cogReserve;
        if (inParty) {
            float minPartyW = (10.0f + 20.0f + 8.0f + 44.0f + 6.0f + 222.0f + 8.0f + 126.0f + 10.0f) * tScale;
            contentW = Math.max(contentW, minPartyW);
        }
        float maxBarW = Math.max(300.0f, a2.c() * 0.72f);
        float f2 = Math.min(maxBarW, Math.max(296.0f * tScale, contentW));
        return HudLayout.placeScalable("trainer", new com.monmmo.client.z.l.a(14.0f, a2.e() - 30.0f - profileH, f2, profileH), a2.c(), a2.d());
    }

    public final com.monmmo.client.z.l.a e() {
        return this.p;
    }

    public final void b(com.monmmo.client.z.l.a a2) {
        this.q = a2;
    }

    public final void f() {
        this.h.dispose();
        this.minimap.dispose();
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, BitmapFont bitmapFont, OrthographicCamera orthographicCamera) {
            Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
            Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
            Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
            Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
            if (!this.e) {
                this.p = null;
                clearHudBounds();
                MinimapWidget.clearActiveBounds();
                return;
            }
            l l2 = this.i;
            if (l2 == null) {
                l2 = new l(bitmapFont);
                this.i = l2;
            }
            lastHudVpW = orthographicCamera.viewportWidth;
            lastHudVpH = orthographicCamera.viewportHeight;

            if (Gdx.input != null && Gdx.graphics != null && Gdx.graphics.getWidth() > 0 && Gdx.graphics.getHeight() > 0) {
                lastPointerX = (float)Gdx.input.getX() * (orthographicCamera.viewportWidth / (float)Gdx.graphics.getWidth());
                lastPointerY = ((float)Gdx.graphics.getHeight() - (float)Gdx.input.getY()) * (orthographicCamera.viewportHeight / (float)Gdx.graphics.getHeight());
            }

            if (EncounterTracker.shouldHideHudForBattle()) {
                this.p = null;
                clearHudBounds();
                MinimapWidget.clearActiveBounds();
                EncounterTracker.renderBattleToggleBar(l2, this.i().H(), orthographicCamera.viewportWidth, orthographicCamera.viewportHeight, lastPointerX, lastPointerY);
                l2.a(shapeRenderer, spriteBatch, orthographicCamera);
                return;
            }

            LocalTime localTime = this.g.j();
            if (localTime == null) {
                localTime = LocalTime.now();
            }
            LocalDate localDateVal = this.g.k();
            if (localDateVal == null) {
                localDateVal = LocalDate.now();
            }
            Intrinsics.checkNotNull((Object)localTime);
            Intrinsics.checkNotNull((Object)localDateVal);

            // Compute compact name + money widths for top-left Trainer Bar
            float tScale = HudLayout.getScale("trainer");
            float nameScale = this.i().G() * tScale;
            String rawName = this.g.a() != null ? this.g.a() : "--";
            String rawMoney = this.g.b() != null ? com.monmmo.client.z.m.b.a(com.monmmo.client.z.m.b.a, this.g.b(), false, 2, null) : "";
            this.l = Math.min(130.0f, l2.a(rawName, this.i().G()));
            this.m = !rawMoney.isEmpty() ? l2.a(rawMoney, this.i().G()) : 0.0f;
            this.n = 0.0f;

            com.monmmo.client.z.l.a vpBounds = new com.monmmo.client.z.l.a(0.0f, 0.0f, orthographicCamera.viewportWidth, orthographicCamera.viewportHeight);
            com.monmmo.client.z.l.a profileRect = this.a(vpBounds);
            if (!HudLayout.hasPosition("trainer") && !a.a(profileRect, this.q)) {
                this.p = null;
                clearHudBounds();
                this.minimap.render(l2, this.g, this.i(), orthographicCamera.viewportWidth, orthographicCamera.viewportHeight, this.q, localTime, localDateVal);
                l2.a(shapeRenderer, spriteBatch, orthographicCamera);
                return;
            }
            this.p = profileRect;
            profileBarBounds = profileRect;

            // Live cursor update for badge tooltip + bar hover highlight
            barHovered = lastPointerX >= 0.0f && profileRect.a(lastPointerX, lastPointerY);

            List joinedParty = resolveJoinedPartyMembers();
            bi partyHost = linkPartyHost;
            boolean inParty = partyHost != null && !joinedParty.isEmpty();
            float rowH = this.c() * tScale;
            float headerH = Math.min(profileRect.d(), Math.max(46.0f * tScale, rowH + 18.0f * tScale));
            com.monmmo.client.z.l.a row0Rect = new com.monmmo.client.z.l.a(profileRect.a(), profileRect.e() - headerH, profileRect.c(), headerH);
            row0Bounds = row0Rect;

            Color panelFill = new Color(0.082f, 0.098f, 0.180f, 0.90f);
            Color panelBorder = barHovered ? new Color(0.741f, 0.604f, 1.000f, 0.95f) : new Color(0.475f, 0.498f, 0.627f, 0.85f);
            Color leadFill = new Color(0.243f, 0.192f, 0.408f, 0.94f);
            Color leadBorder = new Color(0.741f, 0.604f, 1.000f, 1.0f);
            Color nameColor = this.g.a() != null ? this.h().g() : this.h().h();
            Color moneyColor = this.g.b() != null ? new Color(1.0f, 0.855f, 0.408f, 1.0f) : this.h().h();

            l2.a(panelFill, panelBorder, profileRect.a(), profileRect.b(), profileRect.c(), profileRect.d(), 12.0f, 1.3f);

            // Avatar portrait
            float avatarSize = row0Rect.d() - 12.0f * tScale;
            com.monmmo.client.z.l.a avatarRect = new com.monmmo.client.z.l.a(row0Rect.a() + 8.0f * tScale, row0Rect.b() + 6.0f * tScale, avatarSize, avatarSize);
            l2.a(leadFill, leadBorder, avatarRect.a(), avatarRect.b(), avatarRect.c(), avatarRect.d(), 8.0f, 1.2f);
            TextureRegion charPortrait = this.playerPortrait();
            if (charPortrait != null && charPortrait.getRegionWidth() > 0 && charPortrait.getRegionHeight() > 0) {
                float box = Math.max(4.0f, avatarSize - 4.0f * tScale);
                float rw = charPortrait.getRegionWidth();
                float rh = charPortrait.getRegionHeight();
                float scale = Math.min(box / rw, box / rh);
                float dw = rw * scale;
                float dh = rh * scale;
                l2.a(charPortrait, avatarRect.a() + (avatarRect.c() - dw) / 2.0f, avatarRect.b() + (avatarRect.d() - dh) / 2.0f, dw, dh);
            } else {
                String initial = rawName.length() > 0 ? String.valueOf(Character.toUpperCase(rawName.charAt(0))) : "T";
                l2.c(this.h().g(), initial, avatarRect.a() + avatarRect.c() / 2.0f, dj.a.a(l2, avatarRect, nameScale), nameScale);
            }

            // Compute fixed slots from left to right: Avatar | Name (+ Leader Star) | Badges | Money | (Cog when in party)
            float badgeSize = RangesKt.coerceIn((float)(row0Rect.d() - 22.0f * tScale), (float)(16.0f * tScale), (float)(24.0f * tScale));
            float badgeGap = 3.0f * tScale;
            an trainer = resolveHudTrainer();
            int badgeRegion = trainer != null && trainer.c() >= 0 ? trainer.c() : 0;
            List kantoEarned = trainer != null ? trainer.h(badgeRegion) : null;
            int badgeSlotCount = kantoEarned != null && !kantoEarned.isEmpty() ? kantoEarned.size() : 8;
            float badgesW = (float)badgeSlotCount * badgeSize + (float)Math.max(0, badgeSlotCount - 1) * badgeGap;
            float cogReserve = inParty ? 22.0f * tScale : 0.0f;
            boolean selfLeader = inParty && partyHost.isSelfLeader();
            float selfStarReserve = selfLeader ? 14.0f * tScale : 0.0f;
            float moneyRightX = row0Rect.f() - 12.0f * tScale - cogReserve;
            float moneyReserve = !rawMoney.isEmpty() ? this.m * tScale + 14.0f * tScale : 0.0f;
            float nameX = avatarRect.f() + 9.0f * tScale;
            float maxNameW = RangesKt.coerceAtLeast((float)(moneyRightX - moneyReserve - badgesW - 12.0f * tScale - selfStarReserve - nameX), (float)28.0f);
            String clippedName = l2.a(rawName, maxNameW, nameScale);
            float drawnNameW = Math.min(maxNameW, l2.a(clippedName, nameScale));
            float profTextY = dj.a.a(l2, row0Rect, nameScale);
            l2.a(nameColor, clippedName, nameX, profTextY, nameScale);

            float afterNameX = nameX + drawnNameW;
            if (selfLeader) {
                float starSize = 12.0f * tScale;
                float starX = afterNameX + 4.0f * tScale;
                float starY = row0Rect.b() + (row0Rect.d() - starSize) * 0.5f;
                drawLeaderStar(l2, starX, starY, starSize, moneyColor, nameScale);
                afterNameX = starX + starSize;
            }

            // 8 Badges next to trainer name
            float badgesStartX = afterNameX + (selfLeader ? 8.0f : 12.0f) * tScale;
            float badgesRightLimit = moneyRightX - moneyReserve;
            if (badgesStartX + badgesW > badgesRightLimit) {
                badgesStartX = Math.max(afterNameX + 6.0f * tScale, badgesRightLimit - badgesW);
            }
            float badgeY = row0Rect.b() + (row0Rect.d() - badgeSize) * 0.5f;
            float dgPulse = 0.5f + 0.5f * (float)Math.sin((double)(System.currentTimeMillis() % 2400L) * 2.0 * Math.PI / 2400.0);

            m tables = resolveHudTables();
            Color silhouetteTint = new Color(0.03f, 0.04f, 0.09f, 0.52f);
            Color slotFill = new Color(0.055f, 0.068f, 0.135f, 0.58f);
            Color slotBorder = new Color(0.340f, 0.375f, 0.520f, 0.40f);
            Color hoverFill = new Color(0.243f, 0.192f, 0.408f, 0.72f);
            Color hoverBorder = new Color(0.741f, 0.604f, 1.000f, 0.92f);

            int newHoveredIdx = -1;
            for (int i = 0; i < badgeSlotCount; i++) {
                float bx = badgesStartX + (float)i * (badgeSize + badgeGap);
                com.monmmo.client.z.l.a hitRect = new com.monmmo.client.z.l.a(bx - 1.5f, badgeY - 1.5f, badgeSize + 3.0f, badgeSize + 3.0f);
                badgeSlotBounds[i] = hitRect;
                boolean isHover = lastPointerX >= 0.0f && hitRect.a(lastPointerX, lastPointerY);
                if (isHover) {
                    newHoveredIdx = i;
                }
                boolean earned = kantoEarned != null && i < kantoEarned.size() && Boolean.TRUE.equals(kantoEarned.get(i));
                if (isHover) {
                    l2.a(hoverFill, hoverBorder, hitRect.a(), hitRect.b(), hitRect.c(), hitRect.d(), 5.0f, 1.0f);
                } else if (!earned) {
                    l2.a(slotFill, slotBorder, bx - 1.0f, badgeY - 1.0f, badgeSize + 2.0f, badgeSize + 2.0f, 5.0f, 0.8f);
                }
                Texture bTex = resolvePixelBadge(badgeRegion, i, tables);
                if (bTex != null) {
                    if (earned) {
                        float bcx = bx + badgeSize * 0.5f;
                        float bcy = badgeY + badgeSize * 0.5f;
                        float glow = badgeSize + (4.5f + 2.5f * dgPulse) * tScale;
                        l2.a(new Color(0.58f, 0.47f, 1.0f, 0.10f + 0.17f * dgPulse), bcx - glow * 0.5f, bcy - glow * 0.5f, glow, glow, glow * 0.5f);
                        float pulseSize = badgeSize * (1.0f + 0.045f * dgPulse);
                        l2.b(bTex, bcx - pulseSize * 0.5f, bcy - pulseSize * 0.5f, pulseSize, pulseSize);
                    } else {
                        l2.a(new TextureRegion(bTex), bx, badgeY, badgeSize, badgeSize, silhouetteTint);
                    }
                } else {
                    float smallScale = nameScale * 0.72f;
                    l2.c(earned ? moneyColor : this.h().h(), String.valueOf(i + 1), bx + badgeSize * 0.5f, dj.a.a(l2, hitRect, smallScale), smallScale);
                }
            }
            hoveredBadgeIdx = newHoveredIdx;

            // Money right-aligned cleanly inside Row 0
            if (!rawMoney.isEmpty()) {
                l2.b(moneyColor, rawMoney, moneyRightX, profTextY, nameScale);
            }

            // Party settings cog button on Row 0 when in a Link Party
            if (inParty) {
                float cogHitSize = 18.0f * tScale;
                float cogX = row0Rect.f() - 9.0f * tScale - cogHitSize;
                float cogY = row0Rect.b() + (row0Rect.d() - cogHitSize) * 0.5f;
                com.monmmo.client.z.l.a cogRect = new com.monmmo.client.z.l.a(cogX, cogY, cogHitSize, cogHitSize);
                partyCogBounds = cogRect;
                boolean cogHover = lastPointerX >= 0.0f && cogRect.a(lastPointerX, lastPointerY);
                if (cogHover) {
                    l2.a(hoverFill, hoverBorder, cogRect.a(), cogRect.b(), cogRect.c(), cogRect.d(), 5.0f, 1.0f);
                }
                TextureRegion cogTex = ec.a.a();
                float cogDraw = 14.0f * tScale;
                if (cogTex != null) {
                    Color cogTint = cogHover ? moneyColor : new Color(0.84f, 0.87f, 0.96f, 0.90f);
                    l2.a(cogTex, cogX + (cogHitSize - cogDraw) * 0.5f, cogY + (cogHitSize - cogDraw) * 0.5f, cogDraw, cogDraw, cogTint);
                } else {
                    float cScale = nameScale * 0.85f;
                    l2.c(cogHover ? moneyColor : nameColor, "*", cogX + cogHitSize * 0.5f, dj.a.a(l2, cogRect, cScale), cScale);
                }
            } else {
                partyCogBounds = null;
            }

            // Extended Link Party member rows (no badges, no duplicate self row: Avatar | Name | Team)
            partyHitRows.clear();
            if (inParty) {
                float divY = row0Rect.b() - 1.5f * tScale;
                l2.b(new Color(0.475f, 0.498f, 0.627f, 0.36f), profileRect.a() + 10.0f * tScale, divY, profileRect.c() - 20.0f * tScale, Math.max(1.0f, 1.0f * tScale));

                float memberRowH = 28.0f * tScale;
                float mAvatarSize = 20.0f * tScale;
                float slotW = 20.5f * tScale;
                float spriteS = 19.0f * tScale;
                float teamAreaW = 6.0f * slotW;
                float mBadgeSize = Math.max(8.0f, 12.0f * tScale);
                float mBadgeGap = Math.max(1.0f, 2.0f * tScale);
                float mBadgesW = 8.0f * mBadgeSize + 7.0f * mBadgeGap;
                float mTextScale = RangesKt.coerceIn((float)(this.i().H() * 0.94f * tScale), (float)0.62f, (float)1.35f);
                Color mAvatarFill = new Color(0.145f, 0.165f, 0.285f, 0.92f);
                Color mAvatarBorder = new Color(0.475f, 0.498f, 0.627f, 0.72f);
                Color mHoverFill = new Color(0.243f, 0.192f, 0.408f, 0.42f);
                Color mHoverBorder = new Color(0.741f, 0.604f, 1.000f, 0.68f);
                Color offlineCol = this.h().h();

                for (int idx = 0; idx < joinedParty.size(); idx++) {
                    bi.c mRow = (bi.c)joinedParty.get(idx);
                    float my = (row0Rect.b() - 4.0f * tScale) - (float)(idx + 1) * memberRowH - (float)idx * (3.0f * tScale);
                    com.monmmo.client.z.l.a mRect = new com.monmmo.client.z.l.a(profileRect.a() + 6.0f * tScale, my, profileRect.c() - 12.0f * tScale, memberRowH);
                    partyHitRows.add(new PartyHitRow(mRow.a(), mRect));

                    boolean mHover = lastPointerX >= 0.0f && mRect.a(lastPointerX, lastPointerY);
                    if (mHover) {
                        l2.a(mHoverFill, mHoverBorder, mRect.a(), mRect.b(), mRect.c(), mRect.d(), 7.0f, 1.0f);
                    }

                    boolean online = mRow.d();
                    float mAvX = profileRect.a() + 10.0f * tScale;
                    float mAvY = my + (memberRowH - mAvatarSize) * 0.5f;
                    com.monmmo.client.z.l.a mAvRect = new com.monmmo.client.z.l.a(mAvX, mAvY, mAvatarSize, mAvatarSize);
                    l2.a(mAvatarFill, mRow.c() ? moneyColor : mAvatarBorder, mAvRect.a(), mAvRect.b(), mAvRect.c(), mAvRect.d(), 6.0f, 1.0f);

                    TextureRegion mPortrait = partyHost.a(mRow);
                    String mName = mRow.b() != null ? mRow.b() : "--";
                    if (mPortrait != null && mPortrait.getRegionWidth() > 0 && mPortrait.getRegionHeight() > 0) {
                        float box = Math.max(4.0f, mAvatarSize - 3.0f * tScale);
                        float rw = mPortrait.getRegionWidth();
                        float rh = mPortrait.getRegionHeight();
                        float sc = Math.min(box / rw, box / rh);
                        float dw = rw * sc;
                        float dh = rh * sc;
                        Color avTint = online ? Color.WHITE : new Color(0.62f, 0.62f, 0.66f, 0.70f);
                        l2.a(mPortrait, mAvX + (mAvatarSize - dw) * 0.5f, mAvY + (mAvatarSize - dh) * 0.5f, dw, dh, avTint);
                    } else {
                        String init = mName.length() > 0 ? String.valueOf(Character.toUpperCase(mName.charAt(0))) : "?";
                        l2.c(online ? nameColor : offlineCol, init, mAvX + mAvatarSize * 0.5f, dj.a.a(l2, mAvRect, mTextScale * 0.90f), mTextScale * 0.90f);
                    }

                    float teamStartX = profileRect.f() - 10.0f * tScale - teamAreaW;
                    float mNameX = mAvRect.f() + 8.0f * tScale;
                    int mRegion = partyHost.getMemberRegion(mRow.a());
                    int mBadgeCount = mRegion == 4 ? 16 : 8;
                    mBadgesW = (float)mBadgeCount * mBadgeSize + (float)Math.max(0, mBadgeCount - 1) * mBadgeGap;
                    float mStarReserve = mRow.c() ? 13.0f * tScale : 0.0f;
                    float mMaxNameW = RangesKt.coerceAtLeast((float)(teamStartX - 8.0f * tScale - mStarReserve - mBadgesW - 5.0f * tScale - mNameX), (float)32.0f);
                    String mClipped = l2.a(mName, mMaxNameW, mTextScale);
                    float mTextY = dj.a.a(l2, mRect, mTextScale);
                    l2.a(online ? nameColor : offlineCol, mClipped, mNameX, mTextY, mTextScale);

                    float mDrawnNameW = Math.min(mMaxNameW, l2.a(mClipped, mTextScale));
                    if (mRow.c()) {
                        float sSize = 11.0f * tScale;
                        drawLeaderStar(l2, mNameX + mDrawnNameW + 4.0f * tScale, my + (memberRowH - sSize) * 0.5f, sSize, moneyColor, mTextScale);
                    }

                    if (mRegion >= 0 && mRegion < 5) {
                        float mBadgeX = mNameX + mDrawnNameW + (mRow.c() ? 19.0f * tScale : 5.0f * tScale);
                        float mBadgeY = my + (memberRowH - mBadgeSize) * 0.5f;
                        for (int bi2 = 0; bi2 < mBadgeCount; bi2++) {
                            Texture mb = resolvePixelBadge(mRegion, bi2, tables);
                            if (mb == null) continue;
                            float mx = mBadgeX + (float)bi2 * (mBadgeSize + mBadgeGap);
                            if (mx + mBadgeSize > teamStartX - 2.0f * tScale) break;
                            float glow = mBadgeSize + (2.5f + 1.8f * dgPulse) * tScale;
                            l2.a(new Color(0.58f, 0.47f, 1.0f, 0.11f + 0.17f * dgPulse), mx + mBadgeSize * 0.5f - glow * 0.5f, mBadgeY + mBadgeSize * 0.5f - glow * 0.5f, glow, glow, glow * 0.5f);
                            l2.a(new TextureRegion(mb), mx, mBadgeY, mBadgeSize, mBadgeSize, online ? Color.WHITE : new Color(1.0f, 1.0f, 1.0f, 0.50f));
                        }
                    }
                    if (!online) {
                        l2.b(offlineCol, "offline", profileRect.f() - 12.0f * tScale, mTextY, mTextScale * 0.92f);
                    } else {
                        List team = mRow.e();
                        if (team != null) {
                            int count = Math.min(6, team.size());
                            for (int sIdx = 0; sIdx < count; sIdx++) {
                                e.c slot = (e.c)team.get(sIdx);
                                float sx = teamStartX + (float)sIdx * slotW;
                                float sy = my + (memberRowH - spriteS) * 0.5f;
                                Texture pTex = partyHost.resolvePokemonTexture(slot);
                                boolean fainted = partyHost.isPokemonFainted(slot);
                                if (pTex != null) {
                                    TextureRegion reg = pokeIconRegions.get(pTex);
                                    if (reg == null) {
                                        reg = new TextureRegion(pTex);
                                        pokeIconRegions.put(pTex, reg);
                                    }
                                    Color pTint = fainted ? new Color(0.58f, 0.58f, 0.64f, 0.56f) : Color.WHITE;
                                    l2.a(reg, sx, sy, spriteS, spriteS, pTint);
                                } else {
                                    float dot = Math.max(4.0f, spriteS * 0.34f);
                                    l2.b(slotFill, sx + (spriteS - dot) * 0.5f, sy + (spriteS - dot) * 0.5f, dot, dot);
                                }
                                if (partyHost.isPokemonShiny(slot)) {
                                    float shS = Math.max(5.0f, 6.5f * tScale);
                                    TextureRegion starTex = ec.a.b();
                                    if (starTex != null) {
                                        l2.a(starTex, sx, sy + spriteS - shS, shS, shS, fainted ? new Color(1.0f, 0.85f, 0.41f, 0.55f) : moneyColor);
                                    }
                                }
                            }
                        }
                    }
                }
            }

            HudLayout.drawControls(l2, "trainer");

            // Badge name tooltip on hover
            if (newHoveredIdx >= 0 && newHoveredIdx < badgeSlotCount) {
                com.monmmo.client.z.l.a slot = badgeSlotBounds[newHoveredIdx];
                boolean earned = kantoEarned != null && newHoveredIdx < kantoEarned.size() && Boolean.TRUE.equals(kantoEarned.get(newHoveredIdx));
                String tipText;
                if (badgeRegion == 4 && newHoveredIdx >= 8 && newHoveredIdx - 8 < TRAINER_BADGE_NAMES[0].length) tipText = TRAINER_BADGE_NAMES[0][newHoveredIdx - 8] + " Badge";
                else if (badgeRegion >= 0 && badgeRegion < TRAINER_BADGE_NAMES.length && newHoveredIdx < TRAINER_BADGE_NAMES[badgeRegion].length) tipText = TRAINER_BADGE_NAMES[badgeRegion][newHoveredIdx] + " Badge";
                else tipText = "Badge " + (newHoveredIdx + 1);
                float tipScale = RangesKt.coerceIn((float)(this.i().H() * 0.90f), (float)0.68f, (float)0.86f);
                float tipW = l2.a(tipText, tipScale) + 14.0f;
                float tipH = l2.a(tipScale) + 8.0f;
                float tipX = RangesKt.coerceIn((float)(slot.a() + slot.c() * 0.5f - tipW * 0.5f), (float)10.0f, (float)Math.max(10.0f, orthographicCamera.viewportWidth - tipW - 10.0f));
                float tipY = slot.b() - tipH - 5.0f;
                com.monmmo.client.z.l.a tipRect = new com.monmmo.client.z.l.a(tipX, tipY, tipW, tipH);
                l2.a(new Color(0.075f, 0.090f, 0.170f, 0.96f), hoverBorder, tipX, tipY, tipW, tipH, 6.0f, 1.1f);
                Color tipTextCol = earned ? moneyColor : new Color(0.860f, 0.885f, 0.960f, 1.0f);
                l2.c(tipTextCol, tipText, tipX + tipW * 0.5f, dj.a.a(l2, tipRect, tipScale), tipScale);
            }

            this.minimap.render(l2, this.g, this.i(), orthographicCamera.viewportWidth, orthographicCamera.viewportHeight, this.q, localTime, localDateVal);
            EncounterTracker.render(l2, this.i().H(), orthographicCamera.viewportWidth, orthographicCamera.viewportHeight, lastPointerX, lastPointerY);
            if (EncounterTracker.isBattleActive()) {
                EncounterTracker.renderBattleToggleBar(l2, this.i().H(), orthographicCamera.viewportWidth, orthographicCamera.viewportHeight, lastPointerX, lastPointerY);
            }
            l2.a(shapeRenderer, spriteBatch, orthographicCamera);
    }

    public static com.monmmo.client.z.l.a trainerBounds() {
        return profileBarBounds;
    }

    public static void registerLinkPartyHost(bi host) {
        if (host != null) {
            linkPartyHost = host;
        }
    }

    private static List resolveJoinedPartyMembers() {
        bi host = linkPartyHost;
        if (host == null || isLinkPartyHiddenSetting()) {
            return Collections.emptyList();
        }
        try {
            List joined = host.getJoinedPartyMembers();
            return joined != null ? joined : Collections.emptyList();
        } catch (Throwable ignored) {
            return Collections.emptyList();
        }
    }

    private static boolean isLinkPartyHiddenSetting() {
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return false;
            }
            if (!hudCrLookedUp) {
                hudCrLookedUp = true;
                try {
                    Method m = com.monmmo.client.aa.class.getDeclaredMethod("ah", com.monmmo.client.aa.class);
                    m.setAccessible(true);
                    hudCrMethod = m;
                } catch (Throwable ignored) {
                }
            }
            if (hudCrMethod != null) {
                Object val = hudCrMethod.invoke(null, app);
                if (val instanceof cr) {
                    return ((cr)val).r();
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    private static void drawLeaderStar(l l2, float x, float y, float size, Color color, float textScale) {
        TextureRegion star = ec.a.b();
        if (star != null) {
            l2.a(star, x, y, size, size, color);
        } else {
            com.monmmo.client.z.l.a box = new com.monmmo.client.z.l.a(x, y, size, size);
            l2.c(color, "*", x + size * 0.5f, dj.a.a(l2, box, textScale * 0.85f), textScale * 0.85f);
        }
    }

    public static void clearHudBounds() {
        HudLayout.hide("trainer");
        EncounterTracker.clearHudBounds();
        profileBarBounds = null;
        row0Bounds = null;
        partyCogBounds = null;
        partyHitRows.clear();
        hoveredBadgeIdx = -1;
        barHovered = false;
        for (int i = 0; i < badgeSlotBounds.length; i++) {
            badgeSlotBounds[i] = null;
        }
    }

    public static boolean handleHudTouchDown(float uiX, float uiY, int button) {
        com.monmmo.client.z.l.a bar = profileBarBounds;
        if (bar == null || !bar.a(uiX, uiY)) {
            return false;
        }
        bi host = linkPartyHost;
        if (host != null && partyCogBounds != null && partyCogBounds.a(uiX, uiY)) {
            if (button == 0) {
                host.openPartySettings();
            }
            return true;
        }
        if (host != null) {
            for (int i = 0; i < partyHitRows.size(); i++) {
                PartyHitRow hit = partyHitRows.get(i);
                if (hit.rect != null && hit.rect.a(uiX, uiY)) {
                    if (button == 0 || button == 1) {
                        host.openMemberActions(hit.memberId, hit.rect);
                    }
                    return true;
                }
            }
        }
        if (button != 0) {
            return true;
        }
        com.monmmo.client.z.l.a r0 = row0Bounds;
        if (r0 == null || r0.a(uiX, uiY)) {
            openTrainerCard();
        }
        return true;
    }

    public static boolean handleHudMouseMoved(float uiX, float uiY) {
        lastPointerX = uiX;
        lastPointerY = uiY;
        com.monmmo.client.z.l.a bar = profileBarBounds;
        return bar != null && bar.a(uiX, uiY);
    }

    public static String seasonName(Integer seasonIdx, LocalDate localDate) {
        if (seasonIdx != null) {
            String mapped = (String)CollectionsKt.getOrNull(s, seasonIdx.intValue());
            if (mapped != null) {
                return mapped;
            }
        }
        return a.a(localDate != null ? localDate : LocalDate.now());
    }

    private static void openTrainerCard() {
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return;
            }
            com.monmmo.client.aa client = (com.monmmo.client.aa)app;
            com.monmmo.client.z.g.dt shell = com.monmmo.client.aa.x(client);
            if (shell != null) {
                shell.c("trainer", new com.monmmo.client.z.l.a(0.0f, 0.0f, lastHudVpW, lastHudVpH));
            }
        } catch (Throwable ignored) {
        }
    }

    private static an resolveHudTrainer() {
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return null;
            }
            com.monmmo.client.z.k menuState = com.monmmo.client.aa.Z((com.monmmo.client.aa)app);
            if (menuState == null) {
                return null;
            }
            return menuState.d();
        } catch (Throwable ignored) {
            return null;
        }
    }

    private static Texture resolvePixelBadge(int region, int slot, m tables) {
        int r = region;
        int s = slot;
        if (r == 4 && s >= 8) {
            r = 0;
            s -= 8;
        }
        String key = r + "-" + s;
        if (pixelBadgeCache.containsKey(key)) {
            Texture cached = pixelBadgeCache.get(key);
            if (cached != null) return cached;
            return tables != null ? tables.b(region, slot) : null;
        }
        Texture loaded = null;
        try (InputStream in = da.class.getResourceAsStream("/darkglass/badges/" + key + ".png")) {
            if (in != null) {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                byte[] buf = new byte[4096];
                int n;
                while ((n = in.read(buf)) >= 0) {
                    if (n > 0) baos.write(buf, 0, n);
                }
                byte[] bytes = baos.toByteArray();
                Pixmap pm = new Pixmap(bytes, 0, bytes.length);
                loaded = new Texture(pm);
                loaded.setFilter(Texture.TextureFilter.Nearest, Texture.TextureFilter.Nearest);
                pm.dispose();
            }
        } catch (Throwable ignored) {
            loaded = null;
        }
        pixelBadgeCache.put(key, loaded);
        if (loaded != null) return loaded;
        return tables != null ? tables.b(region, slot) : null;
    }

    private static m resolveHudTables() {
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (app instanceof com.monmmo.client.aa) {
                if (!hudBkLookedUp) {
                    hudBkLookedUp = true;
                    try {
                        Field f = com.monmmo.client.aa.class.getDeclaredField("bk");
                        f.setAccessible(true);
                        hudBkField = f;
                    } catch (Throwable ignored) {
                    }
                }
                if (hudBkField != null) {
                    Object val = hudBkField.get(app);
                    if (val instanceof m) {
                        return (m)val;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return MinimapWidget.getAssetTables();
    }

    private final TextureRegion playerPortrait() {
        try {
            ApplicationListener app = Gdx.app != null ? Gdx.app.getApplicationListener() : null;
            if (!(app instanceof com.monmmo.client.aa)) {
                return null;
            }
            com.monmmo.client.aa client = (com.monmmo.client.aa)app;
            com.monmmo.client.ab.bl sprite = com.monmmo.client.aa.bN(client);
            if (sprite == null) {
                sprite = com.monmmo.client.aa.bY(client);
            }
            if (sprite == null) {
                com.monmmo.client.ab.jt jtObj = com.monmmo.client.aa.N(client);
                com.monmmo.client.ab.by look = com.monmmo.client.aa.Q(client);
                if (jtObj != null && look != null) {
                    sprite = jtObj.a(com.monmmo.client.ab.jq.a, look);
                }
            }
            if (sprite == null) {
                return null;
            }
            return this.dgSpriteRegion(sprite);
        } catch (Throwable ignored) {
            return null;
        }
    }

    private TextureRegion dgSpriteRegion(com.monmmo.client.ab.bl sprite) {
        for (java.lang.reflect.Method method : sprite.getClass().getMethods()) {
            if (!method.getName().equals("a") || method.getReturnType() != TextureRegion.class) continue;
            Class<?>[] params = method.getParameterTypes();
            try {
                if (params.length == 7 && params[0].isInstance(com.monmmo.client.ab.dn.a))
                    return (TextureRegion)method.invoke(sprite, com.monmmo.client.ab.dn.a, 0.0f, false, 0, 0, null, 0.0d);
                if (params.length == 5 && params[0].isInstance(com.monmmo.client.ab.dn.a))
                    return (TextureRegion)method.invoke(sprite, com.monmmo.client.ab.dn.a, 0.0f, false, 0, 0);
            } catch (ReflectiveOperationException ignored) {
            }
        }
        return null;
    }

    private final void a(l l2, String string, float f2, float f3, float f4) {
        if (((CharSequence)string).length() == 0) {
            return;
        }
        l2.a(this.k, string, f2 + 1.0f, f3 - 1.0f, f4);
    }

    private static final Map j() {
        Iterable iterable = t.a.a();
        boolean bl = false;
        int n = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10)), (int)16);
        Iterable iterable2 = iterable;
        Map map = new LinkedHashMap(n);
        boolean bl2 = false;
        for (Object t2 : iterable2) {
            t.a a2 = (t.a)t2;
            Map map2 = map;
            boolean bl3 = false;
            map2.put(a2.a(), t2);
        }
        return map;
    }

    static {
        Object[] objectArray = new String[]{"Spring", "Summer", "Autumn", "Winter"};
        s = CollectionsKt.listOf((Object[])objectArray);
    }

    public static final class a {
        private a() {
        }

        public final boolean a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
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
            Object object;
            Object object2;
            if (n < 0) {
                return null;
            }
            if (com.monmmo.client.e.k.a.b(n, n2, n3)) {
                return "Mirage Rift";
            }
            String string3 = string;
            if (string3 != null) {
                object2 = string3;
                String string4 = (String)object2;
                boolean bl = false;
                object = !StringsKt.isBlank((CharSequence)string4) ? object2 : null;
            } else {
                object = null;
            }
            String string5 = string2 = (String)object;
            if (string5 != null) {
                return string5 + ", " + aa.a.a(n);
            }
            Object object3 = object2 = this.a(n, n2, n3);
            if (object3 != null) {
                return ((t.a)object3).b() + ", " + ((t.a)object2).d();
            }
            return aa.a.a(n);
        }

        public final LocalTime a(qt qt2) {
            Intrinsics.checkNotNullParameter((Object)qt2, (String)"");
            LocalTime localTime = LocalTime.of(qt2.g(), qt2.h());
            Intrinsics.checkNotNullExpressionValue((Object)localTime, (String)"");
            return localTime;
        }

        public final String a(LocalTime localTime) {
            Intrinsics.checkNotNullParameter((Object)localTime, (String)"");
            String string = "%02d:%02d";
            Locale locale = Locale.ROOT;
            Object[] objectArray = new Object[]{localTime.getHour(), localTime.getMinute()};
            String string2 = String.format(locale, string, Arrays.copyOf(objectArray, objectArray.length));
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"");
            return string2;
        }

        public final String b(LocalTime localTime) {
            String string;
            block1: {
                int n;
                block0: {
                    Intrinsics.checkNotNullParameter((Object)localTime, (String)"");
                    n = localTime.getHour();
                    boolean bl = 5 <= n ? n < 10 : false;
                    if (!bl) break block0;
                    string = "Morning";
                    break block1;
                }
                string = (10 <= n ? n < 18 : false) ? "Day" : ((18 <= n ? n < 21 : false) ? "Evening" : "Night");
            }
            return string;
        }

        public final String a(LocalDate localDate) {
            String string;
            block1: {
                int n;
                block0: {
                    Intrinsics.checkNotNullParameter((Object)localDate, (String)"");
                    n = localDate.getMonthValue();
                    boolean bl = 3 <= n ? n < 6 : false;
                    if (!bl) break block0;
                    string = "Spring";
                    break block1;
                }
                string = (6 <= n ? n < 9 : false) ? "Summer" : ((9 <= n ? n < 12 : false) ? "Autumn" : "Winter");
            }
            return string;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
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

        public b(String string, Integer n, int n2, int n3, int n4, int n5, int n6, boolean bl, String string2, LocalTime localTime, LocalDate localDate, Integer n7, String string3, String string4, String string5, List list) {
            Intrinsics.checkNotNullParameter((Object)string2, (String)"");
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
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
        }

        public /* synthetic */ b(String string, Integer n, int n2, int n3, int n4, int n5, int n6, boolean bl, String string2, LocalTime localTime, LocalDate localDate, Integer n7, String string3, String string4, String string5, List list, int n8, DefaultConstructorMarker defaultConstructorMarker) {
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
            this(string, n, n2, n3, n4, n5, n6, bl, string2, localTime, localDate, n7, string3, string4, string5, list);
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

        public String toString() {
            return "Readout(name=" + this.a + ", money=" + this.b + ", region=" + this.c + ", bank=" + this.d + ", map=" + this.e + ", x=" + this.f + ", y=" + this.g + ", placed=" + this.h + ", debug=" + this.i + ", now=" + this.j + ", today=" + this.k + ", season=" + this.l + ", bakedPlace=" + this.m + ", repel=" + this.n + ", safari=" + this.o + ", fieldAbilities=" + this.p + ")";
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
            if (!Intrinsics.areEqual((Object)this.a, (Object)b2.a)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.b, (Object)b2.b)) {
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
            if (!Intrinsics.areEqual((Object)this.i, (Object)b2.i)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.j, (Object)b2.j)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.k, (Object)b2.k)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.l, (Object)b2.l)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.m, (Object)b2.m)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.n, (Object)b2.n)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.o, (Object)b2.o)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.p, (Object)b2.p);
        }

        public b() {
            this(null, null, 0, 0, 0, 0, 0, false, null, null, null, null, null, null, null, null, 65535, null);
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
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"");
            Intrinsics.checkNotNullParameter((Object)color, (String)"");
            Intrinsics.checkNotNullParameter((Object)color2, (String)"");
            this.a = string;
            this.b = string2;
            this.c = color;
            this.d = color2;
            this.e = f;
            this.f = bl;
        }

        public /* synthetic */ c(String string, String string2, Color color, Color color2, float f, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 0x20) != 0) {
                bl = false;
            }
            this(string, string2, color, color2, f, bl);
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
            return "Row(left=" + this.a + ", right=" + this.b + ", leftTone=" + this.c + ", rightTone=" + this.d + ", scale=" + this.e + ", isDebug=" + this.f + ")";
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
            if (!Intrinsics.areEqual((Object)this.a, (Object)c2.a)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.b, (Object)c2.b)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.c, (Object)c2.c)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.d, (Object)c2.d)) {
                return false;
            }
            if (Float.compare(this.e, c2.e) != 0) {
                return false;
            }
            return this.f == c2.f;
        }
    }

    public static final class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[dp.b.values().length];
            try {
                nArray[dp.b.a.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[dp.b.b.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[dp.b.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[dp.b.d.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}
