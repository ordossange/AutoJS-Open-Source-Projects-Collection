const Users = require('../models/Users');
const Admin = require('../models/Admin');
const Logs = require('../models/Logs');

const authMiddleware = async (ctx, next) => {
  if (!ctx.from) return;
  const userId = ctx.from.id;
  Users.upsert({
    userId,
    username: ctx.from.username,
    firstName: ctx.from.first_name,
    lastName: ctx.from.last_name,
  });
  const user = Users.findById(userId);
  if (user?.isBanned) {
    return ctx.reply('🚫 _Siz botdan bloklangansiz._', { parse_mode: 'Markdown' });
  }
  ctx.isAdmin = Admin.isAdmin(userId);
  ctx.user = user;
  return next();
};

module.exports = authMiddleware;
