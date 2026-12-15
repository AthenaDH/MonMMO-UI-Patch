"""linkcheck.py <client.jar> <patch.jar> [allow.txt]: resolve every field/method reference between com/monmmo classes of the
combined class path (patch classes replace client classes of the same name). Prints each reference that no class in
the owner's hierarchy declares, with the classes that make it. allow.txt: one "owner.name+desc" per line (# comments)
for known-dead references (only reached from unreferenced client classes). Exit status 1 if anything else is unresolved."""
import struct, sys, zipfile
def parse(data):
    u2=lambda i: struct.unpack_from('>H',data,i)[0]
    n=u2(8); i=10; cp=[None]*n; k=1
    while k<n:
        t=data[i]
        if t==1:
            l=u2(i+1); cp[k]=('u',data[i+3:i+3+l].decode('utf8','replace')); i+=3+l
        elif t in (3,4): i+=5
        elif t in (5,6): i+=9; k+=1
        elif t==7: cp[k]=('c',u2(i+1)); i+=3
        elif t in (8,16,19,20): i+=3
        elif t in (9,10,11): cp[k]=('r',t,u2(i+1),u2(i+3)); i+=5
        elif t==12: cp[k]=('nt',u2(i+1),u2(i+3)); i+=5
        elif t in (17,18): i+=5
        elif t==15: i+=4
        k+=1
    U=lambda x: cp[x][1]
    this=U(cp[u2(i+2)][1]); sup=u2(i+4); sup=U(cp[sup][1]) if sup else None
    ic=u2(i+6); ifs=[U(cp[u2(i+8+2*x)][1]) for x in range(ic)]
    j=i+8+2*ic
    mem=set()
    for kind in 'FM':
        c=u2(j); j+=2
        for _ in range(c):
            acc,ni,di,ac=struct.unpack_from('>HHHH',data,j); j+=8
            mem.add((kind,U(ni),U(di)))
            for _ in range(ac): j+=6+struct.unpack_from('>I',data,j+2)[0]
    refs=set()
    for e in cp:
        if e and e[0]=='r':
            cls=U(cp[e[2]][1]); nt=cp[e[3]]
            refs.add(('F' if e[1]==9 else 'M', cls, U(nt[1]), U(nt[2])))
    return this,sup,ifs,mem,refs
client=zipfile.ZipFile(sys.argv[1]); patch=zipfile.ZipFile(sys.argv[2])
cls={}; origin={}
for zf,tag in ((client,'client'),(patch,'patch')):
    for n in zf.namelist():
        if n.endswith('.class') and n.startswith('com/monmmo/'):
            t,s,i,m,r=parse(zf.read(n)); cls[t]=(s,i,m,r); origin[t]=tag
OBJ={'<init>','equals','hashCode','toString','getClass','clone','finalize','notify','notifyAll','wait'}
def resolve(owner,kind,name,desc,seen=None):
    """True = declared (or cannot be told: library class in the chain), False = certainly missing."""
    seen=seen if seen is not None else set()
    if owner in seen: return False
    seen.add(owner)
    if owner=='java/lang/Object': return kind=='M' and name in OBJ
    if owner not in cls: return True      # JDK / library class: cannot be checked
    s,i,m,_=cls[owner]
    if (kind,name,desc) in m: return True
    for p in ([s] if s else [])+i:
        if resolve(p,kind,name,desc,seen): return True
    return False
bad={}
for t,(s,i,m,refs) in cls.items():
    for kind,owner,name,desc in refs:
        if owner.startswith('['): continue
        if not resolve(owner,kind,name,desc):
            bad.setdefault((owner,kind,name,desc),set()).add(t)
allow=set()
if len(sys.argv)>3:
    for l in open(sys.argv[3]):
        l=l.split('#')[0].strip()
        if l: allow.add(l)
left=0
for (o,k,n,d),users in sorted(bad.items()):
    key=f"{o}.{n}{d}"
    if key in allow: continue
    left+=1
    print(f"{key} ({'field' if k=='F' else 'method'}) <- {', '.join(sorted(users))[:200]}  [owner from {origin.get(o)}; users {','.join(sorted({origin[u] for u in users}))}]")
print(left,'unresolved references over',len(cls),'classes',f'({len(bad)-left} allowed)' if allow else '')
sys.exit(1 if left else 0)
