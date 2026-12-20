import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import { emptyPaperAccount, savePaperAccount } from "../src/a/paper";
import { aActionsPath } from "../src/a/monitor";
import { aShareTools } from "../src/tools/a-share";
import { findTool } from "../src/tools";

/**
 * `a_order` 的卖出前置检查（2026-12-14 事故回归）：
 *
 * 模型明知 T+1 当日可卖 0 股，仍每 5 分钟被唤醒后重复调用卖出。现在在工具层就拦下：
 * - 没有持仓 → 列出真实持仓（纠正「候选 ≠ 持仓」）；
 * - T+1 可卖不足 → 明确「今天不要再试」，并且**不写 action**（不产生未读箱噪音、不触发推送）。
 */

const NOW = new Date("2026-12-15T10:00:00+08:00");
const WXID_A = "601985";

function tool(): NonNullable<ReturnType<typeof findTool>> {
  const found = findTool("a_order", aShareTools);
  if (!found) throw new Error("a_order 未注册");
  return found;
}

describe("a_order 卖出前置检查", () => {
  let home: string;
  const origin = process.env.XZH_A_HOME;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-a-order-tool-"));
    process.env.XZH_A_HOME = home;
    // 用「今天」建账本：空仓账户的 T+1 锁定只在同一天内有效，写死日期会在次日
    // 自动解锁 available → 该用例随日历翻转失效（跨日必现的时间依赖）
    const account = emptyPaperAccount(new Date());
    account.positions.push({
      code: WXID_A,
      name: "中国核电",
      qty: 100,
      available: 0,
      avgCost: 9.7,
      lastPrice: 9.7,
      marketValue: 970,
      pnl: 0,
      pnlPct: 0,
    });
    account.positions.push({
      code: "601083",
      name: "锦江航运",
      qty: 13000,
      available: 13000,
      avgCost: 14.72,
      lastPrice: 14.72,
      marketValue: 191360,
      pnl: 0,
      pnlPct: 0,
    });
    savePaperAccount(account);
  });

  afterEach(() => {
    if (origin === undefined) delete process.env.XZH_A_HOME;
    else process.env.XZH_A_HOME = origin;
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("T+1 可卖 0 股：直接拒绝，提示不要重复下单，且不写 action", async () => {
    const result = await tool().execute({
      code: WXID_A,
      side: "sell",
      qty: 100,
    });
    expect(result.ok).toBe(false);
    expect(result.content).toContain("可卖不足");
    expect(result.content).toContain("不要重复下单");
    expect(result.content).toContain("a_trigger");
    // 没有 action 记录 → 不会进未读箱、不会被当成成交推送
    expect(fs.existsSync(aActionsPath())).toBe(false);
  });

  it("卖出没有持仓的代码：列出真实持仓，不写 action", async () => {
    const result = await tool().execute({
      code: "601665",
      side: "sell",
      qty: 5000,
    });
    expect(result.ok).toBe(false);
    expect(result.content).toContain("没有 601665 的持仓");
    expect(result.content).toContain("601083 锦江航运");
    expect(result.content).toContain("601985 中国核电");
    expect(fs.existsSync(aActionsPath())).toBe(false);
  });

});
