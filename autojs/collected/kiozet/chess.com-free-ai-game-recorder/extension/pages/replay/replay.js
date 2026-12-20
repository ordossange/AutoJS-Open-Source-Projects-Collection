import { Chess } from '../../vendor/chess.js';
import { renderBoard as paintBoard, drawArrows as paintArrows } from '../shared/board.js';

const L = self.ChessLib, A = self.ChessAnalysis, N = self.ChessAnnotations, C = self.ChessChat, M = self.MoveRefs;
const EN = self.ChessEngine, EV = self.ChessEval, CK = self.ChessClock, TH = self.ChessThemes, PX = self.ChessPgnExport;
const $ = (id) => document.getElementById(id);
const t = (...a) => I18n.t(...a);
const lang = () => I18n.lang();

const SYM = { brilliant: '!!', great: '!', best: '★', good: '', book: '📖', inaccuracy: '?!', mistake: '?', blunder: '??', missed_win: '✗' };
const CLS_KEY = {
  brilliant: 'clsBrilliant', great: 'clsGreat', best: 'clsBest', good: 'clsGood', book: 'clsBook',
  inaccuracy: 'clsInaccuracy', mistake: 'clsMistake', blunder: 'clsBlunder', missed_win: 'clsMissedWin',
};
const PHASE_KEY = { opening: 'phaseOpening', middlegame: 'phaseMiddlegame', endgame: 'phaseEndgame' };
const ERROR_CLASSES = ['inaccuracy', 'mistake', 'blunder', 'missed_win'];

// Вид списка ходов (⋯): что показывать; хранится в localStorage (может быть недоступен).
function loadView() {
  const v = { time: true, engine: true, dots: true };
  try { Object.assign(v, JSON.parse(localStorage.getItem('cr.moveView') || '{}')); } catch (_) { /* ignore */ }
  return { time: v.time !== false, engine: v.engine !== false, dots: v.dots !== false };
}
function saveView() { try { localStorage.setItem('cr.moveView', JSON.stringify(S.view)); } catch (_) { /* ignore */ } }

const S = {
  game: null, username: '', ai: A.withDefaults(null, 'en'), orient: 'white',
  sans: [], rp: null, cursor: 0, variation: null, selected: null, chatArrows: [], autoTimer: null,
  anIdx: -1, byPly: new Map(), anCtl: null, finder: () => [], userColor: null, expl: { mentions: new Map() },
  chats: [], chat: null, chatCtl: null, chatChars: 0, chatPending: null,
  anProv: 'anthropic', chatPref: 'anthropic', manualPending: null, tab: 'analysis',
  // движок: оценки партии, классификация, часы, живая оценка
  first: 'white', engCls: null, evalBy: new Map(), time: { has: false, spent: [], clocks: [], base: null }, tcap: 10,
  view: loadView(), engine: null, engCtl: null, hint: false, live: null, liveCtl: null, liveTimer: null, liveBusy: false, depth: 14,
};

function el(tag, props, ...children) {
  const e = document.createElement(tag);
  if (props) for (const [k, v] of Object.entries(props)) {
    if (k === 'class') e.className = v; else if (k === 'text') e.textContent = v; else e[k] = v;
  }
  for (const c of children) if (c != null) e.append(c);
  return e;
}
const refLabels = () => ({ game: t('mvrefGameTip'), var: t('mvrefVarTip'), bad: t('mvrefBad') });
// Move references in any AI text become buttons (built from escaped segments only, see ChessAnalysis.renderMarkdown).
const mdOpts = () => ({ linkRefs: M.makeLinker(S.finder, refLabels()) });
const md = (node, text) => { node.innerHTML = A.renderMarkdown(text, mdOpts()); return node; };
const rich = (text, tag) => { const n = el(tag || 'span'); n.innerHTML = A.renderInline(text, mdOpts()); return n; };
const plainText = (s) => String(s || '').replace(/[*_`#>]/g, '').replace(/\s+/g, ' ').trim();
const fmtDate = (ms) => new Date(ms).toLocaleString(I18n.locale(), { dateStyle: 'short', timeStyle: 'short' });
const providerName = (p) => {
  if (p === 'manual') return t('rpManual');
  const base = C.baseProvider(p);
  const n = base === 'openai' ? 'ChatGPT' : 'Claude';
  return C.isManualProvider(p) ? `${n} (${t('rpManual')})` : n;
};
const aiKey = (p) => (C.baseProvider(p || S.ai.provider) === 'openai' ? S.ai.openaiKey : S.ai.anthropicKey) || '';
const modelOf = (p) => (C.baseProvider(p) === 'openai' ? S.ai.openaiModel : S.ai.anthropicModel);
const normProv = (p) => (p === 'openai' ? 'openai' : 'anthropic');
const refusalText = (e) => { const r = e && (e.refusal || e.refusalText); return r ? t('rpRefusedWith', r) : t('aiRefused'); };

function toast(text) {
  const x = $('toast');
  x.textContent = text; x.hidden = false;
  clearTimeout(toast.h);
  toast.h = setTimeout(() => { x.hidden = true; }, 5000);
}
async function copyText(text) {
  try { await navigator.clipboard.writeText(text); return true; } catch (_) { return false; }
}

// ---------- хранилище ----------
async function mutateGame(fn) {
  const key = 'g:' + S.game.id;
  const cur = (await chrome.storage.local.get(key))[key] || S.game;
  fn(cur);
  await chrome.storage.local.set({ [key]: cur });
  S.game = cur;
  return cur;
}

// ---------- состояние позиции ----------
const total = () => S.rp.moves.length;

function shown() {
  const v = S.variation;
  if (v) return { fen: v.fens[v.idx], last: v.idx > 0 ? v.moves[v.idx - 1] : null };
  return { fen: S.rp.fens[S.cursor], last: S.cursor > 0 ? S.rp.moves[S.cursor - 1] : null };
}

function currentAnalysis() {
  const list = S.game.analyses || [];
  return list[S.anIdx] || null;
}
const currentStructured = () => { const a = currentAnalysis(); return N.isStructured(a) ? a.data : null; };

function rebuildByPly() {
  S.byPly = new Map();
  const d = currentStructured();
  if (d) for (const m of d.moves || []) if (!m.invalid && !S.byPly.has(m.ply)) S.byPly.set(m.ply, m);
  rebuildExplain();
}

// ---------- пояснения к ходам ----------
/** Index of everything the analysis / chats say about each ply: sentences that contain a game reference to it. */
function rebuildExplain() {
  const mentions = new Map();
  const scan = (text, src, extra) => {
    for (const sn of M.splitSentences(String(text || ''))) {
      const seen = new Set();
      for (const r of S.finder(sn.text)) {
        if (r.kind !== 'game' || seen.has(r.ply)) continue;
        seen.add(r.ply);
        if (!mentions.has(r.ply)) mentions.set(r.ply, []);
        mentions.get(r.ply).push(Object.assign({ src, sentence: sn.text }, extra));
      }
    }
  };
  const a = currentAnalysis();
  const d = currentStructured();
  if (d) {
    scan(d.summary, 'summary');
    if (d.opening) scan(d.opening.comment, 'opening');
    for (const r of d.recommendations || []) scan(r, 'recs');
  } else if (a) scan(a.text, 'text');
  const chats = S.chats.some((c) => S.chat && c.id === S.chat.id) || !S.chat ? S.chats : S.chats.concat([S.chat]);
  for (const c of chats) c.messages.forEach((m, i) => { if (m.role === 'assistant') scan(m.parsed ? m.parsed.message : m.displayText, 'chat', { chatId: c.id, idx: i }); });
  S.expl = { mentions };
}

/** Everything known about `ply`: {ann, mistakes, goods, phases, mentions}. */
function explainPly(ply) {
  const d = currentStructured();
  return {
    ann: S.byPly.get(ply) || null,
    mistakes: d ? (d.key_mistakes || []).filter((x) => x.ply === ply) : [],
    goods: d ? (d.good_moves || []).filter((x) => x.ply === ply) : [],
    phases: d ? (d.phases || []).filter((p) => p.from_ply === ply) : [],
    mentions: S.expl.mentions.get(ply) || [],
  };
}
function explSnippet(ply) {
  const e = explainPly(ply);
  const txt = (e.ann && e.ann.comment) || (e.mistakes[0] && e.mistakes[0].explanation) || (e.goods[0] && e.goods[0].explanation)
    || (e.phases[0] && e.phases[0].comment) || (e.mentions[0] && e.mentions[0].sentence) || '';
  const p = plainText(txt);
  return p.length > 120 ? p.slice(0, 117) + '…' : p;
}

function goto(ply) {
  exitVariation(false);
  S.cursor = Math.max(0, Math.min(total(), ply));
  S.selected = null; S.chatArrows = [];
  renderPosition();
}

function enterVariation(o) {
  const pl = N.playLine(Chess, o.startFen, o.sans);
  if (pl.error) { toast(t('rpBadFen')); return; }
  if (!pl.sans.length) { toast(t('rpEmptyVariation')); return; }
  stopAuto();
  S.variation = {
    title: o.title, kind: o.kind, startFen: pl.startFen, sans: pl.sans, moves: pl.moves, fens: pl.fens,
    idx: Math.max(0, Math.min(pl.sans.length, o.idx != null ? o.idx : 1)), basePly: o.basePly != null ? o.basePly : S.cursor,
    warn: pl.truncatedAt >= 0 ? t('rpVarTruncated', o.sans[pl.truncatedAt]) : '',
  };
  S.selected = null; S.chatArrows = [];
  renderPosition();
}

function exitVariation(render) {
  if (!S.variation) return;
  S.variation = null; S.selected = null;
  if (render !== false) renderPosition();
}

function varStep(d, abs) {
  const v = S.variation;
  if (!v) return;
  v.idx = Math.max(0, Math.min(v.sans.length, abs != null ? abs : v.idx + d));
  S.selected = null;
  renderPosition();
}

function step(d) {
  if (S.variation) varStep(d); else goto(S.cursor + d);
}

// ---------- ходы пользователя ----------
function onSquare(sq) {
  const { fen } = shown();
  const g = new Chess(fen);
  if (S.selected) {
    const cands = g.moves({ square: S.selected, verbose: true }).filter((m) => m.to === sq);
    if (cands.length) { playUserMove(g, cands.find((m) => m.promotion === 'q') || cands[0]); return; }
  }
  const p = g.get(sq);
  S.selected = p && p.color === g.turn() && S.selected !== sq ? sq : null;
  renderBoard();
}

function playUserMove(g, m) {
  const fen = g.fen();
  const mv = g.move({ from: m.from, to: m.to, promotion: m.promotion });
  let v = S.variation;
  if (!v) {
    v = S.variation = { title: '', kind: 'explore', startFen: fen, sans: [], moves: [], fens: [fen], idx: 0, basePly: S.cursor, warn: '' };
  }
  v.sans = v.sans.slice(0, v.idx); v.moves = v.moves.slice(0, v.idx); v.fens = v.fens.slice(0, v.idx + 1);
  v.sans.push(mv.san);
  v.moves.push({ san: mv.san, from: mv.from, to: mv.to });
  v.fens.push(g.fen());
  v.idx = v.sans.length;
  v.kind = 'explore'; v.warn = '';
  S.selected = null; S.chatArrows = [];
  stopAuto();
  renderPosition();
}

// ---------- доска ----------
function renderBoard() {
  const { fen, last } = shown();
  paintBoard($('board'), { Chess, fen, orient: S.orient, last, selected: S.selected, onSquare });
  drawArrows();
}

function drawArrows() {
  const list = [];
  if (!S.variation) { const a = S.byPly.get(S.cursor); if (a) list.push(...N.cleanArrows(a.arrows)); }
  else if (S.variation.kind === 'ref' && S.variation.idx > 0) { const mv = S.variation.moves[S.variation.idx - 1]; if (mv) list.push({ from: mv.from, to: mv.to, color: 'blue' }); }
  list.push(...N.cleanArrows(S.chatArrows));
  if (S.hint) { // подсказка движка: лучший ход в показанной позиции
    const cur = currentEval();
    const u = cur && cur.best_uci;
    if (u && /^[a-h][1-8][a-h][1-8]/.test(u)) list.push({ from: u.slice(0, 2), to: u.slice(2, 4), color: 'blue', opacity: 0.7 });
  }
  paintArrows($('arrows'), list, S.orient);
}

// ---------- движок и время: данные по полуходу ----------
const engClsAt = (ply) => (S.engCls && S.engCls[ply]) || null;
const errClsAt = (ply) => { const e = engClsAt(ply), a = S.byPly.get(ply); return EV.errorClassOf(e && e.cls, a && a.classification); };
const spentAt = (ply) => (S.time.has && S.time.spent[ply - 1] != null ? S.time.spent[ply - 1] : null);
const unitSec = () => t('tmUnit');
const isMine = (ply) => !S.userColor || EV.colorOfPly(ply, S.first) === S.userColor;
const rushedAt = (ply) => isMine(ply) && CK.isRushed(spentAt(ply), S.time.base, errClsAt(ply));
const engClsLabel = (c) => (c.missedMate ? t('engMissedMate') : t(CLS_KEY[c.cls]));
const verifyAt = (ply) => { const a = currentAnalysis(); return (a && a.verify && a.verify.items && a.verify.items[ply]) || null; };

// ---------- список ходов ----------
function renderMoves() {
  const box = $('moves');
  box.textContent = '';
  const only = $('filterErrors').checked;
  const n = total();
  for (let i = 0; i < n; i += 2) {
    if (only && !errClsAt(i + 1) && !(i + 2 <= n && errClsAt(i + 2))) continue;
    box.append(el('div', { class: 'num', text: `${i / 2 + 1}.` }));
    for (const ply of [i + 1, i + 2]) {
      if (ply > n) { box.append(el('span')); continue; }
      const ann = S.byPly.get(ply);
      const ec = engClsAt(ply);
      const ecErr = ec && EV.ERROR_CLASSES.includes(ec.cls) ? ec : null;
      const V = S.view;
      // Одна основная отметка: ИИ, если он есть, иначе движок (если показ отметок движка включён).
      const k = ann ? ann.classification : (V.engine && ecErr ? ecErr.cls : '');
      const b2 = el('button', { class: 'mv' + (k ? ' k-' + k : '') + (ply === S.cursor ? ' cur' : '') });
      b2.dataset.ply = String(ply);
      b2.append(el('span', { text: S.rp.moves[ply - 1].san }));
      if (k && SYM[k]) b2.append(el('span', { class: 'sym', text: SYM[k] }));
      // Движок расходится с ИИ — маленькая цветная точка; подробности в панели хода.
      const disagree = ann && ec && (ecErr ? ecErr.cls !== ann.classification : ERROR_CLASSES.includes(ann.classification) || ann.classification === 'missed_win');
      if (V.engine && disagree) b2.append(el('span', { class: 'dis ek-' + (ecErr ? ecErr.cls : 'ok'), title: `${t('engLabel')}: ${ecErr ? engClsLabel(ecErr) : t('clsGood')}` }));
      const sp = spentAt(ply);
      const rushed = rushedAt(ply);
      const snip = explSnippet(ply);
      const right = el('span', { class: 'mr' });
      if (rushed) right.append(el('span', { class: 'rush', text: '⚡', title: t('tmRushTip', CK.formatSpent(sp) + unitSec(), engClsLabelFor(ply)) }));
      if (V.time && sp != null) {
        right.append(el('span', { class: 'tm', text: CK.formatSpent(sp) + unitSec() }));
        const bar = el('span', { class: 'tbar' + (rushed ? ' rushed' : '') });
        bar.style.width = Math.max(2, Math.min(100, sp / S.tcap * 100)) + '%';
        b2.append(bar);
      }
      if (V.dots && snip) right.append(el('span', { class: 'edot' }));
      if (right.childNodes.length) b2.append(right);
      const tip = [ann ? t(CLS_KEY[ann.classification]) : '', ecErr ? `${t('engLabel')}: ${engClsLabel(ecErr)} (−${Math.round(ecErr.loss)}%)` : '', sp != null ? `${t('tmLabel')}: ${CK.formatSpent(sp)}${unitSec()}` : '', snip].filter(Boolean).join(' · ');
      if (tip) b2.title = tip;
      b2.addEventListener('click', () => goto(ply));
      box.append(b2);
    }
  }
  const cur = box.querySelector('.cur');
  if (cur) box.scrollTop = Math.max(0, cur.offsetTop - box.clientHeight / 2);
}
function engClsLabelFor(ply) {
  const e = engClsAt(ply), a = S.byPly.get(ply);
  if (e && EV.ERROR_CLASSES.includes(e.cls)) return engClsLabel(e);
  return a ? t(CLS_KEY[a.classification]) : '';
}

// ---------- аннотация ----------
function chipLine(startFen, sans, ctx) {
  const wrap = el('div', { class: 'chips' });
  const labels = N.lineLabels(startFen, sans);
  sans.forEach((s, i) => {
    const c = el('button', { class: 'chip', text: labels[i] });
    c.addEventListener('click', () => enterVariation(Object.assign({ startFen, sans, idx: i + 1 }, ctx)));
    wrap.append(c);
  });
  return wrap;
}

const SRC_KEY = { summary: 'rpSrcSummary', opening: 'rpSrcOpening', recs: 'rpSrcRecs', text: 'rpSrcText', chat: 'rpSrcChat' };

function renderMentions(list) {
  const wrap = el('div', { class: 'mentions' }, el('b', { text: t('rpMentionedIn') }));
  const ul = el('ul');
  for (const m of list) {
    const li = el('li', null, rich(m.sentence), ' ');
    if (m.src === 'chat') {
      const b = el('button', { class: 'src', text: `(${t(SRC_KEY.chat)})` });
      b.addEventListener('click', () => openChatMessage(m.chatId, m.idx));
      li.append(b);
    } else li.append(el('span', { class: 'src', text: `(${t(SRC_KEY[m.src] || SRC_KEY.text)})` }));
    ul.append(li);
  }
  wrap.append(ul);
  return wrap;
}

/** Блок «Движок: +1.3 → −2.1 (−34% шансов) · лучший: Nf3» + линия движка фишками. */
function engineBlock(ply) {
  const c = engClsAt(ply);
  if (!c) return null;
  const label = N.plyLabel(ply, S.rp.moves[ply - 1].san);
  const wrap = el('div', { class: 'eng-line' });
  const head = el('div', null, el('b', { text: t('engLabel') + ': ' }), `${EV.fmtScore(c.before)} → ${EV.fmtScore(c.after)}`);
  if (c.loss >= 1) head.append(' ', el('span', { class: 'muted', text: `(${t('engLoss', Math.round(c.loss))})` }));
  if (EV.ERROR_CLASSES.includes(c.cls)) head.append(' ', el('span', { class: 'badge k-' + c.cls, text: `${SYM[c.cls]} ${engClsLabel(c)}` }));
  head.append(' · ', c.best ? el('span', { text: '★ ' + t('engPlayedBest') }) : el('span', null, t('engBest') + ' ', el('b', { text: c.bestSan || '–' })));
  wrap.append(head);
  if (!c.best && c.pvSan && c.pvSan.length) {
    const before = S.rp.fens[ply - 1];
    const ctx = { title: t('engVarTitle', label), kind: 'engine', basePly: ply };
    wrap.append(chipLine(before, c.pvSan, ctx));
    const show = el('button', { class: 'row-gap', text: t('engShowLine') });
    show.addEventListener('click', () => enterVariation({ startFen: before, sans: c.pvSan, idx: 1, ...ctx }));
    wrap.append(show);
  }
  return wrap;
}

/** Время хода: потрачено / остаток / «спешка». */
function timeBlock(ply) {
  const sp = spentAt(ply), clk = S.time.has ? S.time.clocks[ply - 1] : null;
  if (clk == null) return null;
  const wrap = el('div', { class: 'time-line' }, el('b', { text: '⏱ ' + t('tmLabel') + ': ' }),
    sp != null ? CK.formatSpent(sp) + unitSec() : '–', ` · ${t('tmLeft')}: ${CK.formatClock(clk)}`);
  if (rushedAt(ply)) wrap.append(' ', el('span', { class: 'rush-note', text: '⚡ ' + t('tmRushTip', CK.formatSpent(sp) + unitSec(), engClsLabelFor(ply)) }));
  return wrap;
}

/** Проверка предложения ИИ движком: ✓ / ⚠. */
function verifyBlock(ply) {
  const v = verifyAt(ply);
  if (!v) return null;
  const ok = v.status === 'agree';
  const txt = ok ? t('engAgreeDetail', v.aiMove, fmtCp(v.bestCp)) : t('engDisagreeDetail', v.aiMove, fmtCp(v.aiCp), v.bestSan || '?', fmtCp(v.bestCp));
  return el('div', { class: 'verify ' + v.status }, el('b', { text: (ok ? '✓ ' + t('engAgree') : '⚠ ' + t('engDisagree')) + '. ' }), txt);
}
const fmtCp = (cp) => (Math.abs(cp) >= 1000 ? (cp > 0 ? '#' : '−#') : (cp > 0 ? '+' : cp < 0 ? '−' : '') + Math.abs(cp / 100).toFixed(1));

// ---------- темы и ссылки на lichess ----------
const THEME_PREFIX = 'theme_';
const themeLabel = (th) => t(THEME_PREFIX + th);
function themeLink(th) {
  const u = TH.lichessUrl(th);
  if (!u) return null;
  return el('a', { class: 'theme-link', href: u, target: '_blank', rel: 'noopener', text: themeLabel(th) + ' ↗', title: t('themeTrain', themeLabel(th)) });
}
/** Темы хода: теги ИИ, иначе осторожная эвристика по данным движка. */
function themesAt(ply) {
  const a = S.byPly.get(ply), c = engClsAt(ply);
  let heur = [];
  if (c && isMine(ply) && ['mistake', 'blunder', 'missed_win'].includes(c.cls)) {
    try { heur = TH.heuristicThemes({ Chess, fenAfter: S.rp.fens[ply], color: EV.colorOfPly(ply, S.first), cls: c.cls, missedMate: c.missedMate, afterBestUci: c.after && c.after.best_uci }); } catch (_) { heur = []; }
  }
  return TH.effectiveThemes(a && a.themes, heur);
}
function themeRow(themes) {
  const links = themes.map(themeLink).filter(Boolean);
  if (!links.length) return null;
  return el('div', { class: 'theme-row' }, el('b', { text: t('themesLabel') + ':' }), ...links);
}

function renderAnnot() {
  const box = $('annot');
  box.textContent = '';
  const structured = !!currentStructured();
  if (S.cursor === 0) { box.append(el('div', { class: 'muted', text: structured ? t('rpStartHint') : t('rpNoAnnotations') })); return; }
  const ply = S.cursor;
  const san = S.rp.moves[ply - 1].san;
  const e = explainPly(ply);
  const a = e.ann;
  const label = N.plyLabel(ply, san);
  if (!a && !e.mistakes.length && !e.goods.length && !e.phases.length && !e.mentions.length) {
    box.append(el('div', { class: 'ann-head', text: label }));
    for (const x of [engineBlock(ply), timeBlock(ply)]) if (x) box.append(x);
    box.append(el('div', { class: 'muted', text: structured ? t('rpNoAnnotationHere') : t('rpNoAnnotations') }));
    const ask = el('button', { class: 'primary ask-box', text: t('rpAskAiMove') });
    ask.addEventListener('click', () => askAboutPly(ply));
    box.append(el('div', { class: 'ask-box' }, ask));
    return;
  }
  if (a) box.append(el('div', { class: 'ann-head' }, el('span', { class: 'badge k-' + a.classification, text: `${SYM[a.classification] || ''} ${t(CLS_KEY[a.classification])}`.trim() }), el('span', { text: label })));
  else box.append(el('div', { class: 'ann-head', text: label }));
  for (const x of [engineBlock(ply), timeBlock(ply)]) if (x) box.append(x);
  { const tr = themeRow(themesAt(ply)); if (tr) box.append(tr); }
  if (a) {
    if (a.fixed_ply != null) box.append(el('div', { class: 'warn', text: t('rpWarnFixed', a.fixed_ply, a.ply) }));
    box.append(md(el('div', { class: 'ann-text' }), a.comment));
    if (a.eval_note) { const n = rich(a.eval_note, 'div'); n.className = 'eval-note'; box.append(n); }
    if (a.best_move_invalid) box.append(el('div', { class: 'warn', text: t('rpWarnBestIllegal') }));
    if (a.line && a.line.length) {
      const before = S.rp.fens[ply - 1];
      box.append(el('div', { class: 'row-gap' }, el('b', { text: t('rpBestMove') + ' ' }), a.best_move || a.line[0]));
      box.append(chipLine(before, a.line, { title: t('rpVariationOf', label), kind: 'ai', basePly: ply }));
      const vb = verifyBlock(ply);
      if (vb) box.append(vb);
      if (a.line_truncated) box.append(el('div', { class: 'warn', text: t('rpWarnLineTruncated') }));
      const show = el('button', { class: 'primary row-gap', text: t('rpShowVariation') });
      show.addEventListener('click', () => enterVariation({ startFen: before, sans: a.line, idx: 1, title: t('rpVariationOf', label), kind: 'ai', basePly: ply }));
      box.append(show);
    }
  }
  const same = (x) => a && plainText(a.comment) === plainText(x);
  const extra = (title, text) => { if (!same(text)) box.append(el('div', { class: 'expl' }, el('b', { text: title }), rich(text, 'span'))); };
  for (const x of e.mistakes) extra(t('rpExplKeyMistake'), x.explanation);
  for (const x of e.goods) extra(t('rpExplGoodMove'), x.explanation);
  for (const p of e.phases) extra(t('rpExplPhase', t(PHASE_KEY[p.phase])), p.comment);
  if (e.mentions.length) box.append(renderMentions(e.mentions));
}

// ---------- вариант ----------
function renderVar() {
  const v = S.variation;
  $('varPanel').hidden = !v;
  if (!v) return;
  $('varTitle').textContent = v.kind === 'explore' ? t('rpExploration') : v.title;
  const wrap = $('varMoves');
  wrap.textContent = '';
  const labels = N.lineLabels(v.startFen, v.sans);
  v.sans.forEach((s, i) => {
    const c = el('button', { class: 'chip' + (i + 1 === v.idx ? ' cur' : ''), text: labels[i] });
    c.addEventListener('click', () => varStep(0, i + 1));
    wrap.append(c);
  });
  $('varPrev').disabled = v.idx <= 0;
  $('varNext').disabled = v.idx >= v.sans.length;
  $('varHint').textContent = v.warn || (v.kind === 'explore' ? t('rpExploreHint') : v.kind === 'ref' ? t('mvrefVarTip') : '');
}

function renderPosition() {
  renderBoard();
  renderMoves();
  renderAnnot();
  renderVar();
  const lk = shown().fen + '|' + S.hint + '|' + (S.variation ? 1 : 0);
  if (lk !== S.liveKey) { S.liveKey = lk; requestLive(); } else renderEvalUi();
  const turn = shown().fen.split(' ')[1] === 'b' ? t('colorBlack') : t('colorWhite');
  $('posInfo').textContent = S.variation ? t('rpVarInfo', S.variation.idx, S.variation.sans.length, turn) : t('rpPosInfo', S.cursor, total(), turn);
  $('btnAuto').classList.toggle('on', !!S.autoTimer);
  $('btnAuto').textContent = S.autoTimer ? '❚❚' : '▷';
}

function stopAuto() {
  clearInterval(S.autoTimer); S.autoTimer = null;
  $('btnAuto').classList.remove('on'); $('btnAuto').textContent = '▷';
}
function toggleAuto() {
  if (S.autoTimer) { stopAuto(); return; }
  const atEnd = () => (S.variation ? S.variation.idx >= S.variation.sans.length : S.cursor >= total());
  if (atEnd()) { if (S.variation) varStep(0, 0); else goto(0); }
  S.autoTimer = setInterval(() => { if (atEnd()) { stopAuto(); renderPosition(); return; } step(1); }, 900);
  renderPosition();
}

// ---------- итоги разбора ----------
function renderInsights() {
  const box = $('summaryBox');
  box.textContent = '';
  const a = currentAnalysis();
  if (!a) { box.append(el('div', { class: 'muted', text: t('rpNoStructured') })); $('analysisTools').open = true; return; }
  if (!N.isStructured(a)) {
    box.append(el('div', { class: 'muted', text: t('rpFreeTextNote') }), md(el('div'), a.text || ''));
    return;
  }
  const d = a.data;
  box.append(md(el('div'), d.summary));
  if (d.opening) {
    const o = d.opening;
    const line = el('div', { class: 'opening-line' }, el('b', { text: o.name + (o.eco ? ` (${o.eco})` : '') }), ' — ', rich(o.comment), ' ');
    if (o.deviation_ply != null) {
      const b = el('button', { class: 'link', text: t('rpDeviation', N.plyLabel(o.deviation_ply, S.sans[o.deviation_ply - 1])) });
      b.addEventListener('click', () => goto(o.deviation_ply));
      line.append(b);
    }
    box.append(el('h4', { text: t('rpOpening') }), line);
  }
  const jumpList = (title, items, textOf) => {
    if (!items || !items.length) return;
    const ul = el('ul');
    for (const it of items) {
      const b = el('button', { class: 'link', text: N.plyLabel(it.ply, S.sans[it.ply - 1]) });
      b.addEventListener('click', () => goto(it.ply));
      ul.append(el('li', null, b, ' — ', rich(textOf(it))));
    }
    box.append(el('h4', { text: title }), ul);
  };
  if (d.phases && d.phases.length) {
    const ul = el('ul');
    for (const p of d.phases) {
      const b = el('button', { class: 'link', text: `${t(PHASE_KEY[p.phase])} (${p.from_ply}–${p.to_ply})` });
      b.addEventListener('click', () => goto(p.from_ply));
      ul.append(el('li', null, b, ' — ', rich(p.comment)));
    }
    box.append(el('h4', { text: t('rpPhases') }), ul);
  }
  jumpList(t('rpKeyMistakes'), d.key_mistakes, (x) => x.explanation);
  jumpList(t('rpGoodMoves'), d.good_moves, (x) => x.explanation);
  if (d.recommendations && d.recommendations.length) {
    const ul = el('ul');
    for (const r of d.recommendations) {
      const li = el('li', null, rich(r));
      const links = TH.detectThemes(r).map(themeLink).filter(Boolean);
      if (links.length) li.append(el('span', { class: 'rec-links' }, ...links));
      ul.append(li);
    }
    box.append(el('h4', { text: t('rpRecommendations') }), ul);
  }
  const ms = d.moves || [];
  const fixed = ms.filter((m) => m.fixed_ply != null).length, bad = ms.filter((m) => m.invalid).length;
  const cut = ms.filter((m) => m.line_truncated || m.best_move_invalid).length;
  if (fixed || bad || cut) box.append(el('div', { class: 'warn', text: t('rpValidationNote', fixed, bad, cut) }));
}

// ---------- инструменты разбора ----------
function renderTools() {
  const list = S.game.analyses || [];
  const sel = $('anSel');
  sel.textContent = '';
  list.forEach((a, i) => sel.append(el('option', { value: String(i), text: `${fmtDate(a.createdAt)} · ${providerName(a.provider)} · ${a.model}${N.isStructured(a) ? '' : ' · ' + t('rpFreeText')}` })));
  sel.hidden = !list.length;
  $('anDelete').hidden = !list.length;
  if (S.anIdx >= 0) sel.value = String(S.anIdx);
  const running = !!S.anCtl;
  const keyOk = !!aiKey(S.anProv).trim();
  $('anProvider').value = S.anProv;
  $('anProvider').disabled = running;
  $('btnAnalyze').textContent = t('rpAnalyzeStructured', providerName(S.anProv));
  $('btnAnalyze').disabled = !keyOk || running;
  $('btnAnStop').hidden = !running;
  $('anNeedKey').textContent = keyOk ? '' : t('aiNeedKey', providerName(S.anProv));
}

function pickDefaultAnalysis() {
  const list = S.game.analyses || [];
  let idx = -1;
  list.forEach((a, i) => { if (N.isStructured(a)) idx = i; });
  S.anIdx = idx >= 0 ? idx : list.length - 1;
}

function afterAnalysisChange(selectLast) {
  const list = S.game.analyses || [];
  if (selectLast) S.anIdx = list.length - 1; else if (S.anIdx >= list.length) S.anIdx = list.length - 1;
  rebuildByPly();
  renderTools();
  renderInsights();
  renderPosition();
  renderEngCard();
}

async function saveAnalysis(rec) {
  await mutateGame((g) => { g.analyses = (g.analyses || []).concat([rec]); });
  afterAnalysisChange(true);
}

async function runAnalysis() {
  if (S.anCtl) return;
  const ctl = S.anCtl = new AbortController();
  const status = $('anStatus');
  status.className = 'muted status';
  status.textContent = t('aiThinking');
  renderTools();
  try {
    const res = await C.runStructuredAnalysis({
      game: S.game, startFen: S.rp.fens[0], username: S.username, settings: S.ai, provider: S.anProv, lang: lang(), Chess, signal: ctl.signal,
      onText: (_, all) => { status.textContent = t('rpReceivedChars', all.length); },
      onThinking: () => { status.textContent = t('aiThinking'); },
    });
    await saveAnalysis(res.record);
    status.textContent = res.truncated ? t('aiTruncated') : t('rpAnalysisSaved');
  } catch (e) {
    status.className = 'muted status err';
    if (e && e.name === 'AbortError') { status.className = 'muted status'; status.textContent = t('aiStopped'); }
    else if (e && e.code === 'refused') status.textContent = refusalText(e);
    else if (e && e.code === 'truncated') status.textContent = t('aiTruncated') + ' ' + e.message;
    else if (e && e.code === 'invalid') status.textContent = t('rpInvalidAnswer', e.message);
    else status.textContent = (e && e.message) || String(e);
  }
  S.anCtl = null;
  renderTools();
}

const WEB_CHAT = { anthropic: 'https://claude.ai/new', openai: 'https://chatgpt.com/' };

/** Copies `text` and opens the web chat (with ?q= when short enough). Returns true if the clipboard write worked. */
async function openWebChatWith(base, text, okMsg) {
  const ok = await copyText(text);
  const url = base + '?q=' + encodeURIComponent(text);
  if (url.length > 8000) { window.open(base, '_blank', 'noopener'); toast(ok ? t('toastPromptCopiedPaste') : t('toastCopyFailed')); }
  else { window.open(url, '_blank', 'noopener'); toast(ok ? okMsg : t('toastCopyFailed')); }
  return ok;
}
const openWebChat = (base) => openWebChatWith(base, A.buildJsonCopyPrompt(S.ai, S.game, S.username, lang()), t('toastPromptCopied'));

async function applyPastedJson() {
  const st = $('pasteStatus');
  const text = $('pasteJson').value;
  if (!text.trim()) { st.className = 'muted status err'; st.textContent = t('rpPasteEmpty'); return; }
  const r = N.processAnalysisAnswer(text, { moves: S.game.moves || [], startFen: S.rp.fens[0] }, Chess);
  if (!r.ok) { st.className = 'muted status err'; st.textContent = t('rpInvalidAnswer', r.errors.slice(0, 4).join('; ')); return; }
  await saveAnalysis({ provider: 'manual', model: 'pasted', createdAt: Date.now(), format: 'structured', data: r.data });
  $('pasteJson').value = '';
  st.className = 'muted status';
  st.textContent = t('rpAnalysisSaved');
}

// ---------- чат ----------
const chatLocked = () => S.chat.messages.length > 0;
const chatProv = () => normProv(C.baseProvider(S.chat.provider));
const chatIsManual = () => C.isManualProvider(S.chat.provider);

function newChat() {
  return { id: 'c' + Date.now().toString(36) + Math.random().toString(36).slice(2, 6), createdAt: Date.now(), provider: S.chatPref, model: modelOf(S.chatPref), messages: [] };
}

const chatKeyOk = () => !!aiKey(chatProv()).trim();

function renderChatSel() {
  const sel = $('chatSel');
  sel.textContent = '';
  const all = S.chats.some((c) => c.id === S.chat.id) ? S.chats : S.chats.concat([S.chat]);
  for (const c of all) {
    const first = c.messages[0] ? c.messages[0].displayText.replace(/\s+/g, ' ').slice(0, 26) : t('rpNewChatEmpty');
    sel.append(el('option', { value: c.id, text: `${fmtDate(c.createdAt)} · ${providerName(c.provider)} · ${first}` }));
  }
  sel.value = S.chat.id;
}

function renderChat() {
  renderChatSel();
  const log = $('chatLog');
  log.textContent = '';
  const add = (m, i) => {
    if (m.role === 'user') { const u = el('div', { class: 'msg user', text: m.displayText }); u.dataset.msg = String(i); log.append(u); return; }
    const p = m.parsed;
    const box = el('div', { class: 'msg assistant' });
    box.dataset.msg = String(i);
    md(box, p ? p.message : m.displayText);
    if (p && p.variations && p.variations.length) {
      const chips = el('div', { class: 'chips' });
      for (const v of p.variations) {
        const c = el('button', { class: 'chip var', text: '▶ ' + v.title + (v.truncated ? ' ⚠' : ''), disabled: !v.moves.length });
        if (v.truncated) c.title = t('rpVarTruncated', v.illegal || '?');
        if (v.invalid) c.title = t('rpBadFen');
        c.addEventListener('click', () => enterVariation({ title: v.title, startFen: v.start_fen, sans: v.moves, kind: 'chat' }));
        chips.append(c);
      }
      box.append(chips);
    }
    log.append(box);
  };
  S.chat.messages.forEach((m, i) => add(m, i));
  if (S.chatPending) {
    log.append(el('div', { class: 'msg user', text: S.chatPending.displayText }));
    log.append(el('div', { class: 'msg assistant muted', text: t('rpTyping', S.chatChars) }));
  }
  log.scrollTop = log.scrollHeight;
  const busy = !!S.chatCtl, locked = chatLocked(), manualChat = chatIsManual(), keyOk = chatKeyOk();
  const pname = providerName(chatProv());
  $('chatHeading').textContent = t('rpChatHeading', pname);
  const sp = $('chatProvider');
  sp.value = chatProv();
  sp.disabled = busy || locked;
  sp.title = locked ? t('rpProviderLocked') : t('rpProvider');
  $('chatSend').disabled = busy || !keyOk || manualChat;
  $('chatStop').hidden = !busy;
  $('chatNew').disabled = busy;
  $('chatSel').disabled = busy;
  const hint = $('chatNoKey');
  const msg = manualChat ? t('rpManualChatHint') : keyOk ? '' : t('rpChatNeedKey', pname);
  hint.hidden = !msg;
  hint.textContent = msg;
  const apiChat = locked && !manualChat;
  $('manualCopy').textContent = t('rpManualCopy', pname);
  $('manualLabel').textContent = t('rpManualReplyLabel', pname);
  $('manualCopy').disabled = $('manualApply').disabled = apiChat || busy;
  $('manualHint').textContent = apiChat ? t('rpManualApiChatHint') : '';
}

/** Open the no-key section by default when it is the only way to chat with the current provider. */
function autoOpenManual() { $('manualBox').open = chatIsManual() || (!chatLocked() && !chatKeyOk()); }

function ctxState() {
  const { fen } = shown();
  const v = S.variation;
  let over = false;
  try { over = new Chess(fen).isGameOver(); } catch (_) { /* ignore */ }
  const cur = currentEval();
  const sp = !v && S.cursor > 0 ? spentAt(S.cursor) : null;
  return {
    ply: S.cursor, total: S.sans.length, fen, gameOver: over,
    label: S.cursor > 0 ? N.plyLabel(S.cursor, S.rp.moves[S.cursor - 1].san) : '',
    line: v ? { startFen: v.startFen, sans: v.sans, idx: v.idx } : null,
    // оценка движка позиции на доске (сохранённая или живая) и время последнего хода — если известны
    engine: cur ? { depth: cur.depth, score: EV.fmtScorePlain(cur), bestSan: cur.best_san || '', pvSan: cur.pv_san || [] } : null,
    time: sp != null ? { spent: CK.formatSpent(sp) + (lang() === 'ru' ? 'с' : 's'), clock: CK.formatClock(S.time.clocks[S.cursor - 1]) } : null,
  };
}

async function saveChat(chat) {
  const copy = JSON.parse(JSON.stringify(chat));
  const rec = await mutateGame((g) => { g.chats = (g.chats || []).filter((c) => c.id !== copy.id).concat([copy]); });
  S.chats = rec.chats;
}

/** Chat content changed: refresh what the move list / explanation panel know about mentions. */
function chatsChanged() { rebuildExplain(); renderMoves(); renderAnnot(); }

function flash(node) {
  if (!node) return;
  node.classList.remove('flash'); void node.offsetWidth; node.classList.add('flash');
  setTimeout(() => node.classList.remove('flash'), 1400);
}

/** Show a chat message from the explanation panel: switch tab / chat, scroll to it. */
function openChatMessage(chatId, idx) {
  const c = S.chats.find((x) => x.id === chatId);
  if (!c) return;
  S.chat = c; S.manualPending = null; S.tab = 'chat'; applyTab();
  renderChat(); autoOpenManual();
  const node = $('chatLog').querySelector(`[data-msg="${idx}"]`);
  if (node) { node.scrollIntoView({ block: 'center' }); flash(node); }
}

/** "Ask AI about this move": jump to the chat with a prefilled question; send it when an API key is available. */
function askAboutPly(ply) {
  exitVariation(false);
  S.cursor = ply;
  const q = t('rpAskMoveQuestion', N.plyLabel(ply, S.rp.moves[ply - 1].san));
  S.tab = 'chat'; applyTab();
  renderPosition();
  $('chatInput').value = q;
  if (chatKeyOk() && !chatIsManual() && !S.chatCtl) { sendChat(); return; }
  $('manualBox').open = true;
  toast(t('rpAskPrefilled'));
  $('chatInput').focus();
}

// ---------- клики по ссылкам на ходы ----------
function onMoveRef(btn) {
  if (btn.dataset.kind === 'game') {
    const ply = parseInt(btn.dataset.ply, 10);
    if (!(ply >= 1 && ply <= total())) return;
    goto(ply);
    flash(document.querySelector(`#moves .mv[data-ply="${ply}"]`));
    return;
  }
  const v = M.parseVarId(btn.dataset.varId);
  if (!v || !S.rp.fens[v.startPly]) return;
  const step = Math.max(1, Math.min(v.sans.length, parseInt(btn.dataset.step, 10) || 1));
  S.cursor = Math.min(v.startPly, total());
  enterVariation({ startFen: S.rp.fens[v.startPly], sans: v.sans, idx: step, kind: 'ref', basePly: v.startPly,
    title: t('rpVarFromRef', N.lineLabels(S.rp.fens[v.startPly], v.sans).join(' ')) });
}
const refTarget = (e) => (e.target && e.target.closest ? e.target.closest('.mvref[data-kind]') : null);
document.addEventListener('click', (e) => { const b = refTarget(e); if (b) { e.preventDefault(); onMoveRef(b); } });
function hoverRef(e, on) {
  const b = refTarget(e);
  if (!b || b.dataset.kind !== 'game') return;
  const mv = document.querySelector(`#moves .mv[data-ply="${b.dataset.ply}"]`);
  if (mv) mv.classList.toggle('hl', on);
}
document.addEventListener('mouseover', (e) => hoverRef(e, true));
document.addEventListener('mouseout', (e) => hoverRef(e, false));
document.addEventListener('focusin', (e) => hoverRef(e, true));
document.addEventListener('focusout', (e) => hoverRef(e, false));

async function manualCopy() {
  const st = $('manualStatus');
  const q = $('chatInput').value.trim();
  if (!q) { st.className = 'muted status err'; st.textContent = t('rpManualNoQuestion'); return; }
  st.className = 'muted status'; st.textContent = '';
  S.manualPending = { question: q };
  await openWebChatWith(WEB_CHAT[chatProv()], C.buildManualQuestion(S.game, lang(), ctxState(), q), t('rpManualCopied'));
}

async function manualApply() {
  const st = $('manualStatus');
  const raw = $('manualReply').value;
  const r = C.parseManualReply(raw, Chess);
  if (r.empty) { st.className = 'muted status err'; st.textContent = t('rpManualNoReply'); return; }
  const chat = S.chat;
  if (chatLocked() && !chatIsManual()) return;
  const question = (S.manualPending && S.manualPending.question) || $('chatInput').value.trim() || '…';
  if (!chat.messages.length) { chat.provider = chatProv() === 'openai' ? 'manual-chatgpt' : 'manual-claude'; chat.model = 'web'; chat.createdAt = Date.now(); }
  const [um, am] = C.makeManualMessages(question, raw.trim(), r.parsed);
  chat.messages.push(um, am);
  await saveChat(chat);
  chatsChanged();
  S.chatArrows = r.parsed.arrows;
  S.manualPending = null;
  $('manualReply').value = ''; $('chatInput').value = '';
  st.className = 'muted status';
  st.textContent = r.ok ? '' : t('rpManualPlain');
  renderChat();
  drawArrows();
}

async function sendChat() {
  if (S.chatCtl) return;
  const text = $('chatInput').value.trim();
  if (!text || !chatKeyOk() || chatIsManual()) return;
  const chat = S.chat;
  const first = chat.messages.length === 0;
  if (first) { chat.model = modelOf(chat.provider); chat.createdAt = Date.now(); }
  const um = C.makeUserMessage({
    first, game: S.game, username: S.username, lang: lang(), analysisData: currentStructured(),
    contextBlock: C.buildContextBlock(ctxState(), lang()), text,
  });
  const apiMsgs = C.messagesForApi(chat.messages).concat([{ role: 'user', content: um.content }]);
  const ctl = S.chatCtl = new AbortController();
  S.chatPending = um; S.chatChars = 0;
  const status = $('chatStatus');
  status.className = 'muted status';
  status.textContent = t('aiThinking');
  renderChat();
  try {
    const settings = Object.assign({}, S.ai, chat.provider === 'openai' ? { openaiModel: chat.model } : { anthropicModel: chat.model });
    const res = await C.streamChat({
      settings, provider: chat.provider, lang: lang(), messages: apiMsgs, signal: ctl.signal,
      onText: (_, all) => { S.chatChars = all.length; status.textContent = t('rpTyping', all.length); const b = $('chatLog').lastElementChild; if (b && b.classList.contains('muted')) b.textContent = t('rpTyping', all.length); },
      onThinking: () => { status.textContent = t('aiThinking'); },
    });
    if (!res.text.trim()) throw new Error(res.refused ? refusalText(res) : t('rpEmptyReply'));
    const r = C.parseChatText(res.text, Chess);
    const am = { role: 'assistant', content: res.text, displayText: r.parsed.message, parsed: r.parsed };
    if (res.truncated) am.displayText += '\n\n' + t('aiTruncatedNote');
    chat.messages.push(um, am);
    S.chatPending = null;
    await saveChat(chat);
    chatsChanged();
    S.chatArrows = r.parsed.arrows;
    $('chatInput').value = '';
    status.textContent = res.truncated ? t('aiTruncated') : '';
  } catch (e) {
    if (e && e.name === 'AbortError') status.textContent = t('aiStopped');
    else { status.className = 'muted status err'; status.textContent = (e && e.message) || String(e); }
  }
  S.chatCtl = null; S.chatPending = null;
  renderChat();
  drawArrows();
}

// ---------- движок ----------
const SVG_NS = 'http://www.w3.org/2000/svg';
function svgEl(tag, attrs) {
  const n = document.createElementNS(SVG_NS, tag);
  for (const [k, v] of Object.entries(attrs || {})) n.setAttribute(k, v);
  return n;
}
const hasEngineData = () => !!S.engCls;

function getEngine() {
  if (!S.engine || S.engine.isDead()) S.engine = EN.createEngine({ createWorker: () => new Worker(chrome.runtime.getURL(EN.WORKER_PATH)) });
  return S.engine;
}

function rebuildEngine() {
  const g = S.game;
  S.engCls = EV.hasEngine(g) ? EV.classifyGame(g.engine.evals, S.sans, S.first) : null;
  S.evalBy = new Map();
  if (S.engCls) for (const e of g.engine.evals) S.evalBy.set(e.ply, e);
}
function rebuildTime() {
  S.time = CK.timeInfo(S.game);
  S.tcap = CK.barCap(S.time.spent);
}

/** Оценка показанной позиции: сохранённая (основная линия) или живая. -> {cp, mate, won?, best_uci, best_san, pv_san, depth, source, fen} | null */
function currentEval() {
  const { fen } = shown();
  if (!S.variation) {
    const e = S.evalBy.get(S.cursor);
    if (e) return Object.assign({ source: 'stored', depth: S.game.engine.depth, fen }, e);
  }
  return S.live && S.live.fen === fen ? S.live : null;
}

function renderEvalBar() {
  const bar = $('evalBar');
  const show = hasEngineData() || S.hint;
  bar.hidden = !show;
  if (!show) return;
  const cur = currentEval();
  const w = cur ? EV.whiteWin(cur) : 50;
  bar.classList.toggle('flip', S.orient === 'black');
  bar.classList.toggle('empty', !cur);
  $('evFill').style.height = w + '%';
  const lbl = $('evLbl');
  lbl.textContent = cur ? EV.fmtScore(cur) : '–';
  bar.classList.toggle('lead-w', w >= 50);
  bar.classList.toggle('lead-b', w < 50);
  bar.title = cur ? t('engBarTip', EV.fmtScore(cur), Math.round(w)) : t('engBarNone');
}

function renderEvalGraph() {
  const svg = $('evalGraph');
  const ev = S.game.engine && S.game.engine.evals;
  if (!S.engCls || !ev || ev.length < 2) { svg.toggleAttribute('hidden', true); return; } // SVGElement has no .hidden property
  svg.toggleAttribute('hidden', false);
  svg.textContent = '';
  const W = 600, H = 110, n = ev.length - 1;
  const X = (i) => (i / n) * W, Y = (w) => H - (w / 100) * H;
  svg.append(svgEl('rect', { x: 0, y: 0, width: W, height: H, class: 'g-bg' }));
  let d = `M0,${H}`;
  ev.forEach((e) => { d += ` L${X(e.ply).toFixed(1)},${Y(EV.whiteWin(e)).toFixed(1)}`; });
  d += ` L${W},${H} Z`;
  svg.append(svgEl('path', { d, class: 'g-area' }));
  svg.append(svgEl('line', { x1: 0, y1: H / 2, x2: W, y2: H / 2, class: 'g-mid' }));
  for (let ply = 1; ply <= n; ply++) {
    const c = S.engCls[ply];
    if (!c || !['mistake', 'blunder', 'missed_win'].includes(c.cls)) continue;
    const dot = svgEl('circle', { cx: X(ply).toFixed(1), cy: Y(EV.whiteWin(c.after)).toFixed(1), r: c.cls === 'blunder' || c.cls === 'missed_win' ? 4.5 : 3.5, class: 'g-dot k-' + c.cls });
    if (isMine(ply)) dot.classList.add('mine');
    svg.append(dot);
  }
  svg.append(svgEl('line', { x1: 0, y1: 0, x2: 0, y2: H, class: 'g-cur', id: 'evCur' }));
  moveGraphMarker();
}
function moveGraphMarker() {
  const n = S.rp.moves.length || 1;
  for (const [id, h] of [['evCur', 110], ['tmCur', 54]]) {
    const m = document.getElementById(id);
    if (!m) continue;
    const x = (Math.min(S.cursor, n) / n * 600).toFixed(1);
    m.setAttribute('x1', x); m.setAttribute('x2', x); m.setAttribute('y2', h);
  }
}

function renderTimeGraph() {
  const svg = $('timeGraph');
  if (!S.time.has) { svg.toggleAttribute('hidden', true); return; }
  svg.toggleAttribute('hidden', false);
  svg.textContent = '';
  const W = 600, H = 54, n = S.time.spent.length || 1, bw = W / n;
  svg.append(svgEl('rect', { x: 0, y: 0, width: W, height: H, class: 'g-bg t' }));
  S.time.spent.forEach((sp, i) => {
    if (sp == null) return;
    const ply = i + 1, h = Math.max(1.5, Math.min(1, sp / S.tcap) * (H - 4));
    const cls = 'tb' + (isMine(ply) ? ' mine' : '') + (rushedAt(ply) ? ' rushed' : '');
    svg.append(svgEl('rect', { x: (i * bw + 0.5).toFixed(1), y: (H - h).toFixed(1), width: Math.max(1, bw - 1).toFixed(1), height: h.toFixed(1), class: cls }));
  });
  svg.append(svgEl('line', { x1: 0, y1: 0, x2: 0, y2: H, class: 'g-cur', id: 'tmCur' }));
  moveGraphMarker();
}
function graphClick(e, n) {
  const r = e.currentTarget.getBoundingClientRect();
  goto(Math.round(((e.clientX - r.left) / r.width) * n));
}

function renderLiveInfo() {
  const box = $('liveInfo');
  box.textContent = '';
  if (!S.hint) { box.hidden = true; return; }
  const cur = currentEval();
  box.hidden = false;
  if (!cur) { box.append(el('span', { class: 'muted', text: S.liveBusy ? t('engThinking') : '–' })); return; }
  const { fen } = shown();
  box.append(el('b', { text: t('engLiveLabel', cur.depth || '') + ' ' }), `${EV.fmtScore(cur)}`);
  if (cur.best_san) {
    box.append(' · ' + t('engBest') + ' ', el('b', { text: cur.best_san }));
    if (cur.pv_san && cur.pv_san.length > 1) box.append(chipLine(fen, cur.pv_san, { title: t('engVarTitle', ''), kind: 'engine', basePly: S.cursor }));
  }
}

function renderEvalUi() {
  renderEvalBar();
  renderLiveInfo();
  moveGraphMarker();
}

function renderEngCard() {
  const sel = $('engDepth');
  if (!sel.options.length) for (const d of EN.DEPTHS) sel.append(el('option', { value: String(d), text: String(d) }));
  sel.value = String(S.depth);
  const running = !!S.engCtl;
  sel.disabled = running;
  const ex = S.game.engine;
  $('engRun').textContent = ex && ex.depth === S.depth ? t('engRerun') : t('engRun');
  $('engRun').hidden = running;
  $('engStop').hidden = !running;
  $('engVerify').disabled = running || !hasEngineData() || !currentStructured();
  $('engVerify').title = !hasEngineData() || !currentStructured() ? t('engVerifyNeed') : '';
  if (!running && !S.engStatusKeep) {
    const st = $('engStatus');
    st.className = 'muted status';
    st.textContent = ex ? t('engDoneInfo', ex.version || 'Stockfish', ex.depth, fmtDate(ex.createdAt)) : t('engNone');
  }
  const vf = (currentAnalysis() || {}).verify;
  if (vf && !running && !S.engStatusKeep) {
    const v = Object.values(vf.items || {});
    $('engStatus').textContent += ' · ' + t('engVerifyDone', v.filter((x) => x.status === 'agree').length, v.filter((x) => x.status !== 'agree').length);
  }
  renderEvalGraph();
  renderTimeGraph();
}

function engStatus(text, err) {
  const st = $('engStatus');
  S.engStatusKeep = true;
  st.className = 'muted status' + (err ? ' err' : '');
  st.textContent = text;
}

const engErrText = (e) => (e && e.name === 'AbortError' ? t('engStopped') : t('engFailed', (e && e.message) || String(e)));

async function runEngine() {
  if (S.engCtl) return;
  const depth = S.depth;
  const ex = S.game.engine;
  if (ex && ex.depth === depth && !confirm(t('engRerunConfirm', depth))) return;
  stopLive();
  const ctl = S.engCtl = new AbortController();
  const prog = $('engProg');
  prog.hidden = false; prog.value = 0; prog.max = S.rp.fens.length;
  engStatus(t('engLoading'));
  renderEngCard();
  try {
    const eng = getEngine();
    await eng.init();
    const evals = await EN.analyzeGame({
      engine: eng, fens: S.rp.fens, Chess, depth, signal: ctl.signal,
      onProgress: (done, n) => { prog.value = done; engStatus(t('engRunning', done, n)); },
    });
    await mutateGame((g) => { g.engine = { depth, version: eng.version(), createdAt: Date.now(), evals }; });
    S.engStatusKeep = false;
    rebuildEngine();
    renderEngCard(); renderMoves(); renderAnnot(); renderEvalUi();
    toast(t('engDone', depth, evals.length));
  } catch (e) {
    engStatus(engErrText(e), !(e && e.name === 'AbortError'));
  }
  prog.hidden = true;
  S.engCtl = null;
  renderEngCard();
  requestLive();
}

async function runVerify() {
  if (S.engCtl) return;
  const a = currentAnalysis();
  if (!hasEngineData() || !N.isStructured(a)) return;
  stopLive();
  const ctl = S.engCtl = new AbortController();
  const prog = $('engProg');
  prog.hidden = false; prog.value = 0;
  engStatus(t('engLoading'));
  renderEngCard();
  try {
    const eng = getEngine();
    await eng.init();
    const res = await EV.verifyAnnotations({
      engine: eng, evals: S.game.engine.evals, annotations: a.data.moves, fens: S.rp.fens, Chess, depth: S.game.engine.depth, first: S.first, signal: ctl.signal,
      onProgress: (done, n) => { prog.max = n; prog.value = done; engStatus(t('engVerifyRunning', done, n)); },
    });
    await mutateGame((g) => { const x = (g.analyses || []).find((y) => y.createdAt === a.createdAt && y.provider === a.provider && y.model === a.model); if (x) x.verify = res; });
    S.engStatusKeep = false;
    renderEngCard(); renderMoves(); renderAnnot();
    const v = Object.values(res.items);
    toast(t('engVerifyDone', v.filter((x) => x.status === 'agree').length, v.filter((x) => x.status !== 'agree').length));
  } catch (e) {
    engStatus(engErrText(e), !(e && e.name === 'AbortError'));
  }
  prog.hidden = true;
  S.engCtl = null;
  renderEngCard();
  requestLive();
}

// ---------- живая оценка (подсказка движка) ----------
function stopLive() {
  clearTimeout(S.liveTimer);
  if (S.liveCtl) S.liveCtl.abort();
  S.liveCtl = null; S.liveBusy = false;
}

/** Быстрая оценка (≈0.8 с) показанной позиции, если включена подсказка и сохранённой оценки нет. */
function requestLive() {
  stopLive();
  S.live = null;
  const { fen } = shown();
  const stored = !S.variation && S.evalBy.has(S.cursor);
  if (!S.hint || stored || S.engCtl) { renderEvalUi(); drawArrows(); return; }
  let g = null;
  try { g = new Chess(fen); } catch (_) { /* ignore */ }
  if (g && (g.isCheckmate() || g.isDraw())) {
    S.live = g.isCheckmate() ? { fen, cp: null, mate: 0, won: g.turn() === 'w' ? 'black' : 'white', pv_san: [] } : { fen, cp: 0, mate: null, pv_san: [] };
    renderEvalUi(); drawArrows(); return;
  }
  S.liveBusy = true;
  renderEvalUi();
  S.liveTimer = setTimeout(async () => {
    const ctl = S.liveCtl = new AbortController();
    try {
      const eng = getEngine();
      const r = await eng.analyze(fen, { movetime: 800, signal: ctl.signal });
      const pvSan = EN.uciToSan(Chess, fen, r.pv.slice(0, EN.PV_KEEP || 8));
      if (fen !== shown().fen) return;
      S.live = { fen, cp: r.score.mate != null ? null : r.score.cp, mate: r.score.mate != null ? r.score.mate : null, best_uci: r.bestUci, best_san: pvSan[0] || null, pv_san: pvSan, depth: r.depth, source: 'live' };
    } catch (e) {
      if (!(e && e.name === 'AbortError')) { S.liveBusy = false; S.hint = false; $('engHint').checked = false; engStatus(engErrText(e), true); renderEvalUi(); drawArrows(); }
      return;
    }
    S.liveBusy = false;
    renderEvalUi(); drawArrows();
  }, 150);
}

// ---------- события ----------
$('btnFirst').addEventListener('click', () => { if (S.variation) exitVariation(false); goto(0); });
$('btnPrev').addEventListener('click', () => { if (S.variation) exitVariation(false); goto(S.cursor - 1); });
$('btnNext').addEventListener('click', () => { if (S.variation) exitVariation(false); goto(S.cursor + 1); });
$('btnLast').addEventListener('click', () => { if (S.variation) exitVariation(false); goto(total()); });
$('btnAuto').addEventListener('click', toggleAuto);
$('btnFlip').addEventListener('click', () => { S.orient = S.orient === 'white' ? 'black' : 'white'; renderBoard(); });
$('varPrev').addEventListener('click', () => varStep(-1));
$('varNext').addEventListener('click', () => varStep(1));
$('varExit').addEventListener('click', () => exitVariation());
$('filterErrors').addEventListener('change', renderMoves);
$('engRun').addEventListener('click', runEngine);
$('engStop').addEventListener('click', () => S.engCtl && S.engCtl.abort());
$('engVerify').addEventListener('click', runVerify);
$('engDepth').addEventListener('change', () => {
  S.depth = +$('engDepth').value;
  S.engStatusKeep = false;
  chrome.storage.local.set({ engineSettings: { depth: S.depth } });
  renderEngCard();
});
$('engHint').addEventListener('change', () => { S.hint = $('engHint').checked; S.liveKey = null; renderPosition(); });
$('evalGraph').addEventListener('click', (e) => graphClick(e, S.rp.moves.length));
$('timeGraph').addEventListener('click', (e) => graphClick(e, S.rp.moves.length));
document.addEventListener('keydown', (e) => {
  if (e.altKey || e.ctrlKey || e.metaKey) return;
  const tag = (e.target && e.target.tagName) || '';
  if (/^(TEXTAREA|INPUT|SELECT)$/.test(tag)) return;
  const v = S.variation;
  if (e.key === 'ArrowLeft') step(-1);
  else if (e.key === 'ArrowRight') step(1);
  else if (e.key === 'Home') { if (v) varStep(0, 0); else goto(0); }
  else if (e.key === 'End') { if (v) varStep(0, v.sans.length); else goto(total()); }
  else if (e.key === 'Escape') { if (v) exitVariation(); else if (S.selected) { S.selected = null; renderBoard(); } return; }
  else return;
  e.preventDefault();
});

$('anSel').addEventListener('change', () => { S.anIdx = +$('anSel').value; rebuildByPly(); renderInsights(); renderPosition(); renderEngCard(); });
$('anDelete').addEventListener('click', async () => {
  const a = currentAnalysis();
  if (!a || !confirm(t('confirmDeleteAnalysis'))) return;
  await mutateGame((g) => { g.analyses = (g.analyses || []).filter((x) => !(x.createdAt === a.createdAt && x.provider === a.provider && x.model === a.model)); if (!g.analyses.length) delete g.analyses; });
  pickDefaultAnalysis();
  afterAnalysisChange(false);
});
$('btnAnalyze').addEventListener('click', runAnalysis);
$('btnAnStop').addEventListener('click', () => S.anCtl && S.anCtl.abort());
$('btnCopyJson').addEventListener('click', async () => {
  const ok = await copyText(A.buildJsonCopyPrompt(S.ai, S.game, S.username, lang()));
  toast(ok ? t('toastPromptCopied') : t('toastCopyFailed'));
});
$('btnOpenClaude').addEventListener('click', () => openWebChat('https://claude.ai/new'));
$('btnOpenChatgpt').addEventListener('click', () => openWebChat('https://chatgpt.com/'));
$('btnPaste').addEventListener('click', applyPastedJson);

$('chatSend').addEventListener('click', sendChat);
$('chatStop').addEventListener('click', () => S.chatCtl && S.chatCtl.abort());
$('chatInput').addEventListener('keydown', (e) => { if (e.key === 'Enter' && (e.ctrlKey || e.metaKey)) { e.preventDefault(); sendChat(); } });
$('chatNew').addEventListener('click', () => { S.chat = newChat(); S.chatArrows = []; S.manualPending = null; renderChat(); autoOpenManual(); drawArrows(); });
$('chatSel').addEventListener('change', () => {
  const c = S.chats.find((x) => x.id === $('chatSel').value);
  if (c) { S.chat = c; S.manualPending = null; renderChat(); autoOpenManual(); }
});
$('chatProvider').addEventListener('change', () => {
  if (chatLocked()) { renderChat(); return; }
  S.chat.provider = S.chatPref = normProv($('chatProvider').value);
  S.chat.model = modelOf(S.chat.provider);
  renderChat(); autoOpenManual();
});
$('anProvider').addEventListener('change', () => { S.anProv = normProv($('anProvider').value); renderTools(); });
$('manualCopy').addEventListener('click', manualCopy);
$('manualApply').addEventListener('click', manualApply);
const wideMq = window.matchMedia('(min-width: 1180px)');
function applyTab() {
  const tb = wideMq.matches && S.tab === 'moves' ? 'analysis' : S.tab;
  document.body.dataset.tab = tb;
  for (const b of $('tabs').children) { b.classList.toggle('on', b.dataset.tab === tb); b.setAttribute('aria-selected', String(b.dataset.tab === tb)); }
}
for (const b of $('tabs').children) b.addEventListener('click', () => { S.tab = b.dataset.tab; applyTab(); });
wideMq.addEventListener('change', applyTab);
$('chatCopyCtx').addEventListener('click', async () => {
  const ok = await copyText(C.buildCopyContext(S.game, S.username, lang(), currentStructured(), ctxState()));
  toast(ok ? t('rpContextCopied') : t('toastCopyFailed'));
});

// ---------- меню вида списка ходов ----------
{
  const btn = $('viewBtn'), menu = $('viewMenu');
  const sync = () => { for (const c of menu.querySelectorAll('input[data-view]')) c.checked = !!S.view[c.dataset.view]; };
  sync();
  const close = () => { menu.hidden = true; btn.setAttribute('aria-expanded', 'false'); };
  btn.addEventListener('click', (e) => { e.stopPropagation(); menu.hidden = !menu.hidden; btn.setAttribute('aria-expanded', String(!menu.hidden)); });
  document.addEventListener('click', (e) => { if (!menu.hidden && !menu.contains(e.target)) close(); });
  document.addEventListener('keydown', (e) => { if (e.key === 'Escape' && !menu.hidden) close(); });
  menu.addEventListener('change', (e) => { const k = e.target.dataset && e.target.dataset.view; if (!k) return; S.view[k] = e.target.checked; saveView(); renderMoves(); });
}

// ---------- экспорт PGN с разбором ----------
function annotatedPgn() { return PX.buildAnnotatedPgn(S.game, { lang: lang(), username: S.username, analysisIndex: S.anIdx >= 0 ? S.anIdx : undefined }); }
$('pgnDownload').addEventListener('click', () => {
  const blob = new Blob([annotatedPgn()], { type: 'application/x-chess-pgn' });
  const a = el('a', { href: URL.createObjectURL(blob), download: `chess-recorder-${S.game.id}.pgn` });
  document.body.append(a); a.click(); a.remove();
  setTimeout(() => URL.revokeObjectURL(a.href), 1000);
});
$('pgnCopy').addEventListener('click', async () => toast((await copyText(annotatedPgn())) ? t('pgnCopied') : t('toastCopyFailed')));

// ---------- запуск ----------
function renderStatic() {
  const g = S.game;
  $('title').textContent = `${g.white || '?'} — ${g.black || '?'}`;
  const r = (x) => (x != null && x !== '' ? ` (${x})` : '');
  $('players').textContent = `${t('colorWhite')}: ${g.white || '?'}${r(g.whiteRating)} · ${t('colorBlack')}: ${g.black || '?'}${r(g.blackRating)}${g.result ? ' · ' + g.result : ''}`;
}

function renderAll() {
  I18n.apply();
  renderStatic();
  renderTools();
  renderInsights();
  renderPosition();
  renderEngCard();
  renderChat();
}

(async () => {
  await I18n.init();
  I18n.apply();
  const id = new URLSearchParams(location.search).get('id');
  const all = await chrome.storage.local.get(null);
  const game = id ? all['g:' + id] : null;
  if (!game) { $('missing').hidden = false; $('main').hidden = true; return; }
  S.game = game;
  S.username = ((all.settings && all.settings.username) || '').trim();
  S.ai = A.withDefaults(all.aiSettings, lang());
  S.sans = game.moves || [];
  const hdr = L.parseHeaders(game.pgn || '');
  S.rp = N.replayGame(Chess, S.sans, hdr.FEN && hdr.SetUp === '1' ? hdr.FEN : undefined);
  if (S.rp.truncatedAt >= 0 || S.rp.error) toast(t('rpReplayTruncated', S.rp.moves.length, S.sans.length));
  S.sans = S.rp.moves.map((m) => m.san);
  const { color } = L.userPerspective(game, S.username);
  S.userColor = color === 'black' || color === 'white' ? color : null;
  S.finder = M.makeRefFinder(S.sans, Chess, { userColor: S.userColor, startFen: hdr.FEN && hdr.SetUp === '1' ? hdr.FEN : undefined });
  S.orient = color === 'black' ? 'black' : 'white';
  S.cursor = Math.max(0, Math.min(S.rp.moves.length, parseInt(new URLSearchParams(location.search).get('ply'), 10) || 0)); // ?ply=N открывает партию на N-м полуходе
  S.first = EV.firstColorOf(game);
  S.depth = Math.max(10, Math.min(20, +((all.engineSettings || {}).depth) || EN.DEFAULT_DEPTH));
  rebuildEngine();
  rebuildTime();
  S.anProv = S.chatPref = normProv(S.ai.provider);
  S.tab = wideMq.matches ? 'analysis' : 'moves';
  applyTab();
  S.chats = game.chats || [];
  S.chat = S.chats.length ? S.chats[S.chats.length - 1] : newChat();
  pickDefaultAnalysis();
  rebuildByPly();
  renderAll();
  autoOpenManual();
  I18n.onChange(() => { renderAll(); });
})();
