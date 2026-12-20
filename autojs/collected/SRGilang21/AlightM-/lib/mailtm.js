/**
 * mail.tm helper — temp email untuk mode auto
 */

const BASE = 'https://api.mail.tm'

async function getJson(url, opts = {}) {
  const res = await fetch(url, opts)
  const data = await res.json().catch(() => ({}))
  if (!res.ok) throw new Error(data?.message || data?.detail || `mail.tm ${res.status}`)
  return data
}

/** Buat akun temp mail baru */
export async function createAccount() {
  const domains = await getJson(`${BASE}/domains?page=1`)
  const list = domains['hydra:member'] || domains
  if (!list?.length) throw new Error('Tidak ada domain mail.tm')

  const domain = list[0].domain
  const address = `${Math.random().toString(36).slice(2, 10)}${Date.now().toString(36).slice(-4)}@${domain}`
  const password = Math.random().toString(36).slice(2) + 'Aa1!'

  await getJson(`${BASE}/accounts`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ address, password })
  })

  const tokenRes = await getJson(`${BASE}/token`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ address, password })
  })

  return { email: address, token: tokenRes.token }
}

/** Poll inbox sampai ketemu magic link */
export async function waitForLink(token, timeoutMs = 90000, intervalMs = 3000) {
  const start = Date.now()
  const headers = { Authorization: `Bearer ${token}` }

  while (Date.now() - start < timeoutMs) {
    const msgs = await getJson(`${BASE}/messages`, { headers })
    const list = msgs['hydra:member'] || []

    for (const m of list) {
      const full = await getJson(`${BASE}/messages/${m.id}`, { headers })
      const text = `${full.subject || ''} ${full.text || ''} ${full.html || ''}`

      // cari oobCode / link firebase / alight
      const patterns = [
        /https?:\/\/[^\s"'<>]*oobCode=[a-zA-Z0-9_-]+[^\s"'<>]*/gi,
        /https?:\/\/alight-creative\.firebaseapp\.com[^\s"'<>]*/gi,
        /https?:\/\/[^\s"'<>]*alightcreative[^\s"'<>]*/gi
      ]

      for (const re of patterns) {
        const match = text.match(re)
        if (match?.[0]) return match[0]
      }

      // fallback: kode mentah panjang
      const code = text.match(/\b([a-zA-Z0-9_-]{20,})\b/)
      if (code) return code[1]
    }

    await new Promise(r => setTimeout(r, intervalMs))
  }
  return null
}
