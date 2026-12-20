import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import * as dig from "../src/gateway/digest";
import { digestPath } from "../src/gateway/digest";

/**
 * 未读箱分成两类：巡检（`/xj`）与未送达成交（`/cj`）。
 *
 * 为什么要分开：巡检是可延迟内容，成交是「钱动了」。混在一个队列里，
 * 用户发 `/xj` 取巡检时可能把成交一起取走却当成巡检看，反之亦然。
 */
describe("未读箱：巡检与成交分箱", () => {
  let home: string;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-digest-"));
  });

  afterEach(() => {
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("两类内容各取各的，互不吞掉", () => {
    dig.appendDigest(home, { source: "A 股巡检结论", text: "结论一" });
    dig.appendDigest(home, {
      source: "成交未送达（重试 6 次仍未送达）",
      text: "[A 股成交]\n- 买入 600519 100 股",
      kind: "trade",
    });
    dig.appendDigest(home, { source: "A 股巡检结论", text: "结论二" });

    expect(dig.digestCount(home, "inspect")).toBe(2);
    expect(dig.digestCount(home, "trade")).toBe(1);
    // 总数仍是 3（分箱只是分类，不是复制）
    expect(dig.digestCount(home)).toBe(3);

    const trade = dig.takeDigest(home, 3, "trade");
    expect(trade.entries.map((entry) => entry.text)).toEqual([
      "[A 股成交]\n- 买入 600519 100 股",
    ]);
    expect(trade.remaining).toBe(0);
    // 取走成交后巡检一条都不该少
    expect(dig.digestCount(home, "inspect")).toBe(2);
    expect(dig.digestCount(home, "trade")).toBe(0);

    const inspect = dig.takeDigest(home, 3, "inspect");
    expect(inspect.entries.map((entry) => entry.text)).toEqual(["结论一", "结论二"]);
  });

  it("提示文案分别指向 /xj 与 /cj", () => {
    dig.appendDigest(home, { source: "巡检", text: "甲" });
    dig.appendDigest(home, { source: "成交未送达", text: "乙", kind: "trade" });
    const hint = dig.digestHint(home);
    expect(hint).toContain("1 条未读巡检");
    expect(hint).toContain("/xj");
    expect(hint).toContain("1 条未送达成交");
    expect(hint).toContain("/cj");
  });

  it("成交的取走文案用自己的说法", () => {
    dig.appendDigest(home, { source: "成交未送达", text: "丙", kind: "trade" });
    const { entries, remaining } = dig.takeDigest(home, 1, "trade");
    const text = dig.formatUnread(entries, remaining, "trade");
    expect(text).toContain("未送达成交 1 条");
    expect(dig.formatUnread([], 0, "trade")).toBe("没有未送达成交消息。");
    expect(dig.formatUnread([], 0)).toBe("没有未读巡检消息。");
  });

  it("巡检最多保留 30 条，多余未读自动删除；成交单独保留不被挤掉", () => {
    // 先写两条成交，再灌 60 条巡检把箱子撑爆
    dig.appendDigest(home, { source: "成交未送达", text: "成交一", kind: "trade" });
    dig.appendDigest(home, { source: "成交未送达", text: "成交二", kind: "trade" });
    for (let index = 0; index < 60; index += 1) {
      dig.appendDigest(home, { source: "巡检", text: `巡检 ${index}` });
    }

    // 巡检只保留最近 30 条，更早的未读自动删除
    expect(dig.digestCount(home, "inspect")).toBe(30);
    // 成交两条都还在（哪怕它们在时间上最早）
    expect(dig.digestCount(home, "trade")).toBe(2);
    expect(dig.digestCount(home)).toBe(32);
    expect(dig.takeDigest(home, 5, "trade").entries.map((entry) => entry.text)).toEqual([
      "成交一",
      "成交二",
    ]);
    // 巡检只剩最新的那批（30..59）
    const inspect = dig.takeDigest(home, 2, "inspect");
    expect(inspect.entries.map((entry) => entry.text)).toEqual(["巡检 30", "巡检 31"]);
    expect(inspect.remaining).toBe(28);
  });

  it("按模式过滤：/xj /cj 只看到当前模式的条目，其他模式原样保留", () => {
    dig.appendDigest(home, {
      source: "A 股巡检结论 10:00",
      text: "A 股巡检",
      kind: "inspect",
      mode: "a",
    });
    dig.appendDigest(home, {
      source: "BTC 实盘巡检 10:01",
      text: "BTC 实盘巡检",
      kind: "inspect",
      mode: "btc-live",
    });
    dig.appendDigest(home, {
      source: "BTC 模拟盘巡检 10:02",
      text: "BTC 模拟盘巡检",
      kind: "inspect",
      mode: "btc-paper",
    });
    dig.appendDigest(home, {
      source: "成交未送达（重试）",
      text: "[A 股成交]\n- 卖出 600519",
      kind: "trade",
      mode: "a",
    });
    dig.appendDigest(home, {
      source: "成交未送达（超时）",
      text: "[BTC 成交]\n- 模拟盘 平多 BTCUSDT",
      kind: "trade",
      mode: "btc-paper",
    });

    expect(dig.digestScopeForMode({ name: "a" })).toBe("a");
    expect(dig.digestScopeForMode({ name: "btc", paper: true })).toBe("btc-paper");
    expect(dig.digestScopeForMode({ name: "btc", paper: false })).toBe("btc-live");
    expect(dig.digestScopeForMode(null)).toBeUndefined();
    expect(dig.digestScopeForMode({ name: "crm" })).toBeUndefined();

    // 提示也只算当前模式
    expect(dig.digestHint(home, "a")).toContain("1 条未读巡检");
    expect(dig.digestHint(home, "a")).toContain("1 条未送达成交");
    expect(dig.digestHint(home, "btc-paper")).toContain("1 条未读巡检");
    expect(dig.digestHint(home, "btc-paper")).toContain("1 条未送达成交");
    expect(dig.digestHint(home, "btc-live")).toContain("1 条未读巡检");
    expect(dig.digestHint(home, "btc-live")).not.toContain("/cj");

    // /xj 在 A 股模式只取 A 股巡检，BTC 巡检原样保留
    const aInspect = dig.takeDigest(home, 10, "inspect", "a");
    expect(aInspect.entries.map((entry) => entry.text)).toEqual(["A 股巡检"]);
    expect(aInspect.remaining).toBe(0);
    expect(dig.digestCount(home, "inspect", "btc-live")).toBe(1);
    expect(dig.digestCount(home, "inspect", "btc-paper")).toBe(1);

    // /cj 在 A 股模式只取 A 股成交
    const aTrade = dig.takeDigest(home, 10, "trade", "a");
    expect(aTrade.entries.map((entry) => entry.text)).toEqual(["[A 股成交]\n- 卖出 600519"]);
    expect(dig.digestCount(home, "trade", "btc-paper")).toBe(1);
    expect(dig.digestCount(home, "trade", "a")).toBe(0);
  });

  it("老条目没有 mode 字段时：从 source / 成交标题推断模式", () => {
    const file = digestPath(home);
    fs.mkdirSync(path.dirname(file), { recursive: true });
    const rows = [
      { at: "2026-12-19T02:00:00.000Z", source: "A 股巡检结论 10:00", text: "老 A 股" },
      { at: "2026-12-19T02:01:00.000Z", source: "BTC 实盘巡检 10:01", text: "老实盘" },
      { at: "2026-12-19T02:02:00.000Z", source: "BTC 模拟盘巡检 10:02", text: "老模拟盘" },
      {
        at: "2026-12-19T02:03:00.000Z",
        source: "成交未送达（重试 6 次仍未送达）",
        text: "[A 股成交]\n- 买入 600519",
        kind: "trade",
      },
    ];
    fs.writeFileSync(file, rows.map((row) => `${JSON.stringify(row)}\n`).join(""), "utf8");

    expect(dig.readDigest(home, "inspect", "a").map((entry) => entry.text)).toEqual(["老 A 股"]);
    expect(dig.readDigest(home, "inspect", "btc-live").map((entry) => entry.text)).toEqual([
      "老实盘",
    ]);
    expect(dig.readDigest(home, "inspect", "btc-paper").map((entry) => entry.text)).toEqual([
      "老模拟盘",
    ]);
    expect(dig.readDigest(home, "trade", "a").map((entry) => entry.text)).toEqual([
      "[A 股成交]\n- 买入 600519",
    ]);
    expect(dig.readDigest(home, "trade", "btc-paper")).toEqual([]);
  });

  it("老条目没有 kind 字段时按巡检处理（升级兼容）", () => {
    const file = digestPath(home);
    fs.mkdirSync(path.dirname(file), { recursive: true });
    fs.writeFileSync(
      file,
      `${JSON.stringify({ at: new Date().toISOString(), source: "巡检", text: "老数据" })}\n`,
      "utf8",
    );
    expect(dig.digestKindOf(dig.readDigest(home)[0])).toBe("inspect");
    expect(dig.takeDigest(home, 1, "trade").entries).toHaveLength(0);
    expect(dig.digestCount(home, "inspect")).toBe(1);
  });
});
