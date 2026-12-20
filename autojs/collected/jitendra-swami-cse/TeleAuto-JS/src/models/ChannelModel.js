import mongoose from "mongoose";

const ChannelSchema = new mongoose.Schema({
  telegramChannelId: { type: String, required: true, unique: true },
  title: { type: String, required: true },
  type: {
    type: String,
    enum: ["SOURCE", "DESTINATION"],
    required: true
  },
  ownerAccountId: {
    type: mongoose.Schema.Types.ObjectId,
    ref: "Account",
    required: true
  },
  enabled: { type: Boolean, default: true }
}, { timestamps: true });

export default mongoose.model("Channel", ChannelSchema);
