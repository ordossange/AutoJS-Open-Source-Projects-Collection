import { afterAll, beforeAll, beforeEach, describe, expect, it } from "vitest";
import {
  fetch15mBars,
  reset15mCache,
  sinaSymbol,
  type FifteenFetch,
} from "../src/exchange/ashare/fifteen";

/**
 * 15 分钟 K 线取数（2026-12-12 「老是 15m 数据不足」的回归测试）。
 *
 * 三类问题各锁一条：
 * ① 符号映射：北交所 `920xxx` 必须是 `bj`，沪市 ETF/转债是 `sh` —— 映射错了新浪
 *    返回空数组，表现就是「15m 数据不足」，而行情/日线都正常；
 * ② 缓存 + 单飞：一分钟内巡检/规则/选股会重复请求同一代码，不能每次都发网络请求；
 * ③ 失败重试 + 过期兜底：瞬时空响应要重试，彻底失败时用手里的旧数据，不能直接 0 分。
 */
const savedProxy: Record<string, string | undefined> = {};

beforeAll(() => {
  for (const key of ["HTTPS_PROXY", "https_proxy", "ALL_PROXY", "all_proxy"]) {
    savedProxy[key] = process.env[key];
    delete process.env[key];
  }
});

afterAll(() => {
  for (const [key, value] of Object.entries(savedProxy)) {
    if (value === undefined) delete process.env[key];
    else process.env[key] = value;
  }
});

beforeEach(() => {
  reset15mCache();
});

/** 生成 n 根合法的 15m K 线（新浪 JSON 结构） */
function rows(count = 60): Array<Record<string, string>> {
  const out: Array<Record<string, string>> = [];
  for (let index = 0; index < count; index += 1) {
    const minutes = 9 * 60 + 45 + index * 15;
    const day = `${String(Math.floor(minutes / 60)).padStart(2, "0")}:${String(minutes % 60).padStart(2, "0")}:00`;
    out.push({
      day: `2026-12-11 ${day}`,
      open: "10.00",
      high: "10.10",
      low: "9.90",
      close: "10.05",
      volume: "100000",
      amount: "1005000",
    });
  }
  return out;
}

/** 可计数的假 fetch：按队列依次返回，队列用完重复最后一个 */
function fakeFetch(
  plan: Array<"ok" | "empty" | "http500">,
): { impl: FifteenFetch; calls: Array<{ url: string; hasDispatcher: boolean }> } {
  const calls: Array<{ url: string; hasDispatcher: boolean }> = [];
  const impl: FifteenFetch = async (url, init) => {
    calls.push({ url, hasDispatcher: Boolean((init as { dispatcher?: unknown }).dispatcher) });
    const step = plan.length > 0 ? (plan.length > 1 ? plan.shift()! : plan[0]) : "ok";
    if (step === "http500") return { ok: false, status: 500, json: async () => null };
    if (step === "empty") return { ok: true, status: 200, json: async () => null };
    return { ok: true, status: 200, json: async () => rows() };
  };
  return { impl, calls };
}

describe("新浪 symbol 映射", () => {
  it("北交所 920 / 4 / 8 开头走 bj，不能被 9 开头的 sh 规则截走", () => {
    expect(sinaSymbol("920819")).toBe("bj920819");
    expect(sinaSymbol("830799")).toBe("bj830799");
    expect(sinaSymbol("430047")).toBe("bj430047");
  });

  it("沪市：主板、科创、ETF、B 股、转债都是 sh", () => {
    expect(sinaSymbol("600428")).toBe("sh600428");
    expect(sinaSymbol("688981")).toBe("sh688981");
    expect(sinaSymbol("510300")).toBe("sh510300");
    expect(sinaSymbol("900901")).toBe("sh900901");
    expect(sinaSymbol("110059")).toBe("sh110059");
  });

  it("深市：主板、创业、基金、转债、指数都是 sz", () => {
    expect(sinaSymbol("000001")).toBe("sz000001");
    expect(sinaSymbol("300750")).toBe("sz300750");
    expect(sinaSymbol("159915")).toBe("sz159915");
    expect(sinaSymbol("123456")).toBe("sz123456");
    expect(sinaSymbol("399001")).toBe("sz399001");
  });

  it("已带前缀的输入原样保留（大小写归一）", () => {
    expect(sinaSymbol("SH600428")).toBe("sh600428");
    expect(sinaSymbol("bj920819")).toBe("bj920819");
  });
});

describe("取数：缓存 / 单飞 / 重试 / 过期兜底", () => {
  const now = Date.parse("2026-12-11T02:00:00Z"); // 北京 10:00（交易时段）

  it("交易时段 60 秒内复用缓存，不重复请求", async () => {
    const { impl, calls } = fakeFetch(["ok"]);
    const first = await fetch15mBars("600428", 160, { fetchImpl: impl, now });
    const second = await fetch15mBars("600428", 160, { fetchImpl: impl, now: now + 30_000 });

    expect(calls).toHaveLength(1);
    expect(first).toHaveLength(60);
    expect(second).toBe(first); // 同一份数组引用，调用方只读
  });

  it("超过 TTL 会重新请求；force 立即重新请求", async () => {
    const { impl, calls } = fakeFetch(["ok"]);
    await fetch15mBars("600429", 160, { fetchImpl: impl, now });
    await fetch15mBars("600429", 160, { fetchImpl: impl, now: now + 61_000 });
    expect(calls).toHaveLength(2);

    await fetch15mBars("600429", 160, { fetchImpl: impl, now: now + 62_000, force: true });
    expect(calls).toHaveLength(3);
  });

  it("并发请求同一代码只发一次（单飞）", async () => {
    const { impl, calls } = fakeFetch(["ok"]);
    const results = await Promise.all(
      Array.from({ length: 6 }, () => fetch15mBars("600430", 160, { fetchImpl: impl, now })),
    );
    expect(calls).toHaveLength(1);
    expect(results.every((bars) => bars.length === 60)).toBe(true);
  });

  it("空响应 / 5xx 会重试一次，成功后正常返回", async () => {
    for (const plan of [["empty", "ok"], ["http500", "ok"]] as Array<Array<"ok" | "empty" | "http500">>) {
      reset15mCache();
      const { impl, calls } = fakeFetch([...plan]);
      const bars = await fetch15mBars("600431", 160, { fetchImpl: impl, now });
      expect(bars).toHaveLength(60);
      expect(calls).toHaveLength(2);
    }
  });

  it("彻底失败但有旧数据：返回过期数据而不是抛错（结构不能突然变 0 分）", async () => {
    const warm = fakeFetch(["ok"]);
    const fresh = await fetch15mBars("600432", 160, { fetchImpl: warm.impl, now });

    const broken = fakeFetch(["empty"]);
    const stale = await fetch15mBars("600432", 160, {
      fetchImpl: broken.impl,
      now: now + 31 * 60_000, // 已过 TTL
    });
    expect(stale).toBe(fresh);
    expect(broken.calls.length).toBeGreaterThanOrEqual(2);
  });

  it("旧数据超过 6 小时不再兜底（长假的错误信号比数据不足更糟）", async () => {
    const warm = fakeFetch(["ok"]);
    await fetch15mBars("600433", 160, { fetchImpl: warm.impl, now });

    const broken = fakeFetch(["empty"]);
    await expect(
      fetch15mBars("600433", 160, { fetchImpl: broken.impl, now: now + 7 * 3_600_000 }),
    ).rejects.toThrow(/新浪 15m/);
  });

  it("彻底失败且无旧数据：抛错并写清 symbol（不再用空数组冒充成功）", async () => {
    const { impl } = fakeFetch(["empty"]);
    await expect(fetch15mBars("920819", 160, { fetchImpl: impl, now })).rejects.toThrow(
      /新浪 15m.*bj920819/,
    );
  });

  it("请求 URL 带正确的交易所前缀（920 → bj）", async () => {
    const { impl, calls } = fakeFetch(["ok"]);
    await fetch15mBars("920819", 160, { fetchImpl: impl, now });
    expect(calls[0].url).toContain("symbol=bj920819");
  });
});
