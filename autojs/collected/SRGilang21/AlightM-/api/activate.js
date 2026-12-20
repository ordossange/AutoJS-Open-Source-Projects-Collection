import { activate } from '../lib/alight.js'

export default async function handler(req, res) {
  res.setHeader('Access-Control-Allow-Origin', '*')
  res.setHeader('Access-Control-Allow-Methods', 'POST, OPTIONS')
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type')

  if (req.method === 'OPTIONS') return res.status(204).end()
  if (req.method !== 'POST') return res.status(405).json({ success: false, message: 'Method not allowed' })

  try {
    const { email, magicLink, link } = req.body || {}
    const em = String(email || '').trim()
    const rawLink = String(magicLink || link || '').trim()

    if (!em || !em.includes('@')) {
      return res.status(400).json({ success: false, message: 'Email tidak valid' })
    }
    if (!rawLink || rawLink.length < 10) {
      return res.status(400).json({ success: false, message: 'Magic link / oobCode wajib diisi' })
    }

    const result = await activate(em, rawLink)
    return res.json({
      success: true,
      email: result.email,
      uid: result.uid,
      orderId: result.orderId,
      isNewUser: result.isNewUser,
      idToken: result.idToken,
      refreshToken: result.refreshToken
    })
  } catch (err) {
    return res.status(400).json({ success: false, message: err.message || 'Aktivasi gagal' })
  }
}
