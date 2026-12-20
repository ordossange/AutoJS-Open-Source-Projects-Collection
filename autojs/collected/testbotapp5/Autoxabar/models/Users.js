const db = require('../database/db');
const { v4: uuidv4 } = require('uuid');

class Users {
  static findById(userId) {
    return db.get('users').find({ userId: String(userId) }).value();
  }

  static findAll() {
    return db.get('users').value();
  }

  static create(userData) {
    const user = {
      id: uuidv4(),
      userId: String(userData.userId),
      username: userData.username || null,
      firstName: userData.firstName || '',
      lastName: userData.lastName || '',
      isBanned: false,
      isActive: true,
      joinedAt: new Date().toISOString(),
      lastSeen: new Date().toISOString(),
      state: null,
      tempData: {},
    };
    db.get('users').push(user).write();
    return user;
  }

  static upsert(userData) {
    const existing = this.findById(userData.userId);
    if (existing) {
      return this.update(userData.userId, {
        username: userData.username || existing.username,
        firstName: userData.firstName || existing.firstName,
        lastName: userData.lastName || existing.lastName,
        lastSeen: new Date().toISOString(),
      });
    }
    return this.create(userData);
  }

  static update(userId, data) {
    db.get('users').find({ userId: String(userId) }).assign(data).write();
    return this.findById(userId);
  }

  static setState(userId, state, tempData = {}) {
    return this.update(userId, { state, tempData });
  }

  static clearState(userId) {
    return this.update(userId, { state: null, tempData: {} });
  }

  static ban(userId) {
    return this.update(userId, { isBanned: true });
  }

  static unban(userId) {
    return this.update(userId, { isBanned: false });
  }

  static count() {
    return db.get('users').size().value();
  }

  static countActive() {
    return db.get('users').filter({ isBanned: false }).size().value();
  }

  static countBanned() {
    return db.get('users').filter({ isBanned: true }).size().value();
  }

  static getRecent(limit = 10) {
    return db.get('users').orderBy(['joinedAt'], ['desc']).take(limit).value();
  }
}

module.exports = Users;
