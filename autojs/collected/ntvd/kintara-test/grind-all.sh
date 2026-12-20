#!/bin/bash
# Interactive grind. Prompts for targets, saves them to grind-targets.json,
# then runs each available bot in sequence until its target is reached.
#
# Usage:
#   ./grind-all.sh        # instance 1
#   ./grind-all.sh 2      # instance 2 (port 9223)

set -e
trap 'echo; echo "[grind-all] interrupted"; exit 130' INT TERM

INSTANCE="${1:-1}"
PORT=$((9221 + INSTANCE))
SUFFIX="-i${INSTANCE}"
export KINTARA_PORT="$PORT"

echo
echo "=== Grind targets (additional resources to gain this session) ==="
echo "Type a single line of 5 numbers separated by spaces:"
echo "  wood  coal  stone  fish_caught  cooked"
echo "Example: 1300 380 0 15 0     (no need = 0)"
echo
read -r -p "> " wood coal stone fish_caught cooked

wood=${wood:-0}
coal=${coal:-0}
stone=${stone:-0}
fish_caught=${fish_caught:-0}
cooked=${cooked:-0}

cat > grind-targets.json <<EOF
{
  "wood": ${wood},
  "coal": ${coal},
  "stone": ${stone},
  "fish_caught": ${fish_caught},
  "cooked_fish_meat": ${cooked}
}
EOF

echo
echo "Saved grind-targets.json:"
cat grind-targets.json
echo

banner() {
  echo
  echo "================================================================"
  echo "  $1"
  echo "  port=$PORT  instance=$INSTANCE  $(date +%H:%M:%S)"
  echo "================================================================"
  echo
}

# Phase 1: wood
if [ "$wood" -gt 0 ]; then
  banner "PHASE 1 — chopping until +${wood} wood"
  KINTARA_WOOD_TARGET="$wood" \
  KINTARA_STATS_FILE="./stats-vision-auto${SUFFIX}.json" \
    node vision-auto.js
fi

# Phase 2: fishing + cooking
if [ "$fish_caught" -gt 0 ] || [ "$cooked" -gt 0 ]; then
  banner "PHASE 2 — fishing ${fish_caught} catches + cooking ${cooked}"
  KINTARA_FISH_TARGET="$fish_caught" \
  KINTARA_COOK_TARGET="$cooked" \
  KINTARA_STATS_FILE="./stats-fish-and-cook${SUFFIX}.json" \
    node fish-and-cook.js
fi

# Phase 3: mining (single bot covers coal + stone)
mine_total=$((coal + stone))
if [ "$mine_total" -gt 0 ]; then
  banner "PHASE 3 — mining ${mine_total} rocks (coal ${coal} + stone ${stone})"
  KINTARA_MINE_TARGET="$mine_total" \
  KINTARA_STATS_FILE="./stats-vision-mine${SUFFIX}.json" \
    node vision-mine.js
fi

# Phase ∞ — chop wood indefinitely once all targeted tasks are done.
banner "PHASE ∞ — chopping wood forever (Ctrl+C to stop)"
KINTARA_WOOD_TARGET=0 \
KINTARA_STATS_FILE="./stats-vision-auto${SUFFIX}.json" \
  node vision-auto.js
