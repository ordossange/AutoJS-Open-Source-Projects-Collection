import * as fs from "fs";
import * as os from "os";
import * as path from "path";
import { describe, expect, it } from "vitest";import {
  evaluateProtective,
  readProtectiveState,
  STOP_HIT_COOLDOWN_MIN,
  writeProtectiveState,
  type ProtectivePosition,
  type ProtectiveState,
} from "../src/btc/protective";

const empty: ProtectiveState = { version: 1, positions: {} };

function position(overrides: Partial<ProtectivePosition> = {}): ProtectivePosition {
  return {
    symbol: "BTC/USDT",
    side: "long",
    entryPrice: 100,
    stopPrice: 95,
    price: 102,
    ...overrides,
  };
}

describe("持仓保护监控（只叫醒，不交易）", () => {
  it("止损价被击穿 → stop_hit，且明细写明「无自动执行」", () => {
    const { hits } = evaluateProtective([position({ price: 94.5 })], empty, 1_000);
    expect(hits.map((hit) => hit.kind)).toContain("stop_hit");
    const hit = hits.find((item) => item.kind === "stop_hit");
    expect(hit?.reason).toContain("止损价 95");
    expect(hit?.note).toContain("已自动执行：无");
  });

  it("没到止损价不叫醒", () => {
    const { hits } = evaluateProtective([position({ price: 99 })], empty, 1_000);
    expect(hits).toHaveLength(0);
  });

  it("止损击穿 30 分钟内不重复叫醒，过了冷却再叫", () => {
    const first = evaluateProtective([position({ price: 94 })], empty, 1_000);
    expect(first.hits).toHaveLength(1);

    const soon = 1_000 + (STOP_HIT_COOLDOWN_MIN - 1) * 60_000;
    expect(evaluateProtective([position({ price: 94 })], first.next, soon).hits).toHaveLength(0);

    const later = 1_000 + STOP_HIT_COOLDOWN_MIN * 60_000;
    expect(
      evaluateProtective([position({ price: 94 })], first.next, later).hits.map((h) => h.kind),
    ).toContain("stop_hit");
  });

  it("持仓没有止损保护 → stop_missing；读不到账户（undefined）时不判", () => {
    const live = evaluateProtective(
      [position({ stopPrice: null, hasStopOrder: false, price: 101 })],
      empty,
      1_000,
    );
    expect(live.hits.map((hit) => hit.kind)).toEqual(["stop_missing"]);

    // 模拟盘「纸面裸奔」同样要叫醒：daemon 侧的 paper 会把 hasStopOrder 传成 false
    const paper = evaluateProtective(
      [position({ stopPrice: null, hasStopOrder: false, price: 101 })],
      empty,
      1_000,
    );
    expect(paper.hits.map((hit) => hit.kind)).toEqual(["stop_missing"]);

    // 读不到账户快照时不传 hasStopOrder，不能凭空报「裸奔」
    const unknown = evaluateProtective([position({ stopPrice: null, price: 101 })], empty, 1_000);
    expect(unknown.hits).toHaveLength(0);
  });

  it("到 2R 只叫一次，之后不再打扰", () => {
    // 入场 100、止损 95 → 风险 5，2R = 110
    const arm = evaluateProtective([position()], empty, 1_000);
    expect(arm.hits).toHaveLength(0);
    expect(arm.next.positions["BTC/USDT|long"].entryStop).toBe(95);

    const hit = evaluateProtective([position({ price: 110 })], arm.next, 2_000);
    expect(hit.hits.map((item) => item.kind)).toEqual(["target_2r"]);

    const again = evaluateProtective([position({ price: 111 })], hit.next, 3_000);
    expect(again.hits).toHaveLength(0);
  });

  it("2R 基准是首次观测到的止损：模型上移止损后目标不漂移", () => {
    const arm = evaluateProtective([position()], empty, 1_000);
    // 止损上移到成本价 100（移动止损），2R 仍按初始 95 算 → 110
    const moved = evaluateProtective(
      [position({ stopPrice: 100, price: 108 })],
      arm.next,
      2_000,
    );
    expect(moved.hits).toHaveLength(0);

    const hit = evaluateProtective(
      [position({ stopPrice: 100, price: 110 })],
      moved.next,
      3_000,
    );
    expect(hit.hits.map((item) => item.kind)).toEqual(["target_2r"]);
    expect(hit.next.positions["BTC/USDT|long"].entryStop).toBe(95);
  });

  it("止损击穿看当前止损（移动后以新价为准）", () => {
    const arm = evaluateProtective([position()], empty, 1_000);
    const hit = evaluateProtective([position({ stopPrice: 101, price: 100.5 })], arm.next, 2_000);
    expect(hit.hits.map((item) => item.kind)).toContain("stop_hit");
  });

  it("空仓后不保留旧状态（避免下一笔继承 2R 已叫醒）", () => {
    const arm = evaluateProtective([position({ price: 110 })], empty, 1_000);
    const cleared = evaluateProtective([], arm.next, 2_000);
    expect(cleared.next.positions).toEqual({});
    expect(cleared.hits).toHaveLength(0);
  });

  it("加仓导致均价变动 >1% 时重置 2R 基准", () => {
    const arm = evaluateProtective([position()], empty, 1_000);
    const added = evaluateProtective([position({ entryPrice: 103, price: 103 })], arm.next, 2_000);
    expect(added.next.positions["BTC/USDT|long"].entryStop).toBe(95);
    expect(added.next.positions["BTC/USDT|long"].armedAt).not.toBe(
      arm.next.positions["BTC/USDT|long"].armedAt,
    );
  });

  it("状态文件读写：坏文件当空状态，能正常落盘读回", () => {
    const home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-btc-protective-"));
    try {
      expect(readProtectiveState(home).positions).toEqual({});

      fs.mkdirSync(path.join(home, "run"), { recursive: true });
      fs.writeFileSync(path.join(home, "run", "protective.json"), "{ not json", "utf8");
      expect(readProtectiveState(home).positions).toEqual({});

      const state = evaluateProtective([position()], empty, 1_000).next;
      writeProtectiveState(home, state);
      expect(readProtectiveState(home).positions["BTC/USDT|long"].entryStop).toBe(95);
    } finally {
      fs.rmSync(home, { recursive: true, force: true });
    }
  });

  it("模拟盘与实盘各用一份状态文件，互不影响", () => {
    const home = fs.mkdtempSync(path.join(os.tmpdir(), "xzh-btc-protective-role-"));
    try {
      writeProtectiveState(home, evaluateProtective([position()], empty, 1_000).next, "paper");
      expect(readProtectiveState(home, "live").positions).toEqual({});
      expect(readProtectiveState(home, "paper").positions["BTC/USDT|long"]).toBeDefined();
    } finally {
      fs.rmSync(home, { recursive: true, force: true });
    }
  });
});
