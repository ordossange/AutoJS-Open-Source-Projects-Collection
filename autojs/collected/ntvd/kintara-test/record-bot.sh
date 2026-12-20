#!/bin/bash
# Record a route for a given instance.
# Usage: ./record-bot.sh [instance-number] [route-name]
N="${1:-1}"
NAME="${2:-default}"
PORT=$((9221 + N))
if [ "$N" = "1" ]; then ROUTES="./routes"; else ROUTES="./routes-$N"; fi
echo "Instance $N: port=$PORT routes=$ROUTES name=$NAME"
KINTARA_PORT=$PORT KINTARA_ROUTES_DIR=$ROUTES node record-route.js "$NAME"
