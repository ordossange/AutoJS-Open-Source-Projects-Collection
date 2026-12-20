const db = require('../database/db');
const config = require('../config');
const { v4: uuidv4 } = require('uuid');

class Admin {
  static init() {
    for (const adminId of config.admins) {
      if (!this.isAdmin(adminId)) {
        this.add(adminId, 'Super Admin');
      }
    }
  }

  static isAdmin(userId) {
    if (config.admins.includes(parseInt(userId))) return true;
    return !!db.get('admins').find({ userId: String(userId) }).value();
  }

  static findAll() {
    return db.get('admins').value();
  }

  static add(userId, title = 'Admin') {
    if (this.isAdmin(userId)) return this.find(userId);
    const admin = {
      id: uuidv4(),
      userId: String(userId),
      title,
      addedAt: new Date().toISOString(),
    };
    db.get('admins').push(admin).write();
    return admin;
  }

  static remove(userId) {
    if (config.admins.includes(parseInt(userId))) return false;
    db.get('admins').remove({ userId: String(userId) }).write();
    return true;
  }

  static find(userId) {
    return db.get('admins').find({ userId: String(userId) }).value();
  }

  static count() {
    return db.get('admins').size().value();
  }
}

module.exports = Admin;
