-- AlterTable
ALTER TABLE "advanced_disputes" ADD COLUMN     "deliberationStarted" TIMESTAMP(3);

-- AlterTable
ALTER TABLE "audit_logs" ADD COLUMN     "reason" TEXT;

-- AlterTable
ALTER TABLE "rider_fraud_tracking" ADD COLUMN     "arrivalTime" TIMESTAMP(3);

-- AlterTable
ALTER TABLE "seller_photo_forensics" ADD COLUMN     "photoTimestamp" TIMESTAMP(3);

-- AlterTable
ALTER TABLE "verification_attempts" ADD COLUMN     "phoneModel" TEXT;
