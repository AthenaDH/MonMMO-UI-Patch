public class Probe223 {
    static void f(String c, String n) { try { Class<?> k = Class.forName("com.monmmo.client." + c, false, Probe223.class.getClassLoader()); System.out.println("field " + c + "." + n + " : " + k.getDeclaredField(n).getType().getName()); } catch (Throwable t) { System.out.println("MISSING field " + c + "." + n + " " + t); } }
    static void m(String c, String n, Class<?>... a) { try { Class<?> k = Class.forName("com.monmmo.client." + c, false, Probe223.class.getClassLoader()); java.lang.reflect.Method x; try { x = k.getMethod(n, a); } catch (NoSuchMethodException e) { x = k.getDeclaredMethod(n, a); } System.out.println("method " + c + "." + n + " -> " + x.getReturnType().getName()); } catch (Throwable t) { System.out.println("MISSING method " + c + "." + n + " " + t); } }
    public static void main(String[] a) throws Exception {
        for (String n : new String[]{"bF","il","iw","gT","bx","ai","bp","al","aE"}) f("aa", n);
        m("aa", "ai", Class.forName("com.monmmo.client.aa"));
        f("z.cp", "l");
        String e = "aa$l";
        m(e, "b", int.class, int.class); m(e, "b"); m(e, "c"); m(e, "d"); m(e, "a"); m(e, "o"); m(e, "p"); m(e, "n"); m(e, "y");
        m("ab.pl$b", "b");
    }
}
