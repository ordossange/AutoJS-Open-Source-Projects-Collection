/* Автоматический разбор после партии: настройки, условия запуска, очередь (хранится в chrome.storage, переживает перезапуск
 * service worker), суточный лимит, сводка для уведомления. Чистые функции без chrome.* — тестируются в Node. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(
    isNode ? require('./pgn.js') : root.ChessLib,
    isNode ? require('./engineeval.js') : root.ChessEval,
    isNode ? require('./clock.js') : root.ChessClock,
    isNode ? require('./annotations.js') : root.ChessAnnotations,
  );
  if (isNode) module.exports = api;
  else root.ChessAuto = api;
})(typeof self !== 'undefined' ? self : this, function (L, V, CK, N) {
  'use strict';

  const DEFAULT_AUTO = {
    enabled: false,
    onlyLosses: false,
    onlyRated: false,
    timeClasses: { bullet: false, blitz: true, rapid: true, daily: false },
    mode: 'engine', // 'engine' | 'engine_ai'
    maxPerDay: 5,
    delaySec: 45, // пауза после конца партии: ждём, пока chess.com отдаст партию с часами через API
  };
  const MAX_ATTEMPTS = 4;
  const RESYNC_RETRY_MS = 60 * 1000;
  const RUNNING_TIMEOUT_MS = 20 * 60 * 1000;
  const KEEP_DONE_MS = 7 * 86400000;
  const RECENT_MS = 3 * 3600 * 1000; // «свежая» партия из синхронизации: закончилась не раньше этого окна

  function normalizeAuto(s) {
    const o = Object.assign({}, DEFAULT_AUTO, s || {});
    o.timeClasses = Object.assign({}, DEFAULT_AUTO.timeClasses, (s && s.timeClasses) || {});
    o.enabled = !!o.enabled; o.onlyLosses = !!o.onlyLosses; o.onlyRated = !!o.onlyRated;
    o.mode = o.mode === 'engine_ai' ? 'engine_ai' : 'engine';
    const n = Math.floor(+o.maxPerDay);
    o.maxPerDay = Number.isFinite(n) ? Math.max(0, Math.min(100, n)) : DEFAULT_AUTO.maxPerDay;
    const d = +o.delaySec;
    o.delaySec = Number.isFinite(d) ? Math.max(0, Math.min(600, d)) : DEFAULT_AUTO.delaySec;
    return o;
  }

  const FINISHED = ['1-0', '0-1', '1/2-1/2'];
  const isFinished = (g) => !!g && FINISHED.includes(g.result);
  const hasAi = (g) => (g.analyses || []).some((a) => N.isStructured(a));
  const hasEngineData = (g) => V.hasEngine(g);

  /** Нужно ли выполнять разбор: что уже есть у партии. */
  function isAlreadyAnalyzed(g, mode) {
    return mode === 'engine_ai' ? hasEngineData(g) && hasAi(g) : hasEngineData(g);
  }

  const dayKey = (now) => { const d = new Date(now); return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`; };
  /** Сколько авто-разборов уже запущено сегодня. state: {day, count}. */
  const usedToday = (state, now) => (state && state.day === dayKey(now) ? state.count || 0 : 0);
  const canRunToday = (state, max, now) => usedToday(state, now) < max;
  const bumpDaily = (state, now) => ({ day: dayKey(now), count: usedToday(state, now) + 1 });

  /** Условия настроек для партии. -> {ok, reason}. reason: disabled | unfinished | noMoves | noUser | exists | notLoss | notRated | timeClass. */
  function shouldAnalyze(game, username, settings, now) {
    const s = normalizeAuto(settings);
    if (!s.enabled) return { ok: false, reason: 'disabled' };
    if (!isFinished(game)) return { ok: false, reason: 'unfinished' };
    if ((game.moves || []).length < 2) return { ok: false, reason: 'noMoves' };
    const { color, outcome } = L.userPerspective(game, username);
    if (color !== 'white' && color !== 'black') return { ok: false, reason: 'noUser' };
    if (isAlreadyAnalyzed(game, s.mode)) return { ok: false, reason: 'exists' };
    if (s.onlyLosses && outcome !== 'loss') return { ok: false, reason: 'notLoss' };
    if (s.onlyRated && game.rated === false) return { ok: false, reason: 'notRated' }; // неизвестно (live без API) — пропускаем проверку
    const tc = game.timeClass || CK.timeClassOf(game.timeControl);
    if (tc && s.timeClasses[tc] === false) return { ok: false, reason: 'timeClass' };
    if (tc && !(tc in s.timeClasses)) return { ok: false, reason: 'timeClass' };
    return { ok: true, reason: '' };
  }

  /** Партия из синхронизации достойна авто-разбора, только если закончилась недавно (иначе анализировался бы весь архив). */
  function isRecent(game, now) {
    const t = game.endTime ? game.endTime * 1000 : 0;
    return !!t && now - t <= RECENT_MS && now - t >= -3600000;
  }

  // ---------- Очередь ----------
  // Запись: {gameId, addedAt, notBefore, status: 'pending'|'running'|'done'|'skipped'|'failed', attempts, startedAt?, reason?, finishedAt?}
  const ACTIVE = ['pending', 'running'];

  /** Добавляет партию, если её ещё нет в очереди (дедупликация по gameId, включая завершённые). Возвращает новую очередь. */
  function enqueue(queue, gameId, now, delayMs) {
    const id = String(gameId);
    const q = (queue || []).slice();
    if (!id || q.some((e) => e.gameId === id)) return q;
    q.push({ gameId: id, addedAt: now, notBefore: now + (delayMs || 0), status: 'pending', attempts: 0 });
    return q;
  }

  /** Первая готовая к работе запись (pending, срок наступил) — но только если ничего не выполняется. */
  function nextDue(queue, now) {
    if ((queue || []).some((e) => e.status === 'running')) return null;
    return (queue || []).find((e) => e.status === 'pending' && e.notBefore <= now) || null;
  }

  const patch = (queue, gameId, fn) => (queue || []).map((e) => (e.gameId === gameId ? fn(Object.assign({}, e)) : e));
  const markRunning = (queue, gameId, now) => patch(queue, gameId, (e) => { e.status = 'running'; e.startedAt = now; e.attempts = (e.attempts || 0) + 1; return e; });
  const markDone = (queue, gameId, now) => patch(queue, gameId, (e) => { e.status = 'done'; e.finishedAt = now; return e; });
  const markSkipped = (queue, gameId, now, reason) => patch(queue, gameId, (e) => { e.status = 'skipped'; e.finishedAt = now; e.reason = reason; return e; });
  /** Ошибка / отложить: вернуть в pending с задержкой, либо failed после MAX_ATTEMPTS. */
  function markRetry(queue, gameId, now, delayMs, reason) {
    return patch(queue, gameId, (e) => {
      if ((e.attempts || 0) >= MAX_ATTEMPTS) { e.status = 'failed'; e.finishedAt = now; e.reason = reason || 'attempts'; } else { e.status = 'pending'; e.notBefore = now + (delayMs || 0); e.reason = reason || e.reason; }
      return e;
    });
  }
  /** Ждём chess.com API (партия ещё без часов): откладываем без траты попыток; после MAX_WAITS ожиданий разбираем что есть. */
  const MAX_WAITS = 4;
  const markWait = (queue, gameId, now, delayMs) => patch(queue, gameId, (e) => { e.waits = (e.waits || 0) + 1; e.notBefore = now + (delayMs || 0); return e; });
  const waitsLeft = (entry) => (entry.waits || 0) < MAX_WAITS;

  /** Выполнявшиеся слишком долго (браузер закрыли, воркер умер) возвращаются в очередь. */
  function recoverStale(queue, now) {
    return (queue || []).map((e) => (e.status === 'running' && now - (e.startedAt || 0) > RUNNING_TIMEOUT_MS ? Object.assign({}, e, { status: 'pending', notBefore: now }) : e));
  }
  /** Завершённые записи старше недели удаляются; активные остаются. */
  const prune = (queue, now) => (queue || []).filter((e) => ACTIVE.includes(e.status) || now - (e.finishedAt || e.addedAt || 0) < KEEP_DONE_MS);
  const pendingCount = (queue) => (queue || []).filter((e) => ACTIVE.includes(e.status)).length;

  // ---------- Уведомление ----------
  /** Что нашлось в партии у пользователя: {blunders, mistakes, inaccuracies}. blunders включает упущенные победы. */
  function summarize(game, username) {
    const { color } = L.userPerspective(game, username);
    const out = { blunders: 0, mistakes: 0, inaccuracies: 0, accuracy: null };
    const first = V.firstColorOf(game);
    const sans = game.moves || [];
    let cl = null;
    if (V.hasEngine(game)) cl = V.classifyGame(game.engine.evals, sans, first);
    let ai = null;
    const sa = (game.analyses || []).filter((a) => N.isStructured(a)).pop();
    if (!cl && sa) { ai = new Map(); for (const m of sa.data.moves || []) if (!m.invalid) ai.set(m.ply, m.classification); }
    for (let ply = 1; ply <= sans.length; ply++) {
      if (color && V.colorOfPly(ply, first) !== color) continue;
      const cls = cl ? (cl[ply] && cl[ply].cls) : ai && ai.get(ply);
      if (cls === 'blunder' || cls === 'missed_win') out.blunders++;
      else if (cls === 'mistake') out.mistakes++;
      else if (cls === 'inaccuracy') out.inaccuracies++;
    }
    return out;
  }

  return {
    DEFAULT_AUTO, MAX_ATTEMPTS, RESYNC_RETRY_MS, RUNNING_TIMEOUT_MS, RECENT_MS, normalizeAuto, isFinished, isAlreadyAnalyzed, dayKey, usedToday, canRunToday, bumpDaily,
    shouldAnalyze, isRecent, enqueue, nextDue, markRunning, markDone, markSkipped, markRetry, markWait, waitsLeft, MAX_WAITS, recoverStale, prune, pendingCount, summarize,
  };
});
