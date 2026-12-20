import {
  loadCustomers,
  type CrmCustomer,
} from "./store";
import { notifyCustomers, type NotifyInput, type NotifyResult } from "./notify";

/**
 * 管理员手动通知：`/tzs` 群发、`/tz <客户> <内容>` 单发。
 *
 * 两个命令都走 `notifyCustomers`（`kind=notice`，不扣积分），投递与重试由 gateway
 * 出站队列负责；本模块只解决两件运营上最容易出错的事：
 * - **找对人**：支持 wxid、备注名、唯一子串（`two` → `the two`），歧义时列出候选而不是乱发；
 * - **说清结果**：发了几位、跳过了谁（已暂停 / 积分不足）、内容是什么 —— 群发不可撤回，
 *   执行者必须看到自己发了什么。
 */

export type NotifySender = (input: NotifyInput) => Promise<NotifyResult>;

export interface AnnounceOutcome {
  ok: boolean;
  queued: number;
  /** 直接可展示给管理员的一句话（可能多行） */
  message: string;
}

export interface TargetResolution {
  ok: boolean;
  customer?: CrmCustomer;
  error?: string;
}

function shortId(wxid: string): string {
  return wxid.length <= 8 ? wxid : `…${wxid.slice(-6)}`;
}

function label(customer: CrmCustomer): string {
  return `${customer.name ? `${customer.name} ` : ""}${shortId(customer.wxid)}`;
}

/** 预览：群发回执里要能看出「到底发了什么」，但不能把整段长文再抄一遍 */
function preview(text: string, max = 40): string {
  const flat = text.replace(/\s+/g, " ").trim();
  return flat.length > max ? `${flat.slice(0, max)}…` : flat;
}

function formatSkipped(skipped: NotifyResult["skipped"]): string {
  const shown = skipped
    .slice(0, 5)
    .map((item) => `${shortId(item.wxid)}（${item.reason}）`)
    .join("、");
  return skipped.length > 5 ? `${shown} 等 ${skipped.length} 位` : shown;
}

/**
 * 按 wxid / 备注名 / wxid 尾号找客户。
 *
 * 只在**唯一命中**时才发送：备注名重复（例如两个客户都叫「老王」）时返回候选列表，
 * 让管理员改用 wxid —— 群发发错人可以道歉，单发发错人就是事故。
 */
export function resolveCustomerTarget(query: string): TargetResolution {
  const raw = query.trim();
  if (!raw) return { ok: false, error: "请给出客户微信 ID 或备注名" };
  const customers = loadCustomers();

  const byWxid = customers.find((customer) => customer.wxid === raw);
  if (byWxid) return { ok: true, customer: byWxid };

  const lower = raw.toLowerCase();
  const byName = customers.filter(
    (customer) => (customer.name ?? "").trim().toLowerCase() === lower,
  );
  if (byName.length === 1) return { ok: true, customer: byName[0] };
  if (byName.length > 1) {
    return {
      ok: false,
      error:
        `「${raw}」匹配到 ${byName.length} 位客户，请用 wxid 指定：` +
        byName.map((customer) => `${customer.name ?? ""} ${customer.wxid}`).join("、"),
    };
  }

  // 唯一子串：`two` 能命中「the two」这种备注；命中多个就不猜
  const partial = customers.filter((customer) =>
    (customer.name ?? "").toLowerCase().includes(lower),
  );
  if (partial.length === 1) return { ok: true, customer: partial[0] };
  if (partial.length > 1) {
    return {
      ok: false,
      error:
        `「${raw}」匹配到 ${partial.length} 位客户，请用 wxid 指定：` +
        partial
          .slice(0, 5)
          .map((customer) => `${customer.name ?? ""} ${customer.wxid}`)
          .join("、"),
    };
  }

  // wxid 尾号（至少 6 位，避免「打两个字符就发出去了」）
  if (lower.length >= 6) {
    const bySuffix = customers.filter((customer) => customer.wxid.toLowerCase().endsWith(lower));
    if (bySuffix.length === 1) return { ok: true, customer: bySuffix[0] };
  }

  return { ok: false, error: `找不到客户「${raw}」（可用备注名或 wxid）` };
}

/**
 * `/tzs <内容>`：群发全部**正常**客户（已暂停的不发，否则暂停就没意义）。
 */
export async function broadcastAnnouncement(
  text: string,
  send: NotifySender = notifyCustomers,
): Promise<AnnounceOutcome> {
  const body = text.trim();
  if (!body) {
    return { ok: false, queued: 0, message: "用法：/tzs <内容>（群发全部正常客户）" };
  }
  const active = loadCustomers().filter((customer) => customer.status === "active").length;
  if (active === 0) {
    return {
      ok: false,
      queued: 0,
      message: "✗ 没有可发送的客户（名单为空，或全部客户都已暂停接收）",
    };
  }

  const result = await send({ text: body, all: true, kind: "notice" });
  const lines: string[] = [];
  if (result.ok) {
    lines.push(`✓ 群发已提交投递：${result.queued} 位客户`, `内容：${preview(body)}`);
  } else {
    lines.push(`✗ 群发失败：${result.error ?? "未知原因"}`);
  }
  if (result.skipped.length > 0) {
    lines.push(`跳过 ${result.skipped.length} 位：${formatSkipped(result.skipped)}`);
  }
  return { ok: result.ok, queued: result.queued, message: lines.join("\n") };
}

/**
 * `/tz <客户> <内容>`：单发。
 *
 * 允许发给**已暂停**的客户：暂停是「别给我推交易信息」，不等于拒绝客服消息 ——
 * 「你已暂停，充值后继续」这类话恰恰要发得出去。回执里会标注该状态。
 */
export async function sendToCustomer(
  query: string,
  text: string,
  send: NotifySender = notifyCustomers,
): Promise<AnnounceOutcome> {
  const body = text.trim();
  if (!query.trim() || !body) {
    return {
      ok: false,
      queued: 0,
      message: "用法：/tz <客户微信ID或备注名> <内容>",
    };
  }

  const target = resolveCustomerTarget(query);
  if (!target.ok || !target.customer) {
    return { ok: false, queued: 0, message: `✗ ${target.error ?? "找不到客户"}` };
  }
  const customer = target.customer;

  const result = await send({
    text: body,
    wxid: customer.wxid,
    kind: "notice",
    includePaused: true,
  });
  if (!result.ok) {
    const reason =
      result.skipped.length > 0
        ? `：${formatSkipped(result.skipped)}`
        : "";
    return { ok: false, queued: 0, message: `✗ 发送失败${reason || `：${result.error ?? "未知原因"}`}` };
  }

  const pausedNote =
    customer.status === "active" ? "" : "（该客户已暂停接收交易信息，本消息仍按指令发送）";
  return {
    ok: true,
    queued: result.queued,
    message: [
      `✓ 已提交投递：${label(customer)}${pausedNote}`,
      `内容：${preview(body)}`,
    ].join("\n"),
  };
}
