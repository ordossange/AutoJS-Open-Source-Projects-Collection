import mongoose from "mongoose";

const MessageSchema = new mongoose.Schema({
  telegramMessageId: Number,
  sourceChannelId: mongoose.Schema.Types.ObjectId,
  messageBody: String,
  extractedLinks: [String],
  mediaId: String,
  receivedAt: Date
},{timestamps:true});

export default mongoose.model("Message", MessageSchema);