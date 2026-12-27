import java.io.*;import java.nio.file.*;import java.util.*;import java.util.zip.*;import org.objectweb.asm.*;import org.objectweb.asm.tree.*;import org.objectweb.asm.tree.analysis.*;
/** Override M.jar S.jar N.jar P.jar out.jar class key=file.R ... -key(remove) ... +entry=file(replace zip entry) */
public class PostOverride{public static void main(String[] a)throws Exception{
 var M=Merge3.read(a[0]);String c=a[5];ClassNode n=new ClassNode();new ClassReader(M.get(c+".class")).accept(n,0);
 for(int i=1;i<4;i++){ClassNode x=Merge3.node(Merge3.read(a[i]).get(c+".class"));for(var m:x.methods)Merge3.proto(m);}
 for(int i=6;i<a.length;i++){String s=a[i];
  if(s.startsWith("-")){if(!n.methods.removeIf(m->(m.name+m.desc).equals(s.substring(1))))throw new Exception("no "+s);continue;}
  int q=s.lastIndexOf('=');String k=s.substring(0,q);byte[] f=Files.readAllBytes(Path.of(s.substring(q+1)));
  if(k.startsWith("+")){M.put(k.substring(1),f);continue;}
  MethodNode m=Merge3.mm(n,k);if(m==null)throw new Exception("no "+k);Merge3.assemble(m,new String(f,"UTF-8"),k);m.maxStack=200;new Analyzer<>(new BasicVerifier()).analyze(c,m);}
 ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_FRAMES){protected String getCommonSuperClass(String x,String y){return x.equals(y)?x:"java/lang/Object";}};n.accept(w);M.put(c+".class",w.toByteArray());
 try(var z=new ZipOutputStream(new FileOutputStream(a[4]))){for(var e:M.entrySet()){z.putNextEntry(new ZipEntry(e.getKey()));z.write(e.getValue());}}}}
