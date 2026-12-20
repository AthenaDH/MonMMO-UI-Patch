import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;
public class Graft {
    // args: outDir androidJar graft.tsv   (lines: class \t name \t desc)
    public static void main(String[] a) throws Exception {
        ZipFile z=new ZipFile(a[1]);
        Map<String,List<String[]>> by=new LinkedHashMap<>();
        for (String l: Files.readAllLines(Paths.get(a[2]))) { String[] p=l.split("\t"); if(p.length<3) continue; by.computeIfAbsent(p[0],k->new ArrayList<>()).add(p); }
        for (var e: by.entrySet()) {
            Path f=Paths.get(a[0]).resolve(e.getKey()+".class");
            ClassNode dst=new ClassNode(); new ClassReader(Files.readAllBytes(f)).accept(dst,0);
            ClassNode src=new ClassNode(); new ClassReader(z.getInputStream(z.getEntry(e.getKey()+".class")).readAllBytes()).accept(src,0);
            for (String[] p: e.getValue()) {
                MethodNode found=null;
                for (MethodNode m: src.methods) if (m.name.equals(p[1])&&m.desc.equals(p[2])) found=m;
                if (found==null) { System.out.println("GRAFT-NOT-FOUND "+String.join(" ",p)); continue; }
                dst.methods.add(found); System.out.println("grafted "+e.getKey()+"."+p[1]+p[2]);
            }
            ClassWriter cw=new ClassWriter(0); dst.accept(cw); Files.write(f,cw.toByteArray());
        }
    }
}
