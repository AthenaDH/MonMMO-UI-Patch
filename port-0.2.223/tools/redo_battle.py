import subprocess,os
# de: theirs + (base->ours)
d='merge/z_b_de'
open(f'{d}/ours.diff','w').write(subprocess.run(['diff','-u',f'{d}/base.java',f'{d}/ours.java'],capture_output=True,text=True,encoding='utf8').stdout)
import shutil; shutil.copy(f'{d}/theirs.java',f'{d}/m2.java')
r=subprocess.run(['patch','--no-backup-if-mismatch',f'{d}/m2.java',f'{d}/ours.diff'],capture_output=True,text=True); print(r.stdout[-600:])
t=open(f'{d}/m2.java',encoding='utf8').read()
i=t.index('    static boolean dg(df df2) {')
t=t[:i]+t[i:].replace('public final com.monmmo.client.z.l.a o(','public final com.monmmo.client.z.l.a dgDock(').replace('return this.o(a2, f, df2, false);','return this.dgDock(a2, f, df2, false);')
t=t.replace('public static /* synthetic */','public static')
open('port/com/monmmo/client/z/b/de.java','w',encoding='utf8').write(t); print('de dgDock',t.count('dgDock('))
# dd: ours + theirs methods
d='merge/z_b_dd'
ours=open(f'{d}/ours.java',encoding='utf8').read(); th=open(f'{d}/theirs.java',encoding='utf8').read()
def block(src,sig):
    i=src.index(sig); i=src.rindex('\n',0,i)+1
    j=src.index('\n    }\n',i)+7
    return i,j
OLD='    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, String string3, String string4, Integer n, Integer n2, Integer n3, String string5) {'
NEW='    public final void a(com.monmmo.client.z.l.a a2, String string, String string2, String string3, Integer n, Integer n2, Integer n3, String string4, String string5) {'
i,j=block(ours,OLD); ti,tj=block(th,NEW)
assert 'this.dgInfo(string, string2, string4, n, n2, n3, string5);' in ours[i:j]
tb=th[ti:tj]; k=tb.index('        float f2 = this.i;')
tb=tb[:k]+'''        if (string.length() > 0 && this.dg() && this.d.a("tooltip.docked", 0.0f) > 0.0f) {
            this.dgInfo(string, string2, string3, n, n2, n3, string4);
            return;
        }
'''+tb[k:]
ours=ours[:i]+tb+ours[j:]
i,j=block(ours,'    public final void a(String string, List list) {'); ti,tj=block(th,'    public final void a(String string, List list, float f2) {')
ours=ours[:i]+th[ti:tj]+ours[j:]
ti,tj=block(th,'    public final String a(Integer n, Integer n2, Integer n3) {')
k=ours.index('\n    public final void a(String string, List list, float f2) {')
ours=ours[:k]+'\n'+th[ti:tj].rstrip('\n')+'\n'+ours[k:]
ti,tj=block(th,'    private static final CharSequence a(Pair pair) {')
k=ours.rindex('\n    static {')
ours=ours[:k]+'\n'+th[ti:tj].rstrip('\n')+'\n'+ours[k:]
ours=ours.replace('public static /* synthetic */','public static')
n=ours.count('de.a.o(a2, f3, this.d, dd.dgMegaShown())'); ours=ours.replace('de.a.o(a2, f3, this.d, dd.dgMegaShown())','de.a.dgDock(a2, f3, this.d, dd.dgMegaShown())')
open('port/com/monmmo/client/z/b/dd.java','w',encoding='utf8').write(ours); print('dd dock',n)
