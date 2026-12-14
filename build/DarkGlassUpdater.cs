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
        public static readonly string LauncherDir = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "MonMMO Launcher");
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
            }
            Game.SkipLauncher = args.Contains("--no-launcher-update");
            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            try
            {
                Offer offer = Offer.Find(feed);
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
                }
            }
            catch (Exception ex)
            {
                Log("ERROR " + ex);
            }
            if (!noLaunch) StartLauncher();
            return 0;
        }

        public static void StartLauncher()
        {
            foreach (string name in new[] { "monmmo-launcher-darkglass.exe", "monmmo-launcher.exe" })
            {
                string exe = Path.Combine(LauncherDir, name);
                if (!File.Exists(exe)) continue;
                try { Process.Start(new ProcessStartInfo(exe) { WorkingDirectory = LauncherDir }); }
                catch (Exception ex) { Log("could not start " + exe + ": " + ex.Message); }
                return;
            }
        }
    }

    // ------------------------------------------------------------------ what is installed, what is offered

    internal sealed class Offer
    {
        public string Version, Installed, ClientVersion, Tag, AppDir, PatcherUrl, Sha256, NotesUrl, Feed;
        public long Size;
        public string Notes = "";

        private static string Get(Dictionary<string, object> d, string k)
        {
            object v;
            return d.TryGetValue(k, out v) && v != null ? Convert.ToString(v) : null;
        }

        public static Offer Find(string feed)
        {
            string appDir = Game.FindAppDir();
            if (appDir == null) { Program.Log("no game folder found"); return null; }
            string client = Game.ClientVersion(appDir);
            string installed = Game.InstalledPatch(appDir);
            if (installed == null && !File.Exists(Path.Combine(appDir, "MonMMO-DarkGlass-Patch.jar")))
            {
                Program.Log("the Dark Glass patch is not installed in " + appDir);
                return null;
            }

            string json = Net.GetText(feed + "latest.json", 4000);
            var d = (Dictionary<string, object>)new JavaScriptSerializer().DeserializeObject(json);
            Offer o = new Offer { Feed = feed, AppDir = appDir, Installed = installed ?? "unknown", Tag = Get(d, "tag"),
                                  Version = Get(d, "patch_version"), ClientVersion = Get(d, "client_version") };
            if (o.Version == null) throw new InvalidDataException("latest.json has no patch_version");
            Program.Log("installed " + o.Installed + " (client " + client + "), latest " + o.Version + " (client " + o.ClientVersion + ")");

            if (installed != null && Cmp(o.Version, installed) <= 0) return null;
            if (client != null && o.ClientVersion != null && client != o.ClientVersion)
            {
                Program.Log("latest is built for client " + o.ClientVersion + ", this game is " + client + ": not offered");
                return null;
            }
            if (Settings.Get("skip") == o.Version) { Program.Log("player skipped " + o.Version); return null; }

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
            roots.Add(Path.Combine(local, "MonMMO", "game", "MonMMO"));
            roots.Add(Path.Combine(local, "MonMMO", "game"));
            roots.Add(Path.Combine(local, "MonMMO"));
            roots.Add(Path.Combine(desktop, "MONMMO"));
            foreach (string r in roots)
                foreach (string c in new[] { r, Path.Combine(r, "app"), Path.Combine(r, "MonMMO", "app") })
                    if (File.Exists(Path.Combine(c, "MonMMO.cfg"))) return c;
            return null;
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

        public static bool Running()
        {
            try { return Process.GetProcessesByName("MonMMO").Length > 0 || JavaGameRunning(); }
            catch (Exception) { return false; }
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

        /// <summary>Downloads to dest while hashing; throws if the size or SHA-256 differ.</summary>
        public static void Download(string url, string dest, long size, string sha256, Action<long, long> progress, Func<bool> cancelled)
        {
            string tmp = dest + ".part";
            using (SHA256 sha = SHA256.Create())
            {
                using (WebResponse resp = Req(url, 15000).GetResponse())
                using (Stream src = resp.GetResponseStream())
                using (FileStream fs = File.Create(tmp))
                {
                    byte[] buf = new byte[1 << 16];
                    long done = 0;
                    int n;
                    while ((n = src.Read(buf, 0, buf.Length)) > 0)
                    {
                        if (cancelled()) throw new OperationCanceledException();
                        fs.Write(buf, 0, n);
                        sha.TransformBlock(buf, 0, n, null, 0);
                        done += n;
                        progress(done, size);
                    }
                    sha.TransformFinalBlock(buf, 0, 0);
                    if (size > 0 && done != size) throw new InvalidDataException("the download is " + done + " bytes, expected " + size);
                }
                string got = BitConverter.ToString(sha.Hash).Replace("-", "").ToLowerInvariant();
                if (got != sha256)
                {
                    File.Delete(tmp);
                    throw new InvalidDataException("the download's SHA-256 does not match (" + got.Substring(0, 12) + "...)");
                }
            }
            if (File.Exists(dest)) File.Delete(dest);
            File.Move(tmp, dest);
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
            Controls.Add(new Label { Text = "You have " + (o.Installed == "unknown" ? "an older version" : "v" + o.Installed) + ". Updating takes about a minute and keeps a backup.", ForeColor = Muted, Location = new Point(28, 80), Size = new Size(510, 20), BackColor = Color.Transparent });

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
                string dir = Path.Combine(Path.GetTempPath(), "DarkGlassUpdate", offer.Version);
                Directory.CreateDirectory(dir);
                string exe = Path.Combine(dir, "MonMMO-Patcher.exe");
                Program.Log("download " + offer.PatcherUrl);
                Say("Downloading v" + offer.Version + "...", Muted);
                Net.Download(offer.PatcherUrl, exe, offer.Size, offer.Sha256, (done, size) =>
                {
                    int v = size > 0 ? (int)(done * 1000 / size) : 0;
                    BeginInvoke(new Action(() =>
                    {
                        bar.Value = Math.Min(1000, v);
                        status.Text = "Downloading v" + offer.Version + "...  " + (done >> 20) + " / " + (size >> 20) + " MB";
                    }));
                }, () => cancel);
                Program.Log("download verified sha256 " + offer.Sha256);

                Say("Download verified. Backing up your current patch...", Muted);
                string backup = Backup();
                Program.Log("backup " + backup);

                if (Game.Running()) throw new InvalidOperationException("MonMMO was started during the update. Close it and press Update again.");
                Say("Installing the patch...", Muted);
                Run(exe, "--install --dir \"" + offer.AppDir + "\"");
                if (!Game.SkipLauncher && File.Exists(Path.Combine(Program.LauncherDir, "monmmo-launcher-darkglass.exe")))
                {
                    Say("Updating the Dark Glass launcher...", Muted);
                    Run(exe, "--launcher-install");
                }

                string now = Game.InstalledPatch(offer.AppDir);
                if (now == null || Offer.Cmp(now, offer.Version) < 0)
                {
                    File.WriteAllText(Path.Combine(offer.AppDir, "MonMMO-DarkGlass.version"), offer.Version + Environment.NewLine);
                }
                Program.Log("updated to " + offer.Version);
                ok = true;
                try { Directory.Delete(dir, true); } catch (Exception) { }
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

        /// <summary>Copies the Dark Glass jars, MonMMO.cfg and the version file to game\darkglass-backup\v{installed}-{time}.</summary>
        private string Backup()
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

        private static void Run(string exe, string args)
        {
            Program.Log("run " + Path.GetFileName(exe) + " " + args);
            using (Process p = Process.Start(new ProcessStartInfo(exe, args) { UseShellExecute = false, CreateNoWindow = true }))
            {
                if (!p.WaitForExit(15 * 60 * 1000)) throw new TimeoutException("the patcher did not finish");
                if (p.ExitCode != 0) throw new InvalidOperationException("the patcher stopped with code " + p.ExitCode + " (see the patcher's message)");
            }
        }
    }
}
