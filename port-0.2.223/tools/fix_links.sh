#!/bin/sh
# Release gate: make the patch jar link against the client's own (non-overridden) nested classes.
# usage: fix_links.sh <client.jar> <in-patch.jar> <out-patch.jar> [asm.jar asm-tree.jar]   (JDK 21+, ASM 9.8+)
set -e
D=$(cd "$(dirname "$0")" && pwd)
CLIENT=$1; IN=$2; OUT=$3; ASM=${4:-asm.jar}; TREE=${5:-asm-tree.jar}
W=$(mktemp -d)
PY=python3; python3 -c '' >/dev/null 2>&1 || PY=python
SEP=:; WW=$W; WD=$D
# Git Bash on Windows: java wants ';' between classpath entries, and Windows paths
if command -v cygpath >/dev/null 2>&1; then SEP=';'; WW=$(cygpath -w "$W"); WD=$(cygpath -w "$D"); ASM=$(cygpath -w "$ASM"); TREE=$(cygpath -w "$TREE"); fi
javac -cp "$ASM$SEP$TREE" -d "$WW" "$WD/wrap/FixAccessors.java"
$PY "$D/linkcheck.py" "$CLIENT" "$IN" "$D/linkcheck-allow.txt" > "$W/unres.txt" || true
tail -1 "$W/unres.txt"
java -cp "$WW$SEP$ASM$SEP$TREE" FixAccessors "$CLIENT" "$IN" "$W/unres.txt" "$OUT"
$PY "$D/linkcheck.py" "$CLIENT" "$OUT" "$D/linkcheck-allow.txt"
