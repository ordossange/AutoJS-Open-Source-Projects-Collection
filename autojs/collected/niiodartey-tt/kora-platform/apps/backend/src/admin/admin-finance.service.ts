// apps/backend/src/admin/admin-finance.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { Prisma } from '@prisma/client';

@Injectable()
export class AdminFinanceService {
  constructor(private prisma: PrismaService) {}

  async getFinanceOverview() {
    const now = new Date();
    const startOfToday = new Date(now.setHours(0, 0, 0, 0));
    const startOfMonth = new Date(now.getFullYear(), now.getMonth(), 1);
    const startOfLastMonth = new Date(now.getFullYear(), now.getMonth() - 1, 1);
    const endOfLastMonth = new Date(now.getFullYear(), now.getMonth(), 0);

    const [
      totalRevenue,
      todayRevenue,
      monthRevenue,
      lastMonthRevenue,
      escrowVolume,
      totalTransactions,
      pendingWithdrawals,
    ] = await Promise.all([
      // Total revenue from fees
      this.prisma.transaction.aggregate({
        where: {
          type: 'FEE_CHARGE',
          status: 'COMPLETED',
        },
        _sum: { amount: true },
      }),
      // Today's revenue
      this.prisma.transaction.aggregate({
        where: {
          type: 'FEE_CHARGE',
          status: 'COMPLETED',
          createdAt: { gte: startOfToday },
        },
        _sum: { amount: true },
      }),
      // This month's revenue
      this.prisma.transaction.aggregate({
        where: {
          type: 'FEE_CHARGE',
          status: 'COMPLETED',
          createdAt: { gte: startOfMonth },
        },
        _sum: { amount: true },
      }),
      // Last month's revenue
      this.prisma.transaction.aggregate({
        where: {
          type: 'FEE_CHARGE',
          status: 'COMPLETED',
          createdAt: { gte: startOfLastMonth, lte: endOfLastMonth },
        },
        _sum: { amount: true },
      }),
      // Total escrow volume
      this.prisma.escrow.aggregate({
        where: {
          status: { in: ['FUNDED', 'COMPLETED'] },
        },
        _sum: { amount: true },
      }),
      // Total transactions
      this.prisma.transaction.count(),
      // Pending withdrawals amount
      this.prisma.withdrawal.aggregate({
        where: {
          status: { in: ['PENDING', 'PROCESSING'] },
        },
        _sum: { amount: true },
      }),
    ]);

    // Calculate growth
    const monthRevenueNum = Number(monthRevenue._sum.amount || 0);
    const lastMonthRevenueNum = Number(lastMonthRevenue._sum.amount || 0);
    const revenueGrowth =
      lastMonthRevenueNum > 0
        ? ((monthRevenueNum - lastMonthRevenueNum) / lastMonthRevenueNum) * 100
        : 0;

    return {
      totalRevenue: totalRevenue._sum.amount?.toString() || '0',
      todayRevenue: todayRevenue._sum.amount?.toString() || '0',
      monthRevenue: monthRevenue._sum.amount?.toString() || '0',
      revenueGrowth: revenueGrowth.toFixed(2),
      escrowVolume: escrowVolume._sum.amount?.toString() || '0',
      totalTransactions,
      pendingWithdrawals: pendingWithdrawals._sum.amount?.toString() || '0',
    };
  }

  async getRevenueChart(days: number = 30) {
    const startDate = new Date();
    startDate.setDate(startDate.getDate() - days);

    const transactions = await this.prisma.transaction.findMany({
      where: {
        type: 'FEE_CHARGE',
        status: 'COMPLETED',
        createdAt: { gte: startDate },
      },
      select: {
        amount: true,
        createdAt: true,
      },
      orderBy: { createdAt: 'asc' },
    });

    // Group by date
    const revenueByDate: Record<string, number> = {};
    transactions.forEach((tx) => {
      const date = tx.createdAt.toISOString().split('T')[0];
      revenueByDate[date] = (revenueByDate[date] || 0) + Number(tx.amount);
    });

    return Object.entries(revenueByDate).map(([date, amount]) => ({
      date,
      revenue: amount.toFixed(2),
    }));
  }

  async getTransactionsByType() {
    const transactions = await this.prisma.transaction.groupBy({
      by: ['type', 'status'],
      _count: true,
      _sum: { amount: true },
    });

    return transactions.map((tx) => ({
      type: tx.type,
      status: tx.status,
      count: tx._count,
      totalAmount: tx._sum.amount?.toString() || '0',
    }));
  }

  async getTransactionVolume(days: number = 30) {
    const startDate = new Date();
    startDate.setDate(startDate.getDate() - days);

    const transactions = await this.prisma.transaction.findMany({
      where: {
        status: 'COMPLETED',
        createdAt: { gte: startDate },
      },
      select: {
        type: true,
        amount: true,
        createdAt: true,
      },
      orderBy: { createdAt: 'asc' },
    });

    // Group by date and type
    const volumeByDateAndType: Record<
      string,
      Record<string, number>
    > = {};
    transactions.forEach((tx) => {
      const date = tx.createdAt.toISOString().split('T')[0];
      if (!volumeByDateAndType[date]) {
        volumeByDateAndType[date] = {};
      }
      volumeByDateAndType[date][tx.type] =
        (volumeByDateAndType[date][tx.type] || 0) + Number(tx.amount);
    });

    return Object.entries(volumeByDateAndType).map(([date, types]) => ({
      date,
      ...types,
    }));
  }

  async getTopRevenueUsers(limit: number = 10) {
    const users = await this.prisma.transaction.groupBy({
      by: ['userId'],
      where: {
        type: 'FEE_CHARGE',
        status: 'COMPLETED',
        userId: { not: null },
      },
      _sum: { amount: true },
      _count: true,
      orderBy: { _sum: { amount: 'desc' } },
      take: limit,
    });

    // Get user details
    const userDetails = await this.prisma.user.findMany({
      where: {
        id: { in: users.map((u) => u.userId!).filter(Boolean) },
      },
      select: {
        id: true,
        firstName: true,
        lastName: true,
        email: true,
      },
    });

    const userMap = new Map(userDetails.map((u) => [u.id, u]));

    return users
      .filter((u) => u.userId)
      .map((u) => {
        const user = userMap.get(u.userId!);
        return {
          userId: u.userId,
          user: user
            ? {
                firstName: user.firstName,
                lastName: user.lastName,
                email: user.email,
              }
            : null,
          totalRevenue: u._sum.amount?.toString() || '0',
          transactionCount: u._count,
        };
      });
  }

  async getWithdrawalStats() {
    const [byStatus, totalVolume, todayWithdrawals, pendingCount] =
      await Promise.all([
        this.prisma.withdrawal.groupBy({
          by: ['status'],
          _count: true,
          _sum: { amount: true },
        }),
        this.prisma.withdrawal.aggregate({
          where: { status: 'COMPLETED' },
          _sum: { amount: true },
        }),
        this.prisma.withdrawal.count({
          where: {
            createdAt: {
              gte: new Date(new Date().setHours(0, 0, 0, 0)),
            },
          },
        }),
        this.prisma.withdrawal.count({
          where: { status: { in: ['PENDING', 'PROCESSING'] } },
        }),
      ]);

    return {
      byStatus: byStatus.map((w) => ({
        status: w.status,
        count: w._count,
        totalAmount: w._sum.amount?.toString() || '0',
      })),
      totalVolume: totalVolume._sum.amount?.toString() || '0',
      todayWithdrawals,
      pendingCount,
    };
  }

  async getEscrowStats() {
    const [byStatus, totalFunded, avgEscrowAmount, completionRate] =
      await Promise.all([
        this.prisma.escrow.groupBy({
          by: ['status'],
          _count: true,
          _sum: { amount: true, fee: true },
        }),
        this.prisma.escrow.aggregate({
          where: { status: 'FUNDED' },
          _sum: { amount: true },
        }),
        this.prisma.escrow.aggregate({
          where: { status: { in: ['FUNDED', 'COMPLETED'] } },
          _avg: { amount: true },
        }),
        this.prisma.escrow.count({
          where: { status: 'COMPLETED' },
        }),
      ]);

    const totalEscrows = await this.prisma.escrow.count();
    const completionPercentage =
      totalEscrows > 0 ? (completionRate / totalEscrows) * 100 : 0;

    return {
      byStatus: byStatus.map((e) => ({
        status: e.status,
        count: e._count,
        totalAmount: e._sum.amount?.toString() || '0',
        totalFees: e._sum.fee?.toString() || '0',
      })),
      totalFunded: totalFunded._sum.amount?.toString() || '0',
      avgEscrowAmount: avgEscrowAmount._avg.amount?.toString() || '0',
      completionRate: completionPercentage.toFixed(2),
    };
  }

  async getRecentTransactions(limit: number = 50) {
    const transactions = await this.prisma.transaction.findMany({
      take: limit,
      orderBy: { createdAt: 'desc' },
      select: {
        id: true,
        reference: true,
        type: true,
        status: true,
        amount: true,
        fee: true,
        currency: true,
        createdAt: true,
        completedAt: true,
        user: {
          select: {
            id: true,
            firstName: true,
            lastName: true,
          },
        },
        escrow: {
          select: {
            id: true,
            reference: true,
          },
        },
      },
    });

    return transactions;
  }

  async getPaymentMethodStats() {
    // Get payment methods from transactions metadata
    const payments = await this.prisma.payment.groupBy({
      by: ['method'],
      _count: true,
      _sum: { amount: true },
      where: {
        status: 'COMPLETED',
      },
    });

    return payments.map((p) => ({
      method: p.method,
      count: p._count,
      totalAmount: p._sum.amount?.toString() || '0',
    }));
  }

  async getTransactionById(transactionId: string) {
    const transaction = await this.prisma.transaction.findUnique({
      where: { id: transactionId },
      include: {
        user: {
          select: {
            id: true,
            firstName: true,
            lastName: true,
            email: true,
            phone: true,
          },
        },
        escrow: {
          select: {
            id: true,
            reference: true,
            amount: true,
            status: true,
          },
        },
        payment: {
          select: {
            id: true,
            reference: true,
            method: true,
            provider: true,
            providerReference: true,
          },
        },
      },
    });

    if (!transaction) {
      throw new Error('Transaction not found');
    }

    return transaction;
  }

  async getTransactionLedgerEntries(transactionId: string) {
    const entries = await this.prisma.ledgerEntry.findMany({
      where: { transactionId },
      include: {
        account: {
          select: {
            id: true,
            code: true,
            name: true,
            type: true,
            currency: true,
          },
        },
      },
      orderBy: { createdAt: 'asc' },
    });

    return entries;
  }
}