import java.util.*;
import java.util.jar.*;
public class Verify223 {
    public static void main(String[] a) throws Exception {
        ClassLoader cl = Verify223.class.getClassLoader();
        int ok = 0, initFail = 0, bad = 0;
        try (JarFile jf = new JarFile(a[0])) {
            for (Enumeration<JarEntry> e = jf.entries(); e.hasMoreElements();) {
                String n = e.nextElement().getName();
                if (!n.endsWith(".class")) continue;
                String c = n.substring(0, n.length() - 6).replace('/', '.');
                try { Class.forName(c, true, cl); ok++; }
                catch (ExceptionInInitializerError x) { initFail++; System.out.println("INIT " + c + " : " + x.getCause()); }
                catch (LinkageError x) { bad++; System.out.println("BAD  " + c + " : " + x); }
                catch (Throwable x) { bad++; System.out.println("ERR  " + c + " : " + x); }
            }
        }
        System.out.println("ok=" + ok + " initFail=" + initFail + " bad=" + bad);
    }
}
