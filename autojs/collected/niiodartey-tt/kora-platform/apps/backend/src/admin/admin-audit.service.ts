// apps/backend/src/admin/admin-audit.service.ts
import { Injectable } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AuditAction, Prisma } from '@prisma/client';

@Injectable()
export class AdminAuditService {
  constructor(private prisma: PrismaService) {}

  async getAuditLogs(params: {
    page?: number;
    pageSize?: number;
    search?: string;
    userId?: string;
    action?: AuditAction;
    entity?: string;
    startDate?: string;
    endDate?: string;
    sortBy?: string;
    sortOrder?: 'asc' | 'desc';
  }) {
    const {
      page = 1,
      pageSize = 50,
      search,
      userId,
      action,
      entity,
      startDate,
      endDate,
      sortBy = 'timestamp',
      sortOrder = 'desc',
    } = params;

    const skip = (page - 1) * pageSize;
    const where: Prisma.AuditLogWhereInput = {};

    // Search across multiple fields
    if (search) {
      where.OR = [
        { entity: { contains: search, mode: 'insensitive' } },
        { entityId: { contains: search, mode: 'insensitive' } },
        { description: { contains: search, mode: 'insensitive' } },
        { ipAddress: { contains: search, mode: 'insensitive' } },
      ];
    }

    // Filter by user
    if (userId) {
      where.userId = userId;
    }

    // Filter by action
    if (action) {
      where.action = action;
    }

    // Filter by entity
    if (entity) {
      where.entity = entity;
    }

    // Date range filter
    if (startDate || endDate) {
      where.timestamp = {};
      if (startDate) {
        where.timestamp.gte = new Date(startDate);
      }
      if (endDate) {
        where.timestamp.lte = new Date(endDate);
      }
    }

    const [logs, total] = await Promise.all([
      this.prisma.auditLog.findMany({
        where,
        skip,
        take: pageSize,
        orderBy: { [sortBy]: sortOrder },
        include: {
          user: {
            select: {
              id: true,
              firstName: true,
              lastName: true,
              email: true,
            },
          },
        },
      }),
      this.prisma.auditLog.count({ where }),
    ]);

    return {
      data: logs,
      pagination: {
        page,
        pageSize,
        total,
        totalPages: Math.ceil(total / pageSize),
      },
    };
  }

  async getAuditLogDetails(logId: string) {
    const log = await this.prisma.auditLog.findUnique({
      where: { id: logId },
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
      },
    });

    if (!log) {
      throw new Error('Audit log not found');
    }

    return log;
  }

  async getActivityStats() {
    const now = new Date();
    const last24Hours = new Date(now.getTime() - 24 * 60 * 60 * 1000);
    const last7Days = new Date(now.getTime() - 7 * 24 * 60 * 60 * 1000);

    const [
      totalLogs,
      last24HoursCount,
      last7DaysCount,
      byAction,
      byEntity,
      topActiveUsers,
      adminActions,
    ] = await Promise.all([
      this.prisma.auditLog.count(),
      this.prisma.auditLog.count({
        where: { timestamp: { gte: last24Hours } },
      }),
      this.prisma.auditLog.count({
        where: { timestamp: { gte: last7Days } },
      }),
      this.prisma.auditLog.groupBy({
        by: ['action'],
        _count: true,
        orderBy: { _count: { action: 'desc' } },
      }),
      this.prisma.auditLog.groupBy({
        by: ['entity'],
        _count: true,
        orderBy: { _count: { entity: 'desc' } },
        take: 10,
      }),
      this.getTopActiveUsers(10),
      this.prisma.auditLog.count({
        where: {
          action: 'ADMIN_ACTION',
          timestamp: { gte: last7Days },
        },
      }),
    ]);

    return {
      totalLogs,
      last24HoursCount,
      last7DaysCount,
      byAction: byAction.map((a) => ({
        action: a.action,
        count: a._count,
      })),
      byEntity: byEntity.map((e) => ({
        entity: e.entity,
        count: e._count,
      })),
      topActiveUsers,
      adminActions,
    };
  }

  async getTopActiveUsers(limit: number = 10) {
    const last7Days = new Date(Date.now() - 7 * 24 * 60 * 60 * 1000);

    const users = await this.prisma.auditLog.groupBy({
      by: ['userId'],
      where: {
        userId: { not: null },
        timestamp: { gte: last7Days },
      },
      _count: true,
      orderBy: { _count: { userId: 'desc' } },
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
          activityCount: u._count,
        };
      });
  }

  async getActivityTimeline(hours: number = 24) {
    const startTime = new Date(Date.now() - hours * 60 * 60 * 1000);

    const logs = await this.prisma.auditLog.findMany({
      where: {
        timestamp: { gte: startTime },
      },
      select: {
        action: true,
        timestamp: true,
      },
      orderBy: { timestamp: 'asc' },
    });

    // Group by hour
    const timelineData: Record<string, Record<string, number>> = {};
    logs.forEach((log) => {
      const hour = log.timestamp.toISOString().slice(0, 13); // YYYY-MM-DDTHH
      if (!timelineData[hour]) {
        timelineData[hour] = {};
      }
      timelineData[hour][log.action] =
        (timelineData[hour][log.action] || 0) + 1;
    });

    return Object.entries(timelineData).map(([hour, actions]) => ({
      hour,
      ...actions,
      total: Object.values(actions).reduce((sum, count) => sum + count, 0),
    }));
  }

  async getUserActivity(userId: string, limit: number = 50) {
    const logs = await this.prisma.auditLog.findMany({
      where: { userId },
      take: limit,
      orderBy: { timestamp: 'desc' },
      select: {
        id: true,
        action: true,
        entity: true,
        entityId: true,
        description: true,
        timestamp: true,
        ipAddress: true,
      },
    });

    return logs;
  }

  async getAdminActions(days: number = 7, limit: number = 100) {
    const startTime = new Date(Date.now() - days * 24 * 60 * 60 * 1000);

    const logs = await this.prisma.auditLog.findMany({
      where: {
        action: 'ADMIN_ACTION',
        timestamp: { gte: startTime },
      },
      take: limit,
      orderBy: { timestamp: 'desc' },
      include: {
        user: {
          select: {
            id: true,
            firstName: true,
            lastName: true,
            email: true,
          },
        },
      },
    });

    return logs;
  }

  async getSuspiciousActivity(days: number = 7) {
    const startTime = new Date(Date.now() - days * 24 * 60 * 60 * 1000);

    // Define suspicious patterns
    const [
      multipleFailedLogins,
      unusualIpChanges,
      highVolumeUsers,
      adminActionsOutsideHours,
    ] = await Promise.all([
      // Multiple failed login attempts
      this.prisma.auditLog.groupBy({
        by: ['userId', 'ipAddress'],
        where: {
          action: 'LOGIN',
          timestamp: { gte: startTime },
          metadata: {
            path: ['success'],
            equals: false,
          },
        },
        _count: true,
        having: {
          userId: { _count: { gt: 5 } },
        },
      }),

      // Unusual IP address changes (more than 5 different IPs in 24h)
      this.prisma.$queryRaw<
        Array<{ userId: string; ip_count: bigint }>
      >`
        SELECT "userId", COUNT(DISTINCT "ipAddress") as ip_count
        FROM audit_logs
        WHERE timestamp >= ${startTime}
        AND "userId" IS NOT NULL
        GROUP BY "userId"
        HAVING COUNT(DISTINCT "ipAddress") > 5
      `,

      // High volume activity (more than 100 actions in 1 hour)
      this.prisma.$queryRaw<
        Array<{ userId: string; action_count: bigint; hour: Date }>
      >`
        SELECT "userId", COUNT(*) as action_count, 
               DATE_TRUNC('hour', timestamp) as hour
        FROM audit_logs
        WHERE timestamp >= ${startTime}
        AND "userId" IS NOT NULL
        GROUP BY "userId", DATE_TRUNC('hour', timestamp)
        HAVING COUNT(*) > 100
      `,

      // Admin actions outside business hours (assuming 9am-6pm UTC)
      this.prisma.auditLog.count({
        where: {
          action: 'ADMIN_ACTION',
          timestamp: { gte: startTime },
          OR: [
            {
              timestamp: {
                gte: new Date(
                  new Date().setUTCHours(0, 0, 0, 0),
                ),
                lt: new Date(
                  new Date().setUTCHours(9, 0, 0, 0),
                ),
              },
            },
            {
              timestamp: {
                gte: new Date(
                  new Date().setUTCHours(18, 0, 0, 0),
                ),
                lt: new Date(
                  new Date().setUTCHours(23, 59, 59, 999),
                ),
              },
            },
          ],
        },
      }),
    ]);

    return {
      multipleFailedLogins: multipleFailedLogins.length,
      unusualIpChanges: unusualIpChanges.length,
      highVolumeUsers: highVolumeUsers.length,
      adminActionsOutsideHours,
      details: {
        failedLogins: multipleFailedLogins,
        ipChanges: unusualIpChanges.map((u) => ({
          userId: u.userId,
          ipCount: Number(u.ip_count),
        })),
        highVolume: highVolumeUsers.map((u) => ({
          userId: u.userId,
          actionCount: Number(u.action_count),
          hour: u.hour,
        })),
      },
    };
  }
}