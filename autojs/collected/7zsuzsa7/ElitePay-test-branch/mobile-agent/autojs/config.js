/* PayGPO Gateway — AutoX.js agent configuration */

var CONFIG = {
  // ── Server ──────────────────────────────────────────────────────────────────
  GATEWAY_BASE_URL: 'http://YOUR_SERVER_IP:3900/api',

  // ── Device identity ──────────────────────────────────────────────────────────
  DEVICE_CODE: '',        // leave empty to auto-detect from device.serial
  CLOUD_PHONE_ID: '',     // optional: GeeLark cloud_phone_id for record matching
  DEVICE_NAME: '',        // leave empty to auto-detect from device.brand + model

  // ── App ──────────────────────────────────────────────────────────────────────
  GPO_PACKAGE: 'com.vj.gcashperaoutlet',   // GCash Pera Outlet Plus package name
  GPO_MPIN:    '',                          // 6-digit MPIN for this device's account
  APP_TYPE:    'gpo',

  // ── GCash 短信中继(收 GCash 短信 → 上报；拉待发回复 → 发短信) ──────────────
  SMS_RELAY_ENABLED: true,
  // 本机 GCash/SIM 号码。用作号码列表的 key、闭环记账绑定 GPO 账号的依据。
  // 留空时脚本会尝试从系统自动识别 SIM 号码(getLine1Number/SubscriptionManager)；
  // 但菲律宾运营商常读不到 → 读不到就必须在这里手填，否则号码列表不显示、GPO 记账无法定位账号。
  GCASH_NUMBER: '',
  SMS_POLL_INTERVAL_MS: 5000,     // 读新短信 + 拉待发回复的间隔

  // ── 卡多宝切卡(STK「多号切换」自动化) ──────────────────────────────────────
  SIM_SWITCH_ENABLED: true,       // 允许后端下发切卡命令并自动执行
  SIM_SWITCH_POLL_MS: 6000,       // 轮询后端切卡命令的间隔
  // 切卡后沉淀时间:读到新卡 ICCID 后再等这么久,让卡注册上网 + 短信中继(每5s)读到号码/短信,
  // 再切下一张。扫卡连切时这个值太小会漏读号/漏短信,调大即可(建议 8000~12000)。
  SIM_SWITCH_SETTLE_MS: 9000,

  // ── Timing (ms) ─────────────────────────────────────────────────────────────
  HEARTBEAT_INTERVAL_MS: 10000,
  CLAIM_INTERVAL_MS:     5000,
  APP_LAUNCH_WAIT_MS:    5000,   // wait after launching app before interacting
  STEP_WAIT_MS:          1500,   // wait between each UI interaction step
  CONFIRM_WAIT_MS:       8000,   // wait after final confirm for result screen

  // ── Behaviour ────────────────────────────────────────────────────────────────
  MAX_TASK_RETRIES:  2,
  SCREENSHOT_STAGE: 'result',

  AGENT_VERSION: '0.2.0',
};
