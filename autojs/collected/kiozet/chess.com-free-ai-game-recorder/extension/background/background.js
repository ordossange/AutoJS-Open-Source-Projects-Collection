importScripts('../lib/i18n.js', '../lib/pgn.js', '../lib/analysis.js', '../lib/annotations.js', '../lib/engine.js', '../lib/engineeval.js',
  '../lib/clock.js', '../lib/auto.js', '../lib/batch.js');

const t = (...a) => self.I18n.t(...a);

const L = self.ChessLib, A = self.ChessAnalysis, AU = self.ChessAuto, B = self.ChessBatch, CK = self.ChessClock;
const GP = 'g:'; // префикс ключей партий в chrome.storage.local
const ALARM = 'autosync';

// Последовательная очередь записей, чтобы не терять обновления при гонках.
let queue = Promise.resolve();
function enqueue(fn) {
  const p = queue.then(fn, fn);
  queue = p.catch(() => {});
  return p;
}

async function getSettings() {
  const { settings } = await chrome.storage.local.get('settings');
  return Object.assign({ username: '', syncAll: false, lastSync: null, lastSyncCount: 0 }, settings || {});
}
async function patchSettings(patch) {
  const s = await getSettings();
  await chrome.storage.local.set({ settings: Object.assign(s, patch) });
}

// ---------- Live-захват ----------
function handleLive(msg) {
  return enqueue(async () => {
    const gameId = msg.gameId ? String(msg.gameId) : null;
    const tempKey = msg.tempKey ? String(msg.tempKey) : null;
    const id = gameId || tempKey;
    if (!id) return { ok: false };
    const keys = [GP + id];
    if (gameId && tempKey && tempKey !== gameId) keys.push(GP + tempKey);
    const got = await chrome.storage.local.get(keys);
    let existing = got[GP + id] || null;
    const temp = gameId && tempKey ? got[GP + tempKey] : null;
    if (temp) existing = L.mergeRecords(existing, Object.assign({}, temp, { id }));
    const incoming = {
      id,
      url: msg.url || '',
      moves: Array.isArray(msg.moves) ? msg.moves : [],
      white: msg.white || '',
      black: msg.black || '',
      userColor: msg.userColor || '',
      result: msg.result || '',
      resultText: msg.resultText || '',
      source: 'live',
      updatedAt: msg.updatedAt || Date.now(),
    };
    const merged = L.mergeRecords(existing, incoming);
    merged.id = id;
    await chrome.storage.local.set({ [GP + id]: merged });
    if (temp) await chrome.storage.local.remove(GP + tempKey);
    const wasFinished = !!existing && AU.isFinished(existing);
    return { ok: true, justFinished: AU.isFinished(merged) && !wasFinished, id };
  });
}

// ---------- Синхронизация с API ----------
let syncing = null;
let newIds = [];
function runSync() {
  if (syncing) return syncing;
  syncing = (async () => {
    await self.I18n.init();
    const s = await getSettings();
    if (!s.username.trim()) return { ok: false, error: t('errNoUsername') };
    await chrome.storage.local.set({ syncStatus: { running: true, text: t('syncLoadingArchives') } });
    try {
      const records = await L.fetchPlayerGames(s.username, {
        all: !!s.syncAll,
        months: 3,
        fetch: (u) => fetch(u),
        onProgress: (i, n) =>
          chrome.storage.local.set({ syncStatus: { running: true, text: t('syncArchiveProgress', Math.min(i + 1, n), n) } }),
      });
      const added = await enqueue(async () => {
        const all = await chrome.storage.local.get(null);
        let added = 0;
        const out = {};
        newIds = [];
        for (const rec of records) {
          const key = GP + rec.id;
          const prev = out[key] || all[key];
          if (!prev) { added++; newIds.push(rec.id); }
          out[key] = L.mergeRecords(prev, rec);
          out[key].id = rec.id;
        }
        const entries = Object.entries(out);
        for (let i = 0; i < entries.length; i += 300) {
          await chrome.storage.local.set(Object.fromEntries(entries.slice(i, i + 300)));
        }
        return added;
      });
      await patchSettings({ lastSync: Date.now(), lastSyncCount: records.length });
      for (const gid of newIds) autoConsider(gid, false).catch(() => {}); // только что завершённые партии из архива
      const text = t('syncDone', records.length, added);
      await chrome.storage.local.set({ syncStatus: { running: false, ok: true, text } });
      return { ok: true, total: records.length, added, text };
    } catch (e) {
      const text = t('syncError', e && e.message ? e.message : e);
      await chrome.storage.local.set({ syncStatus: { running: false, ok: false, text } });
      return { ok: false, error: text };
    }
  })().finally(() => { syncing = null; });
  return syncing;
}

// ---------- Сообщения / будильники ----------
chrome.runtime.onMessage.addListener((msg, _sender, sendResponse) => {
  if (!msg || !msg.type) return false;
  if (msg.type === 'live') {
    handleLive(msg).then((r) => {
      sendResponse({ ok: r.ok });
      if (r.justFinished) autoConsider(r.id, true).catch(() => {}); // партия закончилась: автоматический разбор (после паузы)
    }, (e) => sendResponse({ ok: false, error: String(e) }));
    return true;
  }
  if (msg.type === 'sync') { runSync().then(sendResponse); return true; }
  if (msg.type === 'job-progress') { return false; } // сообщение лишь будит service worker, пока движок считает
  if (msg.type === 'job-result') { enqueue(() => finishJob(msg)).catch(() => {}); return false; }
  if (msg.type === 'auto-tick') { autoTick().then(() => sendResponse({ ok: true }), (e) => sendResponse({ ok: false, error: String(e) })); return true; }
  if (msg.type === 'clear-badge') { chrome.storage.local.set({ autoUnseen: 0 }); chrome.action.setBadgeText({ text: '' }); sendResponse({ ok: true }); return false; }
  if (msg.type === 'batch-create') { batchCreate(msg).then(sendResponse, (e) => sendResponse({ ok: false, error: String((e && e.message) || e) })); return true; }
  if (msg.type === 'batch-cancel') { batchCancel(msg.id).then(sendResponse, (e) => sendResponse({ ok: false, error: String((e && e.message) || e) })); return true; }
  if (msg.type === 'batch-poll') { batchPoll().then(() => sendResponse({ ok: true }), (e) => sendResponse({ ok: false, error: String((e && e.message) || e) })); return true; }
  return false;
});

function ensureAlarm() {
  chrome.alarms.get(ALARM, (a) => { if (!a) chrome.alarms.create(ALARM, { delayInMinutes: 1, periodInMinutes: 60 }); });
}
chrome.runtime.onInstalled.addListener(ensureAlarm);
chrome.runtime.onStartup.addListener(ensureAlarm);
ensureAlarm();

chrome.alarms.onAlarm.addListener(async (alarm) => {
  if (alarm.name === AUTO_ALARM) { autoTick().catch(() => {}); return; }
  if (alarm.name === BATCH_ALARM) { batchPoll().catch(() => {}); return; }
  if (alarm.name !== ALARM) return;
  const s = await getSettings();
  if (s.username.trim()) runSync();
  autoTick().catch(() => {}); // страховка: очередь не должна застрять после перезапуска
});
chrome.runtime.onStartup.addListener(() => { autoTick().catch(() => {}); batchEnsureAlarm().catch(() => {}); });
chrome.runtime.onInstalled.addListener(() => { batchEnsureAlarm().catch(() => {}); });

// ---------- Уведомления и значок ----------
chrome.notifications.onClicked.addListener((id) => {
  chrome.notifications.clear(id);
  if (id.startsWith('game:')) chrome.tabs.create({ url: chrome.runtime.getURL('pages/replay/replay.html?id=' + encodeURIComponent(id.slice(5))) });
  else if (id.startsWith('batch:')) chrome.tabs.create({ url: chrome.runtime.getURL('pages/games/games.html') });
});
function notify(id, title, message) {
  return new Promise((resolve) => {
    try { chrome.notifications.create(id, { type: 'basic', iconUrl: chrome.runtime.getURL('icons/icon128.png'), title, message }, () => { if (chrome.runtime.lastError) console.log('notify error', chrome.runtime.lastError.message, title); resolve(); }); } catch (_) { resolve(); }
  });
}
async function bumpUnseen() {
  const { autoUnseen } = await chrome.storage.local.get('autoUnseen');
  const n = (autoUnseen || 0) + 1;
  await chrome.storage.local.set({ autoUnseen: n });
  try { await chrome.action.setBadgeBackgroundColor({ color: '#3a7d44' }); await chrome.action.setBadgeText({ text: String(n) }); } catch (_) { /* ignore */ }
}

// ---------- Offscreen-документ: движок Stockfish и проверка ответов ИИ (service worker не может держать Web Worker) ----------
const OFFSCREEN_URL = 'pages/offscreen/offscreen.html';
let creatingOffscreen = null;
async function ensureOffscreen() {
  const ctx = await chrome.runtime.getContexts({ contextTypes: ['OFFSCREEN_DOCUMENT'] });
  if (ctx.length) return;
  if (!creatingOffscreen) {
    creatingOffscreen = chrome.offscreen.createDocument({
      url: OFFSCREEN_URL, reasons: ['WORKERS'],
      justification: 'Run the Stockfish engine in a Web Worker and validate AI analyses with chess.js while the browser is idle.',
    }).finally(() => { creatingOffscreen = null; });
  }
  await creatingOffscreen;
}
async function closeOffscreen() {
  try { const ctx = await chrome.runtime.getContexts({ contextTypes: ['OFFSCREEN_DOCUMENT'] }); if (ctx.length) await chrome.offscreen.closeDocument(); } catch (_) { /* ignore */ }
}
/** Сообщение offscreen-документу; пока он стартует, повторяем. */
async function sendOffscreen(msg) {
  await ensureOffscreen();
  let last;
  for (let i = 0; i < 25; i++) {
    try {
      const r = await chrome.runtime.sendMessage(Object.assign({ target: 'offscreen' }, msg));
      if (r !== undefined) return r;
    } catch (e) { last = e; }
    await new Promise((res) => setTimeout(res, 300));
  }
  throw last || new Error('offscreen document is not responding');
}

// ---------- Автоматический разбор после партии ----------
const AUTO_ALARM = 'autoq';
async function getAuto() { const { autoSettings } = await chrome.storage.local.get('autoSettings'); return AU.normalizeAuto(autoSettings); }
async function getQueue() { const { autoQueue } = await chrome.storage.local.get('autoQueue'); return Array.isArray(autoQueue) ? autoQueue : []; }
const setQueue = (q) => chrome.storage.local.set({ autoQueue: q });
const getGame = async (id) => (await chrome.storage.local.get(GP + id))[GP + id] || null;

function scheduleTick(whenMs) {
  const delay = whenMs - Date.now();
  if (delay <= 1000) { setTimeout(() => autoTick().catch(() => {}), 0); return; }
  chrome.alarms.create(AUTO_ALARM, { when: whenMs });
}

/** Партия закончилась (live) или появилась в архиве: ставим в очередь, если подходит под настройки. */
function autoConsider(gameId, live) {
  return enqueue(async () => {
    const s = await getAuto();
    if (!s.enabled) return;
    const { username } = await getSettings();
    const game = await getGame(gameId);
    if (!game) return;
    if (!live && !AU.isRecent(game, Date.now())) return; // старая партия из архива — не трогаем
    const r = AU.shouldAnalyze(game, username, s, Date.now());
    if (!r.ok) return;
    const now = Date.now();
    const delay = live ? s.delaySec * 1000 : 0;
    const q = AU.enqueue(await getQueue(), gameId, now, delay);
    await setQueue(q);
    scheduleTick(now + delay);
  });
}

/** Подтягивает архив месяца партии: версия из API содержит [%clk]. */
async function resyncMonth(game, username) {
  const name = username.trim().toLowerCase();
  if (!name) return;
  const d = new Date(game.endTime ? game.endTime * 1000 : Date.now());
  const url = `https://api.chess.com/pub/player/${encodeURIComponent(name)}/games/${d.getUTCFullYear()}/${String(d.getUTCMonth() + 1).padStart(2, '0')}`;
  const r = await fetch(url);
  if (!r.ok) return;
  const data = await r.json();
  const recs = (data.games || []).filter((g) => g && g.url).map((g) => L.fromApiGame(g, name)).filter((x) => x.id === game.id);
  if (!recs.length) return;
  await enqueue(async () => {
    const cur = await getGame(game.id);
    const merged = L.mergeRecords(cur, recs[0]);
    merged.id = game.id;
    await chrome.storage.local.set({ [GP + game.id]: merged });
  });
}

let ticking = null;
function autoTick() {
  if (ticking) return ticking;
  ticking = (async () => {
    for (let guard = 0; guard < 50; guard++) {
      const step = await autoStep();
      if (step !== 'again') return;
    }
  })().finally(() => { ticking = null; });
  return ticking;
}

/** Один шаг очереди: -> 'again' (есть смысл сразу продолжить) | 'idle'. */
async function autoStep() {
  await self.I18n.init();
  const s = await getAuto();
  const now = Date.now();
  let queue = AU.prune(AU.recoverStale(await getQueue(), now), now);
  await setQueue(queue);
  if (!s.enabled) return 'idle';
  const e = AU.nextDue(queue, now);
  if (!e) {
    if (queue.some((x) => x.status === 'running')) { chrome.alarms.create(AUTO_ALARM, { delayInMinutes: 5 }); return 'idle'; }
    const next = queue.filter((x) => x.status === 'pending').map((x) => x.notBefore).sort((a, b) => a - b)[0];
    if (next) scheduleTick(next);
    return 'idle';
  }
  const id = e.gameId;
  const { autoDaily } = await chrome.storage.local.get('autoDaily');
  if (!AU.canRunToday(autoDaily, s.maxPerDay, now)) { await setQueue(AU.markSkipped(queue, id, now, 'dailyCap')); return 'again'; }
  const { username } = await getSettings();
  let game = await getGame(id);
  if (!game) { await setQueue(AU.markSkipped(queue, id, now, 'missing')); return 'again'; }
  // Версия партии из API (с часами): live-запись её не содержит.
  if (!(game.source === 'api' && CK.timeInfo(game).has)) {
    try { await resyncMonth(game, username); } catch (_) { /* сеть недоступна: попробуем позже */ }
    game = (await getGame(id)) || game;
    if (!(game.source === 'api' && CK.timeInfo(game).has) && AU.waitsLeft(e)) {
      queue = AU.markWait(await getQueue(), id, Date.now(), AU.RESYNC_RETRY_MS);
      await setQueue(queue);
      scheduleTick(Date.now() + AU.RESYNC_RETRY_MS);
      return 'idle';
    }
  }
  const chk = AU.shouldAnalyze(game, username, s, Date.now());
  if (!chk.ok) { await setQueue(AU.markSkipped(await getQueue(), id, Date.now(), chk.reason)); return 'again'; }
  await setQueue(AU.markRunning(await getQueue(), id, Date.now()));
  const aiSettings = (await chrome.storage.local.get('aiSettings')).aiSettings;
  const { engineSettings } = await chrome.storage.local.get('engineSettings');
  try {
    const r = await sendOffscreen({
      type: 'auto-job', jobId: id, mode: s.mode, game, username, aiSettings, lang: self.I18n.lang(),
      depth: engineSettings && engineSettings.depth ? engineSettings.depth : undefined,
    });
    if (!r || !r.ok) throw new Error((r && r.error) || 'offscreen refused the job');
  } catch (err) {
    await setQueue(AU.markRetry(await getQueue(), id, Date.now(), 5 * 60 * 1000, String((err && err.message) || err)));
    scheduleTick(Date.now() + 5 * 60 * 1000);
  }
  return 'idle'; // продолжим, когда придёт job-result
}

/** Результат от offscreen-документа: сохраняем оценки / разбор, уведомляем, берём следующую партию. */
async function finishJob(msg) {
  await self.I18n.init();
  const id = String(msg.gameId || msg.jobId);
  const now = Date.now();
  const s = await getAuto();
  if (!msg.ok && !msg.engine) {
    await setQueue(AU.markRetry(await getQueue(), id, now, 5 * 60 * 1000, msg.error || 'failed'));
    await closeIfIdle();
    scheduleTick(now + 5 * 60 * 1000);
    return;
  }
  const key = GP + id;
  const rec = (await chrome.storage.local.get(key))[key];
  if (rec) {
    if (msg.engine) rec.engine = msg.engine;
    if (msg.record) rec.analyses = (rec.analyses || []).concat([msg.record]);
    await chrome.storage.local.set({ [key]: rec });
  }
  await setQueue(AU.markDone(await getQueue(), id, now));
  const { autoDaily } = await chrome.storage.local.get('autoDaily');
  await chrome.storage.local.set({ autoDaily: AU.bumpDaily(autoDaily, now) });
  if (rec) {
    const { username } = await getSettings();
    const sum = AU.summarize(rec, username);
    const { color } = L.userPerspective(rec, username);
    const opp = (color === 'white' ? rec.black : rec.white) || '?';
    await notify('game:' + id, t('ntfAutoTitle', opp), t('ntfAutoBody', sum.blunders, sum.mistakes, sum.inaccuracies) + (msg.aiError ? ' · ' + t('ntfAutoAiFailed') : ''));
    await bumpUnseen();
  }
  void s;
  await closeIfIdle();
  setTimeout(() => autoTick().catch(() => {}), 0);
}
async function closeIfIdle() { if (!AU.nextDue(await getQueue(), Date.now() + 1e12) && !(await getQueue()).some((x) => x.status === 'running')) await closeOffscreen(); }

// ---------- Пакетный разбор (Anthropic Message Batches) ----------
const BATCH_ALARM = 'batchpoll';
const getBatches = async () => { const { batches } = await chrome.storage.local.get('batches'); return Array.isArray(batches) ? batches : []; };
async function batchEnsureAlarm() {
  const open = (await getBatches()).some((b) => !b.done);
  const a = await chrome.alarms.get(BATCH_ALARM);
  if (open && !a) chrome.alarms.create(BATCH_ALARM, { delayInMinutes: 5, periodInMinutes: 5 });
  if (!open && a) chrome.alarms.clear(BATCH_ALARM);
}
async function patchBatch(id, fn) {
  return enqueue(async () => {
    const list = await getBatches();
    const i = list.findIndex((b) => b.id === id);
    if (i < 0) return null;
    const copy = Object.assign({}, list[i]);
    list[i] = fn(copy) || copy;
    await chrome.storage.local.set({ batches: list });
    return list[i];
  });
}
async function anthropicKey() {
  const { aiSettings } = await chrome.storage.local.get('aiSettings');
  return A.withDefaults(aiSettings, self.I18n.lang());
}

async function batchCreate(msg) {
  await self.I18n.init();
  const { username } = await getSettings();
  const { aiSettings } = await chrome.storage.local.get('aiSettings');
  const settings = A.withDefaults(aiSettings, msg.lang || self.I18n.lang());
  if (!settings.anthropicKey) return { ok: false, error: t('batchNoKey') };
  const games = [];
  for (const id of msg.gameIds || []) { const g = await getGame(String(id)); if (g && (g.moves || []).length) games.push(g); }
  if (!games.length) return { ok: false, error: t('batchNoGames') };
  const req = B.buildBatchRequest(games, { username, settings: aiSettings, lang: msg.lang || self.I18n.lang() });
  const resp = await fetch(req.url, { method: 'POST', headers: req.headers, body: JSON.stringify(req.body) });
  const text = await resp.text();
  let json = null;
  try { json = JSON.parse(text); } catch (_) { /* not JSON */ }
  if (!resp.ok || !json || !json.id) {
    const m = json && json.error && json.error.message ? json.error.message : text.slice(0, 200);
    return { ok: false, error: `HTTP ${resp.status}: ${m}` };
  }
  const st = B.normalizeStatus(json);
  const batch = { id: json.id, createdAt: Date.now(), gameIds: games.map((g) => g.id), map: req.map, model: req.model, status: st.status, counts: st.counts, done: false };
  await enqueue(async () => { await chrome.storage.local.set({ batches: [batch].concat(await getBatches()) }); });
  await batchEnsureAlarm();
  return { ok: true, id: batch.id, count: games.length };
}

async function batchCancel(id) {
  await self.I18n.init();
  const s = await anthropicKey();
  const r = await fetch(`${B.BASE}/${encodeURIComponent(id)}/cancel`, { method: 'POST', headers: B.headers(s.anthropicKey, true), body: '{}' });
  if (!r.ok) return { ok: false, error: `HTTP ${r.status}` };
  const j = await r.json().catch(() => ({}));
  const st = B.normalizeStatus(j);
  await patchBatch(id, (b) => { b.status = st.status; b.counts = st.counts; });
  return { ok: true };
}

let polling = null;
function batchPoll() {
  if (polling) return polling;
  polling = (async () => {
    await self.I18n.init();
    const s = await anthropicKey();
    if (!s.anthropicKey) return;
    for (const b of await getBatches()) {
      if (b.done) continue;
      try {
        const r = await fetch(`${B.BASE}/${encodeURIComponent(b.id)}`, { headers: B.headers(s.anthropicKey, false) });
        if (!r.ok) { await patchBatch(b.id, (x) => { x.lastError = `HTTP ${r.status}`; }); continue; }
        const st = B.normalizeStatus(await r.json());
        await patchBatch(b.id, (x) => { x.status = st.status; x.counts = st.counts; x.resultsUrl = st.resultsUrl; x.endedAt = st.endedAt; delete x.lastError; });
        if (st.status === 'ended' && st.resultsUrl) await batchCollect(b.id, st.resultsUrl, s);
      } catch (e) { await patchBatch(b.id, (x) => { x.lastError = String((e && e.message) || e); }); }
    }
    await batchEnsureAlarm();
  })().finally(() => { polling = null; });
  return polling;
}

/** Скачивает JSONL с результатами, проверяет ответы в offscreen-документе (там есть chess.js) и сохраняет разборы. */
async function batchCollect(batchId, url, settings) {
  const resp = await fetch(url, { headers: B.headers(settings.anthropicKey, false) });
  if (!resp.ok) throw new Error(`results HTTP ${resp.status}`);
  const { items } = B.parseResultsJsonl(await resp.text());
  const batch = (await getBatches()).find((x) => x.id === batchId);
  if (!batch) return;
  const jobs = [];
  const outcomes = {};
  for (const it of items) {
    const gid = batch.map[it.customId];
    if (!gid) continue; // чужой custom_id
    const g = await getGame(gid);
    if (!g) { outcomes[gid] = 'missing'; continue; }
    jobs.push({ gameId: gid, item: it, game: { id: g.id, moves: g.moves, pgn: g.pgn } });
  }
  for (const gid of batch.gameIds) if (!jobs.some((j) => j.gameId === gid) && !outcomes[gid]) outcomes[gid] = 'missing';
  let saved = 0;
  if (jobs.length) {
    const res = await sendOffscreen({ type: 'batch-process', batchId, model: batch.model, jobs, now: Date.now() });
    if (!res || !res.ok) throw new Error((res && res.error) || 'batch-process failed');
    await enqueue(async () => {
      for (const r of res.results) {
        if (!r.ok) { outcomes[r.gameId] = r.code || 'invalid'; continue; }
        const key = GP + r.gameId;
        const rec = (await chrome.storage.local.get(key))[key];
        if (!rec) { outcomes[r.gameId] = 'missing'; continue; }
        // повторная доставка не дублирует разбор
        if (!(rec.analyses || []).some((a) => a.via === 'batch' && a.batchId === batchId)) rec.analyses = (rec.analyses || []).concat([r.record]);
        await chrome.storage.local.set({ [key]: rec });
        outcomes[r.gameId] = 'ok'; saved++;
      }
    });
  }
  await patchBatch(batchId, (x) => { x.done = true; x.outcomes = outcomes; x.saved = saved; });
  await closeIfIdle();
  await notify('batch:' + batchId, t('ntfBatchTitle'), t('ntfBatchBody', saved, batch.gameIds.length));
}
