/**
 * TRC20 USDT on-chain monitor for PayGPO Gateway.
 *
 * Polls TronGrid every POLL_INTERVAL_MS for incoming USDT transfers to merchant addresses.
 * On exact-amount match against a pending USDT topup, confirms the topup and credits
 * the merchant's PHP balance using the rate locked at order creation time.
 */

const https = require('https');
const http = require('http');
const db = require('../config/db');
const { syncMerchantTopupStatus } = require('./gpoManagementTopupApi');

const USDT_CONTRACT = 'TR7NHqjeKQxGTCi8q8ZY4pL8otSzgjLj6t';
const TRONGRID_BASE = process.env.TRONGRID_BASE_URL || 'https://api.trongrid.io';
const TRONGRID_API_KEY = process.env.TRONGRID_API_KEY || '';
const POLL_INTERVAL_MS = Number(process.env.USDT_POLL_INTERVAL_MS || 60000);

let running = false;
let timer = null;

function fetchJson(url) {
  return new Promise((resolve, reject) => {
    const parsed = new URL(url);
    const lib = parsed.protocol === 'https:' ? https : http;
    const options = {
      hostname: parsed.hostname,
      port: parsed.port || (parsed.protocol === 'https:' ? 443 : 80),
      path: parsed.pathname + parsed.search,
      method: 'GET',
      headers: { Accept: 'application/json', ...(TRONGRID_API_KEY ? { 'TRON-PRO-API-KEY': TRONGRID_API_KEY } : {}) },
    };
    const req = lib.request(options, (res) => {
      let raw = '';
      res.on('data', (c) => { raw += c; });
      res.on('end', () => {
        try { resolve(JSON.parse(raw)); }
        catch { reject(new Error('TronGrid invalid JSON')); }
      });
    });
    req.on('error', reject);
    req.setTimeout(15000, () => req.destroy(new Error('TronGrid timeout')));
    req.end();
  });
}

async function fetchIncomingUsdt(address, minTimestampMs) {
  const url = `${TRONGRID_BASE}/v1/accounts/${address}/transactions/trc20` +
    `?contract_address=${USDT_CONTRACT}&min_timestamp=${minTimestampMs}&limit=50&order_by=block_timestamp,asc`;
  const data = await fetchJson(url);
  if (!Array.isArray(data?.data)) return [];
  return data.data.filter((tx) => tx.to === address && tx.type === 'Transfer');
}

function parseUsdtAmount(value) {
  // TRC20 USDT has 6 decimals
  const raw = String(value || '0').replace(/[^0-9]/g, '');
  return Number(BigInt(raw || '0')) / 1e6;
}

async function confirmUsdtTopup(topup, txHash, usdtReceived) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();

    const [[locked]] = await conn.query(
      `SELECT t.id, t.status, t.usdt_tx_hash, t.usdt_amount, t.usdt_rate, t.topup_no,
              t.merchant_id, t.currency, t.amount, t.remark,
              m.fee_rate, m.merchant_type, m.notify_url
       FROM gateway_merchant_topups t
       JOIN gateway_merchants m ON m.id=t.merchant_id
       WHERE t.id=? FOR UPDATE`,
      [topup.id]
    );
    if (!locked) { await conn.rollback(); return; }
    if (locked.status !== 'pending') { await conn.rollback(); return; }
    if (locked.usdt_tx_hash) { await conn.rollback(); return; } // already processed

    const phpAmount = Math.round(Number(locked.usdt_amount) * Number(locked.usdt_rate) * 100) / 100;
    const feeRate = locked.merchant_type === 'topup_fee' ? Number(locked.fee_rate || 0) : 0;
    const feeAmount = Math.round(phpAmount * feeRate * 100) / 100;
    const creditAmount = Math.round((phpAmount - feeAmount) * 100) / 100;

    await conn.query(
      `UPDATE gateway_merchant_topups
       SET status='success', received_amount=?, fee_amount=?, credit_amount=?,
           usdt_tx_hash=?, completed_at=NOW()
       WHERE id=?`,
      [phpAmount, feeAmount, creditAmount, txHash, locked.id]
    );

    const [[bal]] = await conn.query(
      'SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=? FOR UPDATE',
      [locked.merchant_id, locked.currency]
    );
    const before = bal ? Number(bal.available_balance) : 0;
    const after = before + creditAmount;

    if (bal) {
      await conn.query(
        'UPDATE gateway_merchant_balances SET available_balance=? WHERE merchant_id=? AND currency=?',
        [after, locked.merchant_id, locked.currency]
      );
    } else {
      await conn.query(
        'INSERT INTO gateway_merchant_balances (merchant_id, currency, available_balance) VALUES (?,?,?)',
        [locked.merchant_id, locked.currency, after]
      );
    }

    await conn.query(
      `INSERT INTO gateway_merchant_balance_logs
       (merchant_id, currency, change_type, amount, balance_before, balance_after, ref_type, ref_id, ref_no)
       VALUES (?,?,'topup',?,?,?,'topup',?,?)`,
      [locked.merchant_id, locked.currency, creditAmount, before, after, locked.id, locked.topup_no]
    );

    await conn.commit();
    console.log(`[usdt-monitor] Confirmed topup #${locked.id} (${locked.topup_no}): ${usdtReceived} USDT → ₱${phpAmount} (tx: ${txHash})`);

    // Sync confirmed status to GPO Management (best-effort)
    try {
      const [[gpoBridge]] = await db.query(
        'SELECT gpo_order_id, gpo_order_no FROM gateway_merchant_topups WHERE id=?', [topup.id]
      );
      if (gpoBridge?.gpo_order_id || gpoBridge?.gpo_order_no) {
        syncMerchantTopupStatus({
          paygpo_topup_id: topup.id,
          paygpo_topup_no: locked.topup_no,
          topup_status: 'confirmed',
          usdt_tx_hash: txHash,
          confirmed_amount: phpAmount,
        }).catch((e) => console.warn('[usdt-monitor] GPO Management sync failed:', e.message));
      }
    } catch (e) {
      console.warn('[usdt-monitor] GPO bridge query failed:', e.message);
    }

    if (locked.notify_url) {
      fireNotify(locked.notify_url, {
        topup_no: locked.topup_no,
        status: 'success',
        payment_method: 'USDT',
        usdt_amount: Number(locked.usdt_amount),
        usdt_rate: Number(locked.usdt_rate),
        amount: phpAmount,
        received_amount: phpAmount,
        fee_amount: feeAmount,
        credit_amount: creditAmount,
        currency: locked.currency,
        usdt_tx_hash: txHash,
      }).catch((e) => console.warn('[usdt-monitor] notify_url failed:', e.message));
    }
  } catch (e) {
    await conn.rollback();
    console.error('[usdt-monitor] confirmUsdtTopup error:', e.message);
  } finally {
    conn.release();
  }
}

function fireNotify(url, payload) {
  return new Promise((resolve, reject) => {
    let parsed;
    try { parsed = new URL(url); } catch { return reject(new Error('Invalid notify_url')); }
    const data = JSON.stringify(payload);
    const lib = parsed.protocol === 'https:' ? https : http;
    const req = lib.request(
      {
        hostname: parsed.hostname,
        port: parsed.port || (parsed.protocol === 'https:' ? 443 : 80),
        path: parsed.pathname + parsed.search,
        method: 'POST',
        headers: { 'Content-Type': 'application/json', 'Content-Length': Buffer.byteLength(data) },
      },
      (r) => { r.resume(); resolve(); }
    );
    req.on('error', reject);
    req.setTimeout(10000, () => req.destroy(new Error('notify timeout')));
    req.write(data);
    req.end();
  });
}

async function poll() {
  try {
    // Find all pending USDT topups with a configured merchant address
    const [pendingTopups] = await db.query(
      `SELECT t.id, t.topup_no, t.merchant_id, t.usdt_amount, t.usdt_rate, t.expire_at, t.created_at,
              m.usdt_address
       FROM gateway_merchant_topups t
       JOIN gateway_merchants m ON m.id=t.merchant_id
       WHERE t.payment_method='USDT'
         AND t.status='pending'
         AND t.expire_at > NOW()
         AND m.usdt_address IS NOT NULL AND m.usdt_address != ''`
    );
    if (!pendingTopups.length) return;

    // Group by usdt_address
    const byAddress = {};
    for (const t of pendingTopups) {
      if (!byAddress[t.usdt_address]) byAddress[t.usdt_address] = [];
      byAddress[t.usdt_address].push(t);
    }

    for (const [address, topups] of Object.entries(byAddress)) {
      // Use earliest topup created_at as min timestamp (with 5-min buffer)
      const minTs = Math.min(...topups.map((t) => new Date(t.created_at).getTime())) - 5 * 60 * 1000;

      let transfers;
      try {
        transfers = await fetchIncomingUsdt(address, minTs);
      } catch (e) {
        console.warn(`[usdt-monitor] TronGrid fetch failed for ${address}:`, e.message);
        continue;
      }

      for (const tx of transfers) {
        const txHash = tx.transaction_id;
        const usdtReceived = parseUsdtAmount(tx.value);
        const blockTs = Number(tx.block_timestamp || 0);

        // Check if this tx_hash is already recorded
        const [[existing]] = await db.query(
          'SELECT id FROM gateway_merchant_topups WHERE usdt_tx_hash=? LIMIT 1', [txHash]
        );
        if (existing) continue;

        // Find matching pending topup: exact amount, not expired, created before this block
        const match = topups.find((t) => {
          if (Number(t.usdt_amount) !== usdtReceived) return false;
          const createdMs = new Date(t.created_at).getTime();
          return blockTs === 0 || blockTs >= createdMs - 60000; // allow 1 min clock skew
        });
        if (!match) continue;

        await confirmUsdtTopup(match, txHash, usdtReceived);
        // Remove matched topup from candidates to prevent double-match
        const idx = topups.indexOf(match);
        if (idx !== -1) topups.splice(idx, 1);
      }
    }
  } catch (e) {
    console.error('[usdt-monitor] poll error:', e.message);
  }
}

function start() {
  if (running) return;
  running = true;
  console.log(`[usdt-monitor] Starting TronGrid USDT monitor (interval: ${POLL_INTERVAL_MS}ms)`);

  async function tick() {
    await poll();
    if (running) timer = setTimeout(tick, POLL_INTERVAL_MS);
  }

  tick();
}

function stop() {
  running = false;
  if (timer) { clearTimeout(timer); timer = null; }
}

module.exports = { start, stop };
