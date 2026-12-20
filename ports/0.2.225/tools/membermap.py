import sys,pickle,json,re,difflib
sys.path.insert(0,'.')
A,B=pickle.load(open('AB.pkl','rb')); m=json.load(open('classmap.json'))
TY=re.compile(r'L([^;<]+)([;<])')
def mdesc(d): return TY.sub(lambda x:'L'+m.get(x.group(1),x.group(1))+x.group(2),d)
FM={};MM={};diffcls={}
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
# A new private overload in 0.2.225 resembles the old public species-name method.
# Keep the public target so menu callers do not cross a private access boundary.
MM[('com/monmmo/client/z/m', 'b', '(I)Ljava/lang/String;')] = 'b'
# These old methods no longer exist upstream, but patched callers still use them.
# Unique names prevent them from colliding with newly shifted obfuscated methods.
MM[('com/monmmo/client/z/g/de', 'a', '()Lcom/badlogic/gdx/graphics/Color;')] = 'dgLegacyColor'
MM[('com/monmmo/client/z/g/bu', 'b', '(I)Z')] = 'dgLegacyFlag'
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
d='com/monmmo/client/z/g/da'
for k,v in MM.items():
    if k[0]==d and k[2].endswith(')Lcom/monmmo/client/z/l/a;'): print(k[1],k[2],'->',v)
