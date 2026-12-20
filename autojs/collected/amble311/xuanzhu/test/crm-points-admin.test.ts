import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import { adjustCustomerPoints } from "../src/crm/points-admin";
import { findCustomer, readLedger, upsertCustomer } from "../src/crm/store";

const A = "o9cqAAAA1111@im.wechat";
const B = "o9cqBBBB2222@im.wechat";
const P = "o9cqPPPP3333@im.wechat";
const ZERO = "o9cqZZZZ4444@im.wechat";

describe("管理员加减积分（/pjf /mjf）", () => {
  let home: string;
  const origin = process.env.XZH_CRM_HOME;

  const seed = (): void => {
    upsertCustomer({ wxid: A, segment: "a", name: "the one", points: 20 }, home);
    upsertCustomer({ wxid: B, segment: "btc", name: "the two", points: 20 }, home);
    upsertCustomer({ wxid: P, segment: "a", name: "老李", points: 5, status: "paused" }, home);
  };

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-crm-points-"));
    process.env.XZH_CRM_HOME = home;
    seed();
  });

  afterEach(() => {
    if (origin === undefined) delete process.env.XZH_CRM_HOME;
    else process.env.XZH_CRM_HOME = origin;
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("指定客户充值：余额增加，回执带前后余额与流水", () => {
    const result = adjustCustomerPoints("two", 100);
    expect(result.ok).toBe(true);
    expect(result.changed).toBe(1);
    expect(result.message).toContain("the two");
    expect(result.message).toContain("20 → 120");
    expect(findCustomer(B, home)?.points).toBe(120);
    expect(findCustomer(A, home)?.points).toBe(20);
    const last = readLedger(B, 1, home)[0];
    expect(last).toMatchObject({ kind: "topup", delta: 100, balance: 120 });
    expect(last?.reason).toContain("管理员手动充值");
  });

  it("不给客户 = 全部客户（含已暂停），各加 100", () => {
    const result = adjustCustomerPoints(null, 100);
    expect(result.ok).toBe(true);
    expect(result.changed).toBe(3);
    expect(findCustomer(A, home)?.points).toBe(120);
    expect(findCustomer(B, home)?.points).toBe(120);
    expect(findCustomer(P, home)?.points).toBe(105);
    expect(result.message).toContain("3 位客户");
    expect(result.message).toContain("共 +300");
  });

  it("指定客户扣分：按分值扣减", () => {
    const result = adjustCustomerPoints("the one", -8);
    expect(result.ok).toBe(true);
    expect(findCustomer(A, home)?.points).toBe(12);
    expect(result.message).toContain("扣减 8 分");
    expect(result.message).toContain("20 → 12");
  });

  it("扣分超过余额：扣到 0 为止，回执写明实扣", () => {
    const result = adjustCustomerPoints("老李", -100);
    expect(result.ok).toBe(true);
    expect(findCustomer(P, home)?.points).toBe(0);
    expect(result.message).toContain("扣至 0");
    expect(result.message).toContain("实扣 5");
  });

  it("批量扣分：余额不足的扣到 0，其余足额，且不产生负余额", () => {
    const result = adjustCustomerPoints(null, -30);
    expect(result.ok).toBe(true);
    // A/B 各 20 → 0（实扣 20）；P 5 → 0（实扣 5）
    expect(findCustomer(A, home)?.points).toBe(0);
    expect(findCustomer(B, home)?.points).toBe(0);
    expect(findCustomer(P, home)?.points).toBe(0);
    expect(result.changed).toBe(3);
    expect(result.message).toContain("余额不足");
    expect(result.message).toContain("实扣 45");
  });

  it("余额为 0 的客户在扣分时跳过并说明", () => {
    upsertCustomer({ wxid: ZERO, segment: "a", name: "空户", points: 0 }, home);
    const result = adjustCustomerPoints(null, -10);
    expect(result.ok).toBe(true);
    expect(result.changed).toBe(3);
    expect(result.message).toContain("跳过 1 位");
    expect(result.message).toContain("余额 0");
    expect(findCustomer(ZERO, home)?.points).toBe(0);
  });

  it("客户不存在 / 分值非法 / 没有客户 都明确失败", () => {
    expect(adjustCustomerPoints("查无此人", 100).ok).toBe(false);
    expect(adjustCustomerPoints("two", 0).ok).toBe(false);
    expect(adjustCustomerPoints("two", 1.5).ok).toBe(false);

    fs.rmSync(path.join(home, "customers.json"), { force: true });
    const empty = adjustCustomerPoints(null, 100);
    expect(empty.ok).toBe(false);
    expect(empty.message).toContain("还没有客户");
  });
});
