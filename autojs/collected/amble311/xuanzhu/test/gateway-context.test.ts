import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  DEFAULT_GATEWAY_CONTEXT_HOURS,
  MAX_GATEWAY_CONTEXT_HOURS,
  archiveSessionFile,
  describeContextPolicy,
  formatContextHours,
  parseContextHours,
  readContextPolicy,
  shouldTruncateContext,
  writeContextHours,
} from "../src/gateway/context";

/**
 * 微信频道上下文**闲置自动截断**（默认 6 小时）。
 *
 * 关键边界：
 * - 0 / off = 关闭；非法值不生效（回退下一优先级）；
 * - 环境变量优先于 context.json；上限 30 天；
 * - `shouldTruncateContext` 严格大于 TTL（正好 6 小时不截断）；
 * - 截断时旧会话文件归档为 `.bak-<时间戳>`，最多保留 3 份。
 */

describe("gateway 上下文自动截断", () => {
  let home: string;
  const originHome = process.env.XZH_GATEWAY_HOME;
  const originHours = process.env.XZH_GATEWAY_CONTEXT_HOURS;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-gw-context-"));
    process.env.XZH_GATEWAY_HOME = home;
    delete process.env.XZH_GATEWAY_CONTEXT_HOURS;
  });

  afterEach(() => {
    if (originHome === undefined) delete process.env.XZH_GATEWAY_HOME;
    else process.env.XZH_GATEWAY_HOME = originHome;
    if (originHours === undefined) delete process.env.XZH_GATEWAY_CONTEXT_HOURS;
    else process.env.XZH_GATEWAY_CONTEXT_HOURS = originHours;
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("默认 6 小时；写文件后生效，off/0 关闭", () => {
    expect(readContextPolicy(home)).toEqual({
      hours: DEFAULT_GATEWAY_CONTEXT_HOURS,
      source: "default",
    });

    const saved = writeContextHours(2, home);
    expect(saved).toEqual({ hours: 2, source: "file" });
    expect(readContextPolicy(home).hours).toBe(2);

    expect(writeContextHours(0, home).hours).toBe(0);
    expect(readContextPolicy(home).hours).toBe(0);
    expect(describeContextPolicy(readContextPolicy(home))).toContain("已关闭");
  });

  it("环境变量优先于文件，支持 off 与小数", () => {
    writeContextHours(2, home);
    process.env.XZH_GATEWAY_CONTEXT_HOURS = "0.5";
    const policy = readContextPolicy(home);
    expect(policy).toEqual({ hours: 0.5, source: "env" });
    expect(describeContextPolicy(policy)).toContain("30 分钟后");

    process.env.XZH_GATEWAY_CONTEXT_HOURS = "off";
    expect(readContextPolicy(home).hours).toBe(0);

    // 非法环境变量 → 回退文件
    process.env.XZH_GATEWAY_CONTEXT_HOURS = "abc";
    expect(readContextPolicy(home)).toEqual({ hours: 2, source: "file" });
  });

  it("解析与上限：0.01 抬到 6 分钟、超大值封顶 30 天、非法返回 undefined", () => {
    expect(parseContextHours("6")).toBe(6);
    expect(parseContextHours("0.5")).toBe(0.5);
    expect(parseContextHours("off")).toBe(0);
    expect(parseContextHours("0")).toBe(0);
    expect(parseContextHours("-3")).toBe(0);
    expect(parseContextHours("0.01")).toBe(0.1);
    expect(parseContextHours(99999)).toBe(MAX_GATEWAY_CONTEXT_HOURS);
    expect(parseContextHours("abc")).toBeUndefined();
    expect(parseContextHours(undefined)).toBeUndefined();
    expect(formatContextHours(0)).toBe("关闭");
    expect(formatContextHours(6)).toBe("6 小时");
    expect(formatContextHours(0.5)).toBe("30 分钟");
  });

  it("闲置判定：严格大于 TTL；关闭或没有上次活动时不截断", () => {
    const now = Date.parse("2026-12-15T12:00:00+08:00");
    const sixHours = 6 * 3_600_000;
    expect(shouldTruncateContext(now - sixHours, now, 6)).toBe(false);
    expect(shouldTruncateContext(now - sixHours - 1, now, 6)).toBe(true);
    expect(shouldTruncateContext(now - 7 * 3_600_000, now, 0)).toBe(false);
    expect(shouldTruncateContext(undefined, now, 6)).toBe(false);
    expect(shouldTruncateContext(now - 7 * 3_600_000, now, 6)).toBe(true);
  });

  it("截断归档：旧文件改名保留，最多 3 份归档", () => {
    const dir = path.join(home, "data", "sessions");
    fs.mkdirSync(dir, { recursive: true });
    const file = path.join(dir, "abc.jsonl");
    for (let index = 0; index < 5; index += 1) {
      fs.writeFileSync(file, `旧会话 ${index}\n`, "utf8");
      const archived = archiveSessionFile(file);
      expect(archived).toBeTruthy();
      expect(fs.existsSync(file)).toBe(false);
      expect(fs.readFileSync(archived!, "utf8")).toBe(`旧会话 ${index}\n`);
    }
    const archives = fs.readdirSync(dir).filter((name) => name.startsWith("abc.jsonl.bak-"));
    expect(archives).toHaveLength(3);
    // 没有可归档的文件时返回 undefined
    expect(archiveSessionFile(file)).toBeUndefined();
  });
});
