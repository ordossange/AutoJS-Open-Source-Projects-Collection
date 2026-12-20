# 3-Probe Debugger P7.1 matrix: G8441 (Android 9, API 28)

- Date: 2026-12-05 02:28; script `tools/e2e/check_p71_matrix.py` (full).
- AutoJs6 versionCode 7732; Node.js runtime 2.2.0 (415); TypeScript Engine 0.7.1 (127); plugin 1.1.0 (106) (debug build).
- LAN pairing: a paired record stored by the debug receiver as 'Allow and remember' stores it (no phone prompt; the prompt itself is roadmap E4, accepted on the phone on 2026-11-16); its key served every LAN cell.
- Counts: N/A 3, PASS 38.

| Cell | Status | ms | Detail |
|---|---|---|---|
| rhino-adb-launch | PASS | 183 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-adb-attach | PASS | 2326 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-adb-wait | PASS | 1305 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-adb-launch | PASS | 208 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-adb-attach | PASS | 2359 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-adb-wait | PASS | 1355 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| node-adb-launch | PASS | 1383 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-adb-attach | N/A | 3252 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-adb-wait | PASS | 4168 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| rhino-tunnel-launch | PASS | 1403 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-tunnel-attach | PASS | 3397 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-tunnel-wait | PASS | 2165 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-tunnel-launch | PASS | 1014 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-tunnel-attach | PASS | 3211 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-tunnel-wait | PASS | 2192 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| node-tunnel-launch | PASS | 1585 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-tunnel-attach | N/A | 4694 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-tunnel-wait | PASS | 5014 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| extra-rhino-text | PASS | 234 | text launch p71-text.js: stop line 3 value=42 exit=0 |
| extra-typescript-text | PASS | 291 | text launch p71-text.ts: stop line 3 value=42 exit=0 |
| extra-node-text | PASS | 1060 | p71-text.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| extra-threads-stop-all | PASS | 11960 | threads=2 allThreadsStopped=True worker counter 8->8 in 1.5 s, exit=0 |
| extra-threads-stop-one | PASS | 9243 | threads=2 allThreadsStopped=None worker counter 22->42 in 1.5 s, exit=0 |
| extra-child-joined | PASS | 8268 | child joined the parent session: thread '<script> / <thread>' stop line 2 (debugger), parent exit=0 |
| extra-child-sessions | PASS | 8274 | startDebugging attach by targetId, child session stop line 2, child ended=True, parent exit=0 |
| extra-just-my-code-true | PASS | 289 | step into structuredClone stopped on the next user line 3, exit=0 |
| extra-just-my-code-false | PASS | 254 | step into structuredClone entered the built-in module (structured-clone.min.js, hint subtle), exit=0 |
| extra-rhino-data-breakpoint | PASS | 473 | capability offered; info o.x / local watchable, missing name and expression form dataId null; read and unknown id unverified; stop line 6 i=1 (Paused on data breakpoint: o.x was set to 1 at line 5); condition stop i=3; hit count == 2 stop line 5 i=5; watch of local ended when work returned (changed, unverified); exit=0 |
| extra-rhino-data-breakpoint-tunnel | PASS | 1780 | capability offered; info o.x / local watchable, missing name and expression form dataId null; read and unknown id unverified; stop line 6 i=1 (Paused on data breakpoint: o.x was set to 1 at line 5); condition stop i=3; hit count == 2 stop line 5 i=5; watch of local ended when work returned (changed, unverified); exit=0 |
| extra-ui-thread-timeout | PASS | 61312 | main thread paused, automatic continue after 60.0 s (default 60 s), outputs=1 terminate exit=0 |
| rhino-lan-launch | PASS | 584 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-lan-attach | PASS | 2486 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-lan-wait | PASS | 1282 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-lan-launch | PASS | 209 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-lan-attach | PASS | 2515 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-lan-wait | PASS | 2647 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| node-lan-launch | PASS | 1397 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-lan-attach | N/A | 3342 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-lan-wait | PASS | 4539 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| extra-node-tunnel-lan | PASS | 2264 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| extra-rhino-lan-token | PASS | 465 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
