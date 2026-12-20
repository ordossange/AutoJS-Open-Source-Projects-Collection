import * as net from "net";

/**
 * 自建 / 本地端点的**可达性探测**（TCP 连接级，1~2 秒内出结果）。
 *
 * 背景（2026-12-15 strata 会话）：主模型 llama-server 短暂 500 后，回退链切到
 * `custom/mix`（127.0.0.1:8631）—— 但那个端口根本没有服务在监听，OpenAI SDK
 * 只会报一句「Connection error」，用户看到的是「模型都挂了」，而实际上另一个
 * 端点从来没启动过。回退前先探一次 TCP，可以把「端点没起」和「服务端出错」
 * 区分开，并直接跳过不可达的回退目标。
 */

export interface ProbeResult {
  reachable: boolean;
  /** 不可达时的简短原因（连接拒绝 / 超时），可达时为 undefined */
  reason?: string;
}

/** 解析 baseUrl 的 host 与端口；解析失败返回 null */
export function parseEndpoint(
  baseUrl: string,
): { host: string; port: number } | null {
  try {
    const url = new URL(baseUrl);
    if (url.protocol !== "http:" && url.protocol !== "https:") return null;
    const port = url.port
      ? Number(url.port)
      : url.protocol === "https:"
        ? 443
        : 80;
    if (!Number.isFinite(port) || port <= 0 || port > 65535) return null;
    return { host: url.hostname, port };
  } catch {
    return null;
  }
}

/** 对 host:port 做一次 TCP 连接探测 */
export function probeTcp(
  host: string,
  port: number,
  timeoutMs = 1500,
): Promise<ProbeResult> {
  return new Promise((resolve) => {
    const socket = new net.Socket();
    let settled = false;
    const finish = (result: ProbeResult) => {
      if (settled) return;
      settled = true;
      socket.destroy();
      resolve(result);
    };
    socket.setTimeout(timeoutMs);
    socket.once("connect", () => finish({ reachable: true }));
    socket.once("timeout", () =>
      finish({ reachable: false, reason: `连接超时（${timeoutMs}ms）` }),
    );
    socket.once("error", (err: NodeJS.ErrnoException) => {
      const reason =
        err.code === "ECONNREFUSED"
          ? "连接被拒绝（该端口没有服务在监听）"
          : err.code === "EHOSTUNREACH" || err.code === "ENETUNREACH"
            ? "主机不可达"
            : err.code ?? err.message;
      finish({ reachable: false, reason });
    });
    socket.connect(port, host);
  });
}

/** 探测一个 baseUrl（http/https）；无法解析时视为可达（交给 SDK 自己报错） */
export async function probeEndpoint(
  baseUrl: string,
  timeoutMs = 1500,
): Promise<ProbeResult> {
  const endpoint = parseEndpoint(baseUrl);
  if (!endpoint) return { reachable: true };
  return probeTcp(endpoint.host, endpoint.port, timeoutMs);
}
