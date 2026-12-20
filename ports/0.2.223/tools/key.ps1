param([int]$procId,[int]$vk)
Add-Type @"
using System; using System.Runtime.InteropServices;
public class K { [DllImport("user32.dll")] public static extern bool PostMessage(IntPtr h, uint m, IntPtr w, IntPtr l); }
"@
$h=(Get-Process -Id $procId).MainWindowHandle
[K]::PostMessage($h,0x0100,[IntPtr]$vk,[IntPtr]0x001C0001) | Out-Null
Start-Sleep -Milliseconds 80
[K]::PostMessage($h,0x0101,[IntPtr]$vk,[IntPtr]0xC01C0001) | Out-Null
