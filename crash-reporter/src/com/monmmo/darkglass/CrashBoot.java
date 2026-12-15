package com.monmmo.darkglass;

import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 * Dark Glass entry point. The patcher sets MonMMO.cfg's app.mainclass to this class and passes the game's
 * own main class in -Ddarkglass.main. It copies everything the game prints into a log, starts the game, and
 * when the game dies with an exception it shows the crash reporter: the player says what they were doing and
 * the report (message + log) is sent to darkglass.nl.
 *
 * Nothing here may stop the game from starting: every step of our own is wrapped, and the game's main is
 * called exactly as the original launcher would call it.
 */
public final class CrashBoot {
    public static final String DEFAULT_MAIN = "com.monmmo.client.DesktopLauncherKt";
    static final long STARTED = System.currentTimeMillis();

    /** <game root>\darkglass, holding logs\ and crashes\. */
    static File home;

    static volatile Throwable otherThreadFailure;
    static volatile String otherThreadName;

    private CrashBoot() {
    }

    public static void main(String[] args) throws Throwable {
        try {
            home = homeDir();
            LogTee.install(new File(home, "logs"));
            Thread.setDefaultUncaughtExceptionHandler(CrashBoot::uncaught);
        } catch (Throwable t) {
            t.printStackTrace();
        }
        try {
            CrashReporter.handleLeftovers();
        } catch (Throwable t) {
            t.printStackTrace();
        }

        String mainName = System.getProperty("darkglass.main", DEFAULT_MAIN);
        Method main = Class.forName(mainName).getMethod("main", String[].class);
        Throwable failure = null;
        try {
            main.invoke(null, (Object) args);
        } catch (InvocationTargetException e) {
            failure = e.getCause() != null ? e.getCause() : e;
        } catch (Throwable t) {
            failure = t;
        }
        if (failure == null) {
            LogTee.flushAll();
            return;
        }
        System.err.println("[Dark Glass] The game stopped with an error:");
        failure.printStackTrace();
        LogTee.flushAll();
        if (!Boolean.getBoolean("darkglass.crash.off")) {
            try {
                CrashReporter.onCrash(failure, Thread.currentThread().getName());
            } catch (Throwable t) {
                t.printStackTrace();
            }
        }
        LogTee.flushAll();
        // The game's network threads are not daemons, so a plain return could leave a window-less process.
        System.exit(1);
    }

    private static void uncaught(Thread thread, Throwable t) {
        otherThreadFailure = t;
        otherThreadName = thread.getName();
        System.err.println("[Dark Glass] Uncaught exception in thread \"" + thread.getName() + "\":");
        t.printStackTrace();
    }

    static File homeDir() {
        String root = System.getProperty("monmmo.home");
        File base = null;
        if (root != null && !root.isEmpty()) base = new File(root);
        if (base == null || !base.isDirectory()) {
            File app = appDir();
            base = app != null && app.getParentFile() != null ? app.getParentFile() : new File(System.getProperty("user.home"), ".monmmo");
        }
        File dir = new File(base, "darkglass");
        dir.mkdirs();
        return dir;
    }

    /** The game's app\ folder: where this class's jar lives. */
    static File appDir() {
        try {
            File jar = new File(CrashBoot.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            return jar.isFile() ? jar.getParentFile() : null;
        } catch (Exception e) {
            return null;
        }
    }
}
