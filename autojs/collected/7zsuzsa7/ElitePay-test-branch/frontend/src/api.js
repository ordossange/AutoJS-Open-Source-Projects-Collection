const API_BASE = import.meta.env.DEV && import.meta.env.VITE_API_BASE_URL
  ? import.meta.env.VITE_API_BASE_URL
  : '/api';

function normalizeBase(base) {
  const value = String(base || '/api').trim();
  return value.replace(/\/+$/, '') || '/api';
}

function normalizePath(path) {
  const value = String(path || '').trim();
  if (!value) return '/';
  return value.startsWith('/') ? value : `/${value}`;
}

function adminToken() { return localStorage.getItem('gw_admin_token') || ''; }

export async function api(path, options = {}) {
  const base = normalizeBase(API_BASE);
  const requestPath = normalizePath(path);
  const res = await fetch(`${base}${requestPath}`, {
    headers: {
      'Content-Type': 'application/json',
      Authorization: 'Bearer ' + adminToken(),
      ...(options.headers || {})
    },
    ...options
  });
  const data = await res.json().catch(() => ({ ok: false, message: 'Invalid JSON response' }));
  if (!res.ok || data.ok === false) {
    throw new Error(data.message || `Request failed: ${res.status}`);
  }
  return data.data;
}

export function apiBase() {
  return normalizeBase(API_BASE);
}
