"""Instruction-level diff3 over the dumps in w/conflicts. Writes .M (merged) and reports clean/overlap."""
import sys,re,difflib,subprocess,glob,os
D=sys.argv[1]; LB=re.compile(r'\bL(\d+)(?=(:|\s|$))')
strip=lambda l: LB.sub('L',l)
def load(p): return open(p,encoding='utf8').read().split('\n')[:-1]
def canon(S,X,tag):
    sm=difflib.SequenceMatcher(None,[strip(l) for l in S],[strip(l) for l in X],autojunk=False); mp={}
    for t,i1,i2,j1,j2 in sm.get_opcodes():
        if t=='equal':
            for i,j in zip(range(i1,i2),range(j1,j2)):
                if S[i].startswith('L') and S[i].endswith(':') and X[j].endswith(':'): mp.setdefault(X[j][1:-1],S[i][1:-1])
    out=[l if l.startswith('LDC') else LB.sub(lambda m:('L'+mp[m.group(1)]) if m.group(1) in mp else tag+m.group(1),l) for l in X]
    slots=[(S[i],X[j]) for t,i1,i2,j1,j2 in sm.get_opcodes() if t=='replace' and i2-i1==j2-j1 for i,j in zip(range(i1,i2),range(j1,j2)) if re.match(r'[AIFLD](LOAD|STORE) ',S[i]) and S[i].split()[0]==X[j].split()[0]]
    return out,len(slots)
clean=[];bad=[]
for f in sorted(glob.glob(D+'/*.S')):
    b=f[:-2]; S,P,N=load(b+'.S'),load(b+'.P'),load(b+'.N')
    P2,ps=canon(S,P,'P'); N2,ns=canon(S,N,'N')
    for x,t in((S,'s'),(P2,'p'),(N2,'n')): open(b+'.'+t,'w',encoding='utf8',newline='\n').write('\n'.join(x)+'\n') if False else open(b+'.c'+t,'w',encoding='utf8',newline='\n').write('\n'.join(x)+'\n')
    r=subprocess.run(['git','merge-file','-p','--diff3',b+'.cp',b+'.cs',b+'.cn'],capture_output=True); t=r.stdout.decode('utf8'); k=t.count('<<<<<<<')
    sd=sum(1 for l in difflib.ndiff(S,N2) if l[0] in '+-') if len(S)<1700 else -1
    (clean if k==0 else bad).append((os.path.basename(b),len(S),k,ps,ns,sd)); open(b+('.M' if k==0 else '.X'),'w',encoding='utf8',newline='\n').write(t)
print('CLEAN',len(clean)); [print('  ',*x) for x in clean]
print('OVERLAP',len(bad)); [print('  ',*x) for x in bad]
