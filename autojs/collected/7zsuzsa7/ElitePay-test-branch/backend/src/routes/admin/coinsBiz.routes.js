'use strict';

// Coins 商务账号(官方 Open API)后端路由 —— 只读打通阶段:自检 + 余额。
// 密钥只在网关侧(coinsBiz.service 读 env),前端不直连 Coins。
const router = require('express').Router();
const adminAuth = require('../../middleware/adminAuth');
const db = require('../../config/db');
const coinsBiz = require('../../services/coinsBiz.service');
const coinsBizTopup = require('../../services/coinsBizTopup.service');
const topupEngine = require('../../services/topupEngine.service');

router.use(adminAuth);

const fail = (res, e) => res.fail(e.message, e.status && e.status < 600 ? e.status : 502);

// 概览/自检:配置状态 + 时钟漂移 + 余额。密钥不回传,只回 configured。
router.get('/overview', async (req, res) => {
  try {
    const base = { configured: coinsBiz.configured(), api_base: coinsBiz.base(), recv_window: coinsBiz.recvWindow() };
    if (!base.configured) return res.ok({ ...base, reachable: false, drift_ms: null, account: null });
    // 连通性/时钟先探(不签名),再拉余额(签名);任一失败都把原因带回页面,别只给个 502
    let reachable = false; let drift_ms = null; let error = null;
    try { drift_ms = await coinsBiz.clockDrift(); reachable = true; } catch (e) { error = e.message; }
    let account = null;
    if (reachable) {
      try { account = await coinsBiz.summary(); } catch (e) { error = e.message; }
    }
    res.ok({ ...base, reachable, drift_ms, account, error });
  } catch (e) { fail(res, e); }
});

// PHP 余额(通道可用性判断用)
router.get('/balance', async (req, res) => {
  try { res.ok(await coinsBiz.balance(req.query.asset || 'PHP')); }
  catch (e) { fail(res, e); }
});

// 运行时:限流预算 / 自动上分开关 / 待付单数 / 待处理异常数。只读聚合,不碰 Coins。
// rate 直接用 coinsBiz.rateState(),不另写一份。
router.get('/runtime', async (req, res) => {
  try {
    const [rate, auto] = await Promise.all([
      coinsBiz.rateState(),
      topupEngine.getAutoCredit(coinsBizTopup.CHANNEL).catch(() => false),
    ]);
    const [[p]] = await db.query(
      `SELECT COUNT(*) n FROM gateway_merchant_topups
        WHERE channel=? AND status IN ('pending','waiting_payment','paid_submitted')`,
      [coinsBizTopup.CHANNEL]
    );
    let issues_open = 0;
    try {
      const [[i]] = await db.query(
        `SELECT COUNT(*) n FROM gateway_topup_issues WHERE channel=? AND status <> 'resolved'`,
        [coinsBizTopup.CHANNEL]
      );
      issues_open = Number(i?.n || 0);
    } catch { /* 表未就绪(迁移未跑)时按 0 处理,不让整个接口挂掉 */ }
    res.ok({ rate, auto_credit: !!auto, pending: Number(p?.n || 0), issues_open });
  } catch (e) { fail(res, e); }
});

module.exports = router;
