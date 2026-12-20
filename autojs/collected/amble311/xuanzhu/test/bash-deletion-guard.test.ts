import { describe, expect, it } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { bashTool, dangerousDeletion } from "../src/tools/bash";
import type { ToolContext } from "../src/tools/types";

/**
 * 危险删除守卫（2026-12-15 strata 事故）：模型重新克隆仓库时直接
 * `rm -rf <cwd>/.xuanzhu`——删掉了玄猪自己的项目记忆目录。
 * `.xuanzhu` 与会话工作目录本身一律拒绝执行；普通 rm 不受影响。
 */

const project = (): { cwd: string; cleanup: () => void } => {
  const cwd = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-rm-guard-"));
  fs.mkdirSync(path.join(cwd, ".xuanzhu"), { recursive: true });
  return { cwd, cleanup: () => fs.rmSync(cwd, { recursive: true, force: true }) };
};
const ctx = (cwd: string): ToolContext => ({ cwd, autoApprove: true });

describe("危险删除守卫", () => {
  it("rm -rf <cwd>/.xuanzhu 被拒绝（strata 事故原命令形态）", () => {
    const { cwd, cleanup } = project();
    try {
      const block = dangerousDeletion(
        "rm -rf /media/sdb1/ai-models/strata/.xuanzhu && cd /tmp && rm -rf strata",
        cwd,
      );
      expect(block).toContain("项目记忆目录");
      expect(block).toContain("git clone");
    } finally {
      cleanup();
    }
  });

  it("删除会话工作目录本身 / 会连带删除它的父目录也被拒绝", () => {
    const { cwd, cleanup } = project();
    try {
      expect(dangerousDeletion("rm -rf .", cwd)).toContain("工作目录");
      expect(dangerousDeletion(`rm -rf ${cwd}`, cwd)).toContain("工作目录");
      expect(dangerousDeletion("rm -fr ..", cwd)).toContain("工作目录");
    } finally {
      cleanup();
    }
  });

  it("相对路径与引号 / 变量形态同样命中", () => {
    const { cwd, cleanup } = project();
    try {
      expect(dangerousDeletion('rm -rf ".xuanzhu"', cwd)).toContain("项目记忆");
      expect(dangerousDeletion("rm -r -f .xuanzhu", cwd)).toContain("项目记忆");
    } finally {
      cleanup();
    }
  });

  it("普通删除不受影响：非递归、外部目录、不含 .xuanzhu 都放行", async () => {
    const { cwd, cleanup } = project();
    try {
      expect(dangerousDeletion("rm file.txt", cwd)).toBeNull();
      expect(dangerousDeletion("rm -rf /tmp/xzh-guard-external", cwd)).toBeNull();
      // 真实执行一条放行的命令，确认守卫没有误伤
      const result = await bashTool.execute(
        { command: "rm -rf /tmp/xzh-guard-external && echo done", timeout: 10_000 },
        ctx(cwd),
      );
      expect(result.ok).toBe(true);
      expect(result.content).toContain("done");
    } finally {
      cleanup();
    }
  });

  it("工具层：拦截时命令不执行", async () => {
    const { cwd, cleanup } = project();
    try {
      const result = await bashTool.execute(
        { command: `rm -rf ${path.join(cwd, ".xuanzhu")}`, timeout: 10_000 },
        ctx(cwd),
      );
      expect(result.ok).toBe(false);
      expect(result.content).toContain("项目记忆目录");
      // 目录仍在
      expect(fs.existsSync(path.join(cwd, ".xuanzhu"))).toBe(true);
    } finally {
      cleanup();
    }
  });
});
