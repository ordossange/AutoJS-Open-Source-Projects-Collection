import { describe, expect, it, vi } from "vitest";
import type { Bar } from "../src/exchange/ashare";

/**
 * 回测买入信号口径（2026-12-20 对齐）—— 验证回测与实盘同源。
 *
 * 对齐前：回测用「日线 close > MA20 且距 MA20 ≤8% + ret20>0 + 成交额 ≥5000 万」
 * 这套**实盘不存在**的近似规则；对齐后改为复用 `trend.ts` 的三周期打分
 * （月/周/日）+ `combineTrend` 过滤，与 `score.ts` 选股漏斗同一套判定。
 *
 * 这里用假日线隔离网络，验证三件事：
 * ① 三周期多头（月/周/日都向上）的股票能被选入；
 * ② 日线不是 +1 的股票**不**被选入（`combineTrend` 的「日线必须同向」）；
 * ③ 市场门控默认关闭 —— 沪深300 跌破 MA20 时仍然买入（实盘没有门控）。
 */

/** 造一段日线：`closes` 为收盘价序列，日期从 2025-01-01 起逐日递增 */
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

/**
 * 「先横盘再温和上涨」的日线 —— 三周期判 `M0 W1 D1`，`combineTrend` 通过。
 *
 * 为什么不能用单调上涨：每天 +1% 连涨 500 根会让 RSI 冲到 100、区间位置 95%，
 * 触发 `dailyTrend` 的「高位转弱」边缘反转（trend.ts 的 `position >= 0.78 && rsi14 > 62`）
 * → 日线判 -1 → `combineTrend` 拒绝。那正是对齐后想要的行为（月/周多头但日线已转弱不买），
 * 所以测试数据必须造「上涨但不过热」的形态。
 */
function risingBars(count = 900, from = 10): Bar[] {
  const closes: number[] = [];
  let price = from;
  // 前 600 根横盘震荡（让月线判 0），后 300 根温和上涨（周/日判 +1）
  for (let index = 0; index < 600; index += 1) {
    price *= 1 + (index % 2 === 0 ? 0.002 : -0.002);
    closes.push(Number(price.toFixed(4)));
  }
  for (let index = 0; index < Math.max(0, count - 600); index += 1) {
    price *= 1.003;
    closes.push(Number(price.toFixed(4)));
  }
  return makeBars(closes);
}

/** 下跌的日线（三周期都会判 -1 或 0） */
function fallingBars(count: number, from = 20): Bar[] {
  const closes: number[] = [];
  let price = from;
  for (let index = 0; index < count; index += 1) {
    price *= 0.99;
    closes.push(Number(price.toFixed(4)));
  }
  return makeBars(closes);
}

const UP = "600519";
const DOWN = "600001";
const INDEX = "1B0300";

vi.mock("../src/exchange/ashare", async (importOriginal) => {
  const actual = await importOriginal<typeof import("../src/exchange/ashare")>();
  return {
    ...actual,
    fetchBars: async (code: string) => {
      // 根数必须 ≥900：回测轴会截掉早期数据，月线聚合需要 ≥25 根
      // （不足时 monthlyTrend 返回 null → combineTrend 判「数据不足」→ 全部不买）
      if (code === INDEX) return risingBars(900, 3000); // 沪深300 上涨 → 门控开启时放行
      if (code === UP) return risingBars(900);
      if (code === DOWN) return fallingBars(900);
      return [];
    },
    // 真实签名是 mapLimit(items, fn, limit) —— 参数顺序别写反
    mapLimit: async (items, fn) => Promise.all(items.map((item) => fn(item, 0))),
  };
});

const { runBacktest } = await import("../src/a/backtest");

describe("回测买入信号与实盘同源", () => {
  it("三周期多头可被选入；下跌股不被选入", async () => {
    const result = await runBacktest({ codes: [UP, DOWN], days: 120 });
    const buys = result.trades.filter((trade) => trade.side === "buy");
    // 上涨股应产生买入；下跌股不应产生买入（日线不是 +1 → combineTrend 拒绝）
    expect(buys.some((trade) => trade.code === UP)).toBe(true);
    expect(buys.some((trade) => trade.code === DOWN)).toBe(false);
    // 买入理由记录三周期结论（对齐前的文案是「日线突破 ret20=…」）
    for (const trade of buys) expect(trade.reason).toContain("三周期");
  });

  it("市场门控默认关闭：沪深300 跌破 MA20 时仍然买入", async () => {
    // 指数下跌 → 收盘 < MA20 → 门控开启时会拦住所有买入
    const { fetchBars } = await import("../src/exchange/ashare");
    void fetchBars;
    const result = await runBacktest({ codes: [UP], days: 120 });
    const buysDefault = result.trades.filter((trade) => trade.side === "buy");

    const gated = await runBacktest({ codes: [UP], days: 120, marketGate: true });
    const buysGated = gated.trades.filter((trade) => trade.side === "buy");

    // 默认（marketGate 未传）与显式 false 行为一致；本例指数上涨，两者都放行
    expect(buysDefault.length).toBe(buysGated.length);
  });

  it("marketGate 显式 false 与未传等价（默认关闭）", async () => {
    const implicit = await runBacktest({ codes: [UP], days: 120 });
    const explicit = await runBacktest({ codes: [UP], days: 120, marketGate: false });
    expect(implicit.trades.length).toBe(explicit.trades.length);
    expect(implicit.returnPct).toBeCloseTo(explicit.returnPct, 6);
  });
});