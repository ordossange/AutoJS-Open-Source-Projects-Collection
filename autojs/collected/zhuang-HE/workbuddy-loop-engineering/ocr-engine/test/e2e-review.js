// test/e2e-review.js
// End-to-end code review test: fusion-sync-enhancer/index.js

import { handler as mergerHandler } from "../tools/comment_merger.js";
import { handler as fmtHandler } from "../tools/result_formatter.js";
import { writeFileSync } from "fs";

// Simulated Phase 4 review output (Agent would produce these)
const reviewComments = [
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 69, end_line: 70,
    severity: "medium", category: "quality",
    title: "空 catch 块吞没错误",
    description: "_loadState() 中的 catch 块为空，JSON 解析失败时静默忽略，可能导致状态文件损坏后无法感知。",
    existing_code: 'try { if (fs.existsSync(p)) this.state = JSON.parse(fs.readFileSync(p, "utf8")); } catch (e) { }',
    suggestion_code: 'try { if (fs.existsSync(p)) this.state = JSON.parse(fs.readFileSync(p, "utf8")); } catch (e) { console.error("[FSE] Failed to load state:", e.message); }',
    confidence: 0.95
  },
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 84, end_line: 93,
    severity: "high", category: "quality",
    title: "computeFileHashes 数据结构污染",
    description: "catch 块中返回 'ERR:message' 字符串作为 hash 值，破坏了 hashes 对象一致性——错误字符串可能被当作合法 hash 进行比对。",
    existing_code: 'catch (e) { hashes[f.name] = "ERR:" + e.message; }',
    suggestion_code: 'catch (e) { console.error("Hash failed for", f.name, e.message); } // skip failed files',
    confidence: 0.90
  },
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 78, end_line: 92,
    severity: "medium", category: "performance",
    title: "scanDirectory 双重 statSync 调用",
    description: "scanDirectory 对每个文件调用两次 statSync（一次在 scanDirectory，一次在 computeFileHashes 的 readFileSync 前）。建议合并为单次 stat。",
    existing_code: "files.push({ name: e.name, path: fp, size: fs.statSync(fp).size, mtime: fs.statSync(fp).mtimeMs });",
    suggestion_code: "const st = fs.statSync(fp); files.push({ name: e.name, path: fp, size: st.size, mtime: st.mtimeMs });",
    confidence: 0.85
  },
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 240, end_line: 250,
    severity: "low", category: "maintainability",
    title: "健康阈值硬编码",
    description: "24h/12h 同步间隔阈值、5 个冲突阈值、扣分值都是硬编码数字。建议提取为配置常量方便调优。",
    existing_code: "if (hoursSince > 24) { score -= 30; ... } else if (hoursSince > 12) { score -= 15; ... }",
    suggestion_code: "const THRESHOLDS = { syncError24h: 24, syncWarn12h: 12, scorePenalty: { stale: 30, delayed: 15 } };",
    confidence: 0.70
  },
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 291, end_line: 295,
    severity: "high", category: "quality",
    title: "ConflictResolver merge 策略给出虚假合并",
    description: "merge 策略仅拼接两方内容前 200 字节，非真正的语义合并。若自动采用可能导致数据丢失。",
    existing_code: 'merge: () => ({ action: "merge", reason: "两方内容合并", merged: `[WB] ${source.content.substring(0, 200)}\n---\n[HM] ${target.content.substring(0, 200)}` })',
    suggestion_code: 'merge: () => ({ action: "merge", reason: "实验性合并，仅拼接前200字符，非语义合并", merged: `...`, experimental: true })',
    confidence: 0.88
  },
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 361, end_line: 368,
    severity: "medium", category: "maintainability",
    title: "CLI 参数解析脆弱",
    description: "使用 args.indexOf('--direction') + 1 方式解析参数，不支持 --direction=both 格式。",
    existing_code: 'const direction = args.includes("--direction") ? args[args.indexOf("--direction") + 1] : "both";',
    suggestion_code: 'function parseArg(args, name, def) { const i = args.indexOf(name); return i >= 0 && i + 1 < args.length ? args[i + 1] : def; }',
    confidence: 0.75
  },
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 349, end_line: 350,
    severity: "low", category: "maintainability",
    title: "462 行单文件过大",
    description: "FusionSyncEnhancer 类 + ConflictResolver 类 + CLI 全部在一个文件。建议拆分为 lib/FusionSyncEnhancer.js + lib/ConflictResolver.js + cli.js。",
    existing_code: "// All 462 lines in one file — 3 logical modules",
    suggestion_code: "// Split: lib/FusionSyncEnhancer.js (~300L), lib/ConflictResolver.js (~40L), cli.js (~120L)",
    confidence: 0.65
  },
  {
    path: "plugins/fusion-sync-enhancer/index.js",
    start_line: 113, end_line: 128,
    severity: "medium", category: "quality",
    title: "detectChanges 除零保护不充分",
    description: "当 sourceFiles 为空时，Math.max(..., 1) 将除数设为 1，产生 100% 的误导性 changePercent。建议直接返回空结果。",
    existing_code: "changePercent: Math.round((...) / Math.max(Object.keys(sourceHashes).length, 1) * 100)",
    suggestion_code: "if (Object.keys(sourceHashes).length === 0) return { ...summary: { total: 0, changePercent: 0 } };",
    confidence: 0.82
  }
];

// Phase 5b: Merge & deduplicate
const merged = await mergerHandler({
  comments: reviewComments,
  min_confidence: 0.6,
  sort_by: "severity"
});
console.log("=== Phase 5b: Comment Merger ===");
console.log("Original:", merged.original_count, "| Merged:", merged.merged_count, "| Dupes:", merged.duplicate_count);
console.log("By severity:", JSON.stringify(merged.stats.by_severity));
console.log("By category:", JSON.stringify(merged.stats.by_category));

// Phase 6: Format report
const report = await fmtHandler({
  merged_comments: merged.merged,
  repo_name: "workbuddy-mcp-servers",
  from_ref: "HEAD~1",
  to_ref: "HEAD",
  format: "markdown",
  stats: { totalFiles: 1, totalInsertions: 462, totalDeletions: 0 },
  token_usage: { input_tokens: 5800, output_tokens: 1200, total_tokens: 7000 }
});

// Write report
const reportPath = "C:/Users/庄赫/.workbuddy/output/code-review-report-2026-06-24.md";
writeFileSync(reportPath, report.report);
console.log("\nReport saved to:", reportPath);
console.log("Report size:", report.report.length, "chars,", report.comment_count, "issues");

// Also output JSON version
const jsonReport = await fmtHandler({
  merged_comments: merged.merged,
  repo_name: "workbuddy-mcp-servers",
  from_ref: "HEAD~1",
  to_ref: "HEAD",
  format: "json",
  stats: { totalFiles: 1, totalInsertions: 462, totalDeletions: 0 }
});
const jsonPath = "C:/Users/庄赫/.workbuddy/output/code-review-report-2026-06-24.json";
writeFileSync(jsonPath, JSON.stringify(jsonReport.data, null, 2));
console.log("JSON report saved to:", jsonPath);
