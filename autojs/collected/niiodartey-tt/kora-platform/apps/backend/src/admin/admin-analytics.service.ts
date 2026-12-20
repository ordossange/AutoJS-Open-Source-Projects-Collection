// apps/backend/src/admin/admin-analytics.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';

@Injectable()
export class AdminAnalyticsService {
  constructor(private prisma: PrismaService) {}

  async getAnalyticsOverview(params: {
    startDate?: string;
    endDate?: string;
  }) {
    const { startDate, endDate } = params;
    const start = startDate ? new Date(startDate) : new Date(Date.now() - 30 * 24 * 60 * 60 * 1000);
    const end = endDate ? new Date(endDate) : new Date();

    const [
      transactionStats,
      escrowStats,
      disputeStats,
      userStats,
      revenueStats,
    ] = await Promise.all([
      this.getTransactionStats(start, end),
      this.getEscrowStats(start, end),
      this.getDisputeStats(start, end),
      this.getUserStats(start, end),
      this.getRevenueStats(start, end),
    ]);

    return {
      period: {
        start: start.toISOString(),
        end: end.toISOString(),
      },
      transactions: transactionStats,
      escrows: escrowStats,
      disputes: disputeStats,
      users: userStats,
      revenue: revenueStats,
    };
  }

  private async getTransactionStats(start: Date, end: Date) {
    const [total, byType, byStatus, volume] = await Promise.all([
      this.prisma.transaction.count({
        where: { createdAt: { gte: start, lte: end } },
      }),
      this.prisma.transaction.groupBy({
        by: ['type'],
        where: { createdAt: { gte: start, lte: end } },
        _count: true,
        _sum: { amount: true },
      }),
      this.prisma.transaction.groupBy({
        by: ['status'],
        where: { createdAt: { gte: start, lte: end } },
        _count: true,
      }),
      this.prisma.transaction.aggregate({
        where: {
          createdAt: { gte: start, lte: end },
          status: 'COMPLETED',
        },
        _sum: { amount: true, fee: true },
      }),
    ]);

    const successRate = byStatus.find(s => s.status === 'COMPLETED')?._count || 0;
    const failedRate = byStatus.find(s => s.status === 'FAILED')?._count || 0;

    return {
      total,
      byType: byType.map(t => ({
        type: t.type,
        count: t._count,
        volume: t._sum.amount?.toString() || '0',
      })),
      byStatus: byStatus.map(s => ({
        status: s.status,
        count: s._count,
      })),
      successRate: total > 0 ? ((successRate / total) * 100).toFixed(2) : '0',
      failureRate: total > 0 ? ((failedRate / total) * 100).toFixed(2) : '0',
      totalVolume: volume._sum.amount?.toString() || '0',
      totalFees: volume._sum.fee?.toString() || '0',
    };
  }

  private async getEscrowStats(start: Date, end: Date) {
    const [total, byStatus, avgAmount, completionRate, fundingRate] = await Promise.all([
      this.prisma.escrow.count({
        where: { createdAt: { gte: start, lte: end } },
      }),
      this.prisma.escrow.groupBy({
        by: ['status'],
        where: { createdAt: { gte: start, lte: end } },
        _count: true,
        _sum: { amount: true, fee: true },
      }),
      this.prisma.escrow.aggregate({
        where: { createdAt: { gte: start, lte: end } },
        _avg: { amount: true },
      }),
      this.prisma.escrow.count({
        where: {
          createdAt: { gte: start, lte: end },
          status: 'COMPLETED',
        },
      }),
      this.prisma.escrow.count({
        where: {
          createdAt: { gte: start, lte: end },
          status: { in: ['FUNDED', 'GOODS_SHIPPED', 'GOODS_DELIVERED', 'COMPLETED'] },
        },
      }),
    ]);

    return {
      total,
      byStatus: byStatus.map(s => ({
        status: s.status,
        count: s._count,
        volume: s._sum.amount?.toString() || '0',
        fees: s._sum.fee?.toString() || '0',
      })),
      avgAmount: avgAmount._avg.amount?.toString() || '0',
      completionRate: total > 0 ? ((completionRate / total) * 100).toFixed(2) : '0',
      fundingRate: total > 0 ? ((fundingRate / total) * 100).toFixed(2) : '0',
    };
  }

  private async getDisputeStats(start: Date, end: Date) {
    const [total, byStatus, resolved, avgResolutionTime] = await Promise.all([
      this.prisma.dispute.count({
        where: { createdAt: { gte: start, lte: end } },
      }),
      this.prisma.dispute.groupBy({
        by: ['status'],
        where: { createdAt: { gte: start, lte: end } },
        _count: true,
      }),
      this.prisma.dispute.count({
        where: {
          createdAt: { gte: start, lte: end },
          status: { in: ['RESOLVED_BUYER', 'RESOLVED_SELLER', 'RESOLVED_SPLIT'] },
        },
      }),
      this.calculateAvgResolutionTime(start, end),
    ]);

    const disputeRate = await this.prisma.escrow.count({
      where: { createdAt: { gte: start, lte: end } },
    });

    return {
      total,
      byStatus: byStatus.map(s => ({
        status: s.status,
        count: s._count,
      })),
      resolved,
      resolutionRate: total > 0 ? ((resolved / total) * 100).toFixed(2) : '0',
      disputeRate: disputeRate > 0 ? ((total / disputeRate) * 100).toFixed(2) : '0',
      avgResolutionTime,
    };
  }

  private async calculateAvgResolutionTime(start: Date, end: Date): Promise<string> {
    const resolved = await this.prisma.dispute.findMany({
      where: {
        createdAt: { gte: start, lte: end },
        resolvedAt: { not: null },
        status: { in: ['RESOLVED_BUYER', 'RESOLVED_SELLER', 'RESOLVED_SPLIT'] },
      },
      select: { openedAt: true, resolvedAt: true },
    });

    if (resolved.length === 0) return '0h';

    const totalTime = resolved.reduce((sum, d) => {
      const diff = d.resolvedAt!.getTime() - d.openedAt.getTime();
      return sum + diff;
    }, 0);

    const avgMs = totalTime / resolved.length;
    const avgHours = Math.round(avgMs / (1000 * 60 * 60));

    return `${avgHours}h`;
  }

  private async getUserStats(start: Date, end: Date) {
    const [total, active, byStatus, byKycStatus] = await Promise.all([
      this.prisma.user.count({
        where: { createdAt: { gte: start, lte: end } },
      }),
      this.prisma.user.count({
        where: {
          createdAt: { gte: start, lte: end },
          lastLoginAt: { gte: new Date(Date.now() - 7 * 24 * 60 * 60 * 1000) },
        },
      }),
      this.prisma.user.groupBy({
        by: ['status'],
        where: { createdAt: { gte: start, lte: end } },
        _count: true,
      }),
      this.prisma.user.groupBy({
        by: ['kycStatus'],
        where: { createdAt: { gte: start, lte: end } },
        _count: true,
      }),
    ]);

    return {
      total,
      active,
      byStatus: byStatus.map(s => ({
        status: s.status,
        count: s._count,
      })),
      byKycStatus: byKycStatus.map(s => ({
        status: s.kycStatus,
        count: s._count,
      })),
    };
  }

  private async getRevenueStats(start: Date, end: Date) {
    const [feeRevenue, escrowVolume, withdrawalVolume, avgTransactionValue] = await Promise.all([
      this.prisma.transaction.aggregate({
        where: {
          createdAt: { gte: start, lte: end },
          type: 'FEE_CHARGE',
          status: 'COMPLETED',
        },
        _sum: { amount: true },
      }),
      this.prisma.escrow.aggregate({
        where: {
          createdAt: { gte: start, lte: end },
          status: { in: ['FUNDED', 'COMPLETED'] },
        },
        _sum: { amount: true, fee: true },
      }),
      this.prisma.withdrawal.aggregate({
        where: {
          createdAt: { gte: start, lte: end },
          status: 'COMPLETED',
        },
        _sum: { amount: true, fee: true },
      }),
      this.prisma.transaction.aggregate({
        where: {
          createdAt: { gte: start, lte: end },
          status: 'COMPLETED',
        },
        _avg: { amount: true },
      }),
    ]);

    return {
      totalFeeRevenue: feeRevenue._sum.amount?.toString() || '0',
      escrowVolume: escrowVolume._sum.amount?.toString() || '0',
      escrowFees: escrowVolume._sum.fee?.toString() || '0',
      withdrawalVolume: withdrawalVolume._sum.amount?.toString() || '0',
      withdrawalFees: withdrawalVolume._sum.fee?.toString() || '0',
      avgTransactionValue: avgTransactionValue._avg.amount?.toString() || '0',
    };
  }

  async getRevenueChartData(params: { days?: number }) {
    const { days = 30 } = params;
    const startDate = new Date();
    startDate.setDate(startDate.getDate() - days);

    const transactions = await this.prisma.transaction.findMany({
      where: {
        type: 'FEE_CHARGE',
        status: 'COMPLETED',
        createdAt: { gte: startDate },
      },
      select: { amount: true, createdAt: true },
      orderBy: { createdAt: 'asc' },
    });

    const revenueByDate: Record<string, number> = {};
    transactions.forEach(tx => {
      const date = tx.createdAt.toISOString().split('T')[0];
      revenueByDate[date] = (revenueByDate[date] || 0) + Number(tx.amount);
    });

    return Object.entries(revenueByDate).map(([date, revenue]) => ({
      date,
      revenue: revenue.toFixed(2),
    }));
  }

  async getTransactionVolumeChart(params: { days?: number }) {
    const { days = 30 } = params;
    const startDate = new Date();
    startDate.setDate(startDate.getDate() - days);

    const transactions = await this.prisma.transaction.findMany({
      where: {
        status: 'COMPLETED',
        createdAt: { gte: startDate },
      },
      select: { amount: true, type: true, createdAt: true },
      orderBy: { createdAt: 'asc' },
    });

    const volumeByDate: Record<string, Record<string, number>> = {};
    transactions.forEach(tx => {
      const date = tx.createdAt.toISOString().split('T')[0];
      if (!volumeByDate[date]) {
        volumeByDate[date] = {};
      }
      volumeByDate[date][tx.type] = (volumeByDate[date][tx.type] || 0) + Number(tx.amount);
    });

    return Object.entries(volumeByDate).map(([date, types]) => ({
      date,
      ...types,
    }));
  }

  async getEscrowStatusDistribution() {
    const distribution = await this.prisma.escrow.groupBy({
      by: ['status'],
      _count: true,
      _sum: { amount: true },
    });

    return distribution.map(d => ({
      status: d.status,
      count: d._count,
      volume: d._sum.amount?.toString() || '0',
    }));
  }

  async getUserGrowthChart(params: { days?: number }) {
    const { days = 30 } = params;
    const startDate = new Date();
    startDate.setDate(startDate.getDate() - days);

    const users = await this.prisma.user.findMany({
      where: { createdAt: { gte: startDate } },
      select: { createdAt: true },
      orderBy: { createdAt: 'asc' },
    });

    const usersByDate: Record<string, number> = {};
    let cumulative = 0;

    users.forEach(user => {
      const date = user.createdAt.toISOString().split('T')[0];
      usersByDate[date] = (usersByDate[date] || 0) + 1;
    });

    return Object.entries(usersByDate).map(([date, count]) => {
      cumulative += count;
      return {
        date,
        newUsers: count,
        totalUsers: cumulative,
      };
    });
  }

  async getTopPerformingUsers(params: { limit?: number; metric?: 'volume' | 'transactions' }) {
    const { limit = 10, metric = 'volume' } = params;

    if (metric === 'volume') {
      const users = await this.prisma.escrow.groupBy({
        by: ['buyerId'],
        _sum: { amount: true },
        _count: true,
        orderBy: { _sum: { amount: 'desc' } },
        take: limit,
      });

      const userDetails = await this.prisma.user.findMany({
        where: { id: { in: users.map(u => u.buyerId) } },
        select: { id: true, firstName: true, lastName: true, email: true },
      });

      const userMap = new Map(userDetails.map(u => [u.id, u]));

      return users.map(u => {
        const user = userMap.get(u.buyerId);
        return {
          userId: u.buyerId,
          user: user ? {
            firstName: user.firstName,
            lastName: user.lastName,
            email: user.email,
          } : null,
          totalVolume: u._sum.amount?.toString() || '0',
          transactionCount: u._count,
        };
      });
    } else {
      const users = await this.prisma.transaction.groupBy({
        by: ['userId'],
        where: { userId: { not: null } },
        _count: true,
        _sum: { amount: true },
        orderBy: { _count: { userId: 'desc' } },
        take: limit,
      });

      const userDetails = await this.prisma.user.findMany({
        where: { id: { in: users.map(u => u.userId!).filter(Boolean) } },
        select: { id: true, firstName: true, lastName: true, email: true },
      });

      const userMap = new Map(userDetails.map(u => [u.id, u]));

      return users.filter(u => u.userId).map(u => {
        const user = userMap.get(u.userId!);
        return {
          userId: u.userId,
          user: user ? {
            firstName: user.firstName,
            lastName: user.lastName,
            email: user.email,
          } : null,
          transactionCount: u._count,
          totalVolume: u._sum.amount?.toString() || '0',
        };
      });
    }
  }

  async getPaymentMethodStats() {
    const stats = await this.prisma.payment.groupBy({
      by: ['method'],
      where: { status: 'COMPLETED' },
      _count: true,
      _sum: { amount: true, fee: true },
    });

    return stats.map(s => ({
      method: s.method,
      count: s._count,
      volume: s._sum.amount?.toString() || '0',
      fees: s._sum.fee?.toString() || '0',
    }));
  }

  async getDisputeResolutionBreakdown() {
    const resolutions = await this.prisma.dispute.groupBy({
      by: ['status'],
      where: {
        status: { in: ['RESOLVED_BUYER', 'RESOLVED_SELLER', 'RESOLVED_SPLIT'] },
      },
      _count: true,
    });

    return resolutions.map(r => ({
      resolution: r.status,
      count: r._count,
    }));
  }

  async exportAnalyticsReport(params: {
    startDate?: string;
    endDate?: string;
    format: 'csv' | 'json';
  }) {
    const overview = await this.getAnalyticsOverview({
      startDate: params.startDate,
      endDate: params.endDate,
    });

    if (params.format === 'json') {
      return overview;
    }

    // Generate CSV
    const csv = this.generateCSVReport(overview);
    return csv;
  }

  private generateCSVReport(data: any): string {
    const rows: string[] = [];
    
    // Header
    rows.push('Analytics Report');
    rows.push(`Period: ${data.period.start} to ${data.period.end}`);
    rows.push('');

    // Transactions
    rows.push('TRANSACTIONS');
    rows.push('Total,Success Rate,Failure Rate,Total Volume,Total Fees');
    rows.push(`${data.transactions.total},${data.transactions.successRate}%,${data.transactions.failureRate}%,${data.transactions.totalVolume},${data.transactions.totalFees}`);
    rows.push('');

    // Escrows
    rows.push('ESCROWS');
    rows.push('Total,Completion Rate,Funding Rate,Avg Amount');
    rows.push(`${data.escrows.total},${data.escrows.completionRate}%,${data.escrows.fundingRate}%,${data.escrows.avgAmount}`);
    rows.push('');

    // Users
    rows.push('USERS');
    rows.push('Total,Active');
    rows.push(`${data.users.total},${data.users.active}`);
    rows.push('');

    // Revenue
    rows.push('REVENUE');
    rows.push('Total Fee Revenue,Escrow Volume,Escrow Fees,Withdrawal Volume,Withdrawal Fees');
    rows.push(`${data.revenue.totalFeeRevenue},${data.revenue.escrowVolume},${data.revenue.escrowFees},${data.revenue.withdrawalVolume},${data.revenue.withdrawalFees}`);

    return rows.join('\n');
  }
}