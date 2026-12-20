import java.lang.classfile.*;
import java.lang.constant.*;
import java.nio.file.*;

public class Patch {
    public static void main(String[] a) throws Exception {
        byte[] in = Files.readAllBytes(Path.of(a[0]));
        ClassFile cf = ClassFile.of();
        ClassModel cm = cf.parse(in);
        ClassDesc probe = ClassDesc.of("darkglass.OcclusionProbe");
        ClassDesc dw = ClassDesc.of("com.monmmo.client.z.h.dw");
        ClassDesc obj = ConstantDescs.CD_Object;
        byte[] out = cf.transformClass(cm, ClassTransform.transformingMethods(mm -> {
            String n = mm.methodName().stringValue();
            String d = mm.methodType().stringValue();
            return n.equals("windows") || (n.equals("covers") && d.equals("(II)Z"));
        }, (mb, me) -> {
            if (!(me instanceof CodeModel code)) { mb.with(me); return; }
            String n = code.parent().get().methodName().stringValue();
            if (n.equals("windows")) {
                mb.withCode(cb -> {
                    Label none = cb.newLabel();
                    cb.invokestatic(probe, "windows", MethodTypeDesc.of(obj));
                    cb.dup();
                    cb.instanceOf(dw);
                    cb.ifeq(none);
                    cb.checkcast(dw);
                    cb.areturn();
                    cb.labelBinding(none);
                    cb.pop();
                    cb.aconst_null();
                    cb.areturn();
                });
            } else {
                mb.transformCode(code, new CodeTransform() {
                    boolean done;
                    public void accept(CodeBuilder cb, CodeElement ce) {
                        if (!done) {
                            done = true;
                            Label l = cb.newLabel();
                            cb.iload(0);
                            cb.iload(1);
                            cb.invokestatic(probe, "blocked", MethodTypeDesc.of(ConstantDescs.CD_boolean, ConstantDescs.CD_int, ConstantDescs.CD_int));
                            cb.ifeq(l);
                            cb.iconst_1();
                            cb.ireturn();
                            cb.labelBinding(l);
                        }
                        cb.with(ce);
                    }
                });
            }
        }));
        Files.write(Path.of(a[1]), out);
    }
}
