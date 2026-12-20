import { sendLink, activate } from '../lib/alight.js'
import { createAccount, waitForLink } from '../lib/mailtm.js'

export default async function handler(req, res) {
  res.setHeader('Access-Control-Allow-Origin', '*')
  res.setHeader('Access-Control-Allow-Methods', 'POST, OPTIONS')
  res.setHeader('Access-Control-Allow-Headers', 'Content-Type')

  if (req.method === 'OPTIONS') return res.status(204).end()
  if (req.method !== 'POST') return res.status(405).json({ success: false, message: 'Method not allowed' })

  const log = []
  const add = (step, message) => log.push({ step, message, at: new Date().toISOString() })

  try {
    add('init', 'membuat email sementara...')
    const { email, token } = await createAccount()
    add('email', `email: ${email}`)

    add('send', 'mengirim magic link...')
    await sendLink(email)
    add('send', 'link terkirim')

    add('wait', 'menunggu link masuk (maks 90 detik)...')
    const magicLink = await waitForLink(token, 90000, 3000)
    if (!magicLink) throw new Error('Link tidak muncul dalam batas waktu')

    add('found', 'link ditemukan')
    add('activate', 'verifikasi + claim premium...')
    const result = await activate(email, magicLink)

    add('done', `premium aktif — order ${result.orderId}`)

    return res.json({
      success: true,
      data: {
        email: result.email,
        uid: result.uid,
        orderId: result.orderId,
        isNewUser: result.isNewUser,
        idToken: result.idToken,
        refreshToken: result.refreshToken
      },
      log
    })
  } catch (err) {
    add('error', err.message || 'gagal')
    return res.json({ success: false, message: err.message || 'Auto aktivasi gagal', log })
  }
}
