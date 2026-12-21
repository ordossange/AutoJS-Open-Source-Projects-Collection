const router = require('express').Router();
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');

router.use(merchantAuth);

// 代收订单列表(商户门户,会话鉴权)。永远按 merchant_id 隔离,商户仅见自己的订单。
// 不向商户泄露内部 GPO 协议账号 / 尝试 / 代理等信息。
router.get('/', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  const { status, keyword, date_from, date_to, all, page = 1, page_size = 20 } = req.query;
  const limit = Math.min(Number(page_size) || 20, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;

  const where = ['merchant_id=?'];
  const params = [merchantId];
  if (status) { where.push('status=?'); params.push(status); }
  if (keyword) {
    where.push('(order_no LIKE ? OR merchant_order_no LIKE ? OR customer_mobile LIKE ?)');
    params.push(`%${keyword}%`, `%${keyword}%`, `%${keyword}%`);
  }
  if (date_from) { where.push('created_at>=?'); params.push(`${date_from} 00:00:00`); }
  if (date_to)   { where.push('created_at<=?'); params.push(`${date_to} 23:59:59`); }
  const w = where.join(' AND ');

  const cols = `id,order_no,merchant_order_no,amount,currency,customer_pay_amount,
                credited_amount,merchant_fee,settle_amount,status,notify_status,
                created_at,paid_at`;

  try {
    if (all === '1' || all === 'true') {
      const [rows] = await db.query(
        `SELECT ${cols} FROM gateway_deposit_orders WHERE ${w}
         ORDER BY id DESC LIMIT 10000`,
        params
      );
      return res.ok({ list: rows, total: rows.length, page: 1, page_size: rows.length });
    }
    const [rows] = await db.query(
      `SELECT ${cols} FROM gateway_deposit_orders WHERE ${w}
       ORDER BY id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_deposit_orders WHERE ${w}`, params
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// 代收订单详情。按 merchant_id 隔离;附带上分成功的账变记录(settle_amount 入账)。
router.get('/:id', async (req, res) => {
  const merchantId = req.merchantUser.merchantId;
  try {
    const [rows] = await db.query(
      `SELECT id,order_no,merchant_order_no,amount,currency,status,customer_mobile,customer_name,
              fee_mode,cashout_amount,cashout_fee,customer_pay_amount,credited_amount,merchant_fee,
              settle_amount,notify_status,notify_count,expired_at,paid_at,created_at,updated_at
       FROM gateway_deposit_orders WHERE id=? AND merchant_id=?`,
      [req.params.id, merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);

    const [ledger] = await db.query(
      `SELECT id,currency,change_type,amount,balance_before,balance_after,ref_no,remark,created_at
       FROM gateway_merchant_balance_logs
       WHERE merchant_id=? AND ref_type='deposit_order' AND change_type='deposit_success' AND ref_id=?
       ORDER BY id DESC LIMIT 1`,
      [merchantId, rows[0].id]
    );

    res.ok({ order: rows[0], ledger: ledger[0] || null });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
