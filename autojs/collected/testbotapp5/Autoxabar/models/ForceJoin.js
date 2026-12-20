const db = require('../database/db');
const { v4: uuidv4 } = require('uuid');

class ForceJoin {
  static findAll() {
    return db.get('forceJoin').value() || [];
  }

  static findByChannelId(channelId) {
    return db.get('forceJoin').find({ channelId: String(channelId) }).value();
  }

  static findByUsername(username) {
    const u = username.replace('@', '').toLowerCase();
    return db.get('forceJoin').find(c => c.username && c.username.toLowerCase() === u).value();
  }

  static add(channelId, title, username = null, inviteLink = null) {
    const existing = this.findByChannelId(channelId);
    if (existing) return existing;
    const item = {
      id: uuidv4(),
      channelId: String(channelId),
      title,
      username: username ? username.replace('@', '') : null,
      inviteLink,
      addedAt: new Date().toISOString(),
      joinCount: 0,
    };
    if (!db.get('forceJoin').value()) db.set('forceJoin', []).write();
    db.get('forceJoin').push(item).write();
    return item;
  }

  static remove(channelId) {
    db.get('forceJoin').remove({ channelId: String(channelId) }).write();
  }

  static incrementJoin(channelId) {
    db.get('forceJoin').find({ channelId: String(channelId) })
      .assign({ joinCount: (this.findByChannelId(channelId)?.joinCount || 0) + 1 })
      .write();
  }

  static count() {
    return (db.get('forceJoin').value() || []).length;
  }

  static getJoinLink(channel) {
    if (channel.username) return `https://t.me/${channel.username}`;
    if (channel.inviteLink) return channel.inviteLink;
    return null;
  }
}

module.exports = ForceJoin;
