# Q160 A device recheck (pairing notification, home page answers, LAN check)

Roadmap P3.5, open question Q160 = A (gap G6), decisions T173 - T175. Run by the sub-session probe-p7-plugin on
2026-11-17; every answer on the phones was tapped by the maintainer. The computer side is
`tools/e2e/check_p35_pairing.py --serial <serial> --no-install --confirm` (scripted host broker, the real LAN listener,
no taps). Phone addresses are left out.

## Xiaomi Pad 23046RP50C (968e9f18, Android 15, HyperOS 2), plugin debug build of ec5729b (VERSION_BUILD 51)

- The plugin had no notification permission at the start (`POST_NOTIFICATIONS: granted=false`).
- Settings, listening scope: loopback -> LAN saved at 00:46:20 (the step that shows the "Confirm computers on the phone"
  dialog while notifications are off; whether it showed was not recorded by the script). During the run the maintainer
  allowed the plugin's notification permission (reported by the maintainer), so the answers may have come from the
  home page card or from the notification.
- `check_p35_pairing.py --confirm` 00:47:58: RESULT PASS (open-lan, reach, relay-lan, dap-lan-waits, key-lan,
  key-another-address, revoke, e4-deny, e4-only-this-time, e4-allow-and-remember, wrong-keys-block).

## Sony XQ-AT72 (QV710AF65F, Android 12, secure lock), plugin debug build

First run (ec5729b, 00:48:58): the screen was off; the full-screen intent started the confirmation screen (00:49:13
`START ... PairingActivity`, SystemUI `No alerting: recent fullscreen`), but the screen did not show over the lock
screen, so the display stayed off and nobody could answer: e4-deny timed out, the next two prompts ended as refusals,
the three failures blocked the computer's address and wrong-keys-block failed in turn. Fix: on Android 8.1+ the
confirmation screen calls `setShowWhenLocked(true)` and `setTurnScreenOn(true)`; while the phone is locked Deny answers
at once and both Allow answers first call `requestDismissKeyguard` and answer only after the unlock succeeded.

Second run (the fix, VERSION_BUILD 52, installed with `install -r`, which also reset the failure counts), 00:56:54, the
maintainer pressed the power key to turn the screen on and off first:

- 00:57:09.669 the full-screen intent starts `PairingActivity` while the phone sleeps; 00:57:09.914
  `PowerManagerService: Waking up from Asleep (reason=WAKE_REASON_APPLICATION, details=...handleTurnScreenOn)`; the
  confirmation screen shows over the lock screen (displayed +627 ms). Deny tapped without unlocking (00:57:15).
- 00:57:15.987 the second request shows over the lock screen again; Only this time tapped, 00:57:22.382 `Activity
  requesting to dismiss Keyguard`, the maintainer unlocked, the answer arrived at 00:57:24.
- The third request (phone unlocked, screen on) came as a notification; Allow and remember tapped.
- `check_p35_pairing.py --confirm`: RESULT PASS (open-lan, reach, relay-lan, dap-lan-waits, key-lan,
  key-another-address, revoke, e4-deny, e4-only-this-time, e4-allow-and-remember, wrong-keys-block).

## Instrumented tests (ec5729b)

- XQ-AT72 (notifications allowed): the six classes `PairingNotificationDeviceTest`, `LanCheckDialogDeviceTest`,
  `StatusScreenDeviceTest`, `DapPairingTest`, `UiBridgeServiceTest`, `DebugAdapterRuntimeTest`, 48 tests: 46 passed, two
  failed on the tests themselves (a posted notification with a full-screen intent is raised to the maximum priority; an
  empty activity root measures 0 wide under the dialog) and passed after the fix (6 / 6).
- 23046RP50C (no notification permission): 48 tests, one skipped (posting with the notification permission), one
  failed on the dialog test's empty root and passed after the fix.
