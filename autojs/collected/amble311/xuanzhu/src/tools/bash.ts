import { spawn } from "child_process";
import * as fs from "fs";
import * as path from "path";
import { expandHome } from "../utils/paths";
import { isProxyActive } from "../network/proxy";
import { estimateTokens, sliceToTokenBudget } from "../llm/context";
import { findSecretByValue, listSecrets, resolveSecret } from "../secrets/vault";
import type { ToolDefinition, ToolResult } from "./types";

const MAX_OUTPUT = 30000;
const DEFAULT_TIMEOUT = 120_000;
const MAX_TIMEOUT = 600_000;

interface RunResult {
  stdout: string;
  stderr: string;
  code: number | null;
  timedOut: boolean;
  aborted: boolean;
  /** 输出是否因为超过 MAX_OUTPUT 而被丢弃了一部分 */
  truncated: boolean;
}

/** 终止后等待管道冲刷 / 强杀兜底的时间 */
const KILL_GRACE_MS = 1500;

/**
 * 输出被截断时的提示（放在正文**最前面**，见 execute 里的说明）。
 *
 * 为什么必须让它可见：早期只是静默丢弃超限部分，于是「正常日志把上限占满、
 * 真正的报错在末尾被丢掉」时，模型看到的是一段没有错误的输出 + 退出码 0，
 * 会直接误判成功。
 */
const TRUNCATED_NOTE =
  `[输出被截断] 单条命令的捕获上限为 ${MAX_OUTPUT} 字符，**超出部分已丢弃** —— ` +
  `下面的内容并不完整（结尾的报错也可能在里面）。` +
  `需要完整内容时请把命令拆小，或先重定向到文件再用 read_file / grep 定位。`;

/**
 * 在子进程中执行命令。
 *
 * 三个必须处理的点：
 * 1. **可中断**：监听 `ctx.signal`，abort 时整组终止（此前完全忽略中断，
 *    用户 Ctrl+C 后命令仍会跑完，长命令等同无法中断）。
 * 2. **整组终止**：以 `detached: true` 启动成为独立进程组，用 `process.kill(-pid)`
 *    杀掉 shell 及其派生的全部子进程，避免留下孤儿。
 * 3. **不会永久挂起**：`close` 事件要等所有 stdio（含孙进程继承的管道）关闭才触发，
 *    管道/后台进程场景下可能永不触发。因此用 `exit` 事件 + 短延迟兜底 resolve。
 */
function runCommand(
  command: string,
  cwd: string,
  timeoutMs: number,
  signal?: AbortSignal,
  stdinSecret?: string,
): Promise<RunResult> {
  const feedStdin = typeof stdinSecret === "string" && stdinSecret.length > 0;
  return new Promise((resolve) => {
    if (signal?.aborted) {
      resolve({
        stdout: "",
        stderr: "命令已被中断（在执行前）。",
        code: null,
        timedOut: false,
        aborted: true,
        truncated: false,
      });
      return;
    }

    const isWindows = process.platform === "win32";
    // XZH_SHELL 可指定 POSIX shell（Windows 上常用 Git Bash / WSL 的 bash），
    // 用于绕过 cmd.exe 与技能命令不兼容的问题；默认仍按平台选择。
    const customShell = process.env.XZH_SHELL?.trim();
    const shell =
      customShell || (isWindows ? "cmd.exe" : process.env.SHELL || "bash");
    const args = customShell
      ? ["-lc", command]
      : isWindows
        ? ["/d", "/s", "/c", command]
        : ["-lc", command];

    const child = spawn(shell, args, {
      cwd,
      env: process.env,
      windowsHide: true,
      // 独立进程组：超时或中断时可以整组终止
      detached: !isWindows,
      // ⚠️ stdin 必须 **忽略**：bash 工具没有 stdin 参数，子进程永远等不到输入。
      // 之前用默认 pipe 且父进程从不 close，`sudo -S` / `cat` / `python input()` 这类
      // 读 stdin 的命令会一直挂到 120s 超时，表现为「xzh 整个终端卡住」
      // （尤其是问模型「sudo 密码是什么」时，它常会去跑 `sudo -S ...`）。
      stdio: [feedStdin ? "pipe" : "ignore", "pipe", "pipe"],
    });

    if (feedStdin && child.stdin) {
      // 命令可能不读 stdin 就退出，EPIPE 属于正常情况
      child.stdin.on("error", () => {});
      child.stdin.end(`${stdinSecret}\n`);
    }

    let stdout = "";
    let stderr = "";
    let timedOut = false;
    let aborted = false;
    let settled = false;
    let truncated = false;
    let idleTimer: NodeJS.Timeout | undefined;

    const killGroup = (sig: NodeJS.Signals): void => {
      const pid = child.pid;
      if (pid === undefined) return;
      try {
        process.kill(-pid, sig); // 负号表示进程组
      } catch {
        try {
          child.kill(sig);
        } catch {
          // 进程可能已退出
        }
      }
    };

    const finish = (code: number | null): void => {
      if (settled) return;
      settled = true;
      clearTimeout(timer);
      if (idleTimer) clearTimeout(idleTimer);
      signal?.removeEventListener("abort", onAbort);
      resolve({ stdout, stderr, code, timedOut, aborted, truncated });
    };

    /** 终止后若 close 迟迟不来，兜底 resolve，避免整个 Agent/TUI 卡死 */
    const forceFinishSoon = (): void => {
      if (idleTimer) clearTimeout(idleTimer);
      idleTimer = setTimeout(() => finish(null), KILL_GRACE_MS);
    };

    const onAbort = (): void => {
      aborted = true;
      killGroup("SIGKILL");
      forceFinishSoon();
    };

    const timer = setTimeout(() => {
      timedOut = true;
      killGroup("SIGKILL");
      forceFinishSoon();
    }, timeoutMs);

    signal?.addEventListener("abort", onAbort, { once: true });

    // 超限后**必须记下「被截断」这件事**：早期只是静默丢弃后续输出，
    // 于是命令前面的正常日志把上限占满、真正的报错在末尾被丢掉时，
    // 模型看到的就是一段「没有错误的输出 + 退出码 0」，直接误判成功。
    child.stdout?.on("data", (data: Buffer) => {
      if (stdout.length >= MAX_OUTPUT) {
        truncated = true;
        return;
      }
      stdout += data.toString();
      if (stdout.length >= MAX_OUTPUT) truncated = true;
    });
    child.stderr?.on("data", (data: Buffer) => {
      if (stderr.length >= MAX_OUTPUT) {
        truncated = true;
        return;
      }
      stderr += data.toString();
      if (stderr.length >= MAX_OUTPUT) truncated = true;
    });
    child.on("error", (err) => {
      stderr += String(err);
      finish(-1);
    });
    // exit 先于 close 触发；给它一个很短的窗口冲刷管道后就结束，
    // 不再无限等待可能永不触发的 close。
    child.on("exit", (code) => {
      if (idleTimer) clearTimeout(idleTimer);
      idleTimer = setTimeout(() => finish(code), 120);
    });
    child.on("close", (code) => finish(code));
  });
}

/**
 * 明显需要交互式输入的命令。
 *
 * xzh 的 bash 是**非交互 shell**（没有 TTY）：`su` / `passwd` / `vim` 这类命令会
 * 一直等密码或按键，直到工具超时才被杀掉 —— 用户看到的就是「命令超时」+
 * 一段 `Password:`，既浪费时间又容易误判成网络/工具故障（2026-10-25 实测）。
 * 这里在启动前直接拒绝，并给出非交互的替代做法。
 */
export interface InteractiveCommandOptions {
  /** 是否允许 sudo -S（用 stdin 提供密码）。默认 true；`xzh config privileged off` 后为 false */
  allowPrivilegedAuth?: boolean;
}

export function interactiveCommandName(
  command: string,
  options: InteractiveCommandOptions = {},
): string | undefined {
  const allowAuth = options.allowPrivilegedAuth !== false;
  // 按 shell 分隔符切段，只看每段的第一个词（避免把 `echo su` / `grep passwd` 也拦掉）
  const segments = command.split(/(?:&&|\|\||[;|\n(){}])/);
  for (const raw of segments) {
    const segment = raw
      .trim()
      // 去掉前置的环境变量赋值（FOO=bar sudo ...）
      .replace(/^(?:[A-Za-z_][A-Za-z0-9_]*=(?:'[^']*'|"[^"]*"|\S+)\s+)+/, "");
    const name = /^([A-Za-z0-9_.-]+)/.exec(segment)?.[1]?.toLowerCase();
    if (!name) continue;
    if (
      ["su", "passwd", "vim", "vi", "nano", "less", "more", "top", "htop"].includes(
        name,
      )
    ) {
      return name;
    }
    // sudo 在无 TTY 时会等密码直到超时。
    // -n（NOPASSWD）始终放行；-S 在允许使用特权密码时放行（密码通过管道传入），
    // 否则只允许 -n。裸 sudo 一定拦：它需要 TTY，必然等到超时。
    if (name === "sudo") {
      if (/(^|\s)(-n|--non-interactive)(\s|$)/.test(segment)) continue;
      if (allowAuth && /(^|\s)(-S|--stdin)(\s|$)/.test(segment)) continue;
      return "sudo";
    }
  }
  return undefined;
}

/**
 * 判断输出是否像「外网不可达」。
 *
 * 只做提示，不自动改命令：git/npm/curl 的报错格式随版本变化，
 * 这里宁可漏报也不误判成本地命令失败。
 */
export function looksLikeNetworkFailure(output: string): boolean {
  const text = output.toLowerCase();
  return [
    "could not resolve host",
    "name or service not known",
    "temporary failure in name resolution",
    "getaddrinfo",
    "network is unreachable",
    "connection timed out",
    "connection reset",
    "failed to connect",
    "ssl connect error",
    "proxy connect",
    "econnreset",
    "etimedout",
    "无法解析主机",
    "连接超时",
  ].some((keyword) => text.includes(keyword));
}

/**
 * 把超长输出完整落盘，上下文里只留摘要。
 *
 * 为什么不能直接丢掉：测试/构建日志的真正报错常在末尾，截断后模型容易误判成功。
 * 落盘后给模型一个路径，需要时用 read_file / grep 回查，既不占窗口也不丢证据。
 */
function saveOutputArtifact(
  dir: string | undefined,
  command: string,
  stdout: string,
  stderr: string,
  truncated = false,
): string | undefined {
  if (!dir) return undefined;
  try {
    fs.mkdirSync(dir, { recursive: true });
    const stamp = new Date().toISOString().replace(/[:.]/g, "-");
    const file = path.join(
      dir,
      `${stamp}-bash-${Math.random().toString(36).slice(2, 8)}.log`,
    );
    fs.writeFileSync(
      file,
      `$ ${command}\n\n${stdout}${stderr ? `\n[stderr]\n${stderr}` : ""}\n` +
        (truncated ? "\n[note] 原始输出超过单次捕获上限，artifact 也只含已捕获的部分。\n" : ""),
      "utf8",
    );
    return file;
  } catch {
    return undefined;
  }
}


/**
 * `stdin_secret` 解析失败时的完整指引。
 *
 * 2026-12-15 实测：模型把**密码本身**（`stdin_secret: "ame212"`）当成凭据引用，
 * 收到一句模糊报错后反复重试 / 乱存记忆，形成死循环。这里把「错在哪、有哪些凭据、
 * label 是否重名、值是否已存过」一次说清，让它下一轮就能用对 id。
 */
function stdinSecretHelp(ref: string): string {
  const entries = listSecrets();
  const available =
    entries.length === 0
      ? "（加密凭据库目前是空的；用 memory_write 写入密码类内容会自动创建）"
      : entries
          .slice(0, 5)
          .map((entry) => `· ${entry.id}（label: ${entry.label}）`)
          .join("\n") + (entries.length > 5 ? `\n· … 共 ${entries.length} 条` : "");

  const looksLikePassword = !ref.startsWith("sec_");
  const sameLabel = looksLikePassword
    ? entries.filter((entry) => entry.label.toLowerCase() === ref.trim().toLowerCase())
    : [];
  const ambiguous =
    sameLabel.length > 1
      ? `\n注意：label \`${ref.trim()}\` 有 ${sameLabel.length} 条同名凭据，不能用 label 解析，必须用完整 id。`
      : "";

  const byValue = findSecretByValue(ref);
  const valueMatch = byValue
    ? `\n你填的内容与已存凭据 **${byValue.id}**（label: ${byValue.label}）的值一致 —— ` +
      `那它是密码本身，不是引用。改用 \`stdin_secret: "${byValue.id}"\` 重试即可。`
    : "";

  return (
    `错误：stdin_secret 需要凭据 id（sec_xxx）或**唯一** label，\`${ref}\` 不是已有凭据。` +
    (looksLikePassword ? "它看起来是**密码本身**被填进了 stdin_secret。" : "") +
    `\n\n已存凭据（只有 id 与 label，不含值）：\n${available}${ambiguous}${valueMatch}\n\n` +
    "· 用对 id 后重试；确实要保存新密码时用 memory_write（会自动加密并返回 sec_xxx）；" +
    "不要把明文密码写进命令或记忆。"
  );
}



/**
 * 危险删除守卫：拦截 `rm -r` 指向**会话工作目录**或 `.xuanzhu`（项目记忆）的命令。
 *
 * 背景（2026-12-15 strata 会话）：模型想重新克隆仓库，见目录非空就直接
 * `rm -rf <cwd>/.xuanzhu && rm -rf strata`——把玄猪自己的项目记忆删了。
 * .xuanzhu 是项目记忆与配置，删掉后历史经验全部丢失且无法恢复；工作目录被删
 * 则后续所有工具都会失效。这两类目标一律拒绝执行，并给出正确做法。
 *
 * 只拦 `rm` 且带递归参数的情况；`rm file.txt`、`rm -rf /tmp/xxx` 照常放行。
 */
export function dangerousDeletion(command: string, cwd: string): string | null {
  const cwdResolved = path.resolve(cwd);
  const segments = command.split(/&&|\|\||;|\||\n/);
  for (const segment of segments) {
    const tokens = segment
      .trim()
      .split(/\s+/)
      .map((token) => token.replace(/^["']|["']$/g, ""));
    const rmIndex = tokens.findIndex((token) => token === "rm" || token.endsWith("/rm"));
    if (rmIndex === -1) continue;
    const args = tokens.slice(rmIndex + 1);
    const recursive = args.some(
      (token) =>
        /^-\w*r/i.test(token) || token === "--recursive" || (token.startsWith("-") && token.includes("r")),
    );
    if (!recursive) continue;
    const targets = args.filter((token) => !token.startsWith("-"));
    for (const raw of targets) {
      const expanded = raw.startsWith("~") ? expandHome(raw) : raw;
      const resolved = path.isAbsolute(expanded)
        ? path.resolve(expanded)
        : path.resolve(cwd, expanded);
      if (
        resolved === cwdResolved ||
        cwdResolved.startsWith(`${resolved}${path.sep}`)
      ) {
        return (
          `错误：已拒绝执行 —— 这条命令会删除当前会话的工作目录（${resolved}）。\n` +
          "· 工作目录被删后，玄猪在这个项目里的记忆、配置与所有相对路径操作都会失效；\n" +
          "· 如果想重新克隆仓库：先克隆到**子目录**（git clone <url> <名字>），不要清理外层目录。"
        );
      }
      const isMemoryDir =
        resolved === path.join(cwdResolved, ".xuanzhu") ||
        resolved.endsWith(`${path.sep}.xuanzhu`) ||
        raw.includes(".xuanzhu");
      if (isMemoryDir) {
        return (
          `错误：已拒绝执行 —— 这条命令会删除玄猪的项目记忆目录（${resolved}）。\n` +
          "· .xuanzhu 里是项目记忆（memory/）与配置，删掉后积累的经验全部丢失且无法恢复；\n" +
          "· 确要重置项目记忆：退出后在真实终端手动执行，或运行 xzh init 重建；\n" +
          "· 如果只是想重新克隆仓库：克隆到子目录（git clone <url> <名字>），不要动 .xuanzhu。"
        );
      }
    }
  }
  return null;
}

export const bashTool: ToolDefinition = {
  name: "bash",
  description:
    "在终端中执行 shell 命令并返回输出（测试 / 构建 / 安装依赖 / git 等）。" +
    "非交互式 shell；长时间运行的命令请设置 timeout。",
  requiresConfirmation: true,
  danger: true,
  smallProfile: true,
  parameters: {
    type: "object",
    properties: {
      command: { type: "string", description: "要执行的 shell 命令" },
      timeout: {
        type: "integer",
        description: "超时毫秒数（默认 120000，上限 600000）",
      },
      cwd: {
        type: "string",
        description: "命令执行目录（可选，默认当前工作目录）",
      },
      run_in_background: {
        type: "boolean",
        description:
          "立即返回、不阻塞；结束自动通知，不要轮询；看输出 / 终止用 bash_job。",
      },
      stdin_secret: {
        type: "string",
        description:
          "凭据 id（sec_xxx）或唯一 label；写入子进程 stdin（供 `sudo -S` 等），命令里不要写明文。",
      },
    },
    required: ["command"],
  },
  async execute(args, ctx): Promise<ToolResult> {
    const command = typeof args.command === "string" ? args.command : "";
    if (!command.trim()) {
      return { ok: false, content: "错误：command 不能为空" };
    }

    // 危险删除守卫：最先检查，避免任何前置分支绕过
    const deletionBlock = dangerousDeletion(command, ctx.cwd);
    if (deletionBlock) {
      return { ok: false, content: deletionBlock };
    }

    // 交互式命令没有 TTY，会一直等到超时（如 `su` 等密码）。提前失败并给出替代方案。
    const allowAuth = ctx.allowPrivilegedAuth !== false;
    const stdinSecretRef =
      typeof args.stdin_secret === "string" ? args.stdin_secret.trim() : "";
    if (stdinSecretRef && !allowAuth) {
      return {
        ok: false,
        content:
          "错误：当前配置禁止使用 sudo / SSH 密码（xzh config privileged off），" +
          "不能通过 stdin_secret 注入凭据。",
      };
    }
    if (stdinSecretRef && args.run_in_background === true) {
      return {
        ok: false,
        content:
          "错误：stdin_secret 只支持前台命令；后台任务没有可注入 stdin 的通道。" +
          "请去掉 run_in_background 后重试。",
      };
    }
    let stdinSecret: string | undefined;
    if (stdinSecretRef) {
      const resolved = resolveSecret(stdinSecretRef);
      if (!resolved) {
        return {
          ok: false,
          content: stdinSecretHelp(stdinSecretRef),
        };
      }
      stdinSecret = resolved.value;
    }
    const interactive = interactiveCommandName(command, {
      allowPrivilegedAuth: allowAuth,
    });
    if (interactive) {
      if (interactive === "sudo") {
        return {
          ok: false,
          content:
            `错误：\`sudo\` 在非交互 shell 中会等待密码直到超时。\n` +
            (allowAuth
              ? `需要密码时：已保存的凭据请用 \`stdin_secret\` + \`sudo -S <命令>\`；` +
                `临时也可 \`printf '%s\\n' "密码" | sudo -S <命令>\`；` +
                `若系统已配置 NOPASSWD，直接用 \`sudo -n <命令>\` 即可。`
              : `当前配置禁止使用 sudo 密码（xzh config privileged off），只允许 \`sudo -n\` 或让用户在真实终端执行。`),
        };
      }
      return {
        ok: false,
        content:
          `错误：\`${interactive}\` 需要交互式输入（密码 / 按键），而 xzh 的 bash 是` +
          `非交互 shell，会一直等待直到超时。\n` +
          `请在真实终端里手动执行；需要提权时用 \`sudo -n\` 或（允许时）\`sudo -S\`。`,
      };
    }

    let cwd = ctx.cwd;
    if (typeof args.cwd === "string" && args.cwd) {
      const expanded = expandHome(args.cwd);
      cwd = path.isAbsolute(expanded) ? expanded : path.resolve(ctx.cwd, expanded);
    }

    // —— 后台任务：立刻返回，结束后由 Agent 主动通知 ——
    if (args.run_in_background === true) {
      if (!ctx.jobs) {
        return {
          ok: false,
          content:
            "错误：当前环境不支持后台任务" +
            (ctx.spawnAgent ? "（子代理没有后台任务注册表：子代理结束后进程没有归属）。" : "。") +
            "请改用前台执行并设置合适的 timeout。",
        };
      }
      const started = ctx.jobs.start(command, cwd);
      if (!started.job) {
        return { ok: false, content: `错误：无法启动后台任务：${started.error}` };
      }
      const job = started.job;
      if (job.error) {
        return {
          ok: false,
          content: `错误：后台任务 ${job.id} 启动失败：${job.error}`,
        };
      }
      return {
        ok: true,
        content:
          `已转入后台：${job.id}（pid ${job.pid ?? "未知"}）\n` +
          `日志：${job.logFile}\n` +
          `它结束后会**自动把结果推送给你**，不要轮询 ` +
          `（除非需要中途排查，才用 bash_job action=output job_id=${job.id}）。\n` +
          `若不再需要它，用 bash_job action=kill job_id=${job.id} 终止。`,
        summary: `后台 ${job.id}`,
      };
    }

    const rawTimeout =
      typeof args.timeout === "number" ? args.timeout : DEFAULT_TIMEOUT;
    const timeout = Math.min(Math.max(1000, rawTimeout), MAX_TIMEOUT);

    const result = await runCommand(
      command,
      cwd,
      timeout,
      ctx.signal,
      stdinSecret,
    );

    const limit = Math.max(1000, ctx.limits?.maxOutputChars ?? MAX_OUTPUT);
    const stdout = result.stdout.trimEnd();
    const stderr = result.stderr.trimEnd();
    const full = [stdout, stderr ? `[stderr]\n${stderr}` : ""]
      .filter(Boolean)
      .join("\n\n");

    const artifact =
      full.length > limit
        ? saveOutputArtifact(
            ctx.limits?.artifactDir,
            command,
            stdout,
            stderr,
            result.truncated,
          )
        : undefined;

    const parts: string[] = [];
    if (artifact) {
      // 大输出只给摘要 + 路径：既保住报错证据，又不占上下文
      const shorten = (line: string): string =>
        line.length > 200 ? `${line.slice(0, 200)}…` : line;
      const lines = stdout.split("\n");
      const head = lines.slice(0, 8).map(shorten).join("\n");
      const tail =
        lines.length > 16 ? lines.slice(-8).map(shorten).join("\n") : "";
      parts.push(
        `[完整输出已保存] ${full.length} 字符 → ${artifact}\n` +
          `[摘要]\n${head}${tail ? `\n…\n${tail}` : ""}`,
      );
      if (stderr) {
        parts.push(
          `[stderr 摘要]\n${stderr.split("\n").slice(0, 4).map(shorten).join("\n")}`,
        );
      }
      if (result.truncated) {
        parts.push("[捕获上限] 原始输出超过单次捕获上限，artifact 也只含已捕获部分。");
      }
    } else {
      if (stdout) parts.push(stdout);
      if (stderr) parts.push(`[stderr]\n${stderr}`);
    }
    if (result.aborted) {
      parts.push("[中断] 命令已被用户中断，其进程组已终止。");
    }
    if (result.timedOut) {
      parts.push(`[警告] 命令在 ${timeout}ms 后超时并被终止。`);
    }
    if (result.code !== 0 && looksLikeNetworkFailure(full)) {
      parts.push(
        isProxyActive()
          ? "[网络提示] 已启用 xzh vpn 全局代理，但命令仍然外网失败。先运行 " +
              "`xzh vpn` 菜单中测试代理；代理正常时不要重复 load_skill v2ray。"
          : "[网络提示] 命令看起来因外网不可达而失败。若本机已有 v2ray / Clash / sing-box，" +
              "请先 load_skill v2ray，按指南探测本地代理后重试；" +
              "用代理时只对当前命令临时设置 HTTP_PROXY / HTTPS_PROXY / ALL_PROXY，" +
              "并设置 NO_PROXY=127.0.0.1,localhost。",
      );
    }
    parts.push(`[退出码] ${result.code ?? "未知"}`);

    const output = parts.join("\n\n");
    // 字符上限之外再按 token 兜底：30k 英文 ≈ 8.6k token，30k 中文 ≈ 30k token，
    // 只按字符截断时中文明明「没超上限」却能把半个窗口吃掉。
    let content =
      (!artifact && result.truncated ? `${TRUNCATED_NOTE}\n\n` : "") +
      output.slice(0, artifact ? limit : MAX_OUTPUT);
    const tokenCap = ctx.limits?.maxResultTokens;
    if (tokenCap && estimateTokens(content) > tokenCap) {
      content =
        sliceToTokenBudget(content, tokenCap) +
        `\n\n[按上下文预算截断] 单条结果上限约 ${tokenCap} tokens；` +
        (artifact
          ? `完整输出见 ${artifact}。`
          : "完整输出请重定向到文件后用 read_file / grep 查看。");
    }
    return {
      ok: result.code === 0 && !result.timedOut && !result.aborted,
      content,
      summary: result.aborted
        ? "已中断"
        : result.timedOut
          ? "超时"
          : result.code === 0
            ? "执行成功"
            : `退出码 ${result.code}`,
    };
  },
};
