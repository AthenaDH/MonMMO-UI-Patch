#!/bin/bash
# usage: mart_smoke.sh <patch.jar> <out.png> <scenario> [w h]
set -e
UP=/mnt/user-data/uploads/MonMMO
J=/usr/lib/jvm/java-25-openjdk-amd64/bin
LIBS=$(ls $UP/app/*.jar | grep -v -e MonMMO-DarkGlass -e client-0.2.222 | tr '\n' :)
$J/javac -nowarn -d /tmp/smoke/classes -cp "$LIBS" /home/user/MonMMO-UI-Patch/tests/MartVisualSmoke.java
xvfb-run -a -s "-screen 0 2000x1200x24" $J/java -Dorg.lwjgl.util.NoChecks=true -cp "$1:$UP/app/client-0.2.222.jar:$LIBS:/tmp/smoke/classes" MartVisualSmoke $UP/baked/ui "$2" "$3" ${4:-1280} ${5:-720} 2>&1 | grep -v -e "^Picked up" | tail -40
