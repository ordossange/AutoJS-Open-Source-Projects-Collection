import { describe, expect, it } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import * as http from "http";
import { Agent, detectRepetitionLoop, RepetitionLoopError, type AgentEvents } from "../src/core/agent";
import { DEFAULT_CONFIG, type ModelEntry } from "../src/config/store";
import { withRetry, type StreamEmitter } from "../src/llm/stream-retry";
import { OpenAICompatProvider } from "../src/llm/openai-compat";
import type { ChatOptions, LLMProvider, StreamChunk } from "../src/llm/types";

/**
 * 输出失控 / 循环防护（2026-12-16 事故）：
 * 本地 35B 单槽端点在长思考/重复段上持续吐 token，xzh 只守 1M 字符与 120s「无 yield」超时；
 * 超时又整段重试 3 次 → 推理服务被堆满、GPU 一直跑、所有新请求拿不到数据，只能重启。
 */

const model: ModelEntry = { id: "fake/fake", provider: "fake", model: "fake", contextWindow: 100000 };
const configOf = () => ({ ...DEFAULT_CONFIG, provider: "fake", model: "fake", models: [model] });
const events = (notices: string[]): AgentEvents => ({
  onText: () => undefined,
  onToolStart: () => undefined,
  onToolEnd: () => undefined,
  onStatus: () => undefined,
  onNotice: (message) => notices.push(message),
  confirm: async () => true,
});

describe("detectRepetitionLoop", () => {
  it("同一段内容连续重复 ≥3 次即命中；正常文本不误伤", () => {
    const block = "好的，我继续分析这个问题的下一步结论："; // 20 字
    expect(detectRepetitionLoop("前言" + block.repeat(4))).toMatchObject({ period: block.length, repeats: 3 });
    expect(detectRepetitionLoop(block.repeat(2) + "完")).toBeNull();
    expect(detectRepetitionLoop("不同内容".repeat(50))).toMatchObject({ period: 4 });
    expect(detectRepetitionLoop("这是一段正常输出，没有重复的段落，每个句子都不一样。".repeat(2))).toBeNull();
    expect(detectRepetitionLoop("      ".repeat(100))).toBeNull(); // 纯空白不算重复
  });
});

describe("流式重复检测：中止本轮且不回退模型", () => {
  it("正文陷入重复：抛出 RepetitionLoopError → agent 中止并提示（不写错误报告）", async () => {
    const home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-loop-"));
    const prevHome = process.env.XZH_HOME;
    process.env.XZH_HOME = home;
    try {
      const block = "我继续检查一下数据有没有问题，请稍等片刻。"; // 21 字
      let calls = 0;
      const provider: LLMProvider = {
        id: "fake",
        model: "fake",
        async *chat(_options: ChatOptions): AsyncGenerator<StreamChunk> {
          calls += 1;
          for (let i = 0; i < 400; i++) {
            yield { type: "text", text: block };
          }
          yield { type: "done", finishReason: "stop" };
        },
      };
      const notices: string[] = [];
      const agent = new Agent(
        provider,
        configOf(),
        fs.mkdtempSync(path.join(os.tmpdir(), "xzh-loop-cwd-")),
        events(notices),
        model,
      );
      await agent.run("分析一下");

      expect(calls).toBe(1); // 没有换模型重试
      expect(agent.getAbortReason()).toContain("陷入重复");
      expect(notices.some((n) => n.includes("已停止向推理服务继续生成"))).toBe(true);
      // 落盘为「上一轮已中止」，而不是错误报告
      const errorsDir = path.join(home, "state", "errors");
      expect(fs.existsSync(errorsDir) ? fs.readdirSync(errorsDir) : []).toHaveLength(0);
    } finally {
      if (prevHome === undefined) delete process.env.XZH_HOME;
      else process.env.XZH_HOME = prevHome;
      fs.rmSync(home, { recursive: true, force: true });
    }
  });

  it("思考内容陷入重复同样中止（reasoning 也计入探测）", async () => {
    const block = "嗯，我需要再确认一下刚才那一点，似乎还有遗漏……"; // 22 字
    const provider: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        for (let i = 0; i < 300; i++) {
          yield { type: "reasoning", text: block };
        }
        yield { type: "text", text: "想明白了" };
        yield { type: "done", finishReason: "stop" };
      },
    };
    const notices: string[] = [];
    const agent = new Agent(
      provider,
      configOf(),
      fs.mkdtempSync(path.join(os.tmpdir(), "xzh-loop-cwd-")),
      events(notices),
      model,
    );
    await agent.run("分析一下");
    expect(agent.getAbortReason()).toContain("陷入重复");
    expect(new RepetitionLoopError(10, 3).name).toBe("RepetitionLoopError");
  });
});

describe("空闲超时重试上限", () => {
  const runOnce = async (error: Error): Promise<number> => {
    let attempts = 0;
    const run = (emit: StreamEmitter): AsyncIterable<StreamChunk> => {
      void emit;
      return {
        [Symbol.asyncIterator]() {
          return {
            async next() {
              attempts += 1;
              throw error;
            },
          };
        },
      };
    };
    try {
      for await (const _chunk of withRetry({} as ChatOptions, run, {
        maxAttempts: 3,
        backoffMs: () => 0,
      })) {
        // 不应产出
      }
    } catch {
      // 预期抛错
    }
    return attempts;
  };

  it("空闲超时只重试 1 次（共 2 次尝试），避免向单槽服务堆请求", async () => {
    const attempts = await runOnce(new Error("LLM request timeout：120s 内没有收到任何数据（连接可能卡死）"));
    expect(attempts).toBe(2);
  });

  it("普通网络错误仍按原策略尝试 3 次", async () => {
    const err = Object.assign(new Error("socket hang up"), { code: "ECONNRESET" });
    const attempts = await runOnce(err);
    expect(attempts).toBe(3);
  });
});

describe("OpenAI 兼容端点：reasoning 字段与流心跳", () => {
  it("识别 delta.reasoning（非 reasoning_content）", async () => {
    const server = http.createServer((req, res) => {
      res.writeHead(200, { "Content-Type": "text/event-stream" });
      const send = (obj: unknown) => res.write(`data: ${JSON.stringify(obj)}\n\n`);
      send({ id: "x", object: "chat.completion.chunk", created: 1, model: "m", choices: [{ index: 0, delta: { reasoning: "先想想" } }] });
      send({ id: "x", object: "chat.completion.chunk", created: 1, model: "m", choices: [{ index: 0, delta: { content: "答案" }, finish_reason: "stop" }] });
      res.write("data: [DONE]\n\n");
      res.end();
    });
    await new Promise<void>((resolve) => server.listen(0, "127.0.0.1", resolve));
    const addr = server.address();
    if (!addr || typeof addr === "string") throw new Error("no port");
    try {
      const provider = new OpenAICompatProvider({
        id: "custom/t",
        apiKey: "x",
        baseUrl: `http://127.0.0.1:${addr.port}/v1`,
        model: "m",
      });
      const chunks: StreamChunk[] = [];
      for await (const chunk of provider.chat({
        messages: [{ role: "user", content: "hi" }],
        tools: [],
        temperature: 0.2,
      } as ChatOptions)) {
        chunks.push(chunk);
      }
      expect(chunks.some((c) => c.type === "reasoning" && c.text.includes("先想想"))).toBe(true);
      expect(chunks.some((c) => c.type === "text" && c.text.includes("答案"))).toBe(true);
    } finally {
      server.close();
    }
  });
});
