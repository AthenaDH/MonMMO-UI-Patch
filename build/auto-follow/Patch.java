import org.objectweb.asm.*;
import org.objectweb.asm.tree.*;
import java.nio.file.*;

public class Patch {
    static final String AF = "com/monmmo/client/AutoFollow";
    public static void main(String[] a) throws Exception {
        // a: kind in out
        byte[] b = Files.readAllBytes(Path.of(a[1]));
        ClassNode cn = new ClassNode();
        new ClassReader(b).accept(cn, 0);
        String kind = a[0];
        int hooks = 0;
        for (MethodNode m : cn.methods) {
            if (!m.name.equals("a") || !(m.desc.equals("(II)Z") || (kind.equals("cc") && m.desc.equals("(I)Z")))) continue;
            boolean found = false;
            for (AbstractInsnNode i : m.instructions.toArray()) {
                if (kind.equals("cc") && i instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKEINTERFACE
                        && mi.owner.equals("com/monmmo/client/z/bt$a") && mi.name.equals("a") && mi.desc.equals("(II)Z")) {
                    m.instructions.set(i, new MethodInsnNode(Opcodes.INVOKESTATIC, AF, "reorder", "(Ljava/lang/Object;II)Z", false));
                    found = true; hooks++;
                } else if (!kind.equals("cc") && i instanceof MethodInsnNode mi && mi.getOpcode() == Opcodes.INVOKEVIRTUAL
                        && mi.owner.equals("com/monmmo/client/q/ac") && mi.name.equals("b") && mi.desc.equals("(II)Z")) {
                    m.instructions.set(i, new MethodInsnNode(Opcodes.INVOKESTATIC, AF, "swap", "(Ljava/lang/Object;II)Z", false));
                    found = true; hooks++;
                }
            }
            if (found) {
                InsnList pre = new InsnList();
                pre.add(new VarInsnNode(Opcodes.ALOAD, 0));
                String fld = kind.equals("cc") ? "b" : "e";
                pre.add(new FieldInsnNode(Opcodes.GETFIELD, cn.name, fld, "Lcom/monmmo/client/ab/kj;"));
                pre.add(new FieldInsnNode(Opcodes.PUTSTATIC, AF, "party", "Ljava/lang/Object;"));
                m.instructions.insert(pre);
            }
        }
        System.out.println(kind + ": hooks=" + hooks);
        if (hooks == 0) System.exit(1);
        ClassWriter cw = new ClassWriter(ClassWriter.COMPUTE_MAXS);
        cn.accept(cw);
        Files.write(Path.of(a[2]), cw.toByteArray());
    }
}
