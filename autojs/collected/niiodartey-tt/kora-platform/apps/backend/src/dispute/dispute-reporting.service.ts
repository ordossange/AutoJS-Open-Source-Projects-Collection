import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { ItemCategory, DisputeResolution, DisputeTier } from '@prisma/client';

/**
 * Dispute Reporting Service
 *
 * Daily and weekly dispute trend reports to spot high-risk
 * sellers, riders, or item categories.
 */

export interface DailyReport {
  date: Date;
  totalDisputes: number;
  autoResolved: number;
  escalated: number;
  buyerWins: number;
  sellerWins: number;
  splitResolutions: number;
  avgResolutionTimeHours: number;
  highRiskSellers: RiskProfile[];
  highRiskRiders: RiskProfile[];
  highRiskCategories: CategoryRisk[];
  fraudDetected: number;
  collusionDetected: number;
  totalAmountDisputed: number;
  totalRefunded: number;
}

export interface WeeklyReport extends DailyReport {
  weekNumber: number;
  trendVsPreviousWeek: {
    disputeChange: number;
    resolutionTimeChange: number;
    fraudChange: number;
  };
  topIssues: string[];
  recommendations: string[];
}

export interface RiskProfile {
  id: string;
  name: string;
  disputeCount: number;
  disputeRate: number;
  lossRate: number;
  fraudScore: number;
  riskLevel: 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL';
}

export interface CategoryRisk {
  category: ItemCategory;
  disputeCount: number;
  disputeRate: number;
  avgResolutionTime: number;
  commonIssues: string[];
  recommendedAction: string;
}

@Injectable()
export class DisputeReportingService {
  private readonly logger = new Logger(DisputeReportingService.name);

  constructor(private prisma: PrismaService) {}

  /**
   * Generate daily report - runs at midnight
   */
  @Cron(CronExpression.EVERY_DAY_AT_MIDNIGHT)
  async generateDailyReport(): Promise<DailyReport> {
    this.logger.log('Generating daily dispute report...');

    const today = new Date();
    today.setHours(0, 0, 0, 0);
    const tomorrow = new Date(today);
    tomorrow.setDate(tomorrow.getDate() + 1);

    const report = await this.generateReportForPeriod(today, tomorrow);

    // Store report
    await this.prisma.disputeReport.create({
      data: {
        type: 'DAILY',
        periodStart: today,
        periodEnd: tomorrow,
        data: report as any,
      },
    });

    // Check for alerts
    await this.checkAlerts(report);

    this.logger.log(`Daily report generated: ${report.totalDisputes} disputes`);
    return report;
  }

  /**
   * Generate weekly report - runs every Monday at 1 AM
   */
  @Cron('0 1 * * 1')
  async generateWeeklyReport(): Promise<WeeklyReport> {
    this.logger.log('Generating weekly dispute report...');

    const today = new Date();
    const weekStart = new Date(today);
    weekStart.setDate(today.getDate() - 7);
    weekStart.setHours(0, 0, 0, 0);

    const previousWeekStart = new Date(weekStart);
    previousWeekStart.setDate(previousWeekStart.getDate() - 7);

    const currentReport = await this.generateReportForPeriod(weekStart, today);
    const previousReport = await this.generateReportForPeriod(
      previousWeekStart,
      weekStart,
    );

    const weekNumber = this.getWeekNumber(today);

    const weeklyReport: WeeklyReport = {
      ...currentReport,
      weekNumber,
      trendVsPreviousWeek: {
        disputeChange: this.calculatePercentChange(
          previousReport.totalDisputes,
          currentReport.totalDisputes,
        ),
        resolutionTimeChange: this.calculatePercentChange(
          previousReport.avgResolutionTimeHours,
          currentReport.avgResolutionTimeHours,
        ),
        fraudChange: this.calculatePercentChange(
          previousReport.fraudDetected,
          currentReport.fraudDetected,
        ),
      },
      topIssues: await this.getTopIssues(weekStart, today),
      recommendations: this.generateRecommendations(currentReport),
    };

    // Store report
    await this.prisma.disputeReport.create({
      data: {
        type: 'WEEKLY',
        periodStart: weekStart,
        periodEnd: today,
        data: weeklyReport as any,
      },
    });

    this.logger.log(`Weekly report generated: Week ${weekNumber}`);
    return weeklyReport;
  }

  /**
   * Generate report for a specific period
   */
  async generateReportForPeriod(
    startDate: Date,
    endDate: Date,
  ): Promise<DailyReport> {
    const disputes = await this.prisma.advancedDispute.findMany({
      where: {
        createdAt: {
          gte: startDate,
          lt: endDate,
        },
      },
      include: {
        escrow: true,
      },
    });

    const totalDisputes = disputes.length;
    const autoResolved = disputes.filter(
      (d) => d.tier === DisputeTier.AUTO && d.resolvedAt,
    ).length;
    const escalated = disputes.filter(
      (d) => d.tier === DisputeTier.ESCALATED,
    ).length;
    const buyerWins = disputes.filter(
      (d) => d.resolution === DisputeResolution.BUYER_FULL_REFUND,
    ).length;
    const sellerWins = disputes.filter(
      (d) => d.resolution === DisputeResolution.SELLER_KEEPS_FUNDS,
    ).length;
    const splitResolutions = disputes.filter(
      (d) => d.resolution === DisputeResolution.SPLIT_FUNDS,
    ).length;

    // Calculate average resolution time
    const resolvedDisputes = disputes.filter((d) => d.resolvedAt);
    const avgResolutionTimeHours =
      resolvedDisputes.length > 0
        ? resolvedDisputes.reduce((sum, d) => {
            const resolutionTime =
              d.resolvedAt!.getTime() - d.createdAt.getTime();
            return sum + resolutionTime / (1000 * 60 * 60);
          }, 0) / resolvedDisputes.length
        : 0;

    // Count fraud and collusion
    const fraudDetected = disputes.filter((d) => {
      const evidence = d.sellerFraudEvidence as any;
      return evidence?.fraudScore > 0.7;
    }).length;

    const collusionDetected = disputes.filter((d) => {
      const evidence = d.riderCollusionEvidence as any;
      return evidence?.collusionScore > 0.8;
    }).length;

    // Calculate amounts
    const totalAmountDisputed = disputes.reduce(
      (sum, d) => sum + d.escrow.amount.toNumber(),
      0,
    );
    const totalRefunded = disputes
      .filter((d) => d.resolution === DisputeResolution.BUYER_FULL_REFUND)
      .reduce((sum, d) => sum + d.refundAmount.toNumber(), 0);

    // Get high-risk entities
    const highRiskSellers = await this.getHighRiskSellers(startDate, endDate);
    const highRiskRiders = await this.getHighRiskRiders(startDate, endDate);
    const highRiskCategories = await this.getHighRiskCategories(
      startDate,
      endDate,
    );

    return {
      date: startDate,
      totalDisputes,
      autoResolved,
      escalated,
      buyerWins,
      sellerWins,
      splitResolutions,
      avgResolutionTimeHours,
      highRiskSellers,
      highRiskRiders,
      highRiskCategories,
      fraudDetected,
      collusionDetected,
      totalAmountDisputed,
      totalRefunded,
    };
  }

  /**
   * Get high-risk sellers
   */
  private async getHighRiskSellers(
    startDate: Date,
    endDate: Date,
  ): Promise<RiskProfile[]> {
    const sellerDisputes = await this.prisma.advancedDispute.groupBy({
      by: ['respondent'],
      where: {
        createdAt: { gte: startDate, lt: endDate },
        raisedByRole: 'BUYER',
      },
      _count: true,
    });

    const profiles: RiskProfile[] = [];

    for (const seller of sellerDisputes.filter((s) => s._count >= 2)) {
      const user = await this.prisma.user.findUnique({
        where: { id: seller.respondent },
      });

      const totalEscrows = await this.prisma.escrow.count({
        where: {
          sellerId: seller.respondent,
          createdAt: { gte: startDate, lt: endDate },
        },
      });

      const lostDisputes = await this.prisma.advancedDispute.count({
        where: {
          respondent: seller.respondent,
          resolution: DisputeResolution.BUYER_FULL_REFUND,
          createdAt: { gte: startDate, lt: endDate },
        },
      });

      const disputeRate = totalEscrows > 0 ? seller._count / totalEscrows : 0;
      const lossRate = seller._count > 0 ? lostDisputes / seller._count : 0;

      const riskLevel = this.calculateRiskLevel(
        disputeRate,
        lossRate,
        seller._count,
      );

      if (riskLevel !== 'LOW') {
        profiles.push({
          id: seller.respondent,
          name: user ? `${user.firstName} ${user.lastName}` : 'Unknown',
          disputeCount: seller._count,
          disputeRate,
          lossRate,
          fraudScore: disputeRate * lossRate,
          riskLevel,
        });
      }
    }

    return profiles
      .sort((a, b) => b.disputeCount - a.disputeCount)
      .slice(0, 10);
  }

  /**
   * Get high-risk riders
   */
  private async getHighRiskRiders(
    startDate: Date,
    endDate: Date,
  ): Promise<RiskProfile[]> {
    const riderTracking = await this.prisma.riderFraudTracking.groupBy({
      by: ['riderId'],
      where: {
        createdAt: { gte: startDate, lt: endDate },
        disputeRaised: true,
      },
      _count: true,
    });

    const profiles: RiskProfile[] = [];

    for (const rider of riderTracking.filter((r) => r._count >= 2)) {
      const riderInfo = await this.prisma.rider.findUnique({
        where: { id: rider.riderId },
      });

      // Rider doesn't have direct user relation, fetch user separately
      const userInfo = riderInfo?.userId
        ? await this.prisma.user.findUnique({ where: { id: riderInfo.userId } })
        : null;

      const totalDeliveries = await this.prisma.riderFraudTracking.count({
        where: {
          riderId: rider.riderId,
          createdAt: { gte: startDate, lt: endDate },
        },
      });

      const disputeRate =
        totalDeliveries > 0 ? rider._count / totalDeliveries : 0;

      const riskLevel = this.calculateRiskLevel(
        disputeRate,
        disputeRate,
        rider._count,
      );

      if (riskLevel !== 'LOW') {
        profiles.push({
          id: rider.riderId,
          name: userInfo
            ? `${userInfo.firstName} ${userInfo.lastName}`
            : 'Unknown',
          disputeCount: rider._count,
          disputeRate,
          lossRate: disputeRate,
          fraudScore: disputeRate,
          riskLevel,
        });
      }
    }

    return profiles
      .sort((a, b) => b.disputeCount - a.disputeCount)
      .slice(0, 10);
  }

  /**
   * Get high-risk categories
   */
  private async getHighRiskCategories(
    startDate: Date,
    endDate: Date,
  ): Promise<CategoryRisk[]> {
    const disputes = await this.prisma.advancedDispute.findMany({
      where: {
        createdAt: { gte: startDate, lt: endDate },
      },
    });

    const categoryMap = new Map<ItemCategory, typeof disputes>();

    disputes.forEach((d) => {
      const evidence = d.verificationEvidence as any;
      const category = evidence?.itemCategory || ItemCategory.OTHER;
      if (!categoryMap.has(category)) {
        categoryMap.set(category, []);
      }
      categoryMap.get(category)!.push(d);
    });

    const categoryRisks: CategoryRisk[] = [];

    for (const [category, categoryDisputes] of categoryMap) {
      const totalEscrows = await this.prisma.itemVerification.count({
        where: {
          itemCategory: category,
          createdAt: { gte: startDate, lt: endDate },
        },
      });

      const disputeRate =
        totalEscrows > 0 ? categoryDisputes.length / totalEscrows : 0;

      const resolved = categoryDisputes.filter((d) => d.resolvedAt);
      const avgResolutionTime =
        resolved.length > 0
          ? resolved.reduce((sum, d) => {
              return (
                sum +
                (d.resolvedAt!.getTime() - d.createdAt.getTime()) /
                  (1000 * 60 * 60)
              );
            }, 0) / resolved.length
          : 0;

      categoryRisks.push({
        category,
        disputeCount: categoryDisputes.length,
        disputeRate,
        avgResolutionTime,
        commonIssues: this.getCommonIssues(categoryDisputes),
        recommendedAction: this.getRecommendedAction(category, disputeRate),
      });
    }

    return categoryRisks.sort((a, b) => b.disputeCount - a.disputeCount);
  }

  /**
   * Calculate risk level
   */
  private calculateRiskLevel(
    disputeRate: number,
    lossRate: number,
    count: number,
  ): 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL' {
    const score =
      disputeRate * 0.4 + lossRate * 0.4 + Math.min(count / 10, 1) * 0.2;

    if (score > 0.7) return 'CRITICAL';
    if (score > 0.5) return 'HIGH';
    if (score > 0.3) return 'MEDIUM';
    return 'LOW';
  }

  /**
   * Get common issues from disputes
   */
  private getCommonIssues(disputes: any[]): string[] {
    const issueCount: Record<string, number> = {};

    disputes.forEach((d) => {
      if (d.category) {
        issueCount[d.category] = (issueCount[d.category] || 0) + 1;
      }
    });

    return Object.entries(issueCount)
      .sort((a, b) => b[1] - a[1])
      .slice(0, 3)
      .map(([issue]) => issue);
  }

  /**
   * Get recommended action for category
   */
  private getRecommendedAction(
    category: ItemCategory,
    disputeRate: number,
  ): string {
    if (disputeRate > 0.3) {
      return `High dispute rate. Consider increasing verification thresholds for ${category}.`;
    }
    if (disputeRate > 0.15) {
      return `Moderate dispute rate. Monitor ${category} transactions closely.`;
    }
    return 'Normal dispute rate. No action needed.';
  }

  /**
   * Get top issues for period
   */
  private async getTopIssues(
    startDate: Date,
    endDate: Date,
  ): Promise<string[]> {
    const disputes = await this.prisma.advancedDispute.findMany({
      where: {
        createdAt: { gte: startDate, lt: endDate },
      },
      select: { category: true, reason: true },
    });

    const issueCount: Record<string, number> = {};
    disputes.forEach((d) => {
      const key = d.category || 'OTHER';
      issueCount[key] = (issueCount[key] || 0) + 1;
    });

    return Object.entries(issueCount)
      .sort((a, b) => b[1] - a[1])
      .slice(0, 5)
      .map(([issue, count]) => `${issue}: ${count} disputes`);
  }

  /**
   * Generate recommendations based on report
   */
  private generateRecommendations(report: DailyReport): string[] {
    const recommendations: string[] = [];

    if (report.escalated / report.totalDisputes > 0.3) {
      recommendations.push(
        'High escalation rate. Review AI decision thresholds.',
      );
    }

    if (report.avgResolutionTimeHours > 48) {
      recommendations.push(
        'Resolution time exceeds 48 hours. Consider adding more agents.',
      );
    }

    if (report.fraudDetected > report.totalDisputes * 0.1) {
      recommendations.push(
        'High fraud rate detected. Strengthen seller verification.',
      );
    }

    if (report.collusionDetected > 0) {
      recommendations.push(
        `${report.collusionDetected} collusion cases detected. Review rider assignment algorithm.`,
      );
    }

    if (report.highRiskSellers.length > 5) {
      recommendations.push(
        'Multiple high-risk sellers identified. Consider account reviews.',
      );
    }

    return recommendations;
  }

  /**
   * Check and create alerts
   */
  private async checkAlerts(report: DailyReport): Promise<void> {
    // Alert if fraud spike
    if (report.fraudDetected > 5) {
      await this.createAlert(
        'FRAUD_SPIKE',
        `${report.fraudDetected} fraud cases detected today`,
        'HIGH',
      );
    }

    // Alert if escalation rate high
    if (report.escalated > report.totalDisputes * 0.4) {
      await this.createAlert(
        'HIGH_ESCALATION',
        `${report.escalated}/${report.totalDisputes} disputes escalated`,
        'MEDIUM',
      );
    }

    // Alert for critical risk entities
    for (const seller of report.highRiskSellers.filter(
      (s) => s.riskLevel === 'CRITICAL',
    )) {
      await this.createAlert(
        'CRITICAL_SELLER',
        `Seller ${seller.id} flagged as critical risk`,
        'HIGH',
      );
    }
  }

  /**
   * Create alert record
   */
  private async createAlert(
    type: string,
    message: string,
    priority: string,
  ): Promise<void> {
    await this.prisma.disputeAlert.create({
      data: {
        type,
        message,
        priority,
        status: 'PENDING',
      },
    });

    this.logger.warn(`Alert created: [${type}] ${message}`);
  }

  /**
   * Get week number
   */
  private getWeekNumber(date: Date): number {
    const startOfYear = new Date(date.getFullYear(), 0, 1);
    const days = Math.floor(
      (date.getTime() - startOfYear.getTime()) / (24 * 60 * 60 * 1000),
    );
    return Math.ceil((days + startOfYear.getDay() + 1) / 7);
  }

  /**
   * Calculate percent change
   */
  private calculatePercentChange(previous: number, current: number): number {
    if (previous === 0) return current > 0 ? 100 : 0;
    return ((current - previous) / previous) * 100;
  }

  /**
   * Get historical reports
   */
  async getReports(type: 'DAILY' | 'WEEKLY', limit = 30): Promise<any[]> {
    return this.prisma.disputeReport.findMany({
      where: { type },
      orderBy: { periodStart: 'desc' },
      take: limit,
    });
  }

  /**
   * Get alerts
   */
  async getAlerts(status?: string): Promise<any[]> {
    return this.prisma.disputeAlert.findMany({
      where: status ? { status } : {},
      orderBy: { createdAt: 'desc' },
      take: 50,
    });
  }
}
