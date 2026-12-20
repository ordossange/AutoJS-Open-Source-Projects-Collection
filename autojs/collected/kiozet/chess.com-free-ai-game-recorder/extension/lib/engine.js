/* UCI-обёртка над локальным Stockfish (WASM в Web Worker): разбор строк info/bestmove, очередь задач,
 * отмена, перевод оценок в «шахматную» перспективу белых, win% (формула lichess), анализ всей партии.
 * Разбор — чистые функции (тестируются в Node); сам Worker создаётся снаружи (createWorker). */
(function (root, factory) {
  const api = factory();
  if (typeof module === 'object' && module.exports) module.exports = api;
  else root.ChessEngine = api;
})(typeof self !== 'undefined' ? self : this, function () {
  'use strict';

  const WORKER_PATH = 'vendor/stockfish/stockfish-19-lite-single.js';
  const DEFAULT_DEPTH = 14;
  const DEPTHS = [10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20];
  const PV_KEEP = 8; // сколько полуходов основного варианта хранить

  // ---------- Оценки ----------
  const clampCp = (cp) => Math.max(-1000, Math.min(1000, cp));

  /** Win% белых (0..100) по формуле lichess; mate: +n — белые матуют, -n — чёрные; mate === 0 — позиция мата. */
  function winPercent(cp, mate, won) {
    if (mate != null) {
      if (mate > 0) return 100;
      if (mate < 0) return 0;
      return won === 'white' ? 100 : won === 'black' ? 0 : 50;
    }
    if (cp == null) return 50;
    return 50 + 50 * (2 / (1 + Math.exp(-0.00368208 * clampCp(cp))) - 1);
  }

  /** Оценка стороны, чей ход, -> оценка с точки зрения белых. turn: 'w' | 'b'. */
  function toWhite(score, turn) {
    const s = turn === 'b' ? -1 : 1;
    return {
      cp: score.cp != null ? score.cp * s : null,
      mate: score.mate != null ? (score.mate === 0 ? 0 : score.mate * s) : null,
    };
  }

  // ---------- Разбор UCI ----------
  /** "info depth 14 ... score cp 34 ... pv e2e4 e7e5" -> объект или null (если нет depth/score). Оценка — с точки зрения стороны, чей ход. */
  function parseInfo(line) {
    const tk = String(line || '').trim().split(/\s+/);
    if (tk[0] !== 'info') return null;
    const o = { depth: null, seldepth: null, multipv: 1, cp: null, mate: null, bound: null, nodes: null, nps: null, time: null, pv: [] };
    let has = false;
    for (let i = 1; i < tk.length; i++) {
      const k = tk[i];
      if (k === 'depth') o.depth = parseInt(tk[++i], 10);
      else if (k === 'seldepth') o.seldepth = parseInt(tk[++i], 10);
      else if (k === 'multipv') o.multipv = parseInt(tk[++i], 10) || 1;
      else if (k === 'nodes') o.nodes = parseInt(tk[++i], 10);
      else if (k === 'nps') o.nps = parseInt(tk[++i], 10);
      else if (k === 'time') o.time = parseInt(tk[++i], 10);
      else if (k === 'score') {
        const kind = tk[++i], v = parseInt(tk[++i], 10);
        if (kind === 'cp' && Number.isFinite(v)) { o.cp = v; has = true; }
        else if (kind === 'mate' && Number.isFinite(v)) { o.mate = v; has = true; }
        if (tk[i + 1] === 'lowerbound' || tk[i + 1] === 'upperbound') o.bound = tk[++i] === 'lowerbound' ? 'lower' : 'upper';
      } else if (k === 'pv') { o.pv = tk.slice(i + 1).filter((m) => /^[a-h][1-8][a-h][1-8][qrbn]?$/.test(m)); break; }
      else if (k === 'string') break;
    }
    return has && Number.isFinite(o.depth) ? o : null;
  }

  /** "bestmove e2e4 ponder e7e5" -> {best: 'e2e4'|null, ponder}. null, если это не bestmove. */
  function parseBestmove(line) {
    const tk = String(line || '').trim().split(/\s+/);
    if (tk[0] !== 'bestmove') return null;
    const ok = (m) => (m && /^[a-h][1-8][a-h][1-8][qrbn]?$/.test(m) ? m : null);
    return { best: ok(tk[1]), ponder: tk[2] === 'ponder' ? ok(tk[3]) : null };
  }

  /** UCI-ходы -> SAN от позиции fen (обрывается на первом нелегальном). Chess — конструктор chess.js. */
  function uciToSan(Chess, fen, ucis, max) {
    const out = [];
    let g;
    try { g = new Chess(fen); } catch (_) { return out; }
    for (const u of (ucis || []).slice(0, max || 99)) {
      let mv = null;
      try { mv = g.move({ from: u.slice(0, 2), to: u.slice(2, 4), promotion: u[4] || undefined }); } catch (_) { mv = null; }
      if (!mv) break;
      out.push(mv.san);
    }
    return out;
  }

  // ---------- Движок ----------
  const abortError = () => { const e = new Error('aborted'); e.name = 'AbortError'; return e; };

  /** opts: {createWorker: () => Worker-подобный объект (postMessage, onmessage, terminate), options?: {Hash: 16}}.
   * engine.analyze(fen, {depth | movetime, multipv, signal}) -> {fen, turn, depth, score:{cp,mate} (белых), pv:[uci], bestUci, lines}. */
  function createEngine(opts) {
    let worker = null, readyP = null, version = '', dead = null;
    const queue = [];
    let cur = null;           // выполняемая задача
    let curMultipv = 1;
    let waiter = null;        // ожидание uciok / readyok: {tag, resolve}

    const send = (cmd) => worker.postMessage(cmd);

    function onLine(line) {
      line = String(line || '').trim();
      if (!line) return;
      if (line.startsWith('id name ')) { version = line.slice(8).trim(); return; }
      if (waiter && line === waiter.tag) { const w = waiter; waiter = null; w.resolve(); return; }
      if (!cur || !cur.started) return;
      const info = parseInfo(line);
      if (info) {
        if (info.bound) return; // граничные оценки не годятся
        const turn = cur.turn;
        const sc = toWhite({ cp: info.cp, mate: info.mate }, turn);
        cur.lines[info.multipv] = { depth: info.depth, cp: sc.cp, mate: sc.mate, pv: info.pv };
        if (cur.opts.onInfo) { try { cur.opts.onInfo(Object.assign({ turn }, cur.lines[info.multipv], { multipv: info.multipv })); } catch (_) { /* ignore */ } }
        return;
      }
      const bm = parseBestmove(line);
      if (bm) finish(bm);
    }

    function finish(bm) {
      const job = cur; cur = null;
      if (job.abortHandler) job.opts.signal.removeEventListener('abort', job.abortHandler);
      if (job.aborted) job.reject(abortError());
      else {
        const l1 = job.lines[1] || { depth: 0, cp: null, mate: null, pv: [] };
        let cp = l1.cp, mate = l1.mate;
        if (cp == null && mate == null) { cp = 0; } // позиция без ходов и без info (пат/мат): вызывающий уточняет сам
        const pv = l1.pv.length ? l1.pv : (bm.best ? [bm.best] : []);
        job.resolve({
          fen: job.fen, turn: job.turn, depth: l1.depth, score: { cp, mate }, pv, bestUci: bm.best || pv[0] || null,
          lines: Object.keys(job.lines).sort((a, b) => a - b).map((k) => ({ multipv: +k, depth: job.lines[k].depth, score: { cp: job.lines[k].cp, mate: job.lines[k].mate }, pv: job.lines[k].pv })),
        });
      }
      pump();
    }

    function pump() {
      if (cur || dead || !queue.length) return;
      const job = queue.shift();
      cur = job;
      readyP.then(() => {
        if (job.aborted) { cur = null; job.reject(abortError()); pump(); return; }
        const mp = Math.max(1, job.opts.multipv || 1);
        if (mp !== curMultipv) { send(`setoption name MultiPV value ${mp}`); curMultipv = mp; }
        send(`position fen ${job.fen}`);
        job.started = true;
        if (job.opts.movetime) send(`go movetime ${Math.round(job.opts.movetime)}`);
        else send(`go depth ${Math.max(1, Math.round(job.opts.depth || DEFAULT_DEPTH))}`);
      }, (e) => { cur = null; job.reject(e); });
    }

    function init() {
      if (readyP) return readyP;
      readyP = new Promise((resolve, reject) => {
        try {
          worker = opts.createWorker();
          worker.onmessage = (e) => { const d = e && e.data !== undefined ? e.data : e; if (typeof d === 'string') d.split('\n').forEach(onLine); };
          worker.onerror = (e) => fail(new Error((e && e.message) || 'engine worker error'));
        } catch (e) { reject(e); return; }
        const wait = (tag, ms) => new Promise((res, rej) => {
          const to = setTimeout(() => rej(new Error('engine timeout (' + tag + ')')), ms);
          waiter = { tag, resolve: () => { clearTimeout(to); res(); } };
        });
        (async () => {
          send('uci');
          await wait('uciok', 20000);
          for (const [k, v] of Object.entries(Object.assign({ Hash: 16, Threads: 1 }, opts.options || {}))) send(`setoption name ${k} value ${v}`);
          send('isready');
          await wait('readyok', 20000);
        })().then(resolve, reject);
      });
      readyP.catch((e) => fail(e));
      return readyP;
    }

    function fail(err) {
      if (dead) return;
      dead = err;
      const jobs = queue.splice(0);
      if (cur) jobs.push(cur);
      cur = null;
      for (const j of jobs) j.reject(err);
      try { if (worker) worker.terminate(); } catch (_) { /* ignore */ }
    }

    function analyze(fen, o) {
      o = o || {};
      if (dead) return Promise.reject(dead);
      init();
      return new Promise((resolve, reject) => {
        if (o.signal && o.signal.aborted) { reject(abortError()); return; }
        const job = { fen, turn: String(fen).split(/\s+/)[1] === 'b' ? 'b' : 'w', opts: o, lines: {}, resolve, reject, started: false, aborted: false };
        if (o.signal) {
          job.abortHandler = () => {
            job.aborted = true;
            const i = queue.indexOf(job);
            if (i >= 0) { queue.splice(i, 1); reject(abortError()); }
            else if (cur === job && job.started && worker) send('stop'); // bestmove придёт и завершит задачу
          };
          o.signal.addEventListener('abort', job.abortHandler, { once: true });
        }
        queue.push(job);
        pump();
      });
    }

    function newGame() {
      return init().then(() => { send('ucinewgame'); });
    }

    function terminate() {
      fail(new Error('engine terminated'));
      readyP = null;
    }

    return { analyze, init, newGame, terminate, version: () => version, isDead: () => !!dead };
  }

  // ---------- Анализ партии ----------
  /** Оценки всех позиций партии. opts: {fens:[fen0..fenN], Chess, depth, onProgress(done,total), signal, engine}
   * -> [{ply, cp, mate, won?, best_uci, best_san, pv_san}] (оценка — с точки зрения белых; позиция после полухода ply). */
  async function analyzeGame(opts) {
    const { engine, fens, Chess } = opts;
    const depth = opts.depth || DEFAULT_DEPTH;
    const out = [];
    await engine.newGame();
    for (let i = 0; i < fens.length; i++) {
      if (opts.signal && opts.signal.aborted) throw abortError();
      const fen = fens[i];
      const turn = fen.split(/\s+/)[1] === 'b' ? 'b' : 'w';
      let g = null;
      try { g = new Chess(fen); } catch (_) { /* ignore */ }
      if (g && g.isCheckmate()) out.push({ ply: i, cp: null, mate: 0, won: turn === 'w' ? 'black' : 'white', best_uci: null, best_san: null, pv_san: [] });
      else if (g && (g.isStalemate() || g.isInsufficientMaterial())) out.push({ ply: i, cp: 0, mate: null, best_uci: null, best_san: null, pv_san: [] });
      else {
        const r = await engine.analyze(fen, { depth, signal: opts.signal });
        const pv = r.pv.slice(0, PV_KEEP);
        const pvSan = uciToSan(Chess, fen, pv);
        out.push({ ply: i, cp: r.score.mate != null ? null : r.score.cp, mate: r.score.mate != null ? r.score.mate : null, best_uci: r.bestUci || null, best_san: pvSan[0] || null, pv_san: pvSan });
      }
      if (opts.onProgress) opts.onProgress(i + 1, fens.length);
    }
    return out;
  }

  return {
    WORKER_PATH, DEFAULT_DEPTH, DEPTHS, PV_KEEP, winPercent, toWhite, parseInfo, parseBestmove, uciToSan, createEngine, analyzeGame, clampCp,
  };
});
