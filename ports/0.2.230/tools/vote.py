"""Refine classmap/members: methods with the same opcode sequence vote for class, field and method pairs."""
import pickle,json,re,collections,difflib,sys
A,B=pickle.load(open('AB.pkl','rb')); m=json.load(open('classmap.json')); FM,MM,D=pickle.load(open('members.pkl','rb'))
TY=re.compile(r'L([^;<]+);'); own=lambda s:s.startswith('com/monmmo/')
SH=re.compile(r'Lcom/monmmo/[^;]*;'); shape=lambda d:SH.sub('LX;',d)
def run():
    CV=collections.defaultdict(collections.Counter); FV=collections.defaultdict(collections.Counter); MV=collections.defaultdict(collections.Counter)
    def cv(x,y,w=1):
        x=x.strip('['); y=y.strip('[')
        if x.startswith('L') and x.endswith(';'): x,y=x[1:-1],y[1:-1]
        if own(x) and own(y): CV[x][y]+=w
    def dv(d1,d2):
        a=TY.findall(d1); b=TY.findall(d2)
        if len(a)==len(b):
            for x,y in zip(a,b): cv(x,y)
    def refs(ra,rb):
        for x,y in zip(ra,rb):
            if x is None or y is None or x[0]!=y[0]: continue
            if x[0]=='C': cv(x[1],y[1])
            elif x[0] in('R9','R10','R11'):
                if shape(x[3])!=shape(y[3]): continue
                cv(x[1],y[1]); dv(x[3],y[3])
                if own(x[1]) and own(y[1]) and not x[2].startswith('<'): (FV if x[0]=='R9' else MV)[(x[1],x[2],x[3])][(y[1],y[2])]+=1
    for a,b in m.items():
        if a not in A or b not in B: continue
        fa,fb=A[a]['mfeat'],B[b]['mfeat']; by=collections.defaultdict(list)
        for k,v in fb.items(): by[(v[1],shape(k[1]))].append((k,v))
        ca=collections.Counter((v[1],shape(k[1])) for k,v in fa.items())
        for k,v in fa.items():
            key=(v[1],shape(k[1])); c=by.get(key,[])
            if len(c)==1 and ca[key]==1 and len(v[1])>2:
                refs(v[2],c[0][1][2]); dv(k[1],c[0][0][1])
                if not k[0].startswith('<'): MV[(a,k[0],k[1])][(b,c[0][0][0])]+=3
            else:
                n=MM.get((a,k[0],k[1])); 
                if n:
                    for kk,vv in c:
                        if kk[0]==n: refs(v[2],vv[2])
    return CV,FV,MV
manual=json.load(open('manual.json')) if __import__('os').path.exists('manual.json') else {}
for rnd in range(4):
    CV,FV,MV=run(); ch=0; inv={v:k for k,v in m.items()}
    for x,c in CV.items():
        y,n=c.most_common(1)[0]; tot=sum(c.values())
        if x in A and y in B and m.get(x)!=y and n>=2 and n/tot>=0.7:
            o=inv.get(y)
            if o and o!=x:
                on=CV[o][y] if o in CV else 0
                if on>=n: continue
                m.pop(o,None)
            if rnd==0 or x not in m: print('class',x,m.get(x),'->',y,n,tot)
            m[x]=y; inv[y]=x; ch+=1
    for a in A:   # lone children of mapped parents
        if a not in m and '$' in a and a.rsplit('$',1)[0] in m:
            pb=m[a.rsplit('$',1)[0]]; ka=[x for x in A if x not in m and x.rsplit('$',1)[0]==a.rsplit('$',1)[0]]; used=set(m.values()); kb=[y for y in B if y not in used and '$' in y and y.rsplit('$',1)[0]==pb]
            if len(ka)==1 and len(kb)==1: m[a]=kb[0]; ch+=1; print('child',a,'->',kb[0])
    m.update(manual); print('round',rnd,'changes',ch)
    if not ch: break
def md(d): return TY.sub(lambda x:'L'+m.get(x.group(1),x.group(1))+';',d)
json.dump(m,open('classmap.json','w'),indent=0)
# member votes become overrides consumed by membermap
FO={k:c.most_common(1)[0][0] for k,c in FV.items()}; MO={k:c.most_common(1)[0][0] for k,c in MV.items()}
pickle.dump((FV,MV),open('votes.pkl','wb')); print('mapped',len(m),'member votes',len(FO),len(MO))
