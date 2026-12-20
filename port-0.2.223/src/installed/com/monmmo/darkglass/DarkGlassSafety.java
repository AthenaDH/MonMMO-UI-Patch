package com.monmmo.darkglass;

// Outside com.monmmo.client: the obfuscated client has a class z.g, so a source file cannot live in package z.g.

import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.graphics.glutils.ShapeRenderer;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Keeps a Dark Glass HUD error from closing the game, and leaves a crash report behind when the game does close.
 *
 * <p>tools/wrap_hud.py renames the trainer bar's per-frame draw (z/g/dc.a(ShapeRenderer, SpriteBatch, BitmapFont,
 * OrthographicCamera)) and puts a wrapper in its place: an exception thrown anywhere in the HUD (trainer bar, minimap,
 * encounters drawer, tracker) is written to a report and that frame's HUD is dropped, instead of ending the game. The wrapper also drops the HUD's half-built draw list and its click areas.
 *
 * <p>The game prints its own trace lines (fishing, battles, warps) to stdout. The last {@value #KEEP} of them are kept
 * in memory and written next to the stack trace, under %LOCALAPPDATA%\MonMMO\darkglass-logs\. Nothing is written
 * unless something goes wrong.
 */
public final class DarkGlassSafety {
    private static final int KEEP = 800;
    private static final ArrayDeque<String> RECENT = new ArrayDeque<>();
    private static final Set<String> REPORTED = ConcurrentHashMap.newKeySet();
    private static final DateTimeFormatter STAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static volatile boolean installed;
    private static volatile int hudFailures;

    private DarkGlassSafety() {
    }

    /** Called from the HUD wrapper every frame; does its work once. */
    public static void install() {
        if (installed) {
            return;
        }
        synchronized (DarkGlassSafety.class) {
            if (installed) {
                return;
            }
            installed = true;
            try {
                System.setOut(new PrintStream(new Tee(System.out), true));
                System.setErr(new PrintStream(new Tee(System.err), true));
            } catch (Throwable ignored) {
                // keep the game's own streams
            }
            try {
                final Thread.UncaughtExceptionHandler previous = Thread.getDefaultUncaughtExceptionHandler();
                Thread.setDefaultUncaughtExceptionHandler((thread, error) -> {
                    write("crash", "The game closed on an error in thread \"" + thread.getName() + "\".", error);
                    if (previous != null) {
                        previous.uncaughtException(thread, error);
                    } else {
                        error.printStackTrace();
                    }
                });
            } catch (Throwable ignored) {
                // no handler: the game behaves as before
            }
        }
    }

    /** The HUD threw: close whatever it left open, report it once per kind of error, and let the game carry on. */
    public static void hudFailed(String where, Throwable error, ShapeRenderer shapes, SpriteBatch batch) {
        try {
            if (batch != null && batch.isDrawing()) {
                batch.end();
            }
        } catch (Throwable ignored) {
        }
        try {
            if (shapes != null && shapes.isDrawing()) {
                shapes.end();
            }
        } catch (Throwable ignored) {
        }
        hudFailures++;
        StackTraceElement[] st = error.getStackTrace();
        String key = where + "|" + error.getClass().getName() + "|" + (st.length > 0 ? st[0] : "");
        if (REPORTED.add(key)) {
            System.err.println("darkglass: the " + where + " failed (" + error + ") -- that frame's HUD is skipped, the game goes on");
            write("hud", "The Dark Glass " + where + " threw; the game kept running (HUD failures so far: " + hudFailures + ").", error);
        }
    }

    private static void write(String kind, String headline, Throwable error) {
        try {
            File dir = logDir();
            dir.mkdirs();
            File file = new File(dir, "darkglass-" + kind + "-" + LocalDateTime.now().format(STAMP) + ".log");
            StringWriter trace = new StringWriter();
            error.printStackTrace(new PrintWriter(trace));
            List<String> lines;
            synchronized (RECENT) {
                lines = new ArrayList<>(RECENT);
            }
            try (Writer w = new OutputStreamWriter(new FileOutputStream(file), StandardCharsets.UTF_8)) {
                w.write(headline + "\n");
                w.write("Dark Glass " + version() + ", Java " + System.getProperty("java.version") + ", " + System.getProperty("os.name") + "\n\n");
                w.write(trace.toString());
                w.write("\n--- last " + lines.size() + " lines the game printed ---\n");
                for (String line : lines) {
                    w.write(line);
                    w.write('\n');
                }
            }
        } catch (Throwable ignored) {
            // a report must never be the reason the game stops
        }
    }

    private static File logDir() {
        String local = System.getenv("LOCALAPPDATA");
        if (local != null && !local.isEmpty()) {
            return new File(local, "MonMMO" + File.separator + "darkglass-logs");
        }
        return new File(System.getProperty("user.home"), ".monmmo-darkglass-logs");
    }

    private static String version() {
        try {
            String home = System.getProperty("monmmo.home");
            if (home != null) {
                File f = new File(home, "app" + File.separator + "MonMMO-DarkGlass.version");
                if (f.isFile()) {
                    return new String(java.nio.file.Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8).trim();
                }
            }
        } catch (Throwable ignored) {
        }
        return "?";
    }

    private static void remember(String line) {
        synchronized (RECENT) {
            RECENT.addLast(line);
            while (RECENT.size() > KEEP) {
                RECENT.removeFirst();
            }
        }
    }

    /** Passes everything through and keeps a copy of each finished line. */
    private static final class Tee extends OutputStream {
        private final PrintStream target;
        private final StringBuilder line = new StringBuilder();
        private final java.io.ByteArrayOutputStream bytes = new java.io.ByteArrayOutputStream();

        Tee(PrintStream target) {
            this.target = target;
        }

        @Override
        public synchronized void write(int b) {
            target.write(b);
            take(b);
        }

        @Override
        public synchronized void write(byte[] b, int off, int len) {
            target.write(b, off, len);
            for (int i = off; i < off + len; i++) {
                take(b[i]);
            }
        }

        @Override
        public void flush() {
            target.flush();
        }

        private void take(int b) {
            if (b == '\n') {
                String s = new String(bytes.toByteArray(), StandardCharsets.UTF_8);
                bytes.reset();
                if (s.endsWith("\r")) {
                    s = s.substring(0, s.length() - 1);
                }
                remember(s.length() > 600 ? s.substring(0, 600) + " ..." : s);
            } else if (bytes.size() < 4096) {
                bytes.write(b);
            }
        }
    }
}
