# 3-Probe Debugger P7.2 stability gate: XQ-AT72 (Android 12, API 31)

- Date: 2026-11-17 00:12; script `tools/e2e/check_p72_stability.py` (checks: restriction, host-kill, plugin-kill, plugin-kill-background).
- AutoJs6 versionCode 6641; plugin 1.0.0 (48); power: on USB power.
- Counts: PASS 4.

| Check | Status | s | Detail |
|---|---|---|---|
| restriction | PASS | 0.2 | RUN_ANY_IN_BACKGROUND plugin=default AutoJs6=default (ignore = restricted; the home page shows its hint then) |
| host-kill | PASS | 5.7 | session terminated 0.5 s after the kill, listener PID unchanged, a new session meanwhile was refused at initialize (host_unavailable); AutoJs6 started again, new session stops on line 3, value 42, exit 0 after 4.0 s |
| plugin-kill | PASS | 8.5 | AutoJs6 in front: listener PID 30622->31121, back after 3.0 s (wake activity starts=0, prevent start lines=0); new session stops on line 3, value 42, exit 0 |
| plugin-kill-background | PASS | 13.2 | AutoJs6 in the background: listener PID 31121->31225, back after 4.4 s (wake activity starts=0, prevent start lines=0); new session stops on line 3, value 42, exit 0 |
