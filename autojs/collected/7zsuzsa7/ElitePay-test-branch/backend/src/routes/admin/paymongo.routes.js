'use strict';

// PayMongo 出款页后端路由:钱包余额 / 收款机构 / 本站 GCash 号 / 发起出款 / 记录与同步。
// 密钥只在网关侧(paymongo.service 读 env),前端不直连 PayMongo。
const router = require('express').Router();
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const db = require('../../config/db');
const pm = require('../../services/paymongo.service');
const xfer = require('../../services/paymongoTransfer.service');
const syncJob = require('../../jobs/paymongoTransferSync');

router.use(adminAuth);

const fail = (res, e) => res.fail(e.message, e.status && e.status < 600 ? e.status : 502);

// 概览:是否配置 + 模式 + 钱包列表(余额/限额/出款账号)+ 运行配置(密钥打码)
router.get('/overview', async (req, res) => {
  try {
    const s = await pm.getSettings();
    const settings = { callback_url: s.callback_url, webhook_id: s.webhook_id, webhook_secret_set: !!s.webhook_secret, low_balance: s.low_balance };
    if (!pm.configured()) return res.ok({ configured: false, livemode: false, wallets: [], settings, stats: await xfer.stats() });
    const wallets = await pm.wallets();
    res.ok({
      configured: true, livemode: pm.isLive(), settings,
      wallets: wallets.map((w) => ({ ...w, raw: undefined })),
      stats: await xfer.stats(),
    });
  } catch (e) { fail(res, e); }
});

// 运行配置:{ callback_url?, low_balance? }(webhook id/secret 由注册接口写)
router.post('/settings', requirePermission('action.paymongo.settings'), async (req, res) => {
  try {
    const b = req.body || {};
    if (b.callback_url !== undefined) {
      const u = String(b.callback_url || '').trim();
      if (u && !/^https?:\/\/\S+\/api\/internal\/paymongo\/callback$/.test(u)) return res.fail('回调地址须为 http(s)://<域名>/api/internal/paymongo/callback');
      await pm.setSetting('paymongo_callback_url', u);
    }
    if (b.low_balance !== undefined) await pm.setSetting('paymongo_low_balance', Math.max(0, Number(b.low_balance) || 0));
    const s = await pm.getSettings();
    res.ok({ callback_url: s.callback_url, webhook_id: s.webhook_id, webhook_secret_set: !!s.webhook_secret, low_balance: s.low_balance });
  } catch (e) { fail(res, e); }
});

// Webhook:PayMongo 侧已注册的列表 + 本地记录的那个
router.get('/webhooks', async (req, res) => {
  try {
    const s = await pm.getSettings();
    const list = (await pm.listWebhooks()).map((w) => ({ ...w, secret_key: undefined, is_ours: w.id === s.webhook_id }));
    res.ok({ webhook_id: s.webhook_id, callback_url: s.callback_url, webhooks: list });
  } catch (e) { fail(res, e); }
});

// 注册/更新 webhook(用当前回调地址,订阅 transfer.outward.*),secret 写入系统参数。
// 已有 webhook_id → PUT 更新 url + 启用;否则 POST 新建。body 可带 { callback_url } 顺便保存。
router.post('/webhooks/register', requirePermission('action.paymongo.settings'), async (req, res) => {
  try {
    if (req.body?.callback_url) {
      const u = String(req.body.callback_url).trim();
      if (!/^https?:\/\/\S+\/api\/internal\/paymongo\/callback$/.test(u)) return res.fail('回调地址须为 http(s)://<域名>/api/internal/paymongo/callback');
      await pm.setSetting('paymongo_callback_url', u);
    }
    const s = await pm.getSettings();
    if (!s.callback_url) return res.fail('请先填写公网可达的回调地址');
    let hook = null;
    if (s.webhook_id) {
      try {
        hook = await pm.updateWebhook(s.webhook_id, { url: s.callback_url, events: pm.TRANSFER_EVENTS });
        if (hook && hook.status !== 'enabled') hook = await pm.enableWebhook(s.webhook_id);
      } catch (e) { if (e.status !== 404) throw e; hook = null; }   // 远端已删 → 重建
    }
    if (!hook) hook = await pm.createWebhook(s.callback_url, pm.TRANSFER_EVENTS);
    await pm.setSetting('paymongo_webhook_id', hook.id);
    if (hook.secret_key) await pm.setSetting('paymongo_webhook_secret', hook.secret_key);
    res.ok({ ...hook, secret_key: undefined, secret_saved: !!hook.secret_key });
  } catch (e) { fail(res, e); }
});

// 钱包充值 QR(QR Ph):?amount= 固定金额(动态,30 分钟有效);不传=静态不限额
router.get('/funding-qr', async (req, res) => {
  try {
    const amount = req.query.amount ? Number(req.query.amount) : null;
    if (amount != null && !(amount > 0)) return res.fail('金额必须大于 0');
    const q = await pm.generateFundingQr({ amountPeso: amount });
    res.ok({ qr_string: q.qr_string, qr_image: q.qr_image, expires_at: q.expires_at, amount });
  } catch (e) { fail(res, e); }
});

// 对账:拉 PayMongo 最近出款,补录本地没有的(如 Dashboard 手工发起),刷新未终态的
router.post('/reconcile', requirePermission('action.paymongo.settings'), async (req, res) => {
  try { res.ok(await xfer.reconcile(req.body?.limit || 100)); }
  catch (e) { fail(res, e); }
});

// 收款机构(银行/钱包)列表:?provider=instapay|pesonet&q=
router.get('/institutions', async (req, res) => {
  try {
    const q = String(req.query.q || '').trim().toLowerCase();
    let list = await pm.institutions(req.query.provider || 'instapay');
    if (q) list = list.filter((x) => x.name.toLowerCase().includes(q) || (x.alias || '').toLowerCase().includes(q) || x.bic.toLowerCase().includes(q));
    // GCash / Maya 置顶
    list = [...list].sort((a, b) => rank(a) - rank(b) || a.name.localeCompare(b.name));
    res.ok(list.slice(0, 100));
  } catch (e) { fail(res, e); }
});
function rank(x) { return x.bic === pm.GCASH_BIC ? 0 : x.bic === pm.MAYA_BIC ? 1 : 2; }

// 本站账号(转账目的地=自家 GCash 号,来自短信池 gcash_sms_numbers)。与 Coins 页同源。
router.get('/onsite-accounts', async (req, res) => {
  try {
    const q = (req.query.q || '').trim();
    const like = `%${q}%`;
    const [rows] = await db.execute(
      `SELECT sim_number, holder_name, current_balance, gpo_account_id, device_name
         FROM gcash_sms_numbers
        WHERE (? = '' OR sim_number LIKE ? OR holder_name LIKE ?)
        ORDER BY current_balance DESC, sim_number ASC
        LIMIT 200`,
      [q, like, like]
    );
    res.ok(rows.map((r) => ({
      type: 'gcash',
      simNumber: r.sim_number,
      destNumber: pm.normalizeGcashNumber(r.sim_number),
      destName: r.holder_name || '',
      destBic: pm.GCASH_BIC,
      destBankName: 'GCash',
      balance: r.current_balance == null ? null : Number(r.current_balance),
      gpoAccountId: r.gpo_account_id || null,
      deviceName: r.device_name || '',
      label: `GCash ${r.sim_number}${r.holder_name ? ' · ' + r.holder_name : ''}`,
    })));
  } catch (e) { res.fail(e.message, 500); }
});

// 操作员确认发起出款(人工点击触发,非自动派单)。真钱操作:须角色授权 action.paymongo.transfer(super_admin 直通)。
// body: { provider?, amount, destType(onsite|external), destNumber, destName, destBic, destBankName?, gcashSimNumber?, description? }
router.post('/transfer', requirePermission('action.paymongo.transfer'), async (req, res) => {
  const b = req.body || {};
  try {
    const row = await xfer.createTransfer({
      provider: b.provider || 'instapay',
      amount: b.amount,
      destType: b.destType,
      destNumber: b.destNumber,
      destName: b.destName,
      destBic: b.destBic,
      destBankName: b.destBankName,
      gcashSimNumber: b.gcashSimNumber,
      description: b.description,
      operator: req.admin?.username || req.admin?.name || (req.admin?.id != null ? `admin#${req.admin.id}` : null),
    });
    res.ok(row);
  } catch (e) { fail(res, e); }
});

// 出款记录:?status=&q=&page=&pageSize=
router.get('/transfers', async (req, res) => {
  try { res.ok(await xfer.list({ status: req.query.status || '', q: req.query.q || '', page: req.query.page, pageSize: req.query.pageSize })); }
  catch (e) { res.fail(e.message, 500); }
});

router.get('/transfers/:id', async (req, res) => {
  try {
    const row = await xfer.getLocal(Number(req.params.id));
    if (!row) return res.fail('出款记录不存在', 404);
    res.ok(row);
  } catch (e) { res.fail(e.message, 500); }
});

// 主动向 PayMongo 查一次该单状态
router.post('/transfers/:id/sync', async (req, res) => {
  try { res.ok(await xfer.syncOne(Number(req.params.id))); }
  catch (e) { fail(res, e); }
});

// 手动触发一轮兜底同步(排障用)
router.post('/sync', async (req, res) => {
  try { res.ok(await xfer.syncPending()); }
  catch (e) { fail(res, e); }
});

router.get('/sync/status', (req, res) => res.ok(syncJob.getStatus()));

module.exports = router;
