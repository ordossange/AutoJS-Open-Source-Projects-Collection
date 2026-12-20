// Tactics detectors (pin / fork / hanging / mate threat / material) and puzzle refinement helpers.
const assert = require('assert');
const path = require('path');
const ext = path.join(__dirname, '..', 'extension');
const T = require(ext + '/lib/tactics.js'), P = require(ext + '/lib/puzzles.js');

(async () => {
  const { Chess } = await import(require('url').pathToFileURL(ext + '/vendor/chess.js').href);
  const FEN = '7B/pp1k3r/2pb4/5P2/8/6p1/PP3PKP/n2R4 w - - 0 26';

  // pin geometry on the reported position: Bd6 is pinned by Rd1 against Kd7
  const map = T.boardMap(new Chess(FEN));
  const pins = T.findPins(map, 'b');
  assert.deepStrictEqual(pins, [{ sq: 'd6', piece: 'b', pinnerSq: 'd1', pinner: 'r', kingSq: 'd7' }]);
  assert.deepStrictEqual(T.findPins(map, 'w'), [], 'white has no pinned pieces');

  // Be5: pin on d6 (second attacker, one defender: the king) + double attack d6 and g3
  const r = T.analyzeMove(Chess, FEN, 'h8e5', { pv: ['Be5', 'Rxh2+', 'Kf3', 'Rh3+'] });
  assert.strictEqual(r.san, 'Be5');
  const pin = r.facts.find((f) => f.kind === 'pin');
  assert(pin && pin.sq === 'd6' && pin.pinnerSq === 'd1' && pin.kingSq === 'd7' && pin.byMover, 'pin on d6 detected after Be5');
  assert.strictEqual(pin.attackers, 2); assert.strictEqual(pin.defenders, 1);
  const fork = r.facts.find((f) => f.kind === 'fork');
  assert(fork, 'double attack detected');
  assert.deepStrictEqual(fork.targets.map((x) => x.sq), ['d6', 'g3'], 'most valuable target first');
  assert(!fork.check);
  // SAN input works as well
  assert.strictEqual(T.analyzeMove(Chess, FEN, 'Be5').uci, 'h8e5');
  // the played Bf6 does not pin or fork anything
  const bad = T.analyzeMove(Chess, FEN, 'Bf6');
  assert(!bad.facts.some((f) => f.kind === 'pin' || f.kind === 'fork'));
  assert.strictEqual(T.analyzeMove(Chess, FEN, 'Ke2'), null, 'illegal move -> null');

  // hanging piece: knight attacks an undefended rook only
  const h3 = T.analyzeMove(Chess, '4k3/8/3r4/8/8/2N5/8/4K3 w - - 0 1', 'Ne4');
  assert(h3.facts.some((f) => f.kind === 'hanging' && f.targets.length === 1 && f.targets[0].sq === 'd6'), 'Ne4 attacks the loose rook d6');
  const h4 = T.analyzeMove(Chess, '4k3/8/3r4/8/8/2N5/8/4K3 w - - 0 1', 'Nb1');
  assert(!h4.facts.length, 'quiet move: no facts');

  // fork with check: Nc7+ forks Ke8 and Ra8
  const f2 = T.analyzeMove(Chess, 'r3k3/8/8/3N4/8/8/8/4K3 w - - 0 1', 'Nc7+');
  const fk = f2.facts.find((f) => f.kind === 'fork');
  assert(fk && fk.check && fk.targets.length === 2);

  // mate / mate threat / material
  assert.deepStrictEqual(T.analyzeMove(Chess, '6k1/5ppp/8/8/8/8/8/R3K3 w - - 0 1', 'Ra8#').facts, [{ kind: 'mate' }]);
  assert(T.analyzeMove(Chess, FEN, 'h8e5', { mate: 3 }).facts.some((f) => f.kind === 'mateThreat' && f.n === 3));
  const mat = T.analyzeMove(Chess, '4k3/8/8/3q4/8/8/8/3RK3 w - - 0 1', 'Rxd5', { pv: ['Rxd5', 'Ke7'] });
  assert(mat.facts.some((f) => f.kind === 'material' && f.gain === 9), 'wins the queen');
  const eq = T.analyzeMove(Chess, '4k3/8/8/3q4/8/8/8/3RK3 w - - 0 1', 'Rxd5', { pv: ['Rxd5'] });
  assert(!eq.facts.some((f) => f.kind === 'material'), 'odd-length PV is not evaluated');

  // ----- puzzle helpers -----
  const pz = { fen: FEN, side: 'white', solutionUci: 'h8f6', source: 'engine' };
  const line = (uci, cp, rest) => ({ multipv: 1, depth: 18, score: { cp, mate: null }, pv: [uci].concat(rest || []) });
  let rf = P.refineSolution(Chess, pz, { lines: [line('h8e5', 150, ['h7h2']), line('h8f6', 130), line('h8d4', 20)] });
  assert(!rf.changed && rf.solutionUci === 'h8f6', 'old solution within tolerance stays');
  rf = P.refineSolution(Chess, pz, { lines: [line('h8e5', 150, ['h7h2', 'g2f3']), line('h8d4', 20), line('h8c3', 10)] });
  assert(rf.changed && rf.solutionUci === 'h8e5' && rf.solutionSan === 'Be5' && rf.line[0] === 'Be5' && rf.bestCp === 150);
  assert.strictEqual(P.refineSolution(Chess, pz, { lines: [] }), null);
  assert.deepStrictEqual(P.scoreFor({ cp: 30, mate: null }, 'black'), { cp: -30, mate: null, won: undefined });
  assert.deepStrictEqual(P.scoreFor({ cp: 30, mate: null }, 'white'), { cp: 30, mate: null });

  // AI recommendations: best_move field + move named in the comment, played move excluded
  const ai = P.aiMovesOf(Chess, FEN, 'white', 51, { best_move: 'Bd4', comment: 'В партии 26.Bf6 зевок. Возможно, точнее 26.Bd4! Нужно проверить движком.' }, 'h8f6');
  assert.deepStrictEqual(ai.map((m) => m.san), ['Bd4']);
  const ai2 = P.aiMovesOf(Chess, FEN, 'white', 51, { best_move: 'Be5', comment: 'Лучше 26.Bd4 или 25...Rh8' }, 'h8f6');
  assert.deepStrictEqual(ai2.map((m) => m.uci), ['h8e5', 'h8d4']);
  assert.deepStrictEqual(P.aiMovesOf(Chess, FEN, 'white', 51, { comment: 'nothing' }, 'h8f6'), []);
  console.log('tactics/puzzle-helper tests: ALL OK');
})().catch((e) => { console.error(e); process.exit(1); });
