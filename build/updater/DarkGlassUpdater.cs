// Dark Glass Updater: what the "MonMMO Dark Glass" desktop shortcut starts. It checks
// https://darkglass.nl/latest.json for a newer Dark Glass patch built for the player's game version,
// offers it (Update / Skip), then downloads the patcher, checks its SHA-256, backs up the installed
// patch, runs the patcher's silent install and opens the Dark Glass launcher. With nothing new, or
// offline, it opens the launcher straight away.
//
// The patcher embeds this exe as "DarkGlass-Updater.exe" and installs it beside the launcher.
// Installed version: app\MonMMO-DarkGlass.version (written by the patcher on install).
// Log: %TEMP%\darkglass-updater.log
//
// Build: csc /target:winexe /r:System.Web.Extensions.dll DarkGlassUpdater.cs

using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Drawing;
using System.Drawing.Drawing2D;
using System.IO;
using System.Linq;
using System.Net;
using System.Net.Sockets;
using System.Security.Cryptography;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading;
using System.Web.Script.Serialization;
using System.Windows.Forms;

namespace DarkGlassUpdater
{
    internal static class Program
    {
        public const string FeedBase = "https://darkglass.nl/";
        /// <summary>Folder with the launcher exes, version.txt and darkglass\ (the patcher copy, mods cache). --data overrides it for tests.</summary>
        public static string LauncherDir = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "MonMMO Launcher");
        public static string Feed = FeedBase;
        public static int Port = 47613;
        /// <summary>--data was given.</summary>
        public static bool TestData;
        public static bool NoWatch;
        /// <summary>Keep the bridge up when the launcher is closed (autostart at logon, or --resident).</summary>
        public static bool Resident;
        public const string RunValue = "MonMMO Dark Glass Bridge";
        private const string RunKey = @"Software\Microsoft\Windows\CurrentVersion\Run";

        public static bool AutostartOn()
        {
            try { using (Microsoft.Win32.RegistryKey k = Microsoft.Win32.Registry.CurrentUser.OpenSubKey(RunKey)) return k != null && k.GetValue(RunValue) != null; }
            catch (Exception) { return false; }
        }

        /// <summary>Per-user autostart (HKCU Run) of "DarkGlass-Updater.exe --serve" so the launcher's Mods/Update buttons work however it was opened.</summary>
        public static void SetAutostart(bool on, string exe)
        {
            using (Microsoft.Win32.RegistryKey k = Microsoft.Win32.Registry.CurrentUser.CreateSubKey(RunKey))
            {
                if (on) k.SetValue(RunValue, "\"" + exe + "\" --serve");
                else if (k.GetValue(RunValue) != null) k.DeleteValue(RunValue);
            }
        }
        public static string ExtraModsDir;
        public static string[] AppOrigins = { "http://tauri.localhost", "https://tauri.localhost", "tauri://localhost" };
        private static readonly string LogPath = Path.Combine(Path.GetTempPath(), "darkglass-updater.log");

        public static void Log(string s)
        {
            try { File.AppendAllText(LogPath, DateTime.Now.ToString("yyyy-MM-dd HH:mm:ss") + " " + s + Environment.NewLine); }
            catch (Exception) { }
        }

        [STAThread]
        public static int Main(string[] args)
        {
            bool checkOnly = args.Contains("--check");
            bool noLaunch = args.Contains("--no-launch") || checkOnly;
            string feed = FeedBase;
            for (int i = 0; i + 1 < args.Length; i++)
            {
                if (args[i] == "--feed") feed = args[i + 1];
                else if (args[i] == "--app") Game.AppOverride = args[i + 1]; // testing on a copy of the game
                else if (args[i] == "--data") { LauncherDir = Path.GetFullPath(args[i + 1]); TestData = true; } // testing: stand-in for %LOCALAPPDATA%\MonMMO Launcher
                else if (args[i] == "--port") Port = int.Parse(args[i + 1]);  // testing on a spare port
                else if (args[i] == "--mods-dir") ExtraModsDir = args[i + 1]; // testing: extra folder of local mod packages
                else if (args[i] == "--allow-origin") AppOrigins = AppOrigins.Concat(new[] { args[i + 1] }).ToArray(); // testing: serve a page from a test web server
            }
            Feed = feed;
            NoWatch = args.Contains("--no-watch");
            Resident = args.Contains("--resident") || AutostartOn();
            if (args.Contains("--autostart-on") || args.Contains("--autostart-off"))
            {
                // Run by hand (or by the patcher) to switch the per-user autostart. No window.
                SetAutostart(args.Contains("--autostart-on"), Path.Combine(LauncherDir, "DarkGlass-Updater.exe"));
                Log("autostart " + (args.Contains("--autostart-on") ? "on" : "off"));
                return 0;
            }
            CleanOld();
            if (!checkOnly) RepairLauncher(!args.Contains("--serve"));
            try { if (DarkGlassShared.Shortcuts.Wanted(LauncherDir)) DarkGlassShared.Shortcuts.Point(LauncherDir, true, TestData, Log); }
            catch (Exception ex) { Log("shortcuts: " + ex.Message); }
            Game.SkipLauncher = args.Contains("--no-launcher-update");
            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            try
            {
                if (args.Contains("--serve"))
                {
                    // Used by Launch-DarkGlass-Launcher.bat: only the bridge, the launcher is opened by the caller.
                    Bridge.Serve(args.Contains("--no-watch") ? 3000 : 4000);
                    return 0;
                }
                if (args.Contains("--after-update"))
                {
                    // Started by the previous updater once it installed this one: just open the launcher.
                    if (StartLauncher() && !args.Contains("--no-bridge")) Bridge.Serve(20000);
                    return 0;
                }
                Offer offer = Offer.Find(feed, false);
                if (checkOnly)
                {
                    Console.WriteLine(offer == null ? "no update" : "update " + offer.Installed + " -> " + offer.Version);
                    return 0;
                }
                if (offer != null)
                {
                    UpdateForm form = new UpdateForm(offer);
                    if (args.Contains("--auto")) form.Shown += (s, e) => form.AutoUpdate(); // unattended test run
                    Application.Run(form);
                    if (form.Updated && !noLaunch && HandOver()) return 0;
                }
            }
            catch (Exception ex)
            {
                Log("ERROR " + ex);
            }
            if (!noLaunch)
            {
                bool dg = StartLauncher();
                if (dg && !args.Contains("--no-bridge")) Bridge.Serve(4000);
            }
            else if (args.Contains("--bridge-only")) Bridge.Serve(3000);
            return 0;
        }

        /// <summary>
        /// After an update the freshly installed updater (it may be newer than this running one) opens the
        /// launcher and serves its Mods page.
        /// </summary>
        public static bool HandOver()
        {
            string fresh = Path.Combine(LauncherDir, "DarkGlass-Updater.exe");
            try
            {
                if (!File.Exists(fresh)) return false;
                Process.Start(new ProcessStartInfo(fresh, "--after-update") { WorkingDirectory = LauncherDir, UseShellExecute = false });
                Log("handed over to the installed updater");
                return true;
            }
            catch (Exception ex)
            {
                Log("hand over failed: " + ex.Message);
                return false;
            }
        }

        /// <summary>Old updater copies renamed out of the way by an update (a running exe cannot be overwritten, but it can be renamed).</summary>
        private static void CleanOld()
        {
            try
            {
                foreach (string f in Directory.GetFiles(LauncherDir, "DarkGlass-Updater.exe.old*"))
                    try { File.Delete(f); } catch (Exception) { }
            }
            catch (Exception) { }
        }

        /// <summary>
        /// The Dark Glass launcher is gone while this program is still here (antivirus does that): put it back from the kept
        /// patcher. When that fails, say so instead of silently opening the original launcher.
        /// </summary>
        private static void RepairLauncher(bool tell)
        {
            string exe = Path.Combine(LauncherDir, "monmmo-launcher-darkglass.exe"), patcher = Path.Combine(LauncherDir, "darkglass", "MonMMO-Patcher.exe");
            if (File.Exists(exe)) return;
            Log("the Dark Glass launcher is missing");
            try
            {
                if (File.Exists(patcher))
                {
                    ProcessStartInfo si = new ProcessStartInfo(patcher, "--launcher-install" + (TestData ? " --launcher-dir \"" + LauncherDir.TrimEnd('\\') + "\"" : "")) { UseShellExecute = false, CreateNoWindow = true };
                    using (Process p = Process.Start(si)) p.WaitForExit(60000);
                }
            }
            catch (Exception ex) { Log("repair failed: " + ex.Message); }
            Log(File.Exists(exe) ? "the Dark Glass launcher was put back" : "the Dark Glass launcher could not be put back");
            if (!File.Exists(exe) && tell && !TestData)
                MessageBox.Show("The Dark Glass launcher is missing, so the original launcher opens instead.\n\nYour antivirus may have removed it. Allow \"monmmo-launcher-darkglass.exe\" there, then run MonMMO-Patcher.exe again.",
                    "MonMMO Dark Glass", MessageBoxButtons.OK, MessageBoxIcon.Warning);
        }

        /// <summary>Opens the Dark Glass launcher (or the original one); true when it is the Dark Glass one.</summary>
        public static bool StartLauncher()
        {
            foreach (string name in new[] { "monmmo-launcher-darkglass.exe", "monmmo-launcher.exe" })
            {
                string exe = Path.Combine(LauncherDir, name);
                if (!File.Exists(exe)) continue;
                try { Process.Start(new ProcessStartInfo(exe) { WorkingDirectory = LauncherDir }); }
                catch (Exception ex) { Log("could not start " + exe + ": " + ex.Message); return false; }
                return name.Contains("darkglass");
            }
            return false;
        }
    }

    // ------------------------------------------------------------------ what is installed, what is offered

    internal sealed class Offer
    {
        /// <summary>The patch was installed, but a game update replaced the game's app folder and took it out.</summary>
        public bool Wiped;
        public string Version, Installed, ClientVersion, Tag, AppDir, PatcherUrl, Sha256, NotesUrl, Feed;
        public long Size;
        public string Notes = "";

        private static string Get(Dictionary<string, object> d, string k)
        {
            object v;
            return d.TryGetValue(k, out v) && v != null ? Convert.ToString(v) : null;
        }

        public static Offer Find(string feed, bool ignoreSkip)
        {
            string appDir = Game.FindAppDir();
            if (appDir == null) { Program.Log("no game folder found"); return null; }
            string client = Game.ClientVersion(appDir);
            string installed = Game.InstalledPatch(appDir);
            bool wiped = Game.PatchWiped(appDir);
            if (wiped)
            {
                installed = Game.LauncherPatchVersion();
                Program.Log("a game update removed the Dark Glass patch (v" + installed + " was installed) from " + appDir);
            }
            else if (!ignoreSkip && !File.Exists(Path.Combine(appDir, "MonMMO-DarkGlass-Patch.jar")))
            {
                // Taken out with the patcher, or never installed: do not offer it by itself. Asking for it in the launcher (ignoreSkip) is fine.
                Program.Log("the Dark Glass patch is not installed in " + appDir);
                return null;
            }

            string json = Net.GetText(feed + "latest.json", 4000);
            var d = (Dictionary<string, object>)new JavaScriptSerializer().DeserializeObject(json);
            Offer o = new Offer { Feed = feed, AppDir = appDir, Wiped = wiped, Installed = installed ?? "unknown", Tag = Get(d, "tag"),
                                  Version = Get(d, "patch_version"), ClientVersion = Get(d, "client_version") };
            if (o.Version == null) throw new InvalidDataException("latest.json has no patch_version");
            Program.Log("installed " + o.Installed + " (client " + client + "), latest " + o.Version + " (client " + o.ClientVersion + ")");

            // A wiped patch is put back even when it is the version the player already had, but never an older one.
            if (installed != null && Cmp(o.Version, installed) < (wiped ? 0 : 1)) return null;
            if (client != null && o.ClientVersion != null && client != o.ClientVersion)
            {
                Program.Log("latest is built for client " + o.ClientVersion + ", this game is " + client + ": not offered");
                return null;
            }
            if (!ignoreSkip && Settings.Get("skip") == o.Version) { Program.Log("player skipped " + o.Version); return null; }

            string patcher = Get(d, "patcher") ?? "";
            object filesObj;
            if (d.TryGetValue("files", out filesObj) && filesObj is object[])
            {
                foreach (object f in (object[])filesObj)
                {
                    var fd = f as Dictionary<string, object>;
                    if (fd == null || Get(fd, "name") != "MonMMO-Patcher.exe") continue;
                    o.Sha256 = (Get(fd, "sha256") ?? "").ToLowerInvariant();
                    o.Size = Convert.ToInt64(fd["size"]);
                    if (Get(fd, "url") != null) patcher = Get(fd, "url");
                }
            }
            if (string.IsNullOrEmpty(patcher) || string.IsNullOrEmpty(o.Sha256) || o.Sha256.Length != 64)
                throw new InvalidDataException("latest.json has no patcher with a sha256");
            o.PatcherUrl = Net.Resolve(feed, patcher);
            string notes = Get(d, "notes");
            if (notes != null)
            {
                o.NotesUrl = Net.Resolve(feed, notes);
                try { o.Notes = Markdown.ToText(Net.GetText(o.NotesUrl, 4000)); }
                catch (Exception ex) { Program.Log("notes: " + ex.Message); }
            }
            return o;
        }

        /// <summary>Only the published patcher (url, size, sha256), whatever is installed. For the mod switcher's patcher copy.</summary>
        public static Offer FindPatcher(string feed)
        {
            var d = (Dictionary<string, object>)new JavaScriptSerializer().DeserializeObject(Net.GetText(feed + "latest.json", 4000));
            Offer o = new Offer { Feed = feed, Tag = Get(d, "tag"), Version = Get(d, "patch_version"), ClientVersion = Get(d, "client_version") };
            string patcher = Get(d, "patcher") ?? "";
            object filesObj;
            if (d.TryGetValue("files", out filesObj) && filesObj is object[])
            {
                foreach (object f in (object[])filesObj)
                {
                    var fd = f as Dictionary<string, object>;
                    if (fd == null || Get(fd, "name") != "MonMMO-Patcher.exe") continue;
                    o.Sha256 = (Get(fd, "sha256") ?? "").ToLowerInvariant();
                    o.Size = Convert.ToInt64(fd["size"]);
                    if (Get(fd, "url") != null) patcher = Get(fd, "url");
                }
            }
            if (o.Version == null || string.IsNullOrEmpty(patcher) || o.Sha256 == null || o.Sha256.Length != 64)
                throw new InvalidDataException("latest.json has no patcher with a sha256");
            o.PatcherUrl = Net.Resolve(feed, patcher);
            return o;
        }

        public static int Cmp(string a, string b)
        {
            int[] x = Parts(a), y = Parts(b);
            for (int i = 0; i < Math.Max(x.Length, y.Length); i++)
            {
                int p = i < x.Length ? x[i] : 0, q = i < y.Length ? y[i] : 0;
                if (p != q) return p.CompareTo(q);
            }
            return 0;
        }

        private static int[] Parts(string v)
        {
            return Regex.Matches(v ?? "", @"\d+").Cast<Match>().Select(m => int.Parse(m.Value)).ToArray();
        }
    }

    internal static class Game
    {
        public static string AppOverride;
        public static bool SkipLauncher;

        public static string FindAppDir()
        {
            if (AppOverride != null) return File.Exists(Path.Combine(AppOverride, "MonMMO.cfg")) ? AppOverride : null;
            string local = Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData);
            string desktop = Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory);
            List<string> roots = new List<string>();
            string saved = PatcherSetting("gameDir");
            if (!string.IsNullOrWhiteSpace(saved)) roots.Add(saved.Trim());
            string chosen = LauncherGameDir();
            if (chosen != null) roots.Add(chosen);
            roots.Add(Path.Combine(local, "MonMMO", "game", "MonMMO"));
            roots.Add(Path.Combine(local, "MonMMO", "game"));
            roots.Add(Path.Combine(local, "MonMMO"));
            roots.Add(Path.Combine(desktop, "MONMMO"));
            foreach (string r in roots)
                foreach (string c in new[] { r, Path.Combine(r, "app"), Path.Combine(r, "MonMMO", "app") })
                    if (File.Exists(Path.Combine(c, "MonMMO.cfg"))) return c;
            return null;
        }

        /// <summary>The game folder chosen in the official launcher (0.8.89 and newer, Settings), or null for the default one.</summary>
        private static string LauncherGameDir()
        {
            try
            {
                string f = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData), "MonMMO Launcher", "config.json");
                if (!File.Exists(f)) return null;
                var d = new JavaScriptSerializer { MaxJsonLength = int.MaxValue }.DeserializeObject(File.ReadAllText(f, Encoding.UTF8)) as Dictionary<string, object>;
                object v;
                return d != null && d.TryGetValue("gameDir", out v) && v is string && ((string)v).Trim().Length > 0 ? ((string)v).Trim() : null;
            }
            catch (Exception) { return null; }
        }

        /// <summary>From app\client-X.Y.Z.jar.</summary>
        public static string ClientVersion(string appDir)
        {
            foreach (string f in Directory.GetFiles(appDir, "client-*.jar"))
            {
                Match m = Regex.Match(Path.GetFileName(f), @"^client-(\d+(?:\.\d+)+)\.jar$");
                if (m.Success) return m.Groups[1].Value;
            }
            return null;
        }

        /// <summary>
        /// True when the patch was installed on this PC but its jar is gone. The official launcher replaces the whole app
        /// folder when it updates the game, which deletes the jar and MonMMO-DarkGlass.version with it; only version.txt
        /// beside the launcher still says that this player uses Dark Glass. A patch that the player took out with the
        /// patcher (it leaves darkglass\patch-removed) does not count.
        /// </summary>
        public static bool PatchWiped(string appDir)
        {
            return !File.Exists(Path.Combine(appDir, "MonMMO-DarkGlass-Patch.jar"))
                && !File.Exists(Path.Combine(Program.LauncherDir, "darkglass", "patch-removed"))
                && LauncherPatchVersion() != null;
        }

        /// <summary>version.txt beside the launcher: the patch version that was installed last.</summary>
        public static string LauncherPatchVersion()
        {
            try
            {
                string v = File.ReadAllText(Path.Combine(Program.LauncherDir, "version.txt")).Trim();
                return v.Length == 0 ? null : v;
            }
            catch (Exception) { return null; }
        }

        public static string InstalledPatch(string appDir)
        {
            try
            {
                string p = Path.Combine(appDir, "MonMMO-DarkGlass.version");
                if (!File.Exists(p)) return null;
                string v = File.ReadAllLines(p).FirstOrDefault(l => l.Trim().Length > 0);
                return v == null ? null : v.Trim();
            }
            catch (Exception) { return null; }
        }

        private static bool runningCache;
        private static DateTime runningAt = DateTime.MinValue;

        /// <summary>Is MonMMO running? (answer kept for 2 s: the launcher polls /status)</summary>
        public static bool Running()
        {
            lock (typeof(Game))
            {
                if ((DateTime.UtcNow - runningAt).TotalSeconds < 2) return runningCache;
                try { runningCache = Process.GetProcessesByName("MonMMO").Length > 0 || JavaGameRunning(); }
                catch (Exception) { runningCache = false; }
                runningAt = DateTime.UtcNow;
                return runningCache;
            }
        }

        private static bool JavaGameRunning()
        {
            foreach (Process p in Process.GetProcessesByName("java"))
            {
                try { if (p.MainModule.FileName.IndexOf("MonMMO", StringComparison.OrdinalIgnoreCase) >= 0) return true; }
                catch (Exception) { }
            }
            return false;
        }

        private static string PatcherSetting(string key)
        {
            try
            {
                string f = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData), "MonMMO DarkGlass Patcher", "settings.ini");
                if (!File.Exists(f)) return null;
                foreach (string line in File.ReadAllLines(f))
                    if (line.StartsWith(key + "=")) return line.Substring(key.Length + 1);
            }
            catch (Exception) { }
            return null;
        }
    }

    internal static class Settings
    {
        private static readonly string FilePath = Path.Combine(Program.LauncherDir, "darkglass-updater.ini");

        public static string Get(string key)
        {
            try
            {
                if (!File.Exists(FilePath)) return null;
                foreach (string line in File.ReadAllLines(FilePath))
                    if (line.StartsWith(key + "=")) return line.Substring(key.Length + 1);
            }
            catch (Exception) { }
            return null;
        }

        public static void Set(string key, string value)
        {
            try
            {
                List<string> lines = File.Exists(FilePath) ? File.ReadAllLines(FilePath).Where(l => !l.StartsWith(key + "=")).ToList() : new List<string>();
                lines.Add(key + "=" + value);
                File.WriteAllLines(FilePath, lines.ToArray());
            }
            catch (Exception) { }
        }
    }

    internal static class Net
    {
        static Net()
        {
            ServicePointManager.SecurityProtocol |= (SecurityProtocolType)3072; // TLS 1.2
        }

        public static string Resolve(string feed, string path)
        {
            return new Uri(new Uri(feed), path).ToString();
        }

        private static HttpWebRequest Req(string url, int timeout)
        {
            HttpWebRequest r = (HttpWebRequest)WebRequest.Create(url);
            r.Timeout = timeout;
            r.ReadWriteTimeout = Math.Max(timeout, 30000);
            r.UserAgent = "DarkGlassUpdater/1";
            r.Headers[HttpRequestHeader.CacheControl] = "no-cache";
            return r;
        }

        public static string GetText(string url, int timeout)
        {
            using (WebResponse resp = Req(url, timeout).GetResponse())
            using (StreamReader sr = new StreamReader(resp.GetResponseStream(), Encoding.UTF8))
                return sr.ReadToEnd();
        }

        /// <summary>
        /// Downloads to dest + ".part" (resuming a partial file with a Range request), then checks size and SHA-256.
        /// A cancelled or broken download keeps the .part so the next try continues; a wrong hash deletes it.
        /// progress(done, size) counts the whole file, also the bytes that were already there.
        /// </summary>
        public static void Download(string url, string dest, long size, string sha256, Action<long, long> progress, Func<bool> cancelled)
        {
            string tmp = dest + ".part";
            Exception last = null;
            for (int attempt = 0; attempt < 3; attempt++)
            {
                try
                {
                    Fetch(url, tmp, size, progress, cancelled);
                    last = null;
                    break;
                }
                catch (OperationCanceledException) { throw; }
                catch (InvalidDataException) { throw; }
                catch (Exception ex)
                {
                    last = ex;
                    Program.Log("download attempt " + (attempt + 1) + " failed: " + ex.Message);
                    Thread.Sleep(1500 * (attempt + 1));
                }
            }
            if (last != null) throw last;
            string got = HashFile(tmp);
            long len = new FileInfo(tmp).Length;
            if ((size > 0 && len != size) || got != sha256.ToLowerInvariant())
            {
                try { File.Delete(tmp); } catch (Exception) { }
                throw new InvalidDataException("the download's SHA-256 does not match (" + got.Substring(0, 12) + "...)");
            }
            if (File.Exists(dest)) File.Delete(dest);
            File.Move(tmp, dest);
        }

        private static void Fetch(string url, string tmp, long size, Action<long, long> progress, Func<bool> cancelled)
        {
            long have = File.Exists(tmp) ? new FileInfo(tmp).Length : 0;
            if (size > 0 && have > size) { File.Delete(tmp); have = 0; }
            if (size > 0 && have == size) return; // complete, only the hash is left
            HttpWebRequest req = Req(url, 15000);
            if (have > 0) req.AddRange(have);
            HttpWebResponse resp;
            try { resp = (HttpWebResponse)req.GetResponse(); }
            catch (WebException ex)
            {
                HttpWebResponse r = ex.Response as HttpWebResponse;
                if (r != null && r.StatusCode == (HttpStatusCode)416) { File.Delete(tmp); throw new IOException("the server did not accept the resume, starting over"); }
                throw;
            }
            using (resp)
            {
                bool append = have > 0 && resp.StatusCode == HttpStatusCode.PartialContent;
                if (!append) have = 0;
                long total = size > 0 ? size : have + resp.ContentLength;
                using (Stream src = resp.GetResponseStream())
                using (FileStream fs = new FileStream(tmp, append ? FileMode.Append : FileMode.Create, FileAccess.Write))
                {
                    byte[] buf = new byte[1 << 16];
                    long done = have;
                    int n;
                    while ((n = src.Read(buf, 0, buf.Length)) > 0)
                    {
                        if (cancelled()) throw new OperationCanceledException();
                        fs.Write(buf, 0, n);
                        done += n;
                        progress(done, total);
                    }
                    if (size > 0 && done != size) throw new IOException("the download stopped at " + done + " of " + size + " bytes");
                }
            }
        }

        public static string HashFile(string path)
        {
            using (SHA256 sha = SHA256.Create())
            using (FileStream fs = File.OpenRead(path))
                return BitConverter.ToString(sha.ComputeHash(fs)).Replace("-", "").ToLowerInvariant();
        }
    }

    internal static class Markdown
    {
        public static string ToText(string md)
        {
            StringBuilder sb = new StringBuilder();
            foreach (string raw in md.Replace("\r", "").Split('\n'))
            {
                string l = raw.TrimEnd();
                if (l.StartsWith("#")) l = l.TrimStart('#').Trim().ToUpperInvariant();
                else if (Regex.IsMatch(l, @"^\s*[-*] ")) l = Regex.Replace(l, @"^(\s*)[-*] ", "$1• ");
                l = Regex.Replace(l, @"\*\*(.+?)\*\*", "$1");
                l = Regex.Replace(l, @"`(.+?)`", "$1");
                l = Regex.Replace(l, @"\[(.+?)\]\((.+?)\)", "$1");
                sb.Append(l).Append("\r\n");
            }
            return Regex.Replace(sb.ToString().Trim(), @"(\r\n){3,}", "\r\n\r\n");
        }
    }

    // ------------------------------------------------------------------ the window

    internal sealed class UpdateForm : Form
    {
        private static readonly Color Ink = Color.FromArgb(10, 12, 20), Card = Color.FromArgb(20, 23, 34),
            Line = Color.FromArgb(52, 58, 78), Cyan = Color.FromArgb(143, 233, 242), Text_ = Color.FromArgb(238, 242, 250),
            Muted = Color.FromArgb(160, 170, 190), Ok = Color.FromArgb(132, 238, 178), Bad = Color.FromArgb(255, 130, 145);

        private readonly Offer offer;
        private readonly Label status;
        private readonly TextBox notes;
        private readonly Button btnUpdate, btnSkip, btnLater;
        private readonly ProgressBar bar;
        private volatile bool cancel = false;
        private bool busy;
        public bool Updated;

        public UpdateForm(Offer o)
        {
            offer = o;
            Text = "Dark Glass update";
            FormBorderStyle = FormBorderStyle.FixedSingle;
            MaximizeBox = false;
            StartPosition = FormStartPosition.CenterScreen;
            ClientSize = new Size(560, 430);
            BackColor = Ink;
            Font = new Font("Segoe UI", 9.25f);
            try { Icon = Icon.ExtractAssociatedIcon(Path.Combine(Program.LauncherDir, "monmmo-launcher-darkglass.exe")); } catch (Exception) { }

            Controls.Add(new Label { Text = "DARK GLASS PATCH", ForeColor = Cyan, Font = new Font("Segoe UI Semibold", 8.25f), Location = new Point(28, 22), AutoSize = true, BackColor = Color.Transparent });
            Controls.Add(new Label { Text = "v" + o.Version + " is ready", ForeColor = Text_, Font = new Font("Segoe UI Semibold", 19f), Location = new Point(24, 40), AutoSize = true, BackColor = Color.Transparent });
            Controls.Add(new Label { Text = o.Wiped ? "A game update removed Dark Glass (you had v" + o.Installed + "). Press Update to put it back." : "You have " + (o.Installed == "unknown" ? "an older version" : "v" + o.Installed) + ". Updating takes about a minute and keeps a backup.", ForeColor = Muted, Location = new Point(28, 80), Size = new Size(510, 20), BackColor = Color.Transparent });

            notes = new TextBox { Multiline = true, ReadOnly = true, ScrollBars = ScrollBars.Vertical, BorderStyle = BorderStyle.None, BackColor = Card, ForeColor = Text_,
                                  Location = new Point(40, 122), Size = new Size(480, 196), Text = o.Notes.Length > 0 ? o.Notes : "See darkglass.nl for what changed.", TabStop = false };
            Controls.Add(notes);

            bar = new ProgressBar { Location = new Point(28, 336), Size = new Size(504, 8), Visible = false, Maximum = 1000 };
            Controls.Add(bar);
            status = new Label { ForeColor = Muted, Location = new Point(28, 350), Size = new Size(504, 20), BackColor = Color.Transparent };
            Controls.Add(status);

            btnUpdate = Btn("Update", 412, true);
            btnLater = Btn("Later", 296, false);
            btnSkip = Btn("Skip this version", 140, false);
            btnSkip.Width = 148;
            btnUpdate.Click += (s, e) => StartUpdate();
            btnLater.Click += (s, e) => Close();
            btnSkip.Click += (s, e) => { Settings.Set("skip", offer.Version); Program.Log("skip " + offer.Version); Close(); };
            AcceptButton = btnUpdate;
            FormClosing += (s, e) => { if (busy) { e.Cancel = true; } };
        }

        private Button Btn(string text, int x, bool primary)
        {
            Button b = new Button { Text = text, Location = new Point(x, 380), Size = new Size(120, 34), FlatStyle = FlatStyle.Flat,
                                    BackColor = primary ? Color.FromArgb(34, 74, 84) : Card, ForeColor = primary ? Cyan : Text_,
                                    Font = new Font("Segoe UI Semibold", 9.5f), Cursor = Cursors.Hand };
            b.FlatAppearance.BorderColor = primary ? Color.FromArgb(79, 214, 230) : Line;
            Controls.Add(b);
            return b;
        }

        protected override void OnPaint(PaintEventArgs e)
        {
            base.OnPaint(e);
            Graphics g = e.Graphics;
            g.SmoothingMode = SmoothingMode.AntiAlias;
            Rectangle r = new Rectangle(28, 110, 504, 220);
            using (GraphicsPath p = Round(r, 10))
            using (SolidBrush b = new SolidBrush(Card))
            using (Pen pen = new Pen(Line))
            {
                g.FillPath(b, p);
                g.DrawPath(pen, p);
            }
        }

        private static GraphicsPath Round(Rectangle r, int rad)
        {
            GraphicsPath p = new GraphicsPath();
            int d = rad * 2;
            p.AddArc(r.X, r.Y, d, d, 180, 90);
            p.AddArc(r.Right - d, r.Y, d, d, 270, 90);
            p.AddArc(r.Right - d, r.Bottom - d, d, d, 0, 90);
            p.AddArc(r.X, r.Bottom - d, d, d, 90, 90);
            p.CloseFigure();
            return p;
        }

        private void Say(string s, Color c)
        {
            if (InvokeRequired) { BeginInvoke(new Action(() => Say(s, c))); return; }
            status.Text = s;
            status.ForeColor = c;
        }

        public void AutoUpdate()
        {
            StartUpdate();
        }

        private void StartUpdate()
        {
            if (Game.Running())
            {
                Say("Close MonMMO first, then press Update again.", Bad);
                return;
            }
            busy = true;
            btnUpdate.Enabled = btnSkip.Enabled = btnLater.Enabled = false;
            bar.Visible = true;
            Thread t = new Thread(Work) { IsBackground = true };
            t.Start();
        }

        private void Work()
        {
            bool ok = false;
            try
            {
                Installer.Run(offer, (text, pct) =>
                {
                    BeginInvoke(new Action(() =>
                    {
                        if (pct >= 0) bar.Value = Math.Min(1000, pct * 10);
                        status.Text = text;
                        status.ForeColor = Muted;
                    }));
                }, () => cancel, false);
                ok = true;
                Updated = true;
                Say("Updated to v" + offer.Version + ". Opening the launcher...", Ok);
                Thread.Sleep(900);
            }
            catch (Exception ex)
            {
                Program.Log("update failed: " + ex);
                Say("Update failed: " + ex.Message, Bad);
            }
            BeginInvoke(new Action(() =>
            {
                busy = false;
                bar.Visible = false;
                if (ok) { Close(); return; }
                btnUpdate.Enabled = btnSkip.Enabled = btnLater.Enabled = true;
                btnUpdate.Text = "Try again";
                btnLater.Text = "Open launcher";
            }));
        }

    }
}
