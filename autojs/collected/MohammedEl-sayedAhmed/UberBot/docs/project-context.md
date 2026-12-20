---
project_name: 'UberBot'
user_name: 'Mohammed'
date: '2026-04-01'
sections_completed: ['technology_stack', 'language_rules', 'framework_rules', 'testing_rules', 'code_quality', 'workflow_rules', 'critical_rules']
status: 'complete'
rule_count: 40
optimized_for_llm: true
---

# Project Context for AI Agents

_This file contains critical rules and patterns that AI agents must follow when implementing code in this project. Focus on unobvious details that agents might otherwise miss._

---

## Technology Stack & Versions

- **Runtime:** Autox.js (ES5-only JavaScript) on Android Accessibility Service
- **Scheduler:** Automate (LlamaLab, free) — flow-based triggers, notifications with action buttons
- **Target Device:** Xiaomi 15T Pro, MIUI 15 / HyperOS (no root)
- **Dev/Test:** Node.js (any version, ES5 compat) — testing only, no npm deps
- **Build Tools:** None — handcrafted JS modules deployed via file sync to `/sdcard/Scripts/autojs/`
- **⚠️ CRITICAL CONSTRAINT:** Autox.js runtime supports **ES5 ONLY**. No `let`, `const`, arrow functions (`=>`), template literals, destructuring, `class`, `Promise`, `async`/`await`, `Symbol`, `Map`/`Set`, spread operator, default parameters, or any ES6+ feature.

---

## Critical Implementation Rules

### Language-Specific Rules (ES5 / Autox.js)

- **`var` only** — never `let` or `const`. Declare all variables at function/module scope top.
- **String concatenation with `+`** — never template literals (`` `...` ``).
- **Named functions only** — `function name() {}`. No arrow functions, no method shorthand.
- **CommonJS modules** — `require("./module.js")` and `module.exports = { fn: fn }`. Always include `.js` extension in require paths.
- **Result pattern for all fallible functions** — return `{ success: true, data: value }` or `{ success: false, error: "message" }`. Callers must check `result.success` before accessing `result.data`.
- **No exceptions across module boundaries** — catch inside the module, log it, return an error result object.
- **Iteration** — `for` loops and `.forEach()`. No `for...of` or `for...in` on arrays.
- **Property access** — bracket/dot notation only. No destructuring, no spread, no computed property names.
- **No ES6+ built-ins** — no `Promise`, `Map`, `Set`, `Symbol`, `Object.assign()`, `Array.from()`. `Object.keys()` is OK (ES5.1).

### Framework-Specific Rules (Autox.js + Automate)

- **Dispatcher pattern** — `main.js` is the only entry point. Automate writes the action to `ubot-action.json`; `main.js` dispatches to the correct module. New features must register in the dispatcher.
- **Dual-environment modules** — every module must work in Autox.js (device) and Node.js (test). Detect via `typeof app !== "undefined"`. Provide Node.js stubs for Autox.js APIs (`sleep`, `files`, `toast`, accessibility selectors).
- **UI through `ui-verify.js` only** — never call Autox.js selectors (`id()`, `text()`, `click()`) directly. Use `uiVerify.find()` which checks resource ID first, text fallback second, aborts on both failing.
- **Element map in `ui-elements.js`** — pure data module, no logic. All UI element definitions go here.
- **Automate bridge via `state.json`** — notifications are written as payload objects to `state.json`'s `pendingNotification` field. Automate reads and sends via its native notification blocks.
- **Action file bridge** — Automate writes `{"action":"<name>"}` to `ubot-action.json` before invoking scripts. `config.js` reads this file first, then falls back to engine intent extras.
- **Config bridge** — `config.js` reads action from `ubot-action.json` and user config from `ubot-config.json`. Always access config through `config.js`.

### Testing Rules

- **No test framework** — tests are standalone Node.js scripts. Use the project's hand-rolled `assert(condition, message)` pattern with `passed`/`failed` counters.
- **Test file naming** — older: `autojs/test-<module>.js`, newer: `autojs/tests/<module>.test.js`. Place new tests in `autojs/tests/`.
- **Run individually** — `node autojs/tests/module.test.js`. No test runner, no batch execution config.
- **Node.js stubs, not mocks** — Autox.js APIs are stubbed via the dual-environment IIFE in each module. Tests exercise logic paths, not UI interactions.
- **Temp directories** — use `_test_<name>_tmp/` pattern for filesystem tests. Clean up after. These dirs are gitignored.
- **Exit code** — test scripts must exit with code `1` if any assertion fails (for CI compatibility).
- **Test coverage** — every new module should have a corresponding test file covering success and failure result paths.

### Code Quality & Style Rules

- **No linters or formatters** — conventions enforced by consistency. Match surrounding code style.
- **Module boilerplate** — every module starts with `var logger = require("./log.js");` and `var MODULE_NAME = "module-name";` (matching filename without `.js`).
- **Logging** — always `logger.log("LEVEL", MODULE_NAME, "message")`. Never `console.log()` in production code. Levels: `"INFO"`, `"WARN"`, `"ERROR"`.
- **File naming** — `kebab-case.js` for all source files.
- **Function/variable naming** — `camelCase`. Constants: `UPPER_SNAKE_CASE`.
- **Notification color codes** — Green `#4CAF50` (success), Blue `#2196F3` (info), Amber `#FFC107` (action required), Red `#F44336` (error/alert). Use these exact hex values.
- **No comments unless non-obvious** — code should be self-documenting. Only comment on "why", not "what".

### Development Workflow Rules

- **Commit format** — `feat(story-number): description` (e.g., `feat(4-3): add Uber ride cancellation detection module`).
- **Co-author tag** — all AI-assisted commits include the standard AI co-authorship trailer.
- **Single branch** — all work on `main`. No feature branch workflow.
- **Deployment** — manual file sync: copy `autojs/*.js` to `/sdcard/Scripts/autojs/` on device. Automate flows created via Automate app (see `automate/setup-guide.md`).
- **Specs submodule** — `.project-specs/` contains planning docs. Synced to `docs/` via `scripts/sync-docs.sh`. Never edit synced docs directly.
- **No CI/CD** — no automated build, lint, or deploy pipeline.

### Critical Don't-Miss Rules

- **⚠️ AI agents will default to ES6+ — actively prevent this.** Every function, every variable, every string must be ES5. This is the most common mistake.
- **Never bypass module boundaries** — don't call Autox.js selectors directly (use `ui-verify.js`), don't read action files directly (use `config.js`), don't send notifications directly (use `state.json` payload).
- **`sleep()` is environment-dependent** — blocking on Autox.js, stubbed in Node.js. Always use the dual-environment wrapper, never call `sleep()` unconditionally.
- **File paths differ per environment** — device uses `/sdcard/Scripts/autojs/`, tests use relative paths. Use `config.js` or platform detection for path resolution.
- **State file resilience** — `state.json` may be missing, empty, or corrupted. `state.js` handles graceful initialization; always read/write state through `state.js`.
- **Never commit** — `ubot-config.json`, `state.json`, `.env`, `logs/*.log`, `_test_*_tmp/` are all gitignored. Never add these to version control.
- **New modules must follow the template** — require `log.js`, declare `MODULE_NAME`, use result pattern, export via `module.exports = { fn: fn }`, provide dual-environment support.

---

## Usage Guidelines

**For AI Agents:**

- Read this file before implementing any code
- Follow ALL rules exactly as documented
- When in doubt, prefer the more restrictive option
- Update this file if new patterns emerge

**For Humans:**

- Keep this file lean and focused on agent needs
- Update when technology stack changes
- Review quarterly for outdated rules
- Remove rules that become obvious over time

Last Updated: 2026-04-01
