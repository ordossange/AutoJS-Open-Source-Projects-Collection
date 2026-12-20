# 3-Probe Debugger P7.1 matrix: XQ-AT72 (Android 12, API 31)

- Date: 2026-11-17 11:02; script `tools/e2e/check_p71_matrix.py` (full).
- AutoJs6 versionCode 6641; Node.js runtime 2.2.0 (396); TypeScript Engine 0.7.0 (123); plugin 1.0.0 (55) (release build).
- LAN pairing: not run.
- Counts: N/A 11, PASS 26.

| Cell | Status | ms | Detail |
|---|---|---|---|
| rhino-adb-launch | PASS | 92 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-adb-attach | PASS | 2187 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-adb-wait | PASS | 1243 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-adb-launch | PASS | 148 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-adb-attach | PASS | 2227 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-adb-wait | PASS | 1254 | attach waitForTarget before the start, waitForAttach returned true, stop line 3, exit=0 |
| node-adb-launch | PASS | 470 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-adb-attach | N/A | 2324 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-adb-wait | PASS | 3502 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| rhino-tunnel-launch | PASS | 1003 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-tunnel-attach | PASS | 3016 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-tunnel-wait | PASS | 2053 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-tunnel-launch | PASS | 932 | breakpoint placed (verified=[False] until the script loads), stop line 3 of t-launch.ts value=42 exit=0 |
| typescript-tunnel-attach | PASS | 3012 | attached to the running t-loop.ts, stop line 4, ticks>0, terminate exit=1 |
| typescript-tunnel-wait | PASS | 2051 | attach waitForTarget before the start, waitForAttach returned true, stop line 3, exit=0 |
| node-tunnel-launch | PASS | 1203 | n-entry.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| node-tunnel-attach | N/A | 4067 | by design (T17): attach to a Node.js target answered not_attachable (2020) with the hint to launch with engine node |
| node-tunnel-wait | PASS | 4239 | held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed=1 close=1000 exit=0 stdout=False |
| extra-rhino-text | PASS | 125 | text launch p71-text.js: stop line 3 value=42 exit=0 |
| extra-typescript-text | PASS | 150 | text launch p71-text.ts: stop line 3 value=42 exit=0 |
| extra-node-text | PASS | 415 | p71-text.mjs: event relay port 8348, entry url file, paused 'Break on start' line 0, resume, close 1000, exit=0 |
| extra-threads-stop-all | PASS | 8814 | threads=2 allThreadsStopped=True worker counter 10->10 in 1.5 s, exit=0 |
| extra-threads-stop-one | PASS | 6282 | threads=2 allThreadsStopped=None worker counter 30->60 in 1.5 s, exit=0 |
| extra-child-joined | PASS | 8161 | child joined the parent session: thread '<script> / <thread>' stop line 2 (debugger), parent exit=0 |
| extra-child-sessions | PASS | 8170 | startDebugging attach by targetId, child session stop line 2, child ended=True, parent exit=0 |
| extra-just-my-code-true | PASS | 180 | step into structuredClone stopped on the next user line 3, exit=0 |
| extra-just-my-code-false | PASS | 164 | step into structuredClone entered the built-in module (structured-clone.min.js, hint subtle), exit=0 |
| extra-ui-thread-timeout | PASS | 61534 | main thread paused, automatic continue after 60.1 s (default 60 s), outputs=1 terminate exit=0 |
| rhino-lan-launch | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| rhino-lan-attach | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| rhino-lan-wait | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| typescript-lan-launch | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| typescript-lan-attach | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| typescript-lan-wait | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| node-lan-launch | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| node-lan-attach | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
| node-lan-wait | N/A | 0 | --no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT) |
