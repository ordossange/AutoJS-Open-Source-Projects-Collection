# Installation - IntervalManager

IntervalManager is currently distributed as plain JavaScript source files (not yet published to npm).

There are three supported setup modes:

1. Recommended: explicit `install.js` wiring with an m7 `lib` instance
2. Compatibility: `auto.js` global shim
3. Standalone: direct `IntervalManager` imports (no m7-lib integration)

---

## Prerequisites

* m7-lib v0.98+ (required only for `install.js` / `auto.js` integration)
* Modern browser or runtime with ES module support

---

## Option A - Recommended (`install.js`)

Use this in module apps where you already have a concrete `lib` instance:

```js
import { lib, init as initLib } from "/vendor/m7-js-lib/src/index.js";
import installInterval from "/vendor/m7-js-lib-interval/src/install.js";

initLib();

const result = installInterval(lib, {
  managerOptions: {
    pauseWhenHidden: true,
    pauseWhenOffline: true,
    backoffCapMs: 60_000,
    warnOnDestroyError: true,
  },
});

const manager =
  result.instance ||
  (lib.service && typeof lib.service.get === "function"
    ? lib.service.get("primitive.interval")
    : null);
```

Installer behavior:

* Namespace registration: `lib.primitive.interval`
  * `Manager`, `Interval`, `IntervalManager`, `ManagedInterval`
* Service registration (when available): `primitive.interval`

Optional installer flags:

* `instance`: provide a custom manager-like instance
* `force`: replace any existing valid service instance
* `managerOptions`: options used when creating a new `IntervalManager`
* `start`: call `instance.start()` during install

---

## Option B - Compatibility shim (`auto.js`)

`auto.js` is for legacy/global setups:

```html
<script src="/lib/m7-lib.min.js"></script>
<script type="module" src="/lib/interval/auto.js"></script>
```

Behavior:

* If `globalThis.lib` exists, `auto.js` delegates to `install(lib)`
* If global `lib` is missing, it warns and no-ops

In modern module apps, prefer explicit `install.js`.

---

## Option C - Standalone (no m7-lib)

```js
import { IntervalManager } from "/vendor/m7-js-lib-interval/src/IntervalManager.js";

const manager = new IntervalManager({
  pauseWhenHidden: true,
  pauseWhenOffline: true,
});
```

This mode does not require m7-lib.

---

## Troubleshooting

| Symptom | Likely cause | Fix |
| --- | --- | --- |
| `install(lib) requires an m7-lib instance object` | invalid `lib` argument | pass the real m7-lib instance |
| `install(lib) requires lib.hash.set` | incomplete m7-lib build | include hash registry support |
| `opts.instance must be an IntervalManager-compatible instance` | invalid installer instance override | pass a real manager instance (or remove `instance`) |
| `auto.js: global lib not found; skipping auto-install.` | using shim in non-global module setup | call `install(lib, ...)` directly |

---

## Related Docs

* **Quick Start** -> [`QUICKSTART.md`](./QUICKSTART.md)
* **Examples** -> [`EXAMPLES_LIBRARY.md`](./EXAMPLES_LIBRARY.md)
* **API Index** -> [`../api/INDEX.md`](../api/INDEX.md)
