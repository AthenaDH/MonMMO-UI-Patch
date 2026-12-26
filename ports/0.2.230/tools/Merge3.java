import java.io.*; import java.nio.file.*; import java.util.*; import java.util.zip.*;
import org.objectweb.asm.*; import org.objectweb.asm.tree.*; import org.objectweb.asm.util.*; import org.objectweb.asm.tree.analysis.*;
/** Merge3 S.jar(stock old, renamed) N.jar(stock new) P.jar(patch, renamed) out.jar report.txt [rules.txt]
 *  Method level three-way merge. rules: "class name desc = patch|new" decides conflicts. */
public class Merge3 {
  static Map<String,byte[]> read(String f) throws Exception { Map<String,byte[]> r=new TreeMap<>(); try(ZipFile z=new ZipFile(f)){ for(var e:Collections.list(z.entries())) if(!e.isDirectory()) r.put(e.getName(),z.getInputStream(e).readAllBytes()); } return r; }
  static ClassNode node(byte[] b){ if(b==null) return null; ClassNode c=new ClassNode(); new ClassReader(b).accept(c,0);
    for(MethodNode m:c.methods){ boolean head=true;
      for(AbstractInsnNode i=m.instructions.getFirst();i!=null;){ AbstractInsnNode nx=i.getNext();
        if(i instanceof MethodInsnNode f&&f.getOpcode()==Opcodes.INVOKESPECIAL&&f.owner.equals(c.name)&&!f.name.startsWith("<")&&(c.access&Opcodes.ACC_INTERFACE)==0) f.setOpcode(Opcodes.INVOKEVIRTUAL);
        if(head&&i.getOpcode()>=0){ AbstractInsnNode l=real(i.getNext()), k=l==null?null:real(l.getNext());
          if(i.getOpcode()==Opcodes.ALOAD&&l instanceof LdcInsnNode d&&"".equals(d.cst)&&k instanceof MethodInsnNode q&&q.name.equals("checkNotNullParameter")){ nx=k.getNext(); m.instructions.remove(i);m.instructions.remove(l);m.instructions.remove(k); }
          else head=false; }
        i=nx; } }
    return c; }
  static AbstractInsnNode real(AbstractInsnNode i){ while(i!=null&&i.getOpcode()<0) i=i.getNext(); return i; }
  static String text(MethodNode m){
    if(m==null) return null; Map<LabelNode,Integer> L=new HashMap<>(); StringBuilder s=new StringBuilder(); int k=0;
    Set<LabelNode> used=new HashSet<>();
    for(AbstractInsnNode i:m.instructions){ if(i instanceof JumpInsnNode j) used.add(j.label); if(i instanceof TableSwitchInsnNode t){used.add(t.dflt);used.addAll(t.labels);} if(i instanceof LookupSwitchInsnNode t){used.add(t.dflt);used.addAll(t.labels);} }
    for(TryCatchBlockNode t:m.tryCatchBlocks){used.add(t.start);used.add(t.end);used.add(t.handler);}
    for(AbstractInsnNode i:m.instructions) if(i instanceof LabelNode l && used.contains(l)) L.put(l,k++);
    for(AbstractInsnNode i:m.instructions){ int o=i.getOpcode();
      if(i instanceof LabelNode l){ if(L.containsKey(l)) s.append("L"+L.get(l)+":\n"); continue; } if(o<0) continue;
      s.append(Printer.OPCODES[o]).append(' ');
      if(i instanceof VarInsnNode v) s.append(v.var); else if(i instanceof FieldInsnNode f) s.append(f.owner+"."+f.name+":"+f.desc); else if(i instanceof MethodInsnNode f) s.append(f.owner+"."+f.name+f.desc);
      else if(i instanceof TypeInsnNode t) s.append(t.desc); else if(i instanceof IntInsnNode t) s.append(t.operand); else if(i instanceof LdcInsnNode t) s.append(cst(t.cst));
      else if(i instanceof IincInsnNode t) s.append(t.var+" "+t.incr); else if(i instanceof JumpInsnNode j) s.append("L"+L.get(j.label));
      else if(i instanceof InvokeDynamicInsnNode d) s.append(d.name+d.desc+Arrays.toString(d.bsmArgs).replace("\\","\\\\").replace("\n","\\n").replace("\r","\\r")); else if(i instanceof MultiANewArrayInsnNode a) s.append(a.desc+a.dims);
      else if(i instanceof TableSwitchInsnNode t){ s.append(t.min+".."+t.max+" L"+L.get(t.dflt)); for(var l:t.labels) s.append(" L"+L.get(l)); }
      else if(i instanceof LookupSwitchInsnNode t){ s.append(t.keys+" L"+L.get(t.dflt)); for(var l:t.labels) s.append(" L"+L.get(l)); }
      s.append('\n'); }
    for(TryCatchBlockNode t:m.tryCatchBlocks) s.append("TRY L"+L.get(t.start)+" L"+L.get(t.end)+" L"+L.get(t.handler)+" "+t.type+"\n");
    return s.toString(); }
  static String cst(Object c){ if(c instanceof String x) return "\""+x.replace("\\","\\\\").replace("\n","\\n").replace("\r","\\r")+"\""; if(c instanceof Float) return c+"f"; if(c instanceof Double) return c+"d"; if(c instanceof Long) return c+"l"; return c.toString(); }
  static Map<String,AbstractInsnNode> PROTO=new HashMap<>();
  static void proto(MethodNode m){ if(m==null) return; String[] t=text(m).split("\n"); int k=0; for(AbstractInsnNode i:m.instructions){ if(i.getOpcode()<0) continue; while(t[k].endsWith(":")&&!t[k].contains(" ")) k++; if(i instanceof InvokeDynamicInsnNode||i instanceof LdcInsnNode) PROTO.putIfAbsent(t[k].trim(),i); k++; } }
  static final Map<String,Integer> OP=new HashMap<>(); static { for(int i=0;i<Printer.OPCODES.length;i++) if(!Printer.OPCODES[i].isEmpty()) OP.put(Printer.OPCODES[i],i); }
  static void assemble(MethodNode m,String src,String where){ InsnList il=new InsnList(); m.tryCatchBlocks=new ArrayList<>(); m.localVariables=null; m.visibleLocalVariableAnnotations=null; m.invisibleLocalVariableAnnotations=null; Map<String,LabelNode> L=new HashMap<>(); java.util.function.Function<String,LabelNode> lb=x->L.computeIfAbsent(x,y->new LabelNode()); Set<String> def=new HashSet<>(), use=new HashSet<>(); int max=0,ln=0;
    for(String raw:src.split("\n")){ ln++; String l=raw.strip(); if(l.isEmpty()||l.startsWith("//")) continue; try {
      if(l.matches("[A-Z]\\d+:")){ String x=l.substring(0,l.length()-1); if(!def.add(x)) throw new RuntimeException("dup label"); il.add(lb.apply(x)); continue; }
      if(l.startsWith("TRY ")){ String[] q=l.split(" "); for(int i=1;i<4;i++) use.add(q[i]); m.tryCatchBlocks.add(new TryCatchBlockNode(lb.apply(q[1]),lb.apply(q[2]),lb.apply(q[3]),q[4].equals("null")?null:q[4])); continue; }
      int sp=l.indexOf(' '); String o=sp<0?l:l.substring(0,sp), r=sp<0?"":l.substring(sp+1); int op=OP.get(o); AbstractInsnNode p=PROTO.get(l);
      if(p!=null){ il.add(p.clone(new HashMap<>())); continue; }
      if(op==Opcodes.LDC){ Object c; if(r.startsWith("\"")) c=r.substring(1,r.length()-1).replace("\\n","\n"); else if(r.endsWith("f")) c=Float.parseFloat(r.substring(0,r.length()-1)); else if(r.endsWith("d")) c=Double.parseDouble(r.substring(0,r.length()-1)); else if(r.endsWith("l")) c=Long.parseLong(r.substring(0,r.length()-1)); else c=Integer.parseInt(r); il.add(new LdcInsnNode(c)); }
      else if(op==Opcodes.INVOKEDYNAMIC) throw new RuntimeException("unknown indy");
      else if(op>=Opcodes.GETSTATIC&&op<=Opcodes.PUTFIELD){ int c=r.indexOf(':'), d=r.lastIndexOf('.',c); il.add(new FieldInsnNode(op,r.substring(0,d),r.substring(d+1,c),r.substring(c+1))); }
      else if(op>=Opcodes.INVOKEVIRTUAL&&op<=Opcodes.INVOKEINTERFACE){ int c=r.indexOf('('), d=r.lastIndexOf('.',c); String ow=r.substring(0,d); il.add(new MethodInsnNode(op,ow,r.substring(d+1,c),r.substring(c),op==Opcodes.INVOKEINTERFACE||ITF.contains(ow))); }
      else if(op==Opcodes.NEW||op==Opcodes.ANEWARRAY||op==Opcodes.CHECKCAST||op==Opcodes.INSTANCEOF) il.add(new TypeInsnNode(op,r));
      else if(op==Opcodes.BIPUSH||op==Opcodes.SIPUSH||op==Opcodes.NEWARRAY) il.add(new IntInsnNode(op,Integer.parseInt(r)));
      else if(op==Opcodes.IINC){ String[] q=r.split(" "); il.add(new IincInsnNode(Integer.parseInt(q[0]),Integer.parseInt(q[1]))); }
      else if(op>=Opcodes.IFEQ&&op<=Opcodes.JSR||op==Opcodes.IFNULL||op==Opcodes.IFNONNULL){ use.add(r); il.add(new JumpInsnNode(op,lb.apply(r))); }
      else if(op==Opcodes.TABLESWITCH){ String[] q=r.split(" "); String[] mm=q[0].split("\\.\\."); LabelNode[] x=new LabelNode[q.length-2]; for(int i=1;i<q.length;i++) use.add(q[i]); for(int i=2;i<q.length;i++) x[i-2]=lb.apply(q[i]); il.add(new TableSwitchInsnNode(Integer.parseInt(mm[0]),Integer.parseInt(mm[1]),lb.apply(q[1]),x)); }
      else if(op==Opcodes.LOOKUPSWITCH){ int c=r.indexOf(']'); String ks=r.substring(1,c); int[] k=ks.isEmpty()?new int[0]:Arrays.stream(ks.split(", ")).mapToInt(Integer::parseInt).toArray(); String[] q=r.substring(c+2).split(" "); LabelNode[] x=new LabelNode[q.length-1]; for(String z:q) use.add(z); for(int i=1;i<q.length;i++) x[i-1]=lb.apply(q[i]); il.add(new LookupSwitchInsnNode(lb.apply(q[0]),k,x)); }
      else if(op>=Opcodes.ILOAD&&op<=Opcodes.ALOAD||op>=Opcodes.ISTORE&&op<=Opcodes.ASTORE){ int v=Integer.parseInt(r); max=Math.max(max,v+2); il.add(new VarInsnNode(op,v)); }
      else if(r.isEmpty()) il.add(new InsnNode(op)); else throw new RuntimeException("cannot parse");
      } catch(RuntimeException e){ throw new RuntimeException(where+":"+ln+" "+l+" : "+e); } }
    use.removeAll(def); if(!use.isEmpty()) throw new RuntimeException(where+" undefined labels "+use); m.instructions=il; m.maxLocals=Math.max(m.maxLocals,max+2); }
  static Set<String> ITF=new HashSet<>();
  static MethodNode mm(ClassNode c,String k){ if(c==null) return null; for(MethodNode m:c.methods) if((m.name+m.desc).equals(k)) return m; return null; }
  public static void main(String[] a) throws Exception {
    var S=read(a[0]); var N=read(a[1]); var P=read(a[2]); Map<String,String> rules=new HashMap<>();
    if(a.length>5&&!a[5].equals("none")) for(String l:Files.readAllLines(Path.of(a[5]))) if(l.contains(" = ")&&!l.startsWith("#")){ var x=l.split(" = "); rules.put(x[0].trim(),x[1].trim()); }
    Path res=a.length>6?Path.of(a[6]):null; List<String> used=new ArrayList<>(); ClassLoader HL=new java.net.URLClassLoader(Arrays.stream(new File(a[1]).getAbsoluteFile().getParentFile().listFiles((d,n)->n.endsWith(".jar")&&!n.contains("DarkGlass"))).map(f->{try{return f.toURI().toURL();}catch(Exception e){throw new RuntimeException(e);}}).toArray(java.net.URL[]::new),ClassLoader.getPlatformClassLoader()); Map<String,String[]> H=new HashMap<>();
    for(var J:List.of(S,N,P)) for(var e:J.entrySet()) if(e.getKey().endsWith(".class")){ ClassReader r=new ClassReader(e.getValue()); if((r.getAccess()&512)!=0) ITF.add(r.getClassName()); }
    Path dump=Path.of(a[4]).resolveSibling("conflicts"); if(Files.exists(dump)) try(var w=Files.walk(dump)){ for(Path p:w.sorted(Comparator.reverseOrder()).toList()) Files.delete(p); } Files.createDirectories(dump);
    StringBuilder R=new StringBuilder(); int nc=0,same=0,whole=0; Set<String> wr=new HashSet<>();
    try(ZipOutputStream zo=new ZipOutputStream(new FileOutputStream(a[3]))){
      for(var e:P.entrySet()){ String n=e.getKey(); if(!n.endsWith(".class")) continue; ClassNode p=node(e.getValue()), s=node(S.get(n)), nw=node(N.get(n)); ClassNode out;
        String sh=n.replace(".class","");
        if(s==null&&nw==null){ out=p; whole++; }
        else if(nw==null){ R.append("GONE "+sh+" (stock class has no 0.2.230 twin)\n"); out=p; }
        else if(s==null){ R.append("CLASH "+sh+" patch-only class name exists in 0.2.230\n"); out=p; }
        else {
          out=nw; out.access|=p.access&(Opcodes.ACC_PUBLIC); if((p.access&Opcodes.ACC_FINAL)==0) out.access&=~Opcodes.ACC_FINAL; out.version=Math.max(out.version,p.version);
          Set<String> sf=new HashSet<>(); for(var f:s.fields) sf.add(f.name+" "+f.desc);
          for(var f:p.fields){ FieldNode t=null; for(var g:nw.fields) if(g.name.equals(f.name)&&g.desc.equals(f.desc)) t=g;
            if(t!=null){ int vis=7; int o=t.access&vis,q=f.access&vis; if(q==1||o==2) t.access=(t.access&~vis)|q; if((f.access&16)==0) t.access&=~16; }
            else { out.fields.add(f); R.append((sf.contains(f.name+" "+f.desc)?"F-OLD ":"F-ADD ")+sh+" "+f.name+" "+f.desc+"\n"); } }
          if(out.permittedSubclasses!=null&&p.permittedSubclasses!=null) for(var x:p.permittedSubclasses) if(!out.permittedSubclasses.contains(x)) out.permittedSubclasses.add(x); if(out.permittedSubclasses!=null&&p.permittedSubclasses==null) out.permittedSubclasses=null;
          for(var i:p.interfaces) if(!s.interfaces.contains(i)&&!out.interfaces.contains(i)) out.interfaces.add(i);
          for(var ic:p.innerClasses){ boolean h=false; for(var o:out.innerClasses) h|=o.name.equals(ic.name); if(!h) out.innerClasses.add(ic); }
          if(p.nestHostClass!=null&&out.nestHostClass==null&&P.containsKey(p.nestHostClass+".class")){ out.nestHostClass=p.nestHostClass; out.nestMembers=null; }
          if(p.nestMembers!=null&&out.nestHostClass==null){ if(out.nestMembers==null) out.nestMembers=new ArrayList<>(); for(var x:p.nestMembers) if(!out.nestMembers.contains(x)) out.nestMembers.add(x); }
          for(MethodNode m:s.methods) proto(m); for(MethodNode m:p.methods) proto(m); for(MethodNode m:nw.methods) proto(m);
          for(MethodNode m:p.methods){ String k=m.name+m.desc; MethodNode sm=mm(s,k), nm=mm(nw,k); String pt=text(m),st=text(sm),nt=text(nm);
            if(sm==null){ if(nm!=null) R.append("M-CLASH "+sh+" "+k+"\n"); else { out.methods.add(m); R.append("M-ADD "+sh+" "+k+"\n"); } continue; }
            if(nm!=null&&((m.access&7)==1)) nm.access=(nm.access&~7)|1;
            if(pt.equals(st)){ if(nm==null) R.append("M-DROPPED "+sh+" "+k+" (unchanged by patch, gone upstream)\n"); same++; continue; }
            if(nm==null){ out.methods.add(m); R.append("M-GONE "+sh+" "+k+" patched, no upstream twin\n"); continue; }
            if(pt.equals(nt)) continue;
            String b=(sh.replace("com/monmmo/client/","")+"#"+k).replaceAll("[^A-Za-z0-9_$#]+","_"); if(b.length()>120) b=b.substring(0,110)+Integer.toHexString(b.hashCode());
            if(res!=null){ Path r1=res.resolve(b+".R"), r2=res.resolve(b+".M"); Path r=Files.exists(r1)?r1:Files.exists(r2)?r2:null; if(r!=null){ InsnList keep=nm.instructions; var kt=nm.tryCatchBlocks; int kl=nm.maxLocals, ks=nm.maxStack; try { assemble(nm,Files.readString(r),r.getFileName().toString()); int hs=nm.maxStack; nm.maxStack=200; new Analyzer<>(new BasicVerifier()).analyze(sh,nm); nm.maxStack=hs; } catch(Exception ex){ nm.instructions=keep; nm.tryCatchBlocks=kt; nm.maxLocals=kl; nm.maxStack=ks; String q=String.valueOf(ex.getMessage()); R.append("BADMERGE "+r.getFileName()+" : "+q+"\n"); System.out.println("BADMERGE "+r.getFileName()+" : "+q); nc++; continue; } used.add(r.getFileName().toString()); R.append("RESOLVED "+r.getFileName()+"\n"); continue; } }
            String rule=rules.get(sh+" "+k); boolean ok=st.equals(nt);
            if(!ok&&rule==null){ nc++; int pd=diff(st,pt), nd=diff(st,nt); R.append("CONFLICT "+sh+" "+k+" lines="+st.split("\n").length+" patchdiff="+pd+" newdiff="+nd+"\n");
              Files.writeString(dump.resolve(b+".S"),st); Files.writeString(dump.resolve(b+".P"),pt); Files.writeString(dump.resolve(b+".N"),nt); }
            else if(ok) R.append("TAKE "+sh+" "+k+"\n");
            if(ok||(rule!=null&&rule.equals("patch"))){ m.access=nm.access|(m.access&1); out.methods.set(out.methods.indexOf(nm),m); } }
        }
        ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_FRAMES){ protected String getCommonSuperClass(String x,String y){ if(x.equals(y)) return x; List<String> c=chain(x), d=chain(y); if(c.contains("#I")||d.contains("#I")) return "java/lang/Object"; for(String q:c) if(d.contains(q)) return q; return "java/lang/Object"; }
          List<String> chain(String x){ List<String> r=new ArrayList<>(); while(x!=null){ byte[] b=P.get(x+".class"); if(N.containsKey(x+".class")) b=N.get(x+".class"); if(b==null) try(InputStream is=HL.getResourceAsStream(x+".class")){ if(is==null) throw new RuntimeException("no class "+x); b=is.readAllBytes(); }catch(IOException e){throw new RuntimeException(e);} ClassReader cr=new ClassReader(b); if((cr.getAccess()&512)!=0) return List.of("#I"); r.add(x); x=cr.getSuperName(); } return r; } }; try{ out.accept(w); }catch(RuntimeException ex){ throw new RuntimeException("writing "+n,ex); } zo.putNextEntry(new ZipEntry(n)); zo.write(w.toByteArray()); wr.add(n);
      } }
    Files.writeString(Path.of(a[4]),R); System.out.println("classes "+wr.size()+" patch-only "+whole+" unchanged methods "+same+" CONFLICTS "+nc); }
  static int diff(String x,String y){ Map<String,Integer> c=new HashMap<>(); for(String l:x.split("\n")) c.merge(l.replaceAll("L\\d+","L"),1,Integer::sum); for(String l:y.split("\n")) c.merge(l.replaceAll("L\\d+","L"),-1,Integer::sum); int d=0; for(int v:c.values()) d+=Math.abs(v); return d; }
}
