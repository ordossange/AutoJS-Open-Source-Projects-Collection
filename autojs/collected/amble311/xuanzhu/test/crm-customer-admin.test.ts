import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  findPendingBind,
  findCustomer,
  loadPendingBinds,
  savePendingBind,
  upsertCustomer,
  crmBindsFile,
} from "../src/crm/store";
import { loadUsers, removeUser, upsertUser } from "../src/gateway/weixin/permissions";
import { loadAccounts } from "../src/gateway/weixin/paths";
import {
  completeCustomerBind,
  deleteCustomer,
  parseNewCustomerArgs,
  startCustomerBind,
  waitForCustomerBind,
} from "../src/tools/crm";
import type { QrStatusResult } from "../src/gateway/weixin/client";

/**
 * crm 模式 `/new <a|btc> [备注名] [初始积分]`：
 * - 先创建待绑定客户并返回绑定二维码（默认初始积分 50），**不立即建客户**；
 * - 客户扫码确认（confirmed + ilink_user_id）后自动建档并同步微信权限表；
 * - 过期 / 超时 / 已在客户表 / 管理员账号等情况明确处理且不改动原数据。
 */
describe("crm 模式 /new 绑定新增客户", () => {
  let crmHome: string;
  let gatewayHome: string;
  const originCrm = process.env.XZH_CRM_HOME;
  const originGateway = process.env.XZH_GATEWAY_HOME;

  beforeEach(() => {
    crmHome = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-crm-new-"));
    gatewayHome = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-crm-new-gw-"));
    process.env.XZH_CRM_HOME = crmHome;
    process.env.XZH_GATEWAY_HOME = gatewayHome;
  });

  afterEach(() => {
    if (originCrm === undefined) delete process.env.XZH_CRM_HOME;
    else process.env.XZH_CRM_HOME = originCrm;
    if (originGateway === undefined) delete process.env.XZH_GATEWAY_HOME;
    else process.env.XZH_GATEWAY_HOME = originGateway;
    fs.rmSync(crmHome, { recursive: true, force: true });
    fs.rmSync(gatewayHome, { recursive: true, force: true });
  });

  const status = (partial: Partial<QrStatusResult>): QrStatusResult => ({
    status: "wait",
    ...partial,
  });

  const creds = (n: number) => ({
    accountId: `bot-${n}@im.bot`,
    token: `tok-${n}`,
    baseUrl: "https://ilinkai.weixin.qq.com",
  });

  it("解析参数：<a|btc> [备注名] [初始积分]，初始积分默认 50", () => {
    expect(parseNewCustomerArgs("a")).toEqual({
      ok: true,
      segment: "a",
      name: undefined,
      points: 50,
    });
    expect(parseNewCustomerArgs("BTC 李四")).toEqual({
      ok: true,
      segment: "btc",
      name: "李四",
      points: 50,
    });
    expect(parseNewCustomerArgs("a 张三 30")).toEqual({
      ok: true,
      segment: "a",
      name: "张三",
      points: 30,
    });
    expect(parseNewCustomerArgs("A股客户 the two 0")).toEqual({
      ok: true,
      segment: "a",
      name: "the two",
      points: 0,
    });
    expect(parseNewCustomerArgs("btc客户 赵六").ok).toBe(true);
  });

  it("缺少类型 / 类型非法 / 负积分都返回用法提示", () => {
    for (const arg of ["", "wxid_or_name", "xyz 张三", "a 张三 -5"]) {
      const parsed = parseNewCustomerArgs(arg);
      expect(parsed.ok).toBe(false);
      expect(parsed.message).toContain("用法：/new");
    }
  });

  it("startCustomerBind：生成待绑定记录与二维码说明，但不立即建客户", async () => {
    const started = await startCustomerBind("a 张三", {
      fetchQr: async () => ({ qrcode: "qr-1", url: "https://liteapp.weixin.qq.com/q/abc" }),
    });
    expect(started.ok).toBe(true);
    expect(started.qrcode).toBe("qr-1");
    expect(started.message).toContain("待绑定客户");
    expect(started.message).toContain("张三");
    expect(started.message).toContain("初始积分 50");
    expect(started.message).toContain("扫码");
    expect(started.message).toContain("https://liteapp.weixin.qq.com/q/abc");
    // 待绑定表已落盘（0600），客户表与权限表仍为空
    expect(findPendingBind("qr-1")).toMatchObject({
      qrcode: "qr-1",
      segment: "a",
      name: "张三",
      points: 50,
    });
    expect(fs.statSync(crmBindsFile()).mode & 0o777).toBe(0o600);
    expect(findCustomer("wxid_any")).toBeUndefined();
    expect(loadUsers()).toHaveLength(0);
  });

  it("startCustomerBind：二维码接口失败或参数非法时返回错误且不写待绑定表", async () => {
    const bad = await startCustomerBind("", {
      fetchQr: async () => ({ qrcode: "qr-bad", url: "" }),
    });
    expect(bad.ok).toBe(false);
    expect(bad.message).toContain("用法：/new");

    const failed = await startCustomerBind("a 张三", {
      fetchQr: async () => {
        throw new Error("iLink 挂了");
      },
    });
    expect(failed.ok).toBe(false);
    expect(failed.message).toContain("获取绑定二维码失败");
    expect(loadPendingBinds()).toHaveLength(0);
  });

  it("completeCustomerBind：扫码确认后保存 bot 账号 + 建档并同步权限表，默认积分 50", async () => {
    await startCustomerBind("btc 李四", {
      fetchQr: async () => ({ qrcode: "qr-2", url: "" }),
    });
    const result = completeCustomerBind("qr-2", "o9cqNEW@im.wechat", creds(2));
    expect(result.ok).toBe(true);
    expect(result.message).toContain("客户已绑定");
    expect(result.message).toContain("李四");
    expect(result.message).toContain("积分 50");
    expect(result.message).toContain("已保存微信账号：bot-2@im.bot");
    expect(findCustomer("o9cqNEW@im.wechat")).toMatchObject({
      wxid: "o9cqNEW@im.wechat",
      name: "李四",
      segment: "btc",
      points: 50,
      status: "active",
    });
    expect(loadUsers()).toHaveLength(1);
    expect(loadUsers()[0]).toMatchObject({
      wxid: "o9cqNEW@im.wechat",
      name: "李四",
      role: "btc",
    });
    // 关键：一个客户 = 一个 bot 账号（账号 userId 就是该微信号），本地账号数 +1
    expect(loadAccounts()).toHaveLength(1);
    expect(loadAccounts()[0]).toMatchObject({
      accountId: "bot-2@im.bot",
      token: "tok-2",
      baseUrl: "https://ilinkai.weixin.qq.com",
      userId: "o9cqNEW@im.wechat",
      label: "李四",
    });
    expect(findPendingBind("qr-2")).toBeUndefined();
  });

  it("completeCustomerBind：缺少 bot 凭据时失败且不建客户", async () => {
    await startCustomerBind("a 无凭据", {
      fetchQr: async () => ({ qrcode: "qr-nocred", url: "" }),
    });
    const outcome = completeCustomerBind("qr-nocred", "wxid_nocred");
    expect(outcome.ok).toBe(false);
    expect(outcome.message).toContain("bot 账号凭据");
    expect(findCustomer("wxid_nocred")).toBeUndefined();
    expect(loadUsers()).toHaveLength(0);
    expect(loadAccounts()).toHaveLength(0);
    expect(findPendingBind("qr-nocred")).toBeUndefined();
  });

  it("completeCustomerBind：待绑定失效 / 已是客户 / 管理员账号都拒绝且不改原数据", async () => {
    expect(completeCustomerBind("missing", "wxid_x", creds(0)).ok).toBe(false);

    await startCustomerBind("a 新客户", {
      fetchQr: async () => ({ qrcode: "qr-3", url: "" }),
    });
    expect(completeCustomerBind("qr-3", "wxid_dup", creds(3)).ok).toBe(true);
    const before = findCustomer("wxid_dup");
    expect(before?.points).toBe(50);
    expect(loadAccounts().map((a) => a.accountId)).toEqual(["bot-3@im.bot"]);

    // 再建一个待绑定，扫码人已是客户 → 拒绝、原客户数据/权限/账号不变
    await startCustomerBind("btc 重复绑定 99", {
      fetchQr: async () => ({ qrcode: "qr-4", url: "" }),
    });
    const dup = completeCustomerBind("qr-4", "wxid_dup", creds(4));
    expect(dup.ok).toBe(false);
    expect(dup.message).toContain("该微信已是客户");
    expect(findCustomer("wxid_dup")).toMatchObject({ name: "新客户", segment: "a", points: 50 });
    expect(loadUsers().find((user) => user.wxid === "wxid_dup")?.role).toBe("a");
    expect(loadAccounts().map((a) => a.accountId)).toEqual(["bot-3@im.bot"]);
    expect(findPendingBind("qr-4")).toBeUndefined();

    // 管理员账号扫码不能被测成客户
    upsertUser({ wxid: "wxid_admin", role: "admin", name: "老板" });
    await startCustomerBind("a 误绑管理员", {
      fetchQr: async () => ({ qrcode: "qr-5", url: "" }),
    });
    const admin = completeCustomerBind("qr-5", "wxid_admin", creds(5));
    expect(admin.ok).toBe(false);
    expect(admin.message).toContain("管理员");
    expect(findCustomer("wxid_admin")).toBeUndefined();
    expect(loadUsers().find((user) => user.wxid === "wxid_admin")?.role).toBe("admin");
    expect(loadAccounts().map((a) => a.accountId)).toEqual(["bot-3@im.bot"]);
  });

  it("权限表已删但客户表残留孤立记录时，重新绑定会重建档案并替换旧 bot 账号", async () => {
    await startCustomerBind("a 旧客户 80", {
      fetchQr: async () => ({ qrcode: "qr-orphan-1", url: "" }),
    });
    expect(completeCustomerBind("qr-orphan-1", "wxid_orphan", creds(10)).ok).toBe(true);
    expect(loadAccounts().map((a) => a.accountId)).toEqual(["bot-10@im.bot"]);
    // 模拟旧版 xzh wechat 删除：只移除了权限表条目，客户表仍残留
    removeUser("wxid_orphan", undefined);
    expect(findCustomer("wxid_orphan")?.points).toBe(80);
    expect(loadUsers()).toHaveLength(0);

    await startCustomerBind("btc 新名字 70", {
      fetchQr: async () => ({ qrcode: "qr-orphan-2", url: "" }),
    });
    const outcome = completeCustomerBind("qr-orphan-2", "wxid_orphan", creds(11));
    expect(outcome.ok).toBe(true);
    expect(outcome.message).toContain("重新绑定");
    expect(findCustomer("wxid_orphan")).toMatchObject({
      name: "新名字",
      segment: "btc",
      points: 70,
      status: "active",
    });
    expect(loadUsers().find((user) => user.wxid === "wxid_orphan")?.role).toBe("btc");
    // 同一微信号只保留一个 bot：旧 bot-10 被剪掉，换成 bot-11
    expect(loadAccounts().map((a) => a.accountId)).toEqual(["bot-11@im.bot"]);
    expect(loadAccounts()[0]).toMatchObject({ userId: "wxid_orphan", label: "新名字" });
  });

  it("旧版遗留：客户与权限都在但没有绑定账号时，重新 /new 可补绑账号并保留原积分", async () => {
    // 模拟旧版本 /new 的结果：写入了客户表和权限表，但丢弃了 bot 凭据（accounts.json 为空）
    upsertUser({ wxid: "wxid_legacy", role: "a", name: "旧客户" });
    upsertCustomer({
      wxid: "wxid_legacy",
      name: "旧客户",
      segment: "a",
      points: 1000,
      status: "active",
    });
    expect(loadAccounts()).toHaveLength(0);

    await startCustomerBind("a 旧客户", {
      fetchQr: async () => ({ qrcode: "qr-attach", url: "" }),
    });
    const outcome = completeCustomerBind("qr-attach", "wxid_legacy", creds(30));
    expect(outcome.ok).toBe(true);
    expect(outcome.message).toContain("补绑");
    expect(outcome.message).toContain("保留原有积分 1000");
    // 保留原积分，同时保存新 bot 账号
    expect(findCustomer("wxid_legacy")).toMatchObject({ points: 1000, name: "旧客户", segment: "a" });
    expect(loadAccounts()).toHaveLength(1);
    expect(loadAccounts()[0]).toMatchObject({
      accountId: "bot-30@im.bot",
      userId: "wxid_legacy",
    });

    // 账号已存在后再次绑定才会被当成重复客户拒绝
    await startCustomerBind("btc 再绑 50", {
      fetchQr: async () => ({ qrcode: "qr-attach-2", url: "" }),
    });
    const again = completeCustomerBind("qr-attach-2", "wxid_legacy", creds(31));
    expect(again.ok).toBe(false);
    expect(again.message).toContain("该微信已是客户");
    expect(loadAccounts().map((a) => a.accountId)).toEqual(["bot-30@im.bot"]);
  });

  it("deleteCustomer：客户表 / 权限表 / 该微信绑定的 bot 账号一起删除", async () => {
    await startCustomerBind("a 要删的客户 30", {
      fetchQr: async () => ({ qrcode: "qr-del", url: "" }),
    });
    expect(completeCustomerBind("qr-del", "wxid_del", creds(20)).ok).toBe(true);
    expect(loadAccounts()).toHaveLength(1);
    expect(deleteCustomer("wxid_del")).toBe(true);
    expect(findCustomer("wxid_del")).toBeUndefined();
    expect(loadUsers()).toHaveLength(0);
    expect(loadAccounts()).toHaveLength(0);
  });

  it("waitForCustomerBind：轮询到 scaned → confirmed 后保存账号、自动建档并返回绑定成功", async () => {
    await startCustomerBind("a 张三 60", {
      fetchQr: async () => ({ qrcode: "qr-6", url: "" }),
    });
    const seen: string[] = [];
    const replies: QrStatusResult[] = [
      status({ status: "wait" }),
      status({ status: "scaned" }),
      status({
        status: "confirmed",
        userId: "o9cqSCAN@im.wechat",
        accountId: "bot-scan@im.bot",
        token: "tok-scan",
        baseUrl: "https://ilinkai.weixin.qq.com",
      }),
    ];
    let index = 0;
    const outcome = await waitForCustomerBind("qr-6", {
      sleep: async () => undefined,
      fetchStatus: async () => replies[Math.min(index++, replies.length - 1)]!,
      onStatus: (value) => seen.push(value),
    });
    expect(outcome.kind).toBe("bound");
    expect(outcome.message).toContain("客户已绑定");
    expect(seen).toContain("scaned");
    expect(findCustomer("o9cqSCAN@im.wechat")).toMatchObject({
      name: "张三",
      segment: "a",
      points: 60,
    });
    expect(loadUsers().find((user) => user.wxid === "o9cqSCAN@im.wechat")?.role).toBe("a");
    expect(loadAccounts()).toHaveLength(1);
    expect(loadAccounts()[0]).toMatchObject({
      accountId: "bot-scan@im.bot",
      token: "tok-scan",
      userId: "o9cqSCAN@im.wechat",
      label: "张三",
    });
    expect(findPendingBind("qr-6")).toBeUndefined();
  });

  it("waitForCustomerBind：二维码过期 / 缺少用户 ID / 超时都会清理待绑定记录", async () => {
    await startCustomerBind("a 过期", {
      fetchQr: async () => ({ qrcode: "qr-7", url: "" }),
    });
    const expired = await waitForCustomerBind("qr-7", {
      sleep: async () => undefined,
      fetchStatus: async () => status({ status: "expired" }),
    });
    expect(expired.kind).toBe("expired");
    expect(expired.ok).toBe(false);
    expect(expired.message).toContain("已过期");
    expect(findPendingBind("qr-7")).toBeUndefined();

    await startCustomerBind("a 无用户ID", {
      fetchQr: async () => ({ qrcode: "qr-8", url: "" }),
    });
    const noUser = await waitForCustomerBind("qr-8", {
      sleep: async () => undefined,
      fetchStatus: async () => status({ status: "confirmed" }),
    });
    expect(noUser.kind).toBe("error");
    expect(noUser.message).toContain("没有返回用户 ID");
    expect(findPendingBind("qr-8")).toBeUndefined();

    savePendingBind({
      qrcode: "qr-9",
      segment: "a",
      points: 50,
      createdAt: new Date().toISOString(),
      expiresAt: new Date(Date.now() + 60_000).toISOString(),
    });
    const timeout = await waitForCustomerBind("qr-9", {
      sleep: async () => undefined,
      fetchStatus: async () => status({ status: "wait" }),
      timeoutMs: 0,
    });
    expect(timeout.kind).toBe("timeout");
    expect(timeout.message).toContain("超时");
    expect(findPendingBind("qr-9")).toBeUndefined();
  });
});
