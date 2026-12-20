const AutoMessage = require('../models/AutoMessage');
const Groups = require('../models/Groups');
const Statistics = require('../models/Statistics');
const Logs = require('../models/Logs');
const gramService = require('./gramService');
const Sessions = require('../models/Sessions');
const logger = require('../utils/logger');
const { sleep, randomDelay } = require('../utils/helpers');

const runningJobs = new Map();

async function startAutoMessage(userId) {
  if (runningJobs.has(String(userId))) {
    logger.warn(`AutoMessage already running for user ${userId}`);
    return false;
  }

  const autoMsg = AutoMessage.findByUserId(userId);
  if (!autoMsg) return false;

  const session = Sessions.findActive(userId);
  if (!session) return false;

  // Ensure client is connected
  let client = await gramService.getClient(session.id);
  if (!client) {
    try {
      await gramService.connectSession(userId, session.id);
      client = await gramService.getClient(session.id);
    } catch (err) {
      logger.error(`AutoMessage: session connect failed for ${userId}: ${err.message}`);
      return false;
    }
  }
  if (!client) return false;

  const selectedGroups = Groups.getSelected(userId);
  if (!selectedGroups.length) return false;

  AutoMessage.setRunning(userId, true);
  Statistics.upsert(userId);

  const jobFn = async () => {
    while (runningJobs.has(String(userId))) {
      const current = AutoMessage.findByUserId(userId);
      if (!current || !current.isRunning) break;

      // ── AUTO-STOP CHECK ──────────────────────────────────────
      if (current.autoStopAt && new Date() >= new Date(current.autoStopAt)) {
        logger.info(`AutoMessage auto-stop triggered for user ${userId}`);
        break;
      }

      // ── BLACKOUT HOURS CHECK ─────────────────────────────────
      if (current.blackoutEnabled) {
        const hour = new Date().getHours();
        const start = current.blackoutStart ?? 0;
        const end = current.blackoutEnd ?? 8;
        let isBlackout = false;
        if (start <= end) {
          isBlackout = hour >= start && hour < end;
        } else {
          isBlackout = hour >= start || hour < end;
        }
        if (isBlackout) {
          logger.info(`BlackoutHours active for user ${userId}, skipping this cycle`);
          await sleep(60000); // check again in 1 minute
          continue;
        }
      }

      // ── DAILY LIMIT CHECK ────────────────────────────────────
      if (current.dailyLimit > 0) {
        const today = new Date().toDateString();
        const sentToday = current.lastReset === today ? current.sentToday : 0;
        if (sentToday >= current.dailyLimit) {
          logger.info(`Daily limit reached for user ${userId}`);
          await sleep(60000);
          continue;
        }
      }

      const groups = Groups.getSelected(userId);
      if (!groups.length) {
        await sleep(5000);
        continue;
      }

      // ── BUILD THE LIST OF MESSAGES TO SEND ──────────────────
      // Rotation qo'shilgan bo'lsa — HAR BIR GURUHGA rotatsiyadagi
      // BARCHA xabarlar ketma-ket yuboriladi (1-guruhga 5 ta, keyin
      // 2-guruhga ham o'sha 5 ta, va h.k). Aks holda faqat bitta
      // asosiy xabar yuboriladi.
      const rotations = current.rotationMessages || [];
      const messagesToSend = rotations.length > 0
        ? rotations.map(r => ({
            type: r.type || 'text',
            text: r.text,
            media: r.media,
            fromId: r.fromId,
            messageId: r.messageId,
            entities: r.entities || null,
            mentionAll: current.mentionAll,
          }))
        : [{
            type: current.messageType,
            text: current.messageText,
            media: current.messageMedia,
            fromId: current.forwardFromId,
            messageId: current.forwardMessageId,
            mentionAll: current.mentionAll,
            entities: current.messageEntities || null,
          }];

      for (const group of groups) {
        if (!runningJobs.has(String(userId))) break;

        // ── Shu guruhga rotatsiyadagi (yoki yagona) barcha xabarlarni ketma-ket yuborish ──
        for (const sendOptions of messagesToSend) {
          if (!runningJobs.has(String(userId))) break;

          try {
            let freshClient = await gramService.getClient(session.id);
            if (!freshClient) {
              try {
                await gramService.connectSession(userId, session.id);
                freshClient = await gramService.getClient(session.id);
              } catch {}
            }
            if (!freshClient) { await sleep(5000); continue; }

            if (current.randomDelay) await randomDelay(1000, 3000);

            await gramService.sendMessage(freshClient, group.groupId, sendOptions);

            AutoMessage.incrementSent(userId);
            Statistics.increment(userId, 'sent');
            Logs.add(userId, 'sent', `Yuborildi: ${group.title}`, { groupId: group.groupId });

          } catch (err) {
            AutoMessage.incrementFailed(userId);
            Statistics.increment(userId, 'failed');
            Logs.add(userId, 'error', `Xato: ${group.title} — ${err.message}`, { groupId: group.groupId });

            if (err.message?.includes('FLOOD_WAIT')) {
              const wait = parseInt(err.message.match(/\d+/)?.[0] || 60);
              logger.warn(`FloodWait ${wait}s for user ${userId}`);
              await sleep(wait * 1000);
            } else if (
              err.message?.includes('CHAT_WRITE_FORBIDDEN') ||
              err.message?.includes('USER_BANNED') ||
              err.message?.includes('CHANNEL_PRIVATE')
            ) {
              logger.warn(`Restricted group ${group.groupId}, skipping`);
              break;
            } else {
              await sleep(2000);
            }
          }

          if (messagesToSend.length > 1) {
            if (current.antiSpam) await sleep(1500 + Math.random() * 2000);
            else await sleep(400);
          }
        }

        if (current.antiSpam) await sleep(2000 + Math.random() * 3000);
        else await sleep(600);
      }

      const intervalMs = (current.customInterval || current.interval || 60) * 1000;
      await sleep(intervalMs);
    }

    runningJobs.delete(String(userId));
    AutoMessage.setRunning(userId, false);
    logger.info(`AutoMessage stopped for user ${userId}`);
  };

  runningJobs.set(String(userId), true);
  jobFn().catch(err => {
    logger.error(`AutoMessage crashed for user ${userId}:`, err.message);
    runningJobs.delete(String(userId));
    AutoMessage.setRunning(userId, false);
  });

  logger.info(`AutoMessage started for user ${userId}`);
  return true;
}

async function stopAutoMessage(userId) {
  runningJobs.delete(String(userId));
  AutoMessage.setRunning(userId, false);
  logger.info(`AutoMessage stopped (manual) for user ${userId}`);
  return true;
}

function isRunning(userId) {
  return runningJobs.has(String(userId));
}

async function recoverRunning() {
  const running = AutoMessage.findRunning();
  logger.info(`Recovering ${running.length} running auto messages...`);
  for (const msg of running) {
    AutoMessage.setRunning(msg.userId, false);
    const sess = Sessions.findActive(msg.userId);
    if (sess && sess.sessionString) {
      setTimeout(() => startAutoMessage(msg.userId).catch(() => {}), 5000);
    }
  }
}

module.exports = { startAutoMessage, stopAutoMessage, isRunning, recoverRunning, runningJobs };
