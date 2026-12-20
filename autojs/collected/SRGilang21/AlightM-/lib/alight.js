/**
 * Alight Motion Premium — Core API
 * Reverse from RynAmPrem + production traffic
 */

const CFG = {
  key: 'AIza_REDACTED',
  idt: 'https://www.googleapis.com/identitytoolkit/v3/relyingparty',
  stk: 'https://securetoken.googleapis.com/v1/token',
  vfy: 'https://us-central1-alight-creative.cloudfunctions.net/verifyPurchase'
}

const ANDROID_HEADERS = {
  'content-type': 'application/json',
  'x-android-package': 'com.alightcreative.motion',
  'x-android-cert': 'ECA6BF91B8715A6F810ED0BBFC65B6CD578F52A8',
  'user-agent': 'dalvik/2.1.0 (linux; u; android 15; 23127pn0cc build/bp1a.250505.005)'
}

function randomIp() {
  return [
    Math.floor(Math.random() * 254) + 1,
    Math.floor(Math.random() * 256),
    Math.floor(Math.random() * 256),
    Math.floor(Math.random() * 254) + 1
  ].join('.')
}

function withIp(headers = {}) {
  const ip = randomIp()
  return {
    ...headers,
    'x-forwarded-for': ip,
    'x-real-ip': ip,
    'client-ip': ip,
    'x-client-ip': ip,
    'x-originating-ip': ip,
    'x-cluster-client-ip': ip
  }
}

async function postJson(url, body, headers = ANDROID_HEADERS) {
  const res = await fetch(url, {
    method: 'POST',
    headers: withIp(headers),
    body: JSON.stringify(body)
  })
  const data = await res.json().catch(() => ({}))
  if (!res.ok) {
    const msg = data?.error?.message || data?.message || JSON.stringify(data) || res.statusText
    throw new Error(msg)
  }
  return data
}

/** Kirim magic link ke email */
export async function sendLink(email) {
  if (!email || !email.includes('@')) throw new Error('Email tidak valid')

  // optional pre-check
  try {
    await postJson(`${CFG.idt}/createAuthUri?key=${CFG.key}`, {
      identifier: email,
      continueUri: 'http://localhost'
    })
  } catch (_) {}

  return postJson(`${CFG.idt}/getOobConfirmationCode?key=${CFG.key}`, {
    requestType: 6,
    email,
    androidInstallApp: true,
    canHandleCodeInApp: true,
    continueUrl: 'https://alightcreative.com?ui_sid=0366624874&ui_sd=0',
    iosBundleId: 'com.alightcreative.motion',
    androidPackageName: 'com.alightcreative.motion',
    androidMinimumVersion: '585',
    clientType: 'CLIENT_TYPE_ANDROID'
  })
}

/** Extract oobCode dari berbagai format link */
export function extractCode(raw) {
  if (!raw) return null
  let s = String(raw).replace(/&amp;/g, '&')
  try { s = decodeURIComponent(s) } catch {}

  try {
    const u = new URL(s)
    let c = u.searchParams.get('oobCode')
    if (!c) {
      const nested = u.searchParams.get('link') || u.searchParams.get('q') || u.searchParams.get('url')
      if (nested) {
        try { c = new URL(nested).searchParams.get('oobCode') } catch {}
      }
    }
    if (c) return c.replace(/[^a-zA-Z0-9_-]/g, '')
  } catch {}

  const m = s.match(/oobCode=([a-zA-Z0-9_-]+)/i)
  if (m) return m[1]

  const t = String(raw).trim()
  if (/^[a-zA-Z0-9_-]{10,}$/.test(t) && !t.includes('://')) return t
  return null
}

/** Login pakai magic link → idToken + uid */
export async function signIn(email, magicLink) {
  const oobCode = extractCode(magicLink)
  if (!oobCode) throw new Error('oobCode tidak ditemukan di link')

  const data = await postJson(`${CFG.idt}/emailLinkSignin?key=${CFG.key}`, {
    email,
    oobCode,
    clientType: 'CLIENT_TYPE_ANDROID'
  })

  return {
    idToken: data.idToken,
    refreshToken: data.refreshToken,
    uid: data.localId,
    isNewUser: !!data.isNewUser,
    email
  }
}

/** Claim premium setelah dapat idToken */
export async function claimPremium(idToken) {
  const orderId = 'neo-' + [...crypto.getRandomValues(new Uint8Array(6))]
    .map(b => b.toString(16).padStart(2, '0')).join('').slice(0, 12)

  const headers = {
    'content-type': 'application/json; charset=utf-8',
    'user-agent': 'okhttp/3.12.1',
    'accept-encoding': 'gzip',
    authorization: `Bearer ${idToken}`,
    'firebase-instance-id-token':
      'cSDnCyp3T-uwp07z3tL86T:APA91bFkmvvsHw5nnqa1SBFci-99DRsKClLiETdRrVcJjS5yBx1v_FbCb1d8WhBuea_zmwnYBktyTIzcRhN4b6uNOUur9wPc0gKXmJDoZic0LhNq5V2s0xI'
  }

  const data = await postJson(CFG.vfy, {
    data: {
      productId: 'am.full.sub.annual.19q4',
      token:
        'mmgaobamlahbbeccfplmbkbb.AO-J1OzqG0or_GJJIx-ms8GrTm-jaglCRfhQSRPUZKpl2YspYS-oN7_94uv8RC5vQbvd_Ios2pPDStZ2n7F0hLE3FiOU7HS3R6Fquulv5xLXFECSv4ctElw',
      skuType: 'subs',
      orderId
    }
  }, headers)

  return { orderId, raw: data }
}

/** Refresh idToken dari refreshToken */
export async function refresh(refreshToken) {
  const data = await postJson(`${CFG.stk}?key=${CFG.key}`, {
    grant_type: 'refresh_token',
    refresh_token: refreshToken
  }, { 'content-type': 'application/json' })

  return {
    idToken: data.id_token,
    refreshToken: data.refresh_token
  }
}

/** Full flow: signIn + claimPremium */
export async function activate(email, magicLink) {
  const auth = await signIn(email, magicLink)
  const premium = await claimPremium(auth.idToken)
  return {
    email: auth.email,
    uid: auth.uid,
    isNewUser: auth.isNewUser,
    idToken: auth.idToken,
    refreshToken: auth.refreshToken,
    orderId: premium.orderId
  }
}
