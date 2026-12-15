"""Merge the Dark Glass battle skin onto 0.2.223's skin.properties: our value wins for every key we set,
0.2.223-only keys stay. Lines are copied raw so escaped trailing spaces survive."""
import sys
base_txt, ours_txt, out = [open(p, encoding='utf8').read() for p in sys.argv[1:3]] + [sys.argv[3]]
def raw(t):
    d = {}
    for l in t.splitlines():
        s = l.strip()
        if s and not s.startswith('#') and '=' in s:
            d[s.split('=', 1)[0].strip()] = l.lstrip()
    return d
o = raw(ours_txt); seen = set(); lines = []
for l in base_txt.splitlines():
    s = l.strip()
    if s and not s.startswith('#') and '=' in s:
        k = s.split('=', 1)[0].strip()
        if k in o:
            if k in seen: continue
            lines.append(o[k]); seen.add(k); continue
    lines.append(l)
lines += ['', '# Dark Glass battle skin (keys 0.2.223 does not have)']
lines += [v for k, v in o.items() if k not in seen]
open(out, 'w', encoding='utf8', newline='\n').write('\n'.join(lines) + '\n')
