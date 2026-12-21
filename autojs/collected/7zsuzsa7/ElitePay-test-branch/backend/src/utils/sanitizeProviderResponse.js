const SENSITIVE_KEY_RE = /(token|secret|apiKey|api_key|accessKey|access_key|privateKey|private_key|bearer|(^|[_-])key($|[_-]))/i;

function shouldMaskKey(key, parentKey) {
  const k = String(key || '');
  const p = String(parentKey || '');
  if (SENSITIVE_KEY_RE.test(k)) return true;
  if (/^password$/i.test(k) && /proxy/i.test(p)) return true;
  if (/^proxyPassword$/i.test(k)) return true;
  return false;
}

function sanitizeProviderResponse(value, parentKey = '') {
  if (Array.isArray(value)) {
    return value.map(item => sanitizeProviderResponse(item, parentKey));
  }
  if (!value || typeof value !== 'object') return value;

  const out = {};
  for (const [key, child] of Object.entries(value)) {
    if (shouldMaskKey(key, parentKey)) {
      out[key] = '***';
    } else {
      out[key] = sanitizeProviderResponse(child, key);
    }
  }
  return out;
}

module.exports = sanitizeProviderResponse;
