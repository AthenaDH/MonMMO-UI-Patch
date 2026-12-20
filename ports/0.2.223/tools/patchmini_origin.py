import struct,sys,zipfile
H='com/monmmo/client/z/g/MinimapOrigin'
def parse(b):
    n=struct.unpack_from('>H',b,8)[0]; i=10; e=[None]; k=1
    while k<n:
        t=b[i]
        if t==1: l=struct.unpack_from('>H',b,i+1)[0]; e.append((t,b[i+3:i+3+l].decode())); i+=3+l
        elif t in(5,6): e.append((t,None)); e.append(None); i+=9; k+=1
        elif t in(7,8,16,19,20): e.append((t,struct.unpack_from('>H',b,i+1)[0])); i+=3
        elif t==15: e.append((t,None)); i+=4
        else: e.append((t,struct.unpack_from('>HH',b,i+1))); i+=5
        k+=1
    return n,e,i
def add_methodref(b,cls,name,desc):
    n,e,end=parse(b); u=lambda s:b'\x01'+struct.pack('>H',len(s))+s.encode()
    add=u(cls)+struct.pack('>BH',7,n)+u(name)+u(desc)+struct.pack('>BHH',12,n+2,n+3)+struct.pack('>BHH',10,n+1,n+4)
    b=b[:end]+add+b[end:]; b=bytearray(b); struct.pack_into('>H',b,8,n+6); return bytes(b),n+5
def mref(b,idx):
    n,e,_=parse(b); c,nt=e[idx][1]; cn=e[e[c][1]][1]; nm,ds=e[nt][1]; return cn,e[nm][1],e[ds][1]
def find_method_code(b,name,desc):
    n,e,end=parse(b); p=end+6; ic=struct.unpack_from('>H',b,p)[0]; p+=2+2*ic
    def skipattrs(p):
        ac=struct.unpack_from('>H',b,p)[0]; p+=2
        for _ in range(ac): l=struct.unpack_from('>I',b,p+2)[0]; p+=6+l
        return p
    fc=struct.unpack_from('>H',b,p)[0]; p+=2
    for _ in range(fc): p=skipattrs(p+6)
    mc=struct.unpack_from('>H',b,p)[0]; p+=2
    for _ in range(mc):
        nm,ds=struct.unpack_from('>HH',b,p+2); q=p+6; ac=struct.unpack_from('>H',b,q)[0]; q+=2
        for _ in range(ac):
            an,al=struct.unpack_from('>HI',b,q)
            if e[an][1]=='Code' and e[nm][1]==name and e[ds][1]==desc: return q  # attribute start
            q+=6+al
        p=skipattrs(p+6)
    raise KeyError(name)
zi=zipfile.ZipFile(sys.argv[1]); zo=zipfile.ZipFile(sys.argv[2],'w',zipfile.ZIP_DEFLATED)
for it in zi.infolist():
    d=zi.read(it)
    if it.filename=='com/monmmo/client/z/g/MinimapWidget.class':
        d,ix=add_methodref(d,H,'x','(Lcom/monmmo/client/z/g/dc$b;)I'); d,iy=add_methodref(d,H,'y','(Lcom/monmmo/client/z/g/dc$b;)I')
        n,e,_=parse(d); bb=bytearray(d)
        q=find_method_code(d,'render','(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/g/dc$b;Lcom/monmmo/client/z/g/dd;FFLcom/monmmo/client/z/l/a;Ljava/time/LocalTime;Ljava/time/LocalDate;)V')
        clen=struct.unpack_from('>I',d,q+10)[0]; c0=q+14
        hits={'f':[], 'g':[]}
        # walk opcodes approximately: scan for invokevirtual(0xb6) refs to dc$b.f/g
        for off in range(c0,c0+clen-2):
            if d[off]==0xb6:
                idx=struct.unpack_from('>H',d,off+1)[0]
                if idx<len(e) and e[idx] and e[idx][0]==10:
                    cn,nm,ds=mref(d,idx)
                    if cn=='com/monmmo/client/z/g/dc$b' and nm in hits and ds=='()I': hits[nm].append(off)
        print('hits',{k:[o-c0 for o in v] for k,v in hits.items()})
        assert len(hits['f'])==2 and len(hits['g'])==2
        for nm,ref in (('f',ix),('g',iy)):
            off=hits[nm][1]; bb[off]=0xb8; struct.pack_into('>H',bb,off+1,ref)
        d=bytes(bb)
        # 0.2.223 spawns other players with sprite sheet/id -1 (0.2.222 used 0): accept both by
        # turning the two `ifne` checks after the object-id test into `ifgt`.
        q=find_method_code(d,'collectLiveEntities','(Ljava/lang/String;IIZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V')
        clen=struct.unpack_from('>I',d,q+10)[0]; c0=q+14; code=d[c0:c0+clen]
        import re
        ms=[m for m in re.finditer(rb'\x94\x9a(..)\x15(.)\x9a(..)\x15(.)\x9a(..)',code,re.S) if m.group(1)==m.group(3)==m.group(5) or True]
        ms=[m for m in ms if (struct.unpack('>h',m.group(1))[0]+m.start()+1)==(struct.unpack('>h',m.group(3))[0]+m.start()+6)==(struct.unpack('>h',m.group(5))[0]+m.start()+11)]
        assert len(ms)==1,len(ms)
        bb=bytearray(d); o=c0+ms[0].start()
        assert bb[o+6]==0x9a and bb[o+11]==0x9a
        bb[o+6]=0x9d; bb[o+11]=0x9d; d=bytes(bb); print('player check patched at',ms[0].start())
    elif it.filename=='com/monmmo/client/z/g/MinimapWidget$LiveMarker.class':
        d,ax=add_methodref(d,H,'adjX','(I)I'); d,ay=add_methodref(d,H,'adjY','(I)I')
        q=find_method_code(d,'<init>','(IIII)V'); al=struct.unpack_from('>I',d,q+2)[0]; clen=struct.unpack_from('>I',d,q+10)[0]; c0=q+14
        code=d[c0:c0+clen]
        assert code[4:7]==b'\x2a\x1b\xb5'[:2]+code[6:7] and code[5]==0x1b and code[10]==0x1c, code.hex()
        new=code[:6]+bytes([0xb8])+struct.pack('>H',ax)+code[6:11]+bytes([0xb8])+struct.pack('>H',ay)+code[11:]
        bb=bytearray(d); bb[c0:c0+clen]=new; struct.pack_into('>I',bb,c0-4,len(new)); struct.pack_into('>I',bb,q+2,al+6); d=bytes(bb)
        print('LiveMarker patched',len(code),'->',len(new))
    zo.writestr(it,d)
zo.close()
