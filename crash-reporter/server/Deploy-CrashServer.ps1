# Copies the crash receiver to the darkglass.nl web server and installs it (uses your SSH key for root).
#   powershell -ExecutionPolicy Bypass -File Deploy-CrashServer.ps1 [-Server 192.168.1.208]
param([string]$Server = "192.168.1.208", [string]$User = "root")
$ErrorActionPreference = "Stop"
$here = Split-Path -Parent $MyInvocation.MyCommand.Path
$files = "crash_receiver.py", "darkglass-crash.service", "nginx-zone.conf", "nginx-locations.conf", "install.sh" | ForEach-Object { Join-Path $here $_ }
ssh "$User@$Server" "mkdir -p /tmp/darkglass-crash"
scp @files "${User}@${Server}:/tmp/darkglass-crash/"
# -t so install.sh can ask for the admin password the first time
ssh -t "$User@$Server" "sed -i 's/\r$//' /tmp/darkglass-crash/install.sh && bash /tmp/darkglass-crash/install.sh"
