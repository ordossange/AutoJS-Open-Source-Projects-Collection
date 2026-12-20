# 3-Probe Debugger P7.1 matrix: G8441 (Android 9, API 28)

- Date: 2026-12-05 10:50; script `tools/e2e/check_p71_matrix.py` (only rhino-adb-launch,rhino-adb-attach,rhino-adb-wait,typescript-adb-launch,node-adb-launch,rhino-tunnel-launch,extra-rhino-data-breakpoint).
- AutoJs6 versionCode 7732; Node.js runtime 2.2.0 (415); TypeScript Engine 0.7.1 (127); plugin 1.1.0 (106) (release build).
- LAN pairing: not run.
- Counts: PASS 7.

| Cell | Status | ms | Detail |
|---|---|---|---|
| rhino-adb-launch | PASS | 192 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-adb-attach | PASS | 2272 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-adb-wait | PASS | 1265 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-adb-launch | PASS | 302 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| node-adb-launch | PASS | 839 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| rhino-tunnel-launch | PASS | 980 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| extra-rhino-data-breakpoint | PASS | 430 | capability offered; info o.x / local watchable, missing name and expression form dataId null; read and unknown id unverified; stop line 6 i=1 (Paused on data breakpoint: o.x was set to 1 at line 5); condition stop i=3; hit count == 2 stop line 5 i=5; watch of local ended when work returned (changed, unverified); exit=0 |
