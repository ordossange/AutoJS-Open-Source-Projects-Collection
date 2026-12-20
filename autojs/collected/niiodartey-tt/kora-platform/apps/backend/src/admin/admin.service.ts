// apps/backend/src/admin/admin.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';

@Injectable()
export class AdminService {
  constructor(private prisma: PrismaService) {}

  async getDashboardMetrics() {
    const now = new Date();
    const lastWeek = new Date(now.getTime() - 7 * 24 * 60 * 60 * 1000);
    const lastMonth = new Date(now.getTime() - 30 * 24 * 60 * 60 * 1000);
    const last15Minutes = new Date(now.getTime() - 15 * 60 * 1000);
    const todayStart = new Date(now.setHours(0, 0, 0, 0));

    // ==================== TOTAL USERS ====================
    const totalUsers = await this.prisma.user.count();
    const usersLastWeek = await this.prisma.user.count({
      where: { createdAt: { gte: lastWeek } },
    });

    // ==================== ACTIVE USERS (Currently Online) ====================
    // Count users with recent audit activity (last 15 minutes)
    const activeNowResult = await this.prisma.auditLog.groupBy({
      by: ['userId'],
      where: {
        userId: { not: null },
        timestamp: { gte: last15Minutes },
      },
    });
    const activeUsersNow = activeNowResult.length;

    // ==================== ACTIVE TODAY ====================
    // Count unique users with activity today
    const activeTodayResult = await this.prisma.auditLog.groupBy({
      by: ['userId'],
      where: {
        userId: { not: null },
        timestamp: { gte: todayStart },
      },
    });
    const activeUsersToday = activeTodayResult.length;

    // ==================== ACTIVE ESCROWS ====================
    const activeEscrows = await this.prisma.escrow.count({
      where: { status: { in: ['PENDING', 'FUNDED'] } },
    });
    const activeEscrowsToday = await this.prisma.escrow.count({
      where: {
        status: { in: ['PENDING', 'FUNDED'] },
        createdAt: { gte: todayStart },
      },
    });

    // ==================== TOTAL REVENUE ====================
    const revenue = await this.prisma.escrow.aggregate({
      where: { status: 'COMPLETED' },
      _sum: { amount: true },
    });

    const revenueLastMonth = await this.prisma.escrow.aggregate({
      where: {
        status: 'COMPLETED',
        updatedAt: { gte: lastMonth },
      },
      _sum: { amount: true },
    });

    const totalRevenue = revenue._sum.amount?.toString() || '0';
    const monthlyRevenue = revenueLastMonth._sum.amount?.toString() || '0';

    // ==================== MONTHLY GROWTH ====================
    const usersLastMonth = await this.prisma.user.count({
      where: { createdAt: { gte: lastMonth } },
    });
    const usersPreviousMonth = await this.prisma.user.count({
      where: {
        createdAt: {
          gte: new Date(now.getTime() - 60 * 24 * 60 * 60 * 1000),
          lt: lastMonth,
        },
      },
    });
    const monthlyGrowth =
      usersPreviousMonth > 0
        ? ((usersLastMonth - usersPreviousMonth) / usersPreviousMonth) * 100
        : 0;

    // ==================== PENDING DISPUTES ====================
    const pendingDisputes = await this.prisma.dispute.count({
      where: { status: 'OPEN' },
    });
    const pendingDisputesToday = await this.prisma.dispute.count({
      where: {
        status: 'OPEN',
        createdAt: { gte: todayStart },
      },
    });

    return {
      // Total registered users
      totalUsers,
      totalUsersChange: usersLastWeek,
      
      // Active users metrics (NEW!)
      activeUsersNow,
      activeUsersToday,
      
      // Escrows
      activeEscrows,
      activeEscrowsChange: activeEscrowsToday,
      
      // Revenue
      totalRevenue,
      totalRevenueChange: monthlyRevenue,
      monthlyGrowth: Math.round(monthlyGrowth * 10) / 10,
      
      // Disputes
      pendingDisputes,
      pendingDisputesChange: pendingDisputesToday,
    };
  }

  async getSystemHealth() {
    const startTime = Date.now();

    // Check database connection
    await this.prisma.$queryRaw`SELECT 1`;
    const apiLatency = Date.now() - startTime;

    // Get active connections (approximate)
    const databaseConnections = 23; // Mock value - would need database-specific query

    // Redis hit rate (mock - would integrate with your Redis service)
    const redisHitRate = 94.2;

    // Active WebSockets (mock - would integrate with your WebSocket gateway)
    const activeWebSockets = 1247;

    const status =
      apiLatency < 200 && databaseConnections < 80
        ? 'healthy'
        : apiLatency < 500
          ? 'degraded'
          : 'down';

    return {
      apiLatency,
      databaseConnections,
      redisHitRate,
      activeWebSockets,
      status,
    };
  }

  async getActivityFeed(limit: number = 10) {
    const activities = await this.prisma.auditLog.findMany({
      take: limit,
      orderBy: { timestamp: 'desc' },
      include: {
        user: {
          select: {
            firstName: true,
            lastName: true,
          },
        },
      },
    });

    return activities.map((activity) => ({
      id: activity.id,
      type: this.mapActionToType(activity.action),
      title: this.generateActivityTitle(activity.action, activity.entity),
      description: activity.description || `${activity.action} on ${activity.entity}`,
      timestamp: activity.timestamp.toISOString(),
    }));
  }

  private mapActionToType(action: string): string {
    if (action === 'CREATE' || action === 'REGISTER') return 'user_registered';
    if (action === 'PAYMENT') return 'payment_completed';
    if (action.includes('DISPUTE')) return 'dispute_opened';
    return 'escrow_created';
  }

  private generateActivityTitle(action: string, entity: string): string {
    const titles: Record<string, string> = {
      CREATE: 'New record created',
      UPDATE: 'Record updated',
      DELETE: 'Record deleted',
      LOGIN: 'User logged in',
      PAYMENT: 'Payment completed',
      ESCROW_ACTION: 'Escrow action performed',
    };
    return titles[action] || `${action} ${entity}`;
  }
}