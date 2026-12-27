"""Order-preserving member alignment (the obfuscator keeps declaration order), then override-family consistency."""
import pickle,json,re,difflib,collections,os,sys
A,B=pickle.load(open('AB.pkl','rb')); m=json.load(open('classmap.json')); P=pickle.load(open('P.pkl','rb'))
pre='com/monmmo/client/'
for a,b in((pre+'z/ak$d$c',pre+'af/al$d$c'),(pre+'z/bl$d$c',pre+'af/bm$d$c'),(pre+'z/e/d$b$c',pre+'af/e/d$b$c')):
    for k in [k for k,v in m.items() if v==b]: del m[k]
    m[a]=b
json.dump(m,open('classmap.json','w'),indent=0)
FM,MM,D=pickle.load(open('members.pkl','rb'))
TY=re.compile(r'L([^;<]+);'); md=lambda d:TY.sub(lambda x:'L'+m.get(x.group(1),x.group(1))+';',d); own=lambda s:s.startswith('com/monmmo/')
def feat(c,k,old):
    f=c['mfeat'].get(k)
    if not f: return None
    r=[]
    for x in f[2]:
        if x is None: r.append(None)
        elif x[0] in('R9','R10','R11'): r.append((x[0][1:] if x[0]=='R9' else 'M',m.get(x[1],x[1]) if old else x[1],'' if own(x[1]) else x[2],md(x[3]) if old else x[3]))
        elif x[0]=='C': r.append(('C',m.get(x[1],x[1]) if old else x[1]))
        elif x[0]=='ID': r.append(('ID',md(x[2]) if old else x[2]))
        else: r.append(x)
    return f[1],tuple(r)
def sim(x,y):
    if x is None or y is None: return 0.5 if x is y else 0.0
    if x==y: return 1.0
    a=collections.Counter(x[1]);b=collections.Counter(y[1]); u=sum((a|b).values()); s=sum((a&b).values())/u if u else 1
    a=collections.Counter(x[0]);b=collections.Counter(y[0]); u=sum((a|b).values()); return 0.7*s+0.3*sum((a&b).values())/u
def dp(la,lb,score):
    n,k=len(la),len(lb); i=0
    prev=[0.0]*(k+1); back=[]
    for i in range(n):
        cur=[0.0]*(k+1); bk=bytearray(k+1); row=score(i)
        for j in range(1,k+1):
            v=prev[j]; w=cur[j-1]; t=0
            if w>v: v=w;t=1
            s=row.get(j-1)
            if s is not None and prev[j-1]+s>v: v=prev[j-1]+s; t=2
            cur[j]=v; bk[j]=t
        prev=cur; back.append(bk)
    i,j=n-1,k; out=[]
    while i>=0 and j>0:
        t=back[i][j]
        if t==2: out.append((i,j-1)); i-=1; j-=1
        elif t==1: j-=1
        else: i-=1
    return out
FV,MV=pickle.load(open('votes.pkl','rb'))
def vf(V,o,x,b,bn):
    c=V.get((o,x[1],x[2])); 
    return c.get((b,bn),0)/sum(c.values()) if c else 0
FN={};MN={}; low=0
for a,b in m.items():
    if a not in A or b not in B: continue
    ca,cb=A[a],B[b]
    for kind in('fields','methods'):
        la=[x for x in ca[kind] if not x[1].startswith('<')]; lb=[x for x in cb[kind] if not x[1].startswith('<')]
        if [(x[0]&8,md(x[2])) for x in la]==[(x[0]&8,x[2]) for x in lb]: pr=[(i,i) for i in range(len(la))]
        else:
            by=collections.defaultdict(list)
            for j,y in enumerate(lb): by[(y[0]&8,y[2])].append(j)
            if kind=='methods':
                fa=[feat(ca,(x[1],x[2]),1) for x in la]; fb=[feat(cb,(y[1],y[2]),0) for y in lb]
                sc=lambda i:{j:0.35+sim(fa[i],fb[j])*1.5+(0.02 if la[i][1]==lb[j][1] else 0)+0.8*vf(MV,a,la[i],b,lb[j][1]) for j in by[(la[i][0]&8,md(la[i][2]))]}
            else: sc=lambda i:{j:1+(0.05 if la[i][1]==lb[j][1] else 0)+0.8*vf(FV,a,la[i],b,lb[j][1])+(0.02 if la[i][0]==lb[j][0] else 0) for j in by[(la[i][0]&8,md(la[i][2]))]}
            pr=dp(la,lb,sc)
        S=FN if kind=='fields' else MN
        for i,j in pr: S[(a,la[i][1],la[i][2])]=lb[j][1]
        # leftovers whose descriptor is unique on both sides (moved in the table)
        ui={i for i,_ in pr}; uj={j for _,j in pr}
        ra=collections.defaultdict(list); rb=collections.defaultdict(list)
        for i,x in enumerate(la):
            if i not in ui: ra[(x[0]&8,md(x[2]))].append(i)
        for j,y in enumerate(lb):
            if j not in uj: rb[(y[0]&8,y[2])].append(j)
        for k,v in ra.items():
            if len(v)==1 and len(rb.get(k,[]))==1:
                i,j=v[0],rb[k][0]
                if kind=='fields' or sim(feat(ca,(la[i][1],la[i][2]),1),feat(cb,(lb[j][1],lb[j][2]),0))>0.5: S[(a,la[i][1],la[i][2])]=lb[j][1]
print('fields',len(FN),'methods',len(MN),'changed vs old',sum(MM.get(k)!=v for k,v in MN.items()))
# override families
def supers(c):
    st=[A[c]['sup']]+list(A[c]['ifs']) if c in A else []
    seen=set()
    while st:
        x=st.pop()
        if x in seen or x not in A: continue
        seen.add(x); yield x; st+= [A[x]['sup']]+list(A[x]['ifs'])
par={}
def f(x):
    while par.get(x,x)!=x: x=par[x]
    return x
decl={c:{(x[1],x[2]) for x in v['methods'] if not x[0]&8 and not x[0]&2 and not x[1].startswith('<')} for c,v in A.items()}
for c in A:
    for s in supers(c):
        for k in decl[c]&decl[s]: par[f((c,)+k)]=f((s,)+k)
fam=collections.defaultdict(list)
for c in A:
    for k in decl[c]:
        if (c,)+k in par or f((c,)+k)!=(c,)+k: fam[f((c,)+k)].append((c,)+k)
fix=0
for r,l in fam.items():
    l=l+[r] if r not in l else l; v=collections.Counter(); 
    for x in l:
        if x in MN: v[MN[x]]+= 0.9 if A[x[0]]['acc']&0x200 else 1
    if len(v)>1:
        w=v.most_common(1)[0][0]
        if fix<12: print('family',r,dict(v))
        for x in l:
            if x in MN: MN[x]=w
        fix+=1
print('families',len(fam),'inconsistent',fix)
# library overrides keep their names
ren=0
for a,b in m.items():
    if a not in A or b not in B: continue
    for kind,S in(('fields',FN),('methods',MN)):
        have={(x[1],x[2]) for x in B[b][kind]}
        stock={(x[1],x[2]) for x in A[a][kind]}
        for x in list(A[a][kind])+[y for y in P.get(a,{}).get(kind,[]) if (y[1],y[2]) not in stock]:
            if x[1].startswith('<') or (a,x[1],x[2]) in S: continue
            if (x[1],md(x[2])) in have: S[(a,x[1],x[2])]=('dgOld_' if (x[1],x[2]) in stock else 'dgNew_')+x[1]; ren+=1
print('collision renames',ren); pickle.dump((FN,MN,D),open('members.pkl','wb'))
