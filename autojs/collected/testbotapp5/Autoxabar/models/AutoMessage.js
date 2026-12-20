const db = require('../database/db');
const { v4: uuidv4 } = require('uuid');

class AutoMessage {
  static findByUserId(userId) {
    return db.get('autoMessages').find({ userId: String(userId) }).value();
  }

  static findAll() {
    return db.get('autoMessages').value();
  }

  static findRunning() {
    return db.get('autoMessages').filter({ isRunning: true }).value();
  }

  static create(userId) {
    const msg = {
      id: uuidv4(),
      userId: String(userId),
      isRunning: false,
      messageType: 'text',
      messageText: null,
      messageMedia: null,
      forwardFromId: null,
      forwardMessageId: null,
      messageEntities: null,
      interval: 60,
      customInterval: null,
      autoStop: null,
      autoStopAt: null,
      mentionAll: false,
      randomDelay: false,
      antiSpam: false,
      safeMode: true,
      selectedGroups: [],
      blacklist: [],
      whitelist: [],
      startedAt: null,
      sentToday: 0,
      sentTotal: 0,
      failedTotal: 0,
      dailyLimit: 0,
      lastReset: new Date().toDateString(),
      // Blackout hours
      blackoutEnabled: false,
      blackoutStart: 0,
      blackoutEnd: 8,
      // Message rotation
      rotationMessages: [],
      rotationIndex: 0,
      useRotation: false,
      createdAt: new Date().toISOString(),
      updatedAt: new Date().toISOString(),
    };
    db.get('autoMessages').push(msg).write();
    return msg;
  }

  static upsert(userId) {
    const existing = this.findByUserId(userId);
    if (existing) return existing;
    return this.create(userId);
  }

  static update(userId, data) {
    data.updatedAt = new Date().toISOString();
    db.get('autoMessages').find({ userId: String(userId) }).assign(data).write();
    return this.findByUserId(userId);
  }

  static setRunning(userId, running) {
    return this.update(userId, {
      isRunning: running,
      startedAt: running ? new Date().toISOString() : null,
    });
  }

  static incrementSent(userId) {
    const msg = this.findByUserId(userId);
    if (!msg) return;
    const today = new Date().toDateString();
    const sentToday = msg.lastReset === today ? (msg.sentToday || 0) + 1 : 1;
    return this.update(userId, {
      sentToday,
      sentTotal: (msg.sentTotal || 0) + 1,
      lastReset: today,
    });
  }

  static incrementFailed(userId) {
    const msg = this.findByUserId(userId);
    if (!msg) return;
    return this.update(userId, { failedTotal: (msg.failedTotal || 0) + 1 });
  }

  static addRotationMessage(userId, msgData) {
    const msg = this.findByUserId(userId);
    if (!msg) return;
    const rotations = [...(msg.rotationMessages || []), { ...msgData, id: uuidv4() }];
    return this.update(userId, { rotationMessages: rotations, useRotation: rotations.length > 0 });
  }

  static clearRotation(userId) {
    return this.update(userId, { rotationMessages: [], rotationIndex: 0, useRotation: false });
  }

  static removeRotationMessage(userId, rotationId) {
    const msg = this.findByUserId(userId);
    if (!msg) return;
    const rotations = (msg.rotationMessages || []).filter(r => r.id !== rotationId);
    return this.update(userId, { rotationMessages: rotations, useRotation: rotations.length > 0 });
  }

  static isBlackoutTime(userId) {
    const msg = this.findByUserId(userId);
    if (!msg || !msg.blackoutEnabled) return false;
    const hour = new Date().getHours();
    const start = msg.blackoutStart || 0;
    const end = msg.blackoutEnd || 8;
    if (start <= end) return hour >= start && hour < end;
    return hour >= start || hour < end;
  }

  static countRunning() {
    return db.get('autoMessages').filter({ isRunning: true }).size().value();
  }
}

module.exports = AutoMessage;
