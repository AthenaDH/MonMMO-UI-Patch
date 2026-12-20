import java.io.FileOutputStream;
import java.lang.classfile.ClassFile;
import java.lang.classfile.ClassHierarchyResolver;
import java.lang.classfile.CodeModel;
import java.lang.classfile.MethodModel;
import java.lang.classfile.instruction.ConstantInstruction;
import java.lang.classfile.instruction.ReturnInstruction;
import java.lang.constant.ClassDesc;
import java.lang.constant.ConstantDescs;
import java.lang.constant.MethodTypeDesc;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipOutputStream;

/** Link the existing Instant Battle toggle to the client's animation skip mode. */
public final class LinkInstantBattle {
    private static ClassFile classFile;
    private static final String HUD = "com/monmmo/client/z/g/HudLayout";
    private static final String TRACKER = "com/monmmo/client/z/g/EncounterTracker";
    private static final String TIMING = "com/monmmo/client/z/b/ar";
    private static final ClassDesc ANIMATION_TIMING = ClassDesc.ofInternalName("com/monmmo/client/z/b/ar");
    private static final ClassDesc HUD_CLASS = ClassDesc.ofInternalName(HUD);

    private static byte[] patch(byte[] input, boolean hud) {
        ClassFile cf = classFile;
        var model = cf.parse(input);
        return cf.build(model.thisClass().asSymbol(), builder -> {
            for (var element : model) {
                if (!(element instanceof MethodModel method)) {
                    builder.with(element);
                    continue;
                }
                builder.transformMethod(method, (mb, me) -> {
                    if (!(me instanceof CodeModel code)) {
                        mb.with(me);
                        return;
                    }
                    String name = method.methodName().stringValue();
                    boolean sync = hud && (name.equals("isInstantBattleText") || name.equals("saveInstantStrings"));
                    mb.transformCode(code, (cb, ce) -> {
                        if (sync && ce instanceof ReturnInstruction) {
                            cb.getstatic(ANIMATION_TIMING, "a", ANIMATION_TIMING);
                            cb.getstatic(HUD_CLASS, "instantBattleTextEnabled", ConstantDescs.CD_boolean);
                            cb.invokevirtual(ANIMATION_TIMING, "a",
                                MethodTypeDesc.of(ConstantDescs.CD_void, ConstantDescs.CD_boolean));
                        }
                        if (!hud && ce instanceof ConstantInstruction.LoadConstantInstruction constant
                                && "Battle Text (Instant)".equals(constant.constantValue())) {
                            cb.ldc("Battle (No Animations)");
                            return;
                        }
                        cb.with(ce);
                    });
                });
            }
        });
    }

    private static byte[] patchTiming(byte[] input) {
        ClassFile cf = classFile;
        var model = cf.parse(input);
        return cf.build(model.thisClass().asSymbol(), builder -> {
            for (var element : model) {
                if (!(element instanceof MethodModel method)) {
                    builder.with(element);
                    continue;
                }
                boolean openingCheck = method.methodName().stringValue().equals("a")
                    && method.methodType().stringValue().equals("()Z");
                boolean fixedPause = method.methodName().stringValue().equals("c")
                    && method.methodType().stringValue().equals("(I)F");
                if (!openingCheck && !fixedPause) {
                    builder.with(element);
                    continue;
                }
                builder.transformMethod(method, (mb, me) -> {
                    if (!(me instanceof CodeModel code)) {
                        mb.with(me);
                        return;
                    }
                    mb.transformCode(code, new java.lang.classfile.CodeTransform() {
                        boolean injected;
                        @Override
                        public void accept(java.lang.classfile.CodeBuilder cb, java.lang.classfile.CodeElement ce) {
                            if (!injected) {
                                injected = true;
                                if (openingCheck) {
                                    // The battle intro reads this getter before text widgets exist.
                                    // Load the saved toggle before choosing the opening sequence.
                                    cb.invokestatic(HUD_CLASS, "isInstantBattleText",
                                        MethodTypeDesc.of(ConstantDescs.CD_boolean));
                                    cb.pop();
                                } else {
                                var normal = cb.newLabel();
                                cb.invokestatic(HUD_CLASS, "isInstantBattleText",
                                    MethodTypeDesc.of(ConstantDescs.CD_boolean));
                                cb.ifeq(normal);
                                cb.fconst_0();
                                cb.freturn();
                                cb.labelBinding(normal);
                                }
                            }
                            cb.with(ce);
                        }
                    });
                });
            }
        });
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 3) throw new IllegalArgumentException("source.jar output.jar app-directory");
        int changed = 0;
        var urls = new ArrayList<URL>();
        urls.add(Path.of(args[0]).toUri().toURL());
        try (var jars = Files.list(Path.of(args[2]))) {
            for (Path jar : jars.filter(path -> path.toString().endsWith(".jar")).toList())
                urls.add(jar.toUri().toURL());
        }
        try (URLClassLoader loader = new URLClassLoader(urls.toArray(URL[]::new));
             ZipFile source = new ZipFile(args[0]);
             ZipOutputStream output = new ZipOutputStream(new FileOutputStream(args[1]))) {
            classFile = ClassFile.of(ClassFile.ClassHierarchyResolverOption.of(
                ClassHierarchyResolver.ofResourceParsing(loader)));
            for (var entries = source.entries(); entries.hasMoreElements();) {
                ZipEntry entry = entries.nextElement();
                if (entry.isDirectory()) continue;
                byte[] bytes = source.getInputStream(entry).readAllBytes();
                if (entry.getName().equals(HUD + ".class") || entry.getName().equals(TRACKER + ".class")) {
                    bytes = patch(bytes, entry.getName().equals(HUD + ".class"));
                    changed++;
                } else if (entry.getName().equals(TIMING + ".class")) {
                    bytes = patchTiming(bytes);
                    changed++;
                }
                output.putNextEntry(new ZipEntry(entry.getName()));
                output.write(bytes);
                output.closeEntry();
            }
            if (source.getEntry(TIMING + ".class") == null) {
                try (ZipFile stock = new ZipFile(Path.of(args[2], "client-0.2.225.jar").toFile())) {
                    ZipEntry timing = stock.getEntry(TIMING + ".class");
                    if (timing == null) throw new IllegalStateException("Client timing class is missing");
                    byte[] bytes = patchTiming(stock.getInputStream(timing).readAllBytes());
                    output.putNextEntry(new ZipEntry(TIMING + ".class"));
                    output.write(bytes);
                    output.closeEntry();
                    changed++;
                }
            }
        }
        if (changed != 3) throw new IllegalStateException("Expected HUD, tracker and timing classes, found " + changed);
        System.out.println("Linked Instant Battle animations in " + changed + " classes");
    }
}
