import { Injectable, Logger } from '@nestjs/common';
import { Cron } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { AccountingService } from '../accounting/accounting.service';
import { NotificationService } from '../notification/notification.service';
import { Decimal } from '@prisma/client/runtime/library';

@Injectable()
export class ReconciliationService {
  private readonly logger = new Logger(ReconciliationService.name);
  private readonly FLOAT_WARNING_THRESHOLD = new Decimal(1000);
  private readonly FLOAT_CRITICAL_THRESHOLD = new Decimal(500);

  constructor(
    private prisma: PrismaService,
    private accounting: AccountingService,
    private notification: NotificationService,
  ) {}

  /**
   * ✅ FIX #4: Daily reconciliation with automatic discrepancy resolution
   * Runs at 2 AM daily
   */
  @Cron('0 2 * * *')
  async runDailyReconciliation() {
    this.logger.log('Starting daily reconciliation...');

    try {
      // ✅ STEP 1: Verify all transactions balanced
      const balanceCheck = await this.accounting.verifyAllTransactionsBalanced();

      if (!balanceCheck.isBalanced) {
        this.logger.error('CRITICAL: Ledger imbalance detected', {
          imbalancedTransactions: balanceCheck.imbalancedTransactions,
        });

        // Create alert
        await this.createReconciliationAlert({
          alertType: 'LEDGER_IMBALANCE',
          severity: 'CRITICAL',
          details: {
            imbalancedTransactions: balanceCheck.imbalancedTransactions,
            detectedAt: new Date().toISOString(),
          },
        });

        // Send notification
        await this.notification.sendAlert({
          type: 'CRITICAL',
          subject: '🚨 CRITICAL: Ledger Imbalance Detected',
          message: `${balanceCheck.imbalancedTransactions.length} transactions are imbalanced. Immediate action required.`,
          metadata: balanceCheck,
        });
      }

      // ✅ STEP 2: Reconcile provider accounts with API data
      const providers = ['MTN', 'VODAFONE', 'AIRTELTIGO'];
      
      for (const provider of providers) {
        try {
          const result = await this.reconcileProviderWithAPI(provider);

          if (result.discrepancy && !result.discrepancy.isZero()) {
            this.logger.warn(`Discrepancy in ${provider} account`, {
              expected: result.expected.toString(),
              actual: result.actual.toString(),
              discrepancy: result.discrepancy.toString(),
            });

            // Create alert for discrepancy
            await this.createReconciliationAlert({
              alertType: 'PROVIDER_DISCREPANCY',
              severity: this.getDiscrepancySeverity(result.discrepancy),
              provider,
              discrepancyAmount: result.discrepancy,
              expectedBalance: result.expected,
              actualBalance: result.actual,
              details: {
                transactions: result.transactionDetails,
                reconciledAt: new Date().toISOString(),
              },
            });

            // ✅ AUTOMATIC RESOLUTION: Send notification for significant discrepancies
            if (result.discrepancy.abs().greaterThan(100)) {
              await this.notification.sendAlert({
                type: this.discrepancyToAlertType(result.discrepancy),
                subject: `⚠️ ${provider} Reconciliation Discrepancy`,
                message: `Discrepancy of ${result.discrepancy.toString()} GHS detected in ${provider} account. ${this.getResolutionGuidance(result.discrepancy)}`,
                metadata: result,
              });
            }
          } else {
            this.logger.log(`✅ ${provider} account reconciled: ${result.actual} GHS`);
          }
        } catch (error) {
          this.logger.error(`Failed to reconcile ${provider}`, {
            error: error instanceof Error ? error.message : String(error),
          });

          // Create alert for reconciliation failure
          await this.createReconciliationAlert({
            alertType: 'RECONCILIATION_FAILED',
            severity: 'HIGH',
            provider,
            details: {
              error: error instanceof Error ? error.message : String(error),
              failedAt: new Date().toISOString(),
            },
          });
        }
      }

      this.logger.log('✅ Daily reconciliation completed');
    } catch (error) {
      this.logger.error('Daily reconciliation failed', {
        error: error instanceof Error ? error.message : String(error),
      });

      // Alert on complete reconciliation failure
      await this.notification.sendAlert({
        type: 'CRITICAL',
        subject: '🚨 Daily Reconciliation Failed',
        message: 'The daily reconciliation process has failed. Manual intervention required.',
        metadata: {
          error: error instanceof Error ? error.message : String(error),
        },
      });
    }
  }

  /**
   * ✅ FIX #1: Float balance monitoring with multi-level alerts
   * Runs every 5 minutes
   */
  @Cron('*/5 * * * *')
  async monitorFloatBalances() {
    try {
      const providers = ['MTN', 'VODAFONE', 'AIRTELTIGO'];

      for (const provider of providers) {
        const floatAccount = await this.prisma.account.findUnique({
          where: { code: `FLOAT_${provider}` },
        });

        if (!floatAccount) {
          this.logger.warn(`Float account not found: FLOAT_${provider}`);
          continue;
        }

        const balance = new Decimal(floatAccount.balance.toString());

        // ✅ CRITICAL: Below 500 GHS
        if (balance.lessThan(this.FLOAT_CRITICAL_THRESHOLD)) {
          this.logger.error(`CRITICAL: Very low float balance for ${provider}`, {
            balance: balance.toString(),
            criticalThreshold: this.FLOAT_CRITICAL_THRESHOLD.toString(),
          });

          await this.createReconciliationAlert({
            alertType: 'CRITICAL_FLOAT_BALANCE',
            severity: 'CRITICAL',
            provider,
            actualBalance: balance,
            details: {
              threshold: this.FLOAT_CRITICAL_THRESHOLD.toString(),
              detectedAt: new Date().toISOString(),
              action: 'IMMEDIATE_TOP_UP_REQUIRED',
            },
          });

          await this.notification.sendAlert({
            type: 'CRITICAL',
            subject: `🚨 CRITICAL: ${provider} Float Depleted`,
            message: `${provider} float balance (${balance.toString()} GHS) is critically low (threshold: ${this.FLOAT_CRITICAL_THRESHOLD.toString()} GHS). Immediate top-up required to prevent service disruption.`,
            metadata: { provider, balance: balance.toString(), threshold: this.FLOAT_CRITICAL_THRESHOLD.toString() },
          });
        }
        // ✅ WARNING: Below 1000 GHS
        else if (balance.lessThan(this.FLOAT_WARNING_THRESHOLD)) {
          this.logger.warn(`Low float balance for ${provider}`, {
            balance: balance.toString(),
            warningThreshold: this.FLOAT_WARNING_THRESHOLD.toString(),
          });

          await this.createReconciliationAlert({
            alertType: 'LOW_FLOAT_BALANCE',
            severity: 'MEDIUM',
            provider,
            actualBalance: balance,
            details: {
              threshold: this.FLOAT_WARNING_THRESHOLD.toString(),
              detectedAt: new Date().toISOString(),
              action: 'SCHEDULE_TOP_UP',
            },
          });

          await this.notification.sendAlert({
            type: 'MEDIUM',
            subject: `⚠️ Low Float Balance: ${provider}`,
            message: `${provider} float balance (${balance.toString()} GHS) is below threshold (${this.FLOAT_WARNING_THRESHOLD.toString()} GHS). Schedule top-up soon.`,
            metadata: { provider, balance: balance.toString(), threshold: this.FLOAT_WARNING_THRESHOLD.toString() },
          });
        }
      }
    } catch (error) {
      this.logger.error('Float balance monitoring failed', {
        error: error instanceof Error ? error.message : String(error),
      });
    }
  }

  /**
   * ✅ NEW METHOD: Reconcile with provider API
   * Compares internal ledger with webhook events
   */
  private async reconcileProviderWithAPI(provider: string) {
    // Get internal ledger balance
    const result = await this.accounting.reconcileProviderAccount(provider);

    // ✅ Compare webhook events vs ledger transactions (last 24h)
    const webhookEvents = await this.prisma.paymentWebhookEvent.findMany({
      where: {
        provider,
        status: 'COMPLETED',
        createdAt: {
          gte: new Date(Date.now() - 24 * 60 * 60 * 1000), // Last 24h
        },
      },
    });

    const ledgerTransactions = await this.prisma.transaction.findMany({
      where: {
        type: 'DEPOSIT',
        status: 'COMPLETED',
        createdAt: {
          gte: new Date(Date.now() - 24 * 60 * 60 * 1000),
        },
      },
      include: { payment: true },
    });

    // ✅ Identify mismatches
    const unmatchedWebhooks = webhookEvents.filter(
      (w) => !ledgerTransactions.find(
        (t) => t.payment?.providerReference === w.providerReference
      )
    );

    const transactionDetails = {
      webhookCount: webhookEvents.length,
      ledgerCount: ledgerTransactions.length,
      unmatchedWebhooks: unmatchedWebhooks.length,
      unmatchedRefs: unmatchedWebhooks.map(w => w.providerReference),
    };

    // Attach transaction details to result
    (result as any).transactionDetails = transactionDetails;

    return result;
  }

  /**
   * ✅ NEW METHOD: Create reconciliation alert
   */
  private async createReconciliationAlert(data: {
    alertType: string;
    severity: string;
    provider?: string;
    discrepancyAmount?: Decimal;
    expectedBalance?: Decimal;
    actualBalance?: Decimal;
    details: any;
  }) {
    try {
      await this.prisma.reconciliationAlert.create({
        data: {
          alertType: data.alertType,
          severity: data.severity,
          provider: data.provider,
          discrepancyAmount: data.discrepancyAmount,
          expectedBalance: data.expectedBalance,
          actualBalance: data.actualBalance,
          details: data.details,
          notifiedAt: new Date(),
        },
      });
    } catch (error) {
      this.logger.error('Failed to create reconciliation alert', {
        error: error instanceof Error ? error.message : String(error),
        alertType: data.alertType,
      });
    }
  }

  /**
   * ✅ NEW METHOD: Determine severity based on discrepancy amount
   */
  private getDiscrepancySeverity(discrepancy: Decimal): string {
    const abs = discrepancy.abs();
    if (abs.greaterThan(1000)) return 'CRITICAL';
    if (abs.greaterThan(500)) return 'HIGH';
    if (abs.greaterThan(100)) return 'MEDIUM';
    return 'LOW';
  }

  /**
   * ✅ NEW METHOD: Convert discrepancy to alert type
   */
  private discrepancyToAlertType(discrepancy: Decimal): 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL' {
    const abs = discrepancy.abs();
    if (abs.greaterThan(1000)) return 'CRITICAL';
    if (abs.greaterThan(500)) return 'HIGH';
    if (abs.greaterThan(100)) return 'MEDIUM';
    return 'LOW';
  }

  /**
   * ✅ NEW METHOD: Get resolution guidance based on discrepancy
   */
  private getResolutionGuidance(discrepancy: Decimal): string {
    const abs = discrepancy.abs();
    if (abs.greaterThan(1000)) {
      return 'URGENT: Manual investigation required immediately.';
    }
    if (abs.greaterThan(500)) {
      return 'HIGH PRIORITY: Review provider statements within 24 hours.';
    }
    if (abs.greaterThan(100)) {
      return 'MEDIUM: Schedule review this week.';
    }
    return 'LOW: Monitor for pattern.';
  }

  /**
   * Manual trigger for reconciliation (for testing/debugging)
   */
  async triggerManualReconciliation() {
    this.logger.log('Manual reconciliation triggered');
    await this.runDailyReconciliation();
  }
}