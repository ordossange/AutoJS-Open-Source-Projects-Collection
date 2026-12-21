'use strict';

const db           = require('../config/db');
const { sendMessage } = require('./telegramBot');

async function getAlertChatId() {
  try {
    const [[row]] = await db.query(
      `SELECT setting_value FROM system_settings WHERE setting_key='TELEGRAM_ADMIN_ALERT_CHAT' LIMIT 1`
    );
    return row?.setting_value || null;
  } catch { return null; }
}

/**
 * Send a security alert to the configured admin Telegram chat.
 * Never throws — failures are logged but do not affect the caller.
 */
async function securityAlert(text) {
  try {
    const chatId = await getAlertChatId();
    if (!chatId) return;
    await sendMessage(Number(chatId), `🔐 <b>安全告警</b>\n\n${text}`);
  } catch (e) {
    console.error('[securityAlert]', e.message);
  }
}

module.exports = { securityAlert };
