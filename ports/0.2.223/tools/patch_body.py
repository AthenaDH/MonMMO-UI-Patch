"""Replace one method body in a client class with a call to a static method taking the same parameters.
usage: patch_body.py <client.jar> <in.jar> <out.jar> <class> <method> <desc> <target class> <target method>
(class names with slashes; the method must be an instance method; the target gets its parameters without 'this')."""
import re, struct, sys, zipfile
client, jar_in, jar_out, CLS, NAME, DESC, TCLS, TNAME = sys.argv[1:9]
zin = zipfile.ZipFile(jar_in)
data = zin.read(CLS + '.class') if CLS + '.class' in zin.namelist() else zipfile.ZipFile(client).read(CLS + '.class')
def u2(b, i): return struct.unpack_from('>H', b, i)[0]
def u4(b, i): return struct.unpack_from('>I', b, i)[0]
n = u2(data, 8); i = 10; cp = [None] * n; k = 1
while k < n:
    t = data[i]
    if t == 1:
        l = u2(data, i + 1); cp[k] = ('u', data[i + 3:i + 3 + l].decode('utf8', 'replace')); i += 3 + l
    elif t in (3, 4): i += 5
    elif t in (5, 6): i += 9; k += 1
    elif t in (7, 8, 16, 19, 20): i += 3
    elif t in (9, 10, 11, 12, 17, 18): i += 5
    elif t == 15: i += 4
    else: raise SystemExit('cp tag %d' % t)
    k += 1
cp_end = i; pool = bytearray(data[10:cp_end]); count = n
def add(e):
    global count
    pool.extend(e); count += 1; return count - 1
def utf(s):
    b = s.encode('utf8'); return add(bytes([1]) + struct.pack('>H', len(b)) + b)
code_name = next(ix for ix, e in enumerate(cp) if e and e[0] == 'u' and e[1] == 'Code')
params = re.findall(r'\[*(?:L[^;]+;|[ZBCSIJFD])', DESC[1:DESC.index(')')])
assert DESC.endswith(')V'), 'only void methods'
code = bytearray(); slot = 1
for p in params:
    op = {'J': 0x16, 'F': 0x17, 'D': 0x18}.get(p, 0x19 if p[0] in 'L[' else 0x15)
    code += bytes([op, slot]); slot += 2 if p in 'JD' else 1
tdesc = '(' + ''.join(params) + ')V'
mref = add(bytes([10]) + struct.pack('>HH', add(bytes([7]) + struct.pack('>H', utf(TCLS))), add(bytes([12]) + struct.pack('>HH', utf(TNAME), utf(tdesc)))))
code += bytes([0xB8]) + struct.pack('>H', mref) + bytes([0xB1])
rest = data[cp_end:]; j = 6; j += 2 + 2 * u2(rest, j)
fc = u2(rest, j); j += 2
for _ in range(fc):
    ac = u2(rest, j + 6); j += 8
    for _ in range(ac): j += 6 + u4(rest, j + 2)
mc = u2(rest, j); j += 2; out = bytearray(rest[:j]); done = 0
for _ in range(mc):
    acc, ni, di, ac = struct.unpack_from('>HHHH', rest, j); head = rest[j:j + 8]; j += 8; attrs = []
    for _ in range(ac):
        an = u2(rest, j); ln = u4(rest, j + 2); attrs.append((an, rest[j:j + 6 + ln])); j += 6 + ln
    if cp[ni][1] == NAME and cp[di][1] == DESC:
        assert not acc & 0x0008, 'static method'
        body = struct.pack('>HHI', max(slot, 1), slot, len(code)) + bytes(code) + struct.pack('>HH', 0, 0)
        attrs2 = [struct.pack('>HI', code_name, len(body)) + body] + [a for an, a in attrs if an != code_name]
        out += struct.pack('>HHHH', acc, ni, di, len(attrs2)) + b''.join(attrs2); done += 1
    else:
        out += head + b''.join(a for _, a in attrs)
out += rest[j:]
assert done == 1, done
new = data[:8] + struct.pack('>H', count) + bytes(pool) + bytes(out)
zo = zipfile.ZipFile(jar_out, 'w', zipfile.ZIP_DEFLATED)
for it in zin.infolist():
    if it.filename != CLS + '.class': zo.writestr(it, zin.read(it))
zo.writestr(CLS + '.class', new); zo.close()
print('patched', CLS + '.' + NAME + DESC, '->', TCLS + '.' + TNAME)
