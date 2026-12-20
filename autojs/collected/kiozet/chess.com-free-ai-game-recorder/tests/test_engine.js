// Engine (UCI parsing, queue, win%), classification, clocks, puzzles, merge, prompts. chess.js is ESM -> async IIFE.
const assert = require('assert');
const path = require('path');
const ext = path.join(__dirname, '..', 'extension');
const L = require(ext + '/lib/pgn.js'), E = require(ext + '/lib/engine.js'), V = require(ext + '/lib/engineeval.js'),
  K = require(ext + '/lib/clock.js'), P = require(ext + '/lib/puzzles.js'), A = require(ext + '/lib/analysis.js'), C = require(ext + '/lib/chat.js');

// ----- UCI parsing -----
const i1 = E.parseInfo('info depth 14 seldepth 20 multipv 1 score cp -34 nodes 1234 nps 100000 hashfull 1 tbhits 0 time 55 pv e2e4 e7e5 g1f3');
assert.deepStrictEqual([i1.depth, i1.multipv, i1.cp, i1.mate, i1.pv], [14, 1, -34, null, ['e2e4', 'e7e5', 'g1f3']]);
const i2 = E.parseInfo('info depth 9 multipv 2 score mate -3 nodes 5 pv a1a8 g8h7');
assert.deepStrictEqual([i2.multipv, i2.cp, i2.mate, i2.pv.length], [2, null, -3, 2]);
assert.strictEqual(E.parseInfo('info depth 8 score cp 12 lowerbound pv e2e4').bound, 'lower');
assert.strictEqual(E.parseInfo('info depth 8 currmove e2e4 currmovenumber 1'), null);
assert.strictEqual(E.parseInfo('info string NNUE evaluation using nn.bin'), null);
assert.strictEqual(E.parseInfo('bestmove e2e4'), null);
assert.strictEqual(E.parseInfo('info depth 0 score mate 0').mate, 0);
assert.deepStrictEqual(E.parseBestmove('bestmove e7e8q ponder a1a2'), { best: 'e7e8q', ponder: 'a1a2' });
assert.deepStrictEqual(E.parseBestmove('bestmove (none)'), { best: null, ponder: null });
assert.strictEqual(E.parseBestmove('info depth 1'), null);
// perspective
assert.deepStrictEqual(E.toWhite({ cp: 100, mate: null }, 'b'), { cp: -100, mate: null });
assert.deepStrictEqual(E.toWhite({ cp: null, mate: 2 }, 'b'), { cp: null, mate: -2 });
assert.deepStrictEqual(E.toWhite({ cp: null, mate: 0 }, 'w'), { cp: null, mate: 0 });
// win% (lichess): 0 -> 50, +100 -> ~59.1, symmetric, mate -> 0/100, clamped at +-1000
assert.strictEqual(E.winPercent(0, null), 50);
assert(Math.abs(E.winPercent(100, null) - 59.1) < 0.1);
assert(Math.abs(E.winPercent(-100, null) + E.winPercent(100, null) - 100) < 1e-9);
assert.strictEqual(E.winPercent(null, 3), 100); assert.strictEqual(E.winPercent(null, -1), 0);
assert.strictEqual(E.winPercent(null, 0, 'black'), 0);
assert.strictEqual(E.winPercent(5000, null), E.winPercent(1000, null));

// ----- fake UCI worker: queue, abort, normalisation -----
function fakeWorker(script) {
  const w = {
    log: [], onmessage: null, terminated: false, fen: null,
    emit(line) { setTimeout(() => w.onmessage && w.onmessage({ data: line }), 1); },
    postMessage(cmd) {
      w.log.push(cmd);
      if (cmd === 'uci') { w.emit('id name FakeFish 1'); w.emit('uciok'); }
      else if (cmd === 'isready') w.emit('readyok');
      else if (cmd.startsWith('position fen ')) w.fen = cmd.slice(13);
      else if (cmd.startsWith('go')) {
        const sc = script(w.fen, cmd);
        if (sc.hang) { w.hang = true; return; }
        for (const l of sc.lines) w.emit(l);
        w.emit('bestmove ' + sc.best);
      } else if (cmd === 'stop' && w.hang) { w.hang = false; w.emit('bestmove e2e4'); }
    },
    terminate() { w.terminated = true; },
  };
  return w;
}
(async () => {
  const W0 = 'rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1', B1 = 'rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR b KQkq - 0 1';
  let w;
  const eng = E.createEngine({ createWorker: () => (w = fakeWorker((fen, cmd) => {
    if (fen === W0) return { lines: ['info depth 5 score cp 20 pv e2e4', 'info depth 10 score cp 25 pv e2e4 e7e5'], best: 'e2e4' };
    if (fen === B1) return { lines: ['info depth 10 score cp 30 pv e7e5 g1f3'], best: 'e7e5' };
    if (fen === 'HANG') return { hang: true };
    return { lines: ['info depth 3 score mate -2 pv a7a8q'], best: 'a7a8q' };
  })) });
  const [r1, r2, r3] = await Promise.all([eng.analyze(W0, { depth: 10 }), eng.analyze(B1, { depth: 10 }), eng.analyze('x y z', { movetime: 100 })]);
  assert.strictEqual(r1.score.cp, 25); assert.deepStrictEqual(r1.pv, ['e2e4', 'e7e5']); assert.strictEqual(r1.bestUci, 'e2e4'); assert.strictEqual(r1.depth, 10);
  assert.strictEqual(r2.score.cp, -30, 'black to move: score flipped to white perspective');
  assert.strictEqual(r3.turn, 'y' === 'b' ? 'b' : 'w'); // 'x y z' is not a FEN: treated as white to move
  assert.strictEqual(eng.version(), 'FakeFish 1');
  const goIdx = w.log.filter((c) => c.startsWith('go'));
  assert.deepStrictEqual(goIdx, ['go depth 10', 'go depth 10', 'go movetime 100'], 'jobs are serialised in order');
  assert(w.log.indexOf('position fen ' + B1) > w.log.indexOf('go depth 10'));
  // abort of a running job -> stop + AbortError, then the queue continues
  const ctl = new AbortController();
  const hung = eng.analyze('HANG', { depth: 20, signal: ctl.signal });
  const after = eng.analyze(W0, { depth: 10 });
  const ctl2 = new AbortController();
  const queued = eng.analyze(B1, { depth: 10, signal: ctl2.signal });
  const settled = [hung, queued].map((p) => p.then(() => null, (e) => e)); // observe rejections right away
  await new Promise((r) => setTimeout(r, 20));
  ctl2.abort(); ctl.abort();
  assert((await settled[0]).name === 'AbortError' && (await settled[1]).name === 'AbortError');
  assert.strictEqual((await after).score.cp, 25);
  assert(w.log.includes('stop'));
  await assert.rejects(eng.analyze(W0, { signal: AbortSignal.abort() }), (e) => e.name === 'AbortError');
  eng.terminate(); assert(w.terminated);
  await assert.rejects(eng.analyze(W0, {}));
  // worker that never answers uciok -> init error would be a timeout; a throwing factory rejects at once
  const bad = E.createEngine({ createWorker: () => { throw new Error('no worker'); } });
  await assert.rejects(bad.analyze(W0, {}), /no worker/);

  // ----- classification (lichess thresholds on win% loss) -----
  const { Chess } = await import(require('url').pathToFileURL(ext + '/vendor/chess.js').href);
  const sans = ['e4', 'e5', 'Nf3', 'Nc6', 'Bc4', 'Nf6', 'Ng5', 'Bc5', 'Nxf7', 'Bxf2+'];
  const cps = [20, 30, 25, 30, 35, -150, -120, 40, 500, 480, 300];
  const best = ['e2e4', 'e7e5', 'g1f3', 'b8c6', 'f1c4', 'g8f6', 'f3g5', 'd7d5', 'g5f7', 'c5f2', null];
  const bestSan = ['e4', 'e5', 'Nf3', 'Nc6', 'Bc4', 'Nf6', 'Ng5', 'd5', 'Nxf7', 'Bxf2+', null];
  const evals = cps.map((cp, ply) => ({ ply, cp, mate: null, best_uci: best[ply], best_san: bestSan[ply], pv_san: bestSan[ply] ? [bestSan[ply]] : [] }));
  const cl = V.classifyGame(evals, sans, 'white');
  const clsOf = cl.map((c) => (c ? c.cls : null));
  assert.strictEqual(cl.length, 11);
  assert.strictEqual(clsOf[5], 'inaccuracy', 'Bc4: 55% -> 36.5% = -18.6 pts');
  assert.strictEqual(clsOf[8], 'blunder', 'Bc5: black 46% -> 13.7%');
  assert.strictEqual(clsOf[6], '', 'improving move is not an error');
  assert(cl[8].loss >= 30 && cl[8].bestSan === 'd5' && !cl[8].best && cl[1].best);
  assert(cl[5].loss >= V.THRESH.inaccuracy && cl[5].loss < V.THRESH.mistake);
  // thresholds exactly: build a pair with a given win% loss
  const pairLoss = (cpBefore, cpAfter) => V.classifyGame([{ ply: 0, cp: cpBefore, mate: null }, { ply: 1, cp: cpAfter, mate: null }], ['e4'], 'white')[1];
  assert.strictEqual(pairLoss(0, -60).cls, '');           // ~7 pts
  assert.strictEqual(pairLoss(0, -100).cls, ''); // 9.1 points: just below the inaccuracy threshold
  { // boundaries are checked through win% differences, not magic cp numbers
    for (const [a, b] of [[0, -110], [0, -120], [0, -230], [0, -240], [0, -400], [0, -600]]) {
      const loss = E.winPercent(a, null) - E.winPercent(b, null), c = pairLoss(a, b);
      const want = loss >= 30 ? 'blunder' : loss >= 20 ? 'mistake' : loss >= 10 ? 'inaccuracy' : '';
      assert.strictEqual(c.cls, want, `loss ${loss.toFixed(1)}`);
    }
  }
  // mover's perspective: black's classification uses black's chances
  const bl = V.classifyGame([{ ply: 0, cp: 0, mate: null }, { ply: 1, cp: 0, mate: null }, { ply: 2, cp: 400, mate: null }], ['e4', 'a6'], 'white');
  assert.strictEqual(bl[2].cls, 'blunder'); assert.strictEqual(bl[1].cls, '');
  // missed mate
  const mm = V.classifyGame([{ ply: 0, cp: null, mate: 3, best_san: 'Qh7#' }, { ply: 1, cp: 150, mate: null }], ['Qa1'], 'white')[1];
  assert.strictEqual(mm.cls, 'missed_win'); assert(mm.missedMate);
  const keep = V.classifyGame([{ ply: 0, cp: null, mate: 3 }, { ply: 1, cp: null, mate: 2 }], ['Qa1'], 'white')[1];
  assert.strictEqual(keep.cls, '', 'a shorter mate is not a miss');
  assert.strictEqual(V.classifyGame([{ ply: 0, cp: null, mate: -3 }, { ply: 1, cp: 150, mate: null }], ['Qa1'], 'white')[1].cls, '', 'being mated then escaping is no error');
  assert.strictEqual(V.fmtScorePlain({ cp: 130 }), '+1.3'); assert.strictEqual(V.fmtScorePlain({ cp: -210 }), '-2.1');
  assert.strictEqual(V.fmtScorePlain({ cp: null, mate: -3 }), '-M3'); assert.strictEqual(V.fmtScorePlain({ mate: 0, won: 'black' }), '0-1');
  assert.strictEqual(V.cpEquiv({ cp: 250 }, 'black'), -250); assert.strictEqual(V.cpEquiv({ mate: 2 }, 'white'), 1000);

  // ----- analyzeGame with a scripted engine (terminal positions skip the engine) -----
  const fm = new Chess(); for (const m of ['f3', 'e5', 'g4', 'Qh4#']) fm.move(m);
  const fens = []; { const g = new Chess(); fens.push(g.fen()); for (const m of ['f3', 'e5', 'g4', 'Qh4#']) { g.move(m); fens.push(g.fen()); } }
  let calls = 0, newGames = 0, prog = [];
  const scripted = {
    newGame: async () => { newGames++; },
    analyze: async (fen, o) => { calls++; return { score: { cp: 10 * calls, mate: null }, pv: fen.split(' ')[1] === 'w' ? ['e2e4', 'e7e5'] : ['e7e5'], bestUci: fen.split(' ')[1] === 'w' ? 'e2e4' : 'e7e5', depth: o.depth }; },
  };
  const gev = await E.analyzeGame({ engine: scripted, fens, Chess, depth: 11, onProgress: (d, n) => prog.push(d + '/' + n) });
  assert.strictEqual(gev.length, 5); assert.strictEqual(calls, 4); assert.strictEqual(newGames, 1);
  assert.deepStrictEqual(prog, ['1/5', '2/5', '3/5', '4/5', '5/5']);
  assert.deepStrictEqual([gev[4].mate, gev[4].won, gev[4].best_uci], [0, 'black', null]);
  assert.strictEqual(gev[0].best_san, 'e4'); assert.deepStrictEqual(gev[0].pv_san, ['e4', 'e5']);
  assert.strictEqual(V.whiteWin(gev[4]), 0);
  assert.deepStrictEqual(E.uciToSan(Chess, fens[0], ['e2e4', 'e7e5', 'a1a8', 'g1f3']), ['e4', 'e5']);
  await assert.rejects(E.analyzeGame({ engine: scripted, fens, Chess, signal: AbortSignal.abort() }), (e) => e.name === 'AbortError');

  // ----- clocks -----
  const pgn = `[Event "x"]\n[White "a"]\n[Black "b"]\n[TimeControl "180+2"]\n\n1. e4 {[%clk 0:03:01.5]} 1... e5 {[%clk 0:03:00.9]} 2. Nf3 {[%clk 0:03:00]} (2. Nc3 {[%clk 0:00:01]} Nf6) 2... Nc6 {[%clk 0:02:59.5]} 3. Bb5 {[%clk 1:00:00]} 3... a6 4. Ba4 {[%clk 0:02:30]} 1-0`;
  const clocks = K.parseClocks(pgn);
  assert.deepStrictEqual(clocks, [181.5, 180.9, 180, 179.5, 3600, null, 150]);
  assert.strictEqual(K.parseClockText('{[%clk 0:10:04.9]}'), 604.9);
  assert.strictEqual(K.parseClockText('[%clk 9:05]'), 545);
  assert.strictEqual(K.parseClockText('no clock'), null);
  assert.deepStrictEqual(K.parseTimeControl('180+2'), { base: 180, inc: 2 });
  assert.deepStrictEqual(K.parseTimeControl('600'), { base: 600, inc: 0 });
  assert.strictEqual(K.parseTimeControl('1/86400'), null); assert.strictEqual(K.parseTimeControl(''), null);
  const sp = K.timeSpent(clocks.slice(0, 4), '180+2');
  assert.deepStrictEqual(sp, [0.5, 1.1, 3.5, 3.4], 'spent = previous clock of the same side - clock + increment; first moves count from the base time');
  assert.deepStrictEqual(K.timeSpent([595, 598, 590, 597], '600'), [5, 2, 5, 1]);
  const spGap = K.timeSpent([595, null, 590, 597], '600'); assert.deepStrictEqual(spGap, [5, null, 5, null]); // a missing clock: no guessing
  const ti = K.timeInfo({ pgn, timeControl: '180+2' });
  assert(ti.has && ti.base === 180 && ti.inc === 2 && ti.spent.length === 7);
  assert(!K.timeInfo({ pgn: '1. e4 e5 2. Nf3' }).has && K.timeInfo({}).spent.length === 0);
  assert.strictEqual(K.timeInfo({ pgn: pgn.replace('[TimeControl "180+2"]', '[TimeControl "1/86400"]') }).base, null);
  assert.strictEqual(K.formatSpent(5.66), '5.7'); assert.strictEqual(K.formatSpent(23.4), '23'); assert.strictEqual(K.formatSpent(75), '1:15');
  assert.strictEqual(K.formatClock(595.3), '9:55'); assert.strictEqual(K.formatClock(3725), '1:02:05');
  assert.strictEqual(K.rushThreshold(600), 12); assert.strictEqual(K.rushThreshold(60), 3); assert.strictEqual(K.rushThreshold(null), 3);
  assert(K.isRushed(2, 180, 'blunder') && K.isRushed(11, 600, 'mistake') && !K.isRushed(13, 600, 'mistake') && !K.isRushed(1, 600, 'inaccuracy') && !K.isRushed(null, 600, 'blunder'));
  const tt = K.timeTable({ pgn, timeControl: '180+2', moves: ['e4', 'e5', 'Nf3', 'Nc6', 'Bb5', 'a6', 'Ba4'] }, 'en');
  assert(tt.includes('ply 1: e4, 0.5s, 3:02 left') && tt.includes('ply 4: Nc6, 3.4s') && !tt.includes('ply 6'));
  assert.strictEqual(K.timeTable({ pgn: '1. e4 e5', moves: ['e4', 'e5'] }, 'en'), '');

  // ----- puzzles from a game with engine data (user = black) -----
  const game = { id: 'g1', white: 'foe', black: 'me', result: '1-0', userColor: 'black', moves: sans, endTime: 1000, engine: { depth: 12, version: 'FakeFish 1', createdAt: 5, evals } };
  const pz = P.buildPuzzles([game], Chess, 'me');
  assert.strictEqual(pz.length, 1);
  const p = pz[0];
  assert.strictEqual(p.id, 'g1:8'); assert.strictEqual(p.side, 'black'); assert.strictEqual(p.source, 'engine'); assert.strictEqual(p.cls, 'blunder');
  assert.strictEqual(p.solutionSan, 'd5'); assert.strictEqual(p.solutionUci, 'd7d5'); assert.strictEqual(p.playedSan, 'Bc5');
  { const g = new Chess(); for (const m of sans.slice(0, 7)) g.move(m); assert.strictEqual(p.fen, g.fen()); assert(p.fen.split(' ')[1] === 'b'); }
  assert.strictEqual(P.phaseOf(p.fen, 8), 'opening'); assert.strictEqual(P.phaseOf('8/8/4k3/8/8/4K3/4P3/8 w - - 0 60', 60), 'endgame');
  assert.strictEqual(P.phaseOf('r3k2r/pp3ppp/2n5/8/8/2N5/PP3PPP/R3K2R w - - 0 25', 40), 'middlegame');
  assert.strictEqual(P.buildPuzzles([game], Chess, 'foe').length, 0, 'white user: his only error is an inaccuracy, which is not a puzzle');
  assert.strictEqual(P.buildPuzzles([Object.assign({}, game, { userColor: undefined })], Chess, 'nobody').length, 0, 'unknown user: no puzzles');
  assert.strictEqual(P.buildPuzzles([game], Chess, 'nobody').length, 1, 'stored userColor is used when the name does not match');
  // AI source: structured analysis, solution validated for legality; engine data wins when present
  const aiGame = Object.assign({}, game, { engine: undefined, analyses: [{ provider: 'x', model: 'm', createdAt: 1, format: 'structured', data: { moves: [
    { ply: 8, san: 'Bc5', classification: 'mistake', comment: 'Hangs f7.', best_move: 'd5', line: ['d5', 'exd5'] },
    { ply: 6, san: 'Nf6', classification: 'blunder', comment: 'illegal suggestion', best_move: 'Qh8', line: [] },
    { ply: 2, san: 'e5', classification: 'good', comment: 'ok', best_move: 'e5', line: [] },
    { ply: 4, san: 'Nc6', classification: 'mistake', comment: 'same move', best_move: 'Nc6', line: ['Nc6'] },
  ] } }] });
  const pa = P.buildPuzzles([aiGame], Chess, 'me');
  assert.strictEqual(pa.length, 1); assert.strictEqual(pa[0].source, 'ai'); assert.strictEqual(pa[0].solutionSan, 'd5'); assert.strictEqual(pa[0].comment, 'Hangs f7.');
  assert.deepStrictEqual(pa[0].line, ['d5', 'exd5']); assert.strictEqual(pa[0].bestCp, null);
  const both = P.buildPuzzles([Object.assign({}, aiGame, { engine: game.engine })], Chess, 'me');
  assert.strictEqual(both.length, 1); assert.strictEqual(both[0].source, 'engine'); assert.strictEqual(both[0].comment, 'Hangs f7.', 'AI comment is attached to engine puzzles');
  // acceptance: exact, equal alternative by eval, bad alternative; AI puzzles are exact-only
  assert.deepStrictEqual(P.acceptMove(p, 'd7d5', null), { ok: true, exact: true });
  assert.strictEqual(p.bestCp, V.cpEquiv(evals[7], 'black'));
  assert.deepStrictEqual(P.acceptMove(p, 'f8e7', { cp: -p.bestCp + 20 }), { ok: true, exact: false }, 'within 0.5 pawns of the best');
  assert.strictEqual(P.acceptMove(p, 'f8c5', { cp: -p.bestCp + 120 }).ok, false);
  assert.strictEqual(P.acceptMove(p, 'f8e7', null).ok, false);
  assert.strictEqual(P.acceptMove(pa[0], 'f8e7', { cp: 0 }).ok, false);
  // spaced repetition
  const DAY = 86400000, t0 = 1e12;
  let st = P.nextState(undefined, true, t0);
  assert.deepStrictEqual(st, { attempts: 1, solved: 1, lastSeen: t0, streak: 1, due: t0 + DAY });
  st = P.nextState(st, true, t0 + DAY); assert.strictEqual(st.due, t0 + DAY + 3 * DAY);
  st = P.nextState(st, true, t0); assert.strictEqual(st.due, t0 + 7 * DAY);
  st = P.nextState(st, true, t0); assert.strictEqual(st.due, t0 + 21 * DAY);
  st = P.nextState(st, true, t0); assert.strictEqual(st.due, t0 + 21 * DAY, 'interval caps at 21 days');
  st = P.nextState(st, false, t0 + 5); assert.deepStrictEqual([st.streak, st.due, st.attempts, st.solved], [0, t0 + 5, 6, 5]);
  assert(P.isDue(st, t0 + 5) && !P.isDue(undefined, t0) && !P.isDue({ attempts: 1, due: t0 + DAY }, t0));
  const many = [{ id: 'a:1', gameId: 'a', cls: 'blunder', phase: 'opening', date: 5, ply: 1 }, { id: 'a:3', gameId: 'a', cls: 'mistake', phase: 'endgame', date: 5, ply: 3 }, { id: 'b:2', gameId: 'b', cls: 'blunder', phase: 'endgame', date: 9, ply: 2 }];
  assert.deepStrictEqual(P.selectPuzzles(many, {}, { order: 'newest' }).map((x) => x.id), ['b:2', 'a:1', 'a:3']);
  assert.deepStrictEqual(P.selectPuzzles(many, {}, { cls: 'blunder', phase: 'endgame' }).map((x) => x.id), ['b:2']);
  assert.deepStrictEqual(P.selectPuzzles(many, { 'a:3': { attempts: 2, due: t0 }, 'a:1': { attempts: 1, due: t0 + DAY } }, { mode: 'due', now: t0 }).map((x) => x.id), ['a:3']);
  assert.strictEqual(P.dueCount(many, { 'a:3': { attempts: 2, due: t0 } }, t0 + 1), 1);
  assert.strictEqual(P.selectPuzzles(many, {}, { rng: () => 0 }).length, 3);

  // ----- merge keeps engine data (and verify results) -----
  const en1 = { depth: 12, createdAt: 5, evals }, en2 = { depth: 16, createdAt: 9, evals: evals.slice(0, 3) };
  const apiRec = { id: 'g1', source: 'api', moves: sans, white: 'foe', black: 'me', updatedAt: 3 };
  const liveRec = { id: 'g1', source: 'live', moves: sans.slice(0, 3), engine: en1, analyses: [{ provider: 'p', model: 'm', createdAt: 1, format: 'structured', data: { a: 1 }, verify: { items: { 8: { status: 'agree' } } } }], updatedAt: 2 };
  let mg = L.mergeRecords(liveRec, apiRec); assert.strictEqual(mg.engine, en1); assert.strictEqual(mg.analyses.length, 1); assert(mg.analyses[0].verify);
  mg = L.mergeRecords(apiRec, liveRec); assert.strictEqual(mg.engine, en1);
  mg = L.mergeRecords(Object.assign({}, apiRec, { engine: en2 }), liveRec); assert.strictEqual(mg.engine, en2, 'newer engine run wins');
  assert.strictEqual(L.mergeRecords(liveRec, Object.assign({}, apiRec, { engine: undefined })).engine, en1);
  const plain = { provider: 'p', model: 'm', createdAt: 1, format: 'structured', data: { a: 1 } };
  assert(L.mergeRecords({ id: 'g', analyses: [plain] }, { id: 'g', analyses: [liveRec.analyses[0]] }).analyses[0].verify, 'verify result is not lost when the plain copy came first');

  // ----- verification of AI suggestions -----
  const gameFens = []; { const g = new Chess(); gameFens.push(g.fen()); for (const m of sans) { g.move(m); gameFens.push(g.fen()); } }
  const ver = await V.verifyAnnotations({
    engine: { analyze: async (fen) => ({ score: { cp: 400, mate: null } }) }, evals, fens: gameFens, Chess, depth: 12, first: 'white',
    annotations: [{ ply: 8, best_move: 'd5' }, { ply: 8, best_move: 'd5' }, { ply: 6, best_move: 'Nf6' }, { ply: 4, best_move: 'Nf6' }, { ply: 4, best_move: 'Qh8', best_move_invalid: true }, { ply: 2, best_move: 'Zz9' }],
  });
  assert.strictEqual(ver.items[8].status, 'agree'); assert(ver.items[8].same); assert.strictEqual(ver.items[8].aiMove, 'd5');
  assert.strictEqual(ver.items[6].status, 'agree'); // same as engine best g8f6
  assert.strictEqual(ver.items[4].status, 'disagree'); assert.strictEqual(ver.items[4].bestSan, 'Nc6'); // fake engine says -400 for black after Nf6
  assert.strictEqual(ver.items[2], undefined);
  assert.strictEqual(V.verdict(100, 75), 'agree'); assert.strictEqual(V.verdict(100, 60), 'disagree'); assert.strictEqual(V.verdict(100, 130), 'agree');

  // ----- prompts: engine and time tables reach the AI prompt, chat context carries the live eval -----
  const pg2 = Object.assign({}, game, { pgn, timeControl: '180+2' });
  const prompt = A.buildStructuredPrompt(pg2, 'me', 'en');
  assert(prompt.includes('Engine evaluations') && prompt.includes('ply 8: Bc5 | +0.4 -> +5.0 | loss 33% | best d5 | blunder'), prompt.split('\n').filter((l) => /ply 8:/.test(l)).join('|'));
  assert(prompt.includes('Time per move') && prompt.includes('ply 1: e4, 0.5s'));
  const noEng = A.buildStructuredPrompt(Object.assign({}, game, { engine: undefined }), 'me', 'en');
  assert(!noEng.includes('Engine evaluations') && !noEng.includes('Time per move'));
  assert(A.buildStructuredPrompt(pg2, 'me', 'ru').includes('Оценки движка'));
  assert(/Stockfish/.test(A.structuredSystemPrompt({}, 'en')) && /Stockfish/.test(C.chatSystemPrompt('ru')) && /Stockfish/.test(C.chatSystemPrompt('en')));
  const cb = C.buildContextBlock({ ply: 8, total: 10, label: '4...Bc5', fen: fens[0], engine: { depth: 12, score: '+5.0', bestSan: 'd5', pvSan: ['d5', 'exd5'] }, time: { spent: '3.4s', clock: '2:59' } }, 'en');
  assert(cb.includes('Engine (Stockfish d12): +5.0; best: d5; line: 1.d5 exd5') && cb.includes('spent 3.4s, clock 2:59'));
  assert(!C.buildContextBlock({ ply: 1, total: 2, fen: fens[0] }, 'en').includes('Engine'));
  assert(C.buildChatGameContext(pg2, 'me', 'en', null).includes('Engine evaluations'));

  console.log('engine/clock/puzzle tests: ALL OK');
})().catch((e) => { console.error(e); process.exit(1); });
