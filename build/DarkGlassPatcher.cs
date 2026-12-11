using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.Drawing;
using System.IO;
using System.Reflection;
using System.Text;
using System.Windows.Forms;

namespace MonMMOPatcher
{
    public class PatcherForm : Form
    {
        private const string PatchJarName = "MonMMO-DarkGlass-Patch.jar";
        private const string ClasspathLine = "app.classpath=$APPDIR\\MonMMO-DarkGlass-Patch.jar";

        private TextBox txtPath;
        private Label lblStatus;
        private TextBox txtLog;
        private Button btnInstall;
        private Button btnRestore;
        private Button btnLaunch;
        private Button btnBrowse;

        public PatcherForm(string initialDir)
        {
            Text = "MonMMO - Dark Glass UI/UX Patcher";
            ClientSize = new Size(580, 390);
            FormBorderStyle = FormBorderStyle.FixedSingle;
            MaximizeBox = false;
            StartPosition = FormStartPosition.CenterScreen;
            BackColor = Color.FromArgb(21, 25, 46);
            ForeColor = Color.FromArgb(240, 244, 255);
            Font = new Font("Segoe UI", 9.5f);

            Label lblTitle = new Label
            {
                Text = "MONMMO DARK GLASS UI / UX PATCHER",
                Font = new Font("Segoe UI", 12.5f, FontStyle.Bold),
                ForeColor = Color.FromArgb(189, 154, 255),
                Location = new Point(20, 16),
                AutoSize = true
            };
            Controls.Add(lblTitle);

            Label lblSub = new Label
            {
                Text = "Patches an original MonMMO installation with Dark Glass HUD, HD Minimap, Link Party Bar, and Encounter Tracker.",
                ForeColor = Color.FromArgb(164, 176, 206),
                Location = new Point(21, 44),
                Size = new Size(538, 20)
            };
            Controls.Add(lblSub);

            Label lblFolder = new Label
            {
                Text = "MonMMO Installation Folder:",
                Location = new Point(20, 76),
                AutoSize = true
            };
            Controls.Add(lblFolder);

            txtPath = new TextBox
            {
                Location = new Point(20, 100),
                Size = new Size(442, 26),
                BackColor = Color.FromArgb(14, 17, 34),
                ForeColor = Color.FromArgb(240, 244, 255),
                BorderStyle = BorderStyle.FixedSingle,
                Text = initialDir ?? ""
            };
            txtPath.TextChanged += (s, e) => RefreshStatus();
            Controls.Add(txtPath);

            btnBrowse = CreateButton("Browse...", new Point(470, 99), new Size(90, 28), false);
            btnBrowse.Click += OnBrowse;
            Controls.Add(btnBrowse);

            lblStatus = new Label
            {
                Text = "Status: Checking...",
                Font = new Font("Segoe UI", 9.5f, FontStyle.Bold),
                Location = new Point(20, 136),
                Size = new Size(540, 22)
            };
            Controls.Add(lblStatus);

            btnInstall = CreateButton("Install / Update Dark Glass UI", new Point(20, 170), new Size(216, 36), true);
            btnInstall.Click += (s, e) => RunAction(true);
            Controls.Add(btnInstall);

            btnRestore = CreateButton("Restore Original UI", new Point(246, 170), new Size(164, 36), false);
            btnRestore.Click += (s, e) => RunAction(false);
            Controls.Add(btnRestore);

            btnLaunch = CreateButton("Launch MonMMO", new Point(420, 170), new Size(140, 36), false);
            btnLaunch.Click += OnLaunch;
            Controls.Add(btnLaunch);

            txtLog = new TextBox
            {
                Location = new Point(20, 220),
                Size = new Size(540, 150),
                Multiline = true,
                ReadOnly = true,
                ScrollBars = ScrollBars.Vertical,
                BackColor = Color.FromArgb(14, 17, 34),
                ForeColor = Color.FromArgb(196, 206, 232),
                BorderStyle = BorderStyle.FixedSingle,
                Font = new Font("Consolas", 8.75f)
            };
            Controls.Add(txtLog);

            if (string.IsNullOrEmpty(txtPath.Text))
            {
                txtPath.Text = DetectInstallDir() ?? "";
            }
            RefreshStatus();
        }

        private Button CreateButton(string text, Point loc, Size size, bool primary)
        {
            Button b = new Button
            {
                Text = text,
                Location = loc,
                Size = size,
                FlatStyle = FlatStyle.Flat,
                BackColor = primary ? Color.FromArgb(62, 49, 104) : Color.FromArgb(30, 35, 62),
                ForeColor = Color.FromArgb(242, 245, 255),
                Cursor = Cursors.Hand
            };
            b.FlatAppearance.BorderColor = primary ? Color.FromArgb(189, 154, 255) : Color.FromArgb(95, 104, 140);
            b.FlatAppearance.BorderSize = 1;
            return b;
        }

        private void Log(string msg)
        {
            txtLog.AppendText("[" + DateTime.Now.ToString("HH:mm:ss") + "] " + msg + Environment.NewLine);
        }

        private void OnBrowse(object sender, EventArgs e)
        {
            using (FolderBrowserDialog dlg = new FolderBrowserDialog())
            {
                dlg.Description = "Select the MonMMO game folder (containing app\\MonMMO.cfg or MonMMO.exe)";
                if (!string.IsNullOrEmpty(txtPath.Text) && Directory.Exists(txtPath.Text))
                {
                    dlg.SelectedPath = txtPath.Text;
                }
                if (dlg.ShowDialog(this) == DialogResult.OK)
                {
                    txtPath.Text = dlg.SelectedPath;
                }
            }
        }

        private void RefreshStatus()
        {
            string appDir = ResolveAppDir(txtPath.Text);
            if (appDir == null)
            {
                lblStatus.Text = "Status: MonMMO.cfg not found in selected folder";
                lblStatus.ForeColor = Color.FromArgb(255, 130, 145);
                btnInstall.Enabled = false;
                btnRestore.Enabled = false;
                btnLaunch.Enabled = false;
                return;
            }
            bool patched = IsPatched(appDir);
            lblStatus.Text = patched
                ? "Status: Patched (Dark Glass UI active)"
                : "Status: Original MonMMO UI (not patched)";
            lblStatus.ForeColor = patched
                ? Color.FromArgb(132, 238, 178)
                : Color.FromArgb(255, 218, 104);
            btnInstall.Enabled = true;
            btnRestore.Enabled = patched || File.Exists(Path.Combine(appDir, "MonMMO.cfg.bak"));
            btnLaunch.Enabled = FindExe(txtPath.Text, appDir) != null;
        }

        private void RunAction(bool install)
        {
            string appDir = ResolveAppDir(txtPath.Text);
            if (appDir == null)
            {
                Log("ERROR: Invalid MonMMO folder.");
                return;
            }
            try
            {
                if (install)
                {
                    InstallPatch(appDir, Log);
                }
                else
                {
                    RestoreOriginal(appDir, Log);
                }
            }
            catch (Exception ex)
            {
                Log("ERROR: " + ex.Message);
                MessageBox.Show(this, ex.Message, "Patcher Error", MessageBoxButtons.OK, MessageBoxIcon.Error);
            }
            RefreshStatus();
        }

        private void OnLaunch(object sender, EventArgs e)
        {
            string appDir = ResolveAppDir(txtPath.Text);
            string exe = FindExe(txtPath.Text, appDir);
            if (exe != null && File.Exists(exe))
            {
                Process.Start(new ProcessStartInfo(exe) { WorkingDirectory = Path.GetDirectoryName(exe) });
            }
        }

        public static string DetectInstallDir()
        {
            string local = Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData);
            string desktop = Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory);
            string[] candidates = new[]
            {
                Path.Combine(local, "MonMMO", "game", "MonMMO"),
                Path.Combine(local, "MonMMO", "game"),
                Path.Combine(local, "MonMMO"),
                Path.Combine(desktop, "MONMMO")
            };
            foreach (string c in candidates)
            {
                if (ResolveAppDir(c) != null)
                {
                    return c;
                }
            }
            return null;
        }

        public static string ResolveAppDir(string root)
        {
            if (string.IsNullOrWhiteSpace(root)) return null;
            string trimmed = root.Trim();
            if (File.Exists(Path.Combine(trimmed, "MonMMO.cfg"))) return trimmed;
            string sub = Path.Combine(trimmed, "app");
            if (File.Exists(Path.Combine(sub, "MonMMO.cfg"))) return sub;
            string nested = Path.Combine(trimmed, "MonMMO", "app");
            if (File.Exists(Path.Combine(nested, "MonMMO.cfg"))) return nested;
            return null;
        }

        private static string FindExe(string root, string appDir)
        {
            if (!string.IsNullOrWhiteSpace(root))
            {
                string direct = Path.Combine(root.Trim(), "MonMMO.exe");
                if (File.Exists(direct)) return direct;
            }
            if (appDir != null)
            {
                string parentExe = Path.Combine(Path.GetDirectoryName(appDir) ?? "", "MonMMO.exe");
                if (File.Exists(parentExe)) return parentExe;
            }
            return null;
        }

        public static bool IsPatched(string appDir)
        {
            string cfgPath = Path.Combine(appDir, "MonMMO.cfg");
            string jarPath = Path.Combine(appDir, PatchJarName);
            if (!File.Exists(cfgPath) || !File.Exists(jarPath)) return false;
            string cfg = File.ReadAllText(cfgPath, Encoding.UTF8);
            return cfg.IndexOf(PatchJarName, StringComparison.OrdinalIgnoreCase) >= 0;
        }

        public static void InstallPatch(string appDir, Action<string> log)
        {
            string cfgPath = Path.Combine(appDir, "MonMMO.cfg");
            string bakPath = Path.Combine(appDir, "MonMMO.cfg.bak");
            string targetJar = Path.Combine(appDir, PatchJarName);

            if (!File.Exists(bakPath))
            {
                File.Copy(cfgPath, bakPath, false);
                log("Backed up original MonMMO.cfg -> MonMMO.cfg.bak");
            }

            string sidecarJar = Path.Combine(AppDomain.CurrentDomain.BaseDirectory, PatchJarName);
            if (File.Exists(sidecarJar) && !string.Equals(Path.GetFullPath(sidecarJar), Path.GetFullPath(targetJar), StringComparison.OrdinalIgnoreCase))
            {
                File.Copy(sidecarJar, targetJar, true);
                log("Copied " + PatchJarName + " from folder (" + new FileInfo(targetJar).Length + " bytes).");
            }
            else
            {
                using (Stream res = Assembly.GetExecutingAssembly().GetManifestResourceStream(PatchJarName))
                {
                    if (res == null)
                    {
                        throw new FileNotFoundException("Embedded " + PatchJarName + " not found and no sidecar JAR next to the patcher.");
                    }
                    using (FileStream fs = new FileStream(targetJar, FileMode.Create, FileAccess.Write, FileShare.None))
                    {
                        res.CopyTo(fs);
                    }
                    log("Extracted embedded " + PatchJarName + " (" + new FileInfo(targetJar).Length + " bytes).");
                }
            }

            string[] lines = File.ReadAllLines(cfgPath, Encoding.UTF8);
            List<string> outLines = new List<string>(lines.Length + 1);
            bool inserted = false;
            foreach (string line in lines)
            {
                if (line.IndexOf(PatchJarName, StringComparison.OrdinalIgnoreCase) >= 0)
                {
                    continue;
                }
                if (!inserted && line.Trim().Equals("[Application]", StringComparison.OrdinalIgnoreCase))
                {
                    outLines.Add(line);
                    outLines.Add(ClasspathLine);
                    inserted = true;
                    continue;
                }
                if (!inserted && line.StartsWith("app.classpath=", StringComparison.OrdinalIgnoreCase))
                {
                    outLines.Add(ClasspathLine);
                    inserted = true;
                }
                outLines.Add(line);
            }
            if (!inserted)
            {
                outLines.Insert(0, ClasspathLine);
            }
            File.WriteAllLines(cfgPath, outLines.ToArray(), new UTF8Encoding(false));
            log("Updated MonMMO.cfg classpath -> Dark Glass UI enabled.");
        }

        public static void RestoreOriginal(string appDir, Action<string> log)
        {
            string cfgPath = Path.Combine(appDir, "MonMMO.cfg");
            string bakPath = Path.Combine(appDir, "MonMMO.cfg.bak");
            string targetJar = Path.Combine(appDir, PatchJarName);

            if (File.Exists(bakPath))
            {
                File.Copy(bakPath, cfgPath, true);
                log("Restored MonMMO.cfg from MonMMO.cfg.bak.");
            }
            else
            {
                string[] lines = File.ReadAllLines(cfgPath, Encoding.UTF8);
                List<string> outLines = new List<string>(lines.Length);
                foreach (string line in lines)
                {
                    if (line.IndexOf(PatchJarName, StringComparison.OrdinalIgnoreCase) < 0)
                    {
                        outLines.Add(line);
                    }
                }
                File.WriteAllLines(cfgPath, outLines.ToArray(), new UTF8Encoding(false));
                log("Removed Dark Glass classpath entry from MonMMO.cfg.");
            }

            if (File.Exists(targetJar))
            {
                File.Delete(targetJar);
                log("Removed " + PatchJarName + ".");
            }
            log("Original MonMMO UI restored.");
        }

        [STAThread]
        public static int Main(string[] args)
        {
            string mode = null;
            string dirArg = null;
            for (int i = 0; i < args.Length; i++)
            {
                if (args[i] == "--install") mode = "install";
                else if (args[i] == "--restore") mode = "restore";
                else if (args[i] == "--dir" && i + 1 < args.Length) dirArg = args[++i];
            }

            if (mode != null)
            {
                string target = dirArg ?? DetectInstallDir();
                string appDir = ResolveAppDir(target);
                if (appDir == null)
                {
                    Console.Error.WriteLine("MonMMO.cfg not found in: " + (target ?? "<none>"));
                    return 1;
                }
                if (mode == "install")
                {
                    InstallPatch(appDir, Console.WriteLine);
                }
                else
                {
                    RestoreOriginal(appDir, Console.WriteLine);
                }
                return 0;
            }

            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            Application.Run(new PatcherForm(dirArg));
            return 0;
        }
    }
}
