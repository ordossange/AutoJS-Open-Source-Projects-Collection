import * as fs from "fs";
import * as path from "path";
import { getAShareHome } from "../utils/paths";
import { appendMemory } from "../workspace";
import { aServiceStatus, readPendingSells } from "./monitor";
import { listOrders } from "./orders";
import { emptyPaperAccount, loadPaperAccount, savePaperAccount } from "./paper";
import { isPaused } from "./pause";
import { monitorDir } from "./watchlist";

/**
 * A 股模拟盘账本重置（`/reset a`）。
 *
 * 为什么需要单独一层：A 股账本（`paper/account.json`）与挂单、待卖、风控状态是**四份文件**，
 * 只删账户会让「挂单还在、风控锁还锁着」；而且后台 tick 随时可能写回。
 * 所以重置必须一次做完，并把**重置前的状态**写进项目记忆 —— 否则下一轮巡检只看到
 * 「钱回到 100 万」，分不清是用户重置还是数据丢了（与 btc `/reset moni` 同一考虑）。
 *
 * 安全边界：
 * - 后台**在跑且未暂停**时拒绝执行（提示先 `/pause`）：一轮巡检可能正在下单，
 *   暂停后 tick 不再交易，重置才不会被立刻写回；
 * - 只清「账本 + 运行态」，**保留**自选池、策略（policy.md）、监控规则、排期、行情缓存；
 * - 记忆写失败不让重置失败：钱已经回去了，报错只会让用户以为没重置成功。
 */

export interface AResetCleared {
  /** 重置前现金 */
  cash: number;
  /** 重置前初始资金 */
  initial: number;
  /** 清掉的持仓只数 */
  positions: number;
  /** 清掉的成交笔数（账本内最多 100 笔） */
  trades: number;
  /** 重置前已实现盈亏 */
  realizedPnl: number;
  /** 清掉的未成交挂单 */
  openOrders: number;
  /** 清掉的 T+1 待卖 */
  pendingSells: number;
}

export interface AResetData {
  /** 重置时间（ISO） */
  at: string;
  /** 重置后的初始资金 */
  capital: number;
  cleared: AResetCleared;
  /** 重置前后台是否已暂停（false = 本来没在跑） */
  pausedBefore: boolean;
}

export type AResetSource = "command";

export type AResetResult =
  | { ok: true; data: AResetData; memoryFile?: string; memoryWarning?: string }
  | { ok: false; error: string };

/** 运行态文件：重置后必须一起清掉，否则「挂单还在 / 风控还锁着」 */
const RUNTIME_FILES = [
  path.join("run", "pending-orders.json"),
  path.join("run", "pending-sells.json"),
  path.join("run", "risk-state.json"),
  path.join("run", "risk-alerts.json"),
  // 持仓基线：不清的话重置后第一轮会把旧持仓全当成「刚清仓」并叫醒做清仓复盘
  path.join("run", "positions-baseline.json"),
  // 持仓期峰值（移动止盈用）：不随账本清空会让新持仓继承旧峰值
  path.join("run", "peak-prices.json"),
];

function formatResetMemory(data: AResetData, source: AResetSource): string {
  const { cleared } = data;
  const money = (value: number) => value.toLocaleString("en-US", { maximumFractionDigits: 2 });
  return [
    `A 股模拟盘重置（\`/reset a\`，${source}）`,
    "",
    `- 重置前：现金 ${money(cleared.cash)} / 初始 ${money(cleared.initial)} / 持仓 ${cleared.positions} 只 / 成交 ${cleared.trades} 笔 / 已实现盈亏 ${money(cleared.realizedPnl)}`,
    `- 一并清掉：挂单 ${cleared.openOrders} 张、T+1 待卖 ${cleared.pendingSells} 条、风控状态（当日亏损 / 单票锁）`,
    `- 重置后：现金 ${money(data.capital)}，持仓与成交为空；自选池、策略、监控规则、排期保留`,
  ].join("\n");
}

/**
 * 重置 A 股模拟盘账本。
 *
 * 后台在跑且未暂停时返回 `ok:false`（不自动暂停）：重置是破坏性操作，暂停与否
 * 应当由用户决定；提示里给出「先 /pause，重置后 /pause resume」的完整路径。
 */
export function resetASharePaper(options: {
  source?: AResetSource;
  now?: Date;
} = {}): AResetResult {
  const source = options.source ?? "command";
  const now = options.now ?? new Date();
  const status = aServiceStatus();
  const paused = isPaused();
  if (status.running && !paused) {
    return {
      ok: false,
      error:
        "A 股后台正在运行，先发送 /pause 暂停巡检与交易（进程保留）再重置；重置后 /pause resume 恢复。",
    };
  }

  // 先把重置前的状态取出来（重置后就查不到了）
  const account = loadPaperAccount(now);
  const cleared: AResetCleared = {
    cash: account.cash,
    initial: account.initial,
    positions: account.positions.length,
    trades: account.trades.length,
    realizedPnl: account.realizedPnl,
    openOrders: listOrders().filter((order) => order.status === "open").length,
    pendingSells: readPendingSells().length,
  };

  // 运行态先清：即使随后写账户失败，也不会留下「有挂单没账户」的怪状态
  for (const relative of RUNTIME_FILES) {
    try {
      fs.rmSync(path.join(monitorDir(), relative), { force: true });
    } catch {
      // 删不掉（权限）继续：账户重置是主要目的，残留文件下一轮会被覆盖
    }
  }

  const fresh = emptyPaperAccount(now);
  try {
    savePaperAccount(fresh);
  } catch (err) {
    return {
      ok: false,
      error: `写账本失败：${err instanceof Error ? err.message : String(err)}`,
    };
  }

  const data: AResetData = {
    at: now.toISOString(),
    capital: fresh.initial,
    cleared,
    pausedBefore: paused,
  };

  try {
    const memoryFile = appendMemory(getAShareHome(), formatResetMemory(data, source), "daily");
    return { ok: true, data, memoryFile };
  } catch (err) {
    return {
      ok: true,
      data,
      memoryWarning: `重置已完成，但写记忆失败：${
        err instanceof Error ? err.message : String(err)
      }`,
    };
  }
}

/** 一行摘要（命令回复用） */
export function describeAReset(data: AResetData): string {
  const { cleared } = data;
  const money = (value: number) =>
    value.toLocaleString("en-US", { maximumFractionDigits: 2 });
  return (
    `✓ A 股账本已重置：清掉持仓 ${cleared.positions} 只、成交 ${cleared.trades} 笔、` +
    `挂单 ${cleared.openOrders} 张、待卖 ${cleared.pendingSells} 条；` +
    `现金回到 ${money(data.capital)}（重置前 ${money(cleared.cash)}）`
  );
}
