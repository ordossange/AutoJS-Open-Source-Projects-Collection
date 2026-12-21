const BASE = (import.meta.env.DEV && import.meta.env.VITE_API_BASE_URL)
  ? import.meta.env.VITE_API_BASE_URL.replace(/\/$/, '')
  : '/api';

const FILE_BASE = BASE.replace(/\/api$/, '');

export function resolveFileUrl(path) {
  if (!path) return '';
  if (path.startsWith('http')) return path;
  return FILE_BASE + path;
}

function token() { return localStorage.getItem('gw_merchant_token') || ''; }

async function req(path, options = {}) {
  const { headers: extraHeaders, ...restOptions } = options;
  const isFormData = typeof FormData !== 'undefined' && options.body instanceof FormData;
  const url = BASE + path;
  const res = await fetch(url, {
    ...restOptions,
    headers: {
      ...(isFormData ? {} : { 'Content-Type': 'application/json' }),
      Authorization: 'Bearer ' + token(),
      ...(extraHeaders || {})
    },
  });
  let data;
  try {
    data = await res.json();
  } catch {
    const text = await res.text().catch(() => '');
    console.error('[merchant API] Non-JSON response', options.method || 'GET', url, res.status, text.slice(0, 300));
    throw new Error(`[${options.method || 'GET'} ${path}] HTTP ${res.status}: server returned non-JSON response`);
  }
  if (!res.ok || data.ok === false) throw new Error(data.message || `HTTP ${res.status}`);
  return data.data;
}

export const merchantApi = {
  login:          (b) => req('/merchant/auth/login',           { method: 'POST', body: JSON.stringify(b) }),
  twoFASetup:     (setupToken) => req('/merchant/auth/2fa/setup',   { method: 'POST', body: JSON.stringify({ setup_token: setupToken }) }),
  twoFAConfirm:   (confirmToken, totpCode) => req('/merchant/auth/2fa/confirm', { method: 'POST', body: JSON.stringify({ confirm_token: confirmToken, totp_code: totpCode }) }),
  me:             ()  => req('/merchant/auth/me'),
  logout:         ()  => req('/merchant/auth/logout',          { method: 'POST', body: '{}' }),
  changePassword: (b) => req('/merchant/auth/change-password', { method: 'POST', body: JSON.stringify(b) }),
  updateSettings: (b) => req('/merchant/auth/settings',        { method: 'PATCH', body: JSON.stringify(b) }),
  getReconSettings:    ()  => req('/merchant/recon-settings'),
  updateReconSettings: (b) => req('/merchant/recon-settings', { method: 'PUT', body: JSON.stringify(b) }),
  users:          ()  => req('/merchant/users'),
  createUser:     (b) => req('/merchant/users', { method: 'POST', body: JSON.stringify(b) }),
  updateUser:     (id, b) => req(`/merchant/users/${id}`, { method: 'PATCH', body: JSON.stringify(b) }),
  setUserStatus:  (id, status) => req(`/merchant/users/${id}/status`, { method: 'PATCH', body: JSON.stringify({ status }) }),
  resetUserPassword: (id, newPassword) => req(`/merchant/users/${id}/reset-password`, { method: 'POST', body: JSON.stringify({ new_password: newPassword }) }),

  topups:       (q)   => req('/merchant/topups?' + new URLSearchParams(q)),
  getTopup:     (id)  => req(`/merchant/topups/${id}`),
  getTopupMeta: ()    => req('/merchant/topups/meta'),
  createTopup:  (b)   => req('/merchant/topups',       { method: 'POST', body: JSON.stringify(b) }),
  submitPaid:   (id, b) => req(`/merchant/topups/${id}/paid`, { method: 'POST', body: JSON.stringify(b || {}) }),
  uploadTopupItemReceipt: (itemId, formData) => req(`/merchant/topups/items/${itemId}/receipt`, {
    method: 'POST',
    body: formData,
  }),
  markTopupItemPaid: (itemId, b) => req(`/merchant/topups/items/${itemId}/paid`, {
    method: 'POST',
    body: JSON.stringify(b || {})
  }),

  balanceLogs: (q = {}) => req('/merchant/balance-logs?' + new URLSearchParams(q)),

  orders:    (q)  => req('/merchant/payment-orders?' + new URLSearchParams(q)),
  getOrder:  (id) => req(`/merchant/payment-orders/${id}`),

  depositOrders:      (q)  => req('/merchant/deposit-orders?' + new URLSearchParams(q)),
  depositOrderDetail: (id) => req('/merchant/deposit-orders/' + id),

  payoutTasks:    (q)      => req('/merchant/payout-tasks?' + new URLSearchParams(q)),
  getPayoutTask:  (taskNo) => req(`/merchant/payout-tasks/${taskNo}`),
};
