import type {
  OutboundKind,
  OutboundMedia,
  Outbox,
  OutboxSendResult,
} from "./outbox";

/**
 * gateway 出站媒体发送工具。
 *
 * 微信频道 `/new` 需要「先发文字说明、再发二维码图片」；后续其它 gateway 功能
 * （通知、巡检附图片等）也可以直接复用这里，不必各自处理 outbox / CDN 细节：
 * - 有 outbox 时按顺序入队（文字 → 图片），享受统一的重试、退避、配额与持久化；
 * - 无 outbox（例如启动早期或测试）时退回直发通道。
 */

/** 图片输入：原始字节（Buffer/Uint8Array）或已有 base64 数据或 OutboundMedia */
export type GatewayImageInput =
  | { mime?: string; buffer: Buffer | Uint8Array }
  | { mime?: string; base64: string }
  | OutboundMedia;

/** 转成 outbox 持久化格式（base64）；默认 MIME 为 image/png */
export function toOutboundMedia(input: GatewayImageInput): OutboundMedia {
  const mime = (input.mime ?? "image/png").trim() || "image/png";
  if ("buffer" in input) {
    return {
      mime,
      data: Buffer.from(Array.from(input.buffer as unknown as Uint8Array)).toString("base64"),
    };
  }
  if ("base64" in input) {
    return { mime, data: input.base64 };
  }
  return { mime, data: input.data };
}

export interface GatewayMediaSendOptions {
  kind?: OutboundKind;
  accountId?: string;
  /** 图片消息在队列里的占位文案（用于日志/警告，默认「图片」） */
  label?: string;
}

export interface GatewayMediaSendResult {
  ok: boolean;
  error?: string;
  /** true = 已入队由 outbox 投递；false = 无 outbox 时的直接发送 */
  queued?: boolean;
}

export interface GatewayMediaPayload {
  text?: string;
  image?: GatewayImageInput;
}

export interface GatewayMediaSender {
  /** 给微信对端发送文本与/或图片（有 outbox 时文字在前、图片在后按序入队） */
  send: (
    peer: string | undefined,
    payload: GatewayMediaPayload,
    options?: GatewayMediaSendOptions,
  ) => Promise<GatewayMediaSendResult>;
  /** 发送图片的便捷入口（可同时带一段文字说明） */
  sendImage: (
    peer: string | undefined,
    image: GatewayImageInput,
    options?: GatewayMediaSendOptions & { text?: string },
  ) => Promise<GatewayMediaSendResult>;
}

function normalizeResult(raw: OutboxSendResult): GatewayMediaSendResult {
  if (typeof raw === "boolean") return { ok: raw };
  return { ok: raw.ok, error: raw.error };
}

export interface GatewayMediaDeps {
  /** 运行时注入的 outbox（启动早期可能尚未创建） */
  getOutbox: () => Outbox | null;
  /** 无 outbox 时的直发文本出口（与 `sendViaWeixin` 对齐） */
  sendTextDirect?: (
    peer: string,
    text: string,
    accountId?: string,
  ) => Promise<OutboxSendResult>;
  /** 无 outbox 时的直发图片出口（与 `sendViaWeixinImage` 对齐） */
  sendImageDirect: (
    peer: string,
    media: OutboundMedia,
    accountId?: string,
  ) => Promise<OutboxSendResult>;
  log?: (message: string) => void;
}

export function createGatewayMediaSender(deps: GatewayMediaDeps): GatewayMediaSender {
  const send: GatewayMediaSender["send"] = async (peer, payload, options = {}) => {
    const text = (payload.text ?? "").trim();
    const media = payload.image ? toOutboundMedia(payload.image) : undefined;
    if (!text && !media) return { ok: false, error: "没有可发送的内容" };
    if (media && !media.data) return { ok: false, error: "图片内容为空" };
    const kind = options.kind ?? "reply";
    const outbox = deps.getOutbox();
    if (outbox) {
      if (text) outbox.enqueue({ text, kind, peer, accountId: options.accountId });
      if (media) {
        outbox.enqueue({
          text: options.label ?? "图片",
          kind,
          peer,
          accountId: options.accountId,
          media,
        });
      }
      return { ok: true, queued: true };
    }

    if (!peer) return { ok: false, error: "出站队列未就绪且未指定目标对端" };
    if (text) {
      if (!deps.sendTextDirect) return { ok: false, error: "通道不支持直接发送文本" };
      const result = normalizeResult(
        await deps.sendTextDirect(peer, text, options.accountId),
      );
      if (!result.ok) return result;
    }
    if (media) {
      const result = normalizeResult(
        await deps.sendImageDirect(peer, media, options.accountId),
      );
      if (!result.ok) return result;
    }
    return { ok: true, queued: false };
  };

  return {
    send,
    sendImage: (peer, image, options = {}) =>
      send(peer, { text: options.text, image }, options),
  };
}
