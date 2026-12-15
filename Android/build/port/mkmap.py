# Build the remap table (desktop 0.2.223 -> Android) for one slice of the Dark Glass patch.
import sys,json,csv,collections
sys.path.insert(0,'/root/scripts'); sys.path.insert(0,'/root/scripts/lib')
import closure as C, members as M
pat=sys.argv[1]; out=sys.argv[2]
seen,ext=C.closure(pat)
rep=[n for n in seen if n in C.game]; new=[n for n in seen if n not in C.game]
rows=C.cm
cmap={}
for n in sorted(set(rep)|ext):
    r=rows[n]; cmap[n]=r['android']
D=M.load('/mnt/user-data/uploads/MonMMO/app/client-0.2.223.jar',list(cmap))
A=M.load('/root/work/d2j-out/android.jar',list(cmap.values()))
# whole-map for descriptor class renames of any other game class seen in descriptors
full={k:v['android'] for k,v in rows.items() if v['confidence'] in('high','medium') and v['android']}
methods={}; fields={}; report=[]
for dn,an in cmap.items():
    if dn not in D or an not in A: report.append(('MISSING',dn,an)); continue
    mm,info,fm=M.map_pair(D[dn],A[an],full)
    tot=len(D[dn]['methods']); 
    for (n,d),(n2,d2) in mm.items(): methods[dn+'.'+n+d]=[n2,d2]
    for n,(b,why,c) in fm.items(): fields[dn+'.'+n]=b
    report.append((dn[18:],an,'methods %d/%d'%(len(mm),tot),'fields %d/%d'%(len(fm),len(D[dn]['fields']))))
json.dump(dict(classes=cmap,full=full,methods=methods,fields=fields,replaced=rep,new=new,sup={k:v['sup'] for k,v in C.P.items()}),open(out,'w'))
for r in report: print(*r)
