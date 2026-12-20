package com.monmmo.client;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/**
 * Dark Glass: moving a Pokemon to the front of the party also makes it the follower
 * (the same "/walkfirst v1 uid" the party menu's Follower action sends), so the lead
 * Pokemon walks behind you without a second click.
 *
 * The client has a class "ab" and a package "ab" side by side, which javac cannot name,
 * so the client types are reached through reflection and cached once.
 */
public final class AutoFollow {
    /** Party (kj) the calling hook is working on; set at the top of each hooked method. */
    public static Object party;

    private static Method partyList;   // kj.b() -> List<kk>
    private static Method kkUid;       // kk.a() -> long
    private static Method acFollow;    // ac.j(long) -> boolean (sends /walkfirst v1 <uid>)
    private static Method acSwap;      // ac.b(int, int) -> boolean
    private static Method abAc;        // ab.j(ab) -> ac
    private static Field ctOwner;      // ab$ct.a -> ab

    private AutoFollow() {
    }

    /** Hooked in place of bt$a.a(II) (party rail reorder / set-follower). */
    public static boolean reorder(Object e, int n, int n2) throws Exception {
        long uid = leadUid(n, n2);
        Method m = e.getClass().getMethod("a", int.class, int.class);
        m.setAccessible(true);
        boolean sent = (Boolean) m.invoke(e, n, n2);
        if (sent && uid != 0L) {
            try {
                if (ctOwner == null) {
                    ctOwner = e.getClass().getDeclaredField("a");
                    ctOwner.setAccessible(true);
                    Class<?> abClass = Class.forName("com.monmmo.client.ab");
                    abAc = abClass.getMethod("j", abClass);
                }
                follow(abAc.invoke(null, ctOwner.get(e)), uid, n, n2);
            } catch (Throwable t) {
                System.out.println("party: auto-follow unavailable: " + t);
            }
        }
        return sent;
    }

    /** Hooked in place of ac.b(II) inside the stock party screen reorder. */
    public static boolean swap(Object ac, int n, int n2) throws Exception {
        long uid = leadUid(n, n2);
        if (acSwap == null) {
            acSwap = ac.getClass().getMethod("b", int.class, int.class);
        }
        boolean sent = (Boolean) acSwap.invoke(ac, n, n2);
        if (sent && uid != 0L) {
            follow(ac, uid, n, n2);
        }
        return sent;
    }

    /** uid of the Pokemon that ends up in slot 0 after swapping n and n2, or 0. */
    private static long leadUid(int n, int n2) {
        try {
            int idx = n2 == 0 ? n : (n == 0 ? n2 : -1);
            if (idx <= 0 || party == null) {
                return 0L;
            }
            if (partyList == null) {
                partyList = party.getClass().getMethod("b");
            }
            List<?> list = (List<?>) partyList.invoke(party);
            if (idx >= list.size() || list.get(idx) == null) {
                return 0L;
            }
            Object k = list.get(idx);
            if (kkUid == null) {
                kkUid = k.getClass().getMethod("a");
            }
            return (Long) kkUid.invoke(k);
        } catch (Throwable t) {
            return 0L;
        }
    }

    private static void follow(Object ac, long uid, int n, int n2) {
        try {
            if (ac == null) {
                return;
            }
            if (acFollow == null) {
                acFollow = ac.getClass().getMethod("j", long.class);
            }
            boolean ok = (Boolean) acFollow.invoke(ac, uid);
            System.out.println("party: auto-follow uid " + uid + " (slot " + (n + 1) + " <-> " + (n2 + 1) + ") -- /walkfirst " + (ok ? "sent" : "NOT sent"));
        } catch (Throwable t) {
            System.out.println("party: auto-follow failed: " + t);
        }
    }
}
