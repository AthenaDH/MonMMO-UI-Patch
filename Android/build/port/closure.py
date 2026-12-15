import zipfile,sys,csv,collections,re,pickle
sys.path.insert(0,'/root/scripts'); import feat
J='/mnt/user-data/uploads/MonMMO/app/MonMMO-DarkGlass-Patch.jar'
z=zipfile.ZipFile(J)
names=[n[:-6] for n in z.namelist() if n.endswith('.class') and n.startswith('com/monmmo/client/')]
P={n:feat.parse(z.read(n+'.class')) for n in names}
game={n[:-6] for n in zipfile.ZipFile('/mnt/user-data/uploads/MonMMO/app/client-0.2.223.jar').namelist() if n.endswith('.class')}
cm={(r['desktop_0.2.223'] if r['desktop_0.2.223'].startswith('com/monmmo/') else 'com/monmmo/client/'+r['desktop_0.2.223']):r for r in csv.DictReader(open('/mnt/project-files/android-decompile/class-map-v3.csv'))}
own=lambda o:o.startswith('com/monmmo/')
def deps(c):
    s=set()
    for o,n,d in c['refs']:
        if own(o): s.add(o)
        for m in re.findall(r'L(com/monmmo/[^;]+);',d): s.add(m)
    for m in re.findall(r'L(com/monmmo/[^;]+);',' '.join(d for a,n,d in c['fields']+c['methods'])): s.add(m)
    if c['sup'] and own(c['sup']): s.add(c['sup'])
    for i in c['ifs']:
        if own(i): s.add(i)
    return s
def closure(pat):
    roots=[n for n in names if re.match(pat,n)]
    seen=set(); st=list(roots)
    while st:
        n=st.pop()
        if n in seen or n not in P: continue
        seen.add(n); st+=list(deps(P[n]))
    ext=set()
    for n in seen: ext|=deps(P[n])
    return seen,ext-set(names)
if __name__=='__main__':
    seen,ext=closure(sys.argv[1])
    new=[n for n in seen if n not in game]; rep=[n for n in seen if n in game]
    print('patch classes',len(seen),'replacing game',len(rep),'new',len(new),'game refs',len(ext))
    print(collections.Counter(cm[e]['confidence'] if e in cm else 'unmapped' for e in ext))
    for e in sorted(ext|set(rep)):
        r=cm.get(e)
        if not r or r['confidence'] not in('high','medium'): print('  NEED',e[18:],r['confidence'] if r else '-',r['android'] if r else '')
    print('replaced:',sorted(x[18:] for x in rep))
