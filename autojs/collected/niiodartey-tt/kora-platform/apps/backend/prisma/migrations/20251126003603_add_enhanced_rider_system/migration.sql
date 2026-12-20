-- AlterTable
ALTER TABLE "rider_fraud_tracking" ADD COLUMN     "pairSuspicious" BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN     "riderBuyerPairCount" INTEGER NOT NULL DEFAULT 0,
ADD COLUMN     "timingSuspicious" BOOLEAN NOT NULL DEFAULT false;

-- AlterTable
ALTER TABLE "seller_photo_forensics" ADD COLUMN     "deviceGPS" JSONB,
ADD COLUMN     "deviceModel" TEXT,
ADD COLUMN     "sellerDisputeRate" DOUBLE PRECISION NOT NULL DEFAULT 0,
ADD COLUMN     "suspicious" BOOLEAN NOT NULL DEFAULT false;

-- AlterTable
ALTER TABLE "verification_attempts" ADD COLUMN     "captureTime" TIMESTAMP(3),
ADD COLUMN     "gpsLocation" JSONB,
ADD COLUMN     "lightingCondition" TEXT,
ADD COLUMN     "thresholdAdjustment" DECIMAL(5,4);
