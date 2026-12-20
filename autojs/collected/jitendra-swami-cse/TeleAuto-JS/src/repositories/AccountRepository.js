import { ConfigStore } from "../config/ConfigStore.js";
import crypto from "crypto";

export const AccountRepository = {
  async findAll() {
    return ConfigStore.readAccounts();
  },

  async findById(id) {
    return ConfigStore.readAccounts().find(a => a._id === id) || null;
  },

  async create(data) {
    const accounts = ConfigStore.readAccounts();
    const account = {
      _id: crypto.randomBytes(12).toString("hex"),
      enabled: true,
      sessionFile: "",
      telegramStatus: "NOT_AUTHENTICATED",
      ...data
    };
    accounts.push(account);
    ConfigStore.writeAccounts(accounts);
    return account;
  },

  async updateTelegramSession(id, sessionFile) {
    const items = ConfigStore.readAccounts();
    const a = items.find(x => x._id === id);
    if (!a) return null;

    a.sessionFile = sessionFile;
    a.telegramStatus = "AUTHENTICATED";

    ConfigStore.writeAccounts(items);
    return a;
  },

  async enable(id) {
    const items = ConfigStore.readAccounts();
    const a = items.find(x => x._id === id);
    if (a) a.enabled = true;
    ConfigStore.writeAccounts(items);
  },

  async disable(id) {
    const items = ConfigStore.readAccounts();
    const a = items.find(x => x._id === id);
    if (a) a.enabled = false;
    ConfigStore.writeAccounts(items);
  }
};