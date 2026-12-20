#!/usr/bin/env bash
# Démarre ou réveille Android (snapshot Quick Boot), idempotent. Écrit .persist/state/serial.
#   scripts/start_emulator.sh [--restart]
set -Eeuo pipefail
source "$(dirname "$0")/lib.sh"
RESTART=0; [ "${1:-}" = "--restart" ] && RESTART=1
BACKEND="${ANDROID_BACKEND_RESOLVED:-$(cat "$STATE/backend" 2>/dev/null || echo emulator)}"
TIMEOUT="$(cfg emulator.boot_timeout_s)"

keep_awake() {
  local s="$1"
  adb -s "$s" shell svc power stayon true >/dev/null 2>&1 || true
  adb -s "$s" shell settings put system screen_off_timeout 2147483647 >/dev/null 2>&1 || true
  adb -s "$s" shell input keyevent KEYCODE_WAKEUP >/dev/null 2>&1 || true
  adb -s "$s" shell wm dismiss-keyguard >/dev/null 2>&1 || true
}

start_novnc() {
  [ "$(cfg emulator.remote_screen)" = "novnc" ] || return 0
  local port; port="$(cfg emulator.novnc_port)"
  pgrep -f "x11vnc.*:99" >/dev/null || nohup x11vnc -display :99 -forever -shared -nopw -rfbport 5900 -quiet \
    > "$LOGS/x11vnc.log" 2>&1 &
  local web=/usr/share/novnc
  pgrep -f "websockify.*$port" >/dev/null || nohup websockify --web "$web" "$port" localhost:5900 \
    > "$LOGS/novnc.log" 2>&1 &
  ok "noVNC : port $port → /vnc.html (exposez le port dans CodeSandbox ; protégez l'accès)"
}

case "$BACKEND" in
  emulator)
    SERIAL="emulator-5554"
    AVD="$(cfg emulator.avd_name)"
    adb start-server >/dev/null 2>&1 || true
    if [ "$RESTART" = 1 ]; then
      log "Arrêt de l'émulateur (sauvegarde du snapshot)"
      adb -s "$SERIAL" emu kill >/dev/null 2>&1 || true
      for _ in $(seq 1 60); do pgrep -f "qemu-system.*-avd $AVD" >/dev/null || break; sleep 2; done
      pkill -9 -f "qemu-system.*-avd $AVD" 2>/dev/null || true
    fi
    if adb devices | grep -q "^$SERIAL[[:space:]]*device" && wait_boot "$SERIAL" 5; then
      ok "Émulateur déjà démarré ($SERIAL)"
    else
      if pgrep -f "qemu-system.*-avd $AVD" >/dev/null; then
        warn "Processus émulateur présent mais ADB muet : attente 60 s"
        if ! wait_boot "$SERIAL" 60; then pkill -9 -f "qemu-system.*-avd $AVD" || true; sleep 2; fi
      fi
      if ! wait_boot "$SERIAL" 1; then
        WINDOW_ARGS=(-no-window)
        if [ "$(cfg emulator.remote_screen)" = "novnc" ] && have Xvfb; then
          pgrep -f "Xvfb :99" >/dev/null || nohup Xvfb :99 -screen 0 1280x2400x24 > "$LOGS/xvfb.log" 2>&1 &
          export DISPLAY=:99; WINDOW_ARGS=()
          sleep 1
        fi
        log "Démarrage de l'émulateur $AVD (snapshot « $(cfg emulator.snapshot_name) »)"
        nohup emulator -avd "$AVD" -port 5554 "${WINDOW_ARGS[@]}" \
          -snapshot "$(cfg emulator.snapshot_name)" -accel on \
          -gpu "$(cfg emulator.gpu)" -memory "$(cfg emulator.ram_mb)" -cores "$(cfg emulator.cores)" \
          -no-audio -no-boot-anim -netdelay none -netspeed full \
          -camera-back none -camera-front none > "$LOGS/emulator.log" 2>&1 &
        echo $! > "$STATE/emulator.pid"
        adb wait-for-device 2>/dev/null &
        WAITER=$!
        if ! wait_boot "$SERIAL" "$TIMEOUT"; then
          kill "$WAITER" 2>/dev/null || true
          tail -n 30 "$LOGS/emulator.log" >&2 || true
          die "Android n'a pas fini de démarrer en ${TIMEOUT}s (voir data/logs/emulator.log)"
        fi
        kill "$WAITER" 2>/dev/null || true
        ok "Android démarré"
      fi
    fi
    start_novnc
    ;;
  redroid)
    PORT="$(cfg emulator.redroid_port)"
    SERIAL="127.0.0.1:$PORT"
    if [ "$RESTART" = 1 ]; then docker restart sudoku-redroid >/dev/null 2>&1 || true; fi
    if ! docker ps --format '{{.Names}}' | grep -q '^sudoku-redroid$'; then
      if docker ps -a --format '{{.Names}}' | grep -q '^sudoku-redroid$'; then
        docker start sudoku-redroid >/dev/null
      else
        mkdir -p "$PERSIST/redroid-data"
        docker run -d --privileged --name sudoku-redroid --restart unless-stopped \
          -v "$PERSIST/redroid-data:/data" -p "$PORT:5555" "$(cfg emulator.redroid_image)" \
          "androidboot.redroid_width=$(cfg emulator.width)" "androidboot.redroid_height=$(cfg emulator.height)" \
          "androidboot.redroid_dpi=$(cfg emulator.dpi)" "androidboot.redroid_gpu_mode=guest" >/dev/null
      fi
    fi
    for _ in $(seq 1 30); do adb connect "$SERIAL" 2>/dev/null | grep -q connected && break; sleep 2; done
    wait_boot "$SERIAL" "$TIMEOUT" || die "redroid n'a pas démarré (docker logs sudoku-redroid)"
    ok "redroid démarré ($SERIAL)"
    ;;
  remote)
    SERIAL="${ANDROID_REMOTE:?ANDROID_REMOTE non défini}"
    for _ in $(seq 1 10); do adb connect "$SERIAL" 2>/dev/null | grep -q connected && break; sleep 3; done
    wait_boot "$SERIAL" 60 || die "appareil distant $SERIAL injoignable"
    ok "Appareil distant connecté ($SERIAL)"
    ;;
  *) die "backend inconnu : $BACKEND" ;;
esac

keep_awake "$SERIAL"
echo "$SERIAL" > "$STATE/serial"
