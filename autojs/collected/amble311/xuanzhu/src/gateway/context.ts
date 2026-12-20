import * as fs from "fs";
import * as path from "path";
import { gatewayHome } from "./paths";

/**
 * 微信频道（gateway）的**上下文自动截断**策略。
 *
 * 为什么要有：gateway 每个对端按「对端 + 模式」持久化会话；一个客户昨天问过行情、
 * 今天再发消息时，模型还带着 6 小时前的持仓讨论与工具结果 —— 既费 token，也容易
 * 把旧结论套到新问题上。超过闲置时长后应当自动「换一段新对话」，而不是等用户
 * 自己记得发 `/reset`。
 *
 * 配置优先级：环境变量 `XZH_GATEWAY_CONTEXT_HOURS` > `~/.xzh_gateway/context.json` > 默认 6 小时。
 * `0` / `off` 表示关闭自动截断（会话一直保留，直到手动 `/reset`）。
 */

export const DEFAULT_GATEWAY_CONTEXT_HOURS = 6;
/** 上限 30 天：再长就不叫「自动截断」了；0 = 关闭 */
export const MAX_GATEWAY_CONTEXT_HOURS = 24 * 30;
export const GATEWAY_CONTEXT_FILE = "context.json";

export type ContextPolicySource = "env" | "file" | "default";

export interface GatewayContextPolicy {
  /** 0 = 关闭自动截断 */
  hours: number;
  source: ContextPolicySource;
}

function normalizeHours(value: number): number {
  if (!Number.isFinite(value) || value <= 0) return 0;
  // 小于 6 分钟没有意义（一轮长任务都可能超过），按 0.1 小时兜底
  return Math.min(MAX_GATEWAY_CONTEXT_HOURS, Math.max(0.1, value));
}

/** 解析配置值：数字 / 数字字符串 / "off"；非法值返回 undefined（继续用下一优先级） */
export function parseContextHours(value: unknown): number | undefined {
  if (typeof value === "number") {
    return Number.isFinite(value) ? normalizeHours(value) : undefined;
  }
  if (typeof value !== "string") return undefined;
  const text = value.trim().toLowerCase();
  if (!text) return undefined;
  if (text === "off" || text === "false" || text === "no") return 0;
  const number = Number(text);
  if (!Number.isFinite(number)) return undefined;
  return normalizeHours(number);
}

export function contextSettingsPath(home = gatewayHome()): string {
  return path.join(home, GATEWAY_CONTEXT_FILE);
}

export function readContextPolicy(home = gatewayHome()): GatewayContextPolicy {
  const fromEnv = parseContextHours(process.env.XZH_GATEWAY_CONTEXT_HOURS);
  if (fromEnv !== undefined) return { hours: fromEnv, source: "env" };
  try {
    const raw = JSON.parse(
      fs.readFileSync(contextSettingsPath(home), "utf8"),
    ) as { ttlHours?: unknown };
    const fromFile = parseContextHours(raw.ttlHours);
    if (fromFile !== undefined) return { hours: fromFile, source: "file" };
  } catch {
    // 没配置过 / 坏 JSON → 默认
  }
  return { hours: DEFAULT_GATEWAY_CONTEXT_HOURS, source: "default" };
}

export function writeContextHours(hours: number, home = gatewayHome()): GatewayContextPolicy {
  const normalized = normalizeHours(hours);
  const file = contextSettingsPath(home);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(file, `${JSON.stringify({ ttlHours: normalized }, null, 2)}\n`, "utf8");
  return readContextPolicy(home);
}

/** 小时数的展示：6 / 0.5 / 关闭 */
export function formatContextHours(hours: number): string {
  if (hours <= 0) return "关闭";
  if (Number.isInteger(hours)) return `${hours} 小时`;
  return `${Math.round(hours * 60)} 分钟`;
}

/** 一行策略描述（status / CLI 用） */
export function describeContextPolicy(policy: GatewayContextPolicy): string {
  const source =
    policy.source === "env"
      ? "环境变量 XZH_GATEWAY_CONTEXT_HOURS"
      : policy.source === "file"
        ? "context.json"
        : "默认";
  return policy.hours <= 0
    ? `上下文自动截断已关闭（${source}）`
    : `闲置 ${formatContextHours(policy.hours)}后自动截断上下文（${source}）`;
}

/**
 * 闲置判定：`lastActiveAt` 距现在超过 `hours` 就截断。
 *
 * 只在 `hours > 0` 且已知上次活动时间时成立 —— 首次启动、会话文件不存在时
 * 没有「上次活动」，不该误清空。
 */
export function shouldTruncateContext(
  lastActiveAt: number | undefined,
  now: number,
  hours: number,
): boolean {
  if (!(hours > 0)) return false;
  if (!lastActiveAt || !Number.isFinite(lastActiveAt)) return false;
  return now - lastActiveAt > hours * 3_600_000;
}

export { archiveSessionFile } from "../core/sessions";
