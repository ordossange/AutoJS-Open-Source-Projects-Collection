# 3-Probe Debugger P7.2 stability gate: G8441 (Android 9, API 28)

- Date: 2026-11-30 11:29; script `tools/e2e/check_p72_stability.py` (checks: restriction, host-kill, plugin-kill, plugin-kill-background).
- AutoJs6 versionCode 6642; plugin 1.1.0 (96) (debug build); power: on USB power.
- Counts: PASS 4.

| Check | Status | s | Detail |
|---|---|---|---|
| restriction | PASS | 0.2 | RUN_ANY_IN_BACKGROUND plugin=default AutoJs6=default (ignore = restricted; the home page shows its hint then) |
| host-kill | PASS | 13.4 | session terminated 0.3 s after the kill, listener PID unchanged, a new session meanwhile was refused at initialize (host_unavailable); AutoJs6 started again, new session stops on line 3, value 42, exit 0 after 12.4 s |
| plugin-kill | PASS | 8.6 | AutoJs6 in front: listener PID 30654->31226 (SIGKILL by the debug receiver), back after 4.3 s (wake activity starts=0, prevent start lines=0); new session stops on line 3, value 42, exit 0 |
| plugin-kill-background | PASS | 13.0 | AutoJs6 in the background: listener PID 31226->31299 (SIGKILL by the debug receiver), back after 5.3 s (wake activity starts=0, prevent start lines=0); new session stops on line 3, value 42, exit 0 |
