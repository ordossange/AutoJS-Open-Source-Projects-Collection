import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  __resetDiagLogState,
  clearDiagLog,
  logEvent,
  readDiagLogTail,
  recentDiagEvents,
} from "../src/utils/diag-log";
import {
  clearErrorReports,
  listErrorReports,
  recordErrorReport,
} from "../src/utils/error-reports";
import { buildBugBundle } from "../src/cli/commands/bug";

/**
 * 诊断日志与 bug 收集：
 * - diag.jsonl 滚动事件日志（脱敏 / 截断 / 环形缓冲）；
 * - 错误报告附带出错前的事件面包屑；
 * - `xzh bug` 反馈包聚合各来源信息。
 */

describe("诊断事件日志 (diag-log)", () => {
  beforeEach(() => {
    clearDiagLog();
    __resetDiagLogState();
  });
  afterEach(() => {
    clearDiagLog();
    __resetDiagLogState();
    clearErrorReports();
  });

  it("写入 JSONL：带时间戳/种类，敏感信息脱敏，超长字符串截断", () => {
    logEvent("model.call", {
      ok: true,
      ms: 123,
      token: "sk-abcdefghijklmnop",
      error: "Authorization: Bearer abcdefgh12345678",
      long: "x".repeat(1000),
    });
    const lines = readDiagLogTail(10);
    expect(lines).toHaveLength(1);
    const event = JSON.parse(lines[0]) as Record<string, unknown>;
    expect(event.kind).toBe("model.call");
    expect(typeof event.t).toBe("string");
    expect(event.ms).toBe(123);
    expect(String(event.token)).toContain("sk-***");
    expect(String(event.error)).toContain("Bearer ***");
    expect(String(event.long).length).toBeLessThanOrEqual(401);
  });

  it("内存环保留最近事件；readDiagLogTail 返回尾部 N 条", () => {
    for (let index = 0; index < 5; index += 1) logEvent("tick", { index });
    expect(recentDiagEvents(3).map((event) => event.index)).toEqual([2, 3, 4]);
    expect(readDiagLogTail(2)).toHaveLength(2);
    expect(JSON.parse(readDiagLogTail(1)[0]).index).toBe(4);
  });

  it("日志路径遵循 XZH_HOME 隔离，clearDiagLog 清空", () => {
    logEvent("x", {});
    expect(readDiagLogTail(5)).toHaveLength(1);
    clearDiagLog();
    expect(readDiagLogTail(5)).toHaveLength(0);
    expect(recentDiagEvents(5)).toHaveLength(0);
  });
});

describe("错误报告附带诊断事件面包屑", () => {
  beforeEach(() => {
    clearDiagLog();
    __resetDiagLogState();
  });
  afterEach(() => {
    clearDiagLog();
    __resetDiagLogState();
    clearErrorReports();
  });

  it("report.events 记录出错前的最近事件，并写一条 error.report 事件", () => {
    logEvent("model.call", { ok: false, error: "boom" });
    logEvent("tool.call", { name: "bash", ok: false });
    const file = recordErrorReport({
      kind: "turn-failed",
      category: "bug",
      error: new Error("boom"),
    });
    expect(file).toBeTruthy();
    const reports = listErrorReports();
    const events = reports[0].events ?? [];
    expect(events.some((event) => event.kind === "model.call")).toBe(true);
    expect(events.some((event) => event.kind === "tool.call")).toBe(true);
    expect(
      readDiagLogTail(5).some((line) => line.includes('"error.report"')),
    ).toBe(true);
  });
});

describe("bug 反馈包", () => {
  it("聚合环境 / 配置 / 错误报告 / 诊断事件 / 会话片段等章节", () => {
    logEvent("run.start", { mode: "xzh", model: "fake" });
    const bundle = buildBugBundle({ events: 10 });
    expect(bundle.text).toContain("# 玄猪（xzh）问题反馈包");
    expect(bundle.text).toContain("## 配置摘要");
    expect(bundle.text).toContain("## 错误报告");
    expect(bundle.text).toContain("## 最近诊断事件");
    expect(bundle.text).toContain("run.start");
    expect(bundle.text).toContain("## 最近会话片段");
    expect(bundle.text).toContain("## 其他日志位置");
    expect(bundle.stats.events).toBeGreaterThan(0);
  });
});
