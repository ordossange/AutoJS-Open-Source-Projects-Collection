-- CreateTable
CREATE TABLE "withdrawal_webhook_events" (
    "id" TEXT NOT NULL,
    "withdrawalId" TEXT NOT NULL,
    "provider" TEXT NOT NULL,
    "providerReference" TEXT,
    "eventType" TEXT NOT NULL,
    "status" TEXT NOT NULL,
    "rawPayload" JSONB NOT NULL,
    "headers" JSONB,
    "amount" DECIMAL(18,2),
    "currency" TEXT,
    "errorMessage" TEXT,
    "processedAt" TIMESTAMP(3),
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "withdrawal_webhook_events_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "payment_webhook_events" (
    "id" TEXT NOT NULL,
    "paymentId" TEXT NOT NULL,
    "provider" TEXT NOT NULL,
    "providerReference" TEXT,
    "eventType" TEXT NOT NULL,
    "status" TEXT NOT NULL,
    "rawPayload" JSONB NOT NULL,
    "headers" JSONB,
    "amount" DECIMAL(18,2),
    "currency" TEXT,
    "errorMessage" TEXT,
    "processedAt" TIMESTAMP(3),
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "payment_webhook_events_pkey" PRIMARY KEY ("id")
);

-- CreateTable
CREATE TABLE "reconciliation_alerts" (
    "id" TEXT NOT NULL,
    "alertType" TEXT NOT NULL,
    "severity" TEXT NOT NULL DEFAULT 'MEDIUM',
    "provider" TEXT,
    "discrepancyAmount" DECIMAL(18,2),
    "expectedBalance" DECIMAL(18,2),
    "actualBalance" DECIMAL(18,2),
    "details" JSONB NOT NULL,
    "isResolved" BOOLEAN NOT NULL DEFAULT false,
    "resolvedAt" TIMESTAMP(3),
    "resolvedBy" TEXT,
    "notifiedAt" TIMESTAMP(3),
    "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT "reconciliation_alerts_pkey" PRIMARY KEY ("id")
);

-- CreateIndex
CREATE INDEX "withdrawal_webhook_events_withdrawalId_idx" ON "withdrawal_webhook_events"("withdrawalId");

-- CreateIndex
CREATE INDEX "withdrawal_webhook_events_providerReference_idx" ON "withdrawal_webhook_events"("providerReference");

-- CreateIndex
CREATE INDEX "withdrawal_webhook_events_createdAt_idx" ON "withdrawal_webhook_events"("createdAt");

-- CreateIndex
CREATE INDEX "withdrawal_webhook_events_provider_status_idx" ON "withdrawal_webhook_events"("provider", "status");

-- CreateIndex
CREATE INDEX "payment_webhook_events_paymentId_idx" ON "payment_webhook_events"("paymentId");

-- CreateIndex
CREATE INDEX "payment_webhook_events_providerReference_idx" ON "payment_webhook_events"("providerReference");

-- CreateIndex
CREATE INDEX "payment_webhook_events_createdAt_idx" ON "payment_webhook_events"("createdAt");

-- CreateIndex
CREATE INDEX "payment_webhook_events_provider_status_idx" ON "payment_webhook_events"("provider", "status");

-- CreateIndex
CREATE INDEX "reconciliation_alerts_createdAt_idx" ON "reconciliation_alerts"("createdAt");

-- CreateIndex
CREATE INDEX "reconciliation_alerts_isResolved_severity_idx" ON "reconciliation_alerts"("isResolved", "severity");

-- CreateIndex
CREATE INDEX "reconciliation_alerts_provider_idx" ON "reconciliation_alerts"("provider");

-- AddForeignKey
ALTER TABLE "withdrawal_webhook_events" ADD CONSTRAINT "withdrawal_webhook_events_withdrawalId_fkey" FOREIGN KEY ("withdrawalId") REFERENCES "withdrawals"("id") ON DELETE CASCADE ON UPDATE CASCADE;

-- AddForeignKey
ALTER TABLE "payment_webhook_events" ADD CONSTRAINT "payment_webhook_events_paymentId_fkey" FOREIGN KEY ("paymentId") REFERENCES "payments"("id") ON DELETE CASCADE ON UPDATE CASCADE;
