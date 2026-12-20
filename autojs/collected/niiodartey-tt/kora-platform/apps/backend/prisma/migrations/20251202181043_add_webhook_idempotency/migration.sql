/*
  Warnings:

  - A unique constraint covering the columns `[provider,externalId,event]` on the table `webhook_logs` will be added. If there are existing duplicate values, this will fail.
  - A unique constraint covering the columns `[withdrawalId,provider,providerReference]` on the table `withdrawal_webhook_events` will be added. If there are existing duplicate values, this will fail.

*/

-- Add columns if not exists
ALTER TABLE "webhook_logs" 
ADD COLUMN IF NOT EXISTS "createdAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE "webhook_logs" 
ADD COLUMN IF NOT EXISTS "updatedAt" TIMESTAMP(3) NOT NULL DEFAULT CURRENT_TIMESTAMP;

ALTER TABLE "webhook_logs" 
ADD COLUMN IF NOT EXISTS "externalId" TEXT;

-- DropIndex
DROP INDEX IF EXISTS "webhook_logs_provider_idx";
DROP INDEX IF EXISTS "withdrawal_webhook_events_withdrawalId_idx";
DROP INDEX IF EXISTS "withdrawals_userId_idx";

-- CreateIndex
CREATE INDEX IF NOT EXISTS "idx_webhook_log_lookup" ON "webhook_logs"("provider", "externalId", "event", "createdAt");

CREATE UNIQUE INDEX IF NOT EXISTS "webhook_logs_provider_externalId_event_key" ON "webhook_logs"("provider", "externalId", "event");

CREATE INDEX IF NOT EXISTS "idx_withdrawal_webhook_lookup" ON "withdrawal_webhook_events"("withdrawalId", "provider", "eventType", "createdAt");

CREATE UNIQUE INDEX IF NOT EXISTS "withdrawal_webhook_events_withdrawalId_provider_providerRef_key" ON "withdrawal_webhook_events"("withdrawalId", "provider", "providerReference");

CREATE INDEX IF NOT EXISTS "idx_withdrawal_status" ON "withdrawals"("status", "id");

CREATE INDEX IF NOT EXISTS "idx_withdrawal_user_created" ON "withdrawals"("userId", "createdAt");