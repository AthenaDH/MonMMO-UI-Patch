import sys,pickle,json,zipfile
sys.path.insert(0,'.')
from cls import parse,load
A,B=pickle.load(open('AB.pkl','rb')); m=json.load(open('classmap.json'))
z=zipfile.ZipFile(r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/darkglass-backup-2026-12-13/MonMMO-DarkGlass-Patch.jar')
P={}
for n in z.namelist():
    if n.endswith('.class'): c=parse(z.read(n)); P[c['name']]=c
pickle.dump(P,open('P.pkl','wb'))
import re
need=set()
for c in P.values():
    txt=' '.join(list(c['classes'])+[d for o,n,d in c['refs']]+[d for a,n,d in c['fields']+c['methods']]+[o for o,n,d in c['refs']])
    for x in re.findall(r'com/monmmo/client/[A-Za-z0-9_/$]+',txt): need.add(x)
need-= set(k for k in P if k not in A)  # our own new classes
miss=sorted(x for x in need if x in A and x not in m)
notin=sorted(x for x in need if x not in A and x not in P)
print('referenced 222 classes',len([x for x in need if x in A]),'unmapped',len(miss)); print([x[18:] for x in miss])
print('refs not in 222 nor patch',[x[18:] for x in notin][:20])
