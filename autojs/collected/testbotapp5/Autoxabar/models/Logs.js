const db = require('../database/db');
const { v4: uuidv4 } = require('uuid');

class Logs {
  static add(userId, type, message, extra = {}) {
    const log = {
      id: uuidv4(),
      userId: userId ? String(userId) : null,
      type,
      message,
      extra,
      createdAt: new Date().toISOString(),
    };
    db.get('logs').push(log).write();
    const total = db.get('logs').size().value();
    if (total > 5000) {
      const toRemove = db.get('logs').orderBy(['createdAt'], ['asc']).take(total - 5000).map('id').value();
      db.get('logs').remove(l => toRemove.includes(l.id)).write();
    }
    return log;
  }

  static findAll(limit = 50) {
    return db.get('logs').orderBy(['createdAt'], ['desc']).take(limit).value();
  }

  static findByUser(userId, limit = 20) {
    return db.get('logs').filter({ userId: String(userId) }).orderBy(['createdAt'], ['desc']).take(limit).value();
  }

  static findByType(type, limit = 50) {
    return db.get('logs').filter({ type }).orderBy(['createdAt'], ['desc']).take(limit).value();
  }

  static findErrors(limit = 50) {
    return db.get('logs').filter({ type: 'error' }).orderBy(['createdAt'], ['desc']).take(limit).value();
  }

  static clear() {
    db.set('logs', []).write();
  }

  static count() {
    return db.get('logs').size().value();
  }
}

module.exports = Logs;
