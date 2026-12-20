import * as fs from "fs";
import * as path from "path";
import { createRequire } from "module";

/**
 * 语义代码导航（TypeScript LanguageService）。
 *
 * 目的：把 `code_nav` 从「正则近似符号检索」升级到**真实语义导航** ——
 * 查引用、调用层级（谁调用它 / 它调用谁）、类型解析、跳转定义。
 * 引擎用 TypeScript 的 `LanguageService`（与 tsserver / VS Code TS 插件同一内核），
 * 内联、惰性加载：
 *
 * - 优先从**目标项目**加载 `typescript`（版本与项目一致，最准确）；
 * - 找不到再从 **xzh 自身**的依赖环境加载（保证非 TS 目录下的开发 / 测试也能用）；
 * - 两者都不可用，或目标不是 TS/JS 时，`code_nav` 自动降级回既有正则索引
 *   （见 repo-map.ts），**不会报错**。
 *
 * LanguageService 按项目根**缓存 + TTL**，只在第一次语义查询时构建
 * （启动不付这个成本）。构建是惰性的：`createLanguageService` 很快，
 * 真正的类型检查发生在第一次 findReferences / getQuickInfo 等查询时。
 */

// typescript 是运行时动态加载的，版本可能不同，用宽松类型避免耦合其完整类型声明。
type Ts = any;
type LanguageService = any;
type SourceFile = any;
type AstNode = any;

export interface SemanticLocation {
  /** 相对项目根的路径 */
  file: string;
  /** 1-based */
  line: number;
  /** 1-based */
  column: number;
  /** 所在源码行（trim + 截断），让模型看到上下文 */
  snippet?: string;
  /** 补充说明：调用点 / 所在函数 / 种类等 */
  note?: string;
}

export interface SemanticAnchor {
  /** 绝对文件名（与 LanguageService 内部一致） */
  fileName: string;
  /** 0-based 字符偏移 */
  position: number;
}

export interface SemanticIndex {
  root: string;
  ts: Ts;
  ls: LanguageService;
  fileNames: string[];
  fileSet: Set<string>;
  options: any;
  /** 文件文本缓存（相对路径 → 内容） */
  texts: Map<string, string>;
  /** 按行切分的缓存 */
  lines: Map<string, string[]>;
  /** AST 缓存 */
  sourceFiles: Map<string, SourceFile>;
  builtAt: number;
  /** 文件集合是否因上限被截断 */
  truncated: boolean;
}

const SKIP_DIRS = new Set([
  ".git",
  ".xuanzhu",
  "node_modules",
  "dist",
  "build",
  "out",
  ".next",
  ".nuxt",
  ".cache",
  "coverage",
  ".venv",
  "venv",
  "__pycache__",
  ".idea",
  ".vscode",
  "target",
  "vendor",
  "tmp",
  ".turbo",
  ".svelte-kit",
  ".expo",
]);

const TS_EXTS = new Set([".ts", ".tsx", ".js", ".jsx", ".mjs", ".cjs"]);
const MAX_SEMANTIC_FILES = 1000;
const MAX_FILE_BYTES = 512 * 1024;
const SEMANTIC_TTL_MS = 60_000;

const semanticCache = new Map<string, SemanticIndex>();
const tsModuleCache = new Map<string, Ts | null>();

/** 清空语义索引与 typescript 模块缓存（测试 / 显式刷新） */
export function clearSemanticCache(): void {
  semanticCache.clear();
  tsModuleCache.clear();
}

function tryRequireTs(base: string): Ts | undefined {
  try {
    const req = createRequire(base);
    const mod = req("typescript");
    if (mod && typeof (mod as Ts).createLanguageService === "function") {
      return mod as Ts;
    }
    return undefined;
  } catch {
    return undefined;
  }
}

/** xzh 自身的锚点：CJS 下是 __filename；ESM/vitest 下退到主脚本 argv[1] */
function selfBases(): string[] {
  const bases: string[] = [];
  if (typeof __filename === "string" && __filename) bases.push(__filename);
  if (typeof process.argv[1] === "string" && process.argv[1]) bases.push(process.argv[1]);
  return bases;
}

/**
 * 加载 TypeScript 编译器。优先目标项目自带的 typescript，其次 xzh 自身环境。
 * 返回 undefined 表示不可用（调用方应降级）。
 */
export function loadTypeScript(projectDir?: string): Ts | undefined {
  const key = projectDir ?? "__self__";
  if (tsModuleCache.has(key)) {
    const cached = tsModuleCache.get(key);
    return cached ?? undefined;
  }
  let mod: Ts | undefined;
  if (projectDir) mod = tryRequireTs(path.join(projectDir, "__xzh_semantic.js"));
  if (!mod) {
    for (const base of selfBases()) {
      mod = tryRequireTs(base);
      if (mod) break;
    }
  }
  tsModuleCache.set(key, mod ?? null);
  return mod ?? undefined;
}

function collectTsFiles(
  root: string,
  cap: number,
): { files: string[]; truncated: boolean } {
  const files: string[] = [];
  let truncated = false;
  const walk = (dir: string): void => {
    if (files.length >= cap) {
      truncated = true;
      return;
    }
    let entries: fs.Dirent[];
    try {
      entries = fs.readdirSync(dir, { withFileTypes: true });
    } catch {
      return;
    }
    for (const entry of entries) {
      if (files.length >= cap) {
        truncated = true;
        break;
      }
      const name = entry.name;
      const full = path.join(dir, name);
      if (entry.isDirectory()) {
        if (SKIP_DIRS.has(name)) continue;
        walk(full);
      } else if (entry.isFile()) {
        const ext = path.extname(name).toLowerCase();
        if (!TS_EXTS.has(ext)) continue;
        if (name.endsWith(".d.ts")) continue;
        try {
          const st = fs.statSync(full);
          if (!st.isFile() || st.size > MAX_FILE_BYTES) continue;
        } catch {
          continue;
        }
        files.push(full);
      }
    }
  };
  walk(root);
  return { files, truncated };
}

function defaultCompilerOptions(ts: Ts, root: string): any {
  const moduleResolutionKind = ts.ModuleResolutionKind || {};
  return {
    target: ts.ScriptTarget?.ES2020 ?? 7,
    module: ts.ModuleKind?.ESNext ?? 99,
    moduleResolution: moduleResolutionKind.NodeJs ?? moduleResolutionKind.Node ?? 2,
    allowJs: true,
    checkJs: false,
    strict: false,
    noEmit: true,
    skipLibCheck: true,
    esModuleInterop: true,
    allowSyntheticDefaultImports: true,
    baseUrl: root,
  };
}

function buildSemanticIndex(
  root: string,
  ts: Ts,
  refresh: boolean,
): SemanticIndex | undefined {
  const absRoot = path.resolve(root);
  const cached = semanticCache.get(absRoot);
  if (!refresh && cached && Date.now() - cached.builtAt < SEMANTIC_TTL_MS) {
    return cached;
  }

  const { files, truncated } = collectTsFiles(absRoot, MAX_SEMANTIC_FILES);
  if (files.length === 0) return undefined;

  let options = defaultCompilerOptions(ts, absRoot);
  const tsconfigPath = path.join(absRoot, "tsconfig.json");
  if (fs.existsSync(tsconfigPath)) {
    try {
      const read = ts.readConfigFile(tsconfigPath, (p: string) => {
        try {
          return fs.readFileSync(p, "utf8");
        } catch {
          return undefined;
        }
      });
      if (read.config) {
        const parsed = ts.parseJsonConfigFileContent(read.config, ts.sys, absRoot);
        if (parsed.options) options = { ...options, ...parsed.options };
      }
    } catch {
      // 保留默认选项
    }
  }

  const texts = new Map<string, string>();
  const lines = new Map<string, string[]>();
  const sourceFiles = new Map<string, SourceFile>();

  const readText = (fileName: string): string | undefined => {
    const hit = texts.get(fileName);
    if (hit !== undefined) return hit;
    try {
      const text = fs.readFileSync(fileName, "utf8");
      if (text.includes("\0")) return undefined;
      texts.set(fileName, text);
      return text;
    } catch {
      return undefined;
    }
  };

  const host: any = {
    getCompilationSettings: () => options,
    getScriptFileNames: () => files,
    getScriptVersion: (fileName: string) => {
      try {
        return String(fs.statSync(fileName).mtimeMs);
      } catch {
        return "0";
      }
    },
    getScriptSnapshot: (fileName: string) => {
      const text = readText(fileName);
      if (text === undefined) return undefined;
      return ts.ScriptSnapshot.fromString(text);
    },
    getCurrentDirectory: () => absRoot,
    getDefaultLibFileName: (opts: any) => ts.getDefaultLibFileName(opts),
    useCaseSensitiveFileNames: () => process.platform !== "win32",
    getNewLine: () => "\n",
    readFile: (p: string) => {
      try {
        return fs.readFileSync(p, "utf8");
      } catch {
        return undefined;
      }
    },
    fileExists: (p: string) => {
      try {
        return fs.statSync(p).isFile();
      } catch {
        return false;
      }
    },
    getDirectories: (p: string) => {
      try {
        return fs.readdirSync(p);
      } catch {
        return [];
      }
    },
  };

  // 模块解析：让项目内相对导入与 node_modules 都能解析到具体文件，
  // 否则跨文件查引用会漏。
  host.resolveModuleNames = (
    moduleNames: string[],
    containingFile: string,
    _reused: unknown,
    _redirected: unknown,
    opts: any,
    _containingSource?: unknown,
  ) => {
    return moduleNames.map((name: string) => {
      try {
        const res = ts.resolveModuleName(name, containingFile, opts, host);
        return res.resolvedModule ?? undefined;
      } catch {
        return undefined;
      }
    });
  };

  let ls: LanguageService;
  try {
    ls = ts.createLanguageService(host);
  } catch {
    return undefined;
  }

  const index: SemanticIndex = {
    root: absRoot,
    ts,
    ls,
    fileNames: files,
    fileSet: new Set(files),
    options,
    texts,
    lines,
    sourceFiles,
    builtAt: Date.now(),
    truncated,
  };
  semanticCache.set(absRoot, index);
  return index;
}

/** 获取（或构建）项目的语义索引；不可用时返回 undefined */
export function getSemanticIndex(
  root: string,
  refresh = false,
): SemanticIndex | undefined {
  const ts = loadTypeScript(path.resolve(root));
  if (!ts) return undefined;
  return buildSemanticIndex(root, ts, refresh);
}

/** 语义导航是否可用；不可用时给出原因（供降级提示） */
export function describeSemanticAvailability(
  root: string,
): { available: boolean; reason?: string; fileCount: number } {
  const absRoot = path.resolve(root);
  const ts = loadTypeScript(absRoot);
  if (!ts) {
    return {
      available: false,
      reason: "未找到可用的 TypeScript 编译器（项目与 xzh 环境都没有 typescript）",
      fileCount: 0,
    };
  }
  const { files, truncated } = collectTsFiles(absRoot, MAX_SEMANTIC_FILES);
  if (files.length === 0) {
    return { available: false, reason: "项目中没有 TypeScript/JavaScript 源文件", fileCount: 0 };
  }
  return { available: true, fileCount: files.length, reason: truncated ? "文件数超过上限，已截断" : undefined };
}

export function readIndexText(index: SemanticIndex, fileName: string): string | undefined {
  const hit = index.texts.get(fileName);
  if (hit !== undefined) return hit;
  try {
    const text = fs.readFileSync(fileName, "utf8");
    index.texts.set(fileName, text);
    return text;
  } catch {
    return undefined;
  }
}

export function getLines(index: SemanticIndex, fileName: string): string[] {
  const hit = index.lines.get(fileName);
  if (hit) return hit;
  const text = readIndexText(index, fileName) ?? "";
  const split = text.split("\n");
  index.lines.set(fileName, split);
  return split;
}

function offsetToLineCol(text: string, offset: number): { line: number; column: number } {
  const clamped = Math.max(0, Math.min(offset, text.length));
  let line = 1;
  let column = 1;
  for (let i = 0; i < clamped; i++) {
    const ch = text[i];
    if (ch === "\n") {
      line += 1;
      column = 1;
    } else if (ch !== "\r") {
      column += 1;
    }
  }
  return { line, column };
}

function clipLine(line: string, max: number): string {
  const trimmed = line.trim();
  return trimmed.length > max ? `${trimmed.slice(0, max)}…` : trimmed;
}

function getSourceFile(index: SemanticIndex, fileName: string): SourceFile | undefined {
  const hit = index.sourceFiles.get(fileName);
  if (hit) return hit;
  const text = readIndexText(index, fileName);
  if (text === undefined) return undefined;
  try {
    const target = index.options?.target ?? index.ts.ScriptTarget?.ES2020 ?? 7;
    const sf = index.ts.createSourceFile(fileName, text, target, true);
    index.sourceFiles.set(fileName, sf);
    return sf;
  } catch {
    return undefined;
  }
}

/** 节点起点：TS 5.9 起公开 `start` 已移除，优先用底层 `pos`（含前导 trivia 的完整起点） */
function nodeStartOf(node: AstNode): number {
  if (typeof node.pos === "number") return node.pos;
  return typeof node.start === "number" ? node.start : 0;
}

/** 找到包含 position 的最深 AST 节点 */
function nodeAtPosition(index: SemanticIndex, node: AstNode, position: number): AstNode | undefined {
  const start = nodeStartOf(node);
  if (position < start || position >= node.end) return undefined;
  let found: AstNode | undefined;
  index.ts.forEachChild(node, (child: AstNode) => {
    const childStart = nodeStartOf(child);
    if (position >= childStart && position < child.end) {
      // 递归下钻，取**最深**的包含节点（deeper 已是 child 内的最深结果）
      const deeper = nodeAtPosition(index, child, position);
      if (deeper) found = deeper;
    }
  });
  return found ?? node;
}

function isFunctionLike(ts: Ts, node: AstNode): boolean {
  return (
    ts.isFunctionDeclaration(node) ||
    ts.isFunctionExpression(node) ||
    ts.isArrowFunction(node) ||
    ts.isMethodDeclaration(node) ||
    ts.isGetAccessorDeclaration(node) ||
    ts.isSetAccessorDeclaration(node) ||
    ts.isConstructorDeclaration(node)
  );
}

function functionNameOf(ts: Ts, node: AstNode): string | undefined {
  if (node.name && ts.isIdentifier(node.name)) return node.name.text;
  return undefined;
}

function enclosingFunction(
  index: SemanticIndex,
  node: AstNode,
): { name: string; node: AstNode } | undefined {
  let cur = node;
  while (cur) {
    if (isFunctionLike(index.ts, cur)) {
      return { name: functionNameOf(index.ts, cur) ?? "<匿名函数>", node: cur };
    }
    cur = cur.parent;
  }
  return undefined;
}

/** 判断某节点是否是一个「调用点」（直接调用 / new / 成员调用） */
function callSiteInfo(index: SemanticIndex, node: AstNode): { call: boolean; via: string } {
  const ts = index.ts;
  const parent = node.parent;
  if (parent && ts.isCallExpression(parent) && parent.expression === node) {
    return { call: true, via: "call" };
  }
  if (parent && ts.isNewExpression(parent) && parent.expression === node) {
    return { call: true, via: "new" };
  }
  if (
    parent &&
    ts.isPropertyAccessExpression(parent) &&
    parent.parent &&
    ((ts.isCallExpression(parent.parent) && parent.parent.expression === parent) ||
      (ts.isNewExpression(parent.parent) && parent.parent.expression === parent))
  ) {
    return { call: true, via: "call" };
  }
  return { call: false, via: "" };
}

function joinDisplayParts(parts: any): string {
  if (!Array.isArray(parts)) return "";
  return parts
    .map((part: any) => (typeof part?.text === "string" ? part.text : ""))
    .join("");
}

function makeLocation(
  index: SemanticIndex,
  fileName: string,
  position: number,
  note?: string,
): SemanticLocation {
  const rel = path.relative(index.root, fileName);
  const text = readIndexText(index, fileName) ?? "";
  const { line, column } = offsetToLineCol(text, position);
  const snippet = clipLine(getLines(index, fileName)[line - 1] ?? "", 90);
  return { file: rel, line, column, snippet: snippet || undefined, note };
}

/**
 * 把一个符号名解析成锚点（文件 + 偏移）。
 * candidates 来自正则索引（file 相对路径 + line 1-based）；
 * hint 允许模型直接给 path/line/column 精确定位。
 */
export function buildAnchor(
  index: SemanticIndex,
  candidates: Array<{ file: string; line: number }>,
  name: string,
  hint?: { path?: string; line?: number; column?: number },
): SemanticAnchor | undefined {
  const locate = (abs: string, lineIdx: number, colIdx: number): number => {
    const linesArr = getLines(index, abs);
    let offset = 0;
    for (let i = 0; i < lineIdx; i++) offset += (linesArr[i] ?? "").length + 1;
    return offset + Math.max(0, colIdx);
  };

  // 1) 显式位置提示（path + line [+ column]）
  if (hint?.path && hint.line && hint.line > 0) {
    const rel = hint.path.replace(/^\.\//, "");
    const abs = path.resolve(index.root, rel);
    const linesArr = getLines(index, abs);
    const lineIdx = hint.line - 1;
    if (lineIdx >= 0 && lineIdx < linesArr.length) {
      const lineText = linesArr[lineIdx] ?? "";
      const colIdx = hint.column && hint.column > 0 ? hint.column - 1 : Math.max(0, lineText.indexOf(name));
      return { fileName: abs, position: locate(abs, lineIdx, colIdx) };
    }
  }

  // 2) 正则索引候选，用 LanguageService 验证哪个能解析成符号
  for (const cand of candidates) {
    const abs = path.resolve(index.root, cand.file);
    const linesArr = getLines(index, abs);
    const lineIdx = cand.line - 1;
    if (lineIdx < 0 || lineIdx >= linesArr.length) continue;
    const lineText = linesArr[lineIdx] ?? "";
    const idx = lineText.indexOf(name);
    if (idx < 0) continue;
    const position = locate(abs, lineIdx, idx);
    try {
      const quick = index.ls.getQuickInfoAtPosition(abs, position);
      if (quick) return { fileName: abs, position };
    } catch {
      // 该候选解析失败，试下一个
    }
  }
  return undefined;
}

function verifyAnchor(index: SemanticIndex, anchor: SemanticAnchor): boolean {
  try {
    return index.ls.getQuickInfoAtPosition(anchor.fileName, anchor.position) !== undefined;
  } catch {
    return false;
  }
}

/** 查引用：返回所有引用位置（含所在函数 / 是否调用点） */
export function semanticReferences(
  index: SemanticIndex,
  anchor: SemanticAnchor,
  limit = 60,
): SemanticLocation[] {
  const out: SemanticLocation[] = [];
  let refs: any[] = [];
  try {
    const found = index.ls.findReferences(anchor.fileName, anchor.position);
    for (const sym of found ?? []) {
      for (const ref of sym.references ?? []) refs.push(ref);
    }
  } catch {
    return out;
  }
  const seen = new Set<string>();
  for (const ref of refs) {
    const fileName: string = ref.fileName;
    const position: number = ref.textSpan?.start ?? ref.contextSpan?.start ?? 0;
    const key = `${fileName}:${position}`;
    if (seen.has(key)) continue;
    seen.add(key);
    let note: string | undefined;
    const sf = getSourceFile(index, fileName);
    if (sf) {
      const node = nodeAtPosition(index, sf, position);
      if (node) {
        const info = callSiteInfo(index, node);
        const fn = enclosingFunction(index, node);
        if (info.call) note = `${info.via === "new" ? "new " : ""}调用${fn ? `（在 ${fn.name} 中）` : ""}`;
        else note = fn ? `引用（在 ${fn.name} 中）` : "引用";
      }
    }
    out.push(makeLocation(index, fileName, position, note));
    if (out.length >= limit) break;
  }
  return out;
}

/** 跳转定义：返回定义位置（可能多个，如接口 + 实现） */
export function semanticDefinition(
  index: SemanticIndex,
  anchor: SemanticAnchor,
  limit = 10,
): SemanticLocation[] {
  const out: SemanticLocation[] = [];
  let defs: any[] = [];
  try {
    const found = index.ls.getDefinitionAtPosition(anchor.fileName, anchor.position);
    defs = Array.isArray(found) ? found : [];
  } catch {
    return out;
  }
  for (const def of defs) {
    const fileName: string = def.fileName;
    // contextSpan 指向整个声明；没有就用 textSpan（名字处）
    const position: number = def.contextSpan?.start ?? def.textSpan?.start ?? 0;
    const kind = def.kind ? String(def.kind) : undefined;
    out.push(makeLocation(index, fileName, position, kind ? `定义（${kind}）` : "定义"));
    if (out.length >= limit) break;
  }
  return out;
}

/** 类型解析：返回该位置的类型签名与文档 */
export function semanticType(
  index: SemanticIndex,
  anchor: SemanticAnchor,
): { display: string; documentation?: string } | undefined {
  try {
    const quick = index.ls.getQuickInfoAtPosition(anchor.fileName, anchor.position);
    if (!quick) return undefined;
    const display = joinDisplayParts(quick.displayParts);
    const documentation = quick.documentation ? joinDisplayParts(quick.documentation) : undefined;
    return { display, documentation: documentation || undefined };
  } catch {
    return undefined;
  }
}

/** 调用层级：谁调用它（callers）/ 它调用谁（callees） */
export function semanticCalls(
  index: SemanticIndex,
  anchor: SemanticAnchor,
  direction: "in" | "out" | "both",
  limit = 60,
): { callers: SemanticLocation[]; callees: SemanticLocation[] } {
  const callers =
    direction === "in" || direction === "both" ? findCallers(index, anchor, limit) : [];
  const callees =
    direction === "out" || direction === "both" ? findCallees(index, anchor, limit) : [];
  return { callers, callees };
}

function findCallers(
  index: SemanticIndex,
  anchor: SemanticAnchor,
  limit: number,
): SemanticLocation[] {
  const out: SemanticLocation[] = [];
  let refs: any[] = [];
  try {
    const found = index.ls.findReferences(anchor.fileName, anchor.position);
    for (const sym of found ?? []) {
      for (const ref of sym.references ?? []) refs.push(ref);
    }
  } catch {
    return out;
  }
  const seen = new Set<string>();
  for (const ref of refs) {
    const fileName: string = ref.fileName;
    const position: number = ref.textSpan?.start ?? 0;
    const sf = getSourceFile(index, fileName);
    if (!sf) continue;
    const node = nodeAtPosition(index, sf, position);
    if (!node) continue;
    const info = callSiteInfo(index, node);
    if (!info.call) continue; // 只保留调用点
    const fn = enclosingFunction(index, node);
    const key = `${fileName}:${position}`;
    if (seen.has(key)) continue;
    seen.add(key);
    out.push(makeLocation(index, fileName, position, fn ? `在 ${fn.name} 中` : undefined));
    if (out.length >= limit) break;
  }
  return out;
}

function findCallees(
  index: SemanticIndex,
  anchor: SemanticAnchor,
  limit: number,
): SemanticLocation[] {
  const out: SemanticLocation[] = [];
  const sf = getSourceFile(index, anchor.fileName);
  if (!sf) return out;
  const node = nodeAtPosition(index, sf, anchor.position);
  const decl = node ? enclosingFunction(index, node)?.node : undefined;
  if (!decl) return out;

  const ts = index.ts;
  const seen = new Set<string>();
  const walk = (current: AstNode): void => {
    if (out.length >= limit) return;
    if (ts.isCallExpression(current) || ts.isNewExpression(current)) {
      const expr = current.expression;
      const calleeText = expr && typeof expr.getText === "function" ? clipLine(expr.getText(), 60) : "";
      // 解析被调用者的定义位置（用 token 起点；TS 5.9 起节点无公开 start）
      let loc: SemanticLocation | undefined;
      try {
        const calleePos = typeof expr?.getStart === "function" ? expr.getStart() : nodeStartOf(expr);
        const defs = index.ls.getDefinitionAtPosition(anchor.fileName, calleePos);
        const first = Array.isArray(defs) ? defs[0] : undefined;
        if (first) {
          const pos = first.contextSpan?.start ?? first.textSpan?.start ?? 0;
          loc = makeLocation(index, first.fileName, pos);
        }
      } catch {
        // 解析不到就只给文本
      }
      const key = calleeText || `${loc?.file ?? ""}:${loc?.line ?? 0}`;
      if (key && !seen.has(key)) {
        seen.add(key);
        out.push(
          loc
            ? { ...loc, note: calleeText ? `${calleeText}()` : undefined }
            : { file: "", line: 0, column: 0, note: calleeText ? `${calleeText}()` : undefined },
        );
      }
    }
    ts.forEachChild(current, (child: AstNode) => walk(child));
  };
  const startNode = decl.body ?? decl;
  // 注意：不能用 node.start 做守卫——TS 5.9 起公开 start 已移除（undefined）
  if (startNode && typeof startNode.end === "number") walk(startNode);
  return out;
}

/** 把一组语义位置渲染成给模型看的文本行 */
export function renderLocations(locations: SemanticLocation[], limit = 60): string {
  const lines: string[] = [];
  for (const loc of locations.slice(0, limit)) {
    const where = loc.file && loc.line ? `${loc.file}:${loc.line}` : "（未解析到位置）";
    const note = loc.note ? `  —— ${loc.note}` : "";
    const snippet = loc.snippet ? `  // ${loc.snippet}` : "";
    lines.push(`${where}${note}${snippet}`);
  }
  if (locations.length > limit) lines.push(`… 共 ${locations.length} 处，仅显示前 ${limit}`);
  return lines.join("\n");
}