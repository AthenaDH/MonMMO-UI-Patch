# Rewrites the backdrop category weights in com/monmmo/client/z/n/a.class (client 0.2.222).
# Usage: patch_title_art_weights.py <a.class in> <a.class out>
import sys
src,dst=sys.argv[1],sys.argv[2]
b=bytearray(open(src,'rb').read())
# (ldc idx of key, ldc idx of label) per category; set explicit weight via bytes "iconst_W iconst_0"
cats={'paintings':(0x0c,0x04,0),'fanart':(0x09,0x01,1),'intros':(0x0a,0x02,0),'legendaries':(0x0b,0x03,0)}
for k,(a,l,w) in cats.items():
    pat=bytes([0x12,a,0x12,l,0x03,0x07,0x01])
    assert b.count(pat)==1,(k,b.count(pat))
    i=b.index(pat)
    b[i+4]=0x03+w   # iconst_w : weight
    b[i+5]=0x03     # iconst_0 : default mask off -> use explicit weight
open(dst,'wb').write(b)
