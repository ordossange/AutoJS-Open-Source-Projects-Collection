const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const { invalidateCache: invalidateSiteGuard } = require('../../middleware/siteGuard');
const { getProtocolRegionOptions } = require('../../services/receiverRegionService');
const { getStatus: getHeldTasksStatus }     = require('../../jobs/releaseHeldPayoutTasks');
const { getStatus: getCallbackRetryStatus } = require('../../jobs/retryPayoutCallbacks');
const { getStatus: getExpireOrdersStatus }  = require('../../jobs/expirePaymentOrders');
const { getStatus: getPayoutQueueStatus }   = require('../../jobs/payoutDispatchQueue');
const { getStatus: getProtocolWorkerStatus } = require('../../workers/protocolWorker');
const { clearTokenCache } = require('../../utils/telegramBot');

router.use(adminAuth);

// ── System Settings ───────────────────────────────────────────────────────────

router.get('/settings', async (req, res) => {
  const { group_name, keyword } = req.query;
  const where = [];
  const params = [];

  if (group_name) { where.push('group_name = ?');     params.push(group_name); }
  if (keyword) {
    where.push('(setting_key LIKE ? OR label LIKE ? OR description LIKE ?)');
    const kw = `%${keyword}%`;
    params.push(kw, kw, kw);
  }

  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const [rows] = await db.query(
      `SELECT id, setting_key, setting_value, value_type, group_name, label, description, is_public, is_enabled, updated_at
       FROM system_settings ${w}
       ORDER BY group_name ASC, setting_key ASC`,
      params
    );
    res.ok({ list: rows });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.put('/settings/:key', requirePermission('action.system.settings.save'), async (req, res) => {
  const { key } = req.params;
  const { setting_value, createIfMissing = false } = req.body ?? {};

  try {
    const [[row]] = await db.query(
      'SELECT id, value_type FROM system_settings WHERE setting_key = ?', [key]
    );

    if (!row && !createIfMissing) {
      return res.fail(`Setting '${key}' not found`, 404);
    }

    const valueType = row?.value_type || 'string';
    const strVal = setting_value === null || setting_value === undefined ? null : String(setting_value);

    // Type validation
    if (valueType === 'number' && strVal !== null) {
      if (isNaN(Number(strVal))) return res.fail('Value must be a number', 400);
    }
    if (valueType === 'boolean' && strVal !== null) {
      if (!['true', 'false', '1', '0'].includes(strVal.toLowerCase())) {
        return res.fail('Value must be true or false', 400);
      }
    }

    if (row) {
      await db.query(
        'UPDATE system_settings SET setting_value = ?, updated_at = NOW() WHERE setting_key = ?',
        [strVal, key]
      );
    } else {
      await db.query(
        'INSERT INTO system_settings (setting_key, setting_value) VALUES (?, ?)',
        [key, strVal]
      );
    }

    const [[updated]] = await db.query(
      'SELECT id, setting_key, setting_value, value_type, group_name, label, description, is_enabled, updated_at FROM system_settings WHERE setting_key = ?',
      [key]
    );

    // If Telegram bot token changed, clear the in-memory cache
    if (key === 'TELEGRAM_BOT_TOKEN') clearTokenCache();
    // If site_enabled changed, immediately invalidate the guard cache
    if (key === 'site_enabled') invalidateSiteGuard();

    res.ok(updated);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Region Overview ───────────────────────────────────────────────────────────

router.get('/region-overview', async (req, res) => {
  try {
    const [protocolRegions, receiverRows] = await Promise.all([
      getProtocolRegionOptions(db),
      db.query(
        `SELECT region,
                COUNT(*) AS receiver_count,
                SUM(status = 'active') AS active_receiver_count
         FROM gateway_receiver_accounts
         WHERE region IS NOT NULL AND region != ''
         GROUP BY region`
      ).then(([rows]) => rows),
    ]);

    // Count common (no region) receivers
    const [[{ common_count }]] = await db.query(
      `SELECT COUNT(*) AS common_count FROM gateway_receiver_accounts
       WHERE status = 'active' AND (region IS NULL OR region = '')`
    );

    const rcMap = {};
    receiverRows.forEach((r) => {
      rcMap[r.region] = {
        receiver_count: Number(r.receiver_count),
        active_receiver_count: Number(r.active_receiver_count),
      };
    });

    // Build unified region list (union of usable protocol account groups + receiver regions)
    const allRegions = new Set([
      ...protocolRegions.map((r) => r.region),
      ...receiverRows.map((r) => r.region),
    ]);

    const regions = [...allRegions].sort().map((region) => {
      const protocol = protocolRegions.find((g) => g.region === region);
      const rc = rcMap[region] || { receiver_count: 0, active_receiver_count: 0 };
      const gpo_count = Number(protocol?.protocol_account_count || 0);
      const binding_count = Number(protocol?.binding_count || 0);
      const need_attention = gpo_count > 0 && rc.active_receiver_count === 0;
      return {
        region,
        gpo_count,
        binding_count,
        receiver_count: rc.receiver_count,
        active_receiver_count: rc.active_receiver_count,
        need_attention,
      };
    });

    res.ok({ regions, common_receiver_count: Number(common_count) });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Scheduler Status ──────────────────────────────────────────────────────────

router.get('/scheduler-status', async (req, res) => {
  const gpoBreakerOpen = await require('../../services/gpoBreaker.service').listOpen().catch(() => []);
  const usdtEnabled = process.env.USDT_MONITOR_ENABLED === 'true';
  const usdtIntervalMs = Number(process.env.USDT_MONITOR_INTERVAL_MS || 60000);

  const startedAt = new Date(Date.now() - process.uptime() * 1000);

  res.ok({
    protocolWorker: getProtocolWorkerStatus(),
    // GPO 上游:并发/耗时统计(评估超时是否可收紧的数据来源)+ 当前熔断中的账号
    gpoUpstream: require('../../providers/gpo/gpo-api.provider').getStats(),
    gpoBreaker: gpoBreakerOpen,
    releaseHeldTasks: getHeldTasksStatus(),
    callbackRetry: getCallbackRetryStatus(),
    expirePaymentOrders: getExpireOrdersStatus(),
    payoutDispatchQueue: getPayoutQueueStatus(),
    usdtMonitor: {
      enabled: usdtEnabled,
      interval_ms: usdtIntervalMs,
      status: usdtEnabled ? 'running' : 'disabled',
    },
    backend: {
      uptime_seconds: Math.floor(process.uptime()),
      started_at: startedAt,
      node_env: process.env.NODE_ENV || 'development',
      port: process.env.PORT || 3900,
      node_version: process.version,
    },
  });
});

// ── Admin Dashboard Stats ─────────────────────────────────────────────────────

router.get('/dashboard', async (req, res) => {
  try {
    const [tasks, payin, merchants, bindings] = await Promise.all([
      db.query(
        `SELECT
           SUM(status='pending')   AS pending,
           SUM(status='running')   AS running,
           SUM(status='manual')    AS manual,
           SUM(status='success' AND DATE(finished_at)=CURDATE())  AS today_success,
           SUM(status='failed'  AND DATE(finished_at)=CURDATE())  AS today_failed,
           SUM(IF(status='success' AND DATE(finished_at)=CURDATE(), amount, 0)) AS today_volume,
           SUM(IF(status='success', amount, 0)) AS total_volume
         FROM gateway_payout_tasks`
      ).then(([r]) => r[0]),

      db.query(
        `SELECT
           SUM(status IN ('pending','processing'))                            AS open,
           SUM(status='success' AND DATE(completed_at)=CURDATE())             AS today_success,
           SUM(status='failed'  AND DATE(created_at)=CURDATE())               AS today_failed,
           SUM(IF(status='success' AND DATE(completed_at)=CURDATE(), amount, 0)) AS today_volume,
           SUM(IF(status='success', amount, 0))                               AS total_volume
         FROM gateway_payment_orders`
      ).then(([r]) => r[0]),

      db.query(
        `SELECT COUNT(*) AS total,
                SUM(status='active') AS active,
                SUM(b.available_balance) AS total_balance
         FROM gateway_merchants m
         LEFT JOIN gateway_merchant_balances b ON b.merchant_id = m.id`
      ).then(([r]) => r[0]),

      db.query(
        `SELECT COUNT(*) AS total,
                SUM(status='active') AS active,
                SUM(gpo_device_id IS NOT NULL AND status='active') AS protocol_ready
         FROM cloud_phone_bindings
         WHERE LOWER(TRIM(COALESCE(group_name,''))) = 'gpo'`
      ).then(([r]) => r[0]),
    ]);

    res.ok({
      tasks: {
        pending:      Number(tasks.pending      || 0),
        running:      Number(tasks.running      || 0),
        manual:       Number(tasks.manual       || 0),
        today_success:Number(tasks.today_success|| 0),
        today_failed: Number(tasks.today_failed || 0),
        today_volume: Number(tasks.today_volume || 0),
        total_volume: Number(tasks.total_volume || 0),
      },
      payin: {
        open:          Number(payin.open          || 0),
        today_success: Number(payin.today_success || 0),
        today_failed:  Number(payin.today_failed  || 0),
        today_volume:  Number(payin.today_volume  || 0),
        total_volume:  Number(payin.total_volume  || 0),
      },
      merchants: {
        total:         Number(merchants.total         || 0),
        active:        Number(merchants.active        || 0),
        total_balance: Number(merchants.total_balance || 0),
      },
      bindings: {
        total:          Number(bindings.total          || 0),
        active:         Number(bindings.active         || 0),
        protocol_ready: Number(bindings.protocol_ready || 0),
      },
    });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
