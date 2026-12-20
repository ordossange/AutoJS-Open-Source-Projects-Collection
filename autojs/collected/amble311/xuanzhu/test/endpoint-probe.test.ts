import { describe, expect, it } from "vitest";
import * as net from "net";
import { parseEndpoint, probeTcp } from "../src/llm/endpoint";

/**
 * 自建端点可达性探测（2026-12-15 strata 事故）：主模型短暂 500 后回退到
 * `custom/mix`（127.0.0.1:8631），但那个端口根本没有服务在监听，SDK 只报
 * 「Connection error」，用户无法区分「服务出错」与「端点没起」。
 */

describe("端点探测", () => {
  it("parseEndpoint：端口缺省按协议补全，非法输入返回 null", () => {
    expect(parseEndpoint("http://127.0.0.1:8631/v1")).toEqual({
      host: "127.0.0.1",
      port: 8631,
    });
    expect(parseEndpoint("https://api.example.com/v1")).toEqual({
      host: "api.example.com",
      port: 443,
    });
    expect(parseEndpoint("ftp://x")).toBeNull();
    expect(parseEndpoint("not a url")).toBeNull();
  });

  it("probeTcp：监听中的端口可达；无服务的端口报连接拒绝", async () => {
    const server = net.createServer();
    await new Promise<void>((resolve) => server.listen(0, "127.0.0.1", resolve));
    const address = server.address();
    if (!address || typeof address === "string") throw new Error("no address");
    const up = await probeTcp("127.0.0.1", address.port, 1000);
    expect(up.reachable).toBe(true);
    server.close();

    const down = await probeTcp("127.0.0.1", 8631, 1000);
    expect(down.reachable).toBe(false);
    expect(down.reason).toContain("没有服务在监听");
  });
});
