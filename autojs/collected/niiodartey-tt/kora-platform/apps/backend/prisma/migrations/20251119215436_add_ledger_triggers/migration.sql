-- ============================================================================
-- LEDGER INTEGRITY TRIGGERS
-- ============================================================================

-- Function: Generate hash for ledger entry
CREATE OR REPLACE FUNCTION generate_ledger_hash()
RETURNS TRIGGER AS $$
DECLARE
  previous_hash TEXT;
BEGIN
  -- Get previous hash for this account
  SELECT hash INTO previous_hash
  FROM "ledger_entries"
  WHERE "accountId" = NEW."accountId"
  ORDER BY "createdAt" DESC
  LIMIT 1;

  -- Generate hash: SHA256(transactionId|accountId|entryType|amount|balanceAfter|previousHash)
  NEW.hash = encode(
    digest(
      CONCAT(
        NEW."transactionId"::text, '|',
        NEW."accountId"::text, '|',
        NEW."entryType"::text, '|',
        NEW.amount::text, '|',
        NEW."balanceAfter"::text, '|',
        COALESCE(previous_hash, 'genesis')
      ),
      'sha256'
    ),
    'hex'
  );

  RETURN NEW;
END;
$$ LANGUAGE plpgsql;

-- Trigger: Auto-generate hash before insert
CREATE TRIGGER ledger_hash_trigger
BEFORE INSERT ON "ledger_entries"
FOR EACH ROW
EXECUTE FUNCTION generate_ledger_hash();

-- ============================================================================
-- IMMUTABILITY TRIGGERS
-- ============================================================================

-- Function: Prevent updates
CREATE OR REPLACE FUNCTION prevent_ledger_update()
RETURNS TRIGGER AS $$
BEGIN
  RAISE EXCEPTION 'Ledger entries are immutable and cannot be updated';
END;
$$ LANGUAGE plpgsql;

-- Function: Prevent deletes
CREATE OR REPLACE FUNCTION prevent_ledger_delete()
RETURNS TRIGGER AS $$
BEGIN
  RAISE EXCEPTION 'Ledger entries are immutable and cannot be deleted';
END;
$$ LANGUAGE plpgsql;

-- Trigger: Block updates
CREATE TRIGGER prevent_ledger_entry_update
BEFORE UPDATE ON "ledger_entries"
FOR EACH ROW
EXECUTE FUNCTION prevent_ledger_update();

-- Trigger: Block deletes
CREATE TRIGGER prevent_ledger_entry_delete
BEFORE DELETE ON "ledger_entries"
FOR EACH ROW
EXECUTE FUNCTION prevent_ledger_delete();