const gramService = require('./gramService');
const Sessions = require('../models/Sessions');
const logger = require('../utils/logger');

const onlineIntervals = new Map();

async function startOnlineMode(sessionId) {
  if (onlineIntervals.has(sessionId)) stopOnlineMode(sessionId);

  const session = Sessions.findById(sessionId);
  if (!session) return;

  try {
    const client = await gramService.ensureClient(session.userId, sessionId);
    if (!client) return;

    Sessions.update(sessionId, { onlineMode: true });
    await gramService.setOnlineStatus(client, true);

    const timer = setInterval(async () => {
      try {
        let c = await gramService.getClient(sessionId);
        if (!c) {
          // Qayta ulanishga harakat
          try {
            const sess = Sessions.findById(sessionId);
            if (!sess) { stopOnlineMode(sessionId); return; }
            c = await gramService.ensureClient(sess.userId, sessionId);
          } catch {
            return;
          }
        }
        if (c) await gramService.setOnlineStatus(c, true);
      } catch (err) {
        logger.warn(`Online keep-alive error ${sessionId}: ${err.message}`);
      }
    }, 50000); // har 50 soniyada (Telegram 5 daqiqa timeout)

    onlineIntervals.set(sessionId, timer);
    logger.info(`Online mode started: ${sessionId}`);
  } catch (err) {
    logger.error(`startOnlineMode failed ${sessionId}: ${err.message}`);
    throw err;
  }
}

function stopOnlineMode(sessionId) {
  const timer = onlineIntervals.get(sessionId);
  if (timer) { clearInterval(timer); onlineIntervals.delete(sessionId); }
  Sessions.update(sessionId, { onlineMode: false });
  gramService.getClient(sessionId).then(c => {
    if (c) gramService.setOnlineStatus(c, false).catch(() => {});
  }).catch(() => {});
  logger.info(`Online mode stopped: ${sessionId}`);
}

// ── TYPING MODE ──────────────────────────────────────────────────
// TO'G'RILANDI: avval bu funksiya guruhlarga ham soxta "yozmoqda..."
// signalini davriy yuborar edi — bu spam va Telegram siyosatiga zid.
// Endi FAQAT shaxsiy chatlarda ishlaydi: kimdir foydalanuvchining
// akkauntiga (userbot orqali boshqarilayotgan) yozganda, real vaqtda
// ("NewMessage" hodisasi orqali) darhol "yozmoqda..." ko'rsatiladi.
// Guruhlarga hech qanday typing signali yuborilmaydi.
async function startTypingMode(sessionId) {
  const session = Sessions.findById(sessionId);
  if (!session) return;

  try {
    const client = await gramService.ensureClient(session.userId, sessionId);
    if (!client) return;

    await gramService.startAutoTyping(sessionId);
    Sessions.update(sessionId, { typingMode: true });
    logger.info(`Typing mode (DM-only, real-time) started: ${sessionId}`);
  } catch (err) {
    logger.error(`startTypingMode failed ${sessionId}: ${err.message}`);
    throw err;
  }
}

function stopTypingMode(sessionId) {
  gramService.stopAutoTyping(sessionId);
  Sessions.update(sessionId, { typingMode: false });
  logger.info(`Typing mode stopped: ${sessionId}`);
}

// ── GHOST MODE ───────────────────────────────────────────────────
// Online holati, "oxirgi ko'rilgan" va o'qilganlik belgisi (✔✔) bilan
// bog'liq barcha narsalarni yashiradi:
//  1) Last seen & online — hech kimga ko'rinmaydi
//  2) Kiruvchi xabarlar avtomatik "o'qilgan" deb belgilanmaydi
//     (shuning uchun yuboruvchida 2 ta ko'k ✔ chiqmaydi)
async function startGhostMode(sessionId) {
  const session = Sessions.findById(sessionId);
  if (!session) return;

  try {
    const client = await gramService.ensureClient(session.userId, sessionId);
    if (!client) return;

    await gramService.enableGhostMode(client);
    gramService.setGhostModeFlag(sessionId, true);
    Sessions.update(sessionId, { ghostMode: true });
    logger.info(`Ghost mode started: ${sessionId}`);
  } catch (err) {
    logger.error(`startGhostMode failed ${sessionId}: ${err.message}`);
    throw err;
  }
}

async function stopGhostMode(sessionId) {
  const session = Sessions.findById(sessionId);
  gramService.setGhostModeFlag(sessionId, false);
  Sessions.update(sessionId, { ghostMode: false });
  try {
    const client = await gramService.getClient(sessionId);
    if (client) await gramService.disableGhostMode(client);
  } catch (err) {
    logger.warn(`stopGhostMode privacy revert error ${sessionId}: ${err.message}`);
  }
  logger.info(`Ghost mode stopped: ${sessionId}`);
}

async function recoverModes() {
  const sessions = Sessions.findAll();
  for (const s of sessions) {
    if (s.onlineMode && s.isConnected) {
      await startOnlineMode(s.id).catch(() => {});
    }
    if (s.typingMode) {
      await startTypingMode(s.id).catch(() => {});
    }
    if (s.ghostMode) {
      await startGhostMode(s.id).catch(() => {});
    }
  }
}

module.exports = {
  startOnlineMode, stopOnlineMode,
  startTypingMode, stopTypingMode,
  startGhostMode, stopGhostMode,
  recoverModes,
};
