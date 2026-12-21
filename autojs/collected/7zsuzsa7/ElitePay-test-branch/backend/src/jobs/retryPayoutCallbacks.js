'use strict';

/**
 * Background job: retry pending/failed payout callbacks.
 *
 * Picks up tasks where callback_status = 'pending' (partial failure)
 * and retries them with exponential backoff (1m, 5m, 15m, 1h, 4h gaps).
 *
 * Runs every 2 minutes.
 */

const pool = require('../config/db');
const { sendPayoutCallback } = require('../utils/payoutCallback');

const INTERVAL_MS = 2 * 60 * 1000;
const MAX_ATTEMPTS = 5;

// Minimum gap between retries per attempt count (in minutes)
const RETRY_GAP_MINUTES = [0, 1, 5, 15, 60];

let _startedAt = null;

async function retryCallbacks() {
  try {
    // Find tasks due for retry: pending callbacks, not attempted too recently
    const [rows] = await pool.execute(
      `SELECT * FROM gateway_payout_tasks
       WHERE callback_status = 'pending'
         AND notify_url IS NOT NULL
         AND callback_attempts < ?
         AND (
           last_callback_at IS NULL
           OR last_callback_at < DATE_SUB(NOW(), INTERVAL ? MINUTE)
         )
       LIMIT 20`,
      [MAX_ATTEMPTS, RETRY_GAP_MINUTES[1]]
    );

    for (const task of rows) {
      const attempts = task.callback_attempts || 0;
      const gapMinutes = RETRY_GAP_MINUTES[Math.min(attempts, RETRY_GAP_MINUTES.length - 1)];
      if (task.last_callback_at) {
        const lastMs = new Date(task.last_callback_at).getTime();
        const waitedMs = Date.now() - lastMs;
        if (waitedMs < gapMinutes * 60 * 1000) continue;
      }

      console.log(`[retryCallbacks] retrying task#${task.id} (attempt ${attempts + 1}/${MAX_ATTEMPTS})`);
      await sendPayoutCallback(task);
    }
  } catch (err) {
    console.error('[retryCallbacks] Error:', err.message);
  }
}

function start() {
  _startedAt = new Date();
  setInterval(retryCallbacks, INTERVAL_MS);
  console.log('[retryCallbacks] Scheduler started (interval: 2min)');
  retryCallbacks(); // Run immediately on start
}

function getStatus() {
  return {
    started_at: _startedAt,
    interval_seconds: INTERVAL_MS / 1000,
    max_attempts: MAX_ATTEMPTS,
  };
}

module.exports = { start, getStatus };
