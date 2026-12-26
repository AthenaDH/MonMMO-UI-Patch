import java.io.*;
import java.util.*;
import java.util.zip.*;
import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;

/**
 * FixBox in.jar out.jar
 * 0.2.230 added a trailing boolean to the stock battle-box method dg.a(ZFLjava/lang/String;IFIILjava/lang/String;Ljava/lang/Float;ZILTexture;List;ZI)a,
 * so the merge kept our Dark Glass hook (dh() -> dgBox) in the old 15-parameter overload that nobody calls any more.
 * This puts the hook into the live 16-parameter method (right after the box rectangle is computed) and drops the dead overload.
 */
public class FixBox {
    static final String DG = "com/monmmo/client/af/b/dg";
    static final String A = "Lcom/monmmo/client/af/m/a;";
    static final String HEAD = "(ZFLjava/lang/String;IFIILjava/lang/String;Ljava/lang/Float;ZILcom/badlogic/gdx/graphics/Texture;Ljava/util/List;ZI";
    static final String OLD = HEAD + ")" + A, NEW = HEAD + "Z)" + A;

    public static void main(String[] args) throws Exception {
        Map<String, byte[]> m = new LinkedHashMap<>();
        try (ZipFile z = new ZipFile(args[0])) {
            for (var e : Collections.list(z.entries())) if (!e.isDirectory()) m.put(e.getName(), z.getInputStream(e).readAllBytes());
        }
        ClassNode n = new ClassNode();
        new ClassReader(m.get(DG + ".class")).accept(n, 0);
        MethodNode live = null, dead = null, box = null, dh = null;
        for (MethodNode x : n.methods) {
            if (x.name.equals("a") && x.desc.equals(NEW) && (x.access & Opcodes.ACC_STATIC) == 0) live = x;
            if (x.name.equals("a") && x.desc.equals(OLD) && (x.access & Opcodes.ACC_STATIC) == 0) dead = x;
            if (x.name.equals("dgBox")) box = x;
            if (x.name.equals("dh") && x.desc.equals("()Z")) dh = x;
        }
        if (live == null || box == null || dh == null) throw new Exception("live=" + live + " dgBox=" + box + " dh=" + dh);
        for (var i : live.instructions) if (i instanceof MethodInsnNode q && q.name.equals("dgBox")) throw new Exception("already fixed");
        AbstractInsnNode at = null;
        for (var i : live.instructions) if (i instanceof VarInsnNode v && v.getOpcode() == Opcodes.ASTORE && v.var == 21) { at = v; break; }
        if (at == null) throw new Exception("no astore 21");
        LabelNode skip = new LabelNode();
        InsnList l = new InsnList();
        l.add(new VarInsnNode(Opcodes.ALOAD, 0));
        l.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, DG, "dh", "()Z", false));
        l.add(new JumpInsnNode(Opcodes.IFEQ, skip));
        l.add(new VarInsnNode(Opcodes.ALOAD, 0));
        l.add(new VarInsnNode(Opcodes.ALOAD, 21));    // box rectangle
        l.add(new VarInsnNode(Opcodes.ILOAD, 1));     // self
        l.add(new VarInsnNode(Opcodes.ALOAD, 3));     // name
        l.add(new VarInsnNode(Opcodes.ILOAD, 4));
        l.add(new VarInsnNode(Opcodes.FLOAD, 5));
        l.add(new VarInsnNode(Opcodes.ILOAD, 6));
        l.add(new VarInsnNode(Opcodes.ILOAD, 7));
        l.add(new VarInsnNode(Opcodes.ALOAD, 8));
        l.add(new VarInsnNode(Opcodes.ALOAD, 9));
        l.add(new VarInsnNode(Opcodes.ILOAD, 10));
        l.add(new VarInsnNode(Opcodes.ILOAD, 11));
        l.add(new VarInsnNode(Opcodes.ALOAD, 12));
        l.add(new VarInsnNode(Opcodes.ALOAD, 13));
        l.add(new VarInsnNode(Opcodes.ILOAD, 18));    // slim
        l.add(new VarInsnNode(Opcodes.ILOAD, 14));
        l.add(new MethodInsnNode(Opcodes.INVOKEVIRTUAL, DG, box.name, box.desc, false));
        l.add(new InsnNode(Opcodes.ARETURN));
        l.add(skip);
        live.instructions.insert(at, l);
        live.maxStack = Math.max(live.maxStack, 20);
        if (dead != null) n.methods.remove(dead);
        ClassWriter w = new ClassWriter(ClassWriter.COMPUTE_FRAMES) {
            protected String getCommonSuperClass(String x, String y) { return x.equals(y) ? x : "java/lang/Object"; }
        };
        n.accept(w);
        m.put(DG + ".class", w.toByteArray());
        try (var z = new ZipOutputStream(new FileOutputStream(args[1]))) {
            for (var e : m.entrySet()) { z.putNextEntry(new ZipEntry(e.getKey())); z.write(e.getValue()); z.closeEntry(); }
        }
        System.out.println("FixBox: hook moved into dg.a" + NEW + (dead != null ? ", dead overload removed" : ""));
    }
}
