import mongoose from "mongoose";

const LinkSchema = new mongoose.Schema({
  originalUrl: { type:String, required:true },
  normalizedUrl: { type:String, required:true, unique:true },
  sourceChannelId: mongoose.Schema.Types.ObjectId,
  conversionBatchId: mongoose.Schema.Types.ObjectId,
  conversionStatus:{type:String,default:"PENDING"},
  broadcastStatus:{type:String,default:"PENDING"}
},{timestamps:true});

export default mongoose.model("Link", LinkSchema);