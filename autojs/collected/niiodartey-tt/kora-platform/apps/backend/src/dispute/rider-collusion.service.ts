import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { RiderFraudTracking } from '@prisma/client';
import { calculateGPSDistance } from './utils/fingerprint.utils';

export interface GPSCoords {
  lat: number;
  lon: number;
}

export interface CollusionResult {
  collusionScore: number;
  flags: string[];
  blockDelivery: boolean;
  requireInspection: boolean;
}

@Injectable()
export class RiderCollusionService {
  private readonly logger = new Logger(RiderCollusionService.name);

  // Thresholds
  private readonly BLOCK_THRESHOLD = 0.8;
  private readonly INSPECTION_THRESHOLD = 0.5;
  private readonly GPS_DISTANCE_THRESHOLD = 100; // meters
  private readonly TIME_GAP_THRESHOLD = 30; // minutes
  private readonly PAIR_COUNT_THRESHOLD = 3;
  private readonly RIDER_DISPUTE_RATE_THRESHOLD = 0.15;
  private readonly BUYER_DISPUTE_RATE_THRESHOLD = 0.3;

  constructor(private prisma: PrismaService) {}

  /**
   * Detect rider-buyer collusion
   */
  async detectCollusion(
    riderId: string,
    buyerId: string,
    escrowId: string,
    verificationId: string,
    riderGPS: GPSCoords,
    buyerGPS: GPSCoords,
    arrivalTime: Date,
    scanTime: Date,
  ): Promise<CollusionResult> {
    let collusionScore = 0;
    const flags: string[] = [];

    // Check 1: GPS distance mismatch
    const gpsResult = this.checkGPSMismatch(riderGPS, buyerGPS);
    collusionScore += gpsResult.score;
    flags.push(...gpsResult.flags);

    // Check 2: Time anomaly
    const timeResult = this.checkTimeAnomaly(arrivalTime, scanTime);
    collusionScore += timeResult.score;
    flags.push(...timeResult.flags);

    // Check 3: Repeat pairing
    const pairResult = await this.checkRepeatPairing(riderId, buyerId);
    collusionScore += pairResult.score;
    flags.push(...pairResult.flags);

    // Check 4: Rider dispute rate
    const riderResult = await this.checkRiderHistory(riderId);
    collusionScore += riderResult.score;
    flags.push(...riderResult.flags);

    // Check 5: Buyer dispute rate
    const buyerResult = await this.checkBuyerHistory(buyerId);
    collusionScore += buyerResult.score;
    flags.push(...buyerResult.flags);

    // Check 6: Previous flags
    const previousResult = await this.checkPreviousFlags(riderId, buyerId);
    collusionScore += previousResult.score;
    flags.push(...previousResult.flags);

    // Cap score at 1.0
    collusionScore = Math.min(collusionScore, 1.0);

    // Calculate derived values
    const gpsDistance = calculateGPSDistance(
      riderGPS.lat,
      riderGPS.lon,
      buyerGPS.lat,
      buyerGPS.lon,
    );
    const timeDifference = Math.floor(
      (scanTime.getTime() - arrivalTime.getTime()) / 60000,
    );
    const pairCount = await this.getPairCount(riderId, buyerId);

    // Create tracking record
    await this.createTrackingRecord(
      riderId,
      buyerId,
      escrowId,
      verificationId,
      riderGPS,
      buyerGPS,
      gpsDistance,
      arrivalTime,
      scanTime,
      timeDifference,
      pairCount,
      collusionScore,
      flags,
    );

    const result: CollusionResult = {
      collusionScore,
      flags,
      blockDelivery: collusionScore >= this.BLOCK_THRESHOLD,
      requireInspection: collusionScore >= this.INSPECTION_THRESHOLD,
    };

    if (result.blockDelivery) {
      this.logger.warn(
        `Delivery blocked for rider ${riderId} / buyer ${buyerId}: ` +
          `collusion score ${collusionScore.toFixed(2)}`,
      );
    }

    return result;
  }

  /**
   * Check GPS mismatch between rider and buyer
   */
  private checkGPSMismatch(
    riderGPS: GPSCoords,
    buyerGPS: GPSCoords,
  ): { score: number; flags: string[] } {
    const distance = calculateGPSDistance(
      riderGPS.lat,
      riderGPS.lon,
      buyerGPS.lat,
      buyerGPS.lon,
    );

    if (distance > this.GPS_DISTANCE_THRESHOLD) {
      return {
        score: 0.4,
        flags: [
          `GPS mismatch: ${distance.toFixed(0)}m apart (swap window possible)`,
        ],
      };
    }

    return { score: 0, flags: [] };
  }

  /**
   * Check time gap between arrival and scan
   */
  private checkTimeAnomaly(
    arrivalTime: Date,
    scanTime: Date,
  ): { score: number; flags: string[] } {
    const diffMinutes = Math.floor(
      (scanTime.getTime() - arrivalTime.getTime()) / 60000,
    );

    if (diffMinutes > this.TIME_GAP_THRESHOLD) {
      return {
        score: 0.3,
        flags: [`Time gap: ${diffMinutes} minutes between arrival and scan`],
      };
    }

    if (diffMinutes < 0) {
      return {
        score: 0.5,
        flags: ['Scan occurred before rider arrival (timestamp manipulation)'],
      };
    }

    return { score: 0, flags: [] };
  }

  /**
   * Check if rider-buyer pair has been seen before
   */
  private async checkRepeatPairing(
    riderId: string,
    buyerId: string,
  ): Promise<{ score: number; flags: string[] }> {
    const pairCount = await this.getPairCount(riderId, buyerId);

    if (pairCount > this.PAIR_COUNT_THRESHOLD) {
      return {
        score: 0.4,
        flags: [
          `Suspicious pairing: ${pairCount} previous deliveries between this rider/buyer`,
        ],
      };
    }

    return { score: 0, flags: [] };
  }

  /**
   * Check rider's dispute history
   */
  private async checkRiderHistory(
    riderId: string,
  ): Promise<{ score: number; flags: string[] }> {
    // Get rider's user ID
    const rider = await this.prisma.rider.findUnique({
      where: { id: riderId },
      select: { userId: true },
    });

    if (!rider) return { score: 0, flags: [] };

    // Count trips with disputes
    const [totalTrips, disputedTrips] = await Promise.all([
      this.prisma.trip.count({
        where: { riderId, status: 'DELIVERED' },
      }),
      this.prisma.riderFraudTracking.count({
        where: { riderId, disputeRaised: true },
      }),
    ]);

    if (totalTrips > 0) {
      const disputeRate = disputedTrips / totalTrips;

      if (disputeRate > this.RIDER_DISPUTE_RATE_THRESHOLD) {
        return {
          score: 0.3,
          flags: [`Rider dispute rate: ${(disputeRate * 100).toFixed(1)}%`],
        };
      }
    }

    return { score: 0, flags: [] };
  }

  /**
   * Check buyer's dispute history
   */
  private async checkBuyerHistory(
    buyerId: string,
  ): Promise<{ score: number; flags: string[] }> {
    const [totalOrders, disputedOrders] = await Promise.all([
      this.prisma.escrow.count({
        where: { buyerId, status: { not: 'PENDING' } },
      }),
      this.prisma.escrow.count({
        where: { buyerId, status: 'DISPUTED' },
      }),
    ]);

    if (totalOrders > 0) {
      const disputeRate = disputedOrders / totalOrders;

      if (disputeRate > this.BUYER_DISPUTE_RATE_THRESHOLD) {
        return {
          score: 0.4,
          flags: [
            `Buyer dispute rate: ${(disputeRate * 100).toFixed(1)}% (serial disputer)`,
          ],
        };
      }
    }

    return { score: 0, flags: [] };
  }

  /**
   * Check if both parties have been flagged before
   */
  private async checkPreviousFlags(
    riderId: string,
    buyerId: string,
  ): Promise<{ score: number; flags: string[] }> {
    // Check if this pair has been flagged before
    const previousFlags = await this.prisma.riderFraudTracking.count({
      where: {
        riderId,
        buyerId,
        collusionScore: { gte: this.INSPECTION_THRESHOLD },
      },
    });

    if (previousFlags > 0) {
      return {
        score: 0.5,
        flags: [
          `Both parties previously flagged ${previousFlags} time(s) for potential fraud`,
        ],
      };
    }

    return { score: 0, flags: [] };
  }

  /**
   * Get count of previous deliveries between rider and buyer
   */
  private async getPairCount(
    riderId: string,
    buyerId: string,
  ): Promise<number> {
    return this.prisma.riderFraudTracking.count({
      where: { riderId, buyerId },
    });
  }

  /**
   * Create tracking record
   */
  private async createTrackingRecord(
    riderId: string,
    buyerId: string,
    escrowId: string,
    verificationId: string,
    riderGPS: GPSCoords,
    buyerGPS: GPSCoords,
    gpsDistance: number,
    arrivalTime: Date,
    scanTime: Date,
    timeDifference: number,
    pairCount: number,
    collusionScore: number,
    flags: string[],
  ): Promise<RiderFraudTracking> {
    return this.prisma.riderFraudTracking.create({
      data: {
        riderId,
        buyerId,
        escrowId,
        itemVerificationId: verificationId,
        riderGPS: { lat: riderGPS.lat, lon: riderGPS.lon },
        buyerScanGPS: { lat: buyerGPS.lat, lon: buyerGPS.lon },
        gpsDistance,
        gpsSuspicious: gpsDistance > this.GPS_DISTANCE_THRESHOLD,
        arrivalTime,
        scanTime,
        timeDifference,
        timingSuspicious: timeDifference > this.TIME_GAP_THRESHOLD,
        riderBuyerPairCount: pairCount + 1,
        pairSuspicious: pairCount >= this.PAIR_COUNT_THRESHOLD,
        collusionScore,
        collusionFlags: flags,
      },
    });
  }

  /**
   * Mark dispute raised for tracking record
   */
  async markDisputeRaised(escrowId: string, outcome?: string): Promise<void> {
    await this.prisma.riderFraudTracking.updateMany({
      where: { escrowId },
      data: {
        disputeRaised: true,
        disputeOutcome: outcome,
      },
    });
  }

  /**
   * Get rider statistics
   */
  async getRiderStats(riderId: string) {
    const [totalDeliveries, flaggedDeliveries, disputes] = await Promise.all([
      this.prisma.riderFraudTracking.count({ where: { riderId } }),
      this.prisma.riderFraudTracking.count({
        where: { riderId, collusionScore: { gte: this.INSPECTION_THRESHOLD } },
      }),
      this.prisma.riderFraudTracking.count({
        where: { riderId, disputeRaised: true },
      }),
    ]);

    return {
      totalDeliveries,
      flaggedDeliveries,
      disputes,
      disputeRate: totalDeliveries > 0 ? disputes / totalDeliveries : 0,
      flagRate: totalDeliveries > 0 ? flaggedDeliveries / totalDeliveries : 0,
    };
  }
}
