import java.io.FileOutputStream;
import java.lang.classfile.*;
import java.lang.constant.*;
import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.*;
import java.util.*;
import java.util.zip.*;

/** Makes Instant Battle skip the encounter intro holds even before the client's own flag has synced. */
public final class InstantIntro {
    static final ClassDesc HUD = ClassDesc.ofInternalName("com/monmmo/client/z/h/HudLayout");
    static final MethodTypeDesc BOOL = MethodTypeDesc.of(ConstantDescs.CD_boolean);
    static ClassFile cf;

    static byte[] patch(byte[] in, java.util.function.Predicate<MethodModel> sync, java.util.function.Predicate<MethodModel> zero, int[] count) {
        var model = cf.parse(in);
        return cf.build(model.thisClass().asSymbol(), b -> {
            for (var e : model) {
                if (!(e instanceof MethodModel m)) { b.with(e); continue; }
                boolean s = sync.test(m), z = zero.test(m);
                if (!s && !z) { b.with(m); continue; }
                count[0]++;
                b.transformMethod(m, (mb, me) -> {
                    if (!(me instanceof CodeModel code)) { mb.with(me); return; }
                    mb.transformCode(code, new CodeTransform() {
                        boolean done;
                        public void accept(CodeBuilder cb, CodeElement ce) {
                            if (!done) {
                                done = true;
                                cb.invokestatic(HUD, "isInstantBattleText", BOOL);
                                if (z) { var no = cb.newLabel(); cb.ifeq(no); cb.fconst_0(); cb.freturn(); cb.labelBinding(no); }
                                else cb.pop();
                            }
                            cb.with(ce);
                        }
                    });
                });
            }
        });
    }

    public static void main(String[] a) throws Exception {
        // a[0]=in patch jar, a[1]=out jar, a[2]=app dir (stock client jar)
        var urls = new ArrayList<URL>(); urls.add(Path.of(a[0]).toUri().toURL());
        try (var s = Files.list(Path.of(a[2]))) { for (Path p : s.filter(x -> x.toString().endsWith(".jar")).toList()) urls.add(p.toUri().toURL()); }
        try (var loader = new URLClassLoader(urls.toArray(URL[]::new));
             var src = new ZipFile(a[0]); var stock = new ZipFile(Path.of(a[2], "client-0.2.226.jar").toFile());
             var out = new ZipOutputStream(new FileOutputStream(a[1]))) {
            cf = ClassFile.of(ClassFile.ClassHierarchyResolverOption.of(ClassHierarchyResolver.ofResourceParsing(loader)));
            int[] n = {0};
            String AR = "com/monmmo/client/z/b/ar.class", Y = "com/monmmo/client/z/b/y.class";
            for (var en = src.entries(); en.hasMoreElements();) {
                var e = en.nextElement(); if (e.isDirectory() || e.getName().equals(Y)) continue;
                byte[] d = src.getInputStream(e).readAllBytes();
                if (e.getName().equals(AR)) d = patch(d, m -> {
                    String nm = m.methodName().stringValue(), ds = m.methodType().stringValue();
                    if (nm.startsWith("<") || (m.flags().flagsMask() & 8) != 0) return false;
                    if (ds.equals("(Z)V") || ds.equals("()Z")) return false; // flag accessors (sync entry points)
                    return true;
                }, m -> false, n);
                out.putNextEntry(new ZipEntry(e.getName())); out.write(d); out.closeEntry();
            }
            byte[] y = stock.getInputStream(stock.getEntry(Y)).readAllBytes();
            y = patch(y, m -> false, m -> {
                String nm = m.methodName().stringValue(), ds = m.methodType().stringValue();
                return (nm.equals("aY") && ds.equals("()F")) || (nm.equals("a") && ds.equals("(Lcom/monmmo/client/z/b/e;)F"));
            }, n);
            out.putNextEntry(new ZipEntry(Y)); out.write(y); out.closeEntry();
            System.out.println("patched methods: " + n[0]);
        }
    }
}
