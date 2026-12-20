require('dotenv').config();

const config = {
  bot: {
    token: process.env.BOT_TOKEN,
    username: process.env.BOT_USERNAME || 'AutoHabarBot',
  },
  telegram: {
    apiId: parseInt(process.env.API_ID),
    apiHash: process.env.API_HASH,
  },
  admins: (process.env.ADMINS || '')
    .split(',')
    .map((id) => parseInt(id.trim()))
    .filter(Boolean),
  port: parseInt(process.env.PORT) || 3000,
  nodeEnv: process.env.NODE_ENV || 'development',
  sessionSecret: process.env.SESSION_SECRET || 'autohabar_secret_2024',
  dbPath: process.env.DB_PATH || './database/db.json',
  maxSessions: parseInt(process.env.MAX_SESSIONS) || 5,
  defaultInterval: parseInt(process.env.DEFAULT_INTERVAL) || 60,
  maxGroups: parseInt(process.env.MAX_GROUPS) || 100,
  rateLimit: parseInt(process.env.RATE_LIMIT) || 30,
  logLevel: process.env.LOG_LEVEL || 'info',
  intervals: [
    { label: '1 daqiqa', value: 60 },
    { label: '5 daqiqa', value: 300 },
    { label: '10 daqiqa', value: 600 },
    { label: '15 daqiqa', value: 900 },
    { label: '30 daqiqa', value: 1800 },
    { label: '1 soat', value: 3600 },
  ],
  messageTypes: [
    { label: 'Matn', value: 'text' },
    { label: 'Rasm + Matn', value: 'photo' },
    { label: 'Video + Matn', value: 'video' },
    { label: 'Forward', value: 'forward' },
    { label: 'Sticker', value: 'sticker' },
    { label: 'Voice', value: 'voice' },
    { label: 'GIF', value: 'gif' },
    { label: 'Kanal post', value: 'channel_post' },
    { label: 'Media guruh', value: 'media_group' },
  ],
};

module.exports = config;
