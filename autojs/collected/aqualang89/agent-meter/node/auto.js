// Zero-edit mode: patches global fetch and meters every call that goes to a known
// model provider. Nothing in your code changes.
//
//   node --import agent-meter/node/auto.js app.js
//
// Why patch fetch instead of asking you to call meter() by hand: a project that talks
// to a model from a dozen places needs a dozen edits, and that is where a measuring
// tool dies. This is the same trick Sentry and OpenTelemetry use.
//
// Why in-process rather than a proxy: the stack is here. A proxy sees HTTP and cannot
// tell which part of your code paid, which is the one number worth having.
import { meter, callChain, skipFrames } from './meter.js';
import { fileURLToPath } from 'url';

skipFrames(fileURLToPath(import.meta.url));

const PROVIDERS = /openrouter\.ai|api\.openai\.com|api\.anthropic\.com|generativelanguage\.googleapis\.com|api\.perplexity\.ai|api\.x\.ai|api\.deepseek\.com|api\.mistral\.ai|api\.fireworks\.ai|api\.together\.xyz|api\.groq\.com/;

const original = globalThis.fetch;
if (typeof original === 'function' && !globalThis.__agentMeterPatched) {
  globalThis.__agentMeterPatched = true;

  globalThis.fetch = function fetch(input, init) {
    let url = '';
    try { url = typeof input === 'string' ? input : (input?.url ?? String(input)); } catch { /* ignore */ }
    if (!PROVIDERS.test(url)) return original.call(this, input, init);

    // Captured HERE, synchronously: after the await the caller's frames are gone.
    const chain = callChain();
    const t0 = Date.now();
    const p = original.call(this, input, init);

    // The caller gets the untouched response. We read a clone, and only if it is
    // ordinary JSON: a streamed answer (SSE) carries no usage block anyway, and
    // buffering it would cost memory for nothing.
    p.then((res) => {
      try {
        const type = res.headers?.get?.('content-type') || '';
        if (!res.ok || !type.includes('json')) return;
        res.clone().json().then((body) => meter(body, Date.now() - t0, { chain })).catch(() => {});
      } catch { /* metering must never break the call it measures */ }
    }).catch(() => {});

    return p;
  };
}
