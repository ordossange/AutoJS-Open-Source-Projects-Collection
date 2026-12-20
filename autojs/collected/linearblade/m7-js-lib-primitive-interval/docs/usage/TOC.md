# Table of Contents - IntervalManager Usage

Main navigation for usage docs under `docs/usage/`.

---

## Getting Started

* **[Quick Start](QUICKSTART.md)**  
  First manager, first interval, lifecycle controls.

* **[Installation](INSTALLATION.md)**  
  `install.js` (recommended), `auto.js` shim, standalone mode.

* **[Why not set interval?](../WHY_NOT_SETINTERVAL.md)**  
  Context and design rationale.

---

## Examples

* **[Examples Library](EXAMPLES_LIBRARY.md)**  
  Copy-paste patterns (polling, presence, adaptive schedules, etc.).

---

## API Surface Summary

### Manager options (`new IntervalManager(opts?)`)

| Option | Type | Default | Description |
| --- | --- | --- | --- |
| `autoRemove` | boolean | `true` | Remove cancelled intervals from registry |
| `pauseWhenHidden` | boolean | `true` | Auto-pause when environment is hidden |
| `pauseWhenOffline` | boolean | `true` | Auto-pause when environment is offline |
| `backoffCapMs` | number | `60000` | Max delay cap for `errorPolicy: "backoff"` |
| `warnOnDestroyError` | boolean | `true` | Emit destructor warnings to console |
| `onEvent` | function | `null` | Telemetry callback |
| `clock` | object | native | Custom time/scheduler adapter |
| `environment` | object | `{}` | Initial `visible/online/suspended` state |

### Interval config (`manager.register(config)`)

| Field | Type | Default | Description |
| --- | --- | --- | --- |
| `name` | string | generated | Interval key used for lookup/control |
| `everyMs` | number | `1000` | Base period (clamped to >= `1`) |
| `fn` | function | required | Tick callback |
| `maxRuns` | number | `0` | Max runs (`0` = unlimited) |
| `priority` | string | `"normal"` | Priority hint |
| `overlapPolicy` | string | `"coalesce"` | `skip` / `coalesce` / `queue` |
| `maxQueue` | number/null | `100` | Queue cap in `queue` mode |
| `queueErrorPolicy` | string | `"clear"` | Queue handling on errors |
| `errorPolicy` | string | `"continue"` | `continue` / `pause` / `cancel` / `backoff` |
| `workspace` | object | `{}` | Mutable per-interval state |
| `runWhenHidden` | boolean | `false` | Override hidden gating |
| `runWhenOffline` | boolean | `false` | Override offline gating |
| `onConstruct` | function | `null` | One-time setup hook |
| `constructErrorPolicy` | string | `"pause"` | `pause` / `retry` / `cancel` |
| `onDestroy` | function | `null` | One-time teardown hook |
| `warnOnDestroyError` | boolean | manager default | Per-interval warning override |

---

## Related

* API index -> [`../api/INDEX.md`](../api/INDEX.md)
* AI disclosure -> [`../AI_DISCLOSURE.md`](../AI_DISCLOSURE.md)
* Use policy -> [`../USE_POLICY.md`](../USE_POLICY.md)
