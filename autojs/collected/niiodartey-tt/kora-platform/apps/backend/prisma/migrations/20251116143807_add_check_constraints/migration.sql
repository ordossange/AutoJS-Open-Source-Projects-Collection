-- CreateIndex
CREATE INDEX "accounts_escrowId_idx" ON "accounts"("escrowId");

-- CreateIndex
CREATE INDEX "devices_isTrusted_riskScore_idx" ON "devices"("isTrusted", "riskScore");

-- CreateIndex
CREATE INDEX "refresh_tokens_deviceId_idx" ON "refresh_tokens"("deviceId");

-- CreateIndex
CREATE INDEX "refresh_tokens_userId_deviceId_isRevoked_idx" ON "refresh_tokens"("userId", "deviceId", "isRevoked");

-- CreateIndex
CREATE INDEX "transactions_paymentId_idx" ON "transactions"("paymentId");

-- CreateIndex
CREATE INDEX "transactions_status_createdAt_idx" ON "transactions"("status", "createdAt");


-- Accounts: Balance constraint - FIXED to allow negative balances for LIABILITY/REVENUE/EXPENSE/EQUITY
-- Only ASSET accounts require non-negative balances
ALTER TABLE "accounts" 
ADD CONSTRAINT "accounts_asset_balance_check" 
CHECK (type != 'ASSET' OR balance >= 0);

-- Transactions: Amount must be positive
ALTER TABLE "transactions" 
ADD CONSTRAINT "transactions_amount_check" 
CHECK (amount > 0);

ALTER TABLE "transactions" 
ADD CONSTRAINT "transactions_fee_check" 
CHECK (fee >= 0);

ALTER TABLE "transactions" 
ADD CONSTRAINT "transactions_total_check" 
CHECK ("totalAmount" >= amount);

-- Escrow: Amount must be positive
ALTER TABLE "escrows" 
ADD CONSTRAINT "escrows_amount_check" 
CHECK (amount > 0);

ALTER TABLE "escrows" 
ADD CONSTRAINT "escrows_fee_check" 
CHECK (fee >= 0);

-- Payments: Amount must be positive
ALTER TABLE "payments" 
ADD CONSTRAINT "payments_amount_check" 
CHECK (amount > 0);

ALTER TABLE "payments" 
ADD CONSTRAINT "payments_fee_check" 
CHECK (fee >= 0);

-- Ledger Entries: Amount must be positive
ALTER TABLE "ledger_entries" 
ADD CONSTRAINT "ledger_entries_amount_check" 
CHECK (amount > 0);

-- REMOVED: ledger_entries_balance_check
-- Balance after can and should go negative for LIABILITY accounts in double-entry accounting
-- ALTER TABLE "ledger_entries" 
-- ADD CONSTRAINT "ledger_entries_balance_check" 
-- CHECK ("balanceAfter" >= 0);

-- Risk Assessment: Score must be 0-100
ALTER TABLE "risk_assessments" 
ADD CONSTRAINT "risk_assessments_score_check" 
CHECK ("riskScore" >= 0 AND "riskScore" <= 100);

-- Device: Risk score must be 0-100
ALTER TABLE "devices" 
ADD CONSTRAINT "devices_risk_score_check" 
CHECK ("riskScore" >= 0 AND "riskScore" <= 100);

-- User: Failed login attempts cannot be negative
ALTER TABLE "users" 
ADD CONSTRAINT "users_failed_login_check" 
CHECK ("failedLoginAttempts" >= 0);

-- Performance indexes
CREATE INDEX IF NOT EXISTS idx_accounts_balance_positive ON "accounts" (balance) WHERE balance > 0;
CREATE INDEX IF NOT EXISTS idx_transactions_pending ON "transactions" (status, "createdAt") WHERE status = 'PENDING';
CREATE INDEX IF NOT EXISTS idx_escrows_active ON "escrows" (status, "createdAt") WHERE status IN ('FUNDED', 'GOODS_SHIPPED', 'GOODS_DELIVERED');
CREATE INDEX IF NOT EXISTS idx_devices_high_risk ON "devices" ("userId", "riskScore") WHERE "riskScore" >= 70;

-- Prevent duplicate active sessions (removed - use application logic instead)
-- CREATE UNIQUE INDEX IF NOT EXISTS idx_sessions_active_user_device 
-- ON "sessions" ("userId", "deviceId") 
-- WHERE "expiresAt" > NOW();