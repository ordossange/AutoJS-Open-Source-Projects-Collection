import { AccountRepository } from "../repositories/AccountRepository.js";
import { login, getStatus } from "../telegram/SessionManager.js";

export async function telegramLogin(id) {
  const a = await AccountRepository.findById(id);
  if (!a) return console.log("Account not found");
  const r = await login(a);
  await AccountRepository.updateTelegramSession(id, r.sessionFile);
  console.log("Authenticated");
  console.log("Session Saved");
}

export async function telegramStatus(id) {
  const a = await AccountRepository.findById(id);
  if (!a) return console.log("Account not found");
  const me = await getStatus(a);
  if (!me) return console.log("NOT_AUTHENTICATED");
  console.log("Status: AUTHENTICATED");
  console.log("User ID:", me.id);
  console.log("Username:", me.username);
  console.log("Phone:", me.phone);
}
