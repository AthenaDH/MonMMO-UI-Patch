/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.TextureRegion
 *  com.monmmo.d.a
 *  com.monmmo.d.n
 *  com.monmmo.d.n$a
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z.g;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.monmmo.client.a.h;
import com.monmmo.client.ab.aa;
import com.monmmo.client.ab.cl;
import com.monmmo.client.z.ba;
import com.monmmo.client.z.bs;
import com.monmmo.client.z.c;
import com.monmmo.client.z.g.aw;
import com.monmmo.client.z.g.bh;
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
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class dl
implements cp {
    private static final b a = new b(null);
    private final an b;
    private final cl c;
    private final m d;
    private final bs e;
    private final com.monmmo.client.a.b f;
    private com.monmmo.client.z.c$b g;
    private com.monmmo.client.z.c$a h;
    private List i;
    private final String j;
    private final String k;
    private final boolean l;
    private final aw m;
    private final cq n;

    public dl(an an2, cl cl2, m m2, bs bs2, com.monmmo.client.a.b b2) {
        Intrinsics.checkNotNullParameter((Object)an2, (String)"");
        Intrinsics.checkNotNullParameter((Object)cl2, (String)"");
        Intrinsics.checkNotNullParameter((Object)m2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
        this.b = an2;
        this.c = cl2;
        this.d = m2;
        this.e = bs2;
        this.f = b2;
        this.g = com.monmmo.client.z.c$b.a;
        this.i = CollectionsKt.emptyList();
        this.j = fh.c("trainer");
        this.k = "TRAINER";
        this.l = true;
        this.m = new aw();
        this.n = new cq();
    }

    public final void a(com.monmmo.client.z.c$b b2) {
        Intrinsics.checkNotNullParameter((Object)((Object)b2), (String)"");
        com.monmmo.client.a.b b3 = this.f;
        if (b3 == null) {
            return;
        }
        com.monmmo.client.a.b b4 = b3;
        if (b2 == this.g) {
            return;
        }
        this.g = b2;
        if (b2 == com.monmmo.client.z.c$b.b) {
            b4.p();
        }
    }

    public final void a(int n2) {
        com.monmmo.client.a.b b2 = this.f;
        if (b2 == null) {
            return;
        }
        com.monmmo.client.a.b b3 = b2;
        Object[] objectArray = new Pair[]{TuplesKt.to((Object)((Object)com.monmmo.client.z.c$b.a), null), TuplesKt.to((Object)((Object)com.monmmo.client.z.c$b.b), (Object)((Object)com.monmmo.client.a.h.b)), TuplesKt.to((Object)((Object)com.monmmo.client.z.c$b.b), (Object)((Object)com.monmmo.client.a.h.c))};
        List list = CollectionsKt.listOf((Object[])objectArray);
        int n3 = this.g == com.monmmo.client.z.c$b.a ? 0 : (b3.a() == com.monmmo.client.a.h.b ? 1 : 2);
        int n4 = n3 + n2;
        int n5 = list.size();
        int n6 = n4 % n5;
        Pair pair = (Pair)list.get(n6 + (n5 & ((n6 ^ n5) & (n6 | -n6)) >> 31));
        com.monmmo.client.z.c$b b4 = (com.monmmo.client.z.c$b)((Object)pair.component1());
        h h2 = (h)((Object)pair.component2());
        if (h2 != null) {
            b3.a(h2);
        }
        this.a(b4);
    }

    @Override
    public String a() {
        return this.j;
    }

    @Override
    public String b() {
        return this.k;
    }

    @Override
    public boolean k() {
        return this.l;
    }

    public final List c() {
        c c2;
        CharSequence charSequence;
        Object[] objectArray;
        int n2;
        Object[] objectArray2;
        boolean bl2;
        int n3;
        List list = this.b.h(this.b.c());
        Iterable iterable = list;
        boolean bl3 = false;
        if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
            n3 = 0;
        } else {
            int n4 = 0;
            for (Object t2 : iterable) {
                bl2 = (Boolean)t2;
                boolean bl4 = false;
                if (!bl2 || ++n4 >= 0) continue;
                CollectionsKt.throwCountOverflow();
            }
            n3 = n4;
        }
        int n5 = n3;
        boolean bl5 = this.b.b() >= 0L;
        bl3 = this.b.d() == 1;
        Object[] objectArray3 = objectArray2 = new c[7];
        int n6 = 0;
        CharSequence charSequence2 = this.b.a();
        if (charSequence2.length() == 0) {
            n2 = n6;
            objectArray = objectArray3;
            boolean bl6 = false;
            String string = "?";
            objectArray3 = objectArray;
            n6 = n2;
            charSequence = string;
        } else {
            charSequence = charSequence2;
        }
        DefaultConstructorMarker defaultConstructorMarker = null;
        int n7 = 16;
        boolean bl7 = false;
        boolean bl8 = true;
        d[] dVals = d.class.getEnumConstants();
        d d2 = !bl5 ? dVals[1] : (bl3 ? dVals[3] : dVals[2]);
        String string = !bl5 ? "?" : (bl3 ? "Female" : "Male");
        String string2 = (String)charSequence;
        objectArray3[n6] = new c(string2, string, d2, bl8, bl7, n7, defaultConstructorMarker);
        objectArray2[1] = new c("ID", this.p() + "   " + this.q(), bl5 ? dVals[0] : dVals[1], false, false, 24, null);
        objectArray2[2] = new c("Money", com.monmmo.client.z.m.b.a(com.monmmo.client.z.m.b.a, this.b.e(), false, 2, null), null, false, false, 28, null);
        Integer n8 = this.b.g();
        n2 = 3;
        objectArray = objectArray2;
        bl2 = false;
        objectArray[n2] = c2 = n8 == null ? new c("Mon Points", "?", dVals[1], false, false, 24, null) : new c("Mon Points", ba.a.a(n8), null, false, true, 12, null);
        objectArray2[4] = new c("Pokedex", this.c.d() + " seen    " + this.c.e() + " caught", null, false, false, 28, null);
        objectArray2[5] = new c("Badges", n5 + "/" + list.size() + (this.b.p() == 0 ? "   (no flag banks)" : ""), this.b.p() == 0 ? dVals[1] : dVals[0], false, false, 24, null);
        objectArray2[6] = new c("Level cap", this.b.n(), this.b.l() ? dVals[0] : dVals[1], false, false, 24, null);
        return CollectionsKt.listOf((Object[])objectArray2);
    }

    private final String p() {
        String string;
        if (this.b.b() >= 0L) {
            String string2 = "%05d";
            Locale locale = Locale.ROOT;
            Object[] objectArray = new Object[]{this.b.b() & 0xFFFFL};
            String string3 = String.format(locale, string2, Arrays.copyOf(objectArray, objectArray.length));
            string = string3;
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
        } else {
            string = "?";
        }
        return string;
    }

    private final String q() {
        return this.b.c() >= 0 ? aa.a.a(this.b.c()) : "?";
    }

    public final String n() {
        return "Time " + an.a.a(this.b.j());
    }

    public final List o() {
        Iterable iterable = this.b.h(this.b.c());
        boolean bl2 = false;
        Iterable iterable2 = iterable;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)iterable, (int)10));
        boolean bl3 = false;
        int n2 = 0;
        for (Object t2 : iterable2) {
            int n3;
            if ((n3 = n2++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            boolean bl4 = (Boolean)t2;
            int n4 = n3;
            Collection collection2 = collection;
            boolean bl5 = false;
            collection2.add(new a(this.b.c(), n4, bl4));
        }
        return (List)collection;
    }

    @Override
    public void a(l l2, com.monmmo.client.z.l.a a2, dt dt2) {
        Intrinsics.checkNotNullParameter((Object)l2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)dt2, (String)"");
        this.m.a(dt2);
        db db2 = dt2.a();
        com.monmmo.client.z.l.a a3 = dj.a.a(l2, a2, this.b(), this.e, db2);
        com.monmmo.client.a.b b2 = this.f;
        if (b2 == null) {
            this.a(l2, a3, dt2, db2);
            return;
        }
        Pair pair = bh.a.c(a3, l2.a(db2.H()) + 4.0f);
        com.monmmo.client.z.l.a a4 = (com.monmmo.client.z.l.a)pair.component1();
        com.monmmo.client.z.l.a a5 = (com.monmmo.client.z.l.a)pair.component2();
        if (this.g == com.monmmo.client.z.c$b.b) {
            com.monmmo.client.z.c$a a6;
            this.h = a6 = com.monmmo.client.z.c.a.a(l2, new com.monmmo.client.z.l.a(a5.a(), a5.b(), a5.c(), a5.d() + a4.d()), b2, this.e, db2.H(), this.d);
            this.i = a6.a();
            return;
        }
        this.h = null;
        this.i = com.monmmo.client.z.c.a.a(a4, a4.d());
        com.monmmo.client.z.c.a.a(l2, this.e, this.i, this.g, db2.H());
        this.a(l2, a5, dt2, db2);
    }

    @Override
    public boolean a(float f2, float f3, com.monmmo.client.z.l.a a2) {
        Object v1;
        block4: {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            com.monmmo.client.a.b b2 = this.f;
            if (b2 == null) {
                return false;
            }
            com.monmmo.client.a.b b3 = b2;
            com.monmmo.client.z.c$a a3 = this.h;
            if (this.g == com.monmmo.client.z.c$b.b && a3 != null) {
                return com.monmmo.client.z.c.a.a(a3, b3, f2, f3, (arg_0) -> {
                    this.a((com.monmmo.client.z.c$b)((Object)arg_0));
                    return Unit.INSTANCE;
                });
            }
            Iterable iterable = this.i;
            boolean bl2 = false;
            for (Object t2 : iterable) {
                Pair pair = (Pair)t2;
                boolean bl3 = false;
                if (!((com.monmmo.client.z.l.a)pair.getSecond()).a(f2, f3)) continue;
                v1 = t2;
                break block4;
            }
            v1 = null;
        }
        Pair pair = (Pair)v1;
        if (pair != null) {
            Pair pair2 = pair;
            boolean bl4 = false;
            this.a((com.monmmo.client.z.c$b)((Object)pair2.getFirst()));
            return true;
        }
        return false;
    }

    private final void a(l l2, com.monmmo.client.z.l.a area, dt dt2, db db2) {
        float gap = Math.max(10.0f, db2.e());
        float font = db2.H();
        float pad = gap * 1.2f;
        float topH = Math.min(area.d() * 0.43f, Math.max(150.0f, l2.a(font) * 11.0f));
        float half = (area.c() - gap) / 2.0f;
        com.monmmo.client.z.l.a profile = new com.monmmo.client.z.l.a(area.a(), area.e() - topH, half, topH);
        com.monmmo.client.z.l.a records = new com.monmmo.client.z.l.a(profile.f() + gap, profile.b(), half, topH);
        this.dgCard(l2, profile);
        this.dgCard(l2, records);
        float portrait = Math.min(topH * 0.34f, half * 0.25f);
        com.monmmo.client.z.l.a avatar = new com.monmmo.client.z.l.a(profile.a() + pad, profile.e() - pad - portrait, portrait, portrait);
        this.dgCard(l2, avatar);
        TextureRegion art = this.dgPortrait();
        if (art != null) {
            float fit = Math.min((portrait - 8.0f) / art.getRegionWidth(), (portrait - 8.0f) / art.getRegionHeight());
            l2.a(art, avatar.a() + (portrait - art.getRegionWidth() * fit) / 2.0f, avatar.b() + (portrait - art.getRegionHeight() * fit) / 2.0f, art.getRegionWidth() * fit, art.getRegionHeight() * fit);
        }
        float nameX = avatar.f() + pad;
        l2.a(this.e.g(), l2.a(this.b.a().toUpperCase(Locale.ROOT), profile.f() - nameX - pad, font * 1.15f), nameX, avatar.e() - l2.a(font) * 0.5f, font * 1.15f);
        String gender = this.b.d() == 1 ? "Female \u2640" : "Male \u2642";
        float genderW = l2.a(gender, font) + 12.0f;
        l2.a(new Color(0.13f, 0.22f, 0.39f, 0.9f), new Color(0.28f, 0.39f, 0.60f, 0.9f), nameX, avatar.b() + 2.0f, genderW, l2.a(font) + 7.0f, 4.0f, 1.0f);
        l2.a(new Color(0.62f, 0.74f, 0.98f, 1.0f), gender, nameX + 6.0f, avatar.b() + l2.a(font) + 4.0f, font);
        List rows = this.c();
        java.util.List<Integer> regions = new ArrayList<Integer>();
        regions.add(this.b.c());
        for (int region = 0; region < 5; region++) {
            if (region == this.b.c()) continue;
            if (this.b.h(region).contains(Boolean.TRUE)) regions.add(region);
        }
        int earned = 0;
        int totalBadges = 0;
        int totalRows = 0;
        for (int region : regions) {
            List regionFlags = this.b.h(region);
            int visible = region == 4 ? Math.min(8, regionFlags.size()) : regionFlags.size();
            totalBadges += visible;
            totalRows += Math.max(1, (visible + 7) / 8);
            for (int i = 0; i < visible; i++) if (Boolean.TRUE.equals(regionFlags.get(i))) earned++;
        }
        float rowH = (profile.d() - portrait - 2.5f * pad) / 3.0f;
        for (int i = 0; i < 3; i++) {
            c row = (c)rows.get(i + 1);
            this.dgRecord(l2, profile, row.a(), row.b(), avatar.b() - pad - i * rowH, rowH, font, pad);
        }
        l2.a(this.e.h(), "RECORDS", records.a() + pad, records.e() - pad, font);
        float recH = (records.d() - pad * 3.0f) / 4.0f;
        String[] labels = {"Pokedex", "Badges Earned", "Level Cap", "Time Played"};
        String[] values = {this.c.d() + " Seen  /  " + this.c.e() + " Caught", earned + " / " + totalBadges, this.b.n(), an.a.a(this.b.j())};
        for (int i = 0; i < 4; i++) this.dgRecord(l2, records, labels[i], values[i], records.e() - pad * 2.5f - i * recH, recH, font, pad);
        float railY = records.e() - pad * 2.5f - recH * 0.45f;
        float railW = records.c() - pad * 2.0f;
        l2.a(new Color(0.20f, 0.22f, 0.36f, 1.0f), records.a() + pad, railY, railW, 4.0f, 2.0f);
        float progress = Math.min(1.0f, this.c.d() / (float)Math.max(1, this.d.c().size()));
        if (progress > 0.0f) l2.a(new Color(0.38f, 0.40f, 0.63f, 1.0f), records.a() + pad, railY, railW * progress, 4.0f, 2.0f);
        com.monmmo.client.z.l.a badges = new com.monmmo.client.z.l.a(area.a(), area.b(), area.c(), Math.max(1.0f, area.d() - topH - gap));
        this.dgCard(l2, badges);
        float dgPulse = 0.5f + 0.5f * (float)Math.sin((double)(System.currentTimeMillis() % 2400L) * 2.0 * Math.PI / 2400.0);
        l2.a(this.e.h(), "LEAGUE BADGES  -  " + earned + " / " + totalBadges + " EARNED", badges.a() + pad, badges.e() - pad, font);
        float dgLineH = l2.a(font);
        float dgRowPitch = Math.max(1.0f, (badges.d() - pad * 2.0f - dgLineH - (float)regions.size() * (dgLineH + gap) - pad) / (float)Math.max(1, totalRows));
        float dgCursorY = badges.e() - pad * 2.0f - dgLineH;
        for (int r = 0; r < regions.size(); r++) {
            int region = regions.get(r); List flags = this.b.h(region);
            if (region == 4 && flags.size() > 8) flags = flags.subList(0, 8);
            int count = 0;
            for (Object flag : flags) if (Boolean.TRUE.equals(flag)) count++;
            l2.a(this.e.g(), aa.a.a(region) + " League (" + count + " / " + flags.size() + " Earned)", badges.a() + pad, dgCursorY, font);
            dgCursorY -= dgLineH + gap;
            float cellW = (badges.c() - pad * 2.0f) / 8.0f;
            int badgeRows = Math.max(1, (flags.size() + 7) / 8);
            float cellH = Math.max(1.0f, dgRowPitch - gap * 0.6f);
            String[][] names = {{"Boulder", "Cascade", "Thunder", "Rainbow", "Soul", "Marsh", "Volcano", "Earth"}, {"Stone", "Knuckle", "Dynamo", "Heat", "Balance", "Feather", "Mind", "Rain"}, {"Trio", "Basic", "Insect", "Bolt", "Quake", "Jet", "Freeze", "Legend"}, {"Coal", "Forest", "Cobble", "Fen", "Relic", "Mine", "Icicle", "Beacon"}, {"Zephyr", "Hive", "Plain", "Fog", "Storm", "Mineral", "Glacier", "Rising"}};
            for (int row = 0; row < badgeRows; row++) {
                float rowBottom = dgCursorY - (float)(row + 1) * dgRowPitch;
                for (int col = 0; col < 8; col++) {
                    int i = row * 8 + col;
                    if (i >= flags.size()) break;
                    com.monmmo.client.z.l.a cell = new com.monmmo.client.z.l.a(badges.a() + pad + (float)col * cellW, rowBottom + (dgRowPitch - cellH) * 0.5f, cellW - gap * 0.5f, cellH);
                    this.dgCard(l2, cell);
                    Texture badge = this.d.b(region, i);
                    if (badge != null) {
                        float labelFont = font * 0.72f;
                        float labelH = l2.a(labelFont);
                        float sz = Math.max(1.0f, Math.min(cell.c() - 10.0f, cell.d() - labelH - 10.0f));
                        float bx = cell.a() + (cell.c() - sz) / 2.0f;
                        float by = cell.b() + labelH + (cell.d() - labelH - sz) / 2.0f;
                        if (Boolean.TRUE.equals(flags.get(i))) {
                            float bcx = bx + sz * 0.5f;
                            float bcy = by + sz * 0.5f;
                            float glow = sz * (1.16f + 0.12f * dgPulse);
                            l2.a(new Color(0.58f, 0.47f, 1.0f, 0.13f + 0.18f * dgPulse), bcx - glow * 0.5f, bcy - glow * 0.5f, glow, glow, glow * 0.5f);
                            float pulseSz = sz * (1.0f + 0.035f * dgPulse);
                            l2.b(badge, bcx - pulseSz * 0.5f, bcy - pulseSz * 0.5f, pulseSz, pulseSz);
                        } else {
                            this.a(l2, badge, bx, by, sz);
                        }
                        String badgeName;
                        if (region == 4 && i >= 8 && i - 8 < names[0].length) badgeName = names[0][i - 8];
                        else if (region >= 0 && region < names.length && i < names[region].length) badgeName = names[region][i];
                        else badgeName = String.valueOf(i + 1);
                        l2.c(this.e.h(), l2.a(badgeName, cell.c() - 4.0f, labelFont), cell.a() + cell.c() / 2.0f, cell.b() + labelH + 3.0f, labelFont);
                    }
                }
            }
            dgCursorY -= (float)badgeRows * dgRowPitch;
        }
    }

    private void dgCard(l draw, com.monmmo.client.z.l.a r) {
        draw.a(new Color(0.10f, 0.12f, 0.22f, 0.88f), new Color(0.30f, 0.32f, 0.47f, 0.8f), r.a(), r.b(), r.c(), r.d(), 10.0f, 1.1f);
    }

    private void dgRecord(l draw, com.monmmo.client.z.l.a r, String label, String value, float y, float height, float font, float pad) {
        draw.a(this.e.h(), label, r.a() + pad, y, font);
        draw.b(this.e.g(), draw.a(value, r.c() * 0.56f, font), r.f() - pad, y, font);
        draw.a(new Color(0.29f, 0.31f, 0.44f, 0.45f), r.a() + pad, y - height + 5.0f, r.c() - pad * 2.0f, 1.0f);
    }

    private TextureRegion dgPortrait() {
        try {
            com.badlogic.gdx.ApplicationListener listener = com.badlogic.gdx.Gdx.app == null ? null : com.badlogic.gdx.Gdx.app.getApplicationListener();
            if (!(listener instanceof com.monmmo.client.aa)) return null;
            com.monmmo.client.aa client = (com.monmmo.client.aa)listener;
            com.monmmo.client.ab.bl sprite = com.monmmo.client.aa.bN(client);
            if (sprite == null) sprite = com.monmmo.client.aa.bY(client);
            return sprite == null ? null : this.dgSpriteRegion(sprite);
        } catch (Throwable ignored) { return null; }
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

    private final void a(l l2, com.monmmo.client.z.l.a a2, c c2, db db2) {
        com.monmmo.client.z.l.a a3 = bh.a.a(a2, 12.0f);
        Color color = c2.d() ? this.e.g() : this.e.h();
        l2.a(color, l2.a(c2.a(), a3.c() * 0.66f, db2.G()), a3.a(), dj.a.a(l2, a3, db2.G()), db2.G());
        ba.a.a(l2, c2.e() ? this.d.h() : null, c2.c().a(this.e), c2.b(), a3.f(), dj.a.a(l2, a3, db2.H()), db2.H());
    }

    private final void a(l l2, com.monmmo.client.z.l.a a2, db db2) {
        com.monmmo.client.z.l.a a3;
        List list = this.o();
        if (list.isEmpty()) {
            return;
        }
        com.monmmo.client.z.l.a a4 = bh.a.a(a2, 12.0f);
        int n2 = this.r();
        float f2 = a4.d() / (float)n2;
        Iterable iterable = (Iterable)RangesKt.until((int)0, (int)n2);
        List<Object> collected = new ArrayList<Object>();
        IntIterator intIt = (IntIterator)iterable.iterator();
        while (intIt.hasNext()) {
            int n5 = intIt.nextInt();
            a3 = new com.monmmo.client.z.l.a(a4.a(), a4.b() + (float)(n2 - 1 - n5) * f2, a4.c(), f2);
            CollectionsKt.addAll(collected, bh.a.b(a3, 8));
        }
        List list2 = collected;
        Iterator slotIt = ((Iterable)CollectionsKt.take((Iterable)list2, (int)list.size())).iterator();
        int n3 = 0;
        while (slotIt.hasNext()) {
            int n6 = n3++;
            com.monmmo.client.z.l.a slotRect = (com.monmmo.client.z.l.a)slotIt.next();
            a a5 = (a)list.get(n6);
            Texture texture = this.d.b(a5.a(), a5.b());
            float f3 = RangesKt.coerceAtLeast((float)(Math.min(slotRect.c(), slotRect.d()) - db2.e()), (float)1.0f);
            float f4 = slotRect.a() + (slotRect.c() - f3) / 2.0f;
            float f5 = slotRect.b() + (slotRect.d() - f3) / 2.0f;
            if (a5.c() && texture != null) {
                l2.b(texture, f4, f5, f3, f3);
                continue;
            }
            Texture ballTex = a5.c() ? this.d.d().b("party/member-ball") : null;
            if (ballTex != null) {
                l2.a(ballTex, f4, f5, f3, f3);
                continue;
            }
            l2.a(
                this.m.a(0.082f, 0.098f, 0.188f, a5.c() ? 0.85f : 0.65f),
                this.m.a(a5.c() ? 0.741f : 0.475f, a5.c() ? 0.604f : 0.498f, a5.c() ? 1.0f : 0.627f, a5.c() ? 0.80f : 0.42f),
                f4, f5, f3, f3, 7.0f, a5.c() ? 1.3f : 1.0f
            );
            if (texture != null) {
                this.a(l2, texture, f4, f5, f3);
                continue;
            }
            l2.c(a5.c() ? this.e.i() : this.e.h(), String.valueOf(n6 + 1), f4 + f3 / 2.0f, dj.a.a(l2, new com.monmmo.client.z.l.a(f4, f5, f3, f3), db2.H()), db2.H());
        }
    }

    private final void a(l l2, Texture texture, float f2, float f3, float f4) {
        float f5 = f4 * 0.8f;
        float f6 = Math.min(f5 / (float)texture.getWidth(), f5 / (float)texture.getHeight());
        float f7 = (float)texture.getWidth() * f6;
        float f8 = (float)texture.getHeight() * f6;
        l2.a(new TextureRegion(texture), f2 + (f4 - f7) / 2.0f, f3 + (f4 - f8) / 2.0f, f7, f8, this.m.a(0.05f, 0.05f, 0.05f, 0.6f));
    }

    private final int r() {
        return RangesKt.coerceAtLeast((int)((this.b.h(this.b.c()).size() + 8 - 1) / 8), (int)1);
    }

    @Override
    public boolean a(int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return this.n.a(n2);
    }

    @Override
    public boolean a(n n2) {
        int n3;
        Intrinsics.checkNotNullParameter((Object)n2, (String)"");
        if (n2.b() == com.monmmo.d.n.a.c) {
            return false;
        }
        com.monmmo.client.a.b b2 = this.f;
        if (b2 != null) {
            switch (mapAction(n2.a())) {
                case 1: {
                    this.a(-1);
                    return true;
                }
                case 2: {
                    this.a(1);
                    return true;
                }
            }
            if (this.g == com.monmmo.client.z.c$b.b) {
                switch (mapAction(n2.a())) {
                    case 3:
                        b2.a(-1, 0);
                        return true;
                    case 4:
                        b2.a(1, 0);
                        return true;
                    case 5:
                        b2.a(0, -1);
                        return true;
                    case 6:
                        b2.a(0, 1);
                        return true;
                    case 7:
                        return b2.r();
                    case 8:
                        return b2.s();
                    default:
                        return false;
                }
            }
        }
        int n4 = RangesKt.coerceAtLeast((int)this.n.a().b(), (int)1);
        switch (mapAction(n2.a())) {
            case 5: {
                n3 = -1;
                break;
            }
            case 6: {
                n3 = 1;
                break;
            }
            case 1: {
                n3 = -n4;
                break;
            }
            case 2: {
                n3 = n4;
                break;
            }
            default: {
                return false;
            }
        }
        int n5 = n3;
        this.n.a(n5);
        return true;
    }

    @Override
    public void m() {
        block1: {
            this.n.b();
            if (this.g != com.monmmo.client.z.c$b.b) break block1;
            com.monmmo.client.a.b b2 = this.f;
            if (b2 != null) {
                b2.p();
            }
        }
    }

    @Override
    public void e() {
        this.m.a();
    }

    private static final Unit a(dl dl2, l l2, List list, db db2, int n2, com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        dl2.a(l2, a2, (c)list.get(n2), db2);
        return Unit.INSTANCE;
    }

    public static final class a {
        private final int a;
        private final int b;
        private final boolean c;

        public a(int n2, int n3, boolean bl2) {
            this.a = n2;
            this.b = n3;
            this.c = bl2;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public String toString() {
            return "BadgeCell(region=" + this.a + ", index=" + this.b + ", earned=" + this.c + ")";
        }

        public int hashCode() {
            int n2 = Integer.hashCode(this.a);
            n2 = n2 * 31 + Integer.hashCode(this.b);
            n2 = n2 * 31 + Boolean.hashCode(this.c);
            return n2;
        }

        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }
            if (!(object instanceof a)) {
                return false;
            }
            a a2 = (a)object;
            if (this.a != a2.a) {
                return false;
            }
            if (this.b != a2.b) {
                return false;
            }
            return this.c == a2.c;
        }
    }

    private static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static final class c {
        private final String a;
        private final String b;
        private final d c;
        private final boolean d;
        private final boolean e;

        public c(String string, String string2, d d2, boolean bl2, boolean bl3) {
            Intrinsics.checkNotNullParameter((Object)string, (String)"");
            Intrinsics.checkNotNullParameter((Object)string2, (String)"");
            Intrinsics.checkNotNullParameter((Object)((Object)d2), (String)"");
            this.a = string;
            this.b = string2;
            this.c = d2;
            this.d = bl2;
            this.e = bl3;
        }

        public /* synthetic */ c(String string, String string2, d d2, boolean bl2, boolean bl3, int n2, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n2 & 4) != 0) {
                d2 = d.class.getEnumConstants()[0];
            }
            if ((n2 & 8) != 0) {
                bl2 = false;
            }
            if ((n2 & 0x10) != 0) {
                bl3 = false;
            }
            this(string, string2, d2, bl2, bl3);
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.b;
        }

        public final d c() {
            return this.c;
        }

        public final boolean d() {
            return this.d;
        }

        public final boolean e() {
            return this.e;
        }

        public String toString() {
            return "Line(label=" + this.a + ", value=" + this.b + ", tone=" + this.c + ", strong=" + this.d + ", monPoints=" + this.e + ")";
        }

        public int hashCode() {
            int n2 = this.a.hashCode();
            n2 = n2 * 31 + this.b.hashCode();
            n2 = n2 * 31 + this.c.hashCode();
            n2 = n2 * 31 + Boolean.hashCode(this.d);
            n2 = n2 * 31 + Boolean.hashCode(this.e);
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
            if (!Intrinsics.areEqual((Object)this.a, (Object)c2.a)) {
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
            return this.e == c2.e;
        }
    }

    public static enum d {
        a,
        b,
        c,
        d;

        public final Color a(bs bs2) {
            Intrinsics.checkNotNullParameter((Object)bs2, (String)"");
            switch (this.ordinal()) {
                case 0:
                    return bs2.g();
                case 1:
                    return bs2.h();
                case 2:
                    return bs2.s();
                case 3:
                    return bs2.t();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
    }

    private static final int mapAction(com.monmmo.d.a act) {
        if (act == com.monmmo.d.a.h) return 1;
        if (act == com.monmmo.d.a.i) return 2;
        if (act == com.monmmo.d.a.c) return 3;
        if (act == com.monmmo.d.a.d) return 4;
        if (act == com.monmmo.d.a.a) return 5;
        if (act == com.monmmo.d.a.b) return 6;
        if (act == com.monmmo.d.a.e) return 7;
        if (act == com.monmmo.d.a.f) return 8;
        return 0;
    }

    public static final class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] nArray = new int[com.monmmo.d.a.values().length];
            try {
                nArray[com.monmmo.d.a.h.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.i.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.c.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.d.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.a.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.b.ordinal()] = 6;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.e.ordinal()] = 7;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[com.monmmo.d.a.f.ordinal()] = 8;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            a = nArray;
        }
    }
}
