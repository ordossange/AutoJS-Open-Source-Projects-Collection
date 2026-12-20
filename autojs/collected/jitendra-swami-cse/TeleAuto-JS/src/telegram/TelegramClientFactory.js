import { TelegramClient } from "telegram";
import { StringSession } from "telegram/sessions/index.js";
import fs from "fs";
import dotenv from "dotenv";
dotenv.config();
export async function createClient(sessionPath) {
  let s = "";
  if (fs.existsSync(sessionPath)) s = fs.readFileSync(sessionPath, "utf8");
  return new TelegramClient(new StringSession(s), Number(process.env.TELEGRAM_API_ID), process.env.TELEGRAM_API_HASH, { connectionRetries: 5 });
}

export async function createTelegramClient(sessionFilePath) {
  let sessionString = "";

  if (fs.existsSync(sessionFilePath)) {
    sessionString = fs.readFileSync(sessionFilePath, "utf8");
  }

  return new TelegramClient(new StringSession(sessionString), Number(process.env.TELEGRAM_API_ID), process.env.TELEGRAM_API_HASH, {
    connectionRetries: 5,
  });
}
