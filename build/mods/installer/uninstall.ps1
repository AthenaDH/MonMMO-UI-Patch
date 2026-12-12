# Puts back what install.ps1 replaced for this package, and removes what it added.
$ErrorActionPreference = 'Stop'
$sep   = [IO.Path]::DirectorySeparatorChar
$game  = if ($env:MONMMO_GAME) { $env:MONMMO_GAME } else { [IO.Path]::Combine($env:LOCALAPPDATA, 'MonMMO', 'game', 'MonMMO') }
$baked = Join-Path $game 'baked'
$here  = Split-Path -Parent $MyInvocation.MyCommand.Path
$manifestFile = Get-ChildItem $here -Filter '*-manifest.json' | Select-Object -First 1
$bak   = Join-Path $game (Get-Content $manifestFile.FullName -Raw | ConvertFrom-Json).backupDir
if (-not (Test-Path $bak)) { Write-Host 'No backup found, nothing to undo.'; exit 0 }
$addedFile = Join-Path $bak 'added.txt'
if (Test-Path $addedFile) {
  Get-Content $addedFile | Where-Object { $_ } | ForEach-Object {
    Remove-Item (Join-Path $baked ($_ -replace '/', $sep)) -Force -ErrorAction SilentlyContinue
  }
  Remove-Item $addedFile -Force
}
$root = (Resolve-Path $bak).Path
Get-ChildItem $bak -Recurse -File | ForEach-Object {
  $rel = $_.FullName.Substring($root.Length).TrimStart($sep)
  $dst = Join-Path $baked $rel
  New-Item -ItemType Directory -Force (Split-Path $dst) | Out-Null
  Copy-Item $_.FullName $dst -Force
}
Remove-Item $bak -Recurse -Force
Write-Host 'Original files restored.'
