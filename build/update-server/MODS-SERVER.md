# Mods on the update server

Layout under the web root (`/srv/monmmo-updates`), next to `latest.json` and `releases/`:

    mods/mods.json                  schema 1: {"schema":1,"mods":[{id,name,summary,version,file,size,sha256,backupDir}]}
    mods/<id>-<version>.zip         one converted package: <id>-manifest.json + its *.zip parts (immutable per version)

nginx (add inside the existing `server { }` of `/etc/nginx/sites-available/monmmo-updates`, then `nginx -t && systemctl reload nginx`):

    location = /mods/mods.json { add_header Cache-Control "no-cache"; }
    location /mods/            { add_header Cache-Control "public, max-age=31536000, immutable"; }

nginx serves `Range` requests for static files, which the updater uses to resume a broken download.
Publishing: `build_mods_server.py` builds the folder, `publish-mods-lan.ps1` uploads it and runs `~/bin/monmmo-publish-mods`.
To change a mod, bump `version` (the zip name changes); never reuse a name. hd-battlesprites is private and is never part of this tree.

If you copy `monmmo-publish-mods` to the server from Windows, strip CRs first: `sed -i 's/\r$//' ~/bin/monmmo-publish-mods`.
