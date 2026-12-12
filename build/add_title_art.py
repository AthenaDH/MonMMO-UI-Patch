"""Add the Dark Glass title-screen backgrounds to an existing patch jar.

The client (0.2.222) already loads drop-in title art from ui/title-art/index.json on the
classpath (com.monmmo.client.z.n.e). Because the patch jar is first on the classpath, shipping
ui/title-art/* in it overrides the client's own list.

The title screen picks a backdrop category first (z.n.a: PAINTINGS, FAN_ART, INTROS,
LEGENDARIES, weight 1 each) and title art is FAN_ART. patch_title_art_weights.py rewrites the
weights in z/n/a.class to FAN_ART=1, others=0, so the custom art shows on every boot.

This merges into a copy of the given jar instead of rebuilding, so compiled-only work in the
installed jar (battle UI, Mart) is kept.

Usage: python3 build/add_title_art.py <client-0.2.222.jar> <patch-in.jar> <patch-out.jar>
"""
import os, shutil, subprocess, sys, tempfile, zipfile

here = os.path.dirname(os.path.abspath(__file__))
art_dir = os.path.join(here, "..", "assets", "title-art")
client_jar, jar_in, jar_out = sys.argv[1:4]

with tempfile.TemporaryDirectory() as tmp:
    orig = os.path.join(tmp, "a.class")
    with zipfile.ZipFile(client_jar) as z, open(orig, "wb") as f:
        f.write(z.read("com/monmmo/client/z/n/a.class"))
    patched = os.path.join(tmp, "a.patched.class")
    subprocess.check_call([sys.executable, "-I", os.path.join(here, "patch_title_art_weights.py"), orig, patched])

    shutil.copyfile(jar_in, jar_out)
    with zipfile.ZipFile(jar_in) as z:
        existing = set(z.namelist())
    skip = {"com/monmmo/client/z/n/a.class"} | {n for n in existing if n.startswith("ui/title-art/")}
    if skip & existing:
        # rebuild without entries we replace
        with zipfile.ZipFile(jar_in) as zi, zipfile.ZipFile(jar_out, "w", zipfile.ZIP_DEFLATED) as zo:
            for info in zi.infolist():
                if info.filename not in skip:
                    zo.writestr(info, zi.read(info.filename))
    with zipfile.ZipFile(jar_out, "a", zipfile.ZIP_DEFLATED) as zo:
        zo.write(patched, "com/monmmo/client/z/n/a.class")
        for name in sorted(os.listdir(art_dir)):
            ctype = zipfile.ZIP_STORED if name.endswith(".jpg") else zipfile.ZIP_DEFLATED
            zo.write(os.path.join(art_dir, name), "ui/title-art/" + name, compress_type=ctype)
print("wrote", jar_out)
