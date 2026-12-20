#!/usr/bin/env bash
# Arrêt propre : bot (SIGTERM, fin du coup en cours), émulateur (snapshot sauvegardé), noVNC, redroid.
#   scripts/teardown.sh            arrêt
#   scripts/teardown.sh --purge --yes   + suppression AVD, SDK, venv (les données data/ sont conservées)
set -uo pipefail
source "$(dirname "$0")/lib.sh"
PURGE=0; CONFIRM=0
for a in "$@"; do [ "$a" = "--purge" ] && PURGE=1; [ "$a" = "--yes" ] && CONFIRM=1; done
BACKEND="$(cat "$STATE/backend" 2>/dev/null || echo emulator)"

if pgrep -f "bot.main run" >/dev/null; then
  log "Arrêt du bot"
  pkill -TERM -f "bot.main run" || true
  for _ in $(seq 1 20); do pgrep -f "bot.main run" >/dev/null || break; sleep 0.5; done
  pkill -KILL -f "bot.main run" 2>/dev/null || true
  ok "bot arrêté"
fi

case "$BACKEND" in
  emulator)
    if adb devices 2>/dev/null | grep -q '^emulator-5554'; then
      log "Arrêt de l'émulateur (le snapshot Quick Boot est sauvegardé)"
      adb -s emulator-5554 emu kill >/dev/null 2>&1 || true
      for _ in $(seq 1 60); do pgrep -f "qemu-system" >/dev/null || break; sleep 2; done
    fi
    pkill -f "qemu-system" 2>/dev/null || true
    ;;
  redroid) docker stop sudoku-redroid >/dev/null 2>&1 && ok "redroid arrêté" ;;
  remote) adb disconnect "${ANDROID_REMOTE:-}" >/dev/null 2>&1 || true ;;
esac
pkill -f "websockify" 2>/dev/null || true
pkill -f "x11vnc" 2>/dev/null || true
pkill -f "Xvfb :99" 2>/dev/null || true
ok "arrêt terminé"

if [ "$PURGE" = 1 ]; then
  [ "$CONFIRM" = 1 ] || die "ajoutez --yes pour confirmer la suppression de l'AVD, du SDK et du venv"
  docker rm -f sudoku-redroid >/dev/null 2>&1 || true
  rm -rf "$ANDROID_AVD_HOME" "$ANDROID_SDK_ROOT" "$VENV" "$PERSIST/jre" "$PERSIST/redroid-data" "$STATE"/setup_done.*
  ok "purge effectuée (data/ conservé : statistiques, logs, configuration)"
fi
