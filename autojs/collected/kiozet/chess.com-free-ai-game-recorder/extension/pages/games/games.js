const L = self.ChessLib;
const A = self.ChessAnalysis;
const N = self.ChessAnnotations;
const C = self.ChessChat;
const PX = self.ChessPgnExport, AU = self.ChessAuto, B = self.ChessBatch;
const replayUrl = (id) => chrome.runtime.getURL('pages/replay/replay.html?id=' + encodeURIComponent(id));
const loadChess = () => import('../../vendor/chess.js').then((m) => m.Chess);
const $ = (id) => document.getElementById(id);
const t = (...a) => I18n.t(...a);
const userLang = () => I18n.lang();

let games = [];
let username = '';
let ai = A.withDefaults(null, 'en');
let autoCfg = AU.normalizeAuto(null);
let autoState = { unseen: 0, queue: [] };
const runs = {};   // id -> {text, thinking, status, err, controller, ui}
const drafts = {}; // id -> {open, text}
const expanded = new Set();
const selected = new Set(); // ids партий, выбранных для пакетного разбора
let batches = [];

const REASON_KEYS = {
  checkmated: 'reasonCheckmated', resigned: 'reasonResigned', timeout: 'reasonTimeout', abandoned: 'reasonAbandoned',
  agreed: 'reasonAgreed', stalemate: 'reasonStalemate', repetition: 'reasonRepetition', insufficient: 'reasonInsufficient',
  timevsinsufficient: 'reasonTimevsinsufficient', '50move': 'reason50move', kingofthehill: 'reasonKingofthehill',
  threecheck: 'reasonThreecheck', bughousepartnerlose: 'reasonBughousepartnerlose',
};
const TC_CLASS_KEYS = { bullet: 'tcBullet', blitz: 'tcBlitz', rapid: 'tcRapid', daily: 'tcDaily' };
const OUTCOME_KEYS = { win: 'outcomeWin', loss: 'outcomeLoss', draw: 'outcomeDraw' };
const fmtDate = (ms) => new Date(ms).toLocaleString(I18n.locale(), { dateStyle: 'short', timeStyle: 'short' });

function fmtTimeControl(rec) {
  const tc = String(rec.timeControl || '');
  let txt = '';
  let m;
  if ((m = tc.match(/^(\d+)\/(\d+)$/))) txt = t('tcDaysPerMove', Math.round(m[2] / 86400));
  else if ((m = tc.match(/^(\d+)(?:\+(\d+))?$/))) {
    const base = +m[1];
    const b = base % 60 === 0 ? `${base / 60}` : t('tcSeconds', base);
    txt = m[2] ? `${b}+${m[2]}` : b;
  } else txt = tc;
  const cls = TC_CLASS_KEYS[rec.timeClass] ? t(TC_CLASS_KEYS[rec.timeClass]) : rec.timeClass || '';
  return [txt, cls].filter(Boolean).join(' · ');
}

function gameTime(rec) {
  return rec.endTime ? rec.endTime * 1000 : rec.updatedAt || 0;
}

function view(rec) {
  const { color, outcome } = L.userPerspective(rec, username);
  const opp = color === 'white' ? rec.black : color === 'black' ? rec.white : `${rec.white || '?'} — ${rec.black || '?'}`;
  let reason = '';
  if (rec.whiteResult || rec.blackResult) {
    reason = rec.whiteResult === 'win' ? rec.blackResult : rec.whiteResult;
    reason = REASON_KEYS[reason] ? t(REASON_KEYS[reason]) : '';
  }
  return { color, outcome, opp: opp || '?', reason };
}

function el(tag, props, ...children) {
  const e = document.createElement(tag);
  if (props) for (const [k, v] of Object.entries(props)) {
    if (k === 'class') e.className = v; else if (k === 'text') e.textContent = v; else e[k] = v;
  }
  for (const c of children) if (c != null) e.append(c);
  return e;
}

function download(name, text, type) {
  const url = URL.createObjectURL(new Blob([text], { type: type || 'text/plain' }));
  const a = el('a', { href: url, download: name });
  document.body.append(a); a.click(); a.remove();
  setTimeout(() => URL.revokeObjectURL(url), 2000);
}

async function load() {
  const all = await chrome.storage.local.get(null);
  username = ((all.settings && all.settings.username) || '').trim();
  ai = A.withDefaults(all.aiSettings, userLang());
  games = Object.entries(all).filter(([k]) => k.startsWith('g:')).map(([, v]) => v);
  batches = Array.isArray(all.batches) ? all.batches : [];
  autoCfg = AU.normalizeAuto(all.autoSettings);
  autoState = { unseen: all.autoUnseen || 0, queue: Array.isArray(all.autoQueue) ? all.autoQueue : [] };
  games.sort((a, b) => gameTime(b) - gameTime(a));
  render();
}

function filtered() {
  const q = $('q').value.trim().toLowerCase();
  const r = $('res').value, s = $('src').value;
  return games.filter((g) => {
    const v = view(g);
    if (q && !`${g.white} ${g.black}`.toLowerCase().includes(q) && !v.opp.toLowerCase().includes(q)) return false;
    if (r && v.outcome !== r) return false;
    if (s && g.source !== s) return false;
    return true;
  });
}

function render() {
  const rows = $('rows');
  rows.textContent = '';
  const list = filtered();
  $('empty').hidden = list.length > 0;
  $('info').textContent = t('shownOf', list.length, games.length);
  renderBatchBar();
  for (const g of list) {
    const v = view(g);
    const date = gameTime(g) ? fmtDate(gameTime(g)) : '—';
    const outcomeTxt = v.outcome ? t(OUTCOME_KEYS[v.outcome]) + (v.reason ? ` (${v.reason})` : '') : (g.result || '—');
    const link = g.url ? el('a', { href: g.url, target: '_blank', rel: 'noopener', text: t('linkOpen') }) : '';
    if (link) link.addEventListener('click', (e) => e.stopPropagation());
    const replayBtn = (g.moves || []).length ? el('a', { class: 'replay-link', href: replayUrl(g.id), target: '_blank', rel: 'noopener', title: t('btnReplay'), text: t('btnReplayShort') }) : '';
    if (replayBtn) replayBtn.addEventListener('click', (e) => e.stopPropagation());
    const cb = el('input', { type: 'checkbox', checked: selected.has(g.id), disabled: (g.moves || []).length < 2 });
    cb.addEventListener('click', (e) => e.stopPropagation());
    cb.addEventListener('change', () => { if (cb.checked) selected.add(g.id); else selected.delete(g.id); renderBatchBar(); });
    const tr = el('tr', { class: 'game' },
      el('td', { class: 'sel' }, cb),
      el('td', { text: date }),
      el('td', null, v.opp, (g.analyses || []).length ? el('span', { class: 'brain', title: t('aiAvailable'), text: '🧠' }) : null, g.engine ? el('span', { class: 'brain', title: t('engAvailable'), text: '⚙' }) : null),
      el('td', { text: v.color === 'white' ? t('colorWhite') : v.color === 'black' ? t('colorBlack') : '—' }),
      el('td', { class: v.outcome, text: outcomeTxt }),
      el('td', { text: fmtTimeControl(g) || '—' }),
      el('td', { text: String(Math.ceil((g.moves || []).length / 2)) }),
      el('td', { text: g.source || '' }),
      el('td', null, replayBtn, replayBtn && link ? ' ' : '', link),
    );
    tr.addEventListener('click', () => {
      if (expanded.has(g.id)) expanded.delete(g.id); else expanded.add(g.id);
      render();
    });
    rows.append(tr);
    if (expanded.has(g.id)) rows.append(detailRow(g));
  }
}

function detailRow(g) {
  const pgn = L.buildPgn(g);
  const ta = el('textarea', { class: 'pgn', readOnly: true, value: pgn });
  const copy = el('button', { text: t('btnCopyPgn') });
  copy.addEventListener('click', async () => {
    try { await navigator.clipboard.writeText(pgn); } catch (_) { ta.select(); document.execCommand('copy'); }
    copy.textContent = t('btnCopied');
    setTimeout(() => { copy.textContent = t('btnCopyPgn'); }, 1500);
  });
  const del = el('button', { class: 'danger', text: t('btnDelete') });
  del.addEventListener('click', async () => {
    if (!confirm(t('confirmDeleteGame'))) return;
    await chrome.storage.local.remove('g:' + g.id);
    expanded.delete(g.id);
    load();
  });
  const pgnA = el('button', { text: t('pgnDownload'), title: t('pgnTip') });
  pgnA.hidden = !PX.hasAnnotations(g);
  pgnA.addEventListener('click', () => download(`chess-recorder-${g.id}.pgn`, PX.buildAnnotatedPgn(g, { lang: userLang(), username }), 'application/x-chess-pgn'));
  const replay = el('a', { class: 'btn-link', href: replayUrl(g.id), target: '_blank', rel: 'noopener', text: t('btnReplay') });
  replay.hidden = !(g.moves || []).length;
  const movesText = (g.moves || []).length ? L.formatMoves(g.moves) : t('noMovesRecorded');
  const td = el('td', { colSpan: 9 },
    el('h3', { text: t('headingMoves') }),
    el('div', { class: 'moves', text: movesText }),
    el('h3', { text: t('headingPgn') }),
    ta,
    el('div', { class: 'actions' }, replay, copy, pgnA, del),
    aiBlock(g),
  );
  td.addEventListener('click', (e) => e.stopPropagation());
  return el('tr', { class: 'detail' }, td);
}

// ----- ИИ -----
function toast(text) {
  const t = $('toast');
  t.textContent = text; t.hidden = false;
  clearTimeout(toast.h);
  toast.h = setTimeout(() => { t.hidden = true; }, 5000);
}

const aiKey = () => (ai.provider === 'openai' ? ai.openaiKey : ai.anthropicKey);
const providerName = (p) => (p === 'openai' ? 'ChatGPT' : 'Claude');

async function copyText(text) {
  try { await navigator.clipboard.writeText(text); return true; } catch (_) { return false; }
}

async function openChat(g, base, search) {
  const d = drafts[g.id];
  const user = d && d.text ? d.text : A.buildAnalysisPrompt(g, username, userLang());
  const full = ai.systemPrompt + '\n\n---\n\n' + user;
  const ok = await copyText(full);
  const url = base + search + encodeURIComponent(full);
  if (url.length > 8000) {
    window.open(base, '_blank', 'noopener');
    toast(ok ? t('toastPromptCopiedPaste') : t('toastCopyFailed'));
  } else {
    window.open(url, '_blank', 'noopener');
    toast(ok ? t('toastPromptCopied') : t('toastCopyFailed'));
  }
}

async function mutateGame(id, fn) {
  const key = 'g:' + id;
  const cur = (await chrome.storage.local.get(key))[key];
  if (!cur) return;
  fn(cur);
  await chrome.storage.local.set({ [key]: cur });
}

async function runAnalysis(g) {
  const run = runs[g.id] = { text: '', thinking: true, status: 'run', err: '', controller: new AbortController(), ui: null, shown: null, chars: 0 };
  updateAi(g.id);
  try {
    const Chess = await loadChess();
    const res = await C.runStructuredAnalysis({
      game: g, username, settings: ai, lang: userLang(), Chess, signal: run.controller.signal,
      onText: (_, all) => { run.thinking = false; run.chars = all.length; updateAi(g.id); },
      onThinking: () => { updateAi(g.id); },
    });
    run.thinking = false;
    run.note = res.truncated ? t('aiTruncated') : '';
    await mutateGame(g.id, (rec) => { rec.analyses = (rec.analyses || []).concat([res.record]); });
    run.status = 'done';
  } catch (e) {
    run.thinking = false;
    if (e && e.name === 'AbortError') {
      run.status = 'abort';
      run.note = t('aiStopped');
    } else {
      run.status = 'error';
      run.err = e && e.code === 'refused' ? t('aiRefused') : e && e.code === 'invalid' ? t('rpInvalidAnswer', e.message) : (e && e.message) || String(e);
    }
  }
  updateAi(g.id);
}

function updateAi(id) {
  const run = runs[id];
  if (!run || !run.ui) return;
  const u = run.ui;
  u.status.className = 'ai-status muted' + (run.status === 'error' ? ' err' : '');
  u.status.textContent = run.status === 'run' ? (run.thinking ? t('aiThinking') : t('rpReceivedChars', run.chars || 0))
    : run.status === 'error' ? run.err : (run.note || '');
  u.stop.hidden = run.status !== 'run';
  if (run.status === 'run') {
    u.sel.hidden = true;
  } else if (run.status === 'done') {
    run.status = 'idle'; run.shown = null;
    load(); // перерисовка: покажет сохранённый разбор
  }
}

function aiBlock(g) {
  const keyOk = !!(aiKey() || '').trim();
  const run = runs[g.id] || (runs[g.id] = { text: '', status: 'idle' });
  const box = el('div', { class: 'ai-box' }, el('h3', { text: t('aiHeading') }));
  const api = el('button', { class: 'primary', text: t('aiAnalyzeApi', providerName(ai.provider)) });
  api.disabled = !keyOk || run.status === 'run';
  api.addEventListener('click', () => runAnalysis(g));
  const stop = el('button', { class: 'danger', text: t('aiStop'), hidden: run.status !== 'run' });
  stop.addEventListener('click', () => run.controller && run.controller.abort());
  const bClaude = el('button', { text: t('aiOpenClaude') });
  bClaude.addEventListener('click', () => openChat(g, 'https://claude.ai/new', '?q='));
  const bGpt = el('button', { text: t('aiOpenChatgpt') });
  bGpt.addEventListener('click', () => openChat(g, 'https://chatgpt.com/', '?q='));
  const draft = drafts[g.id] || (drafts[g.id] = { open: false, text: '' });
  const bPrompt = el('button', { text: draft.open ? t('aiHidePrompt') : t('aiShowPrompt') });
  const ta = el('textarea', { hidden: !draft.open, value: draft.text || A.buildAnalysisPrompt(g, username, userLang()) });
  if (draft.open && !draft.text) draft.text = ta.value;
  ta.addEventListener('input', () => { draft.text = ta.value; });
  bPrompt.addEventListener('click', () => {
    draft.open = !draft.open;
    ta.hidden = !draft.open;
    if (draft.open && !draft.text) { draft.text = ta.value; }
    if (!draft.open) draft.text = ''; // скрыли — вернулись к автосборке
    bPrompt.textContent = draft.open ? t('aiHidePrompt') : t('aiShowPrompt');
  });
  box.append(el('div', { class: 'actions' }, api, stop, bClaude, bGpt, bPrompt));
  if (!keyOk) box.append(el('div', { class: 'muted', text: t('aiNeedKey', providerName(ai.provider)) }));
  box.append(ta);

  const status = el('div', { class: 'ai-status muted' });
  const out = el('div', { class: 'ai-out' });
  const sel = el('select');
  const del = el('button', { class: 'danger', text: t('aiDeleteAnalysis') });
  const list = g.analyses || [];
  const selRow = el('div', { class: 'actions' }, sel, del);
  selRow.hidden = !list.length || run.status === 'run';
  list.forEach((a, i) => sel.append(el('option', { value: String(i), text: `${fmtDate(a.createdAt)} · ${providerName(a.provider)} · ${a.model}` })));
  sel.value = String(list.length - 1);
  const showSel = () => { const a = list[+sel.value]; out.innerHTML = a ? A.renderMarkdown(N.analysisToMarkdown(a)) : ''; };
  sel.addEventListener('change', showSel);
  del.addEventListener('click', async () => {
    const a = list[+sel.value];
    if (!a || !confirm(t('confirmDeleteAnalysis'))) return;
    await mutateGame(g.id, (rec) => { rec.analyses = (rec.analyses || []).filter((x) => !(x.createdAt === a.createdAt && x.provider === a.provider && x.model === a.model)); if (!rec.analyses.length) delete rec.analyses; });
  });
  box.append(selRow, status, out);
  if (run.status !== 'run') showSel();
  run.ui = { status, out, stop, sel: selRow };
  updateAi(g.id);
  return box;
}

// ----- настройки ИИ -----
function fillAiForm() {
  $('aiProvider').value = ai.provider;
  $('anthropicKey').value = ai.anthropicKey;
  $('openaiKey').value = ai.openaiKey;
  $('anthropicModel').value = ai.anthropicModel;
  $('openaiModel').value = ai.openaiModel;
  $('aiEffort').value = ai.effort;
  $('aiSystemPrompt').value = ai.systemPrompt;
}
$('aiSave').addEventListener('click', async () => {
  const s = A.withDefaults({
    provider: $('aiProvider').value, anthropicKey: $('anthropicKey').value.trim(), openaiKey: $('openaiKey').value.trim(),
    anthropicModel: $('anthropicModel').value.trim(), openaiModel: $('openaiModel').value.trim(),
    effort: $('aiEffort').value, systemPrompt: A.isDefaultPrompt($('aiSystemPrompt').value) ? '' : $('aiSystemPrompt').value,
  }, userLang());
  // empty systemPrompt = "use the built-in default for the current language"
  await chrome.storage.local.set({ aiSettings: Object.assign({}, s, { systemPrompt: s.promptCustomized ? s.systemPrompt : '' }) });
  ai = s;
  renderBatchBar();
  $('aiSaved').textContent = t('aiSaved');
  setTimeout(() => { $('aiSaved').textContent = ''; }, 2000);
  render();
});
$('aiReset').addEventListener('click', () => { $('aiSystemPrompt').value = A.defaultSystemPrompt(userLang()); });

// ----- пакетный разбор (Anthropic Message Batches) -----
const hasStructured = (g) => (g.analyses || []).some((a) => N.isStructured(a));
const BATCH_STATUS_KEYS = { in_progress: 'batchStInProgress', canceling: 'batchStCanceling', ended: 'batchStEnded' };

function renderBatchBar() {
  const anth = ai.provider === 'anthropic';
  $('batchBar').hidden = !anth;
  $('batchPanel').hidden = !batches.length;
  const ids = new Set(games.map((g) => g.id));
  for (const id of [...selected]) if (!ids.has(id)) selected.delete(id);
  $('selCount').textContent = t('batchSelected', selected.size);
  $('batchRun').disabled = !selected.size || !(ai.anthropicKey || '').trim();
  const all = $('selAll'), list = filtered().filter((g) => (g.moves || []).length >= 2);
  all.checked = list.length > 0 && list.every((g) => selected.has(g.id));
  if (!$('batchRun').disabled) $('batchMsg').textContent = ''; else if (anth && !(ai.anthropicKey || '').trim()) $('batchMsg').textContent = t('batchNoKey');
  renderBatchList();
}

function renderBatchList() {
  const box = $('batchList');
  box.textContent = '';
  for (const b of batches) {
    const p = B.progress(b);
    const row = el('div', { class: 'batch-row' },
      el('span', { text: fmtDate(b.createdAt) }),
      el('span', { class: 'badge-st ' + b.status, text: t(BATCH_STATUS_KEYS[b.status] || 'batchStInProgress') }),
      el('span', { text: t('batchGames', (b.gameIds || []).length) }),
      el('progress', { max: p.total || 1, value: p.done }),
      el('span', { class: 'muted', text: `${p.done}/${p.total}` }),
    );
    if (b.done) {
      const bad = Object.values(b.outcomes || {}).filter((x) => x !== 'ok').length;
      row.append(el('span', { text: t('batchSaved', b.saved || 0) }));
      if (bad) row.append(el('span', { class: 'muted', title: Object.entries(b.outcomes || {}).filter(([, v]) => v !== 'ok').map(([k, v]) => `${k}: ${v}`).join('\n'), text: t('batchProblems', bad) }));
    } else {
      if (b.status === 'in_progress') {
        const cancel = el('button', { class: 'danger', text: t('batchCancel') });
        cancel.addEventListener('click', async () => {
          if (!confirm(t('batchCancelConfirm'))) return;
          const r = await chrome.runtime.sendMessage({ type: 'batch-cancel', id: b.id });
          if (r && !r.ok) alert(r.error || '');
        });
        row.append(cancel);
      }
      const check = el('button', { text: t('batchCheckNow') });
      check.addEventListener('click', async () => { check.disabled = true; await chrome.runtime.sendMessage({ type: 'batch-poll' }); check.disabled = false; });
      row.append(check);
    }
    if (b.lastError) row.append(el('span', { class: 'err', text: b.lastError }));
    box.append(row);
  }
}

$('selAll').addEventListener('change', () => {
  for (const g of filtered()) if ((g.moves || []).length >= 2) { if ($('selAll').checked) selected.add(g.id); else selected.delete(g.id); }
  render();
});
$('batchClear').addEventListener('click', () => { selected.clear(); render(); });
$('batchPick').addEventListener('click', () => {
  const n = Math.max(1, Math.min(500, parseInt($('batchN').value, 10) || 10));
  selected.clear();
  for (const g of filtered().filter((x) => (x.moves || []).length >= 2 && !hasStructured(x)).slice(0, n)) selected.add(g.id); // games уже по убыванию даты
  render();
});
$('batchRun').addEventListener('click', async () => {
  const list = games.filter((g) => selected.has(g.id));
  if (!list.length) return;
  const est = B.estimate(list, { username, settings: ai, lang: userLang() });
  if (!confirm(t('batchConfirm', list.length, ai.anthropicModel, est.input.toLocaleString(I18n.locale()), est.output.toLocaleString(I18n.locale())))) return;
  $('batchRun').disabled = true;
  $('batchMsg').textContent = t('batchSending');
  try {
    const r = await chrome.runtime.sendMessage({ type: 'batch-create', gameIds: list.map((g) => g.id), lang: userLang() });
    $('batchMsg').textContent = r && r.ok ? t('batchCreated', r.count) : t('batchFailed', (r && r.error) || '?');
    if (r && r.ok) { selected.clear(); $('batchPanel').open = true; await load(); }
  } catch (e) { $('batchMsg').textContent = t('batchFailed', (e && e.message) || String(e)); }
  renderBatchBar();
});

// ----- автоматический разбор -----
function fillAutoForm() {
  $('autoEnabled').checked = autoCfg.enabled; $('autoLosses').checked = autoCfg.onlyLosses; $('autoRated').checked = autoCfg.onlyRated;
  $('autoMode').value = autoCfg.mode; $('autoMax').value = String(autoCfg.maxPerDay);
  for (const c of document.querySelectorAll('#autoBox input[data-tc]')) c.checked = autoCfg.timeClasses[c.dataset.tc] !== false;
  const pend = AU.pendingCount(autoState.queue);
  $('autoStatus').textContent = pend ? t('autoPending', pend) : '';
}
async function saveAuto() {
  const tcs = {};
  for (const c of document.querySelectorAll('#autoBox input[data-tc]')) tcs[c.dataset.tc] = c.checked;
  autoCfg = AU.normalizeAuto(Object.assign({}, autoCfg, {
    enabled: $('autoEnabled').checked, onlyLosses: $('autoLosses').checked, onlyRated: $('autoRated').checked,
    mode: $('autoMode').value, maxPerDay: $('autoMax').value, timeClasses: tcs,
  }));
  await chrome.storage.local.set({ autoSettings: autoCfg });
  $('autoSaved').textContent = t('aiSaved');
  setTimeout(() => { $('autoSaved').textContent = ''; }, 1500);
}
$('autoBox').addEventListener('change', saveAuto);

// ----- события -----
for (const id of ['q', 'res', 'src']) $(id).addEventListener('input', render);
$('exportAnnotated').addEventListener('click', () => {
  const list = filtered().filter(PX.hasAnnotations);
  if (!list.length) return alert(t('pgnNoAnnotated'));
  download('chess-recorder-annotated.pgn', PX.buildAnnotatedPgnMany(list, { lang: userLang(), username }), 'application/x-chess-pgn');
});

$('exportPgn').addEventListener('click', () => {
  const list = filtered();
  if (!list.length) return alert(t('alertNothingToExport'));
  download('chess-recorder.pgn', list.map((g) => L.buildPgn(g).trim()).join('\n\n') + '\n', 'application/x-chess-pgn');
});
$('exportJson').addEventListener('click', async () => {
  const { training } = await chrome.storage.local.get('training'); // статистика тренировки едет вместе с партиями
  const data = { version: 1, exportedAt: new Date().toISOString(), games };
  if (training && Object.keys(training).length) data.training = training;
  download('chess-recorder.json', JSON.stringify(data, null, 1), 'application/json');
});
$('importJson').addEventListener('click', () => $('file').click());
$('file').addEventListener('change', async (e) => {
  const f = e.target.files[0];
  e.target.value = '';
  if (!f) return;
  try {
    const data = JSON.parse(await f.text());
    const list = Array.isArray(data) ? data : data.games;
    if (!Array.isArray(list)) throw new Error(t('errNoGamesArray'));
    const all = await chrome.storage.local.get(null);
    const out = {};
    let n = 0;
    for (const g of list) {
      if (!g || typeof g !== 'object' || !g.id) continue;
      const key = 'g:' + g.id;
      out[key] = L.mergeRecords(out[key] || all[key], g);
      n++;
    }
    const entries = Object.entries(out);
    for (let i = 0; i < entries.length; i += 300) await chrome.storage.local.set(Object.fromEntries(entries.slice(i, i + 300)));
    if (!Array.isArray(data) && data.training && typeof data.training === 'object') { // при совпадении побеждает задача с большим числом попыток
      const merged = Object.assign({}, all.training || {});
      for (const [id, st] of Object.entries(data.training)) {
        if (st && typeof st === 'object' && (!merged[id] || (st.attempts || 0) > (merged[id].attempts || 0))) merged[id] = st;
      }
      await chrome.storage.local.set({ training: merged });
    }
    alert(t('alertImported', n));
    load();
  } catch (err) {
    alert(t('alertImportFailed', err.message));
  }
});
$('sync').addEventListener('click', async () => {
  const b = $('sync');
  b.disabled = true;
  $('info').textContent = t('popupSyncing');
  const res = await chrome.runtime.sendMessage({ type: 'sync' });
  b.disabled = false;
  $('info').textContent = (res && (res.text || res.error)) || '';
  await load();
});
chrome.storage.onChanged.addListener((ch) => { if (Object.keys(ch).some((k) => k.startsWith('g:') || k === 'batches' || k === 'autoQueue')) load().then(fillAutoForm); });

$('lang').addEventListener('change', async () => {
  const { settings } = await chrome.storage.local.get('settings');
  await chrome.storage.local.set({ settings: Object.assign({ username: '' }, settings, { lang: $('lang').value }) });
});

(async () => {
  await I18n.init();
  I18n.apply();
  const { settings } = await chrome.storage.local.get('settings');
  $('lang').value = (settings && settings.lang) || 'auto';
  await load();
  fillAiForm();
  fillAutoForm();
  chrome.runtime.sendMessage({ type: 'clear-badge' }).catch(() => {}); // страницу открыли — значок «разбор готов» сбрасываем
  I18n.onChange(async () => {
    I18n.apply();
    chrome.storage.local.get('settings').then((r) => { $('lang').value = (r.settings && r.settings.lang) || 'auto'; });
    for (const k of Object.keys(drafts)) delete drafts[k]; // drafts were built in the old language
    await load();
    fillAiForm();
    fillAutoForm();
  });
})();
