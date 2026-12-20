******

### Release history

******

# v1.1.0

###### 2026/12/05

* `Feature` Data breakpoints (pause when a value changes), for pausing the script after an object property, an array element or a variable is written, with conditions and hit counts, not for Node.js scripts (entry: the context menu of the editor's variables view, such as "Break on Value Change" in VS Code) (see Project Docs > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
* `Fix` Issue where, with the appearance following AutoJs6 and a system language or night mode different from AutoJs6, the screens sometimes showed the system language and night mode for a moment (such as a black flash) when a screen of the plugin opened or was returned to, or after the appearance changed in the settings; after an appearance change is confirmed in the settings, the choice dialog now closes before the screen refreshes instead of staying over the refreshed screen for about two seconds
* `Fix` Issue where, in editors built on LSP4J that open one session per child script (such as a JetBrains IDE through the LSP4IJ plugin), the session of a child script could fail to start with errors such as "uiThreadPauseTimeoutMs must be an integer" (such editors send integer arguments back as decimals like 60000.0, which are now accepted as integers)
* `Fix` Issue where, after a step or a continue in the editor, the script had stopped again but the editor (such as a JetBrains IDE) now and then still showed it as running, so variables could not be viewed and stepping could not go on
* `Fix` Issue where, when a debugger started debugging a Node.js script through the relay port on the same connection it had read the script list from (such as a debugger written with a network library that reuses connections, like Java HttpClient or OkHttp), the editor did not report that the debugger had attached, and after the script ended the session still lasted until the debugger disconnected by itself
* `Fix` When the plugin appearance differs from the system (for example a light system with the plugin following a dark AutoJs6), the splash screen of a cold start was drawn in the system's night mode and then jumped to the plugin's. The plugin now tells the system its appearance, so on Android 12 and later, from the second start after installation, the splash screen uses it right away (on Android 11 and earlier the splash screen still follows the system). When AutoJs6's night mode is set to follow the system, the splash screen also changes with the system after it switches between light and dark, instead of keeping the night mode from before the switch
* `Improvement` The release history page now expands and collapses by version: a collapsed version shows its date and the number of entries per category, an expanded one names each category once; all versions can be expanded or collapsed at once, and the newest one opens expanded; the page is titled "Release history" (formerly "Version history") with the plugin name as the subtitle, and its entries in the "About" section of the settings and in the update dialog are renamed to match
* `Improvement` Links on the release history page now show as link text that opens in the browser when tapped, instead of their raw markup
* `Improvement` The editor can set how long a Node.js script waits for the debugger (launch argument waitForFrontendTimeoutMs, 10 minutes at most, still 30 seconds when it is not set); for example, a JetBrains IDE without a JavaScript debugger now leaves two minutes to attach in Chrome (requires AutoJs6 6.8.1 or later with this argument, otherwise still 30 seconds)

# v1.0.0

###### 2026/12/05

* `Hint` Requires AutoJs6 6.8.1 (6641) or later
* `Hint` The plugin is off in Plugin Center by default: after turning it on, open "Debug service" in the home drawer of AutoJs6 so that editors on a computer can connect; debugging in VS Code requires the AutoJs6 VSCode extension 1.3.0 or later
* `Feature` Debug adapter (DAP) service, for debugging AutoJs6 scripts on the device from VS Code, JetBrains IDEs, Neovim and other editors (see Project Docs > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
* `Feature` Breakpoints (conditional, hit count, logpoints and exception breakpoints), stepping, pausing, the call stack, viewing and changing variables, watches, hover evaluation and a debug console with completion
* `Feature` Three ways to start: launch a script from the computer and debug it, attach to a running script, or attach to a script waiting for a debugger through "Debug run" or debugging.waitForAttach
* `Feature` TypeScript scripts get breakpoints and stepping on the .ts source through source maps (requires the TypeScript Engine plugin; using the debugging module in a script requires its version 0.7.1 or later)
* `Feature` Node.js script debugging: through a relay port (8348 by default) the plugin connects the editor's own Node.js debugger to a script started in debug mode, and the script waits on its first line for the debugger (requires the Node.js Runtime plugin 2.2.0 or later)
* `Feature` Child script debugging: child scripts started by engines.execScript and similar methods join the same debug session by default; editors that support child sessions (such as VS Code) can also open one session per child script
* `Feature` Files on the computer map to scripts on the phone through localRoot/remoteRoot of the debug configuration, so breakpoints, the call stack and output locations point to the files on the computer; built-in modules without a local file can be viewed read-only in the editor
* `Feature` Three ways to connect: the phone's loopback port through adb forward (8347 by default), direct LAN connections, or the development connection of AutoJs6 (once the VS Code extension is connected to the phone, no port forwarding and no further confirmation are needed)
* `Feature` Pairing for LAN connections: when a computer connects for the first time, the phone asks "Allow and remember", "Only this time" or "Deny" (no answer within 90 s means deny); after "Allow and remember" the computer connects with a pairing key and is not asked again, even from another address
* `Feature` The pairing question pops up as a notification and, while the screen is off, turns the screen on and shows in full screen (a locked phone must be unlocked before allowing); when no notification shows, it can also be answered on the plugin's home page
* `Feature` Switching the listening scope to LAN checks whether notifications are on, and offers to allow notifications or to open the notification settings when they are not
* `Feature` Token mode for unattended test phones: the phone no longer asks, and only debug configurations with the correct token can debug; an address that fails 3 times in a row is refused for a while (from 30 s up to 15 min)
* `Feature` Listening stays on the phone's loopback address (127.0.0.1) by default; the Node.js relay lets in only the phone itself and allowed computers; the plugin's logs never contain tokens, pairing keys or evaluated expressions
* `Feature` The plugin's home page shows whether the debug service is running (and what to do when it is not), how to connect (the loopback address, the LAN address with its QR code, the adb forward command, notes for each editor), and the open sessions with their paused threads
* `Feature` "Paired computers" page (each can be revoked) and settings page (ports, listening scope, token mode, appearance), plus release history and update checks; the "Settings" button of the debug service in the drawer of AutoJs6 opens these settings directly
* `Feature` While a script is paused, a "Script paused at file:line" notification with a "Continue" button is shown; while the UI thread is paused, it counts down to the automatic continue
* `Feature` When the system restricts the background activity of the plugin (as HyperOS does by default for newly installed apps), the home page shows a notice with an "App info" shortcut, and its "Keep it running" section explains the battery and auto-launch settings of HyperOS, ColorOS and other systems
* `Feature` Launcher icon styles: adaptive icon (automatic/light/dark) and transparent background icon (entry: Settings > Launcher icon)
* `Feature` Interface, Plugin Center instructions and changelog in 10 languages
* `Feature` One APK for all ABIs, with support for devices with 16 KB memory pages
* `Dependency` Attach Jetpack Compose BOM 2026.09.00 (the plugin screens)
* `Dependency` Attach Activity Compose 1.13.0
* `Dependency` Attach AndroidX Core KTX 1.18.0
* `Dependency` Attach Kotlin Serialization JSON 1.11.0 (DAP message codec)
* `Dependency` Attach Navigation Compose 2.10.2 (navigation between the plugin screens)
* `Dependency` Attach MaterialKolor Material Color Utilities 4.1.1 (theme color)
* `Dependency` Attach ZXing Core 3.5.4 (QR code of the LAN address)
