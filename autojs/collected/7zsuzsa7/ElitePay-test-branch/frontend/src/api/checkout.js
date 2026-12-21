// Public, unauthenticated checkout API wrapper.
// All requests are driven by a session token in the URL (/p/:token).
// Base path: /api/public/pay
//
// Response envelope from the backend is always { ok, data?, message? }.
// On DEV we allow an override base via VITE_API_BASE_URL; otherwise we use
// the same-origin '/api' prefix (Vite dev server proxies '/api').

const API_ROOT = (import.meta.env.DEV && import.meta.env.VITE_API_BASE_URL)
  ? String(import.meta.env.VITE_API_BASE_URL).replace(/\/+$/, '')
  : '/api';

const BASE = `${API_ROOT}/public/pay`;
const PREVIEW_PREFIX = 'preview-';

function previewSession(step = 'mobile') {
  const isChooseA = step === 'choose-a';
  const isChooseB = step === 'choose-b';
  const normalizedStep = isChooseA || isChooseB ? 'choose' : step;
  const base = {
    merchant: 'Lpaytest',
    reference: 'TEST-ORDER-1001',
    amount: '1000.00',
    currency: 'PHP',
    environment: 'live',
    status: 'pending',
    step: normalizedStep,
    review_seconds_left: null,
    customer_mobile: null,
    fee_mode_config: {
      offer: isChooseA ? 'full_credit' : (isChooseB ? 'fit_balance' : 'both'),
      default: 'full_credit',
    },
    // 这些数必须和真实 API 一模一样,否则预览就是在骗人。
    // 真实 quote(1000 元订单 / 2%):
    //   full_credit  本金 1000  手续费 20     实付 1020  上分 1020
    //   fit_balance  本金 980.39 手续费 19.61 实付 1000  上分 1000
    // 注意 pay 和 get 在两种模式下都**相等**(付多少就上分多少);
    // 原来这里 get 填的是本金,和 API 的 get(上分金额)不是一回事 ——
    // 结果金额明细在预览里加得起来、在生产上却是两行同一个数。
    quote: {
      full_credit: {
        principal: '1000.00',
        pay: '1020.00',
        get: '1020.00',
        cashout_fee: '20.00',
        available: true,
      },
      fit_balance: {
        principal: '980.39',
        pay: '1000.00',
        get: '1000.00',
        cashout_fee: '19.61',
        available: true,
      },
    },
    receipt_ref: '2607-245E-CDEA-614F',
    credited_amount: null,
    fee_mode: null,
    seconds_left: 300,
    return_url: null,
  };

  if (normalizedStep === 'choose') return { ...base, customer_mobile: '09171234567' };
  if (step === 'waiting') return { ...base, customer_mobile: '09171234567', fee_mode: 'full_credit', status: 'processing' };
  if (step === 'confirming') return { ...base, customer_mobile: '09171234567', fee_mode: 'full_credit', status: 'confirming', seconds_left: null };
  if (step === 'cancel_review') return { ...base, customer_mobile: '09171234567', fee_mode: 'full_credit', status: 'cancel_review', review_seconds_left: 240, seconds_left: null };
  if (step === 'success') return { ...base, step: 'result', status: 'success', credited_amount: '1000.00', return_url: 'https://merchant.example/return' };
  if (step === 'failed') return { ...base, step: 'result', status: 'failed', fee_mode: 'full_credit' };
  if (step === 'cancelled') return { ...base, step: 'result', status: 'cancelled', fee_mode: 'full_credit' };
  return base;
}

function previewStepFromPath(path) {
  const token = decodeURIComponent(String(path || '').split('/').filter(Boolean)[0] || '');
  return import.meta.env.DEV && token.startsWith(PREVIEW_PREFIX)
    ? token.slice(PREVIEW_PREFIX.length) || 'mobile'
    : null;
}

// A friendly, non-technical fallback the customer can safely see.
const GENERIC_ERROR = 'Something went wrong. Please try again.';

/**
 * Perform a request and unwrap the { ok, data, message } envelope.
 * Throws an Error whose message is safe to display to the customer.
 * The thrown Error also carries `.payload` (the raw body when available) and
 * `.status` (the HTTP status), so callers can branch on a structured
 * { ok:false, message } response — 404 (link gone) needs a different page
 * from a 5xx/offline blip.
 */
async function request(path, { method = 'GET', body } = {}) {
  const previewStep = previewStepFromPath(path);
  if (previewStep) {
    if (method === 'GET') return previewSession(previewStep);
    if (path.endsWith('/mobile')) return { mobile: body?.mobile || '+639171234567' };
    if (path.endsWith('/start')) return { status: 'waiting_sms', seconds_left: 300 };
    if (path.endsWith('/cancel')) return { status: 'cancelled', step: 'result' };
    if (path.endsWith('/sandbox-pay')) return previewSession(body?.result === 'failed' ? 'failed' : 'success');
  }

  let res;
  try {
    res = await fetch(`${BASE}${path}`, {
      method,
      headers: { 'Content-Type': 'application/json' },
      body: body === undefined ? undefined : JSON.stringify(body),
    });
  } catch {
    // Network/DNS/offline error — never leak internals.
    const err = new Error(GENERIC_ERROR);
    err.network = true;
    throw err;
  }

  const data = await res.json().catch(() => null);

  if (!data || typeof data !== 'object') {
    throw new Error(GENERIC_ERROR);
  }

  if (res.ok && data.ok !== false) {
    return data.data;
  }

  // Structured failure: surface the server's friendly message if present.
  const err = new Error(data.message || GENERIC_ERROR);
  err.payload = data;
  // 状态码要带出去:404(链接不存在/已作废)和 5xx/断网是两回事,
  // 前者重试一万次也不会好,页面不该给"再试一次"。
  err.status = res.status;
  throw err;
}

function tokenPath(token, suffix = '') {
  return `/${encodeURIComponent(token)}${suffix}`;
}

export const checkoutApi = {
  /** Fetch the full checkout session state (drives the whole UI via data.step). */
  get: (token) => request(tokenPath(token)),

  /** Submit / confirm the customer's GCash mobile number. */
  setMobile: (token, mobile) =>
    request(tokenPath(token, '/mobile'), { method: 'POST', body: { mobile } }),

  /** Start the payment with the chosen fee mode ('full_credit' | 'fit_balance'). */
  start: (token, feeMode) =>
    request(tokenPath(token, '/start'), { method: 'POST', body: { fee_mode: feeMode } }),

  /** Lightweight poll for the waiting -> result transition. */
  status: (token) => request(tokenPath(token, '/status')),

  /** Cancel while waiting for the SMS confirmation. */
  cancel: (token) => request(tokenPath(token, '/cancel'), { method: 'POST' }),

  // Sandbox orders only: simulate the customer paying (or failing to pay).
  sandboxPay: (token, result) =>
    request(tokenPath(token, '/sandbox-pay'), { method: 'POST', body: { result } }),

};

export { GENERIC_ERROR };
export default checkoutApi;
