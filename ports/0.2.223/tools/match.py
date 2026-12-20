import sys,os,pickle,collections
sys.path.insert(0,os.path.dirname(os.path.abspath(__file__)))
from cls import load,norm
A=load(sys.argv[1]); B=load(sys.argv[2])
own=lambda s: s and s.startswith('com/monmmo/client/')
def feats(c):
    f=set()
    for s in c['strings']: f.add('s:'+s)
    for o,n,d in c['refs']:
        if not own(o): f.add('r:%s.%s%s'%(o,n,norm(d)))
    if c['sup'] and not own(c['sup']): f.add('sup:'+c['sup'])
    for i in c['ifs']:
        if not own(i): f.add('if:'+i)
    for a,n,d in c['fields']: f.add('fd:%d:%s'%(a&0xF,norm(d)))
    for a,n,d in c['methods']:
        f.add('md:%s'%norm(d) if n not in('<init>','<clinit>') else 'md:%s%s'%(n,norm(d)))
    f.add('nf:%d'%len(c['fields'])); f.add('nm:%d'%len(c['methods'])); f.add('acc:%d'%c['acc'])
    return f
FA={k:feats(v) for k,v in A.items()}; FB={k:feats(v) for k,v in B.items()}
inv=collections.defaultdict(set)
for k,f in FB.items():
    for x in f: inv[x].add(k)
df={x:len(v) for x,v in inv.items()}
import math
def score(fa,fb):
    common=fa&fb
    w=lambda x: 1.0/math.log(2+df.get(x,0))
    return sum(w(x) for x in common)/max(1e-9,sum(w(x) for x in fa|fb))
res={}
for k,fa in FA.items():
    cand=collections.Counter()
    for x in fa:
        if df.get(x,0)<200:
            for y in inv[x]: cand[y]+=1
    best=sorted(((score(fa,FB[y]),y) for y,_ in cand.most_common(40)),reverse=True)[:3]
    res[k]=best
pickle.dump(res,open(sys.argv[3],'wb'))
