import { describe, expect, it, beforeEach } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import {
  buildAnchor,
  clearSemanticCache,
  describeSemanticAvailability,
  getSemanticIndex,
  loadTypeScript,
  semanticCalls,
  semanticDefinition,
  semanticReferences,
  semanticType,
} from "../src/tools/semantic";
import { buildRepoIndex, clearRepoIndexCache, codeNavTool } from "../src/tools/repo-map";
import type { ToolContext } from "../src/tools/types";

/**
 * code_nav 语义导航（TypeScript LanguageService）：查引用 / 调用层级 / 类型解析。
 * 同时验证「项目没有 TS 时自动降级」的行为。
 */

const tmpCwd = (): string => fs.mkdtempSync(path.join(os.tmpdir(), "xzh-semantic-"));

const ctxOf = (cwd: string): ToolContext => ({ cwd, autoApprove: true });

/** 一个最小 TS 项目：helper 被 compute 调用，compute/helper 又被 main 调用 */
function seedTsProject(): string {
  const cwd = tmpCwd();
  fs.mkdirSync(path.join(cwd, "src"), { recursive: true });
  fs.writeFileSync(
    path.join(cwd, "src", "util.ts"),
    [
      "export function helper(x: number): number {",
      "  return x * 2;",
      "}",
      "",
      "export function compute(a: number): number {",
      "  const doubled = helper(a);",
      "  return doubled + 1;",
      "}",
      "",
    ].join("\n"),
    "utf8",
  );
  fs.writeFileSync(
    path.join(cwd, "src", "app.ts"),
    [
      'import { compute, helper } from "./util";',
      "",
      "export function main(): number {",
      "  return compute(helper(3)) + compute(2);",
      "}",
      "",
    ].join("\n"),
    "utf8",
  );
  return cwd;
}

/** 用正则索引取候选 + LanguageService 验证，解析出锚点（与 code_nav 内部一致） */
function anchorFor(cwd: string, name: string): { fileName: string; position: number } {
  const index = getSemanticIndex(cwd, true);
  if (!index) throw new Error("语义索引不可用");
  const repoIndex = buildRepoIndex(cwd, true);
  const candidates = repoIndex.symbols
    .filter((s) => s.name.toLowerCase() === name.toLowerCase())
    .map((s) => ({ file: s.file, line: s.line }));
  const anchor = buildAnchor(index, candidates, name);
  if (!anchor) throw new Error(`无法解析锚点：${name}`);
  return anchor;
}

beforeEach(() => {
  clearSemanticCache();
  clearRepoIndexCache();
});

describe("TypeScript 加载器", () => {
  it("在 xzh 自身环境里能加载到 typescript（开发/测试可用）", () => {
    const ts = loadTypeScript();
    expect(ts).toBeDefined();
    expect(typeof ts?.createLanguageService).toBe("function");
  });
});

describe("语义导航：查引用 / 调用层级 / 类型 / 定义", () => {
  it("语义索引能在 TS 项目上构建", () => {
    const cwd = seedTsProject();
    const index = getSemanticIndex(cwd, true);
    expect(index).toBeDefined();
    expect(index?.fileNames.length).toBeGreaterThanOrEqual(2);
  });

  it("helper 的引用覆盖定义文件与跨文件调用点", () => {
    const cwd = seedTsProject();
    const index = getSemanticIndex(cwd, true);
    expect(index).toBeDefined();
    const anchor = anchorFor(cwd, "helper");
    const refs = semanticReferences(index!, anchor);
    const files = new Set(refs.map((r) => r.file));
    // helper 在 util.ts 定义、被 compute 调用；又被 app.ts 的 main 调用
    expect(files.has("src/util.ts")).toBe(true);
    expect(files.has("src/app.ts")).toBe(true);
    // 至少有一处被标注为「调用」
    expect(refs.some((r) => r.note?.includes("调用"))).toBe(true);
  });

  it("compute 的调用者是 app.ts 的 main", () => {
    const cwd = seedTsProject();
    const index = getSemanticIndex(cwd, true);
    expect(index).toBeDefined();
    const anchor = anchorFor(cwd, "compute");
    const { callers } = semanticCalls(index!, anchor, "in");
    expect(callers.length).toBeGreaterThanOrEqual(1);
    expect(callers.some((c) => c.file === "src/app.ts" && c.note?.includes("main"))).toBe(true);
  });

  it("compute 的被调用者包含 helper", () => {
    const cwd = seedTsProject();
    const index = getSemanticIndex(cwd, true);
    expect(index).toBeDefined();
    const anchor = anchorFor(cwd, "compute");
    const { callees } = semanticCalls(index!, anchor, "out");
    const joined = callees.map((c) => `${c.note ?? ""}${c.snippet ?? ""}`).join("\n");
    expect(joined).toContain("helper");
  });

  it("helper 的类型解析出 number 签名", () => {
    const cwd = seedTsProject();
    const index = getSemanticIndex(cwd, true);
    expect(index).toBeDefined();
    const anchor = anchorFor(cwd, "helper");
    const info = semanticType(index!, anchor);
    expect(info).toBeDefined();
    expect(info?.display).toContain("number");
  });

  it("helper 的定义落在 src/util.ts", () => {
    const cwd = seedTsProject();
    const index = getSemanticIndex(cwd, true);
    expect(index).toBeDefined();
    const anchor = anchorFor(cwd, "helper");
    const defs = semanticDefinition(index!, anchor);
    expect(defs.length).toBeGreaterThanOrEqual(1);
    expect(defs.some((d) => d.file === "src/util.ts")).toBe(true);
  });
});

describe("code_nav 集成与降级", () => {
  it("code_nav action=refs 走语义并返回引用", async () => {
    const cwd = seedTsProject();
    const result = await codeNavTool.execute({ action: "refs", name: "helper" }, ctxOf(cwd));
    expect(result.ok).toBe(true);
    expect(result.content).toContain("src/app.ts");
    expect(result.summary).toContain("引用");
  });

  it("code_nav action=calls 返回调用层级", async () => {
    const cwd = seedTsProject();
    const result = await codeNavTool.execute({ action: "calls", name: "compute" }, ctxOf(cwd));
    expect(result.ok).toBe(true);
    expect(result.content).toContain("调用者");
  });

  it("code_nav action=type 返回类型签名", async () => {
    const cwd = seedTsProject();
    const result = await codeNavTool.execute({ action: "type", name: "helper" }, ctxOf(cwd));
    expect(result.ok).toBe(true);
    expect(result.content).toContain("number");
  });

  it("只有 Python 文件的项目里，refs 自动降级为文本匹配", async () => {
    const cwd = tmpCwd();
    fs.writeFileSync(path.join(cwd, "job.py"), "def run_task():\n    return 1\n\nrun_task()\n", "utf8");
    const availability = describeSemanticAvailability(cwd);
    expect(availability.available).toBe(false);
    const result = await codeNavTool.execute({ action: "refs", name: "run_task" }, ctxOf(cwd));
    expect(result.ok).toBe(true);
    expect(result.content).toContain("语义导航不可用");
    expect(result.content).toContain("job.py");
  });

  it("非 TS 项目里 calls/type 明确提示不可用", async () => {
    const cwd = tmpCwd();
    fs.writeFileSync(path.join(cwd, "job.py"), "def run_task():\n    return 1\n", "utf8");
    const refs = await codeNavTool.execute({ action: "calls", name: "run_task" }, ctxOf(cwd));
    expect(refs.ok).toBe(false);
    expect(refs.content).toContain("语义导航不可用");
  });
});