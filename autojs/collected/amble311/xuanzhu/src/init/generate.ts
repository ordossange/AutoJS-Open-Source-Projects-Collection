import * as path from "path";
import type { ProjectFacts, ProjectFileInfo } from "./scan";

/**
 * 规范文档生成 —— 只把**扫描到的事实**写进去。
 *
 * 固定设计（`/init` 的产出结构）：
 * 1. `docs/` 是**项目目录树的镜像摘要**：每个文件一页 `docs/<原路径>.md`，
 *    每个目录一份 `docs/<目录>/INDEX.md`，树结构与项目保持一致；
 * 2. `AGENTS.md` 只放**重要提示 + 整体架构 + 「细节在哪」**，不展开文件级说明；
 * 3. 内容由扫描事实生成；**模型补全（可选，`/init` 默认启用）** 只覆盖「文件职责 / 修改时注意 /
 *    目录职责」这几处，符号列表与相关测试仍由代码提取，取不到就写「待补充」。
 *
 * 例外：`docs/`（生成物本体）与根 `AGENTS.md`（入口骨架）不镜像 —— 否则会自己说明自己。
 */

export const AGENTS_FILE = "AGENTS.md";
export const DOCS_DIR = "docs";
export const DOCS_INDEX_FILE = `${DOCS_DIR}/INDEX.md`;

/**
 * AGENTS.md 必须以这三行开头（逐字）。
 *
 * 前两行是长期约定；第三行是「骨架同步」硬规则 —— 读 AGENTS 的 Agent 先被明确告知：
 * 改了项目文件，就必须回来更新 `docs/<原路径>.md` 与所在目录的 `INDEX.md`，
 * 否则镜像文档会静默过期，比没有文档更有害。
 */
export const AGENTS_MANDATORY_HEADER = [
  "（必须执行）本文档只设计与记录重要说明、详细设计文档位置的映射、总体框架等",
  "（必须执行）改动代码时同步更新此设计文档与文档中对应的docs下的明细设计文档；",
  "（必须执行）修改 / 新增 / 删除 / 重命名项目文件时，必须同步更新 `docs/` 下与它一一对应的骨架页" +
    "（`docs/<原路径>.md`）以及该文件所在目录的 `INDEX.md`，不允许让镜像文档静默过期；",
].join("\n");

/** 镜像页的路径：`src/init/index.ts` → `docs/src/init/index.ts.md` */
export function fileDocPath(rel: string): string {
  return `${DOCS_DIR}/${rel}.md`;
}

/** 目录索引的路径：`src/init` → `docs/src/init/INDEX.md`；根目录 → `docs/INDEX.md` */
export function dirIndexPath(dir: string): string {
  return dir ? `${DOCS_DIR}/${dir}/INDEX.md` : DOCS_INDEX_FILE;
}

/** 模型补全的说明（可选）：只填「职责 / 修改时注意 / 目录职责」，不改变文档结构 */
export interface InitAiEnrichment {
  files?: Record<string, { summary?: string; notes?: string[] }>;
  dirs?: Record<string, string>;
}

/**
 * 人工补充区块的起止标记。
 *
 * 重新运行 `xzh init` 时，生成器会读取旧页面里这对标记之间的内容并在新页面里原样保留 ——
 * 否则每次重建都会吞掉手写的设计说明（2026-12-18 实测：手写注意事项被整体替换覆盖）。
 */
export const MANUAL_START = "<!-- xzh:manual:start -->";
export const MANUAL_END = "<!-- xzh:manual:end -->";

/**
 * 提取旧页面里人工补充区块的内容。
 *
 * 结束标记取**最后一个**：手写正文里如果提到标记本身（例如设计说明里引用 `xzh:manual:end`），
 * 取第一个会把正文截断。缺结束标记时保留从开始标记到文件末尾的内容（宁可多保留也不丢）。
 */
export function extractManualBlock(text: string): string | undefined {
  const normalized = text.replace(/\r\n/g, "\n");
  const start = normalized.indexOf(MANUAL_START);
  if (start < 0) return undefined;
  const from = start + MANUAL_START.length;
  const end = normalized.lastIndexOf(MANUAL_END);
  if (end < from) {
    const tail = normalized.slice(from).replace(/^\n+|\n+$/g, "");
    return tail || undefined;
  }
  return normalized.slice(from, end).replace(/^\n+|\n+$/g, "");
}

interface GenerateDocOptions {
  ai?: InitAiEnrichment;
  /** 人工补充区块内容：relPath → 区块正文（由 planInit 从旧文档读取） */
  manual?: Record<string, string>;
}

/** 生成页面末尾的「人工补充」段（标记之间的内容在重建时原样保留） */
function manualSection(relPath: string, options: GenerateDocOptions): string[] {
  const body = (options.manual?.[relPath] ?? "").trim();
  return [
    "## 人工补充",
    "",
    "> 重新运行 `xzh init` / `/init` 时，本段（`xzh:manual` 标记之间）原样保留，可在此手写设计说明。",
    "",
    MANUAL_START,
    ...(body ? [body] : []),
    MANUAL_END,
    "",
  ];
}

/**
 * 摘要碎片清洗：去 markdown 修饰、标题—列表式的正文、过长截断。
 * （`skills/` 的 Markdown 摘要直接塞进表格会带反引号、列表符和截断残片）
 */
function cleanRoleFragment(raw: string): string {
  let text = raw.replace(/[`*_]/g, "").replace(/\s+/g, " ").trim();
  text = text.replace(/^[-•#>]+\s*/, "");
  // 干掉被截断的括号补充（如「Agent 研判层（每天一次，只作用于最终 5 只自选…」）
  text = text.replace(/[（(][^（）()]*…[^（）()]*[）)]?/g, "").trim();
  const dash = text.indexOf(" — ");
  if (dash > 0 && text.slice(dash + 3).trim().startsWith("-")) {
    text = text.slice(0, dash).trim();
  }
  if (text.length > 36) {
    const match = text.match(/^(.{8,36}?)[：:；;。，,]/);
    if (match) text = match[1];
  }
  return text.length > 34 ? `${text.slice(0, 33)}…` : text;
}

/** 表格里的目录职责（过长截断，详情见目录 INDEX 顶部） */
function clipRoleCell(text: string): string {
  return text.length > 90 ? `${text.slice(0, 89)}…` : text;
}

/**
 * 目录职责的规则汇总（不调模型）：用该目录**全部文件**的最新职责摘要合成一句话。
 *
 * 有子目录时**跨子目录取样**（每层先取每个子目录的代表文件），避免按字母序只看
 * 到第一个子目录里的几个文件（旧版 `src/` 的职责只提 `src/a` 的前三个文件）。
 */
function summarizeDirRole(
  facts: ProjectFacts,
  dir: string,
  options: GenerateDocOptions,
): string {
  const files = dir
    ? facts.files.filter((file) => file.dir === dir || file.dir.startsWith(`${dir}/`))
    : facts.files;
  const subdirs = directChildDirs(facts, dir);
  if (files.length === 0) {
    return subdirs.length > 0 ? `含 ${subdirs.length} 个子目录（无直属文件）` : "（空目录）";
  }

  const direct = files.filter((file) => file.dir === dir);
  const childGroups = subdirs
    .map((subdir) =>
      files.filter((file) => file.dir === subdir || file.dir.startsWith(`${subdir}/`)),
    )
    .filter((group) => group.length > 0);
  const groups = [...(direct.length > 0 ? [direct] : []), ...childGroups];

  const candidates: ProjectFileInfo[] = [];
  for (let round = 0; candidates.length < 3; round += 1) {
    let added = false;
    for (const group of groups) {
      const file = group[round];
      if (!file) continue;
      if (!candidates.includes(file)) candidates.push(file);
      added = true;
      if (candidates.length >= 3) break;
    }
    if (!added) break;
  }
  for (const file of files) {
    if (candidates.length >= 3) break;
    if (!candidates.includes(file)) candidates.push(file);
  }

  // 取样顺序：先按子目录轮流取的候选，再补其余文件
  const ordered = [...candidates];
  for (const file of files) {
    if (!ordered.includes(file)) ordered.push(file);
  }

  const picked: string[] = [];
  const fallback: string[] = [];
  const seen = new Set<string>();
  for (const file of ordered) {
    const raw = (
      options.ai?.files?.[file.rel]?.summary?.trim() ||
      file.summary ||
      ""
    ).trim();
    if (
      !raw ||
      raw.startsWith("（待补充") ||
      raw === "二进制文件（不解析内容）" ||
      file.name === "__init__.py"
    ) {
      continue;
    }
    const fragment = cleanRoleFragment(raw);
    if (!fragment || seen.has(fragment)) continue;
    seen.add(fragment);
    // 纯符号兜底（「导出 A、B 等」）信息量低：有真正的职责摘要时不拿来占名额
    if (raw.startsWith("导出 ")) {
      if (fallback.length < 3) fallback.push(fragment);
      continue;
    }
    picked.push(fragment);
    if (picked.length >= 3) break;
  }
  const chosen = picked.length > 0 ? picked : fallback;
  const scope =
    subdirs.length > 0
      ? `共 ${files.length} 个文件（${subdirs.length} 个子目录）`
      : `共 ${files.length} 个文件`;
  if (chosen.length === 0) return scope;
  const role = `${scope}：${chosen.join("；")}${files.length > chosen.length ? " 等" : ""}`;
  return role.length > 140 ? `${role.slice(0, 139)}…` : role;
}

/** 目录职责：始终由该目录下全部文件的最新摘要汇总（不依赖某一批模型的局部概括） */
function dirRoleOf(
  facts: ProjectFacts,
  dir: string,
  options: GenerateDocOptions,
): string {
  return summarizeDirRole(facts, dir, options);
}

function escapeCell(text: string): string {
  return text.replace(/\|/g, "\\|").replace(/\n/g, " ");
}

function code(text: string): string {
  return `\`${text}\``;
}

/** 从 `fromDoc` 指向 `toPath` 的相对链接（保证可被 docs.test 校验解析） */
function relLink(fromDoc: string, toPath: string): string {
  const rel = path.posix.relative(path.posix.dirname(fromDoc), toPath);
  return rel.startsWith(".") ? rel : `./${rel}`;
}

function parentDir(dir: string): string {
  const index = dir.lastIndexOf("/");
  return index < 0 ? "" : dir.slice(0, index);
}

function directChildDirs(facts: ProjectFacts, dir: string): string[] {
  return facts.dirs.filter((item) => parentDir(item) === dir);
}

function directChildFiles(facts: ProjectFacts, dir: string): ProjectFileInfo[] {
  return facts.files.filter((file) => file.dir === dir);
}

/** 当前目录下被折叠为「目录级说明」的虚拟环境 / 依赖 / 构建目录 */
function directChildIgnoredDirs(facts: ProjectFacts, dir: string): ProjectFacts["ignoredDirs"] {
  return facts.ignoredDirs.filter((item) => parentDir(item.rel) === dir);
}

/** 项目规模一句话（出现在 AGENTS / docs 索引里） */
function scaleLine(facts: ProjectFacts): string {
  const dirCount = facts.dirs.length + 1;
  const envNote =
    facts.ignoredDirs.length > 0
      ? `，另有 ${facts.ignoredDirs.length} 个虚拟环境 / 依赖目录（仅目录级说明）`
      : "";
  return `${facts.files.length} 个文件、${dirCount} 个目录${envNote}`;
}

/** 逐个文件生成镜像页 */
function buildFileDoc(
  file: ProjectFileInfo,
  options: GenerateDocOptions,
): string {
  const aiNote = options.ai?.files?.[file.rel];
  const summary = aiNote?.summary?.trim() || file.summary;
  const notes = (aiNote?.notes ?? []).map((note) => note.trim()).filter(Boolean);
  const docPath = fileDocPath(file.rel);
  const indexLink = relLink(docPath, dirIndexPath(file.dir));
  const dirLabel = file.dir ? `${file.dir}/` : "项目根";

  const lines: string[] = [
    `# ${code(file.rel)}`,
    "",
    `> 所属目录：[${code(dirLabel)}](${indexLink})`,
    "> 这是骨架页：改动这个文件时，请同步更新下面的「职责 / 关键符号 / 注意事项」，不要让说明停留在旧版本。",
    "",
    "## 职责",
    "",
    `- ${summary}`,
    "",
  ];

  if (file.symbols.length > 0) {
    lines.push("## 关键符号", "", ...file.symbols.map((name) => `- ${code(name)}`), "");
  } else {
    const isTest = /(^|\/)(test|tests|__tests__)\//.test(file.rel) || /\.(test|spec)\.[a-z0-9]+$/i.test(file.rel);
    lines.push(
      "## 关键符号",
      "",
      isTest ? "- （测试文件，无导出符号）" : "- （未提取到导出 / 定义符号）",
      "",
    );
  }

  if (file.tests.length > 0) {
    lines.push(
      "## 相关测试",
      "",
      ...file.tests.map(
        (test) => `- [${code(test)}](${relLink(docPath, test)})`,
      ),
      "",
    );
  } else {
    lines.push("## 相关测试", "", "- （未找到直接对应的测试文件）", "");
  }

  lines.push("## 修改时注意", "");
  if (notes.length > 0) {
    lines.push(...notes.map((note) => `- ${note}`));
  } else {
    lines.push("- （待补充：不变量、边界条件、容易踩的坑）");
  }
  lines.push("");
  lines.push(...manualSection(docPath, options));
  return lines.join("\n");
}

/** 目录索引页：子目录 + 本目录文件（每行一条说明） */
function buildDirIndexDoc(
  facts: ProjectFacts,
  dir: string,
  options: GenerateDocOptions,
): string {
  const dirRole = dir ? dirRoleOf(facts, dir, options) : undefined;
  const summaryOf = (file: ProjectFileInfo): string =>
    options.ai?.files?.[file.rel]?.summary?.trim() || file.summary;
  const docPath = dirIndexPath(dir);
  const subdirs = directChildDirs(facts, dir);
  const files = directChildFiles(facts, dir);
  const title = dir ? `${code(`${dir}/`)} 目录说明` : `${facts.name} 文档索引（目录摘要）`;

  const lines: string[] = [
    `# ${title}`,
    "",
    "> 这份目录是**项目目录树的镜像摘要**：每个文件一页 `docs/<原路径>.md`，" +
      "每个目录一份 `docs/<目录>/INDEX.md`，树结构与项目一致。",
    "> 例外：`docs/` 自身（生成物）与根 `AGENTS.md`（入口骨架）不镜像。",
    "> 项目里增删改文件后，请同步增删改这里的条目与对应页面。",
    "",
  ];
  if (dirRole) {
    lines.push(`> **目录职责**：${dirRole}`, "");
  }

  if (!dir) {
    const overview: string[] = [
      `- 项目：${code(facts.name)}${facts.version ? `（v${facts.version}）` : ""}`,
    ];
    if (facts.description) overview.push(`- 简介：${facts.description}`);
    if (facts.languages.length > 0) overview.push(`- 技术栈：${facts.languages.join("、")}`);
    if (facts.packageManager) overview.push(`- 包管理器：${facts.packageManager}`);
    if (facts.testFramework) overview.push(`- 测试：${facts.testFramework}`);
    overview.push(`- 规模：${scaleLine(facts)}`);
    lines.push("## 项目概览", "", ...overview, "");

    const commands = facts.commands
      .map((command) => `- ${command.name}：${code(command.command)}`)
      .join("\n");
    lines.push("## 常用命令", "", commands || "- （未检测到构建 / 测试命令）", "");
  }

  lines.push("## 子目录", "");
  if (subdirs.length === 0) {
    lines.push("- （无子目录）");
  } else {
    lines.push(
      "| 子目录 | 文件数（含子目录） | 职责 | 明细 |",
      "| --- | --- | --- | --- |",
    );
    for (const subdir of subdirs) {
      const count = facts.files.filter(
        (file) => file.dir === subdir || file.dir.startsWith(`${subdir}/`),
      ).length;
      const subIndex = dirIndexPath(subdir);
      const role = clipRoleCell(dirRoleOf(facts, subdir, options));
      lines.push(
        `| ${code(`${path.posix.basename(subdir)}/`)} | ${count} | ${escapeCell(role)} |` +
          ` [\`INDEX.md\`](${relLink(docPath, subIndex)}) |`,
      );
    }
  }
  lines.push("");

  const ignoredDirs = directChildIgnoredDirs(facts, dir);
  if (ignoredDirs.length > 0) {
    lines.push(
      "## 虚拟环境 / 依赖目录（不逐文件镜像）",
      "",
      "| 目录 | 说明 |",
      "| --- | --- |",
      ...ignoredDirs.map(
        (ignored) =>
          `| ${code(`${path.posix.basename(ignored.rel)}/`)} | ${escapeCell(ignored.summary)} |`,
      ),
      "",
    );
  }

  lines.push("## 文件", "");
  if (files.length === 0) {
    lines.push("- （本目录下没有文件）");
  } else {
    lines.push("| 文件 | 说明 |", "| --- | --- |");
    for (const file of files) {
      lines.push(
        `| [${code(file.name)}](${relLink(docPath, fileDocPath(file.rel))}) | ${escapeCell(summaryOf(file))} |`,
      );
    }
  }
  lines.push("");

  if (!dir) {
    lines.push(
      "## 说明",
      "",
      "- 虚拟环境 / 依赖 / 构建目录（`venv`、`.venv`、`node_modules`、`dist` 等）不逐文件镜像，只在所在目录的 INDEX 里给目录级说明；",
      "- 隐藏目录（`.git`、`.officecli` 等）不镜像；",
      "- `docs/` 是生成物本体，`AGENTS.md` 是入口骨架，二者也不镜像；",
      "- 找不到某类内容时，从上面的顶层目录进入对应的 `INDEX.md`。",
      "",
    );
  }

  lines.push(...manualSection(docPath, options));
  return lines.join("\n");
}

/** AGENTS.md：重要提示 + 整体架构 + 「细节在哪」 */
export function buildAgentsDoc(
  facts: ProjectFacts,
  options: GenerateDocOptions,
): string {
  const overview: string[] = [
    `- 项目：${code(facts.name)}${facts.version ? `（v${facts.version}）` : ""}`,
  ];
  if (facts.description) overview.push(`- 简介：${facts.description}`);
  if (facts.languages.length > 0) overview.push(`- 技术栈：${facts.languages.join("、")}`);
  if (facts.packageManager) overview.push(`- 包管理器：${facts.packageManager}`);
  if (facts.testFramework) overview.push(`- 测试：${facts.testFramework}`);
  overview.push(`- 规模：${scaleLine(facts)}`);

  const keyCommands = ["安装依赖", "开发", "构建", "测试", "类型检查", "lint", "格式化"];
  const commandLines = keyCommands
    .map((name) => facts.commands.find((command) => command.name === name))
    .filter((command): command is NonNullable<typeof command> => Boolean(command))
    .map((command) => `- ${command.name}：${code(command.command)}`);
  if (commandLines.length === 0) {
    commandLines.push("- （未检测到构建 / 测试命令，请补充到本文件与 `docs/INDEX.md`）");
  }

  // 只列**被镜像的顶层目录**（隐藏目录与 docs/ 不在其中），保证表里的链接必然存在
  const topDirs = facts.dirs.filter((dir) => !dir.includes("/"));
  const architecture =
    topDirs.length === 0
      ? "（未检测到顶层目录）"
      : [
          "| 目录 | 文件数 | 职责 | 明细 |",
          "| --- | --- | --- | --- |",
          ...topDirs.map((dir) => {
            const count = facts.files.filter(
              (file) => file.dir === dir || file.dir.startsWith(`${dir}/`),
            ).length;
            const role = clipRoleCell(dirRoleOf(facts, dir, options));
            return (
              `| ${code(`${dir}/`)} | ${count} | ${escapeCell(role)} |` +
              ` [\`docs/${dir}/INDEX.md\`](${relLink(AGENTS_FILE, dirIndexPath(dir))}) |`
            );
          }),
        ].join("\n");

  const topIgnored = facts.ignoredDirs.filter((item) => !item.rel.includes("/"));
  const ignoredNote =
    topIgnored.length > 0
      ? `\n\n- 虚拟环境 / 依赖目录（仅目录级说明，不逐文件镜像）：` +
        topIgnored.map((item) => `${code(`${item.rel}/`)}（${item.summary}）`).join("；") +
        "；明细见对应目录的 `INDEX.md`。"
      : "";

  const exampleDir = topDirs.includes("src") ? "src" : topDirs[0];
  const dirExample = exampleDir ? `（如 ${code(`docs/${exampleDir}/INDEX.md`)}）` : "";
  const exampleFile =
    facts.files.find((file) => file.rel.startsWith("src/"))?.rel ?? facts.files[0]?.rel;
  const fileExample = exampleFile ? `（如 ${code(`docs/${exampleFile}.md`)}）` : "";

  return `${AGENTS_MANDATORY_HEADER}

# ${facts.name} 开发规范

## 项目概览

${overview.join("\n")}

## 常用命令

${commandLines.join("\n")}

## 整体架构

${architecture}${ignoredNote}

- 修改某个目录前，先打开上表对应的 \`INDEX.md\`，再进入具体文件的镜像页；
- 目录依赖与模块边界以各页面事实为准。

## 文档地图

- 总索引 ${code(DOCS_INDEX_FILE)}；目录索引 ${code("docs/<目录>/INDEX.md")}${dirExample}；文件页 ${code("docs/<原路径>.md")}${fileExample}；
- 不镜像：${code("docs/")} 自身、${code(AGENTS_FILE)}（本文件）、隐藏目录（\`.git\`、\`.officecli\` 等）；虚拟环境 / 依赖 / 构建目录（\`venv\`、\`node_modules\`、\`dist\` 等）不逐文件镜像，仅在所在目录的 INDEX 中给目录级说明。

## 开发约定

- 修改后运行上面的测试 / 构建命令；无法验证时说明原因与风险。
- 本文件与 ${code("docs/")} 的说明按「事实」维护：写文件路径、符号名、命令、数据文件，不写「大概 / 应该」或推测。
- 页面缺失、条目对不上或说明已过期时，重跑 \`xzh init\` / \`/init\` 重建。
- 文档改动涉及设计 / 目录 / 命令 / 约定的变化时，**必须在最终回复里额外告知用户**，不要只提交文件改动。

${manualSection(AGENTS_FILE, options).join("\n")}`;
}

export interface GeneratedDoc {
  relPath: string;
  content: string;
}

/**
 * 生成全部规范文件（均为文本，不写盘）。
 *
 * 顺序不影响写入；`AGENTS.md` 放最后只是为了报告里显眼。
 */
export function generateProjectDocs(
  facts: ProjectFacts,
  options: GenerateDocOptions,
): GeneratedDoc[] {
  const docs: GeneratedDoc[] = [];

  for (const file of facts.files) {
    docs.push({ relPath: fileDocPath(file.rel), content: buildFileDoc(file, options) });
  }

  // 目录索引：根 + 每个实际存在的目录（深度优先，路径排序保证输出稳定）
  const dirs = ["", ...facts.dirs.slice().sort((a, b) => a.localeCompare(b))];
  for (const dir of dirs) {
    docs.push({
      relPath: dirIndexPath(dir),
      content: buildDirIndexDoc(facts, dir, options),
    });
  }

  docs.push({ relPath: AGENTS_FILE, content: buildAgentsDoc(facts, options) });
  return docs;
}
