"""Replace one CONSTANT_Utf8 string in a class inside a jar (lengths may differ)."""
import struct, sys, zipfile
jar_in, jar_out, cls, old, new = sys.argv[1:6]
zi = zipfile.ZipFile(jar_in); d = zi.read(cls)
n = struct.unpack_from('>H', d, 8)[0]; i = 10; k = 1; out = bytearray(d[:10]); hits = 0
while k < n:
    t = d[i]
    if t == 1:
        l = struct.unpack_from('>H', d, i + 1)[0]; s = d[i + 3:i + 3 + l]
        if s == old.encode('utf8'):
            b = new.encode('utf8'); out += bytes([1]) + struct.pack('>H', len(b)) + b; hits += 1
        else:
            out += d[i:i + 3 + l]
        i += 3 + l
    else:
        size = {3: 5, 4: 5, 5: 9, 6: 9, 7: 3, 8: 3, 16: 3, 19: 3, 20: 3, 9: 5, 10: 5, 11: 5, 12: 5, 17: 5, 18: 5, 15: 4}[t]
        out += d[i:i + size]; i += size
        if t in (5, 6): k += 1
    k += 1
out += d[i:]
assert hits == 1, hits
zo = zipfile.ZipFile(jar_out, 'w', zipfile.ZIP_DEFLATED)
for it in zi.infolist():
    zo.writestr(it, bytes(out) if it.filename == cls else zi.read(it))
zo.close(); print('relabelled', cls)
