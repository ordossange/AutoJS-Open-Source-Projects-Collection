import * as fs from "fs";
import * as path from "path";
import { ensureDir, getDiagLogPath } from "./paths";

/**
 * 运行事件诊断日志（breadcrumbs）。
 *
 * 为什么在「错误报告」之外再加这一层：
 *   - `state/errors/` 只记异常（未捕获异常 / 工具抛错 / 整轮失败），且只有 6 条消息的摘要；
 *   - 很多 bug 不是异常，而是「行为不对」——模型循环、工具返回怪结果、上下文被裁、
 *     回退到别的模型、压缩失败…… 事后只看错误报告复现不出当时的时间线。
 * 这里记录**连续的关键事件流**（模型调用耗时/输入规模/错误、工具调用、压缩、中止……），
 * 每条一行 JSON（`~/.xzh/state/diag.jsonl`），带时间戳，**已做密钥脱敏与截断**。
 *
 * 设计约束：
 *   - 永不抛错（自己就在错误处理路径上）；
 *   - 有大小上限（2MB 滚动，保留最近 1000 行），不会无限增长；
 *   - 内存里留最近 80 条环形缓冲：错误报告写入时把这段「面包屑」一并附上，
 *     拿到一份 report 就能看到出错前发生了什么。
 */

export type DiagFields = Record<string, unknown>;

export interface DiagEvent {
  /** ISO 时间 */
  t: string;
  /** 事件类型，如 `model.call` / `tool.call` / `error.report` */
  kind: string;
  [key: string]: unknown;
}

/** 日志文件大小上限（超出后重写为最近 KEEP_LINES 行） */
const MAX_LOG_BYTES = 2 * 1024 * 1024;
const KEEP_LINES = 1000;
/** 内存环大小（错误报告附带最近 N 条） */
const RING_SIZE = 80;
/** 单个字符串字段最大长度 */
const MAX_STRING = 400;
/** 单条事件对象最多展开的键数 / 数组元素数 */
const MAX_KEYS = 24;
const MAX_ARRAY = 16;
const MAX_DEPTH = 3;

/** 常见密钥形态：入日志前先抹掉（与 error-reports 同一套口径） */
const SECRET_PATTERNS: Array<[RegExp, string]> = [
  [/sk-[A-Za-z0-9_-]{8,}/g, "sk-***"],
  [/AIza[A-Za-z0-9_-]{10,}/g, "AIza***"],
  [/(gh[pousr]_)[A-Za-z0-9]{10,}/g, "$1***"],
  [/(Bearer\s+)[A-Za-z0-9._-]{8,}/gi, "$1***"],
  [/((?:api[_-]?key|token|password|secret)\s*[":=]+\s*)[^\s",]{6,}/gi, "$1***"],
];

export function sanitizeDiagText(input: string): string {
  let out = input;
  for (const [pattern, replacement] of SECRET_PATTERNS) {
    out = out.replace(pattern, replacement);
  }
  // 控制字符换成空格，避免把终端转义序列写进日志
  out = out.replace(/[\u0000-\u0008\u000b\u000c\u000e-\u001f\u007f]/g, " ");
  if (out.length > MAX_STRING) out = `${out.slice(0, MAX_STRING)}…`;
  return out;
}

function sanitizeValue(value: unknown, depth: number): unknown {
  if (value === null || value === undefined) return undefined;
  if (typeof value === "string") return sanitizeDiagText(value);
  if (typeof value === "number") return Number.isFinite(value) ? value : undefined;
  if (typeof value === "boolean") return value;
  if (value instanceof Error) {
    return sanitizeDiagText(value.message || value.name);
  }
  if (depth >= MAX_DEPTH) return "[…]";
  if (Array.isArray(value)) {
    return value
      .slice(0, MAX_ARRAY)
      .map((item) => sanitizeValue(item, depth + 1))
      .filter((item) => item !== undefined);
  }
  if (typeof value === "object") {
    const out: Record<string, unknown> = {};
    let count = 0;
    for (const [key, item] of Object.entries(value as Record<string, unknown>)) {
      if (count >= MAX_KEYS) break;
      const clean = sanitizeValue(item, depth + 1);
      if (clean === undefined) continue;
      out[key] = clean;
      count += 1;
    }
    return out;
  }
  return undefined;
}

/** 内存环：最近事件（错误报告附带面包屑用） */
const ring: DiagEvent[] = [];
/** 已知文件大小的近似值（-1 = 还没初始化） */
let trackedBytes = -1;

/** 读取当前日志大小（失败返回 0） */
function currentBytes(file: string): number {
  if (trackedBytes >= 0) return trackedBytes;
  try {
    trackedBytes = fs.statSync(file).size;
  } catch {
    trackedBytes = 0;
  }
  return trackedBytes;
}

/** 超出上限时重写为最近 KEEP_LINES 行 */
function trimLog(file: string): void {
  try {
    const lines = fs.readFileSync(file, "utf8").split("\n").filter(Boolean);
    const kept = lines.slice(-KEEP_LINES);
    const tmp = `${file}.${process.pid}.tmp`;
    const content = `${kept.join("\n")}\n`;
    fs.writeFileSync(tmp, content, { mode: 0o600 });
    fs.renameSync(tmp, file);
    trackedBytes = Buffer.byteLength(content, "utf8");
  } catch {
    // 重写失败就下一条写入时再试；不让日志影响主流程
    trackedBytes = 0;
  }
}

/**
 * 记录一条诊断事件。
 *
 * `fields` 里的字符串会被截断与脱敏；嵌套对象按最多 3 层 / 24 键 / 16 元素裁剪。
 * 永远不抛错。
 */
export function logEvent(kind: string, fields?: DiagFields): void {
  try {
    const event: DiagEvent = {
      t: new Date().toISOString(),
      kind: sanitizeDiagText(kind),
    };
    if (fields) {
      const clean = sanitizeValue(fields, 0) as DiagFields | undefined;
      if (clean) {
        for (const [key, value] of Object.entries(clean)) {
          // 保留字段不可被覆盖：`t` 是时间、`kind` 是事件类型
          if (key === "t" || key === "kind") continue;
          event[key] = value;
        }
      }
    }
    ring.push(event);
    if (ring.length > RING_SIZE) ring.splice(0, ring.length - RING_SIZE);

    const file = getDiagLogPath();
    ensureDir(path.dirname(file));
    const line = `${JSON.stringify(event)}\n`;
    fs.appendFileSync(file, line, { encoding: "utf8", mode: 0o600 });
    const before = currentBytes(file);
    trackedBytes = before + Buffer.byteLength(line, "utf8");
    if (trackedBytes > MAX_LOG_BYTES) trimLog(file);
  } catch {
    // 日志失败不影响主流程
  }
}

/** 最近的内存事件（错误报告附带面包屑用；从旧到新） */
export function recentDiagEvents(limit = 25): DiagEvent[] {
  if (limit <= 0) return [];
  return ring.slice(-limit);
}

export function diagLogPath(): string {
  return getDiagLogPath();
}

/** 读取日志尾部若干行（`xzh logs` / bug 反馈包用） */
export function readDiagLogTail(limit = 100): string[] {
  try {
    const text = fs.readFileSync(getDiagLogPath(), "utf8");
    const lines = text.split("\n").filter((line) => line.trim());
    return limit > 0 ? lines.slice(-limit) : lines;
  } catch {
    return [];
  }
}

/** 清空诊断日志（`xzh logs clear`） */
export function clearDiagLog(): boolean {
  try {
    fs.rmSync(getDiagLogPath(), { force: true });
    trackedBytes = -1;
    ring.length = 0;
    return true;
  } catch {
    return false;
  }
}

/** 测试用：重置模块内状态（仅导出于测试） */
export function __resetDiagLogState(): void {
  trackedBytes = -1;
  ring.length = 0;
}
