import com.badlogic.gdx.*;
import com.badlogic.gdx.backends.lwjgl3.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.utils.ScreenUtils;
import java.lang.reflect.*;

/** Renders the battle command menu, move list and move details offscreen with the jar on the classpath. */
public class BattleShot extends ApplicationAdapter {
    static String out; static int W = 1280, H = 720;
    public static void main(String[] a) {
        out = a[0];
        Lwjgl3ApplicationConfiguration c = new Lwjgl3ApplicationConfiguration();
        c.setWindowedMode(W, H); c.setInitialVisible(false); c.setTitle("bh");
        new Lwjgl3Application(new BattleShot(), c);
    }
    static Class<?> C(String n) throws Exception { return Class.forName("com.monmmo.client.z." + n); }
    static Method M(Class<?> k, String n, Class<?>... p) throws Exception { Method m = k.getDeclaredMethod(n, p); m.setAccessible(true); return m; }
    public void create() {
        try { run(); } catch (Throwable t) { t.printStackTrace(); }
        Gdx.app.exit();
    }
    void run() throws Exception {
        Class<?> A = C("l.a"), DF = C("b.df"), DD = C("b.dd"), DE = C("b.de"), DEA = C("b.de$a");
        Constructor<?> rect = A.getConstructor(float.class, float.class, float.class, float.class);
        Object df = M(C("b.df$a"), "a").invoke(DF.getField("a").get(null));
        SpriteBatch sb = new SpriteBatch(); ShapeRenderer sr = new ShapeRenderer();
        Pixmap pm = new Pixmap(1, 1, Pixmap.Format.RGBA8888); pm.setColor(Color.WHITE); pm.fill(); Texture white = new Texture(pm);
        BitmapFont font = new BitmapFont();
        Object dd = DD.getConstructor(SpriteBatch.class, Texture.class, DF, BitmapFont.class, float.class, float.class).newInstance(sb, white, df, font, (float) W, (float) H);
        Object de = DE.getField("a").get(null);
        FrameBuffer fb = new FrameBuffer(Pixmap.Format.RGBA8888, W, H, false);
        String[][] cmds = {{"FIGHT", "Select your attack move."}, {"BAG", "Use an item."}, {"Pok\u00e9mon", "Switch current Pok\u00e9mon."}, {"RUN", "Escape from battle."}};
        for (int pass = 0; pass < 4; pass++) {
            fb.begin();
            ScreenUtils.clear(0.25f, 0.45f, 0.30f, 1f);
            com.badlogic.gdx.math.Matrix4 proj = new com.badlogic.gdx.math.Matrix4().setToOrtho2D(0, 0, W, H);
            sb.setProjectionMatrix(proj);
            Object panel = rect.newInstance(0f, 0f, (float) W, (float) H);
            M(DD, "a", A, float.class).invoke(dd, panel, 1f);
            float scale = (Float) M(DD, "b").invoke(dd);
            float t = (Float) M(DD, "a", float.class).invoke(dd, 1000f);
            sb.begin();
            if (pass == 0) {
                for (int i = 0; i < 4; i++) {
                    Object r = M(DE, "a", A, int.class, float.class, DF).invoke(de, panel, i, scale, df);
                    Object r2 = M(DD, "a", A, A, float.class).invoke(dd, r, panel, t);
                    M(DD, "a", A, String.class, String.class, boolean.class, boolean.class, float.class).invoke(dd, r2, cmds[i][0], cmds[i][1], i == 0, true, i == 0 ? 300f : -1f);
                }
            } else if (pass == 2 || pass == 3) {
                Class<?> facts = C("b.DarkGlassBattle");
                facts.getField("fakeWaitingMessage").set(null, pass == 3 ? "Waiting for other player" : null);
                facts.getField("fakeTurn").setInt(null, pass == 3 ? 1 : 0);
                Method box = M(DD, "a", boolean.class, float.class, String.class, int.class, float.class, int.class, int.class, String.class, Float.class, boolean.class, int.class, Texture.class, java.util.List.class, boolean.class, int.class);
                java.util.List<Object> party = java.util.Collections.emptyList();
                Object r1 = box.invoke(dd, false, 1f, "Hoothoot", 3, 9f, 9, 15, "", null, false, 2, null, party, pass == 3, 0);
                Object r2 = box.invoke(dd, true, 1f, "Totodile", 5, 3f, 3, 25, "PSN", 0.7f, true, 1, null, party, false, 0);
                System.out.println("boxes " + r1 + " " + r2);
            } else {
                String[] mv = {"Scratch", "Leer", "Water Gun", "-"};
                String[] ty = {"normal", "normal", "water", null};
                Class<?> DKA = C("b.dk$a");
                Method mm = M(DD, "a", A, String.class, String.class, boolean.class, boolean.class, Color.class, float.class, DKA, String.class, Color.class);
                for (int i = 0; i < 4; i++) {
                    Object r = M(DE, "b", A, int.class, float.class, DF).invoke(de, panel, i, scale, df);
                    mm.invoke(dd, r, mv[i], i < 3 ? "PP: 34 / 35" : "PP: - / -", i == 0, i < 3, null, i == 0 ? 300f : -1f, null, ty[i], null);
                }
                Object info = M(DE, "a", A, float.class, DF, float.class).invoke(de, M(DD, "a").invoke(dd), scale, df, 0f);
                Object info2 = M(DE, "e", A, float.class, DF).invoke(de, info, scale, df);
                M(DD, "a", A, String.class, String.class, String.class, Integer.class, Integer.class, Integer.class, String.class, String.class)
                    .invoke(dd, info2, "Scratch", "normal", "physical", 40, 100, 0, "Scratches the foe with sharp claws.", "Back");
            }
            sb.end();
            Pixmap p = Pixmap.createFromFrameBuffer(0, 0, W, H);
            fb.end();
            PixmapIO.writePNG(Gdx.files.absolute(out + "-" + (pass == 0 ? "cmd" : pass == 1 ? "moves" : pass == 2 ? "boxes" : "duel") + ".png"), p, 0, true);
            p.dispose();
        }
        System.out.println("shots written");
    }
}
