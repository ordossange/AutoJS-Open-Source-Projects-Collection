import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, describe, expect, it, vi } from "vitest";
import type { WeixinMessage } from "../src/gateway/weixin/client";

/**
 * 客户消息在**频道层**的分流：`a` / `btc` 不再被直接丢弃，
 * 而是交给 `onMessage` 生成积分应答并投递；且不进入 typing / ack 流程。
 */

const hoisted = vi.hoisted(() => ({
  queue: [] as Array<{
    fromUserId: string;
    text: string;
    msgId?: string;
    msgType?: number;
    contextToken?: string;
  }>,
}));

vi.mock("../src/gateway/weixin/client", () => ({
  getUpdates: vi.fn(async () => {
    const msgs = hoisted.queue.splice(0, hoisted.queue.length);
    // 空轮询也睡一下：否则频道循环会变成忙等
    await new Promise((resolve) => setTimeout(resolve, 10));
    return { ret: 0, syncBuf: "buf", msgs };
  }),
  sendText: vi.fn(async () => ({ ret: 0 })),
  sendTyping: vi.fn(async () => ({ ok: true })),
}));

const { sendTyping } = await import("../src/gateway/weixin/client");
const { startWeixinChannel } = await import("../src/gateway/weixin/channel");

const sleep = (ms: number): Promise<void> => new Promise((resolve) => setTimeout(resolve, ms));

async function waitFor(check: () => boolean, timeoutMs = 2_000): Promise<void> {
  const until = Date.now() + timeoutMs;
  while (Date.now() < until) {
    if (check()) return;
    await sleep(20);
  }
}

describe("微信频道：客户消息分流", () => {
  let home: string;

  afterEach(() => {
    if (home) fs.rmSync(home, { recursive: true, force: true });
    hoisted.queue.splice(0, hoisted.queue.length);
    vi.mocked(sendTyping).mockClear();
  });

  it("knows：账号绑定的 userId 即使还没收到过入站消息也算认识", () => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-wx-cust-"));
    const channel = startWeixinChannel({
      home,
      account: {
        accountId: "bot@im.bot",
        token: "t",
        baseUrl: "http://x",
        userId: "wxid_bound",
        savedAt: "",
      },
      log: () => undefined,
      roleOf: () => "a",
      onMessage: async () => "",
      deliver: async () => true,
      onInbound: () => undefined,
    });
    try {
      expect(channel.knows("wxid_bound")).toBe(true);
      expect(channel.knows("wxid_other")).toBe(false);
    } finally {
      channel.stop();
    }
  });

  it("客户发消息 → 交给应答器并投递，且不发 typing", async () => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-wx-cust-"));
    const delivered: Array<{ peer: string; text: string }> = [];
    const calls: Array<{ text: string; role?: string }> = [];

    const channel = startWeixinChannel({
      home,
      account: { accountId: "bot@im.bot", token: "t", baseUrl: "http://x", savedAt: "" },
      log: () => undefined,
      roleOf: () => "a",
      onMessage: async (text, _peer, role) => {
        calls.push({ text, role });
        return `您的当前积分余额为 5 分。`;
      },
      deliver: async (peer, text) => {
        delivered.push({ peer, text });
        return true;
      },
      onInbound: () => undefined,
    });

    try {
      hoisted.queue.push({
        fromUserId: "wxid_customer",
        text: "/jf",
        msgId: "m1",
        contextToken: "ctx-1",
      } satisfies WeixinMessage);

      await waitFor(() => delivered.length > 0);
      expect(calls).toEqual([{ text: "/jf", role: "a" }]);
      expect(delivered[0]).toEqual({
        peer: "wxid_customer",
        text: "您的当前积分余额为 5 分。",
      });
      // 客户分支不走打字状态（他们不是对话用户）
      expect(sendTyping).not.toHaveBeenCalled();
    } finally {
      channel.stop();
    }
  });

  it("应答器返回空串（限流）时不投递、但也不报错", async () => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-wx-cust-"));
    const delivered: Array<{ peer: string; text: string }> = [];

    const channel = startWeixinChannel({
      home,
      account: { accountId: "bot@im.bot", token: "t", baseUrl: "http://x", savedAt: "" },
      log: () => undefined,
      roleOf: () => "btc",
      onMessage: async () => "",
      deliver: async (peer, text) => {
        delivered.push({ peer, text });
        return true;
      },
      onInbound: () => undefined,
    });

    try {
      hoisted.queue.push({ fromUserId: "wxid_customer", text: "在吗", msgId: "m2" });
      await sleep(150);
      expect(delivered).toEqual([]);
    } finally {
      channel.stop();
    }
  });
});
