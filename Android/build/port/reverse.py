import sys,collections,json,pickle,glob,os
sys.path.insert(0,'/root/scripts'); import feat
A=pickle.load(open('/root/work/cmp/a2.pkl','rb'))
n=sys.argv[1]; outdir='out-'+n
outc={}
for p in glob.glob(outdir+'/*.class'):
    c=feat.parse(open(p,'rb').read()); outc[c['name']]=c
bad=0; g=open(outdir+'/../'+sys.argv[1]+'-graft.tsv','w')
for o,c in outc.items():
    if o not in A: continue
    have={(nm,d) for a,nm,d in c['methods']}|{(nm,d) for a,nm,d in c['fields']}
    callers=collections.defaultdict(set)
    for n2,c2 in A.items():
        if n2 in outc: continue
        for oo,nm,ds in c2['refs']:
            if oo==o: callers[(nm,ds)].add(n2)
    for (nm,ds),cs in sorted(callers.items()):
        if (nm,ds) not in have:
            print('MISSING in',o,nm,ds,'called by',sorted(cs)[:3]); bad+=1; g.write('%s\t%s\t%s\n'%(o,nm,ds))
print('reverse problems',bad)
