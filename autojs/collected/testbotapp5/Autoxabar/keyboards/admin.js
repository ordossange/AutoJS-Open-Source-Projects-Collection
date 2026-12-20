const { Markup } = require('telegraf');

const btn = (text, callback_data, style) =>
  style ? { text, callback_data, style } : { text, callback_data };

const adminPanel = () =>
  Markup.inlineKeyboard([
    [
      btn('👥 Userlar', 'admin_users', 'primary'),
      btn('📊 Statistika', 'admin_stats', 'primary'),
    ],
    [
      btn('🚫 Ban', 'admin_ban', 'danger'),
      btn('✅ Unban', 'admin_unban', 'success'),
    ],
    [
      btn('📢 Broadcast', 'admin_broadcast'),
      btn('🧑‍💻 Adminlar', 'admin_admins'),
    ],
    [
      btn('📂 Sessiyalar', 'admin_sessions'),
      btn('📥 Import Sessiya', 'admin_import_session'),
    ],
    [
      btn('📤 Export Sessiyalar', 'admin_export_sessions'),
      btn('🗑 Sessiya o\'chirish', 'admin_delete_session_menu', 'danger'),
    ],
    [
      btn('🤖 Aktiv botlar', 'admin_auto_msgs'),
      btn('🌐 Online users', 'admin_online_users'),
    ],
    [
      btn('⌨️ Typing users', 'admin_typing_users'),
      btn('🔍 User tekshirish', 'admin_inspect_user'),
    ],
    [
      btn('📡 Majburiy kanallar', 'admin_force_join'),
      btn('⚠️ Xatolar', 'admin_errors', 'danger'),
    ],
    [
      btn('📋 Loglar', 'admin_logs'),
      btn('💾 Database', 'admin_database'),
    ],
    [btn('🔙 Orqaga', 'main_menu')],
  ]);

const adminBack = () =>
  Markup.inlineKeyboard([[btn('🔙 Admin panel', 'admin_panel')]]);

const forceJoinMenu = (channels) => {
  const buttons = channels.map(ch => [
    btn(
      `📢 ${ch.title.substring(0, 25)} (${ch.joinCount})`,
      `fj_info_${ch.channelId}`
    ),
  ]);
  buttons.push([btn('➕ Kanal qo\'shish', 'fj_add', 'success')]);
  buttons.push([btn('🔙 Admin panel', 'admin_panel')]);
  return Markup.inlineKeyboard(buttons);
};

const forceJoinChannelMenu = (channelId) =>
  Markup.inlineKeyboard([
    [btn('🗑 Kanaldan o\'chirish', `fj_remove_${channelId}`, 'danger')],
    [btn('🔙 Majburiy kanallar', 'admin_force_join')],
  ]);

module.exports = { adminPanel, adminBack, forceJoinMenu, forceJoinChannelMenu };
