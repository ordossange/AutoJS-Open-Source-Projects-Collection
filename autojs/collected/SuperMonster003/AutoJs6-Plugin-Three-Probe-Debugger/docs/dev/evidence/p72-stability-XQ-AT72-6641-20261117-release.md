# 3-Probe Debugger P7.2 stability gate: XQ-AT72 (Android 12, API 31)

- Date: 2026-11-17 11:19; script `tools/e2e/check_p72_stability.py` (checks: restriction, host-kill, plugin-kill, plugin-kill-background).
- AutoJs6 versionCode 6641; plugin 1.0.0 (55) (release build); power: on USB power.
- Counts: PASS 3, SKIP 1.

| Check | Status | s | Detail |
|---|---|---|---|
| restriction | PASS | 0.2 | RUN_ANY_IN_BACKGROUND plugin=default AutoJs6=default (ignore = restricted; the home page shows its hint then) |
| host-kill | PASS | 6.3 | session terminated 0.2 s after the kill, listener PID unchanged, a new session meanwhile was refused at initialize (host_unavailable); AutoJs6 started again, new session stops on line 3, value 42, exit 0 after 5.7 s |
| plugin-kill | PASS | 5.7 | AutoJs6 in front: listener PID 17449->17805 (ended by am crash, gone after 0.5 s), back after 1.6 s (wake activity starts=0, prevent start lines=0); new session stops on line 3, value 42, exit 0 |
| plugin-kill-background | SKIP | 7.2 | release build: the listener runs as a foreground service with AutoJs6 in the background, so Android would show its crash dialog for am crash and keep the process until the dialog closes; no other way to end a release build's process without root (covered by the debug runs with SIGKILL) |
