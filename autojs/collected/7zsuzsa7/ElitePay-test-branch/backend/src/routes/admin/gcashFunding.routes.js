'use strict';

// GCash 号补款(从「GCash内充」页发起,渠道打款到该号)。真钱操作:须角色授权 action.gcash_sms.fund(super_admin 直通)。
const router = require('express').Router();
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const funding = require('../../services/gcashFunding.service');

router.use(adminAuth);
const fail = (res, e) => res.fail(e.message, e.status && e.status < 600 ? e.status : 502);

// 渠道可用性 + 余额/额度
router.get('/channels', async (req, res) => {
  try { res.ok(await funding.channels()); } catch (e) { fail(res, e); }
});

// 每个号最近一笔补款(卡片行显示)
router.get('/latest', async (req, res) => {
  try { res.ok(await funding.latestBySim()); } catch (e) { fail(res, e); }
});

// 补款记录:?sim_number=&status=&page=&pageSize=
router.get('/requests', async (req, res) => {
  try { res.ok(await funding.list({ sim_number: req.query.sim_number || '', status: req.query.status || '', page: req.query.page, pageSize: req.query.pageSize })); }
  catch (e) { fail(res, e); }
});

router.get('/requests/:id', async (req, res) => {
  try {
    await funding.syncFromChannels().catch(() => {});
    const row = await funding.getOne(Number(req.params.id));
    if (!row) return res.fail('补款记录不存在', 404);
    res.ok(row);
  } catch (e) { fail(res, e); }
});

// 发起补款:{ sim_number, amount, channel, dest_name?, note? }
router.post('/requests', requirePermission('action.gcash_sms.fund'), async (req, res) => {
  const b = req.body || {};
  try {
    res.ok(await funding.createRequest({
      sim_number: b.sim_number, amount: b.amount, channel: b.channel, dest_name: b.dest_name, note: b.note,
      requested_by: req.admin?.username || req.admin?.name || (req.admin?.id != null ? `admin#${req.admin.id}` : null),
    }));
  } catch (e) { fail(res, e); }
});

module.exports = router;
