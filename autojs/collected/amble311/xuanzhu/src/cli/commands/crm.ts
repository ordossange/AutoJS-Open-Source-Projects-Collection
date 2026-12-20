import { ansi } from "../../utils/ansi";
import {
  CRM_SEGMENT_LABELS,
  CRM_STATUS_LABELS,
  DEFAULT_INITIAL_POINTS,
  DEFAULT_TRADE_POINT_COST,
  adjustPoints,
  crmStats,
  findCustomer,
  initialPoints,
  loadCustomers,
  readLedger,
  setPoints,
  syncCustomersFromRoles,
  tradePointCost,
  upsertCustomer,
  type CrmSegment,
  type CrmStatus,
} from "../../crm/store";
import { describeNotifyResult, notifyCustomers } from "../../crm/notify";
import { deleteCustomer, saveCustomerPermission } from "../../tools/crm";
import { getCrmHome } from "../../utils/paths";
import { loadUsers } from "../../gateway/weixin/permissions";

/** `xzh crm` 的子命令（不带子命令时由 `cli/index.ts` 直接进入模式本体） */
function line(text = ""): void {
  process.stdout.write(`${text}\n`);
}

/** `ansi.gray` 是转义串本身，不是函数；这里补一个「灰字 + 复位」的拼接helper */
function gray(text: string): string {
  return `${ansi.gray}${text}${ansi.reset}`;
}

function printUsage(): void {
  line("");
  line(`${ansi.bold}xzh crm${ansi.reset}  ${gray(`客户管理（工作目录 ${getCrmHome()}）`)}`);
  line("");
  line(`${gray("  xzh crm")}                              进入客户管理模式（对话式管理）`);
  line(`${gray("  xzh crm list [--segment a|btc]")}        列出客户与积分余额`);
  line(`${gray("  xzh crm add <wxid> --segment a|btc")}      新增客户（可带 --name / --points / --note）`);
  line(`${gray("  xzh crm points <wxid> +10|-1|=30")}        充值 / 扣分 / 设定余额`);
  line(`${gray("  xzh crm notify <wxid> <文本>")}            给一位客户发通知（--trade 记为交易信息）`);
  line(`${gray("  xzh crm notify --segment a <文本>")}       给一类客户群发通知`);
  line(`${gray("  xzh crm ledger [wxid]")}                   查看积分流水`);
  line(`${gray("  xzh crm remove <wxid> [--yes]")}            删除客户（同时移除微信权限）`);
  line(`${gray("  xzh crm sync")}                            把权限表里的 A股/BTC 客户同步进客户表`);
  line("");
  line(
    gray(
      `  积分规则：每成功接收 1 条交易信息扣 ${tradePointCost()} 分（默认 ${DEFAULT_TRADE_POINT_COST}），` +
        `归 0 后停止推送。新客户初始 ${initialPoints()} 分（默认 ${DEFAULT_INITIAL_POINTS}）。`,
    ),
  );
  line(gray("  通知经常驻 gateway 投递，需要先运行 xzh gateway 并登录微信。"));
  line("");
}

interface ParsedArgs {
  positional: string[];
  flags: Record<string, string | boolean>;
}

/** 只认「没有值」的布尔开关；其余 `--key value` 缺值才算 flag */
const BOOLEAN_FLAGS = new Set(["yes", "force", "all", "trade", "help", "dry-run"]);

/** 极简参数解析：`--key value` / `--flag`；未知长参数按 flag 处理 */
function parseArgs(args: string[]): ParsedArgs {
  const positional: string[] = [];
  const flags: Record<string, string | boolean> = {};
  for (let index = 0; index < args.length; index += 1) {
    const arg = args[index];
    if (arg.startsWith("--")) {
      const key = arg.slice(2);
      const next = args[index + 1];
      // 已知布尔开关不能吞掉后面的位置参数（如 `xzh crm remove <wxid> --yes`）
      if (!BOOLEAN_FLAGS.has(key) && next && !next.startsWith("--")) {
        flags[key] = next;
        index += 1;
      } else {
        flags[key] = true;
      }
      continue;
    }
    positional.push(arg);
  }
  return { positional, flags };
}

function segmentFlag(value: string | boolean | undefined): CrmSegment | undefined {
  if (value === "a" || value === "btc") return value;
  return undefined;
}

function statusText(status: CrmStatus): string {
  return status === "active"
    ? `${ansi.green}${CRM_STATUS_LABELS.active}${ansi.reset}`
    : `${ansi.yellow}${CRM_STATUS_LABELS.paused}${ansi.reset}`;
}

function listCommand(parsed: ParsedArgs): void {
  const segment = segmentFlag(parsed.flags.segment);
  const statusFilter =
    parsed.flags.status === "active" || parsed.flags.status === "paused"
      ? (parsed.flags.status as CrmStatus)
      : undefined;
  const customers = loadCustomers()
    .filter((customer) => (segment ? customer.segment === segment : true))
    .filter((customer) => (statusFilter ? customer.status === statusFilter : true));
  const stats = crmStats();

  line("");
  line(
    `${ansi.bold}客户 ${stats.total} 位${ansi.reset}` +
      `${ansi.gray}（A股 ${stats.bySegment.a} · BTC ${stats.bySegment.btc}；` +
      `正常 ${stats.active} · 暂停 ${stats.paused} · 余额为 0 的 ${stats.zeroBalance}）${ansi.reset}`,
  );
  if (customers.length === 0) {
    line(gray("  （没有客户；用 xzh crm add 添加，或 xzh crm sync 从权限表导入）"));
    return;
  }
  line("");
  line(
    `${gray("  积分")}  ${gray("累计消耗")}  ${gray("状态")}  ${gray("客户")}`,
  );
  for (const customer of customers) {
    const name = customer.name ? `${customer.name} ` : "";
    line(
      `  ${String(customer.points).padStart(4)}  ${String(customer.totalConsumed).padStart(8)}  ` +
        `${statusText(customer.status).padEnd(18)}  ${name}${customer.wxid} ` +
        `${gray(`[${CRM_SEGMENT_LABELS[customer.segment]}]${customer.note ? ` ${customer.note}` : ""}` +
          `${customer.lastPushAt ? ` · 最近推送 ${customer.lastPushAt.slice(0, 16).replace("T", " ")}` : ""}`)}${ansi.reset}`,
    );
  }
}

function addCommand(parsed: ParsedArgs): void {
  const wxid = parsed.positional[0]?.trim();
  if (!wxid) {
    line(`${ansi.red}用法：xzh crm add <wxid> --segment a|btc [--name 名字] [--points N]${ansi.reset}`);
    process.exitCode = 1;
    return;
  }
  const segment = segmentFlag(parsed.flags.segment);
  if (!segment) {
    line(`${ansi.red}必须用 --segment a|btc 指定客户类型${ansi.reset}`);
    process.exitCode = 1;
    return;
  }
  const name = typeof parsed.flags.name === "string" ? parsed.flags.name : undefined;
  const note = typeof parsed.flags.note === "string" ? parsed.flags.note : undefined;
  const points =
    typeof parsed.flags.points === "string" && parsed.flags.points.trim()
      ? Number(parsed.flags.points)
      : undefined;
  if (points !== undefined && (!Number.isFinite(points) || points < 0)) {
    line(`${ansi.red}--points 必须是非负整数${ansi.reset}`);
    process.exitCode = 1;
    return;
  }

  const existed = Boolean(findCustomer(wxid));
  saveCustomerPermission({ wxid, name, role: segment, note });
  const customer = upsertCustomer({ wxid, name, segment, note, points });
  line(
    `${ansi.green}✓ 已${existed ? "更新" : "新增"}客户${ansi.reset}：` +
      `${customer.name ? `${customer.name} ` : ""}${customer.wxid} ` +
      `${gray(`[${CRM_SEGMENT_LABELS[customer.segment]}]`)} ${ansi.reset}积分 ${customer.points}`,
  );
  line(gray("  权限表已同步；gateway 需重启才会用新名单（xzh gateway restart）。"));
}

/**
 * `points` 子命令：`+10` 充值、`-1` 扣分、`=30` 设定；也接受 add/set/consume 三个词。
 * 不提供「扣成负数」——余额不足直接报错，与 gateway 的扣分规则保持一致。
 */
function pointsCommand(parsed: ParsedArgs): void {
  const wxid = parsed.positional[0]?.trim();
  const raw = parsed.positional[1]?.trim();
  const rawAmount = parsed.positional[2]?.trim();
  if (!wxid || !raw) {
    line(`${ansi.red}用法：xzh crm points <wxid> +10|-1|=30${ansi.reset}`);
    process.exitCode = 1;
    return;
  }
  const note = typeof parsed.flags.note === "string" ? parsed.flags.note : undefined;

  let result;
  if (raw === "add" || raw === "consume" || raw === "set") {
    const amount = Number(rawAmount);
    if (!Number.isFinite(amount) || amount <= 0) {
      line(`${ansi.red}数量必须是正整数${ansi.reset}`);
      process.exitCode = 1;
      return;
    }
    result =
      raw === "set"
        ? setPoints(wxid, amount, note ?? "手动设定余额")
        : adjustPoints(wxid, raw === "add" ? amount : -amount, note ?? (raw === "add" ? "充值" : "手动扣分"));
  } else if (/^[+=-]/.test(raw)) {
    const amount = Number(raw.slice(1));
    if (!Number.isFinite(amount) || amount < 0) {
      line(`${ansi.red}用法：+10（充值）/ -1（扣分）/ =30（设定）${ansi.reset}`);
      process.exitCode = 1;
      return;
    }
    if (raw.startsWith("=")) {
      result = setPoints(wxid, amount, note ?? "手动设定余额");
    } else if (raw.startsWith("+")) {
      result = adjustPoints(wxid, amount, note ?? "充值");
    } else {
      result = adjustPoints(wxid, -amount, note ?? "手动扣分");
    }
  } else {
    line(`${ansi.red}用法：+10（充值）/ -1（扣分）/ =30（设定）${ansi.reset}`);
    process.exitCode = 1;
    return;
  }

  if (!result.ok || !result.customer) {
    line(`${ansi.red}✗ ${result.error ?? "积分调整失败"}${ansi.reset}`);
    process.exitCode = 1;
    return;
  }
  const customer = result.customer;
  line(
    `${ansi.green}✓ 积分已更新${ansi.reset}：${customer.wxid} 余额 ${customer.points}` +
      `${gray(`（累计消耗 ${customer.totalConsumed}）`)}`,
  );
  if (customer.points <= 0) {
    line(`${ansi.yellow}  余额为 0：该客户不会再收到交易推送；充值后自动恢复。${ansi.reset}`);
  }
}

async function notifyCommand(parsed: ParsedArgs): Promise<void> {
  const segment = segmentFlag(parsed.flags.segment);
  const wxid = segment ? undefined : parsed.positional[0]?.trim();
  const text = (segment ? parsed.positional : parsed.positional.slice(1)).join(" ").trim();
  if (!text || (!wxid && !segment)) {
    line(
      `${ansi.red}用法：xzh crm notify <wxid> <文本>｜xzh crm notify --segment a|btc <文本>${ansi.reset}`,
    );
    process.exitCode = 1;
    return;
  }
  const result = await notifyCustomers({
    text,
    wxid,
    segment,
    kind: parsed.flags.trade === true ? "trade" : "notice",
  });
  const description = describeNotifyResult(result, segment);
  line(`${result.ok ? ansi.green : ansi.red}${description}${ansi.reset}`);
  if (!result.ok) process.exitCode = 1;
}

function ledgerCommand(parsed: ParsedArgs): void {
  const wxid = parsed.positional[0]?.trim();
  const limitRaw = typeof parsed.flags.limit === "string" ? Number(parsed.flags.limit) : 20;
  const limit = Number.isFinite(limitRaw) && limitRaw > 0 ? Math.min(200, Math.floor(limitRaw)) : 20;
  const entries = readLedger(wxid || undefined, limit);
  line("");
  if (entries.length === 0) {
    line(gray("  （没有积分流水）"));
    return;
  }
  const kindLabel: Record<string, string> = { init: "初始", topup: "充值", consume: "消耗", adjust: "调整" };
  for (const entry of entries) {
    line(
      `${gray(entry.at.slice(0, 19).replace("T", " "))}  ${entry.wxid}  ` +
        `${kindLabel[entry.kind] ?? entry.kind} ${entry.delta >= 0 ? "+" : ""}${entry.delta} → ${entry.balance}` +
        `${entry.reason ? gray(`（${entry.reason}）`) : ""}${ansi.reset}`,
    );
  }
}

async function removeCommand(parsed: ParsedArgs): Promise<void> {
  const wxid = parsed.positional[0]?.trim();
  if (!wxid) {
    line(`${ansi.red}用法：xzh crm remove <wxid> [--yes]${ansi.reset}`);
    process.exitCode = 1;
    return;
  }
  if (parsed.flags.yes !== true) {
    const { promptConfirm } = await import("../prompt");
    const sure = await promptConfirm(
      `确认删除客户 ${wxid}？会同时移除微信权限（流水保留，可查）`,
      false,
    );
    if (!sure) {
      line(gray("  已取消"));
      return;
    }
  }
  const removed = deleteCustomer(wxid);
  line(removed ? `${ansi.green}✓ 已删除 ${wxid}${ansi.reset}` : `${ansi.yellow}未找到 ${wxid}${ansi.reset}`);
  if (!removed) process.exitCode = 1;
}

function syncCommand(): void {
  const seeds = loadUsers()
    .filter((user) => user.role === "a" || user.role === "btc")
    .map((user) => ({ wxid: user.wxid, name: user.name, role: user.role as CrmSegment, accountId: user.accountId }));
  const result = syncCustomersFromRoles(seeds);
  line(
    `${ansi.green}✓ 同步完成${ansi.reset}：新增 ${result.added} 位，更新 ${result.updated} 位` +
      `${gray("（已有客户的积分余额不会被重置）")}`,
  );
}

export async function crmCommand(args: string[]): Promise<void> {
  const parsed = parseArgs(args);
  const sub = (parsed.positional.shift() ?? "").toLowerCase();
  switch (sub) {
    case "":
    case "help":
    case "--help":
    case "-h":
      printUsage();
      return;
    case "list":
    case "ls":
      listCommand(parsed);
      return;
    case "add":
      addCommand(parsed);
      return;
    case "points":
    case "point":
      pointsCommand(parsed);
      return;
    case "notify":
    case "send":
      await notifyCommand(parsed);
      return;
    case "ledger":
    case "log":
      ledgerCommand(parsed);
      return;
    case "remove":
    case "rm":
      await removeCommand(parsed);
      return;
    case "sync":
      syncCommand();
      return;
    default:
      line(`${ansi.red}未知子命令：crm ${sub}${ansi.reset}`);
      printUsage();
      process.exitCode = 1;
  }
}
