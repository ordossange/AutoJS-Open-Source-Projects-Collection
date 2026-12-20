import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { describe, expect, it } from "vitest";
import {
  buildAiBatches,
  enrichProjectWithModel,
  parseAiBatchResponse,
} from "../src/init/ai";
import { planInit } from "../src/init";
import { scanProject } from "../src/init/scan";
import type { ChatOptions, LLMProvider, StreamChunk } from "../src/llm/types";

/**
 * `/init` 的模型补全（2026-12-16）：
 * 纯扫描对半成品项目只能写「导出 xx 等」，职责 / 注意事项要靠模型读源码片段补全。
 * 测试覆盖：选文件与分批（目录轮询 / 排除非源码 / 上限）、JSON 容错解析、
 * fail-open（抛错 / 乱码不阻断）、以及补全内容真正写进镜像页 / 目录页 / AGENTS.md。
 */

const tmpProject = (): string => fs.mkdtempSync(path.join(os.tmpdir(), "xzh-init-ai-"));
const write = (root: string, rel: string, content: string): void => {
  const file = path.join(root, rel);
  fs.mkdirSync(path.dirname(file), { recursive: true });
  fs.writeFileSync(file, content);
};

const makeProject = (root: string): void => {
  write(
    root,
    "package.json",
    JSON.stringify({ name: "ai-demo", version: "0.1.0", scripts: { test: "vitest run" } }),
  );
  write(root, "src/a.ts", "/** 入口。 */\nexport function start(): void {}\n");
  write(root, "src/b.ts", "export const b = 1;\n");
  write(root, "src/c.ts", "export function c(): number { return 3; }\n");
  write(root, "src/types.d.ts", "export declare const d: number;\n");
  write(root, "lib/x.ts", "export function helper(): void {}\n");
  write(root, "lib/y.ts", "export class Box {}\n");
  write(root, "test/a.test.ts", "test('a', () => {});\n");
  write(root, "public/logo.png", "\u0089PNG binary");
};

/** 假模型：从用户提示里的「文件：xxx」取出路径，按批返回合法 JSON */
const jsonProvider = (
  summaryOf: (rel: string) => string,
  dirSummary = "这一批文件所在目录的模型职责",
): LLMProvider & { calls: number } => {
  const provider = {
    id: "fake",
    model: "fake",
    calls: 0,
    async *chat(options: ChatOptions): AsyncGenerator<StreamChunk> {
      provider.calls += 1;
      const user = options.messages.find((message) => message.role === "user")?.content ?? "";
      const paths = [...user.matchAll(/^--- 文件：(.+)$/gm)].map((match) => match[1].trim());
      const dirs = [...new Set([...user.matchAll(/^所在目录：(.+)$/gm)].map((match) => match[1].trim()))];
      const body = {
        files: paths.map((rel) => ({
          path: rel,
          summary: summaryOf(rel),
          notes: [`注意 ${rel} 的边界`, "", "  第二条 注意事项  "],
        })),
        dirSummaries: Object.fromEntries(dirs.map((dir) => [dir, dirSummary])),
      };
      yield { type: "text", text: JSON.stringify(body) };
      yield { type: "done", finishReason: "stop" };
    },
  };
  return provider;
};

describe("buildAiBatches", () => {
  it("只选可分析源码；目录间轮询并跨目录组批；测试排在源码后；跳过声明文件与二进制", () => {
    const root = tmpProject();
    makeProject(root);
    const facts = scanProject(root);

    const batches = buildAiBatches(facts, 5);
    const rels = batches.flatMap((batch) => batch.files.map((file) => file.rel));
    // 5 个名额：lib、src、test 轮流取，覆盖多个目录
    expect(rels).toHaveLength(5);
    expect(rels.filter((rel) => rel.startsWith("src/")).length).toBeGreaterThanOrEqual(2);
    expect(rels.filter((rel) => rel.startsWith("lib/")).length).toBeGreaterThanOrEqual(2);
    // 跨目录组批：同一批里就包含不同目录的文件（预算有限时不会让靠前的目录包圆）
    expect(batches[0].files.some((file) => file.rel.startsWith("src/"))).toBe(true);
    expect(batches[0].files.some((file) => file.rel.startsWith("lib/"))).toBe(true);
    expect(batches[0].dirs).toEqual(expect.arrayContaining(["lib", "src", "test"]));
    // 非源码 / 二进制 / 声明文件不送模型
    expect(rels).not.toContain("public/logo.png");
    expect(rels).not.toContain("src/types.d.ts");
    expect(rels).not.toContain("package.json");

    // 不设上限时：所有文件都被选上（包括测试文件），批次总容量受每批 8 文件限制
    const all = buildAiBatches(facts, 100);
    const allRels = all.flatMap((batch) => batch.files.map((file) => file.rel));
    expect(allRels).toContain("test/a.test.ts");
    expect(all.every((batch) => batch.files.length <= 8)).toBe(true);
    expect(all.flatMap((batch) => batch.dirs)).toContain("test");
  });
});

describe("parseAiBatchResponse", () => {
  it("容忍 ```json 围栏与前后废话，忽略不存在的路径，清洗并截断 notes", () => {
    const parsed = parseAiBatchResponse(
      '说明：\n```json\n' +
        JSON.stringify({
          files: [
            { path: "./src/a.ts", summary: "  - 程序入口：启动应用。 ", notes: ["一", "二", "三", "四"] },
            { path: "src/unknown.ts", summary: "不存在的路径" },
            { path: "src/b.ts", summary: "", notes: [] },
          ],
          dirSummary: "演示模块。",
        }) +
        "\n```\n完毕",
      ["src/a.ts", "src/b.ts"],
    );
    expect(parsed).not.toBeNull();
    expect(parsed?.files["src/a.ts"].summary).toBe("程序入口：启动应用。");
    expect(parsed?.files["src/a.ts"].notes).toHaveLength(3);
    expect(parsed?.files["src/unknown.ts"]).toBeUndefined();
    // 空 summary 且无 notes 的条目不写入
    expect(parsed?.files["src/b.ts"]).toBeUndefined();
    expect(parsed?.dirSummary).toBe("演示模块。");
  });

  it("解析 dirSummaries（多目录），并过滤把「片段已截断」当事实的注意事项", () => {
    const parsed = parseAiBatchResponse(
      JSON.stringify({
        files: [
          {
            path: "src/cli/a.ts",
            summary: "A 子命令",
            notes: [
              "片段被截断，实际子命令分派逻辑不可见，改动前先确认完整实现",
              "输出截断到 300 字符",
            ],
          },
        ],
        dirSummaries: { src: "cli 模块", ".": "项目根", lib: "" },
      }),
      ["src/cli/a.ts"],
    );
    expect(parsed).not.toBeNull();
    expect(parsed?.files["src/cli/a.ts"].notes).toEqual(["输出截断到 300 字符"]);
    expect(parsed?.dirSummaries?.["src"]).toBe("cli 模块");
    expect(parsed?.dirSummaries?.[""]).toBe("项目根");
  });

  it("不是 JSON 或没有有效内容时返回 null", () => {
    expect(parseAiBatchResponse("我想了想，这些文件都很棒。", ["src/a.ts"])).toBeNull();
    expect(parseAiBatchResponse("", ["src/a.ts"])).toBeNull();
    expect(parseAiBatchResponse('{"files":[{"path":"x.ts","summary":"x"}]}', ["src/a.ts"])).toBeNull();
    expect(parseAiBatchResponse("{oops", ["src/a.ts"])).toBeNull();
  });
});

describe("enrichProjectWithModel", () => {
  it("模型返回 JSON：补全文件说明与目录职责", async () => {
    const root = tmpProject();
    makeProject(root);
    const facts = scanProject(root);
    const provider = jsonProvider((rel) => `模型职责：${rel}`);

    const result = await enrichProjectWithModel(facts, { provider, modelLabel: "custom/test" });

    expect(result.used).toBe(true);
    expect(result.model).toBe("custom/test");
    expect(result.analyzed).toBeGreaterThan(0);
    expect(result.files["src/a.ts"]?.summary).toBe("模型职责：src/a.ts");
    expect(result.files["src/a.ts"]?.notes?.[0]).toContain("注意 src/a.ts 的边界");
    expect(result.dirs["src"]).toBe("这一批文件所在目录的模型职责");
    expect(result.analyzed).toBe(6);
    expect(result.totalAnalyzable).toBe(6);
    expect(result.uncoveredDirs).toEqual([]);
    expect(result.error).toBeUndefined();
  });

  it("模型抛错 / 返回乱码：fail-open 不抛异常，保留骨架提示", async () => {
    const root = tmpProject();
    makeProject(root);
    const facts = scanProject(root);

    const failing: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        throw new Error("连接被拒绝");
      },
    };
    const failed = await enrichProjectWithModel(facts, { provider: failing, maxRequests: 2 });
    expect(failed.used).toBe(false);
    expect(failed.error).toContain("连接被拒绝");

    const garbage: LLMProvider = {
      id: "fake",
      model: "fake",
      async *chat(): AsyncGenerator<StreamChunk> {
        yield { type: "text", text: "我觉得这些文件都还可以" };
        yield { type: "done", finishReason: "stop" };
      },
    };
    const bad = await enrichProjectWithModel(facts, { provider: garbage, maxRequests: 1 });
    expect(bad.used).toBe(false);
    expect(bad.error).toContain("无法解析");
  });

  it("遵守 maxRequests 上限（批次数不会无限增加）", async () => {
    const root = tmpProject();
    makeProject(root);
    const facts = scanProject(root);
    const provider = jsonProvider((rel) => `模型职责：${rel}`);

    const result = await enrichProjectWithModel(facts, { provider, maxRequests: 1 });
    expect(provider.calls).toBe(1);
    expect(result.used).toBe(true);
    // 只分析了第一批的文件
    expect(Object.keys(result.files).length).toBeLessThanOrEqual(8);
  });

  it("覆盖不足时报告覆盖率与未补全目录；跨目录批次不会让靠前的目录包圆", async () => {
    const root = tmpProject();
    makeProject(root);
    write(root, "pkg/a.ts", "export const p1 = 1;\n");
    write(root, "pkg/b.ts", "export const p2 = 1;\n");
    write(root, "web/a.ts", "export const w1 = 1;\n");
    write(root, "cli/a.ts", "export const c1 = 1;\n");
    const facts = scanProject(root);
    const provider = jsonProvider((rel) => `模型职责：${rel}`);

    const result = await enrichProjectWithModel(facts, { provider, maxFiles: 2, maxRequests: 1 });

    expect(result.used).toBe(true);
    expect(result.analyzed).toBe(2);
    expect(result.totalAnalyzable).toBe(10);
    // 第一批取的是两个不同目录（cli、lib），其余目录明确列为未补全
    expect(Object.keys(result.files!)).toEqual(
      expect.arrayContaining(["cli/a.ts", "lib/x.ts"]),
    );
    expect(result.uncoveredDirs).toEqual(expect.arrayContaining(["pkg", "src", "test", "web"]));
    expect(result.uncoveredDirs).toHaveLength(4);
  });

  it("补全缓存：相同内容第二次不再请求模型；文件改动后只重新补全该文件", async () => {
    const root = tmpProject();
    makeProject(root);
    const facts = scanProject(root);
    const cacheFile = path.join(tmpProject(), "init-ai-cache.json");
    const provider = jsonProvider((rel) => `模型职责：${rel}`);

    const first = await enrichProjectWithModel(facts, { provider, cacheFile });
    expect(first.used).toBe(true);
    expect(first.reused ?? 0).toBe(0);
    expect(first.analyzed).toBe(6);
    expect(provider.calls).toBe(1);

    const second = await enrichProjectWithModel(facts, { provider, cacheFile });
    expect(second.used).toBe(true);
    expect(second.reused).toBe(6);
    expect(second.analyzed).toBe(6);
    expect(second.files["src/a.ts"]?.summary).toBe("模型职责：src/a.ts");
    expect(provider.calls).toBe(1); // 全部命中缓存，不再请求

    // 修改一个文件 → 缓存失效，只重新送改动的文件
    write(root, "src/b.ts", "export const b = 42;\n");
    const facts2 = scanProject(root);
    const third = await enrichProjectWithModel(facts2, { provider, cacheFile });
    expect(third.reused).toBe(5);
    expect(third.analyzed).toBe(6);
    expect(provider.calls).toBe(2);
    expect(third.files["src/b.ts"]?.summary).toBe("模型职责：src/b.ts");
  });
});

describe("planInit 使用模型补全", () => {
  it("职责 / 修改时注意 / 目录职责写进镜像页与 AGENTS.md，符号与结构仍来自扫描", async () => {
    const root = tmpProject();
    makeProject(root);
    const facts = scanProject(root);
    const provider = jsonProvider(
      (rel) => `模型职责：${rel}`,
      "src / lib 的目录职责",
    );
    const ai = await enrichProjectWithModel(facts, { provider });
    expect(ai.used).toBe(true);

    const plan = planInit(root, { ai });
    const fileDoc = plan.files.find((file) => file.relPath === "docs/src/c.ts.md")!;
    expect(fileDoc.content).toContain("模型职责：src/c.ts");
    expect(fileDoc.content).not.toContain("（待补充：不变量"); // 有模型 notes
    expect(fileDoc.content).toContain("注意 src/c.ts 的边界");
    // 符号仍来自扫描提取
    expect(fileDoc.content).toContain("`c`");

    const dirDoc = plan.files.find((file) => file.relPath === "docs/src/INDEX.md")!;
    // 目录职责由全目录文件摘要自动汇总（不再只依赖某一批模型的 dirSummary）
    expect(dirDoc.content).toContain("**目录职责**：共 ");
    expect(dirDoc.content).toContain("模型职责：src/a.ts");
    // 目录页文件表也使用模型摘要
    expect(dirDoc.content).toContain("| [`a.ts`](./a.ts.md) | 模型职责：src/a.ts |");

    const agents = plan.files.find((file) => file.relPath === "AGENTS.md")!;
    expect(agents.content).toContain("| 目录 | 文件数 | 职责 | 明细 |");
    expect(agents.content).toContain("模型职责：src/a.ts");
  });

  it("不传 ai 时保持原有的扫描骨架（待补充占位仍在）", () => {
    const root = tmpProject();
    makeProject(root);
    const plan = planInit(root);
    const fileDoc = plan.files.find((file) => file.relPath === "docs/src/c.ts.md")!;
    expect(fileDoc.content).toContain("（待补充：不变量");
    expect(fileDoc.content).not.toContain("模型职责");
  });
});
