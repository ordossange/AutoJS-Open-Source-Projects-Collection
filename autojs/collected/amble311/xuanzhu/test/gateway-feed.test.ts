import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterAll, beforeAll, beforeEach, describe, expect, it } from "vitest";
import { appendInspectEvent, inspectStreamPath } from "../src/btc/inspect-stream";
import { appendAInspectEvent } from "../src/a/inspect-stream";
import { digestPath, formatUnread, readDigest, takeDigest } from "../src/gateway/digest";
import {
  btcRoundLabel,
  composeAStreamText,
  composeRoundText,
  groupInspectRounds,
  isRoundFinished,
  pickBtcImportant,
  readFeedOffsets,
  runFeedTick,
  type RoundBlock,
} from "../src/gateway/feed";
import { parseGatewayCommand } from "../src/gateway/service";

/**
 * gateway 出站转发（2026-12-10 用户设定）：
 * **只主动推成交；巡检内容与未成交挂单一律进「未读巡检箱」，由 `/xj` 拉取。**
 *
 * 关键不变量：
 * ① btc / A 股巡检结论不再 `send`，而是落进 `run/digest.jsonl`；
 * ② A 股动作账本里只有 buy / sell 走推送（`trade`），`select` 进未读箱；
 * ③ 首次接入从文件末尾开始（不回放历史）；④ 按轮聚合（一轮一条未读）。
 */

describe("btc 事件筛选与按轮聚合", () => {
  it("只保留结论 / 提示 / 错误，思考与工具过程不推", () => {
    const kept = pickBtcImportant([
      { ts: "t", round: "r", kind: "reasoning", text: "思考过程" },
      { ts: "t", round: "r", kind: "tool", text: "调工具" },
      { ts: "t", round: "r", kind: "text", text: "结论：观望" },
      { ts: "t", round: "r", kind: "error", text: "行情失败" },
      { ts: "t", round: "r", kind: "notice", text: "已暂停" },
    ]);
    expect(kept.map((event) => event.kind)).toEqual(["text", "error", "notice"]);
  });

  it("同一轮的流式增量拼成一段正文，不同轮分开", () => {
    const blocks = groupInspectRounds([
      { event: { ts: "t1", round: "r1", kind: "text", text: "结论：观望" }, end: 10 },
      { event: { ts: "t2", round: "r1", kind: "text", text: "，不新开仓。" }, end: 20 },
      { event: { ts: "t3", round: "r1", kind: "round-end", text: "结论：观望，不新开仓。" }, end: 30 },
      { event: { ts: "t4", round: "r2", kind: "text", text: "第二轮" }, end: 40 },
    ]);
    expect(blocks.map((block) => block.round)).toEqual(["r1", "r2"]);
    expect(blocks[0].end).toBe(30);
    expect(composeRoundText(blocks[0].events)).toBe("结论：观望，不新开仓。");
  });

  it("未结束的轮次不落未读；round-end 之后才算结束", () => {
    const running: RoundBlock = {
      round: "2026-11-14T12:03:44.397Z",
      events: [
        {
          ts: new Date().toISOString(),
          round: "2026-11-14T12:03:44.397Z",
          kind: "text",
          text: "本轮巡检完成",
        },
      ],
      end: 100,
    };
    expect(isRoundFinished(running, undefined)).toBe(false);

    const finished: RoundBlock = {
      round: "2026-11-14T12:03:44.397Z",
      events: [
        ...running.events,
        { ts: "t", round: "2026-11-14T12:03:44.397Z", kind: "text", text: "，结论：观望。" },
        { ts: "t", round: "2026-11-14T12:03:44.397Z", kind: "round-end", text: "结论：观望。" },
      ],
      end: 200,
    };
    expect(isRoundFinished(finished, undefined)).toBe(true);
    expect(composeRoundText(finished.events)).toBe("本轮巡检完成，结论：观望。");
  });
});

describe("A 股巡检结论正文", () => {
  const conclusion = [
    "**结论（2026-11-19 收盘总结）：**",
    "",
    "| 代码 | 名称 | 方向 | 15m 分 | 动作 | 依据 |",
    "|---|---|---|---|---|---|",
    "| 601939 | 建设银行 | long | 100 | 持有 | 15m 满分，止损 12.1 未触发 |",
    "",
    "**账户**：总资产 1,003,211.92，可用 504,061.92。",
  ].join("\n");

  it("结论正文逐字保留（错误事件另起一行）", () => {
    const body = composeAStreamText([
      { ts: "t", kind: "text", text: conclusion },
      { ts: "t", kind: "error", text: "行情超时" },
    ]);
    expect(body).toContain("601939");
    expect(body).toContain("账户");
    expect(body).toContain("· 巡检异常：行情超时");
  });
});

describe("/xj 命令解析（走 raw 路由，不改模式）", () => {
  it("/xj、/xj 5、/xj all 都识别为普通命令", () => {
    expect(parseGatewayCommand("/xj")).toEqual({ kind: "raw", name: "xj", arg: "" });
    expect(parseGatewayCommand("/xj 5")).toEqual({ kind: "raw", name: "xj", arg: "5" });
    expect(parseGatewayCommand("/xj all")).toEqual({ kind: "raw", name: "xj", arg: "all" });
  });
});

describe("未读箱：取走即已读（FIFO）", () => {
  it("先取最早的，剩余条数如实告知；取空后回复「没有未读」", () => {
    const home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-unread-"));
    try {
      const file = digestPath(home);
      fs.mkdirSync(path.dirname(file), { recursive: true });
      for (const text of ["第一条", "第二条", "第三条"]) {
        fs.appendFileSync(
          file,
          `${JSON.stringify({ at: "2026-12-10T01:00:00.000Z", source: "A 股巡检结论", text })}\n`,
          "utf8",
        );
      }

      const first = takeDigest(home, 2);
      expect(first.entries.map((entry) => entry.text)).toEqual(["第一条", "第二条"]);
      expect(first.remaining).toBe(1);
      const text = formatUnread(first.entries, first.remaining);
      expect(text).toContain("本次 2 条");
      expect(text).toContain("还有 1 条更早的未读");

      const rest = takeDigest(home, 3);
      expect(rest.entries.map((entry) => entry.text)).toEqual(["第三条"]);
      expect(rest.remaining).toBe(0);
      expect(readDigest(home)).toEqual([]);

      expect(takeDigest(home, 3).entries).toEqual([]);
      expect(formatUnread([], 0)).toBe("没有未读巡检消息。");
    } finally {
      fs.rmSync(home, { recursive: true, force: true });
    }
  });

  it("limit=0（/xj all）一次取完", () => {
    const home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-unread-all-"));
    try {
      const file = digestPath(home);
      fs.mkdirSync(path.dirname(file), { recursive: true });
      for (const text of ["a", "b", "c"]) {
        fs.appendFileSync(
          file,
          `${JSON.stringify({ at: "2026-12-10T01:00:00.000Z", source: "BTC 实盘巡检", text })}\n`,
          "utf8",
        );
      }
      const all = takeDigest(home, 0);
      expect(all.entries).toHaveLength(3);
      expect(all.remaining).toBe(0);
    } finally {
      fs.rmSync(home, { recursive: true, force: true });
    }
  });

  it("maxChars 限制单次取出的正文长度，超出部分留在未读箱下次再取", () => {
    // 2026-12-20：`/xj all` 一次取 50 条巡检 = 53192 字 → 27 块气泡，
    // 发到第 11 块被 iLink 拒收（ret=-2），回复卡死重试 363 次。
    const home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-unread-maxchars-"));
    try {
      const file = digestPath(home);
      fs.mkdirSync(path.dirname(file), { recursive: true });
      for (let index = 0; index < 6; index += 1) {
        fs.appendFileSync(
          file,
          `${JSON.stringify({
            at: "2026-12-10T01:00:00.000Z",
            source: "A 股巡检结论",
            text: "x".repeat(800),
          })}\n`,
          "utf8",
        );
      }
      // 每条成本 800 + 140（标题/空行开销）= 940；预算 2000 → 一次只取 2 条
      const first = takeDigest(home, 0, "inspect", undefined, 2_000);
      expect(first.entries).toHaveLength(2);
      expect(first.remaining).toBe(4);
      const rest = takeDigest(home, 0, "inspect", undefined, 2_000);
      expect(rest.entries).toHaveLength(2);
      expect(rest.remaining).toBe(2);
      const tail = takeDigest(home, 0, "inspect", undefined, 2_000);
      expect(tail.entries).toHaveLength(2);
      expect(tail.remaining).toBe(0);
      expect(readDigest(home)).toEqual([]);
    } finally {
      fs.rmSync(home, { recursive: true, force: true });
    }
  });
});

describe("转发循环", () => {
  let root: string;
  let btcHome: string;
  let aHome: string;
  let gatewayHome: string;
  let offsetsFile: string;
  const saved: Record<string, string | undefined> = {};

  beforeAll(() => {
    root = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-feed-"));
    btcHome = path.join(root, "btc");
    aHome = path.join(root, "a");
    gatewayHome = path.join(root, "gateway");
    fs.mkdirSync(btcHome, { recursive: true });
    fs.mkdirSync(aHome, { recursive: true });
    fs.mkdirSync(gatewayHome, { recursive: true });
    for (const key of ["XZH_BTC_HOME", "XZH_A_HOME", "XZH_GATEWAY_HOME"]) {
      saved[key] = process.env[key];
      process.env[key] =
        key === "XZH_BTC_HOME" ? btcHome : key === "XZH_A_HOME" ? aHome : gatewayHome;
    }
    offsetsFile = path.join(root, "feed-offsets.json");
  });

  afterAll(() => {
    for (const key of Object.keys(saved)) {
      if (saved[key] === undefined) delete process.env[key];
      else process.env[key] = saved[key];
    }
    fs.rmSync(root, { recursive: true, force: true });
  });

  beforeEach(() => {
    fs.rmSync(offsetsFile, { force: true });
    fs.rmSync(digestPath(gatewayHome), { force: true });
  });

  const appendBtc = (
    kind: "reasoning" | "text" | "error" | "round-end",
    text: string,
    round = "r1",
  ): void => {
    appendInspectEvent({ round, kind, text }, btcHome);
  };

  const tick = async (
    send: (text: string, kind?: "inspect" | "trade") => Promise<boolean> = async () => true,
  ): Promise<{
    sent: Array<{ text: string; kind?: string; units?: number; mode?: string }>;
    logs: string[];
  }> => {
    const sent: Array<{ text: string; kind?: string; units?: number; mode?: string }> = [];
    const logs: string[] = [];
    await runFeedTick({
      offsetsFile,
      gatewayHome,
      log: (message) => logs.push(message),
      send: async (text, kind, _source, units, mode) => {
        sent.push({ text, kind, units, mode });
        return send(text, kind);
      },
    });
    return { sent, logs };
  };

  it("首次接入只初始化偏移，不回放历史，也不写未读箱", async () => {
    appendBtc("text", "历史结论");
    const { sent } = await tick();
    expect(sent).toEqual([]);
    expect(readDigest(gatewayHome)).toEqual([]);
    expect(readFeedOffsets(offsetsFile).btc).toBeGreaterThan(0);
  });

  it("btc 一轮结束后进未读箱：不推送、不落思考，偏移推进且不重复", async () => {
    await tick();
    appendBtc("reasoning", "思考过程");
    appendBtc("text", "结论：RSI 超买，减仓");
    appendBtc("error", "下单被拒：余额不足");

    const { sent, logs } = await tick();
    expect(sent).toEqual([]); // 巡检不再主动推
    const entries = readDigest(gatewayHome);
    expect(entries).toHaveLength(1);
    // round id 是 "r1"（不是时间戳）时没有时间后缀 —— 标题只保留角色
    expect(entries[0].source).toMatch(/^BTC 实盘巡检( \d{2}:\d{2})?$/);
    expect(entries[0].mode).toBe("btc-live");
    expect(entries[0].text).toContain("结论：RSI 超买，减仓");
    expect(entries[0].text).toContain("下单被拒：余额不足");
    expect(entries[0].text).not.toContain("思考过程");
    expect(logs.some((line) => line.includes("未读箱"))).toBe(true);

    const again = await tick();
    expect(again.sent).toEqual([]);
    expect(readDigest(gatewayHome)).toHaveLength(1);
  });

  it("同一轮未结束不落未读，结束后整轮只落一条", async () => {
    await tick();
    const before = readFeedOffsets(offsetsFile).btc;

    appendBtc("text", "本轮巡检完成，结论：");
    await tick();
    expect(readDigest(gatewayHome)).toEqual([]);
    expect(readFeedOffsets(offsetsFile).btc).toBe(before);

    appendBtc("text", "观望，不新开仓。");
    await tick();
    expect(readDigest(gatewayHome)).toEqual([]);

    appendBtc("round-end", "观望，不新开仓。");
    await tick();
    const entries = readDigest(gatewayHome);
    expect(entries).toHaveLength(1);
    expect(entries[0].text).toBe("本轮巡检完成，结论：观望，不新开仓。");
    expect(readFeedOffsets(offsetsFile).btc).toBeGreaterThan(before);
  });

  it("下一轮开始也视为上一轮结束（后端没写 round-end 时）", async () => {
    await tick();
    appendBtc("text", "第一轮结论", "r1");
    appendBtc("text", "第二轮结论", "r2");
    await tick();

    const entries = readDigest(gatewayHome);
    expect(entries).toHaveLength(1);
    expect(entries[0].text).toContain("第一轮结论");
    expect(entries[0].text).not.toContain("第二轮结论");

    appendBtc("round-end", "第二轮结论", "r2");
    await tick();
    expect(readDigest(gatewayHome)).toHaveLength(2);
    expect(readDigest(gatewayHome)[1].text).toContain("第二轮结论");
  });

  it("实盘 / 模拟盘按各自 role 标注；没有 role 时中性化", async () => {
    await tick();
    const savedRole = process.env.XZH_BTC_ROLE;
    delete process.env.XZH_BTC_ROLE;
    try {
      appendInspectEvent(
        { round: "r-paper", kind: "text", text: "模拟盘结论", role: "paper" },
        btcHome,
      );
      appendInspectEvent(
        { round: "r-paper", kind: "round-end", text: "模拟盘结论", role: "paper" },
        btcHome,
      );
      appendInspectEvent(
        { round: "r-live", kind: "text", text: "实盘结论", role: "live" },
        btcHome,
      );
      appendInspectEvent(
        { round: "r-live", kind: "round-end", text: "实盘结论", role: "live" },
        btcHome,
      );
      // 旧版后端写的行：没有 role 字段（`appendInspectEvent` 会自动补，所以直接写原文）
      const raw = [
        { ts: "2026-11-26T09:32:30.000Z", round: "r-old", kind: "text", text: "旧后端的结论" },
        {
          ts: "2026-11-26T09:33:20.000Z",
          round: "r-old",
          kind: "round-end",
          text: "旧后端的结论",
        },
      ];
      fs.appendFileSync(
        inspectStreamPath(btcHome),
        raw.map((event) => `${JSON.stringify(event)}\n`).join(""),
        "utf8",
      );

      await tick();
      const sources = readDigest(gatewayHome).map((entry) => entry.source);
      expect(sources[0]).toMatch(/^BTC 模拟盘巡检/);
      expect(sources[1]).toMatch(/^BTC 实盘巡检/);
      expect(sources[2]).toMatch(/^BTC 巡检/);
      expect(readDigest(gatewayHome).map((entry) => entry.mode)).toEqual([
        "btc-paper",
        "btc-live",
        "btc",
      ]);
      expect(readDigest(gatewayHome)[2].text).toContain("旧后端的结论");
    } finally {
      if (savedRole === undefined) delete process.env.XZH_BTC_ROLE;
      else process.env.XZH_BTC_ROLE = savedRole;
    }
  });

  it("A 股动作账本：只有成交进推送，拒单与选股进未读箱", async () => {
    const actionsFile = path.join(aHome, "monitor", "actions.jsonl");
    fs.mkdirSync(path.dirname(actionsFile), { recursive: true });
    const entry = (value: Record<string, unknown>): void => {
      fs.appendFileSync(actionsFile, `${JSON.stringify(value)}\n`, "utf8");
    };

    entry({ kind: "select", codes: ["600519", "300750"] });
    await tick(); // 首次：初始化偏移到当前末尾

    entry({ kind: "select", codes: ["600519", "300750", "000001"] });
    entry({ kind: "buy", code: "600519", ok: true, message: "买入 贵州茅台 100 股 @ 10.00" });
    entry({ kind: "buy", code: "601985", ok: true, message: "买入 中国核电 20600 股 @ 9.70" });
    // 同一笔拒单被 Agent 试了两次：客户不该收到，未读箱也只留一行
    entry({ kind: "sell", code: "600519", ok: false, message: "可卖不足：T+1 可卖 0 股" });
    entry({ kind: "sell", code: "600519", ok: false, message: "可卖不足：T+1 可卖 0 股" });
    const { sent } = await tick();

    // 只有真实成交进 trade 推送
    expect(sent).toHaveLength(1);
    expect(sent[0].kind).toBe("trade");
    expect(sent[0].mode).toBe("a");
    expect(sent[0].text).toContain("[A 股成交]");
    expect(sent[0].text).toContain("买入 贵州茅台 100 股 @ 10.00");
    expect(sent[0].text).toContain("买入 中国核电 20600 股 @ 9.70");
    // 一条气泡里 2 条成交：units=2，送达后按条扣分
    expect(sent[0].units).toBe(2);
    expect(sent[0].text).not.toContain("卖出失败");
    expect(sent[0].text).not.toContain("选股");

    const entries = readDigest(gatewayHome);
    expect(entries).toHaveLength(1);
    expect(entries[0].source).toBe("A 股动作");
    expect(entries[0].mode).toBe("a");
    expect(entries[0].text).toContain("选股 3 只：600519、300750、000001");
    expect(entries[0].text).toContain("卖出失败：可卖不足：T+1 可卖 0 股");
    // 重复的拒单在未读箱里被去重成一行
    expect(entries[0].text.match(/卖出失败/g)).toHaveLength(1);
  });

  it("未成交的挂单不推客户：只进未读箱（/xj），不产生 trade 推送", async () => {
    const actionsFile = path.join(aHome, "monitor", "actions.jsonl");
    fs.mkdirSync(path.dirname(actionsFile), { recursive: true });
    fs.appendFileSync(
      actionsFile,
      `${JSON.stringify({ kind: "select", codes: ["600519"] })}\n`,
      "utf8",
    );
    await tick(); // 初始化偏移

    fs.appendFileSync(
      actionsFile,
      `${JSON.stringify({
        kind: "sell",
        code: "600519",
        ok: true,
        status: "open",
        message: "挂单 卖 600519 贵州茅台 100 @ 10.00（open）",
      })}\n`,
      "utf8",
    );
    const { sent } = await tick();
    // 挂单不是成交：客户收不到任何消息（也就不扣积分）
    expect(sent).toHaveLength(0);
    const entries = readDigest(gatewayHome);
    expect(entries).toHaveLength(1);
    expect(entries[0].source).toBe("A 股动作");
    expect(entries[0].text).toContain("挂单 卖 600519");
    expect(entries[0].text).not.toContain("成交");
  });

  it("成交推送失败时不推进 A 股偏移，下轮重试", async () => {
    const actionsFile = path.join(aHome, "monitor", "actions.jsonl");
    fs.mkdirSync(path.dirname(actionsFile), { recursive: true });
    fs.appendFileSync(
      actionsFile,
      `${JSON.stringify({ kind: "buy", message: "买入 贵州茅台 100 股" })}\n`,
      "utf8",
    );
    await tick(); // 初始化偏移（这一步已经越过上面那行）

    fs.appendFileSync(
      actionsFile,
      `${JSON.stringify({ kind: "sell", message: "卖出 贵州茅台 100 股" })}\n`,
      "utf8",
    );
    const before = readFeedOffsets(offsetsFile).a;
    const failed = await tick(async () => false);
    expect(failed.sent).toHaveLength(1);
    expect(readFeedOffsets(offsetsFile).a).toBe(before);

    const retried = await tick();
    expect(retried.sent).toHaveLength(1);
    expect(retried.sent[0].text).toContain("卖出 贵州茅台");
    expect(readFeedOffsets(offsetsFile).a).toBe(fs.statSync(actionsFile).size);
  });

  it("A 股巡检结论进未读箱（不推送），按轮聚合", async () => {
    await tick();
    const before = readFeedOffsets(offsetsFile)["a-stream"];

    appendAInspectEvent("start", "盘中巡检");
    appendAInspectEvent("text", "第一段：601988 中国银行 持有");
    await tick();
    expect(readDigest(gatewayHome)).toEqual([]);
    expect(readFeedOffsets(offsetsFile)["a-stream"]).toBe(before);

    appendAInspectEvent("text", "第二段：结论 观望，排期 13:45");
    appendAInspectEvent("end", "工具 2 次");
    const { sent } = await tick();
    expect(sent).toEqual([]);

    const entries = readDigest(gatewayHome);
    expect(entries).toHaveLength(1);
    expect(entries[0].source).toMatch(/^A 股巡检结论 \d{2}:\d{2}$/);
    expect(entries[0].mode).toBe("a");
    expect(entries[0].text).toContain("第一段");
    expect(entries[0].text).toContain("第二段");
  });

  it("btcRoundLabel 只认事件里的 role，不跟着进程 env 猜", () => {
    expect(
      btcRoundLabel({
        round: "r",
        events: [{ ts: "t", round: "r", kind: "text", text: "x", role: "paper" }],
        end: 1,
      }),
    ).toBe("BTC 模拟盘巡检");
    expect(
      btcRoundLabel({ round: "r", events: [{ ts: "t", round: "r", kind: "text", text: "x" }], end: 1 }),
    ).toBe("BTC 巡检");
  });
});
