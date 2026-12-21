'use strict';

const crypto = require('crypto');
const express = require('express');
const db = require('../config/db');
const gcashSms = require('../services/gcashSms.service');

const router = express.Router();

function requireSmsToken(req, res, next) {
  const token = String(process.env.SMS_INGEST_TOKEN || process.env.GCASH_SMS_TOKEN || '').trim();
  if (!token) return res.status(503).json({ ok: false, message: 'SMS_INGEST_TOKEN is not configured' });

  const input = req.headers['x-sms-token']
    || String(req.headers.authorization || '').replace(/^Bearer\s+/i, '')
    || req.body?.token;

  if (String(input || '').trim() !== token) {
    return res.status(401).json({ ok: false, message: 'Invalid SMS token' });
  }
  next();
}

function clean(value) {
  const s = String(value ?? '').trim();
  return s || null;
}

function normalizePhone(value) {
  let phone = String(value || '').trim().replace(/[\s\-()]/g, '');
  if (phone.startsWith('+63') && phone.length === 13) phone = `0${phone.slice(3)}`;
  else if (phone.startsWith('63') && phone.length === 12) phone = `0${phone.slice(2)}`;
  else if (phone.startsWith('9') && phone.length === 10) phone = `0${phone}`;
  return phone || null;
}

function deviceKey(bodyOrQuery) {
  return clean(bodyOrQuery?.device_code) || clean(bodyOrQuery?.device_name);
}

// 猫池卡槽号 = COM 口序号(COM33 → 33)。心跳/短信/推送统一用这个映射,
// 否则任一路径带 slot_no='1' 都会把推送排好的卡槽改回去、挤到未分槽区。
function slotFrom(comPort, slotNo) {
  const d = String(comPort || '').replace(/\D/g, '');
  return d ? String(Number(d)) : (clean(slotNo) || null);
}

function smsIdFromPayload(b) {
  const explicit = clean(b.sms_id) || clean(b.id);
  if (explicit) return explicit;
  const basis = [
    clean(b.sms_provider) || 'huying',
    clean(b.device_code) || clean(b.device_name),
    clean(b.com_port),
    clean(b.slot_no),
    normalizePhone(b.phone),
    clean(b.sender),
    clean(b.received_at),
    clean(b.content),
  ].join('|');
  return `sms:${crypto.createHash('sha1').update(basis).digest('hex')}`;
}

function normalizeReceivedAt(value) {
  if (!value) return new Date();
  if (value instanceof Date) return value;
  const text = String(value).trim();
  if (!text) return new Date();
  const parsed = new Date(text);
  if (!Number.isNaN(parsed.getTime())) return parsed;
  return text;
}

async function upsertDevice({ device_code, device_name, metadata = null }) {
  const code = clean(device_code) || clean(device_name);
  if (!code) return;
  await db.execute(
    `INSERT INTO gateway_devices
       (device_code, device_name, agent_version, status, metadata_json, last_seen_at, created_at, updated_at)
     VALUES (?, ?, 'huying-sms-client', 'idle', ?, NOW(), NOW(), NOW())
     ON DUPLICATE KEY UPDATE
       device_name = COALESCE(VALUES(device_name), device_name),
       agent_version = COALESCE(VALUES(agent_version), agent_version),
       status = IF(status='running', status, 'idle'),
       metadata_json = COALESCE(VALUES(metadata_json), metadata_json),
       last_seen_at = NOW(),
       updated_at = NOW()`,
    [code, clean(device_name), metadata ? JSON.stringify(metadata) : null]
  );
}

// Huying SMS Client heartbeat.
router.post('/heartbeat', requireSmsToken, async (req, res, next) => {
  try {
    const b = req.body || {};
    const code = deviceKey(b);
    if (!code) return res.status(400).json({ ok: false, message: 'device_name or device_code is required' });

    const ports = Array.isArray(b.com_ports) ? b.com_ports : [];
    await upsertDevice({
      device_code: code,
      device_name: clean(b.device_name),
      metadata: { source: 'huying_sms', device_mode: clean(b.device_mode), sms_provider: clean(b.sms_provider), ports_count: ports.length },
    });

    let registered = 0;
    for (const item of ports) {
      const phone = normalizePhone(item.phone);
      if (!phone) continue;
      // 心跳不建新卡(createIfMissing:false):只刷新已有卡的在线/槽位/设备。
      // 否则「清理占位卡」几秒后就被下一次心跳整批重建。
      const ok = await gcashSms.registerCard({
        iccid: item.iccid || null,
        sim_number: phone,
        device_code: code,
        device_name: clean(b.device_name),
        slot: slotFrom(item.com_port, item.slot_no || item.slot),
        active: true,
        createIfMissing: false,
      });
      if (ok) registered += 1;
    }

    res.json({ ok: true, device_code: code, phone_count: registered });
  } catch (err) { next(err); }
});

// Manual number push (e.g. GPO Management「推送号码到 PayGPO」): register the
// device's SIM numbers into the 内充号码列表 without waiting for a heartbeat
// or an inbound SMS. Deliberately NOT a heartbeat: the device row is created
// if missing but last_seen_at stays untouched, so a push for an offline
// device doesn't fake it online on the GCash内充 page.
//
// The push is authoritative about placement: a number that already exists —
// under any device, whether keyed by a real ICCID or a synthesized one — is
// MOVED (its row updated in place, keeping iccid/balance/bindings) into the
// pushed device's group, instead of spawning a duplicate row under a second
// group. Only genuinely new numbers insert a fresh row.
router.post('/numbers', requireSmsToken, async (req, res, next) => {
  try {
    const b = req.body || {};
    let code = deviceKey(b);
    if (!code) return res.status(400).json({ ok: false, message: 'device_name or device_code is required' });

    const items = Array.isArray(b.numbers) ? b.numbers
                : Array.isArray(b.com_ports) ? b.com_ports
                : [];
    if (!items.length) return res.status(400).json({ ok: false, message: 'numbers is required' });

    // Land in the group the live agent actually reports under: the management
    // side may know the device by name while its heartbeats register a
    // different device_code here — match by code OR name and prefer the most
    // recently seen (online) device, falling back to an exact code match.
    // 推送后卡所在设备一律以「在线的那台」为准。
    const nameCand = clean(b.device_name) || code;
    const [devRows] = await db.execute(
      `SELECT device_code, last_seen_at FROM gateway_devices
        WHERE device_code IN (?, ?) OR device_name IN (?, ?)`,
      [code, nameCand, code, nameCand]
    );
    if (devRows.length) {
      const best = devRows.slice().sort((a, c) => {
        const ta = new Date(a.last_seen_at || 0).getTime();
        const tc = new Date(c.last_seen_at || 0).getTime();
        if (ta !== tc) return tc - ta;                          // 最近有心跳者优先
        return (c.device_code === code) - (a.device_code === code); // 再看精确 code
      })[0];
      if (best?.device_code) code = best.device_code;
    }

    await db.execute(
      `INSERT INTO gateway_devices
         (device_code, device_name, agent_version, status, metadata_json, last_seen_at, created_at, updated_at)
       VALUES (?, ?, 'huying-sms-client', 'idle', ?, NULL, NOW(), NOW())
       ON DUPLICATE KEY UPDATE
         device_name = COALESCE(VALUES(device_name), device_name),
         updated_at = NOW()`,
      [code, clean(b.device_name), JSON.stringify({ source: 'manual_number_push', device_mode: clean(b.device_mode) })]
    );

    let registered = 0;
    let moved = 0;
    let skipped = 0;
    let deduped = 0;
    for (const item of items) {
      const phone = normalizePhone(item.phone || item.sim_number);
      if (!phone) { skipped += 1; continue; }
      const slot = clean(item.slot_no) || clean(item.slot) || null;

      // One number = ONE card. Ingest resolves the card key by number now
      // (resolveCardKey), so the survivor should be the most substantive row:
      // real ICCID first (the card's true identity, what scan/switch reports
      // update), then the row with SMS history / binding / balance. Merge
      // every other same-number row into it — bindings, balance, holder,
      // SMS history — then delete them.
      const digits = phone.replace(/\D/g, '');
      const synthKey = `S${digits}`;
      const variants = [phone];
      if (/^0\d+$/.test(phone)) variants.push(`63${phone.slice(1)}`);
      const selectSql = `SELECT id, iccid, holder_name, gpo_account_id, current_balance,
                                balance_manual, balance_at, last_sms_at
                           FROM gcash_sms_numbers
                          WHERE iccid=? OR sim_number IN (${variants.map(() => '?').join(',')})`;
      let [existing] = await db.execute(selectSql, [synthKey, ...variants]);

      let keeper = null;
      if (existing.length) {
        const score = (r) => (String(r.iccid || '').startsWith('S') ? 0 : 16)
          + (r.last_sms_at ? 8 : 0)
          + (r.gpo_account_id != null ? 4 : 0)
          + (r.current_balance != null ? 2 : 0);
        keeper = existing.slice().sort((a, c) => (score(c) - score(a)) || (a.id - c.id))[0];
        moved += 1;
      } else {
        await gcashSms.registerCard({
          iccid: null,
          sim_number: phone,
          device_code: code,
          device_name: clean(b.device_name),
          slot,
          active: false,
        });
        [existing] = await db.execute(selectSql, [synthKey, ...variants]);
        keeper = existing[0] || null;
        registered += 1;
      }
      if (!keeper) { skipped += 1; continue; }

      for (const dup of existing.filter(r => r.id !== keeper.id)) {
        // 绑定搬到保留行(去重),删旧绑定;短信历史改挂保留键
        await db.execute(
          `INSERT IGNORE INTO gcash_card_gpo (iccid, gpo_account_id)
           SELECT ?, gpo_account_id FROM gcash_card_gpo WHERE iccid=?`,
          [keeper.iccid, dup.iccid]
        ).catch(() => {});
        await db.execute(`DELETE FROM gcash_card_gpo WHERE iccid=?`, [dup.iccid]).catch(() => {});
        await db.execute(`UPDATE gcash_sms_inbox SET iccid=? WHERE iccid=?`, [keeper.iccid, dup.iccid]).catch(() => {});

        const mergedBalance = keeper.current_balance != null ? null : dup.current_balance;
        await db.execute(
          `UPDATE gcash_sms_numbers
              SET holder_name=COALESCE(holder_name, ?),
                  gpo_account_id=COALESCE(gpo_account_id, ?),
                  current_balance=COALESCE(current_balance, ?),
                  balance_manual=IF(? IS NULL, balance_manual, ?),
                  balance_at=COALESCE(balance_at, ?),
                  last_sms_at=GREATEST(COALESCE(last_sms_at,'1970-01-01'), COALESCE(?, '1970-01-01'))
            WHERE id=?`,
          [dup.holder_name, dup.gpo_account_id, mergedBalance,
           mergedBalance, dup.balance_manual, dup.balance_at, dup.last_sms_at, keeper.id]
        ).catch(() => {});
        // 限额/覆盖值列由 admin 路由动态添加,可能不存在 — 单独并容错地搬
        await db.execute(
          `UPDATE gcash_sms_numbers t
             JOIN (SELECT monthly_limit, used_limit_override, override_month
                     FROM gcash_sms_numbers WHERE id=?) s
              SET t.monthly_limit = IF(t.monthly_limit=500000.00, s.monthly_limit, t.monthly_limit),
                  t.used_limit_override = COALESCE(t.used_limit_override, s.used_limit_override),
                  t.override_month = COALESCE(t.override_month, s.override_month)
            WHERE t.id=?`,
          [dup.id, keeper.id]
        ).catch(() => {});
        await db.execute(`DELETE FROM gcash_sms_numbers WHERE id=?`, [dup.id]);
        deduped += 1;
        // 让后续 dup 合并看到已并入的字段
        keeper.holder_name = keeper.holder_name ?? dup.holder_name;
        keeper.gpo_account_id = keeper.gpo_account_id ?? dup.gpo_account_id;
        keeper.current_balance = keeper.current_balance ?? dup.current_balance;
      }

      await db.execute(
        `UPDATE gcash_sms_numbers
            SET sim_number=?, device_code=?, device_name=COALESCE(?, device_name), slot=COALESCE(?, slot)
          WHERE id=?`,
        [phone, code, clean(b.device_name), slot, keeper.id]
      );
      await gcashSms.refreshPendingByIccid(keeper.iccid, phone).catch(() => {});
    }

    console.log(`[sms-numbers-push] device=${code} items=${items.length} registered=${registered} moved=${moved} deduped=${deduped} skipped=${skipped}`);
    res.json({ ok: true, device_code: code, registered, moved, skipped, deduped });
  } catch (err) { next(err); }
});

// Huying SMS Client inbound SMS.
router.post('/messages', requireSmsToken, async (req, res, next) => {
  try {
    const b = req.body || {};
    const code = deviceKey(b);
    if (!code) return res.status(400).json({ ok: false, message: 'device_name or device_code is required' });
    if (!b.content) return res.status(400).json({ ok: false, message: 'content is required' });

    await upsertDevice({
      device_code: code,
      device_name: clean(b.device_name),
      metadata: { source: 'huying_sms', device_mode: clean(b.device_mode), sms_provider: clean(b.sms_provider) },
    });

    const phone = normalizePhone(b.phone);
    await gcashSms.registerCard({
      iccid: b.iccid || null,
      sim_number: phone,
      device_code: code,
      device_name: clean(b.device_name),
      slot: slotFrom(b.com_port, b.slot_no),
      active: true,
    }).catch(() => {});
    const result = await gcashSms.ingest({
      device_code: code,
      device_name: clean(b.device_name),
      iccid: b.iccid || null,
      sim_number: phone,
      slot: slotFrom(b.com_port, b.slot_no),
      from_number: clean(b.sender) || clean(b.from) || clean(b.from_number),
      content: String(b.content || ''),
      received_at: normalizeReceivedAt(b.received_at),
      sms_id: smsIdFromPayload(b),
    });

    res.json({ ok: true, id: result.id || null, fresh: !!result.fresh, type: result.type || null, queued: !!result.queued });
  } catch (err) { next(err); }
});

// Huying SMS Client command polling. It accepts `list`; newer clients may read `commands`.
router.get('/client-commands', requireSmsToken, async (req, res, next) => {
  try {
    const code = deviceKey(req.query);
    if (!code) return res.status(400).json({ ok: false, message: 'device_name or device_code is required' });

    const replies = await gcashSms.takeReplies(code, 5);
    const commands = replies.map((r) => ({
      id: r.id,
      command_type: 'send_sms',
      command_payload: {
        to: r.to_number,
        content: r.content,
        phone: r.sim_number,
        from: r.sim_number,
        sim: r.sim_number,
        outbox_id: r.id,
        inbox_id: r.inbox_id,
      },
      created_at: new Date(),
    }));

    res.json({ ok: true, list: commands, commands });
  } catch (err) { next(err); }
});

router.post('/client-commands/:id/result', requireSmsToken, async (req, res, next) => {
  try {
    const outboxId = Number(req.params.id);
    if (!Number.isFinite(outboxId) || outboxId <= 0) {
      return res.status(400).json({ ok: false, message: 'invalid command id' });
    }
    const b = req.body || {};
    // success 原样传给服务层严格判定(表单编码下 "false" 是 truthy,不能 !! 强转)
    const ok = await gcashSms.reportReplyResult(outboxId, b.success, b.message || b.error || null);
    if (!ok) return res.status(404).json({ ok: false, message: 'command not found' });
    res.json({ ok: true });
  } catch (err) { next(err); }
});

module.exports = router;
