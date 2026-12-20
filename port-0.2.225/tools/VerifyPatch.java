import java.net.URL;
import java.net.URLClassLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.zip.ZipFile;

/** Load every patched class with the installed client to catch verifier/linkage errors. */
public final class VerifyPatch {
    public static void main(String[] args) throws Exception {
        Path patch = Path.of(args[0]);
        Path app = Path.of(args[1]);
        var urls = new ArrayList<URL>();
        urls.add(patch.toUri().toURL());
        try (var files = Files.list(app)) {
            for (Path jar : files.filter(p -> p.toString().endsWith(".jar")).toList())
                urls.add(jar.toUri().toURL());
        }
        int checked = 0;
        int failed = 0;
        try (URLClassLoader loader = new URLClassLoader(urls.toArray(URL[]::new));
             ZipFile zip = new ZipFile(patch.toFile())) {
            for (var entries = zip.entries(); entries.hasMoreElements();) {
                String name = entries.nextElement().getName();
                if (!name.endsWith(".class")) continue;
                String binary = name.substring(0, name.length() - 6).replace('/', '.');
                try {
                    Class<?> type = Class.forName(binary, false, loader);
                    type.getDeclaredMethods();
                    checked++;
                } catch (Throwable error) {
                    failed++;
                    System.out.println("FAIL " + binary + " " + error);
                }
            }
        }
        System.out.println("Verified classes: " + checked + "; failed: " + failed);
        if (failed != 0) System.exit(1);
    }
}
