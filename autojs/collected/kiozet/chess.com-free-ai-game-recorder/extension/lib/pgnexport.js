/* Экспорт PGN с разбором: заголовки партии + [Annotator], NAG по классификации, комментарии ИИ,
 * оценки движка [%eval], часы [%clk], варианты из линий ИИ и PV движка, резюме перед первым ходом.
 * Результат читается lichess (Study → Import PGN), chess.js и нашим pgn.js. Чистые функции. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(
    isNode ? require('./pgn.js') : root.ChessLib,
    isNode ? require('./annotations.js') : root.ChessAnnotations,
    isNode ? require('./engineeval.js') : root.ChessEval,
    isNode ? require('./clock.js') : root.ChessClock,
  );
  if (isNode) module.exports = api;
  else root.ChessPgnExport = api;
})(typeof self !== 'undefined' ? self : this, function (L, N, V, CK) {
  'use strict';

  const ANNOTATOR = 'Chess Recorder';
  // Классификация -> NAG: $1 «!», $2 «?», $3 «!!», $4 «??», $6 «?!». best/good/book без NAG; $5 («!?») не используется.
  const NAG = { brilliant: 3, great: 1, inaccuracy: 6, mistake: 2, blunder: 4, missed_win: 2 };
  const TXT = {
    ru: { best: (s) => `Лучше было ${s}.`, missed: 'Упущена победа.', opening: 'Дебют', acc: 'Точность' },
    en: { best: (s) => `Best was ${s}.`, missed: 'Missed win.', opening: 'Opening', acc: 'Accuracy' },
  };

  /** Markdown -> простой текст для комментария PGN: без разметки, без фигурных скобок и переводов строк. */
  function plain(md) {
    return String(md == null ? '' : md)
      .replace(/```[\s\S]*?```/g, ' ')
      .replace(/`([^`]*)`/g, '$1')
      .replace(/\[([^\]]*)\]\([^)]*\)/g, '$1')
      .replace(/^\s{0,3}#{1,6}\s+/gm, '')
      .replace(/^\s*[-*+]\s+/gm, '; ')
      .replace(/^\s*\d+[.)]\s+/gm, '; ')
      .replace(/^\s*>\s?/gm, '')
      .replace(/(\*\*|__)(.+?)\1/g, '$2')
      .replace(/(^|[^\w*])[*_]([^*_\n]+)[*_](?![\w])/g, '$1$2')
      .replace(/[{}]/g, (c) => (c === '{' ? '(' : ')'))
      .replace(/\s+/g, ' ')
      .replace(/^;\s*/, '')
      .trim();
  }

  const pad = (n) => String(n).padStart(2, '0');
  /** секунды -> "h:mm:ss" или "h:mm:ss.f" (формат [%clk]). */
  function fmtClk(sec) {
    const x = Math.max(0, sec);
    const tenths = Math.round(x * 10);
    const whole = Math.floor(tenths / 10), f = tenths % 10;
    return `${Math.floor(whole / 3600)}:${pad(Math.floor((whole % 3600) / 60))}:${pad(whole % 60)}${f ? '.' + f : ''}`;
  }

  /** Оценка (с точки зрения белых) -> "0.34" / "#3" / "#-2"; null для позиции мата и неизвестного. */
  function fmtEval(e) {
    if (!e) return null;
    if (e.mate != null) return e.mate === 0 ? null : '#' + e.mate;
    if (e.cp == null) return null;
    return (Math.max(-9999, Math.min(9999, e.cp)) / 100).toFixed(2);
  }

  const esc = (s) => String(s == null || s === '' ? '?' : s).replace(/\\/g, '\\\\').replace(/"/g, '\\"');

  function headersFor(game) {
    const base = L.parseHeaders(L.buildPgn(game));
    const out = {};
    for (const k of ['Event', 'Site', 'Date', 'White', 'Black', 'Result']) out[k] = base[k] != null ? base[k] : '?';
    for (const [k, v] of Object.entries(base)) out[k] = v;
    out.Annotator = ANNOTATOR;
    return out;
  }

  /** Нумерация полуходов с учётом стартовой позиции: {num, white}. */
  function plyInfo(first, startNum, ply) {
    if (first === 'white') return { num: startNum + Math.floor((ply - 1) / 2), white: ply % 2 === 1 };
    return { num: startNum + Math.floor(ply / 2), white: ply % 2 === 0 };
  }

  /** Токены варианта, начинающегося с полухода startPly (позиция перед ним). */
  function variationTokens(first, startNum, startPly, sans) {
    const out = [];
    sans.forEach((s, i) => {
      const inf = plyInfo(first, startNum, startPly + i);
      out.push(inf.white ? `${inf.num}. ${s}` : (i === 0 ? `${inf.num}... ${s}` : s));
    });
    return out.join(' ');
  }

  function latestStructured(game, index) {
    const list = game.analyses || [];
    if (Number.isInteger(index) && list[index] && N.isStructured(list[index])) return list[index];
    for (let i = list.length - 1; i >= 0; i--) if (N.isStructured(list[i])) return list[i];
    return null;
  }

  /** PGN с разбором одной партии.
   * opts: {lang ('ru'|'en'), username, analysisIndex, ai (true), engine (true), clock (true), time (false: [%emt]), variations (true), aiComments ('all'|'notable'), summary (true)} */
  function buildAnnotatedPgn(game, opts) {
    opts = Object.assign({ lang: 'en', ai: true, engine: true, clock: true, time: false, variations: true, aiComments: 'all', summary: true }, opts || {});
    const P = TXT[opts.lang === 'ru' ? 'ru' : 'en'];
    const hdr = headersFor(game);
    const sans = game.moves || [];
    const first = V.firstColorOf(game);
    const fenParts = hdr.FEN && hdr.SetUp === '1' ? String(hdr.FEN).split(/\s+/) : null;
    const startNum = fenParts ? (parseInt(fenParts[5], 10) || 1) : 1;
    const rec = opts.ai ? latestStructured(game, opts.analysisIndex) : null;
    const data = rec ? rec.data : null;
    const byPly = new Map();
    if (data) for (const m of data.moves || []) if (!m.invalid && !byPly.has(m.ply)) byPly.set(m.ply, m);
    const hasEng = opts.engine && V.hasEngine(game);
    const cl = hasEng ? V.classifyGame(game.engine.evals, sans, first) : null;
    const evalBy = new Map();
    if (hasEng) for (const e of game.engine.evals) evalBy.set(e.ply, e);
    const ti = CK.timeInfo(game);

    const tokens = [];
    if (opts.summary && data) {
      const parts = [];
      if (data.summary) parts.push(plain(data.summary));
      if (data.opening && data.opening.name) parts.push(`${P.opening}: ${data.opening.name}${data.opening.eco ? ` (${data.opening.eco})` : ''}.`);
      const txt = parts.filter(Boolean).join(' ');
      if (txt) tokens.push('{' + txt + '}');
    }
    let needNum = true; // после комментария / варианта / в начале у чёрных нужен «N...»
    for (let ply = 1; ply <= sans.length; ply++) {
      const san = sans[ply - 1];
      const inf = plyInfo(first, startNum, ply);
      tokens.push(inf.white ? `${inf.num}. ${san}` : (needNum ? `${inf.num}... ${san}` : san));
      needNum = false;
      const a = byPly.get(ply) || null;
      const c = cl && cl[ply] ? cl[ply] : null;
      // главная пометка: ошибка по движку, иначе ошибка/находка ИИ
      const cls = V.errorClassOf(c && c.cls, a && a.classification) || (a && NAG[a.classification] ? a.classification : '');
      if (NAG[cls]) tokens.push('$' + NAG[cls]);
      // комментарий
      const cparts = [];
      if (hasEng && evalBy.has(ply)) { const ev = fmtEval(evalBy.get(ply)); if (ev) cparts.push(`[%eval ${ev}]`); }
      if (opts.clock && ti.has && ti.clocks[ply - 1] != null) cparts.push(`[%clk ${fmtClk(ti.clocks[ply - 1])}]`);
      if (opts.time && ti.has && ti.spent[ply - 1] != null) cparts.push(`[%emt ${fmtClk(ti.spent[ply - 1])}]`);
      const words = [];
      if (a && a.comment && (opts.aiComments === 'all' || ['brilliant', 'great', 'inaccuracy', 'mistake', 'blunder', 'missed_win'].includes(a.classification))) words.push(plain(a.comment));
      if (c && V.ERROR_CLASSES.includes(c.cls) && !c.best) {
        if (c.missedMate || c.cls === 'missed_win') words.push(P.missed);
        if (c.bestSan) words.push(P.best(c.bestSan));
      }
      const body = cparts.concat(words.filter(Boolean)).join(' ').trim();
      if (body) { tokens.push('{' + body + '}'); needNum = true; }
      // варианты: линия ИИ и PV движка (от позиции перед ходом)
      if (opts.variations) {
        const seen = new Set([V.sanKey(san)]);
        const addVar = (line) => {
          if (!line || !line.length || seen.has(V.sanKey(line[0]))) return;
          seen.add(V.sanKey(line[0]));
          tokens.push('(' + variationTokens(first, startNum, ply, line) + ')');
          needNum = true;
        };
        if (a && !a.invalid && !a.best_move_invalid) addVar(a.line && a.line.length ? a.line : (a.best_move ? [a.best_move] : null));
        if (c && V.ERROR_CLASSES.includes(c.cls) && !c.best && c.pvSan && c.pvSan.length) addVar(c.pvSan);
      }
    }
    tokens.push(hdr.Result && hdr.Result !== '?' ? hdr.Result : '*');
    // строки до ~80 символов; комментарии и варианты не режутся внутри
    const lines = [];
    let cur = '';
    for (const tk of tokens) {
      if (cur && cur.length + 1 + tk.length > 80) { lines.push(cur); cur = tk; } else cur = cur ? cur + ' ' + tk : tk;
    }
    if (cur) lines.push(cur);
    const head = Object.entries(hdr).map(([k, v]) => `[${k} "${esc(v)}"]`).join('\n');
    return `${head}\n\n${lines.join('\n')}\n`;
  }

  /** Несколько партий в одном файле. */
  function buildAnnotatedPgnMany(games, opts) {
    return (games || []).map((g) => buildAnnotatedPgn(g, opts).trim()).join('\n\n') + '\n';
  }

  /** Есть ли что аннотировать (разбор ИИ или оценки движка). */
  const hasAnnotations = (g) => !!(g && (V.hasEngine(g) || latestStructured(g)));

  return { ANNOTATOR, NAG, plain, fmtClk, fmtEval, buildAnnotatedPgn, buildAnnotatedPgnMany, hasAnnotations, variationTokens };
});
