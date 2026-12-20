import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AuditAction } from '@prisma/client';

interface AuditLogInput {
  action: AuditAction;
  entityType: string;
  entityId: string;
  actorId?: string;
  actorRole?: string;
  before?: any;
  after?: any;
  reason?: string;
  description?: string;
  metadata?: any;
  requestId?: string;
  ipAddress?: string;
  userAgent?: string;
  entity?: string;
}

@Injectable()
export class AuditService {
  private readonly logger = new Logger(AuditService.name);

  constructor(private prisma: PrismaService) {}

  /**
   * Create audit log entry
   */
  async log(input: AuditLogInput) {
    try {
      await this.prisma.auditLog.create({
        data: {
          action: input.action,
          entity: input.entity || input.entityType,
          entityType: input.entityType,
          entityId: input.entityId,
          actorId: input.actorId,
          actorRole: input.actorRole,
          before: input.before,
          after: input.after,
          reason: input.reason,
          description: input.description,
          metadata: input.metadata,
          requestId: input.requestId,
          ipAddress: input.ipAddress,
          userAgent: input.userAgent,
        },
      });

      this.logger.log(
        `Audit: ${input.action} on ${input.entityType}:${input.entityId} by ${input.actorId || 'SYSTEM'}`,
      );
    } catch (error) {
      // Never fail main transaction due to audit log failure
      this.logger.error(`Audit log failed: ${error.message}`);
    }
  }

  /**
   * Get audit trail for entity
   */
  async getAuditTrail(entityType: string, entityId: string) {
    return this.prisma.auditLog.findMany({
      where: { entityType, entityId },
      orderBy: { timestamp: 'desc' },
    });
  }

  /**
   * Get user activity
   */
  async getUserActivity(userId: string, limit = 100) {
    return this.prisma.auditLog.findMany({
      where: { actorId: userId },
      orderBy: { timestamp: 'desc' },
      take: limit,
    });
  }
}

