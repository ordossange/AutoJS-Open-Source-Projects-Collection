/* Оценки движка в записи партии: win%, классификация ходов (пороги lichess), подписи, таблицы для промптов ИИ,
 * сверка предложений ИИ с движком. Чистые функции; конструктор Chess и движок передаются снаружи. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(isNode ? require('./engine.js') : root.ChessEngine, isNode ? require('./pgn.js') : root.ChessLib);
  if (isNode) module.exports = api;
  else root.ChessEval = api;
})(typeof self !== 'undefined' ? self : this, function (E, L) {
  'use strict';

  // Порог = потеря шансов на победу (в процентных пунктах) у ходившей стороны.
  const THRESH = { inaccuracy: 10, mistake: 20, blunder: 30 };
  const ERROR_CLASSES = ['inaccuracy', 'mistake', 'blunder', 'missed_win'];
  const BAD_CLASSES = ['mistake', 'blunder', 'missed_win'];
  const AGREE_CP = 30; // «в пределах ~0.3 пешки»

  const sanKey = (s) => String(s == null ? '' : s).replace(/[+#!?]+$/g, '').replace(/0/g, 'O').replace(/\s+/g, '');
  const colorOfPly = (ply, first) => ((ply % 2 === 1) === ((first || 'white') === 'white') ? 'white' : 'black');

  /** Цвет, который ходит первым в партии (по FEN из заголовков, иначе белые). */
  function firstColorOf(game) {
    const h = L.parseHeaders((game && game.pgn) || '');
    return h.FEN && h.SetUp === '1' && String(h.FEN).split(/\s+/)[1] === 'b' ? 'black' : 'white';
  }

  const whiteWin = (e) => E.winPercent(e.cp, e.mate, e.won);
  /** Шансы на победу (0..100) за сторону color. */
  const moverWin = (e, color) => (color === 'white' ? whiteWin(e) : 100 - whiteWin(e));

  /** Оценка в сантипешках с точки зрения color; мат = ±1000. */
  function cpEquiv(e, color) {
    let w;
    if (e.mate != null) w = e.mate === 0 ? (e.won === 'white' ? 1000 : -1000) : (e.mate > 0 ? 1000 : -1000);
    else w = E.clampCp(e.cp || 0);
    return color === 'white' ? w : -w;
  }

  /** "+1.3", "-0.4", "M3", "-M3"; позиция мата -> "1-0" / "0-1". Оценка — с точки зрения белых. */
  function fmtScore(e) {
    if (!e) return '';
    if (e.mate != null) return e.mate === 0 ? (e.won === 'white' ? '1-0' : '0-1') : (e.mate > 0 ? `M${e.mate}` : `-M${-e.mate}`);
    const v = (e.cp || 0) / 100;
    return (v > 0 ? '+' : v < 0 ? '−' : '') + Math.abs(v).toFixed(1);
  }
  const fmtScorePlain = (e) => fmtScore(e).replace('−', '-');

  /** Классификация каждого полухода по оценкам. evals — engine.evals (индекс = ply), sans — SAN партии.
   * -> массив длиной sans.length + 1 (индекс = ply; [0] = null): {ply, cls, loss, before, after, best, bestSan, bestUci, missedMate} | null. */
  function classifyGame(evals, sans, first) {
    const byPly = new Map();
    for (const e of evals || []) byPly.set(e.ply, e);
    const out = [null];
    for (let ply = 1; ply <= (sans || []).length; ply++) {
      const before = byPly.get(ply - 1), after = byPly.get(ply);
      if (!before || !after) { out.push(null); continue; }
      const color = colorOfPly(ply, first);
      const wb = moverWin(before, color), wa = moverWin(after, color);
      const loss = Math.max(0, wb - wa);
      const mateBefore = before.mate != null && before.mate !== 0 && (before.mate > 0) === (color === 'white');
      const mateAfter = after.mate != null && (after.mate === 0 ? after.won === color : (after.mate > 0) === (color === 'white'));
      const missedMate = mateBefore && !mateAfter;
      let cls = '';
      if (missedMate) cls = 'missed_win';
      else if (loss >= THRESH.blunder) cls = 'blunder';
      else if (loss >= THRESH.mistake) cls = 'mistake';
      else if (loss >= THRESH.inaccuracy) cls = 'inaccuracy';
      out.push({
        ply, color, cls, loss, before, after, missedMate,
        best: !!before.best_san && sanKey(before.best_san) === sanKey(sans[ply - 1]),
        bestSan: before.best_san || null, bestUci: before.best_uci || null, pvSan: before.pv_san || [],
      });
    }
    return out;
  }

  const hasEngine = (game) => !!(game && game.engine && Array.isArray(game.engine.evals) && game.engine.evals.length > 1);

  // ---------- Таблица для промптов ИИ ----------
  const T = {
    ru: { head: (d, v) => `Оценки движка (${v || 'Stockfish'}, глубина ${d}); оценка в пешках с точки зрения белых; «потеря» — падение шансов на победу у ходившей стороны. Опирайся на эти числа, а не на догадки:`, best: 'лучший', loss: 'потеря', same: 'лучший ход' },
    en: { head: (d, v) => `Engine evaluations (${v || 'Stockfish'}, depth ${d}); pawn units from White's point of view; "loss" is the drop in the mover's winning chances. Rely on these numbers instead of guessing:`, best: 'best', loss: 'loss', same: 'best move' },
  };
  const lg = (l) => (l === 'ru' ? 'ru' : 'en');

  /** Компактная таблица: по строке на полуход. '' если оценок нет. */
  function engineTable(game, lang) {
    if (!hasEngine(game)) return '';
    const P = T[lg(lang)];
    const sans = game.moves || [];
    const cl = classifyGame(game.engine.evals, sans, firstColorOfSafe(game));
    const rows = [];
    for (let ply = 1; ply <= sans.length; ply++) {
      const c = cl[ply];
      if (!c) continue;
      const parts = [`ply ${ply}: ${sans[ply - 1]}`, `${fmtScorePlain(c.before)} -> ${fmtScorePlain(c.after)}`];
      if (c.loss >= 1) parts.push(`${P.loss} ${Math.round(c.loss)}%`);
      parts.push(c.best ? P.same : (c.bestSan ? `${P.best} ${c.bestSan}` : ''));
      if (c.cls) parts.push(c.cls);
      rows.push(parts.filter(Boolean).join(' | '));
    }
    const e = game.engine;
    return [P.head(e.depth, e.version), rows.join('\n')].join('\n');
  }
  const firstColorOfSafe = (g) => { try { return firstColorOf(g); } catch (_) { return 'white'; } };

  // ---------- Сверка с ИИ ----------
  /** Решение по одному предложению ИИ: bestCp/aiCp — с точки зрения ходившей стороны. */
  function verdict(bestCp, aiCp, tol) {
    return bestCp - aiCp <= (tol == null ? AGREE_CP : tol) ? 'agree' : 'disagree';
  }

  /** Проверяет best_move каждой аннотации ИИ движком. opts: {engine, evals, annotations, fens, Chess, depth, first, signal, onProgress}
   * -> {depth, createdAt, items:{ply:{status, aiMove, aiCp, bestCp, bestSan, same}}}. */
  async function verifyAnnotations(opts) {
    const { engine, Chess } = opts;
    const byPly = new Map();
    for (const e of opts.evals || []) byPly.set(e.ply, e);
    const list = (opts.annotations || []).filter((a) => a && !a.invalid && !a.best_move_invalid && (a.best_move || (a.line && a.line[0])));
    const items = {};
    let done = 0;
    for (const a of list) {
      if (opts.signal && opts.signal.aborted) { const e = new Error('aborted'); e.name = 'AbortError'; throw e; }
      const before = byPly.get(a.ply - 1);
      const fen = opts.fens[a.ply - 1];
      if (before && before.best_uci && fen && !items[a.ply]) {
        const color = colorOfPly(a.ply, opts.first);
        let g = null, mv = null;
        try { g = new Chess(fen); mv = g.move(String(a.best_move || a.line[0]).trim()); } catch (_) { mv = null; }
        if (mv) {
          const aiUci = mv.from + mv.to + (mv.promotion || '');
          const bestCp = cpEquiv(before, color);
          let aiCp = bestCp, status = 'agree', same = true;
          if (aiUci !== before.best_uci) {
            same = false;
            if (g.isCheckmate()) aiCp = 1000;
            else if (g.isDraw()) aiCp = 0;
            else {
              const r = await engine.analyze(g.fen(), { depth: Math.max(1, (opts.depth || 14) - 1), signal: opts.signal });
              aiCp = cpEquiv(r.score, color);
            }
            status = verdict(bestCp, aiCp);
          }
          items[a.ply] = { status, aiMove: mv.san, aiCp, bestCp, bestSan: before.best_san || null, same };
        }
      }
      if (opts.onProgress) opts.onProgress(++done, list.length);
    }
    return { depth: opts.depth || 14, createdAt: Date.now(), items };
  }

  /** Лучший из двух классов для подсказок: класс ошибки по движку, иначе по ИИ ('' если ошибки нет). */
  const errorClassOf = (engCls, aiCls) => (engCls && ERROR_CLASSES.includes(engCls) ? engCls : (aiCls && ERROR_CLASSES.includes(aiCls) ? aiCls : ''));

  return {
    THRESH, ERROR_CLASSES, BAD_CLASSES, AGREE_CP, sanKey, colorOfPly, firstColorOf, whiteWin, moverWin, cpEquiv, fmtScore, fmtScorePlain,
    classifyGame, hasEngine, engineTable, verdict, verifyAnnotations, errorClassOf,
  };
});
