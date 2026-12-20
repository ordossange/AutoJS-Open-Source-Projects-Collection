-- AlterTable
ALTER TABLE "attempt_fingerprints" ADD COLUMN     "barcodeSignature" TEXT,
ADD COLUMN     "imeiHash" TEXT,
ADD COLUMN     "serialHash" TEXT;

-- AlterTable
ALTER TABLE "audit_logs" ADD COLUMN     "actorType" TEXT,
ADD COLUMN     "requestId" TEXT;

-- AlterTable
ALTER TABLE "rider_fraud_tracking" ADD COLUMN     "timeDifference" DOUBLE PRECISION;

-- AlterTable
ALTER TABLE "seller_photo_forensics" ADD COLUMN     "timeDifference" DOUBLE PRECISION;
