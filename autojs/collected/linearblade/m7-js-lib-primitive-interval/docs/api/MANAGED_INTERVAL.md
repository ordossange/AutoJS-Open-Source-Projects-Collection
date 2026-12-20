# ManagedInterval API Reference

`ManagedInterval` is the execution engine for one scheduled task.

Source of truth: `src/ManagedInterval.js`.

---

## Creation

Typical usage is through manager registration:

```js
const interval = manager.register({
  name: "heartbeat",
  everyMs: 5000,
  fn: (ctx) => {
    // work
  },
});
```

Advanced/direct usage:

```js
import { ManagedInterval } from "/vendor/m7-js-lib-interval/src/ManagedInterval.js";

const interval = new ManagedInterval(manager, config);
```

---

## Configuration (`config`)

### Required (manager.register path)

| Field | Type | Notes |
| --- | --- | --- |
| `name` | string | Required by `manager.register`. |
| `fn` | function | Tick callback; sync or async. |

### Optional

| Field | Type | Default | Notes |
| --- | --- | --- | --- |
| `name` | string | generated (direct constructor only) | Manager registration still requires name. |
| `everyMs` | number | `1000` | Clamped to `>= 1`. |
| `maxRuns` | number | `0` | `0` means unlimited. |
| `priority` | `'low' \| 'normal' \| 'high'` | `'normal'` | Priority hint only. |
| `overlapPolicy` | `'skip' \| 'coalesce' \| 'queue'` | `'coalesce'` | Inflight overlap handling. |
| `maxQueue` | `number \| null \| undefined` | `100` | Queue mode cap; `0` or `Infinity` means unbounded. |
| `queueErrorPolicy` | `'clear' \| 'preserve' \| 'cap' \| 'dropOne'` | `'clear'` | Queue error behavior in `queue` mode. |
| `errorPolicy` | `'continue' \| 'pause' \| 'cancel' \| 'backoff'` | `'continue'` | Callback error handling. |
| `workspace` | object | `{}` | Mutable per-interval state exposed as `ctx.workspace`. |
| `runWhenHidden` | boolean | `false` | Override hidden gating. |
| `runWhenOffline` | boolean | `false` | Override offline gating. |
| `onConstruct` | function | `null` | One-time init hook; sync or async. |
| `constructErrorPolicy` | `'pause' \| 'retry' \| 'cancel'` | `'pause'` | `onConstruct` failure policy. |
| `onDestroy` | function | `null` | Teardown hook on cancel; sync or async. |
| `warnOnDestroyError` | boolean | manager default (`true`) | Per-interval override for destructor warnings. |

---

## Lifecycle

### `interval.start(reason?)`

Starts/resumes scheduling if allowed.

- No-op if cancelled or manager disposed.
- No-op when environment policy blocks execution.
- Idempotent while already running.

### `interval.pause(reason?)`

Pauses scheduling.

- Clears next timer.
- Keeps state/config for later resume.

### `interval.cancel(reason?)`

Terminal stop.

- Idempotent.
- Runs `onDestroy(ctx, reason)` at most once.
- Clears timers and triggers manager auto-remove logic (if enabled).

### `interval.reset()`

Resets runtime state without making the interval cancelled.

Resets:

- counters/timestamps (`runs`, `startedAt`, `lastRunAt`, `nextRunAt`)
- execution/meta (`lastError`, `lastSignal`, `lastReason`)
- overlap/backoff (`pending`, `queueCount`, `backoffMs`)
- constructor/step markers (`_hasConstructRun`, `_stepOnce`)

Concurrency behavior:

- If idle: reset applies immediately.
- If inflight: reset is deferred until finalize, avoiding overlap violations.

If currently running and not gated, reset schedules next tick ASAP.

---

## Execution control

### `interval.runNow(payload?, reason?)`

Requests an immediate run attempt.

Behavior:

- Obeys environment gating (no forced execution while blocked).
- If paused/not running, it transitions to running and schedules ASAP.
- If inflight, applies `overlapPolicy` (`skip`, `coalesce`, `queue`).
- Executed run counts toward `runs`/`maxRuns`.

`payload` is currently accepted but unused by runtime.

### `interval.step(reason?)`

Attempts one run and then pauses.

Behavior:

- Obeys environment gating.
- If inflight, sets deferred step pause instead of starting concurrent work.
- In `queue` mode, consumes one queued unit before stepping.
- In `coalesce` mode, consumes pending before stepping.

### `interval.reschedule(inMs)`

Applies one-shot delay override for next scheduling decision.

- Ignored for invalid or negative values.
- If running and not inflight, runtime re-schedules promptly to apply override.

---

## Signals

### `interval.signal(type, payload?)`

Stores the signal and optionally emits telemetry.

Built-in control signals handled by runtime:

- `pause`
- `cancel`
- `start`
- `resume`
- `reset`
- `runNow`

Signal handling occurs before callback execution in tick flow.

---

## Introspection

### `interval.snapshot() -> object`

Serializable state snapshot including:

- identity/config hints (`name`, `everyMs`, `maxRuns`, `overlapPolicy`, `errorPolicy`, `priority`)
- lifecycle (`status`, `runs`, `startedAt`, `lastRunAt`, `nextRunAt`)
- execution/meta (`inflight`, `pending`, `lastReason`, `lastError`, `lastSignal`)
- one-shot delay (`backoffMs`)

### `interval.isRunnable() -> boolean`

Returns whether interval is currently eligible to run or accept additional work.

Checks include lifecycle status, environment gates, manager suspension, max-runs, and overlap policy.

---

## Callback context (`fn(ctx)`) 

### Core fields

- `ctx.name`
- `ctx.now`
- `ctx.startedAt`
- `ctx.lastRunAt`
- `ctx.nextRunAt`
- `ctx.runs`
- `ctx.maxRuns`
- `ctx.reason`
- `ctx.lastReason`
- `ctx.lastError`
- `ctx.lastSignal`
- `ctx.workspace`
- `ctx.runWhenHidden`
- `ctx.runWhenOffline`

### Config hints

- `ctx.everyMs`
- `ctx.overlapPolicy`
- `ctx.errorPolicy`
- `ctx.priority`

### Control helpers

- `ctx.start(reason?)`
- `ctx.pause(reason?)`
- `ctx.cancel(reason?)`
- `ctx.runNow(payload?, reason?)`
- `ctx.reschedule(inMs)`
- `ctx.signal(type, payload?)`

---

## Decision return contract

`fn(ctx)` may return (or resolve to):

- `{ action: "pause" }`
- `{ action: "cancel" }`
- `{ action: "reschedule", inMs: number }`
- `{ action: "continue" }` (or unknown action -> no-op)

---

## Error and backoff behavior

When `fn(ctx)` throws/rejects:

- `continue` -> keep running
- `pause` -> pause interval
- `cancel` -> cancel interval
- `backoff` -> exponential delay growth

Backoff cap comes from manager option `backoffCapMs` (effective default cap: `60000`).

Queue-specific error handling (`overlapPolicy: "queue"`):

- `clear` -> drop queue
- `preserve` -> keep queue
- `cap` -> clamp queue to one
- `dropOne` -> decrement queue by one

---

## Lifecycle hooks

### `onConstruct(ctx)`

Runs once per lifecycle before first callback execution.

- Supports async.
- Runtime re-checks lifecycle before calling `fn` after async construct completes.
- Failure handling uses `constructErrorPolicy`.

### `onDestroy(ctx, reason)`

Runs on cancellation.

- Supports async.
- Hook failures never prevent cancellation.
- Console warnings are controlled by `warnOnDestroyError` (interval override or manager default).

---

## Related docs

- [`INTERVAL_MANAGER.md`](./INTERVAL_MANAGER.md)
- [`INTERVAL_API_CONTRACT.md`](./INTERVAL_API_CONTRACT.md)
- [`../usage/EXAMPLES_LIBRARY.md`](../usage/EXAMPLES_LIBRARY.md)
