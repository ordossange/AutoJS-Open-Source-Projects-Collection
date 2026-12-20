/* Пакетный разбор через Anthropic Message Batches (−50% к цене): сборка запроса, безопасные custom_id, разбор JSONL с результатами,
 * сводка статусов. Чистые функции; сетевые вызовы делают страницы / service worker. */
(function (root, factory) {
  const isNode = typeof module === 'object' && module.exports;
  const api = factory(isNode ? require('./analysis.js') : root.ChessAnalysis, isNode ? require('./annotations.js') : root.ChessAnnotations, isNode ? require('./pgn.js') : root.ChessLib);
  if (isNode) module.exports = api;
  else root.ChessBatch = api;
})(typeof self !== 'undefined' ? self : this, function (A, N, L) {
  'use strict';

  const BASE = 'https://api.anthropic.com/v1/messages/batches';
  const MAX_TOKENS = 32000;
  const CUSTOM_ID_RE = /^[a-zA-Z0-9_-]{1,64}$/;

  /** Заголовки Anthropic для пакетных вызовов (без beta-заголовка server-side fallback: Batches его отклоняет). */
  function headers(key, withBody) {
    const h = {
      'x-api-key': key,
      'anthropic-version': '2026-10-21',
      'anthropic-dangerous-direct-browser-access': 'true',
    };
    if (withBody) h['content-type'] = 'application/json';
    return h;
  }

  /** custom_id по id партии: допустимые символы, ≤ 64, уникальность. -> {ids: {gameId: customId}, map: {customId: gameId}} */
  function makeCustomIds(gameIds) {
    const ids = {}, map = {};
    for (const gid of gameIds) {
      const raw = String(gid);
      let base = raw.replace(/[^a-zA-Z0-9_-]/g, '_').slice(0, 64) || 'g';
      let id = base, n = 1;
      while (map[id] !== undefined && map[id] !== raw) { const suf = '-' + (++n); id = base.slice(0, 64 - suf.length) + suf; }
      ids[raw] = id; map[id] = raw;
    }
    return { ids, map };
  }

  /** Тело запроса POST /v1/messages/batches. games — записи; opts: {username, settings (aiSettings), lang}.
   * Без `fallbacks` и без stream; промпт тот же, что у обычного структурированного разбора (с таблицами движка и времени). */
  function buildBatchRequest(games, opts) {
    const s = A.withDefaults(opts.settings, opts.lang);
    const { ids, map } = makeCustomIds(games.map((g) => g.id));
    const system = A.structuredSystemPrompt(opts.settings, opts.lang);
    const requests = games.map((g) => ({
      custom_id: ids[String(g.id)],
      params: {
        model: s.anthropicModel,
        max_tokens: MAX_TOKENS,
        system,
        messages: [{ role: 'user', content: A.buildStructuredPrompt(g, opts.username, opts.lang) }],
        output_config: { effort: s.effort || 'high', format: { type: 'json_schema', schema: A.ANALYSIS_SCHEMA } },
      },
    }));
    return { url: BASE, headers: headers(s.anthropicKey, true), body: { requests }, ids, map, model: s.anthropicModel };
  }

  /** Грубая оценка токенов: вход ≈ длина запроса / 3.5, выход ≈ 1500 + 140 на полуход (не больше max_tokens). Цену не считаем (зависит от модели). */
  function estimate(games, opts) {
    let input = 0, output = 0;
    const sysLen = A.structuredSystemPrompt(opts.settings, opts.lang).length + JSON.stringify(A.ANALYSIS_SCHEMA).length;
    for (const g of games) {
      input += Math.round((sysLen + A.buildStructuredPrompt(g, opts.username, opts.lang).length) / 3.5);
      output += Math.min(MAX_TOKENS, 1500 + 140 * (g.moves || []).length);
    }
    return { input, output };
  }

  /** Разбор одной строки результата. -> {customId, outcome: 'succeeded'|'errored'|'canceled'|'expired'|'refused'|'truncated'|'invalid', text?, stopReason?, error?, model?} */
  function parseResultLine(obj) {
    const customId = obj && obj.custom_id != null ? String(obj.custom_id) : '';
    const r = obj && obj.result;
    if (!customId || !r || typeof r !== 'object') return { customId, outcome: 'invalid', error: 'bad result line' };
    if (r.type === 'succeeded') {
      const msg = r.message || {};
      const blocks = Array.isArray(msg.content) ? msg.content : [];
      const text = blocks.filter((b) => b && b.type === 'text' && typeof b.text === 'string').map((b) => b.text).join('');
      const stop = msg.stop_reason || '';
      const base = { customId, text, stopReason: stop, model: msg.model || '' };
      if (stop === 'refusal') return Object.assign(base, { outcome: 'refused' });
      if (stop === 'max_tokens') return Object.assign(base, { outcome: 'truncated' });
      if (!text.trim()) return Object.assign(base, { outcome: 'invalid', error: 'empty answer' });
      return Object.assign(base, { outcome: 'succeeded' });
    }
    if (r.type === 'errored') {
      const e = r.error || {};
      const inner = e.error || e;
      return { customId, outcome: 'errored', error: (inner && (inner.message || inner.type)) || 'error' };
    }
    if (r.type === 'canceled') return { customId, outcome: 'canceled' };
    if (r.type === 'expired') return { customId, outcome: 'expired' };
    return { customId, outcome: 'invalid', error: 'unknown result type ' + r.type };
  }

  /** JSONL -> список результатов (порядок строк произвольный; пустые и битые строки пропускаются, но считаются в bad). */
  function parseResultsJsonl(text) {
    const items = [];
    let bad = 0;
    for (const line of String(text || '').split(/\r?\n/)) {
      if (!line.trim()) continue;
      let o;
      try { o = JSON.parse(line); } catch (_) { bad++; continue; }
      items.push(parseResultLine(o));
    }
    return { items, bad };
  }

  /** Результат одного запроса -> запись разбора для партии (та же проверка chess.js, что у обычного разбора).
   * -> {ok:true, record, warnings} | {ok:false, code: 'refused'|'truncated'|'errored'|'canceled'|'expired'|'invalid', error?}. meta: {batchId, model, now}. */
  function processResult(item, game, Chess, meta) {
    meta = meta || {};
    if (!item || item.outcome !== 'succeeded') {
      const code = item && item.outcome ? item.outcome : 'invalid';
      return { ok: false, code, error: item && item.error };
    }
    const hdr = L.parseHeaders(game.pgn || '');
    const r = N.processAnalysisAnswer(item.text, { moves: game.moves || [], startFen: hdr.FEN && hdr.SetUp === '1' ? hdr.FEN : undefined }, Chess);
    if (!r.ok) return { ok: false, code: 'invalid', error: r.errors.slice(0, 3).join('; ') };
    return {
      ok: true, warnings: r.warnings,
      record: { provider: 'anthropic', model: item.model || meta.model || '', createdAt: meta.now || Date.now(), format: 'structured', data: r.data, via: 'batch', batchId: meta.batchId || '' },
    };
  }

  /** Ответ GET batches/{id} -> компактный статус для хранилища. */
  function normalizeStatus(resp) {
    const c = (resp && resp.request_counts) || {};
    return {
      status: resp && resp.processing_status ? resp.processing_status : 'in_progress',
      counts: { processing: c.processing || 0, succeeded: c.succeeded || 0, errored: c.errored || 0, canceled: c.canceled || 0, expired: c.expired || 0 },
      resultsUrl: (resp && resp.results_url) || null,
      endedAt: resp && resp.ended_at ? Date.parse(resp.ended_at) || null : null,
    };
  }

  /** Сколько запросов уже завершено / всего. */
  function progress(batch) {
    const c = batch.counts || {};
    const done = (c.succeeded || 0) + (c.errored || 0) + (c.canceled || 0) + (c.expired || 0);
    return { done, total: done + (c.processing || 0) || (batch.gameIds || []).length };
  }

  return { BASE, MAX_TOKENS, CUSTOM_ID_RE, headers, makeCustomIds, buildBatchRequest, estimate, parseResultLine, parseResultsJsonl, processResult, normalizeStatus, progress };
});
