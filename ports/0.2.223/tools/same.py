import sys,os
sys.path.insert(0,os.path.dirname(os.path.abspath(__file__)))
from assets import table
t,data,off=table(sys.argv[1]); dg=open(sys.argv[2],'rb').read()
for o,k,b,bl,bn in t:
    if k in('/index.html','/styles.css','/js/src-tauri/ui/main.js'):
        bo,_=off(b); print(k, 'original 0.8.84 blob identical to 0.8.85:', data[bo:bo+bl] in dg)
