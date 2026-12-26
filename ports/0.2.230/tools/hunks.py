import sys,glob,os
D,lo,hi=sys.argv[1],int(sys.argv[2]),int(sys.argv[3]); pat=sys.argv[4:] 
ab=lambda s:s.replace('com/monmmo/client/','').replace('com/badlogic/gdx/graphics/','G/').replace('java/lang/','').replace('kotlin/jvm/internal/','KI/').replace('kotlin/jvm/functions/','KF/')
for x in sorted(glob.glob(D+'/*.X')):
    n=os.path.basename(x); L=open(x,encoding='utf8').read().split('\n'); k=sum(l.startswith('<<<<<<<') for l in L)
    if not lo<=k<=hi or (pat and not any(p in n for p in pat)): continue
    print('##',ab(n),len(L)); i=0; on=0; prev=[]
    for i,l in enumerate(L):
        if l.startswith('<<<<<<<'): print(' @%d'%(i+1)); [print('   ',ab(q)[:150]) for q in L[max(0,i-3):i]]; on=1; print('<<<P'); continue
        if l.startswith('|||||||'): print('|||S'); continue
        if l=='=======' : print('===N'); continue
        if l.startswith('>>>>>>>'): print('>>>'); on=0; [print('   ',ab(q)[:150]) for q in L[i+1:i+3]]; continue
        if on: print(ab(l)[:210])
