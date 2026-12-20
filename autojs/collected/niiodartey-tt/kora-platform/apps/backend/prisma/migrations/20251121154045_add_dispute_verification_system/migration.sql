-- CreateEnum
CREATE TYPE "ItemCategory" AS ENUM ('ELECTRONICS', 'FASHION', 'BAGS', 'SHOES', 'BEAUTY', 'HOME', 'FOOD', 'OTHER');

-- CreateEnum
CREATE TYPE "VerificationType" AS ENUM ('ELECTRONIC', 'CLOTHING', 'ACCESSORY', 'CONSUMABLE', 'OTHER');

-- CreateEnum
CREATE TYPE "MismatchSeverity" AS ENUM ('NONE', 'MINOR', 'MAJOR', 'CRITICAL');

-- CreateEnum
CREATE TYPE "DisputeTier" AS ENUM ('AUTO', 'FAST_TRACK', 'ESCALATED', 'APPEAL');

-- CreateEnum
CREATE TYPE "DisputeCategory" AS ENUM ('ITEM_NOT_AS_DESCRIBED', 'ITEM_NOT_RECEIVED', 'ITEM_DAMAGED', 'WRONG_ITEM', 'COUNTERFEIT', 'PARTIAL_DELIVERY', 'SELLER_FRAUD', 'BUYER_FRAUD', 'RIDER_COLLUSION', 'OTHER');

-- CreateEnum
CREATE TYPE "DisputeResolution" AS ENUM ('BUYER_FULL_REFUND', 'SELLER_KEEPS_FUNDS', 'SPLIT_FUNDS', 'ESCALATED_TO_AGENT', 'INSPECTION_REQUIRED', 'NO_RESOLUTION');

-- CreateTable
CREATE TABLE "item_verifications" (
    "id" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "sellerPhotos" TEXT[],
    "itemCategory" "ItemCategory" NOT NULL,
    "itemType" "VerificationType" NOT NULL,
    "attemptsUsed" INTEGER NOT NULL DEFAULT 0,
    "maxAttempts" INTEGER NOT NULL DEFAULT 3,
    "finalMatchScore" DOUBLE PRECISION,
    "matchBreakdown" JSONB,
    "matchSeverity" "MismatchSeverity" NOT NULL DEFAULT 'NONE',
    "verified" BOOLEAN NOT NULL DEFAULT false,
    "verifiedAt" TIMESTAMP(3),
    "appliedThreshold" JSONB,
    "autoDisputeRaised" BOOLEAN NOT NULL DEFAULT false,
    "disputeId" TEXT,
    "fraudScore" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "fraudReasons" TEXT[],
    "sellerFraud" BOOLEAN NOT NULL DEFAULT false,
    "buyerFraud" BOOLEAN NOT NULL DEFAULT false,
    "collusionDetected" BOOLEAN NOT NULL DEFAULT false,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "updatedAt" TIMESTAMP(3) NOT NULL,

    CONSTRAINT "item_verifications_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "item_fingerprints" (
    "id" TEXT NOT NULL,
    "itemVerificationId" TEXT NOT NULL,
    "clipEmbedding" JSONB NOT NULL,
    "colorSignature" JSONB NOT NULL,
    "edgeMap" JSONB NOT NULL,
    "textureSignature" JSONB NOT NULL,
    "shapeMap" JSONB NOT NULL,
    "barcodeSignature" TEXT,
    "serialHash" TEXT,
    "imeiHash" TEXT,
    "captureDevice" TEXT NOT NULL,
    "captureTime" TIMESTAMP(3) NOT NULL,
    "lightingCondition" TEXT NOT NULL,
    "captureLocation" JSONB,
    "exifData" JSONB,
    "photoAuthentic" BOOLEAN NOT NULL DEFAULT true,
    "tamperScore" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "item_fingerprints_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "verification_attempts" (
    "id" TEXT NOT NULL,
    "verificationId" TEXT NOT NULL,
    "attemptNumber" INTEGER NOT NULL,
    "buyerPhotos" TEXT[],
    "matchScore" DOUBLE PRECISION NOT NULL,
    "matchBreakdown" JSONB NOT NULL,
    "severity" "MismatchSeverity" NOT NULL,
    "phoneModel" TEXT NOT NULL,
    "captureTime" TIMESTAMP(3) NOT NULL,
    "lightingCondition" TEXT NOT NULL,
    "gpsLocation" JSONB,
    "thresholdAdjustment" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "timestamp" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "verification_attempts_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "attempt_fingerprints" (
    "id" TEXT NOT NULL,
    "attemptId" TEXT NOT NULL,
    "clipEmbedding" JSONB NOT NULL,
    "colorSignature" JSONB NOT NULL,
    "edgeMap" JSONB NOT NULL,
    "textureSignature" JSONB NOT NULL,
    "shapeMap" JSONB NOT NULL,
    "barcodeSignature" TEXT,
    "serialHash" TEXT,
    "imeiHash" TEXT,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "attempt_fingerprints_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "seller_photo_forensics" (
    "id" TEXT NOT NULL,
    "itemVerificationId" TEXT NOT NULL,
    "sellerId" TEXT NOT NULL,
    "photosAuthentic" BOOLEAN NOT NULL DEFAULT true,
    "reverseImageMatch" BOOLEAN NOT NULL DEFAULT false,
    "exifTampered" BOOLEAN NOT NULL DEFAULT false,
    "metadataConsistent" BOOLEAN NOT NULL DEFAULT true,
    "photoTimestamp" TIMESTAMP(3),
    "uploadTimestamp" TIMESTAMP(3) NOT NULL,
    "timeDifference" INTEGER,
    "suspicious" BOOLEAN NOT NULL DEFAULT false,
    "deviceModel" TEXT,
    "deviceGPS" JSONB,
    "previousPhotos" TEXT[],
    "fraudScore" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "fraudReasons" TEXT[],
    "sellerDisputeRate" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "sellerReuseCount" INTEGER NOT NULL DEFAULT 0,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "seller_photo_forensics_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "rider_fraud_tracking" (
    "id" TEXT NOT NULL,
    "riderId" TEXT NOT NULL,
    "buyerId" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "itemVerificationId" TEXT NOT NULL,
    "riderGPS" JSONB NOT NULL,
    "buyerScanGPS" JSONB NOT NULL,
    "gpsDistance" DOUBLE PRECISION NOT NULL,
    "gpsSuspicious" BOOLEAN NOT NULL DEFAULT false,
    "arrivalTime" TIMESTAMP(3) NOT NULL,
    "scanTime" TIMESTAMP(3) NOT NULL,
    "timeDifference" INTEGER NOT NULL,
    "timingSuspicious" BOOLEAN NOT NULL DEFAULT false,
    "riderBuyerPairCount" INTEGER NOT NULL DEFAULT 1,
    "pairSuspicious" BOOLEAN NOT NULL DEFAULT false,
    "disputeRaised" BOOLEAN NOT NULL DEFAULT false,
    "disputeOutcome" TEXT,
    "collusionScore" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "collusionFlags" TEXT[],
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "rider_fraud_tracking_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "advanced_disputes" (
    "id" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "verificationId" TEXT,
    "raisedBy" TEXT NOT NULL,
    "raisedByRole" "UserRole" NOT NULL,
    "respondent" TEXT NOT NULL,
    "tier" "DisputeTier" NOT NULL,
    "category" "DisputeCategory" NOT NULL,
    "reason" TEXT NOT NULL,
    "autoRaised" BOOLEAN NOT NULL DEFAULT false,
    "verificationEvidence" JSONB,
    "sellerFraudEvidence" JSONB,
    "riderCollusionEvidence" JSONB,
    "chatLogs" JSONB,
    "deliveryProof" JSONB,
    "deliberationStarted" TIMESTAMP(3),
    "deliberationEnds" TIMESTAMP(3),
    "evidenceDeadline" TIMESTAMP(3) NOT NULL,
    "resolutionDeadline" TIMESTAMP(3) NOT NULL,
    "resolvedAt" TIMESTAMP(3),
    "status" "DisputeStatus" NOT NULL DEFAULT 'UNDER_REVIEW',
    "resolution" "DisputeResolution",
    "resolutionNote" TEXT,
    "decidedBy" TEXT,
    "aiConfidence" DOUBLE PRECISION,
    "aiDeliberated" BOOLEAN NOT NULL DEFAULT false,
    "refundAmount" DECIMAL(18,2) NOT NULL DEFAULT 0,
    "disputeFee" DECIMAL(18,2) NOT NULL DEFAULT 0,
    "feePayedBy" TEXT,
    "agentId" TEXT,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "updatedAt" TIMESTAMP(3) NOT NULL,

    CONSTRAINT "advanced_disputes_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "dispute_evidences" (
    "id" TEXT NOT NULL,
    "disputeId" TEXT NOT NULL,
    "submittedBy" TEXT NOT NULL,
    "submittedByRole" "UserRole" NOT NULL,
    "evidenceType" TEXT NOT NULL,
    "fileKey" TEXT NOT NULL,
    "description" TEXT,
    "verified" BOOLEAN NOT NULL DEFAULT false,
    "verifiedAt" TIMESTAMP(3),
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "dispute_evidences_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "dispute_metrics" (
    "id" TEXT NOT NULL,
    "date" TIMESTAMP(3) NOT NULL,
    "totalTransactions" INTEGER NOT NULL,
    "verificationPassCount" INTEGER NOT NULL,
    "verificationFailCount" INTEGER NOT NULL,
    "autoDisputeCount" INTEGER NOT NULL,
    "autoResolvedCount" INTEGER NOT NULL,
    "fastTrackCount" INTEGER NOT NULL,
    "escalatedCount" INTEGER NOT NULL,
    "appealCount" INTEGER NOT NULL,
    "buyerFavorCount" INTEGER NOT NULL,
    "sellerFavorCount" INTEGER NOT NULL,
    "splitCount" INTEGER NOT NULL,
    "reversalCount" INTEGER NOT NULL,
    "sellerFraudDetected" INTEGER NOT NULL,
    "buyerFraudDetected" INTEGER NOT NULL,
    "collusionDetected" INTEGER NOT NULL,
    "falsePositives" INTEGER NOT NULL,
    "avgResolutionTimeAuto" DOUBLE PRECISION NOT NULL,
    "avgResolutionTimeFast" DOUBLE PRECISION NOT NULL,
    "avgResolutionTimeEsc" DOUBLE PRECISION NOT NULL,
    "totalRefundAmount" DECIMAL(18,2) NOT NULL,
    "totalFeesCollected" DECIMAL(18,2) NOT NULL,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "dispute_metrics_pkey" PRIMARY KEY ("id")
);

-- CreateIndex
CREATE UNIQUE INDEX "item_verifications_escrowId_key" ON "item_verifications"("escrowId");

-- CreateIndex
CREATE UNIQUE INDEX "item_verifications_disputeId_key" ON "item_verifications"("disputeId");

-- CreateIndex
CREATE INDEX "item_verifications_escrowId_idx" ON "item_verifications"("escrowId");

-- CreateIndex
CREATE INDEX "item_verifications_verified_matchSeverity_idx" ON "item_verifications"("verified", "matchSeverity");

-- CreateIndex
CREATE INDEX "item_verifications_fraudScore_idx" ON "item_verifications"("fraudScore");

-- CreateIndex
CREATE UNIQUE INDEX "item_fingerprints_itemVerificationId_key" ON "item_fingerprints"("itemVerificationId");

-- CreateIndex
CREATE INDEX "item_fingerprints_serialHash_idx" ON "item_fingerprints"("serialHash");

-- CreateIndex
CREATE INDEX "item_fingerprints_imeiHash_idx" ON "item_fingerprints"("imeiHash");

-- CreateIndex
CREATE INDEX "verification_attempts_verificationId_attemptNumber_idx" ON "verification_attempts"("verificationId", "attemptNumber");

-- CreateIndex
CREATE UNIQUE INDEX "attempt_fingerprints_attemptId_key" ON "attempt_fingerprints"("attemptId");

-- CreateIndex
CREATE UNIQUE INDEX "seller_photo_forensics_itemVerificationId_key" ON "seller_photo_forensics"("itemVerificationId");

-- CreateIndex
CREATE INDEX "seller_photo_forensics_sellerId_fraudScore_idx" ON "seller_photo_forensics"("sellerId", "fraudScore");

-- CreateIndex
CREATE UNIQUE INDEX "rider_fraud_tracking_itemVerificationId_key" ON "rider_fraud_tracking"("itemVerificationId");

-- CreateIndex
CREATE INDEX "rider_fraud_tracking_riderId_disputeRaised_idx" ON "rider_fraud_tracking"("riderId", "disputeRaised");

-- CreateIndex
CREATE INDEX "rider_fraud_tracking_buyerId_riderId_idx" ON "rider_fraud_tracking"("buyerId", "riderId");

-- CreateIndex
CREATE UNIQUE INDEX "rider_fraud_tracking_riderId_buyerId_escrowId_key" ON "rider_fraud_tracking"("riderId", "buyerId", "escrowId");

-- CreateIndex
CREATE UNIQUE INDEX "advanced_disputes_escrowId_key" ON "advanced_disputes"("escrowId");

-- CreateIndex
CREATE INDEX "advanced_disputes_status_tier_idx" ON "advanced_disputes"("status", "tier");

-- CreateIndex
CREATE INDEX "advanced_disputes_autoRaised_idx" ON "advanced_disputes"("autoRaised");

-- CreateIndex
CREATE INDEX "advanced_disputes_deliberationEnds_idx" ON "advanced_disputes"("deliberationEnds");

-- CreateIndex
CREATE INDEX "dispute_evidences_disputeId_idx" ON "dispute_evidences"("disputeId");

-- CreateIndex
CREATE UNIQUE INDEX "dispute_metrics_date_key" ON "dispute_metrics"("date");

-- AddForeignKey
ALTER TABLE "item_verifications" ADD CONSTRAINT "item_verifications_escrowId_fkey" FOREIGN KEY ("escrowId") REFERENCES "escrows"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "item_verifications" ADD CONSTRAINT "item_verifications_disputeId_fkey" FOREIGN KEY ("disputeId") REFERENCES "advanced_disputes"("id") ON DELETE SET NULL ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "item_fingerprints" ADD CONSTRAINT "item_fingerprints_itemVerificationId_fkey" FOREIGN KEY ("itemVerificationId") REFERENCES "item_verifications"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "verification_attempts" ADD CONSTRAINT "verification_attempts_verificationId_fkey" FOREIGN KEY ("verificationId") REFERENCES "item_verifications"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "attempt_fingerprints" ADD CONSTRAINT "attempt_fingerprints_attemptId_fkey" FOREIGN KEY ("attemptId") REFERENCES "verification_attempts"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "seller_photo_forensics" ADD CONSTRAINT "seller_photo_forensics_itemVerificationId_fkey" FOREIGN KEY ("itemVerificationId") REFERENCES "item_verifications"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "rider_fraud_tracking" ADD CONSTRAINT "rider_fraud_tracking_itemVerificationId_fkey" FOREIGN KEY ("itemVerificationId") REFERENCES "item_verifications"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "advanced_disputes" ADD CONSTRAINT "advanced_disputes_escrowId_fkey" FOREIGN KEY ("escrowId") REFERENCES "escrows"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "dispute_evidences" ADD CONSTRAINT "dispute_evidences_disputeId_fkey" FOREIGN KEY ("disputeId") REFERENCES "advanced_disputes"("id") ON DELETE RESTRICT ON UPDATE CASCADE;
