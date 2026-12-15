"""assemble.py <stage.jar (compile223 output)> <out222.jar> <out.jar> <top,top,...>
Replace the given 0.2.222-built tops (remapped into 0.2.223 names) in the stage jar, then re-apply the
MinimapWidget bytecode patches and the HUD try/catch wrapper (WrapHud, JDK 11 internal ASM)."""
import sys, os, zipfile, struct, subprocess
os.chdir(os.path.dirname(os.path.abspath(__file__))); sys.path.insert(0, '.')
from remap import remap_class, UNRES
stage, j222, out, tops = sys.argv[1], sys.argv[2], sys.argv[3], sys.argv[4].split(',')
P = 'com/monmmo/client/'
tops = [t if t.startswith('com/') else P + t for t in tops]
def top(n): return n[:-6].split('$')[0]
z2 = zipfile.ZipFile(j222)
new = {}
for n in z2.namelist():
    if n.endswith('.class') and top(n) in tops:
        nb, nn = remap_class(z2.read(n)); new[nn + '.class'] = nb
print('remapped', len(new), 'unresolved', sorted(UNRES))
newtops = {top(n) for n in new}
tmp = out + '.1'
with zipfile.ZipFile(stage) as zi, zipfile.ZipFile(tmp, 'w', zipfile.ZIP_DEFLATED) as zo:
    for it in zi.infolist():
        n = it.filename
        if n.endswith('.class') and top(n) in newtops: continue
        zo.writestr(it, zi.read(n))
    for n, d in sorted(new.items()): zo.writestr(n, d)
cur = tmp
def run(*a):
    r = subprocess.run(list(a), capture_output=True, text=True); print(r.stdout.strip(), r.stderr.strip()[-2000:])
    if r.returncode: raise SystemExit('failed: ' + ' '.join(a))
if P + 'z/g/MinimapWidget' in newtops:
    run(sys.executable, '-I', 'fixmini.py', cur, out + '.2'); cur = out + '.2'
    run(sys.executable, '-I', 'patchmini_origin.py', cur, out + '.3'); cur = out + '.3'
# WrapHud reads class files with JDK 11's ASM: drop HudLayout$1 to v55 for the pass, then restore its version
H1 = P + 'z/g/HudLayout$1.class'
def setver(src, dst, name, ver):
    with zipfile.ZipFile(src) as zi, zipfile.ZipFile(dst, 'w', zipfile.ZIP_DEFLATED) as zo:
        old = None
        for it in zi.infolist():
            d = zi.read(it.filename)
            if it.filename == name:
                old = struct.unpack('>H', d[6:8])[0]; d = d[:6] + struct.pack('>H', ver) + d[8:]
            zo.writestr(it, d)
    return old
v = setver(cur, out + '.4', H1, 55)
J = r'C:/Program Files/Eclipse Adoptium/jdk-11.0.32.101-hotspot/bin/java.exe'
if not os.path.exists('wrap/W11/WrapHud.class'):
    # no ASM jar on this PC: build WrapHud against the copy of ASM inside JDK 11 (jdk.internal.org.objectweb.asm, API 6)
    os.makedirs('wrap/W11', exist_ok=True)
    src = open('wrap/WrapHud.java', encoding='utf8').read().replace('org.objectweb.asm', 'jdk.internal.org.objectweb.asm').replace('Opcodes.ASM9', 'Opcodes.ASM6')
    open('wrap/W11/WrapHud.java', 'w', encoding='utf8').write(src)
    run(J.replace('java.exe', 'javac.exe'), '--add-exports', 'java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED', '-d', 'wrap/W11', 'wrap/W11/WrapHud.java')
run(J, '--add-exports', 'java.base/jdk.internal.org.objectweb.asm=ALL-UNNAMED', '-cp', 'wrap/W11', 'WrapHud', out + '.4', out + '.5')
setver(out + '.5', out, H1, v)
for s in ('.1', '.2', '.3', '.4', '.5'):
    if os.path.exists(out + s): os.remove(out + s)
print('wrote', out)
