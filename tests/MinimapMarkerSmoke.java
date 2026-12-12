import com.badlogic.gdx.Application;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Preferences;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Checks minimap classification against the client 0.2.222 entity fields. */
public final class MinimapMarkerSmoke {
    private static Object unsafe;
    private static Method allocate;

    public static void main(String[] args) throws Exception {
        Class<?> unsafeClass = Class.forName("sun.misc.Unsafe");
        Field singleton = unsafeClass.getDeclaredField("theUnsafe");
        singleton.setAccessible(true);
        unsafe = singleton.get(null);
        allocate = unsafeClass.getMethod("allocateInstance", Class.class);

        Class<?> clientType = Class.forName("com.monmmo.client.aa");
        Class<?> entityType = Class.forName("com.monmmo.client.aa$l");
        Object client = allocate.invoke(unsafe, clientType);
        Map<Long, Object> entities = new LinkedHashMap<>();
        entities.put(10L, entity(entityType, "Alice", 0L, 0, 0, 10));
        entities.put(20L, entity(entityType, "", 20L, 0, 12, 20));
        entities.put(30L, entity(entityType, "", 30L, 0, 92, 30));
        entities.put(31L, entity(entityType, "", 31L, 1, 59, 31));
        entities.put(40L, entity(entityType, "krane", 0L, 0, 18, 40));
        entities.put(50L, entity(entityType, "", 50L, 0, 21, 50));
        entities.put(60L, entity(entityType, "", 60L, 0, 95, 60));
        entities.put(61L, entity(entityType, "", 61L, 1, 82, 61));
        entities.put(62L, entity(entityType, "", 62L, 0, 102, 62));
        entities.put(63L, entity(entityType, "", 63L, 0, 103, 63));
        entities.put(64L, entity(entityType, "", 64L, 0, 96, 64));
        entities.put(65L, entity(entityType, "", 65L, 1, 86, 65));
        entities.put(66L, entity(entityType, "", 66L, 0, 109, 66));
        Object sign = entity(entityType, "", 67L, 0, 21, 67);
        field(entityType, "y").setBoolean(sign, true);
        entities.put(67L, sign);
        Map<Long, Object> trainers = new HashMap<>();
        Class<?> trainerType = Class.forName("com.monmmo.client.ab.od$b");
        trainers.put(50L, trainerType.getConstructor(int.class, int.class, int.class, int.class)
            .newInstance(1, 4, 0, 0));
        field(clientType, "ai").set(client, entities);
        field(clientType, "at").set(client, trainers);
        field(clientType, "af").setLong(client, 99L);
        field(clientType, "bd").setInt(client, 1);
        field(clientType, "G").setInt(client, 2);
        Map<String, Boolean> stored = new HashMap<>();
        Preferences prefs = (Preferences) Proxy.newProxyInstance(Preferences.class.getClassLoader(),
            new Class<?>[] { Preferences.class }, (proxy, method, values) -> {
                if (method.getName().equals("getBoolean"))
                    return stored.getOrDefault((String) values[0], (Boolean) values[1]);
                if (method.getName().equals("putBoolean")) {
                    stored.put((String) values[0], (Boolean) values[1]);
                    return proxy;
                }
                return null;
            });
        Gdx.app = (Application) Proxy.newProxyInstance(Application.class.getClassLoader(),
            new Class<?>[] { Application.class }, (proxy, method, values) ->
                method.getName().equals("getApplicationListener") ? client
                : method.getName().equals("getPreferences") ? prefs : null);

        List<Object> active = new ArrayList<>(), players = new ArrayList<>(), npcs = new ArrayList<>();
        List<Object> trees = new ArrayList<>(), balls = new ArrayList<>();
        Method collect = Class.forName("com.monmmo.client.z.g.MinimapWidget")
            .getDeclaredMethod("collectLiveEntities", String.class, int.class, int.class, boolean.class,
                List.class, List.class, List.class, List.class, List.class);
        collect.setAccessible(true);
        collect.invoke(null, "Athena", 1, 2, true, active, players, npcs, trees, balls);
        check(active.size() == 1, "active trainer");
        check(players.size() == 1, "other player");
        check(npcs.size() == 2, "ordinary and named NPCs, without rocks, signs or Snorlax");
        check(trees.size() == 2, "Kanto and Hoenn Cut bushes have their own markers");
        check(markerAtX(trees, 60) && markerAtX(trees, 61), "both Cut bush graphics remain visible");
        check(!markerAtX(npcs, 62) && !markerAtX(npcs, 63) && !markerAtX(npcs, 67),
            "graphic signs and sign-flag entities are hidden");
        check(!markerAtX(npcs, 66), "Snorlax is hidden");
        check(balls.size() == 2, "Kanto and Hoenn item balls");
        check(stored.size() == 1, "active trainer identity saved");

        Method formatTitle = Class.forName("com.monmmo.client.z.g.MinimapWidget")
            .getDeclaredMethod("formatMapTitle", String.class);
        formatTitle.setAccessible(true);
        Method isSettlement = Class.forName("com.monmmo.client.z.g.MinimapWidget")
            .getDeclaredMethod("isSettlementMap", String.class);
        isSettlement.setAccessible(true);
        check((Boolean) isSettlement.invoke(null, formatTitle.invoke(null, "CeladonCity_PokemonCenter_1F")),
            "city interiors are settlements");
        check((Boolean) isSettlement.invoke(null, "Pallet Town"), "town is a settlement");
        check((Boolean) isSettlement.invoke(null, "AGATE VILLAGE"), "village is a settlement");
        check(!(Boolean) isSettlement.invoke(null, "Route 3"), "route is not a settlement");
        active.clear(); players.clear(); npcs.clear(); trees.clear(); balls.clear();
        collect.invoke(null, "Athena", 1, 2, false, active, players, npcs, trees, balls);
        check(active.size() == 1 && players.size() == 1 && balls.size() == 2 && trees.size() == 2 && npcs.isEmpty(),
            "settlements hide ordinary NPCs but keep trainers, players, Cut bushes and item balls");

        trainers.remove(50L);
        active.clear(); players.clear(); npcs.clear(); trees.clear(); balls.clear();
        collect.invoke(null, "Athena", 1, 2, true, active, players, npcs, trees, balls);
        check(active.isEmpty() && npcs.size() == 2, "defeated trainer is hidden");

        Class<?> minimap = Class.forName("com.monmmo.client.z.g.MinimapWidget");
        ((Set<?>) field(minimap, "knownTrainerKeys").get(null)).clear();
        npcs.clear();
        collect.invoke(null, "Athena", 1, 2, true, active, players, npcs, trees, balls);
        check(npcs.size() == 2, "saved trainer identity survives a cache reset");

        entities.put(50L, entity(entityType, "", 50L, 0, 92, 50));
        balls.clear();
        collect.invoke(null, "Athena", 1, 2, true, active, players, npcs, trees, balls);
        check(balls.size() == 3, "reused entity ID does not hide an item ball");
        entities.put(50L, entity(entityType, "", 50L, 0, 21, 50));

        trainers.put(50L, trainerType.getConstructor(int.class, int.class, int.class, int.class)
            .newInstance(1, 4, 0, 0));
        active.clear(); npcs.clear();
        collect.invoke(null, "Athena", 1, 2, true, active, players, npcs, trees, balls);
        check(active.size() == 1 && npcs.size() == 2, "rematchable trainer returns");

        trainers.remove(50L);
        active.clear(); npcs.clear();
        collect.invoke(null, "OtherCharacter", 1, 2, true, active, players, npcs, trees, balls);
        check(npcs.size() == 3, "trainer history does not affect another character");
        System.out.println("MINIMAP_MARKERS_OK");
    }

    private static Object entity(Class<?> type, String name, long objectId, int bank, int graphic, int x)
            throws Exception {
        Object entity = allocate.invoke(unsafe, type);
        field(type, "b").set(entity, name);
        field(type, "c").setInt(entity, x);
        field(type, "d").setInt(entity, 5);
        field(type, "e").setInt(entity, 0);
        field(type, "o").setLong(entity, objectId);
        field(type, "p").setInt(entity, bank);
        field(type, "q").setInt(entity, graphic);
        field(type, "s").setInt(entity, 1);
        field(type, "t").setInt(entity, 2);
        return entity;
    }

    private static Field field(Class<?> type, String name) throws Exception {
        Field result = type.getDeclaredField(name);
        result.setAccessible(true);
        return result;
    }

    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
    }

    private static boolean markerAtX(List<Object> markers, int x) throws Exception {
        for (Object marker : markers) {
            if (field(marker.getClass(), "x").getInt(marker) == x) return true;
        }
        return false;
    }
}
