import sys,zipfile
sys.path.insert(0,'.')
from remap226 import remap_class,UNRES,PKGMAP
src=sys.argv[1]; out=sys.argv[2]
zi=zipfile.ZipFile(src); zo=zipfile.ZipFile(out,'w',zipfile.ZIP_DEFLATED); n=0
for it in zi.infolist():
    if it.filename.endswith('.class'):
        nb,nn=remap_class(zi.read(it.filename)); zo.writestr(nn+'.class',nb); n+=1
    elif not it.filename.endswith('/'): zo.writestr(it,zi.read(it.filename))
zo.close(); print('classes',n,'unresolved',len(UNRES))
for u in sorted(UNRES): print('  UNRES',u)
print({k:v for k,v in PKGMAP.items() if k!=v})
