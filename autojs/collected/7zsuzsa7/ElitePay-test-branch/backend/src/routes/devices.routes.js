'use strict';

const express = require('express');
const pool    = require('../config/db');

const router = express.Router();

// POST /api/devices/heartbeat
// Called by AutoX.js agent every ~10 s to keep device record fresh.
// No auth required — device_code is the device's self-identity.
router.post('/heartbeat', async (req, res, next) => {
  try {
    const { device_code, device_name, agent_version, battery_level, status, metadata } = req.body || {};
    if (!device_code) return res.fail('device_code is required');

    const reportedStatus = ['idle', 'running'].includes(status) ? status : 'idle';

    await pool.execute(
      `INSERT INTO gateway_devices
         (device_code, device_name, agent_version, battery_level, status, metadata_json,
          last_seen_at, created_at, updated_at)
       VALUES (?, ?, ?, ?, ?, ?, NOW(), NOW(), NOW())
       ON DUPLICATE KEY UPDATE
         device_name    = COALESCE(VALUES(device_name), device_name),
         agent_version  = COALESCE(VALUES(agent_version), agent_version),
         battery_level  = COALESCE(VALUES(battery_level), battery_level),
         status         = IF(status = 'running' AND VALUES(status) = 'idle', 'running', VALUES(status)),
         metadata_json  = COALESCE(VALUES(metadata_json), metadata_json),
         last_seen_at   = NOW(),
         updated_at     = NOW()`,
      [
        String(device_code).trim(),
        device_name  || null,
        agent_version|| null,
        battery_level != null ? Number(battery_level) : null,
        reportedStatus,
        metadata ? JSON.stringify(metadata) : null,
      ]
    );

    res.ok({ ok: true });
  } catch (err) { next(err); }
});

// ── GCash 短信中继(mobile-agent ↔ 后端) ─────────────────────────────────────
// 无鉴权，device_code 即设备自身身份，与 /heartbeat 一致。
const gcashSms = require('../services/gcashSms.service');

// POST /api/devices/sms — agent 上报收到的短信(可批量)
// body: { device_code, device_name, messages:[{sim_number,slot,from,content,received_at,sms_id}] }
//   或单条: { device_code, sim_number, from, content, received_at, sms_id }
router.post('/sms', async (req, res, next) => {
  try {
    const b = req.body || {};
    if (!b.device_code) return res.fail('device_code is required');
    const list = Array.isArray(b.messages) ? b.messages
      : [{ iccid: b.iccid, sim_number: b.sim_number, slot: b.slot, from: b.from ?? b.from_number, content: b.content, received_at: b.received_at, sms_id: b.sms_id }];
    let fresh = 0;
    const results = [];
    for (const m of list) {
      if (!m || !m.content) continue;
      await gcashSms.registerCard({
        device_code: b.device_code, device_name: b.device_name,
        iccid: m.iccid ?? b.iccid, sim_number: m.sim_number ?? b.sim_number, slot: m.slot,
        active: true,
      }).catch(() => {});
      const r = await gcashSms.ingest({
        device_code: b.device_code, device_name: b.device_name,
        iccid: m.iccid ?? b.iccid, sim_number: m.sim_number ?? b.sim_number, slot: m.slot,
        from_number: m.from ?? m.from_number,
        content: m.content, received_at: m.received_at, sms_id: m.sms_id,
      });
      if (r.fresh) { fresh++; results.push({ id: r.id, type: r.type, queued: r.queued }); }
    }
    res.ok({ received: list.length, fresh, results });
  } catch (err) { next(err); }
});

// GET /api/devices/sms-outbox?device_code= — agent 拉取本机待发的回复
router.get('/sms-outbox', async (req, res, next) => {
  try {
    const device_code = req.query.device_code;
    if (!device_code) return res.fail('device_code is required');
    const replies = await gcashSms.takeReplies(String(device_code));
    res.ok({ replies }); // [{id,inbox_id,sim_number,to_number,content}]
  } catch (err) { next(err); }
});

// POST /api/devices/sms-outbox/:id/result — agent 回报发送结果
// body: { success, message }
router.post('/sms-outbox/:id/result', async (req, res, next) => {
  try {
    // success 原样传给服务层严格判定(字符串 "false" 不能 !! 强转成成功)
    const ok = await gcashSms.reportReplyResult(Number(req.params.id), (req.body || {}).success, (req.body || {}).message);
    if (!ok) return res.fail('outbox not found', 404);
    res.ok({ ok: true });
  } catch (err) { next(err); }
});

// POST /api/devices/sim-info — agent 定时上报当前活动卡(iccid+号码)，切卡后自动登记，无需短信
// body: { device_code, device_name, iccid, sim_number, slot }
router.post('/sim-info', async (req, res, next) => {
  try {
    const b = req.body || {};
    if (!b.device_code || (!b.iccid && !b.sim_number)) return res.fail('device_code and iccid/sim_number required');
    await gcashSms.registerCard({
      iccid: b.iccid || null, sim_number: b.sim_number || null,
      device_code: b.device_code, device_name: b.device_name || null, slot: b.slot || null,
      active: true,   // sim-info = 当前激活卡
    });
    res.ok({ ok: true });
  } catch (err) { next(err); }
});

// GET /api/devices/sim-switch?device_code= — agent 拉取待执行的切卡命令(卡多宝多号切换)
router.get('/sim-switch', async (req, res, next) => {
  try {
    const device_code = req.query.device_code;
    if (!device_code) return res.fail('device_code is required');
    const command = await gcashSms.takeSwitch(String(device_code));
    const s = await gcashSms.getSettings().catch(() => ({}));
    // 切卡后沉淀时间(ms),后台可调;agent 用它,读不到则退回脚本内默认。
    res.ok({ command, settle_ms: Number(s.sim_switch_settle_ms) || 9000 }); // command: { id, slot } 或 null
  } catch (err) { next(err); }
});

// POST /api/devices/sim-switch/:id/result — agent 回报切卡结果
// body: { success, iccid, changed, message, slot }
router.post('/sim-switch/:id/result', async (req, res, next) => {
  try {
    const b = req.body || {};
    const ok = await gcashSms.reportSwitchResult(Number(req.params.id), {
      success: !!b.success, iccid: b.iccid || null, sim_number: b.sim_number || null,
      changed: !!b.changed, message: b.message,
    });
    if (!ok) return res.fail('switch command not found', 404);
    res.ok({ ok: true });
  } catch (err) { next(err); }
});

// ── 远程看屏 / 点控 ─────────────────────────────────────────────────────────
const path = require('path');
const fs = require('fs');
const multer = require('multer');
const remoteDir = path.join(__dirname, '..', '..', process.env.UPLOAD_DIR || 'uploads', 'remote');
fs.mkdirSync(remoteDir, { recursive: true });
const screenUpload = multer({ storage: multer.memoryStorage(), limits: { fileSize: 8 * 1024 * 1024 } });

// POST /api/devices/screen — agent 上传最新截图(multipart: device_code, width, height, file)
router.post('/screen', screenUpload.single('file'), async (req, res, next) => {
  try {
    const { device_code, width, height } = req.body || {};
    if (!device_code || !req.file) return res.fail('device_code and file required');
    const safe = String(device_code).replace(/[^A-Za-z0-9_.-]/g, '_');
    fs.writeFileSync(path.join(remoteDir, `${safe}.jpg`), req.file.buffer);
    await pool.execute(
      `INSERT INTO gcash_remote_screen (device_code, width, height) VALUES (?,?,?)
       ON DUPLICATE KEY UPDATE width=VALUES(width), height=VALUES(height), updated_at=NOW()`,
      [device_code, Number(width) || null, Number(height) || null]
    );
    res.ok({ ok: true });
  } catch (err) { next(err); }
});

// GET /api/devices/remote-commands?device_code= — agent 拉取远程命令(标 sent)
router.get('/remote-commands', async (req, res, next) => {
  try {
    const device_code = req.query.device_code;
    if (!device_code) return res.fail('device_code required');
    const [rows] = await pool.execute(
      `SELECT id, type, payload FROM gcash_remote_cmd WHERE device_code=? AND status='pending' ORDER BY id ASC LIMIT 20`,
      [device_code]
    );
    if (rows.length) {
      const ids = rows.map(r => r.id);
      await pool.query(`UPDATE gcash_remote_cmd SET status='sent' WHERE id IN (${ids.map(() => '?').join(',')})`, ids);
    }
    res.ok({ commands: rows.map(r => ({ id: r.id, type: r.type, payload: r.payload ? JSON.parse(r.payload) : {} })) });
  } catch (err) { next(err); }
});

// POST /api/devices/remote-commands/:id/result
router.post('/remote-commands/:id/result', async (req, res, next) => {
  try {
    const { success, message } = req.body || {};
    await pool.execute(`UPDATE gcash_remote_cmd SET status=?, result=?, completed_at=NOW() WHERE id=?`,
      [success ? 'done' : 'failed', message ? String(message).slice(0, 250) : null, Number(req.params.id)]);
    res.ok({ ok: true });
  } catch (err) { next(err); }
});

module.exports = router;
