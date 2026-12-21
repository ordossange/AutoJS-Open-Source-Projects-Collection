// 商户对账设置:每日对账开关(gateway_merchants.daily_recon_enabled)。
const router = require('express').Router();
const db = require('../../config/db');
const merchantAuth = require('../../middleware/merchantAuth');

router.use(merchantAuth);

// GET /api/merchant/recon-settings
router.get('/', async (req, res) => {
  try {
    const [rows] = await db.query(
      'SELECT daily_recon_enabled AS dailyReconEnabled FROM gateway_merchants WHERE id=?',
      [req.merchantUser.merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    res.ok({ dailyReconEnabled: rows[0].dailyReconEnabled ? 1 : 0 });
  } catch (e) {
    res.fail(e.message, 500);
  }
});

// PUT /api/merchant/recon-settings  body { dailyReconEnabled: 0|1 }
router.put('/', async (req, res) => {
  const raw = req.body ? req.body.dailyReconEnabled : undefined;
  if (raw === undefined || raw === null) return res.fail('dailyReconEnabled required');
  const enabled = Number(raw);
  if (enabled !== 0 && enabled !== 1) return res.fail('dailyReconEnabled must be 0 or 1');
  try {
    const [rows] = await db.query(
      'SELECT id FROM gateway_merchants WHERE id=?',
      [req.merchantUser.merchantId]
    );
    if (!rows[0]) return res.fail('Not found', 404);
    // affectedRows is 0 when the value is unchanged (no FOUND_ROWS flag), so
    // existence is checked above and the update result is not re-checked.
    await db.query(
      'UPDATE gateway_merchants SET daily_recon_enabled=? WHERE id=?',
      [enabled, req.merchantUser.merchantId]
    );
    res.ok({ dailyReconEnabled: enabled }, 'updated');
  } catch (e) {
    res.fail(e.message, 500);
  }
});

module.exports = router;
