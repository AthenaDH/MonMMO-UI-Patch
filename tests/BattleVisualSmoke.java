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
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * Renders the TestMMO battle chrome (cw/cx + skins/testmmo) with fake battle data and saves
 * screenshots, so the Dark Glass battle skin can be checked without logging in.
 * Run with the patch jar ahead of the client jar on the classpath (see build/battle_smoke.sh).
 * Usage: BattleVisualSmoke <outDir> [width height]
 */
public final class BattleVisualSmoke extends ApplicationAdapter {
    private final String outDir;
    private final int w, h;
    private Throwable failure;
    private int frame;

    BattleVisualSmoke(String outDir, int w, int h) { this.outDir = outDir; this.w = w; this.h = h; }

    public static void main(String[] args) {
        String out = args.length > 0 ? args[0] : ".";
        int w = args.length > 2 ? Integer.parseInt(args[1]) : 1280;
        int h = args.length > 2 ? Integer.parseInt(args[2]) : 720;
        Lwjgl3ApplicationConfiguration c = new Lwjgl3ApplicationConfiguration();
        c.setWindowedMode(w, h);
        c.disableAudio(true);
        c.setForegroundFPS(30);
        BattleVisualSmoke app = new BattleVisualSmoke(out, w, h);
        new Lwjgl3Application(app, c);
        if (app.failure != null) { app.failure.printStackTrace(); System.exit(1); }
        System.out.println("BATTLE_VISUAL_SMOKE_OK " + out);
    }

    private SpriteBatch batch;
    private Texture white;
    private BitmapFont font;
    private Object cy, cw, cx;
    private Class<?> rectT, cwT, cxT, cyT, ddA;

    @Override public void create() {
        try {
            batch = new SpriteBatch();
            Pixmap p = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
            p.setColor(Color.WHITE); p.fill();
            white = new Texture(p); p.dispose();
            font = new BitmapFont();
            cyT = Class.forName("com.monmmo.client.z.b.cy");
            Object cyCompanion = cyT.getField("a").get(null);
            cy = cyCompanion.getClass().getMethod("a").invoke(cyCompanion);
            System.out.println("skin problems: " + cyT.getMethod("a").invoke(cy));
            cwT = Class.forName("com.monmmo.client.z.b.cw");
            cxT = Class.forName("com.monmmo.client.z.b.cx");
            cx = cxT.getField("a").get(null);
            rectT = Class.forName("com.monmmo.client.z.l.a");
            ddA = Class.forName("com.monmmo.client.z.b.dd$a");
            Constructor<?> k = cwT.getConstructor(SpriteBatch.class, Texture.class, cyT, BitmapFont.class, float.class, float.class);
            cw = k.newInstance(batch, white, cy, font, (float) w, (float) h);
        } catch (Throwable t) { failure = t; Gdx.app.exit(); }
    }

    private Object rect(float x, float y, float ww, float hh) throws Exception {
        return rectT.getConstructor(float.class, float.class, float.class, float.class).newInstance(x, y, ww, hh);
    }

    private static Object call(Object target, Class<?> type, String name, Object... args) throws Exception {
        outer:
        for (Method m : type.getMethods()) {
            if (!m.getName().equals(name) || m.getParameterCount() != args.length) continue;
            Class<?>[] ps = m.getParameterTypes();
            for (int i = 0; i < ps.length; i++) {
                Object a = args[i];
                Class<?> pt = ps[i];
                if (a == null) { if (pt.isPrimitive()) continue outer; continue; }
                if (pt.isPrimitive()) {
                    if (pt == float.class && !(a instanceof Float)) continue outer;
                    if (pt == int.class && !(a instanceof Integer)) continue outer;
                    if (pt == boolean.class && !(a instanceof Boolean)) continue outer;
                } else if (!pt.isInstance(a)) continue outer;
            }
            if (java.lang.reflect.Modifier.isStatic(m.getModifiers())) continue;
            return m.invoke(target, args);
        }
        throw new NoSuchMethodException(type.getSimpleName() + "." + name + "/" + args.length + " " + Arrays.toString(args));
    }

    private Object touchRect() throws Exception {
        Object helper = Class.forName("com.monmmo.client.z.cd$a$c$a").getField("a").get(null);
        return helper.getClass().getMethod("a", float.class, float.class).invoke(helper, (float) w, (float) h);
    }

    /** Roughly where the live client puts its battle window (ui.battleWindow 70, 50 px from the top). */
    private Object battleRect() throws Exception {
        float bw = w * 0.69f, bh = h * 0.575f;
        return rect((w - bw) / 2f, h - h * 0.065f - bh, bw, bh);
    }

    private Texture tex(String name) {
        return new Texture(Gdx.files.classpath("skins/testmmo/" + name + ".png"));
    }

    private void bag(int mode) throws Exception {
        Class<?> arT = Class.forName("com.monmmo.client.z.b.ar");
        Object ar = arT.getField("a").get(null);
        Class<?> fontT = Class.forName("com.monmmo.client.z.b.ar$a");
        Object font = fontT.getConstructor(BitmapFont.class).newInstance(font());
        Class<?> asT = Class.forName("com.monmmo.client.z.b.as");
        Field uf = Class.forName("sun.misc.Unsafe").getDeclaredField("theUnsafe");
        uf.setAccessible(true);
        Object unsafe = uf.get(null);
        Object as = unsafe.getClass().getMethod("allocateInstance", Class.class).invoke(unsafe, asT);
        Class<?> itemT = Class.forName("com.monmmo.client.z.b.ar$b");
        Constructor<?> item = itemT.getConstructor(String.class, int.class, Texture.class);
        Class<?> modeT = Class.forName("com.monmmo.client.z.b.ar$f");
        Class<?> stateT = Class.forName("com.monmmo.client.z.b.ar$d");
        Constructor<?> state = null;
        for (Constructor<?> k : stateT.getConstructors()) if (k.getParameterCount() == 12) state = k;
        List<Object> labels = Arrays.asList(new kotlin.Pair<>("HP/PP", "Restore"), new kotlin.Pair<>("Status", "Restore"), new kotlin.Pair<>("Pok\u00e9", "Balls"), new kotlin.Pair<>("Battle", "Items"));
        List<Object> icons = Arrays.asList(tex("cmd-pokemon"), tex("cmd-bag"), tex("cmd-pokemon"), tex("cmd-fight"));
        List<Object> items = Arrays.asList(item.newInstance("Potion", 5, tex("cmd-bag")), item.newInstance("Super Potion", 2, tex("cmd-bag")), item.newInstance("Ether", 1, tex("cmd-bag")), item.newInstance("Full Restore", 3, tex("cmd-bag")));
        Object st;
        Object m = modeT.getEnumConstants()[mode];
        if (mode == 0) st = state.newInstance(m, "Choose a pocket.", labels, icons, Arrays.asList(true, true, true, false), items.get(0), Collections.emptyList(), 0, 1, null, "", 0);
        else if (mode == 1) st = state.newInstance(m, "Choose an item.", labels, icons, Arrays.asList(true, true, true, true), null, items, 0, 3, null, "", 1);
        else st = state.newInstance(m, "Use this item?", labels, icons, Arrays.asList(true, true, true, true), null, items, 0, 1, items.get(1), "Restores the HP of one Pok\u00e9mon by 60 points.", 0);
        Method draw = null;
        for (Method k : arT.getMethods()) if (k.getName().equals("a") && k.getParameterCount() == 6) draw = k;
        draw.invoke(ar, batch, white, as, font, battleRect(), st);
    }

    private void party(boolean menu, boolean field) throws Exception {
        Class<?> atT = Class.forName("com.monmmo.client.z.b.at");
        Object at = atT.getField("a").get(null);
        Object font = Class.forName("com.monmmo.client.z.b.ar$a").getConstructor(BitmapFont.class).newInstance(font());
        Class<?> monT = Class.forName("com.monmmo.client.z.b.t$b");
        Constructor<?> mon = null;
        for (Constructor<?> k : monT.getConstructors()) if (k.getParameterCount() == 11) mon = k;
        Texture sprite = tex("cmd-pokemon");
        List<Object> party = Arrays.asList(
            mon.newInstance("Krokorok", 33, 72, 93, 0, false, false, sprite, 0, null, false),
            mon.newInstance("Magnemite", 30, 61, 61, 0, false, false, sprite, -1, null, false),
            mon.newInstance("Growlithe", 31, 18, 84, 0x10, false, false, sprite, 0, null, false),
            mon.newInstance("Wingull", 28, 0, 66, 0, true, false, sprite, 1, null, false),
            mon.newInstance("Butterfree", 32, 40, 87, 7, false, false, sprite, 1, null, false));
        Object win = battleRect();
        Method draw = null, menuDraw = null;
        for (Method k : atT.getMethods()) {
            if (k.getName().equals("dgParty")) draw = k;
            if (k.getName().equals("dgMenu")) menuDraw = k;
        }
        if (field) {
            // overworld party (bm): centred 4:3 window, never docked, prompt in the header
            float fh = Math.min(h * 0.8f - 8.0f, 576.0f), fw = fh * 256.0f / 192.0f;
            Object fwin = rect((w - fw) / 2.0f, (h - fh) / 2.0f, fw, fh);
            for (Method k : atT.getMethods()) if (k.getName().equals("dgPartyAt")) draw = k;
            draw.invoke(at, batch, white, font, fwin, false, party, 0, "Choose a Pok\u00e9mon.", true, false, true);
            return;
        }
        draw.invoke(at, batch, white, font, win, party, 1, "Choose a Pok\u00e9mon.", true, true, true);
        if (menu) menuDraw.invoke(at, batch, white, font, win, "Send out Magnemite?", Arrays.asList("Switch", "Summary", "Back"), 0, true);
    }

    private BitmapFont font() { return font; }

    private float g(Object r, String n) throws Exception { return (Float) rectT.getMethod(n).invoke(r); }

    private Object eff(int i) { return ddA.getEnumConstants()[i]; }

    private void scene() {
        // Fake battlefield: sky gradient over sandy ground.
        for (int i = 0; i < h; i += 4) {
            float t = (float) i / h;
            if (t > 0.55f) batch.setColor(0.33f + 0.1f * t, 0.42f + 0.15f * t, 0.75f, 1f);
            else batch.setColor(0.62f + 0.2f * t, 0.52f + 0.2f * t, 0.45f + 0.15f * t, 1f);
            batch.draw(white, 0, i, w, 4);
        }
        batch.setColor(0.18f, 0.6f, 0.2f, 1f); batch.draw(white, w * 0.15f, h * 0.22f, w * 0.35f, h * 0.12f);
        batch.setColor(0.18f, 0.6f, 0.2f, 1f); batch.draw(white, w * 0.58f, h * 0.48f, w * 0.28f, h * 0.08f);
        batch.setColor(Color.WHITE);
    }

    @Override public void render() {
        if (failure != null) return;
        try {
            frame++;
            if (frame < 3) return;
            int shot = frame - 3; // 0 command, 1 moves, 2 battle text, 3 bag pockets, 4 bag items, 5 bag item
            if (shot > 8) { Gdx.app.exit(); return; }
            Gdx.gl.glClearColor(0, 0, 0, 1);
            Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);
            OrthographicCamera cam = new OrthographicCamera();
            cam.setToOrtho(false, w, h);
            batch.setProjectionMatrix(cam.combined);
            batch.begin();
            scene();
            Object win = rect(0, 0, w, h);
            Class<?> dgb = Class.forName("com.monmmo.client.z.b.DarkGlassBattle");
            dgb.getField("fakeOurs").set(null, Arrays.asList(0, 1, 0, 2, 3, 3));
            dgb.getField("fakeTheirs").set(null, Arrays.asList(0));
            dgb.getField("fakeTurn").set(null, 3);
            dgb.getField("fakeToNext").set(null, 1234);
            call(cw, cwT, "a", win, 2.0f);
            float s = (Float) call(cw, cwT, "b");
            // enemy + self boxes
            call(cw, cwT, "a", false, 1.0f, "Growlithe", 22, 60.0f, 60, 60, "PAR", null, true, 1, null, Collections.emptyList(), false, 0);
            call(cw, cwT, "a", true, 1.0f, "Krokorok *", 33, 72.0f, 72, 93, "BRN", Float.valueOf(0.12f), false, 1, null, Collections.emptyList(), false, 0);
            call(cw, cwT, "a", Arrays.asList(0, 0, 1, 3, 3, 3), (List) null);
            boolean moves = shot == 1;
            if (shot >= 6) {
                batch.end();
                party(shot == 7, shot == 8);
                batch.begin();
            } else if (shot >= 3) {
                batch.end();
                bag(shot - 3);
                batch.begin();
            } else if (shot == 2) {
                call(cw, cwT, "a", Arrays.asList("Krokorok used Sand Tomb!", "It's super effective!"), 1.0f, false, null, false);
            } else {
            Object panel = call(cw, cwT, "a", Collections.emptyList(), 1.0f, true, null, moves);
            if (!moves) {
                String[][] cmds = {{"FIGHT", "Select your attack move."}, {"BAG", "Use an item."}, {"Pokémon", "Switch current Pokémon."}, {"RUN", "Escape from battle."}};
                for (int i = 0; i < 4; i++) {
                    Object r = call(cx, cxT, "a", panel, i, s, cy);
                    call(cw, cwT, "a", r, cmds[i][0], cmds[i][1], i == 0, true, i == 0 ? 900.0f : -1.0f);
                }
            } else {
                String[][] mv = {{"Sand Tomb", "PP: 13 / 15", "ground"}, {"Crunch", "PP: 15 / 15", "dark"}, {"Dig", "PP: 10 / 10", "ground"}, {"Hone Claws", "PP: 15 / 15", "dark"}};
                int[] eff = {0, 1, 0, 4};
                for (int i = 0; i < 4; i++) {
                    Object r = call(cx, cxT, "b", panel, i, s, cy);
                    call(cw, cwT, "a", r, mv[i][0], mv[i][1], i == 0, true, null, i == 0 ? 900.0f : -1.0f, eff(eff[i]), mv[i][2], null);
                }
                if (!Boolean.getBoolean("smoke.noMega")) {
                    // Mega offered: the animated button sits left of Back and the info panel docks short of it.
                    Object megaR = call(cx, cxT, "d", call(cx, cxT, "a", win, s, cy, 1.0f), s, cy);
                    call(cw, cwT, "a", megaR, true, Boolean.getBoolean("smoke.megaArmed"), -1.0f, "");
                }
                Object tipAnchor = call(cx, cxT, "c", panel, 0, s, cy);
                call(cw, cwT, "a", tipAnchor, "Sand Tomb", "ground", "PP: 13 / 15", "physical", Integer.valueOf(35), Integer.valueOf(85), Integer.valueOf(0), "Traps and hurts the foe in quicksand for 4 or 5 turns.");
                Object panelFull = call(cx, cxT, "a", win, s, cy, 1.0f);
                Object back = call(cx, cxT, "c", panelFull, s, cy);
                call(cw, cwT, "c", back, -1.0f);
            }
            }
            batch.end();
            Pixmap pm = Pixmap.createFromFrameBuffer(0, 0, Gdx.graphics.getBackBufferWidth(), Gdx.graphics.getBackBufferHeight());
            Pixmap flipped = new Pixmap(pm.getWidth(), pm.getHeight(), Pixmap.Format.RGBA8888);
            for (int y = 0; y < pm.getHeight(); y++) flipped.drawPixmap(pm, 0, y, pm.getWidth(), 1, 0, pm.getHeight() - 1 - y, pm.getWidth(), 1);
            PixmapIO.writePNG(Gdx.files.absolute(outDir + "/battle-" + (shot == 8 ? "field-party" : shot >= 6 ? "party" + (shot - 6) : shot >= 3 ? "bag" + (shot - 3) : shot == 2 ? "text" : moves ? "moves" : "command") + "-" + w + ".png"), flipped, 6, false);
            pm.dispose(); flipped.dispose();
        } catch (Throwable t) { failure = t; Gdx.app.exit(); }
    }
}
