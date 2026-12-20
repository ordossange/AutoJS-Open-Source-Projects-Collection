#!/bin/bash
# Chop wood forever. No phases, no targets.
#
# Usage:
#   ./grind-wood.sh           # instance 1, port 9222
#   ./grind-wood.sh 2         # instance 2, port 9223

set -e
trap 'echo; echo "[grind-wood] interrupted"; exit 130' INT TERM

INSTANCE="${1:-1}"
PORT=$((9221 + INSTANCE))
export KINTARA_PORT="$PORT"

echo "[grind-wood] port=$PORT instance=$INSTANCE — chopping forever (Ctrl+C to stop)"
KINTARA_STATS_FILE="./stats-vision-auto-i${INSTANCE}.json" \
  node vision-auto.js
