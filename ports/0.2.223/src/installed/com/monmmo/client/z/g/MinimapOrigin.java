package com.monmmo.client.z.g;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 0.2.223 reports tile positions in surface (world) coordinates on most maps, while the
 * minimap images and markers are map-local. Works out, from the current position, which
 * space the player's position is in and shifts it, and every live marker, back to map-local tiles.
 */
public final class MinimapOrigin {
    private static final Map<String, int[]> META = new HashMap<String, int[]>();
    private static boolean loaded;
    private static String key;
    private static boolean decided;
    private static int ox;
    private static int oy;
    private static long lastLog;
    private static int logged;
    private static boolean undecidedLogged;

    private MinimapOrigin() {
    }

    public static int x(dc.b r) {
        resolve(r);
        long now = System.currentTimeMillis();
        if (now - lastLog > 5000L) {
            lastLog = now;
            log("pos " + key + " raw=" + r.f() + "," + r.g() + " ready=" + r.h() + " decided=" + decided + " origin=" + ox + "," + oy + " local=" + (r.f() - ox) + "," + (r.g() - oy));
        }
        return r.f() - ox;
    }

    public static int y(dc.b r) {
        resolve(r);
        return r.g() - oy;
    }

    public static int adjX(int x) {
        return x - ox;
    }

    public static int adjY(int y) {
        return y - oy;
    }

    /**
     * Picks map-local or surface space from the current position, every frame. The space is
     * not locked in on the first frame of a map: right after a warp the client can still
     * report the position from the map just left (e.g. a Pokemon Center's local tiles while
     * the town already reports surface tiles), and locking in that guess froze the minimap
     * on one corner for the whole visit. A position that fits only one space switches to it;
     * one that fits both or neither keeps the last choice for this map.
     */
    private static void resolve(dc.b r) {
        String k = r.c() + "/" + r.d() + "/" + r.e();
        if (!k.equals(key)) {
            key = k;
            decided = false;
            undecidedLogged = false;
            ox = 0;
            oy = 0;
        }
        if (!r.h()) {
            return;
        }
        load();
        int[] m = META.get(k);
        if (m == null) {
            if (!decided) {
                decided = true;
                log("no map data for " + k + " raw=" + r.f() + "," + r.g());
            }
            return;
        }
        int x = r.f();
        int y = r.g();
        boolean local = x >= 0 && x < m[0] && y >= 0 && y < m[1];
        int lx = x - m[2];
        int ly = y - m[3];
        boolean world = (m[2] != 0 || m[3] != 0) && lx >= 0 && lx < m[0] && ly >= 0 && ly < m[1];
        int nx = ox;
        int ny = oy;
        if (world && !local) {
            nx = m[2];
            ny = m[3] + 1; // 0.2.223 world y sits one tile below the map image row
        } else if (local && !world) {
            nx = 0;
            ny = 0;
        } else {
            if (!decided && !undecidedLogged) {
                undecidedLogged = true;
                log("resolve " + k + " raw=" + x + "," + y + " size=" + m[0] + "x" + m[1] + " meta=" + m[2] + "," + m[3] + " local=" + local + " world=" + world + " (undecided)");
            }
            return;
        }
        if (!decided || nx != ox || ny != oy) {
            log("resolve " + k + " raw=" + x + "," + y + " size=" + m[0] + "x" + m[1] + " meta=" + m[2] + "," + m[3] + " local=" + local + " world=" + world + " -> origin " + nx + "," + ny + (decided ? " (switched)" : ""));
        }
        ox = nx;
        oy = ny;
        decided = true;
    }

    /** Writes to %TEMP%\\darkglass-minimap.log so a wrong marker can be traced to its numbers. */
    private static void log(String s) {
        if (!Boolean.getBoolean("darkglass.minimapLog") || logged > 4000) {
            return;
        }
        ++logged;
        try (java.io.FileWriter w = new java.io.FileWriter(new java.io.File(System.getProperty("java.io.tmpdir"), "darkglass-minimap.log"), true)) {
            w.write(java.time.LocalTime.now().withNano(0) + " " + s + System.lineSeparator());
        } catch (Throwable ignored) {
        }
    }

    private static void load() {
        if (loaded) {
            return;
        }
        loaded = true;
        try (InputStream in = MinimapOrigin.class.getResourceAsStream("/darkglass/minimap/maps.tsv")) {
            if (in == null) {
                return;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(in, StandardCharsets.UTF_8));
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split("\t", -1);
                if (p.length < 9) {
                    continue;
                }
                try {
                    META.put(p[0], new int[]{(int)Float.parseFloat(p[3]), (int)Float.parseFloat(p[4]), Integer.parseInt(p[7]), Integer.parseInt(p[8])});
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (Throwable ignored) {
        }
    }
}
