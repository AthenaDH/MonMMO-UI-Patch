package com.monmmo.darkglass;

import java.lang.reflect.Method;

/**
 * PC (box) hover panel: colours each IV like the Pokemon Summary does
 * (31 = max colour, 0 = zero colour, anything else = normal text colour).
 * Called in place of the panel's single-colour value draw; every other row is drawn unchanged.
 * Client classes are reached by reflection (cached) because the client has a class named
 * com.monmmo.client.z next to the package of the same name, which javac cannot compile against.
 */
public final class PcIvColors {
    private PcIvColors() {}

    private static boolean init, broken;
    private static Method drawM, widthM, dgC, dgD;
    private static Object dgInst;

    private static void init(Object cd0, Object r) throws Exception {
        if (init) return;
        init = true;
        ClassLoader cl = cd0.getClass().getClassLoader();
        for (Method m : cd0.getClass().getMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (m.getName().equals("a") && p.length == 6 && p[2] == String.class && p[3] == float.class
                    && p[4] == float.class && p[5] == float.class && p[0].isInstance(r)
                    && p[1].getName().equals("com.badlogic.gdx.graphics.Color")) { drawM = m; break; }
        }
        for (Method m : r.getClass().getMethods()) {
            Class<?>[] p = m.getParameterTypes();
            if (m.getName().equals("a") && p.length == 2 && p[0] == String.class && p[1] == float.class
                    && m.getReturnType() == float.class) { widthM = m; break; }
        }
        if (drawM == null || widthM == null) throw new NoSuchMethodException("PcIvColors: client draw methods not found");
        Class<?> dgC0 = Class.forName("com.monmmo.client.af.h.dv", true, cl);
        dgInst = dgC0.getField("a").get(null);
        dgC = dgC0.getMethod("c");
        dgD = dgC0.getMethod("d");
    }

    private static void plain(Object cd0, Object r, Object base, String text, float x, float y, float size) throws Exception {
        drawM.invoke(cd0, r, base, text, x, y, size);
    }

    public static void draw(Object cd0, Object r, Object base, String text, float x, float y, float size, String label) {
        try {
            init(cd0, r);
            if (!broken && "IVs:".equals(label) && text != null) {
                String[] parts = text.split("/", -1);
                if (parts.length == 6) {
                    int[] v = new int[6];
                    boolean ok = true;
                    for (int i = 0; i < 6 && ok; i++) {
                        try { v[i] = Integer.parseInt(parts[i]); } catch (NumberFormatException e) { ok = false; }
                    }
                    if (ok) {
                        float cx = x;
                        for (int i = 0; i < 6; i++) {
                            Object c = v[i] >= 31 ? dgC.invoke(dgInst) : (v[i] == 0 ? dgD.invoke(dgInst) : base);
                            plain(cd0, r, c, parts[i], cx, y, size);
                            cx += (Float) widthM.invoke(r, parts[i], size);
                            if (i < 5) {
                                plain(cd0, r, base, "/", cx, y, size);
                                cx += (Float) widthM.invoke(r, "/", size);
                            }
                        }
                        return;
                    }
                }
            }
            plain(cd0, r, base, text, x, y, size);
        } catch (Throwable t) {
            // never take the panel down: stop colouring and try the plain draw once
            broken = true;
            try { if (drawM != null) drawM.invoke(cd0, r, base, text, x, y, size); } catch (Throwable ignored) {}
            if (drawM == null) throw new RuntimeException(t);
        }
    }
}
