'use strict';

/**
 * Retry a DB operation that fails with a transient InnoDB deadlock / lock-wait
 * timeout. MySQL explicitly asks callers to "restart transaction" on 1213, so a
 * deadlock is never a real failure — it just means two transactions raced and
 * one was chosen as the victim. Wrapping the operation lets it self-heal instead
 * of bubbling up (which, in the payout worker, wrongly sent tasks to manual).
 *
 * The wrapped `fn` MUST be safe to run again from scratch on retry — i.e. it
 * opens its own transaction and fully rolls back on error. Do NOT wrap anything
 * that has an irreversible side effect (e.g. submitting an order upstream)
 * before its transaction.
 */

function isRetriableLockError(err) {
  return err?.errno === 1213                      // ER_LOCK_DEADLOCK
      || err?.errno === 1205                      // ER_LOCK_WAIT_TIMEOUT
      || err?.code === 'ER_LOCK_DEADLOCK'
      || err?.code === 'ER_LOCK_WAIT_TIMEOUT'
      || /deadlock found|lock wait timeout/i.test(err?.message || '');
}

function sleep(ms) {
  return new Promise((resolve) => setTimeout(resolve, ms));
}

/**
 * @param {string}   label        for logging
 * @param {Function} fn           async operation to run (opens/commits its own txn)
 * @param {object}   [opts]
 * @param {number}   [opts.maxAttempts=4]
 * @returns {Promise<*>} whatever fn resolves to
 */
async function withDeadlockRetry(label, fn, { maxAttempts = 4 } = {}) {
  let lastErr;
  for (let attempt = 1; attempt <= maxAttempts; attempt += 1) {
    try {
      return await fn();
    } catch (err) {
      lastErr = err;
      if (!isRetriableLockError(err) || attempt >= maxAttempts) break;
      const delay = 40 * attempt + Math.floor(Math.random() * 60); // small jittered backoff
      console.warn(`[dbRetry] ${label} deadlock, retry ${attempt}/${maxAttempts - 1} after ${delay}ms`);
      await sleep(delay);
    }
  }
  throw lastErr;
}

module.exports = { withDeadlockRetry, isRetriableLockError };
