import { Injectable, Logger, BadRequestException } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { EscrowService } from '../escrow/escrow.service';
import { ChatService } from '../chat/chat.service';
import { AccountingService } from '../accounting/accounting.service';
import {
  EscrowStatus,
  DisputeResolution,
  TransactionType,
  EntryType,
} from '@prisma/client';
import { Decimal } from '@prisma/client/runtime/library';

/**
 * Partial Release Service
 *
 * Handles edge cases for partially fulfilled escrows or damaged goods.
 * Defines clear partial-release rules and automatic escalation.
 */

export class PartialReleaseRequest {
  escrowId!: string;
  disputeId!: string;
  buyerPercentage!: number; // 0-100
  sellerPercentage!: number; // 0-100
  reason!: string;
  evidenceIds?: string[];
}

export interface PartialReleaseResult {
  success: boolean;
  buyerAmount: number;
  sellerAmount: number;
  platformFee: number;
  transactionIds: string[];
}

export class DamageAssessment {
  disputeId!: string;
  damageLevel!: 'NONE' | 'MINOR' | 'MODERATE' | 'SEVERE' | 'TOTAL_LOSS';
  estimatedValue!: number; // Remaining value of item
  originalValue!: number;
  assessmentNotes!: string;
  photoEvidence!: string[];
}

export interface EscalationReason {
  code: string;
  description: string;
  priority: 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL';
}

@Injectable()
export class PartialReleaseService {
  private readonly logger = new Logger(PartialReleaseService.name);

  // Pre-defined split ratios for common scenarios
  private readonly DAMAGE_SPLITS: Record<
    string,
    { buyer: number; seller: number }
  > = {
    NONE: { buyer: 0, seller: 100 },
    MINOR: { buyer: 10, seller: 90 },
    MODERATE: { buyer: 40, seller: 60 },
    SEVERE: { buyer: 70, seller: 30 },
    TOTAL_LOSS: { buyer: 100, seller: 0 },
  };

  // Escalation triggers
  private readonly ESCALATION_TRIGGERS: EscalationReason[] = [
    {
      code: 'MISSING_EVIDENCE',
      description: 'Required evidence not provided',
      priority: 'MEDIUM',
    },
    {
      code: 'CONFLICTING_EVIDENCE',
      description: 'Evidence from parties contradicts',
      priority: 'HIGH',
    },
    {
      code: 'HIGH_VALUE',
      description: 'Transaction exceeds auto-resolution limit',
      priority: 'HIGH',
    },
    {
      code: 'REPEAT_DISPUTER',
      description: 'Party has excessive dispute history',
      priority: 'MEDIUM',
    },
    {
      code: 'FRAUD_SUSPECTED',
      description: 'Potential fraud indicators detected',
      priority: 'CRITICAL',
    },
    {
      code: 'INCONCLUSIVE_AI',
      description: 'AI confidence below threshold',
      priority: 'MEDIUM',
    },
    {
      code: 'PARTIAL_DELIVERY',
      description: 'Some items delivered, others missing',
      priority: 'MEDIUM',
    },
    {
      code: 'MIXED_CONDITION',
      description: 'Some items damaged, others intact',
      priority: 'MEDIUM',
    },
  ];

  constructor(
    private prisma: PrismaService,
    private escrowService: EscrowService,
    private chatService: ChatService,
    private accounting: AccountingService,
  ) {}

  /**
   * Execute partial release of escrow funds using proper double-entry accounting
   *
   * SECURITY: Uses AccountingService for ACID compliance, idempotency, and audit trail
   */
  async executePartialRelease(
    request: PartialReleaseRequest,
    adminId: string,
  ): Promise<PartialReleaseResult> {
    // Validate percentages
    if (request.buyerPercentage + request.sellerPercentage !== 100) {
      throw new BadRequestException(
        'Buyer and seller percentages must sum to 100',
      );
    }

    if (request.buyerPercentage < 0 || request.sellerPercentage < 0) {
      throw new BadRequestException('Percentages cannot be negative');
    }

    // Get dispute and escrow
    const dispute = await this.prisma.advancedDispute.findUnique({
      where: { id: request.disputeId },
      include: {
        escrow: {
          include: {
            holdAccount: true,
            buyer: true,
            seller: true,
            chat: true,
          },
        },
      },
    });

    if (!dispute) {
      throw new BadRequestException('Dispute not found');
    }

    if (dispute.escrow.status !== EscrowStatus.DISPUTED) {
      throw new BadRequestException(
        'Escrow must be in DISPUTED status for partial release',
      );
    }

    const escrowAmount = new Decimal(dispute.escrow.amount);
    const fee = new Decimal(dispute.escrow.fee);
    const totalHeld = escrowAmount.plus(fee);

    // Calculate amounts (as Decimal for precision)
    const buyerAmount = escrowAmount
      .times(request.buyerPercentage)
      .dividedBy(100);
    const sellerAmount = escrowAmount
      .times(request.sellerPercentage)
      .dividedBy(100);

    // Platform keeps full fee on partial release
    const platformFee = fee;

    const transactionIds: string[] = [];

    this.logger.log(
      `Starting partial release: Dispute ${request.disputeId}, Buyer: ${request.buyerPercentage}%, Seller: ${request.sellerPercentage}%`,
    );

    try {
      // Get accounts (outside transaction to validate first)
      const buyerWallet = await this.prisma.account.findFirst({
        where: {
          userId: dispute.escrow.buyerId,
          type: 'LIABILITY',
          isActive: true,
        },
      });
      const sellerWallet = await this.prisma.account.findFirst({
        where: {
          userId: dispute.escrow.sellerId,
          type: 'LIABILITY',
          isActive: true,
        },
      });
      const platformAccount = await this.prisma.account.findUnique({
        where: { code: 'PLATFORM_FEES' },
      });

      if (
        !buyerWallet ||
        !sellerWallet ||
        !platformAccount ||
        !dispute.escrow.holdAccount
      ) {
        throw new BadRequestException('Required accounts not found');
      }

      // CRITICAL: Create accounting transactions with proper double-entry
      // Each transaction is atomic with idempotency protection via AccountingService

      // 1. Transfer to buyer (if any)
      if (buyerAmount.greaterThan(0)) {
        const buyerTx = await this.accounting.createTransaction(
          `partial-release-buyer-${dispute.escrowId}`,
          {
            type: TransactionType.ESCROW_REFUND,
            description: `Partial refund (${request.buyerPercentage}%) - Dispute ${dispute.id}`,
            amount: buyerAmount,
            fee: new Decimal(0),
            userId: dispute.escrow.buyerId,
            escrowId: dispute.escrowId,
            metadata: {
              disputeId: dispute.id,
              disputeReason: request.reason,
              splitPercentage: request.buyerPercentage,
              approvedBy: adminId,
            },
          },
          [
            {
              accountId: dispute.escrow.holdAccount.id,
              entryType: EntryType.DEBIT,
              amount: buyerAmount,
              description: `Partial release to buyer (${request.buyerPercentage}%)`,
            },
            {
              accountId: buyerWallet.id,
              entryType: EntryType.CREDIT,
              amount: buyerAmount,
              description: `Partial refund - Dispute resolved`,
            },
          ],
        );
        transactionIds.push(buyerTx.id);
        this.logger.log(
          `Buyer transfer completed: ${buyerAmount.toString()} GHS`,
        );
      }

      // 2. Transfer to seller (if any)
      if (sellerAmount.greaterThan(0)) {
        const sellerTx = await this.accounting.createTransaction(
          `partial-release-seller-${dispute.escrowId}`,
          {
            type: TransactionType.ESCROW_RELEASE,
            description: `Partial release (${request.sellerPercentage}%) - Dispute ${dispute.id}`,
            amount: sellerAmount,
            fee: new Decimal(0),
            userId: dispute.escrow.sellerId,
            escrowId: dispute.escrowId,
            metadata: {
              disputeId: dispute.id,
              disputeReason: request.reason,
              splitPercentage: request.sellerPercentage,
              approvedBy: adminId,
            },
          },
          [
            {
              accountId: dispute.escrow.holdAccount.id,
              entryType: EntryType.DEBIT,
              amount: sellerAmount,
              description: `Partial release to seller (${request.sellerPercentage}%)`,
            },
            {
              accountId: sellerWallet.id,
              entryType: EntryType.CREDIT,
              amount: sellerAmount,
              description: `Partial payment - Dispute resolved`,
            },
          ],
        );
        transactionIds.push(sellerTx.id);
        this.logger.log(
          `Seller transfer completed: ${sellerAmount.toString()} GHS`,
        );
      }

      // 3. Transfer platform fee
      if (platformFee.greaterThan(0)) {
        const feeTx = await this.accounting.createTransaction(
          `partial-release-fee-${dispute.escrowId}`,
          {
            type: TransactionType.FEE_CHARGE,
            description: `Platform fee - Dispute ${dispute.id}`,
            amount: new Decimal(0),
            fee: platformFee,
            userId: dispute.escrow.sellerId, // Attribute to seller
            escrowId: dispute.escrowId,
            metadata: {
              disputeId: dispute.id,
              approvedBy: adminId,
            },
          },
          [
            {
              accountId: dispute.escrow.holdAccount.id,
              entryType: EntryType.DEBIT,
              amount: platformFee,
              description: 'Platform fee for dispute resolution',
            },
            {
              accountId: platformAccount.id,
              entryType: EntryType.CREDIT,
              amount: platformFee,
              description: 'Platform fee revenue',
            },
          ],
        );
        transactionIds.push(feeTx.id);
        this.logger.log(
          `Platform fee collected: ${platformFee.toString()} GHS`,
        );
      }

      // 4. Update escrow and dispute status atomically
      await this.prisma.$transaction([
        this.prisma.escrow.update({
          where: { id: dispute.escrowId },
          data: {
            status: EscrowStatus.COMPLETED,
            completedAt: new Date(),
          },
        }),
        this.prisma.advancedDispute.update({
          where: { id: request.disputeId },
          data: {
            status: 'RESOLVED_SPLIT',
            resolution: DisputeResolution.SPLIT_FUNDS,
            resolvedAt: new Date(),
            decidedBy: adminId,
            resolutionNote: request.reason,
            refundAmount: buyerAmount,
          },
        }),
        this.prisma.partialRelease.create({
          data: {
            disputeId: request.disputeId,
            escrowId: dispute.escrowId,
            buyerPercentage: request.buyerPercentage,
            sellerPercentage: request.sellerPercentage,
            buyerAmount: buyerAmount.toNumber(),
            sellerAmount: sellerAmount.toNumber(),
            platformFee: platformFee.toNumber(),
            reason: request.reason,
            evidenceIds: request.evidenceIds || [],
            approvedBy: adminId,
          },
        }),
      ]);

      // Notify parties via chat
      if (dispute.escrow.chat) {
        await this.chatService.injectSystemMessage({
          chatId: dispute.escrow.chat.id,
          content: `Dispute resolved with split payment: Buyer receives ${buyerAmount.toFixed(2)} GHS (${request.buyerPercentage}%), Seller receives ${sellerAmount.toFixed(2)} GHS (${request.sellerPercentage}%). Platform fee: ${platformFee.toFixed(2)} GHS.`,
        });
      }

      this.logger.log(
        `✅ Partial release completed successfully: ${request.disputeId}`,
      );
      this.logger.log(
        `   Buyer: ${buyerAmount.toString()} GHS (${request.buyerPercentage}%)`,
      );
      this.logger.log(
        `   Seller: ${sellerAmount.toString()} GHS (${request.sellerPercentage}%)`,
      );
      this.logger.log(`   Fee: ${platformFee.toString()} GHS`);
      this.logger.log(`   Transactions: ${transactionIds.join(', ')}`);

      return {
        success: true,
        buyerAmount: buyerAmount.toNumber(),
        sellerAmount: sellerAmount.toNumber(),
        platformFee: platformFee.toNumber(),
        transactionIds,
      };
    } catch (error) {
      this.logger.error(`❌ Partial release failed: ${error.message}`, {
        disputeId: request.disputeId,
        escrowId: dispute.escrowId,
        error: error.stack,
      });
      throw error;
    }
  }

  /**
   * Assess damage and suggest split ratio
   */
  async assessDamageAndSuggestSplit(assessment: DamageAssessment): Promise<{
    suggestedBuyerPercent: number;
    suggestedSellerPercent: number;
    rationale: string;
  }> {
    const split = this.DAMAGE_SPLITS[assessment.damageLevel];

    // Adjust based on value comparison
    let adjustedBuyer = split.buyer;
    let adjustedSeller = split.seller;

    if (assessment.estimatedValue > 0 && assessment.originalValue > 0) {
      const valueRatio = assessment.estimatedValue / assessment.originalValue;

      // If item still has significant value, seller gets more
      if (valueRatio > 0.7 && assessment.damageLevel !== 'NONE') {
        adjustedSeller = Math.min(90, adjustedSeller + 10);
        adjustedBuyer = 100 - adjustedSeller;
      }

      // If item has little value, buyer gets more
      if (valueRatio < 0.3 && assessment.damageLevel !== 'TOTAL_LOSS') {
        adjustedBuyer = Math.max(60, adjustedBuyer + 10);
        adjustedSeller = 100 - adjustedBuyer;
      }
    }

    // Store assessment
    await this.prisma.damageAssessment.create({
      data: {
        disputeId: assessment.disputeId,
        damageLevel: assessment.damageLevel,
        estimatedValue: assessment.estimatedValue,
        originalValue: assessment.originalValue,
        valueRetained:
          assessment.originalValue > 0
            ? assessment.estimatedValue / assessment.originalValue
            : 0,
        assessmentNotes: assessment.assessmentNotes,
        photoEvidence: assessment.photoEvidence,
        suggestedBuyerPercent: adjustedBuyer,
        suggestedSellerPercent: adjustedSeller,
      },
    });

    return {
      suggestedBuyerPercent: adjustedBuyer,
      suggestedSellerPercent: adjustedSeller,
      rationale: `Based on ${assessment.damageLevel.toLowerCase()} damage assessment. Item retained ${((assessment.estimatedValue / assessment.originalValue) * 100).toFixed(0)}% of original value.`,
    };
  }

  /**
   * Check if dispute should be escalated
   */
  async checkEscalationTriggers(disputeId: string): Promise<{
    shouldEscalate: boolean;
    reasons: EscalationReason[];
  }> {
    const dispute = await this.prisma.advancedDispute.findUnique({
      where: { id: disputeId },
      include: {
        escrow: true,
        evidences: true,
      },
    });

    if (!dispute) {
      throw new BadRequestException('Dispute not found');
    }

    const reasons: EscalationReason[] = [];

    // Check missing evidence
    if (dispute.evidences.length === 0) {
      reasons.push(
        this.ESCALATION_TRIGGERS.find((t) => t.code === 'MISSING_EVIDENCE')!,
      );
    }

    // Check high value (> 500 GHS)
    if (dispute.escrow.amount.toNumber() > 500) {
      reasons.push(
        this.ESCALATION_TRIGGERS.find((t) => t.code === 'HIGH_VALUE')!,
      );
    }

    // Check AI confidence
    if (dispute.aiConfidence && dispute.aiConfidence < 0.7) {
      reasons.push(
        this.ESCALATION_TRIGGERS.find((t) => t.code === 'INCONCLUSIVE_AI')!,
      );
    }

    // Check fraud evidence
    const fraudEvidence = dispute.sellerFraudEvidence as any;
    const collusionEvidence = dispute.riderCollusionEvidence as any;

    if (
      (fraudEvidence?.fraudScore > 0.5 && fraudEvidence?.fraudScore < 0.7) ||
      (collusionEvidence?.collusionScore > 0.5 &&
        collusionEvidence?.collusionScore < 0.8)
    ) {
      reasons.push(
        this.ESCALATION_TRIGGERS.find((t) => t.code === 'FRAUD_SUSPECTED')!,
      );
    }

    // Check dispute history
    const buyerDisputes = await this.prisma.advancedDispute.count({
      where: { raisedBy: dispute.raisedBy },
    });
    const sellerDisputes = await this.prisma.advancedDispute.count({
      where: { raisedBy: dispute.respondent },
    });

    if (buyerDisputes > 5 || sellerDisputes > 5) {
      reasons.push(
        this.ESCALATION_TRIGGERS.find((t) => t.code === 'REPEAT_DISPUTER')!,
      );
    }

    const shouldEscalate = reasons.length > 0;

    if (shouldEscalate) {
      // Auto-escalate the dispute
      await this.escalateDispute(disputeId, reasons);
    }

    return { shouldEscalate, reasons };
  }

  /**
   * Escalate dispute to human agent
   */
  async escalateDispute(
    disputeId: string,
    reasons: EscalationReason[],
  ): Promise<void> {
    const highestPriority = reasons.reduce(
      (highest, reason) => {
        const priorityOrder = { LOW: 0, MEDIUM: 1, HIGH: 2, CRITICAL: 3 };
        return priorityOrder[reason.priority] > priorityOrder[highest]
          ? reason.priority
          : highest;
      },
      'LOW' as 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL',
    );

    await this.prisma.advancedDispute.update({
      where: { id: disputeId },
      data: {
        tier: 'ESCALATED',
        resolution: DisputeResolution.ESCALATED_TO_AGENT,
        resolutionNote: `Auto-escalated: ${reasons.map((r) => r.description).join('; ')}`,
      },
    });

    // Create escalation record
    await this.prisma.disputeEscalation.create({
      data: {
        disputeId,
        reasons: reasons.map((r) => r.code),
        priority: highestPriority,
        status: 'PENDING_ASSIGNMENT',
      },
    });

    this.logger.warn(
      `Dispute ${disputeId} escalated: ${reasons.map((r) => r.code).join(', ')}`,
    );
  }

  /**
   * Get predefined split options for UI
   */
  getSplitOptions(): { label: string; buyer: number; seller: number }[] {
    return [
      { label: 'Full Refund to Buyer', buyer: 100, seller: 0 },
      { label: 'Full Release to Seller', buyer: 0, seller: 100 },
      { label: 'Equal Split (50/50)', buyer: 50, seller: 50 },
      { label: 'Minor Damage (10/90)', buyer: 10, seller: 90 },
      { label: 'Moderate Damage (40/60)', buyer: 40, seller: 60 },
      { label: 'Severe Damage (70/30)', buyer: 70, seller: 30 },
      { label: 'Partial Delivery (25/75)', buyer: 25, seller: 75 },
    ];
  }
}
