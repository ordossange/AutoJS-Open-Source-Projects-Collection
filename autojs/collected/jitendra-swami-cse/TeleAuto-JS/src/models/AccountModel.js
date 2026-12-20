import mongoose from "mongoose";
const AccountSchema=new mongoose.Schema({name:String,phone:String,enabled:{type:Boolean,default:true},canMonitor:Boolean,canConvert:Boolean,canBroadcast:Boolean,sessionFile:{type:String,default:""},telegramStatus:{type:String,enum:["NOT_AUTHENTICATED","AUTHENTICATED","DISCONNECTED"],default:"NOT_AUTHENTICATED"}},{timestamps:true});
export default mongoose.model("Account",AccountSchema);
