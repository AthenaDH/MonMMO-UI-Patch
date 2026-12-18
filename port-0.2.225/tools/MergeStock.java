import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassModel;
import java.lang.classfile.CodeElement;
import java.lang.classfile.CodeModel;
import java.lang.classfile.FieldModel;
import java.lang.classfile.MethodModel;
import java.lang.classfile.Opcode;
import java.lang.classfile.instruction.ReturnInstruction;
import java.lang.constant.ClassDesc;
import java.lang.constant.MethodTypeDesc;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;
import java.io.FileOutputStream;
import java.net.URL;
import java.net.URLClassLoader;
import java.lang.classfile.ClassHierarchyResolver;
import java.util.ArrayList;


/** Preserve new client members when a patched class only replaces older members. */
public final class MergeStock {
    private static ClassFile classFile = ClassFile.of();
    public static void main(String[] args) throws Exception {
        if (args[0].endsWith(".jar")) {
            var urls = new ArrayList<URL>();
            urls.add(Path.of(args[0]).toUri().toURL());
            try (var jars = Files.list(Path.of(args[1]).getParent())) {
                for (Path jar : jars.filter(path -> path.toString().endsWith(".jar")).toList())
                    urls.add(jar.toUri().toURL());
            }
            try (URLClassLoader loader = new URLClassLoader(urls.toArray(URL[]::new));
                 ZipFile patchJar = new ZipFile(args[0]);
                 ZipFile stockJar = new ZipFile(args[1]);
                 ZipOutputStream output = new ZipOutputStream(new FileOutputStream(args[2]))) {
                classFile = ClassFile.of(ClassFile.ClassHierarchyResolverOption.of(
                    ClassHierarchyResolver.ofResourceParsing(loader)));
                for (var entries = patchJar.entries(); entries.hasMoreElements();) {
                    ZipEntry entry = entries.nextElement();
                    if (entry.isDirectory()) continue;
                    byte[] data = patchJar.getInputStream(entry).readAllBytes();
                    ZipEntry stockEntry = stockJar.getEntry(entry.getName());
                    if (entry.getName().endsWith(".class") && stockEntry != null)
                        data = merge(data, stockJar.getInputStream(stockEntry).readAllBytes());
                    output.putNextEntry(new ZipEntry(entry.getName()));
                    output.write(data);
                    output.closeEntry();
                }
            }
            return;
        }
        byte[] merged = merge(Files.readAllBytes(Path.of(args[0])), Files.readAllBytes(Path.of(args[1])));
        Path output = Path.of(args[2]);
        Files.createDirectories(output.getParent());
        Files.write(output, merged);
    }

    private static byte[] merge(byte[] patchBytes, byte[] stockBytes) {
        ClassFile cf = classFile;
        ClassModel patched = cf.parse(patchBytes);
        ClassModel stock = cf.parse(stockBytes);
        if (!patched.thisClass().asInternalName().equals(stock.thisClass().asInternalName()))
            throw new IllegalArgumentException("Class names differ");
        Set<String> fields = new HashSet<>();
        Set<String> methods = new HashSet<>();
        for (FieldModel field : patched.fields())
            fields.add(field.fieldName().stringValue() + ":" + field.fieldType().stringValue());
        for (MethodModel method : patched.methods())
            methods.add(method.methodName().stringValue() + method.methodType().stringValue());
        String internalName = patched.thisClass().asInternalName();
        return cf.build(patched.thisClass().asSymbol(), builder -> {
            for (var element : patched) {
                if (internalName.equals("com/monmmo/client/z/ak")
                        && element instanceof MethodModel mm
                        && mm.methodName().stringValue().equals("<init>")
                        && mm.methodType().stringValue().equals("(Lcom/monmmo/client/m/j;Lcom/monmmo/client/z/bs;)V")) {
                    builder.transformMethod(mm, (mb, me) -> {
                        if (me instanceof CodeModel cm) {
                            mb.transformCode(cm, (cb, ce) -> {
                                if (ce instanceof ReturnInstruction) {
                                    ClassDesc akCd = ClassDesc.of("com.monmmo.client.z.ak");
                                    ClassDesc alCd = ClassDesc.of("java.util.ArrayList");
                                    ClassDesc dyCd = ClassDesc.of("com.monmmo.client.z.g.dy");
                                    ClassDesc ddCd = ClassDesc.of("com.monmmo.client.z.g.dd");
                                    ClassDesc ddaCd = ClassDesc.of("com.monmmo.client.z.g.dd$a");
                                    ClassDesc awCd = ClassDesc.of("com.monmmo.client.z.g.aw");
                                    ClassDesc bsCd = ClassDesc.of("com.monmmo.client.z.bs");
                                    cb.aload(0).iconst_m1().putfield(akCd, "Q", ClassDesc.ofDescriptor("I"));
                                    cb.aload(0).new_(alCd).dup().iconst_2().invokespecial(alCd, "<init>", MethodTypeDesc.ofDescriptor("(I)V")).putfield(akCd, "U", alCd);
                                    cb.aload(0).aload(0).getfield(akCd, "_c", bsCd).putfield(akCd, "c", bsCd);
                                    cb.aload(0).new_(dyCd).dup().ldc("hotbar").invokespecial(dyCd, "<init>", MethodTypeDesc.ofDescriptor("(Ljava/lang/String;)V")).putfield(akCd, "z", dyCd);
                                    cb.aload(0).getstatic(ddCd, "a", ddaCd).invokevirtual(ddaCd, "a", MethodTypeDesc.ofDescriptor("()Lcom/monmmo/client/z/g/dd;")).putfield(akCd, "A", ddCd);
                                    cb.aload(0).new_(awCd).dup().invokespecial(awCd, "<init>", MethodTypeDesc.ofDescriptor("()V")).putfield(akCd, "B", awCd);
                                }
                                cb.with(ce);
                            });
                        } else {
                            mb.with(me);
                        }
                    });
                } else {
                    builder.with(element);
                }
            }
            for (FieldModel field : stock.fields()) {
                String key = field.fieldName().stringValue() + ":" + field.fieldType().stringValue();
                if (!fields.contains(key)) builder.with(field);
            }
            for (MethodModel method : stock.methods()) {
                String key = method.methodName().stringValue() + method.methodType().stringValue();
                if (!methods.contains(key)) builder.with(method);
            }
        });
    }
}
