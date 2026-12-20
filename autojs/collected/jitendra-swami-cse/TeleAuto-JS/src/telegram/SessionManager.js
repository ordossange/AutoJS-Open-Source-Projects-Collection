import fs from "fs";
import readline from "readline/promises";
import { createClient } from "./TelegramClientFactory.js";

export async function login(account) {
  const p = `sessions/${account._id}.session`;
  const c = await createClient(p);
  const rl = readline.createInterface({ input: process.stdin, output: process.stdout });

  await c.start({
    phoneNumber: async () => account.phone,
    phoneCode: async () => await rl.question("Telegram Code: "),
    password: async () => await rl.question("2FA Password: "),
    onError: console.log
  });

  fs.writeFileSync(p, c.session.save(), "utf8");
  rl.close();
  return { sessionFile: `${account._id}.session` };
}

export async function getStatus(account) {
  const p = `sessions/${account._id}.session`;
  if (!fs.existsSync(p)) return null;
  const c = await createClient(p);
  await c.connect();
  return await c.getMe();
}
