#!/usr/bin/env bash
# Installs the Dark Glass badge relay on the darkglass.nl web server (run as root).
# Needs the crash receiver's nginx zone file (it defines $dg_crash_ip). Re-running updates it and keeps the data.
set -euo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"
SNIPPET=/etc/nginx/snippets/darkglass-badges.conf
ZONE=/etc/nginx/conf.d/darkglass-badges-zone.conf
INCLUDE_LINE="include snippets/darkglass-badges.conf;"

[ "$(id -u)" = 0 ] || { echo "run as root"; exit 1; }
command -v python3 >/dev/null || { echo "python3 is missing"; exit 1; }
[ -f /etc/nginx/conf.d/darkglass-crash-zone.conf ] || { echo "install the crash receiver first (defines \$dg_crash_ip)"; exit 1; }

echo "== relay"
id darkglass-badges >/dev/null 2>&1 || useradd --system --no-create-home --shell /usr/sbin/nologin darkglass-badges
install -d -m 755 /opt/darkglass-badges
install -m 644 "$HERE/badge_relay.py" /opt/darkglass-badges/badge_relay.py
install -d -m 750 -o darkglass-badges -g darkglass-badges /var/lib/darkglass-badges
install -m 644 "$HERE/darkglass-badges.service" /etc/systemd/system/darkglass-badges.service
systemctl daemon-reload
systemctl enable darkglass-badges >/dev/null
systemctl restart darkglass-badges
sleep 1
curl -fsS http://127.0.0.1:8788/api/badges && echo " <- relay is up on 127.0.0.1:8788"

echo "== nginx"
install -m 644 "$HERE/nginx-zone.conf" "$ZONE"
install -m 644 "$HERE/nginx-locations.conf" "$SNIPPET"
# Put the include next to the crash receiver's include (same server blocks).
SITES=$(grep -lF "include snippets/darkglass-crash.conf;" /etc/nginx/sites-enabled/* /etc/nginx/conf.d/*.conf 2>/dev/null | xargs -r readlink -f | sort -u || true)
[ -n "$SITES" ] || { echo "no site includes darkglass-crash.conf; add '$INCLUDE_LINE' by hand"; exit 1; }
STAMP=$(date +%Y%m%d-%H%M%S)
CHANGED=()
for f in $SITES; do
  if grep -qF "$INCLUDE_LINE" "$f"; then echo "already included in $f"; continue; fi
  cp -p "$f" "$f.before-badges-$STAMP"
  sed -i -E "/include snippets\/darkglass-crash\.conf;/a\\    $INCLUDE_LINE" "$f"
  CHANGED+=("$f")
  echo "added the include to $f (backup $f.before-badges-$STAMP)"
done
if ! nginx -t; then
  echo "nginx -t failed: putting the site files back"
  for f in "${CHANGED[@]}"; do cp -p "$f.before-badges-$STAMP" "$f"; done
  rm -f "$ZONE" "$SNIPPET"
  nginx -t && exit 1
fi
systemctl reload nginx
echo "== done"
echo "Test: curl -s https://darkglass.nl/api/badges"
