import { spawnSync } from "child_process";
import { ansi } from "../utils/ansi";
import { gatewayStatus } from "../gateway/service";
import {
  fetchQrCode,
  fetchQrStatus,
  ILINK_BASE_URL,
} from "../gateway/weixin/client";
import {
  clearAccount,
  loadAccount,
  pruneAccountsOfUser,
  saveAccount,
  type WeixinAccount,
} from "../gateway/weixin/paths";
import { migrateScopedUsers } from "../gateway/weixin/permissions";

function line(text = ""): void {
  process.stdout.write(`${text}\n`);
}

/** 用系统 `qrencode` 画 ASCII 二维码；没装就只给链接并提示 */
function renderQr(content: string): void {
  const result = spawnSync(
    "qrencode",
    ["-t", "ANSIUTF8", "-m", "1", content],
    { encoding: "utf8" },
  );
  if (result.status === 0 && result.stdout?.trim()) {
    process.stdout.write(result.stdout);
    return;
  }
  line(
    `${ansi.yellow}  未安装 qrencode，无法在终端画二维码${ansi.reset}` +
      `${ansi.gray}（apt install qrencode / brew install qrencode）${ansi.reset}`,
  );
}

function describeStatus(): void {
  const account = loadAccount();
  const gateway = gatewayStatus();
  if (!account) {
    line(`${ansi.gray}微信：${ansi.reset}${ansi.yellow}未登录${ansi.reset}`);
    line(`${ansi.gray}  登录：xzh wechat → 账号管理${ansi.reset}`);
    return;
  }
  line(
    `${ansi.gray}微信：${ansi.reset}${ansi.green}已登录${ansi.reset}` +
      `${ansi.gray} account=${account.accountId}${ansi.reset}`,
  );
  if (account.userId) line(`${ansi.gray}  绑定用户 ${account.userId}${ansi.reset}`);
  line(`${ansi.gray}  API ${account.baseUrl}${ansi.reset}`);
  line(
    `${ansi.gray}  频道：${ansi.reset}` +
      (gateway.running
        ? `${ansi.green}随 gateway 运行中${ansi.reset}`
        : `${ansi.yellow}gateway 未运行（xzh gateway）${ansi.reset}`),
  );
}

/**
 * 扫码登录（`xzh wechat` → 账号管理 → 添加账号 复用同一条流程）。
 *
 * 返回**已落盘的账号**；失败 / 超时 / 用户取消返回 null。
 * 为什么返回账号而不只是布尔：调用方拿到 `userId` 才能把「扫码的这个人」直接写进
 * 权限名单，实现「先选权限再扫码、扫完即生效」，而不是扫完再让用户补一次输入。
 * 本函数只负责登录与落盘，**不负责**重启 gateway。
 */
export async function weixinLogin(): Promise<WeixinAccount | null> {
  // ── 扫码登录 ────────────────────────────────────────────
  let qr: { qrcode: string; url: string };
  try {
    qr = await fetchQrCode();
  } catch (err) {
    line(
      `${ansi.red}✗ 获取二维码失败：${err instanceof Error ? err.message : String(err)}${ansi.reset}`,
    );
    return null;
  }
  if (!qr.qrcode) {
    line(`${ansi.red}✗ 接口没有返回二维码${ansi.reset}`);
    return null;
  }

  line("");
  line("请使用微信扫描以下二维码：");
  if (qr.url) line(`${ansi.gray}${qr.url}${ansi.reset}`);
  renderQr(qr.url || qr.qrcode);

  const deadline = Date.now() + 8 * 60_000;
  let baseUrl = ILINK_BASE_URL;
  let refreshes = 0;
  let lastStatus = "";

  while (Date.now() < deadline) {
    await new Promise((resolve) => setTimeout(resolve, 1_000));
    let status;
    try {
      status = await fetchQrStatus(qr.qrcode, baseUrl);
    } catch {
      // 轮询失败（网络抖动）继续等，不要因为一次超时就中断登录
      continue;
    }

    if (status.status !== lastStatus) {
      lastStatus = status.status;
      if (status.status === "scaned") {
        line(`\n${ansi.green}已扫码，请在微信里确认…${ansi.reset}`);
      }
      if (status.status === "scaned_but_redirect" && status.redirectHost) {
        baseUrl = `https://${status.redirectHost}`;
        line(`${ansi.gray}已切换到 ${baseUrl}${ansi.reset}`);
      }
    }

    if (status.status === "expired") {
      refreshes += 1;
      if (refreshes > 3) {
        line(`${ansi.red}✗ 二维码多次过期，请重新执行登录${ansi.reset}`);
        return null;
      }
      line(`\n${ansi.yellow}二维码已过期，刷新中（${refreshes}/3）${ansi.reset}`);
      try {
        qr = await fetchQrCode();
        if (qr.url) line(`${ansi.gray}${qr.url}${ansi.reset}`);
        renderQr(qr.url || qr.qrcode);
      } catch {
        line(`${ansi.red}✗ 刷新二维码失败${ansi.reset}`);
        return null;
      }
      continue;
    }

    if (status.status === "confirmed") {
      if (!status.accountId || !status.token) {
        line(`${ansi.red}✗ 已确认，但凭据不完整（缺少 account_id 或 token）${ansi.reset}`);
        return null;
      }
      const account: WeixinAccount = {
        accountId: status.accountId,
        token: status.token,
        baseUrl: status.baseUrl || baseUrl,
        userId: status.userId,
        savedAt: new Date().toISOString(),
      };

      /**
       * 同一个微信号只保留一个 bot 绑定：先剪掉旧的，再存新的。
       *
       * 顺序很重要 —— 先剪再存，主账号不会指向一个即将被删的号；
       * 若此时没有其它账号，新号还会直接成为主账号，沿用历史路径的游标文件。
       * 反过来先存再剪，会把「主账号镜像」短暂指到旧号上，剪完再纠正一次。
       */
      if (account.userId) {
        const removed = pruneAccountsOfUser(account.userId, account.accountId);
        for (const old of removed) {
          line(
            `${ansi.yellow}  已解绑同一微信的旧账号 ${old.accountId}${ansi.reset}` +
              `${ansi.gray}（一个微信号只保留一个 bot，旧账号的 token 与游标已清除）${ansi.reset}`,
          );
          const moved = migrateScopedUsers(old.accountId, account.accountId);
          if (moved > 0) {
            line(
              `${ansi.gray}  已把 ${moved} 条「仅该账号生效」的权限迁到新账号${ansi.reset}`,
            );
          }
        }
      }
      saveAccount(account);
      line(
        `\n${ansi.green}✓ 微信连接成功${ansi.reset}` +
          `${ansi.gray} account=${status.accountId}${ansi.reset}`,
      );
      return account;
    }
  }
  line(`${ansi.red}✗ 登录超时（8 分钟），请重新执行${ansi.reset}`);
  return null;
}

/**
 * 旧入口（`xzh gateway weixin`）。**已废弃**：登录、登出、看状态全部并入 `xzh wechat`。
 *
 * 保留一个会说话的壳而不是直接删掉：老脚本 / 肌肉记忆还会敲它，
 * 静默失败最难受 —— 这里明确告诉用户新命令，并且退出码非 0 便于脚本发现。
 */
export async function weixinCommand(args: string[]): Promise<void> {
  const sub = (args[0] ?? "").trim().toLowerCase();
  line(
    `${ansi.yellow}✗ \`xzh gateway weixin\` 已取消${ansi.reset}` +
      `${ansi.gray}，微信相关设置统一走交互式命令：${ansi.reset}`,
  );
  line("");
  line(`  ${ansi.green}xzh wechat${ansi.reset}   ${ansi.gray}账号管理 / 用户与用户类型 / 频道状态${ansi.reset}`);
  line("");
  if (sub === "login" || sub === "logout" || sub === "status" || sub === "") {
    line(
      `${ansi.gray}  你刚敲的 \`${sub || "status"}\` 现在在 ${ansi.reset}` +
        `${ansi.green}xzh wechat → 账号管理${ansi.reset}${ansi.gray} 里。${ansi.reset}`,
    );
  }
  process.exitCode = 1;
}
