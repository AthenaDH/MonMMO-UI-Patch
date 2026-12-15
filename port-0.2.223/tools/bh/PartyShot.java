import com.badlogic.gdx.*;
import com.badlogic.gdx.backends.lwjgl3.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.File;
import java.lang.reflect.*;
import java.util.*;

/** Renders the overworld party panel (z/g/cc) offscreen with a fake party. */
public class PartyShot extends ApplicationAdapter {
    static String out, baked;
    static final int[][] MONS = {
{148,34,87,5250,50692},
{610,35,89,0,57374},
{160,35,112,5243,36792},
{25,27,60,0,20930},
{169,35,115,5158,46466},
{136,32,100,5249,34352}
    };
    public static void main(String[] a) {
        out = a[0]; baked = a[1];
        Lwjgl3ApplicationConfiguration c = new Lwjgl3ApplicationConfiguration();
        c.setWindowedMode(1280, 720); c.setInitialVisible(false);
        new Lwjgl3Application(new PartyShot(), c);
    }
    static Class<?> C(String n) throws Exception { return Class.forName("com.monmmo.client." + n); }
    public void create() {
        try { run(); } catch (Throwable t) { t.printStackTrace(); }
        Gdx.app.exit();
    }
    void run() throws Exception {
        Class<?> M = C("z.m"), KC = C("ab.kc"), KB = C("ab.kb"), BS = C("z.bs"), BTA = C("z.bt$a"), FD = C("ab.fd"), DD = C("z.g.dd"), CC = C("z.g.cc");
        Object m = M.getConstructor(File.class).newInstance(new File(baked, "ui"));
        Constructor<?> kcc = null;
        for (Constructor<?> k : KC.getDeclaredConstructors()) if (k.getParameterCount() == 22) kcc = k;
        List<Object> party = new ArrayList<>();
        for (int i = 0; i < MONS.length; i++) {
            int[] r = MONS[i];
            party.add(kcc.newInstance((long) (100 + i), 1, i, r[0], 0, "", "Athena", r[1], r[2], 0, r[3], r[4], new ArrayList<>(), new int[]{0, 0, 0, 0, 0, 0}, new int[]{31, 31, 31, 31, 31, 31}, false, 0L, null, false, false, false, false));
        }
        Object kb = KB.getConstructor().newInstance();
        KB.getMethod("a", int.class, List.class).invoke(kb, 1, party);
        Object bta = Proxy.newProxyInstance(BTA.getClassLoader(), new Class<?>[]{BTA}, (p, mm, args) -> {
            if (mm.isDefault()) return InvocationHandler.invokeDefault(p, mm, args);
            Class<?> rt = mm.getReturnType();
            if (rt == boolean.class) return false;
            if (rt == float.class) return 0f;
            return null;
        });
        File fp = new File(out + "-followers.properties");
        java.nio.file.Files.writeString(fp.toPath(), "followers.mine=1\nfollowers.others=1\n");
        Object fd = FD.getConstructor(File.class).newInstance(fp);
        Constructor<?> ccc = null;
        for (Constructor<?> k : CC.getDeclaredConstructors()) if (k.getParameterCount() == 8) ccc = k;
        Object cc = ccc.newInstance(kb, m, BS.getConstructor().newInstance(), bta, fd, null, 0x20, null);
        CC.getMethod("a", boolean.class).invoke(cc, true);
        Class<?> F0 = Class.forName("kotlin.jvm.functions.Function0");
        Object gear = Proxy.newProxyInstance(F0.getClassLoader(), new Class<?>[]{F0}, (p, mm, args) -> { System.out.println("GEAR CLICKED"); return null; });
        CC.getMethod("a", F0).invoke(cc, gear);
        SpriteBatch sb = new SpriteBatch(); ShapeRenderer sr = new ShapeRenderer();
        BitmapFont font = new BitmapFont();
        int W = 1280, H = 720;
        OrthographicCamera cam = new OrthographicCamera(W, H); cam.setToOrtho(false, W, H); cam.update();
        Method draw = CC.getMethod("a", ShapeRenderer.class, SpriteBatch.class, BitmapFont.class, OrthographicCamera.class);
        FrameBuffer fb = new FrameBuffer(Pixmap.Format.RGBA8888, W, H, false);
        for (int pass = 0; pass < 3; pass++) {
            fb.begin();
            ScreenUtils.clear(0.36f, 0.52f, 0.38f, 1f);
            draw.invoke(cc, sr, sb, font, cam);
            if (pass == 2) {
                Pixmap px = Pixmap.createFromFrameBuffer(0, 0, W, H);
                PixmapIO.writePNG(Gdx.files.absolute(out + ".png"), px, 0, true);
                px.dispose();
            }
            fb.end();
        }
        // where is the gear? click it through the panel's input processor
        Object gearRect = null;
        for (Field f : CC.getDeclaredFields()) if (f.getName().equals("o")) { f.setAccessible(true); gearRect = f.get(cc); }
        System.out.println("gear rect " + gearRect);
        if (gearRect != null) {
            Class<?> A = gearRect.getClass();
            float gx = (Float) A.getMethod("a").invoke(gearRect) + (Float) A.getMethod("c").invoke(gearRect) / 2f;
            float gy = (Float) A.getMethod("b").invoke(gearRect) + (Float) A.getMethod("d").invoke(gearRect) / 2f;
            InputProcessor ip = null;
            for (Method mm : CC.getMethods()) if (mm.getReturnType() == InputProcessor.class && mm.getParameterCount() == 0) ip = (InputProcessor) mm.invoke(cc);
            System.out.println("touchDown at " + gx + "," + gy + " -> " + ip.touchDown((int) gx, (int) (H - gy), 0, 0));
        }
        System.out.println("party shot written");
    }
}
