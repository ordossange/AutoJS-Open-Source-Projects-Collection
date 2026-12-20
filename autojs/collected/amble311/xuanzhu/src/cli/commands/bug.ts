import * as fs from "fs";
import * as path from "path";
import { loadConfig, redactConfig } from "../../config/store";
import { ansi } from "../../utils/ansi";
import {
  errorReportsDir,
  listErrorReports,
  MAX_ERROR_REPORTS,
} from "../../utils/error-reports";
import {
  clearDiagLog,
  diagLogPath,
  readDiagLogTail,
  sanitizeDiagText,
} from "../../utils/diag-log";
import { getBugReportsDir, getCrashLogPath, getErrorsDir } from "../../utils/paths";
import { listSessions, loadSessionMessages } from "../../core/sessions";
import { VERSION } from "../../utils/version";
import { promptConfirm } from "../prompt";

/**
 * `xzh bug` / `xzh logs` —— bug 收集工具。
 *
 * `xzh bug` 把排查问题所需的一切打成一个**单文件反馈包**（Markdown + 内嵌 JSON）：
 *   环境（版本/node/平台/工作目录）→ 配置摘要（脱敏）→ 最近错误报告（含错误前面的
 *   运行事件面包屑）→ 最近诊断事件（`state/diag.jsonl`）→ 当前项目最近会话片段 →
 *   crash.log → 其他日志位置提示。
 * 用户反馈问题时直接把这个文件交给维护者（或喂给 AI 修 bug）即可，不用再一条条问现场。
 *
 * `xzh logs` 用来直接看/清诊断事件日志（排障时实时观察）。
 */

function out(text: string): void {
  process.stdout.write(`${text}\n`);
}

function fail(message: string): void {
  process.stderr.write(`${ansi.red}${message}${ansi.reset}\n`);
  process.exitCode = 1;
}

/** ISO 时间 → 本地 `MM-DD HH:MM:SS` */
function shortTime(iso: string): string {
  const date = new Date(iso);
  if (Number.isNaN(date.getTime())) return iso;
  const pad = (value: number) => String(value).padStart(2, "0");
  return (
    `${pad(date.getMonth() + 1)}-${pad(date.getDate())} ` +
    `${pad(date.getHours())}:${pad(date.getMinutes())}:${pad(date.getSeconds())}`
  );
}

/** 文件名安全的时间戳（本地时间）：`YYYYMMDD-HHmmss` */
function fileStamp(now = new Date()): string {
  const pad = (value: number) => String(value).padStart(2, "0");
  return (
    `${now.getFullYear()}${pad(now.getMonth() + 1)}${pad(now.getDate())}-` +
    `${pad(now.getHours())}${pad(now.getMinutes())}${pad(now.getSeconds())}`
  );
}

/** 把自由文本裁短并脱敏（会话 / crash 日志用） */
function clip(text: string, limit: number): string {
  const clean = sanitizeDiagText(String(text ?? "").replace(/\s+/g, " ").trim());
  return clean.length > limit ? `${clean.slice(0, limit)}…` : clean;
}

export interface BugBundleOptions {
  /** 诊断事件尾部条数（默认 120） */
  events?: number;
  /** 最近会话消息条数（默认 10） */
  sessionMessages?: number;
  /** 错误报告全文份数（默认 5） */
  reports?: number;
  cwd?: string;
  now?: Date;
}

/** 生成反馈包正文（纯函数，便于测试） */
export function buildBugBundle(options: BugBundleOptions = {}): {
  text: string;
  stats: { reports: number; events: number; sessionMessages: number; hasCrash: boolean };
} {
  const cwd = options.cwd ?? process.cwd();
  const now = options.now ?? new Date();
  const eventsLimit = options.events ?? 120;
  const sessionLimit = options.sessionMessages ?? 10;
  const reportLimit = options.reports ?? 5;

  const sections: string[] = [];
  sections.push("# 玄猪（xzh）问题反馈包");
  sections.push(
    [
      `- 生成时间：${now.toISOString()}`,
      `- 版本：xzh v${VERSION}`,
      `- 运行环境：Node ${process.version} · ${process.platform} ${process.arch} · PID ${process.pid}`,
      `- 工作目录：${cwd}`,
    ].join("\n"),
  );

  // 1. 配置摘要（脱敏：API Key 打码）
  try {
    const config = loadConfig();
    const redacted = JSON.stringify(redactConfig(config), null, 2);
    sections.push("## 配置摘要（已脱敏）\n\n```json\n" + redacted.slice(0, 8000) + "\n```");
  } catch (err) {
    sections.push(
      `## 配置摘要\n\n读取配置失败：${clip(err instanceof Error ? err.message : String(err), 300)}`,
    );
  }

  // 2. 错误报告（全部列出摘要 + 最近 N 份全文）
  const reports = listErrorReports();
  {
    const lines: string[] = [
      `## 错误报告（共 ${reports.length}/${MAX_ERROR_REPORTS} 份；目录：${errorReportsDir()}）`,
    ];
    if (reports.length === 0) {
      lines.push("（暂无错误报告）");
    } else {
      lines.push("", "### 摘要");
      reports.forEach((report, index) => {
        lines.push(
          `${index + 1}. [${report.kind}${report.tool ? ` · ${report.tool}` : ""}] ` +
            `[${report.category}] ×${report.count} · 最后 ${report.lastTime} · ${clip(report.message, 140)}`,
        );
      });
      lines.push("", `### 最近 ${Math.min(reportLimit, reports.length)} 份全文`);
      for (const report of reports.slice(0, reportLimit)) {
        lines.push("", `#### ${report.signature}`, "```json", JSON.stringify(report, null, 2), "```");
      }
    }
    sections.push(lines.join("\n"));
  }

  // 3. 最近诊断事件（diag.jsonl 尾部）
  const eventLines = readDiagLogTail(eventsLimit);
  sections.push(
    `## 最近诊断事件（${eventLines.length} 条，来自 ${diagLogPath()}）\n\n` +
      (eventLines.length > 0
        ? "```jsonl\n" + eventLines.join("\n") + "\n```"
        : "（暂无诊断事件 —— 可能还没运行过新版本，或日志已清空）"),
  );

  // 4. 当前项目最近会话片段
  const sessions = listSessions(cwd);
  let sessionMessagesIncluded = 0;
  {
    const lines: string[] = ["## 最近会话片段"];
    const latest = sessions[0];
    if (!latest) {
      lines.push("（当前目录没有会话记录）");
    } else {
      const messages = loadSessionMessages(latest.file);
      const tail = messages.slice(-sessionLimit);
      sessionMessagesIncluded = tail.length;
      lines.push(
        `文件：${latest.file}（开始于 ${latest.startedAt ?? "未知"}，共 ${messages.length} 条消息）`,
        "",
      );
      for (const message of tail) {
        const toolNote = message.toolCalls?.length
          ? ` [工具: ${message.toolCalls.map((call) => call.name).join("、")}]`
          : "";
        const content = clip(message.content ?? "", 300);
        lines.push(
          `- [${message.role}${message.name ? `:${message.name}` : ""}]${toolNote} ${content}`,
        );
      }
    }
    sections.push(lines.join("\n"));
  }

  // 5. crash.log
  let hasCrash = false;
  try {
    const crash = fs.readFileSync(getCrashLogPath(), "utf8").trim();
    if (crash) {
      hasCrash = true;
      sections.push(
        "## crash.log（最近 2000 字）\n\n```text\n" +
          sanitizeDiagText(crash.slice(-2000)) +
          "\n```",
      );
    }
  } catch {
    // 没有 crash.log 是正常情况
  }

  // 6. 其他日志位置提示
  sections.push(
    [
      "## 其他日志位置",
      "",
      "- gateway 日志（systemd）：`journalctl --user -u xzh-gateway.service -n 200 --no-pager`",
      "- gateway 手动启动日志：`~/.xzh_gateway/logs/gateway.log`",
      `- 未送达 / 未读队列：\`~/.xzh_gateway/run/outbox.json\`、\`digest.jsonl\``,
      `- 看门狗日志：\`${path.join(getErrorsDir(), "watchdog.log")}\``,
      `- 会话存档：\`~/.xzh/data/sessions/<项目>/\``,
      "- 在终端里直接看诊断事件：`xzh logs [N]`；看错误报告：`xzh errors`",
    ].join("\n"),
  );

  return {
    text: `${sections.join("\n\n")}\n`,
    stats: {
      reports: reports.length,
      events: eventLines.length,
      sessionMessages: sessionMessagesIncluded,
      hasCrash,
    },
  };
}

/** `xzh bug`：生成并保存反馈包 */
export async function bugCommand(args: string[]): Promise<void> {
  if (args.includes("--help") || args.includes("-h")) {
    printBugHelp();
    return;
  }
  const toStdout = args.includes("--stdout");
  let outFile: string | undefined;
  let events: number | undefined;
  for (let index = 0; index < args.length; index += 1) {
    const arg = args[index];
    if (arg === "-o" || arg === "--out") {
      outFile = args[index + 1];
      index += 1;
    } else if (arg.startsWith("--out=")) {
      outFile = arg.slice("--out=".length);
    } else if (arg === "--events") {
      const value = Number.parseInt(args[index + 1] ?? "", 10);
      if (Number.isFinite(value) && value > 0) events = value;
      index += 1;
    }
  }

  const bundle = buildBugBundle({ events });
  if (toStdout && !outFile) {
    process.stdout.write(bundle.text);
    return;
  }

  const target =
    outFile && outFile.trim()
      ? path.resolve(outFile.trim())
      : path.join(getBugReportsDir(), `xzh-bug-${fileStamp()}.md`);
  try {
    fs.mkdirSync(path.dirname(target), { recursive: true });
    fs.writeFileSync(target, bundle.text, "utf8");
  } catch (err) {
    fail(`写入反馈包失败：${err instanceof Error ? err.message : String(err)}`);
    return;
  }
  out(`${ansi.green}✓ 已生成问题反馈包${ansi.reset}${ansi.gray}：${target}${ansi.reset}`);
  out(
    `${ansi.gray}  包含：错误报告 ${bundle.stats.reports} 份、诊断事件 ${bundle.stats.events} 条、` +
      `会话片段 ${bundle.stats.sessionMessages} 条${bundle.stats.hasCrash ? "、crash.log" : ""}；` +
      `约 ${bundle.text.length} 字（已脱敏）${ansi.reset}`,
  );
  out(`${ansi.gray}  反馈问题时把这个文件交给维护者 / AI 即可。${ansi.reset}`);
}

/** `xzh logs`：查看 / 清理诊断事件日志 */
export async function logsCommand(args: string[]): Promise<void> {
  const [sub, ...rest] = args;
  if (sub === "help" || sub === "-h" || sub === "--help") {
    printLogsHelp();
    return;
  }
  if (sub === "path") {
    out(diagLogPath());
    return;
  }
  if (sub === "clear" || sub === "rm") {
    const yes = rest.includes("--yes") || rest.includes("-y");
    if (
      !yes &&
      !(await promptConfirm(`清空诊断事件日志（${diagLogPath()}）？`, false))
    ) {
      out(`${ansi.gray}已取消。${ansi.reset}`);
      return;
    }
    out(clearDiagLog() ? "已清空诊断事件日志。" : "清空失败。");
    return;
  }

  const limit = Number.parseInt(sub ?? "", 10);
  const count = Number.isFinite(limit) && limit > 0 ? limit : 30;
  const lines = readDiagLogTail(count);
  if (lines.length === 0) {
    out(`${ansi.gray}还没有诊断事件（${diagLogPath()}）。${ansi.reset}`);
    return;
  }
  out(
    `${ansi.bold}诊断事件${ansi.reset} ${ansi.gray}（最近 ${lines.length} 条，${diagLogPath()}）${ansi.reset}`,
  );
  for (const line of lines) {
    try {
      const event = JSON.parse(line) as Record<string, unknown>;
      const { t, kind, ...restFields } = event;
      const when = typeof t === "string" ? shortTime(t) : "?";
      const body = Object.keys(restFields).length > 0 ? ` ${JSON.stringify(restFields)}` : "";
      out(
        `${ansi.gray}${when}${ansi.reset} ${ansi.cyan}${String(kind ?? "?")}${ansi.reset}` +
          `${ansi.gray}${body.length > 220 ? `${body.slice(0, 220)}…` : body}${ansi.reset}`,
      );
    } catch {
      out(line);
    }
  }
}

function printBugHelp(): void {
  out(`${ansi.bold}xzh bug${ansi.reset} —— 生成问题反馈包（方便收集 bug 用于修复）
  ${ansi.green}xzh bug${ansi.reset}                 生成反馈包并保存到 ~/.xzh/state/bug-reports/
  ${ansi.green}xzh bug -o <文件>${ansi.reset}       指定输出文件
  ${ansi.green}xzh bug --stdout${ansi.reset}        直接打印到终端
  ${ansi.green}xzh bug --events 200${ansi.reset}    调整附带诊断事件条数（默认 120）

${ansi.gray}反馈包内容：环境信息、配置摘要（已脱敏）、错误报告（附出错前运行事件）、
最近诊断事件、当前项目最近会话片段、crash.log（如有）。${ansi.reset}`);
}

function printLogsHelp(): void {
  out(`${ansi.bold}xzh logs${ansi.reset} —— 查看 / 清理运行诊断事件（~/.xzh/state/diag.jsonl）
  ${ansi.green}xzh logs [N]${ansi.reset}        打印最近 N 条诊断事件（默认 30）
  ${ansi.green}xzh logs path${ansi.reset}       打印诊断日志路径
  ${ansi.green}xzh logs clear [--yes]${ansi.reset}  清空诊断日志

${ansi.gray}诊断事件记录：模型调用（耗时/输入规模/错误/回退）、工具调用结果、
上下文压缩、中止原因、错误报告写入等，已经密钥脱敏与大小滚动（2MB）。${ansi.reset}`);
}
