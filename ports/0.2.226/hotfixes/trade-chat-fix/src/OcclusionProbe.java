package darkglass;

import com.badlogic.gdx.ApplicationListener;
import com.badlogic.gdx.Gdx;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/**
 * Reflection helper for WindowOcclusion. Everything about the client is looked up by TYPE name
 * (never by an obfuscated field or method name), because those names change with every client
 * build and a stale name silently turned the "something is on top of the HUD" test off.
 */
public final class OcclusionProbe {
    private static final String DW = "com.monmmo.client.z.h.dw";
    private static final String LE = "com.monmmo.client.ab.le";
    private static final String AJ = "com.monmmo.client.z.h.aj";
    private static final String RECT = "com.monmmo.client.z.m.a";

    private static boolean looked;
    private static Field dwField, leField, ajField;
    private static Method leOpen, ajActive, ajHidden, ajRect, dwViewport, rectHas, rectH;

    private OcclusionProbe() {
    }

    private static Object app() {
        try {
            if (Gdx.app == null) return null;
            ApplicationListener l = Gdx.app.getApplicationListener();
            return l != null && l.getClass().getName().equals("com.monmmo.client.ab") ? l : null;
        } catch (Throwable t) {
            return null;
        }
    }

    private static void look(Object app) {
        if (looked) return;
        looked = true;
        try {
            for (Field f : app.getClass().getDeclaredFields()) {
                String n = f.getType().getName();
                if (dwField == null && n.equals(DW)) { f.setAccessible(true); dwField = f; }
                else if (leField == null && n.equals(LE)) { f.setAccessible(true); leField = f; }
                else if (ajField == null && n.equals(AJ)) { f.setAccessible(true); ajField = f; }
            }
            if (leField != null) leOpen = noArgBool(leField.getType(), "k");
            if (ajField != null) {
                Class<?> aj = ajField.getType();
                ajActive = noArgBool(aj, "c");
                ajHidden = noArgBool(aj, "e");
                for (Method m : aj.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (p.length == 1 && p[0].getName().equals(RECT) && m.getReturnType().getName().equals(RECT) && m.getName().equals("c")) {
                        m.setAccessible(true); ajRect = m;
                    }
                }
            }
            if (dwField != null) {
                for (Method m : dwField.getType().getDeclaredMethods()) {
                    if (m.getParameterCount() == 0 && m.getName().equals("J") && m.getReturnType().getName().equals(RECT)) {
                        m.setAccessible(true); dwViewport = m;
                    }
                }
            }
            if (ajRect != null) {
                Class<?> r = ajRect.getReturnType();
                for (Method m : r.getDeclaredMethods()) {
                    Class<?>[] p = m.getParameterTypes();
                    if (m.getName().equals("a") && p.length == 2 && p[0] == float.class && p[1] == float.class && m.getReturnType() == boolean.class) { m.setAccessible(true); rectHas = m; }
                    if (m.getName().equals("d") && p.length == 0 && m.getReturnType() == float.class) { m.setAccessible(true); rectH = m; }
                }
            }
        } catch (Throwable ignored) {
        }
    }

    private static Method noArgBool(Class<?> c, String name) {
        try {
            Method m = c.getDeclaredMethod(name);
            if (m.getReturnType() != boolean.class) return null;
            m.setAccessible(true);
            return m;
        } catch (Throwable t) {
            return null;
        }
    }

    /** The windows manager (dw) of the running client, or null. */
    public static Object windows() {
        try {
            Object app = app();
            if (app == null) return null;
            look(app);
            return dwField != null ? dwField.get(app) : null;
        } catch (Throwable t) {
            return null;
        }
    }

    /** True while the modal trade window is up. */
    public static boolean tradeOpen() {
        try {
            Object app = app();
            if (app == null) return false;
            look(app);
            if (leField == null || leOpen == null) return false;
            Object le = leField.get(app);
            return le != null && (Boolean) leOpen.invoke(le);
        } catch (Throwable t) {
            return false;
        }
    }

    /** True when the raw screen point is inside the visible chat window. */
    public static boolean overChat(int rawX, int rawY) {
        try {
            Object app = app();
            if (app == null) return false;
            look(app);
            if (ajField == null || ajRect == null || ajActive == null || dwField == null || dwViewport == null || rectHas == null || rectH == null) return false;
            Object aj = ajField.get(app);
            Object dw = dwField.get(app);
            if (aj == null || dw == null) return false;
            if (!(Boolean) ajActive.invoke(aj)) return false;
            if (ajHidden != null && (Boolean) ajHidden.invoke(aj)) return false;
            Object view = dwViewport.invoke(dw);
            if (view == null) return false;
            Object rect = ajRect.invoke(aj, view);
            if (rect == null) return false;
            float h = (Float) rectH.invoke(view);
            return (Boolean) rectHas.invoke(rect, (float) rawX, h - (float) rawY);
        } catch (Throwable t) {
            return false;
        }
    }

    /** HUD widgets must not take this click: the trade window or the chat is on top of it. */
    public static boolean blocked(int rawX, int rawY) {
        return tradeOpen() || overChat(rawX, rawY);
    }
}
