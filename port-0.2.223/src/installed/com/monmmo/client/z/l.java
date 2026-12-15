/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.badlogic.gdx.Gdx
 *  com.badlogic.gdx.graphics.Color
 *  com.badlogic.gdx.graphics.OrthographicCamera
 *  com.badlogic.gdx.graphics.Pixmap
 *  com.badlogic.gdx.graphics.Pixmap$Format
 *  com.badlogic.gdx.graphics.Texture
 *  com.badlogic.gdx.graphics.g2d.Batch
 *  com.badlogic.gdx.graphics.g2d.BitmapFont
 *  com.badlogic.gdx.graphics.g2d.GlyphLayout
 *  com.badlogic.gdx.graphics.g2d.NinePatch
 *  com.badlogic.gdx.graphics.g2d.SpriteBatch
 *  com.badlogic.gdx.graphics.g2d.TextureRegion
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer
 *  com.badlogic.gdx.graphics.glutils.ShapeRenderer$ShapeType
 *  com.badlogic.gdx.utils.FloatArray
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.ranges.RangesKt
 */
package com.monmmo.client.z;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.Batch;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.GlyphLayout;
import com.badlogic.gdx.graphics.g2d.NinePatch;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.g2d.TextureRegion;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.FloatArray;
import com.monmmo.client.z.b.bd;
import com.monmmo.client.z.cd;
import com.monmmo.client.z.m.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

public final class l {
    public static final a a = new a(null);
    private BitmapFont b;
    private final ArrayList c;
    private final GlyphLayout d;
    private Texture e;
    private Color f;
    private final Color g;
    private boolean h;
    private final FloatArray i;
    private final Color j;

    public l(BitmapFont bitmapFont) {
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        this.b = bitmapFont;
        this.c = new ArrayList();
        this.d = new GlyphLayout();
        this.g = new Color();
        this.i = new FloatArray(false, 2048);
        this.j = new Color();
    }

    public final boolean a(BitmapFont bitmapFont) {
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        if (this.b == bitmapFont) {
            return false;
        }
        this.b = bitmapFont;
        return true;
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, boolean bl2, boolean bl3, Color color, String string2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        this.c.add(new b.b_(a2, string, bl2, bl3, color, string2));
    }

    public final void a(Color color) {
        this.f = color;
    }

    public final void a(boolean bl2) {
        this.h = bl2;
    }

    public final void a(Color color, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        this.c.add(new b.c(color, f2, f3, f4, f5));
    }

    public final void a(Color color, Color color2, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        this.a(color2, f2 - f6, f3 - f6, f4 + (float)2 * f6, f5 + (float)2 * f6);
        this.a(color, f2, f3, f4, f5);
    }

    public static /* synthetic */ void a(l l2, Color color, Color color2, float f2, float f3, float f4, float f5, float f6, int n2, Object object) {
        if ((n2 & 0x40) != 0) {
            f6 = 2.0f;
        }
        l2.a(color, color2, f2, f3, f4, f5, f6);
    }

    private static boolean dgFastBattle;

    /** "Battles (Instant)" in the Instant Strings menu turns on 0.2.223's own fast-battle mode (every animation and wait is 0). */
    static void dgSyncFastBattle() {
        boolean on = com.monmmo.client.z.g.HudLayout.isInstantBattleText();
        if (on != dgFastBattle) {
            dgFastBattle = on;
            com.monmmo.client.z.b.ar.a.a(on);
        }
    }

    public final void a(Color color, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (f4 <= 0.0f || f5 <= 0.0f) {
            return;
        }
        this.c.add(new b.dgj(new Color(color), f2, f3, f4, f5, f6));
    }

    public final void a(Color color, Color color2, float f2, float f3, float f4, float f5, float f6, float f7) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        if (f4 <= 0.0f || f5 <= 0.0f) {
            return;
        }
        this.c.add(new b.dgj(new Color(color), f2, f3, f4, f5, f6));
        this.c.add(new b.dgk(new Color(color2), f2, f3, f4, f5, f6, f7));
    }

    public final void c(Color color, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (f4 <= 0.0f) {
            return;
        }
        this.c.add(new b.dgm(new Color(color), f2, f3, f4));
    }

    public final void a(Texture texture, float f2, float f3, float f4, float f5) {
        if (texture != null) {
            this.c.add(new b.f(texture, f2, f3, f4, f5));
        }
    }

    public final void b(Texture texture, float f2, float f3, float f4, float f5) {
        if (texture == null) {
            return;
        }
        float f6 = Math.min(f4 / (float)texture.getWidth(), f5 / (float)texture.getHeight());
        float f7 = (float)texture.getWidth() * f6;
        float f8 = (float)texture.getHeight() * f6;
        this.a(texture, f2 + (f4 - f7) / 2.0f, f3 + (f5 - f8) / 2.0f, f7, f8);
    }

    public final void a(TextureRegion textureRegion, float f2, float f3, float f4, float f5) {
        if (textureRegion != null) {
            this.c.add(new b.h(textureRegion, f2, f3, f4, f5, null, 32, null));
        }
    }

    public final void a(TextureRegion textureRegion, float f2, float f3, float f4, float f5, Color color) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (textureRegion != null) {
            this.c.add(new b.h(textureRegion, f2, f3, f4, f5, color));
        }
    }

    public final void a(NinePatch ninePatch, float f2, float f3, float f4, float f5) {
        if (ninePatch != null) {
            this.c.add(new b.g(ninePatch, f2, f3, f4, f5));
        }
    }

    public final void a(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        ((Collection)this.c).add(new b.d(function1));
    }

    public final void b(Color color, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        this.c.add(new b.e(color, f2, f3, f4, f5));
    }

    public final void a(float f2, float f3, float f4, float f5, float f6, float f7, Color color) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (f7 > 0.0f && f5 > f4 && f4 >= 0.0f) {
            this.c.add(new b.a(f2, f3, f4, f5, f6, f7, color));
        }
    }

    public final void a(Color color, String string, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.c.add(new b.j(color, string, f2, f3, f4));
    }

    public static /* synthetic */ void a(l l2, Color color, String string, float f2, float f3, float f4, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            f4 = 1.2f;
        }
        l2.a(color, string, f2, f3, f4);
    }

    public final void a(c c2, String string, float f2, float f3, float f4, Color color, Color color2, float f5) {
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        this.c.add(new b.i(c2, string, f2, f3, f4, new Color(color), new Color(color2), f5));
    }

    public final void b(Color color, String string, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.a(color, string, f2 - this.a(string, f4), f3, f4);
    }

    public static /* synthetic */ void b(l l2, Color color, String string, float f2, float f3, float f4, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            f4 = 1.2f;
        }
        l2.b(color, string, f2, f3, f4);
    }

    public final void c(Color color, String string, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.a(color, string, f2 - this.a(string, f4) / 2.0f, f3, f4);
    }

    public final float a(String string, float f2) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.b.getData().setScale(f2);
        this.d.setText(this.b, (CharSequence)string);
        this.b.getData().setScale(1.0f);
        return this.d.width;
    }

    public final float a(float f2) {
        return this.b.getLineHeight() * f2;
    }

    public final float b(float f2) {
        this.b.getData().setScale(f2);
        float f3 = this.b.getCapHeight();
        this.b.getData().setScale(1.0f);
        return f3;
    }

    public final String a(String string, float f2, float f3) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return cd.a.a(string, f2, arg_0 -> l.a(this, f3, (String)arg_0));
    }

    public static /* synthetic */ String a(l l2, String string, float f2, float f3, int n2, Object object) {
        if ((n2 & 4) != 0) {
            f3 = 1.2f;
        }
        return l2.a(string, f2, f3);
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, OrthographicCamera orthographicCamera) {
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        com.monmmo.client.z.g.EncounterTracker.pollActiveBattle();
        l.dgSyncFastBattle();
        shapeRenderer.setProjectionMatrix(orthographicCamera.combined);
        spriteBatch.setProjectionMatrix(orthographicCamera.combined);
        int mode = 0; // 0 = none, 1 = shapeRenderer, 2 = spriteBatch
        Iterator iterator = this.c.iterator();
        while (iterator.hasNext()) {
            b object = (b)iterator.next();
            boolean isShape = (object instanceof b.c) || (object instanceof b.e) || (object instanceof b.dgj) || (object instanceof b.dgk) || (object instanceof b.dgm);
            if (isShape) {
                if (mode != 1) {
                    if (mode == 2) {
                        this.b.getData().setScale(1.0f);
                        this.b.setColor(Color.WHITE);
                        spriteBatch.end();
                    }
                    Gdx.gl.glEnable(3042);
                    Gdx.gl.glBlendFunc(770, 771);
                    shapeRenderer.begin(ShapeRenderer.ShapeType.Filled);
                    mode = 1;
                }
                if (object instanceof b.c) {
                    shapeRenderer.setColor(((b.c)object).a());
                    shapeRenderer.rect(((b.c)object).b(), ((b.c)object).c(), ((b.c)object).d(), ((b.c)object).e());
                } else if (object instanceof b.e) {
                    shapeRenderer.setColor(((b.e)object).a());
                    shapeRenderer.rect(((b.e)object).b(), ((b.e)object).c(), ((b.e)object).d(), ((b.e)object).e());
                } else if (object instanceof b.dgj) {
                    b.dgj j2 = (b.dgj)object;
                    l.dgFillRound(shapeRenderer, j2.a(), j2.b(), j2.c(), j2.d(), j2.e(), j2.f());
                } else if (object instanceof b.dgk) {
                    b.dgk k2 = (b.dgk)object;
                    l.dgStrokeRound(shapeRenderer, k2.a(), k2.b(), k2.c(), k2.d(), k2.e(), k2.f(), k2.g());
                } else if (object instanceof b.dgm) {
                    b.dgm m2 = (b.dgm)object;
                    shapeRenderer.setColor(m2.a());
                    shapeRenderer.circle(m2.b(), m2.c(), m2.d(), 16);
                }
                continue;
            }
            if (mode != 2) {
                if (mode == 1) {
                    shapeRenderer.end();
                    Gdx.gl.glDisable(3042);
                }
                spriteBatch.begin();
                mode = 2;
            }
            if (object instanceof b.f) {
                spriteBatch.draw(((b.f)object).a(), ((b.f)object).b(), ((b.f)object).c(), ((b.f)object).d(), ((b.f)object).e());
            } else if (object instanceof b.h) {
                Color tint = ((b.h)object).f();
                if (tint != null) {
                    spriteBatch.setColor(tint);
                }
                spriteBatch.draw(((b.h)object).a(), ((b.h)object).b(), ((b.h)object).c(), ((b.h)object).d(), ((b.h)object).e());
                if (tint != null) {
                    spriteBatch.setColor(Color.WHITE);
                }
            } else if (object instanceof b.g) {
                Color tint = this.f;
                if (tint == null) {
                    ((b.g)object).a().draw((Batch)spriteBatch, ((b.g)object).b(), ((b.g)object).c(), ((b.g)object).d(), ((b.g)object).e());
                } else {
                    Color color = this.g.set(((b.g)object).a().getColor());
                    ((b.g)object).a().setColor(tint);
                    ((b.g)object).a().draw((Batch)spriteBatch, ((b.g)object).b(), ((b.g)object).c(), ((b.g)object).d(), ((b.g)object).e());
                    ((b.g)object).a().setColor(color);
                }
            } else if (object instanceof b.a) {
                this.i.clear();
                this.a(this.i, (b.a)object);
                spriteBatch.draw(this.b(), this.i.items, 0, this.i.size);
            } else if (object instanceof b.j) {
                this.b.getData().setScale(((b.j)object).e());
                this.b.setColor(((b.j)object).a());
                this.b.draw((Batch)spriteBatch, (CharSequence)((b.j)object).b(), ((b.j)object).c(), ((b.j)object).d());
            } else if (object instanceof b.i) {
                com.monmmo.client.z.m.c.a(((b.i)object).a(), spriteBatch, ((b.i)object).b(), ((b.i)object).c(), ((b.i)object).d(), ((b.i)object).e(), ((b.i)object).f(), ((b.i)object).g(), false, null, null, ((b.i)object).h(), 896, null);
            } else if (object instanceof b.b_) {
                bd.a(new bd(spriteBatch, this.b(), this.b, null, 256.0f, 192.0f), ((b.b_)object).a(), ((b.b_)object).b(), ((b.b_)object).c(), ((b.b_)object).d(), ((b.b_)object).e(), ((b.b_)object).f(), null, 64, null);
                spriteBatch.setColor(Color.WHITE);
            } else if (object instanceof b.d) {
                ((b.d)object).a().invoke((Object)spriteBatch);
                spriteBatch.setColor(Color.WHITE);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (mode == 1) {
            shapeRenderer.end();
            Gdx.gl.glDisable(3042);
        } else if (mode == 2) {
            this.b.getData().setScale(1.0f);
            this.b.setColor(Color.WHITE);
            spriteBatch.end();
        }
        this.c.clear();
    }

    private static void dgFillRound(ShapeRenderer shapeRenderer, Color color, float f2, float f3, float f4, float f5, float f6) {
        float f7 = Math.max(0.0f, Math.min(f6, Math.min(f4, f5) / 2.0f));
        shapeRenderer.setColor(color);
        if (f7 <= 0.5f) {
            shapeRenderer.rect(f2, f3, f4, f5);
            return;
        }
        shapeRenderer.rect(f2 + f7, f3, f4 - 2.0f * f7, f5);
        shapeRenderer.rect(f2, f3 + f7, f7, f5 - 2.0f * f7);
        shapeRenderer.rect(f2 + f4 - f7, f3 + f7, f7, f5 - 2.0f * f7);
        shapeRenderer.arc(f2 + f7, f3 + f7, f7, 180.0f, 90.0f, 8);
        shapeRenderer.arc(f2 + f4 - f7, f3 + f7, f7, 270.0f, 90.0f, 8);
        shapeRenderer.arc(f2 + f4 - f7, f3 + f5 - f7, f7, 0.0f, 90.0f, 8);
        shapeRenderer.arc(f2 + f7, f3 + f5 - f7, f7, 90.0f, 90.0f, 8);
    }

    private static void dgStrokeRound(ShapeRenderer shapeRenderer, Color color, float f2, float f3, float f4, float f5, float f6, float f7) {
        float f8 = Math.max(0.5f, f7);
        float f9 = Math.max(0.0f, Math.min(f6, Math.min(f4, f5) / 2.0f));
        float f10 = f8 * 0.5f;
        shapeRenderer.setColor(color);
        shapeRenderer.rect(f2 + f9, f3, Math.max(0.0f, f4 - 2.0f * f9), f8);
        shapeRenderer.rect(f2 + f9, f3 + f5 - f8, Math.max(0.0f, f4 - 2.0f * f9), f8);
        shapeRenderer.rect(f2, f3 + f9, f8, Math.max(0.0f, f5 - 2.0f * f9));
        shapeRenderer.rect(f2 + f4 - f8, f3 + f9, f8, Math.max(0.0f, f5 - 2.0f * f9));
        if (f9 > 0.5f) {
            float f11 = Math.max(0.5f, f9 - f10);
            l.dgArc(shapeRenderer, f2 + f9, f3 + f9, f11, 180.0f, 270.0f, f8);
            l.dgArc(shapeRenderer, f2 + f4 - f9, f3 + f9, f11, 270.0f, 360.0f, f8);
            l.dgArc(shapeRenderer, f2 + f4 - f9, f3 + f5 - f9, f11, 0.0f, 90.0f, f8);
            l.dgArc(shapeRenderer, f2 + f9, f3 + f5 - f9, f11, 90.0f, 180.0f, f8);
        }
    }

    private static void dgArc(ShapeRenderer shapeRenderer, float f2, float f3, float f4, float f5, float f6, float f7) {
        int n2 = 8;
        float f8 = f2 + (float)Math.cos(Math.toRadians(f5)) * f4;
        float f9 = f3 + (float)Math.sin(Math.toRadians(f5)) * f4;
        for (int i2 = 1; i2 <= n2; ++i2) {
            double d2 = Math.toRadians(f5 + (f6 - f5) * (float)i2 / (float)n2);
            float f10 = f2 + (float)Math.cos(d2) * f4;
            float f11 = f3 + (float)Math.sin(d2) * f4;
            shapeRenderer.rectLine(f8, f9, f10, f11, f7);
            f8 = f10;
            f9 = f11;
        }
    }

    private final void a(FloatArray floatArray, b.a a2) {
        Color color;
        int n2 = RangesKt.coerceIn((int)((int)((double)(a2.d() * a2.f()) * (Math.PI / 180) / (double)1.5f)), (int)8, (int)512);
        float f2 = a2.g().toFloatBits();
        Color color2 = color = this.j.set(a2.g());
        boolean bl2 = false;
        color2.a = 0.0f;
        float f3 = color.toFloatBits();
        float f4 = RangesKt.coerceAtLeast((float)(a2.c() - 1.0f), (float)0.0f);
        double d2 = Math.toRadians(a2.e());
        for (int i2 = 0; i2 < n2; ++i2) {
            double d3 = Math.toRadians(a2.e() + a2.f() * (float)(i2 + 1) / (float)n2);
            this.a(floatArray, a2, d2, d3, f4, a2.c(), f3, f2);
            this.a(floatArray, a2, d2, d3, a2.c(), a2.d(), f2, f2);
            this.a(floatArray, a2, d2, d3, a2.d(), a2.d() + 1.0f, f2, f3);
            d2 = d3;
        }
    }

    private final void a(FloatArray floatArray, b.a a2, double d2, double d3, float f2, float f3, float f4, float f5) {
        float f6 = a2.a() + (float)((double)f2 * Math.cos(d2));
        float f7 = a2.b() + (float)((double)f2 * Math.sin(d2));
        float f8 = a2.a() + (float)((double)f2 * Math.cos(d3));
        float f9 = a2.b() + (float)((double)f2 * Math.sin(d3));
        float f10 = a2.a() + (float)((double)f3 * Math.cos(d2));
        float f11 = a2.b() + (float)((double)f3 * Math.sin(d2));
        float f12 = a2.a() + (float)((double)f3 * Math.cos(d3));
        float f13 = a2.b() + (float)((double)f3 * Math.sin(d3));
        floatArray.add(f6);
        floatArray.add(f7);
        floatArray.add(f4);
        floatArray.add(0.0f);
        floatArray.add(0.0f);
        floatArray.add(f8);
        floatArray.add(f9);
        floatArray.add(f4);
        floatArray.add(0.0f);
        floatArray.add(0.0f);
        floatArray.add(f12);
        floatArray.add(f13);
        floatArray.add(f5);
        floatArray.add(0.0f);
        floatArray.add(0.0f);
        floatArray.add(f10);
        floatArray.add(f11);
        floatArray.add(f5);
        floatArray.add(0.0f);
        floatArray.add(0.0f);
    }

    private final Texture b() {
        Texture texture = this.e;
        if (texture == null) {
            Texture texture2;
            l l2 = this;
            boolean bl2 = false;
            Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            pixmap.setColor(Color.WHITE);
            pixmap.fill();
            Texture texture3 = texture2 = new Texture(pixmap);
            boolean bl3 = false;
            l2.e = texture3;
            pixmap.dispose();
            texture = texture2;
        }
        return texture;
    }

    public final void a() {
        Texture texture = this.e;
        if (texture != null) {
            texture.dispose();
        }
        this.e = null;
    }

    private static final float a(l l2, float f2, String string) {
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        return l2.a(string, f2);
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    private static interface b {

        public static final class a
        implements b {
            private final float a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;
            private final float f;
            private final Color g;

            public a(float f2, float f3, float f4, float f5, float f6, float f7, Color color) {
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                this.a = f2;
                this.b = f3;
                this.c = f4;
                this.d = f5;
                this.e = f6;
                this.f = f7;
                this.g = color;
            }

            public final float a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }

            public final float f() {
                return this.f;
            }

            public final Color g() {
                return this.g;
            }
        }

        public static final class b_
        implements b {
            private final com.monmmo.client.z.l.a a;
            private final String b;
            private final boolean c;
            private final boolean d;
            private final Color e;
            private final String f;

            public b_(com.monmmo.client.z.l.a a2, String string, boolean bl2, boolean bl3, Color color, String string2) {
                Intrinsics.checkNotNullParameter((Object)a2, (String)"");
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                Intrinsics.checkNotNullParameter((Object)string2, (String)"");
                this.a = a2;
                this.b = string;
                this.c = bl2;
                this.d = bl3;
                this.e = color;
                this.f = string2;
            }

            public final com.monmmo.client.z.l.a a() {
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

            public final Color e() {
                return this.e;
            }

            public final String f() {
                return this.f;
            }

            public String toString() {
                return "BattleMove(box=" + this.a + ", title=" + this.b + ", selected=" + this.c + ", enabled=" + this.d + ", accent=" + this.e + ", detail=" + this.f + ")";
            }

            public int hashCode() {
                int n2 = this.a.hashCode();
                n2 = n2 * 31 + this.b.hashCode();
                n2 = n2 * 31 + Boolean.hashCode(this.c);
                n2 = n2 * 31 + Boolean.hashCode(this.d);
                n2 = n2 * 31 + this.e.hashCode();
                n2 = n2 * 31 + this.f.hashCode();
                return n2;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof b_)) {
                    return false;
                }
                b_ b2 = (b_)object;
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
                if (!Intrinsics.areEqual((Object)this.e, (Object)b2.e)) {
                    return false;
                }
                return Intrinsics.areEqual((Object)this.f, (Object)b2.f);
            }
        }

        public static final class c
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public c(Color color, float f2, float f3, float f4, float f5) {
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                this.a = color;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
            }

            public final Color a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }
        }

        public static final class d
        implements b {
            private final Function1 a;

            public d(Function1 function1) {
                Intrinsics.checkNotNullParameter((Object)function1, (String)"");
                this.a = function1;
            }

            public final Function1 a() {
                return this.a;
            }
        }

        public static final class e
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public e(Color color, float f2, float f3, float f4, float f5) {
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                this.a = color;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
            }

            public final Color a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }
        }

        public static final class f
        implements b {
            private final Texture a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public f(Texture texture, float f2, float f3, float f4, float f5) {
                Intrinsics.checkNotNullParameter((Object)texture, (String)"");
                this.a = texture;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
            }

            public final Texture a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }
        }

        public static final class g
        implements b {
            private final NinePatch a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public g(NinePatch ninePatch, float f2, float f3, float f4, float f5) {
                Intrinsics.checkNotNullParameter((Object)ninePatch, (String)"");
                this.a = ninePatch;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
            }

            public final NinePatch a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }
        }

        public static final class h
        implements b {
            private final TextureRegion a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;
            private final Color f;

            public h(TextureRegion textureRegion, float f2, float f3, float f4, float f5, Color color) {
                Intrinsics.checkNotNullParameter((Object)textureRegion, (String)"");
                this.a = textureRegion;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
                this.f = color;
            }

            public /* synthetic */ h(TextureRegion textureRegion, float f2, float f3, float f4, float f5, Color color, int n2, DefaultConstructorMarker defaultConstructorMarker) {
                if ((n2 & 0x20) != 0) {
                    color = null;
                }
                this(textureRegion, f2, f3, f4, f5, color);
            }

            public final TextureRegion a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }

            public final Color f() {
                return this.f;
            }
        }

        public static final class i
        implements b {
            private final com.monmmo.client.z.m.c a;
            private final String b;
            private final float c;
            private final float d;
            private final float e;
            private final Color f;
            private final Color g;
            private final float h;

            public i(com.monmmo.client.z.m.c c2, String string, float f2, float f3, float f4, Color color, Color color2, float f5) {
                Intrinsics.checkNotNullParameter((Object)c2, (String)"");
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                Intrinsics.checkNotNullParameter((Object)color2, (String)"");
                this.a = c2;
                this.b = string;
                this.c = f2;
                this.d = f3;
                this.e = f4;
                this.f = color;
                this.g = color2;
                this.h = f5;
            }

            public final com.monmmo.client.z.m.c a() {
                return this.a;
            }

            public final String b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }

            public final Color f() {
                return this.f;
            }

            public final Color g() {
                return this.g;
            }

            public final float h() {
                return this.h;
            }
        }

        public static final class j
        implements b {
            private final Color a;
            private final String b;
            private final float c;
            private final float d;
            private final float e;

            public j(Color color, String string, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                this.a = color;
                this.b = string;
                this.c = f2;
                this.d = f3;
                this.e = f4;
            }

            public final Color a() {
                return this.a;
            }

            public final String b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }
        }

        public static final class dgj
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;
            private final float f;

            public dgj(Color color, float f2, float f3, float f4, float f5, float f6) {
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                this.a = color;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
                this.f = f6;
            }

            public final Color a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }

            public final float f() {
                return this.f;
            }
        }

        public static final class dgk
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;
            private final float f;
            private final float g;

            public dgk(Color color, float f2, float f3, float f4, float f5, float f6, float f7) {
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                this.a = color;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
                this.f = f6;
                this.g = f7;
            }

            public final Color a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }

            public final float e() {
                return this.e;
            }

            public final float f() {
                return this.f;
            }

            public final float g() {
                return this.g;
            }
        }

        public static final class dgm
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;

            public dgm(Color color, float f2, float f3, float f4) {
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                this.a = color;
                this.b = f2;
                this.c = f3;
                this.d = f4;
            }

            public final Color a() {
                return this.a;
            }

            public final float b() {
                return this.b;
            }

            public final float c() {
                return this.c;
            }

            public final float d() {
                return this.d;
            }
        }
    }
}

