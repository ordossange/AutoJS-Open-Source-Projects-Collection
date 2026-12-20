import { ansi } from "../utils/ansi";
import { gatewayStatus, restartGateway } from "../gateway/service";
import {
  loadAccounts,
  removeAccount,
  saveAccount,
  weixinDir,
} from "../gateway/weixin/paths";
import {
  ROLE_HINTS,
  ROLE_LABELS,
  WEIXIN_ROLES,
  loadUsers,
  registerScannerUser,
  removeUser,
  upsertUser,
  type WeixinRole,
  type WeixinUser,
} from "../gateway/weixin/permissions";
import { promptConfirm, promptInput, promptSelect, type SelectOption } from "./prompt";
import { deleteCustomer } from "../tools/crm";
import { weixinLogin } from "./weixin";

function line(text = ""): void {
  process.stdout.write(`${text}\n`);
}

function gray(text: string): string {
  return `${ansi.gray}${text}${ansi.reset}`;
}

function shortId(id: string): string {
  return id.length <= 12 ? id : `${id.slice(0, 6)}…${id.slice(-4)}`;
}

function printUsage(): void {
  line("");
  line(`${ansi.bold}xzh wechat${ansi.reset}  ${gray("微信频道设置（交互式）")}`);
  line("");
  line(`${gray("  xzh wechat")}            ${gray("打开交互式设置：账号 / 用户类型 / 状态")}`);
  line(`${gray("  xzh wechat status")}     ${gray("只打印当前状态（脚本可用，非交互）")}`);
  line("");
  line(`${gray("能做的事：")}`);
  line(`${gray("  · 多个 bot 账号：每个账号单独扫码、单独游标，可同时收发")}`);
  line(`${gray("  · 用户与用户类型：管理员 / 客户管理 / A股客户 / BTC客户（可扩展）")}`);
  line("");
}

/** ── 状态 ─────────────────────────────────────────────── */
function printStatus(): void {
  const gateway = gatewayStatus();
  const accounts = loadAccounts();
  const users = loadUsers();

  line("");
  line(`${ansi.bold}微信频道${ansi.reset}`);
  line(
    `${gray("  gateway：")}` +
      (gateway.running
        ? `${ansi.green}运行中${ansi.reset}${gray(` pid=${gateway.state?.pid ?? "?"}`)}`
        : `${ansi.yellow}未运行${ansi.reset}${gray("（xzh gateway）")}`),
  );
  if (gateway.state?.pushBlocked) {
    line(`${gray("  推送：")}${ansi.yellow}被服务端限制${ansi.reset}${gray(`（${gateway.state.pushBlocked}）`)}`);
  }

  line("");
  if (accounts.length === 0) {
    line(`${gray("  账号：")}${ansi.yellow}未登录${ansi.reset}${gray("（xzh wechat → 账号管理 → 添加）")}`);
  } else {
    line(`${gray(`  账号（${accounts.length}）：`)}`);
    for (const account of accounts) {
      line(
        `    ${ansi.green}●${ansi.reset} ${account.label ?? shortId(account.accountId)}` +
          `${gray(` · ${account.accountId}`)}` +
          `${account.userId ? gray(` · 绑定 ${account.userId}`) : ""}`,
      );
    }
  }

  line("");
  if (users.length === 0) {
    line(
      `${gray("  权限：")}${ansi.yellow}users.json 为空${ansi.reset}` +
        gray("（只有扫码本人可用，建议添加管理员）"),
    );
  } else {
    line(`${gray(`  用户（${users.length}）：`)}`);
    for (const role of WEIXIN_ROLES) {
      const group = users.filter((user) => user.role === role);
      if (group.length === 0) continue;
      line(`    ${ansi.bold}${ROLE_LABELS[role]}${ansi.reset}${gray(`（${group.length}）`)}`);
      for (const user of group) {
        line(
          `      · ${user.name ? `${user.name} ` : ""}${user.wxid}` +
            gray(`${user.accountId ? ` @${shortId(user.accountId)}` : " @全部账号"}`),
        );
      }
    }
  }
  line("");
  line(gray(`  数据目录：${weixinDir()}`));
  line("");
}

/** ── 账号管理 ─────────────────────────────────────────── */
async function accountsMenu(): Promise<boolean> {
  // 返回 true 表示配置变了，需要提示重启 gateway
  let changed = false;
  for (;;) {
    const accounts = loadAccounts();
    line("");
    line(`${ansi.bold}账号管理${ansi.reset}${gray(`（${accounts.length} 个）`)}`);
    accounts.forEach((account, index) => {
      line(
        `  ${gray(String(index + 1).padStart(2))}. ${account.label ?? shortId(account.accountId)}` +
          gray(` · ${account.accountId}`) +
          (account.userId ? gray(` · 绑定 ${account.userId}`) : ""),
      );
    });
    if (accounts.length === 0) line(gray("  （还没有登录任何 bot 账号）"));

    const options: SelectOption<string>[] = [
      { label: "添加账号（扫码登录）", value: "add", hint: "先填别名与权限，再出二维码" },
    ];
    if (accounts.length > 0) {
      options.push(
        { label: "重命名账号", value: "rename", hint: "只改本地展示名" },
        { label: "删除账号", value: "remove", hint: "清除 token 与游标" },
      );
    }
    options.push({ label: "返回", value: "back" });

    const action = await promptSelect("账号操作：", options, 0);
    if (!action || action === "back") return changed;

    if (action === "add") {
      /**
       * 顺序刻意是「先问配置、再出二维码」。
       *
       * 二维码有有效期（过期会自动换），扫码本身是个一次性的动作：
       * 让人扫完再回头补输入，很容易被别的窗口打断、或者扫完就以为结束了。
       * 先把别名与权限定下来，扫完当场生效。
       */
      const label = await promptInput("账号别名（终端里用来区分，可留空）", "");
      const role = await pickRole("admin");
      if (!role) continue; // Esc = 取消整笔添加

      line("");
      line(
        gray(
          `  接下来扫码。扫码用的那个微信号会被登记为${ROLE_LABELS[role]}` +
            (label ? `，账号别名「${label}」` : ""),
        ),
      );
      line(gray("  注意：一个微信号只保留一个 bot —— 该微信之前绑过的 bot 会被自动解绑。"));
      const account = await weixinLogin();
      if (!account) {
        line(`${ansi.yellow}  本次没有添加成功${ansi.reset}`);
        continue;
      }

      if (label) {
        saveAccount({ ...account, label });
        line(`${ansi.green}✓ 账号别名：${label}${ansi.reset}`);
      }

      // 扫完立刻把「扫码的这个人」写进权限名单，不再让用户补一次输入
      const result = registerScannerUser({
        wxid: account.userId,
        role,
        name: label || undefined,
      });
      if (result.outcome === "no-wxid") {
        line(
          `${ansi.yellow}  ⚠ 服务端没有返回扫码人 ID${ansi.reset}` +
            gray("，稍后到「用户与用户类型」手动添加"),
        );
      } else if (result.outcome === "existing") {
        line(
          `${ansi.gray}  扫码人 ${account.userId} 已有权限（${
            result.current ? ROLE_LABELS[result.current] : "未知"
          }），保持不变${ansi.reset}`,
        );
      } else {
        line(
          `${ansi.green}✓ 已把扫码人登记为${ROLE_LABELS[role]}${ansi.reset}` +
            gray(`（${account.userId}）`),
        );
      }
      changed = true;
      continue;
    }

    if (action === "rename") {
      const picked = await pickAccount("要重命名的账号：");
      if (!picked) continue;
      const label = await promptInput("新的名字", picked.label ?? "");
      if (!label) continue;
      saveAccount({ ...picked, label });
      line(`${ansi.green}✓ 已改名为 ${label}${ansi.reset}`);
      changed = true;
      continue;
    }

    if (action === "remove") {
      const picked = await pickAccount("要删除的账号：");
      if (!picked) continue;
      const sure = await promptConfirm(
        `确认删除 ${picked.label ?? shortId(picked.accountId)}？token 与游标都会被清除`,
        false,
      );
      if (!sure) continue;
      removeAccount(picked.accountId);
      line(`${ansi.green}✓ 已删除 ${picked.accountId}${ansi.reset}`);
      changed = true;
    }
  }
}

async function pickAccount(label: string) {
  const accounts = loadAccounts();
  if (accounts.length === 0) {
    line(gray("  没有账号"));
    return undefined;
  }
  const options: SelectOption<(typeof accounts)[number]>[] = accounts.map((account) => ({
    label: account.label ?? shortId(account.accountId),
    value: account,
    hint: account.accountId,
  }));
  return promptSelect(label, options, 0);
}

/** ── 用户与用户类型 ─────────────────────────────────────── */
async function usersMenu(): Promise<boolean> {
  let changed = false;
  for (;;) {
    const users = loadUsers();
    line("");
    line(`${ansi.bold}用户与用户类型${ansi.reset}${gray(`（${users.length} 人）`)}`);
    if (users.length === 0) {
      line(gray("  （还没有配置，当前所有人按旧行为放行 —— 建议至少加一个管理员）"));
    }
    users.forEach((user, index) => {
      line(
        `  ${gray(String(index + 1).padStart(2))}. ${ansi.brightCyan}${ROLE_LABELS[user.role]}${ansi.reset} ` +
          `${user.name ? `${user.name} ` : ""}${user.wxid}` +
          gray(user.accountId ? ` @${shortId(user.accountId)}` : " @全部账号"),
      );
    });

    const options: SelectOption<string>[] = [
      { label: "添加用户", value: "add", hint: "输入微信 ID 并选类型" },
    ];
    if (users.length > 0) {
      options.push(
        { label: "修改用户类型", value: "role", hint: "在现有类型间切换" },
        { label: "删除用户", value: "remove" },
      );
    }
    options.push(
      { label: "查看类型说明", value: "help" },
      { label: "返回", value: "back" },
    );

    const action = await promptSelect("用户操作：", options, 0);
    if (!action || action === "back") return changed;

    if (action === "help") {
      line("");
      for (const role of WEIXIN_ROLES) {
        line(`  ${ansi.brightCyan}${ROLE_LABELS[role]}${ansi.reset}  ${gray(ROLE_HINTS[role])}`);
      }
      line("");
      line(gray("  客户第一次给你发消息时，gateway 日志会打印完整微信 ID，复制过来即可。"));
      continue;
    }

    if (action === "add") {
      const wxid = await promptInput("微信 ID（对方给 bot 发一条消息后，日志里能看到）", "");
      if (!wxid) {
        line(gray("  已取消"));
        continue;
      }
      const existing = users.find((user) => user.wxid === wxid);
      if (existing) {
        line(`${ansi.yellow}  这个微信 ID 已在名单里（${ROLE_LABELS[existing.role]}）${ansi.reset}`);
      }
      const name = await promptInput("备注名（可留空）", existing?.name ?? "");
      const role = await pickRole(existing?.role ?? "crm");
      if (!role) continue;
      const scope = await pickScope(existing?.accountId);
      upsertUser({ wxid, name: name || undefined, role, accountId: scope });
      line(`${ansi.green}✓ 已保存：${wxid} → ${ROLE_LABELS[role]}${ansi.reset}`);
      changed = true;
      continue;
    }

    if (action === "role") {
      const picked = await pickUser("要给谁改权限？");
      if (!picked) continue;
      const role = await pickRole(picked.role);
      if (!role) continue;
      upsertUser({ ...picked, role });
      line(`${ansi.green}✓ ${picked.wxid} → ${ROLE_LABELS[role]}${ansi.reset}`);
      changed = true;
      continue;
    }

    if (action === "remove") {
      const picked = await pickUser("要删除谁？");
      if (!picked) continue;
      const isCustomer = picked.role === "a" || picked.role === "btc";
      const sure = await promptConfirm(
        `确认删除 ${picked.wxid} 的权限配置` +
          `${isCustomer ? "（同时删除客户表记录与积分）" : ""}？`,
        false,
      );
      if (!sure) continue;
      if (isCustomer) {
        // 客户角色同时在 ~/.xzh_crm/customers.json 里有记录；只删权限会留下孤立客户，
        // 导致以后 /new 重新绑定提示「该微信已是客户」——这里连同客户表一起删。
        deleteCustomer(picked.wxid);
        line(
          `${ansi.green}✓ 已删除 ${picked.wxid}${ansi.reset}` +
            `${gray("（含客户表记录）")}`,
        );
      } else {
        removeUser(picked.wxid, picked.accountId);
        line(`${ansi.green}✓ 已删除 ${picked.wxid}${ansi.reset}`);
      }
      changed = true;
    }
  }
}

async function pickUser(label: string): Promise<WeixinUser | undefined> {
  const users = loadUsers();
  const options: SelectOption<WeixinUser>[] = users.map((user) => ({
    label: `${ROLE_LABELS[user.role]} ${user.name ? `${user.name} ` : ""}${user.wxid}`,
    value: user,
    hint: user.accountId ? `@${shortId(user.accountId)}` : "@全部账号",
  }));
  return promptSelect(label, options, 0);
}

async function pickRole(current: WeixinRole): Promise<WeixinRole | undefined> {
  const options: SelectOption<WeixinRole>[] = WEIXIN_ROLES.map((role) => ({
    label: `${ROLE_LABELS[role]}${role === current ? gray("（当前）") : ""}`,
    value: role,
    hint: ROLE_HINTS[role],
  }));
  return promptSelect("选择用户类型：", options, Math.max(0, WEIXIN_ROLES.indexOf(current)));
}

async function pickScope(current?: string): Promise<string | undefined> {
  const accounts = loadAccounts();
  if (accounts.length <= 1) return current;
  const options: SelectOption<string | undefined>[] = [
    { label: "全部账号", value: undefined, hint: "任意 bot 下都生效" },
    ...accounts.map((account) => ({
      label: `仅 ${account.label ?? shortId(account.accountId)}`,
      value: account.accountId as string | undefined,
      hint: account.accountId,
    })),
  ];
  const index = current ? options.findIndex((item) => item.value === current) : 0;
  return promptSelect("生效范围：", options, index >= 0 ? index : 0);
}

/** ── 主菜单 ───────────────────────────────────────────── */
async function interactive(): Promise<void> {
  let dirty = false;
  for (;;) {
    const accounts = loadAccounts();
    const users = loadUsers();
    const gateway = gatewayStatus();
    line("");
    line(`${ansi.bold}微信频道设置${ansi.reset}`);
    line(
      gray(
        `  账号 ${accounts.length} 个 · 用户 ${users.length} 人 · gateway ` +
          `${gateway.running ? "运行中" : "未运行"}`,
      ),
    );

    const options: SelectOption<string>[] = [
      { label: "账号管理", value: "accounts", hint: "扫码添加 / 删除 / 重命名" },
      {
        label: "用户与用户类型",
        value: "users",
        hint: "管理员 / 客户管理 / A股客户 / BTC客户",
      },
      { label: "查看状态", value: "status" },
      { label: "退出", value: "exit" },
    ];
    if (dirty) {
      options.splice(3, 0, {
        label: "重启 gateway 使配置生效",
        value: "restart",
        hint: "改完必须重启才生效",
      });
    }

    const action = await promptSelect("要做什么？", options, 0);
    if (!action || action === "exit") {
      if (dirty) {
        line("");
        line(`${ansi.yellow}配置已改动，但 gateway 还没重启${ansi.reset}${gray("：xzh gateway restart")}`);
      }
      line(gray("  设置已保存"));
      return;
    }

    if (action === "status") {
      printStatus();
      continue;
    }

    if (action === "accounts") {
      if (await accountsMenu()) dirty = true;
      continue;
    }

    if (action === "users") {
      if (await usersMenu()) dirty = true;
      continue;
    }

    if (action === "restart") {
      line("");
      const result = await restartGateway();
      if (!result.ok) {
        line(`${ansi.red}✗ 重启失败：${result.error}${ansi.reset}`);
        continue;
      }
      dirty = false;
      line(`${ansi.green}✓ gateway 已重启，新配置生效${ansi.reset}`);
      continue;
    }
  }
}

export async function wechatCommand(args: string[]): Promise<void> {
  const sub = (args[0] ?? "").trim().toLowerCase();
  if (sub === "status") {
    printStatus();
    return;
  }
  if (sub === "help" || sub === "-h" || sub === "--help") {
    printUsage();
    return;
  }
  if (sub) {
    line(`${ansi.red}未知子命令：${sub}${ansi.reset}`);
    printUsage();
    process.exitCode = 1;
    return;
  }
  await interactive();
}
