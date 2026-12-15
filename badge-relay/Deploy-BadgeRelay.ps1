# Copies the badge relay to the darkglass.nl web server and installs it (uses your SSH key for root).
#   powershell -ExecutionPolicy Bypass -File Deploy-BadgeRelay.ps1 [-Server 192.168.1.208]
param([string]$Server = "192.168.1.208", [string]$User = "root")
$ErrorActionPreference = "Stop"
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$files = "badge_relay.py", "darkglass-badges.service", "nginx-zone.conf", "nginx-locations.conf", "install.sh" | ForEach-Object { Join-Path $here $_ }
ssh "$User@$Server" "mkdir -p /tmp/darkglass-badges"
scp @files "${User}@${Server}:/tmp/darkglass-badges/"
ssh "$User@$Server" "sed -i 's/\r$//' /tmp/darkglass-badges/install.sh && bash /tmp/darkglass-badges/install.sh"
