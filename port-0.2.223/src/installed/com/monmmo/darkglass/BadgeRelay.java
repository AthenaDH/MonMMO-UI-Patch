package com.monmmo.darkglass;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Shares gym badges between Dark Glass players in the same Link Party, through darkglass.nl.
 * The game server does not send other players' badges, so each Dark Glass client publishes its own
 * (one bitmask per region, keyed by character id) and fetches its party members'.
 *
 * All network work runs on one daemon thread; the render thread only reads the cache. Display only:
 * the values are whatever the other client reported. Off with -Ddarkglass.badgeRelay=false.
 */
public final class BadgeRelay {
    public static final int REGIONS = 5;
    private static final String BASE = System.getProperty("darkglass.badgeRelay.url", "https://darkglass.nl/api/badges");
    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("darkglass.badgeRelay", "true"));
    private static final long FETCH_EVERY_MS = 60_000L;
    private static final long REPUBLISH_EVERY_MS = 10 * 60_000L;
    private static final long RETRY_AFTER_FAIL_MS = 120_000L;

    /** id -> [region, mask0..mask4] */
    private static final Map<Long, int[]> CACHE = new ConcurrentHashMap<>();
    private static final Map<Long, Long> FETCHED_AT = new ConcurrentHashMap<>();
    private static final Object LOCK = new Object();
    private static final List<Long> wanted = new ArrayList<>();
    private static long pendingSelf = -1L;
    private static int[] pendingMasks;
    private static int pendingRegion;
    private static String publishedKey;
    private static long publishedAt;
    private static long failedAt;
    private static Thread worker;

    private BadgeRelay() {}

    /** Called from the trainer bar every frame while in a Link Party. Cheap: only queues work when something changed. */
    public static void publish(long selfId, int region, int[] masks) {
        if (!ENABLED || selfId <= 0 || masks == null) return;
        StringBuilder k = new StringBuilder().append(selfId).append(':').append(region);
        for (int m : masks) k.append(':').append(m);
        String key = k.toString();
        long now = System.currentTimeMillis();
        synchronized (LOCK) {
            if (key.equals(publishedKey) && now - publishedAt < REPUBLISH_EVERY_MS) return;
            if (pendingMasks != null && key.equals(keyOf(pendingSelf, pendingRegion, pendingMasks))) return;
            pendingSelf = selfId;
            pendingRegion = region;
            pendingMasks = masks.clone();
            wake();
        }
    }

    /** [region, mask per region] for a party member, or null when unknown (no Dark Glass, or not fetched yet). */
    public static int[] get(long id) {
        if (!ENABLED || id <= 0) return null;
        Long at = FETCHED_AT.get(id);
        long now = System.currentTimeMillis();
        if (at == null || now - at > FETCH_EVERY_MS) {
            synchronized (LOCK) {
                if (!wanted.contains(id) && wanted.size() < 16) {
                    wanted.add(id);
                    FETCHED_AT.put(id, now);
                    wake();
                }
            }
        }
        return CACHE.get(id);
    }

    public static boolean earned(int[] data, int region, int index) {
        if (data == null || region < 0 || region >= REGIONS || index < 0 || index > 30) return false;
        return (data[1 + region] >> index & 1) != 0;
    }

    private static String keyOf(long id, int region, int[] masks) {
        StringBuilder k = new StringBuilder().append(id).append(':').append(region);
        for (int m : masks) k.append(':').append(m);
        return k.toString();
    }

    private static void wake() {
        if (worker == null || !worker.isAlive()) {
            worker = new Thread(BadgeRelay::loop, "darkglass-badge-relay");
            worker.setDaemon(true);
            worker.start();
        }
        LOCK.notifyAll();
    }

    private static void loop() {
        while (true) {
            long self;
            int region;
            int[] masks;
            List<Long> ids;
            synchronized (LOCK) {
                while (pendingMasks == null && wanted.isEmpty()) {
                    try {
                        LOCK.wait(30_000L);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
                if (System.currentTimeMillis() - failedAt < RETRY_AFTER_FAIL_MS) {
                    try {
                        LOCK.wait(RETRY_AFTER_FAIL_MS);
                    } catch (InterruptedException e) {
                        return;
                    }
                    continue;
                }
                self = pendingSelf;
                region = pendingRegion;
                masks = pendingMasks;
                pendingMasks = null;
                ids = new ArrayList<>(wanted);
                wanted.clear();
            }
            boolean failed = false;
            if (masks != null) {
                try {
                    postOwn(self, region, masks);
                    synchronized (LOCK) {
                        publishedKey = keyOf(self, region, masks);
                        publishedAt = System.currentTimeMillis();
                    }
                } catch (Refused r) {
                    // Another PC owns this character on the relay: stop publishing it this session; still show the party's.
                    synchronized (LOCK) {
                        publishedKey = keyOf(self, region, masks);
                        publishedAt = Long.MAX_VALUE / 2;
                    }
                    System.out.println("darkglass: badge relay refused this character (" + r.getMessage() + ")");
                } catch (Throwable t) {
                    failed = true;
                    synchronized (LOCK) {
                        if (pendingMasks == null) {
                            pendingSelf = self;
                            pendingRegion = region;
                            pendingMasks = masks;
                        }
                    }
                    System.out.println("darkglass: badge relay unavailable (" + t.getClass().getSimpleName() + ")");
                }
            }
            if (!ids.isEmpty()) {
                try {
                    fetch(ids);
                } catch (Throwable t) {
                    failed = true;
                    long now = System.currentTimeMillis();
                    for (Long id : ids) FETCHED_AT.put(id, now);
                }
            }
            if (failed) {
                synchronized (LOCK) {
                    failedAt = System.currentTimeMillis();
                }
            }
        }
    }

    private static final class Refused extends Exception {
        Refused(String m) {
            super(m);
        }
    }

    private static void postOwn(long self, int region, int[] masks) throws Exception {
        StringBuilder b = new StringBuilder("{\"id\":").append(self).append(",\"region\":").append(region).append(",\"masks\":[");
        for (int i = 0; i < masks.length; i++) {
            if (i > 0) b.append(',');
            b.append(masks[i]);
        }
        b.append("]");
        String token = token(self);
        if (token != null) b.append(",\"token\":\"").append(token).append('"');
        b.append('}');
        String answer = http("POST", BASE, b.toString());
        Matcher m = Pattern.compile("\"token\"\\s*:\\s*\"([A-Za-z0-9_-]{16,64})\"").matcher(answer);
        if (m.find()) saveToken(self, m.group(1));
    }

    private static final Pattern ENTRY = Pattern.compile("\"(\\d+)\"\\s*:\\s*\\{\\s*\"region\"\\s*:\\s*(-?\\d+)\\s*,\\s*\"masks\"\\s*:\\s*\\[([0-9,\\s]*)\\]");

    private static void fetch(List<Long> ids) throws Exception {
        StringBuilder q = new StringBuilder(BASE).append("?ids=");
        for (int i = 0; i < ids.size(); i++) {
            if (i > 0) q.append(',');
            q.append(ids.get(i));
        }
        String answer = http("GET", q.toString(), null);
        Map<Long, int[]> got = new HashMap<>();
        Matcher m = ENTRY.matcher(answer);
        while (m.find()) {
            int[] d = new int[1 + REGIONS];
            d[0] = Integer.parseInt(m.group(2));
            String[] parts = m.group(3).split(",");
            for (int i = 0; i < parts.length && i < REGIONS; i++) {
                String s = parts[i].trim();
                if (!s.isEmpty()) d[1 + i] = (int)Math.min(Integer.MAX_VALUE, Long.parseLong(s));
            }
            got.put(Long.parseLong(m.group(1)), d);
        }
        long now = System.currentTimeMillis();
        for (Long id : ids) {
            int[] d = got.get(id);
            if (d != null) CACHE.put(id, d); else CACHE.remove(id);
            FETCHED_AT.put(id, now);
        }
    }

    private static String http(String method, String url, String body) throws Exception {
        HttpURLConnection c = (HttpURLConnection)new URL(url).openConnection();
        c.setRequestMethod(method);
        c.setConnectTimeout(5000);
        c.setReadTimeout(8000);
        c.setRequestProperty("User-Agent", "DarkGlass-BadgeRelay/1");
        c.setRequestProperty("Accept", "application/json");
        if (body != null) {
            byte[] bytes = body.getBytes(StandardCharsets.UTF_8);
            c.setDoOutput(true);
            c.setRequestProperty("Content-Type", "application/json");
            try (OutputStream o = c.getOutputStream()) {
                o.write(bytes);
            }
        }
        int code = c.getResponseCode();
        InputStream in = code < 400 ? c.getInputStream() : c.getErrorStream();
        ByteArrayOutputStream buf = new ByteArrayOutputStream();
        if (in != null) {
            try (InputStream i = in) {
                byte[] b = new byte[4096];
                int n;
                while ((n = i.read(b)) > 0 && buf.size() < 65536) buf.write(b, 0, n);
            }
        }
        if (code == 403 || code == 400) throw new Refused("HTTP " + code);
        if (code >= 400) throw new IllegalStateException("HTTP " + code);
        return buf.toString(StandardCharsets.UTF_8);
    }

    private static File tokenFile() {
        String base = System.getenv("LOCALAPPDATA");
        File dir = new File(base != null ? base : System.getProperty("user.home"), "MonMMO");
        return new File(dir, "darkglass-badge-relay.properties");
    }

    private static String token(long self) {
        try (InputStream in = new FileInputStream(tokenFile())) {
            Properties p = new Properties();
            p.load(in);
            return p.getProperty(Long.toString(self));
        } catch (Exception e) {
            return null;
        }
    }

    private static void saveToken(long self, String token) {
        try {
            File f = tokenFile();
            Properties p = new Properties();
            if (f.isFile()) {
                try (InputStream in = new FileInputStream(f)) {
                    p.load(in);
                }
            }
            if (token.equals(p.getProperty(Long.toString(self)))) return;
            p.setProperty(Long.toString(self), token);
            f.getParentFile().mkdirs();
            try (OutputStream o = new FileOutputStream(f)) {
                p.store(o, "Dark Glass badge relay: proves these characters' badges came from this PC");
            }
        } catch (Exception ignored) {
        }
    }
}
