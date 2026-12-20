import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { EscrowService } from '../escrow/escrow.service';
import { ChatService } from '../chat/chat.service';
import {
  DisputeStatus,
  DisputeResolution,
  DisputeTier,
  DisputeCategory,
  ItemCategory,
  UserRole,
  MessageType,
  AdvancedDispute,
} from '@prisma/client';
import { MATCH_THRESHOLDS } from './constants/thresholds';

export interface AIResolution {
  decision: DisputeResolution;
  confidence: number;
  reason: string;
  refundAmount: number | 'FULL';
  loser: 'buyer' | 'seller';
  fee: number;
  escalateToTier?: DisputeTier;
}

@Injectable()
export class AIResolverService {
  private readonly logger = new Logger(AIResolverService.name);

  // Deliberation period (2 hours)
  private readonly DELIBERATION_HOURS = 2;

  // Dispute fee
  private readonly DISPUTE_FEE = 5; // GHS

  // Confidence threshold for auto-resolution
  private readonly AUTO_RESOLVE_CONFIDENCE = 0.7;

  constructor(
    private prisma: PrismaService,
    private escrowService: EscrowService,
    private chat: ChatService,
  ) {}

  /**
   * Create auto-dispute from verification failure
   */
  async createAutoDispute(
    escrowId: string,
    verificationId: string,
    verificationEvidence: unknown,
    sellerFraudEvidence: unknown,
    riderCollusionEvidence: unknown,
  ): Promise<AdvancedDispute> {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: { chat: true },
    });

    if (!escrow) {
      throw new Error(`Escrow not found: ${escrowId}`);
    }

    const now = new Date();
    const deliberationEnds = new Date(
      now.getTime() + this.DELIBERATION_HOURS * 60 * 60 * 1000,
    );

    // Create dispute with 2-hour deliberation period
    const dispute = await this.prisma.advancedDispute.create({
      data: {
        escrowId,
        verificationId,
        raisedBy: 'SYSTEM',
        raisedByRole: UserRole.BUYER, // System raises on behalf of buyer
        respondent: escrow.sellerId,
        tier: DisputeTier.AUTO,
        category: DisputeCategory.ITEM_NOT_AS_DESCRIBED,
        reason: 'Item verification failed after 3 attempts',
        autoRaised: true,
        status: DisputeStatus.UNDER_REVIEW,
        verificationEvidence: verificationEvidence as object,
        sellerFraudEvidence: sellerFraudEvidence as object,
        riderCollusionEvidence: riderCollusionEvidence as object,
        deliberationStarted: now,
        deliberationEnds,
        evidenceDeadline: deliberationEnds,
        resolutionDeadline: deliberationEnds,
        disputeFee: this.DISPUTE_FEE,
      },
    });

    // Update verification to link dispute
    await this.prisma.itemVerification.update({
      where: { id: verificationId },
      data: {
        autoDisputeRaised: true,
        disputeId: dispute.id,
      },
    });

    // Update escrow status
    await this.prisma.escrow.update({
      where: { id: escrowId },
      data: { status: 'DISPUTED' },
    });

    // Notify parties via chat
    if (escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: escrow.chat.id,
        content: `🔍 Auto-dispute raised: Item verification failed. Our AI system is analyzing the evidence. Decision will be made in ${this.DELIBERATION_HOURS} hours.`,
        type: MessageType.ESCROW_EVENT,
        metadata: {
          escrowId,
          disputeId: dispute.id,
          tier: 'AUTO',
          deliberationEnds: deliberationEnds.toISOString(),
        },
      });
    }

    this.logger.log(
      `Auto-dispute ${dispute.id} created for escrow ${escrowId}. ` +
        `Deliberation ends at ${deliberationEnds.toISOString()}`,
    );

    return dispute;
  }

  /**
   * Process disputes ready for AI resolution (2hr deliberation passed)
   */
  @Cron(CronExpression.EVERY_5_MINUTES)
  async processScheduledResolutions(): Promise<void> {
    const ready = await this.prisma.advancedDispute.findMany({
      where: {
        status: DisputeStatus.UNDER_REVIEW,
        deliberationEnds: { lte: new Date() },
        aiDeliberated: false,
        tier: DisputeTier.AUTO,
      },
      include: {
        escrow: { include: { chat: true } },
      },
    });

    this.logger.log(
      `Processing ${ready.length} disputes ready for AI resolution`,
    );

    for (const dispute of ready) {
      try {
        await this.resolveDisputeWithAI(dispute as any);
      } catch (error) {
        this.logger.error(`Failed to resolve dispute ${dispute.id}: ${error}`);
      }
    }
  }

  /**
   * Resolve dispute using AI logic
   */
  private async resolveDisputeWithAI(
    dispute: AdvancedDispute & {
      escrow: { id: string; amount: any; chat: { id: string } | null };
    },
  ): Promise<void> {
    const resolution = await this.decideVerificationDispute(dispute);

    if (resolution.decision === DisputeResolution.ESCALATED_TO_AGENT) {
      // Escalate to fast-track
      await this.escalateDispute(dispute, resolution);
      return;
    }

    // Execute resolution
    await this.executeResolution(dispute, resolution);

    // Update dispute record
    await this.prisma.advancedDispute.update({
      where: { id: dispute.id },
      data: {
        status:
          resolution.decision === DisputeResolution.BUYER_FULL_REFUND
            ? DisputeStatus.RESOLVED_BUYER
            : DisputeStatus.RESOLVED_SELLER,
        resolution: resolution.decision,
        resolutionNote: resolution.reason,
        decidedBy: 'AI',
        aiConfidence: resolution.confidence,
        aiDeliberated: true,
        resolvedAt: new Date(),
        refundAmount:
          resolution.refundAmount === 'FULL'
            ? dispute.escrow.amount
            : resolution.refundAmount,
        feePayedBy: resolution.loser,
      },
    });

    // Notify parties
    if (dispute.escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: dispute.escrow.chat.id,
        content: `✅ Dispute resolved by AI: ${this.formatResolution(resolution)}`,
        type: MessageType.ESCROW_EVENT,
        metadata: {
          disputeId: dispute.id,
          resolution: resolution.decision,
          confidence: resolution.confidence,
        },
      });
    }

    this.logger.log(
      `Dispute ${dispute.id} resolved: ${resolution.decision} ` +
        `(confidence: ${resolution.confidence.toFixed(2)})`,
    );
  }

  /**
   * AI decision logic with all fraud checks
   */
  async decideVerificationDispute(
    dispute: AdvancedDispute,
  ): Promise<AIResolution> {
    const evidence = dispute.verificationEvidence as Record<string, unknown>;
    const sellerFraud = dispute.sellerFraudEvidence as Record<
      string,
      unknown
    > | null;
    const collusionData = dispute.riderCollusionEvidence as Record<
      string,
      unknown
    > | null;

    let buyerScore = 0;
    let sellerScore = 0;
    const reasons: string[] = [];

    // RULE 1: Seller fraud check (prioritize this)
    if (sellerFraud && (sellerFraud.fraudScore as number) > 0.7) {
      return {
        decision: DisputeResolution.BUYER_FULL_REFUND,
        confidence: 0.95,
        reason: `Seller fraud detected: ${(sellerFraud.fraudReasons as string[]).join(', ')}`,
        refundAmount: 'FULL',
        loser: 'seller',
        fee: this.DISPUTE_FEE,
      };
    }

    // RULE 2: Rider collusion check
    if (collusionData && (collusionData.collusionScore as number) > 0.8) {
      return {
        decision: DisputeResolution.SELLER_KEEPS_FUNDS,
        confidence: 0.92,
        reason: `Buyer-rider collusion detected: ${(collusionData.collusionFlags as string[]).join(', ')}`,
        refundAmount: 0,
        loser: 'buyer',
        fee: this.DISPUTE_FEE,
      };
    }

    // RULE 3: Serial/IMEI mismatch (electronics)
    if (evidence.itemType === 'ELECTRONIC') {
      const sellerSerial = (evidence.sellerBaseline as Record<string, unknown>)
        ?.serialHash;
      const buyerAttempts = evidence.buyerAttempts as Array<
        Record<string, unknown>
      >;
      const buyerFingerprint = buyerAttempts?.[0]?.buyerFingerprint as
        | Record<string, unknown>
        | undefined;
      const buyerSerial = buyerFingerprint?.serialHash;

      if (sellerSerial && buyerSerial && sellerSerial !== buyerSerial) {
        return {
          decision: DisputeResolution.SELLER_KEEPS_FUNDS,
          confidence: 0.95,
          reason:
            'Different device detected (serial/IMEI mismatch) - buyer likely swapped item',
          refundAmount: 0,
          loser: 'buyer',
          fee: this.DISPUTE_FEE,
        };
      }
    }

    // RULE 4: Multi-vector fingerprint analysis
    const finalScore = evidence.finalScore as number;
    const itemCategory = evidence.itemCategory as ItemCategory;
    const threshold = MATCH_THRESHOLDS[itemCategory] || MATCH_THRESHOLDS.OTHER;

    if (finalScore >= threshold.good) {
      sellerScore += 0.8;
      reasons.push('Item fingerprint matches seller baseline');
    } else if (finalScore < threshold.critical) {
      buyerScore += 0.8;
      reasons.push('Item fingerprint does not match seller baseline');
    } else {
      // In between - less certainty
      if (finalScore >= threshold.warning) {
        sellerScore += 0.4;
        reasons.push('Partial match with seller baseline (minor discrepancy)');
      } else {
        buyerScore += 0.5;
        reasons.push('Significant mismatch with seller baseline');
      }
    }

    // RULE 5: Photo forensics
    if (sellerFraud && sellerFraud.photosAuthentic === false) {
      buyerScore += 0.3;
      reasons.push('Seller used fake or stock photos');
    }

    // RULE 6: Historical patterns
    const buyerDisputeRate = await this.getBuyerDisputeRate(dispute.raisedBy);
    if (buyerDisputeRate > 0.3) {
      sellerScore += 0.2;
      reasons.push(
        `Buyer has high dispute rate (${(buyerDisputeRate * 100).toFixed(0)}%)`,
      );
    }

    const sellerDisputeRate = await this.getSellerDisputeRate(
      dispute.respondent,
    );
    if (sellerDisputeRate > 0.3) {
      buyerScore += 0.2;
      reasons.push(
        `Seller has high dispute rate (${(sellerDisputeRate * 100).toFixed(0)}%)`,
      );
    }

    // RULE 7: Collusion indicators (even if not confirmed)
    if (collusionData && (collusionData.collusionScore as number) > 0.5) {
      const collScore = collusionData.collusionScore as number;
      sellerScore += collScore * 0.3;
      reasons.push(
        `Possible collusion indicators (score: ${collScore.toFixed(2)})`,
      );
    }

    // RULE 8: Attempt pattern analysis
    const attempts = evidence.buyerAttempts as Array<Record<string, unknown>>;
    if (attempts && attempts.length > 0) {
      const scores = attempts.map((a) => a.matchScore as number);
      const avgScore = scores.reduce((a, b) => a + b, 0) / scores.length;
      const scoreVariance =
        scores.reduce((sum, s) => sum + Math.pow(s - avgScore, 2), 0) /
        scores.length;

      // High variance = suspicious (manipulating photos)
      if (scoreVariance > 0.1) {
        sellerScore += 0.2;
        reasons.push(
          'Suspicious scanning pattern detected (high score variance)',
        );
      }
    }

    // Calculate final decision
    const totalScore = buyerScore + sellerScore;
    if (totalScore === 0 || Math.abs(buyerScore - sellerScore) < 0.2) {
      // Too close to call - escalate
      return {
        decision: DisputeResolution.ESCALATED_TO_AGENT,
        confidence: 0.5,
        reason: `Insufficient confidence for auto-decision (buyer: ${buyerScore.toFixed(2)}, seller: ${sellerScore.toFixed(2)}). Escalating to agent.`,
        refundAmount: 0,
        loser: 'buyer',
        fee: 0,
        escalateToTier: DisputeTier.FAST_TRACK,
      };
    }

    if (buyerScore > sellerScore) {
      const confidence = buyerScore / totalScore;
      return {
        decision: DisputeResolution.BUYER_FULL_REFUND,
        confidence,
        reason: reasons.join(' | '),
        refundAmount: 'FULL',
        loser: 'seller',
        fee: this.DISPUTE_FEE,
      };
    } else {
      const confidence = sellerScore / totalScore;
      return {
        decision: DisputeResolution.SELLER_KEEPS_FUNDS,
        confidence,
        reason: reasons.join(' | '),
        refundAmount: 0,
        loser: 'buyer',
        fee: this.DISPUTE_FEE,
      };
    }
  }

  /**
   * Execute resolution (fund movements)
   */
  private async executeResolution(
    dispute: AdvancedDispute,
    resolution: AIResolution,
  ): Promise<void> {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: dispute.escrowId },
    });

    if (!escrow) return;

    if (resolution.decision === DisputeResolution.BUYER_FULL_REFUND) {
      // Refund buyer
      await this.escrowService.refundEscrow({
        escrowId: dispute.escrowId,
        reason: `Dispute resolved in buyer favor: ${resolution.reason}`,
      });
    } else if (resolution.decision === DisputeResolution.SELLER_KEEPS_FUNDS) {
      // Release to seller
      await this.escrowService.releaseEscrow(
        { escrowId: dispute.escrowId, pin: '0000' }, // System override
        escrow.buyerId,
      );
    }

    // Note: Dispute fee handling would be done via accounting service
    // For now, we just record the fee in the dispute record
  }

  /**
   * Escalate dispute to human agent
   */
  private async escalateDispute(
    dispute: AdvancedDispute & { escrow: { chat: { id: string } | null } },
    resolution: AIResolution,
  ): Promise<void> {
    await this.prisma.advancedDispute.update({
      where: { id: dispute.id },
      data: {
        tier: resolution.escalateToTier || DisputeTier.FAST_TRACK,
        status: DisputeStatus.ESCALATED,
        resolutionNote: resolution.reason,
        aiConfidence: resolution.confidence,
        aiDeliberated: true,
        // Extend deadlines for human review
        evidenceDeadline: new Date(Date.now() + 24 * 60 * 60 * 1000), // +24h
        resolutionDeadline: new Date(Date.now() + 24 * 60 * 60 * 1000),
      },
    });

    if (dispute.escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: dispute.escrow.chat.id,
        content: `⚠️ Dispute escalated to human review. A support agent will review within 24 hours.`,
        type: MessageType.ESCROW_EVENT,
        metadata: {
          disputeId: dispute.id,
          tier: 'FAST_TRACK',
        },
      });
    }

    this.logger.log(`Dispute ${dispute.id} escalated to FAST_TRACK tier`);
  }

  /**
   * Get buyer's dispute rate
   */
  private async getBuyerDisputeRate(buyerId: string): Promise<number> {
    if (buyerId === 'SYSTEM') return 0;

    const [total, disputed] = await Promise.all([
      this.prisma.escrow.count({
        where: { buyerId, status: { not: 'PENDING' } },
      }),
      this.prisma.escrow.count({
        where: { buyerId, status: 'DISPUTED' },
      }),
    ]);

    return total > 0 ? disputed / total : 0;
  }

  /**
   * Get seller's dispute rate
   */
  private async getSellerDisputeRate(sellerId: string): Promise<number> {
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
   * Format resolution for display
   */
  private formatResolution(resolution: AIResolution): string {
    if (resolution.decision === DisputeResolution.BUYER_FULL_REFUND) {
      return 'Full refund issued to buyer';
    } else if (resolution.decision === DisputeResolution.SELLER_KEEPS_FUNDS) {
      return 'Funds released to seller';
    } else if (resolution.decision === DisputeResolution.SPLIT_FUNDS) {
      return 'Funds split between parties';
    }
    return 'Escalated to human agent';
  }

  /**
   * Manual resolution by admin/agent
   */
  async manualResolve(
    disputeId: string,
    agentId: string,
    decision: DisputeResolution,
    note: string,
    buyerAmount?: number,
    sellerAmount?: number,
  ): Promise<AdvancedDispute> {
    const dispute = await this.prisma.advancedDispute.findUnique({
      where: { id: disputeId },
      include: { escrow: { include: { chat: true } } },
    });

    if (!dispute) {
      throw new Error(`Dispute not found: ${disputeId}`);
    }

    // Execute resolution based on decision
    if (decision === DisputeResolution.BUYER_FULL_REFUND) {
      await this.escrowService.refundEscrow({
        escrowId: dispute.escrowId,
        reason: note,
      });
    } else if (decision === DisputeResolution.SELLER_KEEPS_FUNDS) {
      await this.escrowService.releaseEscrow(
        { escrowId: dispute.escrowId, pin: '0000' },
        dispute.escrow.buyerId,
      );
    }
    // SPLIT_FUNDS would need custom implementation

    // Update dispute
    const updated = await this.prisma.advancedDispute.update({
      where: { id: disputeId },
      data: {
        status:
          decision === DisputeResolution.BUYER_FULL_REFUND
            ? DisputeStatus.RESOLVED_BUYER
            : DisputeStatus.RESOLVED_SELLER,
        resolution: decision,
        resolutionNote: note,
        decidedBy: agentId,
        agentId,
        resolvedAt: new Date(),
        refundAmount: buyerAmount || 0,
      },
    });

    // Notify parties
    if (dispute.escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: dispute.escrow.chat.id,
        content: `✅ Dispute resolved by support agent: ${note}`,
        type: MessageType.ESCROW_EVENT,
        metadata: {
          disputeId,
          resolution: decision,
          agentId,
        },
      });
    }

    this.logger.log(
      `Dispute ${disputeId} manually resolved by agent ${agentId}: ${decision}`,
    );

    return updated;
  }
}
