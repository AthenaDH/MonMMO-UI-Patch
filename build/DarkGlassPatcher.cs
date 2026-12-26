// MonMMO Dark Glass Patcher: a step-by-step wizard (Welcome -> Options -> Progress) that installs or
// restores the Dark Glass client patch parts, the Dark Glass launcher, and converted mod packages.
//
// Payload files (jars, launcher exe) are taken from, in order: resources embedded in this exe,
// the folder of this exe, or a "payload" folder next to it. Mod packages (a *-manifest.json plus its
// *.zip files, made by build/mods converters) can be built into the exe as resources "mods/<name>/...",
// or found in a "mods" folder next to it, the user's MODS\converted folder, or a folder picked in the
// wizard. The public repo never holds mod art: build_patcher.py --mods embeds it at build time only.
//
// Build: build/build_patcher.py (csc on Windows, mcs elsewhere).
// CLI:   --install / --restore [--dir <game folder>]        client parts, no UI
//        --mod-install / --mod-uninstall <folder> [--dir ...] converted mod packages in <folder>
//                                                            ("<built in>" = the built-in ones + Moving Battlers)
//        --launcher-install / --launcher-remove              Dark Glass launcher
//        --mods-json [--dir ...]                             mods this patcher offers, as JSON (launcher Mods page)
//        --mod-set <backupDir> on|off [--dir ...]            install or remove one of them
//        --launcher-dir <dir>                                testing: stands in for %LOCALAPPDATA%\MonMMO Launcher; no running
//                                                            program is closed or started, no sign-in entry or shortcut is changed
//
// SupportedVersion / PatchVersion below are the release's versions; build_release.ps1 can override them at build time.

using System;
using System.Collections;
using System.Collections.Generic;
using System.Diagnostics;
using System.Drawing;
using System.Drawing.Drawing2D;
using System.Drawing.Text;
using System.IO;
using System.IO.Compression;
using System.Linq;
using System.Reflection;
using System.Runtime.InteropServices;
using System.Security.Cryptography;
using System.Security.Principal;
using System.Text;
using System.Threading;
using System.Web.Script.Serialization;
using System.Windows.Forms;

namespace MonMMOPatcher
{
    // ------------------------------------------------------------------ look

    internal static class Theme
    {
        public static readonly Color Ink = Color.FromArgb(10, 12, 20);
        public static readonly Color Glass = Color.FromArgb(178, 22, 25, 36);
        public static readonly Color Glass2 = Color.FromArgb(160, 8, 10, 16);
        public static readonly Color Line = Color.FromArgb(40, 255, 255, 255);
        public static readonly Color Cyan = Color.FromArgb(143, 233, 242);
        public static readonly Color Cyan2 = Color.FromArgb(79, 214, 230);
        public static readonly Color Text = Color.FromArgb(238, 242, 250);
        public static readonly Color Muted = Color.FromArgb(160, 170, 190);
        public static readonly Color Dim = Color.FromArgb(105, 113, 132);
        public static readonly Color Ok = Color.FromArgb(132, 238, 178);
        public static readonly Color Warn = Color.FromArgb(255, 218, 104);
        public static readonly Color Bad = Color.FromArgb(255, 130, 145);

        public static readonly Font Title = new Font("Segoe UI Semibold", 19f);
        public static readonly Font Subtitle = new Font("Segoe UI", 10.5f);
        public static readonly Font Section = new Font("Segoe UI Semibold", 8.25f);
        public static readonly Font RowTitle = new Font("Segoe UI Semibold", 10f);
        public static readonly Font Body = new Font("Segoe UI", 9.25f);
        public static readonly Font Small = new Font("Segoe UI", 8.25f);
        public static readonly Font CardTitle = new Font("Segoe UI Semibold", 13f);
        public static readonly Font Button = new Font("Segoe UI Semibold", 9.5f);
        public static readonly Font Mono = new Font("Consolas", 8.75f);

        public static GraphicsPath Round(RectangleF r, float rad)
        {
            GraphicsPath p = new GraphicsPath();
            float d = rad * 2;
            if (d > r.Height) d = r.Height;
            if (d > r.Width) d = r.Width;
            p.AddArc(r.X, r.Y, d, d, 180, 90);
            p.AddArc(r.Right - d, r.Y, d, d, 270, 90);
            p.AddArc(r.Right - d, r.Bottom - d, d, d, 0, 90);
            p.AddArc(r.X, r.Bottom - d, d, d, 90, 90);
            p.CloseFigure();
            return p;
        }

        public static void Glow(Graphics g, RectangleF r, float rad, Color c, int strength)
        {
            for (int i = 3; i >= 1; i--)
            {
                RectangleF o = RectangleF.Inflate(r, i * 1.5f, i * 1.5f);
                using (GraphicsPath p = Round(o, rad + i * 1.5f))
                using (Pen pen = new Pen(Color.FromArgb(strength / (i + 1), c), 1.5f))
                {
                    g.DrawPath(pen, p);
                }
            }
        }

        public static Color Fade(Color c, bool enabled)
        {
            return enabled ? c : Color.FromArgb(Math.Max(40, c.A / 2), c);
        }

        public static void Prepare(Graphics g)
        {
            g.SmoothingMode = SmoothingMode.AntiAlias;
            g.TextRenderingHint = TextRenderingHint.ClearTypeGridFit;
            g.PixelOffsetMode = PixelOffsetMode.HighQuality;
        }
    }

    /// <summary>Base for owner-drawn controls that show the form's art and glass through them.</summary>
    internal class GlassControl : Control
    {
        protected bool Hover;
        protected bool Down;

        public GlassControl()
        {
            SetStyle(ControlStyles.SupportsTransparentBackColor | ControlStyles.OptimizedDoubleBuffer |
                     ControlStyles.AllPaintingInWmPaint | ControlStyles.UserPaint | ControlStyles.ResizeRedraw, true);
            BackColor = Color.Transparent;
            ForeColor = Theme.Text;
        }

        protected override void OnMouseEnter(EventArgs e) { Hover = true; Invalidate(); base.OnMouseEnter(e); }
        protected override void OnMouseLeave(EventArgs e) { Hover = false; Down = false; Invalidate(); base.OnMouseLeave(e); }
        protected override void OnMouseDown(MouseEventArgs e) { Down = true; Invalidate(); base.OnMouseDown(e); }
        protected override void OnMouseUp(MouseEventArgs e) { Down = false; Invalidate(); base.OnMouseUp(e); }
        protected override void OnEnabledChanged(EventArgs e) { Invalidate(); base.OnEnabledChanged(e); }
        protected override void OnTextChanged(EventArgs e) { Invalidate(); base.OnTextChanged(e); }
    }

    internal sealed class GlassButton : GlassControl
    {
        public bool Primary;

        public GlassButton(string text, bool primary)
        {
            Text = text;
            Primary = primary;
            Cursor = Cursors.Hand;
            Size = new Size(140, 38);
        }

        protected override void OnPaint(PaintEventArgs e)
        {
            Graphics g = e.Graphics;
            Theme.Prepare(g);
            RectangleF r = new RectangleF(4.5f, 4.5f, Width - 9, Height - 9);
            using (GraphicsPath p = Theme.Round(r, 8))
            {
                if (Primary)
                {
                    Color a = Enabled ? (Down ? Theme.Cyan2 : Color.FromArgb(Hover ? 255 : 235, Theme.Cyan)) : Color.FromArgb(60, Theme.Cyan);
                    Color b = Enabled ? Theme.Cyan2 : Color.FromArgb(50, Theme.Cyan2);
                    using (LinearGradientBrush br = new LinearGradientBrush(r, a, b, LinearGradientMode.Vertical))
                    {
                        g.FillPath(br, p);
                    }
                    if (Enabled && Hover) Theme.Glow(g, r, 8, Theme.Cyan, 200);
                }
                else
                {
                    using (SolidBrush br = new SolidBrush(Down ? Color.FromArgb(200, 30, 36, 52) : Theme.Glass2)) g.FillPath(br, p);
                    using (Pen pen = new Pen(Enabled && Hover ? Color.FromArgb(200, Theme.Cyan) : Theme.Line, 1f)) g.DrawPath(pen, p);
                }
            }
            Color fg = Primary ? (Enabled ? Theme.Ink : Color.FromArgb(120, Theme.Ink)) : Theme.Fade(Theme.Text, Enabled);
            TextRenderer.DrawText(g, Text, Theme.Button, Rectangle.Round(r), fg,
                TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter | TextFormatFlags.SingleLine | TextFormatFlags.NoPrefix);
        }
    }

    internal enum Glyph { Patch, Mods }

    /// <summary>A big clickable choice on the welcome page.</summary>
    internal sealed class ChoiceCard : GlassControl
    {
        public string Title;
        public string Description;
        public string Footer;
        public Glyph Icon;

        public ChoiceCard() { Cursor = Cursors.Hand; }

        protected override void OnPaint(PaintEventArgs e)
        {
            Graphics g = e.Graphics;
            Theme.Prepare(g);
            RectangleF r = new RectangleF(6.5f, 6.5f, Width - 13, Height - 13);
            using (GraphicsPath p = Theme.Round(r, 14))
            {
                using (SolidBrush br = new SolidBrush(Hover ? Color.FromArgb(200, 26, 32, 46) : Theme.Glass)) g.FillPath(br, p);
                using (Pen pen = new Pen(Hover ? Color.FromArgb(220, Theme.Cyan) : Theme.Line, Hover ? 1.5f : 1f)) g.DrawPath(pen, p);
                if (Hover) Theme.Glow(g, r, 14, Theme.Cyan, 160);
            }

            // icon tile
            RectangleF tile = new RectangleF(r.X + 22, r.Y + 24, 54, 54);
            using (GraphicsPath tp = Theme.Round(tile, 12))
            using (LinearGradientBrush tb = new LinearGradientBrush(tile, Color.FromArgb(70, Theme.Cyan), Color.FromArgb(25, Theme.Cyan2), 45f))
            using (Pen tpen = new Pen(Color.FromArgb(120, Theme.Cyan)))
            {
                g.FillPath(tb, tp);
                g.DrawPath(tpen, tp);
            }
            DrawGlyph(g, tile);

            float x = tile.Right + 18;
            TextRenderer.DrawText(g, Title, Theme.CardTitle, new Rectangle((int)x, (int)r.Y + 24, (int)(r.Right - x - 40), 28), Theme.Text,
                TextFormatFlags.Left | TextFormatFlags.SingleLine | TextFormatFlags.NoPrefix | TextFormatFlags.EndEllipsis);
            TextRenderer.DrawText(g, Description, Theme.Body, new Rectangle((int)x, (int)r.Y + 54, (int)(r.Right - x - 40), (int)r.Height - 84), Theme.Muted,
                TextFormatFlags.Left | TextFormatFlags.WordBreak | TextFormatFlags.NoPrefix);
            if (!string.IsNullOrEmpty(Footer))
            {
                TextRenderer.DrawText(g, Footer, Theme.Small, new Rectangle((int)x, (int)r.Bottom - 30, (int)(r.Right - x - 40), 20), Theme.Cyan,
                    TextFormatFlags.Left | TextFormatFlags.SingleLine | TextFormatFlags.NoPrefix | TextFormatFlags.EndEllipsis);
            }

            // chevron
            float cx = r.Right - 26, cy = r.Y + r.Height / 2;
            using (Pen cp = new Pen(Hover ? Theme.Cyan : Theme.Dim, 2.2f) { StartCap = LineCap.Round, EndCap = LineCap.Round })
            {
                g.DrawLines(cp, new[] { new PointF(cx - 4, cy - 8), new PointF(cx + 4, cy), new PointF(cx - 4, cy + 8) });
            }
        }

        private void DrawGlyph(Graphics g, RectangleF t)
        {
            float cx = t.X + t.Width / 2, cy = t.Y + t.Height / 2;
            using (Pen pen = new Pen(Theme.Cyan, 2f) { LineJoin = LineJoin.Round, StartCap = LineCap.Round, EndCap = LineCap.Round })
            {
                if (Icon == Glyph.Patch)
                {
                    // stacked glass layers
                    for (int i = 2; i >= 0; i--)
                    {
                        float y = cy - 8 + i * 7;
                        PointF[] d = { new PointF(cx, y - 7), new PointF(cx + 14, y), new PointF(cx, y + 7), new PointF(cx - 14, y) };
                        using (SolidBrush b = new SolidBrush(Color.FromArgb(i == 0 ? 140 : 40, Theme.Cyan))) g.FillPolygon(b, d);
                        g.DrawPolygon(pen, d);
                    }
                }
                else
                {
                    // sparkle
                    PointF[] s = new PointF[8];
                    for (int i = 0; i < 8; i++)
                    {
                        double a = Math.PI / 4 * i - Math.PI / 2;
                        float rr = i % 2 == 0 ? 15f : 4.5f;
                        s[i] = new PointF(cx - 3 + (float)Math.Cos(a) * rr, cy + 2 + (float)Math.Sin(a) * rr);
                    }
                    using (SolidBrush b = new SolidBrush(Color.FromArgb(150, Theme.Cyan))) g.FillPolygon(b, s);
                    g.DrawPolygon(pen, s);
                    g.DrawLine(pen, cx + 11, cy - 15, cx + 11, cy - 7);
                    g.DrawLine(pen, cx + 7, cy - 11, cx + 15, cy - 11);
                }
            }
        }
    }

    /// <summary>A checkbox or radio row: title, description and a status pill.</summary>
    internal sealed class OptionRow : GlassControl
    {
        public bool Radio;
        public string Group;
        public string Title;
        public string Description;
        public string Status;
        public Color StatusColor = Theme.Dim;
        public bool Compact;
        public object Tag2;
        private bool isChecked;

        public event EventHandler CheckedChanged;

        public OptionRow() { Cursor = Cursors.Hand; }

        public bool Checked
        {
            get { return isChecked; }
            set
            {
                if (isChecked == value) return;
                isChecked = value;
                if (value && Radio && Parent != null)
                {
                    foreach (Control c in Parent.Controls)
                    {
                        OptionRow o = c as OptionRow;
                        if (o != null && o != this && o.Radio && o.Group == Group) o.Checked = false;
                    }
                }
                Invalidate();
                if (CheckedChanged != null) CheckedChanged(this, EventArgs.Empty);
            }
        }

        protected override void OnClick(EventArgs e)
        {
            if (!Enabled) return;
            if (Radio) Checked = true; else Checked = !Checked;
            base.OnClick(e);
        }

        protected override void OnPaint(PaintEventArgs e)
        {
            Graphics g = e.Graphics;
            Theme.Prepare(g);
            RectangleF r = new RectangleF(0.5f, 0.5f, Width - 1, Height - 1);
            if (Compact)
            {
                using (GraphicsPath p = Theme.Round(r, 8))
                {
                    using (SolidBrush br = new SolidBrush(Checked ? Color.FromArgb(50, Theme.Cyan) : Theme.Glass2)) g.FillPath(br, p);
                    using (Pen pen = new Pen(Checked ? Color.FromArgb(200, Theme.Cyan) : (Hover && Enabled ? Color.FromArgb(120, Theme.Cyan) : Theme.Line))) g.DrawPath(pen, p);
                }
            }
            else if (Hover && Enabled)
            {
                using (GraphicsPath p = Theme.Round(r, 8))
                using (SolidBrush br = new SolidBrush(Color.FromArgb(18, 255, 255, 255)))
                {
                    g.FillPath(br, p);
                }
            }

            float box = 18;
            RectangleF b = new RectangleF(Compact ? 12 : 12, (Height - box) / 2f, box, box);
            if (!Compact && !string.IsNullOrEmpty(Description)) b.Y = 12;
            Color accent = Theme.Fade(Theme.Cyan, Enabled);
            if (Radio)
            {
                using (Pen pen = new Pen(Checked ? accent : Theme.Fade(Theme.Muted, Enabled), 1.6f)) g.DrawEllipse(pen, b);
                if (Checked)
                {
                    using (SolidBrush br = new SolidBrush(accent)) g.FillEllipse(br, RectangleF.Inflate(b, -4.5f, -4.5f));
                }
            }
            else
            {
                using (GraphicsPath p = Theme.Round(b, 4))
                {
                    if (Checked)
                    {
                        using (SolidBrush br = new SolidBrush(accent)) g.FillPath(br, p);
                        using (Pen ck = new Pen(Theme.Ink, 2.2f) { StartCap = LineCap.Round, EndCap = LineCap.Round, LineJoin = LineJoin.Round })
                        {
                            g.DrawLines(ck, new[] { new PointF(b.X + 4.5f, b.Y + 9.5f), new PointF(b.X + 7.8f, b.Y + 12.8f), new PointF(b.X + 13.8f, b.Y + 5.6f) });
                        }
                    }
                    else
                    {
                        using (Pen pen = new Pen(Theme.Fade(Theme.Muted, Enabled), 1.6f)) g.DrawPath(pen, p);
                    }
                }
            }

            int tx = (int)(b.Right + 12);
            int pillW = 0;
            if (!string.IsNullOrEmpty(Status))
            {
                Size ts = TextRenderer.MeasureText(Status, Theme.Small);
                pillW = ts.Width + 14;
                RectangleF pill = new RectangleF(Width - pillW - 12, Compact || string.IsNullOrEmpty(Description) ? (Height - 22) / 2f : 10, pillW, 22);
                using (GraphicsPath pp = Theme.Round(pill, 11))
                using (SolidBrush pb = new SolidBrush(Color.FromArgb(34, StatusColor)))
                using (Pen ppen = new Pen(Color.FromArgb(110, StatusColor)))
                {
                    g.FillPath(pb, pp);
                    g.DrawPath(ppen, pp);
                }
                TextRenderer.DrawText(g, Status, Theme.Small, Rectangle.Round(pill), StatusColor,
                    TextFormatFlags.HorizontalCenter | TextFormatFlags.VerticalCenter | TextFormatFlags.SingleLine | TextFormatFlags.NoPrefix);
                pillW += 20;
            }

            int tw = Width - tx - pillW - 8;
            if (Compact || string.IsNullOrEmpty(Description))
            {
                TextRenderer.DrawText(g, Title, Compact ? Theme.Button : Theme.RowTitle, new Rectangle(tx, 0, tw, Height), Theme.Fade(Theme.Text, Enabled),
                    TextFormatFlags.Left | TextFormatFlags.VerticalCenter | TextFormatFlags.SingleLine | TextFormatFlags.NoPrefix | TextFormatFlags.EndEllipsis);
            }
            else
            {
                TextRenderer.DrawText(g, Title, Theme.RowTitle, new Rectangle(tx, 9, tw, 22), Theme.Fade(Theme.Text, Enabled),
                    TextFormatFlags.Left | TextFormatFlags.SingleLine | TextFormatFlags.NoPrefix | TextFormatFlags.EndEllipsis);
                TextRenderer.DrawText(g, Description, Theme.Small, new Rectangle(tx, 30, Width - tx - 12, Height - 32), Theme.Fade(Theme.Muted, Enabled),
                    TextFormatFlags.Left | TextFormatFlags.WordBreak | TextFormatFlags.NoPrefix | TextFormatFlags.EndEllipsis);
            }
        }
    }

    internal sealed class GlassProgress : GlassControl
    {
        private int value;
        public bool Failed;
        public int Value { get { return value; } set { this.value = Math.Max(0, Math.Min(100, value)); Invalidate(); } }

        protected override void OnPaint(PaintEventArgs e)
        {
            Graphics g = e.Graphics;
            Theme.Prepare(g);
            RectangleF r = new RectangleF(0.5f, 0.5f, Width - 1, Height - 1);
            using (GraphicsPath p = Theme.Round(r, r.Height / 2))
            using (SolidBrush br = new SolidBrush(Theme.Glass2))
            using (Pen pen = new Pen(Theme.Line))
            {
                g.FillPath(br, p);
                g.DrawPath(pen, p);
            }
            if (value > 0)
            {
                RectangleF f = new RectangleF(r.X + 2, r.Y + 2, Math.Max(r.Height - 4, (r.Width - 4) * value / 100f), r.Height - 4);
                Color a = Failed ? Theme.Bad : Theme.Cyan, b = Failed ? Color.FromArgb(200, 90, 110) : Theme.Cyan2;
                using (GraphicsPath p = Theme.Round(f, f.Height / 2))
                using (LinearGradientBrush br = new LinearGradientBrush(f, b, a, LinearGradientMode.Horizontal))
                {
                    g.FillPath(br, p);
                }
            }
        }
    }

    // ------------------------------------------------------------------ payload + settings

    internal static class Payload
    {
        public static readonly string ExeDir = AppDomain.CurrentDomain.BaseDirectory;

        private static bool HasResource(string name)
        {
            return Assembly.GetExecutingAssembly().GetManifestResourceInfo(name) != null;
        }

        public static string FindFile(string name)
        {
            foreach (string dir in new[] { ExeDir, Path.Combine(ExeDir, "payload") })
            {
                string p = Path.Combine(dir, name);
                if (File.Exists(p)) return p;
            }
            return null;
        }

        private static string[] FindParts(string name)
        {
            string stem = Path.GetFileNameWithoutExtension(name);
            foreach (string dir in new[] { ExeDir, Path.Combine(ExeDir, "payload"), Path.Combine(ExeDir, "payload", "parts") })
            {
                string p0 = Path.Combine(dir, stem + ".part0");
                if (!File.Exists(p0)) continue;
                List<string> parts = new List<string>();
                for (int i = 0; File.Exists(Path.Combine(dir, stem + ".part" + i)); i++) parts.Add(Path.Combine(dir, stem + ".part" + i));
                return parts.ToArray();
            }
            return null;
        }

        public static bool Has(string name)
        {
            return HasResource(name) || FindFile(name) != null || FindParts(name) != null;
        }

        private static Stream Open(string name)
        {
            if (HasResource(name)) return Assembly.GetExecutingAssembly().GetManifestResourceStream(name);
            string f = FindFile(name);
            if (f != null) return File.OpenRead(f);
            string[] parts = FindParts(name);
            if (parts != null) return new ConcatStream(parts);
            throw new FileNotFoundException("The patcher is missing " + name + ". Put it next to the patcher or in its payload folder.");
        }

        /// <summary>Writes the payload to dest through a temp file, so a failure leaves dest as it was.</summary>
        public static long CopyTo(string name, string dest)
        {
            string tmp = dest + ".dgtmp";
            using (Stream s = Open(name))
            using (FileStream fs = new FileStream(tmp, FileMode.Create, FileAccess.Write, FileShare.None))
            {
                s.CopyTo(fs);
            }
            if (File.Exists(dest))
            {
                try
                {
                    File.SetAttributes(dest, FileAttributes.Normal);
                    File.Delete(dest);
                }
                catch (Exception ex)
                {
                    if (!(ex is UnauthorizedAccessException) && !(ex is IOException)) throw;
                    string aside = dest + ".old" + DateTime.UtcNow.Ticks;
                    File.Move(dest, aside);
                    try { File.Delete(aside); } catch (Exception) { }
                }
            }
            File.Move(tmp, dest);
            return new FileInfo(dest).Length;
        }

        public static string Hash(string name)
        {
            using (Stream s = Open(name)) return HashStream(s);
        }

        public static string HashFile(string path)
        {
            using (Stream s = File.OpenRead(path)) return HashStream(s);
        }

        private static string HashStream(Stream s)
        {
            using (MD5 md5 = MD5.Create()) return BitConverter.ToString(md5.ComputeHash(s));
        }

        private sealed class ConcatStream : Stream
        {
            private readonly Queue<string> files;
            private Stream cur;
            public ConcatStream(string[] parts) { files = new Queue<string>(parts); }
            public override int Read(byte[] buffer, int offset, int count)
            {
                while (true)
                {
                    if (cur == null)
                    {
                        if (files.Count == 0) return 0;
                        cur = File.OpenRead(files.Dequeue());
                    }
                    int n = cur.Read(buffer, offset, count);
                    if (n > 0) return n;
                    cur.Dispose();
                    cur = null;
                }
            }
            protected override void Dispose(bool disposing) { if (cur != null) cur.Dispose(); base.Dispose(disposing); }
            public override bool CanRead { get { return true; } }
            public override bool CanSeek { get { return false; } }
            public override bool CanWrite { get { return false; } }
            public override long Length { get { throw new NotSupportedException(); } }
            public override long Position { get { throw new NotSupportedException(); } set { throw new NotSupportedException(); } }
            public override void Flush() { }
            public override long Seek(long o, SeekOrigin so) { throw new NotSupportedException(); }
            public override void SetLength(long v) { throw new NotSupportedException(); }
            public override void Write(byte[] b, int o, int c) { throw new NotSupportedException(); }
        }
    }

    internal static class Settings
    {
        private static readonly string Dir = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData), "MonMMO DarkGlass Patcher");
        private static readonly string FilePath = Path.Combine(Dir, "settings.ini");
        private static Dictionary<string, string> values;

        public static string Get(string key)
        {
            Load();
            string v;
            return values.TryGetValue(key, out v) ? v : null;
        }

        public static void Set(string key, string value)
        {
            Load();
            values[key] = value ?? "";
            try
            {
                Directory.CreateDirectory(Dir);
                File.WriteAllLines(FilePath, values.Select(kv => kv.Key + "=" + kv.Value).ToArray(), new UTF8Encoding(false));
            }
            catch (Exception) { }
        }

        private static void Load()
        {
            if (values != null) return;
            values = new Dictionary<string, string>();
            try
            {
                if (!File.Exists(FilePath)) return;
                foreach (string line in File.ReadAllLines(FilePath))
                {
                    int i = line.IndexOf('=');
                    if (i > 0) values[line.Substring(0, i)] = line.Substring(i + 1);
                }
            }
            catch (Exception) { }
        }
    }

    // ------------------------------------------------------------------ game client parts

    internal enum PartState { NotInstalled, Installed, UpdateReady, Partial }

    internal sealed class ClientPart
    {
        public string Id;
        public string Title;
        public string Description;
        public string[] Jars;
    }

    internal static class Client
    {
        public const string JarPrefix = "MonMMO-DarkGlass-";
        public const string SupportedVersion = "0.2.230";
        public const string PatchVersion = "1.9.2";
        public const string VersionFile = "MonMMO-DarkGlass.version";

        public static readonly ClientPart[] Parts =
        {
            new ClientPart
            {
                Id = "hud", Title = "Dark Glass HUD",
                Description = "Battle UI, Poke Mart, Link Party bar, Encounter Tracker and the glass skin.",
                Jars = new[] { "MonMMO-DarkGlass-Patch.jar" }
            },
            new ClientPart
            {
                Id = "titleart", Title = "Title screen backgrounds",
                Description = "Your custom title and login art, shown every boot.",
                Jars = new[] { "MonMMO-DarkGlass-TitleArt.jar" }
            },
            new ClientPart
            {
                Id = "minimap", Title = "HD Minimap",
                Description = "High resolution minimap with NPC, trainer and item markers.",
                Jars = new[] { "MonMMO-DarkGlass-Minimap1.jar", "MonMMO-DarkGlass-Minimap2.jar" }
            },
        };

        /// <summary>Stand-alone hot-fix jars from earlier builds, now folded into the HUD jar. Deleted on every classpath sync.</summary>
        public static readonly string[] ObsoleteJars = { "MonMMO-DarkGlass-MinimapFix.jar" };

        /// <summary>
        /// The crash reporter's entry point inside the HUD jar. While the HUD is installed MonMMO.cfg starts this
        /// class; it logs the game's output, runs the game's own main (passed as -Ddarkglass.main) and asks the
        /// player what they were doing when the game crashes. JVM crash files go to darkglass\crashes.
        /// </summary>
        public const string CrashMain = "com.monmmo.darkglass.CrashBoot";
        public const string GameMain = "com.monmmo.client.DesktopLauncherKt";
        private const string CrashMainOption = "java-options=-Ddarkglass.main=";
        private const string CrashErrorFileOption = "java-options=-XX:ErrorFile=$ROOTDIR\\darkglass\\crashes\\hs_err_pid%p.log";

        /// <summary>Every jar in classpath order (Dark Glass jars must come before the client's own).</summary>
        public static IEnumerable<string> AllJars { get { return Parts.SelectMany(p => p.Jars); } }

        public static string DetectInstallDir()
        {
            string saved = Settings.Get("gameDir");
            if (ResolveAppDir(saved) != null) return saved;
            string local = Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData);
            string desktop = Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory);
            string[] candidates =
            {
                LauncherGameDir(),
                Path.Combine(local, "MonMMO", "game", "MonMMO"),
                Path.Combine(local, "MonMMO", "game"),
                Path.Combine(local, "MonMMO"),
                Path.Combine(desktop, "MONMMO")
            };
            foreach (string c in candidates)
            {
                if (ResolveAppDir(c) != null) return c;
            }
            return null;
        }

        /// <summary>The game folder chosen in the official launcher (0.8.89 and newer, Settings), or null for the default one.</summary>
        private static string LauncherGameDir()
        {
            try
            {
                string f = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.ApplicationData), "MonMMO Launcher", "config.json");
                if (!File.Exists(f)) return null;
                Dictionary<string, object> d = new JavaScriptSerializer { MaxJsonLength = int.MaxValue }.Deserialize<Dictionary<string, object>>(File.ReadAllText(f, Encoding.UTF8));
                object v;
                return d != null && d.TryGetValue("gameDir", out v) && v is string && ((string)v).Length > 0 ? (string)v : null;
            }
            catch (Exception) { return null; }
        }

        public static string ResolveAppDir(string root)
        {
            if (string.IsNullOrWhiteSpace(root)) return null;
            string trimmed = root.Trim();
            foreach (string c in new[] { trimmed, Path.Combine(trimmed, "app"), Path.Combine(trimmed, "MonMMO", "app") })
            {
                if (File.Exists(Path.Combine(c, "MonMMO.cfg"))) return c;
            }
            return null;
        }

        /// <summary>game\MonMMO (holds app\, baked\, MonMMO.exe).</summary>
        public static string GameRoot(string appDir)
        {
            return Path.GetDirectoryName(appDir.TrimEnd(Path.DirectorySeparatorChar, Path.AltDirectorySeparatorChar));
        }

        public static string FindExe(string appDir)
        {
            if (appDir == null) return null;
            string exe = Path.Combine(GameRoot(appDir), "MonMMO.exe");
            return File.Exists(exe) ? exe : null;
        }

        public static bool IsRunning()
        {
            try { return Process.GetProcessesByName("MonMMO").Length > 0; }
            catch (Exception) { return false; }
        }

        private static List<string> CfgJars(string appDir)
        {
            List<string> found = new List<string>();
            foreach (string line in File.ReadAllLines(Path.Combine(appDir, "MonMMO.cfg"), Encoding.UTF8))
            {
                foreach (string jar in AllJars)
                {
                    if (line.IndexOf(jar, StringComparison.OrdinalIgnoreCase) >= 0) found.Add(jar);
                }
            }
            return found;
        }

        public static bool IsInstalled(string appDir, ClientPart part)
        {
            List<string> cfg = CfgJars(appDir);
            return part.Jars.All(j => cfg.Contains(j) && File.Exists(Path.Combine(appDir, j)));
        }

        public static PartState State(string appDir, ClientPart part)
        {
            List<string> cfg = CfgJars(appDir);
            int on = part.Jars.Count(j => cfg.Contains(j) && File.Exists(Path.Combine(appDir, j)));
            if (on == 0) return PartState.NotInstalled;
            if (on < part.Jars.Length) return PartState.Partial;
            if (part.Jars.All(Payload.Has))
            {
                try
                {
                    foreach (string j in part.Jars)
                    {
                        string installed = Path.Combine(appDir, j);
                        if (Payload.Hash(j) != Payload.HashFile(installed)) return PartState.UpdateReady;
                    }
                }
                catch (Exception) { }
            }
            return PartState.Installed;
        }

        public static bool HasPayload(ClientPart part)
        {
            return part.Jars.All(Payload.Has);
        }

        public static void Install(string appDir, ClientPart part, Action<string> log)
        {
            if (!File.Exists(Path.Combine(appDir, "client-" + SupportedVersion + ".jar")))
                throw new InvalidOperationException("This patch requires MonMMO client " + SupportedVersion + ". Update the game through the launcher first.");
            foreach (string jar in part.Jars)
            {
                long n = Payload.CopyTo(jar, Path.Combine(appDir, jar));
                log("Copied " + jar + " (" + (n / 1024) + " KB).");
            }
        }

        public static void Remove(string appDir, ClientPart part, Action<string> log)
        {
            foreach (string jar in part.Jars)
            {
                string p = Path.Combine(appDir, jar);
                if (File.Exists(p))
                {
                    File.Delete(p);
                    log("Removed " + jar + ".");
                }
            }
        }

        /// <summary>
        /// Rewrites MonMMO.cfg so exactly the Dark Glass jars that exist in app\ are on the classpath, in
        /// the right order, ahead of the client's jars. The untouched original is kept as MonMMO.cfg.bak.
        /// </summary>
        public static void SyncClasspath(string appDir, Action<string> log)
        {
            string cfgPath = Path.Combine(appDir, "MonMMO.cfg");
            string bakPath = Path.Combine(appDir, "MonMMO.cfg.bak");
            foreach (string jar in ObsoleteJars)
            {
                string p = Path.Combine(appDir, jar);
                if (File.Exists(p))
                {
                    File.Delete(p);
                    log("Removed the old " + jar + ".");
                }
            }
            string[] lines = File.ReadAllLines(cfgPath, Encoding.UTF8);
            List<string> clean = lines.Where(l => l.IndexOf(JarPrefix, StringComparison.OrdinalIgnoreCase) < 0).ToList();
            UnhookCrashReporter(clean);

            if (!File.Exists(bakPath))
            {
                File.WriteAllLines(bakPath, clean.ToArray(), new UTF8Encoding(false));
                log("Saved the original MonMMO.cfg as MonMMO.cfg.bak.");
            }

            List<string> wanted = AllJars.Where(j => File.Exists(Path.Combine(appDir, j)))
                                         .Select(j => "app.classpath=$APPDIR\\" + j).ToList();
            int at = clean.FindIndex(l => l.StartsWith("app.classpath=", StringComparison.OrdinalIgnoreCase));
            if (at < 0)
            {
                int app = clean.FindIndex(l => l.Trim().Equals("[Application]", StringComparison.OrdinalIgnoreCase));
                at = app < 0 ? 0 : app + 1;
            }
            clean.InsertRange(at, wanted);
            string hud = Path.Combine(appDir, "MonMMO-DarkGlass-Patch.jar");
            if (HasCrashReporter(hud))
            {
                HookCrashReporter(clean);
                log("The crash reporter starts with the game (logs in darkglass\\logs).");
            }
            File.WriteAllLines(cfgPath, clean.ToArray(), new UTF8Encoding(false));
            string versionPath = Path.Combine(appDir, VersionFile);
            if (File.Exists(Path.Combine(appDir, "MonMMO-DarkGlass-Patch.jar"))) File.WriteAllText(versionPath, PatchVersion + Environment.NewLine);
            else if (File.Exists(versionPath)) File.Delete(versionPath);
            log(wanted.Count == 0
                ? "MonMMO.cfg is back to the original classpath."
                : "MonMMO.cfg now loads " + wanted.Count + " Dark Glass jar(s).");
        }

        /// <summary>True when the HUD jar carries the crash reporter (older jars do not: never point the cfg at a missing class).</summary>
        private static bool HasCrashReporter(string jar)
        {
            if (!File.Exists(jar)) return false;
            try
            {
                using (ZipArchive z = ZipFile.OpenRead(jar))
                {
                    return z.GetEntry(CrashMain.Replace('.', '/') + ".class") != null;
                }
            }
            catch (Exception)
            {
                return false;
            }
        }

        /// <summary>Puts the game's own main class back and drops the crash reporter's java-options.</summary>
        private static void UnhookCrashReporter(List<string> cfg)
        {
            string realMain = null;
            foreach (string l in cfg)
            {
                if (l.StartsWith(CrashMainOption, StringComparison.OrdinalIgnoreCase)) realMain = l.Substring(CrashMainOption.Length).Trim();
            }
            cfg.RemoveAll(l => l.StartsWith(CrashMainOption, StringComparison.OrdinalIgnoreCase)
                            || l.Equals(CrashErrorFileOption, StringComparison.OrdinalIgnoreCase));
            int mi = cfg.FindIndex(l => l.StartsWith("app.mainclass=", StringComparison.OrdinalIgnoreCase));
            if (mi >= 0 && cfg[mi].Substring("app.mainclass=".Length).Trim() == CrashMain)
            {
                cfg[mi] = "app.mainclass=" + (string.IsNullOrEmpty(realMain) ? GameMain : realMain);
            }
        }

        /// <summary>Starts the game through the crash reporter (call on a cfg that UnhookCrashReporter cleaned).</summary>
        private static void HookCrashReporter(List<string> cfg)
        {
            int mi = cfg.FindIndex(l => l.StartsWith("app.mainclass=", StringComparison.OrdinalIgnoreCase));
            string realMain = mi >= 0 ? cfg[mi].Substring("app.mainclass=".Length).Trim() : GameMain;
            if (mi >= 0) cfg[mi] = "app.mainclass=" + CrashMain;
            else
            {
                int app = cfg.FindIndex(l => l.Trim().Equals("[Application]", StringComparison.OrdinalIgnoreCase));
                cfg.Insert(app < 0 ? 0 : app + 1, "app.mainclass=" + CrashMain);
            }
            int jo = cfg.FindIndex(l => l.Trim().Equals("[JavaOptions]", StringComparison.OrdinalIgnoreCase));
            if (jo < 0)
            {
                cfg.Add("");
                cfg.Add("[JavaOptions]");
                jo = cfg.Count - 1;
            }
            cfg.Insert(jo + 1, CrashMainOption + realMain);
            cfg.Insert(jo + 2, CrashErrorFileOption);
        }
    }

    // ------------------------------------------------------------------ launcher

    internal static class Launcher
    {
        public const string PayloadName = "monmmo-launcher-darkglass.exe";
        public const string PatchVersion = Client.PatchVersion;
        public const string UpdaterName = "DarkGlass-Updater.exe";
        /// <summary>--launcher-dir, for tests: only files in that folder are touched.</summary>
        private static readonly string TestDir = ArgValue("--launcher-dir");
        public static readonly string Dir = TestDir ?? Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData), "MonMMO Launcher");
        public static readonly string Original = Path.Combine(Dir, "monmmo-launcher.exe");
        public static readonly string DarkGlass = Path.Combine(Dir, PayloadName);
        public static readonly string Updater = Path.Combine(Dir, UpdaterName);
        public static readonly string Shortcut = Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory), "MonMMO Dark Glass.lnk");

        private static string ArgValue(string name)
        {
            string[] a = Environment.GetCommandLineArgs();
            for (int i = 1; i + 1 < a.Length; i++) if (a[i] == name) return Path.GetFullPath(a[i + 1]);
            return null;
        }

        /// <summary>
        /// Remembers that the player took the patch out on purpose, so the update checker does not mistake it for a game
        /// update that wiped the patch (which it repairs). Only for the player's own game folder, not for --dir copies.
        /// </summary>
        public static void MarkRemoved(string appDir, bool removed)
        {
            try
            {
                if (!Directory.Exists(Dir)) return;
                string own = Client.ResolveAppDir(Client.DetectInstallDir());
                if (TestDir == null && (own == null || !string.Equals(Path.GetFullPath(own), Path.GetFullPath(appDir), StringComparison.OrdinalIgnoreCase))) return;
                string f = Path.Combine(Dir, "darkglass", "patch-removed");
                if (removed)
                {
                    Directory.CreateDirectory(Path.GetDirectoryName(f));
                    File.WriteAllText(f, "The Dark Glass patch was removed with the patcher. Installing it deletes this file.");
                }
                else if (File.Exists(f)) File.Delete(f);
            }
            catch (Exception) { }
        }

        public static void MarkVersion()
        {
            try { if (File.Exists(Updater)) File.WriteAllText(Path.Combine(Dir, "version.txt"), PatchVersion, new UTF8Encoding(false)); }
            catch (Exception) { }
        }

        public static bool Found { get { return File.Exists(Original) || File.Exists(DarkGlass); } }
        public static bool Installed { get { return File.Exists(DarkGlass); } }

        public static PartState State()
        {
            if (!Installed) return PartState.NotInstalled;
            try
            {
                if (Payload.Has(PayloadName) && Payload.Hash(PayloadName) != Payload.HashFile(DarkGlass)) return PartState.UpdateReady;
            }
            catch (Exception) { }
            return PartState.Installed;
        }

        private static void CloseRunning(Action<string> log)
        {
            if (TestDir != null) return;
            foreach (string name in new[] { "monmmo-launcher", "monmmo-launcher-darkglass" })
            {
                foreach (Process p in Process.GetProcessesByName(name))
                {
                    try
                    {
                        p.Kill();
                        p.WaitForExit(5000);
                        log("Closed the running " + name + " (only one launcher may run at a time).");
                    }
                    catch (Exception) { }
                }
            }
        }

        [StructLayout(LayoutKind.Sequential)]
        private struct ProcessBasicInformation
        {
            public IntPtr ExitStatus, PebBaseAddress, AffinityMask, BasePriority, UniqueProcessId, InheritedFromUniqueProcessId;
        }

        [DllImport("ntdll.dll")]
        private static extern int NtQueryInformationProcess(IntPtr process, int infoClass, ref ProcessBasicInformation info, int size, out int returned);

        private static int ParentId()
        {
            try
            {
                ProcessBasicInformation pbi = new ProcessBasicInformation();
                int got;
                if (NtQueryInformationProcess(Process.GetCurrentProcess().Handle, 0, ref pbi, Marshal.SizeOf(pbi), out got) != 0) return -1;
                return pbi.InheritedFromUniqueProcessId.ToInt32();
            }
            catch (Exception) { return -1; }
        }

        /// <summary>
        /// Stops the old helper, which would otherwise hold the port (and stay the old version) until the next sign-in.
        /// The updater that runs this patcher is left alone: it finishes the update and hands over by itself.
        /// </summary>
        private static void StopOldHelpers(Action<string> log)
        {
            if (TestDir != null) return;
            int parent = ParentId();
            foreach (Process u in Process.GetProcessesByName("DarkGlass-Updater"))
            {
                try
                {
                    if (u.Id == parent) continue;
                    u.Kill();
                    u.WaitForExit(3000);
                    log("Stopped the previous launcher helper.");
                }
                catch (Exception) { }
            }
        }

        private static void StartHelper(Action<string> log)
        {
            if (TestDir != null) return;
            try
            {
                Process.Start(new ProcessStartInfo(Updater, "--serve") { WorkingDirectory = Dir, UseShellExecute = false, CreateNoWindow = true });
                log("Started the launcher helper.");
            }
            catch (Exception ex) { log("Note: could not start the launcher helper (" + ex.Message + ")."); }
        }

        /// <summary>shortcut: true/false = the player's choice in the wizard, null = silent install, keep the earlier choice.</summary>
        public static void Install(bool? shortcut, Action<string> log)
        {
            Directory.CreateDirectory(Dir);
            CloseRunning(log);
            long n = Payload.CopyTo(PayloadName, DarkGlass);
            log("Installed " + PayloadName + " (" + (n / (1024 * 1024)) + " MB) beside the original launcher, which is left untouched.");
            if (Payload.Has(UpdaterName))
            {
                try
                {
                    StopOldHelpers(log);
                    // A running updater (the shortcut's, or the autostarted one) cannot be overwritten but it can be renamed.
                    if (File.Exists(Updater))
                    {
                        try { File.Move(Updater, Updater + ".old" + DateTime.Now.Ticks); }
                        catch (Exception) { }
                    }
                    Payload.CopyTo(UpdaterName, Updater);
                    log("Installed Dark Glass update checker.");
                    SetAutostart(true, log);
                    StartHelper(log);
                }
                catch (Exception ex)
                {
                    log("Could not replace the update checker (" + ex.Message + "). Continuing; it will update next time.");
                }
            }
            MarkVersion();
            KeepPatcher(log);
            try
            {
                if (shortcut.HasValue) DarkGlassShared.Shortcuts.SetWanted(Dir, shortcut.Value);
                DarkGlassShared.Shortcuts.Point(Dir, DarkGlassShared.Shortcuts.Wanted(Dir), TestDir != null, log);
            }
            catch (Exception ex) { log("Note: the MonMMO shortcuts were not changed (" + ex.Message + ")."); }
            if (shortcut == true && TestDir == null)
            {
                try
                {
                    string updaterExe = Path.Combine(Dir, "DarkGlass-Updater.exe");
                    CreateShortcut(Shortcut, File.Exists(updaterExe) ? updaterExe : DarkGlass, Dir);
                    log("Created desktop shortcut \"MonMMO Dark Glass\".");
                }
                catch (Exception ex)
                {
                    log("Note: the launcher is installed, but the desktop shortcut could not be made (" + ex.Message + ").");
                }
            }
        }

        private const string RunKey = @"Software\Microsoft\Windows\CurrentVersion\Run";
        private const string RunValue = "MonMMO Dark Glass Bridge";

        /// <summary>Per-user autostart (HKCU Run) of the update checker's bridge, so the launcher's Mods and update buttons work however the launcher is opened. Removed again by Remove.</summary>
        public static void SetAutostart(bool on, Action<string> log)
        {
            if (TestDir != null) return;
            try
            {
                using (Microsoft.Win32.RegistryKey k = Microsoft.Win32.Registry.CurrentUser.CreateSubKey(RunKey))
                {
                    if (on) { k.SetValue(RunValue, "\"" + Updater + "\" --serve"); log("Start the launcher helper at sign-in (Run entry \"" + RunValue + "\")."); }
                    else if (k.GetValue(RunValue) != null) { k.DeleteValue(RunValue); log("Removed the launcher helper's sign-in entry."); }
                }
            }
            catch (Exception ex) { log("Note: could not change the sign-in entry (" + ex.Message + ")."); }
        }

        public static readonly string KeptPatcher = Path.Combine(Dir, "darkglass", "MonMMO-Patcher.exe");

        /// <summary>A copy of this patcher beside the launcher: the launcher's Mods page switches mods with it.</summary>
        private static void KeepPatcher(Action<string> log)
        {
            try
            {
                string self = Assembly.GetExecutingAssembly().Location;
                if (string.Equals(Path.GetFullPath(self), Path.GetFullPath(KeptPatcher), StringComparison.OrdinalIgnoreCase)) return;
                string dir = Path.GetDirectoryName(KeptPatcher), versionFile = Path.Combine(dir, "patcher.version");
                Directory.CreateDirectory(dir);
                // The updater reads patcher.version to know whether this copy is new enough. It may have just put this same file here.
                if (File.Exists(KeptPatcher) && File.Exists(versionFile) && File.ReadAllText(versionFile).Trim() == PatchVersion
                    && Payload.HashFile(KeptPatcher) == Payload.HashFile(self)) return;
                string tmp = KeptPatcher + ".tmp";
                File.Copy(self, tmp, true);
                if (File.Exists(KeptPatcher))
                {
                    string bak = KeptPatcher + ".bak";
                    if (File.Exists(bak)) File.Delete(bak);
                    File.Move(KeptPatcher, bak);
                }
                File.Move(tmp, KeptPatcher);
                File.WriteAllText(versionFile, PatchVersion, new UTF8Encoding(false));
                log("Kept a copy of the patcher for the launcher's Mods page.");
            }
            catch (Exception ex)
            {
                log("Note: the launcher's Mods page will not work (" + ex.Message + ").");
            }
        }

        public static void Remove(Action<string> log)
        {
            SetAutostart(false, log);
            CloseRunning(log);
            try { DarkGlassShared.Shortcuts.Point(Dir, false, TestDir != null, log); } catch (Exception ex) { log("Note: the MonMMO shortcuts were not changed back (" + ex.Message + ")."); }
            try { if (File.Exists(KeptPatcher)) File.Delete(KeptPatcher); } catch (Exception) { }
            if (File.Exists(Updater))
            {
                try { File.Delete(Updater); log("Removed the Dark Glass Updater."); } catch (Exception) { }
            }
            if (File.Exists(DarkGlass))
            {
                File.Delete(DarkGlass);
                log("Removed " + PayloadName + ". The original launcher is unchanged.");
            }
            StopOldHelpers(log);
            if (File.Exists(Updater)) { try { File.Delete(Updater); } catch (Exception) { try { File.Move(Updater, Updater + ".old" + DateTime.Now.Ticks); } catch (Exception) { } } }
            string versionFile = Path.Combine(Dir, "version.txt");
            if (File.Exists(versionFile)) File.Delete(versionFile);
            if (TestDir == null && File.Exists(Shortcut))
            {
                File.Delete(Shortcut);
                log("Removed the desktop shortcut.");
            }
        }

        private static void CreateShortcut(string lnk, string target, string workDir)
        {
            Type t = Type.GetTypeFromProgID("WScript.Shell");
            if (t == null) throw new InvalidOperationException("Windows Script Host is not available to make the shortcut.");
            object shell = Activator.CreateInstance(t);
            object sc = t.InvokeMember("CreateShortcut", BindingFlags.InvokeMethod, null, shell, new object[] { lnk });
            Type st = sc.GetType();
            st.InvokeMember("TargetPath", BindingFlags.SetProperty, null, sc, new object[] { target });
            st.InvokeMember("WorkingDirectory", BindingFlags.SetProperty, null, sc, new object[] { workDir });
            st.InvokeMember("IconLocation", BindingFlags.SetProperty, null, sc, new object[] { (File.Exists(DarkGlass) ? DarkGlass : target) + ",0" });
            st.InvokeMember("Description", BindingFlags.SetProperty, null, sc, new object[] { "MonMMO Launcher (Dark Glass)" });
            st.InvokeMember("Save", BindingFlags.InvokeMethod, null, sc, null);
            Marshal.FinalReleaseComObject(sc);
            Marshal.FinalReleaseComObject(shell);
        }

        public static void Start()
        {
            string exe = Installed ? DarkGlass : Original;
            if (File.Exists(exe)) Process.Start(new ProcessStartInfo(exe) { WorkingDirectory = Dir });
        }
    }

    // ------------------------------------------------------------------ mods

    internal sealed class ModPackage
    {
        public string Dir;
        public string ModName;
        public string BackupDir;
        public string IndexSha;
        /// <summary>Optional file beside the manifest with per-species fields to merge into the game's
        /// battle sprite index, so the mod works on any bake of the same game instead of one exact file.</summary>
        public string IndexPatch;
        /// <summary>Downloads its art at install time instead of carrying it (Moving Battlers).</summary>
        public bool Download;

        public string ReadText(string fileName)
        {
            if (BuiltIn)
            {
                using (Stream s = Assembly.GetExecutingAssembly().GetManifestResourceStream(Embedded + fileName))
                {
                    if (s == null) throw new FileNotFoundException("Missing built-in " + Embedded + fileName);
                    using (StreamReader r = new StreamReader(s, Encoding.UTF8)) return r.ReadToEnd();
                }
            }
            return File.ReadAllText(Path.Combine(Dir, fileName), Encoding.UTF8);
        }
        public List<string> Files = new List<string>();
        public string[] Zips;
        /// <summary>Resource prefix ("mods/hd-items/") when the package is built into the exe.</summary>
        public string Embedded;

        public bool BuiltIn { get { return Embedded != null; } }

        public ZipArchive OpenZip(string zip)
        {
            if (BuiltIn) return new ZipArchive(Assembly.GetExecutingAssembly().GetManifestResourceStream(zip), ZipArchiveMode.Read);
            return ZipFile.OpenRead(zip);
        }

        public bool IsHdItems { get { return BackupDir.IndexOf("hd-items", StringComparison.OrdinalIgnoreCase) >= 0; } }
        public bool IsBetterShiny { get { return BackupDir.IndexOf("shiny", StringComparison.OrdinalIgnoreCase) >= 0; } }

        public string DisplayName
        {
            get
            {
                if (Download) return MovingBattlers.Name;
                if (IsHdItems) return "HD Items";
                if (BackupDir.IndexOf("shiny", StringComparison.OrdinalIgnoreCase) >= 0) return "Better Shiny + aura";
                return ModName.EndsWith(".json", StringComparison.OrdinalIgnoreCase)
                    ? Path.GetFileNameWithoutExtension(ModName) : ModName;
            }
        }

        public string Summary
        {
            get
            {
                if (Download) return "Animated battle sprites for every Pok\u00e9mon, downloaded from PokeAPI on GitHub while installing (110-180 MB).";
                string what = IsHdItems ? Files.Count + " high resolution item icons"
                    : BackupDir.IndexOf("shiny", StringComparison.OrdinalIgnoreCase) >= 0 ? Files.Count + " shiny sprites with aura, battle and overworld"
                    : Files.Count + " files";
                return what + ". From " + ModName + (BuiltIn ? ", built into the patcher." : ", in " + Path.GetFileName(Dir.TrimEnd(Path.DirectorySeparatorChar)) + ".");
            }
        }

        public static ModPackage LoadEmbedded(string resource)
        {
            Assembly asm = Assembly.GetExecutingAssembly();
            string json;
            using (StreamReader r = new StreamReader(asm.GetManifestResourceStream(resource), Encoding.UTF8)) json = r.ReadToEnd();
            string prefix = resource.Substring(0, resource.LastIndexOf('/') + 1);
            ModPackage p = Parse(json, resource);
            p.Embedded = prefix;
            p.Dir = "built in";
            p.Zips = asm.GetManifestResourceNames().Where(n => n.StartsWith(prefix, StringComparison.Ordinal) && n.EndsWith(".zip", StringComparison.OrdinalIgnoreCase))
                        .OrderBy(n => n, StringComparer.OrdinalIgnoreCase).ToArray();
            return p;
        }

        public static ModPackage Load(string manifestPath)
        {
            ModPackage p = Parse(File.ReadAllText(manifestPath, Encoding.UTF8), manifestPath);
            p.Dir = Path.GetDirectoryName(manifestPath);
            p.Zips = Directory.GetFiles(p.Dir, "*.zip").OrderBy(z => z, StringComparer.OrdinalIgnoreCase).ToArray();
            return p;
        }

        private static ModPackage Parse(string json, string manifestPath)
        {
            Dictionary<string, object> m = new JavaScriptSerializer { MaxJsonLength = int.MaxValue }
                .Deserialize<Dictionary<string, object>>(json);
            ModPackage p = new ModPackage();
            p.ModName = m.ContainsKey("mod") ? Convert.ToString(m["mod"]) : Path.GetFileName(manifestPath);
            p.BackupDir = Convert.ToString(m["backupDir"]);
            p.IndexSha = m.ContainsKey("indexBaseSha256") ? Convert.ToString(m["indexBaseSha256"]) : null;
            p.IndexPatch = m.ContainsKey("indexPatch") ? Convert.ToString(m["indexPatch"]) : null;
            if (p.IndexPatch != null && (p.IndexPatch.Contains("/") || p.IndexPatch.Contains("\\") || p.IndexPatch.Contains("..")))
                throw new InvalidDataException("Bad indexPatch in " + manifestPath);
            foreach (object f in (IEnumerable)m["files"]) p.Files.Add(Convert.ToString(f));
            if (string.IsNullOrEmpty(p.BackupDir) || p.BackupDir.Contains("..") || Path.IsPathRooted(p.BackupDir))
                throw new InvalidDataException("Bad backupDir in " + manifestPath);
            return p;
        }
    }

    internal static class Mods
    {
        public const string BuiltInRoot = "<built in>";
        /// <summary>
        /// Moving Battlers is not in the wizard's list, as in the v1.7.x and v1.8.x releases: it rewrites the game's sprite
        /// index and has not been tried on the current client. Set to true to offer it again after testing.
        /// </summary>
        public static readonly bool OfferMovingBattlers = false;

        private static HashSet<string> ProtectedShinyFiles(string gameRoot, ModPackage package)
        {
            if (package.IsBetterShiny) return new HashSet<string>(StringComparer.OrdinalIgnoreCase);
            ModPackage shiny = Scan(DefaultRoots(), null).FirstOrDefault(p => p.IsBetterShiny && IsInstalled(gameRoot, p));
            return shiny == null ? new HashSet<string>(StringComparer.OrdinalIgnoreCase)
                : new HashSet<string>(shiny.Files, StringComparer.OrdinalIgnoreCase);
        }

        /// <summary>Where mods come from, first match per mod wins: a folder picked in the wizard, then the
        /// mods built into the exe, then a mods folder beside it, then the user's MODS\converted.</summary>
        public static IEnumerable<string> DefaultRoots()
        {
            string chosen = Settings.Get("modsDir");
            if (!string.IsNullOrEmpty(chosen)) yield return chosen;
            yield return BuiltInRoot;
            yield return Path.Combine(Payload.ExeDir, "mods");
            yield return Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.DesktopDirectory), "MonMMO 0.2.222 UI Source", "MODS", "converted");
        }

        public static bool HasBuiltIn()
        {
            return Assembly.GetExecutingAssembly().GetManifestResourceNames().Any(n => n.StartsWith("mods/", StringComparison.Ordinal));
        }

        /// <summary>Finds mod packages (folders with a *-manifest.json) up to two levels under each root.</summary>
        public static List<ModPackage> Scan(IEnumerable<string> roots, Action<string> warn)
        {
            Dictionary<string, ModPackage> byBackup = new Dictionary<string, ModPackage>(StringComparer.OrdinalIgnoreCase);
            HashSet<string> seen = new HashSet<string>(StringComparer.OrdinalIgnoreCase);
            foreach (string root in roots)
            {
                if (root == BuiltInRoot)
                {
                    foreach (string res in Assembly.GetExecutingAssembly().GetManifestResourceNames()
                                 .Where(n => n.StartsWith("mods/", StringComparison.Ordinal) && n.EndsWith("-manifest.json", StringComparison.Ordinal)))
                    {
                        try
                        {
                            ModPackage p = ModPackage.LoadEmbedded(res);
                            if (p.Zips.Length > 0 && !byBackup.ContainsKey(p.BackupDir)) byBackup[p.BackupDir] = p;
                        }
                        catch (Exception ex) { if (warn != null) warn("Skipped built-in " + res + ": " + ex.Message); }
                    }
                    if (OfferMovingBattlers && !byBackup.ContainsKey(MovingBattlers.BackupDir)) byBackup[MovingBattlers.BackupDir] = MovingBattlers.Package();
                    continue;
                }
                if (string.IsNullOrEmpty(root) || !Directory.Exists(root)) continue;
                List<string> dirs = new List<string> { root };
                try
                {
                    foreach (string d1 in Directory.GetDirectories(root))
                    {
                        dirs.Add(d1);
                        dirs.AddRange(Directory.GetDirectories(d1));
                    }
                }
                catch (Exception) { }
                foreach (string d in dirs)
                {
                    string[] manifests;
                    try { manifests = Directory.GetFiles(d, "*-manifest.json"); }
                    catch (Exception) { continue; }
                    foreach (string mf in manifests)
                    {
                        if (!seen.Add(Path.GetFullPath(mf))) continue;
                        try
                        {
                            ModPackage p = Load(mf);
                            if (p.Zips.Length == 0) continue;
                            if (!byBackup.ContainsKey(p.BackupDir)) byBackup[p.BackupDir] = p;
                        }
                        catch (Exception ex) { if (warn != null) warn("Skipped " + mf + ": " + ex.Message); }
                    }
                }
            }
            return byBackup.Values.OrderBy(p => p.DisplayName).ToList();
        }

        private static ModPackage Load(string mf) { return ModPackage.Load(mf); }

        public static string Baked(string gameRoot) { return Path.Combine(gameRoot, "baked"); }

        /// <summary>The backup the first, one-off HD items script made (baked\ui\icons\item.before-hd).</summary>
        public static string LegacyHdBackup(string gameRoot)
        {
            return Path.Combine(Baked(gameRoot), "ui", "icons", "item.before-hd");
        }

        public static bool IsInstalled(string gameRoot, ModPackage p)
        {
            return Directory.Exists(Path.Combine(gameRoot, p.BackupDir)) || (p.IsHdItems && Directory.Exists(LegacyHdBackup(gameRoot)));
        }

        public static bool IsLegacy(string gameRoot, ModPackage p)
        {
            return p.IsHdItems && Directory.Exists(LegacyHdBackup(gameRoot)) && !Directory.Exists(Path.Combine(gameRoot, p.BackupDir));
        }

        private static string Rel(string rel) { return rel.Replace('/', Path.DirectorySeparatorChar); }

        private static string Sha256(string path)
        {
            using (SHA256 s = SHA256.Create())
            using (FileStream fs = File.OpenRead(path))
            {
                return BitConverter.ToString(s.ComputeHash(fs)).Replace("-", "").ToLowerInvariant();
            }
        }

        internal static List<string> ReadAdded(string bak)
        {
            string f = Path.Combine(bak, "added.txt");
            return File.Exists(f) ? File.ReadAllLines(f).Where(l => l.Length > 0).ToList() : new List<string>();
        }

        /// <summary>
        /// Moves the old HD items script's backup (Install-HD-Items.bat: replaced icons saved as
        /// item.before-hd\<id>.png, added icons marked by an empty <id>.new) into this package's backup
        /// layout, so the normal undo restores it.
        /// </summary>
        private static void AdoptLegacyHd(string gameRoot, ModPackage p, Action<string> log)
        {
            string legacy = LegacyHdBackup(gameRoot);
            if (!Directory.Exists(legacy)) return;
            string bak = Path.Combine(gameRoot, p.BackupDir);
            string bakItems = Path.Combine(bak, "ui", "icons", "item");
            Directory.CreateDirectory(bakItems);
            List<string> added = ReadAdded(bak);
            int moved = 0, marked = 0;
            foreach (string f in Directory.GetFiles(legacy, "*.png"))
            {
                string dst = Path.Combine(bakItems, Path.GetFileName(f));
                string rel = "ui/icons/item/" + Path.GetFileName(f);
                if (File.Exists(dst) || added.Contains(rel)) continue;
                File.Copy(f, dst);
                moved++;
            }
            foreach (string f in Directory.GetFiles(legacy, "*.new"))
            {
                string rel = "ui/icons/item/" + Path.GetFileNameWithoutExtension(f) + ".png";
                if (File.Exists(Path.Combine(bakItems, Path.GetFileNameWithoutExtension(f) + ".png")) || added.Contains(rel)) continue;
                added.Add(rel);
                marked++;
            }
            File.WriteAllLines(Path.Combine(bak, "added.txt"), added.ToArray());
            Directory.Delete(legacy, true);
            log("Took over the old HD Items backup (" + moved + " original icons, " + marked + " added) so it can be undone from here.");
        }

        public static void Install(string gameRoot, ModPackage p, Action<string> log, Action<int> progress)
        {
            if (p.Download) { MovingBattlers.Install(gameRoot, log, progress); return; }
            string baked = Baked(gameRoot);
            string bak = Path.Combine(gameRoot, p.BackupDir);
            string index = Path.Combine(baked, "ui", "battle", "species", "index.json");
            if (!File.Exists(index)) throw new InvalidOperationException("MonMMO game data not found at " + baked);

            bool mergeBattleIndex = false;
            const string IndexRel = "ui/battle/species/index.json";
            string mergedIndex = null;
            if (p.IndexPatch != null)
            {
                mergedIndex = MergeIndex(p, File.ReadAllText(index, Encoding.UTF8), log);
            }
            else if (!string.IsNullOrEmpty(p.IndexSha))
            {
                string indexBak = Path.Combine(bak, "ui", "battle", "species", "index.json");
                bool already = File.Exists(indexBak) && Sha256(indexBak) == p.IndexSha;
                if (Sha256(index) != p.IndexSha && !already)
                {
                    mergeBattleIndex = true;
                }
            }

            if (p.IsHdItems) AdoptLegacyHd(gameRoot, p, log);

            Directory.CreateDirectory(bak);
            List<string> added = ReadAdded(bak);
            HashSet<string> protectedFiles = ProtectedShinyFiles(gameRoot, p);
            HashSet<string> wanted = new HashSet<string>(p.Files, StringComparer.OrdinalIgnoreCase);
            List<ZipArchive> zips = new List<ZipArchive>();
            int n = 0, backedUp = 0;
            try
            {
                Dictionary<string, ZipArchiveEntry> entries = new Dictionary<string, ZipArchiveEntry>(StringComparer.OrdinalIgnoreCase);
                foreach (string z in p.Zips)
                {
                    ZipArchive za = p.OpenZip(z);
                    zips.Add(za);
                    foreach (ZipArchiveEntry e in za.Entries)
                    {
                        if (wanted.Contains(e.FullName)) entries[e.FullName] = e;
                    }
                }
                int i = 0;
                foreach (string rel in p.Files)
                {
                    i++;
                    if (i % 50 == 0) progress(i * 100 / p.Files.Count);
                    if (protectedFiles.Contains(rel)) continue;
                    ZipArchiveEntry entry;
                    if (mergedIndex != null && string.Equals(rel, IndexRel, StringComparison.OrdinalIgnoreCase)) continue;
                    if (!entries.TryGetValue(rel, out entry)) continue;
                    if (rel.Contains("..")) continue;
                    string dst = Path.Combine(baked, Rel(rel));
                    string b = Path.Combine(bak, Rel(rel));
                    if (File.Exists(dst))
                    {
                        if (!File.Exists(b) && !added.Contains(rel))
                        {
                            Directory.CreateDirectory(Path.GetDirectoryName(b));
                            File.Copy(dst, b);
                            backedUp++;
                        }
                    }
                    else if (!added.Contains(rel))
                    {
                        added.Add(rel);
                    }
                    if (mergeBattleIndex && rel.Equals("ui/battle/species/index.json", StringComparison.OrdinalIgnoreCase))
                    {
                        string liveJson = File.ReadAllText(dst, Encoding.UTF8);
                        if (!File.Exists(b) || !liveJson.Contains("\"shinyAuraMod\""))
                        {
                            Directory.CreateDirectory(Path.GetDirectoryName(b));
                            File.Copy(dst, b, true);
                            backedUp++;
                        }
                        string modJson;
                        using (StreamReader sr = new StreamReader(entry.Open(), Encoding.UTF8)) modJson = sr.ReadToEnd();
                        MergeBattleSpeciesIndex(dst, liveJson, modJson);
                        log(p.DisplayName + ": merged shiny animations into current battle sprite index.");
                        n++;
                        continue;
                    }
                    Directory.CreateDirectory(Path.GetDirectoryName(dst));
                    entry.ExtractToFile(dst, true);
                    n++;
                }
            }
            finally
            {
                foreach (ZipArchive za in zips) za.Dispose();
                File.WriteAllLines(Path.Combine(bak, "added.txt"), added.ToArray());
            }
            if (mergedIndex != null)
            {
                string b = Path.Combine(bak, Rel(IndexRel));
                if (!File.Exists(b))
                {
                    Directory.CreateDirectory(Path.GetDirectoryName(b));
                    File.Copy(index, b);
                    backedUp++;
                }
                File.WriteAllText(index, mergedIndex, new UTF8Encoding(false));
                n++;
            }
            progress(100);
            log(p.DisplayName + ": installed " + n + " files, " + backedUp + " originals backed up to " + p.BackupDir + ".");
        }

        private static void MergeBattleSpeciesIndex(string dstPath, string liveJson, string modJson)
        {
            var js = new JavaScriptSerializer { MaxJsonLength = int.MaxValue };
            var liveRoot = js.Deserialize<Dictionary<string, object>>(liveJson);
            var modRoot = js.Deserialize<Dictionary<string, object>>(modJson);
            if (liveRoot == null || modRoot == null) return;
            object modFlag;
            if (modRoot.TryGetValue("shinyAuraMod", out modFlag))
            {
                liveRoot["shinyAuraMod"] = modFlag;
            }
            string[] sections = new[] { "sprites", "femaleSprites" };
            string[] keys = new[] { "shinyAnim", "backShinyAnim", "backAnim" };
            foreach (string sec in sections)
            {
                object liveSecObj, modSecObj;
                if (!liveRoot.TryGetValue(sec, out liveSecObj) || !modRoot.TryGetValue(sec, out modSecObj)) continue;
                var liveSec = liveSecObj as Dictionary<string, object>;
                var modSec = modSecObj as Dictionary<string, object>;
                if (liveSec == null || modSec == null) continue;
                foreach (var kv in modSec)
                {
                    object liveEntObj;
                    if (!liveSec.TryGetValue(kv.Key, out liveEntObj)) continue;
                    var liveEnt = liveEntObj as Dictionary<string, object>;
                    var modEnt = kv.Value as Dictionary<string, object>;
                    if (liveEnt == null || modEnt == null) continue;
                    foreach (string k in keys)
                    {
                        object v;
                        if (modEnt.TryGetValue(k, out v))
                        {
                            liveEnt[k] = v;
                        }
                    }
                }
            }
            File.WriteAllText(dstPath, js.Serialize(liveRoot), Encoding.UTF8);
        }

        /// <summary>
        /// Adds the package's per-species fields (shinyAnim, backShinyAnim, and one-cell idle strips the
        /// client needs before it plays a shiny strip) to the game's current sprite index. Fields listed in
        /// the patch's "ifMissing" are only added where the record has none, so another mod's animation
        /// (or this mod's own earlier install) is kept. Works the same on a fresh bake, a re-bake, a
        /// re-install and an upgrade. If too few species match, this is a different game version and
        /// nothing is changed.
        /// </summary>
        private static string MergeIndex(ModPackage p, string currentJson, Action<string> log)
        {
            JavaScriptSerializer js = new JavaScriptSerializer { MaxJsonLength = int.MaxValue, RecursionLimit = 512 };
            Dictionary<string, object> cur = js.Deserialize<Dictionary<string, object>>(currentJson);
            Dictionary<string, object> patch = js.Deserialize<Dictionary<string, object>>(p.ReadText(p.IndexPatch));
            HashSet<string> ifMissing = new HashSet<string>(StringComparer.Ordinal);
            object im;
            if (patch.TryGetValue("ifMissing", out im) && im is IEnumerable)
                foreach (object f in (IEnumerable)im) ifMissing.Add(Convert.ToString(f));
            int total = 0, applied = 0;
            foreach (string table in new[] { "sprites", "femaleSprites" })
            {
                object po;
                if (!patch.TryGetValue(table, out po)) continue;
                Dictionary<string, object> ptable = po as Dictionary<string, object>;
                if (ptable == null) continue;
                total += ptable.Count;
                object co;
                Dictionary<string, object> ctable = cur.TryGetValue(table, out co) ? co as Dictionary<string, object> : null;
                if (ctable == null) continue;
                foreach (KeyValuePair<string, object> kv in ptable)
                {
                    object ro;
                    Dictionary<string, object> rec = ctable.TryGetValue(kv.Key, out ro) ? ro as Dictionary<string, object> : null;
                    Dictionary<string, object> fields = kv.Value as Dictionary<string, object>;
                    if (rec == null || fields == null) continue;
                    // first patch format: the value is the shinyAnim record itself
                    if (fields.ContainsKey("file")) fields = new Dictionary<string, object> { { "shinyAnim", kv.Value } };
                    foreach (KeyValuePair<string, object> f in fields)
                    {
                        if (ifMissing.Contains(f.Key) && rec.ContainsKey(f.Key) && rec[f.Key] != null) continue;
                        rec[f.Key] = f.Value;
                    }
                    applied++;
                }
            }
            if (total == 0 || applied * 10 < total * 9)
            {
                throw new InvalidOperationException(p.DisplayName + ": only " + applied + " of " + total + " species in this game's sprite index match the mod, " +
                    "so this looks like a different game version. Nothing was changed. Convert the .mod again for this version.");
            }
            object marker;
            if (patch.TryGetValue("shinyAuraMod", out marker) && marker != null) cur["shinyAuraMod"] = marker;
            log(p.DisplayName + ": added shiny animations to " + applied + " of " + total + " species in the game's sprite index.");
            return js.Serialize(cur);
        }

        public static void Uninstall(string gameRoot, ModPackage p, Action<string> log)
        {
            if (p.Download) { MovingBattlers.Uninstall(gameRoot, log); return; }
            UninstallPackage(gameRoot, p, log);
            // a restored index may predate Moving Battlers: put its animations back in
            MovingBattlers.ReapplyIfInstalled(gameRoot, log);
        }

        private static void UninstallPackage(string gameRoot, ModPackage p, Action<string> log)
        {
            if (IsLegacy(gameRoot, p)) AdoptLegacyHd(gameRoot, p, log);
            string baked = Baked(gameRoot);
            string bak = Path.Combine(gameRoot, p.BackupDir);
            if (!Directory.Exists(bak))
            {
                log(p.DisplayName + ": no backup found, nothing to undo.");
                return;
            }
            int removed = 0, restored = 0;
            HashSet<string> protectedFiles = ProtectedShinyFiles(gameRoot, p);
            foreach (string rel in ReadAdded(bak))
            {
                if (protectedFiles.Contains(rel.Replace('\\', '/'))) continue;
                if (rel.Contains("..")) continue;
                string f = Path.Combine(baked, Rel(rel));
                if (File.Exists(f)) { File.Delete(f); removed++; }
            }
            File.Delete(Path.Combine(bak, "added.txt"));
            string root = Path.GetFullPath(bak).TrimEnd(Path.DirectorySeparatorChar) + Path.DirectorySeparatorChar;
            foreach (string f in Directory.GetFiles(bak, "*", SearchOption.AllDirectories))
            {
                string rel = Path.GetFullPath(f).Substring(root.Length);
                if (protectedFiles.Contains(rel.Replace('\\', '/'))) continue;
                string dst = Path.Combine(baked, rel);
                Directory.CreateDirectory(Path.GetDirectoryName(dst));
                File.Copy(f, dst, true);
                restored++;
            }
            Directory.Delete(bak, true);
            log(p.DisplayName + ": restored " + restored + " original files and removed " + removed + " added ones.");
        }
    }

    // ------------------------------------------------------------------ wizard

    internal sealed class Step
    {
        public string Name;
        public Action<Action<string>, Action<int>> Run;
    }

    public sealed class WizardForm : Form
    {
        private enum Page { Welcome, Client, Mods, Progress }

        private Page page;
        private readonly Image art;
        private string gameDir;

        private readonly Label lblTitle = new Label();
        private readonly Label lblSub = new Label();
        private readonly GlassButton btnBack = new GlassButton("Go Back", false);
        private readonly GlassButton btnNext = new GlassButton("Start Patch", true);
        private readonly GlassButton btnExtra = new GlassButton("Launch MonMMO", false);

        private readonly List<Control> welcome = new List<Control>();
        private readonly List<Control> client = new List<Control>();
        private readonly List<Control> mods = new List<Control>();
        private readonly List<Control> progress = new List<Control>();

        // welcome
        private ChoiceCard cardClient, cardMods;
        private Label lblGame, lblLauncher;
        private GlassButton btnChangeGame;

        // client page
        private OptionRow rClientInstall, rClientRestore;
        private readonly Dictionary<ClientPart, OptionRow> partRows = new Dictionary<ClientPart, OptionRow>();
        private OptionRow rowLauncher, rowShortcut;

        // mods page
        private OptionRow rModInstall, rModUninstall;
        private readonly List<OptionRow> modRows = new List<OptionRow>();
        private Label lblModsEmpty, lblModsDir;
        private GlassButton btnModsDir;
        private List<ModPackage> packages = new List<ModPackage>();

        // progress page
        private GlassProgress bar;
        private TextBox txtLog;
        private Label lblStep;
        private bool running;
        private Page cameFrom;

        public WizardForm(string initialDir)
        {
            Text = "The MonMMO Patcher";
            ClientSize = new Size(780, 600);
            FormBorderStyle = FormBorderStyle.FixedSingle;
            MaximizeBox = false;
            StartPosition = FormStartPosition.CenterScreen;
            BackColor = Theme.Ink;
            ForeColor = Theme.Text;
            Font = Theme.Body;
            DoubleBuffered = true;
            try { Icon = Icon.ExtractAssociatedIcon(Assembly.GetExecutingAssembly().Location); } catch (Exception) { }

            using (Stream s = Assembly.GetExecutingAssembly().GetManifestResourceStream("wizard-bg.jpg"))
            {
                if (s != null) art = Image.FromStream(new MemoryStream(ReadAll(s)));
            }
            if (art == null)
            {
                string f = Payload.FindFile("wizard-bg.jpg");
                if (f != null) art = Image.FromFile(f);
            }

            gameDir = Client.ResolveAppDir(initialDir) != null ? initialDir : Client.DetectInstallDir();

            Header(lblTitle, Theme.Title, Theme.Text, new Rectangle(36, 26, 700, 40));
            Header(lblSub, Theme.Subtitle, Theme.Muted, new Rectangle(38, 66, 700, 24));

            btnBack.Bounds = new Rectangle(30, ClientSize.Height - 60, 140, 44);
            btnNext.Bounds = new Rectangle(ClientSize.Width - 200, ClientSize.Height - 60, 170, 44);
            btnExtra.Bounds = new Rectangle(ClientSize.Width - 360, ClientSize.Height - 60, 150, 44);
            btnBack.Click += OnBack;
            btnNext.Click += OnNext;
            btnExtra.Click += (s, e) => LaunchGame();
            Controls.Add(btnBack);
            Controls.Add(btnNext);
            Controls.Add(btnExtra);

            BuildWelcome();
            BuildClient();
            BuildMods();
            BuildProgress();
            ShowPage(Page.Welcome);
        }

        private static byte[] ReadAll(Stream s)
        {
            using (MemoryStream ms = new MemoryStream()) { s.CopyTo(ms); return ms.ToArray(); }
        }

        protected override void OnHandleCreated(EventArgs e)
        {
            base.OnHandleCreated(e);
            try
            {
                int on = 1;
                DwmSetWindowAttribute(Handle, 20, ref on, 4); // dark title bar on Windows 10/11
            }
            catch (Exception) { }
        }

        [DllImport("dwmapi.dll")]
        private static extern int DwmSetWindowAttribute(IntPtr hwnd, int attr, ref int value, int size);

        private Label Header(Label l, Font f, Color c, Rectangle r)
        {
            l.Font = f;
            l.ForeColor = c;
            l.BackColor = Color.Transparent;
            l.Bounds = r;
            l.AutoSize = false;
            l.UseMnemonic = false;
            Controls.Add(l);
            return l;
        }

        private Label Text_(List<Control> pageList, string text, Font f, Color c, Rectangle r)
        {
            Label l = new Label { Text = text, Font = f, ForeColor = c, BackColor = Color.Transparent, Bounds = r, AutoSize = false, UseMnemonic = false };
            Controls.Add(l);
            pageList.Add(l);
            return l;
        }

        private T Add<T>(List<Control> pageList, T c) where T : Control
        {
            Controls.Add(c);
            pageList.Add(c);
            return c;
        }

        private Rectangle Panel { get { return new Rectangle(24, 104, ClientSize.Width - 48, ClientSize.Height - 104 - 80); } }

        protected override void OnPaintBackground(PaintEventArgs e)
        {
            Graphics g = e.Graphics;
            Theme.Prepare(g);
            Rectangle all = ClientRectangle;
            if (art != null)
            {
                float scale = Math.Max((float)all.Width / art.Width, (float)all.Height / art.Height);
                float w = art.Width * scale, h = art.Height * scale;
                g.InterpolationMode = InterpolationMode.HighQualityBicubic;
                g.DrawImage(art, (all.Width - w) / 2, (all.Height - h) / 2, w, h);
                using (LinearGradientBrush shade = new LinearGradientBrush(all, Color.FromArgb(236, 8, 10, 18), Color.FromArgb(150, 8, 10, 18), 0f))
                {
                    g.FillRectangle(shade, all);
                }
            }
            else
            {
                using (LinearGradientBrush bg = new LinearGradientBrush(all, Color.FromArgb(12, 15, 28), Color.FromArgb(22, 28, 52), 60f))
                {
                    g.FillRectangle(bg, all);
                }
                using (GraphicsPath glow = new GraphicsPath())
                {
                    glow.AddEllipse(all.Width - 360, -220, 640, 520);
                    using (PathGradientBrush pg = new PathGradientBrush(glow) { CenterColor = Color.FromArgb(60, Theme.Cyan2), SurroundColors = new[] { Color.FromArgb(0, Theme.Cyan2) } })
                    {
                        g.FillPath(pg, glow);
                    }
                }
            }

            // bottom bar
            Rectangle barRect = new Rectangle(0, all.Height - 76, all.Width, 76);
            using (SolidBrush b = new SolidBrush(Color.FromArgb(150, 6, 8, 14))) g.FillRectangle(b, barRect);
            using (Pen p = new Pen(Theme.Line)) g.DrawLine(p, 0, barRect.Y, all.Width, barRect.Y);

            // accent under the title
            using (LinearGradientBrush acc = new LinearGradientBrush(new Rectangle(38, 94, 160, 2), Theme.Cyan, Color.FromArgb(0, Theme.Cyan), 0f))
            {
                g.FillRectangle(acc, 38, 94, 160, 2);
            }

            if (page != Page.Welcome)
            {
                RectangleF r = Panel;
                using (GraphicsPath p = Theme.Round(r, 14))
                using (SolidBrush b = new SolidBrush(Theme.Glass))
                using (Pen pen = new Pen(Theme.Line))
                {
                    g.FillPath(b, p);
                    g.DrawPath(pen, p);
                }
            }
        }

        // ---------------- pages

        private void BuildWelcome()
        {
            cardClient = Add(welcome, new ChoiceCard
            {
                Title = "Launcher & Client Patch",
                Description = "Dark Glass HUD, battle UI and Poke Mart, HD minimap, title backgrounds, and the restyled launcher with a working Remember Me.",
                Icon = Glyph.Patch,
                Bounds = new Rectangle(28, 116, ClientSize.Width - 56, 160)
            });
            cardMods = Add(welcome, new ChoiceCard
            {
                Title = "Install Mods",
                Description = "Add converted mods, including Gen. 8 Style Icons, HD Items and Better Shiny. Replaced files are backed up and can be undone.",
                Icon = Glyph.Mods,
                Bounds = new Rectangle(28, 284, ClientSize.Width - 56, 160)
            });
            cardClient.Click += (s, e) => ShowPage(Page.Client);
            cardMods.Click += (s, e) => ShowPage(Page.Mods);

            lblGame = Text_(welcome, "", Theme.Small, Theme.Muted, new Rectangle(40, 466, ClientSize.Width - 200, 20));
            lblLauncher = Text_(welcome, "", Theme.Small, Theme.Muted, new Rectangle(40, 486, ClientSize.Width - 200, 20));
            btnChangeGame = Add(welcome, new GlassButton("Change folder", false) { Bounds = new Rectangle(ClientSize.Width - 170, 462, 140, 42) });
            btnChangeGame.Click += (s, e) => PickGameDir();
        }

        private void BuildClient()
        {
            Rectangle p = Panel;
            int x = p.X + 16, w = p.Width - 32, y = p.Y + 14;
            Text_(client, "WHAT TO DO", Theme.Section, Theme.Cyan, new Rectangle(x + 4, y, 200, 16));
            y += 20;
            rClientInstall = Add(client, new OptionRow { Radio = true, Group = "client", Compact = true, Title = "Install / Update", Bounds = new Rectangle(x, y, 200, 38) });
            rClientRestore = Add(client, new OptionRow { Radio = true, Group = "client", Compact = true, Title = "Restore originals", Bounds = new Rectangle(x + 212, y, 200, 38) });
            rClientInstall.CheckedChanged += (s, e) => RefreshClient();
            y += 52;

            Text_(client, "GAME CLIENT", Theme.Section, Theme.Cyan, new Rectangle(x + 4, y, 200, 16));
            y += 18;
            foreach (ClientPart part in Client.Parts)
            {
                OptionRow row = Add(client, new OptionRow { Title = part.Title, Description = part.Description, Bounds = new Rectangle(x, y, w, 52), Tag2 = part });
                row.CheckedChanged += (s, e) => UpdateButtons();
                partRows[part] = row;
                y += 54;
            }
            y += 6;
            Text_(client, "LAUNCHER", Theme.Section, Theme.Cyan, new Rectangle(x + 4, y, 200, 16));
            y += 18;
            rowLauncher = Add(client, new OptionRow
            {
                Title = "Dark Glass Launcher",
                Description = "Restyled launcher with art backgrounds and a working Remember Me. Installed beside the original.",
                Bounds = new Rectangle(x, y, w, 52)
            });
            rowLauncher.CheckedChanged += (s, e) => { rowShortcut.Enabled = rowLauncher.Checked && rClientInstall.Checked; UpdateButtons(); };
            y += 50;
            rowShortcut = Add(client, new OptionRow { Title = "Open Dark Glass from the MonMMO shortcuts", Bounds = new Rectangle(x + 30, y, 420, 30) });
        }

        private void BuildMods()
        {
            Rectangle p = Panel;
            int x = p.X + 16, w = p.Width - 32, y = p.Y + 14;
            Text_(mods, "WHAT TO DO", Theme.Section, Theme.Cyan, new Rectangle(x + 4, y, 200, 16));
            y += 20;
            rModInstall = Add(mods, new OptionRow { Radio = true, Group = "mods", Compact = true, Title = "Install", Bounds = new Rectangle(x, y, 200, 38) });
            rModUninstall = Add(mods, new OptionRow { Radio = true, Group = "mods", Compact = true, Title = "Uninstall", Bounds = new Rectangle(x + 212, y, 200, 38) });
            rModInstall.CheckedChanged += (s, e) => RefreshMods(false);
            y += 52;
            Text_(mods, "MODS FOUND", Theme.Section, Theme.Cyan, new Rectangle(x + 4, y, 200, 16));
            lblModsEmpty = Text_(mods, "No converted mods found yet. Choose the folder that holds them (each mod is a *-manifest.json with its .zip files), " +
                "for example MODS\\converted.", Theme.Body, Theme.Muted, new Rectangle(x + 4, y + 26, w - 8, 60));

            int by = p.Bottom - 54;
            lblModsDir = Text_(mods, "", Theme.Small, Theme.Muted, new Rectangle(x + 4, by + 2, w - 170, 36));
            btnModsDir = Add(mods, new GlassButton("Mods folder...", false) { Bounds = new Rectangle(p.Right - 172, by - 2, 156, 42) });
            btnModsDir.Click += (s, e) => PickModsDir();
        }

        private void BuildProgress()
        {
            Rectangle p = Panel;
            lblStep = Text_(progress, "", Theme.RowTitle, Theme.Text, new Rectangle(p.X + 20, p.Y + 18, p.Width - 40, 22));
            bar = Add(progress, new GlassProgress { Bounds = new Rectangle(p.X + 20, p.Y + 46, p.Width - 40, 14) });
            txtLog = Add(progress, new TextBox
            {
                Multiline = true,
                ReadOnly = true,
                ScrollBars = ScrollBars.Vertical,
                BorderStyle = BorderStyle.None,
                BackColor = Color.FromArgb(12, 14, 22),
                ForeColor = Color.FromArgb(196, 206, 232),
                Font = Theme.Mono,
                Bounds = new Rectangle(p.X + 20, p.Y + 76, p.Width - 40, p.Height - 96)
            });
        }

        private void ShowPage(Page next)
        {
            page = next;
            foreach (Control c in welcome) c.Visible = next == Page.Welcome;
            foreach (Control c in client) c.Visible = next == Page.Client;
            foreach (Control c in mods) c.Visible = next == Page.Mods;
            foreach (Control c in progress) c.Visible = next == Page.Progress;
            btnExtra.Visible = false;

            switch (next)
            {
                case Page.Welcome:
                    lblTitle.Text = "Welcome to The MonMMO Patcher";
                    lblSub.Text = "What would you like to do?";
                    btnBack.Text = "Exit";
                    btnBack.Enabled = true;
                    btnNext.Visible = false;
                    RefreshWelcome();
                    break;
                case Page.Client:
                    lblTitle.Text = "Launcher & Client Patch";
                    lblSub.Text = "Choose what to install. Originals are backed up first and can be restored any time.";
                    btnBack.Text = "Go Back";
                    btnNext.Visible = true;
                    if (!rClientInstall.Checked && !rClientRestore.Checked) rClientInstall.Checked = true;
                    RefreshClient();
                    break;
                case Page.Mods:
                    lblTitle.Text = "Install Mods";
                    lblSub.Text = "Pick the mods to add. Replaced game files are backed up first and can be undone.";
                    btnBack.Text = "Go Back";
                    btnNext.Visible = true;
                    if (!rModInstall.Checked && !rModUninstall.Checked) rModInstall.Checked = true;
                    RefreshMods(true);
                    break;
                case Page.Progress:
                    btnBack.Text = "Back to Start";
                    btnNext.Visible = true;
                    btnNext.Text = "Close";
                    break;
            }
            Invalidate(true);
        }

        private string AppDir { get { return Client.ResolveAppDir(gameDir); } }

        private void RefreshWelcome()
        {
            string app = AppDir;
            if (app == null)
            {
                lblGame.Text = "Game: not found. Choose your MonMMO folder (the one with MonMMO.exe).";
                lblGame.ForeColor = Theme.Bad;
            }
            else
            {
                int on = Client.Parts.Count(pt => Client.IsInstalled(app, pt));
                lblGame.Text = "Game: " + Client.GameRoot(app) + "   (" + (on == 0 ? "not patched" : on + " of " + Client.Parts.Length + " patch parts active") + ")";
                lblGame.ForeColor = on == 0 ? Theme.Muted : Theme.Ok;
            }
            lblLauncher.Text = Launcher.Found
                ? "Launcher: " + Launcher.Dir + (Launcher.Installed ? "   (Dark Glass installed)" : "")
                : "Launcher: not found (install the MonMMO Launcher first to use the Dark Glass launcher)";
            lblLauncher.ForeColor = Launcher.Installed ? Theme.Ok : Theme.Muted;
            cardClient.Enabled = true;
            cardMods.Enabled = true;
            cardClient.Footer = app == null ? "Pick the game folder first" : null;
            cardMods.Footer = null;
            cardClient.Invalidate();
        }

        private static string StateText(PartState s, out Color c)
        {
            switch (s)
            {
                case PartState.Installed: c = Theme.Ok; return "Installed";
                case PartState.UpdateReady: c = Theme.Warn; return "Update ready";
                case PartState.Partial: c = Theme.Warn; return "Partly installed";
                default: c = Theme.Dim; return "Not installed";
            }
        }

        private void RefreshClient()
        {
            string app = AppDir;
            bool install = rClientInstall.Checked;
            foreach (KeyValuePair<ClientPart, OptionRow> kv in partRows)
            {
                OptionRow row = kv.Value;
                if (app == null)
                {
                    row.Status = "Game not found";
                    row.StatusColor = Theme.Bad;
                    row.Enabled = false;
                    row.Checked = false;
                    continue;
                }
                PartState s = Client.State(app, kv.Key);
                Color c;
                row.Status = StateText(s, out c);
                row.StatusColor = c;
                bool hasPayload = Client.HasPayload(kv.Key);
                if (install && !hasPayload)
                {
                    row.Status = "Not in this patcher";
                    row.StatusColor = Theme.Dim;
                }
                row.Enabled = install ? hasPayload : s != PartState.NotInstalled;
                row.Checked = row.Enabled;
                row.Invalidate();
            }

            {
                PartState s = Launcher.State();
                Color c;
                rowLauncher.Status = StateText(s, out c);
                rowLauncher.StatusColor = c;
                bool has = Payload.Has(Launcher.PayloadName);
                if (!Launcher.Found) { rowLauncher.Status = "Launcher not found"; rowLauncher.StatusColor = Theme.Bad; }
                else if (install && !has) { rowLauncher.Status = "Not in this patcher"; rowLauncher.StatusColor = Theme.Dim; }
                rowLauncher.Enabled = Launcher.Found && (install ? has : Launcher.Installed);
                rowLauncher.Checked = rowLauncher.Enabled;
                rowShortcut.Title = install ? "Open Dark Glass from the MonMMO shortcuts" : "Also remove the desktop shortcut";
                rowShortcut.Visible = page == Page.Client && install;
                rowShortcut.Enabled = rowLauncher.Checked;
                rowShortcut.Checked = install && (!Launcher.Installed || DarkGlassShared.Shortcuts.Wanted(Launcher.Dir));
                rowLauncher.Invalidate();
            }
            UpdateButtons();
        }

        private void RefreshMods(bool rescan)
        {
            string app = AppDir;
            if (rescan)
            {
                foreach (OptionRow r in modRows) { Controls.Remove(r); mods.Remove(r); r.Dispose(); }
                modRows.Clear();
                packages = Mods.Scan(Mods.DefaultRoots(), null);
                Rectangle p = Panel;
                int y = p.Y + 104;
                foreach (ModPackage pkg in packages.Take(4))
                {
                    OptionRow row = Add(mods, new OptionRow
                    {
                        Title = pkg.DisplayName,
                        Description = pkg.Summary,
                        Bounds = new Rectangle(p.X + 16, y, p.Width - 32, 56),
                        Tag2 = pkg
                    });
                    row.CheckedChanged += (s, e) => UpdateButtons();
                    modRows.Add(row);
                    y += 58;
                }
                foreach (OptionRow r in modRows) r.Visible = page == Page.Mods;
            }
            lblModsEmpty.Visible = page == Page.Mods && modRows.Count == 0;
            lblModsDir.Text = "Looking in: " + string.Join("  |  ", Mods.DefaultRoots().Where(r => r == Mods.BuiltInRoot ? Mods.HasBuiltIn() : Directory.Exists(r))
                .Select(r => r == Mods.BuiltInRoot ? "built into the patcher" : r).DefaultIfEmpty("(no mods folder yet)").ToArray());

            bool install = rModInstall.Checked;
            string gameRoot = app == null ? null : Client.GameRoot(app);
            foreach (OptionRow row in modRows)
            {
                ModPackage pkg = (ModPackage)row.Tag2;
                if (gameRoot == null)
                {
                    row.Status = "Game not found"; row.StatusColor = Theme.Bad; row.Enabled = false; row.Checked = false;
                    continue;
                }
                bool on = Mods.IsInstalled(gameRoot, pkg);
                row.Status = on ? (Mods.IsLegacy(gameRoot, pkg) ? "Installed (old script)" : "Installed") : "Not installed";
                row.StatusColor = on ? Theme.Ok : Theme.Dim;
                row.Enabled = install || on;
                row.Checked = install ? !on : on;
                row.Invalidate();
            }
            UpdateButtons();
        }

        private void UpdateButtons()
        {
            if (page == Page.Client)
            {
                bool install = rClientInstall.Checked;
                btnNext.Text = install ? "Start Patch" : "Restore Selected";
                btnNext.Enabled = partRows.Values.Any(r => r.Checked && r.Enabled) || (rowLauncher.Checked && rowLauncher.Enabled);
                if (rowShortcut != null) rowShortcut.Enabled = rowLauncher.Checked && install;
            }
            else if (page == Page.Mods)
            {
                btnNext.Text = rModInstall.Checked ? "Install Mods" : "Uninstall Selected";
                btnNext.Enabled = modRows.Any(r => r.Checked && r.Enabled);
            }
        }

        // ---------------- actions

        private void PickGameDir()
        {
            using (FolderBrowserDialog dlg = new FolderBrowserDialog())
            {
                dlg.Description = "Select the MonMMO game folder (the one with MonMMO.exe and the app folder)";
                if (!string.IsNullOrEmpty(gameDir) && Directory.Exists(gameDir)) dlg.SelectedPath = gameDir;
                if (dlg.ShowDialog(this) != DialogResult.OK) return;
                if (Client.ResolveAppDir(dlg.SelectedPath) == null)
                {
                    MessageBox.Show(this, "MonMMO.cfg was not found in that folder or its app subfolder.", "The MonMMO Patcher", MessageBoxButtons.OK, MessageBoxIcon.Warning);
                    return;
                }
                gameDir = dlg.SelectedPath;
                Settings.Set("gameDir", gameDir);
                RefreshWelcome();
            }
        }

        private void PickModsDir()
        {
            using (FolderBrowserDialog dlg = new FolderBrowserDialog())
            {
                dlg.Description = "Select the folder that holds your converted mods (for example MODS\\converted)";
                string cur = Settings.Get("modsDir");
                if (!string.IsNullOrEmpty(cur) && Directory.Exists(cur)) dlg.SelectedPath = cur;
                if (dlg.ShowDialog(this) != DialogResult.OK) return;
                Settings.Set("modsDir", dlg.SelectedPath);
                RefreshMods(true);
            }
        }

        private void OnBack(object sender, EventArgs e)
        {
            if (running) return;
            if (page == Page.Welcome) Close();
            else ShowPage(Page.Welcome);
        }

        private void OnNext(object sender, EventArgs e)
        {
            if (running) return;
            if (page == Page.Progress) { Close(); return; }
            if (Client.IsRunning())
            {
                MessageBox.Show(this, "MonMMO is running. Close the game first, then press Start again.", "The MonMMO Patcher", MessageBoxButtons.OK, MessageBoxIcon.Information);
                return;
            }
            List<Step> steps = page == Page.Client ? ClientSteps() : ModSteps();
            if (steps.Count == 0) return;
            cameFrom = page;
            Run(steps);
        }

        private List<Step> ClientSteps()
        {
            List<Step> steps = new List<Step>();
            string app = AppDir;
            bool install = rClientInstall.Checked;
            List<ClientPart> chosen = partRows.Where(kv => kv.Value.Checked && kv.Value.Enabled).Select(kv => kv.Key).ToList();
            if (app != null && chosen.Count > 0)
            {
                foreach (ClientPart part in chosen)
                {
                    ClientPart pt = part;
                    steps.Add(new Step
                    {
                        Name = (install ? "Installing " : "Removing ") + pt.Title,
                        Run = (log, prog) => { if (install) Client.Install(app, pt, log); else Client.Remove(app, pt, log); }
                    });
                }
                steps.Add(new Step { Name = "Updating MonMMO.cfg", Run = (log, prog) => FinishClient(app, log) });
            }
            if (rowLauncher.Checked && rowLauncher.Enabled)
            {
                bool shortcut = rowShortcut.Checked;
                steps.Add(new Step
                {
                    Name = install ? "Installing the Dark Glass Launcher" : "Removing the Dark Glass Launcher",
                    Run = (log, prog) => { if (install) Launcher.Install(shortcut, log); else Launcher.Remove(log); }
                });
            }
            return steps;
        }

        /// <summary>After the jars were copied or deleted: the cfg, and whether the patch is out on purpose.</summary>
        private static void FinishClient(string app, Action<string> log)
        {
            Client.SyncClasspath(app, log);
            Launcher.MarkRemoved(app, !File.Exists(Path.Combine(app, "MonMMO-DarkGlass-Patch.jar")));
        }

        private List<Step> ModSteps()
        {
            List<Step> steps = new List<Step>();
            string app = AppDir;
            if (app == null) return steps;
            string gameRoot = Client.GameRoot(app);
            bool install = rModInstall.Checked;
            IEnumerable<OptionRow> chosen = modRows.Where(r => r.Checked && r.Enabled)
                .OrderBy(r => ((ModPackage)r.Tag2).IsBetterShiny ? (install ? 1 : 0) : (install ? 0 : 1));
            foreach (OptionRow row in chosen)
            {
                ModPackage pkg = (ModPackage)row.Tag2;
                steps.Add(new Step
                {
                    Name = (install ? "Installing " : "Uninstalling ") + pkg.DisplayName,
                    Run = (log, prog) => { if (install) Mods.Install(gameRoot, pkg, log, prog); else Mods.Uninstall(gameRoot, pkg, log); }
                });
            }
            return steps;
        }

        private void Log(string msg)
        {
            if (InvokeRequired) { BeginInvoke(new Action<string>(Log), msg); return; }
            txtLog.AppendText("[" + DateTime.Now.ToString("HH:mm:ss") + "] " + msg + Environment.NewLine);
        }

        private void Ui(Action a)
        {
            if (InvokeRequired) BeginInvoke(a); else a();
        }

        private void Run(List<Step> steps)
        {
            running = true;
            txtLog.Clear();
            bar.Value = 0;
            bar.Failed = false;
            lblTitle.Text = cameFrom == Page.Mods ? "Working on your mods" : "Patching MonMMO";
            lblSub.Text = "Keep the game and launcher closed until this finishes.";
            ShowPage(Page.Progress);
            btnBack.Enabled = false;
            btnNext.Enabled = false;

            Thread t = new Thread(() =>
            {
                int failed = 0;
                for (int i = 0; i < steps.Count; i++)
                {
                    Step s = steps[i];
                    int baseP = i * 100 / steps.Count, span = 100 / steps.Count;
                    Ui(() => { lblStep.Text = s.Name + "..."; bar.Value = baseP; });
                    Log(s.Name + "...");
                    try
                    {
                        s.Run(Log, pct => Ui(() => bar.Value = baseP + span * pct / 100));
                    }
                    catch (Exception ex)
                    {
                        failed++;
                        Log("ERROR: " + ex.Message);
                    }
                }
                Ui(() =>
                {
                    running = false;
                    bar.Value = 100;
                    bar.Failed = failed > 0;
                    lblTitle.Text = failed == 0 ? "All done" : "Finished with problems";
                    lblSub.Text = failed == 0
                        ? "Everything you picked is in place. Originals are backed up."
                        : failed + " step(s) failed and were left unchanged. See the log below.";
                    lblStep.Text = failed == 0 ? "Done." : "Done, with errors.";
                    lblStep.ForeColor = failed == 0 ? Theme.Ok : Theme.Bad;
                    btnBack.Enabled = true;
                    btnNext.Enabled = true;
                    btnExtra.Visible = true;
                    btnExtra.Text = Launcher.Installed ? "Open Launcher" : "Launch MonMMO";
                    btnExtra.Enabled = Launcher.Found || Client.FindExe(AppDir) != null;
                    Log(failed == 0 ? "Finished." : "Finished with " + failed + " error(s).");
                    Invalidate(true);
                });
            }) { IsBackground = true };
            t.Start();
        }

        private void LaunchGame()
        {
            if (Launcher.Found) { Launcher.Start(); return; }
            string exe = Client.FindExe(AppDir);
            if (exe != null) Process.Start(new ProcessStartInfo(exe) { WorkingDirectory = Path.GetDirectoryName(exe) });
        }

        protected override void OnFormClosing(FormClosingEventArgs e)
        {
            if (running) e.Cancel = true;
            base.OnFormClosing(e);
        }

        // ---------------- preview screenshots (used by the build to check the look)

        internal void Preview(string pageName, bool restore)
        {
            Page target = pageName == "client" ? Page.Client : pageName == "mods" ? Page.Mods : pageName == "progress" ? Page.Progress : Page.Welcome;
            if (target == Page.Progress)
            {
                cameFrom = Page.Client;
                ShowPage(Page.Progress);
                lblTitle.Text = "All done";
                lblSub.Text = "Everything you picked is in place. Originals are backed up.";
                lblStep.Text = "Done.";
                lblStep.ForeColor = Theme.Ok;
                bar.Value = 100;
                btnExtra.Visible = true;
                btnExtra.Text = "Open Launcher";
                foreach (string l in new[] { "Installing Dark Glass HUD...", "Copied MonMMO-DarkGlass-Patch.jar (690 KB).", "Installing HD Minimap...",
                    "Copied MonMMO-DarkGlass-Minimap1.jar (22710 KB).", "Copied MonMMO-DarkGlass-Minimap2.jar (22220 KB).", "Updating MonMMO.cfg...",
                    "MonMMO.cfg now loads 4 Dark Glass jar(s).", "Installing the Dark Glass Launcher...",
                    "Installed monmmo-launcher-darkglass.exe (26 MB) beside the original launcher, which is left untouched.", "Finished." })
                    Log(l);
                return;
            }
            ShowPage(target);
            if (restore && target == Page.Client) rClientRestore.Checked = true;
            if (restore && target == Page.Mods) rModUninstall.Checked = true;
        }

        // ---------------- entry

        /// <summary>The launcher's Mods page (through the Dark Glass Updater) lists and switches mods with this.</summary>
        private static int ModsCli(string appDir, string mode, string id, string state)
        {
            Console.SetOut(new StreamWriter(Console.OpenStandardOutput(), new UTF8Encoding(false)) { AutoFlush = true });
            string root = Client.GameRoot(appDir);
            List<ModPackage> all = Mods.Scan(Mods.DefaultRoots(), null);
            if (mode == "--mods-json")
            {
                var list = all.Select(p => new Dictionary<string, object>
                {
                    { "id", p.BackupDir }, { "name", p.DisplayName }, { "summary", p.Summary },
                    { "installed", Mods.IsInstalled(root, p) }, { "download", p.Download }
                }).ToList();
                Console.Out.Write(new JavaScriptSerializer().Serialize(list));
                Console.Out.Flush();
                return 0;
            }
            ModPackage pkg = all.FirstOrDefault(p => string.Equals(p.BackupDir, id, StringComparison.OrdinalIgnoreCase));
            if (pkg == null) { Console.Error.WriteLine("No mod " + id); return 1; }
            if (Client.IsRunning()) { Console.Error.WriteLine("Close MonMMO first."); return 2; }
            try
            {
                if (state == "on") Mods.Install(root, pkg, Console.WriteLine, pct => Console.WriteLine("progress " + pct));
                else Mods.Uninstall(root, pkg, Console.WriteLine);
                return 0;
            }
            catch (Exception ex) { Console.Error.WriteLine(ex.Message); return 1; }
        }

        private static bool IsElevated()
        {
            try { return new WindowsPrincipal(WindowsIdentity.GetCurrent()).IsInRole(WindowsBuiltInRole.Administrator); }
            catch (Exception) { return true; }
        }

        [STAThread]
        public static int Main(string[] args)
        {
            string mode = null, dirArg = null, shotPage = null, shotOut = null, modDir = null, modId = null, modState = null;
            bool shotRestore = false;
            for (int i = 0; i < args.Length; i++)
            {
                if (args[i] == "--install") mode = "install";
                else if (args[i] == "--restore") mode = "restore";
                else if (args[i] == "--dir" && i + 1 < args.Length) dirArg = args[++i];
                else if (args[i] == "--shot" && i + 2 < args.Length) { shotPage = args[++i]; shotOut = args[++i]; }
                else if (args[i] == "--shot-restore") shotRestore = true;
                else if ((args[i] == "--mod-install" || args[i] == "--mod-uninstall") && i + 1 < args.Length) { mode = args[i]; modDir = args[++i]; }
                else if (args[i] == "--launcher-install" || args[i] == "--launcher-remove") mode = args[i];
                else if (args[i] == "--mods-json") mode = args[i];
                else if (args[i] == "--mod-set" && i + 2 < args.Length) { mode = args[i]; modId = args[++i]; modState = args[++i]; }
            }

            // Opened by hand: ask for administrator rights (the game may be in a protected folder). Started with a switch by the
            // update checker or the launcher: never ask, or they fail with "The requested operation requires elevation".
            // The exe's manifest stays asInvoker. When the player says no, carry on without.
            if (mode == null && shotPage == null && !IsElevated())
            {
                try
                {
                    string self = Assembly.GetExecutingAssembly().Location;
                    Process.Start(new ProcessStartInfo(self, dirArg == null ? "" : "--dir \"" + dirArg.TrimEnd('\\') + "\"")
                        { UseShellExecute = true, Verb = "runas", WorkingDirectory = Path.GetDirectoryName(self) });
                    return 0;
                }
                catch (Exception) { }
            }

            if (mode == "--launcher-install") { Launcher.Install(null, Console.WriteLine); return 0; }
            if (mode == "--launcher-remove") { Launcher.Remove(Console.WriteLine); return 0; }

            if (mode != null)
            {
                string target = dirArg ?? Client.DetectInstallDir();
                string appDir = Client.ResolveAppDir(target);
                if (appDir == null)
                {
                    Console.Error.WriteLine("MonMMO.cfg not found in: " + (target ?? "<none>"));
                    return 1;
                }
                if (mode == "--mods-json" || mode == "--mod-set") return ModsCli(appDir, mode, modId, modState);
                if (modDir != null)
                {
                    string only = null;   // "<built in>:Moving Battlers" picks one by name
                    if (modDir.StartsWith(Mods.BuiltInRoot + ":", StringComparison.Ordinal)) { only = modDir.Substring(Mods.BuiltInRoot.Length + 1); modDir = Mods.BuiltInRoot; }
                    List<ModPackage> found = Mods.Scan(new[] { modDir }, Console.Error.WriteLine);
                    if (only != null) found = found.Where(f => string.Equals(f.DisplayName, only, StringComparison.OrdinalIgnoreCase)).ToList();
                    if (mode == "--mod-uninstall") found.Reverse();
                    if (found.Count == 0) { Console.Error.WriteLine("No mod package (*-manifest.json + .zip) in " + modDir); return 1; }
                    int errors = 0;
                    foreach (ModPackage p in found)
                    {
                        try
                        {
                            if (mode == "--mod-install") Mods.Install(Client.GameRoot(appDir), p, Console.WriteLine, pct => { });
                            else Mods.Uninstall(Client.GameRoot(appDir), p, Console.WriteLine);
                        }
                        catch (Exception ex) { Console.Error.WriteLine("ERROR: " + ex.Message); errors++; }
                    }
                    return errors == 0 ? 0 : 1;
                }
                try
                {
                    foreach (ClientPart part in Client.Parts)
                    {
                        if (mode == "restore") Client.Remove(appDir, part, Console.WriteLine);
                        else if (Client.HasPayload(part)) Client.Install(appDir, part, Console.WriteLine);
                    }
                    FinishClient(appDir, Console.WriteLine);
                    return 0;
                }
                catch (Exception ex)
                {
                    // No crash window: the update checker reads the exit code.
                    Console.Error.WriteLine("ERROR: " + ex.Message);
                    return 3;
                }
            }

            Application.EnableVisualStyles();
            Application.SetCompatibleTextRenderingDefault(false);
            WizardForm form = new WizardForm(dirArg);
            if (shotPage != null)
            {
                form.Shown += (s, e) =>
                {
                    form.Preview(shotPage, shotRestore);
                    System.Windows.Forms.Timer timer = new System.Windows.Forms.Timer { Interval = 1500 };
                    timer.Tick += (s2, e2) =>
                    {
                        timer.Stop();
                        using (Bitmap bmp = new Bitmap(form.ClientSize.Width, form.ClientSize.Height))
                        {
                            using (Graphics g = Graphics.FromImage(bmp))
                            {
                                g.CopyFromScreen(form.PointToScreen(Point.Empty), Point.Empty, form.ClientSize);
                            }
                            bmp.Save(shotOut, System.Drawing.Imaging.ImageFormat.Png);
                        }
                        form.Close();
                    };
                    timer.Start();
                };
            }
            Application.Run(form);
            return 0;
        }
    }
}
