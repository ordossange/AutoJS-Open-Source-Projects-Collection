import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  activeModelEntry,
  loadConfig,
  rememberActiveModel,
  updateConfig,
  upsertModel,
} from "../src/config/store";

/**
 * 配置「读-改-写」防覆盖（2026-12-16 用户反馈）：
 * `xzh model add` 提示成功，但进入 xzh 还是旧模型。
 * 根因：长时间运行的进程（gateway 回退切模型、TUI 的 /intent /mouse /prompt /model）
 * 保存的是启动时读到的**整份旧配置副本**，把 CLI 新加的模型覆盖回去。
 * 修复：所有写入方改为 `updateConfig`（文件锁 + 重读 + 只改自己的字段）/ `rememberActiveModel`。
 */

describe("updateConfig 防覆盖", () => {
  let home: string;
  const origin = process.env.XZH_HOME;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-config-update-"));
    process.env.XZH_HOME = home;
  });

  afterEach(() => {
    if (origin === undefined) delete process.env.XZH_HOME;
    else process.env.XZH_HOME = origin;
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("CLI 新增模型后，旧进程「记住当前模型」不会把新模型覆盖掉", () => {
    // 初始：只有 model-a
    updateConfig((config) => {
      upsertModel(config, { provider: "custom", model: "model-a", baseUrl: "http://127.0.0.1:1/v1" });
      config.provider = "custom";
      config.model = "model-a";
    });
    // 模拟长驻进程启动时读到的旧配置副本（此时还没有 model-b）
    const stale = loadConfig();
    const staleActive = activeModelEntry(stale)!;
    expect(stale.models.map((m) => m.id)).toEqual(["custom/model-a"]);

    // 另一个终端：xzh model add custom model-b
    updateConfig((config) => {
      upsertModel(config, { provider: "custom", model: "model-b", baseUrl: "http://127.0.0.1:2/v1" });
      config.provider = "custom";
      config.model = "model-b";
    });

    // 旧进程随后因回退/切换调用 rememberActiveModel（修复前是 saveConfig(stale) → 覆盖成只剩 model-a）
    rememberActiveModel(staleActive);

    const saved = loadConfig();
    expect(saved.models.map((m) => m.id)).toEqual(["custom/model-a", "custom/model-b"]);
    // 当前模型仍按「最近一次切换」记录为 model-a（只改指针，不动列表）
    expect(saved.provider).toBe("custom");
    expect(saved.model).toBe("model-a");
  });

  it("updateConfig 只应用本次修改的字段，不丢其它进程的改动", () => {
    updateConfig((config) => {
      config.autoApprove = true;
    });
    // 另一进程新增模型
    updateConfig((config) => {
      upsertModel(config, { provider: "custom", model: "model-c", baseUrl: "http://127.0.0.1:3/v1" });
    });
    // 再开/关自动批准：不能把 model-c 抹掉
    updateConfig((config) => {
      config.autoApprove = false;
    });
    const saved = loadConfig();
    expect(saved.autoApprove).toBe(false);
    expect(saved.models.some((m) => m.id === "custom/model-c")).toBe(true);
  });

  it("写完后锁文件被清理；崩溃残留的旧锁（>10s）会被自动接管", () => {
    const configDir = path.join(home, "config");
    fs.mkdirSync(configDir, { recursive: true });
    const lock = path.join(configDir, "config.json.lock");
    // 模拟崩溃残留：10 秒前的锁文件
    fs.writeFileSync(lock, "99999 0");
    const old = new Date(Date.now() - 60_000);
    fs.utimesSync(lock, old, old);

    updateConfig((config) => {
      config.temperature = 0.33;
    });

    expect(loadConfig().temperature).toBeCloseTo(0.33, 5);
    expect(fs.existsSync(lock)).toBe(false);
  });
});
