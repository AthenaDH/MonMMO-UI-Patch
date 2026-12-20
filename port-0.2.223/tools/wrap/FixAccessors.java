import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/**
 * Copies accessor methods that the client's own (non-overridden) nested classes call
 * but our patched outer classes lack. Usage:
 *   FixAccessors <client.jar> <in-patch.jar> <unresolved.txt> <out-patch.jar>
 * unresolved.txt = linkcheck.py output; only "(method)" lines are used.
 */
public class FixAccessors {
    static final Map<String, String> RENAMED = Map.of(
        "com/monmmo/client/z/bm.c:Lcom/monmmo/client/ab/kb;", "party");
    public static void main(String[] a) throws Exception {
        Map<String, Set<String>> want = new TreeMap<>();
        for (String l : Files.readAllLines(Path.of(a[2]))) {
            if (!l.contains(" (method) <- ")) continue;
            String ref = l.substring(0, l.indexOf(" (method)"));
            int p = ref.indexOf('(');
            int dot = ref.lastIndexOf('.', p);
            want.computeIfAbsent(ref.substring(0, dot), k -> new TreeSet<>()).add(ref.substring(dot + 1));
        }
        int added = 0, missing = 0;
        try (ZipFile client = new ZipFile(a[0]); ZipFile in = new ZipFile(a[1]);
             ZipOutputStream out = new ZipOutputStream(new FileOutputStream(a[3]))) {
            for (Enumeration<? extends ZipEntry> en = in.entries(); en.hasMoreElements();) {
                ZipEntry e = en.nextElement();
                byte[] data = in.getInputStream(e).readAllBytes();
                String n = e.getName();
                if (n.endsWith(".class") && want.containsKey(n.substring(0, n.length() - 6))) {
                    String cn = n.substring(0, n.length() - 6);
                    ClassNode patched = new ClassNode();
                    new ClassReader(data).accept(patched, 0);
                    ClassNode orig = new ClassNode();
                    ZipEntry ce = client.getEntry(n);
                    new ClassReader(client.getInputStream(ce).readAllBytes()).accept(orig, 0);
                    for (String nd : want.get(cn)) {
                        MethodNode src = null;
                        for (MethodNode m : orig.methods) if ((m.name + m.desc).equals(nd)) src = m;
                        if (src == null) { System.err.println("NOT IN CLIENT: " + cn + "." + nd); missing++; continue; }
                        boolean dup = false;
                        for (MethodNode m : patched.methods) if ((m.name + m.desc).equals(nd)) dup = true;
                        if (dup) continue;
                        MethodNode copy = new MethodNode(src.access, src.name, src.desc, src.signature,
                            src.exceptions.toArray(new String[0]));
                        src.accept(copy);
                        // fields our overrides renamed (same type): remap inside the copied body
                        for (AbstractInsnNode ins : copy.instructions) {
                            if (ins instanceof FieldInsnNode f) {
                                String k = f.owner + "." + f.name + ":" + f.desc;
                                String nn = RENAMED.get(k);
                                if (nn != null) f.name = nn;
                            }
                        }
                        patched.methods.add(copy);
                        added++;
                    }
                    // COMPUTE_MAXS only: frames of copied bodies are kept as-is
                    ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
                    patched.accept(cw);
                    data = cw.toByteArray();
                }
                ZipEntry ne = new ZipEntry(n);
                ne.setTime(0);
                out.putNextEntry(ne);
                out.write(data);
                out.closeEntry();
            }
        }
        System.out.println("added " + added + " accessor methods, missing " + missing);
    }
}
