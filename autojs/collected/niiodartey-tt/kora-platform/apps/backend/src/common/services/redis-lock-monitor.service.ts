import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { InjectRedis } from '@nestjs-modules/ioredis';
import Redis from 'ioredis';

/**
 * Redis Lock Monitoring Service
 *
 * Tracks lock acquisitions and releases, detects orphaned locks,
 * and provides health monitoring for distributed locking system.
 *
 * SECURITY: Critical for detecting deadlocks and ensuring locks are properly released
 */

export interface LockMetadata {
  key: string;
  acquiredAt: number;
  acquiredBy: string;
  operation: string;
  ttl: number;
  stackTrace?: string;
}

export interface OrphanedLock {
  key: string;
  age: number; // milliseconds
  ttl: number; // seconds remaining
  metadata?: LockMetadata;
}

export interface LockHealthReport {
  totalLocks: number;
  orphanedLocks: OrphanedLock[];
  oldestLockAge: number; // milliseconds
  locksByOperation: Record<string, number>;
  criticalOrphans: number; // orphans > 5 minutes old
  timestamp: number;
}

@Injectable()
export class RedisLockMonitorService {
  private readonly logger = new Logger(RedisLockMonitorService.name);
  private readonly LOCK_METADATA_PREFIX = 'lock:metadata:';
  private readonly MAX_LOCK_AGE_MS = 5 * 60 * 1000; // 5 minutes
  private readonly CRITICAL_LOCK_AGE_MS = 10 * 60 * 1000; // 10 minutes

  constructor(@InjectRedis() private readonly redis: Redis) {}

  /**
   * Track lock acquisition with metadata
   *
   * Call this immediately after acquiring a lock for monitoring
   */
  async trackLockAcquisition(
    lockKey: string,
    operation: string,
    acquiredBy: string,
    ttl: number,
    includeStackTrace = false,
  ): Promise<void> {
    const metadata: LockMetadata = {
      key: lockKey,
      acquiredAt: Date.now(),
      acquiredBy,
      operation,
      ttl,
    };

    if (includeStackTrace) {
      metadata.stackTrace = new Error().stack;
    }

    const metadataKey = `${this.LOCK_METADATA_PREFIX}${lockKey}`;

    try {
      // Store metadata with same TTL as lock + 60s buffer
      await this.redis.setex(metadataKey, ttl + 60, JSON.stringify(metadata));

      this.logger.debug(`🔒 Lock acquired: ${lockKey}`, {
        operation,
        acquiredBy,
        ttl,
      });
    } catch (error) {
      this.logger.error(`Failed to track lock acquisition: ${lockKey}`, {
        error: error.message,
      });
    }
  }

  /**
   * Track lock release
   *
   * Call this after releasing a lock
   */
  async trackLockRelease(lockKey: string, releasedBy: string): Promise<void> {
    const metadataKey = `${this.LOCK_METADATA_PREFIX}${lockKey}`;

    try {
      const metadataStr = await this.redis.get(metadataKey);
      if (metadataStr) {
        const metadata: LockMetadata = JSON.parse(metadataStr);
        const lockDuration = Date.now() - metadata.acquiredAt;

        this.logger.debug(`🔓 Lock released: ${lockKey}`, {
          operation: metadata.operation,
          acquiredBy: metadata.acquiredBy,
          releasedBy,
          duration: `${lockDuration}ms`,
        });

        // Clean up metadata
        await this.redis.del(metadataKey);
      } else {
        this.logger.warn(`Lock released without metadata: ${lockKey}`, {
          releasedBy,
        });
      }
    } catch (error) {
      this.logger.error(`Failed to track lock release: ${lockKey}`, {
        error: error.message,
      });
    }
  }

  /**
   * Scan for orphaned locks
   *
   * Returns locks that exist without corresponding operations completing
   */
  async scanForOrphanedLocks(): Promise<OrphanedLock[]> {
    const orphanedLocks: OrphanedLock[] = [];

    try {
      // Scan for all lock metadata keys
      const metadataKeys = await this.scanKeys(`${this.LOCK_METADATA_PREFIX}*`);

      for (const metadataKey of metadataKeys) {
        const metadataStr = await this.redis.get(metadataKey);
        if (!metadataStr) continue;

        const metadata: LockMetadata = JSON.parse(metadataStr);
        const age = Date.now() - metadata.acquiredAt;
        const lockKey = metadata.key;

        // Check if actual lock still exists
        const lockExists = await this.redis.exists(lockKey);
        const ttl = lockExists ? await this.redis.ttl(lockKey) : -2;

        // If lock is older than max age, it's potentially orphaned
        if (age > this.MAX_LOCK_AGE_MS) {
          orphanedLocks.push({
            key: lockKey,
            age,
            ttl,
            metadata,
          });
        }
      }

      return orphanedLocks;
    } catch (error) {
      this.logger.error('Failed to scan for orphaned locks', {
        error: error.message,
      });
      return [];
    }
  }

  /**
   * Generate comprehensive lock health report
   */
  async generateHealthReport(): Promise<LockHealthReport> {
    try {
      const metadataKeys = await this.scanKeys(`${this.LOCK_METADATA_PREFIX}*`);
      const orphanedLocks = await this.scanForOrphanedLocks();

      const locksByOperation: Record<string, number> = {};
      let oldestLockAge = 0;

      for (const metadataKey of metadataKeys) {
        const metadataStr = await this.redis.get(metadataKey);
        if (!metadataStr) continue;

        const metadata: LockMetadata = JSON.parse(metadataStr);
        const age = Date.now() - metadata.acquiredAt;

        // Track by operation
        locksByOperation[metadata.operation] =
          (locksByOperation[metadata.operation] || 0) + 1;

        // Track oldest lock
        if (age > oldestLockAge) {
          oldestLockAge = age;
        }
      }

      const criticalOrphans = orphanedLocks.filter(
        (lock) => lock.age > this.CRITICAL_LOCK_AGE_MS,
      ).length;

      return {
        totalLocks: metadataKeys.length,
        orphanedLocks,
        oldestLockAge,
        locksByOperation: locksByOperation,
        criticalOrphans,
        timestamp: Date.now(),
      };
    } catch (error) {
      this.logger.error('Failed to generate health report', {
        error: error.message,
      });
      return {
        totalLocks: 0,
        orphanedLocks: [],
        oldestLockAge: 0,
        locksByOperation: {},
        criticalOrphans: 0,
        timestamp: Date.now(),
      };
    }
  }

  /**
   * Force release orphaned lock
   *
   * USE WITH CAUTION: Only call this for confirmed orphaned locks
   */
  async forceReleaseOrphanedLock(
    lockKey: string,
    reason: string,
    authorizedBy: string,
  ): Promise<boolean> {
    try {
      const metadataKey = `${this.LOCK_METADATA_PREFIX}${lockKey}`;
      const metadataStr = await this.redis.get(metadataKey);

      let metadata: LockMetadata | undefined;
      if (metadataStr) {
        metadata = JSON.parse(metadataStr);
      }

      this.logger.warn(`🚨 Force releasing orphaned lock: ${lockKey}`, {
        reason,
        authorizedBy,
        metadata,
      });

      // Delete both lock and metadata
      await this.redis.del(lockKey);
      await this.redis.del(metadataKey);

      return true;
    } catch (error) {
      this.logger.error(`Failed to force release lock: ${lockKey}`, {
        error: error.message,
      });
      return false;
    }
  }

  /**
   * Cron job: Monitor locks every 5 minutes
   */
  @Cron(CronExpression.EVERY_5_MINUTES)
  async monitorLocks(): Promise<void> {
    try {
      const report = await this.generateHealthReport();

      this.logger.log('📊 Lock Health Report:', {
        totalLocks: report.totalLocks,
        orphaned: report.orphanedLocks.length,
        critical: report.criticalOrphans,
        oldestAge: `${Math.round(report.oldestLockAge / 1000)}s`,
      });

      // Log details for orphaned locks
      if (report.orphanedLocks.length > 0) {
        this.logger.warn(
          `⚠️  Found ${report.orphanedLocks.length} orphaned locks:`,
        );

        for (const orphan of report.orphanedLocks) {
          const ageMinutes = Math.round(orphan.age / 60000);
          this.logger.warn(`   - ${orphan.key}`, {
            age: `${ageMinutes}min`,
            ttl: `${orphan.ttl}s`,
            operation: orphan.metadata?.operation,
            acquiredBy: orphan.metadata?.acquiredBy,
          });
        }
      }

      // Alert for critical orphans (> 10 minutes)
      if (report.criticalOrphans > 0) {
        this.logger.error(
          `🚨 CRITICAL: ${report.criticalOrphans} locks orphaned for > 10 minutes!`,
        );

        // TODO: Send alert to monitoring system (PagerDuty, Slack, etc.)
        // await this.alertService.sendCriticalAlert(
        //   'Orphaned Redis Locks Detected',
        //   report
        // );
      }

      // Store report in Redis for API access
      await this.redis.setex(
        'lock:health:latest',
        300, // 5 minutes
        JSON.stringify(report),
      );
    } catch (error) {
      this.logger.error('Lock monitoring failed', {
        error: error.message,
        stack: error.stack,
      });
    }
  }

  /**
   * Get latest health report from cache
   */
  async getLatestHealthReport(): Promise<LockHealthReport | null> {
    try {
      const reportStr = await this.redis.get('lock:health:latest');
      if (!reportStr) return null;
      return JSON.parse(reportStr);
    } catch (error) {
      this.logger.error('Failed to get latest health report', {
        error: error.message,
      });
      return null;
    }
  }

  /**
   * Helper: Scan Redis keys with pattern
   */
  private async scanKeys(pattern: string): Promise<string[]> {
    const keys: string[] = [];
    let cursor = '0';

    do {
      const [nextCursor, matchedKeys] = await this.redis.scan(
        cursor,
        'MATCH',
        pattern,
        'COUNT',
        100,
      );
      cursor = nextCursor;
      keys.push(...matchedKeys);
    } while (cursor !== '0');

    return keys;
  }

  /**
   * Clean up old lock metadata (run daily)
   */
  @Cron(CronExpression.EVERY_DAY_AT_2AM)
  async cleanupOldMetadata(): Promise<void> {
    try {
      this.logger.log('🧹 Starting lock metadata cleanup...');

      const metadataKeys = await this.scanKeys(`${this.LOCK_METADATA_PREFIX}*`);
      let cleaned = 0;

      for (const metadataKey of metadataKeys) {
        const metadataStr = await this.redis.get(metadataKey);
        if (!metadataStr) continue;

        const metadata: LockMetadata = JSON.parse(metadataStr);
        const lockKey = metadata.key;

        // If actual lock doesn't exist, clean up metadata
        const lockExists = await this.redis.exists(lockKey);
        if (!lockExists) {
          await this.redis.del(metadataKey);
          cleaned++;
        }
      }

      this.logger.log(`✅ Cleaned up ${cleaned} orphaned metadata entries`);
    } catch (error) {
      this.logger.error('Metadata cleanup failed', {
        error: error.message,
      });
    }
  }
}
