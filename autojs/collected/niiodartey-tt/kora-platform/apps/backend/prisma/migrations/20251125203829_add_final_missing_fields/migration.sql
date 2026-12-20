/*
  Warnings:

  - Added the required column `shapeMap` to the `attempt_fingerprints` table without a default value. This is not possible if the table is not empty.

*/
-- AlterTable
ALTER TABLE "advanced_disputes" ADD COLUMN     "disputeFee" DECIMAL(18,2) NOT NULL DEFAULT 0;

-- AlterTable
ALTER TABLE "attempt_fingerprints" ADD COLUMN     "shapeMap" JSONB NOT NULL;

-- AlterTable
ALTER TABLE "audit_logs" ADD COLUMN     "description" TEXT;

-- AlterTable
ALTER TABLE "rider_fraud_tracking" ADD COLUMN     "scanTime" TIMESTAMP(3);

-- AlterTable
ALTER TABLE "seller_photo_forensics" ADD COLUMN     "uploadTimestamp" TIMESTAMP(3);
