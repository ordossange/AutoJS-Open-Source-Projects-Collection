// src/shared/events/index.ts
var INPAGE_BRIDGE_EVENT = "auto-crypt:bridge";
var CONTENT_BRIDGE_SOURCE = "auto-crypt:injected";
var CONTENT_COMMAND_SOURCE = "auto-crypt:content";

// src/shared/utils/index.ts
function getNativeJsonStringify() {
  const current = JSON.stringify;
  return current.__AUTO_CRYPT_ORIGINAL__ ?? current;
}
function isCryptoJsWordArray(value) {
  return Boolean(value) && typeof value === "object" && typeof value.sigBytes === "number" && Array.isArray(value.words) && value.words.every((w) => typeof w === "number");
}
function cryptoJsWordArrayToBytes(wa) {
  const bytes = [];
  for (let i = 0; i < wa.words.length; i++) {
    const w = wa.words[i] | 0;
    bytes.push(w >>> 24 & 255, w >>> 16 & 255, w >>> 8 & 255, w & 255);
  }
  return new Uint8Array(bytes.slice(0, Math.max(0, wa.sigBytes)));
}
function bytesToBase64(bytes) {
  try {
    let bin = "";
    for (let i = 0; i < bytes.length; i++) bin += String.fromCharCode(bytes[i]);
    return window.btoa(bin);
  } catch {
    return void 0;
  }
}
var nativeDateNow = Date.now.bind(Date);
function nowTs() {
  try {
    return nativeDateNow();
  } catch {
    return +new Date();
  }
}
function createId(prefix) {
  return `${prefix}_${nowTs()}_${Math.random().toString(36).slice(2, 10)}`;
}
function safePreview(value, max = 180) {
  try {
    if (typeof value === "string") return value.slice(0, max);
    if (ArrayBuffer.isView(value)) return formatBytePreview(new Uint8Array(value.buffer, value.byteOffset, value.byteLength), max);
    if (value instanceof Uint8Array) return formatBytePreview(value, max);
    if (value instanceof ArrayBuffer) return formatBytePreview(new Uint8Array(value), max);
    if (value instanceof Blob) return `[Blob ${value.type || "application/octet-stream"} ${value.size}]`.slice(0, max);
    return getNativeJsonStringify().call(JSON, value)?.slice(0, max) ?? String(value).slice(0, max);
  } catch {
    return String(value).slice(0, max);
  }
}
function detectEncodingHint(input) {
  if (!input) return "unknown";
  if (input.startsWith("{") && input.endsWith("}") || input.startsWith("[") && input.endsWith("]")) return "json";
  if (/^[A-Fa-f0-9]+$/.test(input) && input.length >= 16 && input.length % 2 === 0) return "hex";
  if (/^[A-Za-z0-9+/=]+$/.test(input) && input.length >= 16) return "base64";
  if (/%[0-9A-Fa-f]{2}/.test(input)) return "url-encoded";
  return "plain";
}
function bytesToHex(bytes, limit = 24) {
  return Array.from(bytes.slice(0, limit)).map((b) => b.toString(16).padStart(2, "0")).join(" ");
}
function decodeUtf8Preview(bytes) {
  try {
    const decoded = new TextDecoder("utf-8", { fatal: false }).decode(bytes.slice(0, 256));
    const cleaned = decoded.replace(/[\u0000-\u0008\u000B\u000C\u000E-\u001F]/g, "").trim();
    if (!cleaned) return void 0;
    const mostlyText = cleaned.split("").filter((ch) => ch >= " " && ch <= "~").length >= Math.max(8, Math.floor(cleaned.length * 0.7));
    return mostlyText ? cleaned.slice(0, 120) : void 0;
  } catch {
    return void 0;
  }
}
function formatBytePreview(bytes, max = 180) {
  const hex = bytesToHex(bytes, 24);
  const text = decodeUtf8Preview(bytes);
  const preview = text ? `[hex ${hex}] [utf8 ${text}]` : `[hex ${hex}]`;
  return preview.slice(0, max);
}
function snapshotValue(value) {
  if (value === null) return { kind: "null", preview: "null" };
  let deepTrace = true;
  try {
    if (window.__AUTO_CRYPT_DEEP_TRACE__ === void 0) deepTrace = true;
    else deepTrace = Boolean(window.__AUTO_CRYPT_DEEP_TRACE__);
  } catch {
    deepTrace = true;
  }
  if (isCryptoJsWordArray(value)) {
    const bytes = cryptoJsWordArrayToBytes(value);
    const fullB64 = deepTrace ? bytesToBase64(bytes) : void 0;
    const hexPrefix = Array.from(bytes.slice(0, 16)).map((b) => b.toString(16).padStart(2, "0")).join("");
    return {
      kind: "bytes",
      preview: `[CryptoJS WordArray sigBytes=${value.sigBytes} hexPrefix=${hexPrefix}]`,
      length: bytes.byteLength,
      entropyHint: bytes.byteLength > 128 ? "high" : bytes.byteLength > 32 ? "medium" : "low",
      encodingHint: "unknown",
      full: fullB64,
      fullEncoding: fullB64 ? "base64" : void 0,
      truncated: false
    };
  }
  if (typeof value === "string") {
    const full = value;
    const isTruncated = full.length > 180;
    return {
      kind: "string",
      preview: full.slice(0, 180),
      length: full.length,
      entropyHint: full.length > 64 ? "high" : full.length > 24 ? "medium" : "low",
      encodingHint: detectEncodingHint(full),
      full: deepTrace ? full : void 0,
      fullEncoding: deepTrace ? "plain" : void 0,
      truncated: isTruncated
    };
  }
  if (typeof value === "number") return { kind: "number", preview: String(value) };
  if (typeof value === "boolean") return { kind: "boolean", preview: String(value) };
  if (ArrayBuffer.isView(value)) {
    const bytes = new Uint8Array(value.buffer, value.byteOffset, value.byteLength);
    const utf8 = decodeUtf8Preview(bytes);
    const fullB64 = deepTrace ? bytesToBase64(bytes) : void 0;
    return {
      kind: "bytes",
      preview: formatBytePreview(bytes),
      length: value.byteLength,
      entropyHint: value.byteLength > 128 ? "high" : value.byteLength > 32 ? "medium" : "low",
      encodingHint: utf8 ? detectEncodingHint(utf8) : "unknown",
      full: fullB64,
      fullEncoding: fullB64 ? "base64" : void 0,
      truncated: false
    };
  }
  if (value instanceof Uint8Array) {
    const utf8 = decodeUtf8Preview(value);
    const fullB64 = deepTrace ? bytesToBase64(value) : void 0;
    return {
      kind: "bytes",
      preview: formatBytePreview(value),
      length: value.byteLength,
      entropyHint: value.byteLength > 128 ? "high" : value.byteLength > 32 ? "medium" : "low",
      encodingHint: utf8 ? detectEncodingHint(utf8) : "unknown",
      full: fullB64,
      fullEncoding: fullB64 ? "base64" : void 0,
      truncated: false
    };
  }
  if (value instanceof ArrayBuffer) {
    const bytes = new Uint8Array(value);
    const utf8 = decodeUtf8Preview(bytes);
    const fullB64 = deepTrace ? bytesToBase64(bytes) : void 0;
    return {
      kind: "bytes",
      preview: formatBytePreview(bytes),
      length: value.byteLength,
      entropyHint: value.byteLength > 128 ? "high" : value.byteLength > 32 ? "medium" : "low",
      encodingHint: utf8 ? detectEncodingHint(utf8) : "unknown",
      full: fullB64,
      fullEncoding: fullB64 ? "base64" : void 0,
      truncated: false
    };
  }
  if (value instanceof Blob) {
    return {
      kind: "object",
      preview: `[Blob ${value.type || "application/octet-stream"} ${value.size}]`,
      length: value.size,
      encodingHint: value.type.includes("json") ? "json" : value.type.includes("x-www-form-urlencoded") ? "url-encoded" : "unknown"
    };
  }
  if (Array.isArray(value)) {
    return {
      kind: "array",
      preview: safePreview(value),
      length: value.length,
      encodingHint: "unknown"
    };
  }
  if (typeof value === "object") {
    return {
      kind: "object",
      preview: safePreview(value),
      encodingHint: "unknown"
    };
  }
  return {
    kind: "unknown",
    preview: safePreview(value),
    encodingHint: "unknown"
  };
}
function detectBodyKind(body) {
  if (typeof body === "string") {
    const hint = detectEncodingHint(body);
    if (hint === "json") return "json";
    if (hint === "url-encoded") return "form-urlencoded";
    return "text";
  }
  if (body instanceof URLSearchParams) return "form-urlencoded";
  if (body instanceof FormData) return "form-data";
  if (ArrayBuffer.isView(body)) return "uint8array";
  if (body instanceof Uint8Array) return "uint8array";
  if (body instanceof ArrayBuffer) return "array-buffer";
  if (body instanceof Blob) return "blob";
  return "unknown";
}
function stackOrUndefined() {
  const stack = new Error().stack;
  return stack?.split("\n").slice(2, 8).join("\n");
}
function collectFieldHints(value, prefix = "") {
  if (value === null || value === void 0) return [];
  if (typeof value !== "object") return prefix ? [prefix] : [];
  if (value instanceof FormData || value instanceof URLSearchParams || value instanceof ArrayBuffer || value instanceof Uint8Array || ArrayBuffer.isView(value) || value instanceof Blob) return prefix ? [prefix] : [];
  if (Array.isArray(value)) return prefix ? [prefix] : [];
  const obj = value;
  const hints = [];
  for (const [key, child] of Object.entries(obj)) {
    const path = prefix ? `${prefix}.${key}` : key;
    hints.push(path);
    hints.push(...collectFieldHints(child, path));
  }
  return Array.from(new Set(hints)).slice(0, 40);
}

// src/collector/index.ts
var scope = {
  tabId: -1,
  frameId: window.top === window ? 0 : 1,
  url: location.href
};
var pendingRequestHintId;
var pendingRequestHintExpireTs = 0;
var RingBuffer = class {
  constructor(maxLength = 50) {
    this.maxLength = maxLength;
  }
  queue = [];
  push(item) {
    this.queue.push({ ...item, ts: nowTs() });
    if (this.queue.length > this.maxLength) this.queue.shift();
  }
  findLast(predicate) {
    for (let i = this.queue.length - 1; i >= 0; i--) {
      if (predicate(this.queue[i])) return this.queue[i];
    }
    return void 0;
  }
  getRaw() {
    return this.queue;
  }
};
var stringifyQ = new RingBuffer(50);
var cryptoQ = new RingBuffer(100);
function extractStringValue(snapshot) {
  if (!snapshot) return void 0;
  if (snapshot.kind === "string") return snapshot.full || snapshot.preview;
  if (snapshot.kind === "wordarray") return snapshot.full || snapshot.preview;
  return void 0;
}
function emitLinkChain(requestHintId, eventIds) {
  try {
    window.dispatchEvent(new CustomEvent("auto-crypt:bridge", {
      detail: {
        source: "auto-crypt:injected",
        event: {
          type: "link.chain",
          requestHintId,
          eventIds
        }
      }
    }));
  } catch {
  }
}
var requestHintStack = [];
function isSamplingBoostActive() {
  try {
    const flag = window.__AUTO_CRYPT_SAMPLING_BOOST__;
    if (!flag) return false;
    const expireTs = Number(window.__AUTO_CRYPT_SAMPLING_BOOST_EXPIRE_TS__ ?? 0);
    if (expireTs && nowTs() > expireTs) {
      window.__AUTO_CRYPT_SAMPLING_BOOST__ = false;
      window.__AUTO_CRYPT_SAMPLING_BOOST_EXPIRE_TS__ = 0;
      return false;
    }
    return true;
  } catch {
    return false;
  }
}
function getActiveRequestHintId() {
  return requestHintStack.length ? requestHintStack[requestHintStack.length - 1] : void 0;
}
function withRequestHint(hint, fn) {
  requestHintStack.push(hint);
  try {
    return fn();
  } finally {
    requestHintStack.pop();
  }
}
var xhrContextMap = /* @__PURE__ */ new WeakMap();
var requestContextMap = /* @__PURE__ */ new WeakMap();
function consumeRequestHintId() {
  const active = getActiveRequestHintId();
  if (active) return active;
  if (!pendingRequestHintId) return void 0;
  if (nowTs() > pendingRequestHintExpireTs) {
    pendingRequestHintId = void 0;
    return void 0;
  }
  return pendingRequestHintId;
}
function beginRequestHint() {
  if (pendingRequestHintId && nowTs() <= pendingRequestHintExpireTs) {
    return pendingRequestHintId;
  }
  pendingRequestHintId = createId("reqhint");
  pendingRequestHintExpireTs = nowTs() + 5e3;
  return pendingRequestHintId;
}
function clearRequestHintIfMatches(requestHintId) {
  if (requestHintId && pendingRequestHintId === requestHintId) {
    pendingRequestHintId = void 0;
    pendingRequestHintExpireTs = 0;
  }
}
function collectStringLikeHints(value) {
  if (typeof value === "string") {
    const trimmed = value.trim();
    if (!trimmed) return [];
    if (trimmed.startsWith("{") && trimmed.endsWith("}") || trimmed.startsWith("[") && trimmed.endsWith("]")) {
      try {
        return collectFieldHints(JSON.parse(trimmed));
      } catch {
        return [];
      }
    }
    if (trimmed.includes("=") && trimmed.includes("&")) {
      try {
        const params = new URLSearchParams(trimmed);
        return Array.from(params).map(([key]) => key).slice(0, 20);
      } catch {
        return [];
      }
    }
  }
  if (Array.isArray(value)) {
    const hints = [];
    for (const item of value) {
      hints.push(...collectStringLikeHints(item));
    }
    return Array.from(new Set(hints)).slice(0, 20);
  }
  return [];
}
function deriveFieldHints(hook, args, result) {
  if (hook === "formdata.append" || hook === "urlsearchparams" || hook === "urlsearchparams.append" || hook === "urlsearchparams.set") {
    const first = args[0];
    if (typeof first === "string" && first) return [first];
  }
  if (hook === "json.stringify") {
    const hints = collectFieldHints(args[0]);
    return hints.length ? hints : void 0;
  }
  if (hook === "textencoder.encode" || hook === "btoa" || hook === "atob") {
    const hints = collectStringLikeHints(args[0]);
    return hints.length ? hints : void 0;
  }
  if (hook === "uint8array.set") {
    const hints = args.flatMap((arg) => collectStringLikeHints(arg));
    return hints.length ? Array.from(new Set(hints)).slice(0, 20) : void 0;
  }
  if (hook.startsWith("dataview.set")) {
    const hints = args.flatMap((arg) => collectStringLikeHints(arg));
    return hints.length ? Array.from(new Set(hints)).slice(0, 20) : void 0;
  }
  if (hook === "object.defineProperty" || hook === "reflect.defineProperty") {
    const keyHints = typeof args[1] === "string" && args[1] ? [args[1]] : [];
    const descriptorHints = collectStringLikeHints(args[2]);
    const merged = Array.from(new Set([...keyHints, ...descriptorHints])).slice(0, 20);
    return merged.length ? merged : void 0;
  }
  if (hook === "crypto.subtle" || hook === "cryptojs.aes" || hook === "cryptojs.kdf" || hook === "cryptojs.enc.base64" || hook === "cryptojs.enc.hex") {
    const methodName = args[0];
    const sourceHints = args.slice(1).flatMap((arg) => collectStringLikeHints(arg));
    const resultHints = collectStringLikeHints(result);
    const methodHints = typeof methodName === "string" ? [methodName] : [];
    const merged = Array.from(new Set([...sourceHints, ...resultHints].filter((hint) => hint && !methodHints.includes(hint)))).slice(0, 20);
    return merged.length ? merged : void 0;
  }
  return void 0;
}
function createHookEvent(hook, phase, args, result, requestHintId) {
  const serializedArgs = hook === "json.stringify" ? isSamplingBoostActive() ? args.map((arg) => snapshotValue(arg)) : [{ kind: "object", preview: "[json.stringify input omitted]", encodingHint: "unknown" }] : args.map((arg) => snapshotValue(arg));
  const stringifyEntropyHint = result && typeof result === "string" ? result.length > 64 ? "high" : result.length > 24 ? "medium" : "low" : "low";
  const serializedResult = hook === "json.stringify" ? typeof result === "string" ? {
    kind: "string",
    preview: result.slice(0, 180),
    length: result.length,
    entropyHint: stringifyEntropyHint,
    encodingHint: "json"
  } : void 0 : result === void 0 ? void 0 : snapshotValue(result);
  return {
    id: createId("hook"),
    type: "hook.observed",
    ts: nowTs(),
    scope,
    hook,
    phase,
    args: serializedArgs,
    result: serializedResult,
    stack: stackOrUndefined(),
    requestHintId: requestHintId ?? consumeRequestHintId(),
    fieldHints: deriveFieldHints(hook, args, result)
  };
}
function extractBodyFields(body) {
  if (typeof body === "string") {
    return [{
      fieldPath: "$",
      original: snapshotValue(body),
      transformed: snapshotValue(body),
      suspiciousScore: 0,
      reasons: []
    }];
  }
  if (body instanceof URLSearchParams) {
    return Array.from(body).map(([key, value]) => ({
      fieldPath: key,
      original: snapshotValue(value),
      transformed: snapshotValue(value),
      suspiciousScore: 0,
      reasons: []
    }));
  }
  if (body instanceof FormData) {
    return Array.from(body).map(([key, value]) => ({
      fieldPath: key,
      original: snapshotValue(typeof value === "string" ? value : `[blob:${value.type}]`),
      transformed: snapshotValue(typeof value === "string" ? value : `[blob:${value.type}]`),
      suspiciousScore: 0,
      reasons: []
    }));
  }
  if (ArrayBuffer.isView(body)) {
    return [{
      fieldPath: "$bytes",
      original: snapshotValue(body),
      transformed: snapshotValue(body),
      suspiciousScore: 0,
      reasons: ["\u8BF7\u6C42\u4F53\u4E3A TypedArray/DataView \u5FEB\u7167"]
    }];
  }
  if (body instanceof Uint8Array) {
    return [{
      fieldPath: "$bytes",
      original: snapshotValue(body),
      transformed: snapshotValue(body),
      suspiciousScore: 0,
      reasons: ["\u8BF7\u6C42\u4F53\u4E3A Uint8Array \u5FEB\u7167"]
    }];
  }
  if (body instanceof ArrayBuffer) {
    return [{
      fieldPath: "$bytes",
      original: snapshotValue(body),
      transformed: snapshotValue(body),
      suspiciousScore: 0,
      reasons: ["\u8BF7\u6C42\u4F53\u4E3A ArrayBuffer \u5FEB\u7167"]
    }];
  }
  if (body instanceof Blob) {
    return [{
      fieldPath: "$blob",
      original: snapshotValue(body),
      transformed: snapshotValue(body),
      suspiciousScore: 0,
      reasons: ["\u8BF7\u6C42\u4F53\u4E3A Blob \u5143\u4FE1\u606F\u5FEB\u7167"]
    }];
  }
  if (body && typeof body === "object") {
    return Object.entries(body).map(([key, value]) => ({
      fieldPath: key,
      original: snapshotValue(value),
      transformed: snapshotValue(value),
      suspiciousScore: 0,
      reasons: []
    }));
  }
  return [];
}
function createRequestTrace(url, method, body, requestHintId, bodyKindOverride) {
  clearRequestHintIfMatches(requestHintId);
  if (requestHintId) {
    try {
      const bodyStr = typeof body === "string" ? body : body instanceof URLSearchParams ? body.toString() : body ? JSON.stringify(body) : "";
      if (bodyStr && bodyStr.length > 4) {
        const matchedEventIds = [];
        const queue = cryptoQ.getRaw();
        for (let i = queue.length - 1; i >= 0; i--) {
          const item = queue[i];
          if (item.ts > nowTs() - 1e4 && bodyStr.includes(item.ciphertext)) {
            if (!matchedEventIds.includes(item.eventId)) {
              matchedEventIds.push(item.eventId);
              item.ts = 0;
            }
          }
        }
        if (matchedEventIds.length > 0) {
          emitLinkChain(requestHintId, matchedEventIds);
        }
      }
    } catch (e) {
    }
  }
  return {
    id: createId("trace"),
    type: "request.observed",
    ts: nowTs(),
    scope,
    url,
    method,
    bodyKind: bodyKindOverride ?? detectBodyKind(body),
    bodyPreview: safePreview(body),
    bodyFields: extractBodyFields(body),
    stack: stackOrUndefined(),
    requestHintId
  };
}
function resolveRequestSourceMeta(input, init) {
  if (input instanceof Request) {
    const cached = requestContextMap.get(input);
    return {
      url: cached?.url ?? input.url,
      method: init?.method ?? cached?.method ?? input.method ?? "GET",
      body: init?.body ?? cached?.body
    };
  }
  if (typeof input === "string") {
    return {
      url: input,
      method: init?.method ?? "GET",
      body: init?.body
    };
  }
  if (input instanceof URL) {
    return {
      url: input.toString(),
      method: init?.method ?? "GET",
      body: init?.body
    };
  }
  const requestLike = input;
  return {
    url: requestLike.url,
    method: init?.method ?? requestLike.method ?? "GET",
    body: init?.body
  };
}
function resolveFetchMeta(input, init) {
  const meta = resolveRequestSourceMeta(input, init);
  return {
    url: meta.url,
    method: meta.method,
    body: meta.body
  };
}
function rememberRequestInstance(request, input, init) {
  const meta = resolveRequestSourceMeta(input, init);
  requestContextMap.set(request, {
    url: request.url || meta.url,
    method: request.method || meta.method,
    body: init?.body ?? meta.body
  });
}
function inheritRequestInstance(source, cloned) {
  const cached = requestContextMap.get(source);
  requestContextMap.set(cloned, {
    url: cached?.url ?? source.url,
    method: cached?.method ?? source.method ?? "GET",
    body: cached?.body
  });
}
function observeFetch(input, init) {
  const requestHintId = beginRequestHint();
  return withRequestHint(requestHintId, () => {
    const meta = resolveFetchMeta(input, init);
    const trace = createRequestTrace(meta.url, meta.method, meta.body, requestHintId);
    return [
      createHookEvent("fetch", "before", [input, init], void 0, requestHintId),
      trace
    ];
  });
}
function observeSendBeacon(url, data) {
  const requestHintId = beginRequestHint();
  return withRequestHint(requestHintId, () => {
    const trace = createRequestTrace(String(url), "POST", data ?? void 0, requestHintId, "send-beacon");
    return [
      createHookEvent("sendbeacon", "before", [url, data], void 0, requestHintId),
      trace
    ];
  });
}
function observeXhrOpen(xhr, method, url) {
  const requestHintId = beginRequestHint();
  xhrContextMap.set(xhr, { method, url, requestHintId });
  return createHookEvent("xhr.open", "before", [method, url], void 0, requestHintId);
}
function observeXhrSend(xhr, body) {
  const existing = xhrContextMap.get(xhr);
  const requestHintId = existing?.requestHintId ?? beginRequestHint();
  return withRequestHint(requestHintId, () => {
    const trace = createRequestTrace(existing?.url ?? location.href, existing?.method ?? "POST", body ?? void 0, requestHintId);
    return [
      createHookEvent("xhr.send", "before", [body], void 0, requestHintId),
      trace
    ];
  });
}
function observeTransformation(hook, args, result) {
  const ev = createHookEvent(hook, "after", args, result);
  try {
    if (hook === "json.stringify" || hook === "formdata.append" || hook === "urlsearchparams.append" || hook === "urlsearchparams.set") {
      const val = hook === "json.stringify" ? result : args[1];
      if (typeof val === "string" && val.length > 4) {
        stringifyQ.push({ valStr: val, fieldHints: ev.fieldHints || [] });
      }
    }
    if (hook.startsWith("cryptojs.") || hook === "crypto.subtle" || hook.startsWith("rsa.") || hook.startsWith("sm.")) {
      const plaintextSnapshot = ev.args.find((a) => a && a.kind === "string");
      const plaintext = plaintextSnapshot ? plaintextSnapshot.full || plaintextSnapshot.preview : void 0;
      if (plaintext && plaintext.length > 4 && (!ev.fieldHints || ev.fieldHints.length === 0)) {
        const match = stringifyQ.findLast((item) => item.valStr.includes(plaintext) || plaintext.includes(item.valStr));
        if (match && match.fieldHints.length > 0) {
          ev.fieldHints = [...match.fieldHints];
        }
      }
      const ciphertext = extractStringValue(ev.result);
      if (ciphertext && ciphertext.length > 4) {
        cryptoQ.push({ ciphertext, eventId: ev.id });
      }
    }
  } catch (err) {
  }
  return ev;
}
var inPropertyDefinitionObserve = false;
function safeReadOwn(value, key) {
  try {
    return value?.[key];
  } catch {
    return void 0;
  }
}
function safeHasOwn(value, key) {
  try {
    return Object.prototype.hasOwnProperty.call(value, key);
  } catch {
    return false;
  }
}
function safePropertyKeyPreview(property) {
  try {
    if (typeof property === "string") return property;
    if (typeof property === "symbol") return property.description ? `Symbol(${property.description})` : "Symbol()";
    return `[property:${safePreview(property, 60)}]`;
  } catch {
    return "[property:unserializable]";
  }
}
function summarizeDefinePropertyTarget(target) {
  try {
    if (target === null) return { kind: "null" };
    const targetType = typeof target;
    if (targetType !== "object" && targetType !== "function") {
      return { kind: targetType, preview: safePreview(target, 60) };
    }
    let tag = "unknown";
    try {
      tag = Object.prototype.toString.call(target);
    } catch {
    }
    let ctorName;
    try {
      ctorName = typeof target?.constructor?.name === "string" ? target.constructor.name : void 0;
    } catch {
      ctorName = void 0;
    }
    return {
      kind: targetType,
      tag,
      ctorName
    };
  } catch {
    return { kind: "unknown" };
  }
}
var summarizeDescriptor = function(descriptor) {
  try {
    if (!descriptor || typeof descriptor !== "object") return { kind: "missing" };
    const getter = safeReadOwn(descriptor, "get");
    const setter = safeReadOwn(descriptor, "set");
    const hasValue = safeHasOwn(descriptor, "value");
    const value = hasValue ? safeReadOwn(descriptor, "value") : void 0;
    return {
      configurable: safeReadOwn(descriptor, "configurable") === void 0 ? void 0 : Boolean(safeReadOwn(descriptor, "configurable")),
      enumerable: safeReadOwn(descriptor, "enumerable") === void 0 ? void 0 : Boolean(safeReadOwn(descriptor, "enumerable")),
      writable: safeReadOwn(descriptor, "writable") === void 0 ? void 0 : Boolean(safeReadOwn(descriptor, "writable")),
      hasGetter: typeof getter === "function",
      getterName: typeof getter === "function" ? getter.name || "anonymous" : void 0,
      hasSetter: typeof setter === "function",
      setterName: typeof setter === "function" ? setter.name || "anonymous" : void 0,
      valuePreview: !hasValue || value === void 0 ? void 0 : safePreview(typeof value === "function" ? `[Function ${value.name || "anonymous"}]` : value, 120)
    };
  } catch {
    return { kind: "error" };
  }
}
function shouldObserveDefinedProperty(property) {
  try {
    if (typeof property === "symbol") return false;
    if (typeof property !== "string") return true;
    const key = property;
    return Boolean(key) && !key.startsWith("__AUTO_CRYPT_");
  } catch {
    return false;
  }
}
var emitPropertyDefinition = function(hook, target, property, descriptor, result) {
  if (inPropertyDefinitionObserve || !shouldObserveDefinedProperty(property)) return;
  try {
    inPropertyDefinitionObserve = true;
    const propertyKey = safePropertyKeyPreview(property);
    const descriptorSummary = summarizeDescriptor(descriptor);
    const targetSummary = summarizeDefinePropertyTarget(target);
    emit(observeTransformation(hook, [propertyKey, descriptorSummary, targetSummary], result));
  } finally {
    inPropertyDefinitionObserve = false;
  }
}
var summarizePropertyDescriptor = function(descriptor) {
  try {
    if (!descriptor || typeof descriptor !== "object") return descriptor;
    return {
      configurable: Boolean(descriptor.configurable),
      enumerable: Boolean(descriptor.enumerable),
      writable: "writable" in descriptor ? Boolean(descriptor.writable) : void 0,
      hasValue: Object.prototype.hasOwnProperty.call(descriptor, "value"),
      hasGetter: typeof descriptor.get === "function",
      hasSetter: typeof descriptor.set === "function",
      valuePreview: Object.prototype.hasOwnProperty.call(descriptor, "value") ? snapshotValue(descriptor.value) : void 0,
      getterName: typeof descriptor.get === "function" ? descriptor.get.name || "anonymous" : void 0,
      setterName: typeof descriptor.set === "function" ? descriptor.set.name || "anonymous" : void 0
    };
  } catch {
    return { preview: safePreview(descriptor) };
  }
}

// src/injected/webpack-hook.ts
function safeGet(obj, key) {
  try {
    return obj ? obj[key] : void 0;
  } catch {
    return void 0;
  }
}
function looksLikeCryptoJS(obj) {
  try {
    if (!obj || typeof obj !== "object" && typeof obj !== "function") return false;
    const AES = safeGet(obj, "AES");
    if (AES && typeof safeGet(AES, "encrypt") === "function") return true;
    const enc = safeGet(obj, "enc");
    const Utf8 = enc ? safeGet(enc, "Utf8") : void 0;
    if (Utf8 && typeof safeGet(Utf8, "parse") === "function") return true;
    for (const k of ["MD5", "SHA1", "SHA256", "SHA512", "HmacSHA256", "PBKDF2"]) {
      if (typeof safeGet(obj, k) === "function") return true;
    }
    const algo = safeGet(obj, "algo");
    if (algo && (safeGet(algo, "AES") || safeGet(algo, "SHA1") || safeGet(algo, "SHA256"))) return true;
    return false;
  } catch {
    return false;
  }
}
function pickCryptoJSFromExports(exportsObj) {
  try {
    if (!exportsObj) return {};
    if (looksLikeCryptoJS(exportsObj)) return { inst: exportsObj, label: "exports" };
    for (const [k, label] of [
      ["default", "exports.default"],
      ["a", "exports.a"],
      ["CryptoJS", "exports.CryptoJS"],
      ["Crypto", "exports.Crypto"],
      ["__esModule", "exports.__esModule"]
    ]) {
      if (k === "__esModule") continue;
      const v = safeGet(exportsObj, k);
      if (looksLikeCryptoJS(v)) return { inst: v, label };
    }
    if (typeof exportsObj === "object") {
      const keys = Object.keys(exportsObj);
      const max = Math.min(keys.length, 16);
      for (let i = 0; i < max; i++) {
        const k = keys[i];
        const v = safeGet(exportsObj, k);
        if (looksLikeCryptoJS(v)) return { inst: v, label: `exports.${k}` };
      }
    }
    return {};
  } catch {
    return {};
  }
}
function extractModulesObject(payload) {
  try {
    if (Array.isArray(payload)) {
      const maybeModules = payload[1];
      if (maybeModules && typeof maybeModules === "object") return maybeModules;
      for (let i = 0; i < Math.min(payload.length, 4); i++) {
        const v = payload[i];
        if (v && typeof v === "object" && !Array.isArray(v)) {
          const keys = Object.keys(v);
          if (keys.length && typeof safeGet(v, keys[0]) === "function") return v;
        }
      }
    }
    const modules = safeGet(payload, "modules");
    if (modules && typeof modules === "object") return modules;
    return void 0;
  } catch {
    return void 0;
  }
}
function patchWebpackJsonp(onCryptoCandidate) {
  try {
    let wrapPayloadModules2 = function(payload) {
      const modulesObj = extractModulesObject(payload);
      if (!modulesObj || typeof modulesObj !== "object") return;
      try {
        const ids = Object.keys(modulesObj);
        for (let i = 0; i < ids.length; i++) {
          const id = ids[i];
          const factory = safeGet(modulesObj, id);
          if (typeof factory !== "function") continue;
          if (factory.__AUTO_CRYPT_FACTORY_WRAPPED__) continue;
          const wrapped = function autoCryptWebpackFactoryWrapper(module, exports, __webpack_require__) {
            let ret;
            try {
              ret = factory.apply(this, arguments);
            } finally {
              try {
                maybeCaptureWebpackRequire(__webpack_require__, onCryptoCandidate);
                const modExports = module && typeof module === "object" ? safeGet(module, "exports") : void 0;
                const exp = modExports !== void 0 ? modExports : exports;
                const picked = pickCryptoJSFromExports(exp);
                if (picked?.inst) {
                  onCryptoCandidate(picked.inst, `webpackJsonp[module:${id}]/${picked.label ?? "exports"}`);
                }
              } catch (e) {
                console.warn("[auto_crypt] webpackJsonp module export scan failed", e);
              }
            }
            return ret;
          };
          wrapped.__AUTO_CRYPT_FACTORY_WRAPPED__ = true;
          factory.__AUTO_CRYPT_FACTORY_WRAPPED__ = true;
          modulesObj[id] = wrapped;
        }
      } catch (e) {
        console.warn("[auto_crypt] webpackJsonp wrap modules failed", e);
      }
    };
    var wrapPayloadModules = wrapPayloadModules2;
    const anyWin = window;
    const jsonp = anyWin.webpackJsonp;
    if (!Array.isArray(jsonp)) return;
    if (jsonp.__AUTO_CRYPT_PUSH_PATCHED__) return;
    const originalPush = jsonp.push;
    if (typeof originalPush !== "function") return;
    const patchedPush = function patchedWebpackJsonpPush(...args) {
      try {
        const payload = args[0];
        wrapPayloadModules2(payload);
      } catch (e) {
        console.warn("[auto_crypt] webpackJsonp push patch failed", e);
      }
      return originalPush.apply(this, args);
    };
    try {
      for (let i = 0; i < jsonp.length; i++) {
        wrapPayloadModules2(jsonp[i]);
      }
    } catch (e) {
      console.warn("[auto_crypt] webpackJsonp existing queue scan failed", e);
    }
    patchedPush.__AUTO_CRYPT_PATCHED__ = true;
    jsonp.push = patchedPush;
    jsonp.__AUTO_CRYPT_PUSH_PATCHED__ = true;
  } catch (e) {
    console.warn("[auto_crypt] patchWebpackJsonp failed", e);
  }
}
var CAPTURED_WEBPACK_REQUIRE;
var LAST_CACHE_SCAN_TS = 0;
function watchWebpackJsonp(onCryptoCandidate) {
  try {
    const anyWin = window;
    if (anyWin.__AUTO_CRYPT_WEBPACKJSONP_WATCHED__) {
      try {
        patchWebpackJsonp(onCryptoCandidate);
      } catch {
      }
      return;
    }
    let current = anyWin.webpackJsonp;
    try {
      patchWebpackJsonp(onCryptoCandidate);
    } catch {
    }
    const desc = Object.getOwnPropertyDescriptor(anyWin, "webpackJsonp");
    if (!desc || desc.configurable) {
      Object.defineProperty(anyWin, "webpackJsonp", {
        configurable: true,
        enumerable: true,
        get() {
          return current;
        },
        set(v) {
          current = v;
          try {
            patchWebpackJsonp(onCryptoCandidate);
          } catch {
          }
        }
      });
    }
    const startTs = nowTs();
    const timer = window.setInterval(() => {
      if (nowTs() - startTs > 3e3) {
        window.clearInterval(timer);
        return;
      }
      try {
        patchWebpackJsonp(onCryptoCandidate);
      } catch {
      }
    }, 50);
    anyWin.__AUTO_CRYPT_WEBPACKJSONP_WATCHED__ = true;
  } catch (e) {
    console.warn("[auto_crypt] watchWebpackJsonp failed", e);
  }
}
function maybeCaptureWebpackRequire(__webpack_require__, onCryptoCandidate) {
  try {
    if (CAPTURED_WEBPACK_REQUIRE) return;
    if (typeof __webpack_require__ !== "function") return;
    const cache = safeGet(__webpack_require__, "c");
    if (!cache || typeof cache !== "object") return;
    CAPTURED_WEBPACK_REQUIRE = __webpack_require__;
    try {
      window.__AUTO_CRYPT_WEBPACK_REQUIRE__ = __webpack_require__;
    } catch {
    }
    if (typeof onCryptoCandidate === "function") {
      const now = nowTs();
      if (!LAST_CACHE_SCAN_TS || now - LAST_CACHE_SCAN_TS > 2e3) {
        LAST_CACHE_SCAN_TS = now;
        try {
          scanWebpackRequireCache(__webpack_require__, onCryptoCandidate);
        } catch {
        }
      }
    }
  } catch {
  }
}
function detectRuntimePayloadSupported(jsonp) {
  try {
    const max = Math.min(jsonp.length, 16);
    for (let i = 0; i < max; i++) {
      const entry = jsonp[i];
      if (!Array.isArray(entry)) continue;
      if (entry.length >= 3 && typeof entry[2] === "function") return true;
    }
    return false;
  } catch {
    return false;
  }
}
function tryCaptureWebpackRequire() {
  try {
    const anyWin = window;
    if (anyWin.__AUTO_CRYPT_WEBPACK_REQUIRE__) {
      CAPTURED_WEBPACK_REQUIRE = anyWin.__AUTO_CRYPT_WEBPACK_REQUIRE__;
      return CAPTURED_WEBPACK_REQUIRE;
    }
    if (CAPTURED_WEBPACK_REQUIRE) return CAPTURED_WEBPACK_REQUIRE;
    const jsonp = anyWin.webpackJsonp;
    if (!Array.isArray(jsonp)) return void 0;
    if (typeof jsonp.push !== "function") return void 0;
    if (!detectRuntimePayloadSupported(jsonp)) return void 0;
    let captured;
    const chunkId = "__AUTO_CRYPT_REQUIRE_CAPTURE__";
    const payload = [[chunkId], {}, function autoCryptRuntimeCapture(__webpack_require__) {
      try {
        captured = __webpack_require__;
      } catch {
      }
    }];
    try {
      jsonp.push(payload);
    } catch {
      return void 0;
    }
    if (captured) {
      CAPTURED_WEBPACK_REQUIRE = captured;
      try {
        anyWin.__AUTO_CRYPT_WEBPACK_REQUIRE__ = captured;
      } catch {
      }
      return captured;
    }
    return void 0;
  } catch {
    return void 0;
  }
}
var SEEN_CRYPTO_CANDIDATES = typeof WeakSet !== "undefined" ? /* @__PURE__ */ new WeakSet() : null;
function scanWebpackRequireCache(__webpack_require__, onCryptoCandidate) {
  try {
    if (typeof __webpack_require__ !== "function") return;
    const cache = safeGet(__webpack_require__, "c");
    if (!cache || typeof cache !== "object") return;
    const ids = Object.keys(cache);
    const max = Math.min(ids.length, 4096);
    for (let i = 0; i < max; i++) {
      const id = ids[i];
      const mod = safeGet(cache, id);
      if (!mod || typeof mod !== "object") continue;
      const exp = safeGet(mod, "exports");
      const picked = pickCryptoJSFromExports(exp);
      if (!picked?.inst) continue;
      const inst = picked.inst;
      const canTrack = inst && (typeof inst === "object" || typeof inst === "function") && SEEN_CRYPTO_CANDIDATES;
      if (canTrack && SEEN_CRYPTO_CANDIDATES.has(inst)) continue;
      const label = `webpackRequire.cache[module:${id}]/${picked.label ?? "exports"}`;
      try {
        onCryptoCandidate(inst, label);
        if (canTrack) SEEN_CRYPTO_CANDIDATES.add(inst);
      } catch (e) {
        console.warn("[auto_crypt] scanWebpackRequireCache onCryptoCandidate failed", e);
      }
    }
  } catch (e) {
    console.warn("[auto_crypt] scanWebpackRequireCache failed", e);
  }
}

// src/injected/index.ts
var INJECTED_FLAG = "__AUTO_CRYPT_INJECTED__";
var PATCHED_FLAG = "__AUTO_CRYPT_PATCHED__";
var DEEP_TRACE_FLAG = "__AUTO_CRYPT_DEEP_TRACE__";
function isDeepTraceEnabled() {
  try {
    return Boolean(window[DEEP_TRACE_FLAG]);
  } catch {
    return false;
  }
}
function setDeepTraceEnabled(enabled) {
  try {
    window[DEEP_TRACE_FLAG] = Boolean(enabled);
  } catch {
  }
}
function listenContentCommands() {
  window.addEventListener(INPAGE_BRIDGE_EVENT, (event) => {
    try {
      const ce = event;
      const payload = ce?.detail;
      if (!payload || payload.source !== CONTENT_COMMAND_SOURCE) return;
      const ev = payload.event || {};
      if (ev.type === "deeptrace.set" /* DeepTraceSet */) {
        const enabled = Boolean(ev.enabled);
        setDeepTraceEnabled(enabled);
        console.log("[auto_crypt] deep trace", enabled ? "ON" : "OFF");
      }
    } catch {
    }
  });
}
function emit(event) {
  window.dispatchEvent(new CustomEvent(INPAGE_BRIDGE_EVENT, {
    detail: {
      source: CONTENT_BRIDGE_SOURCE,
      event
    }
  }));
}
function patchRequest() {
  const OriginalRequest = window.Request;
  if (typeof OriginalRequest !== "function") return;
  if (OriginalRequest.prototype[PATCHED_FLAG]) return;
  const originalClone = OriginalRequest.prototype.clone;
  if (typeof originalClone !== "function") return;
  OriginalRequest.prototype.clone = function patchedClone() {
    const cloned = originalClone.call(this);
    inheritRequestInstance(this, cloned);
    return cloned;
  };
  Object.defineProperty(OriginalRequest.prototype, PATCHED_FLAG, {
    value: true,
    configurable: true
  });
}
function patchFetch() {
  const currentFetch = window.fetch;
  if (currentFetch?.[PATCHED_FLAG]) return;
  const originalFetch = currentFetch;
  const patchedFetch = async function patchedFetch2(input, init) {
    try {
      if (input instanceof Request) {
        rememberRequestInstance(input, input, init);
      }
      observeFetch(input, init).forEach(emit);
    } catch (error) {
      console.warn("[auto_crypt] fetch observe failed", error);
    }
    return originalFetch.apply(this, [input, init]);
  };
  patchedFetch[PATCHED_FLAG] = true;
  patchedFetch.__AUTO_CRYPT_ORIGINAL__ = originalFetch;
  window.fetch = patchedFetch;
}
function patchSendBeacon() {
  if (typeof navigator.sendBeacon !== "function") return;
  const currentSendBeacon = navigator.sendBeacon;
  if (currentSendBeacon[PATCHED_FLAG]) return;
  const originalSendBeacon = currentSendBeacon.bind(navigator);
  const patchedSendBeacon = function patchedSendBeacon2(url, data) {
    try {
      observeSendBeacon(url, data).forEach(emit);
    } catch (error) {
      console.warn("[auto_crypt] sendBeacon observe failed", error);
    }
    return originalSendBeacon(url, data);
  };
  patchedSendBeacon[PATCHED_FLAG] = true;
  patchedSendBeacon.__AUTO_CRYPT_ORIGINAL__ = currentSendBeacon;
  navigator.sendBeacon = patchedSendBeacon;
}
function patchXhr() {
  const xhrProto = XMLHttpRequest.prototype;
  const OPEN_OBSERVING_FLAG = "__AUTO_CRYPT_OBSERVING_OPEN__";
  const SEND_OBSERVING_FLAG = "__AUTO_CRYPT_OBSERVING_SEND__";
  if (!xhrProto.__AUTO_CRYPT_OPEN_PATCHED__) {
    const originalOpen = XMLHttpRequest.prototype.open;
    XMLHttpRequest.prototype.open = function patchedOpen(method, url, async, username, password) {
      if (!this[OPEN_OBSERVING_FLAG]) {
        try {
          this[OPEN_OBSERVING_FLAG] = true;
          emit(observeXhrOpen(this, String(method), String(url)));
        } catch (error) {
          console.warn("[auto_crypt] xhr.open observe failed", error);
        } finally {
          this[OPEN_OBSERVING_FLAG] = false;
        }
      }
      return originalOpen.call(this, method, url, async ?? true, username ?? null, password ?? null);
    };
    xhrProto.__AUTO_CRYPT_OPEN_PATCHED__ = true;
  }
  if (!xhrProto.__AUTO_CRYPT_SEND_PATCHED__) {
    const originalSend = XMLHttpRequest.prototype.send;
    XMLHttpRequest.prototype.send = function patchedSend(body) {
      if (!this[SEND_OBSERVING_FLAG]) {
        try {
          this[SEND_OBSERVING_FLAG] = true;
          observeXhrSend(this, body).forEach(emit);
        } catch (error) {
          console.warn("[auto_crypt] xhr.send observe failed", error);
        } finally {
          this[SEND_OBSERVING_FLAG] = false;
        }
      }
      return originalSend.call(this, body);
    };
    xhrProto.__AUTO_CRYPT_SEND_PATCHED__ = true;
  }
}
function patchJsonStringify() {
  const current = JSON.stringify;
  if (current[PATCHED_FLAG]) return;
  const original = current.__AUTO_CRYPT_ORIGINAL__ ?? current;
  let inObserve = false;
  const patched = function patchedStringify(value, replacer, space) {
    const result = original.call(JSON, value, replacer, space);
    if (inObserve) return result;
    try {
      inObserve = true;
      emit(observeTransformation("json.stringify", [value], result));
    } catch (error) {
      console.warn("[auto_crypt] json.stringify observe failed", error);
    } finally {
      inObserve = false;
    }
    return result;
  };
  patched[PATCHED_FLAG] = true;
  patched.__AUTO_CRYPT_ORIGINAL__ = original;
  JSON.stringify = patched;
}
function patchFormDataAppend() {
  const proto = FormData.prototype;
  if (proto.__AUTO_CRYPT_APPEND_PATCHED__) return;
  const original = FormData.prototype.append;
  FormData.prototype.append = function patchedAppend(name, value, fileName) {
    try {
      emit(observeTransformation("formdata.append", [name, typeof value === "string" ? value : `[blob:${value.type}]`, fileName]));
    } catch (error) {
      console.warn("[auto_crypt] formdata.append observe failed", error);
    }
    if (typeof value === "string") {
      return original.call(this, name, value);
    }
    return fileName === void 0 ? original.call(this, name, value) : original.call(this, name, value, fileName);
  };
  proto.__AUTO_CRYPT_APPEND_PATCHED__ = true;
}
function patchUrlSearchParams() {
  const proto = URLSearchParams.prototype;
  if (!proto.__AUTO_CRYPT_APPEND_PATCHED__) {
    const originalAppend = URLSearchParams.prototype.append;
    URLSearchParams.prototype.append = function patchedAppend(name, value) {
      try {
        emit(observeTransformation("urlsearchparams.append", [name, value]));
      } catch (error) {
        console.warn("[auto_crypt] urlsearchparams.append observe failed", error);
      }
      return originalAppend.call(this, name, value);
    };
    proto.__AUTO_CRYPT_APPEND_PATCHED__ = true;
  }
  if (!proto.__AUTO_CRYPT_SET_PATCHED__) {
    const originalSet = URLSearchParams.prototype.set;
    URLSearchParams.prototype.set = function patchedSet(name, value) {
      try {
        emit(observeTransformation("urlsearchparams.set", [name, value]));
      } catch (error) {
        console.warn("[auto_crypt] urlsearchparams.set observe failed", error);
      }
      return originalSet.call(this, name, value);
    };
    proto.__AUTO_CRYPT_SET_PATCHED__ = true;
  }
  if (!proto.__AUTO_CRYPT_TOSTRING_PATCHED__) {
    const originalToString = URLSearchParams.prototype.toString;
    URLSearchParams.prototype.toString = function patchedToString() {
      const result = originalToString.call(this);
      try {
        emit(observeTransformation("urlsearchparams", [Array.from(this)], result));
      } catch (error) {
        console.warn("[auto_crypt] urlsearchparams toString observe failed", error);
      }
      return result;
    };
    proto.__AUTO_CRYPT_TOSTRING_PATCHED__ = true;
  }
}
function patchTextEncoder() {
  const proto = TextEncoder.prototype;
  if (proto.__AUTO_CRYPT_ENCODE_PATCHED__) return;
  const original = TextEncoder.prototype.encode;
  TextEncoder.prototype.encode = function patchedEncode(input) {
    const result = original.call(this, input);
    try {
      emit(observeTransformation("textencoder.encode", [input], result));
    } catch (error) {
      console.warn("[auto_crypt] textencoder.encode observe failed", error);
    }
    return result;
  };
  proto.__AUTO_CRYPT_ENCODE_PATCHED__ = true;
}
function patchBase64Fns() {
  const currentAtob = window.atob;
  if (typeof currentAtob === "function" && !currentAtob[PATCHED_FLAG]) {
    const originalAtob = currentAtob;
    const patchedAtob = function patchedAtob2(data) {
      const result = originalAtob.call(window, data);
      try {
        emit(observeTransformation("atob", [data], result));
      } catch (error) {
        console.warn("[auto_crypt] atob observe failed", error);
      }
      return result;
    };
    patchedAtob[PATCHED_FLAG] = true;
    patchedAtob.__AUTO_CRYPT_ORIGINAL__ = originalAtob;
    window.atob = patchedAtob;
  }
  const currentBtoa = window.btoa;
  if (typeof currentBtoa === "function" && !currentBtoa[PATCHED_FLAG]) {
    const originalBtoa = currentBtoa;
    const patchedBtoa = function patchedBtoa2(data) {
      const result = originalBtoa.call(window, data);
      try {
        emit(observeTransformation("btoa", [data], result));
      } catch (error) {
        console.warn("[auto_crypt] btoa observe failed", error);
      }
      return result;
    };
    patchedBtoa[PATCHED_FLAG] = true;
    patchedBtoa.__AUTO_CRYPT_ORIGINAL__ = originalBtoa;
    window.btoa = patchedBtoa;
  }
}
var patchUint8ArraySet = function() {
  const proto = Uint8Array?.prototype;
  if (!proto || proto.__AUTO_CRYPT_SET_PATCHED__) return;
  const original = proto.set;
  if (typeof original !== "function") return;
  proto.set = function patchedUint8ArraySet(source, offset) {
    const result = original.call(this, source, offset);
    try {
      const targetSnapshot = snapshotValue(this);
      emit(observeTransformation("uint8array.set", [source, offset, { target: targetSnapshot }], targetSnapshot));
    } catch (error) {
      console.warn("[auto_crypt] uint8array.set observe failed", error);
    }
    return result;
  };
  proto.__AUTO_CRYPT_SET_PATCHED__ = true;
}
function patchDataViewSetters() {
  const proto = DataView?.prototype;
  if (!proto) return;
  for (const methodName of ["setUint8", "setUint16", "setUint32", "setInt8", "setInt16", "setInt32", "setFloat32", "setFloat64"]) {
    const flag = `__AUTO_CRYPT_${methodName.toUpperCase()}_PATCHED__`;
    if (proto[flag]) continue;
    const original = proto[methodName];
    if (typeof original !== "function") continue;
    proto[methodName] = function patchedDataViewSetter(byteOffset, value, littleEndian) {
      const result = original.call(this, byteOffset, value, littleEndian);
      try {
        emit(observeTransformation(`dataview.${methodName}`, [byteOffset, value, littleEndian, { byteLength: this.byteLength, byteOffset: this.byteOffset }], new Uint8Array(this.buffer, this.byteOffset, this.byteLength)));
      } catch (error) {
        console.warn(`[auto_crypt] dataview.${methodName} observe failed`, error);
      }
      return result;
    };
    proto[flag] = true;
  }
}
var patchDefinePropertyHooks = function() {
  const currentDefineProperty = Object.defineProperty;
  if (typeof currentDefineProperty === "function" && !currentDefineProperty[PATCHED_FLAG]) {
    const originalDefineProperty = currentDefineProperty;
    const patchedDefineProperty = function patchedDefineProperty2(target, property, descriptor) {
      const result = originalDefineProperty.call(Object, target, property, descriptor);
      try {
        emitPropertyDefinition("object.defineProperty", target, property, descriptor, {
          property: safePropertyKeyPreview(property),
          descriptor: summarizeDescriptor(descriptor)
        });
      } catch (error) {
        console.warn("[auto_crypt] Object.defineProperty observe failed", error);
      }
      return result;
    };
    patchedDefineProperty[PATCHED_FLAG] = true;
    patchedDefineProperty.__AUTO_CRYPT_ORIGINAL__ = originalDefineProperty;
    Object.defineProperty = patchedDefineProperty;
  }
  if (typeof Reflect === "object" && Reflect && typeof Reflect.defineProperty === "function" && !Reflect.defineProperty[PATCHED_FLAG]) {
    const originalReflectDefineProperty = Reflect.defineProperty;
    const patchedReflectDefineProperty = function patchedReflectDefineProperty2(target, property, descriptor) {
      const result = originalReflectDefineProperty.call(Reflect, target, property, descriptor);
      try {
        emitPropertyDefinition("reflect.defineProperty", target, property, descriptor, {
          success: result,
          property: safePropertyKeyPreview(property),
          descriptor: summarizeDescriptor(descriptor)
        });
      } catch (error) {
        console.warn("[auto_crypt] Reflect.defineProperty observe failed", error);
      }
      return result;
    };
    patchedReflectDefineProperty[PATCHED_FLAG] = true;
    patchedReflectDefineProperty.__AUTO_CRYPT_ORIGINAL__ = originalReflectDefineProperty;
    Reflect.defineProperty = patchedReflectDefineProperty;
  }
}
function patchEvalAndFunction() {
  const currentEval = window.eval;
  if (!currentEval[PATCHED_FLAG]) {
    const originalEval = currentEval;
    const patchedEval = function patchedEval2(code) {
      try {
        emit(observeTransformation("eval", [code]));
      } catch (error) {
        console.warn("[auto_crypt] eval observe failed", error);
      }
      return originalEval(code);
    };
    patchedEval[PATCHED_FLAG] = true;
    window.eval = patchedEval;
  }
  const OriginalFunction = window.Function;
  if (OriginalFunction[PATCHED_FLAG]) return;
  const PatchedFunction = new Proxy(OriginalFunction, {
    apply(target, thisArg, argArray) {
      try {
        emit(observeTransformation("function", argArray));
      } catch (error) {
        console.warn("[auto_crypt] function apply observe failed", error);
      }
      return Reflect.apply(target, thisArg, argArray);
    },
    construct(target, argArray, newTarget) {
      try {
        emit(observeTransformation("function", argArray));
      } catch (error) {
        console.warn("[auto_crypt] function construct observe failed", error);
      }
      return Reflect.construct(target, argArray, newTarget);
    }
  });
  PatchedFunction[PATCHED_FLAG] = true;
  window.Function = PatchedFunction;
}
function byteLenOfUnknown(value) {
  try {
    if (!value) return void 0;
    if (typeof value === "string") return value.length;
    if (value instanceof ArrayBuffer) return value.byteLength;
    if (ArrayBuffer.isView(value)) return value.byteLength;
    if (value instanceof Uint8Array) return value.byteLength;
  } catch {
  }
  return void 0;
}
function toB64Prefix(value, maxBytes = 96) {
  try {
    let bytes;
    if (value instanceof ArrayBuffer) bytes = new Uint8Array(value);
    else if (ArrayBuffer.isView(value)) bytes = new Uint8Array(value.buffer, value.byteOffset, value.byteLength);
    else if (value instanceof Uint8Array) bytes = value;
    if (!bytes || bytes.length === 0) return void 0;
    const take = typeof maxBytes === "number" ? Math.min(bytes.length, Math.max(0, maxBytes)) : bytes.length;
    const slice = bytes.slice(0, take);
    let bin = "";
    for (let i = 0; i < slice.length; i++) bin += String.fromCharCode(slice[i]);
    return window.btoa(bin);
  } catch {
    return void 0;
  }
}
function cryptoAlgoMeta(algorithm) {
  try {
    if (!algorithm || typeof algorithm !== "object") return {};
    const anyAlg = algorithm;
    const name = typeof anyAlg.name === "string" ? anyAlg.name : void 0;
    const iv = anyAlg.iv;
    const ivLen = byteLenOfUnknown(iv);
    return { name, ivLen };
  } catch {
    return {};
  }
}
function patchCryptoJSInstance(CryptoJSLike, label = "CryptoJS") {
  try {
    let wordArrayMeta2 = function(wa) {
      try {
        if (!wa) return {};
        const sigBytes = typeof wa.sigBytes === "number" ? wa.sigBytes : void 0;
        const words = Array.isArray(wa.words) ? wa.words : void 0;
        if (!words || words.length == 0) return { sigBytes };
        const bytes = [];
        for (let i = 0; i < words.length; i++) {
          const w = words[i] | 0;
          bytes.push(w >>> 24 & 255, w >>> 16 & 255, w >>> 8 & 255, w & 255);
        }
        const effectiveSig = typeof sigBytes === "number" ? Math.max(0, sigBytes) : bytes.length;
        const clipped = bytes.slice(0, effectiveSig);
        const hexPrefix = clipped.slice(0, 16).map((b) => b.toString(16).padStart(2, "0")).join("");
        const hex = clipped.map((b) => b.toString(16).padStart(2, "0")).join("");
        return { sigBytes, hexPrefix, hex };
      } catch {
        return {};
      }
    }, snapshotCryptoJsValue2 = function(v) {
      if (typeof v === "string") {
        const deep = isDeepTraceEnabled();
        return { kind: "string", preview: v.slice(0, 180), length: v.length, full: deep ? v : void 0, fullEncoding: deep ? "plain" : void 0, truncated: v.length > 180 };
      }
      if (v && typeof v === "object" && typeof v.sigBytes === "number" && Array.isArray(v.words)) {
        const meta = wordArrayMeta2(v);
        const deep = isDeepTraceEnabled();
        const fullHex = deep ? meta.hex ?? "" : void 0;
        return { kind: "wordarray", preview: `[WordArray sigBytes=${meta.sigBytes ?? "?"} hexPrefix=${meta.hexPrefix ?? ""}]`, length: meta.sigBytes, full: deep ? String(fullHex) : void 0, fullEncoding: deep ? "hex" : void 0, truncated: false };
      }
      return { kind: "unknown", preview: String(v).slice(0, 180) };
    };
    var wordArrayMeta = wordArrayMeta2, snapshotCryptoJsValue = snapshotCryptoJsValue2;
    if (!CryptoJSLike) return false;
    try {
      const aes = CryptoJSLike.AES;
      if (aes && typeof aes.encrypt === "function" && !aes.encrypt.__AUTO_CRYPT_PATCHED__) {
        const orig = aes.encrypt;
        aes.encrypt = function(...args) {
          const result = orig.apply(this, args);
          try {
            const msg = args[0];
            const key = args[1];
            const cfg = args[2] || {};
            const iv = cfg?.iv;
            emit(observeTransformation("cryptojs.aes", ["encrypt", snapshotCryptoJsValue2(msg), snapshotCryptoJsValue2(key), snapshotCryptoJsValue2(iv)], snapshotCryptoJsValue2(result)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs aes.encrypt observe failed", e);
          }
          return result;
        };
        aes.encrypt.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (aes && typeof aes.decrypt === "function" && !aes.decrypt.__AUTO_CRYPT_PATCHED__) {
        const orig = aes.decrypt;
        aes.decrypt = function(...args) {
          const result = orig.apply(this, args);
          try {
            const cipher = args[0];
            const key = args[1];
            const cfg = args[2] || {};
            const iv = cfg?.iv;
            emit(observeTransformation("cryptojs.aes", ["decrypt", snapshotCryptoJsValue2(cipher), snapshotCryptoJsValue2(key), snapshotCryptoJsValue2(iv)], snapshotCryptoJsValue2(result)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs aes.decrypt observe failed", e);
          }
          return result;
        };
        aes.decrypt.__AUTO_CRYPT_PATCHED__ = true;
      }
    } catch (e) {
      console.warn("[auto_crypt] patchCryptoJS AES failed", e);
    }
    try {
      if (typeof CryptoJSLike.PBKDF2 === "function" && !CryptoJSLike.PBKDF2.__AUTO_CRYPT_PATCHED__) {
        const orig = CryptoJSLike.PBKDF2;
        CryptoJSLike.PBKDF2 = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("cryptojs.kdf", ["PBKDF2", ...args.map(snapshotCryptoJsValue2)], snapshotCryptoJsValue2(result)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs PBKDF2 observe failed", e);
          }
          return result;
        };
        CryptoJSLike.PBKDF2.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (CryptoJSLike.algo?.EvpKDF && typeof CryptoJSLike.algo.EvpKDF.create === "function" && !CryptoJSLike.algo.EvpKDF.create.__AUTO_CRYPT_PATCHED__) {
        const origCreate = CryptoJSLike.algo.EvpKDF.create;
        CryptoJSLike.algo.EvpKDF.create = function(...args) {
          const kdf = origCreate.apply(this, args);
          try {
            emit(observeTransformation("cryptojs.kdf", ["EvpKDF.create", ...args.map(snapshotCryptoJsValue2)], snapshotCryptoJsValue2(kdf)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs EvpKDF.create observe failed", e);
          }
          return kdf;
        };
        CryptoJSLike.algo.EvpKDF.create.__AUTO_CRYPT_PATCHED__ = true;
      }
    } catch (e) {
      console.warn("[auto_crypt] patchCryptoJS KDF failed", e);
    }
    try {
      const enc = CryptoJSLike.enc;
      if (enc?.Base64?.stringify && typeof enc.Base64.stringify === "function" && !enc.Base64.stringify.__AUTO_CRYPT_PATCHED__) {
        const orig = enc.Base64.stringify;
        enc.Base64.stringify = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("cryptojs.enc.base64", ["stringify", ...args.map(snapshotCryptoJsValue2)], snapshotCryptoJsValue2(result)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs Base64.stringify observe failed", e);
          }
          return result;
        };
        enc.Base64.stringify.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (enc?.Base64?.parse && typeof enc.Base64.parse === "function" && !enc.Base64.parse.__AUTO_CRYPT_PATCHED__) {
        const orig = enc.Base64.parse;
        enc.Base64.parse = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("cryptojs.enc.base64", ["parse", ...args.map(snapshotCryptoJsValue2)], snapshotCryptoJsValue2(result)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs Base64.parse observe failed", e);
          }
          return result;
        };
        enc.Base64.parse.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (enc?.Hex?.stringify && typeof enc.Hex.stringify === "function" && !enc.Hex.stringify.__AUTO_CRYPT_PATCHED__) {
        const orig = enc.Hex.stringify;
        enc.Hex.stringify = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("cryptojs.enc.hex", ["stringify", ...args.map(snapshotCryptoJsValue2)], snapshotCryptoJsValue2(result)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs Hex.stringify observe failed", e);
          }
          return result;
        };
        enc.Hex.stringify.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (enc?.Hex?.parse && typeof enc.Hex.parse === "function" && !enc.Hex.parse.__AUTO_CRYPT_PATCHED__) {
        const orig = enc.Hex.parse;
        enc.Hex.parse = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("cryptojs.enc.hex", ["parse", ...args.map(snapshotCryptoJsValue2)], snapshotCryptoJsValue2(result)));
          } catch (e) {
            console.warn("[auto_crypt] cryptojs Hex.parse observe failed", e);
          }
          return result;
        };
        enc.Hex.parse.__AUTO_CRYPT_PATCHED__ = true;
      }
    } catch (e) {
      console.warn("[auto_crypt] patchCryptoJS enc failed", e);
    }
    console.log("[auto_crypt] CryptoJS hooks installed", label);
    return true;
  } catch (e) {
    console.warn("[auto_crypt] patchCryptoJSInstance failed", e);
    return false;
  }
}
function patchCryptoJS() {
  const anyWin = window;
  const startTs = nowTs();
  const maxWaitMs = 12e3;
  function tryPatch() {
    const CryptoJS = anyWin.CryptoJS;
    if (!CryptoJS) return false;
    return patchCryptoJSInstance(CryptoJS, "window.CryptoJS");
  }
  try {
    if (tryPatch()) return;
  } catch {
  }
  const timer = window.setInterval(() => {
    if (nowTs() - startTs > maxWaitMs) {
      clearInterval(timer);
      return;
    }
    try {
      if (tryPatch()) {
        clearInterval(timer);
      }
    } catch {
    }
  }, 250);
}
function patchWebpackCryptoAuto() {
  try {
    let patchedCount = 0;
    const onCandidate = (cryptoLike, label) => {
      try {
        if (!cryptoLike) return;
        if (cryptoLike[PATCHED_FLAG]) return;
        if (patchCryptoJSInstance(cryptoLike, label || "webpack")) {
          patchedCount++;
        }
      } catch (e) {
        console.warn("[auto_crypt] auto patch CryptoJS from webpack hook failed", e);
      }
    };
    watchWebpackJsonp(onCandidate);
    let req;
    try {
      req = tryCaptureWebpackRequire();
      if (req) scanWebpackRequireCache(req, onCandidate);
    } catch (e) {
      console.warn("[auto_crypt] webpack require capture/cache scan failed", e);
    }
    const startTs = nowTs();
    const intervalMs = 1e3;
    const maxTries = 10;
    let tries = 0;
    const timer = window.setInterval(() => {
      tries++;
      if (patchedCount > 0 || tries >= maxTries || nowTs() - startTs > intervalMs * maxTries + 200) {
        clearInterval(timer);
        return;
      }
      try {
        const r = tryCaptureWebpackRequire();
        if (r) {
          scanWebpackRequireCache(r, onCandidate);
        }
      } catch {
      }
    }, intervalMs);
  } catch (e) {
    console.warn("[auto_crypt] patchWebpackCryptoAuto failed", e);
  }
}
function patchCryptoSubtle() {
  if (!window.crypto?.subtle) return;
  const subtle = window.crypto.subtle;
  for (const methodName of ["encrypt", "decrypt", "digest", "sign", "importKey", "deriveBits", "deriveKey"]) {
    const original = subtle[methodName];
    if (typeof original !== "function" || original[PATCHED_FLAG]) continue;
    const patched = async function patchedSubtle(...args) {
      const result = await original.apply(this, args);
      try {
        const method = String(methodName);
        const algorithm = args[0];
        const algo = cryptoAlgoMeta(algorithm);
        const deep = isDeepTraceEnabled();
        const key = method === "encrypt" || method === "decrypt" || method === "sign" || method === "verify" ? args[1] : void 0;
        const keyLen = byteLenOfUnknown(key);
        const keyB64Prefix = deep ? toB64Prefix(key, void 0) : void 0;
        const iv = algorithm?.iv;
        const ivLen = byteLenOfUnknown(iv);
        const ivB64Prefix = deep ? toB64Prefix(iv, void 0) : void 0;
        const input = method === "encrypt" || method === "decrypt" ? args[2] : void 0;
        const inputLen = byteLenOfUnknown(input);
        const outputLen = byteLenOfUnknown(result);
        const outputB64Prefix = toB64Prefix(result, deep ? void 0 : 96);
        emit(observeTransformation("crypto.subtle", [method, algorithm, { ...algo, inputLen, outputLen, outputB64Prefix, deepTrace: deep, keyLen, keyB64Prefix, ivLen, ivB64Prefix }], result));
      } catch (error) {
        console.warn(`[auto_crypt] crypto.subtle.${methodName} observe failed`, error);
      }
      return result;
    };
    patched[PATCHED_FLAG] = true;
    subtle[methodName] = patched;
  }
}
function patchCommonCryptoLibs() {
  const w = window;
  try {
    const sm = w.smCrypto;
    if (sm && !sm.__AUTO_CRYPT_PATCHED__) {
      if (typeof sm.sm3 === "function" && !sm.sm3.__AUTO_CRYPT_PATCHED__) {
        const orig = sm.sm3;
        sm.sm3 = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("sm.sm3", args, result));
          } catch {
          }
          return result;
        };
        sm.sm3.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (typeof sm.sm4 === "function" && !sm.sm4.__AUTO_CRYPT_PATCHED__) {
        const orig = sm.sm4;
        sm.sm4 = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("sm.sm4", args, result));
          } catch {
          }
          return result;
        };
        sm.sm4.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (typeof sm.sm2 === "function" && !sm.sm2.__AUTO_CRYPT_PATCHED__) {
        const orig = sm.sm2;
        sm.sm2 = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("sm.sm2", args, result));
          } catch {
          }
          return result;
        };
        sm.sm2.__AUTO_CRYPT_PATCHED__ = true;
      }
      sm.__AUTO_CRYPT_PATCHED__ = true;
      console.log("[auto_crypt] sm-crypto hooks installed");
    }
  } catch {
  }
  try {
    const KJUR = w.KJUR;
    const util = KJUR?.crypto?.Util;
    if (util && typeof util.hashString === "function" && !util.hashString.__AUTO_CRYPT_PATCHED__) {
      const orig = util.hashString;
      util.hashString = function(s, alg, prov) {
        const result = orig.apply(this, [s, alg, prov]);
        try {
          const a = String(alg || "").toLowerCase();
          const hook = a.includes("md5") ? "hash.md5" : a.includes("sha1") ? "hash.sha1" : a.includes("sha256") ? "hash.sha256" : "hash.sha256";
          emit(observeTransformation(hook, [s, alg, prov], result));
        } catch {
        }
        return result;
      };
      util.hashString.__AUTO_CRYPT_PATCHED__ = true;
      console.log("[auto_crypt] jsrsasign Util.hashString hook installed");
    }
  } catch {
  }
  try {
    const JSEncrypt = w.JSEncrypt;
    if (typeof JSEncrypt === "function" && JSEncrypt.prototype) {
      const proto = JSEncrypt.prototype;
      if (typeof proto.encrypt === "function" && !proto.encrypt.__AUTO_CRYPT_PATCHED__) {
        const orig = proto.encrypt;
        proto.encrypt = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("rsa.jsencrypt", ["encrypt", ...args], result));
          } catch {
          }
          return result;
        };
        proto.encrypt.__AUTO_CRYPT_PATCHED__ = true;
      }
      if (typeof proto.decrypt === "function" && !proto.decrypt.__AUTO_CRYPT_PATCHED__) {
        const orig = proto.decrypt;
        proto.decrypt = function(...args) {
          const result = orig.apply(this, args);
          try {
            emit(observeTransformation("rsa.jsencrypt", ["decrypt", ...args], result));
          } catch {
          }
          return result;
        };
        proto.decrypt.__AUTO_CRYPT_PATCHED__ = true;
      }
    }
  } catch {
  }
}
function patchWebAssembly() {
  const anyWin = window;
  if (!anyWin.WebAssembly) return;
  try {
    const originalInstantiate = anyWin.WebAssembly.instantiate;
    if (typeof originalInstantiate === "function" && !originalInstantiate.__AUTO_CRYPT_PATCHED__) {
      const patched = async function patchedInstantiate(moduleOrBytes, importObject) {
        try {
          const bytes = moduleOrBytes instanceof ArrayBuffer ? new Uint8Array(moduleOrBytes) : moduleOrBytes instanceof Uint8Array ? moduleOrBytes : void 0;
          emit(observeTransformation("wasm.instantiate", [bytes ?? "[wasm module]"]));
        } catch {
        }
        return originalInstantiate.apply(this, [moduleOrBytes, importObject]);
      };
      patched.__AUTO_CRYPT_PATCHED__ = true;
      anyWin.WebAssembly.instantiate = patched;
    }
  } catch {
  }
  try {
    const original = anyWin.WebAssembly.instantiateStreaming;
    if (typeof original === "function" && !original.__AUTO_CRYPT_PATCHED__) {
      const patched = async function patchedInstantiateStreaming(source, importObject) {
        try {
          emit(observeTransformation("wasm.instantiateStreaming", [String(source?.url ?? source)]));
        } catch {
        }
        return original.apply(this, [source, importObject]);
      };
      patched.__AUTO_CRYPT_PATCHED__ = true;
      anyWin.WebAssembly.instantiateStreaming = patched;
    }
  } catch {
  }
}
if (!window[INJECTED_FLAG]) {
  window[INJECTED_FLAG] = true;
  try {
    if (window[DEEP_TRACE_FLAG] === void 0) setDeepTraceEnabled(true);
  } catch {
  }
  for (const [name, fn] of [
    ["listenContentCommands", listenContentCommands],
    ["patchRequest", patchRequest],
    ["patchFetch", patchFetch],
    ["patchSendBeacon", patchSendBeacon],
    ["patchXhr", patchXhr],
    ["patchJsonStringify", patchJsonStringify],
    ["patchFormDataAppend", patchFormDataAppend],
    ["patchUrlSearchParams", patchUrlSearchParams],
    ["patchTextEncoder", patchTextEncoder],
    ["patchBase64Fns", patchBase64Fns],
    ["patchUint8ArraySet", patchUint8ArraySet],
    ["patchDataViewSetters", patchDataViewSetters],
    ["patchDefinePropertyHooks", patchDefinePropertyHooks],
    ["patchEvalAndFunction", patchEvalAndFunction],
    ["patchCryptoSubtle", patchCryptoSubtle],
    ["patchWebpackCryptoAuto", patchWebpackCryptoAuto],
    ["patchCryptoJS", patchCryptoJS],
    ["patchCommonCryptoLibs", patchCommonCryptoLibs],
    ["patchWebAssembly", patchWebAssembly]
  ]) {
    try {
      fn();
    } catch (error) {
      console.warn(`[auto_crypt] ${name} failed`, error);
    }
  }
  console.log("[auto_crypt] injected hooks installed");
}
//# sourceMappingURL=index.js.map
