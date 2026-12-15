import sys,zipfile,glob,os
sys.path.insert(0,'/root/scripts'); import feat
az=zipfile.ZipFile('/root/work/d2j-out/android.jar'); names=set(az.namelist())
cache={}
def cls(n):
    if n in cache: return cache[n]
    f=n+'.class'; c=feat.parse(az.read(f)) if f in names else None; cache[n]=c; return c
def find(o,name,desc,kind):
    seen=set(); st=[o]
    while st:
        n=st.pop()
        if n in seen: continue
        seen.add(n); c=cls(n)
        if c is None:
            if n.startswith(JDK_PREFIX): return ('jdk',0)
            continue
        if n.startswith(JDK_PREFIX): return ('jdk',0)
        for a,nm,ds in (c['fields'] if kind=='f' else c['methods']):
            if nm==name and ds==desc: return (n,a)
        if c['sup']: st.append(c['sup'])
        st+=c['ifs']
    return None
JDK_PREFIX=('java/','javax/')
JDK=('java/','javax/','kotlin/','android/','jdk/','sun/')
bad=0; tot=0
for p in sorted(glob.glob(sys.argv[1]+'/*.class')):
    c=feat.parse(open(p,'rb').read()); me=c['name']
    own={m for m in [me]}
    for o,n,d in sorted(c['refs']):
        if o.startswith('[') or o.startswith(JDK): continue
        tot+=1
        if o==me or o in [os.path.basename(x)[:-6] for x in glob.glob(sys.argv[1]+'/*.class')]: continue   # self / sibling patch classes checked on their own side
        k='m' if '(' in d else 'f'
        if cls(o) is None: print(me,'MISSING CLASS',o,n); bad+=1; continue
        r=find(o,n,d,k)
        if r is None: print(me,'MISSING',k,o+'.'+n+d); bad+=1
print('checked',tot,'problems',bad)
