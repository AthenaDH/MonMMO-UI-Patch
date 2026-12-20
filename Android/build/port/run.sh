#!/usr/bin/env bash
# usage: run.sh <slice-name> <root-regex> <patch-class-paths...>
set -e
N=$1; PAT=$2; shift 2; cd ~/work/port
python3 -I ~/scripts/port/mkmap.py "$PAT" $N-map.json > $N-map.report
python3 -I - $N <<'PY'
import json,sys
n=sys.argv[1]; m=json.load(open(n+'-map.json')); new=set(m['new']); simple=lambda x:x.rsplit('/',1)[1]
cls=dict(m['full']); cls.update(m['classes'])
for x in new: cls[x]=simple(x)
for x in m['new']:
    if '$' in x:
        o,suf=x.split('$',1)
        if o in m['classes']: cls[x]=m['classes'][o]+'$'+suf
with open(n+'-map.tsv','w') as f:
    for k,v in cls.items(): f.write('C\t%s\t%s\n'%(k,v))
    for k,(n2,d2) in m['methods'].items():
        o,rest=k.split('.',1); i=rest.index('('); f.write('M\t%s\t%s\t%s\t%s\n'%(o,rest[:i],rest[i:],n2))
    for k,b in m['fields'].items():
        o,nm=k.split('.',1); f.write('F\t%s\t%s\t%s\n'%(o,nm,b))
    for k,s in m['sup'].items():
        if s: f.write('S\t%s\t%s\n'%(k,s))
PY
rm -rf in-$N out-$N; mkdir -p in-$N/x out-$N
python3 -I - $N <<'PY'
import json,sys,shutil,os
n=sys.argv[1]; m=json.load(open(n+'-map.json'))
for c in m['replaced']+m['new']:
    d='in-%s/%s'%(n,os.path.dirname(c)); os.makedirs(d,exist_ok=True); shutil.copy('dgclasses/%s.class'%c,'in-%s/%s.class'%(n,c))
PY
CP=java:$HOME/tools/asm.jar:$HOME/tools/asm-commons.jar:$HOME/tools/asm-tree.jar
java -cp $CP RemapTool in-$N $N-map.tsv out-$N 2>&1 | grep -v Picked > $N-remap.log
python3 -I ~/scripts/port/verify.py out-$N
