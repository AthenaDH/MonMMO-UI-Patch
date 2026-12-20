import java.lang.classfile.*;
import java.lang.classfile.instruction.*;
import java.lang.constant.*;
import java.nio.file.*;
import java.util.*;

public class FixBu {
    static final ClassDesc DY = ClassDesc.of("com.monmmo.client.z.h.dy");
    static final ClassDesc EB = ClassDesc.of("com.monmmo.client.z.h.eb");
    public static void main(String[] a) throws Exception {
        byte[] in = Files.readAllBytes(Path.of(a[0]));
        ClassFile cf = ClassFile.of(ClassFile.StackMapsOption.GENERATE_STACK_MAPS,
            ClassFile.ClassHierarchyResolverOption.of(ClassHierarchyResolver.defaultResolver()
              .orElse(ClassHierarchyResolver.ofClassLoading(FixBu.class.getClassLoader()))));
        ClassModel cm = cf.parse(in);
        String shim = "(Lcom/monmmo/client/z/h/eb;Lkotlin/jvm/functions/Function0;)V";
        int[] counts = new int[3];
        ClassTransform t = ClassTransform.dropping(e ->
              (e instanceof MethodModel m && m.methodName().equalsString("a") && m.methodType().equalsString(shim))
           || (e instanceof FieldModel f && f.fieldName().equalsString("I") && f.fieldType().equalsString("Lcom/monmmo/client/z/h/eb;")))
          .andThen(ClassTransform.transformingFields((fb, fe) -> fb.with(fe)))
          .andThen((cb, ce) -> {
              if (ce instanceof FieldModel f && f.fieldName().equalsString("I") && f.fieldType().equalsString("Lcom/monmmo/client/z/h/dy;")) {
                  cb.withField("I", EB, f.flags().flagsMask()); counts[0]++;
              } else if (ce instanceof MethodModel m) {
                  String d = m.methodType().stringValue();
                  boolean ret = m.methodName().equalsString("a") && d.equals("(Lcom/monmmo/client/z/h/dy;Lkotlin/jvm/functions/Function0;)V");
                  CodeTransform ct = (codeB, ei) -> {
                      if (ei instanceof FieldInstruction fi && fi.name().equalsString("I") && fi.type().equalsString("Lcom/monmmo/client/z/h/dy;")) {
                          counts[1]++;
                          if (fi.opcode() == Opcode.GETFIELD) codeB.getfield(fi.owner().asSymbol(), "I", EB);
                          else codeB.putfield(fi.owner().asSymbol(), "I", EB);
                      } else if (ei instanceof InvokeInstruction ii && ii.owner().asInternalName().equals("com/monmmo/client/z/h/dy")
                              && ii.opcode() == Opcode.INVOKEVIRTUAL && Set.of("a","b","c","d").contains(ii.name().stringValue())) {
                          counts[2]++;
                          codeB.invokevirtual(EB, ii.name().stringValue(), MethodTypeDesc.ofDescriptor(ii.type().stringValue()));
                      } else codeB.with(ei);
                  };
                  if (ret) {
                      cb.withMethod("a", MethodTypeDesc.ofDescriptor("(Lcom/monmmo/client/z/h/eb;Lkotlin/jvm/functions/Function0;)V"), m.flags().flagsMask(), mb -> {
                          for (MethodElement me : m) { if (me instanceof CodeModel code) mb.transformCode(code, ct); else mb.with(me); }
                      });
                  } else cb.transformMethod(m, MethodTransform.transformingCode(ct));
              } else cb.with(ce);
          });
        byte[] out = cf.transformClass(cm, t);
        Files.write(Path.of(a[1]), out);
        System.out.println("field decl=" + counts[0] + " fieldrefs=" + counts[1] + " invokes=" + counts[2]);
    }
}
