"""Android stage-1 skin merge: keep the STOCK geometry (sizes, insets, gaps, alignment, art),
take only Dark Glass COLOUR values (6-digit hex) for keys that already exist in the stock skin.
Reason: the stock Android battle drawer (ndb/odb) lays out text with the stock numbers (e.g. action.button.height 52).
The full Dark Glass geometry (height 30, own subtitle/tooltip/mega keys, new PNGs) is built for the Dark Glass drawer code (dd/de) and breaks the stock drawer."""
import sys,re
stock,dg,out=sys.argv[1:4]
HEX=re.compile(r'^[0-9A-Fa-f]{6}$')
def kv(t):
    d={}
    for l in t.splitlines():
        s=l.strip()
        if s and not s.startswith('#') and '=' in s:
            k,v=s.split('=',1); d[k.strip()]=v.strip()
    return d
d=kv(open(dg,encoding='utf8').read()); taken=[]
lines=[]
for l in open(stock,encoding='utf8').read().splitlines():
    s=l.strip()
    if s and not s.startswith('#') and '=' in s:
        k,v=s.split('=',1); k=k.strip()
        if k in d and HEX.match(v.strip()) and HEX.match(d[k]) and not k.endswith('borderColor'):
            if v.strip().upper()!=d[k].upper(): taken.append(k)
            lines.append('%s=%s'%(k,d[k])); continue
    lines.append(l)
open(out,'w',encoding='utf8',newline='\n').write('\n'.join(lines)+'\n')
print('colour keys taken from Dark Glass:',len(taken))
