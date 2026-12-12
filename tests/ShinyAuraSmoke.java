import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.File;
import java.lang.reflect.Method;

/**
 * Loads a (mini) battle bake through the client's own battle-asset class (z/b/d) and draws each
 * species' normal and shiny battler side by side, the way the battle screen sizes them:
 * geometry from d.a(dex, front, anim, shiny) (opaque bounds), scale from cz.a(opaqueH, cellH, src, front).
 * Usage: ShinyAuraSmoke <bakedUiDir> <out.png> dex[,dex...]
 */
public final class ShinyAuraSmoke extends ApplicationAdapter {
    final String ui, out; final int[] dex; Throwable failure;
    ShinyAuraSmoke(String ui, String out, int[] dex) { this.ui = ui; this.out = out; this.dex = dex; }

    public static void main(String[] a) {
        String[] ds = a[2].split(",");
        int[] dex = new int[ds.length];
        for (int i = 0; i < ds.length; i++) dex[i] = Integer.parseInt(ds[i]);
        Lwjgl3ApplicationConfiguration c = new Lwjgl3ApplicationConfiguration();
        int W = 4 * 260 + 20, H = dex.length * 270 + 20;
        c.setWindowedMode(W, H); c.disableAudio(true);
        ShinyAuraSmoke app = new ShinyAuraSmoke(a[0], a[1], dex);
        new Lwjgl3Application(app, c);
        if (app.failure != null) { app.failure.printStackTrace(); System.exit(1); }
        System.out.println("SHINY_AURA_SMOKE_OK " + a[1]);
    }

    static Object call(Object t, String name, Object... args) throws Exception {
        for (Method m : t.getClass().getMethods()) {
            if (!m.getName().equals(name) || m.getParameterCount() != args.length) continue;
            Class<?>[] p = m.getParameterTypes(); boolean ok = true;
            for (int i = 0; i < p.length && ok; i++) {
                Object v = args[i];
                if (p[i] == int.class) ok = v instanceof Integer;
                else if (p[i] == boolean.class) ok = v instanceof Boolean;
                else if (p[i] == float.class) ok = v instanceof Float;
                else ok = v == null || p[i].isInstance(v);
            }
            if (ok) return m.invoke(t, args);
        }
        throw new NoSuchMethodException(name);
    }
    static int gi(Object o, String m) throws Exception { return (Integer) o.getClass().getMethod(m).invoke(o); }

    @Override public void create() {
        try {
            File tmp = new File(System.getProperty("java.io.tmpdir"), "shiny-smoke-empty"); tmp.mkdirs();
            Class<?> dT = Class.forName("com.monmmo.client.z.b.d");
            Object d = dT.getConstructor(File.class, File.class, File.class, File.class)
                    .newInstance(new File(ui), tmp, tmp, tmp);
            Object cz = Class.forName("com.monmmo.client.z.b.cz").getField("a").get(null);
            SpriteBatch batch = new SpriteBatch();
            BitmapFont font = new BitmapFont();
            int W = Gdx.graphics.getBackBufferWidth(), H = Gdx.graphics.getBackBufferHeight();
            batch.getProjectionMatrix().setToOrtho2D(0, 0, W, H);
            ScreenUtils.clear(0.10f, 0.11f, 0.16f, 1f);
            batch.begin();
            for (int r = 0; r < dex.length; r++) {
                int n = dex[r];
                Object e = call(d, "a", n);
                float baseY = H - 20 - (r + 1) * 270 + 30;
                int col = 0;
                for (boolean front : new boolean[]{true, false}) for (boolean shiny : new boolean[]{false, true}) {
                    Object c = call(d, "b", n, shiny, !front, false);           // anim (texture + meta) or null
                    Object cq = call(d, "a", n, front, c != null, shiny);       // opaque bounds
                    Texture tex; int cellW, cellH, cells = 1, perRow = 1;
                    if (c != null) {
                        tex = (Texture) call(c, "a"); Object meta = call(c, "b");
                        cells = gi(meta, "b"); cellW = gi(meta, "c"); cellH = gi(meta, "d"); perRow = Math.max(1, gi(meta, "e"));
                    } else {
                        tex = (Texture) (front ? call(d, "a", n, shiny) : call(d, "c", n, shiny));
                        cellW = tex.getWidth(); cellH = tex.getHeight();
                    }
                    int oh = gi(cq, "d") - gi(cq, "c") + 1, ow = gi(cq, "f") - gi(cq, "e") + 1;
                    String src = (String) (front ? call(e, "a") : call(e, "r"));
                    float s = (Float) call(cz, "a", oh, cellH, src, front);
                    float slot = 200f;                       // battler slot height in px
                    float drawOH = s * slot, k = drawOH / oh;
                    float x0 = 20 + col * 260 + 130 - ow * k / 2, y0 = baseY;
                    // map opaque box -> full cell (same as cz.a(rect, cq))
                    float fx = x0 - gi(cq, "e") * k, fy = y0 - (gi(cq, "b") - 1 - gi(cq, "d")) * k;
                    int cell = shiny && c != null ? Math.min(cells - 1, cells / 3) : 0;
                    TextureRegion reg = new TextureRegion(tex, (cell % perRow) * cellW, (cell / perRow) * cellH, cellW, cellH);
                    batch.draw(reg, fx, fy, cellW * k, cellH * k);
                    font.draw(batch, n + (front ? " front" : " back") + (shiny ? " SHINY" : "") + (c != null ? " anim " + cells : " still")
                            + "  src=" + src + " scale=" + String.format("%.2f", s), 20 + col * 260, baseY - 8);
                    col++;
                }
            }
            batch.end();
            Pixmap pm = Pixmap.createFromFrameBuffer(0, 0, W, H);
            PixmapIO.writePNG(Gdx.files.absolute(out), pm, 0, true);
        } catch (Throwable t) { failure = t; }
        Gdx.app.exit();
    }
}
