# Upload the mods tree (mods.json + <id>-<version>.zip) to the LAN update server and publish it under /mods/.
# Usage: .\publish-mods-lan.ps1 [-SourceDir <folder with mods.json and the zips>]
# Build the folder first:  python build\update-server\build_mods_server.py   (writes _cloud-handoff\mods-server\mods)
# One-time on the server: copy monmmo-publish-mods to ~/bin/ (chmod +x) and add the nginx lines from MODS-SERVER.md.
param(
    [string] $SourceDir = (Join-Path $PSScriptRoot '..\..\_cloud-handoff\mods-server\mods'),
    [string] $Server = "harun@192.168.1.208"
)
$ErrorActionPreference = 'Stop'
$json = Join-Path $SourceDir 'mods.json'
if (-not (Test-Path $json)) { throw "Not found: $json" }
$files = @(Get-ChildItem $SourceDir -File | Where-Object { $_.Name -eq 'mods.json' -or $_.Extension -eq '.zip' } | ForEach-Object { $_.FullName })
if ($files -match 'battlesprites') { throw 'hd-battlesprites is private and must never be uploaded' }

$up = "monmmo-uploads/mods"
ssh $Server "rm -rf ~/$up && mkdir -p ~/$up"
if ($LASTEXITCODE) { throw 'ssh failed' }
scp @files "${Server}:$up/"
if ($LASTEXITCODE) { throw 'scp failed' }
ssh $Server "~/bin/monmmo-publish-mods ~/$up && rm -rf ~/$up"
if ($LASTEXITCODE) { throw 'publish failed' }
Write-Host "Mods: https://darkglass.nl/mods/mods.json"
