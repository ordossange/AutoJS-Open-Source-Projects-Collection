# P10.2d: VS Code data breakpoints on G8441 (manual part)

Roadmap P10.2d, the "VS Code data breakpoints" cell of the P7.1 matrix. Written by the sub-session probe-dbp-dap on
2026-11-18; the steps in VS Code were done by the maintainer. The protocol round trips of the same cell (capability,
`dataBreakpointInfo`, `setDataBreakpoints`, stop, condition, hit count, invalidation event) are automated over the real
channel in `tools/e2e/check_p71_matrix.py` (cells `extra-rhino-data-breakpoint` and `-tunnel`, report
`p71-matrix-G8441-6641-20261118-dbp.md`); this checklist covers what only the VS Code interface shows.

## Environment

- Phone: Sony G8441 (BH900ASK9E, Android 9) with a debug AutoJs6 built in an isolated clone of the shared host master
  67f96bebd (`VERSION_BUILD` 6641 inside the clone only), a 3-Probe Debugger debug build (1.1.0, build 66) of the
  P10.2d working tree, the same as commit 35dee1c except the `data_breakpoints` entry of `debugAdapterFeatures` (which
  the host does not read); listener opened by the `tools/e2e` helpers, reached through
  `adb forward tcp:18347 tcp:8347`.
- Computer: VS Code 1.143.0 started with its own user data and extension directories, only the AutoJs6 extension 1.3.0
  installed (`autojs6-vscode-ext-1.3.0.vsix`, md5 dd9e91e0), a workspace with `data.js` (the `r-data.js` script of the
  matrix) and a `launch.json` entry `type: autojs6`, `request: launch`, `host: 127.0.0.1`, `port: 18347`,
  `program: ${file}` (manual plan: no bootstrap).

```js
function work(o, n) {
  var local = 0;
  for (var i = 1; i <= n; i++) {
    local = local + i;
    o.x = i;
    var after = i;
  }
  return local;
}
var total = work({ x: 0 }, 5);
console.log("data " + total);
```

## Steps and results

1. Breakpoint on line 4, F5. Expected: a stop on line 4. Result: PASS.
2. VARIABLES > Local, expand `o`, right-click `x`. Expected: the menu has "Break on Value Change"; choosing it lists
   `o.x` in BREAKPOINTS; `local` offers the same item. Result: PASS.
3. Remove the line 4 breakpoint, F5. Expected: a stop on line 6 (the statement after the write), the reason "Paused on
   data breakpoint" with "o.x was set to 1 at line 5", `i` = 1. Result: PASS.
4. BREAKPOINTS > right-click `o.x` > Edit Condition `$newValue >= 3`, F5. Expected: a stop on line 6 with `i` = 3.
   Result: PASS.
5. Remove `o.x` (the x of its row in BREAKPOINTS, or Remove Breakpoint in its context menu; unchecking it works too),
   watch `local` with Edit Hit Count `== 2`, F5. Expected: a stop on line 5 with `i` = 5. Result: PASS.
6. Invalidation: see below. Result: PASS with the revised step.
7. After the session ends, BREAKPOINTS no longer lists the data breakpoint (`canPersist` is false). Result: PASS.

### Step 6

The first version of the step pressed F5 after step 5 and expected the `local` row to turn unverified. The script ends
a few milliseconds after `work` returns, so the session closed right after the `breakpoint` event and VS Code dropped
the session data with it (step 7); nothing could be seen, while the console showed `data 15` as expected. VS Code
1.143 does apply `changed` events to data breakpoints (`onDidBreakpoint` in the workbench looks the id up among the data
breakpoints too), so the step was revised to pause after the invalidation:

1. Breakpoint on line 4, F5; watch `local` with Break on Value Change and Edit Hit Count `> 100` (it never stops).
2. Move the line breakpoint to line 11, F5. Expected: a stop on line 11; hovering the `local` row in BREAKPOINTS shows
   "The watched place no longer exists: its function returned, it was deleted or turned into an accessor, the array got
   shorter, or the object was collected".
3. F5: the script ends, the console shows `data 15`.

Result: PASS (screenshot `p102d-vscode-data-breakpoint-gone-20261118.png`, taken with the pointer on the `local` row).
VS Code does not dim the label of an unverified breakpoint: its breakpoints view only marks rows of a session without
`supportsDataBreakpoints` as disabled and shows the state through the row icon and the hover text (the grey background
in the screenshot is the hover highlight); the data breakpoint row showed no icon in this theme. Without a pause after
the invalidation (the original step) the message cannot be seen in VS Code.

## Not covered

- Read and read-write watches: AutoJs6 only stops after writes and answers `accessTypes: ["write"]`, so VS Code offers
  "Break on Value Change" only; the readable refusal of other access types is covered by the automated cells.
- Node.js scripts (debugged through the Inspector relay with a CDP debugger; not part of P10.2d).
