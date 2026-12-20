import sys,zipfile,pickle
sys.path.insert(0,'.')
from cls import parse
A,B=pickle.load(open('AB.pkl','rb'))
J={}
for n in zipfile.ZipFile(sys.argv[1]).namelist():
    if n.endswith('.class'): c=parse(zipfile.ZipFile(sys.argv[1]).read(n)); J[c['name']]=c
W=dict(B); W.update(J)
miss=set()
def has(c,name,desc,kind):
    seen=set(); st=[c]
    while st:
        x=st.pop()
        if x in seen or x is None: continue
        seen.add(x); ci=W.get(x)
        if ci is None:
            if x in('java/lang/Object','java/lang/Enum','java/lang/Record') and name not in('ordinal','name','hashCode','equals','toString','values','valueOf','compareTo','getClass','clone','getDeclaringClass'): continue
            return True  # other library class: assume ok
        if any(mm[1]==name and mm[2]==desc for mm in (ci['fields'] if kind=='f' else ci['methods'])): return True
        st.append(ci['sup']); st.extend(ci['ifs'])
    return False
for cn,c in J.items():
    for cl in c['classes']:
        b=cl.lstrip('[').strip('L;') if cl.startswith('[') else cl
        if b.startswith('com/monmmo/') and b not in W: miss.add(('CLASS',b,'',cn))
    for o,nm,ds in c['refs']:
        if o.startswith('['): continue
        if o.startswith('com/monmmo/') and o in W:
            kind='f' if not ds.startswith('(') else 'm'
            if not has(o,nm,ds,kind): miss.add(('MEMBER',o,nm+' '+ds,cn))
for x in sorted(miss): print(*x)
print('missing',len(miss))
