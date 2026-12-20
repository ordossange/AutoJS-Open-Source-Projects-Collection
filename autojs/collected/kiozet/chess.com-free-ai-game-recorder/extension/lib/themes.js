/* Темы ошибок: словарь тем (тот же, что в схеме разбора ИИ), ссылки на тренировки lichess, поиск тем по ключевым словам
 * в тексте (RU/EN) и осторожный эвристический разметчик для партий без ИИ-тегов. Чистые функции; Chess передаётся снаружи. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(isNode ? require('./analysis.js') : root.ChessAnalysis);
  if (isNode) module.exports = api;
  else root.ChessThemes = api;
})(typeof self !== 'undefined' ? self : this, function (A) {
  'use strict';

  const THEMES = A.THEMES;

  // Единственное место, где темы привязаны к lichess (https://lichess.org/training/<ключ>).
  // Ключи сверены со списком тем пазлов lichess: fork, pin, skewer, discoveredAttack, doubleCheck, hangingPiece, trappedPiece,
  // backRankMate, mate/mateIn2, deflection, intermezzo, exposedKing, endgame, opening, mix (healthyMix).
  // У lichess нет темы «перегрузка» — ближайшая «deflection» (отвлечение); «mateIn2» — ближайшая тема для угрозы мата.
  // Темы без своей категории ведут на «mix» (смешанные задачи).
  const LICHESS_THEME = {
    fork: 'fork',
    pin: 'pin',
    skewer: 'skewer',
    discovered_attack: 'discoveredAttack',
    double_check: 'doubleCheck',
    hanging_piece: 'hangingPiece',
    trapped_piece: 'trappedPiece',
    back_rank: 'backRankMate',
    mate_threat: 'mateIn2',
    overloading: 'deflection',
    deflection: 'deflection',
    zwischenzug: 'intermezzo',
    king_safety: 'exposedKing',
    pawn_structure: 'mix',
    endgame_technique: 'endgame',
    opening_principles: 'opening',
    time_management: 'mix',
    calculation: 'mix',
    other: 'mix',
  };

  /** URL тренировки lichess для темы или null. */
  function lichessUrl(theme) {
    const k = LICHESS_THEME[theme];
    return k ? 'https://lichess.org/training/' + k : null;
  }

  // Ключевые слова (RU/EN). \p{L}-ограничители вместо \b: \b не понимает кириллицу.
  const W = (s) => new RegExp('(?<![\\p{L}\\p{N}])(?:' + s + ')', 'iu');
  const KEYWORDS = [
    ['fork', W('вилк|fork')],
    ['pin', W('связк|связан\\p{L}* (?:фигур|слон|ферз|конь|ладь)|pin(?:s|ned|ning)?(?![\\p{L}])')],
    ['skewer', W('сквозн\\p{L}* (?:удар|атак|связк)|skewer')],
    ['discovered_attack', W('вскрыт\\p{L}*|discovered')],
    ['double_check', W('двойн\\p{L}* шах|double[- ]check')],
    ['hanging_piece', W('незащищ|висящ|подвис|без защиты|hanging|undefended|unprotected|loose piece|en prise')],
    ['trapped_piece', W('запер\\p{L}*|в ловушк|trapped')],
    ['back_rank', W('последн\\p{L}* горизонтал|слаб\\p{L}* последн|back[- ]rank')],
    ['mate_threat', W('угроз\\p{L}* мат|мат\\p{L}* угроз|mate threat|threat(?:en|ens|ening)? (?:of )?(?:a )?(?:checkmate|mate)')],
    ['overloading', W('перегруз|overload')],
    ['deflection', W('отвлечен|deflect')],
    ['zwischenzug', W('промежуточн\\p{L}* (?:ход|шах|удар)|zwischenzug|intermezzo|in-between move')],
    ['king_safety', W('безопасност\\p{L}* корол|открыт\\p{L}* корол|king safety|exposed king|unsafe king')],
    ['pawn_structure', W('пешечн\\p{L}* структур|сдвоенн\\p{L}* пешк|изолированн\\p{L}* пешк|pawn structure|doubled pawns|isolated pawn')],
    ['endgame_technique', W('техник\\p{L}* эндшпил|endgame technique')],
    ['opening_principles', W('принцип\\p{L}* дебют|opening principle')],
    ['time_management', W('цейтнот|управлен\\p{L}* времен|time trouble|time management|time pressure')],
  ];

  /** Темы, упомянутые в тексте (без повторов, в порядке словаря). */
  function detectThemes(text) {
    const s = String(text == null ? '' : text);
    if (!s) return [];
    return KEYWORDS.filter(([, re]) => re.test(s)).map(([k]) => k);
  }

  // ---------- Эвристика «фигура под боем» ----------
  const VAL = { p: 1, n: 3, b: 3, r: 5, q: 9, k: 0 };

  /** Хотя бы одна фигура (не король) стороны `color` в позиции fen, которую лучший ответ соперника (uci) берёт даром или выгодно.
   * Консервативно: цель взятия — наша фигура (≥ пешки), и она либо не защищена, либо берётся более дешёвой фигурой. */
  function hangsToReply(Chess, fenAfter, replyUci, colorName) {
    const color = colorName === 'white' || colorName === 'w' ? 'w' : 'b';
    if (!replyUci || !/^[a-h][1-8][a-h][1-8]/.test(replyUci)) return false;
    let g;
    try { g = new Chess(fenAfter); } catch (_) { return false; }
    if (typeof g.attackers !== 'function') return false;
    const from = replyUci.slice(0, 2), to = replyUci.slice(2, 4);
    const target = g.get(to), attacker = g.get(from);
    if (!target || !attacker || target.color !== color || attacker.color === color || target.type === 'k') return false;
    const v = VAL[target.type], a = VAL[attacker.type];
    if (g.turn() === color) return false; // после хода пользователя очередь соперника
    const defenders = g.attackers(to, color).length;
    return defenders === 0 || a < v;
  }

  /** Темы для одного хода пользователя по данным движка. ctx: {Chess, fenAfter, color, cls, missedMate, afterBestUci}.
   * Только осторожные случаи: упущенный мат -> mate_threat; ошибка, после которой лучший ответ соперника берёт фигуру даром
   * (или менее ценной фигурой) -> hanging_piece. Иначе []. */
  function heuristicThemes(ctx) {
    if (!ctx) return [];
    if (ctx.missedMate) return ['mate_threat'];
    if (['mistake', 'blunder', 'missed_win'].includes(ctx.cls) && ctx.Chess && hangsToReply(ctx.Chess, ctx.fenAfter, ctx.afterBestUci, ctx.color)) return ['hanging_piece'];
    return [];
  }

  /** Итоговые темы хода: теги ИИ (без «other», если есть что-то точнее), иначе эвристика; пусто = «без темы». */
  function effectiveThemes(aiThemes, heur) {
    const ai = (Array.isArray(aiThemes) ? aiThemes : []).filter((x) => THEMES.includes(x));
    const precise = ai.filter((x) => x !== 'other');
    if (precise.length) return precise;
    if (heur && heur.length) return heur.slice();
    return ai; // возможно ['other'] или []
  }

  return { THEMES, LICHESS_THEME, lichessUrl, KEYWORDS, detectThemes, hangsToReply, heuristicThemes, effectiveThemes };
});
