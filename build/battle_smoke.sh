#!/usr/bin/env bash
# Renders the battle chrome with the packaged patch jar ahead of the client jars.
# Needs: MONMMO_APP_DIR (game app folder incl. lwjgl linux natives), MONMMO_WS, Xvfb on Linux.
set -euo pipefail
APP="${MONMMO_APP_DIR:?}"; WS="${MONMMO_WS:?}"
HERE="$(cd "$(dirname "$0")/.." && pwd)"
PATCH="$WS/dist/MonMMO-DarkGlass-Patch.jar"
OUT="${1:-$WS/build/battle-smoke}"
mkdir -p "$OUT" "$WS/build/battle-smoke-classes"
CP="$PATCH:$(ls "$APP"/*.jar | grep -v natives-windows | grep -v natives-macos | tr '\n' ':')"
javac -nowarn -d "$WS/build/battle-smoke-classes" -cp "$CP" "$HERE/tests/BattleVisualSmoke.java"
RUN=("${JAVA:-java}" -cp "$WS/build/battle-smoke-classes:$CP" BattleVisualSmoke "$OUT" "${2:-1280}" "${3:-720}")
if command -v xvfb-run >/dev/null && [ -z "${DISPLAY:-}" ]; then xvfb-run -a -s "-screen 0 1920x1080x24" "${RUN[@]}"; else "${RUN[@]}"; fi
