import Link from "../models/LinkModel.js";
import { ConversionBatchRepository } from "../repositories/ConversionBatchRepository.js";

const BATCH_SIZE = 10;
const INTERVAL_MS = 30000;

export async function startBatchBuilderWorker() {
  console.log("Batch Builder Worker Started");

  setInterval(async () => {
    const links = await Link.find({ conversionStatus: "PENDING" })
      .sort({ createdAt: 1 })
      .limit(BATCH_SIZE);

    if (links.length < BATCH_SIZE) return;

    const batch = await ConversionBatchRepository.create({
      status: "CREATED",
      linkIds: links.map((x) => x._id),
      totalLinks: links.length,
    });

    await Link.updateMany(
      { _id: { $in: links.map((x) => x._id) } },
      {
        $set: {
          conversionStatus: "BATCHED",
          conversionBatchId: batch._id,
        },
      },
    );

    console.log(`Batch Created: ${batch._id} (${links.length} links)`);
  }, INTERVAL_MS);
}
