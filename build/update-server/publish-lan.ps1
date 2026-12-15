# Upload a patcher release to the LAN update server and publish it.
# Usage: .\publish-lan.ps1 -Version 1.5.2 -ClientVersion 0.2.223 [-SourceDir <folder with MonMMO-Patcher.exe>]
# Default SourceDir is the repo's Patcher\ folder.
param(
    [Parameter(Mandatory)] [string] $Version,
    [Parameter(Mandatory)] [string] $ClientVersion,
    [string] $SourceDir = (Join-Path $PSScriptRoot '..\..\Patcher'),
    [string] $Server = "harun@192.168.1.208"
)
$ErrorActionPreference = 'Stop'
$exe = Join-Path $SourceDir 'MonMMO-Patcher.exe'
if (-not (Test-Path $exe)) { throw "Not found: $exe" }
$files = @($exe)
$notes = Join-Path $SourceDir "RELEASE_NOTES_v$Version.md"
if (Test-Path $notes) { $files += $notes } else { Write-Warning "No $notes, publishing without notes" }

$up = "monmmo-uploads/v$Version"
ssh $Server "rm -rf ~/$up && mkdir -p ~/$up"
if ($LASTEXITCODE) { throw 'ssh failed' }
scp @files "${Server}:$up/"
if ($LASTEXITCODE) { throw 'scp failed' }
ssh $Server "~/bin/monmmo-publish $Version $ClientVersion ~/$up && rm -rf ~/$up"
if ($LASTEXITCODE) { throw 'publish failed' }

$local = (Get-FileHash $exe -Algorithm SHA256).Hash.ToLower()
Write-Host "Local exe sha256: $local"
Write-Host "Latest: https://darkglass.nl/latest.json"
