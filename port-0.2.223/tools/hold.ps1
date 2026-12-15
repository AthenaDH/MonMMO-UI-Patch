param([int]$procId,[int]$vk,[int]$ms)
Add-Type @"
using System; using System.Runtime.InteropServices;
public class Hk { [DllImport("user32.dll")] public static extern bool PostMessage(IntPtr h, uint m, IntPtr w, IntPtr l); [DllImport("user32.dll")] public static extern uint MapVirtualKey(uint c, uint t); }
"@
$h=(Get-Process -Id $procId).MainWindowHandle
$sc=[Hk]::MapVirtualKey($vk,0); $ext= if ($vk -ge 0x25 -and $vk -le 0x28) {1 -shl 24} else {0}
$down=[IntPtr](1 -bor ($sc -shl 16) -bor $ext); $up=[IntPtr]((1 -bor ($sc -shl 16) -bor $ext) -bor 0xC0000000)
[Hk]::PostMessage($h,0x0100,[IntPtr]$vk,$down) | Out-Null
Start-Sleep -Milliseconds $ms
[Hk]::PostMessage($h,0x0101,[IntPtr]$vk,$up) | Out-Null
