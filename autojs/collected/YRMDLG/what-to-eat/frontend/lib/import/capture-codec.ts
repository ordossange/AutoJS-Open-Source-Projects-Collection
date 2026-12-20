import { captureEnvelopeV1Schema } from '@/lib/domain/schemas';
import type { CaptureEnvelopeV1 } from '@/lib/domain/types';

export const CAPTURE_CODE_PREFIX = 'wte1.';
export const CAPTURE_IMPORT_KEY = 'import=';
export const CAPTURE_IMPORT_URL = 'https://what-to-eat-zeta-ten.vercel.app/';
export const MAX_CAPTURE_IMPORT_URL_LENGTH = 6_000;

export class CaptureCodecError extends Error {
  constructor(message: string) {
    super(message);
    this.name = 'CaptureCodecError';
  }
}

export interface ImportLocationLike {
  href: string;
  hash: string;
}

export interface ImportHistoryLike {
  state: unknown;
  replaceState(data: unknown, unused: string, url?: string | URL | null): void;
}

function bytesToBase64Url(bytes: Uint8Array): string {
  let binary = '';
  for (let index = 0; index < bytes.length; index += 1) {
    binary += String.fromCharCode(bytes[index]);
  }
  return btoa(binary).replace(/\+/g, '-').replace(/\//g, '_').replace(/=+$/g, '');
}

function base64UrlToBytes(value: string): Uint8Array {
  if (!value || !/^[A-Za-z0-9_-]+$/.test(value) || value.length % 4 === 1) {
    throw new CaptureCodecError('采集码不是有效的 Base64URL');
  }

  const padding = '='.repeat((4 - (value.length % 4)) % 4);
  let binary: string;
  try {
    binary = atob(value.replace(/-/g, '+').replace(/_/g, '/') + padding);
  } catch {
    throw new CaptureCodecError('采集码不是有效的 Base64URL');
  }

  const bytes = Uint8Array.from(binary, (character) => character.charCodeAt(0));
  if (bytesToBase64Url(bytes) !== value) {
    throw new CaptureCodecError('采集码不是规范的 Base64URL');
  }
  return bytes;
}

function parseEnvelope(value: unknown): CaptureEnvelopeV1 {
  const result = captureEnvelopeV1Schema.safeParse(value);
  if (result.success) return result.data;

  const detail = result.error.issues[0]?.message ?? '字段不符合协议';
  throw new CaptureCodecError(`采集数据无效：${detail}`);
}

export function encodeCaptureCode(value: CaptureEnvelopeV1): string {
  const envelope = parseEnvelope(value);
  const bytes = new TextEncoder().encode(JSON.stringify(envelope));
  return `${CAPTURE_CODE_PREFIX}${bytesToBase64Url(bytes)}`;
}

export function decodeCaptureCode(code: string): CaptureEnvelopeV1 {
  if (!code.startsWith(CAPTURE_CODE_PREFIX)) {
    throw new CaptureCodecError('采集协议版本不受支持');
  }

  const encoded = code.slice(CAPTURE_CODE_PREFIX.length);
  const bytes = base64UrlToBytes(encoded);
  let json: string;
  try {
    json = new TextDecoder('utf-8', { fatal: true }).decode(bytes);
  } catch {
    throw new CaptureCodecError('采集码包含无效的 UTF-8 内容');
  }

  let value: unknown;
  try {
    value = JSON.parse(json);
  } catch {
    throw new CaptureCodecError('采集码中的 JSON 无法解析');
  }
  return parseEnvelope(value);
}

export function buildCaptureImportUrl(
  value: CaptureEnvelopeV1,
  baseHref = CAPTURE_IMPORT_URL,
): string {
  const url = new URL(baseHref);
  url.hash = `${CAPTURE_IMPORT_KEY}${encodeCaptureCode(value)}`;
  const href = url.href;

  if (href.length > MAX_CAPTURE_IMPORT_URL_LENGTH) {
    throw new CaptureCodecError('采集数据过大，无法通过链接导入');
  }
  return href;
}

export function decodeCaptureImportUrl(href: string): CaptureEnvelopeV1 {
  if (href.length > MAX_CAPTURE_IMPORT_URL_LENGTH) {
    throw new CaptureCodecError('采集链接超过 6000 个字符');
  }

  let url: URL;
  try {
    url = new URL(href);
  } catch {
    throw new CaptureCodecError('采集链接格式无效');
  }
  const match = url.hash.match(/^#import=(wte1\.[A-Za-z0-9_-]+)$/);
  if (!match) {
    if (url.hash.startsWith('#import=') && !url.hash.startsWith('#import=wte1.')) {
      throw new CaptureCodecError('采集协议版本不受支持');
    }
    throw new CaptureCodecError('采集链接 Fragment 格式无效');
  }
  return decodeCaptureCode(match[1]);
}

export function snapshotAndClearImportUrl(
  location: ImportLocationLike,
  history: ImportHistoryLike,
): string | null {
  if (!location.hash.startsWith(`#${CAPTURE_IMPORT_KEY}`)) return null;

  const snapshot = location.href;
  const cleanUrl = new URL(snapshot);
  cleanUrl.hash = '';
  history.replaceState(history.state, '', `${cleanUrl.pathname}${cleanUrl.search}`);
  return snapshot;
}

export function consumeCaptureImportUrl(
  location: ImportLocationLike,
  history: ImportHistoryLike,
): CaptureEnvelopeV1 | null {
  const snapshot = snapshotAndClearImportUrl(location, history);
  return snapshot === null ? null : decodeCaptureImportUrl(snapshot);
}
