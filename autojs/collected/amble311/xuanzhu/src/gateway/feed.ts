import * as fs from "fs";
import * as path from "path";
import {
  currentInspectOffset,
  readInspectEventItems,
  type InspectEvent,
  type InspectEventItem,
} from "../btc/inspect-stream";
import { aActionsPath } from "../a/monitor";
import { loadWatchlist } from "../a/watchlist";
import {
  currentAInspectOffset,
  readAInspectEventItems,
  type AInspectEvent,
  type AInspectEventItem,
} from "../a/inspect-stream";
import { readActions } from "../btc/actions";
import {
  formatLiveTrade,
  formatPaperTrade,
  readPaperTrades,
} from "../btc/trade-notify";
import { getBtcHome } from "../utils/paths";
import type { PushSource } from "./weixin/permissions";
import { appendDigest, type DigestMode } from "./digest";

/**
 * gateway → 微信的**出站转发器**。
 *
 * 用户设定（2026-12-10）：A / BTC 模式下，gateway **只主动推成交等交易信息**；
 * 巡检内容（btc 每轮结论、A 股每轮结论、A 股收盘选股）与**未成交挂单**（2026-12-17 调整）
 * 不推送，改为写进「未读巡检箱」（`digest.ts`），由用户在对话里发 `/xj` 主动拉取。
 *
 * 为什么：巡检结论是**可延迟内容**，长文推送会占掉 iLink 极小的主动推送额度，
 * 真正急的成交 / 风控消息反而发不出去；而且用户明确说了「不要主动推巡检」。
 *
 * 数据来源与进度：
 * - btc 后端把思考 / 结论写进 `inspect-stream.log`（JSONL，按字节偏移增量读）；
 * - A 股巡检把结论写进自己的 `inspect-stream.log`，买卖 / 选股写进 `actions.jsonl`；
 * - 两边都用 30 秒定时器增量读，**偏移只在内容成功落地后推进**（写未读箱失败要重试）。
 *
 * 刻意的取舍：
 * - 首次接入只从「当前文件末尾」开始，不回放历史（避免用户被积压内容刷屏）；
 * - btc 的 reasoning / tool 过程**不转发**（那是 TUI `/feed` 的职责），只收结论 / 错误；
 * - **按轮聚合**：btc 按 `round`、A 股按 `start`…`end` 分轮，等这一轮结束
 *   （`round-end` / `end` / `error` / 下一轮开始 / 超过 `ROUND_STALE_MS`）才整轮落一次，
 *   标题带轮次开始时间；
 * - A 股动作账本里 **只有成交（status != open）的 buy / sell 走推送**（`trade`，必达）；
 *   `select`（选股）与**未成交挂单**（`status: "open"`）进未读箱，不推客户。
 */

/** A 股成交类消息单次最多带几条（超了拆成多条，走 `trade` 必达） */
const MAX_EVENTS_PER_PUSH = 4;
/**
 * 一轮超过这么久没有任何新事件，就当作「已结束」。
 *
 * 正常收尾会写 `round-end`，报错会写 `error`，下一轮开始也能判定上一轮结束；
 * 这个超时只兜「进程被 kill、两个事件都没写」的情况 —— 否则那轮的结论会永远扣着。
 */
const ROUND_STALE_MS = 15 * 60_000;

export type FeedOffsets = Record<string, number>;

/**
 * 旧版的「这一轮已发到第几条气泡」偏移键。
 *
 * 巡检不再推送，这两个键不再参与判断；保留是为了**把老偏移文件里的值清零**，
 * 不至于让升级后的第一轮读到上次的残留值。
 */
const BTC_BATCH_KEY = "btc-batch";
const A_STREAM_BATCH_KEY = "a-stream-batch";

export function feedOffsetsPath(gatewayHome: string): string {
  return path.join(gatewayHome, "run", "feed-offsets.json");
}

/**
 * 已推送过的 BTC 成交 id 集合（`run/feed-pushed-trades.json`）。
 *
 * 为什么按 id 而不是按字节偏移：`actions.jsonl` 每次追加都会整份重写（只留最近 200 条），
 * 偏移会随文件收缩而失效，表现为「旧成交被重复推一遍」或「新成交永远读不到」。
 */
export function pushedTradesPath(gatewayHome: string): string {
  return path.join(gatewayHome, "run", "feed-pushed-trades.json");
}

function readPushedTradeIds(file: string): Set<string> {
  try {
    const parsed = JSON.parse(fs.readFileSync(file, "utf8")) as { ids?: unknown };
    const ids = Array.isArray(parsed?.ids)
      ? parsed.ids.filter((id): id is string => typeof id === "string")
      : [];
    return new Set(ids);
  } catch {
    return new Set();
  }
}

function writePushedTradeIds(file: string, ids: string[]): void {
  fs.mkdirSync(path.dirname(file), { recursive: true });
  const tmp = `${file}.tmp`;
  // 只留最近 500 个：够覆盖账本 200 条两轮以上，又不至于无限增长
  fs.writeFileSync(tmp, `${JSON.stringify({ ids: ids.slice(-500) }, null, 2)}\n`, "utf8");
  fs.renameSync(tmp, file);
}

export function readFeedOffsets(file: string): FeedOffsets {
  try {
    const parsed = JSON.parse(fs.readFileSync(file, "utf8")) as FeedOffsets;
    return typeof parsed === "object" && parsed !== null ? parsed : {};
  } catch {
    return {};
  }
}

export function writeFeedOffsets(file: string, offsets: FeedOffsets): void {
  fs.mkdirSync(path.dirname(file), { recursive: true });
  const tmp = `${file}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(offsets, null, 2)}\n`, "utf8");
  fs.renameSync(tmp, file);
}

/** btc 事件里「值得收进未读箱」的部分：结论 / 提示 / 错误（思考与工具过程不收） */
export function pickBtcImportant(events: InspectEvent[]): InspectEvent[] {
  return events.filter(
    (event) =>
      (event.kind === "text" || event.kind === "notice" || event.kind === "error") &&
      event.text.trim().length > 0,
  );
}

/** 一轮巡检在事件流里的一段（同一 `round` 的连续事件） */
export interface RoundBlock {
  /** 轮次 id（该轮开始时间，ISO） */
  round: string;
  events: InspectEvent[];
  /** 这一块最后一条事件读完后的文件偏移 */
  end: number;
}

/** 按 `round` 把增量事件切成轮次块（后端是串行巡检，同一轮的事件一定连续） */
export function groupInspectRounds(items: InspectEventItem[]): RoundBlock[] {
  const blocks: RoundBlock[] = [];
  for (const item of items) {
    const last = blocks[blocks.length - 1];
    if (last && last.round === item.event.round) {
      last.events.push(item.event);
      last.end = item.end;
      continue;
    }
    blocks.push({ round: item.event.round, events: [item.event], end: item.end });
  }
  return blocks;
}

/**
 * 这一轮是否已经结束（可以落进未读箱了）。
 *
 * 判定顺序：有下一块（下一轮已开始）→ 有 `round-end` → 有 `error`（巡检异常时只写 error，
 * 不写 round-end）→ 最后一条事件已经放了很久（进程被 kill，两个标记都没写）。
 */
export function isRoundFinished(
  block: RoundBlock,
  next: RoundBlock | undefined,
  now = Date.now(),
): boolean {
  if (next) return true;
  if (block.events.some((event) => event.kind === "round-end" || event.kind === "error")) {
    return true;
  }
  const last = block.events[block.events.length - 1];
  const at = Date.parse(last?.ts ?? "");
  return Number.isFinite(at) && now - at > ROUND_STALE_MS;
}

/**
 * 把一轮里的重要事件拼成一段正文。
 *
 * `text` 事件是**流式增量**（后端每 1.5 秒刷一段），所以直接接续拼接才是完整回复；
 * 提示 / 错误另起一行加 `·`，与正文区分开。
 */
export function composeRoundText(events: InspectEvent[]): string {
  let body = "";
  for (const event of pickBtcImportant(events)) {
    const text = event.text.trim();
    if (event.kind === "text") {
      body = appendDelta(body, text);
      continue;
    }
    const line = `· ${text}`;
    body = body ? `${body.replace(/\n+$/, "")}\n${line}` : line;
  }
  return body.trim();
}

/** 接续两段流式增量（增量已被 trim，英文单词之间可能粘连，句末则另起一行） */
function appendDelta(body: string, delta: string): string {
  if (!delta) return body;
  if (!body) return delta;
  if (/[A-Za-z0-9]$/.test(body) && /^[A-Za-z0-9]/.test(delta)) return `${body} ${delta}`;
  // 上一段已经收句、下一段从头开始 → 视为另一个段落，换行避免粘成一句
  if (/[。！？!?]$/.test(body) && !/^[，。；：、）】」』,.;:)\]}]/.test(delta)) {
    return `${body}\n${delta}`;
  }
  return `${body}${delta}`;
}

/**
 * A 股巡检结论正文：text 事件按时间顺序拼接，错误另起一行加 `·`。
 *
 * A 股这边 `text` 事件是一整段结论（不是 btc 那种 1.5 秒一段的流式增量），
 * 所以直接按段落拼接即可，**不逐条截断**。
 */
export function composeAStreamText(events: AInspectEvent[]): string {
  const parts: string[] = [];
  for (const event of events) {
    const text = event.text.trim();
    if (!text) continue;
    if (event.kind === "error") {
      parts.push(`· 巡检异常：${text}`);
      continue;
    }
    parts.push(text);
  }
  return parts.join("\n\n").trim();
}

/**
 * A 股一轮巡检在事件流里的一段。
 *
 * A 股的过程流没有 btc 的 `round` 字段，只有 `start` / `end` 包裹：
 * 巡检开始时写 `start`，正常收尾写 `end`，异常只写 `error`。
 * 因此「一轮」= 一个 `start` 到 `end`（或下一轮 `start`）之间的事件。
 */
export interface ARoundBlock {
  /** 轮次开始时间（`start` 事件的 ts） */
  round: string;
  events: AInspectEvent[];
  /** 这一块最后一条事件读完后的文件偏移 */
  end: number;
}

export function groupARounds(items: AInspectEventItem[]): ARoundBlock[] {
  // 新生产者显式写 `round`：直接按它归组，跨轮边界不会被 kill / error 打断猜错
  if (items.some((item) => Boolean(item.event.round))) {
    const blocks: ARoundBlock[] = [];
    for (const item of items) {
      const round = item.event.round ?? item.event.ts;
      const last = blocks[blocks.length - 1];
      if (last && last.round === round) {
        last.events.push(item.event);
        last.end = item.end;
        continue;
      }
      blocks.push({ round, events: [item.event], end: item.end });
    }
    return blocks;
  }

  // 老日志（没有 round 字段）：`start` 开启一轮，其余事件续到最后一块
  const blocks: ARoundBlock[] = [];
  for (const item of items) {
    const last = blocks[blocks.length - 1];
    if (last && item.event.kind !== "start") {
      last.events.push(item.event);
      last.end = item.end;
      continue;
    }
    blocks.push({ round: item.event.ts, events: [item.event], end: item.end });
  }
  return blocks;
}

/** 这一轮是否已经结束（`end` / `error` / 下一轮开始 / 静默超时） */
export function isARoundFinished(
  block: ARoundBlock,
  next: ARoundBlock | undefined,
  now = Date.now(),
): boolean {
  if (next) return true;
  if (block.events.some((event) => event.kind === "end" || event.kind === "error")) {
    return true;
  }
  const last = block.events[block.events.length - 1];
  const at = Date.parse(last?.ts ?? "");
  return Number.isFinite(at) && now - at > ROUND_STALE_MS;
}

/** 轮次时间标签（本地时间 HH:mm；跨天补 MM-DD），让用户看出「这是哪一轮」 */
export function roundStamp(round: string, now = Date.now()): string {
  const at = Date.parse(round);
  if (!Number.isFinite(at)) return "";
  const date = new Date(at);
  const today = new Date(now);
  const pad = (value: number) => String(value).padStart(2, "0");
  const time = `${pad(date.getHours())}:${pad(date.getMinutes())}`;
  const sameDay =
    date.getFullYear() === today.getFullYear() &&
    date.getMonth() === today.getMonth() &&
    date.getDate() === today.getDate();
  return sameDay ? time : `${pad(date.getMonth() + 1)}-${pad(date.getDate())} ${time}`;
}

/**
 * 一轮 btc 巡检的标题。
 *
 * 实盘与模拟盘**共用** `inspect-stream.log`，两个后端可能同时在跑，所以角色只能取
 * 该轮事件上的 `role`。拿不到 role（旧版后端写的事件）就用中性标题「BTC 巡检」，
 * **不要**退回进程 env 猜 —— 2026-11-26 17:33 就是这样把模拟盘的一轮标成
 * 「BTC 实盘巡检」，用户以为没在跑的实盘自己在巡检。
 */
export function btcRoundLabel(block: RoundBlock): string {
  const role = block.events.find((event) => event.role)?.role;
  if (role === "paper") return "BTC 模拟盘巡检";
  if (role === "live") return "BTC 实盘巡检";
  return "BTC 巡检";
}

export interface AActionEntry {
  kind?: string;
  code?: string;
  /** `false` = 拒单（T+1 / 无持仓 / 已收盘 …），只进未读箱，不当成交推送 */
  ok?: boolean;
  /** `filled` 成交 / `open` 挂单 / `rejected` 拒单 / `cancelled` / `expired` */
  status?: string;
  message?: string;
  codes?: string[];
}

/**
 * 账本条目 → 一行推送文案。
 *
 * `nameOf` 用于把只有代码的老记录补上名称（微信里单看 `600519` 认不出是哪只）。
 * 名称来源是自选池 `watchlist.json`；池外的代码保持原样，不编造。
 */
export function formatAEntry(
  entry: AActionEntry,
  nameOf?: (code: string) => string | undefined,
): string | null {
  if (entry.kind === "select") {
    // 新版选股会写详情（名称 / 分数 / 理由 / 换入换出）；老记录只有 codes，退回代码列表
    const message = entry.message?.trim();
    if (message && message.includes("\n")) return message;
    const codes = entry.codes ?? [];
    if (codes.length === 0) return message ?? null;
    const labeled = codes.map((code) => {
      const name = nameOf?.(code);
      return name && name !== code ? `${code} ${name}` : code;
    });
    return `选股 ${codes.length} 只：${labeled.join("、")}`;
  }
  if (entry.kind === "buy" || entry.kind === "sell") {
    const verb = entry.kind === "buy" ? "买入" : "卖出";
    const name = entry.code ? nameOf?.(entry.code) : undefined;
    if (entry.ok === false) {
      const message = entry.message ?? "";
      if (!message) return null;
      return `${verb}失败：${withName(message, entry.code, name)}`;
    }
    const text = entry.message ?? null;
    return text ? withName(text, entry.code, name) : null;
  }
  return null;
}

/** 文案里只出现代码时补上名称（`买入 600519 100 股` → `买入 600519 贵州茅台 100 股`） */
function withName(
  message: string,
  code?: string,
  name?: string,
): string {
  if (!code || !name || name === code) return message;
  if (message.includes(name)) return message;
  if (!message.includes(code)) return message;
  return message.replace(code, `${code} ${name}`);
}

interface JsonlTail {
  entries: AActionEntry[];
  offset: number;
}

/** 按字节偏移增量读 JSONL（只消费到最后一个完整行；文件变小视为轮转，跳到末尾） */
function readJsonlTail(file: string, sinceOffset: number): JsonlTail {
  let size: number;
  try {
    size = fs.statSync(file).size;
  } catch {
    return { entries: [], offset: sinceOffset };
  }
  let start = sinceOffset;
  if (start < 0 || start > size) start = size;
  if (size <= start) return { entries: [], offset: start };

  let text = "";
  try {
    const buf = fs.readFileSync(file);
    const length = Math.min(buf.length - start, 2 * 1024 * 1024);
    text = buf.toString("utf8", start, start + length);
  } catch {
    return { entries: [], offset: sinceOffset };
  }
  const cut = text.lastIndexOf("\n");
  if (cut < 0) return { entries: [], offset: sinceOffset };

  const entries: AActionEntry[] = [];
  for (const line of text.slice(0, cut).split("\n")) {
    if (!line.trim()) continue;
    try {
      entries.push(JSON.parse(line) as AActionEntry);
    } catch {
      // 坏行跳过
    }
  }
  // `cut` 是**字符**下标，而 start 是**字节**偏移。中文 JSON 里 1 字符 = 3 字节，
  // 直接 `start + cut + 1` 会把偏移推进到行中间，下一轮从半个汉字开始解析，
  // 表现为「动作偶尔漏推 / 重复推」。必须按 UTF-8 字节数推进。
  return {
    entries,
    offset: start + Buffer.byteLength(text.slice(0, cut + 1), "utf8"),
  };
}

export interface FeedTickDeps {
  /**
   * 投递一条**成交类**消息（`trade`，必达）。
   *
   * 巡检内容不再走这里 —— 它们写进未读箱（`digest.ts`），由 `/xj` 拉取。
   * 返回 false 表示**这一条没有被接收**（队列满 / 未登录），此时不推进偏移，
   * 下一轮重试。
   *
   * `source` 决定收件人：`a` = A 股成交（管理员 + A 股客户）、
   * `btc` = BTC 成交（管理员 + BTC 客户）、`inspect` = 巡检/通知（仅管理员）。
   */
  send: (
    text: string,
    kind?: "inspect" | "trade",
    source?: PushSource,
    units?: number,
    mode?: DigestMode,
  ) => Promise<boolean>;
  offsetsFile: string;
  /** gateway 主目录：未读巡检箱 `run/digest.jsonl` 在这里 */
  gatewayHome: string;
  log?: (message: string) => void;
}

/** 跑一轮转发（gateway 每 30 秒调用；测试可直接调） */
export async function runFeedTick(deps: FeedTickDeps): Promise<void> {
  const offsets = readFeedOffsets(deps.offsetsFile);
  const updates: FeedOffsets = {};
  let failed = false;

  // ── btc 巡检：结论 / 错误 → 未读箱（不推送） ──
  {
    // inspect-stream 是 live / paper **共用**的一份（两个后端可能同时在跑），
    // 所以标题只能按「这一轮事件自己的 role」取，不能跟着进程 env 走。
    const key = "btc";
    if (!(key in offsets)) {
      // 首次接入：从当前末尾开始，不回放历史
      updates[key] = currentInspectOffset(getBtcHome());
      updates[BTC_BATCH_KEY] = 0;
      deps.log?.("巡检未读：BTC 首次接入，从当前末尾开始（不回放历史）");
    } else {
      const { items } = readInspectEventItems(offsets[key], getBtcHome());
      const blocks = groupInspectRounds(items);
      let consumed = offsets[key];
      let stored = 0;
      /** 这一 tick 里「没有 role 标记」的轮次数（旧版后端写的；标题只能中性化） */
      let unlabeled = 0;
      for (let index = 0; index < blocks.length; index += 1) {
        const block = blocks[index];
        // 还在进行的轮次先不落：模型是分段输出结论的，读到一半就落会让同一轮
        // 在未读箱里变成好几条。
        if (!isRoundFinished(block, blocks[index + 1])) break;
        if (!block.events.some((event) => event.role)) unlabeled += 1;
        const body = composeRoundText(block.events);
        if (body) {
          const stamp = roundStamp(block.round);
          const label = btcRoundLabel(block);
          const role = block.events.find((event) => event.role)?.role;
          const mode: DigestMode =
            role === "paper" ? "btc-paper" : role === "live" ? "btc-live" : "btc";
          const ok = appendDigest(deps.gatewayHome, {
            source: stamp ? `${label} ${stamp}` : label,
            text: body,
            at: block.round,
            mode,
          });
          if (!ok) {
            // 写不进就停在原地：下一轮从同一偏移重读，不丢内容
            failed = true;
            break;
          }
          stored += 1;
        }
        consumed = block.end;
      }
      if (stored > 0) deps.log?.(`巡检未读：BTC ${stored} 轮已入未读箱（/xj 查看）`);
      if (unlabeled > 0) {
        // 旧版后端不写 role：不能猜成实盘，只能写中性标题，并提示重启后端
        deps.log?.(
          `巡检未读：${unlabeled} 轮没有 role 标记（btc 后端是旧版本），标题写「BTC 巡检」；` +
            "重启后端（xzh btc moni stop && xzh btc moni）后即可区分实盘 / 模拟盘",
        );
      }
      updates[key] = consumed;
      updates[BTC_BATCH_KEY] = 0;
    }
  }

  // ── A 股动作账本：只有成交（buy / sell）推送；选股进未读箱 ──
  const aKey = "a";
  const aFile = aActionsPath();
  if (!(aKey in offsets)) {
    try {
      updates[aKey] = fs.statSync(aFile).size;
    } catch {
      updates[aKey] = 0;
    }
  } else {
    const { entries, offset } = readJsonlTail(aFile, offsets[aKey]);
    // 老账本里只有代码：用自选池补名称，微信里才认得出是哪只（池外的原样保留）
    const names = new Map(
      loadWatchlist().items.map((item) => [item.code, item.name] as const),
    );
    interface FormattedA {
      line: string;
      kind: "inspect" | "trade";
      status?: string;
      key: string;
    }

    const formatted = entries
      .flatMap((entry): FormattedA[] => {
        const line = formatAEntry(entry, (code) => names.get(code));
        if (line === null) return [];
        /**
         * **只有成交才按 trade 推送**。
         *
         * 拒单（T+1 可卖不足 / 没有持仓 / 已收盘 …）是执行细节不是成交：
         * 2026-12-14 一次巡检里 Agent 重复试卖中国核电 6 次，客户
         * 收到了 6 条「卖出失败」，还按条扣了积分 —— 客户付费买的是成交信息，
         * 不是内部重试日志。失败记录进管理员未读箱（`/xj`），不推客户。
         */
        const filled =
          (entry.kind === "buy" || entry.kind === "sell") &&
          entry.ok !== false &&
          // 未成交挂单（status=open）不是成交：2026-12-17 用户要求不推客户，
          // 只进管理员未读箱（且不按 trade 计费）。
          entry.status !== "open";
        const kind: "inspect" | "trade" = filled ? "trade" : "inspect";
        return [
          {
            line,
            kind,
            status: entry.status,
            key: `${entry.kind}:${entry.code ?? ""}:${line}`,
          },
        ];
      })
      // 同一拒单被重复试 N 次时，未读箱里只留一行
      .filter((item, index, list) => {
        if (item.kind === "trade") return true;
        return list.findIndex((other) => other.key === item.key) === index;
      });

    const inspects = formatted.filter((item) => item.kind === "inspect");
    const trades = formatted.filter((item) => item.kind === "trade");

    let ok = true;
    if (inspects.length > 0) {
      ok = appendDigest(deps.gatewayHome, {
        source: "A 股动作",
        text: inspects.map((item) => `- ${item.line}`).join("\n"),
        mode: "a",
      });
      if (ok) deps.log?.(`巡检未读：A 股动作 ${inspects.length} 条已入未读箱（/xj 查看）`);
    }

    if (ok && trades.length > 0) {
      const total = Math.ceil(trades.length / MAX_EVENTS_PER_PUSH);
      let sentBubbles = 0;
      for (let index = 0; index < total && ok; index += 1) {
        const chunk = trades.slice(
          index * MAX_EVENTS_PER_PUSH,
          (index + 1) * MAX_EVENTS_PER_PUSH,
        );
        // 只有成交会走 trade 推送（挂单 status=open 已归入未读巡检箱）
        const title = total > 1 ? `A 股成交 ${index + 1}/${total}` : "A 股成交";
        const text = `[${title}]\n${chunk.map((item) => `- ${item.line}`).join("\n")}`;
        if (!(await deps.send(text, "trade", "a", chunk.length, "a"))) {
          ok = false;
          break;
        }
        sentBubbles += 1;
      }
      if (ok) {
        deps.log?.(`成交推送：A 股 ${trades.length} 条 / ${sentBubbles} 条已入队`);
      }
    }

    if (ok) updates[aKey] = offset;
    else failed = true;
  }

  // ── BTC 成交：实盘 actions + 模拟盘 paper-actions → trade 推送（只发给管理员与 BTC 客户） ──
  {
    const btcHome = getBtcHome();
    const stateFile = pushedTradesPath(deps.gatewayHome);
    const pushed = readPushedTradeIds(stateFile);
    const live = readActions(btcHome)
      .filter(
        (action) =>
          (action.kind === "open" || action.kind === "close") && action.status === "filled",
      )
      .map((action) => ({
        id: `live:${action.id}`,
        ts: action.ts,
        text: formatLiveTrade(action),
        mode: "btc-live" as const,
      }));
    const paper = readPaperTrades(btcHome).map((note) => ({
      id: `paper:${note.id}`,
      ts: note.ts,
      text: formatPaperTrade(note),
      mode: "btc-paper" as const,
    }));
    const all = [...live, ...paper].sort((a, b) => a.ts.localeCompare(b.ts));

    if (!fs.existsSync(stateFile)) {
      // 首次接入：把当前账本标记为已推送，不回放历史成交
      writePushedTradeIds(stateFile, all.map((item) => item.id));
      deps.log?.("成交推送：BTC 首次接入，从当前账本末尾开始（不回放历史）");
    } else {
      const fresh = all.filter((item) => !pushed.has(item.id));
      if (fresh.length > 0) {
        const total = Math.ceil(fresh.length / MAX_EVENTS_PER_PUSH);
        const done: string[] = [];
        let ok = true;
        for (let index = 0; index < total && ok; index += 1) {
          const chunk = fresh.slice(
            index * MAX_EVENTS_PER_PUSH,
            (index + 1) * MAX_EVENTS_PER_PUSH,
          );
          const title = total > 1 ? `BTC 成交 ${index + 1}/${total}` : "BTC 成交";
          const text = `[${title}]\n${chunk.map((item) => `- ${item.text}`).join("\n")}`;
          const modes = new Set(chunk.map((item) => item.mode));
          const chunkMode: DigestMode = modes.size === 1 ? [...modes][0]! : "btc";
          if (!(await deps.send(text, "trade", "btc", chunk.length, chunkMode))) {
            ok = false;
            break;
          }
          done.push(...chunk.map((item) => item.id));
        }
        if (done.length > 0) {
          writePushedTradeIds(stateFile, [...pushed, ...done]);
          deps.log?.(`成交推送：BTC ${done.length} 条已入队`);
        }
        if (!ok) failed = true;
      }
    }
  }

  // ── A 股巡检结论：过程流里的 text / error → 未读箱（不推送） ──
  const aStreamKey = "a-stream";
  if (!(aStreamKey in offsets)) {
    updates[aStreamKey] = currentAInspectOffset();
    updates[A_STREAM_BATCH_KEY] = 0;
  } else {
    const { items } = readAInspectEventItems(offsets[aStreamKey]);
    const blocks = groupARounds(items);
    let consumed = offsets[aStreamKey];
    let stored = 0;
    for (let index = 0; index < blocks.length; index += 1) {
      const block = blocks[index];
      if (!isARoundFinished(block, blocks[index + 1])) break;
      const body = composeAStreamText(
        block.events.filter((event) => event.kind === "text" || event.kind === "error"),
      );
      if (body) {
        const stamp = roundStamp(block.round);
        const ok = appendDigest(deps.gatewayHome, {
          source: stamp ? `A 股巡检结论 ${stamp}` : "A 股巡检结论",
          text: body,
          at: block.round,
          mode: "a",
        });
        if (!ok) {
          failed = true;
          break;
        }
        stored += 1;
      }
      consumed = block.end;
    }
    updates[aStreamKey] = consumed;
    updates[A_STREAM_BATCH_KEY] = 0;
    if (stored > 0) deps.log?.(`巡检未读：A 股巡检结论 ${stored} 轮已入未读箱（/xj 查看）`);
  }

  const merged: FeedOffsets = { ...offsets, ...updates };
  writeFeedOffsets(deps.offsetsFile, merged);
  if (failed) deps.log?.("未读巡检写入未完成，稍后重试");
}

export interface FeedForwarder {
  stop: () => void;
}

/** gateway 启动一个 30 秒的转发定时器（巡检只进未读箱，成交照常推送） */
export function startFeedForwarder(options: {
  gatewayHome: string;
  /**
   * 投递一条消息。
   *
   * `source` 决定收件人：`a` = A 股成交（管理员 + A 股客户）、
   * `btc` = BTC 成交（管理员 + BTC 客户）、`inspect` = 巡检/通知（仅管理员）。
   */
  send: (
    text: string,
    kind?: "inspect" | "trade",
    source?: PushSource,
    units?: number,
    mode?: DigestMode,
  ) => Promise<boolean>;
  log?: (message: string) => void;
  intervalMs?: number;
}): FeedForwarder {
  const deps: FeedTickDeps = {
    send: options.send,
    offsetsFile: feedOffsetsPath(options.gatewayHome),
    gatewayHome: options.gatewayHome,
    log: options.log,
  };
  const timer = setInterval(() => void runFeedTick(deps), options.intervalMs ?? 30_000);
  timer.unref?.();
  void runFeedTick(deps);
  return {
    stop: () => clearInterval(timer),
  };
}
