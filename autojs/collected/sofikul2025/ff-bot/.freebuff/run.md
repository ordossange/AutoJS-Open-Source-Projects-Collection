# Preview run doc

This project is an **Auto.js (Android) bot project** — it has no dev server,
no package.json scripts, no lockfile, and no framework. It cannot be run from
a PC; it executes on the phone via AutoX.js.

## How to reproduce artifacts

None. There are no uncommitted artifacts, env files, or build steps. The
project is plain JS files that run on the device.

## How to run the server

There is no server. For the Preview tab, use the **static-file mode** of
`register_preview`: pass the absolute `htmlPath` of `preview.html` at the
workspace root (a self-contained overview page that renders the README,
config, file tree and state machine). It is served by the app without any
process or port, and reloads from the source file on change.

If the page ever needs updating, edit `preview.html` in the workspace root —
the preview picks up changes automatically.