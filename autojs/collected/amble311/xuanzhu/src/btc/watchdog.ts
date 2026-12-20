import * as fs from "fs";
import * as path from "path";
import { getBtcHome } from "../utils/paths";
import type { ScheduleRole } from "./schedule";

/**
 * 叫醒链路的健康兜底（`run/watchdog-{live|paper}.json`）。
 *
 * 为什么不是「时间兜底」：巡检间隔由模型自己排（用户设定：兜底 8 小时以上，
 * 甚至不要兜底）。长间隔下真正会出事的是**叫醒链路静默死亡** ——
 * 指标探测连续报错、计算层起不来、行情库停止更新，这时候「没有事件」不等于
 * 「没有风险」，而队列里排着 8 小时后的巡检，谁也不会发现。
 *
 * 所以这里判的是「链路还活着吗」：
 * 1. `probe_failures`：指标探测连续失败 ≥3 次（计算层崩了 / 本地库坏了）；
 * 2. `probe_stale`：明明有指标条件，却 30 分钟没有一次成功的探测；
 * 3. `inspect_silent`：8 小时没有任何一次**成功**的巡检（模型进程卡住、调用全失败）。
 *
 * 命中只叫醒一轮巡检并告警，不做任何交易动作 —— 与本项目其他监控同一原则。
 */

export type WatchdogKind = "probe_failures" | "probe_stale" | "inspect_silent";

export interface WatchdogState {
  version: 1;
  /** 指标探测连续失败次数（成功一次就归零） */
  probeFailures: number;
  /** 最近一次成功的指标探测 */
  lastProbeOkAt?: string;
  /** 最近一次成功的巡检（叫醒 / 排期 / 兜底都算） */
  lastInspectOkAt?: string;
  /** 各原因最近叫醒时间（冷却，避免每分钟重复烧模型） */
  lastFiredAt: Partial<Record<WatchdogKind, string>>;
}

/** 连续失败到这个次数就值得排查：偶发 502 一次不算，连续三次说明链路真坏了 */
export const PROBE_FAILURE_THRESHOLD = 3;
/** 有指标条件时，探测超过这个时长没有成功 → 判定为陈旧 */
export const PROBE_STALE_MIN = 30;
/** 保险丝：多久没有任何成功巡检就强制叫醒（用户设定：兜底 1 小时以上，宁长勿短） */
export const INSPECT_SILENT_HOURS = 8;
/** 同一种健康问题的重复叫醒间隔 */
export const WATCHDOG_COOLDOWN_MIN = 60;

export function watchdogStatePath(
  home = getBtcHome(),
  role: ScheduleRole = "live",
): string {
  const name = role === "paper" ? "watchdog-paper.json" : "watchdog.json";
  return path.join(home, "run", name);
}

function emptyState(): WatchdogState {
  return { version: 1, probeFailures: 0, lastFiredAt: {} };
}

export function readWatchdogState(
  home = getBtcHome(),
  role: ScheduleRole = "live",
): WatchdogState {
  try {
    const parsed = JSON.parse(
      fs.readFileSync(watchdogStatePath(home, role), "utf8"),
    ) as Partial<WatchdogState>;
    const lastFiredAt: Partial<Record<WatchdogKind, string>> = {};
    for (const [kind, at] of Object.entries(parsed.lastFiredAt ?? {})) {
      if (isWatchdogKind(kind) && typeof at === "string") lastFiredAt[kind] = at;
    }
    return {
      version: 1,
      probeFailures:
        typeof parsed.probeFailures === "number" && Number.isFinite(parsed.probeFailures)
          ? Math.max(0, Math.round(parsed.probeFailures))
          : 0,
      lastProbeOkAt:
        typeof parsed.lastProbeOkAt === "string" ? parsed.lastProbeOkAt : undefined,
      lastInspectOkAt:
        typeof parsed.lastInspectOkAt === "string" ? parsed.lastInspectOkAt : undefined,
      lastFiredAt,
    };
  } catch {
    return emptyState();
  }
}

export function writeWatchdogState(
  home: string,
  state: WatchdogState,
  role: ScheduleRole = "live",
): void {
  const file = watchdogStatePath(home, role);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  const tmp = `${file}.${process.pid}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(state, null, 2)}\n`, "utf8");
  fs.renameSync(tmp, file);
}

function isWatchdogKind(value: unknown): value is WatchdogKind {
  return (
    value === "probe_failures" || value === "probe_stale" || value === "inspect_silent"
  );
}

/** 记一次指标探测结果（`ok=false` 累加失败计数，成功一次归零） */
export function recordProbeResult(
  state: WatchdogState,
  ok: boolean,
  now = Date.now(),
): WatchdogState {
  return ok
    ? {
        ...state,
        probeFailures: 0,
        lastProbeOkAt: new Date(now).toISOString(),
      }
    : { ...state, probeFailures: state.probeFailures + 1 };
}

/** 记一次成功巡检 */
export function recordInspectOk(state: WatchdogState, now = Date.now()): WatchdogState {
  return { ...state, lastInspectOkAt: new Date(now).toISOString() };
}

export interface WatchdogHit {
  kind: WatchdogKind;
  /** 一行说明（叫醒理由 / 日志） */
  reason: string;
  /** 注入巡检的明细 */
  note: string;
}

export interface WatchdogOptions {
  /** 当前是否存在指标条件（没有条件时不该要求 probe 定期成功） */
  expectProbe: boolean;
  /** 后端启动时间：刚启动的前 30 分钟不该因为「从没探测成功」被叫醒 */
  startedAt: number;
  /**
   * 队列里是否已有下一跳计划。
   *
   * 模型主动把下一轮排到 12 小时后是**正常意图**，不是「链路死了」；
   * 这时 8 小时静默检查不该触发（否则按计划等待也会被叫醒，等于无视排期）。
   */
  hasPendingSchedule?: boolean;
}

function cooldownOk(lastAt: string | undefined, now: number): boolean {
  if (!lastAt) return true;
  const at = Date.parse(lastAt);
  if (Number.isNaN(at)) return true;
  return now - at >= WATCHDOG_COOLDOWN_MIN * 60_000;
}

function minutesSince(at: number, now: number): number {
  return Math.max(0, Math.round((now - at) / 60_000));
}

/**
 * 判一次健康兜底。一次只返回最严重的一条（链路问题通常同源，报一条就够排查）。
 */
export function evaluateWatchdog(
  state: WatchdogState,
  now = Date.now(),
  options: WatchdogOptions = { expectProbe: false, startedAt: now },
): WatchdogHit | null {
  const lastProbe = state.lastProbeOkAt ? Date.parse(state.lastProbeOkAt) : options.startedAt;

  if (
    state.probeFailures >= PROBE_FAILURE_THRESHOLD &&
    cooldownOk(state.lastFiredAt.probe_failures, now)
  ) {
    return {
      kind: "probe_failures",
      reason: `指标探测连续失败 ${state.probeFailures} 次`,
      note:
        `连续失败 ${state.probeFailures} 次（阈值 ${PROBE_FAILURE_THRESHOLD}）；` +
        `最后一次成功：${state.lastProbeOkAt ?? "启动以来没有成功过"}\n` +
        "指标条件与保护监控都依赖本地行情库与计算层，先确认 btc_status / btc_sync。",
    };
  }

  // 探测一直失败时不再补一条「陈旧」：两者同源，重复报只会让模型以为有两个问题
  if (
    options.expectProbe &&
    state.probeFailures < PROBE_FAILURE_THRESHOLD &&
    Number.isFinite(lastProbe) &&
    now - lastProbe >= PROBE_STALE_MIN * 60_000 &&
    cooldownOk(state.lastFiredAt.probe_stale, now)
  ) {
    return {
      kind: "probe_stale",
      reason: `指标探测已 ${minutesSince(lastProbe, now)} 分钟没有成功`,
      note:
        `已设指标条件，但最近一次成功探测在 ${state.lastProbeOkAt ?? "启动以来没有成功过"}。\n` +
        `叫醒条件因此无法评估 —— 这轮等于「没人在看」。`,
    };
  }

  const silentBase = state.lastInspectOkAt ? Date.parse(state.lastInspectOkAt) : options.startedAt;
  if (
    !options.hasPendingSchedule &&
    Number.isFinite(silentBase) &&
    now - silentBase >= INSPECT_SILENT_HOURS * 3_600_000 &&
    cooldownOk(state.lastFiredAt.inspect_silent, now)
  ) {
    return {
      kind: "inspect_silent",
      reason: `已 ${Math.round((now - silentBase) / 3_600_000)} 小时没有成功巡检`,
      note:
        `最后一次成功巡检：${state.lastInspectOkAt ?? "启动以来没有成功过"}。\n` +
        "队列里也没有待执行的计划 —— 「既没排期、又没有成功」说明模型调用/权限/网络有问题，先排查再谈策略。",
    };
  }

  return null;
}

/** 叫醒成功后记冷却（失败时不落盘，下一轮继续叫） */
export function markWatchdogFired(
  state: WatchdogState,
  kind: WatchdogKind,
  now = Date.now(),
): WatchdogState {
  return {
    ...state,
    lastFiredAt: { ...state.lastFiredAt, [kind]: new Date(now).toISOString() },
  };
}
