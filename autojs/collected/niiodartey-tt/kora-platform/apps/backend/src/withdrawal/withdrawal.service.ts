// ============================================================================
// withdrawal.service.ts - FIXED WITH CENTRALIZED FEE CALCULATION
// ============================================================================
import {
  Injectable,
  Logger,
  BadRequestException,
  NotFoundException,
  ConflictException,
  InternalServerErrorException,
} from '@nestjs/common';
import { PrismaService } from '../prisma/prisma.service';
import { AccountingService } from '../accounting/accounting.service';
import { FeesService } from '../fees/fees.service'; // ✅ ADDED: Import FeesService
import { InjectRedis } from '@nestjs-modules/ioredis';
import { Redis } from 'ioredis';
import { Decimal } from '@prisma/client/runtime/library';
import { MtnPayoutService } from './providers/mtn-payout.service';
import { VodafonePayoutService } from './providers/vodafone-payout.service';
import { AirtelPayoutService } from './providers/airtel-payout.service';
import {
  AccountType,
  EntryType,
  TransactionType,
  TransactionStatus,
  Withdrawal,
} from '@prisma/client';
import { DistributedLockService } from '../common/services/distributed-lock.service';
import { InjectQueue } from '@nestjs/bullmq';
import { Queue } from 'bullmq';
import { InitiateWithdrawalDto, WithdrawalResponseDto } from './dto';
import { maskPhone } from '../common/utils/mask-pii';
import { Prisma } from '@prisma/client';
import { randomUUID } from 'crypto';

interface CreateWithdrawalDto {
  amount: number;
  currency?: string;
  provider: string;
  phoneNumber?: string;
  accountNumber?: string;
}

interface LedgerEntryInput {
  accountId: string;
  contraAccountId?: string;
  entryType: EntryType;
  amount: Decimal | number;
  description: string;
}

@Injectable()
export class WithdrawalService {
  private readonly logger = new Logger(WithdrawalService.name);

  constructor(
    private prisma: PrismaService,
    private accountingService: AccountingService,
    private feesService: FeesService, // ✅ ADDED: Inject FeesService
    @InjectRedis() private readonly redis: Redis,
    private mtnPayoutService: MtnPayoutService,
    private vodafonePayoutService: VodafonePayoutService,
    private airtelPayoutService: AirtelPayoutService,
    @InjectQueue('withdrawal-payout') private payoutQueue: Queue,
    private readonly lockService: DistributedLockService,
  ) {}

  private getProviderAccountCode(provider: string): string {
    const providerMap: Record<string, string> = {
      'MTN_MOMO': 'FLOAT_MTN', 
      'MTN_GH': 'FLOAT_MTN',
      'MTN': 'FLOAT_MTN',
      'VODAFONE': 'FLOAT_VODAFONE',
      'AIRTELTIGO': 'FLOAT_AIRTELTIGO',
    };
    return providerMap[provider.toUpperCase()] || `FLOAT_${provider.toUpperCase()}`;
  }

  /**
   * ✅ FIXED: INITIATE WITHDRAWAL WITH TWO-PHASE COMMIT (ESCROW)
   * Phase 1: Reserve funds immediately in WITHDRAWAL_ESCROW
   * Phase 2: Worker settles or reverses the escrow
   * 
   * ✅ CHANGE: Now uses FeesService for centralized fee calculation
   */
  async initiateWithdrawal(
    userId: string,
    dto: InitiateWithdrawalDto,
  ): Promise<WithdrawalResponseDto> {
    const { amount, currency, provider, phoneNumber } = dto;

    // Validate amount
    if (amount <= 0) {
      throw new BadRequestException('Amount must be greater than 0');
    }

    // Redis lock prevents parallel withdrawals
    const lockKey = `withdraw:${userId}`;
    const lockAcquired = await this.redis.set(lockKey, '1', 'EX', 300, 'NX');

    if (lockAcquired !== 'OK') {
      throw new BadRequestException(
        'Another withdrawal is already in progress. Please wait.'
      );
    }

    try {
      // SELECT FOR UPDATE - locks wallet row
      const userWallet = await this.prisma.$queryRaw<any[]>`
        SELECT id, balance, currency, "isFrozen"
        FROM accounts
        WHERE "userId" = ${userId}
          AND type = 'LIABILITY'
          AND "isActive" = true
        FOR UPDATE
      `;

      if (!userWallet || userWallet.length === 0) {
        throw new NotFoundException('User wallet not found');
      }

      const wallet = userWallet[0];

      if (wallet.isFrozen) {
        throw new BadRequestException('Wallet is frozen. Contact support.');
      }

      // ✅ CHANGED: Calculate fee using centralized FeesService
      const feeBreakdown = await this.feesService.calculateWithdrawalFee(
        amount,
        provider,
        currency || 'GHS',
      );
      const fee = new Decimal(feeBreakdown.totalFee);
      const totalAmount = new Decimal(amount).plus(fee).toNumber();

      // Validate balance
      const balance = new Decimal(wallet.balance.toString());
      if (balance.lessThan(totalAmount)) {
        throw new BadRequestException(
          `Insufficient balance. Available: ${balance} ${currency || 'GHS'}`
        );
      }

      // Create withdrawal record
      const withdrawal = await this.prisma.withdrawal.create({
        data: {
          userId,
          amount: new Decimal(amount),
          fee: fee,
          totalAmount: new Decimal(totalAmount),
          currency: currency || 'GHS',
          provider,
          phoneNumber,
          status: 'PENDING',
        },
      });

      this.logger.log('Withdrawal created', {
        withdrawalId: withdrawal.id,
        userId,
        amount,
        fee: fee.toString(),
        phone: maskPhone(phoneNumber),
      });

      // ============================================================================
      // CRITICAL: FUND ESCROW IMMEDIATELY (Two-Phase Commit - Phase 1)
      // ============================================================================
      // Move user funds to WITHDRAWAL_ESCROW before queuing job
      // This ensures money is reserved and processor can settle it later
      await this.prisma.$transaction(async (tx) => {
        // Lock user wallet
        const userAccount = await tx.account.findFirst({
          where: { userId, type: AccountType.LIABILITY, isActive: true },
        });

        // Lock escrow account
        const escrowAccount = await tx.account.findUnique({
          where: { code: 'WITHDRAWAL_ESCROW' },
        });

        if (!userAccount || !escrowAccount) {
          throw new InternalServerErrorException('System accounts not found');
        }

        // Verify balance again (inside transaction)
        if (new Decimal(userAccount.balance.toString()).lessThan(totalAmount)) {
          throw new BadRequestException('Insufficient balance');
        }

        // Create escrow funding transaction
        const entries: LedgerEntryInput[] = [
          {
            accountId: userAccount.id,
            entryType: EntryType.DEBIT,
            amount: new Decimal(totalAmount),
            description: `Withdrawal funds reserved (${amount} + ${fee} fee)`,
          },
          {
            accountId: escrowAccount.id,
            entryType: EntryType.CREDIT,
            amount: new Decimal(totalAmount),
            description: `Escrow funded for withdrawal ${withdrawal.id}`,
          },
        ];

        await this.accountingService.createTransaction(
          `escrow-fund:${withdrawal.id}`,
          {
            type: TransactionType.WITHDRAWAL,
            description: `Withdrawal escrow funding - ${provider}`,
            amount: new Decimal(amount),
            fee: fee,
            userId,
            metadata: { withdrawalId: withdrawal.id, phase: 'escrow_funding' },
          },
          entries,
          tx,
        );

        this.logger.log('Escrow funded', {
          withdrawalId: withdrawal.id,
          totalAmount,
        });
      }, {
        isolationLevel: 'Serializable',
        timeout: 10000,
      });

      // Enqueue withdrawal for async processing
      await this.payoutQueue.add(
        'withdrawal-payout',
        {
          withdrawalId: withdrawal.id,
          userId,
          amount,
          fee: fee.toNumber(),
          totalAmount,
          provider,
          phoneNumber,
        },
        {
          jobId: withdrawal.id,
          attempts: 5,
          backoff: {
            type: 'exponential',
            delay: 5000,
          },
          removeOnComplete: false,
          removeOnFail: false,
        },
      );

      // Release Redis lock
      await this.redis.del(lockKey);

      return {
        id: withdrawal.id,
        status: 'PROCESSING',
        amount: parseFloat(amount.toString()),
        currency: currency || 'GHS',
        provider,
        phoneNumber: maskPhone(phoneNumber),
        createdAt: withdrawal.createdAt,
        message: `Withdrawal initiated. You will receive ${amount} ${currency || 'GHS'} to ${maskPhone(phoneNumber)}`,
      };
    } catch (error) {
      await this.redis.del(lockKey);
      throw error;
    }
  }

  /**
   * ✅ COMPLETE WITHDRAWAL
   * Called by webhook - Simply marks withdrawal as completed
   * Money already moved by processor via escrow settlement
   */
  async completeWithdrawal(
    withdrawalId: string,
    providerReference?: string,
  ): Promise<Withdrawal> {
    const finalReference = providerReference || `WTH-INTERNAL-${withdrawalId}-${Date.now()}`;
    const lockKey = `withdrawal:complete:lock:${withdrawalId}`;
    const lockToken = await this.lockService.acquireLock(lockKey, 180);
    
    if (!lockToken) {
      throw new ConflictException('Completion already in progress');
    }

    try {
      const result = await this.prisma.$transaction(async (tx) => {
        // Lock row and fetch current state
        const rows: any[] = await tx.$queryRaw(
          Prisma.sql`SELECT id, "userId", amount, fee, "totalAmount", provider, status, "providerReference", "transactionId" FROM withdrawals WHERE id = ${withdrawalId} FOR UPDATE`,
        );

        if (!rows || rows.length === 0) {
          throw new NotFoundException('Withdrawal not found');
        }

        const withdrawal = rows[0];

        // Idempotency check
        if (withdrawal.status === 'COMPLETED') {
          this.logger.warn(`Already completed: ${withdrawalId}`);
          return await tx.withdrawal.findUnique({ where: { id: withdrawalId } });
        }

        if (withdrawal.status !== 'PROCESSING' && withdrawal.status !== 'PENDING') {
          throw new BadRequestException(
            `Cannot complete withdrawal in status: ${withdrawal.status}. Must be PROCESSING or PENDING.`,
          );
        }

        // Simply mark as completed - processor already moved money
        const updatedWithdrawal = await tx.withdrawal.update({
          where: { id: withdrawalId },
          data: {
            status: 'COMPLETED',
            providerReference: finalReference,
            updatedAt: new Date(),
          },
        });

        this.logger.log('✅ Withdrawal marked as completed', {
          withdrawalId,
          providerReference: finalReference,
        });

        return updatedWithdrawal;
      }, {
        isolationLevel: 'Serializable',
        timeout: 10000,
      });

      return result!;

    } catch (error) {
      // Handle unique constraint violation on providerReference
      if (
        error &&
        typeof error === 'object' &&
        'code' in error &&
        error.code === 'P2002' &&
        'meta' in error &&
        error.meta &&
        typeof error.meta === 'object' &&
        'target' in error.meta &&
        Array.isArray(error.meta.target) &&
        error.meta.target.includes('providerReference')
      ) {
        this.logger.warn(`Duplicate providerReference blocked: ${finalReference}`, {
          withdrawalId,
        });
        const existing = await this.prisma.withdrawal.findUnique({
          where: { providerReference: finalReference },
        });
        return existing!;
      }
      
      this.logger.error('❌ Withdrawal completion failed', {
        withdrawalId,
        error: error instanceof Error ? error.message : String(error),
        stack: error instanceof Error ? error.stack : undefined,
      });
      throw error;
    } finally {
      await this.lockService.releaseLock(lockKey, lockToken);
    }
  }

  /**
   * ✅ FAIL WITHDRAWAL (No longer needed - processor handles reversal)
   * Kept for webhook compatibility
   */
  async failWithdrawal(
    withdrawalId: string,
    reason: string,
  ): Promise<Withdrawal> {
    // Remove Redis-based idempotency - rely on DB constraint
    const lockKey = `withdrawal:fail:lock:${withdrawalId}`;
    const lockToken = await this.lockService.acquireLock(lockKey, 300);
    
    if (!lockToken) {
      throw new ConflictException('Failure processing already in progress');
    }

    try {
      const withdrawal = await this.prisma.withdrawal.findUnique({
        where: { id: withdrawalId },
      });

      if (!withdrawal) {
        throw new NotFoundException('Withdrawal not found');
      }

      if (withdrawal.status === 'FAILED') {
        this.logger.warn(`Already failed: ${withdrawalId}`);
        return withdrawal;
      }

      if (withdrawal.status !== 'PENDING' && withdrawal.status !== 'PROCESSING') {
        throw new BadRequestException(
          `Cannot fail withdrawal in status: ${withdrawal.status}`
        );
      }

      // Simply mark as failed - processor already reversed escrow
      const failed = await this.prisma.withdrawal.update({
        where: { id: withdrawalId },
        data: {
          status: 'FAILED',
          updatedAt: new Date(),
        },
      });

      this.logger.log(`✅ Withdrawal marked as failed: ${withdrawalId}`, { reason });

      return failed;

    } finally {
      await this.lockService.releaseLock(lockKey, lockToken);
    }
  }

  // ============================================================================
  // ✅ REMOVED: Private calculateWithdrawalFee() method
  // Now using centralized FeesService.calculateWithdrawalFee()
  // ============================================================================

  /**
   * VALIDATE AND CLEAN PHONE NUMBER
   */
  private validateAndCleanPhone(phone: string): string {
    const cleaned = phone.replace(/\D/g, '');

    if (cleaned.length === 12 && cleaned.startsWith('233')) {
      return cleaned;
    }
    if (cleaned.length === 10 && cleaned.startsWith('0')) {
      return '233' + cleaned.substring(1);
    }

    throw new BadRequestException(
      'Invalid phone number format. Use 233XXXXXXXXX or 0XXXXXXXXX',
    );
  }

  /**
   * MASK PHONE NUMBER
   */
  private maskPhone(phone: string): string {
    if (phone.length <= 4) return phone;
    return phone.substring(0, 3) + '****' + phone.substring(phone.length - 2);
  }

  /**
   * RATE LIMITING
   */
  private async checkRateLimit(
    userId: string,
    operation: string,
  ): Promise<void> {
    const key = `ratelimit:${operation}:${userId}`;
    const attempts = await this.redis.incr(key);

    if (attempts === 1) {
      await this.redis.expire(key, 60);
    }

    if (attempts > 100) {
      this.logger.warn(`Rate limit exceeded for ${userId} on ${operation}`);
      throw new BadRequestException(
        'Rate limit exceeded. Please try again later.',
      );
    }
  }

  /**
   * GET USER WITHDRAWALS
   */
  async getUserWithdrawals(
    userId: string,
    page: number = 1,
    limit: number = 10,
  ): Promise<{
    withdrawals: any[];
    pagination: {
      page: number;
      limit: number;
      total: number;
      totalPages: number;
    };
  }> {
    const skip = (page - 1) * limit;

    const [withdrawals, total] = await Promise.all([
      this.prisma.withdrawal.findMany({
        where: { userId },
        orderBy: { createdAt: 'desc' },
        skip,
        take: limit,
        select: {
          id: true,
          amount: true,
          fee: true,
          totalAmount: true,
          currency: true,
          status: true,
          provider: true,
          phoneNumber: true,
          providerReference: true,
          createdAt: true,
          updatedAt: true,
        },
      }),
      this.prisma.withdrawal.count({ where: { userId } }),
    ]);

    const maskedWithdrawals = withdrawals.map(w => ({
      ...w,
      phoneNumber: this.maskPhone(w.phoneNumber),
    }));

    return {
      withdrawals: maskedWithdrawals,
      pagination: {
        page,
        limit,
        total,
        totalPages: Math.ceil(total / limit),
      },
    };
  }

  /**
   * GET WITHDRAWAL BY ID
   */
  async getWithdrawalById(withdrawalId: string, userId: string): Promise<any> {
    const withdrawal = await this.prisma.withdrawal.findFirst({
      where: {
        id: withdrawalId,
        userId,
      },
    });

    if (!withdrawal) {
      throw new NotFoundException(
        'Withdrawal not found or you do not have access',
      );
    }

    return {
      ...withdrawal,
      phoneNumber: this.maskPhone(withdrawal.phoneNumber),
    };
  }
}