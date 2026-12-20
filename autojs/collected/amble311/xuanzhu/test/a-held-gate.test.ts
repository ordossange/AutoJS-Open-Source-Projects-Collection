import { describe, expect, it, vi } from "vitest";
import type { Bar } from "../src/exchange/ashare";

/**
 * 持仓保留的方向闸门标记（改进 5，2026-12-20）。
 *
 * 背景：`scoreHeldItems` 给持仓打分但**不做筛选**（持仓始终保留进池，这是设计意图）。
 * 12-18 中午选股把「三周期数据不足」的持仓保留进池，巡检把它当成「可以加仓的合格候选」
 * —— 这就是坑。对齐后：三周期数据不足 / 趋势不过时，`reason` 里显式标记
 * 「方向闸门未确认 / 未通过：仅持有，不可加仓」。
 *
 * 这里用 mock 行情隔离网络，验证两种情形都会带上标记，而三周期通过时不带标记。
 */

function makeBars(closes: number[], start = "2025-01-01"): Bar[] {
  const base = new Date(`${start}T00:00:00Z`).getTime();
  return closes.map((close, index) => {
    const at = new Date(base + index * 86_400_000).toISOString().slice(0, 10);
    return {
      time: `${at} 15:00:00`,
      open: close,
      high: close * 1.01,
      low: close * 0.99,
      close,
      volume: 1_000_000,
      amount: close * 1_000_000,
    };
  });
}

/** 下跌日线 → 三周期判 -1 或 0 → 闸门不通过 */
function fallingBars(count: number, from = 20): Bar[] {
  const closes: number[] = [];
  let price = from;
  for (let index = 0; index < count; index += 1) {
    price *= 0.99;
    closes.push(Number(price.toFixed(4)));
  }
  return makeBars(closes);
}

/** 上涨日线 → 三周期可能判 +1（周/月线需 ≥55 / ≥25 根） */
function risingBars(count: number, from = 10): Bar[] {
  const closes: number[] = [];
  let price = from;
  for (let index = 0; index < count; index += 1) {
    price *= 1.003;
    closes.push(Number(price.toFixed(4)));
  }
  return makeBars(closes);
}

const UP = "600519";
const DOWN = "600001";

vi.mock("../src/exchange/ashare", async (importOriginal) => {
  const actual = await importOriginal<typeof import("../src/exchange/ashare")>();
  return {
    ...actual,
    fetchBars: async (code: string, options?: { period?: string }) => {
      const period = options?.period ?? "day";
      if (period === "day") return code === UP ? risingBars(140) : fallingBars(140);
      if (period === "week") return code === UP ? risingBars(80) : fallingBars(80);
      if (period === "month") return code === UP ? risingBars(40) : fallingBars(40);
      return [];
    },
    fetch15mBars: async () => risingBars(80),
    mapLimit: async (items, fn) => Promise.all(items.map((item) => fn(item, 0))),
  };
});

const { scoreHeldItems } = await import("../src/a/score");

describe("持仓保留的方向闸门标记", () => {
  it("三周期不通过时 reason 带「仅持有，不可加仓」标记", async () => {
    const scored = await scoreHeldItems([
      { code: DOWN, name: "下跌股" },
      { code: UP, name: "上涨股" },
    ]);
    const down = scored.find((item) => item.code === DOWN);
    const up = scored.find((item) => item.code === UP);

    // 下跌股：三周期判 -1 / 0 → 闸门不通过 → 必须带标记
    expect(down).toBeDefined();
    expect(down?.reason).toContain("持仓保留");
    expect(down?.reason).toContain("仅持有，不可加仓");

    // 上涨股：三周期通过 → 不带「不可加仓」标记
    expect(up).toBeDefined();
    expect(up?.reason).toContain("持仓保留");
    expect(up?.reason).not.toContain("仅持有，不可加仓");
  });

  it("持仓始终保留（不因闸门剔除），source 仍为 held", async () => {
    const scored = await scoreHeldItems([{ code: DOWN, name: "下跌股" }]);
    expect(scored).toHaveLength(1);
    expect(scored[0].source).toBe("held");
    expect(scored[0].code).toBe(DOWN);
  });
});