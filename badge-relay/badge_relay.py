#!/usr/bin/env python3
"""Dark Glass badge relay for darkglass.nl.

The game server does not tell a client which gym badges the other members of its Link Party have.
Dark Glass clients therefore publish their own badges here and read their party members'.
Display only: the values are whatever the other client reported.

Runs behind nginx on 127.0.0.1:8788 (Python 3.8+, standard library only).

  POST /api/badges   {"id": <character id>, "region": 0-4, "masks": [5 ints], "token": "..."}
                     First publish for an id: answers 201 {"token": "..."}; the client keeps it and
                     must send it on later publishes (so nobody else can overwrite that character).
  GET  /api/badges?ids=1,2,3     {"1": {"region": 4, "masks": [255,65535,0,0,0]}, ...}  (unknown ids left out)
  GET  /api/badges               {"ok": true, "service": "darkglass-badges", "players": N}

Settings (environment, see darkglass-badges.service):
  DG_BADGE_DATA      storage folder (default /var/lib/darkglass-badges)
  DG_BADGE_BIND      host:port (default 127.0.0.1:8788)
  DG_BADGE_DAYS      forget a character not published for this many days (default 30)
  DG_BADGE_PER_IP    publishes per IP per hour (default 120)
"""

import hashlib
import json
import os
import re
import secrets
import sys
import threading
import time
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from pathlib import Path

DATA = Path(os.environ.get("DG_BADGE_DATA", "/var/lib/darkglass-badges"))
BIND = os.environ.get("DG_BADGE_BIND", "127.0.0.1:8788")
KEEP_SECONDS = int(os.environ.get("DG_BADGE_DAYS", "30")) * 86400
PER_IP_HOUR = int(os.environ.get("DG_BADGE_PER_IP", "120"))

REGIONS = 5
MAX_MASK = (1 << 31) - 1
MAX_IDS = 16
MAX_PLAYERS = 200_000
MAX_BODY = 2048
IDS_RE = re.compile(r"^[0-9]{1,16}(,[0-9]{1,16}){0,%d}$" % (MAX_IDS - 1))
TOKEN_RE = re.compile(r"^[A-Za-z0-9_-]{16,64}$")

_lock = threading.Lock()
_players = {}       # "id" -> {"region": int, "masks": [int]*5, "th": sha256(token), "t": unix time}
_dirty = False
_rate = {}


def log(msg):
    print(time.strftime("%Y-%m-%d %H:%M:%S"), msg, flush=True)


def token_hash(token):
    return hashlib.sha256(token.encode()).hexdigest()


def load():
    global _players
    f = DATA / "badges.json"
    if f.is_file():
        try:
            _players = json.loads(f.read_text("utf-8"))
        except Exception as e:
            log(f"could not read {f}: {e}; starting empty")
            _players = {}


def save_loop():
    global _dirty
    while True:
        time.sleep(15)
        with _lock:
            now = time.time()
            for k in [k for k, v in _players.items() if now - v.get("t", 0) > KEEP_SECONDS]:
                del _players[k]
                _dirty = True
            if not _dirty:
                continue
            text = json.dumps(_players, separators=(",", ":"))
            _dirty = False
        tmp = DATA / "badges.json.tmp"
        tmp.write_text(text, "utf-8")
        os.replace(tmp, DATA / "badges.json")


def allowed(ip):
    now = time.time()
    with _lock:
        hits = [t for t in _rate.get(ip, []) if now - t < 3600]
        ok = len(hits) < PER_IP_HOUR
        if ok:
            hits.append(now)
        _rate[ip] = hits
        if len(_rate) > 50_000:
            _rate.clear()
        return ok


def publish(data):
    """-> (http code, answer dict)"""
    global _dirty
    pid = data.get("id")
    region = data.get("region")
    masks = data.get("masks")
    token = data.get("token")
    if not isinstance(pid, int) or isinstance(pid, bool) or not 0 < pid < 10 ** 16:
        return 400, {"error": "bad id"}
    if not isinstance(region, int) or isinstance(region, bool) or not -1 <= region < REGIONS:
        return 400, {"error": "bad region"}
    if (not isinstance(masks, list) or len(masks) != REGIONS
            or any(not isinstance(m, int) or isinstance(m, bool) or not 0 <= m <= MAX_MASK for m in masks)):
        return 400, {"error": "bad masks"}
    if token is not None and (not isinstance(token, str) or not TOKEN_RE.match(token)):
        return 400, {"error": "bad token"}
    key = str(pid)
    with _lock:
        cur = _players.get(key)
        answer = {"ok": True}
        if cur is not None:
            if token is None or not secrets.compare_digest(cur["th"], token_hash(token)):
                return 403, {"error": "this character is published from another PC"}
            th = cur["th"]
        else:
            if len(_players) >= MAX_PLAYERS:
                return 503, {"error": "full"}
            token = token or secrets.token_urlsafe(24)
            th = token_hash(token)
            answer["token"] = token
        _players[key] = {"region": region, "masks": masks, "th": th, "t": int(time.time())}
        _dirty = True
    return (201 if cur is None else 200), answer


def lookup(ids):
    out = {}
    with _lock:
        for i in ids:
            p = _players.get(i)
            if p:
                out[i] = {"region": p["region"], "masks": p["masks"]}
    return out


class Handler(BaseHTTPRequestHandler):
    server_version = "darkglass-badges/1"
    protocol_version = "HTTP/1.1"

    def log_message(self, fmt, *args):
        pass  # one line per frame of every party would flood the journal

    def client_ip(self):
        return (self.headers.get("X-Real-IP") or self.client_address[0]).strip()[:64]

    def reply(self, code, body):
        raw = json.dumps(body, separators=(",", ":")).encode()
        self.send_response(code)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(raw)))
        self.send_header("Cache-Control", "no-store")
        self.send_header("X-Content-Type-Options", "nosniff")
        self.end_headers()
        self.wfile.write(raw)

    def do_POST(self):
        if self.path.split("?")[0] != "/api/badges":
            return self.reply(404, {"error": "not found"})
        try:
            length = int(self.headers.get("Content-Length", "0"))
        except ValueError:
            return self.reply(400, {"error": "bad length"})
        if length <= 0 or length > MAX_BODY:
            return self.reply(413, {"error": "too large"})
        raw = self.rfile.read(length)
        if not allowed(self.client_ip()):
            return self.reply(429, {"error": "slow down"})
        try:
            data = json.loads(raw.decode("utf-8"))
            if not isinstance(data, dict):
                raise ValueError
        except Exception:
            return self.reply(400, {"error": "bad json"})
        code, answer = publish(data)
        if code == 201:
            log(f"new character {data.get('id')} from {self.client_ip()}")
        return self.reply(code, answer)

    def do_GET(self):
        path, _, query = self.path.partition("?")
        if path != "/api/badges":
            return self.reply(404, {"error": "not found"})
        ids = None
        for part in query.split("&"):
            if part.startswith("ids="):
                ids = part[4:]
        if ids is None:
            with _lock:
                n = len(_players)
            return self.reply(200, {"ok": True, "service": "darkglass-badges", "players": n})
        if not IDS_RE.match(ids):
            return self.reply(400, {"error": "ids: up to %d numbers, comma separated" % MAX_IDS})
        return self.reply(200, lookup(ids.split(",")))


def main():
    DATA.mkdir(parents=True, exist_ok=True)
    load()
    threading.Thread(target=save_loop, daemon=True).start()
    host, port = BIND.rsplit(":", 1)
    srv = ThreadingHTTPServer((host, int(port)), Handler)
    srv.daemon_threads = True
    log(f"darkglass-badges listening on {BIND}, {len(_players)} characters in {DATA}")
    try:
        srv.serve_forever()
    except KeyboardInterrupt:
        pass
    return 0


if __name__ == "__main__":
    sys.exit(main())
