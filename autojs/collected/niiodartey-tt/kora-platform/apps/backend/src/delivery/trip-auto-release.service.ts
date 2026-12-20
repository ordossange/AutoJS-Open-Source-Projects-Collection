import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { EscrowService } from '../escrow/escrow.service';
import { AuditService } from '../audit/audit.service';
import { TripStatus, AuditAction } from '@prisma/client';
import { EventEmitter2 } from '@nestjs/event-emitter';

@Injectable()
export class TripAutoReleaseService {
  private readonly logger = new Logger(TripAutoReleaseService.name);

  constructor(
    private prisma: PrismaService,
    private escrow: EscrowService,
    private audit: AuditService,
    private eventEmitter: EventEmitter2,
  ) {}

  /**
   * Auto-release escrow if buyer doesn't respond (runs every 5 minutes)
   */
  @Cron(CronExpression.EVERY_5_MINUTES)
  async processAutoRelease() {
    const now = new Date();

    const trips = await this.prisma.trip.findMany({
      where: {
        status: TripStatus.DELIVERED,
        autoReleaseAt: { lte: now },
        autoReleased: false,
      },
      include: { 
        escrow: {
          include: {
            buyer: true,
            seller: true,
          }
        } 
      },
    });

    this.logger.log(`Processing ${trips.length} trips for auto-release`);

    for (const trip of trips) {
      try {
        // Check if escrow is still in correct state
        if (trip.escrow.status !== 'GOODS_SHIPPED' && trip.escrow.status !== 'FUNDED') {
          this.logger.warn(`Trip ${trip.id} escrow status is ${trip.escrow.status}, skipping auto-release`);
          continue;
        }

        // Release escrow to seller
        await this.escrow.releaseEscrow(
          {
            escrowId: trip.escrowId,
            pin: '0000', // System override - you need to modify EscrowService to accept system releases
          },
          trip.escrow.sellerId, // Release as if seller initiated
        );

        // Update trip
        await this.prisma.trip.update({
          where: { id: trip.id },
          data: {
            status: TripStatus.COMPLETED,
            autoReleased: true,
          },
        });

        // Log event
        await this.prisma.tripEvent.create({
          data: {
            tripId: trip.id,
            event: 'AUTO_RELEASED',
            triggeredBy: 'SYSTEM',
            metadata: { 
              reason: 'Buyer did not respond within 24h',
              autoReleaseAt: trip.autoReleaseAt?.toISOString(),
            },
          },
        });

        // Audit
        await this.audit.log({
          action: AuditAction.TRIP_COMPLETED,
          entityType: 'Trip',
          entityId: trip.id,
          actorRole: 'SYSTEM',
          before: { status: TripStatus.DELIVERED },
          after: { status: TripStatus.COMPLETED, autoReleased: true },
          reason: 'Auto-release timeout (24h)',
          metadata: {
            escrowId: trip.escrowId,
            autoReleaseAt: trip.autoReleaseAt?.toISOString(),
          },
        });

        // Emit event for notification
        this.eventEmitter.emit('trip.auto_released', {
          tripId: trip.id,
          escrowId: trip.escrowId,
          buyerId: trip.escrow.buyerId,
          sellerId: trip.escrow.sellerId,
        });

        this.logger.log(`Trip ${trip.id} auto-released to seller`);
      } catch (error) {
        this.logger.error(`Failed to auto-release trip ${trip.id}: ${error.message}`, error.stack);
      }
    }
  }

  /**
   * Send warning 2 hours before auto-release (runs every 30 minutes)
   */
  @Cron(CronExpression.EVERY_30_MINUTES)
  async sendAutoReleaseWarnings() {
    const twoHoursFromNow = new Date();
    twoHoursFromNow.setHours(twoHoursFromNow.getHours() + 2);

    const trips = await this.prisma.trip.findMany({
      where: {
        status: TripStatus.DELIVERED,
        autoReleaseAt: {
          lte: twoHoursFromNow,
          gte: new Date(), // Not already expired
        },
        autoReleased: false,
      },
      include: {
        escrow: {
          include: {
            buyer: true,
          }
        }
      },
    });

    for (const trip of trips) {
      // Check if we already sent warning
      const warningExists = await this.prisma.tripEvent.findFirst({
        where: {
          tripId: trip.id,
          event: 'AUTO_RELEASE_WARNING_SENT',
        },
      });

      if (warningExists) {
        continue;
      }

      const hoursRemaining = Math.max(
        0,
        Math.floor((trip.autoReleaseAt!.getTime() - Date.now()) / (1000 * 60 * 60))
      );

      // Emit warning event
      this.eventEmitter.emit('trip.auto_release_warning', {
        tripId: trip.id,
        escrowId: trip.escrowId,
        buyerId: trip.escrow.buyerId,
        hoursRemaining,
        autoReleaseAt: trip.autoReleaseAt,
      });

      // Log that we sent warning
      await this.prisma.tripEvent.create({
        data: {
          tripId: trip.id,
          event: 'AUTO_RELEASE_WARNING_SENT',
          triggeredBy: 'SYSTEM',
          metadata: { hoursRemaining, autoReleaseAt: trip.autoReleaseAt?.toISOString() },
        },
      });

      this.logger.log(`Auto-release warning sent for trip ${trip.id} (${hoursRemaining}h remaining)`);
    }
  }
}
