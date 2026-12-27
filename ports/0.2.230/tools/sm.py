import subprocess,sys,re,zipfile
J,N,T=sys.argv[1:4]
def dis(jar,c):
    return subprocess.run([J+'/javap','-p','-c','-cp',jar,c.replace('/','.')],capture_output=True,text=True).stdout
def order(t):
    # (enum constant, case number) pairs in initialiser order
    r=[]; k=None
    for l in t.split('\n'):
        m=re.search(r'Field com/monmmo/d/(\w)\.(\w+):',l)
        if m and m.group(1)=='a': k=m.group(2)
        m=re.search(r': (?:iconst_(\d)|bipush\s+(\d+))',l)
        if m and k: r.append((k,int(m.group(1) or m.group(2)))); k=None
    return r
z=zipfile.ZipFile(N); names=[n[:-6] for n in z.namelist() if n.startswith('com/monmmo/client/af/h/') and n.endswith('.class')]
for own in ('el','fz','q','ed','bv'):
    c=[n for n in names if n.startswith('com/monmmo/client/af/h/'+own+'$') and b'com/monmmo/d/a' in z.read(n+'.class')]
    for n in c:
        o=order(dis(N,n)); 
        if o: print('stock',n[23:],o)
t=zipfile.ZipFile(T)
for n in ('el$WhenMappings','fz$WhenMappings','q$d','ed$e'):
    print('ours ',n,order(dis(T,'com/monmmo/client/af/h/'+n)))
