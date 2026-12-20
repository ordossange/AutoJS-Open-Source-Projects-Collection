require('dotenv').config();
const { launch } = require('./app');

// ── GLOBAL ERROR HANDLERS ─────────────────────────────────────
process.on('uncaughtException', (err) => {
  console.error('[CRITICAL] UncaughtException:', err.message);
  console.error(err.stack);
  // Give pending operations 1s to complete, then exit
  setTimeout(() => process.exit(1), 1000);
});

process.on('unhandledRejection', (reason, promise) => {
  console.error('[ERROR] UnhandledRejection:', reason?.message || reason);
  // Don't exit — just log. Many Telegram API call rejections are non-fatal.
});

// ── WARN IF MISSING REQUIRED ENV ─────────────────────────────
const required = ['BOT_TOKEN', 'API_ID', 'API_HASH'];
for (const key of required) {
  if (!process.env[key]) {
    console.error(`[ERROR] .env da "${key}" ko'rsatilmagan! Bot ishga tushmaydi.`);
    process.exit(1);
  }
}

launch();
