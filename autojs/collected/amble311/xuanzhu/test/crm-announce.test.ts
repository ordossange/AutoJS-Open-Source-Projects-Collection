import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  broadcastAnnouncement,
  resolveCustomerTarget,
  sendToCustomer,
  type NotifySender,
} from "../src/crm/announce";
import { notifyCustomers, resolveNotifyTargets } from "../src/crm/notify";
import { upsertCustomer } from "../src/crm/store";

const A = "o9cqAAAA1111@im.wechat";
const B = "o9cqBBBB2222@im.wechat";
const P = "o9cqPPPP3333@im.wechat";

describe("管理员手动通知（/tz、/tzs）", () => {
  let home: string;
  const originCrm = process.env.XZH_CRM_HOME;

  const seed = (): void => {
    upsertCustomer({ wxid: A, segment: "a", name: "the one" }, home);
    upsertCustomer({ wxid: B, segment: "btc", name: "the two" }, home);
    upsertCustomer({ wxid: P, segment: "a", name: "老李", status: "paused" }, home);
  };

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-crm-announce-"));
    process.env.XZH_CRM_HOME = home;
    seed();
  });

  afterEach(() => {
    if (originCrm === undefined) delete process.env.XZH_CRM_HOME;
    else process.env.XZH_CRM_HOME = originCrm;
    fs.rmSync(home, { recursive: true, force: true });
  });

  const recorder = (result: { ok: boolean; queued: number } = { ok: true, queued: 1 }) => {
    const calls: Parameters<NotifySender>[0][] = [];
    const send: NotifySender = async (input) => {
      calls.push(input);
      return { ...result, skipped: [] };
    };
    return { calls, send };
  };

  it("按 wxid 精确匹配", () => {
    const target = resolveCustomerTarget(A);
    expect(target.ok).toBe(true);
    expect(target.customer?.wxid).toBe(A);
  });

  it("按备注名匹配（大小写不敏感）", () => {
    expect(resolveCustomerTarget("THE TWO").customer?.wxid).toBe(B);
  });

  it("备注名唯一子串命中（/tz two → the two）", () => {
    expect(resolveCustomerTarget("two").customer?.wxid).toBe(B);
  });

  it("wxid 尾号唯一时也能命中", () => {
    expect(resolveCustomerTarget("2222@im.wechat").customer?.wxid).toBe(B);
  });

  it("备注名重复时不猜，列出候选让管理员用 wxid", () => {
    upsertCustomer({ wxid: "wxid_w1", segment: "a", name: "老王" }, home);
    upsertCustomer({ wxid: "wxid_w2", segment: "a", name: "老王" }, home);
    const target = resolveCustomerTarget("老王");
    expect(target.ok).toBe(false);
    expect(target.error).toContain("wxid");
  });

  it("找不到客户时明确报错", () => {
    const target = resolveCustomerTarget("不存在的人");
    expect(target.ok).toBe(false);
    expect(target.error).toContain("找不到客户");
  });

  it("/tzs 群发：只发正常客户（不含已暂停），不扣分", async () => {
    const { calls, send } = recorder({ ok: true, queued: 2 });
    const outcome = await broadcastAnnouncement("欢迎大家使用。", send);

    expect(outcome.ok).toBe(true);
    expect(calls).toEqual([{ text: "欢迎大家使用。", all: true, kind: "notice" }]);
    expect(outcome.message).toContain("2 位客户");
    expect(outcome.message).toContain("内容：欢迎大家使用。");
  });

  it("/tzs 在全部客户都暂停时不开空车", async () => {
    upsertCustomer({ wxid: A, segment: "a", name: "the one", status: "paused" }, home);
    upsertCustomer({ wxid: B, segment: "btc", name: "the two", status: "paused" }, home);
    const { calls, send } = recorder();
    const outcome = await broadcastAnnouncement("临时维护", send);
    expect(outcome.ok).toBe(false);
    expect(calls).toHaveLength(0);
    expect(outcome.message).toContain("没有可发送的客户");
  });

  it("/tz 单发：按备注名找到客户并下发（允许已暂停）", async () => {
    const { calls, send } = recorder();
    const outcome = await sendToCustomer("two", "请联系管理员。", send);

    expect(outcome.ok).toBe(true);
    expect(calls).toEqual([
      { text: "请联系管理员。", wxid: B, kind: "notice", includePaused: true },
    ]);
    expect(outcome.message).toContain("the two");
    expect(outcome.message).toContain("内容：请联系管理员。");
  });

  it("/tz 发给已暂停客户时回执标注状态", async () => {
    const { send } = recorder();
    const outcome = await sendToCustomer("老李", "余额不足，请充值", send);
    expect(outcome.ok).toBe(true);
    expect(outcome.message).toContain("已暂停");
  });

  it("/tz 缺客户或正文时给用法，不发消息", async () => {
    const { calls, send } = recorder();
    expect((await sendToCustomer("", "内容", send)).ok).toBe(false);
    expect((await sendToCustomer("two", "  ", send)).ok).toBe(false);
    expect(calls).toHaveLength(0);
  });

  it("/tz 客户不存在时明确失败", async () => {
    const { calls, send } = recorder();
    const outcome = await sendToCustomer("查无此人", "hi", send);
    expect(outcome.ok).toBe(false);
    expect(outcome.message).toContain("找不到客户");
    expect(calls).toHaveLength(0);
  });

  it("收件人解析：all 只含正常客户，暂停的进 skipped", () => {
    const { targets, skipped } = resolveNotifyTargets({ all: true });
    expect(targets.sort()).toEqual([A, B].sort());
    expect(skipped).toEqual([{ wxid: P, reason: "已暂停" }]);
  });

  it("显式 includePaused 才能把消息发给暂停客户（单发语义）", () => {
    expect(resolveNotifyTargets({ wxid: P }).targets).toEqual([]);
    expect(resolveNotifyTargets({ wxid: P, includePaused: true }).targets).toEqual([P]);
  });

  it("notifyCustomers 在没给目标时直接拒绝，不发 HTTP", async () => {
    const result = await notifyCustomers({ text: "hi" });
    expect(result.ok).toBe(false);
    expect(result.error).toContain("wxid");
  });
});
