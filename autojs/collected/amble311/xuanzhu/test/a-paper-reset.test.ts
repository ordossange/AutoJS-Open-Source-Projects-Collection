import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterAll, beforeAll, beforeEach, describe, expect, it } from "vitest";
import { describeAReset, resetASharePaper } from "../src/a/paper-reset";
import { loadPaperAccount, savePaperAccount } from "../src/a/paper";
import { emptyPaperAccount } from "../src/a/paper";
import { setPaused } from "../src/a/pause";

/**
 * `/reset a`：A 股模拟盘账本重置。
 *
 * 关键不变量：
 * ① 账本回到初始资金，持仓 / 成交为空；
 * ② 挂单、待卖、风控状态（当日亏损 / 单票锁）一起清掉；
 * ③ 自选池、策略、规则、排期**不动**（本模块不碰它们，这里只验证不越界）；
 * ④ 后台在跑且未暂停时拒绝（先 /pause），暂停后才允许；
 * ⑤ 重置前的状态写进项目记忆，避免下一轮巡检以为「钱丢了」。
 */
let home: string;
const saved: Record<string, string | undefined> = {};

beforeAll(() => {
  home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-a-reset-"));
  saved.XZH_A_HOME = process.env.XZH_A_HOME;
  process.env.XZH_A_HOME = home;
});

afterAll(() => {
  if (saved.XZH_A_HOME === undefined) delete process.env.XZH_A_HOME;
  else process.env.XZH_A_HOME = saved.XZH_A_HOME;
  fs.rmSync(home, { recursive: true, force: true });
});

function runDir(): string {
  return path.join(home, "monitor", "run");
}

function writeRunFile(name: string, value: unknown): void {
  fs.mkdirSync(runDir(), { recursive: true });
  fs.writeFileSync(path.join(runDir(), name), JSON.stringify(value), "utf8");
}

function seedLedger(): void {
  const account = emptyPaperAccount(new Date());
  account.cash = 900_000;
  account.realizedPnl = 3_211.92;
  account.positions = [
    {
      code: "600519",
      name: "贵州茅台",
      qty: 100,
      available: 100,
      avgCost: 10,
      lastPrice: 11,
      marketValue: 1100,
      pnl: 100,
      pnlPct: 10,
    },
  ];
  account.trades = [
    {
      id: "t1",
      code: "600519",
      name: "贵州茅台",
      side: "buy",
      qty: 100,
      price: 10,
      amount: 1000,
      fees: 5,
      time: new Date().toISOString(),
    },
    {
      id: "t2",
      code: "000001",
      name: "平安银行",
      side: "sell",
      qty: 100,
      price: 11,
      amount: 1100,
      fees: 5,
      time: new Date().toISOString(),
      pnl: 95,
    },
  ];
  savePaperAccount(account);

  writeRunFile("pending-orders.json", {
    version: 1,
    orders: [
      {
        id: "o1",
        code: "600519",
        name: "贵州茅台",
        side: "buy",
        qty: 100,
        limitPrice: 9.5,
        status: "open",
        createdAt: new Date().toISOString(),
        expiresAt: new Date(Date.now() + 60_000).toISOString(),
        reason: "回踩接",
      },
    ],
  });
  writeRunFile("pending-sells.json", [
    { code: "600000", name: "浦发银行", reason: "T+1 待卖", since: "2026-12-10" },
  ]);
  writeRunFile("risk-state.json", { date: "2026-12-10", triggered: true, locks: [{ code: "600519" }] });
  writeRunFile("risk-alerts.json", [{ code: "600519", reason: "走弱" }]);
}

beforeEach(() => {
  fs.rmSync(path.join(home, "paper"), { recursive: true, force: true });
  fs.rmSync(path.join(home, "monitor"), { recursive: true, force: true });
  fs.rmSync(path.join(home, ".xuanzhu"), { recursive: true, force: true });
  fs.rmSync(path.join(home, "watchlist.json"), { force: true });
});

describe("/reset a", () => {
  it("清账本 + 运行态，保留策略/自选池，并把重置前状态写进记忆", () => {
    seedLedger();
    // 一个不该被动的文件（自选池）
    const watch = path.join(home, "monitor", "watchlist.json");
    fs.mkdirSync(path.dirname(watch), { recursive: true });
    fs.writeFileSync(watch, JSON.stringify({ items: [{ code: "600519", name: "贵州茅台" }] }), "utf8");

    const result = resetASharePaper();
    expect(result.ok).toBe(true);
    if (!result.ok) return;

    expect(result.data.cleared).toMatchObject({
      positions: 1,
      trades: 2,
      openOrders: 1,
      pendingSells: 1,
      realizedPnl: 3_211.92,
    });
    expect(result.data.capital).toBe(1_000_000);
    expect(result.data.at).toBeTruthy();

    const account = loadPaperAccount();
    expect(account.cash).toBe(1_000_000);
    expect(account.positions).toHaveLength(0);
    expect(account.trades).toHaveLength(0);
    expect(account.realizedPnl).toBe(0);

    for (const file of ["pending-orders.json", "pending-sells.json", "risk-state.json", "risk-alerts.json"]) {
      expect(fs.existsSync(path.join(runDir(), file))).toBe(false);
    }
    // 自选池保留
    expect(fs.existsSync(watch)).toBe(true);

    // 记忆留痕：写的是重置前的数字
    expect(result.memoryFile && fs.existsSync(result.memoryFile)).toBe(true);
    const memory = fs.readFileSync(result.memoryFile!, "utf8");
    expect(memory).toContain("A 股模拟盘重置");
    expect(memory).toContain("3,211");
    expect(describeAReset(result.data)).toContain("成交 2 笔");
  });

  it("后台在跑且未暂停：拒绝，并提示先 /pause", () => {
    seedLedger();
    // 用当前进程 pid 冒充后台（aServiceStatus 只看 pid 是否活着）
    writeRunFile("monitor.json", { pid: process.pid, startedAt: new Date().toISOString() });

    const result = resetASharePaper();
    expect(result.ok).toBe(false);
    if (result.ok) return;
    expect(result.error).toContain("/pause");

    // 账本没被动
    const account = loadPaperAccount();
    expect(account.trades).toHaveLength(2);
    expect(fs.existsSync(path.join(runDir(), "risk-state.json"))).toBe(true);
  });

  it("后台在跑但已暂停：允许重置", () => {
    seedLedger();
    writeRunFile("monitor.json", { pid: process.pid, startedAt: new Date().toISOString() });
    setPaused(true, "/test");

    const result = resetASharePaper();
    expect(result.ok).toBe(true);
    expect(loadPaperAccount().trades).toHaveLength(0);
  });
});
