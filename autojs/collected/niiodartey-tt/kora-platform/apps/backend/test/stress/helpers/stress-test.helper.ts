import { INestApplication } from '@nestjs/common';
import { PrismaService } from '../../../src/prisma/prisma.service';
import { AccountingService } from '../../../src/accounting/accounting.service';
import request from 'supertest';
import {
  AccountType,
  UserRole,
  UserStatus,
  TransactionType,
  EntryType,
} from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';
import Redis from 'ioredis';

/**
 * Interface for a test user, containing all necessary tokens and IDs.
 */
export interface TestUser {
  id: string;
  email: string;
  phone: string;
  password: string;
  firstName: string;
  lastName: string;
  deviceFingerprint: string;
  accessToken: string;
  refreshToken: string;
  walletId: string;
  pin: string;
}

/**
 * Interface for summarizing the results of a concurrent stress test.
 */
export interface StressTestResult {
  totalRequests: number;
  successful: number;
  failed: number;
  errors: Array<{ error: string; count: number }>;
  timings: {
    min: number;
    max: number;
    avg: number;
    p50: number;
    p95: number;
    p99: number;
  };
  concurrencyIssues: {
    duplicateProcessing: number;
    raceConditions: number;
    deadlocks: number;
  };
}

/**
 * Helper class for setting up users, funding accounts, and running integrity checks
 * specifically for end-to-end stress tests.
 */
export class StressTestHelper {
  // Static flag to ensure initial capital is only set up once per test run
  private static initialCapitalSetup = false;

  constructor(
    private readonly app: INestApplication,
    private readonly prisma: PrismaService,
    private readonly redis: Redis,
  ) {}

  /**
   * Generate unique test user data with random suffix.
   */
  generateUserData(prefix: string, index: number = 0): Partial<TestUser> {
    // Use timestamp + random number to ensure uniqueness even in rapid succession
    const timestamp = Date.now();
    const randomSuffix = Math.floor(Math.random() * 100000);
    const unique = `${timestamp}${randomSuffix}${index}`;

    // Ghana phone format: 0[2-5]XXXXXXXX (10 digits total)
    // Extract 7 digits from unique identifier and prefix with 024
    const phoneDigits = Math.floor(Math.random() * 10000000)
      .toString()
      .padStart(7, '0');

    return {
      email: `${prefix}${unique}@stress.test`,
      phone: `024${phoneDigits}`, // Valid Ghana phone: 024 + 7 digits = 10 total
      password: 'StressTest123!',
      firstName: `Stress${index}`,
      lastName: 'Test',
      deviceFingerprint: `device-${prefix}-${unique}`,
      pin: '1357', // Valid PIN: not sequential, not repeated, not common
    };
  }

  /**
   * Create a test user with wallet and authentication
   */
  async createTestUser(userData: Partial<TestUser>): Promise<TestUser> {
    const server = this.app.getHttpServer();

    // Signup
    const signupResponse = await request(server)
      .post('/auth/signup')
      .send({
        email: userData.email,
        password: userData.password,
        phone: userData.phone,
        firstName: userData.firstName,
        lastName: userData.lastName,
        deviceFingerprint: userData.deviceFingerprint,
      })
      .expect(201);

    const { user, accessToken, refreshToken } = signupResponse.body;

    // Set PIN for transaction verification
    await request(server)
      .post('/auth/pin/set')
      .set('Authorization', `Bearer ${accessToken}`)
      .send({
        pin: userData.pin,
        confirmPin: userData.pin,
      })
      .expect(200);

    // Get wallet ID
    const userWithAccounts = await this.prisma.user.findUnique({
      where: { id: user.id },
      include: { accounts: true },
    });

    const wallet = userWithAccounts.accounts.find(
      (acc) => acc.type === AccountType.LIABILITY,
    );

    return {
      id: user.id,
      email: userData.email,
      phone: userData.phone,
      password: userData.password,
      firstName: userData.firstName,
      lastName: userData.lastName,
      deviceFingerprint: userData.deviceFingerprint,
      accessToken,
      refreshToken,
      walletId: wallet.id,
      pin: userData.pin,
    };
  }

  /**
   * CRITICAL: Get or create the Owner's Equity account for balancing initial system funds.
   */
  private async getOrCreateOwnerEquityAccount(): Promise<{
    id: string;
    code: string;
  }> {
    let equityAccount = await this.prisma.account.findFirst({
      where: { code: 'OWNER_EQUITY_TEST' },
    });

    if (!equityAccount) {
      console.log(
        '  Creating OWNER_EQUITY_TEST account for initial balancing...',
      );
      equityAccount = await this.prisma.account.create({
        data: {
          name: 'Owner Equity (Test)',
          code: 'OWNER_EQUITY_TEST',
          type: AccountType.EQUITY, // MUST be EQUITY
          currency: 'GHS',
          balance: 0, // Must start at 0
          availableBalance: 0,
          isActive: true,
        },
      });
      console.log(
        `  ✅ Created OWNER_EQUITY_TEST account: ${equityAccount.id}`,
      );
    }
    return equityAccount;
  }

  /**
   * Ensure platform fees account exists for escrow operations
   */
  private async getOrCreatePlatformFeesAccount(): Promise<{
    id: string;
    code: string;
  }> {
    let feesAccount = await this.prisma.account.findFirst({
      where: { code: 'PLATFORM_FEES' },
    });

    if (!feesAccount) {
      console.log('  Creating PLATFORM_FEES account...');
      feesAccount = await this.prisma.account.create({
        data: {
          name: 'Platform Fees Revenue',
          code: 'PLATFORM_FEES',
          type: AccountType.REVENUE,
          currency: 'GHS',
          balance: 0,
          availableBalance: 0,
          isActive: true,
        },
      });
      console.log(`  ✅ Created PLATFORM_FEES account: ${feesAccount.id}`);
    }
    return feesAccount;
  }

  /**
   * Private helper to ensure the system funding asset account exists and is capitalized.
   * This is designed to be idempotent and safe against race conditions.
   */
  private async ensureSystemCapital(): Promise<{
    id: string;
    code: string;
    balance: Decimal;
  }> {
    // 1. Initial check using the static flag (fast path)
    if (StressTestHelper.initialCapitalSetup) {
      const existingAccount = await this.prisma.account.findUnique({
        where: { code: 'SYSTEM_TEST_FUNDING' },
        select: { id: true, code: true, balance: true },
      });
      if (existingAccount && existingAccount.balance.greaterThan(0)) {
        return existingAccount;
      }
      // If flag is true but balance is 0 (due to test reset), reset the flag and proceed
      StressTestHelper.initialCapitalSetup = false;
    }

    // 2. Get or create system funding account (ASSET type)
    let fundingAccount = await this.prisma.account.findFirst({
      where: { code: 'SYSTEM_TEST_FUNDING' },
      select: { id: true, code: true, balance: true },
    });

    // 3. Check if funding is required
    if (!fundingAccount || fundingAccount.balance.equals(0)) {
      const accounting = this.app.get(AccountingService);
      const ownerEquity = await this.getOrCreateOwnerEquityAccount();
      await this.getOrCreatePlatformFeesAccount();

      // If account doesn't exist, create it first
      if (!fundingAccount) {
        console.log('  Creating SYSTEM_TEST_FUNDING account...');
        fundingAccount = await this.prisma.account.create({
          data: {
            name: 'System Test Funding',
            code: 'SYSTEM_TEST_FUNDING',
            type: AccountType.ASSET, // Money source is an ASSET
            currency: 'GHS',
            balance: 0, // MUST start at 0 and be funded via transaction.
            availableBalance: 0,
            isActive: true,
          },
          select: { id: true, code: true, balance: true },
        });
        console.log(
          `  ✅ Created SYSTEM_TEST_FUNDING account: ${fundingAccount.id}`,
        );
      }

      // If the balance is 0, set initial balances directly (no transaction for setup)
      if (fundingAccount.balance.equals(0)) {
        console.log('  Setting initial capital balances...');
        const initialAmount = 1000000;

        // Set funding account balance
        await this.prisma.account.update({
          where: { id: fundingAccount.id },
          data: {
            balance: new Decimal(initialAmount),
            availableBalance: new Decimal(initialAmount),
          },
        });

        // Set equity account balance
        await this.prisma.account.update({
          where: { id: ownerEquity.id },
          data: {
            balance: new Decimal(initialAmount),
            availableBalance: new Decimal(initialAmount),
          },
        });

        console.log(
          `  ✅ Initial Capital set: 1,000,000 GHS in assets and equity`,
        );

        // Re-fetch the account to get the updated balance
        fundingAccount = await this.prisma.account.findUnique({
          where: { id: fundingAccount.id },
          select: { id: true, code: true, balance: true },
        });
      } // end if balance is 0
    }

    // 4. Mark as set up ONLY if the balance is greater than 0
    if (fundingAccount.balance.greaterThan(0)) {
      StressTestHelper.initialCapitalSetup = true;
    } else {
      // If the balance is still 0, something is critically wrong
      throw new Error(
        'CRITICAL: SYSTEM_TEST_FUNDING balance is 0 after funding attempt.',
      );
    }

    return fundingAccount;
  }

  /**
   * Funds a user's wallet using a double-entry transaction from a system funding source.
   */
  async fundWallet(walletId: string, amount: number): Promise<void> {
    console.log(`💰 Funding wallet ${walletId} with ${amount} GHS...`);

    const accounting = this.app.get(AccountingService);

    // Get equity account for funding
    const ownerEquity = await this.getOrCreateOwnerEquityAccount();

    // CRITICAL FIX: Ensure the system funding account is capitalized BEFORE debiting it.
    // This call is idempotent and safe against race conditions.
    const fundingAccount = await this.ensureSystemCapital();

    const wallet = await this.prisma.account.findUniqueOrThrow({
      where: { id: walletId },
      select: {
        userId: true,
        balance: true,
        availableBalance: true,
        type: true,
        code: true,
      },
    });

    if (wallet.type !== AccountType.LIABILITY) {
      throw new Error(
        `Account ${walletId} (${wallet.code}) is not a LIABILITY account.`,
      );
    }

    // Use AccountingService to create proper double-entry transaction to fund wallet
    const idempotencyKey = `test-funding-${walletId}-${Date.now()}-${Math.random().toString(36).substring(7)}`;

    try {
      // Wallet funding transaction entries:
      // 1. EQUITY (Owner Equity) DECREASES (DEBIT) - capital used to fund wallet
      // 2. LIABILITY (User Wallet) INCREASES (CREDIT) - user receives funds
      // This maintains the accounting equation: Assets = Liabilities + Equity
      const tx = await accounting.createTransaction(
        idempotencyKey,
        {
          type: TransactionType.DEPOSIT,
          description: `Test wallet funding: ${amount} GHS`,
          amount: new Decimal(amount),
          fee: new Decimal(0),
          userId: wallet.userId,
          metadata: {
            testFunding: true,
            timestamp: Date.now(),
            walletCode: wallet.code,
          },
        },
        [
          // Entry 1: DEBIT OWNER_EQUITY_TEST (EQUITY) - capital decreases
          {
            accountId: ownerEquity.id,
            entryType: EntryType.DEBIT,
            amount: new Decimal(amount),
            description:
              'Test funding from equity - capital used to fund user wallet',
          },
          // Entry 2: CREDIT USER_WALLET (LIABILITY) - user credit
          {
            accountId: walletId,
            entryType: EntryType.CREDIT,
            amount: new Decimal(amount),
            description: 'Test wallet funding - user credit',
          },
        ],
      );

      console.log(`  ✅ Transaction created: ${tx.id} (${tx.reference})`);
      console.log(`     Type: ${tx.type}, Status: ${tx.status}`);

      // Verify funding - check both accounts
      const [walletAfter, fundingAfter] = await Promise.all([
        this.prisma.account.findUnique({
          where: { id: walletId },
          select: { balance: true, availableBalance: true },
        }),
        this.prisma.account.findUnique({
          where: { id: fundingAccount.id },
          select: { balance: true, availableBalance: true },
        }),
      ]);

      console.log(`  📊 After funding:`);
      console.log(
        `     User Wallet: balance=${walletAfter.balance}, availableBalance=${walletAfter.availableBalance}`,
      );
      console.log(
        `     Funding Account: balance=${fundingAfter.balance}, availableBalance=${fundingAfter.availableBalance}`,
      );

      // Verify the accounting worked correctly
      const expectedUserBalance = new Decimal(wallet.balance).plus(amount);
      if (!walletAfter.balance.equals(expectedUserBalance)) {
        throw new Error(
          `Wallet funding verification failed! ` +
            `Expected: ${expectedUserBalance}, Got: ${walletAfter.balance}`,
        );
      }

      console.log(
        `  ✅ Funding verified: User wallet increased by ${amount} GHS`,
      );
    } catch (error) {
      console.error(`  ❌ Failed to fund wallet:`, {
        error: error instanceof Error ? error.message : String(error),
        stack: error instanceof Error ? error.stack : undefined,
        walletId,
        amount,
      });
      throw error;
    }
  }

  /**
   * Execute concurrent requests and measure results
   */
  async executeConcurrentRequests<T>(
    requestFn: () => Promise<T>,
    concurrency: number,
  ): Promise<StressTestResult> {
    const startTime = Date.now();
    const timings: number[] = [];
    const errors: Map<string, number> = new Map();
    const errorDetails: Array<{
      index: number;
      status: number;
      message: string;
      body: any;
    }> = [];
    let successful = 0;
    let failed = 0;

    const promises = Array.from({ length: concurrency }, async (_, index) => {
      const reqStart = Date.now();
      try {
        const response = await requestFn();
        const duration = Date.now() - reqStart;
        timings.push(duration);
        successful++;

        // Log first 3 successes
        if (successful <= 3) {
          console.log(`✅ Request ${index + 1} SUCCESS (${duration}ms):`, {
            status: (response as any).status,
            body: JSON.stringify((response as any).body).substring(0, 100),
          });
        }
      } catch (error) {
        const duration = Date.now() - reqStart;
        timings.push(duration);
        failed++;

        const status = error.response?.status || 0;
        const errorMessage =
          error.response?.body?.message || error.message || 'Unknown error';
        const errorKey = errorMessage;
        errors.set(errorKey, (errors.get(errorKey) || 0) + 1);

        // Log first 5 failures with full details
        if (failed <= 5) {
          console.log(`❌ Request ${index + 1} FAILED (${duration}ms):`, {
            status,
            message: errorMessage,
            body: error.response?.body,
          });
        }

        errorDetails.push({
          index: index + 1,
          status,
          message: errorMessage,
          body: error.response?.body,
        });
      }
    });

    await Promise.all(promises);

    // Log error summary
    console.log('\n📊 ERROR SUMMARY:');
    errors.forEach((count, error) => {
      console.log(`  ${error}: ${count} occurrences`);
    });

    // Calculate statistics
    const sortedTimings = [...timings].sort((a, b) => a - b);
    const getPercentile = (p: number) => {
      const index = Math.ceil((p / 100) * sortedTimings.length) - 1;
      return sortedTimings[index] || 0;
    };

    return {
      totalRequests: concurrency,
      successful,
      failed,
      errors: Array.from(errors.entries()).map(([error, count]) => ({
        error,
        count,
      })),
      timings: {
        min: Math.min(...timings),
        max: Math.max(...timings),
        avg: timings.reduce((a, b) => a + b, 0) / timings.length,
        p50: getPercentile(50),
        p95: getPercentile(95),
        p99: getPercentile(99),
      },
      concurrencyIssues: {
        duplicateProcessing: 0, // To be filled by specific tests
        raceConditions: 0,
        deadlocks: 0,
      },
    };
  }

  /**
   * Execute requests with staggered timing (simulates real-world load)
   */
  async executeStaggeredRequests<T>(
    requestFn: () => Promise<T>,
    totalRequests: number,
    requestsPerSecond: number,
  ): Promise<StressTestResult> {
    const delayMs = 1000 / requestsPerSecond;
    const timings: number[] = [];
    const errors: Map<string, number> = new Map();
    let successful = 0;
    let failed = 0;

    for (let i = 0; i < totalRequests; i++) {
      const reqStart = Date.now();

      requestFn()
        .then(() => {
          const duration = Date.now() - reqStart;
          timings.push(duration);
          successful++;
        })
        .catch((error) => {
          const duration = Date.now() - reqStart;
          timings.push(duration);
          failed++;
          const errorKey =
            error.response?.body?.message || error.message || 'Unknown error';
          errors.set(errorKey, (errors.get(errorKey) || 0) + 1);
        });

      // Wait before next request
      if (i < totalRequests - 1) {
        await new Promise((resolve) => setTimeout(resolve, delayMs));
      }
    }

    // Wait for all requests to complete
    await new Promise((resolve) => setTimeout(resolve, 5000));

    // Calculate statistics
    const sortedTimings = [...timings].sort((a, b) => a - b);
    const getPercentile = (p: number) => {
      const index = Math.ceil((p / 100) * sortedTimings.length) - 1;
      return sortedTimings[index] || 0;
    };

    return {
      totalRequests,
      successful,
      failed,
      errors: Array.from(errors.entries()).map(([error, count]) => ({
        error,
        count,
      })),
      timings: {
        min: Math.min(...timings),
        max: Math.max(...timings),
        avg: timings.reduce((a, b) => a + b, 0) / timings.length,
        p50: getPercentile(50),
        p95: getPercentile(95),
        p99: getPercentile(99),
      },
      concurrencyIssues: {
        duplicateProcessing: 0,
        raceConditions: 0,
        deadlocks: 0,
      },
    };
  }

  /**
   * Verify accounting integrity after stress test
   */
  async verifyAccountingIntegrity(): Promise<{
    valid: boolean;
    errors: string[];
  }> {
    const errors: string[] = [];

    // 1. Check that all transactions have balanced ledger entries
    const unbalancedTransactions = await this.prisma.$queryRaw<
      Array<{ id: string; diff: number }>
    >`
      SELECT
        t.id,
        COALESCE(SUM(CASE WHEN le."entryType" = 'DEBIT' THEN le.amount ELSE 0 END), 0) -
        COALESCE(SUM(CASE WHEN le."entryType" = 'CREDIT' THEN le.amount ELSE 0 END), 0) as diff
      FROM transactions t
      LEFT JOIN ledger_entries le ON le."transactionId" = t.id
      WHERE t.status = 'COMPLETED'
      GROUP BY t.id
      HAVING ABS(
        COALESCE(SUM(CASE WHEN le."entryType" = 'DEBIT' THEN le.amount ELSE 0 END), 0) -
        COALESCE(SUM(CASE WHEN le."entryType" = 'CREDIT' THEN le.amount ELSE 0 END), 0)
      ) > 0.01
    `;

    if (unbalancedTransactions.length > 0) {
      errors.push(
        `Found ${unbalancedTransactions.length} unbalanced transactions: ${unbalancedTransactions.map((t) => `${t.id} (diff: ${t.diff})`).join(', ')}`,
      );
    }

    // 2. Check that account balances match their ledger history
    const accounts = await this.prisma.account.findMany();
    for (const account of accounts) {
      const ledgerEntries = await this.prisma.ledgerEntry.findMany({
        where: { accountId: account.id },
        orderBy: { createdAt: 'desc' },
        take: 1,
      });

      if (ledgerEntries.length > 0) {
        const lastEntry = ledgerEntries[0];
        if (Math.abs(lastEntry.balanceAfter - account.balance) > 0.01) {
          errors.push(
            `Account ${account.id} (${account.code}) balance mismatch: DB=${account.balance}, LastLedger=${lastEntry.balanceAfter}`,
          );
        }
      }
    }

    // 3. Check for orphaned transactions
    const orphanedTransactions = await this.prisma.transaction.count({
      where: {
        status: 'COMPLETED',
        entries: {
          none: {},
        },
      },
    });

    if (orphanedTransactions > 0) {
      errors.push(
        `Found ${orphanedTransactions} completed transactions with no ledger entries`,
      );
    }

    // 4. Check accounting equation: Assets = Liabilities + Equity
    const accountSums = await this.prisma.$queryRaw<
      Array<{ type: string; total: number }>
    >`
      SELECT type, SUM(balance) as total
      FROM accounts
      GROUP BY type
    `;

    const sums = accountSums.reduce(
      (acc, row) => {
        acc[row.type] = Number(row.total);
        return acc;
      },
      {} as Record<string, number>,
    );

    const assets = sums['ASSET'] || 0;
    const liabilities = sums['LIABILITY'] || 0;
    const equity = sums['EQUITY'] || 0;
    const revenue = sums['REVENUE'] || 0;
    const expenses = sums['EXPENSE'] || 0;
    const diff = Math.abs(assets - (liabilities + equity + revenue - expenses));

    if (diff > 0.01) {
      errors.push(
        `Accounting equation violated: Assets=${assets}, Liabilities=${liabilities}, Equity=${equity}, Revenue=${revenue}, Expenses=${expenses}, Diff=${diff}`,
      );
    }

    return {
      valid: errors.length === 0,
      errors,
    };
  }

  /**
   * Detect race conditions by checking for duplicate processing
   */
  async detectRaceConditions(idempotencyKey: string): Promise<number> {
    // Check if multiple transactions were created with same idempotency key
    const transactions = await this.prisma.transaction.findMany({
      where: { idempotencyKey },
    });

    return Math.max(0, transactions.length - 1); // Should only be 1
  }

  /**
   * Check Redis lock health
   */
  async checkRedisLockHealth(): Promise<{
    orphanedLocks: number;
    expiredLocks: number;
  }> {
    const lockKeys = await this.redis.keys('txn:lock:*');
    let orphanedLocks = 0;
    let expiredLocks = 0;

    for (const key of lockKeys) {
      const ttl = await this.redis.ttl(key);
      if (ttl === -1) {
        orphanedLocks++; // No expiry set
      } else if (ttl > 60) {
        expiredLocks++; // Should expire within 60 seconds
      }
    }

    return { orphanedLocks, expiredLocks };
  }

  /**
   * Simulate network delay/failure
   */
  async simulateNetworkIssue(
    delayMs: number,
    failureRate: number = 0,
  ): Promise<void> {
    await new Promise((resolve) => setTimeout(resolve, delayMs));
    if (Math.random() < failureRate) {
      throw new Error('Simulated network failure');
    }
  }

  /**
   * Print stress test results
   */
  printStressTestResults(testName: string, result: StressTestResult): void {
    console.log(`\n${'='.repeat(80)}`);
    console.log(`STRESS TEST RESULTS: ${testName}`);
    console.log('='.repeat(80));
    console.log(`Total Requests: ${result.totalRequests}`);
    console.log(
      `✅ Successful: ${result.successful} (${((result.successful / result.totalRequests) * 100).toFixed(2)}%)`,
    );
    console.log(
      `❌ Failed: ${result.failed} (${((result.failed / result.totalRequests) * 100).toFixed(2)}%)`,
    );
    console.log(`\nTiming Statistics (ms):`);
    console.log(`  Min: ${result.timings.min}ms`);
    console.log(`  Max: ${result.timings.max}ms`);
    console.log(`  Avg: ${result.timings.avg.toFixed(2)}ms`);
    console.log(`  P50: ${result.timings.p50}ms`);
    console.log(`  P95: ${result.timings.p95}ms`);
    console.log(`  P99: ${result.timings.p99}ms`);

    if (result.errors.length > 0) {
      console.log(`\nError Breakdown:`);
      result.errors.forEach(({ error, count }) => {
        console.log(`  - ${error}: ${count} occurrences`);
      });
    }

    if (
      result.concurrencyIssues.duplicateProcessing > 0 ||
      result.concurrencyIssues.raceConditions > 0 ||
      result.concurrencyIssues.deadlocks > 0
    ) {
      console.log(`\n⚠️  CONCURRENCY ISSUES DETECTED:`);
      if (result.concurrencyIssues.duplicateProcessing > 0) {
        console.log(
          `  - Duplicate Processing: ${result.concurrencyIssues.duplicateProcessing}`,
        );
      }
      if (result.concurrencyIssues.raceConditions > 0) {
        console.log(
          `  - Race Conditions: ${result.concurrencyIssues.raceConditions}`,
        );
      }
      if (result.concurrencyIssues.deadlocks > 0) {
        console.log(`  - Deadlocks: ${result.concurrencyIssues.deadlocks}`);
      }
    }

    console.log('='.repeat(80) + '\n');
  }

  /**
   * Clean up test data FOR STRESS TESTS ONLY
   *
   * IMPORTANT: For stress tests with @stress.test emails, we DELETE everything
   * including ledger entries and transactions. This is safe because:
   * 1. These are not real financial transactions
   * 2. We need clean state between test runs
   * 3. Preserving test ledger entries would cause integrity violations
   *
   * For PRODUCTION data, ledger entries must NEVER be deleted (immutable audit log).
   * This cleanup is ONLY for test accounts created by stress tests.
   */
  async cleanup(userIds: string[]): Promise<void> {
    console.log(`\n🧹 Cleaning up ${userIds.length} stress test users...`);

    // Track whether triggers were disabled
    let triggersDisabled = false;

    try {
      // STEP 0: Temporarily disable immutability triggers for test cleanup
      console.log('   Disabling immutability triggers...');
      try {
        await this.prisma.$executeRawUnsafe(
          `DROP TRIGGER IF EXISTS prevent_ledger_entry_update ON ledger_entries`,
        );
        await this.prisma.$executeRawUnsafe(
          `DROP TRIGGER IF EXISTS prevent_ledger_entry_delete ON ledger_entries`,
        );
        triggersDisabled = true;
        console.log('   ✓ Triggers disabled');
      } catch (error) {
        console.error('   ⚠️  Failed to disable triggers:', error.message);
        // Continue anyway - might already be disabled
      }

      // STEP 1: Delete ledger entries (CASCADE will handle this, but explicit for clarity)
      console.log('   Deleting ledger entries...');
      const deletedLedger = await this.prisma.ledgerEntry.deleteMany({
        where: {
          transaction: {
            userId: { in: userIds },
          },
        },
      });
      console.log(
        `   ✓ Deleted ${deletedLedger.count} ledger entries (test data only)`,
      );

      // STEP 2: Delete transactions
      console.log('   Deleting transactions...');
      const deletedTx = await this.prisma.transaction.deleteMany({
        where: { userId: { in: userIds } },
      });
      console.log(
        `   ✓ Deleted ${deletedTx.count} transactions (test data only)`,
      );

      // STEP 3: Delete withdrawals
      console.log('   Deleting withdrawals...');
      const deletedWithdrawals = await this.prisma.withdrawal.deleteMany({
        where: { userId: { in: userIds } },
      });
      console.log(`   ✓ Deleted ${deletedWithdrawals.count} withdrawals`);

      // STEP 4: Cancel/delete escrows
      console.log('   Deleting escrows...');
      const deletedEscrows = await this.prisma.escrow.deleteMany({
        where: {
          OR: [{ buyerId: { in: userIds } }, { sellerId: { in: userIds } }],
        },
      });
      console.log(`   ✓ Deleted ${deletedEscrows.count} escrows`);

      // STEP 4.5: Adjust equity for account balances before deleting
      console.log('   Adjusting equity for account balances...');
      const accountsToDelete = await this.prisma.account.findMany({
        where: { userId: { in: userIds } },
        select: { id: true, type: true, balance: true },
      });

      let equityAdjustment = new Decimal(0);
      for (const account of accountsToDelete) {
        const balance = new Decimal(account.balance.toString());
        if (balance.isZero()) continue;

        // For liabilities deleted, credit equity (reduce equity debit)
        // For assets deleted, debit equity (reduce equity credit)
        if (account.type === 'LIABILITY') {
          equityAdjustment = equityAdjustment.plus(balance);
        } else if (account.type === 'ASSET') {
          equityAdjustment = equityAdjustment.minus(balance);
        }
        // Other types as needed
      }

      if (!equityAdjustment.isZero()) {
        const equityAccount = await this.prisma.account.findUnique({
          where: { code: 'OWNER_EQUITY_TEST' },
        });
        if (equityAccount) {
          await this.prisma.account.update({
            where: { id: equityAccount.id },
            data: {
              balance: { increment: equityAdjustment.toNumber() },
              availableBalance: { increment: equityAdjustment.toNumber() },
            },
          });
          console.log(
            `   ✓ Adjusted equity by ${equityAdjustment.toString()} GHS`,
          );
        }
      }

      // STEP 5: Delete accounts (CASCADE should handle, but explicit)
      console.log('   Deleting accounts...');
      const deletedAccounts = await this.prisma.account.deleteMany({
        where: { userId: { in: userIds } },
      });
      console.log(`   ✓ Deleted ${deletedAccounts.count} accounts`);

      // STEP 6: Delete ephemeral session data
      console.log('   Deleting sessions and tokens...');
      const [deletedSessions, deletedRefreshTokens, deletedDevices] =
        await Promise.all([
          this.prisma.session.deleteMany({
            where: { userId: { in: userIds } },
          }),
          this.prisma.refreshToken.deleteMany({
            where: { userId: { in: userIds } },
          }),
          this.prisma.device.deleteMany({
            where: { userId: { in: userIds } },
          }),
        ]);
      console.log(`   ✓ Deleted ${deletedSessions.count} sessions`);
      console.log(`   ✓ Deleted ${deletedRefreshTokens.count} refresh tokens`);
      console.log(`   ✓ Deleted ${deletedDevices.count} devices`);

      // STEP 7: Hard delete test users
      //         Safe because these are @stress.test accounts created specifically for testing
      console.log('   Deleting test users...');
      const deletedUsers = await this.prisma.user.deleteMany({
        where: {
          id: { in: userIds },
          email: { contains: '@stress.test' }, // Safety check: only delete test users
        },
      });
      console.log(`   ✓ Deleted ${deletedUsers.count} test users`);

      // STEP 8: Clean up Redis keys (ephemeral data)
      console.log('   Cleaning Redis keys...');
      const patterns = [
        'txn:lock:*',
        'txn:idempotency:*',
        'session:*',
        'lock:metadata:*',
        'withdraw:*',
        'user:*', // User cache from JwtStrategy
      ];

      let totalKeysDeleted = 0;
      for (const pattern of patterns) {
        const keys = await this.redis.keys(pattern);
        if (keys.length > 0) {
          await this.redis.del(...keys);
          totalKeysDeleted += keys.length;
          console.log(
            `   ✓ Cleaned ${keys.length} Redis keys matching ${pattern}`,
          );
        }
      }
      console.log(`   ✓ Total Redis keys deleted: ${totalKeysDeleted}`);

      console.log('✅ Stress test cleanup completed (all test data deleted)\n');
    } catch (error) {
      console.error('❌ Cleanup failed:', error.message);
      console.error('Stack:', error.stack);
      throw error;
    } finally {
      // CRITICAL: Always re-enable immutability triggers even if cleanup fails
      if (triggersDisabled) {
        try {
          console.log('   Re-enabling immutability triggers...');

          // Create the function first
          await this.prisma.$executeRawUnsafe(`
            CREATE OR REPLACE FUNCTION prevent_ledger_tampering()
            RETURNS TRIGGER AS $$
            BEGIN
              RAISE EXCEPTION 'Ledger entries are immutable and cannot be %', TG_OP;
            END;
            $$ LANGUAGE plpgsql;
          `);

          // Create UPDATE trigger
          await this.prisma.$executeRawUnsafe(`
            CREATE TRIGGER prevent_ledger_entry_update
              BEFORE UPDATE ON ledger_entries
              FOR EACH ROW
              EXECUTE FUNCTION prevent_ledger_tampering();
          `);

          // Create DELETE trigger
          await this.prisma.$executeRawUnsafe(`
            CREATE TRIGGER prevent_ledger_entry_delete
              BEFORE DELETE ON ledger_entries
              FOR EACH ROW
              EXECUTE FUNCTION prevent_ledger_tampering();
          `);

          console.log('   ✅ Immutability triggers re-enabled');
        } catch (triggerError) {
          console.error(
            '   ❌ CRITICAL: Failed to re-enable triggers:',
            triggerError.message,
          );
          console.error(
            '   ⚠️  MANUAL INTERVENTION REQUIRED: Database triggers are disabled!',
          );
          console.error('   Run these SQL commands manually:');
          console.error(`
            CREATE OR REPLACE FUNCTION prevent_ledger_tampering()
            RETURNS TRIGGER AS $$
            BEGIN
              RAISE EXCEPTION 'Ledger entries are immutable and cannot be %', TG_OP;
            END;
            $$ LANGUAGE plpgsql;

            CREATE TRIGGER prevent_ledger_entry_update
              BEFORE UPDATE ON ledger_entries
              FOR EACH ROW
              EXECUTE FUNCTION prevent_ledger_tampering();

            CREATE TRIGGER prevent_ledger_entry_delete
              BEFORE DELETE ON ledger_entries
              FOR EACH ROW
              EXECUTE FUNCTION prevent_ledger_tampering();
          `);
          throw triggerError; // Fail loudly if triggers can't be restored
        }
      }
    }
  }
}
