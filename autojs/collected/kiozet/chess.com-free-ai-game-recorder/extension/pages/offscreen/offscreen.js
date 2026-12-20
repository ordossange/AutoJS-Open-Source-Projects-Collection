/* Offscreen-документ: единственное место, где в фоне можно запустить Web Worker (Stockfish) и импортировать ESM chess.js.
 * В нём доступен только chrome.runtime, поэтому хранилище читает и пишет service worker: все данные приходят в сообщении,
 * результат уходит обратно сообщением (heartbeat «job-progress» не даёт service worker уснуть). */
import { Chess } from '../../vendor/chess.js';

const L = self.ChessLib, N = self.ChessAnnotations, C = self.ChessChat, EN = self.ChessEngine, EV = self.ChessEval, B = self.ChessBatch;

const startFenOf = (game) => { const h = L.parseHeaders(game.pgn || ''); return h.FEN && h.SetUp === '1' ? h.FEN : undefined; };
const send = (m) => { try { return chrome.runtime.sendMessage(m).catch(() => {}); } catch (_) { return Promise.resolve(); } };

async function runAuto(msg) {
  const game = msg.game;
  try { await I18n.init(); I18n.setOverride(msg.lang); } catch (_) { /* messages fall back to keys */ }
  const out = { type: 'job-result', jobId: msg.jobId, gameId: String(game.id), ok: false };
  let engine = null;
  try {
    const startFen = startFenOf(game);
    const rp = N.replayGame(Chess, game.moves || [], startFen);
    let engineRec = null;
    if (!EV.hasEngine(game)) {
      const depth = Math.max(10, Math.min(20, +msg.depth || EN.DEFAULT_DEPTH));
      engine = EN.createEngine({ createWorker: () => new Worker(chrome.runtime.getURL(EN.WORKER_PATH)) });
      await engine.init();
      let last = 0;
      const evals = await EN.analyzeGame({
        engine, fens: rp.fens, Chess, depth,
        onProgress: (done, total) => { if (Date.now() - last > 4000) { last = Date.now(); send({ type: 'job-progress', jobId: msg.jobId, done, total }); } },
      });
      engineRec = { depth, version: engine.version(), createdAt: Date.now(), evals };
      out.engine = engineRec;
    }
    out.ok = true;
    if (msg.mode === 'engine_ai') {
      const settings = msg.aiSettings;
      const s = self.ChessAnalysis.withDefaults(settings, msg.lang);
      const key = s.provider === 'openai' ? s.openaiKey : s.anthropicKey;
      if (!key) out.aiError = 'no API key';
      else {
        try {
          const withEngine = Object.assign({}, game, engineRec ? { engine: engineRec } : {});
          const res = await C.runStructuredAnalysis({
            game: withEngine, username: msg.username, settings, lang: msg.lang, Chess, startFen,
            onText: (() => { let n = 0; return () => { if (++n % 200 === 0) send({ type: 'job-progress', jobId: msg.jobId }); }; })(),
          });
          out.record = Object.assign(res.record, { via: 'auto' });
        } catch (e) { out.aiError = String((e && e.message) || e); }
      }
    }
  } catch (e) {
    out.ok = false; out.error = String((e && e.message) || e);
  } finally {
    if (engine) { try { engine.terminate(); } catch (_) { /* ignore */ } }
  }
  await send(out);
}

function processBatch(msg) {
  const results = msg.jobs.map((j) => {
    try {
      const r = B.processResult(j.item, j.game, Chess, { batchId: msg.batchId, model: msg.model, now: msg.now });
      return r.ok ? { gameId: j.gameId, ok: true, record: r.record, warnings: r.warnings } : { gameId: j.gameId, ok: false, code: r.code, error: r.error };
    } catch (e) { return { gameId: j.gameId, ok: false, code: 'invalid', error: String((e && e.message) || e) }; }
  });
  return { ok: true, results };
}

chrome.runtime.onMessage.addListener((msg, _sender, sendResponse) => {
  if (!msg || msg.target !== 'offscreen') return false;
  if (msg.type === 'ping') { sendResponse({ ok: true }); return false; }
  if (msg.type === 'auto-job') { sendResponse({ ok: true }); runAuto(msg); return false; } // сразу подтверждаем, результат придёт отдельным сообщением
  if (msg.type === 'batch-process') { try { sendResponse(processBatch(msg)); } catch (e) { sendResponse({ ok: false, error: String(e) }); } return false; }
  return false;
});
