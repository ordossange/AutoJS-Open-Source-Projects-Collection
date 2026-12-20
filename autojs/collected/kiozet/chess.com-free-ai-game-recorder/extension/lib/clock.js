/* Время на ход: разбор [%clk h:mm:ss(.f)] из PGN, расчёт затраченного времени с учётом добавления,
 * признак «спешки» на критическом ходе, таблица для промптов ИИ. Чистые функции. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(isNode ? require('./pgn.js') : root.ChessLib);
  if (isNode) module.exports = api;
  else root.ChessClock = api;
})(typeof self !== 'undefined' ? self : this, function (L) {
  'use strict';

  const CLK_RE = /\[%clk\s+(?:(\d+):)?(\d{1,2}):(\d{1,2}(?:\.\d+)?)\s*\]/;

  /** "0:09:55.3" -> 595.3 */
  function parseClockText(txt) {
    const m = String(txt || '').match(CLK_RE);
    if (!m) return null;
    return (m[1] ? +m[1] * 3600 : 0) + +m[2] * 60 + parseFloat(m[3]);
  }

  /** Остаток на часах после каждого полухода: массив (индекс = ply - 1), число секунд или null. Варианты игнорируются. */
  function parseClocks(pgn) {
    let s = String(pgn || '').replace(/\r/g, '');
    s = s.replace(/^\[([A-Za-z0-9_]+)\s+"(?:[^"\\]|\\.)*"\]\s*$/gm, ' ');
    const re = /\{([^}]*)\}|;[^\n]*|\(|\)|\$\d+|[^\s{}();]+/g;
    const clocks = [];
    let depth = 0, m;
    while ((m = re.exec(s))) {
      const tok = m[0];
      if (tok === '(') { depth++; continue; }
      if (tok === ')') { if (depth > 0) depth--; continue; }
      if (depth > 0) continue;
      if (m[1] !== undefined) { // комментарий {...}
        if (clocks.length) { const c = parseClockText(m[1]); if (c != null) clocks[clocks.length - 1] = c; }
        continue;
      }
      if (tok[0] === ';' || tok[0] === '$') continue;
      const t = tok.replace(/^\d+\.+/, '');
      if (!t || /^(1-0|0-1|1\/2-1\/2|\*)$/.test(t)) continue;
      if (L.normalizeSan(t)) clocks.push(null);
    }
    return clocks;
  }

  /** "600" | "180+2" -> {base, inc} (секунды); null для дневных партий ("1/86400") и мусора. */
  function parseTimeControl(tc) {
    const m = String(tc || '').trim().match(/^(\d+)(?:\+(\d+))?$/);
    if (!m || +m[1] <= 0) return null;
    return { base: +m[1], inc: m[2] ? +m[2] : 0 };
  }

  /** Класс партии по контролю времени (как у chess.com: оценка = база + 40·добавление): bullet / blitz / rapid / daily / ''. */
  function timeClassOf(tcStr) {
    if (/^\d+\/\d+$/.test(String(tcStr || '').trim())) return 'daily';
    const t = parseTimeControl(tcStr);
    if (!t) return '';
    const est = t.base + 40 * t.inc;
    return est < 180 ? 'bullet' : est < 600 ? 'blitz' : 'rapid';
  }

  /** Затраченное время по полуходам (секунды или null); стороны различаются по чётности полухода. */
  function timeSpent(clocks, tc) {
    const t = parseTimeControl(tc);
    const last = [t ? t.base : null, t ? t.base : null]; // [первая сторона, вторая]
    const inc = t ? t.inc : 0;
    const out = [];
    for (let i = 0; i < clocks.length; i++) {
      const side = i % 2;
      const c = clocks[i];
      if (c == null || last[side] == null) { out.push(null); last[side] = c; continue; } // без данных — без догадок
      out.push(Math.max(0, +(last[side] - c + inc).toFixed(2)));
      last[side] = c;
    }
    return out;
  }

  /** Всё о времени партии: {has, base, inc, clocks, spent}. */
  function timeInfo(game) {
    const g = game || {};
    const hdr = L.parseHeaders(g.pgn || '');
    const tcStr = g.timeControl || hdr.TimeControl || '';
    const clocks = parseClocks(g.pgn || '');
    const has = clocks.some((c) => c != null);
    const tc = parseTimeControl(tcStr);
    return { has, base: tc ? tc.base : null, inc: tc ? tc.inc : 0, clocks, spent: has ? timeSpent(clocks, tcStr) : [] };
  }

  /** Порог «слишком быстро»: max(3 с, 2% базового времени). */
  const rushThreshold = (base) => Math.max(3, 0.02 * (base || 0));

  /** Спешка на критическом ходе: потрачено меньше порога И это ошибка (mistake / blunder / missed_win). */
  function isRushed(spent, base, cls) {
    return spent != null && ['mistake', 'blunder', 'missed_win'].includes(cls) && spent < rushThreshold(base);
  }

  /** "5.7" | "23" | "1:05" (без единицы). */
  function formatSpent(sec) {
    if (sec == null) return '';
    if (sec < 10) return sec.toFixed(1);
    if (sec < 60) return String(Math.round(sec));
    const m = Math.floor(sec / 60), s = Math.round(sec % 60);
    return m + ':' + String(s === 60 ? 59 : s).padStart(2, '0');
  }

  /** "9:55" | "1:09:55" */
  function formatClock(sec) {
    if (sec == null) return '';
    const t = Math.max(0, Math.round(sec));
    const h = Math.floor(t / 3600), m = Math.floor((t % 3600) / 60), s = t % 60;
    return (h ? `${h}:${String(m).padStart(2, '0')}` : String(m)) + ':' + String(s).padStart(2, '0');
  }

  /** Верхняя граница шкалы столбиков: 90-й перцентиль затраченного времени (не меньше 10 с). */
  function barCap(spent) {
    const v = (spent || []).filter((x) => x != null).sort((a, b) => a - b);
    if (!v.length) return 10;
    return Math.max(10, v[Math.min(v.length - 1, Math.floor(v.length * 0.9))]);
  }

  const HEAD = {
    ru: 'Время на ходы (потрачено, остаток на часах):',
    en: 'Time per move (time spent, clock left):',
  };

  /** Компактная таблица "ply 5: Bc4, 5.7s, 9:39 left". '' если данных о часах нет. */
  function timeTable(game, lang) {
    const ti = timeInfo(game);
    if (!ti.has) return '';
    const ru = lang === 'ru';
    const sans = (game && game.moves) || [];
    const rows = [];
    for (let i = 0; i < ti.clocks.length && i < sans.length; i++) {
      if (ti.clocks[i] == null) continue;
      const sp = ti.spent[i];
      rows.push(`ply ${i + 1}: ${sans[i]}, ${sp != null ? formatSpent(sp) + (ru ? 'с' : 's') : '?'}, ${formatClock(ti.clocks[i])}${ru ? ' осталось' : ' left'}`);
    }
    return rows.length ? HEAD[ru ? 'ru' : 'en'] + '\n' + rows.join('\n') : '';
  }

  return { parseClockText, parseClocks, parseTimeControl, timeClassOf, timeSpent, timeInfo, rushThreshold, isRushed, formatSpent, formatClock, barCap, timeTable };
});
