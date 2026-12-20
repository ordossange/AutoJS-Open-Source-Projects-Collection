import { fetchBars, mapLimit, type Bar } from "../exchange/ashare";
import { tradingFees } from "./paper";
import { computeIndicators, isValidDailyBar } from "./indicators";
import { combineTrend, dailyTrend, monthlyTrend, weeklyTrend } from "./trend";

/**
 * A 股日线回测（小样本、事件驱动）。
 *
 * 目的不是复刻实盘每一笔，而是回答「市场门控 / ATR 止损 / 移动止盈 / 仓位数量」
 * 这些参数到底有没有用。刻意限制在**指定股票池**（默认自选股），避免全市场
 * 拉 5000×800 根日线；结论用于筛参数，不当作收益承诺。
 *
 * 规则：
 * - 收盘出信号，下一交易日开盘成交（T+1）；
 * - 买入 100 股整手，佣金/印花税/过户费与实际一致；
 * - 止损用 1.5×ATR20（下限 5%），浮盈 8% 后移动止盈，12% 分批（可选）；
 * - 买入信号与实盘同源：复用 `trend.ts` 的三周期打分（月/周/日）+ `combineTrend`
 *   的过滤（任一 -1 / 数据不足 / 全 0 / 日线不是 +1 → 不买）。
 *
 * 与实盘的**已知差异**（2026-12-20 口径对齐后仍然保留，输出文案会标注）：
 * - **不含 15m 择时**：`deep15.ts` 的评分需要 15 分钟历史 K 线，回测只拉日线；
 * - **不含消息面**：`news.ts` 的公告否决与 ±10 微调依赖实时公告，历史不可得；
 * - **市场门控默认关闭**：实盘没有市场门控（`regime.ts` 的 `decideMarketRegime`
 *   在生产代码里无调用方），所以回测默认也不开；`marketGate: true` 仅用于对比实验。
 *
 * 因此本回测的结论是「三周期趋势 + ATR 止损」这套规则的近似效果，
 * **不等于实盘预期收益** —— 实盘还有 15m 择时与消息面两道过滤，会进一步减少交易。
 */

export interface BacktestOptions {
  codes: string[];
  /** 回测最近多少个交易日，默认 250 */
  days?: number;
  maxPositions?: number;
  positionPct?: number;
  /**
   * 是否启用市场门控（沪深300 收盘 > MA20）。
   *
   * **默认 false**：实盘没有市场门控（`regime.ts` 的 `decideMarketRegime` 在生产
   * 代码里无调用方），回测默认与实盘一致；置 true 只用于对比实验。
   */
  marketGate?: boolean;
  /** 是否启用移动止盈，默认 true */
  trailing?: boolean;
  /** 是否启用 +12% 分批止盈，默认 false（便于对比） */
  partialTake?: boolean;
  /** 固定止损（不启用 ATR 时），默认 7% */
  fixedStopPct?: number;
}

export interface BacktestTrade {
  code: string;
  side: "buy" | "sell";
  date: string;
  price: number;
  qty: number;
  reason: string;
  pnl?: number;
}

export interface BacktestResult {
  codes: number;
  days: number;
  start: string;
  end: string;
  initial: number;
  final: number;
  returnPct: number;
  benchmarkPct: number;
  maxDrawdownPct: number;
  trades: BacktestTrade[];
  winRatePct: number;
  avgHoldDays: number;
}

interface Position {
  code: string;
  qty: number;
  cost: number;
  peak: number;
  tookPartial: boolean;
  buyIndex: number;
  entryDate: string;
}

interface PendingBuy {
  code: string;
  reason: string;
}

interface PendingSell {
  code: string;
  qty: number;
  reason: string;
}

function average(values: number[]): number | undefined {
  if (values.length === 0) return undefined;
  return values.reduce((sum, value) => sum + value, 0) / values.length;
}

function maAt(bars: Bar[], index: number, period: number): number | undefined {
  if (index + 1 < period) return undefined;
  const closes = bars.slice(index + 1 - period, index + 1).map((bar) => bar.close);
  return average(closes);
}

function atrAt(bars: Bar[], index: number, period = 20): number | undefined {
  if (index < 1) return undefined;
  const ranges: number[] = [];
  for (let i = Math.max(1, index - period + 1); i <= index; i += 1) {
    const bar = bars[i];
    const prev = bars[i - 1].close;
    ranges.push(Math.max(bar.high - bar.low, Math.abs(bar.high - prev), Math.abs(bar.low - prev)));
  }
  return ranges.length >= period ? average(ranges) : undefined;
}

/**
 * 截至 `date`（含）的周线 / 月线**聚合 K 线**。
 *
 * `weeklyTrend` / `monthlyTrend` 收的是该周期的 `Bar[]`，且 `adx()` 要用
 * `high` / `low` / `close` 三列 —— 所以不能只传收盘价数组，必须构造真实的 Bar。
 * 按周/月分组，每组取**最后一根日线**的
 * open/high/low/close（high/low 取组内极值，避免 ADX 被单根日线的窄区间低估）。
 *
 * 只取 `date` 及之前的组：回测逐日推进，不能用未来数据。
 */
function cycleBarsThrough(bars: Bar[], unit: "week" | "month", date: string): Bar[] {
  const groups: Array<{ key: string; bar: Bar }> = [];
  for (const bar of bars) {
    const barDate = bar.time.slice(0, 10);
    if (barDate > date) break;
    const parsed = new Date(`${barDate}T00:00:00Z`);
    const key =
      unit === "month"
        ? barDate.slice(0, 7)
        : `${parsed.getUTCFullYear()}-W${Math.ceil(
            ((parsed.getTime() - Date.UTC(parsed.getUTCFullYear(), 0, 1)) / 86_400_000 +
              new Date(Date.UTC(parsed.getUTCFullYear(), 0, 1)).getUTCDay() +
              1) /
            7,
          )}`;
    const last = groups[groups.length - 1];
    if (!last || last.key !== key) {
      groups.push({ key, bar });
    } else {
      last.bar = {
        time: bar.time,
        open: last.bar.open,
        high: Math.max(last.bar.high, bar.high),
        low: Math.min(last.bar.low, bar.low),
        close: bar.close,
        volume: last.bar.volume + bar.volume,
        amount: (last.bar.amount ?? 0) + (bar.amount ?? bar.close * bar.volume),
      };
    }
  }
  return groups.map((group) => group.bar);
}

function maxDrawdown(equity: number[]): number {
  let peak = equity[0] ?? 0;
  let worst = 0;
  for (const value of equity) {
    peak = Math.max(peak, value);
    if (peak > 0) worst = Math.min(worst, (value - peak) / peak);
  }
  return worst * 100;
}

export function backtestMetrics(
  equity: number[],
  initial: number,
  benchmark: number[],
  trades: BacktestTrade[],
  holdDays: number[],
): Pick<BacktestResult, "final" | "returnPct" | "benchmarkPct" | "maxDrawdownPct" | "winRatePct" | "avgHoldDays"> {
  const final = equity[equity.length - 1] ?? initial;
  const benchmarkPct =
    benchmark.length > 1 && benchmark[0] > 0
      ? ((benchmark[benchmark.length - 1] - benchmark[0]) / benchmark[0]) * 100
      : 0;
  const closed = trades.filter((trade) => trade.side === "sell" && typeof trade.pnl === "number");
  const wins = closed.filter((trade) => (trade.pnl ?? 0) > 0).length;
  return {
    final,
    returnPct: ((final - initial) / initial) * 100,
    benchmarkPct,
    maxDrawdownPct: maxDrawdown(equity),
    winRatePct: closed.length > 0 ? (wins / closed.length) * 100 : 0,
    avgHoldDays: holdDays.length > 0 ? holdDays.reduce((sum, value) => sum + value, 0) / holdDays.length : 0,
  };
}

export async function runBacktest(options: BacktestOptions): Promise<BacktestResult> {
  const codes = [...new Set(options.codes.map((code) => code.trim()).filter(Boolean))];
  if (codes.length === 0) throw new Error("回测需要至少一个股票代码");
  const days = Math.max(60, options.days ?? 250);
  const maxPositions = Math.max(1, options.maxPositions ?? 5);
  const positionPct = Math.min(0.5, Math.max(0.05, options.positionPct ?? 0.2));
  const marketGate = options.marketGate === true;
  const trailing = options.trailing !== false;
  const partialTake = options.partialTake === true;
  const fixedStopPct = (options.fixedStopPct ?? 7) / 100;

  // 月线 MA20 需要 ~20 个月（约 420 个交易日），所以至少取 800 根；
  // 只对指定股票池拉取，不会变成全市场请求。
  const historyLimit = Math.max(800, days + 400);
  const [indexBars, stockBars] = await Promise.all([
    fetchBars("1B0300", { period: "day", adjust: "none", limit: historyLimit }),
    mapLimit(codes, async (code) => {
      try {
        return {
          code,
          bars: await fetchBars(code, { period: "day", adjust: "backward", limit: historyLimit }),
        };
      } catch {
        return { code, bars: [] as Bar[] };
      }
    }, 4),
  ]);

  const indexCloseByDate = new Map(indexBars.map((bar) => [bar.time.slice(0, 10), bar.close]));
  const axis = indexBars
    .map((bar) => bar.time.slice(0, 10))
    .slice(-days)
    .filter((date) => codes.some((code) => stockBars.find((entry) => entry.code === code)?.bars.some((bar) => bar.time.startsWith(date))));
  if (axis.length < 30) throw new Error("历史数据不足，无法回测");

  const prepared = stockBars.map((entry) => {
    const bars = entry.bars;
    return {
      code: entry.code,
      bars,
      byDate: new Map(bars.map((bar, index) => [bar.time.slice(0, 10), index])),
      // 剔除占位 K 线（同花顺 16:00 会返回 open/high/low=0 的行，见 indicators.ts）：
      // 否则 low20 算成 0，dailyTrend 判成「日线指标不足」，整只股票天天被跳过。
      valid: bars.filter(isValidDailyBar),
    };
  });

  let cash = 1_000_000;
  const initial = cash;
  const positions = new Map<string, Position>();
  const pendingBuys: PendingBuy[] = [];
  const pendingSells: PendingSell[] = [];
  const trades: BacktestTrade[] = [];
  const holdDays: number[] = [];
  const equityCurve: number[] = [];
  const benchmarkCurve: number[] = [];

  for (let dayIndex = 0; dayIndex < axis.length; dayIndex += 1) {
    const date = axis[dayIndex];

    // 开盘：先执行卖单，再执行买单
    for (const order of pendingSells.splice(0)) {
      const stock = prepared.find((item) => item.code === order.code);
      const position = positions.get(order.code);
      const barIndex = stock?.byDate.get(date);
      if (!stock || !position || barIndex === undefined) continue;
      const bar = stock.bars[barIndex];
      if (bar.open <= 0) continue;
      const qty = Math.min(order.qty, position.qty);
      if (qty <= 0) continue;
      const amount = bar.open * qty;
      const fees = tradingFees("sell", amount);
      cash += amount - fees.total;
      const cost = position.cost;
      position.qty -= qty;
      holdDays.push(dayIndex - position.buyIndex);
      trades.push({
        code: order.code,
        side: "sell",
        date,
        price: bar.open,
        qty,
        reason: order.reason,
        pnl: (bar.open - cost) * qty - fees.total,
      });
      if (position.qty <= 0) positions.delete(order.code);
    }

    for (const order of pendingBuys.splice(0)) {
      if (positions.size >= maxPositions || positions.has(order.code)) continue;
      const stock = prepared.find((item) => item.code === order.code);
      const barIndex = stock?.byDate.get(date);
      if (!stock || barIndex === undefined) continue;
      const bar = stock.bars[barIndex];
      if (bar.open <= 0) continue;
      const prevClose = barIndex > 0 ? stock.bars[barIndex - 1].close : bar.open;
      if (bar.open >= prevClose * 1.098) continue; // 开盘接近涨停，买不到
      const equity = cash + [...positions.entries()].reduce((sum, [code, position]) => {
        const item = prepared.find((entry) => entry.code === code);
        const idx = item?.byDate.get(date);
        const price = idx !== undefined && item ? item.bars[idx].close : position.cost;
        return sum + price * position.qty;
      }, 0);
      let qty = Math.floor((equity * positionPct) / bar.open / 100) * 100;
      qty = Math.min(qty, Math.floor((cash - 10) / bar.open / 100) * 100);
      if (qty < 100) continue;
      const amount = bar.open * qty;
      const fees = tradingFees("buy", amount);
      if (cash < amount + fees.total) continue;
      cash -= amount + fees.total;
      positions.set(order.code, {
        code: order.code,
        qty,
        cost: bar.open,
        peak: bar.open,
        tookPartial: false,
        buyIndex: dayIndex,
        entryDate: date,
      });
      trades.push({
        code: order.code,
        side: "buy",
        date,
        price: bar.open,
        qty,
        reason: order.reason,
      });
    }

    // 收盘：更新峰值、评估卖出、收集买入信号
    for (const [code, position] of positions) {
      const stock = prepared.find((item) => item.code === code);
      const barIndex = stock?.byDate.get(date);
      if (!stock || barIndex === undefined) continue;
      const bar = stock.bars[barIndex];
      position.peak = Math.max(position.peak, bar.close);
      if (dayIndex <= position.buyIndex) continue; // T+1

      const atr = atrAt(stock.bars, barIndex);
      const atrPct = atr && bar.close > 0 ? atr / bar.close : 0.035;
      const stopPct = Math.max(0.05, (atr ? 1.5 * atrPct : fixedStopPct));
      let stop = position.cost * (1 - stopPct);
      if (trailing && position.peak >= position.cost * 1.08) {
        stop = Math.max(stop, position.peak * (1 - stopPct));
      }

      if (
        partialTake &&
        !position.tookPartial &&
        position.peak >= position.cost * 1.12 &&
        bar.close >= position.cost * 1.08
      ) {
        const half = Math.floor(position.qty / 2 / 100) * 100;
        if (half >= 100) {
          pendingSells.push({ code, qty: half, reason: "分批止盈" });
          position.tookPartial = true;
        }
      } else if (bar.close <= stop) {
        pendingSells.push({
          code,
          qty: position.qty,
          reason: stop >= position.cost ? "移动止盈" : "ATR 止损",
        });
      }
    }

    // 买入信号：与实盘同源 —— 三周期趋势打分（trend.ts）+ combineTrend 过滤。
    // 实盘选股漏斗（score.ts）也是这套判定，所以回测结论至少与实盘同口径。
    // 市场门控默认关闭（实盘没有门控），marketGate=true 仅用于对比实验。
    const indexIndex = indexBars.findIndex((bar) => bar.time.startsWith(date));
    const indexMa20 = indexIndex >= 0 ? maAt(indexBars, indexIndex, 20) : undefined;
    const indexClose = indexCloseByDate.get(date);
    const gateOn = !marketGate || (indexClose !== undefined && indexMa20 !== undefined && indexClose > indexMa20);
    if (gateOn && positions.size + pendingBuys.length < maxPositions) {
      const candidates: Array<{ code: string; rank: number; reason: string }> = [];
      for (const item of prepared) {
        if (positions.has(item.code) || pendingBuys.some((order) => order.code === item.code)) continue;
        const barIndex = item.byDate.get(date);
        if (barIndex === undefined) continue;
        // 截至当日（含）的日线，用于现算日线指标；周/月线用聚合表取当日之前的根
        const dailyBars = item.bars.slice(0, barIndex + 1);
        const indicators = computeIndicators(item.code, dailyBars);
        const daily = dailyTrend(indicators ?? undefined);
        const weekly = weeklyTrend(cycleBarsThrough(item.bars, "week", date));
        const monthly = monthlyTrend(cycleBarsThrough(item.bars, "month", date));
        const combined = combineTrend(monthly, weekly, daily);
        if (!combined.pass) continue;
        // 排序沿用实盘口径：三周期总分降序，同分按成交额降序
        const amount =
          average(
            dailyBars
              .slice(Math.max(0, dailyBars.length - 20))
              .map((row) => row.amount ?? row.close * row.volume),
          ) ?? 0;
        candidates.push({
          code: item.code,
          rank: combined.sum + Math.min(5, amount / 200_000_000),
          reason: `三周期 ${combined.reason}`,
        });
      }
      candidates.sort((a, b) => b.rank - a.rank);
      for (const candidate of candidates.slice(0, Math.max(1, maxPositions - positions.size))) {
        pendingBuys.push({ code: candidate.code, reason: candidate.reason });
      }
    }

    // 当日收盘净值
    let equity = cash;
    for (const [code, position] of positions) {
      const item = prepared.find((entry) => entry.code === code);
      const index = item?.byDate.get(date);
      const price = index !== undefined && item ? item.bars[index].close : position.cost;
      equity += price * position.qty;
    }
    equityCurve.push(equity);
    const firstIndex = indexBars.findIndex((bar) => bar.time.startsWith(axis[0]));
    const currentIndex = indexBars.findIndex((bar) => bar.time.startsWith(date));
    benchmarkCurve.push(
      firstIndex >= 0 && currentIndex >= 0 ? indexBars[currentIndex].close : 0,
    );
  }

  const metrics = backtestMetrics(equityCurve, initial, benchmarkCurve, trades, holdDays);
  return {
    codes: prepared.filter((item) => item.bars.length > 0).length,
    days,
    start: axis[0],
    end: axis[axis.length - 1],
    initial,
    trades,
    ...metrics,
  };
}
