const low = require('lowdb');
const FileSync = require('lowdb/adapters/FileSync');
const path = require('path');
const fs = require('fs');
const logger = require('../utils/logger');

const dbDir = path.join(__dirname);
if (!fs.existsSync(dbDir)) fs.mkdirSync(dbDir, { recursive: true });

const adapter = new FileSync(path.join(__dirname, 'db.json'));
const db = low(adapter);

db.defaults({
  users: [],
  sessions: [],
  autoMessages: [],
  groups: [],
  settings: [],
  statistics: [],
  admins: [],
  logs: [],
  bans: [],
  forceJoin: [],
}).write();

logger.info('📦 Database initialized');

module.exports = db;
