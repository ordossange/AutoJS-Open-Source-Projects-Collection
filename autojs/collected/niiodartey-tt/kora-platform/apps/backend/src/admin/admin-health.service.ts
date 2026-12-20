// apps/backend/src/admin/admin-health.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import Redis from 'ioredis';
import { InjectRedis } from '@nestjs-modules/ioredis';

@Injectable()
export class AdminHealthService {
  private startTime: Date;

  constructor(
    private prisma: PrismaService,
    @InjectRedis() private readonly redis: Redis,
  ) {
    this.startTime = new Date();
  }

  async getSystemHealth() {
    const [
      databaseHealth,
      redisHealth,
      errorRates,
      transactionMetrics,
      queueMetrics,
    ] = await Promise.all([
      this.getDatabaseHealth(),
      this.getRedisHealth(),
      this.getErrorRates(),
      this.getTransactionMetrics(),
      this.getQueueMetrics(),
    ]);

    const overallStatus = this.calculateOverallStatus([
      databaseHealth.status,
      redisHealth.status,
      errorRates.status,
    ]);

    return {
      status: overallStatus,
      timestamp: new Date().toISOString(),
      uptime: this.getUptime(),
      overall: overallStatus === 'healthy',
      responseTime: 0, // Placeholder
      activeConnections: 0, // Placeholder
      errorRate: 0, // Placeholder
      services: {
        api: { status: 'healthy', latency: 0, lastCheck: new Date().toISOString() },
        database: { status: databaseHealth.details.healthy, latency: databaseHealth.details.latencyMs || 0, lastCheck: new Date().toISOString() },
        cache: { status: redisHealth.details.healthy, latency: redisHealth.details.latencyMs || 0, lastCheck: new Date().toISOString() },
        queue: { status: queueMetrics.details.healthy, latency: 0, lastCheck: new Date().toISOString() },
        storage: { status: 'healthy', latency: 0, lastCheck: new Date().toISOString() },
        socket: { status: 'healthy', latency: 0, lastCheck: new Date().toISOString() },
      },
      latency: {
        api: 0,
        database: databaseHealth.details.latencyMs || 0,
        cache: redisHealth.details.latencyMs || 0,
        queue: 0,
        storage: 0,
        socket: 0,
      },
      lastCheck: new Date().toISOString(),
      database: databaseHealth,
      redis: redisHealth,
      errors: errorRates,
      transactions: transactionMetrics,
      queues: queueMetrics,
    };
  }

  async getDatabaseHealth() {
    const start = Date.now();
    try {
      // Test database connection with simple query
      await this.prisma.$queryRaw`SELECT 1`;
      const latency = Date.now() - start;

      // Get connection pool info (estimate)
      const activeConnections = await this.prisma.$queryRaw<
        Array<{ count: bigint }>
      >`
        SELECT count(*) 
        FROM pg_stat_activity 
        WHERE datname = current_database()
      `;

      // Get database size
      const dbSize = await this.prisma.$queryRaw<
        Array<{ size: string }>
      >`
        SELECT pg_size_pretty(pg_database_size(current_database())) as size
      `;

      // Get slow queries (queries taking > 1 second)
      const slowQueries = await this.prisma.$queryRaw<
        Array<{ count: bigint }>
      >`
        SELECT count(*) 
        FROM pg_stat_activity 
        WHERE state = 'active' 
        AND query_start < now() - interval '1 second'
        AND query NOT LIKE '%pg_stat_activity%'
      `;

      return {
        status: latency < 100 ? 'healthy' : latency < 500 ? 'degraded' : 'unhealthy',
        latency: `${latency}ms`,
        activeConnections: Number(activeConnections[0]?.count || 0),
        databaseSize: dbSize[0]?.size || 'unknown',
        slowQueries: Number(slowQueries[0]?.count || 0),
        details: {
          healthy: latency < 100,
          latencyMs: latency,
        },
      };
    } catch (error) {
      return {
        status: 'unhealthy',
        latency: 'N/A',
        activeConnections: 0,
        databaseSize: 'N/A',
        slowQueries: 0,
        error: error.message,
        details: {
          healthy: false,
          error: error.message,
        },
      };
    }
  }

  async getRedisHealth() {
    const start = Date.now();
    try {
      await this.redis.ping();
      const latency = Date.now() - start;

      const info = await this.redis.info('stats');
      const memory = await this.redis.info('memory');

      // Parse Redis info
      const totalConnections = this.parseRedisInfo(
        info,
        'total_connections_received',
      );
      const connectedClients = this.parseRedisInfo(
        memory,
        'connected_clients',
      );
      const usedMemory = this.parseRedisInfo(memory, 'used_memory_human');

      return {
        status: latency < 50 ? 'healthy' : latency < 200 ? 'degraded' : 'unhealthy',
        latency: `${latency}ms`,
        connectedClients: connectedClients || 0,
        totalConnections: totalConnections || 0,
        usedMemory: usedMemory || 'unknown',
        details: {
          healthy: latency < 50,
          latencyMs: latency,
        },
      };
    } catch (error) {
      return {
        status: 'unhealthy',
        latency: 'N/A',
        connectedClients: 0,
        totalConnections: 0,
        usedMemory: 'N/A',
        error: error.message,
        details: {
          healthy: false,
          error: error.message,
        },
      };
    }
  }

  async getErrorRates() {
    const now = new Date();
    const oneHourAgo = new Date(now.getTime() - 60 * 60 * 1000);
    const fiveMinutesAgo = new Date(now.getTime() - 5 * 60 * 1000);

    try {
      const [lastHourErrors, last5MinErrors, criticalErrors] =
        await Promise.all([
          this.prisma.systemLog.count({
            where: {
              level: { in: ['ERROR', 'FATAL'] },
              createdAt: { gte: oneHourAgo },
            },
          }),
          this.prisma.systemLog.count({
            where: {
              level: { in: ['ERROR', 'FATAL'] },
              createdAt: { gte: fiveMinutesAgo },
            },
          }),
          this.prisma.systemLog.count({
            where: {
              level: 'FATAL',
              createdAt: { gte: oneHourAgo },
            },
          }),
        ]);

      // Get error rate per minute
      const errorRatePerMinute = Math.round((last5MinErrors / 5) * 10) / 10;

      return {
        status: criticalErrors > 0 ? 'unhealthy' : errorRatePerMinute > 5 ? 'degraded' : 'healthy',
        lastHourErrors,
        last5MinErrors,
        criticalErrors,
        errorRatePerMinute,
        details: {
          healthy: criticalErrors === 0 && errorRatePerMinute <= 5,
        },
      };
    } catch (error) {
      return {
        status: 'unknown',
        lastHourErrors: 0,
        last5MinErrors: 0,
        criticalErrors: 0,
        errorRatePerMinute: 0,
        error: error.message,
      };
    }
  }

  async getTransactionMetrics() {
    const fiveMinutesAgo = new Date(Date.now() - 5 * 60 * 1000);

    try {
      const [
        pendingCount,
        recentCompleted,
        recentFailed,
        avgProcessingTime,
      ] = await Promise.all([
        this.prisma.transaction.count({
          where: { status: 'PENDING' },
        }),
        this.prisma.transaction.count({
          where: {
            status: 'COMPLETED',
            completedAt: { gte: fiveMinutesAgo },
          },
        }),
        this.prisma.transaction.count({
          where: {
            status: 'FAILED',
            updatedAt: { gte: fiveMinutesAgo },
          },
        }),
        this.getAvgTransactionProcessingTime(),
      ]);

      const successRate =
        recentCompleted + recentFailed > 0
          ? (recentCompleted / (recentCompleted + recentFailed)) * 100
          : 100;

      return {
        status: pendingCount > 100 ? 'degraded' : successRate < 95 ? 'degraded' : 'healthy',
        pendingCount,
        recentCompleted,
        recentFailed,
        successRate: successRate.toFixed(2),
        avgProcessingTime,
        details: {
          healthy: pendingCount <= 100 && successRate >= 95,
        },
      };
    } catch (error) {
      return {
        status: 'unknown',
        pendingCount: 0,
        recentCompleted: 0,
        recentFailed: 0,
        successRate: '0',
        avgProcessingTime: '0s',
        error: error.message,
      };
    }
  }

  async getQueueMetrics() {
    try {
      const [pendingWithdrawals, pendingDisputes, activeEscrows] =
        await Promise.all([
          this.prisma.withdrawal.count({
            where: { status: { in: ['PENDING', 'PROCESSING'] } },
          }),
          this.prisma.dispute.count({
            where: { status: { in: ['OPEN', 'UNDER_REVIEW'] } },
          }),
          this.prisma.escrow.count({
            where: { status: 'FUNDED' },
          }),
        ]);

      return {
        status: pendingWithdrawals > 50 ? 'degraded' : 'healthy',
        pendingWithdrawals,
        pendingDisputes,
        activeEscrows,
        details: {
          healthy: pendingWithdrawals <= 50,
        },
      };
    } catch (error) {
      return {
        status: 'unknown',
        pendingWithdrawals: 0,
        pendingDisputes: 0,
        activeEscrows: 0,
        error: error.message,
      };
    }
  }

  async getRecentErrors(limit: number = 50) {
    try {
      const errors = await this.prisma.systemLog.findMany({
        where: {
          level: { in: ['ERROR', 'FATAL'] },
        },
        orderBy: { createdAt: 'desc' },
        take: limit,
        select: {
          id: true,
          level: true,
          service: true,
          message: true,
          stack: true,
          metadata: true,
          createdAt: true,
        },
      });

      return errors;
    } catch (error) {
      return [];
    }
  }

  async getErrorsByService(hours: number = 24) {
    const startTime = new Date(Date.now() - hours * 60 * 60 * 1000);

    try {
      const errors = await this.prisma.systemLog.groupBy({
        by: ['service', 'level'],
        where: {
          level: { in: ['ERROR', 'FATAL'] },
          createdAt: { gte: startTime },
        },
        _count: true,
      });

      return errors.map((e) => ({
        service: e.service,
        level: e.level,
        count: e._count,
      }));
    } catch (error) {
      return [];
    }
  }

  async getApiMetrics() {
    // This would typically come from a metrics collection service
    // For now, return basic stats from audit logs
    const fiveMinutesAgo = new Date(Date.now() - 5 * 60 * 1000);

    try {
      const recentRequests = await this.prisma.auditLog.count({
        where: {
          timestamp: { gte: fiveMinutesAgo },
        },
      });

      const requestsPerMinute = Math.round((recentRequests / 5) * 10) / 10;

      return {
        requestsPerMinute,
        recentRequests,
      };
    } catch (error) {
      return {
        requestsPerMinute: 0,
        recentRequests: 0,
      };
    }
  }

  // Helper methods
  private calculateOverallStatus(statuses: string[]): string {
    if (statuses.includes('unhealthy')) return 'unhealthy';
    if (statuses.includes('degraded')) return 'degraded';
    return 'healthy';
  }

  private getUptime(): string {
    const uptime = Date.now() - this.startTime.getTime();
    const seconds = Math.floor(uptime / 1000);
    const minutes = Math.floor(seconds / 60);
    const hours = Math.floor(minutes / 60);
    const days = Math.floor(hours / 24);

    if (days > 0) return `${days}d ${hours % 24}h`;
    if (hours > 0) return `${hours}h ${minutes % 60}m`;
    if (minutes > 0) return `${minutes}m ${seconds % 60}s`;
    return `${seconds}s`;
  }

  private parseRedisInfo(info: string, key: string): string | number {
    const match = info.match(new RegExp(`${key}:(.+)`));
    if (!match) return 0;
    const value = match[1].trim();
    return isNaN(Number(value)) ? value : Number(value);
  }

  private async getAvgTransactionProcessingTime(): Promise<string> {
    try {
      // Calculate avg time between created and completed for recent transactions
      const recentTransactions = await this.prisma.transaction.findMany({
        where: {
          status: 'COMPLETED',
          completedAt: { not: null },
          createdAt: { gte: new Date(Date.now() - 60 * 60 * 1000) },
        },
        select: {
          createdAt: true,
          completedAt: true,
        },
        take: 100,
      });

      if (recentTransactions.length === 0) return '0s';

      const totalTime = recentTransactions.reduce((sum, tx) => {
        const diff = tx.completedAt!.getTime() - tx.createdAt.getTime();
        return sum + diff;
      }, 0);

      const avgMs = totalTime / recentTransactions.length;
      const avgSeconds = Math.round(avgMs / 1000);

      return `${avgSeconds}s`;
    } catch (error) {
      return '0s';
    }
  }
}