const { TelegramClient } = require('telegram');
const { StringSession } = require('telegram/sessions');
const { Api } = require('telegram');
const { NewMessage } = require('telegram/events');
const config = require('../config');
const Sessions = require('../models/Sessions');
const logger = require('../utils/logger');
const { sleep } = require('../utils/helpers');

const activeClients = new Map();

async function createClient(sessionString = '') {
  const stringSession = new StringSession(sessionString || '');
  const client = new TelegramClient(
    stringSession,
    config.telegram.apiId,
    config.telegram.apiHash,
    {
      connectionRetries: 5,
      autoReconnect: true,
      retryDelay: 3000,
      requestRetries: 3,
      useWSS: false,
    }
  );
  return client;
}

async function connectSession(userId, sessionId) {
  try {
    const sessionData = Sessions.findById(sessionId);
    if (!sessionData) throw new Error('Sessiya topilmadi');

    if (activeClients.has(sessionId)) {
      const existing = activeClients.get(sessionId);
      try {
        if (existing.connected && await existing.isUserAuthorized()) {
          Sessions.setConnected(sessionId, true);
          return existing;
        }
      } catch {}
      try { await existing.disconnect(); } catch {}
      activeClients.delete(sessionId);
    }

    const client = await createClient(sessionData.sessionString);
    await client.connect();

    if (!await client.isUserAuthorized()) {
      await client.disconnect();
      throw new Error('Sessiya yaroqsiz. Qayta kirish kerak.');
    }

    activeClients.set(sessionId, client);
    Sessions.setConnected(sessionId, true);
    logger.info(`Session connected: ${sessionId}`);
    return client;
  } catch (err) {
    Sessions.setConnected(sessionId, false);
    logger.error(`Session connect failed ${sessionId}:`, err.message);
    throw err;
  }
}

async function disconnectSession(sessionId) {
  const client = activeClients.get(sessionId);
  if (client) {
    try { await client.disconnect(); } catch {}
    activeClients.delete(sessionId);
  }
  Sessions.setConnected(sessionId, false);
}

async function getClient(sessionId) {
  const client = activeClients.get(sessionId);
  if (!client) return null;
  try {
    if (client.connected) return client;
    // connected may be stale — try a lightweight check
    await client.isUserAuthorized();
    return client;
  } catch {
    return null;
  }
}

async function ensureClient(userId, sessionId) {
  let client = await getClient(sessionId);
  if (!client) {
    client = await connectSession(userId, sessionId);
  }
  return client;
}

async function getUserGroups(client) {
  const groups = [];
  try {
    const dialogs = await client.getDialogs({ limit: 300 });
    for (const dialog of dialogs) {
      const entity = dialog.entity;
      if (!entity) continue;
      if (
        entity.className === 'Chat' ||
        (entity.className === 'Channel' && entity.megagroup)
      ) {
        const rawId = entity.id?.valueOf ? entity.id.valueOf() : entity.id;
        groups.push({
          id: String(rawId),
          title: entity.title || 'Nomsiz',
          username: entity.username || null,
          memberCount: entity.participantsCount || 0,
        });
      }
    }
  } catch (err) {
    logger.error('Get groups error:', err.message);
  }
  return groups;
}

// Bot API entities → MTProto entities (premium emoji support)
function convertBotApiEntities(entities) {
  if (!entities || !entities.length) return undefined;
  const result = [];
  for (const e of entities) {
    try {
      switch (e.type) {
        case 'bold':
          result.push(new Api.MessageEntityBold({ offset: e.offset, length: e.length }));
          break;
        case 'italic':
          result.push(new Api.MessageEntityItalic({ offset: e.offset, length: e.length }));
          break;
        case 'underline':
          result.push(new Api.MessageEntityUnderline({ offset: e.offset, length: e.length }));
          break;
        case 'strikethrough':
          result.push(new Api.MessageEntityStrike({ offset: e.offset, length: e.length }));
          break;
        case 'code':
          result.push(new Api.MessageEntityCode({ offset: e.offset, length: e.length }));
          break;
        case 'pre':
          result.push(new Api.MessageEntityPre({ offset: e.offset, length: e.length, language: e.language || '' }));
          break;
        case 'text_link':
          result.push(new Api.MessageEntityTextUrl({ offset: e.offset, length: e.length, url: e.url }));
          break;
        case 'spoiler':
          result.push(new Api.MessageEntitySpoiler({ offset: e.offset, length: e.length }));
          break;
        case 'custom_emoji':
          if (e.custom_emoji_id) {
            result.push(new Api.MessageEntityCustomEmoji({
              offset: e.offset,
              length: e.length,
              documentId: BigInt(e.custom_emoji_id),
            }));
          }
          break;
        default:
          break;
      }
    } catch {}
  }
  return result.length > 0 ? result : undefined;
}

async function sendMessage(client, groupId, options = {}) {
  try {
    let peer;
    try {
      peer = await client.getEntity(groupId);
    } catch {
      const numId = parseInt(groupId);
      if (!isNaN(numId)) {
        peer = await client.getEntity(numId < 0 ? numId : -numId);
      } else {
        throw new Error('Peer topilmadi');
      }
    }

    const type = options.type || 'text';

    if (type === 'forward' || type === 'channel_post') {
      if (!options.fromId || !options.messageId) {
        throw new Error('Forward uchun fromId va messageId kerak');
      }
      let fromPeer;
      try {
        fromPeer = await client.getEntity(options.fromId);
      } catch {
        const numId = parseInt(options.fromId);
        fromPeer = await client.getEntity(numId);
      }
      await client.forwardMessages(peer, {
        messages: [parseInt(options.messageId)],
        fromPeer,
      });
      return true;
    }

    if (type === 'text') {
      let text = options.text || 'AutoHabar';
      if (options.mentionAll) {
        try {
          const parts = await client.getParticipants(peer, { limit: 30 });
          const mentions = parts
            .filter(p => p.username)
            .slice(0, 15)
            .map(p => `@${p.username}`)
            .join(' ');
          if (mentions) text += '\n' + mentions;
        } catch {}
      }

      // Premium emoji uchun entities
      let formattingEntities;
      if (options.entities) {
        let rawEntities = options.entities;
        if (typeof rawEntities === 'string') {
          try { rawEntities = JSON.parse(rawEntities); } catch { rawEntities = []; }
        }
        formattingEntities = convertBotApiEntities(rawEntities);
      }

      if (formattingEntities && formattingEntities.length > 0) {
        await client.sendMessage(peer, {
          message: text,
          formattingEntities,
        });
      } else {
        await client.sendMessage(peer, { message: text, parseMode: 'html' });
      }
      return true;
    }

    if (type === 'photo' && options.media) {
      await client.sendFile(peer, {
        file: options.media,
        caption: options.text || '',
        parseMode: 'html',
      });
      return true;
    }

    if (type === 'video' && options.media) {
      await client.sendFile(peer, {
        file: options.media,
        caption: options.text || '',
        parseMode: 'html',
        attributes: [new Api.DocumentAttributeVideo({ duration: 0, w: 0, h: 0 })],
      });
      return true;
    }

    if (type === 'sticker' && options.media) {
      await client.sendFile(peer, { file: options.media });
      return true;
    }

    if (type === 'voice' && options.media) {
      await client.sendFile(peer, { file: options.media, voiceNote: true });
      return true;
    }

    if (type === 'gif' && options.media) {
      await client.sendFile(peer, { file: options.media });
      return true;
    }

    // Default: send as text
    await client.sendMessage(peer, { message: options.text || 'AutoHabar', parseMode: 'html' });
    return true;
  } catch (err) {
    logger.warn(`Send error to ${groupId}: ${err.message}`);
    throw err;
  }
}

async function setOnlineStatus(client, online = true) {
  try {
    await client.invoke(new Api.account.UpdateStatus({ offline: !online }));
  } catch (err) {
    logger.warn('Online status error:', err.message);
  }
}

async function sendTypingAction(client, peer) {
  try {
    await client.invoke(
      new Api.messages.SetTyping({
        peer,
        action: new Api.SendMessageTypingAction(),
      })
    );
  } catch {}
}

// ── AUTO-TYPING: shaxsiy chatga xabar kelganda darhol 5 soniya
// "yozmoqda..." ko'rsatish. Guruhlarda ISHLAMAYDI — faqat 1:1 chatlar.
const autoTypingHandlers = new Map(); // sessionId -> { client, handler }

async function startAutoTyping(sessionId) {
  if (autoTypingHandlers.has(sessionId)) return;
  const client = await getClient(sessionId);
  if (!client) return;

  const handler = async (event) => {
    try {
      const message = event.message;
      if (!message) return;
      // FAQAT shaxsiy (1:1) chatlar — guruh/kanal/superguruhda ishlamaydi
      if (!message.isPrivate) return;
      if (message.out) return; // o'zi yuborgan xabarga reaksiya bermaymiz

      const peer = await message.getInputChat().catch(() => null) || message.peerId;
      await sendTypingAction(client, peer);
      // 5 soniyadan keyin avtomatik to'xtaydi (Telegram klientlari typing
      // holatini ~5-6 soniya saqlaydi, shuning uchun qayta yuborish shart emas)
    } catch (err) {
      logger.warn(`AutoTyping handler error: ${err.message}`);
    }
  };

  client.addEventHandler(handler, new NewMessage({}));
  autoTypingHandlers.set(sessionId, { client, handler });
  logger.info(`Auto-typing (DM only) started: ${sessionId}`);
}

function stopAutoTyping(sessionId) {
  const entry = autoTypingHandlers.get(sessionId);
  if (entry) {
    try { entry.client.removeEventHandler(entry.handler, new NewMessage({})); } catch {}
    autoTypingHandlers.delete(sessionId);
  }
  logger.info(`Auto-typing stopped: ${sessionId}`);
}

// ── GHOST MODE ───────────────────────────────────────────────────
// 1) Online/Last-seen holatini "Hech kim" ko'rmaydigan qilib sozlash
// 2) O'qilganlik belgisi (2 ta ✔) chiqmasligi uchun kiruvchi xabarlarni
//    avtomatik "o'qilgan" deb belgilamaslik (markAsRead chaqirmaslik)
async function enableGhostMode(client) {
  try {
    // Last seen & online — faqat o'ziga ko'rinadigan qilib sozlash
    await client.invoke(
      new Api.account.SetPrivacy({
        key: new Api.InputPrivacyKeyStatusTimestamp({}),
        rules: [new Api.InputPrivacyValueDisallowAll({})],
      })
    );
    logger.info('Ghost mode: last seen/online yashirildi');
    return true;
  } catch (err) {
    logger.warn(`Ghost mode privacy sozlash xatosi: ${err.message}`);
    throw err;
  }
}

async function disableGhostMode(client) {
  try {
    // Odatiy holatga qaytarish: hammaga ko'rinadigan qilib qo'yish
    await client.invoke(
      new Api.account.SetPrivacy({
        key: new Api.InputPrivacyKeyStatusTimestamp({}),
        rules: [new Api.InputPrivacyValueAllowAll({})],
      })
    );
    logger.info('Ghost mode o\'chirildi, online holat qayta yoqildi');
    return true;
  } catch (err) {
    logger.warn(`Ghost mode o'chirish xatosi: ${err.message}`);
    throw err;
  }
}

// Ghost-mode yoniq bo'lganda kiruvchi xabarlarni avtomatik o'qilgan deb
// belgilamaslik uchun ishlatiladigan flag — chaqiruvchi kod (masalan
// avtomatik "xabarni ko'rish" funksiyalari) shu flagni tekshiradi va
// ReadHistory/markAsRead so'rovlarini o'tkazib yuboradi.
const ghostModeSessions = new Set();
function setGhostModeFlag(sessionId, enabled) {
  if (enabled) ghostModeSessions.add(sessionId);
  else ghostModeSessions.delete(sessionId);
}
function isGhostModeEnabled(sessionId) {
  return ghostModeSessions.has(sessionId);
}

async function getTypingPeers(client, groupIds = []) {
  const peers = [];
  for (const gid of groupIds.slice(0, 10)) {
    try {
      const peer = await client.getEntity(gid);
      peers.push(peer);
    } catch {}
  }
  return peers;
}

// Shaxsiy chat (DM) peer larni olish — typing mode uchun
async function getPrivateChatPeers(client, limit = 10) {
  const peers = [];
  try {
    const dialogs = await client.getDialogs({ limit: 50 });
    for (const dialog of dialogs) {
      const entity = dialog.entity;
      if (!entity) continue;
      if (entity.className === 'User' && !entity.bot && !entity.self) {
        peers.push(entity);
        if (peers.length >= limit) break;
      }
    }
  } catch (err) {
    logger.warn('getPrivateChatPeers error:', err.message);
  }
  return peers;
}

async function loginWithPhone(phoneNumber) {
  const client = await createClient('');
  await client.connect();
  const sendCode = await client.invoke(
    new Api.auth.SendCode({
      phoneNumber,
      apiId: config.telegram.apiId,
      apiHash: config.telegram.apiHash,
      settings: new Api.CodeSettings({}),
    })
  );
  return { client, phoneCodeHash: sendCode.phoneCodeHash };
}

async function confirmCode(client, phoneNumber, phoneCodeHash, code, password = null) {
  try {
    await client.invoke(
      new Api.auth.SignIn({
        phoneNumber,
        phoneCodeHash,
        phoneCode: String(code),
      })
    );
  } catch (err) {
    if (
      err.errorMessage === 'SESSION_PASSWORD_NEEDED' ||
      err.message?.includes('SESSION_PASSWORD_NEEDED')
    ) {
      if (!password) throw new Error('SESSION_PASSWORD_NEEDED');
      const { computeCheck } = require('telegram/Password');
      const pwdInfo = await client.invoke(new Api.account.GetPassword());
      const inputCheck = await computeCheck(pwdInfo, password);
      await client.invoke(new Api.auth.CheckPassword({ password: inputCheck }));
    } else {
      throw err;
    }
  }
  return client.session.save();
}

module.exports = {
  createClient,
  connectSession,
  disconnectSession,
  getClient,
  ensureClient,
  getUserGroups,
  sendMessage,
  setOnlineStatus,
  sendTypingAction,
  getTypingPeers,
  getPrivateChatPeers,
  convertBotApiEntities,
  loginWithPhone,
  confirmCode,
  activeClients,
  startAutoTyping,
  stopAutoTyping,
  enableGhostMode,
  disableGhostMode,
  setGhostModeFlag,
  isGhostModeEnabled,
};
