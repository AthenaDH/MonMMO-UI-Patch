import com.badlogic.gdx.*;
import com.badlogic.gdx.backends.lwjgl3.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.File;
import java.lang.reflect.*;
import java.util.*;

/** Renders the in-battle summary and the Pokédex entry offscreen using the real game data folder. */
public class UiShot extends ApplicationAdapter {
    static String out, baked;
    public static void main(String[] a) {
        out = a[0]; baked = a[1];
        Lwjgl3ApplicationConfiguration c = new Lwjgl3ApplicationConfiguration();
        c.setWindowedMode(640, 480); c.setInitialVisible(false);
        new Lwjgl3Application(new UiShot(), c);
    }
    static Class<?> C(String n) throws Exception { return Class.forName("com.monmmo.client." + n); }
    public void create() {
        try { run(); } catch (Throwable t) { t.printStackTrace(); }
        Gdx.app.exit();
    }
    void shot(int W, int H, String name, Runnable draw) {
        FrameBuffer fb = new FrameBuffer(Pixmap.Format.RGBA8888, W, H, false);
        fb.begin();
        ScreenUtils.clear(0.32f, 0.5f, 0.36f, 1f);
        draw.run();
        Pixmap p = Pixmap.createFromFrameBuffer(0, 0, W, H);
        fb.end();
        PixmapIO.writePNG(Gdx.files.absolute(out + "-" + name + ".png"), p, 0, true);
        p.dispose(); fb.dispose();
    }
    void run() throws Exception {
        Class<?> L = C("z.l"), A = C("z.l.a"), M = C("z.m"), KC = C("ab.kc"), KB = C("ab.kc$b"), W = C("z.l.w"), WB = C("z.l.w$b");
        Object m = M.getConstructor(File.class).newInstance(new File(baked, "ui"));
        Constructor<?> kcc = null;
        for (Constructor<?> k : KC.getDeclaredConstructors()) if (k.getParameterCount() == 24) kcc = k;
        Object moves = Arrays.asList(KB.getConstructor(int.class, int.class).newInstance(10, 34), KB.getConstructor(int.class, int.class).newInstance(43, 30), KB.getConstructor(int.class, int.class).newInstance(55, 25));
        Object kc = kcc.newInstance(-1L, 1, 0, 158, 0, "", "Athena", 7, 3, 8, 0, 258, moves, new int[]{0, 2, 0, 0, 0, 4}, new int[]{15, 15, 15, 15, 15, 15}, false, 0L, null, false, false, false, false, 0x3E0000, null);
        SpriteBatch sb = new SpriteBatch(); ShapeRenderer sr = new ShapeRenderer();
        BitmapFont font = new BitmapFont();
        for (int[] sz : new int[][]{{480, 320}, {640, 360}}) {
            int Wd = sz[0], Ht = sz[1];
            shot(Wd, Ht, "summary-" + Wd, () -> {
                try {
                    Object l = L.getConstructor(BitmapFont.class).newInstance(font);
                    OrthographicCamera cam = new OrthographicCamera(Wd, Ht); cam.setToOrtho(false, Wd, Ht); cam.update();
                    Object area = A.getConstructor(float.class, float.class, float.class, float.class).newInstance(0f, 0f, (float) Wd, (float) Ht);
                    Object wa = W.getField("a").get(null);
                    W.getMethod("a", L, A, KC, M, WB).invoke(wa, l, area, kc, m, null);
                    L.getMethod("a", ShapeRenderer.class, SpriteBatch.class, OrthographicCamera.class).invoke(l, sr, sb, cam);
                } catch (Exception e) { e.printStackTrace(); }
            });
        }
        Class<?> AZ = C("z.b.az"), AZA = C("z.b.az$a");
        Object entry = AZA.getConstructor(int.class, int.class, String.class, String.class, String.class, String.class, String.class)
            .newInstance(163, 163, "Hoothoot", "Owl Pok\u00e9mon", "2'04\"", "46.7 lbs.", "It marks time precisely. Some countries consider it to be a wise friend, versed in the world's ways.");
        Method tex = M.getMethod("a", int.class, boolean.class);
        Texture sprite = (Texture) tex.invoke(m, 163, false);
        for (int[] sz : new int[][]{{1280, 720}, {800, 480}}) {
            int Wd = sz[0], Ht = sz[1];
            shot(Wd, Ht, "dex-" + Wd, () -> {
                try {
                    Object l = L.getConstructor(BitmapFont.class).newInstance(font);
                    OrthographicCamera cam = new OrthographicCamera(Wd, Ht); cam.setToOrtho(false, Wd, Ht); cam.update();
                    Object area = A.getConstructor(float.class, float.class, float.class, float.class).newInstance(0f, 0f, (float) Wd, (float) Ht);
                    AZ.getMethod("a", L, A, AZA, Texture.class, String.class).invoke(AZ.getField("a").get(null), l, area, entry, sprite, "A: Next");
                    L.getMethod("a", ShapeRenderer.class, SpriteBatch.class, OrthographicCamera.class).invoke(l, sr, sb, cam);
                } catch (Exception e) { e.printStackTrace(); }
            });
        }
        System.out.println("ui shots written");
    }
}
