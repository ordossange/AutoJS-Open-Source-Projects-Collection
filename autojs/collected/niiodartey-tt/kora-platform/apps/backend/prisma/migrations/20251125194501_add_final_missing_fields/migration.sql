-- AlterTable
ALTER TABLE "advanced_disputes" ADD COLUMN     "agentId" TEXT,
ADD COLUMN     "feePayedBy" TEXT,
ADD COLUMN     "verificationId" TEXT;

-- AlterTable
ALTER TABLE "audit_logs" ADD COLUMN     "after" JSONB,
ADD COLUMN     "before" JSONB;

-- AlterTable
ALTER TABLE "rider_fraud_tracking" ADD COLUMN     "gpsSuspicious" BOOLEAN NOT NULL DEFAULT false;

-- AlterTable
ALTER TABLE "seller_photo_forensics" ADD COLUMN     "metadataConsistent" BOOLEAN NOT NULL DEFAULT true;

-- AlterTable
ALTER TABLE "verification_attempts" ADD COLUMN     "severity" TEXT;
