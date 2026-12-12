import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import com.badlogic.gdx.utils.ScreenUtils;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;

/**
 * Offscreen render of the Dark Glass Poké Mart (com.monmmo.client.z.g.bo) with stand-in shop data.
 * Uses reflection so it needs no shadow-package compile: run with the patch jar ahead of the client jar.
 *
 * java -cp patch.jar:client.jar:...:tests MartVisualSmoke <baked/ui dir> <out.png> <scenario> [width height]
 * scenario: buy | buy-poor | sell | confirm | empty
 */
public class MartVisualSmoke extends ApplicationAdapter {
    private final String bakedUi;
    private final String out;
    private final String scenario;
    private int frames;
    private Object renderer;
    private Object host;
    private Object db;
    private Object mart;
    private ShapeRenderer shapes;
    private SpriteBatch batch;
    private OrthographicCamera camera;
    private Texture backdrop;

    MartVisualSmoke(String bakedUi, String out, String scenario) {
        this.bakedUi = bakedUi;
        this.out = out;
        this.scenario = scenario;
    }

    static Class<?> cls(String n) throws Exception {
        return Class.forName(n);
    }

    static Object make(String n, Class<?>[] types, Object... args) throws Exception {
        Constructor<?> c = cls(n).getDeclaredConstructor(types);
        c.setAccessible(true);
        return c.newInstance(args);
    }

    static Object call(Object target, String name, Class<?>[] types, Object... args) throws Exception {
        Method m = target.getClass().getMethod(name, types);
        m.setAccessible(true);
        return m.invoke(target, args);
    }

    static void set(Object target, String field, Object value) throws Exception {
        Field f = target.getClass().getDeclaredField(field);
        f.setAccessible(true);
        f.set(target, value);
    }

    @Override
    public void create() {
        try {
            BitmapFont font = System.getProperty("mart.font") != null ? new BitmapFont(Gdx.files.classpath(System.getProperty("mart.font"))) : new BitmapFont();
            font.getRegion().getTexture().setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
            font.setUseIntegerPositions(false);
            renderer = make("com.monmmo.client.z.l", new Class<?>[]{BitmapFont.class}, font);
            db = make("com.monmmo.client.z.g.db", new Class<?>[]{});
            Object dock = make("com.monmmo.client.z.g.aq", new Class<?>[]{List.class}, new ArrayList<>());
            host = make("com.monmmo.client.z.g.dt", new Class<?>[]{cls("com.monmmo.client.z.g.aq"), cls("com.monmmo.client.z.g.db")}, dock, db);

            Object shop = make("com.monmmo.client.ab.he", new Class<?>[]{});
            List<Object> stock = new ArrayList<>();
            int[][] goods = {{5004, 200}, {5003, 600}, {5002, 1200}, {5017, 300}, {5026, 700}, {5025, 1500}, {5024, 2500}, {5018, 100}, {5022, 200}, {5027, 600}, {5028, 1500}, {5078, 550}, {5079, 350}};
            Class<?>[] five = {int.class, int.class, int.class, int.class, int.class};
            for (int[] g : goods) {
                stock.add(make("com.monmmo.client.ab.he$c", five, g[0], g[1], 1, 1, 32767));
            }
            set(shop, "b", Boolean.TRUE);
            set(shop, "d", stock);

            Object player = make("com.monmmo.client.z.l.an", new Class<?>[]{});
            set(player, "g", "buy-poor".equals(scenario) ? 650 : 3280);

            Object bag = make("com.monmmo.client.ab.gl", new Class<?>[]{});
            Class<?> u = cls("com.monmmo.client.ab.u");
            Class<?>[] four = {long.class, int.class, int.class, int.class};
            call(bag, "a", new Class<?>[]{u}, make("com.monmmo.client.ab.u", four, 1L, 5004, 12, 0));
            call(bag, "a", new Class<?>[]{u}, make("com.monmmo.client.ab.u", four, 2L, 5017, 3, 0));
            call(bag, "a", new Class<?>[]{u}, make("com.monmmo.client.ab.u", four, 3L, 5079, 5, 0));

            Object items = make("com.monmmo.client.z.m", new Class<?>[]{File.class}, new File(bakedUi));
            Object skin = make("com.monmmo.client.z.bs", new Class<?>[]{});
            Class<?> sinkType = cls("com.monmmo.client.z.j.d$a");
            Object sink = Proxy.newProxyInstance(sinkType.getClassLoader(), new Class<?>[]{sinkType}, (p, m, a) -> m.getReturnType() == boolean.class ? Boolean.FALSE : null);
            kotlin.jvm.functions.Function0<Object> clock = () -> System.nanoTime() / 1000000L;
            mart = make("com.monmmo.client.z.g.bo", new Class<?>[]{cls("com.monmmo.client.ab.he"), cls("com.monmmo.client.ab.gl"), cls("com.monmmo.client.z.l.an"), cls("com.monmmo.client.z.m"), cls("com.monmmo.client.z.bs"), sinkType, kotlin.jvm.functions.Function0.class}, shop, bag, player, items, skin, sink, clock);
            call(mart, "m", new Class<?>[]{});
            if ("sell".equals(scenario)) {
                call(mart, "w", new Class<?>[]{});
                call(mart, "e", new Class<?>[]{int.class}, 1);
                call(mart, "b", new Class<?>[]{int.class}, 1);
            } else if (!"empty".equals(scenario)) {
                call(mart, "e", new Class<?>[]{int.class}, "buy-poor".equals(scenario) ? 2 : 3);
                call(mart, "b", new Class<?>[]{int.class}, 2);
                if ("confirm".equals(scenario)) {
                    call(mart, "x", new Class<?>[]{});
                }
            }
            shapes = new ShapeRenderer();
            batch = new SpriteBatch();
            camera = new OrthographicCamera(Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
            camera.setToOrtho(false, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
            Pixmap bg = new Pixmap(2, 2, Pixmap.Format.RGBA8888);
            bg.setColor(0.42f, 0.55f, 0.66f, 1f);
            bg.fillRectangle(0, 0, 2, 1);
            bg.setColor(0.56f, 0.50f, 0.44f, 1f);
            bg.fillRectangle(0, 1, 2, 1);
            backdrop = new Texture(bg);
            backdrop.setFilter(Texture.TextureFilter.Linear, Texture.TextureFilter.Linear);
        } catch (Throwable t) {
            t.printStackTrace();
            System.exit(2);
        }
    }

    @Override
    public void render() {
        try {
            float w = Gdx.graphics.getBackBufferWidth();
            float h = Gdx.graphics.getBackBufferHeight();
            Gdx.gl.glClearColor(0.3f, 0.4f, 0.5f, 1f);
            Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
            batch.setProjectionMatrix(camera.combined);
            batch.begin();
            batch.draw(backdrop, 0, 0, w, h, 0.25f, 0.25f, 0.75f, 0.75f);
            batch.end();

            Class<?> rect = cls("com.monmmo.client.z.l.a");
            Class<?> lc = cls("com.monmmo.client.z.l");
            float ww = Math.min(820f, w - 40f);
            float wh = Math.min(580f, h - 40f);
            Object win = make("com.monmmo.client.z.l.a", new Class<?>[]{float.class, float.class, float.class, float.class}, (w - ww) / 2f, (h - wh) / 2f, ww, wh);
            call(renderer, "a", new Class<?>[]{Color.class, Color.class, float.class, float.class, float.class, float.class, float.class, float.class},
                new Color(0.082f, 0.098f, 0.180f, 0.92f), new Color(0.475f, 0.498f, 0.627f, 0.85f), (w - ww) / 2f, (h - wh) / 2f, ww, wh, 12f, 1.3f);
            Object bh = cls("com.monmmo.client.z.g.bh").getField("a").get(null);
            Object content = call(bh, "d", new Class<?>[]{rect, cls("com.monmmo.client.z.g.db")}, win, db);
            call(mart, "a", new Class<?>[]{lc, rect, cls("com.monmmo.client.z.g.dt")}, renderer, content, host);
            call(renderer, "a", new Class<?>[]{ShapeRenderer.class, SpriteBatch.class, OrthographicCamera.class}, shapes, batch, camera);
            if (++frames == 3) {
                Pixmap shot = Pixmap.createFromFrameBuffer(0, 0, (int)w, (int)h);
                Pixmap flipped = new Pixmap((int)w, (int)h, Pixmap.Format.RGBA8888);
                for (int y = 0; y < (int)h; y++) {
                    flipped.drawPixmap(shot, 0, y, (int)w, 1, 0, (int)h - 1 - y, (int)w, 1);
                }
                PixmapIO.writePNG(Gdx.files.absolute(out), flipped, 6, false);
                System.out.println("wrote " + out);
                Gdx.app.exit();
            }
        } catch (Throwable t) {
            t.printStackTrace();
            System.exit(3);
        }
    }

    public static void main(String[] args) {
        int width = args.length > 4 ? Integer.parseInt(args[3]) : 1280;
        int height = args.length > 4 ? Integer.parseInt(args[4]) : 720;
        Lwjgl3ApplicationConfiguration cfg = new Lwjgl3ApplicationConfiguration();
        cfg.setWindowedMode(width, height);
        cfg.setResizable(false);
        cfg.disableAudio(true);
        cfg.setTitle("mart smoke");
        new Lwjgl3Application(new MartVisualSmoke(args[0], args[1], args[2]), cfg);
    }
}
