# P7.1 E4 manual checklist (VS Code extension 1.2.0 with 3-Probe Debugger)

Roadmap P7.1, second item (extension part of E4). Written and run by the sub-session probe-vscode-rel on 2026-11-16;
the steps on the phone and in VS Code were done by the maintainer. Copied here from the batch 8 hand-over note
(`vscode-rel-roadmap-patch.md`, section 5) as the plugin's evidence; the automated E4 scenarios live in the extension
repository (`src/itest/`, extension commits f529505 / b15877a).

## Environment

- Phone: Redmi 22120RN86C (MIUI, Android 13) with a debug AutoJs6 built in an isolated clone of the shared host master
  (`VERSION_BUILD` 6641 inside the clone only), 3-Probe Debugger debug build of plugin commit fd6339d (official
  signature), listening on the local network, token mode off, no pairing record for this computer; AutoJs6 in server
  mode.
- Computer: an isolated VS Code (own user data and extension directories) with only the 1.2.0 vsix installed (packed
  at extension commit 351d4b2, md5 beb00050), a workspace with one `demo.js` and no `launch.json`.
- About 15 minutes.

## Steps

Each step lists what to do in VS Code, what to tap on the phone and what should be seen.

1. Connect: command palette `AutoJs6: Connect` -> `[ Connect ] - Client mode | LAN` -> enter the phone's address.
   Expected: the status bar and the device view show the Redmi.
2. F5 without `launch.json`: open `demo.js`, set a breakpoint on line 6 (`console.log`), press F5. Expected: VS Code asks
   which debugger to use and lists AutoJs6; choose AutoJs6.
3. Deny: about 1.5 s after step 2 VS Code shows "AutoJs6: confirm this computer on Redmi ... (3-Probe Debugger asks on
   the phone)"; tap "Deny" on the phone. Expected: the notification goes away, VS Code reports that the phone did not
   allow it, the debug session ends.
4. Only this time: press F5 again (VS Code no longer asks for the debugger), tap "Only this time". Expected: a stop on
   line 6 with `total` = 6 in the variables; continue, the session ends. Press F5 again: the phone asks again (answer it
   in step 5).
5. Allow and remember: tap "Allow and remember". Expected: VS Code says "AutoJs6: Redmi ... remembered this computer;
   VS Code keeps the pairing key, so the phone will not ask again" and stops at the breakpoint; continue. Press F5
   again: the phone does not ask, the script stops at the breakpoint; continue.
6. Forget the key: command palette `AutoJs6: Forget a Phone's Debug Pairing Key` -> choose the Redmi. Expected: a note
   that the key is forgotten, suggesting to revoke the computer in 3-Probe Debugger too. Press F5: the phone asks again;
   tap "Allow and remember".
7. Revoke on the phone: press F5 and stop at the breakpoint, then open 3-Probe Debugger on the phone -> Paired computers
   -> revoke this computer. Expected: the VS Code debug session ends with "AutoJs6: Redmi ... no longer knows this
   computer; the saved pairing key was removed and the phone will ask again".
8. Error guidance: turn 3-Probe Debugger off in the Plugin Center of AutoJs6, then press F5 in VS Code. Expected:
   "3-Probe Debugger is turned off in the plugin center of AutoJs6 on Redmi ..." with Retry / Learn More; Learn More
   opens the AutoJs6 documentation site; turn the plugin on again on the phone and click Retry. Expected: the phone
   asks (the computer was revoked in step 7); "Allow and remember" stops at the breakpoint.

Covered by automation, not repeated by hand: the token mode (extension scenario `lan-token`), keeping the key across an
address change (this repository's `check_p35_pairing.py`, check `key-another-address`; the extension identifies a phone
as `device:<device_id>`, unit tests), conditional breakpoints, log points, setting a value, watches, hover, disconnect and
attach again, the three script sources and the three channels (extension scenarios `e4-*`, `adb-*`, `lan-*`,
`tunnel-*`).

## Result

2026-11-16 22:0x, maintainer: all 8 steps passed. Feedback: the three answers of a pairing request exist only in the
notification; without the notification permission the phone cannot answer, and MIUI does not pop the notification up by
default, so it has to be pulled down (gap G6 of `vscode-found-gaps.md`, open decision Q160 for the plugin). Extension
commit d04708d words its waiting notice as "3-Probe Debugger asks in the phone's notifications (pull the notification
shade down if it does not pop up)" and its README FAQ has an entry for a missing request (10 languages).
