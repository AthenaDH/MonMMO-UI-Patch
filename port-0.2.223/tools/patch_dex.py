"""Replace the body of 0.2.223's az.a(l, Area, az$a, Texture, String) with a call to DarkGlassDex.draw (same arguments)."""
import struct, sys, zipfile
client, jar_in, jar_out = sys.argv[1:4]
CLS = 'com/monmmo/client/z/b/az'
DESC = '(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/l/a;Lcom/monmmo/client/z/b/az$a;Lcom/badlogic/gdx/graphics/Texture;Ljava/lang/String;)V'
data = zipfile.ZipFile(client).read(CLS + '.class')

def u2(b, i): return struct.unpack_from('>H', b, i)[0]
def u4(b, i): return struct.unpack_from('>I', b, i)[0]
n = u2(data, 8); i = 10; cp = [None] * n; k = 1
while k < n:
    t = data[i]
    if t == 1:
        l = u2(data, i + 1); cp[k] = ('u', data[i + 3:i + 3 + l].decode('utf8', 'replace')); i += 3 + l
    elif t in (3, 4): i += 5
    elif t in (5, 6): i += 9; k += 1
    elif t in (7, 8, 16, 19, 20): cp[k] = ('r', t, u2(data, i + 1)); i += 3
    elif t in (9, 10, 11, 12, 17, 18): i += 5
    elif t == 15: i += 4
    else: raise SystemExit('cp tag %d' % t)
    k += 1
cp_end = i
pool = bytearray(data[10:cp_end]); count = n
def add(entry):
    global count
    pool.extend(entry); count += 1; return count - 1
def utf(s):
    b = s.encode('utf8'); return add(bytes([1]) + struct.pack('>H', len(b)) + b)
def find_utf(s):
    for idx, e in enumerate(cp):
        if e and e[0] == 'u' and e[1] == s: return idx
    return None
cls_idx = add(bytes([7]) + struct.pack('>H', utf('com/monmmo/client/z/b/DarkGlassDex')))
nt_idx = add(bytes([12]) + struct.pack('>HH', utf('draw'), utf('(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/l/a;Lcom/monmmo/client/z/b/az$a;Lcom/badlogic/gdx/graphics/Texture;Ljava/lang/String;)V')))
mref = add(bytes([10]) + struct.pack('>HH', cls_idx, nt_idx))
code_name = find_utf('Code')
rest = data[cp_end:]
j = 6; ifc = u2(rest, j); j += 2 + 2 * ifc
fc = u2(rest, j); j += 2
for _ in range(fc):
    ac = u2(rest, j + 6); j += 8
    for _ in range(ac): j += 6 + u4(rest, j + 2)
methods_start = j; mc = u2(rest, j); j += 2
out = bytearray(rest[:j]); done = False
for _ in range(mc):
    acc, ni, di, ac = struct.unpack_from('>HHHH', rest, j)
    name = cp[ni][1]; desc = cp[di][1]
    head = rest[j:j + 8]; j += 8; attrs = []
    for _ in range(ac):
        an = u2(rest, j); ln = u4(rest, j + 2); attrs.append((an, rest[j:j + 6 + ln])); j += 6 + ln
    if name == 'a' and desc == DESC:
        code = bytes([0x2B, 0x2C, 0x2D, 0x19, 4, 0x19, 5, 0xB8]) + struct.pack('>H', mref) + bytes([0xB1])
        body = struct.pack('>HHI', 5, 6, len(code)) + code + struct.pack('>HH', 0, 0)
        new_attrs = [struct.pack('>HI', code_name, len(body)) + body] + [a for an, a in attrs if an != code_name]
        out += struct.pack('>HHHH', acc, ni, di, len(new_attrs)) + b''.join(new_attrs); done = True
    else:
        out += head + b''.join(a for _, a in attrs)
out += rest[j:]
assert done, 'method not found'
new = data[:8] + struct.pack('>H', count) + bytes(pool) + bytes(out)
zi = zipfile.ZipFile(jar_in); zo = zipfile.ZipFile(jar_out, 'w', zipfile.ZIP_DEFLATED)
for it in zi.infolist():
    if it.filename != CLS + '.class': zo.writestr(it, zi.read(it))
zo.writestr(CLS + '.class', new); zo.close()
print('patched az.a ->', 'DarkGlassDex.draw')
