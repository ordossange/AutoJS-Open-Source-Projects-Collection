import * as fs from "fs";
import * as path from "path";
import { gatewayHome } from "../paths";
import { weixinDir } from "./paths";

/**
 * 微信用户与用户类型（`weixin/users.json`）。
 *
 * 为什么单独一份文件而不是塞进 account.json：账号是**凭据**（登录一次一份），
 * 权限是**运营配置**（随时增删人）。两者生命周期不同，混在一起会让「踢一个人」
 * 需要重写 token，也让权限文件没法单独备份/审阅。
 *
 * 四个角色与用户设定一一对应：
 * - `admin`：与 gateway 频道权限完全一致（对话、切模式、/xj、/info 等全部可用）；
 * - `crm`：**客户管理**。只能在客户管理目录（`~/.xzh_crm`）里工作，可以增删改客户、
 *   调整积分、发通知；收不到 A 股 / BTC 推送，也不能切到交易模式。
 *   （旧版本的 `chat` 已并入本类型，读取时会自动迁移。）
 * - `a`：只收 A 股成交推送，其它一律不响应（含聊天与指令）；
 * - `btc`：只收 BTC 模拟盘 / 实盘成交推送，其它一律不响应。
 */
export type WeixinRole = "admin" | "crm" | "a" | "btc";

export const WEIXIN_ROLES: WeixinRole[] = ["admin", "crm", "a", "btc"];

export const ROLE_LABELS: Record<WeixinRole, string> = {
  admin: "管理员",
  crm: "客户管理",
  a: "A股客户",
  btc: "BTC客户",
};

export const ROLE_HINTS: Record<WeixinRole, string> = {
  admin: "全部权限：对话 / 切模式 / 收全部推送",
  crm: "客户管理：限定 .xzh_crm 目录，管理客户与积分，不收 A股·BTC 消息",
  a: "只收 A 股成交推送，不能聊天或发指令",
  btc: "只收 BTC 成交推送，不能聊天或发指令",
};

/**
 * 旧角色名 → 新角色名。
 *
 * 只做**读取时映射**：`users.json` 里的历史数据不必先手工改一遍，
 * `loadUsers()` 会把 `chat` 当成 `crm`，并顺手把文件改写为新名字。
 */
const LEGACY_ROLES: Record<string, WeixinRole> = { chat: "crm" };

export interface WeixinUser {
  /** 微信用户 ID（iLink 的 from_user_id，频道里就是 peer） */
  wxid: string;
  /** 备注名，仅用于终端展示 */
  name?: string;
  role: WeixinRole;
  /**
   * 限定只在某个 bot 账号下生效；留空表示所有账号。
   *
   * 多账号场景下同名微信号在不同 bot 里 ID 可能一致，但允许运营上把某个客户
   * 只挂在某个账号下（例如「A 股客户只在我自己的 bot 里」）。
   */
  accountId?: string;
  note?: string;
  addedAt: string;
}

interface UsersFile {
  version: 1;
  users: WeixinUser[];
}

export function usersFile(home = gatewayHome()): string {
  return path.join(weixinDir(home), "users.json");
}

function readJson<T>(file: string): T | null {
  try {
    return JSON.parse(fs.readFileSync(file, "utf8")) as T;
  } catch {
    return null;
  }
}

export function loadUsers(home = gatewayHome()): WeixinUser[] {
  const data = readJson<UsersFile>(usersFile(home));
  if (!data || !Array.isArray(data.users)) return [];
  let migrated = false;
  const users: WeixinUser[] = [];
  for (const raw of data.users) {
    if (!raw || typeof raw.wxid !== "string" || !raw.wxid.trim()) continue;
    const role = LEGACY_ROLES[raw.role] ?? raw.role;
    if (!WEIXIN_ROLES.includes(role)) continue;
    if (role !== raw.role) migrated = true;
    users.push({ ...raw, role });
  }
  // 读到旧名字就顺手改写：不然每次启动都在内存里做一次映射，
  // 用户在 `xzh wechat` 里看到的也还是「聊天」，会以为改名没生效。
  if (migrated) {
    try {
      saveUsers(users, home);
    } catch {
      // 文件只读 / 权限不足：本次仍按映射结果使用，不影响运行
    }
  }
  return users;
}

/** 权限文件不含凭据，但仍按 0600 落盘：里面是客户名单 */
export function saveUsers(users: WeixinUser[], home = gatewayHome()): void {
  const file = usersFile(home);
  fs.mkdirSync(path.dirname(file), { recursive: true, mode: 0o700 });
  const payload: UsersFile = { version: 1, users };
  const tmp = `${file}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(payload, null, 2)}\n`, {
    encoding: "utf8",
    mode: 0o600,
  });
  fs.renameSync(tmp, file);
}

/** 新增或就地修改一个用户（按 wxid + accountId 唯一定位） */
export function upsertUser(
  input: Omit<WeixinUser, "addedAt"> & { addedAt?: string },
  home = gatewayHome(),
): WeixinUser {
  const users = loadUsers(home);
  const index = users.findIndex(
    (user) => user.wxid === input.wxid && (user.accountId ?? "") === (input.accountId ?? ""),
  );
  const next: WeixinUser = {
    wxid: input.wxid,
    name: input.name,
    role: input.role,
    accountId: input.accountId,
    note: input.note,
    addedAt: index >= 0 ? users[index].addedAt : input.addedAt ?? new Date().toISOString(),
  };
  if (index >= 0) users[index] = next;
  else users.push(next);
  saveUsers(users, home);
  return next;
}

export function removeUser(
  wxid: string,
  accountId: string | undefined,
  home = gatewayHome(),
): boolean {
  const users = loadUsers(home);
  const rest = users.filter(
    (user) => !(user.wxid === wxid && (user.accountId ?? "") === (accountId ?? "")),
  );
  if (rest.length === users.length) return false;
  saveUsers(rest, home);
  return true;
}

/**
 * 查一个微信用户在这个 bot 账号下的角色。
 *
 * `accountId` 给了就按「该账号专属 + 通配」两条匹配，窄的优先；没给只匹配通配。
 * 返回 null 表示**未登记** —— 由调用方决定是忽略还是按旧行为放行。
 */
export function roleOf(
  wxid: string,
  home = gatewayHome(),
  accountId?: string,
): WeixinRole | null {
  const users = loadUsers(home);
  const exact = accountId
    ? users.find((user) => user.wxid === wxid && user.accountId === accountId)
    : undefined;
  if (exact) return exact.role;
  const wildcard = users.find((user) => user.wxid === wxid && !user.accountId);
  return wildcard?.role ?? null;
}

/** 能对话的角色（admin / crm）；`a` 与 `btc` 是纯推送客户 */
export function canChat(role: WeixinRole | null): boolean {
  return role === "admin" || role === "crm";
}

/**
 * 纯推送客户（`a` / `btc`）。
 *
 * 他们**不能对话**，但可以发有限的客户命令（`/s`、`/jf`、`/jfmx`）——
 * 这类消息不进模型，由 `src/crm/replies.ts` 生成自动应答。
 */
export function isCustomerRole(role: WeixinRole | null): role is "a" | "btc" {
  return role === "a" || role === "btc";
}

/** 能切换模式、执行全部命令的角色 */
export function isAdmin(role: WeixinRole | null): boolean {
  return role === "admin";
}

/** 推送来源：A 股成交 / BTC 成交 / 巡检与通知 */
export type PushSource = "a" | "btc" | "inspect";

/** 一个推送收件人：微信 ID + 该用哪个 bot 账号发（空 = 谁认识他谁发） */
export interface PushTarget {
  wxid: string;
  accountId?: string;
}

/**
 * 每种用户类型能收哪些推送（管理员收全部，单独处理）。
 *
 * 新增一类客户时**只改这两处**：先在 `WeixinRole` 里加类型 + `ROLE_LABELS` / `ROLE_HINTS`，
 * 再在这里声明它订阅哪些来源（`a` / `btc` / `inspect`）。推送分发不需要再改代码 ——
 * 以前是在 `pushRecipients` 里写死 `if (role === "a")`，加第三类客户就得改分发逻辑。
 */
export const ROLE_PUSH_SOURCES: Record<WeixinRole, PushSource[]> = {
  admin: ["a", "btc", "inspect"],
  crm: [],
  a: ["a"],
  btc: ["btc"],
};

/**
 * 各类推送的收件人。
 *
 * 规则（用户设定）：
 * - A 股成交 → 管理员 + A 股客户；
 * - BTC 成交 → 管理员 + BTC 客户；
 * - 巡检 / 通知 → **只有管理员**。客户只该看到「钱动了」，不该看到选股与思考过程。
 *
 * 管理员用 `fallbackAdmins` 兜底：users.json 还是空的时候（老部署），
 * gateway 用「登录账号自己的 wxid」当作管理员，避免升级后一条推送都发不出去。
 *
 * **按 wxid 去重**（用户选择「只发一份」）：同一个人即使配了多个账号，也只入队一条；
 * 优先用「生效范围」里指定的账号发 —— 那一栏就是为了「这个客户只在我的主号上」，
 * 不带上去发只能挨个账号试错，日志里会多出无意义的「未送达」。
 */
export function pushRecipients(
  source: PushSource,
  users: WeixinUser[],
  fallbackAdmins: string[] = [],
): PushTarget[] {
  const result = new Map<string, PushTarget>();

  const add = (user: WeixinUser): void => {
    if (!user.wxid) return;
    const existing = result.get(user.wxid);
    // 已存在且已经锁定账号 → 保留第一次的（文件顺序决定，稳定可预期）
    if (existing?.accountId) return;
    result.set(user.wxid, { wxid: user.wxid, accountId: user.accountId });
  };

  for (const user of users) {
    if (user.role === "admin") add(user);
    else if (ROLE_PUSH_SOURCES[user.role].includes(source)) add(user);
  }
  // 名单为空时回落「登录账号本人」：没有绑定账号可用，交给频道自己判断
  if (result.size === 0) {
    for (const wxid of fallbackAdmins) if (wxid) result.set(wxid, { wxid });
  }
  return [...result.values()];
}

/**
 * 添加 bot 账号后，把「扫码的那个人」登记进权限名单。
 *
 * 三条规则，都是为了「别把既有权限悄悄改掉」：
 * - 服务端没返回 wxid → `no-wxid`（只能事后再手动加）；
 * - 这个人已经有全局权限 → `existing`，**保持原角色不变**（给账号选角色 ≠ 改这个人的权限）；
 * - 全新的人 → 按本次选择的角色写入。
 */
export type RegisterOutcome = "created" | "existing" | "no-wxid";

export function registerScannerUser(
  input: { wxid?: string; role: WeixinRole; name?: string },
  home = gatewayHome(),
): { outcome: RegisterOutcome; current?: WeixinRole } {
  const wxid = input.wxid?.trim();
  if (!wxid) return { outcome: "no-wxid" };
  const existing = loadUsers(home).find((user) => user.wxid === wxid && !user.accountId);
  if (existing) return { outcome: "existing", current: existing.role };
  upsertUser({ wxid, role: input.role, name: input.name }, home);
  return { outcome: "created" };
}

/**
 * 账号换绑后，把「仅旧账号生效」的权限条目迁到新账号。
 *
 * 场景：老板用自己的微信重新扫码换了个 bot，客户名单里写了「仅 主号」的那批人
 * 如果不迁，就成了指向已删账号的悬空配置 —— 客户立刻收不到任何推送，而且看不出原因。
 * 迁走是符合直觉的：换的是同一个人的号，客户还是那批客户。
 *
 * 返回迁移条数。
 */
export function migrateScopedUsers(
  fromAccountId: string,
  toAccountId: string,
  home = gatewayHome(),
): number {
  if (!fromAccountId || !toAccountId || fromAccountId === toAccountId) return 0;
  const users = loadUsers(home);
  let moved = 0;
  for (const user of users) {
    if (user.accountId !== fromAccountId) continue;
    user.accountId = toAccountId;
    moved += 1;
  }
  if (moved > 0) saveUsers(users, home);
  return moved;
}

/** 用户列表的终端展示用：把 accountId 省略成「全部账号」 */
export function describeUser(user: WeixinUser): string {
  const scope = user.accountId ? `@${user.accountId}` : "@全部账号";
  const name = user.name ? `${user.name} ` : "";
  return `${name}${user.wxid} ${scope} · ${ROLE_LABELS[user.role]}`;
}
