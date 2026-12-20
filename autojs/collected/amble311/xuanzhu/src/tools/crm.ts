import { spawnSync } from "child_process";
import {
  fetchQrCode,
  fetchQrStatus,
  ILINK_BASE_URL,
  type QrStatus,
} from "../gateway/weixin/client";
import {
  loadUsers,
  migrateScopedUsers,
  removeUser,
  upsertUser,
} from "../gateway/weixin/permissions";
import {
  loadAccounts,
  pruneAccountsOfUser,
  removeAccount,
  saveAccount,
} from "../gateway/weixin/paths";
import {
  BIND_TTL_MS,
  CRM_SEGMENTS,
  CRM_SEGMENT_LABELS,
  CRM_STATUS_LABELS,
  adjustPoints,
  crmStats,
  findCustomer,
  findPendingBind,
  loadCustomers,
  readLedger,
  removeCustomer,
  removePendingBind,
  savePendingBind,
  setPoints,
  upsertCustomer,
  type CrmCustomer,
  type CrmSegment,
  type CrmStatus,
  type PendingBind,
} from "../crm/store";
import { describeNotifyResult, notifyCustomers } from "../crm/notify";
import type { ToolDefinition, ToolResult } from "./types";

/**
 * 客户管理模式的工具（`crm_*`）。
 *
 * 只在 `crm` 模式下下发：普通会话、A 股、BTC 会话都不该看到客户名单与积分余额。
 * 工具是客户表的**唯一推荐入口** —— 提示词里明确要求不要手改 `customers.json`，
 * 因为手改会绕开积分校验与流水（余额一旦没有流水就无法对账）。
 */

function isSegment(value: unknown): value is CrmSegment {
  return value === "a" || value === "btc";
}

function formatCustomer(customer: CrmCustomer): string {
  const name = customer.name ? `${customer.name} ` : "";
  const status = customer.status === "paused" ? ` · ${CRM_STATUS_LABELS.paused}` : "";
  const last = customer.lastPushAt
    ? ` · 最近推送 ${customer.lastPushAt.slice(0, 16).replace("T", " ")}`
    : "";
  return (
    `- ${name}${customer.wxid} · ${CRM_SEGMENT_LABELS[customer.segment]} · ` +
    `积分 ${customer.points}（累计消耗 ${customer.totalConsumed}）${status}${last}` +
    (customer.note ? `\n  备注：${customer.note}` : "")
  );
}

function readString(value: unknown): string | undefined {
  return typeof value === "string" && value.trim() ? value.trim() : undefined;
}

export const crmListTool: ToolDefinition = {
  name: "crm_list",
  modes: ["crm"],
  description:
    "列出客户数据表（含积分余额、累计消耗、暂停状态）。可按 A股/BTC 客户筛选。" +
    "余额为 0 的客户不会收到交易推送。",
  parameters: {
    type: "object",
    properties: {
      segment: {
        type: "string",
        enum: CRM_SEGMENTS,
        description: "只列某一类客户：a = A股客户、btc = BTC客户；省略 = 全部",
      },
      status: {
        type: "string",
        enum: ["active", "paused"],
        description: "只列正常 / 已暂停的客户；省略 = 全部",
      },
      limit: { type: "number", description: "最多返回多少位（默认 50）" },
    },
    required: [],
  },
  async execute(args): Promise<ToolResult> {
    const limit = typeof args.limit === "number" && args.limit > 0 ? Math.floor(args.limit) : 50;
    const segment = isSegment(args.segment) ? args.segment : undefined;
    const status = args.status === "active" || args.status === "paused" ? (args.status as CrmStatus) : undefined;
    const customers = loadCustomers()
      .filter((customer) => (segment ? customer.segment === segment : true))
      .filter((customer) => (status ? customer.status === status : true));

    const stats = crmStats();
    const header =
      `客户 ${stats.total} 位（A股 ${stats.bySegment.a} / BTC ${stats.bySegment.btc}）· ` +
      `正常 ${stats.active} · 暂停 ${stats.paused} · 余额为 0 的 ${stats.zeroBalance} 位`;
    if (customers.length === 0) {
      return {
        ok: true,
        content: `${header}\n（当前筛选条件下没有客户；用 crm_add 添加）`,
        summary: "没有客户",
      };
    }
    const shown = customers.slice(0, limit);
    return {
      ok: true,
      content:
        `${header}\n\n` +
        shown.map(formatCustomer).join("\n") +
        (customers.length > shown.length ? `\n…… 另有 ${customers.length - shown.length} 位未显示` : ""),
      summary: `${customers.length} 位客户`,
    };
  },
};

export const crmAddTool: ToolDefinition = {
  name: "crm_add",
  modes: ["crm"],
  description:
    "新增客户（微信 ID + 客户类型 + 初始积分）。同时写入微信权限表，使其能收到对应成交推送。" +
    "同一 wxid 已存在时按传入字段更新（不会重置余额，除非显式给 points）。",
  parameters: {
    type: "object",
    properties: {
      wxid: { type: "string", description: "微信用户 ID（对方给 bot 发一条消息后，gateway 日志里能看到）" },
      segment: { type: "string", enum: CRM_SEGMENTS, description: "a = A股客户、btc = BTC客户" },
      name: { type: "string", description: "备注名（可选）" },
      points: { type: "number", description: "初始积分；省略时用默认值（20）" },
      note: { type: "string", description: "备注（可选）" },
    },
    required: ["wxid", "segment"],
  },
  async execute(args): Promise<ToolResult> {
    const wxid = readString(args.wxid);
    if (!wxid) return { ok: false, content: "错误：wxid 不能为空。" };
    if (!isSegment(args.segment)) {
      return { ok: false, content: "错误：segment 必须是 a（A股客户）或 btc（BTC客户）。" };
    }
    const name = readString(args.name);
    const note = readString(args.note);
    const points = typeof args.points === "number" ? Math.max(0, Math.floor(args.points)) : undefined;

    const existed = Boolean(findCustomer(wxid));
    // 顺序：先写权限（决定能不能收推送），再写客户表（决定扣多少分）
    saveCustomerPermission({ wxid, name, role: args.segment, note });
    const customer = upsertCustomer({ wxid, name, segment: args.segment, note, points });
    return {
      ok: true,
      content:
        `${existed ? "已更新" : "已新增"}客户：${formatCustomer(customer)}\n` +
        `权限表已同步为「${CRM_SEGMENT_LABELS[customer.segment]}」，可接收该类成交推送。`,
      summary: `${existed ? "更新" : "新增"} ${customer.wxid} 积分 ${customer.points}`,
    };
  },
};

export const crmUpdateTool: ToolDefinition = {
  name: "crm_update",
  modes: ["crm"],
  description:
    "修改客户资料：备注名 / 状态（active 正常、paused 暂停推送）/ 客户类型 / 备注。" +
    "暂停后不再收到交易推送，恢复用 status=active。改类型会同步微信权限角色。",
  parameters: {
    type: "object",
    properties: {
      wxid: { type: "string", description: "客户微信 ID" },
      name: { type: "string", description: "备注名" },
      status: { type: "string", enum: ["active", "paused"], description: "active 恢复 / paused 暂停" },
      segment: { type: "string", enum: CRM_SEGMENTS, description: "改客户类型（会同步权限角色）" },
      note: { type: "string", description: "备注" },
    },
    required: ["wxid"],
  },
  async execute(args): Promise<ToolResult> {
    const wxid = readString(args.wxid);
    if (!wxid) return { ok: false, content: "错误：wxid 不能为空。" };
    const current = findCustomer(wxid);
    if (!current) return { ok: false, content: `错误：客户不存在：${wxid}（先 crm_add）` };
    if (args.segment !== undefined && !isSegment(args.segment)) {
      return { ok: false, content: "错误：segment 必须是 a 或 btc。" };
    }
    if (args.status !== undefined && args.status !== "active" && args.status !== "paused") {
      return { ok: false, content: "错误：status 必须是 active 或 paused。" };
    }

    const segment = isSegment(args.segment) ? args.segment : current.segment;
    const status = args.status === "active" || args.status === "paused" ? (args.status as CrmStatus) : current.status;
    const customer = upsertCustomer({
      wxid,
      segment,
      name: args.name !== undefined ? readString(args.name) ?? "" : undefined,
      note: args.note !== undefined ? readString(args.note) ?? "" : undefined,
      status,
    });
    if (segment !== current.segment) {
      saveCustomerPermission({ wxid, name: customer.name, role: segment, note: customer.note });
    }
    return { ok: true, content: `已更新：${formatCustomer(customer)}`, summary: `更新 ${wxid}` };
  },
};

export const crmPointsTool: ToolDefinition = {
  name: "crm_points",
  modes: ["crm"],
  description:
    "管理客户积分：add 充值（正数）、set 设定余额、consume 手动扣分（不得把余额扣成负数）。" +
    "每次变动都写积分流水。交易信息按条自动扣分（默认 1 分/条），送达后才扣。",
  parameters: {
    type: "object",
    properties: {
      wxid: { type: "string", description: "客户微信 ID" },
      action: { type: "string", enum: ["add", "set", "consume"], description: "充值 / 设定 / 扣分" },
      amount: { type: "number", description: "积分数量（正整数）" },
      note: { type: "string", description: "流水备注（可选）" },
    },
    required: ["wxid", "action", "amount"],
  },
  async execute(args): Promise<ToolResult> {
    const wxid = readString(args.wxid);
    if (!wxid) return { ok: false, content: "错误：wxid 不能为空。" };
    const amount = typeof args.amount === "number" ? Math.floor(args.amount) : NaN;
    if (!Number.isFinite(amount) || amount <= 0) {
      return { ok: false, content: "错误：amount 必须是正整数。" };
    }
    const note = readString(args.note);
    const action = args.action;
    if (action !== "add" && action !== "set" && action !== "consume") {
      return { ok: false, content: "错误：action 必须是 add / set / consume。" };
    }

    const result =
      action === "set"
        ? setPoints(wxid, amount, note ?? "手动设定余额")
        : adjustPoints(
            wxid,
            action === "add" ? amount : -amount,
            note ?? (action === "add" ? "充值" : "手动扣分"),
          );
    if (!result.ok || !result.customer) {
      return { ok: false, content: `错误：${result.error ?? "积分调整失败"}` };
    }
    const customer = result.customer;
    return {
      ok: true,
      content:
        `已${action === "add" ? "充值" : action === "set" ? "设定" : "扣减"} ${amount} 分：` +
        `${formatCustomer(customer)}` +
        (customer.points <= 0 ? "\n注意：余额已为 0，该客户将不再收到交易推送。" : ""),
      summary: `${wxid} 积分 → ${customer.points}`,
    };
  },
};

export const crmNotifyTool: ToolDefinition = {
  name: "crm_notify",
  description:
    "给客户发微信通知（经 gateway 出站队列投递，送达与重试由它负责）。" +
    "kind=trade 表示交易信息，送达后按条扣积分；kind=notice 为普通通知，不扣分。" +
    "余额为 0 或已暂停的客户不会收到交易信息。",
  modes: ["crm"],
  parameters: {
    type: "object",
    properties: {
      wxid: { type: "string", description: "只发给这一位客户（与 segment 二选一）" },
      segment: { type: "string", enum: CRM_SEGMENTS, description: "发给某一类全部正常客户" },
      text: { type: "string", description: "消息正文（纯文本）" },
      kind: {
        type: "string",
        enum: ["notice", "trade"],
        description: "notice = 普通通知（不扣分，默认）；trade = 交易信息（送达后扣分）",
      },
    },
    required: ["text"],
  },
  async execute(args): Promise<ToolResult> {
    const text = readString(args.text);
    if (!text) return { ok: false, content: "错误：text 不能为空。" };
    const wxid = readString(args.wxid);
    const segment = isSegment(args.segment) ? args.segment : undefined;
    if (!wxid && !segment) {
      return { ok: false, content: "错误：必须指定 wxid（单个客户）或 segment（一类客户）。" };
    }
    if (args.kind !== undefined && args.kind !== "notice" && args.kind !== "trade") {
      return { ok: false, content: "错误：kind 必须是 notice 或 trade。" };
    }
    const result = await notifyCustomers({
      text,
      wxid,
      segment,
      kind: args.kind === "trade" ? "trade" : "notice",
    });
    return {
      ok: result.ok,
      content: describeNotifyResult(result, segment),
      summary: result.ok ? `已排队 ${result.queued} 条` : (result.error ?? "发送失败"),
    };
  },
};

export const crmLedgerTool: ToolDefinition = {
  name: "crm_ledger",
  modes: ["crm"],
  description: "查看积分流水（充值 / 消耗 / 调整，含变动后余额）。用于对账与解释「积分怎么少了」。",
  parameters: {
    type: "object",
    properties: {
      wxid: { type: "string", description: "只看这一位客户；省略 = 全部客户" },
      limit: { type: "number", description: "最近多少条（默认 20，最多 200）" },
    },
    required: [],
  },
  async execute(args): Promise<ToolResult> {
    const wxid = readString(args.wxid);
    const limit =
      typeof args.limit === "number" && args.limit > 0 ? Math.min(200, Math.floor(args.limit)) : 20;
    const entries = readLedger(wxid, limit);
    if (entries.length === 0) {
      return { ok: true, content: "（没有积分流水）", summary: "无流水" };
    }
    const kindLabel: Record<string, string> = {
      init: "初始",
      topup: "充值",
      consume: "消耗",
      adjust: "调整",
    };
    return {
      ok: true,
      content:
        `最近 ${entries.length} 条积分流水：\n` +
        entries
          .map(
            (entry) =>
              `${entry.at.slice(0, 16).replace("T", " ")} ${entry.wxid} ` +
              `${kindLabel[entry.kind] ?? entry.kind} ${entry.delta >= 0 ? "+" : ""}${entry.delta} ` +
              `→ ${entry.balance}` +
              (entry.reason ? `（${entry.reason}）` : ""),
          )
          .join("\n"),
      summary: `${entries.length} 条流水`,
    };
  },
};

/** 客户管理模式的工具集（`AgentMode.tools`） */
export const crmTools: ToolDefinition[] = [
  crmListTool,
  crmAddTool,
  crmUpdateTool,
  crmPointsTool,
  crmNotifyTool,
  crmLedgerTool,
];

/**
 * 把客户身份写入微信权限表。
 *
 * 两个容易被忽略的点：
 * - **沿用原来的生效范围**（`accountId`）：客户若是「仅某个 bot 账号生效」，
 *   重新 add 时不能悄悄再插一条通配权限 —— 那会让他在别的账号下也收到推送；
 * - 未传 `name` / `note` 时保留原值：改类型不该把备注名清掉。
 */
export function saveCustomerPermission(input: {
  wxid: string;
  name?: string;
  role: CrmSegment;
  note?: string;
}): void {
  const wxid = input.wxid.trim();
  if (!wxid) return;
  const existing = loadUsers().filter((user) => user.wxid === wxid);
  if (existing.length === 0) {
    upsertUser({ wxid, name: input.name, role: input.role, note: input.note });
    return;
  }
  for (const entry of existing) {
    upsertUser({
      wxid: entry.wxid,
      name: input.name ?? entry.name,
      role: input.role,
      accountId: entry.accountId,
      note: input.note ?? entry.note,
    });
  }
}

export const DEFAULT_NEW_CUSTOMER_POINTS = 50;
export const NEW_CUSTOMER_USAGE =
  "用法：/new <a|btc> [备注名] [初始积分]（初始积分默认 50；例：/new a 张三）";

export interface ParsedNewCustomer {
  ok: boolean;
  segment?: CrmSegment;
  name?: string;
  points?: number;
  message?: string;
}

function parseSegmentToken(raw: string): CrmSegment | undefined {
  const value = raw.trim().toLowerCase();
  if (value === "a" || value === "a股" || value === "a股客户") return "a";
  if (value === "btc" || value === "btc客户") return "btc";
  return undefined;
}

/** 解析 `/new <a|btc> [备注名] [初始积分]`（纯函数，便于单测） */
export function parseNewCustomerArgs(arg: string): ParsedNewCustomer {
  const tokens = arg.trim().split(/\s+/).filter(Boolean);
  if (tokens.length === 0) {
    return { ok: false, message: `✗ ${NEW_CUSTOMER_USAGE}` };
  }
  const segment = parseSegmentToken(tokens[0]!);
  if (!segment) {
    return {
      ok: false,
      message: `✗ 客户类型必须是 a（A股客户）或 btc（BTC客户）\n${NEW_CUSTOMER_USAGE}`,
    };
  }
  const rest = tokens.slice(1);
  let points = DEFAULT_NEW_CUSTOMER_POINTS;
  if (rest.length > 0 && /^[+-]?\d+$/.test(rest[rest.length - 1]!)) {
    const rawPoints = rest.pop()!;
    const parsed = Number(rawPoints);
    if (!Number.isFinite(parsed) || parsed < 0 || !Number.isInteger(parsed)) {
      return {
        ok: false,
        message: `✗ 初始积分必须是非负整数（收到 ${rawPoints}）\n${NEW_CUSTOMER_USAGE}`,
      };
    }
    points = parsed;
  }
  const name = rest.join(" ").trim() || undefined;
  return { ok: true, segment, name, points };
}

export interface CustomerBindStart {
  ok: boolean;
  message: string;
  qrcode?: string;
  url?: string;
  /** 终端用 ANSI 二维码（qrencode 未安装时为空串） */
  qrAnsi?: string;
  /** 纯文本二维码（无图片能力时的降级文案；qrencode 未安装时为空串） */
  qrPlain?: string;
  /** PNG 二维码图片字节（微信频道发图片用；qrencode 未安装时为 undefined） */
  qrPng?: Buffer;
  segment?: CrmSegment;
  name?: string;
  points?: number;
  pending?: PendingBind;
}

function renderQr(content: string, ansiMode: boolean): string {
  if (!content) return "";
  const result = spawnSync(
    "qrencode",
    ["-t", ansiMode ? "ANSIUTF8" : "UTF8", "-m", "1", content],
    { encoding: "utf8" },
  );
  return result.status === 0 && result.stdout?.trim() ? result.stdout.trimEnd() : "";
}

/** 用 qrencode 生成 PNG 字节（输出到 stdout；`-o -`） */
function renderQrPng(content: string): Buffer | undefined {
  if (!content) return undefined;
  const result = spawnSync(
    "qrencode",
    ["-t", "PNG", "-m", "2", "-s", "6", "-o", "-", content],
    { encoding: "buffer", maxBuffer: 2 * 1024 * 1024 },
  );
  if (result.status !== 0 || !result.stdout) return undefined;
  const buffer = Buffer.isBuffer(result.stdout) ? result.stdout : Buffer.from(result.stdout);
  return buffer.length > 0 ? buffer : undefined;
}

/**
 * crm 模式 `/new` 命令：创建待绑定客户并返回绑定二维码（TUI 与 gateway 共用）。
 *
 * 用法：`/new <a|btc> [备注名] [初始积分]`（初始积分默认 50）
 * - 不直接写客户表：先用 iLink `get_bot_qrcode` 生成二维码，把「类型 / 备注名 / 初始积分」
 *   写入待绑定表 `binds.json`；
 * - 等客户扫码确认（`get_qrcode_status` 返回 confirmed + ilink_user_id）后，
 *   `completeCustomerBind()` 才创建客户并同步微信权限表；
 * - 已存在客户 / 管理员账号的微信扫码会被拒绝，不改动原数据。
 */
export async function startCustomerBind(
  arg: string,
  deps: { fetchQr?: typeof fetchQrCode } = {},
): Promise<CustomerBindStart> {
  const parsed = parseNewCustomerArgs(arg);
  if (!parsed.ok || !parsed.segment || parsed.points === undefined) {
    return { ok: false, message: parsed.message ?? `✗ ${NEW_CUSTOMER_USAGE}` };
  }
  const fetchQr = deps.fetchQr ?? fetchQrCode;
  let qr: { qrcode: string; url: string };
  try {
    qr = await fetchQr();
  } catch (err) {
    return {
      ok: false,
      message: `✗ 获取绑定二维码失败：${err instanceof Error ? err.message : String(err)}`,
    };
  }
  if (!qr.qrcode) return { ok: false, message: "✗ 绑定接口没有返回二维码" };

  const now = Date.now();
  const pending: PendingBind = {
    qrcode: qr.qrcode,
    url: qr.url || undefined,
    segment: parsed.segment,
    name: parsed.name,
    points: parsed.points,
    createdAt: new Date(now).toISOString(),
    expiresAt: new Date(now + BIND_TTL_MS).toISOString(),
  };
  savePendingBind(pending);
  const content = qr.url || qr.qrcode;
  const message = [
    `✓ 已创建待绑定客户：${parsed.name ? `${parsed.name} ` : ""}` +
      `[${CRM_SEGMENT_LABELS[parsed.segment]}] 初始积分 ${parsed.points}`,
    qr.url ? `绑定链接：${qr.url}` : "",
    "请让客户用微信扫码完成绑定（等待中；二维码过期或超时会提示重新发起）。",
  ]
    .filter(Boolean)
    .join("\n");
  return {
    ok: true,
    message,
    qrcode: qr.qrcode,
    url: qr.url,
    qrAnsi: renderQr(content, true),
    qrPlain: renderQr(content, false),
    qrPng: renderQrPng(content),
    segment: parsed.segment,
    name: parsed.name,
    points: parsed.points,
    pending,
  };
}

export interface BindAccountCredentials {
  /** iLink 返回的 bot 账号 ID（`ilink_bot_id`，如 xxx@im.bot） */
  accountId?: string;
  /** iLink 返回的 bot token */
  token?: string;
  /** iLink 返回的 base_url */
  baseUrl?: string;
}

export interface BindCompleteOutcome {
  ok: boolean;
  message: string;
  customer?: CrmCustomer;
  accountId?: string;
}

/**
 * 客户扫码确认后正式建档：保存该微信的 bot 账号凭据 + 写客户表 + 同步微信权限表 +
 * 移除待绑定记录。
 *
 * 为什么必须保存 bot 账号：iLink 是「一个微信号扫码绑定一个 bot 账号（`account.userId`
 * 就是这个微信号）」；`/new` 用的就是登录二维码，扫码确认会返回新的 `accountId/token/
 * baseUrl`。之前只用了 `ilink_user_id` 写权限/客户表、丢弃了 bot 凭据，导致：
 * - 本地 `xzh wechat` 的账号数不变（只有管理员那一个）；
 * - 给该客户推送时只能拿管理员 bot 的 token 发，iLink 返回
 *   `ret=-2 prepare failed`（账号与微信号不匹配 / 从未建立会话）。
 * 所以一个客户 = 一个账号：保存新账号（同时清掉同一微信的旧账号并迁移 scoped 权限）。
 *
 * 幂等边界：
 * - 待绑定记录不存在 / 已过期 → 失败；
 * - 缺少 accountId/token / userId → 失败（无法建立推送通道）；
 * - 该微信已是客户 / 管理员 / 客户管理角色 → **拒绝**，不改动原数据（也不动账号）；
 * - 成功时写入待绑定表里的类型 / 备注名 / 初始积分（默认 50），并保存账号到 accounts.json。
 */
export function completeCustomerBind(
  qrcode: string,
  wxid: string,
  credentials: BindAccountCredentials = {},
): BindCompleteOutcome {
  const pending = findPendingBind(qrcode);
  if (!pending) return { ok: false, message: "✗ 绑定任务已失效或已完成，请重新发送 /new" };
  const id = wxid.trim();
  if (!id) {
    removePendingBind(qrcode);
    return { ok: false, message: "✗ 扫码已确认，但微信没有返回用户 ID（请重新 /new）" };
  }
  const accountId = credentials.accountId?.trim();
  const token = credentials.token?.trim();
  if (!accountId || !token) {
    removePendingBind(qrcode);
    return {
      ok: false,
      message:
        "✗ 扫码已确认，但微信没有返回 bot 账号凭据（accountId/token），无法建立推送通道（请重新 /new）",
    };
  }

  const existingUsers = loadUsers().filter((user) => user.wxid === id);
  if (existingUsers.some((user) => user.role === "admin" || user.role === "crm")) {
    removePendingBind(qrcode);
    return { ok: false, message: "✗ 该微信是管理员/客户管理账号，不能绑定为客户（未改动原数据）" };
  }
  const existing = findCustomer(id);
  let rebindMode: "new" | "rebuilt" | "attach" = "new";
  if (existing && existingUsers.length > 0) {
    // 客户记录和权限都在：只有「已经绑定过 bot 账号」才算重复绑定；
    // 若没有任何账号绑定到这个微信（旧版 /new 丢弃 bot 凭据的遗留），允许补绑账号。
    if (loadAccounts().some((account) => account.userId === id)) {
      removePendingBind(qrcode);
      return {
        ok: false,
        customer: existing,
        message:
          `✗ 该微信已是客户：${existing.name ? `${existing.name} ` : ""}${existing.wxid} ` +
          `[${CRM_SEGMENT_LABELS[existing.segment]}] 积分 ${existing.points}（未改动原数据）\n` +
          "如需重新绑定，请先删除该客户（xzh crm remove <wxid> 或让我删除客户）。",
      };
    }
    rebindMode = "attach";
  } else if (existing) {
    // existing 且权限表里已经没有这个人 = 孤立客户记录（例如旧版 xzh wechat 只删了权限表，
    // 或权限被手动移除）。此时允许按本次 /new 重新绑定，按新的类型/备注名/初始积分重建档案。
    rebindMode = "rebuilt";
  }

  // 同一微信号只保留一个 bot 绑定：先剪掉旧账号并迁移「仅该账号生效」的权限，再存新账号。
  for (const old of pruneAccountsOfUser(id, accountId)) {
    migrateScopedUsers(old.accountId, accountId);
  }
  saveAccount({
    accountId,
    token,
    baseUrl: credentials.baseUrl?.trim() || ILINK_BASE_URL,
    userId: id,
    label: pending.name,
    savedAt: new Date().toISOString(),
  });

  saveCustomerPermission({ wxid: id, name: pending.name, role: pending.segment });
  const customer = upsertCustomer({
    wxid: id,
    name: pending.name,
    segment: pending.segment,
    // 补绑账号场景保留原积分（余额是钱）；孤立重建场景按本次 /new 的初始积分重置。
    points: rebindMode === "attach" && existing ? existing.points : pending.points,
    status: rebindMode === "attach" && existing ? existing.status : "active",
  });
  removePendingBind(qrcode);
  return {
    ok: true,
    customer,
    accountId,
    message:
      `✓ 客户已${rebindMode === "rebuilt" ? "重新" : rebindMode === "attach" ? "补绑" : ""}绑定` +
      (rebindMode === "attach" ? "微信账号" : "") +
      `：${customer.name ? `${customer.name} ` : ""}${customer.wxid} ` +
      `[${CRM_SEGMENT_LABELS[customer.segment]}] 积分 ${customer.points}\n` +
      (rebindMode === "rebuilt" && existing
        ? `（原客户表记录积分 ${existing.points}，已按本次 /new 重建并重置为 ${customer.points}）\n`
        : "") +
      (rebindMode === "attach" && existing
        ? `（补绑 bot 账号，保留原有积分 ${existing.points}）\n`
        : "") +
      `已保存微信账号：${accountId}（网关会自动加载）\n` +
      `权限表已同步为「${CRM_SEGMENT_LABELS[customer.segment]}」，可接收该类成交推送。`,
  };
}

export type BindWaitOutcome =
  | { kind: "bound" | "error"; ok: boolean; message: string; customer?: CrmCustomer }
  | { kind: "expired" | "timeout"; ok: false; message: string };

export interface BindWaitDeps {
  fetchStatus?: typeof fetchQrStatus;
  sleep?: (ms: number) => Promise<void>;
  intervalMs?: number;
  timeoutMs?: number;
  onStatus?: (status: QrStatus) => void;
  isCancelled?: () => boolean;
}

/**
 * 等待客户扫码绑定：轮询 iLink `get_qrcode_status`，confirmed 后自动建档。
 *
 * 调用方通常异步调用（不阻塞界面 / 微信回复）：先展示二维码，本函数在后台等结果。
 * `expired` / 超时会移除待绑定记录；确认后由 `completeCustomerBind()` 落盘并返回回执。
 */
export async function waitForCustomerBind(
  qrcode: string,
  deps: BindWaitDeps = {},
): Promise<BindWaitOutcome> {
  const pending = findPendingBind(qrcode);
  if (!pending) {
    return { kind: "error", ok: false, message: "✗ 绑定任务已失效或已完成，请重新发送 /new" };
  }
  const fetchStatus = deps.fetchStatus ?? fetchQrStatus;
  const sleep =
    deps.sleep ??
    ((ms: number) =>
      new Promise<void>((resolve) => {
        const timer = setTimeout(resolve, ms);
        timer.unref?.();
      }));
  const intervalMs = deps.intervalMs ?? 1_000;
  const startedAt = Date.now();
  const pendingDeadline = Date.parse(pending.expiresAt);
  const timeoutDeadline = startedAt + (deps.timeoutMs ?? BIND_TTL_MS);
  const deadline = Math.min(
    Number.isFinite(pendingDeadline) ? pendingDeadline : timeoutDeadline,
    timeoutDeadline,
  );
  let baseUrl = ILINK_BASE_URL;
  let lastStatus: QrStatus | undefined;

  while (Date.now() < deadline) {
    if (deps.isCancelled?.()) {
      return { kind: "timeout", ok: false, message: "✗ 已停止等待客户绑定" };
    }
    await sleep(intervalMs);
    let status;
    try {
      status = await fetchStatus(qrcode, baseUrl);
    } catch {
      // 网络抖动：继续等，不因为一次超时中断绑定
      continue;
    }
    if (status.status !== lastStatus) {
      lastStatus = status.status;
      deps.onStatus?.(status.status);
    }
    if (status.status === "scaned_but_redirect" && status.redirectHost) {
      baseUrl = `https://${status.redirectHost}`;
      continue;
    }
    if (status.status === "expired") {
      removePendingBind(qrcode);
      return { kind: "expired", ok: false, message: "✗ 绑定二维码已过期，请重新发送 /new" };
    }
    if (status.status === "confirmed") {
      if (!status.userId) {
        removePendingBind(qrcode);
        return {
          kind: "error",
          ok: false,
          message: "✗ 扫码已确认，但微信没有返回用户 ID（请重新 /new）",
        };
      }
      const outcome = completeCustomerBind(qrcode, status.userId, {
        accountId: status.accountId,
        token: status.token,
        baseUrl: status.baseUrl || baseUrl,
      });
      return { kind: outcome.ok ? "bound" : "error", ...outcome };
    }
  }
  removePendingBind(qrcode);
  return { kind: "timeout", ok: false, message: "✗ 等待客户绑定超时，请重新发送 /new" };
}

/** CLI / 工具共用的删除入口：客户表 + 权限表 + 该微信绑定的 bot 账号一起删（否则会继续收到推送/账号悬空） */
export function deleteCustomer(wxid: string): boolean {
  const target = wxid.trim();
  if (!target) return false;
  // 同一个人可能挂在不同 bot 账号下（多条权限），逐条删干净
  const permissions = loadUsers().filter((user) => user.wxid === target);
  let removedPermission = false;
  for (const permission of permissions) {
    if (removeUser(permission.wxid, permission.accountId)) removedPermission = true;
  }
  // 账号 ≈ 用户：该微信号扫码绑定出的 bot 账号也随客户一起删除，否则账号列表残留、
  // 网关还会继续轮询一个已经没有权限的频道。
  let removedAccount = false;
  for (const account of loadAccounts().filter((item) => item.userId === target)) {
    if (removeAccount(account.accountId)) removedAccount = true;
  }
  const removedCustomer = removeCustomer(target);
  return removedPermission || removedAccount || removedCustomer;
}
