"""remapjar.py <in.jar> <out.jar> [only-client]: rename every class of a 0.2.226 jar into 0.2.230 names."""
import sys,zipfile
sys.path.insert(0,'.')
from remap import remap_class,UNRES,PKGMAP
zi=zipfile.ZipFile(sys.argv[1]); zo=zipfile.ZipFile(sys.argv[2],'w',zipfile.ZIP_STORED); n=0; seen=set()
for it in zi.infolist():
    if it.filename.endswith('.class') and not it.filename.startswith('META-INF'):
        nb,nn=remap_class(zi.read(it.filename))
        if nn in seen: print('DUP',it.filename,nn); continue
        seen.add(nn); zo.writestr(nn+'.class',nb); n+=1
zo.close(); print(sys.argv[2],'classes',n,'unresolved',len(UNRES)); 
for u in sorted(UNRES)[:60]: print('  UNRES',u)
print({k:v for k,v in PKGMAP.items() if k!=v})
