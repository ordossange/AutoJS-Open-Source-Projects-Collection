# Withdrawal System Implementation

This is the stub/scaffold for the withdrawal system. 

## CRITICAL: Complete Implementation Required

The files created here are **stubs only**. You MUST implement the full logic from:

- **WITHDRAWAL_ARCHITECTURE.md** - Core withdrawal flow (Part 1)
- **WITHDRAWAL_ARCHITECTURE_PART2.md** - Provider services, webhooks, tests (Part 2)

## Implementation Checklist

### 1. Database Setup
- [ ] Apply migration: `psql $DATABASE_URL < prisma/migrations/TIMESTAMP_create_withdrawals.sql`
- [ ] Update Prisma schema with Withdrawal model
- [ ] Run `npx prisma generate`
- [ ] Create provider float accounts (MTN, Vodafone, Airtel)
- [ ] Create BANK_CASH account

### 2. Service Implementation
- [ ] Copy full `initiateWithdrawal()` from WITHDRAWAL_ARCHITECTURE.md
- [ ] Copy full `completeWithdrawal()` from WITHDRAWAL_ARCHITECTURE.md
- [ ] Copy full `failWithdrawal()` from WITHDRAWAL_ARCHITECTURE.md
- [ ] Implement all helper methods

### 3. AccountingService Updates
- [ ] Add `createWithdrawalHold()` method
- [ ] Add `releaseWithdrawalHold()` method
- [ ] Add `reverseWithdrawalHold()` method
- [ ] Add `WITHDRAWAL` transaction types to enum

### 4. Webhook Security
- [ ] Verify WebhookVerificationMiddleware is working
- [ ] Test HMAC signature verification
- [ ] Test replay attack prevention
- [ ] Add webhook routes to controller

### 5. Testing
- [ ] Write unit tests
- [ ] Write integration tests
- [ ] Run concurrency tests
- [ ] Test with MTN sandbox

### 6. Production Deployment
- [ ] Configure production provider credentials
- [ ] Set up webhook URLs
- [ ] Enable reconciliation cron
- [ ] Monitor first transactions

## Safety Requirements (DO NOT SKIP)

Every requirement from the architecture MUST be implemented:

1. ✅ Ledger-first withdrawal
2. ✅ Idempotency guaranteed
3. ✅ Webhook-driven completion
4. ✅ Provider webhook security
5. ✅ Parallel withdrawal protection
6. ✅ Withdrawal table complete
7. ✅ Ledger always balances
8. ✅ Failed withdrawals auto-revert
9. ✅ Reconciliation logic

**NO SHORTCUTS. USER MONEY IS AT STAKE.**
