import sys,zipfile,struct,pickle,json
sys.path.insert(0,'.')
from remap import remap_class,A,B,m,P,UNRES
def codelens(b):
    n=struct.unpack_from('>H',b,8)[0]; i=10; k=1; U={}
    while k<n:
        t=b[i]
        if t==1: l=struct.unpack_from('>H',b,i+1)[0]; U[k]=b[i+3:i+3+l]; i+=3+l
        elif t in(3,4,9,10,11,12,17,18): i+=5
        elif t in(5,6): i+=9; k+=1
        elif t in(7,8,16,19,20): i+=3
        elif t==15: i+=4
        k+=1
    j=i+6; ni=struct.unpack_from('>H',b,j)[0]; j+=2+2*ni; out=[]
    for kind in 'fm':
        c=struct.unpack_from('>H',b,j)[0]; j+=2
        for _ in range(c):
            ac,nm,ds,na=struct.unpack_from('>HHHH',b,j); j+=8
            for _ in range(na):
                an,l=struct.unpack_from('>HI',b,j)
                if U[an]==b'Code' and kind=='m': out.append((U[nm],struct.unpack_from('>I',b,j+10)[0]))
                j+=6+l
    return out
ja=zipfile.ZipFile(r'C:/Users/Harun/Desktop/MONMMO/app/client-0.2.222.jar'); jb=zipfile.ZipFile(r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app/client-0.2.223.jar')
pj=zipfile.ZipFile(r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/darkglass-backup-2026-12-13/MonMMO-DarkGlass-Patch.jar')
rep={}
for name in sorted(P):
    if name not in A: rep[name]=('ours',None); continue
    if name not in m: rep[name]=('GONE',None); continue
    ra,_=remap_class(ja.read(name+'.class'))
    la=codelens(ra); lb=codelens(jb.read(m[name]+'.class'))
    st='same' if la==lb else 'CHANGED'
    rep[name]=(st,m[name])
for k,(s,b) in rep.items(): print(s.ljust(8),k[18:],'->',(b or '')[18:])
json.dump(rep,open('classify.json','w'))
