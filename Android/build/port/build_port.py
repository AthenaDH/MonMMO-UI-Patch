# Whole-patch port: desktop Dark Glass jar -> Android dex classes. usage: build_port.py <name> <root-regex>
import sys,json,csv,re,os,shutil,zipfile,collections,subprocess
sys.path.insert(0,'/root/scripts'); sys.path.insert(0,'/root/scripts/lib')
import closure as C, members as M, feat
name,pat=sys.argv[1],sys.argv[2]
W='/root/work/port'; os.chdir(W)
CJ=zipfile.ZipFile('/mnt/user-data/uploads/MonMMO/app/client-0.2.223.jar')
INF={}
GP={}
def gparse(n):
    if n not in GP: GP[n]=feat.parse(CJ.read(n+'.class'))
    return GP[n]
ok=lambda n:(n in C.cm and C.cm[n]['confidence'] in('high','medium') and C.cm[n]['android']) or n in INF
def andr(n): return INF.get(n) or C.cm[n]['android']
seen,ext=C.closure(pat)
rep=[n for n in seen if n in C.game]; new=[n for n in seen if n not in C.game]
import pickle
A=pickle.load(open('/root/work/cmp/a2.pkl','rb'))
mapped_rep=[n for n in rep if ok(n)]; priv_rep=[n for n in rep if not ok(n)]
# --- infer more class pairs from the member types of already-matched pairs (fields, method params/returns, in order)
TY=re.compile(r'\[*(?:L([^;]+);|[A-Z])')
def tys(d):
    out=[]
    i=0
    while i<len(d):
        c=d[i]
        if c in '()': i+=1; continue
        j=i
        while d[j]=='[': j+=1
        if d[j]=='L': j=d.index(';',j)
        out.append(d[i:j+1]); i=j+1
    return out
def own(n): return n.startswith('com/monmmo/')
def nested_rule():
    n_=0; taken=set(andr(k) for k in C.cm if ok(k))|set(INF.values())
    LO=lambda d:re.sub(r'L[^;]+;','L',d)
    sig=lambda c:(collections.Counter(LO(d) for a,n,d in c['methods']),collections.Counter(LO(d) for a,n,d in c['fields']))
    for x in sorted(set(seen)|set(ext)):
        if '$' not in x or ok(x) or x not in C.game: continue
        o,suf=x.split('$',1)
        if not ok(o): continue
        cand=andr(o)+'$'+suf
        if cand in A and cand not in taken:
            try: dd=gparse(x)
            except Exception: continue
            if sig(dd)==sig(A[cand]): INF[x]=cand; taken.add(cand); n_+=1
    return n_
print('nested rule pairs',nested_rule())
for rnd in range(4):
    pr={n:andr(n) for n in set(mapped_rep)|set(x for x in ext if ok(x)) if ok(n)}
    D0=M.load('/mnt/user-data/uploads/MonMMO/app/client-0.2.223.jar',list(pr))
    A0=M.load('/root/work/d2j-out/android.jar',list(pr.values()))
    cls0={k:andr(k) for k in list(C.cm) if ok(k)}
    votes=collections.defaultdict(collections.Counter)
    for dn,an in pr.items():
        if dn not in D0 or an not in A0: continue
        mm,info,fm=M.map_pair(D0[dn],A0[an],cls0)
        dd={n:d for a,n,d in D0[dn]['fields']}; aa={n:d for a,n,d in A0[an]['fields']}
        pairs_t=[(dd[n],aa[b]) for n,(b,w,c) in fm.items() if n in dd and b in aa]+[(dm[1],am[1]) for dm,am in mm.items()]
        for dt,at in pairs_t:
            a,b=tys(dt),tys(at)
            if len(a)!=len(b): continue
            for x,y in zip(a,b):
                if x.startswith('L') and y.startswith('L'):
                    xn,yn=x[1:-1],y[1:-1]
                    if own(xn) and not ok(xn) and not yn.startswith(('java/','kotlin/','com/badlogic/','android/','org/','io/')) and yn in A0 or (own(xn) and not ok(xn) and yn in A):
                        votes[xn][yn]+=1
    new_inf=0; taken=set(andr(k) for k in C.cm if ok(k))|set(INF.values())
    for xn,c in votes.items():
        y,v=c.most_common(1)[0]
        if len(c)>1 and c.most_common(2)[1][1]*2>v: continue
        if y in taken or xn in INF: continue
        INF[xn]=y; taken.add(y); new_inf+=1
    new_inf+=nested_rule()
    print('inference round',rnd,'new class pairs',new_inf)
    if not new_inf: break
    mapped_rep=[n for n in rep if ok(n)]; priv_rep=[n for n in rep if not ok(n)]
# referenced game classes without an Android twin: bring their desktop bytecode along (shadow copy), transitively, small budget
shadow=set(); todo=[n for n in ext if not ok(n)]
while todo:
    n=todo.pop()
    if n in shadow or n in C.P: continue
    if n+'.class' not in CJ.namelist(): continue
    shadow.add(n)
    for d in C.deps(gparse(n)):
        if d not in seen and not ok(d) and d not in shadow: todo.append(d)
print('patch',len(seen),'replacing mapped',len(mapped_rep),'private',len(priv_rep),'new',len(new),'shadow',len(shadow))
amap={}
used=set(feat.parse.__globals__.get('x',[]))

def flat(n): return 'DG_'+n.replace('com/monmmo/client/','').replace('/','_')
cls={}
for k,r in C.cm.items():
    if ok(k): cls[k]=andr(k)
for k,v in INF.items(): cls[k]=v
for n in new: 
    s=n.rsplit('/',1)[1]; cls[n]=s if s not in A else 'DG_'+s
for n in priv_rep: cls[n]=flat(n)
for n in shadow: cls[n]=flat(n)
# nested names must follow their (renamed) outer only if outer is mapped; otherwise keep flat
pairs={n:andr(n) for n in set(mapped_rep)|set(x for x in ext if ok(x))}
need=list(pairs)
D=M.load('/mnt/user-data/uploads/MonMMO/app/client-0.2.223.jar',need)
AA=M.load('/root/work/d2j-out/android.jar',list(pairs.values()))
methods={};fields={};rows=[]
for dn,an in pairs.items():
    if dn not in D or an not in AA: rows.append(('MISSING',dn,an)); continue
    mm,info,fm=M.map_pair(D[dn],AA[an],cls)
    for (n,d),(n2,d2) in mm.items(): methods[dn+'.'+n+d]=n2
    for n,(b,why,c) in fm.items(): fields[dn+'.'+n]=b
    rows.append((dn[18:],an,len(mm),len(D[dn]['methods']),len(fm),len(D[dn]['fields'])))
with open(name+'-map.tsv','w') as f:
    for k,v in cls.items(): f.write('C\t%s\t%s\n'%(k,v))
    for k,n2 in methods.items():
        o,rest=k.split('.',1); i=rest.index('('); f.write('M\t%s\t%s\t%s\t%s\n'%(o,rest[:i],rest[i:],n2))
    for k,b in fields.items():
        o,nm=k.split('.',1); f.write('F\t%s\t%s\t%s\n'%(o,nm,b))
    allp=dict(C.P); allp.update({n:gparse(n) for n in shadow})
    for k,v in allp.items():
        if v['sup']: f.write('S\t%s\t%s\n'%(k,v['sup']))
with open(name+'-map.report','w') as f:
    for r in rows: f.write(' '.join(map(str,r))+'\n')
shutil.rmtree('in-'+name,ignore_errors=True); shutil.rmtree('out-'+name,ignore_errors=True)
for n in seen:
    os.makedirs(os.path.dirname('in-%s/%s.class'%(name,n)),exist_ok=True); shutil.copy('dgclasses/%s.class'%n,'in-%s/%s.class'%(name,n))
for n in shadow:
    p='in-%s/%s.class'%(name,n); os.makedirs(os.path.dirname(p),exist_ok=True); open(p,'wb').write(CJ.read(n+'.class'))
json.dump(dict(replaced=mapped_rep,private=priv_rep,new=new,shadow=sorted(shadow)),open(name+'-sets.json','w'))
