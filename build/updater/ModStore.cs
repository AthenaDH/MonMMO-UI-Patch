// The mods the launcher's Mods page lists and switches.
//
// Source of truth: <feed>/mods/mods.json (schema 1). A copy is cached beside the patcher copy so the list works offline.
// "Turn on" downloads <feed>/mods/<file> (the converted package: *-manifest.json + *.zip parts) into
//   %LOCALAPPDATA%\MonMMO Launcher\darkglass\mods-cache\<id>\   (resume + SHA-256; only again when version/sha change)
// and runs the patcher's own installer on that folder:  MonMMO-Patcher.exe --mod-install "<folder>" --dir "<game app>".
// "Turn off" runs --mod-uninstall (it only needs the backup folder name, so no download is needed).
// Converted packages on this PC (Desktop\...\Mods\Converted, the folder picked in the updater ini) stay a fallback.
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.IO.Compression;
using System.Linq;
using System.Text;
using System.Text.RegularExpressions;
using System.Threading;
using System.Web.Script.Serialization;

namespace DarkGlassUpdater
{
    internal sealed class ModEntry
    {
        public string Id, Name, Summary, Version, Url, Sha256, BackupDir, LocalDir;
        public long Size;
        public bool Server;
    }

    internal static class ModStore
    {
        private static readonly object Gate = new object();
        private static string jobId, jobState, jobError, jobNote;
        private static bool jobBusy, jobOk;
        private static int jobProgress;
        private static readonly List<string> jobLog = new List<string>();

        private static List<ModEntry> listCache;
        private static DateTime listCacheAt;
        private static bool listOffline;

        private static string CacheRoot { get { return Path.Combine(Installer.DgDir, "mods-cache"); } }
        private static string ManifestCache { get { return Path.Combine(CacheRoot, "mods.json"); } }

        public static bool Busy() { lock (Gate) return jobBusy; }

        public static Dictionary<string, object> Job()
        {
            lock (Gate)
            {
                List<string> log = jobLog.Skip(Math.Max(0, jobLog.Count - 5)).ToList();
                if (jobBusy && jobNote != null) log.Add(jobNote);
                return new Dictionary<string, object>
                {
                    { "busy", jobBusy }, { "id", jobId }, { "state", jobState }, { "ok", jobOk }, { "error", jobError },
                    { "progress", jobProgress }, { "log", log }
                };
            }
        }

        // ------------------------------------------------------------ the list

        private static string Str(Dictionary<string, object> d, string k)
        {
            object v;
            return d.TryGetValue(k, out v) && v != null ? Convert.ToString(v) : null;
        }

        private static List<ModEntry> ServerEntries(out bool offline)
        {
            offline = false;
            JavaScriptSerializer js = new JavaScriptSerializer { MaxJsonLength = int.MaxValue };
            string json = null;
            try
            {
                json = Net.GetText(Program.Feed + "mods/mods.json", 4000);
                Directory.CreateDirectory(CacheRoot);
                File.WriteAllText(ManifestCache, json, new UTF8Encoding(false));
            }
            catch (Exception ex)
            {
                Program.Log("mods.json: " + ex.Message);
                offline = true;
                try { if (File.Exists(ManifestCache)) json = File.ReadAllText(ManifestCache, Encoding.UTF8); } catch (Exception) { }
            }
            List<ModEntry> res = new List<ModEntry>();
            if (json == null) return res;
            try
            {
                object root = js.DeserializeObject(json);
                object[] arr = root as object[];
                Dictionary<string, object> rd = root as Dictionary<string, object>;
                if (arr == null && rd != null && rd.ContainsKey("mods")) arr = rd["mods"] as object[];
                if (arr == null) return res;
                string manifestUrl = Program.Feed + "mods/mods.json";
                foreach (object o in arr)
                {
                    Dictionary<string, object> d = o as Dictionary<string, object>;
                    if (d == null) continue;
                    string id = Str(d, "id"), file = Str(d, "file"), sha = Str(d, "sha256");
                    if (id == null || !Regex.IsMatch(id, "^[a-z0-9][a-z0-9._-]{0,63}$") || file == null || sha == null || sha.Length != 64) { Program.Log("mods.json: skipped an entry"); continue; }
                    if (file.Contains("..") || file.Contains("\\") || file.StartsWith("/")) { Program.Log("mods.json: bad file name for " + id); continue; }
                    ModEntry e = new ModEntry
                    {
                        Id = id, Name = Str(d, "name") ?? id, Summary = Str(d, "summary") ?? "", Version = Str(d, "version") ?? "1",
                        Sha256 = sha.ToLowerInvariant(), BackupDir = Str(d, "backupDir"), Server = true,
                        Size = d.ContainsKey("size") ? Convert.ToInt64(d["size"]) : 0, Url = Net.Resolve(manifestUrl, file)
                    };
                    res.Add(e);
                }
            }
            catch (Exception ex) { Program.Log("mods.json is not valid: " + ex.Message); }
            return res;
        }

        private static IEnumerable<string> LocalRoots()
        {
            string chosen = Settings.Get("modsDir");
            if (!string.IsNullOrEmpty(chosen)) yield return chosen;
            if (!string.IsNullOrEmpty(Program.ExtraModsDir)) yield return Program.ExtraModsDir;
            string desktop = Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory);
            yield return Path.Combine(desktop, "MonMMO 0.2.222 UI Source", "Mods", "Converted");
            yield return Path.Combine(desktop, "MonMMO 0.2.222 UI Source", "MODS", "converted");
        }

        private static List<ModEntry> LocalEntries()
        {
            List<ModEntry> res = new List<ModEntry>();
            JavaScriptSerializer js = new JavaScriptSerializer { MaxJsonLength = int.MaxValue };
            HashSet<string> seen = new HashSet<string>(StringComparer.OrdinalIgnoreCase);
            foreach (string root in LocalRoots())
            {
                if (!Directory.Exists(root)) continue;
                List<string> dirs = new List<string> { root };
                try { foreach (string d1 in Directory.GetDirectories(root)) { dirs.Add(d1); dirs.AddRange(Directory.GetDirectories(d1)); } }
                catch (Exception) { }
                foreach (string d in dirs)
                {
                    string[] manifests;
                    try { manifests = Directory.GetFiles(d, "*-manifest.json"); } catch (Exception) { continue; }
                    foreach (string mf in manifests)
                    {
                        if (!seen.Add(Path.GetFullPath(mf))) continue;
                        try
                        {
                            if (Directory.GetFiles(d, "*.zip").Length == 0) continue;
                            Dictionary<string, object> m = (Dictionary<string, object>)js.DeserializeObject(File.ReadAllText(mf, Encoding.UTF8));
                            string bd = Str(m, "backupDir");
                            if (string.IsNullOrEmpty(bd) || bd.Contains("..") || Path.IsPathRooted(bd)) continue;
                            string id = d == root ? Path.GetFileName(mf).Replace("-manifest.json", "") : Path.GetFileName(d);
                            string name = Str(m, "mod") ?? id;
                            if (name.EndsWith(".mod", StringComparison.OrdinalIgnoreCase)) name = name.Substring(0, name.Length - 4);
                            int files = m.ContainsKey("files") && m["files"] is object[] ? ((object[])m["files"]).Length : 0;
                            res.Add(new ModEntry { Id = id.ToLowerInvariant(), Name = name, BackupDir = bd, LocalDir = d, Version = "local",
                                Summary = files + " files, from this PC (" + Path.GetFileName(d.TrimEnd('\\')) + ")." });
                        }
                        catch (Exception ex) { Program.Log("skipped local mod " + mf + ": " + ex.Message); }
                    }
                }
            }
            return res;
        }

        /// <summary>Server list (cached offline) first, then local packages that the server does not cover.</summary>
        private static List<ModEntry> Entries(bool refresh)
        {
            lock (Gate)
            {
                if (!refresh && listCache != null && (DateTime.UtcNow - listCacheAt).TotalSeconds < 60) return listCache;
            }
            bool offline;
            List<ModEntry> all = ServerEntries(out offline);
            foreach (ModEntry l in LocalEntries())
            {
                ModEntry same = all.FirstOrDefault(e => (e.BackupDir != null && string.Equals(e.BackupDir, l.BackupDir, StringComparison.OrdinalIgnoreCase)) || e.Id == l.Id);
                if (same == null) all.Add(l);
                else if (same.BackupDir == null) same.BackupDir = l.BackupDir;
            }
            lock (Gate) { listCache = all; listCacheAt = DateTime.UtcNow; listOffline = offline; }
            return all;
        }

        private static bool IsInstalled(string appDir, string backupDir)
        {
            if (backupDir == null) return false;
            string root = Path.GetDirectoryName(appDir.TrimEnd('\\', '/'));
            if (Directory.Exists(Path.Combine(root, backupDir))) return true;
            return backupDir.IndexOf("hd-items", StringComparison.OrdinalIgnoreCase) >= 0
                && Directory.Exists(Path.Combine(root, "baked", "ui", "icons", "item.before-hd"));
        }

        private static bool IsCached(ModEntry e)
        {
            try
            {
                string pkg = Path.Combine(CacheRoot, e.Id);
                return File.Exists(Path.Combine(pkg, ".pkg")) && File.ReadAllText(Path.Combine(pkg, ".pkg")) == e.Version + "|" + e.Sha256;
            }
            catch (Exception) { return false; }
        }

        public static Dictionary<string, object> List(bool refresh, Dictionary<string, object> job)
        {
            Dictionary<string, object> res = new Dictionary<string, object> { { "ok", false }, { "job", job } };
            string app = Game.FindAppDir();
            if (app == null) { res["error"] = "MonMMO was not found on this PC."; return res; }
            try
            {
                List<ModEntry> entries = Entries(refresh);
                List<object> list = new List<object>();
                foreach (ModEntry e in entries)
                {
                    list.Add(new Dictionary<string, object>
                    {
                        { "id", e.Id }, { "name", e.Name }, { "summary", e.Summary }, { "version", e.Version },
                        { "installed", IsInstalled(app, e.BackupDir) }, { "size", e.Size },
                        { "source", e.Server ? "server" : "local" }, { "cached", !e.Server || IsCached(e) }
                    });
                }
                res["mods"] = list;
                bool offline;
                lock (Gate) offline = listOffline;
                res["offline"] = offline;
                res["ok"] = true;
                if (list.Count == 0) res["note"] = offline ? "No mods yet. darkglass.nl could not be reached." : "No mods are published yet.";
            }
            catch (Exception ex) { res["error"] = ex.Message; }
            return res;
        }

        // ------------------------------------------------------------ switching

        public static string Start(string id, string state)
        {
            if (string.IsNullOrEmpty(id) || (state != "on" && state != "off")) return "bad request";
            ModEntry e = Entries(false).FirstOrDefault(m => m.Id == id);
            if (e == null) e = Entries(true).FirstOrDefault(m => m.Id == id);
            if (e == null) return "Unknown mod.";
            if (Game.Running()) return "Close MonMMO first, then switch mods.";
            string app = Game.FindAppDir();
            if (app == null) return "MonMMO was not found on this PC.";
            lock (Gate)
            {
                if (jobBusy) return "Another mod is still being switched.";
                jobBusy = true; jobId = id; jobState = state; jobOk = false; jobError = null; jobProgress = 0; jobNote = null; jobLog.Clear();
            }
            new Thread(() =>
            {
                try
                {
                    Action<string, int> say = (t, p) => { lock (Gate) { jobNote = t; if (p >= 0) jobProgress = p; } };
                    string dir = state == "on" ? PrepareInstall(e, say) : PackageForRemove(e);
                    string patcher = Installer.EnsurePatcher(say);
                    say(state == "on" ? "Installing " + e.Name + "..." : "Turning " + e.Name + " off...", 70);
                    RunPatcher(patcher, state == "on" ? "--mod-install" : "--mod-uninstall", dir, app);
                    lock (Gate) { jobOk = true; jobProgress = 100; jobNote = null; listCache = null; }
                    Program.Log("mod " + id + " " + state);
                }
                catch (Exception ex)
                {
                    lock (Gate) { jobError = ex.Message; jobNote = null; }
                    Program.Log("mod " + id + " " + state + " failed: " + ex.Message);
                }
                finally { lock (Gate) jobBusy = false; }
            }) { IsBackground = true }.Start();
            return null;
        }

        private static string PrepareInstall(ModEntry e, Action<string, int> say)
        {
            if (!e.Server) return e.LocalDir;
            string pkg = Path.Combine(CacheRoot, e.Id);
            string marker = Path.Combine(pkg, ".pkg");
            string want = e.Version + "|" + e.Sha256;
            if (File.Exists(marker) && File.ReadAllText(marker) == want && Directory.GetFiles(pkg, "*-manifest.json").Length > 0)
            {
                say(e.Name + " is already downloaded.", 60);
                return pkg;
            }
            try
            {
                Directory.CreateDirectory(CacheRoot);
                string zip = Path.Combine(CacheRoot, e.Id + "-" + e.Version + ".zip");
                say("Downloading " + e.Name + "...", 0);
                Net.Download(e.Url, zip, e.Size, e.Sha256, (done, size) =>
                    say("Downloading " + e.Name + "...  " + (done >> 20) + " / " + (size >> 20) + " MB", size > 0 ? (int)(done * 60 / size) : 0), () => false);
                say("Unpacking " + e.Name + "...", 62);
                string tmp = pkg + ".tmp";
                if (Directory.Exists(tmp)) Directory.Delete(tmp, true);
                Directory.CreateDirectory(tmp);
                Extract(zip, tmp);
                if (Directory.GetFiles(tmp, "*-manifest.json").Length == 0) throw new InvalidDataException("the package has no *-manifest.json");
                File.WriteAllText(Path.Combine(tmp, ".pkg"), want);
                if (Directory.Exists(pkg)) Directory.Delete(pkg, true);
                Directory.Move(tmp, pkg);
                try { File.Delete(zip); } catch (Exception) { }
                foreach (string old in Directory.GetFiles(CacheRoot, e.Id + "-*.zip")) { try { File.Delete(old); } catch (Exception) { } }
                return pkg;
            }
            catch (Exception ex)
            {
                ModEntry local = LocalEntries().FirstOrDefault(l => e.BackupDir != null && string.Equals(l.BackupDir, e.BackupDir, StringComparison.OrdinalIgnoreCase));
                if (local == null) throw new InvalidOperationException("Could not get " + e.Name + ": " + ex.Message);
                Program.Log("download failed (" + ex.Message + "), using the copy on this PC");
                say("Using the copy on this PC.", 60);
                return local.LocalDir;
            }
        }

        private static string PackageForRemove(ModEntry e)
        {
            string pkg = Path.Combine(CacheRoot, e.Id);
            if (e.LocalDir != null) return e.LocalDir;
            if (Directory.Exists(pkg) && Directory.GetFiles(pkg, "*-manifest.json").Length > 0) return pkg;
            ModEntry local = LocalEntries().FirstOrDefault(l => e.BackupDir != null && string.Equals(l.BackupDir, e.BackupDir, StringComparison.OrdinalIgnoreCase));
            if (local != null) return local.LocalDir;
            // The patcher only needs the backup folder name to put the original files back: a stub package will do.
            if (string.IsNullOrEmpty(e.BackupDir) || e.BackupDir.Contains("..") || Path.IsPathRooted(e.BackupDir))
                throw new InvalidOperationException("mods.json has no backupDir for " + e.Id + ", cannot turn it off.");
            string stub = Path.Combine(CacheRoot, "_stub-" + e.Id);
            if (Directory.Exists(stub)) Directory.Delete(stub, true);
            Directory.CreateDirectory(stub);
            Dictionary<string, object> m = new Dictionary<string, object> { { "mod", e.Name }, { "backupDir", e.BackupDir }, { "files", new object[0] } };
            File.WriteAllText(Path.Combine(stub, e.Id + "-manifest.json"), new JavaScriptSerializer().Serialize(m), new UTF8Encoding(false));
            File.WriteAllBytes(Path.Combine(stub, "stub.zip"), new byte[0]);
            return stub;
        }

        private static void Extract(string zip, string dest)
        {
            string root = Path.GetFullPath(dest).TrimEnd('\\') + "\\";
            using (ZipArchive za = ZipFile.OpenRead(zip))
            {
                foreach (ZipArchiveEntry en in za.Entries)
                {
                    if (en.FullName.EndsWith("/")) continue;
                    string target = Path.GetFullPath(Path.Combine(dest, en.FullName.Replace('/', '\\')));
                    if (!target.StartsWith(root, StringComparison.OrdinalIgnoreCase)) throw new InvalidDataException("bad file name in the mod package");
                    Directory.CreateDirectory(Path.GetDirectoryName(target));
                    en.ExtractToFile(target, true);
                }
            }
        }

        private static void RunPatcher(string patcher, string flag, string dir, string app)
        {
            string args = flag + " \"" + dir + "\" --dir \"" + app + "\"";
            Program.Log("run patcher " + args);
            ProcessStartInfo si = new ProcessStartInfo(patcher, args) { UseShellExecute = false, CreateNoWindow = true, RedirectStandardOutput = true, RedirectStandardError = true, StandardOutputEncoding = Encoding.UTF8 };
            using (Process p = Process.Start(si))
            {
                StringBuilder err = new StringBuilder();
                p.ErrorDataReceived += (s, ev) => { if (ev.Data != null) lock (err) err.AppendLine(ev.Data); };
                p.BeginErrorReadLine();
                string l;
                while ((l = p.StandardOutput.ReadLine()) != null)
                    lock (Gate) { jobLog.Add(l); jobNote = l; }
                if (!p.WaitForExit(15 * 60 * 1000)) { try { p.Kill(); } catch (Exception) { } throw new TimeoutException("the patcher did not finish"); }
                if (p.ExitCode != 0)
                {
                    string msg = err.ToString().Trim();
                    throw new InvalidOperationException(msg.Length > 0 ? msg : "the patcher stopped with code " + p.ExitCode);
                }
            }
        }
    }
}
