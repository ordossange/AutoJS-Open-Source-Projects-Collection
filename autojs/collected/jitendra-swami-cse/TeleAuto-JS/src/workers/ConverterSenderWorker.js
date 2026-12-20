import fs from "fs";
import ConversionBatch from "../models/ConversionBatchModel.js";
import Link from "../models/LinkModel.js";
import { createTelegramClient } from "../telegram/TelegramClientFactory.js";

const CONVERTER_BOT = "LinkConvertTeraAbot";

export async function startConverterSenderWorker() {
  console.log("Converter Sender Worker Started");

  setInterval(async () => {
    try {
      const active = await ConversionBatch.findOne({
        status: { $in: ["SENT", "WAITING_RESPONSE", "CREATED"] }
      });

      if (active?.status !== "CREATED") return;

      const sessionFiles = fs.readdirSync("sessions").filter(x => x.endsWith(".session"));
      if (!sessionFiles.length) return;

      const client = await createTelegramClient(`sessions/${sessionFiles[0]}`);
      await client.connect();

      const links = await Link.find({ _id: { $in: active.linkIds } });

      const messageText = links.map((x, i) =>
        `${i + 1}. - ${x._id} - ${x.originalUrl} |`
      ).join("\n");

      const sentMessage = await client.sendMessage(CONVERTER_BOT, {
        message: messageText
      });

      await Link.updateMany(
        { _id: { $in: active.linkIds } },
        { $set: { conversionStatus: "BATCH_SENT" } }
      );

      active.status = "SENT";
      active.requestMessageId = String(sentMessage.id);
      await active.save();

      console.log(`Batch Sent To Converter: ${active._id}`);
      console.log(`Telegram Message ID: ${sentMessage.id}`);

    } catch (error) {
      console.log("Converter Sender Error:", error.message);
    }
  }, 10000);
}
