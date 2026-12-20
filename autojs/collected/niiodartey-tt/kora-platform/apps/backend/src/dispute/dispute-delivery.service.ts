import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { DisputeService } from './dispute.service';
import { AuditService } from '../audit/audit.service';
import { TripStatus, DisputeCategory, AuditAction } from '@prisma/client';

@Injectable()
export class DisputeDeliveryService {
  private readonly logger = new Logger(DisputeDeliveryService.name);

  constructor(
    private prisma: PrismaService,
    private dispute: DisputeService,
    private audit: AuditService,
  ) {}

  /**
   * Buyer opens dispute BEFORE confirming delivery
   */
  async openDeliveryDispute(
    escrowId: string,
    buyerId: string,
    category: DisputeCategory,
    reason: string,
    evidenceKeys?: string[],
  ) {
    // Check trip status
    const trip = await this.prisma.trip.findUnique({
      where: { escrowId },
      include: {
        escrow: true,
      }
    });

    if (!trip) {
      throw new BadRequestException('No delivery found for this escrow');
    }

    // Verify buyer owns this escrow
    if (trip.escrow.buyerId !== buyerId) {
      throw new BadRequestException('Not authorized to dispute this escrow');
    }

    if (trip.status !== TripStatus.DELIVERED) {
      throw new BadRequestException('Can only dispute after delivery');
    }

    // Check if dispute window is still open
    const canDispute = await this.canOpenDispute(escrowId);
    if (!canDispute.allowed) {
      throw new BadRequestException(canDispute.reason || 'Cannot open dispute');
    }

    // Freeze auto-release
    await this.prisma.trip.update({
      where: { id: trip.id },
      data: { autoReleaseAt: null }, // Cancel auto-release
    });

    // Log trip event
    await this.prisma.tripEvent.create({
      data: {
        tripId: trip.id,
        event: 'AUTO_RELEASE_CANCELLED',
        triggeredBy: buyerId,
        metadata: { 
          reason: 'Dispute opened',
          previousAutoReleaseAt: trip.autoReleaseAt?.toISOString(),
        },
      },
    });

    // Audit
    await this.audit.log({
      action: AuditAction.TRIP_CANCELLED,
      entityType: 'Trip',
      entityId: trip.id,
      actorId: buyerId,
      actorRole: 'BUYER',
      before: { status: trip.status, autoReleaseAt: trip.autoReleaseAt },
      after: { status: trip.status, autoReleaseAt: null },
      reason: 'Auto-release cancelled due to dispute',
      metadata: { disputeCategory: category },
    });

    // Create dispute
    const dispute = await this.dispute.openDispute(
      escrowId,
      buyerId,
      reason,
      evidenceKeys || [],
    );

    // Required evidence for delivery disputes
    const requiredEvidence = this.getRequiredEvidence(category);

    this.logger.log(
      `Delivery dispute opened for trip ${trip.id}. Auto-release cancelled.`,
    );

    return { dispute, trip, requiredEvidence };
  }

  /**
   * Check if dispute can be opened (time limits)
   */
  async canOpenDispute(escrowId: string): Promise<{
    allowed: boolean;
    reason?: string;
  }> {
    const trip = await this.prisma.trip.findUnique({
      where: { escrowId },
    });

    if (!trip) {
      return { allowed: false, reason: 'No delivery found' };
    }

    // Must be delivered
    if (trip.status !== TripStatus.DELIVERED) {
      return { allowed: false, reason: 'Item not delivered yet' };
    }

    // Check if already disputed
    const existingDispute = await this.prisma.dispute.findFirst({
      where: {
        escrowId,
        status: {
          in: ['OPEN', 'UNDER_REVIEW', 'ESCALATED'],
        },
      },
    });

    if (existingDispute) {
      return { allowed: false, reason: 'Dispute already exists for this delivery' };
    }

    // Within 7 days of delivery
    if (trip.deliveredAt) {
      const daysSinceDelivery =
        (new Date().getTime() - trip.deliveredAt.getTime()) /
        (1000 * 60 * 60 * 24);

      if (daysSinceDelivery > 7) {
        return { allowed: false, reason: 'Dispute window expired (7 days)' };
      }
    }

    return { allowed: true };
  }

  /**
   * Get required evidence based on dispute category
   */
  private getRequiredEvidence(category: DisputeCategory): string[] {
    const evidenceMap: Record<DisputeCategory, string[]> = {
      ITEM_NOT_AS_DESCRIBED: [
        'Photo of received item',
        'Photo of packaging',
        'Original listing screenshot',
      ],
      ITEM_DAMAGED: [
        'Photo of damage',
        'Photo of packaging',
        'Delivery proof photo',
      ],
      WRONG_ITEM: [
        'Photo of received item',
        'Photo showing wrong item',
        'Original order details',
      ],
      COUNTERFEIT: [
        'Photo of item',
        'Photo of authentication marks',
        'Comparison with authentic item',
      ],
      ITEM_NOT_RECEIVED: [
        'Delivery location photo',
        'Communication with rider',
      ],
      PARTIAL_DELIVERY: [
        'Photo of received items',
        'Original order details',
      ],
      SELLER_FRAUD: [
        'All available evidence',
        'Communication history',
      ],
      BUYER_FRAUD: [
        'Delivery proof',
        'Communication history',
      ],
      RIDER_COLLUSION: [
        'GPS logs',
        'Delivery photos',
        'Timeline evidence',
      ],
      OTHER: [
        'Any relevant evidence',
      ],
    };

    return evidenceMap[category] || ['Any relevant evidence'];
  }

  /**
   * Handle dispute resolution for delivery disputes
   */
  async resolveDeliveryDispute(
    disputeId: string,
    resolution: 'BUYER_WINS' | 'SELLER_WINS' | 'SPLIT',
    adminId: string,
    notes: string,
  ) {
    const dispute = await this.prisma.dispute.findUnique({
      where: { id: disputeId },
      include: {
        escrow: {
          include: {
            trip: true,
          }
        }
      },
    });

    if (!dispute) {
      throw new BadRequestException('Dispute not found');
    }

    if (!dispute.escrow.trip) {
      throw new BadRequestException('Not a delivery dispute');
    }

    const trip = dispute.escrow.trip;

    // Update trip status based on resolution
    let newTripStatus: TripStatus;
    
    if (resolution === 'BUYER_WINS') {
      newTripStatus = TripStatus.FAILED;
    } else if (resolution === 'SELLER_WINS') {
      newTripStatus = TripStatus.COMPLETED;
    } else {
      newTripStatus = TripStatus.COMPLETED; // Partial resolution still completes trip
    }

    await this.prisma.trip.update({
      where: { id: trip.id },
      data: {
        status: newTripStatus,
      },
    });

    // Log trip event
    await this.prisma.tripEvent.create({
      data: {
        tripId: trip.id,
        event: 'DISPUTE_RESOLVED',
        triggeredBy: adminId,
        metadata: {
          resolution,
          disputeId,
          notes,
        },
      },
    });

    // Audit
    await this.audit.log({
      action: AuditAction.DISPUTE_RESOLVED,
      entityType: 'Trip',
      entityId: trip.id,
      actorId: adminId,
      actorRole: 'ADMIN',
      before: { status: trip.status },
      after: { status: newTripStatus, resolution },
      reason: notes,
      metadata: { disputeId, resolution },
    });

    this.logger.log(
      `Delivery dispute ${disputeId} resolved: ${resolution}. Trip ${trip.id} status: ${newTripStatus}`,
    );

    return { trip, resolution };
  }

  /**
   * Cancel delivery dispute (if buyer resolves with seller)
   */
  async cancelDeliveryDispute(
    disputeId: string,
    userId: string,
    reason: string,
  ) {
    const dispute = await this.prisma.dispute.findUnique({
      where: { id: disputeId },
      include: {
        escrow: {
          include: {
            trip: true,
          }
        }
      },
    });

    if (!dispute) {
      throw new BadRequestException('Dispute not found');
    }

    // Verify user is part of dispute
    if (dispute.initiatedBy !== userId && dispute.escrow.sellerId !== userId) {
      throw new BadRequestException('Not authorized');
    }

    if (!dispute.escrow.trip) {
      throw new BadRequestException('Not a delivery dispute');
    }

    const trip = dispute.escrow.trip;

    // Re-enable auto-release (24h from now)
    const autoReleaseAt = new Date();
    autoReleaseAt.setHours(autoReleaseAt.getHours() + 24);

    await this.prisma.trip.update({
      where: { id: trip.id },
      data: {
        autoReleaseAt,
      },
    });

    // Log event
    await this.prisma.tripEvent.create({
      data: {
        tripId: trip.id,
        event: 'AUTO_RELEASE_RESTORED',
        triggeredBy: userId,
        metadata: {
          reason,
          newAutoReleaseAt: autoReleaseAt.toISOString(),
        },
      },
    });

    this.logger.log(`Auto-release restored for trip ${trip.id} after dispute cancellation`);

    return { trip, autoReleaseAt };
  }
}
