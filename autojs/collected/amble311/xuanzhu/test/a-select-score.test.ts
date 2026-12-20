import { describe, expect, it } from "vitest";
import { MIN_SELECT_SCORE, pickSelected } from "../src/a/score";
import type { WatchItem } from "../src/a/watchlist";

/**
 * A 股选股评分门槛（2026-12-17 用户要求）：评分低于 90 分的不入选。
 * 在消息面微调后的**最终分数**上判断（90 分算入选），再按分数取前 limit 只。
 */
const item = (code: string, score: number): WatchItem => ({
  code,
  name: `股票${code}`,
  score,
  reason: `测试 ${score} 分`,
  source: "select",
  addedAt: "2026-12-17T08:00:00.000Z",
});

describe("A 股选股评分门槛", () => {
  it("门槛是 90 分：低于 90 淘汰，恰好 90 分入选", () => {
    expect(MIN_SELECT_SCORE).toBe(90);
    const picked = pickSelected(
      [item("600001", 89.9), item("600002", 90), item("600003", 95), item("600004", 90)],
      5,
    );
    expect(picked.map((entry) => entry.code)).toEqual(["600003", "600002", "600004"]);
  });

  it("先过滤再按分数取前 limit：低于分数线的不会占名额，不足不补", () => {
    const picked = pickSelected(
      [item("600001", 92), item("600002", 99), item("600003", 88), item("600004", 91)],
      2,
    );
    expect(picked.map((entry) => entry.score)).toEqual([99, 92]);
  });

  it("全部低于 90 分时返回空（宁可空仓/不补，也不放宽门槛）", () => {
    expect(pickSelected([item("600001", 89), item("600002", 70)], 5)).toEqual([]);
    expect(pickSelected([], 5)).toEqual([]);
  });
});
