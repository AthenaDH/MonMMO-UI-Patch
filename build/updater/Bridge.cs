// The launcher's page cannot write files or reach darkglass.nl (its content policy only allows *.localhost), so
// while the Dark Glass launcher is open this process answers it on http://dg.localhost:47613 (127.0.0.1 and ::1):
//   GET  /ping            is the bridge up
//   GET  /status          update job + mod job + whether MonMMO runs
//   GET  /patch/check     installed vs latest.json (+ release notes)
//   POST /patch/update    download, verify, back up, install (progress in /status "patch")
//   GET  /patch/news      release notes of the latest patch (cached copy when offline)
//   GET  /mods[?refresh=1]  the mod list
//   POST /mods/set?id=..&state=on|off
// It quits when the launcher closes. Only the launcher's own page may use it (Origin check).
using System;
using System.Collections.Generic;
using System.Diagnostics;
using System.IO;
using System.Linq;
using System.Net;
using System.Net.Sockets;
using System.Text;
using System.Threading;
using System.Web.Script.Serialization;

namespace DarkGlassUpdater
{
    internal static class Bridge
    {
        public const int Version = 2;

        public static void Serve(int bindWaitMs)
        {
            TcpListener listener = null;
            DateTime giveUp = DateTime.UtcNow.AddMilliseconds(bindWaitMs);
            while (true)
            {
                try
                {
                    listener = new TcpListener(IPAddress.Loopback, Program.Port);
                    listener.Start();
                    break;
                }
                catch (Exception ex)
                {
                    // An older bridge may still be shutting down after the launcher was closed and reopened: wait for it.
                    if (DateTime.UtcNow > giveUp)
                    {
                        Program.Log("mods bridge not started (" + ex.Message + "), another one is probably running");
                        return;
                    }
                    Thread.Sleep(400);
                }
            }
            Program.Log("mods bridge on 127.0.0.1:" + Program.Port);
            try
            {
                // dg.localhost may resolve to ::1 first.
                TcpListener v6 = new TcpListener(IPAddress.IPv6Loopback, Program.Port);
                v6.Start();
                new Thread(() => Accept(v6)) { IsBackground = true }.Start();
            }
            catch (Exception ex) { Program.Log("no IPv6 loopback listener: " + ex.Message); }
            if (!Program.NoWatch && !Program.Resident)
            {
                Thread watch = new Thread(() =>
                {
                    Thread.Sleep(20000); // the launcher needs a moment to appear
                    int gone = 0;
                    while (true)
                    {
                        bool open = Process.GetProcessesByName("monmmo-launcher-darkglass").Length > 0;
                        gone = open || ModStore.Busy() || PatchFlow.State()["busy"].Equals(true) ? 0 : gone + 1;
                        if (gone >= 3) { Program.Log("launcher closed, mods bridge stops"); Environment.Exit(0); }
                        Thread.Sleep(5000);
                    }
                }) { IsBackground = true };
                watch.Start();
            }
            Accept(listener);
        }

        private static void Accept(TcpListener listener)
        {
            while (true)
            {
                TcpClient c;
                try { c = listener.AcceptTcpClient(); }
                catch (Exception) { return; }
                ThreadPool.QueueUserWorkItem(_ => { try { Handle(c); } catch (Exception ex) { Program.Log("bridge: " + ex.Message); } finally { c.Close(); } });
            }
        }

        private static bool IsAppOrigin(string o)
        {
            return o != null && Program.AppOrigins.Contains(o);
        }

        private static bool HostOk(string host)
        {
            if (string.IsNullOrEmpty(host)) return true; // HTTP/1.0 style client
            string name = host.StartsWith("[") ? host.Substring(0, host.IndexOf(']') + 1) : host.Split(':')[0];
            return name == "dg.localhost" || name == "localhost" || name == "127.0.0.1" || name == "[::1]";
        }

        private static void Handle(TcpClient c)
        {
            c.ReceiveTimeout = 5000;
            NetworkStream ns = c.GetStream();
            StreamReader r = new StreamReader(ns, Encoding.ASCII);
            string first = r.ReadLine();
            if (first == null) return;
            Dictionary<string, string> h = new Dictionary<string, string>(StringComparer.OrdinalIgnoreCase);
            string line;
            int count = 0;
            while (!string.IsNullOrEmpty(line = r.ReadLine()) && ++count < 64)
            {
                int i = line.IndexOf(':');
                if (i > 0) h[line.Substring(0, i).Trim()] = line.Substring(i + 1).Trim();
            }
            string[] parts = first.Split(' ');
            if (parts.Length < 2) return;
            string method = parts[0], path = parts[1];
            string origin, host;
            h.TryGetValue("Origin", out origin);
            h.TryGetValue("Host", out host);

            // Who may talk to us. The launcher's page (http/https://tauri.localhost) may do everything. "null" (a
            // sandboxed page) and no Origin at all (a plain tool) may only read. Anything else is another web page.
            bool read = method == "GET" || method == "OPTIONS";
            bool allowed = HostOk(host) && (IsAppOrigin(origin) || (read && (origin == null || origin == "null")));
            if (!allowed) { Reply(ns, 403, null, "{\"ok\":false,\"error\":\"forbidden\"}"); return; }
            if (method == "OPTIONS") { Reply(ns, 204, origin, null); return; }

            string query = path.Contains("?") ? path.Substring(path.IndexOf('?') + 1) : "";
            path = path.Contains("?") ? path.Substring(0, path.IndexOf('?')) : path;
            JavaScriptSerializer js = new JavaScriptSerializer { MaxJsonLength = int.MaxValue };
            Dictionary<string, string> q = query.Split('&').Where(s => s.Contains("=")).ToDictionary(
                s => Uri.UnescapeDataString(s.Substring(0, s.IndexOf('='))), s => Uri.UnescapeDataString(s.Substring(s.IndexOf('=') + 1)));

            if (method == "GET" && path == "/ping") { Reply(ns, 200, origin, js.Serialize(new Dictionary<string, object> { { "ok", true }, { "bridge", Version }, { "port", Program.Port } })); return; }
            if (method == "GET" && path == "/status") { Reply(ns, 200, origin, js.Serialize(Status())); return; }
            if (method == "GET" && path == "/patch/check") { Reply(ns, 200, origin, js.Serialize(PatchFlow.Check())); return; }
            if (method == "GET" && path == "/patch/news") { Reply(ns, 200, origin, js.Serialize(PatchFlow.News())); return; }
            if (method == "POST" && path == "/patch/update")
            {
                string err = PatchFlow.StartUpdate();
                Reply(ns, err == null ? 202 : 409, origin, js.Serialize(new Dictionary<string, object> { { "ok", err == null }, { "error", err } }));
                return;
            }
            if (method == "GET" && path == "/mods")
            {
                Reply(ns, 200, origin, js.Serialize(ModStore.List(q.ContainsKey("refresh"), Status())));
                return;
            }
            if (method == "POST" && path == "/mods/set")
            {
                string id, st;
                q.TryGetValue("id", out id);
                q.TryGetValue("state", out st);
                string err = ModStore.Start(id, st);
                Reply(ns, err == null ? 202 : 409, origin, js.Serialize(new Dictionary<string, object> { { "ok", err == null }, { "error", err } }));
                return;
            }
            Reply(ns, 404, origin, "{\"ok\":false,\"error\":\"not found\"}");
        }

        private static void Reply(NetworkStream ns, int code, string origin, string body)
        {
            byte[] b = Encoding.UTF8.GetBytes(body ?? "");
            StringBuilder sb = new StringBuilder();
            sb.Append("HTTP/1.1 ").Append(code).Append(code == 200 ? " OK" : code == 202 ? " Accepted" : code == 204 ? " No Content" : code == 403 ? " Forbidden" : code == 404 ? " Not Found" : " Error").Append("\r\n");
            if (origin != null)
            {
                sb.Append("Access-Control-Allow-Origin: ").Append(origin).Append("\r\n");
                sb.Append("Access-Control-Allow-Methods: GET, POST, OPTIONS\r\nAccess-Control-Allow-Headers: content-type\r\nAccess-Control-Allow-Private-Network: true\r\nAccess-Control-Max-Age: 600\r\nVary: Origin\r\n");
            }
            sb.Append("Content-Type: application/json; charset=utf-8\r\nCache-Control: no-store\r\nConnection: close\r\n");
            sb.Append("Content-Length: ").Append(b.Length).Append("\r\n\r\n");
            byte[] head = Encoding.ASCII.GetBytes(sb.ToString());
            ns.Write(head, 0, head.Length);
            ns.Write(b, 0, b.Length);
            ns.Flush();
        }

        public static Dictionary<string, object> Status()
        {
            Dictionary<string, object> s = ModStore.Job();
            s["bridge"] = Version;
            s["patch"] = PatchFlow.State();
            s["gameRunning"] = Game.Running();
            return s;
        }
    }
}
