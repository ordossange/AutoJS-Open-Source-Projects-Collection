import { applyInit, planHasChanges, planInit, previewPlan, summarizePlan } from "../../init";
import { ansi } from "../../utils/ansi";
import { promptConfirm } from "../prompt";

/**
 * `xzh init` —— 扫描项目并生成 AGENTS.md 与 docs/ 目录摘要。
 *
 * 安全策略：
 * - 项目里既没有 `AGENTS.md` 也没有 `docs/` 时**直接创建**（没有可丢的内容）；
 * - 已存在时必须确认，确认后**整体替换**，旧 `docs/` 先备份成 `docs.bak-<时间戳>/`；
 * - `--force` / `--yes` 跳过确认（脚本 / CI 用），默认确认是「否」；
 * - `--dry-run` 只打印预览、不写盘；
 * - 默认调用当前配置的模型补全「职责 / 修改时注意 / 目录职责」（`--no-ai` 关闭，
 *   纯扫描骨架）；模型不可用 / 失败时自动回落骨架，不阻断写入。
 */

function colorize(line: string): string {
  if (line.trimStart().startsWith("+")) return `${ansi.green}${line}${ansi.reset}`;
  if (line.trimStart().startsWith("!")) return `${ansi.brightYellow}${line}${ansi.reset}`;
  if (line.trimStart().startsWith("- ")) return `${ansi.red}${line}${ansi.reset}`;
  if (line.trimStart().startsWith("·")) return `${ansi.gray}${line}${ansi.reset}`;
  return line;
}

function printHelp(): void {
  process.stdout.write(`
${ansi.bold}xzh init${ansi.reset} ${ansi.gray}—— 扫描项目并生成 AGENTS.md 与 docs/ 目录摘要${ansi.reset}

${ansi.bold}用法${ansi.reset}
  ${ansi.green}xzh init${ansi.reset}                 生成规范（首次直接创建；已存在则确认后整体替换）
  ${ansi.green}xzh init --dry-run${ansi.reset}       只预览将生成的内容，不写任何文件
  ${ansi.green}xzh init --force${ansi.reset}         不询问确认，直接整体替换（先备份）
  ${ansi.green}xzh init --yes${ansi.reset}           跳过确认（脚本 / CI）
  ${ansi.green}xzh init --no-ai${ansi.reset}         不调用模型（只用扫描骨架，结果确定可复现）

${ansi.bold}产出${ansi.reset}
  · AGENTS.md：重要提示 + 整体架构 + 「细节在哪」；
  · docs/：项目目录树的镜像摘要 —— 每个文件一页 docs/<原路径>.md，每个目录一份 INDEX.md；
  · 默认调用当前模型读源码片段，补全「文件职责 / 修改时注意 / 目录职责」；
    符号、相关测试、目录结构仍由扫描生成，模型输出无法解析 / 超时则回落扫描骨架；
  · 加 --no-ai 可完全跳过模型；
  · 整体替换前会备份：docs/ → docs.bak-<时间戳>/，AGENTS.md → AGENTS.md.bak-<时间戳>；
  · 重复运行是幂等的：内容没有变化时不写盘、不产生备份。
`);
}

export async function initCommand(args: string[]): Promise<void> {
  const flags = new Set(args);
  if (flags.has("--help") || flags.has("-h")) {
    printHelp();
    return;
  }

  const allowed = new Set([
    "--dry-run",
    "-n",
    "--force",
    "-f",
    "--yes",
    "-y",
    "--no-ai",
    "--ai",
  ]);
  const unknown = args.filter((arg) => !allowed.has(arg));
  if (unknown.length > 0) {
    process.stdout.write(
      `${ansi.red}未知参数：${unknown.join(" ")}${ansi.reset}\n` +
        `${ansi.gray}用法：xzh init [--dry-run] [--force] [--yes] [--no-ai]${ansi.reset}\n`,
    );
    process.exitCode = 1;
    return;
  }

  const dryRun = flags.has("--dry-run") || flags.has("-n");
  const yes = flags.has("--yes") || flags.has("-y") || flags.has("--force") || flags.has("-f");
  const useAi = !flags.has("--no-ai");

  const basePlan = planInit(process.cwd());
  process.stdout.write("\n");
  // 纯骨架已一致时直接结束（不调用模型）；现有文档含模型补全时，骨架一定「有变化」，
  // 需在 enrich（复用缓存、通常很快）之后用最终计划再判一次，避免误报「将替换」与 0 写入。
  if (!planHasChanges(basePlan)) {
    process.stdout.write(
      `${ansi.gray}项目规范已是最新，未修改任何文件。${ansi.reset}\n\n`,
    );
    return;
  }

  /** 调用模型补全说明；失败 / 无模型返回 undefined（保留扫描骨架） */
  const enrich = async (): Promise<
    Awaited<ReturnType<typeof import("../../init/ai").enrichProjectWithModel>>
  > => {
    if (!useAi) {
      process.stdout.write(`${ansi.gray}  · 已用 --no-ai 跳过模型补全（纯扫描骨架）${ansi.reset}\n`);
      // 类型占位：调用方只看 used / files / dirs；返回一个空结构即可
      return { files: {}, dirs: {}, used: false, analyzed: 0 };
    }
    const { enrichProjectWithModel } = await import("../../init/ai");
    process.stdout.write(`${ansi.gray}  · 正在用模型补全文件说明（可能需要几十秒）…${ansi.reset}\n`);
    const ai = await enrichProjectWithModel(basePlan.facts, {
      onProgress: (message) => {
        process.stdout.write(`${ansi.gray}    ${message}${ansi.reset}\n`);
      },
    });
    if (ai.used) {
      const total = ai.totalAnalyzable ? `/${ai.totalAnalyzable}` : "";
      const reused = ai.reused ? `，复用上次 ${ai.reused} 个` : "";
      const uncovered = ai.uncoveredDirs ?? [];
      const uncoveredText =
        uncovered.length > 0
          ? `；未补全目录 ${uncovered.length} 个：` +
            `${uncovered.slice(0, 8).join("、")}${uncovered.length > 8 ? " 等" : ""}` +
            "（保留扫描骨架，再次运行会继续补全）"
          : "";
      process.stdout.write(
        `${ansi.gray}  · 模型已补全 ${ai.analyzed}${total} 个文件说明${reused}` +
          `${ai.model ? `（${ai.model}）` : ""}` +
          `${ai.failedBatches ? `，${ai.failedBatches} 批失败已回落骨架` : ""}` +
          `${uncoveredText}${ansi.reset}\n`,
      );
    } else {
      process.stdout.write(
        `${ansi.gray}  · 未使用模型补全：${ai.error ?? "无结果"}（保留扫描骨架）${ansi.reset}\n`,
      );
    }
    return ai;
  };

  if (dryRun) {
    const ai = await enrich();
    const plan = ai.used ? planInit(basePlan.cwd, { ai }) : basePlan;
    for (const line of summarizePlan(plan)) {
      process.stdout.write(`${colorize(line)}\n`);
    }
    for (const preview of previewPlan(plan)) {
      process.stdout.write(
        `\n${ansi.bold}----- ${preview.relPath} -----${ansi.reset}\n`,
      );
      const content =
        preview.content.length > 4000
          ? `${preview.content.slice(0, 4000)}\n…（已截断）`
          : preview.content;
      process.stdout.write(`${content}\n`);
    }
    process.stdout.write(
      `${ansi.gray}\n预览结束，未写入任何文件。去掉 --dry-run 即按上述计划写入。${ansi.reset}\n\n`,
    );
    return;
  }

  const ai = await enrich();
  const plan = ai.used ? planInit(basePlan.cwd, { ai }) : basePlan;

  // 模型补全后（或缓存命中）可能与现有文档完全一致：不确认、不备份、不写盘
  if (!planHasChanges(plan)) {
    process.stdout.write(
      `${ansi.gray}项目规范已是最新，未修改任何文件。${ansi.reset}\n\n`,
    );
    return;
  }

  for (const line of summarizePlan(plan)) {
    process.stdout.write(`${colorize(line)}\n`);
  }

  // 首次初始化：没有可丢的内容，直接创建；已存在则必须确认
  if (plan.mode === "replace" && !yes) {
    const approved = await promptConfirm(
      `将整体替换 ${plan.cwd} 下的 AGENTS.md 与 docs/（旧内容先备份），继续？`,
      false,
    );
    if (!approved) {
      process.stdout.write(`${ansi.gray}已取消，未修改任何文件。${ansi.reset}\n\n`);
      return;
    }
  }

  let result;
  try {
    result = applyInit(plan);
  } catch (err) {
    process.stdout.write(
      `${ansi.red}写入失败：${err instanceof Error ? err.message : String(err)}${ansi.reset}\n\n`,
    );
    process.exitCode = 1;
    return;
  }

  process.stdout.write("\n");
  const created = result.written.filter((item) => item.action === "create").length;
  const replaced = result.written.filter((item) => item.action === "replace").length;
  process.stdout.write(
    `${ansi.green}✓ 已写入 ${result.written.length} 个文件（新建 ${created} · 替换 ${replaced}）` +
      `${result.removed > 0 ? `，移除旧文档 ${result.removed} 个` : ""}${ansi.reset}\n`,
  );
  for (const backup of result.backups) {
    process.stdout.write(`${ansi.gray}  备份：${backup}${ansi.reset}\n`);
  }
  process.stdout.write(
    `${ansi.gray}\n后续直接编辑 AGENTS.md 与 docs/；结构变化后重新运行 xzh init 会按当前项目整体重建。\n` +
      `手写内容请写在页面末尾「人工补充」的 xzh:manual 标记之间，重建时自动保留。${ansi.reset}\n\n`,
  );
}
