"""Hook the shiny / alpha marks into two client classes that cannot be recompiled from source.

ag (PC storage) and bu (Summary) decompile with unstructured gotos, so instead of rebuilding
them we swap one call instruction in each for an invokestatic of MonMarks (same stack shape,
same 3-byte length, so no offsets move):

  ag: this.a(l, rect, jd, db)                 -> MonMarks.pcSlot(ag, l, rect, jd, db)
      (the per-slot overlay call, right after the slot sprite is drawn)
  bu: de.a.a(l, de$a, x, y, size, Color)      -> MonMarks.summaryShiny(de, l, de$a, x, y, size, Color)
      (the star the Summary draws for a shiny)

The Summary's alpha icon needs no hook: bu loads ui/alpha-mark.png from the classpath, and the
patch jar ships its own copy first on the classpath.

bu's sprite (SummarySprite: play the battle animation instead of the still), in bu.a(l, de$a, jd):
  bu: this.k.invoke(jd, time)                 -> SummarySprite.frame(k, jd, time)  (+ 2 nops)
      l.a(still, x, y, w, h)                  -> SummarySprite.draw(l, still, x, y, w, h)

usage: python3 -I patch_mon_marks.py <client.jar> <out_dir>   (writes com/monmmo/client/z/g/{ag,bu}.class)
"""
import struct
import sys
import zipfile
from pathlib import Path

PKG = "com/monmmo/client/z/g/"
MARKS = PKG + "MonMarks"
SPRITE = PKG + "SummarySprite"


class ClassFile:
    def __init__(self, data: bytes):
        self.data = bytearray(data)
        self.cp_count = struct.unpack_from(">H", self.data, 8)[0]
        self.cp = [None]
        off = 10
        i = 1
        while i < self.cp_count:
            tag = self.data[off]
            if tag == 1:
                n = struct.unpack_from(">H", self.data, off + 1)[0]
                self.cp.append((1, bytes(self.data[off + 3:off + 3 + n]).decode("utf-8", "surrogatepass")))
                off += 3 + n
            elif tag in (3, 4):
                self.cp.append((tag, None)); off += 5
            elif tag in (5, 6):
                self.cp.append((tag, None)); self.cp.append(None); off += 9; i += 1
            elif tag in (7, 8, 16, 19, 20):
                self.cp.append((tag, struct.unpack_from(">H", self.data, off + 1)[0])); off += 3
            elif tag in (9, 10, 11, 12, 17, 18):
                self.cp.append((tag,) + struct.unpack_from(">HH", self.data, off + 1)); off += 5
            elif tag == 15:
                self.cp.append((15, None)); off += 4
            else:
                raise ValueError(f"bad cp tag {tag} at {off}")
            i += 1
        self.cp_end = off
        self.appended = bytearray()

    def utf(self, i):
        return self.cp[i][1]

    def cls(self, i):
        return self.utf(self.cp[i][1])

    def ref(self, i):
        tag, c, nt = self.cp[i]
        _, n, d = self.cp[nt]
        return tag, self.cls(c), self.utf(n), self.utf(d)

    def _add(self, entry, raw):
        self.cp.append(entry)
        self.appended += raw
        return len(self.cp) - 1

    def add_utf(self, s):
        b = s.encode("utf-8")
        return self._add((1, s), b"\x01" + struct.pack(">H", len(b)) + b)

    def add_methodref(self, owner, name, desc):
        u = self.add_utf(owner)
        c = self._add((7, u), b"\x07" + struct.pack(">H", u))
        n = self.add_utf(name)
        d = self.add_utf(desc)
        nt = self._add((12, n, d), b"\x0c" + struct.pack(">HH", n, d))
        return self._add((10, c, nt), b"\x0a" + struct.pack(">HH", c, nt))

    def find_refs(self, owner, name, pred):
        return [i for i, e in enumerate(self.cp) if e and e[0] in (10, 11)
                and self.ref(i)[1] == owner and self.ref(i)[2] == name and pred(self.ref(i)[3])]

    def build(self):
        out = bytearray(self.data[:self.cp_end]) + self.appended + self.data[self.cp_end:]
        struct.pack_into(">H", out, 8, len(self.cp))
        return bytes(out)


def code_ranges(cf: ClassFile):
    """(start, end) byte ranges of every Code attribute's bytecode in the original class bytes."""
    d = cf.data
    off = cf.cp_end
    off += 6  # access, this, super
    n_if = struct.unpack_from(">H", d, off)[0]; off += 2 + 2 * n_if

    def skip_attrs(off, collect):
        n = struct.unpack_from(">H", d, off)[0]; off += 2
        for _ in range(n):
            ni, ln = struct.unpack_from(">HI", d, off)
            if collect is not None and cf.utf(ni) == "Code":
                code_len = struct.unpack_from(">I", d, off + 10)[0]
                collect.append((off + 14, off + 14 + code_len))
            off += 6 + ln
        return off

    n_f = struct.unpack_from(">H", d, off)[0]; off += 2
    for _ in range(n_f):
        off = skip_attrs(off + 6, None)
    ranges = []
    n_m = struct.unpack_from(">H", d, off)[0]; off += 2
    for _ in range(n_m):
        off = skip_attrs(off + 6, ranges)
    return ranges


def method_code(cf: ClassFile, name: str, desc: str):
    """(start, end) of one method's bytecode in the original class bytes."""
    d = cf.data
    off = cf.cp_end + 6
    n_if = struct.unpack_from(">H", d, off)[0]; off += 2 + 2 * n_if

    def attrs(off):
        n = struct.unpack_from(">H", d, off)[0]; off += 2
        code = None
        for _ in range(n):
            ni, ln = struct.unpack_from(">HI", d, off)
            if cf.utf(ni) == "Code":
                code_len = struct.unpack_from(">I", d, off + 10)[0]
                code = (off + 14, off + 14 + code_len)
            off += 6 + ln
        return off, code

    n_f = struct.unpack_from(">H", d, off)[0]; off += 2
    for _ in range(n_f):
        off, _ = attrs(off + 6)
    found = []
    n_m = struct.unpack_from(">H", d, off)[0]; off += 2
    for _ in range(n_m):
        _, ni, di = struct.unpack_from(">HHH", d, off)
        off, code = attrs(off + 6)
        if cf.utf(ni) == name and cf.utf(di) == desc and code:
            found.append(code)
    if len(found) != 1:
        raise SystemExit(f"expected one method {name}{desc}, found {len(found)}")
    return found[0]


def swap_in_range(cf: ClassFile, rng, pattern: bytes, replacement: bytes, what: str):
    s, e = rng
    hits = [p for p in range(s, e - len(pattern) + 1) if cf.data[p:p + len(pattern)] == pattern]
    if len(hits) != 1:
        raise SystemExit(f"bu: expected exactly one {what}, found {len(hits)}")
    cf.data[hits[0]:hits[0] + len(pattern)] = replacement


def swap_call(cf: ClassFile, old_idx: int, new_idx: int, opcodes=(0xB6, 0xB7)):
    hits = []
    for s, e in code_ranges(cf):
        for p in range(s, e - 2):
            if cf.data[p] in opcodes and struct.unpack_from(">H", cf.data, p + 1)[0] == old_idx:
                hits.append(p)
    if len(hits) != 1:
        raise SystemExit(f"expected exactly one call to cp#{old_idx}, found {len(hits)}")
    p = hits[0]
    cf.data[p] = 0xB8
    struct.pack_into(">H", cf.data, p + 1, new_idx)


def patch_ag(data: bytes) -> bytes:
    cf = ClassFile(data)
    owner = PKG + "ag"
    refs = cf.find_refs(owner, "a", lambda d: d.startswith("(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/l/a;Lcom/monmmo/client/ab/jd;Lcom/monmmo/client/z/g/db;)V"))
    if len(refs) != 1:
        raise SystemExit(f"ag: {len(refs)} candidate refs")
    _, _, _, desc = cf.ref(refs[0])
    new = cf.add_methodref(MARKS, "pcSlot", "(L" + owner + ";" + desc[1:])
    swap_call(cf, refs[0], new)
    return cf.build()


def patch_bu(data: bytes) -> bytes:
    cf = ClassFile(data)
    owner = PKG + "de"
    refs = cf.find_refs(owner, "a", lambda d: d.endswith("FFFLcom/badlogic/gdx/graphics/Color;)V") and d.startswith("(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/g/de$a;"))
    if len(refs) != 1:
        raise SystemExit(f"bu: {len(refs)} candidate refs")
    _, _, _, desc = cf.ref(refs[0])
    new = cf.add_methodref(MARKS, "summaryShiny", "(L" + owner + ";" + desc[1:])
    swap_call(cf, refs[0], new, opcodes=(0xB6,))
    patch_bu_sprite(cf)
    return cf.build()


def patch_bu_sprite(cf: ClassFile):
    rng = method_code(cf, "a", "(Lcom/monmmo/client/z/l;Lcom/monmmo/client/z/g/de$a;Lcom/monmmo/client/ab/jd;)V")
    f2 = cf.find_refs("kotlin/jvm/functions/Function2", "invoke", lambda d: d == "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;")
    still = cf.find_refs("com/monmmo/client/z/l", "a", lambda d: d == "(Lcom/badlogic/gdx/graphics/Texture;FFFF)V")
    if len(f2) != 1 or len(still) != 1:
        raise SystemExit(f"bu: sprite refs Function2.invoke={len(f2)} l.a(Texture)={len(still)}")
    frame = cf.add_methodref(SPRITE, "frame", "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;")
    draw = cf.add_methodref(SPRITE, "draw", "(Lcom/monmmo/client/z/l;Lcom/badlogic/gdx/graphics/Texture;FFFF)V")
    swap_in_range(cf, rng, b"\xb9" + struct.pack(">H", f2[0]) + b"\x03\x00",
                  b"\xb8" + struct.pack(">H", frame) + b"\x00\x00", "k.invoke")
    swap_in_range(cf, rng, b"\xb6" + struct.pack(">H", still[0]),
                  b"\xb8" + struct.pack(">H", draw), "still draw")


def main():
    client, out = Path(sys.argv[1]), Path(sys.argv[2])
    with zipfile.ZipFile(client) as z:
        for name, fn in (("ag", patch_ag), ("bu", patch_bu)):
            rel = PKG + name + ".class"
            dst = out / rel
            dst.parent.mkdir(parents=True, exist_ok=True)
            dst.write_bytes(fn(z.read(rel)))
            print("patched", rel)


if __name__ == "__main__":
    main()
