import { ansi } from "../utils/ansi";
import {
  gatewayHome,
  gatewayPaths,
  isDefaultGatewayHome,
} from "../gateway/paths";
import {
  autostartStatus,
  gatewayStatus,
  installAutostart,
  restartGateway,
  startGateway,
  stopGateway,
  systemdManaged,
  uninstallAutostart,
} from "../gateway/service";
import { runGateway, tailGatewayLog } from "../gateway/server";
import { collectDoctor } from "../gateway/doctor";
import {
  describeContextPolicy,
  formatContextHours,
  parseContextHours,
  readContextPolicy,
  writeContextHours,
} from "../gateway/context";
import { httpTokenPath } from "../gateway/auth";
import { weixinCommand } from "./weixin";

function line(text = ""): void {
  process.stdout.write(`${text}\n`);
}

function printStatus(): void {
  const status = gatewayStatus();
  const home = gatewayHome();
  const { logFile } = gatewayPaths(home);
  if (!status.running) {
    line(`${ansi.gray}gateway：${ansi.reset}${ansi.yellow}未运行${ansi.reset}`);
    if (status.stale) {
      line(`${ansi.gray}  有残留状态文件（进程已退出），下次启动会自动清理${ansi.reset}`);
    }
  } else {
    const state = status.state!;
    const uptime = Math.max(0, Math.round((Date.now() - Date.parse(state.startedAt)) / 1000));
    const hours = Math.floor(uptime / 3600);
    const minutes = Math.floor((uptime % 3600) / 60);
    line(
      `${ansi.gray}gateway：${ansi.reset}${ansi.green}运行中${ansi.reset}` +
        `${ansi.gray} pid ${state.pid} · 已运行 ${hours > 0 ? `${hours} 小时 ` : ""}${minutes} 分钟` +
        ` · 端口 ${state.port}${ansi.reset}`,
    );
    line(`${ansi.gray}  目录 ${state.cwd}${ansi.reset}`);
    if (state.model) line(`${ansi.gray}  模型 ${state.model}${ansi.reset}`);
    if (state.lastError) {
      line(`${ansi.yellow}  最近错误：${state.lastError}${ansi.reset}`);
    }
    if (state.pushBlocked) {
      line(`${ansi.yellow}  推送暂停：${state.pushBlocked}${ansi.reset}`);
    }
    if (status.heartbeatStale) {
      const minutes = Math.max(1, Math.round((status.heartbeatAgeMs ?? 0) / 60_000));
      line(
        `${ansi.red}  ⚠ 心跳 ${minutes} 分钟未更新：事件循环可能卡死（SIGTERM 不会被执行）${ansi.reset}` +
          `${ansi.gray}，建议 ${ansi.reset}xzh gateway restart${ansi.gray}（会先强杀再启动）${ansi.reset}`,
      );
    }
    line(`${ansi.gray}  健康检查：${ansi.reset}curl -s http://127.0.0.1:${state.port}/health`);
  }
  line(
    systemdManaged()
      ? `${ansi.gray}  日志 ${ansi.reset}journalctl --user -u xzh-gateway -n 50 --no-pager`
      : `${ansi.gray}  日志 ${logFile}${ansi.reset}`,
  );
  line(`${ansi.gray}  排查：${ansi.reset}xzh gateway doctor`);
  line(`${ansi.gray}  ${describeContextPolicy(readContextPolicy())}${ansi.reset}`);
  const auto = status.autostart;
  if (!auto.supported) {
    line(`${ansi.gray}  开机自启：${ansi.reset}${ansi.gray}${auto.reason ?? "不支持"}${ansi.reset}`);
  } else {
    line(
      `${ansi.gray}  开机自启：${ansi.reset}` +
        (auto.enabled
          ? `${ansi.green}已启用${ansi.reset}${ansi.gray}（${auto.path}）${ansi.reset}`
          : `${ansi.yellow}未启用${ansi.reset}${ansi.gray}（xzh gateway autostart on）${ansi.reset}`),
    );
  }
}

/**
 * `xzh gateway doctor`：一句话结论 + 关键状态 + 最近日志。
 *
 * 结论在最上面：用户报「微信没收到」时，看第一行就知道是进程、登录态、
 * 长轮询、推送窗口还是队列的问题。
 */
function printDoctor(): void {
  const report = collectDoctor();
  line(`${report.ok ? ansi.green : ansi.red}${report.verdict}${ansi.reset}`);
  line();
  const label: Record<string, string> = {
    ok: `${ansi.green}✓${ansi.reset}`,
    warn: `${ansi.yellow}!${ansi.reset}`,
    bad: `${ansi.red}✗${ansi.reset}`,
    info: `${ansi.gray}·${ansi.reset}`,
  };
  for (const item of report.lines) {
    line(`${label[item.level] ?? "·"} ${item.text}`);
  }
  if (report.log) {
    line("");
    line(`${ansi.gray}最近日志：${ansi.reset}`);
    for (const row of report.log.split("\n")) line(`${ansi.gray}  ${row}${ansi.reset}`);
  }
}

function printStartFailure(error: string | undefined, label = "gateway 启动失败"): void {
  line(`${ansi.red}✗ ${label}：${error ?? "未知原因"}${ansi.reset}`);
  // systemd 托管时 stdout 在 journal 里，`gateway.log` 只会停在最后一次手动启动 ——
  // 拿它当「最近日志」会把人带到几周前的记录上（2026-12-13 实测）。
  if (systemdManaged()) {
    line(
      `${ansi.gray}  查看 systemd 日志：${ansi.reset}journalctl --user -u xzh-gateway -n 50 --no-pager\n` +
        `${ansi.gray}  服务状态：${ansi.reset}systemctl --user status xzh-gateway.service`,
    );
    return;
  }
  const tail = tailGatewayLog(gatewayHome(), 8);
  if (tail) {
    line(`${ansi.gray}最近日志：\n${tail}${ansi.reset}`);
  }
}

export async function gatewayCommand(args: string[]): Promise<void> {
  const sub = (args[0] ?? "").trim().toLowerCase();

  // 常驻进程本体（systemd / detached 拉起时用；手动跑就是前台调试）
  if (sub === "run") {
    await runGateway();
    return;
  }

  if (sub === "weixin") {
    await weixinCommand(args.slice(1));
    return;
  }

  if (sub === "stop") {
    const result = await stopGateway();
    if (!result.ok) {
      line(`${ansi.red}✗ 停止失败：${result.error}${ansi.reset}`);
      return;
    }
    line(
      result.stopped
        ? `${ansi.green}✓ gateway 已停止${ansi.reset}`
        : `${ansi.gray}gateway 本来就没在运行${ansi.reset}`,
    );
    if (result.viaSystemd) {
      line(`${ansi.gray}  （由 systemd 托管：systemctl --user stop xzh-gateway 同样有效）${ansi.reset}`);
    }
    return;
  }

  if (sub === "restart") {
    const result = await restartGateway();
    if (!result.ok) {
      printStartFailure(result.error, "gateway 重启失败");
      return;
    }
    line(
      `${ansi.green}✓ gateway 已重启${ansi.reset}` +
        `${ansi.gray} pid ${result.state?.pid} · 端口 ${result.state?.port}${ansi.reset}`,
    );
    if (result.viaSystemd) {
      line(`${ansi.gray}  （由 systemd 托管：xzh-gateway.service）${ansi.reset}`);
    }
    return;
  }

  if (sub === "status") {
    printStatus();
    return;
  }

  /**
   * `xzh gateway context [小时|off]`：微信频道上下文**闲置自动截断**策略。
   *
   * 默认 6 小时；写 `~/.xzh_gateway/context.json`，下一条消息即生效（无需重启）；
   * 环境变量 `XZH_GATEWAY_CONTEXT_HOURS` 优先（写文件时会提示）。
   */
  if (sub === "context") {
    const input = (args.slice(1).join(" ") ?? "").trim();
    if (!input || input.toLowerCase() === "status") {
      line(`${ansi.gray}${describeContextPolicy(readContextPolicy())}${ansi.reset}`);
      line(
        `${ansi.gray}  用法：xzh gateway context <小时|off>（默认 6；0/off 关闭；示例 0.5）${ansi.reset}`,
      );
      return;
    }
    const hours = parseContextHours(input);
    if (hours === undefined) {
      line(
        `${ansi.red}✗ 无法识别：${input}${ansi.reset}${ansi.gray}（示例：6、0.5、off）${ansi.reset}`,
      );
      return;
    }
    const policy = writeContextHours(hours);
    if (policy.source === "env") {
      line(
        `${ansi.yellow}! 已写入 context.json，但环境变量 XZH_GATEWAY_CONTEXT_HOURS 优先${ansi.reset}` +
          `${ansi.gray}（当前生效：${formatContextHours(policy.hours)}）${ansi.reset}`,
      );
      return;
    }
    line(`${ansi.green}✓ ${describeContextPolicy(policy)}${ansi.reset}`);
    line(`${ansi.gray}  对下一条消息生效，无需重启 gateway。${ansi.reset}`);
    return;
  }

  if (sub === "autostart") {
    const action = (args[1] ?? "status").trim().toLowerCase();
    const current = autostartStatus();
    if (!current.supported) {
      line(`${ansi.yellow}当前平台不支持自动安装：${current.reason}${ansi.reset}`);
      return;
    }
    if (action === "off") {
      const result = uninstallAutostart();
      line(
        result.ok
          ? `${ansi.green}✓ 已关闭开机自启${ansi.reset}`
          : `${ansi.red}✗ 关闭失败：${result.error}${ansi.reset}`,
      );
      return;
    }
    if (action === "on") {
      const result = installAutostart();
      if (!result.ok) {
        line(`${ansi.red}✗ 安装失败：${result.error}${ansi.reset}`);
        if (result.path) line(`${ansi.gray}  可手动检查：${result.path}${ansi.reset}`);
        return;
      }
      line(
        `${ansi.green}✓ 已启用开机自启${ansi.reset}${ansi.gray}（${result.path}）${ansi.reset}`,
      );
      if (process.platform === "linux") {
        line(
          `${ansi.gray}  远程/无桌面登录时还需要一次：loginctl enable-linger ${process.env.USER ?? "$USER"}${ansi.reset}`,
        );
      } else if (process.platform === "win32") {
        line(
          `${ansi.gray}  登录后由 wscript 隐藏拉起（崩溃 3 秒后自动重试）；关闭用 xzh gateway autostart off${ansi.reset}`,
        );
      }
      return;
    }
    printStatus();
    return;
  }

  if (sub === "doctor") {
    printDoctor();
    return;
  }

  if (sub && sub !== "start") {
    line(
      `${ansi.gray}用法：xzh gateway（启动）· stop · restart · status · doctor · ` +
        `context [小时|off] · autostart [on|off]${ansi.reset}${ansi.gray}（微信设置已移到 ${ansi.reset}` +
        `${ansi.green}xzh wechat${ansi.reset}${ansi.gray}）${ansi.reset}`,
    );
    return;
  }

  // 默认：启动
  const result = await startGateway();
  if (!result.ok) {
    printStartFailure(result.error);
    return;
  }
  line(
    `${ansi.green}✓ gateway ${result.started ? "已启动" : "已在运行"}${ansi.reset}` +
      `${ansi.gray} pid ${result.state?.pid} · 端口 ${result.state?.port} · 目录 ${gatewayHome()}${ansi.reset}`,
  );
  if (result.viaSystemd) {
    // 装了开机自启就必须走 systemd：自己 spawn 会绕过它、抢不到锁，
    // 表现为「systemctl 一直 restarting、版本停在旧版」。
    line(
      `${ansi.gray}  由 systemd 托管（xzh-gateway.service）：停止/重启请用 ` +
        `xzh gateway stop|restart 或 systemctl --user ...${ansi.reset}`,
    );
  }
  line(`${ansi.gray}  健康检查 curl -s http://127.0.0.1:${result.state?.port}/health${ansi.reset}`);
  line(
    `${ansi.gray}  发消息 POST /message 需要令牌：` +
      `-H "Authorization: Bearer $(cat ${httpTokenPath(gatewayHome())})"${ansi.reset}`,
  );
  line(`${ansi.gray}  排查 xzh gateway doctor · 未读巡检请在对话里发 /xj${ansi.reset}`);

  // 首次启动顺手装开机自启（用户要求默认开启）；失败只提示，不影响服务。
  // 只在默认目录时才装：自定义目录（调试/多实例）不该改写 systemd。
  const auto = autostartStatus();
  if (auto.supported && !auto.enabled && isDefaultGatewayHome()) {
    const installed = installAutostart();
    if (installed.ok) {
      line(`${ansi.gray}  已启用开机自启（${installed.path}）${ansi.reset}`);
    } else {
      line(
        `${ansi.yellow}  开机自启未启用：${installed.error}${ansi.reset}` +
          `${ansi.gray}（服务不受影响，可稍后 xzh gateway autostart on）${ansi.reset}`,
      );
    }
  }
}
