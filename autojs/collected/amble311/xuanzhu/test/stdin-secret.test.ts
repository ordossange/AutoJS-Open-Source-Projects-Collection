import { describe, expect, it } from "vitest";
import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { bashTool } from "../src/tools/bash";
import { findSecretByValue, storeSecret } from "../src/secrets/vault";
import type { ToolContext } from "../src/tools/types";

/**
 * `stdin_secret` 解析失败的指引（2026-12-15 strata 项目事故）：
 * 模型把**密码本身**填进 stdin_secret（`stdin_secret: "ame212"`），
 * 收到一句模糊报错后反复重试、乱存记忆，形成死循环。
 * 现在报错要一次说清：像不像密码、有哪些凭据、label 是否重名、值是否已存过。
 */

const tmpHome = (): string => fs.mkdtempSync(path.join(os.tmpdir(), "xzh-stdin-secret-"));
const ctx = (cwd: string): ToolContext => ({ cwd, autoApprove: true });

describe("stdin_secret 解析失败指引", () => {
  it("密码本身被填进 stdin_secret：按值反查并给出正确 id", async () => {
    const home = tmpHome();
    process.env.XZH_HOME = home;
    try {
      const id = storeSecret("ame212", "sudo密码");
      const result = await bashTool.execute(
        { command: "cat", stdin_secret: "ame212" },
        ctx(home),
      );
      expect(result.ok).toBe(false);
      expect(result.content).toContain("密码本身");
      expect(result.content).toContain(id);
      expect(result.content).toContain(`stdin_secret: "${id}"`);
      // 不把值再复述一遍之外的其它凭据值泄露出来（这里本来也只有 id / label）
      expect(findSecretByValue("ame212")?.id).toBe(id);
      expect(findSecretByValue("不是这个密码")).toBeNull();
    } finally {
      delete process.env.XZH_HOME;
      fs.rmSync(home, { recursive: true, force: true });
    }
  });

  it("label 重名时明确要求改用 id，不再含糊", async () => {
    const home = tmpHome();
    process.env.XZH_HOME = home;
    try {
      storeSecret("first-pw", "密码");
      storeSecret("second-pw", "密码");
      const result = await bashTool.execute(
        { command: "cat", stdin_secret: "密码" },
        ctx(home),
      );
      expect(result.ok).toBe(false);
      expect(result.content).toContain("2 条同名凭据");
      expect(result.content).toContain("必须用完整 id");
    } finally {
      delete process.env.XZH_HOME;
      fs.rmSync(home, { recursive: true, force: true });
    }
  });

  it("凭据库为空时给出创建路径，并列出已有凭据", async () => {
    const home = tmpHome();
    process.env.XZH_HOME = home;
    try {
      const empty = await bashTool.execute(
        { command: "cat", stdin_secret: "sec_nope" },
        ctx(home),
      );
      expect(empty.content).toContain("加密凭据库目前是空的");

      storeSecret("token-1", "API Token");
      const listed = await bashTool.execute(
        { command: "cat", stdin_secret: "sec_nope" },
        ctx(home),
      );
      expect(listed.content).toContain("API Token");
      expect(listed.content).toContain("sec_");
    } finally {
      delete process.env.XZH_HOME;
      fs.rmSync(home, { recursive: true, force: true });
    }
  });
});
