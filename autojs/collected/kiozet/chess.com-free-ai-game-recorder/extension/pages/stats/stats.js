import { Chess } from '../../vendor/chess.js';

const ST = self.ChessStats, TH = self.ChessThemes;
const $ = (id) => document.getElementById(id);
const t = (...a) => I18n.t(...a);
const NS = 'http://www.w3.org/2000/svg';

const state = { games: [], username: '', period: 'all', cls: '', color: '' };
const CLS_LABEL = { bullet: 'tcBullet', blitz: 'tcBlitz', rapid: 'tcRapid', daily: 'tcDaily' };

function el(tag, props, ...children) {
  const e = document.createElement(tag);
  if (props) for (const [k, v] of Object.entries(props)) {
    if (k === 'class') e.className = v; else if (k === 'text') e.textContent = v; else e[k] = v;
  }
  for (const c of children) if (c != null) e.append(c);
  return e;
}
function sv(tag, attrs, ...children) {
  const e = document.createElementNS(NS, tag);
  if (attrs) for (const [k, v] of Object.entries(attrs)) { if (k === 'text') e.textContent = v; else e.setAttribute(k, String(v)); }
  for (const c of children) if (c != null) e.append(c);
  return e;
}
const pct = (x, d) => (x == null ? '—' : (x * 100).toFixed(d || 0) + '%');
const num1 = (x) => (x == null ? '—' : x.toFixed(1));
const THEME_PREFIX = 'theme_';
const themeName = (th) => t(THEME_PREFIX + th);

// ---------- графики ----------
/** Горизонтальные столбцы по темам; подпись — ссылка на тренировку lichess (если есть). */
function themesChart(themes, untagged) {
  const rows = Object.entries(themes).sort((a, b) => b[1] - a[1] || (a[0] < b[0] ? -1 : 1)).slice(0, 12);
  const box = $('themesChart');
  box.textContent = '';
  if (!rows.length) { box.append(el('div', { class: 'muted', text: t('stThemesNone') })); if (untagged) box.append(el('div', { class: 'muted small', text: t('stUntagged', untagged) })); return; }
  const W = 520, LBL = 170, RH = 26, max = rows[0][1];
  const svg = sv('svg', { class: 'chart', viewBox: `0 0 ${W} ${rows.length * RH + 4}`, role: 'img', 'aria-label': t('stThemes') });
  rows.forEach(([th, n], i) => {
    const y = i * RH + 2, url = TH.lichessUrl(th);
    const label = sv('text', { x: LBL - 8, y: y + 17, 'text-anchor': 'end', text: themeName(th) + (url ? ' ↗' : '') });
    if (url) {
      const a = sv('a', { href: url, target: '_blank', rel: 'noopener' }, label);
      a.append(sv('title', { text: t('themeTrain', themeName(th)) }));
      svg.append(a);
    } else svg.append(label);
    const w = Math.max(3, (W - LBL - 40) * n / max);
    svg.append(sv('rect', { class: 'b-theme', x: LBL, y: y + 4, width: w, height: RH - 10, rx: 3 }));
    svg.append(sv('text', { x: LBL + w + 6, y: y + 17, text: n }));
  });
  box.append(svg);
  if (untagged) box.append(el('div', { class: 'muted small', text: t('stUntagged', untagged) }));
}

/** Столбцы по фазам: стек неточностей / ошибок / зевков. */
function phasesChart(byPhase) {
  const box = $('phasesChart');
  box.textContent = '';
  const keys = ST.PHASES;
  const tot = keys.map((p) => byPhase[p].total);
  if (!tot.some((x) => x > 0)) { box.append(el('div', { class: 'muted', text: t('stPhasesNone') })); return; }
  const W = 360, H = 220, base = H - 44, top = 22, max = Math.max(...tot);
  const svg = sv('svg', { class: 'chart', viewBox: `0 0 ${W} ${H}`, role: 'img', 'aria-label': t('stPhases') });
  svg.append(sv('line', { class: 'axis', x1: 10, x2: W - 10, y1: base, y2: base }));
  const names = { opening: 'phaseOpening', middlegame: 'phaseMiddlegame', endgame: 'phaseEndgame' };
  keys.forEach((p, i) => {
    const d = byPhase[p], cx = 10 + (W - 20) * (i + 0.5) / keys.length, bw = 56;
    let y = base;
    for (const [k, cls] of [['inaccuracy', 'b-inacc'], ['mistake', 'b-mistake'], ['blunder', 'b-blunder']]) {
      const n = d[k] + (k === 'blunder' ? d.missed_win : 0);
      if (!n) continue;
      const h = (base - top) * n / max;
      y -= h;
      svg.append(sv('rect', { class: cls, x: cx - bw / 2, y, width: bw, height: h }, sv('title', { text: `${t(k === 'inaccuracy' ? 'clsInaccuracy' : k === 'mistake' ? 'clsMistake' : 'clsBlunder')}: ${n}` })));
    }
    svg.append(sv('text', { x: cx, y: y - 5, 'text-anchor': 'middle', text: d.total }));
    svg.append(sv('text', { x: cx, y: base + 16, 'text-anchor': 'middle', text: t(names[p]) }));
    svg.append(sv('text', { class: 'muted', x: cx, y: base + 31, 'text-anchor': 'middle', text: d.moves ? t('stPer100', (d.total / d.moves * 100).toFixed(1)) : '—' }));
  });
  box.append(svg, legend([['b-inacc', t('clsInaccuracy')], ['b-mistake', t('clsMistake')], ['b-blunder', t('clsBlunder')]], true));
}
function legend(items, bars) {
  const d = el('div', { class: 'legend' });
  const colors = { 'b-inacc': 'var(--c-inacc)', 'b-mistake': 'var(--c-mistake)', 'b-blunder': 'var(--c-blunder)', l1: 'var(--c-line1)', l2: 'var(--c-line2)' };
  for (const [c, label] of items) { const i = el('i'); i.style.background = colors[c]; d.append(el('span', null, i, label)); }
  return d;
}

/** Линии по месяцам: доля побед и средняя точность (обе 0–100%). */
function trendChart(monthly) {
  const box = $('trendChart');
  box.textContent = '';
  if (!monthly.length) return;
  const W = 960, H = 220, L0 = 34, R0 = 12, T0 = 14, B0 = 28;
  const svg = sv('svg', { class: 'chart', viewBox: `0 0 ${W} ${H}`, role: 'img', 'aria-label': t('stMonthly') });
  const x = (i) => (monthly.length === 1 ? (L0 + W - R0) / 2 : L0 + (W - L0 - R0) * i / (monthly.length - 1));
  const y = (v) => T0 + (H - T0 - B0) * (1 - v / 100);
  for (const g of [0, 25, 50, 75, 100]) {
    svg.append(sv('line', { class: 'axis', x1: L0, x2: W - R0, y1: y(g), y2: y(g) }));
    svg.append(sv('text', { class: 'muted', x: L0 - 5, y: y(g) + 4, 'text-anchor': 'end', text: g }));
  }
  const step = Math.ceil(monthly.length / 10);
  monthly.forEach((m, i) => { if (i % step === 0 || i === monthly.length - 1) svg.append(sv('text', { class: 'muted', x: x(i), y: H - 8, 'text-anchor': 'middle', text: m.month })); });
  const series = [['l1', 'd1', (m) => (m.winRate == null ? null : m.winRate * 100), t('stWinRate')], ['l2', 'd2', (m) => m.avgAccuracy, t('stAccuracy')]];
  for (const [lc, dc, get, name] of series) {
    const pts = monthly.map((m, i) => ({ i, v: get(m), m })).filter((p) => p.v != null);
    if (pts.length > 1) svg.append(sv('polyline', { class: lc, points: pts.map((p) => `${x(p.i).toFixed(1)},${y(p.v).toFixed(1)}`).join(' ') }));
    for (const p of pts) svg.append(sv('circle', { class: dc, cx: x(p.i), cy: y(p.v), r: 3.5 }, sv('title', { text: `${p.m.month} · ${name}: ${p.v.toFixed(0)}%` })));
  }
  box.append(svg, legend([['l1', t('stWinRate')], ['l2', t('stAccuracy')]]));
}

function table(head, rows, numFrom) {
  const tbl = el('table', { class: 'st-table' });
  tbl.append(el('thead', null, el('tr', null, ...head.map((h, i) => el('th', { class: i >= numFrom ? 'n' : '', text: h })))));
  const tb = el('tbody');
  for (const r of rows) tb.append(el('tr', null, ...r.map((c, i) => el('td', { class: i >= numFrom ? 'n' : '', text: c }))));
  tbl.append(tb);
  return tbl;
}

// ---------- страница ----------
function card(v, label, sub) { return el('div', { class: 'sc' }, el('div', { class: 'v', text: v }), el('div', { class: 'l', text: label }), sub ? el('div', { class: 's', text: sub }) : null); }

function render() {
  const days = state.period === 'all' ? null : +state.period;
  const agg = ST.aggregate(state.games, state.username, { Chess, days, timeClass: state.cls, color: state.color, worstLimit: 10 });
  const s = agg.summary;
  $('count').textContent = t('stCountGames', s.games);
  const empty = $('empty'), main = $('main');
  if (!state.username) { empty.textContent = t('stEmptyNoUser'); empty.hidden = false; main.hidden = true; return; }
  if (!s.games) { empty.textContent = t('stEmptyNoGames'); empty.hidden = false; main.hidden = true; return; }
  empty.hidden = true; main.hidden = false;
  const cards = $('cards');
  cards.textContent = '';
  const rushShare = agg.byTime.errors ? agg.byTime.rushedErrors / agg.byTime.errors : null;
  cards.append(
    card(String(s.games), t('stCardGames'), t('stCardGamesSub', s.wins, s.draws, s.losses)),
    card(pct(s.games ? (s.wins + s.draws / 2) / s.games : null), t('stCardScore')),
    card(s.avgAccuracy == null ? '—' : s.avgAccuracy.toFixed(0) + '%', t('stCardAcc')),
    card(`${s.analyzed}`, t('stCardAnalyzed'), t('stCardAnalyzedSub', s.engineGames)),
    card(num1(s.blundersPerGame), t('stCardBlunders')),
    card(num1(s.mistakesPerGame), t('stCardMistakes')),
    card(num1(s.inaccuraciesPerGame), t('stCardInacc')),
    card(pct(rushShare), t('stCardRush'), t('stCardRushSub')),
  );
  $('note').textContent = s.analyzed < s.games ? t('stNoteUnanalyzed', s.analyzed, s.games) : '';
  themesChart(agg.themes, agg.untagged);
  phasesChart(agg.byPhase);

  const tb = $('timeBox');
  tb.textContent = '';
  const bt = agg.byTime;
  if (!bt.gamesWithClock) tb.append(el('div', { class: 'muted', text: t('stTimeNone') }));
  else {
    const rate = (b) => (b.moves ? (b.errors / b.moves * 100).toFixed(1) : '—');
    const kv = el('div', { class: 'kv' },
      el('span', { text: t('stTimeGames') }), el('b', { text: bt.gamesWithClock }),
      el('span', { text: t('stTimeFastRate'), title: t('stTimeFastTip') }), el('b', { text: rate(bt.fast) }),
      el('span', { text: t('stTimeNormalRate') }), el('b', { text: rate(bt.normal) }),
      el('span', { class: 'rush', text: '⚡ ' + t('stTimeRushed') }), el('b', { class: 'rush', text: `${bt.rushedErrors} / ${bt.errors}` }),
    );
    tb.append(kv, el('div', { class: 'muted small', text: t('stTimeHint') }));
  }

  const sb = $('splitBox');
  sb.textContent = '';
  const rowOf = (name, b) => [name, String(b.games), pct(b.games ? b.score / b.games : null), b.analyzed ? (b.errors / b.analyzed).toFixed(1) : '—'];
  const head = [t('stColGroup'), t('stColGames'), t('stColScore'), t('stColErrors')];
  const rows = [rowOf(t('colorWhite'), agg.byColor.white), rowOf(t('colorBlack'), agg.byColor.black)];
  for (const [k, b] of Object.entries(agg.byTimeClass).sort((a, b2) => b2[1].games - a[1].games)) rows.push(rowOf(CLS_LABEL[k] ? t(CLS_LABEL[k]) : k, b));
  sb.append(table(head, rows, 1), el('div', { class: 'muted small', text: t('stErrorsHint') }));

  trendChart(agg.monthly);
  const tt = $('trendTable');
  tt.textContent = '';
  tt.append(table([t('stColMonth'), t('stColGames'), t('stWinRate'), t('stColMistakesGame'), t('stAccuracy')],
    agg.monthly.slice().reverse().map((m) => [m.month, String(m.games), pct(m.winRate), num1(m.avgMistakes), m.avgAccuracy == null ? '—' : m.avgAccuracy.toFixed(0) + '%']), 1));

  const ob = $('openingsBox');
  ob.textContent = '';
  ob.append(table([t('stColOpening'), t('stColGames'), t('stColScore'), t('stColErrors')],
    agg.openings.slice(0, 15).map((o) => [o.name, String(o.games), pct(o.score), num1(o.avgErrors)]), 1));

  const wl = $('worstList');
  wl.textContent = '';
  if (!agg.worst.length) wl.append(el('li', { class: 'muted', text: t('stWorstNone') }));
  for (const w of agg.worst) {
    const url = '../replay/replay.html?id=' + encodeURIComponent(w.gameId) + '&ply=' + w.ply;
    const label = `${Math.ceil(w.ply / 2)}${w.ply % 2 ? '.' : '...'}${w.san}`;
    const li = el('li', null,
      el('a', { href: url, target: '_blank', rel: 'noopener', text: label }), ' ',
      el('span', { class: 'loss', text: (w.estimated ? '~−' : '−') + Math.round(w.loss) + '%' }), ' ',
      el('span', { class: 'meta', text: `vs ${w.opponent || '?'}${w.time ? ' · ' + new Date(w.time).toLocaleDateString(I18n.locale()) : ''}${w.rushed ? ' · ⚡' : ''}` }));
    for (const th of w.themes) li.append(el('span', { class: 'th', text: themeName(th) }));
    wl.append(li);
  }
}

function fillFilters() {
  const per = $('fPeriod'), cls = $('fClass'), col = $('fColor');
  const fill = (sel, opts, val) => { sel.textContent = ''; for (const [v, l] of opts) sel.append(el('option', { value: v, text: l })); sel.value = val; };
  fill(per, [['30', t('stPeriod30')], ['90', t('stPeriod90')], ['all', t('stPeriodAll')]], state.period);
  fill(cls, [['', t('stAllClasses')], ...Object.entries(CLS_LABEL).map(([k, v]) => [k, t(v)])], state.cls);
  fill(col, [['', t('stAllColors')], ['white', t('colorWhite')], ['black', t('colorBlack')]], state.color);
}

async function load() {
  const all = await chrome.storage.local.get(null);
  state.username = ((all.settings && all.settings.username) || '').trim();
  state.games = Object.entries(all).filter(([k]) => k.startsWith('g:')).map(([, v]) => v);
  render();
}

(async () => {
  await I18n.init();
  I18n.apply();
  try { const v = JSON.parse(localStorage.getItem('cr.statsFilter') || '{}'); if (['30', '90', 'all'].includes(v.period)) state.period = v.period; if (typeof v.cls === 'string') state.cls = v.cls; if (typeof v.color === 'string') state.color = v.color; } catch (_) { /* ignore */ }
  fillFilters();
  for (const [id, key] of [['fPeriod', 'period'], ['fClass', 'cls'], ['fColor', 'color']]) {
    $(id).addEventListener('change', () => {
      state[key] = $(id).value;
      try { localStorage.setItem('cr.statsFilter', JSON.stringify({ period: state.period, cls: state.cls, color: state.color })); } catch (_) { /* ignore */ }
      render();
    });
  }
  await load();
  I18n.onChange(() => { I18n.apply(); fillFilters(); render(); });
})();
