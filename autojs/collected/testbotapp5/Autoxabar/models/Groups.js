const db = require('../database/db');
const { v4: uuidv4 } = require('uuid');

class Groups {
  static findByUserId(userId) {
    return db.get('groups').filter({ userId: String(userId) }).value();
  }

  static findByUserAndId(userId, groupId) {
    return db.get('groups').find({ userId: String(userId), groupId: String(groupId) }).value();
  }

  static upsertGroup(userId, groupData) {
    const existing = this.findByUserAndId(userId, groupData.id);
    if (existing) {
      db.get('groups')
        .find({ userId: String(userId), groupId: String(groupData.id) })
        .assign({
          title: groupData.title,
          username: groupData.username || null,
          memberCount: groupData.memberCount || existing.memberCount || 0,
          updatedAt: new Date().toISOString(),
        })
        .write();
      return this.findByUserAndId(userId, groupData.id);
    }
    const group = {
      id: uuidv4(),
      userId: String(userId),
      groupId: String(groupData.id),
      title: groupData.title,
      username: groupData.username || null,
      isSelected: false,
      isBlacklisted: false,
      memberCount: groupData.memberCount || 0,
      addedAt: new Date().toISOString(),
      updatedAt: new Date().toISOString(),
    };
    db.get('groups').push(group).write();
    return group;
  }

  static bulkUpsert(userId, groupsData) {
    for (const g of groupsData) {
      this.upsertGroup(userId, g);
    }
    return this.findByUserId(userId);
  }

  // ── SYNC: add new + update existing + REMOVE deleted groups ──
  static bulkSync(userId, groupsData) {
    const newGroupIds = new Set(groupsData.map(g => String(g.id)));
    const currentGroups = this.findByUserId(userId);

    // Remove groups that user has left
    for (const g of currentGroups) {
      if (!newGroupIds.has(String(g.groupId))) {
        db.get('groups')
          .remove({ userId: String(userId), groupId: g.groupId })
          .write();
      }
    }

    // Add/update existing
    for (const g of groupsData) {
      this.upsertGroup(userId, g);
    }

    return this.findByUserId(userId);
  }

  static select(userId, groupId) {
    db.get('groups')
      .find({ userId: String(userId), groupId: String(groupId) })
      .assign({ isSelected: true })
      .write();
  }

  static deselect(userId, groupId) {
    db.get('groups')
      .find({ userId: String(userId), groupId: String(groupId) })
      .assign({ isSelected: false })
      .write();
  }

  static selectAll(userId) {
    db.get('groups')
      .filter({ userId: String(userId), isBlacklisted: false })
      .each(g => { g.isSelected = true; })
      .write();
  }

  static deselectAll(userId) {
    db.get('groups')
      .filter({ userId: String(userId) })
      .each(g => { g.isSelected = false; })
      .write();
  }

  static blacklist(userId, groupId) {
    db.get('groups')
      .find({ userId: String(userId), groupId: String(groupId) })
      .assign({ isBlacklisted: true, isSelected: false })
      .write();
  }

  static getSelected(userId) {
    return db.get('groups')
      .filter({ userId: String(userId), isSelected: true, isBlacklisted: false })
      .value();
  }

  static countSelected(userId) {
    return db.get('groups')
      .filter({ userId: String(userId), isSelected: true, isBlacklisted: false })
      .size()
      .value();
  }

  static countAll(userId) {
    return db.get('groups')
      .filter({ userId: String(userId) })
      .size()
      .value();
  }

  static deleteAll(userId) {
    db.get('groups').remove({ userId: String(userId) }).write();
  }

  static search(userId, query) {
    const q = query.toLowerCase();
    return db.get('groups').filter(g =>
      g.userId === String(userId) &&
      (g.title?.toLowerCase().includes(q) || (g.username && g.username.toLowerCase().includes(q)))
    ).value();
  }
}

module.exports = Groups;
