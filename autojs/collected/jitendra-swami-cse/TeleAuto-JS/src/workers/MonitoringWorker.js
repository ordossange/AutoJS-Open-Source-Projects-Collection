
import { NewMessage } from "telegram/events/index.js";
import { AccountRepository } from "../repositories/AccountRepository.js";
import { ChannelRepository } from "../repositories/ChannelRepository.js";
import { createClient } from "../telegram/TelegramClientFactory.js";
import { extractLinks } from "../services/LinkExtractor.js";
import { normalizeLink } from "../services/LinkNormalizer.js";
import { MessageRepository } from "../repositories/MessageRepository.js";
import { LinkRepository } from "../repositories/LinkRepository.js";

function normalizeChannelId(value) {
  const str = String(value || "");
  return str.startsWith("-100") ? str.substring(4) : str;
}

export async function startMonitoringWorker() {
  console.log("Monitoring Worker Started");

  const accounts = (await AccountRepository.findAll())
    .filter(a => a.enabled && a.canMonitor && a.sessionFile);

  for (const account of accounts) {
    const client = await createClient(`sessions/${account._id}.session`);
    await client.connect();

    const channels = (await ChannelRepository.findByType("SOURCE"))
      .filter(c => String(c.ownerAccountId) === String(account._id));

    console.log(`Monitoring Account: ${account.name}`);

    for (const channel of channels) {
      console.log(`Monitoring Source: ${channel.title}`);
    }

    client.addEventHandler(async (event) => {
      const msg = event.message;
      if (!msg?.message) return;

      const eventChannelId = normalizeChannelId(
        event.message?.peerId?.channelId
      );

      const channel = channels.find(
        c => normalizeChannelId(c.telegramChannelId) === eventChannelId
      );

      if (!channel) return;

      console.log(`Message Received: ${channel.title}`);

      const links = extractLinks(msg.message);

      if (!links.length) return;

      await MessageRepository.create({
        telegramMessageId: msg.id,
        sourceChannelId: channel._id,
        messageBody: msg.message,
        extractedLinks: links,
        mediaId: "noMedia",
        receivedAt: new Date()
      });

      for (const link of links) {
        const normalized = normalizeLink(link);
        if (!normalized) continue;

        await LinkRepository.createIfNotExists({
          originalUrl: link,
          normalizedUrl: normalized,
          sourceChannelId: channel._id
        });
      }

      console.log(`Links Captured: ${links.length}`);
    }, new NewMessage({}));
  }
}
