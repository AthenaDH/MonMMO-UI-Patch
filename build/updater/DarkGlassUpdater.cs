// Small "check for updates, then open the launcher" program. The desktop shortcut runs this.
// It asks https://darkglass.nl/latest.json for the newest patch; if it is newer than version.txt
// (beside this exe) it offers to download it, verifies size and SHA-256, and starts the patcher.
// Any problem reaching the site just opens the launcher: updating never blocks playing.
//
// Test switches (no window): --check            print installed and latest version
//                            --download <dir>   download and verify the latest patcher
//                            --shot <png>       picture of the update prompt
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Drawing;
using System.Drawing.Imaging;
using System.IO;
using System.Net;
using System.Security.Cryptography;
using System.Text.RegularExpressions;
using System.Web.Script.Serialization;
using System.Windows.Forms;

namespace DarkGlass
{
    internal sealed class Release
    {
        public string Tag, Version, ClientVersion, Url, Sha256;
        public long Size;
    }

    internal static class Updater
    {
        private const string Site = "https://darkglass.nl/";
        private const string PatcherName = "MonMMO-Patcher.exe";
        private static readonly string Here = AppDomain.CurrentDomain.BaseDirectory;

        [STAThread]
        private static int Main(string[] args)
        {
            ServicePointManager.SecurityProtocol |= (SecurityProtocolType)3072; // TLS 1.2
            try
            {
                if (args.Length >= 1 && args[0] == "--check")
                {
                    Release r = Latest();
                    Console.WriteLine("installed " + Installed() + ", latest " + r.Version + " (client " + r.ClientVersion + "), update " + Newer(r.Version, Installed()));
                    return 0;
                }
                if (args.Length >= 2 && args[0] == "--download")
                {
                    Release r = Latest();
                    string file = Path.Combine(args[1], PatcherName);
                    Directory.CreateDirectory(args[1]);
                    using (var web = new WebClient()) web.DownloadFile(Site + r.Url, file);
                    Verify(file, r);
                    Console.WriteLine("verified " + file);
                    return 0;
                }
            }
            catch (Exception ex)
            {
                Console.WriteLine("error: " + ex.Message);
                return 1;
            }

            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            if (args.Length >= 2 && args[0] == "--shot")
            {
                using (var f = new UpdateForm(new Release { Version = "9.9.9", ClientVersion = "0.2.223", Size = 249073664 }, "1.5.2"))
                using (var bmp = new Bitmap(f.Width, f.Height))
                {
                    f.Show();
                    Application.DoEvents();
                    f.DrawToBitmap(bmp, new Rectangle(0, 0, f.Width, f.Height));
                    bmp.Save(args[1], ImageFormat.Png);
                }
                return 0;
            }

            Release latest = null;
            try { latest = Latest(); }
            catch (Exception) { }
            if (latest != null && Newer(latest.Version, Installed()))
            {
                var form = new UpdateForm(latest, Installed());
                Application.Run(form);
                if (form.PatcherStarted) return 0; // the patcher offers to open the launcher itself
            }
            StartLauncher();
            return 0;
        }

        internal static string Installed()
        {
            try { return File.ReadAllText(Path.Combine(Here, "version.txt")).Trim(); }
            catch (Exception) { return "0.0.0"; }
        }

        internal static bool Newer(string latest, string installed)
        {
            Version a, b;
            if (!System.Version.TryParse(latest, out a)) return false;
            if (!System.Version.TryParse(installed, out b)) return true;
            return a > b;
        }

        internal static Release Latest()
        {
            var req = (HttpWebRequest)WebRequest.Create(Site + "latest.json");
            req.Timeout = 5000;
            req.ReadWriteTimeout = 5000;
            string json;
            using (var res = req.GetResponse())
            using (var reader = new StreamReader(res.GetResponseStream())) json = reader.ReadToEnd();

            var doc = new JavaScriptSerializer().Deserialize<Dictionary<string, object>>(json);
            var r = new Release
            {
                Tag = (string)doc["tag"],
                Version = (string)doc["patch_version"],
                ClientVersion = (string)doc["client_version"],
            };
            // Only ever download <site>/releases/<tag>/MonMMO-Patcher.exe, whatever else the file says.
            if (!Regex.IsMatch(r.Tag, @"^v[0-9]+(\.[0-9]+){1,3}$") || r.Tag != "v" + r.Version)
                throw new InvalidDataException("unexpected release tag");
            r.Url = "releases/" + r.Tag + "/" + PatcherName;
            foreach (object o in (System.Collections.IEnumerable)doc["files"])
            {
                var f = (Dictionary<string, object>)o;
                if ((string)f["name"] != PatcherName) continue;
                r.Size = Convert.ToInt64(f["size"]);
                r.Sha256 = (string)f["sha256"];
            }
            if (r.Sha256 == null || !Regex.IsMatch(r.Sha256, "^[0-9a-f]{64}$"))
                throw new InvalidDataException("release has no patcher");
            return r;
        }

        internal static void Verify(string file, Release r)
        {
            string hash;
            using (var sha = SHA256.Create())
            using (var s = File.OpenRead(file))
                hash = BitConverter.ToString(sha.ComputeHash(s)).Replace("-", "").ToLowerInvariant();
            if (new FileInfo(file).Length != r.Size || hash != r.Sha256)
            {
                File.Delete(file);
                throw new InvalidDataException("The download is damaged (checksum mismatch). It was deleted.");
            }
        }

        private static void StartLauncher()
        {
            foreach (string name in new[] { "monmmo-launcher-darkglass.exe", "monmmo-launcher.exe" })
            {
                string exe = Path.Combine(Here, name);
                if (!File.Exists(exe)) continue;
                Process.Start(new ProcessStartInfo(exe) { WorkingDirectory = Here });
                return;
            }
            MessageBox.Show("The MonMMO launcher was not found next to this program.", "MonMMO Dark Glass");
        }

        private sealed class UpdateForm : Form
        {
            private readonly Release release;
            private readonly Label text = new Label();
            private readonly ProgressBar bar = new ProgressBar();
            private readonly Button update = new Button();
            private readonly Button later = new Button();
            private WebClient web;
            public bool PatcherStarted;

            public UpdateForm(Release r, string installed)
            {
                release = r;
                Text = "MonMMO Dark Glass update";
                ClientSize = new Size(440, 170);
                FormBorderStyle = FormBorderStyle.FixedDialog;
                MaximizeBox = false;
                StartPosition = FormStartPosition.CenterScreen;
                BackColor = Color.FromArgb(15, 20, 32);
                ForeColor = Color.White;
                Font = new Font("Segoe UI", 10f);

                text.SetBounds(20, 18, 400, 70);
                text.Text = "Dark Glass v" + r.Version + " is available (you have " +
                    (installed == "0.0.0" ? "an older version" : "v" + installed) + ").\r\nMade for MonMMO " +
                    r.ClientVersion + ". Download size " + (r.Size / (1024 * 1024)) + " MB.";
                bar.SetBounds(20, 94, 400, 14);
                bar.Visible = false;
                Style(update, "Update now", 200, Color.FromArgb(76, 201, 240), Color.FromArgb(10, 14, 24));
                Style(later, "Later", 322, Color.FromArgb(36, 44, 66), Color.White);
                update.Click += delegate { Download(); };
                later.Click += delegate { Close(); };
                FormClosing += delegate { if (web != null) web.CancelAsync(); };
                Controls.AddRange(new Control[] { text, bar, update, later });
                AcceptButton = update;
                CancelButton = later;
            }

            private static void Style(Button b, string label, int x, Color back, Color fore)
            {
                b.Text = label;
                b.SetBounds(x, 122, 98, 32);
                b.FlatStyle = FlatStyle.Flat;
                b.FlatAppearance.BorderSize = 0;
                b.BackColor = back;
                b.ForeColor = fore;
            }

            private void Download()
            {
                update.Enabled = false;
                later.Text = "Cancel";
                bar.Visible = true;
                text.Text = "Downloading v" + release.Version + "...";
                string dir = Path.Combine(Path.GetTempPath(), "DarkGlass-" + Guid.NewGuid().ToString("N"));
                Directory.CreateDirectory(dir);
                string file = Path.Combine(dir, PatcherName);
                web = new WebClient();
                web.DownloadProgressChanged += (s, e) => bar.Value = e.ProgressPercentage;
                web.DownloadFileCompleted += (s, e) =>
                {
                    if (e.Cancelled || IsDisposed) return;
                    try
                    {
                        if (e.Error != null) throw e.Error;
                        Verify(file, release);
                        Process.Start(file);
                        PatcherStarted = true;
                        web = null;
                        Close();
                    }
                    catch (Exception ex)
                    {
                        text.Text = "The update failed: " + ex.Message;
                        update.Enabled = true;
                        update.Text = "Try again";
                        later.Text = "Skip";
                        bar.Visible = false;
                    }
                };
                web.DownloadFileAsync(new Uri(Site + release.Url), file);
            }
        }
    }
}
