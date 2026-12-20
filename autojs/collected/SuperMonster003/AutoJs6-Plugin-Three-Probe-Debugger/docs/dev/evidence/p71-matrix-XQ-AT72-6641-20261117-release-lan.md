# 3-Probe Debugger P7.1 matrix: XQ-AT72 (Android 12, API 31)

- Date: 2026-11-17 11:49; script `tools/e2e/check_p71_matrix.py` (only rhino-lan-launch,rhino-lan-attach,rhino-lan-wait,typescript-lan-launch,typescript-lan-attach,typescript-lan-wait,node-lan-launch,node-lan-attach,node-lan-wait,extra-node-tunnel-lan,extra-rhino-lan-token).
- AutoJs6 versionCode 6641; Node.js runtime 2.2.0 (396); TypeScript Engine 0.7.1 (126); plugin 1.0.0 (55) (release build).
- LAN pairing: one 'Allow and remember' on the phone; the key it handed out served every LAN cell.
- Counts: N/A 1, PASS 9, SKIP 1.

| Cell | Status | ms | Detail |
|---|---|---|---|
| rhino-lan-launch | PASS | 170 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-lan-attach | PASS | 2290 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-lan-wait | PASS | 1221 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-lan-launch | PASS | 392 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-lan-attach | PASS | 2470 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-lan-wait | PASS | 1246 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| node-lan-launch | PASS | 490 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-lan-attach | N/A | 2651 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-lan-wait | PASS | 10786 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| extra-node-tunnel-lan | PASS | 1817 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| extra-rhino-lan-token | SKIP | 0 | release build: token mode needs the token, readable only from the debug build (covered by the debug runs of P7.1) |
