const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const { canonicalizeProtocolRegion, getProtocolRegionOptions } = require('../../services/receiverRegionService');
const gpoManagement = require('../../utils/gpoManagementApi');

router.use(adminAuth);

async function loadRegions() {
  let regions = await gpoManagement.getRegions().catch(() => []);
  if (!Array.isArray(regions) || !regions.length) {
    const options = await getProtocolRegionOptions(db);
    regions = options.map((r) => ({ value: r.region, label: r.region }));
  }
  return regions;
}

router.get('/regions', async (req, res) => {
  try {
    const regions = await loadRegions();
    res.ok({
      regions: regions.map((r) => r.value),
      options: regions,
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/', async (req, res) => {
  const { region, status, keyword, no_region, page = 1, page_size = 20, sort = 'id', dir = 'desc' } = req.query;
  const limit = Math.min(Number(page_size) || 20, 100);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;

  // 排序白名单(防注入)。代付统计列是子查询别名,可直接 ORDER BY。
  const SORT_COLS = {
    id: 'ra.id',
    payout_success_count: 'payout_success_count',
    payout_success_amount: 'payout_success_amount',
    payout_total_count: 'payout_total_count',
    last_success_at: 'last_success_at',
  };
  const sortCol = SORT_COLS[String(sort)] || 'ra.id';
  const sortDir = String(dir).toLowerCase() === 'asc' ? 'ASC' : 'DESC';
  const orderBy = sortCol === 'last_success_at'
    ? `${sortCol} IS NULL, ${sortCol} ${sortDir}`   // 空的排最后
    : `${sortCol} ${sortDir}, ra.id DESC`;

  // Base filters shared by both the list query and the summary stats.
  // (status is applied only to the list/total, so the cards keep showing the
  //  full active/disabled breakdown even when filtering by one status.)
  const baseWhere = [];
  const baseParams = [];
  if (region)            { baseWhere.push('region = ?'); baseParams.push(region); }
  if (no_region === '1') { baseWhere.push("(region IS NULL OR region = '')"); }
  if (keyword) {
    baseWhere.push('(account_no LIKE ? OR account_name LIKE ?)');
    const kw = `%${keyword}%`;
    baseParams.push(kw, kw);
  }

  const where = [...baseWhere];
  const params = [...baseParams];
  if (status) { where.push('status = ?'); params.push(status); }

  const w  = where.length ? 'WHERE ' + where.join(' AND ') : '';
  const bw = baseWhere.length ? 'WHERE ' + baseWhere.join(' AND ') : '';
  try {
    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM gateway_receiver_accounts ${w}`, params);
    const [[stats]] = await db.query(
      `SELECT
         COUNT(*) AS total,
         SUM(status = 'active')   AS active,
         SUM(status = 'disabled') AS disabled,
         SUM(region IS NULL OR region = '') AS no_region
       FROM gateway_receiver_accounts ${bw}`,
      baseParams
    );
    // Per-receiver payout stats (correlated subqueries → only computed for the
    // page's rows; backed by idx_payout_account_no). Matched on account_no =
    // gateway_payout_tasks.payout_account_no.
    const [rows] = await db.query(
      `SELECT ra.*,
              (SELECT COUNT(*) FROM gateway_payout_tasks t
                 WHERE t.payout_account_no = ra.account_no AND t.status='success')       AS payout_success_count,
              (SELECT COALESCE(SUM(t.amount),0) FROM gateway_payout_tasks t
                 WHERE t.payout_account_no = ra.account_no AND t.status='success')       AS payout_success_amount,
              (SELECT COUNT(*) FROM gateway_payout_tasks t
                 WHERE t.payout_account_no = ra.account_no)                              AS payout_total_count,
              (SELECT MAX(t.finished_at) FROM gateway_payout_tasks t
                 WHERE t.payout_account_no = ra.account_no AND t.status='success')       AS last_success_at
       FROM gateway_receiver_accounts ra
       ${w}
       ORDER BY ${orderBy}
       LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    const regionOptions = await loadRegions();
    res.ok({
      list: rows,
      total: Number(total),
      page: Number(page),
      page_size: limit,
      regions: regionOptions.map((r) => r.value),
      region_options: regionOptions,
      stats: {
        total: Number(stats.total) || 0,
        active: Number(stats.active) || 0,
        disabled: Number(stats.disabled) || 0,
        no_region: Number(stats.no_region) || 0,
      },
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// Look up a single receiver by account number (mobile). Used by the manual
// transfer modal to prefill the last-known name + show last-payout GPO/time.
router.get('/lookup', async (req, res) => {
  const accountNo = String(req.query.account_no || '').trim();
  if (!accountNo) return res.fail('account_no is required');
  try {
    const [[row]] = await db.query(
      `SELECT account_no, account_name, region, status,
              last_gpo_code, last_gpo_account_id, last_payout_at, last_payout_task_id
         FROM gateway_receiver_accounts WHERE account_no = ? LIMIT 1`,
      [accountNo]
    );
    res.ok(row || null);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/:id', async (req, res) => {
  try {
    const [[row]] = await db.query('SELECT * FROM gateway_receiver_accounts WHERE id = ?', [req.params.id]);
    if (!row) return res.fail('Not found', 404);
    res.ok(row);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// Manually override region for a receiver account
router.post('/:id/set-region', async (req, res) => {
  const { region } = req.body || {};
  if (!region) return res.fail('region is required');
  try {
    const canonicalRegion = await canonicalizeProtocolRegion(db, region);
    if (!canonicalRegion) return res.fail('region must match an active protocol account region group', 400);
    const [[row]] = await db.query('SELECT id FROM gateway_receiver_accounts WHERE id = ?', [req.params.id]);
    if (!row) return res.fail('Not found', 404);
    await db.query('UPDATE gateway_receiver_accounts SET region = ?, updated_at = NOW() WHERE id = ?', [canonicalRegion, req.params.id]);
    res.ok({ region: canonicalRegion });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// Toggle status active/disabled
router.post('/:id/status', async (req, res) => {
  const { status } = req.body || {};
  if (!['active', 'disabled'].includes(status)) return res.fail('status must be active or disabled');
  try {
    await db.query('UPDATE gateway_receiver_accounts SET status = ?, updated_at = NOW() WHERE id = ?', [status, req.params.id]);
    res.ok({ status });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// 批量设区域 { ids:[...], region }
router.post('/batch-set-region', async (req, res) => {
  const { ids, region } = req.body || {};
  const list = (Array.isArray(ids) ? ids : []).map(Number).filter(Boolean);
  if (!list.length) return res.fail('ids required');
  if (!region) return res.fail('region is required');
  try {
    const canonicalRegion = await canonicalizeProtocolRegion(db, region);
    if (!canonicalRegion) return res.fail('region must match an active protocol account region group', 400);
    const ph = list.map(() => '?').join(',');
    const [r] = await db.query(
      `UPDATE gateway_receiver_accounts SET region = ?, updated_at = NOW() WHERE id IN (${ph})`,
      [canonicalRegion, ...list]
    );
    res.ok({ updated: r.affectedRows, region: canonicalRegion });
  } catch (e) { res.fail(e.message, 500); }
});

// 批量启用/停用 { ids:[...], status }
router.post('/batch-status', async (req, res) => {
  const { ids, status } = req.body || {};
  const list = (Array.isArray(ids) ? ids : []).map(Number).filter(Boolean);
  if (!list.length) return res.fail('ids required');
  if (!['active', 'disabled'].includes(status)) return res.fail('status must be active or disabled');
  try {
    const ph = list.map(() => '?').join(',');
    const [r] = await db.query(
      `UPDATE gateway_receiver_accounts SET status = ?, updated_at = NOW() WHERE id IN (${ph})`,
      [status, ...list]
    );
    res.ok({ updated: r.affectedRows, status });
  } catch (e) { res.fail(e.message, 500); }
});

module.exports = router;
