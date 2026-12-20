# Quick Start - IntervalManager

This guide gets a managed interval running in about 2 minutes.

---

## 1) Create a manager

### Standalone usage

```js
import { IntervalManager } from "/vendor/m7-js-lib-interval/src/IntervalManager.js";

const manager = new IntervalManager({
  pauseWhenHidden: true,
  pauseWhenOffline: true,
  backoffCapMs: 60_000,
});
```

### m7-lib integration usage

```js
import { lib, init as initLib } from "/vendor/m7-js-lib/src/index.js";
import installInterval from "/vendor/m7-js-lib-interval/src/install.js";

initLib();

const { instance: manager } = installInterval(lib, {
  managerOptions: {
    pauseWhenHidden: true,
    pauseWhenOffline: true,
  },
});
```

---

## 2) Register and start an interval

```js
manager.register({
  name: "clock",
  everyMs: 1000,
  runWhenHidden: false,
  fn: (ctx) => {
    console.log(`Tick #${ctx.runs} @ ${new Date().toLocaleTimeString()}`);

    if (ctx.runs >= 8) {
      ctx.cancel("demo-finished");
    }
  },
});

manager.start("clock");
```

---

## 3) Control examples

```js
manager.pause("clock");
manager.resume("clock");
manager.runNow("clock");
manager.step("clock", "debug-step");
```

Workspace example:

```js
manager.register({
  name: "counter",
  everyMs: 2500,
  workspace: { value: 0 },
  fn: (ctx) => {
    ctx.workspace.value += 1;
    console.log(ctx.workspace.value);
    if (ctx.workspace.value >= 5) ctx.cancel();
  },
});
```

Backoff example:

```js
manager.register({
  name: "risky-task",
  everyMs: 3000,
  errorPolicy: "backoff",
  fn: async () => {
    if (Math.random() > 0.6) throw new Error("Random failure");
    console.log("Task succeeded");
  },
});
```

---

## 4) Cleanup

```js
manager.cancel("clock");
manager.stopAll();
manager.dispose();
```

---

## Next docs

* Installation details -> [`INSTALLATION.md`](./INSTALLATION.md)
* Examples library -> [`EXAMPLES_LIBRARY.md`](./EXAMPLES_LIBRARY.md)
* API index -> [`../api/INDEX.md`](../api/INDEX.md)
