import struct,zipfile,re,sys,pickle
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
        elif t==16: cp[k]=('MT',None); i+=3
        elif t in(17,18): cp[k]=('ID',None); i+=5
        elif t in(19,20): cp[k]=('M',None); i+=3
        else: raise ValueError(t)
        k+=1
    u=lambda x:cp[x][1]
    acc,this,sup=struct.unpack_from('>HHH',b,i); i+=6
    ni=struct.unpack_from('>H',b,i)[0]; i+=2
    ifs=[u(cp[struct.unpack_from('>H',b,i+2*j)[0]][1]) for j in range(ni)]; i+=2*ni
    def members(i):
        c=struct.unpack_from('>H',b,i)[0]; i+=2; out=[]
        for _ in range(c):
            a,nm,ds,ac=struct.unpack_from('>HHHH',b,i); i+=8
            for _ in range(ac):
                an,l=struct.unpack_from('>HI',b,i); i+=6+l
            out.append((a,u(nm),u(ds)))
        return out,i
    fields,i=members(i); methods,i=members(i)
    strings=set(); refs=set()
    for e in cp:
        if not e: continue
        if e[0]=='S': strings.add(u(e[1]))
        if e[0] in('R9','R10','R11'):
            c,nt=e[1]; owner=u(cp[c][1]); nm,ds=cp[nt][1]; refs.add((owner,u(nm),u(ds)))
    for x in list(strings):
        if '\x01' in x or '\x02' in x:
            for part in re.split('[\x01\x02]',x):
                if len(part)>=2: strings.add(part)
    return dict(name=u(cp[this][1]),acc=acc,sup=u(cp[sup][1]) if sup else None,ifs=ifs,fields=fields,methods=methods,strings=strings,refs=refs,size=len(b))
def load(jar,own):
    z=zipfile.ZipFile(jar) if isinstance(jar,str) else jar; out={}
    for n in z.namelist():
        if n.endswith('.class') and own(n[:-6]):
            try: c=parse(z.read(n)); out[c['name']]=c
            except Exception as e: pass
    return out
if __name__=='__main__':
    which=sys.argv[1]
    if which=='d': own=lambda n:n.startswith('com/monmmo/client/')
    else: own=lambda n:('/' not in n) or n.startswith('com/monmmo/')
    d=load(sys.argv[2],own); pickle.dump(d,open(sys.argv[3],'wb')); print(len(d))
