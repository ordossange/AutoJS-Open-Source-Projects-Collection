/* Разбор партии ИИ: сборка промпта, SSE-парсер, потоковые запросы к Anthropic/OpenAI,
 * безопасный Markdown-рендерер. Чистые функции; работает на странице и в Node. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(isNode ? require('./pgn.js') : root.ChessLib, isNode ? require('./i18n.js') : root.I18n);
  if (typeof module === 'object' && module.exports) module.exports = api;
  else root.ChessAnalysis = api;
})(typeof self !== 'undefined' ? self : this, function (L, I18n) {
  'use strict';

  const tr = (key, ...args) => (I18n ? I18n.t(key, ...args) : key);
  // Необязательные библиотеки (оценки движка, часы): подключаются лениво, чтобы порядок <script> не имел значения.
  const optLib = (name) => {
    try { return typeof module === 'object' && module.exports ? require(name === 'ChessEval' ? './engineeval.js' : './clock.js') : (self[name] || null); } catch (_) { return null; }
  };

  const DEFAULT_SYSTEM_PROMPT_RU = [
    'Ты — сильный шахматный тренер. Тебе дают партию пользователя; цвет и рейтинг пользователя указаны в сообщении. Разбирай партию с точки зрения пользователя и обращайся к нему на «ты».',
    '',
    'Сделай подробный разбор:',
    '1. Дебют: название, код ECO (если можешь определить), типичные планы обеих сторон, на каком ходу пользователь отклонился от теории и чем это обернулось.',
    '2. Критические моменты миттельшпиля: что происходило, какие были планы и идеи, где изменилась оценка.',
    '3. Тактические пропуски и зевки: указывай конкретные номера ходов (например «12...Nxe4»), объясняй, что было упущено, и давай лучшие альтернативы с короткими вариантами.',
    '4. Эндшпиль: техника, точность, упущенные выигрыши или спасения.',
    '5. Использование времени — если в PGN есть данные о часах (%clk): где потрачено слишком много или слишком мало времени.',
    '6. Три ключевые ошибки пользователя и три его удачных хода.',
    '7. Конкретные рекомендации по тренировке (темы, типы задач, что изучить).',
    '',
    'Будь честен в неопределённости: у тебя нет шахматного движка, поэтому оценки и варианты могут быть неточными — помечай сомнительные линии словами вроде «возможно» или «нужно проверить движком». Не выдумывай ходы, которых не было в партии.',
    '',
    'Отвечай на русском языке, в формате Markdown с заголовками.',
  ].join('\n');

  const DEFAULT_SYSTEM_PROMPT_EN = [
    'You are a strong chess coach. You are given a game played by the user; the user\'s color and rating are given in the message. Analyze the game from the user\'s point of view and address them directly as "you".',
    '',
    'Give a detailed analysis:',
    '1. Opening: name, ECO code (if you can determine it), typical plans for both sides, the move where the user left theory and what came of it.',
    '2. Critical middlegame moments: what was happening, what the plans and ideas were, where the evaluation changed.',
    '3. Tactical misses and blunders: cite specific move numbers (e.g. "12...Nxe4"), explain what was missed, and give better alternatives with short variations.',
    '4. Endgame: technique, accuracy, missed wins or saves.',
    '5. Time usage — if the PGN contains clock data (%clk): where too much or too little time was spent.',
    '6. The user\'s three key mistakes and three good moves.',
    '7. Concrete training recommendations (topics, types of puzzles, what to study).',
    '',
    'Be honest about uncertainty: you have no chess engine, so evaluations and variations may be inaccurate — mark doubtful lines with words like "possibly" or "needs engine verification". Do not invent moves that were not played in the game.',
    '',
    'Answer in English, in Markdown format with headings.',
  ].join('\n');

  const DEFAULT_SYSTEM_PROMPTS = { ru: DEFAULT_SYSTEM_PROMPT_RU, en: DEFAULT_SYSTEM_PROMPT_EN };
  const normLang = (lang) => (lang === 'ru' ? 'ru' : 'en');
  const defaultSystemPrompt = (lang) => DEFAULT_SYSTEM_PROMPTS[normLang(lang)];
  /** True when the stored prompt is empty or equals one of the built-in defaults (not customized). */
  const isDefaultPrompt = (p) => !p || !String(p).trim() || Object.values(DEFAULT_SYSTEM_PROMPTS).includes(p);

  const DEFAULT_AI_SETTINGS = {
    provider: 'anthropic',
    anthropicKey: '',
    openaiKey: '',
    anthropicModel: 'claude-opus-5-5',
    openaiModel: 'gpt-5',
    effort: 'high',
    systemPrompt: '', // empty = built-in default for the current language
  };

  /** Fills defaults; systemPrompt is resolved to the effective text for `lang`
   * (stored empty / old default => language default). `promptCustomized` tells which. */
  function withDefaults(s, lang) {
    const out = Object.assign({}, DEFAULT_AI_SETTINGS, s || {});
    for (const k of Object.keys(DEFAULT_AI_SETTINGS)) {
      if (typeof out[k] === 'string' && !out[k].trim() && k !== 'anthropicKey' && k !== 'openaiKey' && k !== 'systemPrompt') out[k] = DEFAULT_AI_SETTINGS[k];
    }
    out.promptCustomized = !isDefaultPrompt(out.systemPrompt);
    if (!out.promptCustomized) out.systemPrompt = defaultSystemPrompt(lang);
    return out;
  }

  // ---------- Промпт ----------
  const PROMPT_TEXT = {
    ru: {
      perMove: (n) => `${n} дн. на ход (по переписке)`,
      min: (n) => `${n} мин`, sec: (n) => `${n} с`, inc: (b, n) => `${b} + ${n} с за ход`,
      white: 'белыми', black: 'чёрными',
      outcome: { win: 'победа', loss: 'поражение', draw: 'ничья' }, unknown: 'неизвестен',
      rating: (r) => ` (рейтинг ${r})`,
      played: (c, u) => `Я играл ${c}${u ? ` (ник: ${u})` : ''}.`,
      noColor: 'Мой цвет неизвестен — разбери партию за обе стороны.',
      whiteLbl: 'Белые', blackLbl: 'Чёрные', result: 'Результат с моей точки зрения', termination: 'Завершение',
      tc: 'Контроль времени', date: 'Дата', opening: 'Дебют (по данным chess.com)', url: 'Ссылка',
      pgn: 'PGN партии:', moves: 'Список ходов:', ask: 'Сделай подробный разбор этой партии.',
    },
    en: {
      perMove: (n) => `${n} day(s) per move (correspondence)`,
      min: (n) => `${n} min`, sec: (n) => `${n} s`, inc: (b, n) => `${b} + ${n} s per move`,
      white: 'White', black: 'Black',
      outcome: { win: 'win', loss: 'loss', draw: 'draw' }, unknown: 'unknown',
      rating: (r) => ` (rating ${r})`,
      played: (c, u) => `I played ${c}${u ? ` (username: ${u})` : ''}.`,
      noColor: 'My color is unknown — analyze the game for both sides.',
      whiteLbl: 'White', blackLbl: 'Black', result: 'Result from my point of view', termination: 'Termination',
      tc: 'Time control', date: 'Date', opening: 'Opening (per chess.com)', url: 'Link',
      pgn: 'Game PGN:', moves: 'Move list:', ask: 'Please give a detailed analysis of this game.',
    },
  };

  function fmtDuration(tc, P) {
    tc = String(tc || '');
    let m;
    if ((m = tc.match(/^(\d+)\/(\d+)$/))) return P.perMove(Math.round(m[2] / 86400));
    if ((m = tc.match(/^(\d+)(?:\+(\d+))?$/))) {
      const base = +m[1];
      const b = base % 60 === 0 ? P.min(base / 60) : P.sec(base);
      return m[2] ? P.inc(b, m[2]) : b;
    }
    return tc;
  }

  function gameDate(rec, hdr) {
    if (rec.endTime) return new Date(rec.endTime * 1000).toISOString().slice(0, 10);
    if (hdr.Date && !/\?/.test(hdr.Date)) return hdr.Date;
    return rec.updatedAt ? new Date(rec.updatedAt).toISOString().slice(0, 10) : '';
  }

  /** User message text for the AI, in `lang` ('ru' | 'en'). */
  function buildAnalysisPrompt(game, username, lang) {
    const P = PROMPT_TEXT[normLang(lang)];
    const rec = game || {};
    const hdr = L.parseHeaders(rec.pgn || '');
    const { color, outcome } = L.userPerspective(rec, username);
    const colorTxt = color === 'white' ? P.white : color === 'black' ? P.black : null;
    const outcomeTxt = P.outcome[outcome] || (rec.result || P.unknown);
    const rating = (r) => (r != null && r !== '' ? P.rating(r) : '');
    const lines = [];
    if (colorTxt) lines.push(P.played(colorTxt, username));
    else lines.push(P.noColor);
    lines.push(`${P.whiteLbl}: ${rec.white || '?'}${rating(rec.whiteRating)}`);
    lines.push(`${P.blackLbl}: ${rec.black || '?'}${rating(rec.blackRating)}`);
    lines.push(`${P.result}: ${outcomeTxt}${rec.result ? ` (${rec.result})` : ''}`);
    if (rec.termination || hdr.Termination) lines.push(`${P.termination}: ${rec.termination || hdr.Termination}`);
    const tc = rec.timeControl || hdr.TimeControl;
    if (tc) lines.push(`${P.tc}: ${fmtDuration(tc, P)}${rec.timeClass ? `, ${rec.timeClass}` : ''}`);
    const date = gameDate(rec, hdr);
    if (date) lines.push(`${P.date}: ${date}`);
    if (hdr.Opening) lines.push(`${P.opening}: ${hdr.Opening}`);
    if (hdr.ECO) lines.push(`ECO: ${hdr.ECO}`);
    if (rec.url) lines.push(`${P.url}: ${rec.url}`);
    const moves = rec.moves || [];
    lines.push('', P.pgn, '```', L.buildPgn(rec).trim(), '```');
    if (moves.length) {
      lines.push('', P.moves);
      for (let i = 0; i < moves.length; i += 2) {
        lines.push(`${i / 2 + 1}. ${moves[i]}${moves[i + 1] ? ' ' + moves[i + 1] : ''}`);
      }
    }
    lines.push('', P.ask);
    return lines.join('\n');
  }

// ---------- Структурированный разбор: JSON Schema ----------
  // Ограничения structured outputs: additionalProperties:false и все поля в required (опциональные — nullable);
  // без minLength/maxLength/minimum/maximum/minItems/maxItems/pattern; без рекурсии.
  const CLASSIFICATIONS = ['brilliant', 'great', 'best', 'good', 'book', 'inaccuracy', 'mistake', 'blunder', 'missed_win'];
  const ARROW_COLORS = ['green', 'red', 'blue', 'yellow'];
  // Fixed theme vocabulary for tagging mistakes (lib/themes.js maps it to lichess training pages).
  const THEMES = ['fork', 'pin', 'skewer', 'discovered_attack', 'double_check', 'hanging_piece', 'trapped_piece', 'back_rank', 'mate_threat',
    'overloading', 'deflection', 'zwischenzug', 'king_safety', 'pawn_structure', 'endgame_technique', 'opening_principles', 'time_management', 'calculation', 'other'];
  const S_STR = { type: 'string' };
  const S_INT = { type: 'integer' };
  const S_NSTR = { type: ['string', 'null'] };
  const S_NINT = { type: ['integer', 'null'] };
  const obj = (properties) => ({ type: 'object', properties, required: Object.keys(properties), additionalProperties: false });
  const arrowSchema = obj({ from: S_STR, to: S_STR, color: { type: 'string', enum: ARROW_COLORS } });

  const ANALYSIS_SCHEMA = obj({
    summary: S_STR,
    opening: obj({ name: S_STR, eco: S_NSTR, comment: S_STR, deviation_ply: S_NINT }),
    phases: { type: 'array', items: obj({ phase: { type: 'string', enum: ['opening', 'middlegame', 'endgame'] }, from_ply: S_INT, to_ply: S_INT, comment: S_STR }) },
    moves: {
      type: 'array',
      items: obj({
        ply: S_INT, san: S_STR,
        classification: { type: 'string', enum: CLASSIFICATIONS },
        comment: S_STR, best_move: S_NSTR,
        line: { type: 'array', items: S_STR },
        arrows: { type: 'array', items: arrowSchema },
        eval_note: S_NSTR,
        themes: { type: 'array', items: { type: 'string', enum: THEMES } },
      }),
    },
    key_mistakes: { type: 'array', items: obj({ ply: S_INT, explanation: S_STR }) },
    good_moves: { type: 'array', items: obj({ ply: S_INT, explanation: S_STR }) },
    recommendations: { type: 'array', items: S_STR },
  });

  const CHAT_SCHEMA = obj({
    message: S_STR,
    variations: { type: 'array', items: obj({ title: S_STR, start_fen: S_STR, moves: { type: 'array', items: S_STR } }) },
    arrows: { type: 'array', items: arrowSchema },
  });

  const STRUCT_ADDENDUM = {
    ru: [
      '',
      '=== ФОРМАТ ОТВЕТА (важнее предыдущих указаний о формате) ===',
      'Ответь ТОЛЬКО JSON-объектом по заданной JSON Schema, без текста вокруг. Текстовые поля (summary, comment, explanation и т.д.) могут содержать Markdown. Пиши их на русском.',
      '- Нумерация `ply` — по полуходам, начиная с 1: ply 1 — первый ход белых, ply 2 — первый ход чёрных, ply 3 — второй ход белых и т.д. Используй таблицу полуходов из сообщения.',
      '- `san` в `moves` — ход, который реально был сыгран на этом ply (в точности как в партии).',
      '- `moves` ДОЛЖЕН содержать запись для КАЖДОГО полухода партии (ply от 1 до последнего), по порядку. Для рядовых ходов (classification book/good/best) — короткий комментарий в одно предложение (идея хода, план); для заметных ходов (ошибки, сильные ходы, ключевые моменты) — подробный, с альтернативами. `best_move` = null и `line` = [] допустимы для рядовых ходов.',
      '- Ходы в текстовых полях (summary, comment, explanation, recommendations и т. д.) пиши в стандартной нотации: «N.SAN» для белых и «N...SAN» для чёрных (например «12.Nf3», «12...Nxe4!»), тогда они станут кликабельными и покажут позицию на доске. Для ходов, которых не было в партии, используй ту же нотацию — они откроются как вариант.',
      '- Все ходы в `best_move` и `line` — в SAN и легальные в соответствующей позиции. `best_move` — ход в позиции ДО этого полухода; `line` — продолжение, начинающееся с `best_move` (или с опровержения), тоже от позиции до полухода. Если не уверен, что ход легален, — не пиши его.',
      '- `arrows` — клетки в формате "e2", "e4"; `from`/`to` различны.',
      '- `themes` — темы тактики/стратегии, объясняющие ошибку или находку в этом ходе (только из заданного списка; для рядовых ходов — пустой массив; у ошибок, зевков и упущенных побед — 1–2 самые точные темы, `other` — только если ничего не подходит).',
      '- Без шахматного движка оценки приблизительны: честно отмечай неуверенность в `eval_note` и `comment`. Если значения нет — null.',
      '- Если в сообщении есть таблица движка (оценки Stockfish, потеря шансов и лучший ход по полуходам), опирайся на эти числа и лучшие ходы, а не на догадки: не противоречь им и используй их для `classification`, `eval_note` и `best_move`. Это отменяет замечание про отсутствие движка выше. Если есть таблица времени — используй её в комментариях про время.',
    ].join('\n'),
    en: [
      '',
      '=== OUTPUT FORMAT (overrides earlier formatting instructions) ===',
      'Reply with ONLY a JSON object conforming to the given JSON Schema, no text around it. Text fields (summary, comment, explanation, etc.) may contain Markdown. Write them in English.',
      '- `ply` numbering is 1-based half-moves: ply 1 is White\'s first move, ply 2 is Black\'s first move, ply 3 is White\'s second move, etc. Use the ply table from the message.',
      '- `san` in `moves` is the move actually played at that ply (exactly as in the game).',
      '- `moves` MUST contain an entry for EVERY ply of the game (from ply 1 to the last), in order. For routine moves (classification book/good/best) give a short one-sentence comment (the idea or plan behind the move); for notable moves (mistakes, strong moves, key moments) give a detailed one with alternatives. `best_move` = null and `line` = [] are fine for routine moves.',
      '- Write moves in text fields (summary, comment, explanation, recommendations, etc.) in standard notation: "N.SAN" for White and "N...SAN" for Black (e.g. "12.Nf3", "12...Nxe4!") so they become clickable and show the position on the board. Use the same notation for moves that were not played in the game; they open as a variation.',
      '- Every move in `best_move` and `line` must be SAN and legal in the relevant position. `best_move` is the move in the position BEFORE that ply; `line` is a continuation starting with `best_move` (or the refutation), also starting from the position before the ply. If you are not sure a move is legal, leave it out.',
      '- `arrows` use squares like "e2", "e4"; `from` and `to` differ.',
      '- `themes` are the tactical/strategic themes that explain the mistake or the find at this move (only values from the given list; an empty array for routine moves; 1-2 most accurate themes for mistakes, blunders and missed wins; `other` only if nothing fits).',
      '- You have no chess engine, so evaluations are approximate: be honest about uncertainty in `eval_note` and `comment`. Use null when there is no value.',
      '- If the message contains an engine table (Stockfish evaluations, win-chance loss and best move per ply), rely on those numbers and best moves instead of guessing: do not contradict them, and use them for `classification`, `eval_note` and `best_move`. This overrides the "no engine" remark above. If it contains a time table, use it for comments about time usage.',
    ].join('\n'),
  };

  /** System prompt for the structured API path: user's (customizable) prompt + the format addendum. */
  function structuredSystemPrompt(settings, lang) {
    const s = withDefaults(settings, lang);
    return s.systemPrompt + '\n' + STRUCT_ADDENDUM[normLang(lang)];
  }

  const STRUCT_TEXT = {
    ru: { plyTable: 'Таблица полуходов (ply N: ход, чей ход, номер хода):', ask: 'Сделай структурированный разбор этой партии (только JSON по схеме; в `moves` — запись для каждого полухода).',
      white: 'белые', black: 'чёрные',
      jsonIntro: 'Ответь ТОЛЬКО одним JSON-объектом (без Markdown-ограждений и без текста вокруг), строго соответствующим этой JSON Schema:' },
    en: { plyTable: 'Ply table (ply N: move, side, move number):', ask: 'Give a structured analysis of this game (JSON only, per the schema; `moves` must have an entry for every ply).',
      white: 'white', black: 'black',
      jsonIntro: 'Reply with ONLY a single JSON object (no Markdown fences, no text around it) strictly conforming to this JSON Schema:' },
  };

  /** "ply 1: e4 (white, move 1)" lines. */
  function buildPlyTable(moves, lang) {
    const P = STRUCT_TEXT[normLang(lang)];
    return (moves || []).map((m, i) => `ply ${i + 1}: ${m} (${i % 2 === 0 ? P.white : P.black}, ${Math.floor(i / 2) + 1})`).join('\n');
  }

  /** Game description + PGN + ply table, without the final request line. */
  function buildGameContext(game, username, lang) {
    const P = STRUCT_TEXT[normLang(lang)];
    const base = buildAnalysisPrompt(game, username, lang);
    const ask = PROMPT_TEXT[normLang(lang)].ask;
    const body = base.endsWith(ask) ? base.slice(0, base.length - ask.length).trimEnd() : base;
    const moves = (game && game.moves) || [];
    let out = moves.length ? body + '\n\n' + P.plyTable + '\n' + buildPlyTable(moves, lang) : body;
    const ev = optLib('ChessEval'), ck = optLib('ChessClock');
    const et = ev && ev.engineTable(game, lang), tt = ck && ck.timeTable(game, lang);
    if (et) out += '\n\n' + et;
    if (tt) out += '\n\n' + tt;
    return out;
  }

  /** User message for the structured API path. */
  function buildStructuredPrompt(game, username, lang) {
    return buildGameContext(game, username, lang) + '\n\n' + STRUCT_TEXT[normLang(lang)].ask;
  }

  /** Prompt for free web chats: system prompt + schema + game, asking for JSON only. */
  function buildJsonCopyPrompt(settings, game, username, lang) {
    const P = STRUCT_TEXT[normLang(lang)];
    return [structuredSystemPrompt(settings, lang), '', P.jsonIntro, '```json', JSON.stringify(ANALYSIS_SCHEMA, null, 1), '```', '', '---', '',
      buildStructuredPrompt(game, username, lang)].join('\n');
  }

  // ---------- Markdown ----------
  function esc(s) {
    return String(s).replace(/&/g, '&amp;').replace(/</g, '&lt;').replace(/>/g, '&gt;').replace(/"/g, '&quot;').replace(/'/g, '&#39;');
  }

  /** Escapes `s` and inserts ready-made HTML for the ranges returned by opts.linkRefs(s) ([{start, end, html}]).
   * Only the text between ranges is escaped here; `html` must come from a trusted builder (MoveRefs.refHtml). */
  function escWithRefs(s, opts) {
    if (!opts || typeof opts.linkRefs !== 'function') return esc(s);
    let refs = [];
    try { refs = opts.linkRefs(s) || []; } catch (_) { refs = []; }
    let out = '', pos = 0;
    for (const r of refs) {
      if (!(r.start >= pos && r.end > r.start && r.end <= s.length)) continue;
      out += esc(s.slice(pos, r.start)) + r.html;
      pos = r.end;
    }
    return out + esc(s.slice(pos));
  }

  /** Inline Markdown on RAW (unescaped) text. Code spans are stashed first, so they are never linkified. */
  function inline(raw, opts) {
    const codes = [];
    let s = String(raw).replace(/\u0000/g, '').replace(/`([^`\n]+)`/g, (_, c) => { codes.push(c); return `\u0000${codes.length - 1}\u0000`; });
    s = escWithRefs(s, opts);
    s = s.replace(/\*\*([^\n]+?)\*\*/g, '<strong>$1</strong>');
    s = s.replace(/(^|[^*\w])\*(?!\s)([^*\n]+?)(?<!\s)\*(?!\*)/g, '$1<em>$2</em>');
    s = s.replace(/(^|[^\w])_(?!\s)([^_\n]+?)(?<!\s)_(?!\w)/g, '$1<em>$2</em>');
    return s.replace(/\u0000(\d+)\u0000/g, (_, i) => `<code>${esc(codes[+i])}</code>`);
  }

  /** One line of Markdown -> safe HTML (no block wrapper). opts: {linkRefs}. */
  const renderInline = (text, opts) => inline(text == null ? '' : text, opts);

  /** Markdown -> безопасный HTML (весь ввод экранируется до разметки). */
  function renderMarkdown(md, opts) {
    const lines = String(md == null ? '' : md).replace(/\r/g, '').split('\n');
    const out = [];
    let para = [], list = null, code = null;
    const flushPara = () => { if (para.length) { out.push('<p>' + para.map((l) => inline(l, opts)).join('<br>') + '</p>'); para = []; } };
    const flushList = () => { if (list) { out.push(`<${list.t}>` + list.items.map((i) => `<li>${i}</li>`).join('') + `</${list.t}>`); list = null; } };
    for (const line of lines) {
      if (code) {
        if (/^\s*```/.test(line)) { out.push('<pre><code>' + esc(code.join('\n')) + '</code></pre>'); code = null; }
        else code.push(line);
        continue;
      }
      if (/^\s*```/.test(line)) { flushPara(); flushList(); code = []; continue; }
      let m;
      if ((m = line.match(/^(#{1,6})\s+(.*)$/))) {
        flushPara(); flushList();
        const n = Math.min(m[1].length + 1, 6); // h1 в странице уже занят
        out.push(`<h${n}>${inline(m[2].trim(), opts)}</h${n}>`);
      } else if ((m = line.match(/^\s*[-*+]\s+(.*)$/))) {
        flushPara();
        if (!list || list.t !== 'ul') { flushList(); list = { t: 'ul', items: [] }; }
        list.items.push(inline(m[1], opts));
      } else if ((m = line.match(/^\s*\d+[.)]\s+(.*)$/))) {
        flushPara();
        if (!list || list.t !== 'ol') { flushList(); list = { t: 'ol', items: [] }; }
        list.items.push(inline(m[1], opts));
      } else if (/^\s*(?:---+|\*\*\*+)\s*$/.test(line)) {
        flushPara(); flushList(); out.push('<hr>');
      } else if (!line.trim()) {
        flushPara(); flushList();
      } else {
        flushList();
        para.push(line);
      }
    }
    if (code) out.push('<pre><code>' + esc(code.join('\n')) + '</code></pre>');
    flushPara(); flushList();
    return out.join('\n');
  }

  // ---------- SSE ----------
  /** Парсер SSE: push(строка) в любых кусках; onEvent({event, data}) на каждое событие. */
  function createSseParser(onEvent) {
    let buf = '';
    function dispatch(block) {
      let event = '';
      const data = [];
      for (const line of block.split('\n')) {
        if (!line || line[0] === ':') continue;
        const i = line.indexOf(':');
        const field = i < 0 ? line : line.slice(0, i);
        let val = i < 0 ? '' : line.slice(i + 1);
        if (val[0] === ' ') val = val.slice(1);
        if (field === 'event') event = val;
        else if (field === 'data') data.push(val);
      }
      if (data.length || event) onEvent({ event, data: data.join('\n') });
    }
    return {
      push(chunk) {
        buf += String(chunk).replace(/\r\n?/g, '\n');
        let i;
        while ((i = buf.indexOf('\n\n')) >= 0) {
          const block = buf.slice(0, i);
          buf = buf.slice(i + 2);
          if (block.trim()) dispatch(block);
        }
      },
      flush() { if (buf.trim()) dispatch(buf); buf = ''; },
    };
  }

  /** Обработчик событий Anthropic. cb: {onText, onThinking}. state: {stopReason, error}. */
  function anthropicHandler(cb, state) {
    return (ev) => {
      let d;
      try { d = JSON.parse(ev.data); } catch (_) { return; }
      const type = d.type || ev.event;
      if (type === 'error' || ev.event === 'error') {
        const e = d.error || d;
        state.error = (e && e.message) || tr('errUnknownApi');
      } else if (type === 'content_block_delta' && d.delta) {
        if (d.delta.type === 'text_delta' && d.delta.text) cb.onText(d.delta.text);
        else if (cb.onThinking && (d.delta.type === 'thinking_delta' || d.delta.type === 'signature_delta')) cb.onThinking();
      } else if (type === 'content_block_start' && d.content_block && d.content_block.type === 'thinking' && cb.onThinking) {
        cb.onThinking();
      } else if (type === 'message_delta' && d.delta && d.delta.stop_reason) {
        state.stopReason = d.delta.stop_reason;
      }
    };
  }

  function openaiHandler(cb, state) {
    return (ev) => {
      const data = ev.data.trim();
      if (data === '[DONE]') { state.done = true; return; }
      let d;
      try { d = JSON.parse(data); } catch (_) { return; }
      if (d.error) { state.error = d.error.message || tr('errUnknownApi'); return; }
      const ch = d.choices && d.choices[0];
      if (!ch) return;
      if (ch.delta && ch.delta.refusal) { state.refusalText = (state.refusalText || '') + ch.delta.refusal; state.stopReason = 'refusal'; }
      if (ch.delta && ch.delta.content) cb.onText(ch.delta.content);
      if (ch.finish_reason && !state.refusalText) state.stopReason = ch.finish_reason === 'content_filter' ? 'refusal' : ch.finish_reason;
    };
  }

  // ---------- Запросы ----------
  const FALLBACK_MODELS = ['claude-opus-5-5', 'claude-sonnet-5-5', 'claude-fable-5', 'claude-opus-5'];
  const supportsFallbacks = (model) => FALLBACK_MODELS.some((p) => String(model || '').startsWith(p));

  /** opts: {system, messages, schema}. Without opts: single user prompt, free-text output. */
  function buildAnthropicRequest(s, userPrompt, opts) {
    opts = opts || {};
    const headers = {
      'x-api-key': s.anthropicKey,
      'anthropic-version': '2026-10-21',
      'content-type': 'application/json',
      'anthropic-dangerous-direct-browser-access': 'true',
    };
    const outputConfig = { effort: s.effort || 'high' };
    if (opts.schema) outputConfig.format = { type: 'json_schema', schema: opts.schema };
    const body = {
      model: s.anthropicModel,
      max_tokens: 64000,
      stream: true,
      system: opts.system != null ? opts.system : s.systemPrompt,
      messages: opts.messages || [{ role: 'user', content: userPrompt }],
      thinking: { type: 'adaptive' },
      output_config: outputConfig,
    };
    if (supportsFallbacks(s.anthropicModel)) {
      body.fallbacks = 'default';
      headers['anthropic-beta'] = 'server-side-fallback-2026-07-01';
    }
    return { url: 'https://api.anthropic.com/v1/messages', headers, body };
  }

  /** OpenAI takes plain-string content: flatten Anthropic-style content blocks. */
  const flattenContent = (c) => (Array.isArray(c) ? c.map((b) => (b && b.text) || '').join('\n\n') : c);

  function buildOpenAIRequest(s, userPrompt, opts) {
    opts = opts || {};
    const msgs = (opts.messages || [{ role: 'user', content: userPrompt }]).map((m) => ({ role: m.role, content: flattenContent(m.content) }));
    // Reasoning models reject temperature / max_tokens: send neither. `system` role works for all models.
    const body = {
      model: s.openaiModel,
      stream: true,
      stream_options: { include_usage: true },
      max_completion_tokens: 64000,
      messages: [{ role: 'system', content: opts.system != null ? opts.system : s.systemPrompt }].concat(msgs),
    };
    if (opts.schema) body.response_format = { type: 'json_schema', json_schema: { name: opts.schemaName || 'chess_analysis', strict: true, schema: opts.schema } };
    return {
      url: 'https://api.openai.com/v1/chat/completions',
      headers: { Authorization: 'Bearer ' + s.openaiKey, 'content-type': 'application/json' },
      body,
    };
  }

  async function httpErrorMessage(resp) {
    let msg = '';
    try {
      const t = await resp.text();
      try { const j = JSON.parse(t); msg = (j.error && (j.error.message || j.error)) || j.message || ''; } catch (_) { msg = t.slice(0, 300); }
    } catch (_) { /* ignore */ }
    if (typeof msg !== 'string') msg = JSON.stringify(msg);
    let out = `HTTP ${resp.status}`;
    if (resp.status === 401) out += tr('errBadKey');
    if (msg) out += ': ' + msg;
    return out;
  }

  /** Потоковый запрос. opts: {provider, settings, prompt | messages, system, schema, schemaName, signal, onText, onThinking, fetch}.
   * Возвращает {text, stopReason, truncated, refused}; throws a localized Error. */
  async function streamAnalysis(opts) {
    const s = withDefaults(opts.settings, opts.lang);
    const provider = opts.provider || s.provider;
    const key = provider === 'openai' ? s.openaiKey : s.anthropicKey;
    if (!key || !key.trim()) throw new Error(tr('errNoApiKey'));
    const ro = { system: opts.system, messages: opts.messages, schema: opts.schema, schemaName: opts.schemaName };
    const req = provider === 'openai' ? buildOpenAIRequest(s, opts.prompt, ro) : buildAnthropicRequest(s, opts.prompt, ro);
    const fetchFn = opts.fetch || ((u, o) => fetch(u, o));
    const resp = await fetchFn(req.url, { method: 'POST', headers: req.headers, body: JSON.stringify(req.body), signal: opts.signal });
    if (!resp.ok) throw new Error(await httpErrorMessage(resp));
    let text = '';
    const state = {};
    const cb = { onText: (t) => { text += t; if (opts.onText) opts.onText(t, text); }, onThinking: opts.onThinking };
    const parser = createSseParser(provider === 'openai' ? openaiHandler(cb, state) : anthropicHandler(cb, state));
    const reader = resp.body.getReader();
    const dec = new TextDecoder();
    for (;;) {
      const { done, value } = await reader.read();
      if (done) break;
      parser.push(dec.decode(value, { stream: true }));
      if (state.error) break;
    }
    parser.push(dec.decode());
    parser.flush();
    if (state.error) { const e = new Error(tr('errApi', state.error)); e.partial = text; throw e; }
    const sr = state.stopReason;
    return {
      text, stopReason: sr || '',
      refusalText: state.refusalText || '',
      refused: sr === 'refusal',
      truncated: sr === 'max_tokens' || sr === 'length',
    };
  }

  return {
    DEFAULT_SYSTEM_PROMPT: DEFAULT_SYSTEM_PROMPT_EN, DEFAULT_SYSTEM_PROMPTS, defaultSystemPrompt, isDefaultPrompt, DEFAULT_AI_SETTINGS, withDefaults, buildAnalysisPrompt, renderMarkdown, renderInline,
    createSseParser, anthropicHandler, openaiHandler, supportsFallbacks, buildAnthropicRequest,
    buildOpenAIRequest, streamAnalysis,
    ANALYSIS_SCHEMA, CHAT_SCHEMA, CLASSIFICATIONS, ARROW_COLORS, THEMES, structuredSystemPrompt, buildPlyTable, buildGameContext,
    buildStructuredPrompt, buildJsonCopyPrompt,
  };
});
