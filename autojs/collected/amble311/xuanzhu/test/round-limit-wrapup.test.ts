import { describe, expect, it } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { Agent, type AgentEvents } from "../src/core/agent";
import { DEFAULT_CONFIG, type ModelEntry } from "../src/config/store";
import type { ChatOptions, LLMProvider, StreamChunk } from "../src/llm/types";
import type { ToolDefinition } from "../src/tools/types";

/**
 * 子代理轮次上限收尾（2026-12-16 erp 实测）：
 * 两个 code-explorer 调研大项目，60 轮全部用在 read_file/grep，结束时一句话都没输出，
 * 主代理只收到「子代理未返回任何结论（达到工具调用上限）」——前面所有调研白做。
 * 现在：剩 8 轮起在工具结果里倒计时提醒；到顶追加一次**无工具**总结请求，
 * 强制输出阶段性结论。
 */

const model: ModelEntry = { id: "fake/fake", provider: "fake", model: "fake", contextWindow: 100_000 };
const configOf = () => ({ ...DEFAULT_CONFIG, provider: "fake", model: "fake", models: [model] });
const tmpCwd = (): string => fs.mkdtempSync(path.join(os.tmpdir(), "xzh-wrapup-"));

const events = (out: string[] = []): AgentEvents => ({
  onText: (delta) => out.push(delta),
  onToolStart: () => undefined,
  onToolEnd: () => undefined,
  onStatus: () => undefined,
  onNotice: () => undefined,
  confirm: async () => true,
});

describe("轮次上限收尾（roundLimitWrapUp）", () => {
  it("接近上限时工具结果带倒计时；到顶发无工具总结请求并写入最终报告", async () => {
    let toolRounds = 0;
    const requests: Array<{ toolCount: number; messageCount: number }> = [];
    const provider: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(options: ChatOptions): AsyncGenerator<StreamChunk> {
        requests.push({
          toolCount: options.tools?.length ?? 0,
          messageCount: options.messages.length,
        });
        if ((options.tools?.length ?? 0) === 0) {
          // 收尾请求：无工具
          yield { type: "text", text: "## 结论\n\n已确认 A 模块结构。\n\n## 证据\n\n- src/a.ts:1\n\n## 未确认\n\n- 无" };
          yield { type: "done", finishReason: "stop" };
          return;
        }
        toolRounds += 1;
        yield {
          type: "tool_call",
          toolCall: { id: `c${toolRounds}`, name: "lookup", arguments: '{"key":"a"}' },
        };
        yield { type: "done", finishReason: "tool_calls" };
      },
    };
    const lookup: ToolDefinition = {
      name: "lookup",
      description: "测试用",
      parameters: { type: "object", properties: { key: { type: "string" } }, required: ["key"] },
      async execute() {
        return { ok: true, content: "查到的信息" };
      },
    };
    const out: string[] = [];
    const agent = new Agent(
      provider,
      configOf(),
      tmpCwd(),
      events(out),
      model,
      {
        tools: [lookup],
        maxToolRounds: 3,
        roundLimitWrapUp: {
          noticeAtRemaining: 1,
          notice: "停止调研，下一轮直接给结论。",
          summaryInstruction: "轮次用尽，请基于已收集信息输出阶段性结论。",
        },
      },
    );

    await agent.run("调研整个项目");

    // 3 轮工具 + 1 次无工具总结
    expect(toolRounds).toBe(3);
    expect(requests.filter((item) => item.toolCount === 0)).toHaveLength(1);
    expect(requests[requests.length - 1].toolCount).toBe(0);

    // 倒数第 1 轮（第 2 轮）的工具结果带提醒
    const toolMessages = agent.messages.filter((message) => message.role === "tool");
    expect(toolMessages.some((message) => message.content.includes("剩余 1 轮"))).toBe(true);
    expect(toolMessages.some((message) => message.content.includes("停止调研"))).toBe(true);

    // 总结正文通过 onText 输出并进入最终历史（子代理报告来源）
    expect(out.join("")).toContain("## 结论");
    const finalAssistant = [...agent.messages].reverse().find((message) => message.role === "assistant");
    expect(finalAssistant?.content).toContain("已确认 A 模块结构");
    // 中止原因仍是「达到工具调用上限」，但此时已有报告可返回
    expect(agent.getAbortReason()).toBe("达到工具调用上限");
  });

  it("没有配置 roundLimitWrapUp 时保持旧行为（不发总结请求）", async () => {
    let toolRounds = 0;
    let summaryRequests = 0;
    const provider: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(options: ChatOptions): AsyncGenerator<StreamChunk> {
        if ((options.tools?.length ?? 0) === 0) summaryRequests += 1;
        toolRounds += 1;
        yield {
          type: "tool_call",
          toolCall: { id: `c${toolRounds}`, name: "lookup", arguments: "{}" },
        };
        yield { type: "done", finishReason: "tool_calls" };
      },
    };
    const lookup: ToolDefinition = {
      name: "lookup",
      description: "测试用",
      parameters: { type: "object", properties: {} },
      async execute() {
        return { ok: true, content: "ok" };
      },
    };
    const agent = new Agent(
      provider,
      configOf(),
      tmpCwd(),
      events(),
      model,
      { tools: [lookup], maxToolRounds: 2 },
    );

    await agent.run("测试");
    expect(summaryRequests).toBe(0);
    expect(toolRounds).toBe(2);
    expect(agent.getAbortReason()).toBe("达到工具调用上限");
  });
});
