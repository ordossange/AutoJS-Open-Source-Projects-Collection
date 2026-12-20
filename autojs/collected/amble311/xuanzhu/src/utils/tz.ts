/**
 * 中国市场的统一时区（Asia/Shanghai，UTC+8，无夏令时）。
 *
 * 为什么需要这一层：A 股的「交易日 / 09:30–11:30 与 13:00–15:00 / 收盘后 16:00 选股」
 * 全部是**北京时间**的业务规则，但以前这些判断用的是 `Date#getHours()` / `getDate()`，
 * 结果取决于**运行机器的时区** —— 装到 UTC 服务器上，16:00 的收盘选股会跑到北京时间
 * 次日 00:00，交易时段整体错位 8 小时。这与「别人 npm i -g 装上表现一致」直接冲突。
 *
 * 这里刻意**不用 `toLocaleString` 做时区转换**：那条路依赖 ICU 数据、开销大，
 * 而且同一份代码在不同 Node 构建上的行为不完全一致。中国市场没有夏令时，
 * 固定 +08:00 的手工偏移既准确又便宜。
 *
 * 约定：所有函数都接收一个**真实时刻**（`Date`，UTC 基准），返回北京时间的字段。
 * 需要「北京时间的墙上时钟」时用 `cnDayKey` / `cnClock`，不要拿返回的 Date 去
 * `getHours()`（那些字段在 UTC 上）。
 */

/** 北京时间相对 UTC 的偏移（分钟） */
export const CN_UTC_OFFSET_MINUTES = 8 * 60;
const CN_OFFSET_MS = CN_UTC_OFFSET_MINUTES * 60_000;

export interface CnClock {
  year: number;
  /** 1–12 */
  month: number;
  /** 1–31 */
  day: number;
  /** 当日已过分钟（0–1439） */
  minutes: number;
  /** 0 = 周日，6 = 周六（与 `Date#getDay()` 一致） */
  weekday: number;
  /** `YYYY-MM-DD` */
  date: string;
  /** 当月最后一天（判断「本月是否走完」用） */
  lastDayOfMonth: number;
}

function pad(value: number): string {
  return String(value).padStart(2, "0");
}

/** 北京时间的年月日时分等字段 */
export function cnClock(now: Date = new Date()): CnClock {
  const shifted = new Date(now.getTime() + CN_OFFSET_MS);
  const year = shifted.getUTCFullYear();
  const month = shifted.getUTCMonth() + 1;
  const day = shifted.getUTCDate();
  return {
    year,
    month,
    day,
    minutes: shifted.getUTCHours() * 60 + shifted.getUTCMinutes(),
    weekday: shifted.getUTCDay(),
    date: `${year}-${pad(month)}-${pad(day)}`,
    // 下个月的第 0 天 = 本月最后一天
    lastDayOfMonth: new Date(Date.UTC(year, month, 0)).getUTCDate(),
  };
}

/** 北京时间的日期键 `YYYY-MM-DD`（日线 / 选股 / 日亏统计的口径） */
export function cnDayKey(now: Date = new Date()): string {
  return cnClock(now).date;
}

/** 北京时间当日的分钟数（0–1439） */
export function cnMinutes(now: Date = new Date()): number {
  return cnClock(now).minutes;
}

/** 0 = 周日 … 6 = 周六（北京时间） */
export function cnWeekday(now: Date = new Date()): number {
  return cnClock(now).weekday;
}

/** 北京时间是否周末 */
export function cnIsWeekend(now: Date = new Date()): boolean {
  const weekday = cnWeekday(now);
  return weekday === 0 || weekday === 6;
}

/** 指定年月日的星期（0 = 周日），不依赖机器时区 */
export function cnWeekdayOf(year: number, month: number, day: number): number {
  return new Date(Date.UTC(year, month - 1, day)).getUTCDay();
}

/** 在北京时间日历上加减天数（跨月/跨年由 `Date.UTC` 处理） */
export function cnAddDays(
  year: number,
  month: number,
  day: number,
  delta: number,
): { year: number; month: number; day: number } {
  const shifted = new Date(Date.UTC(year, month - 1, day + delta));
  return {
    year: shifted.getUTCFullYear(),
    month: shifted.getUTCMonth() + 1,
    day: shifted.getUTCDate(),
  };
}

/** 由「北京时间的年月日时分秒」构造真实时刻 */
export function fromCnClock(
  year: number,
  month: number,
  day: number,
  hour = 0,
  minute = 0,
  second = 0,
  ms = 0,
): Date {
  return new Date(Date.UTC(year, month - 1, day, hour, minute, second, ms) - CN_OFFSET_MS);
}

/** `YYYY-MM-DD` 格式（北京时间的年月日） */
export function cnDateOf(year: number, month: number, day: number): string {
  return `${year}-${pad(month)}-${pad(day)}`;
}
