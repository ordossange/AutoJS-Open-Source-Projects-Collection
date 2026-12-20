import * as fs from "fs";
import * as path from "path";
import { gatewayHome } from "../paths";

/**
 * 微信账号与同步游标的落盘位置：`~/.xzh_gateway/weixin/`。
 *
 * 单独一个目录而不是塞进 config.json：token 是凭据、sync_buf 是每个账号一份的游标，
 * 混进配置后既不好备份也不好删（`logout` 要能一次清干净）。
 */
export interface WeixinAccount {
  /** iLink Bot 账号 ID（如 `a5ace6fd482e@im.bot`） */
  accountId: string;
  token: string;
  /** 登录返回的 base_url（可能被重定向到别的 host） */
  baseUrl: string;
  /** 扫码的那个微信用户 ID（用来判断「是不是我」） */
  userId?: string;
  /** 终端展示用的别名（`xzh wechat` 里可改；留空就用 accountId） */
  label?: string;
  savedAt: string;
}

/**
 * 主账号仍然落在 `account.json`（历史路径）。
 *
 * 多账号时代 `accounts.json` 才是全量清单，但 `account.json` 必须继续维护：
 * - 老版本的 `xzh gateway weixin`、doctor、测试都还在读它；
 * - 主账号的游标/上下文也留在原来的 `sync.json`、`context.json` 位置，
 *   升级后不需要迁移数据，也就不会出现「升级即掉线」。
 */
interface AccountsFile {
  version: 2;
  accounts: WeixinAccount[];
}

export function weixinDir(home = gatewayHome()): string {
  return path.join(home, "weixin");
}

export function weixinAccountFile(home = gatewayHome()): string {
  return path.join(weixinDir(home), "account.json");
}

/** 多账号清单（`accounts.json`）；主账号同时镜像在 `account.json` */
export function weixinAccountsFile(home = gatewayHome()): string {
  return path.join(weixinDir(home), "accounts.json");
}

export function weixinSyncFile(home = gatewayHome()): string {
  return path.join(weixinDir(home), "sync.json");
}

export function weixinContextFile(home = gatewayHome()): string {
  return path.join(weixinDir(home), "context.json");
}

/** accountId 可能带 `@im.bot` 与路径分隔符风险字符，目录名要做净化 */
function safeId(accountId: string): string {
  return accountId.replace(/[^A-Za-z0-9._-]/g, "_");
}

/**
 * 非主账号的同步游标 / 上下文目录：`weixin/accounts/<accountId>/`。
 *
 * 每个账号的 `get_updates_buf` 与 `context_token` **必须**分开存：
 * 共用一份游标会让两个账号互相「吃掉」对方的消息偏移，表现为其中一路完全收不到。
 */
export function weixinAccountStateDir(accountId: string, home = gatewayHome()): string {
  return path.join(weixinDir(home), "accounts", safeId(accountId));
}

/**
 * 建文件所在目录（0700）。
 *
 * 以前这里按「传入的是 gateway home」处理，内部还要再拼一层 `weixin/`：
 * 对于 `weixin/sync.json` 这类平铺文件刚好对，但多账号的
 * `weixin/accounts/<id>/sync.json` 会被建成 `weixin/accounts/weixin/` ——
 * 真正的目标目录不存在，写文件直接 ENOENT，第二个账号的长轮询每轮都抛异常。
 * 现在统一以「文件自己的父目录」为准。
 */
function ensureDir(dir: string): void {
  fs.mkdirSync(dir, { recursive: true, mode: 0o700 });
}

/** 写文件用 0600：里面有 bot token */
function writePrivate(file: string, data: unknown): void {
  ensureDir(path.dirname(file));
  const tmp = `${file}.tmp`;
  fs.writeFileSync(tmp, `${JSON.stringify(data, null, 2)}\n`, { encoding: "utf8", mode: 0o600 });
  fs.renameSync(tmp, file);
}

function readJson<T>(file: string): T | null {
  try {
    return JSON.parse(fs.readFileSync(file, "utf8")) as T;
  } catch {
    return null;
  }
}

export function loadAccount(home = gatewayHome()): WeixinAccount | null {
  const account = readJson<WeixinAccount>(weixinAccountFile(home));
  if (!account?.accountId || !account.token) return null;
  return account;
}

/** 主账号：`account.json` 优先，其次回落到 accounts.json 的第一条 */
export function primaryAccount(home = gatewayHome()): WeixinAccount | null {
  const legacy = loadAccount(home);
  if (legacy) return legacy;
  const accounts = readAccountsFile(home);
  return accounts[0] ?? null;
}

function readAccountsFile(home: string): WeixinAccount[] {
  const data = readJson<AccountsFile>(weixinAccountsFile(home));
  if (!data || !Array.isArray(data.accounts)) return [];
  return data.accounts.filter(
    (item): item is WeixinAccount =>
      Boolean(item) && typeof item.accountId === "string" && typeof item.token === "string",
  );
}

/**
 * 全部已登录账号（主账号在前）。
 *
 * 兼容三条路径：只有 `account.json`（老版本）→ 只有 `accounts.json`（新版本）→ 两者都在
 * （主账号会被镜像进 accounts.json，按 accountId 去重即可）。
 */
export function loadAccounts(home = gatewayHome()): WeixinAccount[] {
  const seen = new Set<string>();
  const result: WeixinAccount[] = [];
  for (const account of [loadAccount(home), ...readAccountsFile(home)]) {
    if (!account?.accountId || !account.token) continue;
    if (seen.has(account.accountId)) continue;
    seen.add(account.accountId);
    result.push(account);
  }
  return result;
}

export function saveAccounts(accounts: WeixinAccount[], home = gatewayHome()): void {
  const payload: AccountsFile = { version: 2, accounts };
  writePrivate(weixinAccountsFile(home), payload);
}

/**
 * 保存一个账号（新增或更新）。
 *
 * 第一个账号同时写 `account.json`（主账号镜像）：老命令、doctor、旧测试都盯着它。
 */
export function saveAccount(account: WeixinAccount, home = gatewayHome()): void {
  const accounts = loadAccounts(home).filter((item) => item.accountId !== account.accountId);
  accounts.push(account);
  const primary = accounts[0];
  const ordered = primary ? [primary, ...accounts.slice(1)] : accounts;
  saveAccounts(ordered, home);
  if (ordered[0]?.accountId === account.accountId) {
    writePrivate(weixinAccountFile(home), account);
  }
}

/** 删除一个账号及其专属状态目录；删的是主账号时顺带把镜像文件一起清掉 */
export function removeAccount(accountId: string, home = gatewayHome()): boolean {
  const accounts = loadAccounts(home);
  const rest = accounts.filter((item) => item.accountId !== accountId);
  if (rest.length === accounts.length) return false;

  const legacy = loadAccount(home);
  const wasPrimary =
    legacy?.accountId === accountId ||
    !rest.some((item) => item.accountId === legacy?.accountId);
  saveAccounts(rest, home);

  const head = rest[0];
  if (wasPrimary) {
    /**
     * 被删的是主账号：`account.json` 是「主账号镜像」，必须跟着换人而不是直接删掉。
     *
     * 直接删会让 `loadAccount()` 返回 null —— doctor / 旧的登录状态检查会报「微信未登录」，
     * 可实际上另一个账号还在正常跑。
     *
     * 遗留的 sync / context 属于被删的那个号，先清掉；再把接任者的游标从它自己的
     * 目录搬过来，否则接任者会从「空游标」重新开始，可能重放旧消息。
     */
    fs.rmSync(weixinSyncFile(home), { force: true });
    fs.rmSync(weixinContextFile(home), { force: true });
    if (head) {
      const fromDir = weixinAccountStateDir(head.accountId, home);
      for (const [name, target] of [
        ["sync.json", weixinSyncFile(home)],
        ["context.json", weixinContextFile(home)],
      ] as const) {
        const source = path.join(fromDir, name);
        if (!fs.existsSync(source)) continue;
        try {
          fs.renameSync(source, target);
        } catch {
          // 搬家失败就按空游标继续：宁可重放，也不要因为搬文件失败挡住换绑
        }
      }
    }
  }

  if (head) writePrivate(weixinAccountFile(home), head);
  else fs.rmSync(weixinAccountFile(home), { force: true });
  fs.rmSync(weixinAccountStateDir(accountId, home), { recursive: true, force: true });
  return true;
}

/**
 * 同一个微信号只能绑一个 bot 账号：扫了新码就把旧的解绑。
 *
 * 为什么要在保存后剪：一个微信扫两次会得到两个独立 bot（两个聊天窗口、两份游标），
 * 成交推送按 wxid 去重后只会落其中一个窗口，另一个窗口永远收不到 ——
 * 与其留着让人以为「发错了」，不如在换绑时直接把旧账号连同游标删干净。
 *
 * 返回被删掉的账号（调用方负责提示用户）。
 */
export function pruneAccountsOfUser(
  userId: string,
  keepAccountId: string,
  home = gatewayHome(),
): WeixinAccount[] {
  if (!userId) return [];
  const removed: WeixinAccount[] = [];
  for (const account of loadAccounts(home)) {
    if (account.accountId === keepAccountId) continue;
    if (account.userId !== userId) continue;
    if (removeAccount(account.accountId, home)) removed.push(account);
  }
  return removed;
}

export function clearAccount(home = gatewayHome()): void {
  for (const file of [
    weixinAccountFile(home),
    weixinAccountsFile(home),
    weixinSyncFile(home),
    weixinContextFile(home),
  ]) {
    try {
      fs.rmSync(file, { force: true });
    } catch {
      // ignore
    }
  }
  try {
    fs.rmSync(path.join(weixinDir(home), "accounts"), { recursive: true, force: true });
  } catch {
    // ignore
  }
}

/** 某个账号的游标文件：主账号沿用历史路径，其余走账号专属目录 */
function syncFileFor(home: string, accountId?: string): string {
  if (!accountId) return weixinSyncFile(home);
  const primary = primaryAccount(home);
  if (primary?.accountId === accountId) return weixinSyncFile(home);
  return path.join(weixinAccountStateDir(accountId, home), "sync.json");
}

function contextFileFor(home: string, accountId?: string): string {
  if (!accountId) return weixinContextFile(home);
  const primary = primaryAccount(home);
  if (primary?.accountId === accountId) return weixinContextFile(home);
  return path.join(weixinAccountStateDir(accountId, home), "context.json");
}

export function loadSyncBuf(home = gatewayHome(), accountId?: string): string {
  const data = readJson<{ get_updates_buf?: string }>(syncFileFor(home, accountId));
  return typeof data?.get_updates_buf === "string" ? data.get_updates_buf : "";
}

export function saveSyncBuf(buf: string, home = gatewayHome(), accountId?: string): void {
  writePrivate(syncFileFor(home, accountId), { get_updates_buf: buf });
}

/** 每个对端最近一次的 context_token（回复必须回显，否则 iLink 会拒） */
export function loadContextTokens(
  home = gatewayHome(),
  accountId?: string,
): Record<string, string> {
  return readJson<Record<string, string>>(contextFileFor(home, accountId)) ?? {};
}

export function saveContextTokens(
  tokens: Record<string, string>,
  home = gatewayHome(),
  accountId?: string,
): void {
  writePrivate(contextFileFor(home, accountId), tokens);
}
