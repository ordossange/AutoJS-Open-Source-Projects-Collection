import * as fs from "fs";
import * as path from "path";
import { loadConfig } from "../config/store";
import { activeExchange } from "../exchange";
import {
  DEFAULT_VOLATILITY_PCT,
  dueMarketEvent,
  readEventsState,
  volatilityDue,
  volatilityReason,
  writeEventsState,
} from "./market-events";
import { ensureBtcNetwork } from "./network";
import { getBtcHome } from "../utils/paths";
import {
  closedSince,
  liquidationNote,
  readBaseline,
  sameCodes,
  writeBaseline,
} from "../utils/position-baseline";
import { VERSION } from "../utils/version";
import {
  acquireBackendLock,
  releaseBackendLock,
  writeBackendState,
  type BackendRole,
  type BackendState,
} from "./daemon";
import {
  fetchAccountSnapshot,
  worstPositionLoss,
  type AccountSnapshot,
} from "./account";
import { runInspectCycle, SUMMARY_LIMIT } from "./inspect";
import { syncMarketData } from "./market-data";
import { runRunner } from "./python";
import { readActions } from "./actions";
import {
  describeExpiredOrders,
  findExpiredOrders,
  ORDER_TTL_CHECK_INTERVAL_MS,
  type PaperOpenOrder,
} from "./order-ttl";
import {
  MARKET_HEALTH_INTERVAL_MS,
  shouldAlertMarket,
} from "./market-health";
import {
  describeHit,
  evaluateTriggersDetailed,
  indicatorKey,
  markTriggerErrors,
  readTriggers,
  recordEvaluation,
  TRIGGER_EVAL_INTERVAL_MS,
  type TriggerHit,
} from "./triggers";
import { auditTrigger } from "./trigger-audit";
import { consecutiveLosses, dailyLossPct } from "./performance";
import { readPause } from "./pause";
import { isProtectiveOrder } from "./preflight";
import {
  describeProtectiveHit,
  evaluateProtective,
  readProtectiveState,
  writeProtectiveState,
  type ProtectivePosition,
} from "./protective";
import {
  checkHardRisk,
  markRiskDelivered,
  readRiskSettings,
  readRiskState,
  triggerHardRisk,
} from "./risk";
import {
  FALLBACK_CHECK_MINUTES,
  nextScheduledEntry,
  pushSchedule,
  readScheduleQueue,
  takeDueSchedule,
  type ScheduleEntry,
} from "./schedule";
import {
  evaluateWatchdog,
  markWatchdogFired,
  readWatchdogState,
  recordInspectOk,
  recordProbeResult,
  writeWatchdogState,
} from "./watchdog";

/**
 * btc 常驻后端（`xzh btc start` / `xzh btc moni start`，由进入模式时自动拉起）。
 *
 * 调度模型是**队列 + 定时器**：
 * - 模型每次调用 `btc_schedule` 就往 `~/.xzh_btc/run/schedules.json` 里放一条计划；
 * - 进程每 60 秒读一次队列，把**已到期**的条目取出来执行（取出即出队）；
 * - 不做 sleep：空闲时只是在等定时器，收到停止信号能立刻退出；
 *   前台随时可以追加计划，后台下一分钟就能看到。
 *
 * 兜底：队列为空且距上次尝试超过默认间隔（`FALLBACK_CHECK_MINUTES`，8 小时）时跑一轮。
 * **风控不靠巡检**：持仓保护（止损击穿 / 保护单缺失 / 到 2R）与链路健康由本进程
 * 每分钟判一次并叫醒巡检，巡检只是「被叫醒后做决策」的那一方（用户设定）。
 */

const DEFAULT_SYNC_INTERVAL_MIN = 15;
/** 定时器节拍：每分钟检查一次队列 */
const TICK_MS = 60_000;
const INSPECT_LOG_MAX_BYTES = 5 * 1024 * 1024;

function log(message: string): void {
  process.stdout.write(`[${new Date().toISOString()}] ${message}\n`);
}

function clampNumber(value: number, min: number, max: number): number {
  if (!Number.isFinite(value)) return min;
  return Math.min(max, Math.max(min, Math.round(value)));
}

/** 巡检日志：只追加，超过 5MB 轮转一份 */
function appendInspectLog(home: string, block: string): void {
  const file = path.join(home, "logs", "inspect.log");
  try {
    fs.mkdirSync(path.dirname(file), { recursive: true });
    try {
      if (fs.statSync(file).size > INSPECT_LOG_MAX_BYTES) {
        fs.renameSync(file, `${file}.1`);
      }
    } catch {
      // 不存在 = 首次写入
    }
    fs.appendFileSync(
      file,
      `\n==================== ${new Date().toISOString()} ====================\n${block}\n`,
      "utf8",
    );
  } catch (err) {
    log(`⚠ 写巡检日志失败：${err instanceof Error ? err.message : String(err)}`);
  }
}

/**
 * 模拟盘 `paper-status` 里与「有没有仓位」相关的字段。
 *
 * 只取这两个字段：虚拟账本是合约，持仓是单条 `position`，挂单在 `open_orders`。
 */
export interface PaperStatusLite {
  position?: unknown | null;
  open_orders?: unknown[];
  /** 虚拟账本当前的标记价（保护监控判止损 / 2R 用） */
  price?: number;
}

/**
 * 模拟盘是否有持仓或未成交挂单。
 *
 * 为什么单独抽出来：`checkRisk()` 在 paper 角色下返回 null（不读交易所账户），
 * `checkEvents()` 若只看实盘快照就会认为「永远空仓」，`h4-close`（仅持仓时关心的
 * 4 小时收盘复核）永远不触发。这里用虚拟账本自己的状态判断。
 */
export function paperStatusHasExposure(status: PaperStatusLite | null | undefined): boolean {
  if (!status) return false;
  return Boolean(status.position) || (status.open_orders?.length ?? 0) > 0;
}

export interface BackendOptions {
  /** `paper` = 模拟盘后端（独立锁/状态/日志，可用 btc_paper_* 虚拟开平仓） */
  role?: BackendRole;
}

export async function runBtcBackend(
  options: BackendOptions = {},
): Promise<void> {
  const home = getBtcHome();
  const role: BackendRole = options.role ?? "live";
  const paper = role === "paper";
  // 工具（btc_schedule / btc_paper_*）据此判断操作哪个角色的队列
  process.env.XZH_BTC_ROLE = role;

  const lock = await acquireBackendLock(home, role);
  if (!lock.ok) {
    log(
      `已有 btc 后端在运行${lock.pid ? `（pid ${lock.pid}）` : ""}，本进程退出。`,
    );
    return;
  }

  const inspectEnabled =
    (process.env.BTC_INSPECT_ENABLED ?? "1").trim() !== "0";
  // 让 btc_schedule 知道这次调用来自后台巡检（用于区分前台手动改期）
  if (inspectEnabled) process.env.XZH_BTC_INSPECT = "1";

  const syncIntervalMin = clampNumber(
    Number(process.env.BTC_SYNC_INTERVAL_MIN ?? DEFAULT_SYNC_INTERVAL_MIN),
    1,
    1440,
  );

  /**
   * **先写状态，再做网络探测**。
   *
   * 拉起方（TUI / 微信 `/start` / 模式 ensureService）是「状态文件出现 = 就绪」，
   * 而 `ensureBtcNetwork()` 在直连不通时要逐条探代理，耗时 3–9 秒 —— 旧顺序
   * （探测完才写状态）会让 3 秒的等待超时，报「启动失败」，可后端其实活得好好的。
   * 现在锁到手就先落一份 `mode: "starting"`，探测完再改成 inspect / sync。
   */
  const state: BackendState = {
    pid: process.pid,
    role,
    startedAt: new Date().toISOString(),
    version: VERSION,
    home,
    cycles: 0,
    consecutiveFailures: 0,
    mode: "starting",
    lastError: null,
  };
  writeBackendState(home, state);
  log(`btc ${paper ? "模拟盘" : ""}后端启动中 pid=${process.pid}，目录 ${home}`);

  // 后端是独立进程，必须自己做一次网络引导：它不在 `startChat` 的调用链里，
  // 否则界面里正常、后端一直失败，这种不一致极难排查。
  // 引导策略见 src/btc/network.ts（直连优先，不通再自动找本机代理）。
  const network = await ensureBtcNetwork({ config: loadConfig() });
  for (const note of network.notes) log(note);
  log(
    network.mode === "proxy"
      ? `网络：走代理 ${network.proxy}`
      : network.mode === "direct"
        ? "网络：直连"
        : "网络：不可用（交易所接口连不上）",
  );
  state.mode = inspectEnabled ? "inspect" : "sync";

  let stopping = false;
  let running = false;
  /** 后端启动时间：看门狗判「从没成功过」时的基准，避免刚启动就被叫醒 */
  const backendStartedAt = Date.now();
  /** 叫醒链路的健康状态（探测失败次数 / 最近成功巡检） */
  let watchdogState = readWatchdogState(home, role);
  /** 上次尝试巡检的时间（成功失败都算）：兜底判断用它，避免写盘失败后每分钟重试 */
  let lastAttemptAt = 0;
  /** 上次评估叫醒条件的 5 分钟节流（tick 是 1 分钟一次） */
  let lastTriggerEvalAt = 0;
  /** 上次检查挂单时效的时间（同样 5 分钟一次，避免频繁读账户/起 python） */
  let lastOrderTtlCheckAt = 0;

  const onSignal = (signal: string) => {
    if (stopping) return;
    stopping = true;
    log(`收到 ${signal}，当前轮结束后退出`);
  };
  process.on("SIGTERM", () => onSignal("SIGTERM"));
  process.on("SIGINT", () => onSignal("SIGINT"));

  /** 把队列与叫醒条件现状同步进 state（供面板 / `xzh btc status` 读） */
  const refreshQueueState = (): void => {
    const queue = readScheduleQueue(home, role);
    const next = queue[0] ?? null;
    state.queueSize = queue.length;
    state.nextCheckAt = next?.at;
    state.nextCheckReason = next ? next.reason : "队列为空（到兜底间隔会自行巡检）";

    // 叫醒条件的倒计时：面板要显示「还有多久评估下一次」。
    // lastTriggerEvalAt 为 0 表示刚启动、还没评估过 —— 那一次就是现在。
    const triggers = readTriggers(home, role);
    state.triggerCount = triggers.length;
    state.nextTriggerEvalAt =
      triggers.length === 0
        ? undefined
        : new Date(
            lastTriggerEvalAt > 0
              ? lastTriggerEvalAt + TRIGGER_EVAL_INTERVAL_MS
              : Date.now(),
          ).toISOString();

    writeBackendState(home, state);
  };

  /**
   * 每轮检查一次账户浮亏：触碰硬性风控就落盘触发状态。
   *
   * 为什么放这里而不是面板里：面板可能关着、TUI 可能没开，
   * 而后端是唯一一直在跑的进程 —— 风控不能依赖「用户正好看着屏幕」。
   */
  const checkRisk = async (): Promise<AccountSnapshot | null> => {
    if (paper) return null;
    const snapshot = await fetchAccountSnapshot({ force: true });

    // 连亏只依赖本地账本：账户读不到（网络抖动、密钥临时失效）时也要判，
    // 否则「连续亏三次」这条最该生效的保护会被一次接口失败躲过去
    const settings = readRiskSettings(home);
    const equity = snapshot.ok
      ? (snapshot.wallet?.total ?? 0) + (snapshot.wallet?.unrealized ?? 0)
      : 0;
    // 三个条件一起判：只判持仓亏损的话，「当日亏 15%、连亏 5 次」这种
    // 慢性放血永远不会触发，而那才是最常见的爆仓方式
    const check = checkHardRisk(settings, {
      positionLoss: snapshot.ok ? worstPositionLoss(snapshot) : null,
      consecutiveLosses: consecutiveLosses(home),
      dailyLossPct: snapshot.ok ? dailyLossPct(equity, home) : undefined,
    });
    if (check.triggered) {
      const state = triggerHardRisk(home, check.reason ?? "硬性风控触发", check.detail);
      log(`⚠ 硬性风控触发：${state.reason}${state.detail ? `（${state.detail}）` : ""}`);
    }
    return snapshot;
  };

  /**
   * 检查「确定性的市场时点」与「价格异常波动」。
   *
   * 这两类事情的共同点：**不该等模型想起来**。模型把下次巡检排到 8 小时后，
   * 日线收盘、资金费结算、突发暴跌全错过 —— 那正是「错过行情」的具体形态。
   * 所以由后端每分钟判断一次，命中就直接跑一轮（不占排期队列，
   * 否则每天固定几条 + 持仓时每小时一条，很快把 20 条上限撑爆）。
   */
  /**
   * 模拟盘是否有持仓 / 挂单。
   *
   * `checkRisk()` 在 paper 下直接返回 null（不读交易所账户），如果 `checkEvents()` 只看
   * snapshot 就会认为「永远空仓」→ `h4-close`（4 小时收盘复核，仅持仓时）永远不触发。
   * 这里单独问一次虚拟账本：`paper-status` 的 `position` 与 `open_orders` 才是真实仓位。
   */
  const readPaperStatus = async (): Promise<PaperStatusLite | null> => {
    const result = await runRunner<PaperStatusLite>("paper-status", {}, { timeoutMs: 20_000 });
    if (!result.ok) {
      // 读不到就别假装空仓：按「有仓位」处理，宁可多重一次 4h 复核 / 少报一次清仓
      log(`读取模拟盘仓位失败（${result.error}），按有仓位处理`);
      return null;
    }
    return result.data ?? {};
  };

  /**
   * 清仓检测：与上一轮持仓基线对比，消失的代码 = 已清仓（对齐 A 股 `checkLiquidation()`）。
   *
   * 不用成交账本判断：btc 实盘走 `run/actions.jsonl`、模拟盘只写 Python 账本，
   * 两边的「平仓」都不一定留下可对齐的成交记录；对比持仓本身才覆盖全部来源。
   */
  const checkLiquidation = (codes: string[], at: number): string[] => {
    const name = `positions-${role}`;
    const previous = readBaseline(home, name);
    const closed = closedSince(previous, codes);
    if (!previous || !sameCodes(previous.codes, codes)) {
      writeBaseline(home, codes, new Date(at), name);
    }
    return closed;
  };

  /** 清仓后跑一轮复盘：不计入监控叫醒限流（清仓不频繁，且必须记录） */
  const runLiquidationReview = async (codes: string[]): Promise<void> => {
    running = true;
    try {
      await runInspect({
        reason: `清仓复盘：${codes.join("、")}`,
        triggerNote: liquidationNote(codes, "btc_policy"),
      });
    } catch (err) {
      state.lastError = err instanceof Error ? err.message : String(err);
      log(`清仓复盘异常：${state.lastError}`);
    } finally {
      running = false;
      refreshQueueState();
    }
  };

  /**
   * 实盘：持仓 + 交易所实际挂着的保护单 → 保护监控的输入。
   *
   * 止损价取**交易所那张条件单**（STOP_MARKET / TAKE_PROFIT_MARKET），
   * 而不是模型记忆里的 `invalidation` —— 只有交易所的单会在没人看盘时真正成交；
   * 记忆与实挂不一致，正是要叫醒的情形（`hasStopOrder=false`）。
   */
  const liveProtectivePositions = (
    snapshot: AccountSnapshot | null,
  ): ProtectivePosition[] | null => {
    // 快照失败 = **不知道**仓位，不是「空仓」：返回 null 让调用方整轮跳过，
    // 否则会把保护状态当成「已平仓」清掉，下一轮重新记 2R 基准（重复叫醒）。
    if (!snapshot?.ok) return null;
    return snapshot.positions.map((position) => {
      const protectiveOrders = snapshot.orders.filter(
        (order) => order.symbol === position.symbol && isProtectiveOrder(order),
      );
      // 止损价只认 STOP 类：TAKE_PROFIT 的 stopPrice 是止盈目标，拿它当止损会反向报警
      const stopOrder = protectiveOrders.find(
        (order) => order.type.toUpperCase().includes("STOP") && order.stopPrice > 0,
      );
      return {
        symbol: position.symbol,
        side: position.side,
        entryPrice: position.entryPrice,
        stopPrice: stopOrder?.stopPrice ?? null,
        hasStopOrder: protectiveOrders.length > 0,
        price: position.markPrice,
      };
    });
  };

  /** 模拟盘仓位（`paper-status` 的 `position`，字段与 `paper.py::status` 一致） */
  interface PaperPositionLite {
    side?: string;
    entry_price?: number;
    stop_price?: number | null;
  }

  /**
   * 模拟盘：虚拟账本的持仓 → 保护监控的输入。
   *
   * `paper.py` 只存 `stop_price`、**不会自动成交**（`try_fill` 不判止损），
   * 所以纸面止损是否「真的会发生」，完全取决于这条叫醒。
   */
  const paperProtectivePositions = (
    status: PaperStatusLite | null,
  ): ProtectivePosition[] | null => {
    // 读不到虚拟账本：返回 null（跳过本轮，既不假装空仓，也不清掉保护状态）
    if (!status) return null;
    const position = status.position as PaperPositionLite | null | undefined;
    if (!position || (position.side !== "long" && position.side !== "short")) return [];
    const entryPrice = Number(position.entry_price);
    const price = Number(status.price);
    if (!Number.isFinite(entryPrice) || !Number.isFinite(price)) return [];
    const stop = Number(position.stop_price);
    const stopPrice = Number.isFinite(stop) && stop > 0 ? stop : null;
    return [
      {
        symbol: process.env.BTC_SYMBOL?.trim() || "BTC/USDT",
        side: position.side,
        entryPrice,
        stopPrice,
        // 模拟盘没有交易所条件单，它的「保护单」就是账本里的 stop_price：
        // 没记止损价 = 纸面裸奔，同样要叫醒模型补上。
        hasStopOrder: stopPrice !== null,
        price,
      },
    ];
  };

  /**
   * 持仓保护评估（`run/protective-*.json`）。
   *
   * 命中返回叫醒理由；`commit` **只在巡检成功后**才落盘 —— 巡检失败要保留旧状态，
   * 下一分钟继续叫（与叫醒条件同一约定）。监控不执行任何交易动作。
   */
  const checkProtective = (
    positions: ProtectivePosition[],
    now: number,
  ): { reason: string; triggerNote: string; commit: () => void } | null => {
    if (positions.length === 0) {
      // 空仓顺手清理残留状态：否则下次开仓会继承上一笔的「2R 已叫醒」标记
      const current = readProtectiveState(home, role);
      if (Object.keys(current.positions).length > 0) {
        writeProtectiveState(home, { version: 1, positions: {} }, role);
      }
      return null;
    }

    const state = readProtectiveState(home, role);
    const { hits, next } = evaluateProtective(positions, state, now);

    if (hits.length === 0) {
      // 没有命中也要记下「2R 的基准止损」：否则等到第一次命中时才记，
      // 中途模型移动过止损，2R 目标就跟着漂了（这恰恰是它最不该漂的地方）。
      const armed = Object.keys(next.positions).some((key) => {
        const before = state.positions[key];
        const after = next.positions[key];
        return (
          before === undefined ||
          before.entryStop !== after.entryStop ||
          before.entryPrice !== after.entryPrice
        );
      });
      if (armed) writeProtectiveState(home, next, role);
      return null;
    }

    const reason = hits.map((hit) => hit.reason).join("；");
    const triggerNote =
      hits.map((hit) => `- ${hit.note}`).join("\n") +
      "\n\n（以上由保护监控叫醒；监控**不执行交易**，买卖仍由你判断后调用工具。）";
    log(`保护监控命中：${hits.map(describeProtectiveHit).join("；")}`);
    return {
      reason: `保护监控：${reason}`,
      triggerNote,
      commit: () => writeProtectiveState(home, next, role),
    };
  };

  const checkEvents = async (
    hasExposure: boolean,
  ): Promise<{ reason: string; price?: number; triggerNote?: string } | null> => {
    const now = Date.now();
    const events = readEventsState(home);

    const event = dueMarketEvent(now, {
      hasPosition: hasExposure,
      lastHandled: events.lastHandled ?? {},
    });
    if (event) {
      // 同一时刻的多个事件（00:00 = 日线收盘 + 资金费）一起标记，
      // 否则下一分钟另一个类型又会满足条件、再烧一轮模型
      const marks: Record<string, number> = { ...(events.lastHandled ?? {}) };
      for (const kind of [event.kind, ...event.sameInstant]) {
        marks[kind] = event.at;
      }
      events.lastHandled = marks as typeof events.lastHandled;
      writeEventsState(home, events);
      log(`市场事件：${event.reason}`);
      // 必须把「谁叫醒的」带进提示词：只写日志的话，模型会当成常规巡检回一句「无变化」
      return { reason: event.reason, triggerNote: `市场事件：${event.reason}` };
    }

    // 波动判定：与「上次巡检时的价格」比，而不是与上一分钟比（噪音太大）
    let price: number | undefined;
    try {
      const ticker = await activeExchange(home).exchange.fetchTicker(
        process.env.BTC_SYMBOL?.trim() || "BTC/USDT",
      );
      price = ticker.price;
    } catch {
      // 取不到价就跳过波动判断：网络抖动不该被当成行情异动
      return null;
    }

    const check = volatilityDue({
      price,
      lastPrice: events.lastPrice,
      lastTriggeredAt: events.lastVolatilityAt,
      now,
    });
    if (!check.due) return null;

    events.lastVolatilityAt = now;
    // 立刻把基准价推到当前值：否则价格持续偏离时会连着触发
    events.lastPrice = price;
    writeEventsState(home, events);
    log(`价格波动：${check.changePct.toFixed(2)}%，提前巡检`);
    return {
      reason: volatilityReason(check.changePct),
      price,
      triggerNote:
        `价格异常波动：较上次巡检 ${check.changePct >= 0 ? "+" : ""}${check.changePct.toFixed(2)}%` +
        `（阈值 ${DEFAULT_VOLATILITY_PCT}%），由代码提前叫醒`,
    };
  };

  /**
   * 检查用户/模型设的「叫醒条件」（`run/triggers.json`）。
   *
   * 与市场事件的分工：市场事件是代码自己认定的关键时点，这里是人给的条件。
   * 评估成本刻意压低：价格用一次 ticker，指标用本地库一次 probe；
   * **只有命中才调模型**，所以 5 分钟一次也不会烧 token。
   *
   * 命中即把条件记入状态（一次性条件直接失效），并把「谁叫醒的」带给巡检 ——
   * 否则模型只会看到一次莫名其妙的常规巡检，容易答一句「无变化」就排下一次。
   */
  const checkTriggers = async (): Promise<{
    reason: string;
    price?: number;
    triggerNote?: string;
    /** 巡检成功后才执行：写回命中（一次性条件在此失效） */
    commit: () => void;
  } | null> => {
    const now = Date.now();
    if (now - lastTriggerEvalAt < TRIGGER_EVAL_INTERVAL_MS) return null;

    const triggers = readTriggers(home, role);
    if (triggers.length === 0) return null;
    // 先占住这一轮：即使取价/算指标失败，也等到下个 5 分钟再试，
    // 否则网络抖动时会变成每分钟都起一次 python
    lastTriggerEvalAt = now;

    // 公式条件也可能引用实时价（`price` 变量），所以它也要求取一次 ticker
    const formulaTriggers = triggers.filter(
      (item) => item.kind === "formula" && typeof item.expression === "string",
    );
    const needPrice =
      triggers.some((item) => item.kind === "price") || formulaTriggers.length > 0;
    let price: number | undefined;
    if (needPrice) {
      try {
        const ticker = await activeExchange(home).exchange.fetchTicker(
          process.env.BTC_SYMBOL?.trim() || "BTC/USDT",
        );
        price = ticker.price;
      } catch {
        // 取不到价只影响价格条件；指标条件仍然可以判
        log("叫醒条件：取价失败，本轮跳过价格条件");
      }
    }

    const frames = [
      ...new Set([
        ...triggers
          .filter((item) => item.kind === "indicator")
          .map((item) => item.timeframe ?? "1h"),
        // 公式可能同时引用 1h/4h/1d，统一取三档（probe 只读本地库，成本可忽略）
        ...(formulaTriggers.length > 0 ? (["1h", "4h", "1d"] as const) : []),
      ]),
    ];
    const indicators: Record<string, number | null> = {};
    const formulas: Record<string, number> = {};
    const formulaErrors: Record<string, string> = {};
    if (frames.length > 0 || formulaTriggers.length > 0) {
      const probe = await runRunner<Record<string, unknown>>(
        "probe",
        {
          timeframes: frames,
          ...(formulaTriggers.length > 0
            ? {
                // 公式求值在计算层（AST 白名单），Node 侧只传表达式拿结果
                formulas: formulaTriggers.map((item) => ({
                  id: item.id,
                  expression: item.expression,
                })),
                price,
              }
            : {}),
        },
        { timeoutMs: 30_000 },
      );
      if (probe.ok) {
        for (const tf of frames) {
          const snap = probe.data?.[tf] as
            | (Record<string, unknown> & { error?: string })
            | undefined;
          if (!snap || snap.error) continue;
          for (const name of ["rsi", "adx", "ma_gap_pct", "macd_hist"]) {
            const value = snap[name];
            if (typeof value === "number" && Number.isFinite(value)) {
              indicators[indicatorKey(tf, name)] = value;
            }
          }
        }
        const results = (probe.data?.formulas ?? {}) as Record<
          string,
          { value?: number; error?: string }
        >;
        for (const [id, item] of Object.entries(results)) {
          if (typeof item?.value === "number") formulas[id] = item.value;
          else if (typeof item?.error === "string") formulaErrors[id] = item.error;
        }
      } else {
        log(`叫醒条件：指标探测失败（${probe.error}）`);
      }
      // 看门狗：探测失败次数要落盘 —— 连续失败意味着指标条件已经静默失效
      watchdogState = recordProbeResult(watchdogState, probe.ok, now);
      writeWatchdogState(home, watchdogState, role);
    }
    const observation = { price, indicators, formulas, now };
    // 链式条件的进度要落盘，所以用带 states 的版本
    const evaluation = evaluateTriggersDetailed(triggers, observation);
    const hits: TriggerHit[] = evaluation.hits;

    // 求值失败要写回条件本身：否则它只是「永远不命中」，用户看不出来。
    // 必须在 recordEvaluation **之后** —— 它会按内存里的旧对象整份写回，
    // 先写 lastError 会被随后那次覆盖掉（这个顺序错了就等于没记）。
    const flushFormulaErrors = (): void => {
      if (Object.keys(formulaErrors).length > 0) {
        markTriggerErrors(home, formulaErrors, role);
      }
    };

    if (hits.length === 0) {
      // 未命中：只回写观测值（用户能看到「离条件多远」），不动条件本身
      recordEvaluation(home, triggers, observation, [], role, evaluation.states);
      flushFormulaErrors();
      refreshQueueState();
      return null;
    }

    // 命中时**先不落盘**：一次性条件一旦删除，这轮巡检失败（超时/限流）就再也不会叫了。
    // 由调用方在巡检成功后执行 commit；失败时条件原样保留，下一轮会再叫。
    const detail = hits.map((hit) => describeHit(hit)).join("；");
    log(`叫醒条件命中：${detail}`);
    return {
      reason: `叫醒条件命中：${detail}`,
      price,
      triggerNote: hits.map((hit) => describeHit(hit)).join("\n"),
      commit: () => {
        for (const hit of hits) {
          auditTrigger("hit", role, hit.trigger, {
            actor: "system",
            observed: hit.actual,
          });
        }
        recordEvaluation(home, triggers, observation, hits, role, evaluation.states);
        flushFormulaErrors();
        refreshQueueState();
      },
    };
  };

  /**
   * 检查「挂单时效」：超时且仍未成交 / 只部分成交 → 叫醒一轮巡检处理。
   *
   * 为什么要代码来管：模型把巡检定在 8 小时后，这单会一直挂在盘上等一个
   * 已经不成立的价格；「单子还在不在、成交了多少」只有实时账户知道，
   * 不能靠模型记性。叫醒只把问题摆到眼前，撤单/改价仍由模型决定。
   */
  const checkOrderTtl = async (
    snapshot: AccountSnapshot | null,
  ): Promise<{
    reason: string;
    orderNote: string;
    /** 巡检成功后才执行：把「已叫醒」落盘（失败则保留，下一轮再叫） */
    commit: () => void;
  } | null> => {
    const now = Date.now();
    if (now - lastOrderTtlCheckAt < ORDER_TTL_CHECK_INTERVAL_MS) return null;
    lastOrderTtlCheckAt = now;

    const actions = readActions(home);
    // 开仓单与平仓单都算：平仓单超时意味着「仓位还在」，更需要账户快照
    const livePending = actions.some(
      (item) =>
        (item.kind === "open" || item.kind === "close") &&
        item.status === "pending" &&
        item.expiresAt,
    );

    // 实盘必须能读到挂单，否则分不清「还在盘上」与「已成交 / 已撤销」
    if (!paper && livePending && !snapshot?.ok) return null;

    let paperOrders: PaperOpenOrder[] = [];
    if (paper) {
      const result = await runRunner<{ orders: PaperOpenOrder[] }>(
        "paper-expired",
        {},
        { timeoutMs: 20_000 },
      );
      if (result.ok) {
        paperOrders = result.data?.orders ?? [];
      } else {
        log(`挂单时效：读取模拟盘过期挂单失败（${result.error}）`);
      }
    }

    const events = readEventsState(home);
    const expired = findExpiredOrders({
      actions: paper ? [] : actions,
      paperOrders,
      snapshot: paper ? null : snapshot,
      now,
      notified: events.orderTtlNotified ?? {},
    });
    if (expired.length === 0) return null;

    const detail = describeExpiredOrders(expired);
    log(`挂单超时：${expired.length} 张\n${detail}`);
    return {
      reason: `挂单超过时效仍未成交（${expired.length} 张）`,
      orderNote: detail,
      // 先不落盘：巡检失败时保持「未叫醒」，下一轮还会再叫。
      // 落盘时顺手清掉 7 天前的键，避免文件越写越大。
      commit: () => {
        const current = readEventsState(home);
        const cutoff = now - 7 * 24 * 3_600_000;
        const marks: Record<string, string> = {};
        for (const [key, at] of Object.entries(current.orderTtlNotified ?? {})) {
          const parsed = Date.parse(at);
          if (!Number.isNaN(parsed) && parsed >= cutoff) marks[key] = at;
        }
        for (const order of expired) marks[order.key] = new Date(now).toISOString();
        current.orderTtlNotified = marks;
        writeEventsState(home, current);
      },
    };
  };

  /** 跑一轮巡检；`trigger` 说明这一轮为什么被叫醒（队列 / 市场事件 / 兜底） */
  const runInspect = async (
    trigger: {
      reason: string;
      price?: number;
      /** 叫醒条件的具体内容（注入提示词） */
      triggerNote?: string;
      /** 超时挂单的明细（注入提示词） */
      orderNote?: string;
      /** 行情获取连续失败的说明（注入提示词，要求排查原因） */
      marketNote?: string;
    } | null,
    /**
     * `review` = 叫醒复核（叫醒条件命中 / 挂单超时）：短提示词 + 4 次工具预算，
     * 只看「条件还成不成立」，不重跑全量。市场事件与常规排期仍走 `full`。
     */
    mode: "full" | "review" = "full",
  ): Promise<boolean> => {
    lastAttemptAt = Date.now();
    /** 本轮耗时：面板要能看出「最近是不是变慢了」，只记在日志里没人会去翻 */
    const inspectStartedAt = Date.now();
    log(trigger ? `触发巡检：${trigger.reason}` : "队列为空，按兜底规则巡检");

    // 风控告警只送一次：送来送去会让每轮巡检都在「重估」，反而没人做事
    const riskState = readRiskState(home);
    const riskAlert =
      riskState.triggered && !riskState.delivered
        ? { reason: riskState.reason, detail: riskState.detail }
        : undefined;

    const result = await runInspectCycle({
      log,
      paper,
      mode,
      riskAlert,
      triggerNote: trigger?.triggerNote,
      orderNote: trigger?.orderNote,
      marketNote: trigger?.marketNote,
    });
    if (result.ok && riskAlert) markRiskDelivered(home);
    if (result.ok) {
      // 看门狗：只有**成功**的一轮才算「链路还活着」（失败/超时正是它要抓的情形）
      watchdogState = recordInspectOk(watchdogState, Date.now());
      writeWatchdogState(home, watchdogState, role);
    }
    const elapsedMs = Date.now() - inspectStartedAt;
    const elapsedText =
      elapsedMs >= 60_000
        ? `${Math.floor(elapsedMs / 60_000)}m${Math.round((elapsedMs % 60_000) / 1000)}s`
        : `${Math.round(elapsedMs / 1000)}s`;
    state.lastInspectMs = elapsedMs;
    state.lastInspectTools = result.toolCalls;
    state.riskTriggered = riskState.triggered;
    state.riskReason = riskState.reason;
    state.cycles = (state.cycles ?? 0) + 1;

    if (result.ok) {
      state.consecutiveFailures = 0;
      state.lastInspectAt = new Date().toISOString();
      state.lastInspectSummary = result.summary.slice(0, SUMMARY_LIMIT);
      state.lastError = null;

      // 记下这一轮的价格作为下次波动比较的基准（没有价格时保留旧值）
      if (trigger?.price) {
        const events = readEventsState(home);
        events.lastPrice = trigger.price;
        writeEventsState(home, events);
      }

      const next = nextScheduledEntry(home, role);
      appendInspectLog(
        home,
        [
          `触发：${trigger?.reason ?? "兜底（队列为空）"}`,
          `工具调用：${result.toolCalls}`,
          `下次计划：${next ? `${next.at}（${next.reason}）` : "模型未排期"}`,
          "",
          "结论：",
          result.summary || "（模型没有输出文字结论）",
        ].join("\n"),
      );
      log(
        `巡检完成（${result.toolCalls} 次工具调用，耗时 ${elapsedText}）；` +
          (next ? `下一条计划 ${next.at}` : "队列已空，等待兜底"),
      );
      return true;
    } else {
      const failures = (state.consecutiveFailures ?? 0) + 1;
      state.consecutiveFailures = failures;
      state.lastError = result.error ?? "巡检失败";

      // 失败也要把「下次」写进队列：否则队列空 → 一分钟后就兜底重跑，会变成烧钱循环
      const backoff = Math.min(120, 15 * 2 ** Math.min(failures - 1, 3));
      const pushed = pushSchedule(
        home,
        {
        minutes: backoff,
        reason: `巡检失败（连续 ${failures} 次），退避 ${backoff} 分钟`,
        origin: "inspect",
        slot: "next",
        },
        role,
      );
      log(
        `巡检失败（耗时 ${elapsedText}）：${state.lastError}；${backoff} 分钟后重试（${pushed.entry.at}）`,
      );
      appendInspectLog(
        home,
        [`巡检失败（连续 ${failures} 次）：${state.lastError}`, `重试：${pushed.entry.at}`].join(
          "\n",
        ),
      );
      // 失败时**不**执行 commit：一次性条件不删除、超时标记不写盘，
      // 下一轮还会再叫 —— 否则「巡检失败一次」就等于永久静音。
      return false;
    }
  };

  /**
   * 按固定间隔同步行情（**与是否巡检无关**）。
   *
   * 以前只在 `BTC_INSPECT_ENABLED=0` 时同步，等于「巡检模式下行情靠模型自觉」——
   * 而三周期打分、1h 机会评分、触发器指标全都读本地库，数据过期时这些结论全是错的
   * （典型表现：1h 停在几小时前，RSI/ADX 还是旧值）。
   *
   * 失败也节流：用独立的 `lastSyncAttemptAt`，否则网络断时会每分钟重试，
   * 也会把巡检兜底的 `lastAttemptAt` 提前，导致「队列空也不兜底」。
   */
  let lastSyncAttemptAt = 0;

  // ── 行情健康：连续失败要叫醒模型排查（用户设定：连续两次） ──
  let marketFailures = 0;
  let marketAlerted = false;
  let lastMarketHealthAt = 0;
  let lastMarketOkAt: string | undefined;
  let lastMarketError: string | undefined;

  const recordMarketOk = (): void => {
    marketFailures = 0;
    marketAlerted = false;
    lastMarketError = undefined;
    lastMarketOkAt = new Date().toISOString();
    state.marketFailures = 0;
    state.lastMarketError = undefined;
    state.lastMarketOkAt = lastMarketOkAt;
  };

  const recordMarketFail = (error: string): void => {
    marketFailures += 1;
    lastMarketError = error;
    state.marketFailures = marketFailures;
    state.lastMarketError = error;
    log(`行情获取失败（连续 ${marketFailures} 次）：${error}`);
  };

  /**
   * 每 5 分钟探一次行情（ticker）。
   *
   * 与 K 线同步共用同一个失败计数器：只盯同步的话，最坏要 30 分钟才发现故障；
   * 只盯 ticker 的话，K 线接口单独坏掉又看不出来。
   */
  const checkMarketHealth = async (now: number): Promise<void> => {
    if (now - lastMarketHealthAt < MARKET_HEALTH_INTERVAL_MS) return;
    lastMarketHealthAt = now;
    try {
      const ticker = await activeExchange(home).exchange.fetchTicker(
        process.env.BTC_SYMBOL?.trim() || "BTC/USDT",
      );
      if (!(ticker.price > 0)) throw new Error("返回的价格不是正数");
      recordMarketOk();
    } catch (err) {
      recordMarketFail(err instanceof Error ? err.message : String(err));
    }
    writeBackendState(home, state);
  };
  const runSyncIfDue = async (now: number): Promise<boolean> => {
    const last = Math.max(
      state.lastSyncAt ? Date.parse(state.lastSyncAt) : 0,
      lastSyncAttemptAt,
    );
    if (last && now - last < syncIntervalMin * 60_000) return false;

    lastSyncAttemptAt = now;
    const result = await syncMarketData({ log });
    state.cycles = (state.cycles ?? 0) + 1;
    if (result.error) {
      state.lastError = result.error;
      recordMarketFail(result.error);
      log(`同步失败：${result.error}`);
    } else {
      state.lastError = null;
      state.lastSyncAt = new Date().toISOString();
      state.lastSyncWritten = result.written;
      recordMarketOk();
      log(`同步完成，写入 ${result.written} 根`);
    }
    writeBackendState(home, state);
    return true;
  };

  /**
   * 监控叫醒的频率上限：10 分钟内最多 2 次。
   *
   * TTL 与叫醒条件各自去重，但「多条条件 + 多张挂单」可以连着叫醒，
   * 短时间多轮模型调用纯属烧钱。超限就留到下一轮 —— 条件与挂单都还在，不会丢。
   */
  let monitorWakeWindowAt = 0;
  let monitorWakeCount = 0;
  const monitorWakeAllowed = (now: number): boolean => {
    if (now - monitorWakeWindowAt > 10 * 60_000) {
      monitorWakeWindowAt = now;
      monitorWakeCount = 0;
    }
    if (monitorWakeCount >= 2) return false;
    monitorWakeCount += 1;
    return true;
  };

  const tick = async (): Promise<void> => {
    if (stopping || running) return;
    const now = Date.now();

    // 对话内 `/stop`：暂停自动巡检与自动交易。进程与队列都保留，
    // 风控检查继续跑（用户可能手动开了仓，浮亏一样要监控）。
    const pause = readPause(home);
    state.paused = pause.paused;
    if (pause.paused) {
      await checkRisk();
      refreshQueueState();
      return;
    }

    // 风控与巡检模式无关：`BTC_INSPECT_ENABLED=0` 只是省 token、不做决策，
    // 不代表可以不管风险 —— 用户完全可能在前台手动交易，浮亏一样要监控。
    const snapshot = await checkRisk();

    // 同步与巡检模式无关：巡检模式下模型不一定每轮都 btc_sync，
    // 而所有指标都读本地库 —— 数据过期等于策略算错。
    await runSyncIfDue(now);
    // 行情健康与巡检模式无关：数据拉不到时，任何结论都建立在旧 K 线上
    await checkMarketHealth(now);

    if (!inspectEnabled) {
      refreshQueueState();
      return;
    }

    // 硬性风控是唯一「自动执行」的一层（停手 + 落盘），但它也必须**叫醒**巡检：
    // 只写状态文件的话，下一轮巡检可能在 8 小时后。这里不计入监控叫醒限流 ——
    // 硬性风控很久才触发一次，且必须让模型看到；`risk-state.delivered` 保证只叫一次。
    const riskState = readRiskState(home);
    if (riskState.triggered && !riskState.delivered) {
      running = true;
      try {
        await runInspect({ reason: `硬性风控触发：${riskState.reason ?? "未知原因"}` });
      } catch (err) {
        state.lastError = err instanceof Error ? err.message : String(err);
        log(`巡检异常：${state.lastError}`);
      } finally {
        running = false;
      }
      refreshQueueState();
      return;
    }

    // 连续两次拿不到行情 → 叫醒模型排查（用户设定：不是等下一次常规巡检，
    // 那可能是几小时后，期间还可能按旧数据下单）
    if (shouldAlertMarket(marketFailures, marketAlerted)) {
      if (!monitorWakeAllowed(now)) {
        log("行情故障叫醒已达 10 分钟上限，本轮跳过");
        refreshQueueState();
        return;
      }
      running = true;
      let ok = false;
      try {
        ok = await runInspect({
          reason: `行情获取连续失败 ${marketFailures} 次`,
          marketNote:
            `连续失败 ${marketFailures} 次；最近错误：${lastMarketError ?? "未知"}\n` +
            `最后一次成功：${lastMarketOkAt ?? "启动以来没有成功过"}`,
        });
      } catch (err) {
        state.lastError = err instanceof Error ? err.message : String(err);
        log(`巡检异常：${state.lastError}`);
      } finally {
        running = false;
        refreshQueueState();
      }
      // 只有巡检真的跑成功才标记「已叫醒」；失败则下一轮再叫
      if (ok) marketAlerted = true;
      return;
    }

    // 清仓检测：先看持仓有没有「从有到无」（清仓后必须复盘 + 写策略 + 记录）。
    // 实盘读账户快照、模拟盘读虚拟账本；读不到（快照失败 / runner 报错）就跳过这一轮，
    // 绝不把「读不到」当「已清仓」。
    const paperStatus = paper ? await readPaperStatus() : null;
    const positionCodes = paper
      ? paperStatus === null
        ? null
        : paperStatus.position
          ? [process.env.BTC_SYMBOL?.trim() || "BTC/USDT"]
          : []
      : snapshot?.ok
        ? snapshot.positions.map((position) => position.symbol)
        : null;
    if (positionCodes !== null) {
      const liquidated = checkLiquidation(positionCodes, now);
      if (liquidated.length > 0) {
        await runLiquidationReview(liquidated);
        return;
      }
    }

    // 持仓保护（用户设定：监控只叫醒，不交易）：止损击穿 / 保护单缺失 / 到 2R。
    // 放在市场事件与排期之前 —— 这三类比「该不该开新仓」更急，而且频率很低
    // （2R 每笔一次、止损击穿 30 分钟冷却、保护单缺失 60 分钟冷却）。
    const protectivePositions = paper
      ? paperProtectivePositions(paperStatus)
      : liveProtectivePositions(snapshot);
    // null = 仓位未知（快照/账本读不到），这一轮不判也不清状态
    const protectiveHit =
      protectivePositions === null ? null : checkProtective(protectivePositions, now);
    if (protectiveHit) {
      if (!monitorWakeAllowed(now)) {
        log("保护监控叫醒已达 10 分钟上限，本轮跳过");
        refreshQueueState();
        return;
      }
      running = true;
      let ok = false;
      try {
        // `review`：只看「仓位/保护单还成不成立」，不重跑全量分析
        ok = await runInspect(
          { reason: protectiveHit.reason, triggerNote: protectiveHit.triggerNote },
          "review",
        );
      } catch (err) {
        state.lastError = err instanceof Error ? err.message : String(err);
        log(`巡检异常：${state.lastError}`);
      } finally {
        running = false;
      }
      if (ok) protectiveHit.commit();
      refreshQueueState();
      return;
    }

    // 市场事件优先于队列：日线收盘/资金费/暴跌这类时刻比常规排期更该立刻看。
    // 而且这里**不能**先 takeDueSchedule —— 取出即出队，若事件又抢先跑，
    // 那条到期的计划就被吃掉了（既没执行也不会再排）。
    // 实盘看账户快照，模拟盘单独问虚拟账本 —— 后者在 checkRisk() 里是 null
    const hasExposure = paper
      ? paperStatus === null
        ? true
        : paperStatusHasExposure(paperStatus)
      : (snapshot?.positions.length ?? 0) > 0 || (snapshot?.orders.length ?? 0) > 0;
    const eventTrigger = await checkEvents(hasExposure);
    if (eventTrigger) {
      running = true;
      try {
        await runInspect(eventTrigger);
      } catch (err) {
        state.lastError = err instanceof Error ? err.message : String(err);
        log(`巡检异常：${state.lastError}`);
      } finally {
        running = false;
        refreshQueueState();
      }
      return;
    }

    // 挂单时效：超时未成交/只部分成交 → 叫醒一轮，让模型决定撤单/改价/继续等
    const ttlTrigger = await checkOrderTtl(snapshot);
    if (ttlTrigger) {
      if (!monitorWakeAllowed(now)) {
        log("监控叫醒已达 10 分钟上限，本轮跳过（条件保留，下一轮再试）");
        refreshQueueState();
        return;
      }
      running = true;
      let ok = false;
      try {
        ok = await runInspect(ttlTrigger, "review");
      } catch (err) {
        state.lastError = err instanceof Error ? err.message : String(err);
        log(`巡检异常：${state.lastError}`);
      } finally {
        running = false;
        refreshQueueState();
      }
      // 只有巡检成功才把「已叫醒」落盘；失败则保留，下一轮再叫
      if (ok) ttlTrigger.commit();
      return;
    }

    // 用户/模型设的叫醒条件：5 分钟节流，命中就立刻跑一轮（不占排期队列）
    const triggerHit = await checkTriggers();
    if (triggerHit) {
      if (!monitorWakeAllowed(now)) {
        log("监控叫醒已达 10 分钟上限，本轮跳过（条件保留，下一轮再试）");
        refreshQueueState();
        return;
      }
      running = true;
      let ok = false;
      try {
        ok = await runInspect(triggerHit, "review");
      } catch (err) {
        state.lastError = err instanceof Error ? err.message : String(err);
        log(`巡检异常：${state.lastError}`);
      } finally {
        running = false;
        refreshQueueState();
      }
      if (ok) triggerHit.commit();
      return;
    }

    // 看门狗：只在「叫醒链路可能已经死了」时介入（探测连续失败 / 探测陈旧 /
    // 8 小时没有一次成功巡检）。这是保险丝，不承担任何风控或行情判断 ——
    // 排期正常时它永远不该命中。
    const expectProbe = readTriggers(home, role).some(
      (item) => item.kind === "indicator" || item.kind === "formula",
    );
    const watchdogHit = evaluateWatchdog(watchdogState, now, {
      expectProbe,
      startedAt: backendStartedAt,
      hasPendingSchedule: nextScheduledEntry(home, role) !== null,
    });
    if (watchdogHit) {
      if (!monitorWakeAllowed(now)) {
        log("看门狗叫醒已达 10 分钟上限，本轮跳过");
        refreshQueueState();
        return;
      }
      running = true;
      let ok = false;
      try {
        ok = await runInspect({
          reason: `看门狗：${watchdogHit.reason}`,
          triggerNote: watchdogHit.note,
        });
      } catch (err) {
        state.lastError = err instanceof Error ? err.message : String(err);
        log(`巡检异常：${state.lastError}`);
      } finally {
        running = false;
      }
      // 看门狗的冷却按「尝试」记，不按「成功」记：这条链路本身可能已经坏了，
      // 每分钟重试只会把失败的超时堆在一起；60 分钟后条件仍在会再叫。
      watchdogState = markWatchdogFired(watchdogState, watchdogHit.kind, now);
      writeWatchdogState(home, watchdogState, role);
      refreshQueueState();
      return;
    }

    const due = takeDueSchedule(home, now, role);
    if (!due) {
      // 队列里还有未到点的计划：老老实实等它，不做兜底 ——
      // 否则「设了 30 分钟后的检查点 → 重启后端」会立刻多跑一轮。
      const hasPending = nextScheduledEntry(home, role) !== null;
      const fallbackDue =
        !hasPending &&
        (lastAttemptAt === 0 ||
          now - lastAttemptAt >= FALLBACK_CHECK_MINUTES * 60_000);
      if (!fallbackDue) {
        refreshQueueState();
        return;
      }
    }

    running = true;
    try {
      await runInspect(
        due
          ? {
              reason: `${due.origin === "manual" ? "前台设置" : "巡检排期"}：${due.reason}`,
            }
          : null,
      );
    } catch (err) {
      // 这里兜住任何未预期异常：定时器不能因为一轮失败就整体停摆
      state.lastError = err instanceof Error ? err.message : String(err);
      log(`巡检异常：${state.lastError}`);
    } finally {
      running = false;
      refreshQueueState();
    }
  };

  writeBackendState(home, state);
  refreshQueueState();
  log(
    `btc ${paper ? "模拟盘" : ""}后端启动 pid=${process.pid}，角色=${role}，模式=${inspectEnabled ? "自主巡检（队列调度）" : "仅数据同步"}` +
      (inspectEnabled ? "" : `（间隔 ${syncIntervalMin} 分钟）`) +
      `，目录 ${home}`,
  );

  const timer = setInterval(() => {
    void tick();
  }, TICK_MS);

  // 启动立刻检查一次：队列里可能已经有到期的计划（上次退出时留下的）
  await tick();

  await new Promise<void>((resolve) => {
    const waiter = setInterval(() => {
      if (stopping && !running) {
        clearInterval(waiter);
        resolve();
      }
    }, 200);
  });

  clearInterval(timer);
  releaseBackendLock(home, role);
  log(`btc ${paper ? "模拟盘" : ""}后端已退出`);
}
