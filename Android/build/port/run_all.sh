#!/usr/bin/env bash
set -e; N=${1:-all}; PAT=${2:-.*}; cd ~/work/port
CP=java:$HOME/tools/asm.jar:$HOME/tools/asm-commons.jar:$HOME/tools/asm-tree.jar
python3 -I ~/scripts/port/build_port.py $N "$PAT" | tail -6
rm -rf out-$N; mkdir out-$N
java -cp $CP RemapTool in-$N $N-map.tsv out-$N 2>&1 | grep -v Picked | tail -0
python3 -I ~/scripts/port/reverse.py $N | tail -1
java -cp $CP Graft out-$N ~/work/d2j-out/android.jar $N-graft.tsv 2>&1 | grep -v Picked | grep -c grafted || true
echo "forward:"; python3 -I ~/scripts/port/verify.py out-$N | tail -15
echo "reverse after graft:"; python3 -I ~/scripts/port/reverse.py $N | tail -8
