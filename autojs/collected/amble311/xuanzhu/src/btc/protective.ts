import * as fs from "fs";
import * as path from "path";
import { getBtcHome } from "../utils/paths";
import type { ScheduleRole } from "./schedule";

/**
 * 持仓保护监控（`run/protective-{live|paper}.json`）。
 *
 * 解决的问题：巡检间隔可以很长（用户设定：没有兜底或兜底 8 小时以上），
 * 而**交易所的 `STOP_MARKET` 只是静态价** —— 到 2R 该减半、止损价被击穿、
 * 保护单丢了，这些事以前都只写在提示词里「巡检时看一眼」。巡检排到 8 小时后，
 * 这些动作就等于没做。
 *
 * 所以把「持仓是否出事」从提示词搬进代码：后端每分钟用最新价 + 持仓 + 止损价判一次，
 * 命中就叫醒一轮巡检。**只叫醒，不下单** —— 所有交易动作仍由巡检里的模型执行
 * （用户设定，与 `triggers.ts` 同一原则）。唯一的自动执行是 `risk.ts` 的硬性风控，
 * 那是「停手 + 叫醒」，也不平仓。
 *
 * 为什么「派生」而不是「入场时登记」：
 * - 止损价以**交易所实际挂着的保护单**为准，模型移动止损后不必同步第二份数据；
 * - 模拟盘 `paper.py` 只存 `stop_price`、**不会自动成交**（实测 `try_fill` 不判止损），
 *   所以纸面止损完全依赖这条叫醒，派生方式对两个角色是同一套逻辑。
 *
 * 2R 的基准是**首次观测到的止损价**：模型把止损移到成本价之后，2R 不该跟着漂 ——
 * 那会让「到 2R 减半」永远等不到。
 */

export type ProtectiveSide = "long" | "short";
/** `stop_hit` = 现价越过止损；`stop_missing` = 实盘持仓却没有保护单；`target_2r` = 到 2R */
export type ProtectiveKind = "stop_hit" | "stop_missing" | "target_2r";

export interface ProtectivePosition {
  symbol: string;
  side: ProtectiveSide;
  entryPrice: number;
  /** 当前生效的止损价；null = 没有（实盘没挂 / 模拟盘开仓时没给） */
  stopPrice: number | null;
  /**
   * 是否挂着止损保护：实盘看交易所条件单（`preflight.isProtectiveOrder`），
   * 模拟盘看 `paper.py` 记录的 `stop_price`。undefined = 不判（本轮读不到账户）。
   */
  hasStopOrder?: boolean;
  /** 当前标记价 */
  price: number;
}

export interface ProtectiveHit {
  kind: ProtectiveKind;
  symbol: string;
  side: ProtectiveSide;
  /** 人类可读的一行（叫醒理由 / 日志） */
  reason: string;
  /** 注入巡检的明细：现价、入场、止损、2R、已经自动执行了什么 */
  note: string;
}

interface PositionState {
  /** 首次观测到的入场价（与当前偏差 >1% 视为换了一笔，2R 基准重置） */
  entryPrice: number;
  /** 2R 的基准止损价（首次观测值，之后不随移动止损改变） */
  entryStop: number | null;
  /** 一次性条件（`target_2r`）已经叫过 */
  fired: ProtectiveKind[];
  /** 各条件最近一次叫醒时间（冷却用；巡检失败时由调用方不落盘，下一轮重叫） */
  lastFiredAt: Partial<Record<ProtectiveKind, string>>;
  /** 开始监控的时间 */
  armedAt: string;
}

export interface ProtectiveState {
  version: 1;
  positions: Record<string, PositionState>;
}

/** 止损被击穿后重复叫醒的间隔：巡检失败/模型没处理时下一轮还会再叫，但不能每分钟叫 */
export const STOP_HIT_COOLDOWN_MIN = 30;
/** 保护单丢失的重复提醒间隔：一小时一次足够，模型补挂后就消失了 */
export const STOP_MISSING_COOLDOWN_MIN = 60;
/** 2R 减半的目标倍数 */
export const R_MULTIPLE_TARGET = 2;

export function protectiveStatePath(
  home = getBtcHome(),
  role: ScheduleRole = "live",
): string {
  const name = role === "paper" ? "protective-paper.json" : "protective.json";
  return path.join(home, "run", name);
}

function emptyState(): ProtectiveState {
  return { version: 1, positions: {} };
}

/** 兼容读取：坏条目丢弃，不让手改坏的文件把后端拖住 */
export function readProtectiveState(
  home = getBtcHome(),
  role: ScheduleRole = "live",
): ProtectiveState {
  try {
    const parsed = JSON.parse(
      fs.readFileSync(protectiveStatePath(home, role), "utf8"),
    ) as Partial<ProtectiveState>;
    const raw = parsed.positions;
    if (!raw || typeof raw !== "object") return emptyState();
    const positions: Record<string, PositionState> = {};
    for (const [key, value] of Object.entries(raw)) {
      const item = value as Partial<PositionState>;
      if (typeof item?.entryPrice !== "number" || !Number.isFinite(item.entryPrice)) continue;
      const entryStop =
        typeof item.entryStop === "number" && Number.isFinite(item.entryStop)
          ? item.entryStop
          : null;
      const fired = Array.isArray(item.fired)
        ? item.fired.filter((kind): kind is ProtectiveKind => isProtectiveKind(kind))
        : [];
      const lastFiredAt: Partial<Record<ProtectiveKind, string>> = {};
      for (const [kind, at] of Object.entries(item.lastFiredAt ?? {})) {
        if (isProtectiveKind(kind) && typeof at === "string") lastFiredAt[kind] = at;
      }
      positions[key] = {
        entryPrice: item.entryPrice,
        entryStop,
        fired,
        lastFiredAt,
        armedAt: typeof item.armedAt === "string" ? item.armedAt : new Date(0).toISOString(),
      };
    }
    return { version: 1, positions };
  } catch {
    return emptyState();
  }
}

export function writeProtectiveState(
  home: string,
  state: ProtectiveState,
  role: ScheduleRole = "live",
): void {
  const file = protectiveStatePath(home, role);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  const tmp = `${file}.${process.pid}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(state, null, 2)}\n`, "utf8");
  fs.renameSync(tmp, file);
}

function isProtectiveKind(value: unknown): value is ProtectiveKind {
  return value === "stop_hit" || value === "stop_missing" || value === "target_2r";
}

/** 仓位身份：同一代码同一方向视为同一笔（加仓由下方 entryPrice 偏移判断重置） */
function positionKey(position: ProtectivePosition): string {
  return `${position.symbol}|${position.side}`;
}

function cooldownOk(lastAt: string | undefined, now: number, minutes: number): boolean {
  if (!lastAt) return true;
  const at = Date.parse(lastAt);
  if (Number.isNaN(at)) return true;
  return now - at >= minutes * 60_000;
}

function round(value: number): string {
  return value >= 100 ? value.toFixed(1) : value.toFixed(2);
}

export interface ProtectiveEvaluation {
  hits: ProtectiveHit[];
  /** 需要落盘的新状态（无条件时与入参等价，仍可写回以清理已平仓的条目） */
  next: ProtectiveState;
}

/**
 * 评估所有持仓的保护条件。
 *
 * 命中顺序按风险优先级：击穿止损 > 保护单缺失 > 到 2R。
 * 一次评估可以同时命中多条（同一个仓位多条时合并进一次叫醒，由调用方拼 reason）。
 */
export function evaluateProtective(
  positions: ProtectivePosition[],
  state: ProtectiveState,
  now = Date.now(),
): ProtectiveEvaluation {
  const nextPositions: Record<string, PositionState> = {};
  const hits: ProtectiveHit[] = [];

  for (const position of positions) {
    if (!Number.isFinite(position.entryPrice) || position.entryPrice <= 0) continue;
    if (!Number.isFinite(position.price) || position.price <= 0) continue;

    const key = positionKey(position);
    const prev = state.positions[key];
    // 均价变动 >1% = 加仓/减仓换了风险结构：2R 基准重置（宁可多叫一次，不可少叫）
    const samePlan =
      prev !== undefined &&
      Math.abs(prev.entryPrice - position.entryPrice) <= position.entryPrice * 0.01;
    const entryStop = samePlan ? prev.entryStop : position.stopPrice ?? null;
    const fired = samePlan ? [...prev.fired] : [];
    const lastFiredAt = samePlan ? { ...prev.lastFiredAt } : {};

    const direction = position.side === "long" ? 1 : -1;
    // 止损击穿看**当前生效**的止损（模型移动止损后以新价为准）；2R 看首次观测到的止损
    const currentStop = position.stopPrice ?? entryStop;
    const plan: PositionState = {
      entryPrice: position.entryPrice,
      entryStop,
      fired,
      lastFiredAt,
      armedAt: samePlan ? prev.armedAt : new Date(now).toISOString(),
    };

    const push = (hit: ProtectiveHit): void => {
      hits.push(hit);
      plan.lastFiredAt[hit.kind] = new Date(now).toISOString();
    };

    // 1) 止损价被击穿：模拟盘的 stop_price 不会自动成交，实盘则代表交易所的止损单没生效
    if (currentStop !== null && direction * (position.price - currentStop) <= 0) {
      if (cooldownOk(plan.lastFiredAt.stop_hit, now, STOP_HIT_COOLDOWN_MIN)) {
        push({
          kind: "stop_hit",
          symbol: position.symbol,
          side: position.side,
          reason:
            `${position.symbol} ${position.side} 止损价 ${round(currentStop)} 已被击穿` +
            `（现价 ${round(position.price)}，入场 ${round(position.entryPrice)}）`,
          note: buildNote(position, plan, "止损价被击穿：按策略平仓或说明为什么继续持有"),
        });
      }
    }

    // 2) 保护单缺失（只有实盘能判）：持仓还在、交易所却查不到保护单 = 裸奔
    if (position.hasStopOrder === false) {
      if (cooldownOk(plan.lastFiredAt.stop_missing, now, STOP_MISSING_COOLDOWN_MIN)) {
        push({
          kind: "stop_missing",
          symbol: position.symbol,
          side: position.side,
          reason: `${position.symbol} ${position.side} 持仓没有止损保护（未挂保护单 / 未记录止损价）`,
          note: buildNote(position, plan, "保护单缺失：先补挂止损单，再判断是否继续持有"),
        });
      }
    }

    // 3) 到 2R：每个仓位只叫一次（模型减半后把止损移到成本价即可，不再重复打扰）
    if (entryStop !== null && !fired.includes("target_2r")) {
      const risk = Math.abs(position.entryPrice - entryStop);
      const target = position.entryPrice + direction * R_MULTIPLE_TARGET * risk;
      if (risk > 0 && direction * (position.price - target) >= 0) {
        fired.push("target_2r");
        push({
          kind: "target_2r",
          symbol: position.symbol,
          side: position.side,
          reason:
            `${position.symbol} ${position.side} 触及 2R 目标 ${round(target)}` +
            `（入场 ${round(position.entryPrice)} / 初始止损 ${round(entryStop)}）`,
          note: buildNote(position, plan, "到 2R：按策略减半或上移止损"),
        });
      }
    }

    nextPositions[key] = plan;
  }

  // 已平仓的条目不再保留：否则下次开仓会继承上一笔的 2R 已叫醒标记
  const ordered: Record<string, PositionState> = {};
  for (const key of Object.keys(nextPositions)) ordered[key] = nextPositions[key];
  return { hits, next: { version: 1, positions: ordered } };
}

/** 叫醒明细里固定写清「已自动执行：无」——监测规则不交易，避免模型误以为仓位已被处理 */
function buildNote(
  position: ProtectivePosition,
  plan: PositionState,
  advice: string,
): string {
  const stop = plan.entryStop === null ? "未挂" : round(plan.entryStop);
  const risk = plan.entryStop === null ? null : Math.abs(position.entryPrice - plan.entryStop);
  const target =
    risk === null || risk === 0
      ? null
      : position.entryPrice +
        (position.side === "long" ? 1 : -1) * R_MULTIPLE_TARGET * risk;
  const distance =
    plan.entryStop === null ? null : round(Math.abs(position.price - plan.entryStop));
  const parts = [
    `${position.symbol} ${position.side} 入场 ${round(position.entryPrice)} · 现价 ${round(position.price)}`,
    `止损 ${stop}${distance === null ? "" : `（距现价 ${distance}）`}`,
    target === null ? "" : `2R 目标 ${round(target)}`,
    advice,
    "已自动执行：无（监控只叫醒，交易由巡检执行）",
  ];
  return parts.filter(Boolean).join("；");
}

/** 一行摘要（日志 / 面板用） */
export function describeProtectiveHit(hit: ProtectiveHit): string {
  return `${hit.kind}：${hit.reason}`;
}
