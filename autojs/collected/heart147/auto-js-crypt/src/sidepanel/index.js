// src/sidepanel/ai-copilot.ts
var AiCopilot = class {
  config = {
    baseUrl: "https://api.openai.com/v1",
    apiKey: "",
    model: "gpt-4o"
  };
  chatEl;
  inputEl;
  sendBtn;
  constructor() {
    this.chatEl = document.getElementById("aiChat");
    this.inputEl = document.getElementById("aiInput");
    this.sendBtn = document.getElementById("aiSendBtn");
    this.loadConfig();
    this.bindEvents();
  }
  async loadConfig() {
    const data = await chrome.storage.local.get(["aiBaseUrl", "aiApiKey", "aiModel"]);
    if (data.aiBaseUrl) this.config.baseUrl = data.aiBaseUrl;
    if (data.aiApiKey) this.config.apiKey = data.aiApiKey;
    if (data.aiModel) this.config.model = data.aiModel;
    const baseUrlInput = document.getElementById("aiApiBaseUrl");
    const apiKeyInput = document.getElementById("aiApiKey");
    const modelInput = document.getElementById("aiModel");
    if (baseUrlInput) baseUrlInput.value = this.config.baseUrl;
    if (apiKeyInput) apiKeyInput.value = this.config.apiKey;
    if (modelInput) modelInput.value = this.config.model;
  }
  bindEvents() {
    const toggleBtn = document.getElementById("aiCollapseToggle");
    const panel = document.getElementById("aiPanel");
    const settingsToggle = document.getElementById("aiSettingsToggle");
    const settingsArea = document.getElementById("aiSettings");
    const saveBtn = document.getElementById("aiSaveSettingsBtn");
    toggleBtn?.addEventListener("click", () => {
      panel?.classList.toggle("collapsed");
      toggleBtn.textContent = panel?.classList.contains("collapsed") ? "\u25B2 \u5C55\u5F00" : "\u25BC \u6536\u8D77";
    });
    settingsToggle?.addEventListener("click", () => {
      settingsArea?.classList.toggle("open");
    });
    saveBtn?.addEventListener("click", async () => {
      const baseUrlInput = document.getElementById("aiApiBaseUrl");
      const apiKeyInput = document.getElementById("aiApiKey");
      const modelInput = document.getElementById("aiModel");
      if (!baseUrlInput || !apiKeyInput || !modelInput) {
        this.addMessage("\u7CFB\u7EDF", "\u914D\u7F6E\u8F93\u5165\u6846\u4E0D\u5B58\u5728\uFF0C\u65E0\u6CD5\u4FDD\u5B58\u3002", "system");
        return;
      }
      this.config.baseUrl = baseUrlInput.value.trim() || "https://api.openai.com/v1";
      this.config.apiKey = apiKeyInput.value.trim();
      this.config.model = modelInput.value.trim() || "gpt-4o";
      await chrome.storage.local.set({
        aiBaseUrl: this.config.baseUrl,
        aiApiKey: this.config.apiKey,
        aiModel: this.config.model
      });
      settingsArea?.classList.remove("open");
      this.addMessage("\u7CFB\u7EDF", "\u914D\u7F6E\u5DF2\u4FDD\u5B58\u3002", "system");
    });
    this.sendBtn?.addEventListener("click", () => this.handleSend());
    this.inputEl?.addEventListener("keypress", (e) => {
      if (e.key === "Enter") this.handleSend();
    });
  }
  addMessage(role, text, cssClass = "") {
    if (!this.chatEl) return;
    const div = document.createElement("div");
    div.className = `chat-msg ${cssClass || role}`;
    let html = text.replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;");
    html = html.replace(/```([\s\S]*?)```/g, "<pre><code>$1</code></pre>");
    html = html.replace(/`([^`]+)`/g, "<code>$1</code>");
    div.innerHTML = html;
    this.chatEl.appendChild(div);
    this.chatEl.scrollTop = this.chatEl.scrollHeight;
  }
  // To be called from index.ts when user sends
  setContextGetter(getter) {
    this.getContext = getter;
  }
  getContext = () => ({});
  async handleSend() {
    if (!this.inputEl || !this.sendBtn || !this.chatEl) return;
    const text = this.inputEl.value.trim();
    if (!text) return;
    if (!this.config.apiKey) {
      this.addMessage("\u7CFB\u7EDF", "\u8BF7\u5148\u5C55\u5F00\u201C\u914D\u7F6E\u201D\u586B\u5165 API Key\u3002", "system");
      return;
    }
    this.addMessage("user", text);
    this.inputEl.value = "";
    this.sendBtn.disabled = true;
    const ctx = this.getContext();
    const contextPrompt = `
\u4EE5\u4E0B\u662F\u5F53\u524D\u7F51\u9875\u7684\u6293\u5305\u4E0A\u4E0B\u6587\u548C auto_crypt \u63D2\u4EF6\u7684\u5206\u6790\u7ED3\u679C\uFF1A

[\u7F51\u7EDC\u8BF7\u6C42 (Target URL & Body)]
\u5F53\u524D\u53D1\u5305: ${ctx.trace ? `[${ctx.trace.method}] ${ctx.trace.url}` : "\u65E0"}
Body Payload \u9884\u89C8: ${ctx.trace ? JSON.stringify(ctx.trace.bodyPreview) : "\u65E0"}

[\u73B0\u6709\u5206\u6790\u7ED3\u8BBA (Analyzer Result)]
\u7F6E\u4FE1\u5EA6: ${ctx.analysis?.analysisConfidence ?? "\u672A\u77E5"}
\u8BC6\u522B\u51FA\u7684\u7B2C\u4E00\u8DF3\u5165\u53E3 (First Hop): ${JSON.stringify(ctx.analysis?.firstHopCandidates ?? [])}
\u7B97\u6CD5\u6307\u7EB9 (Algo Signatures): ${JSON.stringify(ctx.analysis?.algoSignatures ?? [])}
\u63D0\u53D6\u5230\u7684 Key/IV \u5019\u9009: ${JSON.stringify(ctx.analysis?.keyCandidates ?? [])}
\u94FE\u8DEF\u5173\u8054\u4E8B\u4EF6\u6570: ${ctx.analysis?.linkedEventCount ?? 0}

[\u52A8\u6001\u5E95\u5C42\u62E6\u622A\u4E8B\u4EF6 (Raw Events) - \u5012\u657020\u6761]
${JSON.stringify(ctx.events.map((e) => ({
      time: new Date(e.ts).toISOString(),
      hook: e.hook,
      requestHint: e.requestHintId,
      args: e.args?.map((a) => a.preview).join(", "),
      result: e.result?.preview
    })).slice(-20))}

[\u9759\u6001\u6E90\u7801\u5206\u6790\u547D\u4E2D (Static JS Scan Hits)]
${ctx.jsScan ? JSON.stringify(ctx.jsScan.entries.flatMap((e) => e.hits.map((h) => ({
      rule: h.title,
      count: h.count
    })))) : "\u65E0"}
`;
    const messages = [
      { role: "system", content: `\u4F60\u662F\u4E00\u4E2A\u9876\u5C16\u7684 Web \u524D\u7AEF\u5B89\u5168\u4E0E\u9006\u5411\u5DE5\u7A0B\u4E13\u5BB6\u3002\u4F60\u6B63\u5728\u534F\u52A9\u7528\u6237\u5206\u6790\u4E00\u4E2A\u7ECF\u8FC7\u6DF7\u6DC6\u548C\u52A0\u5BC6\u7684\u524D\u7AEF\u53D1\u5305\u6D41\u7A0B\u3002
\u7528\u6237\u4F7F\u7528\u4E86 auto_crypt \u63D2\u4EF6\u6293\u53D6\u4E86\u6570\u636E\u3002\u4F60\u7684\u4EFB\u52A1\u662F\uFF1A
1. \u56DE\u7B54\u7528\u6237\u7684\u63D0\u95EE\uFF0C\u5E76\u7ED9\u51FA\u76F4\u63A5\u7684\u89E3\u5BC6/\u4F2A\u9020\u8BF7\u6C42\u601D\u8DEF\u3002
2. \u8BC4\u4F30 auto_crypt \u73B0\u6709\u7684\u5206\u6790\u94FE\u662F\u5426\u6B63\u786E\uFF0C\u6709\u65E0\u628A\u5355\u7EAF\u7684\u6563\u5217(Hash)/Base64 \u7F16\u7801\u8BEF\u5224\u4E3A\u6700\u7EC8\u52A0\u5BC6\u64CD\u4F5C\u3002
3. \u5982\u679C\u63D2\u4EF6\u6CA1\u627E\u5230\u5173\u8054\u70B9\uFF08\u5173\u8054\u4E8B\u4EF6\uFF1A0\uFF09\uFF0C\u8BF4\u660E\u524D\u7AEF\u7528\u4E86\u9AD8\u7EA7\u6DF7\u6DC6\u6216\u957F\u8FDE\u63A5\u3002\u8BF7\u4F60\u81EA\u5DF1\u9605\u8BFB\u5E95\u5C42\u7684 [Raw Events]\uFF0C\u5F3A\u884C\u63A8\u65AD\u51FA\u6570\u636E\u5728\u54EA\u4E00\u6B65\u88AB\u52A0\u5BC6\u3001\u7528\u7684\u662F\u4EC0\u4E48\u7B97\u6CD5\u3001Key/IV \u662F\u4EC0\u4E48\u3002
4. \u53EF\u4EE5\u76F4\u63A5\u63D0\u4F9B\u8FD8\u539F/\u89E3\u5BC6\u7684\u4F2A\u4EE3\u7801\uFF08Python/JS\uFF09\u3002
5. \u91CD\u8981\uFF1A\u5728\u5BF9\u8BDD\u4E2D\u6307\u51FA auto_crypt \u76EE\u524D\u9759\u6001\u89C4\u5219\u6216\u52A8\u6001\u63D0\u53D6\u5668\u7684\u7F3A\u9677\uFF08\u4F8B\u5982\u4E3A\u4EC0\u4E48\u5B83\u9519\u8FC7\u4E86\u67D0\u4E2A\u5BC6\u94A5\uFF0C\u6216\u8005\u9996\u8DF3\u63A8\u65AD\u903B\u8F91\u9519\u5728\u54EA\uFF09\uFF0C\u5E2E\u52A9\u6211\u4EEC\u4E0D\u65AD\u8FED\u4EE3\u5DE5\u5177\u3002` },
      { role: "user", content: `<context>
${contextPrompt}
</context>

\u7528\u6237\u7684\u63D0\u95EE\uFF1A
${text}` }
    ];
    try {
      this.addMessage("\u7CFB\u7EDF", "\u6B63\u5728\u8BF7\u6C42 AI...", "system");
      const response = await chrome.runtime.sendMessage({
        type: "ai.chat.request",
        baseUrl: this.config.baseUrl,
        apiKey: this.config.apiKey,
        model: this.config.model,
        messages
      });
      if (!response || !response.ok) {
        throw new Error(response?.error || "\u8BF7\u6C42 Background \u5931\u8D25");
      }
      const data = response.data;
      if (this.chatEl.lastChild) {
        this.chatEl.removeChild(this.chatEl.lastChild);
      }
      const reply = data.choices?.[0]?.message?.content || "\u65E0\u5185\u5BB9\u8FD4\u56DE";
      this.addMessage("ai", reply);
    } catch (error) {
      if (this.chatEl.lastChild) {
        this.chatEl.removeChild(this.chatEl.lastChild);
      }
      this.addMessage("\u7CFB\u7EDF", `\u8BF7\u6C42\u5931\u8D25: ${error}`, "system");
    } finally {
      this.sendBtn.disabled = false;
    }
  }
};

// src/sidepanel/index.ts
var traceCountEl = document.getElementById("traceCount");
var eventCountEl = document.getElementById("eventCount");
var modeValueEl = document.getElementById("modeValue");
var traceListEl = document.getElementById("traceList");
var detailEl = document.getElementById("detail");
var refreshBtn = document.getElementById("refreshBtn");
var analyzeBtn = document.getElementById("analyzeBtn");
var samplingBoostStatusEl = document.getElementById("samplingBoostStatus");
var applyModeBtn = document.getElementById("applyModeBtn");
var modeSelectEl = document.getElementById("modeSelect");
var startBtn = document.getElementById("startBtn");
var stopBtn = document.getElementById("stopBtn");
var pageUrlEl = document.getElementById("currentUrl");
var collectorStatusEl = document.getElementById("collectorStatus");
var jsScanSummaryEl = document.getElementById("jsScanSummary");
var jsScanListEl = document.getElementById("jsScanList");
var eventListEl = document.getElementById("eventList");
var currentBucket = null;
var selectedTraceId = null;
var traceListClickBound = false;
var lastRenderTraceListSignature = "";
var collectorEnabled = false;
var samplingBoostEnabled = true;
var currentPageUrl = "";
var lastJsScan = null;
function canInitPanelCore() {
  return Boolean(traceCountEl && eventCountEl && modeValueEl && traceListEl && detailEl && refreshBtn && analyzeBtn && applyModeBtn && modeSelectEl && startBtn && stopBtn && pageUrlEl && collectorStatusEl);
}
function escapeHtml(input) {
  return input.replaceAll("&", "&amp;").replaceAll("<", "&lt;").replaceAll(">", "&gt;").replaceAll('"', "&quot;").replaceAll("'", "&#039;");
}
function scoreClass(score) {
  if (score >= 70) return "score-high";
  if (score >= 40) return "score-medium";
  return "score-low";
}
function renderCallChain(nodes) {
  if (!nodes || nodes.length === 0) return '<div class="empty">\u8FD8\u6CA1\u6709\u8C03\u7528\u94FE\u8282\u70B9\u3002</div>';
  return `<div class="chain">${nodes.map((node) => {
    const depth = Number(node.depth ?? 0);
    const indent = Math.max(0, Math.min(10, depth)) * 14;
    const detail = String(node.detail ?? "");
    const taintFlag = Boolean(node.flags?.taint);
    const isTaint = taintFlag || detail.toLowerCase().includes("taint");
    return `
      <div class="chain-node" style="margin-left:${indent}px">
        <b>${escapeHtml(node.label)}</b>
        ${isTaint ? '<span class="pill score-low" style="margin-left:6px">\u26A1 \u6C61\u70B9\u8FFD\u8E2A</span>' : ""}
        ${node.score !== void 0 ? `<span class="${scoreClass(node.score)}" style="margin-left:6px">${node.score}</span>` : ""}
        <small>${escapeHtml(node.kind)}${detail ? ` \xB7 ${escapeHtml(detail)}` : ""}</small>
      </div>
    `;
  }).join("")}</div>`;
}
function severityClass(sev) {
  if (sev === "high") return "score-high";
  if (sev === "medium") return "score-medium";
  if (sev === "low") return "score-low";
  return "muted";
}
function formatTraceTime(ts) {
  if (!ts) return "-";
  const date = new Date(ts);
  const hh = String(date.getHours()).padStart(2, "0");
  const mm = String(date.getMinutes()).padStart(2, "0");
  const ss = String(date.getSeconds()).padStart(2, "0");
  return `${hh}:${mm}:${ss}`;
}
function renderCollectorState() {
  if (!pageUrlEl || !collectorStatusEl || !startBtn || !stopBtn) return;
  pageUrlEl.textContent = currentPageUrl || "(unknown)";
  collectorStatusEl.textContent = collectorEnabled ? "\u5DF2\u5F00\u59CB" : "\u672A\u5F00\u59CB";
  collectorStatusEl.className = collectorEnabled ? "score-low" : "muted";
  startBtn.disabled = collectorEnabled;
  stopBtn.disabled = !collectorEnabled;
}
function renderSamplingBoostState() {
  if (!samplingBoostStatusEl) return;
  samplingBoostStatusEl.textContent = "\u91C7\u6837: \u5168\u91CF\u589E\u5F3A";
  samplingBoostStatusEl.className = samplingBoostEnabled ? "pill score-medium" : "pill";
}
function renderJsScanResult(result) {
  if (!jsScanSummaryEl || !jsScanListEl) return;
  if (!result) {
    jsScanSummaryEl.textContent = "\u70B9\u51FB\u201C\u5F00\u59CB\u201D\u540E\u4F1A\u81EA\u52A8\u6302\u8F7D Debugger \u5E76\u6355\u83B7\u9875\u9762\u8FD4\u56DE\u7684 JS \u54CD\u5E94\u4F53\u3002";
    jsScanListEl.innerHTML = "";
    return;
  }
  jsScanSummaryEl.textContent = `\u6355\u83B7/\u626B\u63CF\uFF1A${result.hitScripts} \u547D\u4E2D / ${result.fetchedScripts} \u62C9\u53D6 / ${result.totalScripts} \u811A\u672C \xB7 ${formatTraceTime(result.scannedAt)}`;
  if (!result.entries || result.entries.length === 0) {
    jsScanListEl.innerHTML = '<div class="empty">\u6682\u672A\u6355\u83B7\u5230 JS \u54CD\u5E94\u4F53\uFF08\u8BF7\u5728\u5DF2\u5F00\u59CB\u72B6\u6001\u4E0B\u5237\u65B0\u9875\u9762/\u89E6\u53D1\u8D44\u6E90\u52A0\u8F7D\uFF09\u3002</div>';
    return;
  }
  const entries = result.entries.slice().sort((a, b) => {
    const ah = a.hits?.reduce((s, h) => s + (h.count ?? 0), 0) ?? 0;
    const bh = b.hits?.reduce((s, h) => s + (h.count ?? 0), 0) ?? 0;
    return bh - ah;
  });
  jsScanListEl.innerHTML = entries.filter((e) => (e.hits?.reduce((s, h) => s + (h.count ?? 0), 0) ?? 0) > 0).map((entry) => {
    const hitCount = entry.hits?.reduce((s, h) => s + (h.count ?? 0), 0) ?? 0;
    const status = entry.ok ? `HTTP ${entry.status ?? 200}` : entry.error ?? "fetch failed";
    const bytes = typeof entry.bytes === "number" ? `${entry.bytes} bytes` : "-";
    const hitsHtml = entry.hits?.length ? `<div class="scan-hits">${entry.hits.map((hit) => `
          <div class="hit">
            <div class="hit-title">
              <b>${escapeHtml(hit.title)}</b>
              <span class="${severityClass(hit.severity)}">${escapeHtml(hit.severity)} \xB7 ${hit.count}</span>
            </div>
            ${hit.examples?.length ? `<div class="hit-examples">${hit.examples.slice(0, 3).map((ex) => `<div class="mono">${escapeHtml(ex)}</div>`).join("")}</div>` : ""}
          </div>
        `).join("")}</div>` : '<div class="muted">\u65E0\u547D\u4E2D</div>';
    return `
      <div class="scan-item">
        <div class="row">
          <b class="mono">${escapeHtml(entry.url)}</b>
          <span class="pill">hits ${hitCount}</span>
        </div>
        <div class="meta">
          <span>${escapeHtml(status)}</span>
          <span>${escapeHtml(bytes)}</span>
        </div>
        ${hitsHtml}
      </div>
    `;
  }).join("");
}
function getSelectedTrace() {
  return currentBucket?.traces.find((trace) => trace.id === selectedTraceId) ?? currentBucket?.traces[0];
}
function getSelectedAnalysis() {
  const trace = getSelectedTrace();
  if (!trace) return void 0;
  return currentBucket?.analyses.find((analysis) => analysis.requestId === trace.id);
}
function downloadText(filename, content) {
  const blob = new Blob([content], { type: "text/plain;charset=utf-8" });
  const url = URL.createObjectURL(blob);
  const a = document.createElement("a");
  a.href = url;
  a.download = filename;
  a.click();
  URL.revokeObjectURL(url);
}
async function exportCurrentTrace(format) {
  const trace = getSelectedTrace();
  if (!trace) return;
  const response = await chrome.runtime.sendMessage({ type: "trace.export" /* ExportTrace */, traceId: trace.id, format });
  if (!response?.ok) {
    alert(`\u5BFC\u51FA\u5931\u8D25: ${String(response?.error ?? "unknown")}`);
    return;
  }
  downloadText(`auto-crypt-trace-${trace.id}.${format === "json" ? "json" : "md"}`, String(response.content));
}
async function applyMode() {
  if (!modeSelectEl) return;
  const mode = modeSelectEl.value;
  const response = await chrome.runtime.sendMessage({ type: "mode.set" /* SetMode */, mode });
  if (!response?.ok) {
    alert(`\u6A21\u5F0F\u5207\u6362\u5931\u8D25: ${String(response?.error ?? "unknown")}`);
    return;
  }
  updateMetaFromResponse(response);
  if (response.bucket) {
    renderBucket(response.bucket);
  } else {
    await refreshSnapshot();
  }
}
function renderEventList() {
  if (!eventListEl) return;
  const events = currentBucket?.events ?? [];
  if (!events.length) {
    eventListEl.innerHTML = '<div class="empty">\u6682\u65E0 Events\uFF08\u8BF7\u5728\u5DF2\u5F00\u59CB\u72B6\u6001\u4E0B\u89E6\u53D1\u4E00\u6B21\u8BF7\u6C42/\u52A0\u5BC6\u64CD\u4F5C\uFF09\u3002</div>';
    return;
  }

  function isDefinePropertyHook(hook) {
    const h = String(hook ?? "").toLowerCase();
    return h === "object.defineproperty" || h === "reflect.defineproperty";
  }
  function extractPropName(ev) {
    const raw = ev?.args?.[1]?.full ?? ev?.args?.[1]?.preview;
    if (raw === void 0 || raw === null) return "";
    let s = typeof raw === "string" ? raw : JSON.stringify(raw);
    s = String(s).trim();
    if ((s.startsWith("\"") && s.endsWith("\"")) || (s.startsWith("'") && s.endsWith("'"))) {
      s = s.slice(1, -1);
    }
    return s;
  }
  function extractDescriptorText(ev) {
    const raw = ev?.args?.[2]?.full ?? ev?.args?.[2]?.preview;
    if (raw === void 0 || raw === null) return "";
    if (typeof raw === "string") return raw;
    try {
      return JSON.stringify(raw);
    } catch {
      return String(raw);
    }
  }
  function descriptorHasAccessor(descriptorText) {
    const t = String(descriptorText ?? "").trim();
    if (!t) return false;
    const looksJson = (t.startsWith("{") && t.endsWith("}")) || (t.startsWith("[") && t.endsWith("]"));
    if (looksJson) {
      try {
        const obj = JSON.parse(t);
        if (obj && (obj.get || obj.set)) return true;
      } catch {
      }
    }
    return /\bget\b\s*:|\bset\b\s*:|\bgetter\b|\bsetter\b/i.test(t);
  }
  function propLooksSecurityRelevant(propName) {
    const p = String(propName ?? "").toLowerCase();
    if (!p) return false;
    return /(pass(word)?|token|jwt|session|secret|sign|signature|cipher|encrypt|decrypt|payload|data|key|iv|nonce|hmac|hash|aes|rsa)/i.test(p);
  }
  function shouldShowEventInList(ev) {
    if (ev?.type !== "hook.observed") return true;
    const hook = String(ev?.hook ?? "");
    if (!isDefinePropertyHook(hook)) return true;
    const prop = extractPropName(ev);
    const descText = extractDescriptorText(ev);
    if (descriptorHasAccessor(descText)) return true;
    if (propLooksSecurityRelevant(prop)) return true;
    return false;
  }

  const recent = events.slice().reverse().filter(shouldShowEventInList).slice(0, 20);
  if (!recent.length) {
    eventListEl.innerHTML = '<div class="empty">\u6682\u65E0 Events\uFF08\u5DF2\u9ED8\u8BA4\u9690\u85CF defineProperty \u566A\u58F0\uFF0C\u8BF7\u89E6\u53D1\u4E00\u6B21\u8BF7\u6C42/\u52A0\u5BC6\u64CD\u4F5C\uFF09\u3002</div>';
    return;
  }
  eventListEl.innerHTML = recent.map((ev) => {
    if (ev?.type !== "hook.observed") {
      return `
        <div class="event-item">
          <div class="row">
            <b>${escapeHtml(String(ev?.type ?? "event"))}</b>
            <span class="pill">${escapeHtml(formatTraceTime(ev?.ts))}</span>
          </div>
          <div class="event-body mono">${escapeHtml(String(ev?.url ?? ev?.method ?? ""))}</div>
        </div>
      `;
    }
    const hook = String(ev.hook ?? "unknown");
    const hint = String(ev.requestHintId ?? "");
    const args0 = ev.args?.[0]?.preview ? String(ev.args[0].preview) : "";
    const res0 = ev.result?.preview ? String(ev.result.preview) : "";
    const hasFull = Boolean(ev.result?.full) || Boolean(ev.args?.some((a) => a?.full));
    return `
      <div class="event-item">
        <div class="row">
          <b class="mono">${escapeHtml(hook)}</b>
          <span class="pill">${escapeHtml(formatTraceTime(ev.ts))}</span>
        </div>
        <div class="event-meta">
          ${hint ? `<span class="pill">hint ${escapeHtml(hint.slice(-8))}</span>` : '<span class="pill">hint -</span>'}
          <span class="pill">full ${hasFull ? "yes" : "no"}</span>
        </div>
        ${args0 || res0 ? `
          <details class="event-body">
            <summary>args/result preview</summary>
            ${args0 ? `<div class="mono"><b>arg0</b>: ${escapeHtml(args0)}</div>` : ""}
            ${res0 ? `<div class="mono" style="margin-top:6px"><b>result</b>: ${escapeHtml(res0)}</div>` : ""}
          </details>
        ` : ""}
      </div>
    `;
  }).join("");
}
function renderTraceList() {
  if (!traceListEl) return;
  if (!currentBucket || currentBucket.traces.length === 0) {
    lastRenderTraceListSignature = "";
    traceListEl.innerHTML = '<div class="empty">\u5F53\u524D tab \u8FD8\u6CA1\u6709\u6355\u83B7\u5230\u8BF7\u6C42 Trace\u3002</div>';
    return;
  }
  const selected = getSelectedTrace();
  if (!selectedTraceId && selected) selectedTraceId = selected.id;
  const traces = currentBucket.traces.slice().reverse();
  const listSig = traces.map((trace) => {
    const analysis = currentBucket?.analyses.find((item) => item.requestId === trace.id);
    const top = analysis?.firstHopCandidates?.[0];
    return `${trace.id}:${trace.ts ?? ""}:${trace.method ?? ""}:${trace.url ?? ""}:${trace.bodyKind ?? ""}:${top?.score ?? 0}:${top?.confidence ?? ""}`;
  }).join(",") + `|sel:${selectedTraceId ?? ""}`;
  if (listSig === lastRenderTraceListSignature) {
    return;
  }
  lastRenderTraceListSignature = listSig;
  traceListEl.innerHTML = traces.map((trace) => {
    const analysis = currentBucket?.analyses.find((item) => item.requestId === trace.id);
    const top = analysis?.firstHopCandidates[0];
    const topScore = top?.score ?? 0;
    const confidence = top?.confidence ?? analysis?.analysisConfidence ?? "low";
    const eventType = top?.hook ?? trace.method.toLowerCase();
    const capturedAt = formatTraceTime(trace.ts);
    return `
      <div class="trace-item ${trace.id === selectedTraceId ? "active" : ""}" data-trace-id="${trace.id}">
        <div class="row">
          <b>${escapeHtml(trace.method)} <span class="muted mono">${escapeHtml(trace.url)}</span></b>
          <span class="pill">${escapeHtml(trace.bodyKind)}</span>
        </div>
        <div class="row muted">
          <span>\u5B57\u6BB5\u6570 ${trace.bodyFields.length}</span>
          <span class="${scoreClass(topScore)}">\u5165\u53E3\u5206 ${topScore}</span>
          <span>\u7F6E\u4FE1 ${escapeHtml(confidence)}</span>
        </div>
        <div class="row muted">
          <span>\u4E8B\u4EF6 ${escapeHtml(eventType)}</span>
          <span>\u6355\u83B7 ${escapeHtml(capturedAt)}</span>
        </div>
      </div>`;
  }).join("");
  if (!traceListClickBound) {
    traceListEl.addEventListener("click", (evt) => {
      const target = evt.target;
      if (!(target instanceof Element)) return;
      const node = target.closest(".trace-item");
      if (!node) return;
      const traceId = node.getAttribute("data-trace-id");
      if (!traceId || traceId === selectedTraceId) return;
      selectedTraceId = traceId;
      renderTraceList();
      renderDetail();
    });
    traceListClickBound = true;
  }
}
function renderDetail() {
  if (!detailEl) return;
  const trace = getSelectedTrace();
  const analysis = getSelectedAnalysis();
  if (!trace) {
    detailEl.innerHTML = '<div class="empty">\u8FD8\u6CA1\u6709\u53EF\u5C55\u793A\u7684 Trace \u8BE6\u60C5\u3002</div>';
    return;
  }
  const pickPrimaryAlgo = (sigs) => {
    if (!Array.isArray(sigs) || sigs.length === 0) return void 0;
    const sorted = sigs.slice().sort((a, b) => {
      const confRank = (c) => c === "high" ? 3 : c === "medium" ? 2 : c === "low" ? 1 : 0;
      const r = confRank(b?.confidence) - confRank(a?.confidence);
      if (r !== 0) return r;
      return String(a?.source ?? "").localeCompare(String(b?.source ?? ""));
    });
    return sorted[0];
  };
  const pickCandidateByOrigin = (items, preferredOrigin) => {
    const list = Array.isArray(items) ? items : [];
    if (list.length === 0) return void 0;
    const norm = (o) => {
      const s = String(o ?? "").trim();
      if (!s) return "dynamic";
      return s;
    };
    const preferred = list.find((c) => norm(c?.origin) === preferredOrigin);
    return preferred ?? list[0];
  };
  const pickPrimaryKey = (keys) => pickCandidateByOrigin(keys, "dynamic") ?? pickCandidateByOrigin(keys, "js-scan");
  const pickPrimaryIv = (ivs) => pickCandidateByOrigin(ivs, "dynamic") ?? pickCandidateByOrigin(ivs, "js-scan");
  const pickFirstHop = (cands) => Array.isArray(cands) && cands.length ? cands[0] : void 0;
  const pickPreview = (items) => {
    const list = Array.isArray(items) ? items : [];
    const trimAndUnquote = (raw) => {
      let s = String(raw ?? "");
      s = s.trim();
      if (!s) return "";
      if ((s.startsWith('"') && s.endsWith('"')) || (s.startsWith("'") && s.endsWith("'"))) {
        s = s.slice(1, -1);
      }
      return s.trim();
    };
    const isNoisyToken = (raw) => {
      const s = trimAndUnquote(raw);
      if (!s) return true;
      const lower = s.toLowerCase();
      if (lower === "stringify" || lower === "encrypt" || lower === "decrypt" || lower === "parse" || lower === "encode" || lower === "decode") return true;
      // Common short method-like identifiers
      if (s.length <= 12) {
        if (/^[A-Za-z_$][A-Za-z0-9_$]*$/.test(s) && !/[0-9]/.test(s)) return true;
        if (/^[A-Za-z_$][A-Za-z0-9_$.]*$/.test(s) && s.includes(".") && !/[0-9]/.test(s)) return true;
      }
      return false;
    };
    const isMeaningful = (raw) => {
      const s = trimAndUnquote(raw);
      if (!s) return false;
      if (s.length < 2) return false;
      if (isNoisyToken(s)) return false;
      // Prefer structured previews (json objects/arrays), longer strings
      if (s.startsWith("{") || s.startsWith("[")) return true;
      if (s.length >= 16) return true;
      // If it contains separators, it's often more informative than a keyword.
      if (/[=:&]/.test(s)) return true;
      return true;
    };
    const meaningful = list.find((v) => isMeaningful(v?.preview));
    if (meaningful?.preview) return meaningful.preview;
    const fallback = list.find((v) => String(v?.preview ?? "").trim() && !isNoisyToken(v?.preview));
    return fallback?.preview;
  };
  const primaryAlgo = pickPrimaryAlgo(analysis?.algoSignatures ?? []);
  const primaryKey = pickPrimaryKey(analysis?.keyCandidates ?? []);
  const primaryIv = pickPrimaryIv(analysis?.ivCandidates ?? []);
  const firstHop = pickFirstHop(analysis?.firstHopCandidates ?? []);
  const plainPreview = pickPreview(analysis?.intermediateCandidates ?? []) ?? pickPreview(analysis?.keyCandidates ?? []) ?? pickPreview(analysis?.ivCandidates ?? []);
  const cipherPreview = trace?.bodyPreview ? JSON.stringify(trace.bodyPreview) : (trace?.bodyFields?.[0]?.transformed?.preview ?? trace?.bodyFields?.[0]?.original?.preview);
  const summaryCard = `
    <div class="card" style="margin-top:10px">
      <div class="row"><b>Summary</b><span class="pill">${escapeHtml(analysis?.analysisConfidence ?? "low")}</span></div>
      <div class="muted" style="margin-top:6px">
        ${primaryAlgo ? `<div><b>Algo</b>: <span class="mono">${escapeHtml(String(primaryAlgo.family ?? ""))}:${escapeHtml(String(primaryAlgo.name ?? ""))}</span> <span class="muted">(${escapeHtml(String(primaryAlgo.source ?? ""))}${primaryAlgo.confidence ? " / " + escapeHtml(String(primaryAlgo.confidence)) : ""})</span></div>` : `<div><b>Algo</b>: <span class="muted">(unknown)</span></div>`}
        ${firstHop ? `<div style="margin-top:4px"><b>First hop</b>: <span class="mono">${escapeHtml(String(firstHop.hook ?? ""))}</span> <span class="muted">score=${escapeHtml(String(firstHop.score ?? "-"))}</span></div>` : `<div style="margin-top:4px"><b>First hop</b>: <span class="muted">(none)</span></div>`}
        ${primaryKey ? `<div style="margin-top:4px"><b>Key</b>: <span class="mono">${escapeHtml(String(primaryKey.preview ?? ""))}</span> <span class="muted">(${escapeHtml(String(primaryKey.origin ?? "dynamic"))}${primaryKey.encodingHint ? " / " + escapeHtml(String(primaryKey.encodingHint)) : ""})</span></div>` : `<div style="margin-top:4px"><b>Key</b>: <span class="muted">(none)</span></div>`}
        ${primaryIv ? `<div style="margin-top:4px"><b>IV</b>: <span class="mono">${escapeHtml(String(primaryIv.preview ?? ""))}</span> <span class="muted">(${escapeHtml(String(primaryIv.origin ?? "dynamic"))}${primaryIv.encodingHint ? " / " + escapeHtml(String(primaryIv.encodingHint)) : ""})</span></div>` : `<div style="margin-top:4px"><b>IV</b>: <span class="muted">(none)</span></div>`}
        ${plainPreview ? `<div style="margin-top:6px"><b>Plain/Intermediate</b>: <span class="mono">${escapeHtml(String(plainPreview).slice(0, 220))}</span></div>` : ``}
        ${cipherPreview ? `<div style="margin-top:6px"><b>Cipher/Body</b>: <span class="mono">${escapeHtml(String(cipherPreview).slice(0, 220))}</span></div>` : ``}
      </div>
    </div>
  `;
  const renderFields = analysis?.suspiciousFields ?? trace.bodyFields;
  const fields = renderFields.length ? `<ul class="list">${renderFields.map((field) => `<li><span class="mono">${escapeHtml(field.fieldPath)}</span> \u2192 ${escapeHtml(field.transformed?.preview ?? field.original?.preview ?? "")} <span class="muted">score=${field.suspiciousScore}${field.firstHopHook ? ` \xB7 firstHop=${escapeHtml(field.firstHopHook)}` : ""}</span>${field.stages?.length ? `<br><span class="muted">stages=${escapeHtml(field.stages.map((stage) => `#${stage.sequence ?? "?"}:${stage.hook}[${stage.confidence ?? "low"}]`).join(" -> "))}</span>` : ""}<br><span class="muted">${escapeHtml(field.reasons.join("\uFF0C"))}</span></li>`).join("")}</ul>` : '<div class="empty">\u5F53\u524D\u8BF7\u6C42\u6CA1\u6709\u89E3\u6790\u51FA Body \u5B57\u6BB5\u3002</div>';
  const hops = analysis?.firstHopCandidates?.length ? `<ul class="list">${analysis.firstHopCandidates.slice(0, 5).map((item) => `<li><span class="mono">${escapeHtml(item.hook)}</span> <span class="${scoreClass(item.score)}">${item.score}</span> <span class="muted">[${escapeHtml(item.confidence ?? "low")}${item.matchedBy ? ` / ${escapeHtml(item.matchedBy)}` : ""}]</span><br><span class="muted">${escapeHtml(item.reasons.join("\uFF0C"))}</span></li>`).join("")}</ul>` : '<div class="empty">\u8FD8\u6CA1\u6709\u7B2C\u4E00\u8DF3\u5019\u9009\u7ED3\u679C\u3002</div>';
  const renderCandidateGroup = (title, items, kindLabel, originFilter) => {
    const list = (Array.isArray(items) ? items : []).filter((v) => {
      if (!originFilter) return true;
      const origin = String(v?.origin ?? "").trim() || (kindLabel === "key" || kindLabel === "iv" ? "dynamic" : "intermediate");
      return origin === originFilter;
    });
    if (list.length === 0) {
      return `<div class="empty">${escapeHtml(title)}\uFF1A\u65E0</div>`;
    }
    const buildMetaLabel = (kind, origin, hint) => {
      const k = String(kind ?? "").trim();
      const o = String(origin ?? "").trim();
      const parts = [];
      // Avoid duplication like: intermediate / intermediate / plain
      if (k && (!o || o !== k)) parts.push(k);
      if (o) parts.push(o);
      if (hint) parts.push(String(hint).replace(/^\s*\/\s*/, ""));
      return parts.join(" / ");
    };
    return `
      <div class="card" style="margin-top:8px">
        <div class="row"><b>${escapeHtml(title)}</b><span class="pill">${list.length}</span></div>
        <ul class="list" style="margin-top:6px">
          ${list.slice(0, 10).map((v) => {
            const origin = String(v?.origin ?? "").trim() || (kindLabel === "key" || kindLabel === "iv" ? "dynamic" : "intermediate");
            const hint = v?.encodingHint ? String(v.encodingHint) : "";
            const meta = buildMetaLabel(kindLabel, origin, hint);
            return `<li><span class="mono">${escapeHtml(String(v?.preview ?? ""))}</span> <span class="muted">(${escapeHtml(meta)})</span></li>`;
          }).join("")}
        </ul>
      </div>
    `;
  };
  const anyKeyIv = (analysis?.keyCandidates?.length ?? 0) + (analysis?.ivCandidates?.length ?? 0);
  const anyIntermediate = analysis?.intermediateCandidates?.length ?? 0;
  const candidates = anyKeyIv || anyIntermediate ? `
    ${renderCandidateGroup("Dynamic Key Candidates", analysis?.keyCandidates ?? [], "key", "dynamic")}
    ${renderCandidateGroup("Dynamic IV Candidates", analysis?.ivCandidates ?? [], "iv", "dynamic")}
    ${renderCandidateGroup("Static Key Candidates", analysis?.keyCandidates ?? [], "key", "js-scan")}
    ${renderCandidateGroup("Static IV Candidates", analysis?.ivCandidates ?? [], "iv", "js-scan")}
    ${renderCandidateGroup("Intermediate Candidates", analysis?.intermediateCandidates ?? [], "intermediate", "intermediate")}
  ` : '<div class="empty">\u8FD8\u6CA1\u6709\u5019\u9009\u503C\u3002</div>';
  const algoSigs = analysis?.algoSignatures?.length ? `<ul class="list">${analysis.algoSignatures.slice(0, 12).map((s) => {
    const params = s.params ? ` \xB7 ${escapeHtml(JSON.stringify(s.params)).slice(0, 180)}` : "";
    return `<li><span class="mono">${escapeHtml(String(s.family))}:${escapeHtml(String(s.name))}</span> <span class="muted">(${escapeHtml(String(s.source))}${s.confidence ? " / " + escapeHtml(String(s.confidence)) : ""})</span>${params}${s.evidence ? `<br><span class="muted">${escapeHtml(String(s.evidence))}</span>` : ""}</li>`;
  }).join("")}</ul>` : '<div class="empty">\u6682\u65E0\u7B97\u6CD5\u6307\u7EB9\uFF08\u672A\u547D\u4E2D crypto \u5E93/\u9700\u8981\u8865\u9759\u6001\u626B\u63CF\uFF09\u3002</div>';
  detailEl.innerHTML = `
    <div class="row"><b>${escapeHtml(trace.method)}</b><span class="pill">${escapeHtml(trace.bodyKind)}</span></div>
    <p class="mono">${escapeHtml(trace.url)}</p>
    <div class="muted">\u5206\u6790\u7F6E\u4FE1\u5EA6\uFF1A${escapeHtml(analysis?.analysisConfidence ?? "low")}</div>
    ${summaryCard}
    <div class="actions">
      <button id="exportJsonBtn">\u5BFC\u51FA JSON</button>
      <button id="exportMdBtn" class="secondary">\u5BFC\u51FA Markdown</button>
    </div>
    <h3>\u8C03\u7528\u94FE\u89C6\u56FE</h3>
    <div class="muted">\u5173\u8054\u4E8B\u4EF6\uFF1A${analysis?.linkedEventCount ?? 0} \xB7 \u8FD1\u90BB\u4E8B\u4EF6\uFF1A${analysis?.nearbyEventCount ?? 0}</div>
    ${renderCallChain(analysis?.callChain)}
    <h3>Body \u5B57\u6BB5</h3>
    ${fields}
    <h3>\u7B2C\u4E00\u8DF3\u5019\u9009</h3>
    ${hops}
    <h3>\u7B97\u6CD5/\u5E93\u6307\u7EB9</h3>
    ${algoSigs}
    <h3>\u5019\u9009 key / \u4E2D\u95F4\u503C</h3>
    ${candidates}`;
  document.getElementById("exportJsonBtn")?.addEventListener("click", () => exportCurrentTrace("json"));
  document.getElementById("exportMdBtn")?.addEventListener("click", () => exportCurrentTrace("markdown"));
}
function renderBucket(bucket) {
  const normalizedBucket = {
    traces: Array.isArray(bucket?.traces) ? bucket.traces : [],
    events: Array.isArray(bucket?.events) ? bucket.events : [],
    analyses: Array.isArray(bucket?.analyses) ? bucket.analyses : [],
    mode: typeof bucket?.mode === "string" ? bucket.mode : "passive"
  };
  const nextSelected = selectedTraceId && normalizedBucket.traces.some((trace) => trace.id === selectedTraceId) ? selectedTraceId : normalizedBucket.traces.length ? normalizedBucket.traces[normalizedBucket.traces.length - 1].id : null;
  currentBucket = normalizedBucket;
  selectedTraceId = nextSelected;
  if (traceCountEl) traceCountEl.textContent = String(normalizedBucket.traces.length);
  if (eventCountEl) eventCountEl.textContent = String(normalizedBucket.events.length);
  if (modeValueEl) modeValueEl.textContent = normalizedBucket.mode;
  if (modeSelectEl) modeSelectEl.value = normalizedBucket.mode;
  renderEventList();
  renderTraceList();
  renderDetail();
}
function updateMetaFromResponse(response) {
  collectorEnabled = Boolean(response?.collectorEnabled);
  currentPageUrl = String(response?.currentTab?.url ?? currentPageUrl ?? "");
  samplingBoostEnabled = Boolean(response?.samplingBoostEnabled ?? samplingBoostEnabled);
  if (response?.jsScan !== void 0) {
    lastJsScan = response.jsScan;
  }
  renderCollectorState();
  renderSamplingBoostState();
  renderJsScanResult(lastJsScan);
}
async function refreshSnapshot() {
  const response = await chrome.runtime.sendMessage({ type: "collector.status" /* CollectorStatus */ });
  if (!response?.ok || !response.bucket) {
    if (detailEl) {
      detailEl.innerHTML = `<div class="empty">\u8BFB\u53D6\u72B6\u6001\u5931\u8D25\uFF1A${escapeHtml(String(response?.error ?? "unknown error"))}</div>`;
    }
    return;
  }
  updateMetaFromResponse(response);
  renderBucket(response.bucket);
}
async function reanalyzeCurrentTrace() {
  const trace = getSelectedTrace();
  if (!trace) return;
  await chrome.runtime.sendMessage({ type: "analyze.trace" /* AnalyzeTrace */, traceId: trace.id });
  await refreshSnapshot();
}
async function startCollector() {
  const response = await chrome.runtime.sendMessage({ type: "collector.start" /* CollectorStart */ });
  if (!response?.ok) {
    alert(`\u5F00\u59CB\u5931\u8D25: ${String(response?.error ?? "unknown")}`);
    return;
  }
  updateMetaFromResponse(response);
  await refreshSnapshot();
}
async function stopCollector() {
  const response = await chrome.runtime.sendMessage({ type: "collector.stop" /* CollectorStop */ });
  if (!response?.ok) {
    alert(`\u505C\u6B62\u5931\u8D25: ${String(response?.error ?? "unknown")}`);
    return;
  }
  updateMetaFromResponse(response);
  await refreshSnapshot();
}
if (canInitPanelCore()) {
  refreshBtn.addEventListener("click", refreshSnapshot);
  analyzeBtn.addEventListener("click", reanalyzeCurrentTrace);
  applyModeBtn.addEventListener("click", applyMode);
  startBtn.addEventListener("click", startCollector);
  stopBtn.addEventListener("click", stopCollector);
  renderCollectorState();
  renderSamplingBoostState();
  renderJsScanResult(null);
  refreshSnapshot().catch((error) => {
    if (detailEl) {
      detailEl.innerHTML = `<div class="empty">\u521D\u59CB\u5316\u5931\u8D25\uFF1A${escapeHtml(String(error))}</div>`;
    }
  });
} else {
  console.error("[auto_crypt] sidepanel required DOM nodes missing");
  if (detailEl) {
    detailEl.innerHTML = '<div class="empty">UI \u521D\u59CB\u5316\u5931\u8D25\uFF1A\u7F3A\u5C11\u5FC5\u9700 DOM \u8282\u70B9\u3002</div>';
  }
}
if (document.getElementById("aiPanel") && document.getElementById("aiChat") && document.getElementById("aiInput") && document.getElementById("aiSendBtn")) {
  var copilot = new AiCopilot();
  copilot.setContextGetter(() => {
    return {
      trace: getSelectedTrace(),
      analysis: getSelectedAnalysis(),
      events: currentBucket?.events || [],
      jsScan: lastJsScan || void 0
    };
  });
}
//# sourceMappingURL=index.js.map
