import struct,sys,zipfile,shutil
import importlib.util,os; _sp=importlib.util.spec_from_file_location("bcode",os.path.join(os.path.dirname(os.path.abspath(__file__)),"code.py")); C=importlib.util.module_from_spec(_sp); _sp.loader.exec_module(C)
FIX={'bk':'bx','af':'ai','bd':'bp','ai':'al','at':'aE','x':'y'}
def parse_cp(b):
    n=struct.unpack_from('>H',b,8)[0]; i=10; ents=[None]; k=1
    while k<n:
        t=b[i]
        if t==1:
            l=struct.unpack_from('>H',b,i+1)[0]; ents.append((t,i,b[i+3:i+3+l].decode('utf8','replace'))); i+=3+l
        elif t in(3,4): ents.append((t,i,None)); i+=5
        elif t in(5,6): ents.append((t,i,None)); ents.append(None); i+=9; k+=1
        elif t in(7,8,16,19,20): ents.append((t,i,struct.unpack_from('>H',b,i+1)[0])); i+=3
        elif t==15: ents.append((t,i,None)); i+=4
        else: ents.append((t,i,None)); i+=5
        k+=1
    return n,ents,i
def fix(b):
    b=bytearray(b); n,ents,end=parse_cp(b)
    strs={ents[k][2]:None for k in range(1,n) if ents[k] and ents[k][0]==1}
    sidx={}  # value -> String index
    for k in range(1,n):
        e=ents[k]
        if e and e[0]==8: sidx[ents[e[2]][2]]=k
    # count ldc uses of each String index
    p=end; p+=6; ic=struct.unpack_from('>H',b,p)[0]; p+=2+2*ic
    def skip_members(p):
        cnt=struct.unpack_from('>H',b,p)[0]; p+=2; out=[]
        for _ in range(cnt):
            p+=6; ac=struct.unpack_from('>H',b,p)[0]; p+=2
            for _ in range(ac):
                nm=ents[struct.unpack_from('>H',b,p)[0]][2]; l=struct.unpack_from('>I',b,p+2)[0]
                if nm=='Code': out.append(p+6)
                p+=6+l
        return p,out
    p,_=skip_members(p); p,codes=skip_members(p)
    sites=[]
    for cp0 in codes:
        cl=struct.unpack_from('>I',b,cp0+4)[0]; code=bytes(b[cp0+8:cp0+8+cl])
        L=list(C.insns(code)); off=0; offs=[]
        i=0
        # recompute offsets
        pos=0; ins=[]
        for op,cp in C.insns(code):
            ins.append((pos,op,cp))
            # next pos computed lazily below
        # derive positions by re-walking
        poss=[]; q=0
        while q<cl:
            poss.append(q)
            op=code[q]
            if op==0xaa: r=(q+4)&~3; lo,hi=struct.unpack_from('>ii',code,r+4); q=r+12+4*(hi-lo+1)
            elif op==0xab: r=(q+4)&~3; m=struct.unpack_from('>i',code,r+4)[0]; q=r+8+8*m
            elif op==0xc4: q+=6 if code[q+1]==0x84 else 4
            else: q+=1+C.L[op]
        for j,(pp,(op,cp)) in enumerate(zip(poss,L)):
            if op in(0x12,0x13) and ents[cp] and ents[cp][0]==8:
                v=ents[ents[cp][2]][2]; nxt=L[j+1][0] if j+1<len(L) else None
                sites.append((cp0+8+pp,op,cp,v,nxt))
    changes=[]
    for at,op,cp,v,nxt in sites:
        if v=='a' and nxt==0x05:
            ni=sidx['b']
            if op==0x12:
                assert ni<256; b[at+1]=ni
            else: struct.pack_into('>H',b,at+1,ni)
            changes.append(('a(II)','b'))
    # repoint String constants to new utf8 entries appended at the end of the pool
    add=bytearray(); nn=n
    for v,tgt in FIX.items():
        if v not in sidx: continue
        k=sidx[v]; off=ents[k][1]
        add+=b'\x01'+struct.pack('>H',len(tgt))+tgt.encode()
        struct.pack_into('>H',b,off+1,nn); nn+=1
        changes.append((v,tgt))
    b=b[:end]+add+b[end:]
    struct.pack_into('>H',b,8,nn)
    return bytes(b),changes
src,dst=sys.argv[1],sys.argv[2]
zi=zipfile.ZipFile(src); zo=zipfile.ZipFile(dst,'w',zipfile.ZIP_DEFLATED)
for it in zi.infolist():
    d=zi.read(it)
    if it.filename=='com/monmmo/client/z/g/MinimapWidget.class':
        d,ch=fix(d); print('patched',ch)
    zo.writestr(it,d)
zo.close()
