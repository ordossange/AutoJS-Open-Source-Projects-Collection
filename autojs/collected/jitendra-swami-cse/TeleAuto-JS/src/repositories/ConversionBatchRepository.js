
import ConversionBatch from "../models/ConversionBatchModel.js";

export const ConversionBatchRepository = {
  create(data) {
    return ConversionBatch.create(data);
  }
};
