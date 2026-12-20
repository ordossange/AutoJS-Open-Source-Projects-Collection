import * as fs from "fs";
import * as path from "path";

/**
 * **未读巡检箱**（拉取式，`run/digest.jsonl`）。
 *
 * 用户设定（2026-12-10，12-17 调整）：btc / a 模式下，gateway **只主动推成交等交易信息**；
 * 挂单（未成交）与巡检内容不主动推；
 * 巡检结论（btc 每轮结论 / A 股每轮结论 / A 股收盘选股）不再推送，改为落到这里，
 * 由用户在对话里发 `/xj` 主动拉取。理由：巡检是「可延迟内容」，长文推送会占掉
 * iLink 极小的主动推送额度，真正急的成交 / 风控消息反而发不出去。
 *
 * 文件名与 `digest*` 这些函数名是历史包袱（早期叫「兜底摘要箱」，只在窗口关闭时用），
 * 现在**所有**巡检内容都走这里；`/digest` 命令已删除（2026-12-10），只保留 `/xj`。
 *
 * 落盘是 JSONL，只保留最近 `MAX_ENTRIES` 条：这是「未读」，不是归档 ——
 * 完整内容始终在巡检日志（`inspect-stream.log` / `actions.jsonl`）里。
 */

/**
 * 未读箱里的两类内容。
 *
 * - `inspect`：巡检结论 / 选股，`/xj` 拉（可延迟，不占推送额度）；
 * - `trade`：**没能送达的成交推送**（重试耗尽或超时），`/cj` 拉。
 *
 * 为什么成交也要有未读箱：成交是「钱动了」，本该必达；可如果客户长时间没和 bot
 * 说话，iLink 会一直拒收。无限重试是最容易招限频的行为，所以到点就放弃并留在
 * 这里，等对方下次说话、或自己发 `/cj` 来看。
 */
export type DigestKind = "inspect" | "trade";

/** 可按模式过滤的范围（A 股 / BTC 实盘 / BTC 模拟盘） */
export type DigestScope = "a" | "btc-live" | "btc-paper";
/** 写入条目的模式标记；`btc` 表示未区分实盘 / 模拟盘（老数据或混合批次），两个 BTC 模式都能看到 */
export type DigestMode = DigestScope | "btc";

export interface DigestEntry {
  at: string;
  /** 来自哪个转发器（btc / a-stream / a-actions / 成交未送达） */
  source: string;
  text: string;
  /** 缺省按 inspect 处理：兼容 2026-12-11 之前写入的老条目 */
  kind?: DigestKind;
  /** 所属模式（2026-12-19）：`/xj` `/cj` 只展示当前模式；老条目缺省时按 source/正文推断 */
  mode?: DigestMode;
}

export function digestKindOf(entry: DigestEntry): DigestKind {
  return entry.kind === "trade" ? "trade" : "inspect";
}

/** 当前 gateway 模式 → 未读箱过滤范围；普通模式 / 客户管理模式返回 undefined */
export function digestScopeForMode(
  mode: { name: string; paper?: boolean } | null | undefined,
): DigestScope | undefined {
  if (!mode) return undefined;
  if (mode.name === "a") return "a";
  if (mode.name === "btc") return mode.paper === true ? "btc-paper" : "btc-live";
  return undefined;
}

/**
 * 条目的模式归属：优先用写入时的 `mode`；老条目没有该字段时从 source 推断。
 * 未送达成交的 source 是「成交未送达（...）」不带模式，改看正文标题 `[A 股成交]` / `[BTC 成交]`。
 */
export function digestModeOf(entry: DigestEntry): DigestMode | undefined {
  if (
    entry.mode === "a" ||
    entry.mode === "btc-live" ||
    entry.mode === "btc-paper" ||
    entry.mode === "btc"
  ) {
    return entry.mode;
  }
  const source = entry.source ?? "";
  if (source.includes("A 股") || source.includes("A股")) return "a";
  if (source.includes("模拟盘")) return "btc-paper";
  if (source.includes("实盘")) return "btc-live";
  if (source.includes("BTC")) return "btc";
  const text = entry.text ?? "";
  if (text.includes("[A 股成交]")) return "a";
  if (text.includes("[BTC 成交]")) return "btc";
  return undefined;
}

/** 条目是否属于当前模式范围（`btc` 泛条目在两个 BTC 模式下都可见） */
function entryVisibleInScope(entry: DigestEntry, scope: DigestScope): boolean {
  const mode = digestModeOf(entry);
  if (!mode) return false;
  if (scope === "a") return mode === "a";
  if (scope === "btc-live") return mode === "btc-live" || mode === "btc";
  return mode === "btc-paper" || mode === "btc";
}

const FILE = "digest.jsonl";
/** 巡检未读只保留最近 30 条：更早的未读自动删除（巡检日志里还能查到完整内容） */
const MAX_INSPECT_ENTRIES = 30;
/** 未送达成交的上限（成交更关键，与巡检分开计数） */
const MAX_TRADE_ENTRIES = 50;
/** 单条摘要最多存这么多字（完整内容在巡检日志） */
const MAX_CHARS = 4_000;

export function digestPath(gatewayHome: string): string {
  return path.join(gatewayHome, "run", FILE);
}

export function readDigest(
  gatewayHome: string,
  kind?: DigestKind,
  scope?: DigestScope,
): DigestEntry[] {
  try {
    const text = fs.readFileSync(digestPath(gatewayHome), "utf8");
    const entries: DigestEntry[] = [];
    for (const line of text.split("\n")) {
      if (!line.trim()) continue;
      try {
        const parsed = JSON.parse(line) as DigestEntry;
        if (!parsed || typeof parsed.text !== "string") continue;
        if (kind && digestKindOf(parsed) !== kind) continue;
        if (scope && !entryVisibleInScope(parsed, scope)) continue;
        entries.push(parsed);
      } catch {
        // 坏行跳过
      }
    }
    return entries;
  } catch {
    return [];
  }
}

export function appendDigest(
  gatewayHome: string,
  entry: {
    source: string;
    text: string;
    at?: string;
    kind?: DigestKind;
    mode?: DigestMode;
  },
): boolean {
  const body = entry.text.trim();
  if (!body) return true;
  const file = digestPath(gatewayHome);
  try {
    fs.mkdirSync(path.dirname(file), { recursive: true });
    fs.appendFileSync(
      file,
      `${JSON.stringify({
        at: entry.at ?? new Date().toISOString(),
        source: entry.source,
        text: body.slice(0, MAX_CHARS),
        kind: entry.kind ?? "inspect",
        ...(entry.mode ? { mode: entry.mode } : {}),
      })}\n`,
      "utf8",
    );
    compactDigest(gatewayHome);
    return true;
  } catch {
    // 写失败由调用方决定要不要重试（否则这一轮巡检会静默消失）
    return false;
  }
}

/**
 * 超过上限就重写（顺带清掉过期旧内容，避免无限增长）。
 *
 * - 巡检最多保留最近 **30** 条：超过的未读自动删除（完整内容仍在巡检日志里）；
 * - 成交与巡检**分开计数**：成交最多保留 50 条，不会因为巡检太多被挤掉
 *   —— 成交是「钱动了」，宁可丢巡检也不能丢它，且成交没有第二份日志。
 */
function compactDigest(gatewayHome: string): void {
  const entries = readDigest(gatewayHome);
  const trades = entries.filter((entry) => digestKindOf(entry) === "trade");
  const inspects = entries.filter((entry) => digestKindOf(entry) === "inspect");
  if (trades.length <= MAX_TRADE_ENTRIES && inspects.length <= MAX_INSPECT_ENTRIES) return;
  // 先按时间排回去：`takeDigest` 依赖文件顺序做 FIFO
  const kept = [
    ...trades.slice(-MAX_TRADE_ENTRIES),
    ...inspects.slice(-MAX_INSPECT_ENTRIES),
  ].sort((a, b) => a.at.localeCompare(b.at));
  const file = digestPath(gatewayHome);
  const tmp = `${file}.tmp`;
  fs.writeFileSync(tmp, kept.map((entry) => `${JSON.stringify(entry)}\n`).join(""), "utf8");
  fs.renameSync(tmp, file);
}

/** 未读摘要条数（doctor / 回复尾部提示用；传 scope 只数当前模式） */
export function digestCount(
  gatewayHome: string,
  kind?: DigestKind,
  scope?: DigestScope,
): number {
  return readDigest(gatewayHome, kind, scope).length;
}

/**
 * 给用户看的一行提示：只在确实有未读时出现。
 *
 * 放在回复末尾而不是单独发一条：不占推送额度，也不会打断对话。
 * 传 scope 时只提示当前模式的未读（与 `/xj` `/cj` 的过滤口径一致）。
 */
export function digestHint(gatewayHome: string, scope?: DigestScope): string {
  const inspect = digestCount(gatewayHome, "inspect", scope);
  const trade = digestCount(gatewayHome, "trade", scope);
  const parts: string[] = [];
  if (inspect > 0) parts.push(`${inspect} 条未读巡检，发送 /xj 查看`);
  if (trade > 0) parts.push(`${trade} 条未送达成交，发送 /cj 查看`);
  return parts.length > 0 ? `（另有 ${parts.join("；")}）` : "";
}

/**
 * 取走**最早**的 `limit` 条未读（FIFO），返回取出的内容与剩余条数。
 *
 * 为什么取最早的：未读是队列，按顺序消费才不会「一直看最新的几条、更早的永远积压」；
 * 一次取太多会顶到微信单条长度，所以默认 3 条，`/xj 10` / `/xj all` 可调整。
 * `maxChars` 给出**本次回复的字符预算**（2026-12-20 补）：`/xj all` 一次取太多时
 * 微信会切出几十条气泡，超过 iLink 的连发上限（实测发到第 11 块开始 ret=-2
 * prepare failed，53192 字回复重试 363 次）；超出预算的条目留在未读箱，下次 /xj 再取。
 * 取走即从文件里删除 —— 用户看到的就是已读；剩余的下次 `/xj` 继续取。
 */
export function takeDigest(
  gatewayHome: string,
  limit = 3,
  kind?: DigestKind,
  scope?: DigestScope,
  maxChars?: number,
): { entries: DigestEntry[]; remaining: number } {
  const entries = readDigest(gatewayHome);
  if (entries.length === 0) return { entries: [], remaining: 0 };
  // 只取指定类别 / 当前模式：其他类别与其他模式的条目不碰，原样留在文件里
  const matching = entries.filter(
    (entry) =>
      (!kind || digestKindOf(entry) === kind) &&
      (!scope || entryVisibleInScope(entry, scope)),
  );
  if (matching.length === 0) return { entries: [], remaining: 0 };
  let take = limit <= 0 ? matching.length : Math.min(limit, matching.length);
  if (typeof maxChars === "number" && maxChars > 0) {
    // 按字符预算截取：至少取 1 条（单条自身已在 appendDigest 封顶 4000 字）；
    // 每条预留 140 字符装「— source 时间 —」标题与空行
    let used = 0;
    let count = 0;
    for (const entry of matching.slice(0, take)) {
      const cost = entry.text.length + 140;
      if (count > 0 && used + cost > maxChars) break;
      used += cost;
      count += 1;
    }
    take = Math.max(1, count);
  }
  const picked = matching.slice(0, take);
  const pickedSet = new Set(picked);
  const kept = entries.filter((entry) => !pickedSet.has(entry));
  const file = digestPath(gatewayHome);
  try {
    if (kept.length === 0) {
      fs.rmSync(file, { force: true });
    } else {
      const tmp = `${file}.tmp`;
      fs.writeFileSync(tmp, kept.map((entry) => `${JSON.stringify(entry)}\n`).join(""), "utf8");
      fs.renameSync(tmp, file);
    }
  } catch {
    // 删不掉就把内容原样留着：宁可下次重复看到，也不要静默丢失
    return { entries, remaining: 0 };
  }
  // `remaining` 只算**同一类、同一模式**还剩多少：文案说的是「还有 N 条更早的未读，再发 /xj」
  const remaining = kept.filter(
    (entry) =>
      (!kind || digestKindOf(entry) === kind) &&
      (!scope || entryVisibleInScope(entry, scope)),
  ).length;
  return { entries: picked, remaining };
}

/** `/xj` 的回复正文：取出的未读 + 还有多少没取 */
export function formatUnread(
  entries: DigestEntry[],
  remaining: number,
  kind: DigestKind = "inspect",
): string {
  const label = kind === "trade" ? "未送达成交" : "未读巡检";
  if (entries.length === 0) return `没有${label}消息。`;
  const lines = [`${label} ${entries.length + remaining} 条（本次 ${entries.length} 条）：`];
  for (const entry of entries) {
    const at = entry.at.slice(0, 16).replace("T", " ");
    lines.push("", `— ${entry.source} ${at} —`, entry.text);
  }
  if (remaining > 0) {
    const command = kind === "trade" ? "/cj" : "/xj";
    lines.push("", `（还有 ${remaining} 条更早的未读，再发 ${command} 继续取）`);
  }
  return lines.join("\n");
}
