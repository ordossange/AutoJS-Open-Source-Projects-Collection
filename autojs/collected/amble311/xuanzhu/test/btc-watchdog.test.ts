import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { describe, expect, it } from "vitest";
import {
  evaluateWatchdog,
  markWatchdogFired,
  PROBE_FAILURE_THRESHOLD,
  PROBE_STALE_MIN,
  readWatchdogState,
  recordInspectOk,
  recordProbeResult,
  WATCHDOG_COOLDOWN_MIN,
  writeWatchdogState,
  type WatchdogState,
} from "../src/btc/watchdog";

const T0 = Date.parse("2026-12-09T00:00:00Z");

function fresh(): WatchdogState {
  return { version: 1, probeFailures: 0, lastFiredAt: {}, lastProbeOkAt: new Date(T0).toISOString() };
}

describe("叫醒链路健康兜底", () => {
  it("探测连续失败 3 次才叫醒，2 次不叫", () => {
    let state = fresh();
    state = recordProbeResult(state, false, T0 + 60_000);
    state = recordProbeResult(state, false, T0 + 120_000);
    expect(evaluateWatchdog(state, T0 + 120_000, { expectProbe: true, startedAt: T0 })).toBeNull();

    state = recordProbeResult(state, false, T0 + 180_000);
    expect(state.probeFailures).toBe(PROBE_FAILURE_THRESHOLD);
    const hit = evaluateWatchdog(state, T0 + 180_000, { expectProbe: true, startedAt: T0 });
    expect(hit?.kind).toBe("probe_failures");
    expect(hit?.note).toContain("连续失败");
  });

  it("成功一次把失败计数归零", () => {
    let state = fresh();
    state = recordProbeResult(state, false, T0 + 60_000);
    state = recordProbeResult(state, false, T0 + 120_000);
    state = recordProbeResult(state, true, T0 + 180_000);
    expect(state.probeFailures).toBe(0);
  });

  it("有指标条件却长时间探测不成功 → probe_stale；没有条件时不判", () => {
    const stale = T0 + PROBE_STALE_MIN * 60_000 + 1_000;
    const state = fresh();

    expect(evaluateWatchdog(state, stale, { expectProbe: false, startedAt: T0 })).toBeNull();
    const hit = evaluateWatchdog(state, stale, { expectProbe: true, startedAt: T0 });
    expect(hit?.kind).toBe("probe_stale");
  });

  it("刚启动时不会因为「还没有成功探测」被叫醒", () => {
    const state: WatchdogState = { version: 1, probeFailures: 0, lastFiredAt: {} };
    const soon = T0 + 5 * 60_000;
    expect(evaluateWatchdog(state, soon, { expectProbe: true, startedAt: T0 })).toBeNull();
  });

  it("8 小时没有成功巡检 → inspect_silent", () => {
    const state = recordInspectOk(fresh(), T0);
    const before = evaluateWatchdog(state, T0 + 7 * 3_600_000, { expectProbe: false, startedAt: T0 });
    expect(before).toBeNull();

    const hit = evaluateWatchdog(state, T0 + 8 * 3_600_000, {
      expectProbe: false,
      startedAt: T0,
    });
    expect(hit?.kind).toBe("inspect_silent");
  });

  it("队列里有待执行计划时，8 小时静默不算故障", () => {
    const state = recordInspectOk(fresh(), T0);
    const at = T0 + 9 * 3_600_000;
    expect(
      evaluateWatchdog(state, at, { expectProbe: false, startedAt: T0, hasPendingSchedule: true }),
    ).toBeNull();
    expect(
      evaluateWatchdog(state, at, { expectProbe: false, startedAt: T0, hasPendingSchedule: false })
        ?.kind,
    ).toBe("inspect_silent");
  });

  it("叫醒后 60 分钟内不重复（按尝试记冷却，避免坏链路每分钟重试）", () => {
    let state = fresh();
    state = recordProbeResult(state, false, T0 + 60_000);
    state = recordProbeResult(state, false, T0 + 120_000);
    state = recordProbeResult(state, false, T0 + 180_000);
    state = markWatchdogFired(state, "probe_failures", T0 + 180_000);
    expect(
      evaluateWatchdog(state, T0 + 180_000 + (WATCHDOG_COOLDOWN_MIN - 1) * 60_000, {
        expectProbe: true,
        startedAt: T0,
      }),
    ).toBeNull();
    expect(
      evaluateWatchdog(state, T0 + 180_000 + WATCHDOG_COOLDOWN_MIN * 60_000, {
        expectProbe: true,
        startedAt: T0,
      })?.kind,
    ).toBe("probe_failures");
  });

  it("状态文件读写：坏文件当空状态，能落盘读回", () => {
    const home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-btc-watchdog-"));
    try {
      expect(readWatchdogState(home).probeFailures).toBe(0);

      fs.mkdirSync(path.join(home, "run"), { recursive: true });
      fs.writeFileSync(path.join(home, "run", "watchdog.json"), "null", "utf8");
      expect(readWatchdogState(home).probeFailures).toBe(0);

      const state = recordProbeResult(recordInspectOk(fresh(), T0), false, T0 + 1_000);
      writeWatchdogState(home, state);
      const back = readWatchdogState(home);
      expect(back.probeFailures).toBe(1);
      expect(back.lastInspectOkAt).toBe(new Date(T0).toISOString());
    } finally {
      fs.rmSync(home, { recursive: true, force: true });
    }
  });
});
