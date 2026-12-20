#!/bin/bash
# Run the bot for a given instance.
# Usage: ./run-bot.sh [instance-number]
N="${1:-1}"
PORT=$((9221 + N))
if [ "$N" = "1" ]; then
  ROUTES="./routes"
  STATS="./stats.json"
else
  ROUTES="./routes-$N"
  STATS="./stats-$N.json"
fi
echo "Instance $N: port=$PORT routes=$ROUTES stats=$STATS"
KINTARA_PORT=$PORT KINTARA_ROUTES_DIR=$ROUTES KINTARA_STATS_FILE=$STATS node run-route.js
