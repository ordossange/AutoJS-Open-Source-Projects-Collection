import { describe, expect, it } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { Agent, type AgentEvents } from "../src/core/agent";
import { DEFAULT_CONFIG, type ModelEntry } from "../src/config/store";
import type { ChatOptions, LLMProvider, StreamChunk } from "../src/llm/types";
import { grepTool, readFileTool } from "../src/tools/filesystem";
import type { ToolDefinition } from "../src/tools/types";

/**
 * 翻页循环闸门（2026-12-16 erp 子代理事故）：
 * 子代理对同一句 `grep axios` 连续把 offset 从 11 猜到 12、13…（仓库里没有匹配），
 * 参数每次不同导致「完全相同签名」检测一次都没命中，一直烧到 60 轮上限。
 * 现在按「去掉 offset / limit 的同目标签名」归组：没有新结果后跳过后续翻页，并中止本轮。
 */

const model: ModelEntry = { id: "fake/fake", provider: "fake", model: "fake", contextWindow: 100_000 };
const configOf = () => ({ ...DEFAULT_CONFIG, provider: "fake", model: "fake", models: [model] });
const tmpCwd = (): string => fs.mkdtempSync(path.join(os.tmpdir(), "xzh-paging-"));

const events = (notices: string[] = []): AgentEvents => ({
  onText: () => undefined,
  onToolStart: () => undefined,
  onToolEnd: () => undefined,
  onStatus: () => undefined,
  onNotice: (message) => notices.push(message),
  confirm: async () => true,
});

/** 依次发出准备好的工具调用（一次一轮），用完后给出结论 */
const callProvider = (steps: Array<{ name: string; args: Record<string, unknown> }>): LLMProvider => {
  let index = 0;
  return {
    id: "fake",
    model: "fake",
    async *chat(_options: ChatOptions): AsyncGenerator<StreamChunk> {
      const step = steps[index];
      index += 1;
      if (!step) {
        yield { type: "text", text: "完成" };
        yield { type: "done", finishReason: "stop" };
        return;
      }
      yield {
        type: "tool_call",
        toolCall: { id: `c${index}`, name: step.name, arguments: JSON.stringify(step.args) },
      };
      yield { type: "done", finishReason: "tool_calls" };
    },
  };
};

describe("翻页循环闸门", () => {
  it("grep 未找到匹配后继续增大 offset：第二次跳过、第三次中止（真实 grep 只执行一次）", async () => {
    const cwd = tmpCwd();
    const notices: string[] = [];
    const agent = new Agent(
      callProvider([
        { name: "grep", args: { pattern: "axios", include: "*.ts", offset: 11 } },
        { name: "grep", args: { pattern: "axios", include: "*.ts", offset: 12 } },
        { name: "grep", args: { pattern: "axios", include: "*.ts", offset: 13 } },
        { name: "grep", args: { pattern: "axios", include: "*.ts", offset: 14 } },
      ]),
      configOf(),
      cwd,
      events(notices),
      model,
      { tools: [grepTool] },
    );

    await agent.run("调研后端结构");

    expect(agent.getAbortReason()).toContain("翻页无新结果");
    const toolResults = agent.messages.filter((message) => message.role === "tool");
    // 第一次真实执行（未找到匹配），第二次被跳过，第三次触发中止
    expect(toolResults.filter((message) => message.content.includes("未找到匹配内容"))).toHaveLength(1);
    expect(toolResults.some((message) => message.content.includes("本次调用已跳过"))).toBe(true);
    // 无匹配时提示「可能不存在，换关键词 / 用 code_nav 确认实际名称」，而不是讲翻页
    expect(toolResults.some((message) => message.content.includes("这次 grep **没有匹配**"))).toBe(true);
    expect(toolResults.some((message) => message.content.includes("可能**根本不存在**"))).toBe(true);
    expect(notices.some((message) => message.includes("反复翻页"))).toBe(true);
  });

  it("同一查询交替换 include 也算各自循环，仍会在几轮内中止", async () => {
    const cwd = tmpCwd();
    const agent = new Agent(
      callProvider([
        { name: "grep", args: { pattern: "axios", include: "*.ts", offset: 11 } },
        { name: "grep", args: { pattern: "axios", include: "*.vue", offset: 11 } },
        { name: "grep", args: { pattern: "axios", include: "*.ts", offset: 12 } },
        { name: "grep", args: { pattern: "axios", include: "*.vue", offset: 12 } },
        { name: "grep", args: { pattern: "axios", include: "*.ts", offset: 13 } },
        { name: "grep", args: { pattern: "axios", include: "*.vue", offset: 13 } },
      ]),
      configOf(),
      cwd,
      events(),
      model,
      { tools: [grepTool] },
    );

    await agent.run("调研后端结构");
    expect(agent.getAbortReason()).toContain("翻页无新结果");
    // 每个 include 各自只真实执行一次
    const executed = agent.messages.filter(
      (message) => message.role === "tool" && message.content.includes("未找到匹配内容"),
    );
    expect(executed).toHaveLength(2);
  });

  it("read_file offset 超出文件末尾：报错而非空内容，继续翻页同样会中止", async () => {
    const cwd = tmpCwd();
    fs.writeFileSync(path.join(cwd, "a.txt"), "line1\nline2\n");
    const beyond = await readFileTool.execute({ path: "a.txt", offset: 99 }, { cwd, autoApprove: true });
    expect(beyond.ok).toBe(false);
    expect(beyond.content).toContain("超出文件行数");
    expect(beyond.content).toContain("不要继续增大 offset");

    const agent = new Agent(
      callProvider([
        { name: "read_file", args: { path: "a.txt", offset: 99, limit: 10 } },
        { name: "read_file", args: { path: "a.txt", offset: 100, limit: 10 } },
        { name: "read_file", args: { path: "a.txt", offset: 101, limit: 10 } },
      ]),
      configOf(),
      cwd,
      events(),
      model,
      { tools: [readFileTool] },
    );
    await agent.run("读文件");
    expect(agent.getAbortReason()).toContain("翻页无新结果");
  });

  it("正常翻页不受影响（每页都有新内容）；超过页数上限才中止", async () => {
    let executed = 0;
    const fakeGrep: ToolDefinition = {
      name: "grep",
      description: "测试用",
      parameters: {
        type: "object",
        properties: {
          pattern: { type: "string" },
          offset: { type: "integer" },
        },
        required: ["pattern"],
      },
      async execute(args) {
        executed += 1;
        return { ok: true, content: `match page offset=${String(args.offset ?? 0)}` };
      },
    };
    const steps = Array.from({ length: 7 }, (_, index) => ({
      name: "grep",
      args: { pattern: "hit", offset: index * 100 },
    }));
    const agent = new Agent(
      callProvider(steps),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeGrep] },
    );

    await agent.run("翻页");
    // 前 6 页（上限）正常执行，第 7 次在预检查被中止
    expect(executed).toBe(6);
    expect(agent.getAbortReason()).toContain("翻页过多");
  });

  it("无匹配后原样重复同一查询不算翻页：照常执行，不会按翻页中止", async () => {
    // 2026-12-20 实测：模型在 grep 无匹配后原样重复了同一条查询，
    // 旧逻辑把它当成「翻页」跳过两次就中止整轮（提示里还说「仅改 offset / limit」）。
    // 原样重复归既有「重复调用检测」管（第 2 次提醒、第 4 次自我修正/中止）。
    let executed = 0;
    const fakeGrep: ToolDefinition = {
      name: "grep",
      description: "测试用",
      parameters: {
        type: "object",
        properties: {
          pattern: { type: "string" },
          path: { type: "string" },
          include: { type: "string" },
        },
        required: ["pattern"],
      },
      async execute() {
        executed += 1;
        return { ok: true, content: "未找到匹配内容。" };
      },
    };
    const repeatArgs = { pattern: "goal", path: "src/core", include: "sessions.ts" };
    const agent = new Agent(
      callProvider([
        { name: "grep", args: repeatArgs },
        { name: "grep", args: repeatArgs },
        { name: "grep", args: repeatArgs },
      ]),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeGrep] },
    );

    await agent.run("找 goal 相关代码");
    expect(executed).toBe(3);
    expect(agent.getAbortReason()).toBeUndefined();
    const toolResults = agent.messages.filter((message) => message.role === "tool");
    expect(toolResults.every((message) => !message.content.includes("本次调用已跳过"))).toBe(true);
  });

  it("read_file 顺序往后翻很多页（30 次、每次新内容）不中止 —— 只有不推进才算循环", async () => {
    // 2026-12-20 事故：code-explorer 子代理顺序翻 1650 行的 monitor.ts（每页 limit≈130），
    // 总共读到第 24 次被旧的「总次数 24」上限误杀，整个调研结论丢失。
    let executed = 0;
    const fakeRead: ToolDefinition = {
      name: "read_file",
      description: "测试用",
      parameters: {
        type: "object",
        properties: {
          path: { type: "string" },
          offset: { type: "integer" },
          limit: { type: "integer" },
        },
        required: ["path"],
      },
      async execute(args) {
        executed += 1;
        return { ok: true, content: `page offset=${String(args.offset ?? 1)}` };
      },
    };
    const steps = Array.from({ length: 30 }, (_, index) => ({
      name: "read_file",
      args: { path: "big.ts", offset: 1 + index * 100, limit: 100 },
    }));
    const agent = new Agent(
      callProvider(steps),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeRead] },
    );

    await agent.run("读大文件");
    expect(executed).toBe(30);
    expect(agent.getAbortReason()).toBeUndefined();
  });

  it("read_file 反复读同一段（offset 不推进，换 limit 绕开重复检测）超过 24 次会中止", async () => {
    let executed = 0;
    const fakeRead: ToolDefinition = {
      name: "read_file",
      description: "测试用",
      parameters: {
        type: "object",
        properties: {
          path: { type: "string" },
          offset: { type: "integer" },
          limit: { type: "integer" },
        },
        required: ["path"],
      },
      async execute() {
        executed += 1;
        return { ok: true, content: "同一段内容" };
      },
    };
    // 每次都回到 offset=100，只改 limit（签名不同 → 不走重复调用检测）
    const steps = Array.from({ length: 30 }, (_, index) => ({
      name: "read_file",
      args: { path: "big.ts", offset: 100, limit: 50 + index },
    }));
    const agent = new Agent(
      callProvider(steps),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeRead] },
    );

    await agent.run("反复读同一段");
    // 第 1 次算推进（maxOffset 初始化），之后 24 次原地打转 → 第 26 次预检查中止
    expect(executed).toBe(25);
    expect(agent.getAbortReason()).toContain("翻页过多");
  });

  it("整读后再用滑动窗口重读已读区间：跳过重复读取，累计 5 次后中止", async () => {
    // 2026-12-20 第二次事故：模型先整读 monitor.ts（1650 行），随后用 100–200 行的
    // 滑动窗口把同一批行重读了 24 次（offset 每次都在增大，stalled 规则抓不到）。
    let executed = 0;
    const fakeRead: ToolDefinition = {
      name: "read_file",
      description: "测试用",
      parameters: {
        type: "object",
        properties: {
          path: { type: "string" },
          offset: { type: "integer" },
          limit: { type: "integer" },
        },
        required: ["path"],
      },
      async execute(args) {
        executed += 1;
        const offset = Number(args.offset ?? 1);
        const limit = Number(args.limit ?? 100);
        const lines = Math.min(limit, Math.max(0, 100 - offset + 1));
        return { ok: true, content: "code", summary: `读取 ${lines} 行` };
      },
    };
    const agent = new Agent(
      callProvider([
        { name: "read_file", args: { path: "big.ts" } },
        { name: "read_file", args: { path: "big.ts", offset: 10, limit: 20 } },
        { name: "read_file", args: { path: "big.ts", offset: 15, limit: 20 } },
        { name: "read_file", args: { path: "big.ts", offset: 20, limit: 20 } },
        { name: "read_file", args: { path: "big.ts", offset: 25, limit: 20 } },
        { name: "read_file", args: { path: "big.ts", offset: 30, limit: 20 } },
      ]),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeRead] },
    );

    await agent.run("重读同一批行");
    // 只有第一次整读真的执行；后面几次都在预检查被跳过（第 5 次重复直接中止）
    expect(executed).toBe(1);
    expect(agent.getAbortReason()).toContain("重复读取已读内容");
    const toolResults = agent.messages.filter((message) => message.role === "tool");
    expect(toolResults.some((message) => message.content.includes("此前已经读过"))).toBe(true);
  });

  it("带 roundLimitWrapUp 的 Agent 被重复读取闸门中止时，先强制总结再返回结论", async () => {
    // 2026-12-20 事故：code-explorer 子代理被重复读取闸门中止 → 零结论、前面调研全白费。
    // 子代理带 wrapUp：中止前先发一次无工具请求强制给出阶段性结论。
    let executed = 0;
    const fakeRead: ToolDefinition = {
      name: "read_file",
      description: "测试用",
      parameters: {
        type: "object",
        properties: {
          path: { type: "string" },
          offset: { type: "integer" },
          limit: { type: "integer" },
        },
        required: ["path"],
      },
      async execute() {
        executed += 1;
        return { ok: true, content: "code", summary: "读取 50 行" };
      },
    };
    let summaryRequests = 0;
    const steps = [
      { name: "read_file", args: { path: "big.ts" } },
      { name: "read_file", args: { path: "big.ts", offset: 10, limit: 20 } },
      { name: "read_file", args: { path: "big.ts", offset: 15, limit: 20 } },
      { name: "read_file", args: { path: "big.ts", offset: 20, limit: 20 } },
      { name: "read_file", args: { path: "big.ts", offset: 25, limit: 20 } },
      { name: "read_file", args: { path: "big.ts", offset: 30, limit: 20 } },
    ];
    let index = 0;
    const provider: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(options: ChatOptions): AsyncGenerator<StreamChunk> {
        if (!options.tools || options.tools.length === 0) {
          summaryRequests += 1;
          yield { type: "text", text: "阶段性结论：已确认的发现" };
          yield { type: "done", finishReason: "stop" };
          return;
        }
        const step = steps[index];
        index += 1;
        if (!step) {
          yield { type: "text", text: "完成" };
          yield { type: "done", finishReason: "stop" };
          return;
        }
        yield {
          type: "tool_call",
          toolCall: { id: `c${index}`, name: step.name, arguments: JSON.stringify(step.args) },
        };
        yield { type: "done", finishReason: "tool_calls" };
      },
    };
    const texts: string[] = [];
    const agent = new Agent(
      provider,
      configOf(),
      tmpCwd(),
      { ...events(), onText: (delta) => texts.push(delta) },
      model,
      {
        tools: [fakeRead],
        roundLimitWrapUp: {
          noticeAtRemaining: 1,
          summaryInstruction: "请输出阶段性结论",
        },
      },
    );

    await agent.run("调研");
    expect(executed).toBe(1);
    expect(agent.getAbortReason()).toContain("重复读取已读内容");
    expect(summaryRequests).toBe(1);
    expect(texts.join("")).toContain("阶段性结论");
  });

  it("旧的读取结果被上下文压缩省略后，重读被省略的区间不会被当成重复读取跳过", async () => {
    // 2026-12-20 截图事故：模型读了 signal.ts 的三段（1-359 行），几轮之后这几条
    // tool 结果超出保护窗口被 squeeze（中间替换成「此处省略…」），模型重读被省略的
    // 区间时，旧逻辑只看 readRanges 合并区间就判「已读过」，直接跳过并累计 5 次中止整轮。
    const cwd = tmpCwd();
    let executed = 0;
    const payload = (tag: string) => `${tag}:` + "x".repeat(7500);
    const fakeRead: ToolDefinition = {
      name: "read_file",
      description: "测试用",
      parallelSafe: false,
      parameters: {
        type: "object",
        properties: {
          path: { type: "string" },
          offset: { type: "integer" },
          limit: { type: "integer" },
        },
        required: ["path"],
      },
      async execute(args) {
        executed += 1;
        const offset = Number(args.offset ?? 1);
        const limit = Number(args.limit ?? 100);
        return {
          ok: true,
          content: payload(`${String(args.path)}:${offset}`),
          summary: `读取 ${limit} 行`,
        };
      },
    };
    const modelOf = (contextWindow: number): ModelEntry => ({
      id: "fake/fake",
      provider: "fake",
      model: "fake",
      contextWindow,
    });
    // 按系统提示词 / 工具 schema 的实际固定开销反推窗口：让会话预算约 8.5k token —
    // 第 5 轮起总 token 略超预算（触发压缩两条旧读取），压缩后落回预算内（不丢整条消息）。
    const probe = new Agent(
      callProvider([]),
      { ...DEFAULT_CONFIG, provider: "fake", model: "fake", models: [] },
      cwd,
      events(),
      modelOf(50_000),
      { tools: [fakeRead] },
    );
    const probeReport = probe.getContextReport();
    const fixedWithoutOutput =
      probeReport.window -
      probeReport.conversationBudget -
      Math.floor(probeReport.window / 5);
    const targetBudget = 8_500;
    const smallModel = modelOf(Math.ceil((targetBudget + fixedWithoutOutput) / 0.8));
    const steps = [
      { name: "read_file", args: { path: "signal.ts", offset: 1, limit: 120 } },
      { name: "read_file", args: { path: "signal.ts", offset: 180, limit: 180 } },
      { name: "read_file", args: { path: "signal.ts", offset: 120, limit: 60 } },
      { name: "read_file", args: { path: "other.ts", offset: 1, limit: 10 } },
      { name: "read_file", args: { path: "other.ts", offset: 11, limit: 10 } },
      // 早先三段读取已超出保护窗口、中间内容被省略 —— 模型重读被省略的区间
      { name: "read_file", args: { path: "signal.ts", offset: 26, limit: 50 } },
      { name: "read_file", args: { path: "signal.ts", offset: 199, limit: 70 } },
      { name: "read_file", args: { path: "signal.ts", offset: 146, limit: 35 } },
    ];
    const baseProvider = callProvider(steps);
    let sawSqueezed = false;
    const provider: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(options: ChatOptions): AsyncGenerator<StreamChunk> {
        if (
          options.messages.some(
            (message) => message.role === "tool" && message.content.includes("此处省略"),
          )
        ) {
          sawSqueezed = true;
        }
        yield* baseProvider.chat(options);
      },
    };
    const agent = new Agent(
      provider,
      { ...DEFAULT_CONFIG, provider: "fake", model: "fake", models: [smallModel] },
      cwd,
      events(),
      smallModel,
      { tools: [fakeRead] },
    );

    await agent.run("继续实现改进 2");
    // 前提成立：请求里确实发生过上下文压缩（旧读取结果被省略了中间内容）
    expect(sawSqueezed).toBe(true);
    expect(agent.getAbortReason()).toBeUndefined();
    // 重读的区间都真正执行了（内容被省略后重读是合法找回）
    expect(executed).toBe(steps.length);
    const skipped = agent.messages.filter(
      (message) => message.role === "tool" && message.content.includes("重复读取已读内容"),
    );
    expect(skipped).toHaveLength(0);
  });

  it("读完后有写操作（内容可能改变），已读区间清空、允许重新读取", async () => {
    let executed = 0;
    const fakeRead: ToolDefinition = {
      name: "read_file",
      description: "测试用",
      parameters: {
        type: "object",
        properties: {
          path: { type: "string" },
          offset: { type: "integer" },
          limit: { type: "integer" },
        },
        required: ["path"],
      },
      async execute() {
        executed += 1;
        return { ok: true, content: "code", summary: "读取 50 行" };
      },
    };
    const editFile: ToolDefinition = {
      name: "edit_file",
      description: "测试用",
      parameters: { type: "object", properties: {} },
      async execute() {
        return { ok: true, content: "已修改" };
      },
    };
    const agent = new Agent(
      callProvider([
        { name: "read_file", args: { path: "big.ts" } },
        { name: "read_file", args: { path: "big.ts", offset: 10, limit: 20 } },
        { name: "edit_file", args: {} },
        { name: "read_file", args: { path: "big.ts", offset: 10, limit: 20 } },
      ]),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeRead, editFile] },
    );

    await agent.run("改完再读");
    // 第 1 次整读 + 第 2 次被跳过 + 改写后第 3 次重新执行
    expect(executed).toBe(2);
    expect(agent.getAbortReason()).toBeUndefined();
  });

  it("中间跑过写操作（状态可能改变）后，旧的「没有更多」判断会清空", async () => {
    let executed = 0;
    const fakeGrep: ToolDefinition = {
      name: "grep",
      description: "测试用",
      parameters: {
        type: "object",
        properties: { pattern: { type: "string" }, offset: { type: "integer" } },
        required: ["pattern"],
      },
      async execute() {
        executed += 1;
        return { ok: true, content: "未找到匹配内容。" };
      },
    };
    const editFile: ToolDefinition = {
      name: "edit_file",
      description: "测试用",
      parameters: { type: "object", properties: {} },
      async execute() {
        return { ok: true, content: "已修改" };
      },
    };
    const agent = new Agent(
      callProvider([
        { name: "grep", args: { pattern: "x", offset: 0 } },
        { name: "edit_file", args: {} },
        { name: "grep", args: { pattern: "x", offset: 1 } },
      ]),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeGrep, editFile] },
    );

    await agent.run("改完再搜");
    expect(executed).toBe(2);
    expect(agent.getAbortReason()).toBeUndefined();
  });
});
