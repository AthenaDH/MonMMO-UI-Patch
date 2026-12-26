package darkglass;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Faster NPC Text and Auto Talk: text types quickly, each page stays for a moment, then it continues by itself.
 * The box itself is left to the game: the server holds the player until it closes the talk, so it stays until then.
 * Called every frame. Reflection, because the client has a class and a package with the same name (af).
 */
public final class FastText {
    static final float CHARS_PER_SECOND = 160f, PAGE_PAUSE = 0.5f;
    /** Set by the tests; 0 = real time. */
    public static long testNanos;

    private static Field dialogue, page, typed, index;
    private static Method done, answered, kind, layout, length, setTyped, setAge, setChoice, press, skip, talk;
    private static Object confirm;
    private static Object lastPage;
    private static int lastIndex;
    private static long last;
    private static float shown;
    private static boolean broken;

    private static Method method(Class<?> c, String name, Class<?>... args) throws ReflectiveOperationException {
        Method m = c.getMethod(name, args);
        m.setAccessible(true);
        return m;
    }

    private static Field field(Class<?> c, String name) throws ReflectiveOperationException {
        Field f = c.getDeclaredField(name);
        f.setAccessible(true);
        return f;
    }

    private static void lookUp(Class<?> game) throws ReflectiveOperationException {
        String p = "com.monmmo.client.";
        ClassLoader l = game.getClassLoader();
        Class<?> box = Class.forName(p + "af.cw", false, l), pg = Class.forName(p + "af.cw$c", false, l), hud = Class.forName(p + "af.h.HudLayout", true, l);
        Class<?> button = Class.forName("com.monmmo.d.a", true, l);
        page = field(box, "l");
        typed = field(pg, "w");
        index = field(pg, "v");
        done = method(pg, "E");
        answered = method(pg, "A");
        kind = method(pg, "b");
        layout = method(pg, "D");
        length = method(layout.getReturnType(), "c");
        setTyped = method(pg, "a", float.class);
        setAge = method(pg, "b", float.class);
        setChoice = method(pg, "b", int.class);
        press = method(box, "a", button);
        confirm = field(button, "e").get(null);
        skip = method(hud, "isInstantDialogue");
        talk = method(hud, "isAutoTalk");
        dialogue = field(game, "jM");
    }

    public static void poll(Object game) {
        PatchUsers.tick(game);
        if (broken || game == null) {
            return;
        }
        try {
            if (dialogue == null) {
                lookUp(game.getClass());
            }
            boolean auto = (Boolean) talk.invoke(null);
            Object box = auto || (Boolean) skip.invoke(null) ? dialogue.get(game) : null;
            Object p = box == null ? null : page.get(box);
            long now = testNanos != 0L ? testNanos : System.nanoTime();
            float dt = Math.min((now - last) / 1e9f, 0.1f);
            last = now;
            if (p == null) {
                lastPage = null;
                return;
            }
            int i = index.getInt(p);
            if (p != lastPage || i != lastIndex) {
                lastPage = p;
                lastIndex = i;
                shown = 0f;
                dt = 0f;
            }
            if ((Boolean) answered.invoke(p)) {
                return;
            }
            if (!(Boolean) done.invoke(p)) {
                float all = ((Number) length.invoke(layout.invoke(p))).floatValue();
                setTyped.invoke(p, Math.min(typed.getFloat(p) + CHARS_PER_SECOND * dt, all));
                return;
            }
            shown += dt;
            int k = ((Enum<?>) kind.invoke(p)).ordinal();
            if (shown < PAGE_PAUSE || k > 1 || k == 1 && !auto) {
                return;
            }
            if (k == 1) {
                setChoice.invoke(p, 0);
            }
            setAge.invoke(p, 1f);
            press.invoke(box, confirm);
            shown = 0f;
        } catch (Throwable t) {
            broken = true;
            System.out.println("[fast text] switched off: " + t);
        }
    }
}
