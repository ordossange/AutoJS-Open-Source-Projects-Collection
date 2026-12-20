3-Probe Debugger lets you debug AutoJs6 scripts on your phone from a computer. Once VS Code, a JetBrains IDE, Neovim or another editor that supports DAP (Debug Adapter Protocol) connects to the plugin, you can set breakpoints, step through code, and inspect call stacks and variables. It supports JavaScript scripts, and with the matching plugins also TypeScript and Node.js scripts.

### Getting started

1. Enable 3-Probe Debugger in the "Plugin center" of AutoJs6.
2. Turn on "Debug service" in the drawer of the AutoJs6 home screen. By default it also turns on when AutoJs6 connects to a computer over a dev connection.
3. In VS Code, connect to the phone with the AutoJs6 VSCode extension, then press F5 in a script to start debugging.
4. In other editors, open this plugin and connect to the address and port given in the "Connect a computer" section of its home page.

### Main features

- **Breakpoints**: line breakpoints, conditional breakpoints, logpoints, exception breakpoints and more, plus `debugger` statements; while a script is paused, data breakpoints on variables or object properties stop it when a value is written.
- **Stepping and variables**: step over, step into and step out; inspect the call stack and variables of each thread, change variable values, and evaluate expressions in the debug console.
- **Ways to start**: launch a script from the computer, attach to a running script, or choose "Debug run" in the editor or file manager of AutoJs6 so the script waits for a debugger first.
- **TypeScript and Node.js**: breakpoints and stepping in TypeScript scripts follow the `.ts` source; Node.js scripts start in debug mode, and in VS Code its built-in JavaScript debugger takes over.
- **Connections**: over a USB cable (`adb forward`), an AutoJs6 dev connection, or the same local network; for the local network, first set "Listens on" to "Local network (all interfaces)" in "Settings".
- **Pairing computers**: the first time a computer on the local network connects, the phone asks whether to allow it; computers allowed with "Allow and remember" are managed in "Paired computers" and can be revoked at any time.
- **Plugin home page**: shows the state of the debug service, the connection address and QR code, and the active debug sessions; while a script is paused, its notification has a "Continue" button.
- **Working with scripts**: a script can use the `debugging` module to check whether it is being debugged or to wait for a debugger to attach; see [debugging](https://supermonster003.github.io/AutoJs6-Documentation/#/debugging) in the AutoJs6 docs.

### Requirements

- Android 7.0 or later and AutoJs6 6.8.1 or later.
- Debugging in VS Code requires the AutoJs6 VSCode extension 1.3.0 or later.
- Debugging TypeScript scripts requires the TypeScript Engine plugin (0.7.0 or later is recommended: with 0.6.x the first compilation after the plugin starts may fail with `Compiler process supervisor registration is not ready`, and running the script again works); debugging Node.js scripts requires the Node.js Runtime plugin 2.2.0 or later.
- The notification permission is used to show connection requests from computers and notifications for paused scripts.
- Follow the "Keep it running" section on the plugin home page to adjust battery and auto-launch settings, so that the system does not stop the debug service in the background.

### FAQ

**Debugging with editors other than VS Code**

JetBrains IDEs (through the LSP4IJ plugin), Neovim (nvim-dap) and similar editors connect over TCP to the address and port shown on the plugin home page. The VS Code extension additionally offers one-step debugging and automatic port forwarding.

**Why the debugger cannot attach to a script**

Only scripts started after "Debug service" is turned on can be attached, so run scripts that were already running again. Node.js scripts can only be started in debug mode, and apps packaged by AutoJs6 cannot be debugged.

**When no connection request appears on the phone**

The request appears as a notification and needs the notification permission. When the system does not pop up the notification (for example, MIUI and HyperOS do not show floating notifications for new apps by default), open the plugin home page to answer it. No answer within 90 seconds counts as a denial.

**Why scripts run slower while the debug service is on**

While the debug service is on, newly started JavaScript scripts are debuggable, so pure computation runs slower; scripts that call automation APIs are barely affected. Turn off "Debug service" when you are not debugging, and scripts started afterwards have no extra overhead.

For debug configurations, connection methods and data breakpoints, see [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) and [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) in the AutoJs6 docs.
