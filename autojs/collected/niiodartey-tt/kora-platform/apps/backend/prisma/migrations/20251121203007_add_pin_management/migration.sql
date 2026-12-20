-- CreateTable
CREATE TABLE "dispute_learning" (
    "id" TEXT NOT NULL,
    "disputeId" TEXT NOT NULL,
    "category" "ItemCategory" NOT NULL,
    "aiDecision" "DisputeResolution" NOT NULL,
    "finalDecision" "DisputeResolution" NOT NULL,
    "aiConfidence" DOUBLE PRECISION NOT NULL,
    "wasAppealed" BOOLEAN NOT NULL DEFAULT false,
    "appealSuccessful" BOOLEAN NOT NULL DEFAULT false,
    "wasCorrect" BOOLEAN NOT NULL,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "dispute_learning_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "dispute_feedback" (
    "id" TEXT NOT NULL,
    "disputeId" TEXT NOT NULL,
    "userId" TEXT NOT NULL,
    "category" "ItemCategory",
    "rating" INTEGER NOT NULL,
    "fairnessRating" INTEGER NOT NULL,
    "speedRating" INTEGER NOT NULL,
    "communicationRating" INTEGER NOT NULL,
    "comments" TEXT,
    "wouldUseAgain" BOOLEAN NOT NULL,
    "suggestedImprovement" TEXT,
    "resolution" "DisputeResolution",
    "aiConfidence" DOUBLE PRECISION,
    "wasAppealed" BOOLEAN NOT NULL DEFAULT false,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,
    "updatedAt" TIMESTAMP(3) NOT NULL,

    CONSTRAINT "dispute_feedback_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "dispute_review_flags" (
    "id" TEXT NOT NULL,
    "disputeId" TEXT NOT NULL,
    "flaggedBy" TEXT NOT NULL,
    "reason" TEXT NOT NULL,
    "details" JSONB,
    "priority" TEXT NOT NULL,
    "status" TEXT NOT NULL DEFAULT 'PENDING',
    "reviewedBy" TEXT,
    "reviewedAt" TIMESTAMP(3),
    "resolution" TEXT,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "dispute_review_flags_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "rider_verifications" (
    "id" TEXT NOT NULL,
    "riderId" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "type" TEXT NOT NULL,
    "riderGPS" JSONB NOT NULL,
    "counterpartyGPS" JSONB NOT NULL,
    "photoUrl" TEXT NOT NULL,
    "photoHash" TEXT NOT NULL,
    "photoTimestamp" TIMESTAMP(3) NOT NULL,
    "photoGPS" JSONB NOT NULL,
    "gpsDistance" DOUBLE PRECISION NOT NULL,
    "counterpartyConfirmed" BOOLEAN NOT NULL DEFAULT false,
    "signature" TEXT,
    "flags" TEXT[],
    "confidence" DOUBLE PRECISION NOT NULL,
    "verified" BOOLEAN NOT NULL DEFAULT false,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "rider_verifications_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "partial_releases" (
    "id" TEXT NOT NULL,
    "disputeId" TEXT NOT NULL,
    "escrowId" TEXT NOT NULL,
    "buyerPercentage" DOUBLE PRECISION NOT NULL,
    "sellerPercentage" DOUBLE PRECISION NOT NULL,
    "buyerAmount" DOUBLE PRECISION NOT NULL,
    "sellerAmount" DOUBLE PRECISION NOT NULL,
    "platformFee" DOUBLE PRECISION NOT NULL,
    "reason" TEXT NOT NULL,
    "evidenceIds" TEXT[],
    "approvedBy" TEXT NOT NULL,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "partial_releases_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "damage_assessments" (
    "id" TEXT NOT NULL,
    "disputeId" TEXT NOT NULL,
    "damageLevel" TEXT NOT NULL,
    "estimatedValue" DOUBLE PRECISION NOT NULL,
    "originalValue" DOUBLE PRECISION NOT NULL,
    "valueRetained" DOUBLE PRECISION NOT NULL,
    "assessmentNotes" TEXT NOT NULL,
    "photoEvidence" TEXT[],
    "suggestedBuyerPercent" DOUBLE PRECISION NOT NULL,
    "suggestedSellerPercent" DOUBLE PRECISION NOT NULL,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "damage_assessments_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "dispute_escalations" (
    "id" TEXT NOT NULL,
    "disputeId" TEXT NOT NULL,
    "reasons" TEXT[],
    "priority" TEXT NOT NULL,
    "status" TEXT NOT NULL DEFAULT 'PENDING_ASSIGNMENT',
    "assignedTo" TEXT,
    "assignedAt" TIMESTAMP(3),
    "resolvedAt" TIMESTAMP(3),
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "dispute_escalations_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "dispute_reports" (
    "id" TEXT NOT NULL,
    "type" TEXT NOT NULL,
    "periodStart" TIMESTAMP(3) NOT NULL,
    "periodEnd" TIMESTAMP(3) NOT NULL,
    "data" JSONB NOT NULL,
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "dispute_reports_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "dispute_alerts" (
    "id" TEXT NOT NULL,
    "type" TEXT NOT NULL,
    "message" TEXT NOT NULL,
    "priority" TEXT NOT NULL,
    "status" TEXT NOT NULL DEFAULT 'PENDING',
    "acknowledgedBy" TEXT,
    "acknowledgedAt" TIMESTAMP(3),
    "resolvedBy" TEXT,
    "resolvedAt" TIMESTAMP(3),
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "dispute_alerts_pkey" PRIMARY KEY ("id")
);

-- CreateIndex
CREATE INDEX "dispute_learning_category_createdAt_idx" ON "dispute_learning"("category", "createdAt");

-- CreateIndex
CREATE INDEX "dispute_learning_wasCorrect_idx" ON "dispute_learning"("wasCorrect");

-- CreateIndex
CREATE INDEX "dispute_feedback_disputeId_idx" ON "dispute_feedback"("disputeId");

-- CreateIndex
CREATE INDEX "dispute_feedback_category_createdAt_idx" ON "dispute_feedback"("category", "createdAt");

-- CreateIndex
CREATE INDEX "dispute_review_flags_status_priority_idx" ON "dispute_review_flags"("status", "priority");

-- CreateIndex
CREATE INDEX "rider_verifications_riderId_escrowId_idx" ON "rider_verifications"("riderId", "escrowId");

-- CreateIndex
CREATE INDEX "rider_verifications_photoHash_idx" ON "rider_verifications"("photoHash");

-- CreateIndex
CREATE INDEX "partial_releases_disputeId_idx" ON "partial_releases"("disputeId");

-- CreateIndex
CREATE INDEX "damage_assessments_disputeId_idx" ON "damage_assessments"("disputeId");

-- CreateIndex
CREATE INDEX "dispute_escalations_status_priority_idx" ON "dispute_escalations"("status", "priority");

-- CreateIndex
CREATE INDEX "dispute_reports_type_periodStart_idx" ON "dispute_reports"("type", "periodStart");

-- CreateIndex
CREATE INDEX "dispute_alerts_status_priority_idx" ON "dispute_alerts"("status", "priority");

-- AddForeignKey
ALTER TABLE "dispute_learning" ADD CONSTRAINT "dispute_learning_disputeId_fkey" FOREIGN KEY ("disputeId") REFERENCES "advanced_disputes"("id") ON DELETE RESTRICT ON UPDATE CASCADE;
