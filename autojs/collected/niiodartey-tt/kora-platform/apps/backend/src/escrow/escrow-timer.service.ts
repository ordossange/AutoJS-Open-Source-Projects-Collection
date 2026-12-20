import { Injectable, Logger, Inject, forwardRef } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { EscrowService } from './escrow.service';
import { getTimerConfig } from './escrow-timers.config';

@Injectable()
export class EscrowTimerService {
  private readonly logger = new Logger(EscrowTimerService.name);
  private readonly config = getTimerConfig();

  constructor(
    private readonly prisma: PrismaService,
    @Inject(forwardRef(() => EscrowService))
    private readonly escrowService: EscrowService,
  ) {}

  /**
   * Run every 5 minutes to check for expired escrows
   */
  @Cron(CronExpression.EVERY_5_MINUTES)
  async processExpiredEscrows() {
    this.logger.log('🕐 Checking for expired escrows...');

    const now = new Date();

    // 1. Cancel unfunded escrows
    await this.cancelUnfundedEscrows(now);

    // 2. Cancel funded but unshipped escrows
    await this.cancelUnshippedEscrows(now);

    this.logger.log('✅ Expired escrow check complete');
  }

  /**
   * Cancel escrows that were never funded
   */
  private async cancelUnfundedEscrows(now: Date) {
    const expiredUnfunded = await this.prisma.escrow.findMany({
      where: {
        status: 'PENDING',
        expiresAt: {
          lte: now,
        },
      },
      include: {
        buyer: true,
        seller: true,
      },
    });

    this.logger.log(`Found ${expiredUnfunded.length} unfunded expired escrows`);

    for (const escrow of expiredUnfunded) {
      try {
        await this.prisma.$transaction(async (tx) => {
          // Update status
          await tx.escrow.update({
            where: { id: escrow.id },
            data: {
              status: 'CANCELLED',
              cancelledAt: now,
              cancellationReason: 'AUTO_CANCELLED_UNFUNDED',
            },
          });

          this.logger.log(`✅ Auto-cancelled unfunded escrow: ${escrow.id}`);

          // TODO: Send notification to buyer
        });
      } catch (error) {
        this.logger.error(`❌ Failed to cancel unfunded escrow ${escrow.id}:`, error);
      }
    }
  }

  /**
   * Cancel funded escrows where seller didn't ship
   */
  private async cancelUnshippedEscrows(now: Date) {
    const expiredUnshipped = await this.prisma.escrow.findMany({
      where: {
        status: 'FUNDED',
        shipmentDeadline: {
          lte: now,
        },
      },
      include: {
        buyer: true,
        seller: true,
        transactions: true,
      },
    });

    this.logger.log(`Found ${expiredUnshipped.length} unshipped expired escrows`);

    for (const escrow of expiredUnshipped) {
      try {
        // Process refund through escrow service
        await this.escrowService.cancelEscrowWithRefund(
          escrow.id,
          'AUTO_CANCELLED_UNSHIPPED',
          true, // automatic cancellation
        );

        this.logger.log(`✅ Auto-cancelled and refunded unshipped escrow: ${escrow.id}`);
      } catch (error) {
        this.logger.error(`❌ Failed to cancel unshipped escrow ${escrow.id}:`, error);
      }
    }
  }

  /**
   * Set expiry time when escrow is created
   */
  async setExpiryForNewEscrow(escrowId: string): Promise<void> {
    const expiresAt = new Date();
    expiresAt.setMinutes(expiresAt.getMinutes() + this.config.UNFUNDED_EXPIRY_MINUTES);

    await this.prisma.escrow.update({
      where: { id: escrowId },
      data: { expiresAt },
    });

    this.logger.log(`⏰ Set expiry for escrow ${escrowId}: ${expiresAt.toISOString()}`);
  }

  /**
   * Set shipment deadline when escrow is funded
   */
  async setShipmentDeadline(escrowId: string): Promise<void> {
    const shipmentDeadline = new Date();
    shipmentDeadline.setMinutes(
      shipmentDeadline.getMinutes() + this.config.UNSHIPPED_EXPIRY_MINUTES,
    );

    await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        shipmentDeadline,
        expiresAt: null, // Clear unfunded expiry
      },
    });

    this.logger.log(`📦 Set shipment deadline for escrow ${escrowId}: ${shipmentDeadline.toISOString()}`);
  }

  /**
   * Clear deadlines when escrow progresses
   */
  async clearDeadlines(escrowId: string): Promise<void> {
    await this.prisma.escrow.update({
      where: { id: escrowId },
      data: {
        expiresAt: null,
        shipmentDeadline: null,
      },
    });
  }
}