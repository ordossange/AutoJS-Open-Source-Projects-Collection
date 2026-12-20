/* «Мои типичные ошибки»: статистика по всем партиям пользователя — ошибки по фазам, по времени, по цвету и контролю,
 * тренд по месяцам, дебюты, темы и худшие моменты. Чистые функции; конструктор Chess передаётся снаружи (необязателен:
 * без него фаза определяется по номеру полухода, а эвристические темы не считаются). */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(
    isNode ? require('./pgn.js') : root.ChessLib,
    isNode ? require('./annotations.js') : root.ChessAnnotations,
    isNode ? require('./engineeval.js') : root.ChessEval,
    isNode ? require('./clock.js') : root.ChessClock,
    isNode ? require('./themes.js') : root.ChessThemes,
  );
  if (isNode) module.exports = api;
  else root.ChessStats = api;
})(typeof self !== 'undefined' ? self : this, function (L, N, V, CK, T) {
  'use strict';

  const ERR = ['inaccuracy', 'mistake', 'blunder', 'missed_win'];
  const BAD = ['mistake', 'blunder', 'missed_win'];
  const PHASES = ['opening', 'middlegame', 'endgame'];
  const EST_LOSS = { inaccuracy: 12, mistake: 22, blunder: 35, missed_win: 35 }; // оценка падения шансов, если движка нет
  const DAY = 86400000;

  /** Точность хода по формуле lichess: winDiff — падение шансов на победу (в п.п.). */
  function moveAccuracy(winDiff) {
    const a = 103.1668 * Math.exp(-0.04354 * Math.max(0, winDiff)) - 3.1669;
    return Math.max(0, Math.min(100, a));
  }

  /** Фаза по позиции: эндшпиль — мало материала (без пешек ≤ 13 очков у обеих сторон вместе, либо нет ферзей и у каждой стороны ≤ 2 лёгких/тяжёлых фигур);
   * дебют — первые 20 полуходов; иначе миттельшпиль. */
  function phaseOfPosition(fen, ply) {
    const board = String(fen || '').split(/\s+/)[0] || '';
    const val = { q: 9, r: 5, b: 3, n: 3 };
    let total = 0, queens = 0;
    const pieces = { w: 0, b: 0 };
    for (const ch of board) {
      const lc = ch.toLowerCase();
      if (!val[lc]) continue;
      total += val[lc];
      if (lc === 'q') queens++;
      if (lc !== 'q') pieces[ch === lc ? 'b' : 'w']++;
    }
    if (total <= 13 || (queens === 0 && pieces.w <= 2 && pieces.b <= 2)) return 'endgame';
    return ply <= 20 ? 'opening' : 'middlegame';
  }

  const monthKey = (ms) => { const d = new Date(ms); return `${d.getUTCFullYear()}-${String(d.getUTCMonth() + 1).padStart(2, '0')}`; };
  const gameTimeMs = (g) => (g.endTime ? g.endTime * 1000 : g.updatedAt || 0);

  const OPEN_STOP = /^(game|defen[sc]e|opening|attack|gambit|system|countergambit|variation|indian)$/i;
  /** Название дебюта для группировки: ИИ-разбор > заголовок Opening > ECOUrl > ECO. */
  function openingName(game, aiData) {
    const clean = (s) => String(s || '').split(/[:,(]/)[0].replace(/\s+/g, ' ').trim();
    if (aiData && aiData.opening && aiData.opening.name) { const n = clean(aiData.opening.name); if (n) return n; }
    const h = L.parseHeaders(game.pgn || '');
    if (h.Opening) { const n = clean(h.Opening); if (n) return n; }
    if (h.ECOUrl) {
      const slug = decodeURIComponent(String(h.ECOUrl).split('/').pop() || '').split(/-\d+\./)[0];
      const words = slug.replace(/[-_]+/g, ' ').replace(/['’]/g, '').split(' ').filter(Boolean);
      const out = [];
      for (const w of words) { out.push(w); if (OPEN_STOP.test(w) || out.length >= 4) break; }
      if (out.length) return out.join(' ');
    }
    return h.ECO || (aiData && aiData.opening && aiData.opening.eco) || '';
  }

  const latestStructured = (g) => { const l = (g.analyses || []).filter((a) => N.isStructured(a)); return l.length ? l[l.length - 1].data : null; };
  const emptyCounts = () => ({ inaccuracy: 0, mistake: 0, blunder: 0, missed_win: 0 });

  /** Разбор одной партии пользователя -> {color, outcome, analyzed, accuracy, counts, moves[]} или null (цвет неизвестен). */
  function analyzeGame(game, username, Chess) {
    const { color, outcome } = L.userPerspective(game, username);
    if (color !== 'white' && color !== 'black') return null;
    const sans = game.moves || [];
    const hasEng = V.hasEngine(game);
    const ai = latestStructured(game);
    const hdr = L.parseHeaders(game.pgn || '');
    const startFen = hdr.FEN && hdr.SetUp === '1' ? hdr.FEN : undefined;
    const first = V.firstColorOf(game);
    let rp = null;
    if (Chess) { try { rp = N.replayGame(Chess, sans, startFen); } catch (_) { rp = null; } }
    const cl = hasEng ? V.classifyGame(game.engine.evals, rp ? rp.sans : sans, first) : null;
    const aiBy = new Map();
    if (ai) for (const m of ai.moves || []) if (!m.invalid && !aiBy.has(m.ply)) aiBy.set(m.ply, m);
    const ti = CK.timeInfo(game);
    const evalBy = new Map();
    if (hasEng) for (const e of game.engine.evals) evalBy.set(e.ply, e);
    const analyzed = !!(cl || aiBy.size);
    const counts = emptyCounts();
    const accs = [];
    const moves = [];
    const n = rp ? rp.moves.length : sans.length;
    for (let ply = 1; ply <= n; ply++) {
      if (V.colorOfPly(ply, first) !== color) continue;
      const c = cl && cl[ply] ? cl[ply] : null;
      const a = aiBy.get(ply) || null;
      const cls = V.errorClassOf(c && c.cls, a && a.classification);
      if (c) accs.push(moveAccuracy(c.loss));
      const spent = ti.has && ti.spent[ply - 1] != null ? ti.spent[ply - 1] : null;
      const m = { ply, san: sans[ply - 1], cls, loss: c ? c.loss : null, spent, rushed: false, themes: [] };
      if (cls) counts[cls]++;
      if (spent != null) m.rushed = CK.isRushed(spent, ti.base, cls);
      m.fast = spent != null && spent < CK.rushThreshold(ti.base);
      // фаза
      let ph = null;
      if (ai && ai.phases && ai.phases.length) { const p = ai.phases.find((x) => ply >= x.from_ply && ply <= x.to_ply); if (p) ph = p.phase; }
      if (!ph) ph = phaseOfPosition(rp ? rp.fens[ply - 1] : '', ply);
      m.phase = ph;
      // темы (только для ошибок: mistake / blunder / missed_win)
      if (cls && BAD.includes(cls)) {
        let heur = [];
        if (c && rp && Chess) heur = T.heuristicThemes({ Chess, fenAfter: rp.fens[ply], color, cls: c.cls, missedMate: c.missedMate, afterBestUci: c.after && c.after.best_uci });
        m.themes = T.effectiveThemes(a && a.themes, heur);
        m.tagged = m.themes.length > 0;
      }
      moves.push(m);
    }
    return {
      color, outcome, analyzed, hasEngine: hasEng,
      accuracy: accs.length ? accs.reduce((s, x) => s + x, 0) / accs.length : null,
      counts, moves,
    };
  }

  /** Фильтры. o: {now, days (число или null), timeClass, color}. */
  function filterGames(games, username, o) {
    o = o || {};
    const now = o.now != null ? o.now : Date.now();
    return (games || []).filter((g) => {
      if (!g || !(g.moves || []).length || g.rules === 'chess960') return false;
      const { color } = L.userPerspective(g, username);
      if (color !== 'white' && color !== 'black') return false;
      if (o.color && color !== o.color) return false;
      if (o.timeClass && (g.timeClass || CK.timeClassOf(g.timeControl)) !== o.timeClass) return false;
      if (o.days) { const t = gameTimeMs(g); if (!t || now - t > o.days * DAY) return false; }
      return true;
    });
  }

  const bump = (o, k, by) => { o[k] = (o[k] || 0) + (by == null ? 1 : by); };
  const score = (outcome) => (outcome === 'win' ? 1 : outcome === 'draw' ? 0.5 : 0);
  const avg = (arr) => (arr.length ? arr.reduce((s, x) => s + x, 0) / arr.length : null);

  /** Главная функция. -> {summary, byPhase, byTime, byColor, byTimeClass, monthly, openings, themes, untagged, worst, games}. */
  function aggregate(allGames, username, o) {
    o = o || {};
    const games = filterGames(allGames, username, o);
    const sum = { games: 0, wins: 0, draws: 0, losses: 0, analyzed: 0, engineGames: 0, counts: emptyCounts(), accuracies: [] };
    const byPhase = {}; for (const p of PHASES) byPhase[p] = { moves: 0, inaccuracy: 0, mistake: 0, blunder: 0, missed_win: 0, total: 0 };
    const byTime = { gamesWithClock: 0, fast: { moves: 0, errors: 0 }, normal: { moves: 0, errors: 0 }, rushedErrors: 0, errors: 0 };
    const mkBucket = () => ({ games: 0, score: 0, analyzed: 0, errors: 0, mistakes: 0 });
    const byColor = { white: mkBucket(), black: mkBucket() };
    const byTimeClass = {};
    const months = new Map();
    const opens = new Map();
    const themes = {};
    let untagged = 0, taggedMoves = 0;
    const worst = [];
    for (const g of games) {
      const r = analyzeGame(g, username, o.Chess);
      if (!r) continue;
      sum.games++;
      if (r.outcome === 'win') sum.wins++; else if (r.outcome === 'draw') sum.draws++; else if (r.outcome === 'loss') sum.losses++;
      const bad = r.counts.mistake + r.counts.blunder + r.counts.missed_win;
      if (r.analyzed) {
        sum.analyzed++;
        for (const k of ERR) sum.counts[k] += r.counts[k];
      }
      if (r.hasEngine) sum.engineGames++;
      if (r.accuracy != null) sum.accuracies.push(r.accuracy);
      const tc = g.timeClass || CK.timeClassOf(g.timeControl) || 'other';
      for (const b of [byColor[r.color], byTimeClass[tc] || (byTimeClass[tc] = mkBucket())]) {
        b.games++; b.score += score(r.outcome);
        if (r.analyzed) { b.analyzed++; b.errors += bad; b.mistakes += r.counts.blunder + r.counts.missed_win; }
      }
      const t = gameTimeMs(g);
      if (t) {
        const mk = monthKey(t);
        const m = months.get(mk) || { month: mk, games: 0, wins: 0, analyzed: 0, bad: 0, accs: [] };
        m.games++; if (r.outcome === 'win') m.wins++;
        if (r.analyzed) { m.analyzed++; m.bad += bad; }
        if (r.accuracy != null) m.accs.push(r.accuracy);
        months.set(mk, m);
      }
      const on = openingName(g, latestStructured(g)) || '?';
      const op = opens.get(on) || { name: on, games: 0, score: 0, errors: 0, analyzed: 0 };
      op.games++; op.score += score(r.outcome);
      if (r.analyzed) { op.analyzed++; op.errors += bad; }
      opens.set(on, op);
      if (r.analyzed) {
        let withClock = false;
        for (const m of r.moves) {
          const isErr = !!m.cls;
          if (PHASES.includes(m.phase)) { byPhase[m.phase].moves++; if (isErr) { byPhase[m.phase][m.cls]++; byPhase[m.phase].total++; } }
          if (m.spent != null) {
            withClock = true;
            const b = m.fast ? byTime.fast : byTime.normal;
            b.moves++; if (m.cls && BAD.includes(m.cls)) b.errors++;
            if (m.cls && BAD.includes(m.cls)) byTime.errors++;
            if (m.rushed) byTime.rushedErrors++;
          }
          if (m.cls && BAD.includes(m.cls)) {
            if (m.themes.length) { taggedMoves++; for (const th of m.themes) bump(themes, th); } else untagged++;
            worst.push({
              gameId: g.id, ply: m.ply, san: m.san, cls: m.cls, loss: m.loss != null ? m.loss : EST_LOSS[m.cls], estimated: m.loss == null,
              opponent: r.color === 'white' ? g.black : g.white, time: t, themes: m.themes, rushed: m.rushed,
            });
          }
        }
        if (withClock) byTime.gamesWithClock++;
      }
    }
    worst.sort((a, b) => b.loss - a.loss || (a.gameId < b.gameId ? -1 : 1) || a.ply - b.ply);
    const perGame = (n) => (sum.analyzed ? n / sum.analyzed : null);
    const monthly = [...months.values()].sort((a, b) => (a.month < b.month ? -1 : 1)).map((m) => ({
      month: m.month, games: m.games, winRate: m.games ? m.wins / m.games : null,
      avgMistakes: m.analyzed ? m.bad / m.analyzed : null, avgAccuracy: avg(m.accs), analyzed: m.analyzed,
    }));
    const openings = [...opens.values()].sort((a, b) => b.games - a.games || (a.name < b.name ? -1 : 1)).map((x) => ({
      name: x.name, games: x.games, score: x.score / x.games, errors: x.errors, avgErrors: x.analyzed ? x.errors / x.analyzed : null,
    }));
    return {
      summary: {
        games: sum.games, wins: sum.wins, draws: sum.draws, losses: sum.losses, analyzed: sum.analyzed, engineGames: sum.engineGames,
        avgAccuracy: avg(sum.accuracies), counts: sum.counts,
        blundersPerGame: perGame(sum.counts.blunder + sum.counts.missed_win), mistakesPerGame: perGame(sum.counts.mistake),
        inaccuraciesPerGame: perGame(sum.counts.inaccuracy),
      },
      byPhase, byTime, byColor, byTimeClass, monthly, openings, themes, untagged, taggedMoves,
      worst: worst.slice(0, o.worstLimit || 10),
    };
  }

  return { ERR, BAD, PHASES, EST_LOSS, moveAccuracy, phaseOfPosition, openingName, analyzeGame, filterGames, aggregate };
});
