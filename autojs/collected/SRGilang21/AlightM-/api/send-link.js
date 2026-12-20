import { sendLink } from '../lib/alight.js'

export default async function handler(req, res) {
  res.setHeader('Access-Control-Allow-Origin', '*')
  res.setHeader('Access-Control-Allow-Methods', 'POST, OPTIONS')
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type')

  if (req.method === 'OPTIONS') return res.status(204).end()
  if (req.method !== 'POST') return res.status(405).json({ success: false, message: 'Method not allowed' })

  try {
    const { email } = req.body || {}
    if (!email || !String(email).includes('@')) {
      return res.status(400).json({ success: false, message: 'Email tidak valid' })
    }

    await sendLink(String(email).trim())
    return res.json({
      success: true,
      email: String(email).trim(),
      message: 'Link verifikasi terkirim. Cek inbox / spam.'
    })
  } catch (err) {
    return res.status(400).json({ success: false, message: err.message || 'Gagal kirim link' })
  }
}
