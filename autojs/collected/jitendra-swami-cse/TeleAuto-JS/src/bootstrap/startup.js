import { connectMongo } from "../database/mongoose.js";
import { startMonitoringWorker } from "../workers/MonitoringWorker.js";
import { startBatchBuilderWorker } from "../workers/BatchBuilderWorker.js";
import { startConverterSenderWorker } from "../workers/ConverterSenderWorker.js";
import { startConverterResponseListenerWorker } from "../workers/ConverterResponseListenerWorker.js";

export async function startup(runWorkers = true) {
  console.log("Configuration Loaded");

  await connectMongo();
  console.log("MongoDB Connected");

  if (!runWorkers) return;

  console.log("TeleAuto Started");

  await startMonitoringWorker();
  await startBatchBuilderWorker();
  await startConverterSenderWorker();
  await startConverterResponseListenerWorker();
}
