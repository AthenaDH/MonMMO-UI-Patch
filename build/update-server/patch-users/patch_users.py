"""Who uses the Dark Glass patch? For the tag in the game's player list (hold Tab).

  POST /api/patch-users   text/plain, UTF-8, one name per line. Line 1: my own character name (empty = only asking).
                          Other lines: names to look up (at most 100). Answer: the looked-up names that use the patch.
  GET  /api/patch-users   {"ok": true, "online": N}   (no names)

Kept in memory only and forgotten after 12 minutes without a sign of life: nothing is written to disk or logged.
Names are self-reported, so this is for display only. Python standard library only.
"""
import os, threading, time, unicodedata
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

TTL, PER_MINUTE, NAMES_PER_IP = 12 * 60, 30, 6
MAX_USERS, MAX_IPS, MAX_ASK, MAX_BODY, MAX_NAME = 50_000, 50_000, 100, 8192, 24
clock = time.monotonic
lock = threading.Lock()
users = {}   # name key -> (time, ip)
hits = {}    # ip -> [window start, requests]


def key(name):
    name = unicodedata.normalize("NFC", name.strip())
    if not name or len(name) > MAX_NAME or not all(c.isprintable() for c in name):
        return None
    return name.casefold()


def sweep():
    old = clock() - TTL
    for k in [k for k, v in users.items() if v[0] < old]:
        del users[k]
    for k in [k for k, v in hits.items() if clock() - v[0] > 60]:
        del hits[k]


def handle(ip, text):
    """-> (http status, answer)"""
    lines = text.split("\n")
    me, asked = key(lines[0]), [n.strip() for n in lines[1:MAX_ASK + 1]]
    now = clock()
    with lock:
        h = hits.get(ip)
        if h is None or now - h[0] > 60:
            if len(hits) >= MAX_IPS:
                sweep()
                if len(hits) >= MAX_IPS:
                    return 503, ""
            h = hits[ip] = [now, 0]
        h[1] += 1
        if h[1] > PER_MINUTE:
            return 429, ""
        if me:
            mine = [k for k, v in users.items() if v[1] == ip and k != me and now - v[0] <= TTL] if me not in users or users[me][1] != ip else []
            if len(mine) < NAMES_PER_IP and (me in users or len(users) < MAX_USERS):
                users[me] = (now, ip)
        found = []
        for n in asked:
            k = key(n)
            if k and k in users and now - users[k][0] <= TTL:
                found.append(n)
    return 200, "\n".join(found)


class Handler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"
    timeout = 15

    def log_message(self, *a):
        pass

    def reply(self, code, text, kind="text/plain; charset=utf-8"):
        raw = text.encode()
        self.send_response(code)
        self.send_header("Content-Type", kind)
        self.send_header("Content-Length", str(len(raw)))
        self.send_header("Cache-Control", "no-store")
        if code >= 400:
            self.send_header("Connection", "close")
            self.close_connection = True
        self.end_headers()
        self.wfile.write(raw)

    def do_GET(self):
        with lock:
            sweep()
            n = len(users)
        self.reply(200, '{"ok": true, "online": %d}' % n, "application/json")

    def do_POST(self):
        size = self.headers.get("Content-Length", "")
        if not size.isdigit() or int(size) > MAX_BODY:
            return self.reply(413, "")
        try:
            text = self.rfile.read(int(size)).decode("utf-8")
        except UnicodeDecodeError:
            return self.reply(400, "")
        self.reply(*handle(self.headers.get("X-Real-IP") or self.client_address[0], text))


def main():
    def loop():
        while True:
            time.sleep(60)
            with lock:
                sweep()
    threading.Thread(target=loop, daemon=True).start()
    host, port = os.environ.get("BIND", "0.0.0.0:8788").rsplit(":", 1)
    server = ThreadingHTTPServer((host, int(port)), Handler)
    server.handle_error = lambda *a: None   # dropped connections; the message would log addresses
    server.serve_forever()


if __name__ == "__main__":
    main()
