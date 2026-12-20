import sys,zipfile,os,subprocess
from pathlib import Path
sys.path.insert(0,'build');import shadow_compile as sc;import package_patch as pp
root=Path('build/verify/port225-menus');app=Path(os.environ['LOCALAPPDATA'])/'MonMMO/game/MonMMO/app';stub=Path('ports/0.2.225/tools/stub225')
k=set();pk=set()
for jar in app.glob('*.jar'):
 for n in zipfile.ZipFile(jar).namelist():
  if n.endswith('.class'):
   k.add(n[:-6]);parts=n[:-6].split('/')
   for i in range(1,len(parts)):pk.add('/'.join(parts[:i]))
files=[]
for src,rel in [('bagrow/b.java','com/monmmo/client/z/g/b'),('playersrow/bz.java','com/monmmo/client/z/bz')]:
 p=root/'rowshadow'/(sc.remap_internal_path(rel)+'.java');p.parent.mkdir(parents=True,exist_ok=True);p.write_text(sc.remap_java_source((Path('ports/0.2.225/src/rows')/(rel+'.java')).read_text(),k,pk));files.append(str(p))
cp=os.pathsep.join([str(p) for p in stub.glob('*.jar') if p.name!='zz-stage.jar']+[str(p) for p in app.glob('*.jar') if p.name not in {q.name for q in stub.glob('*.jar')}])
r=subprocess.run([r'C:/Users/Harun/AppData/Local/Temp/claude/s/396496569803/scratchpad/jdk/jdk-25.0.5.1+2/bin/javac.exe','-proc:none','-cp',cp,'-d',str(root/'rowclasses')]+files,capture_output=True,text=True);print(r.stderr)
if r.returncode:sys.exit(r.returncode)
for p in (root/'rowclasses').rglob('*.class'):
 n=str(p.relative_to(root/'rowclasses')).replace(chr(92),'/').replace('client_p','client').replace('_p/','/');out=root/'rowsnative'/n;out.parent.mkdir(parents=True,exist_ok=True);out.write_bytes(pp.unshadow_classfile(p.read_bytes()))
print('row methods compiled and unshadowed')
