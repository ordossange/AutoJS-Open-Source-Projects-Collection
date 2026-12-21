require('dotenv').config();
process.env.DB_NAME = 'gpo_ui_review';
const crypto = require('crypto');
const db = require('./src/config/db');

// 造一批处于不同步骤的订单,每个一个 token,用来逐屏看真实页面。
const AMOUNT = 1000;
async function merchant(code, feeMode = 'both') {
  await db.execute(`INSERT INTO gateway_merchants (merchant_code,merchant_name,status,currency,api_key,api_secret,payout_enabled,deposit_fee_rate,deposit_fee_mode)
    VALUES (?,?,'active','PHP',?,?,1,0.02,?) ON DUPLICATE KEY UPDATE deposit_fee_mode=VALUES(deposit_fee_mode)`,
    [code, code, 'k_'+crypto.randomBytes(8).toString('hex'), crypto.randomBytes(16).toString('hex'), feeMode]);
  const [[m]] = await db.execute(`SELECT id FROM gateway_merchants WHERE merchant_code=?`, [code]);
  return m.id;
}
async function order(mid, label, { status='created', mobile=null, feeMode=null, expiredMin=5, credited=null, env='live', returnUrl=null } = {}) {
  const no = 'GPD'+crypto.randomBytes(5).toString('hex').toUpperCase();
  const tok = label;
  const [o] = await db.execute(
    `INSERT INTO gateway_deposit_orders (order_no,merchant_id,merchant_order_no,amount,currency,status,customer_mobile,
       fee_mode,session_token,expired_at,credited_amount,environment,return_url,created_at,updated_at)
     VALUES (?,?,?,?,'PHP',?,?,?,?, DATE_ADD(NOW(), INTERVAL ? MINUTE), ?, ?, ?, NOW(), NOW())`,
    [no, mid, 'TEST-ORDER-'+label.toUpperCase(), AMOUNT, status, mobile, feeMode, tok, expiredMin, credited, env, returnUrl]);
  return o.insertId;
}
async function attempt(orderId, { status='cashout_submitted', orderNo='GPO-UI-1', submittedMinAgo=0, failCode=null } = {}) {
  await db.execute(
    `INSERT INTO gateway_deposit_attempts (deposit_order_id,attempt_no,fee_mode,customer_mobile,cashout_amount,
       cashout_fee_rate,cashout_fee,customer_pay_amount,credited_amount,merchant_fee,settle_amount,
       status,cashout_order_no,submitted_at,failure_code,created_at,updated_at)
     VALUES (?,1,'full_credit','09171234567',1000,0.02,20,1020,1020,20.4,999.6,?,?,DATE_SUB(NOW(), INTERVAL ? MINUTE),?,NOW(),NOW())`,
    [orderId, status, orderNo, submittedMinAgo, failCode]);
}
(async () => {
  const both = await merchant('UIBOTH', 'both');
  const onlyA = await merchant('UIONLYA', 'full_credit');

  await order(both, 'p-mobile');                                            // ① 输手机号
  await order(both, 'p-choose', { mobile: '09171234567' });                 // ② 选方案(两个)
  await order(onlyA, 'p-choose1', { mobile: '09171234567' });               // ②b 只有一个方案
  const w = await order(both, 'p-waiting', { status:'waiting_sms', mobile:'09171234567', feeMode:'full_credit' });
  await attempt(w);                                                          // ③ 等短信
  const c = await order(both, 'p-confirming', { status:'confirming', mobile:'09171234567', feeMode:'full_credit', expiredMin:-1 });
  await attempt(c, { status:'confirming' });                                 // ④ 已提交待确认
  const cr = await order(both, 'p-cancelrev', { status:'manual', mobile:'09171234567', feeMode:'full_credit', expiredMin:-1 });
  await attempt(cr, { status:'cashout_submitted', failCode:'CANCEL_AFTER_SUBMIT' });   // ⑤ 取消复核(窗口内)
  const cr2 = await order(both, 'p-cancelrev-late', { status:'manual', mobile:'09171234567', feeMode:'full_credit', expiredMin:-1 });
  await attempt(cr2, { status:'cashout_submitted', failCode:'CANCEL_AFTER_SUBMIT', submittedMinAgo: 120 }); // ⑤b 窗口已过
  await order(both, 'p-success', { status:'success', mobile:'09171234567', feeMode:'full_credit', credited:1020, returnUrl:'https://merchant.example/return' });
  await order(both, 'p-failed',  { status:'failed',  mobile:'09171234567', feeMode:'full_credit' });
  await order(both, 'p-expired', { status:'expired', mobile:'09171234567', feeMode:'full_credit' });
  await order(both, 'p-cancelled',{ status:'cancelled', mobile:'09171234567', feeMode:'full_credit' });
  await order(both, 'p-sandbox', { mobile:'09171234567', env:'sandbox' });
  console.log('seeded');
  await db.end();
})().catch(e => { console.error(e); process.exit(1); });
