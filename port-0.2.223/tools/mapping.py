import sys,pickle,collections,json
sys.path.insert(0,'.')
from cls import norm
r=pickle.load(open('match.pkl','rb')); A,B=pickle.load(open('AB.pkl','rb'))
pairs=sorted(((s,a,b) for a,l in r.items() for s,b in l),reverse=True)
m={};used=set()
for s,a,b in pairs:
    if a in m or b in used or s<0.5: continue
    m[a]=b; used.add(b)
# nesting consistency: inner class X$y should map to M(X)$z
bad=[(a,b) for a,b in m.items() if ('$' in a)!=('$' in b) or ('$' in a and m.get(a.split('$')[0])!=b.split('$')[0])]
print('mapped',len(m),'of',len(A),'unmapped',len(A)-len(m),'nest-inconsistent',len(bad))
print(bad[:10])
hist=collections.Counter(round(s,1) for s,a,b in pairs if m.get(a)==b)
print(sorted(hist.items()))
json.dump(m,open('classmap.json','w'),indent=0)
