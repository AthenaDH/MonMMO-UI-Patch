package com.monmmo.client.z.g;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * 0.2.223 reports tile positions in surface (world) coordinates on most maps, while the
 * minimap images and markers are map-local. Works out per map which space the player's
 * position is in and shifts it, and every live marker, back to map-local tiles.
 */
public final class MinimapOrigin {
    private static final Map<String, int[]> META = new HashMap<String, int[]>();
    private static boolean loaded;
    private static String key;
    private static boolean decided;
    private static int ox;
    private static int oy;

    private MinimapOrigin() {
    }

    public static int x(dc.b r) {
        resolve(r);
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

    private static void resolve(dc.b r) {
        String k = r.c() + "/" + r.d() + "/" + r.e();
        if (!k.equals(key)) {
            key = k;
            decided = false;
            ox = 0;
            oy = 0;
        }
        if (decided || !r.h()) {
            return;
        }
        load();
        int[] m = META.get(k);
        if (m == null) {
            decided = true;
            return;
        }
        int x = r.f();
        int y = r.g();
        boolean local = x >= 0 && x < m[0] && y >= 0 && y < m[1];
        int lx = x - m[2];
        int ly = y - m[3];
        boolean world = (m[2] != 0 || m[3] != 0) && lx >= 0 && lx < m[0] && ly >= 0 && ly < m[1];
        if (world && !local) {
            ox = m[2];
            oy = m[3] + 1; // 0.2.223 world y sits one tile below the map image row
            decided = true;
        } else if (local && !world) {
            decided = true;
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
