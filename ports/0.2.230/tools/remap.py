import struct,re,pickle,json,sys
sys.path.insert(0,'.')
A,B=pickle.load(open('AB.pkl','rb')); m=json.load(open('classmap.json')); FM,MM,_=pickle.load(open('members.pkl','rb'))
P=pickle.load(open('P.pkl','rb'))
TY=re.compile(r'L([^;<]+)([;<])')
import collections
_pc=collections.Counter((a.rsplit('/',1)[0],b.rsplit('/',1)[0]) for a,b in m.items() if '$' not in a)
PKGMAP={}
for (a,b),n in sorted(_pc.items(),key=lambda x:-x[1]):
    if a not in PKGMAP: PKGMAP[a]=b
def _ext():
    taken=set(m.values())|set(B)
    for p in sorted(P, key=lambda x:x.count('$')):
        if p in A: continue
        if '$' not in p:
            pk,nm=p.rsplit('/',1); m[p]=PKGMAP.get(pk,pk)+'/'+nm; taken.add(m[p]); continue
        o,suf=p.rsplit('$',1); no=m.get(o,o); cand=no+'$'+suf
        if cand in taken: cand=no+'$dg_'+suf
        m[p]=cand; taken.add(cand)
_ext()
def mcls(n):
    if n.startswith('['): return mdesc(n)
    return m.get(n,n)
def mdesc(d): return TY.sub(lambda x:'L'+m.get(x.group(1),x.group(1))+x.group(2),d)
UNRES=set()
C_='com/monmmo/client/'
STRMAP={}
def info(c): return P.get(c) or A.get(c)
def resolve(owner,name,desc,kind,seen=None):
    """name in 223 for member (owner,name,desc) using 222 names"""
    if name.startswith('<'): return name
    store=FM if kind=='f' else MM
    stack=[owner]; seen=set()
    while stack:
        c=stack.pop(0)
        if c in seen or c is None: continue
        seen.add(c)
        if (c,name,desc) in store: return store[(c,name,desc)]
        ci=info(c)
        if ci is None: continue
        # declared here but unmapped (new in patch, or removed in 223)
        if c in A and any(x[1]==name and x[2]==desc for x in (A[c]['fields'] if kind=='f' else A[c]['methods'])):
            UNRES.add((c,name,desc)); return name
        stack.append(ci['sup']); stack.extend(ci['ifs'])
    return name
def remap_class(b):
    n=struct.unpack_from('>H',b,8)[0]; i=10; cp=[None]*n; k=1
    while k<n:
        t=b[i]; st=i
        if t==1: l=struct.unpack_from('>H',b,i+1)[0]; i+=3+l
        elif t in(3,4,9,10,11,12,17,18): i+=5
        elif t in(5,6): i+=9
        elif t in(7,8,16,19,20): i+=3
        elif t==15: i+=4
        cp[k]=[t,b[st:i]]
        if t in(5,6): k+=1
        k+=1
    rest=b[i:]
    U=lambda x: cp[x][1][3:].decode('utf8')
    def h(e,o): return struct.unpack_from('>H',e[1],o)[0]
    new=[]; ucache={}
    def addu(s):
        if s in ucache: return ucache[s]
        e=s.encode('utf8'); idx=n+len(new); new.append(bytes([1])+struct.pack('>H',len(e))+e); ucache[s]=idx; return idx
    natc={}
    def addnat(nm,ds):
        key=(nm,ds)
        if key in natc: return natc[key]
        idx=n+len(new); new.append(b'\0'); natc[key]=idx
        new[idx-n]=bytes([12])+struct.pack('>HH',addu(nm),addu(ds)); return idx
    clsname=lambda ci: U(h(cp[ci],1))
    orig_cls={k:clsname(k) for k in range(1,n) if cp[k] and cp[k][0]==7}
    this_idx=struct.unpack_from('>H',rest,2)[0]; this=orig_cls[this_idx]; this0=this
    # member refs
    for k in range(1,n):
        e=cp[k]
        if e and e[0] in(9,10,11):
            ci,nt=struct.unpack_from('>HH',e[1],1); owner=orig_cls[ci]
            nm=U(h(cp[nt],1)); ds=U(h(cp[nt],3))
            if owner.startswith('['): newn=nm
            else: newn=resolve(owner,nm,ds,'f' if e[0]==9 else 'm')
            e[1]=bytes([e[0]])+struct.pack('>HH',ci,addnat(newn,mdesc(ds)))
        elif e and e[0]==18:
            bm,nt=struct.unpack_from('>HH',e[1],1); nm=U(h(cp[nt],1)); ds=U(h(cp[nt],3))
            ret=ds.split(')')[1]
            if ret.startswith('L') and ret[1:-1] in A:
                # functional interface method
                im=[x for x in A[ret[1:-1]]['methods'] if x[1]==nm and not (x[0]&8)]
                if len(im)==1: nm=resolve(ret[1:-1],nm,im[0][2],'m')
            e[1]=bytes([18])+struct.pack('>HH',bm,addnat(nm,mdesc(ds)))
        elif e and e[0]==8 and STRMAP.get(this0) and U(h(e,1)) in STRMAP[this0]:
            e[1]=bytes([8])+struct.pack('>H',addu(STRMAP[this0][U(h(e,1))]))
        elif e and e[0]==16:
            e[1]=bytes([16])+struct.pack('>H',addu(mdesc(U(h(e,1)))))
    for k,nm in orig_cls.items():
        cp[k][1]=bytes([7])+struct.pack('>H',addu(mcls(nm)))
    # body
    out=bytearray(rest[:6]); j=6
    ni=struct.unpack_from('>H',rest,j)[0]; out+=rest[j:j+2+2*ni]; j+=2+2*ni
    def attrs(j,ctx,out):
        c=struct.unpack_from('>H',rest,j)[0]; j+=2; items=[]
        for _ in range(c):
            ni,l=struct.unpack_from('>HI',rest,j); nm=U(ni); body=rest[j+6:j+6+l]; j+=6+l
            if nm in('SourceDebugExtension',): continue
            if nm=='Signature':
                body=struct.pack('>H',addu(mdesc(U(struct.unpack_from('>H',body,0)[0]))))
            elif nm=='Code':
                ml,mlo,cl=struct.unpack_from('>HHI',body,0); p=8+cl
                et=struct.unpack_from('>H',body,p)[0]; p+=2+8*et
                sub=bytearray(); cnt=0; ac=struct.unpack_from('>H',body,p)[0]; p+=2
                for _ in range(ac):
                    sn,sl=struct.unpack_from('>HI',body,p); sname=U(sn)
                    if sname in('LocalVariableTable','LocalVariableTypeTable'):
                        lb=bytearray(body[p+6:p+6+sl]); q=2
                        for _ in range(struct.unpack_from('>H',lb,0)[0]):
                            di=struct.unpack_from('>H',lb,q+6)[0]
                            struct.pack_into('>H',lb,q+6,addu(mdesc(U(di)))); q+=10
                        sub+=body[p:p+6]+bytes(lb); cnt+=1
                    else:
                        sub+=body[p:p+6+sl]; cnt+=1
                    p+=6+sl
                body=body[:8+cl+2+8*et]+struct.pack('>H',cnt)+bytes(sub)
            elif nm=='InnerClasses':
                nb=bytearray(body[:2]); q=2
                for _ in range(struct.unpack_from('>H',body,0)[0]):
                    ic,oc,inn,fl=struct.unpack_from('>HHHH',body,q); q+=8
                    if inn and ic:
                        newfull=mcls(orig_cls[ic]); inn=addu(newfull.rsplit('$',1)[-1]) if '$' in newfull else inn
                    nb+=struct.pack('>HHHH',ic,oc,inn,fl)
                body=bytes(nb)
            elif nm=='EnclosingMethod':
                ci,nt=struct.unpack_from('>HH',body,0)
                if nt:
                    mn=U(h(cp[nt],1)); ds=U(h(cp[nt],3))
                    nt=addnat(resolve(orig_cls[ci],mn,ds,'m'),mdesc(ds))
                body=struct.pack('>HH',ci,nt)
            items.append(struct.pack('>HI',ni,len(body))+body)
        out+=struct.pack('>H',len(items))+b''.join(items); return j
    for kind in('f','m'):
        c=struct.unpack_from('>H',rest,j)[0]; out+=rest[j:j+2]; j+=2
        for _ in range(c):
            ac,ni,di=struct.unpack_from('>HHH',rest,j); j+=6
            nm,ds=U(ni),U(di)
            newn=nm if nm.startswith('<') else resolve(this,nm,ds,kind)
            out+=struct.pack('>HHH',ac,addu(newn),addu(mdesc(ds)))
            j=attrs(j,kind,out)
    j=attrs(j,'c',out)
    total=n+len(new); assert total<65535
    head=b[:8]+struct.pack('>H',total)
    return head+b''.join(e[1] if e else b'' for e in cp[1:])+b''.join(new)+bytes(out), mcls(this)
