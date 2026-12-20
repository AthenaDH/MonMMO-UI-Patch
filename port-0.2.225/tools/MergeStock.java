import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassModel;
import java.lang.classfile.CodeElement;
import java.lang.classfile.CodeModel;
import java.lang.classfile.FieldModel;
import java.lang.classfile.MethodModel;
import java.lang.classfile.Opcode;
import java.lang.classfile.instruction.ConstantInstruction;
import java.lang.classfile.instruction.FieldInstruction;
import java.lang.classfile.instruction.ReturnInstruction;
import java.lang.constant.ClassDesc;
import java.lang.constant.ConstantDescs;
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
                    if (entry.getName().endsWith(".class")) {
                        if (stockEntry != null) {
                            data = merge(data, stockJar.getInputStream(stockEntry).readAllBytes());
                        } else if (entry.getName().equals("com/monmmo/client/z/g/EncounterTracker.class")
                                || entry.getName().equals("com/monmmo/client/z/g/HudLayout.class")
                                || entry.getName().equals("com/monmmo/client/z/g/MinimapWidget.class")) {
                            data = patchNewClass(data);
                        }
                    }
                    output.putNextEntry(new ZipEntry(entry.getName()));
                    output.write(data);
                    output.closeEntry();
                }
                ZipEntry bqEntry = stockJar.getEntry("com/monmmo/client/ab/bq.class");
                if (bqEntry != null && patchJar.getEntry("com/monmmo/client/ab/bq.class") == null) {
                    byte[] bqBytes = patchChatDefaultGlobal(stockJar.getInputStream(bqEntry).readAllBytes());
                    output.putNextEntry(new ZipEntry("com/monmmo/client/ab/bq.class"));
                    output.write(bqBytes);
                    output.closeEntry();
                }
                ZipEntry amEntry = stockJar.getEntry("com/monmmo/client/z/b/am.class");
                if (amEntry != null && patchJar.getEntry("com/monmmo/client/z/b/am.class") == null) {
                    byte[] amBytes = patchBattleTimelineInstant(stockJar.getInputStream(amEntry).readAllBytes());
                    output.putNextEntry(new ZipEntry("com/monmmo/client/z/b/am.class"));
                    output.write(amBytes);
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

    private static byte[] patchBattleTimelineInstant(byte[] stockBytes) {
        ClassFile cf = classFile;
        ClassModel stock = cf.parse(stockBytes);
        return cf.build(stock.thisClass().asSymbol(), builder -> {
            for (var element : stock) {
                if (element instanceof MethodModel mm
                        && mm.methodName().stringValue().equals("a")
                        && mm.methodType().stringValue().equals("(F)V")) {
                    builder.transformMethod(mm, (mb, me) -> {
                        if (me instanceof CodeModel cm) {
                            mb.transformCode(cm, new java.lang.classfile.CodeTransform() {
                                boolean injected = false;
                                @Override
                                public void accept(java.lang.classfile.CodeBuilder cb, CodeElement ce) {
                                    if (!injected) {
                                        injected = true;
                                        var skip = cb.newLabel();
                                        cb.invokestatic(
                                            ClassDesc.ofInternalName("com/monmmo/client/z/g/HudLayout"),
                                            "isInstantBattleText",
                                            MethodTypeDesc.of(ConstantDescs.CD_boolean));
                                        cb.ifeq(skip);
                                        cb.ldc(60.0f);
                                        cb.fstore(1);
                                        cb.labelBinding(skip);
                                    }
                                    cb.with(ce);
                                }
                            });
                        } else {
                            mb.with(me);
                        }
                    });
                } else {
                    builder.with(element);
                }
            }
        });
    }

    private static byte[] patchChatDefaultGlobal(byte[] stockBytes) {
        ClassFile cf = classFile;
        ClassModel stock = cf.parse(stockBytes);
        return cf.build(stock.thisClass().asSymbol(), builder -> {
            for (var element : stock) {
                if (element instanceof MethodModel mm) {
                    builder.transformMethod(mm, (mb, me) -> {
                        if (me instanceof CodeModel cm) {
                            mb.transformCode(cm, (cb, ce) -> {
                                if (ce instanceof FieldInstruction fi
                                        && fi.opcode() == Opcode.GETSTATIC
                                        && fi.owner().asInternalName().equals("com/monmmo/client/ab/bs")
                                        && fi.name().stringValue().equals("b")) {
                                    cb.getstatic(ClassDesc.ofInternalName("com/monmmo/client/ab/bs"), "e", fi.typeSymbol());
                                    return;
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
        });
    }

    private static byte[] patchNewClass(byte[] patchBytes) {
        ClassFile cf = classFile;
        ClassModel patched = cf.parse(patchBytes);
        String internalName = patched.thisClass().asInternalName();
        return cf.build(patched.thisClass().asSymbol(), builder -> {
            for (var element : patched) {
                if (element instanceof MethodModel mm) {
                    builder.transformMethod(mm, (mb, me) -> {
                        if (me instanceof CodeModel cm) {
                            mb.transformCode(cm, (cb, ce) -> {
                                if (internalName.equals("com/monmmo/client/z/g/HudLayout")
                                        && ce instanceof ReturnInstruction
                                        && (mm.methodName().stringValue().equals("isInstantBattleText")
                                            || mm.methodName().stringValue().equals("saveInstantStrings"))) {
                                    cb.getstatic(ClassDesc.ofInternalName("com/monmmo/client/z/b/ar"), "a",
                                            ClassDesc.ofInternalName("com/monmmo/client/z/b/ar"));
                                    cb.getstatic(ClassDesc.ofInternalName("com/monmmo/client/z/g/HudLayout"),
                                            "instantBattleTextEnabled", ConstantDescs.CD_boolean);
                                    cb.invokevirtual(ClassDesc.ofInternalName("com/monmmo/client/z/b/ar"),
                                            "a", MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_boolean));
                                }
                                if (ce instanceof ConstantInstruction.LoadConstantInstruction lci
                                        && lci.constantValue() instanceof String s) {
                                    String rep = null;
                                    if (internalName.equals("com/monmmo/client/z/g/EncounterTracker")) {
                                        if ("bF".equals(s)) rep = "bZ";
                                        else if ("il".equals(s)) rep = "iU";
                                    } else if (internalName.equals("com/monmmo/client/z/g/MinimapWidget")) {
                                        if ("af".equals(s)) rep = "bE";
                                        else if ("bd".equals(s)) rep = "bI";
                                        else if ("G".equals(s)) rep = "H";
                                        else if ("ai".equals(s)) rep = "aD";
                                        else if ("at".equals(s)) rep = "aW";
                                    } else if ("iw".equals(s)) {
                                        rep = "jf";
                                    }
                                    if (rep != null) {
                                        cb.ldc(rep);
                                        return;
                                    }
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
        });
    }

    private static boolean isPcSearchTarget(MethodModel mm) {
        String n = mm.methodName().stringValue();
        String d = mm.methodType().stringValue();
        return (n.equals("a") && d.equals("(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/l/a;Lcom/monmmo/client/z/g/dw;)V"))
            || (n.equals("a") && d.equals("(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/l/a;Lcom/monmmo/client/ab/kk;ZLcom/monmmo/client/z/g/dd;)V"))
            || (n.equals("a") && d.equals("(FFLcom/monmmo/client/z/l/a;)Z"))
            || (n.equals("h") && d.equals("()Z"))
            || (n.equals("a") && d.equals("(C)Z"))
            || (n.equals("c") && d.equals("(I)Z"));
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
                } else if ((internalName.equals("com/monmmo/client/z/g/EncounterTracker")
                        || internalName.equals("com/monmmo/client/z/g/HudLayout"))
                        && element instanceof MethodModel mm) {
                    builder.transformMethod(mm, (mb, me) -> {
                        if (me instanceof CodeModel cm) {
                            mb.transformCode(cm, (cb, ce) -> {
                                if (ce instanceof ConstantInstruction.LoadConstantInstruction lci
                                        && lci.constantValue() instanceof String s) {
                                    String rep = null;
                                    if (internalName.equals("com/monmmo/client/z/g/EncounterTracker")) {
                                        if ("bF".equals(s)) rep = "bZ";
                                        else if ("il".equals(s)) rep = "iU";
                                    } else if (internalName.equals("com/monmmo/client/z/g/MinimapWidget")) {
                                        if ("af".equals(s)) rep = "bE";
                                        else if ("bd".equals(s)) rep = "bI";
                                        else if ("G".equals(s)) rep = "H";
                                        else if ("ai".equals(s)) rep = "aD";
                                        else if ("at".equals(s)) rep = "aW";
                                    } else if ("iw".equals(s)) {
                                        rep = "jf";
                                    }
                                    if (rep != null) {
                                        cb.ldc(rep);
                                        return;
                                    }
                                }
                                cb.with(ce);
                            });
                        } else {
                            mb.with(me);
                        }
                    });
                } else if (internalName.equals("com/monmmo/client/z/g/ag")
                        && element instanceof MethodModel mm
                        && isPcSearchTarget(mm)) {
                    builder.transformMethod(mm, (mb, me) -> {
                        if (me instanceof CodeModel cm) {
                            boolean alreadyHooked = cm.elementList().stream().anyMatch(ce ->
                                ce instanceof java.lang.classfile.instruction.InvokeInstruction ii && ii.owner().asInternalName().equals("darkglass/PcSearch"));
                            if (alreadyHooked) {
                                mb.with(me);
                                return;
                            }
                            String mName = mm.methodName().stringValue();
                            String mDesc = mm.methodType().stringValue();
                            ClassDesc pcSearch = ClassDesc.ofInternalName("darkglass/PcSearch");
                            boolean[] atStart = { true };
                            mb.transformCode(cm, (cb, ce) -> {
                                if (atStart[0]) {
                                    atStart[0] = false;
                                    if (mName.equals("a") && mDesc.equals("(FFLcom/monmmo/client/z/l/a;)Z")) {
                                        cb.aload(0).fload(1).fload(2);
                                        cb.invokestatic(pcSearch, "onClick", MethodTypeDesc.ofDescriptor("(Ljava/lang/Object;FF)Z"));
                                        cb.ifThen(Opcode.IFNE, b -> { b.iconst_1(); b.ireturn(); });
                                    } else if (mName.equals("h") && mDesc.equals("()Z")) {
                                        cb.aload(0);
                                        cb.invokestatic(pcSearch, "isFocused", MethodTypeDesc.ofDescriptor("(Ljava/lang/Object;)Z"));
                                        cb.ifThen(Opcode.IFNE, b -> { b.iconst_1(); b.ireturn(); });
                                    } else if (mName.equals("a") && mDesc.equals("(C)Z")) {
                                        cb.aload(0).iload(1);
                                        cb.invokestatic(pcSearch, "onChar", MethodTypeDesc.ofDescriptor("(Ljava/lang/Object;C)Z"));
                                        cb.ifThen(Opcode.IFNE, b -> { b.iconst_1(); b.ireturn(); });
                                    } else if (mName.equals("c") && mDesc.equals("(I)Z")) {
                                        cb.aload(0).iload(1);
                                        cb.invokestatic(pcSearch, "onKey", MethodTypeDesc.ofDescriptor("(Ljava/lang/Object;I)Z"));
                                        cb.ifThen(Opcode.IFNE, b -> { b.iconst_1(); b.ireturn(); });
                                    }
                                }
                                if (ce instanceof ReturnInstruction) {
                                    if (mName.equals("a") && mDesc.equals("(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/l/a;Lcom/monmmo/client/z/g/dw;)V")) {
                                        cb.aload(0).aload(1).aload(2).aload(3);
                                        cb.invokestatic(pcSearch, "drawBar", MethodTypeDesc.ofDescriptor("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V"));
                                    } else if (mName.equals("a") && mDesc.equals("(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/l/a;Lcom/monmmo/client/ab/kk;ZLcom/monmmo/client/z/g/dd;)V")) {
                                        cb.aload(0).aload(1).aload(2).aload(3);
                                        cb.invokestatic(pcSearch, "onSlot", MethodTypeDesc.ofDescriptor("(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V"));
                                    }
                                }
                                cb.with(ce);
                            });
                        } else {
                            mb.with(me);
                        }
                    });
                } else if (internalName.equals("com/monmmo/client/z/cz")
                        && element instanceof MethodModel mm
                        && mm.methodName().stringValue().equals("<init>")
                        && mm.methodType().stringValue().equals("(Lcom/monmmo/client/ab/le;Lcom/monmmo/client/ab/kj;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V")) {
                    methods.remove(mm.methodName().stringValue() + mm.methodType().stringValue());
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
                if (!methods.contains(key)) {
                    if (internalName.equals("com/monmmo/client/z/cz")
                            && method.methodName().stringValue().equals("<init>")
                            && method.methodType().stringValue().equals("(Lcom/monmmo/client/ab/le;Lcom/monmmo/client/ab/kj;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V")) {
                        String nineArgDesc = "(Lcom/monmmo/client/ab/le;Lcom/monmmo/client/ab/kj;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V";
                        builder.withMethodBody("<init>",
                                MethodTypeDesc.ofDescriptor(method.methodType().stringValue()),
                                ClassFile.ACC_PUBLIC,
                                cb -> {
                                    for (int i = 0; i <= 9; i++) {
                                        cb.aload(i);
                                    }
                                    cb.invokespecial(ClassDesc.ofInternalName("com/monmmo/client/z/cz"), "<init>", MethodTypeDesc.ofDescriptor(nineArgDesc));
                                    cb.return_();
                                });
                        continue;
                    }
                    builder.with(method);
                }
            }
        });
    }
}
