import { Injectable, Logger, NotFoundException } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { ItemCategory } from '@prisma/client';
import { AdaptiveThresholdService } from './adaptive-threshold.service';

/**
 * User Feedback Loop Service
 *
 * Captures user satisfaction after dispute resolution to fine-tune AI decision weighting.
 * Feedback is used to improve future dispute resolutions.
 */

export class DisputeFeedbackDto {
  disputeId!: string;
  rating!: number; // 1-5 stars
  fairnessRating!: number; // 1-5 how fair was the decision
  speedRating!: number; // 1-5 how fast was resolution
  communicationRating!: number; // 1-5 clarity of communication
  comments?: string;
  wouldUseAgain!: boolean;
  suggestedImprovement?: string;
}

export interface FeedbackSummary {
  totalFeedback: number;
  avgRating: number;
  avgFairness: number;
  avgSpeed: number;
  avgCommunication: number;
  wouldUseAgainPercent: number;
  byCategory: Record<
    string,
    {
      count: number;
      avgRating: number;
    }
  >;
  recentTrend: 'improving' | 'declining' | 'stable';
}

@Injectable()
export class DisputeFeedbackService {
  private readonly logger = new Logger(DisputeFeedbackService.name);

  constructor(
    private prisma: PrismaService,
    private adaptiveThreshold: AdaptiveThresholdService,
  ) {}

  /**
   * Submit feedback for a resolved dispute
   */
  async submitFeedback(
    userId: string,
    feedback: DisputeFeedbackDto,
  ): Promise<{ success: boolean; message: string }> {
    // Verify dispute exists and user was a party
    const dispute = await this.prisma.advancedDispute.findUnique({
      where: { id: feedback.disputeId },
      include: { escrow: true },
    });

    if (!dispute) {
      throw new NotFoundException('Dispute not found');
    }

    // Only allow feedback from parties involved
    if (dispute.raisedBy !== userId && dispute.respondent !== userId) {
      throw new Error('Only dispute parties can submit feedback');
    }

    // Check if feedback already submitted
    const existing = await this.prisma.disputeFeedback.findFirst({
      where: {
        disputeId: feedback.disputeId,
        userId,
      },
    });

    if (existing) {
      // Update existing feedback
      await this.prisma.disputeFeedback.update({
        where: { id: existing.id },
        data: {
          rating: feedback.rating,
          fairnessRating: feedback.fairnessRating,
          speedRating: feedback.speedRating,
          communicationRating: feedback.communicationRating,
          comments: feedback.comments,
          wouldUseAgain: feedback.wouldUseAgain,
          suggestedImprovement: feedback.suggestedImprovement,
          updatedAt: new Date(),
        },
      });

      return { success: true, message: 'Feedback updated successfully' };
    }

    // Get category from verification evidence
    const category =
      (dispute.verificationEvidence as any)?.itemCategory || ItemCategory.OTHER;

    // Create new feedback
    await this.prisma.disputeFeedback.create({
      data: {
        disputeId: feedback.disputeId,
        userId,
        category,
        rating: feedback.rating,
        fairnessRating: feedback.fairnessRating,
        speedRating: feedback.speedRating,
        communicationRating: feedback.communicationRating,
        comments: feedback.comments,
        wouldUseAgain: feedback.wouldUseAgain,
        suggestedImprovement: feedback.suggestedImprovement,
        resolution: dispute.resolution,
        aiConfidence: dispute.aiConfidence,
        wasAppealed: false, // Will be updated if appeal happens
      },
    });

    // If rating is low, log for review
    if (feedback.rating <= 2) {
      this.logger.warn(
        `Low feedback rating for dispute ${feedback.disputeId}: ${feedback.rating}/5`,
      );
      await this.flagForReview(feedback.disputeId, userId, feedback);
    }

    // Trigger adaptive threshold update if needed
    if (feedback.fairnessRating <= 2) {
      await this.processLowFairnessFeedback(feedback.disputeId, category);
    }

    return { success: true, message: 'Feedback submitted successfully' };
  }

  /**
   * Flag dispute for manual review based on poor feedback
   */
  private async flagForReview(
    disputeId: string,
    userId: string,
    feedback: DisputeFeedbackDto,
  ): Promise<void> {
    await this.prisma.disputeReviewFlag.create({
      data: {
        disputeId,
        flaggedBy: userId,
        reason: 'LOW_FEEDBACK_RATING',
        details: {
          rating: feedback.rating,
          fairness: feedback.fairnessRating,
          comments: feedback.comments,
        },
        priority: feedback.rating === 1 ? 'HIGH' : 'MEDIUM',
        status: 'PENDING',
      },
    });
  }

  /**
   * Process low fairness feedback for AI learning
   */
  private async processLowFairnessFeedback(
    disputeId: string,
    category: ItemCategory,
  ): Promise<void> {
    const dispute = await this.prisma.advancedDispute.findUnique({
      where: { id: disputeId },
    });

    if (!dispute || !dispute.resolution || !dispute.aiConfidence) return;

    // Record as potential false positive/negative for adaptive learning
    await this.adaptiveThreshold.recordDisputeOutcome(
      disputeId,
      category,
      dispute.resolution,
      dispute.resolution, // Same since not appealed
      dispute.aiConfidence,
      false,
      false,
    );
  }

  /**
   * Get feedback summary for reporting
   */
  async getFeedbackSummary(
    startDate?: Date,
    endDate?: Date,
  ): Promise<FeedbackSummary> {
    const where: any = {};
    if (startDate || endDate) {
      where.createdAt = {};
      if (startDate) where.createdAt.gte = startDate;
      if (endDate) where.createdAt.lte = endDate;
    }

    const feedback = await this.prisma.disputeFeedback.findMany({ where });

    if (feedback.length === 0) {
      return {
        totalFeedback: 0,
        avgRating: 0,
        avgFairness: 0,
        avgSpeed: 0,
        avgCommunication: 0,
        wouldUseAgainPercent: 0,
        byCategory: {},
        recentTrend: 'stable',
      };
    }

    const totalFeedback = feedback.length;
    const avgRating =
      feedback.reduce((sum, f) => sum + f.rating, 0) / totalFeedback;
    const avgFairness =
      feedback.reduce((sum, f) => sum + f.fairnessRating, 0) / totalFeedback;
    const avgSpeed =
      feedback.reduce((sum, f) => sum + f.speedRating, 0) / totalFeedback;
    const avgCommunication =
      feedback.reduce((sum, f) => sum + f.communicationRating, 0) /
      totalFeedback;
    const wouldUseAgainPercent =
      (feedback.filter((f) => f.wouldUseAgain).length / totalFeedback) * 100;

    // Group by category
    const byCategory: Record<string, { count: number; avgRating: number }> = {};
    const categoryGroups = feedback.reduce(
      (acc, f) => {
        const cat = f.category || 'OTHER';
        if (!acc[cat]) acc[cat] = [];
        acc[cat].push(f);
        return acc;
      },
      {} as Record<string, typeof feedback>,
    );

    Object.entries(categoryGroups).forEach(([cat, items]) => {
      byCategory[cat] = {
        count: items.length,
        avgRating: items.reduce((sum, f) => sum + f.rating, 0) / items.length,
      };
    });

    // Calculate recent trend
    const recentTrend = await this.calculateTrend();

    return {
      totalFeedback,
      avgRating,
      avgFairness,
      avgSpeed,
      avgCommunication,
      wouldUseAgainPercent,
      byCategory,
      recentTrend,
    };
  }

  /**
   * Calculate feedback trend (last 7 days vs previous 7 days)
   */
  private async calculateTrend(): Promise<
    'improving' | 'declining' | 'stable'
  > {
    const now = new Date();
    const sevenDaysAgo = new Date(now.getTime() - 7 * 24 * 60 * 60 * 1000);
    const fourteenDaysAgo = new Date(now.getTime() - 14 * 24 * 60 * 60 * 1000);

    const recentFeedback = await this.prisma.disputeFeedback.findMany({
      where: { createdAt: { gte: sevenDaysAgo } },
    });

    const previousFeedback = await this.prisma.disputeFeedback.findMany({
      where: {
        createdAt: {
          gte: fourteenDaysAgo,
          lt: sevenDaysAgo,
        },
      },
    });

    if (recentFeedback.length < 3 || previousFeedback.length < 3) {
      return 'stable';
    }

    const recentAvg =
      recentFeedback.reduce((sum, f) => sum + f.rating, 0) /
      recentFeedback.length;
    const previousAvg =
      previousFeedback.reduce((sum, f) => sum + f.rating, 0) /
      previousFeedback.length;

    const diff = recentAvg - previousAvg;
    if (diff > 0.3) return 'improving';
    if (diff < -0.3) return 'declining';
    return 'stable';
  }

  /**
   * Get feedback for a specific dispute
   */
  async getDisputeFeedback(disputeId: string): Promise<any[]> {
    return this.prisma.disputeFeedback.findMany({
      where: { disputeId },
    });
  }

  /**
   * Get improvement suggestions from feedback
   */
  async getImprovementSuggestions(limit = 20): Promise<string[]> {
    const feedback = await this.prisma.disputeFeedback.findMany({
      where: {
        suggestedImprovement: { not: null },
      },
      orderBy: { createdAt: 'desc' },
      take: limit,
      select: { suggestedImprovement: true },
    });

    return feedback
      .map((f) => f.suggestedImprovement)
      .filter((s): s is string => s !== null);
  }
}
