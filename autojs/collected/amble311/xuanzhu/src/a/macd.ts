import type { Bar } from "../exchange/ashare";
import { cnAddDays, cnClock, cnDateOf, fromCnClock } from "../utils/tz";

/**
 * MACD（12/26/9），A 股软件口径：
 *
 * ```text
 * DIF  = EMA12(close) - EMA26(close)
 * DEA  = EMA9(DIF)
 * HIST = 2 × (DIF - DEA)
 * ```
 *
 * 选股只看「本周期 HIST 比上一周期高」（动量在改善），不要求金叉或零轴上方 ——
 * 这样能在趋势早期进入候选，而不是等三线全部走好再追高。
 */

export interface MacdPoint {
  dif: number;
  dea: number;
  hist: number;
}

function ema(values: number[], period: number): number[] {
  const result: number[] = [];
  if (values.length === 0) return result;
  const k = 2 / (period + 1);
  let prev = values[0];
  result.push(prev);
  for (let index = 1; index < values.length; index += 1) {
    prev = values[index] * k + prev * (1 - k);
    result.push(prev);
  }
  return result;
}

export function macdSeries(
  bars: Bar[],
  fast = 12,
  slow = 26,
  signal = 9,
): MacdPoint[] {
  const closes = bars.map((bar) => bar.close);
  if (closes.length === 0) return [];
  const fastEma = ema(closes, fast);
  const slowEma = ema(closes, slow);
  const dif = closes.map((_, index) => fastEma[index] - slowEma[index]);
  const dea = ema(dif, signal);
  return closes.map((_, index) => ({
    dif: dif[index],
    dea: dea[index],
    hist: 2 * (dif[index] - dea[index]),
  }));
}

/** 需要的最少根数：慢线 + 信号线 + 两根用于比较 */
export function macdBarsNeeded(slow = 26, signal = 9): number {
  return slow + signal + 2;
}

/** 本周期 HIST 是否高于上一周期 */
export function macdRising(bars: Bar[], slow = 26, signal = 9): boolean {
  if (bars.length < macdBarsNeeded(slow, signal)) return false;
  const series = macdSeries(bars, 12, slow, signal);
  const last = series[series.length - 1];
  const prev = series[series.length - 2];
  return last.hist > prev.hist;
}


/**
 * 周线只取「截止最近一次周末」的数据。
 *
 * 行情源会把当前未走完的一周也作为最后一根返回；周线比较必须剔除它，
 * 否则周一看到的是“半周 MACD”，和上周比没有意义。
 * 判断方式：最后一根属于本周且本周未到周五 15:05 → 剔除。
 */
export function dropIncompleteWeek(bars: Bar[], now = new Date()): Bar[] {
  if (bars.length === 0) return bars;
  const lastDate = bars[bars.length - 1].time.slice(0, 10);

  // 周界按北京时间的日历算（周一 00:00 起算，周五 15:05 视为本周走完）
  const clock = cnClock(now);
  const offsetToMonday = (clock.weekday + 6) % 7; // 周一 = 1 → 0
  const monday = cnAddDays(clock.year, clock.month, clock.day, -offsetToMonday);
  const friday = cnAddDays(monday.year, monday.month, monday.day, 4);
  const fridayClose = fromCnClock(friday.year, friday.month, friday.day, 15, 5);

  // 最后一根属于更早的周：已经完整
  if (lastDate < cnDateOf(monday.year, monday.month, monday.day)) return bars;
  // 本周且已收盘：完整
  if (now.getTime() >= fridayClose.getTime()) return bars;
  return bars.slice(0, -1);
}
