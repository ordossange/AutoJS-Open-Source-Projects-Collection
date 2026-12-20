const db = require('../database/db');
const { v4: uuidv4 } = require('uuid');

class Statistics {
  static findByUserId(userId) {
    return db.get('statistics').find({ userId: String(userId) }).value();
  }

  static findAll() {
    return db.get('statistics').value();
  }

  static upsert(userId) {
    const existing = this.findByUserId(userId);
    if (existing) return existing;
    const stat = {
      id: uuidv4(),
      userId: String(userId),
      sentToday: 0,
      sentTotal: 0,
      failedTotal: 0,
      successRate: 0,
      activeGroups: 0,
      runningTime: 0,
      lastReset: new Date().toDateString(),
      startedAt: null,
      updatedAt: new Date().toISOString(),
    };
    db.get('statistics').push(stat).write();
    return stat;
  }

  static increment(userId, field) {
    const stat = this.findByUserId(userId);
    if (!stat) return;
    const today = new Date().toDateString();
    const updates = { updatedAt: new Date().toISOString() };
    if (field === 'sent') {
      updates.sentToday = (stat.lastReset === today ? stat.sentToday : 0) + 1;
      updates.sentTotal = (stat.sentTotal || 0) + 1;
      updates.lastReset = today;
    } else if (field === 'failed') {
      updates.failedTotal = (stat.failedTotal || 0) + 1;
    }
    const total = (updates.sentTotal || stat.sentTotal || 0) + (updates.failedTotal || stat.failedTotal || 0);
    if (total > 0) {
      updates.successRate = Math.round(((updates.sentTotal || stat.sentTotal || 0) / total) * 100);
    }
    db.get('statistics').find({ userId: String(userId) }).assign(updates).write();
  }

  static update(userId, data) {
    data.updatedAt = new Date().toISOString();
    db.get('statistics').find({ userId: String(userId) }).assign(data).write();
  }

  static getGlobal() {
    const all = this.findAll();
    return {
      totalUsers: db.get('statistics').size().value(),
      totalSent: all.reduce((s, x) => s + (x.sentTotal || 0), 0),
      totalFailed: all.reduce((s, x) => s + (x.failedTotal || 0), 0),
      sentToday: all.reduce((s, x) => {
        const today = new Date().toDateString();
        return s + (x.lastReset === today ? (x.sentToday || 0) : 0);
      }, 0),
    };
  }
}

module.exports = Statistics;
