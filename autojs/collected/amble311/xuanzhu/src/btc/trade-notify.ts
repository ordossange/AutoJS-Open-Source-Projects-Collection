import * as fs from "fs";
import * as path from "path";
import { getBtcHome } from "../utils/paths";

/**
 * BTC 模拟盘成交小账本（`run/paper-actions.jsonl`）。
 *
 * 为什么不用实盘的 `actions.jsonl`：那份账本是给 preflight「上一轮我干了什么」用的，
 * 混进模拟盘记录会让模型把虚拟仓位当成真仓位。这里只做一件事：
 * 让 gateway 知道「模拟盘刚成交了一笔」，好推给 BTC 客户。
 *
 * 为什么在工具里写：模拟盘账本在 Python/SQLite 里，TS 侧没有增量读的口子；
 * 而开 / 平仓工具能直接拿到成交价与数量，写一行 JSON 比轮询 paper-status 便宜得多。
 */
export interface PaperTradeNote {
  id: string;
  /** 成交时间（ISO） */
  ts: string;
  kind: "open" | "close";
  symbol: string;
  side: "long" | "short";
  qty: number;
  /** 成交价（开仓价 / 平仓价） */
  price: number;
  /** 平仓已实现盈亏 */
  pnl?: number;
  note?: string;
}

const MAX_KEEP = 200;

export function paperTradesPath(home = getBtcHome()): string {
  return path.join(home, "run", "paper-actions.jsonl");
}

export function appendPaperTrade(
  input: Omit<PaperTradeNote, "id" | "ts"> & { ts?: string },
  home = getBtcHome(),
): PaperTradeNote {
  const note: PaperTradeNote = {
    id: `${Date.now().toString(36)}-${Math.random().toString(36).slice(2, 8)}`,
    ts: input.ts ?? new Date().toISOString(),
    kind: input.kind,
    symbol: input.symbol,
    side: input.side,
    qty: input.qty,
    price: input.price,
    pnl: input.pnl,
    note: input.note,
  };
  const file = paperTradesPath(home);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  const existing = readPaperTrades(home);
  const kept = [...existing, note].slice(-MAX_KEEP);
  const tmp = `${file}.${process.pid}.tmp`;
  fs.writeFileSync(tmp, kept.map((item) => JSON.stringify(item)).join("\n") + "\n", "utf8");
  fs.renameSync(tmp, file);
  return note;
}

export function readPaperTrades(home = getBtcHome()): PaperTradeNote[] {
  let raw: string;
  try {
    raw = fs.readFileSync(paperTradesPath(home), "utf8");
  } catch {
    return [];
  }
  const notes: PaperTradeNote[] = [];
  for (const line of raw.split("\n")) {
    if (!line.trim()) continue;
    try {
      const parsed = JSON.parse(line) as PaperTradeNote;
      if (parsed && typeof parsed.id === "string" && parsed.kind) notes.push(parsed);
    } catch {
      // 坏行跳过：一条脏数据不该让整份账本不可用
    }
  }
  return notes;
}

function money(value: number): string {
  const abs = Math.abs(value);
  const text = abs >= 1000 ? value.toFixed(1) : abs >= 1 ? value.toFixed(2) : value.toFixed(4);
  return text.replace(/\.0+$/, "").replace(/(\.\d*?)0+$/, "$1");
}

/** 一行成交文案：`模拟盘 开多 BTCUSDT 0.01 @ 68000` */
export function formatPaperTrade(note: PaperTradeNote): string {
  const side = note.side === "long" ? "多" : "空";
  const head =
    note.kind === "open"
      ? `模拟盘 开${side} ${note.symbol} ${money(note.qty)} @ ${money(note.price)}`
      : `模拟盘 平${side} ${note.symbol} ${money(note.qty)} @ ${money(note.price)}`;
  const pnl =
    note.kind === "close" && typeof note.pnl === "number"
      ? `，盈亏 ${note.pnl >= 0 ? "+" : ""}${money(note.pnl)}`
      : "";
  return `${head}${pnl}`;
}

/** 实盘动作账本里的一条 → 成交文案（只给 status=filled 的开 / 平仓用） */
export function formatLiveTrade(input: {
  kind: string;
  symbol: string;
  side?: "long" | "short";
  qty?: number;
  limitPrice?: number;
  pnl?: number;
  note?: string;
}): string {
  const side = input.side === "long" ? "多" : input.side === "short" ? "空" : "";
  const qty = typeof input.qty === "number" ? ` ${money(input.qty)}` : "";
  const price =
    typeof input.limitPrice === "number" ? ` @ ${money(input.limitPrice)}` : "";
  const verb = input.kind === "close" ? "平" : "开";
  const pnl =
    input.kind === "close" && typeof input.pnl === "number"
      ? `，盈亏 ${input.pnl >= 0 ? "+" : ""}${money(input.pnl)}`
      : "";
  return `实盘 ${verb}${side} ${input.symbol}${qty}${price}${pnl}`;
}
