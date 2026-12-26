# Builds DarkGlass-Updater.exe (C# 5, .NET Framework csc). Run from anywhere:  powershell -File build\updater\build.ps1 [-Out DarkGlass-Updater.exe]
param([string] $Out = "DarkGlass-Updater.exe")
$here = $PSScriptRoot
& "$env:WINDIR\Microsoft.NET\Framework64\v4.0.30319\csc.exe" /nologo /target:winexe /optimize+ "/out:$Out" `
  /r:System.Web.Extensions.dll /r:System.Windows.Forms.dll /r:System.Drawing.dll /r:System.IO.Compression.dll /r:System.IO.Compression.FileSystem.dll `
  "$here\DarkGlassUpdater.cs" "$here\Bridge.cs" "$here\PatchFlow.cs" "$here\ModStore.cs" "$here\Shortcuts.cs"
if ($LASTEXITCODE) { throw "csc failed" }
