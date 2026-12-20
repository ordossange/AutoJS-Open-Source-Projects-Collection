import {
  Injectable,
  Logger,
  NotFoundException,
  BadRequestException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { EscrowService } from '../escrow/escrow.service';
import { ChatService } from '../chat/chat.service';
import { EscrowStatus, DisputeStatus, MessageType } from '@prisma/client';

@Injectable()
export class DisputeService {
  private readonly logger = new Logger(DisputeService.name);

  constructor(
    private prisma: PrismaService,
    private escrowService: EscrowService,
    private chat: ChatService,
  ) {}

  /**
   * Open dispute
   */
  async openDispute(
    escrowId: string,
    userId: string,
    reason: string,
    evidence: string[],
  ) {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: { chat: true },
    });

    if (!escrow) {
      throw new NotFoundException(`Escrow not found: ${escrowId}`);
    }

    // Verify user is involved
    if (escrow.buyerId !== userId && escrow.sellerId !== userId) {
      throw new BadRequestException(
        'You are not authorized to dispute this escrow',
      );
    }

    // Verify escrow can be disputed
    if (
      escrow.status !== EscrowStatus.FUNDED &&
      escrow.status !== EscrowStatus.GOODS_DELIVERED
    ) {
      throw new BadRequestException(
        `Escrow cannot be disputed. Current status: ${escrow.status}`,
      );
    }

    // Generate reference
    const reference = `DIS${Date.now().toString(36).toUpperCase()}`;

    // Create dispute
    const dispute = await this.prisma.dispute.create({
      data: {
        reference,
        escrowId,
        initiatedBy: userId,
        reason,
        description: reason,
        evidenceKeys: evidence,
        status: DisputeStatus.OPEN,
      },
    });

    // Update escrow status to DISPUTED
    await this.prisma.escrow.update({
      where: { id: escrowId },
      data: { status: EscrowStatus.DISPUTED },
    });

    // Inject chat message
    if (escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: escrow.chat.id,
        content: `� Dispute opened. Both parties have 24h to submit evidence`,
        type: MessageType.ESCROW_EVENT,
        metadata: {
          escrowId,
          disputeId: dispute.id,
          status: 'DISPUTED',
          reason,
        },
      });
    }

    this.logger.log(
      `Dispute ${dispute.reference} opened for escrow ${escrowId}`,
    );
    return dispute;
  }

  /**
   * Admin resolves dispute
   */
  async resolveDispute(
    disputeId: string,
    decision: 'BUYER_WIN' | 'SELLER_WIN' | 'SPLIT',
    adminId: string,
  ) {
    const dispute = await this.prisma.dispute.findUnique({
      where: { id: disputeId },
      include: { escrow: { include: { chat: true } } },
    });

    if (!dispute) {
      throw new NotFoundException(`Dispute not found: ${disputeId}`);
    }

    let result;

    if (decision === 'BUYER_WIN') {
      // Refund to buyer
      result = await this.escrowService.refundEscrow({
        escrowId: dispute.escrowId,
        reason: 'Dispute resolved in favor of buyer',
      });
    } else if (decision === 'SELLER_WIN') {
      // Release to seller using auto-release
      result = await this.escrowService.autoReleaseEscrow(
        dispute.escrowId,
      );
    }

    // Update dispute
    await this.prisma.dispute.update({
      where: { id: disputeId },
      data: {
        status:
          decision === 'BUYER_WIN'
            ? DisputeStatus.RESOLVED_BUYER
            : DisputeStatus.RESOLVED_SELLER,
        resolvedBy: adminId,
        resolvedAt: new Date(),
        resolution: `Resolved: ${decision}`,
      },
    });

    // Inject chat message
    if (dispute.escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: dispute.escrow.chat.id,
        content: `� Dispute resolved: ${decision}`,
        type: MessageType.ESCROW_EVENT,
        metadata: {
          escrowId: dispute.escrowId,
          disputeId,
          decision,
        },
      });
    }

    this.logger.log(`Dispute ${disputeId} resolved: ${decision}`);
    return result;
  }
}
