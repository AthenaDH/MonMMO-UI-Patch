import re,sys
p='port/com/monmmo/client/z/b/dd.java'; t=open(p,encoding='utf8').read()
def rep(a,b,cnt=1):
    global t
    n=t.count(a); assert n==cnt,(a[:80],n); t=t.replace(a,b)
def cut(sig):
    global t
    i=t.index(sig); i=t.rindex('\n',0,i)+1; j=t.index('\n    }\n',i)+7; t=t[:i]+t[j:]
cut('    public final boolean c(float f2) {')
cut('    private final void a(com.monmmo.client.z.l.a a2, Color color, Color color2, float f2) {')
rep('            CollectionsKt.addAll(arrayList, object22);','            CollectionsKt.addAll(arrayList, (Iterable)object22);')
rep('''            for (Object object22 : a.a(arrayList2, n)) {
                dd.a(this, (String)object22,''','''            for (Object object22b : a.a(arrayList2, n)) {
                dd.a(this, (String)object22b,''')
rep('List<String> list = bl ? CollectionsKt.listOf((Object[])new String[]{string3, this.a("action.subtitle.font", "subtitle")}) : CollectionsKt.listOf(string3);',
    'List<String> list = bl ? java.util.Arrays.asList(string3, this.a("action.subtitle.font", "subtitle")) : java.util.Collections.singletonList(string3);')
rep('''        while (iterator2.hasNext() && !((float)(pair2 = TuplesKt.to(string2 = iterator2.next(), cd.a.b(string, f2, object -> Float.valueOf(dd.b(this, string2, (String)object))))).getSecond().size() * this.c(string2) <= f3)) {
        }''','''        while (iterator2.hasNext()) {
            final String fnt = iterator2.next();
            pair2 = TuplesKt.to(fnt, cd.a.b(string, f2, object -> Float.valueOf(dd.b(this, fnt, (String)object))));
            if ((float)((List)pair2.getSecond()).size() * this.c(fnt) <= f3) break;
        }''')
rep('            iterator2 = object.iterator();','            iterator2 = ((List)object).iterator();',2)
rep('dd::a, 30, null)','p -> (CharSequence)((Pair)p).getFirst(), 30, null)')
rep('''        for (String string3 : StringsKt.split$default((CharSequence)((Object)StringsKt.trim((CharSequence)string)).toString(), cArray, false, 0, 6, null)) {
''','''        for (Object o3 : StringsKt.split$default((CharSequence)((Object)StringsKt.trim((CharSequence)string)).toString(), cArray, false, 0, 6, null)) {
            String string3 = (String)o3;
''')
rep('''        for (Pair pair5 : list) {
''','''        for (Object o5 : list) {
            Pair pair5 = (Pair)o5;
''')
rep('''            for (String string2 : a.a(arrayList, n)) {
''','''            for (Object o2 : a.a(arrayList, n)) {
                String string2 = (String)o2;
''')
open(p,'w',encoding='utf8').write(t); print('ok')
