## Copilot instructions for this repo (autox-super-kit)

Use these notes to be productive immediately in this codebase. Keep changes aligned with the patterns below and reference the files cited.

### Big picture

- This repo fuses Auto.js (Android automation) with a web UI. The web app (Vite + React) is bundled to a single HTML and loaded in an Android WebView. A JS bridge connects the web and Auto.js sides.
- Web side: `src/` rendered by Vite; `plugins/vite-plugin-init-autox-bridge.ts` injects a minified runtime (`src-runtime/runtime-web.ts`) that exposes a global `MyAutoxBridge` for RPC-style calls.
- Auto.js side: `src-autox/` is built with Rollup (see `scripts/lib/compile-project.ts`). The bridge receiver is `src-runtime/runtime-autojs.ts` which intercepts `console.log('jsbridge://...')` messages from WebView and dispatches to registered handlers.

### Core workflows (use these commands and key bindings)

- Install deps: pnpm install
- Dev loop: pnpm run dev → an interactive menu prints. Keys:
	- 1: Start web+Auto.js servers and watch (web UI dev)
	- q: Start Auto.js server and watch (native UI dev)
	- 2: Run project on connected device
	- 3: Stop all projects, 4: Stop server
	- w/e/r: start server / compile (web+aj) / send project to device
	- z/x/c: start Auto.js server / compile (aj only) / show QR to connect phone
- Production build: pnpm run build → outputs to `out/`. Then run dev, press Z (start server) and R (send to device) to install/run.

### Architecture and data flow

- Web → Auto.js: call `MyAutoxBridge.invoke(cmd, args?, cb?)`. In React (`src/App.tsx`), use the `invokeFn` Promise wrapper: `const v = await invokeFn('aj_fn_1')`.
- Auto.js handler registration happens in `src-autox/main.tsx` via `web_runtime.on('cmd', (args) => { ... return value })`.
- Auto.js → Web: call `await web_runtime.call_web_js_async('window.fnName(123)')` to execute code in WebView and get a result.
- One-off code execution: Web can send strings tagged as `'[code]'` to run via `new Function` in Auto.js: `await invokeFn("return 1+1", "[code]")`. Note: you cannot use `await` inside these strings (Bluebird runtime, no transpile path).

### Build system and environment

- Web bundling: `vite.config.ts` uses `viteSingleFile()` to inline JS/CSS into `index.html` so WebView can load a single file.
- Auto.js bundling: Rollup pipeline in `scripts/lib/compile-project.ts` compiles `src-autox/main.tsx` (TypeScript → ES5), converts JSX layout, injects `"ui";` header, optionally minifies (Terser), and copies `src-autox/project.json` to `out/`.
- Env flag: `My_Node_Env` controls build behavior (`dev` or `prod`) in scripts. npm scripts set this; don’t rely on `NODE_ENV` for Auto.js bundling logic.

### Project-specific conventions

- Native UI TSX must wrap the top-level layout in fragments `<> ... </>`; the unplugin `plugins/unplugin-transform-autojs-native-ui.ts` turns these into template strings supported by Auto.js. You do NOT manually add `"ui";` — `plugin_top_ui_str()` injects it.
- Do not edit the placeholders in `src-autox/main.tsx` (`autojs-todo-web-url`, `autojs-todo-web-type`). `plugins/unplugin-transform-autojs-web-ui.ts` replaces them with the dev server URL or `./index.html` depending on `My_Node_Env`.
- Keep the global identifier `MyAutoxBridge` intact; it’s reserved during minification.
- Return values across the bridge must be JSON-serializable. For lists/objects, see `aj_fn_4` example in `src/App.tsx` and `src-autox/main.tsx`.

### Adding features quickly (examples)

- Expose a new Auto.js API:
	- In `src-autox/main.tsx`: `web_runtime.on('getVersion', () => app.autojs.versionName)`
	- In web `src/App.tsx`: `const v = await invokeFn('getVersion')`
- Call back into web from Auto.js:
	- `const r = await web_runtime.call_web_js_async('window.someFn(42)')`
- Add native UI: write TSX inside fragments; e.g. `ui.layout(<><vertical><text text="Hi"/></vertical></>)`.

### Key files to read first

- Web entry: `src/main.tsx`, `src/App.tsx`
- Auto.js entry and UI: `src-autox/main.tsx`, `src-autox/native-ui-demo.tsx`
- Bridge runtimes: `src-runtime/runtime-web.ts`, `src-runtime/runtime-autojs.ts`
- Build scripts: `scripts/dev.ts`, `scripts/build.ts`, `scripts/lib/compile-project.ts`
- Vite plugins: `plugins/vite-plugin-init-autox-bridge.ts`, `plugins/unplugin-transform-autojs-*.ts`

### Linting and hooks

- ESLint is configured (`@antfu/eslint-config`). Pre-commit runs `eslint --fix` via `simple-git-hooks`. Use `pnpm run lint:fix` locally.

Questions or gaps? Tell me which part is unclear (e.g., adding a new bridge command, native UI patterns, or the dev key bindings), and I’ll refine this doc further.
