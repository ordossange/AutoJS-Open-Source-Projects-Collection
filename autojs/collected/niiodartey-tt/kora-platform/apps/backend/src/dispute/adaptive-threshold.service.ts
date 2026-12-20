import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { ItemCategory, DisputeResolution } from '@prisma/client';
import { MATCH_THRESHOLDS, FINGERPRINT_WEIGHTS } from './constants/thresholds';

/**
 * Adaptive AI Threshold Service
 *
 * Self-adjusts thresholds based on real-world success/failure rates.
 * Tracks false positives/negatives and adjusts weights dynamically.
 */

export interface ThresholdAdjustment {
  category: ItemCategory;
  component: string;
  originalWeight: number;
  adjustedWeight: number;
  reason: string;
  adjustedAt: Date;
}

interface CategoryPerformance {
  category: ItemCategory;
  totalDisputes: number;
  falsePositives: number; // System favored buyer but should have favored seller
  falseNegatives: number; // System favored seller but should have favored buyer
  appealReversals: number;
  avgConfidence: number;
  avgUserSatisfaction: number;
}

@Injectable()
export class AdaptiveThresholdService {
  private readonly logger = new Logger(AdaptiveThresholdService.name);

  // In-memory adjusted thresholds (can be persisted to DB)
  private adjustedThresholds: Map<
    ItemCategory,
    typeof MATCH_THRESHOLDS.ELECTRONICS
  > = new Map();
  private adjustedWeights: Map<
    ItemCategory,
    typeof FINGERPRINT_WEIGHTS.ELECTRONICS
  > = new Map();

  // Adjustment history for audit
  private adjustmentHistory: ThresholdAdjustment[] = [];

  // Configuration
  private readonly MIN_DISPUTES_FOR_ADJUSTMENT = 10;
  private readonly FALSE_RATE_THRESHOLD = 0.15; // 15% false rate triggers adjustment
  private readonly MAX_ADJUSTMENT = 0.1; // Maximum 10% adjustment
  private readonly CONSECUTIVE_FAILURES_TRIGGER = 3;

  constructor(private prisma: PrismaService) {
    this.initializeThresholds();
  }

  private initializeThresholds(): void {
    // Start with default thresholds
    Object.values(ItemCategory).forEach((category) => {
      if (MATCH_THRESHOLDS[category]) {
        this.adjustedThresholds.set(category, {
          ...MATCH_THRESHOLDS[category],
        });
      }
      if (FINGERPRINT_WEIGHTS[category]) {
        this.adjustedWeights.set(category, {
          ...FINGERPRINT_WEIGHTS[category],
        });
      }
    });
  }

  /**
   * Get current adjusted threshold for a category
   */
  getAdjustedThreshold(
    category: ItemCategory,
  ): typeof MATCH_THRESHOLDS.ELECTRONICS {
    return (
      this.adjustedThresholds.get(category) ||
      MATCH_THRESHOLDS[category] ||
      MATCH_THRESHOLDS.OTHER
    );
  }

  /**
   * Get current adjusted weights for a category
   */
  getAdjustedWeights(
    category: ItemCategory,
  ): typeof FINGERPRINT_WEIGHTS.ELECTRONICS {
    return (
      this.adjustedWeights.get(category) ||
      FINGERPRINT_WEIGHTS[category] ||
      FINGERPRINT_WEIGHTS.OTHER
    );
  }

  /**
   * Record dispute outcome for learning
   */
  async recordDisputeOutcome(
    disputeId: string,
    category: ItemCategory,
    aiDecision: DisputeResolution,
    finalDecision: DisputeResolution,
    aiConfidence: number,
    wasAppealed: boolean,
    appealSuccessful: boolean,
  ): Promise<void> {
    await this.prisma.disputeLearning.create({
      data: {
        disputeId,
        category,
        aiDecision,
        finalDecision,
        aiConfidence,
        wasAppealed,
        appealSuccessful,
        wasCorrect: aiDecision === finalDecision,
        createdAt: new Date(),
      },
    });

    // Check for consecutive failures
    await this.checkConsecutiveFailures(category);
  }

  /**
   * Check for consecutive failures and trigger immediate adjustment
   */
  private async checkConsecutiveFailures(
    category: ItemCategory,
  ): Promise<void> {
    const recentDisputes = await this.prisma.disputeLearning.findMany({
      where: { category },
      orderBy: { createdAt: 'desc' },
      take: this.CONSECUTIVE_FAILURES_TRIGGER,
    });

    if (recentDisputes.length < this.CONSECUTIVE_FAILURES_TRIGGER) return;

    const allIncorrect = recentDisputes.every((d) => !d.wasCorrect);
    if (allIncorrect) {
      this.logger.warn(
        `${this.CONSECUTIVE_FAILURES_TRIGGER} consecutive failures in ${category}. Triggering immediate adjustment.`,
      );
      await this.adjustCategoryThresholds(category);
    }
  }

  /**
   * Scheduled job to analyze and adjust thresholds
   * Runs daily at 2 AM
   */
  @Cron(CronExpression.EVERY_DAY_AT_2AM)
  async analyzeAndAdjustThresholds(): Promise<void> {
    this.logger.log('Starting adaptive threshold analysis...');

    for (const category of Object.values(ItemCategory)) {
      await this.adjustCategoryThresholds(category);
    }

    this.logger.log('Adaptive threshold analysis complete.');
  }

  /**
   * Adjust thresholds for a specific category
   */
  private async adjustCategoryThresholds(
    category: ItemCategory,
  ): Promise<void> {
    const performance = await this.getCategoryPerformance(category);

    if (performance.totalDisputes < this.MIN_DISPUTES_FOR_ADJUSTMENT) {
      return; // Not enough data
    }

    const falsePositiveRate =
      performance.falsePositives / performance.totalDisputes;
    const falseNegativeRate =
      performance.falseNegatives / performance.totalDisputes;
    const appealReversalRate =
      performance.appealReversals / performance.totalDisputes;

    const currentThreshold = this.adjustedThresholds.get(category);
    const currentWeights = this.adjustedWeights.get(category);

    if (!currentThreshold || !currentWeights) return;

    // Adjust based on false positive rate (favoring buyer too much)
    if (falsePositiveRate > this.FALSE_RATE_THRESHOLD) {
      const adjustment = Math.min(falsePositiveRate * 0.5, this.MAX_ADJUSTMENT);
      currentThreshold.good = Math.min(
        0.95,
        currentThreshold.good + adjustment,
      );

      this.recordAdjustment(
        category,
        'threshold.good',
        currentThreshold.good - adjustment,
        currentThreshold.good,
        `High false positive rate: ${(falsePositiveRate * 100).toFixed(1)}%`,
      );
    }

    // Adjust based on false negative rate (favoring seller too much)
    if (falseNegativeRate > this.FALSE_RATE_THRESHOLD) {
      const adjustment = Math.min(falseNegativeRate * 0.5, this.MAX_ADJUSTMENT);
      currentThreshold.good = Math.max(0.5, currentThreshold.good - adjustment);

      this.recordAdjustment(
        category,
        'threshold.good',
        currentThreshold.good + adjustment,
        currentThreshold.good,
        `High false negative rate: ${(falseNegativeRate * 100).toFixed(1)}%`,
      );
    }

    // Adjust weights based on appeal patterns
    if (appealReversalRate > this.FALSE_RATE_THRESHOLD) {
      await this.adjustWeightsFromAppeals(category, currentWeights);
    }

    // Adjust based on user satisfaction
    if (performance.avgUserSatisfaction < 3.0) {
      // Below 3/5
      this.logger.warn(
        `Low user satisfaction in ${category}: ${performance.avgUserSatisfaction.toFixed(2)}/5`,
      );
      // Increase threshold to be more conservative
      currentThreshold.warning = Math.min(
        currentThreshold.good - 0.05,
        currentThreshold.warning + 0.02,
      );
    }

    this.adjustedThresholds.set(category, currentThreshold);
    this.adjustedWeights.set(category, currentWeights);
  }

  /**
   * Adjust weights based on appeal evidence patterns
   */
  private async adjustWeightsFromAppeals(
    category: ItemCategory,
    weights: typeof FINGERPRINT_WEIGHTS.ELECTRONICS,
  ): Promise<void> {
    // Analyze which components were most often wrong in appealed cases
    const appealedDisputes = await this.prisma.disputeLearning.findMany({
      where: {
        category,
        appealSuccessful: true,
      },
      include: {
        dispute: true,
      },
      take: 50,
    });

    if (appealedDisputes.length < 5) return;

    // Analyze patterns in appealed disputes
    // If serial mismatches were ignored, increase serial weight
    // If color was too strict, decrease color weight

    // For now, apply a general conservative adjustment
    const totalWeight = Object.values(weights).reduce((a, b) => a + b, 0);
    const avgWeight = totalWeight / Object.keys(weights).length;

    // Normalize weights slightly toward average to reduce outlier impact
    Object.keys(weights).forEach((key) => {
      const currentWeight = weights[key];
      const adjustment = (avgWeight - currentWeight) * 0.1;
      weights[key] = Math.max(0, Math.min(0.5, currentWeight + adjustment));
    });

    // Renormalize to sum to 1.0
    const newTotal = Object.values(weights).reduce((a, b) => a + b, 0);
    Object.keys(weights).forEach((key) => {
      weights[key] /= newTotal;
    });
  }

  /**
   * Get performance metrics for a category
   */
  private async getCategoryPerformance(
    category: ItemCategory,
  ): Promise<CategoryPerformance> {
    const thirtyDaysAgo = new Date();
    thirtyDaysAgo.setDate(thirtyDaysAgo.getDate() - 30);

    const disputes = await this.prisma.disputeLearning.findMany({
      where: {
        category,
        createdAt: { gte: thirtyDaysAgo },
      },
    });

    const feedback = await this.prisma.disputeFeedback.findMany({
      where: {
        category,
        createdAt: { gte: thirtyDaysAgo },
      },
    });

    const totalDisputes = disputes.length;
    const falsePositives = disputes.filter(
      (d) =>
        !d.wasCorrect && d.aiDecision === DisputeResolution.BUYER_FULL_REFUND,
    ).length;
    const falseNegatives = disputes.filter(
      (d) =>
        !d.wasCorrect && d.aiDecision === DisputeResolution.SELLER_KEEPS_FUNDS,
    ).length;
    const appealReversals = disputes.filter((d) => d.appealSuccessful).length;
    const avgConfidence =
      disputes.length > 0
        ? disputes.reduce((sum, d) => sum + d.aiConfidence, 0) / disputes.length
        : 0;
    const avgUserSatisfaction =
      feedback.length > 0
        ? feedback.reduce((sum, f) => sum + f.rating, 0) / feedback.length
        : 5; // Default to 5 if no feedback

    return {
      category,
      totalDisputes,
      falsePositives,
      falseNegatives,
      appealReversals,
      avgConfidence,
      avgUserSatisfaction,
    };
  }

  /**
   * Record adjustment for audit trail
   */
  private recordAdjustment(
    category: ItemCategory,
    component: string,
    originalWeight: number,
    adjustedWeight: number,
    reason: string,
  ): void {
    this.adjustmentHistory.push({
      category,
      component,
      originalWeight,
      adjustedWeight,
      reason,
      adjustedAt: new Date(),
    });

    this.logger.log(
      `Adjusted ${category}.${component}: ${originalWeight.toFixed(3)} -> ${adjustedWeight.toFixed(3)} (${reason})`,
    );
  }

  /**
   * Get adjustment history for reporting
   */
  getAdjustmentHistory(): ThresholdAdjustment[] {
    return [...this.adjustmentHistory];
  }

  /**
   * Get current state of all adjusted thresholds
   */
  getCurrentAdjustments(): Record<string, any> {
    const result: Record<string, any> = {};

    this.adjustedThresholds.forEach((threshold, category) => {
      result[category] = {
        threshold,
        weights: this.adjustedWeights.get(category),
        adjustedFrom: MATCH_THRESHOLDS[category],
      };
    });

    return result;
  }

  /**
   * Reset thresholds to defaults (admin action)
   */
  resetToDefaults(category?: ItemCategory): void {
    if (category) {
      if (MATCH_THRESHOLDS[category]) {
        this.adjustedThresholds.set(category, {
          ...MATCH_THRESHOLDS[category],
        });
      }
      if (FINGERPRINT_WEIGHTS[category]) {
        this.adjustedWeights.set(category, {
          ...FINGERPRINT_WEIGHTS[category],
        });
      }
      this.logger.log(`Reset ${category} thresholds to defaults`);
    } else {
      this.initializeThresholds();
      this.logger.log('Reset all thresholds to defaults');
    }
  }
}
