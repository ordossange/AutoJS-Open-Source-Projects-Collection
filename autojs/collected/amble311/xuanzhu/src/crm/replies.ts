import { formatLocalTime } from "../utils/time";
import {
  findCustomer,
  readLedger,
  tradePointCost,
  upsertCustomer,
  type CrmCustomer,
  type CrmLedgerEntry,
  type CrmSegment,
} from "./store";

/**
 * 客户在微信里发消息时的自动应答。
 *
 * 客户（`a` / `btc` 角色）不是聊天用户：消息**不进模型**，只有三件事可做 ——
 * 查余额（`/jf`）、查明细（`/jfmx`）、暂停/恢复接收（`/s`）；其它任何内容都回
 * 同一段积分说明。这样客户侧没有「越问越乱」的对话，也不会把行情 / 策略带出去。
 *
 * 两条限流是产品要求（防止骚扰与刷屏）：
 * - 普通消息：**1 分钟只回一次**；
 * - 命令消息：**10 秒只回一次**。
 * 两个桶互相独立 —— 客户刚问过余额，10 秒后再发 `/s` 仍然能立刻生效。
 * 被限流时**静默不回**（不是回一句「太频繁」），因为「只响应一次」就是字面意思。
 */
export const CUSTOMER_MESSAGE_COOLDOWN_MS = 60_000;
export const CUSTOMER_COMMAND_COOLDOWN_MS = 10_000;

/** 客户能用的命令（大小写不敏感） */
export const CUSTOMER_COMMANDS = ["s", "jf", "jfmx"] as const;

/** 是否是命令消息：半角 / 全角斜杠都算 */
export function isCustomerCommand(text: string): boolean {
  return /^[／/]/.test(text.trim());
}

/**
 * 积分说明（客户收到任意普通消息时的**唯一**回复）。
 *
 * 文案由产品指定；`points` 是当前余额。命令提示里的「发送成功」是原文里
 * “发生成功”的笔误修正 —— 客户看到的必须是通顺的话。
 */
export function balanceReply(points: number): string {
  return (
    `您的当前积分余额为${points}分。` +
    "每成功接收1条交易信息将扣除1分，余额归0后将不再收到交易信息。" +
    "可通过命令/s 来暂停或开启接收（注意：命令发送成功会有回复）。" +
    "输入/jf 查询积分余额，输入/jfmx 查询积分明细，如需充值请联系客服。"
  );
}

const LEDGER_KIND_LABELS: Record<CrmLedgerEntry["kind"], string> = {
  init: "初始积分",
  topup: "充值",
  consume: "接收交易信息",
  adjust: "调整",
};

function ledgerLines(wxid: string, limit = 5): string[] {
  const entries = readLedger(wxid, limit);
  if (entries.length === 0) return ["暂无积分明细。"];
  return [
    `最近积分明细（${entries.length} 条）：`,
    ...entries.map((entry) => {
      const delta = `${entry.delta > 0 ? "+" : ""}${entry.delta}`;
      const reason = entry.reason ? ` · ${entry.reason}` : "";
      return (
        `· ${formatLocalTime(entry.at, "monthday")} ${LEDGER_KIND_LABELS[entry.kind]} ${delta}` +
        `（余额 ${entry.balance}）${reason}`
      );
    }),
  ];
}

/**
 * 客户记录不存在时的兜底。
 *
 * 正常路径上 gateway 启动会把权限表里的客户同步进客户表；这里仍要兜底：
 * 客户表被删 / 迁移后第一次收到消息就报「余额 undefined」是不可接受的。
 * 新建记录给 **0 分**（不白送），并保留一句备注便于排查。
 */
function ensureCustomer(wxid: string, segment: CrmSegment): CrmCustomer {
  const existing = findCustomer(wxid);
  if (existing) {
    // 客户类型以权限表为准（role 就是 segment）：不一致时以本次消息为准修正
    if (existing.segment !== segment) return upsertCustomer({ wxid, segment });
    return existing;
  }
  return upsertCustomer({ wxid, segment, points: 0, note: "由消息应答自动建档" });
}

export interface CustomerReplyInput {
  text: string;
  wxid: string;
  segment: CrmSegment;
  /** 测试注入时钟 */
  now?: number;
}

/** 应答函数：返回要发回去的文本；`null` = 被限流 / 无需回复 */
export type CustomerResponder = (input: CustomerReplyInput) => string | null;

/**
 * 创建客户应答器（限流状态在进程内存里，按 wxid 分开记）。
 *
 * 不落盘：限流只是「别刷屏」，重启后重置不影响业务；持久化反而会让
 * 客户升级 / 换机器后莫名 10 秒收不到回复。
 */
export function createCustomerResponder(now: () => number = Date.now): CustomerResponder {
  const buckets = new Map<string, { message?: number; command?: number }>();

  return (input) => {
    const at = input.now ?? now();
    const command = isCustomerCommand(input.text);
    const bucket = command ? "command" : "message";
    const cooldown = command ? CUSTOMER_COMMAND_COOLDOWN_MS : CUSTOMER_MESSAGE_COOLDOWN_MS;

    const state = buckets.get(input.wxid) ?? {};
    const previous = state[bucket];
    if (previous !== undefined && at - previous < cooldown) return null;
    state[bucket] = at;
    buckets.set(input.wxid, state);

    const customer = ensureCustomer(input.wxid, input.segment);
    const points = customer.points;

    if (!command) return balanceReply(points);

    const name = input.text
      .trim()
      .replace(/^／/, "/")
      .slice(1)
      .split(/\s+/)[0]
      .toLowerCase();

    if (name === "jf") return balanceReply(points);

    if (name === "jfmx") {
      return [
        `您的当前积分余额为${points}分。`,
        "",
        ...ledgerLines(input.wxid),
        "",
        `每成功接收1条交易信息扣除${tradePointCost()}分，余额归0后停止推送。`,
        "输入/jf 查询余额，输入/s 暂停或开启接收，如需充值请联系客服。",
      ].join("\n");
    }

    if (name === "s") {
      const nextStatus = customer.status === "active" ? "paused" : "active";
      const updated = upsertCustomer({ wxid: input.wxid, segment: input.segment, status: nextStatus });
      if (nextStatus === "paused") {
        return (
          "✓ 已暂停接收交易信息（暂停期间不会扣除积分）。" +
          `当前积分余额 ${updated.points} 分。发送 /s 可恢复接收。`
        );
      }
      return (
        "✓ 已恢复接收交易信息。" +
        `当前积分余额 ${updated.points} 分。` +
        (updated.points <= 0 ? "余额为 0，充值后才会恢复推送。" : "")
      );
    }

    // 未知命令按普通消息处理：客户只该看到积分说明，不该看到「未知命令」这种终端话术
    return balanceReply(points);
  };
}
