# IntervalManager API Reference

`IntervalManager` is the registry/control plane for `ManagedInterval` instances.

Source of truth: `src/IntervalManager.js`.

---

## Construction

```js
import { IntervalManager } from "/vendor/m7-js-lib-interval/src/IntervalManager.js";

const manager = new IntervalManager(opts);
```

### Constructor options

| Option | Type | Default | Notes |
| --- | --- | --- | --- |
| `autoRemove` | boolean | `true` | Remove cancelled intervals from registry. |
| `pauseWhenHidden` | boolean | `true` | Pause intervals when `environment.visible === false` unless interval overrides with `runWhenHidden`. |
| `pauseWhenOffline` | boolean | `true` | Pause intervals when `environment.online === false` unless interval overrides with `runWhenOffline`. |
| `backoffCapMs` | number | `60000` effective cap | Used by interval `errorPolicy: "backoff"`; invalid values fall back to 60s cap. |
| `warnOnDestroyError` | boolean | `true` | Default warning behavior for interval `onDestroy` failures. |
| `onEvent` | function or `null` | `null` | Telemetry callback; errors are swallowed. |
| `clock` | object or `null` | native timers/clock | Optional `{ now, setTimeout, clearTimeout }` adapter. |
| `environment` | object | `{}` | Initial values merged into `{ visible: true, online: true, suspended: false }`. |

---

## Registration and lookup

### `manager.register(config) -> ManagedInterval`

Creates a new interval.

Required config:

- `name` (non-empty string)
- `fn` (function)

Behavior:

- Replaces an existing interval with the same name by calling `existing.cancel("replaced")`.
- Does not auto-start the new interval.

### `manager.has(name) -> boolean`

Returns whether a named interval exists.

### `manager.get(name) -> ManagedInterval | null`

Returns a named interval or `null`.

### `manager.list() -> string[]`

Returns all registered names.

### `manager.snapshot(name?) -> object | null`

- With `name`: returns one serializable snapshot or `null`.
- Without `name`: returns an object keyed by interval name.

---

## Lifecycle control

All lifecycle methods below accept optional `name`.

- With `name`: acts on one interval and returns `ManagedInterval | null`.
- Without `name`: acts on all intervals and returns `ManagedInterval[]`.

### `manager.start(name?)`

Starts interval(s), then immediately applies environment policy.

### `manager.resume(name?)`

Alias behavior for start/resume path, then environment policy is applied.

### `manager.pause(name?)`

Pauses interval(s) without removing configuration.

### `manager.cancel(name?)`

Cancels interval(s) permanently.

### `manager.stopAll() -> ManagedInterval[]`

Cancels all intervals with reason `"stopAll"`. Manager remains usable.

### `manager.dispose() -> void`

- Cancels all intervals with reason `"dispose"`
- Clears the registry
- Permanently marks manager disposed

After dispose:

- Mutating/control methods throw (`register`, `start`, `pause`, `resume`, `cancel`, `runNow`, `step`, `signal`, `signalAll`, `setWorkspace`, `stopAll`, `updateEnvironment`).
- Lookup/introspection methods remain callable (`has`, `get`, `list`, `snapshot`) and operate on the cleared registry.

---

## Execution and signaling

### `manager.runNow(name, payload?) -> ManagedInterval | null`

Delegates to `interval.runNow(payload, "runNow")`.

Notes:

- Obeys environment gating and overlap policy through interval runtime.
- If execution occurs, it counts as a normal run.
- `payload` is currently accepted but not consumed by runtime logic.

### `manager.step(name, reason?) -> ManagedInterval | null`

Delegates to `interval.step(reason)`.

Notes:

- Attempts a single run and then pauses.
- Obeys environment gating.
- Does not force overlap violations.

### `manager.signal(name, type, payload?) -> ManagedInterval | null`

Sends a signal to one interval.

### `manager.signalAll(type, payload?) -> ManagedInterval[]`

Broadcasts a signal to all intervals.

### `manager.setWorkspace(name, workspace) -> ManagedInterval | null`

Replaces interval workspace.

- Throws `TypeError` if `workspace` is not an object.

---

## Environment management

### `manager.updateEnvironment({ visible?, online?, suspended? }) -> void`

Updates manager environment and applies policy only when values actually change.

Policy order in runtime:

1. `suspended` (hard pause)
2. visibility policy (`pauseWhenHidden`)
3. offline policy (`pauseWhenOffline`)

Intervals can opt out per interval via `runWhenHidden` and `runWhenOffline`.

---

## Telemetry (`onEvent`)

When provided, `onEvent(event)` receives structured events including:

- `register`
- `start`, `pause`, `resume`, `cancel`
- `runNow`, `step`, `signal`, `workspace`
- `environment`
- `error`, `maxRuns`, `remove`, `dispose`

Telemetry handler exceptions are intentionally swallowed.

---

## Related docs

- [`MANAGED_INTERVAL.md`](./MANAGED_INTERVAL.md)
- [`INTERVAL_API_CONTRACT.md`](./INTERVAL_API_CONTRACT.md)
- [`../usage/EXAMPLES_LIBRARY.md`](../usage/EXAMPLES_LIBRARY.md)
