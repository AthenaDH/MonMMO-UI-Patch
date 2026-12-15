import pefile,struct,sys,brotli,os,json
def load(f):
    pe=pefile.PE(f,fast_load=True); data=open(f,'rb').read(); base=pe.OPTIONAL_HEADER.ImageBase
    secs=[(s.VirtualAddress+base,s.Misc_VirtualSize,s.PointerToRawData,s.Name.rstrip(b'\0').decode()) for s in pe.sections]
    def off(va):
        for v,sz,raw,n in secs:
            if v<=va<v+sz: return raw+(va-v),n
        return None,None
    return pe,data,base,secs,off
def table(f):
    pe,data,base,secs,off=load(f)
    rd=[s for s in secs if s[3]=='.rdata'][0]
    out=[]
    for o in range(rd[2],rd[2]+rd[1]-32,8):
        a,al,b,bl=struct.unpack_from('<QQQQ',data,o)
        if not(1<al<300 and 0<bl<50_000_000): continue
        ao,an=off(a); bo,bn=off(b)
        if ao is None or bo is None: continue
        k=data[ao:ao+al]
        if not k.startswith(b'/') or not all(32<=c<127 for c in k): continue
        out.append((o,k.decode(),b,bl,bn))
    return out,data,off
if __name__=='__main__':
    f=sys.argv[1]; t,data,off=table(f)
    print(len(t))
    for o,k,b,bl,bn in t[:400]: print(hex(o),k,bl,bn)
