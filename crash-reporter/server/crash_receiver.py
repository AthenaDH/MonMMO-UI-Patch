#!/usr/bin/env python3
"""Dark Glass crash report receiver for darkglass.nl.

Runs behind nginx on 127.0.0.1:8787 (Python 3.8+, standard library only).

  POST /api/crash           the game's crash reporter: gzip'd JSON (message + error + game log).
                            Answers 201 {"id": "..."}.
  GET  /crash-admin/        list of reports, newest first (nginx puts a password on this path)
  GET  /crash-admin/r/<id>  one report: message, error, log
  GET  /crash-admin/r/<id>/log.txt   the raw log

Reports are stored as <DATA>/<yyyy-mm>/<id>/report.json + log.txt.gz.

Settings (environment, see darkglass-crash.service):
  DG_CRASH_DATA       storage folder (default /var/lib/darkglass-crash)
  DG_CRASH_BIND       host:port (default 127.0.0.1:8787)
  DG_CRASH_MAX_MB     total storage cap; the oldest reports are deleted past it (default 2048)
  DG_CRASH_PER_IP     reports per IP per hour (default 12)
  DG_CRASH_WEBHOOK    optional Discord webhook URL: posts a one-line notice per new report
"""

import gzip
import html
import io
import json
import os
import re
import secrets
import shutil
import sys
import threading
import time
import urllib.request
from datetime import datetime, timezone
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

DATA = Path(os.environ.get("DG_CRASH_DATA", "/var/lib/darkglass-crash"))
BIND = os.environ.get("DG_CRASH_BIND", "127.0.0.1:8787")
MAX_BYTES = int(os.environ.get("DG_CRASH_MAX_MB", "2048")) * 1024 * 1024
PER_IP_HOUR = int(os.environ.get("DG_CRASH_PER_IP", "12"))
WEBHOOK = os.environ.get("DG_CRASH_WEBHOOK", "").strip()

MAX_BODY = 1024 * 1024          # compressed upload
MAX_JSON = 8 * 1024 * 1024      # after gunzip
LIMITS = {                      # field -> max characters kept
    "kind": 32, "when": 40, "patch": 40, "game": 40, "os": 120, "java": 120, "memory": 80,
    "uptime": 20, "thread": 120, "message": 5000, "contact": 200, "error": 200_000, "log": 4_000_000,
}
ID_RE = re.compile(r"^[0-9]{8}-[0-9]{6}-[a-f0-9]{6}$")

_rate = {}
_rate_lock = threading.Lock()
_store_lock = threading.Lock()


def log(msg):
    print(time.strftime("%Y-%m-%d %H:%M:%S"), msg, flush=True)


def allowed(ip):
    now = time.time()
    with _rate_lock:
        hits = [t for t in _rate.get(ip, []) if now - t < 3600]
        if len(hits) >= PER_IP_HOUR:
            _rate[ip] = hits
            return False
        hits.append(now)
        _rate[ip] = hits
        if len(_rate) > 50_000:
            _rate.clear()
        return True


def report_dirs():
    if not DATA.is_dir():
        return []
    out = []
    for month in sorted(DATA.iterdir(), reverse=True):
        if month.is_dir():
            out += sorted((d for d in month.iterdir() if d.is_dir() and ID_RE.match(d.name)), reverse=True)
    return out


def find(rid):
    if not ID_RE.match(rid):
        return None
    d = DATA / f"{rid[0:4]}-{rid[4:6]}" / rid
    return d if d.is_dir() else None


def enforce_cap():
    dirs = report_dirs()
    total = sum(f.stat().st_size for d in dirs for f in d.iterdir())
    for d in reversed(dirs):  # oldest first
        if total <= MAX_BYTES:
            break
        size = sum(f.stat().st_size for f in d.iterdir())
        shutil.rmtree(d, ignore_errors=True)
        total -= size
        log(f"cap: deleted {d.name}")


def store(data, ip, agent):
    now = datetime.now(timezone.utc)
    rid = now.strftime("%Y%m%d-%H%M%S-") + secrets.token_hex(3)
    d = DATA / now.strftime("%Y-%m") / rid
    report = {}
    for k, limit in LIMITS.items():
        v = data.get(k)
        if v is None:
            continue
        v = str(v)
        report[k] = v if len(v) <= limit else v[:limit] + "\n[... cut by server ...]"
    logtext = report.pop("log", "")
    report["id"] = rid
    report["received"] = now.strftime("%Y-%m-%dT%H:%M:%SZ")
    report["ip"] = ip
    report["agent"] = agent[:200]
    report["log_bytes"] = len(logtext.encode("utf-8"))
    with _store_lock:
        d.mkdir(parents=True, exist_ok=False)
        (d / "report.json").write_text(json.dumps(report, ensure_ascii=False, indent=1), encoding="utf-8")
        with gzip.open(d / "log.txt.gz", "wt", encoding="utf-8") as f:
            f.write(logtext)
        enforce_cap()
    return rid, report


def notify(report):
    if not WEBHOOK:
        return
    first = (report.get("error") or "").strip().splitlines()[:1]
    text = (f"New MonMMO crash report `{report['id']}` (patch {report.get('patch', '?')}, {report.get('kind', '?')})\n"
            f"> {(report.get('message') or '(no message)')[:300]}\n"
            f"`{(first[0] if first else '')[:180]}`")
    body = json.dumps({"content": text, "allowed_mentions": {"parse": []}}).encode()
    req = urllib.request.Request(WEBHOOK, body, {"Content-Type": "application/json", "User-Agent": "darkglass-crash"})
    try:
        urllib.request.urlopen(req, timeout=8).read()
    except Exception as e:  # never let a webhook problem lose a report
        log(f"webhook failed: {e}")


# ------------------------------------------------------------------ admin pages

CSS = """
body{background:#0b0f18;color:#e8eef8;font:14px/1.45 'Segoe UI',system-ui,sans-serif;margin:0;padding:24px 32px}
a{color:#38d6ff;text-decoration:none} a:hover{text-decoration:underline}
h1{font-size:22px;margin:0 0 4px} .muted{color:#8d9ab3}
table{border-collapse:collapse;width:100%;margin-top:16px}
th,td{text-align:left;padding:8px 10px;border-bottom:1px solid #1f2a3e;vertical-align:top}
th{color:#8d9ab3;font-weight:600;font-size:12px;text-transform:uppercase;letter-spacing:.04em}
tr:hover td{background:#121a29}
.pill{display:inline-block;padding:1px 8px;border-radius:9px;background:#1a2233;border:1px solid #2c3a55;font-size:12px}
.jvm{border-color:#ff8a7a;color:#ff8a7a}
pre{background:#121a29;border:1px solid #1f2a3e;border-radius:8px;padding:12px;overflow:auto;white-space:pre-wrap;word-break:break-word;font:12px/1.4 Consolas,monospace}
.card{background:#121a29;border:1px solid #1f2a3e;border-radius:10px;padding:14px 16px;margin:14px 0}
.msg{font-size:15px;white-space:pre-wrap}
dl{display:grid;grid-template-columns:max-content 1fr;gap:4px 16px;margin:0} dt{color:#8d9ab3}
"""


def page(title, body):
    return (f"<!DOCTYPE html><html><head><meta charset='utf-8'><meta name='robots' content='noindex'>"
            f"<title>{html.escape(title)}</title><style>{CSS}</style></head><body>{body}</body></html>").encode()


def first_line(s):
    for line in (s or "").splitlines():
        if line.strip():
            return line.strip()
    return ""


def list_page():
    rows = []
    for d in report_dirs()[:300]:
        try:
            r = json.loads((d / "report.json").read_text(encoding="utf-8"))
        except Exception:
            continue
        kind = r.get("kind", "")
        rows.append(
            f"<tr><td><a href='r/{d.name}'>{html.escape(r.get('received', d.name))}</a></td>"
            f"<td><span class='pill {'jvm' if kind == 'jvm_crash' else ''}'>{html.escape(kind)}</span></td>"
            f"<td>{html.escape(r.get('patch', ''))}<div class='muted'>{html.escape(r.get('game', ''))}</div></td>"
            f"<td>{html.escape((r.get('message') or '')[:160]) or '<span class=muted>(no message)</span>'}</td>"
            f"<td class='muted'>{html.escape(first_line(r.get('error'))[:140])}</td>"
            f"<td>{html.escape(r.get('contact', ''))}</td></tr>")
    body = ("<h1>MonMMO crash reports</h1><div class='muted'>Newest first, up to 300. "
            f"{len(rows)} shown.</div><table><tr><th>Received (UTC)</th><th>Kind</th><th>Patch / game</th>"
            "<th>What they were doing</th><th>Error</th><th>Contact</th></tr>" + "".join(rows) + "</table>")
    return page("MonMMO crash reports", body)


def report_page(d):
    r = json.loads((d / "report.json").read_text(encoding="utf-8"))
    with gzip.open(d / "log.txt.gz", "rt", encoding="utf-8", errors="replace") as f:
        logtext = f.read()
    meta = "".join(f"<dt>{k}</dt><dd>{html.escape(str(r[k]))}</dd>" for k in
                   ("id", "received", "when", "kind", "patch", "game", "os", "java", "memory", "uptime", "thread", "contact", "ip", "agent")
                   if r.get(k) not in (None, ""))
    body = (f"<a href='../'>&larr; all reports</a><h1>Report {html.escape(r['id'])}</h1>"
            f"<div class='card'><div class='muted'>What they were doing</div>"
            f"<div class='msg'>{html.escape(r.get('message') or '(no message)')}</div></div>"
            f"<div class='card'><dl>{meta}</dl></div>"
            f"<h3>Error</h3><pre>{html.escape(r.get('error', ''))}</pre>"
            f"<h3>Game log <span class='muted'>({r.get('log_bytes', 0):,} bytes)</span> "
            f"<a href='{html.escape(r['id'])}/log.txt'>download</a></h3><pre>{html.escape(logtext[-300_000:])}</pre>")
    return page(f"Crash {r['id']}", body)


# ------------------------------------------------------------------ HTTP

class Handler(BaseHTTPRequestHandler):
    server_version = "darkglass-crash/1"
    protocol_version = "HTTP/1.1"

    def log_message(self, fmt, *args):
        log(f"{self.client_ip()} {fmt % args}")

    def client_ip(self):
        # nginx sets X-Real-IP (Cloudflare's CF-Connecting-IP when present); we only listen on localhost.
        return (self.headers.get("X-Real-IP") or self.client_address[0]).strip()[:64]

    def reply(self, code, body, ctype="application/json"):
        if isinstance(body, (dict, list)):
            body = json.dumps(body).encode()
        self.send_response(code)
        self.send_header("Content-Type", ctype + ("; charset=utf-8" if "charset" not in ctype else ""))
        self.send_header("Content-Length", str(len(body)))
        self.send_header("Cache-Control", "no-store")
        self.send_header("X-Content-Type-Options", "nosniff")
        self.end_headers()
        self.wfile.write(body)

    def do_POST(self):
        if self.path.split("?")[0] != "/api/crash":
            return self.reply(404, {"error": "not found"})
        try:
            length = int(self.headers.get("Content-Length", "0"))
        except ValueError:
            return self.reply(400, {"error": "bad length"})
        if length <= 0 or length > MAX_BODY:
            return self.reply(413, {"error": "too large"})
        raw = self.rfile.read(length)
        ip = self.client_ip()
        if not allowed(ip):
            return self.reply(429, {"error": "too many reports, try again later"})
        try:
            if self.headers.get("Content-Encoding", "").lower() == "gzip" or raw[:2] == b"\x1f\x8b":
                with gzip.GzipFile(fileobj=io.BytesIO(raw)) as g:
                    raw = g.read(MAX_JSON + 1)
                if len(raw) > MAX_JSON:
                    return self.reply(413, {"error": "too large"})
            data = json.loads(raw.decode("utf-8"))
            if not isinstance(data, dict) or data.get("schema") != 1:
                raise ValueError("not a crash report")
        except Exception as e:
            return self.reply(400, {"error": f"bad report: {e.__class__.__name__}"})
        rid, report = store(data, ip, self.headers.get("User-Agent", ""))
        log(f"stored {rid} patch={report.get('patch')} kind={report.get('kind')} msg={len(report.get('message', ''))}ch")
        threading.Thread(target=notify, args=(report,), daemon=True).start()
        return self.reply(201, {"id": rid})

    def do_GET(self):
        path = self.path.split("?")[0]
        if path == "/api/crash":
            return self.reply(200, {"ok": True, "service": "darkglass-crash"})
        if path in ("/crash-admin", "/crash-admin/"):
            return self.reply(200, list_page(), "text/html")
        m = re.match(r"^/crash-admin/r/([0-9a-f-]+)(/log\.txt)?$", path)
        if m:
            d = find(m.group(1))
            if not d:
                return self.reply(404, page("Not found", "<h1>No such report</h1>"), "text/html")
            if m.group(2):
                with gzip.open(d / "log.txt.gz", "rb") as f:
                    return self.reply(200, f.read(), "text/plain; charset=utf-8")
            return self.reply(200, report_page(d), "text/html")
        return self.reply(404, {"error": "not found"})


def main():
    DATA.mkdir(parents=True, exist_ok=True)
    host, port = BIND.rsplit(":", 1)
    srv = ThreadingHTTPServer((host, int(port)), Handler)
    srv.daemon_threads = True
    log(f"darkglass-crash listening on {BIND}, data in {DATA}")
    try:
        srv.serve_forever()
    except KeyboardInterrupt:
        pass
    return 0


if __name__ == "__main__":
    sys.exit(main())
