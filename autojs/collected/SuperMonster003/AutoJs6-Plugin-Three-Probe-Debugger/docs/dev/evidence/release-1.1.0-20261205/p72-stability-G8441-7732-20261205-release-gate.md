# 3-Probe Debugger P7.2 stability gate: G8441 (Android 9, API 28)

- Date: 2026-12-05 02:31; script `tools/e2e/check_p72_stability.py` (checks: restriction, host-kill, plugin-kill, plugin-kill-background).
- AutoJs6 versionCode 7732; plugin 1.1.0 (106) (debug build); power: on USB power.
- Counts: PASS 1, SKIP 3.

| Check | Status | s | Detail |
|---|---|---|---|
| restriction | PASS | 0.2 | RUN_ANY_IN_BACKGROUND plugin=default AutoJs6=default (ignore = restricted; the home page shows its hint then) |
| host-kill | SKIP | 0.1 | the phone is locked: AutoJs6 started again behind the lock screen stays on its splash screen and restores the debugging service only when its main screen opens; unlock the phone and run these checks again |
| plugin-kill | SKIP | 0.1 | the phone is locked: AutoJs6 started again behind the lock screen stays on its splash screen and restores the debugging service only when its main screen opens; unlock the phone and run these checks again |
| plugin-kill-background | SKIP | 0.1 | the phone is locked: AutoJs6 started again behind the lock screen stays on its splash screen and restores the debugging service only when its main screen opens; unlock the phone and run these checks again |
