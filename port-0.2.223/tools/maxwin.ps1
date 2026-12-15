param([int]$procId)
Add-Type @"
using System; using System.Runtime.InteropServices;
public class X2 { [DllImport("user32.dll")] public static extern bool SetWindowPos(IntPtr h, IntPtr a, int x, int y, int cx, int cy, uint f); }
"@
# HWND_BOTTOM=1, SWP_NOACTIVATE=0x10
[X2]::SetWindowPos((Get-Process -Id $procId).MainWindowHandle, [IntPtr]1, -8, 0, 2576, 1408, 0x10) | Out-Null
