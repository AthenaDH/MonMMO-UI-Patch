#!/usr/bin/env bash
# Installs the Dark Glass crash report receiver on the darkglass.nl web server (run as root).
#   DG_ADMIN_USER=liege DG_ADMIN_PASS='...' bash install.sh
# Re-running updates the receiver and keeps existing reports and the admin password.
set -euo pipefail
HERE="$(cd "$(dirname "$0")" && pwd)"
ADMIN_USER="${DG_ADMIN_USER:-admin}"
SNIPPET=/etc/nginx/snippets/darkglass-crash.conf
ZONE=/etc/nginx/conf.d/darkglass-crash-zone.conf
HTPASSWD=/etc/nginx/darkglass-crash.htpasswd
INCLUDE_LINE="include snippets/darkglass-crash.conf;"

[ "$(id -u)" = 0 ] || { echo "run as root"; exit 1; }
command -v python3 >/dev/null || { echo "python3 is missing"; exit 1; }
command -v nginx >/dev/null || { echo "nginx is missing"; exit 1; }

echo "== receiver"
id darkglass-crash >/dev/null 2>&1 || useradd --system --no-create-home --shell /usr/sbin/nologin darkglass-crash
install -d -m 755 /opt/darkglass-crash
install -m 644 "$HERE/crash_receiver.py" /opt/darkglass-crash/crash_receiver.py
install -d -m 750 -o darkglass-crash -g darkglass-crash /var/lib/darkglass-crash
install -m 644 "$HERE/darkglass-crash.service" /etc/systemd/system/darkglass-crash.service
systemctl daemon-reload
systemctl enable darkglass-crash >/dev/null
systemctl restart darkglass-crash
sleep 1
curl -fsS http://127.0.0.1:8787/api/crash >/dev/null && echo "receiver is up on 127.0.0.1:8787"

echo "== admin password"
if [ ! -s "$HTPASSWD" ]; then
  PASS="${DG_ADMIN_PASS:-}"
  if [ -z "$PASS" ] && [ -t 0 ]; then
    read -r -s -p "Password for $ADMIN_USER on https://darkglass.nl/crash-admin/ (empty = generate one): " PASS; echo
  fi
  if [ -z "$PASS" ]; then
    PASS=$(openssl rand -base64 18 | tr -d '/+=' | cut -c1-20)
    echo "GENERATED ADMIN PASSWORD: $PASS"
  fi
  printf '%s:%s\n' "$ADMIN_USER" "$(openssl passwd -apr1 "$PASS")" > "$HTPASSWD"
  chown root:www-data "$HTPASSWD" 2>/dev/null || true
  chmod 640 "$HTPASSWD"
  echo "saved $HTPASSWD (user $ADMIN_USER)"
else
  echo "keeping existing $HTPASSWD"
fi

echo "== nginx"
mkdir -p /etc/nginx/snippets
install -m 644 "$HERE/nginx-zone.conf" "$ZONE"
install -m 644 "$HERE/nginx-locations.conf" "$SNIPPET"
# DG_SITE_FILE=/etc/nginx/sites-available/<site> targets one site file (e.g. a backend behind a front proxy
# whose server_name is not darkglass.nl); the include then goes after its first server_name line.
if [ -n "${DG_SITE_FILE:-}" ]; then
  SITES=$(readlink -f "$DG_SITE_FILE"); MATCH='server_name[^;]*;'
  [ -f "$SITES" ] || { echo "DG_SITE_FILE $DG_SITE_FILE not found"; exit 1; }
else
  SITES=$(grep -lE "server_name[^;]*darkglass\.nl" /etc/nginx/sites-enabled/* /etc/nginx/conf.d/*.conf 2>/dev/null | xargs -r readlink -f | sort -u || true)
  MATCH='server_name[^;]*darkglass\.nl[^;]*;'
fi
[ -n "$SITES" ] || { echo "no nginx site with server_name darkglass.nl found; rerun with DG_SITE_FILE=<site file>"; exit 1; }
STAMP=$(date +%Y%m%d-%H%M%S)
CHANGED=()
for f in $SITES; do
  if grep -qF "$INCLUDE_LINE" "$f"; then echo "already included in $f"; continue; fi
  cp -p "$f" "$f.before-crash-$STAMP"
  # after every server_name line that names darkglass.nl
  if [ -n "${DG_SITE_FILE:-}" ]; then
    sed -i -E "0,/$MATCH/{/$MATCH/a\\    $INCLUDE_LINE
}" "$f"
  else
    sed -i -E "/$MATCH/a\\    $INCLUDE_LINE" "$f"
  fi
  CHANGED+=("$f")
  echo "added the include to $f (backup $f.before-crash-$STAMP)"
done
if ! nginx -t; then
  echo "nginx -t failed: putting the site files back"
  for f in "${CHANGED[@]}"; do cp -p "$f.before-crash-$STAMP" "$f"; done
  rm -f "$ZONE" "$SNIPPET"
  nginx -t && exit 1
fi
systemctl reload nginx
echo "== done"
echo "Reports: https://darkglass.nl/crash-admin/ (user $ADMIN_USER)"
echo "Test:    curl -s https://darkglass.nl/api/crash"
