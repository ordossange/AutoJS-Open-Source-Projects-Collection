require('dotenv').config();
const { Telegraf, session } = require('telegraf');
const express = require('express');
const config = require('./config');
const logger = require('./utils/logger');
const authMiddleware = require('./middlewares/auth');
const rateLimitMiddleware = require('./middlewares/rateLimit');
const Admin = require('./models/Admin');
const { startCron } = require('./cron/autoMessage');
const autoMessageService = require('./services/autoMessageService');
const onlineService = require('./services/onlineService');
const { checkSubscriptions, sendNotSubscribedMsg } = require('./services/forceJoinService');

const { startCommand, helpCommand, adminCommand } = require('./commands/start');
const { handleTextMessage, handleMediaMessage } = require('./handlers/messageHandler');

const mainCb = require('./callbacks/main');
const groupCb = require('./callbacks/groups');
const messageCb = require('./callbacks/message');
const adminCb = require('./callbacks/admin');

if (!config.bot.token) throw new Error('BOT_TOKEN env kerak!');

const bot = new Telegraf(config.bot.token);

bot.use(session());
bot.use(authMiddleware);
bot.use(rateLimitMiddleware);

// ── COMMANDS ────────────────────────────────────────────────────
bot.command('start', startCommand);
bot.command('help', helpCommand);
bot.command('admin', adminCommand);
bot.command('control', (ctx) => mainCb.showControlPanel(ctx));
bot.command('stats',   (ctx) => mainCb.handleStats(ctx));
bot.command('groups',  (ctx) => groupCb.showGroupsMenu(ctx));
bot.command('stop', async (ctx) => {
  await autoMessageService.stopAutoMessage(ctx.from.id);
  await ctx.reply('⏹ AutoHabar to\'xtatildi.');
});

// ── FORCE JOIN HELPER ────────────────────────────────────────────
async function forceJoinGuard(ctx) {
  if (ctx.isAdmin) return true;   // admins bypass
  try {
    const { ok, missing } = await checkSubscriptions(ctx.telegram, ctx.from.id);
    if (!ok) {
      try { await ctx.answerCbQuery('❌ Avval kanallarga obuna bo\'ling!'); } catch {}
      await sendNotSubscribedMsg(ctx, missing);
      return false;
    }
  } catch {
    // on error allow through
  }
  return true;
}

// ── CALLBACKS ───────────────────────────────────────────────────
bot.on('callback_query', async (ctx) => {
  const data = ctx.callbackQuery?.data;
  if (!data) return;

  try {
    // ── Subscription check (no guard for these special actions) ──
    if (data === 'check_subscription') {
      const { ok, missing } = await checkSubscriptions(ctx.telegram, ctx.from.id);
      if (ok) {
        await ctx.answerCbQuery('✅ Obuna tasdiqlandi!');
        return startCommand(ctx);
      } else {
        await ctx.answerCbQuery('❌ Hali obuna bo\'lmadingiz!');
        return sendNotSubscribedMsg(ctx, missing);
      }
    }

    // ── Force join guard for all other callbacks ─────────────────
    if (!(await forceJoinGuard(ctx))) return;

    // ────────────────────────────────────────────────────────────
    // MAIN MENU
    // ────────────────────────────────────────────────────────────
    if (data === 'main_menu')            return mainCb.showMain(ctx);
    if (data === 'control_panel')        return mainCb.showControlPanel(ctx);
    if (data === 'start_auto')           return mainCb.handleStartAuto(ctx);
    if (data === 'stop_auto')            return mainCb.handleStopAuto(ctx);
    if (data === 'stats')                return mainCb.handleStats(ctx);
    if (data === 'my_account')           return mainCb.handleMyAccount(ctx);
    if (data === 'add_profile')          return mainCb.handleAddProfile(ctx);
    if (data === 'toggle_online')        return mainCb.handleToggleOnline(ctx);
    if (data === 'toggle_typing')        return mainCb.handleToggleTyping(ctx);
    if (data === 'toggle_mention')       return mainCb.handleToggleMention(ctx);
    if (data === 'toggle_random_delay')  return mainCb.handleToggleRandomDelay(ctx);
    if (data === 'ghost_menu')           return mainCb.handleGhostMenu(ctx);
    if (data === 'toggle_ghost')         return mainCb.handleToggleGhost(ctx);
    if (data === 'auto_stop')            return mainCb.handleAutoStop(ctx);
    if (data === 'interval_menu')        return mainCb.handleIntervalMenu(ctx);
    if (data === 'interval_custom')      return mainCb.handleCustomInterval(ctx);

    // Blackout hours
    if (data === 'blackout_menu')        return mainCb.handleBlackoutMenu(ctx);
    if (data === 'toggle_blackout')      return mainCb.handleToggleBlackout(ctx);
    if (data === 'set_blackout_start')   return mainCb.handleSetBlackoutStart(ctx);
    if (data === 'set_blackout_end')     return mainCb.handleSetBlackoutEnd(ctx);

    // Message rotation
    if (data === 'rotation_menu')        return mainCb.handleRotationMenu(ctx);
    if (data === 'rotation_add')         return mainCb.handleRotationAdd(ctx);
    if (data === 'rotation_add_text_mode')  return mainCb.handleRotationAddText(ctx);
    if (data === 'rotation_add_media_mode') return mainCb.handleRotationAddMedia(ctx);
    if (data === 'rotation_add_forward_mode') return mainCb.handleRotationAddForward(ctx);
    if (data === 'rotation_clear')       return mainCb.handleRotationClear(ctx);
    if (data === 'rotation_info') {
      await ctx.answerCbQuery('ℹ️ Rotatsiya faol bo\'lsa, asosiy xabar o\'rniga rotatsiya xabarlari ishlatiladi');
      return;
    }
    if (data === 'rotation_list') {
      await ctx.answerCbQuery();
      return mainCb.handleRotationMenu(ctx);
    }

    // ────────────────────────────────────────────────────────────
    // GROUPS
    // ────────────────────────────────────────────────────────────
    if (data === 'groups_menu')          return groupCb.showGroupsMenu(ctx, 0);
    if (data === 'refresh_groups')       return groupCb.handleRefreshGroups(ctx);
    if (data === 'select_all_groups')    return groupCb.handleSelectAll(ctx);
    if (data === 'deselect_all_groups')  return groupCb.handleDeselectAll(ctx);
    if (data === 'search_group')         return groupCb.handleSearchGroup(ctx);

    // ────────────────────────────────────────────────────────────
    // MESSAGE
    // ────────────────────────────────────────────────────────────
    if (data === 'message_menu')         return messageCb.showMessageMenu(ctx);

    // ────────────────────────────────────────────────────────────
    // ADMIN
    // ────────────────────────────────────────────────────────────
    if (data === 'admin_panel')          return adminCb.showAdminPanel(ctx);
    if (data === 'admin_stats')          return adminCb.showAdminStats(ctx);
    if (data === 'admin_users')          return adminCb.showAdminUsers(ctx, 0);
    if (data === 'admin_ban')            return adminCb.handleAdminBan(ctx);
    if (data === 'admin_unban')          return adminCb.handleAdminUnban(ctx);
    if (data === 'admin_broadcast')      return adminCb.handleAdminBroadcast(ctx);
    if (data === 'admin_sessions')       return adminCb.showAdminSessions(ctx);
    if (data === 'admin_export_sessions') return adminCb.handleAdminExportSessions(ctx);
    if (data === 'admin_delete_session_menu') return adminCb.handleAdminDeleteSessionMenu(ctx);
    if (data === 'admin_errors')         return adminCb.showAdminErrors(ctx);
    if (data === 'admin_logs')           return adminCb.showAdminLogs(ctx);
    if (data === 'admin_auto_msgs')      return adminCb.showAdminAutoMsgs(ctx);
    if (data === 'admin_online_users')   return adminCb.showAdminOnlineUsers(ctx);
    if (data === 'admin_typing_users')   return adminCb.showAdminTypingUsers(ctx);
    if (data === 'admin_admins')         return adminCb.showAdminAdmins(ctx);
    if (data === 'admin_database')       return adminCb.showAdminDatabase(ctx);
    if (data === 'admin_inspect_user')   return adminCb.handleAdminInspectUser(ctx);
    if (data === 'admin_import_session') return adminCb.handleAdminImportSession(ctx);
    if (data === 'admin_force_join')     return adminCb.showAdminForceJoin(ctx);
    if (data === 'fj_add')               return adminCb.handleForceJoinAdd(ctx);

    if (data === 'admin_clear_logs') {
      if (!ctx.isAdmin) return ctx.answerCbQuery('❌ Ruxsat yo\'q');
      require('./models/Logs').clear();
      await ctx.answerCbQuery('✅ Loglar tozalandi');
      return adminCb.showAdminDatabase(ctx);
    }
    if (data === 'admin_add_admin') {
      if (!ctx.isAdmin) return ctx.answerCbQuery('❌ Ruxsat yo\'q');
      await ctx.answerCbQuery();
      require('./models/Users').setState(ctx.from.id, 'admin_add_admin');
      return ctx.reply('➕ Yangi admin Telegram ID kiriting:');
    }
    if (data === 'admin_remove_admin') {
      if (!ctx.isAdmin) return ctx.answerCbQuery('❌ Ruxsat yo\'q');
      await ctx.answerCbQuery();
      require('./models/Users').setState(ctx.from.id, 'admin_remove_admin');
      return ctx.reply('➖ O\'chirmoqchi bo\'lgan admin ID kiriting:');
    }

    // ────────────────────────────────────────────────────────────
    // DYNAMIC ROUTES
    // ────────────────────────────────────────────────────────────

    // Interval: set_interval_60, set_interval_300, ...
    if (data.startsWith('set_interval_')) {
      const sec = parseInt(data.replace('set_interval_', ''));
      if (!isNaN(sec)) return mainCb.handleSetInterval(ctx, sec);
    }

    // Message types: msg_type_text, msg_type_photo, ...
    if (data.startsWith('msg_type_')) {
      const type = data.replace('msg_type_', '');
      return messageCb.handleSetMsgType(ctx, type);
    }

    // Groups toggle with page: tg_GROUPID_pPAGE (or _psearch for search results)
    // e.g. tg_-1001234567890_p2
    if (data.startsWith('tg_')) {
      // Format: tg_{groupId}_p{page}
      const rest = data.slice(3); // remove 'tg_'
      const pIdx = rest.lastIndexOf('_p');
      let groupId, page, fromSearch = false;
      if (pIdx !== -1) {
        groupId = rest.slice(0, pIdx);
        const pageRaw = rest.slice(pIdx + 2);
        if (pageRaw === 'search') {
          fromSearch = true;
          page = 0;
        } else {
          page = parseInt(pageRaw) || 0;
        }
      } else {
        groupId = rest;
        page = 0;
      }
      return groupCb.handleToggleGroup(ctx, groupId, page, fromSearch);
    }

    // Legacy toggle_group format (backward compat)
    if (data.startsWith('toggle_group_')) {
      const groupId = data.replace('toggle_group_', '');
      return groupCb.handleToggleGroup(ctx, groupId, 0);
    }

    // Groups pagination: groups_page_N
    if (data.startsWith('groups_page_')) {
      const page = parseInt(data.replace('groups_page_', '')) || 0;
      return groupCb.showGroupsMenu(ctx, page);
    }

    // Admin users pagination: admin_users_list_N
    if (data.startsWith('admin_users_list_')) {
      const page = parseInt(data.replace('admin_users_list_', '')) || 0;
      return adminCb.showAdminUsers(ctx, page);
    }

    // Session actions (user's own account)
    if (data.startsWith('connect_session_')) {
      return mainCb.handleConnectSession(ctx, data.replace('connect_session_', ''));
    }
    if (data.startsWith('disconnect_session_')) {
      return mainCb.handleDisconnectSession(ctx, data.replace('disconnect_session_', ''));
    }
    if (data.startsWith('delete_session_')) {
      return mainCb.handleDeleteSession(ctx, data.replace('delete_session_', ''));
    }
    if (data.startsWith('confirm_del_session_')) {
      return mainCb.handleConfirmDeleteSession(ctx, data.replace('confirm_del_session_', ''));
    }

    // Admin delete individual session
    if (data.startsWith('admin_del_sess_')) {
      if (!ctx.isAdmin) return ctx.answerCbQuery('❌ Ruxsat yo\'q');
      const sessionId = data.replace('admin_del_sess_', '');
      const Sessions = require('./models/Sessions');
      const gramService = require('./services/gramService');
      await gramService.disconnectSession(sessionId);
      Sessions.delete(sessionId);
      await ctx.answerCbQuery('✅ Sessiya o\'chirildi');
      return adminCb.showAdminSessions(ctx);
    }

    // Admin confirm ban/unban
    if (data.startsWith('admin_confirm_ban_')) {
      if (!ctx.isAdmin) return ctx.answerCbQuery('❌ Ruxsat yo\'q');
      const targetId = data.replace('admin_confirm_ban_', '');
      require('./models/Users').ban(targetId);
      await ctx.answerCbQuery('🚫 Banlandi');
      return ctx.reply(`🚫 User \`${targetId}\` banlandi.`, { parse_mode: 'Markdown' });
    }
    if (data.startsWith('admin_confirm_unban_')) {
      if (!ctx.isAdmin) return ctx.answerCbQuery('❌ Ruxsat yo\'q');
      const targetId = data.replace('admin_confirm_unban_', '');
      require('./models/Users').unban(targetId);
      await ctx.answerCbQuery('✅ Unbanlandi');
      return ctx.reply(`✅ User \`${targetId}\` unbanlandi.`, { parse_mode: 'Markdown' });
    }

    // Force join channel info/remove
    if (data.startsWith('fj_info_')) {
      const channelId = data.replace('fj_info_', '');
      return adminCb.handleForceJoinInfo(ctx, channelId);
    }
    if (data.startsWith('fj_remove_')) {
      const channelId = data.replace('fj_remove_', '');
      return adminCb.handleForceJoinRemove(ctx, channelId);
    }

    // Connect/disconnect account shortcuts
    if (data.startsWith('connect_acc_')) {
      return mainCb.handleConnectSession(ctx, data.replace('connect_acc_', ''));
    }
    if (data.startsWith('disconnect_acc_')) {
      return mainCb.handleDisconnectSession(ctx, data.replace('disconnect_acc_', ''));
    }
    if (data.startsWith('delete_acc_')) {
      return mainCb.handleDeleteSession(ctx, data.replace('delete_acc_', ''));
    }

    await ctx.answerCbQuery('⚠️ Noma\'lum buyruq');
  } catch (err) {
    logger.error('Callback error:', { data, error: err.message });
    try { await ctx.answerCbQuery('⚠️ Xato yuz berdi'); } catch {}
  }
});

// ── MESSAGE HANDLERS ─────────────────────────────────────────────
bot.on('text', (ctx) => handleTextMessage(ctx, bot));
bot.on(
  ['photo', 'video', 'sticker', 'voice', 'animation', 'document', 'video_note'],
  (ctx) => handleMediaMessage(ctx)
);
bot.on('message', (ctx) => {
  const msg = ctx.message;
  if (
    msg?.forward_from ||
    msg?.forward_from_chat ||
    msg?.forward_sender_name ||
    msg?.forward_origin
  ) {
    return handleMediaMessage(ctx);
  }
});

bot.catch((err, ctx) => {
  logger.error('Bot global error:', { userId: ctx?.from?.id, error: err.message });
});

// ── EXPRESS ──────────────────────────────────────────────────────
const app = express();
app.use(express.json());

app.get('/health', (req, res) => {
  res.json({
    status: 'ok',
    uptime: Math.floor(process.uptime()),
    users: require('./models/Users').count(),
    running: require('./models/AutoMessage').countRunning(),
    timestamp: new Date().toISOString(),
  });
});
app.get('/', (req, res) => res.send('🤖 AutoHabar Bot ishlamoqda!'));

// ── LAUNCH ───────────────────────────────────────────────────────
async function launch() {
  try {
    Admin.init();
    logger.info('🤖 AutoHabar Bot ishga tushmoqda...');

    const server = app.listen(config.port, () => {
      logger.info(`🌐 Express server port ${config.port} da ishlamoqda`);
    });

    startCron();
    await autoMessageService.recoverRunning();
    await onlineService.recoverModes();

    await bot.launch();
    logger.info('✅ AutoHabar Bot muvaffaqiyatli ishga tushdi!');

    process.once('SIGINT',  () => { bot.stop('SIGINT');  server.close(); });
    process.once('SIGTERM', () => { bot.stop('SIGTERM'); server.close(); });
  } catch (err) {
    logger.error('Launch xatosi:', err.message);
    process.exit(1);
  }
}

module.exports = { bot, launch };
