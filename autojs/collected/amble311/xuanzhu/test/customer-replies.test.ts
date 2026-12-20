import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  CUSTOMER_COMMAND_COOLDOWN_MS,
  CUSTOMER_MESSAGE_COOLDOWN_MS,
  balanceReply,
  createCustomerResponder,
  isCustomerCommand,
} from "../src/crm/replies";
import { adjustPoints, findCustomer, readLedger, upsertCustomer } from "../src/crm/store";
import { isCustomerRole } from "../src/gateway/weixin/permissions";

const WXID = "wxid_customer";

describe("客户微信自动应答", () => {
  let home: string;
  const originCrm = process.env.XZH_CRM_HOME;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-crm-reply-"));
    process.env.XZH_CRM_HOME = home;
    upsertCustomer({ wxid: WXID, segment: "a", name: "客户甲", points: 5 }, home);
  });

  afterEach(() => {
    if (originCrm === undefined) delete process.env.XZH_CRM_HOME;
    else process.env.XZH_CRM_HOME = originCrm;
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("余额说明文案固定（产品指定，一个字都不能漂）", () => {
    expect(balanceReply(5)).toBe(
      "您的当前积分余额为5分。每成功接收1条交易信息将扣除1分，余额归0后将不再收到交易信息。" +
        "可通过命令/s 来暂停或开启接收（注意：命令发送成功会有回复）。" +
        "输入/jf 查询积分余额，输入/jfmx 查询积分明细，如需充值请联系客服。",
    );
  });

  it("客户角色判定：a / btc 是客户，admin / crm 不是", () => {
    expect(isCustomerRole("a")).toBe(true);
    expect(isCustomerRole("btc")).toBe(true);
    expect(isCustomerRole("admin")).toBe(false);
    expect(isCustomerRole("crm")).toBe(false);
    expect(isCustomerRole(null)).toBe(false);
  });

  it("半角 / 全角斜杠都算命令", () => {
    expect(isCustomerCommand("/jf")).toBe(true);
    expect(isCustomerCommand("  ／s ")).toBe(true);
    expect(isCustomerCommand("你好")).toBe(false);
  });

  it("任意普通消息只回余额说明；1 分钟内只回一次", () => {
    const responder = createCustomerResponder(() => 1_000);
    expect(responder({ text: "在吗", wxid: WXID, segment: "a", now: 1_000 })).toBe(balanceReply(5));

    // 1 分钟内再发：静默（只响应一次）
    expect(responder({ text: "在吗在吗", wxid: WXID, segment: "a", now: 59_999 })).toBeNull();
    // 满 1 分钟：恢复应答
    expect(
      responder({ text: "在吗", wxid: WXID, segment: "a", now: 1_000 + CUSTOMER_MESSAGE_COOLDOWN_MS }),
    ).toBe(balanceReply(5));
  });

  it("命令消息 10 秒一次，且与普通消息的 1 分钟限流互相独立", () => {
    const responder = createCustomerResponder(() => 1_000);
    // 先发普通消息占掉「消息桶」
    expect(responder({ text: "你好", wxid: WXID, segment: "a", now: 1_000 })).toBeTruthy();
    // 紧接着的 /jf 属于「命令桶」，应当立即回
    expect(responder({ text: "/jf", wxid: WXID, segment: "a", now: 2_000 })).toBe(balanceReply(5));
    // 10 秒内再 /jf：静默
    expect(responder({ text: "/jf", wxid: WXID, segment: "a", now: 11_000 })).toBeNull();
    // 满 10 秒：恢复
    expect(
      responder({ text: "/jf", wxid: WXID, segment: "a", now: 2_000 + CUSTOMER_COMMAND_COOLDOWN_MS }),
    ).toBe(balanceReply(5));
  });

  it("/s 暂停与恢复接收，回复里带当前余额", () => {
    let now = 1_000;
    const responder = createCustomerResponder(() => now);

    const paused = responder({ text: "/s", wxid: WXID, segment: "a", now });
    expect(paused).toContain("已暂停接收交易信息");
    expect(paused).toContain("当前积分余额 5 分");
    expect(findCustomer(WXID, home)?.status).toBe("paused");

    now += CUSTOMER_COMMAND_COOLDOWN_MS;
    const resumed = responder({ text: "/s", wxid: WXID, segment: "a", now });
    expect(resumed).toContain("已恢复接收交易信息");
    expect(findCustomer(WXID, home)?.status).toBe("active");
  });

  it("余额为 0 时恢复接收会提示「充值后才会恢复推送」", () => {
    adjustPoints(WXID, -5, "测试清零", home);
    let now = 1_000;
    const responder = createCustomerResponder(() => now);
    // 先暂停（此时是 active）
    expect(responder({ text: "/s", wxid: WXID, segment: "a", now })?.startsWith("✓ 已暂停")).toBe(true);
    now += CUSTOMER_COMMAND_COOLDOWN_MS;
    const reply = responder({ text: "/s", wxid: WXID, segment: "a", now });
    expect(reply).toContain("已恢复接收交易信息");
    expect(reply).toContain("余额为 0");
    expect(reply).toContain("充值后才会恢复推送");
  });

  it("/jfmx 返回最近积分明细（含通话外的充值 / 消耗）", () => {
    adjustPoints(WXID, -1, "接收交易信息", home);
    adjustPoints(WXID, 10, "充值", home);
    const responder = createCustomerResponder(() => 1_000);
    const reply = responder({ text: "/jfmx", wxid: WXID, segment: "a", now: 1_000 });

    expect(reply).toContain("您的当前积分余额为14分。");
    expect(reply).toContain("最近积分明细");
    expect(reply).toContain("接收交易信息 -1");
    expect(reply).toContain("充值 +10");
    expect(reply).toContain("初始积分 +5");
    // 明细条数与账本一致（默认取最近 5 条）
    expect(readLedger(WXID, 10, home).length).toBeGreaterThanOrEqual(3);
  });

  it("未知命令也回余额说明，不暴露「未知命令」这种终端话术", () => {
    const responder = createCustomerResponder(() => 1_000);
    const reply = responder({ text: "/xyz", wxid: WXID, segment: "a", now: 1_000 });
    expect(reply).toBe(balanceReply(5));
  });

  it("客户表缺失时按 0 分兜底建档，而不是回「undefined」", () => {
    const responder = createCustomerResponder(() => 1_000);
    const reply = responder({ text: "你好", wxid: "wxid_new", segment: "btc", now: 1_000 });
    expect(reply).toBe(balanceReply(0));
    expect(findCustomer("wxid_new", home)?.points).toBe(0);
    expect(findCustomer("wxid_new", home)?.segment).toBe("btc");
  });
});
