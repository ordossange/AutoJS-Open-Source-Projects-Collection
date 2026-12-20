// src/shared/store/index.ts
function scopeKey(scope) {
  return `${scope.tabId}:${scope.frameId}`;
}
function dedupeById(items) {
  const seen = /* @__PURE__ */ new Set();
  const output = [];
  for (const item of items) {
    if (seen.has(item.id)) continue;
    seen.add(item.id);
    output.push(item);
  }
  return output;
}
var TraceStore = class {
  buckets = /* @__PURE__ */ new Map();
  tabRevisions = /* @__PURE__ */ new Map();
  mergedTabBucketCache = /* @__PURE__ */ new Map();
  maxEventsPerBucket = 300;
  bumpTabRevision(tabId) {
    const next = (this.tabRevisions.get(tabId) ?? 0) + 1;
    this.tabRevisions.set(tabId, next);
    this.mergedTabBucketCache.delete(tabId);
  }
  getTabRevision(tabId) {
    return this.tabRevisions.get(tabId) ?? 0;
  }
  getOrCreate(scope) {
    const key = scopeKey(scope);
    let bucket = this.buckets.get(key);
    if (!bucket) {
      bucket = {
        scope,
        mode: "passive",
        samplingBoostEnabled: false,
        samplingBoostExpireTs: 0,
        deepTraceEnabled: true,
        events: [],
        traces: [],
        analyses: []
      };
      this.buckets.set(key, bucket);
      this.bumpTabRevision(scope.tabId);
    }
    return bucket;
  }
  getBucketsByTab(tabId) {
    return Array.from(this.buckets.values()).filter((bucket) => bucket.scope.tabId === tabId);
  }
  deleteBucket(tabId) {
    let deleted = false;
    for (const key of Array.from(this.buckets.keys())) {
      if (key.startsWith(`${tabId}:`)) {
        this.buckets.delete(key);
        deleted = true;
      }
    }
    if (deleted) {
      this.bumpTabRevision(tabId);
    }
  }
  getMergedTabBucket(tabId) {
    const currentRevision = this.getTabRevision(tabId);
    const cached = this.mergedTabBucketCache.get(tabId);
    if (cached && cached.revision === currentRevision) {
      return cached.bucket;
    }
    const buckets = this.getBucketsByTab(tabId);
    let merged;
    if (buckets.length === 0) {
      merged = this.getOrCreate({ tabId, frameId: 0, url: void 0 });
      this.mergedTabBucketCache.set(tabId, { revision: this.getTabRevision(tabId), bucket: merged });
      return merged;
    }
    const scope = {
      tabId,
      frameId: 0,
      url: buckets.find((bucket) => bucket.scope.frameId === 0)?.scope.url ?? buckets[0]?.scope.url
    };
    const modePriority = ["freeze", "enhanced", "passive"];
    const mode = modePriority.find((candidate) => buckets.some((bucket) => bucket.mode === candidate)) ?? "passive";
    const events = dedupeById(buckets.flatMap((bucket) => bucket.events)).sort((a, b) => a.ts - b.ts).slice(-this.maxEventsPerBucket);
    const traces = dedupeById(buckets.flatMap((bucket) => bucket.traces)).sort((a, b) => a.ts - b.ts).slice(-100);
    const analyses = dedupeById(buckets.flatMap((bucket) => bucket.analyses.map((analysis) => ({ id: analysis.requestId, analysis })))).map((item) => item.analysis).slice(-100);
    merged = {
      scope,
      mode,
      samplingBoostEnabled: buckets.some((b) => b.samplingBoostEnabled),
      samplingBoostExpireTs: Math.max(0, ...buckets.map((b) => Number(b.samplingBoostExpireTs ?? 0))),
      events,
      traces,
      analyses
    };
    this.mergedTabBucketCache.set(tabId, { revision: currentRevision, bucket: merged });
    return merged;
  }
  setMode(scope, mode) {
    const bucket = this.getOrCreate(scope);
    bucket.mode = mode;
    this.bumpTabRevision(scope.tabId);
    return bucket;
  }
  setModeForTab(tabId, mode) {
    const buckets = this.getBucketsByTab(tabId);
    if (buckets.length === 0) {
      this.getOrCreate({ tabId, frameId: 0, url: void 0 }).mode = mode;
    } else {
      buckets.forEach((bucket) => {
        bucket.mode = mode;
      });
    }
    this.bumpTabRevision(tabId);
    return this.getMergedTabBucket(tabId);
  }
  pushEvent(scope, event) {
    const bucket = this.getOrCreate(scope);
    bucket.events.push(event);
    if (event.type === "request.observed") {
      bucket.traces.push(event);
    }
    if (bucket.events.length > this.maxEventsPerBucket) {
      bucket.events = bucket.events.slice(-this.maxEventsPerBucket);
    }
    if (bucket.traces.length > 100) {
      bucket.traces = bucket.traces.slice(-100);
    }
    this.bumpTabRevision(scope.tabId);
    return bucket;
  }
  pushAnalysis(scope, analysis) {
    const bucket = this.getOrCreate(scope);
    bucket.analyses = [...bucket.analyses.filter((item) => item.requestId !== analysis.requestId), analysis].slice(-100);
    this.bumpTabRevision(scope.tabId);
    return bucket;
  }
  getRecentEvents(scope, limit = 80) {
    return this.getOrCreate(scope).events.slice(-limit);
  }
  getTrace(scope, traceId) {
    return this.getOrCreate(scope).traces.find((trace) => trace.id === traceId);
  }
  getTraceByTab(tabId, traceId) {
    return this.getMergedTabBucket(tabId).traces.find((trace) => trace.id === traceId);
  }
  setDeepTraceForTab(tabId, enabled) {
    const buckets = this.getBucketsByTab(tabId);
    if (buckets.length === 0) {
      this.getOrCreate({ tabId, frameId: 0, url: void 0 }).deepTraceEnabled = enabled;
      return;
    }
    buckets.forEach((bucket) => {
      bucket.deepTraceEnabled = enabled;
    });
    this.bumpTabRevision(tabId);
  }
  setSamplingBoostForTab(tabId, enabled, expireTs = 0) {
    const buckets = this.getBucketsByTab(tabId);
    if (buckets.length === 0) {
      const b = this.getOrCreate({ tabId, frameId: 0, url: void 0 });
      b.samplingBoostEnabled = enabled;
      b.samplingBoostExpireTs = enabled ? expireTs : 0;
      return;
    }
    buckets.forEach((bucket) => {
      bucket.samplingBoostEnabled = enabled;
      bucket.samplingBoostExpireTs = enabled ? expireTs : 0;
    });
    this.bumpTabRevision(tabId);
  }
};
var traceStore = new TraceStore();

// src/analyzer/index.ts
var taintPool = /* @__PURE__ */ new Map();
var TAINT_POOL_MAX = 400;
function taintKeyFromSnapshot(snapshot) {
  try {
    if (!snapshot) return void 0;
    if (snapshot.kind !== "string") return void 0;
    const p = (snapshot.preview || "").trim();
    if (!p) return void 0;
    return p.slice(0, 96);
  } catch {
    return void 0;
  }
}
function taintKeyFromField(field) {
  return taintKeyFromSnapshot(field.transformed) ?? taintKeyFromSnapshot(field.original);
}
function looksCipherLike(snapshot) {
  if (!snapshot) return false;
  if (snapshot.encodingHint === "json") return false;
  return snapshot.encodingHint === "base64" || snapshot.encodingHint === "hex" || snapshot.entropyHint === "high";
}
function looksPlainLike(snapshot) {
  if (!snapshot) return false;
  return snapshot.encodingHint === "json" || snapshot.encodingHint === "plain" || snapshot.encodingHint === "url-encoded";
}
function isLikelyLongCiphertext(snapshot) {
  if (!snapshot) return false;
  if (snapshot.kind !== "string") return false;
  if (snapshot.encodingHint !== "base64" && snapshot.encodingHint !== "hex") return false;
  const len = snapshot.length ?? snapshot.preview.length;
  return len >= 48;
}
function estimateDecodedBytesLen(snapshot) {
  if (snapshot.kind !== "string") return void 0;
  const len = snapshot.length ?? snapshot.preview.length;
  if (snapshot.encodingHint === "hex") return Math.floor(len / 2);
  if (snapshot.encodingHint === "base64") return Math.floor(len * 3 / 4);
  return void 0;
}
function isLikelyKeyOrIvLen(decodedBytesLen) {
  return decodedBytesLen === 12 || decodedBytesLen === 16 || decodedBytesLen === 24 || decodedBytesLen === 32;
}
function normalizeBase64Like(input) {
  return input.replace(/\s+/g, "").replace(/-/g, "+").replace(/_/g, "/");
}
function bodyBase64MayMatchCryptoSubtleOutput(field, event) {
  if (event.hook !== "crypto.subtle") return false;
  const meta = event.args?.[2];
  const metaPreview = String(meta?.preview ?? "");
  const m = metaPreview.match(/outputB64Prefix"?\s*:\s*"([^"]{8,})/);
  const outputB64Prefix = m?.[1];
  if (!outputB64Prefix) return false;
  const body = (field.transformed?.preview || field.original?.preview || "").trim();
  if (!body) return false;
  if ((field.transformed?.encodingHint ?? field.original?.encodingHint) !== "base64") return false;
  const bodyNorm = normalizeBase64Like(body);
  const prefixNorm = normalizeBase64Like(outputB64Prefix);
  return bodyNorm.startsWith(prefixNorm) || bodyNorm.includes(prefixNorm);
}
function previewContainsField(snapshot, field) {
  if (!snapshot) return false;
  const fieldPreview = field.transformed?.preview || field.original?.preview;
  if (!fieldPreview) return false;
  const probe = fieldPreview.slice(0, 24).trim();
  if (!probe) return false;
  return snapshot.preview.includes(probe);
}
function fieldHintMatches(event, field) {
  if (!event.fieldHints?.length) return false;
  return event.fieldHints.some((hint) => hint === field.fieldPath || hint.endsWith(`.${field.fieldPath}`));
}
function hookDistanceWeight(hook) {
  switch (hook) {
    case "json.stringify":
    case "formdata.append":
    case "urlsearchparams.append":
    case "urlsearchparams.set":
    case "urlsearchparams":
    case "xhr.send":
      return { score: 18, reason: "\u4E0E\u8BF7\u6C42 Body \u5199\u5165\u9636\u6BB5\u8DDD\u79BB\u8F83\u8FD1" };
    case "fetch":
    case "sendbeacon":
    case "xhr.open":
      return { score: 10, reason: "\u4E0E\u8BF7\u6C42\u53D1\u8D77\u9636\u6BB5\u76F8\u5173" };
    case "textencoder.encode":
    case "btoa":
    case "atob":
      return { score: 10, reason: "\u4E0E\u7F16\u7801\u8F6C\u6362\u9636\u6BB5\u76F8\u5173" };
    case "crypto.subtle":
    case "cryptojs.aes":
    case "cryptojs.kdf":
      return { score: 24, reason: "\u4E0E\u52A0\u5BC6/KDF \u8C03\u7528\u9AD8\u5EA6\u76F8\u5173" };
    case "cryptojs.enc.base64":
    case "cryptojs.enc.hex":
      return { score: 16, reason: "\u4E0E\u52A0\u5BC6\u7F16\u7801\u9636\u6BB5\u76F8\u5173" };
    default:
      return { score: 4, reason: "\u5904\u4E8E\u8F83\u8FDC\u7684\u4E0A\u6E38\u53D8\u6362\u9636\u6BB5" };
  }
}
function eventTouchesTraceShape(event, trace) {
  const haystacks = [event.result, ...event.args].map((item) => item?.preview || "").join(" ");
  if (!haystacks) return false;
  if (trace.url && haystacks.includes(trace.url.slice(0, 32))) return true;
  if (trace.method && haystacks.includes(trace.method)) return true;
  return false;
}
function inferConfidence(score, reasons, matchedBy) {
  if (score >= 88 && reasons.length >= 3 && matchedBy && matchedBy !== "shape") return "high";
  if (score >= 52) return "medium";
  return "low";
}
function getFieldBindingBoost(event, fieldMatched, previewMatched) {
  if (fieldMatched) {
    if (event.hook === "crypto.subtle") {
      return { score: 46, reason: "crypto.subtle \u4E8B\u4EF6 fieldHints \u5F3A\u547D\u4E2D\u76EE\u6807\u5B57\u6BB5", matchedBy: "fieldHints" };
    }
    if (event.hook === "textencoder.encode" || event.hook === "btoa" || event.hook === "atob") {
      return { score: 30, reason: "\u7F16\u7801\u8F6C\u6362\u4E8B\u4EF6 fieldHints \u547D\u4E2D\u76EE\u6807\u5B57\u6BB5", matchedBy: "fieldHints" };
    }
    return { score: 28, reason: "\u4E8B\u4EF6 fieldHints \u547D\u4E2D\u76EE\u6807\u5B57\u6BB5", matchedBy: "fieldHints" };
  }
  if (previewMatched) {
    if (event.hook === "crypto.subtle") {
      return { score: 34, reason: "crypto.subtle \u7ED3\u679C\u4E0E\u76EE\u6807\u5B57\u6BB5\u9884\u89C8\u5F3A\u5173\u8054", matchedBy: "preview" };
    }
    if (event.hook === "textencoder.encode" || event.hook === "btoa" || event.hook === "atob") {
      return { score: 20, reason: "\u7F16\u7801\u8F6C\u6362\u7ED3\u679C\u4E0E\u76EE\u6807\u5B57\u6BB5\u9884\u89C8\u5B58\u5728\u5173\u8054", matchedBy: "preview" };
    }
    return { score: 16, reason: "\u4E8B\u4EF6\u7ED3\u679C\u4E0E\u76EE\u6807\u5B57\u6BB5\u9884\u89C8\u5B58\u5728\u5173\u8054", matchedBy: "preview" };
  }
  return { score: 0 };
}
function scoreHookEvent(event, trace, suspiciousFields) {
  let score = 0;
  const reasons = [];
  let fieldPath;
  let matchedBy;
  const evTaintKey = event.taintId ?? taintKeyFromSnapshot(event.result);
  if (evTaintKey) {
    const taintMatchedField = suspiciousFields.find((f) => taintKeyFromField(f) === evTaintKey);
    if (taintMatchedField) {
      score += 80;
      const source = taintPool.get(evTaintKey) ?? event.taintSource ?? `${event.hook}#${event.id.slice(-6)}`;
      reasons.push(`\u6C61\u70B9\u547D\u4E2D\uFF1A\u8BF7\u6C42\u5B57\u6BB5 ${taintMatchedField.fieldPath} \u76F4\u63A5\u5305\u542B\u52A0\u5BC6\u8F93\u51FA (${source})`);
      matchedBy = "taint";
      fieldPath = taintMatchedField.fieldPath;
    }
  }
  const firstArg = event.args[0];
  const distance = hookDistanceWeight(event.hook);
  score += distance.score;
  reasons.push(distance.reason);
  if (looksPlainLike(firstArg)) {
    score += 18;
    reasons.push("\u8F93\u5165\u5F62\u6001\u66F4\u50CF\u660E\u6587/\u53EF\u8BFB\u4E2D\u95F4\u6001");
  }
  if (looksCipherLike(event.result)) {
    score += 22;
    reasons.push("\u8F93\u51FA\u5F62\u6001\u66F4\u50CF\u5BC6\u6587/\u9AD8\u71B5\u7F16\u7801\u7ED3\u679C");
  }
  if (event.hook === "crypto.subtle") {
    const bodyField = suspiciousFields.find((f) => f.fieldPath === "$") ?? suspiciousFields[0];
    if (bodyField && bodyBase64MayMatchCryptoSubtleOutput(bodyField, event)) {
      score += 34;
      reasons.push("crypto.subtle \u8F93\u51FA\u4E0E\u8BF7\u6C42 body(base64) \u524D\u7F00\u5339\u914D\uFF0C\u5F3A\u6307\u793A\u4E3A\u771F\u5B9E\u52A0\u5BC6\u70B9");
      matchedBy = matchedBy ?? "shape";
      fieldPath = fieldPath ?? bodyField.fieldPath;
    }
  }
  if (event.requestHintId && trace.requestHintId && event.requestHintId === trace.requestHintId) {
    const hintBonus = trace.__requestHintShared ? 8 : 20;
    score += hintBonus;
    reasons.push(trace.__requestHintShared ? "requestHint \u53EF\u80FD\u88AB\u591A\u4E2A\u8BF7\u6C42\u5171\u4EAB\uFF0C\u5F31\u5316\u52A0\u6743" : "\u4E8B\u4EF6\u4E0E\u672C\u6B21\u8BF7\u6C42\u5171\u4EAB\u540C\u4E00 requestHint");
    matchedBy = matchedBy ?? "requestHint";
  }
  if (trace.stack && event.stack && trace.stack.split("\n")[0] === event.stack.split("\n")[0]) {
    score += 12;
    reasons.push("\u4E0E\u8BF7\u6C42\u8C03\u7528\u5806\u6808\u9996\u5E27\u5B58\u5728\u4EA4\u96C6");
    matchedBy = matchedBy ?? "stack";
  }
  if (eventTouchesTraceShape(event, trace)) {
    score += 8;
    reasons.push("\u4E8B\u4EF6\u9884\u89C8\u4E0E\u8BF7\u6C42\u5F62\u6001\u5B58\u5728\u76F4\u63A5\u4EA4\u96C6");
    matchedBy = matchedBy ?? "shape";
  }
  const hintedField = fieldPath ? void 0 : suspiciousFields.find((field) => fieldHintMatches(event, field));
  const previewField = fieldPath || hintedField ? void 0 : suspiciousFields.find((field) => previewContainsField(firstArg, field) || previewContainsField(event.result, field));
  const binding = getFieldBindingBoost(event, Boolean(hintedField), Boolean(previewField));
  if (hintedField || previewField) {
    const targetField = hintedField ?? previewField;
    fieldPath = targetField?.fieldPath;
    score += binding.score;
    if (binding.reason) reasons.push(binding.reason.replace("\u76EE\u6807\u5B57\u6BB5", targetField?.fieldPath ?? "\u76EE\u6807\u5B57\u6BB5"));
    matchedBy = binding.matchedBy ?? matchedBy;
  }
  if ((event.hook === "crypto.subtle" || event.hook === "textencoder.encode" || event.hook === "btoa" || event.hook === "atob") && fieldPath) {
    score += event.hook === "crypto.subtle" ? 14 : 6;
    reasons.push(event.hook === "crypto.subtle" ? "\u5B57\u6BB5\u7ED1\u5B9A\u547D\u4E2D\u539F\u751F\u52A0\u5BC6\u9636\u6BB5\uFF0C\u989D\u5916\u5F3A\u52A0\u6743" : "\u5B57\u6BB5\u7ED1\u5B9A\u547D\u4E2D\u5173\u952E\u7F16\u7801/\u52A0\u5BC6\u9636\u6BB5\uFF0C\u989D\u5916\u52A0\u6743");
  }
  if (!fieldPath && !event.requestHintId && !event.stack) {
    score -= 14;
    reasons.push("\u7F3A\u5C11\u5B57\u6BB5\u547D\u4E2D\u3001requestHint \u4E0E\u5806\u6808\u652F\u6491\uFF0C\u964D\u6743");
  }
  if (event.hook === "eval" || event.hook === "function") {
    score -= 6;
    reasons.push("\u52A8\u6001\u6267\u884C\u7C7B Hook \u566A\u58F0\u8F83\u9AD8\uFF0C\u8F7B\u5EA6\u964D\u6743");
  }
  score = Math.max(0, Math.min(100, score));
  const confidence = inferConfidence(score, reasons, matchedBy);
  return {
    eventId: event.id,
    hook: event.hook,
    score,
    reasons,
    fieldPath,
    requestId: trace.id,
    confidence,
    matchedBy,
    ts: event.ts
  };
}
function buildSuspiciousFields(trace) {
  return trace.bodyFields.map((field) => {
    const next = { ...field, reasons: [...field.reasons] };
    if (looksPlainLike(field.original) && looksCipherLike(field.transformed)) {
      next.suspiciousScore += 40;
      next.reasons.push("\u5B57\u6BB5\u7591\u4F3C\u7ECF\u5386\u4E86\u660E\u6587\u5230\u5BC6\u6587\u7684\u5F62\u6001\u7A81\u53D8");
    }
    if ((field.transformed?.length ?? 0) > (field.original?.length ?? 0) * 1.5) {
      next.suspiciousScore += 20;
      next.reasons.push("\u5B57\u6BB5\u957F\u5EA6\u663E\u8457\u589E\u957F");
    }
    return next;
  });
}
function priorityForStageHook(hook) {
  switch (hook) {
    case "json.stringify":
    case "formdata.append":
    case "urlsearchparams.append":
    case "urlsearchparams.set":
    case "urlsearchparams":
      return 1;
    case "textencoder.encode":
    case "btoa":
    case "atob":
      return 2;
    case "crypto.subtle":
      return 3;
    case "xhr.send":
    case "fetch":
    case "sendbeacon":
      return 4;
    default:
      return 5;
  }
}
function normalizeStageSequence(stages, trace) {
  const sorted = stages.slice().sort((a, b) => {
    const seqDiff = (a.sequence ?? 99) - (b.sequence ?? 99);
    if (seqDiff !== 0) return seqDiff;
    const tsDiff = (a.ts ?? trace.ts) - (b.ts ?? trace.ts);
    if (tsDiff !== 0) return tsDiff;
    return b.score - a.score;
  });
  let lastTs = -Infinity;
  return sorted.map((stage, index) => {
    const safeTs = stage.ts ?? trace.ts;
    const adjustedTs = safeTs < lastTs ? lastTs : safeTs;
    lastTs = adjustedTs;
    return {
      ...stage,
      ts: adjustedTs,
      sequence: index + 1
    };
  });
}
function buildFieldStages(field, candidates, trace) {
  const related = candidates.filter((candidate) => candidate.fieldPath === field.fieldPath).sort((a, b) => {
    const priorityDiff = priorityForStageHook(a.hook) - priorityForStageHook(b.hook);
    if (priorityDiff !== 0) return priorityDiff;
    const tsDiff = (a.ts ?? trace.ts) - (b.ts ?? trace.ts);
    if (tsDiff !== 0) return tsDiff;
    return b.score - a.score;
  });
  if (related.length === 0) return void 0;
  const picked = /* @__PURE__ */ new Map();
  for (const candidate of related) {
    const priority = priorityForStageHook(candidate.hook);
    const existing = picked.get(priority);
    if (!existing) {
      picked.set(priority, candidate);
      continue;
    }
    const existingDelta = Math.abs((existing.ts ?? trace.ts) - trace.ts);
    const currentDelta = Math.abs((candidate.ts ?? trace.ts) - trace.ts);
    if (candidate.score > existing.score || candidate.score === existing.score && currentDelta < existingDelta) {
      picked.set(priority, candidate);
    }
  }
  const stages = Array.from(picked.entries()).sort((a, b) => a[0] - b[0]).map(([priority, candidate]) => ({
    eventId: candidate.eventId,
    hook: candidate.hook,
    score: candidate.score,
    confidence: candidate.confidence,
    matchedBy: candidate.matchedBy,
    detail: candidate.reasons.join("\uFF1B"),
    ts: candidate.ts,
    sequence: priority
  }));
  return normalizeStageSequence(stages, trace);
}
function bindFieldFirstHop(suspiciousFields, candidates, trace) {
  return suspiciousFields.map((field) => {
    const matched = candidates.filter((candidate) => candidate.fieldPath === field.fieldPath).sort((a, b) => b.score - a.score)[0];
    const stages = buildFieldStages(field, candidates, trace);
    if (!matched) {
      return stages ? { ...field, stages } : field;
    }
    return {
      ...field,
      firstHopEventId: matched.eventId,
      firstHopHook: matched.hook,
      stages,
      suspiciousScore: field.suspiciousScore + Math.min(20, Math.floor(matched.score / 5)),
      reasons: [
        ...field.reasons,
        `\u5B57\u6BB5\u9996\u8DF3\u5019\u9009\u547D\u4E2D ${matched.hook}#${matched.eventId.slice(-6)} (${matched.confidence ?? "low"})`,
        ...stages && stages.length > 1 ? [`\u5B57\u6BB5\u9636\u6BB5\u94FE\u5DF2\u8BC6\u522B ${stages.map((stage) => stage.hook).join(" -> ")}`] : []
      ]
    };
  });
}
function buildCallChain(trace, suspiciousFields, candidates, hookEventById) {
  const nodes = [];
  function addTaintParamNodes(parentEventId, ev, baseDepth) {
    if (ev.hook === "cryptojs.aes") {
      const op = String(ev.args?.[0]?.preview ?? "").toLowerCase();
      const msg = ev.args?.[1];
      const key = ev.args?.[2];
      const iv = ev.args?.[3];
      if (key) {
        nodes.push({
          id: `param:${parentEventId}:key`,
          label: "Key Candidate",
          kind: "candidate",
          depth: baseDepth + 1,
          flags: { taint: true },
          detail: `from ${ev.hook}.${op || "encrypt/decrypt"} arg#2 \xB7 ${key.preview}`
        });
      }
      if (iv) {
        nodes.push({
          id: `param:${parentEventId}:iv`,
          label: "IV Candidate",
          kind: "candidate",
          depth: baseDepth + 1,
          flags: { taint: true },
          detail: `from ${ev.hook}.${op || "encrypt/decrypt"} arg#3 \xB7 ${iv.preview}`
        });
      }
      if (msg) {
        nodes.push({
          id: `param:${parentEventId}:data`,
          label: op === "decrypt" ? "Ciphertext/Input" : "Plaintext/Input",
          kind: "candidate",
          depth: baseDepth + 1,
          flags: { taint: true },
          detail: `from ${ev.hook}.${op || "encrypt/decrypt"} arg#1 \xB7 ${msg.preview}`
        });
      }
    }
    if (ev.hook === "crypto.subtle") {
      const method = ev.args?.[0];
      const alg = ev.args?.[1];
      const keyOrParam = ev.args?.[2];
      if (method) {
        nodes.push({
          id: `param:${parentEventId}:method`,
          label: "Crypto Method",
          kind: "candidate",
          depth: baseDepth + 1,
          flags: { taint: true },
          detail: `from crypto.subtle arg#0 \xB7 ${method.preview}`
        });
      }
      if (alg) {
        nodes.push({
          id: `param:${parentEventId}:alg`,
          label: "Algorithm",
          kind: "candidate",
          depth: baseDepth + 1,
          flags: { taint: true },
          detail: `from crypto.subtle arg#1 \xB7 ${alg.preview}`
        });
      }
      if (keyOrParam) {
        nodes.push({
          id: `param:${parentEventId}:keyhint`,
          label: "Key/Params",
          kind: "candidate",
          depth: baseDepth + 1,
          flags: { taint: true },
          detail: `from crypto.subtle arg#2 \xB7 ${keyOrParam.preview}`
        });
      }
    }
  }
  for (const field of suspiciousFields.slice(0, 5)) {
    const hasTaintStage = Boolean(field.stages?.some((s) => s.matchedBy === "taint"));
    nodes.push({
      id: `field:${field.fieldPath}`,
      label: field.fieldPath,
      kind: "field",
      depth: 0,
      score: field.suspiciousScore,
      flags: hasTaintStage ? { taint: true } : void 0,
      detail: field.reasons.join("\uFF1B") || field.transformed?.preview || field.original?.preview
    });
    if (field.stages?.length) {
      for (const stage of field.stages) {
        const isTaint = stage.matchedBy === "taint";
        const hookDetail = `#${stage.sequence ?? "?"} \xB7 ${stage.confidence ?? "low"} \xB7 ${stage.matchedBy ?? "unknown"} \xB7 ${stage.detail ?? ""}`;
        nodes.push({
          id: `hook:${stage.eventId}`,
          label: stage.hook,
          kind: "hook",
          depth: 1,
          score: stage.score,
          flags: isTaint ? { taint: true } : void 0,
          detail: hookDetail
        });
        if (isTaint) {
          const ev = hookEventById.get(stage.eventId);
          if (ev) addTaintParamNodes(stage.eventId, ev, 1);
        }
      }
      continue;
    }
    const related = candidates.find((candidate) => candidate.fieldPath === field.fieldPath) ?? (field.firstHopEventId ? candidates.find((candidate) => candidate.eventId === field.firstHopEventId) : void 0);
    if (related) {
      const isTaint = related.matchedBy === "taint";
      const detail = `${related.confidence ?? "low"} \xB7 ${related.matchedBy ?? "unknown"} \xB7 ${related.reasons.join("\uFF1B")}`;
      nodes.push({
        id: `hook:${related.eventId}`,
        label: related.hook,
        kind: "hook",
        depth: 1,
        score: related.score,
        flags: isTaint ? { taint: true } : void 0,
        detail
      });
      if (isTaint) {
        const ev = hookEventById.get(related.eventId);
        if (ev) addTaintParamNodes(related.eventId, ev, 1);
      }
    }
  }
  if (nodes.length === 0) {
    for (const candidate of candidates.slice(0, 3)) {
      const isTaint = candidate.matchedBy === "taint";
      nodes.push({
        id: `hook:${candidate.eventId}`,
        label: candidate.hook,
        kind: "hook",
        depth: 0,
        score: candidate.score,
        flags: isTaint ? { taint: true } : void 0,
        detail: `${candidate.confidence ?? "low"} \xB7 ${candidate.reasons.join("\uFF1B")}`
      });
      if (isTaint) {
        const ev = hookEventById.get(candidate.eventId);
        if (ev) addTaintParamNodes(candidate.eventId, ev, 0);
      }
    }
  }
  nodes.push({
    id: `request:${trace.id}`,
    label: `${trace.method} ${trace.bodyKind}`,
    kind: "candidate",
    depth: 0,
    detail: trace.url
  });
  return nodes;
}
function deriveAlgoSignaturesFromEvents(events) {
  const out = [];
  for (const ev of events) {
    if (ev.hook === "crypto.subtle") {
      const method = String(ev.args?.[0]?.preview ?? "").toLowerCase();
      const algPreview = String(ev.args?.[1]?.preview ?? "");
      const m = algPreview.match(/"name"\s*:\s*"([A-Za-z0-9_-]+)"/) || algPreview.match(/\bname\b.*?([A-Za-z0-9_-]{3,})/);
      const name = m?.[1] || "WebCrypto";
      const family = method.includes("digest") ? "hash" : method.includes("sign") ? "mac" : method.includes("derive") ? "kdf" : "sym";
      out.push({ source: "dynamic", family, name: String(name), confidence: "medium", evidence: `hook=crypto.subtle method=${method}` });
      continue;
    }
    if (ev.hook === "cryptojs.aes") {
      const op = String(ev.args?.[0]?.preview ?? "");
      out.push({ source: "dynamic", family: "sym", name: `CryptoJS.AES.${op || "encrypt/decrypt"}`, confidence: "high", evidence: "hook=cryptojs.aes" });
      continue;
    }
    if (ev.hook === "cryptojs.kdf") {
      const kdf = String(ev.args?.[0]?.preview ?? "KDF");
      out.push({ source: "dynamic", family: "kdf", name: `CryptoJS.${kdf}`, confidence: "high", evidence: "hook=cryptojs.kdf" });
      continue;
    }
    if (ev.hook === "wasm.instantiate" || ev.hook === "wasm.instantiateStreaming") {
      out.push({ source: "dynamic", family: "wasm", name: String(ev.hook), confidence: "low", evidence: "wasm loaded (may contain crypto)" });
      continue;
    }
    if (ev.hook === "sm.sm3") {
      out.push({ source: "dynamic", family: "hash", name: "SM3", confidence: "high", evidence: "hook=sm.sm3" });
      continue;
    }
    if (ev.hook === "sm.sm4") {
      out.push({ source: "dynamic", family: "sym", name: "SM4", confidence: "high", evidence: "hook=sm.sm4" });
      continue;
    }
    if (ev.hook === "sm.sm2") {
      out.push({ source: "dynamic", family: "asym", name: "SM2", confidence: "high", evidence: "hook=sm.sm2" });
      continue;
    }
    if (ev.hook === "hash.md5") {
      out.push({ source: "dynamic", family: "hash", name: "MD5", confidence: "high", evidence: "hook=hash.md5" });
      continue;
    }
    if (ev.hook === "hash.sha1") {
      out.push({ source: "dynamic", family: "hash", name: "SHA-1", confidence: "high", evidence: "hook=hash.sha1" });
      continue;
    }
    if (ev.hook === "hash.sha256") {
      out.push({ source: "dynamic", family: "hash", name: "SHA-256", confidence: "high", evidence: "hook=hash.sha256" });
      continue;
    }
    if (ev.hook === "rsa.jsencrypt") {
      const op = String(ev.args?.[0]?.preview ?? "encrypt/decrypt");
      out.push({ source: "dynamic", family: "asym", name: `RSA(JSEncrypt).${op}`, confidence: "high", evidence: "hook=rsa.jsencrypt" });
      continue;
    }
  }
  const seen = /* @__PURE__ */ new Set();
  return out.filter((s) => {
    const key = `${s.source}:${s.family}:${s.name}`;
    if (seen.has(key)) return false;
    seen.add(key);
    return true;
  });
}
function deriveAlgoSignaturesFromJsScan(jsScan) {
  const out = [];
  if (!jsScan.entries) return out;
  for (const entry of jsScan.entries) {
    if (!entry.hits) continue;
    for (const hit of entry.hits) {
      const titleLower = hit.title.toLowerCase();
      const idLower = hit.ruleId.toLowerCase();
      let family = "other";
      let name = hit.title;
      let matched = false;
      if (titleLower.includes("aes") || idLower.includes("aes")) {
        family = "sym";
        name = "AES";
        matched = true;
      } else if (titleLower.includes("des") || idLower.includes("des")) {
        family = "sym";
        name = "DES/3DES";
        matched = true;
      } else if (titleLower.includes("rsa") || idLower.includes("rsa")) {
        family = "asym";
        name = "RSA";
        matched = true;
      } else if (titleLower.includes("md5") || idLower.includes("md5")) {
        family = "hash";
        name = "MD5";
        matched = true;
      } else if (titleLower.includes("sha") || idLower.includes("sha")) {
        if (titleLower.includes("sha-1") || titleLower.includes("sha1")) name = "SHA-1";
        else if (titleLower.includes("sha-256") || titleLower.includes("sha256")) name = "SHA-256";
        else if (titleLower.includes("sha-512") || titleLower.includes("sha512")) name = "SHA-512";
        else name = "SHA";
        family = "hash";
        matched = true;
      } else if (titleLower.includes("pbkdf2") || idLower.includes("pbkdf2")) {
        family = "kdf";
        name = "PBKDF2";
        matched = true;
      } else if (titleLower.includes("sm2") || idLower.includes("sm2")) {
        family = "asym";
        name = "SM2";
        matched = true;
      } else if (titleLower.includes("sm3") || idLower.includes("sm3")) {
        family = "hash";
        name = "SM3";
        matched = true;
      } else if (titleLower.includes("sm4") || idLower.includes("sm4")) {
        family = "sym";
        name = "SM4";
        matched = true;
      } else if (titleLower.includes("cryptojs") || idLower.includes("cryptojs")) {
        family = "other";
        name = "CryptoJS";
        matched = true;
      } else if (titleLower.includes("jsencrypt") || idLower.includes("jsencrypt")) {
        family = "asym";
        name = "JSEncrypt";
        matched = true;
      }
      if (matched) {
        out.push({
          source: "static",
          family,
          name,
          confidence: "low",
          evidence: `Static match: ${hit.title} in ${entry.url.split("/").pop()}`
        });
      }
    }
  }
  const seen = /* @__PURE__ */ new Set();
  return out.filter((s) => {
    const key = `${s.family}:${s.name}`;
    if (seen.has(key)) return false;
    seen.add(key);
    return true;
  });
}
function inferAnalysisConfidence(candidates) {
  const top = candidates[0];
  if (!top) return "low";
  if (top.confidence === "high" && top.score >= 88) return "high";
  if (top.score >= 52) return "medium";
  return "low";
}
function analyzeTrace(trace, recentEvents, jsScan) {
  const hookEvents = [];
  const linkedHookEvents = [];
  const nearbyHookEvents = [];
  let hintRequestCount = 0;
  for (const event of recentEvents) {
    if (trace.requestHintId && event.type === "request.observed" && event.requestHintId === trace.requestHintId) {
      hintRequestCount += 1;
    }
    if (event.type !== "hook.observed") continue;
    hookEvents.push(event);
    if (event.requestHintId && trace.requestHintId && event.requestHintId === trace.requestHintId) {
      linkedHookEvents.push(event);
    }
    if (Math.abs(trace.ts - event.ts) <= 1500) {
      nearbyHookEvents.push(event);
    }
  }
  const baseFields = buildSuspiciousFields(trace).sort((a, b) => b.suspiciousScore - a.suspiciousScore);
  for (const ev of hookEvents) {
    if (ev.phase !== "after") continue;
    const key = ev.taintId ?? taintKeyFromSnapshot(ev.result);
    if (!key) continue;
    const source = ev.taintSource ?? `${ev.hook}#${ev.id.slice(-6)}`;
    if (!taintPool.has(key)) {
      taintPool.set(key, source);
      if (taintPool.size > TAINT_POOL_MAX) {
        const first = taintPool.keys().next().value;
        if (first) taintPool.delete(first);
      }
    }
  }
  const linkedIds = /* @__PURE__ */ new Set(linkedHookEvents.map((event) => event.id));
  const prioritizedHookEvents = linkedHookEvents.length > 0 ? [...linkedHookEvents, ...nearbyHookEvents.filter((event) => !linkedIds.has(event.id))] : nearbyHookEvents.length > 0 ? nearbyHookEvents : hookEvents;
  const cryptoPreferredEvents = [...prioritizedHookEvents].sort((a, b) => (b.hook === "crypto.subtle" ? 1 : 0) - (a.hook === "crypto.subtle" ? 1 : 0));
  const candidateSnapshots = cryptoPreferredEvents.flatMap((event) => [event.result, ...event.args]).filter(Boolean);

  // Prefer dynamic key/iv-like values from crypto hooks.
  // Keep objects UI-compatible: { preview: string, encodingHint?: string }.
  const __dedupeCandidateList = (items) => {
    const seen = /* @__PURE__ */ new Set();
    const out = [];
    for (const item of items) {
      const p = String(item?.preview ?? "").trim();
      if (!p) continue;
      const hint = String(item?.encodingHint ?? "");
      const norm = hint === "hex" ? p.replace(/^0x/i, "").replace(/\s+/g, "").toLowerCase() : hint === "base64" ? normalizeBase64Like(p) : p;
      const key = `${hint}:${norm}`;
      if (seen.has(key)) continue;
      seen.add(key);
      out.push(item);
    }
    return out;
  };
  const __isHexLike = (s) => {
    const t = s.replace(/^0x/i, "").replace(/\s+/g, "");
    return t.length >= 24 && t.length <= 128 && t.length % 2 === 0 && /^[0-9a-fA-F]+$/.test(t);
  };
  const __isBase64Like = (s) => {
    const t = s.replace(/\s+/g, "");
    if (t.length < 16 || t.length > 256) return false;
    return /^[A-Za-z0-9+/_-]+={0,2}$/.test(t);
  };
  const __bytesToHex = (bytes) => {
    let out = "";
    for (const b of bytes) out += (b & 255).toString(16).padStart(2, "0");
    return out;
  };
  const __tryExtractUint8Hex = (preview) => {
    const p = String(preview ?? "");
    const m = p.match(/\[([^\]]{1,800})\]/);
    if (!m) return void 0;
    const parts = m[1].split(/\s*,\s*/).filter(Boolean);
    if (parts.length < 8 || parts.length > 64) return void 0;
    const bytes = [];
    for (const part of parts) {
      const n = Number(part);
      if (!Number.isFinite(n)) return void 0;
      bytes.push(n);
    }
    return { hex: __bytesToHex(bytes), bytesLen: bytes.length };
  };
  const __tryExtractCryptoJsWordArrayHex = (preview) => {
    const p = String(preview ?? "");
    const sigM = p.match(/\bsigBytes\s*[:=]\s*(\d{1,4})\b/);
    const wordsM = p.match(/\bwords\s*[:=]\s*\[([^\]]{1,2000})\]/);
    const sigBytes = sigM ? Number(sigM[1]) : void 0;
    if (!wordsM) return void 0;
    const raw = wordsM[1].split(/\s*,\s*/).filter(Boolean);
    if (raw.length < 2) return void 0;
    const words = [];
    for (const part of raw.slice(0, 64)) {
      const n = Number(part);
      if (!Number.isFinite(n)) return void 0;
      words.push(n >>> 0);
    }
    const bytes = [];
    for (const w of words) {
      bytes.push(w >>> 24 & 255, w >>> 16 & 255, w >>> 8 & 255, w & 255);
    }
    const want = typeof sigBytes === "number" && sigBytes > 0 ? Math.min(sigBytes, bytes.length) : bytes.length;
    if (want < 12) return void 0;
    return { hex: __bytesToHex(bytes.slice(0, want)), bytesLen: want };
  };
  const __pickKeyIvByDecodedLen = (snapshot, role) => {
    if (!snapshot) return { key: false, iv: false, bytesLen: void 0 };
    const hint = snapshot.encodingHint;
    if (hint !== "hex" && hint !== "base64") return { key: false, iv: false, bytesLen: void 0 };
    const decodedLen = estimateDecodedBytesLen(snapshot);
    if (!decodedLen) return { key: false, iv: false, bytesLen: void 0 };
    const isKey = decodedLen === 16 || decodedLen === 24 || decodedLen === 32;
    const isIv = decodedLen === 12 || decodedLen === 16;
    if (role === "key") return { key: isKey || isLikelyKeyOrIvLen(decodedLen), iv: false, bytesLen: decodedLen };
    if (role === "iv") return { key: false, iv: isIv, bytesLen: decodedLen };
    return { key: isKey, iv: isIv, bytesLen: decodedLen };
  };
  const __dynKeyScored = [];
  const __dynIvScored = [];
  const __pushDyn = (arr, snap, bytesLen, score) => {
    if (!snap?.preview) return;
    arr.push({ snap, bytesLen: bytesLen ?? 0, score: score ?? 0 });
  };
  const __trimAndUnquote = (raw) => {
    let s = String(raw ?? "");
    s = s.trim();
    if (!s) return "";
    if ((s.startsWith('"') && s.endsWith('"')) || (s.startsWith("'") && s.endsWith("'"))) {
      s = s.slice(1, -1);
    }
    return s.trim();
  };
  const __isNoisyPreviewToken = (raw) => {
    const s = __trimAndUnquote(raw);
    if (!s) return true;
    const lower = s.toLowerCase();
    if (lower === "stringify" || lower === "encrypt" || lower === "decrypt" || lower === "parse" || lower === "encode" || lower === "decode") {
      return true;
    }
    // Short method-like identifiers (keep conservative; don't exclude 16+ char keys)
    if (s.length <= 12) {
      // e.g. stringify/encrypt or short hook/method tokens
      if (/^[A-Za-z_$][A-Za-z0-9_$]*$/.test(s) && !/[0-9]/.test(s)) return true;
      if (/^[A-Za-z_$][A-Za-z0-9_$.]*$/.test(s) && s.includes(".") && !/[0-9]/.test(s)) return true;
    }
    return false;
  };
  const __snapshotTextCandidates = (snap) => {
    if (!snap) return [];
    const out = [];
    const preview = __trimAndUnquote(snap.preview);
    const preferFull = !preview || __isNoisyPreviewToken(preview);
    if (preferFull) {
      const fullRaw = snap.full;
      let fullText = "";
      if (typeof fullRaw === "string") {
        fullText = fullRaw;
      } else if (fullRaw !== void 0 && fullRaw !== null) {
        try {
          fullText = JSON.stringify(fullRaw);
        } catch {
          fullText = String(fullRaw);
        }
      }
      fullText = __trimAndUnquote(fullText);
      // Keep conservative: ignore very large / obviously useless strings.
      if (fullText && fullText.length <= 4096 && !__isNoisyPreviewToken(fullText)) {
        out.push(fullText);
      }
    }
    if (preview) out.push(preview);
    // Dedupe while preserving order.
    const seen = /* @__PURE__ */ new Set();
    return out.filter((s) => {
      const k = String(s);
      if (seen.has(k)) return false;
      seen.add(k);
      return true;
    });
  };
  const __addMaybeDyn = (snap, role, sourceBoost = 0) => {
    if (!snap) return;
    const texts = __snapshotTextCandidates(snap);
    if (!texts.length) return;
    for (const p0 of texts) {
      const p = String(p0 ?? "").trim();
      if (!p) continue;

      // 1) Already-labeled hex/base64 snapshots
      if (snap.encodingHint === "hex" || snap.encodingHint === "base64") {
        // If preview is a noisy placeholder but full carries the real value,
        // use the derived text to keep decoded length checks meaningful.
        const snap2 = p !== String(snap.preview ?? "").trim() ? { ...snap, preview: p, length: typeof snap.length === "number" ? snap.length : p.length } : snap;
        const r = __pickKeyIvByDecodedLen(snap2, role);
        if (r.key) __pushDyn(__dynKeyScored, snap2, r.bytesLen, 100 + sourceBoost);
        if (r.iv) __pushDyn(__dynIvScored, snap2, r.bytesLen, 100 + sourceBoost);
      }

      // 2) Plain string that looks like hex/base64
      if (snap.kind === "string" || typeof snap.preview === "string" || typeof snap.full === "string") {
        if (__isHexLike(p)) {
          const hex = p.replace(/^0x/i, "").replace(/\s+/g, "");
          const sHex = { kind: "string", preview: hex, length: hex.length, encodingHint: "hex" };
          const r = __pickKeyIvByDecodedLen(sHex, role);
          if (r.key) __pushDyn(__dynKeyScored, sHex, r.bytesLen, 96 + sourceBoost);
          if (r.iv) __pushDyn(__dynIvScored, sHex, r.bytesLen, 96 + sourceBoost);
        } else if (__isBase64Like(p)) {
          const b64 = normalizeBase64Like(p);
          const sB64 = { kind: "string", preview: b64, length: b64.length, encodingHint: "base64" };
          const r = __pickKeyIvByDecodedLen(sB64, role);
          if (r.key) __pushDyn(__dynKeyScored, sB64, r.bytesLen, 92 + sourceBoost);
          if (r.iv) __pushDyn(__dynIvScored, sB64, r.bytesLen, 92 + sourceBoost);
        }
      }

      // 3) Uint8Array / bytes list preview -> hex
      if (/\b(?:Uint8Array|Int8Array|Array)\s*\(/.test(p) || p.trim().startsWith("[")) {
        const ex = __tryExtractUint8Hex(p);
        if (ex && isLikelyKeyOrIvLen(ex.bytesLen)) {
          const sHex = { kind: "string", preview: ex.hex, length: ex.hex.length, encodingHint: "hex" };
          const r = __pickKeyIvByDecodedLen(sHex, role);
          if (r.key) __pushDyn(__dynKeyScored, sHex, r.bytesLen, 104 + sourceBoost);
          if (r.iv) __pushDyn(__dynIvScored, sHex, r.bytesLen, 104 + sourceBoost);
        }
      }

      // 4) CryptoJS WordArray preview -> hex
      if (p.includes("sigBytes") && p.includes("words")) {
        const ex = __tryExtractCryptoJsWordArrayHex(p);
        if (ex && isLikelyKeyOrIvLen(ex.bytesLen)) {
          const sHex = { kind: "string", preview: ex.hex, length: ex.hex.length, encodingHint: "hex" };
          const r = __pickKeyIvByDecodedLen(sHex, role);
          if (r.key) __pushDyn(__dynKeyScored, sHex, r.bytesLen, 110 + sourceBoost);
          if (r.iv) __pushDyn(__dynIvScored, sHex, r.bytesLen, 110 + sourceBoost);
        }
      }
    }
  };
  const __addIvFromAlgPreview = (algSnap, sourceBoost = 0) => {
    const texts = __snapshotTextCandidates(algSnap);
    const p = String(texts[0] ?? "");
    if (!p) return;
    const m = p.match(/\biv\b[^\"\n]{0,24}\"([A-Za-z0-9+/_-]{16,128}={0,2}|[0-9a-fA-F]{24,64})\"/);
    const iv = m?.[1];
    if (!iv) return;
    const snap = { kind: "string", preview: iv, length: iv.length, encodingHint: /^[0-9a-fA-F]+$/.test(iv) ? "hex" : "base64" };
    __addMaybeDyn(snap, "iv", 40 + sourceBoost);
  };
  for (const ev of cryptoPreferredEvents.slice(0, 24)) {
    if (!ev || ev.type !== "hook.observed") continue;
    if (ev.hook === "cryptojs.aes") {
      __addMaybeDyn(ev.args?.[2], "key", 80);
      __addMaybeDyn(ev.args?.[3], "iv", 80);
      continue;
    }
    if (ev.hook === "crypto.subtle") {
      __addIvFromAlgPreview(ev.args?.[1], 30);
      __addMaybeDyn(ev.args?.[2], "key", 50);
      __addMaybeDyn(ev.args?.[3], void 0, 30);
      continue;
    }
    if (String(ev.hook ?? "").startsWith("sm.")) {
      // Only keep plausible key/iv sizes.
      for (const a of ev.args ?? []) __addMaybeDyn(a, void 0, 20);
    }
  }
  const dynamicKeyCandidates = __dedupeCandidateList(__dynKeyScored.sort((a, b) => b.score - a.score || (b.bytesLen ?? 0) - (a.bytesLen ?? 0)).map((x) => x.snap)).slice(0, 10);
  const dynamicIvCandidates = __dedupeCandidateList(__dynIvScored.sort((a, b) => b.score - a.score || (b.bytesLen ?? 0) - (a.bytesLen ?? 0)).map((x) => x.snap)).slice(0, 10);

  const intermediateCandidates = candidateSnapshots.filter((item) => item.encodingHint === "json" || item.encodingHint === "url-encoded" || item.encodingHint === "plain").filter((item) => {
    const p = (item.preview || "").trim();
    if (!p) return false;
    if (p === "POST" || p === "GET" || p === "PUT" || p === "DELETE") return false;
    if (p.startsWith("http://") || p.startsWith("https://")) return false;
    if (p.includes("/") && p.length <= 64) return false;
    return true;
  }).slice(0, 10).map((item) => ({
    ...item,
    origin: item?.origin ?? "intermediate"
  }));
  const traceLooksCipherLike = baseFields.some((f) => looksCipherLike(f.transformed) || looksCipherLike(f.original));
  const samplingBoostEnabled = Boolean(trace?.__samplingBoostEnabled);
  const hasPlainIntermediate = intermediateCandidates.length > 0;
  const enrichedBaseFields = hasPlainIntermediate ? baseFields.map((field) => {
    if (field.fieldPath === "$" || field.fieldPath.toLowerCase().includes("password") || field.fieldPath.toLowerCase().includes("username")) {
      return { ...field, reasons: [...field.reasons, "\u68C0\u6D4B\u5230\u660E\u6587/\u4E2D\u95F4\u6001\u5019\u9009\uFF0C\u4F18\u5148\u5728\u4E0A\u6E38 transform hook \u4E2D\u5BFB\u627E\u5165\u53E3\u70B9"] };
    }
    return field;
  }) : baseFields;
  const requestHintIsShared = hintRequestCount > 1;
  trace.__requestHintShared = requestHintIsShared;
  const firstHopCandidates = prioritizedHookEvents.map((event) => scoreHookEvent(event, trace, enrichedBaseFields)).map((candidate) => {
    if (!traceLooksCipherLike || !hasPlainIntermediate) return candidate;
    if (candidate.hook === "xhr.open" || candidate.hook === "xhr.send" || candidate.hook === "fetch" || candidate.hook === "sendbeacon") {
      const nextScore = Math.max(0, candidate.score - 22);
      return {
        ...candidate,
        score: nextScore,
        confidence: inferConfidence(nextScore, candidate.reasons, candidate.matchedBy),
        reasons: [...candidate.reasons, "\u5DF2\u5B58\u5728\u660E\u6587/\u4E2D\u95F4\u6001\u5019\u9009\uFF0C\u964D\u4F4E\u8BF7\u6C42\u5C42 Hook \u4F5C\u4E3A\u9996\u8DF3\u7684\u4F18\u5148\u7EA7"]
      };
    }
    return candidate;
  }).filter((item) => item.score >= (samplingBoostEnabled ? 14 : 28)).sort((a, b) => {
    const scoreDiff = b.score - a.score;
    if (scoreDiff !== 0) return scoreDiff;
    return (a.ts ?? trace.ts) - (b.ts ?? trace.ts);
  }).slice(0, 14);
  const suspiciousFields = bindFieldFirstHop(enrichedBaseFields, firstHopCandidates, trace).sort((a, b) => b.suspiciousScore - a.suspiciousScore);
  const callChain = buildCallChain(trace, suspiciousFields, firstHopCandidates, new Map(hookEvents.map((ev) => [ev.id, ev])));
  const staticKeyCandidates = candidateSnapshots.filter((item) => looksCipherLike(item)).filter((item) => item.encodingHint !== "json" && item.encodingHint !== "plain" && item.encodingHint !== "url-encoded").filter((item) => {
    if (isLikelyLongCiphertext(item)) {
      const decodedLen = estimateDecodedBytesLen(item);
      return isLikelyKeyOrIvLen(decodedLen);
    }
    return true;
  }).slice(0, 10);
  const staticIvCandidates = candidateSnapshots.filter((item) => looksCipherLike(item)).filter((item) => {
    const decodedLen = estimateDecodedBytesLen(item);
    return decodedLen === 12 || decodedLen === 16;
  }).slice(0, 10);
  const keyCandidates = __dedupeCandidateList([...dynamicKeyCandidates, ...staticKeyCandidates]).slice(0, 10);
  const ivCandidates = __dedupeCandidateList([...dynamicIvCandidates, ...staticIvCandidates]).slice(0, 10);
  const analysisConfidence = inferAnalysisConfidence(firstHopCandidates);
  let algoSignatures = deriveAlgoSignaturesFromEvents(prioritizedHookEvents);
  let finalKeyCandidates = [...keyCandidates];
  let finalIvCandidates = [...ivCandidates];
  if (jsScan) {
    const MAX_FINAL_KEY_IV_CANDIDATES = 20;
    const jsKeys = deriveStaticKeyIvCandidatesFromJsScan(jsScan);
    const jsKeyCandidates = jsKeys.filter((k) => {
      const decodedLen = estimateDecodedBytesLen(k);
      if (typeof decodedLen === "number") return decodedLen === 16 || decodedLen === 24 || decodedLen === 32;
      const len = k.length ?? k.preview.length;
      return len >= 16;
    });
    const jsIvCandidates = jsKeys.filter((k) => {
      const decodedLen = estimateDecodedBytesLen(k);
      if (typeof decodedLen === "number") return decodedLen === 12 || decodedLen === 16;
      const len = k.length ?? k.preview.length;
      return len === 16;
    });
    finalKeyCandidates = __dedupeCandidateList([...finalKeyCandidates, ...jsKeyCandidates]).slice(0, MAX_FINAL_KEY_IV_CANDIDATES);
    finalIvCandidates = __dedupeCandidateList([...finalIvCandidates, ...jsIvCandidates]).slice(0, MAX_FINAL_KEY_IV_CANDIDATES);
  }
  if (algoSignatures.length <= 1 && jsScan) {
    const jsSigs = deriveAlgoSignaturesFromJsScan(jsScan);
    algoSignatures = [...algoSignatures, ...jsSigs].filter(
      (s, i, arr) => arr.findIndex((o) => o.source === s.source && o.family === s.family && o.name === s.name) === i
    );
  }
  const __withDefaultOrigin = (items, defaultOrigin) => {
    return (items ?? []).map((item) => {
      if (!item || typeof item !== "object") return item;
      if (item.origin) return item;
      return { ...item, origin: defaultOrigin };
    });
  };
  return {
    requestId: trace.id,
    suspiciousFields,
    firstHopCandidates,
    keyCandidates: __withDefaultOrigin(finalKeyCandidates, "dynamic"),
    ivCandidates: __withDefaultOrigin(finalIvCandidates, "dynamic"),
    intermediateCandidates,
    callChain,
    linkedEventCount: linkedHookEvents.length,
    nearbyEventCount: nearbyHookEvents.length,
    analysisConfidence,
    algoSignatures
  };
}
function deriveStaticKeyIvCandidatesFromJsScan(jsScan) {
  const staticCands = [];
  const added = /* @__PURE__ */ new Set();

  const decodeJsStringLiteral = (raw) => {
    if (typeof raw !== "string") return "";
    // Best-effort unescape for common JS string escape sequences.
    // Keep conservative: if anything looks suspicious (control chars), caller will filter it out.
    try {
      return raw
        .replace(/\\x([0-9a-fA-F]{2})/g, (_, h) => String.fromCharCode(parseInt(h, 16)))
        .replace(/\\u\{([0-9a-fA-F]{1,6})\}/g, (_, h) => String.fromCodePoint(parseInt(h, 16)))
        .replace(/\\u([0-9a-fA-F]{4})/g, (_, h) => String.fromCharCode(parseInt(h, 16)))
        .replace(/\\n/g, "\n")
        .replace(/\\r/g, "\r")
        .replace(/\\t/g, "\t")
        .replace(/\\b/g, "\b")
        .replace(/\\f/g, "\f")
        .replace(/\\v/g, "\v")
        .replace(/\\\\/g, "\\")
        .replace(/\\\"/g, '"')
        .replace(/\\\'/g, "'");
    } catch {
      return raw;
    }
  };

  const isPrintableAscii = (s) => /^[\x20-\x7E]+$/.test(s);
  const looksLikeHexKey = (s) => /^[a-fA-F0-9]+$/.test(s) && (s.length === 32 || s.length === 48 || s.length === 64);
  const looksLikeBase64Key = (s) => /^[a-zA-Z0-9+/]+={0,2}$/.test(s) && (s.length === 24 || s.length === 32 || s.length === 44);
  const looksLikePlainKey = (s) => isPrintableAscii(s) && (s.length === 16 || s.length === 24 || s.length === 32);
  const looksLikeKeyOrIvLiteral = (s) => {
    if (!s) return false;
    // Exclude any control characters / newlines (even after unescape)
    if (/[\x00-\x1F\x7F]/.test(s)) return false;
    // Keep extremely conservative to avoid framework/noise strings
    return looksLikeHexKey(s) || looksLikeBase64Key(s) || looksLikePlainKey(s);
  };

  const encodingHintOf = (val) => {
    if (looksLikeHexKey(val)) return "hex";
    if (looksLikeBase64Key(val)) return "base64";
    return "plain";
  };

  const addCandidate = (val) => {
    if (!looksLikeKeyOrIvLiteral(val)) return;
    if (added.has(val)) return;
    added.add(val);
    staticCands.push({
      kind: "string",
      preview: val,
      length: val.length,
      encodingHint: encodingHintOf(val),
      origin: "js-scan"
    });
  };

  const extractFromExample = (ex) => {
    const text = String(ex ?? "");

    // 1) Prefer explicit parse patterns (CryptoJS-like)
    //    Example: Utf8.parse("1234567891234567"), CryptoJS.enc.Utf8.parse('...')
    const parsePatterns = [
      /(?:CryptoJS\.)?enc\.Utf8\.parse\(\s*(['"])((?:\\.|(?!\1).){1,256})\1\s*\)/g,
      /(?:CryptoJS\.)?enc\.Hex\.parse\(\s*(['"])((?:\\.|(?!\1).){1,256})\1\s*\)/g,
      /(?:CryptoJS\.)?enc\.Base64\.parse\(\s*(['"])((?:\\.|(?!\1).){1,256})\1\s*\)/g,
      /Utf8\.parse\(\s*(['"])((?:\\.|(?!\1).){1,256})\1\s*\)/g,
      /Hex\.parse\(\s*(['"])((?:\\.|(?!\1).){1,256})\1\s*\)/g,
      /Base64\.parse\(\s*(['"])((?:\\.|(?!\1).){1,256})\1\s*\)/g
    ];
    for (const re of parsePatterns) {
      for (const m of text.matchAll(re)) {
        const raw = m?.[2];
        if (!raw) continue;
        const val = decodeJsStringLiteral(raw);
        addCandidate(val);
      }
    }

    // 2) Fall back to scanning for any quoted literal that looks key/iv-like
    //    Use matchAll to handle multiple literals in one example.
    for (const m of text.matchAll(/(['"])((?:\\.|(?!\1).){1,256})\1/g)) {
      const raw = m?.[2];
      if (!raw) continue;
      const val = decodeJsStringLiteral(raw);
      addCandidate(val);
    }
  };

  for (const entry of jsScan.entries) {
    if (!entry.hits) continue;
    for (const hit of entry.hits) {
      if (hit.ruleId === "static-key-iv" && hit.examples) {
        for (const ex of hit.examples) {
          extractFromExample(ex);
        }
      }
    }
  }
  return staticCands;
}

// src/exporter/index.ts
function exportTraceAsJson(trace, analysis) {
  return JSON.stringify({ trace, analysis }, null, 2);
}
function exportTraceAsMarkdown(trace, analysis) {
  const lines = [];
  lines.push(`# Auto Crypt Trace Export`);
  lines.push("");
  lines.push(`- URL: ${trace.url}`);
  lines.push(`- Method: ${trace.method}`);
  lines.push(`- BodyKind: ${trace.bodyKind}`);
  lines.push(`- TraceId: ${trace.id}`);
  if (analysis?.analysisConfidence) lines.push(`- AnalysisConfidence: ${analysis.analysisConfidence}`);
  lines.push("");
  lines.push("## Body Fields");
  const fields = analysis?.suspiciousFields ?? trace.bodyFields;
  if (fields.length === 0) {
    lines.push("- (none)");
  } else {
    for (const field of fields) {
      lines.push(`- ${field.fieldPath}: ${field.transformed?.preview ?? field.original?.preview ?? ""} | score=${field.suspiciousScore}${field.firstHopHook ? ` | firstHop=${field.firstHopHook}` : ""}`);
      if (field.stages?.length) lines.push(`  - stages: ${field.stages.map((stage) => `#${stage.sequence ?? "?"}:${stage.hook}[${stage.confidence ?? "low"}]`).join(" -> ")}`);
      if (field.reasons.length) lines.push(`  - reasons: ${field.reasons.join("\uFF1B")}`);
    }
  }
  lines.push("");
  lines.push("## First Hop Candidates");
  if (!analysis || analysis.firstHopCandidates.length === 0) {
    lines.push("- (none)");
  } else {
    for (const candidate of analysis.firstHopCandidates.slice(0, 10)) {
      lines.push(`- ${candidate.hook} | score=${candidate.score} | confidence=${candidate.confidence ?? "low"} | matchedBy=${candidate.matchedBy ?? "-"} | field=${candidate.fieldPath ?? "-"} | ts=${candidate.ts ?? "-"} | reasons=${candidate.reasons.join("\uFF1B")}`);
    }
  }
  lines.push("");
  lines.push("## Key / Intermediate Candidates");
  const merged = [...analysis?.keyCandidates ?? [], ...analysis?.ivCandidates ?? [], ...analysis?.intermediateCandidates ?? []];
  if (merged.length === 0) {
    lines.push("- (none)");
  } else {
    for (const item of merged.slice(0, 20)) {
      lines.push(`- ${item.preview} (${item.encodingHint ?? "unknown"})`);
    }
  }
  return lines.join("\n");
}

// src/background/index.ts
var enabledTabs = /* @__PURE__ */ new Set();
var CDP_VERSION = "1.3";
var debuggerAttachedTabs = /* @__PURE__ */ new Set();
var pendingScriptResponsesByTab = /* @__PURE__ */ new Map();
var scriptMetadataByTab = /* @__PURE__ */ new Map();
var executionContextsByTab = /* @__PURE__ */ new Map();
var bindingCallsByTab = /* @__PURE__ */ new Map();
var pauseStateByTab = /* @__PURE__ */ new Map();
var jsScanByTab = /* @__PURE__ */ new Map();
var jsScanHitsCacheByTab = /* @__PURE__ */ new Map();
function ensureJsScanHitsCache(tabId) {
  let cache = jsScanHitsCacheByTab.get(tabId);
  if (!cache) {
    cache = /* @__PURE__ */ new Map();
    jsScanHitsCacheByTab.set(tabId, cache);
  }
  return cache;
}
function hashTextFast(text) {
  let h = 2166136261;
  for (let i = 0; i < text.length; i++) {
    h ^= text.charCodeAt(i);
    h = Math.imul(h, 16777619);
  }
  return (h >>> 0).toString(16);
}
async function scanTextWithRulesCached(tabId, text) {
  const cache = ensureJsScanHitsCache(tabId);
  const key = `${text.length}:${hashTextFast(text)}`;
  const cached = cache.get(key);
  if (cached) return cached;
  const hits = await scanTextWithRules(text);
  cache.set(key, hits);
  if (cache.size > 200) {
    const firstKey = cache.keys().next().value;
    if (firstKey) cache.delete(firstKey);
  }
  return hits;
}
function normalizeScriptUrl(input) {
  try {
    return new URL(input, "http://example.invalid").toString();
  } catch {
    return input;
  }
}
function isHttpLikeUrl(url) {
  return !!url && (url.startsWith("http://") || url.startsWith("https://"));
}
function isLikelyJavaScript(mimeType) {
  if (!mimeType) return false;
  const mt = mimeType.toLowerCase();
  return mt.includes("javascript") || mt.includes("ecmascript") || mt.includes("application/x-javascript") || mt.includes("text/js");
}
function ensureScriptMetadataMap(tabId) {
  let entries = scriptMetadataByTab.get(tabId);
  if (!entries) {
    entries = /* @__PURE__ */ new Map();
    scriptMetadataByTab.set(tabId, entries);
  }
  return entries;
}
function ensureExecutionContextMap(tabId) {
  let entries = executionContextsByTab.get(tabId);
  if (!entries) {
    entries = /* @__PURE__ */ new Map();
    executionContextsByTab.set(tabId, entries);
  }
  return entries;
}
function ensureBindingCallList(tabId) {
  let entries = bindingCallsByTab.get(tabId);
  if (!entries) {
    entries = [];
    bindingCallsByTab.set(tabId, entries);
  }
  return entries;
}
function trimPreview(input, max = 240) {
  const text = String(input ?? "");
  return text.length > max ? `${text.slice(0, max)}...` : text;
}
function updatePauseState(tabId, pauseState) {
  if (!pauseState) {
    pauseStateByTab.delete(tabId);
    return;
  }
  pauseStateByTab.set(tabId, pauseState);
}
function recordBindingCall(tabId, params) {
  const entries = ensureBindingCallList(tabId);
  entries.push({
    name: trimPreview(params?.name ?? "", 120),
    payloadPreview: trimPreview(params?.payload ?? "", 320),
    executionContextId: typeof params?.executionContextId === "number" ? params.executionContextId : void 0,
    ts: Date.now()
  });
  if (entries.length > 80) {
    entries.splice(0, entries.length - 80);
  }
}
function buildV8FlowSnapshot(tabId) {
  const scriptEntries = Array.from((scriptMetadataByTab.get(tabId) ?? /* @__PURE__ */ new Map()).values());
  const executionContexts = Array.from((executionContextsByTab.get(tabId) ?? /* @__PURE__ */ new Map()).values());
  const bindingCalls = (bindingCallsByTab.get(tabId) ?? []).slice(-20);
  const pauseState = pauseStateByTab.get(tabId) ?? null;
  if (scriptEntries.length === 0 && executionContexts.length === 0 && bindingCalls.length === 0 && !pauseState) {
    return null;
  }
  return {
    scriptsParsed: scriptEntries.length,
    executionContexts: executionContexts.map((context) => ({
      id: context?.id,
      origin: trimPreview(context?.origin ?? "", 180),
      name: trimPreview(context?.name ?? "", 120),
      uniqueId: trimPreview(context?.uniqueId ?? "", 120)
    })),
    scripts: scriptEntries.slice(-80).map((meta) => ({
      scriptId: meta.scriptId,
      url: normalizeScriptEntryUrl(meta.url, meta.scriptId),
      executionContextId: meta.executionContextId,
      sourceOrigin: meta.sourceOrigin,
      isInline: meta.isInline,
      isEvalLike: meta.isEvalLike,
      hasSourceURL: meta.hasSourceURL,
      length: meta.length,
      hash: meta.hash
    })),
    bindingCalls,
    pauseState
  };
}
function normalizeScriptEntryUrl(url, scriptId) {
  if (url) return normalizeScriptUrl(url);
  return `debugger://script/${scriptId}`;
}
function classifyScriptSource(url, params) {
  const normalizedUrl = String(url ?? "");
  if (isHttpLikeUrl(normalizedUrl)) return "network";
  if (params?.isLiveEdit) return "live-edit";
  if (normalizedUrl.startsWith("eval://") || normalizedUrl.startsWith("debugger://") || normalizedUrl.startsWith("vm://")) return "eval";
  if (!normalizedUrl) return params?.hasSourceURL ? "source-url" : "inline";
  return "runtime";
}
function shouldFetchScriptSource(meta) {
  return meta.sourceOrigin !== "network" || !meta.url;
}
function buildDefaultJsRules() {
  return [
    { id: "dyn-eval", title: "\u52A8\u6001\u6267\u884C eval()", severity: "high", pattern: /\beval\s*\(/g },
    { id: "dyn-function", title: "\u52A8\u6001\u6267\u884C Function()", severity: "high", pattern: /\bnew\s+Function\b|\bFunction\s*\(/g },
    { id: "dyn-timeout-string", title: "setTimeout/setInterval \u5B57\u7B26\u4E32\u6267\u884C", severity: "medium", pattern: /\bset(?:Timeout|Interval)\s*\(\s*['"][^'"]+/g },
    // Encoding / plumbing
    { id: "b64-atob", title: "Base64 \u89E3\u7801 atob()", severity: "medium", pattern: /\batob\s*\(/g },
    { id: "b64-btoa", title: "Base64 \u7F16\u7801 btoa()", severity: "low", pattern: /\bbtoa\s*\(/g },
    // WebCrypto
    { id: "crypto-subtle", title: "WebCrypto crypto.subtle", severity: "medium", pattern: /\bcrypto\s*\.\s*subtle\b/g },
    { id: "webcrypto-aes-gcm", title: "WebCrypto: AES-GCM", severity: "high", pattern: /\bAES-GCM\b/g },
    { id: "webcrypto-aes-cbc", title: "WebCrypto: AES-CBC", severity: "high", pattern: /\bAES-CBC\b/g },
    { id: "webcrypto-rsa-oaep", title: "WebCrypto: RSA-OAEP", severity: "high", pattern: /\bRSA-OAEP\b/g },
    { id: "webcrypto-rsa-pss", title: "WebCrypto: RSA-PSS", severity: "high", pattern: /\bRSA-PSS\b/g },
    { id: "webcrypto-ecdsa", title: "WebCrypto: ECDSA", severity: "medium", pattern: /\bECDSA\b/g },
    { id: "webcrypto-hmac", title: "WebCrypto: HMAC", severity: "medium", pattern: /\bHMAC\b/g },
    { id: "webcrypto-pbkdf2", title: "WebCrypto: PBKDF2", severity: "medium", pattern: /\bPBKDF2\b/g },
    { id: "webcrypto-hkdf", title: "WebCrypto: HKDF", severity: "medium", pattern: /\bHKDF\b/g },
    // Common algorithms (static hints)
    { id: "alg-md5", title: "\u7B97\u6CD5: MD5", severity: "medium", pattern: /\bMD5\b|\bmd5\b/g },
    { id: "alg-sha1", title: "\u7B97\u6CD5: SHA1", severity: "medium", pattern: /\bSHA-?1\b|\bsha1\b/g },
    { id: "alg-sha256", title: "\u7B97\u6CD5: SHA256", severity: "medium", pattern: /\bSHA-?256\b|\bsha256\b/g },
    { id: "alg-aes", title: "\u7B97\u6CD5: AES", severity: "high", pattern: /\bAES\b|\baes\b/g },
    { id: "alg-rsa", title: "\u7B97\u6CD5: RSA", severity: "high", pattern: /\bRSA\b|\brsa\b/g },
    // GM / China crypto
    { id: "alg-sm2", title: "\u56FD\u5BC6: SM2", severity: "high", pattern: /\bSM2\b|\bsm2\b/g },
    { id: "alg-sm3", title: "\u56FD\u5BC6: SM3", severity: "high", pattern: /\bSM3\b|\bsm3\b/g },
    { id: "alg-sm4", title: "\u56FD\u5BC6: SM4", severity: "high", pattern: /\bSM4\b|\bsm4\b/g },
    // Library fingerprints
    { id: "lib-cryptojs", title: "\u5E93\u6307\u7EB9: CryptoJS", severity: "high", pattern: /\bCryptoJS\b/g },
    { id: "lib-jsencrypt", title: "\u5E93\u6307\u7EB9: JSEncrypt", severity: "high", pattern: /\bJSEncrypt\b/g },
    { id: "lib-forge", title: "\u5E93\u6307\u7EB9: forge/node-forge", severity: "high", pattern: /\bforge\b|\bnode-forge\b|\bforge\.pki\b/g },
    { id: "lib-jsrsasign", title: "\u5E93\u6307\u7EB9: jsrsasign(KJUR)", severity: "high", pattern: /\bKJUR\b|\bjsrsasign\b/g },
    { id: "lib-sm-crypto", title: "\u5E93\u6307\u7EB9: sm-crypto", severity: "high", pattern: /\bsmCrypto\b|\bsm-crypto\b/g },
    // WASM
    { id: "wasm", title: "WebAssembly \u76F8\u5173", severity: "medium", pattern: /\bWebAssembly\b/g },
    // Misc
    { id: "debugger", title: "debugger \u65AD\u70B9", severity: "low", pattern: /\bdebugger\b/g },
    { id: "obfuscation-pack", title: "\u7591\u4F3C\u6253\u5305/\u6DF7\u6DC6\u6807\u8BB0", severity: "info", pattern: /webpackJsonp|__webpack_require__|\beval\("/g },
    { id: "static-key-iv", title: "\u9759\u6001\u7279\u5F81: \u53EF\u80FD\u7684\u5BC6\u94A5/IV", severity: "medium", pattern: /["'][a-fA-F0-9]{32}["']|["'][a-fA-F0-9]{64}["']|["'][a-zA-Z0-9+/=]{24}["']|["'][a-zA-Z0-9+/=]{44}["']|["'][\\x20-\\x7E]{16}["']|["'][\\x20-\\x7E]{32}["']/g }
  ];
}
async function scanTextWithRules(text, maxExamplesPerRule = 3, contextLen = 80, yieldEveryMatches = 250) {
  const rules = buildDefaultJsRules();
  const hits = [];
  const yieldToEventLoop = async () => await new Promise((r) => setTimeout(r, 0));
  for (const rule of rules) {
    rule.pattern.lastIndex = 0;
    const examples = [];
    let count = 0;
    let m;
    while ((m = rule.pattern.exec(text)) !== null) {
      count += 1;
      if (yieldEveryMatches > 0 && count % yieldEveryMatches === 0) {
        await yieldToEventLoop();
      }
      if (examples.length < maxExamplesPerRule) {
        const idx = m.index;
        const start = Math.max(0, idx - contextLen);
        const end = Math.min(text.length, idx + Math.max(20, m[0].length) + contextLen);
        const snippet = text.slice(start, end).replaceAll(/\s+/g, " ");
        examples.push(snippet);
      }
      if (count > 5e3) break;
    }
    if (count > 0) {
      hits.push({
        ruleId: rule.id,
        title: rule.title,
        severity: rule.severity,
        count,
        examples
      });
    }
  }
  return hits;
}
function ensureJsScanResult(tabId) {
  let result = jsScanByTab.get(tabId);
  if (!result) {
    result = {
      scannedAt: Date.now(),
      totalScripts: 0,
      fetchedScripts: 0,
      hitScripts: 0,
      entries: [],
      staticKeyCandidates: []
    };
    jsScanByTab.set(tabId, result);
  }
  return result;
}
function recomputeJsScanCounters(result) {
  result.totalScripts = result.entries.length;
  result.fetchedScripts = result.entries.filter((e) => e.ok).length;
  result.hitScripts = result.entries.filter((e) => (e.hits?.length ?? 0) > 0).length;
  result.scannedAt = Date.now();
}
function isNonSiteScriptScheme(url) {
  const u = String(url ?? "").trim().toLowerCase();
  if (!u) return false;
  return u.startsWith("chrome-extension://") || u.startsWith("moz-extension://") || u.startsWith("ms-browser-extension://") || u.startsWith("safari-extension://") || u.startsWith("devtools://") || u.startsWith("chrome://") || u.startsWith("chrome-untrusted://") || u.startsWith("edge://") || u.startsWith("brave://") || u.startsWith("opera://") || u.startsWith("vivaldi://") || u.startsWith("about:") || u.startsWith("view-source:");
}
function shouldExcludeJsEntry(tabId, entry) {
  const url = String(entry?.url ?? "");
  if (isNonSiteScriptScheme(url)) return true;
  const ctxId = entry?.executionContextId;
  if (typeof ctxId === "number") {
    const ctx = (executionContextsByTab.get(tabId) ?? /* @__PURE__ */ new Map()).get(ctxId);
    const origin = String(ctx?.origin ?? "");
    if (isNonSiteScriptScheme(origin)) return true;
  }
  return false;
}
function purgeExcludedJsEntries(tabId) {
  const result = jsScanByTab.get(tabId);
  if (!result?.entries?.length) return;
  const before = result.entries.length;
  result.entries = result.entries.filter((e) => !shouldExcludeJsEntry(tabId, e));
  if (result.entries.length !== before) {
    recomputeJsScanCounters(result);
  }
}
function upsertJsEntry(tabId, entry) {
  const result = ensureJsScanResult(tabId);
  const idx = result.entries.findIndex((e) => entry.id && e.id ? e.id === entry.id : e.url === entry.url);
  if (shouldExcludeJsEntry(tabId, entry)) {
    if (idx >= 0) {
      result.entries.splice(idx, 1);
      recomputeJsScanCounters(result);
    }
    return;
  }
  if (idx >= 0) {
    result.entries[idx] = entry;
  } else {
    result.entries.push(entry);
  }
  recomputeJsScanCounters(result);
}
function clearJsScan(tabId) {
  jsScanByTab.set(tabId, {
    scannedAt: Date.now(),
    totalScripts: 0,
    fetchedScripts: 0,
    hitScripts: 0,
    entries: []
  });
  pendingScriptResponsesByTab.set(tabId, /* @__PURE__ */ new Map());
  scriptMetadataByTab.set(tabId, /* @__PURE__ */ new Map());
  executionContextsByTab.set(tabId, /* @__PURE__ */ new Map());
  jsScanHitsCacheByTab.set(tabId, /* @__PURE__ */ new Map());
}
async function scanDebuggerScriptSource(tabId, meta) {
  const entry = {
    id: meta.scriptId,
    url: normalizeScriptEntryUrl(meta.url, meta.scriptId),
    ok: false,
    status: meta.status,
    hits: [],
    sourceOrigin: meta.sourceOrigin,
    executionContextId: meta.executionContextId,
    hasSourceURL: meta.hasSourceURL,
    hash: meta.hash,
    isInline: meta.isInline,
    isEvalLike: meta.isEvalLike,
    length: meta.length
  };
  try {
    const sourceResp = await chrome.debugger.sendCommand({ tabId }, "Debugger.getScriptSource", { scriptId: meta.scriptId });
    const text = String(sourceResp?.scriptSource ?? "");
    if (!text) {
      entry.error = "empty_source";
      upsertJsEntry(tabId, entry);
      return;
    }
    if (text.length > 2e6) {
      entry.error = `too_large(${text.length})`;
      upsertJsEntry(tabId, entry);
      return;
    }
    entry.ok = true;
    entry.bytes = text.length;
    entry.hits = await scanTextWithRulesCached(tabId, text);
    upsertJsEntry(tabId, entry);
  } catch (error) {
    entry.error = String(error);
    upsertJsEntry(tabId, entry);
  }
}
function trackParsedScript(tabId, params) {
  const scriptId = String(params?.scriptId ?? "");
  if (!scriptId) return;
  const url = String(params?.url ?? "");
  const meta = {
    scriptId,
    url,
    executionContextId: typeof params?.executionContextId === "number" ? params.executionContextId : void 0,
    hash: typeof params?.hash === "string" ? params.hash : void 0,
    hasSourceURL: Boolean(params?.hasSourceURL),
    isInline: !url,
    isEvalLike: !url || url.startsWith("eval://") || url.startsWith("debugger://") || url.startsWith("vm://"),
    isLiveEdit: Boolean(params?.isLiveEdit),
    length: typeof params?.length === "number" ? params.length : void 0,
    sourceOrigin: classifyScriptSource(url, params)
  };
  ensureScriptMetadataMap(tabId).set(scriptId, meta);
  const entry = {
    id: scriptId,
    url: normalizeScriptEntryUrl(url, scriptId),
    ok: false,
    hits: [],
    sourceOrigin: meta.sourceOrigin,
    executionContextId: meta.executionContextId,
    hasSourceURL: meta.hasSourceURL,
    hash: meta.hash,
    isInline: meta.isInline,
    isEvalLike: meta.isEvalLike,
    length: meta.length
  };
  upsertJsEntry(tabId, entry);
  if (shouldFetchScriptSource(meta)) {
    scanDebuggerScriptSource(tabId, meta).catch((error) => {
      const failedEntry = { ...entry, error: String(error) };
      upsertJsEntry(tabId, failedEntry);
    });
  }
}
async function attachDebugger(tabId) {
  if (tabId < 0) return;
  if (debuggerAttachedTabs.has(tabId)) return;
  await chrome.debugger.attach({ tabId }, CDP_VERSION);
  debuggerAttachedTabs.add(tabId);
  pendingScriptResponsesByTab.set(tabId, /* @__PURE__ */ new Map());
  scriptMetadataByTab.set(tabId, /* @__PURE__ */ new Map());
  executionContextsByTab.set(tabId, /* @__PURE__ */ new Map());
  bindingCallsByTab.set(tabId, []);
  pauseStateByTab.delete(tabId);
  await chrome.debugger.sendCommand({ tabId }, "Network.enable", {});
  await chrome.debugger.sendCommand({ tabId }, "Runtime.enable", {});
  await chrome.debugger.sendCommand({ tabId }, "Debugger.enable", {});
}
async function detachDebugger(tabId) {
  if (tabId < 0) return;
  if (!debuggerAttachedTabs.has(tabId)) return;
  try {
    await chrome.debugger.detach({ tabId });
  } finally {
    debuggerAttachedTabs.delete(tabId);
    pendingScriptResponsesByTab.delete(tabId);
    scriptMetadataByTab.delete(tabId);
    executionContextsByTab.delete(tabId);
    bindingCallsByTab.delete(tabId);
    pauseStateByTab.delete(tabId);
  }
}
chrome.debugger.onDetach.addListener((source, reason) => {
  const tabId = source?.tabId ?? -1;
  if (tabId >= 0) {
    debuggerAttachedTabs.delete(tabId);
    pendingScriptResponsesByTab.delete(tabId);
    scriptMetadataByTab.delete(tabId);
    executionContextsByTab.delete(tabId);
    bindingCallsByTab.delete(tabId);
    pauseStateByTab.delete(tabId);
    console.warn("[auto_crypt] debugger detached", tabId, reason);
  }
});
chrome.debugger.onEvent.addListener((source, method, params) => {
  const tabId = source?.tabId ?? -1;
  if (tabId < 0) return;
  if (!debuggerAttachedTabs.has(tabId)) return;
  if (method === "Runtime.executionContextCreated") {
    const context = params?.context;
    const contextId = typeof context?.id === "number" ? context.id : -1;
    if (contextId >= 0) {
      ensureExecutionContextMap(tabId).set(contextId, context);
      console.debug("[auto_crypt] execution context created", { tabId, contextId, origin: context?.origin, name: context?.name });
    }
    return;
  }
  if (method === "Runtime.executionContextDestroyed") {
    const contextId = typeof params?.executionContextId === "number" ? params.executionContextId : -1;
    if (contextId >= 0) {
      ensureExecutionContextMap(tabId).delete(contextId);
    }
    return;
  }
  if (method === "Runtime.executionContextsCleared") {
    executionContextsByTab.set(tabId, /* @__PURE__ */ new Map());
    return;
  }
  if (method === "Runtime.bindingCalled") {
    recordBindingCall(tabId, params);
    return;
  }
  if (method === "Debugger.scriptParsed") {
    trackParsedScript(tabId, params);
    return;
  }
  if (method === "Debugger.paused") {
    const p = params ?? {};
    updatePauseState(tabId, {
      reason: trimPreview(p?.reason ?? "unknown", 120),
      dataPreview: p?.data ? trimPreview(JSON.stringify(p.data), 240) : void 0,
      hitBreakpoints: Array.isArray(p?.hitBreakpoints) ? p.hitBreakpoints.map((bp) => trimPreview(bp, 120)).slice(0, 10) : [],
      callFrames: Array.isArray(p?.callFrames) ? p.callFrames.slice(0, 8).map((frame) => ({
        functionName: trimPreview(frame?.functionName ?? "(anonymous)", 120),
        url: trimPreview(frame?.url ?? "", 200),
        scriptId: frame?.location?.scriptId ? String(frame.location.scriptId) : void 0,
        lineNumber: typeof frame?.location?.lineNumber === "number" ? frame.location.lineNumber : void 0,
        columnNumber: typeof frame?.location?.columnNumber === "number" ? frame.location.columnNumber : void 0
      })) : [],
      ts: Date.now()
    });
    return;
  }
  if (method === "Debugger.resumed") {
    updatePauseState(tabId, null);
    return;
  }
  if (method === "Network.responseReceived") {
    const p = params;
    const requestId = String(p?.requestId ?? "");
    const response = p?.response ?? {};
    const url = String(response?.url ?? "");
    const status = typeof response?.status === "number" ? response.status : void 0;
    const mimeType = String(response?.mimeType ?? "");
    const resourceType = String(p?.type ?? "");
    if (!isHttpLikeUrl(url)) return;
    const isScript = resourceType === "Script" || isLikelyJavaScript(mimeType);
    if (!isScript) return;
    const pending = pendingScriptResponsesByTab.get(tabId) ?? /* @__PURE__ */ new Map();
    pending.set(requestId, { url, status, mimeType, resourceType });
    pendingScriptResponsesByTab.set(tabId, pending);
    return;
  }
  if (method === "Network.loadingFailed") {
    const p = params;
    const requestId = String(p?.requestId ?? "");
    const pending = pendingScriptResponsesByTab.get(tabId);
    if (!pending) return;
    pending.delete(requestId);
    return;
  }
  if (method === "Network.loadingFinished") {
    const p = params;
    const requestId = String(p?.requestId ?? "");
    const pending = pendingScriptResponsesByTab.get(tabId);
    const meta = pending?.get(requestId);
    if (!meta) return;
    chrome.debugger.sendCommand({ tabId }, "Network.getResponseBody", { requestId }).then(async (bodyResp) => {
      const url = normalizeScriptUrl(meta.url);
      const entry = { url, ok: false, status: meta.status, hits: [] };
      try {
        let text = String(bodyResp?.body ?? "");
        const base64Encoded = Boolean(bodyResp?.base64Encoded);
        if (base64Encoded) {
          text = atob(text);
        }
        if (text.length > 2e6) {
          entry.error = `too_large(${text.length})`;
          upsertJsEntry(tabId, entry);
          return;
        }
        entry.ok = true;
        entry.bytes = text.length;
        entry.hits = await scanTextWithRulesCached(tabId, text);
        upsertJsEntry(tabId, entry);
      } catch (error) {
        entry.error = String(error);
        upsertJsEntry(tabId, entry);
      }
    }).catch((error) => {
      const url = normalizeScriptUrl(meta.url);
      const entry = { url, ok: false, status: meta.status, hits: [], error: String(error) };
      upsertJsEntry(tabId, entry);
    }).finally(() => {
      pending?.delete(requestId);
    });
    return;
  }
});
async function deriveScope(sender) {
  const tabId = sender.tab?.id ?? -1;
  if (tabId >= 0) {
    return { tabId, frameId: sender.frameId ?? 0, url: sender.url };
  }
  const active = await getActiveTabScope();
  return { tabId: active.tabId, frameId: sender.frameId ?? 0, url: sender.url ?? active.url };
}
function isCollectorEnabledForTab(tabId) {
  return tabId >= 0 && enabledTabs.has(tabId);
}
function shouldNotifyHint(analysis) {
  const top = analysis.firstHopCandidates[0];
  if (!top) return false;
  if (analysis.analysisConfidence === "high") return top.score >= 72;
  if (analysis.analysisConfidence === "medium") return top.score >= 82;
  return false;
}
function notifyContentHint(scope, analysis, trace) {
  if (scope.tabId < 0 || !shouldNotifyHint(analysis)) return;
  chrome.tabs.sendMessage(scope.tabId, {
    type: "analysis.ready" /* AnalysisReady */,
    traceId: trace.id,
    analysis,
    trace
  }).catch(() => void 0);
}
function handleRuntimeEvent(scope, event) {
  if (!isCollectorEnabledForTab(scope.tabId)) return;
  const bucket = traceStore.getOrCreate(scope);
  if (bucket.mode === "freeze") return;
  traceStore.pushEvent(scope, event);
  if (event.type === "link.chain") {
    const linkEv = event;
    for (const e of bucket.events) {
      if (linkEv.eventIds.includes(e.id)) {
        e.requestHintId = linkEv.requestHintId;
      }
    }
    return;
  }
  if (event.type === "request.observed") {
    const samplingBoostEnabled = Boolean(bucket.samplingBoostEnabled && Number(bucket.samplingBoostExpireTs ?? 0) > Date.now());
    const recentLimit = samplingBoostEnabled ? bucket.mode === "enhanced" ? 600 : 300 : bucket.mode === "enhanced" ? 160 : 80;
    event.__samplingBoostEnabled = samplingBoostEnabled;
    const recentEvents = traceStore.getRecentEvents(scope, recentLimit);
    const lastJsScan = jsScanByTab.get(scope.tabId) ?? null;
    const analysis = analyzeTrace(event, recentEvents, lastJsScan);
    traceStore.pushAnalysis(scope, analysis);
    notifyContentHint(scope, analysis, event);
  }
}
async function getActiveTabScope() {
  const [tab] = await chrome.tabs.query({ active: true, lastFocusedWindow: true });
  return {
    tabId: tab?.id ?? -1,
    frameId: 0,
    url: tab?.url
  };
}
function patchEventTabId(event, tabId) {
  try {
    if (!event || typeof event !== "object") return;
    const scope = event.scope;
    if (!scope || typeof scope !== "object") return;
    if (typeof scope.tabId !== "number" || scope.tabId < 0) {
      scope.tabId = tabId;
    }
  } catch {
  }
}
async function sendCollectorCommand(tabId, type) {
  if (tabId < 0) return;
  try {
    await chrome.tabs.sendMessage(tabId, { type }, { frameId: 0 });
    return;
  } catch {
    await chrome.tabs.sendMessage(tabId, { type }).catch(() => void 0);
  }
}
async function sendCollectorCommandWithRetry(tabId, type, delaysMs = [150, 450, 900, 1600]) {
  for (let i = 0; i < delaysMs.length; i++) {
    if (i === 0) {
      try {
        await sendCollectorCommand(tabId, type);
        return;
      } catch {
      }
    }
    await new Promise((r) => setTimeout(r, delaysMs[i]));
    try {
      await sendCollectorCommand(tabId, type);
      return;
    } catch {
    }
  }
}
async function startCollectorForTab(tabId) {
  if (tabId < 0) return;
  enabledTabs.add(tabId);
  await attachDebugger(tabId);
  await sendCollectorCommand(tabId, "collector.start" /* CollectorStart */);
}
async function stopCollectorForTab(tabId) {
  if (tabId < 0) return;
  enabledTabs.delete(tabId);
  await sendCollectorCommand(tabId, "collector.stop" /* CollectorStop */);
  await detachDebugger(tabId);
}
async function buildPanelSnapshot(tabId, url) {
  const bucket = traceStore.getMergedTabBucket(tabId);
  purgeExcludedJsEntries(tabId);
  const samplingBoostEnabled = Boolean(bucket.samplingBoostEnabled && Number(bucket.samplingBoostExpireTs ?? 0) > Date.now());
  return {
    bucket,
    collectorEnabled: isCollectorEnabledForTab(tabId),
    samplingBoostEnabled,
    samplingBoostExpireTs: Number(bucket.samplingBoostExpireTs ?? 0),
    currentTab: {
      tabId,
      url: url ?? bucket.scope.url ?? ""
    },
    jsScan: jsScanByTab.get(tabId) ?? null,
    v8Flow: buildV8FlowSnapshot(tabId),
    debuggerAttached: debuggerAttachedTabs.has(tabId),
    deepTraceEnabled: Boolean(bucket.deepTraceEnabled ?? true)
  };
}
chrome.runtime.onInstalled.addListener(() => {
  console.log("[auto_crypt] background installed");
});
chrome.runtime.onStartup.addListener(() => {
  console.log("[auto_crypt] background startup");
});
chrome.tabs.onRemoved.addListener((tabId) => {
  enabledTabs.delete(tabId);
  try {
    traceStore.deleteBucket(tabId);
  } catch {
  }
  detachDebugger(tabId).catch(() => void 0);
  debuggerAttachedTabs.delete(tabId);
  pendingScriptResponsesByTab.delete(tabId);
  scriptMetadataByTab.delete(tabId);
  executionContextsByTab.delete(tabId);
  bindingCallsByTab.delete(tabId);
  pauseStateByTab.delete(tabId);
  jsScanByTab.delete(tabId);
  jsScanHitsCacheByTab.delete(tabId);
});
chrome.tabs.onUpdated.addListener((tabId, changeInfo, tab) => {
  if (!enabledTabs.has(tabId)) return;
  if (changeInfo.status !== "complete" && !changeInfo.url) return;
  sendCollectorCommandWithRetry(tabId, "collector.start" /* CollectorStart */).catch(() => void 0);
});
chrome.runtime.onMessage.addListener((message, sender, sendResponse) => {
  deriveScope(sender).then(async (scope) => {
    if (message.source === "auto-crypt:injected") {
      const payload = message;
      if (scope.tabId < 0) {
        getActiveTabScope().then((active) => {
          const fixedScope = { ...scope, tabId: active.tabId };
          patchEventTabId(payload.event, active.tabId);
          handleRuntimeEvent(fixedScope, payload.event);
          sendResponse({ ok: true });
        }).catch((error) => sendResponse({ ok: false, error: String(error) }));
        return true;
      }
      patchEventTabId(payload.event, scope.tabId);
      handleRuntimeEvent(scope, payload.event);
      sendResponse({ ok: true });
      return true;
    }
    if (message.type === "collector.start" /* CollectorStart */) {
      getActiveTabScope().then(async (activeScope) => {
        await startCollectorForTab(activeScope.tabId);
        sendResponse({ ok: true, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "collector.stop" /* CollectorStop */) {
      getActiveTabScope().then(async (activeScope) => {
        await stopCollectorForTab(activeScope.tabId);
        sendResponse({ ok: true, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "collector.status" /* CollectorStatus */) {
      getActiveTabScope().then(async (activeScope) => {
        sendResponse({ ok: true, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "js.scan" /* JsScan */) {
      getActiveTabScope().then(async (activeScope) => {
        const result = jsScanByTab.get(activeScope.tabId) ?? null;
        sendResponse({ ok: true, result, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "js.clear" /* JsClear */) {
      getActiveTabScope().then(async (activeScope) => {
        clearJsScan(activeScope.tabId);
        sendResponse({ ok: true, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "sampling.boost" /* SamplingBoost */) {
      getActiveTabScope().then(async (activeScope) => {
        const enabled = Boolean(message.enabled);
        const ttlMs = typeof message.ttlMs === "number" ? message.ttlMs : 3e4;
        try {
          traceStore.setSamplingBoostForTab(activeScope.tabId, enabled, enabled ? Date.now() + ttlMs : 0);
        } catch {
        }
        sendResponse({ ok: true, enabled, ttlMs, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "deeptrace.set" /* DeepTraceSet */) {
      getActiveTabScope().then(async (activeScope) => {
        const enabled = Boolean(message.enabled);
        try {
          traceStore.setDeepTraceForTab(activeScope.tabId, enabled);
        } catch {
        }
        try {
          await chrome.tabs.sendMessage(activeScope.tabId, { type: "deeptrace.set" /* DeepTraceSet */, enabled }, { frameId: 0 });
        } catch {
          await chrome.tabs.sendMessage(activeScope.tabId, { type: "deeptrace.set" /* DeepTraceSet */, enabled }).catch(() => void 0);
        }
        sendResponse({ ok: true, enabled, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "mode.set" /* SetMode */) {
      getActiveTabScope().then(async (activeScope) => {
        const bucket = traceStore.setModeForTab(activeScope.tabId, message.mode);
        sendResponse({ ok: true, bucket });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "analyze.trace" /* AnalyzeTrace */) {
      getActiveTabScope().then((activeScope) => {
        const traceId = message.traceId;
        const mergedBucket = traceStore.getMergedTabBucket(activeScope.tabId);
        const trace = mergedBucket.traces.find((item) => item.id === traceId);
        if (!trace) {
          sendResponse({ ok: false, error: "trace not found" });
          return;
        }
        const samplingBoostEnabled = Boolean(mergedBucket.samplingBoostEnabled && Number(mergedBucket.samplingBoostExpireTs ?? 0) > Date.now());
        const recentLimit = samplingBoostEnabled ? mergedBucket.mode === "enhanced" ? 600 : 300 : mergedBucket.mode === "enhanced" ? 160 : 80;
        trace.__samplingBoostEnabled = samplingBoostEnabled;
        const lastJsScan = jsScanByTab.get(activeScope.tabId) ?? null;
        const analysis = analyzeTrace(trace, mergedBucket.events.slice(-recentLimit), lastJsScan);
        traceStore.pushAnalysis(trace.scope, analysis);
        notifyContentHint(trace.scope, analysis, trace);
        sendResponse({ ok: true, analysis });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "ai.chat.request" /* AiChatRequest */) {
      const msg = message;
      fetch(`${msg.baseUrl}/chat/completions`, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          "Authorization": `Bearer ${msg.apiKey}`
        },
        body: JSON.stringify({
          model: msg.model,
          messages: msg.messages,
          temperature: 0.2
        })
      }).then((res) => {
        if (!res.ok) {
          res.text().then((text) => sendResponse({ ok: false, error: `API \u9519\u8BEF: ${res.status} - ${text}` })).catch((err) => sendResponse({ ok: false, error: `API \u9519\u8BEF: ${res.status}` }));
        } else {
          res.json().then((data) => sendResponse({ ok: true, data })).catch((err) => sendResponse({ ok: false, error: String(err) }));
        }
      }).catch((err) => sendResponse({ ok: false, error: String(err) }));
      return true;
    }
    if (message.type === "trace.export" /* ExportTrace */) {
      getActiveTabScope().then((activeScope) => {
        const { traceId, format } = message;
        const mergedBucket = traceStore.getMergedTabBucket(activeScope.tabId);
        const trace = mergedBucket.traces.find((item) => item.id === traceId);
        if (!trace) {
          sendResponse({ ok: false, error: "trace not found" });
          return;
        }
        const analysis = mergedBucket.analyses.find((item) => item.requestId === traceId);
        const content = format === "json" ? exportTraceAsJson(trace, analysis) : exportTraceAsMarkdown(trace, analysis);
        sendResponse({ ok: true, content });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    if (message.type === "ipc.batch") {
      const items = Array.isArray(message.items) ? message.items : [];
      try {
        for (const payload of items) {
          if (!payload || payload.source !== "auto-crypt:injected") continue;
          const ev = payload.event;
          if (!ev) continue;
          if (scope.tabId < 0) {
            const active = await getActiveTabScope();
            patchEventTabId(ev, active.tabId);
            handleRuntimeEvent({ ...scope, tabId: active.tabId }, ev);
          } else {
            patchEventTabId(ev, scope.tabId);
            handleRuntimeEvent(scope, ev);
          }
        }
        sendResponse({ ok: true, count: items.length });
      } catch (error) {
        sendResponse({ ok: false, error: String(error) });
      }
      return true;
    }
    if (message.type === "panel.snapshot") {
      getActiveTabScope().then(async (activeScope) => {
        sendResponse({ ok: true, ...await buildPanelSnapshot(activeScope.tabId, activeScope.url) });
      }).catch((error) => sendResponse({ ok: false, error: String(error) }));
      return true;
    }
    sendResponse({ ok: false, error: "unsupported message" });
    return true;
  }).catch((error) => {
    sendResponse({ ok: false, error: String(error) });
  });
  return true;
});
//# sourceMappingURL=index.js.map
