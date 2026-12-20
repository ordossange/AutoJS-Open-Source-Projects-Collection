
import mongoose from "mongoose";

const ConversionBatchSchema = new mongoose.Schema({
  status: { type: String, default: "CREATED" },
  linkIds: [{ type: mongoose.Schema.Types.ObjectId }],
  totalLinks: { type: Number, default: 0 },
  requestMessageId: { type: String, default: "" },
  providerResponseMessageId: { type: String, default: "" },
  createdAt: { type: Date, default: Date.now }
});

export default mongoose.model("ConversionBatch", ConversionBatchSchema);
