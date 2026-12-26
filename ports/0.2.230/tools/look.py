import pickle,json,sys,zipfile
import cls
c=json.load(open('classmap.json')); F,M=pickle.load(open('members.pkl','rb'))[:2]
P='com/monmmo/client/'
inv={v:k for k,v in c.items()}
def f(k,*ns):
    for n in ns:
        r=[(d.replace(P,''),v) for (a,b,d),v in F.items() if a==P+k and b==n]; print('F',k,'->',c.get(P+k,'?').replace(P,''),n,r)
def m(k,*ns):
    for n in ns:
        r=[(d.replace(P,''),v) for (a,b,d),v in M.items() if a==P+k and b==n]; print('M',k,'->',c.get(P+k,'?').replace(P,''),n,r[:6])
f('ab','bZ','iU','jf','bk','bE','bI','H','aD','aW','nh','ni'); m('ab','A','B','ah','b')
f('z/b/y','i','ay','au','e','c'); m('z/b/y','F')
print([x for x in [(d,v) for (a,b,d),v in M.items() if a==P+'z/b/y' and b=='a'] if 'ap$' in x[0][:32] and x[0].count(';')<=3])
m('ab/ap','u','v','p','t','n'); m('ab/ap$e','l','g'); m('ab/ap$d','a','c')
m('z/m','e'); m('ab/kk','d','s','o')
f('z/h/cp','l'); m('ab/le','k'); m('z/h/aj','c','e'); m('z/h/dw','J'); m('z/m/a','a','d'); f('z/h/dg','a'); m('z/h/dg','c','d')
print('=====')
