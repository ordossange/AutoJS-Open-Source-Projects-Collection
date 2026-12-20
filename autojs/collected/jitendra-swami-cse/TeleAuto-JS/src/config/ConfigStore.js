import fs from "fs";
import path from "path";

const CONFIG_DIR = path.resolve("config");

function readJson(file) {
  const fullPath = path.join(CONFIG_DIR, file);
  if (!fs.existsSync(fullPath)) return [];
  return JSON.parse(fs.readFileSync(fullPath, "utf8"));
}

function writeJson(file, data) {
  fs.writeFileSync(path.join(CONFIG_DIR, file), JSON.stringify(data, null, 2));
}

export const ConfigStore = {
  readAccounts: () => readJson("accounts.json"),
  writeAccounts: (v) => writeJson("accounts.json", v),
  readSourceChannels: () => readJson("source-channels.json"),
  writeSourceChannels: (v) => writeJson("source-channels.json", v),
  readDestinationChannels: () => readJson("destination-channels.json"),
  writeDestinationChannels: (v) => writeJson("destination-channels.json", v)
};
