/* Ссылки на ходы в тексте ИИ: поиск "12...Nxe4!", "41...Rg6+ 42.Kxh7 Ng5+", "на 7-м ходу" и сопоставление с партией.
 * Чистые функции; Chess (vendor/chess.js, ESM) передаётся параметром. Работает на странице и в Node.
 *
 * Результат поиска: массив ссылок {start, end, text, kind, ply, ...}, отсортированный по позиции:
 *  - kind 'game': ход есть в партии (ply — полуход);
 *  - kind 'var':  ход не сыгран в партии; variation = {startPly, startFen, sans[]} — линия от позиции после startPly
 *                 полуходов, step = номер хода этой ссылки в линии (1..sans.length);
 *  - kind 'none': похоже на ход, но он нелегален/не найден (ссылки нет).
 * Ссылки по словам ("на 7-м ходу", "move 7") — kind 'game' с plain: true. */
(function (root, factory) {
  const api = factory();
  if (typeof module === 'object' && module.exports) module.exports = api;
  else root.MoveRefs = api;
})(typeof self !== 'undefined' ? self : this, function () {
  'use strict';

  const START_FEN = 'rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1';

  // Ход в SAN: рокировка | фигура (латиница или русские Кр/Ф/Л/С/К) | пешка. Знаки !?+# — отдельно.
  const SAN = '(?:O-O-O|O-O|0-0-0|0-0|(?:Кр|[KQRBNКФЛС])[a-h]?[1-8]?[x×]?[a-h][1-8]|[a-h](?:[x×][a-h])?[1-8](?:=[QRBNФЛСК])?)';
  const SUFFIX = '(?:\\+\\+|[+#])?(?:!!|\\?\\?|!\\?|\\?!|[!?])?';
  const RIGHT = '(?![\\p{L}\\p{N}])';
  const NUMBERED = new RegExp('(?<![\\p{L}\\p{N}.,])(\\d{1,3})(\\.\\.\\.|…|\\.)[ \\t\\u00a0]?(' + SAN + SUFFIX + ')' + RIGHT, 'gu');
  const CONT = new RegExp('[ \\t\\u00a0]+(' + SAN + SUFFIX + ')' + RIGHT, 'uy');

  // Что может стоять между двумя ходами одной линии: знаки препинания, "...", markdown-звёздочки и связки
  // ("8.Nf3: если 8...Bg4, то 9.Be2", "(22...Kc7 23.Nxh8)", "26.hxg3 ... 26...Rxh8"). Конец предложения линию рвёт.
  const GAP_OK = /^(?:[ \t\u00a0,:;()\[\]\-–—*_]|\.\.\.|…|(?:если|то|или|и|а|на|с|после|затем|потом|тогда|есть|then|if|and|or|after|on|with)(?![\p{L}\p{N}]))*$/iu;

  const PIECE_RU = { К: 'N', Ф: 'Q', Л: 'R', С: 'B' };
  /** SAN из текста -> английский SAN без знаков !?+#. */
  function normSan(raw) {
    let s = String(raw).replace(/[+#!?]+$/g, '').replace(/×/g, 'x');
    if (/^Кр/.test(s)) s = 'K' + s.slice(2);
    else if (PIECE_RU[s[0]]) s = PIECE_RU[s[0]] + s.slice(1);
    s = s.replace(/=([ФЛСК])/, (_, c) => '=' + PIECE_RU[c]);
    return s.replace(/0/g, 'O');
  }
  const sanKey = (s) => String(s == null ? '' : s).replace(/[+#!?]+$/g, '').replace(/0/g, 'O');

  // ---------- предложения ----------
  // Граница: перевод строки или конец предложения + пробел + заглавная/цифра/скобка. Не режем после "7." (номер хода)
  // и после "!"/"?" перед следующим пронумерованным ходом ("20...Nxd3! 21.Re3" — одна цепочка).
  const SENT_BREAK = /\n+|(?:(?<=[.…][)"»*_]*)(?<!(?:^|[^\p{L}\p{N}.])\d{1,3}\.)|(?<=[!?][)"»*_]*)(?![ \t]*\d{1,3}(?:\.\.\.|…|\.)[ \t]?[KQRBNOa-hКФЛС0]))\s+(?=[\p{Lu}\d(«"*_#\-–—•])/gu;

  /** Делит текст на предложения: [{start, end, text}] (пустые отбрасываются). */
  function splitSentences(text) {
    const s = String(text == null ? '' : text);
    const out = [];
    let pos = 0;
    const push = (a, b) => {
      const raw = s.slice(a, b);
      const lead = raw.length - raw.replace(/^[\s\-*•#>]+/, '').length;
      const txt = raw.slice(lead).trimEnd();
      if (txt) out.push({ start: a + lead, end: a + lead + txt.length, text: txt });
    };
    SENT_BREAK.lastIndex = 0;
    let m;
    while ((m = SENT_BREAK.exec(s))) {
      if (!m[0].length) { SENT_BREAK.lastIndex++; continue; }
      push(pos, m.index);
      pos = m.index + m[0].length;
    }
    push(pos, s.length);
    return out;
  }

  // ---------- слова: "на 7-м ходу", "ход 25", "move 7" ----------
  const WORD_PATTERNS = [
    /(?<![\p{L}\p{N}])(?:на\s+|в\s+|к\s+)?(\d{1,3})(?:-?(?:му|м|й|го|ом|ый))?\s+ход(?:у|е|а|ом|ы|ах|ам)?(?![\p{L}\p{N}])/giu,
    // "на 8-м и 9-м ходах": ссылка на первое число списка
    /(?<![\p{L}\p{N}])(\d{1,3})-?(?:м|й|го)(?=\s+(?:и|или|,)\s+\d{1,3}-?(?:м|й|го)\s+ход)/giu,
    /(?<![\p{L}\p{N}])ход(?:у|е|а|ом|ы)?\s+(?:№\s*)?(\d{1,3})(?![\p{L}\p{N}]|\.\d)/giu,
    /(?<![\p{L}\p{N}])(?:on\s+|at\s+|in\s+)?moves?\s+(?:no\.?\s*|#\s*)?(\d{1,3})(?![\p{L}\p{N}]|\.\d)/giu,
    /(?<![\p{L}\p{N}])(\d{1,3})(?:st|nd|rd|th)\s+move(?![\p{L}])/giu,
  ];
  const YOU_RE = /(?<![\p{L}])(?:ты|тебе|тебя|тобой|твой|твоя|твоё|твое|твои|твоих|твоим|твоему|you|your|yours)(?![\p{L}])/iu;
  const BLACK_RE = /чёрн|черн|(?<![\p{L}])black(?![\p{L}])/iu;
  const WHITE_RE = /(?<![\p{L}])бел(?:ые|ых|ым|ыми|ыe|ое)(?![\p{L}])|(?<![\p{L}])white(?![\p{L}])/iu;

  // ---------- сам поиск ----------
  /** Позиции после каждого полухода (fens[0] — начальная). Останавливается на первом нелегальном ходе. */
  function replayFens(Chess, sans, startFen) {
    const out = [];
    let g;
    try { g = startFen ? new Chess(startFen) : new Chess(); } catch (_) { return out; }
    out.push(g.fen());
    for (const s of sans || []) {
      let mv = null;
      try { mv = g.move(s); } catch (_) { mv = null; }
      if (!mv) break;
      out.push(g.fen());
    }
    return out;
  }

  function tryMove(Chess, fen, san) {
    try { const g = new Chess(fen); return g.move(san) || null; } catch (_) { return null; }
  }

  function tokenizeRuns(text) {
    const runs = [];
    let cur = null, pos = 0;
    for (;;) {
      if (cur) {
        CONT.lastIndex = cur.end;
        const c = CONT.exec(text);
        if (c) {
          const lead = c[0].length - c[1].length;
          cur.tokens.push({ start: c.index + lead, end: c.index + c[0].length, text: c[1], san: normSan(c[1]), numbered: false, ply: cur.lastPly + 1 });
          cur.end = c.index + c[0].length; cur.lastPly++; pos = cur.end;
          continue;
        }
      }
      NUMBERED.lastIndex = pos;
      const m = NUMBERED.exec(text);
      if (!m) break;
      const black = m[2] !== '.';
      const ply = (parseInt(m[1], 10) - 1) * 2 + (black ? 2 : 1);
      const tok = { start: m.index, end: m.index + m[0].length, text: m[0], san: normSan(m[3]), numbered: true, ply, black };
      if (cur && ply === cur.lastPly + 1 && GAP_OK.test(text.slice(cur.end, m.index))) cur.tokens.push(tok);
      else { cur = { tokens: [tok] }; runs.push(cur); }
      cur.end = tok.end; cur.lastPly = ply; pos = tok.end;
    }
    return runs;
  }

  function resolveRun(run, ctx) {
    const { sans, fens, Chess } = ctx;
    const toks = run.tokens;
    let follows = true;
    for (let i = 0; i < toks.length; i++) {
      const t = toks[i];
      if (follows && t.ply >= 1 && t.ply <= sans.length) {
        let same = sanKey(sans[t.ply - 1]) === sanKey(t.san);
        if (!same && fens[t.ply - 1]) { // "Nd2" вместо "Nbd2" и т. п. — тот же ход
          const mv = tryMove(Chess, fens[t.ply - 1], t.san);
          same = !!mv && sanKey(mv.san) === sanKey(sans[t.ply - 1]);
        }
        if (same) { t.kind = 'game'; continue; }
      }
      follows = false;
      const startPly = t.ply - 1;
      const fen = fens[startPly];
      const want = t.ply % 2 === 1 ? 'w' : 'b';
      if (!fen || fen.split(' ')[1] !== want) { for (let j = i; j < toks.length; j++) toks[j].kind = 'none'; break; }
      let g;
      try { g = new Chess(fen); } catch (_) { g = null; }
      const lineSans = [];
      let j = i;
      for (; g && j < toks.length; j++) {
        let mv = null;
        try { mv = g.move(toks[j].san); } catch (_) { mv = null; }
        if (!mv) break;
        lineSans.push(mv.san);
        toks[j].kind = 'var'; toks[j].step = lineSans.length;
      }
      const variation = { startPly, startFen: fen, sans: lineSans };
      for (let k = i; k < j; k++) toks[k].variation = variation;
      for (let k = j; k < toks.length; k++) toks[k].kind = 'none';
      break;
    }
  }

  /** Создаёт функцию text -> ссылки для данной партии. opts: {userColor: 'white'|'black'|null, startFen}. */
  function makeRefFinder(gameSans, Chess, opts) {
    opts = opts || {};
    const sans = (gameSans || []).slice();
    const fens = replayFens(Chess, sans, opts.startFen);
    const ctx = { sans, fens, Chess };
    const maxMove = Math.ceil(sans.length / 2);

    return function find(text) {
      text = String(text == null ? '' : text);
      const refs = [];
      for (const run of tokenizeRuns(text)) {
        resolveRun(run, ctx);
        for (const t of run.tokens) {
          const r = { start: t.start, end: t.end, text: text.slice(t.start, t.end), kind: t.kind, ply: t.ply };
          if (t.kind === 'var') { r.variation = t.variation; r.step = t.step; }
          refs.push(r);
        }
      }
      // слова
      const sents = splitSentences(text);
      const overlaps = (a, b) => refs.some((r) => a < r.end && b > r.start);
      for (const re of WORD_PATTERNS) {
        re.lastIndex = 0;
        let m;
        while ((m = re.exec(text))) {
          const start = m.index, end = start + m[0].length;
          const no = parseInt(m[1], 10);
          if (!no || no > maxMove || overlaps(start, end)) continue;
          const sent = (sents.find((s) => start >= s.start && start < s.end + 1) || { text }).text;
          let black = false;
          const hasB = BLACK_RE.test(sent), hasW = WHITE_RE.test(sent);
          if (hasB !== hasW) black = hasB;
          else if (YOU_RE.test(sent) && opts.userColor) black = opts.userColor === 'black';
          let ply = no * 2 - (black ? 0 : 1);
          if (ply > sans.length) ply = no * 2 - 1;
          refs.push({ start, end, text: m[0], kind: 'game', ply, plain: true });
        }
      }
      refs.sort((a, b) => a.start - b.start);
      return refs;
    };
  }

  function findMoveRefs(text, gameSans, Chess, opts) {
    return makeRefFinder(gameSans, Chess, opts)(text);
  }

  // ---------- HTML ----------
  function esc(s) {
    return String(s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;').replace(/'/g, '&#39;');
  }

  /** Безопасный HTML для одной ссылки. labels: {game, var, bad} — подсказки (tooltip). */
  function refHtml(r, labels) {
    const L = labels || {};
    const txt = esc(r.text);
    if (r.kind === 'game') return `<button type="button" class="mvref" data-kind="game" data-ply="${r.ply | 0}" title="${esc(L.game || '')}">${txt}</button>`;
    if (r.kind === 'var' && r.variation) {
      const id = r.variation.startPly + '|' + r.variation.sans.join(' ');
      return `<button type="button" class="mvref var" data-kind="var" data-ply="${r.ply | 0}" data-step="${r.step | 0}" data-var-id="${esc(id)}" title="${esc(L.var || '')}">${txt}</button>`;
    }
    return `<span class="mvref bad" title="${esc(L.bad || '')}">${txt}</span>`;
  }

  /** linkRefs для ChessAnalysis.renderMarkdown: text -> [{start, end, html}]. */
  function makeLinker(finder, labels) {
    return (text) => finder(text).map((r) => ({ start: r.start, end: r.end, html: refHtml(r, labels) }));
  }

  /** Разбор data-var-id: "48|Qf7 Kg8" -> {startPly, sans}. */
  function parseVarId(id) {
    const i = String(id || '').indexOf('|');
    if (i < 0) return null;
    const startPly = parseInt(id.slice(0, i), 10);
    const sans = id.slice(i + 1).split(' ').filter(Boolean);
    return Number.isInteger(startPly) && sans.length ? { startPly, sans } : null;
  }

  return { START_FEN, findMoveRefs, makeRefFinder, splitSentences, normSan, refHtml, makeLinker, parseVarId, replayFens };
});
