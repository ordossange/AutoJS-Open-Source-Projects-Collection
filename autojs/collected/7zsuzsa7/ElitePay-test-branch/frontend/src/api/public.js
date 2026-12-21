const BASE = (import.meta.env.DEV && import.meta.env.VITE_API_BASE_URL)
  ? import.meta.env.VITE_API_BASE_URL.replace(/\/$/, '')
  : '/api';

async function req(path, options = {}) {
  const res = await fetch(BASE + path, {
    headers: { 'Content-Type': 'application/json', ...(options.headers || {}) },
    ...options
  });
  const data = await res.json().catch(() => ({ ok: false, message: 'Invalid JSON' }));
  if (!res.ok || data.ok === false) throw new Error(data.message || `HTTP ${res.status}`);
  return data.data;
}

export const publicApi = {
  apiDocLatest: () => req('/public/api-docs/latest'),
  apiDocBySlug: (slug) => req(`/public/api-docs/${encodeURIComponent(slug)}`),
};
