import { Injectable, Logger } from '@nestjs/common';
import { Cron } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { Decimal } from '@prisma/client/runtime/library';
import { Prisma } from '@prisma/client';
import { AccountType, TransactionType, EntryType, TransactionStatus } from '@prisma/client';
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import { AccountingService } from '../accounting/accounting.service';

@Injectable()
export class FixOrphanedWithdrawalsService {
  private readonly logger = new Logger(FixOrphanedWithdrawalsService.name);
  private readonly ORPHAN_THRESHOLD_MINUTES = 60; // 1 hour

  constructor(
    private readonly prisma: PrismaService,
    @InjectRedis() private readonly redis: Redis,
    private readonly accountingService: AccountingService,
  ) {}

  @Cron('0 */15 * * * *') // Run every 15 minutes
  async fixOrphanedWithdrawals() {
    this.logger.log('Starting orphaned withdrawals detection...');

    try {
      // Step 1: Find orphaned withdrawals
      const orphanedWithdrawals = await this.detectOrphanedWithdrawals();

      if (orphanedWithdrawals.length === 0) {
        this.logger.log('No orphaned withdrawals found');
        return;
      }

      this.logger.warn(`Found ${orphanedWithdrawals.length} orphaned withdrawals`, {
        ids: orphanedWithdrawals.map(w => w.id),
      });

      // Step 2: Process each orphaned withdrawal
      for (const withdrawal of orphanedWithdrawals) {
        await this.completeOrphanedWithdrawal(withdrawal);
      }

      this.logger.log('Orphaned withdrawals processing completed');
    } catch (error) {
      this.logger.error('Failed to process orphaned withdrawals', {
        error: error instanceof Error ? error.message : String(error),
        stack: error instanceof Error ? error.stack : undefined,
      });
    }
  }

  /**
   * Step 1: Detect orphaned withdrawals
   * Criteria:
   * - Status: PENDING or PROCESSING
   * - Has providerReference (provider confirmed success)
   * - Created more than ORPHAN_THRESHOLD_MINUTES ago
   * - No corresponding Transaction record exists
   */
  private async detectOrphanedWithdrawals() {
    const thresholdTime = new Date(Date.now() - this.ORPHAN_THRESHOLD_MINUTES * 60 * 1000);

    const withdrawals = await this.prisma.withdrawal.findMany({
      where: {
        status: {
          in: ['PENDING', 'PROCESSING'],
        },
        providerReference: {
          not: null,
        },
        createdAt: {
          lt: thresholdTime,
        },
      },
      select: {
        id: true,
        userId: true,
        amount: true,
        fee: true,
        totalAmount: true,
        currency: true,
        provider: true,
        providerReference: true,
        status: true,
        createdAt: true,
      },
    });

    // Filter out withdrawals that have associated transactions
    const orphaned = [];
    for (const withdrawal of withdrawals) {
      const hasTransaction = await this.prisma.transaction.findFirst({
        where: {
          OR: [
            { idempotencyKey: `withdrawal-${withdrawal.id}` },
            { idempotencyKey: `reversal-${withdrawal.id}` },
            { idempotencyKey: `orphan-fix-${withdrawal.id}` },
          ],
        },
      });

      if (!hasTransaction) {
        orphaned.push(withdrawal);
      }
    }

    return orphaned;
  }

  /**
   * Step 2: Complete orphaned withdrawal
   * Creates ledger transaction to debit user and record the payout that was externally successful
   */
  private async completeOrphanedWithdrawal(withdrawal: any) {
    // Distributed lock to prevent concurrent processing
    const lockKey = `orphan:complete:${withdrawal.id}`;
    const lockAcquired = await this.redis.set(lockKey, '1', 'EX', 300, 'NX');

    if (lockAcquired !== 'OK') {
      this.logger.warn(`Completion already in progress: ${withdrawal.id}`);
      return;
    }

    try {
      this.logger.log(`Processing orphaned withdrawal completion: ${withdrawal.id}`, {
        userId: withdrawal.userId,
        amount: withdrawal.totalAmount.toString(),
        provider: withdrawal.provider,
        providerRef: withdrawal.providerReference,
      });

      await this.prisma.$transaction(async (tx) => {
        // Step 2.1: Lock & Fetch withdrawal record
        const lockedWithdrawal: any[] = await tx.$queryRawUnsafe(
          `SELECT id, status, "userId", amount, fee, "totalAmount", currency, provider, "providerReference"
           FROM withdrawals
           WHERE id = $1
           FOR UPDATE`,
          withdrawal.id
        );

        if (!lockedWithdrawal || lockedWithdrawal.length === 0) {
          throw new Error(`Withdrawal not found: ${withdrawal.id}`);
        }

        const wth = lockedWithdrawal[0];

        // Double-check status (might have been processed by webhook)
        if (wth.status === 'COMPLETED' || wth.status === 'FAILED') {
          this.logger.warn(`Withdrawal ${withdrawal.id} already finalized as ${wth.status}, skipping`);
          return;
        }

        // Step 2.2: Lock accounts
        const userWallet = await tx.$queryRaw<Array<{
          id: string;
          balance: Decimal;
          availableBalance: Decimal;
      }>>(
          Prisma.sql`
              SELECT id, balance, "availableBalance"
              FROM accounts
              WHERE "userId" = $1
                AND type = $2
                AND "isActive" = true
              FOR UPDATE
          `,
          wth.userId,           
          AccountType.LIABILITY 
      ).then(rows => rows[0]);

        if (!userWallet) {
          throw new Error(`User wallet not found for user: ${wth.userId}`);
        }

        const bankCash = await tx.$queryRaw<Array<{
          id: string;
          balance: Decimal;
          availableBalance: Decimal;
        }>>`
          SELECT id, balance, "availableBalance"
          FROM accounts
          WHERE code = 'BANK_CASH'
          FOR UPDATE
        `.then(rows => rows[0]);

        const platformFees = await tx.$queryRaw<Array<{
          id: string;
          balance: Decimal;
        }>>`
          SELECT id, balance
          FROM accounts
          WHERE code = 'PLATFORM_FEES'
          FOR UPDATE
        `.then(rows => rows[0]);

        if (!bankCash || !platformFees) {
          throw new Error('System accounts not found');
        }

        this.logger.log(`[LOCKED] Accounts for orphaned completion ${withdrawal.id}`, {
          userWallet: userWallet.balance.toString(),
          userAvailable: userWallet.availableBalance.toString(),
          bankCash: bankCash.balance.toString(),
          platformFees: platformFees.balance.toString(),
        });

        // Step 2.3: Create completion transaction
        const completionRef = `ORPHAN-FIX-${wth.id}`;
        const completionTx = await tx.transaction.create({
          data: {
            reference: completionRef,
            idempotencyKey: `orphan-fix-${wth.id}`,
            type: TransactionType.WITHDRAWAL,
            description: `Orphaned payout completion - Provider: ${wth.provider}, Ref: ${wth.providerReference}`,
            status: TransactionStatus.COMPLETED,
            amount: new Decimal(wth.amount),
            fee: new Decimal(wth.fee),
            totalAmount: new Decimal(wth.totalAmount),
            currency: wth.currency,
            userId: wth.userId,
            completedAt: new Date(),
          },
        });

        // Step 2.4: Calculate amounts
        const totalAmount = new Decimal(wth.totalAmount);
        const amount = new Decimal(wth.amount);
        const fee = new Decimal(wth.fee);

        // Validate user has sufficient balance
        if (new Decimal(userWallet.balance).lessThan(totalAmount)) {
          throw new Error(
            `User wallet would go negative. Current: ${userWallet.balance}, Needed: ${totalAmount}`
          );
        }

        // Step 2.5: Use AccountingService for centralized ledger entry creation
        await this.accountingService.recordAtomicTransfer(tx, {
          transactionId: completionTx.id,
          userId: wth.userId,
          entries: [
            {
              accountId: userWallet.id,
              entryType: EntryType.DEBIT,
              amount: totalAmount,
              description: 'Orphaned payout completion - funds debited',
            },
            {
              accountId: bankCash.id,
              entryType: EntryType.CREDIT,
              amount: amount,
              description: 'Orphaned payout completion - cash disbursed',
            },
            {
              accountId: platformFees.id,
              entryType: EntryType.CREDIT,
              amount: fee,
              description: 'Orphaned payout completion - fee earned',
            },
          ],
        });

        // Step 2.6: Mark withdrawal as COMPLETED
        await tx.withdrawal.update({
          where: { id: wth.id },
          data: {
            status: 'COMPLETED',
            updatedAt: new Date(),
          },
        });

        this.logger.log(`✅ Orphaned withdrawal completed: ${wth.id}`, {
          completionRef,
          amountDebited: totalAmount.toString(),
          userId: wth.userId,
        });
      }, {
        isolationLevel: 'Serializable',
        timeout: 15000,
      });

      await this.redis.del(lockKey);

    } catch (error) {
      await this.redis.del(lockKey);
      this.logger.error(`Failed to complete orphaned withdrawal: ${withdrawal.id}`, {
        error: error instanceof Error ? error.message : String(error),
        stack: error instanceof Error ? error.stack : undefined,
      });
    }
  }
}