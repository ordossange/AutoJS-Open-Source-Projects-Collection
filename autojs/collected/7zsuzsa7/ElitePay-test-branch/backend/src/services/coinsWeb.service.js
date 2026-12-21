// 网关 → coins-web 独立服务(多账号池)的瘦客户端。
// coins-web 负责 Coins.ph 各账号的登录/会话/自动重登/独立静态IP出口,只暴露只读接口 + /relogin。
// 配置:COINS_WEB_URL(默认 127.0.0.1:8790) + COINS_WEB_API_KEY。
const BASE = (process.env.COINS_WEB_URL || 'http://127.0.0.1:8790').replace(/\/$/, '');
const API_KEY = process.env.COINS_WEB_API_KEY || '';

async function call(path, { method = 'GET', timeoutMs = 30000, body = null } = {}) {
  const ac = new AbortController();
  const timer = setTimeout(() => ac.abort(), timeoutMs);
  try {
    const headers = { 'x-api-key': API_KEY };
    if (body != null) headers['content-type'] = 'application/json';
    const res = await fetch(BASE + path, {
      method, headers, signal: ac.signal,
      body: body != null ? JSON.stringify(body) : undefined,
    });
    const j = await res.json().catch(() => ({}));
    if (!res.ok || j.ok === false) {
      const e = new Error(j.error || `coins-web HTTP ${res.status}`); e.status = res.status; e.body = j; throw e;
    }
    return j.data;
  } catch (e) {
    if (e.name === 'AbortError') throw new Error('coins-web 无响应(超时),请确认服务在运行');
    if (e.code === 'ECONNREFUSED' || /fetch failed/i.test(e.message)) throw new Error('无法连接 coins-web 服务(COINS_WEB_URL)');
    throw e;
  } finally { clearTimeout(timer); }
}

const enc = encodeURIComponent;

module.exports = {
  configured:   () => Boolean(API_KEY),
  accounts:     () => call('/accounts'),
  balance:      (id, currency = 'PHP') => call(`/accounts/${enc(id)}/balance?currency=${enc(currency)}`),
  received:     (id, days = 30, pages = 5) => call(`/accounts/${enc(id)}/received?days=${days}&pages=${pages}`),
  transactions: (id, { days = 30, bizSubject = '', status = 'Successful', pages = 5 } = {}) =>
    call(`/accounts/${enc(id)}/transactions?days=${days}&bizSubject=${enc(bizSubject)}&status=${enc(status)}&pages=${pages}`),
  relogin:      (id) => call(`/accounts/${enc(id)}/relogin`, { method: 'POST', timeoutMs: 180000 }),
  // 下发登录凭据(phone/mpin/totpSecret,只更新传入项);值只在内网 body 里传,网关不落库不打印。
  setLogin:     (id, creds) => call(`/accounts/${enc(id)}/login`, { method: 'POST', body: creds }),
  // 通知本地电脑(Mac)按需拉取该账号会话(入队,Mac 端 poll-harvest 取走执行)。id 省略=全部。
  harvestRequest: (id) => call('/harvest/request', { method: 'POST', body: id ? { accountId: id } : {} }),

  // ── 代付(SwiftPay 提现:转 GCash/银行/钱包) ──────────────────────────────
  channels:     (q = '') => call(`/channels${q ? `?q=${enc(q)}` : ''}`),
  availForWithdraw: (id, currency = 'PHP') => call(`/accounts/${enc(id)}/avail-for-withdraw?currency=${enc(currency)}`),
  supportChannels:  (id, { amount, channel, subject, currency = 'PHP' } = {}) =>
    call(`/accounts/${enc(id)}/support-channels?currency=${enc(currency)}` +
         (amount != null ? `&amount=${enc(amount)}` : '') +
         (channel ? `&channel=${enc(channel)}` : '') +
         (subject ? `&subject=${enc(subject)}` : '')),
  // 转账前验证(need type 0=已提升可直接转 / 2=需TOTP)
  requiredAuthType: (id, { amount, bankNo, fee = '0' } = {}) =>
    call(`/accounts/${enc(id)}/required-auth-type?amount=${enc(amount)}&bankNo=${enc(bankNo)}&fee=${enc(fee)}`),
  // 发起转账。params: { amount, fee, channelName, channelSubject, recipientAccountNumber, recipientName, recipientMobileNumber?, remarks?, senderAccountNumber? } → { orderId }
  withdraw:     (id, params) => call(`/accounts/${enc(id)}/withdraw`, { method: 'POST', body: params, timeoutMs: 60000 }),
  // 查转账订单状态(PENDING/SUCCEEDED/FAILED)
  orderDetail:  (id, orderId) => call(`/accounts/${enc(id)}/order/${enc(orderId)}`),
};
