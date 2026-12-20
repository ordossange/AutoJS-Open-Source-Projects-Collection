import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { calculateGPSDistance } from './utils/fingerprint.utils';

/**
 * Rider GPS Verification Service
 *
 * Timestamped photos at pickup/delivery as additional layer for collusion detection.
 * Verifies rider location and photo authenticity at each stage.
 */

export interface GPSCoords {
  lat: number;
  lon: number;
  accuracy?: number; // GPS accuracy in meters
}

export interface TimestampedPhoto {
  photoUrl: string;
  timestamp: Date;
  gps: GPSCoords;
  deviceId: string;
  photoHash: string; // SHA-256 of photo data
  exifTimestamp?: Date;
}

export interface PickupVerification {
  riderId: string;
  escrowId: string;
  sellerGPS: GPSCoords;
  riderGPS: GPSCoords;
  photo: TimestampedPhoto;
  sellerConfirmed: boolean;
}

export interface DeliveryVerification {
  riderId: string;
  escrowId: string;
  buyerGPS: GPSCoords;
  riderGPS: GPSCoords;
  photo: TimestampedPhoto;
  buyerSignature?: string; // Base64 signature image
  buyerConfirmed: boolean;
}

export interface VerificationResult {
  verified: boolean;
  confidence: number;
  flags: string[];
  blockDelivery: boolean;
  requireAdditionalProof: boolean;
}

@Injectable()
export class RiderVerificationService {
  private readonly logger = new Logger(RiderVerificationService.name);

  // Configuration
  private readonly MAX_GPS_DISTANCE_METERS = 100;
  private readonly MAX_TIMESTAMP_DRIFT_MS = 5 * 60 * 1000; // 5 minutes
  private readonly MIN_GPS_ACCURACY = 50; // meters

  constructor(private prisma: PrismaService) {}

  /**
   * Verify pickup from seller
   */
  async verifyPickup(data: PickupVerification): Promise<VerificationResult> {
    const flags: string[] = [];
    let confidence = 1.0;

    // 1. Check GPS distance between seller and rider
    const distance = calculateGPSDistance(
      data.sellerGPS.lat,
      data.sellerGPS.lon,
      data.riderGPS.lat,
      data.riderGPS.lon,
    );

    if (distance > this.MAX_GPS_DISTANCE_METERS) {
      flags.push(`GPS mismatch: Rider ${distance.toFixed(0)}m from seller`);
      confidence -= 0.3;
    }

    // 2. Check photo GPS matches rider GPS
    const photoDistance = calculateGPSDistance(
      data.photo.gps.lat,
      data.photo.gps.lon,
      data.riderGPS.lat,
      data.riderGPS.lon,
    );

    if (photoDistance > this.MAX_GPS_DISTANCE_METERS) {
      flags.push(
        `Photo GPS mismatch: Photo taken ${photoDistance.toFixed(0)}m away`,
      );
      confidence -= 0.2;
    }

    // 3. Check timestamp freshness
    const now = new Date();
    const timeDiff = Math.abs(now.getTime() - data.photo.timestamp.getTime());

    if (timeDiff > this.MAX_TIMESTAMP_DRIFT_MS) {
      flags.push(
        `Stale photo: Taken ${Math.round(timeDiff / 60000)} minutes ago`,
      );
      confidence -= 0.2;
    }

    // 4. Check EXIF timestamp matches claimed timestamp
    if (data.photo.exifTimestamp) {
      const exifDiff = Math.abs(
        data.photo.timestamp.getTime() - data.photo.exifTimestamp.getTime(),
      );
      if (exifDiff > 60000) {
        // 1 minute tolerance
        flags.push('EXIF timestamp mismatch - possible manipulation');
        confidence -= 0.3;
      }
    }

    // 5. Check GPS accuracy
    if (
      data.riderGPS.accuracy &&
      data.riderGPS.accuracy > this.MIN_GPS_ACCURACY
    ) {
      flags.push(`Low GPS accuracy: ${data.riderGPS.accuracy}m`);
      confidence -= 0.1;
    }

    // 6. Check seller confirmation
    if (!data.sellerConfirmed) {
      flags.push('Seller has not confirmed pickup');
      confidence -= 0.2;
    }

    // Store verification record
    await this.prisma.riderVerification.create({
      data: {
        riderId: data.riderId,
        escrowId: data.escrowId,
        type: 'PICKUP',
        riderGPS: data.riderGPS as any,
        counterpartyGPS: data.sellerGPS as any,
        photoUrl: data.photo.photoUrl,
        photoHash: data.photo.photoHash,
        photoTimestamp: data.photo.timestamp,
        photoGPS: data.photo.gps as any,
        gpsDistance: distance,
        counterpartyConfirmed: data.sellerConfirmed,
        flags,
        confidence,
        verified: confidence >= 0.6,
      },
    });

    const verified = confidence >= 0.6;
    return {
      verified,
      confidence,
      flags,
      blockDelivery: confidence < 0.4,
      requireAdditionalProof: confidence >= 0.4 && confidence < 0.7,
    };
  }

  /**
   * Verify delivery to buyer
   */
  async verifyDelivery(
    data: DeliveryVerification,
  ): Promise<VerificationResult> {
    const flags: string[] = [];
    let confidence = 1.0;

    // 1. Check GPS distance between buyer and rider
    const distance = calculateGPSDistance(
      data.buyerGPS.lat,
      data.buyerGPS.lon,
      data.riderGPS.lat,
      data.riderGPS.lon,
    );

    if (distance > this.MAX_GPS_DISTANCE_METERS) {
      flags.push(`GPS mismatch: Rider ${distance.toFixed(0)}m from buyer`);
      confidence -= 0.3;
    }

    // 2. Check photo GPS matches rider GPS
    const photoDistance = calculateGPSDistance(
      data.photo.gps.lat,
      data.photo.gps.lon,
      data.riderGPS.lat,
      data.riderGPS.lon,
    );

    if (photoDistance > this.MAX_GPS_DISTANCE_METERS) {
      flags.push(
        `Photo GPS mismatch: Photo taken ${photoDistance.toFixed(0)}m away`,
      );
      confidence -= 0.2;
    }

    // 3. Check timestamp freshness
    const now = new Date();
    const timeDiff = Math.abs(now.getTime() - data.photo.timestamp.getTime());

    if (timeDiff > this.MAX_TIMESTAMP_DRIFT_MS) {
      flags.push(
        `Stale photo: Taken ${Math.round(timeDiff / 60000)} minutes ago`,
      );
      confidence -= 0.2;
    }

    // 4. Check EXIF timestamp
    if (data.photo.exifTimestamp) {
      const exifDiff = Math.abs(
        data.photo.timestamp.getTime() - data.photo.exifTimestamp.getTime(),
      );
      if (exifDiff > 60000) {
        flags.push('EXIF timestamp mismatch - possible manipulation');
        confidence -= 0.3;
      }
    }

    // 5. Check buyer confirmation
    if (!data.buyerConfirmed) {
      flags.push('Buyer has not confirmed delivery');
      confidence -= 0.2;
    }

    // 6. Check for buyer signature
    if (!data.buyerSignature) {
      flags.push('No buyer signature captured');
      confidence -= 0.1;
    }

    // 7. Check previous verification at pickup
    const pickupVerification = await this.prisma.riderVerification.findFirst({
      where: {
        escrowId: data.escrowId,
        riderId: data.riderId,
        type: 'PICKUP',
      },
    });

    if (!pickupVerification) {
      flags.push('No pickup verification found');
      confidence -= 0.2;
    } else if (!pickupVerification.verified) {
      flags.push('Pickup verification failed');
      confidence -= 0.15;
    }

    // Store verification record
    await this.prisma.riderVerification.create({
      data: {
        riderId: data.riderId,
        escrowId: data.escrowId,
        type: 'DELIVERY',
        riderGPS: data.riderGPS as any,
        counterpartyGPS: data.buyerGPS as any,
        photoUrl: data.photo.photoUrl,
        photoHash: data.photo.photoHash,
        photoTimestamp: data.photo.timestamp,
        photoGPS: data.photo.gps as any,
        gpsDistance: distance,
        counterpartyConfirmed: data.buyerConfirmed,
        signature: data.buyerSignature,
        flags,
        confidence,
        verified: confidence >= 0.6,
      },
    });

    const verified = confidence >= 0.6;
    return {
      verified,
      confidence,
      flags,
      blockDelivery: confidence < 0.4,
      requireAdditionalProof: confidence >= 0.4 && confidence < 0.7,
    };
  }

  /**
   * Get verification chain for an escrow
   */
  async getVerificationChain(escrowId: string): Promise<any[]> {
    return this.prisma.riderVerification.findMany({
      where: { escrowId },
      orderBy: { createdAt: 'asc' },
    });
  }

  /**
   * Validate photo hash hasn't been used before (prevent reuse)
   */
  async validatePhotoUniqueness(photoHash: string): Promise<boolean> {
    const existing = await this.prisma.riderVerification.findFirst({
      where: { photoHash },
    });

    if (existing) {
      this.logger.warn(
        `Photo hash ${photoHash.slice(0, 8)}... already used in verification`,
      );
      return false;
    }

    return true;
  }

  /**
   * Get rider verification statistics
   */
  async getRiderVerificationStats(riderId: string): Promise<{
    totalVerifications: number;
    successfulPickups: number;
    successfulDeliveries: number;
    avgConfidence: number;
    commonFlags: string[];
  }> {
    const verifications = await this.prisma.riderVerification.findMany({
      where: { riderId },
    });

    const pickups = verifications.filter((v) => v.type === 'PICKUP');
    const deliveries = verifications.filter((v) => v.type === 'DELIVERY');

    // Count flag occurrences
    const flagCounts: Record<string, number> = {};
    verifications.forEach((v) => {
      v.flags.forEach((flag) => {
        flagCounts[flag] = (flagCounts[flag] || 0) + 1;
      });
    });

    const commonFlags = Object.entries(flagCounts)
      .sort((a, b) => b[1] - a[1])
      .slice(0, 5)
      .map(([flag]) => flag);

    return {
      totalVerifications: verifications.length,
      successfulPickups: pickups.filter((p) => p.verified).length,
      successfulDeliveries: deliveries.filter((d) => d.verified).length,
      avgConfidence:
        verifications.length > 0
          ? verifications.reduce((sum, v) => sum + v.confidence, 0) /
            verifications.length
          : 0,
      commonFlags,
    };
  }
}
