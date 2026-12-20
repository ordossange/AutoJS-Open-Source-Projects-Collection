import { refresh, claimPremium } from '../lib/alight.js'

export default async function handler(req, res) {
  res.setHeader('Access-Control-Allow-Origin', '*')
  res.setHeader('Access-Control-Allow-Methods', 'POST, OPTIONS')
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type')

  if (req.method === 'OPTIONS') return res.status(204).end()
  if (req.method !== 'POST') return res.status(405).json({ success: false, message: 'Method not allowed' })

  try {
    const { refreshToken, claim } = req.body || {}
    if (!refreshToken) {
      return res.status(400).json({ success: false, message: 'refreshToken wajib' })
    }

    const tokens = await refresh(refreshToken)
    let premium = null
    if (claim) {
      premium = await claimPremium(tokens.idToken)
    }

    return res.json({
      success: true,
      idToken: tokens.idToken,
      refreshToken: tokens.refreshToken,
      orderId: premium?.orderId || null
    })
  } catch (err) {
    return res.status(400).json({ success: false, message: err.message || 'Refresh gagal' })
  }
}
