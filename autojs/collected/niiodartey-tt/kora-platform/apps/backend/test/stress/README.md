# Kora Platform - Stress & Load Testing Suite

## Overview

This comprehensive stress testing suite validates the Kora Platform's resilience under extreme conditions, covering scenarios that go beyond standard E2E tests. These tests verify system behavior under:

- **Concurrency pressure** (race conditions, double-spend attacks, deadlocks)
- **High load** (100+ concurrent operations, sustained traffic)
- **Edge cases** (expired tokens, suspended accounts, malicious input)
- **Infrastructure failures** (Redis downtime, connection pool exhaustion)
- **Payment system stress** (webhook replays, network failures)

## Test Coverage

### ✅ What These Tests Cover

| Category | Coverage |
|----------|----------|
| **Concurrency Safety** | Double-spend prevention, race conditions, deadlock detection, idempotency |
| **Load Testing** | 100 concurrent escrow releases, 50 riders, 200 RPS sustained load |
| **Payment System** | Webhook replay attacks, duplicate callbacks, refund collisions |
| **Edge Cases** | Expired tokens mid-transaction, suspended accounts, API abuse |
| **Redis Failures** | Cache misses, lock timeouts, connection issues, memory pressure |
| **Data Integrity** | Accounting equation verification, ledger balance consistency |
| **Malicious Behavior** | SQL injection, XSS, wallet draining, brute force attacks |

### ❌ What These Tests DO NOT Cover

As noted in the original requirements, these tests **DO NOT** validate:

- **UI Navigation Correctness** - Frontend routing and user flows
- **Notification Reliability** - Email/SMS/push delivery guarantees
- **Real MoMo Network Failures** - Actual provider API instability
- **Real Payment Callbacks** - Live webhook integrations
- **Network Instability** - TCP packet loss, network partitions
- **Physical Multi-Device Conflicts** - Actual mobile device coordination

## Test Files

### 1. `stress-concurrency.e2e-spec.ts`
**Focus**: Race conditions, double-spend attacks, deadlock prevention

**Key Tests**:
- ✅ Double-spend attack prevention (100 concurrent funding attempts)
- ✅ Double-withdrawal prevention (50 concurrent withdrawal attempts)
- ✅ Concurrent release vs refund (50+50 attempts)
- ✅ Webhook replay attack (100 duplicate callbacks)
- ✅ Circular escrow deadlock (10 users, circular transactions)
- ✅ Idempotency key handling (duplicate requests)
- ✅ Redis lock health checks (orphaned locks detection)

**Expected Outcomes**:
- Only 1 successful funding per escrow
- No duplicate ledger entries
- Accounting integrity maintained
- Minimal orphaned Redis locks

**Runtime**: ~15-20 minutes

---

### 2. `stress-load.e2e-spec.ts`
**Focus**: High-volume scenarios, sustained load

**Key Tests**:
- ✅ 100 concurrent user signups
- ✅ 200 concurrent login attempts (login storm)
- ✅ 100 concurrent escrow releases
- ✅ 50 riders accepting trips simultaneously
- ✅ 100 concurrent withdrawal initiations
- ✅ Sustained load: 1500 requests @ 50 req/sec for 30 seconds
- ✅ Database connection pool exhaustion (500 concurrent queries)

**Expected Outcomes**:
- 80%+ success rate under load
- P95 latency < 5 seconds
- No connection pool deadlocks
- Accounting integrity maintained

**Runtime**: ~25-30 minutes

---

### 3. `stress-payment.e2e-spec.ts`
**Focus**: Payment system resilience, webhook handling

**Key Tests**:
- ✅ Webhook replay attack prevention (100 duplicate callbacks)
- ✅ Mixed webhook callbacks (success/failure/pending)
- ✅ Payment initiation under load (100 concurrent)
- ✅ Payment timeout scenarios (expired payments)
- ✅ Concurrent deposits and withdrawals (50+50)
- ✅ Refund collision scenarios (100 concurrent refunds)
- ✅ Refund after release prevention
- ✅ Provider reference collision handling
- ✅ Payment status transition validation

**Expected Outcomes**:
- Only 1 ledger entry per payment
- No double-crediting
- Valid status transitions enforced
- Accounting integrity maintained

**Runtime**: ~15-20 minutes

---

### 4. `stress-edge-cases.e2e-spec.ts`
**Focus**: Edge cases, malicious behavior, security

**Key Tests**:
- ✅ Expired access tokens (during transaction)
- ✅ Expired refresh tokens
- ✅ Suspended account operations (blocked)
- ✅ Suspended user with active escrow
- ✅ API abuse and rate limiting (500 requests)
- ✅ Brute force login prevention (100 attempts)
- ✅ Rapid wallet draining prevention (200 concurrent withdrawals)
- ✅ SQL injection attempts (sanitization)
- ✅ XSS payload handling (input validation)
- ✅ Invalid amount boundaries (negative, zero, infinity)
- ✅ Multi-device login (10 devices simultaneously)
- ✅ Concurrent token refresh (50 refreshes)
- ✅ Frozen account transactions (blocked)
- ✅ Large escrow amounts (500,000 GHS)

**Expected Outcomes**:
- Expired tokens rejected (401)
- Suspended accounts blocked (403)
- Rate limiting enforced
- Malicious input sanitized or rejected
- Accounting integrity maintained

**Runtime**: ~20-25 minutes

---

### 5. `stress-redis.e2e-spec.ts`
**Focus**: Redis failure scenarios, cache resilience

**Key Tests**:
- ✅ Redis cache miss handling (empty cache)
- ✅ Cold cache performance (100 concurrent operations)
- ✅ Lock acquisition failures (active locks)
- ✅ Expired locks handling (TTL expiry)
- ✅ Redis unavailability (graceful degradation)
- ✅ Idempotency without cache (database fallback)
- ✅ Cache poisoning attempts
- ✅ Session cache misses
- ✅ Concurrent requests with cache invalidation
- ✅ Rate limiting without Redis
- ✅ Redis memory pressure (10MB+ data)

**Expected Outcomes**:
- System works without Redis (DB fallback)
- No data inconsistency
- Locks expire properly
- Accounting integrity maintained

**Runtime**: ~15-20 minutes

---

## Prerequisites

### Environment Setup

```bash
# Install dependencies
npm install

# Set up environment variables
cp .env.example .env
```

**Required Environment Variables**:
```env
DATABASE_URL=postgresql://user:password@localhost:5432/kora_test
REDIS_HOST=localhost
REDIS_PORT=6379
REDIS_PASSWORD=
JWT_SECRET=your-test-secret
JWT_REFRESH_SECRET=your-test-refresh-secret
```

### Database Setup

```bash
# Run migrations
npx prisma migrate dev

# Generate Prisma client
npx prisma generate
```

### Services Required

- ✅ PostgreSQL (localhost:5432)
- ✅ Redis (localhost:6379)
- ✅ Node.js 18+

## Running Tests

### Run All Stress Tests

```bash
# Full stress test suite (90+ minutes)
npm run test:stress

# Or with Jest directly
npm run test:e2e -- apps/backend/test/stress
```

### Run Individual Test Suites

```bash
# Concurrency tests only (~20 min)
npm run test:e2e -- apps/backend/test/stress/stress-concurrency.e2e-spec.ts

# Load tests only (~30 min)
npm run test:e2e -- apps/backend/test/stress/stress-load.e2e-spec.ts

# Payment tests only (~20 min)
npm run test:e2e -- apps/backend/test/stress/stress-payment.e2e-spec.ts

# Edge case tests only (~25 min)
npm run test:e2e -- apps/backend/test/stress/stress-edge-cases.e2e-spec.ts

# Redis failure tests only (~20 min)
npm run test:e2e -- apps/backend/test/stress/stress-redis.e2e-spec.ts
```

### Run Specific Test Cases

```bash
# Run only double-spend tests
npm run test:e2e -- apps/backend/test/stress/stress-concurrency.e2e-spec.ts -t "double-spend"

# Run only webhook replay tests
npm run test:e2e -- apps/backend/test/stress/stress-payment.e2e-spec.ts -t "webhook replay"
```

### Parallel Execution (Faster)

```bash
# Run test files in parallel (requires --maxWorkers flag)
npm run test:e2e -- apps/backend/test/stress --maxWorkers=3
```

⚠️ **Warning**: Parallel execution may cause resource contention. Use with caution.

## Test Output

### Console Output

Each test suite provides detailed console output:

```
🔥 Starting Concurrency Safety Stress Tests
================================================================================

📊 STRESS TEST RESULTS: Double-Spend Attack Prevention
================================================================================
Total Requests: 100
✅ Successful: 1 (1.00%)
❌ Failed: 99 (99.00%)

Timing Statistics (ms):
  Min: 45ms
  Max: 1203ms
  Avg: 234.56ms
  P50: 198ms
  P95: 567ms
  P99: 892ms

Error Breakdown:
  - Escrow already funded: 99 occurrences
================================================================================

📊 Ledger entries created: 2
   Expected: 2 (DR BANK_CASH, CR USER_WALLET)
   Wallet balance: 100.00 GHS (expected: ~100)

✅ Accounting integrity: VALID
```

### Accounting Integrity Checks

After each critical test, the helper runs integrity checks:

1. **Balanced Transactions**: ∑(DEBITS) = ∑(CREDITS) for each transaction
2. **Balance Consistency**: `account.balance` = last `ledgerEntry.balanceAfter`
3. **No Orphans**: All completed transactions have ledger entries
4. **Accounting Equation**: Assets = Liabilities + Equity

Example output:
```
✅ Accounting integrity: VALID
   - 0 unbalanced transactions
   - 0 balance mismatches
   - 0 orphaned transactions
   - Accounting equation balanced (diff: 0.00)
```

If issues are found:
```
❌ Accounting integrity: INVALID
   - 2 unbalanced transactions: txn-123 (diff: 10.5), txn-456 (diff: -5.2)
   - 1 balance mismatch: Account WALLET_abc (DB=100, Ledger=105)
```

## Performance Benchmarks

### Expected Performance (Reference Hardware: 16GB RAM, 8 CPU cores)

| Test Scenario | Concurrency | Expected P95 Latency | Success Rate |
|---------------|-------------|---------------------|--------------|
| Escrow Funding | 100 | < 500ms | 100% (1 success, 99 rejects) |
| Escrow Release | 100 | < 800ms | 100% |
| Withdrawal Initiation | 100 | < 300ms | Variable (balance dependent) |
| Login Storm | 200 | < 400ms | 80%+ (rate limiting) |
| Sustained Load (50 RPS) | 1500 total | < 5000ms | 80%+ |

### Hardware Requirements

**Minimum**:
- 8GB RAM
- 4 CPU cores
- 20GB disk space
- Postgres with 20 connections
- Redis with 256MB memory

**Recommended**:
- 16GB RAM
- 8 CPU cores
- 50GB SSD
- Postgres with 50 connections
- Redis with 512MB memory

## Troubleshooting

### Common Issues

#### 1. Test Timeouts

**Symptom**: Tests timeout after 2 minutes

**Solution**:
```typescript
// Increase timeout in test file
it('should handle load', async () => {
  // ... test code
}, 300000); // 5 minutes
```

Or globally:
```bash
jest --testTimeout=300000
```

#### 2. Database Connection Pool Exhausted

**Symptom**: `Error: Cannot acquire connection`

**Solution**: Increase pool size in Prisma:
```prisma
datasource db {
  provider = "postgresql"
  url      = env("DATABASE_URL")
}

// In connection string:
DATABASE_URL="postgresql://user:pass@localhost:5432/db?connection_limit=50"
```

#### 3. Redis Connection Errors

**Symptom**: `Error: Redis connection refused`

**Solution**:
```bash
# Check Redis is running
redis-cli ping  # Should return "PONG"

# Start Redis
redis-server

# Or with Docker
docker run -p 6379:6379 redis:7-alpine
```

#### 4. Out of Memory

**Symptom**: Node process crashes with OOM

**Solution**:
```bash
# Increase Node memory limit
NODE_OPTIONS="--max-old-space-size=4096" npm run test:stress
```

#### 5. Port Already in Use

**Symptom**: `Error: Port 3000 already in use`

**Solution**: Tests use random ports. If issue persists:
```bash
# Kill process on port
lsof -ti:3000 | xargs kill -9
```

## Cleanup

Tests automatically clean up test data in `afterAll()` hooks. If cleanup fails:

```bash
# Manual cleanup (run in Prisma Studio or psql)
DELETE FROM "LedgerEntry" WHERE "transaction"."userId" LIKE '%stress%';
DELETE FROM "Transaction" WHERE "userId" LIKE '%stress%';
DELETE FROM "Escrow" WHERE "buyerEmail" LIKE '%stress%';
DELETE FROM "Account" WHERE "userId" LIKE '%stress%';
DELETE FROM "Session" WHERE "userId" LIKE '%stress%';
DELETE FROM "RefreshToken" WHERE "userId" LIKE '%stress%';
DELETE FROM "User" WHERE "email" LIKE '%stress.test%';

# Clear Redis
redis-cli FLUSHDB
```

## CI/CD Integration

### GitHub Actions Example

```yaml
name: Stress Tests

on:
  schedule:
    - cron: '0 2 * * *'  # Run nightly at 2 AM
  workflow_dispatch:  # Manual trigger

jobs:
  stress-test:
    runs-on: ubuntu-latest
    timeout-minutes: 120

    services:
      postgres:
        image: postgres:15
        env:
          POSTGRES_PASSWORD: test
          POSTGRES_DB: kora_test
        options: >-
          --health-cmd pg_isready
          --health-interval 10s
          --health-timeout 5s
          --health-retries 5

      redis:
        image: redis:7-alpine
        options: >-
          --health-cmd "redis-cli ping"
          --health-interval 10s
          --health-timeout 5s
          --health-retries 5

    steps:
      - uses: actions/checkout@v3

      - name: Setup Node.js
        uses: actions/setup-node@v3
        with:
          node-version: '18'
          cache: 'npm'

      - name: Install dependencies
        run: npm ci

      - name: Run migrations
        run: npx prisma migrate deploy
        env:
          DATABASE_URL: postgresql://postgres:test@localhost:5432/kora_test

      - name: Run stress tests
        run: npm run test:stress
        env:
          DATABASE_URL: postgresql://postgres:test@localhost:5432/kora_test
          REDIS_HOST: localhost
          REDIS_PORT: 6379
          NODE_OPTIONS: --max-old-space-size=4096

      - name: Upload test results
        if: always()
        uses: actions/upload-artifact@v3
        with:
          name: stress-test-results
          path: test-results/
```

## Monitoring & Metrics

### Key Metrics to Monitor

1. **Transaction Success Rate**: Should be ~100% for funded operations
2. **Accounting Integrity**: Must be 100% valid
3. **P95 Latency**: Should be < 5s under load
4. **Redis Lock Health**: < 5 orphaned locks
5. **Error Rate**: Acceptable for rate-limited endpoints only

### Failure Thresholds

| Metric | Warning | Critical |
|--------|---------|----------|
| Accounting Integrity | < 100% | < 99.9% |
| Transaction Success Rate | < 95% | < 90% |
| P95 Latency | > 5s | > 10s |
| Orphaned Redis Locks | > 10 | > 50 |
| Double-Processing | > 0 | > 1 |

## Security Considerations

These tests intentionally simulate attack scenarios:

- ✅ **Double-spend attacks** - Validates prevention mechanisms
- ✅ **Webhook replays** - Tests idempotency
- ✅ **SQL injection** - Verifies input sanitization
- ✅ **Brute force** - Validates rate limiting
- ✅ **Wallet draining** - Tests concurrency controls

**⚠️ WARNING**: Only run these tests in **isolated test environments**. Do NOT run against production databases.

## Contributing

### Adding New Stress Tests

1. Create test file in `/test/stress/`
2. Use `StressTestHelper` for common operations
3. Include accounting integrity checks
4. Document expected outcomes
5. Set appropriate timeouts
6. Clean up test data in `afterAll()`

Example template:
```typescript
import { StressTestHelper } from './helpers/stress-test.helper';

describe('Stress Test: My Feature', () => {
  let helper: StressTestHelper;
  let createdUsers: string[] = [];

  beforeAll(async () => {
    // Setup
  });

  afterAll(async () => {
    await helper.cleanup(createdUsers);
  });

  it('should handle concurrent operations', async () => {
    const result = await helper.executeConcurrentRequests(
      async () => {
        // Your test logic
      },
      100 // concurrency
    );

    helper.printStressTestResults('Test Name', result);

    // Assertions
    expect(result.successful).toBe(100);

    // Verify integrity
    const integrity = await helper.verifyAccountingIntegrity();
    expect(integrity.valid).toBe(true);
  }, 120000); // 2 min timeout
});
```

## License

Copyright © 2025 Kora Platform. All rights reserved.

---

## Quick Reference

```bash
# Run all stress tests
npm run test:stress

# Run specific suite
npm run test:e2e -- apps/backend/test/stress/stress-concurrency.e2e-spec.ts

# Run with verbose output
npm run test:e2e -- apps/backend/test/stress --verbose

# Run in watch mode (for development)
npm run test:e2e -- apps/backend/test/stress --watch

# Generate coverage report
npm run test:e2e -- apps/backend/test/stress --coverage
```

**Need Help?** Open an issue or contact the platform team.
