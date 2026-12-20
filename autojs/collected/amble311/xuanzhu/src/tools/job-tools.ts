import { describeJob, readFileTail, type JobProgress } from "./jobs";
import type { ToolContext, ToolDefinition, ToolResult } from "./types";

/**
 * `bash_output` / `bash_kill` —— 后台任务的查看与终止。
 *
 * `bash_job action=wait` 提供**阻塞等待**（2026-12-15 新增）：下载大文件时
 * 模型用 wait 挂起，返回时自动带进度与建议间隔 —— 比反复 output 轮询省轮次，
 * 也比「结束本轮等通知」适合 goal 自动模式（否则它会立刻又轮询起来）。
 * 长等待以 timeout_ms 分段（默认 120s，最大 600s），每次返回都刷新进度。
 */

function listJobs(ctx: ToolContext): string {
  const jobs = ctx.jobs?.list() ?? [];
  if (jobs.length === 0) {
    return "当前没有后台任务。用 bash 的 run_in_background=true 启动一个。";
  }
  return (
    `后台任务（共 ${jobs.length} 个）：\n` +
    jobs.map((job) => `- ${describeJob(job)}`).join("\n")
  );
}

export const bashOutputTool: ToolDefinition = {
  name: "bash_output",
  description:
    "查看后台任务输出。不传 job_id 列出全部；传 job_id 返回状态、进度与最近输出（默认末尾 4000 字符）。" +
    "运行中任务只保证「到目前为止」，完整结果结束时自动推送。",
  parameters: {
    type: "object",
    properties: {
      job_id: {
        type: "string",
        description: "后台任务 id（如 job-1）",
      },
      max_chars: {
        type: "integer",
        description: "最多返回字符数（默认 4000，上限 20000）",
      },
    },
    required: [],
  },
  async execute(args, ctx): Promise<ToolResult> {
    if (!ctx.jobs) {
      return { ok: false, content: "错误：当前环境没有后台任务。" };
    }
    const jobId = typeof args.job_id === "string" ? args.job_id.trim() : "";
    if (!jobId) {
      return { ok: true, content: listJobs(ctx), summary: "列出后台任务" };
    }

    const rawMax =
      typeof args.max_chars === "number" ? args.max_chars : undefined;
    const maxChars = Math.min(Math.max(200, rawMax ?? 4000), 20_000);
    const read = ctx.jobs.read(jobId, maxChars);
    if (!read) {
      return {
        ok: false,
        content: `错误：未知的后台任务 "${jobId}"。\n${listJobs(ctx)}`,
      };
    }

    const { job, text, truncated } = read;
    // 模型已经直接读到结论了：标记为已投递，避免下一轮再补一遍
    if (job.status === "done") ctx.jobs.markDelivered(job.id);
    const head = describeJob(job);
    const notes: string[] = [];
    if (job.status === "running") {
      // 自动合并等待（2026-12-15 用户要求）：弱模型不听「改用 wait」的指引，会一直
      // output 轮询。从第 4 次起，把这次查看变成**阻塞等待建议的时长**（按进度动态
      // 30~300s），返回时带等待后的最新进度 —— 轮询间隔由系统拉长，而不是中止目标。
      const pollCount = ctx.jobs.registerPoll(job.id);
      if (pollCount >= 3) {
        const progress = ctx.jobs.progress(job.id);
        const delayMs = Math.min(300_000, Math.max(30_000, suggestWaitSeconds(progress) * 1000));
        const waited = await ctx.jobs.wait(job.id, delayMs);
        if (waited.finished && waited.job) {
          return { ok: true, content: jobCompletionMessage(waited.job, maxChars), summary: `${job.id} 已完成` };
        }
        notes.push(
          `[已自动合并等待 ${Math.round(delayMs / 1000)}s 再刷新，以减少轮询次数]`,
        );
      } else {
        notes.push(
          "仍在运行：下面是截至目前的输出，完整结果会在结束时自动推送（不要轮询）。",
        );
      }
    }
    if (job.error) notes.push(`启动/终止异常：${job.error}`);
    if (truncated) {
      notes.push(
        `只显示末尾 ${maxChars} 字符；完整输出见 ${job.logFile}（可用 read_file 或 grep 回查）。`,
      );
    }
    if (job.status === "running") {
      const progress = ctx.jobs.progress(job.id);
      const line = progressLine(progress);
      if (line) notes.push(line);
      // 进度停滞 ≥5 分钟：轮询没有意义了，明确要求诊断（ok:false 让失败闸门兜底，
      // 相同的停滞提示不会反复推送）
      if (progress.percent !== undefined && progress.stalledMs >= 300_000) {
        return {
          ok: false,
          content:
            `${head}\n进度停滞 ${Math.round(progress.stalledMs / 60_000)} 分钟（${line ?? "无进度信息"}）。\n` +
            "反复查看不会有结果 —— 请诊断后处理：\n" +
            "· 检查网络 / 代理 / 换镜像源，必要时 bash_job action=kill 后修正命令重试；\n" +
            "· 或向用户说明卡住的原因与已尝试的方案。",
          summary: `${job.id} 进度停滞`,
        };
      }
    }
    const body = text.trim() ? text.trimEnd() : "（还没有输出）";
    return {
      ok: true,
      content: `${head}\n${notes.length > 0 ? `${notes.join("\n")}\n` : ""}\n${body}`,
      summary: `${job.id} ${job.status === "running" ? "运行中" : "已结束"}`,
    };
  },
};

export const bashKillTool: ToolDefinition = {
  name: "bash_kill",
  description:
    "终止一个后台任务（连同它派生的子进程）。任务若已结束会明确告知；" +
    "终止后的输出仍可用 bash_output 查看。",
  requiresConfirmation: true,
  parameters: {
    type: "object",
    properties: {
      job_id: { type: "string", description: "后台任务 id，如 job-2" },
    },
    required: ["job_id"],
  },
  async execute(args, ctx): Promise<ToolResult> {
    if (!ctx.jobs) {
      return { ok: false, content: "错误：当前环境没有后台任务。" };
    }
    const jobId = typeof args.job_id === "string" ? args.job_id.trim() : "";
    if (!jobId) return { ok: false, content: "错误：job_id 不能为空。" };
    const result = ctx.jobs.kill(jobId);
    return {
      ok: result.ok,
      content: result.ok
        ? `${result.message}\n终止前最后的输出可用 bash_output job_id=${jobId} 查看。`
        : `错误：${result.message}`,
      summary: result.ok ? `终止 ${jobId}` : "终止失败",
    };
  },
};

/**
 * 后台任务结束时注入对话的说明（由 Agent 在轮次之间推送）。
 *
 * 为什么用 `user` 角色：各协议的 tool 消息必须对应一次 tool_call，
 * 而这里没有；user 消息既能承载内容，又不破坏角色序列。
 */
export function jobCompletionMessage(
  job: {
    id: string;
    command: string;
    code: number | null;
    signal?: string | null;
    killed?: boolean;
    logFile: string;
    error?: string;
    /** 跨进程投递时日志可能已被清掉，用落盘时保存的末尾输出兜底 */
    outputTail?: string;
  },
  maxChars = 2500,
): string {
  const { text, truncated } = readFileTail(job.logFile, maxChars);
  const status = job.killed
    ? job.error
      ? `已被终止（${job.error}）`
      : "已被终止"
    : job.code === 0
      ? "已结束，退出码 0"
      : `已结束，退出码 ${job.code ?? job.signal ?? "未知"}`;
  const tail = text.trim()
    ? text.trimEnd()
    : job.outputTail?.trim()
      ? job.outputTail.trimEnd()
      : "（没有输出）";
  /**
   * 失败时把**错误行摘要在前**：长任务的 tail 往往被进度条刷满，真正的失败原因
   * （"does not match the SHA-256..."）埋在中间，模型只看尾部会得出「网络超时」
   * 这类错误结论（2026-12-15 strata 实测）。只在失败的任务上启用，避免误伤。
   */
  const excerpt =
    (job.code === null || job.code !== 0) && tail.includes("\n")
      ? tail
          .split("\n")
          .filter((line) =>
            /(error|fail|✗|\[X\]|cannot|could not|denied|refused|mismatch|fatal|traceback)/i.test(line),
          )
          .slice(-6)
      : [];
  const excerptBlock =
    excerpt.length > 0
      ? `⚠ 可能的失败原因（按关键词摘取）：\n${excerpt.join("\n")}\n\n`
      : "";
  return (
    `[后台任务完成] ${job.id}（\`${job.command}\`）${status}。\n` +
    excerptBlock +
    `最近输出${truncated ? `（只含末尾 ${maxChars} 字符，完整输出见 ${job.logFile}）` : ""}：\n` +
    `${tail}\n\n` +
    `请据此继续或收尾；需要完整输出用 bash_output job_id=${job.id}。`
  );
}

/** 把进度对象渲染成一行人类可读文本；没有任何可识别进度时返回 undefined */
function progressLine(progress: JobProgress & { stalledMs: number }): string | undefined {
  const parts: string[] = [];
  if (progress.percent !== undefined) parts.push(`已到 ${progress.percent}%`);
  if (progress.rate) parts.push(`速率 ${progress.rate}`);
  if (progress.eta) parts.push(`ETA ${progress.eta}`);
  if (progress.percent === undefined && parts.length === 0) return undefined;
  if (progress.percent !== undefined && progress.stalledMs >= 300_000) {
    parts.push(`进度已停滞 ${Math.round(progress.stalledMs / 60_000)} 分钟（可能网络中断 / 源站限速）`);
  }
  return `进度：${parts.join(" · ")}`;
}

/** 依据剩余百分比与停滞状态估算「下次等待多久」（秒） */
function suggestWaitSeconds(progress: JobProgress & { stalledMs: number }): number {
  if (progress.percent !== undefined && progress.stalledMs >= 300_000) return 60;
  if (progress.percent !== undefined) {
    const remaining = Math.max(0, 100 - progress.percent);
    return Math.min(300, Math.max(30, Math.round(remaining * 6)));
  }
  return 120;
}

/**
 * `bash_job action=wait` —— 阻塞等待后台任务结束或超时。
 *
 * 每次返回都带**当前进度**与**建议的下次等待间隔**（按剩余量与停滞状态动态调整）；
 * 任务提前完成立即返回完整结果（并标记已投递，避免再自动通知一次）。
 */
export const bashJobWaitTool: ToolDefinition = {
  name: "bash_job_wait",
  description: "阻塞等待后台任务（内部实现，经 bash_job action=wait 调用）",
  parameters: {
    type: "object",
    properties: {
      job_id: { type: "string" },
      timeout_ms: { type: "integer" },
      max_chars: { type: "integer" },
    },
    required: ["job_id"],
  },
  async execute(args, ctx): Promise<ToolResult> {
    if (!ctx.jobs) {
      return { ok: false, content: "错误：当前环境没有后台任务。" };
    }
    const jobId = typeof args.job_id === "string" ? args.job_id.trim() : "";
    if (!jobId) return { ok: false, content: "错误：wait 需要 job_id。" };
    const rawTimeout = typeof args.timeout_ms === "number" ? args.timeout_ms : 120_000;
    const timeoutMs = Math.min(Math.max(1_000, rawTimeout), 600_000);
    const rawMax = typeof args.max_chars === "number" ? args.max_chars : undefined;
    const maxChars = Math.min(Math.max(200, rawMax ?? 4000), 20_000);

    const existing = ctx.jobs.get(jobId);
    if (!existing) {
      return { ok: false, content: `错误：未知的后台任务 "${jobId}"。` };
    }
    if (existing.status === "done") {
      ctx.jobs.markDelivered(jobId);
      return { ok: true, content: jobCompletionMessage(existing, maxChars) };
    }

    const result = await ctx.jobs.wait(jobId, timeoutMs);
    if (result.finished && result.job) {
      return { ok: true, content: jobCompletionMessage(result.job, maxChars), summary: `${jobId} 已完成` };
    }

    const waitedSec = Math.round(timeoutMs / 1000);
    const progress = ctx.jobs.progress(jobId);
    const progressText = progressLine(progress) ?? "进度：输出里暂无可识别的进度信息";
    const suggestSec = suggestWaitSeconds(progress);
    const { text, truncated } = ctx.jobs.read(jobId, maxChars) ?? { text: "", truncated: false };
    const body = text.trim() ? text.trimEnd() : "（还没有输出）";
    return {
      ok: true,
      content:
        `[等待超时] ${jobId}（\`${existing.command}\`）仍在运行，已等待 ${waitedSec}s。\n` +
        `${progressText}\n` +
        `建议：${suggestSec}s 后再次 bash_job action=wait job_id=${jobId} timeout_ms=${Math.min(600_000, suggestSec * 1000 + 60_000)} ` +
        `继续等待（进度停滞时先排查网络 / 换镜像，必要时 action=kill 重试）。\n\n` +
        `${truncated ? `（只显示末尾 ${maxChars} 字符）\n` : ""}${body}`,
      summary: `${jobId} 运行中（已等待 ${waitedSec}s）`,
    };
  },
};

/**
 * `bash_job` —— 查看 / 等待 / 终止后台任务。
 *
 * 合并后 schema 只占一份；kill 的确认改为**动作级**判断（`action=kill` 且未自动批准时
 * 走 ctx.confirm），避免查看输出也要弹确认框。
 */
export const bashJobTool: ToolDefinition = {
  name: "bash_job",
  smallProfile: true,
  description:
    "后台任务管理。output（默认）：状态、进度与最近输出（不传 job_id 列出全部）。" +
    "wait：阻塞等待并返回进度（下载大文件用它，不要 output 轮询）。kill：终止任务。",
  aliases: [
    { name: "bash_output", args: { action: "output" } },
    { name: "bash_kill", args: { action: "kill" } },
  ],
  parameters: {
    type: "object",
    properties: {
      action: {
        type: "string",
        enum: ["output", "wait", "kill"],
        description: "output=查看；wait=等待；kill=终止",
      },
      job_id: { type: "string", description: "后台任务 id（如 job-1）" },
      timeout_ms: {
        type: "integer",
        description: "wait 的最长等待毫秒数（默认 120000，最大 600000）",
      },
      max_chars: { type: "integer", description: "output 最多返回字符数（默认 4000）" },
    },
    required: ["action"],
  },
  async execute(args, ctx): Promise<ToolResult> {
    if (args.action === "wait") return bashJobWaitTool.execute(args, ctx);
    if (args.action !== "kill") return bashOutputTool.execute(args, ctx);
    const jobId = typeof args.job_id === "string" ? args.job_id.trim() : "";
    if (!jobId) return { ok: false, content: "错误：kill 需要 job_id。" };
    if (!ctx.autoApprove && ctx.confirm) {
      const approved = await ctx.confirm({
        tool: "bash_job",
        title: `终止后台任务 ${jobId}？`,
        detail: "该任务及其派生的子进程会被终止。",
        danger: true,
      });
      if (!approved) return { ok: false, content: "已取消终止后台任务。" };
    }
    return bashKillTool.execute(args, ctx);
  },
};
