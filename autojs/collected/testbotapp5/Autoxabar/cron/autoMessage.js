const cron = require('node-cron');
const AutoMessage = require('../models/AutoMessage');
const Sessions = require('../models/Sessions');
const gramService = require('../services/gramService');
const autoMessageService = require('../services/autoMessageService');
const logger = require('../utils/logger');

let cronJob = null;

function startCron() {
  cronJob = cron.schedule('*/30 * * * * *', async () => {
    try {
      const running = AutoMessage.findRunning();
      for (const msg of running) {
        if (!autoMessageService.isRunning(msg.userId)) {
          const session = Sessions.findActive(msg.userId);
          if (session && session.isConnected) {
            await autoMessageService.startAutoMessage(msg.userId);
          }
        }
      }
    } catch (err) {
      logger.error('Cron job error:', err.message);
    }
  });
  logger.info('✅ Cron job started');
}

function stopCron() {
  if (cronJob) { cronJob.stop(); cronJob = null; }
}

module.exports = { startCron, stopCron };
