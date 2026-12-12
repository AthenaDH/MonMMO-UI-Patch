# Installs one converted mod package (the *-manifest.json and *.zip files beside
# this script) into the MonMMO bake. Every file it overwrites is first copied to
# the manifest's backupDir (same layout, next to baked\); files it adds are listed
# in <backupDir>\added.txt. Undo: uninstall.ps1 (the Uninstall-*.bat).
$ErrorActionPreference = 'Stop'
$here  = Split-Path -Parent $MyInvocation.MyCommand.Path
$sep   = [IO.Path]::DirectorySeparatorChar
$game  = if ($env:MONMMO_GAME) { $env:MONMMO_GAME } else { [IO.Path]::Combine($env:LOCALAPPDATA, 'MonMMO', 'game', 'MonMMO') }
$baked = Join-Path $game 'baked'
$manifestFile = Get-ChildItem $here -Filter '*-manifest.json' | Select-Object -First 1
$manifest = Get-Content $manifestFile.FullName -Raw | ConvertFrom-Json
$bak   = Join-Path $game $manifest.backupDir
$index = [IO.Path]::Combine($baked, 'ui', 'battle', 'species', 'index.json')
if (-not (Test-Path $index)) { throw "MonMMO bake not found at $baked" }

$indexBak = [IO.Path]::Combine($bak, 'ui', 'battle', 'species', 'index.json')
if ($manifest.indexBaseSha256) {
 $current = (Get-FileHash $index -Algorithm SHA256).Hash.ToLower()
 $already = (Test-Path $indexBak) -and ((Get-FileHash $indexBak -Algorithm SHA256).Hash.ToLower() -eq $manifest.indexBaseSha256)
 if ($current -ne $manifest.indexBaseSha256 -and -not $already) {
  throw "The game's battle sprite index has changed since these files were made (the launcher probably re-baked). Nothing was changed. Re-run the converter against the new bake."
 }
}

$tmp = Join-Path ([IO.Path]::GetTempPath()) ('monmmo-mod-' + [guid]::NewGuid())
Get-ChildItem $here -Filter '*.zip' | Sort-Object Name | ForEach-Object {
  Expand-Archive -LiteralPath $_.FullName -DestinationPath $tmp -Force
}
New-Item -ItemType Directory -Force $bak | Out-Null
$addedFile = Join-Path $bak 'added.txt'
$added = @(); if (Test-Path $addedFile) { $added = @(Get-Content $addedFile) }
$n = 0
foreach ($rel in $manifest.files) {
  $relWin = $rel -replace '/', $sep
  $src = Join-Path $tmp $relWin
  if (-not (Test-Path $src)) { continue }
  $dst = Join-Path $baked $relWin
  $b = Join-Path $bak $relWin
  if (Test-Path $dst) {
    if (-not (Test-Path $b) -and ($added -notcontains $rel)) {
      New-Item -ItemType Directory -Force (Split-Path $b) | Out-Null
      Copy-Item $dst $b
    }
  } elseif ($added -notcontains $rel) { $added += $rel }
  New-Item -ItemType Directory -Force (Split-Path $dst) | Out-Null
  Copy-Item $src $dst -Force
  $n++
}
$added | Set-Content $addedFile
Remove-Item $tmp -Recurse -Force
Write-Host "Installed $n files from $($manifest.mod). Backup: $bak"
