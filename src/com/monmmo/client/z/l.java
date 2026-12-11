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
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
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
import com.monmmo.client.z.b.az;
import com.monmmo.client.z.cd;
import com.monmmo.client.z.m.c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class l {
    public static final a a = new a(null);
    private BitmapFont b;
    private final ArrayList c;
    private final GlyphLayout d;
    private Texture e;
    private Color f;
    private final Color g;
    private boolean h;

    public l(BitmapFont bitmapFont) {
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        this.b = bitmapFont;
        this.c = new ArrayList();
        this.d = new GlyphLayout();
        this.g = new Color();
    }

    public final boolean a(BitmapFont bitmapFont) {
        Intrinsics.checkNotNullParameter((Object)bitmapFont, (String)"");
        if (this.b == bitmapFont) {
            return false;
        }
        this.b = bitmapFont;
        return true;
    }

    public final void a(com.monmmo.client.z.l.a a2, String string, boolean bl, boolean bl2, Color color, String string2) {
        Intrinsics.checkNotNullParameter((Object)a2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"");
        this.c.add(new b.a(a2, string, bl, bl2, color, string2));
    }

    public final void a(Color color) {
        this.f = color;
    }

    public final void a(boolean bl) {
        this.h = bl;
    }

    public final void a(Color color, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        this.c.add(new b.b_(color, f2, f3, f4, f5));
    }

    public final void a(Color color, Color color2, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        this.a(color2, f2 - f6, f3 - f6, f4 + (float)2 * f6, f5 + (float)2 * f6);
        this.a(color, f2, f3, f4, f5);
    }

    public static /* synthetic */ void a(l l2, Color color, Color color2, float f2, float f3, float f4, float f5, float f6, int n, Object object) {
        if ((n & 0x40) != 0) {
            f6 = 2.0f;
        }
        l2.a(color, color2, f2, f3, f4, f5, f6);
    }

    public final void a(Texture texture, float f2, float f3, float f4, float f5) {
        if (texture != null) {
            this.c.add(new b.e(texture, f2, f3, f4, f5));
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
            this.c.add(new b.g(textureRegion, f2, f3, f4, f5, null, 32, null));
        }
    }

    public final void a(TextureRegion textureRegion, float f2, float f3, float f4, float f5, Color color) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (textureRegion != null) {
            this.c.add(new b.g(textureRegion, f2, f3, f4, f5, color));
        }
    }

    public final void a(NinePatch ninePatch, float f2, float f3, float f4, float f5) {
        if (ninePatch != null) {
            this.c.add(new b.f(ninePatch, f2, f3, f4, f5));
        }
    }

    public final void a(Color color, float f2, float f3, float f4, float f5, float f6) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (f4 <= 0.0f || f5 <= 0.0f) {
            return;
        }
        this.c.add(new b.j(new Color(color), f2, f3, f4, f5, f6));
    }

    public final void a(Color color, Color color2, float f2, float f3, float f4, float f5, float f6, float f7) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        if (f4 <= 0.0f || f5 <= 0.0f) {
            return;
        }
        this.c.add(new b.j(new Color(color), f2, f3, f4, f5, f6));
        this.c.add(new b.k(new Color(color2), f2, f3, f4, f5, f6, f7));
    }

    public final void c(Color color, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        if (f4 <= 0.0f) {
            return;
        }
        this.c.add(new b.m(new Color(color), f2, f3, f4));
    }

    public final void a(Function1 function1) {
        Intrinsics.checkNotNullParameter((Object)function1, (String)"");
        ((Collection)this.c).add(new b.c(function1));
    }

    public final void b(Color color, float f2, float f3, float f4, float f5) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        this.c.add(new b.d(color, f2, f3, f4, f5));
    }

    public final void a(Color color, String string, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.c.add(new b.i(color, string, f2, f3, f4));
    }

    public static /* synthetic */ void a(l l2, Color color, String string, float f2, float f3, float f4, int n, Object object) {
        if ((n & 0x10) != 0) {
            f4 = 1.2f;
        }
        l2.a(color, string, f2, f3, f4);
    }

    public final void a(c c2, String string, float f2, float f3, float f4, Color color, Color color2, float f5) {
        Intrinsics.checkNotNullParameter((Object)c2, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)color2, (String)"");
        this.c.add(new b.h(c2, string, f2, f3, f4, new Color(color), new Color(color2), f5));
    }

    public final void b(Color color, String string, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter((Object)color, (String)"");
        Intrinsics.checkNotNullParameter((Object)string, (String)"");
        this.a(color, string, f2 - this.a(string, f4), f3, f4);
    }

    public static /* synthetic */ void b(l l2, Color color, String string, float f2, float f3, float f4, int n, Object object) {
        if ((n & 0x10) != 0) {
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

    public static /* synthetic */ String a(l l2, String string, float f2, float f3, int n, Object object) {
        if ((n & 4) != 0) {
            f3 = 1.2f;
        }
        return l2.a(string, f2, f3);
    }

    public final void a(ShapeRenderer shapeRenderer, SpriteBatch spriteBatch, OrthographicCamera orthographicCamera) {
        Intrinsics.checkNotNullParameter((Object)shapeRenderer, (String)"");
        Intrinsics.checkNotNullParameter((Object)spriteBatch, (String)"");
        Intrinsics.checkNotNullParameter((Object)orthographicCamera, (String)"");
        com.monmmo.client.z.g.EncounterTracker.pollActiveBattle();
        shapeRenderer.setProjectionMatrix(orthographicCamera.combined);
        spriteBatch.setProjectionMatrix(orthographicCamera.combined);
        int mode = 0; // 0 = none, 1 = shapeRenderer, 2 = spriteBatch
        Iterator iterator = this.c.iterator();
        Intrinsics.checkNotNullExpressionValue(iterator, (String)"");
        while (iterator.hasNext()) {
            Object e2 = iterator.next();
            Intrinsics.checkNotNullExpressionValue(e2, (String)"");
            b object = (b)e2;
            boolean isShape = (object instanceof b.b_) || (object instanceof b.d) || (object instanceof b.j) || (object instanceof b.k) || (object instanceof b.m);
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
                if (object instanceof b.b_) {
                    shapeRenderer.setColor(((b.b_)object).a());
                    shapeRenderer.rect(((b.b_)object).b(), ((b.b_)object).c(), ((b.b_)object).d(), ((b.b_)object).e());
                } else if (object instanceof b.d) {
                    shapeRenderer.setColor(((b.d)object).a());
                    shapeRenderer.rect(((b.d)object).b(), ((b.d)object).c(), ((b.d)object).d(), ((b.d)object).e());
                } else if (object instanceof b.j) {
                    b.j j2 = (b.j)object;
                    l.a(shapeRenderer, j2.a(), j2.b(), j2.c(), j2.d(), j2.e(), j2.f());
                } else if (object instanceof b.k) {
                    b.k k2 = (b.k)object;
                    l.b(shapeRenderer, k2.a(), k2.b(), k2.c(), k2.d(), k2.e(), k2.f(), k2.g());
                } else if (object instanceof b.m) {
                    b.m m2 = (b.m)object;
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
            if (object instanceof b.e) {
                spriteBatch.draw(((b.e)object).a(), ((b.e)object).b(), ((b.e)object).c(), ((b.e)object).d(), ((b.e)object).e());
            } else if (object instanceof b.g) {
                Color colorTint = ((b.g)object).f();
                if (colorTint != null) {
                    spriteBatch.setColor(colorTint);
                }
                spriteBatch.draw(((b.g)object).a(), ((b.g)object).b(), ((b.g)object).c(), ((b.g)object).d(), ((b.g)object).e());
                if (colorTint != null) {
                    spriteBatch.setColor(Color.WHITE);
                }
            } else if (object instanceof b.f) {
                Color colorTint = this.f;
                if (colorTint == null) {
                    ((b.f)object).a().draw((Batch)spriteBatch, ((b.f)object).b(), ((b.f)object).c(), ((b.f)object).d(), ((b.f)object).e());
                } else {
                    Color color = this.g.set(((b.f)object).a().getColor());
                    ((b.f)object).a().setColor(colorTint);
                    ((b.f)object).a().draw((Batch)spriteBatch, ((b.f)object).b(), ((b.f)object).c(), ((b.f)object).d(), ((b.f)object).e());
                    ((b.f)object).a().setColor(color);
                }
            } else if (object instanceof b.i) {
                this.b.getData().setScale(((b.i)object).e());
                this.b.setColor(((b.i)object).a());
                this.b.draw((Batch)spriteBatch, (CharSequence)((b.i)object).b(), ((b.i)object).c(), ((b.i)object).d());
            } else if (object instanceof b.h) {
                com.monmmo.client.z.m.c.a(((b.h)object).a(), spriteBatch, ((b.h)object).b(), ((b.h)object).c(), ((b.h)object).d(), ((b.h)object).e(), ((b.h)object).f(), ((b.h)object).g(), false, null, null, ((b.h)object).h(), 896, null);
            } else if (object instanceof b.a) {
                az.a(new az(spriteBatch, this.b(), this.b, null, 256.0f, 192.0f), ((b.a)object).a(), ((b.a)object).b(), ((b.a)object).c(), ((b.a)object).d(), ((b.a)object).e(), ((b.a)object).f(), null, 64, null);
                spriteBatch.setColor(Color.WHITE);
            } else if (object instanceof b.c) {
                ((b.c)object).a().invoke((Object)spriteBatch);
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

    private final Texture b() {
        Texture texture = this.e;
        if (texture == null) {
            Texture texture2;
            l l2 = this;
            boolean bl = false;
            Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            pixmap.setColor(Color.WHITE);
            pixmap.fill();
            Texture texture3 = texture2 = new Texture(pixmap);
            boolean bl2 = false;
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

    private static final void a(ShapeRenderer shapeRenderer, Color color, float f2, float f3, float f4, float f5, float f6) {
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

    private static final void b(ShapeRenderer shapeRenderer, Color color, float f2, float f3, float f4, float f5, float f6, float f7) {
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
            l.a(shapeRenderer, f2 + f9, f3 + f9, f11, 180.0f, 270.0f, f8);
            l.a(shapeRenderer, f2 + f4 - f9, f3 + f9, f11, 270.0f, 360.0f, f8);
            l.a(shapeRenderer, f2 + f4 - f9, f3 + f5 - f9, f11, 0.0f, 90.0f, f8);
            l.a(shapeRenderer, f2 + f9, f3 + f5 - f9, f11, 90.0f, 180.0f, f8);
        }
    }

    private static final void a(ShapeRenderer shapeRenderer, float f2, float f3, float f4, float f5, float f6, float f7) {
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
            private final com.monmmo.client.z.l.a a;
            private final String b;
            private final boolean c;
            private final boolean d;
            private final Color e;
            private final String f;

            public a(com.monmmo.client.z.l.a a2, String string, boolean bl, boolean bl2, Color color, String string2) {
                Intrinsics.checkNotNullParameter((Object)a2, (String)"");
                Intrinsics.checkNotNullParameter((Object)string, (String)"");
                Intrinsics.checkNotNullParameter((Object)color, (String)"");
                Intrinsics.checkNotNullParameter((Object)string2, (String)"");
                this.a = a2;
                this.b = string;
                this.c = bl;
                this.d = bl2;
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
                int n = this.a.hashCode();
                n = n * 31 + this.b.hashCode();
                n = n * 31 + Boolean.hashCode(this.c);
                n = n * 31 + Boolean.hashCode(this.d);
                n = n * 31 + this.e.hashCode();
                n = n * 31 + this.f.hashCode();
                return n;
            }

            public boolean equals(Object object) {
                if (this == object) {
                    return true;
                }
                if (!(object instanceof a)) {
                    return false;
                }
                a a2 = (a)object;
                if (!Intrinsics.areEqual((Object)this.a, (Object)a2.a)) {
                    return false;
                }
                if (!Intrinsics.areEqual((Object)this.b, (Object)a2.b)) {
                    return false;
                }
                if (this.c != a2.c) {
                    return false;
                }
                if (this.d != a2.d) {
                    return false;
                }
                if (!Intrinsics.areEqual((Object)this.e, (Object)a2.e)) {
                    return false;
                }
                return Intrinsics.areEqual((Object)this.f, (Object)a2.f);
            }
        }

        public static final class b_
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public b_(Color color, float f2, float f3, float f4, float f5) {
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

        public static final class c
        implements b {
            private final Function1 a;

            public c(Function1 function1) {
                Intrinsics.checkNotNullParameter((Object)function1, (String)"");
                this.a = function1;
            }

            public final Function1 a() {
                return this.a;
            }
        }

        public static final class d
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public d(Color color, float f2, float f3, float f4, float f5) {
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

        public static final class e
        implements b {
            private final Texture a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public e(Texture texture, float f2, float f3, float f4, float f5) {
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

        public static final class f
        implements b {
            private final NinePatch a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;

            public f(NinePatch ninePatch, float f2, float f3, float f4, float f5) {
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

        public static final class g
        implements b {
            private final TextureRegion a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;
            private final Color f;

            public g(TextureRegion textureRegion, float f2, float f3, float f4, float f5, Color color) {
                Intrinsics.checkNotNullParameter((Object)textureRegion, (String)"");
                this.a = textureRegion;
                this.b = f2;
                this.c = f3;
                this.d = f4;
                this.e = f5;
                this.f = color;
            }

            public /* synthetic */ g(TextureRegion textureRegion, float f2, float f3, float f4, float f5, Color color, int n, DefaultConstructorMarker defaultConstructorMarker) {
                if ((n & 0x20) != 0) {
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

        public static final class h
        implements b {
            private final com.monmmo.client.z.m.c a;
            private final String b;
            private final float c;
            private final float d;
            private final float e;
            private final Color f;
            private final Color g;
            private final float h;

            public h(com.monmmo.client.z.m.c c2, String string, float f2, float f3, float f4, Color color, Color color2, float f5) {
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

        public static final class i
        implements b {
            private final Color a;
            private final String b;
            private final float c;
            private final float d;
            private final float e;

            public i(Color color, String string, float f2, float f3, float f4) {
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

        public static final class j
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;
            private final float f;

            public j(Color color, float f2, float f3, float f4, float f5, float f6) {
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

        public static final class k
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;
            private final float e;
            private final float f;
            private final float g;

            public k(Color color, float f2, float f3, float f4, float f5, float f6, float f7) {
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

        public static final class m
        implements b {
            private final Color a;
            private final float b;
            private final float c;
            private final float d;

            public m(Color color, float f2, float f3, float f4) {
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
