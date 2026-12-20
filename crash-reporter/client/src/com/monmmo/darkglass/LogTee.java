package com.monmmo.darkglass;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/**
 * Copies everything written to System.out and System.err into logs\latest.log (the previous run is kept as
 * previous.log) and into a ring buffer that the crash report takes its log from.
 *
 * The game replaces System.out with a fresh PrintStream on start, so a watcher wraps whatever stream is
 * current again whenever it is not ours.
 */
final class LogTee extends OutputStream {
    static final int RING_BYTES = 1 << 20;
    static final long FILE_CAP = 32L << 20;

    private static final byte[] ring = new byte[RING_BYTES];
    private static int ringPos;
    private static boolean ringFull;
    private static OutputStream file;
    private static long fileBytes;
    static File latest, previous;

    private final OutputStream target;
    /** Another tee (e.g. DarkGlassSafety) may sit between two of ours: only the outermost one records. */
    private static final ThreadLocal<int[]> depth = ThreadLocal.withInitial(() -> new int[1]);

    private LogTee(OutputStream target) {
        this.target = target;
    }

    static synchronized void install(File logDir) {
        logDir.mkdirs();
        latest = new File(logDir, "latest.log");
        previous = new File(logDir, "previous.log");
        if (latest.isFile()) {
            previous.delete();
            latest.renameTo(previous);
        }
        try {
            file = new FileOutputStream(latest);
        } catch (IOException e) {
            file = null;
        }
        wrapStreams();
        Thread watcher = new Thread(LogTee::watch, "DarkGlass-LogTee");
        watcher.setDaemon(true);
        watcher.start();
        System.out.println("[Dark Glass] log: " + latest.getAbsolutePath());
    }

    private static void watch() {
        long until = System.currentTimeMillis() + 15000;
        while (true) {
            try {
                Thread.sleep(System.currentTimeMillis() < until ? 20 : 500);
            } catch (InterruptedException e) {
                return;
            }
            wrapStreams();
        }
    }

    private static void wrapStreams() {
        PrintStream out = System.out;
        if (!(out instanceof Wrapped)) System.setOut(new Wrapped(out));
        PrintStream err = System.err;
        if (!(err instanceof Wrapped)) System.setErr(new Wrapped(err));
    }

    /** The PrintStream we install; the marker type lets the watcher see it is still ours. */
    private static final class Wrapped extends PrintStream {
        Wrapped(PrintStream original) {
            super(new LogTee(original), true, StandardCharsets.UTF_8);
        }
    }

    @Override
    public void write(int b) throws IOException {
        write(new byte[] {(byte) b}, 0, 1);
    }

    @Override
    public void write(byte[] b, int off, int len) throws IOException {
        int[] d = depth.get();
        d[0]++;
        try {
            target.write(b, off, len);
        } finally {
            d[0]--;
            if (d[0] == 0) record(b, off, len);
        }
    }

    @Override
    public void flush() throws IOException {
        target.flush();
    }

    private static synchronized void record(byte[] b, int off, int len) {
        for (int i = 0; i < len; ) {
            int n = Math.min(len - i, RING_BYTES - ringPos);
            System.arraycopy(b, off + i, ring, ringPos, n);
            ringPos += n;
            i += n;
            if (ringPos == RING_BYTES) {
                ringPos = 0;
                ringFull = true;
            }
        }
        if (file != null && fileBytes < FILE_CAP) {
            try {
                file.write(b, off, len);
                fileBytes += len;
            } catch (IOException e) {
                file = null;
            }
        }
    }

    static synchronized void flushAll() {
        try {
            System.out.flush();
            System.err.flush();
            if (file != null) file.flush();
        } catch (IOException ignored) {
        }
    }

    /** The newest output of this run, up to maxBytes, starting at a line break. */
    static synchronized String tail(int maxBytes) {
        int size = ringFull ? RING_BYTES : ringPos;
        int take = Math.min(size, maxBytes);
        byte[] out = new byte[take];
        int start = (ringPos - take + RING_BYTES) % RING_BYTES;
        for (int i = 0; i < take; i++) out[i] = ring[(start + i) % RING_BYTES];
        String s = new String(out, StandardCharsets.UTF_8);
        if (take < size) {
            int nl = s.indexOf('\n');
            if (nl >= 0) s = s.substring(nl + 1);
        }
        return s;
    }
}
