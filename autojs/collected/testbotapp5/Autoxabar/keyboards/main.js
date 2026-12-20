const { Markup } = require('telegraf');

// ── Bot API 9.4+ rangli tugma helper ────────────────────────────
// style: 'primary' (ko'k) | 'success' (yashil) | 'danger' (qizil)
const btn = (text, callback_data, style) =>
  style ? { text, callback_data, style } : { text, callback_data };

const mainMenu = (isAdmin = false) =>
  Markup.inlineKeyboard([
    [
      btn('➕ Akkaunt ulash', 'add_profile', 'success'),
      btn('📱 Mening akkauntim', 'my_account'),
    ],
    [
      btn('👥 Guruhlar', 'groups_menu'),
      btn('📝 Xabar', 'message_menu'),
    ],
    [
      btn('🚀 Boshqaruv', 'control_panel', 'primary'),
      btn('📊 Statistika', 'stats'),
    ],
    [
      btn('⏰ Taqiqlangan soatlar', 'blackout_menu'),
      btn('🔄 Xabar rotatsiyasi', 'rotation_menu'),
    ],
    ...(isAdmin ? [[btn('🧑‍💻 Admin Panel', 'admin_panel', 'primary')]] : []),
  ]);

const controlPanel = (autoMsg, session) =>
  Markup.inlineKeyboard([
    [
      btn(
        autoMsg?.isRunning ? '⏹ To\'xtatish' : '▶️ Ishga tushirish',
        autoMsg?.isRunning ? 'stop_auto' : 'start_auto',
        autoMsg?.isRunning ? 'danger' : 'success'
      ),
      btn('📊 Statistika', 'stats'),
    ],
    [
      btn('⏱ Interval', 'interval_menu'),
      btn('⏰ Avto-o\'chish', 'auto_stop'),
    ],
    [
      btn(`💬 Mention: ${autoMsg?.mentionAll ? '✅' : '❌'}`, 'toggle_mention', autoMsg?.mentionAll ? 'success' : undefined),
      btn(`🌐 24/7 Online: ${session?.onlineMode ? '✅' : '❌'}`, 'toggle_online', session?.onlineMode ? 'success' : undefined),
    ],
    [
      btn(`⌨️ Typing: ${session?.typingMode ? '✅' : '❌'}`, 'toggle_typing', session?.typingMode ? 'success' : undefined),
      btn(`🎲 Random: ${autoMsg?.randomDelay ? '✅' : '❌'}`, 'toggle_random_delay', autoMsg?.randomDelay ? 'success' : undefined),
    ],
    [
      btn(`👻 Ghost Mode: ${session?.ghostMode ? '✅ Yoniq' : '❌ O\'chiq'}`, 'ghost_menu', session?.ghostMode ? 'success' : undefined),
    ],
    [
      btn('📝 Xabar', 'message_menu'),
      btn('👥 Guruhlar', 'groups_menu'),
    ],
    [btn('🔙 Orqaga', 'main_menu')],
  ]);

const groupsMenu = (groups, page = 0, perPage = 8) => {
  const start = page * perPage;
  const slice = groups.slice(start, start + perPage);
  const buttons = slice.map(g => [
    btn(
      `${g.isSelected ? '✅' : '⬜'} ${g.title.substring(0, 28)}`,
      // Include page so after toggle we return to the same page
      `tg_${g.groupId}_p${page}`,
      g.isSelected ? 'success' : undefined
    ),
  ]);
  const nav = [];
  if (page > 0) nav.push(btn('◀️ Oldingi', `groups_page_${page - 1}`, 'primary'));
  if (start + perPage < groups.length) nav.push(btn('Keyingi ▶️', `groups_page_${page + 1}`, 'primary'));
  if (nav.length) buttons.push(nav);
  buttons.push([
    btn('✅ Hammasini tanlash', 'select_all_groups', 'success'),
    btn('❌ Bekor qilish', 'deselect_all_groups', 'danger'),
  ]);
  buttons.push([
    btn('🔄 Yangilash', 'refresh_groups', 'primary'),
    btn('🔍 Qidirish', 'search_group'),
  ]);
  buttons.push([btn('🔙 Orqaga', 'main_menu')]);
  return Markup.inlineKeyboard(buttons);
};

const messageTypeMenu = () =>
  Markup.inlineKeyboard([
    [
      btn('📝 Matn', 'msg_type_text'),
      btn('🖼 Rasm + Matn', 'msg_type_photo'),
    ],
    [
      btn('🎥 Video + Matn', 'msg_type_video'),
      btn('↩️ Forward', 'msg_type_forward'),
    ],
    [
      btn('🎭 Sticker', 'msg_type_sticker'),
      btn('🎙 Voice', 'msg_type_voice'),
    ],
    [
      btn('🎞 GIF', 'msg_type_gif'),
      btn('📢 Kanal Post', 'msg_type_channel_post'),
    ],
    [btn('🔙 Orqaga', 'control_panel')],
  ]);

const intervalMenu = () =>
  Markup.inlineKeyboard([
    [
      btn('1 daqiqa', 'set_interval_60'),
      btn('5 daqiqa', 'set_interval_300'),
    ],
    [
      btn('10 daqiqa', 'set_interval_600'),
      btn('15 daqiqa', 'set_interval_900'),
    ],
    [
      btn('30 daqiqa', 'set_interval_1800'),
      btn('1 soat', 'set_interval_3600'),
    ],
    [btn('⌨️ Custom vaqt', 'interval_custom', 'primary')],
    [btn('🔙 Orqaga', 'control_panel')],
  ]);

const myAccountMenu = (session) =>
  Markup.inlineKeyboard([
    ...(session
      ? [
          [
            btn(
              session.isConnected ? '🔓 Uzish' : '🔌 Ulash',
              session.isConnected ? `disconnect_acc_${session.id}` : `connect_acc_${session.id}`,
              session.isConnected ? 'danger' : 'success'
            ),
            btn('🗑 O\'chirish', `delete_acc_${session.id}`, 'danger'),
          ],
        ]
      : []),
    [btn('➕ Yangi akkaunt ulash', 'add_profile', 'success')],
    [btn('🔙 Orqaga', 'main_menu')],
  ]);

const backButton = (target = 'main_menu') =>
  Markup.inlineKeyboard([[btn('🔙 Orqaga', target)]]);

const confirmMenu = (yesAction, noAction = 'main_menu') =>
  Markup.inlineKeyboard([
    [
      btn('✅ Ha, tasdiqlash', yesAction, 'success'),
      btn('❌ Yo\'q', noAction, 'danger'),
    ],
  ]);

const blackoutMenu = (autoMsg) =>
  Markup.inlineKeyboard([
    [
      btn(
        `⏰ Taqiqlangan soatlar: ${autoMsg?.blackoutEnabled ? '✅ Yoniq' : '❌ O\'chiq'}`,
        'toggle_blackout',
        autoMsg?.blackoutEnabled ? 'success' : undefined
      ),
    ],
    [btn('🕐 Boshlanish soati', 'set_blackout_start')],
    [btn('🕑 Tugash soati', 'set_blackout_end')],
    [btn('🔙 Orqaga', 'main_menu')],
  ]);

const rotationAddMenu = () =>
  Markup.inlineKeyboard([
    [btn('📝 Matn qo\'shish', 'rotation_add_text_mode', 'primary')],
    [btn('🖼 Media qo\'shish', 'rotation_add_media_mode', 'primary')],
    [btn('↩️ Forward qo\'shish', 'rotation_add_forward_mode', 'primary')],
    [btn('🔙 Orqaga', 'rotation_menu')],
  ]);

const rotationMenu = (rotations = []) =>
  Markup.inlineKeyboard([
    [btn(`📋 Xabarlar: ${rotations.length} ta`, 'rotation_list')],
    [btn('➕ Xabar qo\'shish', 'rotation_add', 'success')],
    [btn('🗑 Hammasini tozalash', 'rotation_clear', 'danger')],
    [
      btn(
        `🔄 Rotatsiya: ${rotations.length > 0 ? '✅ Faol' : '❌ Xabar yo\'q'}`,
        'rotation_info',
        rotations.length > 0 ? 'success' : undefined
      ),
    ],
    [btn('🔙 Orqaga', 'main_menu')],
  ]);

module.exports = {
  mainMenu,
  controlPanel,
  groupsMenu,
  messageTypeMenu,
  intervalMenu,
  myAccountMenu,
  backButton,
  confirmMenu,
  blackoutMenu,
  rotationMenu,
  rotationAddMenu,
};
