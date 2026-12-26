package darkglass;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/** Badge slots per region for the trainer window. Johto's game has 16 badges: slots 8-15 are Kanto's, so a Kanto badge counts when either game holds it. */
public final class Badges {
    private static Method slots;

    @SuppressWarnings("unchecked")
    private static List<Boolean> read(Object trainer, int region) {
        try {
            if (slots == null) {
                slots = trainer.getClass().getMethod("h", int.class);
            }
            return (List<Boolean>) slots.invoke(trainer, region);
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }

    public static List<Boolean> of(Object trainer, int region) {
        List<Boolean> own = read(trainer, region);
        if (region != 0) {
            return own;
        }
        List<Boolean> johto = read(trainer, 4);
        List<Boolean> both = new ArrayList<>(own);
        for (int i = 0; i < both.size() && i + 8 < johto.size(); i++) {
            both.set(i, both.get(i) || johto.get(i + 8));
        }
        return both;
    }
}
