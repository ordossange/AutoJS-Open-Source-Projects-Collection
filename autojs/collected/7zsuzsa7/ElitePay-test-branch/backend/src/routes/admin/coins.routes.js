// Coins 管理页的后端路由:转调独立 coins-web 服务(多账号池,只读余额/收款/会话 + 重登)。
// 前端不直连 coins-web;api-key 只在网关侧(coinsWeb.service 读 env)。
const router = require('express').Router();
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const db = require('../../config/db');
const coinsWeb = require('../../services/coinsWeb.service');
const pm = require('../../services/paymongo.service');
const topupEngine = require('../../services/topupEngine.service');
const topupPoller = require('../../jobs/topupPoller');

// 通用池行 → 兼容旧 Coins 页字段(coins_account_id 别名 account_ref)
const mapPoolRow = (r) => ({
  ...r,
  coins_account_id: r.account_ref,
  received_today: Number(r.received_today || 0),
  received_month: Number(r.received_month || 0),
});

router.use(adminAuth);

// 账号池:每个号的会话状态 + 余额;附 configured 标记
router.get('/accounts', async (req, res) => {
  try {
    if (!coinsWeb.configured()) return res.ok({ configured: false, accounts: [] });
    res.ok({ configured: true, accounts: await coinsWeb.accounts() });
  } catch (e) { res.fail(e.message, 502); }
});

router.get('/accounts/:id/balance', async (req, res) => {
  try { res.ok(await coinsWeb.balance(req.params.id, req.query.currency || 'PHP')); }
  catch (e) { res.fail(e.message, 502); }
});

router.get('/accounts/:id/received', async (req, res) => {
  try { res.ok(await coinsWeb.received(req.params.id, Number(req.query.days) || 30, Number(req.query.pages) || 5)); }
  catch (e) { res.fail(e.message, 502); }
});

router.get('/accounts/:id/transactions', async (req, res) => {
  try {
    res.ok(await coinsWeb.transactions(req.params.id, {
      days: Number(req.query.days) || 30, bizSubject: req.query.bizSubject || '',
      status: req.query.status || 'Successful', pages: Number(req.query.pages) || 5,
    }));
  } catch (e) { res.fail(e.message, 502); }
});

router.post('/accounts/:id/relogin', async (req, res) => {
  try { res.ok(await coinsWeb.relogin(req.params.id)); }
  catch (e) { res.fail(e.message, 502); }
});

// 下发登录凭据(phone/mpin/totpSecret)到 coins-web。值不落网关库、不打印;仅转发。
router.post('/accounts/:id/login', async (req, res) => {
  try {
    const { phone, mpin, totpSecret } = req.body || {};
    res.ok(await coinsWeb.setLogin(req.params.id, { phone, mpin, totpSecret }));
  } catch (e) { res.fail(e.message, 502); }
});

// 通知本地电脑立即拉取该账号会话(入队,Mac 端轮询执行)。
router.post('/accounts/:id/harvest', async (req, res) => {
  try { res.ok(await coinsWeb.harvestRequest(req.params.id)); }
  catch (e) { res.fail(e.message, 502); }
});

// 扫描新账号:通知本地电脑发现比特里新登录的 Coins 窗口,自动建账号+同步会话。
router.post('/scan', async (req, res) => {
  try { res.ok(await coinsWeb.harvestRequest('SCAN')); }
  catch (e) { res.fail(e.message, 502); }
});

// ── 内充自动上分:收款账号池 ──────────────────────────────────────────────────
// 池 = 参与「专号」分配的 Coins 收款账号(coins_account_id 对应 coins-web 账号池)。
router.get('/pool', async (req, res) => {
  try {
    const pool = (await topupEngine.listPool('COINS')).map(mapPoolRow);
    res.ok({ auto_credit: await topupEngine.getAutoCredit('COINS'), pool });
  } catch (e) { res.fail(e.message, 500); }
});

// 自动上分总开关(观测 ↔ 真上分)。开=真动钱,需谨慎。
router.post('/auto-credit', async (req, res) => {
  try { res.ok(await topupEngine.setAutoCredit('COINS', !!req.body.enabled)); }
  catch (e) { res.fail(e.message, 500); }
});

// 新增/更新池账号:{ coins_account_id, label, receiver_phone, receiver_name, enabled, daily_limit, monthly_limit }
router.post('/pool', async (req, res) => {
  try {
    const b = req.body || {};
    const row = await topupEngine.upsertAccount({
      channel: 'COINS', account_ref: b.coins_account_id, label: b.label,
      receiver_phone: b.receiver_phone, receiver_name: b.receiver_name,
      enabled: b.enabled, daily_limit: b.daily_limit ?? null, monthly_limit: b.monthly_limit ?? null,
    });
    res.ok(mapPoolRow(row));
  } catch (e) { res.fail(e.message, 400); }
});

router.post('/pool/:coinsAccountId/enabled', async (req, res) => {
  try { await topupEngine.setEnabled('COINS', req.params.coinsAccountId, !!req.body.enabled); res.ok({ ok: true }); }
  catch (e) { res.fail(e.message, 400); }
});

// 设账号日/月收款限额:{ daily_limit, monthly_limit }(空/0→不限)
router.post('/pool/:coinsAccountId/limits', async (req, res) => {
  try {
    const norm = (v) => (v == null || v === '' || Number(v) <= 0 ? null : Number(v));
    await topupEngine.setLimits('COINS', req.params.coinsAccountId, {
      daily_limit: norm(req.body.daily_limit), monthly_limit: norm(req.body.monthly_limit),
    });
    res.ok({ ok: true });
  } catch (e) { res.fail(e.message, 400); }
});

// 手动给某内充单分配一个空闲 Coins 收款账号(通常由商户提单时自动分配,这里供人工补分配)。
router.post('/topups/:topupId/assign', async (req, res) => {
  try { res.ok(await topupEngine.assign(Number(req.params.topupId))); }
  catch (e) { res.fail(e.message, 400); }
});

// 手动触发一次轮巡(排障用);另 poller 后台自动跑。
router.post('/poll', async (req, res) => {
  try { res.ok(await topupEngine.pollOnce()); }
  catch (e) { res.fail(e.message, 500); }
});

router.get('/poller/status', (req, res) => res.ok(topupPoller.status()));

// ── Coins 转账(代付/提现)操作 —— 后台人工确认出款 ─────────────────────────
// 转账目的地列表(下拉+模糊搜索)。?q= 名称/代码过滤。
router.get('/transfer/channels', async (req, res) => {
  try { res.ok(await coinsWeb.channels(req.query.q || '')); }
  catch (e) { res.fail(e.message, 502); }
});

// 本站账号列表(转账目的地=自家账号):PayMongo 钱包(置顶,Coins 渠道表里的 "PayMongo" 钱包,InstaPay ≤₱5万 / PESONet 大额)
// + GCash 短信池(gcash_sms_numbers)。?q= 按号码/持卡人/paymongo 过滤。返回可直接带入收款方 + 渠道。
router.get('/onsite-accounts', async (req, res) => {
  try {
    const q = (req.query.q || '').trim();
    const like = `%${q}%`;
    const out = [];
    // PayMongo 钱包:账号/户名/余额实时取;未配置或取不到时不显示(不影响 GCash 列表)
    if (pm.configured() && (!q || /paymongo|pm|钱包/i.test(q))) {
      try {
        const w = await pm.defaultWallet();
        if (w && w.source_account?.number) {
          out.push({
            type: 'paymongo',
            channelSubject: 'PayMongo',          // coins-web 渠道表里的 subject(钱包类)
            channelName: 'INSTAPAY',             // ≤₱50,000 实时;更大金额前端可切 PESONET
            recipientAccountNumber: w.source_account.number,
            recipientName: w.source_account.name || '',
            balance: w.available,
            gpoAccountId: null,
            deviceName: w.livemode ? 'PayMongo Wallet' : 'PayMongo Wallet (test)',
            label: `PayMongo 钱包 ${w.source_account.number}${w.source_account.name ? ' · ' + w.source_account.name : ''}`,
          });
        }
      } catch (e) { console.warn('[coins/onsite-accounts] PayMongo wallet unavailable:', e.message); }
    }
    const [rows] = await db.execute(
      `SELECT sim_number, holder_name, current_balance, gpo_account_id, device_name
         FROM gcash_sms_numbers
        WHERE (? = '' OR sim_number LIKE ? OR holder_name LIKE ?)
        ORDER BY current_balance DESC, sim_number ASC
        LIMIT 200`,
      [q, like, like]
    );
    res.ok(out.concat(rows.map((r) => ({
      type: 'gcash',
      channelSubject: 'gcash',
      channelName: 'INSTAPAY',            // GCash 走 InstaPay 实时
      recipientAccountNumber: r.sim_number,
      recipientName: r.holder_name || '',
      balance: r.current_balance == null ? null : Number(r.current_balance),
      gpoAccountId: r.gpo_account_id || null,
      deviceName: r.device_name || '',
      label: `GCash ${r.sim_number}${r.holder_name ? ' · ' + r.holder_name : ''}`,
    }))));
  } catch (e) { res.fail(e.message, 500); }
});

// 某账号可提余额
router.get('/accounts/:id/avail-for-withdraw', async (req, res) => {
  try { res.ok(await coinsWeb.availForWithdraw(req.params.id, req.query.currency || 'PHP')); }
  catch (e) { res.fail(e.message, 502); }
});

// 转账前验证:need type 0=会话已提升(可直接转) / 2=需谷歌验证码(要先在浏览器提升)
router.get('/accounts/:id/required-auth-type', async (req, res) => {
  try {
    res.ok(await coinsWeb.requiredAuthType(req.params.id, {
      amount: req.query.amount, bankNo: req.query.bankNo, fee: req.query.fee || '0',
    }));
  } catch (e) { res.fail(e.message, 502); }
});

// 查转账订单状态(PENDING/SUCCEEDED/FAILED)
router.get('/accounts/:id/transfer-order/:orderId', async (req, res) => {
  try { res.ok(await coinsWeb.orderDetail(req.params.id, req.params.orderId)); }
  catch (e) { res.fail(e.message, 502); }
});

// 操作员确认发起转账(人工点击触发,非自动派单)。
// body: { accountId, channelName, channelSubject, recipientAccountNumber, recipientName,
//         amount, fee?, recipientMobileNumber?, remarks? }
router.post('/transfer', requirePermission('action.coins.transfer'), async (req, res) => {
  const b = req.body || {};
  if (!b.accountId) return res.fail('accountId(coins-web 账号,如 acc1) 必填');
  if (!b.channelName || !b.channelSubject) return res.fail('channelName/channelSubject 必填');
  if (!b.recipientAccountNumber) return res.fail('收款账号必填');
  if (!b.amount || Number(b.amount) <= 0) return res.fail('金额必须大于 0');
  try {
    const result = await coinsWeb.withdraw(b.accountId, {
      amount: String(b.amount), fee: String(b.fee ?? '0'),
      channelName: b.channelName, channelSubject: b.channelSubject,
      recipientAccountNumber: b.recipientAccountNumber,
      recipientName: b.recipientName || b.recipientAccountNumber,
      recipientMobileNumber: b.recipientMobileNumber || '',
      remarks: b.remarks || '',
    });
    res.ok(result); // { orderId }
  } catch (e) { res.fail(e.message, 502); }
});

module.exports = router;
