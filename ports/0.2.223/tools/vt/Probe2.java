public class Probe2 {
    public static void main(String[] a) throws Exception {
        ClassLoader cl = Probe2.class.getClassLoader();
        String P = "com.monmmo.client.";
        Class<?> y = Class.forName(P + "z.b.y", false, cl), ap = Class.forName(P + "ab.ap", false, cl), e = Class.forName(P + "ab.ap$e", false, cl), d = Class.forName(P + "ab.ap$d", false, cl), kc = Class.forName(P + "ab.kc", false, cl);
        System.out.println(Class.forName(P + "aa", false, cl).getDeclaredField("bF").getType());
        for (String f : new String[]{"i", "ar", "e", "c"}) System.out.println("y." + f + " " + y.getDeclaredField(f).getType());
        System.out.println(y.getDeclaredMethod("a", e).getGenericReturnType() + " " + y.getDeclaredMethod("a", d, kc).getReturnType());
        for (String m : new String[]{"u", "v", "p", "t"}) System.out.println("ap." + m + " " + ap.getMethod(m).getReturnType());
        System.out.println(e.getMethod("l").getReturnType() + " " + e.getMethod("g").getReturnType() + " " + d.getMethod("a").getReturnType() + " " + d.getMethod("c").getReturnType());
        Class<?> kb = y.getDeclaredField("e").getType(); System.out.println(kb.getMethod("a", long.class).getReturnType() + " " + kc.getMethod("d").getReturnType());
        Class<?> zm = y.getDeclaredField("c").getType(); Class<?> fw = zm.getMethod("e").getReturnType(); System.out.println(fw + " " + fw.getMethod("a", int.class, int.class).getReturnType());
    }
}
