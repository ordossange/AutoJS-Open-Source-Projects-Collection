import * as fs from "fs";
import * as path from "path";
import { chunkText, type ChannelCapabilities } from "./channels";
import type { DigestMode } from "./digest";

/**
 * **单出站漏斗**（唯一出口）。
 *
 * 以前有两条出站路径：回复在 `channel.handle()` 里直接 `sendChunks`，巡检推送走
 * outbox —— 两者各有各的失败处理，互相插队，也没有共享「这个对端现在能不能发」的视图。
 * 2026-11-24 的故障正是这么来的：推送一直撞 `ret=-2`，而回复因为窗口刚好开着还能发，
 * 日志里一会儿「已送达」一会儿「未送达」，无法判断通道到底通不通。
 *
 * 现在所有出站（回复 / 成交 / 通知）都进这一个队列：
 *
 * 2026-12-10 用户设定调整：**巡检结论不再主动推送**（只推成交；12-17 起挂单也不推），
 * 巡检内容改由「未读巡检箱」承接，用户发 `/xj` 拉取。`inspect` 这个类别只保留给
 * 队列超限兜底（落到未读箱）与历史残留，正常路径不再入队。
 *
 * ```
 * enqueue(msg) → 排序（优先级 + 时间）→ 闸门（会话窗口 / 探测退避）→ 分块发送 → 送达/延后/转摘要
 * ```
 *
 * 三条不变量：
 * 1. **按对端记录状态**：`lastInboundAt`（窗口）、`rejectStreak`（配额）；
 *    能否发送由状态**算出来**，而不是撞出来。
 * 2. **退避分两类**：`inspect` / `notice` 用 `nextProbeAt`（10/20/30 分钟探测）；
 *    `reply` / `trade` 用 `nextRetryAt`（15 秒–2 分钟）—— 一条巡检被拒收不能把用户
 *    正在等的回复也拖住 10 分钟（2026-12-05 修）。
 * 3. **断点续发**：正文被切块时记 `sent`，重试从下一块继续，不会把已送达的气泡重发。
 *
 * 另外有一个 30 秒的**积压看护**：队列堆起来时把「多少条、多少是必达类、最早等了多久、
 * 是否在退避」写进日志；每次底层 send 还有 75 秒硬上限，避免一次卡死占住整条队列。
 */

/** 出站媒体（图片）：`data` 是 base64，持久化在队列 JSON 里，重试时直接复用 */
export interface OutboundMedia {
  mime: string;
  data: string;
}

export type OutboundKind = "reply" | "trade" | "inspect" | "notice";

/** 优先级：数字越小越先发 */
const PRIORITY: Record<OutboundKind, number> = {
  reply: 0,
  trade: 1,
  notice: 2,
  inspect: 3,
};

/**
 * 没有任何类别可以因为「窗口关闭」被降级 —— 推送一律入队、按探测节奏补发。
 *
 * 历史：2026-11-25 曾要求「三个模式的后台内容都自动推过来」；2026-12-10 反过来 ——
 * 只推成交，巡检与挂单改为 `/xj` 拉取（长文会占掉 iLink 极小的推送额度）。
 * 未读箱现在是**主要**通路，不是兜底；队列超限时也落到那里，避免静默丢弃。
 */

export interface OutboundMessage {
  id: string;
  text: string;
  kind: OutboundKind;
  /** 目标对端；不传表示「最近联系的对端」 */
  peer?: string;
  /**
   * 指定用哪个 bot 账号投递（`accounts.json` 里的 accountId）。
   *
   * 为什么要它：多账号下「这个人属于哪个 bot」是权限配置里已知的信息，
   * 不带上就得挨个账号试 —— 试错的那一次会在日志里留下「未送达」，
   * 还会把对端误标成退避中。留空表示「谁认识他谁发」。
   */
  accountId?: string;
  createdAt: string;
  /** 超过这个时间还没送达就放弃（可延迟内容用） */
  deadline?: string;
  /** 幂等键：同一轮同一段重复入队只保留一条 */
  dedupeKey?: string;
  /**
   * 这一条正文包含的**交易信息条数**（默认 1）。
   *
   * 成交推送会把多条成交合并进一条气泡（最多 4 条）以省消息；积分规则是
   * 「按条不按气泡」，扣分点必须知道这一条里装了几条，不能笼统按 1 分扣。
   */
  units?: number;
  /** 所属模式（A 股 / BTC 实盘 / BTC 模拟盘）：未送达转未读箱时用于 `/cj` 模式过滤 */
  mode?: DigestMode;
  /** 图片消息（有值时走 `sendImage` 而不是文本分块发送；`text` 仅作日志/占位） */
  media?: OutboundMedia;
  attempts: number;
  nextAt: string;
  /** 已送达的分块数（正文超长被切块时断点续发） */
  sent: number;
}

/** 每个对端的投递状态：窗口 + 配额探测 */
export interface PeerState {
  lastInboundAt?: string;
  lastDeliveredAt?: string;
  /** 连续被服务端拒收（`ret=-2`）的次数 */
  rejectStreak: number;
  /**
   * 巡检类（`inspect` / `notice`）下一次允许探测的时间。
   *
   * 这类内容是「可延迟」的：被拒收后 10/20/30 分钟再试，避免刷额度。
   */
  nextProbeAt?: string;
  /**
   * 必达类（`reply` / `trade`）下一次允许重试的时间。
   *
   * 以前和 `nextProbeAt` 共用一把闸门 —— 一条巡检推送被拒收，用户刚问的回复
   * 也要跟着等 10 分钟，表现就是「回复越积越多、过一会儿才一次性涌出来」。
   * 现在两类各自退避：回复 / 成交 15 秒起步、最长 2 分钟。
   */
  nextRetryAt?: string;
  lastError?: string;
}

export interface OutboxStats {
  delivered: number;
  dropped: number;
  lastDeliveredAt?: string;
  lastError?: string;
  lastErrorAt?: string;
}

interface OutboxFile {
  version: 2;
  items: OutboundMessage[];
  peers: Record<string, PeerState>;
  stats: OutboxStats;
}

export type OutboxSendResult =
  | boolean
  | { ok: boolean; error?: string; ret?: number; errcode?: number };

export type OutboxSend = (
  peer: string | undefined,
  text: string,
  accountId?: string,
) => Promise<OutboxSendResult>;

const QUEUE_FILE = "outbox.json";
const MAX_ITEMS = 200;
/** 网络类失败：5s 起步，最长 5 分钟一次 */
const TRANSIENT_MAX_MS = 5 * 60_000;
/** 服务端拒收：10 分钟起步，最长 30 分钟一次（探测节奏） */
const THROTTLE_MIN_MS = 10 * 60_000;
const THROTTLE_MAX_MS = 30 * 60_000;
/**
 * 必达类（回复 / 成交）的退避：**明显短于巡检**。
 *
 * 用户问完话就在等回复，把它和巡检放在同一个 10/20/30 分钟的探测节奏里，
 * 表现就是「回复压在队列里，直到用户再发一条消息才突然全部到达」。
 */
/**
 * 成交推送最多试几次就放弃（转未读箱）。
 *
 * 为什么必须有上限：客户长时间没和 bot 说话时，iLink 会**一直**拒收主动推送。
 * 旧逻辑会每 2 分钟重试一次、永不放弃 —— 对着一个明确不收消息的对象反复撞墙，
 * 是最容易被平台判为骚扰的行为。到点转 `/cj`，等人主动说话再补发。
 */
const TRADE_MAX_ATTEMPTS = 6;
/**
 * 回复（`reply`）重试上限（2026-12-20 补）。
 *
 * 为什么回复也要有上限：iLink 长时间异常（长轮询 HTTP 524 + 发送 ret=-2 prepare
 * failed）时会**持续**拒收，回复按 2 分钟节奏无限重试 —— 实测一条 53K 字回复
 * 重试了 363 次、持续 11 小时。按退避节奏 20 次 ≈ 35 分钟，足以扛过短暂抖动；
 * 再久那条回复也已过时。到点丢弃并记日志（回复不进未读箱，用户重发即可重新获取）。
 */
const REPLY_MAX_ATTEMPTS = 20;
const URGENT_RETRY_MIN_MS = 15_000;
const URGENT_RETRY_MAX_MS = 2 * 60_000;
/** 单次底层发送的硬上限：客户端本身 15s 超时，这里只兜「逻辑层卡死」 */
const SEND_TIMEOUT_MS = 75_000;
/** 积压看护：队列最早一条超过这么久就记一行日志（同类日志至少间隔同样时间） */
const BACKLOG_WARN_MS = 5 * 60_000;
/** 看护定时器间隔 */
const WATCHDOG_INTERVAL_MS = 30_000;
/**
 * 拒收多少次算「通道失效」。
 *
 * 实测 `ret=-2` 不是偶发抖动（2026-11-24 连续拒收 3 小时、1130 次），所以**一次**
 * 就应当如实上报状态（期间仍按 10/20/30 分钟节奏探测），否则用户看到的仍是
 * 「一切正常、消息在队列里」。
 */
export const BLOCK_AFTER_REFUSALS = 1;
/** 同类合并窗口与上限 */
const MERGE_WINDOW_MS = 10 * 60_000;
/** 等回复送达的最长时间（超时后消息仍在队列里重试） */
const REPLY_WAIT_MS = 60_000;

function queuePath(gatewayHome: string): string {
  return path.join(gatewayHome, "run", QUEUE_FILE);
}

function emptyStats(): OutboxStats {
  return { delivered: 0, dropped: 0 };
}

/**
 * 读队列（兼容 v1：旧版直接存一个数组）。
 *
 * 迁移是**只读兼容 + 下次写入自动升级**，不需要单独迁移脚本。
 */
export function readOutboxState(gatewayHome: string): OutboxFile {
  try {
    const parsed = JSON.parse(fs.readFileSync(queuePath(gatewayHome), "utf8")) as unknown;
    if (Array.isArray(parsed)) {
      return {
        version: 2,
        items: parsed.filter((item): item is OutboundMessage => Boolean(item?.text)),
        peers: {},
        stats: emptyStats(),
      };
    }
    const file = parsed as Partial<OutboxFile>;
    return {
      version: 2,
      items: Array.isArray(file.items)
        ? file.items.filter((item) => item && typeof item.text === "string")
        : [],
      peers: file.peers && typeof file.peers === "object" ? file.peers : {},
      stats: { ...emptyStats(), ...(file.stats ?? {}) },
    };
  } catch {
    return { version: 2, items: [], peers: {}, stats: emptyStats() };
  }
}

/** 只读队列条目（doctor / 测试用） */
export function readOutbox(gatewayHome: string): OutboundMessage[] {
  return readOutboxState(gatewayHome).items;
}

function writeOutbox(gatewayHome: string, state: OutboxFile): void {
  const file = queuePath(gatewayHome);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  const tmp = `${file}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(state, null, 2)}\n`, "utf8");
  fs.renameSync(tmp, file);
}

/** 必达类：回复与成交。它们不该跟巡检一起等 10 分钟的探测节奏 */
function isUrgent(kind: OutboundKind): boolean {
  return kind === "reply" || kind === "trade";
}

function backoffMs(attempts: number, refused: boolean, kind: OutboundKind): number {
  if (isUrgent(kind)) {
    if (refused) {
      return Math.min(
        URGENT_RETRY_MAX_MS,
        URGENT_RETRY_MIN_MS * 2 ** Math.min(attempts - 1, 3),
      );
    }
    return Math.min(60_000, 3_000 * 2 ** Math.min(attempts, 4));
  }
  if (refused) {
    return Math.min(THROTTLE_MAX_MS, THROTTLE_MIN_MS * 2 ** Math.min(attempts - 1, 2));
  }
  return Math.min(TRANSIENT_MAX_MS, 5_000 * 2 ** Math.min(attempts, 6));
}

/** 这次失败是不是「服务端拒收」（而不是网络没通） */
export function isThrottleFailure(result: {
  error?: string;
  ret?: number;
  errcode?: number;
}): boolean {
  if (result.ret === -2 || result.errcode === -2) return true;
  const error = result.error ?? "";
  return /ret=-2\b|prepare failed|限频|会话.*(失效|过期)/i.test(error);
}

/** `[A 股巡检结论 · 2/2]` → `[A 股巡检结论]`；无标题返回空串 */
function bubbleTitle(text: string): string {
  const first = (text.split("\n")[0] ?? "").trim();
  if (!/^\[[^\]]+\]$/.test(first)) return "";
  return first.replace(/\s*·\s*\d+\/\d+\]$/, "]");
}

function bubbleBody(text: string): string {
  const lines = text.split("\n");
  return (bubbleTitle(text) ? lines.slice(1) : lines).join("\n").trim();
}

/** 会话窗口是否开着（`pushWindowMs = null` 的通道永远算开） */
export function windowOpen(
  peer: string | undefined,
  peers: Record<string, PeerState>,
  capabilities: ChannelCapabilities,
  now = Date.now(),
): boolean {
  if (capabilities.pushWindowMs === null) return true;
  const at = Date.parse(peers[peer ?? ""]?.lastInboundAt ?? "");
  return Number.isFinite(at) && now - at <= capabilities.pushWindowMs;
}

/**
 * 这个对端当前的某类消息是否被退避挡住。
 *
 * 必达类看 `nextRetryAt`（短退避），巡检类看 `nextProbeAt`（10/20/30 分钟）。
 * 两类分开之后，一条巡检被拒收不会再拖住用户正在等的回复。
 */
export function probeBlockedAt(
  peer: string | undefined,
  peers: Record<string, PeerState>,
  now = Date.now(),
  kind: OutboundKind = "inspect",
): number | null {
  const state = peers[peer ?? ""];
  const at = Date.parse((isUrgent(kind) ? state?.nextRetryAt : state?.nextProbeAt) ?? "");
  return Number.isFinite(at) && at > now ? at : null;
}

export interface EnqueueInput {
  text: string;
  kind: OutboundKind;
  peer?: string;
  /** 指定投递账号；见 `OutboundMessage.accountId` */
  accountId?: string;
  deadline?: string;
  dedupeKey?: string;
  /** 一条消息里包含几条交易信息（成交批量合并时用；不传 = 1） */
  units?: number;
  /** 所属模式（未送达转未读箱时用于 `/cj` 模式过滤） */
  mode?: DigestMode;
  /** 图片消息（配合 `sendImage`；`text` 可为空，会补占位文案用于日志） */
  media?: OutboundMedia;
}

export interface Outbox {
  enqueue: (input: EnqueueInput) => string;
  /** 回复：入队并等送达（或首次失败）后返回是否已送达 */
  enqueueReply: (peer: string | undefined, text: string) => Promise<boolean>;
  /** 入站消息到达：刷新窗口、清掉退避、立刻放行积压 */
  markInbound: (peer: string) => void;
  /**
   * 通道刚绑定/加载（账号出现）：清掉该对端的历史拒收退避并立即补发积压。
   *
   * 与 `markInbound` 不同：**不改 `lastInboundAt` 会话窗口**（账号启动不等于用户
   * 刚发过消息）；只解决「之前没有可用 bot 账号 → 发送失败进入长退避」的遗留状态。
   */
  wakePeer: (peer: string) => void;
  /**
   * 丢弃某对端**还没开始发送**的某类消息（默认成交）。
   *
   * 客户 `/s` 暂停后不能再补发队列里的成交；只能在入队侧拦下，已经发出去的那条
   * 撤不回来 —— 所以暂停后最多还可能收到一条在途消息。
   */
  dropPending: (peer: string, kind?: OutboundKind) => number;
  stats: () => OutboxStats & {
    size: number;
    oldestAt?: string;
    blockedPeers: string[];
  };
  readonly size: number;
  readonly blocked: boolean;
  stop: () => void;
}

/** 取参数：显式值 > 环境变量 > 默认；非法/缺失回落默认 */
function resolveLimit(value: number | undefined, env: string, fallback: number): number {
  if (typeof value === "number" && Number.isFinite(value)) return value;
  const raw = Number(process.env[env]);
  if (Number.isFinite(raw) && process.env[env] !== undefined && process.env[env] !== "") {
    return raw;
  }
  return fallback;
}

export function startOutbox(options: {
  gatewayHome: string;
  capabilities: ChannelCapabilities;
  send: OutboxSend;
  /** 图片出口（不传时媒体消息会失败重试；微信通道提供） */
  sendImage?: (
    peer: string | undefined,
    media: OutboundMedia,
    accountId?: string,
  ) => Promise<OutboxSendResult>;
  /**
   * 没有显式指定 `peer` 的消息（成交推送）落给谁。
   *
   * 必须在**入队时**解析成具体对端并写进消息：会话窗口与拒收退避都是按对端记的，
   * 若一直留空，`peers[""]` 会把「用户刚说过话」的窗口判定丢掉 —— 结果就是
   * 巡检结论全被降级成摘要、一条也发不出去。
   */
  defaultPeer?: () => string | undefined;
  log?: (message: string) => void;
  /** 被降级成摘要的内容（`inspect` / `notice` 窗口关闭时） */
  onDigest?: (message: {
    kind: OutboundKind;
    text: string;
    reason: string;
    mode?: DigestMode;
  }) => void;
  /**
   * 一条消息**全部分块送达**之后的通知（每条消息一次，不是每块一次）。
   *
   * 用于计费与记账：客户积分的扣减必须以「确认送达」为准，入队时扣会把
   * 没送出去的推送也算钱。回调里的异常一律吞掉，绝不能因为记账失败让队列卡住。
   */
  onDelivered?: (message: OutboundMessage) => void;
  /** 通道被连续拒收 / 恢复时上报（gateway 写进状态文件） */
  onBlocked?: (reason: string | null) => void;
  /** 覆盖频率/并发参数（测试与特殊部署用；缺省读环境变量） */
  limits?: {
    /** 每人每分钟推送条数，0 = 关闭 */
    peerPerMinute?: number;
    /** 每个 bot 账号每分钟推送条数，0 = 关闭（默认） */
    accountPerMinute?: number;
    /** 全局同时在飞上限，0 = 不限（默认） */
    maxInFlight?: number;
  };
  intervalMs?: number;
  now?: () => number;
}): Outbox {
  const caps = options.capabilities;
  const now = options.now ?? Date.now;

  /**
   * 频率配额（滑动窗口，按进程内存计数）。
   *
   * 为什么需要它：`deadline` 只管「单条能试多久」，管不住「同一个客户一天收到几十条」。
   * 成交密集时，单个客户会被连续刷屏 —— 这是平台判骚扰的另一个典型特征。
   *
   * - 每个对端每小时最多 `PEER_HOURLY_LIMIT` 条；
   * - 每个 bot 账号每分钟最多 `ACCOUNT_MINUTE_LIMIT` 条（多个客户共享一个账号的额度）。
   *
   * 超限不是丢弃，而是**顺延**：等窗口腾出位置再发（成交的 deadline 会兜住上限）。
   * 0 或负数表示关闭该维度。
   */
  /**
   * 每人每分钟最多 10 条；账号维度**默认关闭**。
   *
   * 为什么关掉账号维度：它是「多人共享一个 bot 的额度」，15 个客户各要 10 条/分钟时，
   * 账号上限会变成共享瓶颈 —— 谁先发谁占额度，其余排队，等于又把不同客户串起来了。
   * 每个客户自己的 10 条/分钟已经能挡住刷屏，需要时再用
   * `XZH_WX_ACCOUNT_MINUTE`（或 `limits.accountPerMinute`）打开。
   */
  const PEER_PER_MINUTE = resolveLimit(options.limits?.peerPerMinute, "XZH_WX_PEER_PER_MINUTE", 10);
  const ACCOUNT_PER_MINUTE = resolveLimit(
    options.limits?.accountPerMinute,
    "XZH_WX_ACCOUNT_MINUTE",
    0,
  );
  const PEER_WINDOW_MS = 60_000;
  const ACCOUNT_WINDOW_MS = 60_000;
  const peerWindow = new Map<string, number[]>();
  const accountWindow = new Map<string, number[]>();

  const pruneWindow = (list: number[], windowMs: number, at: number): number[] => {
    while (list.length > 0 && at - list[0] > windowMs) list.shift();
    return list;
  };

  /**
   * 「在飞」预留额度。
   *
   * 按对端并行之后，几条消息会同时通过配额检查（各自都看到 `list.length < limit`），
   * 于是并发那一刻会超发 —— 实测 10/min 的账号能一次放出 12 条。
   * 预留把「正在发、还没落账」的那条也算进额度，检查与占用之间就不会有窗口。
   */
  const reservedPeer = new Map<string, number>();
  const reservedAccount = new Map<string, number>();

  const bumpReserved = (store: Map<string, number>, key: string, delta: number): void => {
    const next = (store.get(key) ?? 0) + delta;
    if (next <= 0) store.delete(key);
    else store.set(key, next);
  };

  /** 该 key 现在还能不能再来一条；不能的话返回「最早能再发」的时间 */
  const quotaFreeAt = (
    store: Map<string, number[]>,
    reserved: Map<string, number>,
    key: string,
    windowMs: number,
    limit: number,
    at: number,
    /** 自己已经占着的那一个不算「别人在用」 */
    selfHeld = false,
  ): { ok: true } | { ok: false; until: number } => {
    if (!Number.isFinite(limit) || limit <= 0) return { ok: true };
    const list = pruneWindow(store.get(key) ?? [], windowMs, at);
    store.set(key, list);
    const used = list.length + (reserved.get(key) ?? 0) - (selfHeld ? 1 : 0);
    if (used < limit) return { ok: true };
    // 窗口真的满了 → 等最早那条滚出去；只是被在飞占着 → 下一轮再试
    return {
      ok: false,
      until: list.length >= limit ? list[0] + windowMs : at + 1_000,
    };
  };

  const recordSend = (store: Map<string, number[]>, key: string, at: number): void => {
    const list = store.get(key) ?? [];
    list.push(at);
    // 窗口外的老记录不必留：顺手裁掉，避免长时间运行后数组无限长
    store.set(key, pruneWindow(list, 2 * 60 * 60_000, at));
  };
  const state = readOutboxState(options.gatewayHome);
  let items = state.items;
  let peers = state.peers;
  let counters = state.stats;
  let stopped = false;
  /**
   * 每个对端「正在发」的消息键（空串 = 未指定对端的消息）。
   *
   * 改成按对端并行之后，同一个人的消息仍然串行（不会插队、不会乱序），
   * 但不同人之间不再互相排队 —— 以前全 gateway 一个 tick 只发一条，
   * 50 个收件人需要 150 秒，且一次 75 秒的超时会堵住所有人。
   */
  const inFlight = new Set<string>();
  /**
   * 同时在飞的条数上限。
   *
   * 它**不是限速手段**（节奏由 3 秒 tick 与配额决定），只是防止「一次 tick 把
   * 几十个请求同时打出去」：并发过大反而容易被平台判为突发流量。
   */
  /** 0（默认）= 不设全局上限：并发数天然被「对端数量」限制，不会把不同客户排成一队 */
  const MAX_IN_FLIGHT = Math.max(
    0,
    Number(options.limits?.maxInFlight ?? process.env.XZH_WX_MAX_IN_FLIGHT ?? 0) || 0,
  );
  let blockedReported = false;
  const waiters = new Map<string, (ok: boolean) => void>();

  const persist = (): void => {
    writeOutbox(options.gatewayHome, { version: 2, items, peers, stats: counters });
  };

  const settle = (id: string, ok: boolean): void => {
    const waiter = waiters.get(id);
    if (!waiter) return;
    waiters.delete(id);
    waiter(ok);
  };

  const blockedNow = (): boolean =>
    Object.values(peers).some((peer) => peer.rejectStreak >= BLOCK_AFTER_REFUSALS);

  const reportBlocked = (): void => {
    const blocked = blockedNow();
    if (blocked === blockedReported) return;
    blockedReported = blocked;
    options.onBlocked?.(
      blocked
        ? `微信推送通道被拒收（iLink ret=-2）：巡检类按 10/20/30 分钟探测，` +
            `回复与成交按 15 秒–2 分钟重试；给 bot 发一条消息可立即全部恢复。`
        : null,
    );
  };

  const enqueue = (input: EnqueueInput): string => {
    const text = input.text.trim();
    if (!text && !input.media) return "";
    const ts = now();
    const message: OutboundMessage = {
      id: `${ts}-${Math.random().toString(16).slice(2, 8)}`,
      text: text || "（图片）",
      kind: input.kind,
      peer: input.peer ?? options.defaultPeer?.(),
      accountId: input.accountId,
      createdAt: new Date(ts).toISOString(),
      deadline: input.deadline,
      dedupeKey: input.dedupeKey,
      units: input.units && input.units > 1 ? Math.trunc(input.units) : undefined,
      mode: input.mode,
      media: input.media,
      attempts: 0,
      nextAt: new Date(ts).toISOString(),
      sent: 0,
    };

    if (input.dedupeKey) {
      const existing = items.find((item) => item.dedupeKey === input.dedupeKey);
      if (existing) return existing.id;
    }

    // 同类合并：同标题、同类别、同对端，且上一条还没开始重试
    const last = items[items.length - 1];
    if (
      last &&
      !message.media &&
      !last.media &&
      last.kind === message.kind &&
      last.peer === message.peer &&
      last.accountId === message.accountId &&
      last.mode === message.mode &&
      last.attempts === 0 &&
      last.sent === 0 &&
      ts - Date.parse(last.createdAt) <= MERGE_WINDOW_MS
    ) {
      const title = bubbleTitle(text);
      if (title && title === bubbleTitle(last.text)) {
        const merged = `${title}\n${bubbleBody(last.text)}\n${bubbleBody(text)}`.trim();
        if (merged.length <= caps.maxLen) {
          last.text = merged;
          // 合并后的气泡里成交条数要累加：送达扣分按条，不能按「气泡」
          last.units = (last.units ?? 1) + (message.units ?? 1);
          persist();
          options.log?.(`出站队列合并同类消息（${merged.length} 字）`);
          void tick();
          return last.id;
        }
      }
    }

    // inspect 类（仅队列超限兜底进来的）不再因为「窗口关闭」被降级成摘要，
    // 只记录一句排队说明：窗口内会立刻发；窗口外按探测节奏补发。
    if (
      message.kind === "inspect" &&
      !windowOpen(message.peer, peers, caps, ts)
    ) {
      options.log?.("巡检类消息入队（会话窗口关闭，先排队；下次发言会立即补发）");
    }

    items.push(message);
    if (items.length > MAX_ITEMS) {
      // 超限时**不静默丢弃**：最老的转进摘要箱（内容仍可取回），队列继续滚动
      const overflow = items.slice(0, items.length - MAX_ITEMS);
      items = items.slice(-MAX_ITEMS);
      counters.dropped += overflow.length;
      for (const item of overflow) {
        options.onDigest?.({
          kind: item.kind,
          text: item.text,
          reason: "出站队列超限",
          mode: item.mode,
        });
        settle(item.id, false);
      }
      options.log?.(`出站队列超限，最老 ${overflow.length} 条转入摘要箱`);
    }
    persist();
    // 刚入队就探一次：回复不该多等一个 tick（3 秒）
    void tick();
    return message.id;
  };

  const markPeerError = (
    peer: string | undefined,
    refused: boolean,
    error: string,
    attempts: number,
    kind: OutboundKind,
  ): void => {
    const key = peer ?? "";
    const current = peers[key] ?? { rejectStreak: 0 };
    if (refused) {
      current.rejectStreak += 1;
      // 巡检类的探测节奏（10/20/30 分钟）始终记录：它是「通道是否真的被限频」的依据
      current.nextProbeAt = new Date(
        now() + backoffMs(current.rejectStreak, true, "inspect"),
      ).toISOString();
      // 必达类单独用短退避，避免被巡检的探测节奏拖住
      if (isUrgent(kind)) {
        current.nextRetryAt = new Date(
          now() + backoffMs(attempts, true, kind),
        ).toISOString();
      }
    } else {
      // 网络抖动不算「拒收」：不动窗口判定，但同类消息仍要退避
      const at = new Date(now() + backoffMs(attempts, false, kind)).toISOString();
      if (isUrgent(kind)) current.nextRetryAt = at;
      else current.nextProbeAt = at;
    }
    current.lastError = error;
    peers[key] = current;
    counters.lastError = error;
    counters.lastErrorAt = new Date(now()).toISOString();
  };

  /** 发一条消息：配额、分块、退避、放弃策略都在这里，由 tick 按对端调度 */
  const sendMessage = async (message: OutboundMessage): Promise<void> => {
    const at = now();
    const isMedia = Boolean(message.media);
    const chunks = isMedia ? [message.text] : chunkText(message.text, caps.maxLen);
    const throttled = message.kind !== "reply";
    const peerKey = message.peer ?? "";
    // 本消息是否已经占了一个额度：检查时要把自己排掉，否则永远差一条发不出去
    let held = false;

    try {
      for (let index = message.sent; index < chunks.length; index += 1) {
        /**
         * 配额闸门：按「对端」和「账号」两个维度，超限就顺延而不是硬发。
         * 只约束推送（trade / inspect / notice）：回复是用户自己问出来的，
         * 限它只会让对话卡住；它本来就受 3 秒节奏与窗口额度约束。
         *
         * **先原子占位、再校验**：并发全开时，十几条消息会在同一瞬间各自
         * 「看到还没到上限」然后一起放行（实测 10/min 的账号一次放出 15 条）。
         * 占位是同步操作，先加再查就没有这个窗口；被挡下的那条在 finally 里退回。
         */
        if (throttled && !held) {
          bumpReserved(reservedPeer, peerKey, 1);
          if (message.accountId) bumpReserved(reservedAccount, message.accountId, 1);
          held = true;
        }
        const quota =
          message.kind === "reply"
            ? []
            : [
                quotaFreeAt(
                  peerWindow,
                  reservedPeer,
                  message.peer ?? "",
                  PEER_WINDOW_MS,
                  PEER_PER_MINUTE,
                  at,
                  held,
                ),
                ...(message.accountId
                  ? [
                      quotaFreeAt(
                        accountWindow,
                        reservedAccount,
                        message.accountId,
                        ACCOUNT_WINDOW_MS,
                        ACCOUNT_PER_MINUTE,
                        at,
                        held,
                      ),
                    ]
                  : []),
              ].filter((item): item is { ok: false; until: number } => !item.ok);
        if (quota.length === 0 && throttled && !held) {
          // 检查通过才占额度：占早了会出现「自己把自己挡住」
          bumpReserved(reservedPeer, peerKey, 1);
          if (message.accountId) bumpReserved(reservedAccount, message.accountId, 1);
          held = true;
        }
        if (quota.length > 0) {
          const until = Math.max(...quota.map((item) => item.until));
          message.nextAt = new Date(until).toISOString();
          options.log?.(
            `出站限流：${message.peer ? message.peer.slice(-6) : "未知对端"} / ` +
              `${message.accountId ?? "默认账号"} 已达配额，顺延 ${Math.max(
                1,
                Math.round((until - at) / 1000),
              )} 秒`,
          );
          persist();
          return;
        }

        let raw: OutboxSendResult;
        try {
          // 底层客户端有 15s 超时；这里再兜一层「逻辑层卡死」，避免一次 send 永久占住该对端
          if (isMedia) {
            if (!message.media || !options.sendImage) {
              raw = { ok: false, error: "当前通道不支持图片消息" };
            } else {
              raw = await withTimeout(
                options.sendImage(message.peer, message.media, message.accountId),
                SEND_TIMEOUT_MS,
              );
            }
          } else {
            raw = await withTimeout(
              options.send(message.peer, chunks[index], message.accountId),
              SEND_TIMEOUT_MS,
            );
          }
        } catch (err) {
          raw = { ok: false, error: err instanceof Error ? err.message : String(err) };
        }

        const ok = typeof raw === "boolean" ? raw : raw.ok;
        if (!ok) {
          const detail: { error?: string; ret?: number; errcode?: number } =
            typeof raw === "boolean" ? {} : raw;
          const refused = isThrottleFailure(detail);
          const error = detail.error ?? "发送失败";
          message.attempts += 1;
          message.nextAt = new Date(
            now() + backoffMs(message.attempts, refused, message.kind),
          ).toISOString();
          markPeerError(message.peer, refused, error, message.attempts, message.kind);
          options.log?.(
            `出站消息未送达（第 ${message.attempts} 次尝试，${message.kind}，` +
              `${message.text.length} 字${refused ? "，服务端拒收 ret=-2" : ""}）：${error}`,
          );
          // 回复：第一次失败就结算，避免把长轮询的 handle() 拖住（消息仍在队列重试）
          settle(message.id, false);
          persist();
          reportBlocked();

          // 成交类：试到上限就放弃，把内容留在未读箱里等 `/cj`
          if (message.kind === "trade" && message.attempts >= TRADE_MAX_ATTEMPTS) {
            items = items.filter((item) => item.id !== message.id);
            counters.dropped += 1;
            options.onDigest?.({
              kind: message.kind,
              text: message.text,
              reason: `重试 ${message.attempts} 次仍未送达`,
              mode: message.mode,
            });
            options.log?.(
              `成交推送放弃投递（重试 ${message.attempts} 次，对端 ${
                message.peer ? message.peer.slice(-6) : "未知"
              }）：已转入未读，发送 /cj 查看`,
            );
            persist();
          }

          // 回复类：同样有上限 —— iLink 长时间异常时不再无限撞墙（见 REPLY_MAX_ATTEMPTS）
          if (message.kind === "reply" && message.attempts >= REPLY_MAX_ATTEMPTS) {
            items = items.filter((item) => item.id !== message.id);
            counters.dropped += 1;
            options.log?.(
              `回复放弃投递（重试 ${message.attempts} 次仍未送达，对端 ${
                message.peer ? message.peer.slice(-6) : "未知"
              }）：已丢弃，用户重发消息可重新获取`,
            );
            persist();
          }
          return;
        }

        message.sent = index + 1;
        // 只有真正发出去了才占额度：失败已经由退避单独管，不该再吃掉一小时的配额
        if (message.kind !== "reply") {
          recordSend(peerWindow, message.peer ?? "", at);
          if (message.accountId) recordSend(accountWindow, message.accountId, at);
        }
        persist();
        if (index + 1 < chunks.length) await sleep(caps.chunkDelayMs);
      }

      // 全部分块送达
      items = items.filter((item) => item.id !== message.id);
      counters.delivered += 1;
      counters.lastDeliveredAt = new Date(now()).toISOString();
      const peer = peers[peerKey];
      if (peer) {
        peer.rejectStreak = 0;
        peer.nextProbeAt = undefined;
        peer.nextRetryAt = undefined;
        peer.lastDeliveredAt = counters.lastDeliveredAt;
      }
      persist();
      options.log?.(
        `出站消息已送达（${message.kind}，${message.text.length} 字` +
          `${message.attempts > 0 ? `，重试 ${message.attempts} 次` : ""}）`,
      );
      try {
        options.onDelivered?.(message);
      } catch (err) {
        options.log?.(
          `送达回调失败（${message.kind}）：${err instanceof Error ? err.message : String(err)}`,
        );
      }
      settle(message.id, true);
      reportBlocked();
    } finally {
      // 还额度：成功已经落账（recordSend），失败则把占位退回，避免配额被「幽灵」吃掉
      if (held) {
        bumpReserved(reservedPeer, peerKey, -1);
        if (message.accountId) bumpReserved(reservedAccount, message.accountId, -1);
      }
    }
  };

  /**
   * 调度：每 3 秒一轮，**每个对端各取一条**并行发出。
   *
   * 同一对端同一时刻只允许一条在飞（保持顺序与「每人 3 秒一条」的节奏），
   * 不同对端互不阻塞 —— 这就是「为每个用户各建一条 tick」的效果，
   * 只是用一次遍历 + 在飞集合实现，不必真的开 N 个定时器（N 大了很浪费）。
   */
  const tick = async (): Promise<void> => {
    if (stopped) return;
    const at = now();

    // 过期的可延迟内容直接放弃（已经进了摘要或用户不再需要）
    const expired = items.filter((item) => item.deadline && Date.parse(item.deadline) <= at);
    for (const item of expired) {
      items = items.filter((entry) => entry.id !== item.id);
      counters.dropped += 1;
      settle(item.id, false);
      if (item.kind === "trade") {
        // 过期 ≠ 不要了：成交是「钱动了」，必须留一条可回看的记录
        options.onDigest?.({
          kind: item.kind,
          text: item.text,
          reason: "超过投递时限",
          mode: item.mode,
        });
        options.log?.(
          `成交推送超时未送达（${item.text.length} 字）：已转入未读，发送 /cj 查看`,
        );
      } else {
        options.log?.(`出站消息过期丢弃（${item.kind}，${item.text.length} 字）`);
      }
    }
    if (expired.length > 0) persist();

    const order = [...items].sort((a, b) => {
      const byPriority = PRIORITY[a.kind] - PRIORITY[b.kind];
      if (byPriority !== 0) return byPriority;
      return Date.parse(a.createdAt) - Date.parse(b.createdAt);
    });

    for (const message of order) {
      if (MAX_IN_FLIGHT > 0 && inFlight.size >= MAX_IN_FLIGHT) break;
      const peerKey = message.peer ?? "";
      // 同一对端串行：上一条还没发完就等下一轮，保证顺序与每人 3 秒的节奏
      if (inFlight.has(peerKey)) continue;
      if (Date.parse(message.nextAt) > at) continue;
      // 必达类看短退避，巡检类看 10/20/30 分钟的探测节奏
      if (probeBlockedAt(message.peer, peers, at, message.kind) !== null) continue;

      inFlight.add(peerKey);
      void sendMessage(message)
        .catch((err) => {
          options.log?.(`出站发送异常：${err instanceof Error ? err.message : String(err)}`);
        })
        .finally(() => inFlight.delete(peerKey));
    }
  };

  const timer = setInterval(() => void tick(), options.intervalMs ?? 3_000);
  timer.unref?.();

  /**
   * 积压看护（30 秒一次）。
   *
   * 它不改发送节奏（节奏由上面的闸门决定），只负责在「队列堆起来」时把原因写清楚：
   * 多少条、其中多少是用户在等的回复、最早等了多久、是不是对端在退避。
   * 排查「微信没收到」时不必再去猜是没 tick 还是被拒收。
   */
  let lastBacklogWarnAt = 0;
  const watchdog = setInterval(() => {
    if (items.length === 0) return;
    const at = now();
    const oldest = items
      .map((item) => Date.parse(item.createdAt))
      .filter((value) => Number.isFinite(value))
      .sort((a, b) => a - b)[0];
    if (!Number.isFinite(oldest) || at - oldest < BACKLOG_WARN_MS) return;
    if (at - lastBacklogWarnAt < BACKLOG_WARN_MS) return;
    lastBacklogWarnAt = at;

    const urgent = items.filter((item) => isUrgent(item.kind)).length;
    const blocked = Object.values(peers).some(
      (peer) => peer.rejectStreak >= BLOCK_AFTER_REFUSALS,
    );
    options.log?.(
      `出站队列积压 ${items.length} 条（必达类 ${urgent} 条，最早 ${Math.max(
        1,
        Math.round((at - oldest) / 60_000),
      )} 分钟前）` +
        (blocked
          ? "；对端被拒收后退避中，给 bot 发一条消息可立即补发"
          : "；仍在按节奏重试"),
    );
  }, WATCHDOG_INTERVAL_MS);
  watchdog.unref?.();

  void tick();

  return {
    enqueue,
    enqueueReply: (peer, text) =>
      new Promise<boolean>((resolve) => {
        const id = enqueue({ text, kind: "reply", peer });
        if (!id) {
          resolve(false);
          return;
        }
        waiters.set(id, resolve);
        const guard = setTimeout(() => {
          if (waiters.delete(id)) resolve(false);
        }, REPLY_WAIT_MS);
        guard.unref?.();
      }),
    markInbound: (peer) => {
      const at = new Date(now()).toISOString();
      const current = peers[peer] ?? { rejectStreak: 0 };
      current.lastInboundAt = at;
      current.rejectStreak = 0;
      current.nextProbeAt = undefined;
      current.nextRetryAt = undefined;
      peers[peer] = current;
      // 窗口刚打开：把该对端的积压拨到「现在」，按优先级逐条补发
      items = items.map((item) =>
        (item.peer ?? "") === peer ? { ...item, nextAt: at } : item,
      );
      persist();
      reportBlocked();
      void tick();
    },
    wakePeer: (peer) => {
      const at = new Date(now()).toISOString();
      const current = peers[peer];
      const hasPending = items.some((item) => (item.peer ?? "") === peer);
      if (!current && !hasPending) return;
      if (current) {
        current.rejectStreak = 0;
        current.nextProbeAt = undefined;
        current.nextRetryAt = undefined;
      }
      items = items.map((item) =>
        (item.peer ?? "") === peer ? { ...item, nextAt: at } : item,
      );
      persist();
      reportBlocked();
      void tick();
    },
    dropPending: (peer, kind = "trade") => {
      const before = items.length;
      items = items.filter((item) => !(item.peer === peer && item.kind === kind));
      const dropped = before - items.length;
      if (dropped <= 0) return 0;
      counters.dropped += dropped;
      persist();
      options.log?.(
        `出站队列：丢弃 ${peer.slice(-6)} 的 ${dropped} 条未发送「${kind}」消息（客户已暂停接收）`,
      );
      return dropped;
    },
    stats: () => {
      const oldest = items
        .map((item) => Date.parse(item.createdAt))
        .filter((value) => Number.isFinite(value))
        .sort((a, b) => a - b)[0];      return {
        ...counters,
        size: items.length,
        oldestAt: Number.isFinite(oldest) ? new Date(oldest).toISOString() : undefined,
        blockedPeers: Object.entries(peers)
          .filter(([, peer]) => peer.rejectStreak >= BLOCK_AFTER_REFUSALS)
          .map(([key]) => key),
      };
    },
    get size() {
      return items.length;
    },
    get blocked() {
      return blockedNow();
    },
    stop: () => {
      stopped = true;
      clearInterval(timer);
      clearInterval(watchdog);
    },
  };
}

function sleep(ms: number): Promise<void> {
  return new Promise((resolve) => {
    const timer = setTimeout(resolve, ms);
    timer.unref?.();
  });
}

/** 给底层 send 加硬上限：超时按发送失败处理，避免一次调用永久占住该对端 */
function withTimeout<T>(promise: Promise<T>, ms: number): Promise<T> {
  return new Promise<T>((resolve, reject) => {
    const timer = setTimeout(() => {
      reject(new Error(`发送超时（${Math.round(ms / 1000)}s 未返回）`));
    }, ms);
    timer.unref?.();
    promise.then(
      (value) => {
        clearTimeout(timer);
        resolve(value);
      },
      (err) => {
        clearTimeout(timer);
        reject(err);
      },
    );
  });
}
