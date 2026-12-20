import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it, vi } from "vitest";

/**
 * 运行期下单闸门（`placePaperOrder`）—— 2026-12-14 事故的回归用例。
 *
 * 事故链路：09:31 卖出第 3 笔亏损 → 同一分钟内用 100 股「首笔建仓」买入中国核电
 * （970 元，占 100 万账户 0.1%），随后又被 15m 噪声反复喊卖（T+1 全被拒）。
 * 这里用假行情隔离网络，验证三件事：
 * ① 开新仓低于 5% 权益被拒，并给出建议股数；
 * ② 卖出成交后风控状态**立即**刷新，同一轮的下一笔买入被账户级连亏拦住；
 * ③ 正常仓位可以买入，且账本落盘。
 */

const quote = {
  code: "601985",
  name: "中国核电",
  price: 9.7,
  prevClose: 9.7,
  limitUp: 10.67,
  limitDown: 8.73,
};

vi.mock("../src/exchange/ashare", async (importOriginal) => {
  const actual = await importOriginal<typeof import("../src/exchange/ashare")>();
  return {
    ...actual,
    continuousSession: async () => ({ open: true }),
    fetchQuote: async (code: string) => ({ ...quote, code }),
  };
});

const { emptyPaperAccount, loadPaperAccount, placePaperOrder, savePaperAccount } = await import(
  "../src/a/paper"
);
const { readRiskState } = await import("../src/a/risk");

const NOW = new Date("2026-12-14T09:31:00+08:00");

describe("运行期下单闸门", () => {
  let home: string;
  const origin = process.env.XZH_A_HOME;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-a-order-"));
    process.env.XZH_A_HOME = home;
    savePaperAccount(emptyPaperAccount(NOW));
  });

  afterEach(() => {
    if (origin === undefined) delete process.env.XZH_A_HOME;
    else process.env.XZH_A_HOME = origin;
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("100 股「象征性建仓」被拒，并给出按 20% 权益计算的股数", async () => {
    const result = await placePaperOrder(
      { code: "601985", side: "buy", qty: 100 },
      NOW,
    );
    expect(result.ok).toBe(false);
    expect(result.message).toContain("开仓金额过小");
    expect(result.message).toContain("20600 股");
    // 账本不变
    expect(loadPaperAccount(NOW).positions).toHaveLength(0);
  });

  it("卖出造成当日亏损后，同一轮的买入立刻被账户级风控拦住", async () => {
    const account = emptyPaperAccount(NOW);
    account.positions.push({
      code: "600428",
      name: "中远海特",
      qty: 16000,
      available: 16000,
      avgCost: 12.01,
      lastPrice: 11.88,
      marketValue: 190080,
      pnl: 0,
      pnlPct: 0,
    });
    account.cash = 500_000;
    savePaperAccount(account);

    // 假行情 9.7 远低于昨收 11.88：卖出后权益从约 69 万跌到约 65.5 万（≈ -5%）
    const sold = await placePaperOrder({ code: "600428", side: "sell", qty: 16000 }, NOW);
    expect(sold.ok).toBe(true);

    // 基准必须取**成交前**权益（旧实现成交后才建基准，亏损会被记成 0）
    const state = readRiskState();
    expect(state?.triggered).toBe(true);
    expect(state?.reasons.join("；")).toContain("当日亏损");

    const bought = await placePaperOrder({ code: "601985", side: "buy", qty: 20600 }, NOW);
    expect(bought.ok).toBe(false);
    expect(bought.message).toContain("账户级硬风控");
  });

  it("连续亏损不再拦买入（2026-12-15 移除该规则）", async () => {
    const account = emptyPaperAccount(NOW);
    for (const pnl of [-100, -200, -300]) {
      account.trades.push({
        id: `sell-${pnl}`,
        code: "601225",
        name: "陕西煤业",
        side: "sell",
        qty: 100,
        price: 28,
        amount: 2800,
        fees: 5,
        time: "2026-12-11T06:27:40.004Z",
        pnl,
      });
    }
    savePaperAccount(account);

    const result = await placePaperOrder({ code: "601985", side: "buy", qty: 20600 }, NOW);
    expect(result.ok).toBe(true);
    expect(readRiskState()?.triggered).toBe(false);
  });

  it("部分卖出 / 清仓的成交文案带剩余持仓数量", async () => {
    const account = emptyPaperAccount(NOW);
    account.positions.push({
      code: "601985",
      name: "中国核电",
      qty: 13000,
      available: 13000,
      avgCost: 9.5,
      lastPrice: 9.7,
      marketValue: 126100,
      pnl: 0,
      pnlPct: 0,
    });
    account.cash = 500_000;
    savePaperAccount(account);

    const partial = await placePaperOrder(
      { code: "601985", side: "sell", qty: 4000 },
      new Date("2026-12-14T10:00:00+08:00"),
    );
    expect(partial.ok).toBe(true);
    expect(partial.message).toContain("卖出 中国核电 4000 股 @ 9.7");
    expect(partial.message).toContain("剩余持仓 9000 股");

    const cleared = await placePaperOrder(
      { code: "601985", side: "sell", qty: 9000 },
      new Date("2026-12-14T10:05:00+08:00"),
    );
    expect(cleared.ok).toBe(true);
    expect(cleared.message).toContain("剩余持仓 0 股");
  });

  it("正常 20% 仓位可以买入并落盘", async () => {
    const result = await placePaperOrder(
      { code: "601985", side: "buy", qty: 20600 },
      NOW,
    );
    expect(result.ok).toBe(true);
    // 成交回执带剩余持仓（微信成交推送用同一段 message）
    expect(result.message).toContain("剩余持仓 20600 股");
    const saved = loadPaperAccount(NOW);
    expect(saved.positions[0]).toMatchObject({ code: "601985", qty: 20600, available: 0 });
    expect(saved.cash).toBeCloseTo(
      1_000_000 - (result.trade?.amount ?? 0) - (result.trade?.fees ?? 0),
      2,
    );
  });
});
