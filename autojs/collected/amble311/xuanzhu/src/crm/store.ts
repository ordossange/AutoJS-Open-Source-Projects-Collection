import * as fs from "fs";
import * as path from "path";
import { getCrmHome } from "../utils/paths";

/**
 * 客户数据表（`<crm home>/customers.json`）。
 *
 * 为什么单独建表而不是继续往 `weixin/users.json` 里加字段：
 * - `users.json` 是**权限**（谁能说话、谁是管理员），生命周期跟着扫码与授权走；
 * - 客户表是**经营数据**（积分余额、累计消耗、暂停状态、备注），需要长期保留、
 *   需要按客户维度对账，改了还要能审计。两者混在一起后，「改个积分」就要重写权限文件。
 *
 * 两表的职责边界（重要）：
 * - 角色 / 能不能对话 → 仍以 `weixin/users.json` 为准；
 * - 积分 / 是否还能收交易推送 → 以本表为准；
 * - 客户身份（A 股 / BTC）两边保持一致：由 `syncCustomersFromRoles()` 与
 *   `upsertCustomer()` 负责投影，避免「权限表说是 A 股客户，客户表说是 BTC」。
 *
 * 文件权限 0600：里面有客户微信号与消费记录，和权限文件同级别。
 */
export type CrmSegment = "a" | "btc";
export type CrmStatus = "active" | "paused";

export const CRM_SEGMENTS: CrmSegment[] = ["a", "btc"];

export const CRM_SEGMENT_LABELS: Record<CrmSegment, string> = {
  a: "A股客户",
  btc: "BTC客户",
};

export const CRM_STATUS_LABELS: Record<CrmStatus, string> = {
  active: "正常",
  paused: "已暂停",
};

/** 客户记录（一行 = 一个微信客户，按 wxid 唯一） */
export interface CrmCustomer {
  /** 微信用户 ID（iLink 的 from_user_id），客户表主键 */
  wxid: string;
  /** 备注名，仅用于终端展示 */
  name?: string;
  /** 客户类型：A 股 / BTC（与权限表角色一一对应） */
  segment: CrmSegment;
  /** 生效的 bot 账号；留空表示所有账号 */
  accountId?: string;
  /**
   * 积分余额。
   *
   * 业务规则：每**成功接收**一条交易信息扣 1 分，归 0 后停止推送。
   * 余额不会变成负数（扣分前校验，见 `consumePoints`）。
   */
  points: number;
  /** 累计消耗积分（只增不减，用于对账） */
  totalConsumed: number;
  /** 累计充值积分（含初始赠送） */
  totalToppedUp: number;
  status: CrmStatus;
  note?: string;
  createdAt: string;
  updatedAt: string;
  /** 最近一次成功推送交易信息的时间 */
  lastPushAt?: string;
}

interface CustomersFile {
  version: 1;
  updatedAt: string;
  customers: CrmCustomer[];
}

/** 积分流水的一行（`ledger.jsonl`，追加写，永不改写） */
export interface CrmLedgerEntry {
  at: string;
  wxid: string;
  kind: "init" | "topup" | "consume" | "adjust";
  /** 变动值：充值为正、消耗为负、调整为实际差额 */
  delta: number;
  /** 变动后的余额 */
  balance: number;
  reason?: string;
}

export const DEFAULT_INITIAL_POINTS = 20;
export const DEFAULT_TRADE_POINT_COST = 1;

function envInt(name: string, fallback: number, min: number): number {
  const raw = Number(process.env[name]);
  return Number.isFinite(raw) && raw >= min ? Math.floor(raw) : fallback;
}

/** 新客户的初始积分（`XZH_CRM_INITIAL_POINTS`，默认 20） */
export function initialPoints(): number {
  return envInt("XZH_CRM_INITIAL_POINTS", DEFAULT_INITIAL_POINTS, 0);
}

/**
 * 一条交易信息消耗的积分（`XZH_CRM_TRADE_COST`，默认 1）。
 *
 * 允许设为 0（只记录、不扣分），用于「先看结算是否正确再开计费」的灰度场景。
 */
export function tradePointCost(): number {
  return envInt("XZH_CRM_TRADE_COST", DEFAULT_TRADE_POINT_COST, 0);
}

export function crmCustomersFile(home = getCrmHome()): string {
  return path.join(home, "customers.json");
}

export function crmLedgerFile(home = getCrmHome()): string {
  return path.join(home, "ledger.jsonl");
}

function readJson<T>(file: string): T | null {
  try {
    return JSON.parse(fs.readFileSync(file, "utf8")) as T;
  } catch {
    return null;
  }
}

function normalizeCustomer(raw: unknown): CrmCustomer | null {
  if (!raw || typeof raw !== "object") return null;
  const item = raw as Record<string, unknown>;
  const wxid = typeof item.wxid === "string" ? item.wxid.trim() : "";
  if (!wxid) return null;
  const segment: CrmSegment = item.segment === "btc" ? "btc" : "a";
  const points = Number(item.points);
  const totalConsumed = Number(item.totalConsumed);
  const totalToppedUp = Number(item.totalToppedUp);
  const now = new Date().toISOString();
  return {
    wxid,
    name: typeof item.name === "string" && item.name.trim() ? item.name.trim() : undefined,
    segment,
    accountId:
      typeof item.accountId === "string" && item.accountId.trim()
        ? item.accountId.trim()
        : undefined,
    // 负数没有业务含义；历史脏数据按 0 处理，而不是让推送直接停掉
    points: Number.isFinite(points) && points > 0 ? Math.floor(points) : 0,
    totalConsumed: Number.isFinite(totalConsumed) && totalConsumed > 0 ? Math.floor(totalConsumed) : 0,
    totalToppedUp:
      Number.isFinite(totalToppedUp) && totalToppedUp > 0 ? Math.floor(totalToppedUp) : 0,
    status: item.status === "paused" ? "paused" : "active",
    note: typeof item.note === "string" && item.note.trim() ? item.note.trim() : undefined,
    createdAt: typeof item.createdAt === "string" ? item.createdAt : now,
    updatedAt: typeof item.updatedAt === "string" ? item.updatedAt : now,
    lastPushAt: typeof item.lastPushAt === "string" ? item.lastPushAt : undefined,
  };
}

export function loadCustomers(home = getCrmHome()): CrmCustomer[] {
  const data = readJson<CustomersFile>(crmCustomersFile(home));
  if (!data || !Array.isArray(data.customers)) return [];
  const seen = new Set<string>();
  const result: CrmCustomer[] = [];
  for (const raw of data.customers) {
    const customer = normalizeCustomer(raw);
    if (!customer || seen.has(customer.wxid)) continue;
    seen.add(customer.wxid);
    result.push(customer);
  }
  return result;
}

function writeCustomers(customers: CrmCustomer[], home: string): void {
  const file = crmCustomersFile(home);
  fs.mkdirSync(path.dirname(file), { recursive: true, mode: 0o700 });
  const payload: CustomersFile = {
    version: 1,
    updatedAt: new Date().toISOString(),
    customers,
  };
  const tmp = `${file}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(payload, null, 2)}\n`, {
    encoding: "utf8",
    mode: 0o600,
  });
  fs.renameSync(tmp, file);
}

/** 极短等待（同步）；用于抢写锁，不引入异步，避免调用方被迫改成 async */
function sleepSync(ms: number): void {
  try {
    Atomics.wait(new Int32Array(new SharedArrayBuffer(4)), 0, 0, ms);
  } catch {
    const until = Date.now() + ms;
    while (Date.now() < until) {
      // 退化：极少数环境没有 SharedArrayBuffer
    }
  }
}

/**
 * 客户表的读改写锁。
 *
 * 为什么需要：终端 `xzh crm` 与常驻 gateway 可能同时改同一个客户（一边充值、
 * 一边因为成交扣分）。没有锁时两边都「读到旧值 → 写回」会把对方的变动吞掉，
 * 表现是「刚充的积分没了」或「明明推送了却没扣分」。
 *
 * 锁是**软锁**：抢不到也照样执行（最多丢一次并发更新），绝不因为一个残留锁文件
 * 把整个客户管理卡死 —— 相比数据竞争，卡死更难解释。残留锁 5 秒后视为失效。
 */
function withCustomersLock<T>(home: string, fn: () => T): T {
  const file = `${crmCustomersFile(home)}.lock`;
  let fd: number | undefined;
  try {
    fs.mkdirSync(path.dirname(file), { recursive: true, mode: 0o700 });
    for (let attempt = 0; attempt < 20; attempt += 1) {
      try {
        fd = fs.openSync(file, "wx");
        break;
      } catch (err) {
        if ((err as NodeJS.ErrnoException).code !== "EEXIST") break;
        try {
          const age = Date.now() - fs.statSync(file).mtimeMs;
          if (age > 5_000) fs.rmSync(file, { force: true });
        } catch {
          // 锁刚被别的进程释放：直接重试
        }
        sleepSync(10);
      }
    }
  } catch {
    // 目录不可写：让后续写入自己报错，不在这里改变语义
  }
  try {
    return fn();
  } finally {
    if (fd !== undefined) {
      try {
        fs.closeSync(fd);
        fs.rmSync(file, { force: true });
      } catch {
        // 清理失败交给 5 秒失效兜底
      }
    }
  }
}

export function findCustomer(wxid: string, home = getCrmHome()): CrmCustomer | undefined {
  const target = wxid.trim();
  if (!target) return undefined;
  return loadCustomers(home).find((customer) => customer.wxid === target);
}

/** 追加一条积分流水（失败不影响主流程：流水是审计，不该让扣分本身失败） */
export function appendLedger(entry: CrmLedgerEntry, home = getCrmHome()): void {
  try {
    fs.mkdirSync(path.dirname(crmLedgerFile(home)), { recursive: true, mode: 0o700 });
    fs.appendFileSync(crmLedgerFile(home), `${JSON.stringify(entry)}\n`, {
      encoding: "utf8",
      mode: 0o600,
    });
  } catch {
    // ignore
  }
}

export function readLedger(
  wxid: string | undefined,
  limit = 20,
  home = getCrmHome(),
): CrmLedgerEntry[] {
  let text = "";
  try {
    text = fs.readFileSync(crmLedgerFile(home), "utf8");
  } catch {
    return [];
  }
  const entries: CrmLedgerEntry[] = [];
  for (const line of text.split("\n")) {
    const trimmed = line.trim();
    if (!trimmed) continue;
    try {
      const parsed = JSON.parse(trimmed) as CrmLedgerEntry;
      if (!parsed || typeof parsed.wxid !== "string") continue;
      if (wxid && parsed.wxid !== wxid.trim()) continue;
      entries.push(parsed);
    } catch {
      // 半行（进程被杀）跳过
    }
  }
  return limit > 0 ? entries.slice(-limit) : entries;
}

export interface UpsertCustomerInput {
  wxid: string;
  name?: string;
  segment: CrmSegment;
  accountId?: string;
  /** 显式设定余额；省略表示不改（新建时用初始积分） */
  points?: number;
  status?: CrmStatus;
  note?: string;
}

/**
 * 新增或就地修改一个客户。
 *
 * 语义：**只改传了的字段**。省略 `points` 绝不把余额重置成初始值 ——
 * 客户表里最贵的字段就是余额，一次「改个备注」把余额清掉是不可接受的。
 */
export function upsertCustomer(
  input: UpsertCustomerInput,
  home = getCrmHome(),
): CrmCustomer {
  const wxid = input.wxid.trim();
  if (!wxid) throw new Error("wxid 不能为空");

  return withCustomersLock(home, () => {
    const customers = loadCustomers(home);
    const index = customers.findIndex((customer) => customer.wxid === wxid);
    const now = new Date().toISOString();
    let ledgerEntry: Omit<CrmLedgerEntry, "at" | "balance"> | undefined;

    if (index < 0) {
      const points = Math.max(0, Math.floor(input.points ?? initialPoints()));
      const created: CrmCustomer = {
        wxid,
        name: input.name?.trim() || undefined,
        segment: input.segment,
        accountId: input.accountId?.trim() || undefined,
        points,
        totalConsumed: 0,
        totalToppedUp: points,
        status: input.status ?? "active",
        note: input.note?.trim() || undefined,
        createdAt: now,
        updatedAt: now,
      };
      customers.push(created);
      writeCustomers(customers, home);
      appendLedger({ at: now, wxid, kind: "init", delta: points, balance: points, reason: "初始积分" }, home);
      return created;
    }

    const current = customers[index];
    const next: CrmCustomer = {
      ...current,
      name: input.name !== undefined ? input.name.trim() || undefined : current.name,
      segment: input.segment,
      accountId:
        input.accountId !== undefined ? input.accountId.trim() || undefined : current.accountId,
      status: input.status ?? current.status,
      note: input.note !== undefined ? input.note.trim() || undefined : current.note,
      updatedAt: now,
    };
    if (input.points !== undefined) {
      const target = Math.max(0, Math.floor(input.points));
      const delta = target - current.points;
      if (delta !== 0) {
        next.points = target;
        if (delta > 0) next.totalToppedUp = current.totalToppedUp + delta;
        else next.totalConsumed = current.totalConsumed + Math.abs(delta);
        ledgerEntry = { wxid, kind: "adjust", delta, reason: "手动设定余额" };
      }
    }
    customers[index] = next;
    writeCustomers(customers, home);
    if (ledgerEntry) {
      appendLedger({ ...ledgerEntry, at: now, balance: next.points }, home);
    }
    return next;
  });
}

export function removeCustomer(wxid: string, home = getCrmHome()): boolean {
  const target = wxid.trim();
  if (!target) return false;
  return withCustomersLock(home, () => {
    const customers = loadCustomers(home);
    const rest = customers.filter((customer) => customer.wxid !== target);
    if (rest.length === customers.length) return false;
    writeCustomers(rest, home);
    return true;
  });
}

export interface PointResult {
  ok: boolean;
  customer?: CrmCustomer;
  error?: string;
  /** `recordTradePush` 实扣条数（余额不足时可能小于请求条数） */
  charged?: number;
}

/**
 * 增减积分（正数充值、负数消耗）。
 *
 * 消耗时**余额不足直接拒绝**，不做「先扣成负数」：负数会让「归 0 停止推送」
 * 这条规则永远生效不了，客户还得先还清历史欠账才恢复服务。
 */
export function adjustPoints(
  wxid: string,
  delta: number,
  reason: string,
  home = getCrmHome(),
): PointResult {
  const target = wxid.trim();
  const amount = Math.trunc(delta);
  if (!target) return { ok: false, error: "wxid 不能为空" };
  if (!Number.isFinite(amount) || amount === 0) {
    return { ok: false, error: "变动值必须是非零整数" };
  }

  return withCustomersLock(home, () => {
    const customers = loadCustomers(home);
    const index = customers.findIndex((customer) => customer.wxid === target);
    if (index < 0) return { ok: false, error: `客户不存在：${target}` };
    const current = customers[index];
    if (amount < 0 && current.points + amount < 0) {
      return {
        ok: false,
        error: `积分不足：余额 ${current.points}，本次需要 ${Math.abs(amount)}`,
      };
    }
    const now = new Date().toISOString();
    const next: CrmCustomer = {
      ...current,
      points: current.points + amount,
      totalConsumed: amount < 0 ? current.totalConsumed + Math.abs(amount) : current.totalConsumed,
      totalToppedUp: amount > 0 ? current.totalToppedUp + amount : current.totalToppedUp,
      updatedAt: now,
    };
    customers[index] = next;
    writeCustomers(customers, home);
    appendLedger(
      {
        at: now,
        wxid: target,
        kind: amount < 0 ? "consume" : "topup",
        delta: amount,
        balance: next.points,
        reason,
      },
      home,
    );
    return { ok: true, customer: next };
  });
}

/**
 * 直接把余额设定为某个值（对账修正用）。
 *
 * 记 `adjust` 而不是按方向记成「充值 / 消耗」：对账修正不是客户真的消费，
 * 混进消耗会让「这个月扣了多少分」失真。
 */
export function setPoints(
  wxid: string,
  points: number,
  reason = "手动设定",
  home = getCrmHome(),
): PointResult {
  const target = wxid.trim();
  const value = Math.max(0, Math.floor(points));
  if (!target) return { ok: false, error: "wxid 不能为空" };

  return withCustomersLock(home, () => {
    const customers = loadCustomers(home);
    const index = customers.findIndex((customer) => customer.wxid === target);
    if (index < 0) return { ok: false, error: `客户不存在：${target}` };
    const current = customers[index];
    const delta = value - current.points;
    if (delta === 0) return { ok: true, customer: current };

    const now = new Date().toISOString();
    const next: CrmCustomer = {
      ...current,
      points: value,
      totalConsumed: delta < 0 ? current.totalConsumed + Math.abs(delta) : current.totalConsumed,
      totalToppedUp: delta > 0 ? current.totalToppedUp + delta : current.totalToppedUp,
      updatedAt: now,
    };
    customers[index] = next;
    writeCustomers(customers, home);
    appendLedger(
      { at: now, wxid: target, kind: "adjust", delta, balance: value, reason },
      home,
    );
    return { ok: true, customer: next };
  });
}

export type ReceiveDecision =
  | { allowed: true; customer?: CrmCustomer }
  | { allowed: false; reason: string; customer?: CrmCustomer };

/**
 * 这个微信 ID 现在还能不能收到该类交易信息的推送。
 *
 * 未登记为客户（管理员 / 普通联系人）→ **放行**：他们不参与计费，
 * 这条判定只约束客户，不能顺手把管理员也挡掉。
 */
export function canReceiveTrade(
  wxid: string,
  home = getCrmHome(),
): ReceiveDecision {
  const customer = findCustomer(wxid, home);
  if (!customer) return { allowed: true };
  if (customer.status !== "active") {
    return { allowed: false, reason: `客户已暂停（${customer.name ?? customer.wxid}）`, customer };
  }
  const cost = tradePointCost();
  if (customer.points < cost) {
    return { allowed: false, reason: `积分不足（${customer.points} 分）`, customer };
  }
  return { allowed: true, customer };
}

/**
 * 一条交易信息**成功送达**后记账。
 *
 * 由 gateway 的出站队列在「全部分块送达」之后调用：按条扣分而不是按块，
 * 一条长消息被拆成 3 个气泡仍然只算 1 次接收。
 */
export function recordTradePush(
  wxid: string,
  home = getCrmHome(),
  units = 1,
): PointResult {
  const target = wxid.trim();
  if (!target) return { ok: true }; // 非客户：不记账，不算失败
  const cost = tradePointCost();
  const requested = Math.max(1, Math.trunc(units) || 1);

  // 扣分与「最近推送时间」一次落盘：分两次写会出现「已扣分但没有推送记录」的中间态
  return withCustomersLock(home, () => {
    const customers = loadCustomers(home);
    const index = customers.findIndex((item) => item.wxid === target);
    if (index < 0) return { ok: true }; // 管理员 / 未登记客户

    const current = customers[index];
    // 按条扣：一条气泡可能装了多条成交；余额不够就扣到 0，不产生负余额
    const affordable =
      cost > 0 ? Math.min(requested, Math.floor(current.points / cost)) : requested;
    if (cost > 0 && affordable <= 0) {
      return {
        ok: false,
        error: `积分不足：余额 ${current.points}，本次需要 ${cost * requested}`,
        charged: 0,
      };
    }
    const charge = cost * affordable;
    const now = new Date().toISOString();
    const next: CrmCustomer = {
      ...current,
      points: current.points - charge,
      totalConsumed: current.totalConsumed + charge,
      updatedAt: now,
      lastPushAt: now,
    };
    customers[index] = next;
    writeCustomers(customers, home);
    if (charge > 0) {
      appendLedger(
        {
          at: now,
          wxid: target,
          kind: "consume",
          delta: -charge,
          balance: next.points,
          reason: `接收交易信息${affordable > 1 ? `（${affordable} 条）` : ""}`,
        },
        home,
      );
    }
    return { ok: true, customer: next, charged: affordable };
  });
}

/** 权限表里的客户条目（结构对齐 `weixin/users.json`，避免 crm 反向依赖 gateway） */
export interface CustomerSeed {
  wxid: string;
  name?: string;
  role: CrmSegment;
  accountId?: string;
}

/**
 * 把权限表里的 A 股 / BTC 客户同步进客户表。
 *
 * 幂等且**只补不删**：已有客户保留余额与状态（哪怕权限被临时移除），
 * 因为余额是钱。删除客户必须走显式的 `crm_remove` / `xzh crm remove`。
 *
 * 返回新增与更新条数，供启动日志使用（不静默改数据）。
 */
export function syncCustomersFromRoles(
  seeds: CustomerSeed[],
  home = getCrmHome(),
): { added: number; updated: number } {
  if (seeds.length === 0) return { added: 0, updated: 0 };
  return withCustomersLock(home, () => {
    const customers = loadCustomers(home);
    const index = new Map(customers.map((customer, position) => [customer.wxid, position]));
    const now = new Date().toISOString();
    let added = 0;
    let updated = 0;
    let changed = false;

    for (const seed of seeds) {
      const wxid = seed.wxid.trim();
      if (!wxid) continue;
      const position = index.get(wxid);
      if (position === undefined) {
        const points = initialPoints();
        customers.push({
          wxid,
          name: seed.name?.trim() || undefined,
          segment: seed.role,
          accountId: seed.accountId?.trim() || undefined,
          points,
          totalConsumed: 0,
          totalToppedUp: points,
          status: "active",
          createdAt: now,
          updatedAt: now,
        });
        index.set(wxid, customers.length - 1);
        appendLedger({ at: now, wxid, kind: "init", delta: points, balance: points, reason: "权限表同步" }, home);
        added += 1;
        changed = true;
        continue;
      }
      const current = customers[position];
      const next = {
        ...current,
        segment: seed.role,
        name: current.name ?? (seed.name?.trim() || undefined),
        accountId: current.accountId ?? (seed.accountId?.trim() || undefined),
      };
      if (
        next.segment !== current.segment ||
        next.name !== current.name ||
        next.accountId !== current.accountId
      ) {
        customers[position] = { ...next, updatedAt: now };
        updated += 1;
        changed = true;
      }
    }

    if (changed) writeCustomers(customers, home);
    return { added, updated };
  });
}

export interface CrmStats {
  total: number;
  active: number;
  paused: number;
  zeroBalance: number;
  bySegment: Record<CrmSegment, number>;
}

export function crmStats(home = getCrmHome()): CrmStats {
  const stats: CrmStats = {
    total: 0,
    active: 0,
    paused: 0,
    zeroBalance: 0,
    bySegment: { a: 0, btc: 0 },
  };
  for (const customer of loadCustomers(home)) {
    stats.total += 1;
    if (customer.status === "active") stats.active += 1;
    else stats.paused += 1;
    if (customer.points <= 0) stats.zeroBalance += 1;
    stats.bySegment[customer.segment] += 1;
  }
  return stats;
}

// ─────────────────────── 待绑定客户（`/new` 二维码绑定） ───────────────────────

/** 待绑定客户：扫码确认前只存在于绑定表，绑定成功后才写入客户表与权限表 */
export interface PendingBind {
  /** iLink `get_bot_qrcode` 返回的 qrcode（轮询状态与绑定完成的键） */
  qrcode: string;
  /** 二维码内容链接（`qrcode_img_content`，给客户扫 / 展示用） */
  url?: string;
  segment: CrmSegment;
  name?: string;
  /** 绑定成功后写入的初始积分 */
  points: number;
  createdAt: string;
  expiresAt: string;
}

interface BindsFile {
  version: 1;
  updatedAt: string;
  binds: PendingBind[];
}

/** 待绑定记录有效期（二维码本身过期由 iLink 状态返回 expired 处理；这里兜底清理残留） */
export const BIND_TTL_MS = 10 * 60_000;

export function crmBindsFile(home = getCrmHome()): string {
  return path.join(home, "binds.json");
}

function normalizePendingBind(raw: unknown): PendingBind | null {
  if (!raw || typeof raw !== "object") return null;
  const item = raw as Record<string, unknown>;
  const qrcode = typeof item.qrcode === "string" ? item.qrcode.trim() : "";
  if (!qrcode) return null;
  const segment: CrmSegment = item.segment === "btc" ? "btc" : item.segment === "a" ? "a" : "a";
  const points = Number(item.points);
  const createdAt = typeof item.createdAt === "string" ? item.createdAt : new Date().toISOString();
  const expiresAt =
    typeof item.expiresAt === "string"
      ? item.expiresAt
      : new Date(Date.parse(createdAt) + BIND_TTL_MS).toISOString();
  return {
    qrcode,
    url: typeof item.url === "string" && item.url.trim() ? item.url.trim() : undefined,
    segment,
    name: typeof item.name === "string" && item.name.trim() ? item.name.trim() : undefined,
    points: Number.isFinite(points) && points >= 0 ? Math.floor(points) : 0,
    createdAt,
    expiresAt,
  };
}

function writeBinds(binds: PendingBind[], home: string): void {
  const file = crmBindsFile(home);
  fs.mkdirSync(path.dirname(file), { recursive: true, mode: 0o700 });
  const payload: BindsFile = {
    version: 1,
    updatedAt: new Date().toISOString(),
    binds,
  };
  const tmp = `${file}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(payload, null, 2)}\n`, {
    encoding: "utf8",
    mode: 0o600,
  });
  fs.renameSync(tmp, file);
}

/** 读取未过期的待绑定客户（过期的自动忽略） */
export function loadPendingBinds(home = getCrmHome()): PendingBind[] {
  const data = readJson<BindsFile>(crmBindsFile(home));
  if (!data || !Array.isArray(data.binds)) return [];
  const now = Date.now();
  const result: PendingBind[] = [];
  const seen = new Set<string>();
  for (const raw of data.binds) {
    const bind = normalizePendingBind(raw);
    if (!bind || seen.has(bind.qrcode)) continue;
    const expires = Date.parse(bind.expiresAt);
    if (Number.isFinite(expires) && expires <= now) continue;
    seen.add(bind.qrcode);
    result.push(bind);
  }
  return result;
}

/** 新增 / 覆盖一条待绑定记录（顺手清掉已过期的旧记录） */
export function savePendingBind(bind: PendingBind, home = getCrmHome()): void {
  withCustomersLock(home, () => {
    const binds = loadPendingBinds(home).filter((item) => item.qrcode !== bind.qrcode);
    binds.push(bind);
    writeBinds(binds, home);
  });
}

export function findPendingBind(qrcode: string, home = getCrmHome()): PendingBind | undefined {
  const target = qrcode.trim();
  if (!target) return undefined;
  return loadPendingBinds(home).find((item) => item.qrcode === target);
}

export function removePendingBind(qrcode: string, home = getCrmHome()): boolean {
  const target = qrcode.trim();
  if (!target) return false;
  return withCustomersLock(home, () => {
    const binds = loadPendingBinds(home);
    const rest = binds.filter((item) => item.qrcode !== target);
    if (rest.length === binds.length) return false;
    writeBinds(rest, home);
    return true;
  });
}
