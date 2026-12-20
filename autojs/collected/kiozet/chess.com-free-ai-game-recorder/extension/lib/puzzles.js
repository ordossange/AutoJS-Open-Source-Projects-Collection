/* Тренировка на своих ошибках: задачи из партий, где ошибся пользователь, проверка ответа и
 * простое интервальное повторение. Чистые функции; конструктор Chess передаётся снаружи. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(
    isNode ? require('./pgn.js') : root.ChessLib,
    isNode ? require('./annotations.js') : root.ChessAnnotations,
    isNode ? require('./engineeval.js') : root.ChessEval,
  );
  if (isNode) module.exports = api;
  else root.ChessPuzzles = api;
})(typeof self !== 'undefined' ? self : this, function (L, N, V) {
  'use strict';

  const DAY = 86400000;
  const INTERVAL_DAYS = [1, 3, 7, 21];
  const ACCEPT_CP = 50; // ход принимается, если не хуже лучшего более чем на ~0.5 пешки
  const BAD = V.BAD_CLASSES;

  const puzzleId = (gameId, ply) => gameId + ':' + ply;

  /** Фаза партии по позиции: дебют (до 10-го хода, пока много материала), эндшпиль (мало тяжёлых фигур), иначе миттельшпиль. */
  function phaseOf(fen, ply) {
    const board = String(fen || '').split(/\s+/)[0] || '';
    const val = { q: 9, r: 5, b: 3, n: 3 };
    let m = 0;
    for (const ch of board.toLowerCase()) if (val[ch]) m += val[ch];
    if (m <= 24) return 'endgame';
    return ply <= 20 ? 'opening' : 'middlegame';
  }

  const uciOf = (mv) => mv.from + mv.to + (mv.promotion || '');

  const SAN_IN_TEXT = '(?:O-O-O|O-O|[KQRBN][a-h]?[1-8]?x?[a-h][1-8]|[a-h](?:x[a-h])?[1-8](?:=[QRBN])?)';

  /** Ходы, которые ИИ рекомендует вместо сыгранного: поле best_move / line[0] и ходы с номером этого хода в тексте комментария
   * ("26.Bd4"). Только легальные в позиции fen и не сыгранные в партии. -> [{san, uci}] без повторов. */
  function aiMovesOf(Chess, fen, side, ply, ann, playedUci) {
    const out = [];
    const add = (san) => {
      let mv = null;
      try { mv = new Chess(fen).move(String(san).trim().replace(/[+#!?]+$/g, '')); } catch (_) { mv = null; }
      if (!mv) return;
      const uci = uciOf(mv);
      if (uci !== playedUci && !out.some((x) => x.uci === uci)) out.push({ san: mv.san, uci });
    };
    if (ann.best_move) add(ann.best_move); else if (ann.line && ann.line[0]) add(ann.line[0]);
    const no = Math.ceil(ply / 2);
    const re = new RegExp('(?<![\\p{L}\\p{N}.])' + no + '(\\.\\.\\.|…|\\.)\\s?(' + SAN_IN_TEXT + ')', 'gu');
    for (const m of String(ann.comment || '').matchAll(re)) if ((m[1] !== '.') === (side === 'black')) add(m[2]);
    return out;
  }

  /** Оценка с точки зрения стороны side (для показа игроку). */
  function scoreFor(score, side) {
    if (!score) return score;
    if (side !== 'black') return score;
    return { cp: score.cp != null ? -score.cp : null, mate: score.mate ? -score.mate : score.mate, won: score.won ? (score.won === 'white' ? 'black' : 'white') : score.won };
  }

  /** Уточнение решения по более глубокому поиску позиции задачи. res — результат engine.analyze(fen, {multipv: 3}) (lines с pv и оценками белых).
   * Старое решение остаётся, если оно лучшее или не хуже новой первой линии больше чем на tol. -> {changed, solutionUci, solutionSan, line, score, bestCp} | null. */
  function refineSolution(Chess, puzzle, res, tol) {
    if (!res || !res.lines || !res.lines.length) return null;
    tol = tol == null ? ACCEPT_CP : tol;
    const cpOf = (l) => V.cpEquiv(l.score, puzzle.side);
    const top = res.lines[0];
    const old = res.lines.find((l) => l.pv[0] === puzzle.solutionUci);
    const pick = old && cpOf(top) - cpOf(old) <= tol ? old : top;
    if (!pick.pv.length) return null;
    const changed = pick.pv[0] !== puzzle.solutionUci;
    const sans = EN_uciToSan(Chess, puzzle.fen, pick.pv.slice(0, 6));
    if (!sans.length) return null;
    return { changed, solutionUci: pick.pv[0], solutionSan: sans[0], line: sans, score: pick.score, bestCp: cpOf(pick) };
  }

  function EN_uciToSan(Chess, fen, ucis) {
    const out = [];
    let g;
    try { g = new Chess(fen); } catch (_) { return out; }
    for (const u of ucis) {
      let mv = null;
      try { mv = g.move({ from: u.slice(0, 2), to: u.slice(2, 4), promotion: u[4] || undefined }); } catch (_) { mv = null; }
      if (!mv) break;
      out.push(mv.san);
    }
    return out;
  }

  /** Все задачи по списку партий. games — записи; username — ник (для цвета). */
  function buildPuzzles(games, Chess, username) {
    const out = [];
    for (const game of games || []) {
      const sans = game.moves || [];
      if (sans.length < 2) continue;
      const { color } = L.userPerspective(game, username);
      if (color !== 'white' && color !== 'black') continue;
      const hdr = L.parseHeaders(game.pgn || '');
      const startFen = hdr.FEN && hdr.SetUp === '1' ? hdr.FEN : undefined;
      const rp = N.replayGame(Chess, sans, startFen);
      const first = V.firstColorOf(game);
      const useEngine = V.hasEngine(game);
      const cl = useEngine ? V.classifyGame(game.engine.evals, rp.sans, first) : null;
      let ai = null;
      if (!useEngine) {
        const list = (game.analyses || []).filter((a) => N.isStructured(a));
        const a = list[list.length - 1];
        if (a) { ai = new Map(); for (const m of a.data.moves || []) if (!m.invalid && !ai.has(m.ply)) ai.set(m.ply, m); }
      }
      const date = game.endTime || (game.updatedAt ? Math.floor(game.updatedAt / 1000) : 0);
      const opponent = color === 'white' ? game.black : game.white;
      for (let ply = 1; ply <= rp.moves.length; ply++) {
        if (V.colorOfPly(ply, first) !== color) continue;
        const fen = rp.fens[ply - 1];
        const played = rp.moves[ply - 1];
        let p = null;
        if (useEngine) {
          const c = cl[ply];
          if (!c || !BAD.includes(c.cls) || !c.bestUci || !c.bestSan) continue;
          p = { source: 'engine', cls: c.cls, loss: Math.round(c.loss), solutionSan: c.bestSan, solutionUci: c.bestUci, line: (c.pvSan || []).slice(0, 6), bestCp: V.cpEquiv(c.before, color), comment: '',
            evalBefore: c.before && { cp: c.before.cp, mate: c.before.mate, won: c.before.won }, evalAfter: c.after && { cp: c.after.cp, mate: c.after.mate, won: c.after.won }, engineDepth: (game.engine && game.engine.depth) || 0 };
        } else if (ai) {
          const a = ai.get(ply);
          if (!a || !BAD.includes(a.classification)) continue;
          const cand = a.best_move || (a.line && a.line[0]);
          if (!cand) continue;
          const pl = N.playLine(Chess, fen, a.line && a.line.length && a.line[0] === cand ? a.line : [cand]);
          if (!pl.moves.length) continue;
          p = { source: 'ai', cls: a.classification, loss: null, solutionSan: pl.sans[0], solutionUci: uciOf(pl.moves[0]), line: pl.sans.slice(0, 6), bestCp: null, comment: a.comment || '' };
        }
        if (!p || V.sanKey(p.solutionSan) === V.sanKey(played.san)) continue;
        out.push(Object.assign(p, {
          id: puzzleId(game.id, ply), gameId: game.id, ply, fen, side: color, playedSan: played.san, playedUci: uciOf(played),
          phase: phaseOf(fen, ply), opponent: opponent || '', date, moveNo: Math.ceil(ply / 2),
        }));
      }
      // Комментарий ИИ к ходу — для любых задач партии (если разбор есть).
      const sa = (game.analyses || []).filter((a) => N.isStructured(a)).pop();
      if (sa) {
        const byPly = new Map();
        for (const m of sa.data.moves || []) if (!m.invalid && !byPly.has(m.ply)) byPly.set(m.ply, m);
        const ver = (sa.verify && sa.verify.items) || {};
        for (const p of out) {
          if (p.gameId !== game.id || !byPly.has(p.ply)) continue;
          const a = byPly.get(p.ply);
          if (!p.comment) p.comment = a.comment || '';
          p.aiMoves = aiMovesOf(Chess, p.fen, p.side, p.ply, a, p.playedUci);
          const v = ver[p.ply];
          if (v && v.aiMove) p.aiVerify = { aiMove: v.aiMove, aiCp: v.aiCp, bestCp: v.bestCp };
        }
      }
    }
    return out;
  }

  /** Принимается ли ход. afterScore — оценка движка позиции ПОСЛЕ хода игрока (белых; можно null).
   * -> {ok, exact}. Без оценки или без данных движка — только точное совпадение. */
  function acceptMove(puzzle, uci, afterScore) {
    if (uci === puzzle.solutionUci) return { ok: true, exact: true };
    if (puzzle.source === 'engine' && afterScore && puzzle.bestCp != null) {
      const cp = V.cpEquiv(afterScore, puzzle.side);
      if (cp >= puzzle.bestCp - ACCEPT_CP) return { ok: true, exact: false };
    }
    return { ok: false, exact: false };
  }

  // ---------- Интервальное повторение ----------
  /** Состояние задачи после ответа. prev: {attempts, solved, lastSeen, streak, due} | undefined. */
  function nextState(prev, correct, now) {
    const p = prev || { attempts: 0, solved: 0, lastSeen: 0, streak: 0, due: 0 };
    const streak = correct ? p.streak + 1 : 0;
    return {
      attempts: p.attempts + 1,
      solved: p.solved + (correct ? 1 : 0),
      lastSeen: now,
      streak,
      due: correct ? now + INTERVAL_DAYS[Math.min(streak, INTERVAL_DAYS.length) - 1] * DAY : now,
    };
  }

  const isDue = (st, now) => !!(st && st.attempts > 0 && st.due <= now);

  /** Фильтры и порядок. o: {gameId, cls, phase, order: 'random'|'newest', mode: 'all'|'due', now, rng}. */
  function selectPuzzles(puzzles, training, o) {
    o = o || {};
    const now = o.now != null ? o.now : Date.now();
    const tr = training || {};
    let list = (puzzles || []).filter((p) =>
      (!o.gameId || p.gameId === o.gameId) && (!o.cls || p.cls === o.cls) && (!o.phase || p.phase === o.phase) &&
      (o.mode !== 'due' || isDue(tr[p.id], now)));
    if (o.order === 'newest') list = list.slice().sort((a, b) => (b.date - a.date) || (a.gameId < b.gameId ? 1 : a.gameId > b.gameId ? -1 : 0) || (a.ply - b.ply));
    else { // Fisher–Yates
      list = list.slice();
      const rng = o.rng || Math.random;
      for (let i = list.length - 1; i > 0; i--) { const j = Math.floor(rng() * (i + 1)); [list[i], list[j]] = [list[j], list[i]]; }
    }
    return list;
  }

  const dueCount = (puzzles, training, now) => (puzzles || []).filter((p) => isDue((training || {})[p.id], now != null ? now : Date.now())).length;

  return { INTERVAL_DAYS, ACCEPT_CP, aiMovesOf, scoreFor, refineSolution, puzzleId, phaseOf, buildPuzzles, acceptMove, nextState, isDue, selectPuzzles, dueCount };
});
