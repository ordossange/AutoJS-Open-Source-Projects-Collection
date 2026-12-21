'use strict';

/**
 * GCash 短信自动回复 —— 管理端 API(独立页面用)。
 *   GET  /numbers              号码列表(余额/计数/在线)
 *   GET  /messages             短信明细(可按 sim/类型/回复状态过滤)
 *   POST /messages/:id/reply   手动回复(立即回 / 失败重试)
 *   GET  /settings             取配置(解析正则/回复模板/开关)
 *   PUT  /settings             改配置
 *   GET  /outbox               发件箱(审计)
 *   GET  /stats                概览统计
 */

const router = require('express').Router();
const db = require('../../config/db');
const adminAuth = require('../../middleware/adminAuth');
const requirePermission = require('../../middleware/requirePermission');
const gcashSms = require('../../services/gcashSms.service');

router.use(adminAuth);

let tableMigrated = false;
async function ensureLimitCols() {
  if (!tableMigrated) {
    try {
      const [[c1]] = await db.query("SHOW COLUMNS FROM gcash_sms_numbers LIKE 'monthly_limit'");
      if (!c1) {
        await db.query("ALTER TABLE gcash_sms_numbers ADD COLUMN monthly_limit DECIMAL(14,2) NOT NULL DEFAULT 500000.00 COMMENT '月度总限额'");
      }
      const [[c2]] = await db.query("SHOW COLUMNS FROM gcash_sms_numbers LIKE 'used_limit_override'");
      if (!c2) {
        await db.query("ALTER TABLE gcash_sms_numbers ADD COLUMN used_limit_override DECIMAL(14,2) NULL DEFAULT NULL COMMENT '手动指定的已用额度覆盖值'");
      }
      const [[c3]] = await db.query("SHOW COLUMNS FROM gcash_sms_numbers LIKE 'override_month'");
      if (!c3) {
        await db.query("ALTER TABLE gcash_sms_numbers ADD COLUMN override_month VARCHAR(7) NULL DEFAULT NULL COMMENT '覆盖额度所属月份 YYYY-MM'");
      }
      const [[c4]] = await db.query("SHOW COLUMNS FROM gcash_sms_numbers LIKE 'last_active_at'");
      if (!c4) {
        await db.query("ALTER TABLE gcash_sms_numbers ADD COLUMN last_active_at DATETIME NULL COMMENT '最近一次设备心跳/当前卡活跃时间'");
      }
      tableMigrated = true;
    } catch (e) {
      console.error('ensureLimitCols failed:', e.message);
    }
  }
  // 每月 1 日凌晨(或跨月时)自动清除上月的人工覆盖值，恢复为全新当月计算
  try {
    await db.query("UPDATE gcash_sms_numbers SET used_limit_override = NULL, override_month = NULL WHERE override_month IS NOT NULL AND override_month <> DATE_FORMAT(NOW(), '%Y-%m')");
  } catch (e) {
    console.error('auto clear stale limit override failed:', e.message);
  }
}

async function ensureDeviceCustomNameCol() {
  try {
    await db.query(`ALTER TABLE gateway_devices ADD COLUMN custom_name VARCHAR(100) NULL AFTER device_name`);
  } catch (e) {}
}

// 号码列表：设备在线看 gateway_devices.last_seen_at；卡在线看号码自身 last_active_at/last_sms_at。
router.get('/numbers', async (req, res) => {
  try {
    await ensureLimitCols();
    await ensureDeviceCustomNameCol();
    const [rows] = await db.query(
      `SELECT n.*,
              d.device_name,
              d.custom_name,
              d.status AS device_status,
              d.last_seen_at AS device_last_seen_at,
              CASE WHEN JSON_VALID(d.metadata_json) THEN JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.source')) ELSE NULL END AS device_source,
              CASE WHEN JSON_VALID(d.metadata_json) THEN JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.device_mode')) ELSE NULL END AS device_mode,
              CASE WHEN JSON_VALID(d.metadata_json) THEN JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.sms_provider')) ELSE NULL END AS sms_provider,
              (d.last_seen_at IS NOT NULL AND d.last_seen_at >= DATE_SUB(NOW(), INTERVAL 90 SECOND)) AS device_online,
              (n.last_active_at IS NOT NULL AND n.last_active_at >= DATE_SUB(NOW(), INTERVAL 120 SECOND)) AS card_heartbeat_online,
              (n.last_sms_at IS NOT NULL AND n.last_sms_at >= DATE_SUB(NOW(), INTERVAL 120 SECOND)) AS card_sms_online,
              a.gpo_code AS gpo_account_name,
              a.mobile_no    AS gpo_account_mobile,
              a.last_real_balance AS gpo_balance,
              a.platform_balance  AS gpo_platform_balance,
              a.status            AS gpo_account_status,
              (SELECT content FROM gcash_sms_inbox i
                WHERE i.iccid = n.iccid ORDER BY i.id DESC LIMIT 1) AS last_content
         FROM gcash_sms_numbers n
         LEFT JOIN gateway_devices d ON d.device_code = n.device_code
         LEFT JOIN gpo_protocol_accounts a ON a.id = n.gpo_account_id
        ORDER BY device_online DESC, card_heartbeat_online DESC, n.last_sms_at DESC`
    );
    const [devices] = await db.query(
      `SELECT d.device_code,
              d.device_name,
              d.custom_name,
              d.status AS device_status,
              d.last_seen_at AS device_last_seen_at,
              CASE WHEN JSON_VALID(d.metadata_json) THEN JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.source')) ELSE NULL END AS device_source,
              CASE WHEN JSON_VALID(d.metadata_json) THEN JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.device_mode')) ELSE NULL END AS device_mode,
              CASE WHEN JSON_VALID(d.metadata_json) THEN JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.sms_provider')) ELSE NULL END AS sms_provider,
              CASE WHEN JSON_VALID(d.metadata_json) THEN JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.ports_count')) ELSE NULL END AS ports_count,
              (d.last_seen_at IS NOT NULL AND d.last_seen_at >= DATE_SUB(NOW(), INTERVAL 90 SECOND)) AS device_online
         FROM gateway_devices d
        WHERE d.device_code IS NOT NULL
          AND (
            d.agent_version = 'huying-sms-client'
            OR (JSON_VALID(d.metadata_json) AND JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.source')) = 'huying_sms')
            OR EXISTS (SELECT 1 FROM gcash_sms_numbers n WHERE n.device_code = d.device_code)
          )
        ORDER BY device_online DESC, d.last_seen_at DESC`
    );
    // 附上每张卡绑定的多个 GPO 账号(多对多)
    const [binds] = await db.query(
      `SELECT c.iccid, c.gpo_account_id, a.gpo_code AS account_name, a.mobile_no, a.last_real_balance, a.platform_balance, a.min_balance, a.max_balance, a.gpo_region, a.gpo_session_at
         FROM gcash_card_gpo c LEFT JOIN gpo_protocol_accounts a ON a.id = c.gpo_account_id`
    );
    const byIccid = {};
    for (const b of binds) { (byIccid[b.iccid] = byIccid[b.iccid] || []).push(b); }

    // 统计本月各卡已用额度(当月收到的充值/划账短信金额)
    const [monthUsage] = await db.query(
      `SELECT iccid, sim_number, SUM(parsed_amount) AS auto_used
         FROM gcash_sms_inbox
        WHERE msg_type = 'topup' AND received_at >= DATE_FORMAT(NOW(), '%Y-%m-01')
        GROUP BY iccid, sim_number`
    );
    const usageByIccid = {};
    const usageBySim = {};
    for (const u of monthUsage) {
      if (u.iccid) usageByIccid[u.iccid] = Number(u.auto_used || 0);
      if (u.sim_number) usageBySim[u.sim_number] = Number(u.auto_used || 0);
    }

    const enrichDevice = (r) => {
      const source = String(r.device_source || '').toLowerCase();
      const mode = String(r.device_mode || '').toLowerCase();
      const provider = String(r.sms_provider || '').toLowerCase();
      r.is_cat_pool = source === 'huying_sms' || mode.includes('cat') || mode.includes('pool') || provider.includes('dangdang');
      r.device_online = !!r.device_online;
      r.last_seen_at = r.device_last_seen_at;
      r.ports_count = r.ports_count == null || r.ports_count === '' ? null : Number(r.ports_count);
      return r;
    };
    devices.forEach(enrichDevice);

    for (const r of rows) {
      enrichDevice(r);
      r.card_online = !!(r.card_heartbeat_online || r.card_sms_online);
      r.online = r.card_online;
      r.bound_accounts = byIccid[r.iccid] || [];
      const autoUsed = usageByIccid[r.iccid] ?? usageBySim[r.sim_number] ?? 0;
      r.used_limit_auto = autoUsed;
      const isOverridden = r.used_limit_override !== null && r.used_limit_override !== undefined && r.used_limit_override !== '';
      r.used_limit = isOverridden ? Number(r.used_limit_override) : autoUsed;
      r.monthly_limit = Number(r.monthly_limit || 500000);
      r.remaining_limit = Math.max(0, r.monthly_limit - r.used_limit);
    }
    res.ok({ list: rows, devices });
  } catch (e) { res.fail(e.message, 500); }
});

// 设置一张卡绑定的多个 GPO 账号(整表替换)
router.put('/numbers/:iccid/gpo-accounts', async (req, res) => {
  try {
    const iccid = String(req.params.iccid).trim();
    if (!iccid) return res.fail('iccid required');
    const ids = (Array.isArray((req.body || {}).gpo_account_ids) ? req.body.gpo_account_ids : []).map(Number).filter(Boolean);
    await db.query('DELETE FROM gcash_card_gpo WHERE iccid=?', [iccid]);
    // 一个 GPO 只归一个 GCash:把这些账号从别的卡上解绑
    if (ids.length) {
      const ph = ids.map(() => '?').join(',');
      await db.query(`DELETE FROM gcash_card_gpo WHERE gpo_account_id IN (${ph}) AND iccid<>?`, [...ids, iccid]);
      await db.query(`UPDATE gcash_sms_numbers SET gpo_account_id=NULL WHERE gpo_account_id IN (${ph}) AND iccid<>?`, [...ids, iccid]);
    }
    for (const id of ids) await db.query('INSERT IGNORE INTO gcash_card_gpo (iccid, gpo_account_id) VALUES (?,?)', [iccid, id]);
    // 默认账号(CASHOUT 自动记账用)= 第一个
    await db.query('UPDATE gcash_sms_numbers SET gpo_account_id=? WHERE iccid=?', [ids[0] || null, iccid]);
    res.ok({ bound: ids.length });
  } catch (e) { res.fail(e.message, 400); }
});

// 手动充值下单：该 GCash 卡给某 GPO 账号充值 X(第一步只排队；第二步接自动化真正划钱)
router.post('/topup', requirePermission('action.gcash_sms.topup'), async (req, res) => {
  try {
    const { iccid, gpo_account_id, amount } = req.body || {};
    if (!iccid || !gpo_account_id) return res.fail('iccid 和 gpo_account_id 必填');
    const amt = Number(amount);
    if (!Number.isFinite(amt) || amt <= 0) return res.fail('金额必须>0');
    const [[card]] = await db.query('SELECT sim_number, device_code FROM gcash_sms_numbers WHERE iccid=?', [iccid]);
    // 校验该 GPO 账号确实绑定在这张卡上
    const [[bound]] = await db.query('SELECT 1 FROM gcash_card_gpo WHERE iccid=? AND gpo_account_id=?', [iccid, Number(gpo_account_id)]);
    if (!bound) return res.fail('该 GPO 账号未绑定到此卡');
    const [r] = await db.query(
      `INSERT INTO gcash_topup_task (iccid, sim_number, device_code, gpo_account_id, amount, status)
       VALUES (?,?,?,?,?, 'pending')`,
      [iccid, card?.sim_number || null, card?.device_code || null, Number(gpo_account_id), amt]
    );
    res.ok({ id: r.insertId, status: 'pending', note: '已下单排队；GCash 自动化执行待接入(第二步)' });
  } catch (e) { res.fail(e.message, 400); }
});

// 充值任务记录
router.get('/topups', async (req, res) => {
  try {
    const limit = Math.min(Number(req.query.page_size) || 100, 200);
    const [rows] = await db.query(
      `SELECT t.*, a.gpo_code AS gpo_account_name, a.mobile_no AS gpo_account_mobile
         FROM gcash_topup_task t LEFT JOIN gpo_protocol_accounts a ON a.id = t.gpo_account_id
        ORDER BY t.id DESC LIMIT ?`, [limit]
    );
    res.ok({ list: rows });
  } catch (e) { res.fail(e.message, 500); }
});

// 可绑定的 GPO 账号列表(下拉用，仅展示已起用的状态)
router.get('/gpo-accounts', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT id, mobile_no, gpo_code AS account_name, channel, status, gpo_region,
              last_real_balance, platform_balance, gpo_session_at
         FROM gpo_protocol_accounts
        WHERE status IN ('enabled', 'active', '1', 'on') OR (status <> 'disabled' AND status <> 'suspended' AND status <> '0' AND status IS NOT NULL)
        ORDER BY (channel='gcash') DESC, gpo_code`
    );
    res.ok({ list: rows });
  } catch (e) { res.fail(e.message, 500); }
});

// 线下组:手动添加一个 GCash 账号(无设备)。body: { sim_number, holder_name?, current_balance? }
router.post('/numbers/manual', async (req, res) => {
  try {
    const { sim_number, holder_name, current_balance } = req.body || {};
    const r = await gcashSms.createManualNumber({ sim_number, holder_name, current_balance });
    res.ok(r);
  } catch (e) { res.fail(e.message, 400); }
});

// 新增/编辑卡：按 ICCID upsert —— 绑定 GPO 账号、手动号码标签、手动初始余额。
// body: { iccid, sim_number?, gpo_account_id?, current_balance?, device_code?, device_name? }
router.put('/numbers/:iccid', async (req, res) => {
  try {
    const iccid = String(req.params.iccid).trim();
    if (!iccid || iccid === 'undefined' || iccid === 'null') return res.fail('iccid required');
    const b = req.body || {};
    const hasBalance = b.current_balance !== undefined && b.current_balance !== null && b.current_balance !== '';
    const bal = hasBalance ? Number(b.current_balance) : null;
    if (hasBalance && !Number.isFinite(bal)) return res.fail('current_balance 必须是数字');
    const gpoId = b.gpo_account_id === '' || b.gpo_account_id == null ? null : Number(b.gpo_account_id);

    const [[exist]] = await db.query('SELECT id FROM gcash_sms_numbers WHERE iccid=?', [iccid]);
    if (!exist) {
      await db.query(
        `INSERT INTO gcash_sms_numbers
           (iccid, sim_number, device_code, device_name, gpo_account_id, current_balance, balance_manual, balance_at)
         VALUES (?,?,?,?,?,?,?,?)`,
        [iccid, b.sim_number || null, b.device_code || null, b.device_name || null, gpoId,
         hasBalance ? bal : null, hasBalance ? 1 : 0, hasBalance ? new Date() : null]
      );
    } else {
      const set = []; const params = [];
      if (b.gpo_account_id !== undefined) { set.push('gpo_account_id=?'); params.push(gpoId); }
      if (b.holder_name !== undefined)    { set.push('holder_name=?');    params.push((b.holder_name || '').trim().slice(0, 64) || null); }
      if (b.remark !== undefined)         { set.push('remark=?');         params.push((b.remark || '').trim().slice(0, 255) || null); }
      if (b.tags !== undefined) {
        // 规整:拆分→去空→去重→限长,重新拼成逗号串(单标签≤20,最多8个)
        const tags = String(b.tags || '').split(',').map(s => s.trim()).filter(Boolean);
        const uniq = [...new Set(tags)].slice(0, 8).map(s => s.slice(0, 20));
        set.push('tags=?'); params.push(uniq.length ? uniq.join(',') : null);
      }
      if (b.sim_number !== undefined)     { set.push('sim_number=?');     params.push(b.sim_number || null); }
      if (b.device_code !== undefined)    { set.push('device_code=?');    params.push(b.device_code || null); }
      if (b.device_name !== undefined)    { set.push('device_name=?');    params.push(b.device_name || null); }
      if (b.monthly_limit !== undefined) {
        const ml = Number(b.monthly_limit);
        if (Number.isFinite(ml) && ml >= 0) { set.push('monthly_limit=?'); params.push(ml); }
      }
      if (b.used_limit_override !== undefined) {
        if (b.used_limit_override === '' || b.used_limit_override === null) {
          set.push('used_limit_override=NULL', 'override_month=NULL');
        } else {
          const ov = Number(b.used_limit_override);
          if (Number.isFinite(ov) && ov >= 0) {
            set.push('used_limit_override=?', "override_month=DATE_FORMAT(NOW(), '%Y-%m')");
            params.push(ov);
          }
        }
      }
      if (hasBalance) { set.push('current_balance=?', 'balance_manual=1', 'balance_at=NOW()', 'balance_sms_id=NULL', "balance_source='manual'"); params.push(bal); }
      if (!set.length) return res.fail('nothing to update');
      params.push(iccid);
      await db.query(`UPDATE gcash_sms_numbers SET ${set.join(', ')} WHERE iccid=?`, params);
    }
    const [[row]] = await db.query('SELECT * FROM gcash_sms_numbers WHERE iccid=?', [iccid]);
    res.ok(row);
  } catch (e) { res.fail(e.message, 400); }
});

// 短信明细
router.get('/messages', async (req, res) => {
  try {
    const { iccid, sim_number, msg_type, reply_status, parse_failed, keyword, page = 1, page_size = 50 } = req.query;
    const limit = Math.min(Number(page_size) || 50, 200);
    const offset = (Math.max(Number(page) || 1, 1) - 1) * limit;
    const where = []; const params = [];
    if (iccid)        { where.push('iccid=?');        params.push(iccid); }
    if (sim_number)   { where.push('sim_number=?');   params.push(sim_number); }
    if (msg_type)     { where.push('msg_type=?');     params.push(msg_type); }
    if (reply_status) { where.push('reply_status=?'); params.push(reply_status); }
    if (parse_failed === '1' || parse_failed === 'true') {
      where.push("(msg_type = 'topup' AND (parsed_amount IS NULL OR parsed_ref IS NULL OR parsed_ref = ''))");
    }
    if (keyword)      { where.push('(content LIKE ? OR from_number LIKE ? OR parsed_ref LIKE ?)'); params.push(`%${keyword}%`, `%${keyword}%`, `%${keyword}%`); }
    const w = where.length ? 'WHERE ' + where.join(' AND ') : '';
    const [[{ total }]] = await db.query(`SELECT COUNT(*) AS total FROM gcash_sms_inbox ${w}`, params);
    const [rows] = await db.query(
      `SELECT * FROM gcash_sms_inbox ${w} ORDER BY id DESC LIMIT ? OFFSET ?`, [...params, limit, offset]
    );
    res.ok({ list: rows, total, page: Number(page), page_size: limit });
  } catch (e) { res.fail(e.message, 500); }
});

// 手动回复(立即回 / 重试)
router.post('/messages/:id/reply', async (req, res) => {
  try {
    const r = await gcashSms.manualReply(Number(req.params.id));
    res.ok(r);
  } catch (e) { res.fail(e.message, 400); }
});

// 配置
router.get('/settings', async (req, res) => {
  try {
    const s = await gcashSms.getSettings();
    res.ok(s);
  } catch (e) { res.fail(e.message, 500); }
});

router.put('/settings', async (req, res) => {
  try {
    const b = req.body || {};
    const cols = ['auto_reply_enabled', 'balance_sender', 'balance_regex', 'topup_sender', 'topup_regex', 'reply_template', 'reply_to', 'cooldown_sec', 'sim_switch_settle_ms'];
    const numCols = new Set(['cooldown_sec', 'sim_switch_settle_ms']);
    const set = []; const params = [];
    for (const c of cols) {
      if (b[c] === undefined) continue;
      set.push(`${c}=?`);
      params.push(c === 'auto_reply_enabled' ? (b[c] ? 1 : 0) : (numCols.has(c) ? Math.max(0, Number(b[c]) || 0) : b[c]));
    }
    if (!set.length) return res.fail('nothing to update');
    await db.query(`UPDATE gcash_sms_settings SET ${set.join(', ')} WHERE id=1`, params);
    gcashSms.clearSettingsCache();
    res.ok(await gcashSms.getSettings());
  } catch (e) { res.fail(e.message, 400); }
});

// 发件箱(审计)
router.get('/outbox', async (req, res) => {
  try {
    const limit = Math.min(Number(req.query.page_size) || 100, 200);
    const [rows] = await db.query(`SELECT * FROM gcash_sms_outbox ORDER BY id DESC LIMIT ?`, [limit]);
    res.ok({ list: rows });
  } catch (e) { res.fail(e.message, 500); }
});

// 下发切卡命令(卡多宝 多号切换 → 切到第 slot 槽)
router.post('/switch', async (req, res) => {
  try {
    const { device_code, slot } = req.body || {};
    const r = await gcashSms.enqueueSwitch(device_code, slot);
    res.ok(r);
  } catch (e) { res.fail(e.message, 400); }
});

// 扫卡：批量切指定槽位区间(如 1-3 / 1-5)，逐个切卡→读当前卡→登记到卡列表
router.post('/scan', async (req, res) => {
  try {
    const { device_code, from, to } = req.body || {};
    const r = await gcashSms.enqueueScan(device_code, from, to);
    res.ok(r); // { device_code, slots:[...] }
  } catch (e) { res.fail(e.message, 400); }
});

// 修改自定义设备名称
router.put('/devices/:device_code/name', async (req, res) => {
  try {
    await ensureDeviceCustomNameCol();
    const device_code = String(req.params.device_code).trim();
    const { custom_name } = req.body || {};
    if (!device_code) return res.fail('device_code required');
    const nameVal = custom_name ? String(custom_name).trim() : null;
    await db.query(
      `INSERT INTO gateway_devices (device_code, custom_name, updated_at)
       VALUES (?, ?, NOW())
       ON DUPLICATE KEY UPDATE custom_name = VALUES(custom_name), updated_at = NOW()`,
      [device_code, nameVal]
    );
    res.ok({ device_code, custom_name: nameVal });
  } catch (e) { res.fail(e.message, 500); }
});

// 清理占位卡:删除所有「无余额、无 GPO 绑定、无短信记录、无持卡人」且所在
// 设备不在线(或已不存在)的卡 — 历史推送/试验留下的残留。在线设备上刚推送
// 的新卡(还没来短信)不会被误删;线下组手动加的号也不动。
router.post('/numbers/cleanup-placeholders', async (req, res) => {
  try {
    const [rows] = await db.query(
      `SELECT n.id, n.iccid, n.sim_number
         FROM gcash_sms_numbers n
         LEFT JOIN gateway_devices d ON d.device_code = n.device_code
        WHERE n.gpo_account_id IS NULL
          AND n.current_balance IS NULL
          AND n.last_sms_at IS NULL
          AND n.last_active_at IS NULL
          AND (n.holder_name IS NULL OR n.holder_name = '')
          AND (n.device_code IS NULL OR n.device_code <> ?)
          AND (d.device_code IS NULL OR d.last_seen_at IS NULL OR d.last_seen_at < DATE_SUB(NOW(), INTERVAL 10 MINUTE))
          AND NOT EXISTS (SELECT 1 FROM gcash_card_gpo g WHERE g.iccid = n.iccid)
          AND NOT EXISTS (SELECT 1 FROM gcash_sms_inbox i WHERE i.iccid = n.iccid)`,
      [gcashSms.OFFLINE_GROUP]
    );
    let deleted = 0;
    for (const r of rows) {
      const [d] = await db.query('DELETE FROM gcash_sms_numbers WHERE id=?', [r.id]);
      deleted += d.affectedRows || 0;
    }

    // 第二步:全库按号码合并剩余的重复卡(同号多行都有数据时占位清理删不掉)。
    // 保留行选择:真 ICCID > 有短信记录 > 有绑定/GPO > 有余额 > 最早的行;
    // 其余行的绑定、短信历史、余额、持卡人并入保留行后删除 — 与推送合并同一套规则。
    const norm10 = (s) => { const d2 = String(s || '').replace(/\D/g, ''); return d2.length >= 10 ? d2.slice(-10) : null; };
    const [all] = await db.query(
      `SELECT id, iccid, sim_number, holder_name, gpo_account_id, current_balance,
              balance_manual, balance_at, last_sms_at, device_code
         FROM gcash_sms_numbers`
    );
    const groups = new Map();
    for (const r of all) {
      const key = norm10(r.sim_number);
      if (!key) continue;
      if (!groups.has(key)) groups.set(key, []);
      groups.get(key).push(r);
    }
    let merged = 0;
    for (const rowsOfNum of groups.values()) {
      if (rowsOfNum.length < 2) continue;
      const score = (r) => (String(r.iccid || '').startsWith('S') ? 0 : 16)
        + (r.last_sms_at ? 8 : 0)
        + (r.gpo_account_id != null ? 4 : 0)
        + (r.current_balance != null ? 2 : 0);
      const sorted = rowsOfNum.slice().sort((a, b) => (score(b) - score(a)) || (a.id - b.id));
      const keeper = sorted[0];
      for (const dup of sorted.slice(1)) {
        await db.query(
          `INSERT IGNORE INTO gcash_card_gpo (iccid, gpo_account_id)
           SELECT ?, gpo_account_id FROM gcash_card_gpo WHERE iccid=?`, [keeper.iccid, dup.iccid]).catch(() => {});
        await db.query('DELETE FROM gcash_card_gpo WHERE iccid=?', [dup.iccid]).catch(() => {});
        await db.query('UPDATE gcash_sms_inbox SET iccid=? WHERE iccid=?', [keeper.iccid, dup.iccid]).catch(() => {});
        const mergedBalance = keeper.current_balance != null ? null : dup.current_balance;
        await db.query(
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
        await db.query('DELETE FROM gcash_sms_numbers WHERE id=?', [dup.id]);
        merged += 1;
        keeper.gpo_account_id = keeper.gpo_account_id ?? dup.gpo_account_id;
        keeper.current_balance = keeper.current_balance ?? dup.current_balance;
        keeper.holder_name = keeper.holder_name ?? dup.holder_name;
      }
      await gcashSms.refreshPendingByIccid(keeper.iccid, keeper.sim_number).catch(() => {});
    }

    console.log(`[gcashSms] cleanup removed ${deleted} placeholder cards, merged ${merged} duplicates`);
    res.ok({ deleted, merged });
  } catch (e) { res.fail(e.message, 500); }
});

// 删除设备(仅限组内已无卡的设备;若其采集端还在发心跳,行会被心跳重建 —
// 先停掉该设备的采集端再删)
router.delete('/devices/:device_code', async (req, res) => {
  try {
    const device_code = String(req.params.device_code).trim();
    if (!device_code) return res.fail('device_code required');
    const [[{ n }]] = await db.query(
      'SELECT COUNT(*) AS n FROM gcash_sms_numbers WHERE device_code=?', [device_code]
    );
    if (n > 0) return res.fail(`该设备下还有 ${n} 张卡，请先移走或删除卡片`, 400);
    const [r] = await db.query('DELETE FROM gateway_devices WHERE device_code=?', [device_code]);
    res.ok({ deleted: r.affectedRows });
  } catch (e) { res.fail(e.message, 500); }
});

// 切卡记录(含回报的 ICCID)
router.get('/switches', async (req, res) => {
  try {
    const limit = Math.min(Math.max(Number(req.query.limit) || 50, 1), 500);
    res.ok({ list: await gcashSms.listSwitches(limit) });
  } catch (e) { res.fail(e.message, 500); }
});

// 删卡(连带删该卡的短信 + 发件箱)
async function deleteCardByIccid(iccid) {
  if (!iccid) return 0;
  await db.query('DELETE FROM gcash_sms_outbox WHERE inbox_id IN (SELECT id FROM gcash_sms_inbox WHERE iccid=?)', [iccid]);
  await db.query('DELETE FROM gcash_sms_inbox WHERE iccid=?', [iccid]);
  const [r] = await db.query('DELETE FROM gcash_sms_numbers WHERE iccid=?', [iccid]);
  return r.affectedRows;
}
router.delete('/numbers/:iccid', async (req, res) => {
  try { res.ok({ deleted: await deleteCardByIccid(String(req.params.iccid)) }); }
  catch (e) { res.fail(e.message, 400); }
});
router.post('/numbers/batch-delete', async (req, res) => {
  try {
    const iccids = Array.isArray((req.body || {}).iccids) ? req.body.iccids : [];
    let n = 0; for (const ic of iccids) n += await deleteCardByIccid(String(ic));
    res.ok({ deleted: n });
  } catch (e) { res.fail(e.message, 400); }
});
router.post('/numbers/batch-reset-limit', async (req, res) => {
  try {
    const iccids = Array.isArray((req.body || {}).iccids) ? req.body.iccids : [];
    if (!iccids.length) return res.ok({ reset: 0 });
    const ph = iccids.map(() => '?').join(',');
    const [r] = await db.query(
      `UPDATE gcash_sms_numbers SET used_limit_override = 0, override_month = DATE_FORMAT(NOW(), '%Y-%m') WHERE iccid IN (${ph})`,
      iccids
    );
    res.ok({ reset: r.affectedRows });
  } catch (e) { res.fail(e.message, 400); }
});

// 删短信(单条 / 批量)
router.delete('/messages/:id', async (req, res) => {
  try {
    const id = Number(req.params.id);
    const [[row]] = await db.query('SELECT iccid FROM gcash_sms_inbox WHERE id=?', [id]);
    await db.query('DELETE FROM gcash_sms_outbox WHERE inbox_id=?', [id]);
    await db.query('DELETE FROM gcash_sms_inbox WHERE id=?', [id]);
    if (row?.iccid) await gcashSms.refreshPendingByIccid(row.iccid).catch(() => {});
    res.ok({ deleted: 1 });
  } catch (e) { res.fail(e.message, 400); }
});
router.post('/messages/batch-delete', async (req, res) => {
  try {
    const ids = (Array.isArray((req.body || {}).ids) ? req.body.ids : []).map(Number).filter(Boolean);
    if (!ids.length) return res.ok({ deleted: 0 });
    const ph = ids.map(() => '?').join(',');
    await db.query(`DELETE FROM gcash_sms_outbox WHERE inbox_id IN (${ph})`, ids);
    const [r] = await db.query(`DELETE FROM gcash_sms_inbox WHERE id IN (${ph})`, ids);
    res.ok({ deleted: r.affectedRows });
  } catch (e) { res.fail(e.message, 400); }
});

// 充值记录(CASHOUT 确认成功 → 给 GPO 账号记账的流水)
router.get('/credits', async (req, res) => {
  try {
    const limit = Math.min(Number(req.query.page_size) || 100, 200);
    const [rows] = await db.query(
      `SELECT i.id, i.iccid, i.sim_number, i.from_number, i.parsed_amount, i.parsed_ref,
              i.gpo_credit_amount, i.replied_at, i.created_at,
              n.gpo_account_id, a.gpo_code AS gpo_account_name, a.mobile_no AS gpo_account_mobile
         FROM gcash_sms_inbox i
         LEFT JOIN gcash_sms_numbers n ON n.iccid = i.iccid
         LEFT JOIN gpo_protocol_accounts a ON a.id = n.gpo_account_id
        WHERE i.gpo_credited = 1
        ORDER BY i.id DESC LIMIT ?`, [limit]
    );
    res.ok({ list: rows });
  } catch (e) { res.fail(e.message, 500); }
});

// ── 待人工核对的内充(收到CASHOUT确认但无可认领手动订单) ──────────────────────
router.get('/credits/review', async (req, res) => {
  try {
    const limit = Math.min(Number(req.query.page_size) || 100, 200);
    const [rows] = await db.query(
      `SELECT i.id, i.iccid, i.sim_number, i.from_number, i.parsed_amount, i.parsed_ref,
              i.content, i.created_at,
              n.gpo_account_id, a.gpo_code AS gpo_account_name, a.mobile_no AS gpo_account_mobile
         FROM gcash_sms_inbox i
         LEFT JOIN gcash_sms_numbers n ON n.iccid = i.iccid
         LEFT JOIN gpo_protocol_accounts a ON a.id = n.gpo_account_id
        WHERE i.credit_review = 1 AND i.gpo_credited = 0
        ORDER BY i.id DESC LIMIT ?`, [limit]
    );
    res.ok({ list: rows });
  } catch (e) { res.fail(e.message, 500); }
});

// 人工确认外部 CASHOUT 入账(经 gcash_sms ref 记一次)
router.post('/credits/review/:id/confirm', requirePermission('action.gcash_sms.credit_confirm'), async (req, res) => {
  try {
    const r = await gcashSms.confirmReviewCredit(Number(req.params.id), req.body?.note || null);
    res.ok(r);
  } catch (e) { res.fail(e.message); }
});

// 忽略(核对后确认是已入账的手动订单,无需再记)
router.post('/credits/review/:id/dismiss', async (req, res) => {
  try {
    const r = await gcashSms.dismissReview(Number(req.params.id));
    res.ok(r);
  } catch (e) { res.fail(e.message); }
});

// ── 远程看屏 / 点控(下发命令给设备的 agent) ────────────────────────────────
async function enqueueRemote(device_code, type, payload) {
  const [r] = await db.query(
    `INSERT INTO gcash_remote_cmd (device_code, type, payload, status) VALUES (?,?,?, 'pending')`,
    [device_code, type, payload ? JSON.stringify(payload) : null]
  );
  return r.insertId;
}
router.post('/remote/screenshot', async (req, res) => {
  try { const { device_code } = req.body || {}; if (!device_code) return res.fail('device_code required');
    res.ok({ id: await enqueueRemote(device_code, 'screenshot', null) }); } catch (e) { res.fail(e.message, 400); }
});
router.post('/remote/tap', async (req, res) => {
  try { const { device_code, x, y } = req.body || {}; if (!device_code) return res.fail('device_code required');
    res.ok({ id: await enqueueRemote(device_code, 'tap', { x: Math.round(x), y: Math.round(y) }) }); } catch (e) { res.fail(e.message, 400); }
});
router.post('/remote/swipe', async (req, res) => {
  try { const { device_code, x1, y1, x2, y2, ms } = req.body || {}; if (!device_code) return res.fail('device_code required');
    res.ok({ id: await enqueueRemote(device_code, 'swipe', { x1: Math.round(x1), y1: Math.round(y1), x2: Math.round(x2), y2: Math.round(y2), ms: Number(ms) || 300 }) }); } catch (e) { res.fail(e.message, 400); }
});
router.post('/remote/key', async (req, res) => {
  try { const { device_code, key } = req.body || {}; if (!device_code) return res.fail('device_code required');
    const t = key === 'home' ? 'home' : key === 'back' ? 'back' : 'key';
    res.ok({ id: await enqueueRemote(device_code, t, t === 'key' ? { key } : null) }); } catch (e) { res.fail(e.message, 400); }
});
// 取某设备最新截图元信息(图片走静态 /uploads/remote/<device_code>.jpg)
router.get('/remote/latest', async (req, res) => {
  try {
    const device_code = req.query.device_code;
    if (!device_code) return res.fail('device_code required');
    const [[row]] = await db.query('SELECT device_code, width, height, updated_at FROM gcash_remote_screen WHERE device_code=?', [device_code]);
    const safe = String(device_code).replace(/[^A-Za-z0-9_.-]/g, '_');
    res.ok({ url: `/uploads/remote/${safe}.jpg`, width: row?.width || null, height: row?.height || null, updated_at: row?.updated_at || null });
  } catch (e) { res.fail(e.message, 500); }
});

// 实时投屏(ws-scrcpy)深链。仅本地物理卡宝手机;需 WS_SCRCPY_BASE_URL 指向手机侧 ws-scrcpy 的公网隧道地址。
// 返回 { enabled, url }。url 为空/enabled=false 时前端退回旧截图远程。
// device_code → adb udid 默认相同;若 device_code 与 adb 序列号不一致,用 WS_SCRCPY_UDID_MAP(JSON) 覆盖,
// 例:WS_SCRCPY_UDID_MAP={"0B121FDD40050J":"192.168.1.8:5555"}
router.get('/remote/mirror', (req, res) => {
  try {
    const base = String(process.env.WS_SCRCPY_BASE_URL || '').trim().replace(/\/+$/, '');
    const device_code = String(req.query.device_code || '').trim();
    if (!base || !device_code) return res.ok({ enabled: false });
    let udid = device_code;
    try { const m = JSON.parse(process.env.WS_SCRCPY_UDID_MAP || '{}'); if (m && m[device_code]) udid = String(m[device_code]); } catch (_) {}
    const player = String(process.env.WS_SCRCPY_PLAYER || 'webcodecs').trim();
    // ws-scrcpy 固定用 8886 作为设备侧 scrcpy 服务端口;ws 走与 base 同源(https→wss)
    const wsProto = base.startsWith('https') ? 'wss' : 'ws';
    const host = base.replace(/^https?:\/\//, '');
    const wsUrl = `${wsProto}://${host}/?action=proxy-adb&remote=tcp:8886&udid=${encodeURIComponent(udid)}`;
    const url = `${base}/#!action=stream&udid=${encodeURIComponent(udid)}&player=${encodeURIComponent(player)}&ws=${encodeURIComponent(wsUrl)}`;
    res.ok({ enabled: true, url, udid });
  } catch (e) { res.fail(e.message, 500); }
});

// 概览
router.get('/stats', async (req, res) => {
  try {
    await ensureLimitCols();
    const [[n]] = await db.query(
      `SELECT COUNT(*) AS numbers,
              SUM(current_balance) AS total_balance,
              SUM(pending_count) AS pending
         FROM gcash_sms_numbers`
    );
    const [[online]] = await db.query(
      `SELECT COUNT(*) AS online_devices
         FROM gateway_devices d
        WHERE d.device_code IS NOT NULL
          AND d.last_seen_at >= DATE_SUB(NOW(), INTERVAL 90 SECOND)
          AND (
            d.agent_version = 'huying-sms-client'
            OR (JSON_VALID(d.metadata_json) AND JSON_UNQUOTE(JSON_EXTRACT(d.metadata_json, '$.source')) = 'huying_sms')
            OR EXISTS (SELECT 1 FROM gcash_sms_numbers n WHERE n.device_code = d.device_code)
          )`
    );
    const [[today]] = await db.query(
      `SELECT COUNT(*) AS topup_today FROM gcash_sms_inbox
        WHERE msg_type='topup' AND created_at >= CURDATE()`
    );
    
    // 统计额度池与预警卡数
    const [cards] = await db.query('SELECT iccid, sim_number, monthly_limit, used_limit_override FROM gcash_sms_numbers');
    const [monthUsage] = await db.query(
      `SELECT iccid, sim_number, SUM(parsed_amount) AS auto_used
         FROM gcash_sms_inbox
        WHERE msg_type = 'topup' AND received_at >= DATE_FORMAT(NOW(), '%Y-%m-01')
        GROUP BY iccid, sim_number`
    );
    const usageByIccid = {}; const usageBySim = {};
    for (const u of monthUsage) {
      if (u.iccid) usageByIccid[u.iccid] = Number(u.auto_used || 0);
      if (u.sim_number) usageBySim[u.sim_number] = Number(u.auto_used || 0);
    }
    let total_limit = 0; let total_used = 0; let warning_cards_count = 0;
    for (const c of cards) {
      const ml = Number(c.monthly_limit || 500000);
      const autoUsed = usageByIccid[c.iccid] ?? usageBySim[c.sim_number] ?? 0;
      const isOverridden = c.used_limit_override !== null && c.used_limit_override !== undefined && c.used_limit_override !== '';
      const used = isOverridden ? Number(c.used_limit_override) : autoUsed;
      total_limit += ml;
      total_used += used;
      const rem = Math.max(0, ml - used);
      if (rem / ml <= 0.10) warning_cards_count++;
    }
    const total_remaining = Math.max(0, total_limit - total_used);

    res.ok({
      numbers: n.numbers || 0, total_balance: n.total_balance || 0, pending: n.pending || 0,
      online_devices: online.online_devices || 0, topup_today: today.topup_today || 0,
      total_limit, total_used, total_remaining, warning_cards_count
    });
  } catch (e) { res.fail(e.message, 500); }
});

module.exports = router;
