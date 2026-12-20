import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AuditService } from '../audit/audit.service';
import { PenaltyType, RiderStatus, AuditAction } from '@prisma/client';

@Injectable()
export class RiderPenaltyService {
  private readonly logger = new Logger(RiderPenaltyService.name);

  // Thresholds
  private readonly WARNING_THRESHOLD = 2; // Warnings before suspension
  private readonly SUSPENSION_DAYS = 7; // Days per suspension
  private readonly BAN_THRESHOLD = 3; // Suspensions before permanent ban

  constructor(
    private prisma: PrismaService,
    private audit: AuditService,
  ) {}

  /**
   * Issue penalty to rider
   */
  async issuePenalty(
    riderId: string,
    type: PenaltyType,
    reason: string,
    description: string,
    adminId: string,
    tripId?: string,
    escrowId?: string,
  ) {
    const rider = await this.prisma.rider.findUnique({
      where: { id: riderId },
      include: { penalties: true },
    });

    if (!rider) {
      throw new Error('Rider not found');
    }

    let suspensionUntil: Date | undefined;
    let newStatus = rider.status;

    // Calculate penalty impact
    if (type === PenaltyType.WARNING) {
      const warningCount = rider.warningCount + 1;

      if (warningCount >= this.WARNING_THRESHOLD) {
        // Auto-upgrade to suspension
        type = PenaltyType.SUSPENSION;
        suspensionUntil = new Date();
        suspensionUntil.setDate(suspensionUntil.getDate() + this.SUSPENSION_DAYS);
        newStatus = RiderStatus.SUSPENDED;
      }
    } else if (type === PenaltyType.SUSPENSION) {
      const suspensionCount = rider.suspensionCount + 1;
      suspensionUntil = new Date();
      suspensionUntil.setDate(suspensionUntil.getDate() + this.SUSPENSION_DAYS);
      newStatus = RiderStatus.SUSPENDED;

      if (suspensionCount >= this.BAN_THRESHOLD) {
        // Auto-upgrade to permanent ban
        type = PenaltyType.PERMANENT_BAN;
        newStatus = RiderStatus.BANNED;
      }
    } else if (type === PenaltyType.PERMANENT_BAN) {
      newStatus = RiderStatus.BANNED;
    }

    // Create penalty record
    const penalty = await this.prisma.riderPenalty.create({
      data: {
        riderId,
        type,
        reason,
        description,
        tripId,
        escrowId,
        suspensionUntil,
        suspensionDays: type === PenaltyType.SUSPENSION ? this.SUSPENSION_DAYS : null,
        issuedBy: adminId,
      },
    });

    // Update rider status
    const updatedRider = await this.prisma.rider.update({
      where: { id: riderId },
      data: {
        status: newStatus,
        warningCount: type === PenaltyType.WARNING ? rider.warningCount + 1 : rider.warningCount,
        suspensionCount: type === PenaltyType.SUSPENSION ? rider.suspensionCount + 1 : rider.suspensionCount,
        suspendedUntil: suspensionUntil,
        bannedAt: type === PenaltyType.PERMANENT_BAN ? new Date() : rider.bannedAt,
        banReason: type === PenaltyType.PERMANENT_BAN ? reason : rider.banReason,
        flagCount: rider.flagCount + 1,
      },
    });

    // Audit log
    await this.audit.log({
      action: AuditAction.PENALTY_ISSUED,
      entityType: 'Rider',
      entityId: riderId,
      actorId: adminId,
      actorRole: 'ADMIN',
      before: { status: rider.status },
      after: { status: newStatus, penalty: penalty.id },
      reason,
      metadata: { type, tripId, escrowId },
    });

    this.logger.warn(`Penalty issued to rider ${riderId}: ${type} - ${reason}`);
    return { penalty, updatedRider };
  }

  /**
   * Handle penalty appeal
   */
  async handleAppeal(
    penaltyId: string,
    adminId: string,
    outcome: 'APPROVED' | 'REJECTED',
    notes: string,
  ) {
    const penalty = await this.prisma.riderPenalty.findUnique({
      where: { id: penaltyId },
      include: { rider: true },
    });

    if (!penalty) {
      throw new Error('Penalty not found');
    }

    if (!penalty.appealable) {
      throw new Error('Penalty not appealable');
    }

    await this.prisma.riderPenalty.update({
      where: { id: penaltyId },
      data: {
        appealedBy: adminId,
        appealOutcome: outcome,
        appealNotes: notes,
        resolvedAt: new Date(),
      },
    });

    // If approved, reverse penalty
    if (outcome === 'APPROVED') {
      await this.prisma.rider.update({
        where: { id: penalty.riderId },
        data: {
          status: RiderStatus.AVAILABLE,
          suspendedUntil: null,
          warningCount: Math.max(0, penalty.rider.warningCount - 1),
        },
      });

      this.logger.log(`Appeal approved for rider ${penalty.riderId}`);
    } else {
      this.logger.log(`Appeal rejected for rider ${penalty.riderId}`);
    }

    // Audit log
    await this.audit.log({
      action: AuditAction.PENALTY_APPEALED,
      entityType: 'RiderPenalty',
      entityId: penaltyId,
      actorId: adminId,
      actorRole: 'ADMIN',
      after: { outcome, notes },
    });
  }

  /**
   * Auto-unsuspend riders (cron job)
   */
  async autoUnsuspend() {
    const suspended = await this.prisma.rider.findMany({
      where: {
        status: RiderStatus.SUSPENDED,
        suspendedUntil: { lte: new Date() },
      },
    });

    for (const rider of suspended) {
      await this.prisma.rider.update({
        where: { id: rider.id },
        data: {
          status: RiderStatus.AVAILABLE,
          suspendedUntil: null,
        },
      });

      await this.audit.log({
        action: AuditAction.RIDER_STATUS_CHANGED,
        entityType: 'Rider',
        entityId: rider.id,
        actorRole: 'SYSTEM',
        before: { status: RiderStatus.SUSPENDED },
        after: { status: RiderStatus.AVAILABLE },
        reason: 'Suspension period ended',
      });

      this.logger.log(`Rider ${rider.id} auto-unsuspended`);
    }

    return suspended.length;
  }
}