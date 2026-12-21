const fs = require('fs');
const path = require('path');
const multer = require('multer');
const router = require('express').Router();
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');
const { pushMerchantTopup, syncMerchantTopupStatus, getAvailableBanks, getUsdtRate } = require('../../utils/gpoManagementTopupApi');
const topupEngine = require('../../services/topupEngine.service');

router.use(merchantAuth);

const receiptDir = path.join(process.cwd(), process.env.UPLOAD_DIR || 'uploads', 'merchant-topup-receipts');
if (!fs.existsSync(receiptDir)) {
  fs.mkdirSync(receiptDir, { recursive: true });
}

const receiptStorage = multer.diskStorage({
  destination: (_req, _file, cb) => cb(null, receiptDir),
  filename: (_req, file, cb) => {
    const ext = path.extname(file.originalname || '').toLowerCase();
    cb(null, `${Date.now()}-${Math.round(Math.random() * 1e9)}${ext}`);
  }
});

const uploadReceipt = multer({
  storage: receiptStorage,
  limits: { fileSize: 10 * 1024 * 1024 },
  fileFilter: (_req, file, cb) => {
    if (!file.mimetype.startsWith('image/') && file.mimetype !== 'application/pdf') {
      return cb(new Error('Only image/pdf files are allowed'));
    }
    cb(null, true);
  }
});

function normalizeTopupDisplayStatus(status) {
  const value = String(status || '').trim().toLowerCase();
  if (value === 'success') return 'confirmed';
  if (value === 'failed') return 'cancelled';
  if (value === 'paid_submitted') return 'partial';
  return value || null;
}

async function ensureItemReceiptColumns() {
  await db.query(
    `ALTER TABLE gateway_merchant_topup_items
     ADD COLUMN payment_proof_url VARCHAR(500) NULL AFTER receiver_phone`
  ).catch(() => {});
  await db.query(
    `ALTER TABLE gateway_merchant_topup_items
     ADD COLUMN merchant_paid_at DATETIME NULL AFTER payment_proof_url`
  ).catch(() => {});
  await db.query(
    `ALTER TABLE gateway_merchant_topup_items
     ADD COLUMN paid_submitted_at DATETIME NULL AFTER merchant_paid_at`
  ).catch(() => {});
  await db.query(
    `ALTER TABLE gateway_merchant_topup_items
     MODIFY status ENUM('assigned','paid_submitted','confirmed','cancelled') NOT NULL DEFAULT 'assigned'`
  ).catch(() => {});
}

ensureItemReceiptColumns().catch((e) => console.error('[merchant-topups] ensure item receipt columns failed:', e.message));

async function syncTopupStatusToGpoManagement(topupId, scopeItemId = null, overrideStatus = 'paid_submitted') {
  const [[topup]] = await db.query(
    `SELECT id, topup_no, status, payment_proof_url, merchant_paid_at, paid_submitted_at
     FROM gateway_merchant_topups
     WHERE id = ?
     LIMIT 1`,
    [topupId]
  );
  if (!topup) return;

  const itemSql = scopeItemId
    ? `SELECT i.id, i.bank_name, i.account_name, i.account_no, i.receiver_phone,
              i.allocated_amount, i.received_amount, i.status, i.payment_proof_url,
              i.merchant_paid_at, i.paid_submitted_at
       FROM gateway_merchant_topup_items i
       WHERE i.id = ? AND i.topup_id = ?`
    : `SELECT i.id, i.bank_name, i.account_name, i.account_no, i.receiver_phone,
              i.allocated_amount, i.received_amount, i.status, i.payment_proof_url,
              i.merchant_paid_at, i.paid_submitted_at
       FROM gateway_merchant_topup_items i
       WHERE i.topup_id = ?
       ORDER BY i.id ASC`;

  const itemParams = scopeItemId ? [scopeItemId, topupId] : [topupId];
  const [items] = await db.query(itemSql, itemParams);
  if (!items.length) return;

  const payloadItems = items.map((item) => ({
    bank_name: item.bank_name,
    account_name: item.account_name || null,
    account_no: item.account_no,
    receiver_phone: item.receiver_phone || null,
    allocated_amount: Number(item.allocated_amount || 0),
    received_amount: Number(item.received_amount || 0),
    status: overrideStatus || item.status || 'paid_submitted',
    payment_proof_url: item.payment_proof_url || topup.payment_proof_url || null,
    merchant_paid_at: item.merchant_paid_at || topup.merchant_paid_at || null,
    paid_submitted_at: item.paid_submitted_at || topup.paid_submitted_at || null
  }));

  await syncMerchantTopupStatus({
    paygpo_topup_id: topup.id,
    paygpo_topup_no: topup.topup_no,
    topup_status: overrideStatus || topup.status || 'paid_submitted',
    payment_proof_url: topup.payment_proof_url || null,
    merchant_paid_at: topup.merchant_paid_at || null,
    paid_submitted_at: topup.paid_submitted_at || null,
    items: payloadItems
  });
}

function genTopupNo() {
  const d = new Date().toISOString().slice(0, 10).replace(/-/g, '');
  return 'TU' + d + Math.random().toString(36).slice(2, 8).toUpperCase();
}

// Meta: available banks + current USDT rate + merchant's USDT address
router.get('/meta', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  try {
    const [[merchant]] = await db.query(
      'SELECT usdt_address FROM gateway_merchants WHERE id=? AND status="active"', [merchantId]
    );
    const [banksResult, rateResult] = await Promise.allSettled([
      getAvailableBanks(),
      getUsdtRate(),
    ]);
    res.ok({
      usdt_address: merchant?.usdt_address || null,
      banks: banksResult.status === 'fulfilled' ? (banksResult.value?.banks || []) : [],
      usdt_rate: rateResult.status === 'fulfilled' ? Number(rateResult.value?.final_internal_rate || rateResult.value?.rate || 0) : null,
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/', async (req, res) => {
  const { amount, remark, payment_method, preferred_banks } = req.body;
  const merchantId = req.merchantUser.merchantId;
  const method = String(payment_method || '').toUpperCase();
  const isUsdt = method === 'USDT';
  const poolChannel = ['COINS', 'PAYMONGO'].includes(method) ? method : null;   // 内充池通道:分配收款账号,入账自动上分
  const isCoins = !!poolChannel;

  if (!amount || Number(amount) <= 0) return res.fail('Valid amount required');
  try {
    const [[merchant]] = await db.query(
      'SELECT currency, merchant_name, usdt_address FROM gateway_merchants WHERE id=? AND status="active"', [merchantId]
    );
    if (!merchant) return res.fail('Merchant not found', 404);

    if (isCoins) {
      // ── Coins topup(专号自动上分)────────────────────────────────────────────
      // 建单 → 分配一个空闲 Coins 收款账号(独占)→ 返回收款手机号给商户付款。
      // 之后由 coinsTopupPoller 轮巡该账号入账,金额+时间窗匹配即自动上分。
      const topupNo = genTopupNo();
      const expireAt = new Date(Date.now() + 60 * 60 * 1000); // 1 小时
      const [r] = await db.query(
        `INSERT INTO gateway_merchant_topups
         (topup_no,merchant_id,amount,currency,status,expire_at,remark,payment_method,channel)
         VALUES (?,?,?,?,'pending',?,?,?,?)`,
        [topupNo, merchantId, amount, merchant.currency, expireAt, remark || null, poolChannel, poolChannel]
      );
      const topupId = r.insertId;
      try {
        const recv = await topupEngine.assign(topupId);
        return res.ok({
          id: topupId, topup_no: topupNo, status: 'waiting_payment', payment_method: poolChannel,
          amount: Number(amount), currency: merchant.currency,
          coins_account_id: recv?.account_ref || null,
          receiver_bank: poolChannel === 'PAYMONGO' ? 'PayMongo' : 'Coins',
          receiver_phone: recv?.receiver_phone || null,
          receiver_account: recv?.receiver_account || recv?.receiver_phone || null,
          receiver_name: recv?.receiver_name || null,
          expire_at: expireAt,
        });
      } catch (e) {
        // 无空闲收款账号:单保留 pending,提示稍后重试(管理员也可手动补分配)。
        return res.ok({
          id: topupId, topup_no: topupNo, status: 'pending', payment_method: poolChannel,
          amount: Number(amount), currency: merchant.currency,
          assigned: false, message: `暂无空闲 ${poolChannel === 'PAYMONGO' ? 'PayMongo' : 'Coins'} 收款账号,请稍后重试或联系客服: ` + e.message,
        });
      }
    }

    if (isUsdt) {
      // ── USDT topup ──────────────────────────────────────────────────────────
      if (!merchant.usdt_address) return res.fail('USDT address not configured for this merchant');

      // Fetch current rate
      let usdtRate;
      try {
        const rateData = await getUsdtRate();
        usdtRate = Number(rateData?.final_internal_rate || rateData?.rate || 0);
        if (!usdtRate || usdtRate <= 0) throw new Error('Invalid rate');
      } catch (e) {
        return res.fail('Cannot fetch USDT rate: ' + e.message);
      }

      const usdtAmount = Number(amount);
      const phpAmount = Math.round(usdtAmount * usdtRate * 100) / 100;

      // Prevent duplicate pending USDT topups with same amount for same merchant
      const [[dup]] = await db.query(
        `SELECT id FROM gateway_merchant_topups
         WHERE merchant_id=? AND payment_method='USDT' AND usdt_amount=? AND status='pending' AND expire_at > NOW()`,
        [merchantId, usdtAmount]
      );
      if (dup) return res.fail('A pending USDT topup with the same amount already exists. Please complete or cancel it first.');

      const topupNo = genTopupNo();
      const expireAt = new Date(Date.now() + 2 * 3600 * 1000); // 2 hours for USDT
      const [r] = await db.query(
        `INSERT INTO gateway_merchant_topups
         (topup_no,merchant_id,amount,currency,status,expire_at,remark,payment_method,usdt_amount,usdt_rate)
         VALUES (?,?,?,?,'pending',?,?,'USDT',?,?)`,
        [topupNo, merchantId, phpAmount, merchant.currency, expireAt, remark || null, usdtAmount, usdtRate]
      );
      // Push to GPO Management for accounting (best-effort, non-blocking)
      const topupId = r.insertId;
      pushMerchantTopup({
        paygpo_topup_id: topupId,
        paygpo_topup_no: topupNo,
        paygpo_merchant_id: merchantId,
        merchant_name: merchant.merchant_name,
        amount: phpAmount,
        currency: merchant.currency,
        payment_method: 'USDT',
        usdt_amount: usdtAmount,
        usdt_rate: usdtRate,
      }).then((data) => {
        if (data && data.gpo_order_id) {
          db.query(
            'UPDATE gateway_merchant_topups SET gpo_order_id=?, gpo_order_no=? WHERE id=?',
            [data.gpo_order_id, data.gpo_order_no || null, topupId]
          ).catch(() => {});
        }
      }).catch((e) => console.error('[usdt-topup] GPO Management push failed:', e.message, e.stack));

      return res.ok({
        id: r.insertId, topup_no: topupNo, status: 'pending',
        payment_method: 'USDT', usdt_amount: usdtAmount, usdt_rate: usdtRate,
        php_amount: phpAmount, usdt_address: merchant.usdt_address,
      });
    }

    // ── PHP topup ────────────────────────────────────────────────────────────
    const topupNo = genTopupNo();
    const expireAt = new Date(Date.now() + 24 * 3600 * 1000);
    const [r] = await db.query(
      `INSERT INTO gateway_merchant_topups
       (topup_no,merchant_id,amount,currency,status,expire_at,remark,payment_method)
       VALUES (?,?,?,?,'pending',?,?,'PHP')`,
      [topupNo, merchantId, amount, merchant.currency, expireAt, remark || null]
    );
    const topupId = r.insertId;

    const banks = Array.isArray(preferred_banks) ? preferred_banks.filter(Boolean) : [];
    pushMerchantTopup({
      paygpo_topup_id: topupId,
      paygpo_topup_no: topupNo,
      paygpo_merchant_id: merchantId,
      merchant_name: merchant.merchant_name,
      amount: Number(amount),
      currency: merchant.currency,
      preferred_banks: banks,
    }).then((data) => {
      if (data && data.gpo_order_id) {
        db.query(
          'UPDATE gateway_merchant_topups SET gpo_order_id=?, gpo_order_no=? WHERE id=?',
          [data.gpo_order_id, data.gpo_order_no || null, topupId]
        ).catch(() => {});
      }
    }).catch((e) => console.warn('[topup] GPO Management push failed:', e.message));

    res.ok({ id: topupId, topup_no: topupNo, status: 'pending' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  const { status, page = 1, page_size = 20 } = req.query;
  const limit = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = ['merchant_id=?']; const params = [merchantId];
  if (status) {
    const normalized = normalizeTopupDisplayStatus(status);
    if (normalized === 'confirmed') {
      where.push(`status IN ('confirmed', 'success')`);
    } else if (normalized === 'cancelled') {
      where.push(`status IN ('cancelled', 'failed')`);
    } else if (normalized === 'partial') {
      where.push(`status IN ('paid_submitted', 'partial')`);
    } else if (normalized) {
      where.push('status=?');
      params.push(normalized);
    }
  }
  try {
    const [rows] = await db.query(
      `SELECT id,topup_no,amount,currency,status,
              assigned_bank_name,assigned_account_name,assigned_account_no,assigned_receiver_phone,
              payment_proof_url,merchant_paid_at,expire_at,created_at
       FROM gateway_merchant_topups WHERE ${where.join(' AND ')}
       ORDER BY id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_merchant_topups WHERE ${where.join(' AND ')}`, params
    );
    res.ok({
      list: rows.map((row) => ({
        ...row,
        status: normalizeTopupDisplayStatus(row.status)
      })),
      total,
      page: Number(page),
      page_size: limit
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:id', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  try {
    const [rows] = await db.query(
      `SELECT t.id,t.topup_no,t.amount,t.currency,t.status,
              t.assigned_bank_name,t.assigned_account_name,t.assigned_account_no,t.assigned_receiver_phone,
              t.received_amount,t.fee_amount,t.credit_amount,t.gpo_order_no,
              t.payment_proof_url,t.merchant_paid_at,t.paid_submitted_at,t.completed_at,t.expire_at,t.remark,t.created_at,
              t.payment_method,t.usdt_amount,t.usdt_rate,t.usdt_tx_hash,
              m.usdt_address
       FROM gateway_merchant_topups t
       JOIN gateway_merchants m ON m.id=t.merchant_id
       WHERE t.id=? AND t.merchant_id=?`,
      [req.params.id, merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const [items] = await db.query(
      `SELECT id, bank_name,account_name,account_no,receiver_phone,allocated_amount,received_amount,status,
              payment_proof_url,merchant_paid_at,paid_submitted_at
       FROM gateway_merchant_topup_items WHERE topup_id=? ORDER BY id ASC`,
      [req.params.id]
    );
    res.ok({
      ...rows[0],
      status: normalizeTopupDisplayStatus(rows[0].status),
      bank_items: items.map((item) => ({
        ...item,
        status: normalizeTopupDisplayStatus(item.status)
      }))
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/:id/paid', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  const { payment_proof_url } = req.body;
  try {
    const [rows] = await db.query(
      'SELECT id,status FROM gateway_merchant_topups WHERE id=? AND merchant_id=?',
      [req.params.id, merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    if (rows[0].status !== 'waiting_payment') return res.fail('Cannot submit in status: ' + rows[0].status);
    await db.query(
      `UPDATE gateway_merchant_topups SET status='paid_submitted',
         merchant_paid_at=NOW(),paid_submitted_at=NOW(),payment_proof_url=? WHERE id=?`,
      [payment_proof_url || null, req.params.id]
    );
    await db.query(
      `UPDATE gateway_merchant_topup_items
       SET status='paid_submitted',
           merchant_paid_at=COALESCE(merchant_paid_at, NOW()),
           paid_submitted_at=NOW(),
           payment_proof_url=COALESCE(?, payment_proof_url)
       WHERE topup_id=? AND status='assigned'`,
      [payment_proof_url || null, req.params.id]
    );
    syncTopupStatusToGpoManagement(req.params.id, null, 'paid_submitted').catch((e) => {
      console.warn('[topup] sync paid_submitted to GPO Management failed:', e.message);
    });
    res.ok({ status: 'paid_submitted' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/items/:itemId/receipt', uploadReceipt.single('file'), async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  try {
    if (!req.file) return res.fail('No file uploaded');

    const itemId = Number(req.params.itemId);
    const fileUrl = `/uploads/merchant-topup-receipts/${req.file.filename}`;

    const [rows] = await db.query(
      `SELECT i.id, i.topup_id, i.payment_proof_url, t.merchant_id
       FROM gateway_merchant_topup_items i
       JOIN gateway_merchant_topups t ON t.id = i.topup_id
       WHERE i.id=? AND t.merchant_id=?`,
      [itemId, merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);

    await db.query(
      `UPDATE gateway_merchant_topup_items
       SET payment_proof_url=?, paid_submitted_at=COALESCE(paid_submitted_at, NOW())
       WHERE id=?`,
      [fileUrl, itemId]
    );

    res.ok({ file_url: fileUrl });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/items/:itemId/paid', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  const { payment_proof_url } = req.body || {};
  try {
    const itemId = Number(req.params.itemId);
    const [rows] = await db.query(
      `SELECT i.id, i.topup_id, i.status, i.payment_proof_url, t.merchant_id, t.status AS topup_status
       FROM gateway_merchant_topup_items i
       JOIN gateway_merchant_topups t ON t.id = i.topup_id
       WHERE i.id=? AND t.merchant_id=?`,
      [itemId, merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    if (!['assigned', 'paid_submitted'].includes(rows[0].status)) {
      return res.fail('Cannot mark item paid in status: ' + rows[0].status);
    }

    const proofUrl = payment_proof_url || rows[0].payment_proof_url || null;
    await db.query(
      `UPDATE gateway_merchant_topup_items
       SET status='paid_submitted',
           merchant_paid_at=NOW(),
           paid_submitted_at=NOW(),
           payment_proof_url=?
       WHERE id=?`,
      [proofUrl, itemId]
    );

    await db.query(
      `UPDATE gateway_merchant_topups
       SET status='paid_submitted',
           merchant_paid_at=COALESCE(merchant_paid_at, NOW()),
           paid_submitted_at=NOW(),
           payment_proof_url=COALESCE(?, payment_proof_url)
       WHERE id=? AND status='waiting_payment'`,
      [proofUrl, rows[0].topup_id]
    );
    syncTopupStatusToGpoManagement(rows[0].topup_id, itemId, 'paid_submitted').catch((e) => {
      console.warn('[topup] sync paid_submitted item to GPO Management failed:', e.message);
    });

    res.ok({ status: 'paid_submitted' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
