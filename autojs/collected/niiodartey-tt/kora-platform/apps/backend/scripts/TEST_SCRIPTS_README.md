# Kora Test Scripts

## Overview

5 production-ready test scripts for validating the Kora platform's core financial flows.

**IMPORTANT**: All scripts LEAVE test data in the database for inspection. No automatic cleanup.

## Scripts

### 1. `test-deposit.sh`
Tests MTN deposit flow from initiation to webhook confirmation.

**Flow**:
1. Create user
2. Check initial balance (0 GHS)
3. Initiate deposit (100 GHS)
4. Simulate MTN webhook (success)
5. Verify final balance (100 GHS)

**Run**:
```bash
./scripts/test-deposit.sh
```

**Expected Output**:
```
✓ DEPOSIT TEST PASSED
  Balance increased correctly
  Initial: 0 GHS → Final: 100 GHS
```

---

### 2. `test-withdrawal.sh`
Tests withdrawal flow with escrow hold system.

**Flow**:
1. Create & fund user (200 GHS)
2. Initiate withdrawal (50 GHS)
3. Check balance on hold
4. Simulate payout webhook (success)
5. Verify final balance

**Run**:
```bash
./scripts/test-withdrawal.sh
```

**Expected Output**:
```
✓ WITHDRAWAL TEST PASSED
  Withdrawal completed successfully
  Balance reduced by: ~52 GHS (withdrawal + fee)
```

---

### 3. `test-escrow-flow.sh`
Tests complete buyer-seller escrow transaction.

**Flow**:
1. Create buyer & seller
2. Fund buyer wallet (200 GHS)
3. Set buyer PIN (1357)
4. Create chat
5. Seller creates payment request (100 GHS)
6. Buyer funds escrow
7. Buyer releases escrow
8. Verify balances (seller +100 GHS, buyer -102 GHS)

**Run**:
```bash
./scripts/test-escrow-flow.sh
```

**Expected Output**:
```
✓ ESCROW FLOW TEST PASSED
  Buyer paid:       102 GHS (amount + fee)
  Seller received:  100 GHS
  Platform earned:  2 GHS (fee)
```

---

### 4. `check-balances.ts`
Verifies accounting integrity and ledger consistency.

**Checks**:
- Accounting equation: Assets = Liabilities + Equity
- Transaction balance: Debits = Credits
- Ledger consistency: DB balances match ledger entries

**Run**:
```bash
npx ts-node scripts/check-balances.ts
```

**Expected Output**:
```
✓ Accounting Equation Balanced
✓ All transactions balanced
✓ All account balances match ledger entries

✓ ALL INTEGRITY CHECKS PASSED
```

---

### 5. `seed-test-data.ts`
Creates test users with funded wallets for manual testing.

**Creates**:
- 2 Buyers (500 GHS each)
- 2 Sellers (100 GHS each)
- 1 Admin (no wallet)

**Credentials**:
- Email: `buyer1@test.com`, `buyer2@test.com`, etc.
- Password: `TestPass123!`
- PIN: `1357` (buyers & sellers only)

**Run**:
```bash
npx ts-node scripts/seed-test-data.ts
```

**Use Case**: Manual testing via Postman/Insomnia with pre-funded accounts.

---

## Running All Tests

```bash
# Sequential execution
./scripts/test-deposit.sh && \
./scripts/test-withdrawal.sh && \
./scripts/test-escrow-flow.sh && \
npx ts-node scripts/check-balances.ts

# Or create a runner
cat > scripts/run-all-tests.sh << 'EOF'
#!/bin/bash
set -e
./scripts/test-deposit.sh
./scripts/test-withdrawal.sh
./scripts/test-escrow-flow.sh
npx ts-node scripts/check-balances.ts
echo "✓ ALL TESTS PASSED"
EOF
chmod +x scripts/run-all-tests.sh
./scripts/run-all-tests.sh
```

---

## Database Inspection

After running tests, inspect data:

```bash
# Via Prisma Studio (GUI)
npx prisma studio

# Via Docker exec (CLI)
docker exec -it kora-postgres psql -U kora_user -d kora_db

# Queries
SELECT * FROM users WHERE email LIKE '%test%';
SELECT * FROM transactions ORDER BY "createdAt" DESC LIMIT 10;
SELECT * FROM escrows WHERE "createdAt" > NOW() - INTERVAL '1 hour';
```

---

## Cleanup

Scripts **DO NOT** auto-cleanup. To manually clean test data:

```sql
-- Delete test users (cascades to accounts, transactions, etc.)
DELETE FROM users WHERE email LIKE '%test%' OR email LIKE '%@example.com';

-- Or use stress test cleanup helper
npx ts-node test/stress/helpers/cleanup-test-data.ts
```

---

## Troubleshooting

### "User not authenticated"
- Token may have expired (15 min default)
- Re-run script to get fresh token

### "Webhook already processed"
- Idempotency key collision
- Wait 24 hours or change Redis TTL

### "Insufficient balance"
- Previous test may have failed mid-flow
- Check user balance: `SELECT * FROM accounts WHERE "userId" = '...'`

### "Escrow not found"
- Timing issue with async operations
- Increase `sleep` durations in scripts

---

## Configuration

Scripts use these defaults:

| Setting | Value | Override |
|---------|-------|----------|
| API URL | `http://localhost:3000` | Set `API_URL` env var |
| Phone prefix | `+233` | Edit script directly |
| Deposit amount | 100 GHS | Edit `DEPOSIT_AMOUNT` |
| Withdrawal amount | 50 GHS | Edit `WITHDRAWAL_AMOUNT` |
| Escrow amount | 100 GHS | Edit `ESCROW_AMOUNT` |
| PIN | 1357 | Edit in escrow script |

---

## CI/CD Integration

```yaml
# .github/workflows/test.yml
- name: Run integration tests
  run: |
    ./scripts/test-deposit.sh
    ./scripts/test-withdrawal.sh
    ./scripts/test-escrow-flow.sh
    npx ts-node scripts/check-balances.ts
```

---

## Next Steps

1. Run `seed-test-data.ts` to create persistent test accounts
2. Run individual flow tests to validate each feature
3. Run `check-balances.ts` after manual testing to verify integrity
4. Inspect data via Prisma Studio
5. Cleanup when ready

**REMEMBER**: Scripts leave data for inspection. Clean up manually when done.
