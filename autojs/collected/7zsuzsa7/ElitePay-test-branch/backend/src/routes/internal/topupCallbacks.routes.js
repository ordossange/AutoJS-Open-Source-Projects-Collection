const router = require('express').Router();
const http = require('http');
const https = require('https');
const db = require('../../config/db');
const { calcFee } = require('../../services/feeCalculation.service');

function requireInternalSecret(req, res, next) {
  const secret = process.env.GPO_MANAGEMENT_INTERNAL_SECRET || '';
  if (!secret || req.headers['x-internal-secret'] !== secret) {
    return res.status(401).json({ ok: false, message: 'Unauthorized' });
  }
  next();
}

router.use(requireInternalSecret);

// Read-only detail for GPO Management to inspect merchant-uploaded proof
router.post('/detail', async (req, res) => {
  const { paygpo_topup_id } = req.body;
  if (!paygpo_topup_id) {
    return res.status(400).json({ ok: false, message: 'paygpo_topup_id required' });
  }

  const conn = await db.getConnection();
  try {
    const [[topup]] = await conn.query(
      `SELECT id, topup_no, status, merchant_id, amount, currency,
              assigned_bank_name, assigned_account_name, assigned_account_no, assigned_receiver_phone,
              received_amount, fee_amount, credit_amount, payment_proof_url, merchant_paid_at,
              paid_submitted_at, completed_at, expire_at, remark, created_at
       FROM gateway_merchant_topups
       WHERE id=?`,
      [paygpo_topup_id]
    );
    if (!topup) {
      return res.status(404).json({ ok: false, message: 'Topup not found' });
    }

    const [items] = await conn.query(
      `SELECT id, bank_name, account_name, account_no, receiver_phone,
              allocated_amount, received_amount, status, payment_proof_url,
              merchant_paid_at, paid_submitted_at
       FROM gateway_merchant_topup_items
       WHERE topup_id=?
       ORDER BY id ASC`,
      [paygpo_topup_id]
    );

    res.json({
      ok: true,
      data: {
        ...topup,
        bank_items: items
      }
    });
  } catch (e) {
    res.status(500).json({ ok: false, message: e.message });
  } finally {
    conn.release();
  }
});

// GPO Management pushes allocated bank card items to merchant
router.post('/bank-assigned', async (req, res) => {
  const { paygpo_topup_id, items } = req.body;
  if (!paygpo_topup_id || !Array.isArray(items) || !items.length) {
    return res.status(400).json({ ok: false, message: 'paygpo_topup_id and items required' });
  }

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();

    const [[topup]] = await conn.query(
      'SELECT id, status FROM gateway_merchant_topups WHERE id=? FOR UPDATE',
      [paygpo_topup_id]
    );
    if (!topup) {
      await conn.rollback();
      return res.status(404).json({ ok: false, message: 'Topup not found' });
    }
    if (!['pending', 'waiting_payment'].includes(topup.status)) {
      await conn.rollback();
      return res.status(400).json({ ok: false, message: `Cannot assign bank in status: ${topup.status}` });
    }

    await conn.query('DELETE FROM gateway_merchant_topup_items WHERE topup_id=?', [paygpo_topup_id]);

    for (const item of items) {
      await conn.query(
        `INSERT INTO gateway_merchant_topup_items
         (topup_id, bank_name, account_name, account_no, receiver_phone, allocated_amount)
         VALUES (?, ?, ?, ?, ?, ?)`,
        [paygpo_topup_id, item.bank_name, item.account_name || null,
         item.account_no, item.receiver_phone || null, item.allocated_amount]
      );
    }

    await conn.query(
      "UPDATE gateway_merchant_topups SET status='waiting_payment' WHERE id=?",
      [paygpo_topup_id]
    );

    await conn.commit();
    res.json({ ok: true });
  } catch (e) {
    await conn.rollback();
    res.status(500).json({ ok: false, message: e.message });
  } finally {
    conn.release();
  }
});

async function syncTopupStatus(req, res) {
  const { paygpo_topup_id } = req.body;
  const items = Array.isArray(req.body?.items) ? req.body.items : [];
  const fallbackReceived = Number(req.body?.confirmed_amount || 0);

  if (!paygpo_topup_id) {
    return res.status(400).json({ ok: false, message: 'paygpo_topup_id required' });
  }

  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();

    const [[topup]] = await conn.query(
      `SELECT t.*, m.fee_rate, m.merchant_type, m.notify_url
       FROM gateway_merchant_topups t
       JOIN gateway_merchants m ON m.id = t.merchant_id
       WHERE t.id = ? FOR UPDATE`,
      [paygpo_topup_id]
    );
    if (!topup) {
      await conn.rollback();
      return res.status(404).json({ ok: false, message: 'Topup not found' });
    }
    if (!['pending', 'waiting_payment', 'paid_submitted', 'success'].includes(topup.status)) {
      await conn.rollback();
      return res.status(400).json({ ok: false, message: `Cannot sync in status: ${topup.status}` });
    }

    const previousReceived = Number(topup.received_amount || 0);
    const wasSuccess = topup.status === 'success';

    for (const item of items) {
      const bankName = String(item.bank_name || '').trim();
      const accountNo = String(item.account_no || '').trim();
      const allocatedAmount = Number(item.allocated_amount || 0);
      const itemStatus = String(item.status || '').trim();

      if (!['confirmed', 'cancelled'].includes(itemStatus)) continue;
      if (!bankName || !accountNo || allocatedAmount <= 0) continue;

      const [matchedRows] = await conn.query(
        `SELECT id
         FROM gateway_merchant_topup_items
         WHERE topup_id = ?
           AND LOWER(TRIM(bank_name)) = LOWER(TRIM(?))
           AND REPLACE(TRIM(account_no), ' ', '') = REPLACE(TRIM(?), ' ', '')
           AND allocated_amount = ?
         LIMIT 1 FOR UPDATE`,
        [paygpo_topup_id, bankName, accountNo, allocatedAmount]
      );

      if (matchedRows.length) {
        await conn.query(
          `UPDATE gateway_merchant_topup_items
           SET account_name = COALESCE(?, account_name),
               receiver_phone = COALESCE(?, receiver_phone),
               received_amount = ?,
               status = ?,
               payment_proof_url = COALESCE(?, payment_proof_url),
               merchant_paid_at = COALESCE(merchant_paid_at, NOW()),
               paid_submitted_at = COALESCE(paid_submitted_at, NOW())
           WHERE id = ?`,
          [
            item.account_name || null,
            item.receiver_phone || null,
            itemStatus === 'confirmed' ? Number(item.received_amount || allocatedAmount || 0) : 0,
            itemStatus,
            item.payment_proof_url || null,
            matchedRows[0].id
          ]
        );
      } else {
        const [fallbackRows] = await conn.query(
          `SELECT id
           FROM gateway_merchant_topup_items
           WHERE topup_id = ?
             AND LOWER(TRIM(bank_name)) = LOWER(TRIM(?))
             AND REPLACE(TRIM(account_no), ' ', '') = REPLACE(TRIM(?), ' ', '')
           ORDER BY id ASC
           LIMIT 1 FOR UPDATE`,
          [paygpo_topup_id, bankName, accountNo]
        );

        if (fallbackRows.length) {
          await conn.query(
            `UPDATE gateway_merchant_topup_items
             SET account_name = COALESCE(?, account_name),
                 receiver_phone = COALESCE(?, receiver_phone),
                 received_amount = ?,
                 status = ?,
                 payment_proof_url = COALESCE(?, payment_proof_url),
                 merchant_paid_at = COALESCE(merchant_paid_at, NOW()),
                 paid_submitted_at = COALESCE(paid_submitted_at, NOW())
             WHERE id = ?`,
            [
              item.account_name || null,
              item.receiver_phone || null,
              itemStatus === 'confirmed' ? Number(item.received_amount || allocatedAmount || 0) : 0,
              itemStatus,
              item.payment_proof_url || null,
              fallbackRows[0].id
            ]
          );
        } else {
          await conn.query(
            `INSERT INTO gateway_merchant_topup_items
             (topup_id, bank_name, account_name, account_no, receiver_phone, allocated_amount, received_amount, status, payment_proof_url, merchant_paid_at, paid_submitted_at)
             VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), NOW())`,
            [
              paygpo_topup_id,
              bankName,
              item.account_name || null,
              accountNo,
              item.receiver_phone || null,
              allocatedAmount,
              itemStatus === 'confirmed' ? Number(item.received_amount || allocatedAmount || 0) : 0,
              itemStatus,
              item.payment_proof_url || null
            ]
          );
        }
      }
    }

    const [[stats]] = await conn.query(
      `SELECT
         COALESCE(SUM(CASE WHEN status = 'confirmed' THEN received_amount ELSE 0 END), 0) AS confirmed_total,
         COALESCE(SUM(CASE WHEN status = 'confirmed' THEN 1 ELSE 0 END), 0) AS confirmed_count,
         COALESCE(SUM(CASE WHEN status = 'cancelled' THEN 1 ELSE 0 END), 0) AS cancelled_count,
         COALESCE(SUM(CASE WHEN status = 'assigned' THEN 1 ELSE 0 END), 0) AS assigned_count
       FROM gateway_merchant_topup_items
       WHERE topup_id = ?`,
      [paygpo_topup_id]
    );

    const confirmedTotalAmount = Number(stats?.confirmed_total || 0);
    const effectiveReceived = confirmedTotalAmount > 0 ? confirmedTotalAmount : fallbackReceived;
    const feeRule = await calcFee(conn, { merchantId: topup.merchant_id, channelType: 'topup', paymentMethod: topup.payment_method, amount: effectiveReceived, currency: topup.currency });
    const feeAmount = feeRule?.fee || 0;
    const creditAmount = Math.round((effectiveReceived - feeAmount) * 100) / 100;
    const previousCreditAmount = Number(topup.credit_amount || 0);
    const deltaCreditAmount = Math.max(creditAmount - previousCreditAmount, 0);

    const [[bal]] = await conn.query(
      'SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=? FOR UPDATE',
      [topup.merchant_id, topup.currency]
    );
    const before = bal ? Number(bal.available_balance) : 0;
    const after = before + deltaCreditAmount;

    if (bal) {
      await conn.query(
        'UPDATE gateway_merchant_balances SET available_balance=? WHERE merchant_id=? AND currency=?',
        [after, topup.merchant_id, topup.currency]
      );
    } else {
      await conn.query(
        'INSERT INTO gateway_merchant_balances (merchant_id, currency, available_balance) VALUES (?, ?, ?)',
        [topup.merchant_id, topup.currency, after]
      );
    }

    if (deltaCreditAmount > 0) {
      await conn.query(
        `INSERT INTO gateway_merchant_balance_logs
         (merchant_id, currency, change_type, amount, balance_before, balance_after, ref_type, ref_id, ref_no)
         VALUES (?, ?, 'topup', ?, ?, ?, 'topup', ?, ?)`,
        [topup.merchant_id, topup.currency, deltaCreditAmount, before, after, topup.id, topup.topup_no]
      );
    }

    let finalStatus = topup.status;
    if (stats.cancelled_count > 0 && stats.confirmed_count === 0 && stats.assigned_count === 0) {
      finalStatus = 'cancelled';
    } else if (stats.confirmed_count > 0 && stats.assigned_count === 0 && confirmedTotalAmount >= Number(topup.amount || 0)) {
      finalStatus = 'success';
    } else if (stats.confirmed_count > 0 || stats.cancelled_count > 0) {
      finalStatus = 'paid_submitted';
    }

    await conn.query(
      `UPDATE gateway_merchant_topups
       SET status=?,
           received_amount=?,
           fee_amount=?,
           credit_amount=?,
           completed_at=CASE WHEN ? = 'success' THEN NOW() ELSE completed_at END
       WHERE id=?`,
      [finalStatus, effectiveReceived, feeAmount, creditAmount, finalStatus, paygpo_topup_id]
    );

    await conn.commit();

    if (!wasSuccess && finalStatus === 'success' && topup.notify_url) {
      fireNotify(topup.notify_url, {
        topup_no: topup.topup_no,
        status: finalStatus,
        amount: Number(topup.amount),
        received_amount: effectiveReceived,
        fee_amount: feeAmount,
        credit_amount: creditAmount,
        currency: topup.currency,
      }).catch((e) => console.error('[topup notify_url]', e.message));
    }

    res.json({
      ok: true,
      balance_after: after,
      credit_amount: deltaCreditAmount,
      total_credit_amount: creditAmount,
      status: finalStatus,
      received_amount: effectiveReceived,
      previous_received_amount: previousReceived,
      delta_received_amount: Math.max(effectiveReceived - previousReceived, 0)
    });
  } catch (e) {
    await conn.rollback();
    res.status(500).json({ ok: false, message: e.message });
  } finally {
    conn.release();
  }
}

router.post('/status-sync', async (req, res) => {
  await syncTopupStatus(req, res);
});

// Backward-compatible alias used by older deployments.
router.post('/confirmed', async (req, res) => {
  await syncTopupStatus(req, res);
});

function fireNotify(url, payload) {
  return new Promise((resolve, reject) => {
    let parsedUrl;
    try { parsedUrl = new URL(url); } catch { return reject(new Error('Invalid notify_url')); }
    const data = JSON.stringify(payload);
    const lib = parsedUrl.protocol === 'https:' ? https : http;
    const req = lib.request(
      {
        hostname: parsedUrl.hostname,
        port: parsedUrl.port || (parsedUrl.protocol === 'https:' ? 443 : 80),
        path: parsedUrl.pathname + parsedUrl.search,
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

module.exports = router;
