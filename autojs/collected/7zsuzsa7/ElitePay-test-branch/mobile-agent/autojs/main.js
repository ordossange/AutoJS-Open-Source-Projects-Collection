/*
 * PayGPO Gateway — AutoX.js mobile agent v0.2.0
 *
 * Requires: AutoX.js with Accessibility, Screenshot, Storage permissions.
 *
 * Load order in AutoX.js project:
 *   1. config.js   (defines CONFIG global)
 *   2. main.js     (this file)
 */

"auto";

// ── Runtime identity ─────────────────────────────────────────────────────────
var DEVICE_CODE = CONFIG.DEVICE_CODE || device.serial || ('AUTOJS-' + device.getAndroidId());
var DEVICE_NAME = CONFIG.DEVICE_NAME || (device.brand + ' ' + device.model);
var BASE        = CONFIG.GATEWAY_BASE_URL;
var PKG         = CONFIG.GPO_PACKAGE;
var MPIN        = CONFIG.GPO_MPIN;

// ── HTTP helpers ─────────────────────────────────────────────────────────────
function postJson(path, body) {
  var res  = http.postJson(BASE + path, body);
  var text = res.body.string();
  var data;
  try { data = JSON.parse(text); } catch (e) { throw new Error('Invalid JSON: ' + text.slice(0, 120)); }
  if (!data.ok) throw new Error(data.message || ('API error at ' + path));
  return data.data;
}

function getJson(path) {
  var res  = http.get(BASE + path);
  var text = res.body.string();
  var data;
  try { data = JSON.parse(text); } catch (e) { throw new Error('Invalid JSON: ' + text.slice(0, 120)); }
  if (!data.ok) throw new Error(data.message || ('API error at ' + path));
  return data.data;
}

// ── Gateway API ──────────────────────────────────────────────────────────────
function sendHeartbeat(status) {
  try {
    postJson('/devices/heartbeat', {
      device_code:   DEVICE_CODE,
      device_name:   DEVICE_NAME,
      agent_version: CONFIG.AGENT_VERSION,
      battery_level: device.getBattery(),
      status:        status,
      metadata: {
        sdk:           device.sdkInt,
        width:         device.width,
        height:        device.height,
        cloud_phone_id: CONFIG.CLOUD_PHONE_ID || null,
        app_type:      CONFIG.APP_TYPE,
      },
    });
  } catch (e) {
    log('[heartbeat] failed: ' + e.message);
  }
}

function claimTask() {
  var data = postJson('/tasks/claim', { device_code: DEVICE_CODE });
  return data.task || null;
}

function reportProgress(taskId, status, message, payload) {
  try {
    postJson('/tasks/' + taskId + '/progress', {
      device_code: DEVICE_CODE,
      status:      status,
      message:     message,
      payload:     payload || {},
    });
  } catch (e) {
    log('[progress] report failed: ' + e.message);
  }
}

function uploadScreenshot(taskId, stage) {
  try {
    var img  = captureScreen();
    var path = '/sdcard/gpo_' + taskId + '_' + stage + '.png';
    img.saveTo(path);
    http.post(BASE + '/screenshots', {
      files:       { file: { name: 'screenshot.png', path: path, type: 'image/png' } },
      task_id:     String(taskId),
      device_code: DEVICE_CODE,
      stage:       stage,
    });
    files.remove(path);
  } catch (e) {
    log('[screenshot] skipped: ' + e.message);
  }
}

// ── GCash Pera Outlet automation ─────────────────────────────────────────────

// Bring the GPO app to the foreground. Kill first to ensure a clean login state.
function launchApp() {
  app.kill(PKG);
  sleep(1000);
  app.launch(PKG);
  sleep(CONFIG.APP_LAUNCH_WAIT_MS);
}

// Click a visible button by any of the given text labels (first match wins).
function clickText() {
  var labels = Array.prototype.slice.call(arguments);
  var timeout = 4000;
  for (var i = 0; i < labels.length; i++) {
    var el = text(labels[i]).findOne(timeout);
    if (el) { el.click(); return true; }
    // Also try textContains for partial matches
    el = textContains(labels[i]).findOne(500);
    if (el && el.clickable()) { el.click(); return true; }
    timeout = 1500; // subsequent labels get less wait time
  }
  return false;
}

// Wait for any of the given texts to appear on screen.
function waitForAny() {
  var labels  = Array.prototype.slice.call(arguments, 0, arguments.length - 1);
  var timeout = arguments[arguments.length - 1];
  var deadline = Date.now() + timeout;
  while (Date.now() < deadline) {
    for (var i = 0; i < labels.length; i++) {
      if (text(labels[i]).exists() || textContains(labels[i]).exists()) return labels[i];
    }
    sleep(300);
  }
  return null;
}

// Dismiss common popups (permission dialogs, update prompts, etc.).
function dismissPopups() {
  var popupBtns = ['OK', 'ALLOW', 'Allow', 'Skip', 'Later', 'Not Now', 'No Thanks'];
  for (var i = 0; i < popupBtns.length; i++) {
    var el = text(popupBtns[i]).findOne(500);
    if (el && el.clickable()) { el.click(); sleep(500); }
  }
}

// Enter MPIN on the custom GCash keypad (taps individual digit buttons).
function enterMpin(mpin) {
  if (!mpin || mpin.length !== 6) throw new Error('MPIN must be 6 digits — check CONFIG.GPO_MPIN');
  for (var i = 0; i < mpin.length; i++) {
    var digit = mpin[i];
    // GCash keypad: digit buttons are usually text nodes with just the digit
    var btn = text(digit).clickable(true).findOne(3000);
    if (!btn) {
      // Fallback: look inside keypad view by description
      btn = desc(digit).findOne(1000);
    }
    if (!btn) throw new Error('MPIN keypad digit "' + digit + '" not found');
    btn.click();
    sleep(250);
  }
  sleep(500);
}

// Try to type into an input field. First tries setText (faster), then KeyEvent input.
function fillInput(el, value) {
  el.click();
  sleep(300);
  el.setText(String(value));
  sleep(300);
}

// Find the first visible EditText on screen.
function findInput(timeout) {
  return className('android.widget.EditText').findOne(timeout || 4000);
}

// Grab all visible TextView texts and look for a ref-no pattern.
// GCash reference numbers are typically 13 uppercase alphanum characters.
function extractRefNo() {
  var views = className('android.widget.TextView').find();
  for (var i = 0; i < views.length; i++) {
    var t = (views[i].text() || '').trim();
    // Match patterns like: GC1234567890123  or  REF-XXXXXXXX  or pure 13-digit number
    if (/^[A-Z]{2}\d{10,13}$/.test(t) || /^\d{10,15}$/.test(t) || /^[A-Z0-9]{10,20}$/.test(t)) {
      return t;
    }
  }
  return null;
}

/*
 * executeGpoPayout — GCash Pera Outlet Plus automation.
 *
 * Flow:
 *   1. Launch app → handle startup MPIN if needed
 *   2. Dismiss any popups
 *   3. Navigate to Cash Out
 *   4. Enter recipient mobile number
 *   5. Enter amount
 *   6. Confirm → enter transaction MPIN
 *   7. Parse reference number from success screen
 *
 * Returns { success: true, ref_no: '...' } or throws on failure.
 */
function executeGpoPayout(task) {
  var accountNo = String(task.payout_account_no || '').trim();
  var amount    = String(task.amount || '');
  var step      = 'launch';

  if (!accountNo) throw new Error('payout_account_no is empty');
  if (!amount || Number(amount) <= 0) throw new Error('amount is invalid: ' + amount);
  if (!MPIN) throw new Error('CONFIG.GPO_MPIN is not set — edit config.js');

  // ── Step 1: Launch ──────────────────────────────────────────────────────────
  launchApp();
  dismissPopups();

  // ── Step 2: Handle startup MPIN ────────────────────────────────────────────
  step = 'startup_mpin';
  // Check if app is asking for MPIN on login
  var startupPrompt = waitForAny('Enter PIN', 'Enter MPIN', 'Input PIN', 'Cash Out', 'Home', 3000);
  if (startupPrompt === 'Enter PIN' || startupPrompt === 'Enter MPIN' || startupPrompt === 'Input PIN') {
    log('[gpo] startup MPIN detected');
    enterMpin(MPIN);
    sleep(CONFIG.STEP_WAIT_MS * 2);
    dismissPopups();
  }

  // ── Step 3: Navigate to Cash Out ───────────────────────────────────────────
  step = 'navigate';
  // Wait for main screen (any of these indicate we're logged in)
  var homeIndicator = waitForAny('Cash Out', 'Cashout', 'Send Money', 'Transfer', 5000);
  if (!homeIndicator) throw new Error('App home screen not reached — MPIN may have failed');

  log('[gpo] step 3: clicking Cash Out');
  var clicked = clickText('Cash Out', 'Cashout', 'Send Money', 'Transfer');
  if (!clicked) throw new Error('Cannot find Cash Out / Send Money button');
  sleep(CONFIG.STEP_WAIT_MS);
  dismissPopups();

  // ── Step 4: Enter mobile number ────────────────────────────────────────────
  step = 'enter_mobile';
  log('[gpo] step 4: entering mobile ' + accountNo);
  var mobileInput = findInput(4000);
  if (!mobileInput) throw new Error('Mobile number input not found');
  fillInput(mobileInput, accountNo);

  // Click Next / Search / Continue
  if (!clickText('Next', 'Search', 'Continue', 'Proceed')) {
    // Some screens advance on keyboard Done action
    KeyCode('KEYCODE_SEARCH');
  }
  sleep(CONFIG.STEP_WAIT_MS);

  // ── Step 5: Enter amount ────────────────────────────────────────────────────
  step = 'enter_amount';
  log('[gpo] step 5: entering amount ' + amount);
  var amountInput = findInput(4000);
  if (!amountInput) throw new Error('Amount input not found');
  fillInput(amountInput, amount);

  if (!clickText('Next', 'Continue', 'Proceed')) {
    KeyCode('KEYCODE_SEARCH');
  }
  sleep(CONFIG.STEP_WAIT_MS);

  // ── Step 6: Review → Confirm ───────────────────────────────────────────────
  step = 'confirm';
  log('[gpo] step 6: confirm');
  // Some apps show a review screen before the confirm button
  clickText('Confirm', 'Submit', 'Send', 'Cash Out');
  sleep(CONFIG.STEP_WAIT_MS);

  // ── Step 7: Transaction MPIN ────────────────────────────────────────────────
  step = 'transaction_mpin';
  var txMpinPrompt = waitForAny('Enter PIN', 'Enter MPIN', 'Confirm PIN', 'Input PIN',
                                 'Successful', 'Success', CONFIG.STEP_WAIT_MS * 2);
  if (txMpinPrompt === 'Enter PIN'   || txMpinPrompt === 'Enter MPIN' ||
      txMpinPrompt === 'Confirm PIN' || txMpinPrompt === 'Input PIN') {
    log('[gpo] step 7: transaction MPIN');
    enterMpin(MPIN);
    sleep(CONFIG.STEP_WAIT_MS);
  }

  // ── Step 8: Wait for result ────────────────────────────────────────────────
  step = 'result';
  var resultIndicator = waitForAny(
    'Successful', 'Success', 'Transaction Complete', 'Cash Out Successful',
    'Failed', 'Error', 'Declined',
    CONFIG.CONFIRM_WAIT_MS
  );

  if (!resultIndicator) throw new Error('Result screen not detected after ' + (CONFIG.CONFIRM_WAIT_MS / 1000) + 's');

  if (resultIndicator === 'Failed' || resultIndicator === 'Error' || resultIndicator === 'Declined') {
    // Capture any error message text
    var errTexts = [];
    var allViews = className('android.widget.TextView').find();
    for (var i = 0; i < allViews.length; i++) {
      var t = allViews[i].text();
      if (t && t.length > 3 && t.length < 200) errTexts.push(t);
    }
    throw new Error('Transaction declined: ' + errTexts.join(' | ').slice(0, 200));
  }

  // ── Step 9: Extract reference number ──────────────────────────────────────
  sleep(1000); // let result screen fully render
  var refNo = extractRefNo();
  log('[gpo] done — ref: ' + (refNo || 'not found'));

  return { success: true, ref_no: refNo || 'N/A' };
}

// ── Task handler ─────────────────────────────────────────────────────────────
function handleTask(task) {
  var taskId = task.id;
  log('[agent] claimed task #' + task.task_no + ' amount=' + task.amount);

  reportProgress(taskId, 'running', 'Claimed by AutoX agent', {
    task_no:     task.task_no,
    amount:      task.amount,
    device_code: DEVICE_CODE,
  });

  var retries = 0;
  var lastErr = '';

  while (retries <= CONFIG.MAX_TASK_RETRIES) {
    try {
      var result = executeGpoPayout(task);
      uploadScreenshot(taskId, CONFIG.SCREENSHOT_STAGE);
      reportProgress(taskId, 'submitted', 'Payout submitted — ref: ' + result.ref_no, result);
      log('[agent] task #' + taskId + ' submitted ref=' + result.ref_no);
      return;
    } catch (e) {
      lastErr = e.message;
      log('[agent] attempt ' + (retries + 1) + ' failed: ' + lastErr);
      retries++;
      if (retries <= CONFIG.MAX_TASK_RETRIES) {
        uploadScreenshot(taskId, 'retry_' + retries);
        sleep(3000);
      }
    }
  }

  uploadScreenshot(taskId, 'error');
  reportProgress(taskId, 'manual', 'Automation failed after ' + retries + ' attempts: ' + lastErr, {
    retries:    retries,
    last_error: lastErr,
  });
  log('[agent] task #' + taskId + ' → manual');
}

// ── GCash SMS relay ───────────────────────────────────────────────────────────
// 读取新收到的短信上报后端(解析余额/自动回复 CASHOUT)，并把后端排队的回复发出去。
// 需要 AutoX.js 具备 READ_SMS / SEND_SMS 权限(在 AutoX.js 应用的权限里授予)。
importClass(android.telephony.SmsManager);

var smsStore  = storages.create('gcash_sms_relay');
var smsLastId = Number(smsStore.get('last_id', 0)) || 0;

// 本机 GCash/SIM 号码：配置优先(填了以它为准)，否则尝试从系统自动识别。
// 注意：菲律宾运营商常读不到自己的号码，读不到就得靠 config.GCASH_NUMBER。
function detectSimNumber() {
  try {
    var tm = context.getSystemService(android.content.Context.TELEPHONY_SERVICE);
    var n = tm.getLine1Number();
    if (n && String(n).trim()) return String(n).trim();
  } catch (e) {}
  try {
    var sm = context.getSystemService('telephony_subscription_service');
    var list = sm.getActiveSubscriptionInfoList();
    if (list) {
      for (var i = 0; i < list.size(); i++) {
        var num = list.get(i).getNumber();
        if (num && String(num).trim()) return String(num).trim();
      }
    }
  } catch (e2) {}
  return null;
}

var SIM_NUMBER = CONFIG.GCASH_NUMBER || detectSimNumber();

function pad2(n) { return (n < 10 ? '0' : '') + n; }
function fmtDate(ms) {
  var d = new Date(ms);
  return d.getFullYear() + '-' + pad2(d.getMonth() + 1) + '-' + pad2(d.getDate()) + ' ' +
         pad2(d.getHours()) + ':' + pad2(d.getMinutes()) + ':' + pad2(d.getSeconds());
}

// 读取 _id 大于 sinceId 的收件箱短信(按 _id 升序)。返回 [{sms_id, from, content, received_at, _id}]
function readNewSms(sinceId) {
  var out = [];
  var cursor = null;
  try {
    var uri = android.net.Uri.parse('content://sms/inbox');
    cursor = context.getContentResolver().query(uri, null, '_id > ?', [String(sinceId)], 'date ASC');
    if (!cursor) return out;
    var iId = cursor.getColumnIndex('_id');
    var iAddr = cursor.getColumnIndex('address');
    var iBody = cursor.getColumnIndex('body');
    var iDate = cursor.getColumnIndex('date');
    while (cursor.moveToNext()) {
      var id = cursor.getLong(iId);
      out.push({
        _id: id,
        sms_id: String(id),
        from: iAddr >= 0 ? cursor.getString(iAddr) : null,
        content: iBody >= 0 ? cursor.getString(iBody) : '',
        received_at: iDate >= 0 ? fmtDate(cursor.getLong(iDate)) : null,
      });
    }
  } catch (e) {
    log('[sms] read failed: ' + e.message);
  } finally {
    if (cursor) { try { cursor.close(); } catch (e2) {} }
  }
  return out;
}

function sendSms(to, content) {
  var sm = SmsManager.getDefault();
  var parts = sm.divideMessage(content);      // 长短信自动分段
  sm.sendMultipartTextMessage(to, null, parts, null, null);
}

function smsRelayTick() {
  if (!CONFIG.SMS_RELAY_ENABLED) return;

  // 1) 上报新收到的短信
  try {
    var list = readNewSms(smsLastId);
    if (list.length) {
      // 实时读当前活动卡的 ICCID + 号码(切卡后会变，不能用启动时缓存的)
      var curIccid = readIccid();
      var curNumber = readActiveNumber();
      var messages = list.map(function (m) {
        return { iccid: curIccid, sim_number: curNumber || null, from: m.from, content: m.content, received_at: m.received_at, sms_id: m.sms_id };
      });
      postJson('/devices/sms', { device_code: DEVICE_CODE, device_name: DEVICE_NAME, iccid: curIccid, sim_number: curNumber || null, messages: messages });
      for (var i = 0; i < list.length; i++) { if (list[i]._id > smsLastId) smsLastId = list[i]._id; }
      smsStore.put('last_id', smsLastId);
      log('[sms] reported ' + list.length + ' new, lastId=' + smsLastId);
    }
  } catch (e) {
    log('[sms] report failed: ' + e.message);
  }

  // 2) 拉取后端排队的回复并发送
  try {
    var data = getJson('/devices/sms-outbox?device_code=' + encodeURIComponent(DEVICE_CODE));
    var replies = (data && data.replies) || [];
    for (var j = 0; j < replies.length; j++) {
      var r = replies[j];
      var ok = true, msg = 'sent';
      try { sendSms(r.to_number, r.content); }
      catch (e2) { ok = false; msg = String(e2.message || e2).slice(0, 200); }
      try { postJson('/devices/sms-outbox/' + r.id + '/result', { success: ok, message: msg }); } catch (e3) {}
      log('[sms] reply #' + r.id + ' → ' + r.to_number + ' : ' + (ok ? 'sent' : 'FAILED ' + msg));
    }
  } catch (e) {
    log('[sms] outbox poll failed: ' + e.message);
  }
}

// ── 卡多宝切卡(STK「多号切换」自动化) ──────────────────────────────────────
// 卡多宝 = 系统 SIM工具箱(com.android.stk)承载、卡库适配器 STK 推送的菜单。
// 切卡路径:卡多宝 → 多号切换 → 点 CARD-N(*CARD-x = 当前在用，共 CARD-1..16)。
// 号码读不到(Smart)时用 ICCID 认卡；ICCID 用 getSimSerialNumber 读。

function readIccid() {
  try {
    var tm = context.getSystemService(android.content.Context.TELEPHONY_SERVICE);
    var s = tm.getSimSerialNumber();
    return (s && String(s).trim()) ? String(s).trim() : null;
  } catch (e) { return null; }
}

// 读【当前活动卡】的号码(卡多宝在"号码编辑"里写进系统的 MSISDN)。切卡后会变，需实时读。
function readActiveNumber() {
  try {
    var tm = context.getSystemService(android.content.Context.TELEPHONY_SERVICE);
    var n = tm.getLine1Number();
    if (n && String(n).trim()) return String(n).trim();
  } catch (e) {}
  try {
    var sm = context.getSystemService('telephony_subscription_service');
    var list = sm.getActiveSubscriptionInfoList();
    if (list) for (var i = 0; i < list.size(); i++) { var num = list.get(i).getNumber(); if (num && String(num).trim()) return String(num).trim(); }
  } catch (e2) {}
  return CONFIG.GCASH_NUMBER || null;  // 读不到才退回配置
}

// 点一个文本菜单项(STK 列表项本身常不可点，向上找可点父节点；找不到就滚动)
function clickStkItem(label, timeoutMs) {
  var deadline = Date.now() + (timeoutMs || 6000);
  while (Date.now() < deadline) {
    var el = text(label).findOne(800);
    if (el) {
      var node = el;
      while (node && !node.clickable()) node = node.parent();
      (node || el).click();
      return true;
    }
    scrollDown();          // CARD-13..16 在下方需要滚动
    sleep(500);
  }
  return false;
}

/**
 * 切到第 slot 槽(1..16)。返回 { ok, slot, iccid, prev, changed }。
 * 只有 ≥2 张卡时 ICCID 才会真的从 prev 变成新值；空槽会退回原卡(changed=false)。
 */
function switchCard(slot, settleMs) {
  var prev = readIccid();
  // 打开卡多宝主菜单
  try { app.startActivity({ packageName: 'com.android.stk', className: 'com.android.stk.StkLauncherActivity' }); }
  catch (e) { app.launch('com.android.stk'); }
  sleep(2000);

  if (!clickStkItem('多号切换', 6000)) throw new Error('卡多宝: 未找到「多号切换」(STK 菜单未就绪?)');
  sleep(1500);

  var target = 'CARD-' + slot;
  // 目标可能显示为 "CARD-n" 或 "*CARD-n"(当前在用)
  if (!clickStkItem(target, 6000) && !clickStkItem('*' + target, 2000)) {
    throw new Error('卡多宝: 未找到 ' + target);
  }

  // 等 SIM 重新加载并读新 ICCID
  var deadline = Date.now() + 30000;
  var now = prev;
  while (Date.now() < deadline) {
    sleep(2500);
    now = readIccid();
    if (now && now !== prev) break;
  }
  home();
  // 沉淀:ICCID 刚出现时新卡还没注册上网、smsRelayTick 也还没读到号/短信。
  // 扫卡连切时若不等,会漏读号码/短信 → 等沉淀时间再让上层切下一张。
  // 优先用后端下发的 settleMs(后台可调),读不到退回脚本内默认。
  sleep(Number(settleMs) || CONFIG.SIM_SWITCH_SETTLE_MS || 9000);
  return { ok: true, slot: slot, iccid: now, prev: prev, changed: !!(now && now !== prev) };
}

// 轮询后端下发的切卡命令并执行
function pollSwitchCommands() {
  if (!CONFIG.SIM_SWITCH_ENABLED) return;
  try {
    var data = getJson('/devices/sim-switch?device_code=' + encodeURIComponent(DEVICE_CODE));
    var cmd = data && data.command;
    if (!cmd) return;
    var ok = true, msg = 'ok', res = null;
    try { res = switchCard(cmd.slot, data.settle_ms); msg = res.changed ? 'switched, iccid=' + res.iccid : 'selected (iccid unchanged: 空槽或同卡)'; }
    catch (e) { ok = false; msg = String(e.message || e).slice(0, 200); }
    try {
      postJson('/devices/sim-switch/' + cmd.id + '/result', {
        success: ok, message: msg, slot: cmd.slot,
        iccid: res ? res.iccid : readIccid(), changed: res ? res.changed : false,
      });
    } catch (e2) {}
    log('[switch] slot ' + cmd.slot + ' → ' + (ok ? msg : 'FAILED ' + msg));
    // content://sms 的 _id 是全机递增，新卡短信 _id 更大，smsRelayTick 会自然拉到，无需重置游标。
  } catch (e) {
    log('[switch] poll failed: ' + e.message);
  }
}

// ── Main loop ─────────────────────────────────────────────────────────────────
var activeTaskId = null;

function mainLoop() {
  log('[agent] started — device_code=' + DEVICE_CODE + ' pkg=' + PKG);

  if (!MPIN || MPIN.length !== 6) {
    toast('WARNING: CONFIG.GPO_MPIN is not set or invalid — tasks will fail');
    log('[agent] WARNING: MPIN not configured');
  }

  if (CONFIG.SMS_RELAY_ENABLED) {
    try { runtime.requestPermissions(['android.permission.READ_SMS', 'android.permission.SEND_SMS', 'android.permission.RECEIVE_SMS', 'android.permission.READ_PHONE_STATE', 'android.permission.READ_PHONE_NUMBERS']); } catch (e) {}
    SIM_NUMBER = CONFIG.GCASH_NUMBER || detectSimNumber();
    log('[sms] SIM number = ' + (SIM_NUMBER || '(未知,请在 config.GCASH_NUMBER 手动填)'));
  }

  var lastHeartbeat = 0;
  var lastClaim     = 0;
  var lastSmsRelay  = 0;
  var lastSwitch    = 0;

  while (true) {
    var now = Date.now();

    if (now - lastHeartbeat >= CONFIG.HEARTBEAT_INTERVAL_MS) {
      sendHeartbeat(activeTaskId ? 'running' : 'idle');
      lastHeartbeat = Date.now();
    }

    // 短信中继：独立于任务运行(发短信走 SmsManager 后台，不占用 UI)
    if (now - lastSmsRelay >= CONFIG.SMS_POLL_INTERVAL_MS) {
      lastSmsRelay = Date.now();
      smsRelayTick();
    }

    // 切卡命令：仅在没有 payout 任务在跑时执行(切卡要占用 UI)
    if (!activeTaskId && CONFIG.SIM_SWITCH_ENABLED && now - lastSwitch >= CONFIG.SIM_SWITCH_POLL_MS) {
      lastSwitch = Date.now();
      pollSwitchCommands();
    }

    if (!activeTaskId && now - lastClaim >= CONFIG.CLAIM_INTERVAL_MS) {
      lastClaim = Date.now();
      try {
        var task = claimTask();
        if (task) {
          activeTaskId = task.id;
          try {
            handleTask(task);
          } finally {
            activeTaskId = null;
          }
        }
      } catch (e) {
        log('[agent] claim/handle error: ' + e.message);
        if (activeTaskId) {
          reportProgress(activeTaskId, 'manual', 'Agent exception: ' + e.message, {});
          activeTaskId = null;
        }
      }
    }

    sleep(500);
  }
}

mainLoop();
