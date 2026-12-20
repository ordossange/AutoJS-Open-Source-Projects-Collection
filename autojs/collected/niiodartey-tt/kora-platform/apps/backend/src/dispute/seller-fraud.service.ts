import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { SellerPhotoForensics } from '@prisma/client';

export interface PhotoMetadata {
  timestamp?: Date;
  device?: string;
  gps?: { lat: number; lon: number };
  exifData?: Record<string, unknown>;
}

export interface FraudResult {
  fraudScore: number;
  reasons: string[];
  blockUpload: boolean;
  requiresReview: boolean;
}

@Injectable()
export class SellerFraudService {
  private readonly logger = new Logger(SellerFraudService.name);

  // Fraud score thresholds
  private readonly BLOCK_THRESHOLD = 0.7;
  private readonly REVIEW_THRESHOLD = 0.4;
  private readonly MAX_PHOTO_AGE_DAYS = 7;
  private readonly HIGH_DISPUTE_RATE = 0.3;

  constructor(private prisma: PrismaService) {}

  /**
   * Detect seller fraud from uploaded photos
   */
  async detectSellerFraud(
    sellerId: string,
    verificationId: string,
    photos: string[],
    metadata: PhotoMetadata[],
  ): Promise<FraudResult> {
    let fraudScore = 0;
    const reasons: string[] = [];

    // Check 1: EXIF data presence
    const exifResult = this.checkExifData(metadata);
    fraudScore += exifResult.score;
    reasons.push(...exifResult.reasons);

    // Check 2: Photo age (should be recent)
    const ageResult = this.checkPhotoAge(metadata);
    fraudScore += ageResult.score;
    reasons.push(...ageResult.reasons);

    // Check 3: Photo reuse across listings
    const reuseResult = await this.checkPhotoReuse(sellerId, photos);
    fraudScore += reuseResult.score;
    reasons.push(...reuseResult.reasons);

    // Check 4: Seller dispute history
    const historyResult = await this.checkSellerHistory(sellerId);
    fraudScore += historyResult.score;
    reasons.push(...historyResult.reasons);

    // Check 5: Metadata consistency
    const consistencyResult = this.checkMetadataConsistency(metadata);
    fraudScore += consistencyResult.score;
    reasons.push(...consistencyResult.reasons);

    // Cap score at 1.0
    fraudScore = Math.min(fraudScore, 1.0);

    // Create forensics record
    await this.createForensicsRecord(
      verificationId,
      sellerId,
      metadata,
      fraudScore,
      reasons,
    );

    const result: FraudResult = {
      fraudScore,
      reasons,
      blockUpload: fraudScore >= this.BLOCK_THRESHOLD,
      requiresReview: fraudScore >= this.REVIEW_THRESHOLD,
    };

    if (result.blockUpload) {
      this.logger.warn(
        `Seller ${sellerId} blocked: fraud score ${fraudScore.toFixed(2)}`,
      );
    }

    return result;
  }

  /**
   * Check EXIF data presence and validity
   */
  private checkExifData(metadata: PhotoMetadata[]): {
    score: number;
    reasons: string[];
  } {
    let score = 0;
    const reasons: string[] = [];

    const photosWithExif = metadata.filter(
      (m) => m.exifData && Object.keys(m.exifData).length > 0,
    );

    if (photosWithExif.length === 0) {
      score += 0.2;
      reasons.push('Missing or stripped EXIF data from all photos');
    } else if (photosWithExif.length < metadata.length) {
      score += 0.1;
      reasons.push(
        `EXIF data missing from ${metadata.length - photosWithExif.length} of ${metadata.length} photos`,
      );
    }

    // Check for timestamp in EXIF
    const photosWithTimestamp = metadata.filter((m) => m.timestamp);
    if (photosWithTimestamp.length === 0 && metadata.length > 0) {
      score += 0.1;
      reasons.push('No timestamp found in photo metadata');
    }

    return { score, reasons };
  }

  /**
   * Check if photos are recent
   */
  private checkPhotoAge(metadata: PhotoMetadata[]): {
    score: number;
    reasons: string[];
  } {
    let score = 0;
    const reasons: string[] = [];

    const now = new Date();
    const maxAgeMs = this.MAX_PHOTO_AGE_DAYS * 24 * 60 * 60 * 1000;

    for (const m of metadata) {
      if (m.timestamp) {
        const age = now.getTime() - m.timestamp.getTime();
        if (age > maxAgeMs) {
          score += 0.3;
          const days = Math.floor(age / (24 * 60 * 60 * 1000));
          reasons.push(
            `Photo taken ${days} days ago (exceeds ${this.MAX_PHOTO_AGE_DAYS} day limit)`,
          );
          break; // Only flag once
        }
      }
    }

    return { score, reasons };
  }

  /**
   * Check if seller has reused these photos
   */
  private async checkPhotoReuse(
    sellerId: string,
    photos: string[],
  ): Promise<{ score: number; reasons: string[] }> {
    let score = 0;
    const reasons: string[] = [];

    // Check previous forensics records for this seller
    const previousRecords = await this.prisma.sellerPhotoForensics.findMany({
      where: { sellerId },
      select: { previousPhotos: true },
    });

    const allPreviousPhotos = previousRecords.flatMap((r) => r.previousPhotos);
    const reusedCount = photos.filter((p) =>
      allPreviousPhotos.includes(p),
    ).length;

    if (reusedCount > 0) {
      score += 0.4;
      reasons.push(
        `Seller has reused ${reusedCount} photos from previous listings`,
      );
    }

    return { score, reasons };
  }

  /**
   * Check seller's dispute history
   */
  private async checkSellerHistory(
    sellerId: string,
  ): Promise<{ score: number; reasons: string[] }> {
    let score = 0;
    const reasons: string[] = [];

    // Count seller's escrows and disputes
    const [totalEscrows, disputedEscrows] = await Promise.all([
      this.prisma.escrow.count({
        where: { sellerId, status: { not: 'PENDING' } },
      }),
      this.prisma.escrow.count({
        where: { sellerId, status: 'DISPUTED' },
      }),
    ]);

    if (totalEscrows > 0) {
      const disputeRate = disputedEscrows / totalEscrows;

      if (disputeRate > this.HIGH_DISPUTE_RATE) {
        score += 0.3;
        reasons.push(
          `Seller has high dispute rate: ${(disputeRate * 100).toFixed(1)}%`,
        );
      }
    }

    // Check for previous fraud flags
    const previousFraud = await this.prisma.sellerPhotoForensics.count({
      where: {
        sellerId,
        fraudScore: { gte: this.REVIEW_THRESHOLD },
      },
    });

    if (previousFraud > 0) {
      score += 0.2;
      reasons.push(`Seller has ${previousFraud} previous fraud flag(s)`);
    }

    return { score, reasons };
  }

  /**
   * Check metadata consistency across photos
   */
  private checkMetadataConsistency(metadata: PhotoMetadata[]): {
    score: number;
    reasons: string[];
  } {
    let score = 0;
    const reasons: string[] = [];

    if (metadata.length < 2) return { score, reasons };

    // Check device consistency
    const devices = new Set(metadata.map((m) => m.device).filter(Boolean));
    if (devices.size > 1) {
      score += 0.2;
      reasons.push(
        `Photos taken from different devices: ${Array.from(devices).join(', ')}`,
      );
    }

    // Check GPS consistency (photos should be from same location)
    const gpsLocations = metadata.filter((m) => m.gps);
    if (gpsLocations.length >= 2) {
      const distances: number[] = [];
      for (let i = 0; i < gpsLocations.length - 1; i++) {
        const d = this.calculateDistance(
          gpsLocations[i].gps!.lat,
          gpsLocations[i].gps!.lon,
          gpsLocations[i + 1].gps!.lat,
          gpsLocations[i + 1].gps!.lon,
        );
        distances.push(d);
      }

      const maxDistance = Math.max(...distances);
      if (maxDistance > 1000) {
        // 1km
        score += 0.2;
        reasons.push(
          `Photos taken from locations ${maxDistance.toFixed(0)}m apart`,
        );
      }
    }

    return { score, reasons };
  }

  /**
   * Create forensics record
   */
  private async createForensicsRecord(
    verificationId: string,
    sellerId: string,
    metadata: PhotoMetadata[],
    fraudScore: number,
    reasons: string[],
  ): Promise<SellerPhotoForensics> {
    const firstMeta = metadata[0] || {};

    return this.prisma.sellerPhotoForensics.create({
      data: {
        itemVerificationId: verificationId,
        sellerId,
        photosAuthentic: fraudScore < this.REVIEW_THRESHOLD,
        exifTampered: reasons.some((r) => r.includes('EXIF')),
        metadataConsistent: !reasons.some(
          (r) => r.includes('different devices') || r.includes('apart'),
        ),
        photoTimestamp: firstMeta.timestamp,
        uploadTimestamp: new Date(),
        timeDifference: firstMeta.timestamp
          ? Math.floor((Date.now() - firstMeta.timestamp.getTime()) / 60000)
          : null,
        suspicious: fraudScore >= this.REVIEW_THRESHOLD,
        deviceModel: firstMeta.device,
        deviceGPS: firstMeta.gps,
        previousPhotos: [], // Will be updated on subsequent checks
        fraudScore,
        fraudReasons: reasons,
        sellerDisputeRate: await this.getSellerDisputeRate(sellerId),
      },
    });
  }

  /**
   * Get seller's dispute rate
   */
  async getSellerDisputeRate(sellerId: string): Promise<number> {
    const [total, disputed] = await Promise.all([
      this.prisma.escrow.count({
        where: { sellerId, status: { not: 'PENDING' } },
      }),
      this.prisma.escrow.count({
        where: { sellerId, status: 'DISPUTED' },
      }),
    ]);

    return total > 0 ? disputed / total : 0;
  }

  /**
   * Calculate distance between GPS coordinates (Haversine)
   */
  private calculateDistance(
    lat1: number,
    lon1: number,
    lat2: number,
    lon2: number,
  ): number {
    const R = 6371000; // Earth's radius in meters
    const dLat = this.toRad(lat2 - lat1);
    const dLon = this.toRad(lon2 - lon1);
    const a =
      Math.sin(dLat / 2) * Math.sin(dLat / 2) +
      Math.cos(this.toRad(lat1)) *
        Math.cos(this.toRad(lat2)) *
        Math.sin(dLon / 2) *
        Math.sin(dLon / 2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return R * c;
  }

  private toRad(deg: number): number {
    return deg * (Math.PI / 180);
  }
}
