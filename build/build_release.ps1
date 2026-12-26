# Builds the release files from one finished patch jar, in one step:
#
#   powershell -ExecutionPolicy Bypass -File build\build_release.ps1 -Jar <patch jar> -Version 1.9.0 -ClientVersion 0.2.230 -OutDir <dir>
#
# Writes to <OutDir>: MonMMO-Patcher.exe, SHA256SUMS.txt and, when -Notes is given, RELEASE_NOTES_v<Version>.md.
# The exe embeds the jar, an empty MonMMO-DarkGlass-TitleArt.jar (the title art is inside the patch jar; the empty one
# replaces the old separate jar), wizard-bg.jpg, the Dark Glass launcher and a freshly compiled DarkGlass-Updater.exe.
# No mods and no mod art are embedded: the launcher's Mods tab downloads them.
#
# -Launcher   the Dark Glass launcher exe. Default: built here from -OfficialLauncher (the installed official exe) and
#             build\launcher-frontend. The frontend must have been merged with that launcher version first; the script stops when
#             the official launcher is not the version in build\launcher-frontend\BASE_VERSION.
# -Placeholder  for tests with a jar that is not the release's jar. The exe gets another name, so it cannot be published by mistake.
param(
  [Parameter(Mandatory = $true)] [string] $Jar,
  [Parameter(Mandatory = $true)] [string] $Version,
  [Parameter(Mandatory = $true)] [string] $ClientVersion,
  [Parameter(Mandatory = $true)] [string] $OutDir,
  [string] $Launcher,
  [string] $OfficialLauncher = "$env:LOCALAPPDATA\MonMMO Launcher\monmmo-launcher.exe",
  [string] $Notes,
  [switch] $Placeholder
)
$ErrorActionPreference = "Stop"
$here = $PSScriptRoot
$root = Split-Path $here
$csc = "$env:WINDIR\Microsoft.NET\Framework64\v4.0.30319\csc.exe"
function Get-Sha([string] $f) { (Get-FileHash -LiteralPath $f -Algorithm SHA256).Hash.ToLower() }
function Resolve-Full([string] $p) { $ExecutionContext.SessionState.Path.GetUnresolvedProviderPathFromPSPath($p) }

if ($Version -notmatch '^\d+\.\d+\.\d+$') { throw "-Version must look like 1.9.0" }
if ($ClientVersion -notmatch '^\d+\.\d+\.\d+$') { throw "-ClientVersion must look like 0.2.230" }
$Jar = (Resolve-Path -LiteralPath $Jar).ProviderPath
$OutDir = Resolve-Full $OutDir
if ($Jar -like "*PRIVATE*") { throw "Never build a release from the PRIVATE folder." }

# ---- the jar: must be a whole patch jar with the crash reporter, and not an already released one
$released = @{ "df254736d8f74c359007271fc6d48b3bcf55e44874fc3209aeac03db61d91a9a" = "the v1.8.1 jar (client 0.2.226)" }
$jarSha = Get-Sha $Jar
if ($released[$jarSha] -and -not $Placeholder) { throw "This is $($released[$jarSha]), not a jar for $ClientVersion. Use -Placeholder for a test build." }
if ($Placeholder -and $OutDir -like (Join-Path $root "Patcher*")) { throw "Placeholder builds must not go to the Patcher folder." }
Add-Type -AssemblyName System.IO.Compression, System.IO.Compression.FileSystem
$zip = [IO.Compression.ZipFile]::OpenRead($Jar)
try {
  if (-not $zip.GetEntry("com/monmmo/darkglass/CrashBoot.class")) { throw "The jar has no com/monmmo/darkglass/CrashBoot.class (crash reporter, used by MonMMO.cfg)." }
  $entries = $zip.Entries.Count
} finally { $zip.Dispose() }

$work = Join-Path ([IO.Path]::GetTempPath()) ("dg-release-" + [Guid]::NewGuid().ToString("N"))
New-Item -ItemType Directory -Force $work, $OutDir | Out-Null
try {
  # ---- launcher
  $dgLauncher = Join-Path $work "monmmo-launcher-darkglass.exe"
  if ($Launcher) { Copy-Item -LiteralPath $Launcher $dgLauncher }
  else {
    $base = (Get-Content (Join-Path $here "launcher-frontend\BASE_VERSION") -TotalCount 1).Trim()
    $have = (Get-Item -LiteralPath $OfficialLauncher).VersionInfo.ProductVersion
    if ($have -ne $base) { throw "The official launcher is $have but build\launcher-frontend is merged with $base. Merge it first (Launcher\tools\README.md), or pass -Launcher." }
    $official = Join-Path $work "official.exe"
    Copy-Item -LiteralPath $OfficialLauncher $official
    & python (Join-Path $root "Launcher\tools\build_dg_files.py") $official (Join-Path $here "launcher-frontend") $dgLauncher | Out-Host
    if ($LASTEXITCODE) { throw "building the launcher failed" }
  }

  # ---- updater
  $updater = Join-Path $work "DarkGlass-Updater.exe"
  & (Join-Path $here "updater\build.ps1") -Out $updater

  # ---- patcher source with this release's versions
  $src = [IO.File]::ReadAllText((Join-Path $here "DarkGlassPatcher.cs"))
  foreach ($c in @(@("SupportedVersion", $ClientVersion), @("PatchVersion", $Version))) {
    $rx = New-Object Text.RegularExpressions.Regex ('(public const string ' + $c[0] + ' = )"[^"]*"')
    if ($rx.Matches($src).Count -ne 1) { throw "DarkGlassPatcher.cs must have exactly one $($c[0]) string" }
    $src = $rx.Replace($src, '${1}"' + $c[1] + '"')
  }
  $srcFile = Join-Path $work "DarkGlassPatcher.cs"
  [IO.File]::WriteAllText($srcFile, $src, (New-Object Text.UTF8Encoding $true))

  $title = Join-Path $work "MonMMO-DarkGlass-TitleArt.jar"
  $z = [IO.Compression.ZipFile]::Open($title, [IO.Compression.ZipArchiveMode]::Create); $z.Dispose()

  # ---- compile
  $name = if ($Placeholder) { "PLACEHOLDER-do-not-publish-MonMMO-Patcher.exe" } else { "MonMMO-Patcher.exe" }
  $exe = Join-Path $OutDir $name
  $payload = @(
    @($Jar, "MonMMO-DarkGlass-Patch.jar"), @($title, "MonMMO-DarkGlass-TitleArt.jar"), @($dgLauncher, "monmmo-launcher-darkglass.exe"),
    @($updater, "DarkGlass-Updater.exe"), @((Join-Path $here "patcher-assets\wizard-bg.jpg"), "wizard-bg.jpg"))
  $cscArgs = @("/nologo", "/optimize+", "/target:winexe", "/out:$exe")
  foreach ($r in "System", "System.Core", "System.Drawing", "System.Windows.Forms", "System.IO.Compression", "System.IO.Compression.FileSystem", "System.Web.Extensions") { $cscArgs += "/r:$r.dll" }
  foreach ($p in $payload) { $cscArgs += "/resource:$($p[0]),$($p[1])" }
  & $csc $cscArgs $srcFile (Join-Path $here "MovingBattlers.cs") (Join-Path $here "updater\Shortcuts.cs") | Out-Host
  if ($LASTEXITCODE) { throw "csc failed" }

  # ---- check the built exe: every resource is there with the right bytes, nothing else is
  $asm = [Reflection.Assembly]::ReflectionOnlyLoad([IO.File]::ReadAllBytes($exe))
  $names = @($asm.GetManifestResourceNames())
  if ($names.Count -ne $payload.Count) { throw "unexpected resources in the exe: $($names -join ', ')" }
  $sha = [Security.Cryptography.SHA256]::Create()
  foreach ($p in $payload) {
    $s = $asm.GetManifestResourceStream($p[1])
    $h = [BitConverter]::ToString($sha.ComputeHash($s)).Replace("-", "").ToLower(); $s.Dispose()
    if ($h -ne (Get-Sha $p[0])) { throw "$($p[1]) in the exe differs from its source" }
  }

  # ---- checksums
  $sums = @("$(Get-Sha $exe)  $name")
  foreach ($p in $payload[0], $payload[2], $payload[3]) { $sums += "$(Get-Sha $p[0])  (embedded) $($p[1])" }
  if ($Placeholder) { $sums += "PLACEHOLDER BUILD, jar is not the release's jar: do not publish" }
  if ($Notes) { Copy-Item -LiteralPath $Notes (Join-Path $OutDir "RELEASE_NOTES_v$Version.md") }
  [IO.File]::WriteAllText((Join-Path $OutDir "SHA256SUMS.txt"), ($sums -join "`n") + "`n", (New-Object Text.UTF8Encoding $false))
  Write-Host "Built $exe ($((Get-Item -LiteralPath $exe).Length) bytes): patch v$Version for client $ClientVersion, jar with $entries entries"
  $sums | Write-Host
}
finally { Remove-Item -Recurse -Force $work -Confirm:$false -ErrorAction SilentlyContinue }
