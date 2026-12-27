import zipfile,sys,re
sys.path.insert(0,'.'); import struct
def cp(b):
    n=struct.unpack('>H',b[8:10])[0]; i=10; u={}; st=[]; k=1
    while k<n:
        t=b[i]
        if t==1:
            l=struct.unpack('>H',b[i+1:i+3])[0]; u[k]=b[i+3:i+3+l].decode('utf8','replace'); i+=3+l
        elif t in(5,6): i+=9; k+=1
        elif t in(8,): st.append(struct.unpack('>H',b[i+1:i+3])[0]); i+=3
        elif t in(7,16,19,20): i+=3
        elif t==15: i+=4
        else: i+=5
        k+=1
    return u,[u[x] for x in st if x in u]
P=zipfile.ZipFile(sys.argv[1]); S=zipfile.ZipFile(sys.argv[2]); sn=set(S.namelist())
for n in P.namelist():
    if not n.endswith('.class'): continue
    u,s=cp(P.read(n)); base=set(cp(S.read(n))[1]) if n in sn else set()
    new=[x for x in s if x not in base]
    refl=any('java/lang/reflect' in v or v in('getDeclaredField','getDeclaredMethod','forName','getField','getMethod') for v in u.values())
    hit=[x for x in new if 'com.monmmo' in x or 'com/monmmo' in x or (refl and re.fullmatch(r'[A-Za-z_$][\w$]{0,14}',x))]
    if hit or (refl and n not in sn): print(n.replace('com/monmmo/client/',''),'REFL' if refl else '',hit)
