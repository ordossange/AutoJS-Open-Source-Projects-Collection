import { describe, expect, it } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { Agent, type AgentEvents } from "../src/core/agent";
import {
  DEFAULT_CONFIG,
  type ModelEntry,
  type XuanZhuConfig,
} from "../src/config/store";
import type { ChatOptions, LLMProvider, StreamChunk } from "../src/llm/types";
import type { ToolDefinition } from "../src/tools/types";
import { todoWriteTool } from "../src/tools/todo";
import { toolCallSignature } from "../src/core/agent";

/**
 * 中断（`Ctrl+D` / `Ctrl+C`）后**本轮整体回滚**：turn 里的消息一条都不进历史。
 *
 * 回归背景：曾经中断时只丢弃「对不齐的 assistant」，保留 user 与已完成的工具记录，
 * 于是历史里留下一条没有最终答复的 user 轮次；用户中断后发新消息，模型会先把旧任务
 * 答完（表现为「发了新消息却仍在回复被中断的那条」）。
 */

const model: ModelEntry = {
  id: "fake/fake",
  provider: "fake",
  model: "fake",
  contextWindow: 100000,
};

const configOf = (): XuanZhuConfig => ({
  ...DEFAULT_CONFIG,
  provider: "fake",
  model: "fake",
  models: [model],
});

const events = (): AgentEvents => ({
  onText: () => undefined,
  onToolStart: () => undefined,
  onToolEnd: () => undefined,
  onStatus: () => undefined,
  confirm: async () => true,
});

/** 每个用例用独立临时目录，避免读到真实项目规则 / 记忆 */
const tmpCwd = (): string => fs.mkdtempSync(path.join(os.tmpdir(), "xzh-turn-"));

/** 挂住当前请求，直到被中断 —— 模拟「模型输出到一半用户按了 Ctrl+D」 */
const waitAbort = (o: ChatOptions): Promise<void> =>
  new Promise<void>((resolve) => {
    if (o.signal?.aborted) return resolve();
    o.signal?.addEventListener("abort", () => resolve(), { once: true });
  });

/** 吐一句正文就挂住（纯文本轮次） */
const plainProvider = (): LLMProvider => ({
  id: "fake",
  model: "fake",
  async *chat(o: ChatOptions): AsyncGenerator<StreamChunk> {
    yield { type: "text", text: "半截回答" };
    await waitAbort(o);
  },
});

const fakeTool: ToolDefinition = {
  name: "fake_tool",
  description: "测试用",
  parameters: { type: "object", properties: {} },
  async execute() {
    return { ok: true, content: "工具结果", summary: "ok" };
  },
};

/** 第一轮调一次工具，第二轮吐一句正文后挂住 */
const toolProvider = (): LLMProvider => {
  let call = 0;
  return {
    id: "fake",
    model: "fake",
    async *chat(o: ChatOptions): AsyncGenerator<StreamChunk> {
      call += 1;
      if (call === 1) {
        yield {
          type: "tool_call",
          toolCall: { id: "c1", name: "fake_tool", arguments: "{}" },
        };
        yield { type: "done", finishReason: "tool_calls" };
        return;
      }
      yield { type: "text", text: "半截回答" };
      await waitAbort(o);
    },
  };
};

/** 让本轮跑到「已产出内容或已执行工具」后再中断 */
const runThenAbort = async (agent: Agent, delayMs: number): Promise<void> => {
  const controller = new AbortController();
  const running = agent.run("旧问题", controller.signal);
  await new Promise((r) => setTimeout(r, delayMs));
  controller.abort();
  await running;
};

/**
 * 「重工具」在同一轮里被重新规划时不能反复执行。
 *
 * 2026-11-19 实测：A 股对话里模型陷入
 * `a_select → a_schedule → memory_write → a_select → …`，因为中间夹了别的工具，
 * 原有的「连续相同调用」检测（连续 4 次）永远不会命中，于是一直烧到 200 轮上限。
 */
describe("重工具重复调用", () => {
  const countedTools = (counter: { select: number }): ToolDefinition[] => {
    const tool = (name: string): ToolDefinition => ({
      name,
      description: "测试用",
      parameters: { type: "object", properties: {} },
      async execute() {
        if (name === "a_select") counter.select += 1;
        return { ok: true, content: `${name} 结果`, summary: "ok" };
      },
    });
    return [tool("a_select"), tool("a_schedule")];
  };

  /** 交错重复：a_select → a_schedule → a_select → a_select */
  const interleavedProvider = (): LLMProvider => {
    const plan = ["a_select", "a_schedule", "a_select", "a_select"];
    let index = 0;
    return {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        const name = plan[index];
        index += 1;
        if (!name) {
          yield { type: "text", text: "已按结果给结论" };
          yield { type: "done", finishReason: "stop" };
          return;
        }
        yield { type: "tool_call", toolCall: { id: `c${index}`, name, arguments: "{}" } };
        yield { type: "done", finishReason: "tool_calls" };
      },
    };
  };

  it("同一参数的重工具只执行一次，再次重复即中止本轮", async () => {
    const counter = { select: 0 };
    const agent = new Agent(
      interleavedProvider(),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: countedTools(counter) },
    );

    await agent.run("重新进行一次选股");

    // 只真正跑了一次 a_select；后面的重复被跳过
    expect(counter.select).toBe(1);
    expect(agent.getAbortReason()).toContain("a_select");
    const skipped = agent.messages.filter((message) =>
      message.content.includes("本次调用已跳过"),
    );
    expect(skipped.length).toBeGreaterThanOrEqual(1);
    // 提示里要说明「结果不会变」，让模型改成总结而不是继续重试
    expect(agent.messages.some((message) => message.content.includes("结果不会变化"))).toBe(true);
  });
});


/**
 * 幂等工具（todo_write）重复提交：2026-12-14 在 `xzh a` 里实测模型连续 4 次提交
 * 完全相同的任务列表，界面刷出一串重复的「任务 1/3」，只能手动中断。
 */
describe("幂等工具重复调用（todo_write）", () => {
  const todoTool = (counter: { todo: number }): ToolDefinition => ({
    name: "todo_write",
    description: "测试用",
    parameters: {
      type: "object",
      properties: { todos: { type: "array" } },
      required: ["todos"],
    },
    async execute() {
      counter.todo += 1;
      return { ok: true, content: "已更新任务列表", summary: "ok" };
    },
  });

  /** 连续提交同一份任务列表（参数原样相同） */
  const repeatProvider = (argsList: string[]): LLMProvider => {
    let index = 0;
    return {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        const args = argsList[index];
        index += 1;
        if (!args) {
          yield { type: "text", text: "结论" };
          yield { type: "done", finishReason: "stop" };
          return;
        }
        yield { type: "tool_call", toolCall: { id: `c${index}`, name: "todo_write", arguments: args } };
        yield { type: "done", finishReason: "tool_calls" };
      },
    };
  };

  it("完全相同的第二次调用被跳过，第三次即中止本轮", async () => {
    const counter = { todo: 0 };
    const args = JSON.stringify({ todos: [{ content: "对比月线周线多头逻辑", status: "in_progress" }] });
    const agent = new Agent(
      repeatProvider([args, args, args, args]),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [todoTool(counter)] },
    );

    await agent.run("分析锦江航运");

    expect(counter.todo).toBe(1);
    expect(agent.getAbortReason()).toContain("todo_write");
    expect(agent.messages.some((m) => m.content.includes("任务列表没有任何变化"))).toBe(true);
  });

  it("空白 / 键顺序不同也算同一个调用（规范化签名）", async () => {
    expect(toolCallSignature("todo_write", '{"a":1,"b":2}')).toBe(
      toolCallSignature("todo_write", '{"b": 2,  "a": 1}'),
    );

    const counter = { todo: 0 };
    const first = '{"todos":[{"content":"A","status":"in_progress"}]}';
    const variant = '{"todos": [ { "status": "in_progress",  "content": "A" } ] }';
    const agent = new Agent(
      repeatProvider([first, variant, variant]),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [todoTool(counter)] },
    );

    await agent.run("分析");
    expect(counter.todo).toBe(1);
    expect(agent.getAbortReason()).toContain("todo_write");
  });

  it("参数每次都不同也会被总量上限拦住（反复改状态不推进）", async () => {
    const counter = { todo: 0 };
    const argsList = Array.from({ length: 12 }, (_, i) =>
      JSON.stringify({ todos: [{ content: `步骤 ${i}`, status: "in_progress" }] }),
    );
    const agent = new Agent(
      repeatProvider(argsList),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [todoTool(counter)] },
    );

    await agent.run("分析");
    expect(agent.getAbortReason()).toContain("任务列表");
    // 单轮最多 8 次（超过即中止）
    expect(counter.todo).toBeLessThanOrEqual(8);
  });

  it("同参数反复失败：允许重试一次，之后跳过并中止（交替调用也能拦住）", async () => {
    // 2026-12-15 strata 项目实测：bash(stdin_secret=密码本身) 失败 → memory_write →
    // 同样的 bash 再失败 → … 交替调用让「连续重复检测」永远凑不满。
    const counter = { bash: 0, memory: 0 };
    const tools = (["bash", "memory"] as const).map((name): ToolDefinition => ({
      name,
      description: "测试用",
      parameters:
        name === "bash"
          ? {
              type: "object",
              properties: { command: { type: "string" }, stdin_secret: { type: "string" } },
            }
          : { type: "object", properties: {} },
      async execute() {
        if (name === "bash") {
          counter.bash += 1;
          return { ok: false, content: "错误：没有找到凭据 `ame212`", summary: "失败" };
        }
        counter.memory += 1;
        return { ok: true, content: "已写入当日日志", summary: "ok" };
      },
    }));
    const plan = [
      "bash",
      "memory",
      "bash",
      "memory",
      "bash",
      "memory",
      "bash",
      "memory",
      "bash",
    ];
    let index = 0;
    const provider: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        const name = plan[index];
        index += 1;
        if (!name) {
          yield { type: "text", text: "说明失败原因" };
          yield { type: "done", finishReason: "stop" };
          return;
        }
        yield {
          type: "tool_call",
          toolCall: {
            id: `c${index}`,
            name,
            arguments:
            name === "bash"
              ? JSON.stringify({ command: "sudo -S -v", stdin_secret: "ame212" })
              : "{}",
          },
        };
        yield { type: "done", finishReason: "tool_calls" };
      },
    };
    const agent = new Agent(provider, configOf(), tmpCwd(), events(), model, { tools });

    await agent.run("装一个依赖");

    // bash 只真正执行了 2 次（首跑 + 一次重试），之后同样的失败被跳过并中止本轮
    expect(counter.bash).toBe(2);
    expect(agent.getAbortReason()).toContain("反复失败");
    expect(agent.messages.some((m) => m.content.includes("原样重试不会得到不同结果"))).toBe(true);
  });

  it("todo_write 工具本身：无变化时不写回、不刷新界面", async () => {
    const writes: unknown[] = [];
    const store = {
      items: [{ content: "A", status: "in_progress" as const }],
      get() {
        return this.items;
      },
      set(items: typeof this.items) {
        writes.push(items);
        this.items = items;
      },
    };
    const first = await todoWriteTool.execute(
      { todos: [{ content: "B", status: "pending" }] },
      { todos: store } as never,
    );
    expect(first.ok).toBe(true);
    expect(writes).toHaveLength(1);

    const again = await todoWriteTool.execute(
      { todos: [{ content: "B", status: "pending" }] },
      { todos: store } as never,
    );
    expect(again.ok).toBe(true);
    expect(again.content).toContain("未做修改");
    // 第二次没有再写回
    expect(writes).toHaveLength(1);
  });
});

describe("模型回退：不可达端点", () => {
  it("custom 回退目标端口无服务监听时跳过，并说明原因", async () => {
    const failing: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        throw new Error("HTTP 500 服务暂时不可用");
      },
    };
    const config = configOf();
    config.models = [
      { ...model, id: "custom/A", provider: "custom", model: "A", baseUrl: "http://127.0.0.1:1/v1" },
      { ...model, id: "custom/B", provider: "custom", model: "B", baseUrl: "http://127.0.0.1:1/v1" },
    ];
    const notices: string[] = [];
    // events() 没有 onNotice：回退提示走 notice 通道，这里单独捕获
    const agent = new Agent(failing, config, tmpCwd(), { ...events(), onNotice: (message) => notices.push(message) }, config.models[0]);

    await expect(agent.run("继续")).rejects.toThrow("HTTP 500");

    expect(notices.some((m) => m.includes("没有服务在监听"))).toBe(true);
    expect(notices.some((m) => m.includes("本轮无法完成"))).toBe(true);
  });
});

describe("后台任务轮询（bash_job）", () => {
  const jobTool = (counter: { poll: number }): ToolDefinition => ({
    name: "bash_job",
    description: "测试用",
    parameters: {
      type: "object",
      properties: { action: { type: "string" }, job_id: { type: "string" } },
    },
    async execute() {
      counter.poll += 1;
      return { ok: true, content: `job-1 运行中（第 ${counter.poll} 次查看）`, summary: "运行中" };
    },
  });

  const pollProvider = (times: number): LLMProvider => {
    const args = JSON.stringify({ action: "output", job_id: "job-1" });
    let index = 0;
    return {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        index += 1;
        if (index > times) {
          yield { type: "text", text: "阶段性说明：下载仍在进行" };
          yield { type: "done", finishReason: "stop" };
          return;
        }
        yield { type: "tool_call", toolCall: { id: `c${index}`, name: "bash_job", arguments: args } };
        yield { type: "done", finishReason: "tool_calls" };
      },
    };
  };

  it("轮询不再是死循环：6 次相同调用正常跑完，第 4 次起给「自动合并等待」指引", async () => {
    const counter = { poll: 0 };
    const agent = new Agent(
      pollProvider(6),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [jobTool(counter)] },
    );

    await agent.run("等下载完成");

    expect(counter.poll).toBe(6);
    expect(agent.getAbortReason()).toBeUndefined();
    expect(agent.messages.some((m) => m.content.includes("自动合并等待"))).toBe(true);
    expect(agent.messages.some((m) => m.content.includes("action=wait"))).toBe(true);
  });

  it("持续轮询不再中止：任务进行中就允许继续查看（等待合并由工具层负责）", async () => {
    const counter = { poll: 0 };
    const agent = new Agent(
      pollProvider(14),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [jobTool(counter)] },
    );

    await agent.run("等下载完成");

    // 2026-12-15 产品调整：轮询本身合法（有进度就继续等），中止改由工具层的
    // 「进度停滞」检测负责；这里验证 14 次轮询全部放行
    expect(counter.poll).toBe(14);
    expect(agent.getAbortReason()).toBeUndefined();
    expect(agent.messages.some((m) => m.content.includes("自动合并等待"))).toBe(true);
  });
});

/**
 * 交替重复（A→B→C→A→B→C…）：2026-12-18 实测本地模型在 3 条只读 bash 命令之间交替
 * 循环了 108 次。单看每一次签名都和上一次不同，旧的「连续相同签名」检测永远停在 1。
 */
describe("交替重复调用（A→B→C→循环）", () => {
  const tools = (counter: { bash: number; edit: number }): ToolDefinition[] => [
    {
      name: "bash",
      description: "测试用",
      parameters: { type: "object", properties: { command: { type: "string" } } },
      async execute() {
        counter.bash += 1;
        return { ok: true, content: "命令输出", summary: "ok" };
      },
    },
    {
      name: "edit_file",
      description: "测试用",
      parameters: {
        type: "object",
        properties: { file: { type: "string" }, content: { type: "string" } },
      },
      async execute() {
        counter.edit += 1;
        return { ok: true, content: "已写入", summary: "ok" };
      },
    },
  ];

  const planProvider = (
    plan: Array<{ name: string; args: Record<string, unknown> }>,
  ): LLMProvider => {
    let index = 0;
    return {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        const step = plan[index];
        index += 1;
        if (!step) {
          yield { type: "text", text: "结论" };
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

  it("3 条命令交替循环：先请求自我修正，仍重复则中止，不会跑满 60 次", async () => {
    const counter = { bash: 0, edit: 0 };
    const plan = Array.from({ length: 60 }, (_, i) => ({
      name: "bash",
      args: { command: `echo step-${i % 3}` },
    }));
    const notices: string[] = [];
    const agent = new Agent(
      planProvider(plan),
      configOf(),
      tmpCwd(),
      { ...events(), onNotice: (m) => notices.push(m) },
      model,
      { tools: tools(counter) },
    );

    await agent.run("检查测试");

    expect(agent.getAbortReason()).toContain("交替重复");
    expect(counter.bash).toBeLessThanOrEqual(16);
    expect(counter.bash).toBeGreaterThanOrEqual(3);
    expect(notices.some((m) => m.includes("交替循环"))).toBe(true);
    expect(agent.messages.some((m) => m.content.includes("交替循环"))).toBe(true);
    expect(agent.messages.some((m) => m.content.includes("本次调用已跳过"))).toBe(true);
  });

  it("重复跑同一条命令但中间夹着新的写操作：不算循环，正常放行", async () => {
    const counter = { bash: 0, edit: 0 };
    const plan = [
      { name: "bash", args: { command: "npm test" } },
      { name: "edit_file", args: { file: "a.ts", content: "v1" } },
      { name: "bash", args: { command: "npm test" } },
      { name: "edit_file", args: { file: "a.ts", content: "v2" } },
      { name: "bash", args: { command: "npm test" } },
    ];
    const agent = new Agent(
      planProvider(plan),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: tools(counter) },
    );

    await agent.run("改到测试通过");

    expect(counter.bash).toBe(3);
    expect(counter.edit).toBe(2);
    expect(agent.getAbortReason()).toBeUndefined();
    expect(agent.messages.some((m) => m.content.includes("交替循环"))).toBe(false);
  });
});

describe("中断后本轮整体回滚", () => {
  it("纯文本：历史不留下任何东西", async () => {
    const agent = new Agent(plainProvider(), configOf(), tmpCwd(), events(), model);
    await runThenAbort(agent, 30);
    // 本轮什么都没执行 → 没有可交代的，不留说明
    expect(agent.messages).toHaveLength(0);
  });

  it("已执行过工具：旧 user 与工具记录一并回滚，只留一条中止说明", async () => {
    const agent = new Agent(
      toolProvider(),
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [fakeTool] },
    );
    await runThenAbort(agent, 60);

    // 关键：不能留下「user 提问 + tool 结果」却没有最终答复的悬空轮次
    expect(agent.messages).toHaveLength(1);
    const note = agent.messages[0];
    expect(note.role).toBe("system");
    expect(note.content).toContain("[上一轮已中止]");
    expect(note.content).toContain("被用户中断");
    // 交代清楚执行过什么，避免模型重复执行有副作用的操作
    expect(note.content).toContain("fake_tool({})");
    expect(agent.messages.some((m) => m.content === "旧问题")).toBe(false);
    // 这份记录是「已执行」而不是待办：不许模型顺着它继续做被中止的任务
    // （2026-10-14 回归：用户只发了句「在吗」，模型却接着把旧任务做完）
    expect(note.content).toContain("不是待办清单");
    expect(note.content).toContain("最新的那条消息");
  });
});
