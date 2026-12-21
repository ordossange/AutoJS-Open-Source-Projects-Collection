const DEFAULT_TIMEOUT_MS = 30000;

function getConfig() {
  const baseUrl = String(process.env.BIT_CLOUD_API_BASE || '').trim().replace(/\/+$/, '');
  const apiKey = String(process.env.BIT_CLOUD_API_KEY || '').trim();
  if (!baseUrl) {
    const err = new Error('BIT_CLOUD_API_BASE is not configured');
    err.status = 500;
    throw err;
  }
  return { baseUrl, apiKey };
}

function buildUrl(path, query = null) {
  const { baseUrl } = getConfig();
  const url = new URL(`${baseUrl}${path.startsWith('/') ? path : `/${path}`}`);
  if (query && typeof query === 'object') {
    for (const [key, value] of Object.entries(query)) {
      if (value !== undefined && value !== null && value !== '') url.searchParams.set(key, value);
    }
  }
  return url;
}

async function request(path, options = {}) {
  const { apiKey } = getConfig();
  const controller = new AbortController();
  const timer = setTimeout(() => controller.abort(), options.timeout || DEFAULT_TIMEOUT_MS);

  const headers = {
    Accept: 'application/json',
    ...(options.headers || {})
  };

  if (apiKey) {
    headers.Authorization = `Bearer ${apiKey}`;
    headers['X-API-Key'] = apiKey;
  }

  let body = options.body;
  if (body && !(body instanceof FormData) && typeof body === 'object') {
    headers['Content-Type'] = 'application/json';
    body = JSON.stringify(body);
  }

  try {
    const response = await fetch(buildUrl(path, options.query), {
      method: options.method || 'GET',
      headers,
      body,
      signal: controller.signal
    });

    const contentType = response.headers.get('content-type') || '';
    const data = contentType.includes('application/json')
      ? await response.json()
      : await response.text();

    if (!response.ok) {
      const err = new Error(typeof data === 'object' ? data.message || data.error || 'Bit Cloud API request failed' : data);
      err.status = response.status;
      err.data = data;
      throw err;
    }

    return data;
  } finally {
    clearTimeout(timer);
  }
}

function listDevices(query) {
  return request('/devices', { query });
}

function startDevice(id, payload = {}) {
  return request(`/devices/${encodeURIComponent(id)}/start`, { method: 'POST', body: payload });
}

function stopDevice(id, payload = {}) {
  return request(`/devices/${encodeURIComponent(id)}/stop`, { method: 'POST', body: payload });
}

function screenshotDevice(id, payload = {}) {
  return request(`/devices/${encodeURIComponent(id)}/screenshot`, { method: 'POST', body: payload });
}

function adbDevice(id, payload = {}) {
  return request(`/devices/${encodeURIComponent(id)}/adb`, { method: 'POST', body: payload });
}

async function installApk(id, payload = {}, file = null) {
  if (!file) {
    return request(`/devices/${encodeURIComponent(id)}/install-apk`, { method: 'POST', body: payload });
  }

  const form = new FormData();
  form.append('file', new Blob([file.buffer], { type: file.mimetype || 'application/octet-stream' }), file.originalname || 'app.apk');
  for (const [key, value] of Object.entries(payload || {})) {
    if (value !== undefined && value !== null) form.append(key, String(value));
  }

  return request(`/devices/${encodeURIComponent(id)}/install-apk`, { method: 'POST', body: form });
}

module.exports = {
  listDevices,
  startDevice,
  stopDevice,
  screenshotDevice,
  installApk,
  adbDevice
};
