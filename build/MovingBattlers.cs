// Moving Battlers: animated battle sprites for every Pokemon, downloaded at install time.
//
// Nothing of the art is in this exe or in the repository. On the player's PC the installer
// downloads Black/White-style animated GIFs from PokeAPI/sprites (pinned commit, raw GitHub URLs),
// cuts them into the frame sheets the client plays (z/b/d: `anim` / `backAnim` / `shinyAnim` /
// `backShinyAnim` records, and `<dex>-front-anim.json` for species without an index record) and
// merges them into the game's current battle sprite index. C# port of
// build/mods/convert_animated_battlers.py.
//
// Interplay with other mods (all decided per field, from each field's `src`):
//   * HD 3D Battle Sprites (src hd3d): records it owns are left alone, it stays on top.
//   * Better Shiny + aura (src pokemmo-mod): its shiny strips are kept; ours fill in only where a
//     record has none (and are then only downloaded where needed).
//   * Uninstall removes only fields that are still ours (src pokeapi-bw) and puts back what was
//     there before, so it works in any order. When another mod's uninstall restores an older index,
//     Mods.Uninstall calls ReapplyIfInstalled so these animations come back.

using System;
using System.Collections;
using System.Collections.Generic;
using System.Drawing;
using System.Drawing.Imaging;
using System.IO;
using System.IO.Compression;
using System.Linq;
using System.Net;
using System.Runtime.InteropServices;
using System.Security.Cryptography;
using System.Text;
using System.Threading;
using System.Web.Script.Serialization;

namespace MonMMOPatcher
{
    internal static class MovingBattlers
    {
        public const string BackupDir = "baked.before-moving-battlers";
        public const string Name = "Moving Battlers";
        public const string Src = "pokeapi-bw";
        public const string Commit = "d7b009d97244ac1454f6ef44ed808ad5b9f8edab";
        public const string BaseUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/" + Commit +
                                      "/sprites/pokemon/versions/generation-v/black-white/animated/";
        private const string Tag = "pkbw";
        private const string IndexRel = "ui/battle/species/index.json";
        private const string AppliedFile = "applied-fields.json";
        private const string PriorFile = "prior-fields.json";
        private static readonly string[] KeepFrom = { "pokemmo-mod", "hd3d" };
        private const int MaxTex = 4096;
        private const int DerivedMax = 1025;
        private static readonly Dictionary<int, string> Alias = new Dictionary<int, string> { { 716, "716-active" } };

        public static ModPackage Package()
        {
            ModPackage p = new ModPackage();
            p.ModName = Name;
            p.BackupDir = BackupDir;
            p.Download = true;
            p.Dir = "download";
            p.Zips = new string[0];
            return p;
        }

        public static string CacheDir
        {
            get
            {
                string env = Environment.GetEnvironmentVariable("MONMMO_MB_CACHE");
                if (!string.IsNullOrEmpty(env)) return env;
                return Path.Combine(Environment.GetFolderPath(Environment.SpecialFolder.LocalApplicationData),
                    "MonMMO-DarkGlass", "moving-battlers-cache", Commit.Substring(0, 8));
            }
        }

        // ------------------------------------------------------------ plan

        private sealed class Job
        {
            public string Table, Key, Field, Gif, OutFile;   // index record job
            public bool Pad80;
            public int Derived;                              // > 0: derived front, dex
            public string ShinyGif;                          // derived only
        }

        private static JavaScriptSerializer Json()
        {
            return new JavaScriptSerializer { MaxJsonLength = int.MaxValue, RecursionLimit = 512 };
        }

        private static string GifName(int dex)
        {
            string a;
            return Alias.TryGetValue(dex, out a) ? a : dex.ToString();
        }

        private static string SrcOf(Dictionary<string, object> rec, string field)
        {
            object v;
            if (rec == null || !rec.TryGetValue(field, out v)) return null;
            Dictionary<string, object> d = v as Dictionary<string, object>;
            object s;
            return d != null && d.TryGetValue("src", out s) ? Convert.ToString(s) : null;
        }

        private static List<Job> Plan(string speciesDir, Dictionary<string, object> index, HashSet<string> ours)
        {
            List<Job> jobs = new List<Job>();
            foreach (string table in new[] { "sprites", "femaleSprites" })
            {
                object to;
                Dictionary<string, object> t = index.TryGetValue(table, out to) ? to as Dictionary<string, object> : null;
                if (t == null) continue;
                string fem = table == "femaleSprites" ? "female/" : "";
                foreach (KeyValuePair<string, object> kv in t)
                {
                    int dex;
                    if (!int.TryParse(kv.Key, out dex) || dex < 1 || dex > 649) continue;
                    Dictionary<string, object> rec = kv.Value as Dictionary<string, object>;
                    if (rec == null) continue;
                    string stem = rec.ContainsKey("stem") ? Convert.ToString(rec["stem"]) : dex + "-front";
                    string backStem = rec.ContainsKey("backStem") ? Convert.ToString(rec["backStem"]) : dex + "-back";
                    bool frontBw = rec.ContainsKey("src") && Convert.ToString(rec["src"]) == "bw";
                    foreach (bool back in new[] { false, true })
                    {
                        string idle = back ? "backAnim" : "anim", shiny = back ? "backShinyAnim" : "shinyAnim";
                        if (Array.IndexOf(KeepFrom, SrcOf(rec, idle)) >= 0) continue;   // HD pack owns it
                        string side = back ? "back/" : "", s = back ? backStem : stem;
                        bool pad = !back && !frontBw;
                        jobs.Add(new Job { Table = table, Key = kv.Key, Field = idle, Gif = side + fem + GifName(dex) + ".gif",
                                           OutFile = s + "-anim-" + Tag + ".png", Pad80 = pad });
                        if (Array.IndexOf(KeepFrom, SrcOf(rec, shiny)) >= 0) continue;  // Better Shiny's aura stays
                        jobs.Add(new Job { Table = table, Key = kv.Key, Field = shiny, Gif = side + "shiny/" + fem + GifName(dex) + ".gif",
                                           OutFile = s + "-anim-" + Tag + "-shiny.png", Pad80 = pad });
                    }
                }
            }
            HashSet<int> missing = new HashSet<int>();
            object mo;
            if (index.TryGetValue("missing", out mo) && mo is IEnumerable)
                foreach (object o in (IEnumerable)mo) { int d; if (int.TryParse(Convert.ToString(o), out d)) missing.Add(d); }
            Dictionary<string, object> sprites = index.ContainsKey("sprites") ? index["sprites"] as Dictionary<string, object> : null;
            for (int dex = 650; dex <= DerivedMax; dex++)
            {
                if (sprites != null && sprites.ContainsKey(dex.ToString())) continue;
                if (!missing.Contains(dex) && !File.Exists(Path.Combine(speciesDir, dex + "-front.png"))) continue;
                string side = "ui/battle/species/" + dex + "-front-anim.json";
                if (File.Exists(Path.Combine(speciesDir, dex + "-front-anim.json")) && !ours.Contains(side)) continue;
                jobs.Add(new Job { Derived = dex, Gif = GifName(dex) + ".gif", ShinyGif = "shiny/" + GifName(dex) + ".gif" });
            }
            return jobs;
        }

        // ------------------------------------------------------------ download

        /// <summary>Fetches every GIF the plan needs into the cache (resumes: files already there are
        /// kept). Missing files on the server (404) are skipped. Throws a readable error when offline.</summary>
        private static HashSet<string> Download(List<string> names, Action<string> log, Action<int> progress)
        {
            try { ServicePointManager.SecurityProtocol |= (SecurityProtocolType)3072; } catch (Exception) { }   // TLS 1.2
            ServicePointManager.DefaultConnectionLimit = Math.Max(ServicePointManager.DefaultConnectionLimit, 16);
            string cache = CacheDir;
            Directory.CreateDirectory(cache);
            HashSet<string> missing = new HashSet<string>(StringComparer.OrdinalIgnoreCase);
            string missFile = Path.Combine(cache, "missing.txt");
            if (File.Exists(missFile)) foreach (string l in File.ReadAllLines(missFile)) missing.Add(l);
            List<string> todo = names.Where(n => !missing.Contains(n) && !File.Exists(Path.Combine(cache, n.Replace('/', '\\')))).Distinct().ToList();
            int have = names.Distinct().Count() - todo.Count;
            if (todo.Count == 0) { log(Name + ": all " + have + " sprite files already downloaded."); return missing; }
            log(Name + ": downloading " + todo.Count + " sprite files from PokeAPI (github.com/PokeAPI/sprites)" +
                (have > 0 ? ", " + have + " already here from an earlier try" : "") + "...");

            // one probe first, so "no internet" is one clear message instead of thousands of failures
            Fetch(todo[0], cache, missing, true);
            int done = 1, failed = 0;
            long bytes = 0;
            Exception last = null;
            object gate = new object();
            Queue<string> q = new Queue<string>(todo.Skip(1));
            DateTime t0 = DateTime.UtcNow;
            Thread[] workers = new Thread[8];
            for (int w = 0; w < workers.Length; w++)
            {
                workers[w] = new Thread(() =>
                {
                    while (true)
                    {
                        string n;
                        lock (gate) { if (q.Count == 0) return; n = q.Dequeue(); }
                        try
                        {
                            long b = Fetch(n, cache, missing, false);
                            lock (gate) { bytes += b; }
                        }
                        catch (Exception ex) { lock (gate) { failed++; last = ex; } }
                        int d;
                        lock (gate) { d = ++done; }
                        if (d % 40 == 0)
                        {
                            progress(d * 60 / todo.Count);
                            double s = (DateTime.UtcNow - t0).TotalSeconds;
                            if (d % 400 == 0) log(Name + ": " + d + " of " + todo.Count + " downloaded (" + (bytes / 1048576) + " MB, " + (int)s + " s)");
                        }
                    }
                }) { IsBackground = true };
                workers[w].Start();
            }
            foreach (Thread th in workers) th.Join();
            lock (gate) { File.WriteAllLines(missFile, missing.ToArray()); }
            if (failed > 0)
                throw new InvalidOperationException(Name + ": " + failed + " of " + todo.Count + " downloads failed (last error: " + last.Message +
                    "). Nothing in the game was changed yet. Run the install again: files already downloaded are kept, so it continues where it stopped.");
            log(Name + ": download finished, " + (bytes / 1048576) + " MB in " + (int)(DateTime.UtcNow - t0).TotalSeconds + " s.");
            return missing;
        }

        private static long Fetch(string name, string cache, HashSet<string> missing, bool probe)
        {
            string dst = Path.Combine(cache, name.Replace('/', '\\'));
            Directory.CreateDirectory(Path.GetDirectoryName(dst));
            Exception err = null;
            for (int attempt = 0; attempt < 4; attempt++)
            {
                if (attempt > 0) Thread.Sleep(1000 * attempt * attempt);
                try
                {
                    string url = Environment.GetEnvironmentVariable("MONMMO_MB_URL") ?? BaseUrl;   // test hook
                    HttpWebRequest req = (HttpWebRequest)WebRequest.Create(url + name);
                    req.UserAgent = "MonMMO-DarkGlass-Patcher";
                    req.Timeout = 30000;
                    req.ReadWriteTimeout = 30000;
                    using (HttpWebResponse res = (HttpWebResponse)req.GetResponse())
                    using (Stream s = res.GetResponseStream())
                    {
                        string tmp = dst + ".part";
                        long n;
                        using (FileStream fs = File.Create(tmp)) { s.CopyTo(fs); n = fs.Length; }
                        if (res.ContentLength > 0 && n != res.ContentLength) throw new IOException("short download");
                        if (File.Exists(dst)) File.Delete(dst);
                        File.Move(tmp, dst);
                        return n;
                    }
                }
                catch (WebException ex)
                {
                    HttpWebResponse r = ex.Response as HttpWebResponse;
                    if (r != null && r.StatusCode == HttpStatusCode.NotFound) { lock (missing) missing.Add(name); return 0; }
                    if (probe && (ex.Status == WebExceptionStatus.NameResolutionFailure || ex.Status == WebExceptionStatus.ConnectFailure ||
                                  ex.Status == WebExceptionStatus.ProxyNameResolutionFailure))
                        throw new InvalidOperationException(Name + " needs the internet to download its sprites from raw.githubusercontent.com " +
                            "(PokeAPI), and that site can't be reached (" + ex.Status + "). Check your connection and try again. Nothing was changed.");
                    err = ex;
                }
                catch (IOException ex) { err = ex; }
            }
            throw err;
        }

        // ------------------------------------------------------------ GIF -> frames

        private sealed class Frame { public int W, H; public int[] Px; public int Ms; }

        /// <summary>Decodes a GIF into full RGBA frames (own decoder: GDI+ merges some frames, which
        /// would change the animation). Frames are composited like browsers and Pillow do: each image is
        /// drawn over the canvas, transparent pixels skipped, then disposal 2 clears its rectangle and
        /// disposal 3 restores the canvas from before it.</summary>
        private static List<Frame> ReadGif(string path)
        {
            byte[] d = File.ReadAllBytes(path);
            if (d.Length < 13 || d[0] != 'G' || d[1] != 'I' || d[2] != 'F') throw new InvalidDataException("not a GIF");
            int W = d[6] | d[7] << 8, H = d[8] | d[9] << 8;
            int pos = 13;
            int[] gct = null;
            if ((d[10] & 0x80) != 0) { gct = Palette(d, pos, 2 << (d[10] & 7)); pos += 3 * (2 << (d[10] & 7)); }
            int[] canvas = new int[W * H];
            List<Frame> frames = new List<Frame>();
            int disposal = 0, transp = -1, delay = 10;
            while (pos < d.Length)
            {
                byte b = d[pos++];
                if (b == 0x3B) break;
                if (b == 0x21)
                {
                    byte label = d[pos++];
                    if (label == 0xF9 && d[pos] >= 4)
                    {
                        byte flags = d[pos + 1];
                        disposal = (flags >> 2) & 7;
                        delay = d[pos + 2] | d[pos + 3] << 8;
                        transp = (flags & 1) != 0 ? d[pos + 4] : -1;
                    }
                    while (d[pos] != 0) pos += d[pos] + 1;
                    pos++;
                    continue;
                }
                if (b != 0x2C) break;
                int fx = d[pos] | d[pos + 1] << 8, fy = d[pos + 2] | d[pos + 3] << 8;
                int fw = d[pos + 4] | d[pos + 5] << 8, fh = d[pos + 6] | d[pos + 7] << 8;
                byte fl = d[pos + 8];
                pos += 9;
                int[] pal = gct;
                if ((fl & 0x80) != 0) { int n = 2 << (fl & 7); pal = Palette(d, pos, n); pos += 3 * n; }
                int minCode = d[pos++];
                MemoryStream data = new MemoryStream();
                while (d[pos] != 0) { data.Write(d, pos + 1, d[pos]); pos += d[pos] + 1; }
                pos++;
                byte[] idx = Lzw(data.ToArray(), minCode, fw * fh);
                int[] before = disposal == 3 ? (int[])canvas.Clone() : null;
                bool interlace = (fl & 0x40) != 0;
                int[] rowOrder = new int[fh];
                if (interlace)
                {
                    int r = 0;
                    foreach (int[] pass in new[] { new[] { 0, 8 }, new[] { 4, 8 }, new[] { 2, 4 }, new[] { 1, 2 } })
                        for (int y = pass[0]; y < fh; y += pass[1]) rowOrder[r++] = y;
                }
                else for (int y = 0; y < fh; y++) rowOrder[y] = y;
                for (int r = 0; r < fh; r++)
                {
                    int y = fy + rowOrder[r];
                    if (y >= H) continue;
                    for (int x = 0; x < fw; x++)
                    {
                        int cx = fx + x;
                        if (cx >= W) continue;
                        int ci = idx[r * fw + x];
                        if (ci == transp || pal == null || ci >= pal.Length) continue;
                        canvas[y * W + cx] = pal[ci];
                    }
                }
                frames.Add(new Frame { W = W, H = H, Px = (int[])canvas.Clone(), Ms = delay <= 0 ? 100 : delay * 10 });
                if (disposal == 2)
                {
                    for (int y = fy; y < Math.Min(H, fy + fh); y++)
                        for (int x = fx; x < Math.Min(W, fx + fw); x++) canvas[y * W + x] = 0;
                }
                else if (disposal == 3 && before != null) canvas = before;
                disposal = 0; transp = -1; delay = 10;
            }
            if (frames.Count == 0) throw new InvalidDataException("GIF without frames");
            return frames;
        }

        private static int[] Palette(byte[] d, int pos, int n)
        {
            int[] p = new int[n];
            for (int i = 0; i < n && pos + 3 * i + 2 < d.Length; i++)
                p[i] = unchecked((int)0xFF000000) | d[pos + 3 * i] << 16 | d[pos + 3 * i + 1] << 8 | d[pos + 3 * i + 2];
            return p;
        }

        private static byte[] Lzw(byte[] data, int minCode, int count)
        {
            byte[] outp = new byte[count];
            int clear = 1 << minCode, eoi = clear + 1;
            int size = minCode + 1, next = eoi + 1;
            short[] prefix = new short[4096];
            byte[] suffix = new byte[4096], stack = new byte[4097];
            for (int i = 0; i < clear; i++) suffix[i] = (byte)i;
            int bits = 0, buf = 0, o = 0, old = -1;
            byte first = 0;
            for (int i = 0; i < data.Length && o < count; )
            {
                while (bits < size && i < data.Length) { buf |= data[i++] << bits; bits += 8; }
                if (bits < size) break;
                int code = buf & ((1 << size) - 1);
                buf >>= size; bits -= size;
                if (code == clear) { size = minCode + 1; next = eoi + 1; old = -1; continue; }
                if (code == eoi) break;
                if (old == -1)
                {
                    if (code >= clear) break;
                    outp[o++] = (byte)code; old = code; first = (byte)code;
                    continue;
                }
                int sp = 0, c = code;
                if (code >= next) { stack[sp++] = first; c = old; }
                while (c >= clear) { stack[sp++] = suffix[c]; c = prefix[c]; }
                stack[sp++] = suffix[c];
                first = suffix[c];
                while (sp > 0 && o < count) outp[o++] = stack[--sp];
                if (next < 4096)
                {
                    prefix[next] = (short)old; suffix[next] = first; next++;
                    if (next == (1 << size) && size < 12) size++;
                }
                old = code;
            }
            return outp;
        }

        private static int[] Pixels(Bitmap bmp)
        {
            BitmapData bd = bmp.LockBits(new Rectangle(0, 0, bmp.Width, bmp.Height), ImageLockMode.ReadOnly, PixelFormat.Format32bppArgb);
            int[] px = new int[bmp.Width * bmp.Height];
            for (int y = 0; y < bmp.Height; y++) Marshal.Copy(bd.Scan0 + y * bd.Stride, px, y * bmp.Width, bmp.Width);
            bmp.UnlockBits(bd);
            return px;
        }

        /// <summary>Union of the frames' opaque boxes: x0, y0, x1, y1 (exclusive), or null if all blank.</summary>
        private static int[] Box(IEnumerable<List<Frame>> seqs)
        {
            int x0 = int.MaxValue, y0 = int.MaxValue, x1 = -1, y1 = -1;
            foreach (List<Frame> seq in seqs)
                foreach (Frame f in seq)
                    for (int y = 0; y < f.H; y++)
                        for (int x = 0; x < f.W; x++)
                            if ((f.Px[y * f.W + x] >> 24) != 0)
                            {
                                if (x < x0) x0 = x; if (y < y0) y0 = y; if (x >= x1) x1 = x + 1; if (y >= y1) y1 = y + 1;
                            }
            return x1 < 0 ? null : new[] { x0, y0, x1, y1 };
        }

        private static int[] Cut(Frame f, int[] box, bool pad80, out int w, out int h)
        {
            int bw = box[2] - box[0], bh = box[3] - box[1];
            w = bw; h = pad80 && bh < 80 ? 80 : bh;
            int top = h - bh;
            int[] c = new int[w * h];
            for (int y = 0; y < bh; y++)
            {
                int sy = box[1] + y;
                if (sy >= f.H) break;
                for (int x = 0; x < bw; x++)
                {
                    int sx = box[0] + x;
                    if (sx < f.W) c[(y + top) * w + x] = f.Px[sy * f.W + sx];
                }
            }
            for (int i = 0; i < c.Length; i++) if ((c[i] >> 24) == 0) c[i] = 0;   // one transparent colour
            return c;
        }

        private sealed class Sheet { public int Cells, W, H, PerRow; public List<int[]> Steps = new List<int[]>(); public List<int[]>[] Imgs; }

        /// <summary>Cells shared by one or more equally long frame sequences (a cell is new when any
        /// sequence differs), so every sheet plays with the same steps. Same rules as the Python converter.</summary>
        private static Sheet Build(List<List<Frame>> seqs, int[] box, bool pad80)
        {
            int n = seqs.Min(s => s.Count);
            Sheet sh = new Sheet { Imgs = seqs.Select(_ => new List<int[]>()).ToArray() };
            Dictionary<string, int> keys = new Dictionary<string, int>();
            int w = 0, h = 0;
            using (MD5 md5 = MD5.Create())
            {
                for (int i = 0; i < n; i++)
                {
                    int[][] cs = new int[seqs.Count][];
                    byte[] all = null;
                    for (int k = 0; k < seqs.Count; k++)
                    {
                        cs[k] = Cut(seqs[k][i], box, pad80, out w, out h);
                        byte[] b = new byte[cs[k].Length * 4];
                        Buffer.BlockCopy(cs[k], 0, b, 0, b.Length);
                        all = all == null ? b : all.Concat(b).ToArray();
                    }
                    string key = Convert.ToBase64String(md5.ComputeHash(all));
                    int idx;
                    if (!keys.TryGetValue(key, out idx))
                    {
                        idx = sh.Imgs[0].Count;
                        keys[key] = idx;
                        for (int k = 0; k < seqs.Count; k++) sh.Imgs[k].Add(cs[k]);
                    }
                    int ticks = Math.Max(1, (int)Math.Round(seqs[0][i].Ms * 60 / 1000.0, MidpointRounding.ToEven));
                    if (sh.Steps.Count > 0 && sh.Steps[sh.Steps.Count - 1][0] == idx) sh.Steps[sh.Steps.Count - 1][1] += ticks;
                    else sh.Steps.Add(new[] { idx, ticks, 0 });
                }
            }
            sh.W = w; sh.H = h; sh.Cells = sh.Imgs[0].Count;
            int per = Math.Max(1, Math.Min(sh.Cells, (int)Math.Ceiling(Math.Sqrt(sh.Cells * (double)h / w))));
            while (per * w > MaxTex) per--;
            if ((int)Math.Ceiling(sh.Cells / (double)per) * h > MaxTex) throw new InvalidDataException("too many frames");
            sh.PerRow = per;
            return sh;
        }

        private static Dictionary<string, object> Meta(Sheet sh, string file)
        {
            return new Dictionary<string, object> {
                { "file", file }, { "cells", sh.Cells }, { "w", sh.W }, { "h", sh.H }, { "perRow", sh.PerRow },
                { "src", Src }, { "start", 0 }, { "steps", sh.Steps.Select(s => (object)new ArrayList { s[0], s[1], s[2] }).ToList() } };
        }

        // ------------------------------------------------------------ PNG (indexed when <= 256 colours)

        private static void SavePng(List<int[]> cells, Sheet sh, string path)
        {
            int rows = (int)Math.Ceiling(cells.Count / (double)sh.PerRow);
            int W = sh.PerRow * sh.W, H = rows * sh.H;
            int[] px = new int[W * H];
            for (int i = 0; i < cells.Count; i++)
            {
                int ox = (i % sh.PerRow) * sh.W, oy = (i / sh.PerRow) * sh.H;
                for (int y = 0; y < sh.H; y++) Array.Copy(cells[i], y * sh.W, px, (oy + y) * W + ox, sh.W);
            }
            Directory.CreateDirectory(Path.GetDirectoryName(path));
            Dictionary<int, int> pal = new Dictionary<int, int>();
            foreach (int c in px) { if (!pal.ContainsKey(c)) { if (pal.Count == 256) { pal = null; break; } pal[c] = pal.Count; } }
            using (FileStream fs = File.Create(path))
            {
                fs.Write(new byte[] { 137, 80, 78, 71, 13, 10, 26, 10 }, 0, 8);
                byte[] ihdr = new byte[13];
                BE(ihdr, 0, W); BE(ihdr, 4, H); ihdr[8] = 8; ihdr[9] = (byte)(pal != null ? 3 : 6);
                Chunk(fs, "IHDR", ihdr);
                int bpp = pal != null ? 1 : 4;
                byte[] raw = new byte[(W * bpp + 1) * H];
                int o = 0;
                for (int y = 0; y < H; y++)
                {
                    raw[o++] = 0;
                    for (int x = 0; x < W; x++)
                    {
                        int c = px[y * W + x];
                        if (pal != null) raw[o++] = (byte)pal[c];
                        else { raw[o++] = (byte)(c >> 16); raw[o++] = (byte)(c >> 8); raw[o++] = (byte)c; raw[o++] = (byte)(c >> 24); }
                    }
                }
                if (pal != null)
                {
                    byte[] plte = new byte[pal.Count * 3], trns = new byte[pal.Count];
                    foreach (KeyValuePair<int, int> kv in pal)
                    {
                        plte[kv.Value * 3] = (byte)(kv.Key >> 16); plte[kv.Value * 3 + 1] = (byte)(kv.Key >> 8); plte[kv.Value * 3 + 2] = (byte)kv.Key;
                        trns[kv.Value] = (byte)(kv.Key >> 24);
                    }
                    Chunk(fs, "PLTE", plte);
                    Chunk(fs, "tRNS", trns);
                }
                Chunk(fs, "IDAT", Zlib(raw));
                Chunk(fs, "IEND", new byte[0]);
            }
        }

        private static void BE(byte[] b, int o, int v) { b[o] = (byte)(v >> 24); b[o + 1] = (byte)(v >> 16); b[o + 2] = (byte)(v >> 8); b[o + 3] = (byte)v; }

        private static byte[] Zlib(byte[] raw)
        {
            using (MemoryStream ms = new MemoryStream())
            {
                ms.WriteByte(0x78); ms.WriteByte(0x9C);
                using (DeflateStream ds = new DeflateStream(ms, CompressionLevel.Optimal, true)) ds.Write(raw, 0, raw.Length);
                uint a = 1, b = 0;
                foreach (byte x in raw) { a = (a + x) % 65521; b = (b + a) % 65521; }
                uint adler = (b << 16) | a;
                ms.WriteByte((byte)(adler >> 24)); ms.WriteByte((byte)(adler >> 16)); ms.WriteByte((byte)(adler >> 8)); ms.WriteByte((byte)adler);
                return ms.ToArray();
            }
        }

        private static uint[] crcTable;

        private static void Chunk(Stream s, string type, byte[] data)
        {
            if (crcTable == null)
            {
                uint[] t = new uint[256];
                for (uint n = 0; n < 256; n++) { uint c = n; for (int k = 0; k < 8; k++) c = (c & 1) != 0 ? 0xEDB88320u ^ (c >> 1) : c >> 1; t[n] = c; }
                crcTable = t;
            }
            byte[] len = new byte[4]; BE(len, 0, data.Length);
            s.Write(len, 0, 4);
            byte[] tb = Encoding.ASCII.GetBytes(type);
            s.Write(tb, 0, 4);
            s.Write(data, 0, data.Length);
            uint crc = 0xFFFFFFFFu;
            foreach (byte x in tb) crc = crcTable[(crc ^ x) & 0xFF] ^ (crc >> 8);
            foreach (byte x in data) crc = crcTable[(crc ^ x) & 0xFF] ^ (crc >> 8);
            crc ^= 0xFFFFFFFFu;
            byte[] cb = new byte[4]; BE(cb, 0, (int)crc);
            s.Write(cb, 0, 4);
        }

        // ------------------------------------------------------------ install / uninstall

        public static void Install(string gameRoot, Action<string> log, Action<int> progress)
        {
            string baked = Mods.Baked(gameRoot);
            string species = Path.Combine(baked, "ui", "battle", "species");
            string index = Path.Combine(species, "index.json");
            if (!File.Exists(index)) throw new InvalidOperationException("MonMMO game data not found at " + baked);
            string bak = Path.Combine(gameRoot, BackupDir);
            List<string> added = Mods.ReadAdded(bak);
            HashSet<string> ours = new HashSet<string>(added, StringComparer.OrdinalIgnoreCase);

            JavaScriptSerializer js = Json();
            Dictionary<string, object> cur = js.Deserialize<Dictionary<string, object>>(File.ReadAllText(index, Encoding.UTF8));
            List<Job> jobs = Plan(species, cur, ours);
            int recs = jobs.Count(j => j.Derived == 0 && (j.Field == "anim"));
            if (recs < 500) throw new InvalidOperationException(Name + ": this game's sprite index has only " + recs +
                " Pokemon it can animate, so it looks like a different game version. Nothing was changed.");

            List<string> names = new List<string>();
            foreach (Job j in jobs) { names.Add(j.Gif); if (j.ShinyGif != null) names.Add(j.ShinyGif); }
            HashSet<string> notOnServer = Download(names, log, progress);
            string cache = CacheDir;
            Func<string, string> local = nm => notOnServer.Contains(nm) ? null : Path.Combine(cache, nm.Replace('/', '\\'));

            // convert into a staging folder first, so a failure leaves the game untouched
            string stage = Path.Combine(gameRoot, BackupDir + ".staging");
            if (Directory.Exists(stage)) Directory.Delete(stage, true);
            Directory.CreateDirectory(stage);
            Dictionary<string, object> applied = new Dictionary<string, object> { { "sprites", new Dictionary<string, object>() }, { "femaleSprites", new Dictionary<string, object>() } };
            List<string> files = new List<string>();
            List<string> gaps = new List<string>();
            int done = 0, derivedOk = 0;
            object gate = new object();
            Exception fail = null;
            Queue<Job> q = new Queue<Job>(jobs);
            Thread[] workers = new Thread[Math.Max(1, Math.Min(8, Environment.ProcessorCount))];
            for (int w = 0; w < workers.Length; w++)
            {
                workers[w] = new Thread(() =>
                {
                    while (true)
                    {
                        Job j;
                        lock (gate) { if (q.Count == 0 || fail != null) return; j = q.Dequeue(); }
                        try
                        {
                            string g = local(j.Gif);
                            if (g == null || !File.Exists(g)) { lock (gate) gaps.Add(j.Gif); }
                            else if (j.Derived > 0)
                            {
                                List<Frame> a = ReadGif(g);
                                string sg = local(j.ShinyGif);
                                List<Frame> b = sg != null && File.Exists(sg) ? ReadGif(sg) : null;
                                if (b != null && b.Count != a.Count)
                                {
                                    List<Frame> m = new List<Frame>();
                                    for (int i = 0; i < a.Count; i++) m.Add(b[Math.Min(b.Count - 1, i * b.Count / a.Count)]);
                                    b = m;
                                }
                                List<List<Frame>> seqs = b != null ? new List<List<Frame>> { a, b } : new List<List<Frame>> { a };
                                int[] box = Box(seqs);
                                if (box != null)
                                {
                                    Sheet sh = Build(seqs, box, false);
                                    string f = j.Derived + "-front-anim";
                                    SavePng(sh.Imgs[0], sh, Path.Combine(stage, f + ".png"));
                                    List<string> mine = new List<string> { f + ".png", f + ".json" };
                                    if (b != null) { SavePng(sh.Imgs[1], sh, Path.Combine(stage, f + "-shiny.png")); mine.Add(f + "-shiny.png"); }
                                    File.WriteAllText(Path.Combine(stage, f + ".json"), js.Serialize(Meta(sh, f + ".png")), new UTF8Encoding(false));
                                    lock (gate) { files.AddRange(mine); derivedOk++; }
                                }
                            }
                            else
                            {
                                List<Frame> a = ReadGif(g);
                                List<List<Frame>> seqs = new List<List<Frame>> { a };
                                int[] box = Box(seqs);
                                if (box != null)
                                {
                                    Sheet sh = Build(seqs, box, j.Pad80);
                                    SavePng(sh.Imgs[0], sh, Path.Combine(stage, j.OutFile));
                                    lock (gate)
                                    {
                                        files.Add(j.OutFile);
                                        Dictionary<string, object> t = (Dictionary<string, object>)applied[j.Table];
                                        if (!t.ContainsKey(j.Key)) t[j.Key] = new Dictionary<string, object>();
                                        ((Dictionary<string, object>)t[j.Key])[j.Field] = Meta(sh, j.OutFile);
                                    }
                                }
                            }
                        }
                        catch (Exception ex) { lock (gate) { if (fail == null) fail = new InvalidOperationException(j.Gif + ": " + ex.Message, ex); } }
                        int d;
                        lock (gate) d = ++done;
                        if (d % 50 == 0) progress(60 + d * 35 / jobs.Count);
                    }
                }) { IsBackground = true };
                workers[w].Start();
            }
            foreach (Thread th in workers) th.Join();
            if (fail != null)
            {
                Directory.Delete(stage, true);
                throw new InvalidOperationException(Name + ": could not convert a sprite (" + fail.Message + "). Nothing in the game was changed.");
            }

            // copy into the game, backing up anything replaced (nothing normally: the names are new)
            Directory.CreateDirectory(bak);
            int backedUp = 0;
            foreach (string f in files)
            {
                string rel = "ui/battle/species/" + f;
                string dst = Path.Combine(species, f), b = Path.Combine(bak, "ui", "battle", "species", f);
                if (File.Exists(dst)) { if (!File.Exists(b) && !ours.Contains(rel)) { Directory.CreateDirectory(Path.GetDirectoryName(b)); File.Copy(dst, b); backedUp++; } }
                else if (!ours.Contains(rel)) { added.Add(rel); ours.Add(rel); }
                File.Copy(Path.Combine(stage, f), dst, true);
            }
            File.WriteAllLines(Path.Combine(bak, "added.txt"), added.ToArray());
            Directory.Delete(stage, true);

            // merge into the index, remembering what each field held before (only the first time)
            string priorPath = Path.Combine(bak, PriorFile);
            Dictionary<string, object> prior = File.Exists(priorPath) ? js.Deserialize<Dictionary<string, object>>(File.ReadAllText(priorPath, Encoding.UTF8))
                                                                      : new Dictionary<string, object>();
            int n = Merge(cur, applied, prior);
            cur["movingBattlers"] = new Dictionary<string, object> {
                { "comment", "anim/backAnim (+ shiny strips where no other mod gave one) and <dex>-front-anim.json added by the Dark Glass patcher " +
                             "from PokeAPI/sprites Black/White animated GIFs, downloaded on this PC." }, { "commit", Commit } };
            File.WriteAllText(priorPath, js.Serialize(prior), new UTF8Encoding(false));
            File.WriteAllText(Path.Combine(bak, AppliedFile), js.Serialize(applied), new UTF8Encoding(false));
            File.WriteAllText(index, js.Serialize(cur), new UTF8Encoding(false));
            progress(100);
            log(Name + ": animated " + n + " battler sides of Pokemon 1-649 and " + derivedOk + " fronts of 650-" + DerivedMax + " (" + files.Count + " files" +
                (backedUp > 0 ? ", " + backedUp + " originals backed up" : "") + ")." +
                (gaps.Count > 0 ? " Not on PokeAPI, kept as before: " + string.Join(", ", gaps.Take(8).ToArray()) + (gaps.Count > 8 ? "..." : "") + "." : ""));
            try { Directory.Delete(cache, true); } catch (Exception) { }
        }

        /// <summary>Sets our fields; a field another mod owns (src in KeepFrom) is left alone. The value a
        /// field had before we first touched it goes to prior[table][key][field] (null = absent).</summary>
        private static int Merge(Dictionary<string, object> cur, Dictionary<string, object> applied, Dictionary<string, object> prior)
        {
            int n = 0;
            foreach (KeyValuePair<string, object> tk in applied)
            {
                object co;
                Dictionary<string, object> ctable = cur.TryGetValue(tk.Key, out co) ? co as Dictionary<string, object> : null;
                Dictionary<string, object> ptable = tk.Value as Dictionary<string, object>;
                if (ctable == null || ptable == null) continue;
                if (!prior.ContainsKey(tk.Key)) prior[tk.Key] = new Dictionary<string, object>();
                Dictionary<string, object> prt = (Dictionary<string, object>)prior[tk.Key];
                foreach (KeyValuePair<string, object> kv in ptable)
                {
                    object ro;
                    Dictionary<string, object> rec = ctable.TryGetValue(kv.Key, out ro) ? ro as Dictionary<string, object> : null;
                    if (rec == null) continue;
                    if (!prt.ContainsKey(kv.Key)) prt[kv.Key] = new Dictionary<string, object>();
                    Dictionary<string, object> pr = (Dictionary<string, object>)prt[kv.Key];
                    foreach (KeyValuePair<string, object> f in (Dictionary<string, object>)kv.Value)
                    {
                        string src = SrcOf(rec, f.Key);
                        if (Array.IndexOf(KeepFrom, src) >= 0) continue;
                        if (src != Src && !pr.ContainsKey(f.Key)) pr[f.Key] = rec.ContainsKey(f.Key) ? rec[f.Key] : null;
                        rec[f.Key] = f.Value;
                        if (f.Key == "anim" || f.Key == "backAnim") n++;
                    }
                }
            }
            return n;
        }

        public static void Uninstall(string gameRoot, Action<string> log)
        {
            string baked = Mods.Baked(gameRoot);
            string bak = Path.Combine(gameRoot, BackupDir);
            if (!Directory.Exists(bak)) { log(Name + ": not installed, nothing to undo."); return; }
            string index = Path.Combine(baked, "ui", "battle", "species", "index.json");
            JavaScriptSerializer js = Json();
            int restored = 0;
            string priorPath = Path.Combine(bak, PriorFile);
            if (File.Exists(index) && File.Exists(priorPath))
            {
                Dictionary<string, object> cur = js.Deserialize<Dictionary<string, object>>(File.ReadAllText(index, Encoding.UTF8));
                Dictionary<string, object> prior = js.Deserialize<Dictionary<string, object>>(File.ReadAllText(priorPath, Encoding.UTF8));
                foreach (string table in new[] { "sprites", "femaleSprites" })
                {
                    object co, po;
                    Dictionary<string, object> ctable = cur.TryGetValue(table, out co) ? co as Dictionary<string, object> : null;
                    Dictionary<string, object> ptable = prior.TryGetValue(table, out po) ? po as Dictionary<string, object> : null;
                    if (ctable == null) continue;
                    foreach (KeyValuePair<string, object> kv in ctable)
                    {
                        Dictionary<string, object> rec = kv.Value as Dictionary<string, object>;
                        if (rec == null) continue;
                        object pro;
                        Dictionary<string, object> pr = ptable != null && ptable.TryGetValue(kv.Key, out pro) ? pro as Dictionary<string, object> : null;
                        foreach (string f in new[] { "anim", "backAnim", "shinyAnim", "backShinyAnim" })
                        {
                            if (SrcOf(rec, f) != Src) continue;          // someone else's now: leave it
                            object old;
                            if (pr != null && pr.TryGetValue(f, out old) && old != null) rec[f] = old;
                            else if ((f == "anim" || f == "backAnim") && Array.IndexOf(KeepFrom, SrcOf(rec, f == "anim" ? "shinyAnim" : "backShinyAnim")) >= 0)
                                rec[f] = OneCell(rec, f == "backAnim", kv.Key);   // another mod's shiny strip needs an idle strip to play
                            else rec.Remove(f);
                            restored++;
                        }
                    }
                }
                cur.Remove("movingBattlers");
                File.WriteAllText(index, js.Serialize(cur), new UTF8Encoding(false));
            }
            int removed = 0;
            foreach (string rel in Mods.ReadAdded(bak))
            {
                if (rel.Contains("..")) continue;
                string f = Path.Combine(baked, rel.Replace('/', Path.DirectorySeparatorChar));
                if (File.Exists(f)) { File.Delete(f); removed++; }
            }
            string speciesBak = Path.Combine(bak, "ui");
            if (Directory.Exists(speciesBak))
            {
                string root = Path.GetFullPath(bak).TrimEnd(Path.DirectorySeparatorChar) + Path.DirectorySeparatorChar;
                foreach (string f in Directory.GetFiles(speciesBak, "*", SearchOption.AllDirectories))
                {
                    string dst = Path.Combine(baked, Path.GetFullPath(f).Substring(root.Length));
                    Directory.CreateDirectory(Path.GetDirectoryName(dst));
                    File.Copy(f, dst, true);
                }
            }
            Directory.Delete(bak, true);
            log(Name + ": put back " + restored + " sprite settings and removed " + removed + " added files.");
        }

        /// <summary>A one-cell idle strip of the record's still, as Better Shiny adds one.</summary>
        private static Dictionary<string, object> OneCell(Dictionary<string, object> rec, bool back, string key)
        {
            string still = back ? (rec.ContainsKey("backStem") ? Convert.ToString(rec["backStem"]) : key + "-back")
                                : (rec.ContainsKey("stem") ? Convert.ToString(rec["stem"]) : key + "-front");
            ArrayList size = rec.ContainsKey(back ? "back" : "front") ? rec[back ? "back" : "front"] as ArrayList : null;
            string src = back && rec.ContainsKey("backSrc") ? Convert.ToString(rec["backSrc"]) : (rec.ContainsKey("src") ? Convert.ToString(rec["src"]) : "?");
            return new Dictionary<string, object> {
                { "file", still + ".png" }, { "cells", 1 },
                { "w", size != null && size.Count > 1 ? size[0] : 80 }, { "h", size != null && size.Count > 1 ? size[1] : 80 },
                { "perRow", 1 }, { "src", src }, { "start", 0 }, { "steps", new ArrayList { new ArrayList { 0, 60, 0 } } } };
        }

        /// <summary>After another mod's uninstall restored an older index, put our fields back in.</summary>
        public static void ReapplyIfInstalled(string gameRoot, Action<string> log)
        {
            string bak = Path.Combine(gameRoot, BackupDir);
            string appliedPath = Path.Combine(bak, AppliedFile), priorPath = Path.Combine(bak, PriorFile);
            string index = Path.Combine(Mods.Baked(gameRoot), "ui", "battle", "species", "index.json");
            if (!File.Exists(appliedPath) || !File.Exists(index)) return;
            JavaScriptSerializer js = Json();
            Dictionary<string, object> cur = js.Deserialize<Dictionary<string, object>>(File.ReadAllText(index, Encoding.UTF8));
            Dictionary<string, object> applied = js.Deserialize<Dictionary<string, object>>(File.ReadAllText(appliedPath, Encoding.UTF8));
            Dictionary<string, object> prior = File.Exists(priorPath) ? js.Deserialize<Dictionary<string, object>>(File.ReadAllText(priorPath, Encoding.UTF8))
                                                                      : new Dictionary<string, object>();
            int n = Merge(cur, applied, prior);
            // shinies whose strip came from the mod just removed would point at no file: show their shiny
            // still instead (a one-cell strip marked as ours) until Moving Battlers is installed again
            int still = 0;
            foreach (string table in new[] { "sprites", "femaleSprites" })
            {
                object co;
                Dictionary<string, object> ctable = cur.TryGetValue(table, out co) ? co as Dictionary<string, object> : null;
                if (ctable == null) continue;
                foreach (KeyValuePair<string, object> kv in ctable)
                {
                    Dictionary<string, object> rec = kv.Value as Dictionary<string, object>;
                    if (rec == null || !(rec.ContainsKey("shiny") && Convert.ToBoolean(rec["shiny"]))) continue;
                    foreach (bool back in new[] { false, true })
                    {
                        string idle = back ? "backAnim" : "anim", sh = back ? "backShinyAnim" : "shinyAnim";
                        if (SrcOf(rec, idle) != Src || rec.ContainsKey(sh)) continue;
                        Dictionary<string, object> one = OneCell(rec, back, kv.Key);
                        one["file"] = Convert.ToString(one["file"]).Replace(".png", "-shiny.png");
                        one["src"] = Src;
                        rec[sh] = one;
                        still++;
                    }
                }
            }
            cur["movingBattlers"] = new Dictionary<string, object> { { "commit", Commit } };
            File.WriteAllText(priorPath, js.Serialize(prior), new UTF8Encoding(false));
            File.WriteAllText(index, js.Serialize(cur), new UTF8Encoding(false));
            log(Name + ": kept its animations (" + n + " battler sides) in the restored sprite index." +
                (still > 0 ? " " + still + " shiny sides now stand still; install Moving Battlers again to animate them." : ""));
        }
    }
}
