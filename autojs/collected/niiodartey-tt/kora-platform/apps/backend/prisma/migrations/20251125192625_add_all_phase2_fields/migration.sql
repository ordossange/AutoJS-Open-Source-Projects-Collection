/*
  Warnings:

  - Added the required column `raisedBy` to the `advanced_disputes` table without a default value. This is not possible if the table is not empty.
  - Added the required column `raisedByRole` to the `advanced_disputes` table without a default value. This is not possible if the table is not empty.
  - Added the required column `respondent` to the `advanced_disputes` table without a default value. This is not possible if the table is not empty.
  - Added the required column `attemptNumber` to the `verification_attempts` table without a default value. This is not possible if the table is not empty.

*/
-- AlterTable
ALTER TABLE "advanced_disputes" ADD COLUMN     "aiDeliberated" BOOLEAN NOT NULL DEFAULT false,
ADD COLUMN     "category" "DisputeCategory",
ADD COLUMN     "evidenceDeadline" TIMESTAMP(3),
ADD COLUMN     "raisedBy" TEXT NOT NULL,
ADD COLUMN     "raisedByRole" TEXT NOT NULL,
ADD COLUMN     "reason" TEXT,
ADD COLUMN     "resolution" "DisputeResolution",
ADD COLUMN     "resolutionNote" TEXT,
ADD COLUMN     "respondent" TEXT NOT NULL,
ADD COLUMN     "riderCollusionEvidence" JSONB,
ADD COLUMN     "sellerFraudEvidence" JSONB,
ADD COLUMN     "verificationEvidence" JSONB;

-- AlterTable
ALTER TABLE "rider_fraud_tracking" ADD COLUMN     "disputeOutcome" TEXT;

-- AlterTable
ALTER TABLE "seller_photo_forensics" ADD COLUMN     "photosAuthentic" BOOLEAN NOT NULL DEFAULT true,
ADD COLUMN     "previousPhotos" TEXT[];

-- AlterTable
ALTER TABLE "verification_attempts" ADD COLUMN     "attemptNumber" INTEGER NOT NULL;

-- CreateIndex
CREATE INDEX "advanced_disputes_raisedBy_idx" ON "advanced_disputes"("raisedBy");

-- CreateIndex
CREATE INDEX "advanced_disputes_respondent_idx" ON "advanced_disputes"("respondent");

-- CreateIndex
CREATE INDEX "advanced_disputes_raisedByRole_idx" ON "advanced_disputes"("raisedByRole");
