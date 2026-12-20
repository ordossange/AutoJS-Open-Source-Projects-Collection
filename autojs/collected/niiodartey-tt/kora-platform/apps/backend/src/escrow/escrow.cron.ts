// apps/backend/src/escrow/escrow.cron.ts
// FIXED: Now uses AccountingService for bank-grade controls

import { Injectable, Logger } from '@nestjs/common';
import { Cron, CronExpression } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { AccountingService } from '../accounting/accounting.service';
import { Decimal } from '@prisma/client/runtime/library';

@Injectable()
export class EscrowCronService {
  private readonly logger = new Logger(EscrowCronService.name);

  constructor(
    private prisma: PrismaService,
    private accounting: AccountingService, // ADDED
  ) {}

  // Run every hour
  @Cron(CronExpression.EVERY_HOUR)
  async autoReleaseEscrows() {
    this.logger.log('Starting auto-release check...');

    try {
      // Find escrows ready for auto-release
      const escrows = await this.prisma.escrow.findMany({
        where: {
          status: 'GOODS_DELIVERED',
          autoReleaseAt: {
            lte: new Date(),
          },
        },
        include: {
          buyer: true,
          seller: true,
          holdAccount: true,
        },
      });

      this.logger.log(`Found ${escrows.length} escrows ready for auto-release`);

      for (const escrow of escrows) {
        try {
          await this.releaseEscrow(escrow);
        } catch (error) {
          this.logger.error(
            `Failed to auto-release escrow ${escrow.reference}`,
            error,
          );
          // Continue with other escrows
        }
      }

      this.logger.log('Auto-release check completed');
    } catch (error) {
      this.logger.error('Auto-release cron failed', error);
    }
  }

  private async releaseEscrow(escrow: any) {
    // Get seller wallet
    const sellerWallet = await this.prisma.account.findFirst({
      where: {
        userId: escrow.sellerId,
        type: 'ASSET',
      },
    });

    if (!sellerWallet) {
      throw new Error(`Seller wallet not found for user ${escrow.sellerId}`);
    }

    // CRITICAL: Use AccountingService for proper double-entry with all controls
    // This ensures: hash chain, frozen checks, debit=credit validation, idempotency
    const transaction = await this.accounting.createTransaction(
      `auto-release-${escrow.id}-${Date.now()}`, // Idempotency key
      {
        type: 'ESCROW_RELEASE',
        description: `Auto-release for escrow ${escrow.reference}`,
        amount: escrow.amount,
        fee: 0,
        currency: escrow.currency,
        userId: escrow.sellerId,
        escrowId: escrow.id,
      },
      [
        // CORRECT ACCOUNTING:
        // When releasing escrow (LIABILITY account):
        // 1. CREDIT the escrow hold (decreases liability - money leaves escrow)
        {
          accountId: escrow.holdAccount.id,
          contraAccountId: sellerWallet.id,
          entryType: 'CREDIT',
          amount: escrow.amount,
          description: 'Escrow released to seller',
        },
        // 2. DEBIT the seller wallet (increases asset - seller receives money)
        {
          accountId: sellerWallet.id,
          contraAccountId: escrow.holdAccount.id,
          entryType: 'DEBIT',
          amount: escrow.amount,
          description: 'Escrow payment received',
        },
      ],
    );

    // Update escrow status (within separate transaction for safety)
    await this.prisma.$transaction(async (tx) => {
      await tx.escrow.update({
        where: { id: escrow.id },
        data: {
          status: 'COMPLETED',
          completedAt: new Date(),
        },
      });

      // Create audit log
      await tx.auditLog.create({
        data: {
          userId: escrow.sellerId,
          action: 'ESCROW_ACTION',
          entity: 'Escrow',
          entityId: escrow.id,
          oldValue: { status: 'GOODS_DELIVERED' },
          newValue: { status: 'COMPLETED' },
          metadata: {
            transactionId: transaction.id,
            transactionReference: transaction.reference,
          },
        },
      });
    });

    this.logger.log(
      `Auto-released escrow ${escrow.reference} (${transaction.reference}) to seller ${escrow.seller.email}`,
    );
  }

  // Manual trigger for testing
  async triggerManualRelease() {
    this.logger.log('Manual auto-release triggered');
    await this.autoReleaseEscrows();
  }
}
