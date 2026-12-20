import sys,zipfile
p,a,b=[zipfile.ZipFile(x) for x in sys.argv[1:4]]
pn=[n for n in p.namelist() if n.endswith('.class')]
an=set(a.namelist()); bn=set(b.namelist())
same=chg=new=gone=0; changed=[]; gonel=[]
for n in pn:
    if n not in an: new+=1; continue
    if n not in bn: gone+=1; gonel.append(n); continue
    if a.read(n)==b.read(n): same+=1
    else: chg+=1; changed.append(n)
print("patch classes",len(pn),"ours-only",new,"unchanged 222->223",same,"changed",chg,"removed in 223",gone)
tops=sorted({c.split('$')[0] for c in changed}); print("changed top-level:",len(tops)); print(" ".join(t.replace('com/monmmo/client/','') for t in tops))
print("removed:"," ".join(g.replace('com/monmmo/client/','') for g in gonel))
