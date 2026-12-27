"""in out stock226 stock230 released-patch: skin.properties = stock 0.2.230 text + every key our patch changed or added; no key from the game is lost."""
import sys,zipfile
i,o,a,b,res=sys.argv[1:6]; N='skins/testmmo/skin.properties'
def kv(t):
    d={}
    for l in t.split('\n'):
        l=l.rstrip('\r')
        if l.strip() and not l.lstrip().startswith('#') and '=' in l: k=l.split('=',1)[0].strip(); d[k]=l
    return d
rd=lambda p:zipfile.ZipFile(p).read(N).decode('utf8')
s,n,z=kv(rd(a)),rd(b),zipfile.ZipFile(i); R=zipfile.ZipFile(res); p=kv(R.read(N).decode('utf8')); val=lambda l:l.split('=',1)[1].strip()
ours={k:l for k,l in p.items() if k not in s or val(s[k])!=val(l)}; out=[]; used=set()
for l in n.split('\n'):
    k=l.split('=',1)[0].strip() if '=' in l and not l.lstrip().startswith('#') else None
    if k in ours: out.append(ours[k]); used.add(k)
    else: out.append(l.rstrip('\r'))
rest=[l for k,l in ours.items() if k not in used]
t='\n'.join(out).rstrip('\n')+'\n\n# -- Dark Glass: keys the game no longer ships but our classes may read\n'+'\n'.join(rest)+'\n'
print('skin: changed',len(used),'added',len(rest))
with zipfile.ZipFile(o,'w',zipfile.ZIP_DEFLATED) as w:
    for e in z.infolist():
        if e.filename.endswith('.class'): w.writestr(e.filename,z.read(e))
    for e in R.infolist():   # artwork and other resources come from the released patch jar
        if not e.filename.endswith(('.class','/')): w.writestr(e.filename, t if e.filename==N else R.read(e), zipfile.ZIP_STORED if e.filename.endswith(('.png','.ogg')) else None)
