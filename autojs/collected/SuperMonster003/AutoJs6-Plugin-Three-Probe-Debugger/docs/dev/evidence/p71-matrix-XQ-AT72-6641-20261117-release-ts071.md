# 3-Probe Debugger P7.1 matrix: XQ-AT72 (Android 12, API 31)

- Date: 2026-11-17 11:31; script `tools/e2e/check_p71_matrix.py` (only typescript-adb-wait,typescript-tunnel-wait).
- AutoJs6 versionCode 6641; Node.js runtime 2.2.0 (396); TypeScript Engine 0.7.1 (126); plugin 1.0.0 (55) (release build).
- LAN pairing: not run.
- Counts: PASS 2.

| Cell | Status | ms | Detail |
|---|---|---|---|
| typescript-adb-wait | PASS | 2510 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-tunnel-wait | PASS | 2049 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
