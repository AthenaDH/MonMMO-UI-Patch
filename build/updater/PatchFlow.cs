// The patch update itself (shared by the update window and the launcher's "Check for patch update" button)
// and what the launcher asks about it: /patch/check, /patch/update, /patch/news.
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.Linq;
using System.Text;
using System.Threading;
using System.Web.Script.Serialization;

namespace DarkGlassUpdater
{
    /// <summary>Download, verify, back up, install: one place for both the window and the launcher button.</summary>
    internal static class Installer
    {
        public static string DgDir { get { return Path.Combine(Program.LauncherDir, "darkglass"); } }
        public static string PatcherPath { get { return Path.Combine(DgDir, "MonMMO-Patcher.exe"); } }
        private static string PatcherVersionFile { get { return Path.Combine(DgDir, "patcher.version"); } }
        public static string UpdaterPath { get { return Path.Combine(Program.LauncherDir, "DarkGlass-Updater.exe"); } }

        /// <summary>say(text, percent 0-100, or -1 to keep the bar).</summary>
        public static void Run(Offer offer, Action<string, int> say, Func<bool> cancelled, bool fromLauncher)
        {
            string dir = Path.Combine(Path.GetTempPath(), "DarkGlassUpdate", offer.Version);
            Directory.CreateDirectory(dir);
            string exe = Path.Combine(dir, "MonMMO-Patcher.exe");
            Program.Log("download " + offer.PatcherUrl);
            say("Downloading v" + offer.Version + "...", 0);
            Net.Download(offer.PatcherUrl, exe, offer.Size, offer.Sha256, (done, size) =>
            {
                int pct = size > 0 ? (int)(done * 80 / size) : 0;
                say("Downloading v" + offer.Version + "...  " + (done >> 20) + " / " + (size >> 20) + " MB", pct);
            }, cancelled);
            Program.Log("download verified sha256 " + offer.Sha256);

            say("Download verified. Backing up your current patch...", 82);
            string backup = Backup(offer);
            Program.Log("backup " + backup);

            if (Game.Running()) throw new InvalidOperationException("MonMMO was started during the update. Close it and press Update again.");
            say("Installing the patch...", 86);
            RunPatcher(exe, "--install --dir \"" + offer.AppDir + "\"" + LauncherDirArg());
            KeepPatcherCopy(exe, offer.Version);

            if (!Game.SkipLauncher && File.Exists(Path.Combine(Program.LauncherDir, "monmmo-launcher-darkglass.exe")))
            {
                say(fromLauncher ? "Updating the launcher. It closes and opens again by itself..." : "Updating the Dark Glass launcher...", 94);
                // The patcher replaces DarkGlass-Updater.exe too. A running exe cannot be overwritten but it can be
                // renamed, so move this process's file aside first (the patcher then finds the name free).
                string moved = MoveSelfAside();
                try { RunPatcher(exe, "--launcher-install" + LauncherDirArg()); }
                finally
                {
                    if (moved != null && !File.Exists(UpdaterPath))
                    {
                        try { File.Move(moved, UpdaterPath); Program.Log("the patcher did not install a new updater, kept the old one"); }
                        catch (Exception ex) { Program.Log("could not put the updater back: " + ex.Message); }
                    }
                }
            }

            string now = Game.InstalledPatch(offer.AppDir);
            if (now == null || Offer.Cmp(now, offer.Version) < 0)
                File.WriteAllText(Path.Combine(offer.AppDir, "MonMMO-DarkGlass.version"), offer.Version + Environment.NewLine);
            try { File.WriteAllText(Path.Combine(Program.LauncherDir, "version.txt"), offer.Version); } catch (Exception) { }
            Program.Log("updated to " + offer.Version);
            try { Directory.Delete(dir, true); } catch (Exception) { }
            say("Updated to v" + offer.Version + ".", 100);
        }

        /// <summary>With --data (tests) the patcher must stay out of the real launcher folder too.</summary>
        private static string LauncherDirArg()
        {
            return Program.TestData ? " --launcher-dir \"" + Program.LauncherDir.TrimEnd('\\') + "\"" : "";
        }

        private static string MoveSelfAside()
        {
            try
            {
                string me = Process.GetCurrentProcess().MainModule.FileName;
                if (!string.Equals(Path.GetFullPath(me), Path.GetFullPath(UpdaterPath), StringComparison.OrdinalIgnoreCase)) return null;
                string moved = UpdaterPath + ".old" + DateTime.Now.Ticks;
                File.Move(me, moved);
                return moved;
            }
            catch (Exception ex) { Program.Log("could not move the updater aside: " + ex.Message); return null; }
        }

        /// <summary>
        /// Keeps the verified patcher as darkglass\MonMMO-Patcher.exe: the mod switcher runs it. The previous copy is
        /// renamed to .bak (one generation).
        /// </summary>
        private static void KeepPatcherCopy(string exe, string version)
        {
            try
            {
                Directory.CreateDirectory(DgDir);
                if (File.Exists(PatcherPath))
                {
                    string bak = PatcherPath + ".bak";
                    if (File.Exists(bak)) File.Delete(bak);
                    File.Move(PatcherPath, bak);
                }
                File.Copy(exe, PatcherPath, true);
                File.WriteAllText(PatcherVersionFile, version);
                Program.Log("kept the patcher copy v" + version);
            }
            catch (Exception ex) { Program.Log("could not keep the patcher copy: " + ex.Message); }
        }

        public static string PatcherCopyVersion()
        {
            try { return File.Exists(PatcherVersionFile) ? File.ReadAllText(PatcherVersionFile).Trim() : null; }
            catch (Exception) { return null; }
        }

        /// <summary>
        /// The patcher copy the mod switcher runs. Missing, or older than the installed patch: fetch the published
        /// one (size and SHA-256 checked, resumable). Offline with a copy at hand: use that.
        /// </summary>
        public static string EnsurePatcher(Action<string, int> say)
        {
            string have = PatcherCopyVersion();
            string want = null;
            string app = Game.FindAppDir();
            if (app != null) want = Game.InstalledPatch(app);
            bool exists = File.Exists(PatcherPath);
            if (exists && (want == null || (have != null && Offer.Cmp(have, want) >= 0))) return PatcherPath;
            try
            {
                Offer o = Offer.FindPatcher(Program.Feed);
                say("Getting the patcher the mod switcher uses (v" + o.Version + ")...", 0);
                Directory.CreateDirectory(DgDir);
                string tmp = Path.Combine(DgDir, "MonMMO-Patcher.exe.new");
                Net.Download(o.PatcherUrl, tmp, o.Size, o.Sha256, (done, size) =>
                    say("Getting the patcher...  " + (done >> 20) + " / " + (size >> 20) + " MB", size > 0 ? (int)(done * 60 / size) : 0), () => false);
                if (exists)
                {
                    string bak = PatcherPath + ".bak";
                    if (File.Exists(bak)) File.Delete(bak);
                    File.Move(PatcherPath, bak);
                }
                File.Move(tmp, PatcherPath);
                File.WriteAllText(PatcherVersionFile, o.Version);
                return PatcherPath;
            }
            catch (Exception ex)
            {
                Program.Log("could not fetch the patcher: " + ex.Message);
                if (exists) return PatcherPath;
                throw new InvalidOperationException("The patcher for mods is missing and could not be downloaded (" + ex.Message + "). Run the Dark Glass patcher once.");
            }
        }

        /// <summary>Copies the Dark Glass jars, MonMMO.cfg and the version file to game\darkglass-backup\v{installed}-{time}.</summary>
        private static string Backup(Offer offer)
        {
            string root = Path.GetDirectoryName(offer.AppDir.TrimEnd('\\', '/'));
            string dest = Path.Combine(root, "darkglass-backup", "v" + offer.Installed + "-" + DateTime.Now.ToString("yyyyMMdd-HHmmss"));
            Directory.CreateDirectory(dest);
            foreach (string f in Directory.GetFiles(offer.AppDir))
            {
                string n = Path.GetFileName(f);
                if (n.StartsWith("MonMMO-DarkGlass", StringComparison.OrdinalIgnoreCase) || n.StartsWith("MonMMO.cfg", StringComparison.OrdinalIgnoreCase))
                    File.Copy(f, Path.Combine(dest, n), true);
            }
            return dest;
        }

        private static void RunPatcher(string exe, string args)
        {
            Program.Log("run " + Path.GetFileName(exe) + " " + args);
            using (Process p = Process.Start(new ProcessStartInfo(exe, args) { UseShellExecute = false, CreateNoWindow = true }))
            {
                if (!p.WaitForExit(15 * 60 * 1000)) throw new TimeoutException("the patcher did not finish");
                if (p.ExitCode != 0) throw new InvalidOperationException("the patcher stopped with code " + p.ExitCode + " (see the patcher's message)");
            }
        }
    }

    /// <summary>What the launcher's buttons ask for: is there a newer patch, install it, what did it change.</summary>
    internal static class PatchFlow
    {
        private static readonly object Gate = new object();
        private static bool busy, done;
        private static string phase, text, error, version;
        private static int progress;

        private static string NewsCache { get { return Path.Combine(Program.LauncherDir, "darkglass-news-cache.json"); } }

        public static Dictionary<string, object> State()
        {
            lock (Gate)
                return new Dictionary<string, object>
                {
                    { "busy", busy }, { "done", done }, { "phase", phase }, { "text", text }, { "error", error },
                    { "progress", progress }, { "version", version }
                };
        }

        public static string InstalledVersion()
        {
            string app = Game.FindAppDir();
            string v = app == null ? null : Game.InstalledPatch(app);
            if (v != null) return v;
            return Game.LauncherPatchVersion();
        }

        /// <summary>latest.json plus the release notes. Throws when darkglass.nl cannot be reached.</summary>
        private static Dictionary<string, object> Latest()
        {
            string feed = Program.Feed;
            JavaScriptSerializer js = new JavaScriptSerializer { MaxJsonLength = int.MaxValue };
            Dictionary<string, object> d = (Dictionary<string, object>)js.DeserializeObject(Net.GetText(feed + "latest.json", 4000));
            Dictionary<string, object> r = new Dictionary<string, object>();
            r["latest"] = d.ContainsKey("patch_version") ? Convert.ToString(d["patch_version"]) : null;
            if (r["latest"] == null) throw new InvalidDataException("latest.json has no patch_version");
            r["tag"] = d.ContainsKey("tag") ? Convert.ToString(d["tag"]) : null;
            r["published"] = d.ContainsKey("published") ? Convert.ToString(d["published"]) : null;
            r["latest_client"] = d.ContainsKey("client_version") ? Convert.ToString(d["client_version"]) : null;
            r["size"] = 0L;
            object files;
            if (d.TryGetValue("files", out files) && files is object[])
                foreach (object f in (object[])files)
                {
                    Dictionary<string, object> fd = f as Dictionary<string, object>;
                    if (fd != null && Convert.ToString(fd["name"]) == "MonMMO-Patcher.exe") r["size"] = Convert.ToInt64(fd["size"]);
                }
            string notes = d.ContainsKey("notes") && d["notes"] != null ? Convert.ToString(d["notes"]) : null;
            r["notes_url"] = notes == null ? null : Net.Resolve(feed, notes);
            r["notes"] = null;
            if (notes != null)
            {
                try { r["notes"] = Net.GetText((string)r["notes_url"], 4000); }
                catch (Exception ex) { Program.Log("notes: " + ex.Message); }
            }
            r["fetched"] = DateTime.UtcNow.ToString("yyyy-MM-ddTHH:mm:ssZ");
            try { File.WriteAllText(NewsCache, js.Serialize(r), new UTF8Encoding(false)); } catch (Exception) { }
            return r;
        }

        private static Dictionary<string, object> Cached()
        {
            try { return (Dictionary<string, object>)new JavaScriptSerializer { MaxJsonLength = int.MaxValue }.DeserializeObject(File.ReadAllText(NewsCache, Encoding.UTF8)); }
            catch (Exception) { return null; }
        }

        public static Dictionary<string, object> Check()
        {
            string installed = InstalledVersion();
            Dictionary<string, object> res = new Dictionary<string, object> { { "ok", false }, { "installed", installed } };
            Dictionary<string, object> l;
            try { l = Latest(); }
            catch (Exception ex)
            {
                Program.Log("check: " + ex.Message);
                res["offline"] = true;
                res["error"] = "Could not reach darkglass.nl.";
                return res;
            }
            string latest = (string)l["latest"];
            string appDir = Game.FindAppDir();
            string client = appDir == null ? null : Game.ClientVersion(appDir);
            string latestClient = (string)l["latest_client"];
            bool wiped = appDir != null && Game.PatchWiped(appDir);
            bool available = installed == null || Offer.Cmp(latest, installed) > (wiped ? -1 : 0);
            string reason = null;
            if (available && client != null && latestClient != null && client != latestClient)
            {
                available = false;
                reason = "client_mismatch";
            }
            res["ok"] = true;
            res["latest"] = latest;
            res["available"] = available;
            res["reason"] = reason;
            res["wiped"] = wiped;
            res["client"] = client;
            res["latest_client"] = latestClient;
            res["tag"] = l["tag"];
            res["published"] = l["published"];
            res["size"] = l["size"];
            res["notes_url"] = l["notes_url"];
            res["notes"] = l["notes"];
            return res;
        }

        public static Dictionary<string, object> News()
        {
            Dictionary<string, object> res = new Dictionary<string, object> { { "ok", false }, { "installed", InstalledVersion() } };
            Dictionary<string, object> l = null;
            bool cached = false;
            try { l = Latest(); }
            catch (Exception ex)
            {
                Program.Log("news: " + ex.Message);
                l = Cached();
                cached = l != null;
            }
            if (l == null) { res["error"] = "offline"; return res; }
            res["ok"] = true;
            res["cached"] = cached;
            res["latest"] = l["latest"];
            res["published"] = l["published"];
            res["notes_url"] = l["notes_url"];
            res["notes"] = l["notes"];
            res["fetched"] = l.ContainsKey("fetched") ? l["fetched"] : null;
            return res;
        }

        /// <summary>Starts the update on its own thread (progress comes through State()). Returns an error or null.</summary>
        public static string StartUpdate()
        {
            lock (Gate) { if (busy) return "An update is already running."; }
            if (Game.Running()) return "Close MonMMO first, then update.";
            Offer o;
            try { o = Offer.Find(Program.Feed, true); }
            catch (Exception ex) { return "Could not check for the update: " + ex.Message; }
            if (o == null) return "There is no newer patch for this PC (already on the latest, or built for another game version).";
            lock (Gate) { busy = true; done = false; error = null; phase = "update"; progress = 0; text = "Starting..."; version = o.Version; }
            new Thread(() =>
            {
                bool ok = false;
                try
                {
                    Installer.Run(o, (t, p) => { lock (Gate) { text = t; if (p >= 0) progress = p; } }, () => false, true);
                    lock (Gate) { done = true; phase = "done"; progress = 100; text = "Updated to v" + o.Version + "."; }
                    ok = true;
                }
                catch (Exception ex)
                {
                    Program.Log("update failed: " + ex);
                    lock (Gate) { error = ex.Message; phase = "error"; }
                }
                finally { lock (Gate) busy = false; }
                if (ok)
                {
                    Thread.Sleep(1500); // let the page read "done"
                    if (Program.HandOver()) { Program.Log("handed over to the new updater"); Environment.Exit(0); }
                }
            }) { IsBackground = true }.Start();
            return null;
        }
    }
}
