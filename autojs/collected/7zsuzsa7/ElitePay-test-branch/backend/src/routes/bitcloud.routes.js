const express = require('express');
const multer = require('multer');
const bitCloudPhone = require('../../services/bitCloudPhone.service');
const adminAuth = require('../middleware/adminAuth');

const router = express.Router();
router.use(adminAuth);
const upload = multer({ storage: multer.memoryStorage(), limits: { fileSize: 200 * 1024 * 1024 } });

router.get('/devices', async (req, res, next) => {
  try {
    const data = await bitCloudPhone.listDevices(req.query);
    res.ok(data);
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/start', async (req, res, next) => {
  try {
    const data = await bitCloudPhone.startDevice(req.params.id, req.body || {});
    res.ok(data);
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/stop', async (req, res, next) => {
  try {
    const data = await bitCloudPhone.stopDevice(req.params.id, req.body || {});
    res.ok(data);
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/screenshot', async (req, res, next) => {
  try {
    const data = await bitCloudPhone.screenshotDevice(req.params.id, req.body || {});
    res.ok(data);
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/install-apk', upload.single('file'), async (req, res, next) => {
  try {
    const data = await bitCloudPhone.installApk(req.params.id, req.body || {}, req.file || null);
    res.ok(data);
  } catch (err) {
    next(err);
  }
});

router.post('/devices/:id/adb', async (req, res, next) => {
  try {
    const data = await bitCloudPhone.adbDevice(req.params.id, req.body || {});
    res.ok(data);
  } catch (err) {
    next(err);
  }
});

module.exports = router;
