import java.io.*; import java.util.*; import java.util.zip.*; import org.objectweb.asm.*; import org.objectweb.asm.tree.*;
/** HideAnswered in.jar stock.jar out.jar : adds the stock dialogue class (af/cw) with one change: while Skip NPC dialogue or Auto Talk is on, a server text or Yes/No page that is already answered is not drawn.
 *  Without it the answered box stays on screen until the server closes it. The page itself is kept: a following question may reuse its text. */
public class HideAnswered implements Opcodes { static final String W="com/monmmo/client/af/cw", C=W+"$c", H="com/monmmo/client/af/h/HudLayout";
  public static void main(String[] a) throws Exception { ClassNode c=new ClassNode(); try(ZipFile z=new ZipFile(a[1])){ new ClassReader(z.getInputStream(z.getEntry(W+".class"))).accept(c,0); }
    MethodNode h=new MethodNode(ACC_PUBLIC|ACC_FINAL,"dgHideAnswered","()Z",null,null); LabelNode no=new LabelNode(), yes=new LabelNode(); InsnList l=h.instructions;
    l.add(new VarInsnNode(ALOAD,0)); l.add(new FieldInsnNode(GETFIELD,W,"l","L"+C+";")); l.add(new VarInsnNode(ASTORE,1));
    l.add(new VarInsnNode(ALOAD,1)); l.add(new JumpInsnNode(IFNULL,no));
    l.add(new VarInsnNode(ALOAD,1)); l.add(new MethodInsnNode(INVOKEVIRTUAL,C,"A","()Z")); l.add(new JumpInsnNode(IFEQ,no));
    l.add(new VarInsnNode(ALOAD,1)); l.add(new MethodInsnNode(INVOKEVIRTUAL,C,"a","()Lcom/monmmo/client/s/ae$e$ah;")); l.add(new JumpInsnNode(IFNULL,no));
    l.add(new VarInsnNode(ALOAD,1)); l.add(new MethodInsnNode(INVOKEVIRTUAL,C,"b","()L"+W+"$b;")); l.add(new MethodInsnNode(INVOKEVIRTUAL,W+"$b","ordinal","()I")); l.add(new InsnNode(ICONST_1)); l.add(new JumpInsnNode(IF_ICMPGT,no));
    l.add(new MethodInsnNode(INVOKESTATIC,H,"isInstantDialogue","()Z")); l.add(new JumpInsnNode(IFNE,yes)); l.add(new MethodInsnNode(INVOKESTATIC,H,"isAutoTalk","()Z")); l.add(new JumpInsnNode(IFEQ,no));
    l.add(yes); l.add(new InsnNode(ICONST_1)); l.add(new InsnNode(IRETURN)); l.add(no); l.add(new InsnNode(ICONST_0)); l.add(new InsnNode(IRETURN)); 
    int n=0; for(MethodNode m:c.methods) if((m.access&ACC_PUBLIC)!=0&&m.name.equals("a")&&m.desc.startsWith("(Lcom/badlogic/gdx/graphics/g2d/SpriteBatch;Lcom/badlogic/gdx/graphics/glutils/ShapeRenderer;Lcom/badlogic/gdx/graphics/OrthographicCamera;IF")) for(AbstractInsnNode i:m.instructions.toArray()) if(i instanceof FieldInsnNode f&&f.getOpcode()==GETFIELD&&f.name.equals("l")&&f.owner.equals(W)){ AbstractInsnNode t=i.getPrevious(); if(!(t instanceof VarInsnNode v&&v.var==0)) throw new Error("shape"); InsnList s=new InsnList(); LabelNode go=new LabelNode(); s.add(new VarInsnNode(ALOAD,0)); s.add(new MethodInsnNode(INVOKEVIRTUAL,W,"dgHideAnswered","()Z")); s.add(new JumpInsnNode(IFEQ,go)); s.add(new InsnNode(RETURN)); s.add(go); m.instructions.insertBefore(t,s); n++; break; }
    if(n!=1) throw new Error("draw method not found: "+n); c.methods.add(h);
    ClassWriter w=new ClassWriter(ClassWriter.COMPUTE_FRAMES|ClassWriter.COMPUTE_MAXS){ protected String getCommonSuperClass(String x,String y){ return "java/lang/Object"; } };
    // only the two changed methods need new frames; the rest keep theirs
    ClassWriter keep=new ClassWriter(ClassWriter.COMPUTE_MAXS); for(MethodNode m:c.methods){ if(m==h){ Object[] loc={W,C}; no.getClass(); m.instructions.insert(no,new FrameNode(F_FULL,2,loc,0,new Object[0])); m.instructions.insert(yes,new FrameNode(F_FULL,2,loc,0,new Object[0])); } }
    for(MethodNode m:c.methods) for(AbstractInsnNode i:m.instructions.toArray()) if(i instanceof MethodInsnNode q&&q.name.equals("dgHideAnswered")){ LabelNode g=((JumpInsnNode)i.getNext()).label; m.instructions.insert(g,new FrameNode(F_SAME,0,null,0,null)); }
    c.accept(keep); byte[] out=keep.toByteArray();
    try(ZipFile z=new ZipFile(a[0]); ZipOutputStream o=new ZipOutputStream(new BufferedOutputStream(new FileOutputStream(a[2])))){ for(ZipEntry e:Collections.list(z.entries())){ if(e.getName().equals(W+".class")) throw new Error("already patched"); ZipEntry x=new ZipEntry(e.getName()); o.putNextEntry(x); z.getInputStream(e).transferTo(o); o.closeEntry(); } o.putNextEntry(new ZipEntry(W+".class")); o.write(out); o.closeEntry(); }
    System.out.println("answered dialogue pages are hidden (af/cw)"); } }
