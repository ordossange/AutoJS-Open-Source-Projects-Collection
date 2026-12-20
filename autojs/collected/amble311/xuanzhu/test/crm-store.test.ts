import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { afterEach, beforeEach, describe, expect, it } from "vitest";
import {
  adjustPoints,
  canReceiveTrade,
  crmCustomersFile,
  crmLedgerFile,
  crmStats,
  findCustomer,
  loadCustomers,
  readLedger,
  recordTradePush,
  removeCustomer,
  setPoints,
  syncCustomersFromRoles,
  upsertCustomer,
} from "../src/crm/store";

describe("客户数据表与积分账本", () => {
  let home: string;
  const originCrm = process.env.XZH_CRM_HOME;
  const originCost = process.env.XZH_CRM_TRADE_COST;
  const originInitial = process.env.XZH_CRM_INITIAL_POINTS;

  beforeEach(() => {
    home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-crm-"));
    process.env.XZH_CRM_HOME = home;
    delete process.env.XZH_CRM_TRADE_COST;
    delete process.env.XZH_CRM_INITIAL_POINTS;
  });

  afterEach(() => {
    if (originCrm === undefined) delete process.env.XZH_CRM_HOME;
    else process.env.XZH_CRM_HOME = originCrm;
    if (originCost === undefined) delete process.env.XZH_CRM_TRADE_COST;
    else process.env.XZH_CRM_TRADE_COST = originCost;
    if (originInitial === undefined) delete process.env.XZH_CRM_INITIAL_POINTS;
    else process.env.XZH_CRM_INITIAL_POINTS = originInitial;
    fs.rmSync(home, { recursive: true, force: true });
  });

  it("新客户带初始积分，0600 落盘并写一条初始流水", () => {
    const customer = upsertCustomer({ wxid: "wxid_a", segment: "a", name: "张三" }, home);
    expect(customer.points).toBe(20);
    expect(customer.totalToppedUp).toBe(20);
    expect(customer.status).toBe("active");

    const file = crmCustomersFile(home);
    expect(fs.statSync(file).mode & 0o777).toBe(0o600);
    const payload = JSON.parse(fs.readFileSync(file, "utf8")) as { version: number; customers: unknown[] };
    expect(payload.version).toBe(1);
    expect(payload.customers).toHaveLength(1);

    const ledger = readLedger("wxid_a", 10, home);
    expect(ledger).toHaveLength(1);
    expect(ledger[0]).toMatchObject({ kind: "init", delta: 20, balance: 20 });
  });

  it("更新客户不会重置余额；改类型保留积分", () => {
    upsertCustomer({ wxid: "wxid_a", segment: "a", name: "张三" }, home);
    adjustPoints("wxid_a", -5, "测试消耗", home);

    const updated = upsertCustomer({ wxid: "wxid_a", segment: "btc", name: "张三改" }, home);
    expect(updated.points).toBe(15);
    expect(updated.segment).toBe("btc");
    expect(updated.name).toBe("张三改");
    expect(loadCustomers(home)).toHaveLength(1);
  });

  it("扣分不得把余额扣成负数，流水记录变动与余额", () => {
    upsertCustomer({ wxid: "wxid_a", segment: "a" }, home);
    const ok = adjustPoints("wxid_a", -5, "手动扣分", home);
    expect(ok.ok).toBe(true);
    expect(ok.customer?.points).toBe(15);
    expect(ok.customer?.totalConsumed).toBe(5);

    const tooMuch = adjustPoints("wxid_a", -100, "超扣", home);
    expect(tooMuch.ok).toBe(false);
    expect(tooMuch.error).toContain("积分不足");
    expect(findCustomer("wxid_a", home)?.points).toBe(15);

    const ledger = readLedger("wxid_a", 10, home);
    const consume = ledger.filter((entry) => entry.kind === "consume");
    expect(consume).toHaveLength(1);
    expect(consume[0]).toMatchObject({ delta: -5, balance: 15 });
  });

  it("交易信息送达后按条扣 1 分；归 0 后不再允许推送", () => {
    upsertCustomer({ wxid: "wxid_a", segment: "a", points: 2 }, home);

    expect(canReceiveTrade("wxid_a", home).allowed).toBe(true);
    const first = recordTradePush("wxid_a", home);
    expect(first.ok).toBe(true);
    expect(first.customer?.points).toBe(1);
    expect(first.customer?.lastPushAt).toBeTruthy();

    expect(recordTradePush("wxid_a", home).customer?.points).toBe(0);
    const decision = canReceiveTrade("wxid_a", home);
    expect(decision.allowed).toBe(false);
    expect(decision.allowed === false && decision.reason).toContain("积分不足");

    const blocked = recordTradePush("wxid_a", home);
    expect(blocked.ok).toBe(false);
    expect(findCustomer("wxid_a", home)?.points).toBe(0);
  });



  it("一条气泡多条成交：按条扣分（units），余额不足扣到 0", () => {
    upsertCustomer({ wxid: "wxid_a", segment: "a", points: 5 }, home);
    const three = recordTradePush("wxid_a", home, 3);
    expect(three.ok).toBe(true);
    expect(three.charged).toBe(3);
    expect(findCustomer("wxid_a", home)?.points).toBe(2);
    const ledger = readLedger("wxid_a", 1, home)[0];
    expect(ledger).toMatchObject({ kind: "consume", delta: -3, balance: 2 });
    expect(ledger?.reason).toContain("（3 条）");

    // 余额只有 2 分，来了 4 条：扣 2 分到 0，不产生负余额
    const clamped = recordTradePush("wxid_a", home, 4);
    expect(clamped.ok).toBe(true);
    expect(clamped.charged).toBe(2);
    expect(findCustomer("wxid_a", home)?.points).toBe(0);

    // 归 0 后再来：拒绝（与单条一致）
    expect(recordTradePush("wxid_a", home, 2).ok).toBe(false);
  });

  it("非客户（管理员 / 未登记）不受积分门控，也不记账", () => {
    expect(canReceiveTrade("wxid_admin", home).allowed).toBe(true);
    const result = recordTradePush("wxid_admin", home);
    expect(result.ok).toBe(true);
    expect(result.customer).toBeUndefined();
    expect(loadCustomers(home)).toHaveLength(0);
  });

  it("XZH_CRM_TRADE_COST=0 时只记录推送时间，不扣分", () => {
    process.env.XZH_CRM_TRADE_COST = "0";
    upsertCustomer({ wxid: "wxid_b", segment: "btc", points: 3 }, home);
    const result = recordTradePush("wxid_b", home);
    expect(result.ok).toBe(true);
    expect(result.customer?.points).toBe(3);
    expect(result.customer?.lastPushAt).toBeTruthy();
    expect(readLedger("wxid_b", 10, home).filter((entry) => entry.kind === "consume")).toHaveLength(0);
  });

  it("权限表同步：只补不删，已有余额保留，类型可更新", () => {
    const first = syncCustomersFromRoles(
      [
        { wxid: "wxid_a", role: "a", name: "A 客户" },
        { wxid: "wxid_btc", role: "btc", name: "B 客户" },
      ],
      home,
    );
    expect(first).toEqual({ added: 2, updated: 0 });
    adjustPoints("wxid_a", -7, "消耗", home);

    const second = syncCustomersFromRoles(
      [
        { wxid: "wxid_a", role: "btc", name: "改名不该覆盖" },
        { wxid: "wxid_new", role: "a" },
      ],
      home,
    );
    expect(second).toEqual({ added: 1, updated: 1 });

    const a = findCustomer("wxid_a", home);
    expect(a?.points).toBe(13);
    expect(a?.segment).toBe("btc");
    // 已有备注名不被权限表的旧名覆盖
    expect(a?.name).toBe("A 客户");
    // 幂等：没有任何变化时不重复写
    expect(syncCustomersFromRoles([{ wxid: "wxid_new", role: "a" }], home)).toEqual({
      added: 0,
      updated: 0,
    });
  });

  it("setPoints 设定余额会写调整流水；stats 统计各类客户", () => {
    upsertCustomer({ wxid: "wxid_a", segment: "a" }, home);
    upsertCustomer({ wxid: "wxid_b", segment: "btc", points: 0 }, home);
    setPoints("wxid_a", 5, "对账修正");
    expect(findCustomer("wxid_a", home)?.points).toBe(5);
    const adjust = readLedger("wxid_a", 5, home).filter((entry) => entry.kind === "adjust");
    expect(adjust).toHaveLength(1);
    expect(adjust[0]).toMatchObject({ delta: -15, balance: 5 });

    const stats = crmStats(home);
    expect(stats.total).toBe(2);
    expect(stats.bySegment).toEqual({ a: 1, btc: 1 });
    expect(stats.zeroBalance).toBe(1);
  });

  it("删除客户只删客户表，流水文件保留", () => {
    upsertCustomer({ wxid: "wxid_a", segment: "a" }, home);
    expect(removeCustomer("wxid_a", home)).toBe(true);
    expect(removeCustomer("wxid_a", home)).toBe(false);
    expect(loadCustomers(home)).toEqual([]);
    expect(fs.existsSync(crmLedgerFile(home))).toBe(true);
  });
});
