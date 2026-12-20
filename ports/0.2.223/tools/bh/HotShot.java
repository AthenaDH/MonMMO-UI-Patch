import com.badlogic.gdx.*;
import com.badlogic.gdx.backends.lwjgl3.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.File;
import java.lang.reflect.*;

/** Renders the Dark Glass hotbar plates (DarkGlassHotbar.slot/grip) offscreen. */
public class HotShot extends ApplicationAdapter {
    static String out, baked;
    public static void main(String[] a) {
        out = a[0]; baked = a[1];
        Lwjgl3ApplicationConfiguration c = new Lwjgl3ApplicationConfiguration();
        c.setWindowedMode(640, 480); c.setInitialVisible(false);
        new Lwjgl3Application(new HotShot(), c);
    }
    static Class<?> C(String n) throws Exception { return Class.forName("com.monmmo.client." + n); }
    public void create() {
        try { run(); } catch (Throwable t) { t.printStackTrace(); }
        Gdx.app.exit();
    }
    void run() throws Exception {
        Class<?> L = C("z.l"), A = C("z.l.a"), H = C("z.DarkGlassHotbar"), M = C("z.m");
        Object m = M.getConstructor(File.class).newInstance(new File(baked, "ui"));
        Texture icon = (Texture) M.getMethod("a", int.class, boolean.class).invoke(m, 25, false);
        int W = 960, Ht = 130; float s = 2.5f;
        SpriteBatch sb = new SpriteBatch(); ShapeRenderer sr = new ShapeRenderer(); BitmapFont font = new BitmapFont();
        FrameBuffer fb = new FrameBuffer(Pixmap.Format.RGBA8888, W, Ht, false);
        fb.begin();
        ScreenUtils.clear(0.30f, 0.52f, 0.33f, 1f);
        Object l = L.getConstructor(BitmapFont.class).newInstance(font);
        OrthographicCamera cam = new OrthographicCamera(W, Ht); cam.setToOrtho(false, W, Ht); cam.update();
        Constructor<?> ac = A.getConstructor(float.class, float.class, float.class, float.class);
        Method slot = H.getMethod("slot", L, A, boolean.class, boolean.class), grip = H.getMethod("grip", L, A, float.class, boolean.class, boolean.class);
        Method text = L.getMethod("a", Color.class, String.class, float.class, float.class, float.class);
        Method tex = L.getMethod("b", Texture.class, float.class, float.class, float.class, float.class);
        float sz = 34 * s, y = 15, x = 20;
        grip.invoke(null, l, ac.newInstance(x, y, 10 * s, sz), s, false, false);
        x += 10 * s + 4 * s;
        for (int i = 0; i < 9; i++) {
            boolean filled = i == 0 || i == 3, hl = i == 3;
            slot.invoke(null, l, ac.newInstance(x, y, sz, sz), !filled, hl);
            if (filled && icon != null) tex.invoke(l, icon, x + (sz - 24 * s) / 2, y + (sz - 24 * s) / 2, 24 * s, 24 * s);
            text.invoke(l, filled ? new Color(0xBD9AFFFF) : new Color(0.92f, 0.93f, 0.96f, 0.55f), String.valueOf(i + 1), x + 3 * s, y + sz - 3 * s, 1.5f);
            x += sz + 4 * s;
        }
        L.getMethod("a", ShapeRenderer.class, SpriteBatch.class, OrthographicCamera.class).invoke(l, sr, sb, cam);
        Pixmap p = Pixmap.createFromFrameBuffer(0, 0, W, Ht);
        fb.end();
        PixmapIO.writePNG(Gdx.files.absolute(out), p, 0, true);
        System.out.println("hotbar shot written");
    }
}
