import patch_users as p
t = [1000.0]; p.clock = lambda: t[0]
def ask(ip, *l): return p.handle(ip, "\n".join(l))
assert ask("a", "Athena", "Red", "athena") == (200, "athena")
assert ask("b", "", "Athena", "Red") == (200, "Athena"), "asking only does not register"
assert ask("b", "Pok\u00e9 Fan", "Poke\u0301 Fan")[1] == "Poke\u0301 Fan"
assert ask("b", "x" * 25, "x" * 25)[1] == "" and ask("b", "a\x07b", "a\x07b")[1] == ""
for i in range(9): ask("c", "n%d" % i)
assert ask("d", "", *["n%d" % i for i in range(9)])[1].count("n") == 6, "six names per address"
assert [ask("e", "")[0] for _ in range(31)][-2:] == [200, 429]
t[0] += 61; assert ask("e", "")[0] == 200
t[0] += 5 * 60; ask("a", "Athena"); t[0] += 8 * 60
assert ask("z", "", "Athena", "n1") == (200, "Athena"), "expires after 12 minutes"
t[0] += 13 * 60; p.sweep(); assert not p.users
print("server tests passed")
