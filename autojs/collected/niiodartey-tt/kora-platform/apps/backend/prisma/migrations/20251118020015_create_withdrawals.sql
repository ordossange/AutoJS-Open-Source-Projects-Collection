-- ========================================================
-- WITHDRAWAL SYSTEM MIGRATION
-- Run this after updating Prisma schema
-- ========================================================

-- 1. Create withdrawals table
CREATE TABLE IF NOT EXISTS withdrawals (
  id                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  user_id             UUID NOT NULL REFERENCES users(id) ON DELETE RESTRICT,
  
  -- Money
  amount              DECIMAL(18,2) NOT NULL CHECK (amount > 0),
  currency            VARCHAR(3) NOT NULL DEFAULT 'GHS',
  fee                 DECIMAL(18,2) NOT NULL DEFAULT 0 CHECK (fee >= 0),
  
  -- Provider details
  provider            VARCHAR(50) NOT NULL,
  phone_number        VARCHAR(20) NOT NULL,
  provider_reference  VARCHAR(255) UNIQUE,
  
  -- Status
  status              VARCHAR(20) NOT NULL DEFAULT 'PENDING' 
                      CHECK (status IN ('PENDING', 'PROCESSING', 'COMPLETED', 'FAILED')),
  
  -- Failure tracking
  failure_reason      TEXT,
  attempts            INT NOT NULL DEFAULT 0 CHECK (attempts >= 0),
  
  -- Metadata
  metadata            JSONB,
  
  -- Timestamps
  created_at          TIMESTAMP NOT NULL DEFAULT NOW(),
  updated_at          TIMESTAMP NOT NULL DEFAULT NOW(),
  completed_at        TIMESTAMP
);

-- 2. Create indexes for performance
CREATE INDEX idx_withdrawals_user_status ON withdrawals(user_id, status);
CREATE INDEX idx_withdrawals_provider_ref ON withdrawals(provider_reference) WHERE provider_reference IS NOT NULL;
CREATE INDEX idx_withdrawals_status_created ON withdrawals(status, created_at DESC);
CREATE INDEX idx_withdrawals_created ON withdrawals(created_at DESC);

-- 3. Auto-update timestamp trigger
CREATE OR REPLACE FUNCTION update_withdrawal_timestamp()
RETURNS TRIGGER AS $$
BEGIN
  NEW.updated_at = NOW();
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_update_withdrawal_timestamp
  BEFORE UPDATE ON withdrawals
  FOR EACH ROW
  EXECUTE FUNCTION update_withdrawal_timestamp();

-- 4. Prevent modification of completed/failed withdrawals
CREATE OR REPLACE FUNCTION prevent_completed_withdrawal_modification()
RETURNS TRIGGER AS $$
BEGIN
  IF OLD.status IN ('COMPLETED', 'FAILED') AND NEW.status != OLD.status THEN
    RAISE EXCEPTION 'Cannot modify completed or failed withdrawal (ID: %)', OLD.id;
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_prevent_withdrawal_modification
  BEFORE UPDATE ON withdrawals
  FOR EACH ROW
  EXECUTE FUNCTION prevent_completed_withdrawal_modification();

-- 5. Create provider float accounts (LIABILITY accounts)
INSERT INTO accounts (id, code, name, type, currency, balance, "availableBalance", "isFrozen", "createdAt", "updatedAt")
VALUES 
  (gen_random_uuid(), 'FLOAT_MTNMOMO', 'MTN Mobile Money Float', 'LIABILITY', 'GHS', 0, 0, false, NOW(), NOW()),
  (gen_random_uuid(), 'FLOAT_VODAFONECASH', 'Vodafone Cash Float', 'LIABILITY', 'GHS', 0, 0, false, NOW(), NOW()),
  (gen_random_uuid(), 'FLOAT_AIRTELMONEY', 'AirtelTigo Money Float', 'LIABILITY', 'GHS', 0, 0, false, NOW(), NOW())
ON CONFLICT (code) DO NOTHING;

-- 6. Create bank cash account (ASSET account for completed payouts)
INSERT INTO accounts (id, code, name, type, currency, balance, "availableBalance", "isFrozen", "createdAt", "updatedAt")
VALUES 
  (gen_random_uuid(), 'BANK_CASH', 'Bank Cash Account', 'ASSET', 'GHS', 0, 0, false, NOW(), NOW())
ON CONFLICT (code) DO NOTHING;

-- 7. Create daily reconciliation table
CREATE TABLE IF NOT EXISTS daily_reconciliations (
  id                  UUID PRIMARY KEY DEFAULT gen_random_uuid(),
  date                DATE NOT NULL,
  provider            VARCHAR(50) NOT NULL,
  
  -- Counts and volumes
  withdrawal_count    INT NOT NULL DEFAULT 0,
  withdrawal_volume   DECIMAL(18,2) NOT NULL DEFAULT 0,
  
  -- Balances
  ledger_balance      DECIMAL(18,2) NOT NULL,
  provider_balance    DECIMAL(18,2) NOT NULL,
  
  -- Validation
  is_balanced         BOOLEAN NOT NULL DEFAULT false,
  discrepancies       JSONB,
  
  created_at          TIMESTAMP NOT NULL DEFAULT NOW(),
  
  CONSTRAINT unique_date_provider UNIQUE (date, provider)
);

CREATE INDEX idx_daily_reconciliations_date ON daily_reconciliations(date DESC);
CREATE INDEX idx_daily_reconciliations_provider ON daily_reconciliations(provider);
CREATE INDEX idx_daily_reconciliations_balanced ON daily_reconciliations(is_balanced) WHERE is_balanced = false;

-- 8. Add comments for documentation
COMMENT ON TABLE withdrawals IS 'User withdrawal requests with complete audit trail';
COMMENT ON COLUMN withdrawals.provider_reference IS 'Unique reference from payment provider (MTN/Vodafone/Airtel)';
COMMENT ON COLUMN withdrawals.attempts IS 'Number of payout API call attempts';
COMMENT ON COLUMN withdrawals.status IS 'PENDING: Just created | PROCESSING: Hold posted, API called | COMPLETED: Webhook confirmed | FAILED: Reversed';

COMMENT ON TABLE daily_reconciliations IS 'Daily reconciliation records comparing internal ledger to provider API balances';

-- 9. Verify accounts were created
SELECT 
  code, 
  name, 
  type, 
  balance, 
  currency 
FROM accounts 
WHERE code IN ('FLOAT_MTNMOMO', 'FLOAT_VODAFONECASH', 'FLOAT_AIRTELMONEY', 'BANK_CASH')
ORDER BY code;

-- ========================================================
-- VERIFICATION QUERIES
-- ========================================================

-- Check withdrawals table structure
\d withdrawals

-- Check if triggers are active
SELECT 
  trigger_name,
  event_manipulation,
  event_object_table
FROM information_schema.triggers
WHERE event_object_table = 'withdrawals';

-- Check if accounts exist
SELECT COUNT(*) as account_count 
FROM accounts 
WHERE code LIKE 'FLOAT_%' OR code = 'BANK_CASH';

-- Expected output: account_count should be 4

COMMENT ON DATABASE CURRENT_DATABASE() IS 'Migration applied: Withdrawal system with ledger-first architecture';