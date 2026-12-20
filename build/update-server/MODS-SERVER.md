# Mods on the update server

Layout under the web root (`/srv/monmmo-updates`), next to `latest.json` and `releases/`:

    mods/mods.json                  schema 1: {"schema":1,"mods":[{id,name,summary,version,file,size,sha256,backupDir}]}
    mods/<id>-<version>.zip         one converted package: <id>-manifest.json + its *.zip parts (immutable per version)

nginx (add inside the existing `server { }` of `/etc/nginx/sites-available/monmmo-updates`, then `nginx -t && systemctl reload nginx`;
`setup-root.sh` has the same lines for a fresh server). The mods are **unlisted**: no directory listing, no index page, not for search engines.
The updater fetches the two kinds of URL directly, so everything else under /mods/ answers 404:

    location = /robots.txt     { default_type text/plain; }
    location = /mods           { return 404; }
    location = /mods/          { return 404; }
    location = /mods/mods.json { add_header Cache-Control "no-cache"; add_header X-Robots-Tag "noindex, nofollow"; autoindex off; }
    location ~ ^/mods/[a-z0-9._-]+\.zip$ { add_header Cache-Control "public, max-age=31536000, immutable"; add_header X-Robots-Tag "noindex, nofollow"; autoindex off; }
    location /mods/            { return 404; }

Create the file once: `printf 'User-agent: *\nDisallow: /mods/\n' > /srv/monmmo-updates/robots.txt`.
(The server block has `autoindex on` for the release folders; the `/mods` locations above never list.)
Be honest about what this is: unlisted, not secret. Anyone who knows `https://darkglass.nl/mods/mods.json` can read the list and download
the files. If hd-battlesprites must be limited to people you chose, add a shared token to the path (e.g. `/mods/<token>/...`, the feed
base in the updater would carry it) or HTTP basic auth; ask and I will build it.

nginx serves `Range` requests for static files, which the updater uses to resume a broken download.
Publishing: `build_mods_server.py` builds the folder, `publish-mods-lan.ps1` uploads it and runs `~/bin/monmmo-publish-mods`.
To change a mod, bump `version` (the zip name changes); never reuse a name. hd-battlesprites (932 MB) is added by `build_mods_server.py --hd-battle "PRIVATE - do not publish\\HD-Battle-Server"` and uploaded only with `publish-mods-lan.ps1 -IncludeHdBattle`. The art itself is git-ignored and never committed or put into the patcher exe.

If you copy `monmmo-publish-mods` to the server from Windows, strip CRs first: `sed -i 's/\r$//' ~/bin/monmmo-publish-mods`.
