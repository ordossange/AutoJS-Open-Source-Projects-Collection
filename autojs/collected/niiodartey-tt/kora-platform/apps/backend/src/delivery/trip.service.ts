import { Injectable, BadRequestException, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AuditService } from '../audit/audit.service';
import { TripStatus, AuditAction } from '@prisma/client';

@Injectable()
export class TripService {
  private readonly logger = new Logger(TripService.name);

  constructor(
    private prisma: PrismaService,
    private audit: AuditService,
  ) {}

  /**
   * Create trip from escrow
   */
  async createTrip(
    escrowId: string,
    pickupAddress: string,
    pickupLat: number,
    pickupLon: number,
    deliveryAddress: string,
    deliveryLat: number,
    deliveryLon: number,
    userId: string,
  ) {
    // Verify escrow
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow) {
      throw new BadRequestException('Escrow not found');
    }

    if (escrow.status !== 'FUNDED') {
      throw new BadRequestException('Escrow must be funded first');
    }

    // Check for existing trip
    const existing = await this.prisma.trip.findUnique({
      where: { escrowId },
    });

    if (existing) {
      throw new BadRequestException('Trip already exists for this escrow');
    }

    // Generate verification codes
    const pickupCode = this.generateCode();
    const deliveryCode = this.generateCode();

    // Calculate auto-release time (24 hours after delivery expected)
    const autoReleaseAt = new Date();
    autoReleaseAt.setHours(autoReleaseAt.getHours() + 24);

    const trip = await this.prisma.trip.create({
      data: {
        escrowId,
        status: TripStatus.PENDING,
        pickupAddress,
        pickupLat,
        pickupLong: pickupLon,
        pickupCode,
        deliveryAddress,
        deliveryLat,
        deliveryLong: deliveryLon,
        deliveryCode,
        buyerConfirmCode: this.generateCode(),
        autoReleaseAt,
      },
    });

    // Audit log
    await this.audit.log({
      action: AuditAction.TRIP_CREATED,
      entityType: 'Trip',
      entityId: trip.id,
      actorId: userId,
      after: trip,
      metadata: { escrowId },
    });

    this.logger.log(`Trip ${trip.id} created for escrow ${escrowId}`);
    return trip;
  }

  /**
   * Generate 6-digit verification code
   */
  private generateCode(): string {
    return Math.floor(100000 + Math.random() * 900000).toString();
  }
}