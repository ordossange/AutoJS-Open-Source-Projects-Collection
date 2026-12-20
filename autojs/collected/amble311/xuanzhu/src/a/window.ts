import type { Bar } from "../exchange/ashare";
import { cnAddDays, cnClock, cnIsWeekend, fromCnClock } from "../utils/tz";

/**
 * A 股**可巡检时段**：正常交易时段 09:30–11:30 / 13:00–15:00（工作日）。
 *
 * 为什么不是「09:30–15:30」：11:30–13:00 是午休、15:00 之后已经收盘，这两段时间没有成交，
 * 拿到的价格是冻结的（上午收盘价 / 当日收盘价）——
 * - 巡检在 12:00 跑，会把「上午最后一笔」当成现价做 15 分钟择时；
 * - 排期落在 15:20 更糟，等于用收盘价重新判断一遍，还以为在盘中。
 * 集合竞价（09:15–09:30）同理：只有参考价，没有连续成交。
 *
 * 分工仍然不变：
 * - 本窗口只决定「要不要拉行情 / 跑巡检 / 监控 / 消费排期」；
 * - **成交**必须走 `exchange/ashare/calendar.ts::continuousSession()`
 *   （同两个时段 + 当天是交易日）。窗口不判交易日，节假日由闸门兜住。
 */

export interface TradingSession {
  /** 开始（分钟，含） */
  start: number;
  /** 结束（分钟，含；收盘那一分钟的数据是完整的） */
  end: number;
}

export const TRADING_SESSIONS: TradingSession[] = [
  { start: 9 * 60 + 30, end: 11 * 60 + 30 },
  { start: 13 * 60, end: 15 * 60 },
];

/** 展示用（提示词 / 帮助 / 日志统一取这个，别再各写一份） */
export const WORK_WINDOW_LABEL = "09:30–11:30、13:00–15:00";


/**
 * 剔除**还没走完**的 15 分钟 K 线。
 *
 * `bar.time` 是这根 K 线的**开始时间**（新浪返回 `2026-11-25 09:30:00`），
 * 只有「开始 + 15 分钟 ≤ 现在」才是完整的一根。不剔除的话，09:30 的巡检会拿
 * 一根只有几十秒的 K 线算结构/量能，结论失真。
 */
export function dropIncomplete15m(bars: Bar[], now = new Date()): Bar[] {
  if (bars.length === 0) return bars;
  const last = bars[bars.length - 1];
  const match = /^(\d{4}-\d{2}-\d{2})[T ](\d{2}):(\d{2})/.exec(last.time);
  if (!match) return bars;
  const clock = cnClock(now);
  // 最后一根不是今天的 → 早就收完了
  if (match[1] !== clock.date) return bars;
  const endMinutes = Number(match[2]) * 60 + Number(match[3]) + 15;
  return clock.minutes < endMinutes ? bars.slice(0, -1) : bars;
}

/**
 * 剔除**还没走完**的月线。
 *
 * 周线有 `dropIncompleteWeek`，月线以前没做同样的处理：每月头几天，最后一根月线
 * 只有几天的数据（收盘价≈现价），MA10 斜率与 ADX 都会被这根半成品带偏。
 * 判定：最后一根属于本月，且本月还没到最后一天 15:05 → 剔除。
 */
export function dropIncompleteMonth(bars: Bar[], now = new Date()): Bar[] {
  if (bars.length === 0) return bars;
  const last = bars[bars.length - 1];
  const key = last.time.slice(0, 7);
  const clock = cnClock(now);
  if (key !== clock.date.slice(0, 7)) return bars;
  const complete =
    clock.day >= clock.lastDayOfMonth && clock.minutes >= 15 * 60 + 5;
  return complete ? bars : bars.slice(0, -1);
}



export function inWorkWindow(now = new Date()): boolean {
  if (cnIsWeekend(now)) return false;
  const minutes = cnClock(now).minutes;
  return TRADING_SESSIONS.some((session) => minutes >= session.start && minutes <= session.end);
}

/**
 * 把时间夹进**交易时段**：
 * - 早于 09:30 → 当日 09:30；
 * - 午休 11:30–13:00 → 当日 13:00；
 * - 15:00 之后（含夜间）→ 下一个工作日 09:30；
 * - 周末 → 下一个周一 09:30。
 *
 * 「跨日」是允许的：15:00 之后排期一律落到下一个工作日的开盘，而不是当天晚些时候。
 */
export function clampToTradingSession(
  at: Date,
  now = new Date(),
): { at: Date; clamped: boolean } {
  // 全部按**北京时间的墙上时钟**推：这台机器是 UTC 也照样把 09:30 夹成北京时间 09:30
  const clock = cnClock(at);
  let year = clock.year;
  let month = clock.month;
  let day = clock.day;
  let minutes = clock.minutes;
  let clamped = false;

  const moveDays = (delta: number): void => {
    const next = cnAddDays(year, month, day, delta);
    year = next.year;
    month = next.month;
    day = next.day;
  };

  for (let guard = 0; guard < 20; guard += 1) {
    const weekday = new Date(Date.UTC(year, month - 1, day)).getUTCDay();
    if (weekday === 0 || weekday === 6) {
      // 周六往后 2 天、周日往后 1 天：直接走到周一，比「逐日 +1」少一轮
      moveDays(weekday === 6 ? 2 : 1);
      minutes = TRADING_SESSIONS[0].start;
      clamped = true;
      continue;
    }
    if (minutes < TRADING_SESSIONS[0].start) {
      minutes = TRADING_SESSIONS[0].start;
      clamped = true;
      continue;
    }
    if (minutes > TRADING_SESSIONS[0].end && minutes < TRADING_SESSIONS[1].start) {
      minutes = TRADING_SESSIONS[1].start;
      clamped = true;
      continue;
    }
    if (minutes > TRADING_SESSIONS[1].end) {
      moveDays(1);
      minutes = TRADING_SESSIONS[0].start;
      clamped = true;
      continue;
    }
    break;
  }

  const result = fromCnClock(year, month, day, Math.floor(minutes / 60), minutes % 60);
  // 不允许排到过去：至少 now + 1 分钟（再夹一次，避免落在午休/夜间）
  if (result.getTime() < now.getTime() + 60_000) {
    const next = clampToTradingSession(new Date(now.getTime() + 60_000), now);
    return { at: next.at, clamped: true };
  }
  return { at: result, clamped };
}
