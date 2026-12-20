import { describe, expect, it, vi } from "vitest";

const hoisted = vi.hoisted(() => ({ fetchMock: vi.fn() }));

vi.mock("undici", () => ({ fetch: hoisted.fetchMock }));

const { getUpdates, longPollTimeoutFor } = await import("../src/gateway/weixin/client");

/**
 * `ilinkai.wechat.com` 前有 EdgeOne 边缘，~15s 会切断长轮询返回 HTTP 524；
 * 客户端 hold 必须低于 15s，且客户端超时要按「正常空轮询」处理而不是故障。
 */
describe("iLink 客户端长轮询超时", () => {
  it("wechat.com 用 10s（低于边缘 15s 上限），其它域名保持 35s", () => {
    expect(longPollTimeoutFor("https://ilinkai.wechat.com")).toBe(10_000);
    expect(longPollTimeoutFor("https://ilinkai.wechat.com/")).toBe(10_000);
    expect(longPollTimeoutFor("https://ilinkai.weixin.qq.com")).toBe(35_000);
    expect(longPollTimeoutFor("not-a-url")).toBe(35_000);
  });

  it("长轮询客户端超时返回空结果并保留游标（ret=0），不抛错", async () => {
    hoisted.fetchMock.mockRejectedValueOnce(
      Object.assign(new Error("timed out"), { name: "TimeoutError" }),
    );
    const result = await getUpdates({
      baseUrl: "https://ilinkai.wechat.com",
      token: "tok",
      syncBuf: "cursor-keep",
    });
    expect(result).toEqual({ msgs: [], syncBuf: "cursor-keep", ret: 0 });
  });

  it("真实网络错误仍抛出（不能把故障吞成长轮询超时）", async () => {
    hoisted.fetchMock.mockRejectedValueOnce(new Error("ECONNRESET"));
    await expect(
      getUpdates({
        baseUrl: "https://ilinkai.wechat.com",
        token: "tok",
        syncBuf: "cursor-keep",
      }),
    ).rejects.toThrow("ECONNRESET");
  });

  it("请求 wechat.com 时传给 fetch 的超时信号来自 10s 档位（AbortSignal.timeout）", async () => {
    const spy = vi.spyOn(AbortSignal, "timeout");
    hoisted.fetchMock.mockRejectedValueOnce(
      Object.assign(new Error("timed out"), { name: "TimeoutError" }),
    );
    await getUpdates({
      baseUrl: "https://ilinkai.wechat.com",
      token: "tok",
      syncBuf: "",
    });
    expect(spy).toHaveBeenCalledWith(10_000);
    spy.mockRestore();
  });
});
