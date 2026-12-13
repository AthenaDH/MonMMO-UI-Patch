import sys,zipfile,os,subprocess,json,shutil
sys.path.insert(0,'.')
from remap import remap_class,m
JAVA=r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/runtime/bin/java.exe'; CFR=r'C:/Users/Harun/Desktop/MONMMO/analysis/cfr.jar'
ja=zipfile.ZipFile(r'C:/Users/Harun/Desktop/MONMMO/app/client-0.2.222.jar'); jb=zipfile.ZipFile(r'C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app/client-0.2.223.jar'); js=zipfile.ZipFile('stage0.jar')
N='C:/Users/Harun/AppData/Local/MonMMO/game/MonMMO/app'
cp=';'.join(os.path.join(N,f) for f in os.listdir(N) if f.endswith('.jar'))
for X in sys.argv[1:]:
    X='com/monmmo/client/'+X; Y=m[X]; tag=Y.split('client/')[1].replace('/','_')
    d=f'merge/{tag}'; shutil.rmtree(d,ignore_errors=True); os.makedirs(d)
    fam=lambda names,top:[n for n in names if n==top+'.class' or n.startswith(top+'$')]
    for kind,src,top,fn in (('base',ja,X,lambda b:remap_class(b)[0]),('theirs',jb,Y,lambda b:b),('ours',js,Y,lambda b:b)):
        jp=f'{d}/{kind}.jar'; z=zipfile.ZipFile(jp,'w')
        for n in fam(src.namelist(),top):
            b=fn(src.read(n)); nn=(remap_class(src.read(n))[1]+'.class') if kind=='base' else n
            z.writestr(nn,b)
        z.close()
        subprocess.run([JAVA,'-jar',CFR,jp,'--outputdir',f'{d}/{kind}','--silent','true','--switchexpression','false','--extraclasspath',cp],check=True,capture_output=True)
        out=f'{d}/{kind}/'+Y+'.java'; shutil.copy(out,f'{d}/{kind}.java')
    r=subprocess.run(['git','merge-file','-p','--diff3',f'{d}/ours.java',f'{d}/base.java',f'{d}/theirs.java'],capture_output=True,text=True,encoding='utf8')
    open(f'{d}/merged.java','w',encoding='utf8').write(r.stdout)
    print(X[18:],'->',Y[18:],'conflicts',r.returncode, 'lines', r.stdout.count('\n'))
