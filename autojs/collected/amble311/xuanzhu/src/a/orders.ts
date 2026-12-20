import * as fs from "fs";
import * as path from "path";
import type { Quote } from "../exchange/ashare";
import { monitorDir } from "./watchlist";
import { cnAddDays, cnClock, fromCnClock } from "../utils/tz";

/**
 * A 股挂单状态机（对齐 btc open → filled / cancelled / expired）。
 *
 * 模拟盘默认立即成交；只有用户/巡检显式要求 `pending: true` 时才会挂单。
 * 监控 tick 每轮检查一次：价格穿越则按限价成交，收盘前未成交则过期。
 *
 * **撮合只在连续竞价时段（09:30–11:30 / 13:00–15:00）发生**：集合竞价、午休、
 * 盘前盘后只处理「到期」，挂单保持 open 等下一个时段；判交易日请由调用方
 * 用 `continuousSession()` 算好再以 `sessionOpen` 传入（纯函数便于测试）。
 */

export type OrderStatus = "open" | "filled" | "cancelled" | "expired";

export interface PendingOrder {
  id: string;
  code: string;
  name: string;
  side: "buy" | "sell";
  qty: number;
  limitPrice: number;
  status: OrderStatus;
  createdAt: string;
  expiresAt: string;
  reason: string;
  origin?: "inspect" | "manual";
}

interface OrderFile {
  version: number;
  orders: PendingOrder[];
}

const FILE = "run/pending-orders.json";

function filePath(): string {
  return path.join(monitorDir(), FILE);
}

function readFile(): OrderFile {
  try {
    const parsed = JSON.parse(fs.readFileSync(filePath(), "utf8")) as OrderFile;
    return { version: 1, orders: Array.isArray(parsed.orders) ? parsed.orders : [] };
  } catch {
    return { version: 1, orders: [] };
  }
}

function writeFile(file: OrderFile): void {
  const target = filePath();
  fs.mkdirSync(path.dirname(target), { recursive: true });
  const tmp = `${target}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(file, null, 2)}\n`, "utf8");
  fs.renameSync(tmp, target);
}

export function listOrders(): PendingOrder[] {
  return readFile().orders;
}

/**
 * 挂单到期时间。
 *
 * 三条规则，缺一不可：
 * 1. 不超过「当日 15:00 收盘」（收盘后 / 盘前下单顺延到下一个工作日 15:00）；
 * 2. 不能落在**非连续竞价时段**里 —— 否则挂单在第一次有机会成交之前就死了。
 *    例：15:01 挂的卖单（默认 120 分钟）原来 17:01 过期，次日开盘根本没机会成交；
 *    午休 11:40 挂 30 分钟同理。现在顺延到下一个可交易日的 15:00。
 * 3. 节假日不在这里的判断范围（`orders.ts` 是纯函数，拿不到日历）；
 *    真遇到节假日，监控按「到期」处理并叫醒 Agent 决定是撤还是续。
 */
export function computeExpiresAt(now = new Date(), ttlMinutes = 120): Date {
  // 15:00 是北京时间收盘：按北京时间的墙上时钟推，跨周末也在这套日历上推
  const clock = cnClock(now);
  let year = clock.year;
  let month = clock.month;
  let day = clock.day;
  let close = fromCnClock(year, month, day, 15, 0);
  if (close.getTime() <= now.getTime()) {
    do {
      const next = cnAddDays(year, month, day, 1);
      year = next.year;
      month = next.month;
      day = next.day;
      close = fromCnClock(year, month, day, 15, 0);
      const weekday = close.getUTCDay();
      if (weekday !== 0 && weekday !== 6) break;
    } while (true);
  }
  const ttl = new Date(now.getTime() + Math.max(1, ttlMinutes) * 60_000);
  const capped = ttl < close ? ttl : close;
  return inContinuousSession(capped) ? capped : nextSessionDayClose(capped);
}

/** 是否落在连续竞价时段（09:30–11:30 / 13:00–15:00，工作日） */
function inContinuousSession(at: Date): boolean {
  const clock = cnClock(at);
  if (clock.weekday === 0 || clock.weekday === 6) return false;
  const minutes = clock.minutes;
  return (
    (minutes >= 9 * 60 + 30 && minutes <= 11 * 60 + 30) ||
    (minutes >= 13 * 60 && minutes <= 15 * 60)
  );
}

/** 顺延到「含 `after` 之后第一个连续竞价窗口」那天的 15:00 */
function nextSessionDayClose(after: Date): Date {
  const clock = cnClock(after);
  let year = clock.year;
  let month = clock.month;
  let day = clock.day;
  for (let index = 0; index < 10; index += 1) {
    const noon = fromCnClock(year, month, day, 12, 0);
    const weekday = noon.getUTCDay();
    const dayClose = fromCnClock(year, month, day, 15, 0);
    if (weekday !== 0 && weekday !== 6 && dayClose.getTime() >= after.getTime()) {
      return dayClose;
    }
    const next = cnAddDays(year, month, day, 1);
    year = next.year;
    month = next.month;
    day = next.day;
  }
  return after;
}

export function createOrder(input: {
  code: string;
  name: string;
  side: "buy" | "sell";
  qty: number;
  limitPrice: number;
  reason?: string;
  ttlMinutes?: number;
}): { ok: true; order: PendingOrder } | { ok: false; error: string } {
  if (!/^\d{6}$/.test(input.code)) return { ok: false, error: "股票代码必须是 6 位数字" };
  if (!Number.isFinite(input.limitPrice) || input.limitPrice <= 0) {
    return { ok: false, error: "限价必须为正数" };
  }
  if (!Number.isFinite(input.qty) || input.qty < 100) return { ok: false, error: "数量至少 100 股" };
  const now = new Date();
  const expiresAt = computeExpiresAt(now, input.ttlMinutes);
  const order: PendingOrder = {
    id: `${Date.now()}-${Math.random().toString(16).slice(2, 8)}`,
    code: input.code,
    name: input.name,
    side: input.side,
    qty: Math.floor(input.qty / 100) * 100,
    limitPrice: input.limitPrice,
    status: "open",
    createdAt: now.toISOString(),
    expiresAt: expiresAt.toISOString(),
    reason: input.reason?.trim() || "挂单",
    origin: process.env.XZH_A_INSPECT === "1" ? "inspect" : "manual",
  };
  const file = readFile();
  file.orders.push(order);
  writeFile(file);
  return { ok: true, order };
}


/**
 * 撮合执行后的落账：`placePaperOrder` 成功 → `filled`；失败 → `cancelled`（委托作废，不静默消失）。
 */
export function completeOrder(
  id: string,
  status: "filled" | "cancelled",
): PendingOrder | undefined {
  const file = readFile();
  const order = file.orders.find((item) => item.id === id);
  if (!order || order.status !== "open") return order;
  order.status = status;
  writeFile(file);
  return order;
}

export function cancelOrder(id: string): { ok: boolean; order?: PendingOrder; error?: string } {
  const file = readFile();
  const order = file.orders.find((item) => item.id === id);
  if (!order) return { ok: false, error: "没有找到该挂单" };
  if (order.status !== "open") return { ok: false, error: `挂单已经是 ${order.status}` };
  order.status = "cancelled";
  writeFile(file);
  return { ok: true, order };
}

/**
 * 续期一张未成交挂单（对齐 btc 的 `btc_renew`）。
 *
 * 为什么需要：模型把巡检排到 60 分钟后，这张单可能在两轮之间就过期了；
 * 「继续等」必须是一个**显式决定**（并给出新的时效），而不是放任它过期后
 * 靠兜底提醒。只改到期时间，不改价格与数量。
 */
export function renewOrder(
  id: string,
  ttlMinutes = 120,
  now = new Date(),
): { ok: boolean; order?: PendingOrder; error?: string } {
  const file = readFile();
  const order = file.orders.find((item) => item.id === id);
  if (!order) return { ok: false, error: "没有找到该挂单" };
  if (order.status !== "open") return { ok: false, error: `挂单已经是 ${order.status}，不能续期` };
  order.expiresAt = computeExpiresAt(now, ttlMinutes).toISOString();
  writeFile(file);
  return { ok: true, order };
}

/**
 * 每轮监控调用：返回待成交 / 已过期，并把状态落盘。
 *
 * `sessionOpen=false`（集合竞价 / 午休 / 盘前盘后 / 节假日）时**只做过期**，
 * 不做价格穿越撮合，挂单留在 open 等下一个连续竞价时段。
 */
export function matchOrders(
  quotes: Map<string, Quote>,
  now = new Date(),
  options: { sessionOpen: boolean },
): { fills: PendingOrder[]; expired: PendingOrder[]; sessionOpen: boolean } {
  // **不给默认值**：这个函数是纯函数、拿不到交易日历，自己按「时间」猜会把节假日放进来
  // （节假日的工作日 `isTradingTime()` 也是 true）。闸门结论只能由调用方用
  // `continuousSession()` 算好再传进来。
  const sessionOpen = options.sessionOpen;
  const file = readFile();
  const fills: PendingOrder[] = [];
  const expired: PendingOrder[] = [];
  for (const order of file.orders) {
    if (order.status !== "open") continue;
    if (Date.parse(order.expiresAt) <= now.getTime()) {
      order.status = "expired";
      expired.push(order);
      continue;
    }
    if (!sessionOpen) continue;
    const quote = quotes.get(order.code);
    if (!quote || quote.price <= 0) continue;
    const crossed =
      order.side === "buy" ? quote.price <= order.limitPrice : quote.price >= order.limitPrice;
    if (crossed) {
      // 只返回「可成交候选」：成交与否由调用方执行 `placePaperOrder` 后再定。
      // 以前这里直接标 filled，执行失败（资金不足 / T+1 / 5% 门槛…）订单就凭空消失。
      fills.push(order);
    }
  }
  if (expired.length > 0) writeFile(file);
  return { fills, expired, sessionOpen };
}

export function describeOrder(order: PendingOrder): string {
  return `${order.side === "buy" ? "买" : "卖"} ${order.code} ${order.qty} @ ${order.limitPrice}（${order.status}）`;
}
