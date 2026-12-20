/* Общая библиотека: разбор PGN, слияние записей, выгрузка партий из API chess.com.
 * Чистые функции; работает в service worker (importScripts), на страницах (<script>),
 * в content script и в Node (module.exports). */
(function (root, factory) {
  const api = factory();
  if (typeof module === 'object' && module.exports) module.exports = api;
  else root.ChessLib = api;
})(typeof self !== 'undefined' ? self : this, function () {
  'use strict';

  const RESULT_TOKENS = ['1-0', '0-1', '1/2-1/2', '*'];
  const SAN_RE = /^(?:O-O(?:-O)?|[KQRBN]?[a-h]?[1-8]?x?[a-h][1-8](?:=?[QRBN])?)[+#]?$/;

  /** Приводит токен к виду SAN или возвращает null. */
  function normalizeSan(tok) {
    if (!tok) return null;
    let t = String(tok).replace(/\s+/g, '').replace(/[!?]+$/, '');
    if (/^[0O](?:-[0O]){1,2}[+#]?$/.test(t)) t = t.replace(/0/g, 'O');
    return SAN_RE.test(t) ? t : null;
  }

  /** Заголовки PGN -> объект. */
  function parseHeaders(pgn) {
    const h = {};
    const re = /^\[([A-Za-z0-9_]+)\s+"((?:[^"\\]|\\.)*)"\]\s*$/gm;
    let m;
    while ((m = re.exec(pgn || ''))) h[m[1]] = m[2].replace(/\\(["\\])/g, '$1');
    return h;
  }

  function stripVariations(s) {
    let depth = 0, out = '';
    for (const ch of s) {
      if (ch === '(') depth++;
      else if (ch === ')') { if (depth > 0) depth--; }
      else if (depth === 0) out += ch;
    }
    return out;
  }

  /** Список ходов (SAN) из текста PGN: без заголовков, комментариев {..}, ;.., вариантов, NAG, номеров и результата. */
  function parseMoves(pgn) {
    let s = String(pgn || '').replace(/\r/g, '');
    s = s.replace(/^\[([A-Za-z0-9_]+)\s+"(?:[^"\\]|\\.)*"\]\s*$/gm, ' ');
    s = s.replace(/\{[^}]*\}/g, ' ');
    s = s.replace(/;[^\n]*/g, ' ');
    s = s.replace(/^%[^\n]*/gm, ' ');
    s = stripVariations(s);
    s = s.replace(/\$\d+/g, ' ');
    s = s.replace(/\d+\s*\.+/g, ' ');
    const moves = [];
    for (const tok of s.split(/\s+/)) {
      if (!tok || RESULT_TOKENS.includes(tok)) continue;
      const san = normalizeSan(tok);
      if (san) moves.push(san);
    }
    return moves;
  }

  /** Id партии из URL chess.com (или null). */
  function gameIdFromUrl(url) {
    const m = String(url || '').match(/\/(?:game|live\/game)\/(?:(?:live|daily)\/)?(\d{4,})/);
    return m ? m[1] : null;
  }

  function pgnResultFromApi(white, black) {
    if (white && white.result === 'win') return '1-0';
    if (black && black.result === 'win') return '0-1';
    if (white && black && white.result && black.result) return '1/2-1/2';
    return '';
  }

  /** Партия из ответа API -> запись хранилища. */
  function fromApiGame(game, username) {
    const pgn = game.pgn || '';
    const hdr = parseHeaders(pgn);
    const w = game.white || {}, b = game.black || {};
    let result = RESULT_TOKENS.includes(hdr.Result) && hdr.Result !== '*' ? hdr.Result : pgnResultFromApi(w, b);
    const id = gameIdFromUrl(game.url) || String(game.url || '');
    const rec = {
      id,
      url: game.url || '',
      moves: parseMoves(pgn),
      white: w.username || hdr.White || '',
      black: b.username || hdr.Black || '',
      whiteRating: w.rating != null ? w.rating : null,
      blackRating: b.rating != null ? b.rating : null,
      whiteResult: w.result || '',
      blackResult: b.result || '',
      result,
      termination: hdr.Termination || '',
      timeClass: game.time_class || '',
      timeControl: game.time_control || hdr.TimeControl || '',
      rules: game.rules || '',
      rated: typeof game.rated === 'boolean' ? game.rated : undefined,
      endTime: game.end_time || null,
      pgn,
      source: 'api',
      updatedAt: Date.now(),
    };
    const u = String(username || '').toLowerCase();
    if (u) {
      if (rec.white.toLowerCase() === u) rec.userColor = 'white';
      else if (rec.black.toLowerCase() === u) rec.userColor = 'black';
    }
    return rec;
  }

  const rank = (r) => (r && r.source === 'api' ? 2 : 1);
  const empty = (v) => v == null || v === '' || (Array.isArray(v) && v.length === 0);

  /** Слияние записей: API важнее live; среди live побеждает более длинный список ходов;
   * пустые поля добираются из другой записи. */
  function mergeRecords(existing, incoming) {
    if (!existing) return Object.assign({}, incoming);
    if (!incoming) return Object.assign({}, existing);
    let base, other;
    const ri = rank(incoming), re = rank(existing);
    if (ri !== re) [base, other] = ri > re ? [incoming, existing] : [existing, incoming];
    else if ((incoming.moves || []).length >= (existing.moves || []).length) [base, other] = [incoming, existing];
    else [base, other] = [existing, incoming];
    const out = {};
    for (const k of new Set([...Object.keys(other), ...Object.keys(base)])) {
      out[k] = empty(base[k]) ? other[k] : base[k];
    }
    // Разборы ИИ: объединяем по (createdAt, text), чтобы ни один не терялся.
    const an = [];
    const seen = new Set();
    for (const a of [...(existing.analyses || []), ...(incoming.analyses || [])]) {
      const k = a.createdAt + '|' + a.provider + '|' + (a.text != null ? String(a.text).length : JSON.stringify(a.data || '').length);
      if (!seen.has(k)) { seen.add(k); an.push(a); }
      else if (a.verify) { const i = an.findIndex((x) => !x.verify && a.createdAt + '|' + x.provider + '|' + (x.text != null ? String(x.text).length : JSON.stringify(x.data || '').length) === k); if (i >= 0) an[i] = a; }
    }
    if (an.length) out.analyses = an.sort((x, y) => (x.createdAt || 0) - (y.createdAt || 0));
    // Чаты по партии: объединяем по id; при совпадении id побеждает чат с большим числом сообщений.
    const chats = new Map();
    for (const c of [...(existing.chats || []), ...(incoming.chats || [])]) {
      const prev = chats.get(c.id);
      if (!prev || (c.messages || []).length > (prev.messages || []).length) chats.set(c.id, c);
    }
    if (chats.size) out.chats = [...chats.values()].sort((x, y) => (x.createdAt || 0) - (y.createdAt || 0));
    // Оценки движка: берём более свежие (при равенстве — более глубокие); ни одни не теряются.
    const ens = [existing.engine, incoming.engine].filter((e) => e && Array.isArray(e.evals) && e.evals.length);
    if (ens.length) out.engine = ens.sort((x, y) => (y.createdAt || 0) - (x.createdAt || 0) || (y.depth || 0) - (x.depth || 0))[0];
    out.id = existing.id || incoming.id;
    out.source = rank(base) === 2 || rank(other) === 2 ? 'api' : 'live';
    out.updatedAt = Math.max(existing.updatedAt || 0, incoming.updatedAt || 0);
    return out;
  }

  /** Результат с точки зрения пользователя: 'win' | 'loss' | 'draw' | ''. */
  function userPerspective(rec, username) {
    const u = String(username || '').toLowerCase();
    let color = null;
    if (u && String(rec.white || '').toLowerCase() === u) color = 'white';
    else if (u && String(rec.black || '').toLowerCase() === u) color = 'black';
    else color = rec.userColor || null;
    let outcome = '';
    if (rec.result === '1/2-1/2') outcome = 'draw';
    else if ((rec.result === '1-0' || rec.result === '0-1') && color) {
      outcome = (rec.result === '1-0') === (color === 'white') ? 'win' : 'loss';
    }
    return { color, outcome };
  }

  function dateParts(sec) {
    const d = new Date(sec * 1000);
    const p = (n) => String(n).padStart(2, '0');
    return `${d.getUTCFullYear()}.${p(d.getUTCMonth() + 1)}.${p(d.getUTCDate())}`;
  }

  /** Нумерованные пары: "1. e4 e5 2. Nf3". */
  function formatMoves(moves) {
    const parts = [];
    (moves || []).forEach((m, i) => { parts.push(i % 2 === 0 ? `${i / 2 + 1}. ${m}` : m); });
    return parts.join(' ');
  }

  function wrap(text, width) {
    const lines = []; let cur = '';
    for (const w of text.split(' ')) {
      if (cur && cur.length + 1 + w.length > width) { lines.push(cur); cur = w; }
      else cur = cur ? cur + ' ' + w : w;
    }
    if (cur) lines.push(cur);
    return lines.join('\n');
  }

  /** PGN записи: исходный, либо собранный из ходов. */
  function buildPgn(rec) {
    if (rec.pgn) return rec.pgn;
    const ts = rec.endTime || (rec.updatedAt ? Math.floor(rec.updatedAt / 1000) : 0);
    const result = rec.result || '*';
    const esc = (s) => String(s || '?').replace(/(["\\])/g, '\\$1');
    const h = [
      ['Event', 'Chess.com game'],
      ['Site', rec.url || 'Chess.com'],
      ['Date', ts ? dateParts(ts) : '????.??.??'],
      ['White', esc(rec.white)],
      ['Black', esc(rec.black)],
      ['Result', result],
    ];
    const head = h.map(([k, v]) => `[${k} "${v}"]`).join('\n');
    return `${head}\n\n${wrap(formatMoves(rec.moves) + (formatMoves(rec.moves) ? ' ' : '') + result, 80)}\n`;
  }

  const tr = (key, ...args) => {
    const I = typeof module === 'object' && module.exports ? require('./i18n.js') : (typeof self !== 'undefined' ? self.I18n : null);
    return I ? I.t(key, ...args) : key;
  };
  const sleep = (ms) => new Promise((r) => setTimeout(r, ms));

  async function fetchJson(url, fetchFn, tries) {
    let lastErr;
    for (let i = 0; i < (tries || 3); i++) {
      const r = await fetchFn(url);
      if (r.status === 429) { lastErr = new Error(tr('errHttp429')); await sleep(1500 * (i + 1)); continue; }
      if (r.status === 404) throw new Error(tr('errNotFound', url));
      if (!r.ok) throw new Error(tr('errHttpUrl', r.status, url));
      return r.json();
    }
    throw lastErr || new Error(tr('errRequest', url));
  }

  /** Загружает партии игрока из публичного API. opts: {all, months, fetch, onProgress}. */
  async function fetchPlayerGames(username, opts) {
    opts = opts || {};
    const fetchFn = opts.fetch || ((u) => fetch(u));
    const name = String(username || '').trim().toLowerCase();
    if (!name) throw new Error(tr('errNoUsernameGiven'));
    const base = 'https://api.chess.com/pub/player/' + encodeURIComponent(name);
    const arch = await fetchJson(base + '/games/archives', fetchFn);
    const all = arch.archives || [];
    const sel = opts.all ? all : all.slice(-(opts.months || 3));
    const records = [];
    for (let i = 0; i < sel.length; i++) {
      if (opts.onProgress) opts.onProgress(i, sel.length);
      const data = await fetchJson(sel[i], fetchFn);
      for (const g of data.games || []) {
        if (!g || !g.url) continue;
        records.push(fromApiGame(g, name));
      }
    }
    if (opts.onProgress) opts.onProgress(sel.length, sel.length);
    return records;
  }

  return {
    SAN_RE, normalizeSan, parseHeaders, parseMoves, gameIdFromUrl, fromApiGame,
    mergeRecords, userPerspective, formatMoves, buildPgn, fetchPlayerGames,
  };
});
