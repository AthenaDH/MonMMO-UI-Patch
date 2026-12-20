import sys,pickle,json,math,collections
sys.path.insert(0,'.')
from cls import norm
A,B=pickle.load(open('AB.pkl','rb')); m=json.load(open('classmap.json'))
own=lambda s: s and s.startswith('com/monmmo/client/')
def feats(c,mp=None):
    f=set()
    R=lambda d: d if mp is None else d
    for s in c['strings']: f.add('s:'+s)
    for o,n,d in c['refs']:
        f.add('r:%s.%s%s'%(o if not own(o) else 'X',n if not own(o) else '',norm(d)))
    if c['sup']: f.add('sup:'+(c['sup'] if not own(c['sup']) else 'X'))
    for i in c['ifs']: f.add('if:'+(i if not own(i) else 'X'))
    for a,n,d in c['fields']: f.add('fd:%d:%s:%s'%(a&0xF,n,norm(d)))
    for a,n,d in c['methods']: f.add('md:%s%s'%(n,norm(d)))
    f.add('nf:%d'%len(c['fields'])); f.add('nm:%d'%len(c['methods'])); f.add('acc:%d'%c['acc'])
    return f
def sc(a,b):
    fa,fb=feats(A[a]),feats(B[b]); return len(fa&fb)/max(1,len(fa|fb))
used=set(m.values())
outer=lambda n: n.rsplit('$',1)[0] if '$' in n else None
kidsB=collections.defaultdict(list)
for b in B:
    if outer(b): kidsB[outer(b)].append(b)
changed=True; added=0
while changed:
    changed=False
    for a in sorted(A):
        if a in m or not outer(a) or outer(a) not in m: continue
        cands=[b for b in kidsB[m[outer(a)]] if b not in used]
        if not cands: continue
        best=max(cands,key=lambda b:sc(a,b)); s=sc(a,best)
        if s>=0.3:
            m[a]=best; used.add(best); changed=True; added+=1
print('added',added,'total',len(m))
json.dump(m,open('classmap.json','w'),indent=0)
