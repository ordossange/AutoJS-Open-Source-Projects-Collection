import { createCipheriv, createHash, randomBytes } from "crypto";
import { fetch as httpFetch } from "undici";

/**
 * 腾讯 iLink Bot API 客户端（个人微信）。
 *
 * 协议参考 hermes-agent 的 `plugins/platforms/weixin/adapter.py`：
 * - 长轮询 `ilink/bot/getupdates` 收消息，不需要公网 webhook；
 * - 每条回复必须回显该对端最近的 `context_token`；
 * - 登录是扫码：`get_bot_qrcode` → `get_qrcode_status` 轮询。
 *
 * 文本收发之外，出站图片（`sendImage`）走完整的 AES-128-ECB 加密 CDN 上传 + `image_item`
 * 消息流程（与官方 openclaw-weixin SDK 对齐）；入站媒体下载/解密尚未实现。
 */

export const ILINK_BASE_URL = "https://ilinkai.weixin.qq.com";
/** 微信媒体 CDN 基地址（图片等媒体加密上传 / 下载） */
export const CDN_BASE_URL = "https://novac2c.cdn.weixin.qq.com/c2c";
const APP_ID = "bot";
const CHANNEL_VERSION = "2.2.0";
/** (2 << 16) | (2 << 8) | 0 = 131584，与参考实现一致 */
const APP_CLIENT_VERSION = (2 << 16) | (2 << 8) | 0;

const API_TIMEOUT_MS = 15_000;
const LONG_POLL_TIMEOUT_MS = 35_000;
/**
 * `ilinkai.wechat.com` 前面的 EdgeOne 边缘节点会在 ~15s 切断还没返回的长轮询
 * （HTTP 524）。客户端 hold 必须明显低于该阈值：官方 issue #267 实测 35s 必 524，
 * 调到 10s 后 0×524、真实入站消息几秒内送达（2026-12-20 本地复现一致）。
 */
const LONG_POLL_TIMEOUT_WECHAT_COM_MS = 10_000;
const QR_TIMEOUT_MS = 35_000;

/** 按 baseUrl 选长轮询客户端超时：wechat.com 走 10s（低于边缘 15s 上限），其它走 35s */
export function longPollTimeoutFor(baseUrl: string): number {
  try {
    const host = new URL(baseUrl).hostname.toLowerCase();
    if (host === "ilinkai.wechat.com" || host.endsWith(".wechat.com")) {
      return LONG_POLL_TIMEOUT_WECHAT_COM_MS;
    }
  } catch {
    // 非法 URL 走默认值
  }
  return LONG_POLL_TIMEOUT_MS;
}

/** 请求超时（含长轮询正常到期）——与网络错误区分，长轮询超时不是故障 */
export class ILinkTimeoutError extends Error {
  constructor(message: string) {
    super(message);
    this.name = "ILinkTimeoutError";
  }
}

export type QrStatus =
  | "wait"
  | "scaned"
  | "scaned_but_redirect"
  | "expired"
  | "confirmed"
  | "unknown";

export interface QrStatusResult {
  status: QrStatus;
  redirectHost?: string;
  accountId?: string;
  token?: string;
  baseUrl?: string;
  userId?: string;
}

export interface WeixinMessage {
  fromUserId: string;
  toUserId?: string;
  msgType?: number;
  msgId?: string;
  contextToken?: string;
  text: string;
}

export interface GetUpdatesResult {
  msgs: WeixinMessage[];
  syncBuf: string;
  /** iLink 的业务错误码：`-14` 会话过期、`-2` 限频 */
  ret?: number;
  errcode?: number;
  errmsg?: string;
}

/** `X-WECHAT-UIN` 要的是「随机 uint32 的十进制字符串再 base64」，不是手机号 */
function randomUin(): string {
  const value = randomBytes(4).readUInt32BE(0);
  return Buffer.from(String(value), "utf8").toString("base64");
}

function headers(token: string | undefined, body?: string): Record<string, string> {
  const result: Record<string, string> = {
    "iLink-App-Id": APP_ID,
    "iLink-App-ClientVersion": String(APP_CLIENT_VERSION),
    "X-WECHAT-UIN": randomUin(),
  };
  if (body !== undefined) {
    result["Content-Type"] = "application/json";
    result["AuthorizationType"] = "ilink_bot_token";
    result["Content-Length"] = String(Buffer.byteLength(body, "utf8"));
  }
  if (token) result.Authorization = `Bearer ${token}`;
  return result;
}

async function requestJson<T>(
  method: "GET" | "POST",
  options: {
    baseUrl?: string;
    endpoint: string;
    token?: string;
    payload?: unknown;
    timeoutMs?: number;
  },
): Promise<T> {
  const base = (options.baseUrl ?? ILINK_BASE_URL).replace(/\/+$/, "");
  const body =
    options.payload === undefined
      ? undefined
      : JSON.stringify({
          ...(options.payload as Record<string, unknown>),
          base_info: { channel_version: CHANNEL_VERSION },
        });

  let response: Awaited<ReturnType<typeof httpFetch>>;
  try {
    response = await httpFetch(`${base}/${options.endpoint}`, {
      method,
      headers: headers(options.token, body),
      ...(body === undefined ? {} : { body }),
      signal: AbortSignal.timeout(options.timeoutMs ?? API_TIMEOUT_MS),
    });
  } catch (err) {
    const name = err instanceof Error ? err.name : "";
    if (name === "TimeoutError" || name === "AbortError") {
      throw new ILinkTimeoutError(
        `iLink ${options.endpoint} 超时（${options.timeoutMs ?? API_TIMEOUT_MS}ms）`,
      );
    }
    throw err;
  }

  const raw = await response.text();
  if (!response.ok) {
    throw new Error(
      `iLink ${method} ${options.endpoint} HTTP ${response.status}：${raw.slice(0, 200)}`,
    );
  }
  try {
    return JSON.parse(raw) as T;
  } catch {
    throw new Error(`iLink 返回的不是 JSON：${raw.slice(0, 200)}`);
  }
}

/** 取登录二维码：返回扫码用的 URL（微信要扫的是 `qrcode_img_content`，不是裸 token） */
export async function fetchQrCode(
  botType = "3",
): Promise<{ qrcode: string; url: string }> {
  const data = await requestJson<{ qrcode?: string; qrcode_img_content?: string }>(
    "GET",
    { endpoint: `ilink/bot/get_bot_qrcode?bot_type=${encodeURIComponent(botType)}`, timeoutMs: QR_TIMEOUT_MS },
  );
  return {
    qrcode: String(data.qrcode ?? ""),
    url: String(data.qrcode_img_content ?? ""),
  };
}

export async function fetchQrStatus(
  qrcode: string,
  baseUrl = ILINK_BASE_URL,
): Promise<QrStatusResult> {
  const data = await requestJson<Record<string, unknown>>("GET", {
    baseUrl,
    endpoint: `ilink/bot/get_qrcode_status?qrcode=${encodeURIComponent(qrcode)}`,
    timeoutMs: QR_TIMEOUT_MS,
  });
  const status = String(data.status ?? "wait") as QrStatus;
  return {
    status: status === "wait" ||
      status === "scaned" ||
      status === "scaned_but_redirect" ||
      status === "expired" ||
      status === "confirmed"
      ? status
      : "unknown",
    redirectHost: data.redirect_host ? String(data.redirect_host) : undefined,
    accountId: data.ilink_bot_id ? String(data.ilink_bot_id) : undefined,
    token: data.bot_token ? String(data.bot_token) : undefined,
    baseUrl: data.baseurl ? String(data.baseurl) : undefined,
    userId: data.ilink_user_id ? String(data.ilink_user_id) : undefined,
  };
}

/** 从一条 update 里取出纯文本（只认 type=1 的 text_item） */
function extractText(item: Record<string, unknown>): string {
  const list = item.item_list;
  if (!Array.isArray(list)) return "";
  const parts: string[] = [];
  for (const entry of list) {
    const raw = (entry ?? {}) as Record<string, unknown>;
    if (Number(raw.type) !== 1) continue;
    const textItem = (raw.text_item ?? {}) as { text?: unknown };
    if (typeof textItem.text === "string" && textItem.text.trim()) {
      parts.push(textItem.text);
    }
  }
  return parts.join("\n").trim();
}

export async function getUpdates(options: {
  baseUrl: string;
  token: string;
  syncBuf: string;
}): Promise<GetUpdatesResult> {
  let data: {
    ret?: number;
    errcode?: number;
    errmsg?: string;
    msgs?: Array<Record<string, unknown>>;
    get_updates_buf?: string;
  };
  try {
    data = await requestJson<{
      ret?: number;
      errcode?: number;
      errmsg?: string;
      msgs?: Array<Record<string, unknown>>;
      get_updates_buf?: string;
    }>("POST", {
      baseUrl: options.baseUrl,
      endpoint: "ilink/bot/getupdates",
      token: options.token,
      payload: { get_updates_buf: options.syncBuf },
      // 长轮询：服务端没消息时会挂住，超时是**正常**情况（官方 SDK 也是返回空响应）
      timeoutMs: longPollTimeoutFor(options.baseUrl),
    });
  } catch (err) {
    if (err instanceof ILinkTimeoutError) {
      // 超时 = 这段时间没有新消息：保留游标、返回空结果继续下一轮，不能当故障计入
      // channel 的 errors/retry 退避；wechat.com 边缘 15s 的 524 也正因客户端 10s
      // 先于边缘返回而被避开（2026-12-20）。
      return { msgs: [], syncBuf: options.syncBuf, ret: 0 };
    }
    throw err;
  }

  const msgs: WeixinMessage[] = [];
  for (const raw of data.msgs ?? []) {
    const message = (raw ?? {}) as Record<string, unknown>;
    const text = extractText(message);
    const fromUserId = String(message.from_user_id ?? "");
    if (!fromUserId || !text) continue;
    msgs.push({
      fromUserId,
      toUserId: message.to_user_id ? String(message.to_user_id) : undefined,
      msgType: typeof message.msg_type === "number" ? message.msg_type : undefined,
      msgId: message.msg_id ? String(message.msg_id) : undefined,
      contextToken: message.context_token ? String(message.context_token) : undefined,
      text,
    });
  }

  return {
    msgs,
    syncBuf: typeof data.get_updates_buf === "string" ? data.get_updates_buf : options.syncBuf,
    ret: data.ret,
    errcode: data.errcode,
    errmsg: data.errmsg,
  };
}

/**
 * iLink 的写接口经常以 HTTP 200 + `ret/errcode` 业务码返回失败
 * （限频、会话不新鲜等）。只检查 HTTP status 会把失败当成功 ——
 * 表现就是 gateway 日志写「已送达」，用户微信里却没有消息。
 */
export function assertSendOk(data: {
  ret?: number;
  errcode?: number;
  errmsg?: string;
}): void {
  const ret = typeof data.ret === "number" ? data.ret : 0;
  const errcode = typeof data.errcode === "number" ? data.errcode : 0;
  if (ret === 0 && errcode === 0) return;
  throw new Error(
    `iLink sendmessage 失败（ret=${ret} errcode=${errcode}）：${data.errmsg ?? "无错误信息"}`,
  );
}

/** 发文本；`-2 unknown error` 这类陈旧会话会让 iLink 拒绝，去掉 context_token 再试一次 */
export async function sendText(options: {
  baseUrl: string;
  token: string;
  to: string;
  text: string;
  contextToken?: string;
}): Promise<void> {
  const send = async (contextToken: string | undefined): Promise<void> => {
    const data = await requestJson<{
      ret?: number;
      errcode?: number;
      errmsg?: string;
    }>("POST", {
      baseUrl: options.baseUrl,
      endpoint: "ilink/bot/sendmessage",
      token: options.token,
      payload: {
        msg: {
          from_user_id: "",
          to_user_id: options.to,
          client_id: `${Date.now()}-${randomBytes(4).toString("hex")}`,
          message_type: 2,
          message_state: 2,
          item_list: [{ type: 1, text_item: { text: options.text } }],
          ...(contextToken ? { context_token: contextToken } : {}),
        },
      },
    });
    assertSendOk(data);
  };

  try {
    await send(options.contextToken);
  } catch (err) {
    if (!options.contextToken) throw err;
    // 会话不新鲜时 token 反而是障碍；参考实现同样「去 token 重试一次」
    await send(undefined);
  }
}

/**
 * 发送图片消息（iLink 出站媒体流程）。
 *
 * 协议链路（与官方 @tencent-weixin/openclaw-weixin 对齐）：
 * 1. `POST ilink/bot/getuploadurl` 申请上传地址（filekey / aeskey 随机 16 字节 hex）；
 * 2. AES-128-ECB + PKCS7 加密图片，POST 密文到 `upload_full_url`（或拼 upload_param）；
 * 3. 从 CDN 响应头 `x-encrypted-param` 取下载参数；
 * 4. `POST ilink/bot/sendmessage` 发 `type=2 image_item`。
 *
 * ⚠️ `image_item.media.aes_key` 必须是 **base64(hex 字符串)**（44 字符），
 * 不是 base64(原始 16 字节)；发错形态时服务端照收、手机只显示灰框。
 */
export async function sendImage(options: {
  baseUrl: string;
  token: string;
  to: string;
  image: Buffer;
  contextToken?: string;
}): Promise<void> {
  const plaintext = options.image;
  if (!plaintext || plaintext.length === 0) throw new Error("图片内容为空");
  const rawsize = plaintext.length;
  const rawfilemd5 = createHash("md5")
    .update(plaintext as unknown as Uint8Array)
    .digest("hex");
  const filesize = Math.ceil((rawsize + 1) / 16) * 16;
  const filekey = randomBytes(16).toString("hex");
  const aeskey = randomBytes(16);
  const aeskeyHex = aeskey.toString("hex");

  const uploadResp = await requestJson<{
    ret?: number;
    errcode?: number;
    errmsg?: string;
    upload_full_url?: string;
    upload_param?: string;
  }>("POST", {
    baseUrl: options.baseUrl,
    endpoint: "ilink/bot/getuploadurl",
    token: options.token,
    payload: {
      filekey,
      media_type: 1,
      to_user_id: options.to,
      rawsize,
      rawfilemd5,
      filesize,
      no_need_thumb: true,
      aeskey: aeskeyHex,
    },
  });
  const uploadRet = typeof uploadResp.ret === "number" ? uploadResp.ret : 0;
  const uploadErrcode = typeof uploadResp.errcode === "number" ? uploadResp.errcode : 0;
  if (uploadRet !== 0 || uploadErrcode !== 0) {
    throw new Error(
      `iLink getuploadurl 失败（ret=${uploadRet} errcode=${uploadErrcode}）：${uploadResp.errmsg ?? "无错误信息"}`,
    );
  }
  const fullUrl = typeof uploadResp.upload_full_url === "string" ? uploadResp.upload_full_url.trim() : "";
  const uploadParam = typeof uploadResp.upload_param === "string" ? uploadResp.upload_param.trim() : "";
  const uploadUrl =
    fullUrl ||
    (uploadParam
      ? `${CDN_BASE_URL}/upload?encrypted_query_param=${encodeURIComponent(uploadParam)}&filekey=${encodeURIComponent(filekey)}`
      : "");
  if (!uploadUrl) throw new Error("iLink getuploadurl 未返回上传地址");

  // AES-128-ECB + PKCS7（Node 默认自动填充），ECB 无 IV
  const cipher = createCipheriv("aes-128-ecb", aeskey as unknown as Uint8Array, null);
  const ciphertext = Buffer.concat([
    cipher.update(plaintext as unknown as Uint8Array),
    cipher.final(),
  ] as unknown as Uint8Array[]);

  let encryptedQueryParam = "";
  let lastError: unknown;
  for (let attempt = 1; attempt <= 3; attempt += 1) {
    try {
      const res = await httpFetch(uploadUrl, {
        method: "POST",
        headers: { "Content-Type": "application/octet-stream" },
        body: new Uint8Array(ciphertext),
        signal: AbortSignal.timeout(API_TIMEOUT_MS),
      });
      if (res.status >= 400 && res.status < 500) {
        const detail = res.headers.get("x-error-message") ?? (await res.text());
        throw new Error(`CDN 上传客户端错误 ${res.status}：${detail}`);
      }
      if (res.status !== 200) {
        const detail = res.headers.get("x-error-message") ?? `HTTP ${res.status}`;
        throw new Error(`CDN 上传服务端错误：${detail}`);
      }
      encryptedQueryParam = res.headers.get("x-encrypted-param") ?? "";
      if (!encryptedQueryParam) throw new Error("CDN 上传响应缺少 x-encrypted-param");
      lastError = undefined;
      break;
    } catch (err) {
      lastError = err;
      if (err instanceof Error && err.message.includes("客户端错误")) throw err;
      if (attempt === 3) break;
    }
  }
  if (!encryptedQueryParam) {
    throw lastError instanceof Error ? lastError : new Error("CDN 上传失败");
  }

  const send = async (contextToken: string | undefined): Promise<void> => {
    const data = await requestJson<{ ret?: number; errcode?: number; errmsg?: string }>("POST", {
      baseUrl: options.baseUrl,
      endpoint: "ilink/bot/sendmessage",
      token: options.token,
      payload: {
        msg: {
          from_user_id: "",
          to_user_id: options.to,
          client_id: `img-${Date.now()}-${randomBytes(4).toString("hex")}`,
          message_type: 2,
          message_state: 2,
          item_list: [
            {
              type: 2,
              image_item: {
                media: {
                  encrypt_query_param: encryptedQueryParam,
                  // 微信客户端要求 base64(hex 字符串字节)，不是 base64(原始 16 字节)
                  aes_key: Buffer.from(aeskeyHex, "utf8").toString("base64"),
                  encrypt_type: 1,
                },
                mid_size: ciphertext.length,
              },
            },
          ],
          ...(contextToken ? { context_token: contextToken } : {}),
        },
      },
    });
    assertSendOk(data);
  };
  try {
    await send(options.contextToken);
  } catch (err) {
    if (!options.contextToken) throw err;
    await send(undefined);
  }
}

export async function sendTyping(options: {
  baseUrl: string;
  token: string;
  to: string;
  contextToken?: string;
  /** 1 = 开始，2 = 结束 */
  status?: 1 | 2;
}): Promise<{ ok: boolean; error?: string }> {
  try {
    await requestJson("POST", {
      baseUrl: options.baseUrl,
      endpoint: "ilink/bot/sendtyping",
      token: options.token,
      payload: {
        ilink_user_id: options.to,
        typing_status: options.status ?? 1,
        ...(options.contextToken ? { context_token: options.contextToken } : {}),
      },
      timeoutMs: 8_000,
    });
    return { ok: true };
  } catch (err) {
    // 打字状态是锦上添花，失败不影响收发；但要把原因交给调用方，
    // 它据此决定「改用一条占位消息」而不是让手机端一片空白
    return { ok: false, error: err instanceof Error ? err.message : String(err) };
  }
}
