/* Простые тактические детекторы для объяснения решения задачи: связка, двойной удар, нападение на
 * незащищённую фигуру, угроза мата, выигрыш материала по основному варианту. Консервативные чистые функции:
 * позиция берётся из chess.js (конструктор Chess передаётся параметром), геометрия атак — своя. Результат —
 * структурированные факты; тексты строит интерфейс (i18n). */
(function (root, factory) {
  const api = factory();
  if (typeof module === 'object' && module.exports) module.exports = api;
  else root.ChessTactics = api;
})(typeof self !== 'undefined' ? self : this, function () {
  'use strict';

  const VAL = { p: 1, n: 3, b: 3, r: 5, q: 9, k: 0 };
  const FILES = 'abcdefgh';
  const ORTH = [[1, 0], [-1, 0], [0, 1], [0, -1]];
  const DIAG = [[1, 1], [1, -1], [-1, 1], [-1, -1]];
  const KNIGHT = [[1, 2], [2, 1], [-1, 2], [-2, 1], [1, -2], [2, -1], [-1, -2], [-2, -1]];
  const MIN_GAIN = 2; // выигрыш материала в пешках, с которого о нём говорим

  const sqName = (f, r) => FILES[f] + (r + 1);
  const inb = (f, r) => f >= 0 && f < 8 && r >= 0 && r < 8;

  /** Карта клетка -> {type, color} из chess.js. */
  function boardMap(g) {
    const m = {};
    for (const row of g.board()) for (const c of row) if (c) m[c.square] = { type: c.type, color: c.color };
    return m;
  }

  /** Клетки, которые бьёт фигура на sq (включая клетки со своими фигурами — «защита»). Связки не учитываются. */
  function attacksFrom(map, sq) {
    const pc = map[sq];
    if (!pc) return [];
    const f0 = FILES.indexOf(sq[0]), r0 = +sq[1] - 1;
    const out = [];
    const step = (dirs, slide) => {
      for (const [df, dr] of dirs) {
        let f = f0 + df, r = r0 + dr;
        while (inb(f, r)) {
          const s = sqName(f, r);
          out.push(s);
          if (!slide || map[s]) break;
          f += df; r += dr;
        }
      }
    };
    switch (pc.type) {
      case 'p': { const dr = pc.color === 'w' ? 1 : -1; for (const df of [-1, 1]) if (inb(f0 + df, r0 + dr)) out.push(sqName(f0 + df, r0 + dr)); break; }
      case 'n': step(KNIGHT, false); break;
      case 'k': step(ORTH.concat(DIAG), false); break;
      case 'b': step(DIAG, true); break;
      case 'r': step(ORTH, true); break;
      case 'q': step(ORTH.concat(DIAG), true); break;
      default: break;
    }
    return out;
  }

  /** Клетки фигур цвета color, бьющих sq. */
  function attackersOf(map, sq, color) {
    const out = [];
    for (const [s, pc] of Object.entries(map)) if (pc.color === color && attacksFrom(map, s).includes(sq)) out.push(s);
    return out;
  }

  /** Связанные с королём фигуры цвета `victim`: фигура стоит между королём и дальнобойной фигурой противника.
   * -> [{sq, piece, pinnerSq, pinner, kingSq}] */
  function findPins(map, victim) {
    const enemy = victim === 'w' ? 'b' : 'w';
    const kingSq = Object.keys(map).find((s) => map[s].type === 'k' && map[s].color === victim);
    if (!kingSq) return [];
    const kf = FILES.indexOf(kingSq[0]), kr = +kingSq[1] - 1;
    const out = [];
    for (const [dirs, sliders] of [[ORTH, 'rq'], [DIAG, 'bq']]) {
      for (const [df, dr] of dirs) {
        let f = kf + df, r = kr + dr, first = null;
        while (inb(f, r)) {
          const s = sqName(f, r), pc = map[s];
          if (pc) {
            if (!first) { if (pc.color !== victim) break; first = s; } else {
              if (pc.color === enemy && sliders.includes(pc.type)) out.push({ sq: first, piece: map[first].type, pinnerSq: s, pinner: pc.type, kingSq });
              break;
            }
          }
          f += df; r += dr;
        }
      }
    }
    return out.filter((p) => p.piece !== 'k');
  }

  const material = (map, color) => {
    let s = 0;
    for (const pc of Object.values(map)) if (pc.type !== 'k') s += (pc.color === color ? 1 : -1) * VAL[pc.type];
    return s;
  };

  const uciOf = (mv) => mv.from + mv.to + (mv.promotion || '');
  const tryMove = (g, m) => {
    try { return typeof m === 'string' && /^[a-h][1-8][a-h][1-8][qrbn]?$/.test(m) ? g.move({ from: m.slice(0, 2), to: m.slice(2, 4), promotion: m[4] || undefined }) : g.move(m); } catch (_) { return null; }
  };

  /** Что делает ход `move` (UCI или SAN) в позиции fen. opts: {pv: [ходы, первый — этот ход], mate: n} (mate — число ходов
   * до мата за ходящего, если движок его видит). -> {san, uci, piece, from, to, mover, facts:[...]} или null.
   * Факты: {kind:'pin', sq, piece, pinnerSq, pinner, kingSq, attackers, defenders, byMover}
   *        {kind:'fork', targets:[{sq, piece}], check} · {kind:'hanging', targets:[{sq, piece}]}
   *        {kind:'mate'} · {kind:'mateThreat', n} · {kind:'material', gain} */
  function analyzeMove(Chess, fen, move, opts) {
    opts = opts || {};
    let g;
    try { g = new Chess(fen); } catch (_) { return null; }
    const before = boardMap(g);
    const mover = g.turn(), enemy = mover === 'w' ? 'b' : 'w';
    const mv = tryMove(g, move);
    if (!mv) return null;
    const after = boardMap(g);
    const facts = [];
    const res = { san: mv.san, uci: uciOf(mv), piece: mv.piece, from: mv.from, to: mv.to, mover, facts };
    if (g.isCheckmate()) { facts.push({ kind: 'mate' }); return res; }

    // Связки: фигура противника, на которую давит сам ход (нападает ходившая фигура или она и есть связывающая).
    const hit = attacksFrom(after, mv.to);
    for (const p of findPins(after, enemy)) {
      const byMover = hit.includes(p.sq);
      if (!byMover && p.pinnerSq !== mv.to) continue;
      facts.push({
        kind: 'pin', sq: p.sq, piece: p.piece, pinnerSq: p.pinnerSq, pinner: p.pinner, kingSq: p.kingSq,
        attackers: attackersOf(after, p.sq, mover).length, defenders: attackersOf(after, p.sq, enemy).length, byMover,
      });
    }

    // Двойной удар и нападение на незащищённую фигуру — ходившей фигурой (королём не считаем).
    if (mv.piece !== 'k') {
      const targets = [], loose = [];
      for (const s of hit) {
        const pc = after[s];
        if (!pc || pc.color !== enemy) continue;
        const def = attackersOf(after, s, enemy).length;
        if (pc.type === 'k') { targets.push({ sq: s, piece: 'k' }); continue; }
        if ((pc.type !== 'p' && VAL[pc.type] >= VAL[mv.piece]) || def === 0) targets.push({ sq: s, piece: pc.type });
        if (def === 0 && pc.type !== 'p') loose.push({ sq: s, piece: pc.type });
      }
      targets.sort((a, b) => VAL[b.piece] + (b.piece === 'k' ? 99 : 0) - VAL[a.piece] - (a.piece === 'k' ? 99 : 0));
      if (targets.length >= 2) facts.push({ kind: 'fork', targets, check: targets.some((x) => x.piece === 'k') });
      else if (loose.length) facts.push({ kind: 'hanging', targets: loose });
    }

    if (opts.mate != null && opts.mate > 0) facts.push({ kind: 'mateThreat', n: opts.mate });

    // Материал по основному варианту (берём чётное число полуходов — после ответа противника).
    const pv = (opts.pv || []).slice();
    if (pv.length >= 2) {
      const g2 = new Chess(fen);
      let n = 0;
      for (const m of pv) { if (!tryMove(g2, m)) break; n++; }
      n -= n % 2;
      if (n >= 2) {
        const g3 = new Chess(fen);
        for (let i = 0; i < n; i++) tryMove(g3, pv[i]);
        const gain = material(boardMap(g3), mover) - material(before, mover);
        if (gain >= MIN_GAIN) facts.push({ kind: 'material', gain, plies: n });
      }
    }
    return res;
  }

  return { VAL, attacksFrom, attackersOf, findPins, boardMap, analyzeMove, MIN_GAIN };
});
