const path = require('path');
const fs = require('fs');
const express = require('express');
const multer = require('multer');
const pool = require('../config/db');
const { writeTaskLog } = require('../services/taskLogService');

const router = express.Router();

const screenshotDir = path.join(__dirname, '..', '..', process.env.UPLOAD_DIR || 'uploads', 'screenshots');
fs.mkdirSync(screenshotDir, { recursive: true });

const storage = multer.diskStorage({
  destination: (req, file, cb) => cb(null, screenshotDir),
  filename: (req, file, cb) => {
    const ext = path.extname(file.originalname || '.jpg') || '.jpg';
    cb(null, `${Date.now()}-${Math.round(Math.random() * 1e9)}${ext}`);
  }
});

const upload = multer({
  storage,
  limits: { fileSize: 10 * 1024 * 1024 }
});

router.post('/', upload.single('file'), async (req, res, next) => {
  const conn = await pool.getConnection();
  try {
    const { task_id, device_code = '', stage = '' } = req.body || {};
    if (!req.file) return res.fail('file is required');
    if (!task_id) return res.fail('task_id is required');

    const relativePath = `/uploads/screenshots/${req.file.filename}`;
    await conn.beginTransaction();
    await writeTaskLog(
      conn,
      Number(task_id),
      'screenshot_uploaded',
      stage ? `Screenshot uploaded: ${stage}` : 'Screenshot uploaded',
      { path: relativePath, device_code, original_name: req.file.originalname },
      'device',
      null
    );
    await conn.commit();
    res.ok({ path: relativePath, filename: req.file.filename });
  } catch (err) {
    try { await conn.rollback(); } catch (_) {}
    next(err);
  } finally {
    conn.release();
  }
});

module.exports = router;
