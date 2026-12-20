<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Debug scripts from VS Code, JetBrains IDEs and other DAP clients, with breakpoints, stepping, call stacks and variables</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Languages

******

The README.md file is currently available in the following languages:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-TW.md)
- English [en] # current
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ar.md)

******

### Introduction

******

3-Probe Debugger is the remote debugging plugin for AutoJs6. It runs a Debug Adapter Protocol (DAP) server on the device, so that VS Code, JetBrains IDEs, Neovim and other editors that speak DAP can debug AutoJs6 scripts on the device directly: set breakpoints, step through code, inspect call stacks and variables, and evaluate expressions in the debug console. Rhino JavaScript, TypeScript (breakpoints in the original source through Source Maps) and Node.js scripts are supported.

The DAP server runs in the plugin's own process and controls script execution through the debugging core of the AutoJs6 host, so any DAP client can connect and no particular editor is required. From AutoJs6 VSCode extension 1.3.0 on, pressing F5 on the computer starts debugging in one step; other clients reach the DAP port 8347 on the device through ADB port forwarding. For Node.js scripts, the editor's own Node debugger attaches through the plugin's Inspector relay (port 8348).

> Requires AutoJs6 6.8.1 (6641) or later. Debugging Node.js scripts also requires the Node.js Runtime plugin 2.2.0 or later; debugging in VS Code requires the AutoJs6 VSCode extension 1.3.0 or later. The full guide is in the project docs: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) and [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger).

******

### Features

******

- Breakpoints: line breakpoints, `debugger` statements, conditional breakpoints, hit count breakpoints, logpoints and exception breakpoints (all / uncaught); breakpoints set before a script loads are moved to a breakable line once it loads.
- Data breakpoints (since 1.1.0): while the script is paused, pick an object property, an array element or a variable (local, closure, global) in the variables view; when it is written, the script pauses at the statement after the write, and the stop tells the new value and the line of the write. Conditions can read the written value as `$newValue`, hit counts count writes, up to 32 per script. Writes only, for scripts running on Rhino only, and not kept after debugging ends.
- Execution control: continue, pause, step over / into / out and restart the session; when one thread stops, the other threads of the same script pause too by default, or only the thread that hit the breakpoint stops.
- Call stacks and variables: call stacks of every thread (including `threads.start` threads, timers and UI callbacks), variable trees for local / closure / global scopes, expandable Java objects and editable variable values.
- Evaluation: watch expressions, hover evaluation and a debug console with completion; the script's console output is echoed to the editor.
- Three ways to start: launch a script from the computer and debug it, attach to a running script, or let a script wait for a debugger before it runs (the "Debug run" entry in the app and the `debugging` script module).
- TypeScript and Node.js: TypeScript scripts (with the TypeScript Engine plugin) get breakpoints and stepping on the original source through source maps; Node.js scripts (with the Node.js Runtime plugin 2.2.0 or later) can start in debug mode and wait on their first line for the editor's own Node debugger to attach.
- Child scripts: scripts started with `engines.execScript` join the same session by default; clients that support child sessions (such as VS Code) can also give each child script its own session.
- Clients: one-step debugging in the AutoJs6 VSCode extension, which looks up the port and sets up ADB forwarding itself; JetBrains IDEs can attach with the generic DAP configuration of LSP4IJ, and Neovim (nvim-dap) and other generic clients attach by address and port.
- On the phone: the plugin's home page shows whether the debug service runs, how to connect (addresses, a QR code of the LAN address, the adb forward command), the open sessions with their paused threads and pending pairing requests; when the system restricts the plugin's background activity it says so and explains how to keep it running. A paused script shows a notification with a "Continue" button; settings cover the ports, the listening scope, token mode, paired computers and the appearance.
- Connections and pairing: debug through ADB forwarding, a direct LAN connection or the development connection of AutoJs6. When a LAN computer connects for the first time, the phone asks with a notification (full screen while the screen is off): "Allow and remember / Only this time / Deny"; a remembered computer is recognized by its pairing key, even from another address. Unattended test phones can use token mode instead.

******

### Usage

******

1. Download the APK from [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) and install it. One package serves every ABI.
2. Update AutoJs6 to internal build 6641 (6.8.1) or later, enable the plugin in the Plugin Center (it is disabled by default), then turn on the debugging service in the AutoJs6 drawer.
3. On the computer, connect to the device with the AutoJs6 VSCode extension and press F5 to debug the current script; with another DAP client, run `adb forward tcp:8347 tcp:8347` first, then attach the client to `127.0.0.1:8347`.

> The plugin supports devices running Android 7.0 (API 24) or later. Its only native library comes from Jetpack Compose and is aligned to 16 KB memory pages, so a single package serves every ABI. Apps packaged by AutoJs6 cannot be debugged.

******

### Connecting a debug client

******

In VS Code (with the AutoJs6 VSCode extension 1.3.0 or later) the debugger type is `autojs6`; without a launch.json, F5 debugs the current file directly:

```jsonc
// .vscode/launch.json (AutoJs6 VSCode extension 1.3.0 or later)
{
    "version": "0.2.0",
    "configurations": [
        { "type": "autojs6", "request": "launch", "name": "Debug current script", "program": "${file}", "stopOnEntry": false },
        { "type": "autojs6", "request": "attach", "name": "Attach to a running script", "waitForTarget": true }
    ]
}
```

Generic DAP clients forward the port with ADB first and then attach to the local address, for example Neovim (nvim-dap):

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` runs a script on the device in debug mode, with common attributes `program`, `stopOnEntry` and `localRoot` / `remoteRoot`; `attach` attaches to a running script, picking the target with `targetId` / `targetName`, and `waitForTarget` waits for the next script that starts.
- `justMyCode` (default `true`) keeps stepping out of the AutoJs6 built-in modules; `stopAllThreads` (default `true`) decides whether all threads pause when a breakpoint is hit; `uiThreadPauseTimeoutMs` (default `60000`, `0` for no automatic resume) limits how long the UI thread stays paused.
- Generic DAP clients give the address with `host` and `port`, which skips the automatic setup of the VSCode extension; the DAP port 8347 listens on the device's loopback address only by default, so forward it with ADB first.
- Node.js scripts are debugged by the editor's own Node debugger (js-debug in VS Code, WebStorm) through the Inspector relay port 8348; generic DAP clients need their own configuration for this.

******

### FAQ

******

#### Do I have to use VS Code?

No. The plugin implements the standard Debug Adapter Protocol, so VS Code, JetBrains IDEs (through LSP4IJ), Neovim (nvim-dap) and other DAP clients can all connect; the VSCode extension adds one-step debugging and automatic port forwarding.

#### Can I debug apps packaged by AutoJs6?

No. Packaged apps do not carry the external entry of the debugging core, so nothing can attach to them.

#### Does the debugging service slow scripts down?

While the debug service is on, newly started Rhino scripts carry debug hooks: pure JavaScript computation runs about 25% - 57% slower, while scripts that call automation APIs are hardly affected (measurements in the project docs: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)). After the debug service is turned off, newly started scripts have no extra cost.

#### Will pausing on the UI thread make the app unresponsive?

Pausing in UI callbacks is allowed; both the computer and a phone notification show that the main thread is paused, and it resumes automatically after 60 seconds by default, which the `uiThreadPauseTimeoutMs` launch attribute can change or turn off.

#### Which variables cannot get a data breakpoint, and when does one stop working?

Getter / setter properties (set a breakpoint in the setter instead), built-in properties implemented in Java (such as `length` of an array), constants and read-only properties, and Java objects, typed arrays, Map / Set entries and proxies cannot be watched; VS Code does not offer "Break on Value Change" for them. A data breakpoint stops working when the function of its local variable returns (unless that function defines nested functions), its property is deleted or turned into a getter / setter, its array gets shorter or its object is collected; VS Code does not grey it out, the explanation shows when hovering its row in the Breakpoints view. Details in the project docs: [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### No pairing question appears on the phone?

The question pops up as a notification, and while the screen is off it turns the screen on and shows in full screen. Without the notification permission (on Android 13 and later the plugin must be allowed to send notifications), or when the system does not pop up the notification (MIUI / HyperOS turn floating notifications off for new apps), open the plugin's home page to answer. No answer within 90 s means deny, and an address that fails 3 times in a row is refused for a while.

#### The debug service does not come back after the system ends AutoJs6?

When the phone is not locked, AutoJs6 restores the debug service a few seconds after it starts again. When AutoJs6 starts behind the lock screen or in the background (for example by a scheduled task), the debug service comes back the next time the main screen of AutoJs6 opens. To make the system end it less often, set the battery and auto-launch options as the "Keep it running" section of the plugin's home page explains.

#### The Node.js debugger cannot reach the relay?

The Node.js debugger talks HTTP to the relay port 8348. When the computer uses an HTTP proxy (for example the environment variable `HTTP_PROXY`), the proxy may catch the LAN request and answer 503; add the phone's address to the list that bypasses the proxy (for example `NO_PROXY`). The AutoJs6 VSCode extension 1.3.0 reaches the relay through a local pipe and is not affected.

******

### Permissions and security

******

The plugin keeps its permission surface as small as possible:

- Protected entry points: the debugging service and the activation entry are guarded by the AutoJs6 plugin permission (`org.autojs.permission.PLUGIN`), so other apps cannot call them directly; the plugin is disabled in the Plugin Center by default.
- Listening scope: the DAP port listens only on the device's loopback address by default and is reached through ADB forwarding; after LAN listening is turned on in the plugin, a new computer must be confirmed on the phone the first time, a computer allowed with "Allow and remember" is recognized by its pairing key (the phone keeps only a digest of the key), and paired computers can be revoked at any time; the Node.js relay lets in only the phone itself and allowed computers.
- Token mode: the "token only" mode, off by default, is meant for unattended test devices; the token is a 256-bit random value compared in constant time, and repeated failures are rate limited.
- Logs: evaluated expressions, variable values, script source, tokens and pairing keys never go into the regular log.

******

### Architecture

******

Debugging is shared between the AutoJs6 host and this plugin:

- Host debugging core: the debugging core built into AutoJs6 from 6.8.1 on manages breakpoints, thread pauses, call stacks and variables, and hands a debugging proxy to the plugin through the Binder contract `debug-adapter-api`, guarded by a signature permission; the debugger inside the host's editor and remote debugging share this core.
- Plugin: listens on the DAP port in a foreground service of the separate process `:debug_adapter`, turns DAP requests into calls on the debugging proxy, and handles pairing, token checks and the Node.js Inspector relay.
- Connection channels: besides the standard DAP port, DAP messages can also travel inside the AutoJs6 development connection (ports 6347 / 7347), so the VSCode extension can debug without port forwarding.
- Native libraries and dependencies: the plugin contains only `libandroidx.graphics.path.so`, which comes with Jetpack Compose; the choice of the DAP codec library is recorded in appendix F of the roadmap.

******

### Plugin interface

******

The following information targets AutoJs6 host and plugin developers; the host uses these identifiers to discover the plugin and negotiate capabilities:

```text
application id: io.github.supermonster003.autojs6.plugin.three.probe.debugger
plugin id: three-probe-debugger
engine: debug-adapter
variant: default
info service: org.autojs.plugin.INFO (category three-probe-debugger)
capability service: org.autojs.plugin.DEBUG_ADAPTER (category debug-adapter), process :debug_adapter
capability contract: debug-adapter-api, contract version 1 (host docs/dev/debug-adapter-protocol-v1.md)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6641
default ports: DAP 8347, Node.js Inspector relay 8348 (loopback only by default)
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### Roadmap

******

Plans, design decisions and progress are recorded as a checklist in ROADMAP.md. Unchecked items were not implemented.

- [View ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### Release history

******

#### v1.1.0

_2026/12/05_

- `Feature` Data breakpoints (pause when a value changes), for pausing the script after an object property, an array element or a variable is written, with conditions and hit counts, not for Node.js scripts (entry: the context menu of the editor's variables view, such as "Break on Value Change" in VS Code) (see Project Docs > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `Fix` Issue where, with the appearance following AutoJs6 and a system language or night mode different from AutoJs6, the screens sometimes showed the system language and night mode for a moment (such as a black flash) when a screen of the plugin opened or was returned to, or after the appearance changed in the settings; after an appearance change is confirmed in the settings, the choice dialog now closes before the screen refreshes instead of staying over the refreshed screen for about two seconds
- `Fix` Issue where, in editors built on LSP4J that open one session per child script (such as a JetBrains IDE through the LSP4IJ plugin), the session of a child script could fail to start with errors such as "uiThreadPauseTimeoutMs must be an integer" (such editors send integer arguments back as decimals like 60000.0, which are now accepted as integers)
- `Fix` Issue where, after a step or a continue in the editor, the script had stopped again but the editor (such as a JetBrains IDE) now and then still showed it as running, so variables could not be viewed and stepping could not go on
- `Fix` Issue where, when a debugger started debugging a Node.js script through the relay port on the same connection it had read the script list from (such as a debugger written with a network library that reuses connections, like Java HttpClient or OkHttp), the editor did not report that the debugger had attached, and after the script ended the session still lasted until the debugger disconnected by itself
- `Fix` When the plugin appearance differs from the system (for example a light system with the plugin following a dark AutoJs6), the splash screen of a cold start was drawn in the system's night mode and then jumped to the plugin's. The plugin now tells the system its appearance, so on Android 12 and later, from the second start after installation, the splash screen uses it right away (on Android 11 and earlier the splash screen still follows the system). When AutoJs6's night mode is set to follow the system, the splash screen also changes with the system after it switches between light and dark, instead of keeping the night mode from before the switch
- `Improvement` The release history page now expands and collapses by version: a collapsed version shows its date and the number of entries per category, an expanded one names each category once; all versions can be expanded or collapsed at once, and the newest one opens expanded; the page is titled "Release history" (formerly "Version history") with the plugin name as the subtitle, and its entries in the "About" section of the settings and in the update dialog are renamed to match
- `Improvement` Links on the release history page now show as link text that opens in the browser when tapped, instead of their raw markup
- `Improvement` The editor can set how long a Node.js script waits for the debugger (launch argument waitForFrontendTimeoutMs, 10 minutes at most, still 30 seconds when it is not set); for example, a JetBrains IDE without a JavaScript debugger now leaves two minutes to attach in Chrome (requires AutoJs6 6.8.1 or later with this argument, otherwise still 30 seconds)

#### v1.0.0

_2026/12/05_

- `Hint` Requires AutoJs6 6.8.1 (6641) or later
- `Hint` The plugin is off in Plugin Center by default: after turning it on, open "Debug service" in the home drawer of AutoJs6 so that editors on a computer can connect; debugging in VS Code requires the AutoJs6 VSCode extension 1.3.0 or later
- `Feature` Debug adapter (DAP) service, for debugging AutoJs6 scripts on the device from VS Code, JetBrains IDEs, Neovim and other editors (see Project Docs > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `Feature` Breakpoints (conditional, hit count, logpoints and exception breakpoints), stepping, pausing, the call stack, viewing and changing variables, watches, hover evaluation and a debug console with completion
- `Feature` Three ways to start: launch a script from the computer and debug it, attach to a running script, or attach to a script waiting for a debugger through "Debug run" or debugging.waitForAttach
- `Feature` TypeScript scripts get breakpoints and stepping on the .ts source through source maps (requires the TypeScript Engine plugin; using the debugging module in a script requires its version 0.7.1 or later)
- `Feature` Node.js script debugging: through a relay port (8348 by default) the plugin connects the editor's own Node.js debugger to a script started in debug mode, and the script waits on its first line for the debugger (requires the Node.js Runtime plugin 2.2.0 or later)
- `Feature` Child script debugging: child scripts started by engines.execScript and similar methods join the same debug session by default; editors that support child sessions (such as VS Code) can also open one session per child script
- `Feature` Files on the computer map to scripts on the phone through localRoot/remoteRoot of the debug configuration, so breakpoints, the call stack and output locations point to the files on the computer; built-in modules without a local file can be viewed read-only in the editor
- `Feature` Three ways to connect: the phone's loopback port through adb forward (8347 by default), direct LAN connections, or the development connection of AutoJs6 (once the VS Code extension is connected to the phone, no port forwarding and no further confirmation are needed)
- `Feature` Pairing for LAN connections: when a computer connects for the first time, the phone asks "Allow and remember", "Only this time" or "Deny" (no answer within 90 s means deny); after "Allow and remember" the computer connects with a pairing key and is not asked again, even from another address
- `Feature` The pairing question pops up as a notification and, while the screen is off, turns the screen on and shows in full screen (a locked phone must be unlocked before allowing); when no notification shows, it can also be answered on the plugin's home page
- `Feature` Switching the listening scope to LAN checks whether notifications are on, and offers to allow notifications or to open the notification settings when they are not
- `Feature` Token mode for unattended test phones: the phone no longer asks, and only debug configurations with the correct token can debug; an address that fails 3 times in a row is refused for a while (from 30 s up to 15 min)
- `Feature` Listening stays on the phone's loopback address (127.0.0.1) by default; the Node.js relay lets in only the phone itself and allowed computers; the plugin's logs never contain tokens, pairing keys or evaluated expressions
- `Feature` The plugin's home page shows whether the debug service is running (and what to do when it is not), how to connect (the loopback address, the LAN address with its QR code, the adb forward command, notes for each editor), and the open sessions with their paused threads
- `Feature` "Paired computers" page (each can be revoked) and settings page (ports, listening scope, token mode, appearance), plus release history and update checks; the "Settings" button of the debug service in the drawer of AutoJs6 opens these settings directly
- `Feature` While a script is paused, a "Script paused at file:line" notification with a "Continue" button is shown; while the UI thread is paused, it counts down to the automatic continue
- `Feature` When the system restricts the background activity of the plugin (as HyperOS does by default for newly installed apps), the home page shows a notice with an "App info" shortcut, and its "Keep it running" section explains the battery and auto-launch settings of HyperOS, ColorOS and other systems
- `Feature` Launcher icon styles: adaptive icon (automatic/light/dark) and transparent background icon (entry: Settings > Launcher icon)
- `Feature` Interface, Plugin Center instructions and changelog in 10 languages
- `Feature` One APK for all ABIs, with support for devices with 16 KB memory pages
- `Dependency` Attach Jetpack Compose BOM 2026.09.00 (the plugin screens)
- `Dependency` Attach Activity Compose 1.13.0
- `Dependency` Attach AndroidX Core KTX 1.18.0
- `Dependency` Attach Kotlin Serialization JSON 1.11.0 (DAP message codec)
- `Dependency` Attach Navigation Compose 2.10.2 (navigation between the plugin screens)
- `Dependency` Attach MaterialKolor Material Color Utilities 4.1.1 (theme color)
- `Dependency` Attach ZXing Core 3.5.4 (QR code of the LAN address)

##### For more release history, refer to

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-en.md)

******

### Build

******

This section targets developers who want to build the plugin from source.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### License

******

The project code is licensed under the [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE). Third-party components and data are listed in the third-party notices.

- [Third-party notices (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### Related links

******

- AutoJs6 project: https://github.com/SuperMonster003/AutoJs6
- AutoJs6 VSCode extension: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
