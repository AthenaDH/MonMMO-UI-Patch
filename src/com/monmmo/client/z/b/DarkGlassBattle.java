/*
 * Dark Glass battle HUD: live battle facts the renderer (cw) is not handed by x.java -- the
 * turn number and both sides' party slots. Read by reflection from the running battle screen
 * (Gdx listener aa -> field bs: x -> field i: ab.ao), names as of client 0.2.222. Any failure
 * just returns nothing, so the HUD degrades to what it drew before.
 */
package com.monmmo.client.z.b;

import com.badlogic.gdx.Gdx;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

public final class DarkGlassBattle {
    // Split so the shadow build's source remapper leaves these runtime names alone.
    private static final String PKG = "com.monmmo." + "client";
    private static boolean broken;
    private static Field screenField;   // aa.bs  : z.b.x
    private static Field battleField;   // x.i    : ab.ao
    private static Field turnField;     // x.ap   : int
    private static Method slotsMethod;  // x.a(ab.ao$e, boolean) : List<Integer> (0 ok, 1 status, 2 fainted, 3 empty)
    private static Method ours;         // ao.u()
    private static Method theirs;       // ao.v()
    private static Method wild;         // ao.p()
    private static Method duel;         // ao.t()
    private static Method active;       // ao$e.l() : ab.ao$d (the mon on the field)
    private static Field dexField;      // x.e : ab.jc   (species lookup)
    private static Field dataField;     // x.c : z.m     (game data; .e() is the growth table ab.fc)
    private static Method levelOf;      // x.a(ab.ao$d, ab.jd) : int  (the mon's level)
    private static Method monId;        // ao$d.a() : long
    private static Method monExp;       // ao$d.c() : int  (total exp)

    /** Offscreen render harness only: stand-ins for a live battle. */
    public static List fakeOurs;
    public static List fakeTheirs;
    public static int fakeTurn;
    public static int fakeToNext = -1;

    private DarkGlassBattle() {
    }

    private static Object screen() {
        if (broken || Gdx.app == null) {
            return null;
        }
        try {
            Object app = Gdx.app.getApplicationListener();
            if (app == null || !app.getClass().getName().equals(PKG + ".aa")) {
                return null;
            }
            if (screenField == null) {
                screenField = app.getClass().getDeclaredField("bs");
                screenField.setAccessible(true);
            }
            Object x = screenField.get(app);
            if (x == null) {
                return null;
            }
            if (battleField == null) {
                Class<?> xc = x.getClass();
                battleField = xc.getDeclaredField("i");
                battleField.setAccessible(true);
                turnField = xc.getDeclaredField("ap");
                turnField.setAccessible(true);
                Class<?> side = Class.forName(PKG + ".ab.ao$e");
                slotsMethod = xc.getDeclaredMethod("a", side, boolean.class);
                slotsMethod.setAccessible(true);
                Class<?> ao = Class.forName(PKG + ".ab.ao");
                ours = ao.getMethod("u");
                theirs = ao.getMethod("v");
                wild = ao.getMethod("p");
                duel = ao.getMethod("t");
                active = side.getMethod("l");
                Class<?> mon = Class.forName(PKG + ".ab.ao$d");
                dexField = xc.getDeclaredField("e");
                dexField.setAccessible(true);
                dataField = xc.getDeclaredField("c");
                dataField.setAccessible(true);
                levelOf = xc.getDeclaredMethod("a", mon, Class.forName(PKG + ".ab.jd"));
                levelOf.setAccessible(true);
                monId = mon.getMethod("a");
                monExp = mon.getMethod("c");
            }
            return x;
        } catch (Throwable t) {
            broken = true;
            System.out.println("darkglass: battle HUD facts unavailable (" + t + ")");
            return null;
        }
    }

    /** The server's turn number for the open battle, or 0 if unknown. */
    public static int turn() {
        if (fakeTurn > 0) {
            return fakeTurn;
        }
        Object x = screen();
        if (x == null) {
            return 0;
        }
        try {
            return battleField.get(x) == null ? 0 : turnField.getInt(x);
        } catch (Throwable t) {
            return 0;
        }
    }

    /** Exp our active mon still needs for its next level, or -1 if unknown. */
    public static int expToNext() {
        if (fakeToNext >= 0) {
            return fakeToNext;
        }
        Object x = screen();
        if (x == null) {
            return -1;
        }
        try {
            Object ao = battleField.get(x);
            Object side = ao == null ? null : ours.invoke(ao);
            Object mon = side == null ? null : active.invoke(side);
            if (mon == null) {
                return -1;
            }
            Object dex = dexField.get(x);
            Object species = dex.getClass().getMethod("a", long.class).invoke(dex, monId.invoke(mon));
            if (species == null) {
                return -1;
            }
            int growth = ((Number)species.getClass().getMethod("d").invoke(species)).intValue();
            int level = ((Number)levelOf.invoke(x, mon, species)).intValue();
            int exp = ((Number)monExp.invoke(mon)).intValue();
            Object data = dataField.get(x);
            Object table = data.getClass().getMethod("e").invoke(data);
            Method at = table.getClass().getMethod("a", int.class, int.class); // total exp at a level
            // the table may be indexed from level 0 or 1: take the pair that brackets our exp
            for (int off = 1; off >= 0; --off) {
                Object lo = at.invoke(table, growth, level + off - 1);
                Object hi = at.invoke(table, growth, level + off);
                if (lo instanceof Number && hi instanceof Number) {
                    int l = ((Number)lo).intValue();
                    int h = ((Number)hi).intValue();
                    if (h > l && exp >= l && exp < h) {
                        return h - exp;
                    }
                }
            }
            return -1;
        } catch (Throwable t) {
            return -1;
        }
    }

    /** Party slot states for one side (padded to 6 for us and for trainers), or null if unknown. */
    public static List slots(boolean self) {
        if (fakeOurs != null) {
            return self ? fakeOurs : fakeTheirs;
        }
        Object x = screen();
        if (x == null) {
            return null;
        }
        try {
            Object ao = battleField.get(x);
            if (ao == null) {
                return null;
            }
            Object side = (self ? ours : theirs).invoke(ao);
            if (side == null) {
                return null;
            }
            boolean pad = self || !((Boolean)wild.invoke(ao) || (Boolean)duel.invoke(ao));
            return (List)slotsMethod.invoke(x, side, pad);
        } catch (Throwable t) {
            return null;
        }
    }
}
