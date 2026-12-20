import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { NotificationService } from '../notification/notification.service';
import { Decimal } from '@prisma/client/runtime/library';

@Injectable()
export class ReconciliationCronService {
  private readonly logger = new Logger(ReconciliationCronService.name);

  constructor(
    private prisma: PrismaService,
    private notification: NotificationService,
  ) {}

  @Cron('0 1 * * *')
  async runDailyReconciliation() {
    this.logger.log('Starting daily reconciliation...');

    const today = new Date();
    today.setHours(0, 0, 0, 0);

    try {
      const userWallets = await this.prisma.account.aggregate({
        where: {
          type: 'ASSET',
          userId: { not: null },
        },
        _sum: { balance: true },
      });

      const escrowHolds = await this.prisma.account.aggregate({
        where: {
          type: 'LIABILITY',
          escrowId: { not: null },
        },
        _sum: { balance: true },
      });

      const platformRevenue = await this.prisma.account.aggregate({
        where: {
          type: 'REVENUE',
        },
        _sum: { balance: true },
      });

      const transactions = await this.prisma.transaction.groupBy({
        by: ['type'],
        where: {
          createdAt: {
            gte: today,
          },
        },
        _count: true,
        _sum: { amount: true },
      });

      const depositStats = transactions.find((t) => t.type === 'DEPOSIT');
      const withdrawalStats = transactions.find((t) => t.type === 'WITHDRAWAL');
      const escrowStats = transactions.find((t) => t.type === 'ESCROW_FUND');

      const totalAssets = userWallets._sum.balance || new Decimal(0);
      const totalLiabilities = escrowHolds._sum.balance || new Decimal(0);
      const totalRevenue = platformRevenue._sum.balance || new Decimal(0);

      const expectedBalance = totalLiabilities.plus(totalRevenue);
      const isBalanced = totalAssets.equals(expectedBalance);

      const discrepancies = isBalanced
        ? null
        : {
            assets: totalAssets.toNumber(),
            liabilities: totalLiabilities.toNumber(),
            revenue: totalRevenue.toNumber(),
            expected: expectedBalance.toNumber(),
            difference: totalAssets.minus(expectedBalance).toNumber(),
          };

      await this.prisma.dailyReconciliation.upsert({
        where: { date: today },
        update: {
          totalUserBalances: totalAssets.toNumber(),
          totalEscrowHolds: totalLiabilities.toNumber(),
          totalRevenue: totalRevenue.toNumber(),
          depositCount: depositStats?._count || 0,
          withdrawalCount: withdrawalStats?._count || 0,
          escrowCount: escrowStats?._count || 0,
          depositVolume: depositStats?._sum.amount?.toNumber() || 0,
          withdrawalVolume: withdrawalStats?._sum.amount?.toNumber() || 0,
          escrowVolume: escrowStats?._sum.amount?.toNumber() || 0,
          isBalanced,
          discrepancies: discrepancies || undefined,
          reconciledAt: new Date(),
        },
        create: {
          date: today,
          totalUserBalances: totalAssets.toNumber(),
          totalEscrowHolds: totalLiabilities.toNumber(),
          totalRevenue: totalRevenue.toNumber(),
          depositCount: depositStats?._count || 0,
          withdrawalCount: withdrawalStats?._count || 0,
          escrowCount: escrowStats?._count || 0,
          depositVolume: depositStats?._sum.amount?.toNumber() || 0,
          withdrawalVolume: withdrawalStats?._sum.amount?.toNumber() || 0,
          escrowVolume: escrowStats?._sum.amount?.toNumber() || 0,
          isBalanced,
          discrepancies: discrepancies || undefined,
          reconciledAt: new Date(),
        },
      });

      if (isBalanced) {
        this.logger.log('✅ Daily reconciliation passed - books balanced');
      } else {
        this.logger.error(
          '❌ Daily reconciliation FAILED - discrepancy detected',
          discrepancies,
        );

        // ✅ FIX: Send alert on reconciliation failure
        await this.sendReconciliationAlert(discrepancies);
      }
    } catch (error) {
      this.logger.error('Daily reconciliation failed', error);

      // ✅ FIX: Send alert on complete failure
      await this.notification.sendAlert({
        type: 'CRITICAL',
        subject: '🚨 Daily Reconciliation Process Failed',
        message: 'The daily reconciliation cron job has encountered an error and failed to complete.',
        metadata: {
          error: error.message,
          stack: error.stack,
          timestamp: new Date().toISOString(),
        },
      });

      throw error;
    }
  }

  /**
   * ✅ FIXED: Integrated notification service for alerts
   */
  private async sendReconciliationAlert(discrepancies: any) {
    // Create critical audit log
    await this.prisma.auditLog.create({
      data: {
        action: 'ADMIN_ACTION',
        entity: 'Reconciliation',
        entityId: 'daily',
        newValue: discrepancies,
      },
    });

    // ✅ FIX: Send email/Slack alert via notification service
    await this.notification.sendAlert({
      type: 'CRITICAL',
      subject: '🚨 CRITICAL: Accounting Discrepancy Detected',
      message: `Daily reconciliation has detected a discrepancy of ${discrepancies.difference} GHS. Manual review required immediately.`,
      metadata: discrepancies,
    });

    this.logger.error(
      '🚨 CRITICAL: Accounting discrepancy detected - manual review required',
    );
  }

  async triggerManualReconciliation() {
    this.logger.log('Manual reconciliation triggered');
    await this.runDailyReconciliation();
  }
}