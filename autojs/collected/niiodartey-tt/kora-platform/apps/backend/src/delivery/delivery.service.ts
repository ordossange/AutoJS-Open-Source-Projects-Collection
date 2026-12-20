import {
  Injectable,
  Logger,
  NotFoundException,
  BadRequestException,
  Inject,
  forwardRef,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { ChatService } from '../chat/chat.service';
import { QRVerificationService } from './qr-verification.service';
import { EscrowService } from '../escrow/escrow.service';
import { MessageType, EscrowStatus } from '@prisma/client';

@Injectable()
export class DeliveryService {
  private readonly logger = new Logger(DeliveryService.name);

  constructor(
    private prisma: PrismaService,
    private chat: ChatService,
    private qrService: QRVerificationService,
    @Inject(forwardRef(() => EscrowService))
    private escrowService: EscrowService,
  ) {}

  /**
   * Generate pickup QR code
   */
  async generatePickupQR(escrowId: string): Promise<string> {
    const escrow = await this.prisma.escrow.findUnique({
      where: { id: escrowId },
    });

    if (!escrow) {
      throw new NotFoundException(`Escrow not found: ${escrowId}`);
    }

    const qrCode = await this.qrService.generateQRCode(escrowId, 'pickup');

    this.logger.log(`Generated pickup QR for escrow ${escrowId}`);
    return qrCode;
  }

  /**
   * Rider scans QR to confirm pickup (FIXED - No Race Condition)
   */
  async confirmPickup(escrowId: string, riderId: string, qrCode: string) {
    // Verify QR code
    const isValid = await this.qrService.verifyQRCode(
      escrowId,
      qrCode,
      'pickup',
    );

    if (!isValid) {
      throw new BadRequestException('Invalid or expired QR code');
    }

    // ✅ FIX: Delegate state change to EscrowService for atomic transaction
    const escrow = await this.escrowService.transitionToShipped(
      escrowId,
      riderId,
    );

    // ✅ FIX: Use chat relation from include
    if (escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: escrow.chat.id,
        content: `📦 Item picked up by rider`,
        type: MessageType.DELIVERY_UPDATE,
        metadata: {
          escrowId,
          status: 'GOODS_SHIPPED',
          riderId,
        },
      });
    }

    this.logger.log(`Escrow ${escrowId} picked up by rider ${riderId}`);
    return escrow;
  }

  /**
   * Rider marks delivered (FIXED - No Race Condition)
   */
  async confirmDelivery(escrowId: string, riderId: string) {
    // ✅ FIX: Delegate state change to EscrowService for atomic transaction
    const escrow = await this.escrowService.transitionToDelivered(
      escrowId,
      riderId,
    );

    // ✅ FIX: Use chat relation from include
    if (escrow.chat) {
      await this.chat.injectSystemMessage({
        chatId: escrow.chat.id,
        content: `✅ Item delivered. Release funds or dispute within 24h`,
        type: MessageType.DELIVERY_UPDATE,
        metadata: {
          escrowId,
          status: 'GOODS_DELIVERED',
          riderId,
        },
      });
    }

    this.logger.log(`Escrow ${escrowId} delivered by rider ${riderId}`);
    return escrow;
  }
}