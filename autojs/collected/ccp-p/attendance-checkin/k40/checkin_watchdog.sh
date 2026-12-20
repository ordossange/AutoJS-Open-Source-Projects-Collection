#!/system/bin/sh
# attendance checkin watchdog - root shell loop, independent of AutoJs6.
# MIUI kills AutoJs6 background loops overnight; this shell process
# survives and re-launches the script at scheduled times via am start.
# run_retry.js has its own 3-attempt retry with 120s delay.

LOG=/sdcard/checkin/watchdog.log
RUN_JS=/sdcard/脚本/attendance-checkin/run_retry.js
STATE_DIR=/sdcard/checkin/autojs/state

log() { echo "$(date '+%Y-%m-%d %H:%M:%S') $1" >> "$LOG"; }

launch_retry() {
    input keyevent KEYCODE_WAKEUP
    am start -a android.intent.action.VIEW \
        -n org.autojs.autojs6/org.autojs.autojs.external.open.RunIntentActivity \
        -d "file://$RUN_JS" \
        -t 'application/x-javascript'
    log "am start completed ($1)"
}

# If the phone reboots inside a punch window, the scheduled-time log key
# already exists and the old run_retry process was killed. Catch up once per
# boot, but only after /sdcard is mounted and only when today's marker is absent.
catch_up_after_reboot() {
    [ -f "$RUN_JS" ] || return 0
    [ -d "$STATE_DIR" ] || return 0

    T=$(date '+%H:%M')
    NOW_MIN=$(( ${T%%:*} * 60 + ${T##*:} ))
    TODAY=$(date '+%Y-%m-%d')
    BOOT_ID=$(cat /proc/sys/kernel/random/boot_id 2>/dev/null)
    [ -z "$BOOT_ID" ] && BOOT_ID=$(date '+%s')

    SLOT=""
    if [ "$NOW_MIN" -ge 440 ] && [ "$NOW_MIN" -le 505 ]; then
        SLOT=morning
    elif [ "$NOW_MIN" -ge 1050 ] && [ "$NOW_MIN" -le 1200 ]; then
        SLOT=evening
    fi
    [ -n "$SLOT" ] || return 0

    MARKER="$STATE_DIR/done_${SLOT}_${TODAY}.flag"
    [ -f "$MARKER" ] && return 0

    KEY="catchup $BOOT_ID $SLOT"
    if ! grep -q "$KEY" "$LOG" 2>/dev/null; then
        log "$KEY -> launching run_retry.js"
        echo "$KEY" >> "$LOG"
        launch_retry "$KEY"
    fi
}

log "watchdog started, times: 07:20 17:30"

while true; do
    catch_up_after_reboot
    T=$(date '+%H:%M')
    for TARGET in 07:20 17:30; do
        if [ "$T" = "$TARGET" ]; then
            KEY="$(date '+%Y-%m-%d') $TARGET"
            if ! grep -q "fired $KEY" "$LOG" 2>/dev/null; then
                log "fired $KEY -> launching run_retry.js"
                echo "fired $KEY" >> "$LOG"
                launch_retry "$KEY"
            fi
        fi
    done
    sleep 20
done
