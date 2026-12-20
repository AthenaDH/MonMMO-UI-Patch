/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.Batch
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.GlyphLayout
 *  com.badlogic.gdx.graphics.g2d.NinePatch
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.math.MathKt
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 */
package com.monmmo.client.z.b;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.monmmo.client.z.b.an;
import com.monmmo.client.z.b.cv;
import com.monmmo.client.z.b.cx;
import com.monmmo.client.z.b.cy;
import com.monmmo.client.z.b.dd;
import com.monmmo.client.z.b.i;
import com.monmmo.client.z.b.s;
import com.monmmo.client.z.cd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

public final class cw {
    public static final a a = new a(null);
    private final SpriteBatch b;
    private final Texture c;
    private final cy d;
    private final BitmapFont e;
    private final float f;
    private final float g;
    private com.monmmo.client.z.l.a h;
    private float i;
    private final GlyphLayout j;
    private float k;
    private String l;
    private String m;
    private static final List n;
    private static final Color o;
    private static final Color p;
    private static final Color q;
    private static final Color r;
    private static final Color s;
    private static final Color t;
    private static final Color u;
    private static final Color v;
    private static final Color w;
    private static final Color x;
    private static final Color y;
    private static final Color z;
    private static Pair A;
    private static cy B;
    private static int C;
    private static final Color D;
    private static final Color E;
    private static final Color F;
    private static final Color G;
    private static final Color H;
    private static final Color I;
    private static final List J;
    private static final Color K;
    private static final Color L;
    private static final Color M;
    private static final Color N;

    public cw(SpriteBatch spriteBatch, Texture texture, cy cy2, BitmapFont bitmapFont, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)texture, (String)"");
        Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        this.b = spriteBatch;
        this.c = texture;
        this.d = cy2;
        this.e = bitmapFont;
        this.f = f2;
        this.g = f3;
        this.h = new com.monmmo.client.z.l.a(0.0f, 0.0f, this.f, this.g);
        this.i = 1.0f;
        this.j = new GlyphLayout();
    }

    public final com.monmmo.client.z.l.a a() {
        return this.h;
    }

    public final float b() {
        return this.i;
    }

    public final void a(com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        this.h = a2;
        this.i = a.a(a2, this.d);
        this.k = f2 * 1000.0f;
    }

    private final BitmapFont d(String string) {
        BitmapFont bitmapFont = this.d.d(string);
        if (bitmapFont == null) {
            bitmapFont = this.e;
        }
        return bitmapFont;
    }

    private final String a(String string, String string2) {
        boolean bl2;
        String string3;
        block3: {
            string3 = this.d.a(string, string2);
            Iterable iterable = (Iterable)java.util.Arrays.asList((Object[])com.monmmo.client.z.b.i.a.class.getEnumConstants());
            boolean bl3 = false;
            if (iterable instanceof Collection && ((Collection)iterable).isEmpty()) {
                bl2 = false;
            } else {
                for (Object t2 : iterable) {
                    com.monmmo.client.z.b.i.a a2 = (com.monmmo.client.z.b.i.a)((Object)t2);
                    boolean bl4 = false;
                    if (!StringsKt.equals((String)a2.name(), (String)string3, (boolean)true)) continue;
                    bl2 = true;
                    break block3;
                }
                bl2 = false;
            }
        }
        return bl2 || n.contains(string3) ? string3 : string2;
    }

    private final int a(String string, int n2) {
        String string2 = this.d.a(string, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"");
        return switch (((Object)StringsKt.trim((CharSequence)string2)).toString()) {
            case "bottomleft", "left", "topleft" -> 0;
            case "top", "bottom", "center", "centre" -> 1;
            case "topright", "right", "bottomright" -> 2;
            default -> n2;
        };
    }

    private final float e(String string) {
        BitmapFont bitmapFont = this.d(string);
        float f2 = this.d.e(string) * this.i;
        bitmapFont.getData().setScale(1.0f);
        float f3 = bitmapFont.getCapHeight() > 0.0f ? bitmapFont.getCapHeight() / 0.714f : 1.0f;
        return f3 > 0.0f ? f2 / f3 : this.i;
    }

    public final float a(String string, String string2, float f2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        BitmapFont bitmapFont = this.d(string2);
        bitmapFont.getData().setScale(this.b(string2, f2));
        this.j.setText(bitmapFont, (CharSequence)string);
        return this.j.width;
    }

    public static /* synthetic */ float a(cw cw2, String string, String string2, float f2, int n2, Object object) {
        if ((n2 & 2) != 0) {
            string2 = "title";
        }
        if ((n2 & 4) != 0) {
            f2 = 0.0f;
        }
        return cw2.a(string, string2, f2);
    }

    private final float b(String string, float f2) {
        float f3 = this.e(string);
        if (f2 <= 0.0f) {
            return f3;
        }
        float f4 = this.a(string);
        return f4 > 0.0f ? f3 * f2 / f4 : f3;
    }

    public final float a(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        BitmapFont bitmapFont = this.d(string);
        bitmapFont.getData().setScale(this.e(string));
        return bitmapFont.getCapHeight();
    }

    public final float a(String string, float f2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        float f3 = this.a(string);
        float f4 = this.b(string);
        if (f3 <= 0.0f) {
            return f3;
        }
        float f5 = f3 + f4;
        return f5 <= f2 ? f3 : RangesKt.coerceAtLeast((float)(f3 * f2 / f5), (float)1.0f);
    }

    public final float b(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        BitmapFont bitmapFont = this.d(string);
        bitmapFont.getData().setScale(this.e(string));
        return -bitmapFont.getDescent();
    }

    public final float c(String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        BitmapFont bitmapFont = this.d(string);
        bitmapFont.getData().setScale(this.e(string));
        return bitmapFont.getLineHeight();
    }

    public final void a(String string, float f2, float f3, String string2, Color color, float f4, int n2, float f5, float f6, float f7, Color color2) {
        Color color3;
        boolean bl2;
        float f8;
        BitmapFont bitmapFont;
        Color color4;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        if (f5 <= 0.0f) {
            return;
        }
        if (((CharSequence)string).length() == 0) {
            return;
        }
        BitmapFont bitmapFont2 = this.d(string2);
        float f9 = this.b(string2, f6);
        bitmapFont2.getData().setScale(f9);
        Object object = string;
        if (this.a((String)object, string2, f6) > f4 + 0.5f) {
            while (((CharSequence)object).length() > 0 && this.a((String)object + "...", string2, f6) > f4 + 0.5f) {
                object = StringsKt.dropLast((String)object, (int)1);
            }
            object = (String)object + "...";
        }
        bitmapFont2.getData().setScale(f9);
        float f10 = this.a((String)object, string2, f6);
        float f11 = MathKt.roundToInt((float)(switch (n2) {
            case 2 -> f2 - f10;
            case 1 -> f2 - f10 / 2.0f;
            default -> f2;
        }));
        float f12 = MathKt.roundToInt((float)f3);
        float f13 = this.d.b("font." + string2 + ".shadow", 0.0f) * this.i;
        if (f13 > 0.0f) {
            Color color5;
            color4 = color5 = L.set(this.d.b("font." + string2 + ".shadowColor", "000000"));
            bitmapFont = bitmapFont2;
            boolean bl3 = false;
            color4.a = this.d.b("font." + string2 + ".shadowAlpha", 0.8f) * f5;
            bitmapFont.setColor(color5);
            f8 = Math.max(1.0f, (float)MathKt.roundToInt((float)f13));
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11 + f8, f12 - f8);
        }
        if ((f8 = (f7 >= 0.0f ? f7 : this.d.f(string2)) * this.i) > 0.0f) {
            Color color6 = color2;
            if (color6 == null) {
                color6 = this.d.g(string2);
            }
            Color color7 = color4 = L.set(color6);
            bitmapFont = bitmapFont2;
            bl2 = false;
            color7.a *= f5;
            bitmapFont.setColor(color4);
            float f14 = Math.max(1.0f, (float)MathKt.roundToInt((float)f8));
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11 - f14, f12);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11 + f14, f12);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11, f12 - f14);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11, f12 + f14);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11 - f14, f12 - f14);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11 + f14, f12 - f14);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11 - f14, f12 + f14);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11 + f14, f12 + f14);
        }
        if ((color3 = color) == null) {
            color3 = this.d.h(string2);
        }
        Color color8 = color4 = L.set(color3);
        bitmapFont = bitmapFont2;
        bl2 = false;
        color8.a *= f5;
        bitmapFont.setColor(color4);
        bitmapFont2.draw((Batch)this.b, (CharSequence)object, f11, f12);
        bitmapFont2.setColor(Color.WHITE);
    }

    public static /* synthetic */ void a(cw cw2, String string, float f2, float f3, String string2, Color color, float f4, int n2, float f5, float f6, float f7, Color color2, int n3, Object object) {
        if ((n3 & 8) != 0) {
            string2 = "title";
        }
        if ((n3 & 0x10) != 0) {
            color = null;
        }
        if ((n3 & 0x20) != 0) {
            f4 = Float.MAX_VALUE;
        }
        if ((n3 & 0x40) != 0) {
            n2 = 0;
        }
        if ((n3 & 0x80) != 0) {
            f5 = 1.0f;
        }
        if ((n3 & 0x100) != 0) {
            f6 = 0.0f;
        }
        if ((n3 & 0x200) != 0) {
            f7 = -1.0f;
        }
        if ((n3 & 0x400) != 0) {
            color2 = null;
        }
        cw2.a(string, f2, f3, string2, color, f4, n2, f5, f6, f7, color2);
    }

    public final void a(com.monmmo.client.z.l.a a2, Color color, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        this.b.setColor(color.r, color.g, color.b, color.a * f2);
        this.b.draw(this.c, (float)MathKt.roundToInt((float)a2.a()), (float)MathKt.roundToInt((float)a2.b()), (float)MathKt.roundToInt((float)a2.c()), (float)MathKt.roundToInt((float)a2.d()));
        this.b.setColor(Color.WHITE);
    }

    public static /* synthetic */ void a(cw cw2, com.monmmo.client.z.l.a a2, Color color, float f2, int n2, Object object) {
        if ((n2 & 4) != 0) {
            f2 = 1.0f;
        }
        cw2.a(a2, color, f2);
    }

    public final void a(String string, com.monmmo.client.z.l.a a2, Color color, float f2, boolean bl2, Color color2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Texture texture = this.d.b(string);
        if (texture == null) {
            Color color3 = color2;
            if (color3 == null) {
                color3 = color;
            }
            this.a(a2, color3, f2);
            return;
        }
        Color color4 = color2;
        if (color4 == null) {
            color4 = Color.WHITE;
        }
        Color color5 = color4;
        this.b.setColor(color5.r, color5.g, color5.b, f2);
        this.b.draw(texture, a2.a(), a2.b(), a2.c(), a2.d(), 0, 0, texture.getWidth(), texture.getHeight(), bl2, false);
        this.b.setColor(Color.WHITE);
    }

    public static /* synthetic */ void a(cw cw2, String string, com.monmmo.client.z.l.a a2, Color color, float f2, boolean bl2, Color color2, int n2, Object object) {
        if ((n2 & 8) != 0) {
            f2 = 1.0f;
        }
        if ((n2 & 0x10) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x20) != 0) {
            color2 = null;
        }
        cw2.a(string, a2, color, f2, bl2, color2);
    }

    public final void a(com.monmmo.client.z.l.a a2, boolean bl2, boolean bl3, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        String string = this.a(bl2, bl3, f2);
        NinePatch ninePatch = this.d.c(string);
        if (ninePatch == null) {
            Color color = bl3 ? o : p;
            Intrinsics.checkNotNull((Object)color);
            cw.a(this, a2, color, 0.0f, 4, null);
            return;
        }
        ninePatch.scale(this.i, this.i);
        ninePatch.draw((Batch)this.b, a2.a(), a2.b(), a2.c(), a2.d());
        ninePatch.scale(1.0f / this.i, 1.0f / this.i);
    }

    public final String a(boolean bl2, boolean bl3, float f2) {
        if (!bl3) {
            return this.d.a("slab.disabled", "button-disabled");
        }
        if (!bl2) {
            return this.d.a("slab.image", "button");
        }
        List list = cw.a.a() ? CollectionsKt.emptyList() : this.d.i("slab.hover.frames");
        float f3 = RangesKt.coerceAtLeast((float)this.d.a("slab.hover.frameMs", 50.0f), (float)1.0f);
        if (!((Collection)list).isEmpty() && f2 >= 0.0f && f2 < (float)list.size() * f3) {
            return (String)list.get(RangesKt.coerceIn((int)((int)(f2 / f3)), (int)0, (int)(list.size() - 1)));
        }
        List list2 = this.d.i("slab.selected.frames");
        if (list2.isEmpty()) {
            return this.d.a("slab.image", "button");
        }
        float f4 = RangesKt.coerceAtLeast((float)this.d.a("slab.selected.frameMs", 400.0f), (float)1.0f);
        return (String)list2.get(RangesKt.coerceAtLeast((int)((int)(this.k / f4)), (int)0) % list2.size());
    }

    public final com.monmmo.client.z.l.a a(float f2, float f3, float f4) {
        int n2;
        Color color;
        float f5 = this.i;
        int n3 = Math.max(3, MathKt.roundToInt((float)(this.d.a("cursor.width", 7.0f) * f5)));
        int n4 = Math.max(5, MathKt.roundToInt((float)(this.d.a("cursor.height", 11.0f) * f5)));
        int n5 = 0;
        int n6 = n4 % 2 == 0 ? n4 + 1 : n4;
        int n7 = Math.max(0, MathKt.roundToInt((float)(this.d.a("cursor.outlineWidth", 1.0f) * f5)));
        float f6 = Math.max(f2 - this.d.a("cursor.gap", 4.0f) * f5, f4 + (float)n3);
        n5 = MathKt.roundToInt((float)(f6 - (float)n3));
        int n8 = MathKt.roundToInt((float)(f3 - (float)n6 / 2.0f));
        int n9 = n6 / 2;
        if (n7 > 0) {
            color = cy.a(this.d, "cursor.outline", "1A1A1A", null, 4, null);
            for (n2 = 0; n2 < n6; ++n2) {
                cw.a(this, new com.monmmo.client.z.l.a(n5 - n7, n8 + n2 - n7, cw.a(n9, n3, n2) + 2 * n7, 1 + 2 * n7), color, 0.0f, 4, null);
            }
        }
        color = cy.a(this.d, "cursor.ink", "E8382E", null, 4, null);
        for (n2 = 0; n2 < n6; ++n2) {
            cw.a(this, new com.monmmo.client.z.l.a(n5, n8 + n2, cw.a(n9, n3, n2), 1.0f), color, 0.0f, 4, null);
        }
        return new com.monmmo.client.z.l.a(n5, n8, n3, n6);
    }

    public final void a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Color color = F;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        this.a(a2, color, this.d.a("dimmer.alpha", 0.45f));
    }

    public final float a(float f2) {
        return cw.a.a() ? 1.0f : RangesKt.coerceIn((float)(f2 / RangesKt.coerceAtLeast((float)this.d.a("slide.ms", 150.0f), (float)1.0f)), (float)0.0f, (float)1.0f);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)a3, (String)"");
        if (f2 >= 1.0f) {
            return a2;
        }
        float f3 = a2.a() - a3.a();
        float f4 = a3.f() - a2.f();
        float f5 = (a2.c() + 8.0f * this.i) * (1.0f - RangesKt.coerceIn((float)f2, (float)0.0f, (float)1.0f));
        return new com.monmmo.client.z.l.a(a2.a() + (f3 <= f4 ? -f5 : f5), a2.b(), a2.c(), a2.d());
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, float f2, float f3, Color color) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Color color2 = q;
        Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
        cw.a(this, string, a2, color2, 0.0f, false, null, 56, null);
        float f4 = f2 * this.i;
        float f5 = RangesKt.coerceAtLeast((float)(a2.c() - 2.0f * f4), (float)0.0f);
        float f6 = f5 * RangesKt.coerceIn((float)f3, (float)0.0f, (float)1.0f);
        if (f6 > 0.0f) {
            cw.a(this, new com.monmmo.client.z.l.a(a2.a() + f4, a2.b() + f4 * 0.5f, f6, a2.d() - f4), color, 0.0f, 4, null);
        }
    }

    public final void b(com.monmmo.client.z.l.a a2, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f3 = Math.max(1.0f, (float)MathKt.roundToInt((float)(this.d.a("bar.xp.pixel", 2.0f) * this.i)));
        Color color = cy.a(this.d, "bar.xp.outline", "212121", null, 4, null);
        Color color2 = cy.a(this.d, "bar.xp.fill", "00BAF3", null, 4, null);
        Color color3 = cy.a(this.d, "bar.xp.fillShade", "00799A", null, 4, null);
        float f4 = MathKt.roundToInt((float)(a2.a() + 8.0f * f3));
        float f5 = MathKt.roundToInt((float)(a2.b() + (a2.d() - 4.0f * f3) / 2.0f));
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(f4, f5, Math.max((float)MathKt.roundToInt((float)(a2.f() - f4)), 3.0f * f3), 4.0f * f3);
        cw.a(this, a3, color, 0.0f, 4, null);
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a() + f3, a3.b() + f3, a3.c() - 2.0f * f3, 2.0f * f3);
        this.a(a4, a4.c(), f3, cy.a(this.d, "bar.xp.track", "F3F3F3", null, 4, null), cy.a(this.d, "bar.xp.trackShade", "9A929A", null, 4, null));
        float f6 = (float)MathKt.roundToInt((float)(a4.c() * RangesKt.coerceIn((float)f2, (float)0.0f, (float)1.0f) / f3)) * f3;
        if (f6 > 0.0f) {
            this.a(a4, f6, f3, color2, color3);
        }
        float f7 = f4 - 8.0f * f3;
        float f8 = a3.e() - f3;
        Iterable iterable = J;
        boolean bl2 = false;
        int n2 = 0;
        for (Object t2 : iterable) {
            int n3;
            if ((n3 = n2++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String string = (String)t2;
            int n4 = n3;
            boolean bl3 = false;
            float f9 = f8 + (float)(J.size() - 1 - n4) * f3;
            CharSequence charSequence = string;
            boolean bl4 = false;
            int n5 = 0;
            for (int i2 = 0; i2 < charSequence.length(); ++i2) {
                Color color4;
                char c2 = charSequence.charAt(i2);
                int n6 = n5++;
                char c3 = c2;
                int n7 = n6;
                boolean bl5 = false;
                switch (c3) {
                    case '#': {
                        color4 = color;
                        break;
                    }
                    case 'c': {
                        color4 = color2;
                        break;
                    }
                    case 's': {
                        color4 = color3;
                        break;
                    }
                    default: {
                        color4 = null;
                    }
                }
                if (color4 == null) continue;
                cw.a(this, new com.monmmo.client.z.l.a(f7 + (float)n7 * f3, f9, f3, f3), color4, 0.0f, 4, null);
            }
        }
    }

    private final void a(com.monmmo.client.z.l.a a2, float f2, float f3, Color color, Color color2) {
        float f4 = 0.0f;
        int n2 = 0;
        while (f4 < f2) {
            cw.a(this, new com.monmmo.client.z.l.a(a2.a() + f4, a2.b(), Math.min(f3, f2 - f4), a2.d()), n2 % 2 == 0 ? color2 : color, 0.0f, 4, null);
            f4 += f3;
            ++n2;
        }
    }

    public final float a(com.monmmo.client.z.l.a a2, boolean bl2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        return cx.a.c(a2, this.i, this.d, cx.a.a(this.i, this.d, bl2)).e();
    }

    public final com.monmmo.client.z.l.a a(boolean bl2, float f2, String string, int n2, float f3, int n3, int n4, String string2, Float f4, boolean bl3, int n5, Texture texture, List list, boolean bl4, int n6) {
        com.monmmo.client.z.l.a a2;
        com.monmmo.client.z.l.a a3;
        String string3;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        float f5 = this.i;
        boolean bl5 = bl2 && f4 == null;
        com.monmmo.client.z.l.a a4 = cx.a.a(bl2 ? cx.a.c(this.h, f5, this.d, bl5) : cx.a.b(this.h, f5, this.d, bl4), n6, f5, this.d, bl2);
        float f6 = (a4.c() + 10.0f * f5) * (1.0f - RangesKt.coerceIn((float)f2, (float)0.0f, (float)1.0f));
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a4.a() + (bl2 ? f6 : -f6), a4.b(), a4.c(), a4.d());
        if (this.dg()) {
            return this.dgBox(a5, bl2, string, n2, f3, n3, n4, string2, f4, bl3, n5, texture, list, bl5, bl4);
        }
        String string4 = bl2 ? (bl5 ? this.d.a("box.selfSlim.image", "box-self-slim") : this.d.a("box.self.image", "box-self")) : this.d.a("box.enemy.image", "box-enemy");
        Color color = r;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        cw.a(this, string4, a5, color, 0.0f, false, null, 56, null);
        String string5 = this.a("box.name.font", "title");
        String string6 = this.a("box.numbers.font", "title");
        String string7 = " " + this.d.a("box.level.word", "Lv.") + " " + n2;
        float f7 = cx.a.a(f5, this.d, bl2);
        com.monmmo.client.z.l.a a6 = cx.a.b(a5, f5, this.d, f7);
        com.monmmo.client.z.l.a a7 = cx.a.c(a5, f5, this.d, f7);
        float f8 = Math.min(this.d.a("box.name.cap", 13.0f) * f5, this.a(string5, a7.d()));
        com.monmmo.client.z.l.a a8 = cx.a.a(a5, f5, this.d, f7, f8, this.b(string5) * f8 / RangesKt.coerceAtLeast((float)this.a(string5), (float)0.01f));
        float f9 = n4 > 0 ? RangesKt.coerceIn((float)(f3 / (float)n4), (float)0.0f, (float)1.0f) : 0.0f;
        Color color2 = this.b(f9);
        String string8 = switch (n5) {
            case -1 -> "";
            case 1 -> "\u2640";
            default -> "\u2642";
        };
        cx.a a9 = cx.a.a(a7, this.a(string, string5, a8.d()), ((CharSequence)string8).length() == 0 ? 0.0f : this.a(string8, string5, a8.d()), this.a(string7, string5, a8.d()));
        cw.a(this, string, a9.a(), a8.e(), string5, null, a9.d(), 0, 0.0f, a8.d(), 0.0f, null, 1744, null);
        cw.a(this, string8, a9.b(), a8.e(), string5, this.a(n5), 0.0f, 0, 0.0f, a8.d(), 0.0f, cy.a(this.d, "box.gender.border", "101418", null, 4, null), 736, null);
        cw.a(this, string7, a9.c(), a8.e(), string5, null, 0.0f, 0, 0.0f, a8.d(), 0.0f, null, 1776, null);
        String string9 = this.d.a("box.hpTag", "HP");
        com.monmmo.client.z.l.a a10 = cx.a.i(a5, f5, this.d);
        float f10 = this.a("subtitle", a10.d());
        cw.a(this, string9, a6.a() + 1.0f * f5, a6.b() + (a6.d() + f10) / 2.0f + f10 * 0.12f, "subtitle", E, 0.0f, 0, 0.0f, f10, 0.0f, null, 1760, null);
        float f11 = this.a(string9, "subtitle", f10) + 3.0f * f5;
        this.a(new com.monmmo.client.z.l.a(a6.a() + f11, a6.b(), RangesKt.coerceAtLeast((float)(a6.c() - f11), (float)1.0f), a6.d()), this.d.a("bar.hp.image", "rail-hp"), this.d.a("bar.hp.cap", 2.0f), f9, color2);
        if (bl2 && !bl5) {
            string3 = n3 + this.d.a("box.numbers.separator", " / ") + n4;
            a3 = cx.a.j(a5, f5, this.d);
            float f12 = Math.min(this.d.a("box.numbers.cap", 15.0f) * f5, this.a(string6, a3.d()));
            cw.a(this, string3, a3.a() + a3.c() / 2.0f, a3.b() + (a3.d() + f12) / 2.0f, string6, null, 0.0f, 1, 0.0f, f12, 0.0f, null, 1712, null);
            Float f13 = f4;
            this.b(cx.a.k(a5, f5, this.d), f13 != null ? f13.floatValue() : 0.0f);
        }
        if (((CharSequence)string2).length() > 0) {
            a3 = cx.a.f(a5, f5, this.d, bl2);
            this.c(a3, string2);
            a2 = a3;
        } else if (bl3 && !bl2) {
            a3 = cx.a.b(a5, f5);
            this.a(a3, texture);
            a2 = a3;
        } else {
            a2 = null;
        }
        this.a(a5, list, bl2, cx.a.a(a2, f5));
        return a5;
    }

    public static /* synthetic */ com.monmmo.client.z.l.a a(cw cw2, boolean bl2, float f2, String string, int n2, float f3, int n3, int n4, String string2, Float f4, boolean bl3, int n5, Texture texture, List list, boolean bl4, int n6, int n7, Object object) {
        if ((n7 & 0x400) != 0) {
            n5 = -1;
        }
        if ((n7 & 0x800) != 0) {
            texture = null;
        }
        if ((n7 & 0x1000) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n7 & 0x2000) != 0) {
            bl4 = false;
        }
        if ((n7 & 0x4000) != 0) {
            n6 = 0;
        }
        return cw2.a(bl2, f2, string, n2, f3, n3, n4, string2, f4, bl3, n5, texture, list, bl4, n6);
    }

    public final com.monmmo.client.z.l.a a(float f2, Pair pair) {
        Intrinsics.checkNotNullParameter((Object)pair, (String)"");
        float f3 = this.i;
        com.monmmo.client.z.l.a a2 = cx.a.c(this.h, f3, this.d, false);
        float f4 = (a2.c() + 10.0f * f3) * (1.0f - RangesKt.coerceIn((float)f2, (float)0.0f, (float)1.0f));
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + f4, a2.b(), a2.c(), a2.d());
        String string = this.d.a("box.self.image", "box-self");
        Color color = r;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        cw.a(this, string, a3, color, 0.0f, false, null, 56, null);
        String string2 = (String)pair.component1();
        String string3 = (String)pair.component2();
        String string4 = this.a("box.name.font", "title");
        float f5 = cx.a.a(f3, this.d, true);
        com.monmmo.client.z.l.a a4 = cx.a.c(a3, f3, this.d, f5);
        float f6 = Math.min(this.d.a("box.name.cap", 13.0f) * f3, this.a(string4, a4.d()));
        com.monmmo.client.z.l.a a5 = cx.a(cx.a, a3, f3, this.d, f5, f6, 0.0f, 32, null);
        cw.a(this, string2, a4.a() + a4.c() / 2.0f, a5.e(), string4, null, a4.c(), 1, 0.0f, a5.d(), 0.0f, null, 1680, null);
        String string5 = this.a("box.numbers.font", "title");
        com.monmmo.client.z.l.a a6 = cx.a.j(a3, f3, this.d);
        float f7 = Math.min(this.d.a("box.numbers.cap", 15.0f) * f3, this.a(string5, a6.d()));
        cw.a(this, string3, a6.a() + a6.c() / 2.0f, a6.b() + (a6.d() + f7) / 2.0f, string5, null, 0.0f, 1, 0.0f, f7, 0.0f, null, 1712, null);
        this.l = string2;
        this.m = string3;
        return a3;
    }

    private final void a(com.monmmo.client.z.l.a a2, List list, boolean bl2, float f2) {
        if (list.isEmpty()) {
            return;
        }
        int n2 = 0;
        for (Object cvObj : list) {
            cv cv2 = (cv)cvObj;
            float f3 = this.a(cv2);
            if (f3 <= 0.0f) continue;
            com.monmmo.client.z.l.a a3 = cx.a.a(a2, n2++, this.i, this.d, bl2, f2);
            String string = cv2.b() >= 0 ? this.d.a("chip.boost.image", "chip-green") : this.d.a("chip.drop.image", "chip-orangered");
            Color chipColor = cv2.b() >= 0 ? M : N;
            cw.a(this, string, a3, chipColor, f3, false, null, 48, null);
            String sign = cv2.b() > 0 ? "+" : "";
            cw.a(this, cv2.a() + sign + cv2.b(), a3.a() + a3.c() / 2.0f, a3.e() - 3.0f * this.i, this.a("chip.font", "subtitle"), null, a3.c(), 1, f3, 0.0f, 0.0f, null, 1808, null);
        }
    }

    public final float a(cv cv2) {
        Intrinsics.checkNotNullParameter((Object)cv2, (String)"");
        if (cw.a.a()) {
            return cv2.b() == 0 ? 0.0f : 1.0f;
        }
        float f2 = this.d.a("chip.fadeInMs", 500.0f);
        float f3 = this.d.a("chip.holdMs", 200.0f) * (float)Math.max(1, cv2.c());
        float f4 = this.d.a("chip.fadeOutMs", 200.0f);
        float f5 = cv2.d();
        return RangesKt.coerceIn((float)(f5 < 0.0f ? 0.0f : (f5 < f2 ? RangesKt.coerceIn((float)(f5 / f2), (float)0.0f, (float)1.0f) : (f5 < f2 + f3 ? 1.0f : (f5 < f2 + f3 + f4 ? 1.0f - (f5 - f2 - f3) / f4 : 0.0f)))), (float)0.0f, (float)1.0f);
    }

    public final Color b(float f2) {
        return switch (com.monmmo.client.z.b.s.a.b(f2)) {
            case 0 -> cy.a(this.d, "bar.hp.green", "46C83C", null, 4, null);
            case 1 -> cy.a(this.d, "bar.hp.orange", "E8A020", null, 4, null);
            default -> cy.a(this.d, "bar.hp.red", "E03028", null, 4, null);
        };
    }

    private final void c(com.monmmo.client.z.l.a a2, String string) {
        float f2 = this.i;
        String string2 = this.d.a("chip.drop.image", "chip-orangered");
        Color color = s;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        cw.a(this, string2, a2, color, 0.0f, false, null, 56, null);
        cw.a(this, string, a2.a() + a2.c() / 2.0f, a2.e() - 1.0f * f2, this.a("box.status.font", "subtitle"), null, 0.0f, 1, 0.0f, 0.0f, 0.0f, null, 1968, null);
    }

    private final void a(com.monmmo.client.z.l.a a2, Texture texture) {
        if (texture != null) {
            this.b.setColor(Color.WHITE);
            this.b.draw(texture, a2.a(), a2.b(), a2.c(), a2.d());
        } else {
            Color color = t;
            Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
            cw.a(this, a2, color, 0.0f, 4, null);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, List list, boolean bl2, List list2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        if (this.dg()) {
            return; // Dark Glass draws both parties inside the HP plates (dgParty)
        }
        if (list2 != null) {
            float f2 = cx.a.a(this.i);
            com.monmmo.client.z.l.a a3 = cx.a.e(a2, f2, this.d, bl2);
            Iterator iterator = ((Iterable)CollectionsKt.take((Iterable)list, (int)6)).iterator();
            int n2 = 0;
            while (iterator.hasNext()) {
                int n3 = n2++;
                int n4 = ((Number)iterator.next()).intValue();
                Texture texture = (Texture)list2.get(RangesKt.coerceIn((int)n4, (int)0, (int)CollectionsKt.getLastIndex((List)list2)));
                com.monmmo.client.z.l.a a4 = cx.a.a(a3, n3, f2);
                this.b.setColor(Color.WHITE);
                this.b.draw(texture, a4.a(), a4.b(), a4.c(), a4.d());
            }
            return;
        }
        com.monmmo.client.z.l.a a5 = cx.a.d(a2, this.i, this.d, bl2);
        Iterator iterator = ((Iterable)CollectionsKt.take((Iterable)list, (int)6)).iterator();
        int n5 = 0;
        while (iterator.hasNext()) {
            int n6 = n5++;
            int n7 = ((Number)iterator.next()).intValue();
            com.monmmo.client.z.l.a a6 = cx.a.d(a5, n6, this.i, this.d);
            com.monmmo.client.z.l.a a7 = new com.monmmo.client.z.l.a(a6.a() + this.i, a6.b() + this.i, a6.c() - (float)2 * this.i, a6.d() - (float)2 * this.i);
            if (n7 == 3) {
                Color color = x;
                Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
                cw.a(this, a6, color, 0.0f, 4, null);
                cw.a(this, a7, w, 0.0f, 4, null);
                continue;
            }
            Color color = u;
            Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
            cw.a(this, a6, color, 0.0f, 4, null);
            Color color2 = switch (n7) {
                case 0 -> cy.a(this.d, "bar.hp.green", "46C83C", null, 4, null);
                case 1 -> cy.a(this.d, "bar.hp.orange", "E8A020", null, 4, null);
                default -> v;
            };
            Intrinsics.checkNotNull((Object)color2);
            cw.a(this, a7, color2, 0.0f, 4, null);
        }
    }

    public final void a(List list, boolean bl2, List list2) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.a(cx.a.b(this.h, this.i, this.d, bl2), list, true, list2);
    }

    public final void a(List list, List list2) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        this.a(cx.a.c(this.h, this.i, this.d, false), list, false, list2);
    }

    public final com.monmmo.client.z.l.a a(List list, float f2, boolean bl2, String string, boolean bl3) {
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        if (this.dg()) {
            return this.dgStrip(list, f2, bl2, string, bl3);
        }
        float f3 = this.i;
        com.monmmo.client.z.l.a a2 = cx.a.a(this.h, f3, this.d, f2);
        this.a(a2, cy.a(this.d, "panel.fill", "000000", null, 4, null), this.d.a("panel.alpha", 0.5f));
        if (a2.d() < 8.0f * f3) {
            return a2;
        }
        com.monmmo.client.z.l.a a3 = cx.a.a(a2, f3, this.d);
        float f4 = RangesKt.coerceAtLeast((float)(a3.c() - 8.0f * f3), (float)1.0f);
        String string2 = this.a("message.font", "message");
        float f5 = this.c(string2);
        int n2 = RangesKt.coerceAtLeast((int)((int)(a3.d() / f5)), (int)1);
        ArrayList arrayList = new ArrayList();
        for (Object t2 : list) {
            String string3 = (String)t2;
            Iterable iterable = cd.a.b(string3, f4, arg_0 -> cw.a(this, string2, (String)arg_0));
            CollectionsKt.addAll((Collection)arrayList, (Iterable)iterable);
        }
        List list2 = arrayList;
        if (!bl2) {
            float f6 = a3.e();
            for (Object line : a.a(list2, n2)) {
                cw.a(this, (String)line, a3.a(), f6, string2, null, f4, 0, 0.0f, 0.0f, 0.0f, null, 2000, null);
                f6 -= f5;
            }
            return a2;
        }
        if (string == null || StringsKt.isBlank((CharSequence)string)) {
            return a2;
        }
        float f7 = RangesKt.coerceAtLeast((float)(a3.c() * 0.42f), (float)1.0f);
        com.monmmo.client.z.l.a a4 = a.a(a3, cx.a.c(a2, f3, this.d), 2.0f * f3, bl3);
        Pair fitted = this.a(string, f7, a4.d(), bl3);
        String fontKey = (String)fitted.component1();
        List list3 = (List)fitted.component2();
        float f8 = this.c(fontKey);
        float f9 = a4.e() - RangesKt.coerceAtLeast((float)((a4.d() - (float)list3.size() * f8) / 2.0f), (float)0.0f);
        for (Object lineObj : CollectionsKt.take((Iterable)list3, (int)RangesKt.coerceAtLeast((int)((int)(a4.d() / f8)), (int)1))) {
            cw.a(this, (String)lineObj, a3.f(), f9, fontKey, z, f7, 2, 0.0f, 0.0f, 0.0f, null, 1920, null);
            f9 -= f8;
        }
        return a2;
    }

    private final Pair a(String string, float f2, float f3, boolean bl2) {
        a.a_ a2 = new a.a_(string, f2, f3, bl2, this.i);
        Pair cached = A;
        if (cached != null && Intrinsics.areEqual(cached.getFirst(), (Object)a2) && B == this.d) {
            return (Pair)cached.getSecond();
        }
        int n2 = C;
        C = n2 + 1;
        String string3 = this.a("message.font", "message");
        List list = bl2 ? CollectionsKt.listOf((Object[])new String[]{string3, this.a("action.subtitle.font", "subtitle")}) : CollectionsKt.listOf((Object)string3);
        Pair pair = TuplesKt.to((Object)string3, (Object)CollectionsKt.emptyList());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String string2 = (String)it.next();
            pair = TuplesKt.to((Object)string2, (Object)cd.a.b(string, f2, arg_0 -> cw.b(this, string2, (String)arg_0)));
            if ((float)((List)pair.getSecond()).size() * this.c(string2) <= f3) break;
        }
        A = TuplesKt.to((Object)a2, (Object)pair);
        B = this.d;
        return pair;
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, boolean bl2, boolean bl3, float f2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        if (this.dg() && this.d.a("action.subtitle.show", 1.0f) <= 0.0f) {
            this.dgCommand(a2, string, bl2, bl3, f2);
            return;
        }
        float f3 = this.i;
        this.a(a2, bl2, bl3, f2);
        Color color = bl3 ? null : y;
        float f4 = this.d.a("action.borderBottom", 16.0f) * f3;
        String string3 = this.a("action.title.font", "title");
        String string4 = this.a("action.subtitle.font", "subtitle");
        int n2 = this.a("action.title.align", 1);
        int n3 = this.a("action.subtitle.align", 1);
        float f5 = this.c(string3);
        float f6 = a.a(a2, n2, 16.0f * f3);
        float f7 = a2.e() - (a2.d() - f4 - f5) / 2.0f;
        cw.a(this, string, f6, f7, string3, color, a2.c() - 16.0f * f3, n2, 0.0f, 0.0f, 0.0f, null, 1920, null);
        if (bl2 && bl3) {
            float f8 = Math.min(cw.a(this, string, string3, 0.0f, 4, null), a2.c() - 16.0f * f3);
            float f9 = switch (n2) {
                case 1 -> f6 - f8 / 2.0f;
                case 2 -> f6 - f8;
                default -> f6;
            };
            this.a(f9, f7 - this.a(string3) / 2.0f, a2.a() + 4.0f * f3);
        }
        if (((CharSequence)string2).length() > 0) {
            float f10 = a.a(a2, n3, 10.0f * f3);
            float f11 = a2.b() + f4 * 0.85f + this.c(string4) / 2.0f;
            Color color2 = color;
            if (color2 == null) {
                color2 = D;
            }
            cw.a(this, string2, f10, f11, string4, color2, a2.c() - 10.0f * f3, n3, 0.0f, 0.0f, 0.0f, null, 1920, null);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, boolean bl2, boolean bl3, Color color, float f2, dd.a a3, String string3, Color color2) {
        float f3;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        float f4 = this.i;
        this.a(a2, bl2, bl3, f2);
        if (a3 != null) {
            this.a(a2, a3);
        }
        float f5 = this.d.a("move.borderLeft", 10.0f) * f4;
        float f6 = this.d.a("move.borderRight", 10.0f) * f4;
        float f7 = this.d.a("move.borderTop", 8.0f) * f4;
        String string4 = this.a("move.name.font", "title");
        String string5 = this.a("move.pp.font", "subtitle");
        int n2 = this.a("move.name.align", 0);
        int n3 = this.a("move.pp.align", 2);
        com.monmmo.client.z.l.a a4 = cx.a.g(a2, f4, this.d);
        float f8 = string3 == null ? a2.c() - f5 - f6 : a4.a() - 4.0f * f4 - a2.a() - f5;
        float f9 = n2 == 0 ? a2.a() + f5 : a.a(a2, n2, f5);
        float f10 = a2.e() - f7;
        Color object = color;
        if (object == null) {
            object = bl3 ? null : y;
        }
        cw.a(this, string, f9, f10, string4, object, RangesKt.coerceAtLeast((float)f8, (float)(8.0f * f4)), n2, 0.0f, 0.0f, 0.0f, null, 1920, null);
        if (bl2 && bl3) {
            float f11 = Math.min(cw.a(this, string, string4, 0.0f, 4, null), RangesKt.coerceAtLeast((float)f8, (float)(8.0f * f4)));
            f3 = switch (n2) {
                case 1 -> f9 - f11 / 2.0f;
                case 2 -> f9 - f11;
                default -> f9;
            };
            this.a(f3, a2.e() - f7 - this.a(string4) / 2.0f, a2.a() + 4.0f * f4);
        }
        if (string3 != null) {
            this.a(a4, string3);
        }
        com.monmmo.client.z.l.a a5 = cx.a.h(a2, f4, this.d);
        f3 = this.a(string5);
        float f12 = n3 == 2 ? a2.f() - f6 : a.a(a2, n3, f6);
        float f13 = a5.b() + (a5.d() + f3) / 2.0f + f3 * 0.1f;
        Color color3 = color2;
        if (color3 == null && (color3 = color) == null) {
            color3 = D;
        }
        cw.a(this, string2, f12, f13, string5, color3, 0.0f, n3, 0.0f, 0.0f, 0.0f, null, 1952, null);
    }

    public static /* synthetic */ void a(cw cw2, com.monmmo.client.z.l.a a2, String string, String string2, boolean bl2, boolean bl3, Color color, float f2, dd.a a3, String string3, Color color2, int n2, Object object) {
        if ((n2 & 0x20) != 0) {
            color = null;
        }
        if ((n2 & 0x40) != 0) {
            f2 = -1.0f;
        }
        if ((n2 & 0x80) != 0) {
            a3 = null;
        }
        if ((n2 & 0x100) != 0) {
            string3 = null;
        }
        if ((n2 & 0x200) != 0) {
            color2 = null;
        }
        cw2.a(a2, string, string2, bl2, bl3, color, f2, a3, string3, color2);
    }

    public final void a(com.monmmo.client.z.l.a a2, String string) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        String string2 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"");
        String string3 = "type." + ((Object)StringsKt.trim((CharSequence)string2)).toString();
        if (this.dg()) {
            Texture badge = DarkGlassArt.typeBadge(string);
            if (badge != null) {
                float bh = a2.d();
                float bw = bh * (float)badge.getWidth() / (float)badge.getHeight();
                this.b.setColor(Color.WHITE);
                this.b.draw(badge, (float)MathKt.roundToInt((float)(a2.f() - bw)), (float)MathKt.roundToInt((float)a2.b()), (float)MathKt.roundToInt((float)bw), (float)MathKt.roundToInt((float)bh));
                return;
            }
        }
        Color color = this.d.a(string3) ? cy.a(this.d, string3, "76787E", null, 4, null) : cy.a(this.d, "type.unknown", "76787E", null, 4, null);
        String string4 = this.d.a("move.typePill.image", "type-pill");
        Color color2 = H;
        Intrinsics.checkNotNullExpressionValue((Object)color2, (String)"");
        cw.a(this, string4, a2, color2, 0.0f, false, color, 24, null);
        String string5 = this.a("move.typePill.font", "subtitle");
        float f2 = Math.min(this.d.a("move.typePill.cap", 8.0f) * this.i, this.a(string5, a2.d()));
        String string6 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"");
        cw.a(this, string6, a2.a() + a2.c() / 2.0f, a2.b() + (a2.d() + f2) / 2.0f + f2 * 0.1f, string5, null, a2.c() - 4.0f * this.i, 1, 0.0f, f2, 0.0f, null, 1680, null);
    }

    public final void a(com.monmmo.client.z.l.a a2, dd.a a3) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)((Object)a3), (String)"");
        com.monmmo.client.z.l.a a4 = cx.a.h(a2, this.i, this.d);
        String string = this.d.a("eff.image", "eff-plate");
        Color color = G;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        cw.a(this, string, a4, color, 0.0f, false, null, 56, null);
        String string2 = this.a("eff.font", "subtitle");
        float f2 = Math.min(this.d.a("eff.cap", 9.0f) * this.i, this.a(string2, a4.d()));
        if (this.dg()) {
            cw.a(this, this.d.a(dd.a.a(a3), "?"), a4.a(), a4.b() + (a4.d() + f2) / 2.0f + f2 * 0.1f, string2, this.a(a3), a4.c(), 0, 0.0f, f2, 0.0f, null, 1664, null);
            return;
        }
        cw.a(this, this.d.a(dd.a.a(a3), "?"), a4.a() + a4.c() / 2.0f, a4.b() + (a4.d() + f2) / 2.0f + f2 * 0.1f, string2, this.a(a3), a4.c() - 4.0f * this.i, 1, 0.0f, f2, 0.0f, null, 1664, null);
    }

    public final Color a(dd.a a2) {
        Intrinsics.checkNotNullParameter((Object)((Object)a2), (String)"");
        return cy.a(this.d, dd.a.b(a2), "FFFFFF", null, 4, null);
    }

    public final Color a(int n2) {
        return n2 == 1 ? cy.a(this.d, "box.gender.female", "F0386E", null, 4, null) : cy.a(this.d, "box.gender.male", "4898FF", null, 4, null);
    }

    public final void c(com.monmmo.client.z.l.a a2, float f2) {
        float f3;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        float f4 = this.i;
        this.a(a2, f2 >= 0.0f, true, f2);
        if (this.dg()) {
            // Dark Glass: just a centred label, no key glyph.
            String bf = this.a("back.font", "title");
            float bc = Math.min(this.d.a("back.cap", 11.0f) * f4, this.a(bf, a2.d()));
            this.dgText(this.d.a("back.label", "Back"), a2.a() + a2.c() / 2.0f, a2.b() + (a2.d() + bc) / 2.0f, bf, Color.WHITE, 0.0f, 1, bc);
            return;
        }
        com.monmmo.client.z.l.a a3 = cx.a.f(a2, f4, this.d);
        String string = this.d.a("back.glyph.image", "back-glyph");
        Color color = I;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        cw.a(this, string, a3, color, 0.0f, false, null, 56, null);
        String string2 = this.a("back.glyph.font", "subtitle");
        float f5 = Math.min(this.d.a("back.glyph.cap", 8.0f) * f4, this.a(string2, a3.d()));
        cw.a(this, this.d.a("back.glyph.key", "B"), a3.a() + a3.c() / 2.0f, a3.b() + (a3.d() + f5) / 2.0f + f5 * 0.1f, string2, cy.a(this.d, "back.glyph.ink", "1A1A1A", null, 4, null), 0.0f, 1, 0.0f, f5, 0.0f, null, 1184, null);
        String string3 = this.a("back.font", "title");
        float f6 = Math.min(this.d.a("back.cap", 11.0f) * f4, this.a(string3, a2.d()));
        String string4 = this.d.a("back.label", "GO BACK");
        float f7 = a2.b() + (a2.d() + f6) / 2.0f + f6 * 0.1f;
        if (f2 >= 0.0f) {
            com.monmmo.client.z.l.a a4 = this.a(Float.NEGATIVE_INFINITY, f7 - f6 / 2.0f, a3.f() + 3.0f * f4);
            f3 = a4.f() + this.d.a("cursor.gap", 4.0f) * f4;
        } else {
            f3 = a3.f() + this.d.a("back.glyph.gap", 6.0f) * f4;
        }
        float f8 = f3;
        float f9 = f2 >= 0.0f ? (f8 + a2.f() - 2.0f * f4) / 2.0f : (f8 + a2.f()) / 2.0f;
        cw.a(this, string4, f9, f7, string3, null, a2.f() - f8 - 2.0f * f4, 1, 0.0f, f6, 0.0f, null, 1680, null);
    }

    private final void a(String string, float f2, float f3, String string2, float f4, float f5) {
        this.a(f2 - this.a(string, string2, f4) / 2.0f, f3 - f4 / 2.0f, f5);
    }

    public final void a(com.monmmo.client.z.l.a a2, float f2, String string) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        float f3 = this.i;
        this.a(a2, true, true, f2);
        String string2 = this.a("mega.font", "title");
        float f4 = Math.min(this.d.a("mega.cap", 11.0f) * f3, this.a(string2, a2.d()));
        String string3 = string + this.d.a("call.label", "CALL");
        float f5 = a2.b() + (a2.d() + f4) / 2.0f + f4 * 0.1f;
        cw.a(this, string3, a2.a() + a2.c() / 2.0f, f5, string2, null, a2.c() - 6.0f * f3, 1, 0.0f, f4, 0.0f, null, 1680, null);
        if (f2 >= 0.0f) {
            this.a(string3, a2.a() + a2.c() / 2.0f, f5, string2, f4, a2.a() + 4.0f * f3);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, boolean bl2, boolean bl3, float f2, String string) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        if (this.dg() && this.dgMega(a2, bl2, bl3, string)) {
            return;
        }
        float f3 = this.i;
        this.a(a2, bl3, bl2, f2);
        String string2 = this.a("mega.font", "title");
        float f4 = Math.min(this.d.a("mega.cap", 11.0f) * f3, this.a(string2, a2.d()));
        String string3 = string + (bl3 ? this.d.a("mega.label.armed", "MEGA ON") : this.d.a("mega.label", "MEGA"));
        float f5 = a2.b() + (a2.d() + f4) / 2.0f + f4 * 0.1f;
        cw.a(this, string3, a2.a() + a2.c() / 2.0f, f5, string2, bl2 ? null : y, a2.c() - 6.0f * f3, 1, 0.0f, f4, 0.0f, null, 1664, null);
        if (f2 >= 0.0f) {
            this.a(string3, a2.a() + a2.c() / 2.0f, f5, string2, f4, a2.a() + 4.0f * f3);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, String string3, String string4, Integer n2, Integer n3, Integer n4, String string5) {
        Float f2;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string3, (String)"");
        if (((CharSequence)string).length() == 0) {
            return;
        }
        if (this.dg() && this.d.a("tooltip.docked", 0.0f) > 0.0f) {
            this.dgInfo(string, string2, string4, n2, n3, n4, string5);
            return;
        }
        float f3 = this.i;
        float f4 = this.d.a("tooltip.padX", 8.0f) * f3;
        float f5 = this.d.a("tooltip.padY", 8.0f) * f3;
        float f6 = this.d.a("tooltip.rowGap", 6.0f) * f3;
        String string6 = this.a("tooltip.font", "subtitle");
        float f7 = this.d.a("tooltip.name.cap", 10.0f) * f3;
        float f8 = this.d.a("tooltip.row.cap", 8.0f) * f3;
        float f9 = this.d.a("tooltip.headHeight", 22.0f) * f3;
        float f10 = this.d.a("tooltip.rowHeight", 14.0f) * f3;
        float f11 = this.d.a("tooltip.typePill.width", 100.0f) * f3;
        float f12 = this.d.a("tooltip.categoryPill.width", 76.0f) * f3;
        ArrayList<Object> arrayList = new ArrayList<Object>(4);
        arrayList.add(string3);
        if (string4 != null) {
            String string7 = this.d.a("move.power.word", "Power:");
            String object = n2 == null ? "--" : String.valueOf(n2);
            arrayList.add(string7 + " " + object);
            String string8 = this.d.a("move.accuracy.word", "Accuracy:");
            String object2 = n3 == null ? "--" : String.valueOf(n3);
            arrayList.add(string8 + " " + object2);
            arrayList.add(this.d.a("move.priority.word", "Priority:") + " " + this.a(n4));
        }
        float f13 = this.d.a("tooltip.body.width", 220.0f) * f3;
        CharSequence charSequence = string5;
        List list = charSequence == null || StringsKt.isBlank((CharSequence)charSequence) ? CollectionsKt.emptyList() : this.a(string5, string6, f8, f13);
        float f14 = this.a(string, string6, f7) + (string2 == null ? 0.0f : f6 + f11) + (string4 == null ? 0.0f : f6 + f12);
        Iterator iterator = ((Iterable)CollectionsKt.plus((Collection)arrayList, (Iterable)list)).iterator();
        if (!iterator.hasNext()) {
            f2 = null;
        } else {
            String string9 = (String)iterator.next();
            boolean bl2 = false;
            float f15 = this.a(string9, string6, f8);
            while (iterator.hasNext()) {
                String string10 = (String)iterator.next();
                boolean bl3 = false;
                float f16 = this.a(string10, string6, f8);
                f15 = Math.max(f15, f16);
            }
            f2 = Float.valueOf(f15);
        }
        float f17 = f2 != null ? f2.floatValue() : 0.0f;
        float f18 = 2.0f * f4 + Math.max(f14, f17);
        float f19 = 2.0f * f5 + f9 + f6 + f10 * (float)(arrayList.size() + list.size());
        com.monmmo.client.z.l.a tip = cx.a.a(a2, this.h, f3, this.d, f18, f19);
        Color color = cy.a(this.d, "tooltip.ink", "4A4A4A", null, 4, null);
        Color color2 = cy.a(this.d, "tooltip.border", "445062", null, 4, null);
        Color color3 = cy.a(this.d, "tooltip.fill", "FBFBFB", null, 4, null);
        float f20 = RangesKt.coerceAtLeast((float)(this.d.a("tooltip.borderWidth", 1.0f) * f3), (float)1.0f);
        cw.a(this, new com.monmmo.client.z.l.a(tip.a() - f20, tip.b() - f20, tip.c() + 2.0f * f20, tip.d() + 2.0f * f20), color2, 0.0f, 4, null);
        cw.a(this, (com.monmmo.client.z.l.a)((Object)iterator), color3, 0.0f, 4, null);
        this.a(cx.a.a((com.monmmo.client.z.l.a)((Object)iterator), a2, f3, this.d), color2, color3, f20);
        com.monmmo.client.z.l.a a3 = cx.a.e((com.monmmo.client.z.l.a)((Object)iterator), f3, this.d);
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a() - f6 - f12, a3.b(), f12, a3.d());
        float f21 = string4 != null ? a4.a() : a3.a();
        cw.a(this, string, tip.a() + f4, a3.b() + (a3.d() + f7) / 2.0f + f7 * 0.1f, string6, color, RangesKt.coerceAtLeast((float)(f21 - f6 - tip.a() - f4), (float)(8.0f * f3)), 0, 0.0f, f7, 0.0f, null, 1216, null);
        if (string4 != null) {
            this.b(a4, string4);
        }
        if (string2 != null) {
            this.a(a3, string2);
        }
        float f22 = tip.b() + tip.d() - f5 - f9 - f6;
        for (Object rowObj : CollectionsKt.plus((Collection)arrayList, (Iterable)list)) {
            String string11 = (String)rowObj;
            cw.a(this, string11, tip.a() + f4, f22 - f10 + (f10 + f8) / 2.0f + f8 * 0.1f, string6, color, tip.c() - 2.0f * f4, 0, 0.0f, f8, 0.0f, null, 1216, null);
            f22 -= f10;
        }
    }

    private final String a(Integer n2) {
        return n2 == null ? "--" : (n2 == 0 ? this.d.a("move.priority.normal", "Normal") : (n2 > 0 ? "+" + n2 : String.valueOf(n2)));
    }

    public final void b(com.monmmo.client.z.l.a a2, String string) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        String string3 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"");
        String string4 = string2 = ((Object)StringsKt.trim((CharSequence)string3)).toString();
        String string5 = Intrinsics.areEqual((Object)string4, (Object)"physical") ? "C4762F" : (Intrinsics.areEqual((Object)string4, (Object)"special") ? "4E6FB5" : "76787E");
        Color catColor = cy.a(this.d, "tooltip.category." + string2, string5, null, 4, null);
        String string6 = this.d.a("move.typePill.image", "type-pill");
        Color color = H;
        Intrinsics.checkNotNullExpressionValue((Object)color, (String)"");
        cw.a(this, string6, a2, color, 0.0f, false, catColor, 24, null);
        String string7 = this.a("move.typePill.font", "subtitle");
        float f2 = Math.min(this.d.a("move.typePill.cap", 8.0f) * this.i, this.a(string7, a2.d()));
        cw.a(this, string2, a2.a() + a2.c() / 2.0f, a2.b() + (a2.d() + f2) / 2.0f + f2 * 0.1f, string7, null, a2.c() - 4.0f * this.i, 1, 0.0f, f2, 0.0f, null, 1680, null);
    }

    public final List a(String string, String string2, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        ArrayList<String> arrayList = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = new char[]{' '};
        Iterator iterator = StringsKt.split$default((CharSequence)((Object)StringsKt.trim((CharSequence)string)).toString(), (char[])cArray, (boolean)false, (int)0, (int)6, null).iterator();
        while (iterator.hasNext()) {
            String word = (String)iterator.next();
            if (word.length() == 0) continue;
            String candidate = stringBuilder.length() == 0 ? word : stringBuilder.toString() + " " + word;
            if (stringBuilder.length() == 0 || this.a(candidate, string2, f2) <= f3) {
                stringBuilder.setLength(0);
                stringBuilder.append(candidate);
                continue;
            }
            arrayList.add(stringBuilder.toString());
            stringBuilder.setLength(0);
            stringBuilder.append(word);
        }
        if (((CharSequence)stringBuilder).length() > 0) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }

    private final void a(com.monmmo.client.z.l.a a2, Color color, Color color2, float f2) {
        int n2 = RangesKt.coerceAtLeast((int)MathKt.roundToInt((float)a2.d()), (int)1);
        for (int i2 = 0; i2 < n2; ++i2) {
            float f3 = ((float)i2 + 1.0f) / (float)n2;
            float f4 = a2.c() / 2.0f * (1.0f - f3);
            float f5 = a2.e() - ((float)i2 + 1.0f);
            cw.a(this, new com.monmmo.client.z.l.a(a2.a() + a2.c() / 2.0f - f4 - f2, f5, 2.0f * f4 + 2.0f * f2, 1.0f), color, 0.0f, 4, null);
            if (!(f4 > f2)) continue;
            cw.a(this, new com.monmmo.client.z.l.a(a2.a() + a2.c() / 2.0f - f4 + f2 * 0.5f, f5, 2.0f * f4 - f2, 1.0f), color2, 0.0f, 4, null);
        }
    }

    public final boolean c(float f2) {
        return f2 >= 0.0f && (cw.a.a() || f2 >= this.d.a("tooltip.delayMs", 250.0f));
    }

    public final void a(boolean bl2, String string, String string2, float f2, boolean bl3, int n2) {
        float f3;
        float f4;
        float f5;
        float f6;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        float f7 = this.d(f2);
        if (f7 <= 0.0f || ((CharSequence)string2).length() == 0) {
            return;
        }
        float f8 = this.i;
        com.monmmo.client.z.l.a a2 = cx.a.a(this.h, f8, this.d, bl2, bl3, n2);
        float f9 = this.e(f2) * this.d.a("popup.slide", 24.0f) * f8;
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + (bl2 ? f9 : -f9), a2.b(), a2.c(), a2.d());
        boolean bl4 = StringsKt.equals((String)string2, (String)"Reverse Mode", (boolean)true);
        Color color = bl4 ? cy.a(this.d, "popup.fill.frenzy", "2A0717", null, 4, null) : cy.a(this.d, "popup.fill", "0E1726", null, 4, null);
        Color color2 = bl4 ? cy.a(this.d, "popup.accent.frenzy", "FF3B5C", null, 4, null) : (bl2 ? cy.a(this.d, "popup.accent.player", "5AB0FF", null, 4, null) : cy.a(this.d, "popup.accent.foe", "FF6B5A", null, 4, null));
        float f10 = this.d.a("popup.alpha", 0.84f);
        float f11 = RangesKt.coerceIn((float)this.d.a("popup.solid", 0.55f), (float)0.0f, (float)0.99f);
        float f12 = a3.c() / (float)96;
        float f13 = Math.max(1.0f, f8);
        for (int i2 = 0; i2 < 96; ++i2) {
            f6 = ((float)i2 + 0.5f) / (float)96;
            f5 = f6 <= f11 ? 1.0f : 1.0f - (f6 - f11) / (1.0f - f11);
            float f14 = bl2 ? a3.f() - (float)(i2 + 1) * f12 : a3.a() + (float)i2 * f12;
            f4 = MathKt.roundToInt((float)f14);
            f3 = MathKt.roundToInt((float)(f14 + f12));
            if (f3 <= f4) continue;
            this.a(new com.monmmo.client.z.l.a(f4, a3.b(), f3 - f4, a3.d()), color, f7 * f10 * f5);
            this.a(new com.monmmo.client.z.l.a(f4, a3.e() - f13, f3 - f4, f13), color2, f7 * 0.7f * f5);
            this.a(new com.monmmo.client.z.l.a(f4, a3.b(), f3 - f4, f13), color2, f7 * 0.7f * f5);
        }
        this.a(new com.monmmo.client.z.l.a(bl2 ? a3.f() - 4.0f * f8 : a3.a(), a3.b(), 4.0f * f8, a3.d()), color2, f7);
        float f15 = this.f(f2);
        if (f15 > 0.0f) {
            Color color3 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue((Object)color3, (String)"");
            this.a(a3, color3, f15 * f7 * 0.6f);
        }
        f6 = 14.0f * f8;
        f5 = a3.c() * RangesKt.coerceAtMost((float)(f11 + 0.3f), (float)1.0f) - f6;
        int n3 = bl2 ? 2 : 0;
        f4 = bl2 ? a3.f() - f6 : a3.a() + f6;
        f3 = a3.e() - 4.0f * f8;
        if (((CharSequence)string).length() > 0) {
            cw.a(this, string + "'s", f4, f3, "subtitle", K, f5, n3, f7, 0.0f, 0.0f, null, 1792, null);
            f3 -= this.c("subtitle") + 1.0f * f8;
        } else {
            f3 -= (a3.d() - this.c("titleLarge")) / 2.0f - 4.0f * f8;
        }
        cw.a(this, string2, f4, f3, "titleLarge", null, f5, n3, f7, 0.0f, 0.0f, null, 1808, null);
    }

    public final float d(float f2) {
        if (f2 < 0.0f) {
            return 0.0f;
        }
        if (cw.a.a()) {
            return f2 < this.c() ? 1.0f : 0.0f;
        }
        float f3 = this.d();
        float f4 = this.d.a("popup.holdMs", 2400.0f);
        float f5 = this.e();
        return RangesKt.coerceIn((float)(f2 < f3 ? f2 / f3 : (f2 < f3 + f4 ? 1.0f : (f2 < f3 + f4 + f5 ? 1.0f - (f2 - f3 - f4) / f5 : 0.0f))), (float)0.0f, (float)1.0f);
    }

    public final float c() {
        return this.d() + this.d.a("popup.holdMs", 2400.0f) + this.e();
    }

    public final float e(float f2) {
        float f3;
        if (cw.a.a() || f2 < 0.0f) {
            return 0.0f;
        }
        float f4 = this.d();
        float f5 = this.d.a("popup.holdMs", 2400.0f);
        if (f2 < f4) {
            float f6 = 1.0f - f2 / f4;
            boolean bl2 = false;
            f3 = f6 * f6;
        } else if (f2 < f4 + f5) {
            f3 = 0.0f;
        } else {
            float f7 = RangesKt.coerceIn((float)((f2 - f4 - f5) / this.e()), (float)0.0f, (float)1.0f);
            boolean bl3 = false;
            f3 = f7 * f7;
        }
        return f3;
    }

    public final float f(float f2) {
        if (cw.a.a() || f2 < 0.0f) {
            return 0.0f;
        }
        return RangesKt.coerceIn((float)(1.0f - f2 / this.d()), (float)0.0f, (float)1.0f);
    }

    private final float d() {
        return RangesKt.coerceAtLeast((float)this.d.a("popup.inMs", 180.0f), (float)1.0f);
    }

    private final float e() {
        return RangesKt.coerceAtLeast((float)this.d.a("popup.outMs", 500.0f), (float)1.0f);
    }

    public final void a(String string, List list) {
        float f2;
        boolean bl2;
        boolean bl3;
        Intrinsics.checkNotNullParameter((Object)list, (String)"");
        if (list.isEmpty()) {
            return;
        }
        float f3 = this.i;
        String string2 = this.a("action.subtitle.font", "subtitle");
        float f4 = this.c(string2) + 3.0f * f3;
        float f5 = 10.0f * f3;
        float f6 = 8.0f * f3;
        Iterator iterator = ((Iterable)list).iterator();
        if (!iterator.hasNext()) {
            throw new NoSuchElementException();
        }
        Pair pair = (Pair)iterator.next();
        boolean bl4 = false;
        float f7 = cw.a(this, (String)pair.getFirst(), string2, 0.0f, 4, null);
        while (iterator.hasNext()) {
            Pair pair2 = (Pair)iterator.next();
            bl3 = false;
            float f8 = cw.a(this, (String)pair2.getFirst(), string2, 0.0f, 4, null);
            f7 = Math.max(f7, f8);
        }
        float f9 = f7;
        Iterator iterator2 = ((Iterable)list).iterator();
        if (!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        Pair pair3 = (Pair)iterator2.next();
        bl3 = false;
        float f10 = cw.a(this, (String)pair3.getSecond(), string2, 0.0f, 4, null);
        while (iterator2.hasNext()) {
            Pair pair4 = (Pair)iterator2.next();
            bl2 = false;
            float f11 = cw.a(this, (String)pair4.getSecond(), string2, 0.0f, 4, null);
            f10 = Math.max(f10, f11);
        }
        float f12 = f10;
        String string3 = string;
        if (string3 != null) {
            String string4 = string3;
            bl2 = false;
            f2 = cw.a(this, string4, string2, 0.0f, 4, null);
        } else {
            f2 = 0.0f;
        }
        float f13 = f2;
        float f14 = Math.max(f13, f9 + 18.0f * f3 + f12) + 2.0f * f5;
        int n2 = list.size() + (string != null ? 1 : 0);
        float f15 = (float)n2 * f4 + 2.0f * f6;
        com.monmmo.client.z.l.a a2 = cx.a(cx.a, this.h, f3, this.d, 0.0f, 8, null);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(this.h.f() - f14 - 12.0f * f3, a2.e() + 8.0f * f3, f14, f15);
        Color color = cy.a(this.d, "tooltip.border", "445062", null, 4, null);
        float f16 = Math.max(1.0f, f3);
        cw.a(this, new com.monmmo.client.z.l.a(a3.a() - f16, a3.b() - f16, a3.c() + 2.0f * f16, a3.d() + 2.0f * f16), color, 0.0f, 4, null);
        this.a(a3, cy.a(this.d, "panel.fill", "000000", null, 4, null), 0.88f);
        float f17 = a3.e() - f6;
        if (string != null) {
            cw.a(this, string, a3.a() + f5, f17, string2, Color.WHITE, a3.c() - 2.0f * f5, 0, 0.0f, 0.0f, 0.0f, null, 1984, null);
            f17 -= f4;
        }
        for (Object pairObj : list) {
            Pair pair5 = (Pair)pairObj;
            String string5 = (String)pair5.component1();
            String string6 = (String)pair5.component2();
            cw.a(this, string5, a3.a() + f5, f17, string2, Color.WHITE, 0.0f, 0, 0.0f, 0.0f, 0.0f, null, 2016, null);
            cw.a(this, string6, a3.f() - f5, f17, string2, Color.WHITE, 0.0f, 2, 0.0f, 0.0f, 0.0f, null, 1952, null);
            f17 -= f4;
        }
    }

    public final void a(String string, String string2, Texture texture, Texture texture2) {
        boolean bl2;
        Object object;
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        float f2 = this.i;
        com.monmmo.client.z.l.a a2 = cx.a.m(this.h, f2, this.d);
        this.a(a2, cy.a(this.d, "header.fill", "949494", null, 4, null), this.d.a("header.alpha", 0.58f));
        String string3 = this.a("header.font", "title");
        cw.a(this, this.d.a("header.vs", "VS"), a2.a() + a2.c() / 2.0f, a2.e() - 12.0f * f2, this.a("header.vs.font", "titleLarge"), null, 0.0f, 1, 0.0f, 0.0f, 0.0f, null, 1968, null);
        com.monmmo.client.z.l.a a3 = cx.a.g(a2, f2, this.d, false);
        com.monmmo.client.z.l.a a4 = cx.a.g(a2, f2, this.d, true);
        Texture texture3 = texture2;
        if (texture3 != null) {
            object = texture3;
            bl2 = false;
            this.b.setColor(Color.WHITE);
            this.b.draw((Texture)object, a3.a(), a3.b(), a3.c(), a3.d());
        }
        Texture texture4 = texture;
        if (texture4 != null) {
            object = texture4;
            bl2 = false;
            this.b.setColor(Color.WHITE);
            this.b.draw((Texture)object, a4.a(), a4.b(), a4.c(), a4.d());
        }
        com.monmmo.client.z.l.a a5 = cx.a.b(a2, f2, this.d, false, texture2 != null);
        object = cx.a.b(a2, f2, this.d, true, texture != null);
        cw.a(this, string2, a5.a(), a2.e() - 12.0f * f2, string3, null, a5.c(), 0, 0.0f, 0.0f, 0.0f, null, 2000, null);
        cw.a(this, string, ((com.monmmo.client.z.l.a)object).f(), a2.e() - 12.0f * f2, string3, null, ((com.monmmo.client.z.l.a)object).c(), 2, 0.0f, 0.0f, 0.0f, null, 1936, null);
    }

    private static final int a(int n2, int n3, int n4) {
        int n5 = Math.abs(n4 - n2);
        return Math.max(1, MathKt.roundToInt((float)((float)(n3 * (n2 + 1 - n5)) / ((float)n2 + 1.0f))));
    }

    private static final float a(cw cw2, String string, String string2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        return cw.a(cw2, string2, string, 0.0f, 4, null);
    }

    private static final float b(cw cw2, String string, String string2) {
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        return cw.a(cw2, string2, string, 0.0f, 4, null);
    }

    static {
        Object[] objectArray = new String[]{"title", "titleLarge", "subtitle", "message"};
        n = CollectionsKt.listOf((Object[])objectArray);
        o = Color.valueOf((String)"2a3642");
        p = Color.valueOf((String)"1f242a");
        q = Color.valueOf((String)"3a4650");
        r = Color.valueOf((String)"1e2831");
        s = Color.valueOf((String)"d86230");
        t = Color.valueOf((String)"f0d060");
        u = Color.valueOf((String)"0e141a");
        v = Color.valueOf((String)"8a9098");
        w = new Color(0.05f, 0.07f, 0.09f, 0.35f);
        x = Color.valueOf((String)"8a909880");
        y = Color.valueOf((String)"8a929a");
        z = Color.valueOf((String)"ffd75e");
        D = Color.valueOf((String)"d6dde3");
        E = Color.valueOf((String)"2a3038");
        F = Color.valueOf((String)"000000");
        G = Color.valueOf((String)"26313c");
        H = Color.valueOf((String)"76787e");
        I = Color.valueOf((String)"f4f4f4");
        objectArray = new String[]{"###############.", "#cccc#ccsc#cccc#", "#ccs###cc##cccc#", "#cccc#ccsc#cc###", "##############.."};
        J = CollectionsKt.listOf((Object[])objectArray);
        K = Color.valueOf((String)"C8D2E0");
        L = new Color();
        M = Color.valueOf((String)"3e9e4c");
        N = Color.valueOf((String)"d86230");
    }


    // ---------------------------------------------------------------------------------------
    // Dark Glass battle chrome (MonMMO Dark Glass UI patch). Active when the skin sets
    // darkglass.enabled = 1; every size below is in battle pixels times this.i.
    // ---------------------------------------------------------------------------------------

    /** The move info panel from the mockup, docked right of the move grid. */
    private final void dgInfo(String name, String type, String category, Integer power, Integer accuracy, Integer priority, String desc) {
        float s = this.i;
        com.monmmo.client.z.l.a panel = cx.a.a(this.h, s, this.d, 1.0f);
        com.monmmo.client.z.l.a r = cx.a.o(panel, s, this.d, dgMegaShown());
        if (r.c() < 40.0f * s) {
            return;
        }
        this.dgPlate(r, "darkglass.plate", "glass-plate");
        float padX = this.d.a("tooltip.padX", 9.0f) * s;
        float padY = this.d.a("tooltip.padY", 6.0f) * s;
        String title = this.a("action.title.font", "title");
        String sub = this.a("tooltip.font", "subtitle");
        Color ink = this.dgColor("tooltip.ink", "E8EAF4");
        Color dim = this.dgColor("darkglass.ink.dim", "B8BEDA");
        float x0 = r.a() + padX;
        float x1 = r.f() - padX;
        // header: type icon, name, "Physical · Ground"
        float icon = this.d.a("tooltip.icon", 18.0f) * s;
        float headTop = r.e() - padY;
        float headMid = headTop - icon / 2.0f;
        float nameX = x0;
        if (type != null) {
            String tk = "type." + type.toLowerCase(Locale.ROOT).trim();
            Color tc = this.d.a(tk) ? this.dgColor(tk, "76787E") : this.dgColor("type.unknown", "76787E");
            Texture badge = DarkGlassArt.typeBadge(type);
            if (badge != null) {
                float bw = icon * (float)badge.getWidth() / (float)badge.getHeight();
                this.b.setColor(Color.WHITE);
                this.b.draw(badge, (float)MathKt.roundToInt((float)x0), (float)MathKt.roundToInt((float)(headTop - icon)), (float)MathKt.roundToInt((float)bw), icon);
                nameX = x0 + bw + 8.0f * s;
            } else {
                com.monmmo.client.z.l.a ir = new com.monmmo.client.z.l.a((float)MathKt.roundToInt((float)x0), (float)MathKt.roundToInt((float)(headTop - icon)), icon, icon);
                String pill = this.d.a("move.typePill.image", "type-pill");
                cw.a(this, pill, ir, H, 1.0f, false, tc, 16, null);
                this.dgOutline(ir, Color.WHITE, 0.25f);
                nameX = ir.f() + 7.0f * s;
            }
        }
        float nameCap = this.d.a("tooltip.name.cap", 11.0f) * s;
        this.dgText(name, nameX, headMid + nameCap / 2.0f, title, Color.WHITE, x1 - nameX, 0, nameCap);
        float rowCap = this.d.a("tooltip.row.cap", 9.0f) * s;
        String kind = "";
        if (category != null && category.trim().length() > 0) {
            kind = dgTitleCase(category.trim().toUpperCase(Locale.ROOT));
        }
        if (type != null && type.trim().length() > 0) {
            kind = kind + (kind.length() > 0 ? " · " : "") + dgTitleCase(type.trim().toUpperCase(Locale.ROOT));
        }
        if (kind.length() > 0) {
            float nameW = this.a(name, title, nameCap);
            this.dgText(kind, nameX + nameW + 14.0f * s, headMid + rowCap / 2.0f, sub, this.dgColor("darkglass.ink.accent", "BD9AFF"), x1 - nameX - nameW - 14.0f * s, 0, rowCap);
        }
        float y = headTop - icon - 5.0f * s;
        this.dgHairline(x0, x1, y, 1.0f);
        float rowH = rowCap * 1.95f;
        if (category != null) {
            String p1 = this.d.a("move.power.word", "Power:") + " " + (power == null || power <= 0 ? "--" : String.valueOf(power));
            String p2 = this.d.a("move.accuracy.word", "Accuracy:") + " " + (accuracy == null || accuracy <= 0 ? "--" : String.valueOf(accuracy));
            String p3 = this.d.a("move.priority.word", "Priority:") + " " + this.a(priority);
            float colW = (x1 - x0) / 3.0f;
            float ry = y - (rowH - rowCap) / 2.0f;
            this.dgText(p1, x0, ry, sub, ink, colW - 4.0f * s, 0, rowCap);
            this.dgText(p2, x0 + colW, ry, sub, ink, colW - 4.0f * s, 0, rowCap);
            this.dgText(p3, x0 + 2.0f * colW, ry, sub, ink, colW, 0, rowCap);
            y -= rowH;
            this.dgHairline(x0, x1, y, 1.0f);
        }
        if (desc != null && !StringsKt.isBlank((CharSequence)desc)) {
            float ly = y - (rowH - rowCap) / 2.0f;
            // The panel only has room for one line under the stats: shrink a slightly-too-long
            // description (down to 80%) so it still fits whole before falling back to wrapping.
            float descCap = rowCap;
            float descW = this.a(desc, sub, rowCap);
            if (descW > x1 - x0 && ly - rowCap * 2.5f < r.b() + padY * 0.5f) {
                descCap = Math.max(rowCap * 0.8f, rowCap * (x1 - x0) * 0.98f / descW);
            }
            for (Object o : this.a(desc, sub, descCap, x1 - x0)) {
                if (ly - descCap < r.b() + padY * 0.5f) break;
                this.dgText((String)o, x0, ly, sub, dim, x1 - x0, 0, descCap);
                ly -= descCap * 1.5f;
            }
        }
    }

    private final boolean dg() {
        return this.d.a("darkglass.enabled", 0.0f) > 0.0f;
    }

    // The animated Mega Evolution button: mega-idle loops while it is offered, pressing it
    // (x.java arms Mega exactly as before) switches to mega-active, restarted from frame 0.
    private static long dgMegaFrame = -10L;
    private static boolean dgMegaArmed;
    private static long dgMegaSince = System.nanoTime();

    /** True while the Mega button was drawn this frame or the last (x.java draws it before the info panel). */
    private static boolean dgMegaShown() {
        return com.badlogic.gdx.Gdx.graphics != null && dgMegaFrame >= com.badlogic.gdx.Gdx.graphics.getFrameId() - 1L;
    }

    private final boolean dgMega(com.monmmo.client.z.l.a r, boolean available, boolean armed, String prefix) {
        Texture sheet = DarkGlassArt.textureAt("skins/testmmo/" + this.d.a(armed ? "mega.sheet.armed" : "mega.sheet", armed ? "mega-active" : "mega-idle") + ".png");
        if (sheet == null) {
            return false;
        }
        if (com.badlogic.gdx.Gdx.graphics != null) {
            dgMegaFrame = com.badlogic.gdx.Gdx.graphics.getFrameId();
        }
        long now = System.nanoTime();
        if (armed != dgMegaArmed) {
            dgMegaArmed = armed;
            dgMegaSince = now;
        }
        int cols = Math.max(1, (int)this.d.a("mega.cols", 6.0f));
        int frames = Math.max(1, (int)this.d.a("mega.frames", 30.0f));
        int rows = (frames + cols - 1) / cols;
        float frameMs = Math.max(1.0f, this.d.a("mega.frameMs", 100.0f));
        int frame = available ? (int)((float)((now - dgMegaSince) / 1000000L) / frameMs) % frames : 0;
        int fw = sheet.getWidth() / cols;
        int fh = sheet.getHeight() / rows;
        // keep the art's aspect inside r, centred
        float w = r.c();
        float h = w * (float)fh / (float)fw;
        if (h > r.d()) {
            h = r.d();
            w = h * (float)fw / (float)fh;
        }
        float x = r.a() + (r.c() - w) / 2.0f;
        float y = r.b() + (r.d() - h) / 2.0f;
        this.b.setColor(1.0f, 1.0f, 1.0f, available ? 1.0f : this.d.a("mega.disabledAlpha", 0.4f));
        this.b.draw(sheet, x, y, w, h, frame % cols * fw, frame / cols * fh, fw, fh, false, false);
        this.b.setColor(Color.WHITE);
        if (prefix != null && prefix.trim().length() > 0) {
            float cap = this.d.a("back.cap", 10.0f) * this.i * 0.8f;
            this.dgText(prefix.trim(), r.a(), r.b() + cap * 1.2f, this.a("mega.font", "title"), Color.WHITE, r.c(), 0, cap);
        }
        return true;
    }

    private final Color dgColor(String key, String fallback) {
        return cy.a(this.d, key, fallback, null, 4, null);
    }

    private final void dgPlate(com.monmmo.client.z.l.a r, String key, String fallback) {
        NinePatch np = this.d.c(this.d.a(key, fallback));
        if (np == null) {
            this.a(r, this.dgColor("tooltip.fill", "10142A"), 0.9f);
            return;
        }
        np.scale(this.i, this.i);
        np.draw((Batch)this.b, r.a(), r.b(), r.c(), r.d());
        np.scale(1.0f / this.i, 1.0f / this.i);
    }

    private final void dgText(String text, float x, float yTop, String font, Color ink, float maxW, int align, float cap) {
        this.a(text, x, yTop, font, ink, maxW <= 0.0f ? Float.MAX_VALUE : maxW, align, 1.0f, cap, -1.0f, null);
    }

    private final void dgOutline(com.monmmo.client.z.l.a r, Color c, float alpha) {
        float t = Math.max(1.0f, (float)MathKt.roundToInt((float)this.i));
        this.a(new com.monmmo.client.z.l.a(r.a(), r.b(), r.c(), t), c, alpha);
        this.a(new com.monmmo.client.z.l.a(r.a(), r.e() - t, r.c(), t), c, alpha);
        this.a(new com.monmmo.client.z.l.a(r.a(), r.b(), t, r.d()), c, alpha);
        this.a(new com.monmmo.client.z.l.a(r.f() - t, r.b(), t, r.d()), c, alpha);
    }

    private final void dgHairline(float x0, float x1, float y, float alpha) {
        float t = Math.max(1.0f, (float)MathKt.roundToInt((float)this.i));
        this.a(new com.monmmo.client.z.l.a(x0, (float)MathKt.roundToInt((float)y), Math.max(x1 - x0, 0.0f), t), this.dgColor("darkglass.divider", "5D6488"), 0.55f);
    }

    /** Rounded bar: dark track, then the fill, both from the white texture (caps are squared at small sizes). */
    /** Flat bar: dark track with a hairline rim, then the fill with a soft top sheen. */
    private final void dgBar(com.monmmo.client.z.l.a r, float frac, Color fill) {
        com.monmmo.client.z.l.a rr = new com.monmmo.client.z.l.a((float)MathKt.roundToInt((float)r.a()), (float)MathKt.roundToInt((float)r.b()), (float)MathKt.roundToInt((float)r.c()), Math.max(2.0f, (float)MathKt.roundToInt((float)r.d())));
        this.a(rr, this.dgColor("darkglass.track", "0B0E1E"), 0.95f);
        this.dgOutline(rr, this.dgColor("darkglass.divider", "5D6488"), 0.45f);
        float inset = Math.max(1.0f, (float)MathKt.roundToInt((float)this.i));
        float fw = (float)MathKt.roundToInt((float)((rr.c() - 2.0f * inset) * RangesKt.coerceIn((float)frac, (float)0.0f, (float)1.0f)));
        if (fw <= 0.0f) {
            return;
        }
        com.monmmo.client.z.l.a fr = new com.monmmo.client.z.l.a(rr.a() + inset, rr.b() + inset, fw, Math.max(rr.d() - 2.0f * inset, 1.0f));
        this.a(fr, fill, 1.0f);
        float sheen = Math.max(1.0f, (float)MathKt.roundToInt((float)(fr.d() * 0.4f)));
        this.a(new com.monmmo.client.z.l.a(fr.a(), fr.e() - sheen, fr.c(), sheen), Color.WHITE, 0.22f);
    }

    private static final String dgTitleCase(String raw) {
        String t = raw.trim();
        if (t.isEmpty()) {
            return t;
        }
        boolean shouting = t.equals(t.toUpperCase(Locale.ROOT)) || t.equalsIgnoreCase("Pokémon");
        if (!shouting) {
            return t;
        }
        String lower = t.toLowerCase(Locale.ROOT);
        return Character.toUpperCase(lower.charAt(0)) + lower.substring(1);
    }

    private static final int dgCommandSlot(String title) {
        String k = title.trim().toUpperCase(Locale.ROOT);
        if (k.equals("FIGHT")) return 0;
        if (k.equals("BAG") || k.equals("BALL")) return 1;
        if (k.startsWith("POK")) return 2;
        if (k.equals("RUN") || k.equals("FORFEIT")) return 3;
        return -1;
    }

    private final void dgCommand(com.monmmo.client.z.l.a a2, String title, boolean selected, boolean enabled, float anim) {
        float s = this.i;
        this.a(a2, selected, enabled, anim);
        int slot = dgCommandSlot(title);
        String label = dgTitleCase(title);
        String font = this.a("action.title.font", "title");
        float cap = Math.min(12.0f * s, this.a(font, a2.d() * 0.7f));
        float midY = a2.b() + a2.d() / 2.0f;
        Color ink = enabled ? Color.WHITE : y;
        float iconSize = this.d.a("action.icon.size", 15.0f) * s;
        float iconX = a2.a() + this.d.a("action.icon.left", 22.0f) * s;
        String[] icons = new String[]{"cmd-fight", "cmd-bag", "cmd-pokemon", "cmd-run"};
        float textX = iconX;
        if (slot >= 0) {
            Texture icon = this.d.b(icons[slot]);
            if (icon != null) {
                this.b.setColor(1.0f, 1.0f, 1.0f, enabled ? 1.0f : 0.45f);
                this.b.draw(icon, (float)MathKt.roundToInt((float)iconX), (float)MathKt.roundToInt((float)(midY - iconSize / 2.0f)), iconSize, iconSize);
                this.b.setColor(Color.WHITE);
            }
            textX = iconX + iconSize + 7.0f * s;
        }
        float badge = this.d.a("action.keyBadges", 0.0f) > 0.0f && slot >= 0 ? this.d.a("action.keyBadge.size", 13.0f) * s : 0.0f;
        this.dgText(label, textX, midY + cap / 2.0f, font, ink, a2.f() - textX - badge - 10.0f * s, 0, cap);
        if (selected && enabled) {
            this.a(a2.a() + 7.0f * s + this.d.a("cursor.width", 6.0f) * s + this.d.a("cursor.gap", 3.0f) * s, midY, a2.a() + 4.0f * s);
        }
        if (badge > 0.0f) {
            com.monmmo.client.z.l.a br = new com.monmmo.client.z.l.a((float)MathKt.roundToInt((float)(a2.f() - 8.0f * s - badge)), (float)MathKt.roundToInt((float)(midY - badge / 2.0f)), (float)MathKt.roundToInt((float)badge), (float)MathKt.roundToInt((float)badge));
            this.a(br, this.dgColor("darkglass.track", "0B0E1E"), 0.55f);
            this.dgOutline(br, this.dgColor("darkglass.ink.dim", "B8BEDA"), 0.75f);
            String sub = this.a("action.subtitle.font", "subtitle");
            float bc = badge * 0.55f;
            this.dgText(String.valueOf(slot + 1), br.a() + br.c() / 2.0f, br.b() + (br.d() + bc) / 2.0f, sub, this.dgColor("darkglass.ink.dim", "B8BEDA"), 0.0f, 1, bc);
        }
    }

    /** The bottom strip: glass plate; the command prompt in its own column with a divider. */
    private final com.monmmo.client.z.l.a dgStrip(List list, float unroll, boolean side, String prompt, boolean moveMenu) {
        float s = this.i;
        com.monmmo.client.z.l.a a2 = cx.a.a(this.h, s, this.d, unroll);
        if (a2.d() < 8.0f * s) {
            return a2;
        }
        float inset = this.d.a("darkglass.panel.inset", 6.0f) * s;
        com.monmmo.client.z.l.a glass = new com.monmmo.client.z.l.a(a2.a() + inset, a2.b() + inset, a2.c() - 2.0f * inset, a2.d() - inset);
        this.dgPlate(glass, "darkglass.panel", "panel-glass");
        if (!side) {
            com.monmmo.client.z.l.a a3 = cx.a.a(a2, s, this.d);
            float f4 = RangesKt.coerceAtLeast((float)(a3.c() - 8.0f * s), (float)1.0f);
            String font = this.a("message.font", "message");
            float lh = this.c(font);
            int rows = RangesKt.coerceAtLeast((int)((int)(a3.d() / lh)), (int)1);
            ArrayList lines = new ArrayList();
            for (Object t2 : list) {
                String line = (String)t2;
                CollectionsKt.addAll((Collection)lines, (Iterable)cd.a.b(line, f4, arg_0 -> cw.a(this, font, (String)arg_0)));
            }
            float yy = a3.e();
            for (Object line : a.a(lines, rows)) {
                cw.a(this, (String)line, a3.a(), yy, font, null, f4, 0, 0.0f, 0.0f, 0.0f, null, 2000, null);
                yy -= lh;
            }
            return a2;
        }
        if (moveMenu) {
            return a2;
        }
        if ((prompt == null || StringsKt.isBlank((CharSequence)prompt)) && this.dgSelfName != null) {
            prompt = "What will " + this.dgSelfName + " do?";
        }
        if (prompt == null || StringsKt.isBlank((CharSequence)prompt)) {
            return a2;
        }
        float colW = this.d.a("action.promptWidth", 150.0f) * s;
        float left = glass.a() + 14.0f * s;
        float right = glass.a() + colW;
        String font = this.a("action.title.font", "title");
        float cap = 12.0f * s;
        List wrapped = this.a(prompt, font, cap, right - left - 6.0f * s);
        float lineH = cap * 1.75f;
        float blockH = (float)wrapped.size() * lineH - (lineH - cap);
        float yTop = glass.b() + (glass.d() + blockH) / 2.0f;
        for (Object o : wrapped) {
            this.dgText((String)o, left, yTop, font, Color.WHITE, right - left, 0, cap);
            yTop -= lineH;
        }
        float t = Math.max(1.0f, (float)MathKt.roundToInt((float)s));
        this.a(new com.monmmo.client.z.l.a((float)MathKt.roundToInt((float)right), glass.b() + 12.0f * s, t, glass.d() - 24.0f * s), this.dgColor("darkglass.divider", "5D6488"), 0.7f);
        return a2;
    }

    /** HP box as one glass plate: centred "Name (gender) Lv. N", HP row with numbers, EXP row. */
    private String dgSelfName;

    /** One ball per party slot: full, status (amber dot), fainted (dim grey), empty (faint ring). */
    private final void dgParty(List party, float x, float y, float size) {
        Texture tex = this.d.b("cmd-pokemon");
        float gap = 3.0f * this.i;
        float bx = x;
        for (Object o : CollectionsKt.take((Iterable)party, (int)6)) {
            int st = o instanceof Number ? ((Number)o).intValue() : 0;
            float px = (float)MathKt.roundToInt((float)bx);
            float py = (float)MathKt.roundToInt((float)y);
            if (tex != null) {
                switch (st) {
                    case 3 -> this.b.setColor(1.0f, 1.0f, 1.0f, 0.18f);
                    case 2 -> this.b.setColor(0.45f, 0.45f, 0.5f, 0.75f);
                    default -> this.b.setColor(Color.WHITE);
                }
                this.b.draw(tex, px, py, size, size);
                this.b.setColor(Color.WHITE);
            }
            if (st == 1) {
                float dot = Math.max(2.0f, size * 0.38f);
                this.a(new com.monmmo.client.z.l.a(px + size - dot * 0.8f, py, dot, dot), this.dgColor("darkglass.party.status", "F2B33D"), 1.0f);
            }
            bx += size + gap;
        }
    }

    /** Status badge (icon + word on the status colour), right-aligned at `right`, bottom at y. */
    private final void dgStatus(String code, float right, float y, float h) {
        float s = this.i;
        String k = code.trim().toUpperCase(Locale.ROOT);
        String word;
        String hex;
        switch (k) {
            case "BRN" -> { word = "Burned"; hex = "E8642C"; }
            case "FRZ" -> { word = "Frozen"; hex = "3FA8DC"; }
            case "SLP" -> { word = "Asleep"; hex = "7C8299"; }
            case "PAR" -> { word = "Paralyzed"; hex = "D9A81E"; }
            case "PSN" -> { word = "Poisoned"; hex = "9B4FC4"; }
            case "TOX" -> { word = "Badly poisoned"; hex = "6B2496"; }
            case "FNT" -> { word = "Fainted"; hex = "B83A3A"; }
            default -> { word = k; hex = "76787E"; }
        }
        Color fill = this.dgColor("darkglass.status." + k.toLowerCase(Locale.ROOT), hex);
        String font = this.a("action.subtitle.font", "subtitle");
        float cap = h * 0.5f;
        float icon = h - 4.0f * s;
        Texture tex = this.d.b("status-" + k.toLowerCase(Locale.ROOT));
        float w = this.a(word, font, cap) + (tex != null ? icon + 4.0f * s : 0.0f) + 12.0f * s;
        com.monmmo.client.z.l.a r = new com.monmmo.client.z.l.a((float)MathKt.roundToInt((float)(right - w)), (float)MathKt.roundToInt((float)y), (float)MathKt.roundToInt((float)w), (float)MathKt.roundToInt((float)h));
        this.dgPlate(r, "darkglass.chip", "type-pill");
        this.a(new com.monmmo.client.z.l.a(r.a() + 1.0f, r.b() + 1.0f, r.c() - 2.0f, r.d() - 2.0f), fill, 0.92f);
        float tx = r.a() + 6.0f * s;
        if (tex != null) {
            this.b.setColor(Color.WHITE);
            this.b.draw(tex, (float)MathKt.roundToInt((float)tx), (float)MathKt.roundToInt((float)(r.b() + (h - icon) / 2.0f)), icon, icon);
            tx += icon + 4.0f * s;
        }
        this.dgText(word, tx, r.b() + (h + cap) / 2.0f, font, Color.WHITE, 0.0f, 0, cap);
    }

    /** "Turn N" pill, top centre of the battle window. */
    private final void dgTurn() {
        int turn = DarkGlassBattle.turn();
        if (turn <= 0 || this.d.a("darkglass.turn.show", 1.0f) <= 0.0f) {
            return;
        }
        float s = this.i;
        String font = this.a("action.subtitle.font", "subtitle");
        float cap = 8.5f * s;
        String label = "Turn " + turn;
        float w = this.a(label, font, cap) + 22.0f * s;
        float h = 17.0f * s;
        com.monmmo.client.z.l.a r = new com.monmmo.client.z.l.a((float)MathKt.roundToInt((float)(this.h.a() + (this.h.c() - w) / 2.0f)), (float)MathKt.roundToInt((float)(this.h.e() - h - 7.0f * s)), (float)MathKt.roundToInt((float)w), (float)MathKt.roundToInt((float)h));
        this.dgPlate(r, "darkglass.plate", "glass-plate");
        this.dgText(label, r.a() + r.c() / 2.0f, r.b() + (r.d() + cap) / 2.0f, font, this.dgColor("darkglass.ink.gold", "E9C46A"), 0.0f, 1, cap);
    }

    private final void dgWaiting() {
        String label = DarkGlassBattle.waitingMessage();
        if (label == null) {
            return;
        }
        float s = this.i;
        String font = this.a("action.subtitle.font", "subtitle");
        float cap = 11.0f * s;
        String dots = "...".substring(0, (int)((System.currentTimeMillis() / 500L) % 4L));
        float w = Math.min(this.h.c() - 24.0f * s, Math.max(220.0f * s, this.a(label + "...", font, cap) + 32.0f * s));
        float h = 32.0f * s;
        com.monmmo.client.z.l.a r = new com.monmmo.client.z.l.a((float)MathKt.roundToInt((float)(this.h.a() + (this.h.c() - w) / 2.0f)), (float)MathKt.roundToInt((float)(this.h.e() - h - 32.0f * s)), (float)MathKt.roundToInt((float)w), (float)MathKt.roundToInt((float)h));
        this.dgPlate(r, "darkglass.plate", "glass-plate");
        this.dgText(label + dots, r.a() + r.c() / 2.0f, r.b() + (r.d() + cap) / 2.0f, font, Color.WHITE, r.c() - 16.0f * s, 1, cap);
    }

    private final com.monmmo.client.z.l.a dgBox(com.monmmo.client.z.l.a a5, boolean self, String name, int level, float hpShown, int hpCur, int hpMax, String status, Float xp, boolean caught, int gender, Texture texture, List chips, boolean slim, boolean trainerBattle) {
        float s = this.i;
        com.monmmo.client.z.l.a given = a5;
        float padX = this.d.a("darkglass.plate.padX", 9.0f) * s;
        float padY = this.d.a("darkglass.plate.padY", 5.0f) * s;
        float gap = this.d.a("box.labelGap", 2.0f) * s;
        float band = this.d.a("box.labelBand", 15.0f) * s;
        boolean full = self && !slim;
        boolean showHpNumbers = full || (!self && !trainerBattle && hpMax > 0);
        float xpH = full ? (this.d.a("bar.xp.height", 5.0f) + this.d.a("box.labelGap", 2.0f) + 2.0f) * s : 0.0f;
        List party = DarkGlassBattle.slots(self);
        float ball = this.d.a("darkglass.party.ball", 14.0f) * s;
        boolean hasStatus = status.length() > 0 && this.d.a("darkglass.status.badge", 1.0f) > 0.0f;
        float rowH = party != null && !party.isEmpty() || hasStatus ? ball + 4.0f * s : 0.0f;
        if (self && rowH > 0.0f) {
            // keep the plate's bottom edge where it was: grow upward for our side
            a5 = new com.monmmo.client.z.l.a(a5.a(), a5.b() + rowH, a5.c(), a5.d());
        }
        com.monmmo.client.z.l.a plate = new com.monmmo.client.z.l.a(a5.a() - padX, a5.b() - xpH - rowH - padY, a5.c() + 2.0f * padX, a5.d() + gap + band + xpH + rowH + 2.0f * padY);
        this.dgPlate(plate, "darkglass.plate", "glass-plate");
        // name line
        String font = this.a("box.name.font", "title");
        com.monmmo.client.z.l.a nameBand = new com.monmmo.client.z.l.a(a5.a(), a5.e() + gap, a5.c(), band);
        float cap = Math.min(this.d.a("box.name.cap", 12.0f) * s, this.a(font, band));
        String lv = " " + this.d.a("box.level.word", "Lv.") + " " + level;
        String mark = switch (gender) {
            case -1 -> "";
            case 1 -> "♀";
            default -> "♂";
        };
        String plain = DarkGlassArt.unshiny(name);
        boolean shiny = plain != null;
        if (shiny) {
            name = plain;
        }
        if (self) {
            this.dgSelfName = name;
        }
        float starW = shiny ? cap * 1.25f + 4.0f * s : 0.0f;
        float nameW = this.a(name, font, cap);
        cx.a line = cx.a.a(nameBand, nameW + starW, mark.length() == 0 ? 0.0f : this.a(" " + mark, font, cap), this.a(lv, font, cap));
        float nameY = nameBand.b() + (nameBand.d() + cap) / 2.0f;
        this.dgText(name, line.a(), nameY, font, Color.WHITE, line.d(), 0, cap);
        if (shiny) {
            Texture star = this.d.b("star");
            if (star != null) {
                float sz = cap * 1.25f;
                float sx = line.a() + Math.min(nameW, line.d()) + 3.0f * s;
                this.b.setColor(Color.WHITE);
                this.b.draw(star, (float)MathKt.roundToInt((float)sx), (float)MathKt.roundToInt((float)(nameY - cap / 2.0f - sz / 2.0f)), sz, sz);
            }
        }
        if (mark.length() > 0) {
            this.a(" " + mark, line.b(), nameY, font, this.a(gender), Float.MAX_VALUE, 0, 1.0f, cap, 1.0f, this.dgColor("box.gender.border", "0E1224"));
        }
        this.dgText(lv, line.c(), nameY, font, Color.WHITE, 0.0f, 0, cap);
        // HP row
        String sub = this.a("action.subtitle.font", "subtitle");
        String numFont = this.a("box.numbers.font", "title");
        float tagCap = 8.0f * s;
        String tag = this.d.a("box.hpTag", "HP");
        float tagW = this.a(tag, sub, tagCap) + 5.0f * s;
        float barH = this.d.a("bar.hp.height", 6.0f) * s;
        float rowMid = a5.b() + a5.d() / 2.0f;
        float frac = hpMax > 0 ? RangesKt.coerceIn((float)(hpShown / (float)hpMax), (float)0.0f, (float)1.0f) : 0.0f;
        String numbers = hpCur + this.d.a("box.numbers.separator", " / ") + hpMax;
        float numCap = Math.min(this.d.a("box.numbers.cap", 11.0f) * s, 11.0f * s);
        float numW = showHpNumbers ? this.a(numbers, numFont, numCap) + 8.0f * s : 0.0f;
        this.dgText(tag, a5.a(), rowMid + tagCap / 2.0f, sub, this.dgColor("darkglass.ink.gold", "E9C46A"), 0.0f, 0, tagCap);
        com.monmmo.client.z.l.a bar = new com.monmmo.client.z.l.a(a5.a() + tagW, (float)MathKt.roundToInt((float)(rowMid - barH / 2.0f)), RangesKt.coerceAtLeast((float)(a5.c() - tagW - numW), (float)4.0f), barH);
        this.dgBar(bar, frac, this.b(frac));
        if (showHpNumbers) {
            this.dgText(numbers, a5.f(), rowMid + numCap / 2.0f, numFont, Color.WHITE, 0.0f, 2, numCap);
        }
        if (full) {
            float xh = this.d.a("bar.xp.height", 5.0f) * s;
            float xy = a5.b() - gap - xh - 1.0f * s;
            float xCap = 6.5f * s;
            String xt = "EXP";
            float xw = this.a(xt, sub, xCap) + 5.0f * s;
            Color cyan = this.dgColor("bar.xp.fill", "3FC7F5");
            this.dgText(xt, a5.a(), xy + xh / 2.0f + xCap / 2.0f, sub, cyan, 0.0f, 0, xCap);
            int need = DarkGlassBattle.expToNext(level);
            if (need > 0 && this.d.a("darkglass.exp.toNext", 1.0f) > 0.0f) {
                // "1,234 to Lv. 34" in the numbers column
                String nt = String.format(java.util.Locale.ROOT, "%,d", need) + " to Lv. " + (level + 1);
                float nCap = 6.5f * s;
                float nw = Math.max(numW, this.a(nt, sub, nCap) + 8.0f * s);
                this.dgText(nt, a5.f(), xy + xh / 2.0f + nCap / 2.0f, sub, this.dgColor("darkglass.ink.dim", "B8BEDA"), 0.0f, 2, nCap);
                this.dgBar(new com.monmmo.client.z.l.a(a5.a() + xw, (float)MathKt.roundToInt((float)xy), RangesKt.coerceAtLeast((float)(a5.c() - xw - nw), (float)8.0f), xh), xp != null ? xp.floatValue() : 0.0f, cyan);
            } else {
                this.dgBar(new com.monmmo.client.z.l.a(a5.a() + xw, (float)MathKt.roundToInt((float)xy), a5.c() - xw - numW, xh), xp != null ? xp.floatValue() : 0.0f, cyan);
            }
        }
        if (rowH > 0.0f && party != null && !party.isEmpty()) {
            this.dgParty(party, a5.a(), plate.b() + padY, ball);
        }
        if (hasStatus) {
            this.dgStatus(status, a5.f(), plate.b() + padY - 1.0f * s, ball + 2.0f * s);
        }
        if (!self) {
            this.dgTurn();
            this.dgWaiting();
        }
        com.monmmo.client.z.l.a side = null;
        if (status.length() > 0 && !hasStatus) {
            side = cx.a.f(plate, s, this.d, self);
            this.c(side, status);
        } else if (caught && !self) {
            side = cx.a.b(plate, s);
            this.a(side, texture);
        }
        this.a(plate, chips, self, cx.a.a(side, s));
        return given;
    }

    public static final class a {
        private a() {
        }

        public final List a(List list, int n2) {
            Intrinsics.checkNotNullParameter((Object)list, (String)"");
            return CollectionsKt.takeLast((List)list, (int)RangesKt.coerceAtLeast((int)n2, (int)1));
        }

        public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            Intrinsics.checkNotNullParameter((Object)a3, (String)"");
            float f3 = RangesKt.coerceAtMost((float)(a3.e() + f2), (float)a2.e());
            return new com.monmmo.client.z.l.a(a2.a(), f3, a2.c(), a2.e() - f3);
        }

        public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f2, boolean bl2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            Intrinsics.checkNotNullParameter((Object)a3, (String)"");
            return bl2 ? this.a(a2, a3, f2) : a2;
        }

        public final float a(com.monmmo.client.z.l.a a2, int n2, float f2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            return switch (n2) {
                case 2 -> a2.f() - f2;
                case 1 -> a2.a() + a2.c() / 2.0f;
                default -> a2.a() + f2;
            };
        }

        private final boolean a() {
            return an.a.a();
        }

        public final float a(com.monmmo.client.z.l.a a2, cy cy2) {
            Intrinsics.checkNotNullParameter((Object)a2, (String)"");
            Intrinsics.checkNotNullParameter((Object)cy2, (String)"");
            float f2 = RangesKt.coerceAtLeast((float)cy2.a("design.width", 760.0f), (float)1.0f);
            float f3 = RangesKt.coerceAtLeast((float)cy2.a("design.height", 400.0f), (float)1.0f);
            float f4 = RangesKt.coerceAtLeast((float)cy2.a("design.scaleMax", 1.45f), (float)1.0f);
            return RangesKt.coerceIn((float)Math.min(a2.c() / f2, a2.d() / f3), (float)0.05f, (float)f4);
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final class a_ {
            private final String a;
            private final float b;
            private final float c;
            private final boolean d;
            private final float e;

            public a_(String string, float f2, float f3, boolean bl2, float f4) {
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                this.a = string;
                this.b = f2;
                this.c = f3;
                this.d = bl2;
                this.e = f4;
            }

            public String toString() {
                return "NoticeKey(text=" + this.a + ", half=" + this.b + ", bandH=" + this.c + ", aboveGoBack=" + this.d + ", scale=" + this.e + ")";
            }

            public int hashCode() {
                int n2 = this.a.hashCode();
                n2 = n2 * 31 + Float.hashCode(this.b);
                n2 = n2 * 31 + Float.hashCode(this.c);
                n2 = n2 * 31 + Boolean.hashCode(this.d);
                n2 = n2 * 31 + Float.hashCode(this.e);
                return n2;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof a_)) {
                    return false;
                }
                a_ a2 = (a_)object;
                if (!Intrinsics.areEqual((Object)this.a, (Object)a2.a)) {
                    return false;
                }
                if (Float.compare(this.b, a2.b) != 0) {
                    return false;
                }
                if (Float.compare(this.c, a2.c) != 0) {
                    return false;
                }
                if (this.d != a2.d) {
                    return false;
                }
                return Float.compare(this.e, a2.e) == 0;
            }
        }
    }
}
