import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterAll, describe, expect, it } from "vitest";
import { WEIXIN_CAPABILITIES, type ChannelCapabilities } from "../src/gateway/channels";
import { readOutbox, readOutboxState, startOutbox } from "../src/gateway/outbox";
import { createGatewayMediaSender } from "../src/gateway/media";

const root = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-outbox-"));

afterAll(() => fs.rmSync(root, { recursive: true, force: true }));

const sleep = (ms: number): Promise<void> => new Promise((resolve) => setTimeout(resolve, ms));

/**
 * 轮询等到条件成立。
 *
 * 这些用例跑真实定时器；全量测试并发执行时，固定 `sleep(150)` 偶尔不够
 * （补发 3 条要 3 个 tick + 3 次落盘），会随机红一次。等到「该发生的发生了」再断言。
 */
async function waitFor(check: () => boolean, timeoutMs = 2_000): Promise<void> {
  const until = Date.now() + timeoutMs;
  while (Date.now() < until) {
    if (check()) return;
    await sleep(20);
  }
}

/** 测试里把块间隔压到 1ms，其余能力沿用真实微信 */
const caps: ChannelCapabilities = { ...WEIXIN_CAPABILITIES, chunkDelayMs: 1 };
const PEER = "wxid_test_peer";

/** iLink 的业务码失败：HTTP 200 但服务端拒收 */
const REFUSED = {
  ok: false,
  error: "iLink sendmessage 失败（ret=-2 errcode=0）：prepare failed",
};

/** 预置一条 v2 队列（模拟「重启后读到上次没发完的消息」） */
function seed(
  home: string,
  texts: string[],
  options: { kind?: "trade" | "inspect"; peer?: string } = {},
): void {
  const now = new Date().toISOString();
  const file = path.join(home, "run", "outbox.json");
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(
    file,
    `${JSON.stringify({
      version: 2,
      items: texts.map((text, index) => ({
        id: `seed-${index}`,
        text,
        kind: options.kind ?? "trade",
        peer: options.peer ?? PEER,
        createdAt: now,
        attempts: 0,
        nextAt: now,
        sent: 0,
      })),
      peers: {},
      stats: { delivered: 0, dropped: 0 },
    })}\n`,
    "utf8",
  );
}

describe("微信出站漏斗", () => {
  it("先落盘，送达后删除", async () => {
    const home = fs.mkdtempSync(path.join(root, "ok-"));
    const sent: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        sent.push(text);
        return true;
      },
      intervalMs: 10,
    });
    queue.enqueue({ text: "消息一", kind: "trade", peer: PEER });
    queue.enqueue({ text: "消息二", kind: "trade", peer: PEER });
    expect(readOutbox(home)).toHaveLength(2);

    await sleep(120);
    queue.stop();
    expect(sent).toEqual(["消息一", "消息二"]);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("图片消息走 sendImage 出口（文字仍走 send，且先文字后图片）", async () => {
    const home = fs.mkdtempSync(path.join(root, "media-"));
    const sent: string[] = [];
    const images: Array<{ peer?: string; mime: string; len: number }> = [];
    const order: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        order.push(`text:${text}`);
        sent.push(text);
        return true;
      },
      sendImage: async (peer, media) => {
        const len = Buffer.from(media.data, "base64").length;
        order.push(`image:${media.mime}:${len}`);
        images.push({ peer, mime: media.mime, len });
        return true;
      },
      intervalMs: 10,
    });
    queue.enqueue({ text: "文字说明", kind: "reply", peer: PEER });
    queue.enqueue({
      text: "客户绑定二维码",
      kind: "reply",
      peer: PEER,
      media: { mime: "image/png", data: Buffer.from([1, 2, 3, 4]).toString("base64") },
    });
    await waitFor(() => sent.length === 1 && images.length === 1);
    await sleep(60);
    queue.stop();
    expect(sent).toEqual(["文字说明"]);
    expect(images).toEqual([{ peer: PEER, mime: "image/png", len: 4 }]);
    expect(order).toEqual(["text:文字说明", "image:image/png:4"]);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("createGatewayMediaSender：有 outbox 时文字→图片按序入队，无 outbox 时直发", async () => {
    const home = fs.mkdtempSync(path.join(root, "media-sender-"));
    const texts: string[] = [];
    const images: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        texts.push(text);
        return true;
      },
      sendImage: async (_peer, media) => {
        images.push(media.data);
        return true;
      },
      intervalMs: 10,
    });
    const sender = createGatewayMediaSender({
      getOutbox: () => queue,
      sendTextDirect: async () => {
        throw new Error("不应走直发文本");
      },
      sendImageDirect: async () => {
        throw new Error("不应走直发图片");
      },
    });
    const result = await sender.send(PEER, {
      text: "文字说明",
      image: { buffer: Buffer.from([1, 2, 3]) },
    });
    expect(result).toEqual({ ok: true, queued: true });
    await waitFor(() => texts.length === 1 && images.length === 1);
    queue.stop();
    expect(texts).toEqual(["文字说明"]);
    expect(images).toEqual([Buffer.from([1, 2, 3]).toString("base64")]);

    const directCalls: string[] = [];
    const direct = createGatewayMediaSender({
      getOutbox: () => null,
      sendTextDirect: async (_peer, text) => {
        directCalls.push(`text:${text}`);
        return { ok: true };
      },
      sendImageDirect: async (_peer, media) => {
        directCalls.push(`image:${media.mime}:${media.data}`);
        return true;
      },
    });
    const directResult = await direct.send(PEER, {
      text: "直发说明",
      image: { mime: "image/png", base64: "AAAA" },
    });
    expect(directResult).toEqual({ ok: true, queued: false });
    expect(directCalls).toEqual(["text:直发说明", "image:image/png:AAAA"]);
    expect((await direct.sendImage(undefined, { base64: "AAAA" })).ok).toBe(false);
  });

  it("暂停客户：丢弃该对端未发送的成交，巡检与其他对端不受影响", async () => {
    const home = fs.mkdtempSync(path.join(root, "drop-"));
    const OTHER = "wxid_other";
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      // 发送失败 → 消息留在队列（模拟「客户刚暂停时还没发出去」）
      send: async () => ({ ok: false, error: "fetch failed" }),
      intervalMs: 10,
    });
    queue.enqueue({ text: "成交一", kind: "trade", peer: PEER });
    queue.enqueue({ text: "成交二", kind: "trade", peer: PEER });
    queue.enqueue({ text: "巡检", kind: "inspect", peer: PEER });
    queue.enqueue({ text: "别人的成交", kind: "trade", peer: OTHER });
    await sleep(60);

    expect(queue.dropPending(PEER)).toBe(2);
    queue.stop();
    const texts = readOutbox(home)
      .map((item) => item.text)
      .sort();
    expect(texts).toEqual(["别人的成交", "巡检"]);
  });

  it("onDelivered 只在一条消息全部分块送达后回调一次（计费用）", async () => {
    const home = fs.mkdtempSync(path.join(root, "delivered-"));
    const delivered: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => true,
      // 正文超过微信单条上限 → 会被切成多个气泡，但只应记一次送达
      onDelivered: (message) => delivered.push(message.text),
      intervalMs: 10,
    });
    const longText = `[成交]\n${"这是一段很长的成交说明。".repeat(200)}`;
    queue.enqueue({ text: longText, kind: "trade", peer: PEER });
    await waitFor(() => delivered.length > 0);
    await sleep(120);
    queue.stop();
    expect(delivered).toHaveLength(1);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("onDelivered 在失败 / 超时丢弃时不触发", async () => {
    const home = fs.mkdtempSync(path.join(root, "not-delivered-"));
    const delivered: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => ({ ok: false, error: "fetch failed" }),
      onDelivered: (message) => delivered.push(message.text),
      intervalMs: 10,
    });
    queue.enqueue({ text: "发不出去", kind: "trade", peer: PEER });
    await sleep(120);
    queue.stop();
    expect(delivered).toHaveLength(0);
  });

  it("网络类失败保留并短退避（5 秒级，不是 10 分钟）", async () => {
    const home = fs.mkdtempSync(path.join(root, "fail-"));
    const started = Date.now();
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => ({ ok: false, error: "fetch failed" }),
      intervalMs: 10,
    });
    queue.enqueue({ text: "会失败的消息", kind: "trade", peer: PEER });
    await sleep(80);
    queue.stop();
    const items = readOutbox(home);
    expect(items).toHaveLength(1);
    expect(items[0].attempts).toBe(1);
    expect(Date.parse(items[0].nextAt) - started).toBeLessThan(60_000);
  });

  it("重启后能读到未发送的消息", () => {
    const home = fs.mkdtempSync(path.join(root, "restart-"));
    const first = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => false,
      intervalMs: 10_000,
    });
    first.enqueue({ text: "重启后继续", kind: "trade", peer: PEER });
    first.stop();
    expect(readOutbox(home).map((item) => item.text)).toEqual(["重启后继续"]);
  });

  it("iLink 拒收（ret=-2）走 10 分钟起步的探测退避", async () => {
    const home = fs.mkdtempSync(path.join(root, "throttle-"));
    seed(home, ["巡检结论"]);
    const before = Date.now();
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => REFUSED,
      intervalMs: 10,
    });
    await sleep(80);
    queue.stop();
    const state = readOutboxState(home);
    expect(state.items).toHaveLength(1);
    expect(state.items[0].attempts).toBe(1);
    expect(state.peers[PEER].rejectStreak).toBe(1);
    expect(Date.parse(state.peers[PEER].nextProbeAt ?? "") - before).toBeGreaterThanOrEqual(
      9 * 60_000,
    );
  });

  it("被拒收后标记「通道失效」，入站消息 markInbound 立刻补发", async () => {
    const home = fs.mkdtempSync(path.join(root, "recover-"));
    seed(home, ["消息一", "消息二", "消息三"]);
    let attempts = 0;
    let blocked: string | null = null;
    let healthy = false;
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => {
        attempts += 1;
        return healthy ? true : REFUSED;
      },
      log: () => undefined,
      onBlocked: (reason) => {
        blocked = reason;
      },
      intervalMs: 10,
    });

    await sleep(150);
    expect(queue.blocked).toBe(true);
    expect(blocked).toContain("ret=-2");
    const frozen = attempts;
    await sleep(100);
    // 退避期间不再撞服务端
    expect(attempts).toBe(frozen);
    expect(readOutbox(home)).toHaveLength(3);

    // 用户在微信里发来一条消息 → 窗口刷新 → 解除退避并补发
    healthy = true;
    queue.markInbound(PEER);
    expect(queue.blocked).toBe(false);
    await waitFor(() => readOutbox(home).length === 0);
    queue.stop();
    expect(queue.blocked).toBe(false);
    expect(blocked).toBeNull();
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("巡检被拒收不拖住回复：两类消息各自退避", async () => {
    const home = fs.mkdtempSync(path.join(root, "split-gate-"));
    const sent: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        if (text.includes("[巡检]")) return REFUSED;
        sent.push(text);
        return true;
      },
      intervalMs: 10,
    });
    queue.enqueue({ text: "[巡检]\n601398 工商银行 持有", kind: "inspect", peer: PEER });
    await waitFor(
      () => Date.parse(readOutboxState(home).peers[PEER]?.nextProbeAt ?? "") > Date.now(),
    );

    // 巡检进入 10 分钟探测退避后，用户刚问的回复仍应立即发出
    queue.enqueue({ text: "回复：在", kind: "reply", peer: PEER });
    await waitFor(() => sent.includes("回复：在"));
    queue.stop();
    expect(sent).toEqual(["回复：在"]);
    // 巡检那一条仍在队列里等下一次探测
    expect(readOutbox(home).some((item) => item.kind === "inspect")).toBe(true);
  });

  it("回复被拒收：15 秒级退避，而不是巡检的 10 分钟", async () => {
    const home = fs.mkdtempSync(path.join(root, "reply-throttle-"));
    const before = Date.now();
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => REFUSED,
      intervalMs: 10,
    });
    queue.enqueue({ text: "回复失败", kind: "reply", peer: PEER });
    await sleep(80);
    queue.stop();

    const state = readOutboxState(home);
    expect(state.items).toHaveLength(1);
    // 回复自己的重试闸门：15 秒起步、上限 2 分钟
    const retry = Date.parse(state.peers[PEER].nextRetryAt ?? "") - before;
    expect(retry).toBeGreaterThanOrEqual(10_000);
    expect(retry).toBeLessThanOrEqual(2 * 60_000 + 5_000);
    // 巡检的 10 分钟探测节奏仍然保留（作为「通道是否失效」的判断依据）
    expect(Date.parse(state.peers[PEER].nextProbeAt ?? "") - before).toBeGreaterThanOrEqual(
      9 * 60_000,
    );
  });

  it("窗口关闭时巡检类消息也照常入队（不再降级），恢复后自动补发", async () => {
    const home = fs.mkdtempSync(path.join(root, "window-closed-"));
    const digested: Array<{ kind: string; text: string; reason: string }> = [];
    let allow = false;
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => (allow ? true : REFUSED),
      onDigest: (message) => digested.push(message),
      intervalMs: 10,
    });
    queue.enqueue({ text: "[A 股巡检结论]\n601988 中国银行 持有", kind: "inspect", peer: PEER });
    await sleep(80);
    // 不转摘要，也不丢：消息留在队列里，peer 进入 10 分钟探测退避
    expect(digested).toHaveLength(0);
    expect(readOutbox(home)).toHaveLength(1);
    expect(readOutboxState(home).peers[PEER].rejectStreak).toBe(1);

    // 用户发言（会话窗口刷新）→ 立即补发
    allow = true;
    queue.markInbound(PEER);
    await sleep(80);
    queue.stop();
    expect(readOutbox(home)).toHaveLength(0);
    expect(digested).toHaveLength(0);
  });

  it("窗口打开时巡检结论立即推送", async () => {
    const home = fs.mkdtempSync(path.join(root, "window-"));
    const sent: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        sent.push(text);
        return true;
      },
      intervalMs: 10,
    });
    queue.markInbound(PEER);
    queue.enqueue({ text: "[A 股巡检结论]\n601398 工商银行 持有", kind: "inspect", peer: PEER });
    await sleep(80);
    queue.stop();
    expect(sent).toHaveLength(1);
    expect(sent[0]).toContain("601398");
  });

  it("同类消息（同标题）入队合并，标题只保留一次", async () => {
    const home = fs.mkdtempSync(path.join(root, "merge-"));
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => false,
      intervalMs: 10_000,
    });
    queue.enqueue({ text: "[A 股巡检]\n601328 交通银行 持有", kind: "trade", peer: PEER });
    queue.enqueue({ text: "[A 股巡检]\n601398 工商银行 持有", kind: "trade", peer: PEER });
    queue.enqueue({ text: "[A 股巡检]\n收盘选股 4 只", kind: "inspect", peer: PEER });
    queue.stop();

    const items = readOutbox(home);
    expect(items).toHaveLength(2);
    expect(items[0].text).toContain("601328 交通银行");
    expect(items[0].text).toContain("601398 工商银行");
    expect(items[0].text.match(/\[A 股巡检\]/g)).toHaveLength(1);
    expect(items[1].text).toContain("收盘选股");
  });

  it("正文超长切块：失败后从下一块续发，不重发已送达的块", async () => {
    const home = fs.mkdtempSync(path.join(root, "chunk-"));
    const narrow: ChannelCapabilities = { ...caps, maxLen: 100 };
    const sent: string[] = [];
    let allow = 1; // 只允许第 1 块成功
    let fakeNow = Date.now();
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: narrow,
      send: async (_peer, text) => {
        if (sent.length < allow) {
          sent.push(text);
          return true;
        }
        return { ok: false, error: "fetch failed" };
      },
      intervalMs: 10,
      now: () => fakeNow,
    });
    const body = "x".repeat(250);
    queue.enqueue({ text: body, kind: "trade", peer: PEER });
    await sleep(60);
    expect(sent).toHaveLength(1);
    expect(readOutbox(home)[0].sent).toBe(1);

    // 越过 5 秒网络退避
    fakeNow += 11_000;
    allow = 99;
    await sleep(120);
    queue.stop();
    // 只补发剩下的 2 块
    expect(sent).toHaveLength(3);
    expect(sent.join("")).toBe(body);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("多收件人：某个对端发送失败不影响其他对端", async () => {
    const home = fs.mkdtempSync(path.join(root, "fanout-"));
    const delivered: string[] = [];
    let badAttempts = 0;
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (peer, text) => {
        if (peer === "wxid_bad") {
          badAttempts += 1;
          return { ok: false, error: "fetch failed" };
        }
        delivered.push(peer ?? "");
        return true;
      },
      intervalMs: 10,
    });

    // 同一个成交事件发给三个收件人（管理员 + 两个客户）
    for (const peer of ["wxid_admin", "wxid_bad", "wxid_a"]) {
      queue.enqueue({ text: "[A 股成交]\n- 买入 600519 100 股", kind: "trade", peer });
    }

    // 两个健康对端都要收到；坏对端只重试一次就进 5 秒退避
    await waitFor(() => delivered.length >= 2 && readOutbox(home).length <= 1, 3_000);
    queue.stop();

    expect(delivered.sort()).toEqual(["wxid_a", "wxid_admin"]);
    expect(badAttempts).toBe(1);
    // 坏对端的消息仍在队列里等重试，不是被丢弃
    expect(readOutbox(home).some((item) => item.peer === "wxid_bad")).toBe(true);
  });

  it("同一文本发给不同对端不会被去重或合并成一条", async () => {
    const home = fs.mkdtempSync(path.join(root, "per-peer-"));
    const delivered: Array<{ peer: string; text: string }> = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (peer, text) => {
        delivered.push({ peer: peer ?? "", text });
        return true;
      },
      intervalMs: 10,
    });

    const text = "[BTC 成交]\n- 实盘 开多 BTCUSDT 0.01 @ 68000";
    queue.enqueue({ text, kind: "trade", peer: "wxid_admin" });
    queue.enqueue({ text, kind: "trade", peer: "wxid_btc" });

    // 并发发送：等「两条都送达」**且**队列已清空再断言
    await waitFor(() => delivered.length >= 2 && readOutbox(home).length === 0, 3_000);
    queue.stop();

    // 合并窗口只对「同 kind + 同对端 + 同标题」生效，跨对端必须各自入队
    expect(delivered.map((item) => item.peer).sort()).toEqual(["wxid_admin", "wxid_btc"]);
    expect(delivered.every((item) => item.text === text)).toBe(true);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("指定账号会透传给发送层，且不同账号的同文本不合并", async () => {
    const home = fs.mkdtempSync(path.join(root, "account-"));
    const sent: Array<{ peer: string; accountId?: string; text: string }> = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (peer, text, accountId) => {
        sent.push({ peer: peer ?? "", accountId, text });
        return true;
      },
      intervalMs: 10,
    });

    const text = "[A 股成交]\n- 买入 600519 100 股";
    // 同一个人挂两个 bot：权限层已按 wxid 去重，这里验证「带账号」的消息不会互相合并
    queue.enqueue({ text, kind: "trade", peer: "wxid_boss", accountId: "bot1@im.bot" });
    queue.enqueue({ text, kind: "trade", peer: "wxid_boss", accountId: "bot2@im.bot" });

    await waitFor(() => sent.length >= 2, 2_000);
    queue.stop();

    expect(sent.map((item) => item.accountId).sort()).toEqual(["bot1@im.bot", "bot2@im.bot"]);
    expect(sent.every((item) => item.text === text)).toBe(true);
  });

  it("成交重试到上限就放弃并转未读箱（不再无限撞墙）", async () => {
    const home = fs.mkdtempSync(path.join(root, "trade-giveup-"));
    const digests: Array<{ kind: string; reason: string; mode?: string }> = [];
    let clock = Date.now();
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => REFUSED,
      onDigest: (message) =>
        digests.push({ kind: message.kind, reason: message.reason, mode: message.mode }),
      intervalMs: 10,
      now: () => clock,
    });

    queue.enqueue({ text: "成交：买入 600519 100 股", kind: "trade", peer: PEER, mode: "a" });

    // 每次失败退避 15s→30s→…，把时钟往前推，让它一路试到上限
    for (let round = 0; round < 8; round += 1) {
      clock += 130_000;
      await sleep(40);
    }
    queue.stop();

    // 第 6 次失败后放弃：一条未读、队列清空
    expect(digests).toHaveLength(1);
    expect(digests[0].kind).toBe("trade");
    expect(digests[0].reason).toContain("重试");
    // 所属模式随消息带入未读箱，/cj 才能按当前模式过滤
    expect(digests[0].mode).toBe("a");
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("回复重试到上限也放弃（iLink 长时间拒收时不再无限撞墙）", async () => {
    // 2026-12-20 实测：一条 53K 字回复被 iLink ret=-2 拒收，旧逻辑无限重试
    // （每 2 分钟一次，363 次 / 11 小时）。20 次 ≈ 35 分钟后放弃并记日志。
    const home = fs.mkdtempSync(path.join(root, "reply-giveup-"));
    const logs: string[] = [];
    const digests: unknown[] = [];
    let clock = Date.now();
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => REFUSED,
      onDigest: (message) => digests.push(message),
      log: (message) => logs.push(message),
      intervalMs: 10,
      now: () => clock,
    });

    queue.enqueue({ text: "一条发不出去的回复", kind: "reply", peer: PEER });

    // 失败退避 15s→30s→60s→120s（封顶），推时钟让它一路试到上限（20 次）
    for (let round = 0; round < 24; round += 1) {
      clock += 130_000;
      await sleep(30);
    }
    queue.stop();

    expect(readOutbox(home)).toHaveLength(0);
    expect(logs.some((line) => line.includes("回复放弃投递"))).toBe(true);
    // 回复不进未读箱（未读箱按模式过滤、内容是巡检/成交）
    expect(digests).toHaveLength(0);
  });

  it("成交超时（deadline）也转未读箱，而不是静默丢弃", async () => {
    const home = fs.mkdtempSync(path.join(root, "trade-expire-"));
    const digests: Array<{ kind: string; text: string }> = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => ({ ok: false, error: "fetch failed" }),
      onDigest: (message) => digests.push({ kind: message.kind, text: message.text }),
      intervalMs: 10,
    });

    queue.enqueue({
      text: "成交：卖出 600519 100 股",
      kind: "trade",
      peer: PEER,
      deadline: new Date(Date.now() - 1_000).toISOString(),
    });

    await waitFor(() => digests.length >= 1, 2_000);
    queue.stop();

    expect(digests[0].kind).toBe("trade");
    expect(digests[0].text).toContain("600519");
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("对端配额：同一个人每分钟最多 10 条，超出的顺延不丢", async () => {
    const home = fs.mkdtempSync(path.join(root, "quota-peer-"));
    let clock = Date.now();
    const delivered: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        delivered.push(text);
        return true;
      },
      intervalMs: 10,
      now: () => clock,
    });

    for (let index = 0; index < 25; index += 1) {
      queue.enqueue({ text: `成交 ${index}`, kind: "trade", peer: PEER });
    }

    // 第一分钟只放行 10 条
    await waitFor(() => delivered.length >= 10 && readOutbox(home).length === 15, 4_000);
    expect(delivered).toHaveLength(10);
    // 剩下 15 条还在队列里等窗口，不是被丢掉
    expect(readOutbox(home)).toHaveLength(15);

    // 下一分钟再放 10 条
    clock += 61_000;
    await waitFor(() => delivered.length >= 20, 4_000);
    expect(delivered).toHaveLength(20);

    // 第三分钟把最后的 5 条发完
    clock += 61_000;
    await waitFor(() => delivered.length === 25, 4_000);
    queue.stop();
    expect(delivered).toHaveLength(25);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("账号配额默认关闭：15 个客户各发各的，不会因为共享账号互相排队", async () => {
    const home = fs.mkdtempSync(path.join(root, "quota-account-off-"));
    let clock = Date.now();
    const sentTo: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (peer) => {
        sentTo.push(peer ?? "");
        return true;
      },
      intervalMs: 10,
      now: () => clock,
    });

    // 15 个不同客户、同一个 bot 账号：每人 1 条，不该被账号维度挡住
    for (let index = 0; index < 15; index += 1) {
      queue.enqueue({
        text: `成交 ${index}`,
        kind: "trade",
        peer: `wxid_customer_${index}`,
        accountId: "bot1@im.bot",
      });
    }

    await waitFor(() => sentTo.length >= 15 && readOutbox(home).length === 0, 4_000);
    queue.stop();
    expect(sentTo).toHaveLength(15);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("需要时可以用 limits 打开账号配额（每分钟 N 条）", async () => {
    const home = fs.mkdtempSync(path.join(root, "quota-account-on-"));
    let clock = Date.now();
    const sentTo: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (peer) => {
        sentTo.push(peer ?? "");
        return true;
      },
      intervalMs: 10,
      now: () => clock,
      limits: { accountPerMinute: 10 },
    });

    // 15 个不同客户、同一个 bot 账号
    for (let index = 0; index < 15; index += 1) {
      queue.enqueue({
        text: `成交 ${index}`,
        kind: "trade",
        peer: `wxid_customer_${index}`,
        accountId: "bot1@im.bot",
      });
    }

    await waitFor(() => sentTo.length >= 10 && readOutbox(home).length === 5, 4_000);
    expect(sentTo).toHaveLength(10);
    expect(readOutbox(home)).toHaveLength(5);

    clock += 61_000;
    await waitFor(() => sentTo.length === 15, 3_000);
    queue.stop();
    expect(sentTo).toHaveLength(15);
  });

  it("回复不受配额限制（用户自己问出来的不该被卡）", async () => {
    const home = fs.mkdtempSync(path.join(root, "quota-reply-"));
    let clock = Date.now();
    const delivered: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        delivered.push(text);
        return true;
      },
      intervalMs: 10,
      now: () => clock,
    });

    for (let index = 0; index < 25; index += 1) {
      queue.enqueue({ text: `回复 ${index}`, kind: "reply", peer: PEER });
    }

    await waitFor(() => delivered.length >= 25, 4_000);
    queue.stop();
    // 推送才有 20/h 上限；回复应该全部发出
    expect(delivered.length).toBe(25);
  });

  it("按对端并行：一个对端卡住不会拖住其他对端", async () => {
    const home = fs.mkdtempSync(path.join(root, "parallel-"));
    const delivered: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      // 慢对端：一次发送要 800ms
      send: async (peer, text) => {
        if (peer === "wxid_slow") await sleep(800);
        delivered.push(peer ?? "");
        return true;
      },
      intervalMs: 10,
    });

    queue.enqueue({ text: "慢的", kind: "reply", peer: "wxid_slow" });
    queue.enqueue({ text: "快的", kind: "reply", peer: "wxid_fast" });

    // 旧实现是全局一 tick 一条：快的要等慢的 800ms 才能发；现在应当立刻发出
    const started = Date.now();
    await waitFor(() => delivered.includes("wxid_fast"), 500);
    expect(Date.now() - started).toBeLessThan(600);
    queue.stop();
  });

  it("同一对端串行：消息顺序不会被并行打乱", async () => {
    const home = fs.mkdtempSync(path.join(root, "serial-"));
    const order: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        // 第一条故意慢：若并发，第二条会先到
        if (text === "一") await sleep(300);
        order.push(text);
        return true;
      },
      intervalMs: 10,
    });

    queue.enqueue({ text: "一", kind: "reply", peer: PEER });
    queue.enqueue({ text: "二", kind: "reply", peer: PEER });

    await waitFor(() => order.length === 2, 3_000);
    queue.stop();
    expect(order).toEqual(["一", "二"]);
  });

  it("回复走同一个漏斗：enqueueReply 在送达后返回 true", async () => {
    const home = fs.mkdtempSync(path.join(root, "reply-"));
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async () => true,
      intervalMs: 10,
    });
    const ok = await queue.enqueueReply(PEER, "收到，正在处理");
    queue.stop();
    expect(ok).toBe(true);
    expect(readOutbox(home)).toHaveLength(0);
  });

  it("通道刚绑定 wakePeer：清掉历史拒收退避并补发积压，但不改最近入站窗口", async () => {
    const home = fs.mkdtempSync(path.join(root, "wake-"));
    let allow = false;
    const delivered: string[] = [];
    const queue = startOutbox({
      gatewayHome: home,
      capabilities: caps,
      send: async (_peer, text) => {
        if (!allow) return REFUSED;
        delivered.push(text);
        return true;
      },
      intervalMs: 10,
    });
    queue.enqueue({ text: "积压欢迎", kind: "notice", peer: PEER });
    await waitFor(() => readOutboxState(home).peers[PEER]?.rejectStreak === 1);
    expect(readOutboxState(home).peers[PEER]?.lastInboundAt).toBeUndefined();

    allow = true;
    queue.wakePeer(PEER);
    await waitFor(() => delivered.length === 1);
    const state = readOutboxState(home);
    expect(delivered).toEqual(["积压欢迎"]);
    expect(state.peers[PEER]?.rejectStreak).toBe(0);
    // 账号启动不等于用户刚发过消息：不能把会话窗口时间伪造成现在
    expect(state.peers[PEER]?.lastInboundAt).toBeUndefined();
    queue.stop();
  });
});
