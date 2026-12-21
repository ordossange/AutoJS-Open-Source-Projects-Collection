// 商户内充池(通道无关)后端路由。独立于 Coins 页:管理各通道(Coins/银行/USDT)的收款账号池、
// 日/月收款限额、每通道观测/自动上分开关、人工确认到账、轮巡状态。全部走通用 topupEngine。
const router = require('express').Router();
const adminAuth = require('../../middleware/adminAuth');
const engine = require('../../services/topupEngine.service');
const pm = require('../../services/paymongo.service');
const topupPoller = require('../../jobs/topupPoller');

router.use(adminAuth);

// 通道元信息(供前端 Tab)。available=false 的通道页面显示「即将开放」,Provider 落地后翻开。
const CHANNELS = [
  { code: 'COINS', label: 'Coins Personal',   mode: 'pool',          available: true },
  { code: 'PAYMONGO', label: 'PayMongo',      mode: 'pool',          available: true },
  // 商务号走一单一链接,不用池 —— 这个 Tab 下池表是空的,有用的是「自动上分」开关
  { code: 'COINS_BIZ', label: 'Coins Business', mode: 'checkout',    available: true },
  { code: 'BANK',  label: '银行 (InstaPay)',  mode: 'pool',          available: false },
  { code: 'USDT',  label: 'USDT',             mode: 'fixed_address', available: false },
];

// 通道列表 + 每通道自动上分开关(给 Tab 用)
router.get('/channels', async (req, res) => {
  try {
    const out = [];
    for (const c of CHANNELS) {
      let auto_credit = false;
      try { auto_credit = await engine.getAutoCredit(c.code); } catch {}
      out.push({ ...c, auto_credit });
    }
    res.ok(out);
  } catch (e) { res.fail(e.message, 500); }
});

// 某通道的池 + 自动上分开关
router.get('/pool', async (req, res) => {
  try {
    const channel = String(req.query.channel || 'COINS').toUpperCase();
    res.ok({ channel, auto_credit: await engine.getAutoCredit(channel), pool: await engine.listPool(channel) });
  } catch (e) { res.fail(e.message, 500); }
});

// 新增/更新池账号:{ channel, account_ref, label, receiver_*, enabled, daily_limit, monthly_limit }
router.post('/pool', async (req, res) => {
  try { res.ok(await engine.upsertAccount(req.body || {})); }
  catch (e) { res.fail(e.message, 400); }
});

// PayMongo:从 PayMongo 拉当前钱包,写入/刷新池里那条账号(account_ref = 钱包 id;户名/限额/启用状态保留已有编辑,户名默认 DBA PGPAYS)
router.post('/paymongo/sync-wallet', async (req, res) => {
  try {
    if (!pm.configured()) return res.fail('PayMongo 未配置(PAYMONGO_SECRET_KEY)', 503);
    const w = await pm.defaultWallet();
    if (!w) return res.fail('PayMongo 账户下没有钱包', 404);
    if (!w.source_account?.number) return res.fail('钱包缺少收款账号,请联系 PayMongo', 502);
    const existing = (await engine.listPool('PAYMONGO')).find((a) => a.account_ref === w.id) || null;
    const row = await engine.upsertAccount({
      channel: 'PAYMONGO', account_ref: w.id,
      label: existing?.label || 'PayMongo 钱包',
      receiver_bank: 'PayMongo', receiver_account: w.source_account.number,
      receiver_name: existing?.receiver_name || 'DBA PGPAYS',
      enabled: existing ? existing.enabled : 1,
      daily_limit: existing?.daily_limit ?? null, monthly_limit: existing?.monthly_limit ?? null,
    });
    res.ok({ ...row, wallet: { id: w.id, status: w.status, available: w.available, livemode: w.livemode, registered_name: w.source_account.name } });
  } catch (e) { res.fail(e.message, e.status && e.status < 600 ? e.status : 502); }
});

router.post('/pool/:channel/:accountRef/enabled', async (req, res) => {
  try { await engine.setEnabled(req.params.channel, req.params.accountRef, !!req.body.enabled); res.ok({ ok: true }); }
  catch (e) { res.fail(e.message, 400); }
});

// 设日/月收款限额:{ daily_limit, monthly_limit }(空/0 → 不限)
router.post('/pool/:channel/:accountRef/limits', async (req, res) => {
  try {
    const norm = (v) => (v == null || v === '' || Number(v) <= 0 ? null : Number(v));
    await engine.setLimits(req.params.channel, req.params.accountRef, {
      daily_limit: norm(req.body.daily_limit), monthly_limit: norm(req.body.monthly_limit),
    });
    res.ok({ ok: true });
  } catch (e) { res.fail(e.message, 400); }
});

// 某通道自动上分开关:{ channel, enabled }。开=真动钱,谨慎。
router.post('/auto-credit', async (req, res) => {
  try { res.ok(await engine.setAutoCredit(req.body.channel || 'COINS', !!req.body.enabled)); }
  catch (e) { res.fail(e.message, 500); }
});

// 人工给内充单补分配收款账号
router.post('/topups/:topupId/assign', async (req, res) => {
  try { res.ok(await engine.assign(Number(req.params.topupId))); }
  catch (e) { res.fail(e.message, 400); }
});

// 人工确认到账上分(银行/USDT 先行形态):{ received_amount, ref }
router.post('/topups/:topupId/confirm', async (req, res) => {
  try { res.ok(await engine.confirmManual(Number(req.params.topupId), req.body || {})); }
  catch (e) { res.fail(e.message, 400); }
});

// 手动触发一次轮巡(排障用)
router.post('/poll', async (req, res) => {
  try { res.ok(await engine.pollOnce()); }
  catch (e) { res.fail(e.message, 500); }
});

router.get('/poller/status', (req, res) => res.ok(topupPoller.status()));

module.exports = router;
