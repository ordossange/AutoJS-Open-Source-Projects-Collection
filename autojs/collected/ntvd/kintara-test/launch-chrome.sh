#!/bin/bash
# Launch a Chrome instance for the kintara-bot.
# Usage: ./launch-chrome.sh [instance-number]
#   ./launch-chrome.sh       -> instance 1 (default): port 9222, browser-data/
#   ./launch-chrome.sh 2     -> instance 2:           port 9223, browser-data-2/
#   ./launch-chrome.sh 3     -> instance 3:           port 9224, browser-data-3/
N="${1:-1}"
PORT=$((9221 + N))
if [ "$N" = "1" ]; then DIR="browser-data"; else DIR="browser-data-$N"; fi
ROOT="$(cd "$(dirname "$0")" && pwd)"
echo "Instance $N: port=$PORT dir=$ROOT/$DIR"
/Applications/Google\ Chrome.app/Contents/MacOS/Google\ Chrome \
  --user-data-dir="$ROOT/$DIR" \
  --remote-debugging-port=$PORT \
  --no-first-run \
  --no-default-browser-check \
  --disable-blink-features=AutomationControlled
