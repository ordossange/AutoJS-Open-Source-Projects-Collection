import { describe, expect, it } from "vitest";
import { parseCountArg } from "../src/utils/count-arg";

/**
 * `/xj`、`/tr` 的「N | all」参数：网关与终端共用同一套语义。
 * 旧实现两处各写一遍 `Number(arg) || 20`，`/tr all` 会被当成 NaN → 默认值，
 * 用户以为「全部」却只看到 20 条。
 */
describe("parseCountArg", () => {
  it("空参数取默认值", () => {
    expect(parseCountArg("", 20)).toBe(20);
    expect(parseCountArg("   ", 3)).toBe(3);
  });

  it("all（不区分大小写）表示全量，由调用方决定怎么取", () => {
    expect(parseCountArg("all", 3)).toBe("all");
    expect(parseCountArg(" ALL ", 20)).toBe("all");
    expect(parseCountArg("All", 20)).toBe("all");
  });

  it("数字按上限夹取，非法值退回默认", () => {
    expect(parseCountArg("50", 20, 100)).toBe(50);
    expect(parseCountArg("999", 20, 100)).toBe(100);
    expect(parseCountArg("0", 20)).toBe(20);
    expect(parseCountArg("-5", 20)).toBe(20);
    expect(parseCountArg("abc", 20)).toBe(20);
    expect(parseCountArg("3.9", 20)).toBe(3);
  });

  it("/xj 上限 20、/tr 上限 100 各自独立", () => {
    expect(parseCountArg("100", 3, 20)).toBe(20);
    expect(parseCountArg("100", 20, 100)).toBe(100);
  });
});
