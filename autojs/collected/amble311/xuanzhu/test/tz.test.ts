import { describe, expect, it } from "vitest";
import {
  cnAddDays,
  cnClock,
  cnDateOf,
  cnDayKey,
  cnIsWeekend,
  cnMinutes,
  cnWeekdayOf,
  fromCnClock,
} from "../src/utils/tz";
import { clampToTradingSession } from "../src/a/window";
import { shouldRunAfterCloseSelection } from "../src/a/monitor";

/**
 * 时区口径的护栏。
 *
 * 这些用例**不依赖运行机器的时区**：全部用带偏移的瞬时或 `fromCnClock` 构造，
 * 断言也只读北京时间的字段。跑 `TZ=UTC` / `TZ=Asia/Shanghai` 结果必须一致。
 */
describe("北京时间工具", () => {
  it("同一瞬时在 UTC / 北京下的日期与分钟不同（证明不是读本机时区）", () => {
    const utc = new Date("2026-12-09T16:30:00Z"); // 北京 2026-12-10 00:30
    expect(cnDayKey(utc)).toBe("2026-12-10");
    expect(cnMinutes(utc)).toBe(30);
    expect(cnClock(utc).weekday).toBe(4); // 周四
  });

  it("跨日边界：UTC 23:00 已经是北京次日 07:00", () => {
    const utc = new Date("2026-12-09T23:00:00Z");
    expect(cnDayKey(utc)).toBe("2026-12-10");
    expect(cnMinutes(utc)).toBe(7 * 60);
  });

  it("fromCnClock 构造的瞬时可以被 cnClock 还原", () => {
    const at = fromCnClock(2026, 11, 9, 14, 35);
    expect(at.toISOString()).toBe("2026-11-09T06:35:00.000Z");
    const clock = cnClock(at);
    expect(clock.date).toBe("2026-11-09");
    expect(clock.minutes).toBe(14 * 60 + 35);
    expect(clock.weekday).toBe(1); // 周一
  });

  it("周末判定与日期加减按北京日历走", () => {
    const saturday = fromCnClock(2026, 11, 7, 10, 0);
    expect(cnIsWeekend(saturday)).toBe(true);
    expect(cnWeekdayOf(2026, 11, 7)).toBe(6);
    const monday = cnAddDays(2026, 11, 7, 2);
    expect(cnDateOf(monday.year, monday.month, monday.day)).toBe("2026-11-09");
    expect(cnIsWeekend(fromCnClock(2026, 11, 9, 10, 0))).toBe(false);
  });

  it("月末与闰年：lastDayOfMonth 用于「本月是否走完」", () => {
    expect(cnClock(fromCnClock(2028, 2, 3, 9, 0)).lastDayOfMonth).toBe(29);
    expect(cnClock(fromCnClock(2026, 12, 31, 15, 30)).lastDayOfMonth).toBe(31);
  });
});

describe("排期夹取按北京时间（与机器时区无关）", () => {
  it("周末 → 周一 09:30；午休 → 13:00；收盘后 → 次日 09:30", () => {
    const saturday = clampToTradingSession(
      fromCnClock(2026, 11, 7, 10, 0),
      fromCnClock(2026, 11, 6, 10, 0),
    );
    expect(cnClock(saturday.at).weekday).toBe(1);
    expect(cnMinutes(saturday.at)).toBe(9 * 60 + 30);

    const lunch = clampToTradingSession(
      fromCnClock(2026, 11, 9, 12, 20),
      fromCnClock(2026, 11, 9, 10, 0),
    );
    expect(cnMinutes(lunch.at)).toBe(13 * 60);

    const afterClose = clampToTradingSession(
      fromCnClock(2026, 11, 9, 16, 0),
      fromCnClock(2026, 11, 9, 14, 0),
    );
    expect(cnClock(afterClose.at).day).toBe(10);
    expect(cnMinutes(afterClose.at)).toBe(9 * 60 + 30);
  });

  it("传入 UTC 瞬间（北京时间 08:00）会被夹到当日 09:30", () => {
    const at = new Date("2026-11-09T00:00:00Z"); // 北京 08:00 周一
    const now = new Date("2026-11-08T23:00:00Z");
    const clamped = clampToTradingSession(at, now);
    expect(clamped.clamped).toBe(true);
    expect(cnDayKey(clamped.at)).toBe("2026-11-09");
    expect(cnMinutes(clamped.at)).toBe(9 * 60 + 30);
  });
});

describe("收盘后 16:00 选股按北京时间（UTC 机器上不能跑在它当地 16:00）", () => {
  it("北京 16:00（UTC 08:00）才该跑；UTC 16:00（北京次日 00:00）不该跑", () => {
    // 2026-12-09 周三 北京 16:00
    expect(shouldRunAfterCloseSelection(new Date("2026-12-09T08:00:00Z"))).toBe(true);
    // UTC 16:00 = 北京 12-10 00:00：机器当地刚到 16:00，但北京已是次日凌晨
    expect(shouldRunAfterCloseSelection(new Date("2026-12-09T16:00:00Z"))).toBe(false);
  });

  it("周末不跑；当天已跑过不跑", () => {
    // 2026-12-12 周六 北京 17:00
    expect(shouldRunAfterCloseSelection(new Date("2026-12-12T09:00:00Z"))).toBe(false);
    // 北京 12-09 16:30，但 lastSelectDay 已是 12-09
    expect(shouldRunAfterCloseSelection(new Date("2026-12-09T08:30:00Z"), "2026-12-09")).toBe(false);
  });
});
