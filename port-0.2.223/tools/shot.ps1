param([int]$procId,[string]$out)
Add-Type -AssemblyName System.Drawing
Add-Type @"
using System; using System.Runtime.InteropServices;
public class W { [DllImport("user32.dll")] public static extern bool GetWindowRect(IntPtr h, out R r);
[DllImport("user32.dll")] public static extern bool PrintWindow(IntPtr h, IntPtr dc, uint f);
[DllImport("user32.dll")] public static extern bool IsIconic(IntPtr h);
public struct R { public int L,T,Ri,B; } }
"@
$p = Get-Process -Id $procId; $h = $p.MainWindowHandle
"title=$($p.MainWindowTitle) iconic=$([W]::IsIconic($h))"
$r = New-Object W+R; [W]::GetWindowRect($h,[ref]$r) | Out-Null
$w=$r.Ri-$r.L; $ht=$r.B-$r.T; "size=$w x $ht"
$bmp = New-Object System.Drawing.Bitmap $w,$ht; $g=[System.Drawing.Graphics]::FromImage($bmp); $dc=$g.GetHdc()
[W]::PrintWindow($h,$dc,2) | Out-Null; $g.ReleaseHdc($dc); $bmp.Save($out)
