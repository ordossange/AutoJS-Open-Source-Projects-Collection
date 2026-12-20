import { describe, expect, it } from "vitest";
import { commandHelpLines } from "../src/core/help-text";

/**
 * `/help` 严格按当前模式过滤（2026-12-20 收紧）。
 *
 * - 普通模式：只列普通模式真正可用的命令（模式专属命令不出现，进入对应模式后各自的
 *   /help 才列出它们），保留模式切换命令与命令行段；
 * - a / btc / crm 模式：只列该模式专属 + 通用 + 界面命令；
 * - gateway（微信）：剔除仅终端可用的命令（/feed /copy /undo /thinking 等），
 *   且不给 CLI / 快捷键段。
 */

const text = (mode?: string | null, surface: "tui" | "gateway" = "tui"): string =>
  commandHelpLines(mode, surface)
    .map((line) => line.replace(/\x1b\[[0-9;?]*[a-zA-Z]/g, ""))
    .join("\n");

describe("模式化 /help", () => {
  it("普通模式：只列普通模式可用的命令（含模式切换与命令行），不含模式专属命令", () => {
    const full = text();
    expect(full).toContain("/btc [moni]");
    expect(full).toContain("/crm");
    expect(full).toContain("/switch");
    expect(full).toContain("/thinking");
    expect(full).toContain("xzh crm");
    expect(commandHelpLines().length).toBeGreaterThan(30);
    // 模式专属命令不出现（进入对应模式后各自的 /help 才列）
    expect(full).not.toContain("/watch");
    expect(full).not.toContain("/pjf");
    expect(full).not.toContain("/tz <客户>");
    expect(full).not.toContain("/reset a");
    expect(full).not.toContain("/reset moni");
    expect(full).not.toContain("/xj [");
    expect(full).not.toContain("/cj [");
    expect(full).not.toContain("/feed");
    expect(full).not.toContain("/pause");
    expect(full).not.toContain("/wakeup");
  });

  it("crm 模式：只列客户管理命令（含 /pjf /mjf），不再列 btc / A 股项", () => {
    const help = text("crm");
    expect(help).toContain("客户管理模式");
    expect(help).toContain("/new <a|btc>");
    expect(help).toContain("/pjf");
    expect(help).toContain("/mjf");
    expect(help).toContain("/tzs");
    expect(help).toContain("/info");
    expect(text()).not.toContain("/new <a|btc>");
    expect(help).not.toContain("/btc [moni]");
    expect(help).not.toContain("/watch");
    expect(help).toContain("/xzh");
    // 微信侧不列 /copy 这类界面命令，改为渠道说明
    expect(text("crm", "gateway")).not.toContain("/copy");
    expect(text("crm", "gateway")).toContain("微信侧说明");
    expect(help).toContain("/copy");
  });

  it("a 模式：只列 A 股命令", () => {
    const help = text("a");
    expect(help).toContain("A 股模式");
    expect(help).toContain("/watch");
    expect(help).toContain("/reset a");
    expect(help).toContain("/wakeup");
    expect(help).not.toContain("/pjf");
    expect(help).not.toContain("/feed");
    expect(help).toContain("/xzh");
  });

  it("btc 模式：只列 BTC 命令（含过程流与模拟盘重置）", () => {
    const help = text("btc");
    expect(help).toContain("BTC 模式");
    expect(help).toContain("/feed");
    expect(help).toContain("/reset moni");
    expect(help).not.toContain("/watch");
    expect(help).not.toContain("/pjf");
  });

  it("gateway（微信）剔除仅终端可用的命令（/feed /copy /undo /thinking 等）", () => {
    const btcGateway = text("btc", "gateway");
    expect(btcGateway).toContain("BTC 模式");
    expect(btcGateway).not.toContain("/feed");
    expect(btcGateway).not.toContain("/copy");
    // 终端侧仍包含
    expect(text("btc", "tui")).toContain("/feed");

    const normalGateway = text(null, "gateway");
    expect(normalGateway).not.toContain("/copy");
    expect(normalGateway).not.toContain("/undo");
    expect(normalGateway).not.toContain("/thinking");
    expect(normalGateway).not.toContain("快捷键");
    expect(normalGateway).toContain("微信侧说明");
    // 微信里可用/可切换的命令仍在
    expect(normalGateway).toContain("/switch");
    expect(normalGateway).toContain("/model");
  });

  it("未知模式名回退到普通模式帮助", () => {
    expect(commandHelpLines("unknown").length).toBe(commandHelpLines().length);
  });
});
