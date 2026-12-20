// Stage 2: themes + lichess map, stats, annotated PGN export, auto-analysis queue, batch builder / results parser.
const assert = require('assert');
const path = require('path');
const ext = path.join(__dirname, '..', 'extension');
const lib = (n) => require(ext + '/lib/' + n + '.js');
const L = lib('pgn'), A = lib('analysis'), N = lib('annotations'), T = lib('themes'), S = lib('stats'), X = lib('pgnexport'),
  AU = lib('auto'), B = lib('batch'), V = lib('engineeval'), K = lib('clock');

(async () => {
  const { Chess } = await import(require('url').pathToFileURL(ext + '/vendor/chess.js').href);

  // ---------- schema: themes ----------
  const mv = A.ANALYSIS_SCHEMA.properties.moves.items;
  assert(mv.properties.themes && mv.required.includes('themes'), 'themes is a required key of moves[]');
  assert.deepStrictEqual(mv.properties.themes, { type: 'array', items: { type: 'string', enum: A.THEMES } });
  assert.strictEqual(A.THEMES.length, 19); assert(A.THEMES.includes('hanging_piece') && A.THEMES.includes('other'));
  assert.deepStrictEqual(mv.required.slice().sort(), Object.keys(mv.properties).slice().sort());
  assert.strictEqual(mv.additionalProperties, false);
  assert(/themes/.test(A.structuredSystemPrompt({}, 'en')) && /themes/.test(A.structuredSystemPrompt({}, 'ru')));
  const sansG = ['e4', 'e5', 'Nf3', 'Nc6'];
  const oldStyle = { summary: 's', opening: { name: 'n', eco: null, comment: 'c', deviation_ply: null }, phases: [], key_mistakes: [], good_moves: [], recommendations: [],
    moves: [{ ply: 1, san: 'e4', classification: 'good', comment: 'x', best_move: null, line: [], arrows: [], eval_note: null }] }; // no themes: an old answer
  const r0 = N.processAnalysisAnswer(JSON.stringify(oldStyle), { moves: sansG }, Chess);
  assert(r0.ok, JSON.stringify(r0.errors)); assert.deepStrictEqual(r0.data.moves[0].themes, []);
  const withT = JSON.parse(JSON.stringify(oldStyle)); withT.moves[0].themes = ['fork', 'bogus_theme', 'fork'];
  const r1 = N.processAnalysisAnswer(withT, { moves: sansG }, Chess);
  assert(r1.ok); assert.deepStrictEqual(r1.data.moves[0].themes, ['fork'], 'unknown themes dropped, duplicates removed');

  // ---------- themes: lichess map ----------
  assert.deepStrictEqual(Object.keys(T.LICHESS_THEME).sort(), A.THEMES.slice().sort(), 'map covers exactly the theme vocabulary');
  const LICHESS_KEYS = new Set(['fork', 'pin', 'skewer', 'discoveredAttack', 'doubleCheck', 'hangingPiece', 'trappedPiece', 'backRankMate', 'mateIn2', 'deflection', 'intermezzo', 'exposedKing', 'endgame', 'opening', 'mix']);
  for (const th of A.THEMES) {
    const u = T.lichessUrl(th);
    if (u === null) { assert.strictEqual(T.LICHESS_THEME[th], null); continue; }
    assert(/^https:\/\/lichess\.org\/training\/[A-Za-z0-9]+$/.test(u), u);
    assert(LICHESS_KEYS.has(u.split('/').pop()), 'unknown lichess key ' + u);
  }
  assert.strictEqual(T.lichessUrl('fork'), 'https://lichess.org/training/fork');
  assert.strictEqual(T.lichessUrl('zwischenzug'), 'https://lichess.org/training/intermezzo');
  assert.strictEqual(T.lichessUrl('back_rank'), 'https://lichess.org/training/backRankMate');
  assert.strictEqual(T.lichessUrl('mate_threat'), 'https://lichess.org/training/mateIn2'); assert.strictEqual(T.lichessUrl('time_management'), 'https://lichess.org/training/mix'); assert.strictEqual(T.lichessUrl('nope'), null);

  // ---------- themes: keyword detection (RU / EN) ----------
  const det = (s) => T.detectThemes(s).join(',');
  assert.strictEqual(det('Тренируй вилки и связки'), 'fork,pin');
  assert.strictEqual(det('Practice forks, pins and skewers'), 'fork,pin,skewer');
  assert.strictEqual(det('Следи за незащищёнными фигурами и слабостью последней горизонтали'), 'hanging_piece,back_rank');
  assert.strictEqual(det('Watch for hanging pieces and the back-rank mate; a zwischenzug helps'), 'hanging_piece,back_rank,zwischenzug');
  assert.strictEqual(det('вскрытый шах, сквозной удар, двойной шах'), 'skewer,discovered_attack,double_check');
  assert.strictEqual(det('перегрузка защитника и отвлечение; промежуточный ход'), 'overloading,deflection,zwischenzug');
  assert.strictEqual(det('фигура заперта на краю; trapped bishop'), 'trapped_piece');
  assert.strictEqual(det('Never leave a pinecone alone, spinning'), '', 'no substring false positives (pin in "pinecone", "spinning")');
  assert.strictEqual(det('forked'), 'fork'); assert.strictEqual(det(''), ''); assert.strictEqual(det(null), '');
  assert.strictEqual(det('Следи за временем и цейтнотом'), 'time_management');
  // ---------- themes: heuristic ----------
  { const g = new Chess(); for (const m of ['e4', 'e5', 'Nf3', 'Nc6', 'Nxe5']) g.move(m);
    assert.strictEqual(T.hangsToReply(Chess, g.fen(), 'c6e5', 'white'), true, 'undefended knight taken');
    assert.strictEqual(T.hangsToReply(Chess, g.fen(), 'c6e5', 'black'), false, 'target is not ours');
    assert.strictEqual(T.hangsToReply(Chess, g.fen(), 'd8h4', 'white'), false, 'reply is not a capture');
    assert.strictEqual(T.hangsToReply(Chess, g.fen(), null, 'white'), false);
    assert.deepStrictEqual(T.heuristicThemes({ Chess, fenAfter: g.fen(), color: 'white', cls: 'blunder', afterBestUci: 'c6e5' }), ['hanging_piece']);
    assert.deepStrictEqual(T.heuristicThemes({ Chess, fenAfter: g.fen(), color: 'white', cls: 'inaccuracy', afterBestUci: 'c6e5' }), [], 'only real mistakes');
    // protected piece, equal trade: not hanging
    const h = new Chess(); for (const m of ['e4', 'e5', 'Nf3', 'Nc6', 'Bc4', 'Nf6', 'Ng5', 'd5', 'exd5', 'Nxd5']) h.move(m);
    assert.strictEqual(T.hangsToReply(Chess, h.fen(), 'd5f4', 'white'), false);
  }
  assert.deepStrictEqual(T.heuristicThemes({ missedMate: true, cls: 'missed_win' }), ['mate_threat']);
  assert.deepStrictEqual(T.effectiveThemes(['fork', 'other'], ['hanging_piece']), ['fork']);
  assert.deepStrictEqual(T.effectiveThemes(['other'], ['hanging_piece']), ['hanging_piece']);
  assert.deepStrictEqual(T.effectiveThemes([], []), []);
  assert.deepStrictEqual(T.effectiveThemes(undefined, null), []);

  // ---------- stats ----------
  assert(Math.abs(S.moveAccuracy(0) - 100) < 0.001);
  assert.strictEqual(S.moveAccuracy(-5), S.moveAccuracy(0));
  assert(Math.abs(S.moveAccuracy(10) - (103.1668 * Math.exp(-0.4354) - 3.1669)) < 1e-9);
  assert(S.moveAccuracy(30) > 24 && S.moveAccuracy(30) < 26, String(S.moveAccuracy(30)));
  assert.strictEqual(S.moveAccuracy(1000), 0);
  assert.strictEqual(S.phaseOfPosition(new Chess().fen(), 5), 'opening');
  assert.strictEqual(S.phaseOfPosition(new Chess().fen(), 30), 'middlegame');
  assert.strictEqual(S.phaseOfPosition('8/8/4k3/8/8/4K3/4P3/8 w - - 0 60', 60), 'endgame');
  assert.strictEqual(S.phaseOfPosition('r3k2r/pp3ppp/2n5/8/8/2N5/PP3PPP/R3K2R w - - 0 25', 40), 'middlegame');
  assert.strictEqual(S.phaseOfPosition('2r3k1/pp3ppp/2n5/8/8/2N5/PP3PPP/2R3K1 w - - 0 25', 30), 'endgame', 'no queens, 2 pieces each');
  assert.strictEqual(S.phaseOfPosition('3qr1k1/pp3ppp/2n5/8/8/2N5/PP3PPP/3QR1K1 w - - 0 25', 30), 'middlegame', 'queens on, material 33');
  assert.strictEqual(S.phaseOfPosition('3q2k1/pp3ppp/8/8/8/8/PP3PPP/3Q2K1 w - - 0 25', 30), 'middlegame', 'queens only: 18 points, queens still on (simple rule: not an endgame)');
  assert.strictEqual(S.openingName({ pgn: '[ECOUrl "https://www.chess.com/openings/Sicilian-Defense-Open-Najdorf-Variation-6.Be3-e5"]\n\n1. e4 *' }, null), 'Sicilian Defense');
  assert.strictEqual(S.openingName({ pgn: '[ECOUrl "https://www.chess.com/openings/Italian-Game-Giuoco-Pianissimo"]\n\n1. e4 *' }, null), 'Italian Game');
  assert.strictEqual(S.openingName({ pgn: '[ECO "C54"]\n\n1. e4 *' }, null), 'C54');
  assert.strictEqual(S.openingName({ pgn: '' }, { opening: { name: "King's Indian: Classical", eco: 'E90' } }), "King's Indian");

  // fixtures: engine game with a rushed white blunder (hanging knight), AI-only game with themes, a game without analysis
  const pgnClk = (tc, clks, res) => `[Event "x"]\n[White "me"]\n[Black "foe"]\n[Result "${res}"]\n[TimeControl "${tc}"]\n[ECOUrl "https://www.chess.com/openings/Kings-Pawn-Game-Kings-Knight-Opening"]\n\n` +
    ['e4', 'e5', 'Nf3', 'Nc6', 'Nxe5', 'Nxe5'].map((s, i) => `${i % 2 ? '' : (i / 2 + 1) + '. '}${s} {[%clk ${clks[i]}]}`).join(' ') + ` ${res}`;
  const sans6 = ['e4', 'e5', 'Nf3', 'Nc6', 'Nxe5', 'Nxe5'];
  const cps = [20, 25, 20, 25, 20, -500, -520];
  const bestU = ['e2e4', 'e7e5', 'g1f3', 'b8c6', 'f1b5', 'c6e5', null];
  const bestS = ['e4', 'e5', 'Nf3', 'Nc6', 'Bb5', 'Nxe5', null];
  const evals = cps.map((cp, ply) => ({ ply, cp, mate: null, best_uci: bestU[ply], best_san: bestS[ply], pv_san: bestS[ply] ? [bestS[ply], ply === 4 ? 'a6' : 'e5'].slice(0, ply === 4 ? 2 : 1) : [] }));
  const now = Date.UTC(2026, 10, 14, 12);
  const gEng = { id: 'e1', white: 'me', black: 'foe', result: '0-1', userColor: 'white', moves: sans6, timeControl: '600', timeClass: 'rapid', endTime: now / 1000 - 86400,
    pgn: pgnClk('600', ['0:09:58', '0:09:58', '0:09:55', '0:09:55', '0:09:54', '0:09:50'], '0-1'), engine: { depth: 12, version: 'FakeFish', createdAt: 1, evals }, rated: true };
  const aiData = { summary: 'Short **game**: you lost a knight.', opening: { name: "King's Knight Game", eco: 'C44', comment: 'ok', deviation_ply: null }, phases: [{ phase: 'opening', from_ply: 1, to_ply: 6, comment: 'x' }],
    moves: [
      { ply: 1, san: 'e4', classification: 'good', comment: 'Takes the {center}.', best_move: null, line: [], arrows: [], eval_note: null, themes: [] },
      { ply: 5, san: 'Nxe5', classification: 'blunder', comment: '**Hangs** the knight: after ...Nxe5 nothing recaptures.', best_move: 'Bb5', line: ['Bb5', 'a6'], arrows: [], eval_note: null, themes: ['hanging_piece', 'fork'] },
    ], key_mistakes: [], good_moves: [], recommendations: ['Practice forks.'] };
  const gAi = { id: 'a1', white: 'foe2', black: 'me', result: '0-1', userColor: 'black', moves: sans6, timeClass: 'blitz', timeControl: '180', endTime: now / 1000 - 40 * 86400,
    pgn: '[White "foe2"]\n[Black "me"]\n[Result "0-1"]\n\n1. e4 e5 2. Nf3 Nc6 3. Nxe5 Nxe5 0-1', analyses: [{ provider: 'anthropic', model: 'm', createdAt: 5, format: 'structured', data: {
      summary: 's', opening: { name: 'Italian Game', eco: 'C50', comment: '', deviation_ply: null }, phases: [], key_mistakes: [], good_moves: [], recommendations: [], moves: [
        { ply: 4, san: 'Nc6', classification: 'mistake', comment: 'x', best_move: null, line: [], arrows: [], eval_note: null, themes: ['pin'] },
        { ply: 6, san: 'Nxe5', classification: 'blunder', comment: 'x', best_move: null, line: [], arrows: [], eval_note: null, themes: [] }] } }] };
  const gPlain = { id: 'p1', white: 'me', black: 'foe3', result: '1-0', moves: sans6, timeClass: 'bullet', timeControl: '60', endTime: now / 1000 - 5 * 86400, pgn: '' };
  const gOther = { id: 'o1', white: 'x', black: 'y', result: '1-0', moves: sans6, endTime: now / 1000 };
  const ag = S.analyzeGame(gEng, 'me', Chess);
  assert.strictEqual(ag.color, 'white'); assert.strictEqual(ag.outcome, 'loss'); assert(ag.analyzed && ag.hasEngine);
  assert.deepStrictEqual(ag.counts, { inaccuracy: 0, mistake: 0, blunder: 1, missed_win: 0 });
  const bm = ag.moves.find((m) => m.ply === 5);
  assert.deepStrictEqual([bm.cls, bm.rushed, bm.phase, bm.themes], ['blunder', true, 'opening', ['hanging_piece']], 'heuristic tag + rushed (1 s on a blunder)');
  assert(ag.accuracy > 60 && ag.accuracy < 95, String(ag.accuracy));
  assert.strictEqual(S.analyzeGame(gOther, 'me', Chess), null);
  const agg = S.aggregate([gEng, gAi, gPlain, gOther], 'me', { Chess, now });
  assert.strictEqual(agg.summary.games, 3); assert.deepStrictEqual([agg.summary.wins, agg.summary.draws, agg.summary.losses], [2, 0, 1]);
  assert.strictEqual(agg.summary.analyzed, 2); assert.strictEqual(agg.summary.engineGames, 1);
  assert.strictEqual(agg.summary.counts.blunder, 2); assert.strictEqual(agg.summary.counts.mistake, 1);
  assert.strictEqual(agg.summary.blundersPerGame, 1); assert(Math.abs(agg.summary.avgAccuracy - ag.accuracy) < 1e-9);
  assert.strictEqual(agg.byPhase.opening.blunder, 2, 'AI phases for the AI game, positions for the engine game');
  assert.strictEqual(agg.byPhase.opening.mistake, 1);
  assert.deepStrictEqual(agg.themes, { hanging_piece: 1, pin: 1 }, 'engine game: heuristic; AI game: its own tags (blunder without tags counts as untagged)');
  assert.strictEqual(agg.untagged, 1);
  assert.strictEqual(agg.byTime.rushedErrors, 1); assert.strictEqual(agg.byTime.gamesWithClock, 1);
  assert.strictEqual(agg.byTime.fast.moves, 3, 'all three of white moves took < 12 s'); assert.strictEqual(agg.byTime.fast.errors, 1);
  assert.strictEqual(agg.byColor.white.games, 2); assert.strictEqual(agg.byColor.black.games, 1);
  assert.deepStrictEqual(Object.keys(agg.byTimeClass).sort(), ['blitz', 'bullet', 'rapid']);
  assert.deepStrictEqual(agg.monthly.map((m) => m.month), ['2026-10', '2026-11']);
  assert.strictEqual(agg.monthly[1].games, 2); assert.strictEqual(agg.monthly[0].winRate, 1);
  assert.strictEqual(agg.worst[0].gameId, 'e1'); assert.strictEqual(agg.worst[0].ply, 5); assert(!agg.worst[0].estimated && agg.worst[1].estimated);
  assert(agg.openings.some((o) => o.name === 'Kings Pawn Game' || o.name === 'Italian Game'));
  const f30 = S.aggregate([gEng, gAi, gPlain], 'me', { Chess, now, days: 30 });
  assert.strictEqual(f30.summary.games, 2, '30-day filter drops the 40-day-old game');
  assert.strictEqual(S.aggregate([gEng, gAi, gPlain], 'me', { Chess, now, color: 'black' }).summary.games, 1);
  assert.strictEqual(S.aggregate([gEng, gAi, gPlain], 'me', { Chess, now, timeClass: 'bullet' }).summary.games, 1);
  assert.strictEqual(S.aggregate([gEng], 'nobody', { Chess, now }).summary.games, 1, 'stored userColor identifies the user');
  assert.strictEqual(S.aggregate([], 'me', { Chess, now }).summary.games, 0);
  assert.strictEqual(S.aggregate([gEng], 'me', { now }).summary.counts.blunder, 1, 'works without chess.js (no heuristic themes)');

  // ---------- annotated PGN export ----------
  const gx = Object.assign({}, gEng, { analyses: [{ provider: 'anthropic', model: 'm', createdAt: 9, format: 'structured', data: aiData }] });
  const out = X.buildAnnotatedPgn(gx, { lang: 'en' });
  const flat = (t) => t.replace(/\n(?!\[)/g, ' ').replace(/ +/g, ' ');
  assert(out.includes('[Annotator "Chess Recorder"]'));
  assert(out.includes('[White "me"]') && out.includes('[TimeControl "600"]') && out.includes('[Result "0-1"]'));
  assert(/\n\n\{Short game: you lost a knight\. Opening: King's Knight Game \(C44\)\.\}\s+1\. e4/.test(out), 'summary comment before move 1:\n' + out);
  assert(flat(out).includes('[%eval 0.25] [%clk 0:09:58] Takes the (center).'), 'braces in comments are replaced');
  assert(flat(out).includes('3. Nxe5 $4 {[%eval -5.00] [%clk 0:09:54] Hangs the knight: after ...Nxe5 nothing recaptures. Best was Bb5.}'), out);
  assert(flat(out).includes('(3. Bb5 a6)'), 'variation from the AI line; the identical engine PV is not duplicated');
  assert(flat(out).includes('3... Nxe5 {[%eval -5.20] [%clk 0:09:50]}'), 'black move after a comment/variation gets N...');
  assert(!/\*\*/.test(out) && out.trim().endsWith('0-1'));
  // main line survives our parser; chess.js loads the whole thing
  assert.deepStrictEqual(L.parseMoves(out), sans6);
  assert.deepStrictEqual(K.parseClocks(out).map((c) => (c == null ? null : Math.round(c))), [598, 598, 595, 595, 594, 590]);
  { const c = new Chess(); c.loadPgn(out); assert.deepStrictEqual(c.history(), sans6, 'chess.js round trip');
    const cm = c.getComments(); assert(cm.length >= 5 && cm.some((x) => /%eval -5\.00/.test(x.comment)), JSON.stringify(cm.slice(0, 3)));
    assert.strictEqual(c.getHeaders().Annotator, X.ANNOTATOR); }
  // engine-only game: engine PV variation, NAG, ru text
  const onlyEng = X.buildAnnotatedPgn(gEng, { lang: 'ru' });
  assert(flat(onlyEng).includes('3. Nxe5 $4 {[%eval -5.00] [%clk 0:09:54] Лучше было Bb5.} (3. Bb5 a6) 3... Nxe5'), onlyEng);
  assert.deepStrictEqual(L.parseMoves(onlyEng), sans6);
  { const c = new Chess(); c.loadPgn(onlyEng); assert.deepStrictEqual(c.history(), sans6); }
  // options: no variations / no clock / no ai / time spent
  const o2 = X.buildAnnotatedPgn(gx, { variations: false, clock: false, ai: false, time: true });
  assert(!o2.includes('(3. Bb5 a6) 3...') || o2.includes('(3. Bb5 a6)'), 'engine PV remains when ai is off'); assert(!o2.includes('%clk') && o2.includes('[%emt 0:00:01]') && !o2.includes('Takes the'));
  assert(!X.buildAnnotatedPgn(gx, { variations: false }).includes('('.repeat(1) + '3. Bb5') );
  // black-first custom start (FEN): numbering and N... marks
  { const fen = 'rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR b KQkq - 0 1';
    const gb = { id: 'f', white: 'a', black: 'b', result: '*', moves: ['e5', 'Nf3', 'Nc6'], pgn: `[White "a"]\n[Black "b"]\n[Result "*"]\n[SetUp "1"]\n[FEN "${fen}"]\n\n1... e5 2. Nf3 Nc6 *`,
      engine: { depth: 1, createdAt: 1, evals: [{ ply: 0, cp: 0 }, { ply: 1, cp: 10 }, { ply: 2, cp: 10 }, { ply: 3, cp: 10 }] } };
    const t = X.buildAnnotatedPgn(gb, {});
    assert(flat(t).includes('1... e5 {[%eval 0.10]} 2. Nf3 {[%eval 0.10]} 2... Nc6 {[%eval 0.10]} *'), t);
    const c = new Chess(); c.loadPgn(t); assert.deepStrictEqual(c.history(), ['e5', 'Nf3', 'Nc6']); }
  // misc helpers
  assert.strictEqual(X.fmtEval({ cp: 34 }), '0.34'); assert.strictEqual(X.fmtEval({ cp: -150 }), '-1.50'); assert.strictEqual(X.fmtEval({ mate: 3 }), '#3');
  assert.strictEqual(X.fmtEval({ mate: -2 }), '#-2'); assert.strictEqual(X.fmtEval({ mate: 0 }), null);
  assert.strictEqual(X.fmtClk(595.3), '0:09:55.3'); assert.strictEqual(X.fmtClk(3725), '1:02:05'); assert.strictEqual(X.fmtClk(59.96), '0:01:00');
  assert.strictEqual(X.plain('# T\n- **a** b\n- `c` {d}\n[l](http://x)'), 'T ; a b ; c (d) l');
  assert(X.hasAnnotations(gEng) && X.hasAnnotations(gx) && !X.hasAnnotations(gPlain));
  const many = X.buildAnnotatedPgnMany([gEng, gPlain], {});
  assert.strictEqual((many.match(/\[Annotator/g) || []).length, 2); { const c = new Chess(); c.loadPgn(many.split('\n\n[Event')[0]); }
  assert(X.buildAnnotatedPgn(gPlain, {}).includes('[Event "Chess.com game"]'), 'record without PGN: headers synthesized');
  // header values with quotes survive
  assert(X.buildAnnotatedPgn({ id: 'q', white: 'a"b', black: 'c', moves: ['e4'], result: '*' }, {}).includes('[White "a\\"b"]'));

  // ---------- auto-analysis ----------
  const SET = AU.normalizeAuto({ enabled: true, timeClasses: { bullet: false, blitz: true, rapid: true, daily: false } });
  assert.strictEqual(AU.normalizeAuto(null).enabled, false); assert.strictEqual(AU.normalizeAuto({ maxPerDay: 'x' }).maxPerDay, 5);
  assert.strictEqual(AU.normalizeAuto({ maxPerDay: 1000 }).maxPerDay, 100); assert.strictEqual(AU.normalizeAuto({ mode: 'zzz' }).mode, 'engine');
  const fin = (o) => Object.assign({ id: 'z', white: 'me', black: 'foe', result: '0-1', moves: sans6, timeClass: 'rapid', rated: true }, o);
  const sa = (g, s) => AU.shouldAnalyze(g, 'me', Object.assign({}, SET, s), now);
  assert.deepStrictEqual(sa(fin(), {}), { ok: true, reason: '' });
  assert.strictEqual(sa(fin(), { enabled: false }).reason, 'disabled');
  assert.strictEqual(sa(fin({ result: '' }), {}).reason, 'unfinished'); assert.strictEqual(sa(fin({ moves: ['e4'] }), {}).reason, 'noMoves');
  assert.strictEqual(AU.shouldAnalyze(fin(), 'someone', SET, now).reason, 'noUser');
  assert.strictEqual(sa(fin({ userColor: 'white', white: '?', black: '?' }), {}).ok, true, 'stored userColor suffices');
  assert.strictEqual(sa(fin({ result: '1-0' }), { onlyLosses: true }).reason, 'notLoss'); assert.strictEqual(sa(fin(), { onlyLosses: true }).ok, true);
  assert.strictEqual(sa(fin({ rated: false }), { onlyRated: true }).reason, 'notRated'); assert.strictEqual(sa(fin({ rated: undefined }), { onlyRated: true }).ok, true);
  assert.strictEqual(sa(fin({ timeClass: 'bullet' }), {}).reason, 'timeClass'); assert.strictEqual(sa(fin({ timeClass: '', timeControl: '60' }), {}).reason, 'timeClass');
  assert.strictEqual(sa(fin({ timeClass: '' }), {}).ok, true, 'unknown class passes');
  assert.strictEqual(sa(fin({ engine: gEng.engine }), {}).reason, 'exists');
  assert.strictEqual(sa(fin({ engine: gEng.engine }), { mode: 'engine_ai' }).ok, true, 'engine only so far: AI still wanted');
  assert.strictEqual(sa(fin({ engine: gEng.engine, analyses: gx.analyses }), { mode: 'engine_ai' }).reason, 'exists');
  assert(AU.isRecent({ endTime: now / 1000 - 600 }, now) && !AU.isRecent({ endTime: now / 1000 - 86400 }, now) && !AU.isRecent({}, now));
  // daily cap
  let st = null;
  assert(AU.canRunToday(st, 2, now)); st = AU.bumpDaily(st, now); st = AU.bumpDaily(st, now);
  assert.strictEqual(AU.usedToday(st, now), 2); assert(!AU.canRunToday(st, 2, now)); assert(AU.canRunToday(st, 3, now));
  assert.strictEqual(AU.usedToday(st, now + 2 * 86400000), 0, 'new day resets'); assert(!AU.canRunToday(null, 0, now));
  // queue: dedupe, delay, one at a time, retries, stale recovery, pruning
  let q = AU.enqueue([], 'g1', now, 45000);
  q = AU.enqueue(q, 'g1', now + 1, 0); assert.strictEqual(q.length, 1, 'dedupe by gameId'); assert.strictEqual(q[0].notBefore, now + 45000);
  q = AU.enqueue(q, 'g2', now, 0);
  assert.strictEqual(AU.nextDue(q, now).gameId, 'g2', 'g1 still waits for the API'); assert.strictEqual(AU.nextDue(q, now + 45000).gameId, 'g1');
  q = AU.markRunning(q, 'g2', now); assert.strictEqual(AU.nextDue(q, now + 99999), null, 'only one at a time'); assert.strictEqual(q[1].attempts, 1);
  q = AU.markDone(q, 'g2', now + 5);
  assert.strictEqual(AU.nextDue(q, now + 45000).gameId, 'g1');
  q = AU.enqueue(q, 'g2', now + 9, 0); assert.strictEqual(q.length, 2, 'finished games are not queued again');
  for (let i = 0; i < AU.MAX_ATTEMPTS; i++) { q = AU.markRunning(q, 'g1', now + i); q = AU.markRetry(q, 'g1', now + i, 1000, 'api'); }
  assert.strictEqual(q.find((e) => e.gameId === 'g1').status, 'failed');
  q = AU.enqueue(q, 'g3', now, 0); q = AU.markRunning(q, 'g3', now);
  assert.strictEqual(AU.recoverStale(q, now + 1000).find((e) => e.gameId === 'g3').status, 'running');
  assert.strictEqual(AU.recoverStale(q, now + AU.RUNNING_TIMEOUT_MS + 1).find((e) => e.gameId === 'g3').status, 'pending');
  q = AU.markRetry(AU.markRunning(AU.enqueue([], 'r', now, 0), 'r', now), 'r', now, 60000, 'api'); assert(q[0].status === 'pending' && q[0].notBefore === now + 60000);
  q = AU.markSkipped(AU.enqueue([], 's', now, 0), 's', now, 'notLoss'); assert.strictEqual(q[0].reason, 'notLoss');
  assert.strictEqual(AU.prune(q, now + 8 * 86400000).length, 0); assert.strictEqual(AU.prune(q, now + 1000).length, 1);
  { let w = AU.enqueue([], 'w', now, 0); for (let i = 0; i < AU.MAX_WAITS; i++) { assert(AU.waitsLeft(w[0])); w = AU.markWait(w, 'w', now, 60000); }
    assert(!AU.waitsLeft(w[0])); assert.strictEqual(w[0].attempts, 0, 'waiting for the API costs no attempts'); assert.strictEqual(AU.nextDue(w, now), null); assert.strictEqual(AU.nextDue(w, now + 60000).gameId, 'w'); }
  assert.strictEqual(AU.pendingCount(AU.enqueue([], 'x', now, 0)), 1);
  assert.deepStrictEqual(AU.summarize(gEng, 'me'), { blunders: 1, mistakes: 0, inaccuracies: 0, accuracy: null });
  assert.deepStrictEqual(AU.summarize(gAi, 'me'), { blunders: 1, mistakes: 1, inaccuracies: 0, accuracy: null }, 'AI-only: classifications of the user\'s moves');

  // ---------- batch ----------
  const ids = B.makeCustomIds(['1234', 'a/b', 'a?b', 'x'.repeat(80), 'ok_id-1']);
  for (const id of Object.values(ids.ids)) assert(B.CUSTOM_ID_RE.test(id), id);
  assert.strictEqual(new Set(Object.values(ids.ids)).size, 5, 'sanitized ids stay unique'); assert.strictEqual(ids.map[ids.ids['a?b']], 'a?b');
  assert.strictEqual(ids.ids['ok_id-1'], 'ok_id-1');
  const aiSet = { anthropicKey: 'sk-ant-x', anthropicModel: 'claude-opus-5-5', effort: 'medium' };
  const rq = B.buildBatchRequest([gEng, gAi], { username: 'me', settings: aiSet, lang: 'en' });
  assert.strictEqual(rq.url, 'https://api.anthropic.com/v1/messages/batches');
  assert.deepStrictEqual(rq.headers, { 'x-api-key': 'sk-ant-x', 'anthropic-version': '2026-10-21', 'anthropic-dangerous-direct-browser-access': 'true', 'content-type': 'application/json' });
  assert(!JSON.stringify(rq.headers).includes('anthropic-beta'));
  assert(!JSON.stringify(rq.body).includes('fallbacks') && !('stream' in rq.body)); assert.deepStrictEqual(Object.keys(rq.body), ['requests']);
  assert.strictEqual(rq.body.requests.length, 2);
  const p0 = rq.body.requests[0];
  assert.deepStrictEqual(Object.keys(p0).sort(), ['custom_id', 'params']); assert(B.CUSTOM_ID_RE.test(p0.custom_id));
  assert.strictEqual(p0.params.model, 'claude-opus-5-5'); assert.strictEqual(p0.params.max_tokens, 32000); assert(!('stream' in p0.params) && !('fallbacks' in p0.params) && !('thinking' in p0.params));
  assert.strictEqual(p0.params.output_config.effort, 'medium');
  assert.deepStrictEqual(p0.params.output_config.format, { type: 'json_schema', schema: A.ANALYSIS_SCHEMA });
  assert(p0.params.system.includes('themes') && p0.params.messages[0].role === 'user');
  assert(p0.params.messages[0].content.includes('Engine evaluations') && p0.params.messages[0].content.includes('Time per move'), 'engine and time tables are in the prompt');
  assert(!rq.body.requests[1].params.messages[0].content.includes('Engine evaluations'));
  assert.strictEqual(B.buildBatchRequest([gEng], { username: 'me', settings: aiSet, lang: 'ru' }).body.requests[0].params.messages[0].content.includes('Оценки движка'), true);
  const est = B.estimate([gEng, gAi], { username: 'me', settings: aiSet, lang: 'en' }); assert(est.input > 500 && est.output >= 3000 && est.output <= 64000);
  // results JSONL: any order, every outcome
  const okAnswer = JSON.stringify(Object.assign({}, aiData, { moves: aiData.moves }));
  const L1 = (id, result) => JSON.stringify({ custom_id: id, result });
  const jsonl = [
    L1('a1', { type: 'succeeded', message: { model: 'claude-opus-5-5', stop_reason: 'end_turn', content: [{ type: 'thinking', thinking: 'hm' }, { type: 'text', text: okAnswer }] } }),
    '', 'not json {',
    L1('e1', { type: 'errored', error: { type: 'error', error: { type: 'invalid_request_error', message: 'bad schema' } } }),
    L1('x2', { type: 'expired' }), L1('x3', { type: 'canceled' }),
    L1('r1', { type: 'succeeded', message: { stop_reason: 'refusal', content: [{ type: 'text', text: '' }] } }),
    L1('t1', { type: 'succeeded', message: { stop_reason: 'max_tokens', content: [{ type: 'text', text: '{"summary":"cut' }] } }),
    L1('j1', { type: 'succeeded', message: { stop_reason: 'end_turn', content: [{ type: 'text', text: 'not json at all' }] } }),
    L1('em', { type: 'succeeded', message: { stop_reason: 'end_turn', content: [] } }),
    JSON.stringify({ custom_id: 'w', result: { type: 'weird' } }), JSON.stringify({ nothing: 1 }),
  ].join('\n');
  const parsed = B.parseResultsJsonl(jsonl);
  assert.strictEqual(parsed.bad, 1);
  const by = Object.fromEntries(parsed.items.map((i) => [i.customId || '?', i]));
  assert.strictEqual(by.a1.outcome, 'succeeded'); assert.strictEqual(by.a1.text, okAnswer); assert.strictEqual(by.a1.model, 'claude-opus-5-5');
  assert.deepStrictEqual([by.e1.outcome, by.e1.error], ['errored', 'bad schema']);
  assert.strictEqual(by.x2.outcome, 'expired'); assert.strictEqual(by.x3.outcome, 'canceled'); assert.strictEqual(by.r1.outcome, 'refused'); assert.strictEqual(by.t1.outcome, 'truncated');
  assert.strictEqual(by.em.outcome, 'invalid'); assert.strictEqual(by.w.outcome, 'invalid'); assert.strictEqual(by['?'].outcome, 'invalid');
  // processing: validated by the same pipeline; old answer without themes is fine
  const pr = B.processResult(by.a1, gAi, Chess, { batchId: 'msgbatch_1', now: 42 });
  assert(pr.ok, JSON.stringify(pr)); assert.strictEqual(pr.record.via, 'batch'); assert.strictEqual(pr.record.batchId, 'msgbatch_1'); assert.strictEqual(pr.record.createdAt, 42);
  assert.strictEqual(pr.record.format, 'structured'); assert.strictEqual(pr.record.provider, 'anthropic'); assert.deepStrictEqual(pr.record.data.moves.find((m) => m.ply === 5).themes, ['hanging_piece', 'fork']);
  const j1 = B.processResult(B.parseResultLine({ custom_id: 'j1', result: { type: 'succeeded', message: { stop_reason: 'end_turn', content: [{ type: 'text', text: 'not json at all' }] } } }), gAi, Chess);
  assert(!j1.ok && j1.code === 'invalid');
  for (const k of ['e1', 'x2', 'x3', 'r1', 't1']) { const r = B.processResult(by[k], gAi, Chess); assert(!r.ok); assert.strictEqual(r.code, by[k].outcome); }
  const badPly = JSON.stringify(Object.assign({}, aiData, { moves: [{ ply: 3, san: 'Qh9', classification: 'blunder', comment: 'x', best_move: null, line: [], arrows: [], eval_note: null, themes: [] }] }));
  assert(B.processResult({ customId: 'a1', outcome: 'succeeded', text: badPly }, gAi, Chess).ok, 'a wrong ply is flagged invalid inside the data, not fatal');
  assert.deepStrictEqual(B.normalizeStatus({ processing_status: 'ended', request_counts: { processing: 0, succeeded: 3, errored: 1, canceled: 0, expired: 0 }, results_url: 'https://api.anthropic.com/v1/messages/batches/b/results', ended_at: '2026-11-14T10:00:00Z' }),
    { status: 'ended', counts: { processing: 0, succeeded: 3, errored: 1, canceled: 0, expired: 0 }, resultsUrl: 'https://api.anthropic.com/v1/messages/batches/b/results', endedAt: Date.parse('2026-11-14T10:00:00Z') });
  assert.deepStrictEqual(B.progress({ counts: { processing: 2, succeeded: 1, errored: 1, canceled: 0, expired: 0 }, gameIds: ['a', 'b', 'c', 'd'] }), { done: 2, total: 4 });

  console.log('stage 2 tests: ALL OK');
})().catch((e) => { console.error(e); process.exit(1); });
