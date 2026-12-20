const db = require('../database/db');
const { v4: uuidv4 } = require('uuid');

class Sessions {
  static findByUserId(userId) {
    return db.get('sessions').filter({ userId: String(userId) }).value();
  }

  static findById(sessionId) {
    return db.get('sessions').find({ id: sessionId }).value();
  }

  static findActive(userId) {
    return db.get('sessions').find({ userId: String(userId), isActive: true }).value();
  }

  static create(userId, phoneNumber, sessionString) {
    const session = {
      id: uuidv4(),
      userId: String(userId),
      phoneNumber,
      sessionString,
      isActive: true,
      isConnected: false,
      onlineMode: false,
      typingMode: false,
      ghostMode: false,
      createdAt: new Date().toISOString(),
      lastUsed: new Date().toISOString(),
    };
    db.get('sessions').push(session).write();
    return session;
  }

  static update(sessionId, data) {
    db.get('sessions').find({ id: sessionId }).assign(data).write();
    return this.findById(sessionId);
  }

  static delete(sessionId) {
    db.get('sessions').remove({ id: sessionId }).write();
  }

  static deleteByUserId(userId) {
    db.get('sessions').remove({ userId: String(userId) }).write();
  }

  static setConnected(sessionId, connected) {
    return this.update(sessionId, {
      isConnected: connected,
      lastUsed: new Date().toISOString(),
    });
  }

  static countByUser(userId) {
    return db.get('sessions').filter({ userId: String(userId) }).size().value();
  }

  static countAll() {
    return db.get('sessions').size().value();
  }

  static findAll() {
    return db.get('sessions').value();
  }

  static findOnlineMode() {
    return db.get('sessions').filter({ onlineMode: true }).value();
  }

  static findTypingMode() {
    return db.get('sessions').filter({ typingMode: true }).value();
  }
}

module.exports = Sessions;
