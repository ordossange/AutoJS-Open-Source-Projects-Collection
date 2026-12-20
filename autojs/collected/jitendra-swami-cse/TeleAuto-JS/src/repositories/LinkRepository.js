import Link from "../models/LinkModel.js";

export const LinkRepository = {
  async createIfNotExists(data){
    const existing = await Link.findOne({ normalizedUrl:data.normalizedUrl });
    if(existing) return existing;
    return Link.create(data);
  }
};