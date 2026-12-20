#!/bin/bash
# Quick catalog of commands in this repo. Run: ./info.sh
cat <<'EOF'

KINTARA-BOT — COMMANDS
======================

SETUP / CHROME
  ./launch-chrome.sh [N]            Start Chrome with CDP on port 9221+N (default 1 → 9222)
  node setup-login.js               One-time browser login helper

BOTS
  node fish-and-cook.js             Combined fish + cook grinder (level 5 goal).
                                    Needs cook-coords.json (see RECORDING).
  node vision-fish.js               Fishing only. Vision-detects water + auto-casts.
  node cook.js                      Cooks fish via recorded click sequence (run mode).
  node vision-auto.js               Tree chopper (vision-routed, full recovery).
  node vision-chop.js               Tree chopper (simpler vision pass).
  node run-route.js                 Replay a recorded route (used by run-bot.sh).
  ./run-bot.sh [N]                  Wrapper for run-route.js for instance N.

RECORDING (one-time setup)
  node cook.js record               Record [firepit, +button, cookButton] → cook-coords.json
                                    Click each in order, then press "q" in the game.
  node record-route.js              Record a chopping route (for run-route.js).
  ./record-bot.sh [N]               Wrapper for record-route.js.

PROBES / SAMPLING
  node probe-fish.js                Log fish/cook XP HTTP POSTs and other interesting WS frames.
  node sample-color.js              Click anywhere → prints RGB of that pixel.
  node sample-water.js              Click water → prints center pixel + 4 offsets (resting vs hover).
  node sample-highlight.js          Sample hover highlight specifically.
  node palette-screenshot.js        Dump a color palette of the current screenshot.

CALIBRATION
  node calibrate.js                 Calibrate world-to-screen tile mapping.
  node calibrate-tiles.js           Tile-size calibration helper.

UTILITIES
  node clear-routes.js              Delete saved routes.
  node wstest.js                    Minimal WS frame echo (debug).

KEY ENV VARS
  KINTARA_PORT=9222                 CDP port to attach to (default 9222 = instance 1).
  KINTARA_FISH_TARGET=500           fish-and-cook.js stop-fishing threshold.
  KINTARA_COOK_TARGET=200           fish-and-cook.js stop-cooking threshold.
  KINTARA_COOK_BATCH=10             Raw fish per cook cycle.
  KINTARA_COOK_COORDS=./cook-coords.json
  KINTARA_FISH_THRESHOLD=10000      vision-fish.js inventory pause point.
  KINTARA_WOOD_THRESHOLD=19000      vision-auto.js inventory pause point.
  KINTARA_STATS_FILE=./stats-*.json Where to persist lifetime stats.

EOF
