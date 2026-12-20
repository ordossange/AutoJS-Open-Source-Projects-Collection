import * as fs from "fs";
import * as path from "path";
import { chunkText, WEIXIN_CAPABILITIES } from "../channels";
import {
  getUpdates,
  sendImage as sendWeixinImage,
  sendText,
  sendTyping,
  type WeixinMessage,
} from "./client";
import {
  loadSyncBuf,
  saveSyncBuf,
  loadContextTokens,
  saveContextTokens,
  type WeixinAccount,
} from "./paths";
import { ROLE_LABELS, canChat, isCustomerRole, type WeixinRole } from "./permissions";

/** 主动推送 / 回复的结果：只给 boolean 无法区分「没对象」与「服务端拒收」 */
export interface SendOutcome {
  ok: boolean;
  error?: string;
}

/** 长轮询的健康快照（写 `run/channel.json`，`xzh gateway doctor` 读它） */
export interface ChannelHealth {
  channel: "weixin";
  /** 这条快照属于哪个 bot 账号（文件名为了安全会把 `@` 换成 `_`，这里存原始值） */
  accountId?: string;
  startedAt: string;
  /** 最近一次长轮询返回的时间 */
  lastPollAt?: string;
  /** 最近一次长轮询**成功**的时间（判断「失联」看这个） */
  lastOkAt?: string;
  lastError?: string;
  lastErrorAt?: string;
  polls: number;
  errors: number;
  /** 收发的消息条数（累计，进程内） */
  received: number;
}

export interface WeixinChannelOptions {
  home: string;
  account: WeixinAccount;
  /**
   * 收到一条文本 → 返回要发回去的回复（实际发送由 `deliver` 走统一出站队列）。
   *
   * - `admin` / `crm`：进入模型对话；
   * - `a` / `btc`（纯推送客户）：**不进模型**，只生成积分自动应答
   *   （`/s` / `/jf` / `/jfmx`，见 `src/crm/replies.ts`）；返回空串表示被限流、不回复；
   * - 其他角色：频道层直接丢弃，不会走到这里。
   */
  onMessage: (text: string, peer: string, role?: WeixinRole) => Promise<string>;
  log: (message: string) => void;
  /** 允许的用户 ID；为空表示不限制（自己扫码绑定的 bot，默认只服务自己） */
  allowedUsers?: string[];
  /**
   * 查角色。返回 null = 未登记用户。
   *
   * 频道自己不做权限策略，只负责「这个人能不能说话」这一层闸门；
   * 具体能干什么（切模式、收哪些推送）由 server 端按角色决定。
   */
  roleOf?: (peer: string) => WeixinRole | null;
  /**
   * 回复的出口。**不在这里直接发**：统一进 outbox，参与优先级排序、
   * 会话窗口判定与配额退避（见 `src/gateway/outbox.ts`）。
   */
  deliver: (peer: string, text: string) => Promise<boolean>;
  /**
   * 新消息到达（去重之后）时回调：刷新该对端的会话窗口。
   *
   * 实测：iLink 的主动推送只有在「用户刚和 bot 说过话」的窗口里才发得出去，
   * 所以入站是**恢复推送**的唯一可靠时机。
   */
  onInbound?: (peer: string) => void;
}

export interface WeixinChannel {
  stop: () => void;
  /** 这条频道对应的 bot 账号（URL 里就是它，用来按账号精确投递） */
  readonly accountId: string;
  readonly running: boolean;
  /** 最近一次对话的对端（没有入站过时是登录账号对应的自己） */
  readonly lastPeer: string | undefined;
  /**
   * 发一条文本给指定对端（单块；切块与重试由 outbox 负责）。
   *
   * `peer` 为空时退化为「最近联系的对端」。
   */
  sendTo: (peer: string | undefined, text: string) => Promise<SendOutcome>;
  /** 发一张图片给指定对端（走 CDN 加密上传 + image_item） */
  sendImage: (peer: string, image: Buffer) => Promise<SendOutcome>;
  /**
   * 这条频道「认识」这个对端吗（有过入站或拿到过 context_token）。
   *
   * 多账号时必须能区分：拿 A 号 token 给 B 号的好友发消息，iLink 会直接拒收。
   */
  knows: (peer: string) => boolean;
  health: () => ChannelHealth;
}

/**
 * 去重窗口（**有 msgId 时**）：iLink 在网络抖动时会重复投递同一条消息。
 * 同一个 msgId 5 分钟内只处理一次，安全。
 */
export const DEDUP_TTL_MS = 5 * 60_000;
/**
 * 去重窗口（**没有 msgId 时**）：只能退化成「对端 + 文本」，窗口必须很短。
 *
 * 用 5 分钟会误杀正常操作：先发一次 `/info`，切到另一个模式后再发 `/info`，
 * 文本一样就被当成重复消息**静默丢弃**（日志里一行都没有）—— 用户看到的就是
 * 「切换后 /info 没反应」。真正的重复投递发生在几百毫秒内，3 秒足够挡住。
 */
export const TEXT_DEDUP_MS = 3_000;
const RETRY_DELAY_MS = 5_000;
/** 健康快照的落盘节流：长轮询 35 秒一轮，不必每条都写盘 */
const HEALTH_WRITE_MS = 30_000;

/**
 * 消息去重器：key 已处理的返回 false，未处理的记下来并返回 true。
 *
 * 抽成独立函数是为了能离线测试「同一文本 5 秒后必须能再次处理」这条约束。
 */
export function createDeduper(now: () => number = Date.now): (
  key: string,
  ttlMs: number,
) => boolean {
  // 每条记录带自己的 ttl：msgId 键 5 分钟、文本键 3 秒，不能共用一个窗口
  const seen = new Map<string, { at: number; ttl: number }>();
  return (key, ttlMs) => {
    const at = now();
    for (const [id, item] of seen) {
      if (at - item.at > item.ttl) seen.delete(id);
    }
    const hit = seen.get(key);
    if (hit && at - hit.at <= ttlMs) return false;
    seen.set(key, { at, ttl: ttlMs });
    return true;
  };
}

/**
 * 频道的健康快照文件。
 *
 * 多账号必须**一个账号一份**：共用 `run/channel.json` 时两个频道互相覆盖，
 * doctor 看到的永远是「最后写的那个」，另一个频道失联也发现不了。
 * 不传 accountId 时仍指向老路径（兼容旧调用与升级前的文件）。
 */
export function healthFile(home: string, accountId?: string): string {
  if (!accountId) return path.join(home, "run", "channel.json");
  const safe = accountId.replace(/[^A-Za-z0-9._-]/g, "_");
  return path.join(home, "run", "channels", `${safe}.json`);
}

/** 读出所有频道的健康快照（doctor 用）；老的单文件也兼容 */
export function readChannelHealths(
  home: string,
): Array<{ accountId: string; health: ChannelHealth }> {
  const results: Array<{ accountId: string; health: ChannelHealth }> = [];
  const dir = path.join(home, "run", "channels");
  try {
    for (const name of fs.readdirSync(dir)) {
      if (!name.endsWith(".json")) continue;
      try {
        const health = JSON.parse(fs.readFileSync(path.join(dir, name), "utf8")) as ChannelHealth;
        if (health?.channel === "weixin") {
          // 文件名是净化过的（`@` → `_`），优先用文件里存的原始 accountId
          results.push({
            accountId: health.accountId ?? name.replace(/\.json$/, ""),
            health,
          });
        }
      } catch {
        // 坏文件跳过
      }
    }
  } catch {
    // 目录不存在：还没写过
  }
  if (results.length === 0) {
    try {
      const legacy = JSON.parse(
        fs.readFileSync(path.join(home, "run", "channel.json"), "utf8"),
      ) as ChannelHealth;
      if (legacy?.channel === "weixin") results.push({ accountId: "主账号", health: legacy });
    } catch {
      // 没有老文件
    }
  }
  return results;
}

/**
 * 按微信上限切块（保留给测试与工具复用）。
 *
 * 真正的切块发生在 outbox（它要跨通道复用 `chunkText`）；这里只是同一套能力的
 * 便捷入口，避免调用方各自写一份 1500/2000 的魔数。
 */
export function splitChunks(text: string): string[] {
  return chunkText(text, WEIXIN_CAPABILITIES.maxLen);
}

/**
 * 微信频道：长轮询 → 交给 gateway 的 agent → 回复交给出站队列。
 *
 * 三条稳定性要求：
 * 1. `get_updates_buf` 必须持久化（断点续传），否则重启会重放老消息；
 * 2. 回复必须带该对端最近的 `context_token`，且 token 要落盘（重启后还能续聊）；
 * 3. 消息去重（5 分钟窗口）：iLink 在网络抖动时会重复投递。
 *
 * 2026-11-24 起职责收窄：**只做协议**。不再自己切块/重试/直接发送 ——
 * 那些属于出站队列（`outbox.ts`），否则回复与巡检推送会各自维护一套失败策略。
 */
export function startWeixinChannel(options: WeixinChannelOptions): WeixinChannel {
  const { account, home, log } = options;
  const allowed = (options.allowedUsers ?? []).filter(Boolean);
  let stopped = false;
  let syncBuf = loadSyncBuf(home, account.accountId);
  const tokens = loadContextTokens(home, account.accountId);
  const remember = createDeduper();
  /** 最近一次对话的对端：主动推送没指定 peer 时用它 */
  let lastPeer: string | undefined = account.userId;

  const health: ChannelHealth = {
    channel: "weixin",
    accountId: account.accountId,
    startedAt: new Date().toISOString(),
    polls: 0,
    errors: 0,
    received: 0,
    lastOkAt: new Date().toISOString(),
  };
  let lastHealthWrite = 0;

  const writeHealth = (force = false): void => {
    const at = Date.now();
    if (!force && at - lastHealthWrite < HEALTH_WRITE_MS) return;
    lastHealthWrite = at;
    const file = healthFile(home, account.accountId);
    try {
      fs.mkdirSync(path.dirname(file), { recursive: true });
      const tmp = `${file}.tmp`;
      fs.writeFileSync(tmp, `${JSON.stringify(health, null, 2)}\n`, "utf8");
      fs.renameSync(tmp, file);
    } catch {
      // 健康快照写失败不影响收发
    }
  };

  /** 单块发送（带 2 次短重试）；切块与长退避由 outbox 负责 */
  const sendOne = async (peer: string, text: string): Promise<SendOutcome> => {
    let lastError = "未知错误";
    for (let attempt = 0; attempt < 2; attempt += 1) {
      try {
        await sendText({
          baseUrl: account.baseUrl,
          token: account.token,
          to: peer,
          text,
          contextToken: tokens[peer],
        });
        return { ok: true };
      } catch (err) {
        lastError = err instanceof Error ? err.message : String(err);
        if (attempt === 0) await sleep(600);
      }
    }
    return { ok: false, error: lastError };
  };

  const sendTo = async (peer: string | undefined, text: string): Promise<SendOutcome> => {
    const target = peer || lastPeer;
    if (!target) return { ok: false, error: "没有可发送的对端（微信还没有过会话）" };
    const outcome = await sendOne(target, text);
    if (!outcome.ok) log(`微信：推送失败 ${outcome.error ?? "未知"}`);
    return outcome;
  };

  const sendImageTo = async (peer: string, image: Buffer): Promise<SendOutcome> => {
    try {
      await sendWeixinImage({
        baseUrl: account.baseUrl,
        token: account.token,
        to: peer,
        image,
        contextToken: tokens[peer],
      });
      return { ok: true };
    } catch (err) {
      const error = err instanceof Error ? err.message : String(err);
      log(`微信：图片发送失败 ${error}`);
      return { ok: false, error };
    }
  };

  const handle = async (message: WeixinMessage): Promise<void> => {
    const peer = message.fromUserId;
    lastPeer = peer;
    if (allowed.length > 0 && !allowed.includes(peer)) {
      log(`微信：忽略非白名单用户 ${peer}`);
      return;
    }
    // bot 自己发的消息（message_type=2）会被原样投递回来，必须过滤，否则会自我对话
    if (message.msgType === 2) return;

    /**
     * 角色闸门。
     *
     * - 未登记 → 忽略（`users.json` 一旦有内容，就只有名单里的人能用）；
     * - `a` / `btc` 客户 → **不进模型**，但允许发 `/s`、`/jf`、`/jfmx`：
     *   由 server 侧的客户应答器生成积分说明（含 1 分钟 / 10 秒限流）；
     *   入站仍要刷新会话窗口 —— 否则成交推送会因为窗口关闭被降级成摘要；
     * - 其他纯推送角色（将来新增）→ 与旧行为一致：只刷新窗口、不回消息。
     */
    const role = options.roleOf?.(peer) ?? null;
    if (options.roleOf && !role) {
      // 打完整 wxid：管理员要把这一串复制进 `xzh wechat` 的名单里
      log(`微信：忽略未授权用户 ${peer}（复制这串到 xzh wechat → 用户与用户类型 → 添加用户）`);
      return;
    }

    if (isCustomerRole(role)) {
      try {
        options.onInbound?.(peer);
      } catch {
        // 窗口刷新失败不影响应答
      }
      // 客户回复也要带 context_token 才能续聊，先落盘再生成回复
      if (message.contextToken) {
        tokens[peer] = message.contextToken;
        saveContextTokens(tokens, home, account.accountId);
      }
      health.received += 1;
      log(
        `微信收到 ${ROLE_LABELS[role]} ${peer.slice(-6)}：` +
          `${message.text.replace(/\s+/g, " ").slice(0, 40)}（${message.text.length} 字）`,
      );

      let reply = "";
      try {
        reply = await options.onMessage(message.text, peer, role);
      } catch (err) {
        log(`微信：客户应答失败：${err instanceof Error ? err.message : String(err)}`);
      }
      if (reply.trim()) {
        log(`微信回复 ${peer.slice(-6)}：${reply.length} 字（客户自动应答）`);
        void options.deliver(peer, reply).catch((err) => {
          log(`微信：客户应答投递失败：${err instanceof Error ? err.message : String(err)}`);
        });
      } else {
        log(`微信：${ROLE_LABELS[role]} ${peer.slice(-6)} 本条不回复（触发限流）`);
      }
      return;
    }

    if (role && !canChat(role)) {
      try {
        options.onInbound?.(peer);
      } catch {
        // 窗口刷新失败不影响判断
      }
      log(
        `微信：${ROLE_LABELS[role]}（${peer.slice(-6)}）只收推送，忽略其消息：` +
          message.text.replace(/\s+/g, " ").slice(0, 40),
      );
      return;
    }

    if (message.contextToken) {
      tokens[peer] = message.contextToken;
      saveContextTokens(tokens, home, account.accountId);
    }

    // 真正由用户发来的消息（已过白名单、已排除 bot 自己的回显）→ 会话窗口被刷新
    try {
      options.onInbound?.(peer);
    } catch {
      // 刷新窗口失败不该影响这条消息的处理
    }

    // 每条都记一行：出问题（比如「切模式后 /info 没回复」）时至少能确认消息到没到、
    // 回了多长、花了多久 —— 以前这里什么都不记，只能靠猜。
    log(
      `微信收到 ${peer.slice(-6)}：${message.text.replace(/\s+/g, " ").slice(0, 60)}` +
        `（${message.text.length} 字）`,
    );
    health.received += 1;
    const startedAt = Date.now();

    const typing = await sendTyping({
      baseUrl: account.baseUrl,
      token: account.token,
      to: peer,
      contextToken: tokens[peer],
      status: 1,
    });
    if (!typing.ok) {
      log(`微信：打字状态不可用（${typing.error ?? "未知"}），长任务改用占位提示`);
    }

    /**
     * 微信的「正在输入」只维持几秒：Agent 跑几分钟时手机端早就看不着了，
     * 所以处理期间每 4 秒续一次；接口本身不可用时，超过 6 秒就补一条「收到，正在处理…」，
     * 保证用户至少知道消息没丢。
     */
    const typingTimer = typing.ok
      ? setInterval(() => {
          void sendTyping({
            baseUrl: account.baseUrl,
            token: account.token,
            to: peer,
            contextToken: tokens[peer],
            status: 1,
          });
        }, 4_000)
      : undefined;
    typingTimer?.unref?.();

    let finished = false;
    const ackTimer = typing.ok
      ? undefined
      : setTimeout(() => {
          if (!finished) {
            void sendTo(peer, "⏳ 收到，正在处理…").catch(() => undefined);
          }
        }, 6_000);
    ackTimer?.unref?.();

    let reply: string;
    try {
      reply = await options.onMessage(message.text, peer, role ?? undefined);
    } catch (err) {
      reply = `处理失败：${err instanceof Error ? err.message : String(err)}`;
    } finally {
      finished = true;
      if (typingTimer) clearInterval(typingTimer);
      if (ackTimer) clearTimeout(ackTimer);
      await sendTyping({
        baseUrl: account.baseUrl,
        token: account.token,
        to: peer,
        contextToken: tokens[peer],
        status: 2,
      });
    }
    log(
      `微信回复 ${peer.slice(-6)}：${reply.length} 字，用时 ${Math.round((Date.now() - startedAt) / 1000)}s`,
    );
    // 统一出口：**入队即返回**，不在这里等送达。
    // 等送达会把长轮询循环按「最多 60 秒 / 条」拖住：后面的消息连回复都还没开始生成，
    // 用户看到的就是回复越积越多。持久化与重试都由出站队列负责。
    void options.deliver(peer, reply).catch((err) => {
      log(`微信：回复投递失败：${err instanceof Error ? err.message : String(err)}`);
    });
  };

  const loop = async (): Promise<void> => {
    while (!stopped) {
      try {
        const result = await getUpdates({
          baseUrl: account.baseUrl,
          token: account.token,
          syncBuf,
        });
        health.polls += 1;
        health.lastPollAt = new Date().toISOString();
        health.lastOkAt = health.lastPollAt;
        writeHealth();

        // -14：会话过期（要重新扫码）；-2：限频，退避后继续
        if (result.ret === -14 || result.errcode === -14) {
          log("微信：会话已过期，请运行 `xzh wechat` → 账号管理 重新扫码");
          health.lastError = "会话已过期（-14）";
          health.lastErrorAt = new Date().toISOString();
          writeHealth(true);
          stopped = true;
          break;
        }

        if (result.syncBuf && result.syncBuf !== syncBuf) {
          syncBuf = result.syncBuf;
          saveSyncBuf(syncBuf, home, account.accountId);
        }

        for (const message of result.msgs) {
          if (stopped) break;
          // 有 msgId 就按 msgId 去重（5 分钟，抗重复投递）；没有 msgId 只能按文本，
          // 窗口压到 3 秒 —— 否则「先 /info，切模式，再 /info」会被当成重复消息吞掉。
          const key = message.msgId
            ? `id:${message.msgId}`
            : `text:${message.fromUserId}:${message.text}`;
          const ttl = message.msgId ? DEDUP_TTL_MS : TEXT_DEDUP_MS;
          if (!remember(key, ttl)) {
            log(
              `微信：忽略重复投递（${
                message.msgId ? `msgId ${message.msgId}` : `无 msgId，同文本 ${TEXT_DEDUP_MS / 1000}s 内`
              }）：${message.text.replace(/\s+/g, " ").slice(0, 40)}`,
            );
            continue;
          }
          await handle(message);
        }

        if (result.ret === -2 || result.errcode === -2) {
          log("微信：接口限频，退避 30 秒");
          health.lastError = "接口限频（-2）";
          health.lastErrorAt = new Date().toISOString();
          writeHealth(true);
          await sleep(30_000);
        }
      } catch (err) {
        if (stopped) break;
        health.errors += 1;
        health.lastError = err instanceof Error ? err.message : String(err);
        health.lastErrorAt = new Date().toISOString();
        writeHealth(true);
        log(`微信：长轮询失败（${health.lastError}），5 秒后重试`);
        await sleep(RETRY_DELAY_MS);
      }
    }
    log("微信频道已停止");
  };

  void loop();

  return {
    accountId: account.accountId,
    stop: () => {
      stopped = true;
    },
    sendTo,
    sendImage: sendImageTo,
    // 扫码绑定的账号 userId 就是它绑定的那个微信号：即使对方还没发过入站消息
    // （没有 context_token / lastPeer），也该由这个账号来发，不能拿别的 bot token 试。
    knows: (peer: string) =>
      peer === account.userId || peer === lastPeer || Boolean(tokens[peer]),
    health: () => ({ ...health }),
    get running() {
      return !stopped;
    },
    get lastPeer() {
      return lastPeer;
    },
  };
}

function sleep(ms: number): Promise<void> {
  return new Promise((resolve) => {
    const timer = setTimeout(resolve, ms);
    timer.unref?.();
  });
}
