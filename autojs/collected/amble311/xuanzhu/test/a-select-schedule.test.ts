import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterAll, beforeAll, beforeEach, describe, expect, it } from "vitest";
import {
  maybeRunAfterCloseSelection,
  maybeRunMiddaySelection,
  shouldRunAfterCloseSelection,
  shouldRunMiddaySelection,
  type AMonitorState,
} from "../src/a/monitor";
import { loadWatchlist, saveWatchlist, type WatchItem } from "../src/a/watchlist";
import { cnDayKey, fromCnClock } from "../src/utils/tz";

/**
 * 收盘后固定选股（工作日北京 16:00）的**退避**行为。
 *
 * 2026-12-12 修的点：休市日（节假日落在工作日）16:00 之后，以前每分钟 tick 都会
 * 重新判定一次交易日 → `tradingDayStatus` 每 10 分钟探测一次上证指数，一晚约 48 次。
 * 现在「先记 attempt、再判交易日」，休市日也按 30 分钟退避（约 12 次）。
 */
let home: string;
const saved: Record<string, string | undefined> = {};

beforeAll(() => {
  home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-a-select-"));
  saved.XZH_A_HOME = process.env.XZH_A_HOME;
  process.env.XZH_A_HOME = home;
});

afterAll(() => {
  if (saved.XZH_A_HOME === undefined) delete process.env.XZH_A_HOME;
  else process.env.XZH_A_HOME = saved.XZH_A_HOME;
  fs.rmSync(home, { recursive: true, force: true });
});

beforeEach(() => {
  fs.rmSync(path.join(home, "monitor"), { recursive: true, force: true });
});

function state(): AMonitorState {
  const now = new Date().toISOString();
  return {
    pid: process.pid,
    startedAt: now,
    updatedAt: now,
    version: "test",
    nextRunAt: now,
    watchlist: 0,
    holdings: 0,
  };
}

function readSelectState(): { day?: string; attemptedAt?: string } {
  const file = path.join(home, "monitor", "run", "select-state.json");
  try {
    return JSON.parse(fs.readFileSync(file, "utf8")) as { day?: string; attemptedAt?: string };
  } catch {
    return {};
  }
}

describe("收盘选股：时区与退避", () => {
  const beijing16 = fromCnClock(2026, 12, 14, 16, 0); // 2026-12-14 周一 16:00（北京）

  it("北京 16:00 才该跑；UTC 08:00 = 北京 16:00", () => {
    expect(shouldRunAfterCloseSelection(beijing16)).toBe(true);
    // UTC 16:00 = 北京次日 00:00，仍然是「16:00 之后」但日期已变，且当天已跑过时不再跑
    expect(shouldRunAfterCloseSelection(new Date("2026-12-14T08:00:00Z"), "2026-12-14")).toBe(
      false,
    );
  });

  it("休市日：第一次探测后 30 分钟内不再探测（不再每分钟重判）", async () => {
    let probes = 0;
    const deps = {
      tradingDayStatus: async () => {
        probes += 1;
        return false; // 模拟节假日休市
      },
    };
    const monitor = state();

    const first = await maybeRunAfterCloseSelection(beijing16, monitor, deps);
    expect(first).toBe(false);
    expect(probes).toBe(1);
    // 尝试被记下来，但「今天已选」不写（当天不是交易日）
    expect(readSelectState().attemptedAt).toBe(beijing16.toISOString());
    expect(readSelectState().day).toBeUndefined();

    // 1 分钟后：仍在 30 分钟窗口内 → 连交易日探测都不发生
    const second = await maybeRunAfterCloseSelection(
      new Date(beijing16.getTime() + 60_000),
      monitor,
      deps,
    );
    expect(second).toBe(false);
    expect(probes).toBe(1);

    // 31 分钟后：允许再探测一次
    await maybeRunAfterCloseSelection(
      new Date(beijing16.getTime() + 31 * 60_000),
      monitor,
      deps,
    );
    expect(probes).toBe(2);
  });

  it("周末完全不进选股流程（连探测都不发）", async () => {
    let probes = 0;
    const deps = {
      tradingDayStatus: async () => {
        probes += 1;
        return true;
      },
    };
    // 2026-12-12 周六 16:00（北京）
    const saturday = fromCnClock(2026, 12, 12, 16, 0);
    const ran = await maybeRunAfterCloseSelection(saturday, state(), deps);
    expect(ran).toBe(false);
    expect(probes).toBe(0);
    expect(readSelectState().attemptedAt).toBeUndefined();
  });
});


describe("中午 12:00 自选池未满补选", () => {
  const noon = fromCnClock(2026, 12, 14, 12, 0); // 2026-12-14 周一 12:00（北京）

  const watchItem = (code: string, score: number): WatchItem => ({
    code,
    name: `股票${code}`,
    score,
    reason: `测试 ${score} 分`,
    source: "select",
    addedAt: "2026-12-17T04:00:00.000Z",
  });

  it("只在工作日 12:00–12:59 触发；当天已完成 / 30 分钟退避内不触发", () => {
    expect(shouldRunMiddaySelection(fromCnClock(2026, 12, 14, 11, 59))).toBe(false);
    expect(shouldRunMiddaySelection(noon)).toBe(true);
    expect(shouldRunMiddaySelection(fromCnClock(2026, 12, 14, 12, 59))).toBe(true);
    expect(shouldRunMiddaySelection(fromCnClock(2026, 12, 14, 13, 0))).toBe(false);
    // 周末
    expect(shouldRunMiddaySelection(fromCnClock(2026, 12, 12, 12, 0))).toBe(false);
    // 当天已完成
    expect(shouldRunMiddaySelection(noon, "2026-12-14")).toBe(false);
    // 失败后 30 分钟内不重试
    expect(
      shouldRunMiddaySelection(noon, undefined, new Date(noon.getTime() - 10 * 60_000).toISOString()),
    ).toBe(false);
    expect(
      shouldRunMiddaySelection(noon, undefined, new Date(noon.getTime() - 31 * 60_000).toISOString()),
    ).toBe(true);
  });

  it("自选池已满：不探测交易日、不记尝试（直接跳过）", async () => {
    saveWatchlist({
      version: 1,
      updatedAt: new Date().toISOString(),
      items: ["600001", "600002", "600003", "600004", "600005"].map((code) => watchItem(code, 95)),
    });
    let probes = 0;
    const ran = await maybeRunMiddaySelection(noon, state(), {
      tradingDayStatus: async () => {
        probes += 1;
        return true;
      },
    });
    expect(ran).toBe(false);
    expect(probes).toBe(0);
    expect(readSelectState().middayAttemptedAt).toBeUndefined();
  });

  it("没满但休市：记尝试、30 分钟后退避再探测，不写入完成日期", async () => {
    saveWatchlist({
      version: 1,
      updatedAt: new Date().toISOString(),
      items: [watchItem("600001", 95)],
    });
    let probes = 0;
    const monitor = state();
    const deps = {
      tradingDayStatus: async () => {
        probes += 1;
        return false;
      },
    };
    expect(await maybeRunMiddaySelection(noon, monitor, deps)).toBe(false);
    expect(probes).toBe(1);
    expect(readSelectState().middayAttemptedAt).toBe(noon.toISOString());
    expect(readSelectState().middayDay).toBeUndefined();

    // 1 分钟后：退避窗口内不探测
    expect(
      await maybeRunMiddaySelection(new Date(noon.getTime() + 60_000), monitor, deps),
    ).toBe(false);
    expect(probes).toBe(1);
    // 31 分钟后：再探测
    await maybeRunMiddaySelection(new Date(noon.getTime() + 31 * 60_000), monitor, deps);
    expect(probes).toBe(2);
  });

  it("没满且交易日：只补缺的名额，保留池内已有条目并合并排序；当天不再重复", async () => {
    saveWatchlist({
      version: 1,
      updatedAt: new Date().toISOString(),
      items: [watchItem("600001", 95), watchItem("600002", 92)],
    });
    const monitor = state();
    const limits: number[] = [];
    let fetchCount = 0;
    const deps = {
      tradingDayStatus: async () => true,
      selectTopWatchlist: async (limit: number) => {
        fetchCount += 1;
        limits.push(limit);
        return [watchItem("600010", 98), watchItem("600011", 97), watchItem("600012", 96)].slice(
          0,
          limit,
        );
      },
      scoreHeldItems: async () => [],
    };

    const first = await maybeRunMiddaySelection(noon, monitor, deps);
    expect(first).toBe(true);
    expect(limits).toEqual([3]); // 5 - 2
    expect(fetchCount).toBe(1);
    const list = loadWatchlist().items;
    expect(list.map((item) => item.code)).toEqual([
      "600010",
      "600011",
      "600012",
      "600001",
      "600002",
    ]);
    expect(list.every((item) => item.score >= 90)).toBe(true);
    expect(monitor.lastMiddaySelectDay).toBe(cnDayKey(noon));
    expect(readSelectState().middayDay).toBe(cnDayKey(noon));
    expect(monitor.lastAction).toContain("中午选股");
    // 记录到动作账本（/xj 可见的巡检未读）
    const actionsFile = path.join(home, "monitor", "actions.jsonl");
    const lines = fs.readFileSync(actionsFile, "utf8").trim().split("\n");
    const last = JSON.parse(lines[lines.length - 1]) as { kind?: string; message?: string };
    expect(last.kind).toBe("select");
    expect(last.message).toContain("中午选股 5 只");
    expect(last.message).toContain("新进：");

    // 当天再次调用：直接跳过
    const second = await maybeRunMiddaySelection(
      fromCnClock(2026, 12, 14, 12, 30),
      monitor,
      deps,
    );
    expect(second).toBe(false);
    expect(fetchCount).toBe(1);
  });
});
