param([int]$procId,[int]$x,[int]$y)
Add-Type @"
using System; using System.Runtime.InteropServices;
public class Cl { [DllImport("user32.dll")] public static extern bool PostMessage(IntPtr h, uint m, IntPtr w, IntPtr l); }
"@
$h=(Get-Process -Id $procId).MainWindowHandle
$lp=[IntPtr](($y -shl 16) -bor $x)
[Cl]::PostMessage($h,0x0200,[IntPtr]0,$lp) | Out-Null; Start-Sleep -Milliseconds 120
[Cl]::PostMessage($h,0x0201,[IntPtr]1,$lp) | Out-Null; Start-Sleep -Milliseconds 120
[Cl]::PostMessage($h,0x0202,[IntPtr]0,$lp) | Out-Null
