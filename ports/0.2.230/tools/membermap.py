import sys,pickle,json,re,difflib,collections
sys.path.insert(0,'.')
A,B=pickle.load(open('AB.pkl','rb')); m=json.load(open('classmap.json'))
TY=re.compile(r'L([^;<]+)([;<])')
def mdesc(d): return TY.sub(lambda x:'L'+m.get(x.group(1),x.group(1))+x.group(2),d)
FM={};MM={};diffcls={}
VOTES=False
def mref(r):
    if r is None: return None
    if r[0] in('R9','R10','R11'):
        o=m.get(r[1],r[1]); nm=r[2]
        if r[0]=='R9': nm=FM.get((r[1],r[2],r[3]),r[2])
        return (r[0],o,nm if not r[1].startswith('com/monmmo/') or r[0]=='R9' else '',mdesc(r[3]))
    if r[0]=='C': return ('C',m.get(r[1],r[1]) if not r[1].startswith('[') else mdesc(r[1]))
    if r[0]=='ID': return ('ID',mdesc(r[2]))
    return r
def nref(r):
    if r is None: return None
    if r[0] in('R10','R11') and r[1].startswith('com/monmmo/'): return (r[0],r[1],'',r[3])
    return r
def sim(fa,fb):
    if fa is None or fb is None: return 0.0
    ra=[mref(x) for x in fa[2]]; rb=[nref(x) for x in fb[2]]
    s1=difflib.SequenceMatcher(None,fa[1],fb[1],autojunk=False).ratio() if len(fa[1])<3000 and len(fb[1])<3000 else (1.0 if fa[0]==fb[0] else 0.5)
    s2=difflib.SequenceMatcher(None,ra,rb,autojunk=False).ratio() if ra or rb else 1.0
    return 0.4*s1+0.6*s2
pairs=[(a,b) for a,b in m.items() if a in A and b in B]
# fields first (order alignment)
for a,b in pairs:
    la,lb=A[a]['fields'],B[b]['fields']
    sa=[(x[0]&8,mdesc(x[2])) for x in la]; sb=[(x[0]&8,x[2]) for x in lb]
    if sa!=sb or [x[1] for x in la]!=[x[1] for x in lb]: diffcls.setdefault(a,set()).add('f')
    sm=difflib.SequenceMatcher(None,sa,sb,autojunk=False)
    for tag,i1,i2,j1,j2 in sm.get_opcodes():
        if tag=='equal' or (tag=='replace' and i2-i1==j2-j1 and all(sa[i]==sb[j] for i,j in zip(range(i1,i2),range(j1,j2)))):
            for i,j in zip(range(i1,i2),range(j1,j2)): FM[(a,la[i][1],la[i][2])]=lb[j][1]
for a,b in pairs:
    ca,cb=A[a],B[b]; la,lb=ca['methods'],cb['methods']
    ka=[(x[0]&8,mdesc(x[2]),x[1] if x[1].startswith('<') else '') for x in la]
    kb=[(x[0]&8,x[2],x[1] if x[1].startswith('<') else '') for x in lb]
    if ka==kb and [x[1] for x in la]==[x[1] for x in lb]:
        for x in la: MM[(a,x[1],x[2])]=x[1]
        continue
    diffcls.setdefault(a,set()).add('m')
    groups={}
    for i,k in enumerate(ka): groups.setdefault(k,[[],[]])[0].append(i)
    for j,k in enumerate(kb): groups.setdefault(k,[[],[]])[1].append(j)
    for k,(ia,jb) in groups.items():
        if not ia or not jb: continue
        if len(ia)==1 and len(jb)==1:
            MM[(a,la[ia[0]][1],la[ia[0]][2])]=lb[jb[0]][1]; continue
        sc=[]
        for i in ia:
            fa=ca['mfeat'].get((la[i][1],la[i][2]))
            for j in jb:
                fb=cb['mfeat'].get((lb[j][1],lb[j][2]))
                s=sim(fa,fb)
                if la[i][1]==lb[j][1]: s+=0.02
                sc.append((s,i,j))
        sc.sort(reverse=True); ui=set(); uj=set()
        for s,i,j in sc:
            if i in ui or j in uj or s<0.55: continue
            MM[(a,la[i][1],la[i][2])]=lb[j][1]; ui.add(i); uj.add(j)
# Classes whose complete method table stayed in the same order admit an exact
# positional mapping. This is stronger evidence than similarity scores when
# obfuscation renamed many methods but kept their descriptors unchanged.
for old_name, new_name in pairs:
    old_fields = A[old_name]['fields']
    new_fields = B[new_name]['fields']
    if len(old_fields) == len(new_fields) and all(
        (old[0] & 8) == (new[0] & 8) and mdesc(old[2]) == new[2]
        for old, new in zip(old_fields, new_fields)
    ):
        for old, new in zip(old_fields, new_fields):
            FM[(old_name, old[1], old[2])] = new[1]
    old_methods = A[old_name]['methods']
    new_methods = B[new_name]['methods']
    if len(old_methods) != len(new_methods):
        continue
    if all((old[0] & 8) == (new[0] & 8) and mdesc(old[2]) == new[2]
           for old, new in zip(old_methods, new_methods)):
        for old, new in zip(old_methods, new_methods):
            MM[(old_name, old[1], old[2])] = new[1]
pickle.dump((FM,MM,diffcls),open('members.pkl','wb'))
print('fields',len(FM),'methods',len(MM),'classes with member changes',len(diffcls))
# structural votes (vote.py) win over similarity guesses
import os
if os.path.exists('votes.pkl'):
    FV,MV=pickle.load(open('votes.pkl','rb')); chg=0
    for store,V,kind in((FM,FV,'fields'),(MM,MV,'methods')):
        best=collections.defaultdict(list)
        for (o,n,d),c in V.items():
            if o not in m or o not in A or m[o] not in B: continue
            if not any(x[1]==n and x[2]==d for x in A[o][kind]): continue
            for (bo,bn),w in c.items():
                if bo==m[o] and any(x[1]==bn and x[2]==mdesc(d) for x in B[bo][kind]): best[o].append((w/sum(c.values()),w,n,d,bn))
        for o,l in best.items():
            ua=set();ub=set();l.sort(reverse=True)
            for p,w,n,d,bn in l:
                if (n,d) in ua or (bn,d) in ub or p<0.5: continue
                ua.add((n,d)); ub.add((bn,d))
                if store.get((o,n,d))!=bn:
                    for x in A[o][kind]:
                        if x[2]==d and (x[1],d)!=(n,d) and store.get((o,x[1],d))==bn: del store[(o,x[1],d)]
                    store[(o,n,d)]=bn; chg+=1
    print('vote changes',chg)
# collisions: an old member with no counterpart must not keep a name 0.2.230 reuses for something else.
P=pickle.load(open('P.pkl','rb')); ren=0
def mk(store,a,n,d,b,kind):
    global ren
    have={(x[1],x[2]) for x in B[b][kind]}
    if (n,mdesc(d)) in have: store[(a,n,d)]='dgOld_'+n; ren+=1
for a,b in pairs:
    for kind,store in(('fields',FM),('methods',MM)):
        for x in A[a][kind]:
            if x[1].startswith('<') or (a,x[1],x[2]) in store: continue
            mk(store,a,x[1],x[2],b,kind)
        if a in P:
            stock={(x[1],x[2]) for x in A[a][kind]}
            for x in P[a][kind]:
                if (x[1],x[2]) not in stock and not x[1].startswith('<'):
                    if (x[1],mdesc(x[2])) in {(y[1],y[2]) for y in B[b][kind]}: store[(a,x[1],x[2])]='dgNew_'+x[1]; ren+=1; print('patch-only collision',a,x[1],x[2])
pickle.dump((FM,MM,diffcls),open('members.pkl','wb')); print('renamed to avoid collisions',ren)
