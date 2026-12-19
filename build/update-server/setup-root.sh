#!/bin/sh
# One-time setup for the MonMMO LAN update server. Run with: sudo sh ~/monmmo-update-server/setup-root.sh
set -eu
OWNER="${SUDO_USER:-harun}"
ROOT=/srv/monmmo-updates

apt-get update
apt-get install -y nginx

mkdir -p "$ROOT/releases"
chown -R "$OWNER:$OWNER" "$ROOT"
chmod 755 /srv "$ROOT" "$ROOT/releases"

cat > /etc/nginx/sites-available/monmmo-updates <<'NGINX'
server {
    listen 80 default_server;
    listen [::]:80 default_server;
    server_name _;

    root /srv/monmmo-updates;
    autoindex on;
    autoindex_exact_size off;
    sendfile on;
    tcp_nopush on;
    client_max_body_size 1m;

    # Uploads happen over SSH only: the web server is read-only.
    location / { limit_except GET { deny all; } }

    types {
        text/html                  html;
        application/json           json;
        text/plain                 txt md;
        application/octet-stream   exe jar zip;
    }
    charset utf-8;

    location = /latest.json { add_header Cache-Control "no-cache"; }
    location ~ /patch\.json$ { add_header Cache-Control "no-cache"; }
    location /releases/ { add_header Cache-Control "public, max-age=31536000, immutable"; }
    # Mods: unlisted (see MODS-SERVER.md). Only mods.json and <id>-<version>.zip are served, never a listing.
    location = /robots.txt     { default_type text/plain; }
    location = /mods           { return 404; }
    location = /mods/          { return 404; }
    location = /mods/mods.json { add_header Cache-Control "no-cache"; add_header X-Robots-Tag "noindex, nofollow"; autoindex off; }
    location ~ ^/mods/[a-z0-9._-]+\.zip$ { add_header Cache-Control "public, max-age=31536000, immutable"; add_header X-Robots-Tag "noindex, nofollow"; autoindex off; }
    location /mods/            { return 404; }

    location ~ /\. { deny all; }
}
NGINX

rm -f /etc/nginx/sites-enabled/default
ln -sf /etc/nginx/sites-available/monmmo-updates /etc/nginx/sites-enabled/monmmo-updates
nginx -t
printf 'User-agent: *\nDisallow: /mods/\n' > "$ROOT/robots.txt"
systemctl enable --now nginx
systemctl reload nginx
echo "OK: serving $ROOT on port 80, owned by $OWNER"
