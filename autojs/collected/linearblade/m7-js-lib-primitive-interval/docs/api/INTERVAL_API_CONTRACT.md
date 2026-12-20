# Interval API Contract (m7-js-lib-interval)

This document defines the public behavior contract for integration, tooling, and LLM usage.

Anything not explicitly specified here should be treated as undefined behavior.

---

## Scope

Public contract covers:

- `IntervalManager` runtime API
- `ManagedInterval` runtime API
- m7 integration entrypoints (`install.js`, `auto.js` shim)

---

## Runtime model

### Interval lifecycle states

- `running`
- `paused`
- `cancelled` (terminal)

### Manager environment state

- `visible: boolean`
- `online: boolean`
- `suspended: boolean`

### Policies

- Overlap policy: `skip`, `coalesce`, `queue`
- Error policy: `continue`, `pause`, `cancel`, `backoff`
- Queue error policy: `clear`, `preserve`, `cap`, `dropOne`

---

## Module endpoints

### `src/IntervalManager.js`

Exports:

- named `IntervalManager`
- default `IntervalManager`

### `src/ManagedInterval.js`

Exports:

- named `ManagedInterval`
- named `QUEUE_ERROR_POLICIES`
- default `ManagedInterval`

### `src/install.js`

Exports:

- named `install`
- named `IntervalManager`, `ManagedInterval`, `SERVICE_ID`
- default `install`

### `src/auto.js`

Exports:

- named `interval` (namespace object)
- named `intervalManager` (installed instance or `null`)
- named `IntervalManager`, `ManagedInterval`, `install`
- default `interval`

---

## Integration contract

### Service id

`SERVICE_ID === "primitive.interval"`

### `install(lib, opts?)`

Preconditions:

- `lib` must be an object
- `lib.hash.set` must exist and be a function

Failure behavior:

- throws on invalid `lib`
- throws when `lib.hash.set` missing
- throws when `opts.instance` is provided but not IntervalManager-compatible

Namespace registration (always):

- writes namespace at `lib.hash.set(lib, "primitive.interval", namespace)`
- namespace includes:
  - `Manager`, `Interval`
  - `IntervalManager`, `ManagedInterval`

Service registration (conditional):

- if `lib.service.set` exists, installer sets service `"primitive.interval"`.
- if `lib.service.get` exists and returns a manager-compatible instance, installer reuses it unless `opts.force === true`.
- otherwise installer uses valid `opts.instance` or creates `new IntervalManager(opts.managerOptions || {})`.
- when service is installed, namespace includes `namespace.instance`.

Start option:

- `opts.start === true` calls `instance.start()` after install (if instance exists)

Return shape:

```js
{
  namespace: Object,
  instance: IntervalManagerLike | null,
  installedService: boolean
}
```

Defaults:

- installer does not start intervals by default

### `auto.js` shim

Behavior:

- resolves host from `globalThis`, then `window`, then `global`
- if `host.lib` exists: calls `install(host.lib, {})`
- if missing: warns once (`console.warn`) and no-ops

Compatibility intent:

- legacy/global convenience only
- modern/module usage should prefer explicit `install(lib, opts)`

---

## IntervalManager contract

### Construction

`new IntervalManager(opts?)` accepts:

- `autoRemove` (default `true`)
- `pauseWhenHidden` (default `true`)
- `pauseWhenOffline` (default `true`)
- `backoffCapMs` (effective default cap `60000`)
- `warnOnDestroyError` (default `true`)
- `onEvent` (`null` by default)
- `clock` (optional `{ now, setTimeout, clearTimeout }`)
- `environment` (initial overrides)

### Registration and lookup

- `register(config)` requires `config.name` and `config.fn`
- registering same name cancels existing interval with reason `"replaced"`
- `has`, `get`, `list`, `snapshot` provide registry introspection

### Lifecycle methods

- `start(name?)`, `resume(name?)`, `pause(name?)`, `cancel(name?)`
- `stopAll()` cancels all with reason `"stopAll"`
- `dispose()` cancels all with reason `"dispose"`, clears registry, permanently disables mutating/control APIs

Post-dispose behavior:

- mutating/control APIs throw
- lookup/introspection APIs remain callable on empty registry

### Execution and signaling

- `runNow(name, payload?)` delegates to interval run-now behavior
- `step(name, reason?)` delegates to interval step behavior
- `signal(name, type, payload?)`
- `signalAll(type, payload?)`
- `setWorkspace(name, workspace)` throws if workspace is not an object

### Environment policy

`updateEnvironment({ visible?, online?, suspended? })` applies policy in this order:

1. suspended hard stop
2. hidden policy
3. offline policy

Resumes occur only when current environment allows execution.

### Telemetry

`onEvent(event)` receives structured events.

Telemetry handler failures are swallowed and must not break runtime behavior.

---

## ManagedInterval contract

### Configuration

Required in manager registration:

- `name` (string)
- `fn(ctx)` (function)

Core defaults:

- `everyMs`: default `1000`, clamped to `>= 1`
- `maxRuns`: default `0` (unlimited)
- `priority`: default `"normal"`
- `overlapPolicy`: default `"coalesce"`
- `errorPolicy`: default `"continue"`
- `queueErrorPolicy`: default `"clear"`
- `maxQueue`: default `100`
- `runWhenHidden`: default `false`
- `runWhenOffline`: default `false`
- `constructErrorPolicy`: default `"pause"`

### Lifecycle

- `start(reason?)`
- `pause(reason?)`
- `cancel(reason?)`
- `reset()`

Reset invariants:

- if inflight, reset is deferred until finalize
- reset never clears inflight state mid-execution

### Execution methods

- `runNow(payload?, reason?)`
- `step(reason?)`
- `reschedule(inMs)`
- `signal(type, payload?)`

Execution invariants:

- non-overlap enforced by overlap policy
- environment gating is respected
- `runNow` runs count toward `runs`/`maxRuns` when execution occurs

### Hooks

- `onConstruct(ctx)` runs once per lifecycle before first callback run
- async construct completion re-checks lifecycle before invoking `fn`
- `onDestroy(ctx, reason)` runs during cancellation and cannot block cancellation

### Introspection

- `snapshot()` returns serializable runtime state
- `isRunnable()` returns whether interval can execute or accept additional work

### Callback context

`fn(ctx)` receives identity/timing/counters/metadata/workspace and control helpers (`start`, `pause`, `cancel`, `runNow`, `reschedule`, `signal`).

### Decision return object

`fn(ctx)` may return:

- `{ action: "pause" }`
- `{ action: "cancel" }`
- `{ action: "reschedule", inMs: number }`
- `{ action: "continue" }` (or unknown action => no-op)

---

## Cross-cutting invariants

- Integration wiring does not auto-register or auto-start user intervals.
- Environment policy is reapplied after manager start/resume flows.
- Telemetry/logging failures never crash scheduler runtime.
- Cancel and dispose paths are idempotent.

