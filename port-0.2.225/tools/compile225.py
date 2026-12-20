"""Compile ported 0.2.225 sources (port/) against the 0.2.225 client + a stage jar of remapped patch classes."""
import sys,os,zipfile,subprocess,shutil,re
from pathlib import Path
REPO=Path(r'C:/Users/Harun/Desktop/MonMMO 0.2.222 UI Source')
sys.path.insert(0,str(REPO/'build'))
import shadow_compile as sc
import package_patch as pp
S=Path(os.path.dirname(os.path.abspath(__file__)))
APP=Path(r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app')
JAVAC=r'C:/Users/Harun/AppData/Local/Temp/claude/s/396496569803/scratchpad/jdk/jdk-25.0.5.1+2/bin/javac.exe'
stage=S/sys.argv[1]; out_jar=S/sys.argv[2]
HI=['baker-0.2.225.jar','baker-png-0.2.225.jar','bytecodec.jar','client-0.2.225.jar','common.jar','desktop-0.2.225.jar','kotlin-stdlib-2.3.21.jar','network.jar','pilot-0.2.225.jar','protocols.game.jar','protocols.login.jar']
STUB=S/'stub225'; STUB.mkdir(exist_ok=True)
def stub(src,dst):
    if dst.exists() and dst.stat().st_mtime>=src.stat().st_mtime: return
    with zipfile.ZipFile(src) as zi, zipfile.ZipFile(dst,'w',zipfile.ZIP_STORED) as zo:
        for it in zi.infolist():
            if it.is_dir(): continue
            d=zi.read(it.filename); n=it.filename
            if n.endswith('.class'):
                d=sc.patch_classfile(d,cap_major=55)
                if n.startswith('com/monmmo/client/'): n=sc.remap_internal_path(n[:-6])+'.class'
            zo.writestr(n,d)
for j in HI: stub(APP/j,STUB/j)
# stage jar minus the classes being compiled
port=S.parent/'src'/'installed'; files=sorted(p for p in port.rglob('*.java'))
tops={str(p.relative_to(port)).replace('\\','/')[:-5] for p in files}
st=STUB/'zz-stage.jar'
with zipfile.ZipFile(stage) as zi, zipfile.ZipFile(st,'w') as zo:
    for it in zi.infolist():
        n=it.filename
        if not n.endswith('.class'): continue
        if n[:-6].split('$')[0] in tops: continue
        d=sc.patch_classfile(zi.read(n),cap_major=55)
        if n.startswith('com/monmmo/client/'): n=sc.remap_internal_path(n[:-6])+'.class'
        zo.writestr(n,d)
known=set(); pk=set()
for jn in [APP/'client-0.2.225.jar',APP/'desktop-0.2.225.jar',stage]:
    for n in zipfile.ZipFile(jn).namelist():
        if n.endswith('.class'):
            c=n[:-6]; known.add(c); parts=c.split('/')
            for k in range(1,len(parts)): pk.add('/'.join(parts[:k]))
SH=S/'shadow-src'; OUT=S/'shadow-out'
shutil.rmtree(SH,ignore_errors=True); shutil.rmtree(OUT,ignore_errors=True); OUT.mkdir()
sf=[]
for p in files:
    rel=str(p.relative_to(port)).replace('\\','/')
    code=sc.remap_java_source(p.read_text(encoding='utf8'),known,pk)
    code=code.replace('com.monmmo.client_p.z_p.b.DarkGlassBattle', 'com.monmmo.client_p.z_p.b_p.DarkGlassBattle')
    d=SH/(sc.remap_internal_path(rel[:-5])+'.java'); d.parent.mkdir(parents=True,exist_ok=True); d.write_text(code,encoding='utf8'); sf.append(str(d))
cp=[str(STUB/'zz-stage.jar')]+[str(x) for x in STUB.glob('*.jar') if x.name!='zz-stage.jar']+[str(p) for p in APP.glob('*.jar') if p.name not in HI and 'natives' not in p.name]
args=S/'javac-args.txt'
args.write_text('\n'.join(['-Xmaxerrs','500','-encoding','UTF-8','-nowarn','-cp','"'+os.pathsep.join(cp).replace('\\','/')+'"','-d','"'+str(OUT).replace('\\','/')+'"']+['"'+f.replace('\\','/')+'"' for f in sf]),encoding='utf8')
r=subprocess.run([JAVAC,'@'+str(args)],capture_output=True,text=True)
(S/'javac-errs.txt').write_text(r.stderr+r.stdout,encoding='utf8')
errs=[l for l in r.stderr.splitlines() if ': error:' in l]
print('javac exit',r.returncode,'errors',len(errs))
if r.returncode: raise SystemExit(1)
# assemble: stage jar (minus ported tops) + compiled classes unshadowed
with zipfile.ZipFile(stage) as zi, zipfile.ZipFile(out_jar,'w',zipfile.ZIP_DEFLATED) as zo:
    names=set()
    for p in OUT.rglob('*.class'):
        d=pp.unshadow_classfile(p.read_bytes()); n=str(p.relative_to(OUT)).replace('\\','/')
        n=n.replace('client_p','client').replace('_p/','/')
        n=n.replace('l$b$b_','l$b$b')
        zo.writestr(n,d); names.add(n)
    for it in zi.infolist():
        n=it.filename
        if n.endswith('.class') and n[:-6].split('$')[0] in tops: continue
        if n in names or n.endswith('/'): continue
        zo.writestr(it,zi.read(n))
print('wrote',out_jar,'compiled',len(names))
