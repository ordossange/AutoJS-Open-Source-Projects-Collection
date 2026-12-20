// apps/backend/src/escrow/payment-request.service.ts
import {
  Injectable,
  Logger,
  NotFoundException,
  ForbiddenException,
  BadRequestException,
  Inject,
  forwardRef,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { Prisma } from '@prisma/client';
import { EscrowService } from './escrow.service';
import { ChatService } from '../chat/chat.service';
import { EventEmitter2 } from '@nestjs/event-emitter';
import { ChatGateway } from '../chat/chat.gateway';
import { PaymentRequestDto } from './dto/payment-request.dto';
import { MessageType } from '@prisma/client';

@Injectable()
export class PaymentRequestService {
  private readonly logger = new Logger(PaymentRequestService.name);

  constructor(
    private readonly prisma: PrismaService,
    private readonly escrow: EscrowService,
    private readonly chat: ChatService,
    private readonly eventEmitter: EventEmitter2,
    @Inject(forwardRef(() => ChatGateway)) private chatGateway: ChatGateway,
  ) {}

  /**
   * Format phone to +233XXXXXXXXX
   */
  private formatPhone(phone: string): string {
    const cleaned = phone.replace(/[\s-]/g, '');

    if (cleaned.startsWith('+233')) {
      return cleaned;
    } else if (cleaned.startsWith('233')) {
      return '+' + cleaned;
    } else if (cleaned.startsWith('0')) {
      return '+233' + cleaned.substring(1);
    }

    throw new BadRequestException('Invalid phone number format');
  }

  /**
   * Create payment request from seller to buyer in chat
   */
  async createPaymentRequest(sellerId: string, dto: PaymentRequestDto) {
    let chat;
    let buyerId: string;
    let buyerPhone: string;

    this.logger.log(`🚀 Starting payment request creation: seller=${sellerId}, amount=${dto.amount}, description=${dto.description}`);

    if (dto.chatId) {
      // Existing chat flow
      this.logger.log(
        `Creating payment request from seller ${sellerId} for chat ${dto.chatId}`,
      );

      // Verify chat exists and seller is a participant
      chat = await this.prisma.chat.findUnique({
        where: { id: dto.chatId },
      });

      if (!chat) {
        throw new NotFoundException('Chat not found');
      }

      const sellerParticipant = chat.participants.includes(sellerId);
      if (!sellerParticipant) {
        throw new ForbiddenException('You are not a participant in this chat');
      }

      // Get counterparty (buyer)
      buyerId = chat.participants.find((p) => p !== sellerId);
      if (!buyerId) {
        throw new BadRequestException('Chat must have exactly 2 participants');
      }

      // Fetch counterparty user details
      const counterparty = await this.prisma.user.findUnique({
        where: { id: buyerId },
      });
      if (!counterparty) {
        throw new NotFoundException('Counterparty user not found');
      }
      buyerPhone = counterparty.phone;
    } else {
      // New chat flow - create chat first
      this.logger.log(
        `Creating payment request from seller ${sellerId} to phone ${dto.counterpartyPhone}`,
      );

      // Find buyer by phone
      const buyer = await this.prisma.user.findUnique({
        where: { phone: this.formatPhone(dto.counterpartyPhone) },
      });

      if (!buyer) {
        throw new NotFoundException('Recipient user not found');
      }

      buyerId = buyer.id;
      buyerPhone = buyer.phone;

      // FIX: Check for existing chat before creating new one
      // Look for existing chat between these participants (regardless of escrow status)
      const existingChat = await this.prisma.chat.findFirst({
        where: {
          participants: {
            hasEvery: [sellerId, buyerId],
          },
        },
      });

      if (existingChat) {
        chat = existingChat;
        this.logger.log(`Using existing chat ${chat.id} for payment request`);
      } else {
        // Create a new chat only if one doesn't exist
        chat = await this.prisma.chat.create({
          data: {
            participants: [sellerId, buyerId],
          },
        });
        this.logger.log(`Created new chat ${chat.id} for payment request`);
      }
    }

    // Create draft escrow - need to get seller phone first
    const seller = await this.prisma.user.findUnique({
      where: { id: sellerId },
    });

    if (!seller) {
      throw new NotFoundException('Seller not found');
    }

    const draftEscrow = await this.escrow.createEscrow(
      {
        amount: dto.amount,
        itemDescription: dto.description,
        sellerPhone: seller.phone,
        requireDelivery: false,
        itemCategory: dto.itemCategory,
      },
      buyerId,
    );

    // Inject payment request message into chat
    this.logger.log(`📧 Injecting payment request message into chat ${chat.id} for escrow ${draftEscrow.id}`);

    // COMMENTED OUT: Payment features should not be included in chat
    // await this.chat.injectSystemMessage({
    //   chatId: chat.id,
    //   content: `💰 Payment Request: GHS ${dto.amount}\n${dto.description}`,
    //   type: MessageType.PAYMENT_REQUEST,
    //   metadata: {
    //     escrowId: draftEscrow.id,
    //     amount: dto.amount,
    //     description: dto.description,
    //     itemCategory: dto.itemCategory,
    //     sellerId,
    //     buyerId,
    //     status: 'PENDING',
    //     actions: [
    //       {
    //         label: `Pay GHS ${dto.amount}`,
    //         action: 'FUND_ESCROW',
    //         escrowId: draftEscrow.id,
    //         requiresPin: true,
    //       },
    //       {
    //         label: 'Decline',
    //         action: 'DECLINE_REQUEST',
    //         escrowId: draftEscrow.id,
    //       },
    //     ],
    //   },
    // });

    // Instead, just inject a simple escrow notification message
    await this.chat.injectSystemMessage({
      chatId: chat.id,
      content: `🛡️ Escrow created: GHS ${dto.amount}\n${dto.description}`,
      type: MessageType.ESCROW_EVENT,
      metadata: {
        escrowId: draftEscrow.id,
        amount: dto.amount,
        description: dto.description,
        itemCategory: dto.itemCategory,
        sellerId,
        buyerId,
        status: 'CREATED',
      },
    });

    this.logger.log(
      `🛡️ Escrow chat created by ${sellerId} for ${buyerId} (${buyerPhone}) in chat ${chat.id}: GHS ${dto.amount}`,
    );

    return {
      escrow: draftEscrow,
      chat,
      message: 'Escrow chat created successfully',
    };
  }

  /**
   * Buyer accepts payment request (funds escrow)
   * CRITICAL FIX: This should trigger MTN payment, NOT check wallet balance
   */
  async acceptPaymentRequest(escrowId: string, userId: string, pin: string) {
    // Verify escrow exists
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: { buyer: true },
    });

    if (!escrow) {
      throw new NotFoundException(`Escrow not found: ${escrowId}`);
    }

    // Verify user is the buyer
    if (escrow.buyerId !== userId) {
      throw new ForbiddenException(
        'Only the buyer can accept this payment request',
      );
    }

    // If already funded, return success (idempotent)
    if (escrow.status === 'FUNDED') {
      this.logger.log(`Escrow ${escrowId} already funded, returning success`);
      return {
        escrow,
        message: 'Payment request already accepted',
      };
    }

    // CRITICAL FIX: Use fundEscrowDirect instead of fundEscrow
    // This triggers MTN payment instead of checking wallet balance
    const buyerPhone = escrow.buyer.phone;

    this.logger.log(
      `Accepting payment request ${escrowId} - initiating direct MTN payment`,
    );

    // Fund escrow directly from buyer's MTN account
    const result = await this.escrow.fundEscrowDirect(
      escrowId,
      userId,
      'MTN_MOMO',
      buyerPhone,
    );

    this.logger.log(`Payment request accepted, MTN payment initiated: ${result.paymentReference}`);

    // Get chat ID from escrow to emit WebSocket event
    const updatedEscrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      select: { chat: true },
    });

    if (updatedEscrow?.chat?.id) {
      // Emit WebSocket event for payment request status change
      await this.emitPaymentRequestStatusChange(escrowId, 'FUNDED', updatedEscrow.chat.id);
    }

    return {
      escrow: result.escrow,
      paymentReference: result.paymentReference,
      message: result.message,
    };
  }

  /**
   * Emit payment request status change via WebSocket
   */
  private async emitPaymentRequestStatusChange(
    escrowId: string,
    status: string,
    chatId: string,
  ) {
    try {
      // Emit to chat room - use consistent event name
      await this.chatGateway.emitPaymentRequestStatusUpdate(
        chatId,
        escrowId,
        status,
        {
          escrowId,
          status,
          updatedAt: new Date().toISOString(),
        },
      );

      // Emit to buyer and seller via escrow service
      const escrow = await this.prisma.escrow.findUnique({
        where: { id: escrowId },
        select: {
          buyerId: true,
          sellerId: true,
          amount: true,
          reference: true,
        },
      });

      if (escrow) {
        await this.chatGateway.emitEscrowStatusUpdate(
          escrowId,
          escrow.buyerId,
          escrow.sellerId,
          status,
          escrow,
        );
      }

      this.logger.log(`Payment request status change emitted: ${escrowId} -> ${status}`);
    } catch (error) {
      this.logger.error(`Failed to emit payment request status change:`, error);
    }
  }

  /**
   * Buyer declines payment request
   */
  async declinePaymentRequest(
    escrowId: string,
    userId: string,
    reason?: string,
  ) {
    // Verify escrow exists
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: { chat: true },
    });

    if (!escrow) {
      throw new NotFoundException(`Escrow not found: ${escrowId}`);
    }

    // Verify user is the buyer
    if (escrow.buyerId !== userId) {
      throw new ForbiddenException(
        'Only the buyer can decline this payment request',
      );
    }

    // Update escrow to cancelled
    await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        status: 'CANCELLED' as any,
        cancelledAt: new Date(),
      },
    });

    // Inject chat message
    if (escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: escrow.chat.id,
        content: `❌ Payment request declined${reason ? `\nReason: ${reason}` : ''}`,
        type: MessageType.ESCROW_EVENT,
        metadata: {
          escrowId,
          status: 'CANCELLED',
          reason,
        },
      });
    }

    // Emit WebSocket event for payment request status change
    if (escrow.chat?.id) {
      await this.emitPaymentRequestStatusChange(escrowId, 'CANCELLED', escrow.chat.id);
    }

    this.logger.log(`Payment request ${escrowId} declined by buyer ${userId}`);

    return {
      message: 'Payment request declined',
    };
  }

  /**
   * Update payment request status (for admin/automated processes)
   */
  async updatePaymentRequestStatus(
    escrowId: string,
    userId: string,
    status: string,
  ) {
    // Verify escrow exists
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
      include: { chat: true },
    });

    if (!escrow) {
      throw new NotFoundException(`Escrow not found: ${escrowId}`);
    }

    // Verify user is authorized (buyer, seller, or admin)
    const isAuthorized =
      escrow.buyerId === userId ||
      escrow.sellerId === userId ||
      (await this.isAdminUser(userId));

    if (!isAuthorized) {
      throw new ForbiddenException(
        'Only the buyer, seller, or admin can update payment request status',
      );
    }

    // Update payment request message metadata
    const messages = await this.prisma.message.findMany({
      where: {
        chatId: escrow.chat?.id,
        metadata: {
          path: ['escrowId'],
          equals: escrowId,
        },
      },
    });

    // Update each message individually
    for (const message of messages) {
      const currentMetadata = message.metadata as any;
      await this.prisma.message.update({
        where: { id: message.id },
        data: {
          metadata: {
            ...currentMetadata,
            status,
          },
        },
      });
    }

    const updatedCount = messages.length;

    // Emit WebSocket event for real-time updates
    if (escrow.chat?.id) {
      await this.emitPaymentRequestStatusChange(escrowId, status, escrow.chat.id);
    }

    this.logger.log(`Payment request status updated: ${escrowId} -> ${status} by user ${userId}`);

    return {
      success: true,
      escrowId,
      status,
      updatedCount,
    };
  }

  /**
   * Check if user is admin
   */
  private async isAdminUser(userId: string): Promise<boolean> {
    const user = await this.prisma.user.findUnique({
      where: { id: userId },
      select: { role: true },
    });
    return user?.role === 'ADMIN' || user?.role === 'SUPER_ADMIN';
  }
}