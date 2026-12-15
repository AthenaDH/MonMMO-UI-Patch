import struct,zipfile,re,sys,csv,pickle,collections,json
sys.path.insert(0,'/root/scripts/lib')
from bcode import insns
LIB=('java/','javax/','kotlin/','kotlinx/','com/badlogic/','io/netty/','org/','android/','ch/qos/','androidx/')
RX=re.compile(r'L([^;]+);')
def lo(d): return RX.sub('L',d)
def parse(b):
    n=struct.unpack_from('>H',b,8)[0]; i=10; cp=[None]*n; k=1
    while k<n:
        t=b[i]
        if t==1: l=struct.unpack_from('>H',b,i+1)[0]; cp[k]=('U',b[i+3:i+3+l].decode('utf8','replace')); i+=3+l
        elif t in(3,4): cp[k]=('I',struct.unpack_from('>i',b,i+1)[0]); i+=5
        elif t in(5,6): cp[k]=('L',0); i+=9; k+=1
        elif t==7: cp[k]=('C',struct.unpack_from('>H',b,i+1)[0]); i+=3
        elif t==8: cp[k]=('S',struct.unpack_from('>H',b,i+1)[0]); i+=3
        elif t in(9,10,11): cp[k]=('R'+str(t),struct.unpack_from('>HH',b,i+1)); i+=5
        elif t==12: cp[k]=('N',struct.unpack_from('>HH',b,i+1)); i+=5
        elif t==15: cp[k]=('MH',None); i+=4
        elif t==16: cp[k]=('MT',None); i+=3
        elif t in(17,18): cp[k]=('ID',struct.unpack_from('>HH',b,i+1)); i+=5
        elif t in(19,20): cp[k]=('M',None); i+=3
        else: raise ValueError(t)
        k+=1
    u=lambda x:cp[x][1]
    def desc(k):
        e=cp[k]
        if e is None: return None
        if e[0]=='S': return ('S',u(e[1]))
        if e[0]=='I': return ('I',e[1])
        if e[0]=='C': return ('C',u(e[1]))
        if e[0] in('R9','R10','R11'):
            c,nt=e[1]; nm,ds=cp[nt][1]; return (e[0],u(cp[c][1]),u(nm),u(ds))
        return None
    acc,this,sup=struct.unpack_from('>HHH',b,i); i+=6
    ni=struct.unpack_from('>H',b,i)[0]; i+=2+2*ni
    def members(i,isM):
        c=struct.unpack_from('>H',b,i)[0]; i+=2; out=[]
        for _ in range(c):
            a,nm,ds,ac=struct.unpack_from('>HHHH',b,i); i+=8; code=None
            for _ in range(ac):
                an,l=struct.unpack_from('>HI',b,i)
                if isM and cp[an][1]=='Code': cl=struct.unpack_from('>I',b,i+10)[0]; code=b[i+14:i+14+cl]
                i+=6+l
            out.append((a,u(nm),u(ds),code))
        return out,i
    fields,i=members(i,False); methods,i=members(i,True)
    bsm=[]
    try:
        ac=struct.unpack_from('>H',b,i)[0]; i+=2
        for _ in range(ac):
            an,l=struct.unpack_from('>HI',b,i)
            if cp[an][1]=='BootstrapMethods':
                j=i+6; nb=struct.unpack_from('>H',b,j)[0]; j+=2
                for _ in range(nb):
                    mref,na=struct.unpack_from('>HH',b,j); j+=4; args=[struct.unpack_from('>H',b,j+2*x)[0] for x in range(na)]; j+=2*na
                    bsm.append(args)
            i+=6+l
    except Exception: pass
    def indy_strings(ci):
        e=cp[ci]
        if not e or e[0]!='ID': return []
        out=[]
        for a in (bsm[e[1][0]] if e[1][0]<len(bsm) else []):
            x=cp[a]
            if x and x[0]=='S':
                for part in re.split('[\\x01\\x02]',u(x[1])):
                    if part: out.append(part)
        return out
    feats={}
    for a,nm,ds,code in methods:
        st=set();lib=set();fr=[];mr=[];ints=set();n=0
        if code:
            for op,ci in insns(code):
                n+=1
                if ci is None: continue
                if op==0xba:
                    for x in indy_strings(ci): st.add(x)
                    continue
                d=desc(ci)
                if not d: continue
                if d[0]=='S': st.add(d[1])
                elif d[0]=='I': ints.add(d[1])
                elif d[0] in('R10','R11') or d[0]=='R9':
                    if d[1].startswith(LIB): lib.add((d[1],d[2],lo(d[3])))
                    elif d[0]=='R9': fr.append((d[1],d[2],d[3]))
                    else: mr.append((d[1],d[2],lo(d[3])))
        feats[(nm,ds)]=dict(st=st,lib=lib,fr=fr,mr=mr,ints=ints,n=n,acc=a)
    return dict(name=u(cp[this][1]),fields=[(a,n,d) for a,n,d,_ in fields],methods=[(a,n,d) for a,n,d,_ in methods],feats=feats)
def load(jar,names):
    z=zipfile.ZipFile(jar); out={}
    for n in names:
        try: out[n]=parse(z.read(n+'.class'))
        except KeyError: pass
    return out
def jac(a,b):
    u=len(a|b); return len(a&b)/u if u else 1.0
def msim(x,y,cmap):
    s=0.35*jac(x['st'],y['st'])+0.3*jac(x['lib'],y['lib'])+0.1*jac(x['ints'],y['ints'])
    ln=min(x['n'],y['n'])/max(x['n'],y['n'],1)
    s+=0.1*ln
    # own callee classes mapped
    ma={cmap.get(o,'?') for o,_,_ in x['mr']}; mb={o for o,_,_ in y['mr']}
    s+=0.15*jac(ma,mb)
    return s
def mdesc(d,cmap):
    return RX.sub(lambda m:'L'+(cmap.get(m.group(1),m.group(1)))+';',d)
def map_pair(dc,ac,cmap):
    # methods grouped by loose desc
    ga=collections.defaultdict(list); gb=collections.defaultdict(list)
    for a,n,d in dc['methods']: ga[(mdesc(d,cmap),n if n.startswith('<') else '')].append((n,d))
    for a,n,d in ac['methods']: gb[(d,n if n.startswith('<') else '')].append((n,d))
    mm={}; info={}
    for k,la in ga.items():
        lb=gb.get(k,[])
        if not lb: continue
        if len(la)==1 and len(lb)==1:
            mm[la[0]]=lb[0]; info[la[0]]=('unique-signature',1.0); continue
        sc=sorted(((msim(dc['feats'][x],ac['feats'][y],cmap),x,y) for x in la for y in lb),key=lambda t:-t[0])
        ux=set();uy=set()
        for s,x,y in sc:
            if x in ux or y in uy or s<0.3: continue
            mm[x]=y; info[x]=('features',round(s,2)); ux.add(x); uy.add(y)
    # second pass: methods whose descriptors contain still-unmapped classes -> loose descriptors (object types collapsed)
    ud=[x for x in dc['methods'] if (x[1],x[2]) not in mm]; mu={y for y in mm.values()}
    ua_=[x for x in ac['methods'] if (x[1],x[2]) not in mu]
    ga2=collections.defaultdict(list); gb2=collections.defaultdict(list)
    for a,n,d in ud: ga2[(lo(d),n if n.startswith('<') else '')].append((n,d))
    for a,n,d in ua_: gb2[(lo(d),n if n.startswith('<') else '')].append((n,d))
    for k,la in ga2.items():
        lb=gb2.get(k,[])
        if not lb: continue
        if len(la)==1 and len(lb)==1:
            mm[la[0]]=lb[0]; info[la[0]]=('unique-loose',0.5); continue
        sc=sorted(((msim(dc['feats'][x],ac['feats'][y],cmap),x,y) for x in la for y in lb),key=lambda t:-t[0])
        ux=set();uy=set()
        for s_,x,y in sc:
            if x in ux or y in uy or s_<0.45: continue
            mm[x]=y; info[x]=('features-loose',round(s_,2)); ux.add(x); uy.add(y)
    # fields: align the ordered field accesses of matched methods, vote, then 1-1 assignment (exact types)
    exa={n:mdesc(d,cmap) for a,n,d in dc['fields']}; exb={n:d for a,n,d in ac['fields']}
    votes=collections.Counter()
    for x,y in mm.items():
        fx=[f for f in dc['feats'][x]['fr'] if f[0]==dc['name']]; fy=[f for f in ac['feats'][y]['fr'] if f[0]==ac['name']]
        if len(fx)==len(fy):
            for a,b in zip(fx,fy):
                if mdesc(a[2],cmap)==b[2]: votes[(a[1],b[1])]+=1
    fm={}; ua=set(); ub=set()
    for (a,b),v in sorted(votes.items(),key=lambda t:-t[1]):
        if a in ua or b in ub or a not in exa or b not in exb: continue
        # reject if another candidate for the same desktop field has an equal vote (ambiguous)
        rivals=[(bb,vv) for (aa,bb),vv in votes.items() if aa==a and bb!=b and vv==v and bb not in ub]
        rivalsB=[(aa,vv) for (aa,bb),vv in votes.items() if bb==b and aa!=a and vv==v and aa not in ua]
        if rivals or rivalsB: continue
        fm[a]=(b,'usage',v); ua.add(a); ub.add(b)
    ex_a=collections.defaultdict(list); ex_b=collections.defaultdict(list)
    for n in exa:
        if n not in ua: ex_a[exa[n]].append(n)
    for n in exb:
        if n not in ub: ex_b[exb[n]].append(n)
    for t,la in ex_a.items():
        lb=ex_b.get(t,[])
        if len(la)==1 and len(lb)==1: fm[la[0]]=(lb[0],'unique-type',0)
    lx_a=collections.defaultdict(list); lx_b=collections.defaultdict(list)
    for n in exa:
        if n not in ua and n not in fm: lx_a[lo(exa[n])].append(n)
    fmb={v[0] for v in fm.values()}
    for n in exb:
        if n not in ub and n not in fmb: lx_b[lo(exb[n])].append(n)
    for t,la in lx_a.items():
        lb=lx_b.get(t,[])
        if len(la)==1 and len(lb)==1: fm[la[0]]=(lb[0],'unique-loose',0)
    return mm,info,fm
if __name__=='__main__':
    rows=list(csv.DictReader(open('/mnt/project-files/android-decompile/class-map.csv')))
    cmap={'com/monmmo/client/'+r['desktop_0.2.223']:r['android'] for r in rows if r['confidence'] in('high','medium')}
    EXTRA={'z/g/aa','z/g/af','z/g/ai','z/g/at','z/g/bd','z/aa','z/af','z/ai','z/at','z/bd','z/az','z/w'}
    want=[r for r in rows if (r['desktop_0.2.222_name'] or r['desktop_0.2.223'] in EXTRA) and r['confidence'] in('high','medium')]
    wn=[ 'com/monmmo/client/'+r['desktop_0.2.223'] for r in want]
    an=[r['android'] for r in want]
    D=load('/mnt/user-data/uploads/MonMMO/app/client-0.2.223.jar',wn)
    A=load('/root/work/d2j-out/android.jar',an)
    out=[]; stats=collections.Counter()
    for r in want:
        dn='com/monmmo/client/'+r['desktop_0.2.223']
        if dn not in D or r['android'] not in A: continue
        mm,info,fm=map_pair(D[dn],A[r['android']],cmap)
        tot=len(D[dn]['methods'])
        for x,y in sorted(mm.items()):
            out.append([r['desktop_0.2.223'],r['android'],'method',x[0],x[1],y[0],info[x][0],info[x][1]]); stats['m']+=1
        for n,(b,why,c) in sorted(fm.items()):
            out.append([r['desktop_0.2.223'],r['android'],'field',n,'',b,why,c]); stats['f']+=1
    with open('/mnt/project-files/android-decompile/member-map.csv','w',newline='') as f:
        w=csv.writer(f); w.writerow(['desktop_class','android_class','kind','desktop_member','desktop_descriptor','android_member','basis','score/count']); w.writerows(out)
    print(stats,len(want))
