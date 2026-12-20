import * as crypto from "crypto";
import * as fs from "fs";
import * as path from "path";
import { activeModelEntry, loadConfig } from "../config/store";
import { createProvider } from "../llm";
import type { LLMProvider, StreamChunk } from "../llm/types";
import { getStateSubdir } from "../utils/paths";
import type { InitAiEnrichment } from "./generate";
import type { ProjectFacts, ProjectFileInfo } from "./scan";

/**
 * `/init` 的**模型补全**（2026-12-16）。
 *
 * 背景：纯扫描只能从注释 / 导出符号归纳出「导出 foo、bar 等」这类机械说明；
 * 对已经开发到一半的项目，骨架页的「职责 / 修改时注意」基本是待补充。
 * 这里把源文件的开头片段 + 导出符号分批交给模型，让模型补全：
 * - 每个文件的一句话职责与 0~3 条注意事项（不变量 / 边界 / 易踩坑）；
 * - 每个目录的一句话职责（写入目录 INDEX 与 AGENTS.md 架构表）。
 *
 * 设计边界：
 * - **补全而非重写**：符号列表、相关测试、目录结构仍由扫描生成；
 * - **fail-open**：模型不可用 / 输出无法解析 / 超时 → 该批保留扫描骨架，不阻断 `/init`；
 * - **有预算**：限制分析文件数、批次数与总时长，避免大项目把本地单槽模型压死；
 * - **只输出 JSON**：解析失败按整批丢弃，不把模型的自由文本写进文档。
 */

export interface InitAiResult extends InitAiEnrichment {
  /** 是否至少有一批成功解析并补全 */
  used: boolean;
  /** 被模型补全过程成功写回的文件数 */
  analyzed: number;
  model?: string;
  error?: string;
  /** 失败的批次数（部分成功时用于提示） */
  failedBatches?: number;
  /** 项目内可送模型分析的源码文件总数（用于显示实际覆盖率） */
  totalAnalyzable?: number;
  /** 没有任何文件被成功补全的目录（保留扫描骨架；"." 表示项目根） */
  uncoveredDirs?: string[];
  /** 其中复用上次模型补全缓存的文件数（不消耗模型请求） */
  reused?: number;
}

export interface InitAiOptions {
  /** 测试注入；生产由配置里的当前模型创建 */
  provider?: LLMProvider;
  modelLabel?: string;
  signal?: AbortSignal;
  onProgress?: (message: string) => void;
  /** 最多分析多少个文件（默认 96，均匀覆盖各目录） */
  maxFiles?: number;
  /** 最多发出多少次模型请求（默认 12） */
  maxRequests?: number;
  /** 单次请求超时（默认 90s） */
  timeoutMs?: number;
  /** 全部分析的总时间预算（默认 240s） */
  maxTotalMs?: number;
  /** 补全缓存文件；不传时：注入 provider 的测试不读写缓存，生产写全局 state 下的缓存 */
  cacheFile?: string;
}

const DEFAULT_MAX_FILES = 96;
const DEFAULT_MAX_REQUESTS = 12;
const DEFAULT_TIMEOUT_MS = 90_000;
const DEFAULT_TOTAL_MS = 240_000;
const MAX_FILES_PER_BATCH = 8;
const MAX_CHARS_PER_BATCH = 14_000;
const MAX_FILE_EXCERPT = 1_600;
const MAX_TOKENS = 1_500;
const SUMMARY_MAX = 120;
const NOTE_MAX = 120;

/* ------------------------------------------------------------------ */
/* 模型补全缓存（按文件内容 hash）：重复运行 init 时已补全的不再请求， */
/* 预算让给未覆盖的文件 —— 多跑几次即可逐步覆盖全仓。                   */
/* ------------------------------------------------------------------ */

interface CacheEntry {
  hash: string;
  summary?: string;
  notes?: string[];
}

interface AiCacheData {
  version: number;
  projects: Record<string, { files: Record<string, CacheEntry> }>;
}

const CACHE_VERSION = 1;

/** 默认缓存文件：`<XZH_HOME>/state/init-ai-cache.json`（XZH_HOME 重定向时自然隔离） */
function defaultCacheFile(): string {
  return path.join(getStateSubdir(), "init-ai-cache.json");
}

function projectCacheKey(root: string): string {
  return crypto.createHash("sha1").update(path.resolve(root)).digest("hex");
}

function fileContentHash(root: string, rel: string): string | null {
  try {
    const content = fs.readFileSync(path.join(root, rel), "utf8");
    return crypto.createHash("sha1").update(content).digest("hex");
  } catch {
    return null;
  }
}

function loadProjectCache(cacheFile: string, root: string): Record<string, CacheEntry> {
  try {
    const parsed = JSON.parse(fs.readFileSync(cacheFile, "utf8")) as Partial<AiCacheData>;
    if (!parsed || parsed.version !== CACHE_VERSION || !parsed.projects) return {};
    const bucket = parsed.projects[projectCacheKey(root)];
    const files = bucket?.files;
    if (!files || typeof files !== "object") return {};
    const valid: Record<string, CacheEntry> = {};
    for (const [rel, raw] of Object.entries(files as Record<string, unknown>)) {
      if (!raw || typeof raw !== "object") continue;
      const entry = raw as { hash?: unknown; summary?: unknown; notes?: unknown };
      if (typeof entry.hash !== "string") continue;
      const summary = typeof entry.summary === "string" ? entry.summary : "";
      const notes = Array.isArray(entry.notes)
        ? entry.notes.filter((note): note is string => typeof note === "string")
        : [];
      if (!summary && notes.length === 0) continue;
      valid[rel] = {
        hash: entry.hash,
        ...(summary ? { summary } : {}),
        ...(notes.length > 0 ? { notes } : {}),
      };
    }
    return valid;
  } catch {
    return {};
  }
}

function saveProjectCache(
  cacheFile: string,
  root: string,
  entries: Record<string, CacheEntry>,
): void {
  try {
    let data: AiCacheData = { version: CACHE_VERSION, projects: {} };
    try {
      const parsed = JSON.parse(fs.readFileSync(cacheFile, "utf8")) as Partial<AiCacheData>;
      if (parsed && parsed.version === CACHE_VERSION && parsed.projects && typeof parsed.projects === "object") {
        data = { version: CACHE_VERSION, projects: parsed.projects };
      }
    } catch {
      // 缓存损坏时重建
    }
    data.projects[projectCacheKey(root)] = { files: entries };
    fs.mkdirSync(path.dirname(cacheFile), { recursive: true });
    const tmp = `${cacheFile}.${process.pid}.tmp`;
    fs.writeFileSync(tmp, JSON.stringify(data, null, 2), "utf8");
    fs.renameSync(tmp, cacheFile);
  } catch {
    // 缓存写失败不影响补全结果
  }
}

/** 值得让模型读的源码 / 脚本扩展名（配置 / 锁文件 / 文档用扫描摘要即可） */
const ANALYZABLE_EXTS = new Set([
  ".ts",
  ".tsx",
  ".mts",
  ".cts",
  ".js",
  ".jsx",
  ".mjs",
  ".cjs",
  ".py",
  ".go",
  ".rs",
  ".java",
  ".kt",
  ".kts",
  ".scala",
  ".rb",
  ".php",
  ".cs",
  ".c",
  ".cc",
  ".cpp",
  ".h",
  ".hpp",
  ".swift",
  ".dart",
  ".lua",
  ".r",
  ".sh",
  ".bash",
  ".zsh",
  ".sql",
  ".vue",
  ".svelte",
]);

const SYSTEM_PROMPT = `你是资深软件工程师，正在为项目文档补全「职责 / 修改时注意」。
输入是一批文件的路径、已提取的导出符号与开头片段。只能依据片段里看得到的内容判断；不确定就保守概括（例如「处理 xxx 的工具函数」），严禁编造片段中没有的功能、数据来源、依赖或调用方。
输入片段末尾出现的 \`…（已截断）\` 只是系统截取提示，**不是文件内容或缺陷**：不要把它写进 summary / notes（例如不要写「片段被截断」「实际逻辑不可见」「改动前先确认完整实现」）。
输出必须是 JSON（不要 markdown 代码块、不要任何解释），严格按这个结构：
{"files":[{"path":"<输入中的原样路径>","summary":"一句话职责（≤60 字，动宾结构，不要以「这个文件」开头）","notes":["不变量 / 边界 / 容易踩的坑（最多 3 条，每条 ≤80 字；看不出来就空数组）"]}]}
files 必须覆盖输入的每一个 path，path 原样照抄。`;

/** 单个文件是否值得送模型（排除测试产物 / 声明文件 / 压缩文件） */
function isAnalyzable(file: ProjectFileInfo): boolean {
  const ext = path.posix.extname(file.rel).toLowerCase();
  if (!ANALYZABLE_EXTS.has(ext)) return false;
  if (file.rel.endsWith(".d.ts") || file.rel.endsWith(".min.js")) return false;
  return true;
}

function isTestFile(rel: string): boolean {
  return (
    /(^|\/)(test|tests|__tests__)\//.test(rel) ||
    /\.(test|spec)\.[a-z0-9]+$/i.test(rel)
  );
}

/** 清洗模型返回的一行文本：折叠空白、去列表前缀、截断长度 */
function cleanLine(value: unknown, max: number): string {
  if (typeof value !== "string") return "";
  const text = value
    .replace(/\r/g, " ")
    .replace(/\s+/g, " ")
    .replace(/^[-*•\d.、)\s]+/, "")
    .trim();
  if (!text) return "";
  return text.length > max ? `${text.slice(0, max - 1)}…` : text;
}

function normalizeRelPath(value: unknown): string {
  if (typeof value !== "string") return "";
  return value
    .trim()
    .replace(/^[`"']+|[`"']+$/g, "")
    .replace(/^\.\//, "")
    .replace(/\\/g, "/");
}

interface BatchFile {
  rel: string;
  symbols: string[];
  excerpt: string;
}

interface AiBatch {
  /** 本批涉及的目录（跨目录混合，保证预算有限时也能覆盖多个目录）；项目根为空串 */
  dirs: string[];
  files: BatchFile[];
}

/** 文件所在目录（项目根为空串） */
function dirOfRel(rel: string): string {
  const dir = path.posix.dirname(rel);
  return dir === "." ? "" : dir;
}

function readExcerpt(root: string, file: ProjectFileInfo): string {
  try {
    const raw = fs.readFileSync(path.join(root, file.rel), "utf8");
    const text = raw.replace(/\r\n/g, "\n");
    if (!text.trim()) return "";
    return text.length > MAX_FILE_EXCERPT
      ? `${text.slice(0, MAX_FILE_EXCERPT)}\n…（已截断）`
      : text;
  } catch {
    return "";
  }
}

/**
 * 选文件并分批（纯函数，便于测试）：
 * - 在各目录之间**轮流**取文件，保证每个目录都能覆盖到（不会只分析排在最前面的目录）；
 * - 测试文件排在同目录源码之后；
 * - **按轮询后的文件顺序组批**（跨目录混合）：原来按目录分组再截取前 N 批，
 *   总时长预算一到，排在前面的目录包圆、`src/core` 等核心目录一次都轮不到；
 * - 每批 ≤8 个文件且片段总长 ≤14000 字符。
 */
export function buildAiBatches(
  facts: ProjectFacts,
  maxFiles = DEFAULT_MAX_FILES,
  skip?: Set<string>,
): AiBatch[] {
  const groups = new Map<string, ProjectFileInfo[]>();
  for (const file of facts.files) {
    if (!isAnalyzable(file)) continue;
    if (skip?.has(file.rel)) continue;
    const list = groups.get(file.dir) ?? [];
    list.push(file);
    groups.set(file.dir, list);
  }

  const keys = [...groups.keys()].sort((a, b) => a.localeCompare(b));
  for (const key of keys) {
    groups.get(key)!.sort((a, b) => {
      const testDiff = Number(isTestFile(a.rel)) - Number(isTestFile(b.rel));
      return testDiff !== 0 ? testDiff : a.rel.localeCompare(b.rel);
    });
  }

  // 目录间轮询取样，避免大目录挤掉小目录
  const picked: ProjectFileInfo[] = [];
  let remaining = true;
  while (remaining && picked.length < maxFiles) {
    remaining = false;
    for (const key of keys) {
      if (picked.length >= maxFiles) break;
      const list = groups.get(key)!;
      const next = list.shift();
      if (next) {
        picked.push(next);
        remaining = true;
      }
    }
  }

  const batches: AiBatch[] = [];
  let current: BatchFile[] = [];
  let chars = 0;
  const flush = (): void => {
    if (current.length === 0) return;
    const dirs = [...new Set(current.map((file) => dirOfRel(file.rel)))].sort((a, b) =>
      a.localeCompare(b),
    );
    batches.push({ dirs, files: current });
    current = [];
    chars = 0;
  };
  for (const file of picked) {
    const excerpt = readExcerpt(facts.root, file);
    if (!excerpt) continue;
    const entry: BatchFile = { rel: file.rel, symbols: file.symbols, excerpt };
    const size = excerpt.length + 200;
    if (
      current.length > 0 &&
      (current.length >= MAX_FILES_PER_BATCH || chars + size > MAX_CHARS_PER_BATCH)
    ) {
      flush();
    }
    current.push(entry);
    chars += size;
  }
  flush();
  return batches;
}

function batchUserPrompt(batch: AiBatch): string {
  const dirList = batch.dirs.map((dir) => dir || ".").join("、");
  const blocks = batch.files.map((file) => {
    const symbols = file.symbols.length > 0 ? file.symbols.join("、") : "（无）";
    const dirLabel = dirOfRel(file.rel) || ".";
    return `--- 文件：${file.rel}\n所在目录：${dirLabel}\n导出/定义符号：${symbols}\n片段：\n${file.excerpt}`;
  });
  return (
    `本批涉及目录：${dirList}\n\n` +
    blocks.join("\n\n") +
    `\n\n请补全以上 ${batch.files.length} 个文件的职责与注意事项。只输出 JSON。`
  );
}

export interface ParsedAiBatch {
  files: Record<string, { summary?: string; notes?: string[] }>;
  /** 新格式：按目录给出的一句话职责 */
  dirSummaries?: Record<string, string>;
  /** 旧格式（单目录批次）兼容字段 */
  dirSummary?: string;
}

/** 解析模型单批输出（容错 ```json 围栏与前后废话） */
export function parseAiBatchResponse(
  text: string,
  allowedPaths: string[],
): ParsedAiBatch | null {
  let raw = text.trim();
  if (!raw) return null;
  const fence = raw.match(/```(?:json)?\s*([\s\S]*?)```/i);
  if (fence) raw = fence[1].trim();
  const start = raw.indexOf("{");
  const end = raw.lastIndexOf("}");
  if (start < 0 || end <= start) return null;

  let parsed: unknown;
  try {
    parsed = JSON.parse(raw.slice(start, end + 1));
  } catch {
    return null;
  }
  if (!parsed || typeof parsed !== "object") return null;
  const record = parsed as {
    files?: unknown;
    dirSummaries?: unknown;
    dirSummary?: unknown;
  };

  const allowed = new Set(allowedPaths);
  const files: ParsedAiBatch["files"] = {};
  for (const item of Array.isArray(record.files) ? record.files : []) {
    if (!item || typeof item !== "object") continue;
    const entry = item as { path?: unknown; summary?: unknown; notes?: unknown };
    const rel = normalizeRelPath(entry.path);
    if (!allowed.has(rel)) continue;
    const summary = cleanLine(entry.summary, SUMMARY_MAX);
    const notes = Array.isArray(entry.notes)
      ? entry.notes
          .map((note) => cleanLine(note, NOTE_MAX))
          .filter((note) => note && !isExcerptMetaNote(note))
          .slice(0, 3)
      : [];
    if (!summary && notes.length === 0) continue;
    files[rel] = {
      ...(summary ? { summary } : {}),
      ...(notes.length > 0 ? { notes } : {}),
    };
  }

  const dirSummaries: Record<string, string> = {};
  if (record.dirSummaries && typeof record.dirSummaries === "object" && !Array.isArray(record.dirSummaries)) {
    for (const [key, value] of Object.entries(record.dirSummaries as Record<string, unknown>)) {
      const dir = normalizeDirKey(key);
      const summary = cleanLine(value, SUMMARY_MAX);
      if (summary) dirSummaries[dir] = summary;
    }
  }
  const dirSummary = cleanLine(record.dirSummary, SUMMARY_MAX);
  if (Object.keys(files).length === 0 && !dirSummary && Object.keys(dirSummaries).length === 0) {
    return null;
  }
  return {
    files,
    ...(Object.keys(dirSummaries).length > 0 ? { dirSummaries } : {}),
    ...(dirSummary ? { dirSummary } : {}),
  };
}

/** 目录键规范化：`.` / `（项目根）` / 带首尾斜杠 → 与 ProjectFileInfo.dir 同口径 */
function normalizeDirKey(value: string): string {
  let dir = value.trim().replace(/\\/g, "/").replace(/^\.\//, "").replace(/\/+$/, "");
  if (dir === "." || dir === "（项目根）" || dir === "(项目根)" || dir === "/") return "";
  return dir;
}

/**
 * 模型把「片段已截断」这句系统提示误当成文件事实写进注意事项（2026-12-18 实测：
 * `docs/src/cli/commands/a.ts.md` 出现「片段被截断，实际子命令分派逻辑不可见」）。
 * 只拦这类元信息，不影响「输出截断到 300 字符」这种真实描述。
 */
const EXCERPT_META_NOTE =
  /(?:片段|源码|输入)[^。；]{0,8}(?:被|已)?截断|（已截断）|(?:截断|看不全)[^。；]{0,12}(?:不可见|确认完整)|实际[^。；]{0,10}不可见/;

function isExcerptMetaNote(note: string): boolean {
  return EXCERPT_META_NOTE.test(note);
}

/** 单批请求：收集正文文本，独立超时并响应外部取消 */
async function requestBatch(
  provider: LLMProvider,
  batch: AiBatch,
  timeoutMs: number,
  externalSignal?: AbortSignal,
): Promise<string> {
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), timeoutMs);
  const onExternalAbort = (): void => controller.abort();
  if (externalSignal) {
    if (externalSignal.aborted) controller.abort();
    else externalSignal.addEventListener("abort", onExternalAbort, { once: true });
  }
  try {
    let text = "";
    for await (const chunk of provider.chat({
      messages: [
        { role: "system", content: SYSTEM_PROMPT },
        { role: "user", content: batchUserPrompt(batch) },
      ],
      tools: [],
      temperature: 0.2,
      maxTokens: MAX_TOKENS,
      signal: controller.signal,
    })) {
      const piece = chunk as StreamChunk;
      if (piece.type === "text") text += piece.text;
    }
    return text;
  } finally {
    clearTimeout(timer);
    externalSignal?.removeEventListener("abort", onExternalAbort);
  }
}

/**
 * 调模型补全 /init 的说明文案（fail-open：任何一步失败都返回降级结果，不抛错）。
 */
export async function enrichProjectWithModel(
  facts: ProjectFacts,
  options: InitAiOptions = {},
): Promise<InitAiResult> {
  const result: InitAiResult = {
    files: {},
    dirs: {},
    used: false,
    analyzed: 0,
    totalAnalyzable: facts.files.filter(isAnalyzable).length,
  };
  const analyzable = facts.files.filter(isAnalyzable);

  // 缓存：注入 provider 的测试默认不读写缓存；需要测缓存时显式传 cacheFile。
  // 命中的文件直接带进结果，并从本轮的批处理里排除（预算让给未补全的文件）。
  const useCache = options.cacheFile !== undefined || !options.provider;
  const cacheFile = options.cacheFile ?? defaultCacheFile();
  const hashes = new Map<string, string>();
  if (useCache) {
    const stored = loadProjectCache(cacheFile, facts.root);
    for (const file of analyzable) {
      const hash = fileContentHash(facts.root, file.rel);
      if (!hash) continue;
      hashes.set(file.rel, hash);
      const entry = stored[file.rel];
      if (!entry || entry.hash !== hash) continue;
      result.files![file.rel] = {
        ...(entry.summary ? { summary: entry.summary } : {}),
        ...(entry.notes && entry.notes.length > 0 ? { notes: entry.notes } : {}),
      };
      result.analyzed += 1;
      result.reused = (result.reused ?? 0) + 1;
    }
    if (result.analyzed > 0) result.used = true;
  }

  /** 覆盖率：有可分析源码、但没有任何文件被成功补全的目录（保留扫描骨架） */
  const applyCoverage = (): void => {
    const analyzedDirs = new Set(analyzable.map((file) => file.dir));
    const coveredDirs = new Set(Object.keys(result.files ?? {}).map((rel) => dirOfRel(rel)));
    result.uncoveredDirs = [...analyzedDirs]
      .filter((dir) => !coveredDirs.has(dir))
      .map((dir) => dir || ".")
      .sort((a, b) => a.localeCompare(b));
  };

  /** 把当前已补全的结果写入缓存（每批成功后立即落盘，中断也不丢进度） */
  const persistCache = (): void => {
    if (!useCache) return;
    const entries: Record<string, CacheEntry> = {};
    for (const file of analyzable) {
      const note = result.files?.[file.rel];
      const hash = hashes.get(file.rel);
      if (!note || !hash) continue;
      entries[file.rel] = {
        hash,
        ...(note.summary ? { summary: note.summary } : {}),
        ...(note.notes && note.notes.length > 0 ? { notes: note.notes } : {}),
      };
    }
    if (Object.keys(entries).length > 0) saveProjectCache(cacheFile, facts.root, entries);
  };

  let provider = options.provider;
  let modelLabel = options.modelLabel;
  let modelError: string | undefined;
  if (!provider) {
    try {
      const config = loadConfig();
      const entry = activeModelEntry(config);
      if (!entry) {
        modelError = "没有可用模型（用 `xzh model` 配置后可启用模型补全）";
      } else {
        provider = createProvider(config, entry);
        modelLabel = modelLabel ?? entry.id;
      }
    } catch (err) {
      modelError = err instanceof Error ? err.message : String(err);
    }
  }
  if (modelLabel) result.model = modelLabel;
  if (!provider) {
    applyCoverage();
    // 有上次缓存（例如离线重建）时照常返回已补全结果
    return result.used ? result : { ...result, error: modelError ?? "没有可用模型" };
  }

  const batches = buildAiBatches(
    facts,
    options.maxFiles ?? DEFAULT_MAX_FILES,
    new Set(Object.keys(result.files ?? {})),
  );
  if (batches.length === 0) {
    applyCoverage();
    return result.used ? result : { ...result, error: "没有可分析的源码文件" };
  }
  const maxRequests = Math.max(1, options.maxRequests ?? DEFAULT_MAX_REQUESTS);
  const limited = batches.slice(0, maxRequests);
  const timeoutMs = options.timeoutMs ?? DEFAULT_TIMEOUT_MS;
  const deadline = Date.now() + (options.maxTotalMs ?? DEFAULT_TOTAL_MS);

  let failed = 0;
  let lastError = "";
  for (let index = 0; index < limited.length; index += 1) {
    if (options.signal?.aborted) break;
    if (Date.now() >= deadline) {
      lastError = "模型分析超出总时长预算，其余文件保留扫描骨架";
      break;
    }
    const batch = limited[index];
    options.onProgress?.(
      `模型分析 ${index + 1}/${limited.length}：` +
        `${batch.dirs.map((dir) => dir || "项目根").join("、")}（${batch.files.length} 个文件）`,
    );
    try {
      const text = await requestBatch(provider, batch, timeoutMs, options.signal);
      const parsed = parseAiBatchResponse(
        text,
        batch.files.map((file) => file.rel),
      );
      if (!parsed) {
        failed += 1;
        lastError = "模型输出无法解析为 JSON，已保留扫描骨架";
        continue;
      }
      for (const [rel, note] of Object.entries(parsed.files)) {
        result.files![rel] = note;
        result.analyzed += 1;
      }
      if (parsed.dirSummaries) {
        for (const [dir, summary] of Object.entries(parsed.dirSummaries)) {
          result.dirs![dir] = summary;
        }
      }
      // 旧格式（单目录批次）兼容：把一句 dirSummary 记到本批涉及的所有目录
      if (parsed.dirSummary) {
        for (const dir of batch.dirs) {
          if (!result.dirs![dir]) result.dirs![dir] = parsed.dirSummary;
        }
      }
      result.used = true;
      persistCache();
    } catch (err) {
      failed += 1;
      lastError = err instanceof Error ? err.message : String(err);
      if (options.signal?.aborted) break;
    }
  }

  persistCache();
  applyCoverage();
  if (failed > 0) result.failedBatches = failed;
  if (!result.used && lastError) result.error = lastError;
  return result;
}
