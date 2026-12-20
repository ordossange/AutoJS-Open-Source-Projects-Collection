// src/shared/events/index.ts
var INPAGE_BRIDGE_EVENT = "auto-crypt:bridge";
var CONTENT_BRIDGE_SOURCE = "auto-crypt:injected";
var CONTENT_COMMAND_SOURCE = "auto-crypt:content";

// src/content/index.ts
var HINT_ID = "auto-crypt-page-hint";
var DEBUG_HINT_ID = "auto-crypt-page-debug-hint";
var extensionContextAlive = true;
var collectorEnabled = false;
var runtimeScriptInjected = false;
var deepTraceEnabled = true;
var IPC_FLUSH_INTERVAL_MS = 100;
var IPC_BATCH_MAX = 80;
var ipcQueue = [];
var ipcFlushTimer = null;
var ipcFlushInFlight = false;
function scheduleIpcFlush() {
  if (!extensionContextAlive || !collectorEnabled) return;
  if (ipcFlushTimer !== null) return;
  ipcFlushTimer = window.setTimeout(() => {
    ipcFlushTimer = null;
    flushIpcQueue().catch(() => void 0);
  }, IPC_FLUSH_INTERVAL_MS);
}
async function flushIpcQueue() {
  if (!extensionContextAlive || !collectorEnabled) return;
  if (ipcFlushInFlight) {
    scheduleIpcFlush();
    return;
  }
  const runtime = getRuntimeOrNull();
  if (!runtime) return;
  ipcFlushInFlight = true;
  try {
    while (ipcQueue.length) {
      const batch = ipcQueue.splice(0, IPC_BATCH_MAX);
      await runtime.sendMessage({ type: "ipc.batch", items: batch });
    }
  } catch (error) {
    if (isExtensionContextInvalidated(error)) {
      markExtensionContextInvalidated();
      return;
    }
    console.warn("[auto_crypt] ipc batch flush failed", error);
    ipcQueue = [];
  } finally {
    ipcFlushInFlight = false;
    if (ipcQueue.length) scheduleIpcFlush();
  }
}
function enqueueIpcPayload(payload) {
  if (!extensionContextAlive || !collectorEnabled) return;
  ipcQueue.push(payload);
  const isPriority = payload?.event?.type === "request.observed" || payload?.event?.type === "link.chain";
  if (isPriority || ipcQueue.length >= IPC_BATCH_MAX) {
    if (ipcFlushTimer !== null) {
      window.clearTimeout(ipcFlushTimer);
      ipcFlushTimer = null;
    }
    flushIpcQueue().catch(() => void 0);
  } else {
    scheduleIpcFlush();
  }
}
function isExtensionContextInvalidated(error) {
  return String(error).includes("Extension context invalidated");
}
function markExtensionContextInvalidated() {
  extensionContextAlive = false;
  collectorEnabled = false;
  runtimeScriptInjected = false;
  try {
    document.getElementById(HINT_ID)?.remove();
    document.getElementById(DEBUG_HINT_ID)?.remove();
  } catch {
  }
}
function getRuntimeOrNull() {
  if (!extensionContextAlive) return null;
  try {
    return chrome?.runtime ?? null;
  } catch (error) {
    if (isExtensionContextInvalidated(error)) {
      markExtensionContextInvalidated();
    }
    return null;
  }
}
function getRootOrNull() {
  if (!extensionContextAlive) return null;
  try {
    return document.documentElement ?? document.body ?? null;
  } catch {
    return null;
  }
}
function injectRuntimeScript() {
  if (!extensionContextAlive || runtimeScriptInjected) return;
  const runtime = getRuntimeOrNull();
  const root = getRootOrNull();
  if (!runtime || !root) return;
  try {
    const existing = document.querySelector('script[data-auto-crypt="true"]');
    if (existing) return;
    const script = document.createElement("script");
    script.src = runtime.getURL("src/injected/index.js");
    script.type = "module";
    script.dataset.autoCrypt = "true";
    script.onload = () => {
      runtimeScriptInjected = true;
      script.remove();
      if (collectorEnabled) renderDebugHint("[auto_crypt] \u6CE8\u5165\u811A\u672C\u5DF2\u52A0\u8F7D");
    };
    script.onerror = () => {
      script.remove();
      console.warn("[auto_crypt] failed to load injected runtime script");
      if (collectorEnabled) renderDebugHint("[auto_crypt] \u6CE8\u5165\u811A\u672C\u52A0\u8F7D\u5931\u8D25");
    };
    (document.head || root).appendChild(script);
  } catch (error) {
    if (isExtensionContextInvalidated(error)) {
      markExtensionContextInvalidated();
      return;
    }
    console.warn("[auto_crypt] failed to inject runtime script", error);
  }
}
function setCollectorEnabled(next) {
  collectorEnabled = next;
  if (collectorEnabled) {
    injectRuntimeScript();
    postContentCommand("deeptrace.set" /* DeepTraceSet */, { enabled: deepTraceEnabled });
  } else {
    try {
      document.getElementById(HINT_ID)?.remove();
      document.getElementById(DEBUG_HINT_ID)?.remove();
    } catch {
    }
    try {
      ipcQueue = [];
      if (ipcFlushTimer !== null) {
        window.clearTimeout(ipcFlushTimer);
        ipcFlushTimer = null;
      }
    } catch {
    }
  }
}
try {
  injectRuntimeScript();
} catch {
}
try {
  document.getElementById(HINT_ID)?.remove();
  document.getElementById(DEBUG_HINT_ID)?.remove();
} catch {
}
function postContentCommand(type, payload = {}) {
  if (!extensionContextAlive || !collectorEnabled) return;
  try {
    window.dispatchEvent(new CustomEvent(INPAGE_BRIDGE_EVENT, {
      detail: {
        source: CONTENT_COMMAND_SOURCE,
        event: { type, ...payload }
      }
    }));
  } catch {
  }
}
function renderDebugHint(message) {
  if (!extensionContextAlive || !collectorEnabled) return;
  const root = getRootOrNull();
  if (!root) return;
  let el = document.getElementById(DEBUG_HINT_ID);
  if (!el) {
    el = document.createElement("div");
    el.id = DEBUG_HINT_ID;
    el.setAttribute("style", [
      "position:fixed",
      "right:16px",
      "bottom:16px",
      "z-index:2147483646",
      "max-width:380px",
      "padding:10px 12px",
      "border-radius:12px",
      "background:rgba(18,24,38,.92)",
      "color:#d8e1f0",
      "border:1px solid rgba(120,140,180,.35)",
      "box-shadow:0 8px 24px rgba(0,0,0,.28)",
      "font:12px/1.5 -apple-system,BlinkMacSystemFont,Segoe UI,sans-serif"
    ].join(";"));
    root.appendChild(el);
  }
  el.textContent = message;
  window.clearTimeout(renderDebugHint.timer);
  renderDebugHint.timer = window.setTimeout(() => el?.remove(), 2500);
}
function renderPageHint(message) {
  if (!extensionContextAlive || !collectorEnabled) return;
  const root = getRootOrNull();
  if (!root) return;
  const top = message.analysis.firstHopCandidates[0];
  const score = top?.score ?? 0;
  const hook = top?.hook ?? "unknown";
  const field = top?.fieldPath ?? "$";
  const confidence = top?.confidence ?? message.analysis.analysisConfidence ?? "low";
  const url = message.trace?.url ?? location.href;
  let el = document.getElementById(HINT_ID);
  if (!el) {
    el = document.createElement("div");
    el.id = HINT_ID;
    el.setAttribute("style", [
      "position:fixed",
      "right:16px",
      "bottom:16px",
      "z-index:2147483647",
      "max-width:380px",
      "padding:12px 14px",
      "border-radius:12px",
      "background:rgba(7,12,24,.94)",
      "color:#e8edf7",
      "border:1px solid rgba(89,193,255,.45)",
      "box-shadow:0 8px 28px rgba(0,0,0,.35)",
      "font:12px/1.5 -apple-system,BlinkMacSystemFont,Segoe UI,sans-serif"
    ].join(";"));
    root.appendChild(el);
  }
  el.innerHTML = `
    <div style="display:flex;justify-content:space-between;gap:8px;align-items:center;">
      <strong style="color:#59c1ff;">Auto Crypt \u547D\u4E2D\u53EF\u7591\u52A0\u5BC6\u5165\u53E3</strong>
      <button id="${HINT_ID}-close" style="background:transparent;border:0;color:#9fb0d0;cursor:pointer;font-size:16px;line-height:1;">\xD7</button>
    </div>
    <div style="margin-top:6px;color:#9fb0d0;word-break:break-all;">${url}</div>
    <div style="margin-top:8px;">\u5B57\u6BB5\uFF1A<code>${field}</code></div>
    <div>\u7591\u4F3C\u9996\u8DF3\uFF1A<code>${hook}</code> \xB7 \u5206\u6570 <b style="color:${score >= 80 ? "#ff7d7d" : "#ffcf5a"}">${score}</b></div>
    <div style="margin-top:4px;">\u7F6E\u4FE1\u5EA6\uFF1A<b style="color:${confidence === "high" ? "#7dffa1" : confidence === "medium" ? "#ffcf5a" : "#ff9a9a"}">${confidence}</b></div>
    <div style="margin-top:8px;color:#9fb0d0;">\u70B9\u51FB\u6269\u5C55\u56FE\u6807\u6253\u5F00 Auto Crypt \u5F39\u51FA\u9762\u677F\u67E5\u770B\u5B8C\u6574\u8C03\u7528\u94FE\u4E0E\u5019\u9009\u503C\u3002</div>
  `;
  document.getElementById(`${HINT_ID}-close`)?.addEventListener("click", () => el?.remove(), { once: true });
  window.clearTimeout(renderPageHint.timer);
  renderPageHint.timer = window.setTimeout(() => el?.remove(), 6e3);
}
window.addEventListener(INPAGE_BRIDGE_EVENT, (event) => {
  if (!extensionContextAlive || !collectorEnabled) return;
  const customEvent = event;
  const payload = customEvent.detail;
  if (!payload || payload.source !== CONTENT_BRIDGE_SOURCE) return;
  if (payload.event?.type === "request.observed") {
    const trace = payload.event;
    renderDebugHint(`[auto_crypt] \u5DF2\u6355\u83B7 ${trace.method ?? "REQ"} ${trace.url ?? location.href}`);
  }
  enqueueIpcPayload(payload);
});
try {
  const runtime = getRuntimeOrNull();
  runtime?.onMessage.addListener((message) => {
    if (!extensionContextAlive) return;
    if (message.type === "analysis.ready" /* AnalysisReady */) {
      renderPageHint(message);
      return;
    }
    if (message.type === "collector.start" /* CollectorStart */) {
      setCollectorEnabled(true);
      return;
    }
    if (message.type === "deeptrace.set" /* DeepTraceSet */) {
      deepTraceEnabled = Boolean(message.enabled);
      postContentCommand("deeptrace.set" /* DeepTraceSet */, { enabled: deepTraceEnabled });
      return;
    }
    if (message.type === "sampling.boost" /* SamplingBoost */) {
      try {
        window.__AUTO_CRYPT_SAMPLING_BOOST__ = Boolean(message.enabled);
        const ttlMs = typeof message.ttlMs === "number" ? message.ttlMs : 3e4;
        window.__AUTO_CRYPT_SAMPLING_BOOST_EXPIRE_TS__ = window.__AUTO_CRYPT_SAMPLING_BOOST__ ? Date.now() + ttlMs : 0;
      } catch {
      }
      return;
    }
    if (message.type === "collector.stop" /* CollectorStop */) {
      setCollectorEnabled(false);
    }
  });
} catch (error) {
  if (isExtensionContextInvalidated(error)) {
    markExtensionContextInvalidated();
  } else {
    console.warn("[auto_crypt] failed to register runtime listener", error);
  }
}
console.log("[auto_crypt] content script loaded");
//# sourceMappingURL=index.js.map
