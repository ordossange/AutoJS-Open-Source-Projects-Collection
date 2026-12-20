import { Processor, WorkerHost, OnWorkerEvent } from '@nestjs/bullmq';
import { Job } from 'bullmq';
import { Logger, Injectable, BadRequestException } from '@nestjs/common';
import { Cron } from '@nestjs/schedule';
import { PrismaService } from '../prisma/prisma.service';
import { MtnPayoutService } from './providers/mtn-payout.service';
import { VodafonePayoutService } from './providers/vodafone-payout.service';
import { AirtelPayoutService } from './providers/airtel-payout.service';
import { Decimal } from '@prisma/client/runtime/library';
import { AccountType, EntryType, TransactionType, TransactionStatus } from '@prisma/client';
import { AccountingService } from '../accounting/accounting.service';

interface PayoutJobData {
  withdrawalId: string;
  userId: string;
  amount: number;
  fee: number;
  totalAmount: number;
  provider: string;
  phoneNumber: string;
}

@Processor('withdrawal-payout')
@Injectable()
export class WithdrawalProcessor extends WorkerHost {
  private readonly logger = new Logger(WithdrawalProcessor.name);

  // ✅ FIX #3: Stuck withdrawal polling configuration
  private readonly STUCK_THRESHOLD_MINUTES = 60; // 1 hour
  private readonly POLLING_BATCH_SIZE = 10;

  constructor(
    private prisma: PrismaService,
    private mtnPayoutService: MtnPayoutService,
    private vodafonePayoutService: VodafonePayoutService,
    private airtelPayoutService: AirtelPayoutService,
    private accountingService: AccountingService,
  ) {
    super();
  }

  /**
   * ✅ FIXED: PHASE 2 - SETTLE OR REVERSE ESCROW WITH POSTGRESQL ADVISORY LOCK
   */
  async process(job: Job<PayoutJobData>): Promise<any> {
    const { withdrawalId, userId, amount, fee, totalAmount, provider, phoneNumber } = job.data;
    
    this.logger.log(`Processing payout job: ${withdrawalId}`, {
      attempt: job.attemptsMade + 1,
    });

    // ✅ STEP 1: ACQUIRE POSTGRESQL ADVISORY LOCK
    const lockId = this.generateLockId(withdrawalId);
    
    try {
      // Acquire advisory lock
      const lockAcquired = await this.prisma.$queryRawUnsafe<Array<{ acquired: boolean }>>(
        `SELECT pg_try_advisory_lock($1::bigint) as acquired`,
        lockId.toString()
      );

      if (!lockAcquired[0].acquired) {
        this.logger.warn(`Advisory lock already held for withdrawal: ${withdrawalId}`);
        return { status: 'locked', withdrawalId };
      }

      this.logger.debug(`✅ Advisory lock acquired: ${withdrawalId} (lockId: ${lockId})`);

      // ✅ STEP 2: CHECK WITHDRAWAL STATUS (AFTER LOCK)
      const withdrawal = await this.prisma.withdrawal.findUnique({
        where: { id: withdrawalId },
      });

      if (!withdrawal) {
        throw new Error(`Withdrawal not found: ${withdrawalId}`);
      }

      if (withdrawal.status === 'COMPLETED' || withdrawal.status === 'FAILED') {
        this.logger.warn(`Withdrawal already ${withdrawal.status}: ${withdrawalId}`);
        return { status: withdrawal.status, withdrawalId };
      }

      // ✅ STEP 3: CALL PROVIDER API
      let providerReference: string;
      try {
        providerReference = await this.callProviderPayoutAPI(
          provider,
          amount,
          phoneNumber,
          withdrawalId,
        );

        this.logger.log(`Provider API success: ${providerReference}`, {
          withdrawalId,
          provider,
        });
      } catch (error) {
        this.logger.error(`Provider API failed: ${withdrawalId}`, {
          error: error instanceof Error ? error.message : String(error),
          provider,
          attempt: job.attemptsMade + 1,
        });

        // Check if final attempt
        if (job.attemptsMade + 1 >= 5) {
          await this.reverseEscrow(withdrawalId, userId, totalAmount, fee, amount);
        }
        
        throw error;
      }

      // ✅ STEP 4: SETTLE ESCROW
      await this.settleEscrow(withdrawalId, userId, amount, fee, totalAmount, providerReference);

      this.logger.log(`✅ Payout completed: ${withdrawalId}`);
      return { status: 'PROCESSING', withdrawalId, providerReference };

    } finally {
      // ✅ STEP 5: ALWAYS RELEASE ADVISORY LOCK
      await this.prisma.$queryRawUnsafe(
        `SELECT pg_advisory_unlock($1::bigint)`,
        lockId.toString()
      );
      this.logger.debug(`🔓 Advisory lock released: ${withdrawalId} (lockId: ${lockId})`);
    }
  }

  /**
   * ✅ FIX #3: Poll stuck withdrawals every 10 minutes
   * Finds withdrawals in PROCESSING > 1 hour and polls provider status
   */
  @Cron('*/10 * * * *')
  async pollStuckWithdrawals() {
    this.logger.log('Checking for stuck withdrawals...');

    try {
      const stuckThreshold = new Date(Date.now() - this.STUCK_THRESHOLD_MINUTES * 60 * 1000);

      // Find withdrawals stuck in PROCESSING
      const stuckWithdrawals = await this.prisma.withdrawal.findMany({
        where: {
          status: 'PROCESSING',
          providerReference: { not: null },
          updatedAt: { lt: stuckThreshold },
        },
        take: this.POLLING_BATCH_SIZE,
        orderBy: { updatedAt: 'asc' },
      });

      if (stuckWithdrawals.length === 0) {
        this.logger.debug('No stuck withdrawals found');
        return;
      }

      this.logger.warn(`Found ${stuckWithdrawals.length} stuck withdrawals`, {
        withdrawalIds: stuckWithdrawals.map(w => w.id),
      });

      for (const withdrawal of stuckWithdrawals) {
        try {
          await this.pollWithdrawalStatus(withdrawal);
        } catch (error) {
          this.logger.error(`Failed to poll withdrawal ${withdrawal.id}`, {
            error: error instanceof Error ? error.message : String(error),
          });
        }
      }
    } catch (error) {
      this.logger.error('Stuck withdrawal polling failed', {
        error: error instanceof Error ? error.message : String(error),
      });
    }
  }

  /**
   * ✅ FIX #3: Poll individual withdrawal status from provider
   */
  private async pollWithdrawalStatus(withdrawal: any) {
    const { id, provider, providerReference, userId, amount, fee, totalAmount } = withdrawal;

    this.logger.log(`Polling status for stuck withdrawal: ${id}`, {
      provider,
      providerReference,
      stuckSince: withdrawal.updatedAt,
    });

    try {
      // Get provider service
      const providerService = this.getProviderService(provider);
      
      // Check status with provider
      const status = await providerService.checkPayoutStatus(providerReference);

      this.logger.log(`Provider status for ${id}: ${status.status}`, {
        providerTransactionId: status.providerTransactionId,
      });

      // ✅ Handle based on status
      if (status.status === 'COMPLETED') {
        await this.completeWithdrawal(id, status.providerTransactionId || providerReference);
      } else if (status.status === 'FAILED') {
        await this.reverseEscrow(id, userId, totalAmount, fee, amount);
      } else {
        // Still pending - check if too old (> 24 hours)
        const createdAt = new Date(withdrawal.createdAt);
        const hoursSinceCreation = (Date.now() - createdAt.getTime()) / (1000 * 60 * 60);

        if (hoursSinceCreation > 24) {
          this.logger.error(`Withdrawal ${id} pending for > 24h - forcing failure`, {
            hoursSinceCreation,
            provider,
          });
          await this.reverseEscrow(id, userId, totalAmount, fee, amount);
        } else {
          this.logger.warn(`Withdrawal ${id} still pending with provider`, {
            hoursSinceCreation,
          });
        }
      }
    } catch (error) {
      this.logger.error(`Failed to poll withdrawal ${id}`, {
        error: error instanceof Error ? error.message : String(error),
      });
    }
  }

  /**
   * ✅ NEW METHOD: Complete withdrawal (called by polling)
   */
  private async completeWithdrawal(withdrawalId: string, providerTransactionId: string) {
    this.logger.log(`Completing stuck withdrawal: ${withdrawalId}`);

    await this.prisma.withdrawal.update({
      where: { id: withdrawalId },
      data: {
        status: 'COMPLETED',
        completedAt: new Date(),
        updatedAt: new Date(),
      },
    });
  }

  /**
   * Get provider service by name
   */
  private getProviderService(provider: string): MtnPayoutService | VodafonePayoutService | AirtelPayoutService {
    const normalizedProvider = provider.toUpperCase();

    if (normalizedProvider.includes('MTN')) {
      return this.mtnPayoutService;
    }
    if (normalizedProvider.includes('VODAFONE')) {
      return this.vodafonePayoutService;
    }
    if (normalizedProvider.includes('AIRTEL')) {
      return this.airtelPayoutService;
    }

    throw new BadRequestException(`Unsupported provider: ${provider}`);
  }

  @OnWorkerEvent('failed')
  onFailed(job: Job<PayoutJobData>, error: Error) {
    this.logger.error(`Payout job failed permanently: ${job.data.withdrawalId}`, {
      error: error.message,
      attempts: job.attemptsMade,
    });
  }

  @OnWorkerEvent('completed')
  onCompleted(job: Job<PayoutJobData>) {
    this.logger.log(`Payout job completed: ${job.data.withdrawalId}`);
  }

  /**
   * ✅ GENERATE LOCK ID FROM UUID
   */
  private generateLockId(withdrawalId: string): bigint {
    const hex = withdrawalId.replace(/-/g, '').substring(0, 15);
    return BigInt('0x' + hex);
  }

  /**
   * ✅ SETTLE ESCROW - Move funds from escrow to final accounts
   */
  private async settleEscrow(
    withdrawalId: string,
    userId: string,
    amount: number,
    fee: number,
    totalAmount: number,
    providerReference: string,
  ) {
    await this.prisma.$transaction(async (tx) => {
      const escrowAccount = await tx.$queryRaw<Array<{
        id: string;
        balance: Decimal;
      }>>`
        SELECT id, balance
        FROM accounts
        WHERE code = 'WITHDRAWAL_ESCROW'
        FOR UPDATE
      `.then(rows => rows[0]);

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

      if (!escrowAccount || !bankCash || !platformFees) {
        throw new Error('System accounts not found');
      }

      // Create settlement transaction
      const settlementTx = await tx.transaction.create({
        data: {
          reference: `WTH-SETTLE-${withdrawalId}`,
          idempotencyKey: `settle:${withdrawalId}:${Date.now()}`,
          type: TransactionType.WITHDRAWAL,
          description: `Withdrawal settlement - ${providerReference}`,
          status: TransactionStatus.PENDING,
          amount: new Decimal(amount),
          fee: new Decimal(fee),
          totalAmount: new Decimal(totalAmount),
          currency: 'GHS',
          userId,
        },
      });

      // Use AccountingService for atomic transfer
      await this.accountingService.recordAtomicTransfer(tx, {
        transactionId: settlementTx.id,
        userId,
        entries: [
          {
            accountId: escrowAccount.id,
            entryType: EntryType.DEBIT,
            amount: new Decimal(totalAmount),
            description: 'Escrow settlement - funds released',
          },
          {
            accountId: bankCash.id,
            entryType: EntryType.CREDIT,
            amount: new Decimal(amount),
            description: 'Withdrawal payout to provider',
          },
          {
            accountId: platformFees.id,
            entryType: EntryType.CREDIT,
            amount: new Decimal(fee),
            description: 'Withdrawal fee collected',
          },
        ],
      });

      // Update withdrawal status to PROCESSING
      await tx.withdrawal.update({
        where: { id: withdrawalId },
        data: {
          status: 'PROCESSING',
          providerReference,
          updatedAt: new Date(),
        },
      });

    }, {
      isolationLevel: 'Serializable',
      timeout: 15000,
    });
  }

  /**
   * ✅ REVERSE ESCROW - Return funds to user (failed)
   */
  private async reverseEscrow(
    withdrawalId: string,
    userId: string,
    totalAmount: number,
    fee: number,
    amount: number,
  ) {
    this.logger.warn(`Reversing escrow for failed withdrawal: ${withdrawalId}`);

    await this.prisma.$transaction(async (tx) => {
      const userWallet = await tx.$queryRaw<Array<{
        id: string;
        balance: Decimal;
        availableBalance: Decimal;
      }>>`
        SELECT id, balance, "availableBalance"
        FROM accounts
        WHERE "userId" = $1
          AND type = $2
          AND "isActive" = true
        FOR UPDATE
      `.then(rows => rows[0]);

      const escrowAccount = await tx.$queryRaw<Array<{
        id: string;
        balance: Decimal;
      }>>`
        SELECT id, balance
        FROM accounts
        WHERE code = 'WITHDRAWAL_ESCROW'
        FOR UPDATE
      `.then(rows => rows[0]);

      if (!userWallet || !escrowAccount) {
        throw new Error('Accounts not found for reversal');
      }

      // Create reversal transaction
      const reversalTx = await tx.transaction.create({
        data: {
          reference: `WTH-REVERSE-${withdrawalId}`,
          idempotencyKey: `reverse:${withdrawalId}:${Date.now()}`,
          type: TransactionType.WITHDRAWAL_REVERSAL,
          description: 'Withdrawal failed - escrow reversal',
          status: TransactionStatus.PENDING,
          amount: new Decimal(amount),
          fee: new Decimal(fee),
          totalAmount: new Decimal(totalAmount),
          currency: 'GHS',
          userId,
        },
      });

      // Use AccountingService for atomic transfer
      await this.accountingService.recordAtomicTransfer(tx, {
        transactionId: reversalTx.id,
        userId,
        entries: [
          {
            accountId: escrowAccount.id,
            entryType: EntryType.DEBIT,
            amount: new Decimal(totalAmount),
            description: 'Escrow reversal - funds returned',
          },
          {
            accountId: userWallet.id,
            entryType: EntryType.CREDIT,
            amount: new Decimal(totalAmount),
            description: 'Withdrawal reversal - funds restored',
          },
        ],
      });

      await tx.withdrawal.update({
        where: { id: withdrawalId },
        data: {
          status: 'FAILED',
          updatedAt: new Date(),
        },
      });
    }, {
      isolationLevel: 'Serializable',
      timeout: 15000,
    });
  }

  /**
   * CALL PROVIDER API
   */
  private async callProviderPayoutAPI(
    provider: string,
    amount: number,
    phoneNumber: string,
    withdrawalId: string,
  ): Promise<string> {
    let providerReference: string;
    
    switch (provider.toUpperCase()) {
      case 'MTN':
      case 'MTN_MOMO':
        providerReference = await this.mtnPayoutService.requestPayout({
          amount,
          phoneNumber,
          externalId: withdrawalId,
          description: `Withdrawal ${withdrawalId}`,
        });
        break;

      case 'VODAFONE':
      case 'VODAFONE_CASH':
        providerReference = await this.vodafonePayoutService.requestPayout({
          amount,
          phoneNumber,
          externalId: withdrawalId,
          description: `Withdrawal ${withdrawalId}`,
        });
        break;

      case 'AIRTELTIGO':
      case 'AIRTEL_MONEY':
        providerReference = await this.airtelPayoutService.requestPayout({
          amount,
          phoneNumber,
          externalId: withdrawalId,
          description: `Withdrawal ${withdrawalId}`,
        });
        break;

      default:
        throw new BadRequestException(`Unsupported provider: ${provider}`);
    }

    return providerReference;
  }
}