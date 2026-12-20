import java.lang.classfile.*;
import java.lang.classfile.instruction.*;
import java.lang.constant.*;
import java.lang.invoke.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

public class Audit {
    static Map<String,ClassModel> cache = new HashMap<>();
    static ClassLoader cl;
    static ClassModel get(String n) {
        if (cache.containsKey(n)) return cache.get(n);
        ClassModel m = null;
        try (InputStream is = cl.getResourceAsStream(n + ".class")) {
            if (is != null) m = ClassFile.of().parse(is.readAllBytes());
        } catch (Exception e) {}
        cache.put(n, m);
        return m;
    }
    static boolean has(String owner, String name, String desc, boolean field) {
        if (owner.startsWith("[")) return true;
        ClassModel m = get(owner);
        if (m == null) return true; // jdk/unknown
        if (field) { for (var f : m.fields()) if (f.fieldName().equalsString(name) && f.fieldType().equalsString(desc)) return true; }
        else for (var x : m.methods()) if (x.methodName().equalsString(name) && x.methodType().equalsString(desc)) return true;
        if (m.superclass().isPresent() && has(m.superclass().get().asInternalName(), name, desc, field)) return true;
        for (var i : m.interfaces()) if (has(i.asInternalName(), name, desc, field)) return true;
        return false;
    }
    public static void main(String[] a) throws Exception {
        // a[0]=dir of patch classes ; classpath contains all
        cl = Audit.class.getClassLoader();
        int bad = 0;
        try (var w = Files.walk(Path.of(a[0]))) {
            for (Path p : (Iterable<Path>) w.filter(x -> x.toString().endsWith(".class"))::iterator) {
                ClassModel cm = ClassFile.of().parse(Files.readAllBytes(p));
                for (var m : cm.methods()) for (var el : m) if (el instanceof CodeModel code) for (var ins : code) {
                    if (ins instanceof FieldInstruction fi) {
                        String o = fi.owner().asInternalName();
                        if (o.startsWith("com/monmmo/") && !has(o, fi.name().stringValue(), fi.type().stringValue(), true)) { bad++; System.out.println(cm.thisClass().asInternalName()+"."+m.methodName().stringValue()+" FIELD "+o+"."+fi.name()+":"+fi.type()); }
                    } else if (ins instanceof InvokeInstruction ii) {
                        String o = ii.owner().asInternalName();
                        if (o.startsWith("com/monmmo/") && !has(o, ii.name().stringValue(), ii.type().stringValue(), false)) { bad++; System.out.println(cm.thisClass().asInternalName()+"."+m.methodName().stringValue()+" METHOD "+o+"."+ii.name()+ii.type()); }
                    }
                }
            }
        }
        System.out.println("missing refs: " + bad);
    }
}
