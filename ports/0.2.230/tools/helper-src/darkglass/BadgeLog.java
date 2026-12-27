package darkglass;

import java.lang.reflect.Field;
import java.util.Map;
import java.util.TreeMap;

/** Writes the trainer's badge flags to the game log whenever they change, so a wrong badge count can be explained. Local log only. */
public final class BadgeLog {
    private static long next;
    private static String last = "";

    public static Object note(Object trainer) {
        long now = System.nanoTime();
        if (trainer == null || now < next && next != 0L) {
            return trainer;
        }
        next = now + 5_000_000_000L;
        try {
            int region = (Integer) trainer.getClass().getMethod("c").invoke(trainer);
            Field field = trainer.getClass().getDeclaredField("k");
            field.setAccessible(true);
            StringBuilder text = new StringBuilder("[badges] region=" + region + " slots=" + trainer.getClass().getMethod("h", int.class).invoke(trainer, region));
            for (Map.Entry<?, ?> bank : new TreeMap<Object, Object>((Map<?, ?>) field.get(trainer)).entrySet()) {
                Map<?, ?> flags = (Map<?, ?>) bank.getValue();
                if (!flags.isEmpty() && !Integer.valueOf(127).equals(bank.getKey())) {
                    text.append(" bank").append(bank.getKey()).append('=').append(new TreeMap<Object, Object>(flags));
                }
            }
            if (!last.contentEquals(text)) {
                last = text.toString();
                System.out.println(last);
            }
        } catch (Throwable t) {
            next = Long.MAX_VALUE;
        }
        return trainer;
    }
}
