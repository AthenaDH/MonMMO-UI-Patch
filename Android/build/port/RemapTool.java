import org.objectweb.asm.*;
import org.objectweb.asm.commons.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;
public class RemapTool {
    static Map<String,String> C=new HashMap<>(), F=new HashMap<>(), M=new HashMap<>(), S=new HashMap<>();
    static Set<String> OUT=new HashSet<>();
    static Map<String,Set<String>> FT=new HashMap<>(), MT=new HashMap<>();
    public static void main(String[] a) throws Exception {
        for (String l: Files.readAllLines(Paths.get(a[1]))) {
            String[] p=l.split("\t");
            switch (p[0]) { case "C": C.put(p[1],p[2]); break; case "F": F.put(p[1]+"."+p[2],p[3]); break;
              case "M": M.put(p[1]+"."+p[2]+p[3],p[4]); break; case "S": S.put(p[1],p[2]); break; }
        }
        Remapper r=new Remapper() {
            public String map(String n){ String v=C.get(n); return v!=null?v:n; }
            public String mapFieldName(String o,String n,String d){ for(String c=o;c!=null;c=S.get(c)){ String v=F.get(c+"."+n); if(v!=null) return v; } Set<String> t=FT.get(o); return (t!=null&&t.contains(n)&&!F.containsKey(o+"."+n))? n+"_dg" : n; }
            public String mapMethodName(String o,String n,String d){ for(String c=o;c!=null;c=S.get(c)){ String v=M.get(c+"."+n+d); if(v!=null) return v; } Set<String> t=MT.get(o); return (t!=null&&!n.startsWith("<")&&t.contains(n+mapMethodDesc(d))&&!M.containsKey(o+"."+n+d))? n+"_dg" : n; }
        };
        // targets already taken per owner, so unmapped (new) members never collide with mapped Android names
        for (var e: F.entrySet()) { String o=e.getKey().substring(0,e.getKey().lastIndexOf('.')); FT.computeIfAbsent(o,k->new HashSet<>()).add(e.getValue()); }
        Remapper dr=new Remapper(){ public String map(String n){ String v=C.get(n); return v!=null?v:n; } };
        for (var e: M.entrySet()) { String k=e.getKey(); int p=k.indexOf('('); int d=k.lastIndexOf('.',p); String o=k.substring(0,d); String desc=k.substring(p); MT.computeIfAbsent(o,x->new HashSet<>()).add(e.getValue()+dr.mapMethodDesc(desc)); }
        Path in=Paths.get(a[0]), out=Paths.get(a[2]);
        try (var st0=Files.walk(in)) { for (Path p: (Iterable<Path>)st0::iterator) { if(!p.toString().endsWith(".class")) continue; OUT.add(r.map(new ClassReader(Files.readAllBytes(p)).getClassName())); } }
        try (var st=Files.walk(in)) { for (Path p: (Iterable<Path>)st::iterator) {
            if(!p.toString().endsWith(".class")) continue;
            ClassReader cr=new ClassReader(Files.readAllBytes(p));
            ClassWriter cw=new ClassWriter(0);
            ClassVisitor nv=new ClassVisitor(Opcodes.ASM9,cw){
                public void visitNestMember(String n){ if(OUT.contains(n)) super.visitNestMember(n); }
                public void visitNestHost(String n){ if(OUT.contains(n)) super.visitNestHost(n); }
            };
            cr.accept(new ClassRemapper(nv,r),0);
            String nn=r.map(cr.getClassName());
            Path o=out.resolve(nn+".class"); Files.createDirectories(o.getParent()==null?out:o.getParent()); Files.write(o,cw.toByteArray());
            System.out.println(cr.getClassName()+" -> "+nn);
        }}
    }
}
