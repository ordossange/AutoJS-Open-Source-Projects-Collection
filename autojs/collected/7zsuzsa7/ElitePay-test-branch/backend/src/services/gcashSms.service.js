'use strict';

/**
 * GCash 短信自动回复 —— 收到短信 → 解析 → 更新余额 / 自动回复"充值(提现确认)"短信。
 *
 * 数据流：
 *   云手机(mobile-agent 读 content://sms) → POST /api/devices/sms → ingest()
 *     · 充值请求(含 "reply CASHOUT <码>")→ 解析 code/amount/ref → 生成回复 "CASHOUT <码>"
 *       → (总开关开时)入 gcash_sms_outbox 待发 → agent 拉走发回给 GCash → 标 replied
 *     · 余额短信(含 "... balance is P<金额>")→ 更新该号 current_balance
 *     · 其它 → 仅入库
 *
 * 真实样例(解析依据)：
 *   充值请求: "...There is a request to cash out PHP P1,400.00 ... via CHRISTIAN STORE.
 *             To proceed, reply CASHOUT 382427 within 5 mins. Ref. No 0042708726271."  → 回 "CASHOUT 382427"
 *   余额:     "You have successfully sent P1,400.00 ... Your new wallet balance is P1,008.64. Ref. no 0042708726271"
 *             → 余额更新为 1008.64
 *
 * 安全：auto_reply_enabled 默认 0。关时照常解析、标 reply_status=pending、算好回复内容，
 *       但**不真发**；操作员可在页面手动"立即回"。开时过冷却后自动入发件箱。
 */

const db = require('../config/db');
const protocolBalance = require('./protocolBalance.service');
const manualTransfers = require('./manualTransfer.service');
const telegramNotify = require('./telegramNotify.service');

// ── 设置(缓存 30s) ───────────────────────────────────────────────────────────
let _cache = { at: 0, row: null };
async function getSettings() {
  if (Date.now() - _cache.at < 30_000 && _cache.row) return _cache.row;
  const [[row]] = await db.query('SELECT * FROM gcash_sms_settings WHERE id=1');
  _cache = { at: Date.now(), row: row || {} };
  return _cache.row;
}
function clearSettingsCache() { _cache = { at: 0, row: null }; }

// ── 解析工具 ─────────────────────────────────────────────────────────────────
/** "P1,400.00" / "PHP P1,008.64" / "1,400" → 1400.00 数字；解析不了返回 null。 */
function parseAmount(s) {
  if (s == null) return null;
  const m = String(s).replace(/,/g, '').match(/-?\d+(?:\.\d+)?/);
  return m ? Number(m[0]) : null;
}

function safeRegex(pattern, flags = 'i') {
  if (!pattern) return null;
  try { return new RegExp(pattern, flags); } catch (e) {
    console.warn('[gcashSms] 无效正则:', pattern, e.message);
    return null;
  }
}

/**
 * 充值(提现确认)请求解析。核心是拿到要回复的 code；amount/ref/merchant 尽力而为。
 * @returns {{code,amount,ref,merchant}|null}
 */
function parseTopup(content, settings) {
  const text = String(content || '');
  const re = safeRegex(settings.topup_regex) || /reply\s+(?<keyword>CASHOU[T]?)\s+(?<code>\d{4,8})/i;
  const m = text.match(re);
  const code = m && (m.groups?.code || m[1]);
  if (!code) return null; // 没有可回复的 code = 不是充值请求
  const keyword = (m.groups?.keyword || 'CASHOUT').toUpperCase();
  // 金额/ref 优先取「配置正则 topup_regex 的命名组 (?<amount>)(?<ref>)」或独立 amount_regex——
  // GCash 改措辞时操作员在设置页改正则即可自救,无需改代码重部署;取不到再退回启发式兜底。
  const amtRe = safeRegex(settings.amount_regex);
  const amtCfg = m?.groups?.amount
    ?? (amtRe ? ((amtRe.exec(text) || {}).groups?.amount ?? (text.match(amtRe) || [])[1]) : undefined);
  // 启发式兜底:容忍有无 "PHP"、有无两位小数(如 "cash out PHP P1,400.00" / "cash out P1,400")。
  const amtHeuristic = (text.match(/cash out\s+(?:PHP\s*)?P?\s*([\d,]+(?:\.\d{1,2})?)/i) || [])[1];
  const amount = parseAmount(amtCfg ?? amtHeuristic);
  const ref = m?.groups?.ref ?? (text.match(/Ref\.?\s*No\.?\s*(\d+)/i) || [])[1] ?? null;
  const merchant = (text.match(/via\s+(.+?)\.\s*To proceed/i) || [])[1]?.trim() || null;
  return { code, keyword, amount, ref, merchant };
}

/** 余额解析：默认取 "... balance is P<金额>"。 */
function parseBalance(content, settings) {
  const text = String(content || '');
  const re = safeRegex(settings.balance_regex) || /balance is\s*(?:PHP|P)?\s*(?<balance>[\d,]+\.\d{2})/i;
  const m = text.match(re);
  const raw = m && (m.groups?.balance || m[1]);
  return raw ? parseAmount(raw) : null;
}

/** 分类：先充值请求(要回复)，否则余额，否则 other。 */
function classify(content, settings) {
  const topup = parseTopup(content, settings);
  if (topup) return { type: 'topup', data: topup };
  const balance = parseBalance(content, settings);
  if (balance != null) return { type: 'balance', data: { balance } };
  return { type: 'other', data: {} };
}

/** 渲染回复模板：{code}{amount}{ref}{merchant}{from}{to}{balance}{content} */
function renderReply(template, vars) {
  return String(template || '').replace(/\{(\w+)\}/g, (m, k) => (vars[k] != null ? String(vars[k]) : ''));
}

// 回复目标优先级:页面「固定号码」设置 > 环境变量兜底 > 回原发件人。
// (原先 env 无条件覆盖,导致页面设的固定号码不生效 —— 现在页面设置优先。)
function resolveReplyTo(settings, fromNumber) {
  const configured = String(settings.reply_to || '').trim();
  if (configured && configured !== 'sender') return configured;
  if (!configured) {
    const forced = String(process.env.GCASH_SMS_REPLY_TO || '').trim();
    if (forced) return forced;
  }
  return fromNumber;
}

// ── 认卡键 ──────────────────────────────────────────────────────────────────
// 采集端是普通 app，读不到 ICCID(Android 10+ 需特权权限)，上报时 iccid 为空。
// 此时用手机号合成一个稳定卡键('S'+号码数字)，让"号码列表 / 绑定 / 记账 / 短信过滤"
// 全链路仍以单一 iccid 运作，无需改动 admin 层。真机若能读到真 ICCID 则优先用真值。
function synthIccid(sim_number) {
  const d = String(sim_number || '').replace(/\D/g, '');
  return d ? 'S' + d : null;
}
function keyIccid(iccid, sim_number) {
  return (iccid && String(iccid).trim()) || synthIccid(sim_number);
}

// 线下组:手动加的 GCash 账号所在的虚拟设备(无真实 agent)。
const OFFLINE_GROUP = 'OFFLINE';
// 号码归一化为末 10 位(去国码/前导0/非数字),用于跨格式匹配同一个号。
function normMobile10(s) {
  const d = String(s || '').replace(/\D/g, '');
  return d.length >= 10 ? d.slice(-10) : (d || null);
}

// 认卡键解析:有真 ICCID 用真值;没有时**先按号码找已有卡**(真 ICCID 行优先),
// 找到就用那行的键 — 桥接短信/心跳读不到 ICCID,若直接合成 S+号码 键,
// 已有真 ICCID 行的卡会被造出平行重复行,且清理后还会再生。找不到才合成新键。
async function resolveCardKey(iccid, sim_number) {
  const real = iccid && String(iccid).trim();
  if (real) return real;
  const sim = String(sim_number || '').trim();
  if (!sim) return null;
  const variants = [sim];
  if (/^0\d+$/.test(sim)) variants.push(`63${sim.slice(1)}`);
  else if (/^63\d+$/.test(sim)) variants.push(`0${sim.slice(2)}`);
  const [rows] = await db.query(
    `SELECT iccid FROM gcash_sms_numbers
      WHERE sim_number IN (${variants.map(() => '?').join(',')}) AND iccid IS NOT NULL
      ORDER BY (iccid NOT LIKE 'S%') DESC, id ASC LIMIT 1`,
    variants
  );
  if (rows.length && rows[0].iccid) return rows[0].iccid;
  return synthIccid(sim);
}

// 手动在线下组建一个 GCash 账号。iccid 用 synthIccid(与"读不到 iccid 的卡"同键),
// 这样以后 agent 上报同号且读不到 iccid 时会自然落到同一行、数据天然保留。
async function createManualNumber({ sim_number, holder_name = null, current_balance = null }) {
  const sim = String(sim_number || '').trim();
  if (!sim) throw new Error('sim_number required');
  const iccid = synthIccid(sim);
  if (!iccid) throw new Error('sim_number 无效');
  const [[exist]] = await db.query('SELECT iccid FROM gcash_sms_numbers WHERE iccid=?', [iccid]);
  if (exist) throw new Error('该号码已存在');
  const hasBal = current_balance !== null && current_balance !== '' && Number.isFinite(Number(current_balance));
  await db.query(
    `INSERT INTO gcash_sms_numbers (iccid, sim_number, device_code, holder_name, current_balance, balance_manual, balance_at)
     VALUES (?,?,?,?,?,?,?)`,
    [iccid, sim, OFFLINE_GROUP, (holder_name || '').trim().slice(0, 64) || null,
     hasBal ? Number(current_balance) : null, hasBal ? 1 : 0, hasBal ? new Date() : null]
  );
  return { iccid, sim_number: sim };
}

// agent 上报真实卡(真 iccid)时,把同号的「非真 ICCID」记录合并过来:线下组占位 +
// 任何组里的合成键(S+号码)行 — 搬 GPO 绑定/余额/持卡人/短信历史,删旧行。
// liveIccid 为合成键时不处理(那本就是同一行)。
async function mergeOfflineByNumber(liveIccid, sim_number) {
  const live = String(liveIccid || '').trim();
  const norm = normMobile10(sim_number);
  if (!live || !norm) return;
  const [offs] = await db.query(
    `SELECT id, iccid, sim_number, holder_name, gpo_account_id, current_balance, balance_manual, balance_at, last_sms_at
       FROM gcash_sms_numbers
      WHERE (device_code=? OR iccid LIKE 'S%') AND iccid<>?`, [OFFLINE_GROUP, live]
  );
  for (const off of offs) {
    if (normMobile10(off.sim_number) !== norm) continue;
    // 绑定搬到真实卡(去重),删旧绑定;短信历史改挂真实键
    await db.query(
      `INSERT IGNORE INTO gcash_card_gpo (iccid, gpo_account_id)
       SELECT ?, gpo_account_id FROM gcash_card_gpo WHERE iccid=?`, [live, off.iccid]).catch(() => {});
    await db.query('DELETE FROM gcash_card_gpo WHERE iccid=?', [off.iccid]).catch(() => {});
    await db.query('UPDATE gcash_sms_inbox SET iccid=? WHERE iccid=?', [live, off.iccid]).catch(() => {});
    // 真实卡缺的字段用旧行补上
    await db.query(
      `UPDATE gcash_sms_numbers
          SET holder_name = COALESCE(holder_name, ?),
              gpo_account_id = COALESCE(gpo_account_id, ?),
              current_balance = COALESCE(current_balance, ?),
              balance_at = COALESCE(balance_at, ?),
              last_sms_at = GREATEST(COALESCE(last_sms_at,'1970-01-01'), COALESCE(?, '1970-01-01'))
        WHERE iccid=?`,
      [off.holder_name, off.gpo_account_id, off.current_balance, off.balance_at, off.last_sms_at, live]).catch(() => {});
    await db.query('DELETE FROM gcash_sms_numbers WHERE id=?', [off.id]);
    console.log(`[gcash] 同号记录 ${off.sim_number} (${off.iccid}) 合并到真实卡 ${live}`);
  }
  await refreshPending(live, sim_number).catch(() => {});
}

// ── 号码列表维护(按 ICCID 认卡；ICCID 缺失时用号码合成键) ──────────────────────
// bump=true：由短信触发(累加 today_count、刷新 last_sms_at)；false：定时上报当前卡。
async function upsertNumber({ iccid, sim_number, device_code, device_name, slot, received_at, bump = false, createIfMissing = true }) {
  const key = await resolveCardKey(iccid, sim_number);
  if (!key) return false;
  if (!createIfMissing) {
    // 心跳只维护已有卡:设备口里插着的卡不代表要上内充页,
    // 新卡只经「手动推送」或「收到转交短信」出现。
    const [[row]] = await db.query('SELECT id FROM gcash_sms_numbers WHERE iccid=? LIMIT 1', [key]);
    if (!row) return false;
  }
  const tail = bump
    ? "last_sms_at=GREATEST(COALESCE(last_sms_at,'1970-01-01'),VALUES(last_sms_at)), today_count=today_count+1"
    : "iccid=iccid"; // 非短信上报：不动计数
  await db.query(
    `INSERT INTO gcash_sms_numbers (iccid, sim_number, device_code, device_name, slot, last_sms_at, today_count)
       VALUES (?,?,?,?,?,?,?)
     ON DUPLICATE KEY UPDATE
       sim_number=COALESCE(VALUES(sim_number),sim_number), device_code=COALESCE(VALUES(device_code),device_code),
       device_name=COALESCE(VALUES(device_name),device_name), slot=COALESCE(VALUES(slot),slot), ${tail}`,
    [key, sim_number || null, device_code || null, device_name || null, slot || null,
     bump ? (received_at || new Date()) : null, bump ? 1 : 0]
  );
  return true;
}

// 定时上报当前活动卡时调用(不计短信、不加 today_count)——切卡后自动出现。
// active=true(sim-info 上报当前激活卡)时，刷新 last_active_at 标记"当前在线卡"。
async function registerCard(opts) {
  const ok = await upsertNumber({ ...opts, bump: false });
  if (ok && opts && opts.active) {
    const key = keyIccid(opts.iccid, opts.sim_number);
    if (key) await db.query('UPDATE gcash_sms_numbers SET last_active_at=NOW() WHERE iccid=?', [key]).catch(() => {});
  }
  // 真实设备上报了带真 iccid 的卡 → 把线下组里同号占位记录合并过来(上设备自动转移)。
  if (ok && opts && opts.iccid && String(opts.device_code || '') !== OFFLINE_GROUP) {
    await mergeOfflineByNumber(String(opts.iccid).trim(), opts.sim_number).catch(() => {});
  }
  return ok;
}

async function refreshPending(iccid, sim_number) {
  const key = keyIccid(iccid, sim_number);
  if (!key) return;
  await db.query(
    `UPDATE gcash_sms_numbers SET pending_count =
       (SELECT COUNT(*) FROM gcash_sms_inbox WHERE iccid=? AND msg_type='topup' AND reply_status IN ('pending','failed'))
     WHERE iccid=?`,
    [key, key]
  );
}

// ── 主入口：入站一条短信 ─────────────────────────────────────────────────────
/**
 * @returns {Promise<{fresh:boolean, id?:number, type?:string, reply?:string, queued?:boolean}>}
 */
async function ingest(msg) {
  const {
    device_code = null, device_name = null, iccid = null, sim_number = null, slot = null,
    from_number = null, content = '', received_at = null, sms_id = null,
  } = msg || {};

  const settings = await getSettings();
  const { type, data } = classify(content, settings);
  const parsed_balance = type === 'balance' ? data.balance : null;
  const parsed_amount = type === 'topup' ? (data.amount ?? null) : null;
  const parsed_ref = type === 'topup' ? (data.ref ?? null) : null;

  // 充值请求 → 预生成回复内容
  let replyContent = null;
  if (type === 'topup') {
    const template = settings.reply_template || '{keyword} {code}';
    const effectiveTemplate = String(template).trim().toUpperCase() === 'CASHOUT {CODE}' ? '{keyword} {code}' : template;
    replyContent = renderReply(effectiveTemplate, {
      code: data.code, keyword: data.keyword || 'CASHOUT', amount: data.amount, ref: data.ref, merchant: data.merchant,
      from: from_number, to: sim_number,
    });
  }

  // 内容去重：实时接收器(sms_id=rx:...)与 content://sms 轮询(sms_id=数字)可能各报一次同一条短信。
  // 同设备+同发件人+同内容+接收时间相近(±120s)已存在 → 视为重复，跳过。
  const [[dupRow]] = await db.query(
    `SELECT id FROM gcash_sms_inbox
      WHERE device_code <=> ? AND from_number <=> ? AND content <=> ?
        AND ABS(TIMESTAMPDIFF(SECOND, received_at, ?)) <= 120
      ORDER BY id DESC LIMIT 1`,
    [device_code, from_number, content, received_at || new Date()]
  ).catch(() => [[]]);
  if (dupRow) return { fresh: false, dedup: true };

  // 认卡键：读不到真 ICCID 时先按号码找已有卡(真 ICCID 行优先)，找不到才合成，
  // 入库与卡表用同一键，保证短信/绑定/记账一致、不造平行重复行。
  const iccidKey = await resolveCardKey(iccid, sim_number);

  // 入库(幂等：同设备同 sms_id 只入一次)
  let insertId;
  try {
    const [r] = await db.query(
      `INSERT INTO gcash_sms_inbox
         (device_code, device_name, iccid, sim_number, slot, from_number, content, received_at, sms_id,
          msg_type, parsed_balance, parsed_amount, parsed_ref, reply_status, reply_to, reply_content)
       VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)`,
      [device_code, device_name, iccidKey, sim_number, slot, from_number, content, received_at || new Date(), sms_id,
       type, parsed_balance, parsed_amount, parsed_ref,
       type === 'topup' ? 'pending' : 'none',
       type === 'topup' ? resolveReplyTo(settings, from_number) : null,
       replyContent]
    );
    insertId = r.insertId;
  } catch (e) {
    if (e.code === 'ER_DUP_ENTRY') return { fresh: false };  // 重复上报
    throw e;
  }

  await upsertNumber({ iccid: iccidKey, sim_number, device_code, device_name, slot, received_at, bump: true });

  // 余额短信 → 更新该卡当前余额
  if (type === 'balance' && iccidKey) {
    await db.query(
      `UPDATE gcash_sms_numbers
          SET current_balance=?, balance_at=?, balance_sms_id=?, balance_manual=0, balance_source='sms'
        WHERE iccid=?`,
      [parsed_balance, received_at || new Date(), insertId, iccidKey]
    );
  }

  // 充值请求 → 视开关决定是否入发件箱自动回
  let queued = false;
  if (type === 'topup' && replyContent) {
    const to = resolveReplyTo(settings, from_number);
    if (settings.auto_reply_enabled && to) {
      // 防双扣:同卡同金额、上一条请求还没有结果(pending/submitted,既未确认成功也未失败)
      // 时,第二条不自动回 —— 回复即授权扣款,双请求双回复就是双扣。转人工核实后手动回。
      // (30 分钟回看足够覆盖 5 分钟 OTP + 10 分钟确认清扫周期)
      let holdFor = null;
      if (parsed_amount != null) {
        const [[unresolved]] = await db.query(
          `SELECT id, reply_status FROM gcash_sms_inbox
            WHERE msg_type='topup' AND id<>?
              AND (iccid <=> ? OR sim_number <=> ?)
              AND parsed_amount IS NOT NULL AND ABS(parsed_amount - ?) < 0.01
              AND reply_status IN ('pending','submitted')
              AND received_at >= (NOW() - INTERVAL 30 MINUTE)
            ORDER BY id DESC LIMIT 1`,
          [insertId, iccidKey || null, sim_number || null, parsed_amount]
        ).catch(() => [[]]);
        holdFor = unresolved || null;
      }
      if (holdFor) {
        await db.query(`UPDATE gcash_sms_inbox SET error=? WHERE id=?`,
          [`同卡同金额请求#${holdFor.id} 尚无结果,已暂停自动回复(防双扣),请核实后手动回`, insertId]);
        console.warn(`[gcashSms] inbox#${insertId} 卡${sim_number || iccidKey} ₱${parsed_amount} 同金额请求#${holdFor.id}(${holdFor.reply_status})未有结果 → 暂停自动回复`);
        telegramNotify.notifyAdmin('gcash_double_request',
          `⚠️ 同卡同金额 CASHOUT 双请求\n卡 ${sim_number || iccidKey} · ₱${parsed_amount}\n原因: 上一条#${holdFor.id}未出结果,新请求#${insertId}已暂停自动回复,请核实`
        ).catch(() => {});
      } else if (await cooldownOk(to, replyContent, settings)) {
        await queueReply({ inbox_id: insertId, device_code, sim_number, to_number: to, content: replyContent });
        queued = true;
      }
    }
    // 未入队(开关关/冷却/无收件人/防双扣暂停)时保持 reply_status=pending，页面可手动"立即回"。
  }

  // 成功确认短信("You have successfully sent ...") → 闭环同卡已提交的 CASHOUT 回复并触发记账
  if (type !== 'topup') {
    await matchCashoutConfirm({ iccidKey, sim_number, content }).catch(e =>
      console.warn(`[gcashSms] 确认短信闭环失败: ${e.message}`));
  }

  await refreshPending(iccidKey, sim_number);
  return { fresh: true, id: insertId, type, reply: replyContent, queued };
}

/** 同一收件人冷却检查（防风暴/循环）。 */
async function cooldownOk(to, content, settings) {
  const sec = Number(settings.cooldown_sec || 0);
  if (!sec) return true;
  // 只挡"同号 + 同回复内容"(即同一笔 CASHOUT 的重复回复);不同验证码=不同内容,照常立即自动回,
  // 避免同一个 GCash 号短时间来多笔时,后面的被冷却挡住、要人工点"立即回"。
  const [[row]] = await db.query(
    `SELECT sent_at FROM gcash_sms_outbox
      WHERE to_number=? AND content=? AND status IN ('sent','sending','pending')
      ORDER BY id DESC LIMIT 1`, [to, content]
  );
  if (!row) return true;            // 无同内容记录 → 放行
  if (!row.sent_at) return false;   // 同内容且还没发出(pending/sending) → 是重复,挡住
  return (Date.now() - new Date(row.sent_at).getTime()) >= sec * 1000;
}

/** 入发件箱(待 agent 拉取发送)，并把入站短信标 pending。 */
async function queueReply({ inbox_id, device_code, sim_number, to_number, content }) {
  const [r] = await db.query(
    `INSERT INTO gcash_sms_outbox (inbox_id, device_code, sim_number, to_number, content, status)
     VALUES (?,?,?,?,?, 'pending')`,
    [inbox_id || null, device_code || null, sim_number || null, to_number, content]
  );
  if (inbox_id) await db.query(`UPDATE gcash_sms_inbox SET reply_status='pending' WHERE id=?`, [inbox_id]);
  return r.insertId;
}

/** 手动回复某条入站短信(页面"立即回"/失败重试用)：用已算好的 reply_content 入发件箱。 */
async function manualReply(inboxId) {
  const [[row]] = await db.query(`SELECT * FROM gcash_sms_inbox WHERE id=?`, [inboxId]);
  if (!row) throw new Error('inbox not found');
  const settings = await getSettings();
  // 当前设置优先:短信入库时把 reply_to 冻结在行上,若之后才把设置改成固定号码,
  // 旧短信的"立即回/重试"仍会发给旧目标(发件人) —— 以现在的设置重算,冻结值只作兜底。
  const to = resolveReplyTo(settings, row.from_number) || row.reply_to;
  if (!to) throw new Error('no recipient to reply to');
  const content = row.reply_content || renderReply(settings.reply_template || 'CASHOUT {code}', {});
  if (!content) throw new Error('no reply content');
  const outboxId = await queueReply({ inbox_id: row.id, device_code: row.device_code, sim_number: row.sim_number, to_number: to, content });
  await refreshPending(row.iccid, row.sim_number);
  return { outbox_id: outboxId, to, content };
}

// ── agent 端：拉取待发回复 / 回报结果 ────────────────────────────────────────
/** agent 拉走本设备待发的回复(标 sending 防重复发)。 */
async function takeReplies(device_code, limit = 5) {
  const [rows] = await db.query(
    `SELECT id, inbox_id, sim_number, to_number, content
       FROM gcash_sms_outbox
      WHERE device_code=? AND status='pending' ORDER BY id ASC LIMIT ?`,
    [device_code, Number(limit)]
  );
  if (rows.length) {
    const ids = rows.map(r => r.id);
    await db.query(
      `UPDATE gcash_sms_outbox SET status='sending' WHERE id IN (${ids.map(() => '?').join(',')})`, ids
    );
  }
  return rows;
}

/** 客户端回报的 success 可能是布尔/数字/字符串(表单编码时 "false" 也是 truthy)。
 *  只认明确的肯定值,其余(含 "false"/"0"/"fail..."/缺省)一律按失败——失败误标成功会
 *  连锁触发记账认领与"待人工确认"告警。 */
function coerceReportedSuccess(v) {
  if (typeof v === 'boolean') return v;
  if (typeof v === 'number') return v === 1;
  const s = String(v ?? '').trim().toLowerCase();
  return ['true', '1', 'yes', 'ok', 'success', 'sent'].includes(s);
}

/** agent 回报某条回复的发送结果。success 传原始值,由这里严格判定。
 *  注意:上报"成功"只代表提交成功(猫池盒子接受任务 ≠ 真发出去了),所以只标
 *  'submitted' 不记账;真正的业务成功由「同卡同 ref 的 GCash 成功确认短信」或
 *  订单状态佐证闭环(confirmReplyDelivered),超时未确认由 sweep 标失败+告警。 */
async function reportReplyResult(outboxId, rawSuccess, message) {
  const success = coerceReportedSuccess(rawSuccess);
  const [[ob]] = await db.query(`SELECT * FROM gcash_sms_outbox WHERE id=?`, [outboxId]);
  if (!ob) return false;
  await db.query(
    `UPDATE gcash_sms_outbox SET status=?, error=?, sent_at=NOW() WHERE id=?`,
    [success ? 'sent' : 'failed', success ? null : String(message || '').slice(0, 250), outboxId]
  );
  if (ob.inbox_id) {
    if (success) {
      await db.query(
        `UPDATE gcash_sms_inbox SET reply_status='submitted', submitted_at=NOW(), error=NULL
          WHERE id=? AND reply_status <> 'replied'`, [ob.inbox_id]
      );
    } else {
      await db.query(
        `UPDATE gcash_sms_inbox SET reply_status='failed', error=? WHERE id=? AND reply_status <> 'replied'`,
        [String(message || '').slice(0, 250), ob.inbox_id]
      );
    }
  }
  // 用该回复对应入站短信的卡(iccid 或号码)刷新待回复数
  const [[ib]] = ob.inbox_id ? await db.query('SELECT iccid, sim_number FROM gcash_sms_inbox WHERE id=?', [ob.inbox_id]) : [[]];
  await refreshPending(ib?.iccid || null, ib?.sim_number || null);
  return true;
}

/**
 * 充值确认成功后，把金额记入所绑定 GPO 账号的账本(platform_balance + protocol_account_ledger)。
 * 幂等：gcash_sms_inbox.gpo_credited=1 后不再重复记。只对 topup 类且已绑定 GPO 账号的短信生效。
 */
async function creditGpoOnConfirm(inboxId) {
  const first = await claimManualOrderForInbox(inboxId);
  if (!first.retry) return first.result;

  // 认领不到手动订单:先自动抓一次该 GPO 账号的底层订单再重试。
  // 外部(GPO app 直接发起)的 CASHOUT 本地没有手动单,抓单入库补建后即可自动认领入账,
  // 不必每笔都走「待人工确认」。抓单失败(无会话/网络)不阻塞,照旧走人工兜底。
  try {
    await autoFetchCashoutOrders(first.accountId, first.cardMobile, first.amount);
  } catch (e) {
    console.warn(`[gcashSms] inbox#${inboxId} 自动抓单失败(转人工确认): ${e.message}`);
  }
  const second = await claimManualOrderForInbox(inboxId);
  if (!second.retry) {
    if (second.result?.credited) console.log(`[gcashSms] inbox#${inboxId} 自动抓单后成功认领入账`);
    return second.result;
  }

  // 抓单后仍认领不到:可能是真·外部 CASHOUT 且订单列表查不到,也可能是没匹配上的自发起单。
  // 「是否存在纯外部单」业务上不确定 → 为杜绝重复加款(平台余额凭空多增),此处不自动记账,
  // 标 credit_review 待人工核对,并 Telegram 告警;操作员在页面「确认入账」后才经 gcash_sms ref 记一次。
  await db.query(`UPDATE gcash_sms_inbox SET credit_review=1 WHERE id=? AND gpo_credited=0`, [inboxId]);
  console.warn(`[gcashSms] inbox#${inboxId} 金额${second.amount} 账号#${second.accountId} 自动抓单后仍无可认领手动订单 → 待人工确认,不自动记账`);
  telegramNotify.notifyAdmin('gcash_topup_review',
    `⚠️ GCASHOUT 待人工确认\n账号#${second.accountId} · ₱${second.amount}\n原因: 抓单后仍无对应订单,请到「内充记录」核对`
  ).catch(() => {});
  return { review: true, accountId: second.accountId, amount: second.amount };
}

/** 试认领一次:同一事务里锁短信行 → 找未认领手动订单 → 认领入账。
 *  返回 {retry:false, result} 表示已终局(已认领/不适用/已记过);
 *  {retry:true, accountId, amount, cardMobile, ref} 表示这轮没找到、可抓单后重试。 */
async function claimManualOrderForInbox(inboxId) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    // 行锁 + 只在未记账时继续(防并发/重复)
    const [[m]] = await conn.execute(
      `SELECT id, iccid, sim_number, msg_type, parsed_amount, parsed_ref, received_at, gpo_credited
         FROM gcash_sms_inbox WHERE id=? FOR UPDATE`, [inboxId]
    );
    if (!m || m.gpo_credited || m.msg_type !== 'topup' || !m.parsed_amount) { await conn.commit(); return { retry: false, result: null }; }

    // 按 ICCID 找绑定的 GPO 账号(无 iccid 时退回 sim_number 兼容)
    const [[num]] = await conn.execute(
      `SELECT gpo_account_id FROM gcash_sms_numbers WHERE ${m.iccid ? 'iccid=?' : 'sim_number=?'} LIMIT 1`,
      [m.iccid || m.sim_number]
    );
    if (!num?.gpo_account_id) { await conn.commit(); return { retry: false, result: null }; } // 未绑定 GPO 账号 → 不记

    const amt = Number(m.parsed_amount) || 0;

    // ── 单一记账写手：把这条 CASHOUT 确认「认领」到一笔尚未认领的自发起手动订单上 ──
    // 历史双写(manual_cashout ref + gcash_sms ref)只靠「金额+30分钟」关联,匹配失败就双记/漏记。
    // 这里改成 1:1 认领：窗口放宽到 24h(覆盖 GPO 慢确认)、只挑 gcash_inbox_id IS NULL 的单、FIFO,
    // 命中即只经 manual_cashout 记账(与底层订单同步同 ref、天然幂等)——既不会双记,也治「手动订单漏记」。
    // 短信落在收款卡上,所以 sim_number 就是该笔代取的收款号 —— 能比对时按收款号精确认领,
    // 防止同账号同金额并发时认领到别的收款卡的单(那会连锁成双记账);比不上时才退回金额 FIFO。
    // 同卡同金额可能有多笔候选(典型:失败后重试)。纯 FIFO 会认领到最早那笔——
    // 往往正是已失败的旧单,把它错标 success 的同时真成功的单反而超时判败,还连锁双记账。
    // 所以:GPO 底层订单已明确判失败的单直接排除(钱不可能是它收的);
    // 剩下按「底层订单已确认成功 > 本地已 success > processing > failed(超时)」优先认领。
    const [cands] = await conn.execute(
      `SELECT mt.id, mt.status, mt.receiver_no
         FROM gpo_manual_transfers mt
         LEFT JOIN gpo_account_orders o
           ON o.protocol_account_id = mt.protocol_account_id AND o.order_no = mt.order_no
         WHERE mt.protocol_account_id = ?
           AND ABS(mt.amount - ?) < 0.01
           AND mt.created_at >= (NOW() - INTERVAL 24 HOUR)
           AND mt.gpo_receipt_json LIKE '%GCASHOUT%'
           AND mt.gpo_receipt_json NOT LIKE '%submit_failed%'
           -- 代收(GPO 代收收银台)的 Pa Cash Out 也是同账号同金额的 GCASHOUT 手动订单,
           -- 会被这个内充(GCash 内充)认领器误领 → 双记账。代收订单由 deposit 状态同步
           -- 独立确认,故此处排除来源为 gateway_deposit 的行。
           AND mt.gpo_receipt_json NOT LIKE '%gateway_deposit%'
           AND mt.gcash_inbox_id IS NULL
           AND (o.id IS NULL OR LOWER(o.status) NOT IN ('failed','cancelled','canceled','error','fail','rejected','expired','2'))
         ORDER BY
           CASE
             WHEN o.id IS NOT NULL AND LOWER(o.status) IN ('completed','complete','success','successful','done','paid','posted','approved','confirmed','1') THEN 0
             WHEN LOWER(mt.status) = 'success' THEN 1
             WHEN LOWER(mt.status) = 'processing' THEN 2
             ELSE 3
           END,
           mt.created_at ASC, mt.id ASC
         LIMIT 20 FOR UPDATE`,
      [num.gpo_account_id, amt]
    );
    const cardKey = normMobile10(m.sim_number);
    const mt = cardKey
      ? cands.find(c => normMobile10(c.receiver_no) === cardKey)
        // 卡号已知但没有一笔单的收款号对得上 → 宁可走人工核对,也不认领错单。
        || null
      : cands[0] || null;

    if (mt) {
      // 认领并标 success(让 creditCashOutSuccess 的 status 闸门通过)。记账只经 manual_cashout ref;
      // 若同步 job 已记过,creditCashOutSuccess 内部按 ref 幂等直接跳过 → 绝不重复加钱。
      // confirmCashOutBySms 拒绝(submit_failed / GPO 已判失败)时不算认领成功,走后续兜底。
      const confirmed = await manualTransfers.confirmCashOutBySms(conn, mt.id, m);
      if (confirmed) {
        await conn.execute(
          `UPDATE gcash_sms_inbox SET gpo_credited=1, gpo_credit_amount=0, credited_transfer_id=?, credit_review=0 WHERE id=?`,
          [mt.id, m.id]
        );
        await conn.commit();
        console.log(`[gcashSms] inbox#${m.id} 认领手动订单 transfer#${mt.id} → 经 manual_cashout 单次入账(账号#${num.gpo_account_id})`);
        return { retry: false, result: { credited: true, via: 'manual_cashout', transferId: mt.id, accountId: num.gpo_account_id } };
      }
    }

    // 这轮没找到可认领的手动订单 → 不做任何标记,交给上层决定(自动抓单重试或转人工)。
    await conn.commit();
    return { retry: true, accountId: num.gpo_account_id, amount: amt, cardMobile: m.sim_number, ref: m.parsed_ref };
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }
}

/**
 * 自动抓取该 GPO 账号最近的 Pa-Cash Out 底层订单;把「外部发起、本地无手动单」的成功
 * GCASHOUT 单补建为手动订单(external_import),供上面的认领器认领入账。
 * 只复用还活着的会话——对账绝不主动登录(与 walletHistorySync 同一原则,避免无业务登录/OTP)。
 */
async function autoFetchCashoutOrders(accountId, cardMobile, amount) {
  const gpo = require('../providers/gpo/gpo-api.provider');
  const { upsertOrders } = require('./gpoAccountOrders.service');
  const { resolveProxyForMobile } = require('../utils/proxyResolver');

  const [[acc]] = await db.query(
    `SELECT id, mobile_no, gpo_session_token FROM gpo_protocol_accounts
      WHERE id=? AND status='active' AND gpo_session_token IS NOT NULL
        AND gpo_session_at IS NOT NULL
        AND gpo_session_at > DATE_SUB(NOW(), INTERVAL 110 MINUTE)`,
    [accountId]
  );
  if (!acc) { console.log(`[gcashSms] account#${accountId} 无有效会话,跳过自动抓单`); return; }

  let proxy = null;
  try { proxy = await resolveProxyForMobile(acc.mobile_no); } catch (_) {}
  const opts = { proxyUrl: proxy?.url || null };
  // type=6 = Pa-Cash Out(GCASHOUT)。列表覆盖不保证 100%(见 manualTransferStatusSync 注释),抓不到就走人工。
  const data = await gpo.getOrders(acc.gpo_session_token,
    { condition: '', current: '1', size: '50', timeSlot: '1', startTime: '', endTime: '', type: '6' }, opts);
  await upsertOrders(accountId, data);

  // 底层订单里挑可对应这笔确认短信的成功 CASHOUT 单(金额一致、24h 内),且本地没有同 order_no 手动单 → 补建。
  const [orders] = await db.query(
    `SELECT o.order_no, o.amount, o.fee, o.total, o.receiver_no, o.receiver_name, o.raw_json
       FROM gpo_account_orders o
      WHERE o.protocol_account_id=? AND ABS(o.amount-?)<0.01
        AND (o.order_at IS NULL OR o.order_at >= (NOW() - INTERVAL 24 HOUR))
        AND LOWER(o.status) IN ('completed','complete','success','successful','paid','posted','done','approved','confirmed','1')
        AND (o.order_type IN ('6','GCASHOUT') OR o.raw_json LIKE '%GCASHOUT%')
        AND NOT EXISTS (SELECT 1 FROM gpo_manual_transfers mt
                         WHERE mt.protocol_account_id=o.protocol_account_id AND mt.order_no=o.order_no)
      ORDER BY (o.order_at IS NULL), o.order_at DESC LIMIT 5`,
    [accountId, Number(amount)]
  );
  const cardKey = normMobile10(cardMobile);
  for (const o of orders) {
    // 收款卡号已知时,只补建收款号能对上的单(对不上/取不到号的宁可走人工,不错领)。
    if (cardKey && normMobile10(o.receiver_no) !== cardKey) continue;
    let raw = {}; try { raw = JSON.parse(o.raw_json) || {}; } catch (_) {}
    await manualTransfers.saveManualTransfer(db, {
      protocolAccountId: accountId,
      orderNo: o.order_no,
      receiverNo: o.receiver_no || '',
      receiverName: o.receiver_name || null,
      amount: Number(o.amount),
      fee: o.fee != null ? Number(o.fee) : null,
      total: o.total != null ? Number(o.total) : null,
      status: 'success',
      receipt: { ...raw, _type: 'cashout', productName: 'GCASHOUT', external_import: true, source: 'gcash_sms_autofetch' },
    });
    console.log(`[gcashSms] account#${accountId} 抓单补建外部 CASHOUT 手动单 ${o.order_no} (₱${o.amount})`);
  }
}

/**
 * 把一条已提交(submitted)/失败(failed)/待回(pending)的 CASHOUT 请求短信闭环为真正成功:
 * 标 replied 并触发记账认领。via = 'sms-ref' | 'sms-amount' | 'order'。
 * 只在状态确实翻转时记账,重复调用无害。
 */
async function confirmReplyDelivered(inboxId, via) {
  const [r] = await db.query(
    `UPDATE gcash_sms_inbox SET reply_status='replied', replied_at=NOW(), error=NULL
      WHERE id=? AND reply_status IN ('submitted','failed','pending')`, [inboxId]
  );
  if (!r.affectedRows) return false;
  console.log(`[gcashSms] inbox#${inboxId} CASHOUT 确认成功(${via}) → 触发记账认领`);
  await creditGpoOnConfirm(inboxId).catch(e => console.error('[gcashSms] GPO 记账失败:', e.message));
  const [[ib]] = await db.query('SELECT iccid, sim_number FROM gcash_sms_inbox WHERE id=?', [inboxId]);
  await refreshPending(ib?.iccid || null, ib?.sim_number || null).catch(() => {});
  return true;
}

/**
 * CASHOUT 成功确认短信匹配:回复真发出去后,GCash 会给同一张卡再发
 * "You have successfully sent P1,400.00 ... Ref. no 0042708726271"(与请求短信同 ref)。
 * 收到这类短信 → 把同卡对应的请求短信闭环。ref 优先精确匹配;没 ref 再退回
 * 同卡+同金额+30 分钟窗口(取最早一条,防串单)。
 */
async function matchCashoutConfirm({ iccidKey, sim_number, content }) {
  const text = String(content || '');
  if (!/successfully\s+sent/i.test(text)) return false;
  const ref = (text.match(/Ref\.?\s*No\.?\s*(\d+)/i) || [])[1] || null;
  const amt = parseAmount((text.match(/successfully\s+sent\s+(?:PHP\s*)?P?\s*([\d,]+(?:\.\d{1,2})?)/i) || [])[1]);

  let row = null;
  if (ref) {
    const [[byRef]] = await db.query(
      `SELECT id FROM gcash_sms_inbox
        WHERE msg_type='topup' AND parsed_ref=?
          AND reply_status IN ('submitted','failed','pending')
          AND (iccid <=> ? OR sim_number <=> ?)
        ORDER BY id DESC LIMIT 1`,
      [ref, iccidKey || null, sim_number || null]
    );
    row = byRef || null;
  }
  if (!row && amt != null) {
    const [[byAmt]] = await db.query(
      `SELECT id FROM gcash_sms_inbox
        WHERE msg_type='topup' AND ABS(parsed_amount-?)<0.01
          AND reply_status IN ('submitted','failed','pending')
          AND (iccid <=> ? OR sim_number <=> ?)
          AND received_at >= (NOW() - INTERVAL 30 MINUTE)
        ORDER BY id ASC LIMIT 1`,
      [amt, iccidKey || null, sim_number || null]
    );
    row = byAmt || null;
  }
  if (!row) return false;
  return confirmReplyDelivered(row.id, ref ? 'sms-ref' : 'sms-amount');
}

/**
 * 人工确认某条「待人工核对」的外部 CASHOUT 入账(credit_review=1 的短信)。
 * 经 gcash_sms ref 记一次(金额+2%手续费口径,与真实余额一致);gpo_credited 幂等,不会重复。
 * 用于真·外部充值(无对应手动订单)的补记;若其实是已入账的手动订单,操作员应忽略而非确认。
 */
async function confirmReviewCredit(inboxId, operatorNote = null) {
  const conn = await db.getConnection();
  try {
    await conn.beginTransaction();
    const [[m]] = await conn.execute(
      `SELECT id, iccid, sim_number, msg_type, parsed_amount, parsed_ref, gpo_credited
         FROM gcash_sms_inbox WHERE id=? FOR UPDATE`, [inboxId]
    );
    if (!m) { await conn.commit(); throw new Error('inbox not found'); }
    if (m.gpo_credited) { await conn.commit(); return { alreadyCredited: true }; }
    if (m.msg_type !== 'topup' || !m.parsed_amount) { await conn.commit(); throw new Error('该短信不是可入账的充值确认'); }
    const [[num]] = await conn.execute(
      `SELECT gpo_account_id FROM gcash_sms_numbers WHERE ${m.iccid ? 'iccid=?' : 'sim_number=?'} LIMIT 1`,
      [m.iccid || m.sim_number]
    );
    if (!num?.gpo_account_id) { await conn.commit(); throw new Error('该号码未绑定 GPO 账号'); }

    const amt = Number(m.parsed_amount) || 0;
    const fee = Math.round(amt * 0.02 * 100) / 100;
    const credit = amt + fee;
    await protocolBalance.recordMovement(conn, {
      accountId: num.gpo_account_id, direction: 'in', changeType: 'topup',
      amount: credit, refType: 'gcash_sms', refId: m.id,
      remark: `GCash ${m.sim_number || m.iccid} 外部 CASHOUT 人工确认入账（金额 ${amt} + 手续费 ${fee}）${m.parsed_ref ? ' ref ' + m.parsed_ref : ''}${operatorNote ? ' / ' + operatorNote : ''}`,
    });
    await conn.execute(
      `UPDATE gcash_sms_inbox SET gpo_credited=1, gpo_credit_amount=?, credit_review=0 WHERE id=?`,
      [credit, m.id]
    );
    await conn.commit();
    return { credited: true, accountId: num.gpo_account_id, amount: credit };
  } catch (e) {
    await conn.rollback().catch(() => {});
    throw e;
  } finally {
    conn.release();
  }
}

/** 撤销「待人工核对」标记(操作员核对后确认这是已入账的手动订单、无需再记)。 */
async function dismissReview(inboxId) {
  await db.query(`UPDATE gcash_sms_inbox SET credit_review=0 WHERE id=? AND gpo_credited=0`, [inboxId]);
  return { ok: true };
}

// ── 卡多宝切卡命令队列 ───────────────────────────────────────────────────────
async function enqueueSwitch(device_code, slot) {
  if (!device_code) throw new Error('device_code required');
  const s = Number(slot);
  if (!Number.isInteger(s) || s < 1 || s > 16) throw new Error('slot 必须是 1..16');
  const [r] = await db.query(
    `INSERT INTO gcash_sim_switch (device_code, slot, status) VALUES (?,?, 'pending')`,
    [device_code, s]
  );
  return { id: r.insertId, device_code, slot: s };
}

/** 扫卡：为指定槽位区间(如 1..3 / 1..5)批量入队切卡命令，agent 逐个执行并回报当前卡。 */
async function enqueueScan(device_code, from, to) {
  if (!device_code) throw new Error('device_code required');
  let a = Number(from), b = Number(to);
  if (!Number.isInteger(a) || !Number.isInteger(b)) throw new Error('槽位区间必须是整数');
  if (a > b) [a, b] = [b, a];
  if (a < 1 || b > 16) throw new Error('槽位必须在 1..16');
  const slots = [];
  for (let s = a; s <= b; s++) slots.push(s);
  for (const s of slots) {
    await db.query(`INSERT INTO gcash_sim_switch (device_code, slot, status) VALUES (?,?, 'pending')`, [device_code, s]);
  }
  return { device_code, slots };
}

/** agent 拉取本设备下一条待执行切卡命令(标 sent)。一次只给一条，避免并发切卡。 */
async function takeSwitch(device_code) {
  const [[cmd]] = await db.query(
    `SELECT id, slot FROM gcash_sim_switch WHERE device_code=? AND status='pending' ORDER BY id ASC LIMIT 1`,
    [device_code]
  );
  if (!cmd) return null;
  await db.query(`UPDATE gcash_sim_switch SET status='sent', sent_at=NOW() WHERE id=?`, [cmd.id]);
  return cmd;
}

async function reportSwitchResult(id, { success, iccid = null, sim_number = null, changed = null, message = null }) {
  const [[cmd]] = await db.query(`SELECT * FROM gcash_sim_switch WHERE id=?`, [id]);
  if (!cmd) return false;
  await db.query(
    `UPDATE gcash_sim_switch SET status=?, result_iccid=?, result_changed=?, error=?, completed_at=NOW() WHERE id=?`,
    [success ? 'success' : 'failed', iccid, changed ? 1 : 0, success ? null : String(message || '').slice(0, 250), id]
  );
  // 扫卡/切卡成功且读到卡(iccid 或号码)→ 登记到卡列表，并记住该卡在哪个槽。
  if (success && (iccid || sim_number)) {
    await registerCard({ iccid, sim_number, device_code: cmd.device_code, slot: cmd.slot }).catch(() => {});
  }
  return true;
}

const listSwitches = (limit = 50) =>
  db.query(`SELECT * FROM gcash_sim_switch ORDER BY id DESC LIMIT ?`, [Number(limit)]).then(([r]) => r);

module.exports = {
  getSettings, clearSettingsCache, classify, parseTopup, parseBalance, parseAmount, renderReply,
  ingest, manualReply, takeReplies, reportReplyResult, creditGpoOnConfirm, confirmReviewCredit, dismissReview,
  confirmReplyDelivered, matchCashoutConfirm,
  enqueueSwitch, enqueueScan, takeSwitch, reportSwitchResult, listSwitches,
  refreshPendingByIccid: refreshPending, registerCard,
  createManualNumber, OFFLINE_GROUP,
};
