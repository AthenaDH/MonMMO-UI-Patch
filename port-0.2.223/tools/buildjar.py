import sys,zipfile,json
sys.path.insert(0,'.')
from remap import remap_class,UNRES
from cls import parse
src=r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/darkglass-backup-2026-12-13/MonMMO-DarkGlass-Patch.jar'
out=sys.argv[1]; skip=set(sys.argv[2].split(',')) if len(sys.argv)>2 and sys.argv[2] else set()
rep=json.load(open('classify.json'))
zi=zipfile.ZipFile(src); zo=zipfile.ZipFile(out,'w',zipfile.ZIP_DEFLATED)
n=0
for it in zi.infolist():
    if it.filename.endswith('.class'):
        nm=it.filename[:-6]
        if nm in skip or nm.split('$')[0] in skip: continue
        nb,newname=remap_class(zi.read(it.filename)); zo.writestr(newname+'.class',nb); n+=1
    elif not it.filename.endswith('/'):
        zo.writestr(it,zi.read(it.filename))
zo.close(); print('classes',n,'unresolved members',len(UNRES))
for u in sorted(UNRES): print('  UNRES',u)
