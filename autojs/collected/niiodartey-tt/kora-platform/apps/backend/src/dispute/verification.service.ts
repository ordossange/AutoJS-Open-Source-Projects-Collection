import {
  Injectable,
  Logger,
  NotFoundException,
  BadRequestException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import {
  ItemCategory,
  VerificationType,
  MismatchSeverity,
  ItemVerification,
  ItemFingerprint,
} from '@prisma/client';
import {
  MATCH_THRESHOLDS,
  FINGERPRINT_WEIGHTS,
  getAdjustedThreshold,
  Threshold,
} from './constants/thresholds';
import {
  cosineSimilarity,
  histogramIntersection,
  hammingDistance,
  euclideanSimilarity,
  shapeAlignment,
  detectLightingCondition,
} from './utils/fingerprint.utils';

export interface FingerprintData {
  clipEmbedding: number[];
  colorSignature: number[];
  edgeMap: number[];
  textureSignature: number[];
  shapeMap: number[];
  barcodeSignature?: string;
  serialHash?: string;
  imeiHash?: string;
  captureDevice: string;
  captureTime: Date;
  captureLocation?: { lat: number; lon: number };
  exifData?: Record<string, unknown>;
}

export interface MatchResult {
  score: number;
  breakdown: {
    clipScore: number;
    colorScore: number;
    edgeScore: number;
    textureScore: number;
    shapeScore: number;
    serialMatch?: boolean;
  };
  confidence: number;
  severity: MismatchSeverity;
  reason?: string;
}

@Injectable()
export class VerificationService {
  private readonly logger = new Logger(VerificationService.name);

  constructor(private prisma: PrismaService) {}

  /**
   * Create seller verification baseline
   */
  async createSellerBaseline(
    escrowId: string,
    sellerId: string,
    photos: string[],
    category: ItemCategory,
    itemType: VerificationType,
    fingerprint: FingerprintData,
  ): Promise<ItemVerification> {
    // Check escrow exists
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow) {
      throw new NotFoundException(`Escrow not found: ${escrowId}`);
    }

    if (escrow.sellerId !== sellerId) {
      throw new BadRequestException(
        'Only seller can create verification baseline',
      );
    }

    // Create verification record with fingerprint
    const verification = await this.prisma.itemVerification.create({
      data: {
        escrowId,
        sellerPhotos: photos,
        itemCategory: category,
        itemType,
        fingerprint: {
          create: {
            clipEmbedding: fingerprint.clipEmbedding,
            colorSignature: fingerprint.colorSignature,
            edgeMap: fingerprint.edgeMap,
            textureSignature: fingerprint.textureSignature,
            shapeMap: fingerprint.shapeMap,
            barcodeSignature: fingerprint.barcodeSignature,
            serialHash: fingerprint.serialHash,
            imeiHash: fingerprint.imeiHash,
            captureDevice: fingerprint.captureDevice,
            captureTime: fingerprint.captureTime,
            lightingCondition: detectLightingCondition(fingerprint.captureTime),
            captureLocation: fingerprint.captureLocation,
            exifData: fingerprint.exifData
              ? JSON.parse(JSON.stringify(fingerprint.exifData))
              : null,
          },
        },
      },
      include: { fingerprint: true },
    });

    this.logger.log(`Seller baseline created for escrow ${escrowId}`);
    return verification;
  }

  /**
   * Buyer verification attempt
   */
  async verifyItem(
    escrowId: string,
    buyerId: string,
    photos: string[],
    fingerprint: FingerprintData,
  ): Promise<{ verification: ItemVerification; matchResult: MatchResult }> {
    // Get verification record
    const verification = await this.prisma.itemVerification.findUnique({
      where: { escrowId },
      include: { fingerprint: true, attempts: true },
    });

    if (!verification) {
      throw new NotFoundException(
        `Verification not found for escrow: ${escrowId}`,
      );
    }

    // Check escrow
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow || escrow.buyerId !== buyerId) {
      throw new BadRequestException('Only buyer can verify item');
    }

    // Check attempts
    if (verification.attemptsUsed >= verification.maxAttempts) {
      throw new BadRequestException('Maximum verification attempts reached');
    }

    // Get adjusted threshold
    const threshold = getAdjustedThreshold(
      verification.itemCategory,
      fingerprint.captureDevice,
      fingerprint.captureTime.getHours(),
      undefined, // location type
    );

    // Compare fingerprints
    const matchResult = this.compareFingerprints(
      verification.fingerprint!,
      fingerprint,
      verification.itemCategory,
      threshold,
    );

    // Create attempt record
    await this.prisma.verificationAttempt.create({
      data: {
        verificationId: verification.id,
        attemptNumber: verification.attemptsUsed + 1,
        buyerPhoto: photos[0] || '',
        buyerPhotos: photos,
        matchScore: matchResult.score,
        matchBreakdown: matchResult.breakdown,
        severity: matchResult.severity,
        phoneModel: fingerprint.captureDevice,
        captureTime: fingerprint.captureTime,
        lightingCondition: detectLightingCondition(fingerprint.captureTime),
        gpsLocation: fingerprint.captureLocation,
        thresholdAdjustment:
          MATCH_THRESHOLDS[verification.itemCategory].good - threshold.good,
            fingerprint: {
          create: {
            clipEmbedding: fingerprint.clipEmbedding,
            colorSignature: fingerprint.colorSignature,
            edgeMap: fingerprint.edgeMap,
            textureSignature: fingerprint.textureSignature,
            shapeMap: fingerprint.shapeMap,
            barcodeSignature: fingerprint.barcodeSignature,
            serialHash: fingerprint.serialHash,
            imeiHash: fingerprint.imeiHash,
          },
        },
      },
    });

    // Update verification record
    const isVerified = matchResult.score >= threshold.good;
    const updated = await this.prisma.itemVerification.update({
      where: { id: verification.id },
      data: {
        attemptsUsed: { increment: 1 },
        finalMatchScore: matchResult.score,
        matchBreakdown: matchResult.breakdown,
        matchSeverity: matchResult.severity,
        verified: isVerified,
        verifiedAt: isVerified ? new Date() : null,
        appliedThreshold: JSON.parse(JSON.stringify(threshold)),
        // Flag buyer fraud if serial mismatch on electronics
        buyerFraud: matchResult.breakdown.serialMatch === false,
      },
      include: { fingerprint: true, attempts: true },
    });

    this.logger.log(
      `Verification attempt ${updated.attemptsUsed}/${updated.maxAttempts} for escrow ${escrowId}: ` +
        `score=${matchResult.score.toFixed(2)}, severity=${matchResult.severity}`,
    );

    return { verification: updated, matchResult };
  }

  /**
   * Compare fingerprints with category-specific weights
   */
  private compareFingerprints(
    seller: ItemFingerprint,
    buyer: FingerprintData,
    category: ItemCategory,
    threshold: Threshold,
  ): MatchResult {
    const weights = FINGERPRINT_WEIGHTS[category];

    // Serial/IMEI match (electronics only)
    if (weights.serial > 0 && seller.serialHash) {
      const serialMatch = seller.serialHash === buyer.serialHash;

      if (!serialMatch) {
        return {
          score: 0.2,
          breakdown: {
            clipScore: 0,
            colorScore: 0,
            edgeScore: 0,
            textureScore: 0,
            shapeScore: 0,
            serialMatch: false,
          },
          confidence: 0.95,
          severity: MismatchSeverity.CRITICAL,
          reason: 'Serial/IMEI mismatch - different device',
        };
      }
    }

    // Calculate individual scores
    const clipScore = cosineSimilarity(
      seller.clipEmbedding as number[],
      buyer.clipEmbedding,
    );
    const colorScore = histogramIntersection(
      seller.colorSignature as number[],
      buyer.colorSignature,
    );
    const edgeScore = hammingDistance(
      seller.edgeMap as number[],
      buyer.edgeMap,
    );
    const textureScore = euclideanSimilarity(
      seller.textureSignature as number[],
      buyer.textureSignature,
    );
    const shapeScore = shapeAlignment(
      seller.shapeMap as number[],
      buyer.shapeMap,
    );

    // Weighted total
    let totalScore = 0;
    totalScore += clipScore * weights.clip;
    totalScore += colorScore * weights.color;
    totalScore += edgeScore * weights.edge;
    totalScore += textureScore * weights.texture;
    totalScore += shapeScore * weights.shape;

    if (weights.serial > 0 && seller.serialHash === buyer.serialHash) {
      totalScore += 1.0 * weights.serial;
    }

    // Determine severity
    let severity: MismatchSeverity;
    if (totalScore >= threshold.good) {
      severity = MismatchSeverity.NONE;
    } else if (totalScore >= threshold.warning) {
      severity = MismatchSeverity.MINOR;
    } else if (totalScore >= threshold.critical) {
      severity = MismatchSeverity.MAJOR;
    } else {
      severity = MismatchSeverity.CRITICAL;
    }

    return {
      score: totalScore,
      breakdown: {
        clipScore,
        colorScore,
        edgeScore,
        textureScore,
        shapeScore,
        serialMatch:
          weights.serial > 0
            ? seller.serialHash === buyer.serialHash
            : undefined,
      },
      confidence: this.calculateMatchConfidence(totalScore, severity),
      severity,
    };
  }

  /**
   * Calculate confidence based on score distribution
   */
  private calculateMatchConfidence(
    score: number,
    severity: MismatchSeverity,
  ): number {
    // Higher confidence for extreme scores
    const distanceFromMiddle = Math.abs(score - 0.5) * 2;
    let baseConfidence = 0.5 + distanceFromMiddle * 0.4;

    // Boost confidence for critical mismatches
    if (severity === MismatchSeverity.CRITICAL) {
      baseConfidence = Math.max(baseConfidence, 0.85);
    }

    return Math.min(baseConfidence, 0.99);
  }

  /**
   * Check if auto-dispute should be raised
   */
  async shouldRaiseAutoDispute(escrowId: string): Promise<boolean> {
    const verification = await this.prisma.itemVerification.findUnique({
      where: { escrowId },
    });

    if (!verification) return false;

    // Auto-dispute if max attempts reached and not verified
    return (
      verification.attemptsUsed >= verification.maxAttempts &&
      !verification.verified &&
      !verification.autoDisputeRaised
    );
  }

  /**
   * Get verification status
   */
  async getVerificationStatus(escrowId: string) {
    return this.prisma.itemVerification.findUnique({
      where: { escrowId },
      include: {
        fingerprint: true,
        attempts: {
          include: { fingerprint: true },
          orderBy: { attemptNumber: 'asc' },
        },
        sellerForensics: true,
        riderTracking: true,
      },
    });
  }
}
