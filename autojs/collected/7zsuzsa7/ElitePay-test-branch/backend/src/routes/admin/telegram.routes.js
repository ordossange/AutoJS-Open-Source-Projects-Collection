const router  = require('express').Router();
const db      = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const bot     = require('../../utils/telegramBot');
const tg      = require('../../services/telegramNotify.service');

router.use(adminAuth);

// ── Bot status ────────────────────────────────────────────────────────────────
router.get('/status', async (req, res) => {
  try {
    const [[enabledRow]] = await db.query(
      `SELECT setting_value FROM system_settings WHERE setting_key='TELEGRAM_BOT_ENABLED' LIMIT 1`
    );
    const enabled = enabledRow?.setting_value === 'true';

    let me = null; let webhookInfo = null;
    if (enabled) {
      try {
        const meRes = await bot.getMe();
        if (meRes.ok) me = meRes.result;
        const whRes = await bot.getWebhookInfo();
        if (whRes.ok) webhookInfo = whRes.result;
      } catch (_) {}
    }

    const [[{ merchantBindings }]] = await db.query(
      `SELECT COUNT(*) AS merchantBindings FROM gateway_telegram_merchant_chats WHERE status='active'`
    ).catch(() => [[{ merchantBindings: 0 }]]);
    const [[{ adminBindings }]] = await db.query(
      `SELECT COUNT(*) AS adminBindings FROM gateway_telegram_admin_chats WHERE status='active'`
    ).catch(() => [[{ adminBindings: 0 }]]);
    res.ok({ enabled, me, webhookInfo, activeBindings: Number(merchantBindings), merchantBindings: Number(merchantBindings), adminBindings: Number(adminBindings) });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Set webhook ───────────────────────────────────────────────────────────────
router.post('/set-webhook', async (req, res) => {
  try {
    const { webhook_url } = req.body;
    if (!webhook_url) return res.fail('webhook_url required');
    const [[secretRow]] = await db.query(
      `SELECT setting_value FROM system_settings WHERE setting_key='TELEGRAM_WEBHOOK_SECRET' LIMIT 1`
    );
    let secret = secretRow?.setting_value || '';
    // webhook 校验要求密钥非空(空则拒收所有推送→无法绑定)。为空则自动生成并持久化。
    if (!secret) {
      secret = require('crypto').randomBytes(24).toString('hex');
      await db.query(
        `INSERT INTO system_settings (setting_key, setting_value) VALUES ('TELEGRAM_WEBHOOK_SECRET', ?)
         ON DUPLICATE KEY UPDATE setting_value=VALUES(setting_value)`,
        [secret]
      );
    }
    const result = await bot.setWebhook(webhook_url, secret);
    bot.clearTokenCache();
    res.ok(result);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Delete webhook ────────────────────────────────────────────────────────────
router.post('/delete-webhook', async (req, res) => {
  try {
    const result = await bot.deleteWebhook();
    res.ok(result);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Test send ─────────────────────────────────────────────────────────────────
router.post('/send-test', async (req, res) => {
  try {
    const { chat_id, message = 'PayGPO Bot test message' } = req.body;
    if (!chat_id) return res.fail('chat_id required');
    const result = await tg.sendLogged(chat_id, message, { eventType: 'admin_test' });
    res.ok(result);
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Merchant group bindings list ──────────────────────────────────────────────
router.get('/bindings', async (req, res) => {
  const { merchant_id, status = 'active', page = 1, page_size = 50 } = req.query;
  const limit  = Math.min(Number(page_size) || 50, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];

  if (merchant_id) { where.push('b.merchant_id=?'); params.push(merchant_id); }
  if (status)      { where.push('b.status=?');       params.push(status); }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';

  try {
    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM gateway_telegram_merchant_chats b ${w}`, params);
    const [rows] = await db.query(
      `SELECT b.*, m.merchant_name, m.merchant_code
       FROM gateway_telegram_merchant_chats b
       JOIN gateway_merchants m ON m.id=b.merchant_id
       ${w} ORDER BY b.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Unbind ────────────────────────────────────────────────────────────────────
router.delete('/bindings/:id', async (req, res) => {
  try {
    const [[chat]] = await db.query(
      `SELECT chat_id FROM gateway_telegram_merchant_chats WHERE id=? LIMIT 1`,
      [req.params.id]
    );
    const [r] = await db.query(
      `UPDATE gateway_telegram_merchant_chats SET status='unbound', unbound_at=NOW(), updated_at=NOW() WHERE id=?`,
      [req.params.id]
    );
    if (!r.affectedRows) return res.fail('Not found', 404);
    if (chat?.chat_id) {
      await db.query(
        `UPDATE gateway_telegram_bindings SET status='unbound', unbound_at=NOW() WHERE chat_id=?`,
        [chat.chat_id]
      ).catch(() => {});
    }
    res.ok(null, 'Unbound');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Admin group bindings ─────────────────────────────────────────────────────
router.get('/admin-chats', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT * FROM gateway_telegram_admin_chats ORDER BY updated_at DESC LIMIT 200`
    );
    res.ok({ list: rows });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.patch('/admin-chats/:id', async (req, res) => {
  try {
    const status = req.body?.status === 'active' ? 'active' : 'inactive';
    const [r] = await db.query(
      `UPDATE gateway_telegram_admin_chats SET status=?, unbound_at=IF(?='inactive', NOW(), NULL), updated_at=NOW() WHERE id=?`,
      [status, status, req.params.id]
    );
    if (!r.affectedRows) return res.fail('Not found', 404);
    res.ok({ id: Number(req.params.id), status });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.get('/logs', async (req, res) => {
  const { merchant_id, event_type, success, page = 1, page_size = 50 } = req.query;
  const limit = Math.min(Number(page_size) || 50, 200);
  const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
  const where = []; const params = [];
  if (merchant_id) { where.push('l.merchant_id=?'); params.push(merchant_id); }
  if (event_type) { where.push('l.event_type=?'); params.push(event_type); }
  if (success !== undefined && success !== '') { where.push('l.success=?'); params.push(Number(success) ? 1 : 0); }
  const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
  try {
    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM gateway_telegram_notification_logs l ${w}`, params);
    const [rows] = await db.query(
      `SELECT l.*, m.merchant_name, m.merchant_code
         FROM gateway_telegram_notification_logs l
         LEFT JOIN gateway_merchants m ON m.id=l.merchant_id
        ${w}
        ORDER BY l.id DESC LIMIT ? OFFSET ?`,
      [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/send-admin-report', async (req, res) => {
  try {
    const text = await tg.sendAdminDailyReport(req.body?.date || null);
    res.ok({ sent: true, text });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

router.post('/send-merchant-report', async (req, res) => {
  try {
    const merchantId = Number(req.body?.merchant_id);
    if (!merchantId) return res.fail('merchant_id required');
    const text = await tg.buildMerchantDailyReport(merchantId, req.body?.date || null);
    await tg.notifyMerchant(merchantId, 'merchant_daily_report_manual', text);
    res.ok({ sent: true, text });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Generate one-time bind code for an admin notification group ──────────────
router.post('/admin-bind-code', async (req, res) => {
  try {
    const r = await tg.generateAdminBindCode({ adminId: req.admin?.id || null, expiresMinutes: 15 });
    res.ok({ code: r.code, expires_at: r.expires_at });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// ── Generate bind code for a merchant ────────────────────────────────────────
router.post('/bind-code', async (req, res) => {
  try {
    const { merchant_id } = req.body;
    if (!merchant_id) return res.fail('merchant_id required');
    const [[m]] = await db.query(`SELECT id FROM gateway_merchants WHERE id=? LIMIT 1`, [merchant_id]);
    if (!m) return res.fail('Merchant not found', 404);

    const r = await tg.generateBindCode({ merchantId: merchant_id, adminId: req.admin?.id || null, expiresMinutes: 15 });
    res.ok({ code: r.code, expires_at: r.expires_at });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
