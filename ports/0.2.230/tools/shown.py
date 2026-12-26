import sys,glob,difflib,os
D,lo,hi=sys.argv[1],int(sys.argv[2]),int(sys.argv[3]); C=int(sys.argv[4]) if len(sys.argv)>4 else 1
ab=lambda s:s.replace('com/monmmo/client/','').replace('com/badlogic/gdx/graphics/','G/').replace('java/lang/','')
for x in sorted(glob.glob(D+'/*.X')):
    b=x[:-2]; S=open(b+'.cs',encoding='utf8').read().split('\n'); N=open(b+'.cn',encoding='utf8').read().split('\n')
    if len(S)>1700: continue
    d=[l for l in difflib.unified_diff(S,N,lineterm='',n=C)][2:]; k=sum(1 for l in d if l[0] in '+-')
    if lo<=k<=hi: print('##',ab(os.path.basename(b)),len(S)); print('\n'.join(ab(l)[:190] for l in d))
