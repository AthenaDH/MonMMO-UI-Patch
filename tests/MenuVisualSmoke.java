import com.badlogic.gdx.*;
import com.badlogic.gdx.backends.lwjgl3.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.File;
import java.lang.reflect.*;
import java.util.*;

/** Offline menu rendering against client 0.2.223. Never connects or writes game preferences. */
public final class MenuVisualSmoke extends ApplicationAdapter {
    static String out, baked;
    static boolean failed;
    SpriteBatch batch;
    ShapeRenderer shapes;
    BitmapFont font;
    interface Draw { void run(Object drawer) throws Exception; }
    static Class<?> c(String name) throws Exception { return Class.forName("com.monmmo.client." + name); }
    static Method method(Class<?> type, String name, Class<?>... args) throws Exception {
        Method m = type.getDeclaredMethod(name, args); m.setAccessible(true); return m;
    }
    static void field(Class<?> type, String name, Object value) throws Exception {
        Field f = type.getDeclaredField(name); f.setAccessible(true); f.set(null, value);
    }
    static void ifield(Object target, String name, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(name); f.setAccessible(true); f.set(target, value);
    }
    public static void main(String[] args) {
        out = args[0]; baked = args[1];
        Lwjgl3ApplicationConfiguration cfg = new Lwjgl3ApplicationConfiguration();
        cfg.setWindowedMode(640, 480); cfg.setInitialVisible(false); cfg.setTitle("Menu smoke");
        new Lwjgl3Application(new MenuVisualSmoke(), cfg);
        if (failed) throw new IllegalStateException("A menu render failed; inspect the preceding exception");
    }
    public void create() {
        batch = new SpriteBatch(); shapes = new ShapeRenderer(); font = new BitmapFont();
        try { tracker(); } catch (Throwable ex) { failed = true; ex.printStackTrace(); }
        try { dex(); } catch (Throwable ex) { failed = true; ex.printStackTrace(); }
        Gdx.app.exit();
    }
    void shot(String name, Draw draw) throws Exception {
        int w = 1280, h = 800;
        FrameBuffer fb = new FrameBuffer(Pixmap.Format.RGBA8888, w, h, false);
        fb.begin(); ScreenUtils.clear(0.30f, 0.49f, 0.37f, 1f);
        OrthographicCamera cam = new OrthographicCamera(); cam.setToOrtho(false, w, h); cam.update();
        Object drawer = c("z.l").getConstructor(BitmapFont.class).newInstance(font);
        draw.run(drawer);
        c("z.l").getMethod("a", ShapeRenderer.class, SpriteBatch.class, OrthographicCamera.class).invoke(drawer, shapes, batch, cam);
        Pixmap pix = Pixmap.createFromFrameBuffer(0, 0, w, h);
        fb.end(); PixmapIO.writePNG(Gdx.files.absolute(out + "-" + name + ".png"), pix, 0, true);
        pix.dispose(); fb.dispose(); System.out.println("Rendered " + name);
    }
    void tracker() throws Exception {
        Class<?> t = c("z.g.EncounterTracker");
        field(t, "loaded", true);
        field(t, "totalEncounters", 2969);
        field(t, "shinyRate", 4096);
        field(t, "lastShinySpeciesId", 130);
        field(t, "lastShinyName", "Gyarados");
        field(t, "lastShinyAtTotal", 2796);
        Field stats = t.getDeclaredField("speciesMap"); stats.setAccessible(true);
        Map map = (Map)stats.get(null);
        Class<?> st = c("z.g.EncounterTracker$SpeciesStat");
        Constructor<?> ctor = st.getDeclaredConstructor(int.class, String.class, int.class); ctor.setAccessible(true);
        String[] names = {"Raticate", "Nidoran M", "Nidoran F", "Tentacool", "Rattata"};
        int[] ids = {20, 32, 29, 72, 19}, counts = {276, 265, 257, 245, 209};
        for (int i = 0; i < ids.length; ++i) map.put(ids[i], ctor.newInstance(ids[i], names[i], counts[i]));
        shot("tracker", l -> method(t, "renderTrackerWindow", c("z.l"), float.class, float.class, float.class, float.class, float.class).invoke(null, l, 1f, 1280f, 800f, -1f, -1f));
    }
    void dex() throws Exception {
        Object data = c("z.m").getConstructor(File.class).newInstance(new File(baked, "ui"));
        Object catalog = c("ab.cs").getConstructor().newInstance();
        Method mark = c("ab.cs").getMethod("a", int.class, int.class, boolean.class);
        for (int id = 1; id <= 213; id++) mark.invoke(catalog, 0, id, true);
        for (int id = 53; id <= 106; id++) mark.invoke(catalog, 2, id, true);
        Object theme = c("z.bs").getConstructor().newInstance();
        Object state = c("z.e.d").getConstructor().newInstance();
        Class<?> f3 = Class.forName("kotlin.jvm.functions.Function3");
        Class<?> f1 = Class.forName("kotlin.jvm.functions.Function1");
        Class<?> f4 = Class.forName("kotlin.jvm.functions.Function4");
        Object function3 = Proxy.newProxyInstance(getClass().getClassLoader(), new Class<?>[]{f3}, (p, m, a) -> null);
        Object function4 = Proxy.newProxyInstance(getClass().getClassLoader(), new Class<?>[]{f4}, (p, m, a) -> null);
        Object dex = c("z.g.o").getConstructor(c("ab.cs"), c("z.m"), c("z.bs"), c("z.e.d"), f3, f1, boolean.class, f4)
                .newInstance(catalog, data, theme, state, function3, null, false, function4);
        c("z.g.o").getMethod("a", int.class).invoke(dex, 1);
        Object groups = c("z.g.aq").getConstructor(List.class).newInstance(Collections.emptyList());
        Class<?> metrics = c("z.g.dd"), host = c("z.g.dw");
        Object metricFactory = metrics.getField("a").get(null);
        Object db = metricFactory.getClass().getMethod("a").invoke(metricFactory);
        Object context = host.getConstructor(c("z.g.aq"), metrics).newInstance(groups, db);
        Object area = c("z.l.a").getConstructor(float.class,float.class,float.class,float.class).newInstance(20f,20f,1240f,760f);
        shot("dex", l -> c("z.g.o").getMethod("a", c("z.l"), c("z.l.a"), host).invoke(dex, l, area, context));
    }
}
