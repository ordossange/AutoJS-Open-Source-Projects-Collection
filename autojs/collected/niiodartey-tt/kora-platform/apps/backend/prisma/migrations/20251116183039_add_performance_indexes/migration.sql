-- CreateIndex
CREATE INDEX "accounts_userId_type_idx" ON "accounts"("userId", "type");

-- CreateIndex
CREATE INDEX "devices_lastSeenAt_idx" ON "devices"("lastSeenAt");

-- CreateIndex
CREATE INDEX "ledger_entries_accountId_createdAt_idx" ON "ledger_entries"("accountId", "createdAt");

-- CreateIndex
CREATE INDEX "refresh_tokens_isRevoked_expiresAt_idx" ON "refresh_tokens"("isRevoked", "expiresAt");

-- CreateIndex
CREATE INDEX "transactions_userId_status_createdAt_idx" ON "transactions"("userId", "status", "createdAt");

-- CreateIndex
CREATE INDEX "users_status_kycStatus_idx" ON "users"("status", "kycStatus");

-- CreateIndex
CREATE INDEX "users_lastLoginAt_idx" ON "users"("lastLoginAt");
