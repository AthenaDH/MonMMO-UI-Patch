/*
 * Decompiled with CFR 0.152.
 */
package com.monmmo.client.z.b;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.monmmo.client.z.b.DarkGlassArt;
import com.monmmo.client.z.b.DarkGlassBattle;
import com.monmmo.client.z.b.ar;
import com.monmmo.client.z.b.dc;
import com.monmmo.client.z.b.de;
import com.monmmo.client.z.b.df;
import com.monmmo.client.z.b.dk;
import com.monmmo.client.z.b.i;
import com.monmmo.client.z.b.t;
import com.monmmo.client.z.cd;
import java.util.ArrayList;
import java.util.Arrays;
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

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dd {
    public static final a a = new a(null);
    private final SpriteBatch b;
    private final Texture c;
    private final df d;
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
    private static df B;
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
    private static long dgMegaFrame;
    private static boolean dgMegaArmed;
    private static long dgMegaSince;
    private String dgSelfName;

    public dd(SpriteBatch spriteBatch, Texture texture, df df2, BitmapFont bitmapFont, float f, float f2) {
        Intrinsics.checkNotNullParameter(spriteBatch, "");
        Intrinsics.checkNotNullParameter(texture, "");
        Intrinsics.checkNotNullParameter(df2, "");
        Intrinsics.checkNotNullParameter(bitmapFont, "");
        this.b = spriteBatch;
        this.c = texture;
        this.d = df2;
        this.e = bitmapFont;
        this.f = f;
        this.g = f2;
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

    public final void a(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter(a2, "");
        this.h = a2;
        this.i = a.a(a2, this.d);
        this.k = f * 1000.0f;
    }

    private final BitmapFont d(String string) {
        BitmapFont bitmapFont = this.d.d(string);
        if (bitmapFont == null) {
            bitmapFont = this.e;
        }
        return bitmapFont;
    }

    private final String a(String string, String string2) {
        boolean bl;
        String string3;
        block3: {
            string3 = this.d.a(string, string2);
            List list = Arrays.asList(i.a.class.getEnumConstants());
            boolean bl2 = false;
            if (list instanceof Collection && ((Collection)list).isEmpty()) {
                bl = false;
            } else {
                for (Object t2 : list) {
                    i.a a2 = (i.a)((Object)t2);
                    boolean bl3 = false;
                    if (!StringsKt.equals(a2.name(), string3, true)) continue;
                    bl = true;
                    break block3;
                }
                bl = false;
            }
        }
        return bl || n.contains(string3) ? string3 : string2;
    }

    private final int a(String string, int n) {
        int n2;
        String string2 = this.d.a(string, "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        switch (((Object)StringsKt.trim((CharSequence)string2)).toString()) {
            case "bottomleft": 
            case "left": 
            case "topleft": {
                n2 = 0;
                break;
            }
            case "top": 
            case "bottom": 
            case "center": 
            case "centre": {
                n2 = 1;
                break;
            }
            case "topright": 
            case "right": 
            case "bottomright": {
                n2 = 2;
                break;
            }
            default: {
                n2 = n;
            }
        }
        return n2;
    }

    private final float e(String string) {
        BitmapFont bitmapFont = this.d(string);
        float f = this.d.e(string) * this.i;
        bitmapFont.getData().setScale(1.0f);
        float f2 = bitmapFont.getCapHeight() > 0.0f ? bitmapFont.getCapHeight() / 0.714f : 1.0f;
        return f2 > 0.0f ? f / f2 : this.i;
    }

    public final float a(String string, String string2, float f) {
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        BitmapFont bitmapFont = this.d(string2);
        bitmapFont.getData().setScale(this.b(string2, f));
        this.j.setText(bitmapFont, string);
        return this.j.width;
    }

    public static float a(dd dd2, String string, String string2, float f, int n, Object object) {
        if ((n & 2) != 0) {
            string2 = "title";
        }
        if ((n & 4) != 0) {
            f = 0.0f;
        }
        return dd2.a(string, string2, f);
    }

    private final float b(String string, float f) {
        float f2 = this.e(string);
        if (f <= 0.0f) {
            return f2;
        }
        float f3 = this.a(string);
        return f3 > 0.0f ? f2 * f / f3 : f2;
    }

    public final float a(String string) {
        Intrinsics.checkNotNullParameter(string, "");
        BitmapFont bitmapFont = this.d(string);
        bitmapFont.getData().setScale(this.e(string));
        return bitmapFont.getCapHeight();
    }

    public final float a(String string, float f) {
        Intrinsics.checkNotNullParameter(string, "");
        float f2 = this.a(string);
        float f3 = this.b(string);
        if (f2 <= 0.0f) {
            return f2;
        }
        float f4 = f2 + f3;
        return f4 <= f ? f2 : RangesKt.coerceAtLeast(f2 * f / f4, 1.0f);
    }

    public final float b(String string) {
        Intrinsics.checkNotNullParameter(string, "");
        BitmapFont bitmapFont = this.d(string);
        bitmapFont.getData().setScale(this.e(string));
        return -bitmapFont.getDescent();
    }

    public final float c(String string) {
        Intrinsics.checkNotNullParameter(string, "");
        BitmapFont bitmapFont = this.d(string);
        bitmapFont.getData().setScale(this.e(string));
        return bitmapFont.getLineHeight();
    }

    public final void a(String string, float f, float f2, String string2, Color color, float f3, int n, float f4, float f5, float f6, Color color2) {
        Color color3;
        boolean bl;
        float f7;
        float f8;
        BitmapFont bitmapFont;
        Color color4;
        Color color5;
        float f9;
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        if (f4 <= 0.0f) {
            return;
        }
        if (string.length() == 0) {
            return;
        }
        BitmapFont bitmapFont2 = this.d(string2);
        float f10 = this.b(string2, f5);
        bitmapFont2.getData().setScale(f10);
        Object object = string;
        if (this.a((String)object, string2, f5) > f3 + 0.5f) {
            while (((CharSequence)object).length() > 0 && this.a((String)object + "...", string2, f5) > f3 + 0.5f) {
                object = StringsKt.dropLast((String)object, 1);
            }
            object = (String)object + "...";
        }
        bitmapFont2.getData().setScale(f10);
        float f11 = this.a((String)object, string2, f5);
        switch (n) {
            case 2: {
                f9 = f - f11;
                break;
            }
            case 1: {
                f9 = f - f11 / 2.0f;
                break;
            }
            default: {
                f9 = f;
            }
        }
        float f12 = MathKt.roundToInt(f9);
        float f13 = MathKt.roundToInt(f2);
        float f14 = this.d.b("font." + string2 + ".shadow", 0.0f) * this.i;
        if (f14 > 0.0f) {
            color4 = color5 = L.set(this.d.b("font." + string2 + ".shadowColor", "000000"));
            bitmapFont = bitmapFont2;
            boolean bl2 = false;
            color4.a = this.d.b("font." + string2 + ".shadowAlpha", 0.8f) * f4;
            bitmapFont.setColor(color5);
            f8 = Math.max(1.0f, (float)MathKt.roundToInt(f14));
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12 + f8, f13 - f8);
        }
        f8 = (f6 >= 0.0f ? f6 : this.d.f(string2)) * this.i;
        if (f8 > 0.0f) {
            color5 = color2;
            if (color5 == null) {
                color5 = this.d.g(string2);
            }
            Color color6 = color4 = L.set(color5);
            bitmapFont = bitmapFont2;
            bl = false;
            color6.a *= f4;
            bitmapFont.setColor(color4);
            float f15 = Math.max(1.0f, (float)MathKt.roundToInt(f8));
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12 - f15, f13);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12 + f15, f13);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12, f13 - f15);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12, f13 + f15);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12 - f15, f13 - f15);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12 + f15, f13 - f15);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12 - f15, f13 + f15);
            bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12 + f15, f13 + f15);
        }
        if ((color3 = color) == null) {
            color3 = this.d.h(string2);
        }
        color5 = color4 = L.set(color3);
        bitmapFont = bitmapFont2;
        bl = false;
        color5.a *= f4;
        bitmapFont.setColor(color4);
        bitmapFont2.draw((Batch)this.b, (CharSequence)object, f12, f13);
        bitmapFont2.setColor(Color.WHITE);
    }

    public static void a(dd dd2, String string, float f, float f2, String string2, Color color, float f3, int n, float f4, float f5, float f6, Color color2, int n2, Object object) {
        if ((n2 & 8) != 0) {
            string2 = "title";
        }
        if ((n2 & 0x10) != 0) {
            color = null;
        }
        if ((n2 & 0x20) != 0) {
            f3 = Float.MAX_VALUE;
        }
        if ((n2 & 0x40) != 0) {
            n = 0;
        }
        if ((n2 & 0x80) != 0) {
            f4 = 1.0f;
        }
        if ((n2 & 0x100) != 0) {
            f5 = 0.0f;
        }
        if ((n2 & 0x200) != 0) {
            f6 = -1.0f;
        }
        if ((n2 & 0x400) != 0) {
            color2 = null;
        }
        dd2.a(string, f, f2, string2, color, f3, n, f4, f5, f6, color2);
    }

    public final void a(com.monmmo.client.z.l.a a2, Color color, float f) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(color, "");
        this.b.setColor(color.r, color.g, color.b, color.a * f);
        this.b.draw(this.c, (float)MathKt.roundToInt(a2.a()), (float)MathKt.roundToInt(a2.b()), (float)MathKt.roundToInt(a2.c()), (float)MathKt.roundToInt(a2.d()));
        this.b.setColor(Color.WHITE);
    }

    public static void a(dd dd2, com.monmmo.client.z.l.a a2, Color color, float f, int n, Object object) {
        if ((n & 4) != 0) {
            f = 1.0f;
        }
        dd2.a(a2, color, f);
    }

    public final void a(String string, com.monmmo.client.z.l.a a2, Color color, float f, boolean bl, Color color2) {
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(color, "");
        Texture texture = this.d.b(string);
        if (texture == null) {
            Color color3 = color2;
            if (color3 == null) {
                color3 = color;
            }
            this.a(a2, color3, f);
            return;
        }
        Color color4 = color2;
        if (color4 == null) {
            color4 = Color.WHITE;
        }
        Color color5 = color4;
        this.b.setColor(color5.r, color5.g, color5.b, f);
        this.b.draw(texture, a2.a(), a2.b(), a2.c(), a2.d(), 0, 0, texture.getWidth(), texture.getHeight(), bl, false);
        this.b.setColor(Color.WHITE);
    }

    public static void a(dd dd2, String string, com.monmmo.client.z.l.a a2, Color color, float f, boolean bl, Color color2, int n, Object object) {
        if ((n & 8) != 0) {
            f = 1.0f;
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        if ((n & 0x20) != 0) {
            color2 = null;
        }
        dd2.a(string, a2, color, f, bl, color2);
    }

    public final void a(com.monmmo.client.z.l.a a2, boolean bl, boolean bl2, float f) {
        Intrinsics.checkNotNullParameter(a2, "");
        String string = this.a(bl, bl2, f);
        NinePatch ninePatch = this.d.c(string);
        if (ninePatch == null) {
            Color color = bl2 ? o : p;
            Intrinsics.checkNotNull(color);
            dd.a(this, a2, color, 0.0f, 4, null);
            return;
        }
        ninePatch.scale(this.i, this.i);
        ninePatch.draw(this.b, a2.a(), a2.b(), a2.c(), a2.d());
        ninePatch.scale(1.0f / this.i, 1.0f / this.i);
    }

    public final String a(boolean bl, boolean bl2, float f) {
        if (!bl2) {
            return this.d.a("slab.disabled", "button-disabled");
        }
        if (!bl) {
            return this.d.a("slab.image", "button");
        }
        List list = a.a() ? CollectionsKt.emptyList() : this.d.i("slab.hover.frames");
        float f2 = RangesKt.coerceAtLeast(this.d.a("slab.hover.frameMs", 50.0f), 1.0f);
        if (!list.isEmpty() && f >= 0.0f && f < (float)list.size() * f2) {
            return (String)list.get(RangesKt.coerceIn((int)(f / f2), 0, list.size() - 1));
        }
        List list2 = this.d.i("slab.selected.frames");
        if (list2.isEmpty()) {
            return this.d.a("slab.image", "button");
        }
        float f3 = RangesKt.coerceAtLeast(this.d.a("slab.selected.frameMs", 400.0f), 1.0f);
        return (String)list2.get(RangesKt.coerceAtLeast((int)(this.k / f3), 0) % list2.size());
    }

    public final com.monmmo.client.z.l.a a(float f, float f2, float f3) {
        int n;
        Color color;
        float f4 = this.i;
        int n2 = Math.max(3, MathKt.roundToInt(this.d.a("cursor.width", 7.0f) * f4));
        int n3 = Math.max(5, MathKt.roundToInt(this.d.a("cursor.height", 11.0f) * f4));
        int n4 = 0;
        int n5 = n3 % 2 == 0 ? n3 + 1 : n3;
        int n6 = Math.max(0, MathKt.roundToInt(this.d.a("cursor.outlineWidth", 1.0f) * f4));
        float f5 = Math.max(f - this.d.a("cursor.gap", 4.0f) * f4, f3 + (float)n2);
        n4 = MathKt.roundToInt(f5 - (float)n2);
        int n7 = MathKt.roundToInt(f2 - (float)n5 / 2.0f);
        int n8 = n5 / 2;
        if (n6 > 0) {
            color = df.a(this.d, "cursor.outline", "1A1A1A", null, 4, null);
            for (n = 0; n < n5; ++n) {
                dd.a(this, new com.monmmo.client.z.l.a(n4 - n6, n7 + n - n6, dd.a(n8, n2, n) + 2 * n6, 1 + 2 * n6), color, 0.0f, 4, null);
            }
        }
        color = df.a(this.d, "cursor.ink", "E8382E", null, 4, null);
        for (n = 0; n < n5; ++n) {
            dd.a(this, new com.monmmo.client.z.l.a(n4, n7 + n, dd.a(n8, n2, n), 1.0f), color, 0.0f, 4, null);
        }
        return new com.monmmo.client.z.l.a(n4, n7, n2, n5);
    }

    public final void a(com.monmmo.client.z.l.a a2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Color color = F;
        Intrinsics.checkNotNullExpressionValue(color, "");
        this.a(a2, color, this.d.a("dimmer.alpha", 0.45f));
    }

    public final float a(float f) {
        return a.a() ? 1.0f : RangesKt.coerceIn(f / RangesKt.coerceAtLeast(this.d.a("slide.ms", 150.0f), 1.0f), 0.0f, 1.0f);
    }

    public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(a3, "");
        if (f >= 1.0f) {
            return a2;
        }
        float f2 = a2.a() - a3.a();
        float f3 = a3.f() - a2.f();
        float f4 = (a2.c() + 8.0f * this.i) * (1.0f - RangesKt.coerceIn(f, 0.0f, 1.0f));
        return new com.monmmo.client.z.l.a(a2.a() + (f2 <= f3 ? -f4 : f4), a2.b(), a2.c(), a2.d());
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, float f, float f2, Color color) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(color, "");
        Color color2 = q;
        Intrinsics.checkNotNullExpressionValue(color2, "");
        dd.a(this, string, a2, color2, 0.0f, false, null, 56, null);
        float f3 = f * this.i;
        float f4 = RangesKt.coerceAtLeast(a2.c() - 2.0f * f3, 0.0f);
        float f5 = f4 * RangesKt.coerceIn(f2, 0.0f, 1.0f);
        if (f5 > 0.0f) {
            dd.a(this, new com.monmmo.client.z.l.a(a2.a() + f3, a2.b() + f3 * 0.5f, f5, a2.d() - f3), color, 0.0f, 4, null);
        }
    }

    public final void b(com.monmmo.client.z.l.a a2, float f) {
        Intrinsics.checkNotNullParameter(a2, "");
        float f2 = Math.max(1.0f, (float)MathKt.roundToInt(this.d.a("bar.xp.pixel", 2.0f) * this.i));
        Color color = df.a(this.d, "bar.xp.outline", "212121", null, 4, null);
        Color color2 = df.a(this.d, "bar.xp.fill", "00BAF3", null, 4, null);
        Color color3 = df.a(this.d, "bar.xp.fillShade", "00799A", null, 4, null);
        float f3 = MathKt.roundToInt(a2.a() + 8.0f * f2);
        float f4 = MathKt.roundToInt(a2.b() + (a2.d() - 4.0f * f2) / 2.0f);
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(f3, f4, Math.max((float)MathKt.roundToInt(a2.f() - f3), 3.0f * f2), 4.0f * f2);
        dd.a(this, a3, color, 0.0f, 4, null);
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a() + f2, a3.b() + f2, a3.c() - 2.0f * f2, 2.0f * f2);
        this.a(a4, a4.c(), f2, df.a(this.d, "bar.xp.track", "F3F3F3", null, 4, null), df.a(this.d, "bar.xp.trackShade", "9A929A", null, 4, null));
        float f5 = (float)MathKt.roundToInt(a4.c() * RangesKt.coerceIn(f, 0.0f, 1.0f) / f2) * f2;
        if (f5 > 0.0f) {
            this.a(a4, f5, f2, color2, color3);
        }
        float f6 = f3 - 8.0f * f2;
        float f7 = a3.e() - f2;
        List list = J;
        boolean bl = false;
        int n = 0;
        for (Object t2 : list) {
            int n2;
            if ((n2 = n++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String string = (String)t2;
            int n3 = n2;
            boolean bl2 = false;
            float f8 = f7 + (float)(J.size() - 1 - n3) * f2;
            String string2 = string;
            boolean bl3 = false;
            int n4 = 0;
            for (int j = 0; j < string2.length(); ++j) {
                Color color4;
                char c = string2.charAt(j);
                int n5 = n4++;
                char c2 = c;
                int n6 = n5;
                boolean bl4 = false;
                switch (c2) {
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
                dd.a(this, new com.monmmo.client.z.l.a(f6 + (float)n6 * f2, f8, f2, f2), color4, 0.0f, 4, null);
            }
        }
    }

    private final void a(com.monmmo.client.z.l.a a2, float f, float f2, Color color, Color color2) {
        float f3 = 0.0f;
        int n = 0;
        while (f3 < f) {
            dd.a(this, new com.monmmo.client.z.l.a(a2.a() + f3, a2.b(), Math.min(f2, f - f3), a2.d()), n % 2 == 0 ? color2 : color, 0.0f, 4, null);
            f3 += f2;
            ++n;
        }
    }

    public final float a(com.monmmo.client.z.l.a a2, boolean bl) {
        Intrinsics.checkNotNullParameter(a2, "");
        return de.a.c(a2, this.i, this.d, de.a.a(this.i, this.d, bl)).e();
    }

    public final com.monmmo.client.z.l.a a(boolean bl, float f, String string, int n, float f2, int n2, int n3, String string2, Float f3, boolean bl2, int n4, Texture texture, List list, boolean bl3, int n5) {
        com.monmmo.client.z.l.a a2;
        com.monmmo.client.z.l.a a3;
        String string3;
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        Intrinsics.checkNotNullParameter(list, "");
        float f4 = this.i;
        boolean bl4 = bl && f3 == null;
        com.monmmo.client.z.l.a a4 = de.a.a(bl ? de.a.c(this.h, f4, this.d, bl4) : de.a.b(this.h, f4, this.d, bl3), n5, f4, this.d, bl);
        float f5 = (a4.c() + 10.0f * f4) * (1.0f - RangesKt.coerceIn(f, 0.0f, 1.0f));
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a4.a() + (bl ? f5 : -f5), a4.b(), a4.c(), a4.d());
        if (this.dg()) {
            return this.dgBox(a5, bl, string, n, f2, n2, n3, string2, f3, bl2, n4, texture, list, bl4, bl3);
        }
        String string4 = bl ? (bl4 ? this.d.a("box.selfSlim.image", "box-self-slim") : this.d.a("box.self.image", "box-self")) : this.d.a("box.enemy.image", "box-enemy");
        Color color = r;
        Intrinsics.checkNotNullExpressionValue(color, "");
        dd.a(this, string4, a5, color, 0.0f, false, null, 56, null);
        String string5 = this.a("box.name.font", "title");
        String string6 = this.a("box.numbers.font", "title");
        String string7 = " " + this.d.a("box.level.word", "Lv.") + " " + n;
        float f6 = de.a.a(f4, this.d, bl);
        com.monmmo.client.z.l.a a6 = de.a.b(a5, f4, this.d, f6);
        com.monmmo.client.z.l.a a7 = de.a.c(a5, f4, this.d, f6);
        float f7 = Math.min(this.d.a("box.name.cap", 13.0f) * f4, this.a(string5, a7.d()));
        com.monmmo.client.z.l.a a8 = de.a.a(a5, f4, this.d, f6, f7, this.b(string5) * f7 / RangesKt.coerceAtLeast(this.a(string5), 0.01f));
        float f8 = n3 > 0 ? RangesKt.coerceIn(f2 / (float)n3, 0.0f, 1.0f) : 0.0f;
        Color color2 = this.b(f8);
        switch (n4) {
            case -1: {
                string3 = "";
                break;
            }
            case 1: {
                string3 = "\u2640";
                break;
            }
            default: {
                string3 = "\u2642";
            }
        }
        String string8 = string3;
        de.a a9 = de.a.a(a7, this.a(string, string5, a8.d()), string8.length() == 0 ? 0.0f : this.a(string8, string5, a8.d()), this.a(string7, string5, a8.d()));
        dd.a(this, string, a9.a(), a8.e(), string5, null, a9.d(), 0, 0.0f, a8.d(), 0.0f, null, 1744, null);
        dd.a(this, string8, a9.b(), a8.e(), string5, this.a(n4), 0.0f, 0, 0.0f, a8.d(), 0.0f, df.a(this.d, "box.gender.border", "101418", null, 4, null), 736, null);
        dd.a(this, string7, a9.c(), a8.e(), string5, null, 0.0f, 0, 0.0f, a8.d(), 0.0f, null, 1776, null);
        String string9 = this.d.a("box.hpTag", "HP");
        com.monmmo.client.z.l.a a10 = de.a.k(a5, f4, this.d);
        float f9 = this.a("subtitle", a10.d());
        dd.a(this, string9, a6.a() + 1.0f * f4, a6.b() + (a6.d() + f9) / 2.0f + f9 * 0.12f, "subtitle", E, 0.0f, 0, 0.0f, f9, 0.0f, null, 1760, null);
        float f10 = this.a(string9, "subtitle", f9) + 3.0f * f4;
        this.a(new com.monmmo.client.z.l.a(a6.a() + f10, a6.b(), RangesKt.coerceAtLeast(a6.c() - f10, 1.0f), a6.d()), this.d.a("bar.hp.image", "rail-hp"), this.d.a("bar.hp.cap", 2.0f), f8, color2);
        if (bl && !bl4) {
            String string10 = n2 + this.d.a("box.numbers.separator", " / ") + n3;
            a3 = de.a.l(a5, f4, this.d);
            float f11 = Math.min(this.d.a("box.numbers.cap", 15.0f) * f4, this.a(string6, a3.d()));
            dd.a(this, string10, a3.a() + a3.c() / 2.0f, a3.b() + (a3.d() + f11) / 2.0f, string6, null, 0.0f, 1, 0.0f, f11, 0.0f, null, 1712, null);
            Float f12 = f3;
            this.b(de.a.m(a5, f4, this.d), f12 != null ? f12.floatValue() : 0.0f);
        }
        if (string2.length() > 0) {
            a3 = de.a.f(a5, f4, this.d, bl);
            this.c(a3, string2);
            a2 = a3;
        } else if (bl2 && !bl) {
            a3 = de.a.b(a5, f4);
            this.a(a3, texture);
            a2 = a3;
        } else {
            a2 = null;
        }
        this.a(a5, list, bl, de.a.a(a2, f4));
        return a5;
    }

    public static com.monmmo.client.z.l.a a(dd dd2, boolean bl, float f, String string, int n, float f2, int n2, int n3, String string2, Float f3, boolean bl2, int n4, Texture texture, List list, boolean bl3, int n5, int n6, Object object) {
        if ((n6 & 0x400) != 0) {
            n4 = -1;
        }
        if ((n6 & 0x800) != 0) {
            texture = null;
        }
        if ((n6 & 0x1000) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n6 & 0x2000) != 0) {
            bl3 = false;
        }
        if ((n6 & 0x4000) != 0) {
            n5 = 0;
        }
        return dd2.a(bl, f, string, n, f2, n2, n3, string2, f3, bl2, n4, texture, list, bl3, n5);
    }

    public final com.monmmo.client.z.l.a a(float f, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "");
        float f2 = this.i;
        com.monmmo.client.z.l.a a2 = de.a.c(this.h, f2, this.d, false);
        float f3 = (a2.c() + 10.0f * f2) * (1.0f - RangesKt.coerceIn(f, 0.0f, 1.0f));
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + f3, a2.b(), a2.c(), a2.d());
        String string = this.d.a("box.self.image", "box-self");
        Color color = r;
        Intrinsics.checkNotNullExpressionValue(color, "");
        dd.a(this, string, a3, color, 0.0f, false, null, 56, null);
        String string2 = (String)pair.component1();
        String string3 = (String)pair.component2();
        String string4 = this.a("box.name.font", "title");
        float f4 = de.a.a(f2, this.d, true);
        com.monmmo.client.z.l.a a4 = de.a.c(a3, f2, this.d, f4);
        float f5 = Math.min(this.d.a("box.name.cap", 13.0f) * f2, this.a(string4, a4.d()));
        com.monmmo.client.z.l.a a5 = de.a(de.a, a3, f2, this.d, f4, f5, 0.0f, 32, null);
        dd.a(this, string2, a4.a() + a4.c() / 2.0f, a5.e(), string4, null, a4.c(), 1, 0.0f, a5.d(), 0.0f, null, 1680, null);
        String string5 = this.a("box.numbers.font", "title");
        com.monmmo.client.z.l.a a6 = de.a.l(a3, f2, this.d);
        float f6 = Math.min(this.d.a("box.numbers.cap", 15.0f) * f2, this.a(string5, a6.d()));
        dd.a(this, string3, a6.a() + a6.c() / 2.0f, a6.b() + (a6.d() + f6) / 2.0f, string5, null, 0.0f, 1, 0.0f, f6, 0.0f, null, 1712, null);
        this.l = string2;
        this.m = string3;
        return a3;
    }

    private final void a(com.monmmo.client.z.l.a a2, List list, boolean bl, float f) {
        if (list.isEmpty()) {
            return;
        }
        int n = 0;
        for (Object e : list) {
            dc dc2 = (dc)e;
            float f2 = this.a(dc2);
            if (f2 <= 0.0f) continue;
            com.monmmo.client.z.l.a a3 = de.a.a(a2, n++, this.i, this.d, bl, f);
            String string = dc2.b() >= 0 ? this.d.a("chip.boost.image", "chip-green") : this.d.a("chip.drop.image", "chip-orangered");
            Color color = dc2.b() >= 0 ? M : N;
            dd.a(this, string, a3, color, f2, false, null, 48, null);
            String string2 = dc2.b() > 0 ? "+" : "";
            dd.a(this, dc2.a() + string2 + dc2.b(), a3.a() + a3.c() / 2.0f, a3.e() - 3.0f * this.i, this.a("chip.font", "subtitle"), null, a3.c(), 1, f2, 0.0f, 0.0f, null, 1808, null);
        }
    }

    public final float a(dc dc2) {
        Intrinsics.checkNotNullParameter(dc2, "");
        if (a.a()) {
            return dc2.b() == 0 ? 0.0f : 1.0f;
        }
        float f = this.d.a("chip.fadeInMs", 500.0f);
        float f2 = this.d.a("chip.holdMs", 200.0f) * (float)Math.max(1, dc2.c());
        float f3 = this.d.a("chip.fadeOutMs", 200.0f);
        float f4 = dc2.d();
        return RangesKt.coerceIn(f4 < 0.0f ? 0.0f : (f4 < f ? RangesKt.coerceIn(f4 / f, 0.0f, 1.0f) : (f4 < f + f2 ? 1.0f : (f4 < f + f2 + f3 ? 1.0f - (f4 - f - f2) / f3 : 0.0f))), 0.0f, 1.0f);
    }

    public final Color b(float f) {
        Color color;
        switch (com.monmmo.client.z.b.t.a.b(f)) {
            case 0: {
                color = df.a(this.d, "bar.hp.green", "46C83C", null, 4, null);
                break;
            }
            case 1: {
                color = df.a(this.d, "bar.hp.orange", "E8A020", null, 4, null);
                break;
            }
            default: {
                color = df.a(this.d, "bar.hp.red", "E03028", null, 4, null);
            }
        }
        return color;
    }

    private final void c(com.monmmo.client.z.l.a a2, String string) {
        float f = this.i;
        String string2 = this.d.a("chip.drop.image", "chip-orangered");
        Color color = s;
        Intrinsics.checkNotNullExpressionValue(color, "");
        dd.a(this, string2, a2, color, 0.0f, false, null, 56, null);
        dd.a(this, string, a2.a() + a2.c() / 2.0f, a2.e() - 1.0f * f, this.a("box.status.font", "subtitle"), null, 0.0f, 1, 0.0f, 0.0f, 0.0f, null, 1968, null);
    }

    private final void a(com.monmmo.client.z.l.a a2, Texture texture) {
        if (texture != null) {
            this.b.setColor(Color.WHITE);
            this.b.draw(texture, a2.a(), a2.b(), a2.c(), a2.d());
        } else {
            Color color = t;
            Intrinsics.checkNotNullExpressionValue(color, "");
            dd.a(this, a2, color, 0.0f, 4, null);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, List list, boolean bl, List list2) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(list, "");
        if (this.dg()) {
            return;
        }
        if (list2 != null) {
            float f = de.a.a(this.i);
            com.monmmo.client.z.l.a a3 = de.a.e(a2, f, this.d, bl);
            Iterator iterator2 = CollectionsKt.take(list, 6).iterator();
            int n = 0;
            while (iterator2.hasNext()) {
                int n2 = n++;
                int n3 = ((Number)iterator2.next()).intValue();
                Texture texture = (Texture)list2.get(RangesKt.coerceIn(n3, 0, CollectionsKt.getLastIndex(list2)));
                com.monmmo.client.z.l.a a4 = de.a.a(a3, n2, f);
                this.b.setColor(Color.WHITE);
                this.b.draw(texture, a4.a(), a4.b(), a4.c(), a4.d());
            }
            return;
        }
        com.monmmo.client.z.l.a a5 = de.a.d(a2, this.i, this.d, bl);
        Iterator iterator3 = CollectionsKt.take(list, 6).iterator();
        int n = 0;
        while (iterator3.hasNext()) {
            Color color;
            Color color2;
            int n4 = n++;
            int n5 = ((Number)iterator3.next()).intValue();
            com.monmmo.client.z.l.a a6 = de.a.c(a5, n4, this.i, this.d);
            com.monmmo.client.z.l.a a7 = new com.monmmo.client.z.l.a(a6.a() + this.i, a6.b() + this.i, a6.c() - 2.0f * this.i, a6.d() - 2.0f * this.i);
            if (n5 == 3) {
                color2 = x;
                Intrinsics.checkNotNullExpressionValue(color2, "");
                dd.a(this, a6, color2, 0.0f, 4, null);
                dd.a(this, a7, w, 0.0f, 4, null);
                continue;
            }
            color2 = u;
            Intrinsics.checkNotNullExpressionValue(color2, "");
            dd.a(this, a6, color2, 0.0f, 4, null);
            switch (n5) {
                case 0: {
                    color = df.a(this.d, "bar.hp.green", "46C83C", null, 4, null);
                    break;
                }
                case 1: {
                    color = df.a(this.d, "bar.hp.orange", "E8A020", null, 4, null);
                    break;
                }
                default: {
                    color = v;
                }
            }
            Color color3 = color;
            Intrinsics.checkNotNull(color3);
            dd.a(this, a7, color3, 0.0f, 4, null);
        }
    }

    public final void a(List list, boolean bl, List list2) {
        Intrinsics.checkNotNullParameter(list, "");
        this.a(de.a.b(this.h, this.i, this.d, bl), list, true, list2);
    }

    public final void a(List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "");
        this.a(de.a.c(this.h, this.i, this.d, false), list, false, list2);
    }

    public final com.monmmo.client.z.l.a a(List list, float f2, boolean bl, String string, boolean bl2) {
        Object object22;
        Object object3;
        Intrinsics.checkNotNullParameter(list, "");
        if (this.dg()) {
            return this.dgStrip(list, f2, bl, string, bl2);
        }
        float f3 = this.i;
        com.monmmo.client.z.l.a a2 = de.a.a(this.h, f3, this.d, f2);
        this.a(a2, df.a(this.d, "panel.fill", "000000", null, 4, null), this.d.a("panel.alpha", 0.5f));
        if (a2.d() < 8.0f * f3) {
            return a2;
        }
        com.monmmo.client.z.l.a a3 = de.a.a(a2, f3, this.d);
        float f4 = RangesKt.coerceAtLeast(a3.c() - 8.0f * f3, 1.0f);
        String string2 = this.a("message.font", "message");
        float f5 = this.c(string2);
        int n = RangesKt.coerceAtLeast((int)(a3.d() / f5), 1);
        ArrayList arrayList = new ArrayList();
        for (Object e2 : list) {
            object3 = (String)e2;
            object22 = cd.a.b((String)object3, f4, object -> Float.valueOf(dd.a(this, string2, (String)object)));
            CollectionsKt.addAll(arrayList, (Iterable)object22);
        }
        ArrayList arrayList2 = arrayList;
        if (!bl) {
            float f6 = a3.e();
            for (Object object22b : a.a(arrayList2, n)) {
                dd.a(this, (String)object22b, a3.a(), f6, string2, null, f4, 0, 0.0f, 0.0f, 0.0f, null, 2000, null);
                f6 -= f5;
            }
            return a2;
        }
        if (string == null || StringsKt.isBlank(string)) {
            return a2;
        }
        float f7 = RangesKt.coerceAtLeast(a3.c() * 0.42f, 1.0f);
        object3 = a.a(a3, de.a.c(a2, f3, this.d), 2.0f * f3, bl2);
        object22 = this.a(string, f7, ((com.monmmo.client.z.l.a)object3).d(), bl2);
        String string3 = (String)((Pair)object22).component1();
        List list2 = (List)((Pair)object22).component2();
        float f8 = this.c(string3);
        float f9 = ((com.monmmo.client.z.l.a)object3).e() - RangesKt.coerceAtLeast((((com.monmmo.client.z.l.a)object3).d() - (float)list2.size() * f8) / 2.0f, 0.0f);
        for (Object t2 : CollectionsKt.take(list2, RangesKt.coerceAtLeast((int)(((com.monmmo.client.z.l.a)object3).d() / f8), 1))) {
            dd.a(this, (String)t2, a3.f(), f9, string3, z, f7, 2, 0.0f, 0.0f, 0.0f, null, 1920, null);
            f9 -= f8;
        }
        return a2;
    }

    private final Pair a(String string, float f2, float f3, boolean bl) {
        String string2;
        a.a_ a_2 = new a.a_(string, f2, f3, bl, this.i);
        Pair pair = A;
        if (pair != null && Intrinsics.areEqual(pair.getFirst(), a_2) && B == this.d) {
            return (Pair)pair.getSecond();
        }
        int n = C;
        C = n + 1;
        String string3 = this.a("message.font", "message");
        List<String> list = bl ? java.util.Arrays.asList(string3, this.a("action.subtitle.font", "subtitle")) : java.util.Collections.singletonList(string3);
        Pair pair2 = TuplesKt.to(string3, CollectionsKt.emptyList());
        Iterator<String> iterator2 = list.iterator();
        while (iterator2.hasNext()) {
            final String fnt = iterator2.next();
            pair2 = TuplesKt.to(fnt, cd.a.b(string, f2, object -> Float.valueOf(dd.b(this, fnt, (String)object))));
            if ((float)((List)pair2.getSecond()).size() * this.c(fnt) <= f3) break;
        }
        A = TuplesKt.to(a_2, pair2);
        B = this.d;
        return pair2;
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, boolean bl, boolean bl2, float f2) {
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        if (this.dg() && this.d.a("action.subtitle.show", 1.0f) <= 0.0f) {
            this.dgCommand(a2, string, bl, bl2, f2);
            return;
        }
        float f5 = this.i;
        this.a(a2, bl, bl2, f2);
        Color color = bl2 ? null : y;
        float f6 = this.d.a("action.borderBottom", 16.0f) * f5;
        String string3 = this.a("action.title.font", "title");
        String string4 = this.a("action.subtitle.font", "subtitle");
        int n = this.a("action.title.align", 1);
        int n2 = this.a("action.subtitle.align", 1);
        float f7 = this.c(string3);
        float f8 = a.a(a2, n, 16.0f * f5);
        float f9 = a2.e() - (a2.d() - f6 - f7) / 2.0f;
        dd.a(this, string, f8, f9, string3, color, a2.c() - 16.0f * f5, n, 0.0f, 0.0f, 0.0f, null, 1920, null);
        if (bl && bl2) {
            float f10;
            f4 = Math.min(dd.a(this, string, string3, 0.0f, 4, null), a2.c() - 16.0f * f5);
            switch (n) {
                case 1: {
                    f10 = f8 - f4 / 2.0f;
                    break;
                }
                case 2: {
                    f10 = f8 - f4;
                    break;
                }
                default: {
                    f10 = f8;
                }
            }
            f3 = f10;
            this.a(f3, f9 - this.a(string3) / 2.0f, a2.a() + 4.0f * f5);
        }
        if (string2.length() > 0) {
            f4 = a.a(a2, n2, 10.0f * f5);
            f3 = a2.b() + f6 * 0.85f + this.c(string4) / 2.0f;
            Color color2 = color;
            if (color2 == null) {
                color2 = D;
            }
            dd.a(this, string2, f4, f3, string4, color2, a2.c() - 10.0f * f5, n2, 0.0f, 0.0f, 0.0f, null, 1920, null);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, boolean bl, boolean bl2, Color color, float f2, dk.a a3, String string3, Color color2) {
        float f3;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        float f4 = this.i;
        this.a(a2, bl, bl2, f2);
        if (a3 != null) {
            this.a(a2, a3);
        }
        float f5 = this.d.a("move.borderLeft", 10.0f) * f4;
        float f6 = this.d.a("move.borderRight", 10.0f) * f4;
        float f7 = this.d.a("move.borderTop", 8.0f) * f4;
        String string4 = this.a("move.name.font", "title");
        String string5 = this.a("move.pp.font", "subtitle");
        int n = this.a("move.name.align", 0);
        int n2 = this.a("move.pp.align", 2);
        com.monmmo.client.z.l.a a4 = de.a.i(a2, f4, this.d);
        float f8 = string3 == null ? a2.c() - f5 - f6 : a4.a() - 4.0f * f4 - a2.a() - f5;
        float f9 = n == 0 ? a2.a() + f5 : a.a(a2, n, f5);
        float f10 = a2.e() - f7;
        Color color3 = color;
        if (color3 == null) {
            color3 = bl2 ? null : y;
        }
        dd.a(this, string, f9, f10, string4, color3, RangesKt.coerceAtLeast(f8, 8.0f * f4), n, 0.0f, 0.0f, 0.0f, null, 1920, null);
        if (bl && bl2) {
            float f11;
            float f12 = Math.min(dd.a(this, string, string4, 0.0f, 4, null), RangesKt.coerceAtLeast(f8, 8.0f * f4));
            switch (n) {
                case 1: {
                    f11 = f9 - f12 / 2.0f;
                    break;
                }
                case 2: {
                    f11 = f9 - f12;
                    break;
                }
                default: {
                    f11 = f9;
                }
            }
            f3 = f11;
            this.a(f3, a2.e() - f7 - this.a(string4) / 2.0f, a2.a() + 4.0f * f4);
        }
        if (string3 != null) {
            this.a(a4, string3);
        }
        com.monmmo.client.z.l.a a5 = de.a.j(a2, f4, this.d);
        f3 = this.a(string5);
        float f13 = n2 == 2 ? a2.f() - f6 : a.a(a2, n2, f6);
        float f14 = a5.b() + (a5.d() + f3) / 2.0f + f3 * 0.1f;
        Color color4 = color2;
        if (color4 == null && (color4 = color) == null) {
            color4 = D;
        }
        dd.a(this, string2, f13, f14, string5, color4, 0.0f, n2, 0.0f, 0.0f, 0.0f, null, 1952, null);
    }

    public static void a(dd dd2, com.monmmo.client.z.l.a a2, String string, String string2, boolean bl, boolean bl2, Color color, float f2, dk.a a3, String string3, Color color2, int n, Object object) {
        if ((n & 0x20) != 0) {
            color = null;
        }
        if ((n & 0x40) != 0) {
            f2 = -1.0f;
        }
        if ((n & 0x80) != 0) {
            a3 = null;
        }
        if ((n & 0x100) != 0) {
            string3 = null;
        }
        if ((n & 0x200) != 0) {
            color2 = null;
        }
        dd2.a(a2, string, string2, bl, bl2, color, f2, a3, string3, color2);
    }

    public final void a(com.monmmo.client.z.l.a a2, String string) {
        Object object;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        String string2 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string2, "");
        String string3 = "type." + ((Object)StringsKt.trim((CharSequence)string2)).toString();
        if (this.dg() && (object = DarkGlassArt.typeBadge(string)) != null) {
            float f2 = a2.d();
            float f3 = f2 * (float)((Texture)object).getWidth() / (float)((Texture)object).getHeight();
            this.b.setColor(Color.WHITE);
            this.b.draw((Texture)object, (float)MathKt.roundToInt(a2.f() - f3), (float)MathKt.roundToInt(a2.b()), (float)MathKt.roundToInt(f3), (float)MathKt.roundToInt(f2));
            return;
        }
        object = this.d.a(string3) ? df.a(this.d, string3, "76787E", null, 4, null) : df.a(this.d, "type.unknown", "76787E", null, 4, null);
        String string4 = this.d.a("move.typePill.image", "type-pill");
        Color color = H;
        Intrinsics.checkNotNullExpressionValue(color, "");
        dd.a(this, string4, a2, color, 0.0f, false, (Color)object, 24, null);
        String string5 = this.a("move.typePill.font", "subtitle");
        float f4 = Math.min(this.d.a("move.typePill.cap", 8.0f) * this.i, this.a(string5, a2.d()));
        String string6 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string6, "");
        dd.a(this, string6, a2.a() + a2.c() / 2.0f, a2.b() + (a2.d() + f4) / 2.0f + f4 * 0.1f, string5, null, a2.c() - 4.0f * this.i, 1, 0.0f, f4, 0.0f, null, 1680, null);
    }

    public final void a(com.monmmo.client.z.l.a a2, dk.a a3) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter((Object)a3, "");
        com.monmmo.client.z.l.a a4 = de.a.j(a2, this.i, this.d);
        String string = this.d.a("eff.image", "eff-plate");
        Color color = G;
        Intrinsics.checkNotNullExpressionValue(color, "");
        dd.a(this, string, a4, color, 0.0f, false, null, 56, null);
        String string2 = this.a("eff.font", "subtitle");
        float f2 = Math.min(this.d.a("eff.cap", 9.0f) * this.i, this.a(string2, a4.d()));
        if (this.dg()) {
            dd.a(this, this.d.a(dk.a.a(a3), "?"), a4.a(), a4.b() + (a4.d() + f2) / 2.0f + f2 * 0.1f, string2, this.a(a3), a4.c(), 0, 0.0f, f2, 0.0f, null, 1664, null);
            return;
        }
        dd.a(this, this.d.a(dk.a.a(a3), "?"), a4.a() + a4.c() / 2.0f, a4.b() + (a4.d() + f2) / 2.0f + f2 * 0.1f, string2, this.a(a3), a4.c() - 4.0f * this.i, 1, 0.0f, f2, 0.0f, null, 1664, null);
    }

    public final Color a(dk.a a2) {
        Intrinsics.checkNotNullParameter((Object)a2, "");
        return df.a(this.d, dk.a.b(a2), "FFFFFF", null, 4, null);
    }

    public final Color a(int n) {
        return n == 1 ? df.a(this.d, "box.gender.female", "F0386E", null, 4, null) : df.a(this.d, "box.gender.male", "4898FF", null, 4, null);
    }

    public final void c(com.monmmo.client.z.l.a a2, float f2) {
        float f3;
        Intrinsics.checkNotNullParameter(a2, "");
        float f4 = this.i;
        this.a(a2, f2 >= 0.0f, true, f2);
        if (this.dg()) {
            String string = this.a("back.font", "title");
            float f5 = Math.min(this.d.a("back.cap", 11.0f) * f4, this.a(string, a2.d()));
            this.dgText(this.d.a("back.label", "Back"), a2.a() + a2.c() / 2.0f, a2.b() + (a2.d() + f5) / 2.0f, string, Color.WHITE, 0.0f, 1, f5);
            return;
        }
        com.monmmo.client.z.l.a a3 = de.a.h(a2, f4, this.d);
        String string = this.d.a("back.glyph.image", "back-glyph");
        Color color = I;
        Intrinsics.checkNotNullExpressionValue(color, "");
        dd.a(this, string, a3, color, 0.0f, false, null, 56, null);
        String string2 = this.a("back.glyph.font", "subtitle");
        float f6 = Math.min(this.d.a("back.glyph.cap", 8.0f) * f4, this.a(string2, a3.d()));
        dd.a(this, this.d.a("back.glyph.key", "B"), a3.a() + a3.c() / 2.0f, a3.b() + (a3.d() + f6) / 2.0f + f6 * 0.1f, string2, df.a(this.d, "back.glyph.ink", "1A1A1A", null, 4, null), 0.0f, 1, 0.0f, f6, 0.0f, null, 1184, null);
        String string3 = this.a("back.font", "title");
        float f7 = Math.min(this.d.a("back.cap", 11.0f) * f4, this.a(string3, a2.d()));
        String string4 = this.d.a("back.label", "GO BACK");
        float f8 = a2.b() + (a2.d() + f7) / 2.0f + f7 * 0.1f;
        if (f2 >= 0.0f) {
            com.monmmo.client.z.l.a a4 = this.a(Float.NEGATIVE_INFINITY, f8 - f7 / 2.0f, a3.f() + 3.0f * f4);
            f3 = a4.f() + this.d.a("cursor.gap", 4.0f) * f4;
        } else {
            f3 = a3.f() + this.d.a("back.glyph.gap", 6.0f) * f4;
        }
        float f9 = f3;
        float f10 = f2 >= 0.0f ? (f9 + a2.f() - 2.0f * f4) / 2.0f : (f9 + a2.f()) / 2.0f;
        dd.a(this, string4, f10, f8, string3, null, a2.f() - f9 - 2.0f * f4, 1, 0.0f, f7, 0.0f, null, 1680, null);
    }

    private final void a(String string, float f2, float f3, String string2, float f4, float f5) {
        this.a(f2 - this.a(string, string2, f4) / 2.0f, f3 - f4 / 2.0f, f5);
    }

    public final void a(com.monmmo.client.z.l.a a2, float f2, String string) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        float f3 = this.i;
        this.a(a2, true, true, f2);
        String string2 = this.a("mega.font", "title");
        float f4 = Math.min(this.d.a("mega.cap", 11.0f) * f3, this.a(string2, a2.d()));
        String string3 = string + this.d.a("call.label", "CALL");
        float f5 = a2.b() + (a2.d() + f4) / 2.0f + f4 * 0.1f;
        dd.a(this, string3, a2.a() + a2.c() / 2.0f, f5, string2, null, a2.c() - 6.0f * f3, 1, 0.0f, f4, 0.0f, null, 1680, null);
        if (f2 >= 0.0f) {
            this.a(string3, a2.a() + a2.c() / 2.0f, f5, string2, f4, a2.a() + 4.0f * f3);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, boolean bl, boolean bl2, float f2, String string) {
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        if (this.dg() && this.dgMega(a2, bl, bl2, string)) {
            return;
        }
        float f3 = this.i;
        this.a(a2, bl2, bl, f2);
        String string2 = this.a("mega.font", "title");
        float f4 = Math.min(this.d.a("mega.cap", 11.0f) * f3, this.a(string2, a2.d()));
        String string3 = string + (bl2 ? this.d.a("mega.label.armed", "MEGA ON") : this.d.a("mega.label", "MEGA"));
        float f5 = a2.b() + (a2.d() + f4) / 2.0f + f4 * 0.1f;
        dd.a(this, string3, a2.a() + a2.c() / 2.0f, f5, string2, bl ? null : y, a2.c() - 6.0f * f3, 1, 0.0f, f4, 0.0f, null, 1664, null);
        if (f2 >= 0.0f) {
            this.a(string3, a2.a() + a2.c() / 2.0f, f5, string2, f4, a2.a() + 4.0f * f3);
        }
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, String string3, Integer n, Integer n2, Integer n3, String string4, String string5) {
        boolean bl;
        String string6;
        Object t2;
        Iterator iterator2;
        boolean bl2;
        Object object;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        if (((CharSequence)string).length() == 0) {
            return;
        }
        if (string.length() > 0 && this.dg() && this.d.a("tooltip.docked", 0.0f) > 0.0f) {
            this.dgInfo(string, string2, string3, n, n2, n3, string4);
            return;
        }
        float f2 = this.i;
        float f3 = this.d.a("moveInfo.padX", 6.0f) * f2;
        float f4 = this.d.a("moveInfo.padY", 4.0f) * f2;
        float f5 = this.d.a("moveInfo.rowGap", 3.0f) * f2;
        float f6 = this.d.a("moveInfo.headHeight", 16.0f) * f2;
        float f7 = this.d.a("moveInfo.rowHeight", 13.0f) * f2;
        if (a2.d() < 2.0f * f4 + f6) {
            return;
        }
        String string7 = this.a("moveInfo.font", "subtitle");
        float f8 = this.d.a("moveInfo.name.cap", 10.0f) * f2;
        float f9 = this.d.a("moveInfo.row.cap", 8.0f) * f2;
        float f10 = RangesKt.coerceAtLeast(a2.c() - 2.0f * f3, 1.0f);
        this.a(a2, df.a(this.d, "moveInfo.fill", "000000", null, 4, null), this.d.a("moveInfo.alpha", 0.35f));
        com.monmmo.client.z.l.a a3 = de.a.f(a2, f2, this.d);
        com.monmmo.client.z.l.a a4 = de.a.g(a2, f2, this.d);
        float f11 = string3 != null ? a4.a() - f3 - (a2.a() + f3) : (string2 != null ? a3.a() - f3 - (a2.a() + f3) : f10);
        dd.a(this, string, a2.a() + f3, a3.b() + (a3.d() + f8) / 2.0f + f8 * 0.1f, string7, null, RangesKt.coerceAtLeast(f11, 8.0f * f2), 0, 0.0f, f8, 0.0f, null, 1744, null);
        if (string3 != null) {
            this.b(a4, string3);
        }
        if (string2 != null) {
            this.a(a3, string2);
        }
        ArrayList<Pair<String, Object>> arrayList = new ArrayList<Pair<String, Object>>(6);
        if (string3 != null) {
            arrayList.add(TuplesKt.to(this.a(n, n2, n3), null));
        }
        if (!((object = (CharSequence)string5) == null || StringsKt.isBlank((CharSequence)object))) {
            object = this.a(string5, string7, f9, f10);
            bl2 = false;
            iterator2 = ((List)object).iterator();
            while (iterator2.hasNext()) {
                t2 = iterator2.next();
                string6 = (String)t2;
                bl = false;
                arrayList.add(TuplesKt.to(string6, z));
            }
        }
        if (!((object = (CharSequence)string4) == null || StringsKt.isBlank((CharSequence)object))) {
            object = this.a(string4, string7, f9, f10);
            bl2 = false;
            iterator2 = ((List)object).iterator();
            while (iterator2.hasNext()) {
                t2 = iterator2.next();
                string6 = (String)t2;
                bl = false;
                arrayList.add(TuplesKt.to(string6, null));
            }
        }
        int n4 = RangesKt.coerceAtLeast((int)((a2.d() - 2.0f * f4 - f6 - f5) / f7 + 0.01f), 0);
        float f12 = a2.e() - f4 - f6 - f5;
        iterator2 = ((Iterable)CollectionsKt.take((Iterable)arrayList, n4)).iterator();
        int n5 = 0;
        while (iterator2.hasNext()) {
            String string8;
            int n6 = n5++;
            Pair pair = (Pair)iterator2.next();
            if (n6 == n4 - 1 && arrayList.size() > n4) {
                Iterable iterable = CollectionsKt.drop((Iterable)arrayList, n6);
                boolean bl3 = false;
                Iterable iterable2 = iterable;
                Collection collection = new ArrayList();
                boolean bl4 = false;
                for (Object t3 : iterable2) {
                    Pair pair2 = (Pair)t3;
                    boolean bl5 = false;
                    if (!Intrinsics.areEqual(pair2.getSecond(), pair.getSecond())) continue;
                    collection.add(t3);
                }
                string8 = CollectionsKt.joinToString$default((List)collection, " ", null, null, 0, null, p -> (CharSequence)((Pair)p).getFirst(), 30, null);
            } else {
                string8 = (String)pair.getFirst();
            }
            String string9 = string8;
            dd.a(this, string9, a2.a() + f3, f12 - f7 + (f7 + f9) / 2.0f + f9 * 0.1f, string7, (Color)pair.getSecond(), f10, 0, 0.0f, f9, 0.0f, null, 1728, null);
            f12 -= f7;
        }
    }

    private final String a(Integer n) {
        return n == null ? "--" : (n == 0 ? this.d.a("move.priority.normal", "Normal") : (n > 0 ? "+" + n : String.valueOf(n)));
    }

    public final void b(com.monmmo.client.z.l.a a2, String string) {
        String string2;
        Intrinsics.checkNotNullParameter(a2, "");
        Intrinsics.checkNotNullParameter(string, "");
        String string3 = string.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(string3, "");
        String string4 = string2 = ((Object)StringsKt.trim((CharSequence)string3)).toString();
        String string5 = Intrinsics.areEqual(string4, "physical") ? "C4762F" : (Intrinsics.areEqual(string4, "special") ? "4E6FB5" : "76787E");
        Color color = df.a(this.d, "tooltip.category." + string2, string5, null, 4, null);
        String string6 = this.d.a("move.typePill.image", "type-pill");
        Color color2 = H;
        Intrinsics.checkNotNullExpressionValue(color2, "");
        dd.a(this, string6, a2, color2, 0.0f, false, color, 24, null);
        String string7 = this.a("move.typePill.font", "subtitle");
        float f2 = Math.min(this.d.a("move.typePill.cap", 8.0f) * this.i, this.a(string7, a2.d()));
        dd.a(this, string2, a2.a() + a2.c() / 2.0f, a2.b() + (a2.d() + f2) / 2.0f + f2 * 0.1f, string7, null, a2.c() - 4.0f * this.i, 1, 0.0f, f2, 0.0f, null, 1680, null);
    }

    public final List a(String string, String string2, float f2, float f3) {
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        ArrayList<String> arrayList = new ArrayList<String>();
        StringBuilder stringBuilder = new StringBuilder();
        char[] cArray = new char[]{' '};
        for (Object o3 : StringsKt.split$default((CharSequence)((Object)StringsKt.trim((CharSequence)string)).toString(), cArray, false, 0, 6, null)) {
            String string3 = (String)o3;
            String string4;
            if (string3.length() == 0) continue;
            String string5 = string4 = stringBuilder.length() == 0 ? string3 : stringBuilder.toString() + " " + string3;
            if (stringBuilder.length() == 0 || this.a(string4, string2, f2) <= f3) {
                stringBuilder.setLength(0);
                stringBuilder.append(string4);
                continue;
            }
            arrayList.add(stringBuilder.toString());
            stringBuilder.setLength(0);
            stringBuilder.append(string3);
        }
        if (stringBuilder.length() > 0) {
            arrayList.add(stringBuilder.toString());
        }
        return arrayList;
    }



    public final void a(boolean bl, String string, String string2, float f2, boolean bl2, int n) {
        float f3;
        float f4;
        float f5;
        float f6;
        Color color;
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        float f7 = this.c(f2);
        if (f7 <= 0.0f || string2.length() == 0) {
            return;
        }
        float f8 = this.i;
        com.monmmo.client.z.l.a a2 = de.a.a(this.h, f8, this.d, bl, bl2, n);
        float f9 = this.d(f2) * this.d.a("popup.slide", 24.0f) * f8;
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + (bl ? f9 : -f9), a2.b(), a2.c(), a2.d());
        boolean bl3 = StringsKt.equals(string2, "Reverse Mode", true);
        Color color2 = color = bl3 ? df.a(this.d, "popup.fill.frenzy", "2A0717", null, 4, null) : df.a(this.d, "popup.fill", "0E1726", null, 4, null);
        Color color3 = bl3 ? df.a(this.d, "popup.accent.frenzy", "FF3B5C", null, 4, null) : (bl ? df.a(this.d, "popup.accent.player", "5AB0FF", null, 4, null) : df.a(this.d, "popup.accent.foe", "FF6B5A", null, 4, null));
        float f10 = this.d.a("popup.alpha", 0.84f);
        float f11 = RangesKt.coerceIn(this.d.a("popup.solid", 0.55f), 0.0f, 0.99f);
        float f12 = a3.c() / 96.0f;
        float f13 = Math.max(1.0f, f8);
        for (int j = 0; j < 96; ++j) {
            f6 = ((float)j + 0.5f) / 96.0f;
            f5 = f6 <= f11 ? 1.0f : 1.0f - (f6 - f11) / (1.0f - f11);
            float f14 = bl ? a3.f() - (float)(j + 1) * f12 : a3.a() + (float)j * f12;
            f4 = MathKt.roundToInt(f14);
            f3 = MathKt.roundToInt(f14 + f12);
            if (f3 <= f4) continue;
            this.a(new com.monmmo.client.z.l.a(f4, a3.b(), f3 - f4, a3.d()), color, f7 * f10 * f5);
            this.a(new com.monmmo.client.z.l.a(f4, a3.e() - f13, f3 - f4, f13), color3, f7 * 0.7f * f5);
            this.a(new com.monmmo.client.z.l.a(f4, a3.b(), f3 - f4, f13), color3, f7 * 0.7f * f5);
        }
        this.a(new com.monmmo.client.z.l.a(bl ? a3.f() - 4.0f * f8 : a3.a(), a3.b(), 4.0f * f8, a3.d()), color3, f7);
        float f15 = this.e(f2);
        if (f15 > 0.0f) {
            Color color4 = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(color4, "");
            this.a(a3, color4, f15 * f7 * 0.6f);
        }
        f6 = 14.0f * f8;
        f5 = a3.c() * RangesKt.coerceAtMost(f11 + 0.3f, 1.0f) - f6;
        int n2 = bl ? 2 : 0;
        f4 = bl ? a3.f() - f6 : a3.a() + f6;
        f3 = a3.e() - 4.0f * f8;
        if (string.length() > 0) {
            dd.a(this, string + "'s", f4, f3, "subtitle", K, f5, n2, f7, 0.0f, 0.0f, null, 1792, null);
            f3 -= this.c("subtitle") + 1.0f * f8;
        } else {
            f3 -= (a3.d() - this.c("titleLarge")) / 2.0f - 4.0f * f8;
        }
        dd.a(this, string2, f4, f3, "titleLarge", null, f5, n2, f7, 0.0f, 0.0f, null, 1808, null);
    }

    public final float c(float f2) {
        if (f2 < 0.0f) {
            return 0.0f;
        }
        if (a.a()) {
            return f2 < this.c() ? 1.0f : 0.0f;
        }
        float f3 = this.d();
        float f4 = this.d.a("popup.holdMs", 2400.0f);
        float f5 = this.e();
        return RangesKt.coerceIn(f2 < f3 ? f2 / f3 : (f2 < f3 + f4 ? 1.0f : (f2 < f3 + f4 + f5 ? 1.0f - (f2 - f3 - f4) / f5 : 0.0f)), 0.0f, 1.0f);
    }

    public final float c() {
        return this.d() + this.d.a("popup.holdMs", 2400.0f) + this.e();
    }

    public final float d(float f2) {
        float f3;
        if (a.a() || f2 < 0.0f) {
            return 0.0f;
        }
        float f4 = this.d();
        float f5 = this.d.a("popup.holdMs", 2400.0f);
        if (f2 < f4) {
            float f6 = 1.0f - f2 / f4;
            boolean bl = false;
            f3 = f6 * f6;
        } else if (f2 < f4 + f5) {
            f3 = 0.0f;
        } else {
            float f7 = RangesKt.coerceIn((f2 - f4 - f5) / this.e(), 0.0f, 1.0f);
            boolean bl = false;
            f3 = f7 * f7;
        }
        return f3;
    }

    public final float e(float f2) {
        if (a.a() || f2 < 0.0f) {
            return 0.0f;
        }
        return RangesKt.coerceIn(1.0f - f2 / this.d(), 0.0f, 1.0f);
    }

    private final float d() {
        return RangesKt.coerceAtLeast(this.d.a("popup.inMs", 180.0f), 1.0f);
    }

    private final float e() {
        return RangesKt.coerceAtLeast(this.d.a("popup.outMs", 500.0f), 1.0f);
    }

    public final String a(Integer n, Integer n2, Integer n3) {
        String string = this.d.a("move.power.word", "Power:");
        Object object = n;
        if (object == null || (object = String.valueOf((Integer)object)) == null) {
            object = "--";
        }
        String string2 = this.d.a("move.accuracy.word", "Accuracy:");
        Object object2 = n2;
        if (object2 == null || (object2 = String.valueOf((Integer)object2)) == null) {
            object2 = "--";
        }
        return string + " " + (String)object + "   " + string2 + " " + (String)object2 + "   " + this.d.a("move.priority.word", "Priority:") + " " + this.a(n3);
    }

    public final void a(String string, List list, float f2) {
        float f3;
        boolean bl;
        boolean bl2;
        Intrinsics.checkNotNullParameter(list, "");
        if (list.isEmpty()) {
            return;
        }
        float f4 = this.i;
        String string2 = this.a("action.subtitle.font", "subtitle");
        float f5 = this.c(string2) + 3.0f * f4;
        float f6 = 10.0f * f4;
        float f7 = 8.0f * f4;
        Iterator iterator2 = ((Iterable)list).iterator();
        if (!iterator2.hasNext()) {
            throw new NoSuchElementException();
        }
        Pair pair = (Pair)iterator2.next();
        boolean bl3 = false;
        float f8 = dd.a(this, (String)pair.getFirst(), string2, 0.0f, 4, null);
        while (iterator2.hasNext()) {
            Pair pair2 = (Pair)iterator2.next();
            bl2 = false;
            float f9 = dd.a(this, (String)pair2.getFirst(), string2, 0.0f, 4, null);
            f8 = Math.max(f8, f9);
        }
        float f10 = f8;
        Iterator iterator3 = ((Iterable)list).iterator();
        if (!iterator3.hasNext()) {
            throw new NoSuchElementException();
        }
        Pair pair3 = (Pair)iterator3.next();
        bl2 = false;
        float f11 = dd.a(this, (String)pair3.getSecond(), string2, 0.0f, 4, null);
        while (iterator3.hasNext()) {
            Pair pair4 = (Pair)iterator3.next();
            bl = false;
            float f12 = dd.a(this, (String)pair4.getSecond(), string2, 0.0f, 4, null);
            f11 = Math.max(f11, f12);
        }
        float f13 = f11;
        String string3 = string;
        if (string3 != null) {
            String string4 = string3;
            bl = false;
            f3 = dd.a(this, string4, string2, 0.0f, 4, null);
        } else {
            f3 = 0.0f;
        }
        float f14 = f3;
        float f15 = Math.max(f14, f10 + 18.0f * f4 + f13) + 2.0f * f6;
        int n = list.size() + (string != null ? 1 : 0);
        float f16 = (float)n * f5 + 2.0f * f7;
        com.monmmo.client.z.l.a a2 = de.a(de.a, this.h, f4, this.d, 0.0f, 8, null);
        com.monmmo.client.z.l.a a3 = de.a.a(this.h, f4, this.d, a2.e(), f2, de.a.c(this.h, f4, this.d, false).a(), f15, f16);
        Color color = df.a(this.d, "levelStats.border", "445062", null, 4, null);
        float f17 = Math.max(1.0f, f4);
        dd.a(this, new com.monmmo.client.z.l.a(a3.a() - f17, a3.b() - f17, a3.c() + 2.0f * f17, a3.d() + 2.0f * f17), color, 0.0f, 4, null);
        this.a(a3, df.a(this.d, "panel.fill", "000000", null, 4, null), 0.88f);
        float f18 = a3.e() - f7;
        if (string != null) {
            dd.a(this, string, a3.a() + f6, f18, string2, Color.WHITE, a3.c() - 2.0f * f6, 0, 0.0f, 0.0f, 0.0f, null, 1984, null);
            f18 -= f5;
        }
        for (Object o5 : list) {
            Pair pair5 = (Pair)o5;
            String string5 = (String)pair5.component1();
            String string6 = (String)pair5.component2();
            dd.a(this, string5, a3.a() + f6, f18, string2, Color.WHITE, 0.0f, 0, 0.0f, 0.0f, 0.0f, null, 2016, null);
            dd.a(this, string6, a3.f() - f6, f18, string2, Color.WHITE, 0.0f, 2, 0.0f, 0.0f, 0.0f, null, 1952, null);
            f18 -= f5;
        }
    }

    public final void a(String string, String string2, Texture texture, Texture texture2) {
        Texture texture3;
        boolean bl;
        Object object;
        Intrinsics.checkNotNullParameter(string, "");
        Intrinsics.checkNotNullParameter(string2, "");
        float f2 = this.i;
        com.monmmo.client.z.l.a a2 = de.a.o(this.h, f2, this.d);
        this.a(a2, df.a(this.d, "header.fill", "949494", null, 4, null), this.d.a("header.alpha", 0.58f));
        String string3 = this.a("header.font", "title");
        dd.a(this, this.d.a("header.vs", "VS"), a2.a() + a2.c() / 2.0f, a2.e() - 12.0f * f2, this.a("header.vs.font", "titleLarge"), null, 0.0f, 1, 0.0f, 0.0f, 0.0f, null, 1968, null);
        com.monmmo.client.z.l.a a3 = de.a.g(a2, f2, this.d, false);
        com.monmmo.client.z.l.a a4 = de.a.g(a2, f2, this.d, true);
        Texture texture4 = texture2;
        if (texture4 != null) {
            object = texture4;
            bl = false;
            this.b.setColor(Color.WHITE);
            this.b.draw((Texture)object, a3.a(), a3.b(), a3.c(), a3.d());
        }
        if ((texture3 = texture) != null) {
            object = texture3;
            bl = false;
            this.b.setColor(Color.WHITE);
            this.b.draw((Texture)object, a4.a(), a4.b(), a4.c(), a4.d());
        }
        com.monmmo.client.z.l.a a5 = de.a.b(a2, f2, this.d, false, texture2 != null);
        object = de.a.b(a2, f2, this.d, true, texture != null);
        dd.a(this, string2, a5.a(), a2.e() - 12.0f * f2, string3, null, a5.c(), 0, 0.0f, 0.0f, 0.0f, null, 2000, null);
        dd.a(this, string, ((com.monmmo.client.z.l.a)object).f(), a2.e() - 12.0f * f2, string3, null, ((com.monmmo.client.z.l.a)object).c(), 2, 0.0f, 0.0f, 0.0f, null, 1936, null);
    }

    private static final int a(int n, int n2, int n3) {
        int n4 = Math.abs(n3 - n);
        return Math.max(1, MathKt.roundToInt((float)(n2 * (n + 1 - n4)) / ((float)n + 1.0f)));
    }

    private static final float a(dd dd2, String string, String string2) {
        Intrinsics.checkNotNullParameter(string2, "");
        return dd.a(dd2, string2, string, 0.0f, 4, null);
    }

    private static final float b(dd dd2, String string, String string2) {
        Intrinsics.checkNotNullParameter(string2, "");
        return dd.a(dd2, string2, string, 0.0f, 4, null);
    }

    private final void dgInfo(String string, String string2, String string3, Integer n, Integer n2, Integer n3, String string4) {
        float f2;
        Object object;
        float f3 = this.i;
        com.monmmo.client.z.l.a a2 = de.a.a(this.h, f3, this.d, 1.0f);
        com.monmmo.client.z.l.a a3 = de.a.dgDock(a2, f3, this.d, dd.dgMegaShown());
        if (a3.c() < 40.0f * f3) {
            return;
        }
        this.dgPlate(a3, "darkglass.plate", "glass-plate");
        float f4 = this.d.a("tooltip.padX", 9.0f) * f3;
        float f5 = this.d.a("tooltip.padY", 6.0f) * f3;
        String string5 = this.a("action.title.font", "title");
        String string6 = this.a("tooltip.font", "subtitle");
        Color color = this.dgColor("tooltip.ink", "E8EAF4");
        Color color2 = this.dgColor("darkglass.ink.dim", "B8BEDA");
        float f6 = a3.a() + f4;
        float f7 = a3.f() - f4;
        float f8 = this.d.a("tooltip.icon", 18.0f) * f3;
        float f9 = a3.e() - f5;
        float f10 = f9 - f8 / 2.0f;
        float f11 = f6;
        if (string2 != null) {
            String string7 = "type." + string2.toLowerCase(Locale.ROOT).trim();
            Color color3 = this.d.a(string7) ? this.dgColor(string7, "76787E") : this.dgColor("type.unknown", "76787E");
            object = DarkGlassArt.typeBadge(string2);
            if (object != null) {
                f2 = f8 * (float)((Texture)object).getWidth() / (float)((Texture)object).getHeight();
                this.b.setColor(Color.WHITE);
                this.b.draw((Texture)object, (float)MathKt.roundToInt(f6), (float)MathKt.roundToInt(f9 - f8), (float)MathKt.roundToInt(f2), f8);
                f11 = f6 + f2 + 8.0f * f3;
            } else {
                com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(MathKt.roundToInt(f6), MathKt.roundToInt(f9 - f8), f8, f8);
                String string8 = this.d.a("move.typePill.image", "type-pill");
                dd.a(this, string8, a4, H, 1.0f, false, color3, 16, null);
                this.dgOutline(a4, Color.WHITE, 0.25f);
                f11 = a4.f() + 7.0f * f3;
            }
        }
        float f12 = this.d.a("tooltip.name.cap", 11.0f) * f3;
        this.dgText(string, f11, f10 + f12 / 2.0f, string5, Color.WHITE, f7 - f11, 0, f12);
        float f13 = this.d.a("tooltip.row.cap", 9.0f) * f3;
        object = "";
        if (string3 != null && string3.trim().length() > 0) {
            object = dd.dgTitleCase(string3.trim().toUpperCase(Locale.ROOT));
        }
        if (string2 != null && string2.trim().length() > 0) {
            object = (String)object + (((String)object).length() > 0 ? " \u00b7 " : "") + dd.dgTitleCase(string2.trim().toUpperCase(Locale.ROOT));
        }
        if (((String)object).length() > 0) {
            f2 = this.a(string, string5, f12);
            this.dgText((String)object, f11 + f2 + 14.0f * f3, f10 + f13 / 2.0f, string6, this.dgColor("darkglass.ink.accent", "BD9AFF"), f7 - f11 - f2 - 14.0f * f3, 0, f13);
        }
        f2 = f9 - f8 - 5.0f * f3;
        this.dgHairline(f6, f7, f2, 1.0f);
        float f14 = f13 * 1.95f;
        if (string3 != null) {
            String string9 = this.d.a("move.power.word", "Power:") + " " + (n == null || n <= 0 ? "--" : String.valueOf(n));
            String string10 = this.d.a("move.accuracy.word", "Accuracy:") + " " + (n2 == null || n2 <= 0 ? "--" : String.valueOf(n2));
            String string11 = this.d.a("move.priority.word", "Priority:") + " " + this.a(n3);
            float f15 = (f7 - f6) / 3.0f;
            float f16 = f2 - (f14 - f13) / 2.0f;
            this.dgText(string9, f6, f16, string6, color, f15 - 4.0f * f3, 0, f13);
            this.dgText(string10, f6 + f15, f16, string6, color, f15 - 4.0f * f3, 0, f13);
            this.dgText(string11, f6 + 2.0f * f15, f16, string6, color, f15, 0, f13);
            this.dgHairline(f6, f7, f2 -= f14, 1.0f);
        }
        if (string4 != null && !StringsKt.isBlank(string4)) {
            float f17 = f2 - (f14 - f13) / 2.0f;
            float f18 = f13;
            float f19 = this.a(string4, string6, f13);
            if (f19 > f7 - f6 && f17 - f13 * 2.5f < a3.b() + f5 * 0.5f) {
                f18 = Math.max(f13 * 0.8f, f13 * (f7 - f6) * 0.98f / f19);
            }
            for (Object e2 : this.a(string4, string6, f18, f7 - f6)) {
                if (f17 - f18 < a3.b() + f5 * 0.5f) break;
                this.dgText((String)e2, f6, f17, string6, color2, f7 - f6, 0, f18);
                f17 -= f18 * 1.5f;
            }
        }
    }

    private final boolean dg() {
        return this.d.a("darkglass.enabled", 0.0f) > 0.0f;
    }

    private static boolean dgMegaShown() {
        return Gdx.graphics != null && dgMegaFrame >= Gdx.graphics.getFrameId() - 1L;
    }

    private final boolean dgMega(com.monmmo.client.z.l.a a2, boolean bl, boolean bl2, String string) {
        Texture texture = DarkGlassArt.textureAt("skins/testmmo/" + this.d.a(bl2 ? "mega.sheet.armed" : "mega.sheet", bl2 ? "mega-active" : "mega-idle") + ".png");
        if (texture == null) {
            return false;
        }
        if (Gdx.graphics != null) {
            dgMegaFrame = Gdx.graphics.getFrameId();
        }
        long l = System.nanoTime();
        if (bl2 != dgMegaArmed) {
            dgMegaArmed = bl2;
            dgMegaSince = l;
        }
        int n = Math.max(1, (int)this.d.a("mega.cols", 6.0f));
        int n2 = Math.max(1, (int)this.d.a("mega.frames", 30.0f));
        int n3 = (n2 + n - 1) / n;
        float f2 = Math.max(1.0f, this.d.a("mega.frameMs", 100.0f));
        int n4 = bl ? (int)((float)((l - dgMegaSince) / 1000000L) / f2) % n2 : 0;
        int n5 = texture.getWidth() / n;
        int n6 = texture.getHeight() / n3;
        float f3 = a2.c();
        float f4 = f3 * (float)n6 / (float)n5;
        if (f4 > a2.d()) {
            f4 = a2.d();
            f3 = f4 * (float)n5 / (float)n6;
        }
        float f5 = a2.a() + (a2.c() - f3) / 2.0f;
        float f6 = a2.b() + (a2.d() - f4) / 2.0f;
        this.b.setColor(1.0f, 1.0f, 1.0f, bl ? 1.0f : this.d.a("mega.disabledAlpha", 0.4f));
        this.b.draw(texture, f5, f6, f3, f4, n4 % n * n5, n4 / n * n6, n5, n6, false, false);
        this.b.setColor(Color.WHITE);
        if (string != null && string.trim().length() > 0) {
            float f7 = this.d.a("back.cap", 10.0f) * this.i * 0.8f;
            this.dgText(string.trim(), a2.a(), a2.b() + f7 * 1.2f, this.a("mega.font", "title"), Color.WHITE, a2.c(), 0, f7);
        }
        return true;
    }

    private final Color dgColor(String string, String string2) {
        return df.a(this.d, string, string2, null, 4, null);
    }

    private final void dgPlate(com.monmmo.client.z.l.a a2, String string, String string2) {
        NinePatch ninePatch = this.d.c(this.d.a(string, string2));
        if (ninePatch == null) {
            this.a(a2, this.dgColor("tooltip.fill", "10142A"), 0.9f);
            return;
        }
        ninePatch.scale(this.i, this.i);
        ninePatch.draw(this.b, a2.a(), a2.b(), a2.c(), a2.d());
        ninePatch.scale(1.0f / this.i, 1.0f / this.i);
    }

    private final void dgText(String string, float f2, float f3, String string2, Color color, float f4, int n, float f5) {
        this.a(string, f2, f3, string2, color, f4 <= 0.0f ? Float.MAX_VALUE : f4, n, 1.0f, f5, -1.0f, null);
    }

    private final void dgOutline(com.monmmo.client.z.l.a a2, Color color, float f2) {
        float f3 = Math.max(1.0f, (float)MathKt.roundToInt(this.i));
        this.a(new com.monmmo.client.z.l.a(a2.a(), a2.b(), a2.c(), f3), color, f2);
        this.a(new com.monmmo.client.z.l.a(a2.a(), a2.e() - f3, a2.c(), f3), color, f2);
        this.a(new com.monmmo.client.z.l.a(a2.a(), a2.b(), f3, a2.d()), color, f2);
        this.a(new com.monmmo.client.z.l.a(a2.f() - f3, a2.b(), f3, a2.d()), color, f2);
    }

    private final void dgHairline(float f2, float f3, float f4, float f5) {
        float f6 = Math.max(1.0f, (float)MathKt.roundToInt(this.i));
        this.a(new com.monmmo.client.z.l.a(f2, MathKt.roundToInt(f4), Math.max(f3 - f2, 0.0f), f6), this.dgColor("darkglass.divider", "5D6488"), 0.55f);
    }

    private final void dgBar(com.monmmo.client.z.l.a a2, float f2, Color color) {
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(MathKt.roundToInt(a2.a()), MathKt.roundToInt(a2.b()), MathKt.roundToInt(a2.c()), Math.max(2.0f, (float)MathKt.roundToInt(a2.d())));
        this.a(a3, this.dgColor("darkglass.track", "0B0E1E"), 0.95f);
        this.dgOutline(a3, this.dgColor("darkglass.divider", "5D6488"), 0.45f);
        float f3 = Math.max(1.0f, (float)MathKt.roundToInt(this.i));
        float f4 = MathKt.roundToInt((a3.c() - 2.0f * f3) * RangesKt.coerceIn(f2, 0.0f, 1.0f));
        if (f4 <= 0.0f) {
            return;
        }
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a3.a() + f3, a3.b() + f3, f4, Math.max(a3.d() - 2.0f * f3, 1.0f));
        this.a(a4, color, 1.0f);
        float f5 = Math.max(1.0f, (float)MathKt.roundToInt(a4.d() * 0.4f));
        this.a(new com.monmmo.client.z.l.a(a4.a(), a4.e() - f5, a4.c(), f5), Color.WHITE, 0.22f);
    }

    private static final String dgTitleCase(String string) {
        boolean bl;
        String string2 = string.trim();
        if (string2.isEmpty()) {
            return string2;
        }
        boolean bl2 = bl = string2.equals(string2.toUpperCase(Locale.ROOT)) || string2.equalsIgnoreCase("Pok\u00e9mon");
        if (!bl) {
            return string2;
        }
        String string3 = string2.toLowerCase(Locale.ROOT);
        return Character.toUpperCase(string3.charAt(0)) + string3.substring(1);
    }

    private static final int dgCommandSlot(String string) {
        String string2 = string.trim().toUpperCase(Locale.ROOT);
        if (string2.equals("FIGHT")) {
            return 0;
        }
        if (string2.equals("BAG") || string2.equals("BALL")) {
            return 1;
        }
        if (string2.startsWith("POK")) {
            return 2;
        }
        if (string2.equals("RUN") || string2.equals("FORFEIT")) {
            return 3;
        }
        return -1;
    }

    private final void dgCommand(com.monmmo.client.z.l.a a2, String string, boolean bl, boolean bl2, float f2) {
        float f3 = this.i;
        this.a(a2, bl, bl2, f2);
        int n = dd.dgCommandSlot(string);
        String string2 = dd.dgTitleCase(string);
        String string3 = this.a("action.title.font", "title");
        float f4 = Math.min(12.0f * f3, this.a(string3, a2.d() * 0.7f));
        float f5 = a2.b() + a2.d() / 2.0f;
        Color color = bl2 ? Color.WHITE : y;
        float f6 = this.d.a("action.icon.size", 15.0f) * f3;
        float f7 = a2.a() + this.d.a("action.icon.left", 22.0f) * f3;
        String[] stringArray = new String[]{"cmd-fight", "cmd-bag", "cmd-pokemon", "cmd-run"};
        float f8 = f7;
        if (n >= 0) {
            Texture texture = this.d.b(stringArray[n]);
            if (texture != null) {
                this.b.setColor(1.0f, 1.0f, 1.0f, bl2 ? 1.0f : 0.45f);
                this.b.draw(texture, (float)MathKt.roundToInt(f7), (float)MathKt.roundToInt(f5 - f6 / 2.0f), f6, f6);
                this.b.setColor(Color.WHITE);
            }
            f8 = f7 + f6 + 7.0f * f3;
        }
        float f9 = this.d.a("action.keyBadges", 0.0f) > 0.0f && n >= 0 ? this.d.a("action.keyBadge.size", 13.0f) * f3 : 0.0f;
        this.dgText(string2, f8, f5 + f4 / 2.0f, string3, color, a2.f() - f8 - f9 - 10.0f * f3, 0, f4);
        if (bl && bl2) {
            this.a(a2.a() + 7.0f * f3 + this.d.a("cursor.width", 6.0f) * f3 + this.d.a("cursor.gap", 3.0f) * f3, f5, a2.a() + 4.0f * f3);
        }
        if (f9 > 0.0f) {
            com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(MathKt.roundToInt(a2.f() - 8.0f * f3 - f9), MathKt.roundToInt(f5 - f9 / 2.0f), MathKt.roundToInt(f9), MathKt.roundToInt(f9));
            this.a(a3, this.dgColor("darkglass.track", "0B0E1E"), 0.55f);
            this.dgOutline(a3, this.dgColor("darkglass.ink.dim", "B8BEDA"), 0.75f);
            String string4 = this.a("action.subtitle.font", "subtitle");
            float f10 = f9 * 0.55f;
            this.dgText(String.valueOf(n + 1), a3.a() + a3.c() / 2.0f, a3.b() + (a3.d() + f10) / 2.0f, string4, this.dgColor("darkglass.ink.dim", "B8BEDA"), 0.0f, 1, f10);
        }
    }

    private final com.monmmo.client.z.l.a dgStrip(List list, float f2, boolean bl, String object2, boolean bl2) {
        float f3 = this.i;
        com.monmmo.client.z.l.a a2 = de.a.a(this.h, f3, this.d, f2);
        if (a2.d() < 8.0f * f3) {
            return a2;
        }
        float f4 = this.d.a("darkglass.panel.inset", 6.0f) * f3;
        com.monmmo.client.z.l.a a3 = new com.monmmo.client.z.l.a(a2.a() + f4, a2.b() + f4, a2.c() - 2.0f * f4, a2.d() - f4);
        this.dgPlate(a3, "darkglass.panel", "panel-glass");
        if (!bl) {
            com.monmmo.client.z.l.a a4 = de.a.a(a2, f3, this.d);
            float f5 = RangesKt.coerceAtLeast(a4.c() - 8.0f * f3, 1.0f);
            String string = this.a("message.font", "message");
            float f6 = this.c(string);
            int n = RangesKt.coerceAtLeast((int)(a4.d() / f6), 1);
            ArrayList arrayList = new ArrayList();
            for (Object object3 : list) {
                String string2 = (String)object3;
                CollectionsKt.addAll(arrayList, cd.a.b(string2, f5, object -> Float.valueOf(dd.a(this, string, (String)object))));
            }
            float f7 = a4.e();
            for (Object o2 : a.a(arrayList, n)) {
                String string2 = (String)o2;
                dd.a(this, string2, a4.a(), f7, string, null, f5, 0, 0.0f, 0.0f, 0.0f, null, 2000, null);
                f7 -= f6;
            }
            return a2;
        }
        if (bl2) {
            return a2;
        }
        if ((object2 == null || StringsKt.isBlank((CharSequence)object2)) && this.dgSelfName != null) {
            object2 = "What will " + this.dgSelfName + " do?";
        }
        if (object2 == null || StringsKt.isBlank((CharSequence)object2)) {
            return a2;
        }
        float f8 = this.d.a("action.promptWidth", 150.0f) * f3;
        float f9 = a3.a() + 14.0f * f3;
        float f10 = a3.a() + f8;
        String string = this.a("action.title.font", "title");
        float f11 = 12.0f * f3;
        List list2 = this.a((String)object2, string, f11, f10 - f9 - 6.0f * f3);
        float f12 = f11 * 1.75f;
        float f13 = (float)list2.size() * f12 - (f12 - f11);
        float f14 = a3.b() + (a3.d() + f13) / 2.0f;
        for (Object e2 : list2) {
            this.dgText((String)e2, f9, f14, string, Color.WHITE, f10 - f9, 0, f11);
            f14 -= f12;
        }
        float f15 = Math.max(1.0f, (float)MathKt.roundToInt(f3));
        this.a(new com.monmmo.client.z.l.a(MathKt.roundToInt(f10), a3.b() + 12.0f * f3, f15, a3.d() - 24.0f * f3), this.dgColor("darkglass.divider", "5D6488"), 0.7f);
        return a2;
    }

    private final void dgParty(List list, float f2, float f3, float f4) {
        Texture texture = this.d.b("cmd-pokemon");
        float f5 = 3.0f * this.i;
        float f6 = f2;
        for (Object t2 : CollectionsKt.take(list, 6)) {
            int n = t2 instanceof Number ? ((Number)t2).intValue() : 0;
            float f7 = MathKt.roundToInt(f6);
            float f8 = MathKt.roundToInt(f3);
            if (texture != null) {
                switch (n) {
                    case 3: {
                        this.b.setColor(1.0f, 1.0f, 1.0f, 0.18f);
                        break;
                    }
                    case 2: {
                        this.b.setColor(0.45f, 0.45f, 0.5f, 0.75f);
                        break;
                    }
                    default: {
                        this.b.setColor(Color.WHITE);
                    }
                }
                this.b.draw(texture, f7, f8, f4, f4);
                this.b.setColor(Color.WHITE);
            }
            if (n == 1) {
                float f9 = Math.max(2.0f, f4 * 0.38f);
                this.a(new com.monmmo.client.z.l.a(f7 + f4 - f9 * 0.8f, f8, f9, f9), this.dgColor("darkglass.party.status", "F2B33D"), 1.0f);
            }
            f6 += f4 + f5;
        }
    }

    private final void dgStatus(String string, float f2, float f3, float f4) {
        String string2;
        String string3;
        float f5 = this.i;
        String string4 = string.trim().toUpperCase(Locale.ROOT);
        switch (string4) {
            case "BRN": {
                string3 = "Burned";
                string2 = "E8642C";
                break;
            }
            case "FRZ": {
                string3 = "Frozen";
                string2 = "3FA8DC";
                break;
            }
            case "SLP": {
                string3 = "Asleep";
                string2 = "7C8299";
                break;
            }
            case "PAR": {
                string3 = "Paralyzed";
                string2 = "D9A81E";
                break;
            }
            case "PSN": {
                string3 = "Poisoned";
                string2 = "9B4FC4";
                break;
            }
            case "TOX": {
                string3 = "Badly poisoned";
                string2 = "6B2496";
                break;
            }
            case "FNT": {
                string3 = "Fainted";
                string2 = "B83A3A";
                break;
            }
            default: {
                string3 = string4;
                string2 = "76787E";
            }
        }
        Object object = this.dgColor("darkglass.status." + string4.toLowerCase(Locale.ROOT), string2);
        String string5 = this.a("action.subtitle.font", "subtitle");
        float f6 = f4 * 0.5f;
        float f7 = f4 - 4.0f * f5;
        Texture texture = this.d.b("status-" + string4.toLowerCase(Locale.ROOT));
        float f8 = this.a(string3, string5, f6) + (texture != null ? f7 + 4.0f * f5 : 0.0f) + 12.0f * f5;
        com.monmmo.client.z.l.a a2 = new com.monmmo.client.z.l.a(MathKt.roundToInt(f2 - f8), MathKt.roundToInt(f3), MathKt.roundToInt(f8), MathKt.roundToInt(f4));
        this.dgPlate(a2, "darkglass.chip", "type-pill");
        this.a(new com.monmmo.client.z.l.a(a2.a() + 1.0f, a2.b() + 1.0f, a2.c() - 2.0f, a2.d() - 2.0f), (Color)object, 0.92f);
        float f9 = a2.a() + 6.0f * f5;
        if (texture != null) {
            this.b.setColor(Color.WHITE);
            this.b.draw(texture, (float)MathKt.roundToInt(f9), (float)MathKt.roundToInt(a2.b() + (f4 - f7) / 2.0f), f7, f7);
            f9 += f7 + 4.0f * f5;
        }
        this.dgText(string3, f9, a2.b() + (f4 + f6) / 2.0f, string5, Color.WHITE, 0.0f, 0, f6);
    }

    private final void dgTurn() {
        int n = DarkGlassBattle.turn();
        if (n <= 0 || this.d.a("darkglass.turn.show", 1.0f) <= 0.0f) {
            return;
        }
        float f2 = this.i;
        String string = this.a("action.subtitle.font", "subtitle");
        float f3 = 8.5f * f2;
        String string2 = "Turn " + n;
        float f4 = this.a(string2, string, f3) + 22.0f * f2;
        float f5 = 17.0f * f2;
        com.monmmo.client.z.l.a a2 = new com.monmmo.client.z.l.a(MathKt.roundToInt(this.h.a() + (this.h.c() - f4) / 2.0f), MathKt.roundToInt(this.h.e() - f5 - 7.0f * f2), MathKt.roundToInt(f4), MathKt.roundToInt(f5));
        this.dgPlate(a2, "darkglass.plate", "glass-plate");
        this.dgText(string2, a2.a() + a2.c() / 2.0f, a2.b() + (a2.d() + f3) / 2.0f, string, this.dgColor("darkglass.ink.gold", "E9C46A"), 0.0f, 1, f3);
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
        com.monmmo.client.z.l.a r = new com.monmmo.client.z.l.a(MathKt.roundToInt(this.h.a() + (this.h.c() - w) / 2.0f), MathKt.roundToInt(this.h.e() - h - 32.0f * s), MathKt.roundToInt(w), MathKt.roundToInt(h));
        this.dgPlate(r, "darkglass.plate", "glass-plate");
        this.dgText(label + dots, r.a() + r.c() / 2.0f, r.b() + (r.d() + cap) / 2.0f, font, Color.WHITE, r.c() - 16.0f * s, 1, cap);
    }

    private final com.monmmo.client.z.l.a dgBox(com.monmmo.client.z.l.a a2, boolean bl, String string, int n, float f2, int n2, int n3, String string2, Float f3, boolean bl2, int n4, Texture texture, List list, boolean bl3, boolean trainerBattle) {
        float f4;
        Object object;
        boolean bl4;
        String string3;
        float f5;
        float f6 = this.i;
        com.monmmo.client.z.l.a a3 = a2;
        float f7 = this.d.a("darkglass.plate.padX", 9.0f) * f6;
        float f8 = this.d.a("darkglass.plate.padY", 5.0f) * f6;
        float f9 = this.d.a("box.labelGap", 2.0f) * f6;
        float f10 = this.d.a("box.labelBand", 15.0f) * f6;
        boolean bl5 = bl && !bl3;
        boolean showHpNumbers = bl5 || (!bl && !trainerBattle && n3 > 0);
        float f11 = bl5 ? (this.d.a("bar.xp.height", 5.0f) + this.d.a("box.labelGap", 2.0f) + 2.0f) * f6 : 0.0f;
        List list2 = DarkGlassBattle.slots(bl);
        float f12 = this.d.a("darkglass.party.ball", 14.0f) * f6;
        boolean bl6 = string2.length() > 0 && this.d.a("darkglass.status.badge", 1.0f) > 0.0f;
        float f13 = f5 = list2 != null && !list2.isEmpty() || bl6 ? f12 + 4.0f * f6 : 0.0f;
        if (bl && f5 > 0.0f) {
            a2 = new com.monmmo.client.z.l.a(a2.a(), a2.b() + f5, a2.c(), a2.d());
        }
        com.monmmo.client.z.l.a a4 = new com.monmmo.client.z.l.a(a2.a() - f7, a2.b() - f11 - f5 - f8, a2.c() + 2.0f * f7, a2.d() + f9 + f10 + f11 + f5 + 2.0f * f8);
        this.dgPlate(a4, "darkglass.plate", "glass-plate");
        String string4 = this.a("box.name.font", "title");
        com.monmmo.client.z.l.a a5 = new com.monmmo.client.z.l.a(a2.a(), a2.e() + f9, a2.c(), f10);
        float f14 = Math.min(this.d.a("box.name.cap", 12.0f) * f6, this.a(string4, f10));
        String string5 = " " + this.d.a("box.level.word", "Lv.") + " " + n;
        switch (n4) {
            case -1: {
                string3 = "";
                break;
            }
            case 1: {
                string3 = "\u2640";
                break;
            }
            default: {
                string3 = "\u2642";
            }
        }
        String string6 = string3;
        String string7 = DarkGlassArt.unshiny(string);
        boolean bl7 = bl4 = string7 != null;
        if (bl4) {
            string = string7;
        }
        if (bl) {
            this.dgSelfName = string;
        }
        float f15 = bl4 ? f14 * 1.25f + 4.0f * f6 : 0.0f;
        float f16 = this.a(string, string4, f14);
        de.a a6 = de.a.a(a5, f16 + f15, string6.length() == 0 ? 0.0f : this.a(" " + string6, string4, f14), this.a(string5, string4, f14));
        float f17 = a5.b() + (a5.d() + f14) / 2.0f;
        this.dgText(string, a6.a(), f17, string4, Color.WHITE, a6.d(), 0, f14);
        if (bl4 && (object = this.d.b("star")) != null) {
            float f18 = f14 * 1.25f;
            f4 = a6.a() + Math.min(f16, a6.d()) + 3.0f * f6;
            this.b.setColor(Color.WHITE);
            this.b.draw((Texture)object, (float)MathKt.roundToInt(f4), (float)MathKt.roundToInt(f17 - f14 / 2.0f - f18 / 2.0f), f18, f18);
        }
        if (string6.length() > 0) {
            this.a(" " + string6, a6.b(), f17, string4, this.a(n4), Float.MAX_VALUE, 0, 1.0f, f14, 1.0f, this.dgColor("box.gender.border", "0E1224"));
        }
        this.dgText(string5, a6.c(), f17, string4, Color.WHITE, 0.0f, 0, f14);
        object = this.a("action.subtitle.font", "subtitle");
        String string8 = this.a("box.numbers.font", "title");
        f4 = 8.0f * f6;
        String string9 = this.d.a("box.hpTag", "HP");
        float f19 = this.a(string9, (String)object, f4) + 5.0f * f6;
        float f20 = this.d.a("bar.hp.height", 6.0f) * f6;
        float f21 = a2.b() + a2.d() / 2.0f;
        float f22 = n3 > 0 ? RangesKt.coerceIn(f2 / (float)n3, 0.0f, 1.0f) : 0.0f;
        String string10 = n2 + this.d.a("box.numbers.separator", " / ") + n3;
        float f23 = Math.min(this.d.a("box.numbers.cap", 11.0f) * f6, 11.0f * f6);
        float f24 = showHpNumbers ? this.a(string10, string8, f23) + 8.0f * f6 : 0.0f;
        this.dgText(string9, a2.a(), f21 + f4 / 2.0f, (String)object, this.dgColor("darkglass.ink.gold", "E9C46A"), 0.0f, 0, f4);
        com.monmmo.client.z.l.a a7 = new com.monmmo.client.z.l.a(a2.a() + f19, MathKt.roundToInt(f21 - f20 / 2.0f), RangesKt.coerceAtLeast(a2.c() - f19 - f24, 4.0f), f20);
        this.dgBar(a7, f22, this.b(f22));
        if (showHpNumbers) {
            this.dgText(string10, a2.f(), f21 + f23 / 2.0f, string8, Color.WHITE, 0.0f, 2, f23);
        }
        if (bl5) {
            float f25 = this.d.a("bar.xp.height", 5.0f) * f6;
            float f26 = a2.b() - f9 - f25 - 1.0f * f6;
            float f27 = 6.5f * f6;
            String string11 = "EXP";
            float f28 = this.a(string11, (String)object, f27) + 5.0f * f6;
            Color color = this.dgColor("bar.xp.fill", "3FC7F5");
            this.dgText(string11, a2.a(), f26 + f25 / 2.0f + f27 / 2.0f, (String)object, color, 0.0f, 0, f27);
            int n5 = DarkGlassBattle.expToNext(n);
            if (n5 > 0 && this.d.a("darkglass.exp.toNext", 1.0f) > 0.0f) {
                String string12 = String.format(Locale.ROOT, "%,d", n5) + " to Lv. " + (n + 1);
                float f29 = 6.5f * f6;
                float f30 = Math.max(f24, this.a(string12, (String)object, f29) + 8.0f * f6);
                this.dgText(string12, a2.f(), f26 + f25 / 2.0f + f29 / 2.0f, (String)object, this.dgColor("darkglass.ink.dim", "B8BEDA"), 0.0f, 2, f29);
                this.dgBar(new com.monmmo.client.z.l.a(a2.a() + f28, MathKt.roundToInt(f26), RangesKt.coerceAtLeast(a2.c() - f28 - f30, 8.0f), f25), f3 != null ? f3.floatValue() : 0.0f, color);
            } else {
                this.dgBar(new com.monmmo.client.z.l.a(a2.a() + f28, MathKt.roundToInt(f26), a2.c() - f28 - f24, f25), f3 != null ? f3.floatValue() : 0.0f, color);
            }
        }
        if (f5 > 0.0f && list2 != null && !list2.isEmpty()) {
            this.dgParty(list2, a2.a(), a4.b() + f8, f12);
        }
        if (bl6) {
            this.dgStatus(string2, a2.f(), a4.b() + f8 - 1.0f * f6, f12 + 2.0f * f6);
        }
        if (!bl) {
            this.dgTurn();
            this.dgWaiting();
        }
        com.monmmo.client.z.l.a a8 = null;
        if (string2.length() > 0 && !bl6) {
            a8 = de.a.f(a4, f6, this.d, bl);
            this.c(a8, string2);
        } else if (bl2 && !bl) {
            a8 = de.a.b(a4, f6);
            this.a(a8, texture);
        }
        this.a(a4, list, bl, de.a.a(a8, f6));
        return a3;
    }

    private static final CharSequence a(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "");
        return (CharSequence)pair.getFirst();
    }

    static {
        String[] stringArray = new String[]{"title", "titleLarge", "subtitle", "message"};
        n = CollectionsKt.listOf(stringArray);
        o = Color.valueOf("2a3642");
        p = Color.valueOf("1f242a");
        q = Color.valueOf("3a4650");
        r = Color.valueOf("1e2831");
        s = Color.valueOf("d86230");
        t = Color.valueOf("f0d060");
        u = Color.valueOf("0e141a");
        v = Color.valueOf("8a9098");
        w = new Color(0.05f, 0.07f, 0.09f, 0.35f);
        x = Color.valueOf("8a909880");
        y = Color.valueOf("8a929a");
        z = Color.valueOf("ffd75e");
        D = Color.valueOf("d6dde3");
        E = Color.valueOf("2a3038");
        F = Color.valueOf("000000");
        G = Color.valueOf("26313c");
        H = Color.valueOf("76787e");
        I = Color.valueOf("f4f4f4");
        stringArray = new String[]{"###############.", "#cccc#ccsc#cccc#", "#ccs###cc##cccc#", "#cccc#ccsc#cc###", "##############.."};
        J = CollectionsKt.listOf(stringArray);
        K = Color.valueOf("C8D2E0");
        L = new Color();
        M = Color.valueOf("3e9e4c");
        N = Color.valueOf("d86230");
        dgMegaFrame = -10L;
        dgMegaSince = System.nanoTime();
    }

    public static final class a {
        private a() {
        }

        public final List a(List list, int n) {
            Intrinsics.checkNotNullParameter(list, "");
            return CollectionsKt.takeLast(list, RangesKt.coerceAtLeast(n, 1));
        }

        public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f) {
            Intrinsics.checkNotNullParameter(a2, "");
            Intrinsics.checkNotNullParameter(a3, "");
            float f2 = RangesKt.coerceAtMost(a3.e() + f, a2.e());
            return new com.monmmo.client.z.l.a(a2.a(), f2, a2.c(), a2.e() - f2);
        }

        public final com.monmmo.client.z.l.a a(com.monmmo.client.z.l.a a2, com.monmmo.client.z.l.a a3, float f, boolean bl) {
            Intrinsics.checkNotNullParameter(a2, "");
            Intrinsics.checkNotNullParameter(a3, "");
            return bl ? this.a(a2, a3, f) : a2;
        }

        public final float a(com.monmmo.client.z.l.a a2, int n, float f) {
            float f2;
            Intrinsics.checkNotNullParameter(a2, "");
            switch (n) {
                case 2: {
                    f2 = a2.f() - f;
                    break;
                }
                case 1: {
                    f2 = a2.a() + a2.c() / 2.0f;
                    break;
                }
                default: {
                    f2 = a2.a() + f;
                }
            }
            return f2;
        }

        private final boolean a() {
            return ar.a.a();
        }

        public final float a(com.monmmo.client.z.l.a a2, df df2) {
            Intrinsics.checkNotNullParameter(a2, "");
            Intrinsics.checkNotNullParameter(df2, "");
            float f = RangesKt.coerceAtLeast(df2.a("design.width", 760.0f), 1.0f);
            float f2 = RangesKt.coerceAtLeast(df2.a("design.height", 400.0f), 1.0f);
            float f3 = RangesKt.coerceAtLeast(df2.a("design.scaleMax", 1.45f), 1.0f);
            return RangesKt.coerceIn(Math.min(a2.c() / f, a2.d() / f2), 0.05f, f3);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private static final class a_ {
            private final String a;
            private final float b;
            private final float c;
            private final boolean d;
            private final float e;

            public a_(String string, float f, float f2, boolean bl, float f3) {
                Intrinsics.checkNotNullParameter(string, "");
                this.a = string;
                this.b = f;
                this.c = f2;
                this.d = bl;
                this.e = f3;
            }

            public String toString() {
                return "NoticeKey(text=" + this.a + ", half=" + this.b + ", bandH=" + this.c + ", aboveGoBack=" + this.d + ", scale=" + this.e + ")";
            }

            public int hashCode() {
                int n = this.a.hashCode();
                n = n * 31 + Float.hashCode(this.b);
                n = n * 31 + Float.hashCode(this.c);
                n = n * 31 + Boolean.hashCode(this.d);
                n = n * 31 + Float.hashCode(this.e);
                return n;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof a_)) {
                    return false;
                }
                a_ a_2 = (a_)object;
                if (!Intrinsics.areEqual(this.a, a_2.a)) {
                    return false;
                }
                if (Float.compare(this.b, a_2.b) != 0) {
                    return false;
                }
                if (Float.compare(this.c, a_2.c) != 0) {
                    return false;
                }
                if (this.d != a_2.d) {
                    return false;
                }
                return Float.compare(this.e, a_2.e) == 0;
            }
        }
    }
}

