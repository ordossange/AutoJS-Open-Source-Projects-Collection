/* Структурированные разборы: разбор/валидация JSON-ответов, проверка по chess.js, проигрывание партии.
 * Чистые функции. Конструктор Chess (vendor/chess.js, ESM) передаётся снаружи параметром `Chess`,
 * поэтому файл остаётся обычным скриптом. Работает на странице и в Node. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(isNode ? require('./analysis.js') : root.ChessAnalysis);
  if (isNode) module.exports = api;
  else root.ChessAnnotations = api;
})(typeof self !== 'undefined' ? self : this, function (A) {
  'use strict';

  const START_FEN = 'rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1';
  const SQUARE_RE = /^[a-h][1-8]$/;

  // ---------- JSON из ответа модели ----------
  /** Removes ``` / ```json fences and surrounding text; returns the JSON candidate string. */
  function stripFences(text) {
    let s = String(text == null ? '' : text).trim();
    const m = s.match(/```(?:json|JSON)?\s*\n?([\s\S]*?)```/);
    if (m) s = m[1].trim();
    else s = s.replace(/^```(?:json|JSON)?\s*/, '').replace(/```\s*$/, '').trim();
    if (!/^[{[]/.test(s)) {
      const a = s.indexOf('{'), b = s.lastIndexOf('}');
      if (a >= 0 && b > a) s = s.slice(a, b + 1);
    }
    return s;
  }

  /** Parses a (possibly fenced) JSON answer. Throws SyntaxError. */
  function parseJsonText(text) {
    return JSON.parse(stripFences(text));
  }

  // ---------- Мини-валидатор схемы (подмножество JSON Schema, которое мы используем) ----------
  const typeOf = (v) => (v === null ? 'null' : Array.isArray(v) ? 'array' : Number.isInteger(v) ? 'integer' : typeof v);
  const typeOk = (t, v) => (t === 'number' ? typeof v === 'number' : t === 'integer' ? Number.isInteger(v) : typeOf(v) === t);

  /** Returns a list of error strings (empty = conforms). Extra properties are tolerated. */
  function validateShape(schema, value, path) {
    path = path || '$';
    const errs = [];
    const types = [].concat(schema.type || []);
    if (types.length && !types.some((t) => typeOk(t, value))) {
      errs.push(`${path}: expected ${types.join('|')}, got ${typeOf(value)}`);
      return errs;
    }
    if (schema.enum && !schema.enum.includes(value)) errs.push(`${path}: must be one of ${schema.enum.join(', ')}`);
    if (value && typeof value === 'object' && !Array.isArray(value) && schema.properties) {
      for (const k of schema.required || []) if (!(k in value)) errs.push(`${path}.${k}: missing`);
      for (const [k, sub] of Object.entries(schema.properties)) if (k in value) errs.push(...validateShape(sub, value[k], `${path}.${k}`));
    } else if (Array.isArray(value) && schema.items) {
      value.forEach((v, i) => errs.push(...validateShape(schema.items, v, `${path}[${i}]`)));
    }
    return errs;
  }

  /** Lenient pre-step for pasted answers: missing nullable properties become null, missing arrays []. */
  function fillMissing(schema, value) {
    if (value && typeof value === 'object' && !Array.isArray(value) && schema.properties) {
      for (const [k, sub] of Object.entries(schema.properties)) {
        if (!(k in value)) {
          const types = [].concat(sub.type || []);
          if (types.includes('null')) value[k] = null;
          else if (types.includes('array')) value[k] = [];
        } else fillMissing(sub, value[k]);
      }
    } else if (Array.isArray(value) && schema.items) value.forEach((v) => fillMissing(schema.items, v));
    return value;
  }

  // ---------- chess.js ----------
  const sanKey = (s) => String(s == null ? '' : s).replace(/[+#!?]+$/g, '').replace(/0/g, 'O').replace(/\s+/g, '');

  function tryChess(Chess, fen) {
    try { return fen ? new Chess(fen) : new Chess(); } catch (_) { return null; }
  }

  /** Plays SAN moves from fen. Returns {startFen, fens[0..n], moves[{san,from,to,piece,color,captured,promotion}], sans[], truncatedAt, error}.
   * Stops at the first illegal move (truncatedAt = its index, else -1). error is set if fen is invalid. */
  function playLine(Chess, fen, sans) {
    const g = tryChess(Chess, fen);
    if (!g) return { startFen: fen, fens: [], moves: [], sans: [], truncatedAt: 0, error: 'bad_fen' };
    const out = { startFen: g.fen(), fens: [g.fen()], moves: [], sans: [], truncatedAt: -1, error: '' };
    const list = sans || [];
    for (let i = 0; i < list.length; i++) {
      let mv = null;
      try { mv = g.move(String(list[i]).trim()); } catch (_) { mv = null; }
      if (!mv) { out.truncatedAt = i; break; }
      out.moves.push({ san: mv.san, from: mv.from, to: mv.to, piece: mv.piece, color: mv.color, captured: mv.captured || null, promotion: mv.promotion || null });
      out.sans.push(mv.san);
      out.fens.push(g.fen());
    }
    return out;
  }

  /** Replays the recorded game (optionally from a custom start FEN). */
  function replayGame(Chess, sans, startFen) {
    return playLine(Chess, startFen || START_FEN, sans);
  }

  // ---------- Нормализация разбора ----------
  function nearestPly(moves, ply, san) {
    const key = sanKey(san);
    for (let d = 1; d <= 2; d++) {
      for (const p of [ply - d, ply + d]) if (p >= 1 && p <= moves.length && sanKey(moves[p - 1]) === key) return p;
    }
    return 0;
  }

  const cleanArrows = (arrows) => (Array.isArray(arrows) ? arrows : []).filter((a) => a && SQUARE_RE.test(a.from) && SQUARE_RE.test(a.to) && a.from !== a.to && A.ARROW_COLORS.includes(a.color));

  /** Validates an already shape-checked analysis against the game. `game` = {moves:[SAN], startFen?}.
   * Returns {data, warnings:[{code, ply}]}; data is a deep copy with flags on annotations:
   * fixed_ply (original ply), invalid, best_move_invalid, line_truncated. line is canonical SAN. */
  function normalizeAnalysis(data, game, Chess) {
    const d = JSON.parse(JSON.stringify(data));
    const sans = game.moves || [];
    const rp = replayGame(Chess, sans, game.startFen);
    const n = rp.moves.length; // plies that replay fine
    const warnings = [];
    const inRange = (p) => Number.isInteger(p) && p >= 1 && p <= sans.length;

    if (d.opening && d.opening.deviation_ply != null && !inRange(d.opening.deviation_ply)) d.opening.deviation_ply = null;
    d.phases = (d.phases || []).filter((p) => inRange(p.from_ply) || inRange(p.to_ply)).map((p) => {
      const a = Math.min(Math.max(p.from_ply, 1), sans.length), b = Math.min(Math.max(p.to_ply, 1), sans.length);
      return Object.assign({}, p, { from_ply: Math.min(a, b), to_ply: Math.max(a, b) });
    });
    d.key_mistakes = (d.key_mistakes || []).filter((x) => inRange(x.ply));
    d.good_moves = (d.good_moves || []).filter((x) => inRange(x.ply));

    d.moves = (d.moves || []).map((m) => {
      const o = Object.assign({}, m);
      const orig = o.ply;
      let ply = o.ply;
      if (!(inRange(ply) && sanKey(sans[ply - 1]) === sanKey(o.san))) {
        const alt = nearestPly(sans, Number.isInteger(ply) ? ply : 0, o.san);
        if (alt) { ply = alt; o.fixed_ply = orig; o.ply = alt; warnings.push({ code: 'plyFixed', ply: alt }); }
        else { o.invalid = true; warnings.push({ code: 'plyInvalid', ply: orig }); }
      }
      o.arrows = cleanArrows(o.arrows);
      if (o.invalid || ply > n) { // нет надёжной позиции — линию проверить нельзя
        if (o.best_move != null || (o.line || []).length) { o.best_move_invalid = true; o.line = []; }
        return o;
      }
      const before = rp.fens[ply - 1];
      let line = Array.isArray(o.line) ? o.line.filter((x) => typeof x === 'string' && x.trim()) : [];
      if (!line.length && o.best_move) line = [o.best_move];
      if (line.length) {
        const pl = playLine(Chess, before, line);
        o.line = pl.sans;
        if (pl.truncatedAt >= 0) {
          o.line_truncated = true;
          warnings.push({ code: 'lineTruncated', ply });
          if (pl.truncatedAt === 0) { o.best_move_invalid = !!o.best_move; }
        }
        if (o.best_move) {
          const bm = playLine(Chess, before, [o.best_move]);
          if (bm.sans.length) o.best_move = bm.sans[0];
          else { o.best_move_invalid = true; warnings.push({ code: 'bestMoveIllegal', ply }); }
        }
      } else o.line = [];
      return o;
    });
    d.moves.sort((a, b) => a.ply - b.ply);
    return { data: d, warnings };
  }

  /** Full pipeline for any answer (string or parsed): parse -> shape -> chess validation.
   * Returns {ok, data?, warnings?, errors?}. */
  function processAnalysisAnswer(answer, game, Chess) {
    let parsed = answer;
    if (typeof answer === 'string') {
      try { parsed = parseJsonText(answer); } catch (e) { return { ok: false, errors: ['JSON: ' + e.message] }; }
    }
    if (!parsed || typeof parsed !== 'object' || Array.isArray(parsed)) return { ok: false, errors: ['$: expected object'] };
    fillMissing(A.ANALYSIS_SCHEMA, parsed);
    // Unknown theme names (hand-pasted answers) are dropped instead of rejecting the whole analysis.
    if (Array.isArray(parsed.moves)) for (const m of parsed.moves) if (m && typeof m === 'object' && Array.isArray(m.themes)) m.themes = [...new Set(m.themes.filter((x) => A.THEMES.includes(x)))];
    const errors = validateShape(A.ANALYSIS_SCHEMA, parsed);
    if (errors.length) return { ok: false, errors };
    const r = normalizeAnalysis(parsed, game, Chess);
    return { ok: true, data: r.data, warnings: r.warnings };
  }

  const isStructured = (a) => !!(a && a.format === 'structured' && a.data);

  /** Markdown for any stored analysis (free text as is; structured -> readable summary). */
  function analysisToMarkdown(a) {
    if (!a) return '';
    if (!isStructured(a)) return a.text || '';
    const d = a.data, out = [];
    out.push(d.summary || '');
    if (d.opening) out.push(`**${d.opening.name}${d.opening.eco ? ` (${d.opening.eco})` : ''}** — ${d.opening.comment}`);
    for (const p of d.phases || []) out.push(`- ${p.phase} (${p.from_ply}–${p.to_ply}): ${p.comment}`);
    for (const m of d.moves || []) out.push(`- ${plyLabel(m.ply, m.san)} [${m.classification}]: ${m.comment}${m.best_move ? ` (${m.best_move})` : ''}`);
    for (const r of d.recommendations || []) out.push(`- ${r}`);
    return out.join('\n\n');
  }

  /** Labels "12...Nc6", "13.Nf3" for SAN moves played from a FEN (numbering from its fullmove counter). */
  function lineLabels(startFen, sans) {
    const f = String(startFen || '').split(/\s+/);
    let white = f[1] !== 'b', num = parseInt(f[5], 10) || 1;
    return (sans || []).map((s, i) => {
      const lbl = white ? `${num}.${s}` : (i === 0 ? `${num}...${s}` : s);
      if (!white) num++;
      white = !white;
      return lbl;
    });
  }

  /** Move label "12...Nxe4" / "12.Nf3" for a ply. */
  const plyLabel = (ply, san) => `${Math.ceil(ply / 2)}${ply % 2 === 1 ? '.' : '...'}${san || ''}`;

  return {
    START_FEN, SQUARE_RE, stripFences, parseJsonText, validateShape, fillMissing, sanKey, playLine, replayGame,
    normalizeAnalysis, processAnalysisAnswer, isStructured, analysisToMarkdown, plyLabel, lineLabels, cleanArrows,
  };
});
