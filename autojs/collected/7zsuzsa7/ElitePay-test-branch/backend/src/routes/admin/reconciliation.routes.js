// 对账管理:日切对账批次/差异查询、手动重跑上游对账、差异标记处理。
// Read-only over money tables — the only writes here are gateway_recon_diff resolve fields.
const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const { runUpstream } = require('../../services/reconDiff.service');

router.use(adminAuth);

// DATETIME columns are Manila-local wall-clock — format to strings in SQL so the
// driver never re-shifts them into JS Date timezones.
const DT = "'%Y-%m-%d %H:%i:%s'";

/** JSON columns may come back as objects or strings depending on mysql2 — handle both. */
function parseJson(v) {
  if (v == null) return null;
  if (typeof v === 'object') return v;
  try { return JSON.parse(v); } catch { return null; }
}

/** DECIMAL comes back as number (decimalNumbers:true) — serialize to 2dp string. */
function money2(v) {
  return v == null ? null : Number(v).toFixed(2);
}

function mapBatch(r) {
  return {
    id: r.id,
    counterparty: r.counterparty,
    direction: r.direction,
    bizDate: r.bizDate,
    status: r.status,
    diffCount: r.diffCount,
    localSummary: parseJson(r.localSummary),
    remoteSummary: parseJson(r.remoteSummary),
    balance: parseJson(r.balance),
    errorMessage: r.errorMessage,
    startedAt: r.startedAt,
    finishedAt: r.finishedAt,
  };
}

const BATCH_SELECT = `
  SELECT b.id, b.counterparty, b.direction,
         DATE_FORMAT(b.biz_date, '%Y-%m-%d') AS bizDate,
         b.status, b.diff_count AS diffCount,
         b.local_summary_json  AS localSummary,
         b.remote_summary_json AS remoteSummary,
         b.balance_json        AS balance,
         b.error_message       AS errorMessage,
         DATE_FORMAT(b.started_at, ${DT})  AS startedAt,
         DATE_FORMAT(b.finished_at, ${DT}) AS finishedAt
    FROM gateway_recon_batch b`;

// GET /api/admin/reconciliation/batches?direction=&counterparty=&from=&to=&page=&pageSize=
router.get('/batches', async (req, res) => {
  const { direction, counterparty, from, to, page = 1, pageSize = 20 } = req.query;
  const limit = Math.min(Number(pageSize) || 20, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];

  if (direction && ['upstream', 'downstream'].includes(direction)) {
    where.push('b.direction=?'); params.push(direction);
  }
  if (counterparty) { where.push('b.counterparty=?'); params.push(counterparty); }
  if (from) { where.push('b.biz_date>=?'); params.push(from); }
  if (to)   { where.push('b.biz_date<=?'); params.push(to); }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';

  try {
    const [[{ total }]] = await db.query(
      `SELECT COUNT(*) AS total FROM gateway_recon_batch b ${w}`, params
    );
    const [rows] = await db.query(
      `${BATCH_SELECT} ${w} ORDER BY b.biz_date DESC, b.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows.map(mapBatch), total });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// GET /api/admin/reconciliation/batches/:id/diffs
router.get('/batches/:id/diffs', async (req, res) => {
  try {
    const [batchRows] = await db.query(`${BATCH_SELECT} WHERE b.id=?`, [req.params.id]);
    if (!batchRows[0]) return res.fail('Not found', 404);

    const [rows] = await db.query(
      `SELECT d.id, d.biz_type AS bizType, d.diff_type AS diffType,
              d.merchant_order_no AS merchantOrderNo,
              d.platform_order_no AS platformOrderNo,
              d.local_status  AS localStatus,
              d.remote_status AS remoteStatus,
              d.local_amount  AS localAmount,
              d.remote_amount AS remoteAmount,
              d.local_fee     AS localFee,
              d.remote_fee    AS remoteFee,
              d.resolved, d.resolve_note AS resolveNote
         FROM gateway_recon_diff d
        WHERE d.batch_id=?
        ORDER BY d.id ASC`,
      [req.params.id]
    );
    const list = rows.map(r => ({
      id: r.id,
      bizType: r.bizType,
      diffType: r.diffType,
      merchantOrderNo: r.merchantOrderNo,
      platformOrderNo: r.platformOrderNo,
      localStatus: r.localStatus,
      remoteStatus: r.remoteStatus,
      localAmount: money2(r.localAmount),
      remoteAmount: money2(r.remoteAmount),
      localFee: money2(r.localFee),
      remoteFee: money2(r.remoteFee),
      resolved: r.resolved,
      resolveNote: r.resolveNote,
    }));
    res.ok({ batch: mapBatch(batchRows[0]), list });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// POST /api/admin/reconciliation/run  body { bizDate }
// Manually re-runs the upstream PGPay reconciliation for that date.
router.post('/run', async (req, res) => {
  const bizDate = String((req.body && req.body.bizDate) || '').trim();
  if (!/^\d{4}-\d{2}-\d{2}$/.test(bizDate)) return res.fail('bizDate must be YYYY-MM-DD');
  try {
    const result = await runUpstream(bizDate, { providerCode: 'pgpay' });
    if (result.status === 'error') {
      return res.fail(result.error || 'reconciliation failed', 500);
    }
    res.ok({ batchId: result.batchId, status: result.status, diffCount: result.diffCount });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// POST /api/admin/reconciliation/diffs/:id/resolve  body { note }
router.post('/diffs/:id/resolve', async (req, res) => {
  const note = String((req.body && req.body.note) || '').trim();
  if (!note) return res.fail('note required');
  if (note.length > 500) return res.fail('note too long (max 500)');
  try {
    const [result] = await db.query(
      `UPDATE gateway_recon_diff
          SET resolved=1, resolved_by=?, resolved_at=NOW(), resolve_note=?
        WHERE id=?`,
      [req.admin.id, note, req.params.id]
    );
    if (!result.affectedRows) return res.fail('Not found', 404);
    res.ok({ id: Number(req.params.id), resolved: 1 });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
