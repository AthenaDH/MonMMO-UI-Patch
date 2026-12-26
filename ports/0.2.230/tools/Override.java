import java.util.*; import java.util.zip.*; import java.io.*; import java.nio.file.*;
import org.objectweb.asm.*; import org.objectweb.asm.tree.*;
/** Override P.jar S.jar N.jar outP.jar outS.jar list.txt
 *  "drop <class>"            : leave a patch-only class out of the patch jar (also from nest and inner class lists)
 *  "method <class> <namedesc>": make Merge3 see this 0.2.230 method as changed on both sides, so <base>.R is applied to it. */
public class Override { 
  static Map<String,byte[]> read(String f) throws Exception { Map<String,byte[]> r=new TreeMap<>(); try(ZipFile z=new ZipFile(f)){ for(var e:Collections.list(z.entries())) if(!e.isDirectory()) r.put(e.getName(),z.getInputStream(e).readAllBytes()); } return r; }
  static ClassNode node(byte[] b){ ClassNode c=new ClassNode(); new ClassReader(b).accept(c,0); return c; }
  static byte[] bytes(ClassNode c){ ClassWriter w=new ClassWriter(0); c.accept(w); return w.toByteArray(); }
  static byte[] put(byte[] to,byte[] nb,String k,int nops) throws Exception { ClassNode c=node(to), n=node(nb); MethodNode m=null; for(var x:n.methods) if((x.name+x.desc).equals(k)) m=x; if(m==null) throw new Exception("0.2.230 has no "+n.name+" "+k);
    for(int i=0;i<nops;i++) m.instructions.insert(new InsnNode(Opcodes.NOP)); c.methods.removeIf(x->(x.name+x.desc).equals(k)); c.methods.add(m); c.version=Math.max(c.version,n.version); return bytes(c); }
  static void write(Map<String,byte[]> m,String f) throws Exception { try(var o=new ZipOutputStream(new FileOutputStream(f))){ for(var e:m.entrySet()){ o.putNextEntry(new ZipEntry(e.getKey())); o.write(e.getValue()); o.closeEntry(); } } }
  public static void main(String[] a) throws Exception { var P=read(a[0]); var S=read(a[1]); var N=read(a[2]);
    for(String l:Files.readAllLines(Path.of(a[5]))){ l=l.strip(); if(l.isEmpty()||l.startsWith("#")) continue; String[] q=l.split(" "); String e=q[1]+".class";
      if(q[0].equals("drop")){ if(P.remove(e)==null) throw new Exception("not in patch "+q[1]);
        for(var x:P.entrySet()) if(x.getKey().endsWith(".class")){ ClassNode c=node(x.getValue()); boolean h=c.innerClasses.removeIf(i->i.name.equals(q[1])); if(c.nestMembers!=null) h|=c.nestMembers.remove(q[1]); if(h) x.setValue(bytes(c)); } }
      else { byte[] n=N.get(e); if(n==null||S.get(e)==null) throw new Exception("needs a stock twin on both sides "+q[1]); P.put(e,put(P.getOrDefault(e,n),n,q[2],2)); S.put(e,put(S.get(e),n,q[2],1)); } }
    write(P,a[3]); write(S,a[4]); } }
