import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { describe, expect, it } from "vitest";
import { applyInit, planHasChanges, planInit } from "../src/init";
import { scanProject } from "../src/init/scan";

/**
 * `xzh init` / `/init` 的扫描、镜像生成与替换策略。
 *
 * 所有用例都跑在临时目录里 —— **绝不能对仓库自身执行**（会把本项目的
 * AGENTS.md / docs 当成测试夹具改掉）。
 */

const tmpProject = (): string => fs.mkdtempSync(path.join(os.tmpdir(), "xzh-init-"));

const write = (root: string, rel: string, content: string | Buffer): void => {
  const file = path.join(root, rel);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(file, content);
};

/** 一个典型的 Node/TS 项目夹具 */
const makeNodeProject = (root: string): void => {
  write(
    root,
    "package.json",
    JSON.stringify(
      {
        name: "demo-app",
        version: "1.2.3",
        description: "演示项目",
        scripts: {
          dev: "vite",
          build: "tsc && vite build",
          test: "vitest run",
          lint: "eslint .",
        },
        devDependencies: { vitest: "^3.2.0", typescript: "^5.4.0" },
      },
      null,
      2,
    ),
  );
  write(root, "README.md", "# Demo\n\n这是演示项目的说明。\n");
  write(root, "tsconfig.json", "{\"compilerOptions\":{\"strict\":true}}\n");
  write(
    root,
    "src/index.ts",
    "/** 程序入口：拼装并启动应用。 */\n\nexport function main(): void {}\nexport const version = \"1.0.0\";\n",
  );
  write(root, "src/util.ts", "export const b = 2;\n");
  // 成员注释不是文件职责：没有任何「文件头」说明时按导出符号归纳
  write(
    root,
    "src/member.ts",
    "export class Widget {\n  /** 只是字段说明，不能当文件职责 */\n  size = 1;\n}\n",
  );
  write(root, "test/index.test.ts", "test('x', () => {});\n");
  // 必须被忽略
  write(root, "node_modules/pkg/index.js", "x\n");
  write(root, "dist/out.js", "x\n");
};

describe("项目扫描", () => {
  it("识别技术栈、命令、目录，并收集逐文件摘要", () => {
    const root = tmpProject();
    makeNodeProject(root);

    const facts = scanProject(root);

    expect(facts.name).toBe("demo-app");
    expect(facts.version).toBe("1.2.3");
    expect(facts.description).toBe("演示项目");
    expect(facts.languages).toContain("Node.js");
    expect(facts.languages).toContain("TypeScript");
    expect(facts.packageManager).toBe("npm");
    expect(facts.testFramework).toBe("vitest");

    expect(facts.commands.map((command) => command.name)).toContain("安装依赖");
    expect(facts.commands.find((command) => command.name === "测试")?.command).toBe(
      "npm run test",
    );

    const dirNames = facts.directories.map((dir) => dir.name);
    expect(dirNames).toContain("src");
    expect(dirNames).not.toContain("node_modules");
    expect(dirNames).not.toContain("dist");

    // 逐文件摘要：注释优先，其次按导出符号归纳
    const entry = facts.files.find((file) => file.rel === "src/index.ts")!;
    expect(entry.summary).toBe("程序入口：拼装并启动应用。");
    expect(entry.symbols).toEqual(expect.arrayContaining(["main", "version"]));
    expect(entry.tests).toContain("test/index.test.ts");

    const util = facts.files.find((file) => file.rel === "src/util.ts")!;
    expect(util.summary).toContain("导出");
    expect(util.summary).toContain("b");

    const member = facts.files.find((file) => file.rel === "src/member.ts")!;
    expect(member.summary).toBe("导出 `Widget`");
    expect(member.summary).not.toContain("字段说明");

    const readme = facts.files.find((file) => file.rel === "README.md")!;
    expect(readme.summary).toContain("Demo");

    // AGENTS.md 与 docs/ 不进镜像；依赖 / 构建产物也不进
    expect(facts.files.map((file) => file.rel)).not.toContain("AGENTS.md");
    expect(facts.files.map((file) => file.rel).some((rel) => rel.startsWith("docs/"))).toBe(false);
    expect(facts.files.map((file) => file.rel)).not.toContain("node_modules/pkg/index.js");
    expect(facts.files.map((file) => file.rel)).not.toContain("dist/out.js");

    // 目录清单包含空的 / 只有子目录的层级
    expect(facts.dirs).toContain("src");
    expect(facts.dirs).toContain("test");
  });

  it("二进制文件只标注类型，不尝试解析内容", () => {
    const root = tmpProject();
    write(root, "public/logo.png", Buffer.from([0x89, 0x50, 0x4e, 0x47, 0x00, 0x01]));

    const facts = scanProject(root);
    const logo = facts.files.find((file) => file.rel === "public/logo.png")!;
    expect(logo.summary).toBe("二进制文件（不解析内容）");
    expect(logo.symbols).toEqual([]);
  });
});

describe("扫描质量增强", () => {
  it("多行头注释合并成一句；分隔线注释不当职责；.gitignore 用预设说明", () => {
    const root = tmpProject();
    write(
      root,
      "src/multi.ts",
      "/**\n * 第一行说明：支持多行\n * 第二行补充细节。\n *\n * 第三段不并入。\n */\n\nexport const m = 1;\n",
    );
    write(root, ".gitignore", "# ── 依赖 ──────────────────\nnode_modules/\n");

    const facts = scanProject(root);
    const multi = facts.files.find((file) => file.rel === "src/multi.ts")!;
    expect(multi.summary).toBe("第一行说明：支持多行 第二行补充细节。");
    expect(multi.summary).not.toContain("第三段");
    const gitignore = facts.files.find((file) => file.rel === ".gitignore")!;
    expect(gitignore.summary).toContain("Git 忽略规则");
    expect(gitignore.summary).not.toContain("──");
  });

  it("大文件 16KB 之后的导出符号也能提取", () => {
    const root = tmpProject();
    write(root, "src/big.ts", `${"// padding\n".repeat(2500)}\nexport class BigApi {}\n`);

    const facts = scanProject(root);
    const big = facts.files.find((file) => file.rel === "src/big.ts")!;
    expect(big.symbols).toContain("BigApi");
  });

  it("barrel 头注释、PowerShell 块注释、再导出与已知配置文件名都有摘要", () => {
    const root = tmpProject();
    write(
      root,
      "src/barrel/index.ts",
      "/**\n * 汇总导出模块。\n *\n * 说明。\n */\nexport * from \"./x\";\n",
    );
    write(root, "src/barrel/x.ts", "export const x = 1;\n");
    write(
      root,
      "install.ps1",
      "<#\n    一键安装脚本说明\n\n    用法：...\n#>\nWrite-Host 'x'\n",
    );
    write(root, "src/reexport.ts", "export * from \"./a\";\nexport * from \"./b\";\n");
    write(root, "vitest.config.ts", "export default {};\n");
    write(root, "assets/pkg/__init__.py", "");
    write(
      root,
      "skills/aws/SKILL.md",
      "---\nname: aws\ndescription: Manage AWS resources via the aws CLI.\n---\n\n# AWS CLI\n\nUse `aws`.\n",
    );

    const facts = scanProject(root);
    const skill = facts.files.find((file) => file.rel === "skills/aws/SKILL.md")!;
    expect(skill.summary).toBe("Manage AWS resources via the aws CLI.");
    const barrel = facts.files.find((file) => file.rel === "src/barrel/index.ts")!;
    expect(barrel.summary).toBe("汇总导出模块。");
    const ps = facts.files.find((file) => file.rel === "install.ps1")!;
    expect(ps.summary).toBe("一键安装脚本说明");
    const reexport = facts.files.find((file) => file.rel === "src/reexport.ts")!;
    expect(reexport.summary).toContain("聚合导出");
    expect(reexport.summary).toContain("a");
    const vitestConfig = facts.files.find((file) => file.rel === "vitest.config.ts")!;
    expect(vitestConfig.summary).toContain("vitest 测试配置");
    const initPy = facts.files.find((file) => file.rel === "assets/pkg/__init__.py")!;
    expect(initPy.summary).toBe("Python 包初始化文件");
  });

  it("首段以冒号结尾的头注释并入下一段正文", () => {
    const root = tmpProject();
    write(
      root,
      "src/colons.ts",
      "/**\n * 指标说明：\n *\n * 只看动量改善，不等金叉。\n */\n\nexport const x = 1;\n",
    );
    const facts = scanProject(root);
    const file = facts.files.find((item) => item.rel === "src/colons.ts")!;
    expect(file.summary).toContain("指标说明：");
    expect(file.summary).toContain("只看动量改善");
  });

  it("测试文件职责取第一个 describe；按 import 反查相关测试", () => {
    const root = tmpProject();
    write(root, "src/util.ts", "export function helper(): number { return 1; }\n");
    write(
      root,
      "test/feature.test.ts",
      'import { helper } from "../src/util";\n' +
        'describe("工具函数的行为", () => {\n  it("x", () => { helper(); });\n});\n',
    );

    const facts = scanProject(root);
    const testFile = facts.files.find((file) => file.rel === "test/feature.test.ts")!;
    expect(testFile.summary).toBe("工具函数的行为");
    const util = facts.files.find((file) => file.rel === "src/util.ts")!;
    expect(util.tests).toContain("test/feature.test.ts");

    const testDoc = planInit(root).files.find((file) => file.relPath === "docs/test/feature.test.ts.md")!;
    expect(testDoc.content).toContain("（测试文件，无导出符号）");
  });

  it("无 AI 时目录职责也由全目录文件摘要自动汇总（AGENTS 与 INDEX 都有职责）", () => {
    const root = tmpProject();
    makeNodeProject(root);
    const plan = planInit(root);

    const srcIndex = plan.files.find((file) => file.relPath === "docs/src/INDEX.md")!;
    expect(srcIndex.content).toContain("> **目录职责**：共 3 个文件：");
    expect(srcIndex.content).toContain("程序入口：拼装并启动应用。");
    const agents = plan.files.find((file) => file.relPath === "AGENTS.md")!;
    expect(agents.content).toContain("| 目录 | 文件数 | 职责 | 明细 |");
    expect(agents.content).toMatch(/\| `src\/` \| 3 \| 共 3 个文件：/);
    expect(agents.content).not.toContain("| `src/` | 3 | — |");
  });

  it("虚拟环境 / 依赖目录只在目录级说明中出现，不逐文件镜像", () => {
    const root = tmpProject();
    makeNodeProject(root);
    write(root, "venv/pyvenv.cfg", "home = /usr/bin\n");
    write(root, "venv/lib/site-packages/pkg/mod.py", "def f():\n    pass\n");
    write(root, "server/.venv/pyvenv.cfg", "home = x\n");
    write(root, "server/app.py", "\"\"\"服务。\"\"\"\n");
    write(root, "custom-env/pyvenv.cfg", "home = /usr/bin\n");
    write(root, "custom-env/lib/mod.py", "x\n");

    const facts = scanProject(root);
    const rels = facts.files.map((file) => file.rel);
    expect(
      rels.some(
        (rel) =>
          rel.startsWith("venv/") ||
          rel.startsWith("node_modules/") ||
          rel.startsWith("dist/") ||
          rel.startsWith("custom-env/") ||
          rel.includes(".venv"),
      ),
    ).toBe(false);
    expect(facts.dirs).not.toContain("venv");
    expect(facts.dirs).not.toContain("custom-env");

    const ignored = Object.fromEntries(facts.ignoredDirs.map((item) => [item.rel, item]));
    expect(ignored["node_modules"]?.kind).toBe("node-modules");
    expect(ignored["dist"]?.kind).toBe("build-cache");
    expect(ignored["venv"]?.kind).toBe("python-venv");
    expect(ignored["server/.venv"]?.kind).toBe("python-venv");
    expect(ignored["custom-env"]?.kind).toBe("python-venv");

    const plan = planInit(root);
    // 不生成虚拟环境的逐文件页 / 子目录页
    expect(plan.files.some((file) => file.relPath.startsWith("docs/venv/"))).toBe(false);
    expect(plan.files.some((file) => file.relPath.startsWith("docs/node_modules/"))).toBe(false);
    const rootIndex = plan.files.find((file) => file.relPath === "docs/INDEX.md")!;
    expect(rootIndex.content).toContain("## 虚拟环境 / 依赖目录（不逐文件镜像）");
    expect(rootIndex.content).toContain("`venv/`");
    expect(rootIndex.content).toContain("`node_modules/`");
    expect(rootIndex.content).toContain("Python 虚拟环境");
    const serverIndex = plan.files.find((file) => file.relPath === "docs/server/INDEX.md")!;
    expect(serverIndex.content).toContain("`.venv/`");
    const agents = plan.files.find((file) => file.relPath === "AGENTS.md")!;
    expect(agents.content).toContain("虚拟环境 / 依赖目录（仅目录级说明");
    expect(agents.content).toContain("`venv/`");
  });

  it("超过旧 3000 上限的仓库也完整扫描（不再截断）", () => {
    const root = tmpProject();
    const total = 3005;
    for (let i = 0; i < total; i += 1) {
      write(root, `src/gen/f${String(i).padStart(4, "0")}.txt`, "x\n");
    }
    const facts = scanProject(root);
    expect(facts.files).toHaveLength(total);
    expect(facts.files.some((file) => file.rel.endsWith("f3004.txt"))).toBe(true);
  });
});

describe("计划与写入", () => {
  it("空项目：生成 AGENTS.md 与逐文件镜像，但计划阶段不写盘", () => {
    const root = tmpProject();
    makeNodeProject(root);

    const plan = planInit(root);
    const rels = plan.files.map((file) => file.relPath);

    expect(plan.mode).toBe("fresh");
    expect(rels).toContain("AGENTS.md");
    expect(rels).toContain("docs/INDEX.md");
    expect(rels).toContain("docs/src/INDEX.md");
    expect(rels).toContain("docs/src/index.ts.md");
    expect(rels).toContain("docs/package.json.md");
    expect(rels).toContain("docs/README.md.md");
    // 不镜像 docs 自身与 AGENTS.md
    expect(rels).not.toContain("docs/docs/INDEX.md");
    expect(rels).not.toContain("docs/AGENTS.md.md");

    expect(fs.existsSync(path.join(root, "AGENTS.md"))).toBe(false);

    const agents = plan.files.find((file) => file.relPath === "AGENTS.md")!;
    expect(agents.action).toBe("create");
    expect(
      agents.content.startsWith(
        "（必须执行）本文档只设计与记录重要说明、详细设计文档位置的映射、总体框架等\n" +
          "（必须执行）改动代码时同步更新此设计文档与文档中对应的docs下的明细设计文档；\n",
      ),
    ).toBe(true);
    // 第三条硬规则：改文件必须回来更新镜像骨架
    expect(agents.content).toContain("必须同步更新 `docs/` 下与它一一对应的骨架页");
    expect(agents.content).toContain("# demo-app 开发规范");
    expect(agents.content).toContain("## 整体架构");
    expect(agents.content).toContain("## 文档地图");
    expect(agents.content).toContain("`docs/src/INDEX.md`");
    expect(agents.content).toContain("`npm run test`");
    // AGENTS 不放文件页的「关键符号」清单；目录职责只放全目录摘要汇总
    expect(agents.content).not.toContain("## 关键符号");
    expect(agents.content).not.toContain("| 用途 | 命令 | 来源 |");
  });

  it("AGENTS.md 不重复表达：强制头里的文档同步规则不再另起小节复述", () => {
    const root = tmpProject();
    makeNodeProject(root);
    const agents = planInit(root).files.find((file) => file.relPath === "AGENTS.md")!;
    // 顶部「必须执行」头已经写了同步规则，不再出现重复的「文档同步」小节与第二遍表述
    expect(agents.content).not.toContain("## 文档同步");
    expect(agents.content).not.toContain("改代码必须同步改文档");
    expect(agents.content).not.toContain("目录树与项目一一对应（每个文件一页、每个目录一份索引）");
    // 仍然保留独特的约定：重建入口与最终回复告知
    expect(agents.content).toContain("重跑 `xzh init` / `/init` 重建");
    expect(agents.content).toContain("额外告知用户");
    // 结构说明只出现一次（文档地图）
    expect(agents.content.match(/总索引 `docs\/INDEX\.md`/g)).toHaveLength(1);
    expect(agents.content).not.toContain("本文件由 `xzh init` 扫描生成");
    // 示例优先取 src（没有 src 时退回首个顶层目录）
    expect(agents.content).toContain("`docs/src/INDEX.md`");
  });

  it("镜像页：职责 / 关键符号 / 相关测试，目录页逐条列出文件", () => {
    const root = tmpProject();
    makeNodeProject(root);
    const plan = planInit(root);

    const fileDoc = plan.files.find((file) => file.relPath === "docs/src/index.ts.md")!;
    expect(fileDoc.content).toContain("# `src/index.ts`");
    // 不在每个文件里重复「本文件由 xzh init 扫描生成」之类套话
    expect(fileDoc.content).not.toContain("本文件由 `xzh init` 扫描生成");
    expect(fileDoc.content).toContain("程序入口：拼装并启动应用。");
    expect(fileDoc.content).toContain("`main`");
    expect(fileDoc.content).toContain("test/index.test.ts");
    expect(fileDoc.content).toContain("## 修改时注意");

    const dirDoc = plan.files.find((file) => file.relPath === "docs/src/INDEX.md")!;
    expect(dirDoc.content).toContain("`index.ts`");
    expect(dirDoc.content).toContain("./index.ts.md");
    expect(dirDoc.content).toContain("`util.ts`");

    const rootDoc = plan.files.find((file) => file.relPath === "docs/INDEX.md")!;
    expect(rootDoc.content).toContain("## 项目概览");
    expect(rootDoc.content).toContain("## 子目录");
    expect(rootDoc.content).toContain("`src/`");
    expect(rootDoc.content).toContain("`package.json`");
  });

  it("写入后再次计划：全部无变化（不写盘、不产生备份）", () => {
    const root = tmpProject();
    makeNodeProject(root);

    applyInit(planInit(root));
    expect(fs.existsSync(path.join(root, "AGENTS.md"))).toBe(true);
    expect(fs.existsSync(path.join(root, "docs/src/index.ts.md"))).toBe(true);

    const second = planInit(root);
    expect(second.mode).toBe("replace");
    expect(second.files.every((file) => file.action === "skip")).toBe(true);
    expect(planHasChanges(second)).toBe(false);

    const result = applyInit(second);
    expect(result.written).toEqual([]);
    expect(result.backups).toEqual([]);
  });

  it("已有 AGENTS.md / docs：确认后整体替换，旧内容进备份", () => {
    const root = tmpProject();
    makeNodeProject(root);
    write(root, "AGENTS.md", "# 旧规范\n\n手写内容\n");
    write(root, "docs/old.md", "# 旧文档\n");

    const plan = planInit(root);
    expect(plan.mode).toBe("replace");
    expect(plan.files.find((file) => file.relPath === "AGENTS.md")!.action).toBe("replace");
    expect(plan.stale).toContain("docs/old.md");

    const result = applyInit(plan);
    expect(result.removed).toBe(1);
    expect(fs.existsSync(path.join(root, "docs/old.md"))).toBe(false);

    const docsBackup = result.backups.find((item) => item.includes("docs.bak-"));
    expect(docsBackup).toBeTruthy();
    expect(fs.readFileSync(path.join(docsBackup!, "old.md"), "utf8")).toContain("旧文档");

    const agentsBackup = result.backups.find((item) => item.includes("AGENTS.md.bak-"));
    expect(agentsBackup).toBeTruthy();
    expect(fs.readFileSync(agentsBackup!, "utf8")).toContain("旧规范");

    const after = fs.readFileSync(path.join(root, "AGENTS.md"), "utf8");
    expect(after).toContain("# demo-app 开发规范");
    expect(after).not.toContain("旧规范");

    // 备份目录不会被下一次扫描当成项目内容
    const next = planInit(root);
    expect(next.files.map((file) => file.relPath).some((rel) => rel.includes("docs.bak-"))).toBe(
      false,
    );
    expect(next.facts.dirs.some((dir) => dir.startsWith("docs.bak-"))).toBe(false);
  });

  it("人工补充区块跨重建保留（手写内容不被整体替换吞掉）", () => {
    const root = tmpProject();
    makeNodeProject(root);
    applyInit(planInit(root));

    const docPath = path.join(root, "docs/src/index.ts.md");
    const original = fs.readFileSync(docPath, "utf8");
    expect(original).toContain("<!-- xzh:manual:start -->");
    expect(original).toContain("<!-- xzh:manual:end -->");
    const edited = original.replace(
      "<!-- xzh:manual:start -->",
      "<!-- xzh:manual:start -->\n手写：这条不变量必须保留。",
    );
    fs.writeFileSync(docPath, edited, "utf8");

    // 新增文件触发重建（镜像页重新生成）
    write(root, "src/extra.ts", "export const extra = 1;\n");
    const plan = planInit(root);
    const doc = plan.files.find((file) => file.relPath === "docs/src/index.ts.md")!;
    expect(doc.content).toContain("手写：这条不变量必须保留。");
    expect(doc.action).toBe("skip");
    applyInit(plan);
    expect(fs.readFileSync(docPath, "utf8")).toContain("手写：这条不变量必须保留。");

    // AGENTS.md 的人工补充同样保留
    const agentsPath = path.join(root, "AGENTS.md");
    fs.writeFileSync(
      agentsPath,
      fs
        .readFileSync(agentsPath, "utf8")
        .replace("<!-- xzh:manual:start -->", "<!-- xzh:manual:start -->\n规则：新约定"),
      "utf8",
    );
    const plan2 = planInit(root);
    expect(plan2.files.find((file) => file.relPath === "AGENTS.md")!.content).toContain(
      "规则：新约定",
    );

    // 手写正文里提到标记本身时也不能截断（结束标记取最后一个）
    const withMarker = fs
      .readFileSync(docPath, "utf8")
      .replace(
        "手写：这条不变量必须保留。",
        "手写：这条不变量必须保留。文中提到 <!-- xzh:manual:end --> 也不能截断",
      );
    fs.writeFileSync(docPath, withMarker, "utf8");
    const plan3 = planInit(root);
    expect(plan3.files.find((file) => file.relPath === "docs/src/index.ts.md")!.content).toContain(
      "文中提到 <!-- xzh:manual:end --> 也不能截断",
    );
  });

  it("Python 项目：识别 pytest / pip 命令", () => {
    const root = tmpProject();
    write(root, "pyproject.toml", "[project]\nname = \"demo\"\n");
    write(root, "requirements.txt", "pytest\n");
    write(root, "tests/test_app.py", "def test_x(): pass\n");

    const facts = scanProject(root);
    expect(facts.commands.map((command) => command.command)).toContain("pytest");
    expect(facts.commands.map((command) => command.command)).toContain(
      "pip install -r requirements.txt",
    );

    const plan = planInit(root);
    const agents = plan.files.find((file) => file.relPath === "AGENTS.md")!;
    expect(agents.content).toContain("`pytest`");
    expect(agents.content).toContain("`pip install -r requirements.txt`");
    expect(plan.files.map((file) => file.relPath)).toContain("docs/tests/test_app.py.md");
  });
});
