// The player's normal "MonMMO Launcher" shortcuts (desktop, Start menu, taskbar) open Dark Glass while it is installed.
// Compiled into both the patcher and the updater. The official installer writes its shortcuts again with every launcher
// update, so the updater repeats this at each start. Removing Dark Glass, or switching the option off, puts them back.

using System;
using System.Collections.Generic;
using System.IO;
using System.Reflection;
using System.Runtime.InteropServices;

namespace DarkGlassShared
{
    internal static class Shortcuts
    {
        private const string Mark = "MonMMO Launcher (opens Dark Glass)";

        private static string OffFile(string launcherDir) { return Path.Combine(launcherDir, "darkglass", "shortcuts-off"); }

        public static bool Wanted(string launcherDir) { return !File.Exists(OffFile(launcherDir)); }

        public static void SetWanted(string launcherDir, bool on)
        {
            string f = OffFile(launcherDir);
            if (on) { if (File.Exists(f)) File.Delete(f); return; }
            Directory.CreateDirectory(Path.GetDirectoryName(f));
            File.WriteAllText(f, "The normal MonMMO shortcuts keep opening the original launcher.");
        }

        private static IEnumerable<string> Folders(string launcherDir, bool test)
        {
            if (test) return new[] { Path.Combine(launcherDir, "test-shortcuts") };
            string roaming = Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData);
            return new[]
            {
                Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory),
                Environment.GetFolderPath(Environment.SpecialFolder.Programs),
                Path.Combine(roaming, @"Microsoft\Internet Explorer\Quick Launch\User Pinned\TaskBar")
            };
        }

        /// <summary>on: official launcher -> Dark Glass. off: back again. Returns how many shortcuts changed.</summary>
        public static int Point(string launcherDir, bool on, bool test, Action<string> log)
        {
            string official = Path.Combine(launcherDir, "monmmo-launcher.exe"), ours = Path.Combine(launcherDir, "DarkGlass-Updater.exe");
            string icon = Path.Combine(launcherDir, "monmmo-launcher-darkglass.exe");
            if (on && (!File.Exists(ours) || !File.Exists(icon))) return 0;
            Type t = Type.GetTypeFromProgID("WScript.Shell");
            if (t == null) return 0;
            object shell = Activator.CreateInstance(t);
            int n = 0;
            try
            {
                foreach (string dir in Folders(launcherDir, test))
                {
                    if (!Directory.Exists(dir)) continue;
                    foreach (string lnk in Directory.GetFiles(dir, "*.lnk"))
                    {
                        object sc = null;
                        try
                        {
                            sc = t.InvokeMember("CreateShortcut", BindingFlags.InvokeMethod, null, shell, new object[] { lnk });
                            string target = Read(sc, "TargetPath");
                            if (on ? !Same(target, official) || Read(sc, "Arguments").Length > 0 : !Same(target, ours) || Read(sc, "Description") != Mark) continue;
                            Write(sc, "TargetPath", on ? ours : official);
                            Write(sc, "IconLocation", (on ? icon : official) + ",0");
                            Write(sc, "Description", on ? Mark : "");
                            sc.GetType().InvokeMember("Save", BindingFlags.InvokeMethod, null, sc, null);
                            n++;
                        }
                        catch (Exception ex) { log("Note: could not change the shortcut " + Path.GetFileName(lnk) + " (" + (ex.InnerException ?? ex).Message + ")."); }
                        finally { if (sc != null) Marshal.FinalReleaseComObject(sc); }
                    }
                }
            }
            finally { Marshal.FinalReleaseComObject(shell); }
            if (n > 0) log(on ? "The normal MonMMO shortcuts now open Dark Glass (" + n + ")." : "The normal MonMMO shortcuts open the original launcher again (" + n + ").");
            return n;
        }

        private static string Read(object sc, string p) { return Convert.ToString(sc.GetType().InvokeMember(p, BindingFlags.GetProperty, null, sc, null)) ?? ""; }

        private static void Write(object sc, string p, string v) { sc.GetType().InvokeMember(p, BindingFlags.SetProperty, null, sc, new object[] { v }); }

        private static bool Same(string a, string b) { return string.Equals(a, b, StringComparison.OrdinalIgnoreCase); }
    }
}
