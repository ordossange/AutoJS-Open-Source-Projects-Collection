/* Чат с Claude/ChatGPT по партии: промпты, контекст, сообщения с кэшированием, разбор структурированных ответов.
 * Чистые функции (сеть — через ChessAnalysis.streamAnalysis). Работает на странице и в Node. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(isNode ? require('./analysis.js') : root.ChessAnalysis, isNode ? require('./annotations.js') : root.ChessAnnotations);
  if (isNode) module.exports = api;
  else root.ChessChat = api;
})(typeof self !== 'undefined' ? self : this, function (A, N) {
  'use strict';

  const normLang = (l) => (l === 'ru' ? 'ru' : 'en');

  const CHAT_SYSTEM = {
    ru: [
      'Ты — шахматный тренер, который обсуждает с пользователем ОДНУ конкретную партию. В первом сообщении пользователя — PGN, данные об игроках и (если есть) структурированный разбор в JSON. Обращайся к пользователю на «ты», отвечай по-русски, по делу и кратко.',
      '',
      'Правила:',
      '- Каждое сообщение пользователя начинается с блока [Контекст]: номер полухода, чей ход, FEN позиции, которая сейчас на доске пользователя, и (если есть) линия, которую он разыгрывает. Отвечай про эту позицию.',
      '- Полуходы нумеруются с 1: ply 1 — первый ход белых.',
      '- Ссылаясь на ходы в тексте, используй стандартную нотацию «N.SAN» для белых и «N...SAN» для чёрных (например «12.Nf3», «12...Nxe4!») — такие ссылки кликабельны и показывают позицию на доске.',
      '- Если в контексте есть оценки движка Stockfish (таблица по партии или строка «Движок» в блоке контекста), опирайся на эти числа и лучшие ходы, а не на догадки, и не противоречь им; это отменяет «шахматного движка у тебя нет» ниже. Таблица времени (если есть) — для вопросов о времени на ход.',
      '- Предлагая ходы, пиши их в SAN, легальном именно в указанной позиции. Если не уверен в легальности хода или в оценке — скажи об этом; шахматного движка у тебя нет.',
      '- Варианты, которые стоит показать на доске, помещай в поле `variations`: `start_fen` — позиция, от которой начинается линия (скопируй FEN из контекста, если линия идёт от неё), `moves` — ходы SAN подряд. Стрелки на доске — в `arrows` (клетки вида "e2").',
      '- Поле `message` — Markdown. Остальные поля — пустые массивы, если не нужны.',
      '',
      'Ответь ТОЛЬКО JSON-объектом по заданной схеме.',
    ].join('\n'),
    en: [
      'You are a chess coach discussing ONE specific game with the user. The user\'s first message contains the PGN, player info and (if available) a structured analysis as JSON. Address the user as "you", answer in English, focused and concise.',
      '',
      'Rules:',
      '- Every user message begins with a [Context] block: ply number, side to move, the FEN of the position currently on the user\'s board and, if present, the line they are exploring. Answer about that position.',
      '- Plies are numbered from 1: ply 1 is White\'s first move.',
      '- When referring to moves in text, use standard notation "N.SAN" for White and "N...SAN" for Black (e.g. "12.Nf3", "12...Nxe4!"): such references are clickable and show the position on the board.',
      '- If the context contains Stockfish evaluations (a table for the game or an "Engine" line in the context block), rely on those numbers and best moves instead of guessing, and do not contradict them; this overrides "you have no chess engine" below. A time table (if present) is for questions about time per move.',
      '- When proposing moves, write them in SAN that is legal in the stated position. If you are unsure about legality or an evaluation, say so; you have no chess engine.',
      '- Put variations worth showing on the board into `variations`: `start_fen` is the position the line starts from (copy the FEN from the context if the line starts there), `moves` are consecutive SAN moves. Board arrows go into `arrows` (squares like "e2").',
      '- `message` is Markdown. Leave the other fields as empty arrays when not needed.',
      '',
      'Reply with ONLY a JSON object conforming to the given schema.',
    ].join('\n'),
  };
  const chatSystemPrompt = (lang) => CHAT_SYSTEM[normLang(lang)];

  const TXT = {
    ru: { engine: 'Движок', best: 'лучший', pv: 'линия', clock: 'часы', spent: 'потрачено', analysis: 'Структурированный разбор (JSON):', ctx: 'Контекст', ply: (p, n, lbl) => `полуход ${p} из ${n}${lbl ? ` (${lbl})` : ''}`,
      start: 'начальная позиция', turn: { w: 'белых', b: 'чёрных' }, side: 'ход', fen: 'FEN', line: 'Линия от FEN', shown: 'показано ходов', over: 'партия окончена' },
    en: { engine: 'Engine', best: 'best', pv: 'line', clock: 'clock', spent: 'spent', analysis: 'Structured analysis (JSON):', ctx: 'Context', ply: (p, n, lbl) => `ply ${p} of ${n}${lbl ? ` (${lbl})` : ''}`,
      start: 'start position', turn: { w: 'White', b: 'Black' }, side: 'to move', fen: 'FEN', line: 'Line from FEN', shown: 'moves shown', over: 'game over' },
  };

  /** Numbered SAN line from a FEN: "12...Nc6 13.Nf3". */
  const formatLine = (startFen, sans) => N.lineLabels(startFen, sans).join(' ');

  /** First user message text: game + analysis JSON. */
  function buildChatGameContext(game, username, lang, analysisData) {
    let s = A.buildGameContext(game, username, lang);
    if (analysisData) s += '\n\n' + TXT[normLang(lang)].analysis + '\n' + JSON.stringify(analysisData);
    return s;
  }

  /** Compact per-message context. s: {ply, total, label, fen, line?: {startFen, sans, idx}, gameOver?} */
  function buildContextBlock(s, lang) {
    const T = TXT[normLang(lang)];
    const turn = String(s.fen || '').split(/\s+/)[1] === 'b' ? 'b' : 'w';
    const parts = [`${T.ply(s.ply, s.total, s.label)}`, `${T.side} ${T.turn[turn]}`, `${T.fen}: ${s.fen}`];
    if (s.gameOver) parts.push(T.over);
    // Оценка Stockfish позиции на доске и время последнего хода (если известны).
    if (s.engine) {
      const e = s.engine;
      parts.push(`${T.engine} (Stockfish${e.depth ? ' d' + e.depth : ''}): ${e.score}${e.bestSan ? `; ${T.best}: ${e.bestSan}` : ''}${e.pvSan && e.pvSan.length > 1 ? `; ${T.pv}: ${formatLine(s.fen, e.pvSan)}` : ''}`);
    }
    if (s.time) parts.push(`${T.spent} ${s.time.spent}, ${T.clock} ${s.time.clock}`);
    let out = `[${T.ctx}] ` + parts.join('; ');
    if (s.line && s.line.sans && s.line.sans.length) {
      out += `\n${T.line} ${s.line.startFen}: ${formatLine(s.line.startFen, s.line.sans)} (${T.shown}: ${s.line.idx})`;
    }
    return out;
  }

  /** Builds the next user message. Returns {role, content, displayText, parsed:null}.
   * First message: two blocks, the big game context carries cache_control (prompt caching). */
  function makeUserMessage(o) {
    const tail = o.contextBlock + '\n\n' + o.text;
    if (o.first) {
      return {
        role: 'user', displayText: o.text, parsed: null,
        content: [
          { type: 'text', text: buildChatGameContext(o.game, o.username, o.lang, o.analysisData), cache_control: { type: 'ephemeral' } },
          { type: 'text', text: tail },
        ],
      };
    }
    return { role: 'user', content: tail, displayText: o.text, parsed: null };
  }

  const messagesForApi = (msgs) => (msgs || []).map((m) => ({ role: m.role, content: m.content }));

  // ---------- Ответ ----------
  /** Validates a shape-checked chat reply with chess.js. Variations: canonical SAN, truncated at the first illegal move. */
  function normalizeChatReply(p, Chess) {
    const variations = [];
    for (const v of p.variations || []) {
      const pl = N.playLine(Chess, v.start_fen, v.moves);
      if (pl.error) { variations.push({ title: v.title, start_fen: v.start_fen, moves: [], invalid: true }); continue; }
      variations.push({ title: v.title, start_fen: pl.startFen, moves: pl.sans, truncated: pl.truncatedAt >= 0, ...(pl.truncatedAt >= 0 ? { illegal: v.moves[pl.truncatedAt] } : {}) });
    }
    return { message: String(p.message || ''), variations, arrows: N.cleanArrows(p.arrows) };
  }

  /** Raw model text -> {parsed, ok}. If it is not valid JSON, the text itself becomes the message. */
  function parseChatText(text, Chess) {
    let obj;
    try { obj = N.parseJsonText(text); } catch (_) { obj = null; }
    if (obj && typeof obj === 'object' && !Array.isArray(obj)) {
      N.fillMissing(A.CHAT_SCHEMA, obj);
      if (!N.validateShape(A.CHAT_SCHEMA, obj).length) return { ok: true, parsed: normalizeChatReply(obj, Chess) };
    }
    return { ok: false, parsed: { message: String(text || ''), variations: [], arrows: [] } };
  }

  /** One chat turn. opts: {settings, provider, lang, messages (API form), signal, onText, onThinking, fetch}.
   * Returns streamAnalysis result ({text, truncated, refused, ...}). */
  function streamChat(opts) {
    return A.streamAnalysis({
      settings: opts.settings, provider: opts.provider, lang: opts.lang, signal: opts.signal, fetch: opts.fetch,
      onText: opts.onText, onThinking: opts.onThinking,
      system: chatSystemPrompt(opts.lang), messages: opts.messages, schema: A.CHAT_SCHEMA, schemaName: 'chess_chat_reply',
    });
  }

  /** Structured analysis via API. opts: {game (full record), startFen?, username, settings, provider, lang, Chess, signal, onText, onThinking, fetch}.
   * Returns {record:{provider,model,createdAt,format:'structured',data}, warnings, truncated} or throws. */
  async function runStructuredAnalysis(opts) {
    const s = A.withDefaults(opts.settings, opts.lang);
    const provider = opts.provider || s.provider;
    const res = await A.streamAnalysis({
      settings: opts.settings, provider, lang: opts.lang, signal: opts.signal, fetch: opts.fetch,
      onText: opts.onText, onThinking: opts.onThinking,
      system: A.structuredSystemPrompt(opts.settings, opts.lang),
      prompt: A.buildStructuredPrompt(opts.game, opts.username, opts.lang),
      schema: A.ANALYSIS_SCHEMA, schemaName: 'chess_analysis',
    });
    if (res.refused) { const e = new Error(res.refusalText || 'refused'); e.code = 'refused'; e.refusal = res.refusalText || ''; throw e; }
    const r = N.processAnalysisAnswer(res.text, { moves: (opts.game && opts.game.moves) || [], startFen: opts.startFen }, opts.Chess);
    if (!r.ok) { const e = new Error(r.errors.slice(0, 3).join('; ')); e.code = res.truncated ? 'truncated' : 'invalid'; e.partial = res.text; throw e; }
    return {
      record: { provider, model: provider === 'openai' ? s.openaiModel : s.anthropicModel, createdAt: Date.now(), format: 'structured', data: r.data },
      warnings: r.warnings, truncated: res.truncated,
    };
  }

  /** Text to paste into a web chat: game + analysis + current position. */
  function buildCopyContext(game, username, lang, analysisData, ctx) {
    return buildChatGameContext(game, username, lang, analysisData) + '\n\n' + buildContextBlock(ctx, lang);
  }

  // ---------- Чат без ключа: вопрос для веб-чата и вставка ответа ----------
  const MANUAL = {
    ru: { intro: 'Ты — шахматный тренер. Обсуждаем одну партию. Ответь на вопрос ниже по-русски, кратко, про указанную позицию (шахматного движка у тебя нет — отмечай неуверенность). Ходы — в SAN, легальные в указанной позиции; ссылки на ходы пиши как «N.SAN» / «N...SAN» (например «12...Nxe4!»).',
      game: 'Партия', moves: 'Ходы', fmt: 'Ответь ТОЛЬКО одним JSON-объектом (можно в блоке кода), строго по этой JSON Schema; `message` — Markdown, `variations` — линии для показа на доске (`start_fen` + `moves` в SAN), `arrows` — стрелки (клетки вида "e2"); ненужные массивы — пустые:', q: 'Вопрос', unknown: 'неизвестен' },
    en: { intro: 'You are a chess coach. We are discussing one game. Answer the question below in English, concisely, about the stated position (you have no chess engine, so flag uncertainty). Moves must be SAN, legal in the stated position; refer to moves as "N.SAN" / "N...SAN" (e.g. "12...Nxe4!").',
      game: 'Game', moves: 'Moves', fmt: 'Reply with ONLY a single JSON object (a code block is fine) strictly conforming to this JSON Schema; `message` is Markdown, `variations` are lines to show on the board (`start_fen` + SAN `moves`), `arrows` are board arrows (squares like "e2"); leave unneeded arrays empty:', q: 'Question', unknown: 'unknown' },
  };

  /** Compact "SAN moves" text: "1. e4 e5 2. Nf3 ..." */
  function compactMoves(moves) {
    const out = [];
    (moves || []).forEach((m, i) => out.push(i % 2 === 0 ? `${i / 2 + 1}. ${m}` : m));
    return out.join(' ');
  }

  /** Text for the no-key web-chat step: instruction + compact game + position context + schema + the question. */
  function buildManualQuestion(game, lang, ctx, question) {
    const T = MANUAL[normLang(lang)];
    const g = game || {};
    const head = `${T.game}: ${g.white || '?'} — ${g.black || '?'}${g.result ? ` (${g.result})` : ''}`;
    return [T.intro, '', head, `${T.moves}: ${compactMoves(g.moves)}`, '', buildContextBlock(ctx, lang), '',
      T.fmt, '```json', JSON.stringify(A.CHAT_SCHEMA), '```', '', `${T.q}: ${String(question || '').trim()}`].join('\n');
  }

  /** Pasted web-chat answer -> {ok, parsed, empty}. JSON (fences tolerated) is validated like an API reply; anything else is a Markdown message. */
  function parseManualReply(text, Chess) {
    if (!String(text || '').trim()) return { ok: false, empty: true, parsed: null };
    const r = parseChatText(text, Chess);
    return { ok: r.ok, empty: false, parsed: r.parsed };
  }

  /** Message pair for a manual exchange (same shape as API messages; content is the raw text). */
  function makeManualMessages(question, replyText, parsed) {
    return [
      { role: 'user', content: question, displayText: question, parsed: null },
      { role: 'assistant', content: replyText, displayText: parsed.message, parsed },
    ];
  }

  const isManualProvider = (p) => typeof p === 'string' && p.startsWith('manual-');
  /** 'manual-claude' -> 'anthropic', 'manual-chatgpt' -> 'openai', otherwise as is. */
  const baseProvider = (p) => (p === 'manual-claude' ? 'anthropic' : p === 'manual-chatgpt' ? 'openai' : p);

  return {
    buildManualQuestion, parseManualReply, makeManualMessages, compactMoves, isManualProvider, baseProvider,
    CHAT_SYSTEM, chatSystemPrompt, formatLine, buildChatGameContext, buildContextBlock, makeUserMessage, messagesForApi,
    normalizeChatReply, parseChatText, streamChat, runStructuredAnalysis, buildCopyContext,
  };
});
