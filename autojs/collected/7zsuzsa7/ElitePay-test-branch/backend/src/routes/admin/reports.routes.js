// 数据报表:按完成时间(completed_at/finished_at)归到 日/月,统计 代收/代付/内充 的成功业绩。
const express = require('express');
const router = express.Router();
const db = require('../../config/db');

// GET /admin/reports/summary?granularity=day|month&from=YYYY-MM-DD&to=YYYY-MM-DD
router.get('/summary', async (req, res) => {
  try {
    const granularity = req.query.granularity === 'month' ? 'month' : 'day';
    const fmt = granularity === 'month' ? '%Y-%m' : '%Y-%m-%d';

    // 默认范围:日=近30天,月=近12个月。前端也可传 from/to。
    const from = String(req.query.from || '').trim() || null;
    const to   = String(req.query.to || '').trim() || null;
    const range = (col) => {
      const c = []; const p = [];
      if (from) { c.push(`${col} >= ?`); p.push(from + ' 00:00:00'); }
      if (to)   { c.push(`${col} <= ?`); p.push(to + ' 23:59:59'); }
      if (!from && !to) {
        c.push(granularity === 'month' ? `${col} >= (NOW() - INTERVAL 12 MONTH)` : `${col} >= (NOW() - INTERVAL 30 DAY)`);
      }
      return { sql: c.length ? 'AND ' + c.join(' AND ') : '', params: p };
    };

    // 代收(payment_orders,成功,按 completed_at)
    const rDep = range('completed_at');
    const [dep] = await db.query(
      `SELECT DATE_FORMAT(completed_at, ?) AS bucket,
              COUNT(*) AS cnt, COALESCE(SUM(amount),0) AS amount, COALESCE(SUM(fee_amount),0) AS fee
         FROM gateway_payment_orders
        WHERE status='success' AND completed_at IS NOT NULL ${rDep.sql}
        GROUP BY bucket`, [fmt, ...rDep.params]
    );

    // 代付(gateway_payout_tasks,成功,按 finished_at)
    const rPay = range('finished_at');
    const [pay] = await db.query(
      `SELECT DATE_FORMAT(finished_at, ?) AS bucket,
              COUNT(*) AS cnt, COALESCE(SUM(amount),0) AS amount, COALESCE(SUM(fee),0) AS fee
         FROM gateway_payout_tasks
        WHERE status='success' AND finished_at IS NOT NULL ${rPay.sql}
        GROUP BY bucket`, [fmt, ...rPay.params]
    );

    // 内充(gateway_merchant_topups,成功,按 completed_at)。新旧两套口径:
    //  · 新记录(有记录手续费 fee_amount>0):上分时按实收扣费,直接用存的实收/手续费/上分。
    //  · 旧记录(fee_amount=0/NULL):历史直接扣费上分、实收没准确记录 → 以上分金额按固定 1.2% 反推
    //    实收=上分/(1-1.2%),手续费=实收-上分。
    const rTop = range('completed_at');
    const [top] = await db.query(
      `SELECT DATE_FORMAT(completed_at, ?) AS bucket,
              COUNT(*) AS cnt,
              COALESCE(SUM(COALESCE(credit_amount, amount)),0) AS credit,
              COALESCE(SUM(CASE WHEN fee_amount > 0 THEN received_amount
                                ELSE COALESCE(credit_amount, amount) / 0.988 END),0) AS received,
              COALESCE(SUM(CASE WHEN fee_amount > 0 THEN fee_amount
                                ELSE COALESCE(credit_amount, amount) * 0.012 / 0.988 END),0) AS fee
         FROM gateway_merchant_topups
        WHERE status='success' AND completed_at IS NOT NULL ${rTop.sql}
        GROUP BY bucket`, [fmt, ...rTop.params]
    );

    // 合并到以 bucket 为键的行
    const map = {};
    const row = (b) => (map[b] = map[b] || {
      bucket: b,
      deposit: { cnt: 0, amount: 0, fee: 0 },
      payout:  { cnt: 0, amount: 0, fee: 0 },
      topup:   { cnt: 0, received: 0, fee: 0, credit: 0 },
    });
    for (const d of dep) { const r = row(d.bucket); r.deposit = { cnt: Number(d.cnt), amount: Number(d.amount), fee: Number(d.fee) }; }
    for (const p of pay) { const r = row(p.bucket); r.payout  = { cnt: Number(p.cnt), amount: Number(p.amount), fee: Number(p.fee) }; }
    for (const t of top) {
      const r = row(t.bucket);
      r.topup = {
        cnt: Number(t.cnt),
        received: Math.round(Number(t.received) * 100) / 100,
        fee: Math.round(Number(t.fee) * 100) / 100,
        credit: Math.round(Number(t.credit) * 100) / 100,
      };
    }

    const rows = Object.values(map).sort((a, b) => (a.bucket < b.bucket ? 1 : -1)); // 新→旧

    // 总计
    const totals = {
      deposit: { cnt: 0, amount: 0, fee: 0 },
      payout:  { cnt: 0, amount: 0, fee: 0 },
      topup:   { cnt: 0, received: 0, fee: 0, credit: 0 },
    };
    for (const r of rows) {
      totals.deposit.cnt += r.deposit.cnt; totals.deposit.amount += r.deposit.amount; totals.deposit.fee += r.deposit.fee;
      totals.payout.cnt  += r.payout.cnt;  totals.payout.amount  += r.payout.amount;  totals.payout.fee  += r.payout.fee;
      totals.topup.cnt   += r.topup.cnt;   totals.topup.received += r.topup.received; totals.topup.fee   += r.topup.fee; totals.topup.credit += r.topup.credit;
    }

    res.ok({ granularity, rows, totals });
  } catch (e) { res.fail(e.message, 500); }
});

module.exports = router;
