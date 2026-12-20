# DAP server of the plugin

Scope: roadmap P3.2 (transport and sessions), P3.3 (request mapping), P3.5 (pairing and security), P3.6 (development
connection tunnels) and P3.7 (Node.js Inspector relay). The server runs in the plugin process
`:debug_adapter`, listens on the DAP port (default 8347) and speaks DAP 1.71 to editors. It forwards debugging work to
the host debug broker of `plugin-api/debug-adapter-api` (contract version 1, host document
`docs/dev/debug-adapter-protocol-v1.md`). The control plane (`openServer`, status, foreground service) is P3.1, see
roadmap T94 - T99.

Code: package `dap` (`DapFraming`, `DapMessages`, `DapLink`, `DapConnection`, `DapTunnelLink`, `DapSession`,
`DapCapabilities`, `DapClientInfo`, `DapAdmission`, `DapServerEndpoint`, `DapMapping`, `BrokerChannel`, `NodeInspectorRelay`,
`RelayPassThrough`),
package `server` for pairing (`PairingStore`, `PairingTokens`, `FailureLimiter`, `PairingSupport`) and package
`ui.pairing` for the phone prompt (`NotificationPairingPrompter`, `PairingActivity`, `PairingAnswerReceiver`).
`DebugAdapterRuntime` opens a `DapServerEndpoint` when the listener enters `running`.

## Transport (P3.2)

Base protocol: a header of `Name: value` lines, each ended by CRLF, then an empty line, then a UTF-8 JSON body.

| Rule | Value |
| --- | --- |
| Line ending | CRLF only; a bare LF is a malformed header |
| Required field | `Content-Length` (field name case-insensitive, value a non-negative decimal, exactly once) |
| Other fields | ignored (for example `Content-Type`) |
| Header line | at most 1 KiB; at most 16 lines |
| Body | at most 16 MiB (16777216 bytes); the limit itself is accepted |

A declared length above the limit is refused from the header alone; the body is not read (at most the 64 KiB read
buffer touches it). Outgoing messages are numbered per connection (`seq` written first) and framed the same way.

Messages from the client:

| Message | Handling |
| --- | --- |
| request with an integer `seq` and a non-empty `command` | served as below |
| request whose `arguments` is not an object (or whose command is missing) but whose `seq` is usable | `invalid_request` answer, the session stays |
| response (to a reverse request) | matched by `request_seq` to a `startDebugging` the adapter sent (P3.8); others are ignored |
| anything else (not JSON, not an object, no `seq`, an event, an unknown type) | not DAP: the connection closes |

## Sessions (P3.2)

One connection is one DAP session. Session states: waiting for `initialize`, ready, ending, closed.

| State | `initialize` | `disconnect` | Other requests |
| --- | --- | --- | --- |
| waiting | answered with the capabilities, or `host_unavailable` and the connection closes | answered, then closes | `not_initialized` |
| ready | `already_initialized` | answered, then closes | served; a request the plugin maps in a later stage gets `not_supported_yet`, one it never maps gets `unsupported_request` |
| ending | `session_ending` | answered, then closes | `session_ending` |

Session limit: at most `min(4, maxSessions announced by the broker)` sessions (T23); a broker that announces nothing
gets 4. A connection beyond the limit is still read: its first request is answered with `too_many_sessions` and the
connection closes. At most 4 such refused connections are kept at a time (each for at most 5 s and 64 KiB); beyond
that a new connection is closed at once.

`initialize` stores the client information (`clientID`, `clientName`, `adapterID`, `locale`, `linesStartAt1`,
`columnsStartAt1`, `pathFormat`, the client `supports*` flags). Control characters are removed, names are trimmed and
kept to 256 characters; the broker gets `clientName` (or `clientID`) cut to 256 UTF-8 bytes.

### Capabilities

`initialize` answers only capabilities that are true; a capability needs the plugin to map the request in the current
stage and the broker to announce the methods (and the feature or evaluate context) it relies on.

| Capability | Needs |
| --- | --- |
| `supportsConfigurationDoneRequest` | the plugin maps `configurationDone` (handled by the adapter) |
| `supportsConditionalBreakpoints`, `supportsHitConditionalBreakpoints`, `supportsLogPoints` | `breakpoints.set` and the feature of the same name |
| `supportsEvaluateForHovers`, `supportsClipboardContext` | `evaluate` and the evaluate context `hover` / `clipboard` |
| `supportsSetVariable` | `variables.set` and feature `setVariable` |
| `supportsRestartRequest` | `target.terminate` and `target.launch` |
| `supportsTerminateRequest` | `target.terminate` |
| `supportTerminateDebuggee` | `disconnect`, launch or attach served, and `target.detach` |
| `supportsDelayedStackTraceLoading` | `stack.frames` |
| `supportsLoadedSourcesRequest` | `sources.list` and feature `loadedSources` |
| `supportsExceptionInfoRequest` | `exception.info` and feature `exceptionInfo` |
| `supportsCompletionsRequest` (trigger character `.`) | `completions` and feature `completions` |
| `supportsBreakpointLocationsRequest` | `breakpoints.locations` and feature `breakpointLocations` |
| `supportsDataBreakpoints` | P10.2d: `breakpoints.dataInfo`, `breakpoints.setData` and feature `data_breakpoints` (the methods alone do not count: without the feature a host answers both `unsupported_method`); no `supportsDataBreakpointBytes` and no `breakpointModes` (writes only, Q34 A) |
| `exceptionBreakpointFilters` | `exceptions.setFilters`; the broker's filters that version 1 knows, in the broker's order, without duplicates |

Exception filters: `uncaught` ("Uncaught Exceptions", default on) and `all` ("All Exceptions", default off); unknown
filters are dropped (pending item Q85 records the defaults).

### Error answers

A failed response carries the error code in DAP `message` and the text in `body.error` (`id`, `format`, `showUser`).
Texts are English ASCII and contain no braces, so the client never treats part of them as a format variable (pending
item Q84). They all start with `3-Probe Debugger:`.

| id | code | showUser | When |
| --- | --- | --- | --- |
| 1000 | `not_initialized` | yes | a request before `initialize` |
| 1001 | `unsupported_request` | no | a request the plugin never maps (for example `goto`) |
| 1002 | `too_many_sessions` | yes | a connection beyond the session limit |
| 1003 | `host_unavailable` | yes | `initialize` while AutoJs6 is not connected |
| 1004 | `invalid_request` | yes | a request with a usable `seq` but bad fields |
| 1005 | `already_initialized` | no | a second `initialize` |
| 1006 | `not_supported_yet` | yes | a request mapped in a later roadmap stage |
| 1007 | `session_ending` | no | a request after `terminated` was sent |
| 1008 | `pairing_refused` | yes | the answer to the first `launch` / `attach` of a LAN client the phone refused or did not confirm within 90 s, or of an address blocked after failures; the connection closes |
| 1009 | `pairing_pending` | yes | a request while the phone has not answered yet |
| 1010 | `token_required` | yes | token mode: a request other than `launch` / `attach` before the token |
| 1011 | `token_rejected` | yes | token mode: `launch` / `attach` with a missing or wrong `token`; the connection closes |
| 1012 | `pairing_required` | yes | a LAN client (token mode off): a request other than `launch` / `attach` before it is let in (decision T144) |

### Closing and timeouts

Before the adapter closes a connection on its own it sends an `output` event (category `important`) that says why,
plus `terminated` when the session was initialized, then flushes and closes. It keeps reading (and discarding) for up
to 2 s so the client sees the explanation instead of a reset.

| Cause | Behavior |
| --- | --- |
| `disconnect` | answered, then closed |
| malformed header, body above 16 MiB, not DAP | `output` (+ `terminated`), closed; other sessions are not affected |
| no `initialize` within 30 s | `output`, closed |
| host lost (`host_died`, `host_shutdown`) | ready sessions get `output` + `terminated` and end; closed when the client disconnects, at the latest after 10 s; a waiting session answers `initialize` with `host_unavailable`; when a broker returns, waiting sessions and new connections use it |
| client stops reading: a write blocked for 30 s, or more than 24 MiB queued | closed without further messages; the socket is shut down before it is closed, and a write still blocked turns the close into a reset (linger 0), because on Android 7 `close()` neither wakes a thread blocked in a socket write nor releases the socket while that write lasts |
| listener stops (user, `closeServer`, configuration change) | `output` + `terminated`, closed; sessions still open after 3 s are closed by force |
| stream ends inside a frame, connection reset | closed |

## Development connection tunnels (P3.6)

AutoJs6 can carry a DAP session inside its own development connection, so an editor that is already connected to the
host debugs without the DAP port (host document "Tunnel frames"). The host forwards the client's messages through
`IDebugAdapterSession.sendTunnelFrame`, the plugin answers through `IDebugAdapterCallback.onTunnelFrame`, and one tunnel
is one DAP session: `DapSession` runs on a `DapLink`, which is either a TCP connection (`DapConnection`) or a tunnel
(`DapTunnelLink`), so the states, capabilities, request mapping, error answers and timeouts above apply unchanged. The
development connection is already trusted, so a tunnel needs no confirmation (decision T94 keeps the port on loopback
until P3.5; tunnels do not depend on it).

| Frame from the host | Handling |
| --- | --- |
| `open` (`tunnelId`, optional `tunnelClientName` and `tunnelPeerAddress`) | starts a session under the same limit as TCP connections (the peer address only opens the relay, see "Pairing and security"); over the limit (or while the listener stops) the tunnel is answered with a `close` frame carrying `too_many_sessions` (or `internal`) and the text of the matching error answer |
| `message` (`tunnelPayload`, `tunnelMore`) | the parts of one DAP message (JSON text without the header); parts of any size are joined until `tunnelMore` is false; a message above 16 MiB ends the tunnel like an oversized frame |
| `close` | ends the session without an answer |
| `message` or `close` for a tunnel that is not open | `message` is answered with `close` (`internal`, "this development connection tunnel is not open"); `close` is ignored |
| `open` with the id of an open tunnel | the old tunnel ends without a frame (the host can no longer address it) and the new one starts |
| any frame while the listener is not running | `open` and `message` are answered with `close` (`internal`, "the DAP listener of 3-Probe Debugger is not running") |

Frames of one host session arrive on the runtime's lifecycle thread in order. `tunnelClientName` stands in for the
client name the broker receives when `initialize` names no client (`clientName`, then `clientID`, win).

Frames to the host (decision T113):

| Rule | Value |
| --- | --- |
| Part size | at most 64 KiB of UTF-8 per `message` frame, never inside a surrogate pair; `tunnelMore = true` on every part but the last |
| Why so small | a Bundle carries the payload as UTF-16, so a part at the protocol ceiling (512 KiB) would not fit into one Binder transaction, and the host's oneway buffer (about 512 KiB) is shared by every pending oneway call |
| Full buffer | a failed transaction to a host that is still alive (Android reports it as `DeadObjectException` too) is retried after 5 ms, doubling up to 200 ms |
| Stall | a part the host does not take for 30 s ends the tunnel (the same sweep as a blocked socket write); more than 24 MiB queued ends it at once (`close` with `internal`) |
| End | exactly one `close` frame, unless the host closed the tunnel or is gone; it carries `errorCode` / `errorMessage` only when the tunnel ended because of an error |
| Host lost (`host_died`, `host_shutdown`) | the session gets `output` + `terminated` as above, then the tunnel ends at once with a `close` frame whose `errorCode` is the reason |
| Host session gone (closed or dead callback) | its tunnels end without a frame (checked by the sweep and when a new host session attaches) |

The host forwards the client's messages the same way, so its parts should also stay far below the protocol ceiling
(see `notes/3-probe/contract-change-requests.md`, request of probe-p3-relay).

## Request mapping (P3.3)

`DapMapping` turns DAP arguments into broker calls and broker answers and events into DAP bodies; `BrokerChannel`
carries the calls over the Binder session of the contract (one broker session per DAP session, opened at
`initialize`). Positions are converted for clients that count lines or columns from 0. A request the broker does not
announce is not served: it gets `unsupported_request`, and the capability that would lead the client to it is not
answered (see Capabilities).

| DAP request | Broker method | Notes |
| --- | --- | --- |
| `launch` | `target.launch` | `program` (a path), `project` (a project directory) or `content` (text, named after `program` or `script.js`); `program` and `project` go through the source paths (see Source paths); `engine` `rhino` / `node` / `auto` (absent means `auto`); a target that answers over CDP (`node`, or a program AutoJs6 runs with Node.js under `auto`) goes through the Node.js Inspector relay (P3.7); an explicit `node` while the broker lacks feature `node_launch` is refused with `engine_unavailable` (2019) before the call; options `stopOnEntry`, `stopAllThreads`, `debugChildScripts`, plus `justMyCode` and `uiThreadPauseTimeoutMs` when the broker announces the feature, and `childSessions` as described in Child sessions (P3.8); `nodeChildTargets: true` when the broker announces `node_child_targets` and the engine is not `rhino` (Q99 B); the target is held until `configurationDone` |
| `attach` | `target.attach` | the same options as `launch` but `stopOnEntry`; `targetId` wins over `targetName`; `waitForTarget` with `waitTimeoutMs` (above 0, capped at 600 s); a `node:` target is refused with `not_attachable` (2020) before the call: a running Node.js script has no Inspector, only `launch` opens one |
| `configurationDone` | `target.configurationDone` | answered by the adapter when the broker has no target yet; releases the held target |
| `setBreakpoints` | `breakpoints.set` | `condition`, `hitCondition`, `logMessage`; the legacy `lines` field still places breakpoints; a source is named by `sourceReference` when it has one, else by its path (mapped, see Source paths) |
| `setExceptionBreakpoints` | `exceptions.setFilters` | only filters the broker announced, in request order; Q31.3 (a): an exception stops at the throw point |
| `breakpointLocations` | `breakpoints.locations` | |
| `threads` | `threads.list` | an empty list before launch or attach and after the target exited |
| `stackTrace` | `stack.frames` | `startFrame` / `levels`; built-in frames keep `presentationHint` |
| `scopes` | `stack.scopes` | |
| `variables` | `variables.list` | pages of at most 100 entries; without `count` at most 1000 entries plus one notice entry `...`; `type` only for clients that set `supportsVariableType`; Q56: a getter shows as `[Getter]` and is never called |
| `evaluate` | `evaluate` | context `watch` / `clipboard` falls back to `repl` when the broker lacks it; `hover` needs the broker's `hover` context, else it is refused with `evaluation_side_effect` (Q58, shown in the hover only); Q57: breakpoints do not stop during an evaluation |
| `setVariable` | `variables.set` | |
| `completions` | `completions` | at most 200 items; types DAP does not know are dropped |
| `continue`, `next`, `stepIn`, `stepOut`, `pause` | `thread.continue`, `thread.next`, `thread.stepIn`, `thread.stepOut`, `thread.pause` | `continue` answers `allThreadsContinued` (the host's "pause all" mode); Q232 A: the response says the thread goes on, so the host's `continued` of a `continue` / `next` / `stepIn` / `stepOut` is not sent (T307), and a `stopped` that arrives before the host's answer waits until the response is out, at most 1 s (T308) |
| `exceptionInfo` | `exception.info` | `breakMode` falls back to `always`; the cause chain stops after 8 levels |
| `source` | `sources.content` | Q59: sources without a path (text launches, built-in modules) are fetched by `sourceReference`; a path is mapped like a breakpoint source |
| `loadedSources` | `sources.list` | P3.4: every source the broker knows, mapped like the sources of frames; offered only when the broker announces `loadedSources` |
| `dataBreakpointInfo` | `breakpoints.dataInfo` | P10.2d: `variablesReference` passes through as in `variables`, `name` is the entry of that container (`frameId` has no effect then); the answer keeps the opaque `dataId` (null when the place cannot be watched) and the host's `description`, keeps the known `accessTypes` of a watchable place (`["write"]`) and sets `canPersist` false. Without a container (the expression form, with or without `frameId`) or with `asAddress` the plugin answers `dataId` null and "Cannot watch <name>: ..." itself, without a broker call (T253) |
| `setDataBreakpoints` | `breakpoints.setData` | P10.2d: the whole list replaces the session's data breakpoints, an empty list removes them; `accessType` passes as it is, blank `condition` / `hitCondition` are dropped, an entry without `dataId` refuses the request; the answer is in request order without `line` / `source`, ids share the numbering of line breakpoints; failure codes (`gone`, `unknown_data_id`, `unsupported_access_type`, `invalid_hit_condition`, `limit`, `not_stopped`) become readable messages, a condition's parser message passes unchanged (T253) |
| `restart` | `target.terminate` + `target.launch`, or `target.detach` + `target.attach` | breakpoints and filters stay with the broker session; no second `initialized`, no `terminated` |
| `terminate` | `target.terminate` | the target exits, then `exited` and `terminated` follow |
| `disconnect` | `target.detach` with `terminateDebuggee` | `terminateDebuggee` defaults to true for `launch` and false for `attach`; the host ends the target when it is true |

Child scripts: see Child sessions (P3.8).

| Broker event | DAP event |
| --- | --- |
| `stopped` | `stopped`: `debugger_statement` becomes reason `pause` with the text "Paused on debugger statement", `condition_error` reason `breakpoint` with the failed condition in `text`, `data_breakpoint` reason `data breakpoint`; `allThreadsStopped` and numeric `hitBreakpointIds` are kept; a stop on the main (UI) thread adds an `important` notice that the app does not respond until the client continues (with the seconds left before it continues by itself) |
| `continued` | `continued` for a continue the client did not ask for: a main-thread pause that timed out (`ui_thread_timeout`) adds an `important` notice, a main-thread stop let go at once because AutoJs6 keeps that thread running (`ui_thread_kept_running`, Q143 B, T170) adds its own notice instead of the timeout one; the Continue of a pause notice reaches the client once, by this event when it comes before the host's answer, otherwise as a `continued` sent at the answer, in both cases before the next stop (T309). The `continued` of the client's own `continue` / `next` / `stepIn` / `stepOut` (reason `request`, matched per thread) is dropped (Q232 A, T307) |
| `threadStarted`, `threadExited` | `thread` (`started` / `exited`) |
| `output` | `output`: console `warn` / `error` go to `stderr`, log points to `console`; a line break is added unless the text has one or is part of a split message (64 KiB per event) |
| `breakpointChanged` | `breakpoint` (`changed`); a data breakpoint that stopped watching (`verified` false, `reason` `failed`, message `gone`) keeps its id and gets the readable message of `setDataBreakpoints` (P10.2d) |
| `sourceLoaded` | `loadedSource` (P3.4): reason `new` / `changed` / `removed`, the source mapped; sent only to clients that were offered `supportsLoadedSourcesRequest` |
| `targetExited` | its error to `stderr`, then `exited` (`exitCode`, else 1 after an error, else 0) and `terminated`; a child target that joined the session ends without them, its threads get `thread` (`exited`) since AutoJs6 announces no `threadExited` when a target ends (P3.8) |
| `childTargetStarted` | P3.8: a reverse request `startDebugging` (see Child sessions); ignored unless the session asked for child sessions |

Broker errors keep their code in DAP `message`. The text is AutoJs6's text without control characters other than line
breaks and tabs (or "AutoJs6 answered <code>" when it is empty); `not_stopped` and `detached` get the adapter's own
text, and `evaluation_side_effect` always becomes the hover refusal (not shown to the user). The command decides
`showUser`: failures of `launch`, `attach`, `restart`, `terminate` and `setVariable` are shown, the others (for
example a `stackTrace` while the thread runs) are not. When AutoJs6 goes away during a call, the request gets
`host_unavailable` (1003); a call that ends with the session gets `session_ending` (1007).

| id | code | id | code |
| --- | --- | --- | --- |
| 2000 | any code version 1 does not list | 2012 | `evaluation_timeout` |
| 2001 | `already_controlled` | 2013 | `evaluation_side_effect` |
| 2002 | `no_such_target` | 2014 | `too_many_sessions` |
| 2003 | `no_such_thread` | 2015 | `too_many_calls` |
| 2004 | `not_stopped` | 2016 | `payload_too_large` |
| 2005 | `detached` | 2017 | `wait_timeout` |
| 2006 | `no_such_frame` | 2018 | `launch_failed` |
| 2007 | `no_such_reference` | 2019 | `engine_unavailable` |
| 2008 | `no_such_source` | 2020 | `not_attachable` |
| 2009 | `unsupported_method` | 2021 | `broker_destroyed` |
| 2010 | `invalid_arguments` | 2022 | `internal` |
| 2011 | `evaluation_failed` | | |

`willBeCaught` (Q45 (a)) is decided by AutoJs6 when it reports the exception; the plugin passes the filter through.

### Scripted host broker

`ScriptedHostBroker` (debug source set) is a stand-in for the host broker that speaks contract version 1 over the
real Binder interfaces and runs tiny scripted programs instead of Rhino, so the tests can drive every request and event
of D10 without AutoJs6. `E2eControlReceiver` opens the listener with it when the broadcast carries
`--es broker scripted`.

| Program | Behavior |
| --- | --- |
| `demo.js` (any other name) | ten lines: locals `count`, `items` (250 entries), `obj` (a field and a getter `lazy`), a call to `work(n)` on line 9, console output `start` / `done <count>`; 1500 globals; a built-in frame `require` whose source (`init.js`) has only a reference |
| `loop.js` | an endless loop that counts `ticks` until it is paused or ended |
| `ui-loop.js` | the same on the main (UI) thread; it continues by itself after `uiThreadPauseTimeoutMs` |
| `throws.js` | throws a `TypeError` on line 3 (a Rhino `EcmaError` caused by a `NullPointerException`); the exit code is 1 |
| `background-loop.js` | already running when the listener opens; for `attach` |
| text launch (`content`) | runs the text with the `demo.js` model; its source has only a reference |

With feature `loadedSources` (announced by default) it posts `sourceLoaded` (`new`) when a target starts and lists the
sources of its targets in `sources.list`.

Child scripts (P3.8): `spawnChild(parentTargetId, name)` lets a running target start a child the way
`engines.execScriptFile` does in AutoJs6 (the program follows the name, so `child-loop.js` loops). With feature
`child_sessions` (announced by default) and a parent session that asked for `childSessions`, the child is held
(`holdReason` `child`, `parentTargetId`), announced with `targetStarted` (no session) and `childTargetStarted` (the
parent's session), and joins the parent's session after `childHoldTimeoutMs` (30 s, tests shorten it) unless another
session attaches to it and sends `target.configurationDone`. Otherwise, with `debugChildScripts` (default), it joins
the parent's session at once: its thread is named `<script> / script thread`, and the session's pending breakpoints on
its source are placed and announced with `breakpointChanged`, as AutoJs6 does. A Node.js target adopts the children
`spawnChild` starts from it only when its launch asked for `nodeChildTargets` (feature `node_child_targets`, Q99 B);
otherwise they are top-level targets.

With feature `source_names` (announced by default, Q104 B) every source carries `sourceName` (the path of a file, the
launch name of a text) and `source` arguments may name a source by it.

The model evaluates a small expression set (names, members, `+` / `-` / `*`, calls to `work`, an endless loop that
times out), refuses operators and getters in hover, and runs log point templates such as `count is {count}`.

## Node.js Inspector relay (P3.7)

Node.js scripts are debugged over the Chrome DevTools Protocol (CDP), not DAP: AutoJs6 starts the script with the
Inspector of the Node.js runtime plugin on a device-local address, and the plugin relays a CDP debugger (Chrome DevTools,
the VS Code `pwa-node` debugger) to it through the relay port (default 8348, next to the DAP port; decision T115). The
relay listens on the device's loopback address only, like the DAP port, until P3.5 (pairing) adds the LAN listener;
from a computer the client runs `adb forward tcp:8348 tcp:8348`. It is opened with the endpoint when the broker
announces feature `node_launch`; the status reports its port (`relayPort`, 0 when it does not listen).

| Step | Behavior |
| --- | --- |
| `launch` with `engine: node` (or a Node.js program under `auto`) | `target.launch`; the answer carries `protocol: cdp` and a `node` object (`inspectorHost`, `inspectorPort`, optional `executionId`, `inspectorEntryUrl`, `inspectorRemoteRoot`, `inspectorWaitForFrontendTimeoutMs`, `inspectorWaitTimeoutAction`) |
| `launch` with `waitForFrontendTimeoutMs` (Q235, from 1.1.0) | sent to AutoJs6 as `inspectorWaitForFrontendTimeoutMs` (not for `engine: rhino`): how long the script waits for a CDP debugger. Absent or 0 leaves it to AutoJs6 (30 s, Q53); AutoJs6 caps it at 10 minutes; a negative value or one that is no integer answers `invalid_request`. AutoJs6 builds from before Q236 ignore it, and 3-Probe Debugger 1.0.x does not know it: the wait in the event is the one that applies. The JetBrains plugin sends 120 s when the IDE has no JavaScript debugger and the person attaches Chrome DevTools by hand |
| unusable answer (no target id, a non-loopback `inspectorHost`, a port outside 1 - 65535, a protocol other than `cdp`) | `launch_failed` (2018) with the reason; the adapter calls `target.terminate` so the script does not wait in vain |
| relay not listening | `launch_failed` with "the Node.js Inspector relay is not listening, ..." and `target.terminate` |
| success | the `launch` response, then the event `autojs6.nodeInspector` (below), then an `important` output with the address, the waiting time and the `adb forward` line, then `initialized` |
| `configurationDone` | as for Rhino; the script keeps waiting for a CDP debugger, as long as AutoJs6 says (`inspectorWaitForFrontendTimeoutMs`: what the launch asked for, 30 s by default) |
| a CDP debugger attaches | each WebSocket attach through the relay sends a `console` output "a CDP debugger attached to the Node.js script through the relay" |
| no debugger within the waiting time | AutoJs6 ends the target (`targetExited` with its error): the error goes to `stderr`, then `exited` (1) and `terminated` |
| script ends, `restart`, `disconnect`, `terminate`, listener stops, host lost | the route closes: the relay closes the debugger's connections and answers new ones with 503 |

The event `autojs6.nodeInspector` (body):

| Field | Meaning |
| --- | --- |
| `protocol` | `cdp` |
| `host`, `port` | where the client attaches: `127.0.0.1` and the relay port (forward it with adb) |
| `targetId` | the broker's target id (`node:<n>`) |
| `name`, `executionId` | the script name and the execution id of the Node.js runtime plugin, when AutoJs6 gives them |
| `entryUrl`, `remoteRoot` | the entry module URL and the device directory of the execution, for the client's source mapping |
| `waitForFrontendTimeoutMs`, `waitTimeoutAction` | how long the script waits for a debugger and what happens then (`fail`) |

Relay rules:

| Rule | Value |
| --- | --- |
| HTTP (`/json/list`, `/json/version`, ...) | passed through unchanged to the oldest waiting script (else the oldest live one), so the Inspector builds its `webSocketDebuggerUrl` from the client's own `Host` header and the URLs point at the relay; every later request of the connection goes to the same script |
| kept connections (Q238, T319 - T321, from 1.1.0) | both directions of the plain HTTP are followed message by message (`RelayPassThrough`), so a WebSocket upgrade that comes later on the connection is found (clients with a connection pool, such as Java `HttpClient` or OkHttp, send it on the connection that read `/json/list`; 1.0.x passed it through as plain HTTP). It is not forwarded on the Inspector connection of the plain HTTP: the relay waits until the client has the answer to every request before it (at most 10 s, then the connection closes; requests may arrive together in one read), lets that connection and its route go, checks the admission again (403 as for a new connection) and then does what it does for an upgrade on a connection of its own (the WebSocket row, the attach output, the frames, the end of the script). Request bodies (`Content-Length`, chunked) are skipped over, empty lines before a request are allowed. After a request whose end cannot be told (`Upgrade` to anything but `websocket`, `CONNECT`, contradicting lengths, another transfer coding) the rest of the connection is copied unread, as the whole connection was before |
| WebSocket | the upgrade goes to the route whose path it names; a new path tries the waiting routes (else all live routes) in order, and the first `101` wins; the last refusal is passed on as it is |
| no route | HTTP 503, "no Node.js script is waiting for a debugger; launch one with engine node through the DAP port first" |
| Inspector gone | HTTP 502, "the Node.js Inspector of <name> does not answer; the script may have ended" |
| frames (Q68 = A) | after the upgrade each WebSocket frame up to 4 MiB is read whole and written in one write, with `TCP_NODELAY` on both sockets; larger frames stream through (Node.js 26 misreads a frame whose header and payload arrive in separate segments) |
| end of script (Q69 = A) | the relay watches the Inspector's `Runtime.executionContextCreated` / `Destroyed` messages (frames up to 64 KiB) and closes the debugger's WebSocket with close code 1000 once the default context (`auxData.isDefault`) is destroyed; with no default context seen, any destroyed context counts. This keeps a client from waiting for a socket the Node.js runtime holds open after the script ends |
| limits | request head 16 KiB, read within 10 s (every request of a connection; between two requests the client may take any time); connecting to the Inspector 5 s; at most 16 relay connections at a time (more are closed at once) |
| port taken | the endpoint opens without a relay (`relayPort` 0) and sends AutoJs6 the adapter warning "the Node.js Inspector relay cannot listen on port <port> (<reason>); ..."; Rhino debugging still works, a Node.js launch gets `launch_failed` |

## Source paths (P3.4)

`DapSourcePaths` maps source names between the client and AutoJs6 (decision T114). It comes from three `launch` /
`attach` properties of appendix D:

| Property | Meaning |
| --- | --- |
| `localRoot`, `remoteRoot` | a client directory and the device directory it stands for; only together (one alone is ignored) |
| `pathMappings` | `[{localPath, remoteName}]`: a client file and its source name in AutoJs6, either a device path or the name of a pathless source (for example a text source); an entry without both fields refuses the request |

A `content` launch whose `program` is an absolute client path (POSIX, UNC or a drive path) adds the entry `program`
<-> the name of its text source, placed before the explicit entries; a later entry for the same client path wins.

- Client to AutoJs6 (`setBreakpoints`, `breakpointLocations`, `source`, and the `program` / `project` of a file
  launch): an exact entry, else a path below `localRoot` becomes the same relative path below `remoteRoot`, else the
  path goes unchanged. A result that is not a device path (a text source) goes as the source `sourceName` when AutoJs6
  announces `source_names` (Q104 B), else as the source `name`, never as `path`; a file launch sends only results that
  are device paths.
- AutoJs6 to client (frames, breakpoints, `output`, `loadedSource`, `loadedSources`): a source with a path maps back
  through an exact entry, else through `remoteRoot` -> `localRoot`, written with the separator of `localRoot`. A
  pathless source of origin `remote` maps back through the entry whose source name is its full `sourceName` (Q104 B);
  with an AutoJs6 that does not announce `source_names` it maps through the entry whose source name has its display
  name. A mapped
  source carries the client path and no `sourceReference`, so the client opens its own file; anything else keeps the
  path or reference AutoJs6 gave.
- Comparison: client paths treat `/` and `\` alike, collapse repeated separators (a UNC prefix stays) and ignore case
  on drive paths; device paths follow the host's aliases (`/sdcard`, `/mnt/sdcard` and `/storage/self/primary` stand
  for the primary storage of the user, `/data/user/0` for `/data/data`) and are case-sensitive.
- Q104 B (applied): an AutoJs6 with feature `source_names` gives every source its full name (`sourceName`: the device
  path of a file, the name of a text launch, `$remote/<relative path>` of a script sent by the development connection)
  and takes it in `source` arguments, so two entries whose names share a display name map to their own client files.
  With an older AutoJs6 (no feature) the plugin keeps the display-name match of Q104 A: two entries with the same
  display name and different client files leave that name unmapped, and the client reads the text by
  `sourceReference`.

Built-in modules, eval code and cached copies are never mapped. Frames in internal sources keep the broker's
`presentationHint` (`subtle`), their sources are `deemphasize`, and with `justMyCode` AutoJs6 leaves them out. The
plugin announces `typescript_source_maps`: AutoJs6 maps the positions of TypeScript sources it compiled, and the
plugin maps their paths like any other source.

## Pairing and security (P3.5)

Roadmap D12, T24 and T73. The bind scope and the token mode come from the saved settings or the host's `openServer` /
`updateConfig` (`serverConfigBindScope`, `serverConfigTokenMode`); a change restarts the listener (`config_changed`).

| Scope | DAP port and relay port bind | `statusEndpoints` |
| --- | --- | --- |
| `loopback` (default) | 127.0.0.1 (reached through `adb forward`) | `127.0.0.1:<port>` |
| `lan` | 0.0.0.0 (every IPv4 interface, 127.0.0.1 included) | `127.0.0.1:<port>`, then the IPv4 address of every interface that is up and not a loopback (as at the start; a later Wi-Fi change is not followed) |

How a connection is let in (`DapAdmission`, decided when it arrives):

| Connection | Token mode off | Token mode on |
| --- | --- | --- |
| development connection tunnel | trusted (the development connection authenticated it) | trusted |
| 127.0.0.1 (including `adb forward`) | trusted | needs the token |
| any other address | paired: goes on; unknown: the phone confirms | needs the token |

A LAN client (token mode off) is let in at its first `launch` / `attach`, not at `initialize` (decision T144, Q122 B):
a standard DAP client cannot add arguments to `initialize`, while front ends fill the `launch` / `attach` arguments
themselves. `initialize` is answered with the capabilities as for any client; until `launch` / `attach` lets the client
in, every other request gets `pairing_required`, and a client that is not let in within 30 s of connecting (the
handshake time) is closed. The first `launch` / `attach` decides:

1. `pairingKey` (appendix D) is the key of a paired record: the request goes on, from any address; the record's last
   address and time change, the address's failures are cleared.
2. `pairingKey` is given but unknown or malformed: the address gets one failure, the client gets the event
   `autojs6.pairingKey` `{"action": "forget"}` and an `important` line, then (unless the address is now blocked, which
   answers `pairing_refused`) it goes on as a client without a key.
3. The child session of an allowed client (roadmap P3.8, Q123): the same address and client identity (DAP `clientID`,
   else the client name) as a session that waits for a child session (30 s after its last `childTargetStarted`) goes on
   without a prompt and belongs to the parent's record.
4. Otherwise the phone confirms; the `launch` / `attach` is held.

Phone confirmation:

- The held `launch` / `attach` is not answered; the session waits in a pairing state where every request but
  `disconnect` gets `pairing_pending`. The client gets one `important` output line asking to confirm on the phone, the
  host gets `pairing_requested` (text: client name and address).
- The phone shows a heads-up notification (channel `dap_pairing`, high importance) with three buttons, Allow and
  remember, Only this time, Deny; a tap on the notification opens the confirmation screen (not exported, touches through
  overlays are filtered, a countdown). On Android 9 and older the screen opens at once. Both run in `:debug_adapter`
  and answer the runtime directly. Q160 A (T173): on Android 10+ the notification also carries a full-screen intent to
  the same screen, and on Android 8.1+ the screen turns the display on and shows over the lock screen, so a sleeping
  phone shows the question at once. While the phone is locked, Deny answers at once, but both Allow answers first ask the
  system to unlock (`requestDismissKeyguard`) and answer only after the unlock succeeded, so a computer is never allowed
  without the owner (found in the recheck on XQ-AT72: without `showWhenLocked` the screen started behind the lock screen
  and the display stayed off). Android 14+ lets the user
  turn full-screen notifications off (`NotificationManager.canUseFullScreenIntent()`); the notification is then an
  ordinary heads-up one, and the settings screen has a "Full-screen requests" row that opens the system page.
- Q160 A (T174): the request the phone is asked is also in the runtime snapshot (`RuntimeSnapshot.pairing`, from
  `DapEndpoint.pendingPairing()`; asking, answering and a client leaving all publish a new snapshot). The home page shows
  it first, with the editor, the address, the warning, the countdown and the same three answers, sent through the UI
  bridge (`MSG_ANSWER_PAIRING`: `arg1` request id, `arg2` answer ordinal). So a phone without the notification
  permission, with the `dap_pairing` channel turned off, or whose system does not pop the notification up (MIUI by
  default) still answers before the 90 s run out; the answer takes the notification and the screen away as well.
- Q160 A (T175): switching the listening scope from loopback to the LAN on the settings screen checks the notifications
  (`ListenerSettingsRules.lanPairingIssue`): with notifications off a dialog says the question will not pop up and offers
  "Allow" (the permission request, else the app's notification settings); with the `dap_pairing` channel off it names the
  category and offers "Open notification settings" (that channel's page). The switch creates the channel first, so its
  page exists. Other changes check nothing.
- Allow and remember: a new 256-bit pairing key is made; the record {id, SHA-256 of the key, last address, DAP
  `clientID` (else the client name), client name, first and last seen} is stored (the key itself is kept nowhere on the
  phone), `client_paired` is sent, `statusPairedClientCount` changes. Before the held request is served the client gets
  the event `autojs6.pairingKey` (below); a client whose `launch` / `attach` does not say `savesPairingKey: true` also
  gets the key once as an `important` line to copy into its configuration (Q131). Only this time: the held request is
  served, nothing is stored, no key. Deny, or no answer within 90 s: `pairing_refused`, the connection closes and the
  address gets one failure.
- One request at a time: a second unknown LAN client while one waits is refused at once (not counted as a failure).
  A client that sends `disconnect` while it waits takes the phone's question away before it gets the answer (no
  failure), so a connection that follows at once, such as a restart from the editor, is asked instead of refused
  (found by E4 on XQ-AT72, 2026-11-16).
- A front end that saves the key (the VSCode extension, the JetBrains plugin) sends it as `pairingKey` in every later
  `launch` / `attach` to that phone and declares `savesPairingKey: true`; a generic DAP client (nvim-dap, a generic
  LSP4IJ configuration) puts the printed key into its configuration by hand. Without a key it asks the phone each time.
- Revoking a record (`DebugAdapterRuntime.revokePairedClient`, the management screen of P4.2) removes it and ends every
  session the record let in (by its key, by allow and remember, or as their child sessions): each gets
  `autojs6.pairingKey` `{"action": "forget"}`, an `important` line and `terminated`; `client_revoked` is sent. The old
  key then counts as unknown, and the client is asked again and gets a new key.
- Keys do not rotate by themselves (a new key on every use would break parallel and child sessions); revoking and
  pairing again gives a new key. A computer that lost its key and is paired again gets a second record; the management
  screen shows the last address and time of each, so the stale one can be revoked. At most 32 records are kept, the
  oldest goes first. Records stored before decision T144 have no key digest and are dropped.

The event `autojs6.pairingKey` (body):

| Key | When | Meaning |
| --- | --- | --- |
| `action` | always | `store`: keep `key` for this phone; `forget`: drop the key kept for this phone |
| `key` | `store` | 64 lowercase hex digits; goes with `pairingKey` of later `launch` / `attach` requests |
| `argument` | `store` | `pairingKey`, the argument name |
| `deviceName` | `store` | `Build.BRAND + " " + Build.MODEL`, the same text as `device_name` in the AutoJs6 development connection's hello |

The DAP connection is plain TCP: on the LAN the pairing key, like the token, can be read by anyone who captures the
traffic. Use `adb forward` (loopback) or the development connection tunnel on networks you do not trust.

Token mode ("token only", for unattended test machines; no phone prompt): `initialize` is answered as usual; until
`launch` or `attach` carries the right `token` (appendix D) every other request gets `token_required`. A missing or
wrong token gets `token_rejected`, the connection closes and the address gets one failure. The token is 256 random bits
written as 64 lowercase hex digits, created on first use, compared with `MessageDigest.isEqual`, and stored in
`pairing-token.json` (`AtomicFile`, app-private); rotating it leaves sessions already let in running. It never reaches a
log, a status or an event. Showing and rotating it in the plugin's screens is P4.2.

Failure rate limit (per address, `FailureLimiter`): 3 failures in a row block the address for 30 s; after a block every
failure blocks it again for twice as long, at most 15 min; a success clears it. A blocked address's DAP connections are
closed before anything is read, its relay connections get 403. The host gets one `warning` event when a block starts.

Relay (P3.7): a peer is let in when the token mode is off and it is 127.0.0.1, or when its address has an open DAP
session that was let in by a pairing key, confirmed, or showed the token; anyone else gets `HTTP/1.1 403 Forbidden` and
nothing of the Inspector. An upgrade on a kept connection is checked again (Q238, T320): the connection outlives the
session that let it in when its plain HTTP went to the script of another session. The relay speaks CDP, not DAP, so it
takes no key itself: after an address change the DAP session let in by the key opens the relay to the new address. The
token mode and the pairing keys are separate: with the token mode on only the token counts (keys are neither checked nor
handed out), with it off loopback is trusted and a LAN client needs a key or the phone. Q137 A (T169): while the token mode is off, the relay also lets in the computer of
an open development connection tunnel session at the address AutoJs6 saw for that connection (`tunnelPeerAddress` of
the tunnel's `open` frame, host 6641 from `7d6953a58`), so a tunnel session debugs a Node.js script without adb and
without pairing (AutoJs6 already authenticated the connection). A loopback address there means `adb forward` and adds
nothing; anything but an IP literal is ignored (never resolved); the address goes with the session; in the token mode
it counts for nothing. An older AutoJs6 sends no address and the tunnel computer needs adb or pairing as before.

Logs: session ids, states and reasons only; never the token, a pairing key or its digest, a pairing file's content,
evaluated expressions, variable values or script source (T24). Addresses appear in the host events and on the phone, not in the plugin's log lines.

## Child sessions (P3.8)

Roadmap D19 and T22. Child scripts (`engines.execScript` / `execScriptFile`) are debugged with their parent unless the
launch configuration sets `debugChildScripts: false`. How they appear depends on the configuration, the client and
AutoJs6:

| Condition | Child scripts |
| --- | --- |
| default (no `childSessions`) | join the parent session: their threads come with `thread` events and are listed by `threads` with AutoJs6's names `<script> / <thread>`; breakpoints set in the parent session apply to them; when a child ends, its threads get `thread` (`exited`) events and the parent session goes on (no `exited`, no `terminated`) |
| `childSessions: true`, the client's `initialize` set `supportsStartDebuggingRequest`, and AutoJs6 announces `child_sessions` | each child gets a session of its own (below) |
| `childSessions: true` without one of the two | join the parent session as above; after the `launch` / `attach` response the client gets one `important` line saying why (the client lacks `startDebugging`, or AutoJs6 lacks child sessions) |

A session of its own: the plugin sends `childSessions: true` with `target.launch` / `target.attach`, so AutoJs6 holds
each child before its first line and sends `childTargetStarted` to the parent's broker session. The adapter then sends
the client the reverse request

```json
{"command": "startDebugging", "arguments": {"request": "attach", "configuration": {"name": "<script>", "targetId": "<id>", "...": "the parent's keys"}}}
```

The configuration repeats the keys of the parent's `launch` / `attach` that tell the front end how to reach the device
and how to map sources: `device`, `host`, `port`, `transport`, `token`, `localRoot`, `remoteRoot`, `pathMappings`,
`stopAllThreads`, `debugChildScripts`, `childSessions` (so grandchildren get sessions too), `justMyCode`,
`uiThreadPauseTimeoutMs`. The client opens a new connection (the DAP port or a tunnel) and attaches by `targetId`; its
`configurationDone` releases the child. When the client refuses or fails the request, the parent gets one `important`
line with the client's reason; without a child session AutoJs6 joins the child to the parent session after
`CHILD_HOLD_TIMEOUT_MS` (30 s). `startDebugging` requests are remembered by `seq` (at most 64 unanswered); answers to
anything else are ignored.

Pairing (P3.5, decision T144): a child session of a token-mode parent shows the parent's token from the repeated
configuration, a child session of a parent let in by a pairing key shows the parent's `pairingKey` (with
`savesPairingKey`). A LAN connection whose computer was allowed only once is not asked again while a session of the
same address and the same client identity (DAP `clientID`, else the client name) waits for a child session, that is
within 30 s after its last `childTargetStarted` (Q123); it belongs to the parent's paired record, if any. Any other
client on that computer is still asked.

Node.js parents (Q99 B): when AutoJs6 announces `node_child_targets`, a `launch` that may run with Node.js (engine
`node` or `auto`) carries `nodeChildTargets: true`, so the Rhino scripts the Node.js script starts with `engines`
are children of `node:<n>` and follow the rules above in the launching session (joined threads next to the CDP
debugging of the Node.js script, or child sessions). An older AutoJs6 is not asked, and those scripts stay top-level
targets that can be attached.

## Screens and the runtime bridge (P4)

Roadmap P4, decisions T145 - T151. The screens (`ui.home.HomeActivity`, one activity with navigation-compose: status
page, paired computers, settings, release history) run in the default process; the DAP runtime runs in
`:debug_adapter`, so a crash of a screen never ends a debug session.

`service.UiBridgeService` (not exported, process `:debug_adapter`) is the only way between them, a `Messenger`:

| Message | Direction | Content |
| --- | --- | --- |
| `MSG_SUBSCRIBE` / `MSG_UNSUBSCRIBE` | screen -> runtime | `replyTo` receives `MSG_SNAPSHOT` at once and on every change |
| `MSG_SNAPSHOT` | runtime -> screen | `snapshot`: `server.RuntimeSnapshot` as JSON |
| `MSG_APPLY_SETTINGS` / `MSG_APPLIED` | both | the screen saved `ServerSettingsStore`; `arg1` is a request id echoed in the answer, the runtime calls `reloadSettings` and answers `arg2` = 1 when it restarted a running listener |
| `MSG_REVOKE` | screen -> runtime | `record`: the paired record id; its sessions end (`forget`, then `terminated`) |
| `MSG_ROTATE_TOKEN` / `MSG_ROTATED` | both | a new pairing token (`arg1` request id, echoed); the screen reads it from the `PairingStore` file |
| `MSG_CONTINUE` | screen -> runtime | `arg1` session id, `arg2` thread id: continue one paused thread |

`RuntimeSnapshot` carries the state, ports, bind scope, token mode, endpoints, whether AutoJs6 is reachable, the last
error, the sessions (transport, address, client name, phase, script name, engine and every paused thread: reason,
source name, line, UI thread, the time it continues by itself) and the paired records (id, name, last address, first and
last dates). It never carries the token or a pairing key. A session records a stop from the host's `stopped` event and
asks for its top frame once (`stack.frames` with `levels` 1) to fill the source name and line; `continued`, the end of
the thread or target and the end of the session remove it. A `continued` that belongs to a continue or step made before a
later stop of the thread (it arrived late) leaves that later stop in place (T307).

`reloadSettings` applies the saved values under the host's own (`openServer` / `updateConfig` values still win); a
changed port, scope or token mode restarts a running listener, a failed one tries again, and without an open host
session it only answers. The settings screen shows "Saved, the listener restarted with the new settings" or "Saved".

Pause notices (`ui.notify.PauseNotifications`, in `:debug_adapter`, following the snapshot): channel `dap_paused`, one
notice per paused thread (newest first, at most four; older stops are left out) with the tag `pause-s<session>-t<thread>`, the title "Script paused at <file>:<line>" and a
Continue action (`PauseActionReceiver` -> `continueThread`). A paused UI thread shows a count-down chronometer to its
automatic continue and times out with it. A notice is replaced only when its content changes and is cancelled with the
pause. Without the notification permission nothing is shown (one log line) and the status page offers "Allow".

AutoJs6's "Settings" button sends `OPEN_SETTINGS` to the exported trampoline `ui.settings.OpenSettingsActivity`
(permission `org.autojs.permission.PLUGIN`, translucent, finishes at once), which opens the settings destination of
`HomeActivity`; `debugAdapterSettingsVersion` is 1. The update check reads the official plugin index (raw.githubusercontent.com,
then two jsDelivr mirrors) every 12 hours at most; on Android 7.0 the bundled ISRG Root X1 (`res/raw/isrg_root_x1.der`,
locked in `locks/trust-anchors.lock`) is added to the system trust store.

## Tests and evidence

| Level | Where | What |
| --- | --- | --- |
| JVM | `app/src/test/.../dap/` | framing (`DapFramingTest`), message decoding and error layout (`DapMessagesTest`), capability trimming (`DapCapabilitiesTest`), request and event mapping (`DapMappingTest`: launch and attach arguments, positions, filters, evaluate contexts, variables, completions, exception info, stop reasons, output splitting, error ids, source paths of frames, breakpoints, output and loaded sources, the `childSessions` rules and `startDebugging` arguments of P3.8), source path rules (`DapSourcePathsTest`: roots both ways, drive case and separators, UNC, aliases, entries, shared display names) |
| JVM | `app/src/test/.../dap/DapTunnelPartsTest` | tunnel part sizes, surrogate pairs, UTF-8 length |
| JVM | `app/src/test/.../dap/NodeInspectorRelayPartsTest` | the host's launch answer (required fields, loopback hosts, ports), HTTP heads, WebSocket frames (masked, extended length, above the buffering limit), the CDP context watch of Q69 = A |
| JVM | `app/src/test/.../dap/RelayPassThroughTest` | Q238: where a body ends (lengths, chunks, no body, no known end), bodies forwarded byte for byte, the upgrade found however its head arrives, requests that arrive together with bodies that look like an upgrade, the upgrade waiting for the whole answer before it, every kind of answer (HEAD, 304, 204, 100 and then 204, chunked), the blind rest after a request without a known end, the end of either side, the time limit only inside a head. The streams are in memory: ESET on the development computers holds back the body of an HTTP answer on a loopback socket until it is complete (2026-11-30, reproduced with plain Java sockets), so half an answer never arrives there |
| Instrumented | `app/src/androidTest/.../dap/DapServerEndpointTest` | real sockets with a local broker and shrunk limits: states, framing errors, the limit itself, session limits, handshake timeout, a client that stops reading, host loss and return, endpoint close, no reach through non-loopback addresses; tunnels (`TestTunnel` as the host side): the same session, parts both ways, an oversized message, the shared limit, host close, unknown and reused ids, a busy and a stalled host, a gone host session, host loss, endpoint close |
| Instrumented | `app/src/androidTest/.../dap/DapRequestMappingTest` | real sockets and the scripted host broker over Binder: every D10 capability, the main-thread notice, restart, attach, Node.js attach refusal, broker error ids, host events (including a `debugger` statement), large payloads, loaded sources and a text launch mapped back to its client file, a file launch through `localRoot` / `remoteRoot`; one launch, breakpoint, threads, stack, continue, exit round trip over a tunnel |
| Instrumented | `app/src/androidTest/.../dap/NodeInspectorRelayTest` | real sockets, the scripted host broker and `FakeNodeInspector` (debug source set, a minimal Inspector: `/json/list`, WebSocket upgrade, a pause on the first line, context events; HTTP answers as Node.js 2.2.0 gives them on a device: `HTTP/1.0 200` with a `Content-Length` and the connection left open even after `Connection: close`, 400 and the end for anything but a GET of a known path): event order and fields, HTTP and WebSocket through the relay (a frame written in two pieces arrives in one write), the attach notice, the close after the default context ends and 503 afterwards, the wait timeout, the refusal without `node_launch`, disconnect ending script and debugger, restart announcing the new Inspector, a taken relay port (warning, `launch_failed`, the Node.js target stopped, Rhino still served); Q238: an upgrade on a kept connection is a front end like any other (its head in three pieces), requests read together with it are answered first and in order, plain HTTP is byte for byte what the Inspector answers itself (bodies, empty lines, 400, an unknown WebSocket path, h2c), the upgrade reaches the script it names although another one answered the plain HTTP |
| JVM | `app/src/test/.../server/PairingPartsTest` | tokens (length, hex, exact comparison), pairing key digests (SHA-256 hex), the failure limiter (3 failures, doubling up to 15 min, reset), peer address aliases, the admission of loopback and LAN peers with the token mode off and on |
| Instrumented | `app/src/androidTest/.../dap/DapPairingTest` | real sockets, the scripted host broker and a scripted phone prompt; a LAN client is the device connecting to its own non-loopback IPv4 address, "another address" a loopback connection seen as 198.51.100.7 (`PairingSupport.peerAddress`): an unpaired LAN client refused on the DAP port (`pairing_required` before launch, `pairing_pending` while the launch waits, then `pairing_refused`) and on the relay (403); allow and remember hands out a key (event only for `savesPairingKey: true`, only the digest stored) that lets the computer in without asking from its address and from another one (the relay follows), an unknown key asks and gets `forget`, revoking ends the key's sessions (`forget`, the revoked line) and the old key asks again; a client without `savesPairingKey` gets the key as a line to copy; wrong keys block the address (no prompt, closed at once, relay 403); only this time (no key) and the 90 s deadline (shrunk to 1 s); the key in a child session's `startDebugging` configuration; the token mode (`token_required`, the right token, `token_rejected` closing the connection, the block after 3 failures with one warning, 403 on the relay); Q137 A (T169): a tunnel session opened with the host's peer address lets that address in at the relay until the tunnel closes (not without the address, not for a loopback one, not in the token mode); Q238: an upgrade on a kept connection gets 403 once no session vouches for the address any more, and 101 while one does |
| Instrumented | `app/src/androidTest/.../dap/DapChildSessionTest` | P3.8 with the scripted host broker: children join the parent session by default (a pending breakpoint placed when the child joins, a stop on the child thread named `<script> / script thread`, its end leaves the parent running, no `startDebugging`), a client with `supportsStartDebuggingRequest` gets `startDebugging` (attach by `targetId`, the parent's keys repeated, launch-only keys left out) and the child session attaches, stops and ends on its own, an AutoJs6 without `child_sessions` falls back with a notice, a refused `startDebugging` shows the client's reason and the child joins after the hold (shrunk to 1 s); `DapPairingTest` adds the child session of a computer allowed only once (not asked again, another client still asked) |
| Instrumented | `app/src/androidTest/.../server/DebugAdapterRuntimeTest` | a tunnel through the host session (`sendTunnelFrame` / `onTunnelFrame`): open, `initialize` answered in a frame, host close, a stray message, no listener |
| End to end | `tools/e2e/check_p32_transport.py --serial <serial>` | the debug APK on a device, the real listener opened through `E2eControlReceiver` (debug builds only, needs `android.permission.DUMP`, which `adb shell` holds), reached through `adb forward` |
| End to end | `tools/e2e/check_p33_requests.py --serial <serial>` | the same with the scripted host broker: one check per D10 capability over a real DAP session; `--host real` runs the checks against AutoJs6 on a device (`check_p33_real_host.py`) |
| End to end | `tools/e2e/check_p38_child_sessions.py --serial <serial> [--slow]` | AutoJs6 on a device, a parent script that runs a child with `engines.execScriptFile`: the child joins a client without `startDebugging` (fallback notice, the stop on the child's `debugger` line on a thread named `<script> / <thread>`, the child's thread ends with it), a client with `startDebugging` gets a child session that attaches by `targetId`, stops and ends on its own; with `--slow` a refused `startDebugging` joins the child after the 30 s hold |
| End to end | `tools/e2e/check_p37_node_relay.py --serial <serial>` | AutoJs6 and Node.js runtime plugin 2.2.0 or later on a device: a Node.js launch, `/json/list` and a CDP pause on the first line read through the relay, the close after the script ends, disconnect ending the script, the wait a launch asks for, an upgrade on the connection that read `/json/version` and `/json/list` (Q238) |
| JVM | `app/src/test/.../ui/`, `server/RuntimeSnapshotTest`, `TrustAnchorsTest` | P4: the status page rules (`StatusRulesTest`: AutoJs6 before its version, connecting without a snapshot, one guidance per listener state, QR codes only for LAN endpoints of a running listener, the relay forward only while it listens, the count-down rounding), QR modules (`QrModulesTest`), port rules (`ListenerSettingsRulesTest`), pause notices (`PauseNoticeTest`: newest first, at most four, a location without a line, the fingerprint of a new stop), the snapshot JSON (`RuntimeSnapshotTest`: round trip, no key digest, tolerant reading), the locked ISRG Root X1 (`TrustAnchorsTest`) |
| JVM | `app/src/test/.../dap/DapResumeOrderTest` | Q232 A (T307 - T309): the calls a `continued` belongs to (reason, thread, failed calls, forgotten calls, exited threads), the phone's Continue told once, stops held until the answer and at most the hold limit, every arrival order of answer, `continued` and `stopped` for the client and the phone, 200 random rounds on two threads with UI timeouts in between |
| End to end | `tools/e2e/check_continued.py --serial <serial> [--cycles 20]` | Q232 A on AutoJs6: Rhino and TypeScript loops, `--cycles` x `next` / `continue` / `stepIn` / `next` / `stepOut` / `continue` each, every stop on its line, every response before its stop, no `continued`; a UI thread pause that times out and the Continue of the pause notice (`E2eControlReceiver` `CONTINUE`) each bring one `continued` |
| Instrumented | `app/src/androidTest/.../dap/DapPauseSnapshotTest`, `.../service/UiBridgeServiceTest`, `.../server/DebugAdapterRuntimeTest` | P4 with the scripted host broker: a stop recorded with its location and continued from the phone (one `continued`, with the host's answer early or late), a paused UI thread with its deadline until it continues by itself, an ended session leaving the list; the bridge (a subscriber gets the snapshot without the token, applying the settings is answered, rotating writes a new token); saved settings restarting a running listener on the new port, host ports above the saved ones, a reload without an open session, snapshot observers |
| Instrumented | `app/src/androidTest/.../ui/` (`StatusScreenDeviceTest`, `PairedScreenDeviceTest`, `HomeNavigationDeviceTest`, `PauseNotifierDeviceTest`) | every status of the home page with its guidance and button, addresses, QR code, USB commands, sessions, the count-down and Continue; the paired list, revoking after the confirmation; the real `HomeActivity` (every destination and back, `OPEN_SETTINGS` directly and through the trampoline, the port dialog, the notification hint); pause notices following the paused threads; `ScreenChecks.assertNoTextCut` (no ellipsis, no line beyond the maximum, no text wider than its box when it cannot wrap, no node outside the window) in both themes; `-e orientation landscape` freezes the display at 90 degrees, `-e evidence true` writes captures |
| Device runner | `tools/e2e/run_p4_ui_tests.py --serial <emulator> [--evidence]` | emulators only: installs both APKs, grants the notification permission on API 33+, runs every class in portrait and the screen classes in landscape, prints one line per class (the first stack line of a failure), pulls the captures to `docs/images/evidence/p4-<screen>-<light|dark>-<portrait|landscape>-api<level>.png` |
| End to end | `tools/e2e/check_p43_pause_notice.py --serial <serial> [--screenshot]` | AutoJs6 on a device: a script stops at a `debugger` statement, `dumpsys notification` shows one pause notice titled with `pause.js:2` and its Continue action, `continue` from the client removes it, a session ended while paused takes its notice along; never taps; `--screenshot` saves the status page while paused |
| Instrumented | `app/src/androidTest/.../ui/pairing/PairingNotificationDeviceTest`, `.../ui/settings/LanCheckDialogDeviceTest`, `.../ui/home/StatusScreenDeviceTest`, `.../dap/DapPairingTest` | Q160 A: the pairing notification with the three answers, high priority and the `dap_pairing` channel, with the full-screen intent when allowed and without it as the fallback, the full-screen rule per Android version, posting and taking away with the notification permission (skipped without it); the home page card answering a pending request without the notification permission; the LAN check dialog for turned-off notifications and a turned-off channel in both themes; the endpoint's pending request until it is answered |
| Instrumented | `app/src/androidTest/.../dap/DapListenerRestartTest` | P7.1: a listener restarted for new settings opens its new endpoint on the same broker while the old endpoint closes its channel late; the old channel's unsubscribe must not clear the new channel's sink (a launch on the restarted listener still stops at its breakpoint and exits), and a listener that stops for good still unsubscribes |
| End to end | `tools/e2e/check_p71_matrix.py --serial <serial> [--subset] [--report docs/dev/evidence] [--label <label>]` | P7.1: AutoJs6 and the engine plugins on a device; every cell of engines (Rhino, TypeScript, Node.js) x channels (adb forward, LAN with a pairing key, the dev server tunnel of `dev_tunnel.py`) x modes (launch, wait for attach, attach), plus text launches, the token mode and child sessions; one line per cell with `PASS`, `GAP` (an AutoJs6 or engine gap with its note), `N/A` (`--not-applicable ENGINE=REASON`) or `FAIL`; `--subset` runs seven cells for the other devices |
| End to end | `tools/e2e/check_p72_stability.py --serial <serial> [--only <check>] [--idle-minutes 60] [--doze] [--report docs/dev/evidence]` | P7.2, in this order: the background restriction (`RESTRICTED` instead of a failure when the system restricts the plugin), AutoJs6 killed by a script (the session ends, the listener stays, new sessions are refused until AutoJs6 is back), the plugin process killed in the foreground and in the background (back on the same port, the rebind counted from logcat), then a session paused through an idle hour with the screen off (`--doze` forces the device idle and resets it afterwards). The checks that start AutoJs6 again need an unlocked phone (AutoJs6 restores the debugging service when its main screen resumes) and report `SKIP` while the lock screen shows |

`E2eControlReceiver` (debug source set, process `:debug_adapter`) opens the listener with a local stand-in broker
(contract 1, host version 6641, exception filters `all` and `uncaught`, no methods), so the end-to-end script needs no
AutoJs6: `am broadcast -n <package>/.debugsupport.E2eControlReceiver -a <package>.e2e.OPEN` answers
`ok state=running port=<port> broker=local`, `...e2e.CLOSE` closes it; with `--es broker scripted` it opens the
scripted host broker instead (`broker=scripted`). The scripts print one `PASS` / `FAIL` line per check with its key
numbers and never log message bodies, evaluated expressions or script source. `--es scope lan` and `--ez tokenMode true`
open the listener with the LAN scope or the token mode (host overrides, not saved), for the phone confirmation of
roadmap P3.5. Decision T144 adds `...e2e.ALIAS --es from <a> --es to <b>` (the endpoint sees the computer at `a` as
`b`; `--ez clear true` forgets every alias), `...e2e.PAIR --es from <address>` (stores a paired record as allow and
remember would, without the phone, and answers `ok record=<id> key=<key>` to the calling script only) and
`...e2e.REVOKE --es record <id>`; `tools/e2e/check_p35_pairing.py` uses them and never prints the key. Roadmap P7.2
adds `...e2e.KILL`: it answers `ok killing pid=<pid>` and ends the `:debug_adapter` process half a second later, as
the system would (`check_p72_stability.py` then waits for the host to bind the plugin again).

Results on 2026-11-14 (read-only `AVD_API_33`, x86_64 Android 13, and `AVD_API_24`, x86 Android 7.0):

| Check | API 33 | API 24 |
| --- | --- | --- |
| `connectedDebugAndroidTest` (contract, runtime and DAP endpoint tests) | 34 / 34 | 34 / 34 |
| `check_p32_transport.py` | `RESULT PASS`; 16 MiB message 1145 ms | `RESULT PASS`; 16 MiB message 1241 ms |

Not executed in P3.2: a real device and a real AutoJs6 broker (P2.2 is not on the host's master yet).

Results of P3.3 on 2026-11-14 (same emulators):

| Check | API 33 | API 24 |
| --- | --- | --- |
| `testDebugUnitTest` `DapMappingTest` (JVM) | 16 / 16 | - |
| `connectedDebugAndroidTest` (contract, runtime, endpoint and request mapping tests) | 48 / 48 | 48 / 48 |
| `check_p33_requests.py` | `RESULT PASS`, 19 / 19 capability checks | `RESULT PASS`, 19 / 19 capability checks |
| `check_p32_transport.py` (repeated) | `RESULT PASS`; 16 MiB message 295 ms | `RESULT PASS`; 16 MiB message 230 ms |

D10 coverage against the scripted host broker:

| D10 capability | Instrumented test | `check_p33_requests.py` |
| --- | --- | --- |
| line breakpoints | yes | `line-breakpoints` |
| `debugger` statement | yes (host event injected) | no (the scripted programs have none) |
| step over / into / out | yes | `steps`, `hit-count-pause-next` |
| pause | yes | `hit-count-pause-next`, `main-thread-pause` |
| call stack | yes | `call-stack` |
| variable tree (local / global, paging, getters) | yes | `variable-tree` |
| watch and hover evaluation | yes | `watch-and-hover` |
| debug console | yes | `debug-console` |
| exception breakpoints (all / uncaught) | yes | `exception-all`, `exception-uncaught` |
| console output | yes | `console-output` |
| conditional breakpoints | yes | `log-points-and-conditions` |
| hit count breakpoints | yes | `hit-count-pause-next` |
| log points | yes | `log-points-and-conditions` |
| setting a variable | yes | `set-variable` |
| loaded scripts list | yes | `loaded-sources` |
| debug console completions | yes | `completions` |
| restarting the session | yes | `restart` |

Closure scopes and expandable Java objects come from the real host's `stack.scopes` and `variables.list`; the plugin
passes scopes and references through without knowing their kind, so they are checked only against AutoJs6.

Not executed in P3.3: the same checks on a real device against AutoJs6. They need the host's debug broker controller
(roadmap P2.3, not wired into the host yet) and Rhino launch through the broker (P1.7); until then the acceptance of
P3.3 is open.

Results of P3.4 on 2026-11-14 (same emulators):

| Check | API 33 | API 24 |
| --- | --- | --- |
| `testDebugUnitTest` (JVM, all) | 109 / 109, of them `DapMappingTest` 21 and `DapSourcePathsTest` 7 | - |
| `connectedDebugAndroidTest` (contract, runtime, endpoint and request mapping tests) | 60 / 60 | 60 / 60 |
| `check_p33_requests.py` | `RESULT PASS`, 20 / 20 capability checks (with `loaded-sources`) | `RESULT PASS`, 20 / 20 capability checks |

Checked against the scripted host broker: a text launch whose `program` is a client file gets its breakpoints verified,
its frames, `loadedSource` event and `loadedSources` entry all carry the client path and no `sourceReference`; a file
launch through `localRoot` / `remoteRoot` maps its breakpoints, output and frames back; built-in frames stay `subtle`
with `deemphasize` sources. Not executed in P3.4: TypeScript breakpoints round trip on AutoJs6 (the host maps their
lines, the plugin only their paths); it is checked with the real device acceptance of P3.3.

Results of P3.7 on 2026-11-14 (same emulators):

| Check | API 33 | API 24 |
| --- | --- | --- |
| `testDebugUnitTest` (JVM, all) | 116 / 116, of them `NodeInspectorRelayPartsTest` 6 | - |
| `connectedDebugAndroidTest` (contract, runtime, endpoint, request mapping and relay tests) | 66 / 66 | 66 / 66 |
| `check_p33_requests.py` | `RESULT PASS`, 20 / 20 capability checks (`node-attach-refused`: 2020, then a Rhino launch) | `RESULT PASS`, 20 / 20 capability checks |

Not executed yet: the relay on a real device against AutoJs6 and Node.js runtime plugin 2.2.0 (`check_p37_node_relay.py`).
Refusing an unpaired LAN connection belongs to P3.5 (pairing): until then the relay listens on loopback only, so no LAN
connection reaches it.
