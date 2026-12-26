package darkglass;

import com.badlogic.gdx.graphics.Color;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * "Dark Glass Patch" next to the names in the player list (hold Tab) of everyone who uses this patch, through darkglass.nl.
 * Sent: the own character name every 5 minutes and the names that are on screen in the list. All network work is on
 * one daemon thread; drawing only reads the map. A file %LOCALAPPDATA%\MonMMO\darkglass-hide-tag.txt keeps the own name private.
 */
public final class PatchUsers {
    static final String TAG = "Dark Glass Patch";
    /** Room for a name, the tag and the map name (the game's own column is 140 wide). */
    public static final float COLUMN = 200f;
    static long HELLO_MS = 5 * 60_000L, ASK_MS = 60_000L, RETRY_MS = 60_000L;
    private static final int MAX_ASK = 100;
    private static final Color FILL = new Color(0.12f, 0.42f, 0.5f, 0.9f), EDGE = new Color(0.45f, 0.85f, 0.92f, 1f), TEXT = new Color(0.85f, 0.98f, 1f, 1f);

    /** lower-case name -> uses the patch */
    static final Map<String, Boolean> KNOWN = new ConcurrentHashMap<>();
    private static final Map<String, Long> ASKED = new ConcurrentHashMap<>();
    private static final Set<String> WANTED = new LinkedHashSet<>();
    private static volatile String me = "";
    private static Thread worker;
    private static boolean broken;
    private static Field ownName;
    private static long nextLook;
    private static Method nameOf, width, lineHeight, box, text;

    private PatchUsers() {
    }

    private static String key(String name) {
        return name.trim().toLowerCase(Locale.ROOT);
    }

    /** Every frame: notices the own character name. */
    public static void tick(Object game) {
        long now = System.currentTimeMillis();
        if (broken || game == null || now < nextLook) {
            return;
        }
        nextLook = now + 1000L;
        try {
            if (ownName == null) {
                ownName = game.getClass().getDeclaredField("z");
                ownName.setAccessible(true);
            }
            Object n = ownName.get(game);
            String name = n instanceof String ? ((String) n).trim() : "";
            if (!name.equals(me)) {
                me = name;
                synchronized (WANTED) {
                    wake();
                }
            }
        } catch (Throwable t) {
            fail(t);
        }
    }

    private static void fail(Throwable t) {
        broken = true;
        System.out.println("[patch users] switched off: " + t);
    }

    static boolean uses(String name) {
        String k = key(name);
        if (k.isEmpty()) {
            return false;
        }
        if (k.equals(key(me))) {
            return true;
        }
        long now = System.currentTimeMillis();
        Long at = ASKED.get(k);
        if (at == null || now - at > ASK_MS) {
            synchronized (WANTED) {
                if (WANTED.size() < MAX_ASK) {
                    ASKED.put(k, now);
                    WANTED.add(name.trim());
                    wake();
                }
            }
        }
        return Boolean.TRUE.equals(KNOWN.get(k));
    }

    private static float tagSize(float size) {
        return size * 0.75f;
    }

    private static float tagWidth(Object out, float size, float unit) throws ReflectiveOperationException {
        return (Float) width.invoke(out, TAG, tagSize(size)) + 4f * unit;
    }

    /** Player list row: the width left for the name. */
    public static float room(float free, Object out, Object entry, float size, float unit) {
        if (broken) {
            return free;
        }
        try {
            if (nameOf == null) {
                Class<?> l = out.getClass();
                width = l.getMethod("a", String.class, float.class);
                lineHeight = l.getMethod("a", float.class);
                box = l.getMethod("a", Color.class, Color.class, float.class, float.class, float.class, float.class, float.class);
                text = l.getMethod("a", Color.class, String.class, float.class, float.class, float.class);
                nameOf = entry.getClass().getMethod("a");
            }
            return uses((String) nameOf.invoke(entry)) ? Math.max(free * 0.3f, free - tagWidth(out, size, unit) - 3f * unit) : free;
        } catch (Throwable t) {
            fail(t);
            return free;
        }
    }

    /** Player list row, after the name was drawn at x with this text; y is the top of the text. */
    public static void tag(Object out, Object entry, String shown, float x, float y, float size, float unit) {
        if (broken) {
            return;
        }
        try {
            if (!uses((String) nameOf.invoke(entry))) {
                return;
            }
            float small = tagSize(size), mid = y - (Float) lineHeight.invoke(out, size) * 0.35f, th = (Float) lineHeight.invoke(out, small) * 0.7f;
            float left = x + (Float) width.invoke(out, shown, size) + 3f * unit, h = th + 3f * unit;
            box.invoke(out, FILL, EDGE, left, mid - h / 2f, tagWidth(out, size, unit), h, 0.5f * unit);
            text.invoke(out, TEXT, TAG, left + 2f * unit, mid + th / 2f, small);
        } catch (Throwable t) {
            fail(t);
        }
    }

    // ---- network

    private static void wake() {
        if (worker == null || !worker.isAlive()) {
            worker = new Thread(PatchUsers::loop, "darkglass-patch-users");
            worker.setDaemon(true);
            worker.start();
        }
        WANTED.notifyAll();
    }

    private static boolean hidden() {
        String base = System.getenv("LOCALAPPDATA");
        return base != null && new File(base, "MonMMO/darkglass-hide-tag.txt").exists();
    }

    private static void loop() {
        String said = "";
        long saidAt = 0L;
        try {
            while (true) {
                List<String> ask;
                String self;
                synchronized (WANTED) {
                    long left;
                    while (WANTED.isEmpty() && (me.isEmpty() || me.equals(said) && System.currentTimeMillis() - saidAt < HELLO_MS)) {
                        left = me.isEmpty() ? 0L : Math.max(1L, HELLO_MS - (System.currentTimeMillis() - saidAt));
                        WANTED.wait(left);
                    }
                }
                Thread.sleep(150L);    // the whole page of the list in one request
                synchronized (WANTED) {
                    ask = new ArrayList<>(WANTED);
                    WANTED.clear();
                    self = me;
                }
                try {
                    Set<String> found = request(hidden() ? "" : self, ask);
                    for (String n : ask) {
                        KNOWN.put(key(n), found.contains(key(n)));
                    }
                    said = self;
                    saidAt = System.currentTimeMillis();
                } catch (Exception e) {
                    System.out.println("[patch users] darkglass.nl not reached: " + e);
                    Thread.sleep(RETRY_MS);
                }
            }
        } catch (InterruptedException e) {
            // the game is closing
        }
    }

    private static Set<String> request(String self, List<String> ask) throws Exception {
        StringBuilder b = new StringBuilder(self.replace('\n', ' '));
        for (String n : ask) {
            b.append('\n').append(n.replace('\n', ' '));
        }
        HttpURLConnection c = (HttpURLConnection) new URL(System.getProperty("darkglass.users.url", "https://darkglass.nl/api/patch-users")).openConnection();
        c.setConnectTimeout(5000);
        c.setReadTimeout(8000);
        c.setDoOutput(true);
        c.setRequestMethod("POST");
        c.setRequestProperty("User-Agent", "DarkGlass-PatchUsers/1");
        c.setRequestProperty("Content-Type", "text/plain; charset=utf-8");
        try (OutputStream o = c.getOutputStream()) {
            o.write(b.toString().getBytes(StandardCharsets.UTF_8));
        }
        if (c.getResponseCode() != 200) {
            c.disconnect();
            throw new java.io.IOException("HTTP " + c.getResponseCode());
        }
        ByteArrayOutputStream all = new ByteArrayOutputStream();
        try (InputStream in = c.getInputStream()) {
            byte[] buf = new byte[4096];
            for (int n; (n = in.read(buf)) > 0 && all.size() < 65536; ) {
                all.write(buf, 0, n);
            }
        }
        Set<String> found = new HashSet<>();
        for (String n : new String(all.toByteArray(), StandardCharsets.UTF_8).split("\n")) {
            found.add(key(n));
        }
        return found;
    }
}
