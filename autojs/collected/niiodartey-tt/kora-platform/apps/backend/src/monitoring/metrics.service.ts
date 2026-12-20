import { Injectable, Logger } from '@nestjs/common';
import { Cron } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';

interface WithdrawalMetrics {
  totalWithdrawals: number;
  successfulWithdrawals: number;
  failedWithdrawals: number;
  processingWithdrawals: number;
  successRate: number;
  avgProcessingTimeMs: number;
  providerBreakdown: Record<string, {
    total: number;
    successful: number;
    failed: number;
    successRate: number;
    avgResponseTimeMs: number;
  }>;
}

interface ProviderPerformance {
  provider: string;
  avgResponseTimeMs: number;
  successRate: number;
  uptime: number;
  lastFailure?: Date;
}

@Injectable()
export class MetricsService {
  private readonly logger = new Logger(MetricsService.name);

  constructor(
    private prisma: PrismaService,
    @InjectRedis() private redis: Redis,
  ) {}

  /**
   * ✅ FIX #5: Calculate withdrawal metrics every hour
   */
  @Cron('0 * * * *')
  async calculateWithdrawalMetrics() {
    this.logger.log('Calculating withdrawal metrics...');

    try {
      const now = new Date();
      const last24h = new Date(now.getTime() - 24 * 60 * 60 * 1000);
      const last7d = new Date(now.getTime() - 7 * 24 * 60 * 60 * 1000);

      // Calculate 24-hour metrics
      const metrics24h = await this.getWithdrawalMetricsForPeriod(last24h, now);
      await this.redis.setex('metrics:withdrawals:24h', 3600, JSON.stringify(metrics24h));

      // Calculate 7-day metrics
      const metrics7d = await this.getWithdrawalMetricsForPeriod(last7d, now);
      await this.redis.setex('metrics:withdrawals:7d', 3600, JSON.stringify(metrics7d));

      this.logger.log('✅ Withdrawal metrics calculated', {
        successRate24h: metrics24h.successRate.toFixed(2) + '%',
        avgProcessingTime24h: Math.round(metrics24h.avgProcessingTimeMs) + 'ms',
        totalWithdrawals24h: metrics24h.totalWithdrawals,
      });

      // Track provider performance
      await this.trackProviderPerformance();

    } catch (error) {
      this.logger.error('Failed to calculate withdrawal metrics', {
        error: error instanceof Error ? error.message : String(error),
      });
    }
  }

  /**
   * ✅ Get withdrawal metrics for a time period
   */
  private async getWithdrawalMetricsForPeriod(
    startDate: Date,
    endDate: Date,
  ): Promise<WithdrawalMetrics> {
    // Get all withdrawals in period
    const withdrawals = await this.prisma.withdrawal.findMany({
      where: {
        createdAt: {
          gte: startDate,
          lte: endDate,
        },
      },
      select: {
        id: true,
        status: true,
        provider: true,
        createdAt: true,
        updatedAt: true,
        completedAt: true,
      },
    });

    const totalWithdrawals = withdrawals.length;
    const successfulWithdrawals = withdrawals.filter(w => w.status === 'COMPLETED').length;
    const failedWithdrawals = withdrawals.filter(w => w.status === 'FAILED').length;
    const processingWithdrawals = withdrawals.filter(w => w.status === 'PROCESSING').length;

    // Calculate success rate
    const successRate = totalWithdrawals > 0
      ? (successfulWithdrawals / totalWithdrawals) * 100
      : 0;

    // Calculate average processing time (completed only)
    const completedWithdrawals = withdrawals.filter(w => w.completedAt);
    const processingTimes = completedWithdrawals.map(w => {
      const start = new Date(w.createdAt).getTime();
      const end = new Date(w.completedAt!).getTime();
      return end - start;
    });
    const avgProcessingTimeMs = processingTimes.length > 0
      ? processingTimes.reduce((a, b) => a + b, 0) / processingTimes.length
      : 0;

    // Provider breakdown
    const providerBreakdown: Record<string, any> = {};
    const providers = [...new Set(withdrawals.map(w => w.provider))];

    for (const provider of providers) {
      const providerWithdrawals = withdrawals.filter(w => w.provider === provider);
      const providerSuccessful = providerWithdrawals.filter(w => w.status === 'COMPLETED').length;
      const providerFailed = providerWithdrawals.filter(w => w.status === 'FAILED').length;
      
      const providerCompleted = providerWithdrawals.filter(w => w.completedAt);
      const providerTimes = providerCompleted.map(w => {
        const start = new Date(w.createdAt).getTime();
        const end = new Date(w.completedAt!).getTime();
        return end - start;
      });
      const providerAvgTime = providerTimes.length > 0
        ? providerTimes.reduce((a, b) => a + b, 0) / providerTimes.length
        : 0;

      providerBreakdown[provider] = {
        total: providerWithdrawals.length,
        successful: providerSuccessful,
        failed: providerFailed,
        successRate: providerWithdrawals.length > 0
          ? (providerSuccessful / providerWithdrawals.length) * 100
          : 0,
        avgResponseTimeMs: providerAvgTime,
      };
    }

    return {
      totalWithdrawals,
      successfulWithdrawals,
      failedWithdrawals,
      processingWithdrawals,
      successRate,
      avgProcessingTimeMs,
      providerBreakdown,
    };
  }

  /**
   * ✅ Track provider performance separately
   */
  private async trackProviderPerformance() {
    const providers = ['MTN', 'VODAFONE', 'AIRTELTIGO'];
    const performance: ProviderPerformance[] = [];

    for (const provider of providers) {
      // Get last 100 withdrawals for this provider
      const recentWithdrawals = await this.prisma.withdrawal.findMany({
        where: { provider },
        take: 100,
        orderBy: { createdAt: 'desc' },
        select: {
          status: true,
          createdAt: true,
          completedAt: true,
          updatedAt: true,
        },
      });

      if (recentWithdrawals.length === 0) {
        continue;
      }

      // Calculate success rate
      const successful = recentWithdrawals.filter(w => w.status === 'COMPLETED').length;
      const successRate = (successful / recentWithdrawals.length) * 100;

      // Calculate average response time
      const completed = recentWithdrawals.filter(w => w.completedAt);
      const responseTimes = completed.map(w => {
        return new Date(w.completedAt!).getTime() - new Date(w.createdAt).getTime();
      });
      const avgResponseTimeMs = responseTimes.length > 0
        ? responseTimes.reduce((a, b) => a + b, 0) / responseTimes.length
        : 0;

      // Calculate uptime (% of last 24h without failures)
      const last24h = new Date(Date.now() - 24 * 60 * 60 * 1000);
      const recent24h = recentWithdrawals.filter(w => 
        new Date(w.createdAt) > last24h
      );
      const uptime = recent24h.length > 0
        ? (recent24h.filter(w => w.status !== 'FAILED').length / recent24h.length) * 100
        : 100;

      // Find last failure
      const lastFailure = recentWithdrawals.find(w => w.status === 'FAILED');

      performance.push({
        provider,
        avgResponseTimeMs,
        successRate,
        uptime,
        lastFailure: lastFailure ? new Date(lastFailure.updatedAt) : undefined,
      });
    }

    // Store in Redis
    await this.redis.setex(
      'metrics:provider_performance',
      3600,
      JSON.stringify(performance),
    );

    this.logger.log('✅ Provider performance tracked', {
      providers: performance.map(p => ({
        provider: p.provider,
        successRate: p.successRate.toFixed(2) + '%',
        uptime: p.uptime.toFixed(2) + '%',
        avgResponseTime: Math.round(p.avgResponseTimeMs) + 'ms',
      })),
    });
  }

  /**
   * ✅ Record individual withdrawal metric (called by withdrawal service)
   */
  async recordWithdrawalMetric(data: {
    withdrawalId: string;
    provider: string;
    status: 'INITIATED' | 'COMPLETED' | 'FAILED';
    responseTimeMs?: number;
  }) {
    const key = `metrics:withdrawal:${data.withdrawalId}`;
    
    await this.redis.hset(key, {
      provider: data.provider,
      status: data.status,
      responseTimeMs: data.responseTimeMs?.toString() || '0',
      timestamp: Date.now().toString(),
    });

    // Expire after 30 days
    await this.redis.expire(key, 30 * 24 * 60 * 60);

    // Increment provider counter
    const counterKey = `metrics:provider:${data.provider}:${data.status.toLowerCase()}`;
    await this.redis.incr(counterKey);
  }

  /**
   * ✅ Get current metrics (API endpoint)
   */
  async getWithdrawalMetrics(): Promise<{
    last24h: WithdrawalMetrics;
    last7d: WithdrawalMetrics;
    providerPerformance: ProviderPerformance[];
  }> {
    const metrics24h = await this.redis.get('metrics:withdrawals:24h');
    const metrics7d = await this.redis.get('metrics:withdrawals:7d');
    const performance = await this.redis.get('metrics:provider_performance');

    return {
      last24h: metrics24h ? JSON.parse(metrics24h) : null,
      last7d: metrics7d ? JSON.parse(metrics7d) : null,
      providerPerformance: performance ? JSON.parse(performance) : [],
    };
  }

  /**
   * ✅ Get payment metrics (deposits)
   */
  async getPaymentMetrics(): Promise<{
    last24h: {
      total: number;
      successful: number;
      failed: number;
      successRate: number;
    };
  }> {
    const last24h = new Date(Date.now() - 24 * 60 * 60 * 1000);

    const payments = await this.prisma.payment.findMany({
      where: {
        createdAt: { gte: last24h },
      },
      select: {
        status: true,
      },
    });

    const total = payments.length;
    const successful = payments.filter(p => p.status === 'COMPLETED').length;
    const failed = payments.filter(p => p.status === 'FAILED').length;
    const successRate = total > 0 ? (successful / total) * 100 : 0;

    return {
      last24h: {
        total,
        successful,
        failed,
        successRate,
      },
    };
  }

  /**
   * ✅ Alert on poor performance
   */
  @Cron('*/30 * * * *')
  async checkPerformanceAlerts() {
    try {
      const metrics = await this.getWithdrawalMetrics();

      // Alert if success rate drops below 95%
      if (metrics.last24h && metrics.last24h.successRate < 95) {
        this.logger.warn('⚠️ Low withdrawal success rate detected', {
          successRate: metrics.last24h.successRate.toFixed(2) + '%',
          failed: metrics.last24h.failedWithdrawals,
          total: metrics.last24h.totalWithdrawals,
        });
      }

      // Alert if avg processing time > 5 minutes
      if (metrics.last24h && metrics.last24h.avgProcessingTimeMs > 5 * 60 * 1000) {
        this.logger.warn('⚠️ High withdrawal processing time detected', {
          avgTime: Math.round(metrics.last24h.avgProcessingTimeMs / 1000) + 's',
        });
      }

      // Check provider-specific issues
      for (const perf of metrics.providerPerformance) {
        if (perf.successRate < 90) {
          this.logger.warn(`⚠️ ${perf.provider} success rate low`, {
            successRate: perf.successRate.toFixed(2) + '%',
            uptime: perf.uptime.toFixed(2) + '%',
          });
        }
      }
    } catch (error) {
      this.logger.error('Performance alert check failed', {
        error: error instanceof Error ? error.message : String(error),
      });
    }
  }
}