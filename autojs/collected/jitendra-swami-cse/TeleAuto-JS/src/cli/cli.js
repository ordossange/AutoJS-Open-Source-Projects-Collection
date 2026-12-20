import { Command } from "commander";
import { AccountRepository } from "../repositories/AccountRepository.js";
import { ChannelRepository } from "../repositories/ChannelRepository.js";
import { telegramLogin, telegramStatus } from "./telegramCommands.js";

const program = new Command();

program.command("account:list").action(async()=>{
 const a=await AccountRepository.findAll();
 if(!a.length) return console.log("No accounts found");
 console.table(a.map(x=>({id:x._id,name:x.name,phone:x.phone,monitor:x.canMonitor,convert:x.canConvert,broadcast:x.canBroadcast,enabled:x.enabled})));
});

program.command("account:add")
.requiredOption("--name <name>")
.requiredOption("--phone <phone>")
.option("--monitor").option("--convert").option("--broadcast")
.action(async(o)=>{
 const a=await AccountRepository.create({
  name:o.name,phone:o.phone,
  canMonitor:!!o.monitor,canConvert:!!o.convert,canBroadcast:!!o.broadcast
 });
 console.log("Account Created");
 console.log(a._id);
});

program.command("account:show").argument("<id>").action(async(id)=>{
 const a=await AccountRepository.findById(id);
 if(!a) return console.log("Account not found");
 console.log(a);
});

program.command("account:enable").argument("<id>").action(async(id)=>{await AccountRepository.enable(id);console.log("Account Enabled");});
program.command("account:disable").argument("<id>").action(async(id)=>{await AccountRepository.disable(id);console.log("Account Disabled");});

program.command("source:add")
.requiredOption("--channelId <id>").requiredOption("--title <title>").requiredOption("--accountId <id>")
.action(async(o)=>{const r=await ChannelRepository.addSource({telegramChannelId:o.channelId,title:o.title,ownerAccountId:o.accountId});console.log("Source Channel Created");console.log(r._id);});

program.command("destination:add")
.requiredOption("--channelId <id>").requiredOption("--title <title>").requiredOption("--accountId <id>")
.action(async(o)=>{const r=await ChannelRepository.addDestination({telegramChannelId:o.channelId,title:o.title,ownerAccountId:o.accountId});console.log("Destination Channel Created");console.log(r._id);});

program.command("source:list").action(async()=>console.table(await ChannelRepository.findByType("SOURCE")));
program.command("destination:list").action(async()=>console.table(await ChannelRepository.findByType("DESTINATION")));

program.command("telegram:login").argument("<id>").action(async(id)=>await telegramLogin(id));
program.command("telegram:status").argument("<id>").action(async(id)=>await telegramStatus(id));

export async function runCli(){ await program.parseAsync(process.argv); }