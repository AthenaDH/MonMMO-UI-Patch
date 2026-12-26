import sys,zipfile,pickle
sys.path.insert(0,'.')
from cls import parse
A,B=pickle.load(open('AB.pkl','rb'))
z=zipfile.ZipFile(sys.argv[1]); J={}
for n in z.namelist():
    if n.endswith('.class'): c=parse(z.read(n)); J[c['name']]=c
W=dict(B); W.update(J)
pkg=lambda c:c.rsplit('/',1)[0]
top=lambda c:c.split('$')[0]
def find(c,name,desc,kind):
    seen=set(); st=[c]
    while st:
        x=st.pop()
        if x in seen or x is None: continue
        seen.add(x); ci=W.get(x)
        if ci is None: return None
        for mm in (ci['fields'] if kind=='f' else ci['methods']):
            if mm[1]==name and mm[2]==desc: return x,mm[0],ci
        st.append(ci['sup']); st.extend(ci['ifs'])
    return None
bad=set()
for cn,c in J.items():
    for o,nm,ds in c['refs']:
        if o.startswith('[') or not o.startswith('com/monmmo/'): continue
        kind='f' if not ds.startswith('(') else 'm'
        r=find(o,nm,ds,kind)
        if not r: continue
        owner,acc,ci=r
        if top(owner)==top(cn): continue  # nestmates
        if acc&2: bad.add(('PRIVATE',owner,nm,ds,cn,'jar' if owner in J else '223'))
        elif not acc&1 and not acc&4 and pkg(owner)!=pkg(cn): bad.add(('PACKAGE',owner,nm,ds,cn,'jar' if owner in J else '223'))
        elif acc&4 and pkg(owner)!=pkg(cn): bad.add(('PROTECTED?',owner,nm,ds,cn,'jar' if owner in J else '223'))
        if not (ci['acc']&1) and pkg(owner)!=pkg(cn): bad.add(('CLASSPKG',owner,'','',cn,''))
    for cl in c['classes']:
        b=cl.strip('[').strip('L;') if cl.startswith('[') else cl
        ci=W.get(b)
        if ci and b.startswith('com/monmmo/') and not ci['acc']&1 and pkg(b)!=pkg(cn) and top(b)!=top(cn): bad.add(('CLASSPKG',b,'','',cn,'jar' if b in J else '223'))
for x in sorted(bad): print(*[s.replace('com/monmmo/client/','') for s in x])
print('issues',len(bad))
