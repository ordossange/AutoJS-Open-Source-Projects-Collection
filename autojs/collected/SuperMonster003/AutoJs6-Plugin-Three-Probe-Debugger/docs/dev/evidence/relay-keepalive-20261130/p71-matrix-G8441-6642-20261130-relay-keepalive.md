# 3-Probe Debugger P7.1 matrix: G8441 (Android 9, API 28)

- Date: 2026-11-30 11:30; script `tools/e2e/check_p71_matrix.py` (full).
- AutoJs6 versionCode 6642; Node.js runtime 2.2.0 (415); TypeScript Engine 0.7.1 (127); plugin 1.1.0 (96) (debug build).
- LAN pairing: a paired record stored by the debug receiver as 'Allow and remember' stores it (no phone prompt; the prompt itself is roadmap E4, accepted on the phone on 2026-11-16); its key served every LAN cell.
- Counts: N/A 3, PASS 38.

| Cell | Status | ms | Detail |
|---|---|---|---|
| rhino-adb-launch | PASS | 171 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-adb-attach | PASS | 2299 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-adb-wait | PASS | 1410 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-adb-launch | PASS | 375 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-adb-attach | PASS | 2269 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-adb-wait | PASS | 1342 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| node-adb-launch | PASS | 1126 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-adb-attach | N/A | 2669 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-adb-wait | PASS | 4116 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| rhino-tunnel-launch | PASS | 1559 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-tunnel-attach | PASS | 3396 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-tunnel-wait | PASS | 2253 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-tunnel-launch | PASS | 1087 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-tunnel-attach | PASS | 3310 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-tunnel-wait | PASS | 2282 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| node-tunnel-launch | PASS | 1604 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-tunnel-attach | N/A | 4768 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-tunnel-wait | PASS | 5007 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| extra-rhino-text | PASS | 231 | text launch p71-text.js: stop line 3 value=42 exit=0 |
| extra-typescript-text | PASS | 281 | text launch p71-text.ts: stop line 3 value=42 exit=0 |
| extra-node-text | PASS | 1067 | p71-text.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| extra-threads-stop-all | PASS | 9187 | threads=2 allThreadsStopped=True worker counter 10->10 in 1.5 s, exit=0 |
| extra-threads-stop-one | PASS | 6562 | threads=2 allThreadsStopped=None worker counter 30->59 in 1.5 s, exit=0 |
| extra-child-joined | PASS | 8236 | child joined the parent session: thread '<script> / <thread>' stop line 2 (debugger), parent exit=0 |
| extra-child-sessions | PASS | 8229 | startDebugging attach by targetId, child session stop line 2, child ended=True, parent exit=0 |
| extra-just-my-code-true | PASS | 331 | step into structuredClone stopped on the next user line 3, exit=0 |
| extra-just-my-code-false | PASS | 290 | step into structuredClone entered the built-in module (structured-clone.min.js, hint subtle), exit=0 |
| extra-rhino-data-breakpoint | PASS | 545 | capability offered; info o.x / local watchable, missing name and expression form dataId null; read and unknown id unverified; stop line 6 i=1 (Paused on data breakpoint: o.x was set to 1 at line 5); condition stop i=3; hit count == 2 stop line 5 i=5; watch of local ended when work returned (changed, unverified); exit=0 |
| extra-rhino-data-breakpoint-tunnel | PASS | 1872 | capability offered; info o.x / local watchable, missing name and expression form dataId null; read and unknown id unverified; stop line 6 i=1 (Paused on data breakpoint: o.x was set to 1 at line 5); condition stop i=3; hit count == 2 stop line 5 i=5; watch of local ended when work returned (changed, unverified); exit=0 |
| extra-ui-thread-timeout | PASS | 62119 | main thread paused, automatic continue after 60.0 s (default 60 s), outputs=1 terminate exit=0 |
| rhino-lan-launch | PASS | 246 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-lan-attach | PASS | 2544 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-lan-wait | PASS | 1298 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-lan-launch | PASS | 215 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-lan-attach | PASS | 2441 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-lan-wait | PASS | 1332 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| node-lan-launch | PASS | 787 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-lan-attach | N/A | 2637 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-lan-wait | PASS | 4387 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| extra-node-tunnel-lan | PASS | 2103 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| extra-rhino-lan-token | PASS | 249 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
