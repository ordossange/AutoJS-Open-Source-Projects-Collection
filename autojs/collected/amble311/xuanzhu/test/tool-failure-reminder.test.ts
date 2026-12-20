import { describe, expect, it } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { Agent, type AgentEvents } from "../src/core/agent";
import { DEFAULT_CONFIG, type ModelEntry, type XuanZhuConfig } from "../src/config/store";
import type { ChatMessage, ChatOptions, LLMProvider, StreamChunk } from "../src/llm/types";

/**
 * 2026-12-20 回归：脚本/命令失败时必须给模型「先修复再继续」的硬提醒。
 *
 * 修复前：bash 退出码非 0（KeyError 等）时，工具结果只有「[退出码] 1」，
 * Agent 不追加任何提醒，模型（尤其本地小模型）容易直接忽略失败继续跑下一条命令。
 */
const entry: ModelEntry = {
  id: "fake/fake",
  provider: "fake",
  model: "fake",
  contextWindow: 128_000,
};

const config: XuanZhuConfig = {
  ...DEFAULT_CONFIG,
  provider: "fake",
  model: "fake",
  models: [entry],
  autoCompact: false,
};

const events = (): AgentEvents => ({
  onText: () => undefined,
  onToolStart: () => undefined,
  onToolEnd: () => undefined,
  onStatus: () => undefined,
  confirm: async () => true,
});

/** 第一次返回失败的 bash 调用，第二次返回文本；收集各次请求 */
const failingToolProvider = (seen: ChatOptions[]): LLMProvider => ({
  id: "fake",
  model: "fake",
  async *chat(options: ChatOptions): AsyncGenerator<StreamChunk> {
    seen.push(options);
    if (seen.length === 1) {
      yield {
        type: "tool_call",
        toolCall: {
          id: "call-1",
          name: "bash",
          arguments: JSON.stringify({ command: "exit 1" }),
        },
      };
      yield { type: "done", finishReason: "tool_calls" };
      return;
    }
    yield { type: "text", text: "好的" };
    yield { type: "done", finishReason: "stop" };
  },
});

describe("工具失败硬提醒", () => {
  it("bash 退出码非 0 时，工具结果末尾追加「先修复错误」系统提醒", async () => {
    const cwd = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-fail-"));
    const seen: ChatOptions[] = [];
    const agent = new Agent(failingToolProvider(seen), config, cwd, events(), entry);

    await agent.run("跑一下脚本");

    expect(seen.length).toBeGreaterThanOrEqual(2);
    const toolMessages = seen[1].messages.filter(
      (message: ChatMessage) => message.role === "tool",
    );
    expect(toolMessages).toHaveLength(1);
    const content = toolMessages[0].content;
    expect(content).toContain("[退出码] 1");
    expect(content).toContain("[系统提醒]");
    expect(content).toContain("失败");
    expect(content).toContain("先停下来定位并修复错误");
    expect(content).toContain("不要忽略失败继续往下做");
  });

  it("系统提示词包含「失败先修」规则", async () => {
    const cwd = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-fail-prompt-"));
    const seen: ChatOptions[] = [];
    const agent = new Agent(failingToolProvider(seen), config, cwd, events(), entry);

    await agent.run("跑一下脚本");

    const systemText = seen[0].messages
      .filter((message: ChatMessage) => message.role === "system")
      .map((message: ChatMessage) => message.content)
      .join("\n");
    expect(systemText).toContain("失败先修");
  });
});
