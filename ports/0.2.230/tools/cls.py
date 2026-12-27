import struct,zipfile,re
def parse(b):
    n=struct.unpack_from('>H',b,8)[0]; i=10; cp=[None]*n; k=1
    while k<n:
        t=b[i]
        if t==1:
            l=struct.unpack_from('>H',b,i+1)[0]; cp[k]=('U',b[i+3:i+3+l].decode('utf8','replace')); i+=3+l
        elif t in(3,4): cp[k]=('I',b[i+1:i+5]); i+=5
        elif t in(5,6): cp[k]=('L',b[i+1:i+9]); i+=9; k+=1
        elif t==7: cp[k]=('C',struct.unpack_from('>H',b,i+1)[0]); i+=3
        elif t==8: cp[k]=('S',struct.unpack_from('>H',b,i+1)[0]); i+=3
        elif t in(9,10,11): cp[k]=('R'+str(t),struct.unpack_from('>HH',b,i+1)); i+=5
        elif t==12: cp[k]=('N',struct.unpack_from('>HH',b,i+1)); i+=5
        elif t==15: cp[k]=('MH',None); i+=4
        elif t==16: cp[k]=('MT',struct.unpack_from('>H',b,i+1)[0]); i+=3
        elif t in(17,18): cp[k]=('ID',struct.unpack_from('>HH',b,i+1)); i+=5
        elif t in(19,20): cp[k]=('M',None); i+=3
        else: raise ValueError(t)
        k+=1
    u=lambda x:cp[x][1]
    acc,this,sup=struct.unpack_from('>HHH',b,i); i+=6
    ni=struct.unpack_from('>H',b,i)[0]; i+=2
    ifs=[u(cp[struct.unpack_from('>H',b,i+2*j)[0]][1]) for j in range(ni)]; i+=2*ni
    codes={}
    def members(i):
        c=struct.unpack_from('>H',b,i)[0]; i+=2; out=[]
        for _ in range(c):
            a,nm,ds,ac=struct.unpack_from('>HHHH',b,i); i+=8
            for _ in range(ac):
                an,l=struct.unpack_from('>HI',b,i)
                if cp[an][1]=='Code':
                    cl=struct.unpack_from('>I',b,i+10)[0]; codes[(u(nm),u(ds))]=b[i+14:i+14+cl]
                i+=6+l
            out.append((a,u(nm),u(ds)))
        return out,i
    fields,i=members(i); methods,i=members(i)
    strings=set(); refs=set(); classes=set()
    for e in cp:
        if not e: continue
        if e[0]=='S': strings.add(u(e[1]))
        if e[0]=='C': classes.add(u(e[1]))
        if e[0] in('R9','R10','R11'):
            c,nt=e[1]; owner=u(cp[c][1]); nm,ds=cp[nt][1]; refs.add((owner,u(nm),u(ds)))
    def cpdesc(k):
        e=cp[k]
        if e is None: return None
        if e[0]=='C': return ('C',u(e[1]))
        if e[0]=='S': return ('S',u(e[1]))
        if e[0] in('R9','R10','R11'):
            c,nt=e[1]; nm,ds=cp[nt][1]; return (e[0],u(cp[c][1]),u(nm),u(ds))
        if e[0]=='ID': return ('ID',u(cp[e[1][1]][1][0]),u(cp[e[1][1]][1][1]))
        if e[0] in('I','L'): return (e[0],e[1])
        return (e[0],)
    from code import insns
    mfeat={}
    for key,code in codes.items():
        ops=[];mrefs=[]
        try:
            for op,ci in insns(code):
                ops.append(op)
                if ci is not None: mrefs.append(cpdesc(ci))
        except Exception: pass
        mfeat[key]=(len(code),tuple(ops),tuple(mrefs))
    return dict(mfeat=mfeat,name=u(cp[this][1]),acc=acc,sup=u(cp[sup][1]) if sup else None,ifs=ifs,fields=fields,methods=methods,strings=strings,refs=refs,classes=classes,size=len(b))
def load(jar):
    z=zipfile.ZipFile(jar); out={}
    for n in z.namelist():
        if n.endswith('.class') and n.startswith('com/monmmo/client/'):
            c=parse(z.read(n)); out[c['name']]=c
    return out
OWN=re.compile(r'Lcom/monmmo/client/[^;]*;')
def norm(d): return OWN.sub('LX;',d)
