// apps/backend/src/accounting/ledger-integrity.service.ts
// CRITICAL: Tamper detection and chain verification
// Must run verification checks regularly via cron job

import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import * as crypto from 'crypto';
import { Prisma } from '@prisma/client';

export interface ChainVerificationResult {
  accountId: string;
  isValid: boolean;
  totalEntries: number;
  brokenAt?: number;
  brokenHash?: string;
  errorMessage?: string;
}

export interface BalanceReconciliation {
  accountId: string;
  computedBalance: string;
  storedBalance: string;
  isMatching: boolean;
  discrepancy?: string;
}

export interface TransactionBalance {
  transactionId: string;
  reference: string;
  totalDebits: string;
  totalCredits: string;
  isBalanced: boolean;
  discrepancy?: string;
}

export interface TamperAlert {
  severity: 'CRITICAL' | 'HIGH' | 'MEDIUM' | 'LOW';
  type:
    | 'HASH_CHAIN_BROKEN'
    | 'BALANCE_MISMATCH'
    | 'UNBALANCED_TRANSACTION'
    | 'DELETED_ENTRY'
    | 'MODIFIED_ENTRY';
  accountId?: string;
  transactionId?: string;
  details: string;
  detectedAt: Date;
}

@Injectable()
export class LedgerIntegrityService {
  private readonly logger = new Logger(LedgerIntegrityService.name);
  private readonly ANCHOR_INTERVAL_HOURS = 24; // How often to anchor hashes externally

  constructor(
    private prisma: PrismaService,
    @InjectRedis() private redis: Redis,
  ) {}

  /**
   * CRITICAL: Verify hash chain for an account
   * Validates that each entry's hash correctly references the previous entry
   *
   * @param accountId Account to verify
   * @returns Verification result with break point if tampered
   */
  async verifyAccountHashChain(
    accountId: string,
  ): Promise<ChainVerificationResult> {
    try {
      // Get all entries for account in chronological order
      const entries = await this.prisma.ledgerEntry.findMany({
        where: { accountId },
        orderBy: [{ createdAt: 'asc' }, { id: 'asc' }],
        select: {
          id: true,
          transactionId: true,
          entryType: true,
          amount: true,
          balanceAfter: true,
          hash: true,
          createdAt: true,
        },
      });

      if (entries.length === 0) {
        return {
          accountId,
          isValid: true,
          totalEntries: 0,
        };
      }

      let previousHash: string | null = null;

      for (let i = 0; i < entries.length; i++) {
        const entry = entries[i];

        // Compute what the hash should be
        // Note: Use toFixed(2) to match PostgreSQL numeric(18,2)::text format
        const expectedHash = this.computeEntryHash(
          entry.transactionId,
          accountId,
          entry.entryType,
          entry.amount.toFixed(2),
          entry.balanceAfter.toFixed(2),
          previousHash,
        );

        // Compare with stored hash
        if (entry.hash !== expectedHash) {
          this.logger.error(
            `Hash chain broken at entry ${i + 1} for account ${accountId}`,
          );

          return {
            accountId,
            isValid: false,
            totalEntries: entries.length,
            brokenAt: i + 1,
            brokenHash: entry.hash || undefined,
            errorMessage: `Expected hash ${expectedHash} but got ${entry.hash}`,
          };
        }

        previousHash = entry.hash;
      }

      return {
        accountId,
        isValid: true,
        totalEntries: entries.length,
      };
    } catch (error) {
      this.logger.error(
        `Error verifying hash chain for account ${accountId}:`,
        error,
      );
      throw error;
    }
  }

  /**
   * Verify hash chains for ALL accounts
   * Use this in scheduled jobs to detect tampering
   *
   * @returns Array of verification results, failed chains trigger alerts
   */
  async verifyAllAccountHashChains(): Promise<ChainVerificationResult[]> {
    this.logger.log('Starting full ledger verification...');

    // Get all unique account IDs
    const accounts = await this.prisma.account.findMany({
      select: { id: true },
    });

    const results: ChainVerificationResult[] = [];
    const failedAccounts: string[] = [];

    for (const account of accounts) {
      const result = await this.verifyAccountHashChain(account.id);
      results.push(result);

      if (!result.isValid) {
        failedAccounts.push(account.id);

        // Create tamper alert
        await this.createTamperAlert({
          severity: 'CRITICAL',
          type: 'HASH_CHAIN_BROKEN',
          accountId: account.id,
          details: result.errorMessage || 'Hash chain verification failed',
          detectedAt: new Date(),
        });
      }
    }

    if (failedAccounts.length > 0) {
      this.logger.error(
        `TAMPERING DETECTED! Failed accounts: ${failedAccounts.join(', ')}`,
      );
      // TODO: Send urgent notifications to admins
    } else {
      this.logger.log(`All ${accounts.length} accounts verified successfully`);
    }

    return results;
  }

  /**
   * CRITICAL: Reconcile account balances
   * Ensures stored balance matches the most recent ledger entry's balanceAfter
   *
   * Note: We use balanceAfter from the last entry because it represents the
   * cumulative balance including initial balance and all transactions.
   * Summing entry amounts from zero would miss initial account balances.
   *
   * @param accountId Optional specific account, otherwise checks all
   */
  async reconcileAccountBalances(
    accountId?: string,
  ): Promise<BalanceReconciliation[]> {
    const whereClause = accountId ? { id: accountId } : {};

    const accounts = await this.prisma.account.findMany({
      where: whereClause,
      select: {
        id: true,
        code: true,
        name: true,
        balance: true,
        debitEntries: {
          select: {
            balanceAfter: true,
            createdAt: true,
            id: true,
          },
          orderBy: [{ createdAt: 'desc' }, { id: 'desc' }],
          take: 1, // Get only the most recent entry
        },
      },
    });

    const results: BalanceReconciliation[] = [];

    for (const account of accounts) {
      // Get computed balance from the most recent ledger entry's balanceAfter
      // This represents the cumulative balance including initial balance and all transactions
      let computedBalance: number;

      if (account.debitEntries.length > 0) {
        // Use the most recent entry's balanceAfter as the computed balance
        computedBalance = Number(account.debitEntries[0].balanceAfter);
      } else {
        // No ledger entries yet - balance should be 0 (or initial balance if set)
        // This is acceptable for new accounts
        computedBalance = 0;
      }

      const storedBalance = Number(account.balance);
      const isMatching = Math.abs(computedBalance - storedBalance) < 0.01; // Allow 1 cent tolerance

      if (!isMatching) {
        this.logger.error(
          `Balance mismatch for account ${account.code} (${account.name}):`,
        );
        this.logger.error(`  ID: ${account.id}`);
        this.logger.error(
          `  Computed (from last ledger entry): ${computedBalance.toFixed(2)}`,
        );
        this.logger.error(
          `  Stored (in account table): ${storedBalance.toFixed(2)}`,
        );
        this.logger.error(
          `  Discrepancy: ${(computedBalance - storedBalance).toFixed(2)}`,
        );
        this.logger.error(
          `  Has ledger entries: ${account.debitEntries.length > 0 ? 'Yes' : 'No'}`,
        );

        await this.createTamperAlert({
          severity: 'CRITICAL',
          type: 'BALANCE_MISMATCH',
          accountId: account.id,
          details: `Computed balance ${computedBalance} does not match stored balance ${storedBalance}`,
          detectedAt: new Date(),
        });
      }

      results.push({
        accountId: account.id,
        computedBalance: computedBalance.toFixed(2),
        storedBalance: storedBalance.toFixed(2),
        isMatching,
        discrepancy: isMatching
          ? undefined
          : (computedBalance - storedBalance).toFixed(2),
      });
    }

    return results;
  }

  /**
   * Verify all transactions are balanced (debits = credits)
   *
   * @returns Array of unbalanced transactions
   */
  async verifyTransactionBalances(): Promise<TransactionBalance[]> {
    const unbalanced: TransactionBalance[] = [];

    // Get all completed transactions
    const transactions = await this.prisma.transaction.findMany({
      where: {
        status: 'COMPLETED',
      },
      select: {
        id: true,
        reference: true,
        entries: {
          select: {
            entryType: true,
            amount: true,
          },
        },
      },
    });

    for (const txn of transactions) {
      let totalDebits = 0;
      let totalCredits = 0;

      for (const entry of txn.entries) {
        if (entry.entryType === 'DEBIT') {
          totalDebits += Number(entry.amount);
        } else {
          totalCredits += Number(entry.amount);
        }
      }

      const isBalanced = Math.abs(totalDebits - totalCredits) < 0.01;

      if (!isBalanced) {
        this.logger.error(
          `Unbalanced transaction ${txn.reference}: debits=${totalDebits}, credits=${totalCredits}`,
        );

        unbalanced.push({
          transactionId: txn.id,
          reference: txn.reference,
          totalDebits: totalDebits.toFixed(2),
          totalCredits: totalCredits.toFixed(2),
          isBalanced: false,
          discrepancy: (totalDebits - totalCredits).toFixed(2),
        });

        await this.createTamperAlert({
          severity: 'CRITICAL',
          type: 'UNBALANCED_TRANSACTION',
          transactionId: txn.id,
          details: `Transaction ${txn.reference} is unbalanced: debits=${totalDebits}, credits=${totalCredits}`,
          detectedAt: new Date(),
        });
      }
    }

    return unbalanced;
  }

  /**
   * CRITICAL: Run full integrity check
   * Should be scheduled via cron job
   *
   * @returns Summary of all checks
   */
  async runFullIntegrityCheck(): Promise<{
    hashChainsVerified: number;
    hashChainFailures: number;
    balancesReconciled: number;
    balanceMismatches: number;
    transactionsChecked: number;
    unbalancedTransactions: number;
    alerts: TamperAlert[];
  }> {
    this.logger.log('========================================');
    this.logger.log('Starting FULL ledger integrity check...');
    this.logger.log('========================================');

    const startTime = Date.now();
    const alerts: TamperAlert[] = [];

    // 1. Verify all hash chains
    this.logger.log('Step 1: Verifying hash chains...');
    const hashChainResults = await this.verifyAllAccountHashChains();
    const hashChainFailures = hashChainResults.filter((r) => !r.isValid);

    // 2. Reconcile balances
    this.logger.log('Step 2: Reconciling balances...');
    const balanceResults = await this.reconcileAccountBalances();
    const balanceMismatches = balanceResults.filter((r) => !r.isMatching);

    // 3. Verify transaction balances
    this.logger.log('Step 3: Verifying transaction balances...');
    const unbalancedTxns = await this.verifyTransactionBalances();

    const duration = Date.now() - startTime;

    const summary = {
      hashChainsVerified: hashChainResults.length,
      hashChainFailures: hashChainFailures.length,
      balancesReconciled: balanceResults.length,
      balanceMismatches: balanceMismatches.length,
      transactionsChecked: hashChainResults.length, // Approximate
      unbalancedTransactions: unbalancedTxns.length,
      alerts,
    };

    this.logger.log('========================================');
    this.logger.log('Integrity check complete');
    this.logger.log(`Duration: ${duration}ms`);
    this.logger.log(`Hash chains verified: ${summary.hashChainsVerified}`);
    this.logger.log(`Hash chain failures: ${summary.hashChainFailures}`);
    this.logger.log(`Balances reconciled: ${summary.balancesReconciled}`);
    this.logger.log(`Balance mismatches: ${summary.balanceMismatches}`);
    this.logger.log(
      `Unbalanced transactions: ${summary.unbalancedTransactions}`,
    );
    this.logger.log('========================================');

    // Store results in Redis for monitoring dashboard
    await this.redis.set(
      'ledger:last_integrity_check',
      JSON.stringify({
        ...summary,
        timestamp: new Date().toISOString(),
      }),
      'EX',
      86400, // 24 hours
    );

    return summary;
  }

  /**
   * Compute hash for a ledger entry
   * Must match database function logic exactly
   *
   * @private
   */
  private computeEntryHash(
    transactionId: string,
    accountId: string,
    entryType: string,
    amount: string,
    balanceAfter: string,
    previousHash: string | null,
  ): string {
    const data = [
      transactionId,
      accountId,
      entryType,
      amount,
      balanceAfter,
      previousHash || 'genesis',
    ].join('|');

    return crypto.createHash('sha256').update(data).digest('hex');
  }

  /**
   * Create tamper alert and store in database + Redis
   *
   * @private
   */
  private async createTamperAlert(alert: TamperAlert): Promise<void> {
    // Store in Redis for real-time monitoring
    const alertKey = `ledger:alert:${Date.now()}`;
    await this.redis.setex(alertKey, 86400, JSON.stringify(alert));

    // Increment alert counter
    await this.redis.incr('ledger:alert_count');

    // TODO: Store in database audit_logs table
    // TODO: Send notifications to admins
    // TODO: Trigger incident response workflow

    this.logger.error(
      `TAMPER ALERT [${alert.severity}]: ${alert.type} - ${alert.details}`,
    );
  }

  /**
   * Anchor current ledger state to external system
   * For enterprise trust, periodically record hash of entire ledger
   *
   * @returns Anchor hash and timestamp
   */
  async anchorLedgerState(): Promise<{
    anchorHash: string;
    timestamp: Date;
    totalEntries: number;
  }> {
    this.logger.log('Anchoring ledger state...');

    // Get latest entry from each account
    const accounts = await this.prisma.account.findMany({
      select: {
        id: true,
        debitEntries: {
          orderBy: { createdAt: 'desc' },
          take: 1,
          select: { hash: true },
        },
      },
    });

    // Combine all latest hashes
    const combinedData = accounts
      .map((acc) => acc.debitEntries[0]?.hash || '')
      .filter(Boolean)
      .join('|');

    const anchorHash = crypto
      .createHash('sha256')
      .update(combinedData)
      .digest('hex');
    const timestamp = new Date();

    // Store anchor in Redis
    await this.redis.zadd(
      'ledger:anchors',
      timestamp.getTime(),
      JSON.stringify({ anchorHash, timestamp }),
    );

    // TODO: Submit anchorHash to external blockchain or DLT
    // TODO: Store in immutable storage (S3 + Object Lock)

    this.logger.log(`Ledger state anchored: ${anchorHash}`);

    return {
      anchorHash,
      timestamp,
      totalEntries: accounts.length,
    };
  }

  /**
   * Get integrity check history
   *
   * @param limit Number of recent checks to retrieve
   */
  async getIntegrityCheckHistory(limit = 10): Promise<any[]> {
    const keys = await this.redis.keys('ledger:integrity_check:*');
    const history = [];

    for (const key of keys.slice(0, limit)) {
      const data = await this.redis.get(key);
      if (data) {
        history.push(JSON.parse(data));
      }
    }

    return history.sort(
      (a, b) =>
        new Date(b.timestamp).getTime() - new Date(a.timestamp).getTime(),
    );
  }

  /**
   * Get recent tamper alerts
   *
   * @param limit Number of alerts to retrieve
   */
  async getRecentAlerts(limit = 50): Promise<TamperAlert[]> {
    const keys = await this.redis.keys('ledger:alert:*');
    const alerts: TamperAlert[] = [];

    for (const key of keys.slice(0, limit)) {
      const data = await this.redis.get(key);
      if (data) {
        alerts.push(JSON.parse(data));
      }
    }

    return alerts.sort(
      (a, b) => b.detectedAt.getTime() - a.detectedAt.getTime(),
    );
  }
}
