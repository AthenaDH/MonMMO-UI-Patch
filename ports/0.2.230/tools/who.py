import zipfile,sys
z=zipfile.ZipFile(sys.argv[1])
for n in z.namelist():
    if n.endswith('.class'):
        b=z.read(n)
        if b'com/monmmo/client/af/dg' in b and (b'InputMultiplexer' in b or b'InputProcessor' in b or b'InputAdapter' in b): print(n)
