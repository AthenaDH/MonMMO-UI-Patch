import java.io.*;import java.nio.file.*;import java.util.*;import java.util.zip.*;import org.objectweb.asm.*;import org.objectweb.asm.tree.*;import org.objectweb.asm.tree.analysis.*;
/** PatchP dump X.jar class name+desc          -> print the method in .R text
 *  PatchP S.jar N.jar P.jar out.jar dir extra -> replace methods in P (input of Merge3) by <dir>/*.O and add the classes under <extra>.
 *  First line of a .O file: "// class name+desc". */
public class PatchP{
 static byte[] get(String j,String c)throws Exception{try(ZipFile z=new ZipFile(j)){var e=z.getEntry(c+".class");return e==null?null:z.getInputStream(e).readAllBytes();}}
 public static void main(String[] a)throws Exception{
  if(a[0].equals("dump")){ClassNode c=Merge3.node(get(a[1],a[2]));for(var m:c.methods)if((m.name+m.desc).equals(a[3]))System.out.print(Merge3.text(m));return;}
  Map<String,ClassNode> ch=new LinkedHashMap<>();
  for(String j:List.of(a[0],a[1],a[2]))try(ZipFile z=new ZipFile(j)){for(var e:Collections.list(z.entries()))if(e.getName().endsWith(".class")){ClassReader r=new ClassReader(z.getInputStream(e).readAllBytes());if((r.getAccess()&512)!=0)Merge3.ITF.add(r.getClassName());}}
  try(var d=Files.list(Path.of(a[4]))){for(Path p:d.filter(x->x.toString().endsWith(".O")).sorted().toList()){String t=Files.readString(p);String[] h=t.split("\\R",2)[0].substring(3).trim().split(" ");
   ClassNode c=ch.get(h[0]);if(c==null){byte[] b=get(a[2],h[0]);if(b==null)throw new RuntimeException("not in P: "+h[0]);c=new ClassNode();new ClassReader(b).accept(c,ClassReader.SKIP_FRAMES);ch.put(h[0],c);}
   for(String j:List.of(a[0],a[2],a[1])){byte[] b=get(j,h[0]);if(b!=null)for(var m:Merge3.node(b).methods)Merge3.proto(m);}
   MethodNode m=Merge3.mm(c,h[1]);if(m==null){int q=h[1].indexOf('(');m=new MethodNode(17,h[1].substring(0,q),h[1].substring(q),null,null);m.maxLocals=Type.getArgumentsAndReturnSizes(m.desc)>>2;c.methods.add(m);}
   Merge3.assemble(m,t,p.getFileName().toString());int ms=m.maxStack;m.maxStack=200;new Analyzer<>(new BasicVerifier()).analyze(c.name,m);m.maxStack=ms;System.out.println("override "+h[0]+" "+h[1]);}}
  try(ZipFile z=new ZipFile(a[2]);ZipOutputStream o=new ZipOutputStream(new FileOutputStream(a[3]))){for(var e:Collections.list(z.entries())){byte[] b=z.getInputStream(e).readAllBytes();String n=e.getName();if(n.endsWith(".class")&&ch.containsKey(n.substring(0,n.length()-6))){ClassNode cc=ch.get(n.substring(0,n.length()-6));cc.innerClasses.removeIf(q->q.name.startsWith("com/monmmo/client/z/h/fj$"));ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_MAXS);ch.get(n.substring(0,n.length()-6)).accept(w);b=w.toByteArray();}
    if(a.length>5&&Files.exists(Path.of(a[5],n)))continue;o.putNextEntry(new ZipEntry(n));o.write(b);}
   if(a.length>5){Path x=Path.of(a[5]);try(var f=Files.walk(x)){for(Path p:f.filter(q->q.toString().endsWith(".class")).toList()){o.putNextEntry(new ZipEntry(x.relativize(p).toString().replace('\\','/')));o.write(Files.readAllBytes(p));System.out.println("add "+x.relativize(p));}}}}
 }}
