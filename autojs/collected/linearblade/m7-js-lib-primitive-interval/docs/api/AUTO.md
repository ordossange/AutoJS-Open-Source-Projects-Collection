# Integration Reference (`install.js` + `auto.js`)

Interval primitive exposes two m7 integration entry points:

* `install.js` (recommended): explicit installer for a concrete `lib` instance
* `auto.js` (compatibility): global-lib shim for legacy/browser-global setups

If you are using the scheduler standalone, you do not need either file; import `IntervalManager` directly.

---

## Recommended: `install.js`

`install(lib, opts?)` is the canonical integration API.

```js
import { lib, init as initLib } from "/vendor/m7-js-lib/src/index.js";
import installInterval from "/vendor/m7-js-lib-interval/src/install.js";

initLib();

const result = installInterval(lib, {
  managerOptions: {
    pauseWhenHidden: true,
    pauseWhenOffline: true,
  },
});

const manager = result.instance || lib.service.get("primitive.interval");
```

### What installer registers

* Namespace: `lib.primitive.interval`
* Constructors:
  * `Manager` / `Interval`
  * `IntervalManager` / `ManagedInterval`
* Service (when available): `primitive.interval`
* Namespace instance (when available): `lib.primitive.interval.instance`

### Installer options

* `instance`: custom IntervalManager-compatible instance
* `force`: replace an existing valid service instance
* `managerOptions`: options used when creating a manager
* `start`: call `instance.start()` after install

---

## `auto.js` shim behavior

`auto.js` now delegates to `install.js`:

* If `globalThis.lib` is present -> calls `install(lib)`
* If global `lib` is missing -> warns and no-ops

This is intentional for v1/module setups where `lib` is local/imported and not global.

```html
<!-- Legacy/global flow -->
<script src="/lib/m7-lib.min.js"></script>
<script type="module" src="/lib/interval/auto.js"></script>
```

In module apps, prefer explicit `install(lib, ...)` and skip the shim.

---

## Start behavior

Neither `install.js` nor `auto.js` starts any registered tasks by default.

`start: true` only calls `instance.start()` (start all existing intervals on that manager).

You still register and start your own intervals explicitly:

```js
manager.register({
  name: "poll",
  everyMs: 5000,
  fn: async () => {},
});

manager.start("poll");
```

---

## Troubleshooting

| Symptom | Likely cause | Fix |
| --- | --- | --- |
| `install(lib) requires an m7-lib instance object` | invalid/non-object `lib` passed | pass the real m7-lib instance |
| `install(lib) requires lib.hash.set` | incomplete m7-lib build | include hash registry support |
| `opts.instance must be an IntervalManager-compatible instance` | invalid custom instance override | pass a valid manager instance (or omit `instance`) |
| `auto.js: global lib not found; skipping auto-install.` | shim loaded without global `lib` | use explicit `install(lib, ...)` |

---

## Notes

* `auto.js` is compatibility wiring, not the primary integration API.
* `install.js` is for m7-lib wiring and is optional in standalone usage.
* Integration wiring does not change interval runtime semantics.

---

## Related docs

* Installation -> [`../usage/INSTALLATION.md`](../usage/INSTALLATION.md)
* Quick start -> [`../usage/QUICKSTART.md`](../usage/QUICKSTART.md)
* API index -> [`INDEX.md`](./INDEX.md)
