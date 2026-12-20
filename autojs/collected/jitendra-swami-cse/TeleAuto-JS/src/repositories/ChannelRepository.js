import { ConfigStore } from "../config/ConfigStore.js";
import crypto from "crypto";

export const ChannelRepository = {
  async findByType(type) {
    return type === "SOURCE"
      ? ConfigStore.readSourceChannels()
      : ConfigStore.readDestinationChannels();
  },

  async addSource(data) {
    const items = ConfigStore.readSourceChannels();
    const obj = { _id: crypto.randomBytes(12).toString("hex"), ...data };
    items.push(obj);
    ConfigStore.writeSourceChannels(items);
    return obj;
  },

  async addDestination(data) {
    const items = ConfigStore.readDestinationChannels();
    const obj = { _id: crypto.randomBytes(12).toString("hex"), ...data };
    items.push(obj);
    ConfigStore.writeDestinationChannels(items);
    return obj;
  }
};