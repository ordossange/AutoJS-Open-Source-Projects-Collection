import * as fs from "fs";
import * as path from "path";

/**
 * 项目扫描 —— `xzh init` 的**确定性**输入。
 *
 * 所有事实都来自文件系统：package.json 的 scripts、锁文件、构建/测试配置文件、
 * 顶层目录与**逐文件摘要**（文件头注释 / 导出符号 / 同名测试）。这里**不调用模型**、
 * 不做推测 —— 生成规范时「说明写错」比「没有说明」更糟，因为它会被当成权威约定注入后续对话。
 */

export interface ProjectCommand {
  /** 用途（安装依赖 / 开发 / 构建 / 测试 / 类型检查 / lint / 格式化） */
  name: string;
  /** 可直接执行的命令 */
  command: string;
  /** 来源（package.json scripts / Makefile / go.mod …），便于人工核对 */
  source: string;
}

export interface ProjectDirectory {
  /** 相对项目根的目录名（顶层） */
  name: string;
  /** 该目录下（递归）文件数 */
  files: number;
  /** 该目录下（递归）子目录数 */
  dirs: number;
}

/**
 * 单个文件的事实摘要 —— `docs/<原路径>.md` 唯一的数据来源。
 *
 * 只写**能从文件本身确定的东西**：文件头注释的首行、导出 / 定义符号、同名的测试文件。
 * 取不到就明确写「待补充」，绝不按目录名推测职责（错误的说明比没有说明更糟）。
 */
export interface ProjectFileInfo {
  /** 相对项目根的路径（`src/init/index.ts`） */
  rel: string;
  /** 所在目录（相对项目根；仓库根为空串） */
  dir: string;
  /** 文件名 */
  name: string;
  /** 一行说明 */
  summary: string;
  /** 提取到的导出 / 定义符号（最多 12 个） */
  symbols: string[];
  /** 直接对应的测试文件（相对路径，最多 3 个） */
  tests: string[];
}

/** 虚拟环境 / 依赖 / 构建产物目录：不逐文件镜像，只在所在目录的 INDEX 里做目录级描述 */
export interface IgnoredDirInfo {
  /** 相对项目根的路径（如 `node_modules` / `python/venv`） */
  rel: string;
  /** 分类 */
  kind: "node-modules" | "python-venv" | "vendor" | "build-cache";
  /** 目录级职责说明 */
  summary: string;
}

export interface ProjectFacts {
  root: string;
  name: string;
  version?: string;
  description?: string;
  /** 探测到的语言 / 技术栈（如 TypeScript、Python、Go） */
  languages: string[];
  packageManager?: string;
  testFramework?: string;
  commands: ProjectCommand[];
  /** 顶层目录（已排除 node_modules / .git 等） */
  directories: ProjectDirectory[];
  /** 需要镜像到 `docs/` 的全部文件（已排除 `docs/`、`AGENTS.md`、依赖与构建产物） */
  files: ProjectFileInfo[];
  /** 项目内全部目录（相对路径；含空目录），供目录索引生成 */
  dirs: string[];
  /**
   * 检测到的虚拟环境 / 依赖 / 构建产物目录（如 `venv`、`.venv`、`node_modules`）。
   * 这些目录**不逐文件镜像**，只按目录级别描述，避免大型项目被依赖目录撑爆。
   */
  ignoredDirs: IgnoredDirInfo[];
  /** 探测到的配置文件（相对路径） */
  configs: string[];
  /** 项目根下是否已有 AGENTS.md（大小写不敏感） */
  hasAgents: boolean;
  /** 是否存在 docs 目录 */
  hasDocsDir: boolean;
  /** 忽略目录之外的文件总数 */
  fileCount: number;
  /** package.json 的原始 scripts（写入 `docs/package.json.md` 之外的命令表） */
  rawScripts?: Record<string, string>;
}

/** 扫描时跳过的目录：依赖、构建产物、缓存与工具数据 */
export const IGNORED_DIRS = new Set([
  "node_modules",
  ".git",
  ".hg",
  ".svn",
  "dist",
  "build",
  "out",
  "coverage",
  ".next",
  ".nuxt",
  ".turbo",
  ".cache",
  "venv",
  ".venv",
  "env",
  "__pycache__",
  ".pytest_cache",
  ".mypy_cache",
  ".ruff_cache",
  "target",
  "vendor",
  ".idea",
  ".vscode",
  ".xuanzhu",
  ".codebuddy",
  ".claude",
  "tmp",
  "temp",
]);

/** 探测技术栈用的标记文件 */
const LANGUAGE_MARKERS: Array<{ file: string; label: string }> = [
  { file: "tsconfig.json", label: "TypeScript" },
  { file: "package.json", label: "Node.js" },
  { file: "pyproject.toml", label: "Python" },
  { file: "requirements.txt", label: "Python" },
  { file: "setup.py", label: "Python" },
  { file: "manage.py", label: "Python" },
  { file: "go.mod", label: "Go" },
  { file: "Cargo.toml", label: "Rust" },
  { file: "pom.xml", label: "Java (Maven)" },
  { file: "build.gradle", label: "Java (Gradle)" },
  { file: "build.gradle.kts", label: "Kotlin (Gradle)" },
  { file: "composer.json", label: "PHP" },
  { file: "Gemfile", label: "Ruby" },
  { file: "CMakeLists.txt", label: "C/C++ (CMake)" },
];

const CONFIG_CANDIDATES = [
  ".editorconfig",
  ".gitignore",
  ".eslintrc",
  ".eslintrc.js",
  ".eslintrc.cjs",
  ".eslintrc.json",
  "eslint.config.js",
  "eslint.config.mjs",
  ".prettierrc",
  ".prettierrc.json",
  ".prettierrc.js",
  "prettier.config.js",
  "tsconfig.json",
  "pyproject.toml",
  "requirements.txt",
  "go.mod",
  "Cargo.toml",
  "Makefile",
  "Dockerfile",
  "docker-compose.yml",
  ".github/workflows",
];

function exists(root: string, rel: string): boolean {
  try {
    return fs.existsSync(path.join(root, rel));
  } catch {
    return false;
  }
}

function readJson(file: string): Record<string, unknown> | null {
  try {
    const parsed = JSON.parse(fs.readFileSync(file, "utf8"));
    return typeof parsed === "object" && parsed !== null && !Array.isArray(parsed)
      ? (parsed as Record<string, unknown>)
      : null;
  } catch {
    return null;
  }
}

function readUtf8(file: string, limit = 4000): string | null {
  try {
    return fs.readFileSync(file, "utf8").slice(0, limit);
  } catch {
    return null;
  }
}

/** 读 package.json 的 description；没有则取 README 第一段正文 */
function detectDescription(root: string, pkg: Record<string, unknown> | null): string | undefined {
  const pkgDesc = typeof pkg?.description === "string" ? pkg.description.trim() : "";
  if (pkgDesc) return pkgDesc;

  for (const name of ["README.md", "readme.md", "Readme.md"]) {
    const text = readUtf8(path.join(root, name), 4000);
    if (!text) continue;
    for (const line of text.split("\n")) {
      const trimmed = line.trim();
      if (!trimmed || trimmed.startsWith("#") || trimmed.startsWith("!") || trimmed.startsWith("<")) {
        continue;
      }
      return trimmed.replace(/[*_`]/g, "").slice(0, 200);
    }
  }
  return undefined;
}

function detectPackageManager(root: string): string | undefined {
  if (exists(root, "pnpm-lock.yaml")) return "pnpm";
  if (exists(root, "yarn.lock")) return "yarn";
  if (exists(root, "bun.lockb") || exists(root, "bun.lock")) return "bun";
  if (exists(root, "package-lock.json") || exists(root, "package.json")) return "npm";
  return undefined;
}

const SCRIPT_PRIORITY: Array<{ keys: string[]; name: string }> = [
  { keys: ["dev", "develop", "serve"], name: "开发" },
  { keys: ["build", "compile"], name: "构建" },
  { keys: ["test", "tests"], name: "测试" },
  { keys: ["typecheck", "check-types", "tsc"], name: "类型检查" },
  { keys: ["lint"], name: "lint" },
  { keys: ["format", "fmt"], name: "格式化" },
  { keys: ["check"], name: "检查" },
];

function commandsFromPackage(
  root: string,
  pkg: Record<string, unknown> | null,
  packageManager: string | undefined,
): ProjectCommand[] {
  // 没有 package.json 就不是 Node 项目：不能凭空生成 `npm install`
  if (!pkg) return [];
  const scripts = (pkg.scripts ?? {}) as Record<string, unknown>;
  const commands: ProjectCommand[] = [];
  const pm = packageManager ?? "npm";

  if (pm !== "bun") {
    commands.push({
      name: "安装依赖",
      command: pm === "yarn" ? "yarn install" : `${pm} install`,
      source: pm,
    });
  } else {
    commands.push({ name: "安装依赖", command: "bun install", source: "bun" });
  }

  for (const { keys, name } of SCRIPT_PRIORITY) {
    const key = keys.find((candidate) => typeof scripts[candidate] === "string");
    if (!key) continue;
    commands.push({
      name,
      command: `${pm} run ${key}`,
      source: `package.json scripts.${key}`,
    });
  }
  return commands;
}

function commandsFromMakefile(root: string): ProjectCommand[] {
  const text = readUtf8(path.join(root, "Makefile"), 20_000) ?? readUtf8(path.join(root, "makefile"), 20_000);
  if (!text) return [];

  const targets = new Set<string>();
  for (const line of text.split("\n")) {
    const match = /^([A-Za-z0-9_.-]+)\s*:(?!=)/.exec(line);
    if (match) targets.add(match[1]);
  }

  const wanted: Array<{ names: string[]; label: string }> = [
    { names: ["install", "deps"], label: "安装依赖" },
    { names: ["build", "all"], label: "构建" },
    { names: ["test", "check"], label: "测试" },
    { names: ["lint"], label: "lint" },
    { names: ["dev", "run"], label: "开发" },
  ];
  const commands: ProjectCommand[] = [];
  for (const item of wanted) {
    const target = item.names.find((name) => targets.has(name));
    if (!target) continue;
    if (commands.some((command) => command.name === item.label)) continue;
    commands.push({ name: item.label, command: `make ${target}`, source: `Makefile:${target}` });
  }
  return commands;
}

function commandsFromOtherEcosystems(root: string): ProjectCommand[] {
  const commands: ProjectCommand[] = [];

  if (exists(root, "go.mod")) {
    commands.push({ name: "构建", command: "go build ./...", source: "go.mod" });
    commands.push({ name: "测试", command: "go test ./...", source: "go.mod" });
  }

  if (exists(root, "Cargo.toml")) {
    commands.push({ name: "构建", command: "cargo build", source: "Cargo.toml" });
    commands.push({ name: "测试", command: "cargo test", source: "Cargo.toml" });
  }

  if (exists(root, "pyproject.toml") || exists(root, "requirements.txt") || exists(root, "setup.py")) {
    if (exists(root, "requirements.txt")) {
      commands.push({
        name: "安装依赖",
        command: "pip install -r requirements.txt",
        source: "requirements.txt",
      });
    } else if (exists(root, "pyproject.toml")) {
      const pyproject = readUtf8(path.join(root, "pyproject.toml"), 20_000) ?? "";
      if (/\[tool\.poetry\]/.test(pyproject)) {
        commands.push({ name: "安装依赖", command: "poetry install", source: "pyproject.toml" });
      } else {
        commands.push({ name: "安装依赖", command: "pip install -e .", source: "pyproject.toml" });
      }
      if (exists(root, "poetry.lock")) {
        commands[commands.length - 1] = {
          name: "安装依赖",
          command: "poetry install",
          source: "poetry.lock",
        };
      }
    }
    if (
      exists(root, "pytest.ini") ||
      exists(root, "tox.ini") ||
      exists(root, "tests") ||
      exists(root, "test") ||
      /pytest/.test(readUtf8(path.join(root, "pyproject.toml"), 20_000) ?? "")
    ) {
      commands.push({ name: "测试", command: "pytest", source: "pytest 配置 / tests 目录" });
    }
  }

  if (exists(root, "pom.xml")) {
    commands.push({ name: "测试", command: "mvn test", source: "pom.xml" });
  }
  if (exists(root, "build.gradle") || exists(root, "build.gradle.kts")) {
    commands.push({ name: "测试", command: "./gradlew test", source: "Gradle" });
  }

  return commands;
}

/** 合并命令：同名只保留第一条，安装依赖永远排最前 */
function mergeCommands(...groups: ProjectCommand[][]): ProjectCommand[] {
  const seen = new Set<string>();
  const result: ProjectCommand[] = [];
  for (const group of groups) {
    for (const command of group) {
      if (seen.has(command.name)) continue;
      seen.add(command.name);
      result.push(command);
    }
  }
  const order = ["安装依赖", "开发", "构建", "测试", "类型检查", "lint", "格式化", "检查"];
  return result.sort((a, b) => {
    const ai = order.indexOf(a.name);
    const bi = order.indexOf(b.name);
    return (ai < 0 ? 99 : ai) - (bi < 0 ? 99 : bi);
  });
}

function detectTestFramework(root: string, pkg: Record<string, unknown> | null): string | undefined {
  const deps = {
    ...((pkg?.dependencies ?? {}) as Record<string, unknown>),
    ...((pkg?.devDependencies ?? {}) as Record<string, unknown>),
  };
  for (const name of ["vitest", "jest", "mocha", "ava", "node:test"]) {
    if (name in deps) return name;
  }
  if (exists(root, "pytest.ini") || exists(root, "tests") || exists(root, "test")) {
    if (exists(root, "pyproject.toml") || exists(root, "requirements.txt")) return "pytest";
  }
  if (exists(root, "go.mod")) return "go test";
  if (exists(root, "Cargo.toml")) return "cargo test";
  return undefined;
}

/** 统计一个目录下（递归、跳过忽略目录）的文件与子目录数 */
function countTree(dir: string, depth = 0): { files: number; dirs: number } {
  let files = 0;
  let dirs = 0;
  if (depth > 8) return { files, dirs };
  let entries: fs.Dirent[];
  try {
    entries = fs.readdirSync(dir, { withFileTypes: true });
  } catch {
    return { files, dirs };
  }
  for (const entry of entries) {
    if (entry.name.startsWith(".") && entry.name !== ".github") continue;
    if (entry.isDirectory()) {
      if (isIgnoredDir(entry.name)) continue;
      dirs += 1;
      const child = countTree(path.join(dir, entry.name), depth + 1);
      files += child.files;
      dirs += child.dirs;
    } else if (entry.isFile()) {
      files += 1;
    }
  }
  return { files, dirs };
}

function scanDirectories(root: string): ProjectDirectory[] {
  let entries: fs.Dirent[];
  try {
    entries = fs.readdirSync(root, { withFileTypes: true });
  } catch {
    return [];
  }
  return entries
    .filter((entry) => entry.isDirectory())
    .filter((entry) => !isIgnoredDir(entry.name))
    // 隐藏目录（`.officecli` / `.workbuddy` 等）不镜像，也不该出现在「整体架构」表里
    .filter((entry) => !isHiddenDir(entry.name))
    .map((entry) => {
      const abs = path.join(root, entry.name);
      const counts = countTree(abs);
      return {
        name: entry.name,
        files: counts.files,
        dirs: counts.dirs,
      };
    })
    .sort((a, b) => a.name.localeCompare(b.name))
    .slice(0, 20);
}

/* ------------------------------------------------------------------ */
/* 目录镜像：每个文件一条事实，供 docs/<原路径>.md 使用                    */
/* ------------------------------------------------------------------ */

/**
 * 每个文件最多读多少字节来提取摘要与导出符号。
 *
 * 取 512KB：符号提取需要看到完整文件 —— 大文件的核心导出常在 16KB 之后
 * （如 `src/core/agent.ts` 的 `Agent` 类、`src/tools/a-share.ts` 的 `aShareTools`），
 * 只读 16KB 时这些页面会显示「未提取到导出 / 定义符号」。
 */
const MAX_FILE_HEAD_BYTES = 512 * 1024;

/** 无法从注释/内容归纳时的已知文件职责（仅限事实性描述，不按文件名猜测） */
const FILE_SUMMARY_PRESETS: Record<string, string> = {
  ".gitignore": "Git 忽略规则：不提交依赖、构建产物与本地运行数据",
  LICENSE: "项目许可证文本",
  "__init__.py": "Python 包初始化文件",
  "vitest.config.ts": "vitest 测试配置（测试环境与用例范围）",
  "vitest.config.js": "vitest 测试配置（测试环境与用例范围）",
  "jest.config.ts": "Jest 测试配置",
  "jest.config.js": "Jest 测试配置",
};

/**
 * 不进入镜像的目录：
 * - `IGNORED_DIRS`（依赖 / 构建产物 / 工具缓存）；
 * - `docs/` —— 镜像的**输出**，不能自己镜像自己；
 * - `docs.bak-*` —— `/init` 覆盖前留下的备份，不该再被扫描进来。
 */
function isIgnoredDir(name: string): boolean {
  return IGNORED_DIRS.has(name) || name === "docs" || name.startsWith("docs.bak-");
}

/** 目录遍历时的忽略判断：隐藏目录一律跳过（`.github` 除外） */
function isHiddenDir(name: string): boolean {
  return name.startsWith(".") && name !== ".github";
}

/** 不镜像的根文件：AGENTS.md 是骨架入口本身，不是被说明的对象 */
function isMirrorExcludedFile(rel: string): boolean {
  if (rel.toLowerCase() === "agents.md") return true;
  // 历史备份（AGENTS.md.bak-xxx / 旧版 --force 产物）不参与镜像
  if (/\.bak-[^/]+$/.test(rel)) return true;
  return false;
}

/** 不进入目录级说明、直接静默跳过的目录（版本库 / IDE / 工具数据 / 临时目录） */
const SILENT_SKIP_DIRS = new Set([
  ".git",
  ".hg",
  ".svn",
  ".idea",
  ".vscode",
  ".xuanzhu",
  ".codebuddy",
  ".claude",
  "tmp",
  "temp",
]);

/** 常见 Python 虚拟环境目录名（隐藏的 `.venv` 也识别） */
const PYTHON_VENV_NAMES = new Set(["venv", ".venv", "virtualenv", ".virtualenv"]);
/** 第三方依赖目录 */
const VENDOR_NAMES = new Set(["vendor", "Pods", "bower_components"]);

/**
 * 识别虚拟环境 / 依赖 / 构建目录并返回目录级说明。
 *
 * 这些目录**不逐文件镜像**（node_modules / venv 动辄数万文件），只在所在目录的 INDEX 里给一行说明。
 * 返回 null 的目录继续按其他规则跳过（隐藏目录 / 静默目录等）。
 */
function classifyIgnoredDir(
  abs: string,
  name: string,
): { kind: IgnoredDirInfo["kind"]; summary: string } | null {
  if (SILENT_SKIP_DIRS.has(name)) return null;
  // 隐藏目录只识别 `.venv` / `.virtualenv` 这类虚拟环境，其余（.git、.pytest_cache 等）静默跳过
  if (name.startsWith(".") && !PYTHON_VENV_NAMES.has(name)) return null;
  if (name === "node_modules") {
    return {
      kind: "node-modules",
      summary: "Node.js 依赖目录（node_modules）：包管理器安装的第三方依赖，不逐文件镜像",
    };
  }
  if (PYTHON_VENV_NAMES.has(name) || exists(abs, "pyvenv.cfg") || exists(abs, "conda-meta")) {
    return {
      kind: "python-venv",
      summary: "Python 虚拟环境：解释器与第三方依赖所在目录，不逐文件镜像",
    };
  }
  if (VENDOR_NAMES.has(name)) {
    return {
      kind: "vendor",
      summary: "第三方依赖目录（vendor）：随项目引入 / 锁定的第三方代码，不逐文件镜像",
    };
  }
  if (IGNORED_DIRS.has(name)) {
    return {
      kind: "build-cache",
      summary: `构建 / 缓存产物目录（${name}）：自动生成，不逐文件镜像`,
    };
  }
  return null;
}

interface FileHead {
  text: string;
  binary: boolean;
}

/** 只读文件头；二进制（含 NUL 字节）不解析内容（按文件大小分配缓冲，避免大仓库里每个文件都分配 512KB） */
function readHead(abs: string): FileHead | null {
  try {
    const fd = fs.openSync(abs, "r");
    try {
      const size = Math.max(0, Math.min(fs.fstatSync(fd).size, MAX_FILE_HEAD_BYTES));
      const buffer = new Uint8Array(size);
      const read = size > 0 ? fs.readSync(fd, buffer, 0, size, 0) : 0;
      const chunk = buffer.subarray(0, read);
      if (chunk.indexOf(0) >= 0) return { text: "", binary: true };
      return { text: new TextDecoder().decode(chunk), binary: false };
    } finally {
      fs.closeSync(fd);
    }
  } catch {
    return null;
  }
}

/** 注释行 → 纯文本（去掉 `//`、`/*`、`*`、`#` 前缀与行尾的注释闭合符） */
function cleanCommentLine(line: string): string {
  return line
    .replace(/^\s*(?:\/\/+|\/\*+|\*+|#+)\s?/, "")
    .replace(/\*\/\s*$/, "")
    .replace(/\s+/g, " ")
    .replace(/^[\s:：-]+/, "")
    .trim();
}

/**
 * 分隔线 / 装饰性注释（如 `.gitignore` 顶部的 `# ── 依赖 ──`）不是文件职责。
 * 只由符号组成、没有任何文字的行一律跳过。
 */
function isDecorativeComment(text: string): boolean {
  const compact = text.replace(/\s+/g, "");
  if (/^[-—–─=_*~·.#]+$/.test(compact)) return true;
  const trimmed = text.trim();
  // `── 依赖 ──────` 这种带短标题的横幅分隔线也不是职责
  return /^[-—–─=_*~·#]{2,}.*[-—–─=_*~·#]{2,}$/.test(trimmed);
}

/**
 * 把首段注释行合并成一句说明。
 *
 * 旧实现只取首行，遇到跨行注释会在逗号 / 冒号中间直接断掉
 * （README 断在「运行测试，」、`src/a/regime.ts` 断在「部分已随」）。
 */
function joinSummaryLines(lines: string[]): string {
  const joined = lines.join(" ").replace(/\s+/g, " ").trim();
  if (joined.length <= 160) return joined;
  const cut = joined.slice(0, 160);
  for (const stop of ["。", "！", "？", "；"]) {
    const index = cut.lastIndexOf(stop);
    if (index >= 40) return cut.slice(0, index + 1);
  }
  return `${cut.trimEnd()}…`;
}

/**
 * 取注释正文首段（多行合并，跳过空行、装饰行、代码块与 `@param` 之类的标签）。
 *
 * 首段以冒号结尾（引出下面的代码块 / 列表）时并入下一段正文，
 * 避免 `macd.ts` 这类「MACD（12/26/9），A 股软件口径：」断在冒号处。
 */
function summaryFromBlock(body: string): string | undefined {
  const paragraphs: string[][] = [];
  let current: string[] = [];
  let inFence = false;
  const flush = (): void => {
    if (current.length > 0) paragraphs.push(current);
    current = [];
  };
  for (const raw of body.split(/\r?\n/)) {
    const line = cleanCommentLine(raw);
    if (/^(?:```|~~~)/.test(line)) {
      inFence = !inFence;
      flush();
      continue;
    }
    if (inFence) continue;
    if (!line) {
      flush();
      continue;
    }
    if (line.startsWith("@")) break;
    if (isDecorativeComment(line)) {
      flush();
      continue;
    }
    current.push(line);
  }
  flush();
  if (paragraphs.length === 0) return undefined;
  let text = joinSummaryLines(paragraphs[0]);
  if (/[：:]$/.test(text) && paragraphs[1]) {
    const next = paragraphs[1].filter((line) => !/^[-*•]\s/.test(line));
    if (next.length > 0) {
      text = joinSummaryLines([text.replace(/[：:]$/, "："), ...next]);
    }
  }
  return text;
}

/**
 * 注释块之前只有 shebang / 注释 / import / require 时，视为「文件头注释」。
 *
 * 允许 import 是因为本项目的文件普遍写成「先 import，再写文件头说明」；
 * 但类成员、函数内部的注释不会通过 —— 它们前面有类 / 函数声明，不是文件级说明。
 */
function isHeaderPosition(prefix: string): boolean {
  const cleaned = prefix
    .replace(/^#![^\n]*\n/, "")
    .replace(/\/\*[\s\S]*?\*\//g, "")
    .replace(/^\s*\/\/.*$/gm, "")
    .replace(/^\s*#.*$/gm, "")
    .replace(/^\s*import\s+[\s\S]*?from\s*["'][^"']+["'];?/gm, "")
    .replace(/^\s*import\s*["'][^"']+["'];?/gm, "")
    .replace(/^\s*export\s+\*\s+from\s*["'][^"']+["'];?/gm, "")
    .replace(/^\s*(?:const|let|var)\s+.+?=\s*require\([^)]*\);?/gm, "")
    .replace(/^\s*use\s+[^;]+;/gm, "")
    .trim();
  return cleaned.length === 0;
}

/**
 * 文档注释摘要（`/** … *\/`）—— **只认文件头**。
 *
 * 不能取「第一个文档注释」：那经常是某个字段 / 私有函数的说明（如「最多自动继续多少轮」），
 * 与文件职责无关，写进镜像页就是错误信息。没有文件头注释时宁可按导出符号归纳，
 * 也不猜用途。
 */
function blockCommentSummary(text: string): string | undefined {
  const match = /\/\*\*([\s\S]*?)\*\//.exec(text);
  if (!match) return undefined;
  if (!isHeaderPosition(text.slice(0, match.index ?? 0))) return undefined;

  // 文件头注释与下面的代码之间有空行；紧跟声明的注释是「那个声明的说明」，不是文件职责。
  // 例外：多段式注释紧贴 `export`（典型是 `src/a/index.ts` 这类 barrel 入口）也算文件级说明。
  const after = text.slice((match.index ?? 0) + match[0].length).split(/\r?\n/);
  const separated = after.length > 1 && after[0].trim() === "" && after[1].trim() === "";
  const hasInnerBlank = /(?:\r?\n)[ \t]*(?:\/\*\*|\*+|\/\/)?[ \t]*(?:\r?\n)/.test(match[1]);
  const multiParagraph = match[1]
    .split(/\r?\n/)
    .filter((line) => cleanCommentLine(line).length > 0).length >= 2;
  const firstCode = (after.find((line) => line.trim() !== "") ?? "").trim();
  const headerForReexport = hasInnerBlank && multiParagraph && /^export\b/.test(firstCode);
  if (!separated && !headerForReexport) return undefined;

  return summaryFromBlock(match[1]);
}

/** PowerShell 块注释 `<# … #>` 的文件头摘要 */
function psBlockCommentSummary(text: string): string | undefined {
  const match = /^\s*<#([\s\S]*?)#>/.exec(text);
  if (!match) return undefined;
  return summaryFromBlock(match[1]);
}

/** 文件顶部连续的 `//` / `#` 注释的首段（跳过 shebang、空行与装饰性分隔线） */
function lineCommentSummary(text: string): string | undefined {
  const lines = text.split(/\r?\n/);
  let index = 0;
  while (index < lines.length && (!lines[index].trim() || lines[index].startsWith("#!"))) index++;
  if (!/^\s*(?:\/\/|#)/.test(lines[index] ?? "")) return undefined;
  const paragraph: string[] = [];
  for (; index < lines.length; index++) {
    const raw = lines[index];
    if (!/^\s*(?:\/\/|#)/.test(raw)) break;
    const line = cleanCommentLine(raw);
    if (!line) {
      if (paragraph.length > 0) break;
      continue;
    }
    if (isDecorativeComment(line)) {
      if (paragraph.length > 0) break;
      continue;
    }
    paragraph.push(line);
  }
  return paragraph.length > 0 ? joinSummaryLines(paragraph) : undefined;
}

/** Python 文件顶部的 docstring 首行 */
function docstringSummary(text: string): string | undefined {
  const body = text.replace(/^#![^\n]*\n/, "");
  const match = /^\s*("""|''')([\s\S]*?)\1/.exec(body);
  if (!match) return undefined;
  const line = match[2]
    .split(/\r?\n/)
    .map((item) => item.trim())
    .find(Boolean);
  return line?.slice(0, 160);
}

/** Markdown：一级标题 + 第一段正文（多行合并；跳过代码块、引用与表格） */
function markdownSummary(text: string): string | undefined {
  // SKILL.md 等带 YAML frontmatter（`---` 包起来）：优先用 description 当一句话说明
  const fm = /^---\r?\n([\s\S]*?)\r?\n---(?:\r?\n|$)/.exec(text);
  let heading: string | undefined;
  let restText = text;
  if (fm) {
    const meta = fm[1];
    const desc = /^description:\s*(.+)$/m
      .exec(meta)?.[1]
      ?.trim()
      .replace(/^["']|["']$/g, "");
    if (desc) return desc.slice(0, 160);
    heading = /^name:\s*(.+)$/m
      .exec(meta)?.[1]
      ?.trim()
      .replace(/^["']|["']$/g, "");
    restText = text.slice(fm[0].length);
  }
  const paragraph: string[] = [];
  let inFence = false;
  let done = false;
  for (const raw of restText.split(/\r?\n/)) {
    const line = raw.trim();
    if (done) break;
    if (line.startsWith("```") || line.startsWith("~~~")) {
      inFence = !inFence;
      if (paragraph.length > 0) break;
      continue;
    }
    if (inFence) continue;
    if (!line) {
      if (paragraph.length > 0) break;
      continue;
    }
    if (/^#{1,6}\s+/.test(line)) {
      if (!heading) heading = line.replace(/^#{1,6}\s+/, "").trim();
      else if (paragraph.length > 0) {
        done = true;
        break;
      }
      continue;
    }
    if (line.startsWith(">") || line.startsWith("|") || line.startsWith("![") || line.startsWith("<")) {
      if (paragraph.length > 0) {
        done = true;
        break;
      }
      continue;
    }
    paragraph.push(line);
  }
  const body = paragraph.length > 0 ? joinSummaryLines(paragraph) : undefined;
  if (heading && body) return `${heading} — ${body}`.slice(0, 160);
  return heading?.slice(0, 160) ?? body?.slice(0, 160);
}

/** 测试文件没有文件头注释时，用第一个 `describe("…")` 的名称当职责 */
function testDescribeSummary(text: string): string | undefined {
  const match = /\bdescribe\s*\(\s*(['"`])([\s\S]*?)\1/.exec(text);
  if (!match) return undefined;
  const title = match[2].replace(/\s+/g, " ").trim();
  return title ? title.slice(0, 160) : undefined;
}

/** 是否测试文件（与 AI 批处理同一口径） */
function isTestPath(rel: string): boolean {
  return (
    /(^|\/)(test|tests|__tests__)\//.test(rel) || /\.(test|spec)\.[a-z0-9]+$/i.test(rel)
  );
}

/** 导出 / 定义符号（只取顶层声明，不做类型推断） */
function extractSymbols(text: string, ext: string): string[] {
  const found: string[] = [];
  const push = (name?: string): void => {
    if (!name || found.includes(name) || found.length >= 12) return;
    found.push(name);
  };

  if ([".ts", ".tsx", ".js", ".jsx", ".mjs", ".cjs"].includes(ext)) {
    for (const match of text.matchAll(
      /\bexport\s+(?:default\s+)?(?:async\s+)?(?:abstract\s+)?(?:function|class|const|let|var|interface|type|enum)\s+([A-Za-z_$][\w$]*)/g,
    )) {
      push(match[1]);
    }
    for (const match of text.matchAll(/\bexport\s*\{([^}]+)\}/g)) {
      for (const part of match[1].split(",")) {
        const name = part.trim().split(/\s+as\s+/).pop()?.trim();
        if (name && /^[A-Za-z_$][\w$]*$/.test(name)) push(name);
      }
    }
  } else if (ext === ".py") {
    for (const match of text.matchAll(/^(?:async\s+)?(?:def|class)\s+([A-Za-z_]\w*)/gm)) {
      push(match[1]);
    }
  } else if (ext === ".go") {
    for (const match of text.matchAll(/^(?:func|type)\s+(?:\([^)]*\)\s*)?([A-Za-z_]\w*)/gm)) {
      push(match[1]);
    }
  }
  return found;
}

/** 只有 `export * from "…"` 的 barrel 文件：用聚合的模块名当摘要（不编造职责） */
function reexportSummary(text: string): string | undefined {
  const mods = [...text.matchAll(/\bexport\s+\*\s+from\s+["']([^"']+)["']/g)]
    .map((match) => match[1].split("/").filter(Boolean).pop() ?? "")
    .filter((name) => name && name !== "index");
  if (mods.length === 0) return undefined;
  const unique = [...new Set(mods)];
  const shown = unique.slice(0, 6).map((name) => `\`${name}\``).join("、");
  return `聚合导出 ${shown}${unique.length > 6 ? " 等" : ""} 模块`;
}

/** 无法从注释得到说明时，按导出符号归纳 */
function symbolSummary(symbols: string[]): string {
  if (symbols.length === 0) return "（待补充：该文件的职责）";
  const shown = symbols.slice(0, 6).map((name) => `\`${name}\``).join("、");
  return `导出 ${shown}${symbols.length > 6 ? " 等" : ""}`;
}

/** 同名的测试文件：`test/<base>.test.ts`、`test/<目录>-<base>.test.ts`、`test/<目录>.test.ts` */
function findTests(root: string, rel: string): string[] {
  const base = path.posix.basename(rel).replace(/\.[^.]+$/, "");
  if (!base) return [];
  const segments = path.posix
    .dirname(rel)
    .split("/")
    .filter((segment) => segment && segment !== "." && segment !== "src");
  const names: string[] = [];
  for (const dir of ["test", "tests"]) {
    const candidates = [
      `${base}.test.ts`,
      `${base}.spec.ts`,
      ...segments.slice().reverse().map((segment) => `${segment}-${base}.test.ts`),
      ...segments.slice().reverse().map((segment) => `${segment}.test.ts`),
    ];
    for (const name of candidates) {
      const candidate = `${dir}/${name}`;
      if (!names.includes(candidate) && exists(root, candidate)) names.push(candidate);
    }
    if (names.length >= 3) break;
  }
  return names.slice(0, 3);
}

/** 单个文件的确定性摘要 */
function describeFile(root: string, rel: string): ProjectFileInfo {
  const name = path.posix.basename(rel);
  const dir = path.posix.dirname(rel) === "." ? "" : path.posix.dirname(rel);
  const ext = path.posix.extname(name).toLowerCase();
  const head = readHead(path.join(root, rel));
  const text = head?.text ?? "";

  let summary: string;
  if (!head || head.binary) {
    summary = "二进制文件（不解析内容）";
  } else if (ext === ".md" || ext === ".mdx") {
    summary = markdownSummary(text) ?? "（待补充：这篇文档讲什么）";
  } else if (ext === ".json") {
    const preset: Record<string, string> = {
      "package.json": "npm 包配置：脚本、依赖与包元信息",
      "package-lock.json": "npm 依赖锁定文件（自动生成，不要手改）",
      "tsconfig.json": "TypeScript 编译配置",
    };
    summary =
      preset[name] ??
      (text.trimStart().startsWith("{") ? "JSON 配置 / 数据文件" : "JSON 数据文件");
  } else {
    const symbols = extractSymbols(text, ext);
    summary =
      blockCommentSummary(text) ??
      psBlockCommentSummary(text) ??
      docstringSummary(text) ??
      lineCommentSummary(text) ??
      (isTestPath(rel) ? testDescribeSummary(text) : undefined) ??
      FILE_SUMMARY_PRESETS[name] ??
      reexportSummary(text) ??
      symbolSummary(symbols);
  }

  return {
    rel,
    dir,
    name,
    summary,
    // 测试文件的「导出符号」正则会把夹具字符串里的代码（如 `export const b = 2`）也算进来，故不提取
    symbols: !isTestPath(rel) && head && !head.binary ? extractSymbols(text, ext) : [],
    tests: findTests(root, rel),
  };
}

/** 解析相对 import 指向的已知文件（补全常见脚本扩展名 / index 文件） */
const IMPORT_EXTS = [".ts", ".tsx", ".mts", ".cts", ".js", ".jsx", ".mjs", ".cjs", ".py"];

function resolveImportPath(fromDir: string, spec: string, known: Set<string>): string | null {
  if (!spec.startsWith(".")) return null;
  const base = path.posix.normalize(path.posix.join(fromDir, spec)).replace(/^\.\//, "");
  const candidates = [
    base,
    ...IMPORT_EXTS.map((ext) => `${base}${ext}`),
    ...IMPORT_EXTS.map((ext) => `${base}/index${ext}`),
  ];
  for (const candidate of candidates) {
    if (known.has(candidate)) return candidate;
  }
  return null;
}

/**
 * 按测试文件的相对 import 反查「哪些测试覆盖了这个源文件」。
 * 只按同名匹配会漏掉 `agent-rollback.test.ts` → `src/core/agent.ts` 这类测试。
 */
function collectTestImporters(
  root: string,
  files: ProjectFileInfo[],
): Map<string, string[]> {
  const known = new Set(files.map((file) => file.rel));
  const map = new Map<string, string[]>();
  for (const file of files) {
    if (!isTestPath(file.rel)) continue;
    const ext = path.posix.extname(file.rel).toLowerCase();
    if (!IMPORT_EXTS.includes(ext)) continue;
    const head = readHead(path.join(root, file.rel));
    const text = head?.text ?? "";
    const fromDir = path.posix.dirname(file.rel);
    const specs = new Set<string>();
    for (const match of text.matchAll(
      /(?:from\s+|import\s*\(\s*|require\s*\(\s*)["'](\.[^"']+)["']/g,
    )) {
      specs.add(match[1]);
    }
    for (const spec of specs) {
      const target = resolveImportPath(fromDir, spec, known);
      if (!target || isTestPath(target)) continue;
      const list = map.get(target) ?? [];
      if (!list.includes(file.rel)) list.push(file.rel);
      map.set(target, list);
    }
  }
  return map;
}

/**
 * 递归收集要镜像的文件与全部目录（**不设文件数量上限**）。
 *
 * 粒度是**每个文件**（`docs/src/init/index.ts.md`），但不是每个目录都要逐文件镜像：
 * - 虚拟环境 / 依赖 / 构建目录（node_modules、venv、.venv、vendor、dist 等）只记录到
 *   `ignoredDirs`（目录级说明），不递归、不生成文件页；
 * - `docs/` 与 `docs.bak-*` 是生成物 / 备份，静默跳过；
 * - 其余隐藏目录（.git、IDE、工具数据等）按原规则跳过。
 */
function scanMirror(root: string): {
  files: ProjectFileInfo[];
  dirs: string[];
  ignoredDirs: IgnoredDirInfo[];
} {
  const files: ProjectFileInfo[] = [];
  const dirs: string[] = [];
  const ignoredDirs: IgnoredDirInfo[] = [];

  const walk = (relDir: string): void => {
    let entries: fs.Dirent[];
    try {
      entries = fs.readdirSync(relDir ? path.join(root, relDir) : root, {
        withFileTypes: true,
      });
    } catch {
      return;
    }

    const sorted = entries.sort((a, b) => {
      if (a.isDirectory() !== b.isDirectory()) return a.isDirectory() ? -1 : 1;
      return a.name.localeCompare(b.name);
    });

    for (const entry of sorted) {
      const rel = relDir ? `${relDir}/${entry.name}` : entry.name;
      if (entry.isDirectory()) {
        if (entry.name === "docs" || entry.name.startsWith("docs.bak-")) continue;
        const ignored = classifyIgnoredDir(path.join(root, rel), entry.name);
        if (ignored) {
          ignoredDirs.push({ rel, kind: ignored.kind, summary: ignored.summary });
          continue;
        }
        if (isIgnoredDir(entry.name) || isHiddenDir(entry.name)) continue;
        dirs.push(rel);
        walk(rel);
      } else if (entry.isFile()) {
        if (isMirrorExcludedFile(rel)) continue;
        files.push(describeFile(root, rel));
      }
    }
  };

  walk("");
  return { files, dirs, ignoredDirs };
}

/** 扫描项目，返回生成规范所需的事实 */
export function scanProject(cwd: string): ProjectFacts {
  const root = path.resolve(cwd);
  const pkgPath = path.join(root, "package.json");
  const pkg = exists(root, "package.json") ? readJson(pkgPath) : null;

  const name =
    (typeof pkg?.name === "string" && pkg.name.trim()) || path.basename(root) || "project";
  const version = typeof pkg?.version === "string" ? pkg.version : undefined;
  const description = detectDescription(root, pkg);
  const packageManager = detectPackageManager(root);

  const languages: string[] = [];
  for (const marker of LANGUAGE_MARKERS) {
    if (!exists(root, marker.file)) continue;
    if (!languages.includes(marker.label)) languages.push(marker.label);
  }
  if (pkg) {
    const deps = {
      ...((pkg.dependencies ?? {}) as Record<string, unknown>),
      ...((pkg.devDependencies ?? {}) as Record<string, unknown>),
    };
    if ("react" in deps && !languages.includes("React")) languages.push("React");
    if ("vue" in deps && !languages.includes("Vue")) languages.push("Vue");
    if ("express" in deps && !languages.includes("Express")) languages.push("Express");
    if ("next" in deps && !languages.includes("Next.js")) languages.push("Next.js");
  }

  const commands = mergeCommands(
    commandsFromPackage(root, pkg, packageManager),
    commandsFromMakefile(root),
    commandsFromOtherEcosystems(root),
  );

  const configs = CONFIG_CANDIDATES.filter((rel) => exists(root, rel));

  let topEntryNames: string[] = [];
  try {
    topEntryNames = fs.readdirSync(root);
  } catch {
    // 读不了就当作空
  }
  const hasAgents = topEntryNames.some((name) => name.toLowerCase() === "agents.md");
  const hasDocsDir = topEntryNames.some((name) => name.toLowerCase() === "docs") &&
    exists(root, "docs");

  const counts = countTree(root);

  const rawScripts: Record<string, string> = {};
  const scripts = (pkg?.scripts ?? {}) as Record<string, unknown>;
  for (const [key, value] of Object.entries(scripts)) {
    if (typeof value === "string") rawScripts[key] = value;
  }

  const mirror = scanMirror(root);
  // 同名匹配之外，再用测试文件的相对 import 反查（补全相关测试）
  const importers = collectTestImporters(root, mirror.files);
  const files = mirror.files.map((file) => {
    if (isTestPath(file.rel)) return file;
    const extra = importers.get(file.rel);
    if (!extra || extra.length === 0) return file;
    const merged = [...file.tests];
    for (const test of extra) {
      if (!merged.includes(test)) merged.push(test);
    }
    return { ...file, tests: merged.slice(0, 3) };
  });

  return {
    root,
    name,
    version,
    description,
    languages,
    packageManager,
    testFramework: detectTestFramework(root, pkg),
    commands,
    directories: scanDirectories(root),
    files,
    dirs: mirror.dirs,
    ignoredDirs: mirror.ignoredDirs.sort((a, b) => a.rel.localeCompare(b.rel)),
    configs,
    hasAgents,
    hasDocsDir,
    fileCount: counts.files,
    rawScripts: Object.keys(rawScripts).length > 0 ? rawScripts : undefined,
  };
}
