/**
 * AUTO KUISIONER SIAKAD ITERA
 *
 * Pakai di halaman daftar kuisioner/evaluasi matkul setelah login.
 * Script akan scan link kuisioner, mengambil form satu per satu, mengisi
 * pilihan dengan value tertentu, lalu submit jika mode simulasi dimatikan.
 */

(function () {
  "use strict";

  if (document.getElementById("auto-kuis-panel")) {
    console.warn("[AUTO KUIS] Panel sudah aktif.");
    return;
  }

  const STORAGE_KEY = "auto-kuis-config-v2";

  const CONFIG = {
    ANSWER_VALUE: "4",
    ANSWER_LABEL_PATTERN: "Sangat Setuju",
    COMMENT_TEXT: "Sangat Setuju",
    FORM_SELECTOR: "#form_kuis, form",
    COMMENT_SELECTOR: "#saran, textarea[name*=saran], textarea, input[name*=saran]",
    LINK_PATTERN: "kuis|kuesioner|kuisioner|evaluasi",
    EXCLUDE_PATTERN: "docs\\.google\\.com/forms",
    LOAD_MODE: "popup",
    REQUEST_DELAY_MS: 800,
    DRY_RUN: true,
  };

  const savedConfig = safeJsonParse(localStorage.getItem(STORAGE_KEY));
  if (savedConfig) Object.assign(CONFIG, savedConfig);
  if (/\/mahasiswa\/\(kuisioner\|kuesioner\)/.test(CONFIG.EXCLUDE_PATTERN)) {
    CONFIG.EXCLUDE_PATTERN = "docs\\.google\\.com/forms";
  }

  const state = {
    links: [],
    running: false,
    aborted: false,
    logLines: [],
    results: [],
    popupWindow: null,
  };

  const COLORS = {
    bg: "#0f172a",
    panel: "#111827",
    border: "#334155",
    accent: "#2563eb",
    accentHover: "#1d4ed8",
    success: "#22c55e",
    error: "#ef4444",
    warn: "#f59e0b",
    info: "#38bdf8",
    text: "#e5e7eb",
    muted: "#94a3b8",
    input: "#020617",
  };

  function ts() {
    return new Date().toLocaleTimeString("id-ID");
  }

  function sleep(ms) {
    return new Promise((resolve) => setTimeout(resolve, ms));
  }

  function safeJsonParse(value) {
    try {
      return value ? JSON.parse(value) : null;
    } catch (_) {
      return null;
    }
  }

  function saveConfigFromUi() {
    CONFIG.ANSWER_VALUE = document.getElementById("ak-answer").value.trim() || "4";
    CONFIG.ANSWER_LABEL_PATTERN = document.getElementById("ak-answer-label").value.trim() || "Sangat Setuju";
    CONFIG.COMMENT_TEXT = document.getElementById("ak-comment").value;
    CONFIG.FORM_SELECTOR = document.getElementById("ak-form-selector").value.trim() || "#form_kuis, form";
    CONFIG.COMMENT_SELECTOR = document.getElementById("ak-comment-selector").value.trim() || "#saran, textarea";
    CONFIG.LINK_PATTERN = document.getElementById("ak-link-pattern").value.trim() || "kuis|kuesioner|kuisioner|evaluasi";
    CONFIG.EXCLUDE_PATTERN = document.getElementById("ak-exclude-pattern").value.trim() || "docs\\.google\\.com/forms";
    CONFIG.LOAD_MODE = document.getElementById("ak-load-mode").value || "popup";
    CONFIG.REQUEST_DELAY_MS = parseInt(document.getElementById("ak-delay").value, 10) || 800;
    CONFIG.DRY_RUN = document.getElementById("ak-dry-run").checked;
    localStorage.setItem(STORAGE_KEY, JSON.stringify(CONFIG));
  }

  function addLog(message, type = "info") {
    state.logLines.unshift({ ts: ts(), message, type });
    if (state.logLines.length > 200) state.logLines.pop();
    renderLog();
  }

  function escHtml(value) {
    return String(value)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;");
  }

  function makeRegex(pattern) {
    try {
      return new RegExp(pattern, "i");
    } catch (_) {
      addLog("Pattern link tidak valid. Dipakai pencarian teks biasa.", "warn");
      return {
        test(value) {
          return String(value).toLowerCase().includes(pattern.toLowerCase());
        },
      };
    }
  }

  function normalizeText(value) {
    return String(value || "").replace(/\s+/g, " ").trim();
  }

  function stripHash(url) {
    const parsed = new URL(url, location.href);
    parsed.hash = "";
    return parsed.href.replace(/\/$/, "");
  }

  function isQuestionnaireListPage(url) {
    const parsed = new URL(url, location.href);
    return /^\/mahasiswa\/(kuisioner|kuesioner)\/?$/i.test(parsed.pathname);
  }

  function getWorkerFrame() {
    let frame = document.getElementById("auto-kuis-worker-frame");
    if (frame) return frame;

    frame = document.createElement("iframe");
    frame.id = "auto-kuis-worker-frame";
    frame.name = "auto-kuis-worker-frame";
    frame.style.cssText = [
      "position:fixed",
      "left:-9999px",
      "bottom:0",
      "width:1px",
      "height:1px",
      "border:0",
      "opacity:0",
      "pointer-events:none",
    ].join(";");
    document.body.appendChild(frame);
    return frame;
  }

  function waitForFrameLoad(frame, timeoutMs = 30000) {
    return new Promise((resolve, reject) => {
      const timer = setTimeout(() => {
        cleanup();
        reject(new Error("Timeout menunggu halaman iframe selesai dimuat."));
      }, timeoutMs);

      function cleanup() {
        clearTimeout(timer);
        frame.removeEventListener("load", onLoad);
        frame.removeEventListener("error", onError);
      }

      function onLoad() {
        cleanup();
        resolve(frame.contentDocument);
      }

      function onError() {
        cleanup();
        reject(new Error("Iframe gagal memuat halaman."));
      }

      frame.addEventListener("load", onLoad);
      frame.addEventListener("error", onError);
    });
  }

  async function loadInFrame(url) {
    const frame = getWorkerFrame();
    const loadPromise = waitForFrameLoad(frame);
    frame.src = url;
    await loadPromise;
    await sleep(250);

    const doc = frame.contentDocument;
    if (!doc) {
      throw new Error("Halaman iframe tidak bisa diakses. Kemungkinan diblokir X-Frame-Options.");
    }

    return { frame, doc };
  }

  function getPopupWindow() {
    if (state.popupWindow && !state.popupWindow.closed) {
      return state.popupWindow;
    }

    state.popupWindow = window.open("about:blank", "auto-kuis-worker-popup", "width=920,height=760,left=80,top=80");
    if (!state.popupWindow) {
      throw new Error("Popup diblokir browser. Izinkan popup untuk SIAKAD, lalu klik Proses Semua lagi.");
    }

    return state.popupWindow;
  }

  function waitForWindowLoad(targetWindow, timeoutMs = 30000) {
    return new Promise((resolve, reject) => {
      const timer = setTimeout(() => {
        cleanup();
        reject(new Error("Timeout menunggu halaman popup selesai dimuat."));
      }, timeoutMs);

      function cleanup() {
        clearTimeout(timer);
        targetWindow.removeEventListener("load", onLoad);
      }

      function onLoad() {
        cleanup();
        resolve(targetWindow.document);
      }

      targetWindow.addEventListener("load", onLoad);
    });
  }

  async function waitForPopupDocument(targetWindow, options = {}) {
    const timeoutMs = options.timeoutMs || 30000;
    const requireForm = options.requireForm !== false;
    const startedAt = Date.now();
    let lastError = "";

    while (Date.now() - startedAt < timeoutMs) {
      if (targetWindow.closed) {
        throw new Error("Popup ditutup sebelum proses selesai.");
      }

      try {
        const doc = targetWindow.document;
        const hasBody = !!doc.body;
        const ready = doc.readyState === "interactive" || doc.readyState === "complete";
        const hasForm = !!findForm(doc);

        if (hasBody && ready && (!requireForm || hasForm)) {
          return doc;
        }
      } catch (error) {
        lastError = error.message;
      }

      await sleep(200);
    }

    throw new Error(lastError || "Timeout menunggu form popup siap.");
  }

  async function loadInPopup(url) {
    const popup = getPopupWindow();
    popup.location.href = url;
    const doc = await waitForPopupDocument(popup, { timeoutMs: 30000, requireForm: true });
    await sleep(150);

    if (!doc) {
      throw new Error("Halaman popup tidak bisa diakses. Pastikan link masih satu domain SIAKAD.");
    }

    return { popup, doc };
  }

  function getSubmitter(form) {
    const nativeSubmitter = form.querySelector('button[type="submit"], input[type="submit"], button:not([type])');
    if (nativeSubmitter) return nativeSubmitter;

    return [...form.querySelectorAll('button, input[type="button"]')].find((element) => {
      const label = `${element.value || ""} ${element.textContent || ""}`;
      return /submit|simpan|kirim|selesai/i.test(label);
    }) || null;
  }

  function getInputLabel(input) {
    const doc = input.ownerDocument;
    const parts = [];

    if (input.id) {
      const escapedId = typeof CSS !== "undefined" && CSS.escape
        ? CSS.escape(input.id)
        : input.id.replace(/["\\]/g, "\\$&");
      const explicit = doc.querySelector(`label[for="${escapedId}"]`);
      if (explicit) parts.push(explicit.textContent || "");
    }

    const wrappingLabel = input.closest("label");
    if (wrappingLabel) parts.push(wrappingLabel.textContent || "");

    const parent = input.parentElement;
    if (parent) parts.push(parent.textContent || "");

    return normalizeText(parts.join(" "));
  }

  function markChecked(input) {
    const EventCtor = input.ownerDocument.defaultView.Event;
    if (!input.checked && typeof input.click === "function") {
      input.click();
    }
    input.checked = true;
    input.setAttribute("checked", "checked");
    input.dispatchEvent(new EventCtor("input", { bubbles: true }));
    input.dispatchEvent(new EventCtor("change", { bubbles: true }));
  }

  function analyzeSubmitResult(doc, summary) {
    const text = normalizeText(doc && doc.body ? doc.body.innerText : "");
    const hasForm = !!(doc && findForm(doc));
    const looksSuccess = /berhasil|sukses|terima kasih|sudah mengisi|telah mengisi|submitted|tersimpan/i.test(text);
    const looksRejected = /error|gagal|tidak valid|csrf|expired|forbidden|403|wajib|belum diisi/i.test(text);

    if (looksRejected) {
      return {
        ok: false,
        message: `Submit mungkin ditolak. ${summary.checked} input, ${summary.comments} saran.`,
      };
    }

    if (looksSuccess || !hasForm) {
      return {
        ok: true,
        message: `Submit terkonfirmasi. ${summary.checked} input, ${summary.comments} saran.`,
      };
    }

    return {
      ok: false,
      message: `Submit belum terkonfirmasi: form masih muncul. ${summary.checked} input, ${summary.comments} saran.`,
    };
  }

  async function submitLiveForm(form, owner, linkLabel) {
    const submitter = getSubmitter(form);
    const beforeUrl = owner.kind === "popup" ? owner.target.location.href : "";

    const loadPromise = owner.kind === "iframe" ? waitForFrameLoad(owner.target, 6000) : null;

    if (form.requestSubmit && submitter) form.requestSubmit(submitter);
    else if (form.requestSubmit) form.requestSubmit();
    else if (submitter) submitter.click();
    else form.submit();

    if (owner.kind === "popup") {
      return waitForPopupAfterSubmit(owner.target, beforeUrl, linkLabel);
    }

    try {
      return await loadPromise;
    } catch (_) {
      addLog(`${linkLabel}: tidak ada reload setelah submit, cek isi halaman saat ini.`, "warn");
      return owner.target.contentDocument;
    }
  }

  async function waitForPopupAfterSubmit(targetWindow, beforeUrl, linkLabel) {
    const startedAt = Date.now();
    let lastDoc = targetWindow.document;

    while (Date.now() - startedAt < 8000) {
      try {
        const doc = targetWindow.document;
        lastDoc = doc;
        const text = normalizeText(doc.body ? doc.body.innerText : "");
        const hasForm = !!findForm(doc);
        const changedUrl = targetWindow.location.href !== beforeUrl;
        const hasSignal = /berhasil|sukses|terima kasih|sudah mengisi|telah mengisi|submitted|tersimpan|error|gagal|tidak valid|csrf|expired|forbidden|403|wajib|belum diisi/i.test(text);

        if (changedUrl || !hasForm || hasSignal) {
          return doc;
        }
      } catch (_) {
        // Keep polling while the browser navigates.
      }

      await sleep(250);
    }

    addLog(`${linkLabel}: tidak ada perubahan jelas setelah submit, cek halaman popup saat ini.`, "warn");
    return lastDoc;
  }

  function collectQuestionnaireLinks() {
    saveConfigFromUi();

    const matcher = makeRegex(CONFIG.LINK_PATTERN);
    const builtInExclude = /logout|keluar|cetak|print|download|pdf/i;
    const excludeMatcher = makeRegex(CONFIG.EXCLUDE_PATTERN);
    const seen = new Set();
    const links = [];

    function addCandidate(rawHref, label) {
      label = normalizeText(label) || rawHref;

      if (!rawHref || rawHref.startsWith("#") || rawHref.startsWith("javascript:")) return;
      if (builtInExclude.test(rawHref) || builtInExclude.test(label)) return;

      const absoluteUrl = new URL(rawHref, location.href).href;
      if (stripHash(absoluteUrl) === stripHash(location.href)) return;
      if (isQuestionnaireListPage(absoluteUrl)) return;
      const haystack = `${absoluteUrl} ${label}`;

      if (CONFIG.EXCLUDE_PATTERN && excludeMatcher.test(haystack)) return;
      if (!matcher.test(haystack)) return;
      if (seen.has(absoluteUrl)) return;

      seen.add(absoluteUrl);
      links.push({ url: absoluteUrl, label });
    }

    document.querySelectorAll("a[href]").forEach((anchor) => {
      addCandidate(anchor.getAttribute("href") || "", anchor.textContent);
    });

    document.querySelectorAll("[data-url], [data-href]").forEach((element) => {
      addCandidate(element.getAttribute("data-url") || element.getAttribute("data-href") || "", element.textContent);
    });

    document.querySelectorAll("[onclick]").forEach((element) => {
      const onclick = element.getAttribute("onclick") || "";
      const quotedValues = [...onclick.matchAll(/['"]([^'"]+)['"]/g)].map((match) => match[1]);
      quotedValues.forEach((value) => addCandidate(value, element.textContent));
    });

    state.links = links;
    state.results = [];
    renderLinks();
    renderProgress();
    addLog(`Scan selesai: ${links.length} link kuisioner ditemukan.`, links.length ? "success" : "warn");
    return links;
  }

  function findForm(doc) {
    return doc.querySelector(CONFIG.FORM_SELECTOR);
  }

  function setComment(doc, form) {
    const targets = [
      ...form.querySelectorAll(CONFIG.COMMENT_SELECTOR),
      ...doc.querySelectorAll(CONFIG.COMMENT_SELECTOR),
    ].filter((el, index, arr) => arr.indexOf(el) === index);

    targets.forEach((el) => {
      if ("value" in el) el.value = CONFIG.COMMENT_TEXT;
      el.textContent = CONFIG.COMMENT_TEXT;
      el.innerHTML = escHtml(CONFIG.COMMENT_TEXT);
      el.setAttribute("value", CONFIG.COMMENT_TEXT);
    });

    return targets.length;
  }

  function fillForm(doc, form) {
    const answerValue = CONFIG.ANSWER_VALUE;
    const inputs = [...form.querySelectorAll("input")];
    const labelMatcher = makeRegex(CONFIG.ANSWER_LABEL_PATTERN || "Sangat Setuju");
    const selectedRadioGroups = new Set();
    let checked = 0;

    inputs.forEach((input) => {
      const type = (input.getAttribute("type") || "text").toLowerCase();
      if ((type === "radio" || type === "checkbox") && input.value === answerValue) {
        markChecked(input);
        if (type === "radio") selectedRadioGroups.add(input.name || input.id || input.value);
        checked += 1;
      }
    });

    inputs.forEach((input) => {
      const type = (input.getAttribute("type") || "text").toLowerCase();
      if (type !== "radio" && type !== "checkbox") return;
      if (input.checked) return;
      if (type === "radio" && selectedRadioGroups.has(input.name || input.id || input.value)) return;
      if (!labelMatcher.test(getInputLabel(input))) return;

      markChecked(input);
      if (type === "radio") selectedRadioGroups.add(input.name || input.id || input.value);
      checked += 1;
    });

    const comments = setComment(doc, form);
    ensureCsrfToken(doc, form);
    return { checked, comments };
  }

  function getFillError(summary) {
    if (summary.checked === 0) {
      return `Tidak ada input dengan value "${CONFIG.ANSWER_VALUE}" yang berhasil dicentang. Kemungkinan halaman ini bukan form kuisioner, atau value jawabannya berbeda.`;
    }

    return "";
  }

  function ensureCsrfToken(doc, form) {
    const hasToken = form.querySelector('input[name="_token"], input[name="_csrf"], input[name="csrf_token"]');
    if (hasToken) return;

    const token =
      doc.querySelector('meta[name="csrf-token"]')?.content ||
      document.querySelector('meta[name="csrf-token"]')?.content ||
      "";

    if (!token) return;

    const input = doc.createElement("input");
    input.type = "hidden";
    input.name = "_token";
    input.value = token;
    form.appendChild(input);
  }

  function resolveAction(form, pageUrl) {
    const action = form.getAttribute("action") || pageUrl;
    return new URL(action, pageUrl).href;
  }

  function formDataToUrlSearchParams(formData) {
    const params = new URLSearchParams();
    for (const [key, value] of formData.entries()) {
      params.append(key, value);
    }
    return params;
  }

  async function submitParsedForm(form, pageUrl, summary) {
    const method = (form.getAttribute("method") || "GET").toUpperCase();
    const enctype = (form.getAttribute("enctype") || "").toLowerCase();
    let actionUrl = resolveAction(form, pageUrl);
    const formData = new FormData(form);

    const options = {
      method,
      credentials: "same-origin",
      redirect: "follow",
      headers: { "X-Requested-With": "XMLHttpRequest" },
    };

    const csrf = form.querySelector('input[name="_token"], input[name="_csrf"], input[name="csrf_token"]')?.value || "";
    if (csrf) options.headers["X-CSRF-TOKEN"] = csrf;

    if (method === "GET") {
      const url = new URL(actionUrl);
      for (const [key, value] of formData.entries()) {
        url.searchParams.append(key, value);
      }
      actionUrl = url.href;
    } else if (enctype.includes("multipart/form-data")) {
      options.body = formData;
    } else {
      options.body = formDataToUrlSearchParams(formData);
      options.headers["Content-Type"] = "application/x-www-form-urlencoded;charset=UTF-8";
    }

    const response = await fetch(actionUrl, options);
    const text = await response.text();
    const responseDoc = new DOMParser().parseFromString(text, "text/html");
    const analysis = analyzeSubmitResult(responseDoc, summary);

    return {
      ok: response.ok && analysis.ok,
      status: response.status,
      url: response.url || actionUrl,
      message: response.ok
        ? analysis.message
        : `HTTP ${response.status}`,
    };
  }

  async function processOneLinkByFetch(link, index, total) {
    addLog(`(${index + 1}/${total}) Ambil form via fetch: ${link.label}`, "info");

    const response = await fetch(link.url, {
      method: "GET",
      credentials: "same-origin",
      redirect: "follow",
    });

    if (!response.ok) {
      throw new Error(`GET gagal: HTTP ${response.status}`);
    }

    const html = await response.text();
    const doc = new DOMParser().parseFromString(html, "text/html");
    const form = findForm(doc);

    if (!form) {
      throw new Error(`Form tidak ditemukan dengan selector "${CONFIG.FORM_SELECTOR}"`);
    }

    const summary = fillForm(doc, form);
    const fillError = getFillError(summary);
    if (fillError) {
      return { ok: false, dryRun: CONFIG.DRY_RUN, message: fillError };
    }

    if (CONFIG.DRY_RUN) {
      return {
        ok: true,
        dryRun: true,
        message: `Simulasi: ${summary.checked} input value ${CONFIG.ANSWER_VALUE}, ${summary.comments} kolom saran.`,
      };
    }

    const submitResult = await submitParsedForm(form, link.url, summary);
    return {
      ok: submitResult.ok,
      dryRun: false,
      message: submitResult.message,
    };
  }

  async function processOneLinkByIframe(link, index, total) {
    addLog(`(${index + 1}/${total}) Buka form via iframe: ${link.label}`, "info");

    const { frame, doc } = await loadInFrame(link.url);
    const form = findForm(doc);

    if (!form) {
      const pageText = normalizeText(doc.body ? doc.body.innerText : doc.documentElement.textContent);
      const hint = pageText.slice(0, 120);
      throw new Error(`Form tidak ditemukan di iframe. ${hint ? "Isi halaman: " + hint : ""}`);
    }

    const summary = fillForm(doc, form);
    const fillError = getFillError(summary);
    if (fillError) {
      return { ok: false, dryRun: CONFIG.DRY_RUN, message: fillError };
    }

    if (CONFIG.DRY_RUN) {
      return {
        ok: true,
        dryRun: true,
        message: `Simulasi iframe: ${summary.checked} input value ${CONFIG.ANSWER_VALUE}, ${summary.comments} kolom saran.`,
      };
    }

    const submitDoc = await submitLiveForm(form, { kind: "iframe", target: frame }, link.label);
    await sleep(300);
    const result = analyzeSubmitResult(submitDoc, summary);

    return {
      ok: result.ok,
      dryRun: false,
      message: `Iframe: ${result.message}`,
    };
  }

  async function processOneLinkByPopup(link, index, total) {
    addLog(`(${index + 1}/${total}) Buka form via popup: ${link.label}`, "info");

    const { popup, doc } = await loadInPopup(link.url);
    const form = findForm(doc);

    if (!form) {
      const pageText = normalizeText(doc.body ? doc.body.innerText : doc.documentElement.textContent);
      const hint = pageText.slice(0, 120);
      throw new Error(`Form tidak ditemukan di popup. ${hint ? "Isi halaman: " + hint : ""}`);
    }

    const summary = fillForm(doc, form);
    const fillError = getFillError(summary);
    if (fillError) {
      return { ok: false, dryRun: CONFIG.DRY_RUN, message: fillError };
    }

    if (CONFIG.DRY_RUN) {
      return {
        ok: true,
        dryRun: true,
        message: `Simulasi popup: ${summary.checked} input value ${CONFIG.ANSWER_VALUE}, ${summary.comments} kolom saran.`,
      };
    }

    const submitDoc = await submitLiveForm(form, { kind: "popup", target: popup }, link.label);
    await sleep(300);
    const result = analyzeSubmitResult(submitDoc, summary);

    return {
      ok: result.ok,
      dryRun: false,
      message: `Popup: ${result.message}`,
    };
  }

  async function processOneLink(link, index, total) {
    if (CONFIG.LOAD_MODE === "popup") {
      return processOneLinkByPopup(link, index, total);
    }

    if (CONFIG.LOAD_MODE === "iframe") {
      return processOneLinkByIframe(link, index, total);
    }

    if (CONFIG.LOAD_MODE === "fetch") {
      return processOneLinkByFetch(link, index, total);
    }

    try {
      return await processOneLinkByFetch(link, index, total);
    } catch (error) {
      if (/HTTP 403|Failed to fetch|Load failed|NetworkError/i.test(error.message)) {
        addLog(`${link.label}: fetch ditolak, fallback ke popup.`, "warn");
        return processOneLinkByPopup(link, index, total);
      }
      throw error;
    }
  }

  async function processAll() {
    if (state.running) return;
    saveConfigFromUi();

    if (!state.links.length) collectQuestionnaireLinks();
    if (!state.links.length) {
      addLog("Tidak ada link kuisioner. Buka halaman daftar kuisioner dulu, lalu Scan.", "warn");
      return;
    }

    state.running = true;
    state.aborted = false;
    state.results = [];
    renderControls();
    renderProgress();

    addLog(CONFIG.DRY_RUN ? "Mulai simulasi semua kuisioner." : "Mulai submit semua kuisioner.", CONFIG.DRY_RUN ? "warn" : "success");

    for (let i = 0; i < state.links.length; i += 1) {
      if (state.aborted) break;

      const link = state.links[i];
      try {
        const result = await processOneLink(link, i, state.links.length);
        state.results[i] = result;
        addLog(`${link.label}: ${result.message}`, result.ok ? "success" : "error");
      } catch (error) {
        state.results[i] = { ok: false, message: error.message };
        addLog(`${link.label}: ${error.message}`, "error");
      }

      renderLinks();
      renderProgress();

      if (i < state.links.length - 1) await sleep(CONFIG.REQUEST_DELAY_MS);
    }

    state.running = false;
    renderControls();
    renderProgress();

    const dryRunCount = state.results.filter((result) => result && result.dryRun).length;
    const okCount = state.results.filter((result) => result && result.ok && !result.dryRun).length;
    const failCount = state.results.filter((result) => result && !result.ok).length;
    addLog(`Selesai. Simulasi: ${dryRunCount}, submit OK: ${okCount}, gagal: ${failCount}.`, failCount ? "warn" : "success");
  }

  function fillCurrentPage() {
    saveConfigFromUi();

    const form = findForm(document);
    if (!form) {
      addLog(`Form tidak ditemukan di halaman ini: ${CONFIG.FORM_SELECTOR}`, "warn");
      return;
    }

    const summary = fillForm(document, form);
    const fillError = getFillError(summary);
    if (fillError) {
      addLog(fillError, "error");
      return;
    }

    addLog(`Halaman ini diisi: ${summary.checked} input, ${summary.comments} kolom saran.`, "success");

    if (!CONFIG.DRY_RUN) {
      if (form.requestSubmit) form.requestSubmit();
      else form.submit();
    }
  }

  function abort() {
    state.aborted = true;
    state.running = false;
    addLog("Proses dihentikan.", "warn");
    renderControls();
  }

  function injectStyles() {
    const style = document.createElement("style");
    style.id = "auto-kuis-styles";
    style.textContent = `
      #auto-kuis-panel * { box-sizing: border-box; font-family: system-ui, -apple-system, BlinkMacSystemFont, "Segoe UI", sans-serif; }
      #auto-kuis-panel {
        position: fixed; right: 20px; bottom: 20px; z-index: 2147483647;
        width: 440px; max-height: 88vh; display: flex; flex-direction: column;
        background: ${COLORS.bg}; color: ${COLORS.text}; border: 1px solid ${COLORS.border};
        border-radius: 10px; box-shadow: 0 24px 70px rgba(0,0,0,.55); overflow: hidden;
        font-size: 12px;
      }
      #ak-head { padding: 12px 14px; display: flex; align-items: center; justify-content: space-between; background: ${COLORS.panel}; border-bottom: 1px solid ${COLORS.border}; cursor: move; }
      #ak-title { font-weight: 800; letter-spacing: .04em; }
      #ak-close { background: none; border: none; color: ${COLORS.muted}; font-size: 18px; cursor: pointer; }
      #ak-close:hover { color: ${COLORS.error}; }
      #ak-body { padding: 12px; overflow: auto; }
      .ak-label { display: block; color: ${COLORS.muted}; font-size: 10px; text-transform: uppercase; letter-spacing: .08em; margin: 8px 0 4px; }
      .ak-input, .ak-textarea {
        width: 100%; color: ${COLORS.text}; background: ${COLORS.input}; border: 1px solid ${COLORS.border};
        border-radius: 7px; padding: 7px 9px; outline: none; font: inherit;
      }
      .ak-textarea { min-height: 58px; resize: vertical; }
      .ak-row { display: flex; gap: 8px; }
      .ak-row > * { flex: 1; }
      .ak-check { display: flex; gap: 7px; align-items: center; margin: 9px 0; color: ${COLORS.text}; }
      .ak-actions { display: grid; grid-template-columns: repeat(3, 1fr); gap: 7px; margin: 10px 0; }
      .ak-btn {
        border: 0; border-radius: 7px; padding: 8px 9px; cursor: pointer;
        background: ${COLORS.accent}; color: white; font-weight: 700; font-size: 12px;
      }
      .ak-btn:hover:not(:disabled) { background: ${COLORS.accentHover}; }
      .ak-btn:disabled { opacity: .55; cursor: not-allowed; }
      .ak-btn-secondary { background: #334155; }
      .ak-btn-secondary:hover:not(:disabled) { background: #475569; }
      .ak-btn-danger { background: #991b1b; }
      .ak-btn-danger:hover:not(:disabled) { background: #b91c1c; }
      #ak-progress { color: ${COLORS.muted}; font-size: 11px; margin: 6px 0; }
      #ak-links, #ak-log { display: flex; flex-direction: column; gap: 5px; margin-top: 6px; }
      .ak-item, .ak-log-line { border: 1px solid rgba(51,65,85,.7); border-radius: 7px; padding: 7px 8px; background: rgba(2,6,23,.55); }
      .ak-item-title { overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
      .ak-item-url { color: ${COLORS.muted}; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; font-size: 10px; }
      .ak-log-line { display: flex; gap: 7px; border-radius: 0; border-width: 0 0 1px; background: transparent; padding: 4px 0; }
      .ak-ts { color: ${COLORS.muted}; flex: 0 0 auto; font-size: 10px; }
      .ak-msg.success { color: ${COLORS.success}; }
      .ak-msg.error { color: ${COLORS.error}; }
      .ak-msg.warn { color: ${COLORS.warn}; }
      .ak-msg.info { color: ${COLORS.info}; }
      .ak-section-title { color: ${COLORS.text}; font-weight: 800; margin-top: 11px; }
    `;
    document.head.appendChild(style);
  }

  function buildPanel() {
    const panel = document.createElement("div");
    panel.id = "auto-kuis-panel";
    panel.innerHTML = `
      <div id="ak-head">
        <span id="ak-title">AUTO KUISIONER</span>
        <button id="ak-close" title="Tutup">x</button>
      </div>
      <div id="ak-body">
        <div class="ak-row">
          <div>
            <label class="ak-label">Value Jawaban</label>
            <input class="ak-input" id="ak-answer" value="${escHtml(CONFIG.ANSWER_VALUE)}">
          </div>
          <div>
            <label class="ak-label">Teks Jawaban</label>
            <input class="ak-input" id="ak-answer-label" value="${escHtml(CONFIG.ANSWER_LABEL_PATTERN)}">
          </div>
          <div>
            <label class="ak-label">Delay Submit (ms)</label>
            <input class="ak-input" id="ak-delay" type="number" value="${CONFIG.REQUEST_DELAY_MS}">
          </div>
        </div>

        <label class="ak-label">Saran / Komentar</label>
        <textarea class="ak-textarea" id="ak-comment">${escHtml(CONFIG.COMMENT_TEXT)}</textarea>

        <div class="ak-row">
          <div>
            <label class="ak-label">Selector Form</label>
            <input class="ak-input" id="ak-form-selector" value="${escHtml(CONFIG.FORM_SELECTOR)}">
          </div>
          <div>
            <label class="ak-label">Selector Saran</label>
            <input class="ak-input" id="ak-comment-selector" value="${escHtml(CONFIG.COMMENT_SELECTOR)}">
          </div>
        </div>

        <label class="ak-label">Pattern Link Kuisioner</label>
        <input class="ak-input" id="ak-link-pattern" value="${escHtml(CONFIG.LINK_PATTERN)}">

        <label class="ak-label">Pattern Link yang Dikecualikan</label>
        <input class="ak-input" id="ak-exclude-pattern" value="${escHtml(CONFIG.EXCLUDE_PATTERN)}">

        <label class="ak-label">Mode Buka Form</label>
        <select class="ak-input" id="ak-load-mode">
          <option value="popup" ${CONFIG.LOAD_MODE === "popup" ? "selected" : ""}>Popup/top-level (paling akurat)</option>
          <option value="iframe" ${CONFIG.LOAD_MODE === "iframe" ? "selected" : ""}>Iframe navigasi</option>
          <option value="auto" ${CONFIG.LOAD_MODE === "auto" ? "selected" : ""}>Auto fallback</option>
          <option value="fetch" ${CONFIG.LOAD_MODE === "fetch" ? "selected" : ""}>Fetch background</option>
        </select>

        <label class="ak-check">
          <input id="ak-dry-run" type="checkbox" ${CONFIG.DRY_RUN ? "checked" : ""}>
          Mode simulasi, isi dan cek tanpa submit
        </label>

        <div class="ak-actions">
          <button class="ak-btn ak-btn-secondary" id="ak-scan">Scan Link</button>
          <button class="ak-btn ak-btn-secondary" id="ak-fill-current">Isi Halaman Ini</button>
          <button class="ak-btn" id="ak-start">Proses Semua</button>
        </div>
        <button class="ak-btn ak-btn-danger" id="ak-stop" style="display:none;width:100%">Stop</button>

        <div id="ak-progress"></div>
        <div class="ak-section-title">Link Kuisioner</div>
        <div id="ak-links"></div>
        <div class="ak-section-title">Log</div>
        <div id="ak-log"></div>
      </div>
    `;
    document.body.appendChild(panel);
  }

  function renderControls() {
    const startBtn = document.getElementById("ak-start");
    const stopBtn = document.getElementById("ak-stop");
    const scanBtn = document.getElementById("ak-scan");
    const fillBtn = document.getElementById("ak-fill-current");

    if (!startBtn || !stopBtn) return;

    startBtn.disabled = state.running;
    scanBtn.disabled = state.running;
    fillBtn.disabled = state.running;
    stopBtn.style.display = state.running ? "block" : "none";
  }

  function renderProgress() {
    const progress = document.getElementById("ak-progress");
    if (!progress) return;

    const total = state.links.length;
    const done = state.results.filter(Boolean).length;
    const simulated = state.results.filter((result) => result && result.dryRun).length;
    const ok = state.results.filter((result) => result && result.ok && !result.dryRun).length;
    const failed = state.results.filter((result) => result && !result.ok).length;
    progress.textContent = total ? `${done}/${total} diproses, simulasi ${simulated}, submit OK ${ok}, gagal ${failed}` : "Belum ada link. Klik Scan Link di halaman daftar kuisioner.";
  }

  function renderLinks() {
    const list = document.getElementById("ak-links");
    if (!list) return;

    if (!state.links.length) {
      list.innerHTML = `<div class="ak-item"><div class="ak-item-title" style="color:${COLORS.muted}">Belum ada link.</div></div>`;
      return;
    }

    list.innerHTML = state.links
      .map((link, index) => {
        const result = state.results[index];
        const status = result ? (result.dryRun ? "Simulasi" : (result.ok ? "OK" : "Gagal")) : "Antri";
        return `
          <div class="ak-item">
            <div class="ak-item-title">${index + 1}. ${escHtml(link.label)} - ${status}</div>
            <div class="ak-item-url">${escHtml(link.url)}</div>
          </div>
        `;
      })
      .join("");
  }

  function renderLog() {
    const list = document.getElementById("ak-log");
    if (!list) return;

    if (!state.logLines.length) {
      list.innerHTML = `<div class="ak-log-line"><span class="ak-msg info">Log kosong.</span></div>`;
      return;
    }

    list.innerHTML = state.logLines
      .map((line) => `
        <div class="ak-log-line">
          <span class="ak-ts">${line.ts}</span>
          <span class="ak-msg ${line.type}">${escHtml(line.message)}</span>
        </div>
      `)
      .join("");
  }

  function makeDraggable(panel) {
    const header = document.getElementById("ak-head");
    let startX = 0;
    let startY = 0;
    let panelX = 0;
    let panelY = 0;

    header.addEventListener("mousedown", (event) => {
      if (event.target.id === "ak-close") return;
      startX = event.clientX;
      startY = event.clientY;
      const rect = panel.getBoundingClientRect();
      panelX = rect.left;
      panelY = rect.top;
      document.addEventListener("mousemove", onMove);
      document.addEventListener("mouseup", onUp);
    });

    function onMove(event) {
      panel.style.left = panelX + event.clientX - startX + "px";
      panel.style.top = panelY + event.clientY - startY + "px";
      panel.style.right = "auto";
      panel.style.bottom = "auto";
    }

    function onUp() {
      document.removeEventListener("mousemove", onMove);
      document.removeEventListener("mouseup", onUp);
    }
  }

  function bindEvents() {
    const panel = document.getElementById("auto-kuis-panel");

    document.getElementById("ak-close").addEventListener("click", () => {
      panel.remove();
      document.getElementById("auto-kuis-styles")?.remove();
    });

    document.getElementById("ak-scan").addEventListener("click", collectQuestionnaireLinks);
    document.getElementById("ak-fill-current").addEventListener("click", fillCurrentPage);
    document.getElementById("ak-start").addEventListener("click", processAll);
    document.getElementById("ak-stop").addEventListener("click", abort);

    ["ak-answer", "ak-answer-label", "ak-comment", "ak-form-selector", "ak-comment-selector", "ak-link-pattern", "ak-exclude-pattern", "ak-load-mode", "ak-delay", "ak-dry-run"].forEach((id) => {
      document.getElementById(id).addEventListener("change", saveConfigFromUi);
    });

    makeDraggable(panel);
  }

  injectStyles();
  buildPanel();
  bindEvents();
  renderLinks();
  renderLog();
  renderProgress();
  collectQuestionnaireLinks();
  addLog("Panel Auto Kuisioner siap. Jalankan simulasi dulu sebelum submit.", "success");
})();
