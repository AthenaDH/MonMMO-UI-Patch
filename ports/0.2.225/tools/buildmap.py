import sys,os,zipfile,pickle,json,math,collections,re
sys.path.insert(0,'.')
from cls import parse
O=r'C:/Users/Harun/Desktop/MONMMO/app'; N=r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app'
jars=lambda d,v:[f'{d}/client-{v}.jar',f'{d}/common.jar',f'{d}/network.jar',f'{d}/protocols.game.jar',f'{d}/protocols.login.jar',f'{d}/bytecodec.jar',f'{d}/desktop-{v}.jar',f'{d}/pilot-{v}.jar',f'{d}/baker-{v}.jar',f'{d}/baker-png-{v}.jar']
def loadall(js):
    out={}
    for j in js:
        z=zipfile.ZipFile(j)
        for n in z.namelist():
            if n.endswith('.class') and n.startswith('com/monmmo/'):
                c=parse(z.read(n)); out.setdefault(c['name'],c)
    return out
A=loadall(jars(O,'0.2.222')); B=loadall(jars(N,'0.2.225'))
pickle.dump((A,B),open('AB.pkl','wb'))
own=lambda s: s and s.startswith('com/monmmo/')
OWN=re.compile(r'Lcom/monmmo/[^;]*;')
norm=lambda d: OWN.sub('LX;',d)
def feats(c):
    f=set()
    for s in c['strings']: f.add('s:'+s)
    for o,n,d in c['refs']:
        f.add('r:%s.%s%s'%(o,n,norm(d)) if not own(o) else 'r:X.%s'%norm(d))
    if c['sup']: f.add('sup:'+(c['sup'] if not own(c['sup']) else 'X'))
    for i in c['ifs']: f.add('if:'+(i if not own(i) else 'X'))
    for a,n,d in c['fields']: f.add('fd:%d:%s:%s'%(a&0xF,n,norm(d)))
    for a,n,d in c['methods']: f.add('md:%s%s'%(n,norm(d)))
    f.add('nf:%d'%len(c['fields'])); f.add('nm:%d'%len(c['methods'])); f.add('acc:%d'%c['acc'])
    pk=c['name'].rsplit('/',1)[0]; f.add('pkg:'+pk)
    return f
FA={k:feats(v) for k,v in A.items()}; FB={k:feats(v) for k,v in B.items()}
inv=collections.defaultdict(set)
for k,f in FB.items():
    for x in f: inv[x].add(k)
df={x:len(v) for x,v in inv.items()}
W={x:1.0/math.log(2+df[x]) for x in df}
def score(fa,fb):
    u=fa|fb; return sum(W.get(x,1.0) for x in fa&fb)/max(1e-9,sum(W.get(x,1.0) for x in u))
cands={}
for k,fa in FA.items():
    cnt=collections.Counter()
    for x in fa:
        if df.get(x,0)<300:
            for y in inv[x]: cnt[y]+=1
    cands[k]=sorted(((score(fa,FB[y]),y) for y,_ in cnt.most_common(60)),reverse=True)[:5]
pairs=sorted(((s,a,b) for a,l in cands.items() for s,b in l),reverse=True)
m={};used=set()
for s,a,b in pairs:
    if a in m or b in used or s<0.5: continue
    m[a]=b; used.add(b)
outer=lambda n: n.rsplit('$',1)[0] if '$' in n else None
kidsB=collections.defaultdict(list)
for b in B:
    if outer(b): kidsB[outer(b)].append(b)
# drop nest-inconsistent, then remap inner classes within parents
for a in list(m):
    if outer(a) and outer(a) in m and outer(m[a])!=m[outer(a)]: used.discard(m.pop(a))
ch=True
while ch:
    ch=False
    for a in sorted(A):
        if a in m or not outer(a) or outer(a) not in m: continue
        cs=[b for b in kidsB[m[outer(a)]] if b not in used]
        if not cs: continue
        best=max(cs,key=lambda b:score(FA[a],FB[b]))
        if score(FA[a],FB[best])>=0.25: m[a]=best; used.add(best); ch=True
manual={
    'com/monmmo/client/aa': 'com/monmmo/client/ab',
    'com/monmmo/client/z/bx': 'com/monmmo/client/z/bz',
    # The patch replaces the old anonymous function reference with an InputAdapter.
    # Give that new nested class a private name to avoid the stock 0.2.225 class.
    'com/monmmo/client/z/dd$1': 'com/monmmo/client/z/dh$dg_1',
}
for a,b in manual.items():
    for k,v in list(m.items()):
        if v==b and k!=a: del m[k]
    m[a]=b
json.dump(m,open('classmap.json','w'),indent=0)
json.dump({a:[(round(s,3),b) for s,b in l] for a,l in cands.items()},open('cands.json','w'))
print('A',len(A),'B',len(B),'mapped',len(m))
