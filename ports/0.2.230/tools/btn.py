import zipfile,glob,sys,re
for d in sys.argv[1:]:
    for j in glob.glob(d+'/*.jar'):
        z=zipfile.ZipFile(j)
        if 'com/monmmo/d/a.class' in z.namelist():
            b=z.read('com/monmmo/d/a.class'); print(j[-40:],re.findall(rb'\x01\x00.([A-Z][A-Z_0-9]+)',b)[:20])
