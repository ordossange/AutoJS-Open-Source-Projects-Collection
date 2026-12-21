const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const { syncMerchantTopupStatus } = require('../../utils/gpoManagementTopupApi');
const { calcFee } = require('../../services/feeCalculation.service');
const topupEngine = require('../../services/topupEngine.service');
const telegramNotify = require('../../services/telegramNotify.service');

router.use(adminAuth);

function genTopupNo() {
  const d = new Date().toISOString().slice(0, 10).replace(/-/g, '');
  return 'TU' + d + Math.random().toString(36).slice(2, 8).toUpperCase();
}

router.get('/', async (req, res) => {
  const { merchant_id, status, page = 1, page_size = 20 } = req.query;
  const limit = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];
  if (merchant_id) { where.push('t.merchant_id=?'); params.push(merchant_id); }
  if (status)      { where.push('t.status=?');      params.push(status); }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const [rows] = await db.query(
      `SELECT t.*, m.merchant_name FROM gateway_merchant_topups t
       JOIN gateway_merchants m ON m.id=t.merchant_id
       ${w} ORDER BY t.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_merchant_topups t ${w}`, params
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:id', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT t.*, m.merchant_name FROM gateway_merchant_topups t
       JOIN gateway_merchants m ON m.id=t.merchant_id WHERE t.id=?`,
      [req.params.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    const [items] = await db.query(
      `SELECT id, bank_name, account_name, account_no, allocated_amount,
              received_amount, status, payment_proof_url, paid_submitted_at
       FROM gateway_merchant_topup_items WHERE topup_id=? ORDER BY id ASC`,
      [req.params.id]
    );
    res.ok({ ...rows[0], bank_items: items });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/', async (req, res) => {
  const { merchant_id, amount, currency = 'PHP', remark, payment_method } = req.body;
  if (!merchant_id || !amount) return res.fail('merchant_id and amount required');
  if (Number(amount) <= 0) return res.fail('Amount must be positive');
  const poolChannel = ['COINS', 'PAYMONGO'].includes(String(payment_method || '').toUpperCase()) ? String(payment_method).toUpperCase() : null;
  const isCoins = !!poolChannel;
  try {
    const [ms] = await db.query(
      'SELECT id FROM gateway_merchants WHERE id=? AND status="active"', [merchant_id]
    );
    if (!ms[0]) return res.fail('Merchant not found or disabled', 404);
    const topupNo = genTopupNo();
    const expireAt = new Date(Date.now() + (isCoins ? 1 : 24) * 3600 * 1000);
    const [r] = await db.query(
      `INSERT INTO gateway_merchant_topups (topup_no,merchant_id,amount,currency,status,expire_at,remark,payment_method,channel)
       VALUES (?,?,?,?,'pending',?,?,?,?)`,
      [topupNo, merchant_id, amount, currency, expireAt, remark || null, poolChannel || 'PHP', poolChannel]
    );
    const topupId = r.insertId;
    if (isCoins) {
      // Coins:从内充池自动分配一个空闲收款账号,轮巡器到账后自动上分
      try {
        const recv = await topupEngine.assign(topupId);
        return res.ok({
          id: topupId, topup_no: topupNo, status: 'waiting_payment', payment_method: poolChannel,
          coins_account_id: recv?.account_ref || null,
          assigned_account_no: recv?.receiver_account || recv?.receiver_phone || null,
          assigned_account_name: recv?.receiver_name || null,
        });
      } catch (e) {
        return res.ok({ id: topupId, topup_no: topupNo, status: 'pending', payment_method: poolChannel, assigned: false, message: `暂无空闲 ${poolChannel} 收款账号(先在「商户内充池」加账号/同步钱包): ` + e.message });
      }
    }
    res.ok({ id: topupId, topup_no: topupNo });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/:id/assign-bank', async (req, res) => {
  const { assigned_bank_account_id, assigned_bank_name, assigned_account_name, assigned_account_no, assigned_receiver_phone } = req.body;
  if (!assigned_bank_name || !assigned_account_no) return res.fail('assigned_bank_name and assigned_account_no required');
  try {
    const [rows] = await db.query('SELECT status FROM gateway_merchant_topups WHERE id=?', [req.params.id]);
    if (!rows[0]) return res.fail('Not found', 404);
    if (!['pending','waiting_payment'].includes(rows[0].status)) return res.fail('Cannot assign bank in status: ' + rows[0].status);
    await db.query(
      `UPDATE gateway_merchant_topups SET status='waiting_payment',
         assigned_bank_account_id=?,assigned_bank_name=?,assigned_account_name=?,
         assigned_account_no=?,assigned_receiver_phone=? WHERE id=?`,
      [assigned_bank_account_id || null, assigned_bank_name, assigned_account_name || null,
       assigned_account_no, assigned_receiver_phone || null, req.params.id]
    );
    res.ok({ status: 'waiting_payment' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/:id/confirm', requirePermission('action.topup.approve'), async (req, res) => {
  const { remark } = req.body;
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[topup]] = await conn.query(
      'SELECT * FROM gateway_merchant_topups WHERE id=? FOR UPDATE', [req.params.id]
    );
    if (!topup) { await conn.rollback(); return res.fail('Not found', 404); }
    if (topup.status === 'success') { await conn.rollback(); return res.ok({ status: 'success', idempotent: true }); }
    if (!['pending','waiting_payment','paid_submitted'].includes(topup.status)) {
      await conn.rollback();
      return res.fail('Cannot confirm in status: ' + topup.status);
    }

    const [[bal]] = await conn.query(
      'SELECT available_balance FROM gateway_merchant_balances WHERE merchant_id=? AND currency=? FOR UPDATE',
      [topup.merchant_id, topup.currency]
    );
    const feeRule = await calcFee(conn, { merchantId: topup.merchant_id, channelType: 'topup', paymentMethod: topup.payment_method, amount: Number(topup.amount), currency: topup.currency });
    const feeAmount = feeRule?.fee || 0;
    const creditAmount = Math.max(0, Math.round((Number(topup.amount) - feeAmount) * 100) / 100);
    const before = bal ? Number(bal.available_balance) : 0;
    const after  = before + creditAmount;

    if (bal) {
      await conn.query(
        'UPDATE gateway_merchant_balances SET available_balance=? WHERE merchant_id=? AND currency=?',
        [after, topup.merchant_id, topup.currency]
      );
    } else {
      await conn.query(
        'INSERT INTO gateway_merchant_balances (merchant_id,currency,available_balance) VALUES (?,?,?)',
        [topup.merchant_id, topup.currency, after]
      );
    }

    await conn.query(
      `INSERT INTO gateway_merchant_balance_logs
         (merchant_id,currency,change_type,amount,balance_before,balance_after,ref_type,ref_id,ref_no,remark)
       VALUES (?,?,'topup',?,?,?,'topup',?,?,?)`,
      [topup.merchant_id, topup.currency, creditAmount, before, after, topup.id, topup.topup_no, remark || `Admin force confirmed topup from ${topup.status}`]
    );

    await conn.query(
      `UPDATE gateway_merchant_topups SET status='success',confirmed_by=?,confirmed_at=NOW(),
         completed_at=NOW(),received_amount=?,fee_amount=?,credit_amount=?,remark=COALESCE(?,remark) WHERE id=?`,
      [req.admin.id, topup.amount, feeAmount, creditAmount, remark || `Admin force confirmed from ${topup.status}`, req.params.id]
    );

    await conn.commit();
    telegramNotify.notifyMerchant(topup.merchant_id, 'topup_success', [
      '✅ <b>内充成功 / Topup Success</b>',
      `内充单 / Topup: <code>${telegramNotify.escapeHtml(topup.topup_no)}</code>`,
      `金额 / Amount: ${telegramNotify.escapeHtml(topup.currency)} ${telegramNotify.money(topup.amount)}`,
      `手续费 / Fee: ${telegramNotify.money(feeAmount)}`,
      `实际上分 / Credited: <b>${telegramNotify.money(creditAmount)}</b>`,
      `最新余额 / Balance: <b>${telegramNotify.money(after)}</b>`,
      `时间 / Time: ${telegramNotify.manilaTime()}`,
    ].join('\n')).catch(() => {});
    res.ok({ status: 'success', fee_amount: feeAmount, credit_amount: creditAmount, balance_after: after });
  } catch (e) {
    await conn.rollback();
    res.fail(e.message, 500);
  } finally {
    conn.release();
  }
});

router.post('/:id/reject', requirePermission('action.topup.approve'), async (req, res) => {
  const { remark } = req.body;
  try {
    const [rows] = await db.query(
      'SELECT t.status, t.topup_no, t.payment_method, t.gpo_order_id, t.gpo_order_no FROM gateway_merchant_topups t WHERE t.id=?',
      [req.params.id]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    if (rows[0].status === 'success') return res.fail('Cannot reject a confirmed topup');
    if (rows[0].status === 'failed')  return res.ok({ status: 'failed', idempotent: true });
    await db.query(
      'UPDATE gateway_merchant_topups SET status="failed", completed_at=NOW(), remark=COALESCE(?,remark) WHERE id=?',
      [remark || null, req.params.id]
    );
    // Sync cancellation to GPO Management (best-effort)
    if (rows[0].gpo_order_id || rows[0].gpo_order_no) {
      syncMerchantTopupStatus({
        paygpo_topup_id: Number(req.params.id),
        paygpo_topup_no: rows[0].topup_no,
        topup_status: 'cancelled',
      }).catch((e) => console.warn('[admin-reject] GPO Management sync failed:', e.message));
    }
    res.ok({ status: 'failed' });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── 更正内充金额 / 上分金额(临时工具,只改记录数字,不动商户余额) ─────────────────
// 历史数据不准确,用于修正 received_amount(内充金额) 与 credit_amount(上分金额)。
// 手续费 fee_amount 由二者反推 = 内充金额 - 上分金额。余额保持不变。
router.post('/:id/correct', requirePermission('action.topup.approve'), async (req, res) => {
  try {
    const received = Number(req.body.received_amount);
    const credit   = Number(req.body.credit_amount);
    if (!Number.isFinite(received) || received < 0) return res.fail('内充金额无效', 400);
    if (!Number.isFinite(credit)   || credit   < 0) return res.fail('上分金额无效', 400);
    if (credit > received) return res.fail('上分金额不能大于内充金额', 400);

    const [rows] = await db.query('SELECT id FROM gateway_merchant_topups WHERE id=?', [req.params.id]);
    if (!rows[0]) return res.fail('Not found', 404);

    const fee = Math.round((received - credit) * 100) / 100;
    await db.query(
      `UPDATE gateway_merchant_topups
          SET received_amount=?, credit_amount=?, fee_amount=?
        WHERE id=?`,
      [received, credit, fee, req.params.id]
    );
    res.ok({ received_amount: received, credit_amount: credit, fee_amount: fee });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
