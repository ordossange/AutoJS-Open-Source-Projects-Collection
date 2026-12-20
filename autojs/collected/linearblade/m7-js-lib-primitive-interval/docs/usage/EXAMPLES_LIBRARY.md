# Examples Library - IntervalManager

Practical patterns for `IntervalManager` and `ManagedInterval`.

Assume you already created a manager:

```js
import { IntervalManager } from "/vendor/m7-js-lib-interval/src/IntervalManager.js";

const manager = new IntervalManager({
  pauseWhenHidden: true,
  pauseWhenOffline: true,
  autoRemove: true,
});
```

---

## 1) API polling with backoff

```js
manager.register({
  name: "fetch-user-balance",
  everyMs: 30_000,
  errorPolicy: "backoff",
  workspace: { consecutiveFailures: 0 },
  fn: async (ctx) => {
    const response = await fetch("/api/user/balance", { credentials: "include" });
    if (!response.ok) {
      ctx.workspace.consecutiveFailures += 1;
      throw new Error(`HTTP ${response.status}`);
    }

    const data = await response.json();
    ctx.workspace.consecutiveFailures = 0;
    console.log("balance", data.balance);
  },
});

manager.start("fetch-user-balance");
```

---

## 2) Presence heartbeat (foreground only)

```js
manager.register({
  name: "user-presence",
  everyMs: 60_000,
  runWhenHidden: false,
  runWhenOffline: false,
  fn: (ctx) => {
    fetch("/api/heartbeat", {
      method: "POST",
      keepalive: true,
      body: JSON.stringify({ ts: ctx.now }),
    }).catch(() => {});
  },
});

manager.start("user-presence");
```

---

## 3) Idle detector + cancel

```js
manager.register({
  name: "idle-detector",
  everyMs: 15_000,
  workspace: { lastActivity: Date.now() },
  fn: (ctx) => {
    const idleMs = ctx.now - ctx.workspace.lastActivity;
    if (idleMs > 5 * 60 * 1000) {
      ctx.cancel("idle-timeout");
    }
  },
});

function updateActivity() {
  const interval = manager.get("idle-detector");
  if (interval) interval.workspace.lastActivity = Date.now();
}

["mousemove", "keydown", "scroll", "touchstart"].forEach((evt) => {
  document.addEventListener(evt, updateActivity, { passive: true });
});

manager.start("idle-detector");
```

---

## 4) Queue-mode worker

```js
const jobs = [];

manager.register({
  name: "job-worker",
  everyMs: 1_000,
  overlapPolicy: "queue",
  maxQueue: 50,
  queueErrorPolicy: "dropOne",
  fn: async () => {
    const job = jobs.shift();
    if (!job) return;
    await job();
  },
});

manager.start("job-worker");

jobs.push(async () => {
  console.log("process job A");
});
```

---

## 5) One-shot delayed action

```js
manager.register({
  name: "welcome-notification",
  everyMs: 8_000,
  maxRuns: 1,
  fn: () => {
    console.log("welcome");
  },
});

manager.start("welcome-notification");
```

---

## 6) Adaptive rescheduling

```js
manager.register({
  name: "adaptive-price-check",
  everyMs: 60_000,
  fn: (ctx) => {
    const volatility = Math.random();

    if (volatility > 0.8) {
      ctx.reschedule(15_000);
    } else if (volatility < 0.2) {
      ctx.reschedule(120_000);
    }
  },
});

manager.start("adaptive-price-check");
```

---

## Related docs

- [`QUICKSTART.md`](./QUICKSTART.md)
- [`INSTALLATION.md`](./INSTALLATION.md)
- [`../api/INDEX.md`](../api/INDEX.md)
