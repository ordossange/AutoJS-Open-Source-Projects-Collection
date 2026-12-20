import { Injectable, Logger } from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AccountingService } from '../accounting/accounting.service';
import { TransactionType, EntryType } from '@prisma/client';

@Injectable()
export class FixOrphanedPaymentsService {
  private readonly logger = new Logger(FixOrphanedPaymentsService.name);

  constructor(
    private readonly prisma: PrismaService,
    private readonly accounting: AccountingService,
  ) {}

  async fixOrphanedPayments(): Promise<{
    total: number;
    fixed: number;
    skipped: number;
    failed: number;
    errors: string[];
  }> {
    this.logger.warn('🔧 Starting orphaned payment fix...');

    // Find all COMPLETED payments
    const orphanedPayments = await this.prisma.payment.findMany({
      where: {
        status: 'COMPLETED',
      },
    });

    this.logger.log(
      `Found ${orphanedPayments.length} COMPLETED payments to check`,
    );

    let fixed = 0;
    let skipped = 0;
    let failed = 0;
    const errors: string[] = [];

    for (const payment of orphanedPayments) {
      try {
        // Check if ledger entries already exist
        const existingLedger = await this.prisma.ledgerEntry.count({
          where: {
            transaction: {
              paymentId: payment.id,
            },
          },
        });

        if (existingLedger > 0) {
          this.logger.debug(
            `✓ Payment ${payment.reference} already has ${existingLedger} ledger entries`,
          );
          skipped++;
          continue;
        }

        // Get userId from metadata
        const metadata = payment.metadata as any;
        const userId = metadata?.userId;

        if (!userId) {
          const error = `No userId found in metadata for payment ${payment.reference}`;
          this.logger.error(`❌ ${error}`);
          errors.push(error);
          failed++;
          continue;
        }

        // Get user wallet
        const userAccount = await this.prisma.account.findFirst({
          where: {
            userId: userId,
            type: 'ASSET',
            isActive: true,
          },
        });

        if (!userAccount) {
          const error = `User wallet not found for userId ${userId}, payment ${payment.reference}`;
          this.logger.error(`❌ ${error}`);
          errors.push(error);
          failed++;
          continue;
        }

        // Get provider float account
        const providerAccountCode = `FLOAT_${payment.provider}`;
        const providerAccount = await this.prisma.account.findUnique({
          where: { code: providerAccountCode },
        });

        if (!providerAccount) {
          const error = `Provider account ${providerAccountCode} not found for payment ${payment.reference}`;
          this.logger.error(`❌ ${error}`);
          errors.push(error);
          failed++;
          continue;
        }

        // Create ledger entries via AccountingService
        // DON'T pass paymentId to avoid unique constraint
        const completedTransaction = await this.accounting.createTransaction(
          `${payment.id}:retroactive-fix:${Date.now()}`,
          {
            type: TransactionType.DEPOSIT,
            description: `[RETROACTIVE FIX] Wallet deposit via ${payment.provider}`,
            amount: payment.amount,
            fee: payment.fee,
            currency: payment.currency,
            userId: userId,
            metadata: {
              providerReference: payment.providerReference,
              provider: payment.provider,
              paymentReference: payment.reference,
              retroactiveFix: true,
              fixedAt: new Date().toISOString(),
            },
          },
          [
            {
              accountId: userAccount.id,
              contraAccountId: providerAccount.id,
              entryType: EntryType.DEBIT,
              amount: payment.amount.plus(payment.fee),
              description: `[RETROACTIVE FIX] Deposit from ${payment.provider}`,
            },
            {
              accountId: providerAccount.id,
              contraAccountId: userAccount.id,
              entryType: EntryType.CREDIT,
              amount: payment.amount.plus(payment.fee),
              description: `[RETROACTIVE FIX] ${payment.provider} float liability`,
            },
          ],
        );

        // Link transaction to payment
        await this.prisma.transaction.update({
          where: { id: completedTransaction.id },
          data: {
            paymentId: payment.id,
          },
        });

        this.logger.log(
          `✅ Fixed payment ${payment.reference} - Transaction: ${completedTransaction.id}`,
        );
        fixed++;
      } catch (error) {
        const errorMsg = `Failed to fix payment ${payment.reference}: ${error.message}`;
        this.logger.error(`❌ ${errorMsg}`, error.stack);
        errors.push(errorMsg);
        failed++;
      }
    }

    const result = {
      total: orphanedPayments.length,
      fixed,
      skipped,
      failed,
      errors,
    };

    this.logger.warn('🔧 Orphaned payment fix complete', result);
    return result;
  }
}
