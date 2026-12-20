-- CreateTable
CREATE TABLE "advanced_disputes" (
    "id" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "tier" "DisputeTier" NOT NULL DEFAULT 'AUTO',
    "status" TEXT NOT NULL DEFAULT 'PENDING',
    "aiDecision" "DisputeResolution",
    "finalDecision" "DisputeResolution",
    "aiConfidence" DOUBLE PRECISION,
    "buyerEvidence" TEXT[],
    "sellerEvidence" TEXT[],
    "deliberationEnds" TIMESTAMP(3),
    "autoRaised" BOOLEAN NOT NULL DEFAULT false,
    "resolvedAt" TIMESTAMP(3),
    "resolvedBy" TEXT,
    "refundAmount" DECIMAL(18,2) NOT NULL DEFAULT 0,
    "feeAmount" DECIMAL(18,2) NOT NULL DEFAULT 0,
    "appealDeadline" TIMESTAMP(3),
    "appealed" BOOLEAN NOT NULL DEFAULT false,
    "appealReason" TEXT,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "updatedAt" TIMESTAMP(3) NOT NULL,

    CONSTRAINT "advanced_disputes_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "verification_attempts" (
    "id" TEXT NOT NULL,
    "verificationId" TEXT NOT NULL,
    "buyerPhoto" TEXT NOT NULL,
    "matchScore" DOUBLE PRECISION NOT NULL,
    "matchBreakdown" JSONB,
    "verifiedAt" TIMESTAMP(3),
    "verifiedBy" TEXT,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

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
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "attempt_fingerprints_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "seller_photo_forensics" (
    "id" TEXT NOT NULL,
    "itemVerificationId" TEXT NOT NULL,
    "sellerId" TEXT NOT NULL,
    "fraudScore" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "fraudReasons" TEXT[],
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "updatedAt" TIMESTAMP(3) NOT NULL,

    CONSTRAINT "seller_photo_forensics_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "rider_fraud_tracking" (
    "id" TEXT NOT NULL,
    "verificationId" TEXT NOT NULL,
    "riderId" TEXT NOT NULL,
    "buyerId" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "riderGPS" JSONB NOT NULL,
    "buyerScanGPS" JSONB NOT NULL,
    "gpsDistance" DOUBLE PRECISION NOT NULL,
    "collusionScore" DOUBLE PRECISION NOT NULL DEFAULT 0,
    "collusionFlags" TEXT[],
    "disputeRaised" BOOLEAN NOT NULL DEFAULT false,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "rider_fraud_tracking_pkey" PRIMARY KEY ("id")
);

-- CreateIndex
CREATE UNIQUE INDEX "advanced_disputes_escrowId_key" ON "advanced_disputes"("escrowId");

-- CreateIndex
CREATE INDEX "advanced_disputes_status_tier_idx" ON "advanced_disputes"("status", "tier");

-- CreateIndex
CREATE INDEX "advanced_disputes_autoRaised_idx" ON "advanced_disputes"("autoRaised");

-- CreateIndex
CREATE INDEX "advanced_disputes_deliberationEnds_idx" ON "advanced_disputes"("deliberationEnds");

-- CreateIndex
CREATE INDEX "verification_attempts_verificationId_idx" ON "verification_attempts"("verificationId");

-- CreateIndex
CREATE UNIQUE INDEX "attempt_fingerprints_attemptId_key" ON "attempt_fingerprints"("attemptId");

-- CreateIndex
CREATE UNIQUE INDEX "seller_photo_forensics_itemVerificationId_key" ON "seller_photo_forensics"("itemVerificationId");

-- CreateIndex
CREATE INDEX "seller_photo_forensics_sellerId_fraudScore_idx" ON "seller_photo_forensics"("sellerId", "fraudScore");

-- CreateIndex
CREATE UNIQUE INDEX "rider_fraud_tracking_verificationId_key" ON "rider_fraud_tracking"("verificationId");

-- CreateIndex
CREATE INDEX "rider_fraud_tracking_riderId_idx" ON "rider_fraud_tracking"("riderId");

-- CreateIndex
CREATE UNIQUE INDEX "rider_fraud_tracking_riderId_buyerId_escrowId_key" ON "rider_fraud_tracking"("riderId", "buyerId", "escrowId");

-- AddForeignKey
ALTER TABLE "item_verifications" ADD CONSTRAINT "item_verifications_disputeId_fkey" FOREIGN KEY ("disputeId") REFERENCES "advanced_disputes"("id") ON DELETE SET NULL ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "dispute_evidences" ADD CONSTRAINT "dispute_evidences_disputeId_fkey" FOREIGN KEY ("disputeId") REFERENCES "advanced_disputes"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "dispute_learning" ADD CONSTRAINT "dispute_learning_disputeId_fkey" FOREIGN KEY ("disputeId") REFERENCES "advanced_disputes"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "advanced_disputes" ADD CONSTRAINT "advanced_disputes_escrowId_fkey" FOREIGN KEY ("escrowId") REFERENCES "escrows"("id") ON DELETE RESTRICT ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "verification_attempts" ADD CONSTRAINT "verification_attempts_verificationId_fkey" FOREIGN KEY ("verificationId") REFERENCES "item_verifications"("id") ON DELETE CASCADE ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "attempt_fingerprints" ADD CONSTRAINT "attempt_fingerprints_attemptId_fkey" FOREIGN KEY ("attemptId") REFERENCES "verification_attempts"("id") ON DELETE CASCADE ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "seller_photo_forensics" ADD CONSTRAINT "seller_photo_forensics_itemVerificationId_fkey" FOREIGN KEY ("itemVerificationId") REFERENCES "item_verifications"("id") ON DELETE CASCADE ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "rider_fraud_tracking" ADD CONSTRAINT "rider_fraud_tracking_verificationId_fkey" FOREIGN KEY ("verificationId") REFERENCES "item_verifications"("id") ON DELETE CASCADE ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "rider_fraud_tracking" ADD CONSTRAINT "rider_fraud_tracking_riderId_fkey" FOREIGN KEY ("riderId") REFERENCES "riders"("id") ON DELETE RESTRICT ON UPDATE CASCADE;
