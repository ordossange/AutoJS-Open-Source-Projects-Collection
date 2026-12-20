import { Injectable, BadRequestException, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AuditService } from '../audit/audit.service';
import { TripStatus, AuditAction } from '@prisma/client';
import { EventEmitter2 } from '@nestjs/event-emitter';

@Injectable()
export class TripDeliveryService {
  private readonly logger = new Logger(TripDeliveryService.name);

  constructor(
    private prisma: PrismaService,
    private audit: AuditService,
    private eventEmitter: EventEmitter2,
  ) {}

  /**
   * Rider marks pickup complete
   */
  async completePickup(
    tripId: string,
    riderId: string,
    pickupCode: string,
    pickupProofKey: string, // S3 key of photo
    riderGPS: { lat: number; lon: number },
  ) {
    const trip = await this.prisma.trip.findUnique({
      where: { id: tripId },
      include: { escrow: true },
    });

    if (!trip || trip.riderId !== riderId) {
      throw new BadRequestException('Invalid trip or rider');
    }

    if (trip.status !== TripStatus.ACCEPTED) {
      throw new BadRequestException(`Trip must be ACCEPTED, current: ${trip.status}`);
    }

    // Verify pickup code
    if (trip.pickupCode !== pickupCode) {
      throw new BadRequestException('Invalid pickup code');
    }

    // Verify GPS proximity (within 100m of pickup location)
    const distance = this.calculateDistance(
      Number(trip.pickupLat),
      Number(trip.pickupLong),
      riderGPS.lat,
      riderGPS.lon,
    );

    if (distance > 0.1) {
      // >100m
      throw new BadRequestException('Rider not at pickup location');
    }

    // Update trip
    const updated = await this.prisma.trip.update({
      where: { id: tripId },
      data: {
        status: TripStatus.PICKED_UP,
        pickedUpAt: new Date(),
        pickupProofKey,
        riderArrivalGPS: riderGPS,
      },
    });

    // Log event
    await this.prisma.tripEvent.create({
      data: {
        tripId,
        event: 'PICKUP_COMPLETED',
        triggeredBy: riderId,
        metadata: { gpsDistance: distance, proofKey: pickupProofKey },
      },
    });

    // Audit
    await this.audit.log({
      action: AuditAction.TRIP_PICKED_UP,
      entityType: 'Trip',
      entityId: tripId,
      actorId: riderId,
      actorRole: 'RIDER',
      before: { status: TripStatus.ACCEPTED },
      after: { status: TripStatus.PICKED_UP },
    });

    // Emit event for real-time notification
    this.eventEmitter.emit('trip.picked_up', {
      tripId,
      escrowId: trip.escrowId,
      buyerId: trip.escrow.buyerId,
      sellerId: trip.escrow.sellerId,
    });

    this.logger.log(`Trip ${tripId} picked up by rider ${riderId}`);
    return updated;
  }

  /**
   * Rider marks delivery complete
   */
  async completeDelivery(
    tripId: string,
    riderId: string,
    deliveryCode: string,
    deliveryProofKey: string,
    riderGPS: { lat: number; lon: number },
    receiverName?: string,
    receiverPhone?: string,
  ) {
    const trip = await this.prisma.trip.findUnique({
      where: { id: tripId },
      include: { escrow: true },
    });

    if (!trip || trip.riderId !== riderId) {
      throw new BadRequestException('Invalid trip or rider');
    }

    if (trip.status !== TripStatus.IN_TRANSIT) {
      throw new BadRequestException(`Trip must be IN_TRANSIT, current: ${trip.status}`);
    }

    // Verify delivery code
    if (trip.deliveryCode !== deliveryCode) {
      throw new BadRequestException('Invalid delivery code');
    }

    // Verify GPS proximity
    const distance = this.calculateDistance(
      Number(trip.deliveryLat),
      Number(trip.deliveryLong),
      riderGPS.lat,
      riderGPS.lon,
    );

    if (distance > 0.1) {
      throw new BadRequestException('Rider not at delivery location');
    }

    // Calculate auto-release time (24h from now)
    const autoReleaseAt = new Date();
    autoReleaseAt.setHours(autoReleaseAt.getHours() + 24);

    // Update trip
    const updated = await this.prisma.trip.update({
      where: { id: tripId },
      data: {
        status: TripStatus.DELIVERED,
        deliveredAt: new Date(),
        deliveryProofKey,
        receiverName,
        receiverPhone,
        autoReleaseAt,
      },
    });

    // Log event
    await this.prisma.tripEvent.create({
      data: {
        tripId,
        event: 'DELIVERY_COMPLETED',
        triggeredBy: riderId,
        metadata: {
          gpsDistance: distance,
          proofKey: deliveryProofKey,
          autoReleaseAt: autoReleaseAt.toISOString(),
        },
      },
    });

    // Audit
    await this.audit.log({
      action: AuditAction.TRIP_DELIVERED,
      entityType: 'Trip',
      entityId: tripId,
      actorId: riderId,
      actorRole: 'RIDER',
      before: { status: TripStatus.IN_TRANSIT },
      after: { status: TripStatus.DELIVERED, autoReleaseAt },
    });

    // Emit event for buyer notification
    this.eventEmitter.emit('trip.delivered', {
      tripId,
      escrowId: trip.escrowId,
      buyerId: trip.escrow.buyerId,
      autoReleaseAt,
      buyerConfirmCode: trip.buyerConfirmCode,
    });

    this.logger.log(`Trip ${tripId} delivered. Auto-release at ${autoReleaseAt.toISOString()}`);
    return updated;
  }

  /**
   * Buyer confirms delivery
   */
  async buyerConfirmDelivery(
    tripId: string,
    buyerId: string,
    confirmCode: string,
    buyerGPS: { lat: number; lon: number },
  ) {
    const trip = await this.prisma.trip.findUnique({
      where: { id: tripId },
      include: { escrow: true },
    });

    if (!trip) {
      throw new BadRequestException('Trip not found');
    }

    if (trip.escrow.buyerId !== buyerId) {
      throw new BadRequestException('Not authorized');
    }

    if (trip.status !== TripStatus.DELIVERED) {
      throw new BadRequestException('Trip not delivered yet');
    }

    // Verify confirmation code
    if (trip.buyerConfirmCode !== confirmCode) {
      throw new BadRequestException('Invalid confirmation code');
    }

    // Calculate GPS distance from delivery location
    const gpsDistance = this.calculateDistance(
      Number(trip.deliveryLat),
      Number(trip.deliveryLong),
      buyerGPS.lat,
      buyerGPS.lon,
    );

    // Update trip
    const updated = await this.prisma.trip.update({
      where: { id: tripId },
      data: {
        status: TripStatus.VERIFIED,
        buyerConfirmedAt: new Date(),
        buyerScanGPS: buyerGPS,
        gpsDistanceMeters: gpsDistance * 1000, // Convert km to meters
      },
    });

    // Log event
    await this.prisma.tripEvent.create({
      data: {
        tripId,
        event: 'BUYER_CONFIRMED',
        triggeredBy: buyerId,
        metadata: { gpsDistance, buyerGPS },
      },
    });

    // Audit
    await this.audit.log({
      action: AuditAction.TRIP_COMPLETED,
      entityType: 'Trip',
      entityId: tripId,
      actorId: buyerId,
      actorRole: 'BUYER',
      before: { status: TripStatus.DELIVERED },
      after: { status: TripStatus.VERIFIED },
    });

    // Emit event to trigger escrow release
    this.eventEmitter.emit('trip.buyer_confirmed', {
      tripId,
      escrowId: trip.escrowId,
      sellerId: trip.escrow.sellerId,
    });

    this.logger.log(`Trip ${tripId} confirmed by buyer ${buyerId}`);
    return updated;
  }

  /**
   * Calculate distance between coordinates (Haversine formula)
   */
  private calculateDistance(lat1: number, lon1: number, lat2: number, lon2: number): number {
    const R = 6371; // Earth radius in km
    const dLat = this.deg2rad(lat2 - lat1);
    const dLon = this.deg2rad(lon2 - lon1);
    const a =
      Math.sin(dLat / 2) * Math.sin(dLat / 2) +
      Math.cos(this.deg2rad(lat1)) *
        Math.cos(this.deg2rad(lat2)) *
        Math.sin(dLon / 2) *
        Math.sin(dLon / 2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return R * c;
  }

  private deg2rad(deg: number): number {
    return deg * (Math.PI / 180);
  }
}