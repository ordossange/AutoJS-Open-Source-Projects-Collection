import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { describe, expect, it } from "vitest";
import {
  ensureProjectDir,
  loadAgentsFile,
  resolveAgentsFilePath,
  resolveProjectPaths,
  resolveProjectRoot,
} from "../src/workspace";

/**
 * 项目根解析（2026-12-19）。
 *
 * 旧约定「`.xuanzhu` 严格位于 cwd、不做向上查找」会把同一个项目的记忆分裂成多份：
 * 在仓库子目录里启动 xzh，就在子目录里新建一份 `.xuanzhu`，而项目根的那份读不到。
 * 新规则：就近复用已有 `.xuanzhu` → 最近的 git 仓库根 → cwd。
 * AGENTS.md 同样向上查找最近的规范文件。
 */

const tmpProject = (): string =>
  fs.mkdtempSync(path.join(os.tmpdir(), "xzh-project-root-"));

describe("项目根解析", () => {
  it("子目录就近复用已有 .xuanzhu 的祖先目录", () => {
    const root = tmpProject();
    fs.mkdirSync(path.join(root, ".xuanzhu", "memory"), { recursive: true });
    const sub = path.join(root, "src", "deep");
    fs.mkdirSync(sub, { recursive: true });

    expect(resolveProjectRoot(sub)).toBe(root);
    expect(resolveProjectPaths(sub).memoryDir).toBe(
      path.join(root, ".xuanzhu", "memory"),
    );
  });

  it("没有 .xuanzhu 时取最近的 git 仓库根", () => {
    const root = tmpProject();
    fs.mkdirSync(path.join(root, ".git"));
    const sub = path.join(root, "packages", "app");
    fs.mkdirSync(sub, { recursive: true });

    expect(resolveProjectRoot(sub)).toBe(root);
    expect(resolveProjectPaths(sub).dir).toBe(path.join(root, ".xuanzhu"));
  });

  it("cwd 自身有 .xuanzhu 时用自身，不跳到更远的 git 根", () => {
    const root = tmpProject();
    fs.mkdirSync(path.join(root, ".git"));
    fs.mkdirSync(path.join(root, ".xuanzhu", "memory"), { recursive: true });
    const sub = path.join(root, "sub");
    fs.mkdirSync(path.join(sub, ".xuanzhu", "memory"), { recursive: true });

    expect(resolveProjectRoot(sub)).toBe(sub);
  });

  it("非仓库目录回退 cwd（行为与旧版一致）", () => {
    const dir = tmpProject();
    expect(resolveProjectRoot(dir)).toBe(dir);
    expect(resolveProjectPaths(dir).dir).toBe(path.join(dir, ".xuanzhu"));
  });

  it("ensureProjectDir 在解析出的项目根创建 .xuanzhu", () => {
    const root = tmpProject();
    fs.mkdirSync(path.join(root, ".git"));
    const sub = path.join(root, "src");
    fs.mkdirSync(sub, { recursive: true });

    const { paths } = ensureProjectDir(sub);
    expect(paths.dir).toBe(path.join(root, ".xuanzhu"));
    expect(fs.existsSync(path.join(root, ".xuanzhu", "memory"))).toBe(true);
  });

  it("AGENTS.md 向上查找最近的一份；找不到时返回标准路径", () => {
    const root = tmpProject();
    fs.writeFileSync(path.join(root, "AGENTS.md"), "# 项目规范\n", "utf8");
    const sub = path.join(root, "src", "deep");
    fs.mkdirSync(sub, { recursive: true });

    expect(resolveAgentsFilePath(sub)).toBe(path.join(root, "AGENTS.md"));
    expect(loadAgentsFile(sub)).toContain("# 项目规范");

    const plain = tmpProject();
    expect(resolveAgentsFilePath(plain)).toBe(path.join(plain, "AGENTS.md"));
    expect(loadAgentsFile(plain)).toBeNull();
  });
});
