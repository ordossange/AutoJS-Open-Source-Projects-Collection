import { Chess } from '../../vendor/chess.js';
import { renderBoard, drawArrows } from '../shared/board.js';

const L = self.ChessLib, A = self.ChessAnalysis, EN = self.ChessEngine, EV = self.ChessEval, P = self.ChessPuzzles, TC = self.ChessTactics;
const $ = (id) => document.getElementById(id);
const t = (...a) => I18n.t(...a);

const CLS_KEY = { mistake: 'clsMistake', blunder: 'clsBlunder', missed_win: 'clsMissedWin' };
const PHASE_KEY = { opening: 'phaseOpening', middlegame: 'phaseMiddlegame', endgame: 'phaseEndgame' };
const SYM = { mistake: '?', blunder: '??', missed_win: '✗' };

const S = {
  games: [], username: '', puzzles: [], training: {}, queue: [], idx: 0, cur: null, g: null,
  selected: null, hintSq: null, last: null, locked: false, recorded: false, busy: false, anim: null,
  session: { attempted: 0, solved: 0, streak: 0 }, engine: null, engineBad: false, token: 0,
  outcome: null, revealed: false, lineIdx: -1, refineP: null, cache: {},
};
const PC = { p: 'trPcP', n: 'trPcN', b: 'trPcB', r: 'trPcR', q: 'trPcQ', k: 'trPcK' };
const REFINE_BELOW_DEPTH = 18, REFINE_MS = 1500;

function el(tag, props, ...children) {
  const e = document.createElement(tag);
  if (props) for (const [k, v] of Object.entries(props)) { if (k === 'class') e.className = v; else if (k === 'text') e.textContent = v; else e[k] = v; }
  for (const c of children) if (c != null) e.append(c);
  return e;
}
const fmtDate = (sec) => (sec ? new Date(sec * 1000).toLocaleDateString(I18n.locale(), { dateStyle: 'medium' }) : '—');
const replayUrl = (p) => '../replay/replay.html?id=' + encodeURIComponent(p.gameId) + '&ply=' + p.ply;

function getEngine() {
  if (!S.engine || S.engine.isDead()) S.engine = EN.createEngine({ createWorker: () => new Worker(chrome.runtime.getURL(EN.WORKER_PATH)) });
  return S.engine;
}

// ---------- фильтры ----------
function fillSelect(sel, opts, keep) {
  const prev = keep ? sel.value : '';
  sel.textContent = '';
  for (const [v, text] of opts) sel.append(el('option', { value: v, text }));
  if (keep && opts.some(([v]) => v === prev)) sel.value = prev;
}

function buildFilters() {
  const due = P.dueCount(S.puzzles, S.training, Date.now());
  fillSelect($('fMode'), [['all', t('trModeAll')], ['due', t('trModeDue', due)]], true);
  const byGame = new Map();
  for (const p of S.puzzles) { const e = byGame.get(p.gameId) || { p, n: 0 }; e.n++; byGame.set(p.gameId, e); }
  const games = [...byGame.values()].sort((a, b) => b.p.date - a.p.date);
  fillSelect($('fGame'), [['', t('trAllGames')]].concat(games.map(({ p, n }) => [p.gameId, `${fmtDate(p.date)} · ${p.opponent || '?'} (${n})`])), true);
  fillSelect($('fClass'), [['', t('trAllClasses')]].concat(Object.keys(CLS_KEY).map((k) => [k, t(CLS_KEY[k])])), true);
  fillSelect($('fPhase'), [['', t('trAllPhases')]].concat(Object.keys(PHASE_KEY).map((k) => [k, t(PHASE_KEY[k])])), true);
  fillSelect($('fOrder'), [['random', t('trOrderRandom')], ['newest', t('trOrderNewest')]], true);
}

function applyFilters() {
  S.queue = P.selectPuzzles(S.puzzles, S.training, {
    gameId: $('fGame').value, cls: $('fClass').value, phase: $('fPhase').value, order: $('fOrder').value, mode: $('fMode').value, now: Date.now(),
  });
  S.idx = 0; S.finished = false;
  $('count').textContent = t('trCount', S.queue.length);
  showPuzzle();
}

// ---------- задача ----------
function stopAnim() { if (S.anim) { clearInterval(S.anim); S.anim = null; } S.token++; }

function paint(arrows) {
  const p = S.cur;
  renderBoard($('board'), { Chess, fen: S.g.fen(), orient: p.side, last: S.last, selected: S.selected, hint: S.hintSq, onSquare });
  drawArrows($('arrows'), arrows || [], p.side);
}

function setFeedback(text, kind) {
  const f = $('feedback');
  f.textContent = text || '';
  f.className = 'tr-feedback ' + (kind || '');
}

function renderSession() {
  const s = S.session;
  $('session').textContent = t('trSession', s.solved, s.attempted, s.streak);
}

function showPuzzle() {
  stopAnim();
  const p = S.queue[S.idx] || null;
  S.cur = p;
  const none = !p;
  $('main').hidden = none;
  $('empty').hidden = !none;
  if (none) {
    $('emptyMain').textContent = !S.puzzles.length ? (S.username ? t('trNoPuzzles') : t('trNoUser')) : S.finished ? t('trDone') : t('trNoPuzzles');
    $('emptyHint').textContent = !S.puzzles.length ? t('trNoPuzzlesHint') : '';
    renderSession();
    return;
  }
  S.g = new Chess(p.fen);
  S.selected = null; S.hintSq = null; S.last = null; S.locked = false; S.outcome = null; S.revealed = false; S.lineIdx = -1; S.busy = false;
  $('prompt').textContent = t('trPrompt', p.side === 'white' ? t('trSideWhite') : t('trSideBlack'));
  $('meta').textContent = `${t('trGameInfo', p.opponent || '?', p.moveNo)} · ${t(PHASE_KEY[p.phase])} · ${fmtDate(p.date)}`;
  setFeedback('', '');
  $('detail').textContent = '';
  $('btnHint').disabled = false; $('btnSolution').disabled = false;
  $('btnNext').textContent = t('trNextBtn');
  const link = $('openGame');
  link.href = replayUrl(p);
  const st = S.training[p.id];
  $('stats').textContent = st ? t('trStats', st.attempts, st.solved) : '';
  $('source').textContent = p.source === 'engine' ? t('trSrcEngine') : t('trSrcAi');
  renderSession();
  paint();
  const rp = refine(p);
  S.refineP = rp;
  rp.then(() => { if (S.refineP === rp) S.refineP = null; });
}

function onSquare(sq) {
  if (S.locked || S.busy || !S.cur) return;
  const g = S.g;
  if (S.selected) {
    const cands = g.moves({ square: S.selected, verbose: true }).filter((m) => m.to === sq);
    if (cands.length) { attempt(cands.find((m) => m.promotion === 'q') || cands[0]); return; }
  }
  const pc = g.get(sq);
  S.selected = pc && pc.color === g.turn() && S.selected !== sq ? sq : null;
  S.hintSq = null;
  paint();
}

/** Фиксирует результат задачи (один раз за показ). Счётчики и подписи обновляются синхронно, запись в хранилище — после. */
function record(correct, outcome) {
  if (S.outcome || !S.cur) return Promise.resolve();
  S.outcome = outcome;
  S.training = Object.assign({}, S.training, { [S.cur.id]: P.nextState(S.training[S.cur.id], correct, Date.now()) });
  S.session.attempted++;
  if (correct) { S.session.solved++; S.session.streak++; } else S.session.streak = 0;
  const st = S.training[S.cur.id];
  $('stats').textContent = t('trStats', st.attempts, st.solved);
  renderSession();
  const saved = chrome.storage.local.set({ training: S.training });
  buildFilters(); // the "review today" counter changes with every answer
  return saved;
}

/** Оценка позиции после хода игрока (белых), чтобы принять равноценную альтернативу. null, если движок недоступен. */
async function evalAfter(fen, side, ms) {
  const g = new Chess(fen);
  if (g.isCheckmate()) return { cp: null, mate: 0, won: side };
  if (g.isDraw()) return { cp: 0, mate: null };
  try {
    const r = await getEngine().analyze(fen, { movetime: ms || 700 });
    return r.score;
  } catch (_) {
    if (!S.engineBad) { S.engineBad = true; setFeedback(t('trEngineOff'), 'info'); }
    return null;
  }
}

async function attempt(m) {
  const p = S.cur;
  const g = S.g;
  const mv = g.move({ from: m.from, to: m.to, promotion: m.promotion });
  const uci = mv.from + mv.to + (mv.promotion || '');
  const tok = ++S.token;
  S.selected = null; S.hintSq = null; S.last = { from: mv.from, to: mv.to };
  paint();
  if (S.refineP) { S.busy = true; setFeedback(t('trRefining'), 'info'); await S.refineP; S.busy = false; if (tok !== S.token || S.cur !== p) return; }
  let res = P.acceptMove(p, uci, null);
  if (!res.ok && p.source === 'engine' && !S.engineBad) {
    S.busy = true;
    setFeedback(t('trChecking'), 'info');
    const sc = await evalAfter(g.fen(), p.side);
    if (tok !== S.token || S.cur !== p) return;
    S.busy = false;
    res = P.acceptMove(p, uci, sc);
  }
  if (res.ok) {
    S.locked = true;
    const first = !S.outcome;
    const saved = record(true, 'solved'); // no-op after an earlier wrong move or shown solution
    if (!first) setFeedback(t('trCorrectLate'), 'info');
    else setFeedback(res.exact ? t('trCorrect') : t('trAlsoGood2', p.solutionSan), 'ok');
    $('btnHint').disabled = $('btnSolution').disabled = true;
    revealInfo();
    paint([{ from: p.solutionUci.slice(0, 2), to: p.solutionUci.slice(2, 4), color: 'green' }]);
    await saved;
  } else {
    const saved = record(false, 'failed');
    setFeedback(t('trWrong'), 'bad');
    S.g = new Chess(p.fen); S.last = null;
    paint();
    await saved;
  }
}

const fmtSide = (score, side) => EV.fmtScore(P.scoreFor(score, side));

/** Ход с номером: "26.Be5", "26...Be5", "Rxh2+" (без номера для ответа). */
function lineLabels(p) {
  const out = [];
  let no = Math.ceil(p.ply / 2), white = p.side === 'white';
  (p.line && p.line.length ? p.line : [p.solutionSan]).forEach((san, i) => {
    if (white) out.push(`${no}.${san}`); else out.push(i === 0 ? `${no}...${san}` : san);
    if (!white) no++;
    white = !white;
  });
  return out;
}

/** Текст тактического объяснения (массив строк) по фактам детекторов. */
function tacticTexts(p) {
  const sc = p.evalBest || p.evalBefore;
  const mine = sc && P.scoreFor(sc, p.side);
  const mate = mine && mine.mate > 0 ? mine.mate : null;
  const r = TC.analyzeMove(Chess, p.fen, p.solutionUci, { pv: p.line, mate });
  if (!r) return [];
  const nm = (sq, piece) => `${t(PC[piece])} ${sq}`;
  const out = [];
  for (const f of r.facts) {
    if (f.kind === 'mate') out.push(t('trTacMate'));
    else if (f.kind === 'pin') {
      out.push(t('trTacPin', nm(f.sq, f.piece), nm(f.pinnerSq, f.pinner), f.kingSq));
      if (f.byMover) out.push(t('trTacPinHit', r.san, f.attackers, f.defenders));
    } else if (f.kind === 'fork') { const tg = f.targets.map((x) => nm(x.sq, x.piece)).join(', '); out.push(f.check ? t('trTacForkCheck', r.san, tg) : t('trTacFork', r.san, tg)); }
    else if (f.kind === 'hanging') out.push(t('trTacHang', r.san, f.targets.map((x) => nm(x.sq, x.piece)).join(', ')));
    else if (f.kind === 'mateThreat') out.push(t('trTacMateThreat', f.n));
    else if (f.kind === 'material') out.push(t('trTacMaterial', f.gain));
  }
  return out;
}

/** Что было в партии, объяснение решения, основной вариант, комментарий ИИ. */
function revealInfo() {
  const p = S.cur, box = $('detail');
  S.revealed = true;
  box.textContent = '';
  const sol = el('p', { class: 'sol', text: t('trSolutionIs', p.solutionSan) });
  if (p.refined) sol.append(el('span', { class: 'tr-badge', text: t('trRefined') }));
  box.append(sol);
  if (p.evalBefore && p.evalAfter) {
    box.append(el('p', { class: 'muted', text: t('trEvals', fmtSide(p.evalBefore, p.side), p.solutionSan, fmtSide(p.evalBest || p.evalBefore, p.side), p.playedSan, fmtSide(p.evalAfter, p.side)) }));
  }
  let tx = [];
  try { tx = tacticTexts(p); } catch (_) { tx = []; }
  if (tx.length) box.append(el('div', { class: 'tr-tactic' }, ...tx.map((x) => el('p', { text: x }))));
  const labels = lineLabels(p);
  if (labels.length > 1 || p.line && p.line.length) {
    const chips = el('div', { class: 'tr-chips', id: 'chips' });
    labels.forEach((lb, i) => {
      const c = el('button', { class: 'tr-chip' + (i === S.lineIdx ? ' on' : ''), text: lb, type: 'button' });
      c.dataset.i = String(i);
      c.addEventListener('click', () => { stopAnim(); showLine(i); });
      chips.append(c);
    });
    box.append(el('div', { class: 'muted tr-pvt', text: t('trPvTitle') }), chips);
  }
  const sym = SYM[p.cls] || '';
  box.append(el('p', null, t('trYouPlayed', self.ChessAnnotations.plyLabel(p.ply, p.playedSan)), el('span', { class: 'k k-' + p.cls, text: ` ${sym} ${t(CLS_KEY[p.cls])}` })));
  if (p.loss) box.append(el('p', { class: 'muted', text: t('trEngineLoss', p.loss) }));
  if (p.comment) box.append(aiBlock(p));
}

/** Комментарий ИИ: объяснение, если ИИ согласен с решением; иначе свёрнутый блок с предупреждением и оценкой хода ИИ. */
function aiBlock(p) {
  const html = A.renderMarkdown(p.comment);
  const diff = p.source === 'engine' && (p.aiMoves || []).find((m) => m.uci !== p.solutionUci);
  if (!diff) { const c = el('div'); c.innerHTML = html; return c; }
  const det = el('details', { class: 'tr-ai' });
  const warn = el('div', { class: 'tr-warn', text: '⚠ ' + t('trAiWarnNoEval', plyLabelOf(p, diff.san), p.solutionSan) });
  det.append(el('summary', { text: t('trAiTitle') }), warn, el('p', { class: 'muted', text: t('trAiMore') }));
  const body = el('div'); body.innerHTML = html; det.append(body);
  aiScore(p, diff).then((sc) => {
    if (!sc || S.cur !== p) return;
    warn.textContent = '⚠ ' + t('trAiWarn', plyLabelOf(p, diff.san), fmtSide(sc, p.side), p.solutionSan, fmtSide(p.evalBest || p.evalBefore || p.evalAfter, p.side));
  });
  return det;
}
const plyLabelOf = (p, san) => self.ChessAnnotations.plyLabel(p.ply, san);

/** Оценка (белых) позиции после хода ИИ: из проверки разбора, из кэша или движком (кэшируется). */
async function aiScore(p, mv) {
  const v = p.aiVerify;
  if (v && EV.sanKey(v.aiMove) === EV.sanKey(mv.san) && v.aiCp != null) return P.scoreFor({ cp: v.aiCp, mate: null }, p.side);
  const ce = S.cache[p.id] || {};
  if (ce.ai && ce.ai[mv.uci]) return ce.ai[mv.uci];
  const g = new Chess(p.fen);
  g.move({ from: mv.uci.slice(0, 2), to: mv.uci.slice(2, 4), promotion: mv.uci[4] || undefined });
  const sc = await evalAfter(g.fen(), p.side, 1000);
  if (!sc) return null;
  saveCache(p.id, { ai: Object.assign({}, ce.ai, { [mv.uci]: sc }) });
  return sc;
}

function saveCache(id, patch) {
  S.cache = Object.assign({}, S.cache, { [id]: Object.assign({}, S.cache[id], patch) });
  try { chrome.storage.local.set({ puzzleCache: S.cache }); } catch (_) { /* ignore */ }
}

/** Применяет результат углублённой проверки к задаче (на месте). */
function applyRefine(p, r) {
  if (!r || r.uci === p.playedUci) return;
  Object.assign(p, { evalBest: r.score, bestCp: r.bestCp });
  if (r.changed) Object.assign(p, { solutionUci: r.uci, solutionSan: r.san, line: r.line, refined: true });
}

/** Быстрая перепроверка решения более глубоким поиском (задачи из данных движка с малой глубиной). */
async function refine(p) {
  if (p.source !== 'engine' || (p.engineDepth || 0) >= REFINE_BELOW_DEPTH || S.engineBad || (S.cache[p.id] && S.cache[p.id].refine)) return;
  try {
    const res = await getEngine().analyze(p.fen, { movetime: REFINE_MS, multipv: 3 });
    const r = P.refineSolution(Chess, p, res);
    if (!r || r.solutionUci === p.playedUci) { saveCache(p.id, { refine: { none: true } }); return; }
    const rec = { changed: r.changed, uci: r.solutionUci, san: r.solutionSan, line: r.line, score: r.score, bestCp: r.bestCp };
    saveCache(p.id, { refine: rec });
    applyRefine(p, rec);
    if (S.cur === p && S.revealed) revealInfo();
  } catch (_) {
    if (!S.engineBad) { S.engineBad = true; }
  }
}

function hint() {
  if (S.locked || !S.cur) return;
  S.hintSq = S.cur.solutionUci.slice(0, 2); S.selected = null;
  paint();
}

/** Показывает позицию после i+1 ходов основного варианта (i = -1 — исходная). */
function showLine(i) {
  const p = S.cur;
  const line = (p.line && p.line.length ? p.line : [p.solutionSan]);
  S.g = new Chess(p.fen); S.last = null; S.hintSq = null; S.selected = null;
  let mv = null;
  for (let k = 0; k <= i && k < line.length; k++) {
    try { mv = S.g.move(line[k]); } catch (_) { mv = null; }
    if (!mv) break;
    S.last = { from: mv.from, to: mv.to };
  }
  S.lineIdx = i;
  for (const c of document.querySelectorAll('#chips .tr-chip')) c.classList.toggle('on', +c.dataset.i === i);
  paint(i === 0 && mv ? [{ from: mv.from, to: mv.to, color: 'green' }] : []);
  return !!mv;
}

async function showSolution() {
  const p = S.cur;
  if (!p || S.busy) return;
  if (S.refineP) { S.busy = true; setFeedback(t('trRefining'), 'info'); await S.refineP; S.busy = false; if (S.cur !== p) return; }
  const saved = record(false, 'shown');
  S.locked = true;
  $('btnHint').disabled = $('btnSolution').disabled = true;
  setFeedback(t('trShown'), 'info');
  revealInfo();
  stopAnim();
  const tok = S.token;
  const line = (p.line && p.line.length ? p.line : [p.solutionSan]);
  let i = 0;
  const stepFn = () => {
    if (tok !== S.token) return;
    if (i >= line.length || !showLine(i)) { stopAnim(); return; }
    i++;
  };
  showLine(-1);
  stepFn();
  S.anim = setInterval(stepFn, 900);
  await saved;
}

function next() {
  stopAnim();
  if (S.idx + 1 >= S.queue.length) { S.finished = S.queue.length > 0; S.cur = null; S.queue = []; $('count').textContent = t('trCount', 0); showPuzzle(); buildFilters(); return; }
  S.idx++;
  showPuzzle();
}

// ---------- запуск ----------
$('btnHint').addEventListener('click', hint);
$('btnSolution').addEventListener('click', showSolution);
$('btnNext').addEventListener('click', next);
for (const id of ['fMode', 'fGame', 'fClass', 'fPhase', 'fOrder']) $(id).addEventListener('change', applyFilters);
document.addEventListener('keydown', (e) => {
  if (e.altKey || e.ctrlKey || e.metaKey || /^(INPUT|SELECT|TEXTAREA)$/.test((e.target && e.target.tagName) || '')) return;
  if (e.key === 'Enter' || e.key === 'ArrowRight') { e.preventDefault(); next(); }
});

async function load() {
  const all = await chrome.storage.local.get(null);
  S.username = ((all.settings && all.settings.username) || '').trim();
  S.games = Object.entries(all).filter(([k]) => k.startsWith('g:')).map(([, v]) => v);
  S.training = all.training && typeof all.training === 'object' ? all.training : {};
  S.cache = all.puzzleCache && typeof all.puzzleCache === 'object' ? all.puzzleCache : {};
  S.puzzles = P.buildPuzzles(S.games, Chess, S.username);
  for (const p of S.puzzles) { const c = S.cache[p.id]; if (c && c.refine && !c.refine.none) applyRefine(p, c.refine); }
}

(async () => {
  await I18n.init();
  I18n.apply();
  await load();
  buildFilters();
  applyFilters();
  I18n.onChange(() => { buildFilters(); I18n.apply(); S.cur ? showPuzzle() : renderSession(); $('count').textContent = t('trCount', S.queue.length); });
})();
