# 3-Probe Debugger P7.1 matrix: Android_SDK_built_for_x86 (Android 7.0, API 24)

- Date: 2026-11-16 22:18; script `tools/e2e/check_p71_matrix.py` (only rhino-adb-launch,rhino-adb-attach,rhino-adb-wait,rhino-tunnel-launch,rhino-tunnel-attach,rhino-tunnel-wait,typescript-adb-launch,node-adb-wait,rhino-lan-wait,extra-threads-stop-all,extra-child-joined,extra-just-my-code-true,extra-rhino-text).
- AutoJs6 versionCode 6641; Node.js runtime not installed; TypeScript Engine 0.7.0 (123); plugin 1.0.0 (43).
- LAN pairing: not run.
- Counts: N/A 5, PASS 10.

| Cell | Status | ms | Detail |
|---|---|---|---|
| rhino-adb-launch | PASS | 114 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-adb-attach | PASS | 2344 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-adb-wait | PASS | 1373 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| typescript-adb-launch | N/A | 0 | the TypeScript Engine compiles in the system WebView, and the WebView of this API 24 image cannot parse its compiler (SyntaxError in compiler-host.js; p7-found-gaps F4); covered on the three phones |
| node-adb-wait | N/A | 0 | Node.js runtime x86 builds are not validated on emulators (3-probe board rule); covered on the three arm64 phones |
| rhino-tunnel-launch | PASS | 938 | breakpoint placed (verified=[False] until the script loads), stop line 3 of r-launch.js value=42 exit=0 |
| rhino-tunnel-attach | PASS | 3244 | attached to the running r-loop.js, stop line 4, ticks>0, terminate exit=1 |
| rhino-tunnel-wait | PASS | 2397 | attach waitForTarget before the start, waitForAttach returned true, stop line 2, exit=0 |
| extra-rhino-text | PASS | 169 | text launch p71-text.js: stop line 3 value=42 exit=0 |
| extra-typescript-text | N/A | 0 | the TypeScript Engine compiles in the system WebView, and the WebView of this API 24 image cannot parse its compiler (SyntaxError in compiler-host.js; p7-found-gaps F4); covered on the three phones |
| extra-node-text | N/A | 0 | Node.js runtime x86 builds are not validated on emulators (3-probe board rule); covered on the three arm64 phones |
| extra-threads-stop-all | PASS | 8940 | threads=2 allThreadsStopped=True worker counter 10->10 in 1.5 s, exit=0 |
| extra-child-joined | PASS | 8155 | child joined the parent session: thread '<script> / <thread>' stop line 2 (debugger), parent exit=0 |
| extra-just-my-code-true | PASS | 141 | step into structuredClone stopped on the next user line 3, exit=0 |
| rhino-lan-wait | N/A | 0 | no LAN between the computer and this device (emulator behind its own NAT) |
