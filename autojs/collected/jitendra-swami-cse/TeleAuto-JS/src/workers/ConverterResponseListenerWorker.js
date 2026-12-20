import fs from "fs";
import { NewMessage } from "telegram/events/index.js";
import ConversionBatch from "../models/ConversionBatchModel.js";
import Link from "../models/LinkModel.js";
import { createTelegramClient } from "../telegram/TelegramClientFactory.js";

const CONVERTER_BOT = "LinkConvertTeraAbot";

export async function startConverterResponseListenerWorker() {
  console.log("Converter Response Listener Worker Started");

  const sessionFiles = fs.readdirSync("sessions").filter(x => x.endsWith(".session"));
  if (!sessionFiles.length) return;

  const client = await createTelegramClient(`sessions/${sessionFiles[0]}`);
  await client.connect();

  client.addEventHandler(async (event) => {
    try {
      const chat = await event.message.getChat();
      const username = chat?.username || "";

      if (username.toLowerCase() !== CONVERTER_BOT.toLowerCase()) {
        return;
      }

      const text = event.message?.message || "";

      console.log("=== CONVERTER REPLY RECEIVED ===");
      console.log(`Message ID: ${event.message.id}`);
      console.log(text);

      const batch = await ConversionBatch.findOne({
        status: { $in: ["SENT", "WAITING_RESPONSE"] }
      }).sort({ createdAt: 1 });

      if (!batch) {
        console.log("No Active Batch Found");
        return;
      }

      console.log(`Active Batch Found: ${batch._id}`);

      batch.status = "WAITING_RESPONSE";
      batch.providerResponseMessageId = String(event.message.id);
      await batch.save();

      const links = await Link.find({ _id: { $in: batch.linkIds } });

      const map = {};
      links.forEach(x => map[String(x._id)] = x);

      let completed = 0;
      let failed = 0;
      const seen = new Set();

      const lines = text.split("\n");

      for (const line of lines) {
        const idMatch = line.match(/[a-f0-9]{24}/i);
        if (!idMatch) continue;

        const linkId = idMatch[0];
        seen.add(linkId);

        const link = map[linkId];
        if (!link) continue;

        const urls = line.match(/https?:\/\/[^\s|)]+/g) || [];
        const returnedUrl = urls.length ? urls[urls.length - 1] : "";

        if (!returnedUrl) {
          link.conversionStatus = "FAILED";
          link.convertedUrl = "invalidLink";
          failed++;
        } else if (returnedUrl.includes("1024terabox.com")) {
          link.conversionStatus = "COMPLETED";
          link.convertedUrl = returnedUrl;
          completed++;
        } else {
          link.conversionStatus = "FAILED";
          link.convertedUrl = "invalidLink";
          failed++;
        }

        await link.save();
      }

      for (const link of links) {
        const id = String(link._id);

        if (seen.has(id)) continue;

        link.conversionStatus = "FAILED";
        link.convertedUrl = "invalidLink";
        await link.save();
        failed++;
      }

      batch.status = "COMPLETED";
      await batch.save();

      console.log(`Completed Links: ${completed}`);
      console.log(`Failed Links: ${failed}`);
      console.log(`Batch Completed: ${batch._id}`);

    } catch (error) {
      console.log("Converter Response Parser Error:", error);
    }
  }, new NewMessage({}));
}
