package com.monmmo.darkglass;

import java.awt.GraphicsEnvironment;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Properties;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;

/**
 * Builds crash reports, keeps the unsent ones in darkglass\crashes\ and sends them to darkglass.nl.
 *
 * A report is a Properties file (*.report.xml) with: kind, when, patch, game, os, java, uptime, thread, error,
 * log, and once the player has answered: message, contact, include_log, state. state "ask" = the player has
 * not seen it yet (shown on next start), "retry" = the player pressed Send but darkglass.nl could not be
 * reached (sent quietly on next start).
 *
 * JVM crashes (hs_err_pid*.log, the cfg points -XX:ErrorFile into darkglass\crashes) cannot run Java code, so
 * they are found on the next start and offered then.
 */
public final class CrashReporter {
    static final String DEFAULT_URL = "https://darkglass.nl/api/crash";
    static final int LOG_BYTES = 400 * 1024;
    static final int MAX_UPLOAD = 900 * 1024;
    static final int KEEP_SENT = 20;

    private CrashReporter() {
    }

    // ------------------------------------------------------------------ entry points

    /** The game's main thread died with this exception: ask the player now, or keep it for next start. */
    static void onCrash(Throwable failure, String thread) throws IOException {
        Properties r = newReport("exception");
        r.setProperty("thread", thread);
        StringBuilder err = new StringBuilder(stackTrace(failure));
        Throwable other = CrashBoot.otherThreadFailure;
        if (other != null && other != failure) {
            err.append("\nEarlier uncaught exception in thread \"").append(CrashBoot.otherThreadName).append("\":\n")
               .append(stackTrace(other));
        }
        r.setProperty("error", redact(err.toString()));
        r.setProperty("log", redact(LogTee.tail(LOG_BYTES)));
        File saved = save(r, "ask");
        if (GraphicsEnvironment.isHeadless()) return;
        CrashDialog.Answer a = CrashDialog.ask(r, false);
        settle(saved, r, a);
    }

    /** On start: offer reports the player has not seen, resend failed ones, pick up JVM crash files. */
    static void handleLeftovers() {
        File dir = crashDir();
        File[] hs = dir.listFiles((d, n) -> n.startsWith("hs_err_pid") && n.endsWith(".log"));
        if (hs != null) {
            for (File f : hs) {
                try {
                    adoptJvmCrash(f);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        File[] pending = dir.listFiles((d, n) -> n.endsWith(".report.xml"));
        if (pending == null || pending.length == 0) return;
        Arrays.sort(pending);
        boolean asked = false;
        for (File f : pending) {
            Properties r;
            try {
                r = load(f);
            } catch (IOException e) {
                f.delete();
                continue;
            }
            String state = r.getProperty("state", "ask");
            if ("retry".equals(state)) {
                Thread t = new Thread(() -> retry(f, r), "DarkGlass-CrashResend");
                t.setDaemon(true);
                t.start();
            } else if (!asked && !GraphicsEnvironment.isHeadless()) {
                // One question per start is plenty; older unanswered ones are dropped.
                asked = true;
                settle(f, r, CrashDialog.ask(r, true));
            } else {
                f.delete();
            }
        }
    }

    // ------------------------------------------------------------------ report files

    static File crashDir() {
        File home = CrashBoot.home != null ? CrashBoot.home : CrashBoot.homeDir();
        File d = new File(home, "crashes");
        d.mkdirs();
        return d;
    }

    static Properties newReport(String kind) {
        Properties r = new Properties();
        r.setProperty("kind", kind);
        r.setProperty("when", isoNow());
        File app = CrashBoot.appDir();
        r.setProperty("patch", readVersion(app));
        r.setProperty("game", gameVersion(app));
        r.setProperty("os", System.getProperty("os.name") + " " + System.getProperty("os.version") + " " + System.getProperty("os.arch"));
        r.setProperty("java", System.getProperty("java.vendor") + " " + System.getProperty("java.version"));
        r.setProperty("memory", (Runtime.getRuntime().maxMemory() >> 20) + " MB max, " + Runtime.getRuntime().availableProcessors() + " cpus");
        r.setProperty("uptime", Long.toString((System.currentTimeMillis() - CrashBoot.STARTED) / 1000));
        return r;
    }

    private static void adoptJvmCrash(File hsErr) throws IOException {
        Properties r = newReport("jvm_crash");
        r.setProperty("when", isoTime(hsErr.lastModified()));
        r.remove("uptime");
        String text = new String(Files.readAllBytes(hsErr.toPath()), StandardCharsets.UTF_8);
        r.setProperty("error", redact(head(text, 60 * 1024)));
        File prev = LogTee.previous;
        if (prev != null && prev.isFile() && Math.abs(prev.lastModified() - hsErr.lastModified()) < 10 * 60 * 1000L) {
            r.setProperty("log", redact(tailOfFile(prev, LOG_BYTES)));
        } else {
            r.setProperty("log", "");
        }
        save(r, "ask");
        File done = new File(hsErr.getParentFile(), hsErr.getName() + ".seen");
        done.delete();
        if (!hsErr.renameTo(done)) hsErr.delete();
    }

    static File save(Properties r, String state) throws IOException {
        r.setProperty("state", state);
        File f = new File(crashDir(), stamp() + "-" + Long.toHexString(System.nanoTime() & 0xffffff) + ".report.xml");
        write(f, r);
        return f;
    }

    private static void write(File f, Properties r) throws IOException {
        try (OutputStream o = new FileOutputStream(f)) {
            r.storeToXML(o, "Dark Glass crash report", StandardCharsets.UTF_8);
        }
    }

    private static Properties load(File f) throws IOException {
        Properties r = new Properties();
        try (InputStream in = new FileInputStream(f)) {
            r.loadFromXML(in);
        }
        return r;
    }

    /** Applies the player's answer: send, keep for a quiet retry, or forget. */
    private static void settle(File f, Properties r, CrashDialog.Answer a) {
        if (a == null || !a.send) {
            f.delete();
            return;
        }
        // Sending happened inside the dialog so the player saw the result; here we only file it.
        if (a.sentId != null) {
            markSent(f, a.sentId);
        } else {
            try {
                write(f, r); // r holds message/contact/include_log/state=retry, set by the dialog
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private static void retry(File f, Properties r) {
        try {
            String id = send(r);
            markSent(f, id);
            System.out.println("[Dark Glass] sent an earlier crash report, id " + id);
        } catch (IOException e) {
            System.out.println("[Dark Glass] could not send an earlier crash report yet: " + e.getMessage());
        }
    }

    private static void markSent(File f, String id) {
        File sent = new File(f.getParentFile(), f.getName().replace(".report.xml", ".sent-" + id.replaceAll("[^A-Za-z0-9-]", "") + ".xml"));
        if (!f.renameTo(sent)) f.delete();
        File[] old = f.getParentFile().listFiles((d, n) -> n.contains(".sent-"));
        if (old != null && old.length > KEEP_SENT) {
            Arrays.sort(old);
            for (int i = 0; i < old.length - KEEP_SENT; i++) old[i].delete();
        }
    }

    // ------------------------------------------------------------------ sending

    static String uploadUrl() {
        return System.getProperty("darkglass.crash.url", DEFAULT_URL);
    }

    /** POSTs the report as gzip'd JSON and returns the id darkglass.nl gave it. */
    static String send(Properties r) throws IOException {
        boolean withLog = !"false".equals(r.getProperty("include_log"));
        String log = withLog ? r.getProperty("log", "") : "";
        byte[] body = gzip(toJson(r, log));
        // A front proxy caps bodies at 1 MB: trim the log from the top until it fits.
        while (body.length > MAX_UPLOAD && log.length() > 1000) {
            log = log.substring(log.length() / 2);
            body = gzip(toJson(r, log));
        }
        HttpURLConnection c = (HttpURLConnection) URI.create(uploadUrl()).toURL().openConnection();
        c.setConnectTimeout(8000);
        c.setReadTimeout(15000);
        c.setDoOutput(true);
        c.setRequestMethod("POST");
        c.setRequestProperty("Content-Type", "application/json; charset=utf-8");
        c.setRequestProperty("Content-Encoding", "gzip");
        c.setRequestProperty("User-Agent", "DarkGlass-CrashReporter/1 (patch " + r.getProperty("patch", "?") + ")");
        c.setFixedLengthStreamingMode(body.length);
        try (OutputStream o = c.getOutputStream()) {
            o.write(body);
        }
        int code = c.getResponseCode();
        InputStream in = code < 400 ? c.getInputStream() : c.getErrorStream();
        String reply = in == null ? "" : new String(readAll(in), StandardCharsets.UTF_8);
        if (code != 200 && code != 201) {
            throw new IOException("darkglass.nl answered " + code + (code == 429 ? " (too many reports, try later)" : ""));
        }
        Matcher m = Pattern.compile("\"id\"\\s*:\\s*\"([^\"]+)\"").matcher(reply);
        return m.find() ? m.group(1) : "ok";
    }

    static String toJson(Properties r, String log) {
        StringBuilder b = new StringBuilder(log.length() + 4096);
        b.append("{\"schema\":1");
        for (String k : new String[] {"kind", "when", "patch", "game", "os", "java", "memory", "uptime", "thread", "message", "contact", "error"}) {
            String v = r.getProperty(k);
            if (v != null) json(b.append(",\"").append(k).append("\":"), v);
        }
        json(b.append(",\"log\":"), log);
        return b.append('}').toString();
    }

    private static void json(StringBuilder b, String s) {
        b.append('"');
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            switch (ch) {
                case '"': b.append("\\\""); break;
                case '\\': b.append("\\\\"); break;
                case '\n': b.append("\\n"); break;
                case '\r': b.append("\\r"); break;
                case '\t': b.append("\\t"); break;
                default:
                    if (ch < 0x20) b.append(String.format("\\u%04x", (int) ch));
                    else b.append(ch);
            }
        }
        b.append('"');
    }

    private static byte[] gzip(String s) throws IOException {
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        try (GZIPOutputStream g = new GZIPOutputStream(bo)) {
            g.write(s.getBytes(StandardCharsets.UTF_8));
        }
        return bo.toByteArray();
    }

    // ------------------------------------------------------------------ privacy

    private static final Pattern[] SECRETS = {
        // --pass <value> / --user <value> on a printed command line
        Pattern.compile("(?i)(--(?:pass|password|token)[ =])\\S+"),
        // password=..., token: ..., session=..., authorization: ...
        Pattern.compile("(?i)\\b((?:pass(?:word)?|pwd|token|secret|session(?:id|key|token)?|auth(?:orization|token)?|cookie)\\b\\s*[=:]\\s*[\"']?)(?:bearer\\s+)?[^\\s,;&\"']+"),
    };
    private static final Pattern WIN_USER = Pattern.compile("(?i)([A-Z]:[\\\\/]+Users[\\\\/]+)[^\\\\/\\s:\"']+");
    private static final Pattern NIX_USER = Pattern.compile("(/home/|/Users/)[^/\\s:\"']+");

    /** Takes passwords, tokens and the Windows user name out of text that is about to leave the PC. */
    static String redact(String s) {
        if (s == null || s.isEmpty()) return s;
        for (Pattern p : SECRETS) s = p.matcher(s).replaceAll("$1***");
        s = WIN_USER.matcher(s).replaceAll("$1<user>");
        s = NIX_USER.matcher(s).replaceAll("$1<user>");
        String name = System.getProperty("user.name");
        if (name != null && name.length() >= 4) s = s.replaceAll("(?i)\\b" + Pattern.quote(name) + "\\b", "<user>");
        return s;
    }

    // ------------------------------------------------------------------ small helpers

    static String stackTrace(Throwable t) {
        StringWriter w = new StringWriter();
        t.printStackTrace(new PrintWriter(w));
        return w.toString();
    }

    private static String readVersion(File app) {
        try {
            if (app != null) {
                File v = new File(app, "MonMMO-DarkGlass.version");
                if (v.isFile()) return new String(Files.readAllBytes(v.toPath()), StandardCharsets.UTF_8).trim();
            }
        } catch (IOException ignored) {
        }
        return "unknown";
    }

    private static String gameVersion(File app) {
        if (app != null) {
            String[] names = app.list((d, n) -> n.startsWith("client-") && n.endsWith(".jar"));
            if (names != null && names.length > 0) return names[0].substring(7, names[0].length() - 4);
        }
        return "unknown";
    }

    private static String head(String s, int max) {
        return s.length() <= max ? s : s.substring(0, max) + "\n[... cut ...]";
    }

    private static String tailOfFile(File f, int max) throws IOException {
        byte[] all = Files.readAllBytes(f.toPath());
        int from = Math.max(0, all.length - max);
        String s = new String(all, from, all.length - from, StandardCharsets.UTF_8);
        if (from > 0) {
            int nl = s.indexOf('\n');
            if (nl >= 0) s = s.substring(nl + 1);
        }
        return s;
    }

    private static byte[] readAll(InputStream in) throws IOException {
        ByteArrayOutputStream bo = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        for (int n; (n = in.read(buf)) > 0 && bo.size() < 65536; ) bo.write(buf, 0, n);
        return bo.toByteArray();
    }

    private static String stamp() {
        return new SimpleDateFormat("yyyyMMdd-HHmmss").format(new Date());
    }

    private static String isoNow() {
        return isoTime(System.currentTimeMillis());
    }

    private static String isoTime(long ms) {
        SimpleDateFormat f = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'");
        f.setTimeZone(TimeZone.getTimeZone("UTC"));
        return f.format(new Date(ms));
    }
}
