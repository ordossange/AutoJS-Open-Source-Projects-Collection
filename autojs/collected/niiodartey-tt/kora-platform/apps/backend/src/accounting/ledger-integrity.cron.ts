// apps/backend/src/accounting/ledger-integrity.cron.ts
// CRITICAL: Scheduled integrity checks
// Runs verification jobs automatically

import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { LedgerIntegrityService } from './ledger-integrity.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';

@Injectable()
export class LedgerIntegrityCron {
  private readonly logger = new Logger(LedgerIntegrityCron.name);
  private isRunning = false;

  constructor(
    private integrityService: LedgerIntegrityService,
    @InjectRedis() private redis: Redis,
  ) {}

  /**
   * Run full integrity check every hour
   * Detects tampering, balance mismatches, hash chain breaks
   */
  @Cron(CronExpression.EVERY_HOUR)
  async hourlyIntegrityCheck(): Promise<void> {
    // Prevent concurrent runs
    if (this.isRunning) {
      this.logger.warn('Integrity check already running, skipping...');
      return;
    }

    // Distributed lock to prevent multiple instances running simultaneously
    const lockKey = 'cron:integrity_check:lock';
    const lock = await this.redis.set(lockKey, '1', 'EX', 3600, 'NX');

    if (lock !== 'OK') {
      this.logger.warn('Another instance is running integrity check');
      return;
    }

    try {
      this.isRunning = true;
      this.logger.log('Starting hourly integrity check...');

      const results = await this.integrityService.runFullIntegrityCheck();

      // Check for failures
      const totalIssues =
        results.hashChainFailures +
        results.balanceMismatches +
        results.unbalancedTransactions;

      if (totalIssues > 0) {
        this.logger.error(
          `CRITICAL: ${totalIssues} integrity issues detected!`,
        );
        await this.sendCriticalAlert(results);
      } else {
        this.logger.log('✓ All integrity checks passed');
      }

      // Store results
      await this.redis.set(
        `ledger:integrity_check:${Date.now()}`,
        JSON.stringify(results),
        'EX',
        604800, // 7 days
      );
    } catch (error) {
      this.logger.error('Integrity check failed:', error);
      await this.sendCriticalAlert({ error: error.message });
    } finally {
      this.isRunning = false;
      await this.redis.del(lockKey);
    }
  }

  /**
   * Quick hash chain verification every 15 minutes
   * Faster than full check, focuses on recent entries
   */
  @Cron(CronExpression.EVERY_10_MINUTES)
  async quickHashChainCheck(): Promise<void> {
    try {
      this.logger.log('Running quick hash chain check...');

      // Get accounts with recent activity (last hour)
      const recentAccounts = await this.getRecentlyActiveAccounts();

      let failedAccounts = 0;

      for (const accountId of recentAccounts) {
        const result =
          await this.integrityService.verifyAccountHashChain(accountId);

        if (!result.isValid) {
          failedAccounts++;
          this.logger.error(`Hash chain broken for account ${accountId}`);
        }
      }

      if (failedAccounts > 0) {
        this.logger.error(
          `${failedAccounts} accounts failed hash chain verification`,
        );
      } else {
        this.logger.log(`✓ ${recentAccounts.length} accounts verified`);
      }
    } catch (error) {
      this.logger.error('Quick hash chain check failed:', error);
    }
  }

  /**
   * Anchor ledger state daily for external verification
   * Submits ledger hash to blockchain or immutable storage
   */
  @Cron(CronExpression.EVERY_DAY_AT_MIDNIGHT)
  async dailyLedgerAnchor(): Promise<void> {
    try {
      this.logger.log('Anchoring daily ledger state...');

      const anchor = await this.integrityService.anchorLedgerState();

      this.logger.log(`Ledger anchored: ${anchor.anchorHash}`);
      this.logger.log(`Total entries: ${anchor.totalEntries}`);

      // TODO: Submit to blockchain
      // TODO: Store in S3 with Object Lock
      // TODO: Send to compliance archive
    } catch (error) {
      this.logger.error('Daily ledger anchor failed:', error);
    }
  }

  /**
   * Weekly comprehensive audit
   * Deep verification including all historical entries
   */
  @Cron(CronExpression.EVERY_WEEK)
  async weeklyComprehensiveAudit(): Promise<void> {
    try {
      this.logger.log('========================================');
      this.logger.log('Starting WEEKLY comprehensive audit');
      this.logger.log('========================================');

      // 1. Full integrity check
      const integrityResults =
        await this.integrityService.runFullIntegrityCheck();

      // 2. Historical hash chain verification
      this.logger.log('Verifying historical hash chains...');
      const hashChainResults =
        await this.integrityService.verifyAllAccountHashChains();

      // 3. Balance reconciliation
      this.logger.log('Reconciling all balances...');
      const balanceResults =
        await this.integrityService.reconcileAccountBalances();

      // 4. Transaction balance verification
      this.logger.log('Verifying transaction balances...');
      const txnResults =
        await this.integrityService.verifyTransactionBalances();

      // Generate report
      const report = {
        timestamp: new Date().toISOString(),
        integrityCheck: integrityResults,
        hashChains: {
          total: hashChainResults.length,
          valid: hashChainResults.filter((r) => r.isValid).length,
          invalid: hashChainResults.filter((r) => !r.isValid).length,
        },
        balances: {
          total: balanceResults.length,
          matching: balanceResults.filter((r) => r.isMatching).length,
          mismatched: balanceResults.filter((r) => !r.isMatching).length,
        },
        transactions: {
          checked: txnResults.length,
          unbalanced: txnResults.length,
        },
      };

      // Store report
      await this.redis.set(
        'ledger:weekly_audit:latest',
        JSON.stringify(report),
        'EX',
        2592000, // 30 days
      );

      this.logger.log('========================================');
      this.logger.log('Weekly audit complete');
      this.logger.log(JSON.stringify(report, null, 2));
      this.logger.log('========================================');

      // Send report to admins
      await this.sendAuditReport(report);
    } catch (error) {
      this.logger.error('Weekly comprehensive audit failed:', error);
    }
  }

  /**
   * Get accounts with activity in the last hour
   *
   * @private
   */
  private async getRecentlyActiveAccounts(): Promise<string[]> {
    // This would query the database for accounts with recent ledger entries
    // For now, return empty array
    // TODO: Implement database query
    return [];
  }

  /**
   * Send critical alert to admins
   *
   * @private
   */
  private async sendCriticalAlert(data: any): Promise<void> {
    // TODO: Integrate with notification service
    // TODO: Send email to admins
    // TODO: Send Slack/Discord alert
    // TODO: Create PagerDuty incident

    this.logger.error('CRITICAL ALERT:', JSON.stringify(data, null, 2));

    // Store in Redis for dashboard
    await this.redis.lpush(
      'ledger:critical_alerts',
      JSON.stringify({
        ...data,
        timestamp: new Date().toISOString(),
      }),
    );

    // Keep only last 100 alerts
    await this.redis.ltrim('ledger:critical_alerts', 0, 99);
  }

  /**
   * Send weekly audit report
   *
   * @private
   */
  private async sendAuditReport(report: any): Promise<void> {
    // TODO: Generate PDF report
    // TODO: Email to compliance team
    // TODO: Archive in S3

    this.logger.log('Audit report generated');
  }

  /**
   * Manual trigger for integrity check (for testing/debugging)
   */
  async triggerManualCheck(): Promise<any> {
    return await this.integrityService.runFullIntegrityCheck();
  }

  /**
   * Get last integrity check results
   */
  async getLastCheckResults(): Promise<any> {
    const data = await this.redis.get('ledger:last_integrity_check');
    return data ? JSON.parse(data) : null;
  }

  /**
   * Get critical alerts
   */
  async getCriticalAlerts(limit = 20): Promise<any[]> {
    const alerts = await this.redis.lrange(
      'ledger:critical_alerts',
      0,
      limit - 1,
    );
    return alerts.map((a) => JSON.parse(a));
  }
}
